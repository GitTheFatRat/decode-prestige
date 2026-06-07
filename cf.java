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
import net.minecraft.class_1657;
import net.minecraft.class_2338;
import org.jetbrains.annotations.NotNull;

public final class cF extends bW {
   private final bQ a;
   private final bS b;
   private final bO c;
   private final bM e;
   private final cZ d;
   private static final long g = d2.a(4597226899903009383L, 474935541348998919L, MethodHandles.lookup().lookupClass()).a(56940155522901L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static String WalmartSolutions;

   public cF(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 46172961826783L;
      long var5 = var1 ^ 104439841238314L;
      long var7 = var1 ^ 138403172778596L;
      long var9 = var1 ^ 59389053035405L;
      long var11 = var1 ^ 46144148279821L;
      long var10001 = var1 ^ 131308528280823L;
      int var13 = (int)((var1 ^ 131308528280823L) >>> 48);
      int var14 = (int)(var10001 << 16 >>> 32);
      int var15 = (int)(var10001 << 48 >>> 48);
      long var16 = var1 ^ 10700833182893L;
      var10001 = var1 ^ 55982852467239L;
      int var18 = (int)((var1 ^ 55982852467239L) >>> 32);
      int var19 = (int)(var10001 << 32 >>> 32);
      var10001 = var1 ^ 50744720304493L;
      int var20 = (int)((var1 ^ 50744720304493L) >>> 56);
      long var21 = var10001 << 8 >>> 8;
      super(true.a<invokedynamic>(5652, 2362897378370445165L ^ var1), 8933470965218593228L.I<invokedynamic>(8933470965218593228L, var1), var9, true.a<invokedynamic>(4591, 1170846214886217877L ^ var1));
      this.a = this.a(true.a<invokedynamic>(3490, 5254006560322405569L ^ var1), 30.0F, 50.0F, var16, 0.0F, 300.0F).a(true.a<invokedynamic>(20463, 7389591142293964424L ^ var1), var5);
      String var10002 = 15549.a<invokedynamic>(15549, 5050781433229047243L ^ var1);
      String[] var23 = new String[]{true.a<invokedynamic>(13791, 4580775383062871183L ^ var1), true.a<invokedynamic>(9520, 8219978845324438609L ^ var1), true.a<invokedynamic>(18558, 3709630127302050093L ^ var1), true.a<invokedynamic>(13788, 2982016071234780302L ^ var1), true.a<invokedynamic>(4523, 1890025152198432976L ^ var1)};
      String[] var10003 = var23;
      Boolean[] var25 = new Boolean[]{true, true, true, true, true};
      this.b = this.a(var10002, var10003, var18, var19, var25).a(var7, true.a<invokedynamic>(14598, 1491498759721971814L ^ var1));
      this.c = this.a((byte)var20, var21, true.a<invokedynamic>(22426, 1067591620048854776L ^ var1), 1.0F, 0.5F, 1.5F);
      this.e = this.a(true.a<invokedynamic>(25395, 3485344518239562332L ^ var1), true, var3).a(true.a<invokedynamic>(16192, 8032216838894515749L ^ var1), (short)var13, var14, (short)var15);
      this.d = new cZ(var11);
   }

   @aW
   public final void a(@NotNull aB param1) {
      // $FF: Couldn't be decompiled
   }

   @aW
   public final void a(@NotNull aF param1) {
      // $FF: Couldn't be decompiled
   }

   private static final boolean a(class_1657 param0, class_2338 param1) {
      // $FF: Couldn't be decompiled
   }

   private static final boolean a(cF param0, class_1657 param1, class_2338 param2) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = g ^ 28259265349760L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[35];
      int var7 = 0;
      String var6 = "Æ1§c§<\u0090ï$Ðüõü)ÄÉ\u0002.1\u0082v´R\u0080mn\u0086§IÔ\u00adù(ï\u00ad\u0015tQFZÜ\u001a3Æîq\u0011\u0093¦Å6VÎÄi-\u008f` >\u009c¸Ï)q\n\u0089Ù\u001eÒ¥Ô`\u0018\u0004vÔ@¼\r\u000b\u001f\u0007ú%$$2\u001e\u0004;×¥\u008bî\u00817=\u0010UÖ@J«Õ\u0002}\u0080x\u0087\u0096A\u0095q\u009d \tÛ\u001bÛp?\u0098\u009fÐ÷Ûé\u0088¯¥£\u0011zE\u0089Æ\\~\rÿ\u0093ûbè¢\u009eA\u0010\u008a¥ßp/ \u0004\u0080h\u0095\u0087B£cÔ3 \u001aËâo±ù\u000f+?ÛbAÕ'ß\u009eã}QðÁuÁ?Ô¼*Õ½\u0019\u0099ô0\u008bÐ£OLl/J±6i¯%&;l\u0087Á°` \u0097Ze\u0010\u009a\u0089\u0004[\u0097Ã¦¯B®H\u009fÑ1Ù\u0097\u00992\u0084ð\u008b\u0004kX÷=Ó¡W´\u000fÿTè[{¡-\u0011§é\u008d?\"£§\u0003×'ð²¾]kï·z\u0000\u0090¿9\u008bã\nnç)\"\u0006D³Ù\u00ad\u0086»bÉ]ï\u0089ûS\u000fó\u0097d\u0086\u008c\u001e56\u0012ÏoìT#\u009aÖñóº\u0004´ûùf\u000ecô¯3\u0010iÏ>ÖYÑ=O¨>\u0096qV\u009b\u0019?(?\u00071\u0099\u001a\u0098q\u0001\u0085DX5ü Ç\u000bã\u0013êÌÌ\u009f\u001døÚ÷/èI^\u0004h<ýë9Sº\u0096!(ôÆqÊ\u0011c\f\u0017\u0002\u001f\u008d,Ó\u008adBÜ\u0096Ú÷ëPä\u0005¥¨\u0092^Ì4L\u0091Ö\u0098T[9\u008c\u009cè \u009e\u0080\u0081\u0015^\u001b9o;©\u0005\u009c\u001b²],\u0081\u0084ËùËA×³°\u0085K\u008aîÔö\b \u008b©Ðô6M\u0015¬Ì\u0085ÂüÄø\u000bê\u00advïÃÃ\u0082Ã\u0098Ý%@\u0080Xkô\u0094\u0010$¯Í\u0085ê\u0082õì[!ÉÐ\u0013Ö\u001f~(\u0019¾®ð¡\u0002ÿ\u001cÙXÞY,Â«\u0001ß¿\n §¢ÞD\u0002WéâÇÊ8Ûî_à_J\u0000\u0081ö \u001c\"c4ª\u0085-\u0019&Ç\u0017\u0007=(à\u0096/\u0016×¤Öp¨äñ\u0084÷&ö%ø:\u0010yÊõìosã@5vªÎ}aÞ\u000e@x<Hg¬³(;(R×\u0082È²ºGw¯dLß÷/:¶Hñç¡ö\u008f\u000f¨÷\u0091´Þ{H\t\u0084?¥\u0080\u0018W×$]LRÖ\u0092\u00ad\u00831\u0001²h©:ãú\u000b\u0018½ü\u000e¬\u0003³\u0001¦Qt\u0094|GT\r\u000b5ÝØ8¡.\u0011è\u0010\u0087®Bã\u0019\u0003öpÊêC\u001c{ú\u0087\u00180\u0086û`ÓÑ'²\u009a\u008a|\u009cùôZ²\u0080\u0014\u0017m_ø\u0095G_cWÓÞè\u001f\u0097\u0099HâïÝº´\fD)_ýíµ#\u008bÀ \u0011\bùÝ\u001d\u008a[ÆZ\u0003N²\u0014éÏ\u0090\u009cí´ô!ãÊÔ¦Õ\u0098Â°\u0010ý\u008ePÝ\u001e&Ä[mbÂF\u0081ã\u008bM\u00ad·\u008a\u008e´ØÆNà\u000e\u008ck\u008a\u001c0OI\u0017\u0011ï$`£VÖÔªz û\u008bÉJu \u008eåXüNf\u0080\\ù»NjÆY\u0082p¸IK\u0011#ßß\u0092<\u000bÁ\u009fúÇ´à\u0010mî\u0001\u0019\u0006¿'u2\u0019ÍI¨çé¦(R\u008bÉïn¬Ó\u0090æIv¤åÅ\u0084\u001côÌa>ð\u0095q\u001cS\u0001\u001a´\u008e\u0097Êþ\u0004ç\u008aÝr¸0z\u0010\u0001\u0004÷\u0084\u0089qÎ\\ßH\u0093\u008bÞ²\u009c\\\u0010ll/\u000fG\u0018´$Ý2\u0004Å¸I{\u0019\u0010Iw\u0094F£2õP\u008e\t¡Æ÷¦jÈ(\u009f/ÏL6|\u009a\u009aå\u0018¸¼ä\u007ffW\u0083\u009e\u008aMïg|\u001c\u0001%Ö|\u008dÑ\u001a\u0000\u0084DQCìd$C\u0010\u0097«£n\u008dC\u0019¬\u009béÊ@¿Ç\u009c¡\u0010 \u001c lÁéYô²\u001dP\u0096\u001bâä\u0090\u0018pÑk\u0084]¾ß$çXïñVö-¥0fÊ\u0006\u00ad\u00ad:\u009c";
      int var8 = "Æ1§c§<\u0090ï$Ðüõü)ÄÉ\u0002.1\u0082v´R\u0080mn\u0086§IÔ\u00adù(ï\u00ad\u0015tQFZÜ\u001a3Æîq\u0011\u0093¦Å6VÎÄi-\u008f` >\u009c¸Ï)q\n\u0089Ù\u001eÒ¥Ô`\u0018\u0004vÔ@¼\r\u000b\u001f\u0007ú%$$2\u001e\u0004;×¥\u008bî\u00817=\u0010UÖ@J«Õ\u0002}\u0080x\u0087\u0096A\u0095q\u009d \tÛ\u001bÛp?\u0098\u009fÐ÷Ûé\u0088¯¥£\u0011zE\u0089Æ\\~\rÿ\u0093ûbè¢\u009eA\u0010\u008a¥ßp/ \u0004\u0080h\u0095\u0087B£cÔ3 \u001aËâo±ù\u000f+?ÛbAÕ'ß\u009eã}QðÁuÁ?Ô¼*Õ½\u0019\u0099ô0\u008bÐ£OLl/J±6i¯%&;l\u0087Á°` \u0097Ze\u0010\u009a\u0089\u0004[\u0097Ã¦¯B®H\u009fÑ1Ù\u0097\u00992\u0084ð\u008b\u0004kX÷=Ó¡W´\u000fÿTè[{¡-\u0011§é\u008d?\"£§\u0003×'ð²¾]kï·z\u0000\u0090¿9\u008bã\nnç)\"\u0006D³Ù\u00ad\u0086»bÉ]ï\u0089ûS\u000fó\u0097d\u0086\u008c\u001e56\u0012ÏoìT#\u009aÖñóº\u0004´ûùf\u000ecô¯3\u0010iÏ>ÖYÑ=O¨>\u0096qV\u009b\u0019?(?\u00071\u0099\u001a\u0098q\u0001\u0085DX5ü Ç\u000bã\u0013êÌÌ\u009f\u001døÚ÷/èI^\u0004h<ýë9Sº\u0096!(ôÆqÊ\u0011c\f\u0017\u0002\u001f\u008d,Ó\u008adBÜ\u0096Ú÷ëPä\u0005¥¨\u0092^Ì4L\u0091Ö\u0098T[9\u008c\u009cè \u009e\u0080\u0081\u0015^\u001b9o;©\u0005\u009c\u001b²],\u0081\u0084ËùËA×³°\u0085K\u008aîÔö\b \u008b©Ðô6M\u0015¬Ì\u0085ÂüÄø\u000bê\u00advïÃÃ\u0082Ã\u0098Ý%@\u0080Xkô\u0094\u0010$¯Í\u0085ê\u0082õì[!ÉÐ\u0013Ö\u001f~(\u0019¾®ð¡\u0002ÿ\u001cÙXÞY,Â«\u0001ß¿\n §¢ÞD\u0002WéâÇÊ8Ûî_à_J\u0000\u0081ö \u001c\"c4ª\u0085-\u0019&Ç\u0017\u0007=(à\u0096/\u0016×¤Öp¨äñ\u0084÷&ö%ø:\u0010yÊõìosã@5vªÎ}aÞ\u000e@x<Hg¬³(;(R×\u0082È²ºGw¯dLß÷/:¶Hñç¡ö\u008f\u000f¨÷\u0091´Þ{H\t\u0084?¥\u0080\u0018W×$]LRÖ\u0092\u00ad\u00831\u0001²h©:ãú\u000b\u0018½ü\u000e¬\u0003³\u0001¦Qt\u0094|GT\r\u000b5ÝØ8¡.\u0011è\u0010\u0087®Bã\u0019\u0003öpÊêC\u001c{ú\u0087\u00180\u0086û`ÓÑ'²\u009a\u008a|\u009cùôZ²\u0080\u0014\u0017m_ø\u0095G_cWÓÞè\u001f\u0097\u0099HâïÝº´\fD)_ýíµ#\u008bÀ \u0011\bùÝ\u001d\u008a[ÆZ\u0003N²\u0014éÏ\u0090\u009cí´ô!ãÊÔ¦Õ\u0098Â°\u0010ý\u008ePÝ\u001e&Ä[mbÂF\u0081ã\u008bM\u00ad·\u008a\u008e´ØÆNà\u000e\u008ck\u008a\u001c0OI\u0017\u0011ï$`£VÖÔªz û\u008bÉJu \u008eåXüNf\u0080\\ù»NjÆY\u0082p¸IK\u0011#ßß\u0092<\u000bÁ\u009fúÇ´à\u0010mî\u0001\u0019\u0006¿'u2\u0019ÍI¨çé¦(R\u008bÉïn¬Ó\u0090æIv¤åÅ\u0084\u001côÌa>ð\u0095q\u001cS\u0001\u001a´\u008e\u0097Êþ\u0004ç\u008aÝr¸0z\u0010\u0001\u0004÷\u0084\u0089qÎ\\ßH\u0093\u008bÞ²\u009c\\\u0010ll/\u000fG\u0018´$Ý2\u0004Å¸I{\u0019\u0010Iw\u0094F£2õP\u008e\t¡Æ÷¦jÈ(\u009f/ÏL6|\u009a\u009aå\u0018¸¼ä\u007ffW\u0083\u009e\u008aMïg|\u001c\u0001%Ö|\u008dÑ\u001a\u0000\u0084DQCìd$C\u0010\u0097«£n\u008dC\u0019¬\u009béÊ@¿Ç\u009c¡\u0010 \u001c lÁéYô²\u001dP\u0096\u001bâä\u0090\u0018pÑk\u0084]¾ß$çXïñVö-¥0fÊ\u0006\u00ad\u00ad:\u009c".length();
      char var5 = ' ';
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
                     h = var9;
                     i = new String[35];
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

                  var6 = "oYùÇ[Ïª¹³\u0086F\u0013&Ý\u0096\u0017\u000f³\u008aN×D+[\b:«Í§\t\u0083V\u0010\u00112,ÄmíU»#u:ñ\u008biÃû";
                  var8 = "oYùÇ[Ïª¹³\u0086F\u0013&Ý\u0096\u0017\u000f³\u008aN×D+[\b:«Í§\t\u0083V\u0010\u00112,ÄmíU»#u:ñ\u008biÃû".length();
                  var5 = ' ';
                  var12 = -1;
            }

            ++var12;
            var13 = var6.substring(var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 12835;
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
            throw new RuntimeException("cF", var10);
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
         throw new RuntimeException("cF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "Well well well Look who is here";
   }
}
