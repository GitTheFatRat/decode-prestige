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

public final class b6 extends bW {
   private final bO a;
   private static final long g = d2.a(-4696335676353548122L, 3203483530024651471L, MethodHandles.lookup().lookupClass()).a(131620629070765L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static String WalmartSolutions;

   public b6(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 28080313126901L;
      long var10001 = var1 ^ 38652933881978L;
      int var5 = (int)((var1 ^ 38652933881978L) >>> 48);
      int var6 = (int)(var10001 << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      var10001 = var1 ^ 1840653075733L;
      int var8 = (int)((var1 ^ 1840653075733L) >>> 56);
      long var9 = var10001 << 8 >>> 8;
      super(true.u<invokedynamic>(4806, 8937351020247127196L ^ var1), 6317364927124011159L.I<invokedynamic>(6317364927124011159L, var1), var3, true.u<invokedynamic>(2513, 5508405222967054222L ^ var1));
      this.a = this.a((byte)var8, var9, true.u<invokedynamic>(22452, 4321480224939364842L ^ var1), 50.0F, 0.0F, 100.0F).a((short)var5, (short)var6, var7, true.u<invokedynamic>(28943, 6311870501247285074L ^ var1));
   }

   @aW
   public final void a(@NotNull aQ param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = g ^ 130899962772904L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "\u0082´\\\u008ftN9\u001dw\u0097¬¾'ì\u0097\u001dh!\u0005Îs½Þ\u0097Í²\u001b\\»Þ^h\u0085À\u0091]dT\u0084}\u008fm\u0019÷\u000fÝeégâQµ\u0006©X\u001eP×\u0098\u001e\u00ad²E2\u0003ó(ð\u0002w V\u008c,¤ è\u0099àw#\u008aò\u009dIWÎèSEÀ3\u008fÈ\u008eÐ\u0085+\u000e\u000b5\u001eøýú|mL´£¨¸Ì\u0097-I°\u009aT\u0090\u0098\u0010]|¹\"õq»õt;\u0019¿Sä\u009cÎ";
      int var8 = "\u0082´\\\u008ftN9\u001dw\u0097¬¾'ì\u0097\u001dh!\u0005Îs½Þ\u0097Í²\u001b\\»Þ^h\u0085À\u0091]dT\u0084}\u008fm\u0019÷\u000fÝeégâQµ\u0006©X\u001eP×\u0098\u001e\u00ad²E2\u0003ó(ð\u0002w V\u008c,¤ è\u0099àw#\u008aò\u009dIWÎèSEÀ3\u008fÈ\u008eÐ\u0085+\u000e\u000b5\u001eøýú|mL´£¨¸Ì\u0097-I°\u009aT\u0090\u0098\u0010]|¹\"õq»õt;\u0019¿Sä\u009cÎ".length();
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
                     i = new String[5];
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

                  var6 = "íP~¦\\ëRÂcùýÝØ\u0094\u0082\u008bøW\u00191¤ïá6!\bX\u008e±'jï\u008eÝÞÌ\u0018rî\u0081-\u0010²9qB\u0004\u0000#XÝôf{#ö'\u008fá\u0011¥×ºg²\u0012\u001bÉÈ\u0002$#\u0018\u0000]æ\u0095\u001cÌ\u0089Äº\u008dF\u0010LÁ\u0090\u0092âßÄ\u009aú´_³";
                  var8 = "íP~¦\\ëRÂcùýÝØ\u0094\u0082\u008bøW\u00191¤ïá6!\bX\u008e±'jï\u008eÝÞÌ\u0018rî\u0081-\u0010²9qB\u0004\u0000#XÝôf{#ö'\u008fá\u0011¥×ºg²\u0012\u001bÉÈ\u0002$#\u0018\u0000]æ\u0095\u001cÌ\u0089Äº\u008dF\u0010LÁ\u0090\u0092âßÄ\u009aú´_³".length();
                  var5 = 'H';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 20855;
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
            throw new RuntimeException("b6", var10);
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
         throw new RuntimeException("b6" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
