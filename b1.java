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

public final class b1 extends bW {
   private static final long g = d2.a(6742110003947386232L, -1518820051897383685L, MethodHandles.lookup().lookupClass()).a(59290176819791L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static int _Are you trying to steal this crack or smth W S _;

   public b1(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 16712189943926L;
      super(true.h<invokedynamic>(26882, 2356487664744651269L ^ var1), -5066527907754521882L.I<invokedynamic>(-5066527907754521882L, var1), var3, true.h<invokedynamic>(25397, 3560290388707037233L ^ var1));
   }

   @aW
   public final void a(@NotNull aA param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = g ^ 128986282676969L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "æSí3TrÐe³<\u009bÂ3Ï\u0006ÀPÉ\u0090Vç\u0006«Ç\u000fÁ.Vu\u0013d\u001cá\u008dx?¬Ç\n)O«ùÒS5Áø9\u0095U\u008cþ37÷¼¬{|o\u0089F_pÈßöu÷Ç²É\u009b^´öá¼F£%\u009a($£ßeÈÉ¾ö=Ù\u009dF\u0015(ïPnJ*åw`½\u008ex°Ög\u0011\u0082F\u009b\u00888\u009d\u0000ÉÞ\u008d\u0019³¢ð\u0092hy¿O8\u00897åì©";
      int var8 = "æSí3TrÐe³<\u009bÂ3Ï\u0006ÀPÉ\u0090Vç\u0006«Ç\u000fÁ.Vu\u0013d\u001cá\u008dx?¬Ç\n)O«ùÒS5Áø9\u0095U\u008cþ37÷¼¬{|o\u0089F_pÈßöu÷Ç²É\u009b^´öá¼F£%\u009a($£ßeÈÉ¾ö=Ù\u009dF\u0015(ïPnJ*åw`½\u008ex°Ög\u0011\u0082F\u009b\u00888\u009d\u0000ÉÞ\u008d\u0019³¢ð\u0092hy¿O8\u00897åì©".length();
      char var5 = 16;
      int var4 = -1;

      while(true) {
         ++var4;
         byte[] var10 = var2.doFinal(var6.substring(var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = c(var10).intern();
         boolean var10001 = true;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            h = var9;
            i = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 2991;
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
            throw new RuntimeException("b1", var10);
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
         throw new RuntimeException("b1" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
