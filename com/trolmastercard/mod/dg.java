package com.trolmastercard.sexmod;

import java.util.HashSet;
import java.util.UUID;
import javax.annotation.Nullable;
import javax.vecmath.Vector4f;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3i;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class dg extends d9 {
  eq B = null;
  
  boolean C = false;
  
  boolean E = false;
  
  boolean D = false;
  
  public dg(RenderManager paramRenderManager, AnimatedGeoModel paramAnimatedGeoModel) {
    super(paramRenderManager, paramAnimatedGeoModel);
  }
  
  protected Vec3i a(String paramString) {
    String[] arrayOfString = e4.a((em)this.j);
    try {
      if (arrayOfString.length < 8)
        return z; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramString.contains("band"))
        return dy.w; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!paramString.contains("eyeColor")) {
        try {
          if (paramString.contains("eyeColor2"))
            return dy.b(arrayOfString[8]); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } else {
        return dy.b(arrayOfString[8]);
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
                return dy.d(arrayOfString[6]); 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            try {
              if (dy.D.contains(paramString))
                return dy.c(arrayOfString[7]); 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            try {
              if (dy.M.contains(paramString))
                return dy.d(arrayOfString[6]); 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            return z;
          } 
          return dy.c(arrayOfString[7]);
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return dy.c(arrayOfString[7]);
  }
  
  protected Vector4f a(String paramString, float paramFloat1, float paramFloat2, float paramFloat3) {
    if (paramString.startsWith("crown")) {
      int i;
      float f2;
      float f3;
      float f4;
      ItemStack itemStack = (ItemStack)this.j.func_184212_Q().func_187225_a(e2.X);
      try {
        if (itemStack.func_190926_b())
          return super.a(paramString, paramFloat1, paramFloat2, paramFloat3); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      ItemArmor itemArmor = (ItemArmor)itemStack.func_77973_b();
      ItemArmor.ArmorMaterial armorMaterial = itemArmor.func_82812_d();
      float f1 = 0.0F;
      switch (b.a[armorMaterial.ordinal()]) {
        case 1:
          f1 = 1.0F;
          break;
        case 2:
        case 3:
          f1 = 2.0F;
          break;
        case 4:
          f1 = 4.0F;
          i = itemArmor.func_82814_b(itemStack);
          f2 = (i >> 16 & 0xFF) / 255.0F;
          f3 = (i >> 8 & 0xFF) / 255.0F;
          f4 = (i & 0xFF) / 255.0F;
          paramFloat1 = f2;
          paramFloat2 = f3;
          paramFloat3 = f4;
          break;
      } 
      return new Vector4f(paramFloat1, paramFloat2, paramFloat3, 72.0F * f1 / 4096.0F);
    } 
    return super.a(paramString, paramFloat1, paramFloat2, paramFloat3);
  }
  
  protected boolean c(String paramString) {
    try {
      if (paramString.startsWith("crown"))
        return true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return super.c(paramString);
  }
  
  public HashSet<String> a() {
    return new a();
  }
  
  protected void a(String paramString, GeoBone paramGeoBone) {
    String[] arrayOfString = e4.a((em)this.j);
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
          dy.a(paramGeoBone, arrayOfString[0], arrayOfString[1], arrayOfString[3]);
          break;
        case 1:
          dy.a(paramGeoBone, arrayOfString[0], arrayOfString[2], arrayOfString[4]);
          break;
        case 2:
          dy.a(paramGeoBone, arrayOfString[5]);
          break;
        case 3:
          paramGeoBone.setPivotY(-0.15F);
          dy.a((em)this.j, paramGeoBone);
          break;
        case 4:
          dy.a(this.C, paramGeoBone, 25.0F, 25.0F);
          break;
        case 5:
          dy.a(this.C, paramGeoBone, 30.0F, 30.0F);
          break;
        case 6:
          dy.a(this.C, paramGeoBone, 10.0F, 15.0F);
          break;
        case 7:
          dy.a(this.C, paramGeoBone, 5.0F, 3.0F);
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramString.contains("crown"))
        dy.a((em)this.j, paramGeoBone, arrayOfString[9]); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public void a(em paramem, double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat1, float paramFloat2) {
    // Byte code:
    //   0: aload_0
    //   1: getstatic com/trolmastercard/sexmod/dg.v : Z
    //   4: putfield D : Z
    //   7: aload_0
    //   8: aload_1
    //   9: checkcast com/trolmastercard/sexmod/eq
    //   12: putfield B : Lcom/trolmastercard/sexmod/eq;
    //   15: aload_0
    //   16: ldc -420.69
    //   18: fload #8
    //   20: fcmpl
    //   21: ifne -> 49
    //   24: aload_1
    //   25: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   28: getstatic com/trolmastercard/sexmod/fp.SHOULDER_IDLE : Lcom/trolmastercard/sexmod/fp;
    //   31: if_acmpne -> 49
    //   34: goto -> 41
    //   37: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   40: athrow
    //   41: iconst_1
    //   42: goto -> 50
    //   45: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   48: athrow
    //   49: iconst_0
    //   50: putfield C : Z
    //   53: aload_0
    //   54: ldc -420.69
    //   56: fload #8
    //   58: fcmpl
    //   59: ifne -> 87
    //   62: aload_1
    //   63: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   66: getstatic com/trolmastercard/sexmod/fp.PICK_UP : Lcom/trolmastercard/sexmod/fp;
    //   69: if_acmpne -> 87
    //   72: goto -> 79
    //   75: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   78: athrow
    //   79: iconst_1
    //   80: goto -> 88
    //   83: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   86: athrow
    //   87: iconst_0
    //   88: putfield E : Z
    //   91: aload_0
    //   92: fload #9
    //   94: putfield y : F
    //   97: fload #8
    //   99: putstatic com/trolmastercard/sexmod/dy.B : F
    //   102: aload_1
    //   103: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   106: astore #10
    //   108: aload_0
    //   109: getfield B : Lcom/trolmastercard/sexmod/eq;
    //   112: invokevirtual e : ()Ljava/util/UUID;
    //   115: astore #11
    //   117: aload_1
    //   118: invokevirtual h : ()Z
    //   121: ifeq -> 161
    //   124: aload_1
    //   125: getfield field_70170_p : Lnet/minecraft/world/World;
    //   128: aload_1
    //   129: aload #11
    //   131: dload_2
    //   132: dload #4
    //   134: dload #6
    //   136: invokestatic a : (Lnet/minecraft/world/World;Lcom/trolmastercard/sexmod/em;Ljava/util/UUID;DDD)Lnet/minecraft/util/math/Vec3d;
    //   139: astore #12
    //   141: aload #12
    //   143: getfield field_72450_a : D
    //   146: dstore_2
    //   147: aload #12
    //   149: getfield field_72448_b : D
    //   152: dstore #4
    //   154: aload #12
    //   156: getfield field_72449_c : D
    //   159: dstore #6
    //   161: aload #10
    //   163: getstatic com/trolmastercard/sexmod/fp.THROWN : Lcom/trolmastercard/sexmod/fp;
    //   166: if_acmpeq -> 184
    //   169: aload #10
    //   171: getstatic com/trolmastercard/sexmod/fp.START_THROWING : Lcom/trolmastercard/sexmod/fp;
    //   174: if_acmpne -> 265
    //   177: goto -> 184
    //   180: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   183: athrow
    //   184: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   187: getfield field_71474_y : Lnet/minecraft/client/settings/GameSettings;
    //   190: getfield field_74320_O : I
    //   193: ifne -> 237
    //   196: goto -> 203
    //   199: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   202: athrow
    //   203: fload #8
    //   205: ldc -420.69
    //   207: fcmpl
    //   208: ifne -> 237
    //   211: goto -> 218
    //   214: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   217: athrow
    //   218: aload_1
    //   219: invokevirtual h : ()Z
    //   222: ifne -> 237
    //   225: goto -> 232
    //   228: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   231: athrow
    //   232: return
    //   233: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   236: athrow
    //   237: aload_1
    //   238: invokevirtual h : ()Z
    //   241: ifne -> 265
    //   244: aload_1
    //   245: invokevirtual I : ()Ljava/lang/Float;
    //   248: invokevirtual floatValue : ()F
    //   251: fstore #12
    //   253: aload_1
    //   254: fload #12
    //   256: putfield field_70760_ar : F
    //   259: aload_1
    //   260: fload #12
    //   262: putfield field_70761_aq : F
    //   265: aload_1
    //   266: aload #10
    //   268: invokestatic a : (Lcom/trolmastercard/sexmod/em;Lcom/trolmastercard/sexmod/fp;)Z
    //   271: ifeq -> 682
    //   274: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   277: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   280: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   283: aload #11
    //   285: invokevirtual equals : (Ljava/lang/Object;)Z
    //   288: ifeq -> 466
    //   291: goto -> 298
    //   294: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   297: athrow
    //   298: ldc -420.69
    //   300: fload #8
    //   302: fcmpl
    //   303: ifeq -> 318
    //   306: goto -> 313
    //   309: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   312: athrow
    //   313: return
    //   314: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   317: athrow
    //   318: aload_1
    //   319: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   322: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   325: getfield field_70177_z : F
    //   328: ldc 180.0
    //   330: fadd
    //   331: putfield field_70761_aq : F
    //   334: aload_1
    //   335: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   338: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   341: getfield field_70177_z : F
    //   344: ldc 180.0
    //   346: fadd
    //   347: putfield field_70760_ar : F
    //   350: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   353: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   356: invokevirtual func_70040_Z : ()Lnet/minecraft/util/math/Vec3d;
    //   359: astore #12
    //   361: invokestatic func_179094_E : ()V
    //   364: aload #12
    //   366: getfield field_72450_a : D
    //   369: aload #12
    //   371: getfield field_72448_b : D
    //   374: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   377: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   380: invokevirtual func_70047_e : ()F
    //   383: f2d
    //   384: dadd
    //   385: aload #12
    //   387: getfield field_72449_c : D
    //   390: invokestatic func_179137_b : (DDD)V
    //   393: new net/minecraft/util/math/Vec3d
    //   396: dup
    //   397: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   400: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   403: getfield field_70125_A : F
    //   406: invokestatic abs : (F)F
    //   409: fneg
    //   410: f2d
    //   411: dconst_0
    //   412: dconst_0
    //   413: invokespecial <init> : (DDD)V
    //   416: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   419: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   422: getfield field_70177_z : F
    //   425: invokestatic b : (Lnet/minecraft/util/math/Vec3d;F)Lnet/minecraft/util/math/Vec3d;
    //   428: astore #13
    //   430: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   433: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   436: getfield field_70125_A : F
    //   439: aload #13
    //   441: getfield field_72450_a : D
    //   444: d2f
    //   445: fconst_0
    //   446: aload #13
    //   448: getfield field_72449_c : D
    //   451: d2f
    //   452: invokestatic func_179114_b : (FFFF)V
    //   455: dconst_0
    //   456: dstore_2
    //   457: dconst_0
    //   458: dstore #4
    //   460: dconst_0
    //   461: dstore #6
    //   463: goto -> 1018
    //   466: aload_0
    //   467: getfield B : Lcom/trolmastercard/sexmod/eq;
    //   470: invokevirtual m : ()Ljava/util/UUID;
    //   473: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   476: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   479: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   482: invokevirtual equals : (Ljava/lang/Object;)Z
    //   485: ifne -> 1018
    //   488: aload_1
    //   489: invokevirtual h : ()Z
    //   492: ifeq -> 538
    //   495: goto -> 502
    //   498: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   501: athrow
    //   502: aload #11
    //   504: ifnull -> 538
    //   507: goto -> 514
    //   510: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   513: athrow
    //   514: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   517: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   520: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   523: aload #11
    //   525: invokevirtual equals : (Ljava/lang/Object;)Z
    //   528: ifeq -> 644
    //   531: goto -> 538
    //   534: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   537: athrow
    //   538: aload #11
    //   540: ifnull -> 618
    //   543: goto -> 550
    //   546: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   549: athrow
    //   550: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   553: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   556: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   559: aload #11
    //   561: invokevirtual equals : (Ljava/lang/Object;)Z
    //   564: ifne -> 618
    //   567: goto -> 574
    //   570: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   573: athrow
    //   574: aload_1
    //   575: getfield field_70170_p : Lnet/minecraft/world/World;
    //   578: aload #11
    //   580: invokevirtual func_152378_a : (Ljava/util/UUID;)Lnet/minecraft/entity/player/EntityPlayer;
    //   583: astore #12
    //   585: aload #12
    //   587: ifnull -> 615
    //   590: aload_1
    //   591: aload #12
    //   593: getfield field_70177_z : F
    //   596: putfield field_70761_aq : F
    //   599: aload_1
    //   600: aload #12
    //   602: getfield field_70177_z : F
    //   605: putfield field_70760_ar : F
    //   608: goto -> 615
    //   611: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   614: athrow
    //   615: goto -> 644
    //   618: aload_1
    //   619: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   622: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   625: getfield field_70177_z : F
    //   628: putfield field_70761_aq : F
    //   631: aload_1
    //   632: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   635: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   638: getfield field_70177_z : F
    //   641: putfield field_70760_ar : F
    //   644: aload_1
    //   645: aload_0
    //   646: getfield B : Lcom/trolmastercard/sexmod/eq;
    //   649: invokevirtual e : ()Ljava/util/UUID;
    //   652: fload #9
    //   654: invokestatic a : (Lcom/trolmastercard/sexmod/em;Ljava/util/UUID;F)Lnet/minecraft/util/math/Vec3d;
    //   657: astore #12
    //   659: aload #12
    //   661: getfield field_72450_a : D
    //   664: dstore_2
    //   665: aload #12
    //   667: getfield field_72448_b : D
    //   670: dstore #4
    //   672: aload #12
    //   674: getfield field_72449_c : D
    //   677: dstore #6
    //   679: goto -> 1018
    //   682: aload_0
    //   683: getfield C : Z
    //   686: ifeq -> 810
    //   689: fload #9
    //   691: invokestatic a : (F)V
    //   694: new net/minecraft/util/math/Vec3d
    //   697: dup
    //   698: ldc -0.1
    //   700: ldc 0.2
    //   702: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   705: getfield field_71474_y : Lnet/minecraft/client/settings/GameSettings;
    //   708: getfield field_74334_X : F
    //   711: ldc 110.0
    //   713: fdiv
    //   714: invokestatic a : (FFF)F
    //   717: f2d
    //   718: dconst_0
    //   719: dconst_0
    //   720: invokespecial <init> : (DDD)V
    //   723: astore #12
    //   725: aload #12
    //   727: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   730: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   733: getfield field_70177_z : F
    //   736: invokestatic b : (Lnet/minecraft/util/math/Vec3d;F)Lnet/minecraft/util/math/Vec3d;
    //   739: astore #12
    //   741: aload #12
    //   743: getfield field_72450_a : D
    //   746: dstore_2
    //   747: aload #12
    //   749: getfield field_72448_b : D
    //   752: dstore #4
    //   754: aload #12
    //   756: getfield field_72449_c : D
    //   759: dstore #6
    //   761: aload_1
    //   762: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   765: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   768: getfield field_70177_z : F
    //   771: putfield field_70761_aq : F
    //   774: aload_1
    //   775: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   778: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   781: getfield field_70126_B : F
    //   784: putfield field_70760_ar : F
    //   787: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   790: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   793: invokevirtual func_70093_af : ()Z
    //   796: ifeq -> 807
    //   799: dload #4
    //   801: ldc2_w 0.075
    //   804: dsub
    //   805: dstore #4
    //   807: goto -> 1018
    //   810: aload #10
    //   812: getstatic com/trolmastercard/sexmod/fp.SHOULDER_IDLE : Lcom/trolmastercard/sexmod/fp;
    //   815: if_acmpne -> 957
    //   818: aload #11
    //   820: ifnonnull -> 835
    //   823: goto -> 830
    //   826: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   829: athrow
    //   830: return
    //   831: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   834: athrow
    //   835: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   838: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   841: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   844: aload #11
    //   846: invokevirtual equals : (Ljava/lang/Object;)Z
    //   849: ifeq -> 876
    //   852: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   855: getfield field_71474_y : Lnet/minecraft/client/settings/GameSettings;
    //   858: getfield field_74320_O : I
    //   861: ifne -> 876
    //   864: goto -> 871
    //   867: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   870: athrow
    //   871: return
    //   872: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   875: athrow
    //   876: aload_1
    //   877: getfield field_70170_p : Lnet/minecraft/world/World;
    //   880: aload #11
    //   882: invokevirtual func_152378_a : (Ljava/util/UUID;)Lnet/minecraft/entity/player/EntityPlayer;
    //   885: astore #12
    //   887: aload #12
    //   889: ifnonnull -> 897
    //   892: return
    //   893: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   896: athrow
    //   897: aload #12
    //   899: fload #9
    //   901: invokestatic a : (Lnet/minecraft/entity/player/EntityPlayer;F)Ljavax/vecmath/Vector4f;
    //   904: astore #13
    //   906: aload #13
    //   908: getfield x : F
    //   911: f2d
    //   912: dstore_2
    //   913: aload #13
    //   915: getfield y : F
    //   918: f2d
    //   919: dstore #4
    //   921: aload #13
    //   923: getfield z : F
    //   926: f2d
    //   927: dstore #6
    //   929: aload_1
    //   930: aload #13
    //   932: getfield w : F
    //   935: putfield field_70761_aq : F
    //   938: aload #12
    //   940: invokevirtual func_70093_af : ()Z
    //   943: ifeq -> 954
    //   946: dload #4
    //   948: ldc2_w 0.32
    //   951: dsub
    //   952: dstore #4
    //   954: goto -> 1018
    //   957: aload #10
    //   959: getstatic com/trolmastercard/sexmod/fp.PICK_UP : Lcom/trolmastercard/sexmod/fp;
    //   962: if_acmpne -> 1018
    //   965: aload #11
    //   967: ifnull -> 1018
    //   970: goto -> 977
    //   973: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   976: athrow
    //   977: aload_1
    //   978: getfield field_70170_p : Lnet/minecraft/world/World;
    //   981: aload #11
    //   983: invokevirtual func_152378_a : (Ljava/util/UUID;)Lnet/minecraft/entity/player/EntityPlayer;
    //   986: astore #12
    //   988: aload #12
    //   990: ifnull -> 1018
    //   993: aload_1
    //   994: aload #12
    //   996: getfield field_70758_at : F
    //   999: putfield field_70760_ar : F
    //   1002: aload_1
    //   1003: aload #12
    //   1005: getfield field_70759_as : F
    //   1008: putfield field_70761_aq : F
    //   1011: goto -> 1018
    //   1014: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   1017: athrow
    //   1018: aload_0
    //   1019: aload_1
    //   1020: dload_2
    //   1021: dload #4
    //   1023: dload #6
    //   1025: fload #8
    //   1027: fload #9
    //   1029: invokespecial a : (Lcom/trolmastercard/sexmod/em;DDDFF)V
    //   1032: aload_1
    //   1033: aload #10
    //   1035: invokestatic a : (Lcom/trolmastercard/sexmod/em;Lcom/trolmastercard/sexmod/fp;)Z
    //   1038: ifeq -> 1094
    //   1041: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   1044: getfield field_71474_y : Lnet/minecraft/client/settings/GameSettings;
    //   1047: getfield field_74320_O : I
    //   1050: ifne -> 1094
    //   1053: goto -> 1060
    //   1056: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   1059: athrow
    //   1060: getstatic com/trolmastercard/sexmod/dg.i : Lnet/minecraft/client/Minecraft;
    //   1063: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   1066: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   1069: aload #11
    //   1071: invokevirtual equals : (Ljava/lang/Object;)Z
    //   1074: ifeq -> 1094
    //   1077: goto -> 1084
    //   1080: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   1083: athrow
    //   1084: invokestatic func_179121_F : ()V
    //   1087: goto -> 1094
    //   1090: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   1093: athrow
    //   1094: return
    // Exception table:
    //   from	to	target	type
    //   0	34	37	java/lang/RuntimeException
    //   24	45	45	java/lang/RuntimeException
    //   50	72	75	java/lang/RuntimeException
    //   62	83	83	java/lang/RuntimeException
    //   161	177	180	java/lang/RuntimeException
    //   169	196	199	java/lang/RuntimeException
    //   184	211	214	java/lang/RuntimeException
    //   203	225	228	java/lang/RuntimeException
    //   218	233	233	java/lang/RuntimeException
    //   265	291	294	java/lang/RuntimeException
    //   274	306	309	java/lang/RuntimeException
    //   298	314	314	java/lang/RuntimeException
    //   466	495	498	java/lang/RuntimeException
    //   488	507	510	java/lang/RuntimeException
    //   502	531	534	java/lang/RuntimeException
    //   514	543	546	java/lang/RuntimeException
    //   538	567	570	java/lang/RuntimeException
    //   585	608	611	java/lang/RuntimeException
    //   810	823	826	java/lang/RuntimeException
    //   818	831	831	java/lang/RuntimeException
    //   835	864	867	java/lang/RuntimeException
    //   852	872	872	java/lang/RuntimeException
    //   887	893	893	java/lang/RuntimeException
    //   957	970	973	java/lang/RuntimeException
    //   988	1011	1014	java/lang/RuntimeException
    //   1018	1053	1056	java/lang/RuntimeException
    //   1041	1077	1080	java/lang/RuntimeException
    //   1060	1087	1090	java/lang/RuntimeException
  }
  
  protected void b(Tessellator paramTessellator, BufferBuilder paramBufferBuilder, em paramem, f7 paramf7, float paramFloat) {
    a(paramTessellator, paramBufferBuilder, paramem, paramf7, paramFloat);
  }
  
  @Nullable
  protected f7 e(em paramem) {
    try {
      if (!this.D)
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!(paramem instanceof eq))
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    eq eq1 = (eq)paramem;
    UUID uUID = eq1.m();
    EntityPlayerSP entityPlayerSP = i.field_71439_g;
    try {
      if (uUID != null) {
        try {
          if (i.field_71474_y.field_74320_O == 0)
            try {
              if (entityPlayerSP.getPersistentID().equals(uUID))
                return null; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            }  
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } else {
        return null;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = eq1.k();
    try {
      if (entityPlayer == null)
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ItemStack itemStack = (ItemStack)eq1.func_184212_Q().func_187225_a(e2.T);
    try {
      if (itemStack.func_190926_b())
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!(itemStack.func_77973_b() instanceof ItemArmor))
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ItemArmor itemArmor = (ItemArmor)itemStack.func_77973_b();
    try {
      switch (b.a[itemArmor.func_82812_d().ordinal()]) {
        default:
          return new f7(23.0F, 100.0F, 93.0F);
        case 1:
          return new f7(99.0F, 98.0F, 14.0F);
        case 2:
        case 3:
          return new f7(85.0F, 85.0F, 85.0F);
        case 4:
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    int i = itemArmor.func_82814_b(itemStack);
    float f1 = (i >> 16 & 0xFF);
    float f2 = (i >> 8 & 0xFF);
    float f3 = (i & 0xFF);
    return new f7(f1, f2, f3);
  }
  
  protected void c() {
    GlStateManager.func_179137_b(0.0D, -0.77D, -0.05D);
    GlStateManager.func_179139_a(0.5D, 0.5D, 0.5D);
  }
  
  protected void a(boolean paramBoolean, ItemStack paramItemStack) {
    try {
      super.a(paramBoolean, paramItemStack);
      if (paramItemStack.func_77973_b().func_77661_b(paramItemStack) == EnumAction.BOW) {
        try {
          if (paramBoolean) {
            GlStateManager.func_179109_b(0.1F, 0.0F, 0.0F);
            GlStateManager.func_179114_b(90.0F, 1.0F, 0.0F, 0.0F);
          } else {
            GlStateManager.func_179114_b(170.0F, 1.0F, 0.0F, 0.0F);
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
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    GlStateManager.func_179114_b(paramBoolean ? 70.0F : 180.0F, 1.0F, 0.0F, 0.0F);
    GlStateManager.func_179137_b(0.0D, 0.05D, -0.03D);
  }
  
  protected void a(boolean paramBoolean) {}
  
  protected void a(boolean paramBoolean1, boolean paramBoolean2) {
    try {
      super.a(paramBoolean1, paramBoolean2);
      if (paramBoolean1) {
        try {
          if (paramBoolean2) {
            GlStateManager.func_179137_b(0.0D, 0.2D, -0.25D);
            GlStateManager.func_179114_b(85.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.func_179114_b(38.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.func_179114_b(90.0F, 0.0F, 0.0F, 1.0F);
          } else {
            GlStateManager.func_179114_b(90.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.func_179137_b(0.0D, -0.265D, -0.04D);
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } else {
        try {
          if (paramBoolean2) {
            GlStateManager.func_179114_b(0.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.func_179114_b(150.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.func_179114_b(0.0F, 0.0F, 0.0F, 1.0F);
            GlStateManager.func_179137_b(0.0D, -0.33D, -0.1D);
          } else {
            GlStateManager.func_179137_b(-0.02D, -0.05D, -0.05D);
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
  
  class a extends HashSet<String> {
    a() {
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


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\dg.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */