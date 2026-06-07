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
import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_3965;
import org.jetbrains.annotations.NotNull;

public final class b5 extends bW {
   public static final l a;
   private final bQ b;
   private final bR c;
   private final bM e;
   private final bM d;
   private final bM f;
   private final bM g;
   private final bM h;
   private final bM i;
   private final cZ j;
   private class_1657 k;
   private int l;
   private static boolean m;
   private static final long n = d2.a(-2101498910061136156L, 7968615339215041722L, MethodHandles.lookup().lookupClass()).a(66462534503503L);
   private static final String[] o;
   private static final String[] p;
   private static final Map q = new HashMap(13);
   private static final long[] t;
   private static final Integer[] A;
   private static final Map B;
   private static int _WelmerSalatin wos hur _;

   public b5(long var1) {
      var1 = n ^ var1;
      long var3 = var1 ^ 76711742530257L;
      long var5 = var1 ^ 55827754264612L;
      long var7 = var1 ^ 99201761273475L;
      long var9 = var1 ^ 76748503127811L;
      long var11 = var1 ^ 55921255419935L;
      long var10001 = var1 ^ 30056264638969L;
      int var13 = (int)((var1 ^ 30056264638969L) >>> 48);
      int var14 = (int)(var10001 << 16 >>> 32);
      int var15 = (int)(var10001 << 48 >>> 48);
      long var16 = var1 ^ 111608374841763L;
      long var18 = var1 ^ 62896243225177L;
      super(true.w<invokedynamic>(20322, 7152695832716355337L ^ var1), 9148073874016685250L.I<invokedynamic>(9148073874016685250L, var1), var7, true.w<invokedynamic>(24811, 5889526711894411419L ^ var1));
      this.b = this.a(true.w<invokedynamic>(20350, 6104817909847041796L ^ var1), 30.0F, 50.0F, var16, 0.0F, 200.0F).a(true.w<invokedynamic>(19387, 4988635797387486170L ^ var1), var5);
      String var10002 = 23426.w<invokedynamic>(23426, 2422597452720124908L ^ var1);
      String var10004 = 13093.w<invokedynamic>(13093, 1434034182744726339L ^ var1);
      String[] var20 = new String[]{true.w<invokedynamic>(19917, 9138247852615214513L ^ var1), true.w<invokedynamic>(30593, 1483558750069825507L ^ var1), true.w<invokedynamic>(31836, 6844895568997684225L ^ var1)};
      this.c = this.a(var10002, var18, var10004, var20).a(var11, true.w<invokedynamic>(31663, 2109723649531057143L ^ var1));
      this.e = this.a(true.w<invokedynamic>(27462, 2132728540411429682L ^ var1), false, var3).a(true.w<invokedynamic>(27541, 6629700931472393198L ^ var1), (short)var13, var14, (short)var15);
      this.d = this.a(true.w<invokedynamic>(29597, 6042812061297318909L ^ var1), false, var3).a(true.w<invokedynamic>(29806, 4373646787691617296L ^ var1), (short)var13, var14, (short)var15);
      this.f = this.a(true.w<invokedynamic>(27311, 8115421867016258243L ^ var1), false, var3).a(true.w<invokedynamic>(17659, 84267192830078089L ^ var1), (short)var13, var14, (short)var15);
      this.g = this.a(true.w<invokedynamic>(3275, 7374859615977137298L ^ var1), false, var3).a(true.w<invokedynamic>(13459, 6778804425822657788L ^ var1), (short)var13, var14, (short)var15);
      this.h = this.a(true.w<invokedynamic>(32401, 1680885488028653284L ^ var1), false, var3).a(true.w<invokedynamic>(14596, 8313202051453735264L ^ var1), (short)var13, var14, (short)var15);
      this.i = this.a(true.w<invokedynamic>(4883, 6084370769312638L ^ var1), false, var3).a(true.w<invokedynamic>(14672, 3559866406810407225L ^ var1), (short)var13, var14, (short)var15);
      this.j = new cZ(var9);
   }

   @aW
   public final void a(@NotNull ay param1) {
      // $FF: Couldn't be decompiled
   }

