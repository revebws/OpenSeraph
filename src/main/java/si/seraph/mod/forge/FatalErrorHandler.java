package si.seraph.mod.forge;

import java.lang.reflect.Method;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

import kotlin.ExceptionsKt;
import kotlin.ResultKt;
import kotlin.Unit;
import net.minecraft.command.CommandHandler;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.fml.common.FMLCommonHandler;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.platform.ClientPlatform;
import si.seraph.mod.platform.ClientType;
import si.seraph.mod.util.BuildInfoLoader;
import si.seraph.mod.util.KotlinInterop;

public final class FatalErrorHandler implements ClientPlatform {
   @NotNull
   public static final FatalErrorHandler INSTANCE = new FatalErrorHandler();

   private FatalErrorHandler() {
   }

   @NotNull
   @Override
   public CommandHandler getCommandHandler() {
      return ClientCommandHandler.instance;
   }

   @NotNull
   @Override
   public ClientType getClientType() {
      return ClientType.Forge;
   }

   @NotNull
   @Override
   public Void exitSilently(@NotNull Throwable cause) {
      Object result;
      try {
         Class shutdownClass = Class.forName("java.lang.Shutdown");
         Class[] parameterTypes = new Class[]{int.class};
         Method method = shutdownClass.getDeclaredMethod("exit", parameterTypes);
         method.setAccessible(true);
         Object[] arguments = new Object[]{0};
         result = KotlinInterop.constructResult(method.invoke(null, arguments));
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      if (KotlinInterop.exceptionOrNullResult(result) != null) {
         FMLCommonHandler.instance().exitJava(0, false);
      }

      throw new IllegalStateException("unreachable".toString());
   }

   @NotNull
   @Override
   public Void failInitialization(@NotNull Throwable cause) {
      SeraphInitializer.getLogger().error("Failed to initialize Seraph", cause);
      this.showErrorDialog("Failed to initialize Seraph", BuildInfoLoader.getBuildInfo().isDevelop() ? ExceptionsKt.stackTraceToString(cause) : String.valueOf(cause), 0);
      FMLCommonHandler.instance().exitJava(1, false);
      throw new IllegalStateException("unreachable".toString());
   }

   @NotNull
   @Override
   public Void crashWithMessage(@NotNull Throwable cause, @NotNull String userFriendlyMessage) {
      SeraphInitializer.getLogger().error(userFriendlyMessage, cause);
      this.showErrorDialog("Unknown Seraph Error", userFriendlyMessage, 0);
      FMLCommonHandler.instance().exitJava(1, false);
      throw new IllegalStateException("unreachable".toString());
   }

   public final void showErrorDialog(@NotNull String title, @NotNull String content, int messageType) {
      try {
         UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
         KotlinInterop.constructResult(Unit.INSTANCE);
      } catch (Throwable throwable) {
         KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      JFrame jFrame = new JFrame();
      jFrame.setAlwaysOnTop(true);
      jFrame.setUndecorated(true);
      jFrame.setLocationRelativeTo(null);
      jFrame.setVisible(true);
      JOptionPane.showMessageDialog(jFrame, content, title, messageType);
   }
}
