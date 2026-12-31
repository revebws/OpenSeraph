package si.seraph.mod.config;

import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

public final class DefaultColorConfigs {
   @NotNull
   private static final WebsocketColorConfig websocketColorConfig;
   @NotNull
   private static final WebsocketColorConfig defaultHealthColors;
   @NotNull
   private static final WebsocketColorConfig defaultNwLevelColors = new WebsocketColorConfig(5592575, CollectionsKt.emptyList());
   @NotNull
   private static final WebsocketColorConfig defaultWinsColors;
   @NotNull
   private static final WebsocketColorConfig defaultKdrColors;
   @NotNull
   private static final WebsocketColorConfig defaultWlrColors;
   @NotNull
   private static final WebsocketColorConfig defaultWinstreakColors;
   @NotNull
   private static final WebsocketColorConfig defaultPlainColors = new WebsocketColorConfig(11184810, CollectionsKt.emptyList());

   public static final WebsocketColorConfig getWebsocketColorConfig() {
      return websocketColorConfig;
   }

   public static final WebsocketColorConfig getDefaultNwLevelColors() {
      return defaultNwLevelColors;
   }

   public static final WebsocketColorConfig getDefaultHealthColors() {
      return defaultHealthColors;
   }

   public static final WebsocketColorConfig getDefaultWinsColors() {
      return defaultWinsColors;
   }

   public static final WebsocketColorConfig getDefaultWinstreakColors() {
      return defaultWinstreakColors;
   }

   public static final WebsocketColorConfig getDefaultKdrColors() {
      return defaultKdrColors;
   }

   public static final WebsocketColorConfig getDefaultWlrColors() {
      return defaultWlrColors;
   }

   public static final WebsocketColorConfig getDefaultPlainColors() {
      return defaultPlainColors;
   }

   static {
      WebsocketColorRule[] websocketColorRules = new WebsocketColorRule[]{
         new WebsocketColorRule(ThresholdOperator.LTE, 80.0, 65280),
         new WebsocketColorRule(ThresholdOperator.LTE, 100.0, 11206400),
         new WebsocketColorRule(ThresholdOperator.LTE, 150.0, 16776960),
         new WebsocketColorRule(ThresholdOperator.LTE, 200.0, 16755200)
      };
      websocketColorConfig = new WebsocketColorConfig(16711680, CollectionsKt.listOf(websocketColorRules));
      websocketColorRules = new WebsocketColorRule[]{
         new WebsocketColorRule(ThresholdOperator.GTE, 20.0, 43520),
         new WebsocketColorRule(ThresholdOperator.GTE, 16.0, 5635925),
         new WebsocketColorRule(ThresholdOperator.GTE, 11.0, 16777045),
         new WebsocketColorRule(ThresholdOperator.GTE, 6.0, 16733525)
      };
      defaultHealthColors = new WebsocketColorConfig(11141120, CollectionsKt.listOf(websocketColorRules));
      websocketColorRules = new WebsocketColorRule[]{
         new WebsocketColorRule(ThresholdOperator.GTE, 30000.0, 11141290),
         new WebsocketColorRule(ThresholdOperator.GTE, 15000.0, 16733695),
         new WebsocketColorRule(ThresholdOperator.GTE, 7500.0, 11141120),
         new WebsocketColorRule(ThresholdOperator.GTE, 4500.0, 16733525),
         new WebsocketColorRule(ThresholdOperator.GTE, 2250.0, 16755200),
         new WebsocketColorRule(ThresholdOperator.GTE, 1500.0, 16777045),
         new WebsocketColorRule(ThresholdOperator.GTE, 450.0, 43520),
         new WebsocketColorRule(ThresholdOperator.GTE, 300.0, 5635925),
         new WebsocketColorRule(ThresholdOperator.GTE, 150.0, 16777215)
      };
      defaultWinsColors = new WebsocketColorConfig(11184810, CollectionsKt.listOf(websocketColorRules));
      websocketColorRules = new WebsocketColorRule[]{
         new WebsocketColorRule(ThresholdOperator.GTE, 100.0, 11141290),
         new WebsocketColorRule(ThresholdOperator.GTE, 50.0, 16733695),
         new WebsocketColorRule(ThresholdOperator.GTE, 30.0, 11141120),
         new WebsocketColorRule(ThresholdOperator.GTE, 20.0, 16733525),
         new WebsocketColorRule(ThresholdOperator.GTE, 10.0, 16755200),
         new WebsocketColorRule(ThresholdOperator.GTE, 7.0, 16777045),
         new WebsocketColorRule(ThresholdOperator.GTE, 5.0, 43520),
         new WebsocketColorRule(ThresholdOperator.GTE, 3.0, 5635925),
         new WebsocketColorRule(ThresholdOperator.GTE, 1.0, 16777215)
      };
      defaultKdrColors = new WebsocketColorConfig(11184810, CollectionsKt.listOf(websocketColorRules));
      websocketColorRules = new WebsocketColorRule[]{
         new WebsocketColorRule(ThresholdOperator.GTE, 30.0, 11141290),
         new WebsocketColorRule(ThresholdOperator.GTE, 15.0, 16733695),
         new WebsocketColorRule(ThresholdOperator.GTE, 9.0, 11141120),
         new WebsocketColorRule(ThresholdOperator.GTE, 6.0, 16733525),
         new WebsocketColorRule(ThresholdOperator.GTE, 3.0, 16755200),
         new WebsocketColorRule(ThresholdOperator.GTE, 2.1, 16777045),
         new WebsocketColorRule(ThresholdOperator.GTE, 1.5, 43520),
         new WebsocketColorRule(ThresholdOperator.GTE, 0.9, 5635925),
         new WebsocketColorRule(ThresholdOperator.GTE, 0.3, 16777215)
      };
      defaultWlrColors = new WebsocketColorConfig(11184810, CollectionsKt.listOf(websocketColorRules));
      websocketColorRules = new WebsocketColorRule[]{
         new WebsocketColorRule(ThresholdOperator.GTE, 1000.0, 11141290),
         new WebsocketColorRule(ThresholdOperator.GTE, 750.0, 16733695),
         new WebsocketColorRule(ThresholdOperator.GTE, 500.0, 11141120),
         new WebsocketColorRule(ThresholdOperator.GTE, 350.0, 16733525),
         new WebsocketColorRule(ThresholdOperator.GTE, 200.0, 16755200),
         new WebsocketColorRule(ThresholdOperator.GTE, 100.0, 16777045),
         new WebsocketColorRule(ThresholdOperator.GTE, 50.0, 43520),
         new WebsocketColorRule(ThresholdOperator.GTE, 25.0, 16777215)
      };
      defaultWinstreakColors = new WebsocketColorConfig(11184810, CollectionsKt.listOf(websocketColorRules));
   }
}
