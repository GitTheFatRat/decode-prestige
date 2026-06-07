import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class cZ {
   private long a;
   private static final long b = d2.a(-2374860127263391816L, 2560889570179389583L, MethodHandles.lookup().lookupClass()).a(168920891564183L);
   private static final String c;
   private static int _This crack does not belong to you pal Move along T HQ _;

   public cZ(long var1) {
      var1 = b ^ var1;
      super();
      this.ä<invokedynamic>(this, System.currentTimeMillis(), -8718026672208025017L, var1);
   }

   public final boolean a(Object[] var1) {
      // $FF: Couldn't be decompiled
   }

   public final float a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      return (float)(System.currentTimeMillis() - this.Ä<invokedynamic>(this, -9082897076678366025L, var2));
   }

   public final boolean a(long var1, @NotNull bQ var3) {
      var1 = b ^ var1;
      long var4 = var1 ^ 43901848433613L;
      long var6 = var1 ^ 18417704737428L;
      Intrinsics.checkNotNullParameter(var3, c);
      return this.a(new Object[]{var6, var3.e(new Object[]{var4})});
   }

   public final void a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      this.ä<invokedynamic>(this, System.currentTimeMillis(), -3788349569861114327L, var2);
   }

   static {
      long var0 = b ^ 17032559817095L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("$r·\fØÑZÿ\u0016Ñæ\u001eøB+¢".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      boolean var10001 = true;
      c = var5;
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

   private static String TrilliumINC() {
      return "Are you trying to steal this crack or smth W S";
   }
}
