package com.trolmastercard.sexmod;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import org.lwjgl.opengl.GL11;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoCube;
import software.bernie.geckolib3.model.AnimatedGeoModel;
import software.bernie.geckolib3.renderers.geo.IGeoRenderer;

public abstract class d6<G extends e4> extends d_<G> {
  protected static final Vec3i r = new Vec3i(255, 255, 255);
  
  static HashMap<Integer, Vec3i> s = new HashMap<>();
  
  public d6(RenderManager paramRenderManager, AnimatedGeoModel<G> paramAnimatedGeoModel, double paramDouble) {
    super(paramRenderManager, paramAnimatedGeoModel, paramDouble);
  }
  
  public static void c() {
    s.clear();
  }
  
  protected Vec3i a(GeoBone paramGeoBone) {
    String str = paramGeoBone.getName();
    int i = str.hashCode() + ((e4)this.j).getPersistentID().hashCode();
    Vec3i vec3i = s.get(Integer.valueOf(i));
    try {
      if (vec3i != null)
        return vec3i; 
    } catch (RuntimeException runtimeException) {
      throw c(null);
    } 
    vec3i = a(str);
    s.put(Integer.valueOf(i), vec3i);
    return vec3i;
  }
  
  protected abstract Vec3i a(String paramString);
  
  protected static void b(GeoBone paramGeoBone, int paramInt) {
    List<GeoBone> list = paramGeoBone.childBones;
    for (byte b = 0; b < list.size(); b++) {
      GeoBone geoBone = list.get(b);
      if (paramInt == b) {
        GeoBone geoBone1 = geoBone;
        geoBone1.setHidden(false);
        return;
      } 
    } 
  }
  
