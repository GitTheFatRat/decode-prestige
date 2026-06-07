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
import net.minecraft.class_2338;
import net.minecraft.class_3965;
import org.jetbrains.annotations.NotNull;

public final class cj extends bW {
   private final bM e;
   private final bM a;
   private final bQ b;
   private final bO c;
   private cZ d;
   private cZ f;
   private class_2338 g;
   private int h;
   private boolean i;
   private static final long j = d2.a(-8758047103575270225L, 6566139874445894826L, MethodHandles.lookup().lookupClass()).a(187238254470631L);
   private static final String[] k;
   private static final String[] l;
   private static final Map m = new HashMap(13);
   private static String TrilliumINC;

   public cj(long var1) {
      var1 = j ^ var1;
      long var3 = var1 ^ 82515237650229L;
      long var10001 = var1 ^ 5561037882416L;
      int var5 = (int)((var1 ^ 5561037882416L) >>> 32);
      int var6 = (int)(var10001 << 32 >>> 40);
      int var7 = (int)(var10001 << 56 >>> 56);
      long var8 = var1 ^ 66033548424640L;
      long var10 = var1 ^ 93398341630823L;
      long var12 = var1 ^ 82487732620007L;
      long var14 = var1 ^ 77932264071089L;
      var10001 = var1 ^ 23771834383389L;
      int var16 = (int)((var1 ^ 23771834383389L) >>> 48);
      int var17 = (int)(var10001 << 16 >>> 32);
      int var18 = (int)(var10001 << 48 >>> 48);
      var10001 = var1 ^ 121356944127208L;
      int var19 = (int)((var1 ^ 121356944127208L) >>> 48);
      int var20 = (int)(var10001 << 16 >>> 48);
      int var21 = (int)(var10001 << 32 >>> 32);
      long var22 = var1 ^ 117961592212551L;
      var10001 = var1 ^ 84475641229703L;
      int var24 = (int)((var1 ^ 84475641229703L) >>> 56);
      long var25 = var10001 << 8 >>> 8;
      super(true.t<invokedynamic>(3349, 8090949417004154830L ^ var1), 2526645218674970918L.I<invokedynamic>(2526645218674970918L, var1), var10, true.t<invokedynamic>(5711, 4121133857630921857L ^ var1));
      this.e = this.a(true.t<invokedynamic>(26455, 829662217858504088L ^ var1), false, var3).a(true.t<invokedynamic>(32136, 6138218892553146179L ^ var1), (short)var16, var17, (short)var18);
      this.a = this.a(true.t<invokedynamic>(29321, 5267473754086096985L ^ var1), false, var3).a(true.t<invokedynamic>(26074, 6036246922151155458L ^ var1), (short)var16, var17, (short)var18).a(cj::a, var14);
      this.b = this.a(true.t<invokedynamic>(17024, 2308438205417254989L ^ var1), 50.0F, 100.0F, var22, 0.0F, 500.0F).a(true.t<invokedynamic>(32377, 1600633317457710257L ^ var1), var8).a(cj::a, var5, var6, (byte)var7);
      this.c = this.a((byte)var24, var25, true.t<invokedynamic>(384, 5961035440697422678L ^ var1), 100.0F, 0.0F, 100.0F).a((short)var19, (short)var20, var21, true.t<invokedynamic>(28923, 4430436919454810660L ^ var1));
      this.ä<invokedynamic>(this, new cZ(var12), 2489877067114432602L, var1);
      this.ä<invokedynamic>(this, new cZ(var12), 2526502375027355991L, var1);
   }

   @aW
   public final void a(@NotNull ay param1) {
      // $FF: Couldn't be decompiled
   }

   @aW
   public final void a(@NotNull aB param1) {
      // $FF: Couldn't be decompiled
   }

   private static final boolean a(cj var0, Boolean var1) {
      long var2 = j ^ 8971597938520L;
      long var4 = var2 ^ 90936453062460L;
      Intrinsics.checkNotNullParameter(var0, true.t<invokedynamic>(3894, 8478618229420776642L ^ var2));
      Intrinsics.checkNotNullParameter(var1, true.t<invokedynamic>(17222, 7336361082764857513L ^ var2));
      return (Boolean)var0.Ä<invokedynamic>(var0, 4865952344646832707L, var2).a(new Object[]{var4});
   }

