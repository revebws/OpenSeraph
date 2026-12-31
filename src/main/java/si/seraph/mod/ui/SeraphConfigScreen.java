package si.seraph.mod.ui;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.EnumSet;

import com.google.gson.Gson;
import io.github.nilsen84.ultralight.IntRect;
import io.github.nilsen84.ultralight.KeyEvent.Modifier;
import io.github.nilsen84.ultralight.KeyEvent.Type;
import io.github.nilsen84.ultralight.KeyEvent;
import io.github.nilsen84.ultralight.UltralightBuffer;
import io.github.nilsen84.ultralight.UltralightKey;
import io.github.nilsen84.ultralight.UltralightRenderer;
import io.github.nilsen84.ultralight.UltralightSurface;
import io.github.nilsen84.ultralight.UltralightView;
import io.github.nilsen84.ultralight.lwjgl.LwjglKeyMapper;
import kotlin.ResultKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lombok.SneakyThrows;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.plugin.PluginManager;
import si.seraph.mod.util.ConfigFile;
import si.seraph.mod.util.KotlinInterop;

public final class SeraphConfigScreen extends GuiScreen {
   @NotNull
   private final UltralightManager manager;
   @NotNull
   private final UltralightRenderer ultralightRenderer;
   @NotNull
   private final UltralightView ultralightView;
   private int textureId;
   private int lastMouseX;
   private int lastMouseY;
   private boolean previousRepeatEvents;
   private boolean initialized;
   private boolean configSent;
   private boolean configErrorLogged;

   public SeraphConfigScreen(@NotNull UltralightManager manager) {
      this.manager = manager;
      this.ultralightRenderer = this.manager.getUltralightRenderer();
      this.ultralightView = this.manager.getUltralightView();
      this.textureId = -1;
      this.lastMouseX = Integer.MAX_VALUE;
      this.lastMouseY = Integer.MAX_VALUE;
   }

   @Override
   public void initGui() {
      if (!this.initialized) {
         this.initialized = true;
         this.createTexture();
         this.ultralightView.resize(this.mc.displayWidth, this.mc.displayHeight);
         this.ultralightView.focus();
         this.previousRepeatEvents = Keyboard.areRepeatEventsEnabled();
         Keyboard.enableRepeatEvents(true);
         this.sendConfig();
      }
   }

   private final void sendConfig() {
      if (!this.configSent && this.manager.isDomReady()) {
         try {
            this.ultralightView.evaluateScript("window.seraphUiSetConfig(" + ConfigFile.INSTANCE.encodeCompact(Seraph.INSTANCE.getWebsocketConfig()) + ')');
            this.ultralightView.evaluateScript("window.seraphUiSetPlugins(" + new Gson().toJson(PluginManager.INSTANCE.getAllPluginConfigs()) + ')');
            this.configSent = true;
         } catch (Exception exception) {
            if (!this.configErrorLogged) {
               this.configErrorLogged = true;
               SeraphInitializer.getLogger().error("Failed to set JS config", exception);
            }
         }
      }
   }

   @Override
   public void onResize(@NotNull Minecraft mcIn, int width, int height) {
      this.ultralightView.resize(mcIn.displayWidth, mcIn.displayHeight);
      super.onResize(mcIn, width, height);
   }