  protected void a(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone) {
    ItemStack itemStack = a((ItemStack)null);
    float f = a();
    Vec3d vec3d = a(itemStack);
    try {
      if (itemStack == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw c(null);
    } 
    GlStateManager.func_179094_E();
    Tessellator.func_178181_a().func_78381_a();
    p.a(IGeoRenderer.MATRIX_STACK, paramGeoBone);
    GL11.glEnable(2896);
    GlStateManager.func_179152_a(f, f, f);
    GlStateManager.func_179114_b((float)vec3d.field_72450_a, 1.0F, 0.0F, 0.0F);
    GlStateManager.func_179114_b((float)vec3d.field_72448_b, 0.0F, 1.0F, 0.0F);
    GlStateManager.func_179114_b((float)vec3d.field_72449_c, 0.0F, 0.0F, 1.0F);
    Minecraft.func_71410_x().func_175597_ag().func_178099_a((EntityLivingBase)this.j, itemStack, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND);
    func_110776_a(Objects.<ResourceLocation>requireNonNull(getEntityTexture((EntityLivingBase)this.j)));
    paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
    GL11.glDisable(2896);
    GlStateManager.func_179121_F();
  }
  
  protected float a() {
    return 1.0F;
  }
  
  protected Vec3d a(ItemStack paramItemStack) {
    return new Vec3d(-90.0D, 0.0D, 0.0D);
  }
  
  protected static GeoBone a(GeoBone paramGeoBone, int paramInt) {
    List<GeoBone> list = paramGeoBone.childBones;
    GeoBone geoBone = null;
    list.sort(Comparator.comparingDouble(GeoBone::getPivotY));
    for (byte b = 0; b < list.size(); b++) {
      GeoBone geoBone1 = list.get(b);
      if (paramInt == b) {
        geoBone = geoBone1;
        geoBone.setHidden(false);
      } else {
        geoBone1.setHidden(true);
      } 
    } 
    return geoBone;
  }
  
  protected Vec3i a(Vec3i paramVec3i) {
    return paramVec3i;
  }
  
  public void a(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, double paramDouble) {
    try {
      if (((e4)this.j).field_70170_p instanceof gj)
        return; 
    } catch (RuntimeException runtimeException) {
      throw c(null);
    } 
    String str = paramGeoBone.getName();
    try {
      if (str.equals("weapon"))
        a(paramBufferBuilder, paramGeoBone); 
    } catch (RuntimeException runtimeException) {
      throw c(null);
    } 
    try {
      if (str.equals("itemRenderer"))
        try {
          if (((e4)this.j).y() == fp.PAYMENT)
            b(paramBufferBuilder, paramGeoBone); 
        } catch (RuntimeException runtimeException) {
          throw c(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw c(null);
    } 
    a(paramBufferBuilder, paramGeoBone.getName(), paramGeoBone);
    MATRIX_STACK.push();
    MATRIX_STACK.translate(paramGeoBone);
    MATRIX_STACK.moveToPivot(paramGeoBone);
    MATRIX_STACK.rotate(paramGeoBone);
    MATRIX_STACK.scale(paramGeoBone);
    MATRIX_STACK.moveBackFromPivot(paramGeoBone);
    if (!paramGeoBone.isHidden) {
      for (GeoCube geoCube : paramGeoBone.childCubes) {
        MATRIX_STACK.push();
        GlStateManager.func_179094_E();
        this.q = paramGeoBone;
        a(paramBufferBuilder, geoCube, paramGeoBone, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramDouble);
        GlStateManager.func_179121_F();
        MATRIX_STACK.pop();
      } 
      for (GeoBone geoBone : paramGeoBone.childBones)
        a(paramBufferBuilder, geoBone, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramDouble); 
    } 
    MATRIX_STACK.pop();
  }
  
  public void renderRecursively(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4) {
    a(paramBufferBuilder, paramGeoBone, paramFloat1, paramFloat2, paramFloat3, paramFloat4, 0.0D);
  }
  
  public void a(BufferBuilder paramBufferBuilder, GeoCube paramGeoCube, GeoBone paramGeoBone, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, double paramDouble) {
    // Byte code:
    //   0: getstatic com/trolmastercard/sexmod/d6.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   3: aload_2
    //   4: invokevirtual moveToPivot : (Lsoftware/bernie/geckolib3/geo/render/built/GeoCube;)V
    //   7: getstatic com/trolmastercard/sexmod/d6.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   10: aload_2
    //   11: invokevirtual rotate : (Lsoftware/bernie/geckolib3/geo/render/built/GeoCube;)V
    //   14: getstatic com/trolmastercard/sexmod/d6.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   17: aload_2
    //   18: invokevirtual moveBackFromPivot : (Lsoftware/bernie/geckolib3/geo/render/built/GeoCube;)V
    //   21: aload_2
    //   22: getfield quads : [Lsoftware/bernie/geckolib3/geo/render/built/GeoQuad;
    //   25: astore #10
    //   27: aload #10
    //   29: arraylength
    //   30: istore #11
    //   32: iconst_0
    //   33: istore #12
    //   35: iload #12
    //   37: iload #11
    //   39: if_icmpge -> 540
    //   42: aload #10
    //   44: iload #12
    //   46: aaload
    //   47: astore #13
    //   49: aload #13
    //   51: ifnonnull -> 61
    //   54: goto -> 534
    //   57: invokestatic c : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   60: athrow
    //   61: new javax/vecmath/Vector3f
    //   64: dup
    //   65: aload #13
    //   67: getfield normal : Lnet/minecraft/util/math/Vec3i;
    //   70: invokevirtual func_177958_n : ()I
    //   73: i2f
    //   74: aload #13
    //   76: getfield normal : Lnet/minecraft/util/math/Vec3i;
    //   79: invokevirtual func_177956_o : ()I
    //   82: i2f
    //   83: aload #13
    //   85: getfield normal : Lnet/minecraft/util/math/Vec3i;
    //   88: invokevirtual func_177952_p : ()I
    //   91: i2f
    //   92: invokespecial <init> : (FFF)V
    //   95: astore #14
    //   97: getstatic com/trolmastercard/sexmod/d6.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   100: invokevirtual getNormalMatrix : ()Ljavax/vecmath/Matrix3f;
    //   103: aload #14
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
    //   135: invokestatic c : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   138: athrow
    //   139: aload #14
    //   141: invokevirtual getX : ()F
    //   144: fconst_0
    //   145: fcmpg
    //   146: ifge -> 175
    //   149: goto -> 156
    //   152: invokestatic c : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   155: athrow
    //   156: aload #14
    //   158: dup
    //   159: getfield x : F
    //   162: ldc -1.0
    //   164: fmul
    //   165: putfield x : F
    //   168: goto -> 175
    //   171: invokestatic c : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
    //   202: invokestatic c : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   205: athrow
    //   206: aload #14
    //   208: invokevirtual getY : ()F
    //   211: fconst_0
    //   212: fcmpg
    //   213: ifge -> 242
    //   216: goto -> 223
    //   219: invokestatic c : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   222: athrow
    //   223: aload #14
    //   225: dup
    //   226: getfield y : F
    //   229: ldc -1.0
    //   231: fmul
    //   232: putfield y : F
    //   235: goto -> 242
    //   238: invokestatic c : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
    //   269: invokestatic c : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   272: athrow
    //   273: aload #14
    //   275: invokevirtual getZ : ()F
    //   278: fconst_0
    //   279: fcmpg
    //   280: ifge -> 309
    //   283: goto -> 290
    //   286: invokestatic c : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   289: athrow
    //   290: aload #14
    //   292: dup
    //   293: getfield z : F
    //   296: ldc -1.0
    //   298: fmul
    //   299: putfield z : F
    //   302: goto -> 309
    //   305: invokestatic c : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   308: athrow
    //   309: aload_0
    //   310: aload_3
    //   311: invokevirtual a : (Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)Lnet/minecraft/util/math/Vec3i;
    //   314: astore #15
    //   316: aload_0
    //   317: aload #15
    //   319: invokevirtual a : (Lnet/minecraft/util/math/Vec3i;)Lnet/minecraft/util/math/Vec3i;
    //   322: astore #15
    //   324: aload_0
    //   325: aload_3
    //   326: new net/minecraft/util/math/Vec3d
    //   329: dup
    //   330: aload #15
    //   332: invokevirtual func_177958_n : ()I
    //   335: i2f
    //   336: ldc 255.0
    //   338: fdiv
    //   339: f2d
    //   340: aload #15
    //   342: invokevirtual func_177956_o : ()I
    //   345: i2f
    //   346: ldc 255.0
    //   348: fdiv
    //   349: f2d
    //   350: aload #15
    //   352: invokevirtual func_177952_p : ()I
    //   355: i2f
    //   356: ldc 255.0
    //   358: fdiv
    //   359: f2d
    //   360: invokespecial <init> : (DDD)V
    //   363: aload #14
    //   365: invokestatic a : (Lcom/trolmastercard/sexmod/c3;Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;Lnet/minecraft/util/math/Vec3d;Ljavax/vecmath/Vector3f;)Lnet/minecraft/util/math/Vec3d;
    //   368: astore #16
    //   370: aload #13
    //   372: getfield vertices : [Lsoftware/bernie/geckolib3/geo/render/built/GeoVertex;
    //   375: astore #17
    //   377: aload #17
    //   379: arraylength
    //   380: istore #18
    //   382: iconst_0
    //   383: istore #19
    //   385: iload #19
    //   387: iload #18
    //   389: if_icmpge -> 534
    //   392: aload #17
    //   394: iload #19
    //   396: aaload
    //   397: astore #20
    //   399: new javax/vecmath/Vector4f
    //   402: dup
    //   403: aload #20
    //   405: getfield position : Ljavax/vecmath/Vector3f;
    //   408: invokevirtual getX : ()F
    //   411: aload #20
    //   413: getfield position : Ljavax/vecmath/Vector3f;
    //   416: invokevirtual getY : ()F
    //   419: aload #20
    //   421: getfield position : Ljavax/vecmath/Vector3f;
    //   424: invokevirtual getZ : ()F
    //   427: fconst_1
    //   428: invokespecial <init> : (FFFF)V
    //   431: astore #21
    //   433: getstatic com/trolmastercard/sexmod/d6.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   436: invokevirtual getModelMatrix : ()Ljavax/vecmath/Matrix4f;
    //   439: aload #21
    //   441: invokevirtual transform : (Ljavax/vecmath/Tuple4f;)V
    //   444: aload_1
    //   445: aload #21
    //   447: invokevirtual getX : ()F
    //   450: f2d
    //   451: aload #21
    //   453: invokevirtual getY : ()F
    //   456: f2d
    //   457: aload #21
    //   459: invokevirtual getZ : ()F
    //   462: f2d
    //   463: invokevirtual func_181662_b : (DDD)Lnet/minecraft/client/renderer/BufferBuilder;
    //   466: aload #20
    //   468: getfield textureU : F
    //   471: f2d
    //   472: dload #8
    //   474: dadd
    //   475: aload #20
    //   477: getfield textureV : F
    //   480: f2d
    //   481: invokevirtual func_187315_a : (DD)Lnet/minecraft/client/renderer/BufferBuilder;
    //   484: aload #16
    //   486: getfield field_72450_a : D
    //   489: d2f
    //   490: aload #16
    //   492: getfield field_72448_b : D
    //   495: d2f
    //   496: aload #16
    //   498: getfield field_72449_c : D
    //   501: d2f
    //   502: fload #7
    //   504: invokevirtual func_181666_a : (FFFF)Lnet/minecraft/client/renderer/BufferBuilder;
    //   507: aload #14
    //   509: invokevirtual getX : ()F
    //   512: aload #14
    //   514: invokevirtual getY : ()F
    //   517: aload #14
    //   519: invokevirtual getZ : ()F
    //   522: invokevirtual func_181663_c : (FFF)Lnet/minecraft/client/renderer/BufferBuilder;
    //   525: invokevirtual func_181675_d : ()V
    //   528: iinc #19, 1
    //   531: goto -> 385
    //   534: iinc #12, 1
    //   537: goto -> 35
    //   540: return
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
  }
  
  private static RuntimeException c(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\d6.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */