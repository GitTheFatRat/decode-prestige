package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_1937.class})
public class MixinWorld {
   private static final long a = .d2.a(3777150276110941989L, 5688096131043598842L, MethodHandles.lookup().lookupClass()).a(137295432965430L);

   @Inject(
      at = {@At("RETURN")},
      method = {"getRainGradient(F)F"},
      cancellable = true
   )
   private void getRainGradient(float var1, CallbackInfoReturnable var2) {
      long var3 = a ^ 23241400776098L;
      long var5 = var3 ^ 24305707348758L;
      long var7 = var3 ^ 58464490627007L;
      long var9 = var3 ^ 132399218968533L;

      try {
         if (Prestige.a.a(new Object[]{var9})) {
            return;
         }
      } catch (RuntimeException var12) {
         throw var12.ã<invokedynamic>(var12, -8484777405260563336L, var3);
      }

      try {
         if ((new .aD(var7)).b(new Object[]{var5})) {
            var2.setReturnValue(0.0F);
         }

      } catch (RuntimeException var11) {
         throw var11.ã<invokedynamic>(var11, -8484777405260563336L, var3);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
