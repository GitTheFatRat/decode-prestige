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
import net.minecraft.class_1743;
import net.minecraft.class_1799;
import net.minecraft.class_746;
import org.jetbrains.annotations.NotNull;

public final class b_ extends bW {
   private final bR a;
   private final bP b;
   private Integer c;
   private static final long g = d2.a(-7327027100933910222L, -8725427332257884642L, MethodHandles.lookup().lookupClass()).a(94397298818123L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long[] k;
   private static final Integer[] l;
   private static final Map m;
   private static int _Fun Fact This crack was provided by LvStrng and 3000IQPlay _;

   public b_(long var1) {
      var1 = g ^ var1;
      long var10001 = var1 ^ 94978918344672L;
      int var3 = (int)((var1 ^ 94978918344672L) >>> 48);
      int var4 = (int)(var10001 << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      long var6 = var1 ^ 133481810646514L;
      long var8 = var1 ^ 20070137349320L;
      long var10 = var1 ^ 19257505424238L;
      long var12 = var1 ^ 98215527129592L;
      long var14 = var1 ^ 29050058408232L;
      super(true.h<invokedynamic>(9797, 1502607004107111168L ^ var1), -3637395674705789005L.I<invokedynamic>(-3637395674705789005L, var1), var6, true.h<invokedynamic>(13124, 2110499259403005447L ^ var1));
      String var10002 = 3801.h<invokedynamic>(3801, 6019336359733187469L ^ var1);
      String var10004 = 17893.h<invokedynamic>(17893, 593156240665319586L ^ var1);
      String[] var16 = new String[]{true.h<invokedynamic>(13127, 6220911836068212230L ^ var1), true.h<invokedynamic>(18695, 8304893815837922378L ^ var1), true.h<invokedynamic>(3171, 779170806051459369L ^ var1)};
      this.a = this.a(var10002, var14, var10004, var16).a(var10, true.h<invokedynamic>(27983, 1121921051405496327L ^ var1));
      this.b = this.a((char)var3, true.h<invokedynamic>(28122, 6533241844185444499L ^ var1), true.v<invokedynamic>(26525, 8683963860023201286L ^ var1), (char)var4, 0, true.v<invokedynamic>(21674, 2539845849037864242L ^ var1), var5).a(true.h<invokedynamic>(1320, 6086087093769820270L ^ var1), var8).a(b_::a, var12);
   }

   @aW
   public final void a(@NotNull ay param1) {
      // $FF: Couldn't be decompiled
   }

   public void d(Object[] var1) {
      long var2 = (Long)var1[0];
      this.ä<invokedynamic>(this, (Integer)null, -4998508168397594016L, var2);
   }

   private final int b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = g ^ var2;
      long var4 = var2 ^ 47645274271382L;
      String[] var10000 = -1366154137282969670L.ã<invokedynamic>(-1366154137282969670L, var2);
      int var7 = 0;
      String[] var6 = var10000;

      label26:
      while(var7 < true.v<invokedynamic>(7167, 4322650135113896823L ^ var2)) {
         int var11 = var7;

         label24:
         while(true) {
            int var8 = var11;
            ++var7;
            class_746 var12 = this.a((Object[])(new Object[]{var4})).Ä<invokedynamic>(this.a((Object[])(new Object[]{var4})), -1365297098603650889L, var2);
            Intrinsics.checkNotNull(var12);
            class_1799 var9 = var12.method_31548().method_5438(var8);
            var11 = var9.method_7909() instanceof class_1743;

            do {
               if (var11 == 0) {
                  continue label26;
               }

               var11 = var8;
               if (var2 <= 0L) {
                  continue label24;
               }
            } while(var6 != null);

            return var8;
         }
      }

      return -1;
   }

   private final boolean b(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private static final boolean a(b_ var0, Integer var1) {
      long var2 = g ^ 91157376880488L;
      long var4 = var2 ^ 64204670307500L;
      String[] var10000 = 1168704889271845512L.ã<invokedynamic>(1168704889271845512L, var2);
      Intrinsics.checkNotNullParameter(var0, true.h<invokedynamic>(1733, 6052797199543437227L ^ var2));
      String[] var6 = var10000;

      label32: {
         try {
            Intrinsics.checkNotNullParameter(var1, true.h<invokedynamic>(17100, 9099739643382481831L ^ var2));
            var8 = Intrinsics.areEqual(var0.Ä<invokedynamic>(var0, 1167411851823534746L, var2).a(new Object[]{var4}), true.h<invokedynamic>(32606, 1199847692904955454L ^ var2));
            if (var6 != null) {
               return var8;
            }

            if (!var8) {
               break label32;
            }
         } catch (NullPointerException var7) {
            throw var7.ã<invokedynamic>(var7, 1252492995256234260L, var2);
         }

         var8 = false;
         return var8;
      }

      var8 = true;
      return var8;
   }

   static {
      long var11 = g ^ 32354995509777L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var14 = 1; var14 < 8; ++var14) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[17];
      int var18 = 0;
      String var17 = "E2\u008fÁëº\u000b©¼\u0098(Ð+\u0088\u0002Î(Õ£ \u0006rl×e\u0004QFñ6P\u009f@T{a\u009fw\u0080\u009eFL\u0000ÇôF\u0019\u0012,\u0005Ô\u00189Á{-TH{Þ\u0004÷ø÷ÐS\u0002}KÇR×2Q-;]v\u0010p\u009dà¿ã[:\në±\u0089¢\u0002\u00141wÙf?áà\f\u0014_\u008bø=>ó\u0093ð\u0095(åj\u0089g(¯aëeôç\u009e5\u0091°ÓQ´\u0010\u0093tU-´6ã÷\u001d\u008e\u0094ÑË¥'¿\u0010\u0010D\u0012Ï<ì*\u0003\u0012²®*2i\u0003(\u0010ë|RU~\u000fÿ¯AÈ{\fÎQcÎ(\u0015é<À¥ö,ç5Ð\u009d\u009dlØÙ÷l\t\u0097\u001bÚ,¹@à5ÖÉÈË\u0082®MX\f\u009f\"\u000b\u00ad·X\u0089=\u000bA\u0006®,\u0098À\u0087C]a¤q\u0016Ë~Ì\u0000ði\u0092Î3ü÷Ðç\u0082}Z¤\u001a?E¿ZóM\u009a¦%\u0015\u009a\u0016gþ\u009fÊ\rÕ\u008c¤q%'\u000f1\nµg\u0088~\u0099¯\u0010'DÏ58ÝÄ\u0000ç\u0015´ç-òôæ^%Ö©7x:(ü³ê»aS\r\u000f\u008br~Pò(A\u0095\u001be¹ «\u0080\u001aÈï¤£9÷Lm\u0082s\u0080ªËïÈÙ :DÀ\u007fÑþ4\u0000\u0089\u0089\fãËîy\u0080\u008e\n¸\u0084vÃ(\u0097¢}cJ~SòAT$Zdá\u0011y+¼\u0080@âÀ)].,êqA3$ú^O\u008aÂéK·l\u007fú\u0084\ny\u0093\u0085c\u009a\u001cÑô¼cÏ\u0010\u0082íNfß\u0003C\u001c^\u001dõó+ñ\u008dº\u0010Ì|êÃ®¹ìåH\u0084k\t9JÍ\u0087\u00105íØ\u0089Í`J\u0099¡\u0092C\u0086.\u0010\u000e¹8Ë8òÊCÉ0{£ª¨d\u0005KÚ\u0080U.\u009bÇ¥UU\u009f¡.Ç\f<\u0019\u0080åâ\u009dÎ¨/²]º@²,T«\u0011±÷.ï#\u0096\u0083g\u0007|(Ý¯ÅröLpvâ)\u0016Wê¸\u009b/)xÓ\u0084\u0005/§E\f\b\u008f7\n×\u001câ\u0007\u0089\u008fecÁ\u00881\u0010T¹Û\u008fµNù\u0080`\u0082/h÷5®\u0085";
      int var19 = "E2\u008fÁëº\u000b©¼\u0098(Ð+\u0088\u0002Î(Õ£ \u0006rl×e\u0004QFñ6P\u009f@T{a\u009fw\u0080\u009eFL\u0000ÇôF\u0019\u0012,\u0005Ô\u00189Á{-TH{Þ\u0004÷ø÷ÐS\u0002}KÇR×2Q-;]v\u0010p\u009dà¿ã[:\në±\u0089¢\u0002\u00141wÙf?áà\f\u0014_\u008bø=>ó\u0093ð\u0095(åj\u0089g(¯aëeôç\u009e5\u0091°ÓQ´\u0010\u0093tU-´6ã÷\u001d\u008e\u0094ÑË¥'¿\u0010\u0010D\u0012Ï<ì*\u0003\u0012²®*2i\u0003(\u0010ë|RU~\u000fÿ¯AÈ{\fÎQcÎ(\u0015é<À¥ö,ç5Ð\u009d\u009dlØÙ÷l\t\u0097\u001bÚ,¹@à5ÖÉÈË\u0082®MX\f\u009f\"\u000b\u00ad·X\u0089=\u000bA\u0006®,\u0098À\u0087C]a¤q\u0016Ë~Ì\u0000ði\u0092Î3ü÷Ðç\u0082}Z¤\u001a?E¿ZóM\u009a¦%\u0015\u009a\u0016gþ\u009fÊ\rÕ\u008c¤q%'\u000f1\nµg\u0088~\u0099¯\u0010'DÏ58ÝÄ\u0000ç\u0015´ç-òôæ^%Ö©7x:(ü³ê»aS\r\u000f\u008br~Pò(A\u0095\u001be¹ «\u0080\u001aÈï¤£9÷Lm\u0082s\u0080ªËïÈÙ :DÀ\u007fÑþ4\u0000\u0089\u0089\fãËîy\u0080\u008e\n¸\u0084vÃ(\u0097¢}cJ~SòAT$Zdá\u0011y+¼\u0080@âÀ)].,êqA3$ú^O\u008aÂéK·l\u007fú\u0084\ny\u0093\u0085c\u009a\u001cÑô¼cÏ\u0010\u0082íNfß\u0003C\u001c^\u001dõó+ñ\u008dº\u0010Ì|êÃ®¹ìåH\u0084k\t9JÍ\u0087\u00105íØ\u0089Í`J\u0099¡\u0092C\u0086.\u0010\u000e¹8Ë8òÊCÉ0{£ª¨d\u0005KÚ\u0080U.\u009bÇ¥UU\u009f¡.Ç\f<\u0019\u0080åâ\u009dÎ¨/²]º@²,T«\u0011±÷.ï#\u0096\u0083g\u0007|(Ý¯ÅröLpvâ)\u0016Wê¸\u009b/)xÓ\u0084\u0005/§E\f\b\u008f7\n×\u001câ\u0007\u0089\u008fecÁ\u00881\u0010T¹Û\u008fµNù\u0080`\u0082/h÷5®\u0085".length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while(true) {
         ++var23;
         String var24 = var17.substring(var23, var23 + var16);
         int var10001 = -1;

         while(true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = c(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     h = var20;
                     i = new String[17];
                     m = new HashMap(13);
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
                     String var4 = "ÐÃa/Ù4jè8 \u001f\u0085¬k6yST¿b\"½Ð\u0010";
                     int var5 = "ÐÃa/Ù4jè8 \u001f\u0085¬k6yST¿b\"½Ð\u0010".length();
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

                     k = var6;
                     l = new Integer[3];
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

                  var17 = "H~÷>Æ¹\u001eü\u008e¨»*\u001d%N7\u0010v#ÊØ\u009fÄ\u0094Âövë\u009cç[Õq";
                  var19 = "H~÷>Æ¹\u001eü\u008e¨»*\u001d%N7\u0010v#ÊØ\u009fÄ\u0094Âövë\u009cç[Õq".length();
                  var16 = 16;
                  var23 = -1;
            }

            ++var23;
            var24 = var17.substring(var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   private static NullPointerException a(NullPointerException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4202;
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
            throw new RuntimeException("b_", var10);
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
         throw new RuntimeException("b_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 25780;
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
            throw new RuntimeException("b_", var14);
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
         throw new RuntimeException("b_" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Well well well Look who is here";
   }
}
