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

public final class L extends E {
   private final b a;
   private final class_2960 b;
   private final Q c;
   private final O d;
   private final W e;
   private boolean f;
   private float g;
   private float h;
   private static final long i = d2.a(-3580820387370965932L, 241101335823168061L, MethodHandles.lookup().lookupClass()).a(269265940606975L);
   private static final String[] j;
   private static final String[] k;
   private static final Map l = new HashMap(13);
   private static final long n;
   private static int _Fun Fact This crack was provided by LvStrng and 3000IQPlay _;

   public L(@NotNull b var1, float var2, float var3, float var4, long var5, float var7) {
      var5 = i ^ var5;
      long var8 = var5 ^ 36454060231846L;
      long var10 = var5 ^ 123883331789509L;
      long var10001 = var5 ^ 23275804312331L;
      int var12 = (int)((var5 ^ 23275804312331L) >>> 56);
      long var13 = var10001 << 8 >>> 8;
      long var15 = var5 ^ 124167701878352L;
      long var17 = var5 ^ 83511616121137L;
      var10001 = var5 ^ 119907139194620L;
      int var19 = (int)((var5 ^ 119907139194620L) >>> 32);
      int var20 = (int)(var10001 << 32 >>> 48);
      int var21 = (int)(var10001 << 48 >>> 48);
      long var22 = var5 ^ 26954885569428L;
      long var24 = var5 ^ 69512207744132L;
      long var26 = var5 ^ 75322255135487L;
      Intrinsics.checkNotNullParameter(var1, true.q<invokedynamic>(25048, 338694686135637828L ^ var5));
      super(var2, var3, var19, var4, var7, (short)var20, (String)null, (short)var21);
      this.a = var1;
      String var10003 = 1130.q<invokedynamic>(1130, 5518773904747770613L ^ var5);
      String var10004 = this.Ä<invokedynamic>(this, 7508400834916572020L, var5).name().toLowerCase(7628692928824766948L.I<invokedynamic>(7628692928824766948L, var5));
      Intrinsics.checkNotNullExpressionValue(var10004, true.q<invokedynamic>(16610, 8776607769862862460L ^ var5));
      String var10006 = true.q<invokedynamic>(23465, 8331989008408341811L ^ var5);
      this.b = new class_2960(var10003, var10006 + var10004 + true.q<invokedynamic>(12073, 4884429466601167288L ^ var5));
      this.c = new Q(7611743499065060421L.I<invokedynamic>(7611743499065060421L, var5).a(new Object[]{var15}).a(new Object[]{var24}).a(new Object[]{var22}), var2 + 5.0F, var3, (byte)var12, var4 - 10.0F, var13, 15.0F);
      this.d = new O(7611743499065060421L.I<invokedynamic>(7611743499065060421L, var5).a(new Object[]{var15}).a(new Object[]{var24}).a(new Object[]{var26}), var2 + 5.0F, var3, var17, var4 - 10.0F, 15.0F);
      this.e = new W(var10, 7611743499065060421L.I<invokedynamic>(7611743499065060421L, var5).a(new Object[]{var15}).a(new Object[]{var24}).a(new Object[]{var8}), var2 + 5.0F, var3, var4 - 10.0F, 15.0F);
   }

