import java.io.File;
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

public class bx extends br {
   private static final long b = d2.a(2280446614545608100L, 5159096577538179919L, MethodHandles.lookup().lookupClass()).a(7061692502489L);
   private static final String[] c;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long g;
   private static String TrilliumINC;

   public bx(long var1) {
      var1 = b ^ var1;
      super(-2740271995471328151L.I<invokedynamic>(-2740271995471328151L, var1));
   }

   public int a(Object[] p1) {
      return (int)g;
   }

   private static void lambda$check$0(byte[] param0, File param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var5 = b ^ 135355935924323L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var8 = 1; var8 < 8; ++var8) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[12];
      int var12 = 0;
      String var11 = "?¹§\u0093|t\u007f\u00ad.\u008cT¿\u0098\u009c½\u0006\u0010-y2\tùÎ/»\u0086OÚ\u0012¼ß}:\u0010u9\"0¦\u001c-þ§C?N\u008cÄ\u008eÑ(;à§\u001d\u001aÝ ÿ×$EF\u0082\u009ej g¿ãÿ\u0011o&\u0082cÌ\u0002\u0095\u000eSä\u001aù)%s\u009bw\u009b?pßò4j\u001c\u0012\u0096Õà\"¥\u001f\b²¹Ë@gqR\u001c\u008dõEBdT%\u0005\u0003YE\r\u0092úùá±Øloély¢\u00adéÛ8c©q<et#\u0017z\u0017\u008a¹nQ\u00875hj\u0007\u0001È\u0095 M¸-\u008c\u0012©\u008d¬K\u009c¾3?î\u0006\u009eÍ\u001fMÈ;\u00864x5'{3,\u009c3\u0087/]\u001a>í(þ\t\u0010DÔ;ÀãÇKz\u0007[cl½S,\f@}]\u001c°êQ¦æ\u0005÷U1:ªÇÎj.Ómí\u0082\u0081b\u009b\u009d{}\u0018ø)Xm\u001dC«\u0086y\u008fä\u0001\u0089~ _O\u0011.K\u0099dc\u0007`ËÄÛ\u0007\u001e$\u000bÝÀîp\u009fk}æÅë±ºy\u0098mU\u0001\b\u0081G\u0005'\u000fdÜ×}\u009c4À\u001cjo\u0005l\u0097Q\u001f\u0082æZxÃ¯ \u0095\r¿XxgePùZ³þ\u0090³^\u008aK\u008e`: \u008cG\u0097iò\"\u00109)l\u008aé\u0092\u0005\tÇÞ[,{C\u0089ïhMXS\u009a«\u0013\u0019\u0083R\u0006\u0004ôG\u0093á\u008a\u0094Ãæõ\u00017Üå\\{\u0010¦\u0004pÑ\u0011\u0087g\u0092\u000e?#Ìïn½r\u0010Êp\u0087Ö¨%4\u0004#íò\u0093¡\tÒx";
      int var13 = "?¹§\u0093|t\u007f\u00ad.\u008cT¿\u0098\u009c½\u0006\u0010-y2\tùÎ/»\u0086OÚ\u0012¼ß}:\u0010u9\"0¦\u001c-þ§C?N\u008cÄ\u008eÑ(;à§\u001d\u001aÝ ÿ×$EF\u0082\u009ej g¿ãÿ\u0011o&\u0082cÌ\u0002\u0095\u000eSä\u001aù)%s\u009bw\u009b?pßò4j\u001c\u0012\u0096Õà\"¥\u001f\b²¹Ë@gqR\u001c\u008dõEBdT%\u0005\u0003YE\r\u0092úùá±Øloély¢\u00adéÛ8c©q<et#\u0017z\u0017\u008a¹nQ\u00875hj\u0007\u0001È\u0095 M¸-\u008c\u0012©\u008d¬K\u009c¾3?î\u0006\u009eÍ\u001fMÈ;\u00864x5'{3,\u009c3\u0087/]\u001a>í(þ\t\u0010DÔ;ÀãÇKz\u0007[cl½S,\f@}]\u001c°êQ¦æ\u0005÷U1:ªÇÎj.Ómí\u0082\u0081b\u009b\u009d{}\u0018ø)Xm\u001dC«\u0086y\u008fä\u0001\u0089~ _O\u0011.K\u0099dc\u0007`ËÄÛ\u0007\u001e$\u000bÝÀîp\u009fk}æÅë±ºy\u0098mU\u0001\b\u0081G\u0005'\u000fdÜ×}\u009c4À\u001cjo\u0005l\u0097Q\u001f\u0082æZxÃ¯ \u0095\r¿XxgePùZ³þ\u0090³^\u008aK\u008e`: \u008cG\u0097iò\"\u00109)l\u008aé\u0092\u0005\tÇÞ[,{C\u0089ïhMXS\u009a«\u0013\u0019\u0083R\u0006\u0004ôG\u0093á\u008a\u0094Ãæõ\u00017Üå\\{\u0010¦\u0004pÑ\u0011\u0087g\u0092\u000e?#Ìïn½r\u0010Êp\u0087Ö¨%4\u0004#íò\u0093¡\tÒx".length();
      char var10 = 16;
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
                     c = var14;
                     e = new String[12];
                     Cipher var0;
                     Cipher var20 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var28 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var20.init(2, var28.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 2668971813751137245L;
                     byte[] var4 = var0.doFinal(new byte[]{(byte)((int)(var2 >>> 56)), (byte)((int)(var2 >>> 48)), (byte)((int)(var2 >>> 40)), (byte)((int)(var2 >>> 32)), (byte)((int)(var2 >>> 24)), (byte)((int)(var2 >>> 16)), (byte)((int)(var2 >>> 8)), (byte)((int)var2)});
                     long var29 = ((long)var4[0] & 255L) << 56 | ((long)var4[1] & 255L) << 48 | ((long)var4[2] & 255L) << 40 | ((long)var4[3] & 255L) << 32 | ((long)var4[4] & 255L) << 24 | ((long)var4[5] & 255L) << 16 | ((long)var4[6] & 255L) << 8 | (long)var4[7] & 255L;
                     var10001 = -1;
                     g = var29;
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

                  var11 = "þn\u007f¯%.\u007f=§5bäa%\u00ad\u0092\u0010BßK¢¤\u0017Ù}%ÞÝµ8s§Þ";
                  var13 = "þn\u007f¯%.\u007f=§5bäa%\u00ad\u0092\u0010BßK¢¤\u0017Ù}%ÞÝµ8s§Þ".length();
                  var10 = 16;
                  var17 = -1;
            }

            ++var17;
            var18 = var11.substring(var17, var17 + var10);
            var10001 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23226;
      if (e[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = f.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("bx", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = c[var5].getBytes("ISO-8859-1");
         e[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return e[var5];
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
         throw new RuntimeException("bx" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
