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
import net.minecraft.class_746;
import org.jetbrains.annotations.NotNull;

public final class b9 extends bW {
   private final bR a;
   private final bO b;
   private final bO c;
   private final cZ d;
   private static final long g = d2.a(1974509974704193782L, 7946693017126707800L, MethodHandles.lookup().lookupClass()).a(139323161149534L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long k;
   private static String TrilliumINC;

   public b9(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 70603732090318L;
      long var5 = var1 ^ 105290664447054L;
      long var7 = var1 ^ 44889613241170L;
      long var10001 = var1 ^ 134796830110273L;
      int var9 = (int)((var1 ^ 134796830110273L) >>> 48);
      int var10 = (int)(var10001 << 16 >>> 48);
      int var11 = (int)(var10001 << 32 >>> 32);
      var10001 = var1 ^ 101880843928918L;
      long var12 = (var1 ^ 101880843928918L) >>> 16;
      int var14 = (int)(var10001 << 48 >>> 48);
      var10001 = var1 ^ 96842053400366L;
      int var15 = (int)((var1 ^ 96842053400366L) >>> 56);
      long var16 = var10001 << 8 >>> 8;
      long var18 = var1 ^ 38739260680468L;
      super(true.n<invokedynamic>(16510, 5264218592895434975L ^ var1), 7335911263486157198L.I<invokedynamic>(7335911263486157198L, var1), var3, true.n<invokedynamic>(22612, 1408714170274158843L ^ var1));
      String var10002 = 6256.n<invokedynamic>(6256, 3356936052629133527L ^ var1);
      String var10004 = 27513.n<invokedynamic>(27513, 539861155776441297L ^ var1);
      String[] var20 = new String[]{true.n<invokedynamic>(27513, 539861155776441297L ^ var1), true.n<invokedynamic>(24812, 3323252545697718345L ^ var1)};
      this.a = this.a(var10002, var18, var10004, var20).a(var7, true.n<invokedynamic>(32490, 151284852950187592L ^ var1));
      this.b = this.a((byte)var15, var16, true.n<invokedynamic>(17317, 3126472156970320643L ^ var1), 10.0F, 0.1F, 20.0F).a((short)var9, (short)var10, var11, true.n<invokedynamic>(6507, 4819435244575611343L ^ var1)).a(var12, b9::a, (char)var14);
      this.c = this.a((byte)var15, var16, true.n<invokedynamic>(32461, 1437169567541083748L ^ var1), 70.0F, 50.0F, 90.0F).a((short)var9, (short)var10, var11, true.n<invokedynamic>(2734, 5886633679920515588L ^ var1));
      this.d = new cZ(var5);
   }

   @aW
   public final void a(@NotNull aQ param1) {
      // $FF: Couldn't be decompiled
   }

   private static final boolean a(b9 var0, Float var1) {
      long var2 = g ^ 111721121112399L;
      long var4 = var2 ^ 78736753141947L;
      Intrinsics.checkNotNullParameter(var0, true.n<invokedynamic>(5722, 7578868224799540991L ^ var2));
      Intrinsics.checkNotNullParameter(var1, true.n<invokedynamic>(32002, 4645719024586747298L ^ var2));
      return Intrinsics.areEqual(var0.Ä<invokedynamic>(var0, -5460373408641475612L, var2).a(new Object[]{var4}), true.n<invokedynamic>(7518, 5750837038440779256L ^ var2));
   }

   private static final void a(b9 var0) {
      long var1 = g ^ 102070758511388L;
      long var3 = var1 ^ 16559639152096L;
      long var5 = var1 ^ 139455419833064L;
      long var7 = var1 ^ 117795672938835L;
      long var9 = var1 ^ 129477938430558L;
      Intrinsics.checkNotNullParameter(var0, true.n<invokedynamic>(9477, 3670848698674857969L ^ var1));
      class_746 var10000 = var0.a((Object[])(new Object[]{var3})).Ä<invokedynamic>(var0.a((Object[])(new Object[]{var3})), -4144620217481917503L, var1);
      Intrinsics.checkNotNull(var10000);
      float var11 = var10000.method_36455();
      var10000 = var0.a((Object[])(new Object[]{var3})).Ä<invokedynamic>(var0.a((Object[])(new Object[]{var3})), -4144620217481917503L, var1);
      Intrinsics.checkNotNull(var10000);
      var10000.method_36457(((Number)var0.Ä<invokedynamic>(var0, -4173280050036677677L, var1).a(new Object[]{var5})).floatValue() - 1.0F + -4060075523843324287L.I<invokedynamic>(-4060075523843324287L, var1).a(new Object[]{var7}).nextFloat());
      -4122174126959317067L.I<invokedynamic>(-4122174126959317067L, var1).a(-4053596975239084496L.I<invokedynamic>(-4053596975239084496L, var1), var9);
      var10000 = var0.a((Object[])(new Object[]{var3})).Ä<invokedynamic>(var0.a((Object[])(new Object[]{var3})), -4144620217481917503L, var1);
      Intrinsics.checkNotNull(var10000);
      var10000.method_36457(var11);
   }

   static {
      long var5 = g ^ 107412628224787L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var8 = 1; var8 < 8; ++var8) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[15];
      int var12 = 0;
      String var11 = "ÜY![Ì\u0080i\u000b\u009d\u0005p\u009e/¿6[\u0010ï\u0087r\u0092ÅA\u0015n6OÝ\u0007£\u0093ìE\u0010&X\u0012%\u0015\fP\u0087³\u0083µ\u001a'\u0004'j8ò\fß\u008bØ\u0081õ¥\bS}Å\u008a~Ú\u0084\u00016PÐ^ä«\"cqç\u0091÷ÿí\u001e¯¾gÎ\u0095±Uýqâ;\u0000b\u0080\u0007L¦\u001a:x\u009eNéy\u0010 %\t\u00828M¾\u0096/c$x_\u001cAÂ\u0010Êâ_\u008bµú\u0086³Z\u000bÇµ\u001dv0 (\u0013Záiü¬\u0092:+\u0010\u0011`5}GÎþ\u0086\u009dÉð\u008cøKê\u0004É\u008f'\u008aZ¶ \u0001WYÌ#¼W\u0010ö*^\u009e\u000f3\u00065\rfbÐì\u008fr\u0003(·¹ÊlY\u001f\u0005±\u0091\ry\u001aL\u0095ÿÙz¿¶\u0085\u0016KEá)S®\u0090\u00adÌÄpNñ}\"\u000bÄ33  ¸:w¹àÂ\u0082\u001b\u0015\u0004eå´é\u0097ãK!\u0002=\u0002m\u009f\u001b8rÿ\u0083\u0086~)\u0010ÊMÍ¹L\u0095äd7 1ê2ÇyÈ\u0010Õ;DûJ^|_!\u0099GM4°0\u0019\u0010\u0011\u009ak\u0088£\u0089KÃÎz²E3\u0094\u0084,";
      int var13 = "ÜY![Ì\u0080i\u000b\u009d\u0005p\u009e/¿6[\u0010ï\u0087r\u0092ÅA\u0015n6OÝ\u0007£\u0093ìE\u0010&X\u0012%\u0015\fP\u0087³\u0083µ\u001a'\u0004'j8ò\fß\u008bØ\u0081õ¥\bS}Å\u008a~Ú\u0084\u00016PÐ^ä«\"cqç\u0091÷ÿí\u001e¯¾gÎ\u0095±Uýqâ;\u0000b\u0080\u0007L¦\u001a:x\u009eNéy\u0010 %\t\u00828M¾\u0096/c$x_\u001cAÂ\u0010Êâ_\u008bµú\u0086³Z\u000bÇµ\u001dv0 (\u0013Záiü¬\u0092:+\u0010\u0011`5}GÎþ\u0086\u009dÉð\u008cøKê\u0004É\u008f'\u008aZ¶ \u0001WYÌ#¼W\u0010ö*^\u009e\u000f3\u00065\rfbÐì\u008fr\u0003(·¹ÊlY\u001f\u0005±\u0091\ry\u001aL\u0095ÿÙz¿¶\u0085\u0016KEá)S®\u0090\u00adÌÄpNñ}\"\u000bÄ33  ¸:w¹àÂ\u0082\u001b\u0015\u0004eå´é\u0097ãK!\u0002=\u0002m\u009f\u001b8rÿ\u0083\u0086~)\u0010ÊMÍ¹L\u0095äd7 1ê2ÇyÈ\u0010Õ;DûJ^|_!\u0099GM4°0\u0019\u0010\u0011\u009ak\u0088£\u0089KÃÎz²E3\u0094\u0084,".length();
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
                     i = new String[15];
                     Cipher var0;
                     Cipher var20 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var28 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var20.init(2, var28.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 5505325869725820033L;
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

                  var11 = "Â\u0000i\u0015{Ç\"¨\u000eã¾³\u0097ÄßëÁ9½±9à\u008f\u009a(6L¾Îð!\u0003gs¢G\u0080á}ä\f\u0086T\u009b¸x\u008c{ø{CâH\u0012ÆÿA¦VbÖþ\u0094\u0086²";
                  var13 = "Â\u0000i\u0015{Ç\"¨\u000eã¾³\u0097ÄßëÁ9½±9à\u008f\u009a(6L¾Îð!\u0003gs¢G\u0080á}ä\f\u0086T\u009b¸x\u008c{ø{CâH\u0012ÆÿA¦VbÖþ\u0094\u0086²".length();
                  var10 = 24;
                  var17 = -1;
            }

            ++var17;
            var18 = var11.substring(var17, var17 + var10);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 9662;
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
            throw new RuntimeException("b9", var10);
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
         throw new RuntimeException("b9" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "WelmerSalatin wos hur";
   }
}
