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
import net.minecraft.class_310;

public final class v implements bm {
   private s a;
   private static final long b = d2.a(5184864772628815840L, 8610994769207284278L, MethodHandles.lookup().lookupClass()).a(202559020501235L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static int _This crack does not belong to you pal Move along T HQ _;

   public final boolean a(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void a(Object[] var1) {
      int var5 = (Integer)var1[0];
      long var3 = (Long)var1[1];
      float var2 = (Float)var1[2];
      var3 = b ^ var3;
      long var6 = var3 ^ 37974170586041L;
      long var8 = var3 ^ 85779491880998L;
      this.ä<invokedynamic>(this, new s(var5, System.currentTimeMillis(), var6, var2, 963963906674740294L.I<invokedynamic>(963963906674740294L, var3).a(new Object[]{963963906674740294L.I<invokedynamic>(963963906674740294L, var3).a(new Object[]{5.0F, var8, 15.0F}), var8, 963963906674740294L.I<invokedynamic>(963963906674740294L, var3).a(new Object[]{35.0F, var8, 55.0F})}), false), 1008168357079649938L, var3);
   }

   public class_310 a(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 132448722233841L;
      return bn.a(this, var4);
   }

   static {
      long var0 = b ^ 69176436201669L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "VÓ¢1\u0085pq\u0084^J\u0005i÷Z$`@\\\u0089\u009ap\u0084²u¬ò\u0082Ú WÐ\u000b\u0088¤te\u0010+C\u009c±\u008a\u0087Uèo\u008cå\u0002Ç\u001f>§E(\u0087</\u0000¥E&\u0097\u0084]\u0002\u0004c\u00957\u008c¯×\u008e9VÖ^Úq«wÔ2\u000ey\n\u0013\u0086lX.7\"6#\u00066:\u0017K®\u009dZä\"©¹\u001c]Òk\u0007Jì³Ü\u001d·l\u0080\u008f.¬\u000eÝ\u008eÇW\u000f?_²Þ\u0085>¥M\u009e¯ç\r=«#\u0086\u009fJdíO\u0082\b)[3RP¼ePZªs%$¿\u0007d\u009csä\u009c¼bÆÆÔÃ\u0099@|tÓÅ8\u008c\u0095C=\\_LÝ§\u0096ÿ*×ÿ(½ÕØ).9\f6\u0086É|Pµ\u0004{Lã\u0010 ;9(ìú.|\u001e\u0099ç\u0010¾=YywÞ©\u0018|~\u0018\u0013G|^L\u0014\u001a";
      int var8 = "VÓ¢1\u0085pq\u0084^J\u0005i÷Z$`@\\\u0089\u009ap\u0084²u¬ò\u0082Ú WÐ\u000b\u0088¤te\u0010+C\u009c±\u008a\u0087Uèo\u008cå\u0002Ç\u001f>§E(\u0087</\u0000¥E&\u0097\u0084]\u0002\u0004c\u00957\u008c¯×\u008e9VÖ^Úq«wÔ2\u000ey\n\u0013\u0086lX.7\"6#\u00066:\u0017K®\u009dZä\"©¹\u001c]Òk\u0007Jì³Ü\u001d·l\u0080\u008f.¬\u000eÝ\u008eÇW\u000f?_²Þ\u0085>¥M\u009e¯ç\r=«#\u0086\u009fJdíO\u0082\b)[3RP¼ePZªs%$¿\u0007d\u009csä\u009c¼bÆÆÔÃ\u0099@|tÓÅ8\u008c\u0095C=\\_LÝ§\u0096ÿ*×ÿ(½ÕØ).9\f6\u0086É|Pµ\u0004{Lã\u0010 ;9(ìú.|\u001e\u0099ç\u0010¾=YywÞ©\u0018|~\u0018\u0013G|^L\u0014\u001a".length();
      char var5 = 'x';
      int var4 = -1;

      while(true) {
         ++var4;
         byte[] var10 = var2.doFinal(var6.substring(var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         boolean var10001 = true;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            c = var9;
            d = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31973;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("v", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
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
         throw new RuntimeException("v" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
