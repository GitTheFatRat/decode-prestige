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

public final class O extends N {
   private final bL a;
   private float b;
   private boolean c;
   private long d;
   private static final long f = d2.a(-243228761022340521L, 5086326779536738175L, MethodHandles.lookup().lookupClass()).a(102742973949737L);
   private static final String[] g;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final Integer[] k;
   private static final Map l;
   private static final long[] p;
   private static final Long[] q;
   private static final Map r;
   private static String WalmartSolutions;

   public O(@NotNull bL var1, float var2, float var3, long var4, float var6, float var7) {
      var4 = f ^ var4;
      long var10001 = var4 ^ 84937788514564L;
      long var8 = (var4 ^ 84937788514564L) >>> 8;
      int var10 = (int)(var10001 << 56 >>> 56);
      Intrinsics.checkNotNullParameter(var1, true.p<invokedynamic>(30396, 4238168450606023817L ^ var4));
      super(var1, var8, (byte)var10, var2, var3, var6, var7);
      this.a = var1;
      this.ä<invokedynamic>(this, 0.3F, -4340154271485686732L, var4);
   }

   public final boolean c(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = f ^ var2;
      return this.Ä<invokedynamic>(this, -6723754156565060819L, var2);
   }

   public final void l(Object[] var1) {
      long var2 = (Long)var1[0];
      boolean var4 = (Boolean)var1[1];
      var2 = f ^ var2;
      this.ä<invokedynamic>(this, var4, -1251344580158656705L, var2);
   }

