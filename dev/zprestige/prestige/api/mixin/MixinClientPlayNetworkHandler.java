package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_2678;
import net.minecraft.class_634;
import net.minecraft.class_638;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_634.class})
public class MixinClientPlayNetworkHandler {
   @Shadow
   private class_638 field_3699;
   @Unique
   private boolean worldNotNull;
   private static final long a = .d2.a(-1217006174596663390L, -5346702471395688098L, MethodHandles.lookup().lookupClass()).a(82815588138161L);

   @Inject(
      method = {"onGameJoin"},
      at = {@At("HEAD")}
   )
   private void onGameJoinHead(class_2678 var1, CallbackInfo var2) {
      long var3 = a ^ 40223363288448L;

      MixinClientPlayNetworkHandler var10000;
      boolean var10001;
      label17: {
         try {
            var10000 = this;
            if (this.field_3699 != null) {
               var10001 = true;
               break label17;
            }
         } catch (RuntimeException var5) {
            throw var5.ã<invokedynamic>(var5, 7423372052888201664L, var3);
         }

         var10001 = false;
      }

      var10000.worldNotNull = var10001;
   }

   @Inject(
      method = {"onGameJoin"},
      at = {@At("TAIL")}
   )
   private void onGameJoinTail(class_2678 var1, CallbackInfo var2) {
      long var3 = a ^ 103278322636718L;
      long var5 = var3 ^ 8080382395411L;
      long var7 = var3 ^ 27808097658762L;
      long var9 = var3 ^ 115624163782864L;

      try {
         if (Prestige.a.a(new Object[]{var9})) {
            return;
         }
      } catch (RuntimeException var12) {
         throw var12.ã<invokedynamic>(var12, 9019413687656166382L, var3);
      }

      if (!this.worldNotNull) {
         .as var11 = new .as(var7);
         var11.b(new Object[]{var5});
      }

   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
