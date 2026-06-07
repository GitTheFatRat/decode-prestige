package dev.zprestige.prestige.api.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_243;
import net.minecraft.class_3726;
import net.minecraft.class_3959;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({class_3959.class})
public class MixinRaycastContext implements .be {
   @Shadow
   @Final
   @Mutable
   private class_243 field_17553;
   @Shadow
   @Final
   @Mutable
   private class_243 field_17554;
   @Shadow
   @Final
   @Mutable
   private class_3959.class_3960 field_17555;
   @Shadow
   @Final
   @Mutable
   private class_3959.class_242 field_17556;
   @Shadow
   @Final
   @Mutable
   private class_3726 field_17557;

   public void set(class_243 var1, class_243 var2, class_3959.class_3960 var3, class_3959.class_242 var4, class_1297 var5) {
      this.field_17553 = var1;
      this.field_17554 = var2;
      this.field_17555 = var3;
      this.field_17556 = var4;
      this.field_17557 = class_3726.method_16195(var5);
   }
}
