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
import org.jetbrains.annotations.NotNull;

public final class Q extends N {
   private final bN a;
   private float b;
   private i c;
   private boolean d;
   private boolean e;
   private boolean f;
   private boolean g;
   private float h;
   private float i;
   private float j;
   private float k;
   private static final long l = d2.a(2376501173981552511L, -1188023967182388391L, MethodHandles.lookup().lookupClass()).a(254739441960664L);
   private static final String[] p;
   private static final String[] q;
   private static final Map r = new HashMap(13);
   private static final long[] s;
   private static final Integer[] t;
   private static final Map u;
   private static String TrilliumINC;

   public Q(@NotNull bN var1, float var2, float var3, byte var4, float var5, long var6, float var8) {
      long var9 = ((long)var4 << 56 | var6 << 8 >>> 8) ^ l;
      long var10001 = var9 ^ 68658341027351L;
      long var11 = (var9 ^ 68658341027351L) >>> 8;
      int var13 = (int)(var10001 << 56 >>> 56);
      long var14 = var9 ^ 44069135622588L;
      long var16 = var9 ^ 20965249666057L;
      Intrinsics.checkNotNullParameter(var1, true.t<invokedynamic>(844, 9199200578677786124L ^ var9));
      super(var1, var11, (byte)var13, var2, var3, var5, var8);
      this.a = var1;
      this.ä<invokedynamic>(this, 0.3F, -4847933099385259041L, var9);
      this.ä<invokedynamic>(this, new i(500.0F, false, -4850718296288601738L.I<invokedynamic>(-4850718296288601738L, var9), var16), -4835694372006020396L, var9);
      this.ä<invokedynamic>(this, this.e(new Object[]{(Color)this.Ä<invokedynamic>(this, -4813330241985851328L, var9).a(new Object[]{var14})}), -4853491631781287016L, var9);
      this.ä<invokedynamic>(this, this.h(new Object[]{(Color)this.Ä<invokedynamic>(this, -4813330241985851328L, var9).a(new Object[]{var14})}), -4842750750339062804L, var9);
      this.ä<invokedynamic>(this, this.f(new Object[]{(Color)this.Ä<invokedynamic>(this, -4813330241985851328L, var9).a(new Object[]{var14})}), -4798200190865954744L, var9);
      this.ä<invokedynamic>(this, 1.0F - this.g(new Object[]{(Color)this.Ä<invokedynamic>(this, -4813330241985851328L, var9).a(new Object[]{var14})}), -4843984773302101631L, var9);
   }

