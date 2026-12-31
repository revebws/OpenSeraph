package si.seraph.mod.asm;

import kotlin.jvm.JvmStatic;
import net.kyori.adventure.text.Component;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.Event;
import si.seraph.mod.event.EventBus;
import si.seraph.mod.event.ModifyNametagEvent;
import si.seraph.mod.util.AsmHook;

public final class AdventureNameTagHooks {
   @NotNull
   public static final AdventureNameTagHooks INSTANCE = new AdventureNameTagHooks();

   private AdventureNameTagHooks() {
   }

   @JvmStatic
   @AsmHook
   @NotNull
   public static final Component getNameKyori(@NotNull EntityLivingBase entityPlayer, @NotNull Component originalName) {
      if (!(entityPlayer instanceof EntityPlayer)) {
         return originalName;
      } else {
         ModifyNametagEvent modifyNametagEvent = new ModifyNametagEvent((EntityPlayer)entityPlayer, null, null, 6, null);
         EventBus eventBus = Seraph.INSTANCE.getEventBus();
         Event event = modifyNametagEvent;
         eventBus.post(event);
         Component component = originalName;
         if (modifyNametagEvent.getPrefix().length() > 0) {
            component = Component.text(modifyNametagEvent.getPrefix()).append(originalName);
         }

         if (modifyNametagEvent.getSuffix().length() > 0) {
            component = component.append(Component.text(modifyNametagEvent.getSuffix()));
         }

         return component;
      }
   }
}
