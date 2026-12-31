package si.seraph.mod.resource;

public final class ClientLogos {
   public static TextureResource textureResource;
   public static TextureResource badlionLogo;
   public static TextureResource essentialLogo;
   public static TextureResource featherLogo;
   public static TextureResource labyLogo;
   public static TextureResource patpatLogo;

   public static void load() {
      textureResource = new TextureResource("/si/seraph/mod/textures/lunar.png");
      badlionLogo = new TextureResource("/si/seraph/mod/textures/badlion-logo.png");
      essentialLogo = new TextureResource("/si/seraph/mod/textures/essential.png");
      featherLogo = new TextureResource("/si/seraph/mod/textures/feather.png");
      Object unused = null;
      labyLogo = new TextureResource("/si/seraph/mod/textures/laby.png");
      patpatLogo = new TextureResource("/si/seraph/mod/textures/patpat.png");
   }

   private ClientLogos() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
