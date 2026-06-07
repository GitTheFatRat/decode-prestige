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

public final class b8 extends bW {
   private final bQ a;
   private final bM e;
   private final cZ b;
   private int c;
   private static final long g = d2.a(-2330296614762669165L, 4737168048752796901L, MethodHandles.lookup().lookupClass()).a(238170055562859L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static String TrilliumINC;

   public b8(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 9413396492485L;
      long var5 = var1 ^ 140243759577648L;
      long var7 = var1 ^ 25779865089175L;
      long var9 = var1 ^ 9371707409687L;
      long var10001 = var1 ^ 94684281353197L;
      int var11 = (int)((var1 ^ 94684281353197L) >>> 48);
      int var12 = (int)(var10001 << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
      long var14 = var1 ^ 44851194741687L;
      super(true.r<invokedynamic>(12046, 815530953117146582L ^ var1), -1398592905369835305L.I<invokedynamic>(-1398592905369835305L, var1), var7, true.r<invokedynamic>(2335, 3974104539341306822L ^ var1));
      this.a = this.a(true.r<invokedynamic>(26344, 3416343306121466933L ^ var1), 30.0F, 50.0F, var14, 0.0F, 300.0F).a(true.r<invokedynamic>(3035, 6615572509027973377L ^ var1), var5);
      this.e = this.a(true.r<invokedynamic>(8605, 4651275942687576898L ^ var1), true, var3).a(true.r<invokedynamic>(15254, 621765047595927872L ^ var1), (short)var11, var12, (short)var13);
      this.b = new cZ(var9);
      this.ä<invokedynamic>(this, -1, -1348820249131587609L, var1);
   }

   @aW
   public final void a(@NotNull aF param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean b(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final void e(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = g ^ var2;
      long var4 = var2 ^ 2499998117866L;
      long var6 = var2 ^ 119660958119445L;
      this.Ä<invokedynamic>(this, -3177470968178775823L, var2).a(new Object[]{var6});
      this.Ä<invokedynamic>(this, -3219412776922901030L, var2).d(new Object[]{var4});
   }

   static {
      long var0 = g ^ 116020930539038L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[10];
      int var7 = 0;
      String var6 = "ÉâÂNõIñ·\u0010\t\u008ftt\u0084{4dÄ8Å\u0081\u00adv\u0017~ºI\u00ad\u0017ºrfn\b0âèç24(ýz^!\u0010AlÐ$\u008e\faF®0x¡BâLÛI)K\u0080jê¡Ãd;\u001dÏ\u0099¤ûM\u0017ûÊ\u0018÷Ù¿ÄÞð\t\u0083\u0085E UiÆ\u007f[çðzã\u0093ØB%\u0010e\u0010\u0016n\u0098ðáì\u008bÎæ<\u001d1\u0085Ë0à\u0083\u001f\u0018Oýmhµ\u0089%\u0015ã\u008cõ±\u009fÛ^\u0000ÞýG+éñ\u0081®.\u00adK-J^\u0084wO(\\\u00ad\u001fã\u000ePl\u0015ìh\u0010\u0091xïP$\"\u0010w\"Â rê\u0080¡\u001a \u0091C\u0014~¢\u0011§\u0085O\u008bBFv\u0091\u001e\t\u0091\u0082ê q¶\u0007óa¶\u009f:\u000búÞ\u0011\u0088£ËXà\"×\u0081ñ\u001d_{¹Â|k\u0094\u0005Àlé\t\u0019§_T©þpV\rs\u0089\u0007=\u0082±@#´®ï\\¡~³&B3ôºÊ\u001a±\u000fU×\u0088f\u0002L¬¹n\u0082\u001b\rr¨\u0092\u009e\\wF,\u0098\u0084\u001fy\"6©\u008bHÿ·Ì\u009e}t\u008f5§\u0089!ï\u00052[MÉ:oæàXQÖ:\u008a³\u0007fù\u00006\u0087!_ôðñ\u0001ßÍ¢\u001c*\u007fi4\u0088\u0096\u009at\u0010é";
      int var8 = "ÉâÂNõIñ·\u0010\t\u008ftt\u0084{4dÄ8Å\u0081\u00adv\u0017~ºI\u00ad\u0017ºrfn\b0âèç24(ýz^!\u0010AlÐ$\u008e\faF®0x¡BâLÛI)K\u0080jê¡Ãd;\u001dÏ\u0099¤ûM\u0017ûÊ\u0018÷Ù¿ÄÞð\t\u0083\u0085E UiÆ\u007f[çðzã\u0093ØB%\u0010e\u0010\u0016n\u0098ðáì\u008bÎæ<\u001d1\u0085Ë0à\u0083\u001f\u0018Oýmhµ\u0089%\u0015ã\u008cõ±\u009fÛ^\u0000ÞýG+éñ\u0081®.\u00adK-J^\u0084wO(\\\u00ad\u001fã\u000ePl\u0015ìh\u0010\u0091xïP$\"\u0010w\"Â rê\u0080¡\u001a \u0091C\u0014~¢\u0011§\u0085O\u008bBFv\u0091\u001e\t\u0091\u0082ê q¶\u0007óa¶\u009f:\u000búÞ\u0011\u0088£ËXà\"×\u0081ñ\u001d_{¹Â|k\u0094\u0005Àlé\t\u0019§_T©þpV\rs\u0089\u0007=\u0082±@#´®ï\\¡~³&B3ôºÊ\u001a±\u000fU×\u0088f\u0002L¬¹n\u0082\u001b\rr¨\u0092\u009e\\wF,\u0098\u0084\u001fy\"6©\u008bHÿ·Ì\u009e}t\u008f5§\u0089!ï\u00052[MÉ:oæàXQÖ:\u008a³\u0007fù\u00006\u0087!_ôðñ\u0001ßÍ¢\u001c*\u007fi4\u0088\u0096\u009at\u0010é".length();
      char var5 = '(';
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
                     i = new String[10];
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

                  var6 = ")Ö:©ãÃè\u0019\u001fD%áF\u0013Ú±Wð\u0003¹\u009e>\u0014a°Hvwö\u009fgòVñã\u0093\u0018\tº\u0095wò\u0018\u008d!É\u008e;\u0098´\u0095c\u008dR·Î\u0090°+\u0003Ù\u009f\u008b\u0019\u0093DÇâ\u0002\u0091³\u0085Gð_\u008elÑ-((¬/Å\u00848\u009eg §\u0010®¬\u008aDéO\u009fÉ\u0013bxk\u0088\u0081\u0091\u009f\u0010\u0006=(\u0002Ü\u0099\u0090ò|8g(ª";
                  var8 = ")Ö:©ãÃè\u0019\u001fD%áF\u0013Ú±Wð\u0003¹\u009e>\u0014a°Hvwö\u009fgòVñã\u0093\u0018\tº\u0095wò\u0018\u008d!É\u008e;\u0098´\u0095c\u008dR·Î\u0090°+\u0003Ù\u009f\u008b\u0019\u0093DÇâ\u0002\u0091³\u0085Gð_\u008elÑ-((¬/Å\u00848\u009eg §\u0010®¬\u008aDéO\u009fÉ\u0013bxk\u0088\u0081\u0091\u009f\u0010\u0006=(\u0002Ü\u0099\u0090ò|8g(ª".length();
                  var5 = 'P';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24213;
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
            throw new RuntimeException("b8", var10);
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
         throw new RuntimeException("b8" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Well well well Look who is here";
   }
}
