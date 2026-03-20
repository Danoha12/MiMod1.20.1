package com.trolmastercard.sexmod;

import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class gb extends Gui {
  static final ResourceLocation l = new ResourceLocation("sexmod", "textures/gui/escape_minigame_ui.png");
  
  static final int f = 52;
  
  static final float a = 20.0F;
  
  static final int p = 35;
  
  static final float n = 0.08F;
  
  static final float h = 0.006F;
  
  static final int m = 2;
  
  static final float i = 0.33F;
  
  static boolean g = false;
  
  static gr q = null;
  
  static float k = 0.0F;
  
  static float j = 0.0F;
  
  static boolean b = true;
  
  static float d = 0.0F;
  
  static boolean c = false;
  
  static Minecraft e = Minecraft.func_71410_x();
  
  static boolean o = false;
  
  public static void e() {
    try {
      if (!g)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (e.field_71441_e == null) {
        g = false;
        o = false;
        j = 0.0F;
        k = 0.0F;
        d = 0.0F;
        c = false;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (c) {
        try {
          b = false;
          d++;
          if (d >= 20.0F)
            g = false; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      j++;
      if (j % Math.max(1, 2) == 0.0F) {
        try {
        
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        b = !b;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      k = Math.max(0.0F, k - 0.006F);
      if (j < 20.0F)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (j % 35.0F != 0.0F) {
        try {
          if (q == null) {
            b();
            return;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    b();
  }
  
  static void b() {
    gr gr1 = q;
    Random random = new Random();
    try {
      do {
        q = gr.values()[random.nextInt((gr.values()).length)];
      } while (gr1 == q);
      return;
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  static void c() {
    try {
      if (!g)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (o)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    o = true;
    ge.b.sendToServer(new cd());
    d();
  }
  
  public static void a() {
    g = true;
    o = false;
    j = 0.0F;
    k = 0.0F;
    d = 0.0F;
    c = false;
  }
  
  public static void d() {
    c = true;
    d = 0.0F;
  }
  
  @SubscribeEvent
  public void a(RenderGameOverlayEvent paramRenderGameOverlayEvent) {
    // Byte code:
    //   0: getstatic com/trolmastercard/sexmod/gb.g : Z
    //   3: ifne -> 11
    //   6: return
    //   7: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   10: athrow
    //   11: aload_1
    //   12: invokevirtual getType : ()Lnet/minecraftforge/client/event/RenderGameOverlayEvent$ElementType;
    //   15: getstatic net/minecraftforge/client/event/RenderGameOverlayEvent$ElementType.TEXT : Lnet/minecraftforge/client/event/RenderGameOverlayEvent$ElementType;
    //   18: if_acmpeq -> 26
    //   21: return
    //   22: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   25: athrow
    //   26: aload_1
    //   27: invokevirtual getResolution : ()Lnet/minecraft/client/gui/ScaledResolution;
    //   30: invokevirtual func_78326_a : ()I
    //   33: istore_2
    //   34: aload_1
    //   35: invokevirtual getResolution : ()Lnet/minecraft/client/gui/ScaledResolution;
    //   38: invokevirtual func_78328_b : ()I
    //   41: istore_3
    //   42: aload_1
    //   43: invokevirtual getPartialTicks : ()F
    //   46: fstore #4
    //   48: getstatic com/trolmastercard/sexmod/gb.e : Lnet/minecraft/client/Minecraft;
    //   51: invokevirtual func_110434_K : ()Lnet/minecraft/client/renderer/texture/TextureManager;
    //   54: getstatic com/trolmastercard/sexmod/gb.l : Lnet/minecraft/util/ResourceLocation;
    //   57: invokevirtual func_110577_a : (Lnet/minecraft/util/ResourceLocation;)V
    //   60: getstatic com/trolmastercard/sexmod/gb.c : Z
    //   63: ifeq -> 86
    //   66: dconst_1
    //   67: getstatic com/trolmastercard/sexmod/gb.d : F
    //   70: fload #4
    //   72: fadd
    //   73: ldc 20.0
    //   75: fdiv
    //   76: f2d
    //   77: invokestatic d : (D)D
    //   80: dsub
    //   81: dstore #5
    //   83: goto -> 105
    //   86: dconst_1
    //   87: getstatic com/trolmastercard/sexmod/gb.j : F
    //   90: fload #4
    //   92: fadd
    //   93: ldc 20.0
    //   95: fdiv
    //   96: f2d
    //   97: invokestatic c : (D)D
    //   100: invokestatic min : (DD)D
    //   103: dstore #5
    //   105: iload_3
    //   106: sipush #385
    //   109: iadd
    //   110: istore #7
    //   112: invokestatic func_179094_E : ()V
    //   115: ldc 0.33
    //   117: ldc 0.33
    //   119: ldc 0.33
    //   121: invokestatic func_179152_a : (FFF)V
    //   124: ldc 485.0
    //   126: fconst_0
    //   127: fconst_0
    //   128: invokestatic func_179109_b : (FFF)V
    //   131: iconst_4
    //   132: iload_3
    //   133: imul
    //   134: istore #8
    //   136: aload_0
    //   137: iload_2
    //   138: iconst_2
    //   139: idiv
    //   140: bipush #87
    //   142: isub
    //   143: iload #8
    //   145: i2d
    //   146: iload #7
    //   148: i2d
    //   149: dload #5
    //   151: invokestatic b : (DDD)D
    //   154: d2i
    //   155: iconst_0
    //   156: bipush #104
    //   158: sipush #174
    //   161: bipush #48
    //   163: invokevirtual func_73729_b : (IIIIII)V
    //   166: aload_0
    //   167: iload_2
    //   168: i2f
    //   169: fconst_2
    //   170: fdiv
    //   171: ldc 78.0
    //   173: fsub
    //   174: f2i
    //   175: iload #8
    //   177: i2d
    //   178: iload #7
    //   180: bipush #52
    //   182: isub
    //   183: i2d
    //   184: dload #5
    //   186: invokestatic b : (DDD)D
    //   189: d2i
    //   190: bipush #52
    //   192: getstatic com/trolmastercard/sexmod/gb.b : Z
    //   195: ifeq -> 223
    //   198: getstatic com/trolmastercard/sexmod/gb.q : Lcom/trolmastercard/sexmod/gr;
    //   201: getstatic com/trolmastercard/sexmod/gr.A : Lcom/trolmastercard/sexmod/gr;
    //   204: if_acmpne -> 223
    //   207: goto -> 214
    //   210: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   213: athrow
    //   214: bipush #52
    //   216: goto -> 224
    //   219: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   222: athrow
    //   223: iconst_0
    //   224: bipush #52
    //   226: bipush #52
    //   228: invokevirtual func_73729_b : (IIIIII)V
    //   231: aload_0
    //   232: iload_2
    //   233: i2f
    //   234: fconst_2
    //   235: fdiv
    //   236: ldc 26.0
    //   238: fsub
    //   239: f2i
    //   240: iload #8
    //   242: i2d
    //   243: iload #7
    //   245: bipush #52
    //   247: isub
    //   248: i2d
    //   249: dload #5
    //   251: invokestatic b : (DDD)D
    //   254: d2i
    //   255: bipush #104
    //   257: getstatic com/trolmastercard/sexmod/gb.b : Z
    //   260: ifeq -> 288
    //   263: getstatic com/trolmastercard/sexmod/gb.q : Lcom/trolmastercard/sexmod/gr;
    //   266: getstatic com/trolmastercard/sexmod/gr.S : Lcom/trolmastercard/sexmod/gr;
    //   269: if_acmpne -> 288
    //   272: goto -> 279
    //   275: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   278: athrow
    //   279: bipush #52
    //   281: goto -> 289
    //   284: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   287: athrow
    //   288: iconst_0
    //   289: bipush #52
    //   291: bipush #52
    //   293: invokevirtual func_73729_b : (IIIIII)V
    //   296: aload_0
    //   297: iload_2
    //   298: i2f
    //   299: fconst_2
    //   300: fdiv
    //   301: ldc 26.0
    //   303: fadd
    //   304: f2i
    //   305: iload #8
    //   307: i2d
    //   308: iload #7
    //   310: bipush #52
    //   312: isub
    //   313: i2d
    //   314: dload #5
    //   316: invokestatic b : (DDD)D
    //   319: d2i
    //   320: sipush #156
    //   323: getstatic com/trolmastercard/sexmod/gb.b : Z
    //   326: ifeq -> 354
    //   329: getstatic com/trolmastercard/sexmod/gb.q : Lcom/trolmastercard/sexmod/gr;
    //   332: getstatic com/trolmastercard/sexmod/gr.D : Lcom/trolmastercard/sexmod/gr;
    //   335: if_acmpne -> 354
    //   338: goto -> 345
    //   341: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   344: athrow
    //   345: bipush #52
    //   347: goto -> 355
    //   350: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   353: athrow
    //   354: iconst_0
    //   355: bipush #52
    //   357: bipush #52
    //   359: invokevirtual func_73729_b : (IIIIII)V
    //   362: aload_0
    //   363: iload_2
    //   364: i2f
    //   365: fconst_2
    //   366: fdiv
    //   367: ldc 26.0
    //   369: fsub
    //   370: f2i
    //   371: iload #8
    //   373: i2d
    //   374: iload #7
    //   376: bipush #104
    //   378: isub
    //   379: i2d
    //   380: dload #5
    //   382: invokestatic b : (DDD)D
    //   385: d2i
    //   386: iconst_0
    //   387: getstatic com/trolmastercard/sexmod/gb.b : Z
    //   390: ifeq -> 418
    //   393: getstatic com/trolmastercard/sexmod/gb.q : Lcom/trolmastercard/sexmod/gr;
    //   396: getstatic com/trolmastercard/sexmod/gr.W : Lcom/trolmastercard/sexmod/gr;
    //   399: if_acmpne -> 418
    //   402: goto -> 409
    //   405: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   408: athrow
    //   409: bipush #52
    //   411: goto -> 419
    //   414: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   417: athrow
    //   418: iconst_0
    //   419: bipush #52
    //   421: bipush #52
    //   423: invokevirtual func_73729_b : (IIIIII)V
    //   426: aload_0
    //   427: iload_2
    //   428: iconst_2
    //   429: idiv
    //   430: bipush #87
    //   432: isub
    //   433: bipush #8
    //   435: iadd
    //   436: iload #8
    //   438: bipush #8
    //   440: isub
    //   441: i2d
    //   442: iload #7
    //   444: bipush #8
    //   446: iadd
    //   447: i2d
    //   448: dload #5
    //   450: invokestatic b : (DDD)D
    //   453: d2i
    //   454: bipush #8
    //   456: sipush #152
    //   459: ldc 158.0
    //   461: getstatic com/trolmastercard/sexmod/gb.k : F
    //   464: fmul
    //   465: f2i
    //   466: bipush #32
    //   468: invokevirtual func_73729_b : (IIIIII)V
    //   471: invokestatic func_179121_F : ()V
    //   474: return
    // Exception table:
    //   from	to	target	type
    //   0	7	7	java/lang/RuntimeException
    //   11	22	22	java/lang/RuntimeException
    //   136	207	210	java/lang/RuntimeException
    //   198	219	219	java/lang/RuntimeException
    //   224	272	275	java/lang/RuntimeException
    //   263	284	284	java/lang/RuntimeException
    //   289	338	341	java/lang/RuntimeException
    //   329	350	350	java/lang/RuntimeException
    //   355	402	405	java/lang/RuntimeException
    //   393	414	414	java/lang/RuntimeException
  }
  
  @SubscribeEvent
  public void a(TickEvent.ClientTickEvent paramClientTickEvent) {
    try {
      if (paramClientTickEvent.phase == TickEvent.Phase.END)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    e();
  }
  
  @SubscribeEvent
  public void a(InputEvent.KeyInputEvent paramKeyInputEvent) {
    GameSettings gameSettings = (Minecraft.func_71410_x()).field_71474_y;
    try {
      if (GameSettings.func_100015_a(gameSettings.field_74370_x)) {
        try {
          if (q == gr.A) {
            k += 0.08F;
          } else {
            k -= 0.04F;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (GameSettings.func_100015_a(gameSettings.field_74366_z)) {
        try {
          if (q == gr.D) {
            k += 0.08F;
          } else {
            k -= 0.04F;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (GameSettings.func_100015_a(gameSettings.field_74351_w)) {
        try {
          if (q == gr.W) {
            k += 0.08F;
          } else {
            k -= 0.04F;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (GameSettings.func_100015_a(gameSettings.field_74368_y)) {
        try {
          if (q == gr.S) {
            k += 0.08F;
          } else {
            k -= 0.04F;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (k >= 1.0F)
        c(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gb.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */