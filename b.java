import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum b {
   public static final b Combat;
   public static final b Misc;
   public static final b Movement;
   public static final b Visual;
   public static final b Menu;
   public static final b Configs;
   private static final long b = d2.a(-1287383534438317148L, 792264373001037410L, MethodHandles.lookup().lookupClass()).a(47993807100573L);
   private static final long c;
   private static String TrilliumINC;

   public static b[] values(long var0) {
      var0 = b ^ var0;
      return (b[])-7282375165605817402L.I<invokedynamic>(-7282375165605817402L, var0).clone();
   }

   // $FF: synthetic method
   private static final b[] a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      b[] var3 = new b[(int)c];
      var3[0] = -554200208490870151L.I<invokedynamic>(-554200208490870151L, var1);
      var3[1] = -560672855281517448L.I<invokedynamic>(-560672855281517448L, var1);
      var3[2] = -547500448904882342L.I<invokedynamic>(-547500448904882342L, var1);
      var3[3] = -432855888121361752L.I<invokedynamic>(-432855888121361752L, var1);
      var3[4] = -546896959098484075L.I<invokedynamic>(-546896959098484075L, var1);
      var3[5] = -452124462577571108L.I<invokedynamic>(-452124462577571108L, var1);
      return var3;
   }

   static {
      long var14 = b ^ 115197643223740L;
      long var16 = var14 ^ 3507533351512L;
      Cipher var6;
      Cipher var10000 = var6 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var7 = 1; var7 < 8; ++var7) {
         var10003[var7] = (byte)((int)(var14 << var7 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var5 = new String[6];
      int var11 = 0;
      String var10 = "\u009cÖê\u001b\u0089\u001fâÀ\b}¨\u008e\u0082\u001dYP3\u0010r\u0000ûKñw®ç1!á\u0011Ú)\u001f\u008e\bgl¾\u0096*\u0014X\u0097";
      int var12 = "\u009cÖê\u001b\u0089\u001fâÀ\b}¨\u008e\u0082\u001dYP3\u0010r\u0000ûKñw®ç1!á\u0011Ú)\u001f\u008e\bgl¾\u0096*\u0014X\u0097".length();
      char var9 = '\b';
      int var19 = -1;

      label37:
      while(true) {
         ++var19;
         String var20 = var10.substring(var19, var19 + var9);
         byte var10001 = -1;

         while(true) {
            byte[] var13 = var6.doFinal(var20.getBytes("ISO-8859-1"));
            String var28 = a(var13).intern();
            switch (var10001) {
               case 0:
                  var5[var11++] = var28;
                  if ((var19 += var9) >= var12) {
                     Cipher var0;
                     Cipher var22 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var30 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var14 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var14 << var1 * 8 >>> 56));
                     }

                     var22.init(2, var30.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -7457228369805793482L;
                     byte[] var4 = var0.doFinal(new byte[]{(byte)((int)(var2 >>> 56)), (byte)((int)(var2 >>> 48)), (byte)((int)(var2 >>> 40)), (byte)((int)(var2 >>> 32)), (byte)((int)(var2 >>> 24)), (byte)((int)(var2 >>> 16)), (byte)((int)(var2 >>> 8)), (byte)((int)var2)});
                     long var31 = ((long)var4[0] & 255L) << 56 | ((long)var4[1] & 255L) << 48 | ((long)var4[2] & 255L) << 40 | ((long)var4[3] & 255L) << 32 | ((long)var4[4] & 255L) << 24 | ((long)var4[5] & 255L) << 16 | ((long)var4[6] & 255L) << 8 | (long)var4[7] & 255L;
                     var10001 = -1;
                     c = var31;
                     Combat = new b(var5[5], 0);
                     Misc = new b(var5[3], 1);
                     Movement = new b(var5[2], 2);
                     Visual = new b(var5[1], 3);
                     Menu = new b(var5[0], 4);
                     Configs = new b(var5[4], 5);
                     return;
                  }

                  var9 = var10.charAt(var19);
                  break;
               default:
                  var5[var11++] = var28;
                  if ((var19 += var9) < var12) {
                     var9 = var10.charAt(var19);
                     continue label37;
                  }

                  var10 = "ú2\u009ab£\u00953Ü\báK\u00048/\u0083Æ\u001d";
                  var12 = "ú2\u009ab£\u00953Ü\báK\u00048/\u0083Æ\u001d".length();
                  var9 = '\b';
                  var19 = -1;
            }

            ++var19;
            var20 = var10.substring(var19, var19 + var9);
            var10001 = 0;
         }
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

   private static String TrilliumINC() {
      return "WelmerSalatin wos hur";
   }
}
