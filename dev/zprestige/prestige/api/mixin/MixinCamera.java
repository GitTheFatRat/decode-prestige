package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_4184.class})
public class MixinCamera {
   private static final long a = .d2.a(1999193022108824600L, -1009150226014166461L, MethodHandles.lookup().lookupClass()).a(46213994366071L);

   @ModifyArgs(
      method = {"update"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/client/render/Camera;setPos(DDD)V"
)
   )
   private void update(Args var1) {
      long var2 = a ^ 104264405592113L;
      long var4 = var2 ^ 68791640588702L;
      long var6 = var2 ^ 50109434438409L;
      long var8 = var2 ^ 87011799486591L;
      long var10 = var2 ^ 28517438592179L;
      long var12 = var2 ^ 38770255886892L;
      long var14 = var2 ^ 88928508589405L;

      try {
         if (Prestige.a.a(new Object[]{var14})) {
            return;
         }
      } catch (RuntimeException var18) {
         throw var18.ã<invokedynamic>(var18, -512637817304572764L, var2);
      }

      .al var16 = new .al((Double)var1.get(0), (Double)var1.get(1), var12, (Double)var1.get(2));

      try {
         if (var16.b(new Object[]{var4})) {
            var1.set(0, var16.a(new Object[]{var6}));
            var1.set(1, var16.b(new Object[]{var8}));
            var1.set(2, var16.c(new Object[]{var10}));
         }

      } catch (RuntimeException var17) {
         throw var17.ã<invokedynamic>(var17, -512637817304572764L, var2);
      }
   }

   @ModifyArgs(
      method = {"update"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V"
)
   )
   private void onUpdateSetRotationArgs(Args var1) {
      long var2 = a ^ 93568846382409L;
      long var4 = var2 ^ 58663050898662L;
      long var6 = var2 ^ 46240403029647L;
      long var8 = var2 ^ 45774440220278L;
      long var10 = var2 ^ 29190393870408L;
      long var12 = var2 ^ 100240428914725L;

      try {
         if (Prestige.a.a(new Object[]{var12})) {
            return;
         }
      } catch (RuntimeException var16) {
         throw var16.ã<invokedynamic>(var16, -7666616037724163620L, var2);
      }

      .aq var14 = new .aq((Float)var1.get(0), var10, (Float)var1.get(1));

      try {
         if (var14.b(new Object[]{var4})) {
            var1.set(0, var14.a(new Object[]{var6}));
            var1.set(1, var14.b(new Object[]{var8}));
         }

      } catch (RuntimeException var15) {
         throw var15.ã<invokedynamic>(var15, -7666616037724163620L, var2);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
