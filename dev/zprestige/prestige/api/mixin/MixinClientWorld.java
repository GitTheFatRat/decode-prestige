package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1297;
import net.minecraft.class_638;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_638.class})
public abstract class MixinClientWorld {
   private static final long a = .d2.a(-6548791150511716185L, -5401001799789849042L, MethodHandles.lookup().lookupClass()).a(169287083598022L);

   @Shadow
   public abstract @Nullable class_1297 method_8469(int var1);

   @Inject(
      method = {"addEntity"},
      at = {@At("TAIL")}
   )
   private void onAddEntity(class_1297 var1, CallbackInfo var2) {
      long var3 = a ^ 17763994692921L;
      long var5 = var3 ^ 73899658742172L;
      long var10001 = var3 ^ 81257931833472L;
      int var7 = (int)((var3 ^ 81257931833472L) >>> 48);
      int var8 = (int)(var10001 << 16 >>> 48);
      int var9 = (int)(var10001 << 32 >>> 32);
      long var10 = var3 ^ 49785642925407L;

      try {
         if (Prestige.a.a(new Object[]{var10})) {
            return;
         }
      } catch (RuntimeException var13) {
         throw var13.ã<invokedynamic>(var13, 8142618890022910602L, var3);
      }

      if (var1 != null) {
         .an var12 = new .an((short)var7, var1, .g.PRE, (short)var8, var9);
         var12.b(new Object[]{var5});
      }

   }

   @Inject(
      method = {"removeEntity"},
      at = {@At("HEAD")}
   )
   private void onRemoveEntity(int var1, class_1297.class_5529 var2, CallbackInfo var3) {
      long var4 = a ^ 86945995232648L;
      long var6 = var4 ^ 30845034721581L;
      long var10001 = var4 ^ 25138034079793L;
      int var8 = (int)((var4 ^ 25138034079793L) >>> 48);
      int var9 = (int)(var10001 << 16 >>> 48);
      int var10 = (int)(var10001 << 32 >>> 32);
      long var11 = var4 ^ 125877676492270L;

      try {
         if (Prestige.a.a(new Object[]{var11})) {
            return;
         }
      } catch (RuntimeException var15) {
         throw var15.ã<invokedynamic>(var15, -8524967170767224261L, var4);
      }

      class_1297 var13 = this.method_8469(var1);
      if (var13 != null) {
         .an var14 = new .an((short)var8, var13, .g.POST, (short)var9, var10);
         var14.b(new Object[]{var6});
      }

   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
