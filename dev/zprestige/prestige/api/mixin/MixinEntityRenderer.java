package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_2561;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_897;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {class_897.class},
   priority = 999
)
public abstract class MixinEntityRenderer {
   private static final long a = .d2.a(-1524752049398814840L, 8667549434085369026L, MethodHandles.lookup().lookupClass()).a(44081805025796L);
   private static final long b;

   @Inject(
      at = {@At("HEAD")},
      method = {"renderLabelIfPresent"},
      cancellable = true
   )
   private void renderLabelIfPresent(class_1297 var1, class_2561 var2, class_4587 var3, class_4597 var4, int var5, CallbackInfo var6) {
      long var7 = a ^ 22678534423841L;
      long var9 = var7 ^ 56371702090984L;
      long var11 = var7 ^ 6759322410335L;
      long var13 = var7 ^ 102480237066283L;

      try {
         if (Prestige.a.a(new Object[]{var13})) {
            return;
         }
      } catch (RuntimeException var17) {
         throw var17.ã<invokedynamic>(var17, -5345830646070969095L, var7);
      }

      .aJ var15 = new .aJ(var1, var11, var2);

      try {
         if (var15.b(new Object[]{var9})) {
            var6.cancel();
         }

      } catch (RuntimeException var16) {
         throw var16.ã<invokedynamic>(var16, -5345830646070969095L, var7);
      }
   }

   @Inject(
      method = {"getSkyLight"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void onGetSkyLight(class_1297 var1, class_2338 var2, CallbackInfoReturnable var3) {
      long var4 = a ^ 34318239962167L;
      long var6 = var4 ^ 90956056721191L;
      long var8 = var4 ^ 62479295766014L;
      long var10 = var4 ^ 95256424868157L;

      try {
         if (Prestige.a.a(new Object[]{var10})) {
            return;
         }
      } catch (RuntimeException var14) {
         throw var14.ã<invokedynamic>(var14, 2655365454242475503L, var4);
      }

      .ar var12 = new .ar(var6);

      try {
         if (var12.b(new Object[]{var8})) {
            var3.setReturnValue((int)b);
         }

      } catch (RuntimeException var13) {
         throw var13.ã<invokedynamic>(var13, 2655365454242475503L, var4);
      }
   }

   @Shadow
   protected abstract boolean method_3921(class_1297 var1);

   @Shadow
   protected abstract void method_3926(class_1297 var1, class_2561 var2, class_4587 var3, class_4597 var4, int var5);

   @Overwrite
   public void method_3936(class_1297 param1, float param2, float param3, class_4587 param4, class_4597 param5, int param6) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = a ^ 128433212827511L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = -2103110600633673479L;
      byte[] var6 = var2.doFinal(new byte[]{(byte)((int)(var4 >>> 56)), (byte)((int)(var4 >>> 48)), (byte)((int)(var4 >>> 40)), (byte)((int)(var4 >>> 32)), (byte)((int)(var4 >>> 24)), (byte)((int)(var4 >>> 16)), (byte)((int)(var4 >>> 8)), (byte)((int)var4)});
      long var7 = ((long)var6[0] & 255L) << 56 | ((long)var6[1] & 255L) << 48 | ((long)var6[2] & 255L) << 40 | ((long)var6[3] & 255L) << 32 | ((long)var6[4] & 255L) << 24 | ((long)var6[5] & 255L) << 16 | ((long)var6[6] & 255L) << 8 | (long)var6[7] & 255L;
      boolean var10001 = true;
      b = var7;
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
