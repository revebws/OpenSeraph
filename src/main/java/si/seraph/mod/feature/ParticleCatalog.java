package si.seraph.mod.feature;

import java.util.List;

import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

public final class ParticleCatalog {
   @NotNull
   private static final List<String> HIDDEN_PARTICLES;
   @NotNull
   private static final List<String> HIDDEN_ITEMS;

   public static final List getHiddenItems() {
      return HIDDEN_ITEMS;
   }

   public static final List getHiddenParticles() {
      return HIDDEN_PARTICLES;
   }

   static {
      String[] names = new String[]{
         "splash",
         "spell",
         "mobSpell",
         "mobSpellAmbient",
         "witchMagic",
         "note",
         "lava",
         "heart",
         "reddust",
         "slime",
         "heart",
         "largesmoke",
         "explode",
         "flame",
         "happyVillager"
      };
      HIDDEN_PARTICLES = CollectionsKt.listOf(names);
      names = new String[]{
         "tile.blockDiamond",
         "tile.blockIron",
         "tile.blockGold",
         "tile.blockRedstone",
         "tile.blockCoal",
         "item.bone",
         "item.diamond",
         "item.ingotGold",
         "item.goldNugget",
         "item.slimeball",
         "item.pumpkinPie",
         "tile.blockLapis"
      };
      HIDDEN_ITEMS = CollectionsKt.listOf(names);
   }
}
