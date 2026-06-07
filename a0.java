import java.awt.Color;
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
import net.minecraft.class_1041;
import net.minecraft.class_276;
import net.minecraft.class_284;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_6367;
import org.lwjgl.opengl.GL30;

public class a0 extends aZ {
   private class_284 a;
   private class_284 b;
   private class_284 c;
   private class_284 d;
   private class_284 e;
   private class_284 f;
   private class_284 g;
   private class_284 h;
   private class_276 i;
   private static final long k = d2.a(2920640263460548493L, -31893036763954993L, MethodHandles.lookup().lookupClass()).a(2605078005325L);
   private static final String[] m;
   private static final String[] n;
   private static final Map o = new HashMap(13);
   private static final long[] p;
   private static final Integer[] q;
   private static final Map r;
   private static String TrilliumINC;

   public a0(long var1) {
      var1 = k ^ var1;
      long var3 = var1 ^ 118222834630304L;
      long var10001 = var1 ^ 67948021199187L;
      int var5 = (int)((var1 ^ 67948021199187L) >>> 32);
      int var6 = (int)(var10001 << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      long var8 = var1 ^ 89721533298237L;
      super(new class_2960(true.b<invokedynamic>(28856, 331804346512445246L ^ var1), true.b<invokedynamic>(19346, 3736938721065219089L ^ var1)), var3, 4702226313913470600L.I<invokedynamic>(4702226313913470600L, var1));
      4662723259389396306L.I<invokedynamic>(4662723259389396306L, var1).a(new Object[]{var8}).a(var5, (char)var6, this, var7);
   }

   @aW
   public void d(Object[] var1) {
      aL var2 = (aL)var1[0];
      long var3 = k ^ 37993308797076L;
      long var5 = var3 ^ 41684993425076L;
      String[] var7 = 8983292819138407963L.ã<invokedynamic>(8983292819138407963L, var3);

      class_276 var10000;
      label22: {
         try {
            var10000 = this.Ä<invokedynamic>(this, 8990249009081197940L, var3);
            if (var7 != null) {
               break label22;
            }

            if (var10000 == null) {
               return;
            }
         } catch (RuntimeException var8) {
            throw var8.ã<invokedynamic>(var8, 9075837243888655240L, var3);
         }

         var10000 = this.Ä<invokedynamic>(this, 8990249009081197940L, var3);
      }

      var10000.method_1234(var2.a(new Object[]{var5}).method_4489(), var2.a(new Object[]{var5}).method_4506(), 9012313675297618214L.I<invokedynamic>(9012313675297618214L, var3));
   }

   public void e(Object[] var1) {
      float var6 = (Float)var1[0];
      float var7 = (Float)var1[1];
      long var3 = (Long)var1[2];
      float var12 = (Float)var1[3];
      float var10 = (Float)var1[4];
      float var11 = (Float)var1[5];
      float var5 = (Float)var1[6];
      Color var13 = (Color)var1[7];
      Color var8 = (Color)var1[8];
      Color var2 = (Color)var1[9];
      Color var9 = (Color)var1[10];
      var3 = k ^ var3;
      this.Ä<invokedynamic>(this, 1193802984731839647L, var3).method_1251(var11 * 2.0F);
      this.Ä<invokedynamic>(this, 1228627325796988861L, var3).method_1255(var12 * 2.0F, var10 * 2.0F);
      this.Ä<invokedynamic>(this, 1232670104287846224L, var3).method_1251(var5);
      this.Ä<invokedynamic>(this, 1216683567635489124L, var3).method_1255(var6 * 2.0F, -var7 * 2.0F + (float)(class_310.method_1551().method_22683().method_4502() * 2) - var10 * 2.0F);
      this.Ä<invokedynamic>(this, 1225271688833346715L, var3).method_35657((float)var13.getRed() / 255.0F, (float)var13.getGreen() / 255.0F, (float)var13.getBlue() / 255.0F, (float)var13.getAlpha() / 255.0F);
      this.Ä<invokedynamic>(this, 1207092160042649332L, var3).method_35657((float)var8.getRed() / 255.0F, (float)var8.getGreen() / 255.0F, (float)var8.getBlue() / 255.0F, (float)var8.getAlpha() / 255.0F);
      this.Ä<invokedynamic>(this, 1256168013035901146L, var3).method_35657((float)var2.getRed() / 255.0F, (float)var2.getGreen() / 255.0F, (float)var2.getBlue() / 255.0F, (float)var2.getAlpha() / 255.0F);
      this.Ä<invokedynamic>(this, 1220072013498819190L, var3).method_35657((float)var9.getRed() / 255.0F, (float)var9.getGreen() / 255.0F, (float)var9.getBlue() / 255.0F, (float)var9.getAlpha() / 255.0F);
   }

   public void a(Object[] var1) {
      int var2 = (Integer)var1[0];
      int var3 = (Integer)var1[1];
      int var4 = (Integer)var1[2];
      long var5 = (long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48;
      long var10001 = var5 ^ 0L;
      int var7 = (int)((var5 ^ 0L) >>> 32);
      int var8 = (int)(var10001 << 32 >>> 48);
      int var9 = (int)(var10001 << 48 >>> 48);
      class_276 var10 = class_310.method_1551().method_1522();
      this.Ä<invokedynamic>(this, -1958275017192882843L, var5).method_1235(false);
      GL30.glBindFramebuffer(true.d<invokedynamic>(32551, 1626411281033411985L ^ var5), var10.Ä<invokedynamic>(var10, -1977919469527905720L, var5));
      GL30.glBlitFramebuffer(0, 0, var10.Ä<invokedynamic>(var10, -1958974837639246561L, var5), var10.Ä<invokedynamic>(var10, -1969235866187974788L, var5), 0, 0, var10.Ä<invokedynamic>(var10, -1958974837639246561L, var5), var10.Ä<invokedynamic>(var10, -1969235866187974788L, var5), true.d<invokedynamic>(25845, 6332543908557694530L ^ var5), true.d<invokedynamic>(11536, 2182073359333093285L ^ var5));
      var10.method_1235(false);
      super.a(new Object[]{var7, (char)var8, (short)var9});
   }

   protected void b(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 81925531550621L;
      this.ä<invokedynamic>(this, this.a((Object[])(new Object[]{var4, true.b<invokedynamic>(18895, 3031879714527392235L ^ var2)})), -4084887806453652994L, var2);
      this.ä<invokedynamic>(this, this.a((Object[])(new Object[]{var4, true.b<invokedynamic>(8468, 2175359713528371509L ^ var2)})), -4133775146248751321L, var2);
      this.ä<invokedynamic>(this, this.a((Object[])(new Object[]{var4, true.b<invokedynamic>(28433, 2219338936536209207L ^ var2)})), -4082455028124301037L, var2);
      this.ä<invokedynamic>(this, this.a((Object[])(new Object[]{var4, true.b<invokedynamic>(449, 843113818816379362L ^ var2)})), -4120130273381131556L, var2);
      this.ä<invokedynamic>(this, this.a((Object[])(new Object[]{var4, true.b<invokedynamic>(32000, 2720363492195271973L ^ var2)})), -4088586497614677288L, var2);
      this.ä<invokedynamic>(this, this.a((Object[])(new Object[]{var4, true.b<invokedynamic>(9068, 7109100182248414019L ^ var2)})), -4142443278061104969L, var2);
      this.ä<invokedynamic>(this, this.a((Object[])(new Object[]{var4, true.b<invokedynamic>(4086, 7969598956864960472L ^ var2)})), -4094431756088752487L, var2);
      this.ä<invokedynamic>(this, this.a((Object[])(new Object[]{var4, true.b<invokedynamic>(21799, 7071545885965200647L ^ var2)})), -4130373506782661579L, var2);
      class_1041 var6 = class_310.method_1551().method_22683();
      this.ä<invokedynamic>(this, new class_6367(var6.method_4489(), var6.method_4506(), false, -4142335198576917833L.I<invokedynamic>(-4142335198576917833L, var2)), -4084038858802716955L, var2);
   }

   static {
      long var11 = k ^ 53681591694351L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var14 = 1; var14 < 8; ++var14) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[10];
      int var18 = 0;
      String var17 = "nv/·_RÏ\u0087Å³N\u0093)p\u0016q£xÐè \u0010\u001b1\u0003Õ^\u0087I\u009f¥é «\u001f]\u0083\u0018´h\u009f.³\u0004WÏ2\u0099/ûã-hÍíQÞ\u008cpt\u009cfE_&\u0010¡\u0081¡©¤¸ùö©@óU\u0019Q_:\u0010µ¦\u0016\u0004ôÏ´þí\u0018À\u000et\r\nù\u0010îEJÈp\u00ad¼\u0000}\u001aÕK\u0080É\u008eÅ .\r0Ä4ca\n\\S¦\u0002;\u001dû\u0099\u0088æª\u0017«Xñ\u009b;BfçÊhÖe\u0018\u0016º_#,fÜÏ£\u0098\u0084\u001a\u0087bû\u009b>ñFH¡0\u0001\u0095\u0010í¥&ëá \u0004Ã]ÛvÐ¬\u0080\u008d©";
      int var19 = "nv/·_RÏ\u0087Å³N\u0093)p\u0016q£xÐè \u0010\u001b1\u0003Õ^\u0087I\u009f¥é «\u001f]\u0083\u0018´h\u009f.³\u0004WÏ2\u0099/ûã-hÍíQÞ\u008cpt\u009cfE_&\u0010¡\u0081¡©¤¸ùö©@óU\u0019Q_:\u0010µ¦\u0016\u0004ôÏ´þí\u0018À\u000et\r\nù\u0010îEJÈp\u00ad¼\u0000}\u001aÕK\u0080É\u008eÅ .\r0Ä4ca\n\\S¦\u0002;\u001dû\u0099\u0088æª\u0017«Xñ\u009b;BfçÊhÖe\u0018\u0016º_#,fÜÏ£\u0098\u0084\u001a\u0087bû\u009b>ñFH¡0\u0001\u0095\u0010í¥&ëá \u0004Ã]ÛvÐ¬\u0080\u008d©".length();
      char var16 = ' ';
      int var23 = -1;

      label45:
      while(true) {
         ++var23;
         String var24 = var17.substring(var23, var23 + var16);
         int var10001 = -1;

         while(true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     m = var20;
                     n = new String[10];
                     r = new HashMap(13);
                     Cipher var0;
                     Cipher var26 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var35 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var26.init(2, var35.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[3];
                     int var3 = 0;
                     String var4 = "¯\u0011\u001aéÌËÒµØ \u008bú\u008a£`õÿ\u0080\u0003ÿF7ÔÅ";
                     int var5 = "¯\u0011\u001aéÌËÒµØ \u008bú\u008a£`õÿ\u0080\u0003ÿF7ÔÅ".length();
                     int var2 = 0;

                     do {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        var10001 = var3++;
                        long var8 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        byte[] var10 = var0.doFinal(new byte[]{(byte)((int)(var8 >>> 56)), (byte)((int)(var8 >>> 48)), (byte)((int)(var8 >>> 40)), (byte)((int)(var8 >>> 32)), (byte)((int)(var8 >>> 24)), (byte)((int)(var8 >>> 16)), (byte)((int)(var8 >>> 8)), (byte)((int)var8)});
                        long var10004 = ((long)var10[0] & 255L) << 56 | ((long)var10[1] & 255L) << 48 | ((long)var10[2] & 255L) << 40 | ((long)var10[3] & 255L) << 32 | ((long)var10[4] & 255L) << 24 | ((long)var10[5] & 255L) << 16 | ((long)var10[6] & 255L) << 8 | (long)var10[7] & 255L;
                        boolean var38 = true;
                        var6[var10001] = var10004;
                     } while(var2 < var5);

                     p = var6;
                     q = new Integer[3];
                     return;
                  }

                  var16 = var17.charAt(var23);
                  break;
               default:
                  var20[var18++] = var33;
                  if ((var23 += var16) < var19) {
                     var16 = var17.charAt(var23);
                     continue label45;
                  }

                  var17 = "/Jßª¬ÞÎ\u0000\u008a§bõp\u0098Ùr\u0010ÛäÂè¹Õ\u0012¸SÛ1¿²¥\u0015p";
                  var19 = "/Jßª¬ÞÎ\u0000\u008a§bõp\u0098Ùr\u0010ÛäÂè¹Õ\u0012¸SÛ1¿²¥\u0015p".length();
                  var16 = 16;
                  var23 = -1;
            }

            ++var23;
            var24 = var17.substring(var23, var23 + var16);
            var10001 = 0;
         }
      }
   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 15915;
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
            throw new RuntimeException("a0", var10);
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
         n[var5] = b(((Cipher)var4[0]).doFinal(var9));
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
         throw new RuntimeException("a0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 10043;
      if (q[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = p[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = r.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("a0", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         q[var3] = var15;
      }

      return q[var3];
   }

   private static int b(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = b(var4, var5);
      MethodHandle var8 = MethodHandles.constant(Integer.TYPE, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, new Class[]{Integer.TYPE, Long.TYPE}));
      return var7;
   }

   private static CallSite b(MethodHandles.Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, new Object[]{var0, var3, var1}), var2));
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("a0" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Well well well Look who is here";
   }
}
