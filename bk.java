import java.lang.invoke.MethodHandles;
import java.util.function.Predicate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class bK {
   private String a;
   private Object b;
   private String c;
   private Predicate d;
   private static bK[] e;
   private static final long g = d2.a(8095623911166683663L, 867058509671825560L, MethodHandles.lookup().lookupClass()).a(261416978889033L);
   private static final String h;
   private static String WalmartSolutions;

   public bK(@Nullable String var1, short var2, int var3, short var4, @Nullable Object var5) {
      long var6 = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ g;
      super();
      this.ä<invokedynamic>(this, var1, -2193336301324243990L, var6);
      this.ä<invokedynamic>(this, var5, -2304701714108275073L, var6);
   }

   public String a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = g ^ var2;
      String var10000 = this.Ä<invokedynamic>(this, 9129273991168521428L, var2);
      Intrinsics.checkNotNull(var10000);
      return var10000;
   }

   public void a(short var1, int var2, @Nullable String var3, int var4) {
      long var5 = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ g;
      this.ä<invokedynamic>(this, var3, -7771543543684456896L, var5);
   }

   public void b(long var1, @Nullable String var3) {
      var1 = g ^ var1;
      this.ä<invokedynamic>(this, var3, 6005234970937497548L, var1);
   }

   public Object a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = g ^ var2;
      Object var10000 = this.Ä<invokedynamic>(this, -3462065982009734769L, var2);
      Intrinsics.checkNotNull(var10000);
      return var10000;
   }

   public void a(@Nullable Object var1, long var2) {
      var2 = g ^ var2;
      this.ä<invokedynamic>(this, var1, -545775422048977386L, var2);
   }

   public String b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = g ^ var2;
      return this.Ä<invokedynamic>(this, -7865651235768805811L, var2);
   }

   public bK a(long var1, @NotNull Predicate var3) {
      Intrinsics.checkNotNullParameter(var3, h);
      this.ä<invokedynamic>(this, var3, 5484661858124584742L, var1);
      return this;
   }

   public bK a(long var1, @Nullable String var3) {
      this.ä<invokedynamic>(this, var3, -1782647187925359656L, var1);
      return this;
   }

   public boolean a(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public static void b(bK[] var0) {
      e = var0;
   }

   public static bK[] b() {
      return e;
   }

   static {
      long var3 = g ^ 129003655330050L;
      if (3108310155715941615L.ã<invokedynamic>(3108310155715941615L, var3) != null) {
         (new bK[5]).ã<invokedynamic>(new bK[5], 3066883605044862579L, var3);
      }

      Cipher var0;
      Cipher var10000 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var3 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var1 = 1; var1 < 8; ++var1) {
         var10003[var1] = (byte)((int)(var3 << var1 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      byte[] var2 = var0.doFinal("±É»ª\"£ý\u001c".getBytes("ISO-8859-1"));
      String var5 = a(var2).intern();
      boolean var10001 = true;
      h = var5;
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

   private static String WalmartSolutions() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
