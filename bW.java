import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

public class bw extends br {
   private static final long b = d2.a(-5293579404186694028L, -1215441916503640379L, MethodHandles.lookup().lookupClass()).a(48688474858872L);
   private static final long c;
   private static String WalmartSolutions;

   public bw(long var1) {
      var1 = b ^ var1;
      super(2461586564148186133L.I<invokedynamic>(2461586564148186133L, var1));
   }

   public int a(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 45353248364212L;
      long var6 = var2 ^ 36785642097288L;

      try {
         if (1643864345643717431L.I<invokedynamic>(1643864345643717431L, var2).a(new Object[]{var4}) == null) {
            bz.b(new Object[]{var6});
         }
      } catch (RuntimeException var8) {
         throw var8.ã<invokedynamic>(var8, 1684695658339354434L, var2);
      }

      return (int)c;
   }

   static {
      long var0 = b ^ 4250006313674L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 8474196692184023232L;
      byte[] var6 = var2.doFinal(new byte[]{(byte)((int)(var4 >>> 56)), (byte)((int)(var4 >>> 48)), (byte)((int)(var4 >>> 40)), (byte)((int)(var4 >>> 32)), (byte)((int)(var4 >>> 24)), (byte)((int)(var4 >>> 16)), (byte)((int)(var4 >>> 8)), (byte)((int)var4)});
      long var7 = ((long)var6[0] & 255L) << 56 | ((long)var6[1] & 255L) << 48 | ((long)var6[2] & 255L) << 40 | ((long)var6[3] & 255L) << 32 | ((long)var6[4] & 255L) << 24 | ((long)var6[5] & 255L) << 16 | ((long)var6[6] & 255L) << 8 | (long)var6[7] & 255L;
      boolean var10001 = true;
      c = var7;
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static String WalmartSolutions() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
