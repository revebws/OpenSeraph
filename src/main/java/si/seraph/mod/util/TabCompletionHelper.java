package si.seraph.mod.util;

import java.lang.reflect.Field;

import kotlin.jvm.internal.Intrinsics;
import lombok.SneakyThrows;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import org.jetbrains.annotations.NotNull;

public final class TabCompletionHelper {
   @NotNull
   public static final TabCompletionHelper INSTANCE = new TabCompletionHelper();
   public static Field field;
   public static Field value;
   public static Field inputField;
   public static Field waitingOnAutocompleteField;

   private TabCompletionHelper() {
   }

   @NotNull
   public final Field getHeaderField() {
      if (field != null) {
         return field;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("header");
         return null;
      }
   }

   public final void setField(@NotNull Field value) {
      field = value;
   }

   @NotNull
   public final Field getFooterField() {
      if (value != null) {
         return value;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("footer");
         return null;
      }
   }

   public final void setValue(@NotNull Field value) {
      TabCompletionHelper.value = value;
   }

   @NotNull
   public final Field getInputField() {
      if (inputField != null) {
         return inputField;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("inputField");
         return null;
      }
   }

   public final void setInputField(@NotNull Field value) {
      inputField = value;
   }

   @NotNull
   public final Field getWaitingOnAutocompleteField() {
      if (waitingOnAutocompleteField != null) {
         return waitingOnAutocompleteField;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("waitingOnAutocomplete");
         return null;
      }
   }

   public final void setWaitingOnAutocompleteField(@NotNull Field value) {
      waitingOnAutocompleteField = value;
   }

   @SneakyThrows
   public final void initFields() {
      String obfuscatedName = "field_175256_i";
      Field value = GuiPlayerTabOverlay.class.getDeclaredField(obfuscatedName);
      value.setAccessible(true);
      this.setField(value);
      obfuscatedName = "field_175255_h";
      value = GuiPlayerTabOverlay.class.getDeclaredField(obfuscatedName);
      value.setAccessible(true);
      this.setValue(value);
      obfuscatedName = "field_146415_a";
      value = GuiChat.class.getDeclaredField(obfuscatedName);
      value.setAccessible(true);
      this.setInputField(value);
      obfuscatedName = "field_146414_r";
      value = GuiChat.class.getDeclaredField(obfuscatedName);
      value.setAccessible(true);
      this.setWaitingOnAutocompleteField(value);
   }

   @SneakyThrows
   private final <T> Field findDeclaredField(String fieldName) {
      Intrinsics.reifiedOperationMarker(4, "T");
      Field field = Object.class.getDeclaredField(fieldName);
      Field accessibleField = field;
      accessibleField.setAccessible(true);
      return field;
   }
}
