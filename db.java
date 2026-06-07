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
import net.minecraft.class_332;

public final class dB extends dA {
   private final cW a;
   private final bq b;
   private boolean c;
   private long d;
   private String e;
   private static final long f = d2.a(8324721898426999168L, -9222209646314477520L, MethodHandles.lookup().lookupClass()).a(269598833299766L);
   private static final String[] g;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final Integer[] k;
   private static final Map l;
   private static final long m;
   private static String TrilliumINC;

   public dB(long var1) {
      var1 = f ^ var1;
      long var3 = var1 ^ 22921036201470L;
      long var5 = var1 ^ 81908462469871L;
      super();
      this.a = new cW(true.s<invokedynamic>(3224, 6830691453014563299L ^ var1), var5);
      this.b = new bq(true.s<invokedynamic>(5083, 6815176559057847982L ^ var1), var3);
      this.ä<invokedynamic>(this, "", 3733808068209062981L, var1);
   }

   public void method_25394(class_332 param1, int param2, int param3, float param4) {
      // $FF: Couldn't be decompiled
   }

   private final void a(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean a(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean b(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public boolean method_25402(double param1, double param3, int param5) {
      // $FF: Couldn't be decompiled
   }

   public boolean method_25404(int param1, int param2, int param3) {
      // $FF: Couldn't be decompiled
   }

   public boolean method_25400(char var1, int var2) {
      long var3 = f ^ 96010944356045L;
      long var5 = var3 ^ 35578640675528L;
      long var7 = var3 ^ 131577879264118L;
      this.Ä<invokedynamic>(this, 6436496101726619558L, var3).g(new Object[]{var1, var5});
      this.Ä<invokedynamic>(this, 6384947451610913935L, var3).f(new Object[]{var7, var1});
      return super.method_25400(var1, var2);
   }

   public boolean method_25422() {
      return false;
   }

   public void method_25419() {
      // $FF: Couldn't be decompiled
   }

   static {
      long var16 = f ^ 36027244207321L;
      Cipher var18;
      Cipher var10000 = var18 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var19 = 1; var19 < 8; ++var19) {
         var10003[var19] = (byte)((int)(var16 << var19 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var25 = new String[17];
      int var23 = 0;
      String var22 = "\u0094\u000e&±\u0001\u0080\u008fh\u009eº!O\u0010\u0099¿n î6\u0084a\u0012ÝÒ´§øH\té®\u0015_ Q-}ó2³2±\u001dgcL\u00873õ8M^\f\u0099¤\u009e9®k\u000eðïðUí®Ódô¹ÊÛç?¶#ÿ@×½\u0017îHC_\r°ÆÍ^¶\u0005>\"#9ô¿«`\u0007þÖ,\u0084Ù(\u0001¸\u001a\u008d\nã5Ø\u0002N\u009ez\u0098ä|\u000e§\u0003H\tË«Z\u0091±\"\u001bí\u0014\u0087H*éSDÒª\u007f\nä\u0010È\u008f#\u009fñÃplÅ\u0000YðmßXÌ\u0018èjÏ)\u0003Ô×\u000e÷ì°t\u001c\u0093ú\u0005·b\u0092\u009a9bD·\u0010Ö\u0087©LØ\u0085O0\u0002ÊpÂ|\u008f×> \u009e\u0018\u001d÷ô%N4~'\u0015Ô¹qrp%Ã¬&É¢£ç\u0005|§±\u0019*\u0017ý\u0010}?\u0081\u0081¼d§èéðç\u0099\u0081\u001bËçP\u008cH\u0083aú\u0003\u0015\u0088½í\u009fS2F\u0005B¬Öÿld\u0090D\u0083pÉ\u0088¤Þ\u0006¼Ý\u001eÔÞYÝ)Hc¼§Á\u0095¨Ñzdè;¿-\u0013«\u008dâ[àx\u0087Cþí\u001dsèéÚû\u007f\"\u0090ê\u000e×\nÝ+Wi\u0010ö*\u0002Z¤ÎäG';s¾Ç%\f= \u0082\u0086jqÈ¦µ\u0014¼ï\u0000Ïè\u0003ÕTn\u0003ëi\u0098¡á0T=\u0088.PqLa8\u009f·\t\u0099tË\u0012¥À-×^\u0001\u0081w2cà\u0089ÕC\by¡©\u0005\u00ad\u0017Æñ¸\u0080Vç}\u0098öò¬ÙãJn¨p3\n\u0093Ë\u008dÐysß;ÃX\n0<_]\f\u0097\u007f\u0013e÷²\u0000¬a\u000eÜ&\u0006K\u009fEÁJ²|\u0097TÙÊ\u0014uZkÀ*\u0090sà>[É0÷\"\u009a°\u0012ý¤s\u00ad\u0085K\u009eÝÅh\u008b\rÎó,ÍØ\u009eÏ¨\n½\u0019\u0014ß7\u0000\u000f=÷4\u0087©4ëo+\u0093¿]\u0010\u0006\u0093£ð\u0091ï1\u001c`\u0086>_¨\u0092\u0097W";
      int var24 = "\u0094\u000e&±\u0001\u0080\u008fh\u009eº!O\u0010\u0099¿n î6\u0084a\u0012ÝÒ´§øH\té®\u0015_ Q-}ó2³2±\u001dgcL\u00873õ8M^\f\u0099¤\u009e9®k\u000eðïðUí®Ódô¹ÊÛç?¶#ÿ@×½\u0017îHC_\r°ÆÍ^¶\u0005>\"#9ô¿«`\u0007þÖ,\u0084Ù(\u0001¸\u001a\u008d\nã5Ø\u0002N\u009ez\u0098ä|\u000e§\u0003H\tË«Z\u0091±\"\u001bí\u0014\u0087H*éSDÒª\u007f\nä\u0010È\u008f#\u009fñÃplÅ\u0000YðmßXÌ\u0018èjÏ)\u0003Ô×\u000e÷ì°t\u001c\u0093ú\u0005·b\u0092\u009a9bD·\u0010Ö\u0087©LØ\u0085O0\u0002ÊpÂ|\u008f×> \u009e\u0018\u001d÷ô%N4~'\u0015Ô¹qrp%Ã¬&É¢£ç\u0005|§±\u0019*\u0017ý\u0010}?\u0081\u0081¼d§èéðç\u0099\u0081\u001bËçP\u008cH\u0083aú\u0003\u0015\u0088½í\u009fS2F\u0005B¬Öÿld\u0090D\u0083pÉ\u0088¤Þ\u0006¼Ý\u001eÔÞYÝ)Hc¼§Á\u0095¨Ñzdè;¿-\u0013«\u008dâ[àx\u0087Cþí\u001dsèéÚû\u007f\"\u0090ê\u000e×\nÝ+Wi\u0010ö*\u0002Z¤ÎäG';s¾Ç%\f= \u0082\u0086jqÈ¦µ\u0014¼ï\u0000Ïè\u0003ÕTn\u0003ëi\u0098¡á0T=\u0088.PqLa8\u009f·\t\u0099tË\u0012¥À-×^\u0001\u0081w2cà\u0089ÕC\by¡©\u0005\u00ad\u0017Æñ¸\u0080Vç}\u0098öò¬ÙãJn¨p3\n\u0093Ë\u008dÐysß;ÃX\n0<_]\f\u0097\u007f\u0013e÷²\u0000¬a\u000eÜ&\u0006K\u009fEÁJ²|\u0097TÙÊ\u0014uZkÀ*\u0090sà>[É0÷\"\u009a°\u0012ý¤s\u00ad\u0085K\u009eÝÅh\u008b\rÎó,ÍØ\u009eÏ¨\n½\u0019\u0014ß7\u0000\u000f=÷4\u0087©4ëo+\u0093¿]\u0010\u0006\u0093£ð\u0091ï1\u001c`\u0086>_¨\u0092\u0097W".length();
      char var21 = 16;
      int var29 = -1;

      label64:
      while(true) {
         ++var29;
         String var30 = var22.substring(var29, var29 + var21);
         int var10001 = -1;

         while(true) {
            byte[] var26 = var18.doFinal(var30.getBytes("ISO-8859-1"));
            String var43 = a(var26).intern();
            switch (var10001) {
               case 0:
                  var25[var23++] = var43;
                  if ((var29 += var21) >= var24) {
                     g = var25;
                     h = new String[17];
                     l = new HashMap(13);
                     Cipher var5;
                     Cipher var32 = var5 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var45 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var6 = 1; var6 < 8; ++var6) {
                        var10003[var6] = (byte)((int)(var16 << var6 * 8 >>> 56));
                     }

                     var32.init(2, var45.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long[] var11 = new long[18];
                     int var8 = 0;
                     String var9 = "Z\u001c\u0092øyÎÇ&ËÄcØÞ§í\u008f{\u0082\u008bnï,¯ý\u0093â\"|«\u0010h\u0010Ò;\u008d\u009ey'í$5¬lN¬æi\u008a\u001fK/\u0092Ñ-t\u009doÄ\u0016¾MFY \u0014\u008b\u0096£\u0006Xg}H\u0001ÝdÔÍ(Â6su0\u0013\u008c\u0098t'ÀÐsI÷ËjâÆ\u0015_qÕ$f\u0081ÿ\u0003¿Þg\u000e ½\u008d\u0004~=ò*\u009d:Ë\u0089b¥c&Å";
                     int var10 = "Z\u001c\u0092øyÎÇ&ËÄcØÞ§í\u008f{\u0082\u008bnï,¯ý\u0093â\"|«\u0010h\u0010Ò;\u008d\u009ey'í$5¬lN¬æi\u008a\u001fK/\u0092Ñ-t\u009doÄ\u0016¾MFY \u0014\u008b\u0096£\u0006Xg}H\u0001ÝdÔÍ(Â6su0\u0013\u008c\u0098t'ÀÐsI÷ËjâÆ\u0015_qÕ$f\u0081ÿ\u0003¿Þg\u000e ½\u008d\u0004~=ò*\u009d:Ë\u0089b¥c&Å".length();
                     int var7 = 0;

                     label46:
                     while(true) {
                        var10001 = var7;
                        var7 += 8;
                        byte[] var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                        long[] var33 = var11;
                        var10001 = var8++;
                        long var46 = ((long)var12[0] & 255L) << 56 | ((long)var12[1] & 255L) << 48 | ((long)var12[2] & 255L) << 40 | ((long)var12[3] & 255L) << 32 | ((long)var12[4] & 255L) << 24 | ((long)var12[5] & 255L) << 16 | ((long)var12[6] & 255L) << 8 | (long)var12[7] & 255L;
                        byte var52 = -1;

                        while(true) {
                           long var13 = var46;
                           byte[] var15 = var5.doFinal(new byte[]{(byte)((int)(var13 >>> 56)), (byte)((int)(var13 >>> 48)), (byte)((int)(var13 >>> 40)), (byte)((int)(var13 >>> 32)), (byte)((int)(var13 >>> 24)), (byte)((int)(var13 >>> 16)), (byte)((int)(var13 >>> 8)), (byte)((int)var13)});
                           long var55 = ((long)var15[0] & 255L) << 56 | ((long)var15[1] & 255L) << 48 | ((long)var15[2] & 255L) << 40 | ((long)var15[3] & 255L) << 32 | ((long)var15[4] & 255L) << 24 | ((long)var15[5] & 255L) << 16 | ((long)var15[6] & 255L) << 8 | (long)var15[7] & 255L;
                           switch (var52) {
                              case 0:
                                 var33[var10001] = var55;
                                 if (var7 >= var10) {
                                    j = var11;
                                    k = new Integer[18];
                                    Cipher var0;
                                    Cipher var34 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                                    SecretKeyFactory var48 = SecretKeyFactory.getInstance("DES");
                                    byte[] var54 = new byte[]{(byte)((int)(var16 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                                    for(int var1 = 1; var1 < 8; ++var1) {
                                       var54[var1] = (byte)((int)(var16 << var1 * 8 >>> 56));
                                    }

                                    var34.init(2, var48.generateSecret(new DESKeySpec(var54)), new IvParameterSpec(new byte[8]));
                                    long var2 = 3534054118245533099L;
                                    byte[] var4 = var0.doFinal(new byte[]{(byte)((int)(var2 >>> 56)), (byte)((int)(var2 >>> 48)), (byte)((int)(var2 >>> 40)), (byte)((int)(var2 >>> 32)), (byte)((int)(var2 >>> 24)), (byte)((int)(var2 >>> 16)), (byte)((int)(var2 >>> 8)), (byte)((int)var2)});
                                    long var49 = ((long)var4[0] & 255L) << 56 | ((long)var4[1] & 255L) << 48 | ((long)var4[2] & 255L) << 40 | ((long)var4[3] & 255L) << 32 | ((long)var4[4] & 255L) << 24 | ((long)var4[5] & 255L) << 16 | ((long)var4[6] & 255L) << 8 | (long)var4[7] & 255L;
                                    var10001 = -1;
                                    m = var49;
                                    return;
                                 }
                                 break;
                              default:
                                 var33[var10001] = var55;
                                 if (var7 < var10) {
                                    continue label46;
                                 }

                                 var9 = "ûI²sÁgò\u0096\u001c\u001d OÕ\u001eöC";
                                 var10 = "ûI²sÁgò\u0096\u001c\u001d OÕ\u001eöC".length();
                                 var7 = 0;
                           }

                           var10001 = var7;
                           var7 += 8;
                           var12 = var9.substring(var10001, var7).getBytes("ISO-8859-1");
                           var33 = var11;
                           var10001 = var8++;
                           var46 = ((long)var12[0] & 255L) << 56 | ((long)var12[1] & 255L) << 48 | ((long)var12[2] & 255L) << 40 | ((long)var12[3] & 255L) << 32 | ((long)var12[4] & 255L) << 24 | ((long)var12[5] & 255L) << 16 | ((long)var12[6] & 255L) << 8 | (long)var12[7] & 255L;
                           var52 = 0;
                        }
                     }
                  }

                  var21 = var22.charAt(var29);
                  break;
               default:
                  var25[var23++] = var43;
                  if ((var29 += var21) < var24) {
                     var21 = var22.charAt(var29);
                     continue label64;
                  }

                  var22 = "W~töî+B\\7Þ®\u0012ãl\u0017Ö\u0001ý2\u0001`ËÒªä{©®d8à`\u0012âÖo\u0018§\u0000¿ÖÊÎÒO\u0088\u0089£\u0004d\u0018\u0088G·ö\u0081ÆÈFü%ùüÀÐÌ%\u0088\u0005\u009fÊ\u0013\u0014\u0098\u001d%\u009a`Ës\u0087X¢Yâ;=ÃÐ\u0080O`\u0001\u0006ñ\u008c\u0018ÌCÍ<' \u009a_Ø%~ÆÇ\u001a_qgAe» ÞÄ|";
                  var24 = "W~töî+B\\7Þ®\u0012ãl\u0017Ö\u0001ý2\u0001`ËÒªä{©®d8à`\u0012âÖo\u0018§\u0000¿ÖÊÎÒO\u0088\u0089£\u0004d\u0018\u0088G·ö\u0081ÆÈFü%ùüÀÐÌ%\u0088\u0005\u009fÊ\u0013\u0014\u0098\u001d%\u009a`Ës\u0087X¢Yâ;=ÃÐ\u0080O`\u0001\u0006ñ\u008c\u0018ÌCÍ<' \u009a_Ø%~ÆÇ\u001a_qgAe» ÞÄ|".length();
                  var21 = '`';
                  var29 = -1;
            }

            ++var29;
            var30 = var22.substring(var29, var29 + var21);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26500;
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
            throw new RuntimeException("dB", var10);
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
         throw new RuntimeException("dB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static int b(int var0, long var1) {
      int var3 = var0 ^ (int)(var1 & 32767L) ^ 22822;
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
            throw new RuntimeException("dB", var14);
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
         throw new RuntimeException("dB" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Well well well Look who is here";
   }
}
