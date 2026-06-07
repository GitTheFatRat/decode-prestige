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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

public class i {
   private final Function0 a;
   private final boolean b;
   private final Function0 c;
   private long d;
   private boolean e;
   private static final long f = d2.a(8139330694184492895L, 2761497195086693022L, MethodHandles.lookup().lookupClass()).a(129834746085073L);
   private static final String[] g;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static String WalmartSolutions;

   public i(@NotNull Function0 var1, long var2, boolean var4, @NotNull Function0 var5) {
      var2 = f ^ var2;
      Intrinsics.checkNotNullParameter(var1, true.h<invokedynamic>(5811, 8920573029837038064L ^ var2));
      Intrinsics.checkNotNullParameter(var5, true.h<invokedynamic>(30035, 1948522889166815762L ^ var2));
      super();
      this.a = var1;
      this.b = var4;
      this.c = var5;
      this.ä<invokedynamic>(this, this.Ä<invokedynamic>(this, 7022362559436350618L, var2), 7018167421330545431L, var2);
   }

   public final Function0 a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = f ^ var2;
      return this.Ä<invokedynamic>(this, 1615193986952832789L, var2);
   }

   public final boolean a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = f ^ var2;
      return this.Ä<invokedynamic>(this, 1111854359364602496L, var2);
   }

   public final Function0 b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = f ^ var2;
      return this.Ä<invokedynamic>(this, -3438213131392465395L, var2);
   }

   public final boolean b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = f ^ var2;
      return this.Ä<invokedynamic>(this, 457880368576085032L, var2);
   }

   public final void a(Object[] var1) {
      long var2 = (Long)var1[0];
      boolean var4 = (Boolean)var1[1];
      var2 = f ^ var2;
      long var5 = var2 ^ 32632923986105L;

      i var10000;
      long var10001;
      label17: {
         try {
            var10000 = this;
            if (!var4) {
               var10001 = System.currentTimeMillis() - (long)(((double)1 - this.a(new Object[]{var5})) * (double)((long)((Number)this.Ä<invokedynamic>(this, 6607142617824422606L, var2).invoke()).floatValue()));
               break label17;
            }
         } catch (RuntimeException var7) {
            throw var7.ã<invokedynamic>(var7, 6602641614488724294L, var2);
         }

         var10001 = System.currentTimeMillis() - (long)(this.a(new Object[]{var5}) * (double)((long)((Number)this.Ä<invokedynamic>(this, 6607142617824422606L, var2).invoke()).floatValue()));
      }

      var10000.ä<invokedynamic>(var10000, var10001, 6609845874544570651L, var2);
      this.ä<invokedynamic>(this, var4, 6494648699197874259L, var2);
   }

   public i(float var1, boolean var2, @NotNull d var3, long var4) {
      var4 = f ^ var4;
      long var6 = var4 ^ 64853694648433L;
      Intrinsics.checkNotNullParameter(var3, true.h<invokedynamic>(30035, 1948626186847579450L ^ var4));
      this(new c4(var1), var6, var2, new c5(var3));
   }

   public i(@NotNull Function0 var1, boolean var2, @NotNull d var3, long var4) {
      var4 = f ^ var4;
      long var6 = var4 ^ 129819471677209L;
      Intrinsics.checkNotNullParameter(var1, true.h<invokedynamic>(24225, 1716285615245250979L ^ var4));
      Intrinsics.checkNotNullParameter(var3, true.h<invokedynamic>(7530, 7643062618285380202L ^ var4));
      this(var1, var6, var2, new c6(var3));
   }

   public i(float var1, long var2, boolean var4, @NotNull Function0 var5) {
      var2 = f ^ var2;
      long var6 = var2 ^ 110909931784849L;
      Intrinsics.checkNotNullParameter(var5, true.h<invokedynamic>(30035, 1948571091851704282L ^ var2));
      this(new c7(var1), var6, var4, var5);
   }

   public float a(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = f ^ var2;
      long var4 = var2 ^ 76414175827704L;
      long var6 = var2 ^ 166260388120L;

      i var10000;
      long var10001;
      label17: {
         try {
            this.a(new Object[]{var4, this.Ä<invokedynamic>(this, -895857331525159297L, var2)});
            var10000 = this;
            if (this.Ä<invokedynamic>(this, -895857331525159297L, var2)) {
               var10001 = System.currentTimeMillis() - (long)(((double)1 - this.a(new Object[]{var6})) * (double)((long)((Number)this.Ä<invokedynamic>(this, -1004209536783400081L, var2).invoke()).floatValue()));
               break label17;
            }
         } catch (RuntimeException var8) {
            throw var8.ã<invokedynamic>(var8, -1008711639631115545L, var2);
         }

         var10001 = System.currentTimeMillis() - (long)(this.a(new Object[]{var6}) * (double)((long)((Number)this.Ä<invokedynamic>(this, -1004209536783400081L, var2).invoke()).floatValue()));
      }

      var10000.ä<invokedynamic>(var10000, var10001, -1000926914879366982L, var2);
   }

   private final double a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = f ^ var2;
      String[] var4 = 4464270806975819588L.ã<invokedynamic>(4464270806975819588L, var2);

      byte var10000;
      label32: {
         label22: {
            try {
               var10000 = this.Ä<invokedynamic>(this, 4450090578848122803L, var2);
               if (var4 != null) {
                  break label32;
               }

               if (var10000 != 0) {
                  break label22;
               }
            } catch (RuntimeException var5) {
               throw var5.ã<invokedynamic>(var5, 4341767775717786790L, var2);
            }

            var10000 = 1;
            break label32;
         }

         var7 = RangesKt.coerceIn(((double)System.currentTimeMillis() - (double)this.Ä<invokedynamic>(this, 4348971546214471419L, var2)) / (double)((Number)this.Ä<invokedynamic>(this, 4346268779054796078L, var2).invoke()).floatValue(), (double)0.0F, (double)1.0F);
         return var7;
      }

      var7 = RangesKt.coerceIn((double)var10000 - ((double)System.currentTimeMillis() - (double)this.Ä<invokedynamic>(this, 4348971546214471419L, var2)) / (double)((Number)this.Ä<invokedynamic>(this, 4346268779054796078L, var2).invoke()).floatValue(), (double)0.0F, (double)1.0F);
      return var7;
   }

   static {
      long var0 = f ^ 127845891074045L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "\u0085=DH÷ZFÉ?·\u0095`3\u007f5õ\u0010Ao¯é¨\u009bÜl\b+\u0091\nEÊ¯é";
      int var8 = "\u0085=DH÷ZFÉ?·\u0095`3\u007f5õ\u0010Ao¯é¨\u009bÜl\b+\u0091\nEÊ¯é".length();
      char var5 = 16;
      int var12 = -1;

      label27:
      while(true) {
         ++var12;
         String var13 = var6.substring(var12, var12 + var5);
         byte var10001 = -1;

         while(true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     g = var9;
                     h = new String[4];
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

                  var6 = "\u0088yC\u001c\u000b\u000f<ç¿4\f}:s\u0002\t\u0010j«<\u0006Ð¨$ób¬Éñfl×½";
                  var8 = "\u0088yC\u001c\u000b\u000f<ç¿4\f}:s\u0002\t\u0010j«<\u0006Ð¨$ób¬Éñfl×½".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5925;
      if (h[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = i.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("i", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = g[var5].getBytes("ISO-8859-1");
         h[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return h[var5];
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
         throw new RuntimeException("i" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
