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

public final class bY extends bW {
   private final bQ a;
   private final bP b;
   private final cZ c;
   private static final long g = d2.a(1088201662151582850L, 8235070532972399836L, MethodHandles.lookup().lookupClass()).a(208609911067011L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long k;
   private static String TrilliumINC;

   public bY(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 38235378878357L;
      long var10001 = var1 ^ 111315448167200L;
      int var5 = (int)((var1 ^ 111315448167200L) >>> 48);
      int var6 = (int)(var10001 << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      long var8 = var1 ^ 81608722270514L;
      long var10 = var1 ^ 94340300880050L;
      long var12 = var1 ^ 36418443728904L;
      long var14 = var1 ^ 129200918003218L;
      super(true.w<invokedynamic>(767, 834749041271454041L ^ var1), 5856206429883523955L.I<invokedynamic>(5856206429883523955L, var1), var8, true.w<invokedynamic>(7228, 5667955598423500696L ^ var1));
      this.a = this.a(true.w<invokedynamic>(150, 7514737410006858545L ^ var1), 30.0F, 50.0F, var14, 0.0F, 200.0F).a(true.w<invokedynamic>(24068, 7578553979929060773L ^ var1), var3);
      this.b = this.a((char)var5, true.w<invokedynamic>(4712, 1680280824979040717L ^ var1), 1, (char)var6, 1, (int)k, var7).a(true.w<invokedynamic>(4131, 4624765006110796672L ^ var1), var12);
      this.c = new cZ(var10);
   }

   @aW
   public final void a(@NotNull ay param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var5 = g ^ 34516540669835L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var8 = 1; var8 < 8; ++var8) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[9];
      int var12 = 0;
      String var11 = "i\u0018gbÎ%(Üs\u0000>c\u009a\u0003\u001a\u009bxÇÕð\u0083âL\u001a\u0017\u0003µiy|q\u0005¢7%èÒl\\ê%\u0096)\u000bQÆ~\u0083ÃúØ¯\u000fÖð}H(9\u009aô[â\u0093\u009c\u0091\u009f\u0010\u009cÑÉW¸=\u0013^¢éåëew;þí³tw|Þ\u009bµÒXv13óip\u008b$ç\u008d \u0090³ÿµDYãN \u0096r¢Û§Ç!Z÷\u0091hý°¿\u009c(\u0000>\u0006µÕ\u009dÛ ²ë»\t\u00882E\u0016\u0015\u008f\u0088eÀ\u0099-\u001eÑ¸D;«#\u0089\u0018LÈ²\u0012ì¶\u0086y\u0010Âùà¥µ¥ø\u001e]u\u0087\u0006\u008da»¡ dô¼6Wö\u009b\t\u0082,\u008eù}\u007fNC\u00022»5[,(\u0013êÂ\u0005wd\u007f¤B8ÑÀr\u001c@\u00ad\u0002ø?\u001eªç\u0001Ð§{2!Â\u001do¬\u0097@-N·\u001c&ÝÁ?yÈ\u0094m\u008aLý^Ü\u001d8ö\u0091¡Åa£³\u0097°ijM\u0014\u0010âUücÐ4ÃHjÆÝòor\u009b)";
      int var13 = "i\u0018gbÎ%(Üs\u0000>c\u009a\u0003\u001a\u009bxÇÕð\u0083âL\u001a\u0017\u0003µiy|q\u0005¢7%èÒl\\ê%\u0096)\u000bQÆ~\u0083ÃúØ¯\u000fÖð}H(9\u009aô[â\u0093\u009c\u0091\u009f\u0010\u009cÑÉW¸=\u0013^¢éåëew;þí³tw|Þ\u009bµÒXv13óip\u008b$ç\u008d \u0090³ÿµDYãN \u0096r¢Û§Ç!Z÷\u0091hý°¿\u009c(\u0000>\u0006µÕ\u009dÛ ²ë»\t\u00882E\u0016\u0015\u008f\u0088eÀ\u0099-\u001eÑ¸D;«#\u0089\u0018LÈ²\u0012ì¶\u0086y\u0010Âùà¥µ¥ø\u001e]u\u0087\u0006\u008da»¡ dô¼6Wö\u009b\t\u0082,\u008eù}\u007fNC\u00022»5[,(\u0013êÂ\u0005wd\u007f¤B8ÑÀr\u001c@\u00ad\u0002ø?\u001eªç\u0001Ð§{2!Â\u001do¬\u0097@-N·\u001c&ÝÁ?yÈ\u0094m\u008aLý^Ü\u001d8ö\u0091¡Åa£³\u0097°ijM\u0014\u0010âUücÐ4ÃHjÆÝòor\u009b)".length();
      char var10 = 'h';
      int var17 = -1;

      label37:
      while(true) {
         ++var17;
         String var18 = var11.substring(var17, var17 + var10);
         byte var10001 = -1;

         while(true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = c(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     h = var14;
                     i = new String[9];
                     Cipher var0;
                     Cipher var20 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var28 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var20.init(2, var28.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 6540455837598403769L;
                     byte[] var4 = var0.doFinal(new byte[]{(byte)((int)(var2 >>> 56)), (byte)((int)(var2 >>> 48)), (byte)((int)(var2 >>> 40)), (byte)((int)(var2 >>> 32)), (byte)((int)(var2 >>> 24)), (byte)((int)(var2 >>> 16)), (byte)((int)(var2 >>> 8)), (byte)((int)var2)});
                     long var29 = ((long)var4[0] & 255L) << 56 | ((long)var4[1] & 255L) << 48 | ((long)var4[2] & 255L) << 40 | ((long)var4[3] & 255L) << 32 | ((long)var4[4] & 255L) << 24 | ((long)var4[5] & 255L) << 16 | ((long)var4[6] & 255L) << 8 | (long)var4[7] & 255L;
                     var10001 = -1;
                     k = var29;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "\u0090/]\u0083eõë\u008f¼\u008a÷ \u0004ÈB¹ªð\u0003¤\u0084Ç\t\fºÔ\u008aÄ\u0090G\u0088\u001aoÎ\f{\n\u0092&«\u0084\u007fÐ\"\u0096ÌúõøHEZ³Á!nÿÞv\u0095Ý\u009c\u009dsùd©\u009bå·\u0001Þï\u00184.Û`\u0017Ynö\u00ad\u0016Ìkû \u0010zÞÄCo0³e\" P*\u0001g ;";
                  var13 = "\u0090/]\u0083eõë\u008f¼\u008a÷ \u0004ÈB¹ªð\u0003¤\u0084Ç\t\fºÔ\u008aÄ\u0090G\u0088\u001aoÎ\f{\n\u0092&«\u0084\u007fÐ\"\u0096ÌúõøHEZ³Á!nÿÞv\u0095Ý\u009c\u009dsùd©\u009bå·\u0001Þï\u00184.Û`\u0017Ynö\u00ad\u0016Ìkû \u0010zÞÄCo0³e\" P*\u0001g ;".length();
                  var10 = 'X';
                  var17 = -1;
            }

            ++var17;
            var18 = var11.substring(var17, var17 + var10);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27210;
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
            throw new RuntimeException("bY", var10);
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
         throw new RuntimeException("bY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
