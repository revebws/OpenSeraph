package si.seraph.mod.feature.anticheat;

import kotlin.ResultKt;
import kotlin.Unit;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.plugin.PluginRuntime;
import si.seraph.mod.util.KotlinInterop;

public final class PluginAnticheatCheck implements AnticheatCheck {
   @NotNull
   private final String pluginName;
   @NotNull
   private final Scriptable scope;
   @NotNull
   private final Function tickFn;
   private boolean flagged;

   public PluginAnticheatCheck(@NotNull String pluginName, @NotNull Scriptable scope, @NotNull Function tickFn) {
      this.pluginName = pluginName;
      this.scope = scope;
      this.tickFn = tickFn;
   }

   @Override
   public void update(@NotNull EntityPlayer player) {
      PluginRuntime.getContextFactory().call(context -> {
         PluginAnticheatCheck pluginAnticheatCheck = this;

         Object result;
         try {
            String itemName;
            String playerUuid;
            String playerName;
            double x;
            double y;
            double z;
            double deltaX;
            double deltaY;
            double deltaZ;
            float yaw;
            float pitch;
            boolean sneaking;
            boolean sprinting;
            boolean swinging;
            boolean grounded;
            label22: {
               playerUuid = player.getUniqueID().toString();
               playerName = player.getGameProfile().getName();
               x = player.posX;
               y = player.posY;
               z = player.posZ;
               deltaX = player.posX - player.lastTickPosX;
               deltaY = player.posY - player.lastTickPosY;
               deltaZ = player.posZ - player.lastTickPosZ;
               yaw = player.rotationYaw;
               pitch = player.rotationPitch;
               sneaking = player.isSneaking();
               sprinting = player.isSprinting();
               swinging = player.isSwingInProgress;
               grounded = player.onGround;
               ItemStack itemStack = player.getHeldItem();
               if (itemStack != null) {
                  itemName = itemStack.getDisplayName();
                  if (itemName != null) {
                     break label22;
                  }
               }

               itemName = "Air";
            }

            String heldItemName = itemName;
            boolean onGround = grounded;
            boolean isSwingInProgress = swinging;
            boolean isSprinting = sprinting;
            boolean isSneaking = sneaking;
            float rotationPitch = pitch;
            float rotationYaw = yaw;
            double motionZ = deltaZ;
            double motionY = deltaY;
            double motionX = deltaX;
            double posZ = z;
            double posY = y;
            double posX = x;
            String name = playerName;
            String uuid = playerUuid;
            AnticheatPlayerData anticheatPlayerData = new AnticheatPlayerData(uuid, name, posX, posY, posZ, motionX, motionY, motionZ, rotationYaw, rotationPitch, isSneaking, isSprinting, isSwingInProgress, onGround, heldItemName);
            Object jsPlayer = Context.javaToJS(anticheatPlayerData, pluginAnticheatCheck.scope);
            Function tickFn = pluginAnticheatCheck.tickFn;
            Scriptable scriptable = pluginAnticheatCheck.scope;
            Scriptable scope = pluginAnticheatCheck.scope;
            Object[] callArgs = new Object[]{jsPlayer};
            Object returned = tickFn.call(context, scriptable, scope, callArgs);
            pluginAnticheatCheck.flagged = Context.toBoolean(returned);
            result = KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure != null) {
            SeraphInitializer.getLogger().error("Anticheat check from plugin '" + this.pluginName + "' threw an exception", failure);
         }

         return KotlinInterop.boxResult(result);
      });
   }

   @Override
   public boolean isFlagged() {
      return this.flagged;
   }

   @Override
   public void reset() {
      this.flagged = false;
   }
}