   private final void e(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void d(Object[] var1) {
      long var2 = (Long)var1[0];
      -4939078098308485508L.I<invokedynamic>(-4939078098308485508L, var2);
      false.W<invokedynamic>(false, -4965099434460984468L, var2);
      this.ä<invokedynamic>(this, (class_1657)null, -4959626557697325755L, var2);
      this.ä<invokedynamic>(this, 0, -4939200683781974919L, var2);
   }

   private final void f(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = n ^ var2;
      long var4 = var2 ^ 118351855213884L;
      long var6 = var2 ^ 5709619053763L;
      this.Ä<invokedynamic>(this, -2230149036247042385L, var2).d(new Object[]{var4});
      int var8 = this.Ä<invokedynamic>(this, -2258831860632105046L, var2);
      this.ä<invokedynamic>(this, var8 + 1, -2258831860632105046L, var2);
      this.Ä<invokedynamic>(this, -2269298222029734350L, var2).a(new Object[]{var6});
   }

   private final boolean b(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = n ^ var2;
      long var4 = var2 ^ 65294952615565L;
      String[] var6 = 8267582121624592396L.ã<invokedynamic>(8267582121624592396L, var2);

      boolean var10000;
      label32: {
         try {
            var10000 = this.Ä<invokedynamic>(this, 8285203637395745865L, var2).a(var4, this.Ä<invokedynamic>(this, 8320341769326830804L, var2));
            if (var6 != null) {
               return var10000;
            }

            if (!var10000) {
               break label32;
            }
         } catch (RuntimeException var7) {
            throw var7.ã<invokedynamic>(var7, 8259438685285433466L, var2);
         }

         var10000 = false;
         return var10000;
      }

      var10000 = true;
      return var10000;
   }

   public void c(Object[] var1) {
      long var2 = (Long)var1[0];
      -7222088893150327091L.I<invokedynamic>(-7222088893150327091L, var2);
      true.W<invokedynamic>(true, -7230161312202363939L, var2);
   }

   private static final void a(class_239 var0) {
      long var1 = n ^ 129155852982268L;
      long var10001 = var1 ^ 41290020243129L;
      long var3 = (var1 ^ 41290020243129L) >>> 32;
      int var5 = (int)(var10001 << 32 >>> 32);
      Intrinsics.checkNotNullParameter(var0, true.w<invokedynamic>(9282, 5302323330819205933L ^ var1));
      1785507779476025785L.I<invokedynamic>(1785507779476025785L, var1).a((class_3965)var0, var3, var5);
   }

   private static final void b(class_239 var0) {
      long var1 = n ^ 75583176898674L;
      long var10001 = var1 ^ 22286319577399L;
      long var3 = (var1 ^ 22286319577399L) >>> 32;
      int var5 = (int)(var10001 << 32 >>> 32);
      Intrinsics.checkNotNullParameter(var0, true.w<invokedynamic>(28975, 5853292950561575387L ^ var1));
      3983807794280750647L.I<invokedynamic>(3983807794280750647L, var1).a((class_3965)var0, var3, var5);
   }

   private static final void c(class_239 var0) {
      long var1 = n ^ 115680310603873L;
      long var10001 = var1 ^ 63561482346788L;
      long var3 = (var1 ^ 63561482346788L) >>> 32;
      int var5 = (int)(var10001 << 32 >>> 32);
      Intrinsics.checkNotNullParameter(var0, true.w<invokedynamic>(9282, 5302353848324607152L ^ var1));
      -46591122055391708L.I<invokedynamic>(-46591122055391708L, var1).a((class_3965)var0, var3, var5);
   }

   public static final boolean c(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = n ^ var1;
      return 3291689182345125338L.I<invokedynamic>(3291689182345125338L, var1);
   }

   public static final void g(Object[] var0) {
      long var2 = (Long)var0[0];
      boolean var1 = (Boolean)var0[1];
      var2 = n ^ var2;
      var1.W<invokedynamic>(var1, 195159341090763457L, var2);
   }

   static {
      long var11 = n ^ 114650691254012L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var14 = 1; var14 < 8; ++var14) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[37];
      int var18 = 0;
      String var17 = "L\u000bª¥:|#=\u0087º¡]PTr\"d¤£5\fí\u000fÆ\u0005åÃ\u0002·ý\u008e^ <þóð\u0095\u009drv°\u0084QpºÇõ\u0094QH\u001f[¹\u0085¸»jå!ÁiÞ«ßhÿ¾\u0017\u008aOÑo°-õ\u0010J\u008e_9·Å\u001fÐ\u009bdç\u0004²Gø%ã\u007fÊð]\u001f¾Å\u0015\u0011\u0085uú\u0085×+]Å_z¸\u0005Ùm\u0084#ëð:&8\u0093N¹n§µ\u0084\u001cÑ\u0002âl¤Fs¢\u0082íëCE\u008c.\u0010Ú\u0003TÀ«\u0003{ó¿Ý\bû4\u0099¤\u009dÀÊç½zð\u0010cP\u000e<!áRø3ÿFsð®\u0019ý\u0010Ý\u00189\u0092mæ\u0010\u0088}\u001b\u008fû \u009e÷Û\u0010ãÞ\u0087zi\u009f(\u0003| \u007f°v«è \u0010\tAmDCF¬B\u0084åjÿ×µ»¥`µÑÊ~-¹ÿEõE%´Ø*ÏÏ\\\u0018²\u009dÜÇ\u009aê:öUÆep\u0081\u0093\u0003ß-¬ÔÆç¥h\u009ak¢3MÁ÷\u001c´6S\u0004©ßêIä#]\u009d2.]Wv\u00177\u0097\u0010}\u0095¡¦Ê\"\u0004Ã/@ÔÊ6ú¶]C\u0083\u00ad6\u009b\u00072; V Ýõð2ëè\tc²ªz¶s£\u0014\u0089`Õ2ÛÔ¿\u0016\u001fÑú®â\u009dE\u0098\r\u0098\u008fÚ\bÐ#\u0091oÖÆ\u00889¥Vâz¼í-\u0097¿¾MØ \u0004>*Öú\u0096zÿî\u0090o\u0086øN\u0080k\u0003ÿ\u0013\b\u0007ê¹,Èa,è¬\u0006S¼Ýª +kRÖð\u00060\u0006\u008dyÞ-\u0084ÀØk½>3\u0012\u008b\u0002*vó\u0082¢øQëø¹\u009ea´fÅÉÙr\u0090?\n\u0080sÝ¿ýÉÌ±G\u0091:÷é\r\u0083Ú©\u001f41Ì³\u008cÎsÁ\u0092Ì\btSsË\u0092On>\u0011\r¾b\rø7ï\u008f #\u001bu\u0018å \u001bNôø\u0080R×\u0012ÂåÅ\u0095G%»õ]\u0007®}\u0083\u00840ÿ\n\u001døggvZ.Èk/ò²\u009f)3»<-úWÈë÷j+\u0088\u008bJ«\u0006\u0085\u00035»Qµ\\Îí\u0088/þá\u001b@¾ \r\u0096ÕÄ5Ts\u0015ÞtW\u0019\u0001ð\u0007,qîV¶àj^a\u0014\u0099þ\\\u008f$\u0006\u0014(/e\u0003rF\u0014©ñ\rP\u0080ßÐ\u000fÃõ\u0014<\u0010ªÖ\n\u0080Ñö?\u0087ÄÖoþñÇ¯Yëj r\t\u0010»Iu\u008e\u001aLáÉ\u0019Q)\u008b\u0093TÍL\u0010\u0099a+\u0095kÏT\u0010H8íSOç\u0089\u0082@M{½¶òaY\u0014Ä\u0090\bS\u0010&Y\u0004\u0091÷Ç\u008a\u0014ËÍ\u009f3nû²\u001cÄ5\u0089<£ÿ\u0018Ùêà]\u0019Ý\u009eç\u007f½Ö@\u0083.eÓTÝ«Æôpæ´|Ø9\u0086\u0018òÄÂ\u009cÙä×ù<´\u0094ËÈ\u001b\u0015\u0097z\u009bXÿ_fBQ(ö\u008d»9Dä·]=ÐQ}\u0092l\u008c|\u001cåûåØÁR\u0087ü®1@ \rvÑ\u001f\u0017v¿7¢\u009b% JlÓv\u009d\u0012Ãò¡\u001e'\u0004²ýÞÿ\u008dI¬ÅZý\u0094yÐR\u0015©\u001a%\bV &1'\u0019¡\fÐlð\u0005å)cA¯æÎ>ö\u0094Ã\u0011°\u009bI\u001cÇK½uÍ5 ¨\u0014\u0081ÿ|öç\r£V\r\u001d²$.Q¨EïL(\u001a>¯W\u0015\u009bB\u0085»DN`p\u001aáØ>@ñ\n\u008eÌÁ\u008aÓZj\u0006jÀzt\u008bôÌ\u000b\u0015\u001cÜ|·g:L¬N2<\u0015\u0083\u0007\t¥g=W¢àe\u0085$r8]w\u0000\u0089\u0005ë!\u000fNp\u0084Ç@>ª2\u0080ð¨áï\u0014Ï\u0011P\u00009\u009bà¦tËLøÈ\u009c}W\u008dÎQE\u009dêö\u0010çù÷\u009f\u0003\u0017×¦nù`?\u008e)êÒ@p¿X\u001fòü\u009c\u0096\u0090\u0094¥ñ6\u0092\u009coòRa\u0093àW\u0098Z\u0095»\rÇ1F\u0091\u000fè©ÑZ}\\4tzÂÉRE;êÔ\u0003\u009fP¯i\u0017Þò`N\n\u0092\u0010¨\u0085\u0099\u0018\u001dª\u000e\u001aWÉ\u0016²kÊ»5\t¿Ú\u001eËà(4£ËÚ¶\u0010¹\u0017s9Û]X¹=cë.ÕÌH\u0012 ¼À[\u001fàL\u0093QÏù¥\\\u0092£è¼têÓ\u007f(pn\u001cÙ9¶EÔ¾:\u0019 y\u0019\u0002\u0097\u009a\u0017á§Õrï¦'W¯nÆ¨\tI\u0082w\rú\u008a\u0010Ð\u0006V\u009c\u008dFPN\u001d\u0004+-\u0097ÏËïÝ\u0088B\u0090\\¨²\u0011LÄ\u009bz.#j±:ªàêö\u0019\u008bä÷h\u0088ËW\u0094Yë\u0090\u008eËx5\u0084¶l@\u001e@Qäëè^5.±çÏ×<SRÒÈeÇ¡en\u0005¯Ô\u0011\u000f¤o\u0018ü\u009fc!æûk\u000b\u007f5:6Dâ¢\u009bÄzr\u00817¿¬A\u0018\u0003¸Kù\u0081\u0002\u008dÑñ\u008e\u0010_Ï]ìõo¾RbQ\u0093ìd\u0018LHT´\u0087ø\u0092ûsçRoù?OÙ2PÉ\u00ad\u0086ª]ÈH 2\u0080b-\u009frØhô\u0091É\u0098íî §]ËF.MÅP °?(Eð\u001e+À-Z´p$x«S\u008fXT\u0014Q8¶\b·;\u001e'$\u00adÏÝmù\u0097.8Ys\u001av\u0005\u000fÝ\u0080¦Ç 2Ö[û:O\nO\u0001Â]ÿÇ>\u009bz\u0094s\fS \u009dgeç3°ìl\u001f/5";
      int var19 = "L\u000bª¥:|#=\u0087º¡]PTr\"d¤£5\fí\u000fÆ\u0005åÃ\u0002·ý\u008e^ <þóð\u0095\u009drv°\u0084QpºÇõ\u0094QH\u001f[¹\u0085¸»jå!ÁiÞ«ßhÿ¾\u0017\u008aOÑo°-õ\u0010J\u008e_9·Å\u001fÐ\u009bdç\u0004²Gø%ã\u007fÊð]\u001f¾Å\u0015\u0011\u0085uú\u0085×+]Å_z¸\u0005Ùm\u0084#ëð:&8\u0093N¹n§µ\u0084\u001cÑ\u0002âl¤Fs¢\u0082íëCE\u008c.\u0010Ú\u0003TÀ«\u0003{ó¿Ý\bû4\u0099¤\u009dÀÊç½zð\u0010cP\u000e<!áRø3ÿFsð®\u0019ý\u0010Ý\u00189\u0092mæ\u0010\u0088}\u001b\u008fû \u009e÷Û\u0010ãÞ\u0087zi\u009f(\u0003| \u007f°v«è \u0010\tAmDCF¬B\u0084åjÿ×µ»¥`µÑÊ~-¹ÿEõE%´Ø*ÏÏ\\\u0018²\u009dÜÇ\u009aê:öUÆep\u0081\u0093\u0003ß-¬ÔÆç¥h\u009ak¢3MÁ÷\u001c´6S\u0004©ßêIä#]\u009d2.]Wv\u00177\u0097\u0010}\u0095¡¦Ê\"\u0004Ã/@ÔÊ6ú¶]C\u0083\u00ad6\u009b\u00072; V Ýõð2ëè\tc²ªz¶s£\u0014\u0089`Õ2ÛÔ¿\u0016\u001fÑú®â\u009dE\u0098\r\u0098\u008fÚ\bÐ#\u0091oÖÆ\u00889¥Vâz¼í-\u0097¿¾MØ \u0004>*Öú\u0096zÿî\u0090o\u0086øN\u0080k\u0003ÿ\u0013\b\u0007ê¹,Èa,è¬\u0006S¼Ýª +kRÖð\u00060\u0006\u008dyÞ-\u0084ÀØk½>3\u0012\u008b\u0002*vó\u0082¢øQëø¹\u009ea´fÅÉÙr\u0090?\n\u0080sÝ¿ýÉÌ±G\u0091:÷é\r\u0083Ú©\u001f41Ì³\u008cÎsÁ\u0092Ì\btSsË\u0092On>\u0011\r¾b\rø7ï\u008f #\u001bu\u0018å \u001bNôø\u0080R×\u0012ÂåÅ\u0095G%»õ]\u0007®}\u0083\u00840ÿ\n\u001døggvZ.Èk/ò²\u009f)3»<-úWÈë÷j+\u0088\u008bJ«\u0006\u0085\u00035»Qµ\\Îí\u0088/þá\u001b@¾ \r\u0096ÕÄ5Ts\u0015ÞtW\u0019\u0001ð\u0007,qîV¶àj^a\u0014\u0099þ\\\u008f$\u0006\u0014(/e\u0003rF\u0014©ñ\rP\u0080ßÐ\u000fÃõ\u0014<\u0010ªÖ\n\u0080Ñö?\u0087ÄÖoþñÇ¯Yëj r\t\u0010»Iu\u008e\u001aLáÉ\u0019Q)\u008b\u0093TÍL\u0010\u0099a+\u0095kÏT\u0010H8íSOç\u0089\u0082@M{½¶òaY\u0014Ä\u0090\bS\u0010&Y\u0004\u0091÷Ç\u008a\u0014ËÍ\u009f3nû²\u001cÄ5\u0089<£ÿ\u0018Ùêà]\u0019Ý\u009eç\u007f½Ö@\u0083.eÓTÝ«Æôpæ´|Ø9\u0086\u0018òÄÂ\u009cÙä×ù<´\u0094ËÈ\u001b\u0015\u0097z\u009bXÿ_fBQ(ö\u008d»9Dä·]=ÐQ}\u0092l\u008c|\u001cåûåØÁR\u0087ü®1@ \rvÑ\u001f\u0017v¿7¢\u009b% JlÓv\u009d\u0012Ãò¡\u001e'\u0004²ýÞÿ\u008dI¬ÅZý\u0094yÐR\u0015©\u001a%\bV &1'\u0019¡\fÐlð\u0005å)cA¯æÎ>ö\u0094Ã\u0011°\u009bI\u001cÇK½uÍ5 ¨\u0014\u0081ÿ|öç\r£V\r\u001d²$.Q¨EïL(\u001a>¯W\u0015\u009bB\u0085»DN`p\u001aáØ>@ñ\n\u008eÌÁ\u008aÓZj\u0006jÀzt\u008bôÌ\u000b\u0015\u001cÜ|·g:L¬N2<\u0015\u0083\u0007\t¥g=W¢àe\u0085$r8]w\u0000\u0089\u0005ë!\u000fNp\u0084Ç@>ª2\u0080ð¨áï\u0014Ï\u0011P\u00009\u009bà¦tËLøÈ\u009c}W\u008dÎQE\u009dêö\u0010çù÷\u009f\u0003\u0017×¦nù`?\u008e)êÒ@p¿X\u001fòü\u009c\u0096\u0090\u0094¥ñ6\u0092\u009coòRa\u0093àW\u0098Z\u0095»\rÇ1F\u0091\u000fè©ÑZ}\\4tzÂÉRE;êÔ\u0003\u009fP¯i\u0017Þò`N\n\u0092\u0010¨\u0085\u0099\u0018\u001dª\u000e\u001aWÉ\u0016²kÊ»5\t¿Ú\u001eËà(4£ËÚ¶\u0010¹\u0017s9Û]X¹=cë.ÕÌH\u0012 ¼À[\u001fàL\u0093QÏù¥\\\u0092£è¼têÓ\u007f(pn\u001cÙ9¶EÔ¾:\u0019 y\u0019\u0002\u0097\u009a\u0017á§Õrï¦'W¯nÆ¨\tI\u0082w\rú\u008a\u0010Ð\u0006V\u009c\u008dFPN\u001d\u0004+-\u0097ÏËïÝ\u0088B\u0090\\¨²\u0011LÄ\u009bz.#j±:ªàêö\u0019\u008bä÷h\u0088ËW\u0094Yë\u0090\u008eËx5\u0084¶l@\u001e@Qäëè^5.±çÏ×<SRÒÈeÇ¡en\u0005¯Ô\u0011\u000f¤o\u0018ü\u009fc!æûk\u000b\u007f5:6Dâ¢\u009bÄzr\u00817¿¬A\u0018\u0003¸Kù\u0081\u0002\u008dÑñ\u008e\u0010_Ï]ìõo¾RbQ\u0093ìd\u0018LHT´\u0087ø\u0092ûsçRoù?OÙ2PÉ\u00ad\u0086ª]ÈH 2\u0080b-\u009frØhô\u0091É\u0098íî §]ËF.MÅP °?(Eð\u001e+À-Z´p$x«S\u008fXT\u0014Q8¶\b·;\u001e'$\u00adÏÝmù\u0097.8Ys\u001av\u0005\u000fÝ\u0080¦Ç 2Ö[û:O\nO\u0001Â]ÿÇ>\u009bz\u0094s\fS \u009dgeç3°ìl\u001f/5".length();
      char var16 = ' ';
      int var23 = -1;

      label45:
      while(true) {
         ++var23;
         String var24 = var17.substring(var23, var23 + var16);
         int var10001 = -1;

         while(true) {
            byte[] var21 = var13.doFinal(var24.getBytes("ISO-8859-1"));
            String var33 = c(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var33;
                  if ((var23 += var16) >= var19) {
                     o = var20;
                     p = new String[37];
                     B = new HashMap(13);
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
                     String var4 = "À\u0093&\u008ai¼-\u0013\u0084õõPÃH>x";
                     int var5 = "À\u0093&\u008ai¼-\u0013\u0084õõPÃH>x".length();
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

                     t = var6;
                     A = new Integer[2];
                     a = new l((DefaultConstructorMarker)null);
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

                  var17 = "áB[\u0094»\u0000Óñ/B\u008b¸Á\u0018-H\u0018ó%âûÐ¿\u00006ÖºwÉ*\u0094z\u0089ì\"Xtê\u0005\u0005\u0093";
                  var19 = "áB[\u0094»\u0000Óñ/B\u008b¸Á\u0018-H\u0018ó%âûÐ¿\u00006ÖºwÉ*\u0094z\u0089ì\"Xtê\u0005\u0005\u0093".length();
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 5670;
      if (p[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = q.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("b5", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = o[var5].getBytes("ISO-8859-1");
         p[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return p[var5];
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
         throw new RuntimeException("b5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 31677;
      if (A[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = t[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = B.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               B.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("b5", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         A[var3] = var15;
      }

      return A[var3];
   }

   private static int d(MethodHandles.Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int var4 = (Integer)var3[0];
      long var5 = (Long)var3[1];
      int var7 = d(var4, var5);
      MethodHandle var8 = MethodHandles.constant(Integer.TYPE, var7);
      var1.setTarget(MethodHandles.dropArguments(var8, 0, new Class[]{Integer.TYPE, Long.TYPE}));
      return var7;
   }

   private static CallSite d(MethodHandles.Lookup var0, String var1, MethodType var2) {
      MutableCallSite var3 = new MutableCallSite(var2);

      try {
         var3.setTarget(MethodHandles.explicitCastArguments(MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, new Object[]{var0, var3, var1}), var2));
         return var3;
      } catch (Exception var5) {
         throw new RuntimeException("b5" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
