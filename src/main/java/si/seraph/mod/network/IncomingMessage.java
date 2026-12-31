package si.seraph.mod.network;

import kotlinx.serialization.Serializable;
import kotlinx.serialization.json.JsonClassDiscriminator;
import org.jetbrains.annotations.NotNull;

@Serializable
@JsonClassDiscriminator(
   discriminator = "type"
)
public interface IncomingMessage {
   @NotNull
   IncomingMessageCompanion Companion = IncomingMessageCompanion.INSTANCE;

   int getVersion();
}
