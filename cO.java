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

public final class co extends bW implements bG {
   private final bQ a;
   private final bM e;
   private final cZ b;
   private boolean c;
   private static final long g = d2.a(-2329967251535188473L, -168613248965895765L, MethodHandles.lookup().lookupClass()).a(34797711588213L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static String WalmartSolutions;

   public co(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 118985156180062L;
      long var5 = var1 ^ 29917981471403L;
      long var7 = var1 ^ 127313809488908L;
      long var9 = var1 ^ 119017244872076L;
      long var10001 = var1 ^ 55687457831798L;
      int var11 = (int)((var1 ^ 55687457831798L) >>> 48);
      int var12 = (int)(var10001 << 16 >>> 32);
      int var13 = (int)(var10001 << 48 >>> 48);
      long var14 = var1 ^ 84054159854380L;
      super(true.l<invokedynamic>(13435, 6467890081211437820L ^ var1), 2597547367445848140L.I<invokedynamic>(2597547367445848140L, var1), var7, true.l<invokedynamic>(22599, 7228264681551838917L ^ var1));
      this.a = this.a(true.l<invokedynamic>(6636, 2892811975059144556L ^ var1), 30.0F, 50.0F, var14, 20.0F, 500.0F).a(true.l<invokedynamic>(26626, 7103891619781774980L ^ var1), var5);
      this.e = this.a(true.l<invokedynamic>(7548, 6570377742692842488L ^ var1), false, var3).a(true.l<invokedynamic>(3146, 8999497917343165129L ^ var1), (short)var11, var12, (short)var13);
      this.b = new cZ(var9);
      this.ä<invokedynamic>(this, true, 2626734706007881562L, var1);
   }

   @aW
   public final void a(@NotNull aB param1) {
      // $FF: Couldn't be decompiled
   }

   public bE a(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean b(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void c(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 138684156459332L;
      long var6 = var2 ^ 86742304423165L;
      -7237779980316008855L.I<invokedynamic>(-7237779980316008855L, var2).a(new Object[]{var4}).a(this, var6);
   }

   public void d(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 102154739358197L;
      long var6 = var2 ^ 23226737518635L;
      -4954206165693710632L.I<invokedynamic>(-4954206165693710632L, var2).a(new Object[]{var4}).b(var6, this);
   }

   static {
      long var0 = g ^ 52265740345577L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[7];
      int var7 = 0;
      String var6 = "X{1\u0018LëôûNÊZ1h\u0018½Ç¬Ä\u000fÎF\u009c\u0005ÿ\u0089Ë\u008b\u009dÃ\"õþ\u000eYRºh\u000f6(°\u0012ò×²\u0014\u008cáRÈlzÇ\u000fÊMà.(h\u009b\u0017þ=b1eÌä\u0089°5 Ij¿º¨Ô\u0010D>¦¶äkNÏp:Ì®7¬ø\u0016O\u0019»\u007fÎ)\\3³\u0018YZõÂ¼À_¢ßÅ°L'ëÓ:½z|\u0081øÆá+\u0010\u008c1Z¬E\u0081Ù\u0095\u008fì\u0086\fý^&°(\u001c\u0080ëì\"E\u001f\u0006¹æÿóL^'÷\u0082\u00064i:\u0088\u0018\u0099ùpp\u0082b\u0095=oÏ(·Lð®z½";
      int var8 = "X{1\u0018LëôûNÊZ1h\u0018½Ç¬Ä\u000fÎF\u009c\u0005ÿ\u0089Ë\u008b\u009dÃ\"õþ\u000eYRºh\u000f6(°\u0012ò×²\u0014\u008cáRÈlzÇ\u000fÊMà.(h\u009b\u0017þ=b1eÌä\u0089°5 Ij¿º¨Ô\u0010D>¦¶äkNÏp:Ì®7¬ø\u0016O\u0019»\u007fÎ)\\3³\u0018YZõÂ¼À_¢ßÅ°L'ëÓ:½z|\u0081øÆá+\u0010\u008c1Z¬E\u0081Ù\u0095\u008fì\u0086\fý^&°(\u001c\u0080ëì\"E\u001f\u0006¹æÿóL^'÷\u0082\u00064i:\u0088\u0018\u0099ùpp\u0082b\u0095=oÏ(·Lð®z½".length();
      char var5 = 'H';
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
                     h = var9;
                     i = new String[7];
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

                  var6 = "\u001a\u0012&5ó?\u007fì\u00adÛ\u0014Å\u0014Ì4P¯Ïý\u0000¹\u0015¢ì(\u008a<5,\u0013\u008cÉ\u001b\u000fè½ZZ±\u0087\u0001\u0002T\u0000\u0083\u0011Dâ¤¹\u0080ûTzÃp\u0084±Oÿ\u009aaA\u000f\u0010fêü]æQ\u000fÖ\tK\u000bÁQö\u0015j";
                  var8 = "\u001a\u0012&5ó?\u007fì\u00adÛ\u0014Å\u0014Ì4P¯Ïý\u0000¹\u0015¢ì(\u008a<5,\u0013\u008cÉ\u001b\u000fè½ZZ±\u0087\u0001\u0002T\u0000\u0083\u0011Dâ¤¹\u0080ûTzÃp\u0084±Oÿ\u009aaA\u000f\u0010fêü]æQ\u000fÖ\tK\u000bÁQö\u0015j".length();
                  var5 = '@';
                  var12 = -1;
            }

            ++var12;
            var13 = var6.substring(var12, var12 + var5);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 16982;
      if (i[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = j.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("co", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = h[var5].getBytes("ISO-8859-1");
         i[var5] = c(((Cipher)var4[0]).doFinal(var9));
      }

      return i[var5];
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
         throw new RuntimeException("co" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
