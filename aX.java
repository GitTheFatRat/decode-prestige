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
import org.jetbrains.annotations.NotNull;

public final class ax extends ad {
   private String a;
   private String b;
   private static final long d = d2.a(2835787434099448727L, -364143419506369778L, MethodHandles.lookup().lookupClass()).a(215623155442880L);
   private static final String[] g;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static String WalmartSolutions;

   public ax(@NotNull String var1, @NotNull String var2, long var3) {
      var3 = d ^ var3;
      long var5 = var3 ^ 46490388360431L;
      Intrinsics.checkNotNullParameter(var1, true.h<invokedynamic>(11151, 3472788867995102239L ^ var3));
      Intrinsics.checkNotNullParameter(var2, true.h<invokedynamic>(13443, 1432554938893792018L ^ var3));
      super(var5);
      this.ä<invokedynamic>(this, var1, -2509591022096868977L, var3);
      this.ä<invokedynamic>(this, var2, -2502527385334229324L, var3);
   }

   public final String a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = d ^ var2;
      return this.Ä<invokedynamic>(this, 2219797155263404653L, var2);
   }

   public final void a(long var1, @NotNull String var3) {
      var1 = d ^ var1;
      Intrinsics.checkNotNullParameter(var3, true.h<invokedynamic>(13807, 3332303054837935252L ^ var1));
      this.ä<invokedynamic>(this, var3, 4883086384604874599L, var1);
   }

   public final String b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = d ^ var2;
      return this.Ä<invokedynamic>(this, -4742283617916734015L, var2);
   }

   public final void b(long var1, @NotNull String var3) {
      var1 = d ^ var1;
      Intrinsics.checkNotNullParameter(var3, true.h<invokedynamic>(18342, 1742419491463659918L ^ var1));
      this.ä<invokedynamic>(this, var3, 6701124127137191694L, var1);
   }

   static {
      long var0 = d ^ 138208370345858L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "!\u0085!oÃk\u0012yÇ\u00997«`\u0093sú\u0010öe\u009d{.\u009b:z%ø\u001f\f\u000bpNS";
      int var8 = "!\u0085!oÃk\u0012yÇ\u00997«`\u0093sú\u0010öe\u009d{.\u009b:z%ø\u001f\f\u000bpNS".length();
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
                     g = var9;
                     h = new String[4];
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

                  var6 = "\u0088\u0004ïA¢X@Å\u009bF·¢\u001c¬\u0098Ó\u000eéi¶´Ú\u0006\u009aÇ9óùs²n\u009d\u0010¨\u0001CFØ\u0098'P&ÿñ\u009b7=áS";
                  var8 = "\u0088\u0004ïA¢X@Å\u009bF·¢\u001c¬\u0098Ó\u000eéi¶´Ú\u0006\u009aÇ9óùs²n\u009d\u0010¨\u0001CFØ\u0098'P&ÿñ\u009b7=áS".length();
                  var5 = ' ';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7057;
      if (h[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = i.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("ax", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = g[var5].getBytes("ISO-8859-1");
         h[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return h[var5];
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
         throw new RuntimeException("ax" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
