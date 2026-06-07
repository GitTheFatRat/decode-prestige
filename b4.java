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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.class_1792;
import net.minecraft.class_2338;
import net.minecraft.class_3965;
import org.jetbrains.annotations.NotNull;

public final class b4 extends bW {
   public static final k a;
   private final bQ b;
   private final bM e;
   private final bM c;
   private final bM d;
   private final bM f;
   private final bM g;
   private final bM h;
   private final cZ i;
   private class_2338 j;
   private float k;
   private static boolean l;
   private static final long m = d2.a(5281597830342945531L, 5523796252567381847L, MethodHandles.lookup().lookupClass()).a(270154666994137L);
   private static final String[] n;
   private static final String[] o;
   private static final Map p = new HashMap(13);
   private static String TrilliumINC;

   public b4(int var1, int var2, byte var3) {
      long var4 = ((long)var1 << 32 | (long)var2 << 40 >>> 32 | (long)var3 << 56 >>> 56) ^ m;
      long var6 = var4 ^ 109870546607781L;
      long var8 = var4 ^ 23019073901648L;
      long var10 = var4 ^ 136411775949559L;
      long var12 = var4 ^ 109833144183671L;
      long var10001 = var4 ^ 67619532381581L;
      int var14 = (int)((var4 ^ 67619532381581L) >>> 48);
      int var15 = (int)(var10001 << 16 >>> 32);
      int var16 = (int)(var10001 << 48 >>> 48);
      long var17 = var4 ^ 74389828038103L;
      super(true.z<invokedynamic>(1042, 5925275265741150500L ^ var4), 4791929585107529910L.I<invokedynamic>(4791929585107529910L, var4), var10, true.z<invokedynamic>(5247, 2710689792738707781L ^ var4));
      this.b = this.a(true.z<invokedynamic>(19706, 1814973900343054806L ^ var4), 30.0F, 50.0F, var17, 0.0F, 200.0F).a(true.z<invokedynamic>(10462, 7643523403749586409L ^ var4), var8);
      this.e = this.a(true.z<invokedynamic>(21331, 2853741988104375921L ^ var4), false, var6).a(true.z<invokedynamic>(11478, 1695098866664600057L ^ var4), (short)var14, var15, (short)var16);
      this.c = this.a(true.z<invokedynamic>(6052, 1770811705617042063L ^ var4), false, var6).a(true.z<invokedynamic>(16221, 8544400823383188084L ^ var4), (short)var14, var15, (short)var16);
      this.d = this.a(true.z<invokedynamic>(21558, 1372552314017155344L ^ var4), false, var6).a(true.z<invokedynamic>(13511, 6645082184123902459L ^ var4), (short)var14, var15, (short)var16);
      this.f = this.a(true.z<invokedynamic>(20453, 1340210365993226957L ^ var4), false, var6).a(true.z<invokedynamic>(10793, 8236178649769506573L ^ var4), (short)var14, var15, (short)var16);
      this.g = this.a(true.z<invokedynamic>(7972, 8500560450824127026L ^ var4), false, var6).a(true.z<invokedynamic>(31557, 7568937979341383285L ^ var4), (short)var14, var15, (short)var16);
      this.h = this.a(true.z<invokedynamic>(12954, 1994349773389098923L ^ var4), false, var6).a(true.z<invokedynamic>(20228, 3128193885659042343L ^ var4), (short)var14, var15, (short)var16);
      this.i = new cZ(var12);
   }

