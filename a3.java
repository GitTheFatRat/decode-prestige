import java.awt.Color;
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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.class_310;
import org.jetbrains.annotations.NotNull;

public class a3 implements bm {
   private final String a;
   private final String b;
   private final bM c;
   private boolean d;
   private float e;
   private float f;
   private float g;
   private float h;
   private float i;
   private float j;
   private static final long l = d2.a(283011233260186612L, -2475797782365545458L, MethodHandles.lookup().lookupClass()).a(140871611956645L);
   private static final String[] m;
   private static final String[] n;
   private static final Map o = new HashMap(13);
   private static final long s;
   private static String TrilliumINC;

   public a3(long var1, @NotNull String var3, @NotNull String var4) {
      var1 = l ^ var1;
      long var10001 = var1 ^ 87595124678693L;
      int var5 = (int)((var1 ^ 87595124678693L) >>> 48);
      int var6 = (int)(var10001 << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      Intrinsics.checkNotNullParameter(var3, true.y<invokedynamic>(22385, 1931354629214462990L ^ var1));
      Intrinsics.checkNotNullParameter(var4, true.y<invokedynamic>(9511, 1560855447260370525L ^ var1));
      super();
      this.a = var3;
      this.b = var4;
      this.c = new bM((short)var5, true.y<invokedynamic>(21225, 7820413936544211346L ^ var1), (short)var6, false, var7);
   }

   public final String a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = l ^ var2;
      return this.Ä<invokedynamic>(this, 2860157713972447307L, var2);
   }

