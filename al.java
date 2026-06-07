import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.class_1041;
import org.jetbrains.annotations.NotNull;

public final class aL extends ad {
   private final class_1041 a;
   private static final long d = d2.a(4775635415000532216L, -2192718326255429410L, MethodHandles.lookup().lookupClass()).a(20479244209132L);
   private static final String g;
   private static int _WelmerSalatin wos hur _;

   public aL(long var1, @NotNull class_1041 var3) {
      var1 = d ^ var1;
      long var4 = var1 ^ 58055832639164L;
      Intrinsics.checkNotNullParameter(var3, g);
      super(var4);
      this.a = var3;
   }

   public final class_1041 a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = d ^ var2;
      return this.Ä<invokedynamic>(this, -2264093492023345236L, var2);
   }

   static {
      long var0 = d ^ 49575987643649L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("ð\u007f,\u001fS\n\u0089\u000e".getBytes("ISO-8859-1"));
      String var5 = b(var4).intern();
      boolean var10001 = true;
      g = var5;
   }

   private static String b(byte[] var0) {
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

   private static String TrilliumINC() {
      return "Well well well Look who is here";
   }
}