   public void k(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void f(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void h(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void i(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean d(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final String c(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var22 = f ^ 882842503652L;
      Cipher var24;
      Cipher var10000 = var24 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var22 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var25 = 1; var25 < 8; ++var25) {
         var10003[var25] = (byte)((int)(var22 << var25 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var31 = new String[12];
      int var29 = 0;
      String var28 = "¹È5®v/ý<\u001c÷WÄ:í;Ü`\"¹Å\u0090\u0086}(\u009a\u0097\u0084Ú<±@\u009d9\u0095\\À»\u001681Ä\u0019C\u0017Ñ37Ý\u009c\u0091\f\u008b\u00065Á\u0005¹\u0084tQ\u008ay¥U\u0082´,1ãV¤éÀ\u00108Î¨ûHÊ\u0084¤I\u009e|\u0090Ìö\fOkµü63u\u0019Eé¾\u009c÷\u008c3´Çq2BUu³\b@cúÍ1qV &Îö_êç%\u0085ñ\u0084º\u001bbþ\u0080÷FÌ0Ï\u009e>ësÕ\fC\\Ê\u0005³0\u001b\"´\bmyü\u001d\u0004¶\u0001+þH\u008b\u0084<¹\u0003ê[À3¢³\u0010>øÁ\u0086Ö \u0087X\u0015 @b&\u0096#ð\u0010\u009a¿Úg\r«ùà k\u0096Ãt\u0004\u001fn\u0010C2°\u0005Pê\u008d\u00916´¤ xÿ-\u0010X°Ã9Ü\u008aiH\u001eVèøîË\fÔ8Ì6\u009e\u001fÂ>\tÌ@ó´#ãÜê½Õ>º¸9h%ÇJ¨òs\u0014«L\u001c1ËzIaG¥\u0098©ÙY\u0096\u001e}O\u00947ÕRºâ\u009d'\u0019WLTM$uÖÚªBÅê\u009eþ\u0014C0\u00054¶ÍnQ?\u0002á\u0016\u008bkñ<±O\u0006\u0090\u0005\u008fÛ\u0005Ì£%±\u008az¿r\u0012m(î\u0098çF4ø[\r\u0081\u009b\u008bÔr¼\u0097 Q\r\u0095òÖË«\u001fà'ç\u0086\u0096\u0005ú³\u008a{çóX>û\u009eg\b4ÐÙ\t\u009e\u009e\u0010\u0007\u001dã\u0091æ\u0095]Åô«\u0013\u009dwlK8";
      int var30 = "¹È5®v/ý<\u001c÷WÄ:í;Ü`\"¹Å\u0090\u0086}(\u009a\u0097\u0084Ú<±@\u009d9\u0095\\À»\u001681Ä\u0019C\u0017Ñ37Ý\u009c\u0091\f\u008b\u00065Á\u0005¹\u0084tQ\u008ay¥U\u0082´,1ãV¤éÀ\u00108Î¨ûHÊ\u0084¤I\u009e|\u0090Ìö\fOkµü63u\u0019Eé¾\u009c÷\u008c3´Çq2BUu³\b@cúÍ1qV &Îö_êç%\u0085ñ\u0084º\u001bbþ\u0080÷FÌ0Ï\u009e>ësÕ\fC\\Ê\u0005³0\u001b\"´\bmyü\u001d\u0004¶\u0001+þH\u008b\u0084<¹\u0003ê[À3¢³\u0010>øÁ\u0086Ö \u0087X\u0015 @b&\u0096#ð\u0010\u009a¿Úg\r«ùà k\u0096Ãt\u0004\u001fn\u0010C2°\u0005Pê\u008d\u00916´¤ xÿ-\u0010X°Ã9Ü\u008aiH\u001eVèøîË\fÔ8Ì6\u009e\u001fÂ>\tÌ@ó´#ãÜê½Õ>º¸9h%ÇJ¨òs\u0014«L\u001c1ËzIaG¥\u0098©ÙY\u0096\u001e}O\u00947ÕRºâ\u009d'\u0019WLTM$uÖÚªBÅê\u009eþ\u0014C0\u00054¶ÍnQ?\u0002á\u0016\u008bkñ<±O\u0006\u0090\u0005\u008fÛ\u0005Ì£%±\u008az¿r\u0012m(î\u0098çF4ø[\r\u0081\u009b\u008bÔr¼\u0097 Q\r\u0095òÖË«\u001fà'ç\u0086\u0096\u0005ú³\u008a{çóX>û\u009eg\b4ÐÙ\t\u009e\u009e\u0010\u0007\u001dã\u0091æ\u0095]Åô«\u0013\u009dwlK8".length();
      char var27 = 16;
      int var36 = -1;

      label81:
      while(true) {
         ++var36;
         String var37 = var28.substring(var36, var36 + var27);
         int var10001 = -1;

         while(true) {
            byte[] var32 = var24.doFinal(var37.getBytes("ISO-8859-1"));
            String var53 = b(var32).intern();
            switch (var10001) {
               case 0:
                  var31[var29++] = var53;
                  if ((var36 += var27) >= var30) {
                     g = var31;
                     h = new String[12];
                     l = new HashMap(13);
                     Cipher var11;
                     Cipher var39 = var11 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var55 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var22 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var12 = 1; var12 < 8; ++var12) {
                        var10003[var12] = (byte)((int)(var22 << var12 * 8 >>> 56));
                     }

                     var39.init(2, var55.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var17 = new long[7];
                     int var14 = 0;
                     String var15 = "\u0006¼î#9\u009a\u0090Ö&Q\u001a\rØÏV\u0001ù¦\u0002\u008bµ\u0080\u001eFú\u008dÏOÿGÐk\n/Ê\u0005Êãõ\u0016";
                     int var16 = "\u0006¼î#9\u009a\u0090Ö&Q\u001a\rØÏV\u0001ù¦\u0002\u008bµ\u0080\u001eFú\u008dÏOÿGÐk\n/Ê\u0005Êãõ\u0016".length();
                     int var13 = 0;

                     label63:
                     while(true) {
                        var10001 = var13;
                        var13 += 8;
                        byte[] var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                        long[] var40 = var17;
                        var10001 = var14++;
                        long var56 = ((long)var18[0] & 255L) << 56 | ((long)var18[1] & 255L) << 48 | ((long)var18[2] & 255L) << 40 | ((long)var18[3] & 255L) << 32 | ((long)var18[4] & 255L) << 24 | ((long)var18[5] & 255L) << 16 | ((long)var18[6] & 255L) << 8 | (long)var18[7] & 255L;
                        byte var63 = -1;

                        while(true) {
                           long var19 = var56;
                           byte[] var21 = var11.doFinal(new byte[]{(byte)((int)(var19 >>> 56)), (byte)((int)(var19 >>> 48)), (byte)((int)(var19 >>> 40)), (byte)((int)(var19 >>> 32)), (byte)((int)(var19 >>> 24)), (byte)((int)(var19 >>> 16)), (byte)((int)(var19 >>> 8)), (byte)((int)var19)});
                           long var68 = ((long)var21[0] & 255L) << 56 | ((long)var21[1] & 255L) << 48 | ((long)var21[2] & 255L) << 40 | ((long)var21[3] & 255L) << 32 | ((long)var21[4] & 255L) << 24 | ((long)var21[5] & 255L) << 16 | ((long)var21[6] & 255L) << 8 | (long)var21[7] & 255L;
                           switch (var63) {
                              case 0:
                                 var40[var10001] = var68;
                                 if (var13 >= var16) {
                                    j = var17;
                                    k = new Integer[7];
                                    r = new HashMap(13);
                                    Cipher var0;
                                    Cipher var41 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    SecretKeyFactory var58 = SecretKeyFactory.getInstance("DES");
                                    byte[] var65 = new byte[]{(byte)((int)(var22 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                                    for(int var1 = 1; var1 < 8; ++var1) {
                                       var65[var1] = (byte)((int)(var22 << var1 * 8 >>> 56));
                                    }

                                    var41.init(2, var58.generateSecret(new DESKeySpec(var65)), new IvParameterSpec(new byte[8]));
                                    long[] var6 = new long[4];
                                    int var3 = 0;
                                    String var4 = "8µZzS\u0084J\u0088lh7\bÌ\u0019æÜ";
                                    int var5 = "8µZzS\u0084J\u0088lh7\bÌ\u0019æÜ".length();
                                    int var2 = 0;

                                    label47:
                                    while(true) {
                                       var10001 = var2;
                                       var2 += 8;
                                       byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                                       long[] var42 = var6;
                                       var10001 = var3++;
                                       long var59 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                                       byte var66 = -1;

                                       while(true) {
                                          long var8 = var59;
                                          byte[] var10 = var0.doFinal(new byte[]{(byte)((int)(var8 >>> 56)), (byte)((int)(var8 >>> 48)), (byte)((int)(var8 >>> 40)), (byte)((int)(var8 >>> 32)), (byte)((int)(var8 >>> 24)), (byte)((int)(var8 >>> 16)), (byte)((int)(var8 >>> 8)), (byte)((int)var8)});
                                          var68 = ((long)var10[0] & 255L) << 56 | ((long)var10[1] & 255L) << 48 | ((long)var10[2] & 255L) << 40 | ((long)var10[3] & 255L) << 32 | ((long)var10[4] & 255L) << 24 | ((long)var10[5] & 255L) << 16 | ((long)var10[6] & 255L) << 8 | (long)var10[7] & 255L;
                                          switch (var66) {
                                             case 0:
                                                var42[var10001] = var68;
                                                if (var2 >= var5) {
                                                   p = var6;
                                                   q = new Long[4];
                                                   return;
                                                }
                                                break;
                                             default:
                                                var42[var10001] = var68;
                                                if (var2 < var5) {
                                                   continue label47;
                                                }

                                                var4 = "e\u0014ãærÌ;ò¡¿È\u0005{\u007f\u009f\u0086";
                                                var5 = "e\u0014ãærÌ;ò¡¿È\u0005{\u007f\u009f\u0086".length();
                                                var2 = 0;
                                          }

                                          var10001 = var2;
                                          var2 += 8;
                                          var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                                          var42 = var6;
                                          var10001 = var3++;
                                          var59 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                                          var66 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 var40[var10001] = var68;
                                 if (var13 < var16) {
                                    continue label63;
                                 }

                                 var15 = "\u0093ýUQ\u0005Ò]/Ïì}ö\u000ek«d";
                                 var16 = "\u0093ýUQ\u0005Ò]/Ïì}ö\u000ek«d".length();
                                 var13 = 0;
                           }

                           var10001 = var13;
                           var13 += 8;
                           var18 = var15.substring(var10001, var13).getBytes("ISO-8859-1");
                           var40 = var17;
                           var10001 = var14++;
                           var56 = ((long)var18[0] & 255L) << 56 | ((long)var18[1] & 255L) << 48 | ((long)var18[2] & 255L) << 40 | ((long)var18[3] & 255L) << 32 | ((long)var18[4] & 255L) << 24 | ((long)var18[5] & 255L) << 16 | ((long)var18[6] & 255L) << 8 | (long)var18[7] & 255L;
                           var63 = 0;
                        }
                     }
                  }

                  var27 = var28.charAt(var36);
                  break;
               default:
                  var31[var29++] = var53;
                  if ((var36 += var27) < var30) {
                     var27 = var28.charAt(var36);
                     continue label81;
                  }

                  var28 = "\u008c\u0080?\u008fÆ|<r*CÝ+{)\u0018\u0094\u00106Ös\u0012@\u007f¦_2\u0087ÝîëOØQ";
                  var30 = "\u008c\u0080?\u008fÆ|<r*CÝ+{)\u0018\u0094\u00106Ös\u0012@\u007f¦_2\u0087ÝîëOØQ".length();
                  var27 = 16;
                  var36 = -1;
            }

            ++var36;
            var37 = var28.substring(var36, var36 + var27);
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

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 28979;
      if (h[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = i.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("O", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = g[var5].getBytes("ISO-8859-1");
         h[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return h[var5];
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
         throw new RuntimeException("O" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 7005;
      if (k[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = j[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = l.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("O", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         k[var3] = var15;
      }

      return k[var3];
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
         throw new RuntimeException("O" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22897;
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
            throw new RuntimeException("O", var14);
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
         throw new RuntimeException("O" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "WelmerSalatin wos hur";
   }
}
