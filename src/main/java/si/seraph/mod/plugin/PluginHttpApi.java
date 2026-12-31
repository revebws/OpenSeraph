package si.seraph.mod.plugin;

import java.lang.reflect.Method;
import java.util.concurrent.Executor;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonObject;
import lombok.SneakyThrows;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.api.RequestResponse;
import si.seraph.mod.plugin.engine.PluginPromise;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinInterop;

public final class PluginHttpApi {
   @NotNull
   private final Scriptable scope;
   @NotNull
   private final PluginModule pluginContext;
   @NotNull
   private final Executor background;
   @NotNull
   private final Executor dispatcher;
   @NotNull
   private final Function4<String, String, Object, ScriptableObject, RequestResponse<JsonObject>> request;

   public PluginHttpApi(
      @NotNull Scriptable scope,
      @NotNull PluginModule pluginContext,
      @NotNull Executor background,
      @NotNull Executor dispatcher,
      @NotNull Function4<? super String, ? super String, Object, ? super ScriptableObject, RequestResponse<JsonObject>> request
   ) {
      this.scope = scope;
      this.pluginContext = pluginContext;
      this.background = background;
      this.dispatcher = dispatcher;
      this.request = (Function4)request;
   }

   public PluginHttpApi(
      Scriptable scriptable,
      PluginModule pluginModule,
      Executor executor,
      Executor dispatcher,
      Function4 callback,
      int mask,
      DefaultConstructorMarker defaultConstructorMarker
   ) {
      this(
         scriptable,
         pluginModule,
         ((mask & 4) != 0) ? runnable -> Seraph.INSTANCE.getExecutorService().submit(runnable) : executor,
         ((mask & 8) != 0) ? runnable -> ChatUtil.getMinecraft().addScheduledTask(runnable) : dispatcher,
         ((mask & 16) != 0) ? (url, method, body, scriptableObject) -> ApiClient.INSTANCE.requestJson(url, method, body, scriptableObject) : callback
      );
   }

   @JvmOverloads
   @Nullable
   public final Object fetch(
      @NotNull String urlStr, @NotNull String method, @Nullable Object body, @Nullable ScriptableObject scriptableObject, @Nullable Object callback
   ) {
      String blockReason = this.findBlockReason(urlStr);
      if (blockReason != null) {
         String reason = blockReason;
         Logger logger = SeraphInitializer.getLogger();
         Object[] logArgs = new Object[]{this.pluginContext.getModuleName(), urlStr, reason};
         logger.warn("Plugin '{}' may not reach {}: {}", logArgs);
         return callback == null
            ? PluginPromise.promiseSupport.rejected(this.scope, reason, this.dispatcher)
            : null;
      } else {
         return this.performRequest(urlStr, method, body, scriptableObject, callback);
      }
   }

   public static Object fetch$default(
      PluginHttpApi pluginHttpApi, String urlStr, String method, Object body, ScriptableObject scriptableObject, Object callback, int mask, Object unused
   ) {
      if ((mask & 2) != 0) {
         method = "GET";
      }

      if ((mask & 4) != 0) {
         body = null;
      }

      if ((mask & 8) != 0) {
         scriptableObject = null;
      }

      if ((mask & 16) != 0) {
         callback = null;
      }

      return pluginHttpApi.fetch(urlStr, method, body, scriptableObject, callback);
   }

   private final String findBlockReason(String url) {
      String reason;
      if (!PluginContext.INSTANCE.isAllowed(this.pluginContext.getModuleName(), "network")) {
         reason = "the plugin does not hold the network permission";
      } else if (!PluginContext.INSTANCE.isWithinRateLimit(this.pluginContext.getModuleName())) {
         reason = "the plugin is over its network rate limit";
      } else {
         reason = null;
      }

      return reason;
   }

