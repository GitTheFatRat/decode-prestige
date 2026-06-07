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
import net.minecraft.class_124;
import net.minecraft.class_1657;
import org.jetbrains.annotations.NotNull;

public final class ct extends bW {
   private static final long g = d2.a(-8078947437089395163L, 5435500867270181604L, MethodHandles.lookup().lookupClass()).a(45772052063171L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static String WalmartSolutions;

   public ct(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 18111820935246L;
      super(true.j<invokedynamic>(5098, 2019332046563621896L ^ var1), -6230715800392410402L.I<invokedynamic>(-6230715800392410402L, var1), var3, true.j<invokedynamic>(7108, 5019281927194620965L ^ var1));
   }

   @aW
   public final void a(@NotNull aH var1) {
      long var2 = g ^ 5274569066944L;
      long var4 = var2 ^ 133787328249811L;
      long var6 = var2 ^ 83068802372097L;
      long var8 = var2 ^ 110683053111845L;
      long var10 = var2 ^ 41189649494621L;
      Intrinsics.checkNotNullParameter(var1, true.j<invokedynamic>(11749, 8968406757769505356L ^ var2));
      float var12 = (float)Math.ceil((double)this.a(new Object[]{var1.a(new Object[]{var10})}));
      class_124 var10000 = this.a(new Object[]{var8, var12});
      class_124 var14 = -4565879172205759515L.I<invokedynamic>(-4565879172205759515L, var2);
      class_124 var16 = var10000;
      String var13 = true.j<invokedynamic>(13206, 8907589402518090811L ^ var2) + var16 + var12 + var14 + true.j<invokedynamic>(25751, 2502093973207982909L ^ var2);
      var1.a(var6, var13);
      var1.a(new Object[]{var4});
   }

   private final class_124 a(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final float a(Object[] var1) {
      class_1657 var2 = (class_1657)var1[0];
      return var2.method_6032() + var2.method_6067();
   }

   static {
      long var0 = g ^ 58734243283130L;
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
      String var6 = ",vGÊG\u00110\r\fÄÌ©\u0000\u009dÞ)(ówè|î_ï\u0004\u007fH\u001dÉ~«~0¼\u00079\u001e\u0005û}I~\b\u0088\u000fük\u0098÷\u0000\u0084Z\u0092\u009c`d\u0001()¨\u001f9\r#&\t\u001e\tc\b\u0093\u001a\u0097dF\u0015a¤U¼\"4Èå\u0019fï,TkBåÁ£\u001dÎÖî";
      int var8 = ",vGÊG\u00110\r\fÄÌ©\u0000\u009dÞ)(ówè|î_ï\u0004\u007fH\u001dÉ~«~0¼\u00079\u001e\u0005û}I~\b\u0088\u000fük\u0098÷\u0000\u0084Z\u0092\u009c`d\u0001()¨\u001f9\r#&\t\u001e\tc\b\u0093\u001a\u0097dF\u0015a¤U¼\"4Èå\u0019fï,TkBåÁ£\u001dÎÖî".length();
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

                  var6 = "Å\u0091VX\u0018P\u001eQ\u0090©RîÐ.bu\u0010p\u0080]\u0085+?üùLiR\u008am G\u001e";
                  var8 = "Å\u0091VX\u0018P\u001eQ\u0090©RîÐ.bu\u0010p\u0080]\u0085+?üùLiR\u008am G\u001e".length();
                  var5 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 1905;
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
            throw new RuntimeException("ct", var10);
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
         throw new RuntimeException("ct" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