   private static final boolean a(cj var0, Float var1) {
      long var2 = j ^ 39607138649668L;
      long var4 = var2 ^ 139199210399264L;
      Intrinsics.checkNotNullParameter(var0, true.t<invokedynamic>(13114, 6029938094494390750L ^ var2));
      Intrinsics.checkNotNullParameter(var1, true.t<invokedynamic>(4856, 1738316918898374678L ^ var2));
      return (Boolean)var0.Ä<invokedynamic>(var0, 4223102998997445471L, var2).a(new Object[]{var4});
   }

   private static final void a(class_3965 var0) {
      long var1 = j ^ 138619659723969L;
      long var10001 = var1 ^ 2694364972792L;
      long var3 = (var1 ^ 2694364972792L) >>> 32;
      int var5 = (int)(var10001 << 32 >>> 32);
      Intrinsics.checkNotNullParameter(var0, true.t<invokedynamic>(24123, 9219200099261109853L ^ var1));
      -7456199413714980360L.I<invokedynamic>(-7456199413714980360L, var1).a(var0, var3, var5);
   }

   static {
      long var0 = j ^ 54607884411979L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[24];
      int var7 = 0;
      String var6 = "\u0000ÁHõá\u008d~IúÇf\u0016j]\u0092Px¶ãIàV\u0006Ýùh XÙô\u001eþÑ\u000e-\u0011\u0004·\u009c\u0012M\u000eþ\u0019ª\u007f\u0099³\u00025\u0005¼Êo=y(\t\u0084Ø·O{Ï{çRH©©¹\u0010¨ÞbÏ\u001e\u009fj\u0007áÅ\u0011Ý\tEÑ\u0082:\u0097\u008bð\u0002i\u0082D¢\u0006r\u0097\u001cþ\u0086\u0094C§m\u0087\u0003\u009d\u000e\u0099\u009cö\u0005S\u008e¦åIÒ;\t¤\u0012;¤¡Ø\u0094É+°¥ã\r\u00990\u009dV_\n\u0007Fù:Ö\u009a\fË&\núökS!ªÔ\u0013è¹öWr´Ý,G1×_¨3NÏêÃ\u009e\u0090GsL\f¥!\u0018`ú¹S´'DyBuì\u0084\u0002&\b\u0092Þ\u000fVB9\t÷5(lB\u0092\u0087Â£\u009f^\u0015Ãí\u0086Úd!Ó\u008b\u000fd\u008cÍ¹'´¾\u0000ÛS$\u0087èÁ¢ß\u0089m\u009dM^h8ÐUåê¿*Ò\u0099^È\u0090\u0099àSf^©ÊÖÑ\u0007Ö\u0080½[\u0007¯!¥¡\r\u0006~XtØ\u0098o\u000e\u000eDDXÔ\u00190º\tÀ\"È\u0004eãºÏ\u0018Þ\u0086>\n«\u0004ÊP¬êD\u009a\b\u000f|\u0011VÑ\u0000®\u001bÆäZ (0Iôï¿éÁ\u0014½,©çh\u0089PM,\u0091\u0094>öþÇµ\u0002u<²sOà(/Ú6vÖuL\u0019ä\u0005±±ÐÉ®B\u0019\u0095ù+¼ðD®¶*)uÀ\u001cÐo\u001dÊQ\u001dÙÜ²Q Þ@PX\u0017\u009cEz§g»\u0082\u0096²\t¢©ÍPâÈÅ4\u0015#À\u008b\u0099xep¹\u0010Y¸\f\u0093ÊIëõ\u001aM±Ø\u0002þ'ÿ\u0010ÎôúÚÆ2² G6óÑ4'ö\\\u0010uE(U\u0012ì¤Dæ-¿Ã3#·í \f\u0013\u0019XoåÒ\u0095½\u0087Áu2 ßæ¾Q\u000e\u008f®¬9\u0019^îÎÓRõñP\u0010º8°yÞ\u0000ÞVý§ p\u0092¯»Þ\u0088½y\u0004´\u009fÏq¼\u008f\u0015¨\u001a\u008dTPÌf\u0000_;[Þ0\u0002\u0092cÐ\u008a¦\u000e \u0019çÞRBæò_2CW\u0082à$¢\u009a=¹\u0093WJ?\u008b\u001d\u008bìc\r-\u0007ØÒ0å}É\u0012í\u009aéSú\u0096±¤¤\u0018Rm¨\u0087þqZës\u0005\u008es\u0081\u0018\u0006æÑ\u001f\r\u008d\tl©Å\u001e©W\u0019k\u001eµ\n°é%wAû7\u0090\u00adá\u0097Ü>lî¡@\"ÃPÚp\u0016ý8º\u0010pGôoqÃIýÿ\u0012\u001f£\u0080Çÿ|\u0010! \u0088%\u0098æyÍ\u0004\bÖ\u000e\u009cï\u0084k i\u0006\u0016`³\u009aºCZ¾äHË»~\n\u0015V\u000e\u0006\f¶¤p6{è\u0086Rú+\u009bp\u008eÁ®; üTÞ`\u0094\u009b\u0019\u0005Å5\u0082²XóA§\u0016§»kxf\u009di+\u001abÞ¨Q\u0089¾\u0000sí#`^\u0007Ö×\u008aÔT>ëI\u009f\u001e\u0004\u000br\u001d-Íl§\u0006À±u¤ZæÇa¤\u0083ÔÎ:Êª\u0099x\u0005\u0089\u0003%Ñõ\u0088BÈÀ¤Bð\u000e`¸\\µO\u00ad\u0010©$\rGô\u0088\b>%\u0091ï \u009c¦¿¾* 5Ï ¿\tÔüí\u0018Aa~\u0095Ã\u000b7\u0017\u0087¯\u0097\u0012ý<\u0085W.X¼¸Ã'\u0017´Ò[2T4Zff\u000e\u0002,\f¼éøÓ\u0087\n\bòÕBÎø»G%&\u0096Ö=ã×\u008cÍÂ.\u0002½üÐuA\"¢\u0013\u000ehK¿)\u008aÑSÎ¼'ÿ,\tl¤\u0082;P¢\u007fä7\u0080Wa\u0084\u0012i!û\u0012\u000e+¡t";
      int var8 = "\u0000ÁHõá\u008d~IúÇf\u0016j]\u0092Px¶ãIàV\u0006Ýùh XÙô\u001eþÑ\u000e-\u0011\u0004·\u009c\u0012M\u000eþ\u0019ª\u007f\u0099³\u00025\u0005¼Êo=y(\t\u0084Ø·O{Ï{çRH©©¹\u0010¨ÞbÏ\u001e\u009fj\u0007áÅ\u0011Ý\tEÑ\u0082:\u0097\u008bð\u0002i\u0082D¢\u0006r\u0097\u001cþ\u0086\u0094C§m\u0087\u0003\u009d\u000e\u0099\u009cö\u0005S\u008e¦åIÒ;\t¤\u0012;¤¡Ø\u0094É+°¥ã\r\u00990\u009dV_\n\u0007Fù:Ö\u009a\fË&\núökS!ªÔ\u0013è¹öWr´Ý,G1×_¨3NÏêÃ\u009e\u0090GsL\f¥!\u0018`ú¹S´'DyBuì\u0084\u0002&\b\u0092Þ\u000fVB9\t÷5(lB\u0092\u0087Â£\u009f^\u0015Ãí\u0086Úd!Ó\u008b\u000fd\u008cÍ¹'´¾\u0000ÛS$\u0087èÁ¢ß\u0089m\u009dM^h8ÐUåê¿*Ò\u0099^È\u0090\u0099àSf^©ÊÖÑ\u0007Ö\u0080½[\u0007¯!¥¡\r\u0006~XtØ\u0098o\u000e\u000eDDXÔ\u00190º\tÀ\"È\u0004eãºÏ\u0018Þ\u0086>\n«\u0004ÊP¬êD\u009a\b\u000f|\u0011VÑ\u0000®\u001bÆäZ (0Iôï¿éÁ\u0014½,©çh\u0089PM,\u0091\u0094>öþÇµ\u0002u<²sOà(/Ú6vÖuL\u0019ä\u0005±±ÐÉ®B\u0019\u0095ù+¼ðD®¶*)uÀ\u001cÐo\u001dÊQ\u001dÙÜ²Q Þ@PX\u0017\u009cEz§g»\u0082\u0096²\t¢©ÍPâÈÅ4\u0015#À\u008b\u0099xep¹\u0010Y¸\f\u0093ÊIëõ\u001aM±Ø\u0002þ'ÿ\u0010ÎôúÚÆ2² G6óÑ4'ö\\\u0010uE(U\u0012ì¤Dæ-¿Ã3#·í \f\u0013\u0019XoåÒ\u0095½\u0087Áu2 ßæ¾Q\u000e\u008f®¬9\u0019^îÎÓRõñP\u0010º8°yÞ\u0000ÞVý§ p\u0092¯»Þ\u0088½y\u0004´\u009fÏq¼\u008f\u0015¨\u001a\u008dTPÌf\u0000_;[Þ0\u0002\u0092cÐ\u008a¦\u000e \u0019çÞRBæò_2CW\u0082à$¢\u009a=¹\u0093WJ?\u008b\u001d\u008bìc\r-\u0007ØÒ0å}É\u0012í\u009aéSú\u0096±¤¤\u0018Rm¨\u0087þqZës\u0005\u008es\u0081\u0018\u0006æÑ\u001f\r\u008d\tl©Å\u001e©W\u0019k\u001eµ\n°é%wAû7\u0090\u00adá\u0097Ü>lî¡@\"ÃPÚp\u0016ý8º\u0010pGôoqÃIýÿ\u0012\u001f£\u0080Çÿ|\u0010! \u0088%\u0098æyÍ\u0004\bÖ\u000e\u009cï\u0084k i\u0006\u0016`³\u009aºCZ¾äHË»~\n\u0015V\u000e\u0006\f¶¤p6{è\u0086Rú+\u009bp\u008eÁ®; üTÞ`\u0094\u009b\u0019\u0005Å5\u0082²XóA§\u0016§»kxf\u009di+\u001abÞ¨Q\u0089¾\u0000sí#`^\u0007Ö×\u008aÔT>ëI\u009f\u001e\u0004\u000br\u001d-Íl§\u0006À±u¤ZæÇa¤\u0083ÔÎ:Êª\u0099x\u0005\u0089\u0003%Ñõ\u0088BÈÀ¤Bð\u000e`¸\\µO\u00ad\u0010©$\rGô\u0088\b>%\u0091ï \u009c¦¿¾* 5Ï ¿\tÔüí\u0018Aa~\u0095Ã\u000b7\u0017\u0087¯\u0097\u0012ý<\u0085W.X¼¸Ã'\u0017´Ò[2T4Zff\u000e\u0002,\f¼éøÓ\u0087\n\bòÕBÎø»G%&\u0096Ö=ã×\u008cÍÂ.\u0002½üÐuA\"¢\u0013\u000ehK¿)\u008aÑSÎ¼'ÿ,\tl¤\u0082;P¢\u007fä7\u0080Wa\u0084\u0012i!û\u0012\u000e+¡t".length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while(true) {
         ++var12;
         String var13 = var6.substring(var12, var12 + var5);
         byte var10001 = -1;

         while(true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = c(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     k = var9;
                     l = new String[24];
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

                  var6 = "Ú)\u008e@®\u0011n$¹T\u00ad\u0006Ñ÷>ÎudÉ\u000e^§C\u0018·.¡\u0097\u000fì\u008c\u0086)»æñeÉ+hqÅG\u0081¤N®~èo2 Ìr\u0006p\u001a\u0098ð;Ü±äÕ\u0010Ù\u009aÞñ0\b9\u0088ì`j<kjÑØ";
                  var8 = "Ú)\u008e@®\u0011n$¹T\u00ad\u0006Ñ÷>ÎudÉ\u000e^§C\u0018·.¡\u0097\u000fì\u008c\u0086)»æñeÉ+hqÅG\u0081¤N®~èo2 Ìr\u0006p\u001a\u0098ð;Ü±äÕ\u0010Ù\u009aÞñ0\b9\u0088ì`j<kjÑØ".length();
                  var5 = '@';
                  var12 = -1;
            }

            ++var12;
            var13 = var6.substring(var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4454;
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
            throw new RuntimeException("cj", var10);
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
         l[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return l[var5];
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
         throw new RuntimeException("cj" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
