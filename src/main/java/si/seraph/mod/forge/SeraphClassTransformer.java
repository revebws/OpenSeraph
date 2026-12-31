package si.seraph.mod.forge;

import net.minecraft.launchwrapper.IClassTransformer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import si.seraph.mod.asm.TransformerRegistry;
import si.seraph.mod.forge.compat.ForceDisableTransformer;
import si.seraph.mod.forge.compat.VanillaHudTabListTransformer;
import si.seraph.mod.platform.ClientType;

public class SeraphClassTransformer extends TransformerRegistry implements IClassTransformer {
   private static final Logger logger = LogManager.getLogger(SeraphClassTransformer.class);
   private static final String TRANSFORM_FAILED_MESSAGE = "failed to transform {}";

   public SeraphClassTransformer() {
      super(ClientType.Forge);
      this.register(new ForceDisableTransformer());
      this.register(new VanillaHudTabListTransformer());
   }

   @Override
   public byte[] transform(String name, String transformedName, byte[] basicClass) {
      try {
         if (basicClass == null) {
            return null;
         } else {
            byte[] transformed = super.transformClass(transformedName.replace('.', '/'), basicClass);
            return transformed != null ? transformed : basicClass;
         }
      } catch (Throwable throwable) {
         logger.fatal(TRANSFORM_FAILED_MESSAGE, transformedName, throwable);
         FMLCommonHandler.instance().exitJava(1, false);
         return basicClass;
      }
   }
}
