package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1799;
import net.minecraft.class_759;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin({class_759.class})
public class MixinHeldItemRenderer {
   private static final long a = .d2.a(-2159076680615932158L, 9113060238943299404L, MethodHandles.lookup().lookupClass()).a(29565865220980L);

   @ModifyArgs(
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderFirstPersonItem(Lnet/minecraft/client/network/AbstractClientPlayerEntity;FFLnet/minecraft/util/Hand;FLnet/minecraft/item/ItemStack;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
   ordinal = 1
),
      method = {"renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider$Immediate;Lnet/minecraft/client/network/ClientPlayerEntity;I)V"}
   )
   private void renderItem(Args var1) {
      long var2 = a ^ 138932116559739L;
      long var4 = var2 ^ 32830605830039L;
      long var6 = var2 ^ 105664345628736L;
      long var10001 = var2 ^ 125890683473829L;
      int var8 = (int)((var2 ^ 125890683473829L) >>> 32);
      int var9 = (int)(var10001 << 32 >>> 48);
      int var10 = (int)(var10001 << 48 >>> 48);
      long var11 = var2 ^ 127176095437652L;

      try {
         if (Prestige.a.a(new Object[]{var11})) {
            return;
         }
      } catch (RuntimeException var15) {
         throw var15.ã<invokedynamic>(var15, -2343350221524722907L, var2);
      }

      .aI var13 = new .aI((class_1799)var1.get(5), var8, var9, var10);

      try {
         if (var13.b(new Object[]{var4})) {
            var1.set(5, var13.a(new Object[]{var6}));
         }

      } catch (RuntimeException var14) {
         throw var14.ã<invokedynamic>(var14, -2343350221524722907L, var2);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