   public void c(Object[] var1) {
      long var2 = (Long)var1[0];
      long var10001 = var2 ^ 63041136046363L;
      int var4 = (int)((var2 ^ 63041136046363L) >>> 32);
      int var5 = (int)(var10001 << 32 >>> 40);
      int var6 = (int)(var10001 << 56 >>> 56);
      long var7 = var2 ^ 29321787639601L;
      long var9 = var2 ^ 61958506472897L;
      -7335753825578407626L.I<invokedynamic>(-7335753825578407626L, var2);
      true.W<invokedynamic>(true, -7224388170953610604L, var2);
      if ((Boolean)this.Ä<invokedynamic>(this, -7215972180885485164L, var2).a(new Object[]{var7})) {
         bi var10000 = -7322289489923168809L.I<invokedynamic>(-7322289489923168809L, var2);
         bi var13 = -7322289489923168809L.I<invokedynamic>(-7322289489923168809L, var2);
         class_1792 var11 = -7314816325861908669L.I<invokedynamic>(-7314816325861908669L, var2);

         try {
            Intrinsics.checkNotNullExpressionValue(var11, true.z<invokedynamic>(19812, 1498382622492575995L ^ var2));
            var14 = var13.a(var11, var4, var5, (byte)var6);
            if (var14 == null) {
               return;
            }
         } catch (NullPointerException var12) {
            throw var12.ã<invokedynamic>(var12, -7223277103462347503L, var2);
         }

         var10000.a(new Object[]{var14, var9});
      }

   }

   public void d(Object[] var1) {
      long var2 = (Long)var1[0];
      -5007149520828659321L.I<invokedynamic>(-5007149520828659321L, var2);
      false.W<invokedynamic>(false, -4968328055071929819L, var2);
      this.ä<invokedynamic>(this, (class_2338)null, -4996867945919656864L, var2);
   }

