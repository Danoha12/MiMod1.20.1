package com.trolmastercard.sexmod;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import javax.annotation.Nullable;
import javax.vecmath.Vector4f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoCube;
import software.bernie.geckolib3.geo.render.built.GeoModel;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class dy extends d6<e3> {
  static final Vec3i w = new Vec3i(255, 255, 255);
  
  static final float K = -420.69F;
  
  static final float A = 8.0F;
  
  static final float L = 3.0F;
  
  static final Vec3d G = new Vec3d(10.0D, -20.0D, -10.0D);
  
  static final float J = 0.1F;
  
  static final HashSet<String> D = new HashSet<>(Arrays.asList(new String[] { 
          "meatTorso", "meatCheekR", "meatCheekL", "meatFootR", "meatFootL", "meatShinR", "meatShinL", "meatLegL", "meatLegR", "nippleR", 
          "nippleL", "preggy", "shoeL", "shoeR", "frontAndInside", "Lside", "Rside", "cheekR", "cheekL", "fuckhole", 
          "head", "nose", "neck", "armL", "lowerArmL", "armR", "lowerArmR", "torso", "LegL", "LegR", 
          "shinL", "shinR" }));
  
  static final HashSet<String> M = new HashSet<>(Arrays.asList(new String[] { "lashR", "lashL", "closedR", "closedL", "browL", "browR", "closedL", "closedL" }));
  
  static final HashSet<String> C = new HashSet<>(Arrays.asList(new String[] { "meatLegR", "meatShinR", "meatFootR", "boobR", "boobR1", "boobR2" }));
  
  static Minecraft y;
  
  float v = 0.0F;
  
  boolean u = false;
  
  boolean F = false;
  
  static float B = 0.0F;
  
  float z = 0.0F;
  
  static float H = 0.0F;
  
  static float t = 0.0F;
  
  static float I = 0.0F;
  
  static float E = 0.0F;
  
  static float N = 0.0F;
  
  static float x = 0.0F;
  
  public dy(RenderManager paramRenderManager, AnimatedGeoModel paramAnimatedGeoModel, double paramDouble) {
    super(paramRenderManager, paramAnimatedGeoModel, paramDouble);
    y = Minecraft.func_71410_x();
  }
  
  protected ResourceLocation a(e3 parame3) throws IOException {
    ResourceLocation resourceLocation;
    UUID uUID = parame3.ae();
    if (uUID == null)
      uUID = parame3.e(); 
    try {
      if (parame3.field_70170_p instanceof gj || uUID == null) {
        resourceLocation = l.get(y.func_110432_I().func_148256_e().getId());
        try {
          if (resourceLocation == null)
            return a(y.func_110432_I().func_148256_e().getId(), parame3.field_70170_p); 
        } catch (IOException iOException) {
          throw a(null);
        } 
      } else {
        resourceLocation = l.get(uUID);
        try {
          if (resourceLocation == null)
            return a(uUID, parame3.field_70170_p); 
        } catch (IOException iOException) {
          throw a(null);
        } 
      } 
    } catch (IOException iOException) {
      throw a(null);
    } 
    return resourceLocation;
  }
  
  public static void a(em paramem, float paramFloat) {
    y.func_175598_ae().func_188391_a((Entity)paramem, 0.0D, 0.0D, 0.0D, -420.69F, paramFloat, false);
  }
  
  public static void a(float paramFloat) {
    try {
      if (!(y.func_175606_aa() instanceof EntityPlayer))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = (EntityPlayer)y.func_175606_aa();
    float f1 = entityPlayer.field_70140_Q - entityPlayer.field_70141_P;
    float f2 = -(entityPlayer.field_70140_Q + f1 * paramFloat);
    float f3 = entityPlayer.field_71107_bF + (entityPlayer.field_71109_bG - entityPlayer.field_71107_bF) * paramFloat;
    float f4 = MathHelper.func_76126_a(f2 * 3.1415927F) * f3 * 0.5F;
    GlStateManager.func_179137_b(Math.cos(y.field_71439_g.field_70177_z * 0.017453292519943295D) * f4, Math.abs(MathHelper.func_76134_b(f2 * 3.1415927F) * f3), Math.sin(y.field_71439_g.field_70177_z * 0.017453292519943295D) * f4);
  }
  
  public void a(GeoModel paramGeoModel, e3 parame3, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5) {
    super.a(paramGeoModel, parame3, paramFloat1, paramFloat2, paramFloat3, paramFloat4, parame3.ar);
  }
  
  public void func_76979_b(Entity paramEntity, double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat1, float paramFloat2) {
    try {
      if (!(paramEntity instanceof e3)) {
        super.func_76979_b(paramEntity, paramDouble1, paramDouble2, paramDouble3, paramFloat1, paramFloat2);
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    e3 e3 = (e3)paramEntity;
    try {
      if (e3.y() != fp.PICK_UP)
        try {
          if (e3.y() != fp.SHOULDER_IDLE) {
            super.func_76979_b(paramEntity, paramDouble1, paramDouble2, paramDouble3, paramFloat1, paramFloat2);
            return;
          } 
          return;
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public static Vec3d a(World paramWorld, em paramem, UUID paramUUID, double paramDouble1, double paramDouble2, double paramDouble3) {
    try {
      if (paramWorld == null)
        return new Vec3d(paramDouble1, paramDouble2, paramDouble3); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramUUID == null)
        return new Vec3d(paramDouble1, paramDouble2, paramDouble3); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramem == null)
        return new Vec3d(paramDouble1, paramDouble2, paramDouble3); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = paramWorld.func_152378_a(paramUUID);
    try {
      if (entityPlayer == null)
        return new Vec3d(paramDouble1, paramDouble2, paramDouble3); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Vec3d vec3d1 = entityPlayer.func_174791_d();
    Vec3d vec3d2 = y.field_71439_g.func_174791_d();
    paramem.field_70760_ar = entityPlayer.field_70758_at;
    paramem.field_70761_aq = entityPlayer.field_70759_as;
    paramem.b(fp.START_THROWING);
    return vec3d1.func_178788_d(vec3d2);
  }
  
  public void a(e3 parame3, double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat1, float paramFloat2) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: putfield j : Lcom/trolmastercard/sexmod/em;
    //   5: aload_0
    //   6: ldc -420.69
    //   8: fload #8
    //   10: fcmpl
    //   11: ifne -> 39
    //   14: aload_1
    //   15: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   18: getstatic com/trolmastercard/sexmod/fp.SHOULDER_IDLE : Lcom/trolmastercard/sexmod/fp;
    //   21: if_acmpne -> 39
    //   24: goto -> 31
    //   27: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   30: athrow
    //   31: iconst_1
    //   32: goto -> 40
    //   35: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   38: athrow
    //   39: iconst_0
    //   40: putfield u : Z
    //   43: aload_0
    //   44: ldc -420.69
    //   46: fload #8
    //   48: fcmpl
    //   49: ifne -> 77
    //   52: aload_1
    //   53: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   56: getstatic com/trolmastercard/sexmod/fp.PICK_UP : Lcom/trolmastercard/sexmod/fp;
    //   59: if_acmpne -> 77
    //   62: goto -> 69
    //   65: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   68: athrow
    //   69: iconst_1
    //   70: goto -> 78
    //   73: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   76: athrow
    //   77: iconst_0
    //   78: putfield F : Z
    //   81: aload_0
    //   82: aload_1
    //   83: getfield field_70170_p : Lnet/minecraft/world/World;
    //   86: aload_1
    //   87: invokevirtual func_180425_c : ()Lnet/minecraft/util/math/BlockPos;
    //   90: iconst_1
    //   91: invokevirtual func_175721_c : (Lnet/minecraft/util/math/BlockPos;Z)I
    //   94: i2f
    //   95: putfield z : F
    //   98: aload_0
    //   99: fload #9
    //   101: putfield v : F
    //   104: fload #8
    //   106: putstatic com/trolmastercard/sexmod/dy.B : F
    //   109: aload_1
    //   110: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   113: astore #10
    //   115: aload_1
    //   116: invokevirtual e : ()Ljava/util/UUID;
    //   119: astore #11
    //   121: aload_1
    //   122: invokevirtual h : ()Z
    //   125: ifeq -> 165
    //   128: aload_1
    //   129: getfield field_70170_p : Lnet/minecraft/world/World;
    //   132: aload_1
    //   133: aload #11
    //   135: dload_2
    //   136: dload #4
    //   138: dload #6
    //   140: invokestatic a : (Lnet/minecraft/world/World;Lcom/trolmastercard/sexmod/em;Ljava/util/UUID;DDD)Lnet/minecraft/util/math/Vec3d;
    //   143: astore #12
    //   145: aload #12
    //   147: getfield field_72450_a : D
    //   150: dstore_2
    //   151: aload #12
    //   153: getfield field_72448_b : D
    //   156: dstore #4
    //   158: aload #12
    //   160: getfield field_72449_c : D
    //   163: dstore #6
    //   165: aload #10
    //   167: getstatic com/trolmastercard/sexmod/fp.THROWN : Lcom/trolmastercard/sexmod/fp;
    //   170: if_acmpeq -> 188
    //   173: aload #10
    //   175: getstatic com/trolmastercard/sexmod/fp.START_THROWING : Lcom/trolmastercard/sexmod/fp;
    //   178: if_acmpne -> 269
    //   181: goto -> 188
    //   184: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   187: athrow
    //   188: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   191: getfield field_71474_y : Lnet/minecraft/client/settings/GameSettings;
    //   194: getfield field_74320_O : I
    //   197: ifne -> 241
    //   200: goto -> 207
    //   203: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   206: athrow
    //   207: fload #8
    //   209: ldc -420.69
    //   211: fcmpl
    //   212: ifne -> 241
    //   215: goto -> 222
    //   218: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   221: athrow
    //   222: aload_1
    //   223: invokevirtual h : ()Z
    //   226: ifne -> 241
    //   229: goto -> 236
    //   232: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   235: athrow
    //   236: return
    //   237: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   240: athrow
    //   241: aload_1
    //   242: invokevirtual h : ()Z
    //   245: ifne -> 269
    //   248: aload_1
    //   249: invokevirtual I : ()Ljava/lang/Float;
    //   252: invokevirtual floatValue : ()F
    //   255: fstore #12
    //   257: aload_1
    //   258: fload #12
    //   260: putfield field_70760_ar : F
    //   263: aload_1
    //   264: fload #12
    //   266: putfield field_70761_aq : F
    //   269: aload_1
    //   270: aload #10
    //   272: invokestatic a : (Lcom/trolmastercard/sexmod/em;Lcom/trolmastercard/sexmod/fp;)Z
    //   275: ifeq -> 654
    //   278: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   281: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   284: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   287: aload #11
    //   289: invokevirtual equals : (Ljava/lang/Object;)Z
    //   292: ifeq -> 470
    //   295: goto -> 302
    //   298: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   301: athrow
    //   302: ldc -420.69
    //   304: fload #8
    //   306: fcmpl
    //   307: ifeq -> 322
    //   310: goto -> 317
    //   313: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   316: athrow
    //   317: return
    //   318: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   321: athrow
    //   322: aload_1
    //   323: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   326: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   329: getfield field_70177_z : F
    //   332: ldc 180.0
    //   334: fadd
    //   335: putfield field_70761_aq : F
    //   338: aload_1
    //   339: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   342: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   345: getfield field_70177_z : F
    //   348: ldc 180.0
    //   350: fadd
    //   351: putfield field_70760_ar : F
    //   354: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   357: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   360: invokevirtual func_70040_Z : ()Lnet/minecraft/util/math/Vec3d;
    //   363: astore #12
    //   365: invokestatic func_179094_E : ()V
    //   368: aload #12
    //   370: getfield field_72450_a : D
    //   373: aload #12
    //   375: getfield field_72448_b : D
    //   378: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   381: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   384: invokevirtual func_70047_e : ()F
    //   387: f2d
    //   388: dadd
    //   389: aload #12
    //   391: getfield field_72449_c : D
    //   394: invokestatic func_179137_b : (DDD)V
    //   397: new net/minecraft/util/math/Vec3d
    //   400: dup
    //   401: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   404: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   407: getfield field_70125_A : F
    //   410: invokestatic abs : (F)F
    //   413: fneg
    //   414: f2d
    //   415: dconst_0
    //   416: dconst_0
    //   417: invokespecial <init> : (DDD)V
    //   420: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   423: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   426: getfield field_70177_z : F
    //   429: invokestatic b : (Lnet/minecraft/util/math/Vec3d;F)Lnet/minecraft/util/math/Vec3d;
    //   432: astore #13
    //   434: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   437: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   440: getfield field_70125_A : F
    //   443: aload #13
    //   445: getfield field_72450_a : D
    //   448: d2f
    //   449: fconst_0
    //   450: aload #13
    //   452: getfield field_72449_c : D
    //   455: d2f
    //   456: invokestatic func_179114_b : (FFFF)V
    //   459: dconst_0
    //   460: dstore_2
    //   461: dconst_0
    //   462: dstore #4
    //   464: dconst_0
    //   465: dstore #6
    //   467: goto -> 990
    //   470: aload_1
    //   471: invokevirtual h : ()Z
    //   474: ifeq -> 513
    //   477: aload #11
    //   479: ifnull -> 513
    //   482: goto -> 489
    //   485: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   488: athrow
    //   489: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   492: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   495: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   498: aload #11
    //   500: invokevirtual equals : (Ljava/lang/Object;)Z
    //   503: ifeq -> 619
    //   506: goto -> 513
    //   509: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   512: athrow
    //   513: aload #11
    //   515: ifnull -> 593
    //   518: goto -> 525
    //   521: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   524: athrow
    //   525: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   528: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   531: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   534: aload #11
    //   536: invokevirtual equals : (Ljava/lang/Object;)Z
    //   539: ifne -> 593
    //   542: goto -> 549
    //   545: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   548: athrow
    //   549: aload_1
    //   550: getfield field_70170_p : Lnet/minecraft/world/World;
    //   553: aload #11
    //   555: invokevirtual func_152378_a : (Ljava/util/UUID;)Lnet/minecraft/entity/player/EntityPlayer;
    //   558: astore #12
    //   560: aload #12
    //   562: ifnull -> 590
    //   565: aload_1
    //   566: aload #12
    //   568: getfield field_70177_z : F
    //   571: putfield field_70761_aq : F
    //   574: aload_1
    //   575: aload #12
    //   577: getfield field_70177_z : F
    //   580: putfield field_70760_ar : F
    //   583: goto -> 590
    //   586: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   589: athrow
    //   590: goto -> 619
    //   593: aload_1
    //   594: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   597: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   600: getfield field_70177_z : F
    //   603: putfield field_70761_aq : F
    //   606: aload_1
    //   607: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   610: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   613: getfield field_70177_z : F
    //   616: putfield field_70760_ar : F
    //   619: aload_1
    //   620: aload_1
    //   621: invokevirtual e : ()Ljava/util/UUID;
    //   624: fload #9
    //   626: invokestatic a : (Lcom/trolmastercard/sexmod/em;Ljava/util/UUID;F)Lnet/minecraft/util/math/Vec3d;
    //   629: astore #12
    //   631: aload #12
    //   633: getfield field_72450_a : D
    //   636: dstore_2
    //   637: aload #12
    //   639: getfield field_72448_b : D
    //   642: dstore #4
    //   644: aload #12
    //   646: getfield field_72449_c : D
    //   649: dstore #6
    //   651: goto -> 990
    //   654: aload_0
    //   655: getfield u : Z
    //   658: ifeq -> 782
    //   661: fload #9
    //   663: invokestatic a : (F)V
    //   666: new net/minecraft/util/math/Vec3d
    //   669: dup
    //   670: ldc -0.1
    //   672: ldc 0.2
    //   674: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   677: getfield field_71474_y : Lnet/minecraft/client/settings/GameSettings;
    //   680: getfield field_74334_X : F
    //   683: ldc 110.0
    //   685: fdiv
    //   686: invokestatic a : (FFF)F
    //   689: f2d
    //   690: dconst_0
    //   691: dconst_0
    //   692: invokespecial <init> : (DDD)V
    //   695: astore #12
    //   697: aload #12
    //   699: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   702: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   705: getfield field_70177_z : F
    //   708: invokestatic b : (Lnet/minecraft/util/math/Vec3d;F)Lnet/minecraft/util/math/Vec3d;
    //   711: astore #12
    //   713: aload #12
    //   715: getfield field_72450_a : D
    //   718: dstore_2
    //   719: aload #12
    //   721: getfield field_72448_b : D
    //   724: dstore #4
    //   726: aload #12
    //   728: getfield field_72449_c : D
    //   731: dstore #6
    //   733: aload_1
    //   734: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   737: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   740: getfield field_70177_z : F
    //   743: putfield field_70761_aq : F
    //   746: aload_1
    //   747: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   750: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   753: getfield field_70126_B : F
    //   756: putfield field_70760_ar : F
    //   759: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   762: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   765: invokevirtual func_70093_af : ()Z
    //   768: ifeq -> 779
    //   771: dload #4
    //   773: ldc2_w 0.075
    //   776: dsub
    //   777: dstore #4
    //   779: goto -> 990
    //   782: aload #10
    //   784: getstatic com/trolmastercard/sexmod/fp.SHOULDER_IDLE : Lcom/trolmastercard/sexmod/fp;
    //   787: if_acmpne -> 929
    //   790: aload #11
    //   792: ifnonnull -> 807
    //   795: goto -> 802
    //   798: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   801: athrow
    //   802: return
    //   803: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   806: athrow
    //   807: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   810: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   813: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   816: aload #11
    //   818: invokevirtual equals : (Ljava/lang/Object;)Z
    //   821: ifeq -> 848
    //   824: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   827: getfield field_71474_y : Lnet/minecraft/client/settings/GameSettings;
    //   830: getfield field_74320_O : I
    //   833: ifne -> 848
    //   836: goto -> 843
    //   839: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   842: athrow
    //   843: return
    //   844: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   847: athrow
    //   848: aload_1
    //   849: getfield field_70170_p : Lnet/minecraft/world/World;
    //   852: aload #11
    //   854: invokevirtual func_152378_a : (Ljava/util/UUID;)Lnet/minecraft/entity/player/EntityPlayer;
    //   857: astore #12
    //   859: aload #12
    //   861: ifnonnull -> 869
    //   864: return
    //   865: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   868: athrow
    //   869: aload #12
    //   871: fload #9
    //   873: invokestatic a : (Lnet/minecraft/entity/player/EntityPlayer;F)Ljavax/vecmath/Vector4f;
    //   876: astore #13
    //   878: aload #13
    //   880: getfield x : F
    //   883: f2d
    //   884: dstore_2
    //   885: aload #13
    //   887: getfield y : F
    //   890: f2d
    //   891: dstore #4
    //   893: aload #13
    //   895: getfield z : F
    //   898: f2d
    //   899: dstore #6
    //   901: aload_1
    //   902: aload #13
    //   904: getfield w : F
    //   907: putfield field_70761_aq : F
    //   910: aload #12
    //   912: invokevirtual func_70093_af : ()Z
    //   915: ifeq -> 926
    //   918: dload #4
    //   920: ldc2_w 0.32
    //   923: dsub
    //   924: dstore #4
    //   926: goto -> 990
    //   929: aload #10
    //   931: getstatic com/trolmastercard/sexmod/fp.PICK_UP : Lcom/trolmastercard/sexmod/fp;
    //   934: if_acmpne -> 990
    //   937: aload #11
    //   939: ifnull -> 990
    //   942: goto -> 949
    //   945: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   948: athrow
    //   949: aload_1
    //   950: getfield field_70170_p : Lnet/minecraft/world/World;
    //   953: aload #11
    //   955: invokevirtual func_152378_a : (Ljava/util/UUID;)Lnet/minecraft/entity/player/EntityPlayer;
    //   958: astore #12
    //   960: aload #12
    //   962: ifnull -> 990
    //   965: aload_1
    //   966: aload #12
    //   968: getfield field_70758_at : F
    //   971: putfield field_70760_ar : F
    //   974: aload_1
    //   975: aload #12
    //   977: getfield field_70759_as : F
    //   980: putfield field_70761_aq : F
    //   983: goto -> 990
    //   986: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   989: athrow
    //   990: aload_0
    //   991: aload_1
    //   992: dload_2
    //   993: dload #4
    //   995: dload #6
    //   997: fload #8
    //   999: fload #9
    //   1001: invokespecial a : (Lcom/trolmastercard/sexmod/em;DDDFF)V
    //   1004: aload_1
    //   1005: aload #10
    //   1007: invokestatic a : (Lcom/trolmastercard/sexmod/em;Lcom/trolmastercard/sexmod/fp;)Z
    //   1010: ifeq -> 1066
    //   1013: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   1016: getfield field_71474_y : Lnet/minecraft/client/settings/GameSettings;
    //   1019: getfield field_74320_O : I
    //   1022: ifne -> 1066
    //   1025: goto -> 1032
    //   1028: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   1031: athrow
    //   1032: getstatic com/trolmastercard/sexmod/dy.y : Lnet/minecraft/client/Minecraft;
    //   1035: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   1038: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   1041: aload #11
    //   1043: invokevirtual equals : (Ljava/lang/Object;)Z
    //   1046: ifeq -> 1066
    //   1049: goto -> 1056
    //   1052: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   1055: athrow
    //   1056: invokestatic func_179121_F : ()V
    //   1059: goto -> 1066
    //   1062: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   1065: athrow
    //   1066: return
    // Exception table:
    //   from	to	target	type
    //   0	24	27	java/lang/RuntimeException
    //   14	35	35	java/lang/RuntimeException
    //   40	62	65	java/lang/RuntimeException
    //   52	73	73	java/lang/RuntimeException
    //   165	181	184	java/lang/RuntimeException
    //   173	200	203	java/lang/RuntimeException
    //   188	215	218	java/lang/RuntimeException
    //   207	229	232	java/lang/RuntimeException
    //   222	237	237	java/lang/RuntimeException
    //   269	295	298	java/lang/RuntimeException
    //   278	310	313	java/lang/RuntimeException
    //   302	318	318	java/lang/RuntimeException
    //   470	482	485	java/lang/RuntimeException
    //   477	506	509	java/lang/RuntimeException
    //   489	518	521	java/lang/RuntimeException
    //   513	542	545	java/lang/RuntimeException
    //   560	583	586	java/lang/RuntimeException
    //   782	795	798	java/lang/RuntimeException
    //   790	803	803	java/lang/RuntimeException
    //   807	836	839	java/lang/RuntimeException
    //   824	844	844	java/lang/RuntimeException
    //   859	865	865	java/lang/RuntimeException
    //   929	942	945	java/lang/RuntimeException
    //   960	983	986	java/lang/RuntimeException
    //   990	1025	1028	java/lang/RuntimeException
    //   1013	1049	1052	java/lang/RuntimeException
    //   1032	1059	1062	java/lang/RuntimeException
  }
  
  public static boolean a(em paramem, fp paramfp) {
    try {
      if (paramfp == fp.START_THROWING)
        try {
          if (!paramem.h())
            return false; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (y.field_71474_y.field_74320_O != 0)
        try {
          if (paramfp != fp.START_THROWING) {
            try {
              if (paramfp == fp.PICK_UP)
                return false; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
          } else {
            return false;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      switch (a.a[paramfp.ordinal()]) {
        case 1:
        case 2:
        case 3:
        case 4:
        case 5:
          return true;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return false;
  }
  
  public static Vec3d a(em paramem, UUID paramUUID, float paramFloat) {
    try {
      if (paramUUID == null)
        return Vec3d.field_186680_a; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = paramem.field_70170_p.func_152378_a(paramUUID);
    try {
      if (entityPlayer == null)
        return Vec3d.field_186680_a; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Vec3d vec3d1 = b6.a(new Vec3d(entityPlayer.field_70169_q, entityPlayer.field_70167_r, entityPlayer.field_70166_s), entityPlayer.func_174791_d(), paramFloat);
    Vec3d vec3d2 = b6.a(new Vec3d(y.field_71439_g.field_70169_q, y.field_71439_g.field_70167_r, y.field_71439_g.field_70166_s), y.field_71439_g.func_174791_d(), paramFloat);
    return vec3d1.func_178788_d(vec3d2);
  }
  
  public static Vector4f a(EntityPlayer paramEntityPlayer, float paramFloat) {
    EntityPlayerSP entityPlayerSP = y.field_71439_g;
    float f = b6.a(paramEntityPlayer.field_70760_ar, paramEntityPlayer.field_70761_aq, paramFloat);
    Vec3d vec3d1 = b6.a(new Vec3d(paramEntityPlayer.field_70142_S, paramEntityPlayer.field_70137_T, paramEntityPlayer.field_70136_U), paramEntityPlayer.func_174791_d(), paramFloat);
    Vec3d vec3d2 = b6.a(new Vec3d(((EntityPlayer)entityPlayerSP).field_70142_S, ((EntityPlayer)entityPlayerSP).field_70137_T, ((EntityPlayer)entityPlayerSP).field_70136_U), entityPlayerSP.func_174791_d(), paramFloat);
    Vec3d vec3d3 = vec3d1.func_178788_d(vec3d2);
    return new Vector4f((float)vec3d3.field_72450_a, (float)vec3d3.field_72448_b, (float)vec3d3.field_72449_c, f);
  }
  
  protected Vec3i a(String paramString) {
    String[] arrayOfString = e4.a(this.j);
    try {
      if (arrayOfString.length < 8)
        return r; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramString.contains("band"))
        return w; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!paramString.contains("eyeColor")) {
        try {
          if (paramString.contains("eyeColor2"))
            return b(arrayOfString[8]); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } else {
        return b(arrayOfString[8]);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!paramString.contains("variant"))
        try {
          if (!paramString.contains("boob")) {
            try {
              if (paramString.contains("hair"))
                return d(arrayOfString[6]); 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            try {
              if (D.contains(paramString))
                return c(arrayOfString[7]); 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            try {
              if (M.contains(paramString))
                return d(arrayOfString[6]); 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            return r;
          } 
          return c(arrayOfString[7]);
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return c(arrayOfString[7]);
  }
  
  public static Vec3i b(String paramString) {
    return eh.values()[Integer.parseInt(paramString)].a();
  }
  
  public static Vec3i c(String paramString) {
    return by.values()[Integer.parseInt(paramString)].a();
  }
  
  public static Vec3i d(String paramString) {
    return g5.values()[Integer.parseInt(paramString)].a();
  }
  
  protected void a(BufferBuilder paramBufferBuilder, String paramString, GeoBone paramGeoBone) {
    try {
      if (this.j.field_70170_p instanceof gj)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    String[] arrayOfString = e4.a(this.j);
    try {
      if (arrayOfString.length < 8)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    String str = paramString;
    byte b = -1;
    try {
      switch (str.hashCode()) {
        case 3105718:
          if (str.equals("earL"))
            b = 0; 
          break;
        case 3105724:
          if (str.equals("earR"))
            b = 1; 
          break;
        case 3194850:
          if (str.equals("hair"))
            b = 2; 
          break;
        case 3029410:
          if (str.equals("body"))
            b = 3; 
          break;
        case 2364452:
          if (str.equals("LegR"))
            b = 4; 
          break;
        case 93921650:
          if (str.equals("boobR"))
            b = 5; 
          break;
        case -1383396097:
          if (str.equals("boobR1"))
            b = 6; 
          break;
        case -1383396096:
          if (str.equals("boobR2"))
            b = 7; 
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      switch (b) {
        case 0:
          a(paramGeoBone, arrayOfString[0], arrayOfString[1], arrayOfString[3]);
          break;
        case 1:
          a(paramGeoBone, arrayOfString[0], arrayOfString[2], arrayOfString[4]);
          break;
        case 2:
          a(paramGeoBone, arrayOfString[5]);
          break;
        case 3:
          paramGeoBone.setPivotY(-0.15F);
          a(this.j, paramGeoBone);
          break;
        case 4:
          a(this.u, paramGeoBone, 25.0F, 25.0F);
          break;
        case 5:
          a(this.u, paramGeoBone, 30.0F, 30.0F);
          break;
        case 6:
          a(this.u, paramGeoBone, 10.0F, 15.0F);
          break;
        case 7:
          a(this.u, paramGeoBone, 5.0F, 3.0F);
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramString.contains("crown"))
        a(this.j, paramGeoBone, arrayOfString[9]); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public static void a(em paramem, GeoBone paramGeoBone, String paramString) {
    try {
      if (paramem.h()) {
        paramGeoBone.setHidden(true);
      } else if (paramem instanceof e3) {
        int i = Integer.parseInt(paramString);
        try {
        
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        paramGeoBone.setHidden((i == 0));
      } else {
        try {
          if (paramem instanceof eq)
            paramGeoBone.setHidden(((ItemStack)paramem.func_184212_Q().func_187225_a(e2.X)).func_190926_b()); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public static void a(boolean paramBoolean, GeoBone paramGeoBone, float paramFloat1, float paramFloat2) {
    try {
      if (y.func_147113_T())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!paramBoolean)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    paramGeoBone.setRotationX(paramGeoBone.getRotationX() + gc.c(be.b(x, -paramFloat1, paramFloat1)));
    paramGeoBone.setRotationZ(paramGeoBone.getRotationZ() + gc.c(be.b(N, -paramFloat2, paramFloat2)));
  }
  
  public static void a(em paramem, GeoBone paramGeoBone) {
    try {
      if (B == -420.69F)
        try {
          if (paramem.y() == fp.SHOULDER_IDLE) {
            float f = -(y.func_175598_ae()).field_78732_j;
            try {
              paramGeoBone.setPivotY(8.0F);
              if (y.func_147113_T())
                return; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            paramGeoBone.setRotationX(paramGeoBone.getRotationX() + gc.c(f));
            return;
          } 
          return;
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public static void a(GeoBone paramGeoBone, String paramString) {
    int i = Integer.parseInt(paramString);
    a(paramGeoBone, i);
  }
  
  static HashSet<Integer> b(int paramInt, String paramString) {
    int i = Integer.parseInt(paramString);
    int j = paramInt - 1;
    ArrayList<HashSet<Integer>> arrayList = a(j);
    while (i >= arrayList.size())
      i -= arrayList.size(); 
    return arrayList.get(i);
  }
  
  static ArrayList<HashSet<Integer>> a(int paramInt) {
    ArrayList<HashSet<Integer>> arrayList = new ArrayList();
    a(0, new HashSet<>(), paramInt, arrayList);
    return arrayList;
  }
  
  static void a(int paramInt1, HashSet<Integer> paramHashSet, int paramInt2, ArrayList<HashSet<Integer>> paramArrayList) {
    try {
      if (paramInt1 > paramInt2) {
        paramArrayList.add(paramHashSet);
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    HashSet<Integer> hashSet = new HashSet<>(paramHashSet);
    a(paramInt1 + 1, paramHashSet, paramInt2, paramArrayList);
    hashSet.add(Integer.valueOf(paramInt1));
    a(paramInt1 + 1, hashSet, paramInt2, paramArrayList);
  }
  
  static HashSet<Integer> a(int paramInt, String paramString) {
    HashSet<Integer> hashSet = new HashSet();
    int i = Integer.parseInt(paramString);
    i = (int)(0.01F * i * i);
    int j = Math.round(i / 100.0F * paramInt);
    Random random = new Random(i);
    for (byte b = 0; b < j; b++) {
      int k = random.nextInt(paramInt);
      try {
        if (!hashSet.contains(Integer.valueOf(k))) {
          hashSet.add(Integer.valueOf(k));
        } else {
          b--;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    } 
    return hashSet;
  }
  
  static void a(GeoBone paramGeoBone, String paramString1, String paramString2, String paramString3) {
    GeoBone geoBone1 = a(paramGeoBone, Integer.parseInt(paramString1));
    GeoBone geoBone2 = a(geoBone1, Integer.parseInt(paramString2));
    List list = geoBone2.childBones;
    int i = list.size();
    HashSet<Integer> hashSet = b(i, paramString3);
    geoBone2.childBones.forEach(paramGeoBone -> paramGeoBone.setHidden(true));
    hashSet.forEach(paramInteger -> b(paramGeoBone, paramInteger.intValue()));
  }
  
  protected Vec3i a(Vec3i paramVec3i) {
    try {
      if (!this.u)
        try {
          if (!this.F)
            return paramVec3i; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f = be.b(this.z, 2.0F, 15.0F) / 15.0F;
    return new Vec3i((paramVec3i.func_177958_n() * f), (paramVec3i.func_177956_o() * f), (paramVec3i.func_177952_p() * f));
  }
  
  protected ItemStack a(@Nullable ItemStack paramItemStack) {
    fp fp = this.j.y();
    try {
      if (fp != fp.RUN)
        try {
          return (fp != fp.CATCH) ? paramItemStack : (ItemStack)this.j.func_184212_Q().func_187225_a(e3.a0);
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (ItemStack)this.j.func_184212_Q().func_187225_a(e3.a0);
  }
  
  public HashSet<String> a() {
    return new b();
  }
  
  protected float a() {
    try {
      if (this.j.y() == fp.CATCH)
        return 0.5F; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return 1.0F;
  }
  
  protected Vec3d a(ItemStack paramItemStack) {
    try {
      if (paramItemStack == null)
        return Vec3d.field_186680_a; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!(paramItemStack.func_77973_b() instanceof net.minecraft.item.ItemBlock))
        try {
          return (paramItemStack.func_77976_d() != 1) ? new Vec3d(180.0D, 0.0D, 0.0D) : super.a(paramItemStack);
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return super.a(paramItemStack);
  }
  
  public void a(BufferBuilder paramBufferBuilder, GeoCube paramGeoCube, GeoBone paramGeoBone, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, double paramDouble) {
    try {
      if (this.u)
        try {
          if (!C.contains(paramGeoBone.getName()))
            return; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (this.p.contains(paramGeoBone.getName()))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.q = paramGeoBone;
    super.a(paramBufferBuilder, paramGeoCube, paramGeoBone, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramDouble);
  }
  
  private static Exception a(Exception paramException) {
    return paramException;
  }
  
  class b extends HashSet<String> {
    b() {
      add("boobs");
      add("booty");
      add("vagina");
      add("fuckhole");
      add("preggy");
      add("LegL");
      add("LegR");
      add("cheekR");
      add("cheekL");
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\dy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */