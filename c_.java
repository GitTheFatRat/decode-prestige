import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class c_ extends Lambda implements Function1 {
   public static final c_ a = new c_();
   private static String WalmartSolutions;

   c_() {
      super(1);
   }

   public final Double a(Object[] var1) {
      double var2 = (Double)var1[0];
      return var2 * var2 * var2 * var2;
   }

   public Object invoke(Object var1) {
      return this.a(new Object[]{((Number)var1).doubleValue()});
   }

   private static String WalmartSolutions() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
