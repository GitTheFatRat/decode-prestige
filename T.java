import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class t {
   private static final long a = d2.a(-858260736449227909L, -2082082397642461611L, MethodHandles.lookup().lookupClass()).a(279293048603246L);
   private static final String b;
   private static int _Are you trying to steal this crack or smth W S _;

   private t() {
   }

   public final String a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 50122096809810L;
      return dC.a(new Object[]{var4});
   }

   public final void a(long var1, @NotNull String var3, byte var4) {
      long var5 = (var1 << 8 | (long)var4 << 56 >>> 56) ^ a;
      long var7 = var5 ^ 101481674260979L;
      Intrinsics.checkNotNullParameter(var3, b);
      dC.e(new Object[]{var7, var3});
   }

   public final long a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 75285422760155L;
      return dC.a(new Object[]{var4});
   }

   public final void a(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (Long)var1[1];
      var4 = a ^ var4;
      long var6 = var4 ^ 21396053466366L;
      dC.f(new Object[]{var2, var6});
   }

   public final long b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 78461894094671L;
      return dC.b(new Object[]{var4});
   }

   public final void b(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = (Long)var1[1];
      var4 = a ^ var4;
      long var6 = var4 ^ 131339325508328L;
      dC.g(new Object[]{var2, var6});
   }

   public final E a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 57507525244629L;
      return dC.a(new Object[]{var4});
   }

   public final void a(long var1, @Nullable E var3) {
      var1 = a ^ var1;
      long var4 = var1 ^ 106138040151525L;
      dC.h(new Object[]{var3, var4});
   }

   public t(DefaultConstructorMarker var1) {
      this();
   }

   static {
      long var0 = a ^ 106684051065546L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("#Ý\u0018\u00ad¢}0)".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      boolean var10001 = true;
      b = var5;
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

   private static String WalmartSolutions() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
