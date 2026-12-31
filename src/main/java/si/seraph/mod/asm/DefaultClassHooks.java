package si.seraph.mod.asm;

import java.util.Arrays;
import java.util.List;

public class DefaultClassHooks {
   public static final List<ClassHook> classHooks = Arrays.asList(
      new MinecraftTransformer(),
      new ItemStackTransformer(),
      new ForgeEffectRendererTransformer(),
      new EffectRendererTransformer(),
      new EntityPlayerSPTransformer(),
      new ItemBowTransformer(),
      new SoundManagerTransformer(),
      new KeyBindingTransformer(),
      new RenderManagerTransformer(),
      new RenderGlobalTransformer(),
      new S00PacketKeepAliveTransformer(),
      new HitboxesTransformer(),
      new NetworkPlayerInfoTransformer(),
      new PlayerControllerMPTransformer(),
      new RenderEntityItemTransformer(),
      new NameTagTransformer(),
      new RendererLivingEntityTransformer(),
      new ScoreLabelTransformer(),
      new NetHandlerPlayClientTransformer(),
      new EntityRendererTransformer(),
      new LCNetHandlerClientTransformer()
   );
}
