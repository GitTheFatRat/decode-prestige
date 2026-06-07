package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_4603;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_4603.class})
public class MixinInGameOverlayRenderer {
   private static final long a = .d2.a(5828929239647099978L, 2792162737990487784L, MethodHandles.lookup().lookupClass()).a(132911455132730L);

   @Inject(
      method = {"renderFireOverlay"},
      at = {@At(
   value = "INVOKE",
   target = "Lnet/minecraft/client/util/math/MatrixStack;translate(FFF)V"
)},
      cancellable = true
   )
   private static void renderFireOverlay(class_310 var0, class_4587 var1, CallbackInfo var2) {
      long var3 = a ^ 84639254164802L;
      long var5 = var3 ^ 43835348859037L;
      long var7 = var3 ^ 48012997889802L;
      long var9 = var3 ^ 81018971393118L;

      try {
         if (Prestige.a.a(new Object[]{var9})) {
            return;
         }
      } catch (RuntimeException var13) {
         throw var13.ã<invokedynamic>(var13, 4622082541912871633L, var3);
      }

      .ao var11 = new .ao(var7);

      try {
         if (var11.b(new Object[]{var5})) {
            var2.cancel();
         }

      } catch (RuntimeException var12) {
         throw var12.ã<invokedynamic>(var12, 4622082541912871633L, var3);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
