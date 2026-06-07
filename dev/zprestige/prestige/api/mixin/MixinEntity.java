package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1297;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_1297.class})
public abstract class MixinEntity {
   private static final long a = .d2.a(5308661119240289848L, -4305282517267257549L, MethodHandles.lookup().lookupClass()).a(172508119740119L);

   @Shadow
   public abstract int method_5628();

   @Shadow
   public abstract class_1937 method_5770();

   @ModifyArgs(
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/entity/Entity;movementInputToVelocity(Lnet/minecraft/util/math/Vec3d;FF)Lnet/minecraft/util/math/Vec3d;"
),
      method = {"updateVelocity"}
   )
   private void movementInputToVelocity(Args var1) {
      long var2 = a ^ 76265529927614L;
      long var4 = var2 ^ 17452817412433L;
      long var10001 = var2 ^ 49470810466735L;
      int var6 = (int)((var2 ^ 49470810466735L) >>> 32);
      int var7 = (int)(var10001 << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var2 ^ 114257007043899L;
      long var11 = var2 ^ 107400113440146L;

      try {
         if (Prestige.a.a(new Object[]{var11})) {
            return;
         }
      } catch (RuntimeException var15) {
         throw var15.ã<invokedynamic>(var15, -8519735210043258360L, var2);
      }

      .az var13 = new .az(var6, (Float)var1.get(2), (char)var7, (short)var8);

      try {
         if (var13.b(new Object[]{var4})) {
            var1.set(2, var13.a(new Object[]{var9}));
         }

      } catch (RuntimeException var14) {
         throw var14.ã<invokedynamic>(var14, -8519735210043258360L, var2);
      }
   }

   @Inject(
      method = {"getBoundingBox"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void getBoundingBox(CallbackInfoReturnable var1) {
      long var2 = a ^ 139815432547499L;
      long var4 = var2 ^ 59005034199620L;
      long var6 = var2 ^ 31206481245843L;
      long var8 = var2 ^ 100999033081479L;
      long var10 = var2 ^ 132552209675626L;

      try {
         if (Prestige.a.a(new Object[]{var8})) {
            return;
         }
      } catch (RuntimeException var16) {
         throw var16.ã<invokedynamic>(var16, -9018762256256941795L, var2);
      }

      try {
         if (this.method_5770() == null) {
            return;
         }
      } catch (RuntimeException var18) {
         throw var18.ã<invokedynamic>(var18, -9018762256256941795L, var2);
      }

      class_1297 var12 = this.method_5770().method_8469(this.method_5628());

      try {
         if (var12 == null) {
            return;
         }
      } catch (RuntimeException var17) {
         throw var17.ã<invokedynamic>(var17, -9018762256256941795L, var2);
      }

      class_238 var13 = (class_238)var1.getReturnValue();
      .ak var14 = new .ak(var10, var12, var13);

      try {
         if (var14.b(new Object[]{var4})) {
            var1.setReturnValue(var14.a(new Object[]{var6}));
         }

      } catch (RuntimeException var15) {
         throw var15.ã<invokedynamic>(var15, -9018762256256941795L, var2);
      }
   }

   @Inject(
      method = {"getTargetingMargin"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void onGetTargetingMargin(CallbackInfoReturnable var1) {
      long var2 = a ^ 108228359951312L;
      long var4 = var2 ^ 104675844518276L;
      long var6 = var2 ^ 45001054192959L;
      long var8 = var2 ^ 136346589060003L;
      long var10 = var2 ^ 77636277547516L;

      try {
         if (Prestige.a.a(new Object[]{var10})) {
            return;
         }
      } catch (RuntimeException var15) {
         throw var15.ã<invokedynamic>(var15, 9056165753221889638L, var2);
      }

      try {
         if (this.method_5770() == null) {
            return;
         }
      } catch (RuntimeException var17) {
         throw var17.ã<invokedynamic>(var17, 9056165753221889638L, var2);
      }

      class_1297 var12 = this.method_5770().method_8469(this.method_5628());

      try {
         if (var12 == null) {
            return;
         }
      } catch (RuntimeException var16) {
         throw var16.ã<invokedynamic>(var16, 9056165753221889638L, var2);
      }

      .au var13 = new .au(var12, var4, 0.0F);

      try {
         if (var13.b((Object[])(new Object[]{var6}))) {
            var1.setReturnValue(var13.a(new Object[]{var8}));
         }

      } catch (RuntimeException var14) {
         throw var14.ã<invokedynamic>(var14, 9056165753221889638L, var2);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
