package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1297;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_898;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_898.class})
public class MixinEntityRenderDispatcher {
   private static final long a = .d2.a(2620892102742992292L, 1851983742165025383L, MethodHandles.lookup().lookupClass()).a(193727442306033L);

   @Inject(
      method = {"renderHitbox"},
      at = {@At("HEAD")}
   )
   private static void renderHitbox(class_4587 var0, class_4588 var1, class_1297 var2, float var3, CallbackInfo var4) {
      long var5 = a ^ 61810568324649L;
      long var7 = var5 ^ 25158268111112L;
      long var10001 = var5 ^ 55947727723503L;
      int var9 = (int)((var5 ^ 55947727723503L) >>> 32);
      int var10 = (int)(var10001 << 32 >>> 56);
      int var11 = (int)(var10001 << 40 >>> 40);
      long var12 = var5 ^ 132560286219723L;

      try {
         if (Prestige.a.a(new Object[]{var12})) {
            return;
         }
      } catch (RuntimeException var15) {
         throw var15.ã<invokedynamic>(var15, -5622378009814004105L, var5);
      }

      .av var14 = new .av(var9, (byte)var10, var2, var11);
      var14.b(new Object[]{var7});
   }

   @Inject(
      method = {"renderHitbox"},
      at = {@At("RETURN")}
   )
   private static void renderHitboxReturn(class_4587 var0, class_4588 var1, class_1297 var2, float var3, CallbackInfo var4) {
      long var5 = a ^ 51894294397242L;
      long var7 = var5 ^ 2080604319259L;
      long var10001 = var5 ^ 41676892798204L;
      int var9 = (int)((var5 ^ 41676892798204L) >>> 32);
      int var10 = (int)(var10001 << 32 >>> 56);
      int var11 = (int)(var10001 << 40 >>> 40);
      long var12 = var5 ^ 122689646320344L;

      try {
         if (Prestige.a.a(new Object[]{var12})) {
            return;
         }
      } catch (RuntimeException var15) {
         throw var15.ã<invokedynamic>(var15, -7572138698798683804L, var5);
      }

      .av var14 = new .av(var9, (byte)var10, (class_1297)null, var11);
      var14.b(new Object[]{var7});
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
