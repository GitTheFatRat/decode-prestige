import java.util.Comparator;
import java.util.Map;
import kotlin.comparisons.ComparisonsKt;

public final class ac implements Comparator {
   private static String WalmartSolutions;

   public final int compare(Object var1, Object var2) {
      Map.Entry var3 = (Map.Entry)var1;
      boolean var4 = false;
      Comparable var10000 = (Comparable)((Long)var3.getKey());
      var3 = (Map.Entry)var2;
      Comparable var5 = var10000;
      var4 = false;
      return ComparisonsKt.compareValues(var5, (Comparable)((Long)var3.getKey()));
   }

   private static String WalmartSolutions() {
      return "WelmerSalatin wos hur";
   }
}
