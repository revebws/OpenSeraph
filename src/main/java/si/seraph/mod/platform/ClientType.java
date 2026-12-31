package si.seraph.mod.platform;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum ClientType {
   Lunar,
   Badlion,
   Forge;

   private static final ClientType[] clientTypes = createEntries();
   private static final EnumEntries enumEntries = EnumEntriesKt.enumEntries(clientTypes);

   @NotNull
   public static EnumEntries<ClientType> getEnumEntries() {
      return enumEntries;
   }

   private static final ClientType[] createEntries() {
      return new ClientType[]{Lunar, Badlion, Forge};
   }
}