   @aW
   public final void a(@NotNull ay param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean b(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private static final void a(b4 param0, class_3965 param1) {
      // $FF: Couldn't be decompiled
   }

   public static final boolean c(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = m ^ var1;
      return 3737873321478128374L.I<invokedynamic>(3737873321478128374L, var1);
   }

   public static final void e(Object[] var0) {
      boolean var1 = (Boolean)var0[0];
      long var2 = (Long)var0[1];
      var2 = m ^ var2;
      var1.W<invokedynamic>(var1, -311158865591809401L, var2);
   }

   static {
      long var0 = m ^ 55185050972151L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[33];
      int var7 = 0;
      String var6 = "\u0082ÓTW+hºèbù\u0012Ö\u0086A\u0015t\u0087\u0092WM\tÑ\u000fÂ8\u0085³Ék\u0000»Ñ\u0001æN\u0091>\b\u001f\u0010B¨F\u0092\u0093h¹rmn¸ÉE.ó\u0081éíYÎ\u009cÇ\u009b\u008d'µ¹òÃ\u0006\u009eòb\u0099\t\u0016\u0093ÿrá¡\u0018YÍYÙÉV\u0097)B\u001a\u0083¤¯þt\u0096õoú\u0016ÿµâ¸\u0010Æ\r[.\u0019y3/By/mµg KxÕí\u0007\u000eP\u0004`\u0081¼ð¾á\u0098'\u009fØ«\u0016Å\u0003`Á\u0002\u0014¹[3cã4Ö~\u0086}Ø³²oª\u0087ê\u0017=Ü´M\u007f2\u0017Ë5KqoD-Î¤\u00ad¹\n\u0017\u0099\u0001_\u009c©}\u008còà\u008fk%lïï\u008b\u0090\u0092B4,\u001cÐi\u0006×¼°G?¿Î¢\u0087'\u0080ì\u0010*¼è@=Ë®È(Ãh\u009c;A4|©á°oP\u000bú\u009eçäó#ÛàÂMv\u0090·\u0007ö¯Ï/ò©yÊ=«±ûòÞ \u0003\u001e©ÞoË¶§\u0087*Á¢]\u009cTå\u0010'ñ´ð\u001cÌÝ\u000fÀ\u0097¿§ù\u0002\u008f-â\u0013wçu§³\u0000!\u0080Î\u0017éZùðæHg(4áC\u009fSî\u00120ÂC3.I¸å\u0003d+ rõ\u0082ó§\u0080ùÿ\u0091\u0004¶¯\u008dm\u0095¤V\u0002}G\u0080\u001a<\u009a\u00ad³ÏÐ\u0019\u007fë÷>\u000f×Pß×}é\u008b\u0018'$Y\u0014þ~Z[#\u00184ªXêþAQ\u0015ðA\f\tQ®ÉD\\\u0093ê\u009ed#ÄY\u0010gÜ\f\u001e_\u0001\u0099;\u00ad\u000e:üGG\u001f+(\\)«¦´\u0094Î³\u0000\u0016\u0018ÀõÞ±]=î\"\u0015\u007f?©\u0090öT\r\u001bíÚ\u001eýP\u0086¢þRØ×¼h\u0003<)Y3ÝÚ\u009aõ\u00ad~°\u0017´\u0098\u00ad>ÅkBOM÷²c\u001cÀ¢îf^cî²Ä£\n\u001f\nö\u001aªÍ$I'®Hð]·ìÇ9O/h|[\u0082ÿ\f\u0003D\u0089\u0097\u0004ëÆNÑ\u0005M±ÌhB\u0007«ÌðX\u0094íÂÉqüêL;Á\u0080Ë;õ¸<Â\u0085\u0001äÍ»\u0018\u009fw·átáô\"gK\u0010\u0013uõVy¸\bl\u0085Ê\u001f¢\u000eP¥Ð³=\u0097wº K 1\u008a«.Û,¯YH\t\u0085\u009f®5\u0097\u0015?¡¤úpa§é\u001c½ÂXêpÈ¶\u0099\u009dÍ6\u0017¦\u0084¸*Æ+4\u008fìÞ\u008dK\u008aý-[b\u0005\u001c8ÈÎôTÓ\n\u001aýp×Döù\u0010Ìï\\\u0095+\u008f43ô\u008eé'\u0094¬¬4\u0018<Ù>\u00adà7\u00911?\u0092È\"\u009d2{ØN#¿\rÚ3Ê¢\u0018)Ï.k]D\u0092XOãk\u00adR \u009e²\u0095V\u009fX\u0007êqÒ\u0010î\u0004wÿ]\u009dê2\u001ebÄ&©ú\nª @·×Çto\u0093JØ8Jú\u0087>\u0012.ëJ\u000fZõÜëæáµ\n9\u0005æ\u007f¶X\u009dýÖGãjoû õ+\u0003ä?wm\u0080\u0092A)u\u0098Ðäéý öÎ\u007f\u0090Ö\u0084\u0097I:¬×¯\u009b\u0012\u0092vÅ\u0003÷¶ï\u0007¨H»\u001f\u0091yôkÀ5\u0005é0\u001eB\u0086\u008dÕ©\u0096»\u0018\u0007\u007f]\u0093ï§Û4\u009b}ÿÆ/\u0005v»¨\u0010\u0013M#5\u0082t\u0098¶\u0085õ\u0084±ê¡\u0097%\u0018·M\u009aÞ\u0004T\u00adn\u000b¤C.\"<8\u0092Ã«G\u0093\u0094n\u0094\u009685´a\u0084\u0091ÕQ©Ù\u000fäø¾\u000e¤\u0091\u009a\u008d\u0094FS7ZýZß\u0013é\rGó\u0005\u0002\u0082\u0094\bøÔ¼üÒÙeä÷\u009d<\u0081ãÃ\u00ad\u0099ÊUçö\u0010\u0017µB\u001c\u0096M\u0095>Týkî_Ó\u008d\"\u0080ç£9y\u0013wT\u0087{/\u0014ù\u0013ÛF\r« þöéf\u0090XiY\u007f¦\u0002Ú\u0081ÈqýúmW\u0096\u0012zeæ/l0ü\f¦Ð\u0083\u009b\tr[{Åp,\u001d þõ=»ÒùÈ«0ïKsçÈ\u00860P¡\u0089s\u009b#èbAÚ\u0005\u0089¨e\u009a\u0005C\u0098·bÍKi÷µ\u0003'µæ\u008dÇoí¾¡Ø\u0003Cg#¸N\u0001¨\u0015û\u0097dédÂsx½8åÎ¡o©¡h÷e8»í\u0003Ow\u001b*«Gé~S.çV»ÑßÏ\u001a\u0080äÓ\u0089\u0005¿\u0095/¢tÃÄÕ,£\u001d\u0006Ð®ù6»Ý©AvO\u009c\u0014Ð5QN\u0017åaDp\u0001B?\tû6,9ôaWë\f\u0098\u0002\u0081\u001f\u008cHà·\u00918\u00803\u0002ýÎºvÔº9\u0019z÷\u000bZ;È\u0018\u001fg\u0082?\u008b³7;\u001d¨n=ñN'YE¸á\u001a|z\u0092ø J!(\u001fª\u001f\u0098\u000f<\u009bÖÿÿ&ö\u0012\u0000\u0010ì,\u0089MÙ\u0000±Ò´±ÈN¤â¶»m\f\u0005R¾áÐû0e\u007fÁü¤Ìü\u001dµ\u00926¿\"J\u0088ß\u0012V\rõßo\\\u0088Ä\u000e-xÑ£S[kø\t3@6ïñI°t×#\u008f\u0088^Êã¹Æ:(û X{\u00118|\u0089\u0093ÐI\u008fu«\u009b£ÇZ\u0016N\u0098ï;Þ\u0086\u009b\u0007\u0090\u008c+ç\u0088#o\u0094õ\u0096ü(¹L\nK»Ý\u0089ôvºª\u0085ëê<\u008es\u0010õ\u0084\ns\u009c\u0085»\u0081Å\u0005\u0080D\u0081:×»(\u00041\\û¸8*£°\u000e\u008a\u0010Ê\u009e\u0013ö\u001c \u0091?ù\u001cú\u000fÓjv\u0017Í#\u008d\\\u000e\u009e\\\u0018Ý\u0080\u0005\u0090 °\u0087Ò·²ÈDôR\u008cjÅ«²\u001b>%^ç/Ú«\u0099\u0003\feãiÁ^õ¨\u0018\u0006\u000b%-B\u0091\u007fÄ\u001bÏ6íã\r\u001bÁ¿\u0018ê\u0090f»g¾\u0010}ªç\u000eSqá\u0089¾\u000fezà¿â\u0011";
      int var8 = "\u0082ÓTW+hºèbù\u0012Ö\u0086A\u0015t\u0087\u0092WM\tÑ\u000fÂ8\u0085³Ék\u0000»Ñ\u0001æN\u0091>\b\u001f\u0010B¨F\u0092\u0093h¹rmn¸ÉE.ó\u0081éíYÎ\u009cÇ\u009b\u008d'µ¹òÃ\u0006\u009eòb\u0099\t\u0016\u0093ÿrá¡\u0018YÍYÙÉV\u0097)B\u001a\u0083¤¯þt\u0096õoú\u0016ÿµâ¸\u0010Æ\r[.\u0019y3/By/mµg KxÕí\u0007\u000eP\u0004`\u0081¼ð¾á\u0098'\u009fØ«\u0016Å\u0003`Á\u0002\u0014¹[3cã4Ö~\u0086}Ø³²oª\u0087ê\u0017=Ü´M\u007f2\u0017Ë5KqoD-Î¤\u00ad¹\n\u0017\u0099\u0001_\u009c©}\u008còà\u008fk%lïï\u008b\u0090\u0092B4,\u001cÐi\u0006×¼°G?¿Î¢\u0087'\u0080ì\u0010*¼è@=Ë®È(Ãh\u009c;A4|©á°oP\u000bú\u009eçäó#ÛàÂMv\u0090·\u0007ö¯Ï/ò©yÊ=«±ûòÞ \u0003\u001e©ÞoË¶§\u0087*Á¢]\u009cTå\u0010'ñ´ð\u001cÌÝ\u000fÀ\u0097¿§ù\u0002\u008f-â\u0013wçu§³\u0000!\u0080Î\u0017éZùðæHg(4áC\u009fSî\u00120ÂC3.I¸å\u0003d+ rõ\u0082ó§\u0080ùÿ\u0091\u0004¶¯\u008dm\u0095¤V\u0002}G\u0080\u001a<\u009a\u00ad³ÏÐ\u0019\u007fë÷>\u000f×Pß×}é\u008b\u0018'$Y\u0014þ~Z[#\u00184ªXêþAQ\u0015ðA\f\tQ®ÉD\\\u0093ê\u009ed#ÄY\u0010gÜ\f\u001e_\u0001\u0099;\u00ad\u000e:üGG\u001f+(\\)«¦´\u0094Î³\u0000\u0016\u0018ÀõÞ±]=î\"\u0015\u007f?©\u0090öT\r\u001bíÚ\u001eýP\u0086¢þRØ×¼h\u0003<)Y3ÝÚ\u009aõ\u00ad~°\u0017´\u0098\u00ad>ÅkBOM÷²c\u001cÀ¢îf^cî²Ä£\n\u001f\nö\u001aªÍ$I'®Hð]·ìÇ9O/h|[\u0082ÿ\f\u0003D\u0089\u0097\u0004ëÆNÑ\u0005M±ÌhB\u0007«ÌðX\u0094íÂÉqüêL;Á\u0080Ë;õ¸<Â\u0085\u0001äÍ»\u0018\u009fw·átáô\"gK\u0010\u0013uõVy¸\bl\u0085Ê\u001f¢\u000eP¥Ð³=\u0097wº K 1\u008a«.Û,¯YH\t\u0085\u009f®5\u0097\u0015?¡¤úpa§é\u001c½ÂXêpÈ¶\u0099\u009dÍ6\u0017¦\u0084¸*Æ+4\u008fìÞ\u008dK\u008aý-[b\u0005\u001c8ÈÎôTÓ\n\u001aýp×Döù\u0010Ìï\\\u0095+\u008f43ô\u008eé'\u0094¬¬4\u0018<Ù>\u00adà7\u00911?\u0092È\"\u009d2{ØN#¿\rÚ3Ê¢\u0018)Ï.k]D\u0092XOãk\u00adR \u009e²\u0095V\u009fX\u0007êqÒ\u0010î\u0004wÿ]\u009dê2\u001ebÄ&©ú\nª @·×Çto\u0093JØ8Jú\u0087>\u0012.ëJ\u000fZõÜëæáµ\n9\u0005æ\u007f¶X\u009dýÖGãjoû õ+\u0003ä?wm\u0080\u0092A)u\u0098Ðäéý öÎ\u007f\u0090Ö\u0084\u0097I:¬×¯\u009b\u0012\u0092vÅ\u0003÷¶ï\u0007¨H»\u001f\u0091yôkÀ5\u0005é0\u001eB\u0086\u008dÕ©\u0096»\u0018\u0007\u007f]\u0093ï§Û4\u009b}ÿÆ/\u0005v»¨\u0010\u0013M#5\u0082t\u0098¶\u0085õ\u0084±ê¡\u0097%\u0018·M\u009aÞ\u0004T\u00adn\u000b¤C.\"<8\u0092Ã«G\u0093\u0094n\u0094\u009685´a\u0084\u0091ÕQ©Ù\u000fäø¾\u000e¤\u0091\u009a\u008d\u0094FS7ZýZß\u0013é\rGó\u0005\u0002\u0082\u0094\bøÔ¼üÒÙeä÷\u009d<\u0081ãÃ\u00ad\u0099ÊUçö\u0010\u0017µB\u001c\u0096M\u0095>Týkî_Ó\u008d\"\u0080ç£9y\u0013wT\u0087{/\u0014ù\u0013ÛF\r« þöéf\u0090XiY\u007f¦\u0002Ú\u0081ÈqýúmW\u0096\u0012zeæ/l0ü\f¦Ð\u0083\u009b\tr[{Åp,\u001d þõ=»ÒùÈ«0ïKsçÈ\u00860P¡\u0089s\u009b#èbAÚ\u0005\u0089¨e\u009a\u0005C\u0098·bÍKi÷µ\u0003'µæ\u008dÇoí¾¡Ø\u0003Cg#¸N\u0001¨\u0015û\u0097dédÂsx½8åÎ¡o©¡h÷e8»í\u0003Ow\u001b*«Gé~S.çV»ÑßÏ\u001a\u0080äÓ\u0089\u0005¿\u0095/¢tÃÄÕ,£\u001d\u0006Ð®ù6»Ý©AvO\u009c\u0014Ð5QN\u0017åaDp\u0001B?\tû6,9ôaWë\f\u0098\u0002\u0081\u001f\u008cHà·\u00918\u00803\u0002ýÎºvÔº9\u0019z÷\u000bZ;È\u0018\u001fg\u0082?\u008b³7;\u001d¨n=ñN'YE¸á\u001a|z\u0092ø J!(\u001fª\u001f\u0098\u000f<\u009bÖÿÿ&ö\u0012\u0000\u0010ì,\u0089MÙ\u0000±Ò´±ÈN¤â¶»m\f\u0005R¾áÐû0e\u007fÁü¤Ìü\u001dµ\u00926¿\"J\u0088ß\u0012V\rõßo\\\u0088Ä\u000e-xÑ£S[kø\t3@6ïñI°t×#\u008f\u0088^Êã¹Æ:(û X{\u00118|\u0089\u0093ÐI\u008fu«\u009b£ÇZ\u0016N\u0098ï;Þ\u0086\u009b\u0007\u0090\u008c+ç\u0088#o\u0094õ\u0096ü(¹L\nK»Ý\u0089ôvºª\u0085ëê<\u008es\u0010õ\u0084\ns\u009c\u0085»\u0081Å\u0005\u0080D\u0081:×»(\u00041\\û¸8*£°\u000e\u008a\u0010Ê\u009e\u0013ö\u001c \u0091?ù\u001cú\u000fÓjv\u0017Í#\u008d\\\u000e\u009e\\\u0018Ý\u0080\u0005\u0090 °\u0087Ò·²ÈDôR\u008cjÅ«²\u001b>%^ç/Ú«\u0099\u0003\feãiÁ^õ¨\u0018\u0006\u000b%-B\u0091\u007fÄ\u001bÏ6íã\r\u001bÁ¿\u0018ê\u0090f»g¾\u0010}ªç\u000eSqá\u0089¾\u000fezà¿â\u0011".length();
      char var5 = 24;
      int var12 = -1;

      label27:
      while(true) {
         ++var12;
         String var13 = var6.substring(var12, var12 + var5);
         byte var10001 = -1;

         while(true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = c(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     n = var9;
                     o = new String[33];
                     a = new k((DefaultConstructorMarker)null);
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

                  var6 = "e&\u008dæ`Fa\u008a¸w¾\u000fû5½Ä\u001aõ°7Ìt\u0086] \u0002âo-¥B\u0094Ä\r¯µ)¥\u000bC]Ë[Õâ©\u0085\u009a÷ÚÎ3\u008b9E±j\u0083Ö\u0014º¤FìÛ\u009e\u0002*¥eûõPÛëQ,}§\u000b´Å±hHúµ\u008aÿ \u007fÎ\u0098¼ûõòÂÊï\u0081<\u000bÑ ÌGj\u009f¦\\Tq}~s¥ü\u0081\u0080¿\u0019\u0003X9õëa%YN<l\u0003a§¾";
                  var8 = "e&\u008dæ`Fa\u008a¸w¾\u000fû5½Ä\u001aõ°7Ìt\u0086] \u0002âo-¥B\u0094Ä\r¯µ)¥\u000bC]Ë[Õâ©\u0085\u009a÷ÚÎ3\u008b9E±j\u0083Ö\u0014º¤FìÛ\u009e\u0002*¥eûõPÛëQ,}§\u000b´Å±hHúµ\u008aÿ \u007fÎ\u0098¼ûõòÂÊï\u0081<\u000bÑ ÌGj\u009f¦\\Tq}~s¥ü\u0081\u0080¿\u0019\u0003X9õëa%YN<l\u0003a§¾".length();
                  var5 = 'h';
                  var12 = -1;
            }

            ++var12;
            var13 = var6.substring(var12, var12 + var5);
            var10001 = 0;
         }
      }
   }

   private static NullPointerException a(NullPointerException var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 7965;
      if (o[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = p.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               p.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("b4", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = n[var5].getBytes("ISO-8859-1");
         o[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return o[var5];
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
         throw new RuntimeException("b4" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
