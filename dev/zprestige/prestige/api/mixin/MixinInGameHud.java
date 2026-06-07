package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_266;
import net.minecraft.class_329;
import net.minecraft.class_332;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_329.class})
public class MixinInGameHud {
   @Shadow
   private int field_2011;
   @Shadow
   private int field_2029;
   private static final long a = .d2.a(7075375332649090616L, 1878966731986330837L, MethodHandles.lookup().lookupClass()).a(38239004086458L);

   @Inject(
      at = {@At("HEAD")},
      method = {"render"},
      cancellable = true
   )
   private void render(class_332 param1, float param2, CallbackInfo param3) {
      // $FF: Couldn't be decompiled
   }

   @Inject(
      at = {@At("HEAD")},
      method = {"renderStatusEffectOverlay"},
      cancellable = true
   )
   private void renderStatusEffectOverlay(class_332 var1, CallbackInfo var2) {
      long var3 = a ^ 69169786034944L;
      long var5 = var3 ^ 100438775056779L;
      long var7 = var3 ^ 111729535155141L;
      long var9 = var3 ^ 58449084120392L;

      try {
         if (Prestige.a.a(new Object[]{var9})) {
            return;
         }
      } catch (RuntimeException var13) {
         throw var13.ã<invokedynamic>(var13, -5656610492276546879L, var3);
      }

      .aN var11 = new .aN(var7);

      try {
         if (var11.b(new Object[]{var5})) {
            var2.cancel();
         }

      } catch (RuntimeException var12) {
         throw var12.ã<invokedynamic>(var12, -5656610492276546879L, var3);
      }
   }

   @Inject(
      method = {"renderCrosshair"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderCrosshair(class_332 var1, CallbackInfo var2) {
      long var3 = a ^ 132098498775544L;
      long var5 = var3 ^ 32527752141683L;
      long var10001 = var3 ^ 34600048923601L;
      int var7 = (int)((var3 ^ 34600048923601L) >>> 48);
      long var8 = var10001 << 16 >>> 16;
      long var10 = var3 ^ 127427124375472L;

      try {
         if (Prestige.a.a(new Object[]{var10})) {
            return;
         }
      } catch (RuntimeException var14) {
         throw var14.ã<invokedynamic>(var14, 7171956526784262201L, var3);
      }

      .am var12 = new .am((short)var7, var8);

      try {
         if (var12.b(new Object[]{var5})) {
            var2.cancel();
         }

      } catch (RuntimeException var13) {
         throw var13.ã<invokedynamic>(var13, 7171956526784262201L, var3);
      }
   }

   @Inject(
      method = {"renderScoreboardSidebar"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void renderScoreboardSidebarHook(class_332 var1, class_266 var2, CallbackInfo var3) {
      long var4 = a ^ 59381403406610L;
      long var6 = var4 ^ 92016158442393L;
      long var8 = var4 ^ 41092724525662L;

      try {
         if ((new .aM(var8)).b(new Object[]{var6})) {
            var3.cancel();
         }

      } catch (RuntimeException var10) {
         throw var10.ã<invokedynamic>(var10, -329424321360844589L, var4);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
