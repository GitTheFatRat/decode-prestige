package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1309;
import net.minecraft.class_1937;
import net.minecraft.class_243;
import net.minecraft.class_3532;
import net.minecraft.class_8149;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(
   value = {class_1309.class},
   priority = 999
)
public abstract class MixinLivingEntity extends class_1297 implements class_8149 {
   private static final long a = .d2.a(-7173446554918268918L, -7427302999800332504L, MethodHandles.lookup().lookupClass()).a(63734439857429L);

   public MixinLivingEntity(class_1299 var1, class_1937 var2) {
      super(var1, var2);
   }

   @Shadow
   protected abstract float method_6106();

   @Overwrite
   public void method_6043() {
      long var1 = a ^ 62836878062005L;
      long var3 = var1 ^ 61072482613593L;
      long var10001 = var1 ^ 22721808261543L;
      int var5 = (int)((var1 ^ 22721808261543L) >>> 32);
      int var6 = (int)(var10001 << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var1 ^ 105272048332083L;
      long var10 = var1 ^ 98930524589466L;
      class_243 var12 = this.method_18798();
      this.method_18800(var12.field_1352, (double)this.method_6106(), var12.field_1350);
      if (this.method_5624()) {
         float var13 = this.method_36454();
         if (!Prestige.a.a(new Object[]{var10})) {
            .az var14 = new .az(var5, var13, (char)var6, (short)var7);
            if (var14.b(new Object[]{var3})) {
               var13 = var14.a(new Object[]{var8});
            }
         }

         float var15 = var13 * ((float)Math.PI / 180F);
         this.method_18799(this.method_18798().method_1031((double)(-class_3532.method_15374(var15) * 0.2F), (double)0.0F, (double)(class_3532.method_15362(var15) * 0.2F)));
      }

      this.field_6007 = true;
   }
}
