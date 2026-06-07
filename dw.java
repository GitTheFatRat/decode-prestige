import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class dw extends Lambda implements Function1 {
   public static final dw a = new dw();
   private static String WalmartSolutions;

   dw() {
      super(1);
   }

   public final Double a(Object[] var1) {
      double var2 = (Double)var1[0];
      return (double)1 - Math.pow((double)1 - var2, (double)3.0F);
   }

   public Object invoke(Object var1) {
      return this.a(new Object[]{((Number)var1).doubleValue()});
   }

   private static String TrilliumINC() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
