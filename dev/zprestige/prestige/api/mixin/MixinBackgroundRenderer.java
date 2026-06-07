package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1297;
import net.minecraft.class_758;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_758.class})
public class MixinBackgroundRenderer {
   private static final long a = .d2.a(-1388006899965620128L, 8901447581843606528L, MethodHandles.lookup().lookupClass()).a(105811647183887L);

   @Inject(
      method = {"getFogModifier(Lnet/minecraft/entity/Entity;F)Lnet/minecraft/client/render/BackgroundRenderer$StatusEffectFogModifier;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void onGetFogModifier(class_1297 var0, float var1, CallbackInfoReturnable var2) {
      long var3 = a ^ 127050139922484L;
      long var5 = var3 ^ 139604624611992L;
      long var7 = var3 ^ 18183707176539L;
      long var9 = var3 ^ 121584732091950L;

      try {
         if (Prestige.a.a(new Object[]{var7})) {
            return;
         }
      } catch (RuntimeException var12) {
         throw var12.ã<invokedynamic>(var12, -2039475723136689136L, var3);
      }

      try {
         if ((new .ah(var9)).b(new Object[]{var5})) {
            var2.setReturnValue((Object)null);
         }

      } catch (RuntimeException var11) {
         throw var11.ã<invokedynamic>(var11, -2039475723136689136L, var3);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
