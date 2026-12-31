package si.seraph.mod.api;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

import si.seraph.mod.util.FutureUtil;
import si.seraph.mod.util.KotlinInterop;

public final class CollectTagsCallback implements Function2<List<? extends CustomTagSchema>, Throwable, Unit> {
   final ConcurrentLinkedQueue collectedTags;

   public CollectTagsCallback(ConcurrentLinkedQueue collectedTags) {
      this.collectedTags = collectedTags;
   }

   public final Unit invoke(List<? extends CustomTagSchema> value, Throwable throwable) {
      if (throwable != null) {
         Object result = KotlinInterop.constructResult(ResultKt.createFailure(FutureUtil.unwrapCompletion(throwable)));
         if (KotlinInterop.isSuccessResult(result)) {
            ConcurrentLinkedQueue successQueue = this.collectedTags;
            List fetchedTags = (List)(KotlinInterop.getOrNull(result));
            successQueue.addAll(fetchedTags != null ? fetchedTags : CollectionsKt.emptyList());
         } else {
            this.collectedTags.add(new CustomTagSchema("error", null, null, 16721920, null));
         }
      } else {
         Object result = KotlinInterop.constructResult(value);
         if (KotlinInterop.isSuccessResult(result)) {
            ConcurrentLinkedQueue targetQueue = this.collectedTags;
            List receivedTags = (List)(KotlinInterop.getOrNull(result));
            targetQueue.addAll(receivedTags != null ? receivedTags : CollectionsKt.emptyList());
         } else {
            this.collectedTags.add(new CustomTagSchema("error", null, null, 16721920, null));
         }
      }
      return Unit.INSTANCE;
   }
}
