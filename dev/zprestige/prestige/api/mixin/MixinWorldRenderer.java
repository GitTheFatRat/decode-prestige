package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_243;
import net.minecraft.class_4587;
import net.minecraft.class_4604;
import net.minecraft.class_761;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_761.class})
public class MixinWorldRenderer {
   @Shadow
   private class_4604 field_27740;
   private static final long a = .d2.a(7481908704570490141L, 3144731991633267288L, MethodHandles.lookup().lookupClass()).a(44343298240414L);
   private static final long b;

   @Inject(
      at = {@At("RETURN")},
      method = {"setupFrustum"}
   )
   private void onUpdateFrustum(class_4587 var1, class_243 var2, Matrix4f var3, CallbackInfo var4) {
      long var5 = a ^ 128853152366455L;
      long var7 = var5 ^ 127859244385662L;
      long var9 = var5 ^ 28827983081917L;
      long var11 = var5 ^ 26008351597712L;

      try {
         if (Prestige.a.a(new Object[]{var9})) {
            return;
         }
      } catch (RuntimeException var14) {
         throw var14.ã<invokedynamic>(var14, 4433421813491809791L, var5);
      }

      .aS var13 = new .aS(var11, this.field_27740);
      var13.b(new Object[]{var7});
   }

   @ModifyVariable(
      method = {"getLightmapCoordinates(Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/block/BlockState;Lnet/minecraft/util/math/BlockPos;)I"},
      at = @At("STORE"),
      ordinal = 0
   )
   private static int getLightmapCoordinatesModifySkyLight(int var0) {
      long var1 = a ^ 32531509214948L;
      long var3 = var1 ^ 130315428130356L;
      long var5 = var1 ^ 31813619991789L;
      long var7 = var1 ^ 126025797464110L;

      try {
         if (Prestige.a.a(new Object[]{var7})) {
            return var0;
         }
      } catch (RuntimeException var11) {
         throw var11.ã<invokedynamic>(var11, 4329583224066325612L, var1);
      }

      .ar var9 = new .ar(var3);

      try {
         return var9.b(new Object[]{var5}) ? Math.max((int)b, var0) : var0;
      } catch (RuntimeException var10) {
         throw var10.ã<invokedynamic>(var10, 4329583224066325612L, var1);
      }
   }

   static {
      long var0 = a ^ 1544690703585L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 823931725795314931L;
      byte[] var6 = var2.doFinal(new byte[]{(byte)((int)(var4 >>> 56)), (byte)((int)(var4 >>> 48)), (byte)((int)(var4 >>> 40)), (byte)((int)(var4 >>> 32)), (byte)((int)(var4 >>> 24)), (byte)((int)(var4 >>> 16)), (byte)((int)(var4 >>> 8)), (byte)((int)var4)});
      long var7 = ((long)var6[0] & 255L) << 56 | ((long)var6[1] & 255L) << 48 | ((long)var6[2] & 255L) << 40 | ((long)var6[3] & 255L) << 32 | ((long)var6[4] & 255L) << 24 | ((long)var6[5] & 255L) << 16 | ((long)var6[6] & 255L) << 8 | (long)var6[7] & 255L;
      boolean var10001 = true;
      b = var7;
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
