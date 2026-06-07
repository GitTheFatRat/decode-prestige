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
import org.jetbrains.annotations.NotNull;
import org.lwjgl.glfw.GLFW;

public final class b2 extends bW {
   private final bR a;
   private int b;
   private static final long g = d2.a(-3210726943138885109L, 8798177955401410352L, MethodHandles.lookup().lookupClass()).a(280946452152578L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long k;
   private static int _Are you trying to steal this crack or smth W S _;

   public b2(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 90792511343128L;
      long var5 = var1 ^ 54556266520258L;
      super(true.x<invokedynamic>(11779, 7954866132466162964L ^ var1), -7791704446778056568L.I<invokedynamic>(-7791704446778056568L, var1), var3, true.x<invokedynamic>(24756, 6924356591640384421L ^ var1));
      String var10002 = 32004.x<invokedynamic>(32004, 4400022601190510096L ^ var1);
      String var10004 = 20929.x<invokedynamic>(20929, 8528839189314478807L ^ var1);
      String[] var7 = new String[]{true.x<invokedynamic>(8119, 1407134735515741351L ^ var1), true.x<invokedynamic>(17508, 2816620348230907772L ^ var1), true.x<invokedynamic>(8416, 6724319222516110325L ^ var1), true.x<invokedynamic>(4782, 3952167354318315965L ^ var1), true.x<invokedynamic>(31097, 289110286095452779L ^ var1)};
      this.a = this.a(var10002, var5, var10004, var7);
      this.ä<invokedynamic>(this, (int)k, -7906755297816630250L, var1);
   }

   @aW
   public final void a(@NotNull aF var1) {
      long var2 = g ^ 121876839130669L;
      long var4 = var2 ^ 102483003268879L;
      long var6 = var2 ^ 49408341917703L;
      Intrinsics.checkNotNullParameter(var1, true.x<invokedynamic>(2226, 1258526948794840266L ^ var2));
      GLFW.glfwSetWindowSize(this.a(new Object[]{var4}).method_22683().method_4490(), Integer.parseInt((String)this.Ä<invokedynamic>(this, 6706693246132441639L, var2).a(new Object[]{var6})), this.a(new Object[]{var4}).method_22683().method_4507());
   }

   public void c(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 118137019603001L;
      this.ä<invokedynamic>(this, this.a(new Object[]{var4}).method_22683().method_4480(), -7344593748144118719L, var2);
   }

   public void d(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 81057844344968L;
      GLFW.glfwSetWindowSize(this.a(new Object[]{var4}).method_22683().method_4490(), this.Ä<invokedynamic>(this, -4997904668626352912L, var2), this.a(new Object[]{var4}).method_22683().method_4507());
   }

   static {
      long var5 = g ^ 9085899802952L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var8 = 1; var8 < 8; ++var8) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[10];
      int var12 = 0;
      String var11 = "!ÞqïmE@ó\u0006+sLð\u0096y\u000e@Iîqø,6\u0092 \u0003\u0095\\VæµBl\u0086¼\u0016åòCþIÿ¼\u0090.Ïz\u0081\b\u0086ÌÈÒ·T¢\u0087\u007fXK>È}ð)É±»Äì{}tD!\u0081\u0015\u0092ÁÞ´\u0010\u0097ø\u0086Æ\u0093%L¬ÖÇ\u000fó\u00ad#\u00029\u0010ÍÀëñ¿ÊéÇqµ\u0016µ\u0011\u009bÈ\"\u0010ª\u0082\u009a\u0016û\u0007_\u0010\u0094\f\u0016Q\u0019\fµ0\u0010G¼\u0000JA\u0003\u009clµ\u009fB\u0006Ë\u000f\u0081þ\u0010¼~¨\u0010\u0099ö«\r\u009b3\u009eo¾À\u0004\u008c ÁF\u008f\u0011û+£\u009b\u0001%@øÞ%\u008fZß×Èy·p²öêq\u0002áÝ_&ð";
      int var13 = "!ÞqïmE@ó\u0006+sLð\u0096y\u000e@Iîqø,6\u0092 \u0003\u0095\\VæµBl\u0086¼\u0016åòCþIÿ¼\u0090.Ïz\u0081\b\u0086ÌÈÒ·T¢\u0087\u007fXK>È}ð)É±»Äì{}tD!\u0081\u0015\u0092ÁÞ´\u0010\u0097ø\u0086Æ\u0093%L¬ÖÇ\u000fó\u00ad#\u00029\u0010ÍÀëñ¿ÊéÇqµ\u0016µ\u0011\u009bÈ\"\u0010ª\u0082\u009a\u0016û\u0007_\u0010\u0094\f\u0016Q\u0019\fµ0\u0010G¼\u0000JA\u0003\u009clµ\u009fB\u0006Ë\u000f\u0081þ\u0010¼~¨\u0010\u0099ö«\r\u009b3\u009eo¾À\u0004\u008c ÁF\u008f\u0011û+£\u009b\u0001%@øÞ%\u008fZß×Èy·p²öêq\u0002áÝ_&ð".length();
      char var10 = 16;
      int var17 = -1;

      label37:
      while(true) {
         ++var17;
         String var18 = var11.substring(var17, var17 + var10);
         byte var10001 = -1;

         while(true) {
            byte[] var15 = var7.doFinal(var18.getBytes("ISO-8859-1"));
            String var26 = c(var15).intern();
            switch (var10001) {
               case 0:
                  var14[var12++] = var26;
                  if ((var17 += var10) >= var13) {
                     h = var14;
                     i = new String[10];
                     Cipher var0;
                     Cipher var20 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var28 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var20.init(2, var28.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -3413504467947297304L;
                     byte[] var4 = var0.doFinal(new byte[]{(byte)((int)(var2 >>> 56)), (byte)((int)(var2 >>> 48)), (byte)((int)(var2 >>> 40)), (byte)((int)(var2 >>> 32)), (byte)((int)(var2 >>> 24)), (byte)((int)(var2 >>> 16)), (byte)((int)(var2 >>> 8)), (byte)((int)var2)});
                     long var29 = ((long)var4[0] & 255L) << 56 | ((long)var4[1] & 255L) << 48 | ((long)var4[2] & 255L) << 40 | ((long)var4[3] & 255L) << 32 | ((long)var4[4] & 255L) << 24 | ((long)var4[5] & 255L) << 16 | ((long)var4[6] & 255L) << 8 | (long)var4[7] & 255L;
                     var10001 = -1;
                     k = var29;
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

                  var11 = "T\"+÷ÙÂ ?5\u0094 E\u0091\u0099\u008e\u001b\u0010ñC\u0004O\u0018@4\u001e\u0014\u0096C¬\u0099¦\u0000ë";
                  var13 = "T\"+÷ÙÂ ?5\u0094 E\u0091\u0099\u008e\u001b\u0010ñC\u0004O\u0018@4\u001e\u0014\u0096C¬\u0099¦\u0000ë".length();
                  var10 = 16;
                  var17 = -1;
            }

            ++var17;
            var18 = var11.substring(var17, var17 + var10);
            var10001 = 0;
         }
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 25044;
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
            throw new RuntimeException("b2", var10);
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
         throw new RuntimeException("b2" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
