package com.trolmastercard.sexmod;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.opengl.GL11;
import software.bernie.geckolib3.geo.render.built.GeoCube;
import software.bernie.geckolib3.renderers.geo.GeoItemRenderer;

public class dd extends GeoItemRenderer<aj> {
  static final Vec3d a = new Vec3d(0.0D, 1.0D, 0.0D);
  
  public dd() {
    super(new a2());
  }
  
  public void a(aj paramaj, ItemStack paramItemStack) {
    try {
      if (ad.b[0] == 0.0F)
        GL11.glDisable(2896); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    super.render(paramaj, paramItemStack);
    GL11.glEnable(2896);
  }
  
  public void renderCube(BufferBuilder paramBufferBuilder, GeoCube paramGeoCube, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4) {
    // Byte code:
    //   0: getstatic com/trolmastercard/sexmod/dd.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   3: aload_2
    //   4: invokevirtual moveToPivot : (Lsoftware/bernie/geckolib3/geo/render/built/GeoCube;)V
    //   7: getstatic com/trolmastercard/sexmod/dd.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   10: aload_2
    //   11: invokevirtual rotate : (Lsoftware/bernie/geckolib3/geo/render/built/GeoCube;)V
    //   14: getstatic com/trolmastercard/sexmod/dd.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   17: aload_2
    //   18: invokevirtual moveBackFromPivot : (Lsoftware/bernie/geckolib3/geo/render/built/GeoCube;)V
    //   21: aload_2
    //   22: getfield quads : [Lsoftware/bernie/geckolib3/geo/render/built/GeoQuad;
    //   25: astore #7
    //   27: aload #7
    //   29: arraylength
    //   30: istore #8
    //   32: iconst_0
    //   33: istore #9
    //   35: iload #9
    //   37: iload #8
    //   39: if_icmpge -> 533
    //   42: aload #7
    //   44: iload #9
    //   46: aaload
    //   47: astore #10
    //   49: aload #10
    //   51: ifnonnull -> 61
    //   54: goto -> 527
    //   57: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   60: athrow
    //   61: new javax/vecmath/Vector3f
    //   64: dup
    //   65: aload #10
    //   67: getfield normal : Lnet/minecraft/util/math/Vec3i;
    //   70: invokevirtual func_177958_n : ()I
    //   73: i2f
    //   74: aload #10
    //   76: getfield normal : Lnet/minecraft/util/math/Vec3i;
    //   79: invokevirtual func_177956_o : ()I
    //   82: i2f
    //   83: aload #10
    //   85: getfield normal : Lnet/minecraft/util/math/Vec3i;
    //   88: invokevirtual func_177952_p : ()I
    //   91: i2f
    //   92: invokespecial <init> : (FFF)V
    //   95: astore #11
    //   97: getstatic com/trolmastercard/sexmod/dd.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   100: invokevirtual getNormalMatrix : ()Ljavax/vecmath/Matrix3f;
    //   103: aload #11
    //   105: invokevirtual transform : (Ljavax/vecmath/Tuple3f;)V
    //   108: aload_2
    //   109: getfield size : Ljavax/vecmath/Vector3f;
    //   112: getfield y : F
    //   115: fconst_0
    //   116: fcmpl
    //   117: ifeq -> 139
    //   120: aload_2
    //   121: getfield size : Ljavax/vecmath/Vector3f;
    //   124: getfield z : F
    //   127: fconst_0
    //   128: fcmpl
    //   129: ifne -> 175
    //   132: goto -> 139
    //   135: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   138: athrow
    //   139: aload #11
    //   141: invokevirtual getX : ()F
    //   144: fconst_0
    //   145: fcmpg
    //   146: ifge -> 175
    //   149: goto -> 156
    //   152: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   155: athrow
    //   156: aload #11
    //   158: dup
    //   159: getfield x : F
    //   162: ldc -1.0
    //   164: fmul
    //   165: putfield x : F
    //   168: goto -> 175
    //   171: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   174: athrow
    //   175: aload_2
    //   176: getfield size : Ljavax/vecmath/Vector3f;
    //   179: getfield x : F
    //   182: fconst_0
    //   183: fcmpl
    //   184: ifeq -> 206
    //   187: aload_2
    //   188: getfield size : Ljavax/vecmath/Vector3f;
    //   191: getfield z : F
    //   194: fconst_0
    //   195: fcmpl
    //   196: ifne -> 242
    //   199: goto -> 206
    //   202: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   205: athrow
    //   206: aload #11
    //   208: invokevirtual getY : ()F
    //   211: fconst_0
    //   212: fcmpg
    //   213: ifge -> 242
    //   216: goto -> 223
    //   219: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   222: athrow
    //   223: aload #11
    //   225: dup
    //   226: getfield y : F
    //   229: ldc -1.0
    //   231: fmul
    //   232: putfield y : F
    //   235: goto -> 242
    //   238: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   241: athrow
    //   242: aload_2
    //   243: getfield size : Ljavax/vecmath/Vector3f;
    //   246: getfield x : F
    //   249: fconst_0
    //   250: fcmpl
    //   251: ifeq -> 273
    //   254: aload_2
    //   255: getfield size : Ljavax/vecmath/Vector3f;
    //   258: getfield y : F
    //   261: fconst_0
    //   262: fcmpl
    //   263: ifne -> 309
    //   266: goto -> 273
    //   269: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   272: athrow
    //   273: aload #11
    //   275: invokevirtual getZ : ()F
    //   278: fconst_0
    //   279: fcmpg
    //   280: ifge -> 309
    //   283: goto -> 290
    //   286: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   289: athrow
    //   290: aload #11
    //   292: dup
    //   293: getfield z : F
    //   296: ldc -1.0
    //   298: fmul
    //   299: putfield z : F
    //   302: goto -> 309
    //   305: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   308: athrow
    //   309: getstatic com/trolmastercard/sexmod/ad.b : [F
    //   312: iconst_0
    //   313: faload
    //   314: fconst_0
    //   315: fcmpl
    //   316: ifne -> 349
    //   319: new net/minecraft/util/math/Vec3d
    //   322: dup
    //   323: fload_3
    //   324: f2d
    //   325: fload #4
    //   327: f2d
    //   328: fload #5
    //   330: f2d
    //   331: invokespecial <init> : (DDD)V
    //   334: aload #11
    //   336: getstatic com/trolmastercard/sexmod/dd.a : Lnet/minecraft/util/math/Vec3d;
    //   339: invokestatic a : (Lnet/minecraft/util/math/Vec3d;Ljavax/vecmath/Vector3f;Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;
    //   342: goto -> 364
    //   345: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   348: athrow
    //   349: new net/minecraft/util/math/Vec3d
    //   352: dup
    //   353: fload_3
    //   354: f2d
    //   355: fload #4
    //   357: f2d
    //   358: fload #5
    //   360: f2d
    //   361: invokespecial <init> : (DDD)V
    //   364: astore #12
    //   366: aload #10
    //   368: getfield vertices : [Lsoftware/bernie/geckolib3/geo/render/built/GeoVertex;
    //   371: astore #13
    //   373: aload #13
    //   375: arraylength
    //   376: istore #14
    //   378: iconst_0
    //   379: istore #15
    //   381: iload #15
    //   383: iload #14
    //   385: if_icmpge -> 527
    //   388: aload #13
    //   390: iload #15
    //   392: aaload
    //   393: astore #16
    //   395: new javax/vecmath/Vector4f
    //   398: dup
    //   399: aload #16
    //   401: getfield position : Ljavax/vecmath/Vector3f;
    //   404: invokevirtual getX : ()F
    //   407: aload #16
    //   409: getfield position : Ljavax/vecmath/Vector3f;
    //   412: invokevirtual getY : ()F
    //   415: aload #16
    //   417: getfield position : Ljavax/vecmath/Vector3f;
    //   420: invokevirtual getZ : ()F
    //   423: fconst_1
    //   424: invokespecial <init> : (FFFF)V
    //   427: astore #17
    //   429: getstatic com/trolmastercard/sexmod/dd.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   432: invokevirtual getModelMatrix : ()Ljavax/vecmath/Matrix4f;
    //   435: aload #17
    //   437: invokevirtual transform : (Ljavax/vecmath/Tuple4f;)V
    //   440: aload_1
    //   441: aload #17
    //   443: invokevirtual getX : ()F
    //   446: f2d
    //   447: aload #17
    //   449: invokevirtual getY : ()F
    //   452: f2d
    //   453: aload #17
    //   455: invokevirtual getZ : ()F
    //   458: f2d
    //   459: invokevirtual func_181662_b : (DDD)Lnet/minecraft/client/renderer/BufferBuilder;
    //   462: aload #16
    //   464: getfield textureU : F
    //   467: f2d
    //   468: aload #16
    //   470: getfield textureV : F
    //   473: f2d
    //   474: invokevirtual func_187315_a : (DD)Lnet/minecraft/client/renderer/BufferBuilder;
    //   477: aload #12
    //   479: getfield field_72450_a : D
    //   482: d2f
    //   483: aload #12
    //   485: getfield field_72448_b : D
    //   488: d2f
    //   489: aload #12
    //   491: getfield field_72449_c : D
    //   494: d2f
    //   495: fload #6
    //   497: invokevirtual func_181666_a : (FFFF)Lnet/minecraft/client/renderer/BufferBuilder;
    //   500: aload #11
    //   502: invokevirtual getX : ()F
    //   505: aload #11
    //   507: invokevirtual getY : ()F
    //   510: aload #11
    //   512: invokevirtual getZ : ()F
    //   515: invokevirtual func_181663_c : (FFF)Lnet/minecraft/client/renderer/BufferBuilder;
    //   518: invokevirtual func_181675_d : ()V
    //   521: iinc #15, 1
    //   524: goto -> 381
    //   527: iinc #9, 1
    //   530: goto -> 35
    //   533: return
    // Exception table:
    //   from	to	target	type
    //   49	57	57	java/lang/RuntimeException
    //   97	132	135	java/lang/RuntimeException
    //   120	149	152	java/lang/RuntimeException
    //   139	168	171	java/lang/RuntimeException
    //   175	199	202	java/lang/RuntimeException
    //   187	216	219	java/lang/RuntimeException
    //   206	235	238	java/lang/RuntimeException
    //   242	266	269	java/lang/RuntimeException
    //   254	283	286	java/lang/RuntimeException
    //   273	302	305	java/lang/RuntimeException
    //   309	345	345	java/lang/RuntimeException
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\dd.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */