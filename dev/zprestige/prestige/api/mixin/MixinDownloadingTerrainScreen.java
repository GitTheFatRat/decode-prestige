package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_2561;
import net.minecraft.class_434;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({class_434.class})
public class MixinDownloadingTerrainScreen extends class_437 {
   private static final long a = .d2.a(-5212660333823491669L, -562066691363761016L, MethodHandles.lookup().lookupClass()).a(183193991452817L);

   protected MixinDownloadingTerrainScreen(class_2561 var1) {
      super(var1);
   }

   @Inject(
      at = {@At("HEAD")},
      method = {"tick"}
   )
   private void tick(CallbackInfo var1) {
      long var2 = a ^ 7840473026442L;
      long var10001 = var2 ^ 43991425525738L;
      int var4 = (int)((var2 ^ 43991425525738L) >>> 48);
      int var5 = (int)(var10001 << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      long var7 = var2 ^ 1472337873309L;
      long var9 = var2 ^ 122214557564254L;

      try {
         if (Prestige.a.a(new Object[]{var9})) {
            return;
         }
      } catch (RuntimeException var13) {
         throw var13.ã<invokedynamic>(var13, -1073572300519185261L, var2);
      }

      .aP var11 = new .aP((short)var4, var5, var6);

      try {
         if (var11.b(new Object[]{var7})) {
            this.method_25419();
         }

      } catch (RuntimeException var12) {
         throw var12.ã<invokedynamic>(var12, -1073572300519185261L, var2);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
