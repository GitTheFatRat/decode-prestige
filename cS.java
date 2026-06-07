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
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

public final class cs extends bW {
   private final bM e;
   private final bM a;
   private static final long g = d2.a(-6636480898876168478L, 6349830719669176426L, MethodHandles.lookup().lookupClass()).a(31666685290226L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static String TrilliumINC;

   public cs(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 131459159302043L;
      long var5 = var1 ^ 114840276966345L;
      long var10001 = var1 ^ 45206219906227L;
      int var7 = (int)((var1 ^ 45206219906227L) >>> 48);
      int var8 = (int)(var10001 << 16 >>> 32);
      int var9 = (int)(var10001 << 48 >>> 48);
      super(true.x<invokedynamic>(10312, 5231835027795201158L ^ var1), -8950539042754803831L.I<invokedynamic>(-8950539042754803831L, var1), var5, true.x<invokedynamic>(11036, 2948399632994160599L ^ var1));
      this.e = this.a(true.x<invokedynamic>(11287, 6322622000661842131L ^ var1), false, var3).a(true.x<invokedynamic>(4827, 6850680828181509654L ^ var1), (short)var7, var8, (short)var9);
      this.a = this.a(true.x<invokedynamic>(21250, 5975343837927880650L ^ var1), false, var3).a(true.x<invokedynamic>(23941, 4152294937142049098L ^ var1), (short)var7, var8, (short)var9);
   }

   @aW
   public final void a(@NotNull ax var1) {
      long var2 = g ^ 35927535992289L;
      long var4 = var2 ^ 56381695012902L;
      long var6 = var2 ^ 85797874027761L;
      long var8 = var2 ^ 67759905178230L;
      long var10 = var2 ^ 76742974447839L;
      long var12 = var2 ^ 43491270538769L;
      long var14 = var2 ^ 14574864553182L;
      long var16 = var2 ^ 42353905641795L;
      String[] var10000 = 4344686452964437755L.ã<invokedynamic>(4344686452964437755L, var2);
      Intrinsics.checkNotNullParameter(var1, true.x<invokedynamic>(22617, 1783505812462371576L ^ var2));
      String[] var18 = var10000;

      try {
         if (!(Boolean)this.Ä<invokedynamic>(this, 4453970752531147461L, var2).a(new Object[]{var10})) {
            return;
         }
      } catch (RuntimeException var22) {
         throw var22.ã<invokedynamic>(var22, 4339124656352822751L, var2);
      }

      for(String var20 : 4350585076230338951L.I<invokedynamic>(4350585076230338951L, var2).a(new Object[]{var4}).a(new Object[]{var6})) {
         label30: {
            try {
               var23 = var1;
               if (var18 != null) {
                  break label30;
               }

               CharSequence var24 = (CharSequence)var1.b(new Object[]{var14});
               Intrinsics.checkNotNullExpressionValue(var20, true.x<invokedynamic>(6806, 8336686210747678772L ^ var2));
               if (!StringsKt.contains$default(var24, (CharSequence)var20, false, 2, (Object)null)) {
                  continue;
               }
            } catch (RuntimeException var21) {
               throw var21.ã<invokedynamic>(var21, 4339124656352822751L, var2);
            }

            var1.a(var16, var20);
            var1.b(var12, 4328127000445146902L.I<invokedynamic>(4328127000445146902L, var2).toString() + var20 + 4397757443202534976L.I<invokedynamic>(4397757443202534976L, var2));
            var23 = var1;
         }

         var23.a(new Object[]{var8});
         if (var18 != null) {
            break;
         }
      }

   }

   @aW
   public final void a(@NotNull aB param1) {
      // $FF: Couldn't be decompiled
   }

   @aW
   public final void a(@NotNull aK param1) {
      // $FF: Couldn't be decompiled
   }

   @aW
   public final void a(@NotNull aO param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = g ^ 4944420338124L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[9];
      int var7 = 0;
      String var6 = "\u001dø5\u0099\u009cdñ\u0095Ãõ¹nï+iô@Ý¡hkxvÙ\u0011ùÃR%,w\u00ad ~\u00adÄæîÔ\u0019ó\rgj\u009d\u0002\u0089Ñ\u0096ûÚ\u0083Û\u0015\u0099\u001dÁèHÃ¸çôÆÙº³r\u009cE\u009a\u001bø±@«ÿ\"Ê,\u009e\u0010Wp\u0005|%ôqºùQJNý#në8\u008aGR¼\u000br\u0017\u0081KÃM7ìè\u0013Î¤S9\u008b§\u0098PÈ\u000b\u007f?2äI-Ç\u008a\u009ak+Ù[\u0010oý\u009fc¢%Ëç¶¬L´\t\u0007\u0017oq \u008cá\u0015;]ÝC¿É\u0003ÇV\r\u0097©<\u0018\u009cÐvÍ¡ÕÝ\u0006&\u0091,`\u0012k-\u0010íT%B³@\u009b\u0015«Ý:l\u009e+Äf\u0010oÓhê*Z®ãh[åÎð¡Ò\u008e";
      int var8 = "\u001dø5\u0099\u009cdñ\u0095Ãõ¹nï+iô@Ý¡hkxvÙ\u0011ùÃR%,w\u00ad ~\u00adÄæîÔ\u0019ó\rgj\u009d\u0002\u0089Ñ\u0096ûÚ\u0083Û\u0015\u0099\u001dÁèHÃ¸çôÆÙº³r\u009cE\u009a\u001bø±@«ÿ\"Ê,\u009e\u0010Wp\u0005|%ôqºùQJNý#në8\u008aGR¼\u000br\u0017\u0081KÃM7ìè\u0013Î¤S9\u008b§\u0098PÈ\u000b\u007f?2äI-Ç\u008a\u009ak+Ù[\u0010oý\u009fc¢%Ëç¶¬L´\t\u0007\u0017oq \u008cá\u0015;]ÝC¿É\u0003ÇV\r\u0097©<\u0018\u009cÐvÍ¡ÕÝ\u0006&\u0091,`\u0012k-\u0010íT%B³@\u009b\u0015«Ý:l\u009e+Äf\u0010oÓhê*Z®ãh[åÎð¡Ò\u008e".length();
      char var5 = 16;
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
                     i = new String[9];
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

                  var6 = "\u008e\u009eX#&\u0014ÑÃ\n£ù\u0080\u001es¿®'nÉÜ\u0084¹pJ4¥Ö$Ä>\u000b\f¥¡û{'\u000bë.qm]@\u008cñgï\u0018×Ï/ëKr\u0081KT©µ²!öRuü|ÌÑ\u009b¹f\u00ad";
                  var8 = "\u008e\u009eX#&\u0014ÑÃ\n£ù\u0080\u001es¿®'nÉÜ\u0084¹pJ4¥Ö$Ä>\u000b\f¥¡û{'\u000bë.qm]@\u008cñgï\u0018×Ï/ëKr\u0081KT©µ²!öRuü|ÌÑ\u009b¹f\u00ad".length();
                  var5 = '0';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 26585;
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
            throw new RuntimeException("cs", var10);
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
         throw new RuntimeException("cs" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "Are you trying to steal this crack or smth W S";
   }
}
