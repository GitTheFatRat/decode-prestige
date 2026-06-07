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
import net.minecraft.class_2960;

public final class K extends E {
   private final String e;
   private final String a;
   private final String b;
   private final boolean c;
   private final class_2960 d;
   private final class_2960 f;
   private final class_2960 g;
   private static final long h = d2.a(-2893362769786451255L, 2544897758333022915L, MethodHandles.lookup().lookupClass()).a(64235001590186L);
   private static final String[] i;
   private static final String[] j;
   private static final Map k = new HashMap(13);
   private static int _Fun Fact This crack was provided by LvStrng and 3000IQPlay _;

   public K(String var1, String var2, String var3, long var4, boolean var6) {
      var4 = h ^ var4;
      long var10001 = var4 ^ 86191276779275L;
      int var7 = (int)((var4 ^ 86191276779275L) >>> 32);
      int var8 = (int)(var10001 << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, true.l<invokedynamic>(14339, 8067835259862746815L ^ var4));
      Intrinsics.checkNotNullParameter(var2, true.l<invokedynamic>(13882, 2156811711423711365L ^ var4));
      Intrinsics.checkNotNullParameter(var3, true.l<invokedynamic>(24683, 2428186751466594008L ^ var4));
      super(0.0F, 0.0F, var7, 180.0F, 100.0F, (short)var8, "", (short)var9);
      this.e = var1;
      this.a = var2;
      this.b = var3;
      this.c = var6;
      this.d = new class_2960(true.l<invokedynamic>(22029, 5790686779228088495L ^ var4), true.l<invokedynamic>(17998, 159165842372950264L ^ var4));
      this.f = new class_2960(true.l<invokedynamic>(26243, 8424553279953557562L ^ var4), true.l<invokedynamic>(6942, 2604052894891156911L ^ var4));
      this.g = new class_2960(true.l<invokedynamic>(26243, 8424553279953557562L ^ var4), true.l<invokedynamic>(13185, 1414047698639457582L ^ var4));
   }

