import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class dk extends Lambda implements Function1 {
   public static final dk a;
   private static final long b = d2.a(-8272434968727154844L, 4093715366746475852L, MethodHandles.lookup().lookupClass()).a(7441151866111L);
   private static final long c;
   private static String WalmartSolutions;

   dk() {
      super(1);
   }

   public final Double a(Object[] var1) {
      // $FF: Couldn't be decompiled
   }

   public Object invoke(Object var1) {
      long var2 = b ^ 127206298585988L;
      long var4 = var2 ^ 55940126645577L;
      return this.a(new Object[]{var4, ((Number)var1).doubleValue()});
   }

   static {
      long var0 = b ^ 116681436226619L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 2836928880848245548L;
      byte[] var6 = var2.doFinal(new byte[]{(byte)((int)(var4 >>> 56)), (byte)((int)(var4 >>> 48)), (byte)((int)(var4 >>> 40)), (byte)((int)(var4 >>> 32)), (byte)((int)(var4 >>> 24)), (byte)((int)(var4 >>> 16)), (byte)((int)(var4 >>> 8)), (byte)((int)var4)});
      long var7 = ((long)var6[0] & 255L) << 56 | ((long)var6[1] & 255L) << 48 | ((long)var6[2] & 255L) << 40 | ((long)var6[3] & 255L) << 32 | ((long)var6[4] & 255L) << 24 | ((long)var6[5] & 255L) << 16 | ((long)var6[6] & 255L) << 8 | (long)var6[7] & 255L;
      boolean var10001 = true;
      c = var7;
      a = new dk();
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static String WalmartSolutions() {
      return "WelmerSalatin wos hur";
   }
}
