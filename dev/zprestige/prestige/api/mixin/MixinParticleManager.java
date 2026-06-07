package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_702;
import net.minecraft.class_703;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_702.class})
public class MixinParticleManager {
   private static final long a = .d2.a(4137371184058041420L, -3954325374609532858L, MethodHandles.lookup().lookupClass()).a(84145472801875L);

   @Inject(
      method = {"addParticle(Lnet/minecraft/client/particle/Particle;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void addParticle(class_703 var1, CallbackInfo var2) {
      long var3 = a ^ 23253590140544L;
      long var5 = var3 ^ 87763506068636L;
      long var7 = var3 ^ 40123315055593L;
      long var9 = var3 ^ 36986345572447L;

      try {
         if (Prestige.a.a(new Object[]{var9})) {
            return;
         }
      } catch (RuntimeException var13) {
         throw var13.ã<invokedynamic>(var13, -8933974305541199104L, var3);
      }

      .aC var11 = new .aC(var7);

      try {
         if (var11.b(new Object[]{var5})) {
            var2.cancel();
         }

      } catch (RuntimeException var12) {
         throw var12.ã<invokedynamic>(var12, -8933974305541199104L, var3);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
