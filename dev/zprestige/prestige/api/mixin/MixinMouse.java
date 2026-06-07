package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_312;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({class_312.class})
public class MixinMouse {
   private static final long a = .d2.a(4814908970958164146L, -2824474706728967608L, MethodHandles.lookup().lookupClass()).a(95131676284599L);

   @Redirect(
      method = {"updateMouse"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/client/network/ClientPlayerEntity;changeLookDirection(DD)V"
)
   )
   private void updateMouseChangeLookDirection(class_746 var1, double var2, double var4) {
      long var6 = a ^ 51424606723405L;
      long var8 = var6 ^ 103847381506252L;
      long var10 = var6 ^ 40058328620491L;
      long var12 = var6 ^ 52791039896591L;

      try {
         if (Prestige.a.a(new Object[]{var12})) {
            var1.method_5872(var2, var4);
            return;
         }
      } catch (RuntimeException var16) {
         throw var16.ã<invokedynamic>(var16, -2163192038250663816L, var6);
      }

      .aT var14 = new .aT(var2, var10, var4);

      try {
         if (!var14.b(new Object[]{var8})) {
            var1.method_5872(var2, var4);
         }

      } catch (RuntimeException var15) {
         throw var15.ã<invokedynamic>(var15, -2163192038250663816L, var6);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
