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

public class bt extends br {
   private static final String[] a;
   private static final long b = d2.a(-2694780523740068459L, -5654708673200678772L, MethodHandles.lookup().lookupClass()).a(17076731614929L);
   private static final long[] c;
   private static final Integer[] e;
   private static final Map f;
   private static String TrilliumINC;

   public bt(long var1) {
      var1 = b ^ var1;
      super(-6121834013603692901L.I<invokedynamic>(-6121834013603692901L, var1));
   }

   public int a(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var20 = b ^ 23713012479095L;
      Cipher var12;
      Cipher var10000 = var12 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var13 = 1; var13 < 8; ++var13) {
         var10003[var13] = (byte)((int)(var20 << var13 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var11 = new String[12];
      int var17 = 0;
      String var16 = "â£ã\u00154+Ö¢\u0010a\u007fð·Åà\u0091Dr\u0007\u0097Å?´¶J\u0010ÓÉs\u0092ú8åþ¸\u0002M^\u0083+ÚÛ\u0010Ëê\u0019\u000eÉ|ÍÑøíYp\u0093\u008c\u00000\u0010å7vPÓ20ÄÐ_\u00862\u0016ô[ò\u0010¶UÍ\u0011\u009f\u0097¶gæ\u0001\u00923½Õ\u0017\u0006\u0010ò2/\u0006nG\u0006\u0010ã/)1$ ¦)\u0010¥=È¨¾póè\u009d\u0083+Ð.\u0092\u0004Ø\u0010=?#\u0085Ò_¥©¢·«\u0006k[¿±\u0010\u009a\u0005º\u009d\u0006òGlÿ\u0080@}1ùÕ-";
      int var18 = "â£ã\u00154+Ö¢\u0010a\u007fð·Åà\u0091Dr\u0007\u0097Å?´¶J\u0010ÓÉs\u0092ú8åþ¸\u0002M^\u0083+ÚÛ\u0010Ëê\u0019\u000eÉ|ÍÑøíYp\u0093\u008c\u00000\u0010å7vPÓ20ÄÐ_\u00862\u0016ô[ò\u0010¶UÍ\u0011\u009f\u0097¶gæ\u0001\u00923½Õ\u0017\u0006\u0010ò2/\u0006nG\u0006\u0010ã/)1$ ¦)\u0010¥=È¨¾póè\u009d\u0083+Ð.\u0092\u0004Ø\u0010=?#\u0085Ò_¥©¢·«\u0006k[¿±\u0010\u009a\u0005º\u009d\u0006òGlÿ\u0080@}1ùÕ-".length();
      char var15 = '\b';
      int var24 = -1;

      label54:
      while(true) {
         ++var24;
         String var25 = var16.substring(var24, var24 + var15);
         int var10001 = -1;

         while(true) {
            byte[] var19 = var12.doFinal(var25.getBytes("ISO-8859-1"));
            String var37 = a(var19).intern();
            switch (var10001) {
               case 0:
                  var11[var17++] = var37;
                  if ((var24 += var15) >= var18) {
                     f = new HashMap(13);
                     Cipher var0;
                     Cipher var27 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var39 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var20 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var20 << var1 * 8 >>> 56));
                     }

                     var27.init(2, var39.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[9];
                     int var3 = 0;
                     String var4 = "º\u001eS\u0011\u0085ÿoK\rÿô§\u009e\n\u00868Dê¬\u0090\u000fL¢\u0092sö/\u0087ª¼\u007f<->\u0091Û\u0086\u008f¾±W5\u009d)ÐL\u009c\u0012\u0088Ë\u0081o@-\u00902";
                     int var5 = "º\u001eS\u0011\u0085ÿoK\rÿô§\u009e\n\u00868Dê¬\u0090\u000fL¢\u0092sö/\u0087ª¼\u007f<->\u0091Û\u0086\u008f¾±W5\u009d)ÐL\u009c\u0012\u0088Ë\u0081o@-\u00902".length();
                     int var2 = 0;

                     label36:
                     while(true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var40 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        byte var44 = -1;

                        while(true) {
                           long var8 = var40;
                           byte[] var10 = var0.doFinal(new byte[]{(byte)((int)(var8 >>> 56)), (byte)((int)(var8 >>> 48)), (byte)((int)(var8 >>> 40)), (byte)((int)(var8 >>> 32)), (byte)((int)(var8 >>> 24)), (byte)((int)(var8 >>> 16)), (byte)((int)(var8 >>> 8)), (byte)((int)var8)});
                           long var46 = ((long)var10[0] & 255L) << 56 | ((long)var10[1] & 255L) << 48 | ((long)var10[2] & 255L) << 40 | ((long)var10[3] & 255L) << 32 | ((long)var10[4] & 255L) << 24 | ((long)var10[5] & 255L) << 16 | ((long)var10[6] & 255L) << 8 | (long)var10[7] & 255L;
                           switch (var44) {
                              case 0:
                                 var28[var10001] = var46;
                                 if (var2 >= var5) {
                                    c = var6;
                                    e = new Integer[9];
                                    String[] var29 = new String[true.w<invokedynamic>(19546, 3519531293716038756L ^ var20)];
                                    var29[0] = var11[2];
                                    var29[1] = var11[9];
                                    var29[2] = var11[0];
                                    var29[3] = var11[1];
                                    var29[4] = var11[10];
                                    var29[5] = var11[3];
                                    var29[true.w<invokedynamic>(28087, 2978299937632347521L ^ var20)] = var11[6];
                                    var29[true.w<invokedynamic>(29288, 327235739101723224L ^ var20)] = var11[5];
                                    var29[true.w<invokedynamic>(25472, 612792550702934967L ^ var20)] = var11[4];
                                    var29[true.w<invokedynamic>(22119, 3642333994227064405L ^ var20)] = var11[7];
                                    var29[true.w<invokedynamic>(11017, 1458189062159278908L ^ var20)] = var11[8];
                                    var29[true.w<invokedynamic>(11790, 8953141273527887421L ^ var20)] = var11[11];
                                    a = var29;
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var46;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "W<\u0089\u0005l\u0085ìþ\u007fHÖ@\"ÚÜ\u0000";
                                 var5 = "W<\u0089\u0005l\u0085ìþ\u007fHÖ@\"ÚÜ\u0000".length();
                                 var2 = 0;
                           }

                           var10001 = var2;
                           var2 += 8;
                           var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var40 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                           var44 = 0;
                        }
                     }
                  }

                  var15 = var16.charAt(var24);
                  break;
               default:
                  var11[var17++] = var37;
                  if ((var24 += var15) < var18) {
                     var15 = var16.charAt(var24);
                     continue label54;
                  }

                  var16 = "$\u0088Ög=ï\u009cØdÎca·TÆ÷\u0010£ËÂì\u001bÏt\u001e*\u009f¡j`snÞ";
                  var18 = "$\u0088Ög=ï\u009cØdÎca·TÆ÷\u0010£ËÂì\u001bÏt\u001e*\u009f¡j`snÞ".length();
                  var15 = 16;
                  var24 = -1;
            }

            ++var24;
            var25 = var16.substring(var24, var24 + var15);
            var10001 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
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

   private static int a(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 28207;
      if (e[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = c[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = f.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("bt", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         e[var3] = var15;
      }

      return e[var3];
   }

   private static int a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(Integer.TYPE, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, new Class[]{Integer.TYPE, Long.TYPE}));
      return var7;
   }

   private static CallSite a(MethodHandles.Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, new Object[]{var0, var3, var1}), var2));
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("bt" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "Well well well Look who is here";
   }
}
