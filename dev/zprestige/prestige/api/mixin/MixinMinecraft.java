package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_310.class})
public class MixinMinecraft {
   @Shadow
   @Final
   private class_1041 field_1704;
   @Shadow
   public @Nullable class_746 field_1724;
   private static final long a = .d2.a(5176199898119295733L, 6457317753001777640L, MethodHandles.lookup().lookupClass()).a(95783498771131L);

   @Inject(
      method = {"tick"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void tick(CallbackInfo param1) {
      // $FF: Couldn't be decompiled
   }

   @Inject(
      method = {"getFramerateLimit"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void getFramerateLimit(CallbackInfoReturnable var1) {
      long var2 = a ^ 117131130834362L;
      long var4 = var2 ^ 84570464273226L;

      try {
         if (Prestige.a.a(new Object[]{var4})) {
            return;
         }
      } catch (RuntimeException var6) {
         throw var6.ã<invokedynamic>(var6, -8145083055149223600L, var2);
      }

      var1.setReturnValue(this.field_1704.method_16000());
   }

   @Inject(
      method = {"tick"},
      at = {@At("HEAD")}
   )
   private void run(CallbackInfo var1) {
      long var2 = a ^ 71377812533394L;
      long var4 = var2 ^ 9854186375841L;
      long var6 = var2 ^ 48974685068267L;
      long var8 = var2 ^ 112733733289570L;

      try {
         if (Prestige.a.a(new Object[]{var8})) {
            return;
         }
      } catch (RuntimeException var10) {
         throw var10.ã<invokedynamic>(var10, -5485682928478466952L, var2);
      }

      (new .at(var6)).b(new Object[]{var4});
   }

   @Inject(
      method = {"onResolutionChanged"},
      at = {@At("TAIL")}
   )
   private void captureResize(CallbackInfo var1) {
      long var2 = a ^ 31545708412013L;
      long var4 = var2 ^ 93099402462814L;
      long var6 = var2 ^ 21734969539231L;
      long var8 = var2 ^ 64724649063069L;

      try {
         if (Prestige.a.a(new Object[]{var8})) {
            return;
         }
      } catch (RuntimeException var10) {
         throw var10.ã<invokedynamic>(var10, -62579619692642169L, var2);
      }

      (new .aL(var6, this.field_1704)).b(new Object[]{var4});
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
