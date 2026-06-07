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

public final class cp extends bW {
   private final bM e;
   private final bP a;
   private final bP b;
   private static final long g = d2.a(1687354269971911475L, -689436282747550889L, MethodHandles.lookup().lookupClass()).a(117527194324530L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static String TrilliumINC;

   public cp(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 63552911824751L;
      long var10001 = var1 ^ 10120460755247L;
      int var5 = (int)((var1 ^ 10120460755247L) >>> 48);
      int var6 = (int)(var10001 << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      long var8 = var1 ^ 41991848055613L;
      super(true.b<invokedynamic>(13027, 8227693436360352313L ^ var1), 5421492185152360317L.I<invokedynamic>(5421492185152360317L, var1), var8, true.b<invokedynamic>(4673, 5165396768309428895L ^ var1));
      this.e = this.a(true.b<invokedynamic>(22488, 5275768003074787075L ^ var1), false, var3);
      this.a = this.a((char)var5, true.b<invokedynamic>(26785, 4662746464678688889L ^ var1), 0, (char)var6, 0, 4, var7);
      this.b = this.a((char)var5, true.b<invokedynamic>(9329, 5423059505586664622L ^ var1), 1, (char)var6, 0, 4, var7);
   }

   @aW
   public final void a(@NotNull aQ param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = g ^ 54266417579699L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[6];
      int var7 = 0;
      String var6 = ".µÓ®)Ó\r«Í¹n\u001fÙÌúçäÓal\u000e·c\td\u0012òkû_\u0099O Â{ùÖN^:å\u0010\u0088Ã\u0015.\u009fò\u001bªÉ\u0086\u001b\u0096ò!\u0002£lÒÞ\u0018hOú\u0018\u001bD©¿qháüàU8#óÏq,ý!ú\u0019\u008a\u000f\u000bp\u0010³\u0086ª?\u009a<¥\u0081Ú³ÇX{ì\u008dP";
      int var8 = ".µÓ®)Ó\r«Í¹n\u001fÙÌúçäÓal\u000e·c\td\u0012òkû_\u0099O Â{ùÖN^:å\u0010\u0088Ã\u0015.\u009fò\u001bªÉ\u0086\u001b\u0096ò!\u0002£lÒÞ\u0018hOú\u0018\u001bD©¿qháüàU8#óÏq,ý!ú\u0019\u008a\u000f\u000bp\u0010³\u0086ª?\u009a<¥\u0081Ú³ÇX{ì\u008dP".length();
      char var5 = ' ';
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
                     i = new String[6];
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

                  var6 = "ÇÄóû?ÿz»\u0095H°\u009dBÿìÒ2\u0017\u000ecÉfée?\u008b\u0013C\u008b¹ò%^¾Î\u009fðù¾M÷ýÿïòK-qrû\u000f`¢ð*½ \u008e¯E{!Ò>ÿ\u000eÏ\frà\u0011ïº\u0080\u00997®¼*¸þ\u0000ó\u0019Zö\u0097U\u001a";
                  var8 = "ÇÄóû?ÿz»\u0095H°\u009dBÿìÒ2\u0017\u000ecÉfée?\u008b\u0013C\u008b¹ò%^¾Î\u009fðù¾M÷ýÿïòK-qrû\u000f`¢ð*½ \u008e¯E{!Ò>ÿ\u000eÏ\frà\u0011ïº\u0080\u00997®¼*¸þ\u0000ó\u0019Zö\u0097U\u001a".length();
                  var5 = '8';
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 6971;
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
            throw new RuntimeException("cp", var10);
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
         throw new RuntimeException("cp" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "This crack does not belong to you pal Move along T HQ";
   }
}
