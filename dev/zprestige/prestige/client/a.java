package dev.zprestige.prestige.client;

import java.lang.invoke.MethodHandles;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(
   mv = {1, 6, 0},
   k = 1,
   xi = 48,
   d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010%\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010*\u001a\u00020)8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010/\u001a\u00020.8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u00104\u001a\u0002038\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0017\u00109\u001a\u0002088\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010>\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010C\u001a\u00020B8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0017\u0010H\u001a\u00020G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0017\u0010M\u001a\u00020L8\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR$\u0010Y\u001a\u0004\u0018\u00010X8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\u0017\u0010`\u001a\u00020_8\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\bb\u0010cR\u0017\u0010e\u001a\u00020d8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010h¨\u0006i"},
   d2 = {"Ldev/zprestige/prestige/client/a;", "", "a", "()V", "Ldev/zprestige/prestige/client/management/AntiBotManager;", "antiBotManager", "Ldev/zprestige/prestige/client/management/AntiBotManager;", "a", "()Ldev/zprestige/prestige/client/management/AntiBotManager;", "Ldev/zprestige/prestige/client/ui/ClickGUI;", "clickGUI", "Ldev/zprestige/prestige/client/ui/ClickGUI;", "a", "()Ldev/zprestige/prestige/client/ui/ClickGUI;", "Ldev/zprestige/prestige/client/management/ClickManager;", "clickManager", "Ldev/zprestige/prestige/client/management/ClickManager;", "a", "()Ldev/zprestige/prestige/client/management/ClickManager;", "Ldev/zprestige/prestige/client/management/ConfigManager;", "configManager", "Ldev/zprestige/prestige/client/management/ConfigManager;", "a", "()Ldev/zprestige/prestige/client/management/ConfigManager;", "Ldev/zprestige/prestige/client/ui/config/ConfigScreen;", "configScreen", "Ldev/zprestige/prestige/client/ui/config/ConfigScreen;", "a", "()Ldev/zprestige/prestige/client/ui/config/ConfigScreen;", "a", "(Ldev/zprestige/prestige/client/ui/config/ConfigScreen;)V", "Ldev/zprestige/prestige/client/management/DamageManager;", "damageManager", "Ldev/zprestige/prestige/client/management/DamageManager;", "a", "()Ldev/zprestige/prestige/client/management/DamageManager;", "Ldev/zprestige/prestige/api/eventbus/EventBus;", "eventBus", "Ldev/zprestige/prestige/api/eventbus/EventBus;", "a", "()Ldev/zprestige/prestige/api/eventbus/EventBus;", "Ldev/zprestige/prestige/client/management/FontManager;", "fontManager", "Ldev/zprestige/prestige/client/management/FontManager;", "a", "()Ldev/zprestige/prestige/client/management/FontManager;", "Ldev/zprestige/prestige/client/ui/hud/HudEditorGUI;", "hudEditor", "Ldev/zprestige/prestige/client/ui/hud/HudEditorGUI;", "a", "()Ldev/zprestige/prestige/client/ui/hud/HudEditorGUI;", "Ldev/zprestige/prestige/client/management/HudManager;", "hudManager", "Ldev/zprestige/prestige/client/management/HudManager;", "a", "()Ldev/zprestige/prestige/client/management/HudManager;", "Ldev/zprestige/prestige/client/management/ModuleManager;", "moduleManager", "Ldev/zprestige/prestige/client/management/ModuleManager;", "a", "()Ldev/zprestige/prestige/client/management/ModuleManager;", "Ldev/zprestige/prestige/auth/protection/ProtectionManager;", "protectionManager", "Ldev/zprestige/prestige/auth/protection/ProtectionManager;", "a", "()Ldev/zprestige/prestige/auth/protection/ProtectionManager;", "Ldev/zprestige/prestige/client/management/RenderManager;", "renderManager", "Ldev/zprestige/prestige/client/management/RenderManager;", "a", "()Ldev/zprestige/prestige/client/management/RenderManager;", "Ldev/zprestige/prestige/client/management/RotationManager;", "rotationManager", "Ldev/zprestige/prestige/client/management/RotationManager;", "a", "()Ldev/zprestige/prestige/client/management/RotationManager;", "Ldev/zprestige/prestige/screenshare/ScreenshareBypass;", "screenshareBypass", "Ldev/zprestige/prestige/screenshare/ScreenshareBypass;", "a", "()Ldev/zprestige/prestige/screenshare/ScreenshareBypass;", "", "selfDestructed", "Z", "a", "()Z", "a", "(Z)V", "Ldev/zprestige/prestige/auth/protection/session/Session;", "session", "Ldev/zprestige/prestige/auth/protection/session/Session;", "a", "()Ldev/zprestige/prestige/auth/protection/session/Session;", "a", "(Ldev/zprestige/prestige/auth/protection/session/Session;)V", "Ldev/zprestige/prestige/client/management/SocialsManager;", "socialsManager", "Ldev/zprestige/prestige/client/management/SocialsManager;", "a", "()Ldev/zprestige/prestige/client/management/SocialsManager;", "Ldev/zprestige/prestige/client/management/TargetManager;", "targetManager", "Ldev/zprestige/prestige/client/management/TargetManager;", "a", "()Ldev/zprestige/prestige/client/management/TargetManager;", "Prestige"}
)
public final class a {
   private static int b;
   private static final long a = .d2.a(1467956113375395697L, 6111471948864911712L, MethodHandles.lookup().lookupClass()).a(111073284021089L);

   private a() {
   }

   @NotNull
   public final .aV a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 25550017837827L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, 4060365262332803794L, var2);
   }

   @NotNull
   public final .aX a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 52135418581117L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, -2911025419901437874L, var2);
   }

   @NotNull
   public final .bo a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 5935036360185L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, -5721065822240619431L, var2);
   }

   @NotNull
   public final .x a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 102297689339940L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, -3560602331922949898L, var2);
   }

   @NotNull
   public final .z a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 45153043152271L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, -4186427117745940450L, var2);
   }

   @NotNull
   public final .cS a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 78880613445898L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, -9033991106234191344L, var2);
   }

   @NotNull
   public final .bB a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 67927624675839L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, 88413300595329546L, var2);
   }

   @NotNull
   public final .j a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var10001 = var2 ^ 110706382964159L;
      int var4 = (int)((var2 ^ 110706382964159L) >>> 32);
      int var5 = (int)(var10001 << 32 >>> 48);
      int var6 = (int)(var10001 << 48 >>> 48);
      Object[] var10004 = new Object[]{var4, (char)var5, (char)var6};
      return var10004.ã<invokedynamic>(var10004, 2415236514310644382L, var2);
   }

   @NotNull
   public final .bz a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 94258668115575L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, -818700601455859657L, var2);
   }

   @NotNull
   public final .v a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 133950594279577L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, 3177921153857094756L, var2);
   }

   @NotNull
   public final .bI a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 22243503722034L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, -4309622078629183247L, var2);
   }

   @NotNull
   public final .dC a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 80573542562041L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, -2879032409822070235L, var2);
   }

   @NotNull
   public final .dE a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 16560040230818L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, -8257652744800280039L, var2);
   }

   @NotNull
   public final .bc a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 44142193614720L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, -1258996235543549382L, var2);
   }

   @NotNull
   public final .cT a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 103349384612829L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, -2025641348525037231L, var2);
   }

   @NotNull
   public final .bF a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 35854759083805L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, -5925901845910516261L, var2);
   }

   @Nullable
   public final .dD a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 6694479990100L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, 1937802483612586748L, var2);
   }

   public final void a(@Nullable .dD var1, long var2) {
      var2 = a ^ var2;
      long var4 = var2 ^ 44840663673417L;
      (new Object[]{var4, var1}).ã<invokedynamic>(new Object[]{var4, var1}, -5860852705071332395L, var2);
   }

   public final boolean a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 98203984408939L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, 4845965619565776403L, var2);
   }

   public final void a(Object[] var1) {
      long var2 = (Long)var1[0];
      boolean var4 = (Boolean)var1[1];
      var2 = a ^ var2;
      long var5 = var2 ^ 561869853251L;
      (new Object[]{var4, var5}).ã<invokedynamic>(new Object[]{var4, var5}, -424761637898856921L, var2);
   }

   @Nullable
   public final .bJ a(Object[] var1) {
      long var2 = (Long)var1[0];
      var2 = a ^ var2;
      long var4 = var2 ^ 126834028163068L;
      Object[] var10002 = new Object[]{var4};
      return var10002.ã<invokedynamic>(var10002, -8120581079018823631L, var2);
   }

   public final void a(@Nullable .bJ var1, long var2) {
      var2 = a ^ var2;
      long var4 = var2 ^ 59307949563180L;
      (new Object[]{var1, var4}).ã<invokedynamic>(new Object[]{var1, var4}, 65674659230330133L, var2);
   }

   public a(DefaultConstructorMarker var1) {
      this();
   }

   public static void b(int var0) {
      b = var0;
   }

   public static int b() {
      return b;
   }

   public static int c() {
      int var0 = b();

      try {
         return var0 == 0 ? 15 : 0;
      } catch (RuntimeException var1) {
         throw a(var1);
      }
   }

   static {
      long var0 = a ^ 23491095356786L;
      if (7700749964796935732L.ã<invokedynamic>(7700749964796935732L, var0) == 0) {
         30.ã<invokedynamic>(30, 7674214199861119505L, var0);
      }

   }

   private static RuntimeException a(RuntimeException var0) {
      return var0;
   }
}
