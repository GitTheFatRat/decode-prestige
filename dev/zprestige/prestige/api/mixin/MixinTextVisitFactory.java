package dev.zprestige.prestige.api.mixin;

import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import net.minecraft.class_5223;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({class_5223.class})
public class MixinTextVisitFactory {
   private static final long a = .d2.a(7134758719289414264L, -1026089213264082192L, MethodHandles.lookup().lookupClass()).a(60416876307344L);

   @ModifyArg(
      method = {"visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z"},
      at = @At(
   value = "INVOKE",
   target = "Lnet/minecraft/text/TextVisitFactory;visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z",
   ordinal = 0
),
      index = 0
   )
   private static String visitFormatted(String var0) {
      long var1 = a ^ 455474086442L;
      long var3 = var1 ^ 1925115265993L;
      long var5 = var1 ^ 89260397916851L;
      long var7 = var1 ^ 62319887561041L;
      long var9 = var1 ^ 2316050551332L;
      long var11 = var1 ^ 122809165084426L;

      try {
         if (var0 == null) {
            return null;
         }

         if (Prestige.a.a(new Object[]{var11})) {
            return var0;
         }
      } catch (RuntimeException var15) {
         throw var15.ã<invokedynamic>(var15, 4250757241044487107L, var1);
      }

      .ax var13 = new .ax("", var0, var7);

      try {
         if (var13.b((Object[])(new Object[]{var3}))) {
            return var0.replace(var13.a(new Object[]{var5}), var13.b(new Object[]{var9}));
         }
      } catch (RuntimeException var14) {
         throw var14.ã<invokedynamic>(var14, 4250757241044487107L, var1);
      }

      return var0;
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