   public final O a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = i ^ var2;
      return this.Ä<invokedynamic>(this, -4864947118241384579L, var2);
   }

   public void e(Object[] var1) {
      int var5 = (Integer)var1[0];
      int var4 = (Integer)var1[1];
      float var6 = (Float)var1[2];
      long var2 = (Long)var1[3];
      float var7 = (Float)var1[4];
      long var8 = var2 ^ 48180086238661L;
      long var10 = var2 ^ 30731216839374L;
      long var12 = var2 ^ 69452392836552L;
      long var14 = var2 ^ 14825127896105L;
      long var16 = var2 ^ 70845492141472L;
      long var18 = var2 ^ 113890673281208L;
      long var20 = var2 ^ 73389972669121L;
      long var22 = var2 ^ 121278923989775L;
      long var24 = var2 ^ 14021568505739L;
      long var26 = var2 ^ 28701867785647L;
      long var28 = var2 ^ 22437478487630L;
      long var30 = var2 ^ 66244990315716L;
      long var32 = var2 ^ 97002660951013L;
      long var34 = var2 ^ 23111370786704L;
      long var36 = var2 ^ 18805895517251L;
      long var38 = var2 ^ 122919431239457L;
      long var40 = var2 ^ 128657807825084L;
      long var42 = var2 ^ 68400074646821L;
      long var44 = var2 ^ 25051457474715L;
      long var46 = var2 ^ 40164585213111L;
      long var48 = var2 ^ 70845492141472L;
      long var50 = var2 ^ 70845492141472L;
      long var52 = var2 ^ 130334531072459L;
      long var54 = var2 ^ 135691258046737L;
      long var56 = var2 ^ 132579426185197L;
      long var58 = var2 ^ 56045814794559L;
      long var60 = var2 ^ 66967688342908L;
      String[] var62 = -6793111255159065846L.ã<invokedynamic>(-6793111255159065846L, var2);

      label21: {
         label20: {
            try {
               if (var62 != null) {
                  break label21;
               }

               if (!this.Ä<invokedynamic>(this, -6783036429076147810L, var2)) {
                  break label20;
               }
            } catch (RuntimeException var65) {
               throw var65.ã<invokedynamic>(var65, -6847563893471343298L, var2);
            }

            float var63 = (float)var5 + this.Ä<invokedynamic>(this, -6887441473464991568L, var2);
            float var64 = (float)var4 + this.Ä<invokedynamic>(this, -6900920446537910666L, var2);
            this.a((Object[])(new Object[]{var38, ab.b(new Object[]{var30, this.a((Object[])(new Object[]{var52})), var63, ab.d(new Object[]{var14}) * 4.0F})}));
            this.b(new Object[]{var24, ab.b(new Object[]{var30, this.b(new Object[]{var22}), var64, ab.d(new Object[]{var14}) * 4.0F})});
         }

         -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var2).b(this.a((Object[])(new Object[]{var52})), this.b(new Object[]{var22}), this.a((Object[])(new Object[]{var52})) + this.c(new Object[]{var28}), var32, this.b(new Object[]{var22}) + this.d(new Object[]{var34}), ab.a(var8, ab.a(new Object[]{0, var42}), var7));
         -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var2).c(this.a((Object[])(new Object[]{var52})), this.b(new Object[]{var22}), this.a((Object[])(new Object[]{var52})) + this.c(new Object[]{var28}), var20, this.b(new Object[]{var22}) + this.d(new Object[]{var34}), ab.a(var8, ab.a(new Object[]{(int)n, var42}), var7), 0.0F);
      }

      bD var10000 = -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var2);
      float var10001 = this.a((Object[])(new Object[]{var52})) + 5.0F;
      float var10002 = this.b(new Object[]{var22}) + 2.5F;
      float var10003 = this.a((Object[])(new Object[]{var52})) + 20.0F;
      float var10004 = this.b(new Object[]{var22}) + 17.5F;
      Color var10007 = ab.a(var8, ab.c(new Object[]{var10}), var7);
      Color var66 = ab.c(new Object[]{var10}).darker();
      Intrinsics.checkNotNullExpressionValue(var66, true.q<invokedynamic>(4441, 4778111635234320375L ^ var2));
      Color var10008 = ab.a(var8, var66, var7);
      var66 = ab.c(new Object[]{var10}).darker();
      Intrinsics.checkNotNullExpressionValue(var66, true.q<invokedynamic>(22490, 710486568419043697L ^ var2));
      Color var10009 = ab.a(var8, var66, var7);
      var66 = ab.c(new Object[]{var10}).darker().darker();
      Intrinsics.checkNotNullExpressionValue(var66, true.q<invokedynamic>(25736, 166506537369868834L ^ var2));
      var10000.a(var10001, var10002, var10003, var54, var10004, 4.0F, var10007, var10008, var10009, ab.a(var8, var66, var7));
      -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var2).a(this.a((Object[])(new Object[]{var52})) + 5.5F, this.b(new Object[]{var22}) + 3.0F, 15.0F, 15.0F, this.Ä<invokedynamic>(this, -6797035881782476963L, var2), ab.b(new Object[]{0.4F, var7}), var18);
      var10000 = -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var2);
      var10001 = this.a((Object[])(new Object[]{var52})) + 5.0F;
      var10002 = this.b(new Object[]{var22}) + 2.5F;
      class_2960 var10005 = this.Ä<invokedynamic>(this, -6797035881782476963L, var2);
      var66 = -6786915919804801004L.I<invokedynamic>(-6786915919804801004L, var2);
      Intrinsics.checkNotNullExpressionValue(var66, true.q<invokedynamic>(13259, 3891149225236614499L ^ var2));
      var10000.a(var10001, var10002, 15.0F, 15.0F, var10005, ab.a(var8, var66, var7), var18);
      String var73 = this.Ä<invokedynamic>(this, -6917422685066357945L, var2).name();
      var10001 = this.a((Object[])(new Object[]{var52})) + this.c(new Object[]{var28}) / 2.0F - ab.a(this.Ä<invokedynamic>(this, -6917422685066357945L, var2).name(), var36) / 2.0F;
      var10003 = this.b(new Object[]{var22}) + 10.0F - ab.e(new Object[]{var40}) / 2.0F;
      var66 = -6786915919804801004L.I<invokedynamic>(-6786915919804801004L, var2);
      Intrinsics.checkNotNullExpressionValue(var66, true.q<invokedynamic>(11025, 3850954888696583602L ^ var2));
      ab.a(var73, var10001, var12, var10003, ab.a(var8, var66, var7));
      -6901521755045738265L.I<invokedynamic>(-6901521755045738265L, var2).j(new Object[]{this.a((Object[])(new Object[]{var52})), this.b(new Object[]{var22}) + 20.0F, this.a((Object[])(new Object[]{var52})) + this.c(new Object[]{var28}), var56, this.b(new Object[]{var22}) + 25.0F, true, true, false, false, var7 * 0.4F});
      this.Ä<invokedynamic>(this, -6807351139652834682L, var2).a(new Object[]{var38, this.a((Object[])(new Object[]{var52})) + 5.0F});
      this.Ä<invokedynamic>(this, -6807351139652834682L, var2).b(new Object[]{var24, this.b(new Object[]{var22}) + 25.1F});
      this.Ä<invokedynamic>(this, -6807351139652834682L, var2).k(new Object[]{var5, var4, var6, var7, this.a((Object[])(new Object[]{var52})), var48, this.b(new Object[]{var22}), this.a((Object[])(new Object[]{var52})) + this.c(new Object[]{var28}), this.b(new Object[]{var22}) + this.d(new Object[]{var34})});
      this.Ä<invokedynamic>(this, -6915209805901032712L, var2).a(new Object[]{var38, this.a((Object[])(new Object[]{var52})) + 5.0F});
      this.Ä<invokedynamic>(this, -6915209805901032712L, var2).b(new Object[]{var24, this.b(new Object[]{var22}) + 45.1F});
      this.Ä<invokedynamic>(this, -6915209805901032712L, var2).l(new Object[]{var46, false});
      this.Ä<invokedynamic>(this, -6915209805901032712L, var2).k(new Object[]{var5, var4, var6, var7, this.a((Object[])(new Object[]{var52})), var16, this.b(new Object[]{var22}), this.a((Object[])(new Object[]{var52})) + this.c(new Object[]{var28}), this.b(new Object[]{var22}) + this.d(new Object[]{var34})});
      this.Ä<invokedynamic>(this, -6774605270287432555L, var2).l(new Object[]{var26, true});
      this.Ä<invokedynamic>(this, -6774605270287432555L, var2).a((Object[])(new Object[]{var38, this.a((Object[])(new Object[]{var52})) + 5.0F}));
      this.Ä<invokedynamic>(this, -6774605270287432555L, var2).b(new Object[]{var24, this.b(new Object[]{var22}) + 65.1F});
      this.Ä<invokedynamic>(this, -6774605270287432555L, var2).a(var58, new i(100.0F, true, -6900415468436077084L.I<invokedynamic>(-6900415468436077084L, var2), var44));
      this.Ä<invokedynamic>(this, -6774605270287432555L, var2).k(new Object[]{var5, var4, var6, var7, this.a((Object[])(new Object[]{var52})), var50, this.b(new Object[]{var22}), this.a((Object[])(new Object[]{var52})) + this.c(new Object[]{var28}), this.b(new Object[]{var22}) + this.d(new Object[]{var34})});
      float var71 = this.b(new Object[]{var22}) + 70.0F + this.Ä<invokedynamic>(this, -6774605270287432555L, var2).d(new Object[]{var34});
      this.d(new Object[]{var60, var71 - this.b(new Object[]{var22})});
   }

   public void f(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void g(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void h(Object[] var1) {
      int var6 = (Integer)var1[0];
      int var5 = (Integer)var1[1];
      int var2 = (Integer)var1[2];
      long var3 = (Long)var1[3];
      long var7 = var3 ^ 0L;
      long var9 = var3 ^ 0L;
      this.Ä<invokedynamic>(this, -4481104606213954399L, var3).h(new Object[]{var6, var5, var2, var9});
      this.Ä<invokedynamic>(this, -4489172622946137422L, var3).h(new Object[]{var6, var5, var2, var7});
      this.Ä<invokedynamic>(this, -4594777531957120308L, var3).h(new Object[]{var6, var5, var2, var9});
   }

   public void i(Object[] var1) {
      int var3 = (Integer)var1[0];
      long var4 = (Long)var1[1];
      int var2 = (Integer)var1[2];
      long var6 = var4 ^ 0L;
      long var8 = var4 ^ 0L;
      this.Ä<invokedynamic>(this, 8546906140306936818L, var4).i(new Object[]{var3, var6, var2});
      this.Ä<invokedynamic>(this, 8565881173609987553L, var4).i(new Object[]{var3, var8, var2});
      this.Ä<invokedynamic>(this, 8606181999849653663L, var4).i(new Object[]{var3, var6, var2});
   }

   private final boolean a(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var5 = i ^ 88983359238233L;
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
      String var11 = "Yò¨\u0094lb\u009eR|ÿ ¢\u0081%Å\u008e¤÷§n¨\u00adIº\u001a!{«Póbºµeª\u008a²\nì\u0015õ\u009fá\u0000\u0095\u0090¹î8ñ1H\u0082\u0011\u0088\u0098\u0018\u0006æú\u009a¬bß\u0086%ä\u008cº>«V¥å.C\u0091x^\u0080\u0098¢MÖÑTõ\u0003ÁËÆqÌ¹NOk;Í¤ '\u001f\u0090\u0013 \u0001-®zÊ\u0084ÊÄ\u0083Ï7ÃÚ\\\u008f°\u0082¸bn$ªZiª\u0089øåH|â$\u0010¤ÈêJ3ízý<#MP\u000fõÞm MÏP\u0081Á\f{æ\u0019\u0091Da¹>4wÄç!\u0016qNÔbÜÍ<\u0004\u009a\u0003IÄ(¥t1!\u001d\u0015\u0087çýõÎ\u0013|S0à¬ì\u001fèW±\u0005a$õð\u0016¬Ùîuh\u0013\u0013Àª¤ì\bX\u0012Æ\u009c\u0082Å\u001c\u0003[\u0004ó8×ývDQFU»Jù1u¬\u000b\u009c\u0017tE\u001c\u0012Wc÷ÿßÈi!\u008e1ë\u0007\u00034\u0094]ÕéD\bW\u0084D\u0006Ã\u000eùâ\u0084Ò\"Ó_:ìòI\u0018däÍ\u008c»p\u007f`J\u0010\u0081¿©\u008c¬J½\u008bù\u0018\u0097Z£d\u0093×måF¢T\u0003&¿¨G¶B÷²\"É½b";
      int var13 = "Yò¨\u0094lb\u009eR|ÿ ¢\u0081%Å\u008e¤÷§n¨\u00adIº\u001a!{«Póbºµeª\u008a²\nì\u0015õ\u009fá\u0000\u0095\u0090¹î8ñ1H\u0082\u0011\u0088\u0098\u0018\u0006æú\u009a¬bß\u0086%ä\u008cº>«V¥å.C\u0091x^\u0080\u0098¢MÖÑTõ\u0003ÁËÆqÌ¹NOk;Í¤ '\u001f\u0090\u0013 \u0001-®zÊ\u0084ÊÄ\u0083Ï7ÃÚ\\\u008f°\u0082¸bn$ªZiª\u0089øåH|â$\u0010¤ÈêJ3ízý<#MP\u000fõÞm MÏP\u0081Á\f{æ\u0019\u0091Da¹>4wÄç!\u0016qNÔbÜÍ<\u0004\u009a\u0003IÄ(¥t1!\u001d\u0015\u0087çýõÎ\u0013|S0à¬ì\u001fèW±\u0005a$õð\u0016¬Ùîuh\u0013\u0013Àª¤ì\bX\u0012Æ\u009c\u0082Å\u001c\u0003[\u0004ó8×ývDQFU»Jù1u¬\u000b\u009c\u0017tE\u001c\u0012Wc÷ÿßÈi!\u008e1ë\u0007\u00034\u0094]ÕéD\bW\u0084D\u0006Ã\u000eùâ\u0084Ò\"Ó_:ìòI\u0018däÍ\u008c»p\u007f`J\u0010\u0081¿©\u008c¬J½\u008bù\u0018\u0097Z£d\u0093×måF¢T\u0003&¿¨G¶B÷²\"É½b".length();
      char var10 = '0';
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
                     j = var14;
                     k = new String[10];
                     Cipher var0;
                     Cipher var20 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var28 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var20.init(2, var28.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 8195609184432926406L;
                     byte[] var4 = var0.doFinal(new byte[]{(byte)((int)(var2 >>> 56)), (byte)((int)(var2 >>> 48)), (byte)((int)(var2 >>> 40)), (byte)((int)(var2 >>> 32)), (byte)((int)(var2 >>> 24)), (byte)((int)(var2 >>> 16)), (byte)((int)(var2 >>> 8)), (byte)((int)var2)});
                     long var29 = ((long)var4[0] & 255L) << 56 | ((long)var4[1] & 255L) << 48 | ((long)var4[2] & 255L) << 40 | ((long)var4[3] & 255L) << 32 | ((long)var4[4] & 255L) << 24 | ((long)var4[5] & 255L) << 16 | ((long)var4[6] & 255L) << 8 | (long)var4[7] & 255L;
                     var10001 = -1;
                     n = var29;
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

                  var11 = "q)ÜDv\u0084\u0098ë\u0099æpÓá\u0087nÑ\u0010e´Q\u000eû'¥\u001cÈñZ\"ù\u008c\bà";
                  var13 = "q)ÜDv\u0084\u0098ë\u0099æpÓá\u0087nÑ\u0010e´Q\u000eû'¥\u001cÈñZ\"ù\u008c\bà".length();
                  var10 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 24103;
      if (k[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = l.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("L", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = j[var5].getBytes("ISO-8859-1");
         k[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return k[var5];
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
         throw new RuntimeException("L" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
