package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_309.class})
public class MixinKeyboard {
   private static final long a = .d2.a(5830978937236832125L, 7980162265656013363L, MethodHandles.lookup().lookupClass()).a(254487761200784L);

   @Inject(
      method = {"onKey"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onKey(long var1, int var3, int var4, int var5, int var6, CallbackInfo var7) {
      long var8 = a ^ 56788800442986L;
      long var10 = var8 ^ 15143142585785L;
      long var12 = var8 ^ 31862640518002L;
      long var14 = var8 ^ 109626033258874L;

      try {
         if (Prestige.a.a(new Object[]{var14})) {
            return;
         }
      } catch (RuntimeException var18) {
         throw var18.ã<invokedynamic>(var18, -8318508008630981679L, var8);
      }

      if (var3 != -1) {
         .aw var16 = new .aw(var3, var12, var5);

         try {
            if (var16.b(new Object[]{var10})) {
               var7.cancel();
            }
         } catch (RuntimeException var17) {
            throw var17.ã<invokedynamic>(var17, -8318508008630981679L, var8);
         }
      }

   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
