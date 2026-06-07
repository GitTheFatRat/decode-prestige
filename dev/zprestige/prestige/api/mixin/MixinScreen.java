package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_332;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_437.class})
public class MixinScreen {
   private static final long a = .d2.a(-6131912046137861290L, 1396054676660900940L, MethodHandles.lookup().lookupClass()).a(4313820561651L);

   @Inject(
      method = {"renderBackground"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderBackground(class_332 var1, int var2, int var3, float var4, CallbackInfo var5) {
      long var6 = a ^ 123298967394937L;
      long var8 = var6 ^ 56577488639670L;
      long var10 = var6 ^ 95480974410292L;
      long var12 = var6 ^ 102278144713333L;

      try {
         if (Prestige.a.a(new Object[]{var12})) {
            return;
         }
      } catch (RuntimeException var16) {
         throw var16.ã<invokedynamic>(var16, 3348444356337420343L, var6);
      }

      .ag var14 = new .ag(var10);

      try {
         if (var14.b(new Object[]{var8})) {
            var5.cancel();
         }

      } catch (RuntimeException var15) {
         throw var15.ã<invokedynamic>(var15, 3348444356337420343L, var6);
      }
   }

   @Inject(
      method = {"renderBackgroundTexture"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderBackgroundTexture(class_332 var1, CallbackInfo var2) {
      long var3 = a ^ 86898191517584L;
      long var5 = var3 ^ 13605146561375L;
      long var7 = var3 ^ 116538256482269L;
      long var9 = var3 ^ 107950589525916L;

      try {
         if (Prestige.a.a(new Object[]{var9})) {
            return;
         }
      } catch (RuntimeException var13) {
         throw var13.ã<invokedynamic>(var13, 8327489197792695774L, var3);
      }

      .ag var11 = new .ag(var7);

      try {
         if (var11.b(new Object[]{var5})) {
            var2.cancel();
         }

      } catch (RuntimeException var12) {
         throw var12.ã<invokedynamic>(var12, 8327489197792695774L, var3);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
