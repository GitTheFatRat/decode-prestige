package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_2535;
import net.minecraft.class_2547;
import net.minecraft.class_2596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_2535.class})
public class MixinClientConnection {
   private static final long a = .d2.a(933683601777313968L, -1864944941556834866L, MethodHandles.lookup().lookupClass()).a(77176378143075L);

   @Inject(
      at = {@At("HEAD")},
      method = {"handlePacket"},
      cancellable = true
   )
   private static void handlePacket(class_2596 var0, class_2547 var1, CallbackInfo var2) {
      long var3 = a ^ 48303156237028L;
      long var5 = var3 ^ 15215544000130L;
      long var7 = var3 ^ 127638172441795L;
      long var9 = var3 ^ 109569455909441L;

      try {
         if (Prestige.a.a(new Object[]{var9})) {
            return;
         }
      } catch (RuntimeException var13) {
         throw var13.ã<invokedynamic>(var13, -6482947801742095585L, var3);
      }

      .aA var11 = new .aA(var0, var7);

      try {
         if (var11.b(new Object[]{var5})) {
            var2.cancel();
         }

      } catch (RuntimeException var12) {
         throw var12.ã<invokedynamic>(var12, -6482947801742095585L, var3);
      }
   }

   @Inject(
      at = {@At("HEAD")},
      method = {"send(Lnet/minecraft/network/packet/Packet;)V"},
      cancellable = true
   )
   private void onPacketSend(class_2596 var1, CallbackInfo var2) {
      long var3 = a ^ 226099190391L;
      long var5 = var3 ^ 41834960098833L;
      long var7 = var3 ^ 79705743598290L;
      long var10001 = var3 ^ 43903414440496L;
      int var9 = (int)((var3 ^ 43903414440496L) >>> 48);
      int var10 = (int)(var10001 << 16 >>> 32);
      int var11 = (int)(var10001 << 48 >>> 48);

      try {
         if (Prestige.a.a(new Object[]{var7})) {
            return;
         }
      } catch (RuntimeException var14) {
         throw var14.ã<invokedynamic>(var14, 7968233919905825676L, var3);
      }

      .aB var12 = new .aB((short)var9, var1, var10, var11);

      try {
         if (var12.b(new Object[]{var5})) {
            var2.cancel();
         }

      } catch (RuntimeException var13) {
         throw var13.ã<invokedynamic>(var13, 7968233919905825676L, var3);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
