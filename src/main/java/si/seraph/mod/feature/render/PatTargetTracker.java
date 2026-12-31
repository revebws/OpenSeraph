package si.seraph.mod.feature.render;

import java.util.Collection;
import java.util.HashMap;
import java.util.UUID;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import si.seraph.mod.Seraph;
import si.seraph.mod.event.ClientTickEvent;
import si.seraph.mod.event.EventBus;
import si.seraph.mod.event.PacketQueueEvent;
import si.seraph.mod.event.Subscribe;
import si.seraph.mod.util.ChatUtil;

public final class PatTargetTracker {
   @NotNull
   public static final PatTargetTracker INSTANCE = new PatTargetTracker();
   @NotNull
   private static final HashMap<UUID, PatAnimation> animationsByEntity = new HashMap<>();

   private PatTargetTracker() {
   }

   @Nullable
   public final PatAnimation getAnimation(@NotNull EntityLivingBase entity) {
      return animationsByEntity.get(entity.getUniqueID());
   }

   @Subscribe
   public final void onClientTick(@NotNull ClientTickEvent event) {
      if (Seraph.INSTANCE.getSettingsView().isPatpatModToggle()) {
         Collection animations = animationsByEntity.values();
         Function1 advanceAndCheck = it -> {
            ((PatAnimation)it).tick();
            return ((PatAnimation)it).isFinished();
         };
         animations.removeIf(animation -> (Boolean)advanceAndCheck.invoke(animation));
         if (Seraph.INSTANCE.getKeyBindings().getPatKey().isKeyDown()
            && ChatUtil.getMinecraft().objectMouseOver != null
            && ChatUtil.getMinecraft().objectMouseOver.typeOfHit == MovingObjectType.ENTITY) {
            Entity entity = ChatUtil.getMinecraft().objectMouseOver.entityHit;
            if (entity instanceof EntityLivingBase && !animationsByEntity.containsKey(((EntityLivingBase)entity).getUniqueID())) {
               animationsByEntity.put(((EntityLivingBase)entity).getUniqueID(), new PatAnimation());
               EventBus eventBus = Seraph.INSTANCE.getEventBus();
               Function1 cb = it -> {
                  ((PacketQueueEvent)it).setCancelled(true);
                  return Unit.INSTANCE;
               };
               byte priority = 0;
               Function0 unsubscribe = eventBus.subscribe(PacketQueueEvent.class, priority, cb);
               ChatUtil.getMinecraft().thePlayer.swingItem();
               unsubscribe.invoke();
            }
         }
      }
   }
}