   @Override
   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      if (this.manager.isDomReady()) {
         this.sendConfig();
         this.forwardMouseInput();
         this.ultralightRenderer.update();
         this.ultralightRenderer.refreshDisplay();
         this.ultralightRenderer.render();
         UltralightSurface ultralightSurface = this.ultralightView.surface();
         int viewWidth = this.ultralightView.width();
         int viewHeight = this.ultralightView.height();
         GL11.glEnable(3553);
         GlStateManager.bindTexture(this.textureId);
         IntRect intRect = ultralightSurface.dirtyBounds();
         if (intRect.isValid()) {
            UltralightBuffer autoCloseable = ultralightSurface.lockPixels();
            Throwable throwable = null;

            try {
               UltralightBuffer ultralightBuffer = autoCloseable;
               ByteBuffer byteBuffer = ultralightBuffer.asByteBuffer();
               GL11.glPixelStorei(3314, ultralightSurface.rowBytes() / 4);
               if (intRect.getWidth() == viewWidth && intRect.getHeight() == viewHeight) {
                  GL11.glTexImage2D(3553, 0, 32856, viewWidth, viewHeight, 0, 32993, 33639, byteBuffer);
               } else {
                  int left = intRect.getLeft();
                  int top = intRect.getTop();
                  int width = intRect.getWidth();
                  int height = intRect.getHeight();
                  int bufferOffset = top * ultralightSurface.rowBytes() + left * 4;
                  Buffer buffer = ((Buffer)byteBuffer).position(bufferOffset);
                  Intrinsics.checkNotNull(buffer, "null cannot be cast to non-null type java.nio.ByteBuffer");
                  GL11.glTexSubImage2D(3553, 0, left, top, width, height, 32993, 33639, (ByteBuffer)buffer);
               }

               GL11.glPixelStorei(3314, 0);
            } catch (Throwable uploadError) {
               throwable = uploadError;
               throw uploadError;
            } finally {
               AutoCloseableKt.closeFinally(autoCloseable, throwable);
            }

            ultralightSurface.clearDirtyBounds();
         }

         GL11.glPushAttrib(28672);
         GL11.glMatrixMode(5889);
         GL11.glPushMatrix();
         GL11.glLoadIdentity();
         GL11.glOrtho(0.0, viewWidth, viewHeight, 0.0, -1.0, 1.0);
         GL11.glMatrixMode(5888);
         GL11.glPushMatrix();
         GL11.glLoadIdentity();
         GL11.glDisable(2896);
         GL11.glDisable(3089);
         GL11.glEnable(3042);
         GL11.glEnable(3553);
         GL11.glBlendFunc(770, 771);
         GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
         Tessellator tessellator = Tessellator.getInstance();
         WorldRenderer worldRenderer = tessellator.getWorldRenderer();
         worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
         worldRenderer.pos(0.0, 0.0, 0.0).tex(0.0, 0.0).endVertex();
         worldRenderer.pos(0.0, viewHeight, 0.0).tex(0.0, 1.0).endVertex();
         worldRenderer.pos(viewWidth, viewHeight, 0.0).tex(1.0, 1.0).endVertex();
         worldRenderer.pos(viewWidth, 0.0, 0.0).tex(1.0, 0.0).endVertex();
         tessellator.draw();
         GlStateManager.bindTexture(0);
         GL11.glPopMatrix();
         GL11.glMatrixMode(5889);
         GL11.glPopMatrix();
         GL11.glMatrixMode(5888);
         GL11.glDisable(3553);
         GL11.glPopAttrib();
      }
   }

   private final void forwardMouseInput() {
      int mouseX = Mouse.getX();
      int mouseY = this.mc.displayHeight - Mouse.getY();
      if (mouseX != this.lastMouseX || mouseY != this.lastMouseY) {
         this.lastMouseX = mouseX;
         this.lastMouseY = mouseY;
         int button = Mouse.isButtonDown(0) ? 0 : (Mouse.isButtonDown(1) ? 1 : (Mouse.isButtonDown(2) ? 2 : 3));
         this.ultralightView.fireMouseMoveEvent(button, mouseX, mouseY);
      }

      int dWheel = Mouse.getDWheel();
      if (dWheel != 0) {
         this.ultralightView.fireScrollEvent(dWheel / 2);
      }
   }

   @Override
   protected void mouseClicked(int mouseX, int mouseY, int mouseButton) {
      int eventX = Mouse.getEventX();
      int eventY = this.mc.displayHeight - Mouse.getEventY();
      this.ultralightView.fireMouseButtonEvent(mouseButton, true, eventX, eventY);
   }

   @Override
   protected void mouseReleased(int mouseX, int mouseY, int mouseButton) {
      int eventX = Mouse.getEventX();
      int eventY = this.mc.displayHeight - Mouse.getEventY();
      this.ultralightView.fireMouseButtonEvent(mouseButton, false, eventX, eventY);
   }

   @Override
   @SneakyThrows
   protected void keyTyped(char typedChar, int keyCode) {
      if (keyCode == 1) {
         if (!this.cancelKeybindCapture()) {
            super.keyTyped(typedChar, keyCode);
         }
      } else {
         UltralightKey ultralightKey = LwjglKeyMapper.INSTANCE.toUltralight(keyCode);
         EnumSet enumSet = EnumSet.noneOf(Modifier.class);
         if (Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54)) {
            enumSet.add(Modifier.Shift);
         }

         if (Keyboard.isKeyDown(29) || Keyboard.isKeyDown(157)) {
            enumSet.add(Modifier.Ctrl);
         }

         if (Keyboard.isKeyDown(56) || Keyboard.isKeyDown(184)) {
            enumSet.add(Modifier.Alt);
         }

         if (Keyboard.isKeyDown(219) || Keyboard.isKeyDown(220)) {
            enumSet.add(Modifier.Meta);
         }

         String text = typedChar == 0 ? "" : String.valueOf(typedChar);
         KeyEvent keyEvent = new KeyEvent(
            Type.KeyDown, enumSet, ultralightKey.getCode(), ultralightKey.getCode(), text, text, false, Keyboard.isRepeatEvent(), false
         );
         this.ultralightView.evaluateScript("window.seraphOnLwjglKey?.(" + keyCode + ')');
         this.ultralightView.fireKeyEvent(keyEvent);
         this.ultralightView.fireKeyEvent(withType(keyEvent, Type.KeyUp));
         if (typedChar != 0 && !Character.isISOControl(typedChar)) {
            this.ultralightView.fireKeyEvent(withType(keyEvent, Type.Char));
         }
      }
   }

   private static KeyEvent withType(KeyEvent event, Type type) {
      return event.copy(
         type,
         event.getModifiers(),
         event.getVirtualKeyCode(),
         event.getNativeKeyCode(),
         event.getText(),
         event.getUnmodifiedText(),
         event.isKeyPad(),
         event.isAutoRepeat(),
         event.isSystemKey()
      );
   }

   private final boolean cancelKeybindCapture() {
      SeraphConfigScreen seraphConfigScreen = this;

      Object result;
      try {
         result = seraphConfigScreen;
         result = KotlinInterop.constructResult(((SeraphConfigScreen)result).ultralightView.evaluateScript("window.seraphUiCancelKeybind?.() === true"));
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      Throwable failure = KotlinInterop.exceptionOrNullResult(result);
      if (failure != null) {
         SeraphInitializer.getLogger().warn("Failed to ask the config UI about a keybind capture", failure);
      }

      String response = (String)(KotlinInterop.getOrNull(result));
      return StringsKt.equals(response != null ? StringsKt.trim(response).toString() : null, "true", true);
   }

   @Override
   public void onGuiClosed() {
      GL11.glDeleteTextures(this.textureId);
      Keyboard.enableRepeatEvents(this.previousRepeatEvents);
      if (!this.configSent) {
         SeraphInitializer.getLogger().warn("Config screen closed before it received the current config; nothing was saved");
      } else {
         SeraphConfigScreen seraphConfigScreen = this;

         Object result;
         try {
            result = seraphConfigScreen;
            result = KotlinInterop.constructResult(((SeraphConfigScreen)result).ultralightView.evaluateScript("window.seraphUiGetConfig()"));
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure != null) {
            SeraphInitializer.getLogger().error("Failed to read the config from JS", failure);
         }

         String config = (String)(KotlinInterop.getOrNull(result));
         result = this;

         Object pluginsResult;
         try {
            pluginsResult = (SeraphConfigScreen)result;
            pluginsResult = KotlinInterop.constructResult(((SeraphConfigScreen)pluginsResult).ultralightView.evaluateScript("window.seraphUiGetPlugins()"));
         } catch (Throwable throwable) {
            pluginsResult = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         failure = KotlinInterop.exceptionOrNullResult(pluginsResult);
         if (failure != null) {
            SeraphInitializer.getLogger().error("Failed to read the plugin list from JS", failure);
         }

         String pluginsJson = (String)(KotlinInterop.getOrNull(pluginsResult));
         JsConfigSetter.INSTANCE.applyConfig(config, pluginsJson, true);
      }
   }

   private final void createTexture() {
      GL11.glEnable(3553);
      this.textureId = GL11.glGenTextures();
      GL11.glBindTexture(3553, this.textureId);
      GL11.glTexParameterf(3553, 10241, 9728.0F);
      GL11.glTexParameterf(3553, 10240, 9728.0F);
      GL11.glTexParameterf(3553, 10243, 33071.0F);
      GL11.glTexParameterf(3553, 10242, 33071.0F);
      GL11.glBindTexture(3553, 0);
      GL11.glDisable(3553);
   }
}
