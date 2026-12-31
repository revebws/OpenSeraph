package si.seraph.mod.network;

import java.lang.annotation.Annotation;

import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import org.jetbrains.annotations.NotNull;

public final class OutgoingMessageCompanion {
   static final OutgoingMessageCompanion INSTANCE = new OutgoingMessageCompanion();

   private OutgoingMessageCompanion() {
   }

   @NotNull
   public final KSerializer<OutgoingMessage> serializer() {
      KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(OutgoingMessage.class);
      KClass[] kClass = new KClass[]{
         Reflection.getOrCreateKotlinClass(KeepAlive.class),
         Reflection.getOrCreateKotlinClass(PlayerFetch.class),
         Reflection.getOrCreateKotlinClass(PlayersFetch.class),
         Reflection.getOrCreateKotlinClass(ReportFetch.class),
         Reflection.getOrCreateKotlinClass(ReportsFetch.class),
         Reflection.getOrCreateKotlinClass(UpdateSubscribe.class)
      };
      KSerializer[] kSerializers = new KSerializer[]{
         KeepAliveSerializer.INSTANCE,
         PlayerFetchSerializer.INSTANCE,
         PlayersFetchSerializer.INSTANCE,
         ReportFetchSerializer.INSTANCE,
         ReportsFetchSerializer.INSTANCE,
         UpdateSubscribeSerializer.INSTANCE
      };
      Annotation[] annotations = new Annotation[]{new JsonClassDiscriminatorImpl("action")};
      return new SealedClassSerializer<>("si.seraph.B.V.R.YX", orCreateKotlinClass, kClass, kSerializers, annotations);
   }
}
