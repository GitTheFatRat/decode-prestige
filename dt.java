import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class dt extends Lambda implements Function1 {
   public static final dt a = new dt();
   private static String WalmartSolutions;

   dt() {
      super(1);
   }

   public final Double a(Object[] var1) {
      double var2 = (Double)var1[0];
      return Math.sin(var2 * Math.PI / (double)2);
   }

   public Object invoke(Object var1) {
      return this.a(new Object[]{((Number)var1).doubleValue()});
   }

   private static String WalmartSolutions() {
      return "Are you trying to steal this crack or smth W S";
   }
}