   public final String b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = h ^ var2;
      return this.Ä<invokedynamic>(this, 7787768574545043106L, var2);
   }

   public final String c(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = h ^ var2;
      return this.Ä<invokedynamic>(this, -5466010572618030649L, var2);
   }

   public final String d(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = h ^ var2;
      return this.Ä<invokedynamic>(this, 1624033700205682914L, var2);
   }

   public final boolean a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = h ^ var2;
      return this.Ä<invokedynamic>(this, 7805125526902907471L, var2);
   }

   public void e(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void f(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean b(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean c(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean d(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = h ^ 85606541779829L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[25];
      int var7 = 0;
      String var6 = "!ñØ#\u0080×±§\u0083É\u008d\"$\u0081egyÉÝJm íK\"\u0019ý\u008dÚ°lÔ(Ms\u0081Í«Ææéåè]¬\n·É]\u009a\u0095g'áS÷¨\u0001üÏ¯¦ª{=Ì\u00161\u0085O`Ü\u001e _`9\u007fåR0ñâ«S\u0006\u000bñ·¯Ô¢ºG\u001bH\u000f\u008bÊJ[ÆüYú\u0099\u0010\u0082\u008c\u0016fÝS\u0097¸ù¿9,äë¶é\u0010ee\u00149Aqªx\u0013?ò·®nuv@òuõ\u0019ïî\u009aQª;v,ÞüdÚ\f,\u0085\u0000/w¥d\u0085\u001e&WRDý\u0097\u0007\u0019\u001fv\u0001\u008d©)êìµr\u000f\u0096\u0001\u000b[Ps$pÓ\u0019§rÝÍûyçïF(¤\u0018\u0010ó\u0085GaØ\u0093g[Òµ\u0097\u0081¾áLtáÝÇ³ü\u0084È\u0006¼¹\u001cp\u009bØ\u0093ö}F\u0016\u0017\u008c(&À\u0093{îì^\u0001`l\u0087CRãN%·!\u0001åpK>2ÈÎ\u0085X´ç\u0082Ïýå\u0082¤º\u007f®\u0097(Óà+õY\u0015L#à&QBp[$=\u0093é8¯ø{7ð\u00025a\u0086|¦\u0013\u009d\tnvÌ\u009aÅeu\u0010Ê*¢®þ&e¯Ñ\\\u0017V\u0093G×´\u0010\u0094ùuw¥\f\u009fù\u0084ïy¨xÞ4ª\u0010\b\u0082XÊ\u0002\u0081 \u0085n\u001cz\u00adáHÆÁ¨vQ\u001b\u0080Á¶\u0096\u009dÚO³C}±~2\u0001è\u0091£\u0004MnNÁd\u0010\u0019È\u008bÇ¥{?wV\u008c?·]\"1X\u0096ÿ!#úª\u0086¢ÅÛMg8§2ãÀù`ý\u0082_<SvÄ½U\u0012\u0080å\u001f²Çú\u0082\u009f^ÓJ¿\u001bpÇªqôA\u000f\u0003\u0019&ÍBÆo\u0083r=;3\u001d\u00901\u0013é>\u008f\u0089ÒØl_\u0015\u000f,úwñ*ÚÆ8i\u0090t>»\u0006^zÀMÄ5éAÓËÚ\u0084ä\u009a\u0013®Pe²\u0089iöG\u001a£QÆw\u008a\u009dY/¼Uüå Â/Þ\u0089[I¯áÈØr}÷\u001cØåä\u001d\u0092FD\u0099wáF§\u008c\u0096à,\u001eþ\u0018ûjPI\u0006\u0097.óÇF\u001aF.å\u0005ó ^\u0097&\u0093\u009c¼\u009cXBM\u009c\u008cñ\u008d\u001d\u0007\u009a]\u001df±tUr\u009b\u0084÷¬\u0002^[ª$\f\u008dk\u0015Ä¨|\u0096Z©\u0097(¸¡P?6z*o+ó\u000b¾\u0088ÆùÞ?\u0080C\u0000~³¼Ë\u009a\u0001\u00139\rÔJ¥OzyQÓI²3Mì\u008c*$ZîU\u008c\u001f±8´\u0083{\u0018\u0000ûéFÀ{E\nb\u00061¦5°Éïë´`j}\u009eÚÏ%ôV\u0094\u0017L;\u0012kòxñÃ\u0087Yæb\u0096uÍ7UÙf\u008bQ$\u001a(rï\u0017>\u0006!/Ò\u0081\u0000¯2XC\u0099¦\u0080\u009e\u0085\u000fÇ]'ùB´\u001eà\\þTFÓÐÄY\u001bÔN^ \u0004\u000e\u0002ep\u0081¢ÌÒ\u0091\u0084º#¤Põv/EÖ¤\u0093|\u0014ô\u0002\u0007` sO>@õzsâ^£à\u0087h;±äìÔªh´³^rkwý?Q©\u009d*\u0005Þ\u0099+]35´\u0096\u0006²2Òad\u000b6Ý°©\u0001Ô\tpµð\"5Íª°\b\u001cë£|(\u0083Ä4\u007f~ÉYâ:XWØ7À¡ÖS\u0091áfa\u0012\nËtÂ\u0006\u0016¹êáÉ^¯\u0012«N\u007f\b\u0005 ¹\u009f®T£^üÞ\u00899älo[Z\u0013\u009f\u0082ï£Gë\u001aÙÚ\u0003\u008f\u001aJ[,j0ð\\\u0089EÃÈ\u009eðsM\u000b\u0085ç?½y½R=Â×R\u0002\u008e\\v@\u0017gýAk°PÚ±Ím¢_F;=5ä\u0014¬v";
      int var8 = "!ñØ#\u0080×±§\u0083É\u008d\"$\u0081egyÉÝJm íK\"\u0019ý\u008dÚ°lÔ(Ms\u0081Í«Ææéåè]¬\n·É]\u009a\u0095g'áS÷¨\u0001üÏ¯¦ª{=Ì\u00161\u0085O`Ü\u001e _`9\u007fåR0ñâ«S\u0006\u000bñ·¯Ô¢ºG\u001bH\u000f\u008bÊJ[ÆüYú\u0099\u0010\u0082\u008c\u0016fÝS\u0097¸ù¿9,äë¶é\u0010ee\u00149Aqªx\u0013?ò·®nuv@òuõ\u0019ïî\u009aQª;v,ÞüdÚ\f,\u0085\u0000/w¥d\u0085\u001e&WRDý\u0097\u0007\u0019\u001fv\u0001\u008d©)êìµr\u000f\u0096\u0001\u000b[Ps$pÓ\u0019§rÝÍûyçïF(¤\u0018\u0010ó\u0085GaØ\u0093g[Òµ\u0097\u0081¾áLtáÝÇ³ü\u0084È\u0006¼¹\u001cp\u009bØ\u0093ö}F\u0016\u0017\u008c(&À\u0093{îì^\u0001`l\u0087CRãN%·!\u0001åpK>2ÈÎ\u0085X´ç\u0082Ïýå\u0082¤º\u007f®\u0097(Óà+õY\u0015L#à&QBp[$=\u0093é8¯ø{7ð\u00025a\u0086|¦\u0013\u009d\tnvÌ\u009aÅeu\u0010Ê*¢®þ&e¯Ñ\\\u0017V\u0093G×´\u0010\u0094ùuw¥\f\u009fù\u0084ïy¨xÞ4ª\u0010\b\u0082XÊ\u0002\u0081 \u0085n\u001cz\u00adáHÆÁ¨vQ\u001b\u0080Á¶\u0096\u009dÚO³C}±~2\u0001è\u0091£\u0004MnNÁd\u0010\u0019È\u008bÇ¥{?wV\u008c?·]\"1X\u0096ÿ!#úª\u0086¢ÅÛMg8§2ãÀù`ý\u0082_<SvÄ½U\u0012\u0080å\u001f²Çú\u0082\u009f^ÓJ¿\u001bpÇªqôA\u000f\u0003\u0019&ÍBÆo\u0083r=;3\u001d\u00901\u0013é>\u008f\u0089ÒØl_\u0015\u000f,úwñ*ÚÆ8i\u0090t>»\u0006^zÀMÄ5éAÓËÚ\u0084ä\u009a\u0013®Pe²\u0089iöG\u001a£QÆw\u008a\u009dY/¼Uüå Â/Þ\u0089[I¯áÈØr}÷\u001cØåä\u001d\u0092FD\u0099wáF§\u008c\u0096à,\u001eþ\u0018ûjPI\u0006\u0097.óÇF\u001aF.å\u0005ó ^\u0097&\u0093\u009c¼\u009cXBM\u009c\u008cñ\u008d\u001d\u0007\u009a]\u001df±tUr\u009b\u0084÷¬\u0002^[ª$\f\u008dk\u0015Ä¨|\u0096Z©\u0097(¸¡P?6z*o+ó\u000b¾\u0088ÆùÞ?\u0080C\u0000~³¼Ë\u009a\u0001\u00139\rÔJ¥OzyQÓI²3Mì\u008c*$ZîU\u008c\u001f±8´\u0083{\u0018\u0000ûéFÀ{E\nb\u00061¦5°Éïë´`j}\u009eÚÏ%ôV\u0094\u0017L;\u0012kòxñÃ\u0087Yæb\u0096uÍ7UÙf\u008bQ$\u001a(rï\u0017>\u0006!/Ò\u0081\u0000¯2XC\u0099¦\u0080\u009e\u0085\u000fÇ]'ùB´\u001eà\\þTFÓÐÄY\u001bÔN^ \u0004\u000e\u0002ep\u0081¢ÌÒ\u0091\u0084º#¤Põv/EÖ¤\u0093|\u0014ô\u0002\u0007` sO>@õzsâ^£à\u0087h;±äìÔªh´³^rkwý?Q©\u009d*\u0005Þ\u0099+]35´\u0096\u0006²2Òad\u000b6Ý°©\u0001Ô\tpµð\"5Íª°\b\u001cë£|(\u0083Ä4\u007f~ÉYâ:XWØ7À¡ÖS\u0091áfa\u0012\nËtÂ\u0006\u0016¹êáÉ^¯\u0012«N\u007f\b\u0005 ¹\u009f®T£^üÞ\u00899älo[Z\u0013\u009f\u0082ï£Gë\u001aÙÚ\u0003\u008f\u001aJ[,j0ð\\\u0089EÃÈ\u009eðsM\u000b\u0085ç?½y½R=Â×R\u0002\u008e\\v@\u0017gýAk°PÚ±Ím¢_F;=5ä\u0014¬v".length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while(true) {
         ++var12;
         String var13 = var6.substring(var12, var12 + var5);
         byte var10001 = -1;

         while(true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     i = var9;
                     j = new String[25];
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "¿q\u001d\u0005ÛNPÜQ\u0004ó{~ìÃnk0¹Aß¦äÒ0\u0082* ¶\u0083¸\u008ae\u0098Hó\u009bu\u008ayî¬ÔrÁðo©}ØÉð½Ô\u0002eþhò\u008fû/\u0091n\u0014¡>\u0098ÚÊáòA";
                  var8 = "¿q\u001d\u0005ÛNPÜQ\u0004ó{~ìÃnk0¹Aß¦äÒ0\u0082* ¶\u0083¸\u008ae\u0098Hó\u009bu\u008ayî¬ÔrÁðo©}ØÉð½Ô\u0002eþhò\u008fû/\u0091n\u0014¡>\u0098ÚÊáòA".length();
                  var5 = 24;
                  var12 = -1;
            }

            ++var12;
            var13 = var6.substring(var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16383;
      if (j[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = k.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("K", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = i[var5].getBytes("ISO-8859-1");
         j[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return j[var5];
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
         throw new RuntimeException("K" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "WelmerSalatin wos hur";
   }
}
