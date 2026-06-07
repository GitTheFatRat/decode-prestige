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

public final class bb {
   private f a;
   private int b;
   private static final long c = d2.a(8964979319817140169L, -5129112503808993337L, MethodHandles.lookup().lookupClass()).a(104301905963340L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static int _This crack does not belong to you pal Move along T HQ _;

   public bb(short var1, long var2, @NotNull f var4, int var5) {
      long var6 = ((long)var1 << 48 | var2 << 16 >>> 16) ^ c;
      Intrinsics.checkNotNullParameter(var4, true.u<invokedynamic>(2747, 7227502165548407872L ^ var6));
      super();
      this.ä<invokedynamic>(this, var4, 2631932198873081058L, var6);
      this.ä<invokedynamic>(this, var5, 2632149235984626942L, var6);
   }

   public final f a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      return this.Ä<invokedynamic>(this, 6877447991482539797L, var2);
   }

   public final void a(long var1, @NotNull f var3) {
      var1 = c ^ var1;
      Intrinsics.checkNotNullParameter(var3, true.u<invokedynamic>(1451, 1191691759133554808L ^ var1));
      this.ä<invokedynamic>(this, var3, -3481286481980764213L, var1);
   }

   public final int a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = c ^ var2;
      return this.Ä<invokedynamic>(this, -4941739977834009838L, var2);
   }

   public final void a(Object[] var1) {
      int var4 = (Integer)var1[0];
      long var2 = (Long)var1[1];
      var2 = c ^ var2;
      this.ä<invokedynamic>(this, var4, -2229185399678160535L, var2);
   }

   static {
      long var0 = c ^ 139275772818437L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[2];
      int var7 = 0;
      String var6 = "\u001añÈm+\u0099ÝfÑ©`÷\u0088ª;\"\u0010¾àw\u0018\u000eoò½ôC³\u007f_Iæ\u0080";
      int var8 = "\u001añÈm+\u0099ÝfÑ©`÷\u0088ª;\"\u0010¾àw\u0018\u000eoò½ôC³\u007f_Iæ\u0080".length();
      char var5 = 16;
      int var4 = -1;

      while(true) {
         ++var4;
         byte[] var10 = var2.doFinal(var6.substring(var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = a(var10).intern();
         boolean var10001 = true;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            d = var9;
            e = new String[2];
            return;
         }

         var5 = var6.charAt(var4);
      }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 13150;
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
            throw new RuntimeException("bb", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = d[var5].getBytes("ISO-8859-1");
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
         throw new RuntimeException("bb" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "WelmerSalatin wos hur";
   }
}
