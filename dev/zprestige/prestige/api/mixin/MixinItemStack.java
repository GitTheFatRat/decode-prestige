package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1799;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1799.class})
public class MixinItemStack {
   private static final long a = .d2.a(6556575240809480051L, -1336285727953581647L, MethodHandles.lookup().lookupClass()).a(97522120732189L);

   @Inject(
      method = {"getBobbingAnimationTime"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void stopBobbingAnimation(CallbackInfoReturnable var1) {
      long var2 = a ^ 6750128451765L;
      long var4 = var2 ^ 44727521834875L;
      long var10001 = var2 ^ 78846149817309L;
      int var6 = (int)((var2 ^ 78846149817309L) >>> 32);
      int var7 = (int)(var10001 << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var2 ^ 77912676746168L;

      try {
         if (Prestige.a.a(new Object[]{var9})) {
            return;
         }
      } catch (RuntimeException var12) {
         throw var12.ã<invokedynamic>(var12, 1147313991678647138L, var2);
      }

      try {
         if ((new .aj(var6, (char)var7, (char)var8)).b(new Object[]{var4})) {
            var1.setReturnValue(0);
         }

      } catch (RuntimeException var11) {
         throw var11.ã<invokedynamic>(var11, 1147313991678647138L, var2);
      }
   }

   @Inject(
      method = {"setBobbingAnimationTime"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void setBobbingAnimationTime(int var1, CallbackInfo var2) {
      long var3 = a ^ 60753298616445L;
      long var5 = var3 ^ 28378623555507L;
      long var10001 = var3 ^ 130667216778005L;
      int var7 = (int)((var3 ^ 130667216778005L) >>> 32);
      int var8 = (int)(var10001 << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      long var10 = var3 ^ 131661897499504L;

      try {
         if (Prestige.a.a(new Object[]{var10})) {
            return;
         }
      } catch (RuntimeException var13) {
         throw var13.ã<invokedynamic>(var13, 5702721089052679082L, var3);
      }

      try {
         if ((new .aj(var7, (char)var8, (char)var9)).b(new Object[]{var5})) {
            var2.cancel();
         }

      } catch (RuntimeException var12) {
         throw var12.ã<invokedynamic>(var12, 5702721089052679082L, var3);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
