import java.awt.Color;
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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public class bU {
   private final ArrayList a = new ArrayList();
   private static bK[] b;
   private static final long s = d2.a(7059236683558555489L, -5391834451655680644L, MethodHandles.lookup().lookupClass()).a(152796971723006L);
   private static final String[] u;
   private static final String[] v;
   private static final Map w;
   private static String WalmartSolutions;

   public final ArrayList a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = s ^ var2;
      return this.Ä<invokedynamic>(this, 5918425940994246622L, var2);
   }

   public final bL a(@NotNull String var1, int var2, long var3) {
      var3 = s ^ var3;
      long var5 = var3 ^ 83866453123691L;
      Intrinsics.checkNotNullParameter(var1, true.u<invokedynamic>(23287, 7003502366360697578L ^ var3));
      bL var7 = new bL(var5, var1, var2);
      this.Ä<invokedynamic>(this, 1699942155899568747L, var3).add(var7);
      return var7;
   }

   public final bM a(@NotNull String var1, boolean var2, long var3) {
      var3 = s ^ var3;
      long var10001 = var3 ^ 64494670325728L;
      int var5 = (int)((var3 ^ 64494670325728L) >>> 48);
      int var6 = (int)(var10001 << 16 >>> 48);
      int var7 = (int)(var10001 << 32 >>> 32);
      Intrinsics.checkNotNullParameter(var1, true.u<invokedynamic>(20034, 7568293462134217466L ^ var3));
      bM var8 = new bM((short)var5, var1, (short)var6, var2, var7);
      this.Ä<invokedynamic>(this, 2535618923558876876L, var3).add(var8);
      return var8;
   }

   public final bO a(byte var1, long var2, @NotNull String var4, float var5, float var6, float var7) {
      long var8 = ((long)var1 << 56 | var2 << 8 >>> 8) ^ s;
      long var10 = var8 ^ 61896093194893L;
      Intrinsics.checkNotNullParameter(var4, true.u<invokedynamic>(23287, 7003462505667592447L ^ var8));
      bO var12 = new bO(var4, var5, var6, var10, var7);
      this.Ä<invokedynamic>(this, -1332410032066135938L, var8).add(var12);
      return var12;
   }

   public final bP a(char var1, @NotNull String var2, int var3, char var4, int var5, int var6, int var7) {
      long var8 = ((long)var1 << 48 | (long)var4 << 48 >>> 16 | (long)var7 << 32 >>> 32) ^ s;
      long var10 = var8 ^ 136143722600113L;
      Intrinsics.checkNotNullParameter(var2, true.u<invokedynamic>(23287, 7003514319566698509L ^ var8));
      bP var12 = new bP(var10, var2, var3, var5, var6);
      this.Ä<invokedynamic>(this, 1544843537842962572L, var8).add(var12);
      return var12;
   }

   public final bQ a(@NotNull String var1, float var2, float var3, long var4, float var6, float var7) {
      var4 = s ^ var4;
      long var10001 = var4 ^ 37020806526775L;
      int var8 = (int)((var4 ^ 37020806526775L) >>> 48);
      int var9 = (int)(var10001 << 16 >>> 32);
      int var10 = (int)(var10001 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, true.u<invokedynamic>(23287, 7003497190048857407L ^ var4));
      bQ var11 = new bQ(var1, (char)var8, var9, var2, var3, (char)var10, var6, var7);
      this.Ä<invokedynamic>(this, -8051745919443630658L, var4).add(var11);
      return var11;
   }

   public final bT a(@NotNull String var1, @NotNull String var2, @NotNull String var3, int var4, char var5, short var6) {
      long var7 = ((long)var4 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ s;
      long var10001 = var7 ^ 112320834242131L;
      int var9 = (int)((var7 ^ 112320834242131L) >>> 56);
      long var10 = var10001 << 8 >>> 8;
      Intrinsics.checkNotNullParameter(var1, true.u<invokedynamic>(23287, 7003379920019133355L ^ var7));
      Intrinsics.checkNotNullParameter(var2, true.u<invokedynamic>(8811, 6261188196786760496L ^ var7));
      Intrinsics.checkNotNullParameter(var3, true.u<invokedynamic>(5252, 6231227388356976091L ^ var7));
      bT var12 = new bT((byte)var9, var10, var1, var2, var3);
      this.Ä<invokedynamic>(this, 9139519737180089130L, var7).add(var12);
      return var12;
   }

   public final bR a(@NotNull String var1, long var2, @NotNull String var4, @NotNull String[] var5) {
      var2 = s ^ var2;
      long var6 = var2 ^ 93663258356744L;
      Intrinsics.checkNotNullParameter(var1, true.u<invokedynamic>(23287, 7003439520678649541L ^ var2));
      Intrinsics.checkNotNullParameter(var4, true.u<invokedynamic>(8811, 6261132336913737310L ^ var2));
      Intrinsics.checkNotNullParameter(var5, true.u<invokedynamic>(17657, 5060201445550751949L ^ var2));
      bR var8 = new bR(var1, var6, var4, var5);
      this.Ä<invokedynamic>(this, -884905602547325372L, var2).add(var8);
      return var8;
   }

   public final bN a(@NotNull String var1, @NotNull Color var2, long var3) {
      var3 = s ^ var3;
      long var5 = var3 ^ 37331601082454L;
      Intrinsics.checkNotNullParameter(var1, true.u<invokedynamic>(23287, 7003407098471681787L ^ var3));
      Intrinsics.checkNotNullParameter(var2, true.u<invokedynamic>(31407, 4933699457581854370L ^ var3));
      bN var7 = new bN(var1, var2, var5);
      this.Ä<invokedynamic>(this, -2051950866020632966L, var3).add(var7);
      return var7;
   }

   public final bS a(@NotNull String var1, @NotNull String[] var2, int var3, int var4, @NotNull Boolean[] var5) {
      long var6 = ((long)var3 << 32 | (long)var4 << 32 >>> 32) ^ s;
      long var8 = var6 ^ 7140383573025L;
      Intrinsics.checkNotNullParameter(var1, true.u<invokedynamic>(23287, 7003467712963429301L ^ var6));
      Intrinsics.checkNotNullParameter(var2, true.u<invokedynamic>(13032, 3204899966085311407L ^ var6));
      Intrinsics.checkNotNullParameter(var5, true.u<invokedynamic>(13950, 7405900786826719032L ^ var6));
      bS var10 = new bS(var1, var8, var2, var5);
      this.Ä<invokedynamic>(this, 3371024512228801332L, var6).add(var10);
      return var10;
   }

   public static void b(bK[] var0) {
      b = var0;
   }

   public static bK[] b() {
      return b;
   }

   static {
      long var9 = s ^ 4625826761008L;
      bK[] var10000 = new bK[2];
      w = new HashMap(13);
      var10000.ã<invokedynamic>(var10000, 8590018049908409709L, var9);
      Cipher var0;
      Cipher var13 = var0 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var1 = 1; var1 < 8; ++var1) {
         var10003[var1] = (byte)((int)(var9 << var1 * 8 >>> 56));
      }

      var13.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var7 = new String[8];
      int var5 = 0;
      String var4 = "\u0095ZÆ\u0013ÍE\u001bÖµ\u009eóä<\räQÛÀ:+æ\u0004yö\u001f´ÆäX\u0000pÐ\u0010<xÚ\u0002_çt¬Hlî\u0019\u001a\u0019Fñ\u0010\u008a\u00019\u0003Có\u0011\u0013½Â=*?:u`\u0010¶\n£ýî\u0094Ï°>÷¶=?\u007f>Á\u0010èk+ÿwIß\u009eYdôIv\r\u0017q\u0010§\u0083õthUüp\u0089uË\u001aÅ(Ü0";
      int var6 = "\u0095ZÆ\u0013ÍE\u001bÖµ\u009eóä<\räQÛÀ:+æ\u0004yö\u001f´ÆäX\u0000pÐ\u0010<xÚ\u0002_çt¬Hlî\u0019\u001a\u0019Fñ\u0010\u008a\u00019\u0003Có\u0011\u0013½Â=*?:u`\u0010¶\n£ýî\u0094Ï°>÷¶=?\u007f>Á\u0010èk+ÿwIß\u009eYdôIv\r\u0017q\u0010§\u0083õthUüp\u0089uË\u001aÅ(Ü0".length();
      char var3 = ' ';
      int var12 = -1;

      label27:
      while(true) {
         ++var12;
         String var14 = var4.substring(var12, var12 + var3);
         byte var10001 = -1;

         while(true) {
            byte[] var8 = var0.doFinal(var14.getBytes("ISO-8859-1"));
            String var20 = a(var8).intern();
            switch (var10001) {
               case 0:
                  var7[var5++] = var20;
                  if ((var12 += var3) >= var6) {
                     u = var7;
                     v = new String[8];
                     return;
                  }

                  var3 = var4.charAt(var12);
                  break;
               default:
                  var7[var5++] = var20;
                  if ((var12 += var3) < var6) {
                     var3 = var4.charAt(var12);
                     continue label27;
                  }

                  var4 = "CEéF\u0087/æüUJì\u0016{(Qp ä\r\"\u0099\"ÇA\u001c\u001bE\u008d\u0080½õ\u0010#ZîøßõÌ\u0080î«BLû8\u00ad\u0092\u0013";
                  var6 = "CEéF\u0087/æüUJì\u0016{(Qp ä\r\"\u0099\"ÇA\u001c\u001bE\u008d\u0080½õ\u0010#ZîøßõÌ\u0080î«BLû8\u00ad\u0092\u0013".length();
                  var3 = 16;
                  var12 = -1;
            }

            ++var12;
            var14 = var4.substring(var12, var12 + var3);
            var10001 = 0;
         }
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 14061;
      if (v[var5] == null) {
         Object[] var4;
         try {
            Long var3 = Thread.currentThread().getId();
            var4 = w.get(var3);
            if (var4 == null) {
               var4 = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               w.put(var3, var4);
            }
         } catch (Exception var10) {
            throw new RuntimeException("bU", var10);
         }

         byte[] var6 = new byte[8];
         var6[0] = (byte)((int)(var1 >>> 56));

         for(int var7 = 1; var7 < 8; ++var7) {
            var6[var7] = (byte)((int)(var1 << var7 * 8 >>> 56));
         }

         DESKeySpec var11 = new DESKeySpec(var6);
         SecretKey var8 = ((SecretKeyFactory)var4[1]).generateSecret(var11);
         ((Cipher)var4[0]).init(2, var8, (IvParameterSpec)var4[2]);
         byte[] var9 = u[var5].getBytes("ISO-8859-1");
         v[var5] = a(((Cipher)var4[0]).doFinal(var9));
      }

      return v[var5];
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
         throw new RuntimeException("bU" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String TrilliumINC() {
      return "Are you trying to steal this crack or smth W S";
   }
}
