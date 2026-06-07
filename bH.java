import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_746;
import org.jetbrains.annotations.NotNull;

public final class bh implements bm {
   public static final bh a;
   private static final long b = d2.a(4563348461560246302L, 5012896801196095829L, MethodHandles.lookup().lookupClass()).a(78155109175293L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static String TrilliumINC;

   private bh() {
   }

   public final void a(@NotNull class_3965 var1, long var2, int var4) {
      long var5 = (var2 << 32 | (long)var4 << 32 >>> 32) ^ b;
      long var7 = var5 ^ 50819689061635L;
      Intrinsics.checkNotNullParameter(var1, true.o<invokedynamic>(31114, 9091435194289787103L ^ var5));
      class_636 var10000 = this.a(new Object[]{var7}).Ä<invokedynamic>(this.a(new Object[]{var7}), -6930151588290053956L, var5);
      Intrinsics.checkNotNull(var10000);
      Object[] var10004 = new Object[]{var7};
      class_1269 var9 = var10000.method_2896(this.a(var10004).Ä<invokedynamic>(this.a(var10004), -7018727077553777886L, var5), -6963239914361217325L.I<invokedynamic>(-6963239914361217325L, var5), var1);

      try {
         if (var9.method_23665()) {
            class_746 var11 = this.a(new Object[]{var7}).Ä<invokedynamic>(this.a(new Object[]{var7}), -7018727077553777886L, var5);
            Intrinsics.checkNotNull(var11);
            var11.method_6104(-6963239914361217325L.I<invokedynamic>(-6963239914361217325L, var5));
         }

      } catch (RuntimeException var10) {
         throw var10.ã<invokedynamic>(var10, -7025437894846965444L, var5);
      }
   }

   public final void a(long var1, @NotNull class_1297 var3) {
      var1 = b ^ var1;
      long var4 = var1 ^ 34017547484949L;
      Intrinsics.checkNotNullParameter(var3, true.o<invokedynamic>(16012, 4878375814832043468L ^ var1));
      class_636 var10000 = this.a(new Object[]{var4}).Ä<invokedynamic>(this.a(new Object[]{var4}), 9062675187573086890L, var1);
      Intrinsics.checkNotNull(var10000);
      class_310 var10001 = this.a(new Object[]{var4});
      var10000.method_2918((class_1657)var10001.Ä<invokedynamic>(var10001, 8975190413240119604L, var1), var3);
      class_746 var7 = this.a(new Object[]{var4}).Ä<invokedynamic>(this.a(new Object[]{var4}), 8975190413240119604L, var1);
      Intrinsics.checkNotNull(var7);
      var7.method_6104(9028497863897480389L.I<invokedynamic>(9028497863897480389L, var1));
   }

   public final void a(@NotNull class_1268 var1, long var2) {
      var2 = b ^ var2;
      long var4 = var2 ^ 4204050368488L;
      Intrinsics.checkNotNullParameter(var1, true.o<invokedynamic>(14578, 6655167053322816333L ^ var2));
      class_636 var10000 = this.a(new Object[]{var4}).Ä<invokedynamic>(this.a(new Object[]{var4}), -4235624232677875113L, var2);
      Intrinsics.checkNotNull(var10000);
      class_310 var10001 = this.a(new Object[]{var4});
      class_1269 var6 = var10000.method_2919((class_1657)var10001.Ä<invokedynamic>(var10001, -4290992551473477175L, var2), var1);

      try {
         if (var6.method_23665()) {
            class_746 var9 = this.a(new Object[]{var4}).Ä<invokedynamic>(this.a(new Object[]{var4}), -4290992551473477175L, var2);
            Intrinsics.checkNotNull(var9);
            var9.method_6104(-4199967453804772296L.I<invokedynamic>(-4199967453804772296L, var2));
         }

      } catch (RuntimeException var7) {
         throw var7.ã<invokedynamic>(var7, -4293183208268610601L, var2);
      }
   }

   public class_310 a(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 132448722233841L;
      return bn.a(this, var4);
   }

   static {
      long var0 = b ^ 28489586128475L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = " ¦¸H\u00ad@#Âxéû\u0090FkÐ\u000b\u0010-ª®Ç6*Ð\u0095\b #\u0018â#öê\u0010\u009a\u0004\u0098©g\u001aÉKò;aË¹(\u0004\u001d";
      int var8 = " ¦¸H\u00ad@#Âxéû\u0090FkÐ\u000b\u0010-ª®Ç6*Ð\u0095\b #\u0018â#öê\u0010\u009a\u0004\u0098©g\u001aÉKò;aË¹(\u0004\u001d".length();
      char var5 = 16;
      int var4 = -1;

      while(true) {
         ++var4;
         byte[] var10 = var2.doFinal(var6.substring(var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         boolean var10001 = true;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            c = var9;
            d = new String[3];
            a = new bh();
            return;
         }

         var5 = var6.charAt(var4);
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int var1 = 0;
      int var2;
      char[] var3 = new char[var2 = var0.length];

      for(int var4 = 0; var4 < var2; ++var4) {
         int var5;
         if ((var5 = 255 & var0[var4]) < 192) {
            var3[var1++] = (char)var5;
         } else if (var5 < 224) {
            char var6 = (char)((char)(var5 & 31) << 6);
            ++var4;
            var5 = var0[var4];
            var6 = (char)(var6 | (char)(var5 & 63));
            var3[var1++] = var6;
         } else if (var4 < var2 - 2) {
            char var12 = (char)((char)(var5 & 15) << 12);
            ++var4;
            var5 = var0[var4];
            var12 = (char)(var12 | (char)(var5 & 63) << 6);
            ++var4;
            var5 = var0[var4];
            var12 = (char)(var12 | (char)(var5 & 63));
            var3[var1++] = var12;
         }
      }

      return new String(var3, 0, var1);
   }

   private static String a(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 30461;
      if (d[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = e.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("bh", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         d[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return d[var5];
   }

   private static Object a(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = a(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, new Class[]{Integer.TYPE, Long.TYPE}));
      return var7;
   }

   private static CallSite a(MethodHandles.Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, new Object[]{var0, var3, var1}), var2));
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("bh" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "WelmerSalatin wos hur";
   }
}
