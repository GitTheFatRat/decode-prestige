package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_1657.class})
public class MixinPlayerEntity {
   private static final long a = .d2.a(6550890482385022220L, -17187146163296610L, MethodHandles.lookup().lookupClass()).a(102686752871071L);

   @Inject(
      method = {"resetLastAttackedTicks"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void resetLastAttackedTicks(CallbackInfo var1) {
      long var2 = a ^ 29265908168694L;
      long var4 = var2 ^ 74614223372583L;
      long var6 = var2 ^ 50225332925924L;
      long var10001 = var2 ^ 78548162459100L;
      int var8 = (int)((var2 ^ 78548162459100L) >>> 32);
      int var9 = (int)(var10001 << 32 >>> 48);
      int var10 = (int)(var10001 << 48 >>> 48);

      try {
         if (Prestige.a.a(new Object[]{var6})) {
            return;
         }
      } catch (RuntimeException var12) {
         throw var12.ã<invokedynamic>(var12, 8675573005216428631L, var2);
      }

      try {
         if ((new .aK(var8, (char)var9, var10)).b(new Object[]{var4})) {
            var1.cancel();
         }

      } catch (RuntimeException var11) {
         throw var11.ã<invokedynamic>(var11, 8675573005216428631L, var2);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
