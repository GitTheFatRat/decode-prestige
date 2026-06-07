import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum a {
   public static final a RECURRING;
   public static final a SINGLE;
   private static final a[] a;
   private static final long b = d2.a(-203827075497149665L, 5515574114105424905L, MethodHandles.lookup().lookupClass()).a(262870168075175L);
   private static String WalmartSolutions;

   public static a[] values(char var0, int var1, int var2) {
      long var3 = ((long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var2 << 48 >>> 48) ^ b;
      return (a[])-2982072146578400637L.I<invokedynamic>(-2982072146578400637L, var3).clone();
   }

   private static a[] a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      return new a[]{2421960138036967564L.I<invokedynamic>(2421960138036967564L, var1), 2440359789827207088L.I<invokedynamic>(2440359789827207088L, var1)};
   }

   static {
      long var9 = b ^ 130966211029507L;
      long var11 = var9 ^ 37186748041916L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var2 = 1; var2 < 8; ++var2) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[2];
      int var6 = 0;
      String var5 = "\u0018qAãüG¡\rj\nò\u000e=ó\u0096ç\byÑ>¯¥\u0016¬\r";
      int var7 = "\u0018qAãüG¡\rj\nò\u000e=ó\u0096ç\byÑ>¯¥\u0016¬\r".length();
      char var4 = 16;
      int var3 = -1;

      while(true) {
         ++var3;
         byte[] var8 = var1.doFinal(var5.substring(var3, var3 + var4).getBytes("ISO-8859-1"));
         String var15 = a(var8).intern();
         boolean var10001 = true;
         var0[var6++] = var15;
         if ((var3 += var4) >= var7) {
            RECURRING = new a(var0[0], 0);
            SINGLE = new a(var0[1], 1);
            a = a(new Object[]{var11});
            return;
         }

         var4 = var5.charAt(var3);
      }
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
      return "Are you trying to steal this crack or smth W S";
   }
}