   private final Object performRequest(String url, String method, Object body, ScriptableObject scriptableObject, Object callback) {
      PluginPromise pluginPromise = (callback == null ? new PluginPromise(this.scope, this.dispatcher) : null);
      this.background.execute(() -> {
         PluginHttpApi pluginHttpApi = this;

         Object attempt;
         try {
            attempt = KotlinInterop.constructResult(pluginHttpApi.request.invoke(url, method, body, scriptableObject));
         } catch (Throwable throwable) {
            attempt = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Object result = attempt;
         this.dispatcher.execute(() -> {
            if (KotlinInterop.isSuccessResult(result)) {
               RequestResponse requestResponse = (RequestResponse)result;
               this.deliverResponse(requestResponse, callback, pluginPromise);
            }

            Throwable throwable = KotlinInterop.exceptionOrNullResult(result);
            if (throwable != null) {
               Throwable failure = throwable;
               Logger logger = SeraphInitializer.getLogger();
               Object[] logArgs = new Object[]{this.pluginContext.getModuleName(), url, failure};
               logger.warn("Plugin '{}' could not reach {}", logArgs);
               if (pluginPromise != null) {
                  String errorMessage = failure.getMessage();
                  PluginPromise rejectingPromise;
                  String rejectionReason;
                  if (errorMessage != null) {
                     rejectionReason = errorMessage;
                     rejectingPromise = pluginPromise;
                  } else {
                     rejectionReason = failure.toString();
                     rejectingPromise = pluginPromise;
                  }

                  rejectingPromise.reject(rejectionReason);
               }
            }
         });
      });
      return pluginPromise;
   }

   @SneakyThrows
   private final void deliverResponse(RequestResponse<JsonObject> requestResponse, Object callback, PluginPromise pluginPromise) {
      PluginHttpApi pluginHttpApi = this;

      Object result;
      try {
         result = pluginHttpApi;
         result = KotlinInterop.constructResult(PluginRuntime.getContextFactory().call(context -> {
            Scriptable scriptable = pluginHttpApi.toScriptResponse(context, requestResponse);
            Object callbackResult;
            if (callback instanceof Function) {
               Function callbackFunction = (Function)callback;
               Scriptable scope = pluginHttpApi.scope;
               Scriptable thisScope = pluginHttpApi.scope;
               Scriptable[] scriptables = new Scriptable[]{scriptable};
               callbackResult = callbackFunction.call(context, scope, thisScope, scriptables);
            } else if (callback != null) {
               Object[] methods = callback.getClass().getMethods();
               int i = 0;
               int methodCount = methods.length;

               Object foundMethod;
               while (true) {
                  if (i >= methodCount) {
                     foundMethod = null;
                     break;
                  }

                  Object candidate = methods[i];
                  Method method = (Method)candidate;
                  if (!(!Intrinsics.areEqual(method.getName(), "apply") && !Intrinsics.areEqual(method.getName(), "run"))) {
                     foundMethod = candidate;
                     break;
                  }

                  i++;
               }

               Method callbackMethod = (Method)foundMethod;
               if (callbackMethod != null) {
                  callbackResult = KotlinInterop.unchecked(() -> callbackMethod.invoke(callback, new Object[]{scriptable}));
               } else {
                  callbackResult = null;
               }
            } else if (pluginPromise == null) {
               callbackResult = null;
            } else {
               pluginPromise.resolve(scriptable);
               callbackResult = Unit.INSTANCE;
            }

            return callbackResult;
         }));
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      Throwable failure = KotlinInterop.exceptionOrNullResult(result);
      if (failure != null) {
         Logger logger = SeraphInitializer.getLogger();
         Object[] logArgs = new Object[]{this.pluginContext.getModuleName(), failure};
         logger.warn("Plugin '{}' could not read a response", logArgs);
         if (pluginPromise != null) {
            String errorMessage = failure.getMessage();
            PluginPromise rejectingPromise;
            String rejectionReason;
            if (errorMessage != null) {
               rejectionReason = errorMessage;
               rejectingPromise = pluginPromise;
            } else {
               rejectionReason = failure.toString();
               rejectingPromise = pluginPromise;
            }

            rejectingPromise.reject(rejectionReason);
         }
      }
   }

   private final Scriptable toScriptResponse(Context context, RequestResponse<JsonObject> requestResponse) {
      Scriptable scriptable = context.newObject(this.scope);
      ScriptableObject.putProperty(scriptable, "responseCode", requestResponse.getResponseCode());
      ScriptableObject.putProperty(scriptable, "responseMessage", requestResponse.getResponseMessage());
      ScriptableObject.putProperty(scriptable, "body", this.parseBody(context, requestResponse.getBody()));
      return scriptable;
   }

   private final Object parseBody(Context context, JsonObject jsonObject) {
      if (jsonObject == null) {
         return null;
      } else {
         Object property = ScriptableObject.getProperty(this.scope, "JSON");
         Intrinsics.checkNotNull(property, "null cannot be cast to non-null type org.mozilla.javascript.ScriptableObject");
         ScriptableObject scriptableObject = (ScriptableObject)property;
         property = ScriptableObject.getProperty(scriptableObject, "parse");
         Intrinsics.checkNotNull(property, "null cannot be cast to non-null type org.mozilla.javascript.Function");
         Function parseFunction = (Function)property;
         PluginHttpApi pluginHttpApi = this;

         PluginHttpApi api;
         Object result;
         try {
            api = pluginHttpApi;
            Scriptable scriptable = api.scope;
            Scriptable jsonScope = scriptableObject;
            Object[] parseArgs = new Object[]{jsonObject.toString()};
            result = KotlinInterop.constructResult(parseFunction.call(context, scriptable, jsonScope, parseArgs));
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         return KotlinInterop.exceptionOrNullResult(result) != null ? jsonObject.toString() : result;
      }
   }

   @JvmOverloads
   @Nullable
   public final Object fetch(@NotNull String urlStr, @NotNull String method, @Nullable Object body, @Nullable ScriptableObject scriptableObject) {
      return fetch$default(this, urlStr, method, body, scriptableObject, null, 16, null);
   }

   @JvmOverloads
   @Nullable
   public final Object fetch(@NotNull String urlStr, @NotNull String method, @Nullable Object body) {
      return fetch$default(this, urlStr, method, body, null, null, 24, null);
   }

   @JvmOverloads
   @Nullable
   public final Object fetch(@NotNull String urlStr, @NotNull String method) {
      return fetch$default(this, urlStr, method, null, null, null, 28, null);
   }

   @JvmOverloads
   @Nullable
   public final Object fetch(@NotNull String urlStr) {
      return fetch$default(this, urlStr, null, null, null, null, 30, null);
   }
}
