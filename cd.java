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

public final class cD extends bW {
   private final bQ a;
   private static final long g = d2.a(-2479989424326241556L, -6529817813738818114L, MethodHandles.lookup().lookupClass()).a(237838395842769L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static String WalmartSolutions;

   public cD(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 140538105485980L;
      long var5 = var1 ^ 70821862075836L;
      super(true.h<invokedynamic>(9957, 6095898945443168563L ^ var1), 4810600549469711870L.I<invokedynamic>(4810600549469711870L, var1), var3, true.h<invokedynamic>(27913, 2738231548539587292L ^ var1));
      this.a = this.a(true.h<invokedynamic>(18209, 7725861722293297398L ^ var1), 0.1F, 1.0F, var5, 0.0F, 10.0F);
   }

   @aW
   public final void a(@NotNull aQ param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = g ^ 93989325691470L;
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
      String var6 = "m\\ù\nóÊ\u0005]x\u00957g\u009e-lÀ\u0018î\u009b¯Ü\u0087\u0013ÈUøhç\rv}U4ü¹ã#\u001dS÷\b wa\u000b\u0088\u0007\u001d\\iQá\u009fÒÂaÒK\u0012¦Ô§\u0015l\u0084á=jr_$\u0006f$";
      int var8 = "m\\ù\nóÊ\u0005]x\u00957g\u009e-lÀ\u0018î\u009b¯Ü\u0087\u0013ÈUøhç\rv}U4ü¹ã#\u001dS÷\b wa\u000b\u0088\u0007\u001d\\iQá\u009fÒÂaÒK\u0012¦Ô§\u0015l\u0084á=jr_$\u0006f$".length();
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

                  var6 = "Ã\u0019\\Ïq\u0019\u008f\fË2UÔD\u009e\u0091\u0080ïö\u0001\u0010J\u000fÇc#\u0083í\u0007\u001e¼4bßc¶\u0086k\u008c6\u009b\u00044XKâ³·\u0082ct\u0010Ô\u0090\u0011T\u0091'ê7\u0084`Z3g±ìcûâNäd\\q1auïÙ\u0017\u00103´ã|ÉÞ1\u001aT\u0083f$B¨\u0098å";
                  var8 = "Ã\u0019\\Ïq\u0019\u008f\fË2UÔD\u009e\u0091\u0080ïö\u0001\u0010J\u000fÇc#\u0083í\u0007\u001e¼4bßc¶\u0086k\u008c6\u009b\u00044XKâ³·\u0082ct\u0010Ô\u0090\u0011T\u0091'ê7\u0084`Z3g±ìcûâNäd\\q1auïÙ\u0017\u00103´ã|ÉÞ1\u001aT\u0083f$B¨\u0098å".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26006;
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
            throw new RuntimeException("cD", var10);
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
         throw new RuntimeException("cD" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Well well well Look who is here";
   }
}
