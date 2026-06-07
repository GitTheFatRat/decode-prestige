import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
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
import javax.imageio.ImageIO;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.class_1011;
import net.minecraft.class_1043;
import net.minecraft.class_1044;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_5944;
import net.minecraft.class_757;
import org.apache.commons.codec.binary.Base64;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;

public final class aY {
   private final float a;
   private final int b;
   private final int c;
   private final float[] d;
   private final float[] e;
   private Font f;
   private Graphics2D g;
   private FontMetrics h;
   private BufferedImage i;
   private class_2960 j;
   private static final long k = d2.a(-5300124147969127520L, 3593287832985417022L, MethodHandles.lookup().lookupClass()).a(140779526302626L);
   private static final String[] l;
   private static final String[] m;
   private static final Map n = new HashMap(13);
   private static final long[] o;
   private static final Integer[] p;
   private static final Map q;
   private static String TrilliumINC;

   public aY(@NotNull InputStream var1, long var2, float var4) {
      var2 = k ^ var2;
      long var5 = var2 ^ 134221972455512L;
      long var7 = var2 ^ 52122588364254L;
      Intrinsics.checkNotNullParameter(var1, true.j<invokedynamic>(3189, 3340855626735600147L ^ var2));
      super();
      this.a = var4;
      this.b = true.x<invokedynamic>(16921, 7909382186327710487L ^ var2);
      this.c = true.x<invokedynamic>(25892, 2436493163603377193L ^ var2);
      this.d = new float[this.Ä<invokedynamic>(this, -4562990922266792354L, var2) - this.Ä<invokedynamic>(this, -4520542983531034577L, var2)];
      this.e = new float[this.Ä<invokedynamic>(this, -4562990922266792354L, var2) - this.Ä<invokedynamic>(this, -4520542983531034577L, var2)];
      this.a(new Object[]{var5});
      this.b(new Object[]{var1, var7, this.Ä<invokedynamic>(this, -4520579213704507681L, var2)});
   }

   private final void a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = k ^ var2;

      Graphics var8;
      aY var10000;
      try {
         this.ä<invokedynamic>(this, new BufferedImage(true.x<invokedynamic>(17806, 5950908186033982681L ^ var2), true.x<invokedynamic>(21889, 6390663807358344403L ^ var2), 2), 5833060045855923603L, var2);
         var10000 = this;
         BufferedImage var10001 = this.Ä<invokedynamic>(this, 5833060045855923603L, var2);
         Intrinsics.checkNotNull(var10001);
         var8 = var10001.getGraphics();
         if (var8 == null) {
            throw new NullPointerException(true.j<invokedynamic>(1124, 2069396706054888023L ^ var2));
         }
      } catch (NullPointerException var4) {
         throw var4.ã<invokedynamic>(var4, 5815302521519928588L, var2);
      }

