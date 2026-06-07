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
import net.minecraft.class_2596;
import net.minecraft.class_2824;
import net.minecraft.class_2828;
import net.minecraft.class_746;
import org.jetbrains.annotations.NotNull;

public final class ch extends bW {
   private final bR a;
   private class_2824 b;
   private int c;
   private boolean d;
   private static final long g = d2.a(6804099439178303260L, 6837586256168993771L, MethodHandles.lookup().lookupClass()).a(113900937976389L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long k;
   private static String TrilliumINC;

   public ch(int var1, int var2) {
      long var3 = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ g;
      long var5 = var3 ^ 66906556970557L;
      long var7 = var3 ^ 92620946849953L;
      long var9 = var3 ^ 105368366506727L;
      super(true.q<invokedynamic>(15710, 3221612336938686016L ^ var3), 3331846246220458621L.I<invokedynamic>(3331846246220458621L, var3), var5, true.q<invokedynamic>(7903, 5101770329293469127L ^ var3));
      String var10002 = 5666.q<invokedynamic>(5666, 3457547052086771007L ^ var3);
      String var10004 = 32601.q<invokedynamic>(32601, 7601696402343646274L ^ var3);
      String[] var11 = new String[]{true.q<invokedynamic>(32601, 7601696402343646274L ^ var3), true.q<invokedynamic>(17333, 584758190939367594L ^ var3), true.q<invokedynamic>(27233, 2735244833411711345L ^ var3)};
      this.a = this.a(var10002, var9, var10004, var11).a(var7, true.q<invokedynamic>(27108, 2694961159162315510L ^ var3));
   }

   @aW
   public final void a(@NotNull aB param1) {
      // $FF: Couldn't be decompiled
   }

   @aW
   public final void a(@NotNull aQ param1) {
      // $FF: Couldn't be decompiled
   }

   @aW
   public final void a(@NotNull aO param1) {
      // $FF: Couldn't be decompiled
   }

   private final void e(Object[] var1) {
      float var2 = (Float)var1[0];
      long var3 = (Long)var1[1];
      var3 = g ^ var3;
      long var5 = var3 ^ 95591766618710L;
      long var7 = var3 ^ 104600241159744L;
      class_746 var10002 = this.a((Object[])(new Object[]{var5})).Ä<invokedynamic>(this.a((Object[])(new Object[]{var5})), -1023161401994855305L, var3);
      Intrinsics.checkNotNull(var10002);
      double var11 = var10002.method_23317();
      class_746 var10003 = this.a((Object[])(new Object[]{var5})).Ä<invokedynamic>(this.a((Object[])(new Object[]{var5})), -1023161401994855305L, var3);
      Intrinsics.checkNotNull(var10003);
      double var12 = var10003.method_23318() + (double)var2;
      class_746 var10004 = this.a((Object[])(new Object[]{var5})).Ä<invokedynamic>(this.a((Object[])(new Object[]{var5})), -1023161401994855305L, var3);
      Intrinsics.checkNotNull(var10004);
      class_2828.class_2829 var9 = new class_2828.class_2829(var11, var12, var10004.method_23321(), false);
      -1141784815813288718L.I<invokedynamic>(-1141784815813288718L, var3).a(var7, (class_2596)var9);
   }

   private final boolean b(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public String c(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 118814735169733L;
      return (String)this.Ä<invokedynamic>(this, 7323792986215472046L, var2).a(new Object[]{var4});
   }

   static {
      long var5 = g ^ 70702346610148L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var8 = 1; var8 < 8; ++var8) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[11];
      int var12 = 0;
      String var11 = "î.c>.T.é66\u008f#V\t\u009596}ù=\u009cÆf\u008c6åJ\u009b\u0018\u0085÷áÎf[õ«\u0002oæ\u0096°õ\u001bU**2!Nën\u000f{<I\u0010«Qç?ó¢\u000fú¼]\u000ff\u0083¨q\u0004\u0010Ö*¢\u0095¡wOÅ¬B\u000b£S\u001aAò\u0010\u00ad\u001az\u0099óm×ZC·\u008f\u0088D9©ï\u0010_X\u000e¤<è\r4¸M\u0096u·\u0081\u009d¢\u0010\u007fo±vú\nû)>ëºK:XEY zùÏ\u0088\u0094×H*úØ´é,\u0000±|\u00adJSÛ\u001aßÏ\u001fP®ð³¯ÕÍw\u00105GY\u009e\u00adAZg\u0095f\u000f\u009a,\u0090ÔA\u00107ÞWiÆKj¼ó¹*þûñÑ\u0017";
      int var13 = "î.c>.T.é66\u008f#V\t\u009596}ù=\u009cÆf\u008c6åJ\u009b\u0018\u0085÷áÎf[õ«\u0002oæ\u0096°õ\u001bU**2!Nën\u000f{<I\u0010«Qç?ó¢\u000fú¼]\u000ff\u0083¨q\u0004\u0010Ö*¢\u0095¡wOÅ¬B\u000b£S\u001aAò\u0010\u00ad\u001az\u0099óm×ZC·\u008f\u0088D9©ï\u0010_X\u000e¤<è\r4¸M\u0096u·\u0081\u009d¢\u0010\u007fo±vú\nû)>ëºK:XEY zùÏ\u0088\u0094×H*úØ´é,\u0000±|\u00adJSÛ\u001aßÏ\u001fP®ð³¯ÕÍw\u00105GY\u009e\u00adAZg\u0095f\u000f\u009a,\u0090ÔA\u00107ÞWiÆKj¼ó¹*þûñÑ\u0017".length();
      char var10 = '8';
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
                     i = new String[11];
                     Cipher var0;
                     Cipher var20 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var28 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var20.init(2, var28.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 4733126486512368578L;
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

                  var11 = "¥\u00889µç*½Øét^F31h¯pñÓ#R©\u0098\u0011Ïz·\u0005Á#Ï\u0012æ !ÉeôwaJ\"×ó\u00ad³-dº@±?\\Æ\u0017(Q=jéÔ\u0007ìì\u008a\u0006¶i\u0098\u0090ç¬\"2yß~ò\u0085\u0016®0ë\u0004!8Vº\u007fÖ\u0019Å¬\"¶:i©\u0081\u0018ýqµ\u00860,\u0017x\u0015¹\u00910\u0003AlÆ\u0011ùÕ\u00adn\u001d\u0083{ü\u0013\u0097çê";
                  var13 = "¥\u00889µç*½Øét^F31h¯pñÓ#R©\u0098\u0011Ïz·\u0005Á#Ï\u0012æ !ÉeôwaJ\"×ó\u00ad³-dº@±?\\Æ\u0017(Q=jéÔ\u0007ìì\u008a\u0006¶i\u0098\u0090ç¬\"2yß~ò\u0085\u0016®0ë\u0004!8Vº\u007fÖ\u0019Å¬\"¶:i©\u0081\u0018ýqµ\u00860,\u0017x\u0015¹\u00910\u0003AlÆ\u0011ùÕ\u00adn\u001d\u0083{ü\u0013\u0097çê".length();
                  var10 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1529;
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
            throw new RuntimeException("ch", var10);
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
         throw new RuntimeException("ch" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "WelmerSalatin wos hur";
   }
}
