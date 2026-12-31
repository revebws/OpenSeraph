package si.seraph.mod.network;

import kotlinx.serialization.Serializable;
import kotlinx.serialization.json.JsonClassDiscriminator;
import org.jetbrains.annotations.NotNull;

@Serializable
@JsonClassDiscriminator(
   discriminator = "action"
)
public interface OutgoingMessage {
   @NotNull
   OutgoingMessageCompanion Companion = OutgoingMessageCompanion.INSTANCE;

   int getVersion();
}
