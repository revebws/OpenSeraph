package si.seraph.mod.asm;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.Event;
import si.seraph.mod.event.EventBus;
import si.seraph.mod.event.ModifyNametagEvent;
import si.seraph.mod.util.AsmHook;

public final class NameTagHooks {
   @NotNull
   public static final NameTagHooks INSTANCE = new NameTagHooks();
   @Nullable
   private static Pair<? extends IChatComponent, String> modifiedName;
   private static final String GET_DISPLAY_NAME_EXPRESSION = "getDisplayName(...)";

   private NameTagHooks() {
   }

   @Nullable
   public final Pair<IChatComponent, String> getModifiedName() {
      return (Pair)modifiedName;
   }

   public final void setModifiedName(@Nullable Pair<? extends IChatComponent, String> modifiedName) {
      NameTagHooks.modifiedName = modifiedName;
   }

   @AsmHook
   @JvmStatic
   public static final void onRenderNamePre(@NotNull EntityLivingBase entityPlayer) {
      if (entityPlayer instanceof EntityPlayer) {
         ModifyNametagEvent modifyNametagEvent = new ModifyNametagEvent((EntityPlayer)entityPlayer, null, null, 6, null);
         EventBus eventBus = Seraph.INSTANCE.getEventBus();
         Event event = modifyNametagEvent;
         eventBus.post(event);
         if (modifyNametagEvent.getPrefix().length() != 0 || modifyNametagEvent.getSuffix().length() != 0) {
            NameTagTransformerHooks nameTagTransformerHooks = NameTagTransformer.hooks;
            IChatComponent displayName = ((EntityPlayer)entityPlayer).getDisplayName();
            Intrinsics.checkNotNullExpressionValue(displayName, GET_DISPLAY_NAME_EXPRESSION);
            IChatComponent iChatComponent = nameTagTransformerHooks.addAffixes(displayName, modifyNametagEvent.getPrefix(), modifyNametagEvent.getSuffix());
            String formattedText = iChatComponent.getFormattedText();
            modifiedName = TuplesKt.to(iChatComponent, formattedText);
         }
      }
   }

   @AsmHook
   @JvmStatic
   public static final void onRenderNamePost() {
      modifiedName = null;
   }

   @AsmHook
   @JvmStatic
   @Nullable
   public static final IChatComponent getModifiedComponent() {
      return modifiedName != null ? modifiedName.getFirst() : null;
   }

   @AsmHook
   @JvmStatic
   @Nullable
   public static final String getModifiedString() {
      return modifiedName != null ? modifiedName.getSecond() : null;
   }
}
