import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2960;

public final class a_ extends a3 {
   private final class_2960 a;
   private static final long k = d2.a(-1665718285293074236L, 1917396907854383946L, MethodHandles.lookup().lookupClass()).a(230613575413440L);
   private static final String[] p;
   private static final String[] q;
   private static final Map r = new HashMap(13);
   private static final long t;
   private static int _Fun Fact This crack was provided by LvStrng and 3000IQPlay _;

   public a_(long var1) {
      var1 = k ^ var1;
      long var3 = var1 ^ 124504546589159L;
      super(var3, true.j<invokedynamic>(16609, 5730047089079521289L ^ var1), true.j<invokedynamic>(5817, 5665960043220354643L ^ var1));
      this.a = new class_2960(true.j<invokedynamic>(10361, 6187219735279892626L ^ var1), true.j<invokedynamic>(14333, 1316539795283207956L ^ var1));
   }

   public void i(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 34681401442971L;
      this.e(new Object[]{var4, 2.0F, 3.0F});
   }

   public void h(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 12641623250775L;
      long var6 = var2 ^ 108301861519165L;
      long var8 = var2 ^ 6623286254334L;
      long var10001 = var2 ^ 2807180995096L;
      int var10 = (int)((var2 ^ 2807180995096L) >>> 32);
      int var11 = (int)(var10001 << 32 >>> 48);
      int var12 = (int)(var10001 << 48 >>> 48);
      long var13 = var2 ^ 116157617644956L;
      long var15 = var2 ^ 103496306075588L;
      long var17 = var2 ^ 33096676627787L;
      long var19 = var2 ^ 49921012841424L;
      4452836323386381588L.I<invokedynamic>(4452836323386381588L, var2).a(this.a(new Object[]{var8}), this.b(new Object[]{var4}), this.c(new Object[]{var15}), this.d(new Object[]{var19}), this.Ä<invokedynamic>(this, 4442237015753904496L, var2), 4452836323386381588L.I<invokedynamic>(4452836323386381588L, var2).a(var10, (short)var11, ab.c(new Object[]{var6}), (int)t, 1, (char)var12), var17);
      this.f(new Object[]{var13, 30.0F, 30.0F});
   }

   static {
      long var5 = k ^ 56935014823863L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var8 = 1; var8 < 8; ++var8) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[4];
      int var12 = 0;
      String var11 = "¶ê\u0088\u0098@-\u008bWfªùB\u009cúûö\u0081\u0012$ÛPsÒ\u009c ÊÊ[y\n!£Í2NTý\u001c¹uø\u0005\u008fø,J\u009c«ä:-ä<\u009d÷D\u001b";
      int var13 = "¶ê\u0088\u0098@-\u008bWfªùB\u009cúûö\u0081\u0012$ÛPsÒ\u009c ÊÊ[y\n!£Í2NTý\u001c¹uø\u0005\u008fø,J\u009c«ä:-ä<\u009d÷D\u001b".length();
      char var10 = 24;
      int var17 = -1;

      label37:
      while(true) {
         ++var17;
         String var18 = var11.substring(var17, var17 + var10);
         byte var10001 = -1;

         while(true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = b(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     p = var14;
                     q = new String[4];
                     Cipher var0;
                     Cipher var20 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var28 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var20.init(2, var28.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -1528018672463422124L;
                     byte[] var4 = var0.doFinal(new byte[]{(byte)((int)(var2 >>> 56)), (byte)((int)(var2 >>> 48)), (byte)((int)(var2 >>> 40)), (byte)((int)(var2 >>> 32)), (byte)((int)(var2 >>> 24)), (byte)((int)(var2 >>> 16)), (byte)((int)(var2 >>> 8)), (byte)((int)var2)});
                     long var29 = ((long)var4[0] & 255L) << 56 | ((long)var4[1] & 255L) << 48 | ((long)var4[2] & 255L) << 40 | ((long)var4[3] & 255L) << 32 | ((long)var4[4] & 255L) << 24 | ((long)var4[5] & 255L) << 16 | ((long)var4[6] & 255L) << 8 | (long)var4[7] & 255L;
                     var10001 = -1;
                     t = var29;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "Tã´;0ßÓ¼|å\u0013g\u0007\u0083ò\u0094\u008c\u0011\u0096\u00adO®\u0003ÝÎo\u00887\u0088×7\n8\u0003%©ü\u0096tR!Æµi\u0003@£\u0011Ü+gÖæaµ\u0090·F¾\u0019rºÇ\u0087\u0081îë&ã°n\ròt\u0004\u0007Zû[®-;\u008fÀä÷\u0007¿p";
                  var13 = "Tã´;0ßÓ¼|å\u0013g\u0007\u0083ò\u0094\u008c\u0011\u0096\u00adO®\u0003ÝÎo\u00887\u0088×7\n8\u0003%©ü\u0096tR!Æµi\u0003@£\u0011Ü+gÖæaµ\u0090·F¾\u0019rºÇ\u0087\u0081îë&ã°n\ròt\u0004\u0007Zû[®-;\u008fÀä÷\u0007¿p".length();
                  var10 = ' ';
                  var17 = -1;
            }

            ++var17;
            var18 = var11.substring(var17, var17 + var10);
            var10001 = 0;
         }
      }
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

   private static String b(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15305;
      if (q[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = r.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("a_", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = p[var5].getBytes("ISO-8859-1");
         q[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return q[var5];
   }

   private static Object b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, new Class[]{Integer.TYPE, Long.TYPE}));
      return var7;
   }

   private static CallSite b(MethodHandles.Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, new Object[]{var0, var3, var1}), var2));
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
