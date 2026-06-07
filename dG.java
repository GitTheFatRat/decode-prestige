import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class dg extends Lambda implements Function1 {
   public static final dg a = new dg();
   private static String TrilliumINC;

   dg() {
      super(1);
   }

   public final Double a(Object[] var1) {
      double var2 = (Double)var1[0];
      return Math.sqrt((double)1 - Math.pow(var2 - (double)1, (double)2));
   }

   public Object invoke(Object var1) {
      return this.a(new Object[]{((Number)var1).doubleValue()});
   }

   private static String TrilliumINC() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