   public final String b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = l ^ var2;
      return this.Ä<invokedynamic>(this, 1236088450202819684L, var2);
   }

   public final float a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = l ^ var2;
      return this.Ä<invokedynamic>(this, 5886247420300403707L, var2);
   }

   public final void a(Object[] var1) {
      long var3 = (Long)var1[0];
      float var2 = (Float)var1[1];
      var3 = l ^ var3;
      this.ä<invokedynamic>(this, var2, -1409571543148978629L, var3);
   }

   public final float b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = l ^ var2;
      return this.Ä<invokedynamic>(this, 2045942628662611273L, var2);
   }

   public final void b(Object[] var1) {
      float var4 = (Float)var1[0];
      long var2 = (Long)var1[1];
      var2 = l ^ var2;
      this.ä<invokedynamic>(this, var4, 6768014597382720705L, var2);
   }

   public final float c(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = l ^ var2;
      return this.Ä<invokedynamic>(this, -5962695324721888705L, var2);
   }

   public final void c(Object[] var1) {
      float var2 = (Float)var1[0];
      long var3 = (Long)var1[1];
      var3 = l ^ var3;
      this.ä<invokedynamic>(this, var2, 1892936180328854842L, var3);
   }

   public final float d(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = l ^ var2;
      return this.Ä<invokedynamic>(this, 3520844214464744723L, var2);
   }

   public final void d(Object[] var1) {
      long var3 = (Long)var1[0];
      float var2 = (Float)var1[1];
      var3 = l ^ var3;
      this.ä<invokedynamic>(this, var2, 4317765043026265636L, var3);
   }

   public final void e(Object[] var1) {
      long var3 = (Long)var1[0];
      float var2 = (Float)var1[1];
      float var5 = (Float)var1[2];
      var3 = l ^ var3;
      this.ä<invokedynamic>(this, var2, -717346639618243520L, var3);
      this.ä<invokedynamic>(this, var5, -687089910531332261L, var3);
   }

   public final void f(Object[] var1) {
      long var2 = (Long)var1[0];
      float var4 = (Float)var1[1];
      float var5 = (Float)var1[2];
      var2 = l ^ var2;
      this.ä<invokedynamic>(this, var4, 3393593941501100135L, var2);
      this.ä<invokedynamic>(this, var5, 3355403731416650591L, var2);
   }

   public final void g(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final boolean a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = l ^ var2;
      long var4 = var2 ^ 108414076923704L;
      return (Boolean)this.Ä<invokedynamic>(this, 3637305172942104794L, var2).a(new Object[]{var4});
   }

   public void h(Object[] var1) {
      long var2 = (Long)var1[0];
   }

   public void i(Object[] var1) {
      long var2 = (Long)var1[0];
   }

   public final void a(float param1, float param2, float param3, float param4, int param5, int param6, int param7, @NotNull ArrayList param8, long param9) {
      // $FF: Couldn't be decompiled
   }

   public final void j(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void k(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = l ^ var2;
      long var4 = var2 ^ 132288531454149L;
      bD var10000 = -8708692449953091589L.I<invokedynamic>(-8708692449953091589L, var2);
      float var10001 = this.Ä<invokedynamic>(this, -8723377505834928965L, var2);
      float var10002 = this.Ä<invokedynamic>(this, -8751100775718381664L, var2);
      float var10003 = this.Ä<invokedynamic>(this, -8723377505834928965L, var2) + this.Ä<invokedynamic>(this, -8702528287965779899L, var2);
      float var10005 = this.Ä<invokedynamic>(this, -8751100775718381664L, var2) + this.Ä<invokedynamic>(this, -8740687538248107139L, var2);
      Color var6 = -8733505310877923576L.I<invokedynamic>(-8733505310877923576L, var2);
      Intrinsics.checkNotNullExpressionValue(var6, true.y<invokedynamic>(9478, 6912338203465938046L ^ var2));
      var10000.d(var10001, var10002, var4, var10003, var10005, var6);
      var10000 = -8708692449953091589L.I<invokedynamic>(-8708692449953091589L, var2);
      var10001 = this.Ä<invokedynamic>(this, -8723377505834928965L, var2);
      var10002 = this.Ä<invokedynamic>(this, -8751100775718381664L, var2);
      var10003 = this.Ä<invokedynamic>(this, -8723377505834928965L, var2) + this.Ä<invokedynamic>(this, -8702528287965779899L, var2);
      var10005 = this.Ä<invokedynamic>(this, -8751100775718381664L, var2) + this.Ä<invokedynamic>(this, -8740687538248107139L, var2);
      var6 = -8733505310877923576L.I<invokedynamic>(-8733505310877923576L, var2);
      Intrinsics.checkNotNullExpressionValue(var6, true.y<invokedynamic>(24509, 1638264727010643654L ^ var2));
      var10000.d(var10001, var10002, var4, var10003, var10005, var6);
      var10000 = -8708692449953091589L.I<invokedynamic>(-8708692449953091589L, var2);
      var10001 = this.Ä<invokedynamic>(this, -8723377505834928965L, var2);
      var10002 = this.Ä<invokedynamic>(this, -8751100775718381664L, var2);
      var10003 = this.Ä<invokedynamic>(this, -8723377505834928965L, var2) + this.Ä<invokedynamic>(this, -8702528287965779899L, var2);
      var10005 = this.Ä<invokedynamic>(this, -8751100775718381664L, var2) + this.Ä<invokedynamic>(this, -8740687538248107139L, var2);
      var6 = -8733505310877923576L.I<invokedynamic>(-8733505310877923576L, var2);
      Intrinsics.checkNotNullExpressionValue(var6, true.y<invokedynamic>(24509, 1638264727010643654L ^ var2));
      var10000.d(var10001, var10002, var4, var10003, var10005, var6);
   }

   public class_310 a(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 132448722233841L;
      return bn.a(this, var4);
   }

   static {
      long var5 = l ^ 47544047033400L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var8 = 1; var8 < 8; ++var8) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[6];
      int var12 = 0;
      String var11 = "àz5À½.\u0000B0\u008b>2üÝ\u0095r\u00101kàn:Z\u009cú\u008b\u0006\u000f\u0004ë9\u0098Q\u0010cìÇh¡\u0006\u0084úì}¤(ô\u009bÃZ\u0010\u0097\\\u0096×ü{Ã\u009d'\fkmvø\u0010R";
      int var13 = "àz5À½.\u0000B0\u008b>2üÝ\u0095r\u00101kàn:Z\u009cú\u008b\u0006\u000f\u0004ë9\u0098Q\u0010cìÇh¡\u0006\u0084úì}¤(ô\u009bÃZ\u0010\u0097\\\u0096×ü{Ã\u009d'\fkmvø\u0010R".length();
      char var10 = 16;
      int var17 = -1;

      label37:
      while(true) {
         ++var17;
         String var18 = var11.substring(var17, var17 + var10);
         byte var10001 = -1;

         while(true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = a(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     m = var14;
                     n = new String[6];
                     Cipher var0;
                     Cipher var20 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var28 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var20.init(2, var28.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 6454005655869788359L;
                     byte[] var4 = var0.doFinal(new byte[]{(byte)((int)(var2 >>> 56)), (byte)((int)(var2 >>> 48)), (byte)((int)(var2 >>> 40)), (byte)((int)(var2 >>> 32)), (byte)((int)(var2 >>> 24)), (byte)((int)(var2 >>> 16)), (byte)((int)(var2 >>> 8)), (byte)((int)var2)});
                     long var29 = ((long)var4[0] & 255L) << 56 | ((long)var4[1] & 255L) << 48 | ((long)var4[2] & 255L) << 40 | ((long)var4[3] & 255L) << 32 | ((long)var4[4] & 255L) << 24 | ((long)var4[5] & 255L) << 16 | ((long)var4[6] & 255L) << 8 | (long)var4[7] & 255L;
                     var10001 = -1;
                     s = var29;
                     return;
                  }

                  var10 = var11.charAt(var17);
                  break;
               default:
                  var14[var12++] = var26;
                  if ((var17 += var10) < var13) {
                     var10 = var11.charAt(var17);
                     continue label37;
                  }

                  var11 = "\u0096\u009fWÆÕ.lUl\u009e£s#n=\u0098 â%\u0099Ub\u009eeãëú\u0003AÈ\u0099nÓ\"\u009bT\u001a\u0093½û\u0019\u0099Ë0í\u0018íi\u008d";
                  var13 = "\u0096\u009fWÆÕ.lUl\u009e£s#n=\u0098 â%\u0099Ub\u009eeãëú\u0003AÈ\u0099nÓ\"\u009bT\u001a\u0093½û\u0019\u0099Ë0í\u0018íi\u008d".length();
                  var10 = 16;
                  var17 = -1;
            }

            ++var17;
            var18 = var11.substring(var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   private static RuntimeException b(RuntimeException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 22249;
      if (n[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = o.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("a3", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = m[var5].getBytes("ISO-8859-1");
         n[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return n[var5];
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
         throw new RuntimeException("a3" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
