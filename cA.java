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
import net.minecraft.class_746;
import org.jetbrains.annotations.NotNull;

public final class ca extends bW implements bG {
   private final bQ a;
   private final cZ b;
   private boolean c;
   private static final long g = d2.a(6949994073497210094L, -5793893645821683036L, MethodHandles.lookup().lookupClass()).a(279672346873477L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static String TrilliumINC;

   public ca(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 44790980299911L;
      long var5 = var1 ^ 60786210880775L;
      long var7 = var1 ^ 25307462302631L;
      super(true.v<invokedynamic>(782, 4379244235112057065L ^ var1), -3109180446381802523L.I<invokedynamic>(-3109180446381802523L, var1), var3, true.v<invokedynamic>(14453, 1911504467154645904L ^ var1));
      this.a = this.a(true.v<invokedynamic>(25003, 6623761173169203789L ^ var1), 30.0F, 70.0F, var7, 0.0F, 300.0F);
      this.b = new cZ(var5);
   }

   @aW
   public final void a(@NotNull aA param1) {
      // $FF: Couldn't be decompiled
   }

   public bE a(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void c(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 138684156459332L;
      long var6 = var2 ^ 86742304423165L;
      -7237779980316008855L.I<invokedynamic>(-7237779980316008855L, var2).a(new Object[]{var4}).a(this, var6);
   }

   public void d(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 102154739358197L;
      long var6 = var2 ^ 23226737518635L;
      -4954206165693710632L.I<invokedynamic>(-4954206165693710632L, var2).a(new Object[]{var4}).b(var6, this);
   }

   private static final void a(ca var0, float var1) {
      long var2 = g ^ 134246362578998L;
      long var4 = var2 ^ 131435769220137L;
      long var6 = var2 ^ 14601810594711L;
      Intrinsics.checkNotNullParameter(var0, true.v<invokedynamic>(12783, 5428497332706582743L ^ var2));
      class_746 var10000 = var0.a((Object[])(new Object[]{var4})).Ä<invokedynamic>(var0.a((Object[])(new Object[]{var4})), -3480682888332344824L, var2);
      Intrinsics.checkNotNull(var10000);
      float var8 = var10000.method_36455();
      var10000 = var0.a((Object[])(new Object[]{var4})).Ä<invokedynamic>(var0.a((Object[])(new Object[]{var4})), -3480682888332344824L, var2);
      Intrinsics.checkNotNull(var10000);
      var10000.method_36457(var1);
      -3530152517802023300L.I<invokedynamic>(-3530152517802023300L, var2).a(-3569169212436131847L.I<invokedynamic>(-3569169212436131847L, var2), var6);
      var10000 = var0.a((Object[])(new Object[]{var4})).Ä<invokedynamic>(var0.a((Object[])(new Object[]{var4})), -3480682888332344824L, var2);
      Intrinsics.checkNotNull(var10000);
      var10000.method_36457(var8);
   }

   static {
      long var0 = g ^ 3283990268375L;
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
      String var6 = "\u0019\u0016vXù\u007fÑ\u0004r\u009fé\u0014#\u0096\u0093Pàñ\u0005\u0015çÉÑ\u008a\u001déÕ\t\u000bs)+8\u0099Æ½.\u0096\b\u0013cE÷V\u001fÆ²õ\u008a\u0006þ\u008awë?N\u0010gÖRÆ\u009eh\u0000rí\t*ñe{?N(@\u001bÌdÙÝå¨ìk\u0016Ì\u0016-iÔ\u0010w»°ÇmÂæÖ9\u008bMHPE#\u00196pWu\u0095ë3\u0010ñ\u0085\u0019\b1\u0086\u000fú\u0091öÚÃBEÈ= YÄù\u000f\u0092S\u007f»Ç\u009cbê\u008fçk«'õdóÇ\u000f=t\u000e¹ä&38ªH";
      int var8 = "\u0019\u0016vXù\u007fÑ\u0004r\u009fé\u0014#\u0096\u0093Pàñ\u0005\u0015çÉÑ\u008a\u001déÕ\t\u000bs)+8\u0099Æ½.\u0096\b\u0013cE÷V\u001fÆ²õ\u008a\u0006þ\u008awë?N\u0010gÖRÆ\u009eh\u0000rí\t*ñe{?N(@\u001bÌdÙÝå¨ìk\u0016Ì\u0016-iÔ\u0010w»°ÇmÂæÖ9\u008bMHPE#\u00196pWu\u0095ë3\u0010ñ\u0085\u0019\b1\u0086\u000fú\u0091öÚÃBEÈ= YÄù\u000f\u0092S\u007f»Ç\u009cbê\u008fçk«'õdóÇ\u000f=t\u000e¹ä&38ªH".length();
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

                  var6 = "7/åÚ·NI5 ·\u0001\u00121Gd\u0080\u0010)Ì\u0094\u0085LÜÀ\u0085\u009bÙú\u0088*ÎûQ";
                  var8 = "7/åÚ·NI5 ·\u0001\u00121Gd\u0080\u0010)Ì\u0094\u0085LÜÀ\u0085\u009bÙú\u0088*ÎûQ".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24510;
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
            throw new RuntimeException("ca", var10);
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
         throw new RuntimeException("ca" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
