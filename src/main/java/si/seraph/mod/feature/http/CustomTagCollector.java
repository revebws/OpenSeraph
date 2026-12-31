package si.seraph.mod.feature.http;

import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

import si.seraph.mod.api.CustomTagSchema;

final class CustomTagCollector implements Function1<List<CustomTagSchema>, Unit> {
   final ConcurrentLinkedQueue<CustomTagSchema> collectedTags;

   CustomTagCollector(ConcurrentLinkedQueue<CustomTagSchema> collectedTags) {
      this.collectedTags = collectedTags;
   }

   public final Unit invoke(List<CustomTagSchema> tags) {
      if (tags != null) {
         this.collectedTags.addAll(tags);
      }
      return Unit.INSTANCE;
   }
}
