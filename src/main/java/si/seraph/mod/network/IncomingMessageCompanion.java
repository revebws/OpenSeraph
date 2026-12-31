package si.seraph.mod.network;

import java.lang.annotation.Annotation;

import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SealedClassSerializer;
import org.jetbrains.annotations.NotNull;

public final class IncomingMessageCompanion {
   static final IncomingMessageCompanion INSTANCE = new IncomingMessageCompanion();

   private IncomingMessageCompanion() {
   }

   @NotNull
   public final KSerializer<IncomingMessage> serializer() {
      KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(IncomingMessage.class);
      KClass[] kClass = new KClass[]{
         Reflection.getOrCreateKotlinClass(KeepAliveAck.class),
         Reflection.getOrCreateKotlinClass(PlayerPartialUpdate.class),
         Reflection.getOrCreateKotlinClass(PlayerUpdate.class),
         Reflection.getOrCreateKotlinClass(ReportUpdate.class),
         Reflection.getOrCreateKotlinClass(ReportsUpdate.class),
         Reflection.getOrCreateKotlinClass(ServerError.class),
         Reflection.getOrCreateKotlinClass(UpdateAvailable.class)
      };
      KSerializer[] kSerializers = new KSerializer[]{
         KeepAliveAckSerializer.INSTANCE,
         PlayerPartialUpdateSerializer.INSTANCE,
         PlayerUpdateSerializer.INSTANCE,
         ReportUpdateSerializer.INSTANCE,
         ReportsUpdateSerializer.INSTANCE,
         ServerErrorSerializer.INSTANCE,
         UpdateAvailableSerializer.INSTANCE
      };
      Annotation[] annotations = new Annotation[]{new JsonClassDiscriminatorImpl("type")};
      return new SealedClassSerializer<>("si.seraph.B.V.R.z", orCreateKotlinClass, kClass, kSerializers, annotations);
   }
}
