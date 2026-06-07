import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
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
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1844;
import net.minecraft.class_2248;
import net.minecraft.class_310;
import net.minecraft.class_746;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class bi implements bm {
   public static final bi a;
   private static final long b = d2.a(2952601326551660874L, -3320621335893834142L, MethodHandles.lookup().lookupClass()).a(276934986116115L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;
   private static int _Well well well Look who is here _;

   private bi() {
   }

   public final boolean a(int param1, short param2, int param3, int param4, int param5, @NotNull class_1713 param6) {
      // $FF: Couldn't be decompiled
   }

   public final boolean b(int param1, int param2, @NotNull class_1713 param3, long param4) {
      // $FF: Couldn't be decompiled
   }

   public final boolean a(int param1, @NotNull class_1792 param2, long param3) {
      // $FF: Couldn't be decompiled
   }

   public final boolean a(long var1, @NotNull class_2248 var3) {
      var1 = b ^ var1;
      long var10001 = var1 ^ 71662337720501L;
      int var4 = (int)((var1 ^ 71662337720501L) >>> 32);
      long var5 = var10001 << 32 >>> 32;
      Intrinsics.checkNotNullParameter(var3, true.c<invokedynamic>(28421, 7894322328026346002L ^ var1));
      class_1792 var7 = var3.method_8389();
      Intrinsics.checkNotNullExpressionValue(var7, true.c<invokedynamic>(30315, 6245096159400291191L ^ var1));
      return this.a(var4, var7, var5);
   }

   public final void a(Object[] var1) {
      int var4 = (Integer)var1[0];
      long var2 = (Long)var1[1];
      var2 = b ^ var2;
      long var5 = var2 ^ 131120129639249L;
      class_746 var10000 = this.a(new Object[]{var5}).Ä<invokedynamic>(this.a(new Object[]{var5}), 56894848992431472L, var2);
      Intrinsics.checkNotNull(var10000);
      var10000.method_31548().ä<invokedynamic>(var10000.method_31548(), var4, 42680923045939267L, var2);
   }

   public final void a(long param1, int param3, @NotNull Runnable param4, boolean param5) {
      // $FF: Couldn't be decompiled
   }

   public final boolean a(@NotNull class_1792 param1, @NotNull Runnable param2, long param3, boolean param5) {
      // $FF: Couldn't be decompiled
   }

   public final boolean a(@NotNull class_2248 var1, long var2, @NotNull Runnable var4, boolean var5) {
      var2 = b ^ var2;
      long var6 = var2 ^ 104876137646611L;
      Intrinsics.checkNotNullParameter(var1, true.c<invokedynamic>(9690, 5147736353003570225L ^ var2));
      Intrinsics.checkNotNullParameter(var4, true.c<invokedynamic>(7916, 8581254565711363845L ^ var2));
      class_1792 var8 = var1.method_8389();
      Intrinsics.checkNotNullExpressionValue(var8, true.c<invokedynamic>(25051, 1086986430537744438L ^ var2));
      return this.a(var8, var4, var6, var5);
   }

   public final Integer a(@NotNull class_1792 var1, int var2, int var3, byte var4) {
      long var5 = ((long)var2 << 32 | (long)var3 << 40 >>> 32 | (long)var4 << 56 >>> 56) ^ b;
      long var7 = var5 ^ 130072925296523L;
      String[] var10000 = -3164008444555082073L.ã<invokedynamic>(-3164008444555082073L, var5);
      Intrinsics.checkNotNullParameter(var1, true.c<invokedynamic>(5298, 1460666163360679759L ^ var5));
      String[] var9 = var10000;
      int var10 = 0;

      label26:
      while(var10 < true.t<invokedynamic>(10599, 678731982543343301L ^ var5)) {
         int var13 = var10;

         label24:
         while(true) {
            int var11 = var13;
            ++var10;
            class_746 var14 = this.a(new Object[]{var7}).Ä<invokedynamic>(this.a(new Object[]{var7}), -3165994681741895254L, var5);
            Intrinsics.checkNotNull(var14);
            class_1799 var12 = var14.method_31548().method_5438(var11);
            var13 = Intrinsics.areEqual(var12.method_7909(), var1);

            do {
               if (var13 == 0) {
                  continue label26;
               }

               var13 = var11;
               if (var3 <= 0) {
                  continue label24;
               }
            } while(var9 != null);

            return var11;
         }
      }

      return null;
   }

   public final Integer a(byte var1, @NotNull class_2248 var2, int var3, int var4) {
      long var5 = ((long)var1 << 56 | (long)var3 << 32 >>> 8 | (long)var4 << 40 >>> 40) ^ b;
      long var7 = var5 ^ 23779287576080L;
      String[] var10000 = 3282082861557595964L.ã<invokedynamic>(3282082861557595964L, var5);
      Intrinsics.checkNotNullParameter(var2, true.c<invokedynamic>(370, 5017785733734181660L ^ var5));
      String[] var9 = var10000;
      int var10 = 0;

      label26:
      while(var10 < true.t<invokedynamic>(21388, 549935258798706103L ^ var5)) {
         int var13 = var10;

         label24:
         while(true) {
            int var11 = var13;
            ++var10;
            class_746 var14 = this.a(new Object[]{var7}).Ä<invokedynamic>(this.a(new Object[]{var7}), 3281790901994872881L, var5);
            Intrinsics.checkNotNull(var14);
            class_1799 var12 = var14.method_31548().method_5438(var11);
            var13 = Intrinsics.areEqual(var12.method_7909(), var2.method_8389());

            do {
               if (var13 == 0) {
                  continue label26;
               }

               var13 = var11;
               if (var1 < 0) {
                  continue label24;
               }
            } while(var9 != null);

            return var11;
         }
      }

      return null;
   }

   public final List a(long var1, @NotNull class_1792 var3, boolean var4) {
      var1 = b ^ var1;
      long var5 = var1 ^ 23413472432108L;
      String[] var10000 = 896299970246844096L.ã<invokedynamic>(896299970246844096L, var1);
      Intrinsics.checkNotNullParameter(var3, true.c<invokedynamic>(15344, 3955994729072308348L ^ var1));
      String[] var7 = var10000;
      ArrayList var8 = new ArrayList();

      label56: {
         label55: {
            try {
               var14 = var4;
               if (var7 != null) {
                  break label56;
               }

               if (var4 != 0) {
                  break label55;
               }
            } catch (NullPointerException var12) {
               throw var12.ã<invokedynamic>(var12, 997655836670575452L, var1);
            }

            var14 = 10599.t<invokedynamic>(10599, 678693497871898274L ^ var1);
            break label56;
         }

         var14 = 0;
      }

      int var9 = var14;

      do {
         while(var9 < true.t<invokedynamic>(16196, 5951070089567371392L ^ var1)) {
            int var10 = var9;

            label41: {
               try {
                  ++var9;
                  if (var1 <= 0L) {
                     break label41;
                  }

                  class_746 var15 = this.a(new Object[]{var5}).Ä<invokedynamic>(this.a(new Object[]{var5}), 898260987319894477L, var1);
                  Intrinsics.checkNotNull(var15);
                  boolean var16 = Intrinsics.areEqual(var15.method_31548().method_5438(var10).method_7909(), var3);
                  if (var7 != null) {
                     break label41;
                  }

                  if (!var16) {
                     continue;
                  }
               } catch (NullPointerException var11) {
                  throw var11.ã<invokedynamic>(var11, 997655836670575452L, var1);
               }

               var8.add(var10);
            }

            if (var7 != null) {
               break;
            }
         }
      } while(var1 <= 0L);

      return CollectionsKt.reversed((Iterable)var8);
   }

   public final List b(@NotNull class_1792 var1, boolean var2, long var3) {
      var3 = b ^ var3;
      long var5 = var3 ^ 47264234624904L;
      String[] var10000 = 6058594551942006436L.ã<invokedynamic>(6058594551942006436L, var3);
      Intrinsics.checkNotNullParameter(var1, true.c<invokedynamic>(15344, 3956055519238776856L ^ var3));
      String[] var7 = var10000;
      ArrayList var8 = new ArrayList();

      label56: {
         label55: {
            try {
               var14 = var2;
               if (var7 != null) {
                  break label56;
               }

               if (var2 != 0) {
                  break label55;
               }
            } catch (NullPointerException var12) {
               throw var12.ã<invokedynamic>(var12, 6177915066118511416L, var3);
            }

            var14 = 10599.t<invokedynamic>(10599, 678648899742387910L ^ var3);
            break label56;
         }

         var14 = 0;
      }

      int var9 = var14;

      do {
         while(var9 < true.t<invokedynamic>(8274, 9132716694785312752L ^ var3)) {
            int var10 = var9;

            label41: {
               try {
                  ++var9;
                  if (var3 <= 0L) {
                     break label41;
                  }

                  class_746 var15 = this.a(new Object[]{var5}).Ä<invokedynamic>(this.a(new Object[]{var5}), 6058322452307777961L, var3);
                  Intrinsics.checkNotNull(var15);
                  boolean var16 = Intrinsics.areEqual(var15.method_31548().method_5438(var10).method_7909(), var1);
                  if (var7 != null) {
                     break label41;
                  }

                  if (!var16) {
                     continue;
                  }
               } catch (NullPointerException var11) {
                  throw var11.ã<invokedynamic>(var11, 6177915066118511416L, var3);
               }

               var8.add(var10);
            }

            if (var7 != null) {
               break;
            }
         }
      } while(var3 <= 0L);

      return CollectionsKt.reversed((Iterable)var8);
   }

   public final boolean b(long var1, @NotNull class_1792 var3) {
      var1 = b ^ var1;
      long var4 = var1 ^ 123678355950844L;
      Intrinsics.checkNotNullParameter(var3, true.c<invokedynamic>(15344, 3956096748448920428L ^ var1));
      class_746 var10000 = this.a(new Object[]{var4}).Ä<invokedynamic>(this.a(new Object[]{var4}), 1109898355947291357L, var1);
      Intrinsics.checkNotNull(var10000);
      return Intrinsics.areEqual(var10000.method_6047().method_7909(), var3);
   }

   public final class_1792 a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 89918313869969L;
      class_746 var10000 = this.a(new Object[]{var4}).Ä<invokedynamic>(this.a(new Object[]{var4}), 3533644653969964208L, var2);
      Intrinsics.checkNotNull(var10000);
      class_1792 var6 = var10000.method_6047().method_7909();
      Intrinsics.checkNotNullExpressionValue(var6, true.c<invokedynamic>(2099, 2056414474799103697L ^ var2));
      return var6;
   }

   public final boolean c(int var1, int var2, @NotNull class_1792 var3, short var4) {
      long var5 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ b;
      long var7 = var5 ^ 86351115156005L;
      Intrinsics.checkNotNullParameter(var3, true.c<invokedynamic>(15344, 3956095602551571893L ^ var5));
      class_746 var10000 = this.a(new Object[]{var7}).Ä<invokedynamic>(this.a(new Object[]{var7}), 8772475897530102788L, var5);
      Intrinsics.checkNotNull(var10000);
      return Intrinsics.areEqual(var10000.method_6079().method_7909(), var3);
   }

   public final int a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = b ^ var2;
      long var4 = var2 ^ 119695750613602L;
      class_746 var10000 = this.a(new Object[]{var4}).Ä<invokedynamic>(this.a(new Object[]{var4}), 5330355458556036163L, var2);
      Intrinsics.checkNotNull(var10000);
      class_1661 var7 = var10000.method_31548();
      return var7.Ä<invokedynamic>(var7, 5306570284086886768L, var2);
   }

   public final Integer a(int param1, int param2, long param3, @Nullable class_1291 param5) {
      // $FF: Couldn't be decompiled
   }

   public final boolean a(@NotNull class_1799 var1, @NotNull class_1291 var2, long var3) {
      var3 = b ^ var3;
      Intrinsics.checkNotNullParameter(var1, true.c<invokedynamic>(20053, 1254107458886236414L ^ var3));
      Intrinsics.checkNotNullParameter(var2, true.c<invokedynamic>(8889, 6257519936062100501L ^ var3));

      for(class_1293 var6 : class_1844.method_8067(var1)) {
         try {
            if (var6.method_5579() == var2) {
               return true;
            }
         } catch (NullPointerException var7) {
            throw var7.ã<invokedynamic>(var7, 3522942682403208800L, var3);
         }
      }

      return false;
   }

   public class_310 a(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 132448722233841L;
      return bn.a(this, var4);
   }

   static {
      long var11 = b ^ 91389483556711L;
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
      String var17 = "ÑáNz<¼Ã\n¡0g\u001c\u0006\u0083]p \u0085à·,\u0091\u0016`\u0006=øôBVÞ>\u0000\u0015ð\u0081ïÉø»é'n,Ùlâ\u0081Æ\u0010\u001bd\u008bùÇÀ8\u009bé\u000eSù3°½Ê0\u008a//2ã Ç¬\u007fo(õ\fnç¼BÈ±L\u001eÓi¸ÛoC:L«Çd¿7\u0088÷}/Y¹ð£}xêo\u0089] H\u0019F8\u001d¬\u000e\u0013ÏÀÁæ²&\u0016¶£¸nó%.c\u0002G§EÔÒË|[ \fê\u009aK\u0093þ¿4=\"è\u008dúÊ«¼úÇ}\u009e_\u0003\u0090C\u0082\u009f\u0094\u001dl@åß\u0010dÛö¯\u0081Î`¾íj¿Åº{©\u001f\u0010\u001c¦%\u009e?\u001eØB|§5ìÝ¢MÇ@QhURðÜÐ¾\u0014¹?ÇÎÒ\u0010É\u001fx\u0090ô¢ûô/5³Åuyü}¡\u0081H\\\u0099|\u009dìèîÁoI;íè¹ífûùíõÂì1Z\u001fôÏFÀ* V¼Zì\u000bÞ\u0096Us.\u0092(\u0098Pã¼mM{¡\u000fØ?\r$&p|\u0095.uÌ Ò/\u001c½\u0002´8M\u000bÞ\u009eô2-ß\u0002r(}÷øM\u001ds\u0010÷¸ú\u0091ÔZÔ×d\u009eëø¸\u0097tJÏ¦fÐ\u0082ðü®¦¤Â9?õ\u0016\u001b\u0098Ö¶\u0007\u0086\u0007Ö3çÃ×;\f\u0004'ç\u0010eWµ\u0006ýt³Â2\u001dÅ°LÌ$d7)\u009e\u0016\u009dq\u0011Ì³\u0091r\u001bWÓjÿ#ëí\u0088\u008e\u000bv«I\u0005\u0093¨#ðËÅ\u000e\u0014\u0000(ñUU7Y5¸)dæa8n±\u0002'\u0013ä\u0093ëé7rô1\u008aûîeû>wÖp\u0010Tãs~\u0092\u0091&eÐÿ\u0010!P\u008dv@\u0010ßÜ\u0087ÎÎ@µkÿ¶(ÔÆ\u009d K\u0018Ø>\u0092já¿\u0007=\u0016smò(Ñ\u000eßj·Úÿ»\u001fô\u0097\u0010ªZ\u0082ð#°^&\u0087\u0003\fWF^Æv";
      int var19 = "ÑáNz<¼Ã\n¡0g\u001c\u0006\u0083]p \u0085à·,\u0091\u0016`\u0006=øôBVÞ>\u0000\u0015ð\u0081ïÉø»é'n,Ùlâ\u0081Æ\u0010\u001bd\u008bùÇÀ8\u009bé\u000eSù3°½Ê0\u008a//2ã Ç¬\u007fo(õ\fnç¼BÈ±L\u001eÓi¸ÛoC:L«Çd¿7\u0088÷}/Y¹ð£}xêo\u0089] H\u0019F8\u001d¬\u000e\u0013ÏÀÁæ²&\u0016¶£¸nó%.c\u0002G§EÔÒË|[ \fê\u009aK\u0093þ¿4=\"è\u008dúÊ«¼úÇ}\u009e_\u0003\u0090C\u0082\u009f\u0094\u001dl@åß\u0010dÛö¯\u0081Î`¾íj¿Åº{©\u001f\u0010\u001c¦%\u009e?\u001eØB|§5ìÝ¢MÇ@QhURðÜÐ¾\u0014¹?ÇÎÒ\u0010É\u001fx\u0090ô¢ûô/5³Åuyü}¡\u0081H\\\u0099|\u009dìèîÁoI;íè¹ífûùíõÂì1Z\u001fôÏFÀ* V¼Zì\u000bÞ\u0096Us.\u0092(\u0098Pã¼mM{¡\u000fØ?\r$&p|\u0095.uÌ Ò/\u001c½\u0002´8M\u000bÞ\u009eô2-ß\u0002r(}÷øM\u001ds\u0010÷¸ú\u0091ÔZÔ×d\u009eëø¸\u0097tJÏ¦fÐ\u0082ðü®¦¤Â9?õ\u0016\u001b\u0098Ö¶\u0007\u0086\u0007Ö3çÃ×;\f\u0004'ç\u0010eWµ\u0006ýt³Â2\u001dÅ°LÌ$d7)\u009e\u0016\u009dq\u0011Ì³\u0091r\u001bWÓjÿ#ëí\u0088\u008e\u000bv«I\u0005\u0093¨#ðËÅ\u000e\u0014\u0000(ñUU7Y5¸)dæa8n±\u0002'\u0013ä\u0093ëé7rô1\u008aûîeû>wÖp\u0010Tãs~\u0092\u0091&eÐÿ\u0010!P\u008dv@\u0010ßÜ\u0087ÎÎ@µkÿ¶(ÔÆ\u009d K\u0018Ø>\u0092já¿\u0007=\u0016smò(Ñ\u000eßj·Úÿ»\u001fô\u0097\u0010ªZ\u0082ð#°^&\u0087\u0003\fWF^Æv".length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while(true) {
         ++var24;
         String var25 = var17.substring(var24, var24 + var16);
         int var10001 = -1;

         while(true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     c = var20;
                     d = new String[17];
                     h = new HashMap(13);
                     Cipher var0;
                     Cipher var27 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var38 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var27.init(2, var38.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[4];
                     int var3 = 0;
                     String var4 = "^õ\u0091\u001då\u0085§ïW\u008eô\u0018áo¾ì";
                     int var5 = "^õ\u0091\u001då\u0085§ïW\u008eô\u0018áo¾ì".length();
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
                                    f = var6;
                                    g = new Integer[4];
                                    a = new bi();
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "±Cs\u009f(\f~òÅ\u000bÓg¬\u009a\u0080(";
                                 var5 = "±Cs\u009f(\f~òÅ\u000bÓg¬\u009a\u0080(".length();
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

                  var17 = "Ñû]s¢\u001f\u0093@4ãY@\f0:m\u008b¹{ø\u009a¬þ\u000f\u0010cX3\u007f7!\u000b´Nò¸³\\Däõ";
                  var19 = "Ñû]s¢\u001f\u0093@4ãY@\f0:m\u008b¹{ø\u009a¬þ\u000f\u0010cX3\u007f7!\u000b´Nò¸³\\Däõ".length();
                  var16 = 24;
                  var24 = -1;
            }

            ++var24;
            var25 = var17.substring(var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1754;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("bi", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("bi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 12928;
      if (g[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = f[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = h.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("bi", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         g[var3] = var15;
      }

      return g[var3];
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
         throw new RuntimeException("bi" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Well well well Look who is here";
   }
}
