import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.DefaultConstructorMarker;
import net.minecraft.class_2583;
import net.minecraft.class_5251;
import net.minecraft.class_5481;
import net.minecraft.class_742;
import org.jetbrains.annotations.NotNull;

public final class cM extends bW {
   public static final cV a;
   private static final ArrayList b;
   private static final long g = d2.a(-5087515337652451443L, -8815673739230573912L, MethodHandles.lookup().lookupClass()).a(92579366725238L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static int _WelmerSalatin wos hur _;

   public cM(byte var1, long var2) {
      long var4 = ((long)var1 << 56 | var2 << 8 >>> 8) ^ g;
      long var6 = var4 ^ 68284669703900L;
      super(true.b<invokedynamic>(21045, 2397695871426405068L ^ var4), -5846769348839675236L.I<invokedynamic>(-5846769348839675236L, var4), var6, true.b<invokedynamic>(10355, 4460057601641666703L ^ var4));
   }

   public void c(Object[] var1) {
      long var2 = (Long)var1[0];
      -7236250428107992495L.I<invokedynamic>(-7236250428107992495L, var2).clear();
   }

   public void d(Object[] var1) {
      long var2 = (Long)var1[0];
      -4962247322113608992L.I<invokedynamic>(-4962247322113608992L, var2).clear();
   }

   @aW
   public final void a(@NotNull aQ param1) {
      // $FF: Couldn't be decompiled
   }

   private static final boolean a(class_5251 param0, class_742 param1, int param2, class_2583 param3, int param4) {
      // $FF: Couldn't be decompiled
   }

   private static final boolean a(class_5481 param0, class_742 param1, int param2, class_2583 param3, int param4) {
      // $FF: Couldn't be decompiled
   }

   public static final ArrayList c(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = g ^ var1;
      return -3518756568038799640L.I<invokedynamic>(-3518756568038799640L, var1);
   }

   static {
      long var0 = g ^ 67651574856665L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[5];
      int var7 = 0;
      String var6 = "¶\u001a\u008d\u0090g-Óù¢GÊUh¦f9\u0010Æ\u008a\u0090Õè*Ë§MmÐ\u000foGÁÒ\u0010\rZ]!ç\u009f\u0097ZÍÖjó\u0013ÛÏ6";
      int var8 = "¶\u001a\u008d\u0090g-Óù¢GÊUh¦f9\u0010Æ\u008a\u0090Õè*Ë§MmÐ\u000foGÁÒ\u0010\rZ]!ç\u009f\u0097ZÍÖjó\u0013ÛÏ6".length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while(true) {
         ++var12;
         String var13 = var6.substring(var12, var12 + var5);
         byte var10001 = -1;

         while(true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = c(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     h = var9;
                     i = new String[5];
                     a = new cV((DefaultConstructorMarker)null);
                     b = new ArrayList();
                     return;
                  }

                  var5 = var6.charAt(var12);
                  break;
               default:
                  var9[var7++] = var19;
                  if ((var12 += var5) < var8) {
                     var5 = var6.charAt(var12);
                     continue label27;
                  }

                  var6 = "\u009e\u0089órQE\u0011[tÇÇ\u0081/\u0082\u0081\u00adh\n)·±\u0091\u001fúUj#\u008a\bi,åT°ïh\u0095ÄÃÀ\u0019~B8\u0014o,\u0087º\u008cÞ'Ìò\u0093S]ÿjLË\u0016ªÈ(\u009d\u0084cê;Î8\u0014°=\u001bU\u0081\u0001\u0003£Gh\u0011\u00970Á\u0007ô|\u0089\u0007=öÉçQÞ\u0015¸ÔQÆ|!³dw&\u000b×\u001a\u0005\u0094\t-WÝ.¸ï";
                  var8 = "\u009e\u0089órQE\u0011[tÇÇ\u0081/\u0082\u0081\u00adh\n)·±\u0091\u001fúUj#\u008a\bi,åT°ïh\u0095ÄÃÀ\u0019~B8\u0014o,\u0087º\u008cÞ'Ìò\u0093S]ÿjLË\u0016ªÈ(\u009d\u0084cê;Î8\u0014°=\u001bU\u0081\u0001\u0003£Gh\u0011\u00970Á\u0007ô|\u0089\u0007=öÉçQÞ\u0015¸ÔQÆ|!³dw&\u000b×\u001a\u0005\u0094\t-WÝ.¸ï".length();
                  var5 = 16;
                  var12 = -1;
            }

            ++var12;
            var13 = var6.substring(var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24312;
      if (i[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = j.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("cM", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = h[var5].getBytes("ISO-8859-1");
         i[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return i[var5];
   }

   private static Object c(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      String var7 = c(var4, var5);
      MethodHandle var8 = MethodHandles.constant(String.class, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, new Class[]{Integer.TYPE, Long.TYPE}));
      return var7;
   }

   private static CallSite c(MethodHandles.Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, new Object[]{var0, var3, var1}), var2));
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("cM" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "Are you trying to steal this crack or smth W S";
   }
}
