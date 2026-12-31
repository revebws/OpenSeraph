package si.seraph.mod.plugin;

import java.util.UUID;

import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.api.ApiClient;
import si.seraph.mod.api.HypixelData;
import si.seraph.mod.plugin.engine.PluginPromise;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinInterop;

public final class PluginPlayersApi {
   @NotNull
   private final Scriptable scope;
   @NotNull
   private final PluginModule pluginContext;

   public PluginPlayersApi(@NotNull Scriptable scope, @NotNull PluginModule pluginContext) {
      this.scope = scope;
      this.pluginContext = pluginContext;
   }

   @JvmOverloads
   @Nullable
   public final Object getUuid(@NotNull String nameOrId, @Nullable Object callback) {
      return this.runLookup(callback, () -> ApiClient.INSTANCE.resolveProfile(nameOrId), (cx, pair) -> {
         Scriptable jsResult;
         if (pair == null) {
            jsResult = null;
         } else {
            Scriptable scriptable = cx.newObject(this.scope);
            ScriptableObject.putProperty(scriptable, "name", pair.getFirst());
            ScriptableObject.putProperty(scriptable, "uuid", pair.getSecond().toString());
            jsResult = scriptable;
         }

         return jsResult;
      });
   }

   public static Object getUuid$default(PluginPlayersApi pluginPlayersApi, String nameOrId, Object callback, int mask, Object unused) {
      if ((mask & 2) != 0) {
         callback = null;
      }

      return pluginPlayersApi.getUuid(nameOrId, callback);
   }

   @JvmOverloads
   @Nullable
   public final Object getPlayer(@NotNull String nameOrId, @Nullable Object callback) {
      return this.runLookup(callback, () -> {
         Pair lookup = ApiClient.INSTANCE.resolveProfile(nameOrId);
         if (lookup == null) {
            return null;
         } else {
            Pair profile = lookup;
            HypixelData hypixelData = ApiClient.INSTANCE.fetchPlayer((UUID)profile.getSecond());
            String hypixelError = hypixelData.getError();
            if (hypixelError != null) {
               String errorMessage = hypixelError;
               throw new IllegalStateException(("Hypixel returned an error for " + nameOrId + ": " + errorMessage).toString());
            } else {
               return new Triple<>(profile.getFirst(), ((UUID)profile.getSecond()).toString(), hypixelData.getRawJson().toString());
            }
         }
      }, (cx, profileAndStats) -> {
         Scriptable jsResult;
         if (profileAndStats == null) {
            jsResult = null;
         } else {
            jsResult = (Scriptable)ScriptableObject.getProperty(this.scope, "JSON");
            Intrinsics.checkNotNull(jsResult, "null cannot be cast to non-null type org.mozilla.javascript.ScriptableObject");
            ScriptableObject scriptableObject = (ScriptableObject)jsResult;
            jsResult = (Scriptable)ScriptableObject.getProperty(scriptableObject, "parse");
            Intrinsics.checkNotNull(jsResult, "null cannot be cast to non-null type org.mozilla.javascript.Function");
            Function parseFunction = (Function)jsResult;
            Scriptable scope = this.scope;
            Scriptable jsonObject = scriptableObject;
            String[] parseArgs = new String[]{profileAndStats.getThird()};
            jsResult = (Scriptable)parseFunction.call(cx, scope, jsonObject, parseArgs);
            Intrinsics.checkNotNull(jsResult, "null cannot be cast to non-null type org.mozilla.javascript.Scriptable");
            Scriptable scriptable = jsResult;
            ScriptableObject.putProperty(scriptable, "name", profileAndStats.getFirst());
            ScriptableObject.putProperty(scriptable, "uuid", profileAndStats.getSecond());
            jsResult = scriptable;
         }

         return jsResult;
      });
   }

   public static Object getPlayer$default(PluginPlayersApi pluginPlayersApi, String nameOrId, Object callback, int mask, Object unused) {
      if ((mask & 2) != 0) {
         callback = null;
      }

      return pluginPlayersApi.getPlayer(nameOrId, callback);
   }

   private final <T> Object runLookup(Object jsCallback, Function0<? extends T> callback, Function2<? super Context, ? super T, ? extends Object> toScriptValue) {
      if (!PluginContext.INSTANCE.isAllowed(this.pluginContext.getModuleName(), "network")) {
         return null;
      } else if (!PluginContext.INSTANCE.isWithinRateLimit(this.pluginContext.getModuleName())) {
         SeraphInitializer.getLogger().warn("Plugin '" + this.pluginContext.getModuleName() + "' hit the network rate limit, a stats lookup was dropped");
         return null;
      } else {
         PluginPromise pluginPromise = jsCallback == null ? new PluginPromise(this.scope, null, 2, null) : null;
         Seraph.INSTANCE.getExecutorService().submit(() -> {
            Object outcome;
            try {
               outcome = KotlinInterop.constructResult(callback.invoke());
            } catch (Throwable throwable) {
               outcome = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
            }

            Object result = outcome;
            ChatUtil.getMinecraft().addScheduledTask(() -> PluginRuntime.getContextFactory().call(context -> {
               Throwable throwable = KotlinInterop.exceptionOrNullResult(result);
               if (throwable != null) {
                  SeraphInitializer.getLogger().error("Stats lookup failed for plugin '" + this.pluginContext.getModuleName() + '\'', throwable);
                  if (jsCallback instanceof Function) {
                     Function handler = (Function)jsCallback;
                     Scriptable scope = this.scope;
                     Scriptable thisObj = this.scope;
                     Object[] failureArgs = new Object[]{null};
                     handler.call(context, scope, thisObj, failureArgs);
                  } else if (pluginPromise != null) {
                     pluginPromise.reject(throwable.getMessage());
                  }
               } else {
                  PluginPlayersApi pluginPlayersApi = this;

                  Object delivery;
                  try {
                     ResultKt.throwOnFailure(result);
                     Object scriptValue = ((kotlin.jvm.functions.Function2)toScriptValue).invoke(context, result);
                     Object value;
                     if (jsCallback instanceof Function) {
                        value = (Function)jsCallback;
                        Scriptable scriptable = pluginPlayersApi.scope;
                        Scriptable scope = pluginPlayersApi.scope;
                        Object[] successArgs = new Object[]{scriptValue};
                        value = ((Function)value).call(context, scriptable, scope, successArgs);
                     } else if (pluginPromise != null) {
                        pluginPromise.resolve(scriptValue);
                        value = Unit.INSTANCE;
                     } else {
                        value = null;
                     }

                     delivery = KotlinInterop.constructResult(value);
                  } catch (Throwable deliveryError) {
                     delivery = KotlinInterop.constructResult(ResultKt.createFailure(deliveryError));
                  }

                  Throwable deliveryFailure = KotlinInterop.exceptionOrNullResult(delivery);
                  if (deliveryFailure != null) {
                     SeraphInitializer.getLogger().error("Failed to hand a stats lookup back to a plugin", deliveryFailure);
                     if (pluginPromise != null) {
                        pluginPromise.reject(deliveryFailure.getMessage());
                     }
                  }

                  KotlinInterop.boxResult(delivery);
               }

               return Unit.INSTANCE;
            }));
         });
         return pluginPromise;
      }
   }

   @JvmOverloads
   @Nullable
   public final Object getUuid(@NotNull String nameOrId) {
      return getUuid$default(this, nameOrId, null, 2, null);
   }

   @JvmOverloads
   @Nullable
   public final Object getPlayer(@NotNull String nameOrId) {
      return getPlayer$default(this, nameOrId, null, 2, null);
   }
}
