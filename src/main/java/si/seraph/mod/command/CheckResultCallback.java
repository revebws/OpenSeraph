package si.seraph.mod.command;

import java.util.concurrent.CompletableFuture;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

import si.seraph.mod.api.HypixelData;
import si.seraph.mod.api.SeraphBlacklistData;
import si.seraph.mod.util.ChatUtil;
import si.seraph.mod.util.FutureUtil;
import si.seraph.mod.util.KotlinInterop;

public final class CheckResultCallback implements Function2<Void, Throwable, Unit> {
   final CompletableFuture completableFuture;
   final CompletableFuture hypixelFuture;
   final String playerName;

   public CheckResultCallback(CompletableFuture completableFuture, CompletableFuture hypixelFuture, String playerName) {
      this.completableFuture = completableFuture;
      this.hypixelFuture = hypixelFuture;
      this.playerName = playerName;
   }

   public final Unit invoke(Void value, Throwable throwable) {
      if (throwable != null) {
         Object result = KotlinInterop.constructResult(ResultKt.createFailure(FutureUtil.unwrapCompletion(throwable)));
         Throwable failure = KotlinInterop.exceptionOrNullResult(result);
         if (failure == null) {
            SeraphBlacklistData seraphBlacklistData = (SeraphBlacklistData)this.completableFuture.join();
            HypixelData hypixelData = (HypixelData)this.hypixelFuture.join();
            String rankPrefix = hypixelData.getRankPrefix();
            if (seraphBlacklistData != null) {
               ChatUtil.sendBlacklistAlert(rankPrefix + this.playerName, seraphBlacklistData);
            } else {
               ChatUtil.sendMessage(rankPrefix + this.playerName + " §fis not blacklisted");
            }
         } else {
            Throwable error = failure;
            ChatUtil.sendMessage("Error: " + error.getMessage());
         }
      } else {
         Object result = KotlinInterop.constructResult(value);
         Throwable successError = KotlinInterop.exceptionOrNullResult(result);
         if (successError == null) {
            SeraphBlacklistData seraphBlacklistData = (SeraphBlacklistData)this.completableFuture.join();
            HypixelData hypixelData = (HypixelData)this.hypixelFuture.join();
            String rankPrefix = hypixelData.getRankPrefix();
            if (seraphBlacklistData != null) {
               ChatUtil.sendBlacklistAlert(rankPrefix + this.playerName, seraphBlacklistData);
            } else {
               ChatUtil.sendMessage(rankPrefix + this.playerName + " §fis not blacklisted");
            }
         } else {
            Throwable error = successError;
            ChatUtil.sendMessage("Error: " + error.getMessage());
         }
      }
      return Unit.INSTANCE;
   }
}
