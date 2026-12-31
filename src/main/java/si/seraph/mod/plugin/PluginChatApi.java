package si.seraph.mod.plugin;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.util.ChatComponentText;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Wrapper;

import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.KotlinDefaults;

public final class PluginChatApi {
   @NotNull
   private final PluginModule pluginContext;

   public PluginChatApi(@NotNull PluginModule pluginContext) {
      this.pluginContext = pluginContext;
   }

   public final void addChatMessage(@Nullable Object message) {
      if (message != null) {
         StringBuilder stringBuilder = new StringBuilder();
         stringBuilder.append("");
         stringBuilder.append(ChatUtil.primaryColor());
         stringBuilder.append("[");
         stringBuilder.append(ChatUtil.accentColor());
         stringBuilder.append(KotlinDefaults.replace(this.pluginContext.getModuleName(), ".js", "", false, 4, null));
         stringBuilder.append(ChatUtil.primaryColor());
         stringBuilder.append("] ");
         String prefixText = stringBuilder.toString();
         ChatComponentText chatComponentText = new ChatComponentText(prefixText);
         String displayName = this.pluginContext.getDisplayName();
         ChatComponentText output;
         if (displayName == null) {
            output = chatComponentText;
         } else {
            String customName = displayName;
            output = new ChatComponentText(customName + " §r");
         }

         Wrapper wrapper = message instanceof Wrapper ? (Wrapper)message : null;

         Object content;
         label38: {
            if (wrapper != null) {
               Object unwrapped = wrapper.unwrap();
               if (unwrapped != null) {
                  content = unwrapped;
                  break label38;
               }
            }

            content = message;
         }

         ChatComponentText body = content instanceof PluginComponentBuilder
            ? ((PluginComponentBuilder)content).build()
            : new ChatComponentText(Context.toString(message));

         output.appendSibling(body);
         EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
         if (entityPlayerSP != null) {
            entityPlayerSP.addChatMessage(output);
         }
      }
   }

   public final void sendChatMessage(@Nullable String message) {
      if (PluginContext.INSTANCE.isAllowed(this.pluginContext.getModuleName(), "chat")) {
         EntityPlayerSP entityPlayerSP = ChatUtil.getMinecraft().thePlayer;
         if (entityPlayerSP != null) {
            entityPlayerSP.sendChatMessage(message);
         }
      }
   }

   @NotNull
   public final PluginComponentBuilder createBuilder() {
      return new PluginComponentBuilder();
   }
}
