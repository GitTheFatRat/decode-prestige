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

public final class ci extends bW {
   private static final long g = d2.a(2069285908780732067L, -2868943193548570728L, MethodHandles.lookup().lookupClass()).a(111402783264993L);
   private static final String[] h;
   private static final String[] i;
   private static final Map j = new HashMap(13);
   private static String TrilliumINC;

   public ci(long var1) {
      var1 = g ^ var1;
      long var3 = var1 ^ 24859779286238L;
      super(true.p<invokedynamic>(7496, 6906192623789935341L ^ var1), -2531530106297411426L.I<invokedynamic>(-2531530106297411426L, var1), var3, true.p<invokedynamic>(9422, 8424335360235615081L ^ var1));
   }

   @aW
   public final void a(@NotNull aB param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = g ^ 79929266099702L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[3];
      int var7 = 0;
      String var6 = "\u000e\u0001Ò»\u0014«à\u0003×ÿ\u001a;\u001d@\u0081;=\u0095üÌÅµ\u0099ªÈ\u0083¦\u0083\t³½\u0007Â\u0080\u009dÏ¼Ðß5.ë;ì\u0094\u00adkÂ:Îõ:p;o\\Ì³þ\u0095úex·Z¶\u007f\u0091Ý$\u00ad3\u001byÖ\u0095\u0083þ1\u0007u\u00adÄ±TÒ\u00822E\u0002iÒcÞÛ6±E¿\u007f·¶Í,\u0010þ«\u0092Uù\u0010\u0094\u001b\u0086´\u0089e\u0091¿ÁX(®Á2½Qâ¼\u0099¨\u009dß\u0016[IìÓ¬sÚ#¦\u008a2}0^\u0002£\u001f.T\u0080\b¸øâD\u008d«g";
      int var8 = "\u000e\u0001Ò»\u0014«à\u0003×ÿ\u001a;\u001d@\u0081;=\u0095üÌÅµ\u0099ªÈ\u0083¦\u0083\t³½\u0007Â\u0080\u009dÏ¼Ðß5.ë;ì\u0094\u00adkÂ:Îõ:p;o\\Ì³þ\u0095úex·Z¶\u007f\u0091Ý$\u00ad3\u001byÖ\u0095\u0083þ1\u0007u\u00adÄ±TÒ\u00822E\u0002iÒcÞÛ6±E¿\u007f·¶Í,\u0010þ«\u0092Uù\u0010\u0094\u001b\u0086´\u0089e\u0091¿ÁX(®Á2½Qâ¼\u0099¨\u009dß\u0016[IìÓ¬sÚ#¦\u008a2}0^\u0002£\u001f.T\u0080\b¸øâD\u008d«g".length();
      char var5 = 'h';
      int var4 = -1;

      while(true) {
         ++var4;
         byte[] var10 = var2.doFinal(var6.substring(var4, var4 + var5).getBytes("ISO-8859-1"));
         String var13 = c(var10).intern();
         boolean var10001 = true;
         var9[var7++] = var13;
         if ((var4 += var5) >= var8) {
            h = var9;
            i = new String[3];
            return;
         }

         var5 = var6.charAt(var4);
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 19365;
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
            throw new RuntimeException("ci", var10);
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
         throw new RuntimeException("ci" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Well well well Look who is here";
   }
}
