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
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1922;
import net.minecraft.class_1927;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2374;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class z implements bm {
   private final class_243 a;
   private class_1927 b;
   private class_3959 c;
   private static final long d = d2.a(6340641851386157032L, 2334034563522636569L, MethodHandles.lookup().lookupClass()).a(163731230309821L);
   private static final String[] e;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;
   private static String WalmartSolutions;

   public z(int var1, char var2, short var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ d;
      long var10001 = var4 ^ 86170587798123L;
      int var6 = (int)((var4 ^ 86170587798123L) >>> 32);
      int var7 = (int)(var10001 << 32 >>> 48);
      int var8 = (int)(var10001 << 48 >>> 48);
      long var9 = var4 ^ 37429213060357L;
      super();
      this.a = new class_243((double)0.0F, (double)0.0F, (double)0.0F);
      7749887414377082474L.I<invokedynamic>(7749887414377082474L, var4).a(new Object[]{var9}).a(var6, (char)var7, this, var8);
   }

   @aW
   public final void a(@NotNull as var1) {
      long var2 = d ^ 64152852717453L;
      long var4 = var2 ^ 21479199043003L;
      long var6 = var2 ^ 126787140042205L;
      long var8 = var2 ^ 73591832778156L;
      Intrinsics.checkNotNullParameter(var1, true.a<invokedynamic>(27297, 3763531303696007503L ^ var2));
      class_310 var10003 = this.a(new Object[]{var8});
      this.ä<invokedynamic>(this, new class_1927((class_1937)var10003.Ä<invokedynamic>(var10003, 1612362194823256101L, var2), (class_1297)null, (double)0.0F, (double)0.0F, (double)0.0F, 6.0F, false, 1596228777471670958L.I<invokedynamic>(1596228777471670958L, var2)), 1611494147453030584L, var2);
      class_3959.class_3960 var10005 = 1691683683059721207L.I<invokedynamic>(1691683683059721207L, var2);
      class_3959.class_242 var10006 = 1612355977909647691L.I<invokedynamic>(1612355977909647691L, var2);
      class_310 var10007 = this.a(new Object[]{var8});
      this.ä<invokedynamic>(this, new class_3959((class_243)null, (class_243)null, var10005, var10006, (class_1297)var10007.Ä<invokedynamic>(var10007, 1600770452973902733L, var2)), 1689937369883928357L, var2);
      1592889892936815612L.I<invokedynamic>(1592889892936815612L, var2).a(new Object[]{var4}).a(new Object[]{var6});
   }

   public final double a(@NotNull class_1657 param1, long param2, @NotNull class_243 param4, boolean param5, @Nullable class_2338 param6, boolean param7) {
      // $FF: Couldn't be decompiled
   }

   public final double a(char var1, char var2, int var3, @NotNull class_1657 var4, @NotNull class_243 var5) {
      long var6 = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ d;
      long var8 = var6 ^ 129739403042701L;
      Intrinsics.checkNotNullParameter(var4, true.a<invokedynamic>(7108, 8527589467062435421L ^ var6));
      Intrinsics.checkNotNullParameter(var5, true.a<invokedynamic>(15487, 1368073241972791786L ^ var6));
      return this.a(var4, var8, var5, false, (class_2338)null, false);
   }

   public final double a(@NotNull class_1309 param1, @NotNull class_243 param2, long param3) {
      // $FF: Couldn't be decompiled
   }

   public final double b(@NotNull class_1309 var1, long var2, @NotNull class_243 var4) {
      var2 = d ^ var2;
      long var5 = var2 ^ 59142447037471L;
      long var7 = var2 ^ 117435543257685L;
      Intrinsics.checkNotNullParameter(var1, true.a<invokedynamic>(7108, 8527610733896329175L ^ var2));
      Intrinsics.checkNotNullParameter(var4, true.a<invokedynamic>(29685, 4901505066610462695L ^ var2));
      class_638 var10000 = this.a(new Object[]{var7}).Ä<invokedynamic>(this.a(new Object[]{var7}), 115240910659227612L, var2);
      Intrinsics.checkNotNull(var10000);
      class_2680 var9 = var10000.method_8320(class_2338.method_49638((class_2374)var4));
      var10000 = this.a(new Object[]{var7}).Ä<invokedynamic>(this.a(new Object[]{var7}), 115240910659227612L, var2);
      Intrinsics.checkNotNull(var10000);
      var10000.method_8650(class_2338.method_49638((class_2374)var4), false);
      double var10 = this.a(var1, var4, var5);
      var10000 = this.a(new Object[]{var7}).Ä<invokedynamic>(this.a(new Object[]{var7}), 115240910659227612L, var2);
      Intrinsics.checkNotNull(var10000);
      var10000.method_8501(class_2338.method_49638((class_2374)var4), var9);
      return var10;
   }

   public final double a(byte var1, @NotNull class_1309 var2, @NotNull class_243 var3, @NotNull class_243 var4, long var5) {
      long var7 = ((long)var1 << 56 | var5 << 8 >>> 8) ^ d;
      long var9 = var7 ^ 42437051243294L;
      long var11 = var7 ^ 133711425283412L;
      Intrinsics.checkNotNullParameter(var2, true.a<invokedynamic>(7108, 8527631429342085334L ^ var7));
      Intrinsics.checkNotNullParameter(var3, true.a<invokedynamic>(24590, 8221334005517630234L ^ var7));
      Intrinsics.checkNotNullParameter(var4, true.a<invokedynamic>(6729, 8070213185346781514L ^ var7));
      class_638 var10000 = this.a(new Object[]{var11}).Ä<invokedynamic>(this.a(new Object[]{var11}), -6442265479012079395L, var7);
      Intrinsics.checkNotNull(var10000);
      class_2680 var13 = var10000.method_8320(class_2338.method_49638((class_2374)var4));
      var10000 = this.a(new Object[]{var11}).Ä<invokedynamic>(this.a(new Object[]{var11}), -6442265479012079395L, var7);
      Intrinsics.checkNotNull(var10000);
      var10000.method_8501(class_2338.method_49638((class_2374)var4), -6393868817657220228L.I<invokedynamic>(-6393868817657220228L, var7).method_9564());
      var10000 = this.a(new Object[]{var11}).Ä<invokedynamic>(this.a(new Object[]{var11}), -6442265479012079395L, var7);
      Intrinsics.checkNotNull(var10000);
      class_2680 var14 = var10000.method_8320(class_2338.method_49638((class_2374)var3));
      var10000 = this.a(new Object[]{var11}).Ä<invokedynamic>(this.a(new Object[]{var11}), -6442265479012079395L, var7);
      Intrinsics.checkNotNull(var10000);
      var10000.method_8650(class_2338.method_49638((class_2374)var3), false);
      double var15 = this.a(var2, var3, var9);
      var10000 = this.a(new Object[]{var11}).Ä<invokedynamic>(this.a(new Object[]{var11}), -6442265479012079395L, var7);
      Intrinsics.checkNotNull(var10000);
      var10000.method_8501(class_2338.method_49638((class_2374)var3), var14);
      var10000 = this.a(new Object[]{var11}).Ä<invokedynamic>(this.a(new Object[]{var11}), -6442265479012079395L, var7);
      Intrinsics.checkNotNull(var10000);
      var10000.method_8501(class_2338.method_49638((class_2374)var4), var13);
      return var15;
   }

   private final double a(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final double b(Object[] var1) {
      // $FF: Couldn't be decompiled
   }

   private final double c(Object[] var1) {
      // $FF: Couldn't be decompiled
   }

   private final double d(Object[] var1) {
      // $FF: Couldn't be decompiled
   }

   private final double e(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final class_3965 a(Object[] var1) {
      class_3959 var5 = (class_3959)var1[0];
      class_2338 var6 = (class_2338)var1[1];
      long var2 = (Long)var1[2];
      boolean var4 = (Boolean)var1[3];
      var2 = d ^ var2;
      Object var7 = class_1922.method_17744(var5.method_17750(), var5.method_17747(), var5, z::a, z::a);
      Intrinsics.checkNotNullExpressionValue(var7, true.a<invokedynamic>(20148, 8540906682235759487L ^ var2));
      return (class_3965)var7;
   }

   public class_310 a(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 132448722233841L;
      return bn.a(this, var4);
   }

   private static final class_3965 a(class_2338 var0, z var1, boolean var2, class_3959 var3, class_2338 var4) {
      // $FF: Couldn't be decompiled
   }

   private static final class_3965 a(class_3959 var0) {
      long var1 = d ^ 60114983418766L;
      Intrinsics.checkNotNullParameter(var0, true.a<invokedynamic>(13315, 5954836713435298808L ^ var1));
      class_243 var3 = var0.method_17750().method_1020(var0.method_17747());
      return class_3965.method_17778(var0.method_17747(), class_2350.method_10142(var3.Ä<invokedynamic>(var3, 3614530103605523726L, var1), var3.Ä<invokedynamic>(var3, 3615662568889930234L, var1), var3.Ä<invokedynamic>(var3, 3744998502153248773L, var1)), class_2338.method_49638((class_2374)var0.method_17747()));
   }

   static {
      long var11 = d ^ 59042551991394L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var14 = 1; var14 < 8; ++var14) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[20];
      int var18 = 0;
      String var17 = "_ä\u0091N\u0014¨¿#\u0084¤\u0092?Ù\u0013÷\u0095\u0010ð+v?ßÞ¯¡g\u0011Äæ\u008f\u0094\u0010\u000b@ý\u0086N\u000f5\u0000º©S\u0006N\u001a\u009b{¢$}\u0013\u008c\u001c#èÏÛ²há\r;Ú×\u008cÛ»v®É\u0094Åæy¸Û]S\b¥\u0095\u008f¿Eõ&B,ò\u0080Åj¹Ê0åo\u0018\u008c0¹\u0095ë¯\u009aÆÌ_\u009dF\u0099¬N)8hëT0@\u0086\u0003(ç'\u0094B¯DÙbç\u008d¡\u0006J%\u001b\u0099\u009f0|áÜ'G_Þ\u009f\u008e-\u0004\u0001íµ\u001c«x½Åz\u009cS\u00109%\u008d®UM´;\u0089û\u0019\u0099¦%(_X¨¢~Á(Ð´½ëc!r\u0094¢Ï\u0090\u008dö(\u0087\u008b\u0080ÊT¢<\u0095¯?u\u00134µ_\u009d\u0002Û\u0088M<|%,\u0094NA\u008b\u008b\\Åÿ\u0015ô¥\u0000«j\u000e\u008a\u0082\b\u001b\u0003\u0093ÿÙ&&\r}*F;+3ÿqá\u0010É9ª\u0002Ü\u0001\u0010©\u0093\u0010Tnd\u0092\u0091éD\u001fî\u0011\u0003K®c\u0092Ì\u0088[F Û®vÃo\u0002\u001aL!l\u0092]\u0097\u0081\tð¯\u0099\u008dS\u0002N8a£ßÑ¢1'äÚ^å]zSÇ\u00ad <&¦ åQpªDPéè¶\u0085#\t\u0013\u0012\u0097^\u0002lË¢¼ÃûÛótÔÞ¿\u0019\u0010\u009c\u007fì¢v0%æ\u009b\u0015ó/\u0087c\u008b¡R¤óðe\u000f¾\u0087>\u0001/Bò\u008fô\u008d\u0095=\u00adV¨\u008bãÁv\u0098\u0015â|ô\u000bOý\u0092&¯\u008b,Aê\u0096h\u0010ÖD?r\u0004Ãh\u001dÃþÎ!É?\u008f» ÍK\"\u001d;Ü\u0010\u0080\u0091\u0015'j®Õöh\rki|=>K\u0001ÞìÒ^}ð=À\u0010z¦V\u001b\u0001 Öá\u0089\u0018\u0002K9Ó'\u001d \u0086tÎ\u0001(\u0003©5ÈK³©-\u0096!QSòÙTÊBþ\u0080ÁF¨&\u0002:\u000bÏ!m}ÚFT6ÌÙ\u001eP)ãîîðZr4ØçL¯\f^¦\u001fëZÝêGì´ch\u0091ÜYOÏÕÀ\rD\u000b\u001e\u007fÌDF?ïPmmí\u001cKM\u009b¼wüx]Ö\u0006¤1º\u000fÍ.#&ËUbR$¥1\u009a(\u0080êµ\u009a\u0091GªÝ2ÓkI~pqÒã®Ï,G\u0002W¸I´ð ¥Ì(î½ÎË}·ä¢\u00ad=[\u0089\u00103\u0085É\u0007ÖJD\\·/\u0010Qo¦Ûo\u0080£Io\u001cc\u0099\u0099)`¦ì>'Ø¼\u0091VMù´ò. \b¤X\fù;\u001bÙ\u008f\u008e<\u0007Ð\u0096È\u008d\u0095^G,Ã\u001dì.Æ¶P\f´B´2ÞùgB9\u00899`ëõúÞvå\u000b\fÔÍH¨E\u007f\tsH\u0093\u0006\u009d\u0099ïBý\u001c7%e¨½]}ÐÈóèrÂÀ\\âã¡¿h\u009c\u001cý¶)ôSçy±|\u008f\\ëÔöp{sø\u0018<Ã¸\u0089¥È~\u008c¼í\u0013u.¿Ù\u0081á6¨Õ\u001b\u0088ìÍ \u001de÷ô\u0015\u001eÅÁ\u0013ªvoûdã½%Á~E1È\u008a\u0013\u0007õÛ\u0011\u0019\u001d'\u0086(ÇÏ#\u0019\u0080 }ÍàÀÍ£áMTû\nÌ_æbkÇ%ûÇ\u0019è·Ñ\u0092îóÖà±TfÌ\n";
      int var19 = "_ä\u0091N\u0014¨¿#\u0084¤\u0092?Ù\u0013÷\u0095\u0010ð+v?ßÞ¯¡g\u0011Äæ\u008f\u0094\u0010\u000b@ý\u0086N\u000f5\u0000º©S\u0006N\u001a\u009b{¢$}\u0013\u008c\u001c#èÏÛ²há\r;Ú×\u008cÛ»v®É\u0094Åæy¸Û]S\b¥\u0095\u008f¿Eõ&B,ò\u0080Åj¹Ê0åo\u0018\u008c0¹\u0095ë¯\u009aÆÌ_\u009dF\u0099¬N)8hëT0@\u0086\u0003(ç'\u0094B¯DÙbç\u008d¡\u0006J%\u001b\u0099\u009f0|áÜ'G_Þ\u009f\u008e-\u0004\u0001íµ\u001c«x½Åz\u009cS\u00109%\u008d®UM´;\u0089û\u0019\u0099¦%(_X¨¢~Á(Ð´½ëc!r\u0094¢Ï\u0090\u008dö(\u0087\u008b\u0080ÊT¢<\u0095¯?u\u00134µ_\u009d\u0002Û\u0088M<|%,\u0094NA\u008b\u008b\\Åÿ\u0015ô¥\u0000«j\u000e\u008a\u0082\b\u001b\u0003\u0093ÿÙ&&\r}*F;+3ÿqá\u0010É9ª\u0002Ü\u0001\u0010©\u0093\u0010Tnd\u0092\u0091éD\u001fî\u0011\u0003K®c\u0092Ì\u0088[F Û®vÃo\u0002\u001aL!l\u0092]\u0097\u0081\tð¯\u0099\u008dS\u0002N8a£ßÑ¢1'äÚ^å]zSÇ\u00ad <&¦ åQpªDPéè¶\u0085#\t\u0013\u0012\u0097^\u0002lË¢¼ÃûÛótÔÞ¿\u0019\u0010\u009c\u007fì¢v0%æ\u009b\u0015ó/\u0087c\u008b¡R¤óðe\u000f¾\u0087>\u0001/Bò\u008fô\u008d\u0095=\u00adV¨\u008bãÁv\u0098\u0015â|ô\u000bOý\u0092&¯\u008b,Aê\u0096h\u0010ÖD?r\u0004Ãh\u001dÃþÎ!É?\u008f» ÍK\"\u001d;Ü\u0010\u0080\u0091\u0015'j®Õöh\rki|=>K\u0001ÞìÒ^}ð=À\u0010z¦V\u001b\u0001 Öá\u0089\u0018\u0002K9Ó'\u001d \u0086tÎ\u0001(\u0003©5ÈK³©-\u0096!QSòÙTÊBþ\u0080ÁF¨&\u0002:\u000bÏ!m}ÚFT6ÌÙ\u001eP)ãîîðZr4ØçL¯\f^¦\u001fëZÝêGì´ch\u0091ÜYOÏÕÀ\rD\u000b\u001e\u007fÌDF?ïPmmí\u001cKM\u009b¼wüx]Ö\u0006¤1º\u000fÍ.#&ËUbR$¥1\u009a(\u0080êµ\u009a\u0091GªÝ2ÓkI~pqÒã®Ï,G\u0002W¸I´ð ¥Ì(î½ÎË}·ä¢\u00ad=[\u0089\u00103\u0085É\u0007ÖJD\\·/\u0010Qo¦Ûo\u0080£Io\u001cc\u0099\u0099)`¦ì>'Ø¼\u0091VMù´ò. \b¤X\fù;\u001bÙ\u008f\u008e<\u0007Ð\u0096È\u008d\u0095^G,Ã\u001dì.Æ¶P\f´B´2ÞùgB9\u00899`ëõúÞvå\u000b\fÔÍH¨E\u007f\tsH\u0093\u0006\u009d\u0099ïBý\u001c7%e¨½]}ÐÈóèrÂÀ\\âã¡¿h\u009c\u001cý¶)ôSçy±|\u008f\\ëÔöp{sø\u0018<Ã¸\u0089¥È~\u008c¼í\u0013u.¿Ù\u0081á6¨Õ\u001b\u0088ìÍ \u001de÷ô\u0015\u001eÅÁ\u0013ªvoûdã½%Á~E1È\u008a\u0013\u0007õÛ\u0011\u0019\u001d'\u0086(ÇÏ#\u0019\u0080 }ÍàÀÍ£áMTû\nÌ_æbkÇ%ûÇ\u0019è·Ñ\u0092îóÖà±TfÌ\n".length();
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
                     e = var20;
                     f = new String[20];
                     j = new HashMap(13);
                     Cipher var0;
                     Cipher var27 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var38 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var27.init(2, var38.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[7];
                     int var3 = 0;
                     String var4 = "Ç¸ð[>úÕh\bÝ\u0087Ï\u0015Ï±,EB\u001dd)Dzý5ßÜ\u0099W¹\u001a\"Ù8óÐë+\u0082T";
                     int var5 = "Ç¸ð[>úÕh\bÝ\u0087Ï\u0015Ï±,EB\u001dd)Dzý5ßÜ\u0099W¹\u001a\"Ù8óÐë+\u0082T".length();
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
                                    h = var6;
                                    i = new Integer[7];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "FB²½|n\u0080\u0085qh\r\u0017\u009bÂo\t";
                                 var5 = "FB²½|n\u0080\u0085qh\r\u0017\u009bÂo\t".length();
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

                  var17 = "V7\u0092íµ\u0006ê\u009dO»ù\n\u009e°Xñ Ú\u0083;úÒeÁ³I\u0092åÛílÀ\tp¥\u0098v¨uþ\u0096È³á\u0080\u008a\u0017õ\u009d";
                  var19 = "V7\u0092íµ\u0006ê\u009dO»ù\n\u009e°Xñ Ú\u0083;úÒeÁ³I\u0092åÛílÀ\tp¥\u0098v¨uþ\u0096È³á\u0080\u008a\u0017õ\u009d".length();
                  var16 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31981;
      if (f[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = g.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("z", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = e[var5].getBytes("ISO-8859-1");
         f[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return f[var5];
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
         throw new RuntimeException("z" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 169;
      if (i[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = h[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = j.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("z", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         i[var3] = var15;
      }

      return i[var3];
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
         throw new RuntimeException("z" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "WelmerSalatin wos hur";
   }
}
