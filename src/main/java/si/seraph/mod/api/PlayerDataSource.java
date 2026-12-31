package si.seraph.mod.api;

import java.util.UUID;

import org.jetbrains.annotations.NotNull;

public interface PlayerDataSource<T> {
   T fetch(@NotNull UUID uuid);

   default boolean shouldEvict(T fetched) {
      return false;
   }

}
