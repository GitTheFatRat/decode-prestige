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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class cN extends bW {
   private final bP a;
   private static final long g = d2.a(-8548200284627786635L, 937094413537326808L, MethodHandles.lookup().lookupClass()).a(260149825128905L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static int _Well well well Look who is here _;

   public cN(short var1, char var2, int var3) {
      long var4 = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ g;
      long var10001 = var4 ^ 49631908466105L;
      int var6 = (int)((var4 ^ 49631908466105L) >>> 48);
      int var7 = (int)(var10001 << 16 >>> 48);
      int var8 = (int)(var10001 << 32 >>> 32);
      long var9 = var4 ^ 2368458342315L;
      long var11 = var4 ^ 115453647007377L;
      super(true.q<invokedynamic>(5891, 6700747130881589212L ^ var4), -6454469008567872197L.I<invokedynamic>(-6454469008567872197L, var4), var9, true.q<invokedynamic>(2011, 6448702369224535810L ^ var4));
      this.a = this.a((char)var6, true.q<invokedynamic>(30681, 1142784324973911809L ^ var4), 1, (char)var7, 0, 5, var8).a(true.q<invokedynamic>(11381, 3292304685622068399L ^ var4), var11);
   }

   @aW
   public final void a(@NotNull ap var1) {
      long var2 = g ^ 68347350432865L;
      long var4 = var2 ^ 36952885929224L;
      long var6 = var2 ^ 135614098563759L;
      Intrinsics.checkNotNullParameter(var1, true.q<invokedynamic>(19621, 2902663709039213572L ^ var2));
      var1.b(new Object[]{((Number)this.Ä<invokedynamic>(this, -117412796960259499L, var2).a(new Object[]{var6})).intValue(), var4});
   }

   static {
      long var0 = g ^ 49738268365338L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "_ka©\b_3\u0015ÊÙ\u008d\u008f·Î\b\u00178F\u009dô¦êmtA\u000b\u0086v @ÁFô\u0092'Ð\u0097ô¦ô\u008bô³®rTxbA\u001a¤Ð[j~<«bv\u0084i\u0083e³õ½èÉ]G\tdõ@¯YQ\u0098ÿ«XJôN\u0083>þ1\u0011|å£\fXÉLÕouQ? Ê×E|2\u0003s\u0010\u0087£T6\u0087Q¿§âµáhEN¼\n@lªÜ\u0089\u0015qÏ\u0006Í´¦";
      int var8 = "_ka©\b_3\u0015ÊÙ\u008d\u008f·Î\b\u00178F\u009dô¦êmtA\u000b\u0086v @ÁFô\u0092'Ð\u0097ô¦ô\u008bô³®rTxbA\u001a¤Ð[j~<«bv\u0084i\u0083e³õ½èÉ]G\tdõ@¯YQ\u0098ÿ«XJôN\u0083>þ1\u0011|å£\fXÉLÕouQ? Ê×E|2\u0003s\u0010\u0087£T6\u0087Q¿§âµáhEN¼\n@lªÜ\u0089\u0015qÏ\u0006Í´¦".length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while(true) {
         ++var12;
         String var13 = var6.substring(var12, var12 + var5);
         byte var10001 = -1;

         while(true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = c(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     h = var9;
                     i = new String[5];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "v±H,Èù\u0091\u00ad\u0094ñµB\tÉu´\u0018c\u0004£eÇPj·ïöú\u0012È\u0019Ì\u0094AØ{WL\u0004NS";
                  var8 = "v±H,Èù\u0091\u00ad\u0094ñµB\tÉu´\u0018c\u0004£eÇPj·ïöú\u0012È\u0019Ì\u0094AØ{WL\u0004NS".length();
                  var5 = 16;
                  var12 = -1;
            }

            ++var12;
            var13 = var6.substring(var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static String c(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4012;
      if (i[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = j.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("cN", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = h[var5].getBytes("ISO-8859-1");
         i[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return i[var5];
   }

   private static Object c(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, new Class[]{Integer.TYPE, Long.TYPE}));
      return var7;
   }

   private static CallSite c(MethodHandles.Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, new Object[]{var0, var3, var1}), var2));
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("cN" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Well well well Look who is here";
   }
}
