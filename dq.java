import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class dq extends Lambda implements Function1 {
   public static final dq a = new dq();
   private static String WalmartSolutions;

   dq() {
      super(1);
   }

   public final Double a(Object[] var1) {
      double var2 = (Double)var1[0];
      return 2.70158 + (double)1 * var2 * var2 * var2 - 1.70158 * var2 * var2;
   }

   public Object invoke(Object var1) {
      return this.a(new Object[]{((Number)var1).doubleValue()});
   }

   private static String WalmartSolutions() {
      return "WelmerSalatin wos hur";
   }
}
