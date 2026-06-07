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

public final class b0 extends bW {
   private final bS a;
   private static final long g = d2.a(-6667481301618715228L, 6586811661529755055L, MethodHandles.lookup().lookupClass()).a(229399564596535L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static String WalmartSolutions;

   public b0(int var1, int var2) {
      long var3 = ((long)var1 << 32 | (long)var2 << 32 >>> 32) ^ g;
      long var5 = var3 ^ 123353051330204L;
      long var7 = var3 ^ 65780483200885L;
      long var10001 = var3 ^ 69521145962207L;
      int var9 = (int)((var3 ^ 69521145962207L) >>> 32);
      int var10 = (int)(var10001 << 32 >>> 32);
      super(true.f<invokedynamic>(19685, 4363348561755086765L ^ var3), 1081459101837540660L.I<invokedynamic>(1081459101837540660L, var3), var7, true.f<invokedynamic>(30341, 7961806922457130447L ^ var3));
      String var10002 = 22741.f<invokedynamic>(22741, 695315077065771930L ^ var3);
      String[] var11 = new String[]{true.f<invokedynamic>(12176, 6230447283775405278L ^ var3), true.f<invokedynamic>(5265, 2176816732298594257L ^ var3)};
      String[] var10003 = var11;
      Boolean[] var12 = new Boolean[]{true, true};
      this.a = this.a(var10002, var10003, var9, var10, var12).a(var5, true.f<invokedynamic>(8736, 6455731460729041259L ^ var3));
   }

   @aW
   public final void a(@NotNull aA param1) {
      // $FF: Couldn't be decompiled
   }

   @aW
   public final void a(@NotNull af var1) {
      long var2 = g ^ 37174846031443L;
      long var4 = var2 ^ 94267635184017L;
      Intrinsics.checkNotNullParameter(var1, true.f<invokedynamic>(26332, 5013078454003971234L ^ var2));
      var1.a(new Object[]{var4});
   }

   @aW
   public final void a(@NotNull ae param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = g ^ 138464053326647L;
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
      String var6 = "O©¨\u0015P\u00078èÈva\u0018\rö\u0081Ç 1*+Æë\"\u0018n´ËáO\u008d\u001fQÝ\u000f\u0007ôµ#Ó\u0015Åø_FY\u008a\u0007q\u009a0¦$Q<u~Ä0Ã8uF\u0002]mâ4\u007fz9\u0012Í\"S\u001b \u0005\u009d,mXlô\u0012õù\u0085\u0081Q¤eÃ\u0000¨E5\u0012\u00028wI.pÚaÁÛrÁk\u0007ÀÑæXò×Uk\u001d=qO\u00913UÅS`»)S.\u0011¿Âé\r0«]Í\u0081CôÄ6êIË\u0099O«\u0010\"\u0010ÔtÁí+qò\u0095H'\u008d\u000e59Ó$\u0010 \u001d#\u0098Æ±V\u009b\u0003»\u001d¦\u0089Ç¸è\u0010\u009aÂÜ\u0005G\nÝÞLo\u0098\u0089á\rö3\u0010ÈùóB©\u0086ûånt\u0001þ\u008cs÷Ö";
      int var8 = "O©¨\u0015P\u00078èÈva\u0018\rö\u0081Ç 1*+Æë\"\u0018n´ËáO\u008d\u001fQÝ\u000f\u0007ôµ#Ó\u0015Åø_FY\u008a\u0007q\u009a0¦$Q<u~Ä0Ã8uF\u0002]mâ4\u007fz9\u0012Í\"S\u001b \u0005\u009d,mXlô\u0012õù\u0085\u0081Q¤eÃ\u0000¨E5\u0012\u00028wI.pÚaÁÛrÁk\u0007ÀÑæXò×Uk\u001d=qO\u00913UÅS`»)S.\u0011¿Âé\r0«]Í\u0081CôÄ6êIË\u0099O«\u0010\"\u0010ÔtÁí+qò\u0095H'\u008d\u000e59Ó$\u0010 \u001d#\u0098Æ±V\u009b\u0003»\u001d¦\u0089Ç¸è\u0010\u009aÂÜ\u0005G\nÝÞLo\u0098\u0089á\rö3\u0010ÈùóB©\u0086ûånt\u0001þ\u008cs÷Ö".length();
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

                  var6 = "T\u001f,¤\u0005\u009f\u0094C\f~F\u0093¦\u0086wì\u0010G\u0019\u0014àÑ)~¤\tíÌ)\u0001It\u0016";
                  var8 = "T\u001f,¤\u0005\u009f\u0094C\f~F\u0093¦\u0086wì\u0010G\u0019\u0014àÑ)~¤\tíÌ)\u0001It\u0016".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23776;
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
            throw new RuntimeException("b0", var10);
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
         throw new RuntimeException("b0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "WelmerSalatin wos hur";
   }
}
