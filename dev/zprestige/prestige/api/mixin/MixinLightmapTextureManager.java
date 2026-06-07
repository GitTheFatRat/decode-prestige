package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_765;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_765.class})
public class MixinLightmapTextureManager {
   private static final long a = .d2.a(8500155308997828935L, 4338106890159984184L, MethodHandles.lookup().lookupClass()).a(118599599818250L);

   @ModifyArgs(
      method = {"update"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/client/texture/NativeImage;setColor(III)V"
)
   )
   private void update(Args var1) {
      long var2 = a ^ 106417659345611L;
      long var4 = var2 ^ 95176787219043L;
      long var6 = var2 ^ 67045813024954L;
      long var8 = var2 ^ 90760522845305L;

      try {
         if (Prestige.a.a(new Object[]{var8})) {
            return;
         }
      } catch (RuntimeException var12) {
         throw var12.ã<invokedynamic>(var12, -9188863542962863077L, var2);
      }

      .ar var10 = new .ar(var4);

      try {
         if (var10.b(new Object[]{var6})) {
            var1.set(2, -1);
         }

      } catch (RuntimeException var11) {
         throw var11.ã<invokedynamic>(var11, -9188863542962863077L, var2);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