   public final i a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = l ^ var2;
      return this.Ä<invokedynamic>(this, 6533377591885192347L, var2);
   }

   public final void a(long var1, @NotNull i var3) {
      var1 = l ^ var1;
      Intrinsics.checkNotNullParameter(var3, true.t<invokedynamic>(17165, 1406959211262854219L ^ var1));
      this.ä<invokedynamic>(this, var3, -80118988381423405L, var1);
   }

   public final boolean c(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = l ^ var2;
      return this.Ä<invokedynamic>(this, -411439106789868339L, var2);
   }

   public final void l(Object[] var1) {
      long var2 = (Long)var1[0];
      boolean var4 = (Boolean)var1[1];
      var2 = l ^ var2;
      this.ä<invokedynamic>(this, var4, 788703424436898933L, var2);
   }

   private final void m(Object[] var1) {
      float var6 = (Float)var1[0];
      float var2 = (Float)var1[1];
      float var3 = (Float)var1[2];
      long var4 = (Long)var1[3];
      var4 = l ^ var4;
      long var7 = var4 ^ 63746767381462L;
      long var9 = var4 ^ 134129616916915L;
      long var11 = var4 ^ 110647499898840L;
      long var13 = var4 ^ 70260293612349L;
      long var15 = var4 ^ 6888564414557L;
      long var17 = var4 ^ 48508931861302L;
      long var19 = var4 ^ 81444636851702L;
      long var21 = var4 ^ 107846059190849L;
      long var23 = var4 ^ 37632155763601L;
      long var25 = var4 ^ 88599013903570L;
      long var27 = var4 ^ 136779888782620L;
      long var29 = var4 ^ 7898286246275L;
      bD var10000 = -5896394246203750668L.I<invokedynamic>(-5896394246203750668L, var4);
      float var10001 = this.a((Object[])(new Object[]{var11})) - 5.0F;
      float var10004 = this.a((Object[])(new Object[]{var11})) + this.c(new Object[]{var15}) + 5.0F;
      float var31 = this.b(new Object[]{var27}) + this.d(new Object[]{var29}) + 1.5F;
      var10000.l(new Object[]{var10001, var23, var2, var10004, Math.min(var3, var31)});
      var10000 = -5896394246203750668L.I<invokedynamic>(-5896394246203750668L, var4);
      var10001 = this.a((Object[])(new Object[]{var11})) - 0.5F;
      float var10002 = this.b(new Object[]{var27}) + 14.5F;
      float var10003 = this.a((Object[])(new Object[]{var11})) + this.c(new Object[]{var15}) + 0.5F;
      float var10005 = this.b(new Object[]{var27}) + 15.0F + 125.0F;
      Color var33 = -5882120759681216368L.I<invokedynamic>(-5882120759681216368L, var4);
      Intrinsics.checkNotNullExpressionValue(var33, true.t<invokedynamic>(17820, 5408937365994836575L ^ var4));
      var10000.c(var10001, var10002, var10003, var25, var10005, ab.a(var7, var33, var6 * 0.3F), 0.0F);
      var10000 = -5896394246203750668L.I<invokedynamic>(-5896394246203750668L, var4);
      var10001 = this.a((Object[])(new Object[]{var11})) - 1.0F;
      var10002 = this.b(new Object[]{var27}) + 14.0F;
      var10003 = this.a((Object[])(new Object[]{var11})) + this.c(new Object[]{var15}) + 1.0F;
      var10005 = this.b(new Object[]{var27}) + 15.5F + 125.0F;
      var33 = -5882120759681216368L.I<invokedynamic>(-5882120759681216368L, var4);
      Intrinsics.checkNotNullExpressionValue(var33, true.t<invokedynamic>(31740, 5096625084543577141L ^ var4));
      var10000.c(var10001, var10002, var10003, var25, var10005, ab.a(var7, var33, var6 * 0.2F), 0.0F);
      var10000 = -5896394246203750668L.I<invokedynamic>(-5896394246203750668L, var4);
      var10001 = this.a((Object[])(new Object[]{var11})) - 1.5F;
      var10002 = this.b(new Object[]{var27}) + 13.5F;
      var10003 = this.a((Object[])(new Object[]{var11})) + this.c(new Object[]{var15}) + 1.5F;
      var10005 = this.b(new Object[]{var27}) + 16.0F + 125.0F;
      var33 = -5882120759681216368L.I<invokedynamic>(-5882120759681216368L, var4);
      Intrinsics.checkNotNullExpressionValue(var33, true.t<invokedynamic>(31740, 5096625084543577141L ^ var4));
      var10000.c(var10001, var10002, var10003, var25, var10005, ab.a(var7, var33, var6 * 0.1F), 0.0F);
      -5896394246203750668L.I<invokedynamic>(-5896394246203750668L, var4).b(this.a((Object[])(new Object[]{var11})), this.b(new Object[]{var27}) + 15.0F, this.a((Object[])(new Object[]{var11})) + this.c(new Object[]{var15}), var19, this.b(new Object[]{var27}) + 15.0F + 125.0F, ab.a(var7, ab.a(new Object[]{0, var17}), var6));
      var10000 = -5896394246203750668L.I<invokedynamic>(-5896394246203750668L, var4);
      var10001 = this.a((Object[])(new Object[]{var11})) + 5.0F;
      var10003 = this.b(new Object[]{var27}) + 20.0F;
      var10004 = this.a((Object[])(new Object[]{var11})) + this.c(new Object[]{var15}) - 5.0F;
      var10005 = this.b(new Object[]{var27}) + 20.0F + 70.0F;
      var33 = Color.getHSBColor(this.e(new Object[]{(Color)this.Ä<invokedynamic>(this, -5786410461843766591L, var4).a(new Object[]{var13})}), 1.0F, 1.0F);
      Intrinsics.checkNotNullExpressionValue(var33, true.t<invokedynamic>(32293, 177152807975528928L ^ var4));
      var10000.a(var9, var10001, var10003, var10004, var10005, var33, var6);
      -5896394246203750668L.I<invokedynamic>(-5896394246203750668L, var4).b(this.a((Object[])(new Object[]{var11})) + 5.0F + (this.c(new Object[]{var15}) - 10.0F) * this.Ä<invokedynamic>(this, -5771281922801911095L, var4), this.b(new Object[]{var27}) + 20.0F + 70.0F * this.Ä<invokedynamic>(this, -5888559379483571456L, var4), var21, 3.0F, ab.a(var7, ab.a(new Object[]{true.f<invokedynamic>(8768, 7880095257641536078L ^ var4), var17}), var6));
      -5896394246203750668L.I<invokedynamic>(-5896394246203750668L, var4).b(this.a((Object[])(new Object[]{var11})) + 5.0F + (this.c(new Object[]{var15}) - 10.0F) * this.Ä<invokedynamic>(this, -5771281922801911095L, var4), this.b(new Object[]{var27}) + 20.0F + 70.0F * this.Ä<invokedynamic>(this, -5888559379483571456L, var4), var21, 2.5F, ab.a(var7, ab.a(new Object[]{5, var17}), var6));
   }

   public void k(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final void n(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void f(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void g(Object[] var1) {
      double var2 = (Double)var1[0];
      double var4 = (Double)var1[1];
      int var8 = (Integer)var1[2];
      long var6 = (Long)var1[3];
      this.ä<invokedynamic>(this, false, -8048981416587852876L, var6);
      this.ä<invokedynamic>(this, false, -8042550647036697028L, var6);
      this.ä<invokedynamic>(this, false, -8048720550395982648L, var6);
   }

   private final float e(Object[] var1) {
      Color var2 = (Color)var1[0];
      return Color.RGBtoHSB(var2.getRed(), var2.getGreen(), var2.getBlue(), (float[])null)[0];
   }

   private final float f(Object[] var1) {
      Color var2 = (Color)var1[0];
      return Color.RGBtoHSB(var2.getRed(), var2.getGreen(), var2.getBlue(), (float[])null)[1];
   }

   private final float g(Object[] var1) {
      Color var2 = (Color)var1[0];
      return Color.RGBtoHSB(var2.getRed(), var2.getGreen(), var2.getBlue(), (float[])null)[2];
   }

   private final float h(Object[] var1) {
      Color var2 = (Color)var1[0];
      return (float)var2.getAlpha() / 255.0F;
   }

   private final boolean d(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean e(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean f(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean g(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean h(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean i(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var11 = l ^ 27983705529048L;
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
      String var17 = "úÕí_Ó¥@Ð1tï Zö¦¯»8¬Ë¾µ~\u0012^ñ\u007føB\u0086\\\b)ÏÖ\u009eñ\u008e\u0016Þò\u0015k,±PÌÎú·¼L¶uÎ:fÈ@4¸\u0000¨e\tK»c³\u0003.ou\u009aÎU9ô~4\u0083hN\"ühb\u0002\u00109\fÅ7ù\u0013ÿc(¶ùðêÊäØ°Êïã£\u009f#!\u009eo1-ù\u0095ªæ\u001b*\u0007Ç¥\u0013\u000b¸ª$ªþýï\toI\u008e\r\u009e\u0084\u0081dèÑA¡÷©«|ßwì\u0087Y\u001a\fË dvÔ}\u0084\u0019Ì\u00ad\u0011\u0088\u009f\u0012E\u00177h_8ÏÔ¬u\u0091\u0095êP\"*bÝ\\Ú\u0096YààÄ\u0089\u0012qÕ%ÁVÃ\u0018\u001d¡ù\u000b\u0012M\u000b\u009a\u000eÅ¨\u0089ñp\u0083öoÊ\u0012¾Ã\u001cøê§û:D\b\u0090³\u001am\\*\u0006\u001bc[¶Ô®A\u0098\u0095¾K\u0083\u0083!`\u0003\u009aÕ!g±ÓW\u0096b¨\u0096Á6_þßë¢ñAõãc\u0010Pú\u0088{6\u009c\u008e ÿ¦&¬\u0003½ÒË\u0010¼wN668M\u008aMV\u008fkþRÈ\u0018\u0010µ[\u009dÙî\u009dGXÿq*\u001cpø;Ñ\u0010\u0080\u00adÌ=T\u0014CÊ\u0099UX·\u000fWò;¨p6\t{\u009d\u008fGâ¾åL¶ãÐ8\b\u0015èK¡\u0016Y¿vý-Â=¼¯\u0007ü\u001b\u00193\u0015\n¦/Qd)`\u0001\u0084/\u009cÑ©2\u0084¿\u008a\u0007\u0018F\u0019\u0092Å\u0012¿ÍG\u009eî\u0096\u009bT\u008ey)\u0002\u001cÕQ,©Öwå\\~öK£`Á\u0081<\u009c®Þ\\ñÑwBnið¼ÊØàÅ\u009bs\u001e'@w¨N\"Aq]\u0095\u001f·c¼ÿ¹MãÝÔâgB?k¢<éí2F/Ç\u0095di¯\u0004V_f>D<DÍË£OUc\u001cü}\u0014\bç\u0082J9\u0010\f¬H\u0081Tßs\u0096IWO(D\u0002R\u001a\u0010ZÈs¸\u0006ä3\u008eKB\u0088¾J\u0087À¨\u0010º\u00910@îYG\u0010ûO\u0003þ:có\u0094";
      int var19 = "úÕí_Ó¥@Ð1tï Zö¦¯»8¬Ë¾µ~\u0012^ñ\u007føB\u0086\\\b)ÏÖ\u009eñ\u008e\u0016Þò\u0015k,±PÌÎú·¼L¶uÎ:fÈ@4¸\u0000¨e\tK»c³\u0003.ou\u009aÎU9ô~4\u0083hN\"ühb\u0002\u00109\fÅ7ù\u0013ÿc(¶ùðêÊäØ°Êïã£\u009f#!\u009eo1-ù\u0095ªæ\u001b*\u0007Ç¥\u0013\u000b¸ª$ªþýï\toI\u008e\r\u009e\u0084\u0081dèÑA¡÷©«|ßwì\u0087Y\u001a\fË dvÔ}\u0084\u0019Ì\u00ad\u0011\u0088\u009f\u0012E\u00177h_8ÏÔ¬u\u0091\u0095êP\"*bÝ\\Ú\u0096YààÄ\u0089\u0012qÕ%ÁVÃ\u0018\u001d¡ù\u000b\u0012M\u000b\u009a\u000eÅ¨\u0089ñp\u0083öoÊ\u0012¾Ã\u001cøê§û:D\b\u0090³\u001am\\*\u0006\u001bc[¶Ô®A\u0098\u0095¾K\u0083\u0083!`\u0003\u009aÕ!g±ÓW\u0096b¨\u0096Á6_þßë¢ñAõãc\u0010Pú\u0088{6\u009c\u008e ÿ¦&¬\u0003½ÒË\u0010¼wN668M\u008aMV\u008fkþRÈ\u0018\u0010µ[\u009dÙî\u009dGXÿq*\u001cpø;Ñ\u0010\u0080\u00adÌ=T\u0014CÊ\u0099UX·\u000fWò;¨p6\t{\u009d\u008fGâ¾åL¶ãÐ8\b\u0015èK¡\u0016Y¿vý-Â=¼¯\u0007ü\u001b\u00193\u0015\n¦/Qd)`\u0001\u0084/\u009cÑ©2\u0084¿\u008a\u0007\u0018F\u0019\u0092Å\u0012¿ÍG\u009eî\u0096\u009bT\u008ey)\u0002\u001cÕQ,©Öwå\\~öK£`Á\u0081<\u009c®Þ\\ñÑwBnið¼ÊØàÅ\u009bs\u001e'@w¨N\"Aq]\u0095\u001f·c¼ÿ¹MãÝÔâgB?k¢<éí2F/Ç\u0095di¯\u0004V_f>D<DÍË£OUc\u001cü}\u0014\bç\u0082J9\u0010\f¬H\u0081Tßs\u0096IWO(D\u0002R\u001a\u0010ZÈs¸\u0006ä3\u008eKB\u0088¾J\u0087À¨\u0010º\u00910@îYG\u0010ûO\u0003þ:có\u0094".length();
      char var16 = 'X';
      int var24 = -1;

      label54:
      while(true) {
         ++var24;
         String var25 = var17.substring(var24, var24 + var16);
         int var10001 = -1;

         while(true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = b(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     p = var20;
                     q = new String[13];
                     u = new HashMap(13);
                     Cipher var0;
                     Cipher var27 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var38 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var27.init(2, var38.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[10];
                     int var3 = 0;
                     String var4 = "}P\u009c·\u008fG¥cR8ÜC\u0012\u001d?o\u001eÄùÛ\u001b\u008c1\u0089\"g¬lÌËÙ·§\u0003<K\u0083\nå\u0003z>Æ\u001a\u0004QLG^\u0083ç«\u0088\u0092Iå\u0083\rÌGnv\u0004ý";
                     int var5 = "}P\u009c·\u008fG¥cR8ÜC\u0012\u001d?o\u001eÄùÛ\u001b\u008c1\u0089\"g¬lÌËÙ·§\u0003<K\u0083\nå\u0003z>Æ\u001a\u0004QLG^\u0083ç«\u0088\u0092Iå\u0083\rÌGnv\u0004ý".length();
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
                                    s = var6;
                                    t = new Integer[10];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = "#+ù\bøm9\u009d\u000f\u0003û¼ê´hk";
                                 var5 = "#+ù\bøm9\u009d\u000f\u0003û¼ê´hk".length();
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

                  var17 = "\u0083+\u001d\u0095\u0099´\u0098\u0006¨Ý±F¾\u0014\u0012Ò\u00174\u0090\u0081I¥W\u0088\u009e>ÕXô2\rï\u001fñ|z\fëxx\u0010àå yYY\u0085\tBºn\u000etSÖÞ";
                  var19 = "\u0083+\u001d\u0095\u0099´\u0098\u0006¨Ý±F¾\u0014\u0012Ò\u00174\u0090\u0081I¥W\u0088\u009e>ÕXô2\rï\u001fñ|z\fëxx\u0010àå yYY\u0085\tBºn\u000etSÖÞ".length();
                  var16 = '(';
                  var24 = -1;
            }

            ++var24;
            var25 = var17.substring(var24, var24 + var16);
            var10001 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 31066;
      if (q[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = r.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               r.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("Q", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = p[var5].getBytes("ISO-8859-1");
         q[var5] = b(((Cipher)var4[0]).doFinal(var9));
      }

      return q[var5];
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
         throw new RuntimeException("Q" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 18065;
      if (t[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = s[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = u.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               u.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("Q", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         t[var3] = var15;
      }

      return t[var3];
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
         throw new RuntimeException("Q" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "WelmerSalatin wos hur";
   }
}
