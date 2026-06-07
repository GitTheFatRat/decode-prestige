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
import org.jetbrains.annotations.NotNull;

public final class b7 extends bW {
   private final bQ a;
   private final bP b;
   private final bP c;
   private final bL f;
   private final cZ d;
   private static final long g = d2.a(876888827816867187L, 1988566100488395129L, MethodHandles.lookup().lookupClass()).a(45080841601564L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long[] k;
   private static final Integer[] l;
   private static final Map m;
   private static int _Well well well Look who is here _;

   public b7(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 118038820991576L;
      long var10001 = var1 ^ 49069840748269L;
      int var5 = (int)((var1 ^ 49069840748269L) >>> 48);
      int var6 = (int)(var10001 << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      long var8 = var1 ^ 4004271979775L;
      long var10 = var1 ^ 31129986698623L;
      long var12 = var1 ^ 114907684367813L;
      long var14 = var1 ^ 43713670040586L;
      long var16 = var1 ^ 66094127762399L;
      super(true.v<invokedynamic>(27616, 3112177632021430975L ^ var1), -1945792535070072641L.I<invokedynamic>(-1945792535070072641L, var1), var8, true.v<invokedynamic>(3184, 2116035291258856747L ^ var1));
      this.a = this.a(true.v<invokedynamic>(19320, 686722016656286249L ^ var1), 30.0F, 50.0F, var16, 0.0F, 300.0F).a(true.v<invokedynamic>(27002, 4056355282877268002L ^ var1), var3);
      this.b = this.a((char)var5, true.v<invokedynamic>(32662, 9089436891403278022L ^ var1), 0, (char)var6, 1, true.k<invokedynamic>(10256, 679898599214249087L ^ var1), var7).a(true.v<invokedynamic>(30962, 6262443756776378785L ^ var1), var12);
      this.c = this.a((char)var5, true.v<invokedynamic>(12713, 2767615785957103863L ^ var1), 5, (char)var6, 1, true.k<invokedynamic>(21451, 8104459136124096421L ^ var1), var7).a(true.v<invokedynamic>(7966, 7760218976239367746L ^ var1), var12);
      this.f = this.a(true.v<invokedynamic>(32554, 9121843233732843127L ^ var1), -1, var14);
      this.d = new cZ(var10);
   }

   @aW
   public final void a(@NotNull aF param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var11 = g ^ 119260425444946L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var14 = 1; var14 < 8; ++var14) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[12];
      int var18 = 0;
      String var17 = "è÷2\u0003IÓ\t\u000eåðòÆ`EiöHc\"\u00ad\u00982\rU\u000fÃfN¶Å\u0090ç<n]\u0087HóX\\ª\u0098Xó,j]óÊ£r\n\u0014Qg¸ø\u00adÿ¶\u0090£<AÅ]\u0092\u0091\u000f\u0016)3cw£S\u008cë7\b\u0018\u009a=\u009aªb¸\u008b\u0094ÒÆ\u0004\u009dÏì2@û\u0007\t¹ý¶u\u0095({Ë\u0085Ï:¿$\u0007K5Å5d\u0019ßC\u0018Ì|\u0084´\u0005 K¥è\r\u0006=í¶8\u009dw\u0081\u0099\u0087UF]8³¹Q~\u0095_â\u00048(²\u0086æz¸hÐ\u0094\b\u0016é=\u0085Q\u0016Ç\u0014\u0098§÷ákÒ*I\u0018yn,\u001e\u0011µ\u0097t\u0099¯TÇà\u0006z=bZ\u0014ó\u0018¾\u009a¤kÔ\u0088ô¶¦q\r\u0082g·\u0004EdÌ¬\u0089\u0086\u0093\u0083\u0006\u0018ä\u0099g\\\u001b,a\u0016\u0013E#95Íi³Ø<ã3+?~\u000f\u0010ºì\u0014urì\u0012÷w\u009fú¶¹\u009f\u0013\u000b@ªÊ\u0019\u0094\u0092v  \u008e¦9\"#ê3\\ÂËÃ\"Vc\u009b\u008eì\u008b\u0093\u008b\u0002Xj\u0007hë ¯\u0098åôÇý\u001fn$º¹¾\u0092\u0081ñ\"Í\u001f\u0091Ü\u001f³,+ ¤y\u0003³8ç(½.\u000bqåGë\u0084Ðm\u001d-?ý\u001f\u001a³¾}ã\u0001\u0083\r\u0003\\\u009chÜV\u009a^î\u0013SÅîJ1p°î|(d¹Uö\u008b\u007fÞ\u009bÁ\u0010ì\u0010\u007f\u0010Ú~¹O\u009eÿ_4åwô\u0001¥ç";
      int var19 = "è÷2\u0003IÓ\t\u000eåðòÆ`EiöHc\"\u00ad\u00982\rU\u000fÃfN¶Å\u0090ç<n]\u0087HóX\\ª\u0098Xó,j]óÊ£r\n\u0014Qg¸ø\u00adÿ¶\u0090£<AÅ]\u0092\u0091\u000f\u0016)3cw£S\u008cë7\b\u0018\u009a=\u009aªb¸\u008b\u0094ÒÆ\u0004\u009dÏì2@û\u0007\t¹ý¶u\u0095({Ë\u0085Ï:¿$\u0007K5Å5d\u0019ßC\u0018Ì|\u0084´\u0005 K¥è\r\u0006=í¶8\u009dw\u0081\u0099\u0087UF]8³¹Q~\u0095_â\u00048(²\u0086æz¸hÐ\u0094\b\u0016é=\u0085Q\u0016Ç\u0014\u0098§÷ákÒ*I\u0018yn,\u001e\u0011µ\u0097t\u0099¯TÇà\u0006z=bZ\u0014ó\u0018¾\u009a¤kÔ\u0088ô¶¦q\r\u0082g·\u0004EdÌ¬\u0089\u0086\u0093\u0083\u0006\u0018ä\u0099g\\\u001b,a\u0016\u0013E#95Íi³Ø<ã3+?~\u000f\u0010ºì\u0014urì\u0012÷w\u009fú¶¹\u009f\u0013\u000b@ªÊ\u0019\u0094\u0092v  \u008e¦9\"#ê3\\ÂËÃ\"Vc\u009b\u008eì\u008b\u0093\u008b\u0002Xj\u0007hë ¯\u0098åôÇý\u001fn$º¹¾\u0092\u0081ñ\"Í\u001f\u0091Ü\u001f³,+ ¤y\u0003³8ç(½.\u000bqåGë\u0084Ðm\u001d-?ý\u001f\u001a³¾}ã\u0001\u0083\r\u0003\\\u009chÜV\u009a^î\u0013SÅîJ1p°î|(d¹Uö\u008b\u007fÞ\u009bÁ\u0010ì\u0010\u007f\u0010Ú~¹O\u009eÿ_4åwô\u0001¥ç".length();
      char var16 = 'P';
      int var24 = -1;

      label54:
      while(true) {
         ++var24;
         String var25 = var17.substring(var24, var24 + var16);
         int var10001 = -1;

         while(true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = c(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     h = var20;
                     i = new String[12];
                     m = new HashMap(13);
                     Cipher var0;
                     Cipher var27 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var38 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var27.init(2, var38.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[6];
                     int var3 = 0;
                     String var4 = ",l^·\u0000n¨\u001f\u001d¾m#hvÐ\u00872²\u001b³óð\fO\u0003\u008a\u0013(àDjC";
                     int var5 = ",l^·\u0000n¨\u001f\u001d¾m#hvÐ\u00872²\u001b³óð\fO\u0003\u008a\u0013(àDjC".length();
                     int var2 = 0;

                     label36:
                     while(true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var39 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while(true) {
                           long var8 = var39;
                           byte[] var10 = var0.doFinal(new byte[]{(byte)((int)(var8 >>> 56)), (byte)((int)(var8 >>> 48)), (byte)((int)(var8 >>> 40)), (byte)((int)(var8 >>> 32)), (byte)((int)(var8 >>> 24)), (byte)((int)(var8 >>> 16)), (byte)((int)(var8 >>> 8)), (byte)((int)var8)});
                           long var45 = ((long)var10[0] & 255L) << 56 | ((long)var10[1] & 255L) << 48 | ((long)var10[2] & 255L) << 40 | ((long)var10[3] & 255L) << 32 | ((long)var10[4] & 255L) << 24 | ((long)var10[5] & 255L) << 16 | ((long)var10[6] & 255L) << 8 | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    k = var6;
                                    l = new Integer[6];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "ªdà®_-tÊ\u0001²ýÜ1¿W ";
                                 var5 = "ªdà®_-tÊ\u0001²ýÜ1¿W ".length();
                                 var2 = 0;
                           }

                           var10001 = var2;
                           var2 += 8;
                           var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var39 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "«°f¬ÌÍÞÓvLÙZ@\u0096\u00856 f\u0082\u0099\u0081ê+\u001aºì\u0018}Úå,\u008f\u0003\u008c9ë\u009c Ô4Ç\u0004Í%ÏÏF/è";
                  var19 = "«°f¬ÌÍÞÓvLÙZ@\u0096\u00856 f\u0082\u0099\u0081ê+\u001aºì\u0018}Úå,\u008f\u0003\u008c9ë\u009c Ô4Ç\u0004Í%ÏÏF/è".length();
                  var16 = 16;
                  var24 = -1;
            }

            ++var24;
            var25 = var17.substring(var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19832;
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
            throw new RuntimeException("b7", var10);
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
         throw new RuntimeException("b7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 14412;
      if (l[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = k[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = m.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("b7", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         l[var3] = var15;
      }

      return l[var3];
   }

   private static int d(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(Integer.TYPE, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, new Class[]{Integer.TYPE, Long.TYPE}));
      return var7;
   }

   private static CallSite d(MethodHandles.Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, new Object[]{var0, var3, var1}), var2));
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("b7" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
