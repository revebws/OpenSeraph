package si.seraph.mod.overlay;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

import si.seraph.mod.api.CustomTagSchema;
import si.seraph.mod.util.FutureUtil;
import si.seraph.mod.util.KotlinInterop;

public final class CustomTagsCallback implements Function2<List<? extends CustomTagSchema>, Throwable, Unit> {
   final PlayerData playerData;

   public CustomTagsCallback(PlayerData playerData) {
      this.playerData = playerData;
   }

   public final Unit invoke(List<? extends CustomTagSchema> value, Throwable throwable) {
      if (throwable != null) {
         Object result = KotlinInterop.constructResult(ResultKt.createFailure(FutureUtil.unwrapCompletion(throwable)));
         ConcurrentLinkedQueue customTags = this.playerData.getCustomTags();
         List fallbackTags = (List)(KotlinInterop.getOrNull(result));
         customTags.addAll(fallbackTags != null ? fallbackTags : CollectionsKt.emptyList());
      } else {
         Object result = KotlinInterop.constructResult(value);
         ConcurrentLinkedQueue customTags = this.playerData.getCustomTags();
         List fetchedTags = (List)(KotlinInterop.getOrNull(result));
         customTags.addAll(fetchedTags != null ? fetchedTags : CollectionsKt.emptyList());
      }
      return Unit.INSTANCE;
   }
}
