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
import org.jetbrains.annotations.NotNull;

public final class cR extends bW {
   private final bO a;
   private final bQ b;
   private final bQ c;
   private cZ d;
   private cZ e;
   private boolean f;
   private boolean g;
   private static final long h = d2.a(-6672202048497523655L, 5713315792640722595L, MethodHandles.lookup().lookupClass()).a(126708488050555L);
   private static final String[] i;
   private static final String[] j;
   private static final Map k = new HashMap(13);
   private static final long l;
   private static String WalmartSolutions;

   public cR(long var1) {
      var1 = h ^ var1;
      long var3 = var1 ^ 38335993149392L;
      long var5 = var1 ^ 81512431827319L;
      long var7 = var1 ^ 94380923996407L;
      long var10001 = var1 ^ 123750707705592L;
      int var9 = (int)((var1 ^ 123750707705592L) >>> 48);
      int var10 = (int)(var10001 << 16 >>> 48);
      int var11 = (int)(var10001 << 32 >>> 32);
      var10001 = var1 ^ 90194009453463L;
      int var12 = (int)((var1 ^ 90194009453463L) >>> 56);
      long var13 = var10001 << 8 >>> 8;
      long var15 = var1 ^ 129306361564759L;
      super(true.y<invokedynamic>(8602, 509671739387347556L ^ var1), -6833761337087029739L.I<invokedynamic>(-6833761337087029739L, var1), var5, true.y<invokedynamic>(5298, 2207796281381500736L ^ var1));
      this.a = this.a((byte)var12, var13, true.y<invokedynamic>(21272, 2990847701684547808L ^ var1), 100.0F, 0.0F, 100.0F).a((short)var9, (short)var10, var11, true.y<invokedynamic>(2764, 2632083955294972211L ^ var1));
      this.b = this.a(true.y<invokedynamic>(2303, 5469835072669723398L ^ var1), 100.0F, 200.0F, var15, 0.0F, 400.0F).a(true.y<invokedynamic>(3200, 6784926276089950074L ^ var1), var3);
      this.c = this.a(true.y<invokedynamic>(31310, 501972821112281525L ^ var1), 10.0F, 30.0F, var15, 0.0F, 50.0F).a(true.y<invokedynamic>(27478, 8691824833117636773L ^ var1), var3);
      this.ä<invokedynamic>(this, new cZ(var7), -6849746252305796709L, var1);
      this.ä<invokedynamic>(this, new cZ(var7), -6845140867831844105L, var1);
   }

   @aW
   public final void a(@NotNull aB param1) {
      // $FF: Couldn't be decompiled
   }

