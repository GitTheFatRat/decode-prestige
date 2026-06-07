package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({class_2818.class})
public class MixinWorldChunk {
   @Shadow
   @Final
   class_1937 field_12858;
   private static final long a = .d2.a(2826178461600280964L, -7998219779751862946L, MethodHandles.lookup().lookupClass()).a(146032171085854L);

   @Inject(
      at = {@At("TAIL")},
      method = {"setBlockState"}
   )
   private void onSetBlockState(class_2338 var1, class_2680 var2, boolean var3, CallbackInfoReturnable var4) {
      long var5 = a ^ 26922912057444L;
      long var7 = var5 ^ 30644508371775L;
      long var9 = var5 ^ 7238743981856L;
      long var11 = var5 ^ 129396600872956L;

      try {
         if (Prestige.a.a(new Object[]{var11})) {
            return;
         }
      } catch (RuntimeException var14) {
         throw var14.ã<invokedynamic>(var14, -3182403579729692478L, var5);
      }

      if (this.field_12858.field_9236) {
         .ai var13 = new .ai(var9, var1, var2);
         var13.b(new Object[]{var7});
      }

   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
