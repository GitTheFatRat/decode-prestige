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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.class_2960;
import org.jetbrains.annotations.NotNull;

public final class H extends E {
   private final b a;
   private final class_2960 b;
   private boolean c;
   private float d;
   private float e;
   private static final long f = d2.a(-2472092520170225927L, 8824210118878578740L, MethodHandles.lookup().lookupClass()).a(175956033387763L);
   private static final String[] g;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final Integer[] k;
   private static final Map l;
   private static int _This crack does not belong to you pal Move along T HQ _;

   public H(int var1, @NotNull b var2, byte var3, float var4, float var5, int var6, float var7, float var8) {
      long var9 = ((long)var1 << 32 | (long)var3 << 56 >>> 32 | (long)var6 << 40 >>> 40) ^ f;
      long var10001 = var9 ^ 59002242526383L;
      int var11 = (int)((var9 ^ 59002242526383L) >>> 32);
      int var12 = (int)(var10001 << 32 >>> 48);
      int var13 = (int)(var10001 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var2, true.i<invokedynamic>(15526, 6890155943097543196L ^ var9));
      super(var4, var5, var11, var7, var8, (short)var12, (String)null, (short)var13);
      this.a = var2;
      String var10003 = 13132.i<invokedynamic>(13132, 8096677055901640180L ^ var9);
      String var10004 = this.Ä<invokedynamic>(this, -8380539411413292085L, var9).name().toLowerCase(-8390813674769050697L.I<invokedynamic>(-8390813674769050697L, var9));
      Intrinsics.checkNotNullExpressionValue(var10004, true.i<invokedynamic>(16875, 5954418104298887006L ^ var9));
      String var10006 = true.i<invokedynamic>(1221, 6247502633030324854L ^ var9);
      this.b = new class_2960(var10003, var10006 + var10004 + true.i<invokedynamic>(6716, 4869346556937768076L ^ var9));
   }

