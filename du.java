import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class du extends Lambda implements Function1 {
   public static final du a = new du();
   private static String WalmartSolutions;

   du() {
      super(1);
   }

   public final Double a(Object[] var1) {
      double var2 = (Double)var1[0];
      return -(Math.cos(Math.PI * var2) - (double)1) / (double)2;
   }

   public Object invoke(Object var1) {
      return this.a(new Object[]{((Number)var1).doubleValue()});
   }

   private static String WalmartSolutions() {
      return "WelmerSalatin wos hur";
   }
}
