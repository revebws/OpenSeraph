package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.mozilla.javascript.BaseFunction;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.ScriptableObject;

public final class DeclareModuleFunction extends BaseFunction {
   final String fileName;
   final PluginModule pluginModule;

   DeclareModuleFunction(String fileName, PluginModule pluginModule) {
      this.fileName = fileName;
      this.pluginModule = pluginModule;
   }

   @Override
   public Object call(Context cx, Scriptable scope, Scriptable thisObj, Object[] args) {
      boolean noArguments = args.length == 0;

      if (!noArguments && args[0] instanceof ScriptableObject) {
         ScriptableObject scriptableObject;
         String declaredName;
         label64: {
            Object nameValue = args[0];
            Intrinsics.checkNotNull(args[0], "null cannot be cast to non-null type org.mozilla.javascript.ScriptableObject");
            scriptableObject = (ScriptableObject)nameValue;
            nameValue = PluginManager.access$safeProperty(PluginManager.INSTANCE, scriptableObject, "name");
            if (nameValue != null) {
               nameValue = nameValue.toString();
               if (nameValue != null) {
                  declaredName = (String)nameValue;
                  break label64;
               }
            }

            declaredName = this.fileName;
         }

         PluginMetadata metadata;
         label72: {
            PluginMetadata cachedMetadata = (PluginMetadata)PluginManager.access$getPluginConfigs$p().get(this.fileName);
            if (cachedMetadata != null) {
               PluginMetadata pluginMetadata = cachedMetadata;
               PluginMetadata matchingMetadata = Intrinsics.areEqual(pluginMetadata.getName(), declaredName)
                  ? pluginMetadata
                  : null;

               if (matchingMetadata != null) {
                  metadata = matchingMetadata;
                  break label72;
               }
            }

            PluginMetadata parsedMetadata = PluginManager.access$readModule(PluginManager.INSTANCE, scriptableObject, this.fileName);
            String previousName = this.fileName;
            if (!Intrinsics.areEqual(previousName, parsedMetadata.getName())) {
               PluginManager.access$getPluginConfigs$p().remove(previousName);
            }

            metadata = parsedMetadata;
         }

         PluginModule targetModule;
         String displayName;
         label51: {
            PluginManager.access$getPluginConfigs$p().put(metadata.getName(), metadata);
            this.pluginModule.setModuleName(metadata.getName());
            PluginModule pluginModule = this.pluginModule;
            Object displayNameValue = PluginManager.access$safeProperty(PluginManager.INSTANCE, scriptableObject, "displayName");
            PluginModule fallbackModule;
            if (displayNameValue == null) {
               fallbackModule = pluginModule;
            } else {
               displayNameValue = displayNameValue.toString();
               if (displayNameValue != null) {
                  String displayNameText = (String)displayNameValue;
                  PluginModule moduleWithName = pluginModule;
                  if (!(displayNameText.length() > 0)) {
                     displayName = null;
                     targetModule = moduleWithName;
                  } else {
                     displayName = displayNameText;
                     targetModule = moduleWithName;
                  }
                  break label51;
               }

               fallbackModule = pluginModule;
            }

            displayName = null;
            targetModule = fallbackModule;
         }

         targetModule.setDisplayName(displayName);
         return Context.getUndefinedValue();
      } else {
         return Context.getUndefinedValue();
      }
   }
}