   public void e(Object[] var1) {
      int var2 = (Integer)var1[0];
      int var4 = (Integer)var1[1];
      float var5 = (Float)var1[2];
      long var6 = (Long)var1[3];
      float var3 = (Float)var1[4];
      long var8 = var6 ^ 48180086238661L;
      long var10 = var6 ^ 7618645298739L;
      long var12 = var6 ^ 47456720017990L;
      long var14 = var6 ^ 30731216839374L;
      long var16 = var6 ^ 69452392836552L;
      long var18 = var6 ^ 14825127896105L;
      long var20 = var6 ^ 111182680488231L;
      long var22 = var6 ^ 10620366653506L;
      long var24 = var6 ^ 113890673281208L;
      long var26 = var6 ^ 73389972669121L;
      long var28 = var6 ^ 121278923989775L;
      long var30 = var6 ^ 14021568505739L;
      long var32 = var6 ^ 22437478487630L;
      long var34 = var6 ^ 66244990315716L;
      long var36 = var6 ^ 97002660951013L;
      long var38 = var6 ^ 83411905179318L;
      long var40 = var6 ^ 23111370786704L;
      long var42 = var6 ^ 18805895517251L;
      long var44 = var6 ^ 122919431239457L;
      long var46 = var6 ^ 128657807825084L;
      long var48 = var6 ^ 71428673864295L;
      long var50 = var6 ^ 68400074646821L;
      long var52 = var6 ^ 120528265193563L;
      long var54 = var6 ^ 130334531072459L;
      long var56 = var6 ^ 135691258046737L;
      long var58 = var6 ^ 132579426185197L;
      long var60 = var6 ^ 66967688342908L;
      long var62 = var6 ^ 90173491195323L;
      String[] var64 = -6793111255159065846L.ã<invokedynamic>(-6793111255159065846L, var6);

      label45: {
         label44: {
            try {
               if (var64 != null) {
                  break label45;
               }

               if (!this.Ä<invokedynamic>(this, -6780405440376784827L, var6)) {
                  break label44;
               }
            } catch (RuntimeException var68) {
               throw var68.ã<invokedynamic>(var68, -6897691649591604010L, var6);
            }

            float var65 = (float)var2 + this.Ä<invokedynamic>(this, -6890830422684758688L, var6);
            float var66 = (float)var4 + this.Ä<invokedynamic>(this, -6801146775021123193L, var6);
            this.a((Object[])(new Object[]{var44, ab.b(new Object[]{var34, this.a((Object[])(new Object[]{var54})), var65, ab.d(new Object[]{var18}) * 4.0F})}));
            this.b(new Object[]{var30, ab.b(new Object[]{var34, this.b(new Object[]{var28}), var66, ab.d(new Object[]{var18}) * 4.0F})});
         }

         -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var6).b(this.a((Object[])(new Object[]{var54})), this.b(new Object[]{var28}), this.a((Object[])(new Object[]{var54})) + this.c(new Object[]{var32}), var36, this.b(new Object[]{var28}) + this.d(new Object[]{var40}), ab.a(var8, ab.a(new Object[]{0, var50}), var3));
         -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var6).c(this.a((Object[])(new Object[]{var54})), this.b(new Object[]{var28}), this.a((Object[])(new Object[]{var54})) + this.c(new Object[]{var32}), var26, this.b(new Object[]{var28}) + this.d(new Object[]{var40}), ab.a(var8, ab.a(new Object[]{true.w<invokedynamic>(22303, 7758183724773027358L ^ var6), var50}), var3), 0.0F);
      }

      bD var10000 = -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var6);
      float var10001 = this.a((Object[])(new Object[]{var54})) + 5.0F;
      float var10002 = this.b(new Object[]{var28}) + 2.5F;
      float var10003 = this.a((Object[])(new Object[]{var54})) + 20.0F;
      float var10004 = this.b(new Object[]{var28}) + 17.5F;
      Color var10007 = ab.a(var8, ab.c(new Object[]{var14}), var3);
      Color var69 = ab.c(new Object[]{var14}).darker();
      Intrinsics.checkNotNullExpressionValue(var69, true.i<invokedynamic>(28134, 1150079518193144119L ^ var6));
      Color var10008 = ab.a(var8, var69, var3);
      var69 = ab.c(new Object[]{var14}).darker();
      Intrinsics.checkNotNullExpressionValue(var69, true.i<invokedynamic>(2245, 6312557501587633169L ^ var6));
      Color var10009 = ab.a(var8, var69, var3);
      var69 = ab.c(new Object[]{var14}).darker().darker();
      Intrinsics.checkNotNullExpressionValue(var69, true.i<invokedynamic>(21340, 7716387037963743104L ^ var6));
      var10000.a(var10001, var10002, var10003, var56, var10004, 4.0F, var10007, var10008, var10009, ab.a(var8, var69, var3));
      -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var6).a(this.a((Object[])(new Object[]{var54})) + 5.5F, this.b(new Object[]{var28}) + 3.0F, 15.0F, 15.0F, this.Ä<invokedynamic>(this, -6881883978561641081L, var6), ab.b(new Object[]{0.4F, var3}), var24);
      var10000 = -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var6);
      var10001 = this.a((Object[])(new Object[]{var54})) + 5.0F;
      var10002 = this.b(new Object[]{var28}) + 2.5F;
      class_2960 var10005 = this.Ä<invokedynamic>(this, -6881883978561641081L, var6);
      var69 = -6786915919804801004L.I<invokedynamic>(-6786915919804801004L, var6);
      Intrinsics.checkNotNullExpressionValue(var69, true.i<invokedynamic>(7220, 3840116879508152546L ^ var6));
      var10000.a(var10001, var10002, 15.0F, 15.0F, var10005, ab.a(var8, var69, var3), var24);
      String var77 = this.Ä<invokedynamic>(this, -6786259322807615061L, var6).name();
      var10001 = this.a((Object[])(new Object[]{var54})) + this.c(new Object[]{var32}) / 2.0F - ab.a(this.Ä<invokedynamic>(this, -6786259322807615061L, var6).name(), var42) / 2.0F;
      var10003 = this.b(new Object[]{var28}) + 10.0F - ab.e(new Object[]{var46}) / 2.0F;
      long var87 = var16;
      var69 = -6786915919804801004L.I<invokedynamic>(-6786915919804801004L, var6);

      label35: {
         label34: {
            label33: {
               try {
                  Intrinsics.checkNotNullExpressionValue(var69, true.i<invokedynamic>(28347, 8626324949010764384L ^ var6));
                  ab.a(var77, var10001, var87, var10003, ab.a(var8, var69, var3));
                  -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var6).j(new Object[]{this.a((Object[])(new Object[]{var54})), this.b(new Object[]{var28}) + 20.0F, this.a((Object[])(new Object[]{var54})) + this.c(new Object[]{var32}), var58, this.b(new Object[]{var28}) + 25.0F, true, true, false, false, var3 * 0.4F});
                  -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var6).b(this.a((Object[])(new Object[]{var54})) + 5.0F, this.b(new Object[]{var28}) + 25.0F, this.a((Object[])(new Object[]{var54})) + this.c(new Object[]{var32}) - 5.0F, var36, this.b(new Object[]{var28}) + 40.0F, ab.a(var8, ab.a(new Object[]{-1, var50}), var3));
                  -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var6).c(this.a((Object[])(new Object[]{var54})) + 5.0F, this.b(new Object[]{var28}) + 25.0F, this.a((Object[])(new Object[]{var54})) + this.c(new Object[]{var32}) - 5.0F, var26, this.b(new Object[]{var28}) + 40.0F, ab.a(var8, ab.a(new Object[]{true.w<invokedynamic>(17736, 3359761660491578440L ^ var6), var50}), var3), 0.0F);
                  var78 = this;
                  var83 = var64;
                  if (var6 <= 0L) {
                     break label35;
                  }

                  if (var64 != null) {
                     break label34;
                  }

                  if (!this.b(new Object[]{var12, var2, var4})) {
                     break label33;
                  }
               } catch (RuntimeException var67) {
                  throw var67.ã<invokedynamic>(var67, -6897691649591604010L, var6);
               }

               bD var79 = -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var6);
               var10001 = this.a((Object[])(new Object[]{var54})) + 5.0F;
               float var88 = this.b(new Object[]{var28}) + 25.0F;
               var10003 = this.a((Object[])(new Object[]{var54})) + this.c(new Object[]{var32}) - 5.0F;
               var10004 = this.b(new Object[]{var28}) + 40.0F;
               var69 = -6895696581333344637L.I<invokedynamic>(-6895696581333344637L, var6);
               Intrinsics.checkNotNullExpressionValue(var69, true.i<invokedynamic>(119, 7377836852125088928L ^ var6));
               var79.b(var10001, var88, var10003, var36, var10004, ab.a(var8, var69, var3 * 0.2F));
            }

            -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var6).h(new Object[]{0.8F, var52});
            aY var80 = -6804646486127696778L.I<invokedynamic>(-6804646486127696778L, var6).a(new Object[]{var20}).a(new Object[]{var62});
            String var85 = 19617.i<invokedynamic>(19617, 2324378783285211256L ^ var6);
            float var89 = (this.a((Object[])(new Object[]{var54})) + this.c(new Object[]{var32}) / 2.0F - -6804646486127696778L.I<invokedynamic>(-6804646486127696778L, var6).a(new Object[]{var20}).a(new Object[]{var62}).a(var38, true.i<invokedynamic>(20823, 2020048825730985349L ^ var6)) / 2.0F * 0.8F) / 0.8F;
            var10003 = (this.b(new Object[]{var28}) + 35.0F - -6804646486127696778L.I<invokedynamic>(-6804646486127696778L, var6).a(new Object[]{var20}).a(new Object[]{var62}).a(new Object[]{var10}) * 0.8F) / 0.8F;
            var69 = -6786915919804801004L.I<invokedynamic>(-6786915919804801004L, var6);
            Intrinsics.checkNotNullExpressionValue(var69, true.i<invokedynamic>(28347, 8626324949010764384L ^ var6));
            var80.a(var85, var89, var22, var10003, ab.a(var8, var69, var3));
            -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var6).i(new Object[]{var48});
            var78 = this;
         }

         Object[] var94 = new Object[]{null, 45.0F};
         var83 = var94;
         var94[0] = var60;
      }

      var78.d((Object[])var83);
   }

   public void f(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void g(Object[] var1) {
      double var5 = (Double)var1[0];
      double var7 = (Double)var1[1];
      int var2 = (Integer)var1[2];
      long var3 = (Long)var1[3];

      try {
         if (var3 >= 0L && var2 == 0) {
            this.ä<invokedynamic>(this, false, -7949570267121252337L, var3);
         }

      } catch (RuntimeException var9) {
         throw var9.ã<invokedynamic>(var9, -8067034188460180324L, var3);
      }
   }

   private final boolean a(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean b(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var11 = f ^ 125353033266927L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var14 = 1; var14 < 8; ++var14) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[13];
      int var18 = 0;
      String var17 = "ée»U\u0081\u0004.\u0006Ârrl\u0087\"Ì\u0012(ï\n\u008b×\u0001î¹\tr?)ò\u0010ZýDÌ\te¬}\u0011o·ý@ÅuW\u0004KÃaAØ1§\u009fÄ$\u0018&|¤×¸C0\u0014\u009b\u0089Ì\u001d£Þ¿z¶ßí\u0095\u000e«<ê \u0019\u0018\u0003â\u001e\u0097²\u0013»öÔ`ÕcÌä\b8\u0086]¾Ç\u0093\u0005\\§buh\u009e\u001a\u0003(°ìE:}:\u0082 gS\u001fK/oª'Ñª]\u009bIÄi4g\nñ\u001a]Õ<\u000bxÿg\u009b\b!qÞX·\u0000Òú4jÆëØ\u0080\u0083\u00066¯Ènä\u000bÕÍï\u000f\u0086O\u0003-\u009b\u0006\"\u001aL\u0015\u000e\u0006¦[¿\fåîhÅÔwïöúÆ½kd@\u0011í\u0088ï8\u0010}¦\u008eP$\u0004iqôHÆæU])\u000f+7C\u0012Ø\u0090\tç´áÖZ)\u0090\u0010\u008eAø¿v\n\u0006ywl¤\b\u001d'\u009f\u008e\u0010\u0014º\u0080°¾KÄ\u0086\u0098æ!µÉ\u00924¿ _wÂe5¶L\u0087\u0098¿\u0080hY|½\u0010kªj·£^ã\u0001\u008cæïIJ³Ö\u0091\u0018\u008f\u009cÖ\u0097\u001cE¾Ì\f*\u000e¨\u0093\u0090\rYñªÃ!\u008d\u00802{ l\u0089;=_¾§T´õh]\u009e\u0091Þ{¦Ê\u0016Ò§´ê}[åÐ:%®«ß";
      int var19 = "ée»U\u0081\u0004.\u0006Ârrl\u0087\"Ì\u0012(ï\n\u008b×\u0001î¹\tr?)ò\u0010ZýDÌ\te¬}\u0011o·ý@ÅuW\u0004KÃaAØ1§\u009fÄ$\u0018&|¤×¸C0\u0014\u009b\u0089Ì\u001d£Þ¿z¶ßí\u0095\u000e«<ê \u0019\u0018\u0003â\u001e\u0097²\u0013»öÔ`ÕcÌä\b8\u0086]¾Ç\u0093\u0005\\§buh\u009e\u001a\u0003(°ìE:}:\u0082 gS\u001fK/oª'Ñª]\u009bIÄi4g\nñ\u001a]Õ<\u000bxÿg\u009b\b!qÞX·\u0000Òú4jÆëØ\u0080\u0083\u00066¯Ènä\u000bÕÍï\u000f\u0086O\u0003-\u009b\u0006\"\u001aL\u0015\u000e\u0006¦[¿\fåîhÅÔwïöúÆ½kd@\u0011í\u0088ï8\u0010}¦\u008eP$\u0004iqôHÆæU])\u000f+7C\u0012Ø\u0090\tç´áÖZ)\u0090\u0010\u008eAø¿v\n\u0006ywl¤\b\u001d'\u009f\u008e\u0010\u0014º\u0080°¾KÄ\u0086\u0098æ!µÉ\u00924¿ _wÂe5¶L\u0087\u0098¿\u0080hY|½\u0010kªj·£^ã\u0001\u008cæïIJ³Ö\u0091\u0018\u008f\u009cÖ\u0097\u001cE¾Ì\f*\u000e¨\u0093\u0090\rYñªÃ!\u008d\u00802{ l\u0089;=_¾§T´õh]\u009e\u0091Þ{¦Ê\u0016Ò§´ê}[åÐ:%®«ß".length();
      char var16 = 16;
      int var23 = -1;

      label45:
      while(true) {
         ++var23;
         String var24 = var17.substring(var23, var23 + var16);
         int var10001 = -1;

         while(true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     g = var20;
                     h = new String[13];
                     l = new HashMap(13);
                     Cipher var0;
                     Cipher var26 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var35 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var26.init(2, var35.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[2];
                     int var3 = 0;
                     String var4 = "a\u0093ço¨\u0099UÍja;&Å/ì}";
                     int var5 = "a\u0093ço¨\u0099UÍja;&Å/ì}".length();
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

                     j = var6;
                     k = new Integer[2];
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

                  var17 = "ßdàG;\u001a'\u0012è,\u0014\u0006\u000fÈîà@tcåÜ\"#Ê=\u0015¦Ò%åëÎ\u0097\u009337Æ¯\u001e\u0005\u0014X\u0082¨\u0005ràR¥OoS\u0082¢Ð\u0086äI=\u0013ÚÀ P+®:9fÇE¹4W \\\u0018è¤©²";
                  var19 = "ßdàG;\u001a'\u0012è,\u0014\u0006\u000fÈîà@tcåÜ\"#Ê=\u0015¦Ò%åëÎ\u0097\u009337Æ¯\u001e\u0005\u0014X\u0082¨\u0005ràR¥OoS\u0082¢Ð\u0086äI=\u0013ÚÀ P+®:9fÇE¹4W \\\u0018è¤©²".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7260;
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
            throw new RuntimeException("H", var10);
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
         throw new RuntimeException("H" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22925;
      if (k[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = j[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = l.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("H", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         k[var3] = var15;
      }

      return k[var3];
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
         throw new RuntimeException("H" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
