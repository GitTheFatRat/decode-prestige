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

public final class bq {
   private final String a;
   private float b;
   private float c;
   private float d;
   private float e;
   private String f;
   private boolean g;
   private long h;
   private static final long i = d2.a(1554263262182477983L, -652834662499008586L, MethodHandles.lookup().lookupClass()).a(247881786826956L);
   private static final String[] j;
   private static final String[] k;
   private static final Map l = new HashMap(13);
   private static final long[] m;
   private static final Integer[] n;
   private static final Map o;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;
   private static String WalmartSolutions;

   public bq(@NotNull String var1, long var2) {
      var2 = i ^ var2;
      Intrinsics.checkNotNullParameter(var1, true.a<invokedynamic>(4351, 2262245519023137607L ^ var2));
      super();
      this.a = var1;
      this.ä<invokedynamic>(this, "", 4834020809202450871L, var2);
   }

   public final String a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = i ^ var2;
      return this.Ä<invokedynamic>(this, -878575108599025300L, var2);
   }

   public final void a(long var1, @NotNull String var3) {
      var1 = i ^ var1;
      Intrinsics.checkNotNullParameter(var3, true.a<invokedynamic>(11848, 5042546767354747656L ^ var1));
      this.ä<invokedynamic>(this, var3, -4185062128752900279L, var1);
   }

   public final boolean a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = i ^ var2;
      return this.Ä<invokedynamic>(this, 3889156803310411826L, var2);
   }

   public final void a(Object[] var1) {
      long var2 = (Long)var1[0];
      boolean var4 = (Boolean)var1[1];
      var2 = i ^ var2;
      this.ä<invokedynamic>(this, var4, -8196982661239415819L, var2);
   }

   public final void b(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void c(Object[] var1) {
      int var5 = (Integer)var1[0];
      int var7 = (Integer)var1[1];
      long var3 = (Long)var1[2];
      float var6 = (Float)var1[3];
      boolean var2 = (Boolean)var1[4];
      var3 = i ^ var3;
      long var8 = var3 ^ 122985894972312L;
      this.b(new Object[]{var8, var5, var7, var6, 0.8F, var2});
   }

   public final void d(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void e(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void f(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean b(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void g(Object[] var1) {
      float var2 = (Float)var1[0];
      long var4 = (Long)var1[1];
      float var3 = (Float)var1[2];
      var4 = i ^ var4;
      this.ä<invokedynamic>(this, var2, 3961331312333438964L, var4);
      this.ä<invokedynamic>(this, var3, 3937036465774543848L, var4);
   }

   public final void h(Object[] var1) {
      float var5 = (Float)var1[0];
      long var3 = (Long)var1[1];
      float var2 = (Float)var1[2];
      var3 = i ^ var3;
      this.ä<invokedynamic>(this, var5, -574119634541083718L, var3);
      this.ä<invokedynamic>(this, var2, -506982526729511544L, var3);
   }

   private final String b(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var22 = i ^ 54247323533509L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var22 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var25 = 1; var25 < 8; ++var25) {
         var10003[var25] = (byte)((int)(var22 << var25 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[6];
      int var29 = 0;
      String var28 = "üÒ\u0089\u001bÕÇ\u000bC?\u0088ó½ÉóJKÛ¿\u0014à\u0003\u0080¿AX1ý,þÌø¶\u0098\u001b\u001aUâs\u0016\u0091`¦NyJÈ\u0092\"¡0´1m\u001d\u0084Ûþ\u0012³7å\u0012¹\u0083\u0084\u0013Xbû$Ô¹\u0017ñ\u0014\u009b¡\u0097Ø_bÚÇÛ\u0092î\u008a0QÙÔ\u0000JÂ\u0001\u0000fÉ¨c~µ½\u0002jÝHáv\u0013[U\u001cÔEØ°iùQ2ù\u0084®Üé\u008c]XVmÒ¨zs½ç\u0018\fÆ÷JU¶í9ÈOêwÌ±)!!ö\u000e<¡eÛÃ\u0010W\u0095òÎ!°EZ\u000f¤h\u0001®Í\u0014^";
      int var30 = "üÒ\u0089\u001bÕÇ\u000bC?\u0088ó½ÉóJKÛ¿\u0014à\u0003\u0080¿AX1ý,þÌø¶\u0098\u001b\u001aUâs\u0016\u0091`¦NyJÈ\u0092\"¡0´1m\u001d\u0084Ûþ\u0012³7å\u0012¹\u0083\u0084\u0013Xbû$Ô¹\u0017ñ\u0014\u009b¡\u0097Ø_bÚÇÛ\u0092î\u008a0QÙÔ\u0000JÂ\u0001\u0000fÉ¨c~µ½\u0002jÝHáv\u0013[U\u001cÔEØ°iùQ2ù\u0084®Üé\u008c]XVmÒ¨zs½ç\u0018\fÆ÷JU¶í9ÈOêwÌ±)!!ö\u000e<¡eÛÃ\u0010W\u0095òÎ!°EZ\u000f¤h\u0001®Í\u0014^".length();
      char var27 = '(';
      int var35 = -1;

      label72:
      while(true) {
         ++var35;
         String var36 = var28.substring(var35, var35 + var27);
         int var10001 = -1;

         while(true) {
            byte[] var32 = var24.doFinal(var36.getBytes("ISO-8859-1"));
            String var50 = a(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var50;
                  if ((var35 += var27) >= var30) {
                     j = var31;
                     k = new String[6];
                     o = new HashMap(13);
                     Cipher var11;
                     Cipher var38 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var52 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var22 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var12 = 1; var12 < 8; ++var12) {
                        var10003[var12] = (byte)((int)(var22 << var12 * 8 >>> 56));
                     }

                     var38.init(2, var52.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[8];
                     int var14 = 0;
                     String var15 = "\u009f\u0018Ü\tN\u001dó\u0088¬\u001býtÃVãÃ³ÉN¡øm!+àª\u0096\u0092\u00003ó$Q\u0014À·ô\u0017B\u008eÏ&\u00806ä¼¤á";
                     int var16 = "\u009f\u0018Ü\tN\u001dó\u0088¬\u001býtÃVãÃ³ÉN¡øm!+àª\u0096\u0092\u00003ó$Q\u0014À·ô\u0017B\u008eÏ&\u00806ä¼¤á".length();
                     int var13 = 0;

                     label54:
                     while(true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var39 = var17;
                        var10001 = var14++;
                        long var53 = ((long)var18[0] & 255L) << 56 | ((long)var18[1] & 255L) << 48 | ((long)var18[2] & 255L) << 40 | ((long)var18[3] & 255L) << 32 | ((long)var18[4] & 255L) << 24 | ((long)var18[5] & 255L) << 16 | ((long)var18[6] & 255L) << 8 | (long)var18[7] & 255L;
                        byte var58 = -1;

                        while(true) {
                           long var19 = var53;
                           byte[] var21 = var11.doFinal(new byte[]{(byte)((int)(var19 >>> 56)), (byte)((int)(var19 >>> 48)), (byte)((int)(var19 >>> 40)), (byte)((int)(var19 >>> 32)), (byte)((int)(var19 >>> 24)), (byte)((int)(var19 >>> 16)), (byte)((int)(var19 >>> 8)), (byte)((int)var19)});
                           long var62 = ((long)var21[0] & 255L) << 56 | ((long)var21[1] & 255L) << 48 | ((long)var21[2] & 255L) << 40 | ((long)var21[3] & 255L) << 32 | ((long)var21[4] & 255L) << 24 | ((long)var21[5] & 255L) << 16 | ((long)var21[6] & 255L) << 8 | (long)var21[7] & 255L;
                           switch (var58) {
                              case 0:
                                 var39[var10001] = var62;
                                 if (var13 >= var16) {
                                    m = var17;
                                    n = new Integer[8];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    Cipher var40 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    SecretKeyFactory var55 = SecretKeyFactory.getInstance("DES");
                                    byte[] var60 = new byte[]{(byte)((int)(var22 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                                    for(int var1 = 1; var1 < 8; ++var1) {
                                       var60[var1] = (byte)((int)(var22 << var1 * 8 >>> 56));
                                    }

                                    var40.init(2, var55.generateSecret(new DESKeySpec(var60)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[2];
                                    int var3 = 0;
                                    String var4 = "L[@p\u0086ç\u0083?_óÍA¹þÇà";
                                    int var5 = "L[@p\u0086ç\u0083?_óÍA¹þÇà".length();
                                    int var2 = 0;

                                    do {
                                       var10001 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                                       var10001 = var3++;
                                       long var8 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                                       byte[] var10 = var0.doFinal(new byte[]{(byte)((int)(var8 >>> 56)), (byte)((int)(var8 >>> 48)), (byte)((int)(var8 >>> 40)), (byte)((int)(var8 >>> 32)), (byte)((int)(var8 >>> 24)), (byte)((int)(var8 >>> 16)), (byte)((int)(var8 >>> 8)), (byte)((int)var8)});
                                       var62 = ((long)var10[0] & 255L) << 56 | ((long)var10[1] & 255L) << 48 | ((long)var10[2] & 255L) << 40 | ((long)var10[3] & 255L) << 32 | ((long)var10[4] & 255L) << 24 | ((long)var10[5] & 255L) << 16 | ((long)var10[6] & 255L) << 8 | (long)var10[7] & 255L;
                                       boolean var61 = true;
                                       var6[var10001] = var62;
                                    } while(var2 < var5);

                                    p = var6;
                                    q = new Long[2];
                                    return;
                                 }
                                 break;
                              default:
                                 var39[var10001] = var62;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "Úýz9ES\u007fiß&óK\u0091ÀÚ\u0099";
                                 var16 = "Úýz9ES\u007fiß&óK\u0091ÀÚ\u0099".length();
                                 var13 = 0;
                           }

                           var10001 = var13;
                           var13 += 8;
                           var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                           var39 = var17;
                           var10001 = var14++;
                           var53 = ((long)var18[0] & 255L) << 56 | ((long)var18[1] & 255L) << 48 | ((long)var18[2] & 255L) << 40 | ((long)var18[3] & 255L) << 32 | ((long)var18[4] & 255L) << 24 | ((long)var18[5] & 255L) << 16 | ((long)var18[6] & 255L) << 8 | (long)var18[7] & 255L;
                           var58 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var35);
                  break;
               default:
                  var31[var29++] = var50;
                  if ((var35 += var27) < var30) {
                     var27 = var28.charAt(var35);
                     continue label72;
                  }

                  var28 = "Uê\u0098\u0094\r\u0086Ë§ªç4{xù³^`¸\u0017#ò§\u0001@~ \b\u0080:\u0010°+\u009c¨\u001e\u0007S´B#+«\u0080Á}\u0013\u0006¨YE´¶î\u0011\u009di×\u008fp²Ø\u001d\u0015rN\u0019\u0084Ôð\n±\u0093$-ëEÖÔ7\u0095yK\"ôµèàfÞ\u0092S\u0001\u007f&\u001d;YÝiÕÓ\r8k\u0011$à½W¯\u0001.#";
                  var30 = "Uê\u0098\u0094\r\u0086Ë§ªç4{xù³^`¸\u0017#ò§\u0001@~ \b\u0080:\u0010°+\u009c¨\u001e\u0007S´B#+«\u0080Á}\u0013\u0006¨YE´¶î\u0011\u009di×\u008fp²Ø\u001d\u0015rN\u0019\u0084Ôð\n±\u0093$-ëEÖÔ7\u0095yK\"ôµèàfÞ\u0092S\u0001\u007f&\u001d;YÝiÕÓ\r8k\u0011$à½W¯\u0001.#".length();
                  var27 = 16;
                  var35 = -1;
            }

            ++var35;
            var36 = var28.substring(var35, var35 + var27);
            var10001 = 0;
         }
      }
   }

   private static NullPointerException a(NullPointerException var0) {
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12369;
      if (k[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = l.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("bq", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = j[var5].getBytes("ISO-8859-1");
         k[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return k[var5];
   }

   private static Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, new Class[]{Integer.TYPE, Long.TYPE}));
      return var7;
   }

   private static CallSite a(MethodHandles.Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, new Object[]{var0, var3, var1}), var2));
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("bq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18854;
      if (n[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = m[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = o.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("bq", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         n[var3] = var15;
      }

      return n[var3];
   }

   private static int b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(Integer.TYPE, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, new Class[]{Integer.TYPE, Long.TYPE}));
      return var7;
   }

   private static CallSite b(MethodHandles.Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, new Object[]{var0, var3, var1}), var2));
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("bq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 20424;
      if (q[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = p[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = r.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("bq", var14);
         }

         long var15 = ((long)var10[0] & 255L) << 56 | ((long)var10[1] & 255L) << 48 | ((long)var10[2] & 255L) << 40 | ((long)var10[3] & 255L) << 32 | ((long)var10[4] & 255L) << 24 | ((long)var10[5] & 255L) << 16 | ((long)var10[6] & 255L) << 8 | (long)var10[7] & 255L;
         q[var3] = var15;
      }

      return q[var3];
   }

   private static long c(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      long var7 = c(var4, var5);
      MethodHandle var9 = MethodHandles.constant(Long.TYPE, var7);
      var1.setTarget(MethodHandles.dropArguments(var9, 0, new Class[]{Integer.TYPE, Long.TYPE}));
      return var7;
   }

   private static CallSite c(MethodHandles.Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, new Object[]{var0, var3, var1}), var2));
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("bq" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "Well well well Look who is here";
   }
}
