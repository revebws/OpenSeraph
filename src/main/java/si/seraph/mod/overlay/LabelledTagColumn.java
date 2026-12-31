package si.seraph.mod.overlay;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

import si.seraph.mod.Seraph;
import si.seraph.mod.api.CustomTagSchema;
import si.seraph.mod.api.SeraphClientData;
import si.seraph.mod.overlay.hud.OverlayGameMode;
import si.seraph.mod.resource.ClientLogos;
import si.seraph.mod.resource.MaterialIconFont;
import si.seraph.mod.util.AsyncStates;

public final class LabelledTagColumn implements OverlayColumn {
   private final boolean showClientIcons;
   private final boolean showSeraphTags;
   private final boolean showCustomTags;
   @NotNull
   private final String label;

   public LabelledTagColumn(boolean showClientIcons, boolean showSeraphTags, boolean showCustomTags, @NotNull String label) {
      this.showClientIcons = showClientIcons;
      this.showSeraphTags = showSeraphTags;
      this.showCustomTags = showCustomTags;
      this.label = label;
   }

   public final boolean isShowClientIcons() {
      return this.showClientIcons;
   }

   public final boolean isShowSeraphTags() {
      return this.showSeraphTags;
   }

   public final boolean isShowCustomTags() {
      return this.showCustomTags;
   }

   @NotNull
   @Override
   public String getLabel() {
      return this.label;
   }

   private final Tag toTag(CustomTagSchema customTagSchema) {
      Integer iconTexture;
      label17:
      if (Seraph.INSTANCE.getSettingsView().isMdiIconRendering()) {
         String icon = customTagSchema.getIcon();
         if (icon != null) {
            String strippedIcon = StringsKt.removePrefix(icon, "mdi-");
            if (strippedIcon != null) {
               String iconName = strippedIcon;
               Optional optional = MaterialIconFont.getTextureId(iconName);
               if (optional != null) {
                  iconTexture = (Integer)optional.orElse(null);
                  break label17;
               }
            }
         }

         iconTexture = null;
      } else {
         iconTexture = null;
      }

      int color = customTagSchema.getColor() | 0xFF000000;
      String label = customTagSchema.getText();
      Integer texture = iconTexture;
      return new Tag(texture, label, color);
   }

   @NotNull
   @Override
   public OverlayCell createCell(@NotNull PlayerData data, @NotNull OverlayGameMode mode) {
      List tags = new ArrayList();
      if (this.showClientIcons) {
         List clientData = AsyncStates.getOrDefault(data.getSeraphClientData(), CollectionsKt.emptyList());
         Collection clientTags = tags;
         Iterable iterable = clientData;
         ArrayList onlineClients = new ArrayList();

         for (Object client : iterable) {
            SeraphClientData seraphClientData = (SeraphClientData)client;
            if (seraphClientData.getData().isOnline()) {
               onlineClients.add(client);
            }
         }

         iterable = onlineClients;
         onlineClients = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));

         for (Object onlineClient : iterable) {
            SeraphClientData seraphClientData = (SeraphClientData)onlineClient;
            Integer logoTexture;
            switch (LabelledTagColumnSwitchMap.ordinalMap[seraphClientData.getClientId().ordinal()]) {
               case 1:
                  logoTexture = ClientLogos.textureResource.getTextureId();
                  break;
               case 2:
                  logoTexture = ClientLogos.badlionLogo.getTextureId();
                  break;
               case 3:
                  logoTexture = ClientLogos.essentialLogo.getTextureId();
                  break;
               case 4:
                  logoTexture = ClientLogos.featherLogo.getTextureId();
                  break;
               case 5:
                  logoTexture = ClientLogos.labyLogo.getTextureId();
                  break;
               case 6:
                  logoTexture = null;
                  break;
               default:
                  throw new NoWhenBranchMatchedException();
            }

            Integer texture = logoTexture;
            onlineClients.add(new Tag(texture, null, 0, 4, null));
         }

         iterable = onlineClients;
         CollectionsKt.addAll(clientTags, iterable);
      }

      if (this.showSeraphTags) {
         List seraphTags = AsyncStates.getOrNull(data.getSeraphTagsState());
         if (seraphTags != null) {
            Iterable iterable = seraphTags;
            Collection seraphTagTarget = tags;

            for (Object seraphTag : iterable) {
               CustomTagSchema customTagSchema = (CustomTagSchema)seraphTag;
               seraphTagTarget.add(this.toTag(customTagSchema));
            }
         }
      }

      if (this.showCustomTags) {
         Iterable customTags = data.getCustomTags();
         Collection customTagTarget = tags;

         for (Object customTag : customTags) {
            CustomTagSchema customTagSchema = (CustomTagSchema)customTag;
            customTagTarget.add(this.toTag(customTagSchema));
         }
      }

      return new TagListCell(tags);
   }
}
