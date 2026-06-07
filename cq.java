import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import org.jetbrains.annotations.NotNull;

public final class cQ extends bW {
   private final bO a;
   private final bQ b;
   private final bQ c;
   private final bM e;
   private final ArrayList d;
   private static final long g = d2.a(963295773856720136L, 8868366578564620021L, MethodHandles.lookup().lookupClass()).a(20674543130855L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static String TrilliumINC;

   public cQ(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 79972218797541L;
      long var5 = var1 ^ 70065058658064L;
      long var7 = var1 ^ 95958530881975L;
      long var10001 = var1 ^ 120845168506424L;
      int var9 = (int)((var1 ^ 120845168506424L) >>> 48);
      int var10 = (int)(var10001 << 16 >>> 48);
      int var11 = (int)(var10001 << 32 >>> 32);
      var10001 = var1 ^ 24366010253005L;
      int var12 = (int)((var1 ^ 24366010253005L) >>> 48);
      int var13 = (int)(var10001 << 16 >>> 32);
      int var14 = (int)(var10001 << 48 >>> 48);
      var10001 = var1 ^ 87288437191511L;
      int var15 = (int)((var1 ^ 87288437191511L) >>> 56);
      long var16 = var10001 << 8 >>> 8;
      long var18 = var1 ^ 115444326452887L;
      super(true.q<invokedynamic>(28924, 8128108179117295129L ^ var1), -2168053166333014315L.I<invokedynamic>(-2168053166333014315L, var1), var7, true.q<invokedynamic>(27410, 3658980655801228790L ^ var1));
      this.a = this.a((byte)var15, var16, true.q<invokedynamic>(26533, 2099058643875156303L ^ var1), 60.0F, 0.0F, 100.0F).a((short)var9, (short)var10, var11, true.q<invokedynamic>(13568, 3976944706382398439L ^ var1));
      this.b = this.a(true.q<invokedynamic>(32073, 6182171346255825835L ^ var1), 80.0F, 100.0F, var18, 0.0F, 100.0F).a(true.q<invokedynamic>(10371, 2492789938047262306L ^ var1), var5);
      this.c = this.a(true.q<invokedynamic>(14625, 5959760868479733706L ^ var1), 80.0F, 100.0F, var18, 0.0F, 100.0F).a(true.q<invokedynamic>(14185, 2153133305672860033L ^ var1), var5);
      this.e = this.a(true.q<invokedynamic>(25167, 823972773036151977L ^ var1), true, var3).a(true.q<invokedynamic>(11267, 7207234048228006634L ^ var1), (short)var12, var13, (short)var14);
      this.d = new ArrayList();
   }

   @aW
   public final void a(@NotNull aQ param1) {
      // $FF: Couldn't be decompiled
   }

   @aW
   public final void a(@NotNull aU param1) {
      // $FF: Couldn't be decompiled
   }

   @aW
   public final void a(@NotNull aA param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = g ^ 93908751156271L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[12];
      int var7 = 0;
      String var6 = "\u0085éL\t\u0087\u008d¥:c£DR\u0081ô)=@Ð\u0007*V\u0084ÁÎç¡aaÑuJpÚ+o0í\"äK£xx/\u0086ïù×\u0083b\u0094a·I\u008aË\u0083;\u001a\u001eÕéJp4\u0099xÐÕ°\u00074\u0005U\u0093\tå®_À\u0006 Y6\u0086ïBþâ*lSN\u009f>\u0006q¼o\u009cÀõN&\u0099\u009dËÓ\u0019í \u0082¤D\u0010U\u009dix®j\u000eF\u001dÙ\u00047{\u0087HÙ8±\u0093b(q\u0018É¯?\u0081Cû7#s\r\u0086ö«ÛMxÖP\u0000§Gù¬\u0011V\u0017t\u009eîú\u001d¿\u0082O|Îã\u0098\u001b<3\u0001±D\"/>¾ì( *Q¾k6a:öëÉò\u001c©ÇÉ\u0090±ã!ÎÆ\u0010»Wù\u00066Ì;%Z\u0007(\u0091F\u0000¶ÏXº¨\u0085\u0090¡ÛßÏ®Fç¿§\u001a:\u0016\"\b«ZºéÈÖ\u000fNÕ\u0099G\u0099\u0013XW¦H\u0014ý©{\u00820\fj\u0090[FÎOLq5DX\u0012~)\u00ad+\u0006\u0080Èª¹uwÁÄ\u0085Æôn§³²lHÎµû\u0095K3¢9Úo\u001e:ÿ¢Ì\u0092=£\u000e\u001ajH\u0007\u008c¢±fä±Û\\@¹b%¾\u0005Ò0ßé%P©\u009b¢\r\u0015P³\u001b¹\u0094nèXw«×\u0090ÿpt\u0085KQ\u0091\u0096\u00137\u0091mò-\u0007Íz¥Û0\u000er\u009cIüÀÎ°$\r\r\t¨¸0\u001bP{Pì¿\b3ý\u0016È\u007f®Æ\u009f\u0080ãÈ\u0098ÏõU×ÐSGÊCx[ä\u0015Íb¨¨»\u0080#ÕzÚ¸â\u001e\u0006½û\u008f\u0091\u000e@\\\u008cG\u0018^YÚWùy/Ëw1Û¸¦dÞð\u008b\u000b\"úP\\\u009668\n";
      int var8 = "\u0085éL\t\u0087\u008d¥:c£DR\u0081ô)=@Ð\u0007*V\u0084ÁÎç¡aaÑuJpÚ+o0í\"äK£xx/\u0086ïù×\u0083b\u0094a·I\u008aË\u0083;\u001a\u001eÕéJp4\u0099xÐÕ°\u00074\u0005U\u0093\tå®_À\u0006 Y6\u0086ïBþâ*lSN\u009f>\u0006q¼o\u009cÀõN&\u0099\u009dËÓ\u0019í \u0082¤D\u0010U\u009dix®j\u000eF\u001dÙ\u00047{\u0087HÙ8±\u0093b(q\u0018É¯?\u0081Cû7#s\r\u0086ö«ÛMxÖP\u0000§Gù¬\u0011V\u0017t\u009eîú\u001d¿\u0082O|Îã\u0098\u001b<3\u0001±D\"/>¾ì( *Q¾k6a:öëÉò\u001c©ÇÉ\u0090±ã!ÎÆ\u0010»Wù\u00066Ì;%Z\u0007(\u0091F\u0000¶ÏXº¨\u0085\u0090¡ÛßÏ®Fç¿§\u001a:\u0016\"\b«ZºéÈÖ\u000fNÕ\u0099G\u0099\u0013XW¦H\u0014ý©{\u00820\fj\u0090[FÎOLq5DX\u0012~)\u00ad+\u0006\u0080Èª¹uwÁÄ\u0085Æôn§³²lHÎµû\u0095K3¢9Úo\u001e:ÿ¢Ì\u0092=£\u000e\u001ajH\u0007\u008c¢±fä±Û\\@¹b%¾\u0005Ò0ßé%P©\u009b¢\r\u0015P³\u001b¹\u0094nèXw«×\u0090ÿpt\u0085KQ\u0091\u0096\u00137\u0091mò-\u0007Íz¥Û0\u000er\u009cIüÀÎ°$\r\r\t¨¸0\u001bP{Pì¿\b3ý\u0016È\u007f®Æ\u009f\u0080ãÈ\u0098ÏõU×ÐSGÊCx[ä\u0015Íb¨¨»\u0080#ÕzÚ¸â\u001e\u0006½û\u008f\u0091\u000e@\\\u008cG\u0018^YÚWùy/Ëw1Û¸¦dÞð\u008b\u000b\"úP\\\u009668\n".length();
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
                     h = var9;
                     i = new String[12];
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

                  var6 = "³9|¡\u001dY°[Âw$\u0084sF¾² oí\u0098WvÂ\u0005\u009d3\t\u0084*)p7$w\u0099\u0082\u0003Ë|¤\u008b\u008f©\u0000b\u0007LE*";
                  var8 = "³9|¡\u001dY°[Âw$\u0084sF¾² oí\u0098WvÂ\u0005\u009d3\t\u0084*)p7$w\u0099\u0082\u0003Ë|¤\u008b\u008f©\u0000b\u0007LE*".length();
                  var5 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22411;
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
            throw new RuntimeException("cQ", var10);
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
         throw new RuntimeException("cQ" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Well well well Look who is here";
   }
}
