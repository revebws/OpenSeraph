package si.seraph.mod.resource;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Objects;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureUtil;

public class TextureResource {
   private final int textureId = TextureUtil.glGenTextures();
   private static final String NOT_FOUND_PREFIX = "Texture not found: ";

   public TextureResource(String path) {
      try (InputStream inputStream = ClientLogos.class.getResourceAsStream(path)) {
         Objects.requireNonNull(inputStream, NOT_FOUND_PREFIX + path);
         BufferedImage bufferedImage = TextureUtil.readBufferedImage(inputStream);
         TextureUtil.uploadTextureImage(this.textureId, bufferedImage);
      } catch (IOException iOException) {
         throw new UncheckedIOException(iOException);
      }
   }

   public void bind() {
      GlStateManager.bindTexture(this.textureId);
   }

   public int getTextureId() {
      return this.textureId;
   }
}
