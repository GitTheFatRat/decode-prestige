package dev.zprestige.prestige.api.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.datafixers.util.Pair;
import dev.zprestige.prestige.client.Prestige;
import java.lang.invoke.MethodHandles;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_3545;
import net.minecraft.class_4587;
import net.minecraft.class_5912;
import net.minecraft.class_5944;
import net.minecraft.class_757;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin(
   value = {class_757.class},
   priority = 999
)
public class MixinGameRenderer {
   @Shadow
   private int field_4007;
   @Shadow
   @Final
   class_310 field_4015;
   private static final long a = .d2.a(2561231281235422116L, 1936462487397229672L, MethodHandles.lookup().lookupClass()).a(83222667796609L);
   private static final String b;

   @Inject(
      at = {@At(
   value = "FIELD",
   target = "Lnet/minecraft/client/render/GameRenderer;renderHand:Z",
   opcode = 180,
   ordinal = 0
)},
      method = {"renderWorld"}
   )
   void render3dHook(float var1, long var2, @NotNull class_4587 var4, CallbackInfo var5) {
      long var6 = a ^ 66281764939288L;
      long var8 = var6 ^ 52040435651572L;
      long var10 = var6 ^ 82229774493401L;
      long var12 = var6 ^ 6373099601490L;
      long var14 = var6 ^ 1559100441940L;

      try {
         if (Prestige.a.a(new Object[]{var12})) {
            return;
         }
      } catch (RuntimeException var16) {
         throw var16.ã<invokedynamic>(var16, -5573586093957541190L, var6);
      }

      .bC.a(new Object[]{var10}).set(RenderSystem.getProjectionMatrix());
      .bC.b(new Object[]{var14}).set(RenderSystem.getModelViewMatrix());
      .bC.c(new Object[]{var8}).set(var4.method_23760().method_23761());
   }

   @Inject(
      at = {@At(
   value = "INVOKE",
   target = "Lnet/minecraft/util/profiler/Profiler;swap(Ljava/lang/String;)V",
   ordinal = 1
)},
      method = {"renderWorld"},
      cancellable = true
   )
   private void renderWorld(float var1, long var2, class_4587 var4, CallbackInfo var5) {
      long var6 = a ^ 114749843749854L;
      long var8 = var6 ^ 70022824204119L;
      long var10001 = var6 ^ 97629250116314L;
      int var10 = (int)((var6 ^ 97629250116314L) >>> 48);
      int var11 = (int)(var10001 << 16 >>> 32);
      int var12 = (int)(var10001 << 48 >>> 48);
      long var13 = var6 ^ 90017967317908L;

      try {
         if (Prestige.a.a(new Object[]{var13})) {
            return;
         }
      } catch (RuntimeException var17) {
         throw var17.ã<invokedynamic>(var17, -1197692589944615044L, var6);
      }

      .aG var15 = new .aG(var4, var1, (short)var10, var11, var12);

      try {
         if (var15.b(new Object[]{var8})) {
            var5.cancel();
         }

      } catch (RuntimeException var16) {
         throw var16.ã<invokedynamic>(var16, -1197692589944615044L, var6);
      }
   }

   @Inject(
      at = {@At("HEAD")},
      method = {"tiltViewWhenHurt"},
      cancellable = true
   )
   private void tiltViewWhenHurt(class_4587 var1, float var2, CallbackInfo var3) {
      long var4 = a ^ 92698174891657L;
      long var6 = var4 ^ 4109410601472L;
      long var8 = var4 ^ 136104565866398L;
      long var10 = var4 ^ 120728553963203L;

      try {
         if (Prestige.a.a(new Object[]{var10})) {
            return;
         }
      } catch (RuntimeException var14) {
         throw var14.ã<invokedynamic>(var14, 8230272230443864619L, var4);
      }

      .aR var12 = new .aR(var8);

      try {
         if (var12.b(new Object[]{var6})) {
            var3.cancel();
         }

      } catch (RuntimeException var13) {
         throw var13.ã<invokedynamic>(var13, 8230272230443864619L, var4);
      }
   }

   @Inject(
      at = {@At(
   value = "FIELD",
   target = "Lnet/minecraft/client/render/GameRenderer;floatingItemTimeLeft:I",
   ordinal = 1
)},
      method = {"tick"}
   )
   private void adjustFloatingTimeLeft(CallbackInfo var1) {
      long var2 = a ^ 47323325782111L;
      long var4 = var2 ^ 137406208111830L;
      long var10001 = var2 ^ 120779578675145L;
      int var6 = (int)((var2 ^ 120779578675145L) >>> 48);
      int var7 = (int)(var10001 << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var2 ^ 45203304306046L;
      long var11 = var2 ^ 20383467978773L;

      try {
         if (Prestige.a.a(new Object[]{var11})) {
            return;
         }
      } catch (RuntimeException var14) {
         throw var14.ã<invokedynamic>(var14, -8295151433778287363L, var2);
      }

      .ap var13 = new .ap((char)var6, 0, var7, var8);
      var13.b(new Object[]{var4});
      this.field_4007 -= var13.a(new Object[]{var9});
   }

   @Overwrite
   public void method_3190(float param1) {
      // $FF: Couldn't be decompiled
   }

   @Inject(
      method = {"loadPrograms"},
      at = {@At(
   value = "INVOKE",
   target = "Ljava/util/List;add(Ljava/lang/Object;)Z",
   ordinal = 0
)},
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   private void loadAllTheShaders(class_5912 var1, CallbackInfo var2, List var3, List var4) {
      long var5 = a ^ 55031464293221L;
      long var7 = var5 ^ 32827832115971L;
      long var9 = var5 ^ 15899551209816L;
      .a1.a = new .a0(var7);
      .aZ.c(new Object[]{MixinGameRenderer::lambda$loadAllTheShaders$1, var9});
   }

   private static void lambda$loadAllTheShaders$1(List var0, class_5912 var1, class_3545 var2) {
      var0.add(new Pair((class_5944)((Function)var2.method_15442()).apply(var1), (Consumer)var2.method_15441()));
   }

   private static boolean lambda$updateTargetedEntity$0(class_1297 param0) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = a ^ 72106613802965L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("êîçô+¹^È".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      boolean var10001 = true;
      b = var5;
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for(int var4 = 0; var4 < var2; ++var4) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            ++var4;
            var5 = var0[var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << 12);
            ++var4;
            var5 = var0[var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            ++var4;
            var5 = var0[var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }
}
