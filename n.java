import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public class N extends E {
   private final bK a;
   private static final long n = d2.a(-6848310214316557110L, 2017848193396768688L, MethodHandles.lookup().lookupClass()).a(107708386174157L);
   private static final String o;
   private static String WalmartSolutions;

   public N(@NotNull bK var1, long var2, byte var4, float var5, float var6, float var7, float var8) {
      long var9 = (var2 << 8 | (long)var4 << 56 >>> 56) ^ n;
      long var10001 = var9 ^ 23518713244231L;
      int var11 = (int)((var9 ^ 23518713244231L) >>> 32);
      int var12 = (int)(var10001 << 32 >>> 48);
      int var13 = (int)(var10001 << 48 >>> 48);
      long var14 = var9 ^ 35840071912819L;
      Intrinsics.checkNotNullParameter(var1, o);
      super(var5, var6, var11, var7, var8, (short)var12, var1.b(new Object[]{var14}), (short)var13);
      this.a = var1;
   }

   public void k(Object[] var1) {
      int var10 = (Integer)var1[0];
      int var5 = (Integer)var1[1];
      float var2 = (Float)var1[2];
      float var8 = (Float)var1[3];
      float var11 = (Float)var1[4];
      long var6 = (Long)var1[5];
      float var9 = (Float)var1[6];
      float var4 = (Float)var1[7];
      float var3 = (Float)var1[8];
      long var12 = var6 ^ 63961873221965L;
      long var14 = var6 ^ 135192468535966L;

      try {
         if (this.b(new Object[]{var10, var5, var14})) {
            4337103321402656572L.I<invokedynamic>(4337103321402656572L, var6).a(var12, this);
         }

      } catch (RuntimeException var16) {
         throw var16.ã<invokedynamic>(var16, 4325295001585194990L, var6);
      }
   }

   public final boolean a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = n ^ var2;
      long var4 = var2 ^ 81418198667871L;
      return this.Ä<invokedynamic>(this, 8639511559017324280L, var2).a(new Object[]{var4});
   }

   public final String b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = n ^ var2;
      long var4 = var2 ^ 67201701946624L;
      return this.Ä<invokedynamic>(this, 655492209799569413L, var2).a(new Object[]{var4});
   }

   private final boolean b(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = n ^ 116701473039609L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var4 = var2.doFinal("\u001aëQ\u0019\u00ad\u0085ö\u0018".getBytes("ISO-8859-1"));
      String var5 = a(var4).intern();
      boolean var10001 = true;
      o = var5;
   }

   private static RuntimeException b(RuntimeException var0) {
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

   private static String WalmartSolutions() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
