import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class bS extends bK {
   private final String[] a;
   private final Boolean[] b;
   private static final long f = d2.a(-326573667290450646L, 8800111069292518818L, MethodHandles.lookup().lookupClass()).a(204652390110058L);
   private static final String[] i;
   private static final String[] j;
   private static final Map k = new HashMap(13);
   private static String WalmartSolutions;

   public bS(@NotNull String var1, long var2, @NotNull String[] var4, @NotNull Boolean[] var5) {
      var2 = f ^ var2;
      long var10001 = var2 ^ 75905646822916L;
      int var6 = (int)((var2 ^ 75905646822916L) >>> 48);
      int var7 = (int)(var10001 << 16 >>> 32);
      int var8 = (int)(var10001 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, true.v<invokedynamic>(6995, 1547951751094488892L ^ var2));
      Intrinsics.checkNotNullParameter(var4, true.v<invokedynamic>(22786, 1077773644229807471L ^ var2));
      Intrinsics.checkNotNullParameter(var5, true.v<invokedynamic>(14424, 8990549991618047030L ^ var2));
      super(var1, (short)var6, var7, (short)var8, "");
      this.a = var4;
      this.b = var5;
   }

   public final String[] a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = f ^ var2;
      return this.Ä<invokedynamic>(this, -6899669061081448389L, var2);
   }

   public bS a(char var1, @NotNull Predicate var2, int var3, char var4) {
      long var5 = ((long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ f;
      long var7 = var5 ^ 132446035564990L;
      Intrinsics.checkNotNullParameter(var2, true.v<invokedynamic>(31385, 5846705791957995113L ^ var5));
      super.a(var7, var2);
      return this;
   }

   public bS a(long var1, @Nullable String var3) {
      var1 = f ^ var1;
      long var4 = var1 ^ 66882123776207L;
      super.a(var4, var3);
      return this;
   }

   public final boolean a(byte var1, int var2, int var3, @NotNull String var4) {
      long var5 = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ f;
      Intrinsics.checkNotNullParameter(var4, true.v<invokedynamic>(4989, 962310562852947838L ^ var5));
      return this.Ä<invokedynamic>(this, -5400357005319923091L, var5)[ArraysKt.indexOf(this.Ä<invokedynamic>(this, -5425368422770486095L, var5), var4)];
   }

   public final void a(@NotNull String var1, long var2, boolean var4) {
      var2 = f ^ var2;
      Intrinsics.checkNotNullParameter(var1, true.v<invokedynamic>(29710, 62360268646535819L ^ var2));
      this.Ä<invokedynamic>(this, -4067458763366438674L, var2)[ArraysKt.indexOf(this.Ä<invokedynamic>(this, -4164052782346164686L, var2), var1)] = var4;
   }

   public bK a(long var1, Predicate var3) {
      long var10001 = var1 ^ 9363263489634L;
      int var4 = (int)((var1 ^ 9363263489634L) >>> 48);
      int var5 = (int)(var10001 << 16 >>> 32);
      int var6 = (int)(var10001 << 48 >>> 48);
      return this.a((char)var4, var3, var5, (char)var6);
   }

   public bK a(long var1, String var3) {
      long var4 = var1 ^ 83722974174995L;
      return this.a(var4, var3);
   }

   static {
      long var0 = f ^ 115394167244141L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = "ó0\u001eÁ\u0018¨õËa\u0083øHÁð\"\u001a\u0010á6æ%s\u0085ÆS-\u009a5\nSõâÉ øaý\u0013\f\u008a4?ýjØI!Æ\u0002P]E)¦[8Ä>åWØ\u001dÅ\u000e\u008aç\u0010ÚSþÒ§µÏe§±l\u000f\u0090a*\u009a";
      int var8 = "ó0\u001eÁ\u0018¨õËa\u0083øHÁð\"\u001a\u0010á6æ%s\u0085ÆS-\u009a5\nSõâÉ øaý\u0013\f\u008a4?ýjØI!Æ\u0002P]E)¦[8Ä>åWØ\u001dÅ\u000e\u008aç\u0010ÚSþÒ§µÏe§±l\u000f\u0090a*\u009a".length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while(true) {
         ++var12;
         String var13 = var6.substring(var12, var12 + var5);
         byte var10001 = -1;

         while(true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = b(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     i = var9;
                     j = new String[6];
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

                  var6 = "ä\u008a\r\u0083\u0097\tO\u0085F¯Âi©'\u0096è\u0010\u00000\nt\u001c$\u00ad\u008c1\u001a[[Ür(þ";
                  var8 = "ä\u008a\r\u0083\u0097\tO\u0085F¯Âi©'\u0096è\u0010\u00000\nt\u001c$\u00ad\u008c1\u001a[[Ür(þ".length();
                  var5 = 16;
                  var12 = -1;
            }

            ++var12;
            var13 = var6.substring(var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static String b(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24634;
      if (j[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = k.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("bS", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = i[var5].getBytes("ISO-8859-1");
         j[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return j[var5];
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
         throw new RuntimeException("bS" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