      var10000.ä<invokedynamic>(var10000, (Graphics2D)var8, 5827905915171053410L, var2);
      Graphics2D var6 = this.Ä<invokedynamic>(this, 5827905915171053410L, var2);
      Intrinsics.checkNotNull(var6);
      var6.setRenderingHint(5820191752752553917L.I<invokedynamic>(5820191752752553917L, var2), 5802923715901646183L.I<invokedynamic>(5802923715901646183L, var2));
      var6 = this.Ä<invokedynamic>(this, 5827905915171053410L, var2);
      Intrinsics.checkNotNull(var6);
      var6.setRenderingHint(5847764014101706476L.I<invokedynamic>(5847764014101706476L, var2), 5859712210498619891L.I<invokedynamic>(5859712210498619891L, var2));
   }

   private final void b(Object[] var1) {
      long var6;
      long var8;
      long var16;
      aY var23;
      label29: {
         InputStream var5 = (InputStream)var1[0];
         long var3 = (Long)var1[1];
         float var2 = (Float)var1[2];
         var16 = k ^ var3;
         var6 = var16 ^ 99186456626178L;
         var8 = var16 ^ 125208404747710L;
         this.ä<invokedynamic>(this, Font.createFont(0, var5).deriveFont(var2), 3174040686136499620L, var16);
         Graphics2D var10000 = this.Ä<invokedynamic>(this, 3271501157155693284L, var16);
         Intrinsics.checkNotNull(var10000);
         var10000.setFont(this.Ä<invokedynamic>(this, 3174040686136499620L, var16));
         var10000 = this.Ä<invokedynamic>(this, 3271501157155693284L, var16);
         Intrinsics.checkNotNull(var10000);
         var10000.setColor(new Color(true.x<invokedynamic>(21712, 5660560688353337346L ^ var16), true.x<invokedynamic>(25892, 2436560196518728177L ^ var16), true.x<invokedynamic>(25892, 2436560196518728177L ^ var16), 0));
         var10000 = this.Ä<invokedynamic>(this, 3271501157155693284L, var16);
         Intrinsics.checkNotNull(var10000);
         var10000.fillRect(0, 0, true.x<invokedynamic>(21889, 6390721854908817749L ^ var16), true.x<invokedynamic>(21889, 6390721854908817749L ^ var16));
         var10000 = this.Ä<invokedynamic>(this, 3271501157155693284L, var16);
         Intrinsics.checkNotNull(var10000);
         var10000.setColor(3261005330372632834L.I<invokedynamic>(3261005330372632834L, var16));
         Graphics2D var10001 = this.Ä<invokedynamic>(this, 3271501157155693284L, var16);
         Intrinsics.checkNotNull(var10001);
         this.ä<invokedynamic>(this, var10001.getFontMetrics(), 3214058237855467374L, var16);
         if (this.Ä<invokedynamic>(this, 3214058237855467374L, var16) != null) {
            FontMetrics var21 = this.Ä<invokedynamic>(this, 3214058237855467374L, var16);
            Intrinsics.checkNotNull(var21);
            FontMetrics var10 = var21;
            float var11 = 5.0F;
            float var12 = 5.0F;
            int var13 = this.Ä<invokedynamic>(this, 3214304674104108535L, var16);
            int var14 = this.Ä<invokedynamic>(this, 3275437338503758726L, var16);

            while(var13 < var14) {
               int var15 = var13++;
               Graphics2D var22 = this.Ä<invokedynamic>(this, 3271501157155693284L, var16);
               Intrinsics.checkNotNull(var22);
               var22.drawString(String.valueOf((char)var15), var11, var12 + (float)var10.getAscent());
               this.Ä<invokedynamic>(this, 3258885085666640243L, var16)[var15 - this.Ä<invokedynamic>(this, 3214304674104108535L, var16)] = var11;
               var23 = this;
               if (var16 < 0L) {
                  break label29;
               }

               this.Ä<invokedynamic>(this, 3242569184709467810L, var16)[var15 - this.Ä<invokedynamic>(this, 3214304674104108535L, var16)] = var12 - (float)var10.getMaxDescent();
               var11 += (float)var10.stringWidth(String.valueOf((char)var15)) + 2.0F;
               float var24 = var11;
               float var25 = (float)(true.x<invokedynamic>(6579, 6068558200899841376L ^ var16) - var10.getMaxAdvance());
               if (var16 > 0L) {
                  if (!(var11 >= var25)) {
                     continue;
                  }

                  var11 = 5.0F;
                  var24 = var12;
                  var25 = (float)(var10.getMaxAscent() + var10.getMaxDescent()) + this.Ä<invokedynamic>(this, 3214411449162343175L, var16) / 2.0F;
               }

               var12 = var24 + var25;
               if (var16 < 0L) {
                  break;
               }
            }
         }

         var23 = this;
      }

      String var17 = var23.a(new Object[]{var8, this.Ä<invokedynamic>(this, 3275634537310478357L, var16)});
      this.c(new Object[]{var17, var6});
   }

   private final String a(Object[] var1) {
      long var2 = (Long)var1[0];
      BufferedImage var4 = (BufferedImage)var1[1];
      var2 = k ^ var2;
      String var5 = null;
      ByteArrayOutputStream var6 = new ByteArrayOutputStream();

      try {
         ImageIO.write((RenderedImage)var4, true.j<invokedynamic>(26577, 3751746484323512794L ^ var2), (OutputStream)var6);
         byte[] var7 = var6.toByteArray();
         Base64 var8 = new Base64();
         String var9 = var8.encodeAsString(var7);
         Intrinsics.checkNotNullExpressionValue(var9, true.j<invokedynamic>(28356, 7603093334208215239L ^ var2));
         String var10000 = var9;
         var9 = System.lineSeparator();
         Intrinsics.checkNotNullExpressionValue(var9, true.j<invokedynamic>(23178, 2637395977921285248L ^ var2));
         var5 = StringsKt.replace$default(var10000, var9, "", false, 4, (Object)null);
         return var5;
      } catch (IOException var10) {
         var10.setStackTrace(new StackTraceElement[0]);
         throw new RuntimeException();
      }
   }

   private final void c(Object[] var1) {
      String var2 = (String)var1[0];
      long var3 = (Long)var1[1];
      var3 = k ^ var3;
      class_1011 var5 = this.a(new Object[]{var2});
      Intrinsics.checkNotNull(var5);
      int var6 = var5.method_4307();
      int var7 = var5.method_4323();
      class_1011 var8 = new class_1011(var6, var7, true);
      int var9 = 0;
      int var10 = var5.method_4307();

      label29:
      while(true) {
         if (var9 < var10) {
            int var11 = var9++;
            int var12 = 0;

            label25:
            while(true) {
               int var13 = var5.method_4323();

               while(true) {
                  if (var12 >= var13) {
                     continue label29;
                  }

                  int var14 = var12++;
                  var8.method_4305(var11, var14, var5.method_4315(var11, var14));
                  if (var3 < 0L) {
                     break;
                  }

                  if (var3 <= 0L) {
                     return;
                  }

                  if (var3 < 0L) {
                     break label25;
                  }
               }
            }
         }

         var5.close();
         this.ä<invokedynamic>(this, new class_2960(true.j<invokedynamic>(28622, 3148024938250999932L ^ var3), true.j<invokedynamic>(22558, 134343974488125349L ^ var3)), 8750364046603076603L, var3);
         class_2960 var10001 = this.Ä<invokedynamic>(this, 8750364046603076603L, var3);
         Intrinsics.checkNotNull(var10001);
         this.d(new Object[]{var10001, var8});
         return;
      }
   }

   private final void d(Object[] var1) {
      class_2960 var3 = (class_2960)var1[0];
      class_1011 var2 = (class_1011)var1[1];
      class_310.method_1551().execute(aY::e);
   }

   private final void e(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final void a(@NotNull String var1, float var2, long var3, float var5, @NotNull Color var6) {
      var3 = k ^ var3;
      long var7 = var3 ^ 6903409043229L;
      Intrinsics.checkNotNullParameter(var1, true.j<invokedynamic>(174, 4370864487006468012L ^ var3));
      Intrinsics.checkNotNullParameter(var6, true.j<invokedynamic>(3032, 6853995401113173200L ^ var3));
      this.f(new Object[]{var1, var2, var5, var6, true, var7});
   }

   public final void b(@NotNull String var1, long var2, float var4, float var5, @NotNull Color var6) {
      var2 = k ^ var2;
      long var7 = var2 ^ 70205901911015L;
      Intrinsics.checkNotNullParameter(var1, true.j<invokedynamic>(28769, 4035784491384918932L ^ var2));
      Intrinsics.checkNotNullParameter(var6, true.j<invokedynamic>(4578, 8220261411368710673L ^ var2));
      this.f(new Object[]{var1, var4, var5, var6, false, var7});
   }

   private final void f(Object[] var1) {
      String var8 = (String)var1[0];
      float var5 = (Float)var1[1];
      float var7 = (Float)var1[2];
      Color var2 = (Color)var1[3];
      boolean var6 = (Boolean)var1[4];
      long var3 = (Long)var1[5];
      var3 = k ^ var3;
      long var9 = var3 ^ 122556282185470L;
      long var11 = var3 ^ 117584665777784L;
      long var13 = var3 ^ 63206857401886L;
      int var20 = Math.min(true.x<invokedynamic>(22405, 8068534187725619441L ^ var3), var2.getAlpha());

      aY var10000;
      class_4587 var10001;
      String var10002;
      float var10003;
      float var10004;
      Color var10005;
      Color var10006;
      Color var10007;
      byte var10008;
      byte var10009;
      byte var10010;
      int var10011;
      label17: {
         try {
            var10000 = this;
            var10001 = 5678482764885609257L.I<invokedynamic>(5678482764885609257L, var3).a(new Object[]{var11}).a(new Object[]{var13});
            Intrinsics.checkNotNull(var10001);
            var10002 = var8;
            var10003 = var5;
            var10004 = var7;
            var10005 = var2;
            var10006 = new Color;
            var10007 = var10006;
            var10008 = 0;
            var10009 = 0;
            var10010 = 0;
            if (var20 == -1) {
               var10011 = var2.getAlpha();
               break label17;
            }
         } catch (NullPointerException var21) {
            throw var21.ã<invokedynamic>(var21, 5661434600272882473L, var3);
         }

         var10011 = var20;
      }

      var10007.<init>(var10008, var10009, var10010, var10011);
      Color var16 = var10006;
      Color var17 = var10005;
      float var18 = var10004;
      float var19 = var10003;
      var10000.e(new Object[]{var10001, var10002, var9, var19, var18, var17, var16, var6});
   }

   private final void g(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public final float a(long var1, @NotNull String var3) {
      var1 = k ^ var1;
      long var4 = var1 ^ 134067073481804L;
      Intrinsics.checkNotNullParameter(var3, true.j<invokedynamic>(174, 4370792245074792792L ^ var1));
      return (float)this.a(new Object[]{var3, var4}).getWidth() / 2.0F;
   }

   public final float a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = k ^ var2;
      long var4 = var2 ^ 58136376745161L;
      return (float)this.a(new Object[]{"W", var4}).getHeight() / 2.0F;
   }

   private final Rectangle2D a(Object[] var1) {
      String var4 = (String)var1[0];
      long var2 = (Long)var1[1];
      var2 = k ^ var2;
      FontMetrics var10000 = this.Ä<invokedynamic>(this, -5576399410319484568L, var2);
      Intrinsics.checkNotNull(var10000);
      Rectangle2D var5 = var10000.getStringBounds(var4, (Graphics)this.Ä<invokedynamic>(this, -5521217153489568542L, var2));
      Intrinsics.checkNotNullExpressionValue(var5, true.j<invokedynamic>(14074, 4732359448780573512L ^ var2));
      return var5;
   }

   private final void h(Object[] var1) throws ArrayIndexOutOfBoundsException {
      class_4587 var7 = (class_4587)var1[0];
      int var3 = (Integer)var1[1];
      long var5 = (Long)var1[2];
      float var4 = (Float)var1[3];
      float var2 = (Float)var1[4];
      var5 = k ^ var5;
      FontMetrics var10000 = this.Ä<invokedynamic>(this, 463457184231796122L, var5);
      Intrinsics.checkNotNull(var10000);
      Rectangle2D var8 = var10000.getStringBounds(String.valueOf((char)var3), (Graphics)this.Ä<invokedynamic>(this, 545661038825916432L, var5));
      float var10004 = this.Ä<invokedynamic>(this, 562322762946620295L, var5)[var3 - this.Ä<invokedynamic>(this, 463772050044768003L, var5)];
      float var10005 = this.Ä<invokedynamic>(this, 435666452776383574L, var5)[var3 - this.Ä<invokedynamic>(this, 463772050044768003L, var5)];
      float var10006 = (float)var8.getWidth();
      float var10007 = (float)var8.getHeight();
      FontMetrics var10008 = this.Ä<invokedynamic>(this, 463457184231796122L, var5);
      Intrinsics.checkNotNull(var10008);
      this.i(new Object[]{var7, var4, var2, var10004, var10005, var10006, var10007 + (float)var10008.getMaxDescent() + 1.0F});
   }

   private final void i(Object[] var1) {
      class_4587 var5 = (class_4587)var1[0];
      float var2 = (Float)var1[1];
      float var3 = (Float)var1[2];
      float var4 = (Float)var1[3];
      float var8 = (Float)var1[4];
      float var7 = (Float)var1[5];
      float var6 = (Float)var1[6];
      Matrix4f var9 = var5.method_23760().method_23761();
      float var10 = 0.0039063F;
      class_289 var11 = class_289.method_1348();
      class_287 var12 = var11.method_1349();
      var12.method_22918(var9, var2 + 0.0F, var3 + var6, 0.0F).method_22913((var4 + 0.0F) * var10, (var8 + var6) * var10).method_1344();
      var12.method_22918(var9, var2 + var7, var3 + var6, 0.0F).method_22913((var4 + var7) * var10, (var8 + var6) * var10).method_1344();
      var12.method_22918(var9, var2 + var7, var3 + 0.0F, 0.0F).method_22913((var4 + var7) * var10, (var8 + 0.0F) * var10).method_1344();
      var12.method_22918(var9, var2 + 0.0F, var3 + 0.0F, 0.0F).method_22913((var4 + 0.0F) * var10, (var8 + 0.0F) * var10).method_1344();
   }

   private final class_1011 a(Object[] var1) {
      String var2 = (String)var1[0];

      class_1011 var3;
      try {
         byte[] var6 = Base64.decodeBase64(var2);
         ByteArrayInputStream var4 = new ByteArrayInputStream(var6);
         var3 = class_1011.method_4309((InputStream)var4);
      } catch (IOException var5) {
         var5.printStackTrace();
         var3 = (class_1011)null;
      }

      return var3;
   }

   private static final void e(class_2960 var0, class_1011 var1) {
      long var2 = k ^ 63545234958092L;
      Intrinsics.checkNotNullParameter(var0, true.j<invokedynamic>(8816, 6859767208913558195L ^ var2));
      Intrinsics.checkNotNullParameter(var1, true.j<invokedynamic>(6957, 1990757440521921514L ^ var2));
      class_310.method_1551().method_1531().method_4616(var0, (class_1044)(new class_1043(var1)));
   }

   private static final class_5944 a() {
      return class_757.method_34542();
   }

   static {
      long var11 = k ^ 131027785810851L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var14 = 1; var14 < 8; ++var14) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[16];
      int var18 = 0;
      String var17 = "\u0097U}n\u0087ÍB\u008fû¯iû{\u0017\u000b\u0085\u0010çÁvbpÃþXõ£\t~Î\u009c\u0001Ã Êá9\u0000\u0085u\u008fÊ\u000b+!tÞUî/Ñ\u0002âÈào\u008ah\u0094H<\u0093ÌcIL\u0010\rT\u000b#«l°XÜÎ½\u009fÙn:ØXè¬o\tÆ;\u0099\u009eÜ'\u001b\u0011\u000f\u0083®kè°\u0088tóê\u008f¤\u0010)ÂäUÍ\u0005\u0010vïp¼\u0095òÍt¶\u00933Þµ«ÂD\u0092Zè\u0016U3³¢\u0007G/õ\u0010\u009dÔ\u0000ýò\u0003CFM*À}0&í\u009bµPZ®©°ûW±\u0001Ü`>õUo\u009d®}\bMÕOxÁ¶ãjL\u009cw\u009dø}ùïóÌ®1\u001aTK¹\rq®7.SÛs\u009aõ´\u0089rV\u0097FkÍK\u0017©É0@\rä»Ú<N¤ÖåMÁÓ\u008d\u001bN3\u009a\u0005\u009cß<K\u001f\u007f%0µEÜ\u0093\u0086]ÀA/\u000el[W6 \u000e\u008d\"\u0081µuÚQ\r,Ós|j\bbî¾5§/$H\u009aÑ\u0002 Q\u0010\u0011]m\u0010xÐ¬Ï\u00adtç¢\u0005pèl\u0017ã\u0006\u0013@Ä\u00173\u0003H\u000e\u001b¥ç)sÛ\u008dï\u001d©\u0091Ð8^\u009b#ù¥F\u0000/nbOµåh@\u0001¯',\r'Dç&ÙÚ\u0090ÄÜ+t\u0015+\u0080_\u000fà¾ú\u0096\u0090uG5å\u0018 ú\u009dv\u0004\u0081i\u001cx\u0010Ë[:8óE#Ã$p\u009eÁ\u0085 \u0010BÌn\u009c\u00025EU,Í2:\u000fÏÄu0\u00110^\u009e\rD©\u008b,$G\n'4\u0091\u0016E\u0091L\u008d\u001fQ\u000eñPÝ\u008dF7×\u0083\u0000F\\Õ¢ñ:\u0000öEq^6Ö>¥\u0086(¼[÷_üb=Q\u008a£e\"\">·µM^ì$«q¶l\f\u0001²£ßaÌÜ©\u0085+\u008e·Ì\u0085\u0085\u0018*q\u001dºâ\u009dS·I\u0010\u0006E\u0011ÍR¶\u0092úu\u0086\u008dã\u0005|";
      int var19 = "\u0097U}n\u0087ÍB\u008fû¯iû{\u0017\u000b\u0085\u0010çÁvbpÃþXõ£\t~Î\u009c\u0001Ã Êá9\u0000\u0085u\u008fÊ\u000b+!tÞUî/Ñ\u0002âÈào\u008ah\u0094H<\u0093ÌcIL\u0010\rT\u000b#«l°XÜÎ½\u009fÙn:ØXè¬o\tÆ;\u0099\u009eÜ'\u001b\u0011\u000f\u0083®kè°\u0088tóê\u008f¤\u0010)ÂäUÍ\u0005\u0010vïp¼\u0095òÍt¶\u00933Þµ«ÂD\u0092Zè\u0016U3³¢\u0007G/õ\u0010\u009dÔ\u0000ýò\u0003CFM*À}0&í\u009bµPZ®©°ûW±\u0001Ü`>õUo\u009d®}\bMÕOxÁ¶ãjL\u009cw\u009dø}ùïóÌ®1\u001aTK¹\rq®7.SÛs\u009aõ´\u0089rV\u0097FkÍK\u0017©É0@\rä»Ú<N¤ÖåMÁÓ\u008d\u001bN3\u009a\u0005\u009cß<K\u001f\u007f%0µEÜ\u0093\u0086]ÀA/\u000el[W6 \u000e\u008d\"\u0081µuÚQ\r,Ós|j\bbî¾5§/$H\u009aÑ\u0002 Q\u0010\u0011]m\u0010xÐ¬Ï\u00adtç¢\u0005pèl\u0017ã\u0006\u0013@Ä\u00173\u0003H\u000e\u001b¥ç)sÛ\u008dï\u001d©\u0091Ð8^\u009b#ù¥F\u0000/nbOµåh@\u0001¯',\r'Dç&ÙÚ\u0090ÄÜ+t\u0015+\u0080_\u000fà¾ú\u0096\u0090uG5å\u0018 ú\u009dv\u0004\u0081i\u001cx\u0010Ë[:8óE#Ã$p\u009eÁ\u0085 \u0010BÌn\u009c\u00025EU,Í2:\u000fÏÄu0\u00110^\u009e\rD©\u008b,$G\n'4\u0091\u0016E\u0091L\u008d\u001fQ\u000eñPÝ\u008dF7×\u0083\u0000F\\Õ¢ñ:\u0000öEq^6Ö>¥\u0086(¼[÷_üb=Q\u008a£e\"\">·µM^ì$«q¶l\f\u0001²£ßaÌÜ©\u0085+\u008e·Ì\u0085\u0085\u0018*q\u001dºâ\u009dS·I\u0010\u0006E\u0011ÍR¶\u0092úu\u0086\u008dã\u0005|".length();
      char var16 = 16;
      int var24 = -1;

      label54:
      while(true) {
         ++var24;
         String var25 = var17.substring(var24, var24 + var16);
         int var10001 = -1;

         while(true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = a(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     l = var20;
                     m = new String[16];
                     q = new HashMap(13);
                     Cipher var0;
                     Cipher var27 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var38 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var27.init(2, var38.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[8];
                     int var3 = 0;
                     String var4 = "\u0092\u0087àØ½Ò,-Å`\u008b¿5W36V'©nL2Áb®\u001b8\u0087\u0011F¡Ï\u009e$p\u0095!ö\tþ§¯ã²®\u008eN\u0007";
                     int var5 = "\u0092\u0087àØ½Ò,-Å`\u008b¿5W36V'©nL2Áb®\u001b8\u0087\u0011F¡Ï\u009e$p\u0095!ö\tþ§¯ã²®\u008eN\u0007".length();
                     int var2 = 0;

                     label36:
                     while(true) {
                        var10001 = var2;
                        var2 += 8;
                        byte[] var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                        long[] var28 = var6;
                        var10001 = var3++;
                        long var39 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                        byte var43 = -1;

                        while(true) {
                           long var8 = var39;
                           byte[] var10 = var0.doFinal(new byte[]{(byte)((int)(var8 >>> 56)), (byte)((int)(var8 >>> 48)), (byte)((int)(var8 >>> 40)), (byte)((int)(var8 >>> 32)), (byte)((int)(var8 >>> 24)), (byte)((int)(var8 >>> 16)), (byte)((int)(var8 >>> 8)), (byte)((int)var8)});
                           long var45 = ((long)var10[0] & 255L) << 56 | ((long)var10[1] & 255L) << 48 | ((long)var10[2] & 255L) << 40 | ((long)var10[3] & 255L) << 32 | ((long)var10[4] & 255L) << 24 | ((long)var10[5] & 255L) << 16 | ((long)var10[6] & 255L) << 8 | (long)var10[7] & 255L;
                           switch (var43) {
                              case 0:
                                 var28[var10001] = var45;
                                 if (var2 >= var5) {
                                    o = var6;
                                    p = new Integer[8];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "Nq@\u008e\u0096æõ\u0013\u0000ý^z9ÝtÔ";
                                 var5 = "Nq@\u008e\u0096æõ\u0013\u0000ý^z9ÝtÔ".length();
                                 var2 = 0;
                           }

                           var10001 = var2;
                           var2 += 8;
                           var7 = var4.substring(var10001, var2).getBytes("ISO-8859-1");
                           var28 = var6;
                           var10001 = var3++;
                           var39 = ((long)var7[0] & 255L) << 56 | ((long)var7[1] & 255L) << 48 | ((long)var7[2] & 255L) << 40 | ((long)var7[3] & 255L) << 32 | ((long)var7[4] & 255L) << 24 | ((long)var7[5] & 255L) << 16 | ((long)var7[6] & 255L) << 8 | (long)var7[7] & 255L;
                           var43 = 0;
                        }
                     }
                  }

                  var16 = var17.charAt(var24);
                  break;
               default:
                  var20[var18++] = var36;
                  if ((var24 += var16) < var19) {
                     var16 = var17.charAt(var24);
                     continue label54;
                  }

                  var17 = "\u0092o\u0083\f÷ýB\u0098\u0010rTdjÑ\u0080¬\u0018\u001c!\u001asn\u000b0Ò¶¢-á\u0016È¦ÐÍñÝá- \u001c2";
                  var19 = "\u0092o\u0083\f÷ýB\u0098\u0010rTdjÑ\u0080¬\u0018\u001c!\u001asn\u000b0Ò¶¢-á\u0016È¦ÐÍñÝá- \u001c2".length();
                  var16 = 16;
                  var24 = -1;
            }

            ++var24;
            var25 = var17.substring(var24, var24 + var16);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 4032;
      if (m[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = n.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("aY", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = l[var5].getBytes("ISO-8859-1");
         m[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return m[var5];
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
         throw new RuntimeException("aY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 6305;
      if (p[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = o[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = q.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("aY", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         p[var3] = var15;
      }

      return p[var3];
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
         throw new RuntimeException("aY" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Well well well Look who is here";
   }
}
