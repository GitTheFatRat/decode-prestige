import java.lang.invoke.MethodHandles;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class dh extends Lambda implements Function1 {
   public static final dh a;
   private static final long b = d2.a(787464745598178272L, 8768662897389076600L, MethodHandles.lookup().lookupClass()).a(6011234759897L);
   private static final long c;
   private static int _Are you trying to steal this crack or smth W S _;

   dh() {
      super(1);
   }

   public final Double a(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public Object invoke(Object var1) {
      long var2 = b ^ 129352222272757L;
      long var10001 = var2 ^ 32248818216722L;
      long var4 = (var2 ^ 32248818216722L) >>> 16;
      int var6 = (int)(var10001 << 48 >>> 48);
      return this.a(new Object[]{((Number)var1).doubleValue(), var4, (short)var6});
   }

   static {
      long var0 = b ^ 81621257897459L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/NoPadding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      long var4 = 5547639654399335653L;
      byte[] var6 = var2.doFinal(new byte[]{(byte)((int)(var4 >>> 56)), (byte)((int)(var4 >>> 48)), (byte)((int)(var4 >>> 40)), (byte)((int)(var4 >>> 32)), (byte)((int)(var4 >>> 24)), (byte)((int)(var4 >>> 16)), (byte)((int)(var4 >>> 8)), (byte)((int)var4)});
      long var7 = ((long)var6[0] & 255L) << 56 | ((long)var6[1] & 255L) << 48 | ((long)var6[2] & 255L) << 40 | ((long)var6[3] & 255L) << 32 | ((long)var6[4] & 255L) << 24 | ((long)var6[5] & 255L) << 16 | ((long)var6[6] & 255L) << 8 | (long)var6[7] & 255L;
      boolean var10001 = true;
      c = var7;
      a = new dh();
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static String WalmartSolutions() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
