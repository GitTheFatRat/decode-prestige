import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public enum c {
   public static final c INITIALIZE;
   public static final c WORLD;
   private static final long b = d2.a(9127063817408003014L, 192012357470234422L, MethodHandles.lookup().lookupClass()).a(135603013955551L);
   private static String TrilliumINC;

   public static c[] values(long var0) {
      var0 = b ^ var0;
      return (c[])1681220810073667193L.I<invokedynamic>(1681220810073667193L, var0).clone();
   }

   // $FF: synthetic method
   private static c[] a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      return new c[]{-4566157760190540496L.I<invokedynamic>(-4566157760190540496L, var1), -4550289957892083994L.I<invokedynamic>(-4550289957892083994L, var1)};
   }

   static {
      long var9 = b ^ 10213951386248L;
      long var11 = var9 ^ 137287241790082L;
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
      String var5 = "\u008cùïü\u0083ò\u001d\b\u0010}©zøµ\u0007\u000bi\u00897ìHáy;*";
      int var7 = "\u008cùïü\u0083ò\u001d\b\u0010}©zøµ\u0007\u000bi\u00897ìHáy;*".length();
      char var4 = '\b';
      int var3 = -1;

      while(true) {
         ++var3;
         byte[] var8 = var1.doFinal(var5.substring(var3, var3 + var4).getBytes("ISO-8859-1"));
         String var15 = a(var8).intern();
         boolean var10001 = true;
         var0[var6++] = var15;
         if ((var3 += var4) >= var7) {
            INITIALIZE = new c(var0[1], 0);
            WORLD = new c(var0[0], 1);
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

   private static String TrilliumINC() {
      return "Well well well Look who is here";
   }
}
