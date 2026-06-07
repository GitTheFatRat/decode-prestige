import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.class_2960;
import org.jetbrains.annotations.NotNull;

public final class G extends E {
   private final b a;
   private final class_2960 b;
   private final ArrayList c;
   private boolean d;
   private float e;
   private float f;
   private static final long g = d2.a(4566963717798060149L, -6201679846077441353L, MethodHandles.lookup().lookupClass()).a(186185152198947L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static final long k;
   private static int _This crack does not belong to you pal Move along T HQ _;

   public G(@NotNull b param1, long param2, float param4, float param5, float param6, float param7) {
      // $FF: Couldn't be decompiled
   }

   public final ArrayList a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = g ^ var2;
      return this.Ä<invokedynamic>(this, -2171000252318520627L, var2);
   }

   public void e(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void f(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void g(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void h(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void i(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   private final boolean a(Object[] param1) {
      // $FF: Couldn't be decompiled
   }

   public void j(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 0L;
      long var6 = var2 ^ 0L;
      String[] var10000 = -6072741202646189815L.ã<invokedynamic>(-6072741202646189815L, var2);
      super.j(new Object[]{var6});
      Iterable var9 = (Iterable)this.Ä<invokedynamic>(this, -6077603054858592070L, var2);
      String[] var8 = var10000;
      boolean var10 = false;

      label43:
      for(Object var12 : var9) {
         M var13 = (M)var12;
         boolean var14 = false;

         try {
            var13.j(new Object[]{var4});
         } catch (RuntimeException var16) {
            var17 = var16;
            boolean var10001 = false;
            throw var17.ã<invokedynamic>(var17, -6184015949874416311L, var2);
         }

         do {
            try {
               var10000 = var8;
               if (var2 > 0L) {
                  if (var8 != null) {
                     return;
                  }

                  var10000 = var8;
               }

               if (var10000 == null) {
                  continue label43;
               }
            } catch (RuntimeException var15) {
               var17 = var15;
               boolean var19 = false;
               throw var17.ã<invokedynamic>(var17, -6184015949874416311L, var2);
            }
         } while(var2 < 0L);

         return;
      }

   }

   static {
      long var5 = g ^ 8829270916908L;
      Cipher var7;
      Cipher var10000 = var7 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var8 = 1; var8 < 8; ++var8) {
         var10003[var8] = (byte)((int)(var5 << var8 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var14 = new String[11];
      int var12 = 0;
      String var11 = "%×§ìRÿ\u0092T\u001e\u009eØ¿¼ÿÖ\u0000Yy\u001f\tt,)\u009fJ[\u0017ån4{VÆ\rj\u0083c\rc#X>G§WE¸Q»ÇÌýV\u009cí$»iêgþ\u0082]\u0093çië%°C\u0001É¢±ª+½v\u0094#±ð\u0089=-Â\u0088ô\u0011Ð[xaèÝ? ó\u009dO©Í\u001aA$Üm»\u0086Y½\u00034¼ôö\u008c\u0084~6*äô1\u0001c\u0091É\u0097\u0010\u0092î\u0084\u0013/×b}F©¾ã\u0013.]æ\u0018l;Má4&J©Ê~S4'\u008cJ\u0089¥³£\u0086û½N^@Tï¡zòífìÛ$Ö²7ÇÿôfÈ\u001av\u0090H\u008b)gÝÊÏÆÏ\u007fÊS<*NÂ£\u0015c\u0015aý£õ2\u0007Ñ2wÿ|5\u000b¬U|\u0005Ñ\u009f$\u0018þS\u0018]ªF\tr>'ïV\u001aêûÃS±\u000e\u001fsy\u0013¼ð*(\u0010a\u0094 ¶\u0082\u008f\u0086lìY^\u0094úHZò\u0010PþæÒekù(\u0085Bº\u0095ûÿd<(\u008cÍ\u007f5\u0098\u0012fÃB&{\u001a5#\fT\u0097\u0007|{^y¡u\tã\u008cm`!2\u0007ä\u0006\u0001V£¼\u009eo";
      int var13 = "%×§ìRÿ\u0092T\u001e\u009eØ¿¼ÿÖ\u0000Yy\u001f\tt,)\u009fJ[\u0017ån4{VÆ\rj\u0083c\rc#X>G§WE¸Q»ÇÌýV\u009cí$»iêgþ\u0082]\u0093çië%°C\u0001É¢±ª+½v\u0094#±ð\u0089=-Â\u0088ô\u0011Ð[xaèÝ? ó\u009dO©Í\u001aA$Üm»\u0086Y½\u00034¼ôö\u008c\u0084~6*äô1\u0001c\u0091É\u0097\u0010\u0092î\u0084\u0013/×b}F©¾ã\u0013.]æ\u0018l;Má4&J©Ê~S4'\u008cJ\u0089¥³£\u0086û½N^@Tï¡zòífìÛ$Ö²7ÇÿôfÈ\u001av\u0090H\u008b)gÝÊÏÆÏ\u007fÊS<*NÂ£\u0015c\u0015aý£õ2\u0007Ñ2wÿ|5\u000b¬U|\u0005Ñ\u009f$\u0018þS\u0018]ªF\tr>'ïV\u001aêûÃS±\u000e\u001fsy\u0013¼ð*(\u0010a\u0094 ¶\u0082\u008f\u0086lìY^\u0094úHZò\u0010PþæÒekù(\u0085Bº\u0095ûÿd<(\u008cÍ\u007f5\u0098\u0012fÃB&{\u001a5#\fT\u0097\u0007|{^y¡u\tã\u008cm`!2\u0007ä\u0006\u0001V£¼\u009eo".length();
      char var10 = '(';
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
                     h = var14;
                     i = new String[11];
                     Cipher var0;
                     Cipher var20 = var0 = Cipher.getInstance("DES/CBC/NoPadding");
                     SecretKeyFactory var28 = SecretKeyFactory.getInstance("DES");
                     var10003 = new byte[]{(byte)((int)(var5 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

                     for(int var1 = 1; var1 < 8; ++var1) {
                        var10003[var1] = (byte)((int)(var5 << var1 * 8 >>> 56));
                     }

                     var20.init(2, var28.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
                     long var2 = 864159085711476916L;
                     byte[] var4 = var0.doFinal(new byte[]{(byte)((int)(var2 >>> 56)), (byte)((int)(var2 >>> 48)), (byte)((int)(var2 >>> 40)), (byte)((int)(var2 >>> 32)), (byte)((int)(var2 >>> 24)), (byte)((int)(var2 >>> 16)), (byte)((int)(var2 >>> 8)), (byte)((int)var2)});
                     long var29 = ((long)var4[0] & 255L) << 56 | ((long)var4[1] & 255L) << 48 | ((long)var4[2] & 255L) << 40 | ((long)var4[3] & 255L) << 32 | ((long)var4[4] & 255L) << 24 | ((long)var4[5] & 255L) << 16 | ((long)var4[6] & 255L) << 8 | (long)var4[7] & 255L;
                     var10001 = -1;
                     k = var29;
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

                  var11 = "ìm\u001a7?vyníX\u007f\u008c\u008aë\u001aLk\u0083\u00ad.*\u0015\u0019ª?Ýj\u0080Ém`£ñ+gt$IåA\u00106k)GÙ\u0005±}\"r\u008cÅ4¢\u008aß";
                  var13 = "ìm\u001a7?vyníX\u007f\u008c\u008aë\u001aLk\u0083\u00ad.*\u0015\u0019ª?Ýj\u0080Ém`£ñ+gt$IåA\u00106k)GÙ\u0005±}\"r\u008cÅ4¢\u008aß".length();
                  var10 = '(';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 23870;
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
            throw new RuntimeException("G", var10);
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
         i[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return i[var5];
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
         throw new RuntimeException("G" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "Are you trying to steal this crack or smth W S";
   }
}
