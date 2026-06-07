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

public final class bF {
   private final ArrayList a;
   private bE b;
   private static final long c = d2.a(3590045605950030152L, 5823041239138657938L, MethodHandles.lookup().lookupClass()).a(57073138593356L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static String WalmartSolutions;

   public bF(long var1) {
      var1 = c ^ var1;
      long var10001 = var1 ^ 47265926446771L;
      int var3 = (int)((var1 ^ 47265926446771L) >>> 32);
      int var4 = (int)(var10001 << 32 >>> 48);
      int var5 = (int)(var10001 << 48 >>> 48);
      long var6 = var1 ^ 77693701143005L;
      super();
      this.a = new ArrayList();
      -8118506709851272526L.I<invokedynamic>(-8118506709851272526L, var1).a(new Object[]{var6}).a(var3, (char)var4, this, var5);
   }

   public final void a(@NotNull bG var1, long var2) {
      var2 = c ^ var2;
      Intrinsics.checkNotNullParameter(var1, true.i<invokedynamic>(12267, 2315964952697245392L ^ var2));
      this.Ä<invokedynamic>(this, 5361827068298129871L, var2).add(var1);
   }

   public final void b(long var1, @NotNull bG var3) {
      var1 = c ^ var1;
      Intrinsics.checkNotNullParameter(var3, true.i<invokedynamic>(16198, 4602801063017425433L ^ var1));
      this.Ä<invokedynamic>(this, -140050852157831768L, var1).remove(var3);
   }

   @aW
   public final void a(@NotNull aQ var1) {
      long var2 = c ^ 115951708295118L;
      long var4 = var2 ^ 87580893566002L;
      Intrinsics.checkNotNullParameter(var1, true.i<invokedynamic>(23752, 8384729424962999378L ^ var2));
      String[] var10000 = 7195200535844221290L.ã<invokedynamic>(7195200535844221290L, var2);
      this.ä<invokedynamic>(this, (bE)null, 7196782593405456200L, var2);
      String[] var6 = var10000;

      for(bG var8 : this.Ä<invokedynamic>(this, 7190394783175268463L, var2)) {
         bE var9 = var8.a(new Object[]{var4});

         label25: {
            try {
               if (var6 != null) {
                  break label25;
               }

               if (var9 == null) {
                  continue;
               }
            } catch (RuntimeException var10) {
               throw var10.ã<invokedynamic>(var10, 7175260748379214975L, var2);
            }

            this.ä<invokedynamic>(this, var9, 7196782593405456200L, var2);
         }

         if (var6 != null) {
            break;
         }
      }

   }

   @aW
   public final void a(@NotNull ay param1) {
      // $FF: Couldn't be decompiled
   }

   @aW
   public final void a(@NotNull az param1) {
      // $FF: Couldn't be decompiled
   }

   static {
      long var0 = c ^ 75909137385876L;
      Cipher var2;
      Cipher var10000 = var2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var0 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var3 = 1; var3 < 8; ++var3) {
         var10003[var3] = (byte)((int)(var0 << var3 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var9 = new String[4];
      int var7 = 0;
      String var6 = "\u008e\u0003a\f,ìÅ\u0001q \u0007\u0003_¼\u000f×G«*ª-\býøZ;>Çô®7¦\u0010\u00adìè\u0080\u001a\u001d\u00ad&í7â\u000b§\u0003Y¤";
      int var8 = "\u008e\u0003a\f,ìÅ\u0001q \u0007\u0003_¼\u000f×G«*ª-\býøZ;>Çô®7¦\u0010\u00adìè\u0080\u001a\u001d\u00ad&í7â\u000b§\u0003Y¤".length();
      char var5 = ' ';
      int var12 = -1;

      label27:
      while(true) {
         ++var12;
         String var13 = var6.substring(var12, var12 + var5);
         byte var10001 = -1;

         while(true) {
            byte[] var10 = var2.doFinal(var13.getBytes("ISO-8859-1"));
            String var19 = a(var10).intern();
            switch (var10001) {
               case 0:
                  var9[var7++] = var19;
                  if ((var12 += var5) >= var8) {
                     d = var9;
                     e = new String[4];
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

                  var6 = "BIÑfòT\u0019ÚUÔêÜb\u0000\\¹ \u0006?\u0007ócb/\u0085X}\u0004¡-\f=FN\u0081£\u0095ýé¤s¸y\u0015O4»pl";
                  var8 = "BIÑfòT\u0019ÚUÔêÜb\u0000\\¹ \u0006?\u0007ócb/\u0085X}\u0004¡-\f=FN\u0081£\u0095ýé¤s¸y\u0015O4»pl".length();
                  var5 = 16;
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
      int var5 = var0 ^ (int)(var1 & 32767L) ^ 27255;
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
            throw new RuntimeException("bF", var10);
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
         throw new RuntimeException("bF" + " : " + var1 + " : " + var2.toString(), var5);
      }
   }

   private static String WalmartSolutions() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
