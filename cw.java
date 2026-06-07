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

public final class cW {
   private final String a;
   private float b;
   private float c;
   private float d;
   private float e;
   private String f;
   private boolean g;
   private int h;
   private long i;
   private static final long j = d2.a(-3672924819171233889L, 876924645246677095L, MethodHandles.lookup().lookupClass()).a(176948187662794L);
   private static final String[] k;
   private static final String[] l;
   private static final Map m = new HashMap(13);
   private static final long[] n;
   private static final Integer[] o;
   private static final Map p;
   private static final long[] q;
   private static final Long[] r;
   private static final Map s;
   private static String WalmartSolutions;

   public cW(@NotNull String var1, long var2) {
      var2 = j ^ var2;
      Intrinsics.checkNotNullParameter(var1, true.a<invokedynamic>(13325, 5337631079941942960L ^ var2));
      super();
      this.a = var1;
      this.ä<invokedynamic>(this, "", 3522666104321831571L, var2);
      this.ä<invokedynamic>(this, true.x<invokedynamic>(18247, 3157995655156826283L ^ var2), 3566226277377342237L, var2);
   }

   public final String a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = j ^ var2;
      return this.Ä<invokedynamic>(this, 1470719016291948057L, var2);
   }

   public final void a(@NotNull String var1, long var2) {
      var2 = j ^ var2;
      Intrinsics.checkNotNullParameter(var1, true.a<invokedynamic>(30321, 2615530279330260123L ^ var2));
      this.ä<invokedynamic>(this, var1, 8697048124771285698L, var2);
   }

   public final boolean a(Object[] var1) {
      int var3 = (Integer)var1[0];
      int var4 = (Integer)var1[1];
      int var2 = (Integer)var1[2];
      long var5 = ((long)var3 << 48 | (long)var4 << 48 >>> 16 | (long)var2 << 32 >>> 32) ^ j;
      return this.Ä<invokedynamic>(this, -6873084041514773658L, var5);
   }

   public final void a(Object[] var1) {
      boolean var4 = (Boolean)var1[0];
      long var2 = (Long)var1[1];
      var2 = j ^ var2;
      this.ä<invokedynamic>(this, var4, 3073336777507641693L, var2);
   }

   public final int a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = j ^ var2;
      return this.Ä<invokedynamic>(this, 6202798167211842676L, var2);
   }

   public final void b(Object[] var1) {
      long var2 = (Long)var1[0];
      int var4 = (Integer)var1[1];
      var2 = j ^ var2;
      this.ä<invokedynamic>(this, var4, -1092497503311775050L, var2);
   }

   public final void c(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void d(Object[] var1) {
      int var3 = (Integer)var1[0];
      long var5 = (Long)var1[1];
      int var4 = (Integer)var1[2];
      float var2 = (Float)var1[3];
      var5 = j ^ var5;
      long var10001 = var5 ^ 52113561769438L;
      int var7 = (int)((var5 ^ 52113561769438L) >>> 48);
      int var8 = (int)(var10001 << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      this.c(new Object[]{var3, var4, var2, 0.8F, (char)var7, var8, var9});
   }

   public final void e(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void f(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void g(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean b(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void h(Object[] var1) {
      float var4 = (Float)var1[0];
      float var5 = (Float)var1[1];
      long var2 = (Long)var1[2];
      var2 = j ^ var2;
      this.ä<invokedynamic>(this, var4, 539492047724015639L, var2);
      this.ä<invokedynamic>(this, var5, 518484817976116246L, var2);
   }

   public final void i(Object[] var1) {
      float var2 = (Float)var1[0];
      long var3 = (Long)var1[1];
      float var5 = (Float)var1[2];
      var3 = j ^ var3;
      this.ä<invokedynamic>(this, var2, 471288416877388620L, var3);
      this.ä<invokedynamic>(this, var5, 555215855835169187L, var3);
   }

   private final String b(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final boolean c(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = j ^ var2;
      String[] var4 = -2391910618945139586L.ã<invokedynamic>(-2391910618945139586L, var2);

      int var10000;
      label32: {
         try {
            var10000 = ((CharSequence)this.Ä<invokedynamic>(this, -2383521866406847332L, var2)).length();
            if (var4 != null) {
               return (boolean)var10000;
            }

            if (var10000 > 0) {
               break label32;
            }
         } catch (NullPointerException var5) {
            throw var5.ã<invokedynamic>(var5, -2398480771611142411L, var2);
         }

         var10000 = 0;
         return (boolean)var10000;
      }

      var10000 = 1;
      return (boolean)var10000;
   }

   public final void j(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = j ^ var2;
      this.ä<invokedynamic>(this, "", -44360946502681326L, var2);
   }

   static {
      long var22 = j ^ 62718395250651L;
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
      String var28 = "TK=XùC3ØÛ\u009bént\u0097©a\u0092ü4þé3ú÷U\u009fé\u008dÑ\u0000kqå\u0096ª\u0013÷\u0082Ü®·\u009eùÙ\u0098Ôî\u0003á\u0005¶sßJîP«Ãv\u007f\u0098ôÆ$\u0000\tÝ¿#\u0083¤Ù\u0089w2\u0003á'\u0013j!\u0007T\u0090sâa\u008d\u0010$\u001d\u001d\u0002\u0081\u0096\u009b\u0014¹uÏ\u0095\u009aþJùXQo\u0002pÜ+I\u001a\u0098\u0007ÜÛ©e\u0006\u000bÝ_oã\u0006\u0002l9¥\u000fÌ\u008e\u008c?I8\u0085\u008dÎ\u0082ç\u0016§û5¬\t\u00850\u001dkÏ\u0087\t\u000f1M\u0089Ê[\u0006¶ËÞû\u008f(P;\u0096Ï\u0090kbO`db¬<\u0095iÄ\b\u0007r\u0012^\u0003o\u000b} Ö\u009bïÂ=\u009dÜs²\u0007¨¸^\u0006@ùIÊD\u0084ô\u0080 a\u008céÂ\u0011c5¬Ö";
      int var30 = "TK=XùC3ØÛ\u009bént\u0097©a\u0092ü4þé3ú÷U\u009fé\u008dÑ\u0000kqå\u0096ª\u0013÷\u0082Ü®·\u009eùÙ\u0098Ôî\u0003á\u0005¶sßJîP«Ãv\u007f\u0098ôÆ$\u0000\tÝ¿#\u0083¤Ù\u0089w2\u0003á'\u0013j!\u0007T\u0090sâa\u008d\u0010$\u001d\u001d\u0002\u0081\u0096\u009b\u0014¹uÏ\u0095\u009aþJùXQo\u0002pÜ+I\u001a\u0098\u0007ÜÛ©e\u0006\u000bÝ_oã\u0006\u0002l9¥\u000fÌ\u008e\u008c?I8\u0085\u008dÎ\u0082ç\u0016§û5¬\t\u00850\u001dkÏ\u0087\t\u000f1M\u0089Ê[\u0006¶ËÞû\u008f(P;\u0096Ï\u0090kbO`db¬<\u0095iÄ\b\u0007r\u0012^\u0003o\u000b} Ö\u009bïÂ=\u009dÜs²\u0007¨¸^\u0006@ùIÊD\u0084ô\u0080 a\u008céÂ\u0011c5¬Ö".length();
      char var27 = 'X';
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
                     k = var31;
                     l = new String[6];
                     p = new HashMap(13);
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
                     String var15 = "Ôð\u001f^3è\u0002ÌÄÙÔ}¸²\u0003Ðð¤\u009c\u0088\u001cÀT\u0098¯Ýfz#Ô,Xû\u008f±÷Í.\u007f+±w\u0011m¹6Ã(";
                     int var16 = "Ôð\u001f^3è\u0002ÌÄÙÔ}¸²\u0003Ðð¤\u009c\u0088\u001cÀT\u0098¯Ýfz#Ô,Xû\u008f±÷Í.\u007f+±w\u0011m¹6Ã(".length();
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
                                    n = var17;
                                    o = new Integer[8];
                                    s = new HashMap(13);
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
                                    String var4 = "6Û@a«\u0013ÿ\u0014_h,Y5O¾Ø";
                                    int var5 = "6Û@a«\u0013ÿ\u0014_h,Y5O¾Ø".length();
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

                                    q = var6;
                                    r = new Long[2];
                                    return;
                                 }
                                 break;
                              default:
                                 var39[var10001] = var62;
                                 if (var13 < var16) {
                                    continue label54;
                                 }

                                 var15 = "À!A§e¶6\u001b^Aâüúe<\u009b";
                                 var16 = "À!A§e¶6\u001b^Aâüúe<\u009b".length();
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

                  var28 = "S'Úß·«að7K\u001ehSU\u0080¯\u0098¸\u0019F\u009dhß~B\u008c\u0084\u0001\u0099ê:\u008b\u009f\u0001\bo,@r\u001f÷Æû#z<öN\u0093\u0001/â\u001b\u009cî{Û\u0004Þ\u001a*±à\u00adN\t²÷D*(\rÌ\u001a\u001cGþïHZº\u0000%\u0092Ã\b\u0096Å\u0010®ûíÉ\u001cã¿\u0000=Ï¥²·Á\bh";
                  var30 = "S'Úß·«að7K\u001ehSU\u0080¯\u0098¸\u0019F\u009dhß~B\u008c\u0084\u0001\u0099ê:\u008b\u009f\u0001\bo,@r\u001f÷Æû#z<öN\u0093\u0001/â\u001b\u009cî{Û\u0004Þ\u001a*±à\u00adN\t²÷D*(\rÌ\u001a\u001cGþïHZº\u0000%\u0092Ã\b\u0096Å\u0010®ûíÉ\u001cã¿\u0000=Ï¥²·Á\bh".length();
                  var27 = 'X';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 11081;
      if (l[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = m.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("cW", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = k[var5].getBytes("ISO-8859-1");
         l[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return l[var5];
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
         throw new RuntimeException("cW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 30235;
      if (o[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = n[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = p.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("cW", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         o[var3] = var15;
      }

      return o[var3];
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
         throw new RuntimeException("cW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static long c(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 9125;
      if (r[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = q[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = s.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               s.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("cW", var14);
         }

         long var15 = ((long)var10[0] & 255L) << 56 | ((long)var10[1] & 255L) << 48 | ((long)var10[2] & 255L) << 40 | ((long)var10[3] & 255L) << 32 | ((long)var10[4] & 255L) << 24 | ((long)var10[5] & 255L) << 16 | ((long)var10[6] & 255L) << 8 | (long)var10[7] & 255L;
         r[var3] = var15;
      }

      return r[var3];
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
         throw new RuntimeException("cW" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "WelmerSalatin wos hur";
   }
}
