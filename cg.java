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

public final class cG extends bW {
   private final bO a;
   private final bQ b;
   private static final long g = d2.a(7193683640168221237L, -2439190279391003939L, MethodHandles.lookup().lookupClass()).a(89201060068345L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static int _Well well well Look who is here _;

   public cG(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 57962776535378L;
      long var5 = var1 ^ 101468040294389L;
      long var10001 = var1 ^ 113141200281722L;
      int var7 = (int)((var1 ^ 113141200281722L) >>> 48);
      int var8 = (int)(var10001 << 16 >>> 48);
      int var9 = (int)(var10001 << 32 >>> 32);
      var10001 = var1 ^ 75237694678293L;
      int var10 = (int)((var1 ^ 75237694678293L) >>> 56);
      long var11 = var10001 << 8 >>> 8;
      long var13 = var1 ^ 109883287132373L;
      super(true.j<invokedynamic>(22157, 4396844966391195224L ^ var1), -579424953313479755L.I<invokedynamic>(-579424953313479755L, var1), var5, true.j<invokedynamic>(30119, 2691417982139139443L ^ var1));
      this.a = this.a((byte)var10, var11, true.j<invokedynamic>(10162, 4204989035953182565L ^ var1), 60.0F, 0.0F, 100.0F).a((short)var7, (short)var8, var9, true.j<invokedynamic>(20090, 4331307520346406571L ^ var1));
      this.b = this.a(true.j<invokedynamic>(4716, 7747231681783128766L ^ var1), 0.0F, 0.1F, var13, 0.0F, 2.0F).a(true.j<invokedynamic>(599, 2824420365466071684L ^ var1), var3);
   }

   @aW
   public final void a(@NotNull aE param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = g ^ 79268379832739L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[7];
      int var7 = 0;
      String var6 = "î Ä¢udY·KB¼\u0005\u0089é¼\u0016\u009c\u0099\u0001Î3\u007f\u0087\u0086 \u008fö\u008b\u0016\u0005´sÎy\u0001¹G\u000b0s\r§d\u0016õêMÕûK\u0096ÊaåW%\u0010Ö8'\u0010Ï9&\u0098\u0095\u00988rÊ#{ 8z¢\u000bõ9ÕÇQö\u001d²WùÆ\u001fäò\u0095wl·Öië\u0080b\u0084v\u001cÝñl¼4\u0097\u001b.-à®àtLìì\r\u001c<\n\u007f\u0089ø;*\u0080N\u0010ïÆPtùj\u001fÚ(\u009eDaZâÿ?\u0010´\u000e;¦¬½SRÝ©Ô\u008cÏ¼\u0082\u0088";
      int var8 = "î Ä¢udY·KB¼\u0005\u0089é¼\u0016\u009c\u0099\u0001Î3\u007f\u0087\u0086 \u008fö\u008b\u0016\u0005´sÎy\u0001¹G\u000b0s\r§d\u0016õêMÕûK\u0096ÊaåW%\u0010Ö8'\u0010Ï9&\u0098\u0095\u00988rÊ#{ 8z¢\u000bõ9ÕÇQö\u001d²WùÆ\u001fäò\u0095wl·Öië\u0080b\u0084v\u001cÝñl¼4\u0097\u001b.-à®àtLìì\r\u001c<\n\u007f\u0089ø;*\u0080N\u0010ïÆPtùj\u001fÚ(\u009eDaZâÿ?\u0010´\u000e;¦¬½SRÝ©Ô\u008cÏ¼\u0082\u0088".length();
      char var5 = '8';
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
                     i = new String[7];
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

                  var6 = "¦\u0002vqúîo\u0004Ø\u0015ZóÏ×lìÂ_òn%h\u008e5Y7Ã\u0097{\u0015ïï?øn³d3³ã\u0010¶\u0018ªððR³Z¥Ä=2\u0094K¬0";
                  var8 = "¦\u0002vqúîo\u0004Ø\u0015ZóÏ×lìÂ_òn%h\u008e5Y7Ã\u0097{\u0015ïï?øn³d3³ã\u0010¶\u0018ªððR³Z¥Ä=2\u0094K¬0".length();
                  var5 = '(';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2040;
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
            throw new RuntimeException("cG", var10);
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
         throw new RuntimeException("cG" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
