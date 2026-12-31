package si.seraph.mod.util;

import java.util.concurrent.Executor;

import net.minecraft.client.Minecraft;

public final class MainThreadExecutor implements Executor {
   final Minecraft minecraft;

   public MainThreadExecutor(Minecraft minecraft) {
      this.minecraft = minecraft;
   }

   @Override
   public final void execute(Runnable task) {
      this.minecraft.addScheduledTask(task);
   }
}
