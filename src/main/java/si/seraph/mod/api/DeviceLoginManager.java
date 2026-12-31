package si.seraph.mod.api;

import java.util.concurrent.atomic.AtomicBoolean;

import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import lombok.SneakyThrows;
import net.minecraft.event.ClickEvent.Action;
import net.minecraft.util.EnumChatFormatting;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.Sys;

import si.seraph.mod.SeraphInitializer;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.ClickableTextBuilder;
import si.seraph.mod.util.ComponentBuilder;
import si.seraph.mod.util.KotlinInterop;

public final class DeviceLoginManager {
   @NotNull
   public static final DeviceLoginManager INSTANCE = new DeviceLoginManager();
   @NotNull
   private static final AtomicBoolean loginInProgress = new AtomicBoolean(false);
   @Nullable
   private static volatile DeviceAuthorisation deviceAuthorisation;
   @NotNull
   private static volatile Function1<? super SeraphSession, Unit> callback = it -> Unit.INSTANCE;

   private DeviceLoginManager() {
   }

   @NotNull
   public final Function1<SeraphSession, Unit> getCallback() {
      return (Function1)callback;
   }

   public final void setCallback(@NotNull Function1<? super SeraphSession, Unit> value) {
      callback = value;
   }

   public final boolean isLoginInProgress() {
      return loginInProgress.get();
   }

   public final void startLogin() {
      if (!loginInProgress.compareAndSet(false, true)) {
         if (deviceAuthorisation != null) {
            DeviceAuthorisation pendingAuthorisation = deviceAuthorisation;
            INSTANCE.showSignInPrompt(pendingAuthorisation);
         } else {
            ChatUtil.sendMessage(EnumChatFormatting.YELLOW + "A sign in is already waiting for approval.");
         }
      } else {
         Thread thread = new Thread(() -> {
            try {
               INSTANCE.awaitApproval();
            } catch (Exception exception) {
               SeraphInitializer.getLogger().error("Seraph device sign in failed: " + exception.getMessage());
               StringBuilder stringBuilder = new StringBuilder().append(EnumChatFormatting.RED).append("Sign in failed: ");
               String exceptionMessage = exception.getMessage();
               if (exceptionMessage == null) {
                  exceptionMessage = "unknown error";
               }

               ChatUtil.sendMessage(stringBuilder.append(exceptionMessage).toString());
            } finally {
               deviceAuthorisation = null;
               loginInProgress.set(false);
            }
         }, "Seraph-DeviceLogin");
         thread.setDaemon(true);
         thread.start();
      }
   }

   @SneakyThrows
   private final void awaitApproval() {
      DeviceAuthorisation authorisation = SeraphAuthClient.INSTANCE.getDeviceAuthorisation();
      deviceAuthorisation = authorisation;
      this.showSignInPrompt(authorisation);
      long expiresAt = System.currentTimeMillis() + authorisation.getExpiresIn() * 1000;
      long pollDelayMillis = RangesKt.coerceAtLeast(authorisation.getInterval(), 1L) * 1000;

      while (System.currentTimeMillis() < expiresAt) {
         Thread.sleep(pollDelayMillis);
         DevicePollResult devicePollResult = SeraphAuthClient.INSTANCE.pollDeviceToken(authorisation.getDeviceCode());
         if (devicePollResult instanceof Granted) {
            SeraphSession seraphSession = ApiClient.INSTANCE.getSeraphSession();
            SeraphSession newSession = ApiClient.INSTANCE.applyTokenGrant(((Granted)devicePollResult).getGrant());
            this.revokeReplacedSession(seraphSession, newSession);
            ChatUtil.sendMessage(EnumChatFormatting.GREEN + "Signed in. Seraph is connected to this game.");
            callback.invoke(newSession);
            return;
         }

         if (Intrinsics.areEqual(devicePollResult, DevicePollSlowDown.INSTANCE)) {
            pollDelayMillis = RangesKt.coerceAtMost(pollDelayMillis + 5000L, 30000L);
         } else if (!Intrinsics.areEqual(devicePollResult, DevicePollPending.INSTANCE)) {
            if (devicePollResult instanceof Failed) {
               ChatUtil.sendMessage(EnumChatFormatting.RED + ((Failed)devicePollResult).getReason());
               return;
            }

            throw new NoWhenBranchMatchedException();
         }
      }

      ChatUtil.sendMessage(
         EnumChatFormatting.RED + "That sign in expired. Run " + EnumChatFormatting.YELLOW + "/seraph login" + EnumChatFormatting.RED + " to try again."
      );
   }

   private final void revokeReplacedSession(SeraphSession seraphSession, SeraphSession newSession) {
      if (seraphSession != null && !Intrinsics.areEqual(seraphSession.getRefreshToken(), newSession.getRefreshToken())) {
         Object result;
         try {
            SeraphAuthClient.INSTANCE.revokeToken(seraphSession.getRefreshToken());
            result = KotlinInterop.constructResult(Unit.INSTANCE);
         } catch (Throwable throwable) {
            result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
         }

         Throwable revokeError = KotlinInterop.exceptionOrNullResult(result);
         if (revokeError != null) {
            SeraphInitializer.getLogger().error("Could not retire the session this sign in replaced: " + revokeError.getMessage());
         }
      }
   }

   private final void showSignInPrompt(DeviceAuthorisation deviceAuthorisation) {
      CharSequence verificationUriComplete = deviceAuthorisation.getVerificationUriComplete();
      String verificationUri = (String)(StringsKt.isBlank(verificationUriComplete) ? deviceAuthorisation.getVerificationUri() : verificationUriComplete);
      ComponentBuilder componentBuilder = new ComponentBuilder();
      ComponentBuilder.append$default(componentBuilder, "To sign in, open ", EnumChatFormatting.GRAY, false, null, 12, null);
      ComponentBuilder.append$default(componentBuilder, deviceAuthorisation.getVerificationUri(), EnumChatFormatting.AQUA, false, textScope -> {
         ((ClickableTextBuilder)textScope).onClick(Action.OPEN_URL, verificationUri);
         ((ClickableTextBuilder)textScope).hoverText(EnumChatFormatting.YELLOW + "Click to open the approval page");
         return Unit.INSTANCE;
      }, 4, null);
      ChatUtil.sendComponent(componentBuilder.getIChatComponent());
      componentBuilder = new ComponentBuilder();
      ComponentBuilder.append$default(componentBuilder, "Your code: ", EnumChatFormatting.GRAY, false, null, 12, null);
      componentBuilder.append(deviceAuthorisation.getUserCode(), EnumChatFormatting.GREEN, true, textScope -> {
         textScope.onClick(Action.OPEN_URL, verificationUri);
         textScope.hoverText(EnumChatFormatting.YELLOW + "Click to open the approval page");
         return Unit.INSTANCE;
      });
      ChatUtil.sendComponent(componentBuilder.getIChatComponent());
      ChatUtil.sendMessage(EnumChatFormatting.DARK_GRAY + "Only approve a code you started yourself.");

      Object result;
      try {
         result = KotlinInterop.constructResult(Sys.openURL(verificationUri));
      } catch (Throwable throwable) {
         result = KotlinInterop.constructResult(ResultKt.createFailure(throwable));
      }

      if (KotlinInterop.exceptionOrNullResult(result) != null) {
         SeraphInitializer.getLogger().info("Could not open a browser for the sign in; the code is in chat");
      }
   }
}