   @aW
   public final void a(@NotNull aF param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var5 = h ^ 33358040481116L;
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
      String var11 = "\u0001ýDj¬>çÕÆÑ2Ýwûº\u0004çØ\u0017p\u008d£\u00805\u0088\bÉr\u000eè\u0099õ\u0085\u0082=¬\u0085DÉã\u0000\u0089|aeaX¹ÀÏâ\u008f¹ãKK 5u÷\u0012\u0090j©å¤ùS\u009f\u009dá\u001f\u0090SèÏ\u001dÄ\u001cë\nÀä\"\u0091\u008ba\u0014\u001e\u0010ÀÑ\u0099ÈÐ4W\u0082¢¡{\u0081\n¹Øû ÅFúÃ&ò°ñA4@C\u0015Ò\b\b@XcfÉ\u0095V\u0094G\u0099öc\b¸\u009câ\u0010÷Bh¤Y\u00ad´²-\u001f\\Òó5\u0091®(Õp%\u0085Ý=Y;ßC\u0094x\nmÆÑJN|\u0083ëtÔiÀxí^C42\\Óá\u0087\u001døN\u009f\u0096\u0010Æ\n\f\u00007û8\u0092\u0084\u0005ý¨\u0002\r¢k\u0010\u000b³\u0015kø\u0019\u0004¨G\tÿ÷\u001fäk\u0089";
      int var13 = "\u0001ýDj¬>çÕÆÑ2Ýwûº\u0004çØ\u0017p\u008d£\u00805\u0088\bÉr\u000eè\u0099õ\u0085\u0082=¬\u0085DÉã\u0000\u0089|aeaX¹ÀÏâ\u008f¹ãKK 5u÷\u0012\u0090j©å¤ùS\u009f\u009dá\u001f\u0090SèÏ\u001dÄ\u001cë\nÀä\"\u0091\u008ba\u0014\u001e\u0010ÀÑ\u0099ÈÐ4W\u0082¢¡{\u0081\n¹Øû ÅFúÃ&ò°ñA4@C\u0015Ò\b\b@XcfÉ\u0095V\u0094G\u0099öc\b¸\u009câ\u0010÷Bh¤Y\u00ad´²-\u001f\\Òó5\u0091®(Õp%\u0085Ý=Y;ßC\u0094x\nmÆÑJN|\u0083ëtÔiÀxí^C42\\Óá\u0087\u001døN\u009f\u0096\u0010Æ\n\f\u00007û8\u0092\u0084\u0005ý¨\u0002\r¢k\u0010\u000b³\u0015kø\u0019\u0004¨G\tÿ÷\u001fäk\u0089".length();
      char var10 = '8';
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
                     i = var14;
                     j = new String[10];
                     Cipher var0;
                     Cipher var20 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var28 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var20.init(2, var28.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = -2446998656263915907L;
                     byte[] var4 = var0.doFinal(new byte[]{(byte)((int)(var2 >>> 56)), (byte)((int)(var2 >>> 48)), (byte)((int)(var2 >>> 40)), (byte)((int)(var2 >>> 32)), (byte)((int)(var2 >>> 24)), (byte)((int)(var2 >>> 16)), (byte)((int)(var2 >>> 8)), (byte)((int)var2)});
                     long var29 = ((long)var4[0] & 255L) << 56 | ((long)var4[1] & 255L) << 48 | ((long)var4[2] & 255L) << 40 | ((long)var4[3] & 255L) << 32 | ((long)var4[4] & 255L) << 24 | ((long)var4[5] & 255L) << 16 | ((long)var4[6] & 255L) << 8 | (long)var4[7] & 255L;
                     var10001 = -1;
                     l = var29;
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

                  var11 = "¯ì¡å\u001eá`Z\u0081\u008aý³ê\u0015\u0099¬(ÔÕ/úáÀ\u001duâô\b\u0003\n\u0080\u0088Î8\u0001E7\u0086§\u0007zÀ;\u0084÷\u0099@yd×°Å\bæï5ÂÈ\u008d\u0019ÚjNqëÜP\u0004s\t\u001aE\u001a$û\u0081Ø5Õ|Õ\u001c\u0016ÇÖâQ%À\u0006nÈ/aáÞ¿KJæ\u0002\u0018Ys×Ï²ûþ\u0007$<xðÂyLÉdXP<¨\u0087¹³\u0086\nþ\u0006Ò-çþzÚÄÃG\u0018¯Ð72üBÖÝc[_ê«÷\u0015'\u001eó\u0097ß`ÛÞ@\u0092\u0099\u000b©ª\u0082|0\u009d\u001c\u0001ðöaT\u0003RýìI¦#Àq\u007fÚ\u0080\u008b\u0081ËWwÜ{zh\u0016";
                  var13 = "¯ì¡å\u001eá`Z\u0081\u008aý³ê\u0015\u0099¬(ÔÕ/úáÀ\u001duâô\b\u0003\n\u0080\u0088Î8\u0001E7\u0086§\u0007zÀ;\u0084÷\u0099@yd×°Å\bæï5ÂÈ\u008d\u0019ÚjNqëÜP\u0004s\t\u001aE\u001a$û\u0081Ø5Õ|Õ\u001c\u0016ÇÖâQ%À\u0006nÈ/aáÞ¿KJæ\u0002\u0018Ys×Ï²ûþ\u0007$<xðÂyLÉdXP<¨\u0087¹³\u0086\nþ\u0006Ò-çþzÚÄÃG\u0018¯Ð72üBÖÝc[_ê«÷\u0015'\u001eó\u0097ß`ÛÞ@\u0092\u0099\u000b©ª\u0082|0\u009d\u001c\u0001ðöaT\u0003RýìI¦#Àq\u007fÚ\u0080\u008b\u0081ËWwÜ{zh\u0016".length();
                  var10 = 'x';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 593;
      if (j[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = k.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("cR", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = i[var5].getBytes("ISO-8859-1");
         j[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return j[var5];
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
         throw new RuntimeException("cR" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Are you trying to steal this crack or smth W S";
   }
}
