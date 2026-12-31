package si.seraph.mod.api;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentLinkedQueue;

import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.util.BiConsumerAdapter;
import si.seraph.mod.util.ChatUtil;

public final class TagFetchCoordinator implements PlayerDataSource<List<? extends CustomTagSchema>> {
   @NotNull
   public static final TagFetchCoordinator INSTANCE = new TagFetchCoordinator();

   private TagFetchCoordinator() {
   }

   @NotNull
   public List<CustomTagSchema> fetch(@NotNull UUID id) {
      ConcurrentLinkedQueue collectedTags = new ConcurrentLinkedQueue();
      List customCubelifyApis = Seraph.INSTANCE.getSettingsView().getCustomCubelifyApis();
      ArrayList pendingFetches = new ArrayList(CollectionsKt.collectionSizeOrDefault(customCubelifyApis, 10));

      for (Object apiUrl : customCubelifyApis) {
         String url = (String)apiUrl;
         CompletableFuture completableFuture = ChatUtil.supplyAsync(Seraph.INSTANCE, () -> {
            Pair profile = ApiClient.INSTANCE.resolveProfile(id.toString());
            List tags;
            if (profile != null) {
               Pair resolved = profile;
               String name = (String)resolved.component1();
               UUID uUID = (UUID)resolved.component2();
               tags = ApiClient.INSTANCE.fetchCustomTags(url, name, uUID);
            } else {
               tags = null;
            }

            return tags;
         });
         Function2 callback = new CollectTagsCallback(collectedTags);
         pendingFetches.add(completableFuture.whenCompleteAsync(new BiConsumerAdapter(callback), Seraph.INSTANCE.getExecutorService()).exceptionally(throwable -> null));
      }

      ArrayList futures = pendingFetches;
      CompletableFuture[] completableFutures = (CompletableFuture[])futures.toArray(new CompletableFuture[0]);

      try {
         CompletableFuture.allOf(Arrays.copyOf(completableFutures, completableFutures.length)).join();
         customCubelifyApis = CollectionsKt.toList(collectedTags);
      } catch (Exception exception) {
         SeraphInitializer.getLogger().error("Error awaiting tag fetches", exception);
         customCubelifyApis = CollectionsKt.toList(collectedTags);
      }

      return customCubelifyApis;
   }
}
