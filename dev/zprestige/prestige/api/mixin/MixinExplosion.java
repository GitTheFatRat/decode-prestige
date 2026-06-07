package dev.zprestige.prestige.api.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_1927;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_1927.class_4179;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({class_1927.class})
public class MixinExplosion implements .bd {
   @Shadow
   @Final
   @Mutable
   private class_1937 field_9187;
   @Shadow
   @Final
   @Mutable
   private class_1297 field_9185;
   @Shadow
   @Final
   @Mutable
   private double field_9195;
   @Shadow
   @Final
   @Mutable
   private double field_9192;
   @Shadow
   @Final
   @Mutable
   private double field_9189;
   @Shadow
   @Final
   @Mutable
   private float field_9190;
   @Shadow
   @Final
   @Mutable
   private boolean field_9186;
   @Shadow
   @Final
   @Mutable
   private class_1927.class_4179 field_9184;

   public void set(class_243 var1, float var2, boolean var3) {
      this.field_9187 = class_310.method_1551().field_1687;
      this.field_9185 = null;
      this.field_9195 = var1.field_1352;
      this.field_9192 = var1.field_1351;
      this.field_9189 = var1.field_1350;
      this.field_9190 = var2;
      this.field_9186 = var3;
      this.field_9184 = class_4179.field_18687;
   }
}
