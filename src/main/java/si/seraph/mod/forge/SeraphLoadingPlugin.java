package si.seraph.mod.forge;

import java.lang.reflect.Field;
import java.util.Map;

import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin.SortingIndex;
import net.minecraftforge.fml.relauncher.IFMLLoadingPlugin;

@SortingIndex(1001)
public class SeraphLoadingPlugin implements IFMLLoadingPlugin {
   @Override
   public String[] getASMTransformerClass() {
      return new String[]{"si.seraph.mod.forge.SeraphClassTransformer"};
   }

   @Override
   public String getModContainerClass() {
      return null;
   }

   @Override
   public String getSetupClass() {
      return null;
   }

   @Override
   public void injectData(Map<String, Object> injectionData) {
   }

   @Override
   public String getAccessTransformerClass() {
      return null;
   }

   static {
      try {
         Field field = Class.forName("javax.crypto.JceSecurity").getDeclaredField("isRestricted");
         field.setAccessible(true);
         field.set(null, false);
      } catch (Exception exception) {
      }
   }
}
