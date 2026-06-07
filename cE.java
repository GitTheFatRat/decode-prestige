import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.class_2338;
import net.minecraft.class_4604;
import org.jetbrains.annotations.NotNull;

public final class ce extends bW {
   private final bP a;
   private final bP b;
   private final bM e;
   private final bM c;
   private final bM d;
   private final bM f;
   private final bM g;
   private final bM h;
   private final bM i;
   private final bM j;
   private final bM k;
   private final bM l;
   private HashMap m;
   private final HashMap n;
   private class_4604 o;
   private static final long p = d2.a(-3818557090223718238L, 6048169909878795402L, MethodHandles.lookup().lookupClass()).a(82728100391763L);
   private static final String[] q;
   private static final String[] t;
   private static final Map A = new HashMap(13);
   private static final long[] B;
   private static final Integer[] C;
   private static final Map D;
   private static String TrilliumINC;

   public ce(long var1) {
      var1 = p ^ var1;
      long var3 = var1 ^ 48467014005677L;
      long var10001 = var1 ^ 31807754667501L;
      int var5 = (int)((var1 ^ 31807754667501L) >>> 48);
      int var6 = (int)(var10001 << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      long var8 = var1 ^ 57077811853311L;
      super(true.j<invokedynamic>(27447, 8153965000859200705L ^ var1), -5892626495206695569L.I<invokedynamic>(-5892626495206695569L, var1), var8, true.j<invokedynamic>(26282, 5659414096943784275L ^ var1));
      this.a = this.a((char)var5, true.j<invokedynamic>(32152, 1736671540369635949L ^ var1), true.q<invokedynamic>(19402, 4981123075185564556L ^ var1), (char)var6, 1, true.q<invokedynamic>(23125, 2605057594781059605L ^ var1), var7);
      this.b = this.a((char)var5, true.j<invokedynamic>(13846, 8034841159176614372L ^ var1), true.q<invokedynamic>(2996, 8831968859644861424L ^ var1), (char)var6, 1, true.q<invokedynamic>(28743, 7705587998390116356L ^ var1), var7);
      this.e = this.a(true.j<invokedynamic>(24762, 1055955569616856909L ^ var1), false, var3);
      this.c = this.a(true.j<invokedynamic>(21058, 6743289805680448939L ^ var1), false, var3);
      this.d = this.a(true.j<invokedynamic>(22645, 2139728928503144326L ^ var1), false, var3);
      this.f = this.a(true.j<invokedynamic>(10900, 7694527288885669244L ^ var1), false, var3);
      this.g = this.a(true.j<invokedynamic>(32529, 3158338337003714784L ^ var1), false, var3);
      this.h = this.a(true.j<invokedynamic>(17803, 4394459840329941619L ^ var1), false, var3);
      this.i = this.a(true.j<invokedynamic>(8630, 1104689865766331974L ^ var1), false, var3);
      this.j = this.a(true.j<invokedynamic>(29368, 8748294835821262150L ^ var1), false, var3);
      this.k = this.a(true.j<invokedynamic>(2915, 6619826229289536671L ^ var1), false, var3);
      this.l = this.a(true.j<invokedynamic>(20462, 8489851668202457107L ^ var1), false, var3);
      this.ä<invokedynamic>(this, new HashMap(), -5787796058054088461L, var1);
      HashMap var10 = new HashMap();
      boolean var12 = false;
      HashMap var13 = new HashMap();
      boolean var16 = false;
      var13.put(-5784279425148384629L.I<invokedynamic>(-5784279425148384629L, var1), this.Ä<invokedynamic>(this, -5896009444160746199L, var1));
      var10.put(var13, new Color(0, true.q<invokedynamic>(20068, 5939547564393782825L ^ var1), true.q<invokedynamic>(12987, 7768427496716083961L ^ var1)));
      var13 = new HashMap();
      var16 = false;
      var13.put(-5812106214880324974L.I<invokedynamic>(-5812106214880324974L, var1), this.Ä<invokedynamic>(this, -5896009444160746199L, var1));
      var10.put(var13, new Color(0, true.q<invokedynamic>(12987, 7768427496716083961L ^ var1), true.q<invokedynamic>(12987, 7768427496716083961L ^ var1)));
      var13 = new HashMap();
      var16 = false;
      var13.put(-5775353245139713602L.I<invokedynamic>(-5775353245139713602L, var1), this.Ä<invokedynamic>(this, -5767907151357853621L, var1));
      var10.put(var13, new Color(0, true.q<invokedynamic>(12987, 7768427496716083961L ^ var1), 0));
      var13 = new HashMap();
      var16 = false;
      var13.put(-5812928034315139286L.I<invokedynamic>(-5812928034315139286L, var1), this.Ä<invokedynamic>(this, -5767907151357853621L, var1));
      var10.put(var13, (new Color(0, true.q<invokedynamic>(12987, 7768427496716083961L ^ var1), 0)).darker().darker());
      var13 = new HashMap();
      var16 = false;
      var13.put(-5784074057099696376L.I<invokedynamic>(-5784074057099696376L, var1), this.Ä<invokedynamic>(this, -5776960609034732318L, var1));
      var10.put(var13, new Color(true.q<invokedynamic>(12987, 7768427496716083961L ^ var1), true.q<invokedynamic>(12987, 7768427496716083961L ^ var1), 0));
      var13 = new HashMap();
      var16 = false;
      var13.put(-5896067762755466815L.I<invokedynamic>(-5896067762755466815L, var1), this.Ä<invokedynamic>(this, -5776960609034732318L, var1));
      var10.put(var13, (new Color(true.q<invokedynamic>(12987, 7768427496716083961L ^ var1), true.q<invokedynamic>(12987, 7768427496716083961L ^ var1), 0)).darker().darker());
      var13 = new HashMap();
      var16 = false;
      var13.put(-5768125259052770701L.I<invokedynamic>(-5768125259052770701L, var1), this.Ä<invokedynamic>(this, -5789502685548985214L, var1));
      var10.put(var13, new Color(true.q<invokedynamic>(8145, 1212992266253799312L ^ var1), true.q<invokedynamic>(16160, 7333342644990783343L ^ var1), true.q<invokedynamic>(16160, 7333342644990783343L ^ var1)));
      var13 = new HashMap();
      var16 = false;
      var13.put(-5875593547184417292L.I<invokedynamic>(-5875593547184417292L, var1), this.Ä<invokedynamic>(this, -5789502685548985214L, var1));
      var10.put(var13, (new Color(true.q<invokedynamic>(16160, 7333342644990783343L ^ var1), true.q<invokedynamic>(16160, 7333342644990783343L ^ var1), true.q<invokedynamic>(16160, 7333342644990783343L ^ var1))).darker().darker());
      var13 = new HashMap();
      var16 = false;
      var13.put(-5895112547003019540L.I<invokedynamic>(-5895112547003019540L, var1), this.Ä<invokedynamic>(this, -5781114584905082742L, var1));
      var10.put(var13, new Color(0, 0, true.q<invokedynamic>(12987, 7768427496716083961L ^ var1)));
      var13 = new HashMap();
      var16 = false;
      var13.put(-5768455469370163664L.I<invokedynamic>(-5768455469370163664L, var1), this.Ä<invokedynamic>(this, -5781114584905082742L, var1));
      var10.put(var13, (new Color(0, 0, true.q<invokedynamic>(12987, 7768427496716083961L ^ var1))).darker().darker());
      var13 = new HashMap();
      var16 = false;
      var13.put(-5778606095384678211L.I<invokedynamic>(-5778606095384678211L, var1), this.Ä<invokedynamic>(this, -5793550754531789507L, var1));
      var10.put(var13, new Color(true.q<invokedynamic>(12987, 7768427496716083961L ^ var1), 0, 0));
      var13 = new HashMap();
      var16 = false;
      var13.put(-5764803756671323509L.I<invokedynamic>(-5764803756671323509L, var1), this.Ä<invokedynamic>(this, -5793550754531789507L, var1));
      var10.put(var13, (new Color(true.q<invokedynamic>(12987, 7768427496716083961L ^ var1), 0, 0)).darker().darker());
      var13 = new HashMap();
      var16 = false;
      var13.put(-5812480397795799251L.I<invokedynamic>(-5812480397795799251L, var1), this.Ä<invokedynamic>(this, -5899043336419333084L, var1));
      var10.put(var13, new Color(0, 0, 0));
      var13 = new HashMap();
      var16 = false;
      var13.put(-5898970903908452877L.I<invokedynamic>(-5898970903908452877L, var1), this.Ä<invokedynamic>(this, -5899043336419333084L, var1));
      var10.put(var13, (new Color(0, 0, 0)).darker().darker());
      var13 = new HashMap();
      var16 = false;
      var13.put(-5894972483343395307L.I<invokedynamic>(-5894972483343395307L, var1), this.Ä<invokedynamic>(this, -5765544566829806573L, var1));
      var10.put(var13, new Color(true.q<invokedynamic>(12987, 7768427496716083961L ^ var1), true.q<invokedynamic>(3728, 1064930965943328469L ^ var1), 0));
      var13 = new HashMap();
      var16 = false;
      var13.put(-5898741661333474602L.I<invokedynamic>(-5898741661333474602L, var1), this.Ä<invokedynamic>(this, -5782497008935142096L, var1));
      var10.put(var13, new Color(true.q<invokedynamic>(12987, 7768427496716083961L ^ var1), 0, true.q<invokedynamic>(12987, 7768427496716083961L ^ var1)));
      var13 = new HashMap();
      var16 = false;
      var13.put(-5781525841070612540L.I<invokedynamic>(-5781525841070612540L, var1), this.Ä<invokedynamic>(this, -5812311914009315674L, var1));
      var10.put(var13, new Color(true.q<invokedynamic>(18866, 5847859172398356981L ^ var1), true.q<invokedynamic>(10101, 3693667539092191035L ^ var1), true.q<invokedynamic>(12987, 7768427496716083961L ^ var1)));
      this.n = var10;
   }

   @aW
   public final void a(@NotNull aQ var1) {
      long var2 = p ^ 21152626931851L;
      long var4 = var2 ^ 61773126628840L;
      Intrinsics.checkNotNullParameter(var1, true.j<invokedynamic>(13730, 7427534765718839618L ^ var2));
      -251245834014250370L.I<invokedynamic>(-251245834014250370L, var2).a(ce::a, var4);
   }

   @aW
   public final void a(@NotNull aS var1) {
      long var2 = p ^ 57785676055495L;
      long var4 = var2 ^ 29378134901076L;
      Intrinsics.checkNotNullParameter(var1, true.j<invokedynamic>(13730, 7427491552918280718L ^ var2));
      this.ä<invokedynamic>(this, var1.a(new Object[]{var4}), 5068539048050063777L, var2);
   }

   @aW
   public final void a(@NotNull aG var1) {
      long var2 = p ^ 32969624128598L;
      long var4 = var2 ^ 26357377054357L;
      long var6 = var2 ^ 107623553258081L;
      long var8 = var2 ^ 1151833976717L;
      long var10 = var2 ^ 48785376817458L;
      long var12 = var2 ^ 120747568117646L;
      String[] var10000 = -8514316717230646425L.ã<invokedynamic>(-8514316717230646425L, var2);
      Intrinsics.checkNotNullParameter(var1, true.j<invokedynamic>(4035, 4071609222356070395L ^ var2));
      -8622764051034054518L.I<invokedynamic>(-8622764051034054518L, var2).a(var1.a(new Object[]{var8}), var10);
      -8622764051034054518L.I<invokedynamic>(-8622764051034054518L, var2).f(new Object[]{var12});
      Iterator var15 = ((Map)(new HashMap((Map)this.Ä<invokedynamic>(this, -8615506558687998159L, var2)))).entrySet().iterator();
      String[] var14 = var10000;

      while(true) {
         if (var15.hasNext()) {
            Map.Entry var16 = (Map.Entry)var15.next();
            class_2338 var17 = (class_2338)var16.getKey();
            Color var18 = (Color)var16.getValue();

            try {
               -8622764051034054518L.I<invokedynamic>(-8622764051034054518L, var2).b(var17, var4, var18);
               if (var14 != null) {
                  break;
               }

               if (var14 == null) {
                  continue;
               }
            } catch (RuntimeException var19) {
               throw var19.ã<invokedynamic>(var19, -8637861494308310682L, var2);
            }
         }

         -8622764051034054518L.I<invokedynamic>(-8622764051034054518L, var2).g(new Object[]{var6});
         break;
      }

   }

   private static final void a(ce param0) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var11 = p ^ 62572476641300L;
      Cipher var13;
      Cipher var10000 = var13 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var14 = 1; var14 < 8; ++var14) {
         var10003[var14] = (byte)((int)(var11 << var14 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var20 = new String[20];
      int var18 = 0;
      String var17 = "8-\u008e1ó=VUcV\u0093}>nq¡2\u007f\u0096\u008b¥\u001f¾Ê\u0018\u0090wà²+\u0015\u0089ºÀéHØI&ú\u001c±%ÜLTÏ³\u009dt\u001a³±T¡ï\u0018\u0097\u009eó\u0083\u001cbß\u0001T\u000eËt\u0088¶5\u0095b¢\u0000Y\u0007\u009e\u001e!(¶ve\u0002\u0011ð\u0082\u009bè\u0012\u000eÖÎ¶o \u0087êñý+\r¦óN\u001e\u0083T\u001fSÜNn\u0012º¯KX»6\u0010\u0095 ]»\u0098µ\u009c6v\u0084÷\r¢Q:T\u00106)ÎR4Åä6\u0005%^\u0094)æÊ2 I*=\u009a4\u001a_1¨\u00178\u0088æä|É'.Ç\u0087¸ Á}`Ä°ªÓÂ\fÁ\u0010\r\u009fE?¡ÄÔ!\"C\u0090<å\r¤\u009d\u0018`ñªS6t²CØ\u008f\u0013\u007f\u000e×è`jM\u001b´Ï\u0080V\\\u0010}ÈØ|â'\u0017W3\u0012eò_³×/\u0010¶Û\u0018\u0006\u0001\u0097ìS\u000eêf\u0099\nnV\u008a\u0010Sß¶¯ä\u008a\u00114ô\u0096\fÇ`\u0085ò® %\u001d\u0091\u0002¦\u000eò¤\u0095ô])\"\u009aiµ\u0092ò\u008bÊ\u008aj \u009eç!\u0013µN\u008dÆ×(NæH\u000f¨Â¨aEX.#ÀÖT\u0017Ñ¢±jDC\bÇè\u0016>\u0011£m¿¡\u0085Þ[\u007fÓ*%Q\u0010Î×`ä3|\u001cµ%f¤¶)Ä<r\u001029\u0010Iy \u008aËÎî\u0002°;§!- 0;\u008fäæùoçÄ\u0003ùµp¸\u0003\rÌR\\ÃBÅßb\u009ckpÿfçµ%\u0010\b8çGÍ@85O\u0092keM\u00ad`&\u0010Ìl\u008eÌ±Gðæ¿*z\u0091ùäÎ¤";
      int var19 = "8-\u008e1ó=VUcV\u0093}>nq¡2\u007f\u0096\u008b¥\u001f¾Ê\u0018\u0090wà²+\u0015\u0089ºÀéHØI&ú\u001c±%ÜLTÏ³\u009dt\u001a³±T¡ï\u0018\u0097\u009eó\u0083\u001cbß\u0001T\u000eËt\u0088¶5\u0095b¢\u0000Y\u0007\u009e\u001e!(¶ve\u0002\u0011ð\u0082\u009bè\u0012\u000eÖÎ¶o \u0087êñý+\r¦óN\u001e\u0083T\u001fSÜNn\u0012º¯KX»6\u0010\u0095 ]»\u0098µ\u009c6v\u0084÷\r¢Q:T\u00106)ÎR4Åä6\u0005%^\u0094)æÊ2 I*=\u009a4\u001a_1¨\u00178\u0088æä|É'.Ç\u0087¸ Á}`Ä°ªÓÂ\fÁ\u0010\r\u009fE?¡ÄÔ!\"C\u0090<å\r¤\u009d\u0018`ñªS6t²CØ\u008f\u0013\u007f\u000e×è`jM\u001b´Ï\u0080V\\\u0010}ÈØ|â'\u0017W3\u0012eò_³×/\u0010¶Û\u0018\u0006\u0001\u0097ìS\u000eêf\u0099\nnV\u008a\u0010Sß¶¯ä\u008a\u00114ô\u0096\fÇ`\u0085ò® %\u001d\u0091\u0002¦\u000eò¤\u0095ô])\"\u009aiµ\u0092ò\u008bÊ\u008aj \u009eç!\u0013µN\u008dÆ×(NæH\u000f¨Â¨aEX.#ÀÖT\u0017Ñ¢±jDC\bÇè\u0016>\u0011£m¿¡\u0085Þ[\u007fÓ*%Q\u0010Î×`ä3|\u001cµ%f¤¶)Ä<r\u001029\u0010Iy \u008aËÎî\u0002°;§!- 0;\u008fäæùoçÄ\u0003ùµp¸\u0003\rÌR\\ÃBÅßb\u009ckpÿfçµ%\u0010\b8çGÍ@85O\u0092keM\u00ad`&\u0010Ìl\u008eÌ±Gðæ¿*z\u0091ùäÎ¤".length();
      char var16 = '8';
      int var24 = -1;

      label54:
      while(true) {
         ++var24;
         String var25 = var17.substring(var24, var24 + var16);
         int var10001 = -1;

         while(true) {
            byte[] var21 = var13.doFinal(var25.getBytes("ISO-8859-1"));
            String var36 = c(var21).intern();
            switch (var10001) {
               case 0:
                  var20[var18++] = var36;
                  if ((var24 += var16) >= var19) {
                     q = var20;
                     t = new String[20];
                     D = new HashMap(13);
                     Cipher var0;
                     Cipher var27 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var38 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var11 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var11 << var1 * 8 >>> 56));
                     }

                     var27.init(2, var38.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var6 = new long[11];
                     int var3 = 0;
                     String var4 = "¼\u0014E\u008b:\u0091\u0015õ\nõ\u0092Ð:FÎ14'WÐ \u001e££\u0002ú\u0007\\ææVSA\u0091.yalWÔ\u0004§aD L4É\r¨ÒC\u0084\u008fÏqjÖÓ2\u008a\u0017\u009d'+V\u0098×w\u000f:Æ";
                     int var5 = "¼\u0014E\u008b:\u0091\u0015õ\nõ\u0092Ð:FÎ14'WÐ \u001e££\u0002ú\u0007\\ææVSA\u0091.yalWÔ\u0004§aD L4É\r¨ÒC\u0084\u008fÏqjÖÓ2\u008a\u0017\u009d'+V\u0098×w\u000f:Æ".length();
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
                                    B = var6;
                                    C = new Integer[11];
                                    return;
                                 }
                                 break;
                              default:
                                 var28[var10001] = var45;
                                 if (var2 < var5) {
                                    continue label36;
                                 }

                                 var4 = ")d=÷í\u0018sJ\u009bËÍñ&ô\u008d\u0014";
                                 var5 = ")d=÷í\u0018sJ\u009bËÍñ&ô\u008d\u0014".length();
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

                  var17 = "¬b;´\u0081\u0094P7R\u009a\u0017\u0080c\u00071])@Gd\u008ef\u0080i2Ïr¨µ\u007fÏ6ËêÈkoÆøm\u0018tiÁu\u0087T\u0006\u001dZ:ÛUÜ§\u0087\u000em\u0086ý\u0084y¸¯\u0015";
                  var19 = "¬b;´\u0081\u0094P7R\u009a\u0017\u0080c\u00071])@Gd\u008ef\u0080i2Ïr¨µ\u007fÏ6ËêÈkoÆøm\u0018tiÁu\u0087T\u0006\u001dZ:ÛUÜ§\u0087\u000em\u0086ý\u0084y¸¯\u0015".length();
                  var16 = '(';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26842;
      if (t[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = A.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               A.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("ce", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = q[var5].getBytes("ISO-8859-1");
         t[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return t[var5];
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
         throw new RuntimeException("ce" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int d(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 16228;
      if (C[var3] == null) {
         byte[] var4 = new byte[]{(byte)((int)(var1 >>> 56)), (byte)((int)(var1 >>> 48)), (byte)((int)(var1 >>> 40)), (byte)((int)(var1 >>> 32)), (byte)((int)(var1 >>> 24)), (byte)((int)(var1 >>> 16)), (byte)((int)(var1 >>> 8)), (byte)((int)var1)};
         long var5 = B[var3];
         byte[] var7 = new byte[]{(byte)((int)(var5 >>> 56)), (byte)((int)(var5 >>> 48)), (byte)((int)(var5 >>> 40)), (byte)((int)(var5 >>> 32)), (byte)((int)(var5 >>> 24)), (byte)((int)(var5 >>> 16)), (byte)((int)(var5 >>> 8)), (byte)((int)var5)};
         Long var8 = Thread.currentThread().getId();
         Object[] var9 = D.get(var8);

         byte[] var10;
         try {
            if (var9 == null) {
               var9 = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               D.put(var8, var9);
            }

            DESKeySpec var11 = new DESKeySpec(var4);
            SecretKey var12 = ((SecretKeyFactory)var9[1]).generateSecret(var11);
            Cipher var13 = (Cipher)var9[0];
            var13.init(2, var12, (IvParameterSpec)var9[2]);
            var10 = var13.doFinal(var7);
         } catch (Exception var14) {
            throw new RuntimeException("ce", var14);
         }

         int var15 = (var10[4] & 255) << 24 | (var10[5] & 255) << 16 | (var10[6] & 255) << 8 | var10[7] & 255;
         C[var3] = var15;
      }

      return C[var3];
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
         throw new RuntimeException("ce" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
