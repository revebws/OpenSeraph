package si.seraph.mod.resource;

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Objects;
import java.util.Optional;

import net.minecraft.client.renderer.texture.TextureUtil;

public final class MaterialIconFont {
   private static final HashMap<String, String> glyphsByName = new HashMap<>();
   private static final HashMap<String, Integer> textureIdsByName = new HashMap<>();
   private static Font font;

   public static void init() {
      loadGlyphs();

      try (InputStream inputStream = MaterialIconFont.class.getResourceAsStream("/si/seraph/mod/materialdesignicons-webfont.ttf")) {
         Objects.requireNonNull(inputStream, "materialdesignicons-webfont.ttf not found in resources");
         font = Font.createFont(0, inputStream).deriveFont(24.0F);
      } catch (IOException iOException) {
         throw new UncheckedIOException(iOException);
      } catch (FontFormatException fontFormatException) {
         throw new RuntimeException(fontFormatException);
      }
   }

   public static Optional<Integer> getTextureId(String iconName) {
      Integer cachedId = textureIdsByName.get(iconName);
      if (cachedId != null) {
         return Optional.of(cachedId);
      } else {
         String glyph = glyphsByName.get(iconName);
         if (glyph == null) {
            return Optional.empty();
         } else {
            BufferedImage bufferedImage = new BufferedImage(24, 24, 2);
            Graphics2D graphics2D = bufferedImage.createGraphics();
            graphics2D.setFont(font);
            graphics2D.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            graphics2D.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            graphics2D.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
            graphics2D.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
            graphics2D.drawString(glyph, 0, graphics2D.getFontMetrics().getAscent());
            int textureId = TextureUtil.glGenTextures();
            TextureUtil.uploadTextureImage(textureId, bufferedImage);
            textureIdsByName.put(iconName, textureId);
            return Optional.of(textureId);
         }
      }
   }

   private static void loadGlyphs() {
      try (InputStream inputStream = MaterialIconFont.class.getResourceAsStream("/si/seraph/mod/materialdesignicons.txt")) {
         Objects.requireNonNull(inputStream, "materialdesignicons.txt not found in resources");

         String line;
         try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            while ((line = bufferedReader.readLine()) != null) {
               String[] parts = line.split("=");
               glyphsByName.put(parts[0], parts[1]);
            }
         }
      } catch (IOException iOException) {
         throw new UncheckedIOException(iOException);
      }
   }

   private MaterialIconFont() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
