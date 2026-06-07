import java.lang.invoke.MethodHandles;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_742;

public final class c2 implements bm {
   public static final c2 a = new c2();
   private static final long b = d2.a(-9211520111227067969L, -4650397541389772110L, MethodHandles.lookup().lookupClass()).a(78147860420501L);
   private static String TrilliumINC;

   private c2() {
   }

   @JvmStatic
   public static final boolean a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = b ^ var1;
      long var3 = var1 ^ 89846405158103L;
      class_638 var10000 = 6257744256503865272L.I<invokedynamic>(6257744256503865272L, var1).a(new Object[]{var3}).Ä<invokedynamic>(6257744256503865272L.I<invokedynamic>(6257744256503865272L, var1).a(new Object[]{var3}), 6276700146196076894L, var1);
      Intrinsics.checkNotNull(var10000);
      return var10000.method_18456().stream().filter(c2::a).filter(c2::b).anyMatch(c2::c);
   }

   public class_310 a(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 132448722233841L;
      return bn.a(this, var4);
   }

   private static final boolean a(class_742 var0) {
      long var1 = b ^ 59949441703497L;
      long var3 = var1 ^ 78980105856218L;
      String[] var5 = 7441669026697442806L.ã<invokedynamic>(7441669026697442806L, var1);

      boolean var10000;
      label32: {
         try {
            class_310 var10001 = 7411499319805636533L.I<invokedynamic>(7411499319805636533L, var1).a(new Object[]{var3});
            var10000 = var0.equals(var10001.Ä<invokedynamic>(var10001, 7440246770322975483L, var1));
            if (var5 != null) {
               return var10000;
            }

            if (!var10000) {
               break label32;
            }
         } catch (RuntimeException var6) {
            throw var6.ã<invokedynamic>(var6, 7426921904480287428L, var1);
         }

         var10000 = false;
         return var10000;
      }

      var10000 = true;
      return var10000;
   }

   private static final boolean b(class_742 var0) {
      // $FF: Couldn't be decompiled
   }

   private static final boolean c(class_742 var0) {
      return var0.method_29504();
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static String WalmartSolutions() {
      return "Well well well Look who is here";
   }
}
