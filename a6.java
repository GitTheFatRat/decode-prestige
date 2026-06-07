import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public final class a6 extends a3 {
   private static final long k = d2.a(2217527570314007917L, 1934287443268585842L, MethodHandles.lookup().lookupClass()).a(80902455234528L);
   private static final String[] p;
   private static final String[] q;
   private static final Map r = new HashMap(13);
   private static final long[] t;
   private static final Integer[] u;
   private static final Map v;
   private static String WalmartSolutions;

   public a6(long var1) {
      var1 = k ^ var1;
      long var3 = var1 ^ 101312451998177L;
      super(var3, true.e<invokedynamic>(11027, 279450829361076776L ^ var1), true.e<invokedynamic>(30643, 6852437328622388874L ^ var1));
   }

   public void i(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 109711700213771L;
      long var6 = var2 ^ 99785700416266L;
      long var8 = var2 ^ 34681401442971L;
      long var10 = var2 ^ 32166750944334L;
      long var12 = var2 ^ 52734886140482L;
      long var14 = var2 ^ 101466146951372L;
      long var16 = var2 ^ 48867830013441L;
      long var18 = var2 ^ 127557574626459L;
      long var20 = var2 ^ 120794646564758L;
      ArrayList var23 = new ArrayList();
      boolean var25 = false;
      var23.addAll((Collection)4880835252276774491L.I<invokedynamic>(4880835252276774491L, var2).a(new Object[]{var10}).a(new Object[]{var14}));
      List var10000 = (List)var23;
      Comparator var26 = Comparator.comparing(bW::a).reversed();
      Intrinsics.checkNotNullExpressionValue(var26, true.e<invokedynamic>(3945, 2683698713204694994L ^ var2));
      CollectionsKt.sortWith(var10000, var26);
      aY var28 = 4880835252276774491L.I<invokedynamic>(4880835252276774491L, var2).a(new Object[]{var6}).a(new Object[]{var20});
      String var10001 = ((bW)var23.get(0)).a(new Object[]{var16});
      Intrinsics.checkNotNull(var10001);
      float var27 = var28.a(var18, var10001);
      this.e(new Object[]{var8, (float)this.a(new Object[]{var4}).method_22683().method_4486() - var27, 3.0F});
      this.f(new Object[]{var12, var27, 0.0F});
   }

   public void h(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var11 = k ^ 3139528375962L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var14 = 1; var14 < 8; ++var14) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[6];
      int var18 = 0;
      String var17 = "\u009bÇ\u00043Æ¶ÍÎÞ\u0004\u0014tM>\u008c*ç¬²å<°RbêPÊVÇç\u001c\u0086±\u009a/=\u001e¶Bø}Ý&|a|\nH)!J\u0002\u0011Ñ4«[ª°\u0014BUØÎÙÎ£$\u0002ç\f+@\u0099«´\u0098Xäý\u009e¤¬áueåÌb\u009a\u0085\u00175^õa\u009b«¡\u007f\u0089\u0082>:ý\u009côûLzÇc:¸\u0080j¹LEPó\u008e4`@ÍtÀv/@\u009fV\b§\u0095K\u0010ePeÚ\u0006b¡\u009bv\u0010\u0005lÞ¨ÕD\u0018ªùð\u009b¿\u008aãO\u0081?Rµ%ñ°\u001dtßÌ\u0004Z=·ô";
      int var19 = "\u009bÇ\u00043Æ¶ÍÎÞ\u0004\u0014tM>\u008c*ç¬²å<°RbêPÊVÇç\u001c\u0086±\u009a/=\u001e¶Bø}Ý&|a|\nH)!J\u0002\u0011Ñ4«[ª°\u0014BUØÎÙÎ£$\u0002ç\f+@\u0099«´\u0098Xäý\u009e¤¬áueåÌb\u009a\u0085\u00175^õa\u009b«¡\u007f\u0089\u0082>:ý\u009côûLzÇc:¸\u0080j¹LEPó\u008e4`@ÍtÀv/@\u009fV\b§\u0095K\u0010ePeÚ\u0006b¡\u009bv\u0010\u0005lÞ¨ÕD\u0018ªùð\u009b¿\u008aãO\u0081?Rµ%ñ°\u001dtßÌ\u0004Z=·ô".length();
      char var16 = 'H';
      int var23 = -1;

      label45:
      while(true) {
         ++var23;
         String var24 = var17.substring(var23, var23 + var16);
         int var10001 = -1;

         while(true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     p = var20;
                     q = new String[6];
                     v = new HashMap(13);
                     Cipher var0;
                     Cipher var26 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var35 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var26.init(2, var35.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "\u0097à\u0005²\u0097]û\u0098è\u0096ñÀ¨¾\u0086ù";
                     int var5 = "\u0097à\u0005²\u0097]û\u0098è\u0096ñÀ¨¾\u0086ù".length();
                     int var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        byte[] var10 = var0.doFinal(new byte[]{(byte)((int)(var8 >>> 56)), (byte)((int)(var8 >>> 48)), (byte)((int)(var8 >>> 40)), (byte)((int)(var8 >>> 32)), (byte)((int)(var8 >>> 24)), (byte)((int)(var8 >>> 16)), (byte)((int)(var8 >>> 8)), (byte)((int)var8)});
                        long var10004 = ((long)var10[0] & 255L) << 56 | ((long)var10[1] & 255L) << 48 | ((long)var10[2] & 255L) << 40 | ((long)var10[3] & 255L) << 32 | ((long)var10[4] & 255L) << 24 | ((long)var10[5] & 255L) << 16 | ((long)var10[6] & 255L) << 8 | (long)var10[7] & 255L;
                        boolean var38 = true;
                        var6[var10001] = var10004;
                     } while(var2 < var5);

                     t = var6;
                     u = new Integer[2];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = ";\u001btÅéõ_\u007f9gþ¿ôrph\u0012\u008fd\u0004\u0096]ábs6Àá\u0018\u0097Óe£Æ-Úi#\u0083\u0080\u0096ÄDÛ4\u00004\u0004\u009f\u0005µJ1Vµ\u0083\u00919]éì3º\u0092\u0010è\u001eCtæ\u0012x\u009cÚô\f\u0007IÁþHIV\bÍò4\u009aHÍ·\u0093\u009c§ö@ro3U\u000f\rÍá\u0084H\u007fR¤\u0018\u0012¿ÿµ\n\u008e!ç¬n[ÆØ\u009a8r\u0014\u0084\u0080\u0003æä\fÚ#UQ,¦N¥Ù}d=D\u001b`W;¥¢@";
                  var19 = ";\u001btÅéõ_\u007f9gþ¿ôrph\u0012\u008fd\u0004\u0096]ábs6Àá\u0018\u0097Óe£Æ-Úi#\u0083\u0080\u0096ÄDÛ4\u00004\u0004\u009f\u0005µJ1Vµ\u0083\u00919]éì3º\u0092\u0010è\u001eCtæ\u0012x\u009cÚô\f\u0007IÁþHIV\bÍò4\u009aHÍ·\u0093\u009c§ö@ro3U\u000f\rÍá\u0084H\u007fR¤\u0018\u0012¿ÿµ\n\u008e!ç¬n[ÆØ\u009a8r\u0014\u0084\u0080\u0003æä\fÚ#UQ,¦N¥Ù}d=D\u001b`W;¥¢@".length();
                  var16 = 'P';
                  var23 = -1;
            }

            ++var23;
            var24 = var17.substring(var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 21022;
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
            throw new RuntimeException("a6", var10);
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
         throw new RuntimeException("a6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10137;
      if (u[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = t[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = v.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               v.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("a6", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         u[var3] = var15;
      }

      return u[var3];
   }

   private static int c(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(Integer.TYPE, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, new Class[]{Integer.TYPE, Long.TYPE}));
      return var7;
   }

   private static CallSite c(MethodHandles.Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, new Object[]{var0, var3, var1}), var2));
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
