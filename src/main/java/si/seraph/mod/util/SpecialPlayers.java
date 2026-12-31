package si.seraph.mod.util;

import java.util.HashSet;

import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;

public final class SpecialPlayers {
   @NotNull
   private static final HashSet<String> skinOwnerNames;

   public static final HashSet getSkinOwnerNames() {
      return skinOwnerNames;
   }

   static {
      String[] names = new String[]{
         "Pickguard",
         "MysticGamerMan",
         "Tactful",
         "Blasteryaya",
         "SafeDrift48",
         "theBLRxx",
         "Ho_Bot",
         "2807",
         "Syleex",
         "Violetskyzz",
         "The_Hoster_Man",
         "roro___",
         "MHF_Mineskin",
         "Hotampa",
         "DannoBanannoXD",
         "08BED5",
         "YaOOP",
         "Miculgames",
         "MineSkin_org",
         "Megakloon",
         "AnonimYTT",
         "Mangow_",
         "Echorra",
         "imtrashsogoez",
         "Bobinho_",
         "Yeleha",
         "DoubleDeltas",
         "_JustDolt",
         "Hypigsel",
         "Terofar",
         "silentdetruction",
         "ImFatTBH",
         "gaia_link",
         "Goldapfel",
         "SkullClientSkin6",
         "PearsonInman",
         "TheIndra",
         "Serializable",
         "Beeveloper",
         "Read",
         "luxeman",
         "Februar03",
         "DancingDoggo_",
         "_JustDoIt",
         "Dethrones",
         "DiscordApp",
         "MiniDiggerTest",
         "ColbyBeeee",
         "yolo_matis",
         "Fancy_Ludwig",
         "BedwarsCutie",
         "kareth999",
         "lala25",
         "Hiddus",
         "fgab",
         "spiderman831",
         "DogyCZSK_",
         "Buggi",
         "ThanksMojang",
         "Lugi",
         "Showtronic",
         "Firebyrd88",
         "Th3m1s",
         "codename_B",
         "owoEnder",
         "_tomatoz_",
         "Loy_BloodAngel",
         "41414141h",
         "Tompkin42",
         "laurencio303",
         "theapiisbad",
         "Hagora"
      };
      skinOwnerNames = SetsKt.hashSetOf(names);
   }
}
