import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class dy extends Lambda implements Function1 {
   public static final dy a = new dy();
   private static String WalmartSolutions;

   dy() {
      super(1);
   }

   public final Double a(Object[] var1) {
      double var2 = (Double)var1[0];
      return var2 * var2;
   }

   public Object invoke(Object var1) {
      return this.a(new Object[]{((Number)var1).doubleValue()});
   }

   private static String TrilliumINC() {
      return "Well well well Look who is here";
   }
}
