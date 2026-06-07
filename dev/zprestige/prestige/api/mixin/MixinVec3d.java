package dev.zprestige.prestige.api.mixin;

import net.minecraft.class_243;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({class_243.class})
public class MixinVec3d implements .bf {
   @Shadow
   @Final
   @Mutable
   public double field_1352;
   @Shadow
   @Final
   @Mutable
   public double field_1351;
   @Shadow
   @Final
   @Mutable
   public double field_1350;

   public void set(double var1, double var3, double var5) {
      this.field_1352 = var1;
      this.field_1351 = var3;
      this.field_1350 = var5;
   }

   public void setY(double var1) {
      this.field_1351 = var1;
   }
}
