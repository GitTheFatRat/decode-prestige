package dev.zprestige.prestige.api.mixin;

import com.mojang.authlib.GameProfile;
import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1268;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_746.class})
public abstract class MixinClientPlayerEntity extends class_742 {
   @Unique
   private float y;
   @Unique
   private float p;
   private static final long a = .d2.a(6383359252720210400L, 990184158720325658L, MethodHandles.lookup().lookupClass()).a(179093264414217L);

   @Shadow
   public abstract float method_5705(float var1);

   @Shadow
   public abstract float method_5695(float var1);

   public MixinClientPlayerEntity(class_638 var1, GameProfile var2) {
      super(var1, var2);
   }

   public void method_5750(double var1, double var3, double var5) {
      long var7 = a ^ 113788643583786L;
      long var9 = var7 ^ 107720721584966L;
      long var11 = var7 ^ 19612853354211L;
      long var13 = var7 ^ 3561378933292L;
      long var15 = var7 ^ 17081793734533L;
      long var17 = var7 ^ 41626013307188L;
      long var19 = var7 ^ 137065428301796L;

      try {
         if (Prestige.a.a(new Object[]{var15})) {
            super.method_5750(var1, var3, var5);
            return;
         }
      } catch (RuntimeException var22) {
         throw var22.ã<invokedynamic>(var22, -6179846459373979075L, var7);
      }

      .aU var21 = new .aU(var1, var3, var5, var17);
      var21.b(new Object[]{var9});
      super.method_5750(var21.a(new Object[]{var19}), var21.b(new Object[]{var13}), var21.c(new Object[]{var11}));
   }

   @Inject(
      at = {@At("HEAD")},
      method = {"swingHand"},
      cancellable = true
   )
   private void swingHand(class_1268 param1, CallbackInfo param2) {
      // $FF: Couldn't be decompiled
   }

   @Inject(
      at = {@At("HEAD")},
      method = {"sendMovementPackets"}
   )
   private void sendMovementPacketsPre(CallbackInfo var1) {
      long var2 = a ^ 93848754787321L;
      long var4 = var2 ^ 92217398486933L;
      long var6 = var2 ^ 60955051393054L;
      long var8 = var2 ^ 72299346741861L;
      long var10 = var2 ^ 57775814495359L;
      long var12 = var2 ^ 67819884532566L;

      try {
         if (Prestige.a.a(new Object[]{var12})) {
            return;
         }
      } catch (RuntimeException var16) {
         throw var16.ã<invokedynamic>(var16, -6994103121096880402L, var2);
      }

      this.y = this.method_36454();
      this.p = this.method_36455();
      .ay var14 = new .ay(.g.PRE, this.y, var10, this.p);

      try {
         if (var14.b((Object[])(new Object[]{var4}))) {
            this.method_36456(var14.a(new Object[]{var6}));
            this.method_36457(var14.b(new Object[]{var8}));
         }

      } catch (RuntimeException var15) {
         throw var15.ã<invokedynamic>(var15, -6994103121096880402L, var2);
      }
   }

   @Inject(
      at = {@At("RETURN")},
      method = {"sendMovementPackets"}
   )
   private void sendMovementPacketsPost(CallbackInfo var1) {
      long var2 = a ^ 15846771254485L;
      long var4 = var2 ^ 9810944561337L;
      long var6 = var2 ^ 122839193402195L;
      long var8 = var2 ^ 112827930682490L;

      try {
         if (Prestige.a.a(new Object[]{var8})) {
            return;
         }
      } catch (RuntimeException var12) {
         throw var12.ã<invokedynamic>(var12, 7621127923433159106L, var2);
      }

      .ay var10 = new .ay(.g.POST, this.y, var6, this.p);

      try {
         if (var10.b((Object[])(new Object[]{var4}))) {
            this.method_36456(this.y);
            this.method_36457(this.p);
         }

      } catch (RuntimeException var11) {
         throw var11.ã<invokedynamic>(var11, 7621127923433159106L, var2);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
