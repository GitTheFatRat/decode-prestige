import java.awt.Color;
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
import kotlin.text.StringsKt;
import net.minecraft.class_310;

public final class a5 extends a3 {
   private static final long k = d2.a(-7496127543291575845L, -6111717781170118976L, MethodHandles.lookup().lookupClass()).a(88533049106189L);
   private static final String[] p;
   private static final String[] q;
   private static final Map r = new HashMap(13);
   private static final long[] t;
   private static final Integer[] u;
   private static final Map v;
   private static int _Well well well Look who is here _;

   public a5(byte var1, long var2) {
      long var4 = ((long)var1 << 56 | var2 << 8 >>> 8) ^ k;
      long var6 = var4 ^ 85519385446803L;
      super(var6, true.n<invokedynamic>(21214, 3220694787327831605L ^ var4), true.n<invokedynamic>(22300, 6608548418860231667L ^ var4));
   }

   public void i(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 34681401442971L;
      this.e(new Object[]{var4, 2.0F, 30.0F});
   }

   public void h(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 41349785403349L;
      long var6 = var2 ^ 140054791787456L;
      long var8 = var2 ^ 12641623250775L;
      long var10 = var2 ^ 108301861519165L;
      long var12 = var2 ^ 77680717115451L;
      long var14 = var2 ^ 31415178912980L;
      long var16 = var2 ^ 6623286254334L;
      long var10001 = var2 ^ 2807180995096L;
      int var18 = (int)((var2 ^ 2807180995096L) >>> 32);
      int var19 = (int)(var10001 << 32 >>> 48);
      int var20 = (int)(var10001 << 48 >>> 48);
      long var21 = var2 ^ 116157617644956L;
      long var23 = var2 ^ 55319418041157L;
      long var25 = var2 ^ 47897212203080L;
      class_310 var10000 = this.a(new Object[]{var4});
      String[] var28 = var10000.Ä<invokedynamic>(var10000, 4336162481232709433L, var2);
      Intrinsics.checkNotNullExpressionValue(var28, true.n<invokedynamic>(19568, 2985223100860307127L ^ var2));
      CharSequence var33 = (CharSequence)var28;
      var28 = new String[]{" "};
      String var27 = (String)StringsKt.split$default(var33, var28, false, 0, true.l<invokedynamic>(29440, 1028768560603553400L ^ var2), (Object)null).get(0);
      float var32 = 4351167312880417157L.I<invokedynamic>(4351167312880417157L, var2).a(new Object[]{var14}).a(new Object[]{var25}).a(var23, true.n<invokedynamic>(9023, 7848022344849979902L ^ var2));
      float var29 = 4351167312880417157L.I<invokedynamic>(4351167312880417157L, var2).a(new Object[]{var14}).a(new Object[]{var25}).a(var23, true.n<invokedynamic>(11274, 9068752437103294156L ^ var2));
      ab.a(true.n<invokedynamic>(25714, 7633018350352547511L ^ var2), this.a(new Object[]{var16}), var12, this.b(new Object[]{var8}) - 3.0F, 4452836323386381588L.I<invokedynamic>(4452836323386381588L, var2).a(var18, (short)var19, ab.c(new Object[]{var10}), true.l<invokedynamic>(3420, 1455658789824274471L ^ var2), 1, (char)var20));
      float var34 = this.a(new Object[]{var16}) + var29;
      float var10002 = this.b(new Object[]{var8}) - 3.0F;
      bD var10004 = 4452836323386381588L.I<invokedynamic>(4452836323386381588L, var2);
      Color var30 = 4333446222094269927L.I<invokedynamic>(4333446222094269927L, var2);
      Intrinsics.checkNotNullExpressionValue(var30, true.n<invokedynamic>(26795, 5056920747368231528L ^ var2));
      ab.a(var27, var34, var12, var10002, var10004.a(var18, (short)var19, var30, true.l<invokedynamic>(4706, 353171522460827419L ^ var2), 1, (char)var20));
      this.f(new Object[]{var21, var32, 4351167312880417157L.I<invokedynamic>(4351167312880417157L, var2).a(new Object[]{var14}).a(new Object[]{var25}).a(new Object[]{var6})});
   }

   static {
      long var11 = k ^ 86196234551565L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var14 = 1; var14 < 8; ++var14) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[7];
      int var18 = 0;
      String var17 = "\u0013ÊÔ\u0087s\u0017Ýß3G°¿Ô\u0015\u0085\u0003(E8\u0095\u0091ð\u00ad\u009d\u0019+2ÔÎ\u0013¯Û\u0089=ÏÉÆ\u0096§°]´®ÛO£\u000b\u0014®\u007fíñ¾¥\u0013tý(fb\u0014\u000b\u009c»\u0089ò7XÈa\u008c?¡\u0090ÁÐj+\u0012\u0098$\u0000Éñë\u0085ñ\u0018Å\u0087a®Û³a;?¼\u0010×X\u0092ÿÌ\u0011\u0082n¶¯#¹\u0092\u0094\b^\u0018tö\u0010î%ëýÛx/+8\u0010ØñZ®$óæÒ^ÆI";
      int var19 = "\u0013ÊÔ\u0087s\u0017Ýß3G°¿Ô\u0015\u0085\u0003(E8\u0095\u0091ð\u00ad\u009d\u0019+2ÔÎ\u0013¯Û\u0089=ÏÉÆ\u0096§°]´®ÛO£\u000b\u0014®\u007fíñ¾¥\u0013tý(fb\u0014\u000b\u009c»\u0089ò7XÈa\u008c?¡\u0090ÁÐj+\u0012\u0098$\u0000Éñë\u0085ñ\u0018Å\u0087a®Û³a;?¼\u0010×X\u0092ÿÌ\u0011\u0082n¶¯#¹\u0092\u0094\b^\u0018tö\u0010î%ëýÛx/+8\u0010ØñZ®$óæÒ^ÆI".length();
      char var16 = 16;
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
                     q = new String[7];
                     v = new HashMap(13);
                     Cipher var0;
                     Cipher var26 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var35 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var26.init(2, var35.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "\u0090\u0019ù2é\u001e\u007fÈ|Ù¢\u009f'¤±2×Ã\u001eZ¼ w\u0019";
                     int var5 = "\u0090\u0019ù2é\u001e\u007fÈ|Ù¢\u009f'¤±2×Ã\u001eZ¼ w\u0019".length();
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
                     u = new Integer[3];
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

                  var17 = "«\u0011\u00ad\u001bw\u0080,wË»çüb\u0085Ö¿6K\u008aµI\u009c,î\u0010ÞRÂäÕù\f¤\u0097¼\u0099íSÆÁN";
                  var19 = "«\u0011\u00ad\u001bw\u0080,wË»çüb\u0085Ö¿6K\u008aµI\u009c,î\u0010ÞRÂäÕù\f¤\u0097¼\u0099íSÆÁN".length();
                  var16 = 24;
                  var23 = -1;
            }

            ++var23;
            var24 = var17.substring(var23, var23 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26554;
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
            throw new RuntimeException("a5", var10);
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
         throw new RuntimeException("a5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 4102;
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
            throw new RuntimeException("a5", var14);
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
         throw new RuntimeException("a5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "WelmerSalatin wos hur";
   }
}
