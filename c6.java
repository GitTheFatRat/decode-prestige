import java.lang.invoke.MethodHandles;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class c6 extends Lambda implements Function0 {
   final d a;
   private static final long b = d2.a(2419451475985229383L, -4043144903417295217L, MethodHandles.lookup().lookupClass()).a(39119402096698L);
   private static String TrilliumINC;

   c6(d var1) {
      super(0);
      this.a = var1;
   }

   public final d a(Object[] var1) {
      int var2 = (Integer)var1[0];
      long var3 = (Long)var1[1];
      long var5 = ((long)var2 << 56 | var3 << 8 >>> 8) ^ b;
      return this.Ä<invokedynamic>(this, -2334800185125450811L, var5);
   }

   public Object invoke() {
      long var1 = b ^ 17861383640521L;
      long var10001 = var1 ^ 85009875241773L;
      int var3 = (int)((var1 ^ 85009875241773L) >>> 56);
      long var4 = var10001 << 8 >>> 8;
      return this.a(new Object[]{(byte)var3, var4});
   }

   private static String TrilliumINC() {
      return "WelmerSalatin wos hur";
   }
}
