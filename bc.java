import java.awt.Color;
import java.lang.invoke.MethodHandles;
import java.util.ArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.class_1297;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;

public final class bC implements bm {
   public static final bD a;
   private static final class_310 b;
   private static final class_289 c;
   private static final class_287 d;
   private static class_332 e;
   private static class_4587 f;
   private static Matrix4f g;
   private static Matrix4f h;
   private static Matrix4f i;
   private static final long j = d2.a(8036804273078741L, -8854624982135848599L, MethodHandles.lookup().lookupClass()).a(49024004623793L);
   private static String WalmartSolutions;

   public class_310 a(Object[] var1) {
      long var2 = (Long)var1[0];
      long var4 = var2 ^ 132448722233841L;
      return bn.a(this, var4);
   }

   public static final class_332 a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      long var3 = var1 ^ 111341268882295L;
      return 1131143357740083053L.I<invokedynamic>(1131143357740083053L, var1).a(new Object[]{var3});
   }

   public static final void a(@Nullable class_332 var0, long var1) {
      var1 = j ^ var1;
      long var10001 = var1 ^ 18281224174800L;
      int var3 = (int)((var1 ^ 18281224174800L) >>> 48);
      int var4 = (int)(var10001 << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      3046684514524250776L.I<invokedynamic>(3046684514524250776L, var1).a((short)var3, (short)var4, var0, var5);
   }

   public static final class_4587 a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      long var3 = var1 ^ 25101085004465L;
      return 8630533226343341850L.I<invokedynamic>(8630533226343341850L, var1).a(new Object[]{var3});
   }

   public static final void a(long var0, @Nullable class_4587 var2) {
      var0 = j ^ var0;
      long var3 = var0 ^ 4135216631260L;
      -811802026726187932L.I<invokedynamic>(-811802026726187932L, var0).a(var2, var3);
   }

   public static final Matrix4f a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      long var3 = var1 ^ 34072348896877L;
      return -7731879489839924115L.I<invokedynamic>(-7731879489839924115L, var1).a(new Object[]{var3});
   }

   public static final void a(long var0, @NotNull Matrix4f var2) {
      var0 = j ^ var0;
      long var3 = var0 ^ 133879959000633L;
      -3670797299598154287L.I<invokedynamic>(-3670797299598154287L, var0).a(var3, var2);
   }

   public static final Matrix4f b(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      long var3 = var1 ^ 69012763540535L;
      return -630623574949290016L.I<invokedynamic>(-630623574949290016L, var1).b(new Object[]{var3});
   }

   public static final void b(@NotNull Matrix4f var0, long var1) {
      var1 = j ^ var1;
      long var3 = var1 ^ 32553434973637L;
      -1004687809589863727L.I<invokedynamic>(-1004687809589863727L, var1).b(var3, var0);
   }

   public static final Matrix4f c(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      long var3 = var1 ^ 140589809417303L;
      return 7034549005403523392L.I<invokedynamic>(7034549005403523392L, var1).c(new Object[]{var3});
   }

   public static final void c(long var0, @NotNull Matrix4f var2) {
      var0 = j ^ var0;
      long var3 = var0 ^ 14649412647526L;
      -5625395064384038607L.I<invokedynamic>(-5625395064384038607L, var0).c(var3, var2);
   }

   @JvmStatic
   public static final class_243 a(@NotNull class_1297 var0, long var1) {
      var1 = j ^ var1;
      long var10001 = var1 ^ 74070488219635L;
      int var3 = (int)((var1 ^ 74070488219635L) >>> 48);
      int var4 = (int)(var10001 << 16 >>> 48);
      int var5 = (int)(var10001 << 32 >>> 32);
      return -9002524884435309617L.I<invokedynamic>(-9002524884435309617L, var1).a((short)var3, (char)var4, var0, var5);
   }

   @JvmStatic
   public static final Color a(@NotNull Color var0, int var1, long var2, int var4) {
      var2 = j ^ var2;
      long var10001 = var2 ^ 121206388733463L;
      int var5 = (int)((var2 ^ 121206388733463L) >>> 32);
      int var6 = (int)(var10001 << 32 >>> 48);
      int var7 = (int)(var10001 << 48 >>> 48);
      return 2433293699835152667L.I<invokedynamic>(2433293699835152667L, var2).a(var5, (short)var6, var0, var1, var4, (char)var7);
   }

   @JvmStatic
   public static final void a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      long var3 = var1 ^ 23719760603531L;
      -7615391785227157873L.I<invokedynamic>(-7615391785227157873L, var1).f(new Object[]{var3});
   }

   @JvmStatic
   public static final void b(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      long var3 = var1 ^ 69807164003942L;
      5499624502885393549L.I<invokedynamic>(5499624502885393549L, var1).g(new Object[]{var3});
   }

   @JvmStatic
   public static final void c(Object[] var0) {
      long var2 = (Long)var0[0];
      float var1 = (Float)var0[1];
      var2 = j ^ var2;
      long var4 = var2 ^ 71404807442138L;
      -4126999405706465690L.I<invokedynamic>(-4126999405706465690L, var2).h(new Object[]{var1, var4});
   }

   @JvmStatic
   public static final void d(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      long var3 = var1 ^ 63121269092626L;
      6002637607605353362L.I<invokedynamic>(6002637607605353362L, var1).i(new Object[]{var3});
   }

   @JvmStatic
   public static final void a(float var0, int var1, float var2, float var3, float var4, long var5, float var7, float var8, @NotNull Color var9) {
      long var10 = ((long)var1 << 32 | var5 << 32 >>> 32) ^ j;
      long var12 = var10 ^ 121943191581248L;
      -3737485567867017986L.I<invokedynamic>(-3737485567867017986L, var10).a(var12, var0, var2, var3, var4, var7, var8, var9);
   }

   @JvmStatic
   public static final void a(short var0, int var1, @NotNull ArrayList var2, @NotNull Color var3, int var4) {
      long var5 = ((long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ j;
      long var7 = var5 ^ 124384515554594L;
      -5977137360502700589L.I<invokedynamic>(-5977137360502700589L, var5).a(var7, var2, var3);
   }

   @JvmStatic
   public static final void a(long var0, @NotNull class_2338 var2, @NotNull Color var3) {
      var0 = j ^ var0;
      long var4 = var0 ^ 110718438372360L;
      -6657486343236859068L.I<invokedynamic>(-6657486343236859068L, var0).a(var2, var3, var4);
   }

   @JvmStatic
   public static final void b(@NotNull class_2338 var0, long var1, @NotNull Color var3) {
      var1 = j ^ var1;
      long var4 = var1 ^ 9279632733814L;
      5239610854356656233L.I<invokedynamic>(5239610854356656233L, var1).b(var0, var4, var3);
   }

   @JvmStatic
   public static final void b(float var0, float var1, float var2, float var3, float var4, float var5, @NotNull Color var6, long var7) {
      var7 = j ^ var7;
      long var9 = var7 ^ 112497513569536L;
      7370689443669905046L.I<invokedynamic>(7370689443669905046L, var7).b(var0, var1, var2, var3, var4, var5, var6, var9);
   }

   @JvmStatic
   public static final void a(float var0, char var1, float var2, float var3, float var4, @NotNull Color var5, short var6, int var7) {
      long var8 = ((long)var1 << 48 | (long)var6 << 48 >>> 16 | (long)var7 << 32 >>> 32) ^ j;
      long var10 = var8 ^ 3225459146900L;
      -8202527849072072971L.I<invokedynamic>(-8202527849072072971L, var8).a(var0, var2, var10, var3, var4, var5);
   }

   @JvmStatic
   public static final void a(long var0, float var2, float var3, float var4, @NotNull Color var5) {
      var0 = j ^ var0;
      long var6 = var0 ^ 39200794164029L;
      -7822508909728466001L.I<invokedynamic>(-7822508909728466001L, var0).a(var2, var6, var3, var4, var5);
   }

   @JvmStatic
   public static final void b(float var0, long var1, float var3, float var4, @NotNull Color var5) {
      var1 = j ^ var1;
      long var6 = var1 ^ 96843831794100L;
      -7070943139830991615L.I<invokedynamic>(-7070943139830991615L, var1).b(var0, var3, var6, var4, var5);
   }

   @JvmStatic
   public static final void e(Object[] var0) {
      long var5 = (Long)var0[0];
      float var7 = (Float)var0[1];
      float var10 = (Float)var0[2];
      float var2 = (Float)var0[3];
      float var8 = (Float)var0[4];
      boolean var3 = (Boolean)var0[5];
      boolean var1 = (Boolean)var0[6];
      boolean var9 = (Boolean)var0[7];
      boolean var4 = (Boolean)var0[8];
      float var11 = (Float)var0[9];
      var5 = j ^ var5;
      long var12 = var5 ^ 25112033756860L;
      -8545104454572154442L.I<invokedynamic>(-8545104454572154442L, var5).j(new Object[]{var7, var10, var2, var12, var8, var3, var1, var9, var4, var11});
   }

   @JvmStatic
   public static final void f(Object[] var0) {
      float var3 = (Float)var0[0];
      float var8 = (Float)var0[1];
      float var9 = (Float)var0[2];
      long var5 = (Long)var0[3];
      float var1 = (Float)var0[4];
      boolean var10 = (Boolean)var0[5];
      boolean var7 = (Boolean)var0[6];
      boolean var2 = (Boolean)var0[7];
      boolean var4 = (Boolean)var0[8];
      var5 = j ^ var5;
      long var11 = var5 ^ 86530322291928L;
      -5979147817495018022L.I<invokedynamic>(-5979147817495018022L, var5).k(new Object[]{var3, var8, var9, var1, var10, var7, var2, var4, var11});
   }

   @JvmStatic
   public static final void a(float var0, float var1, float var2, float var3, long var4, @NotNull Color var6, @NotNull Color var7, @NotNull Color var8, @NotNull Color var9) {
      var4 = j ^ var4;
      long var10 = var4 ^ 125140563133124L;
      8063283791296956217L.I<invokedynamic>(8063283791296956217L, var4).a(var0, var1, var2, var3, var6, var7, var10, var8, var9);
   }

   @JvmStatic
   public static final void a(long var0, float var2, float var3, float var4, float var5, @NotNull Color var6, float var7) {
      var0 = j ^ var0;
      long var8 = var0 ^ 62772005362403L;
      -1910779383935595100L.I<invokedynamic>(-1910779383935595100L, var0).a(var8, var2, var3, var4, var5, var6, var7);
   }

   @JvmStatic
   public static final void b(float var0, long var1, float var3, float var4, float var5, @NotNull Color var6, float var7) {
      var1 = j ^ var1;
      long var8 = var1 ^ 73543344755702L;
      3886823604362075439L.I<invokedynamic>(3886823604362075439L, var1).b(var0, var3, var8, var4, var5, var6, var7);
   }

   @JvmStatic
   public static final void c(float var0, float var1, float var2, long var3, @NotNull Color var5) {
      var3 = j ^ var3;
      long var6 = var3 ^ 22299718306743L;
      8504412134257696474L.I<invokedynamic>(8504412134257696474L, var3).c(var0, var1, var2, var5, var6);
   }

   @JvmStatic
   public static final void g(Object[] var0) {
      float var6 = (Float)var0[0];
      float var1 = (Float)var0[1];
      float var2 = (Float)var0[2];
      long var4 = (Long)var0[3];
      float var3 = (Float)var0[4];
      var4 = j ^ var4;
      long var7 = var4 ^ 54503598894291L;
      -4509828328064144970L.I<invokedynamic>(-4509828328064144970L, var4).l(new Object[]{var6, var7, var1, var2, var3});
   }

   @JvmStatic
   public static final void h(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      long var3 = var1 ^ 55347120415920L;
      1660404404155056085L.I<invokedynamic>(1660404404155056085L, var1).m(new Object[]{var3});
   }

   @JvmStatic
   public static final void c(float var0, float var1, float var2, float var3, long var4, @NotNull Color var6, float var7) {
      var4 = j ^ var4;
      long var8 = var4 ^ 3528226932720L;
      7280525152971427286L.I<invokedynamic>(7280525152971427286L, var4).c(var0, var1, var2, var8, var3, var6, var7);
   }

   @JvmStatic
   public static final void d(float var0, float var1, long var2, float var4, float var5, @NotNull Color var6, float var7) {
      var2 = j ^ var2;
      long var8 = var2 ^ 92202993025035L;
      4825825453954738727L.I<invokedynamic>(4825825453954738727L, var2).d(var0, var8, var1, var4, var5, var6, var7);
   }

   @JvmStatic
   public static final void e(float var0, char var1, float var2, float var3, float var4, @NotNull Color var5, float var6, long var7) {
      long var9 = ((long)var1 << 48 | var7 << 16 >>> 16) ^ j;
      long var11 = var9 ^ 9477755572513L;
      -7533765063964655699L.I<invokedynamic>(-7533765063964655699L, var9).e(var0, var2, var3, var4, var5, var11, var6);
   }

   @JvmStatic
   public static final void f(float var0, long var1, float var3, float var4, float var5, @NotNull Color var6, float var7) {
      var1 = j ^ var1;
      long var8 = var1 ^ 61882690194071L;
      -2786396267971202677L.I<invokedynamic>(-2786396267971202677L, var1).f(var8, var0, var3, var4, var5, var6, var7);
   }

   @JvmStatic
   public static final void g(float var0, float var1, long var2, float var4, float var5, @NotNull Color var6, float var7) {
      var2 = j ^ var2;
      long var8 = var2 ^ 441666781578L;
      -6581568067963564938L.I<invokedynamic>(-6581568067963564938L, var2).g(var8, var0, var1, var4, var5, var6, var7);
   }

   @JvmStatic
   private static final void i(Object[] var0) {
      long var1 = (Long)var0[0];
      float var3 = (Float)var0[1];
      float var6 = (Float)var0[2];
      float var4 = (Float)var0[3];
      float var8 = (Float)var0[4];
      float var9 = (Float)var0[5];
      Color var5 = (Color)var0[6];
      class_293.class_5596 var7 = (class_293.class_5596)var0[7];
      var1 = j ^ var1;
      long var10 = var1 ^ 49728891307516L;
      bD.s(new Object[]{-4387192134625121342L.I<invokedynamic>(-4387192134625121342L, var1), var3, var6, var4, var8, var9, var5, var10, var7});
   }

   @JvmStatic
   public static final void a(long var0, float var2, float var3, float var4, float var5, float var6, @NotNull Color var7, @NotNull Color var8, @NotNull Color var9, @NotNull Color var10) {
      var0 = j ^ var0;
      long var11 = var0 ^ 105821633950380L;
      4289051717368337242L.I<invokedynamic>(4289051717368337242L, var0).a(var2, var3, var4, var11, var5, var6, var7, var8, var9, var10);
   }

   @JvmStatic
   public static final void b(int var0, int var1, float var2, float var3, byte var4, float var5, float var6, @NotNull Color var7) {
      long var8 = ((long)var0 << 32 | (long)var1 << 40 >>> 32 | (long)var4 << 56 >>> 56) ^ j;
      long var10 = var8 ^ 128792684686980L;
      4420832361785316742L.I<invokedynamic>(4420832361785316742L, var8).b(var2, var3, var5, var10, var6, var7);
   }

   @JvmStatic
   public static final void c(float var0, float var1, int var2, float var3, short var4, char var5, float var6, @NotNull Color var7) {
      long var8 = ((long)var2 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ j;
      long var10 = var8 ^ 135161235954139L;
      -4467370917140223265L.I<invokedynamic>(-4467370917140223265L, var8).c(var0, var1, var10, var3, var6, var7);
   }

   @JvmStatic
   public static final void d(float var0, float var1, float var2, @NotNull Color var3, char var4, char var5, int var6) {
      long var7 = ((long)var4 << 48 | (long)var5 << 48 >>> 16 | (long)var6 << 32 >>> 32) ^ j;
      long var9 = var7 ^ 87844067340130L;
      5274705950739243500L.I<invokedynamic>(5274705950739243500L, var7).d(var0, var1, var2, var9, var3);
   }

   @JvmStatic
   public static final void a(float var0, long var1, float var3, @NotNull Color var4) {
      var1 = j ^ var1;
      long var10001 = var1 ^ 136473674735472L;
      int var5 = (int)((var1 ^ 136473674735472L) >>> 56);
      long var6 = var10001 << 8 >>> 8;
      -6865015758757935003L.I<invokedynamic>(-6865015758757935003L, var1).a(var0, var3, (byte)var5, var6, var4);
   }

   @JvmStatic
   public static final void d(float var0, short var1, long var2, float var4, float var5, float var6, @NotNull Color var7) {
      long var8 = ((long)var1 << 48 | var2 << 16 >>> 16) ^ j;
      long var10 = var8 ^ 109159127945224L;
      -3465069885589280970L.I<invokedynamic>(-3465069885589280970L, var8).d(var0, var4, var10, var5, var6, var7);
   }

   @JvmStatic
   public static final void a(float var0, float var1, float var2, float var3, long var4, @NotNull class_2960 var6, @NotNull Color var7) {
      var4 = j ^ var4;
      long var8 = var4 ^ 108138877799531L;
      -6562910926949561292L.I<invokedynamic>(-6562910926949561292L, var4).a(var0, var1, var2, var3, var6, var7, var8);
   }

   @JvmStatic
   private static final void j(Object[] var0) {
      long var3 = (Long)var0[0];
      float var7 = (Float)var0[1];
      float var5 = (Float)var0[2];
      float var2 = (Float)var0[3];
      float var6 = (Float)var0[4];
      class_2960 var1 = (class_2960)var0[5];
      var3 = j ^ var3;
      long var8 = var3 ^ 4138496571642L;
      bD.t(new Object[]{-6282554679331504112L.I<invokedynamic>(-6282554679331504112L, var3), var7, var5, var2, var6, var1, var8});
   }

   @JvmStatic
   public static final void a(@NotNull class_2960 var0, float var1, float var2, float var3, float var4, long var5, float var7, int var8, int var9, int var10, int var11) {
      var5 = j ^ var5;
      long var12 = var5 ^ 22323321458206L;
      1865250411881492797L.I<invokedynamic>(1865250411881492797L, var5).a(var0, var1, var2, var3, var4, var7, var8, var9, var12, var10, var11);
   }

   @JvmStatic
   private static final void k(Object[] var0) {
      int var10 = (Integer)var0[0];
      float var4 = (Float)var0[1];
      float var14 = (Float)var0[2];
      float var3 = (Float)var0[3];
      float var2 = (Float)var0[4];
      float var1 = (Float)var0[5];
      int var13 = (Integer)var0[6];
      int var5 = (Integer)var0[7];
      long var7 = (Long)var0[8];
      float var9 = (Float)var0[9];
      float var6 = (Float)var0[10];
      int var12 = (Integer)var0[11];
      int var11 = (Integer)var0[12];
      long var15 = ((long)var10 << 32 | var7 << 32 >>> 32) ^ j;
      long var17 = var15 ^ 117773329249282L;
      bD.u(new Object[]{3226459629037143065L.I<invokedynamic>(3226459629037143065L, var15), var4, var14, var3, var2, var1, var13, var17, var5, var9, var6, var12, var11});
   }

   @JvmStatic
   private static final void l(Object[] var0) {
      Matrix4f var8 = (Matrix4f)var0[0];
      float var12 = (Float)var0[1];
      float var7 = (Float)var0[2];
      long var10 = (Long)var0[3];
      float var6 = (Float)var0[4];
      float var4 = (Float)var0[5];
      float var1 = (Float)var0[6];
      float var3 = (Float)var0[7];
      float var2 = (Float)var0[8];
      float var9 = (Float)var0[9];
      float var5 = (Float)var0[10];
      var10 = j ^ var10;
      long var13 = var10 ^ 109896705406681L;
      bD.v(new Object[]{7840101105197876242L.I<invokedynamic>(7840101105197876242L, var10), var8, var12, var7, var6, var4, var1, var3, var2, var13, var9, var5});
   }

   @JvmStatic
   private static final class_4588 a(Object[] var0) {
      class_287 var3 = (class_287)var0[0];
      long var4 = (Long)var0[1];
      float var1 = (Float)var0[2];
      float var2 = (Float)var0[3];
      var4 = j ^ var4;
      long var6 = var4 ^ 21784301517049L;
      return bD.d(new Object[]{5320714439517839625L.I<invokedynamic>(5320714439517839625L, var4), var6, var3, var1, var2});
   }

   @JvmStatic
   private static final class_4588 b(Object[] var0) {
      long var3 = (Long)var0[0];
      class_287 var2 = (class_287)var0[1];
      float var5 = (Float)var0[2];
      float var6 = (Float)var0[3];
      float var1 = (Float)var0[4];
      var3 = j ^ var3;
      long var7 = var3 ^ 30243225635332L;
      return bD.e(new Object[]{-6692978341600605246L.I<invokedynamic>(-6692978341600605246L, var3), var2, var7, var5, var6, var1});
   }

   @JvmStatic
   private static final class_4588 c(Object[] var0) {
      class_4588 var4 = (class_4588)var0[0];
      long var2 = (Long)var0[1];
      Color var1 = (Color)var0[2];
      var2 = j ^ var2;
      long var5 = var2 ^ 130043765409162L;
      return bD.f(new Object[]{var5, 4907145109976034502L.I<invokedynamic>(4907145109976034502L, var2), var4, var1});
   }

   @JvmStatic
   private static final void m(Object[] var0) {
      long var1 = (Long)var0[0];
      Color var3 = (Color)var0[1];
      var1 = j ^ var1;
      bD.w(new Object[]{1221464223030507564L.I<invokedynamic>(1221464223030507564L, var1), var3});
   }

   public static final class_332 b(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      return -5613522777682286259L.I<invokedynamic>(-5613522777682286259L, var1);
   }

   public static final void n(Object[] var0) {
      class_332 var3 = (class_332)var0[0];
      long var1 = (Long)var0[1];
      var1 = j ^ var1;
      var3.W<invokedynamic>(var3, 7962233970235290922L, var1);
   }

   public static final class_4587 b(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      return -2271464317719068669L.I<invokedynamic>(-2271464317719068669L, var1);
   }

   public static final void o(Object[] var0) {
      long var1 = (Long)var0[0];
      class_4587 var3 = (class_4587)var0[1];
      var1 = j ^ var1;
      var3.W<invokedynamic>(var3, 4169876845552245159L, var1);
   }

   public static final Matrix4f d(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      return -2218319641581423086L.I<invokedynamic>(-2218319641581423086L, var1);
   }

   public static final void p(Object[] var0) {
      long var2 = (Long)var0[0];
      Matrix4f var1 = (Matrix4f)var0[1];
      var2 = j ^ var2;
      var1.W<invokedynamic>(var1, 5870377236784596563L, var2);
   }

   public static final Matrix4f e(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      return -5384394428741965146L.I<invokedynamic>(-5384394428741965146L, var1);
   }

   public static final void q(Object[] var0) {
      Matrix4f var1 = (Matrix4f)var0[0];
      long var2 = (Long)var0[1];
      var2 = j ^ var2;
      var1.W<invokedynamic>(var1, 7677992328501720429L, var2);
   }

   public static final Matrix4f f(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      return 8472614297461469178L.I<invokedynamic>(8472614297461469178L, var1);
   }

   public static final void r(Object[] var0) {
      long var2 = (Long)var0[0];
      Matrix4f var1 = (Matrix4f)var0[1];
      var2 = j ^ var2;
      var1.W<invokedynamic>(var1, 1988334218203513337L, var2);
   }

   public static final class_310 b(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      return 1736240715880663989L.I<invokedynamic>(1736240715880663989L, var1);
   }

   public static final class_287 a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      return -8003048747019962175L.I<invokedynamic>(-8003048747019962175L, var1);
   }

   public static final class_289 a(Object[] var0) {
      long var1 = (Long)var0[0];
      var1 = j ^ var1;
      return -5763354542153812520L.I<invokedynamic>(-5763354542153812520L, var1);
   }

   static {
      long var9 = j ^ 105742344754971L;
      Cipher var1;
      Cipher var10000 = var1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory var10002 = SecretKeyFactory.getInstance("DES");
      byte[] var10003 = new byte[]{(byte)((int)(var9 >>> 56)), 0, 0, 0, 0, 0, 0, 0};

      for(int var2 = 1; var2 < 8; ++var2) {
         var10003[var2] = (byte)((int)(var9 << var2 * 8 >>> 56));
      }

      var10000.init(2, var10002.generateSecret(new DESKeySpec(var10003)), new IvParameterSpec(new byte[8]));
      String[] var0 = new String[2];
      int var6 = 0;
      String var5 = "1\u0007W\u0088¬#¼V`ð¨Þ\\&î \u0099óP\u008c\u0013Õ\u008c)\u0010Å\u001a½×ËÅÄd\u0007´\u009fYT\u0012\u0084f";
      int var7 = "1\u0007W\u0088¬#¼V`ð¨Þ\\&î \u0099óP\u008c\u0013Õ\u008c)\u0010Å\u001a½×ËÅÄd\u0007´\u009fYT\u0012\u0084f".length();
      char var4 = 24;
      int var3 = -1;

      while(true) {
         ++var3;
         byte[] var8 = var1.doFinal(var5.substring(var3, var3 + var4).getBytes("ISO-8859-1"));
         String var15 = a(var8).intern();
         boolean var10001 = true;
         var0[var6++] = var15;
         if ((var3 += var4) >= var7) {
            a = new bD((DefaultConstructorMarker)null);
            b = class_310.method_1551();
            class_289 var11 = class_289.method_1348();
            Intrinsics.checkNotNullExpressionValue(var11, var0[1]);
            c = var11;
            class_287 var13 = 1689991416663642792L.I<invokedynamic>(1689991416663642792L, var9).method_1349();
            Intrinsics.checkNotNullExpressionValue(var13, var0[0]);
            d = var13;
            (new Matrix4f()).W<invokedynamic>(new Matrix4f(), 1608050851342745972L, var9);
            (new Matrix4f()).W<invokedynamic>(new Matrix4f(), 1714615617226573867L, var9);
            (new Matrix4f()).W<invokedynamic>(new Matrix4f(), 1695193866936274408L, var9);
            return;
         }

         var4 = var5.charAt(var3);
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

   private static String WalmartSolutions() {
      return "Fun Fact This crack was provided by LvStrng and 3000IQPlay";
   }
}
