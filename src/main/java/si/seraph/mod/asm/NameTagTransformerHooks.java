package si.seraph.mod.asm;

import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ModifyNametagEvent;

public final class NameTagTransformerHooks {
   private NameTagTransformerHooks() {
   }

   private final Pair<String, String> getNameAffixes(EntityPlayer entityPlayer) {
      ModifyNametagEvent modifyNametagEvent = new ModifyNametagEvent(entityPlayer, null, null, 6, null);
      Seraph.INSTANCE.getEventBus().post(modifyNametagEvent);
      return TuplesKt.to(modifyNametagEvent.getPrefix(), modifyNametagEvent.getSuffix());
   }

   @JvmStatic
   @NotNull
   public final String getNameString(@NotNull EntityLivingBase entityPlayer, @NotNull String name) {
      if (!(entityPlayer instanceof EntityPlayer)) {
         return name;
      } else {
         Pair affixes = this.getNameAffixes((EntityPlayer)entityPlayer);
         String prefix = (String)affixes.component1();
         String suffix = (String)affixes.component2();
         return prefix + name + suffix;
      }
   }

   @JvmStatic
   @NotNull
   public final IChatComponent getNameICC(@NotNull EntityLivingBase entityPlayer, @NotNull IChatComponent name) {
      if (!(entityPlayer instanceof EntityPlayer)) {
         return name;
      } else {
         Pair affixes = this.getNameAffixes((EntityPlayer)entityPlayer);
         String pre = (String)affixes.component1();
         String post = (String)affixes.component2();
         return this.addAffixes(name, pre, post);
      }
   }

   @NotNull
   public final IChatComponent addAffixes(@NotNull IChatComponent comp, @NotNull String pre, @NotNull String post) {
      if (pre.length() > 0) {
         IChatComponent iChatComponent = new ChatComponentText(pre).appendSibling(comp);
         if (post.length() > 0) {
            iChatComponent.appendText(post);
         }

         return iChatComponent;
      } else {
         return post.length() == 0 ? comp : comp.createCopy().appendText(post);
      }
   }

   public NameTagTransformerHooks(DefaultConstructorMarker defaultConstructorMarker) {
      this();
   }
}
