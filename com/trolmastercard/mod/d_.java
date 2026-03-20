package com.trolmastercard.sexmod;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;
import java.util.UUID;
import javax.annotation.Nullable;
import javax.imageio.ImageIO;
import javax.vecmath.Matrix4f;
import javax.vecmath.Vector4f;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoCube;
import software.bernie.geckolib3.geo.render.built.GeoModel;
import software.bernie.geckolib3.model.AnimatedGeoModel;
import software.bernie.geckolib3.model.provider.GeoModelProvider;
import software.bernie.geckolib3.renderers.geo.GeoEntityRenderer;
import software.bernie.geckolib3.renderers.geo.IGeoRenderer;
import software.bernie.geckolib3.util.MatrixStack;

public abstract class d_<T extends em & IAnimatable> extends GeoEntityRenderer<T> implements c3 {
  protected static final ResourceLocation e = new ResourceLocation("sexmod", "textures/line.png");
  
  static final float m = 1.5F;
  
  protected double c;
  
  protected T j;
  
  protected static Minecraft i;
  
  protected static HashMap<UUID, ResourceLocation> l = new HashMap<>();
  
  Color f = new Color(245, 199, 165);
  
  Color o = new Color(245, 157, 169);
  
  boolean h = false;
  
  protected HashSet<String> p = new HashSet<>();
  
  Integer k = null;
  
  Integer b = null;
  
  Integer d = null;
  
  float a = 0.0F;
  
  public static BufferBuilder n;
  
  Matrix4f g = null;
  
  protected GeoBone q = null;
  
  public d_(RenderManager paramRenderManager, AnimatedGeoModel<T> paramAnimatedGeoModel, double paramDouble) {
    super(paramRenderManager, paramAnimatedGeoModel);
    this.c = paramDouble;
    i = Minecraft.func_71410_x();
    this.field_76989_e = 0.2F;
  }
  
  protected ResourceLocation d(T paramT) throws IOException {
    ResourceLocation resourceLocation;
    try {
      if (((em)paramT).field_70170_p instanceof gj || paramT.ae() == null) {
        resourceLocation = l.get(i.func_110432_I().func_148256_e().getId());
        try {
          if (resourceLocation == null)
            return a(i.func_110432_I().func_148256_e().getId(), ((em)paramT).field_70170_p); 
        } catch (IOException iOException) {
          throw b(null);
        } 
      } else {
        resourceLocation = l.get(paramT.ae());
        try {
          if (resourceLocation == null)
            return a(paramT.ae(), ((em)paramT).field_70170_p); 
        } catch (IOException iOException) {
          throw b(null);
        } 
      } 
    } catch (IOException iOException) {
      throw b(null);
    } 
    return resourceLocation;
  }
  
  protected ResourceLocation a(UUID paramUUID, World paramWorld) throws IOException {
    BufferedImage bufferedImage;
    try {
      bufferedImage = y.a(paramUUID);
      Graphics graphics = bufferedImage.getGraphics();
      graphics.setColor(this.f);
      graphics.fillRect(0, 0, 4, 3);
      graphics.setColor(this.o);
      graphics.fillRect(4, 0, 3, 3);
    } catch (Exception exception) {
      try {
        if (!this.h)
          this.h = true; 
      } catch (Exception exception1) {
        throw b(null);
      } 
      bufferedImage = ImageIO.read(i.func_110442_L().func_110536_a(new ResourceLocation("sexmod", "textures/player/steve.png")).func_110527_b());
    } 
    l.put(paramUUID, this.field_76990_c.field_78724_e.func_110578_a("player" + paramUUID, new DynamicTexture(bufferedImage)));
    return l.get(paramUUID);
  }
  
  protected static float a(em paramem, float paramFloat) {
    try {
    
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    return paramem.Q() ? paramem.I().floatValue() : b6.a(paramem.field_70760_ar, paramem.field_70761_aq, paramFloat);
  }
  
  protected void d() {}
  
  protected void b() {}
  
  float a(World paramWorld, Vec3d paramVec3d, float paramFloat1, float paramFloat2) {
    RayTraceResult rayTraceResult = a(paramVec3d, paramVec3d.func_178787_e(ck.a(new Vec3d(0.0D, 0.0D, -4.0D), paramFloat1, paramFloat2)), paramWorld);
    try {
      if (rayTraceResult == null)
        return 4.0F; 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    Vec3d vec3d = rayTraceResult.field_72307_f;
    try {
      if (vec3d == null)
        return 4.0F; 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    return (float)paramVec3d.func_72438_d(vec3d);
  }
  
  boolean a(T paramT, EntityPlayer paramEntityPlayer) {
    try {
      if (paramT instanceof ei)
        return true; 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    World world = ((em)paramT).field_70170_p;
    Vec3d vec3d1 = paramT.func_174791_d();
    float f1 = ((em)paramT).field_70130_N * 1.5F;
    float f2 = ((em)paramT).field_70131_O * 1.5F;
    Vec3d vec3d2 = paramEntityPlayer.func_174791_d().func_72441_c(0.0D, paramEntityPlayer.func_70047_e(), 0.0D);
    int i = i.field_71474_y.field_74320_O;
    try {
      if (i != 0)
        return true; 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    if (i > 0) {
      float f3 = paramEntityPlayer.field_70177_z;
      float f4 = paramEntityPlayer.field_70125_A;
      if (i == 2)
        f4 += 180.0F; 
      float f5 = 4.0F;
      Vec3d vec3d = vec3d2.func_72441_c((MathHelper.func_76126_a(f3 * 0.017453292F) * MathHelper.func_76134_b(f4 * 0.017453292F) * f5), (MathHelper.func_76126_a(f4 * 0.017453292F) * f5), (-MathHelper.func_76134_b(f3 * 0.017453292F) * MathHelper.func_76134_b(f4 * 0.017453292F) * f5));
      BlockPos blockPos = new BlockPos(vec3d);
      boolean bool = world.func_175623_d(blockPos);
      if (!bool) {
        vec3d2 = vec3d;
      } else if (world.func_175623_d(blockPos.func_177982_a(0, 1, 0))) {
        vec3d2 = new Vec3d(vec3d.field_72450_a, (blockPos.func_177956_o() + 1), vec3d.field_72449_c);
      } 
    } 
    Vec3d[] arrayOfVec3d = new Vec3d[8];
    arrayOfVec3d[0] = vec3d1.func_72441_c((-f1 / 2.0F), 0.0D, (-f1 / 2.0F));
    arrayOfVec3d[1] = vec3d1.func_72441_c((-f1 / 2.0F), 0.0D, (f1 / 2.0F));
    arrayOfVec3d[2] = vec3d1.func_72441_c((f1 / 2.0F), 0.0D, (-f1 / 2.0F));
    arrayOfVec3d[3] = vec3d1.func_72441_c((f1 / 2.0F), 0.0D, (f1 / 2.0F));
    arrayOfVec3d[4] = vec3d1.func_72441_c((-f1 / 2.0F), f2, (-f1 / 2.0F));
    arrayOfVec3d[5] = vec3d1.func_72441_c((-f1 / 2.0F), f2, (f1 / 2.0F));
    arrayOfVec3d[6] = vec3d1.func_72441_c((f1 / 2.0F), f2, (-f1 / 2.0F));
    arrayOfVec3d[7] = vec3d1.func_72441_c((f1 / 2.0F), f2, (f1 / 2.0F));
    for (Vec3d vec3d : arrayOfVec3d) {
      RayTraceResult rayTraceResult = a(vec3d2, vec3d, world);
      try {
        if (rayTraceResult == null)
          return true; 
      } catch (IllegalStateException illegalStateException) {
        throw b(null);
      } 
      IBlockState iBlockState = world.func_180495_p(rayTraceResult.func_178782_a());
      try {
        if (iBlockState.func_185895_e())
          return true; 
      } catch (IllegalStateException illegalStateException) {
        throw b(null);
      } 
      try {
        if (iBlockState.func_177230_c().func_180664_k() != BlockRenderLayer.SOLID)
          return true; 
      } catch (IllegalStateException illegalStateException) {
        throw b(null);
      } 
    } 
    return false;
  }
  
  HashSet<String> a(Boolean paramBoolean, boolean paramBoolean1) {
    HashSet<String> hashSet1;
    try {
      if (ClientProxy.IS_PRELOADING)
        return new HashSet<>(); 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    if (paramBoolean.booleanValue()) {
      hashSet1 = a.b();
    } else {
      hashSet1 = this.j.Y();
    } 
    HashSet<String> hashSet2 = new HashSet();
    for (String str : hashSet1) {
      br.b b = br.b(str);
      try {
        if (b == null)
          continue; 
      } catch (IllegalStateException illegalStateException) {
        throw b(null);
      } 
      try {
        if (!b.a())
          try {
            if (paramBoolean1)
              continue; 
          } catch (IllegalStateException illegalStateException) {
            throw b(null);
          }  
      } catch (IllegalStateException illegalStateException) {
        throw b(null);
      } 
      hashSet2.addAll(b.h());
    } 
    return hashSet2;
  }
  
  public void a(GeoModel paramGeoModel, T paramT, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5) {
    try {
      if (i.field_71439_g != null)
        try {
          if (!paramT.h())
            try {
              if (paramT.d())
                try {
                  if (!a(paramT, (EntityPlayer)i.field_71439_g))
                    return; 
                } catch (IllegalStateException illegalStateException) {
                  throw b(null);
                }  
            } catch (IllegalStateException illegalStateException) {
              throw b(null);
            }  
        } catch (IllegalStateException illegalStateException) {
          throw b(null);
        }  
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    GlStateManager.func_179091_B();
    a(paramT, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5);
    renderLate(paramT, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5);
    BufferBuilder bufferBuilder = Tessellator.func_178181_a().func_178180_c();
    try {
      bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
      func_110776_a(Objects.<ResourceLocation>requireNonNull(getEntityTexture((EntityLivingBase)this.j)));
      this.p.clear();
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    this.p = a(Boolean.valueOf(paramT.h()), (paramT.ah() == 0));
    d();
    gx.a(paramT.b().getModelRendererList(), a(), this);
    gx.a((EntityLivingBase)paramT, paramFloat1);
    a(paramGeoModel, bufferBuilder, paramT, paramFloat2, paramFloat3, paramFloat4, paramFloat5, paramFloat1);
    renderAfter(paramT, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5);
    GlStateManager.func_179101_C();
    GlStateManager.func_179089_o();
    GL20.glUseProgram(0);
  }
  
  protected void a(GeoModel paramGeoModel, BufferBuilder paramBufferBuilder, T paramT, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5) {
    GeoBone geoBone = null;
    for (GeoBone geoBone1 : paramGeoModel.topLevelBones) {
      if (geoBone1.getName().equals("steve")) {
        geoBone = geoBone1;
        continue;
      } 
      renderRecursively(paramBufferBuilder, geoBone1, paramFloat1, paramFloat2, paramFloat3, paramFloat4);
    } 
    try {
      Tessellator.func_178181_a().func_78381_a();
      b();
      if (geoBone != null) {
        paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
        try {
          (Minecraft.func_71410_x()).field_71446_o.func_110577_a(d(this.j));
        } catch (IOException iOException) {
          iOException.printStackTrace();
        } 
        renderRecursively(paramBufferBuilder, geoBone, paramFloat1, paramFloat2, paramFloat3, this.j.v());
        Tessellator.func_178181_a().func_78381_a();
      } 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
  }
  
  String a(String paramString) {
    StringBuilder stringBuilder = new StringBuilder();
    try {
      BufferedReader bufferedReader = new BufferedReader(new FileReader(paramString));
      while (true) {
        String str;
        try {
          if ((str = bufferedReader.readLine()) != null) {
            stringBuilder.append(str).append("//\n");
            continue;
          } 
        } catch (IOException iOException) {
          throw b(null);
        } 
        bufferedReader.close();
        return stringBuilder.toString();
      } 
    } catch (IOException iOException) {
      iOException.printStackTrace();
    } 
    return stringBuilder.toString();
  }
  
  protected void a(double paramDouble1, double paramDouble2, double paramDouble3) {
    try {
      if (this.j.h())
        return; 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    try {
      if ((this.j.y()).hideNameTag)
        return; 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    try {
      if ((i.func_175598_ae()).field_78734_h == null)
        return; 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    func_147906_a((Entity)this.j, this.j.ab(), paramDouble1, paramDouble2 + this.j.i(), paramDouble3, 300);
  }
  
  Vec3d a(EntityPlayer paramEntityPlayer, float paramFloat) {
    EntityLiving entityLiving = (EntityLiving)paramEntityPlayer.func_184187_bx();
    EntityPlayerSP entityPlayerSP = i.field_71439_g;
    Vec3d vec3d1 = entityLiving.func_70040_Z();
    Vec3d vec3d2 = b6.a(new Vec3d(paramEntityPlayer.field_70142_S, paramEntityPlayer.field_70137_T, paramEntityPlayer.field_70136_U), paramEntityPlayer.func_174791_d(), paramFloat);
    Vec3d vec3d3 = b6.a(new Vec3d(((EntityPlayer)entityPlayerSP).field_70142_S, ((EntityPlayer)entityPlayerSP).field_70137_T, ((EntityPlayer)entityPlayerSP).field_70136_U), entityPlayerSP.func_174791_d(), paramFloat);
    vec3d3 = vec3d2.func_178788_d(vec3d3);
    ((em)this.j).field_70761_aq = entityLiving.field_70761_aq;
    return new Vec3d(vec3d3.field_72450_a + vec3d1.field_72450_a * -0.5D, vec3d3.field_72448_b + 0.15000000596046448D, vec3d3.field_72449_c + vec3d1.field_72449_c * -0.5D);
  }
  
  protected Vec3d a(T paramT, float paramFloat, Vec3d paramVec3d) {
    return paramVec3d;
  }
  
  Vec3d a(T paramT, float paramFloat, double paramDouble1, double paramDouble2, double paramDouble3) {
    // Byte code:
    //   0: new net/minecraft/util/math/Vec3d
    //   3: dup
    //   4: dload_3
    //   5: dload #5
    //   7: dload #7
    //   9: invokespecial <init> : (DDD)V
    //   12: astore #9
    //   14: aload_1
    //   15: getfield field_70170_p : Lnet/minecraft/world/World;
    //   18: instanceof com/trolmastercard/sexmod/gj
    //   21: ifeq -> 31
    //   24: aload #9
    //   26: areturn
    //   27: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   30: athrow
    //   31: aload_1
    //   32: invokevirtual t : ()Z
    //   35: ifeq -> 87
    //   38: aload_1
    //   39: instanceof com/trolmastercard/sexmod/ei
    //   42: ifeq -> 71
    //   45: goto -> 52
    //   48: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   51: athrow
    //   52: getstatic com/trolmastercard/sexmod/d_.i : Lnet/minecraft/client/Minecraft;
    //   55: getfield field_71474_y : Lnet/minecraft/client/settings/GameSettings;
    //   58: getfield field_74320_O : I
    //   61: ifeq -> 87
    //   64: goto -> 71
    //   67: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   70: athrow
    //   71: aload_0
    //   72: dload_3
    //   73: dload #5
    //   75: dload #7
    //   77: invokevirtual a : (DDD)V
    //   80: goto -> 87
    //   83: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   86: athrow
    //   87: aload_1
    //   88: invokevirtual z : ()Lnet/minecraft/entity/player/EntityPlayer;
    //   91: astore #10
    //   93: aload #10
    //   95: ifnull -> 164
    //   98: aload #10
    //   100: invokevirtual func_184218_aH : ()Z
    //   103: ifeq -> 164
    //   106: goto -> 113
    //   109: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   112: athrow
    //   113: aload #10
    //   115: invokevirtual func_184187_bx : ()Lnet/minecraft/entity/Entity;
    //   118: instanceof net/minecraft/entity/passive/EntityHorse
    //   121: ifeq -> 164
    //   124: goto -> 131
    //   127: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   130: athrow
    //   131: aload #10
    //   133: invokevirtual func_184187_bx : ()Lnet/minecraft/entity/Entity;
    //   136: checkcast net/minecraft/entity/passive/EntityHorse
    //   139: invokevirtual func_110257_ck : ()Z
    //   142: ifeq -> 164
    //   145: goto -> 152
    //   148: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   151: athrow
    //   152: aload_0
    //   153: aload #10
    //   155: fload_2
    //   156: invokevirtual a : (Lnet/minecraft/entity/player/EntityPlayer;F)Lnet/minecraft/util/math/Vec3d;
    //   159: areturn
    //   160: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   163: athrow
    //   164: aload_1
    //   165: invokevirtual Q : ()Z
    //   168: ifne -> 178
    //   171: aload #9
    //   173: areturn
    //   174: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   177: athrow
    //   178: aload_1
    //   179: instanceof com/trolmastercard/sexmod/ei
    //   182: ifeq -> 221
    //   185: aload_1
    //   186: checkcast com/trolmastercard/sexmod/ei
    //   189: invokevirtual f : ()Z
    //   192: ifeq -> 221
    //   195: goto -> 202
    //   198: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   201: athrow
    //   202: getstatic com/trolmastercard/sexmod/d_.i : Lnet/minecraft/client/Minecraft;
    //   205: getfield field_71474_y : Lnet/minecraft/client/settings/GameSettings;
    //   208: getfield field_74320_O : I
    //   211: ifne -> 282
    //   214: goto -> 221
    //   217: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   220: athrow
    //   221: new net/minecraft/util/math/Vec3d
    //   224: dup
    //   225: getstatic com/trolmastercard/sexmod/d_.i : Lnet/minecraft/client/Minecraft;
    //   228: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   231: getfield field_70142_S : D
    //   234: getstatic com/trolmastercard/sexmod/d_.i : Lnet/minecraft/client/Minecraft;
    //   237: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   240: getfield field_70137_T : D
    //   243: getstatic com/trolmastercard/sexmod/d_.i : Lnet/minecraft/client/Minecraft;
    //   246: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   249: getfield field_70136_U : D
    //   252: invokespecial <init> : (DDD)V
    //   255: getstatic com/trolmastercard/sexmod/d_.i : Lnet/minecraft/client/Minecraft;
    //   258: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   261: invokevirtual func_174791_d : ()Lnet/minecraft/util/math/Vec3d;
    //   264: fload_2
    //   265: f2d
    //   266: invokestatic a : (Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;D)Lnet/minecraft/util/math/Vec3d;
    //   269: astore #11
    //   271: aload_1
    //   272: invokevirtual o : ()Lnet/minecraft/util/math/Vec3d;
    //   275: aload #11
    //   277: invokevirtual func_178788_d : (Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;
    //   280: astore #9
    //   282: aload_1
    //   283: invokevirtual I : ()Ljava/lang/Float;
    //   286: invokevirtual floatValue : ()F
    //   289: fstore #11
    //   291: aload_1
    //   292: fload #11
    //   294: putfield field_70177_z : F
    //   297: aload_1
    //   298: fload #11
    //   300: putfield field_70760_ar : F
    //   303: aload_1
    //   304: fload #11
    //   306: putfield field_70761_aq : F
    //   309: aload_1
    //   310: fload #11
    //   312: putfield field_70758_at : F
    //   315: aload_1
    //   316: fload #11
    //   318: putfield field_70759_as : F
    //   321: aload #9
    //   323: areturn
    // Exception table:
    //   from	to	target	type
    //   14	27	27	java/lang/IllegalStateException
    //   31	45	48	java/lang/IllegalStateException
    //   38	64	67	java/lang/IllegalStateException
    //   52	80	83	java/lang/IllegalStateException
    //   93	106	109	java/lang/IllegalStateException
    //   98	124	127	java/lang/IllegalStateException
    //   113	145	148	java/lang/IllegalStateException
    //   131	160	160	java/lang/IllegalStateException
    //   164	174	174	java/lang/IllegalStateException
    //   178	195	198	java/lang/IllegalStateException
    //   185	214	217	java/lang/IllegalStateException
  }
  
  protected void b(T paramT) {}
  
  public void a(T paramT, double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat1, float paramFloat2) {
    // Byte code:
    //   0: aload_0
    //   1: aload_1
    //   2: putfield j : Lcom/trolmastercard/sexmod/em;
    //   5: aload_0
    //   6: aload_1
    //   7: fload #9
    //   9: dload_2
    //   10: dload #4
    //   12: dload #6
    //   14: invokevirtual a : (Lcom/trolmastercard/sexmod/em;FDDD)Lnet/minecraft/util/math/Vec3d;
    //   17: astore #10
    //   19: aload_0
    //   20: aload_1
    //   21: fload #9
    //   23: aload #10
    //   25: invokevirtual a : (Lcom/trolmastercard/sexmod/em;FLnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/Vec3d;
    //   28: astore #10
    //   30: aload #10
    //   32: getfield field_72450_a : D
    //   35: dstore_2
    //   36: aload #10
    //   38: getfield field_72448_b : D
    //   41: dstore #4
    //   43: aload #10
    //   45: getfield field_72449_c : D
    //   48: dstore #6
    //   50: aload_0
    //   51: aload_1
    //   52: invokevirtual b : (Lcom/trolmastercard/sexmod/em;)V
    //   55: aload_1
    //   56: invokevirtual func_110167_bD : ()Z
    //   59: ifeq -> 86
    //   62: aload_0
    //   63: aload_1
    //   64: dload_2
    //   65: dload #4
    //   67: aload_0
    //   68: getfield c : D
    //   71: dadd
    //   72: dload #6
    //   74: fload #9
    //   76: invokevirtual a : (Lcom/trolmastercard/sexmod/em;DDDF)V
    //   79: goto -> 86
    //   82: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   85: athrow
    //   86: invokestatic func_179094_E : ()V
    //   89: dload_2
    //   90: dload #4
    //   92: dload #6
    //   94: invokestatic func_179137_b : (DDD)V
    //   97: sipush #2896
    //   100: invokestatic glDisable : (I)V
    //   103: fconst_1
    //   104: fconst_1
    //   105: fconst_1
    //   106: ldc 0.5
    //   108: invokestatic func_179131_c : (FFFF)V
    //   111: invokestatic func_179108_z : ()V
    //   114: invokestatic func_179147_l : ()V
    //   117: getstatic net/minecraft/client/renderer/GlStateManager$SourceFactor.SRC_ALPHA : Lnet/minecraft/client/renderer/GlStateManager$SourceFactor;
    //   120: getstatic net/minecraft/client/renderer/GlStateManager$DestFactor.ONE_MINUS_SRC_ALPHA : Lnet/minecraft/client/renderer/GlStateManager$DestFactor;
    //   123: invokestatic func_187401_a : (Lnet/minecraft/client/renderer/GlStateManager$SourceFactor;Lnet/minecraft/client/renderer/GlStateManager$DestFactor;)V
    //   126: aload_1
    //   127: invokevirtual func_184187_bx : ()Lnet/minecraft/entity/Entity;
    //   130: ifnull -> 158
    //   133: aload_1
    //   134: invokevirtual func_184187_bx : ()Lnet/minecraft/entity/Entity;
    //   137: invokevirtual shouldRiderSit : ()Z
    //   140: ifeq -> 158
    //   143: goto -> 150
    //   146: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   149: athrow
    //   150: iconst_1
    //   151: goto -> 159
    //   154: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   157: athrow
    //   158: iconst_0
    //   159: istore #11
    //   161: new software/bernie/geckolib3/model/provider/data/EntityModelData
    //   164: dup
    //   165: invokespecial <init> : ()V
    //   168: astore #12
    //   170: aload #12
    //   172: iload #11
    //   174: putfield isSitting : Z
    //   177: aload #12
    //   179: aload_1
    //   180: invokevirtual func_70631_g_ : ()Z
    //   183: putfield isChild : Z
    //   186: aload_1
    //   187: getfield field_70760_ar : F
    //   190: aload_1
    //   191: getfield field_70761_aq : F
    //   194: fload #9
    //   196: invokestatic lerpYaw : (FFF)F
    //   199: fstore #13
    //   201: aload_1
    //   202: getfield field_70758_at : F
    //   205: aload_1
    //   206: getfield field_70759_as : F
    //   209: fload #9
    //   211: invokestatic lerpYaw : (FFF)F
    //   214: fstore #14
    //   216: fload #14
    //   218: fload #13
    //   220: fsub
    //   221: fstore #15
    //   223: iload #11
    //   225: ifeq -> 344
    //   228: aload_1
    //   229: invokevirtual func_184187_bx : ()Lnet/minecraft/entity/Entity;
    //   232: instanceof net/minecraft/entity/EntityLivingBase
    //   235: ifeq -> 344
    //   238: goto -> 245
    //   241: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   244: athrow
    //   245: aload_1
    //   246: invokevirtual func_184187_bx : ()Lnet/minecraft/entity/Entity;
    //   249: checkcast net/minecraft/entity/EntityLivingBase
    //   252: astore #16
    //   254: aload #16
    //   256: getfield field_70760_ar : F
    //   259: aload #16
    //   261: getfield field_70761_aq : F
    //   264: fload #9
    //   266: invokestatic lerpYaw : (FFF)F
    //   269: fstore #13
    //   271: fload #14
    //   273: fload #13
    //   275: fsub
    //   276: fstore #15
    //   278: fload #15
    //   280: invokestatic func_76142_g : (F)F
    //   283: fstore #17
    //   285: fload #17
    //   287: ldc -85.0
    //   289: fcmpg
    //   290: ifge -> 297
    //   293: ldc -85.0
    //   295: fstore #17
    //   297: fload #17
    //   299: ldc 85.0
    //   301: fcmpl
    //   302: iflt -> 309
    //   305: ldc 85.0
    //   307: fstore #17
    //   309: fload #14
    //   311: fload #17
    //   313: fsub
    //   314: fstore #13
    //   316: fload #17
    //   318: fload #17
    //   320: fmul
    //   321: ldc 2500.0
    //   323: fcmpl
    //   324: ifle -> 337
    //   327: fload #13
    //   329: fload #17
    //   331: ldc 0.2
    //   333: fmul
    //   334: fadd
    //   335: fstore #13
    //   337: fload #14
    //   339: fload #13
    //   341: fsub
    //   342: fstore #15
    //   344: aload_1
    //   345: getfield field_70127_C : F
    //   348: aload_1
    //   349: getfield field_70125_A : F
    //   352: fload #9
    //   354: invokestatic lerp : (FFF)F
    //   357: fstore #16
    //   359: aload_0
    //   360: aload_1
    //   361: fload #9
    //   363: invokevirtual handleRotationFloat : (Lnet/minecraft/entity/EntityLivingBase;F)F
    //   366: fstore #17
    //   368: aload_0
    //   369: aload_1
    //   370: fload #17
    //   372: fload #13
    //   374: fload #9
    //   376: invokevirtual b : (Lcom/trolmastercard/sexmod/em;FFF)V
    //   379: fconst_0
    //   380: fstore #18
    //   382: fconst_0
    //   383: fstore #19
    //   385: iload #11
    //   387: ifne -> 459
    //   390: aload_1
    //   391: invokevirtual func_70089_S : ()Z
    //   394: ifeq -> 459
    //   397: goto -> 404
    //   400: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   403: athrow
    //   404: aload_1
    //   405: getfield field_184618_aE : F
    //   408: aload_1
    //   409: getfield field_70721_aZ : F
    //   412: fload #9
    //   414: invokestatic lerp : (FFF)F
    //   417: fstore #18
    //   419: aload_1
    //   420: getfield field_184619_aG : F
    //   423: aload_1
    //   424: getfield field_70721_aZ : F
    //   427: fconst_1
    //   428: fload #9
    //   430: fsub
    //   431: fmul
    //   432: fsub
    //   433: fstore #19
    //   435: aload_1
    //   436: invokevirtual func_70631_g_ : ()Z
    //   439: ifeq -> 449
    //   442: fload #19
    //   444: ldc 3.0
    //   446: fmul
    //   447: fstore #19
    //   449: fload #18
    //   451: fconst_1
    //   452: fcmpl
    //   453: ifle -> 459
    //   456: fconst_1
    //   457: fstore #18
    //   459: aload #12
    //   461: fload #16
    //   463: fneg
    //   464: putfield headPitch : F
    //   467: aload #12
    //   469: fload #15
    //   471: fneg
    //   472: putfield netHeadYaw : F
    //   475: new software/bernie/geckolib3/core/event/predicate/AnimationEvent
    //   478: dup
    //   479: aload_1
    //   480: fload #19
    //   482: fload #18
    //   484: fload #9
    //   486: fload #18
    //   488: ldc -0.15
    //   490: fcmpl
    //   491: ifle -> 509
    //   494: fload #18
    //   496: ldc 0.15
    //   498: fcmpg
    //   499: iflt -> 513
    //   502: goto -> 509
    //   505: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   508: athrow
    //   509: iconst_1
    //   510: goto -> 514
    //   513: iconst_0
    //   514: aload #12
    //   516: invokestatic singletonList : (Ljava/lang/Object;)Ljava/util/List;
    //   519: invokespecial <init> : (Lsoftware/bernie/geckolib3/core/IAnimatable;FFFZLjava/util/List;)V
    //   522: astore #20
    //   524: aload_0
    //   525: invokespecial getGeoModelProvider : ()Lsoftware/bernie/geckolib3/model/provider/GeoModelProvider;
    //   528: astore #21
    //   530: aload #21
    //   532: aload_1
    //   533: invokevirtual getModelLocation : (Ljava/lang/Object;)Lnet/minecraft/util/ResourceLocation;
    //   536: astore #22
    //   538: aload #21
    //   540: aload #22
    //   542: invokevirtual getModel : (Lnet/minecraft/util/ResourceLocation;)Lsoftware/bernie/geckolib3/geo/render/built/GeoModel;
    //   545: astore #23
    //   547: aload #21
    //   549: instanceof software/bernie/geckolib3/core/IAnimatableModel
    //   552: ifeq -> 585
    //   555: aload #21
    //   557: checkcast software/bernie/geckolib3/core/IAnimatableModel
    //   560: aload_1
    //   561: aload_1
    //   562: invokevirtual func_110124_au : ()Ljava/util/UUID;
    //   565: invokevirtual hashCode : ()I
    //   568: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   571: aload #20
    //   573: invokeinterface setLivingAnimations : (Ljava/lang/Object;Ljava/lang/Integer;Lsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   578: goto -> 585
    //   581: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   584: athrow
    //   585: invokestatic func_179094_E : ()V
    //   588: fconst_0
    //   589: ldc 0.01
    //   591: fconst_0
    //   592: invokestatic func_179109_b : (FFF)V
    //   595: invokestatic func_71410_x : ()Lnet/minecraft/client/Minecraft;
    //   598: getfield field_71446_o : Lnet/minecraft/client/renderer/texture/TextureManager;
    //   601: aload_0
    //   602: aload_1
    //   603: invokevirtual getEntityTexture : (Lnet/minecraft/entity/EntityLivingBase;)Lnet/minecraft/util/ResourceLocation;
    //   606: invokevirtual func_110577_a : (Lnet/minecraft/util/ResourceLocation;)V
    //   609: aload_0
    //   610: aload_1
    //   611: fload #9
    //   613: invokevirtual getRenderColor : (Ljava/lang/Object;F)Lsoftware/bernie/geckolib3/core/util/Color;
    //   616: astore #24
    //   618: aload_0
    //   619: aload_1
    //   620: fload #9
    //   622: invokevirtual setDoRenderBrightness : (Lnet/minecraft/entity/EntityLivingBase;F)Z
    //   625: istore #25
    //   627: aload_0
    //   628: aload #23
    //   630: aload_1
    //   631: fload #9
    //   633: aload #24
    //   635: invokevirtual getRed : ()I
    //   638: i2f
    //   639: ldc 255.0
    //   641: fdiv
    //   642: aload #24
    //   644: invokevirtual getBlue : ()I
    //   647: i2f
    //   648: ldc 255.0
    //   650: fdiv
    //   651: aload #24
    //   653: invokevirtual getGreen : ()I
    //   656: i2f
    //   657: ldc 255.0
    //   659: fdiv
    //   660: aload #24
    //   662: invokevirtual getAlpha : ()I
    //   665: i2f
    //   666: ldc 255.0
    //   668: fdiv
    //   669: invokevirtual a : (Lsoftware/bernie/geckolib3/geo/render/built/GeoModel;Lcom/trolmastercard/sexmod/em;FFFFF)V
    //   672: iload #25
    //   674: ifeq -> 687
    //   677: invokestatic unset : ()V
    //   680: goto -> 687
    //   683: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   686: athrow
    //   687: aload_0
    //   688: getfield layerRenderers : Ljava/util/List;
    //   691: invokeinterface iterator : ()Ljava/util/Iterator;
    //   696: astore #26
    //   698: aload #26
    //   700: invokeinterface hasNext : ()Z
    //   705: ifeq -> 743
    //   708: aload #26
    //   710: invokeinterface next : ()Ljava/lang/Object;
    //   715: checkcast software/bernie/geckolib3/renderers/geo/GeoLayerRenderer
    //   718: astore #27
    //   720: aload #27
    //   722: aload_1
    //   723: fload #19
    //   725: fload #18
    //   727: fload #9
    //   729: fload #19
    //   731: fload #15
    //   733: fload #16
    //   735: aload #24
    //   737: invokevirtual render : (Lnet/minecraft/entity/EntityLivingBase;FFFFFFLsoftware/bernie/geckolib3/core/util/Color;)V
    //   740: goto -> 698
    //   743: sipush #2896
    //   746: invokestatic glEnable : (I)V
    //   749: invokestatic func_179084_k : ()V
    //   752: invokestatic func_179133_A : ()V
    //   755: invokestatic func_179121_F : ()V
    //   758: invokestatic func_179121_F : ()V
    //   761: aload_0
    //   762: aload_1
    //   763: invokevirtual a : (Lcom/trolmastercard/sexmod/em;)V
    //   766: aload_1
    //   767: fload #9
    //   769: invokestatic a : (Lcom/trolmastercard/sexmod/em;F)V
    //   772: aload_0
    //   773: aload_1
    //   774: invokevirtual e : (Lcom/trolmastercard/sexmod/em;)Lcom/trolmastercard/sexmod/f7;
    //   777: astore #26
    //   779: aload #26
    //   781: ifnull -> 800
    //   784: aload_0
    //   785: aload_1
    //   786: fload #9
    //   788: aload #26
    //   790: invokevirtual a : (Lcom/trolmastercard/sexmod/em;FLcom/trolmastercard/sexmod/f7;)V
    //   793: goto -> 800
    //   796: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   799: athrow
    //   800: return
    // Exception table:
    //   from	to	target	type
    //   50	79	82	java/lang/IllegalStateException
    //   86	143	146	java/lang/IllegalStateException
    //   133	154	154	java/lang/IllegalStateException
    //   223	238	241	java/lang/IllegalStateException
    //   385	397	400	java/lang/IllegalStateException
    //   459	502	505	java/lang/IllegalStateException
    //   547	578	581	java/lang/IllegalStateException
    //   627	680	683	java/lang/IllegalStateException
    //   779	793	796	java/lang/IllegalStateException
  }
  
  void a(T paramT) {
    ArrayList<String> arrayList = new ArrayList<>(cv.e);
    arrayList.addAll(((em)paramT).p);
    for (String str : arrayList) {
      try {
      
      } catch (IllegalStateException illegalStateException) {
        throw b(null);
      } 
      MatrixStack matrixStack = paramT.a(str, !paramT.h());
      Matrix4f matrix4f = matrixStack.getModelMatrix();
      Vec3d vec3d = new Vec3d(-matrix4f.m03, matrix4f.m13, -matrix4f.m23);
      paramT.a(str, vec3d);
    } 
  }
  
  @Nullable
  protected f7 e(T paramT) {
    return null;
  }
  
  public Entity c(em paramem) {
    return (Entity)paramem;
  }
  
  void a(em paramem, float paramFloat, f7 paramf7) {
    EntityPlayerSP entityPlayerSP = i.field_71439_g;
    paramf7 = new f7(paramf7.a / 255.0F, paramf7.c / 255.0F, paramf7.b / 255.0F);
    Tessellator tessellator = Tessellator.func_178181_a();
    BufferBuilder bufferBuilder = tessellator.func_178180_c();
    GlStateManager.func_179094_E();
    GlStateManager.func_179137_b(0.0D, 0.01D, 0.0D);
    Entity entity = c(paramem);
    try {
    
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    Vec3d vec3d1 = paramem.Q() ? paramem.o() : b6.a(new Vec3d(entity.field_70142_S, entity.field_70137_T, entity.field_70136_U), entity.func_174791_d(), paramFloat);
    Vec3d vec3d2 = b6.a(new Vec3d(((EntityPlayer)entityPlayerSP).field_70142_S, ((EntityPlayer)entityPlayerSP).field_70137_T, ((EntityPlayer)entityPlayerSP).field_70136_U), entityPlayerSP.func_174791_d(), paramFloat);
    Vec3d vec3d3 = vec3d1.func_178788_d(vec3d2);
    GlStateManager.func_179137_b(vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c);
    i.func_110434_K().func_110577_a(e);
    float f = a(paramem, paramFloat, 1.0F, 5.0F);
    b(tessellator, bufferBuilder, paramem, paramf7, f);
    GlStateManager.func_179121_F();
  }
  
  protected static float a(em paramem, float paramFloat1, float paramFloat2, float paramFloat3) {
    EntityPlayerSP entityPlayerSP = i.field_71439_g;
    Entity entity = ((d_)i.func_175598_ae().func_78713_a((Entity)paramem)).c(paramem);
    try {
    
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    Vec3d vec3d1 = paramem.Q() ? paramem.o() : b6.a(new Vec3d(entity.field_70142_S, entity.field_70137_T, entity.field_70136_U), entity.func_174791_d(), paramFloat1);
    Vec3d vec3d2 = b6.a(new Vec3d(((EntityPlayer)entityPlayerSP).field_70142_S, ((EntityPlayer)entityPlayerSP).field_70137_T, ((EntityPlayer)entityPlayerSP).field_70136_U), entityPlayerSP.func_174791_d(), paramFloat1);
    Vec3d vec3d3 = ActiveRenderInfo.getCameraPosition().func_178787_e(vec3d2);
    float f1 = (float)vec3d3.func_72438_d(vec3d1);
    float f2 = Math.abs(f1) / 5.0F;
    return b6.a(paramFloat3, paramFloat2, be.b(f2, 0.0F, 1.0F));
  }
  
  protected void b(Tessellator paramTessellator, BufferBuilder paramBufferBuilder, em paramem, f7 paramf7, float paramFloat) {}
  
  protected static void a(BufferBuilder paramBufferBuilder, Tessellator paramTessellator, em paramem, String paramString1, String paramString2, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4) {
    paramBufferBuilder.func_181668_a(1, DefaultVertexFormats.field_181709_i);
    GlStateManager.func_187441_d(paramFloat4);
    Vec3d vec3d1 = paramem.b(paramString1);
    Vec3d vec3d2 = paramem.b(paramString2);
    paramBufferBuilder.func_181662_b(vec3d1.field_72450_a, vec3d1.field_72448_b, vec3d1.field_72449_c).func_187315_a(0.0D, 0.0D).func_181666_a(paramFloat1, paramFloat2, paramFloat3, 1.0F).func_181675_d();
    paramBufferBuilder.func_181662_b(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c).func_187315_a(0.0D, 0.0D).func_181666_a(paramFloat1, paramFloat2, paramFloat3, 1.0F).func_181675_d();
    paramTessellator.func_78381_a();
  }
  
  protected static void a(Tessellator paramTessellator, BufferBuilder paramBufferBuilder, em paramem, f7 paramf7, float paramFloat) {
    a(paramBufferBuilder, paramTessellator, paramem, "braStringMidStartR", "braStringMidMid1R", paramf7.a, paramf7.c, paramf7.b, paramFloat);
    a(paramBufferBuilder, paramTessellator, paramem, "braStringMidMid1R", "braStringMidMid2R", paramf7.a, paramf7.c, paramf7.b, paramFloat);
    a(paramBufferBuilder, paramTessellator, paramem, "braStringMidMid2R", "braStringMidMid3R", paramf7.a, paramf7.c, paramf7.b, paramFloat);
    a(paramBufferBuilder, paramTessellator, paramem, "braStringMidMid3R", "braStringMidEndR", paramf7.a, paramf7.c, paramf7.b, paramFloat);
    a(paramBufferBuilder, paramTessellator, paramem, "braStringMidEndR", "braStringBackR", paramf7.a, paramf7.c, paramf7.b, paramFloat);
    a(paramBufferBuilder, paramTessellator, paramem, "braStringBackR", "braStringRightEndR", paramf7.a, paramf7.c, paramf7.b, paramFloat);
    a(paramBufferBuilder, paramTessellator, paramem, "braStringRightEndR", "braStringRightStartR", paramf7.a, paramf7.c, paramf7.b, paramFloat);
    a(paramBufferBuilder, paramTessellator, paramem, "braStringRightR", "braStringRightL", paramf7.a, paramf7.c, paramf7.b, paramFloat);
    a(paramBufferBuilder, paramTessellator, paramem, "braStringMidStartL", "braStringMidMid1L", paramf7.a, paramf7.c, paramf7.b, paramFloat);
    a(paramBufferBuilder, paramTessellator, paramem, "braStringMidMid1L", "braStringMidMid2L", paramf7.a, paramf7.c, paramf7.b, paramFloat);
    a(paramBufferBuilder, paramTessellator, paramem, "braStringMidMid2L", "braStringMidMid3L", paramf7.a, paramf7.c, paramf7.b, paramFloat);
    a(paramBufferBuilder, paramTessellator, paramem, "braStringMidMid3L", "braStringMidEndL", paramf7.a, paramf7.c, paramf7.b, paramFloat);
    a(paramBufferBuilder, paramTessellator, paramem, "braStringMidEndL", "braStringBackL", paramf7.a, paramf7.c, paramf7.b, paramFloat);
    a(paramBufferBuilder, paramTessellator, paramem, "braStringBackL", "braStringLeftEndL", paramf7.a, paramf7.c, paramf7.b, paramFloat);
    a(paramBufferBuilder, paramTessellator, paramem, "braStringLeftEndL", "braStringLeftStartL", paramf7.a, paramf7.c, paramf7.b, paramFloat);
  }
  
  protected void b(T paramT, float paramFloat1, float paramFloat2, float paramFloat3) {
    try {
      super.applyRotations((EntityLivingBase)paramT, paramFloat1, paramFloat2, paramFloat3);
      if (!(paramT instanceof ei))
        return; 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    UUID uUID = ((ei)paramT).m();
    try {
      if (uUID == null)
        return; 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    EntityPlayer entityPlayer = ((em)paramT).field_70170_p.func_152378_a(uUID);
    try {
      if (entityPlayer == null)
        return; 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    try {
      if (!entityPlayer.func_184613_cA())
        return; 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    float f1 = entityPlayer.func_184599_cB() + paramFloat3;
    float f2 = MathHelper.func_76131_a(f1 * f1 / 100.0F, 0.0F, 1.0F);
    GlStateManager.func_179114_b(f2 * (-90.0F - entityPlayer.field_70125_A), 1.0F, 0.0F, 0.0F);
    Vec3d vec3d = entityPlayer.func_70676_i(paramFloat3);
    double d1 = entityPlayer.field_70159_w * entityPlayer.field_70159_w + entityPlayer.field_70179_y * entityPlayer.field_70179_y;
    double d2 = vec3d.field_72450_a * vec3d.field_72450_a + vec3d.field_72449_c * vec3d.field_72449_c;
    try {
      if (d1 > 0.0D && d2 > 0.0D) {
        double d3 = (entityPlayer.field_70159_w * vec3d.field_72450_a + entityPlayer.field_70179_y * vec3d.field_72449_c) / Math.sqrt(d1) * Math.sqrt(d2);
        double d4 = entityPlayer.field_70159_w * vec3d.field_72449_c - entityPlayer.field_70179_y * vec3d.field_72450_a;
        GlStateManager.func_179114_b((float)(Math.signum(d4) * Math.acos(d3)) * 180.0F / 3.1415927F, 0.0F, 1.0F, 0.0F);
      } 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
  }
  
  protected void a(BufferBuilder paramBufferBuilder, String paramString, GeoBone paramGeoBone) {}
  
  protected void a(em paramem, double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat) {
    Entity entity = paramem.func_110166_bE();
    paramDouble2 -= (1.6D - paramem.field_70131_O) * 0.5D;
    Tessellator tessellator = Tessellator.func_178181_a();
    BufferBuilder bufferBuilder = tessellator.func_178180_c();
    double d1 = b6.a(entity.field_70126_B, entity.field_70177_z, paramFloat * 0.5F) * 0.01745329238474369D;
    double d2 = b6.a(entity.field_70127_C, entity.field_70125_A, paramFloat * 0.5F) * 0.01745329238474369D;
    double d3 = Math.cos(d1);
    double d4 = Math.sin(d1);
    double d5 = Math.sin(d2);
    if (entity instanceof net.minecraft.entity.EntityHanging) {
      d3 = 0.0D;
      d4 = 0.0D;
      d5 = -1.0D;
    } 
    double d6 = Math.cos(d2);
    double d7 = b6.b(entity.field_70169_q, entity.field_70165_t, paramFloat) - d3 * 0.7D - d4 * 0.5D * d6;
    double d8 = b6.b(entity.field_70167_r + entity.func_70047_e() * 0.7D, entity.field_70163_u + entity.func_70047_e() * 0.7D, paramFloat) - d5 * 0.5D - 0.25D;
    double d9 = b6.b(entity.field_70166_s, entity.field_70161_v, paramFloat) - d4 * 0.7D + d3 * 0.5D * d6;
    double d10 = b6.a(paramem.field_70760_ar, paramem.field_70761_aq, paramFloat) * 0.01745329238474369D + 1.5707963267948966D;
    d3 = Math.cos(d10) * paramem.field_70130_N * 0.4D;
    d4 = Math.sin(d10) * paramem.field_70130_N * 0.4D;
    double d11 = b6.b(paramem.field_70169_q, paramem.field_70165_t, paramFloat) + d3;
    double d12 = b6.b(paramem.field_70167_r, paramem.field_70163_u, paramFloat);
    double d13 = b6.b(paramem.field_70166_s, paramem.field_70161_v, paramFloat) + d4;
    paramDouble1 += d3;
    paramDouble3 += d4;
    double d14 = (float)(d7 - d11);
    double d15 = (float)(d8 - d12);
    double d16 = (float)(d9 - d13);
    GlStateManager.func_179090_x();
    GlStateManager.func_179140_f();
    GlStateManager.func_179129_p();
    bufferBuilder.func_181668_a(5, DefaultVertexFormats.field_181706_f);
    byte b;
    for (b = 0; b <= 24; b++) {
      float f1 = 0.5F;
      float f2 = 0.4F;
      float f3 = 0.3F;
      if (b % 2 == 0) {
        f1 *= 0.7F;
        f2 *= 0.7F;
        f3 *= 0.7F;
      } 
      float f4 = b / 24.0F;
      bufferBuilder.func_181662_b(paramDouble1 + d14 * f4 + 0.0D, paramDouble2 + d15 * (f4 * f4 + f4) * 0.5D + ((24.0F - b) / 18.0F + 0.125F), paramDouble3 + d16 * f4).func_181666_a(f1, f2, f3, 1.0F).func_181675_d();
      bufferBuilder.func_181662_b(paramDouble1 + d14 * f4 + 0.025D, paramDouble2 + d15 * (f4 * f4 + f4) * 0.5D + ((24.0F - b) / 18.0F + 0.125F) + 0.025D, paramDouble3 + d16 * f4).func_181666_a(f1, f2, f3, 1.0F).func_181675_d();
    } 
    tessellator.func_78381_a();
    bufferBuilder.func_181668_a(5, DefaultVertexFormats.field_181706_f);
    for (b = 0; b <= 24; b++) {
      float f1 = 0.5F;
      float f2 = 0.4F;
      float f3 = 0.3F;
      if (b % 2 == 0) {
        f1 *= 0.7F;
        f2 *= 0.7F;
        f3 *= 0.7F;
      } 
      float f4 = b / 24.0F;
      bufferBuilder.func_181662_b(paramDouble1 + d14 * f4 + 0.0D, paramDouble2 + d15 * (f4 * f4 + f4) * 0.5D + ((24.0F - b) / 18.0F + 0.125F) + 0.025D, paramDouble3 + d16 * f4).func_181666_a(f1, f2, f3, 1.0F).func_181675_d();
      bufferBuilder.func_181662_b(paramDouble1 + d14 * f4 + 0.025D, paramDouble2 + d15 * (f4 * f4 + f4) * 0.5D + ((24.0F - b) / 18.0F + 0.125F), paramDouble3 + d16 * f4 + 0.025D).func_181666_a(f1, f2, f3, 1.0F).func_181675_d();
    } 
    tessellator.func_78381_a();
    GlStateManager.func_179145_e();
    GlStateManager.func_179098_w();
    GlStateManager.func_179089_o();
  }
  
  public void renderRecursively(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4) {
    // Byte code:
    //   0: aload_0
    //   1: getfield j : Lcom/trolmastercard/sexmod/em;
    //   4: getfield field_70170_p : Lnet/minecraft/world/World;
    //   7: instanceof com/trolmastercard/sexmod/gj
    //   10: ifeq -> 18
    //   13: return
    //   14: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   17: athrow
    //   18: aload_2
    //   19: invokevirtual getName : ()Ljava/lang/String;
    //   22: astore #7
    //   24: aload #7
    //   26: ldc 'weapon'
    //   28: invokevirtual equals : (Ljava/lang/Object;)Z
    //   31: ifeq -> 64
    //   34: aload_0
    //   35: getfield j : Lcom/trolmastercard/sexmod/em;
    //   38: instanceof com/trolmastercard/sexmod/e2
    //   41: ifeq -> 64
    //   44: goto -> 51
    //   47: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   50: athrow
    //   51: aload_0
    //   52: aload_1
    //   53: aload_2
    //   54: invokevirtual a : (Lnet/minecraft/client/renderer/BufferBuilder;Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   57: goto -> 64
    //   60: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   63: athrow
    //   64: aload #7
    //   66: ldc 'itemRenderer'
    //   68: invokevirtual equals : (Ljava/lang/Object;)Z
    //   71: ifeq -> 107
    //   74: aload_0
    //   75: getfield j : Lcom/trolmastercard/sexmod/em;
    //   78: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   81: getstatic com/trolmastercard/sexmod/fp.PAYMENT : Lcom/trolmastercard/sexmod/fp;
    //   84: if_acmpne -> 107
    //   87: goto -> 94
    //   90: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   93: athrow
    //   94: aload_0
    //   95: aload_1
    //   96: aload_2
    //   97: invokevirtual b : (Lnet/minecraft/client/renderer/BufferBuilder;Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   100: goto -> 107
    //   103: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   106: athrow
    //   107: aload #7
    //   109: ldc 'ballL'
    //   111: invokevirtual equals : (Ljava/lang/Object;)Z
    //   114: ifne -> 151
    //   117: aload #7
    //   119: ldc 'ballR'
    //   121: invokevirtual equals : (Ljava/lang/Object;)Z
    //   124: ifne -> 151
    //   127: goto -> 134
    //   130: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   133: athrow
    //   134: aload #7
    //   136: ldc 'cock'
    //   138: invokevirtual equals : (Ljava/lang/Object;)Z
    //   141: ifeq -> 154
    //   144: goto -> 151
    //   147: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   150: athrow
    //   151: fconst_1
    //   152: fstore #6
    //   154: aload_1
    //   155: putstatic com/trolmastercard/sexmod/d_.n : Lnet/minecraft/client/renderer/BufferBuilder;
    //   158: aload_0
    //   159: aload_1
    //   160: aload #7
    //   162: aload_2
    //   163: invokevirtual a : (Lnet/minecraft/client/renderer/BufferBuilder;Ljava/lang/String;Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   166: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   169: invokevirtual push : ()V
    //   172: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   175: aload_2
    //   176: invokevirtual translate : (Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   179: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   182: aload_2
    //   183: invokevirtual moveToPivot : (Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   186: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   189: aload_2
    //   190: invokevirtual rotate : (Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   193: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   196: aload_2
    //   197: invokevirtual scale : (Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   200: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   203: aload_2
    //   204: invokevirtual moveBackFromPivot : (Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   207: ldc 'Head2'
    //   209: aload #7
    //   211: invokevirtual equals : (Ljava/lang/Object;)Z
    //   214: ifeq -> 242
    //   217: aload_0
    //   218: invokevirtual c : ()Z
    //   221: ifne -> 242
    //   224: goto -> 231
    //   227: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   230: athrow
    //   231: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   234: invokevirtual pop : ()V
    //   237: return
    //   238: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   241: athrow
    //   242: aload_0
    //   243: aload #7
    //   245: invokevirtual b : (Ljava/lang/String;)Z
    //   248: ifne -> 262
    //   251: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   254: invokevirtual pop : ()V
    //   257: return
    //   258: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   261: athrow
    //   262: aload_2
    //   263: getfield isHidden : Z
    //   266: ifne -> 471
    //   269: aload_0
    //   270: aload #7
    //   272: fload_3
    //   273: fload #4
    //   275: fload #5
    //   277: invokevirtual a : (Ljava/lang/String;FFF)Ljavax/vecmath/Vector4f;
    //   280: astore #8
    //   282: aload #8
    //   284: getfield x : F
    //   287: fstore_3
    //   288: aload #8
    //   290: getfield y : F
    //   293: fstore #4
    //   295: aload #8
    //   297: getfield z : F
    //   300: fstore #5
    //   302: aload #8
    //   304: getfield w : F
    //   307: f2d
    //   308: dstore #9
    //   310: aload_0
    //   311: getfield p : Ljava/util/HashSet;
    //   314: aload #7
    //   316: invokevirtual contains : (Ljava/lang/Object;)Z
    //   319: ifne -> 391
    //   322: aload_2
    //   323: getfield childCubes : Ljava/util/List;
    //   326: invokeinterface iterator : ()Ljava/util/Iterator;
    //   331: astore #11
    //   333: aload #11
    //   335: invokeinterface hasNext : ()Z
    //   340: ifeq -> 391
    //   343: aload #11
    //   345: invokeinterface next : ()Ljava/lang/Object;
    //   350: checkcast software/bernie/geckolib3/geo/render/built/GeoCube
    //   353: astore #12
    //   355: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   358: invokevirtual push : ()V
    //   361: aload_0
    //   362: aload_2
    //   363: putfield q : Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;
    //   366: aload_0
    //   367: aload_1
    //   368: aload #12
    //   370: fload_3
    //   371: fload #4
    //   373: fload #5
    //   375: fload #6
    //   377: dload #9
    //   379: invokevirtual a : (Lnet/minecraft/client/renderer/BufferBuilder;Lsoftware/bernie/geckolib3/geo/render/built/GeoCube;FFFFD)V
    //   382: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   385: invokevirtual pop : ()V
    //   388: goto -> 333
    //   391: aload_2
    //   392: getfield childBones : Ljava/util/List;
    //   395: invokeinterface iterator : ()Ljava/util/Iterator;
    //   400: astore #11
    //   402: aload #11
    //   404: invokeinterface hasNext : ()Z
    //   409: ifeq -> 471
    //   412: aload #11
    //   414: invokeinterface next : ()Ljava/lang/Object;
    //   419: checkcast software/bernie/geckolib3/geo/render/built/GeoBone
    //   422: astore #12
    //   424: dload #9
    //   426: dconst_0
    //   427: dcmpl
    //   428: ifne -> 452
    //   431: aload_0
    //   432: aload_1
    //   433: aload #12
    //   435: fload_3
    //   436: fload #4
    //   438: fload #5
    //   440: fload #6
    //   442: invokevirtual renderRecursively : (Lnet/minecraft/client/renderer/BufferBuilder;Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;FFFF)V
    //   445: goto -> 468
    //   448: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   451: athrow
    //   452: aload_0
    //   453: aload_1
    //   454: aload #12
    //   456: fload_3
    //   457: fload #4
    //   459: fload #5
    //   461: fload #6
    //   463: dload #9
    //   465: invokevirtual a : (Lnet/minecraft/client/renderer/BufferBuilder;Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;FFFFD)V
    //   468: goto -> 402
    //   471: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   474: invokevirtual pop : ()V
    //   477: goto -> 482
    //   480: astore #8
    //   482: return
    // Exception table:
    //   from	to	target	type
    //   0	14	14	java/lang/IllegalStateException
    //   24	44	47	java/lang/IllegalStateException
    //   34	57	60	java/lang/IllegalStateException
    //   64	87	90	java/lang/IllegalStateException
    //   74	100	103	java/lang/IllegalStateException
    //   107	127	130	java/lang/IllegalStateException
    //   117	144	147	java/lang/IllegalStateException
    //   154	224	227	java/lang/IllegalStateException
    //   217	238	238	java/lang/IllegalStateException
    //   242	258	258	java/lang/IllegalStateException
    //   424	448	448	java/lang/IllegalStateException
    //   471	477	480	java/lang/IllegalStateException
  }
  
  protected Vector4f a(float paramFloat1, float paramFloat2, float paramFloat3) {
    return new Vector4f(paramFloat1, paramFloat2, paramFloat3, 0.0F);
  }
  
  boolean b(String paramString) {
    try {
      if (!paramString.startsWith("armor"))
        return true; 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    return this.j instanceof e2;
  }
  
  protected Vector4f a(String paramString, float paramFloat1, float paramFloat2, float paramFloat3) {
    int i;
    float f2;
    float f3;
    float f4;
    try {
      if (!paramString.startsWith("armor"))
        return a(paramFloat1, paramFloat2, paramFloat3); 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    try {
      if (!(this.j instanceof e2))
        return a(paramFloat1, paramFloat2, paramFloat3); 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    try {
      if (((Integer)((em)this.j).m.func_187225_a(em.D)).intValue() == 0)
        return a(paramFloat1, paramFloat2, paramFloat3); 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    GeoModelProvider geoModelProvider = getGeoModelProvider();
    try {
      if (!(geoModelProvider instanceof cv))
        return a(paramFloat1, paramFloat2, paramFloat3); 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    cv cv = (cv)geoModelProvider;
    ItemStack itemStack = cv.a((em)this.j, paramString);
    try {
      if (!(itemStack.func_77973_b() instanceof ItemArmor))
        return a(paramFloat1, paramFloat2, paramFloat3); 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    ItemArmor itemArmor = (ItemArmor)itemStack.func_77973_b();
    ItemArmor.ArmorMaterial armorMaterial = itemArmor.func_82812_d();
    float f1 = 0.0F;
    switch (a.a[armorMaterial.ordinal()]) {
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
        paramFloat1 *= f2;
        paramFloat2 *= f3;
        paramFloat3 *= f4;
        break;
    } 
    return new Vector4f(paramFloat1, paramFloat2, paramFloat3, 72.0F * f1 / 4096.0F);
  }
  
  public void a(T paramT, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5) {
    this.g = (Matrix4f)MATRIX_STACK.getModelMatrix().clone();
  }
  
  public void a(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, double paramDouble) {
    // Byte code:
    //   0: aload_0
    //   1: getfield j : Lcom/trolmastercard/sexmod/em;
    //   4: getfield field_70170_p : Lnet/minecraft/world/World;
    //   7: instanceof com/trolmastercard/sexmod/gj
    //   10: ifeq -> 18
    //   13: return
    //   14: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   17: athrow
    //   18: aload_2
    //   19: invokevirtual getName : ()Ljava/lang/String;
    //   22: astore #9
    //   24: aload #9
    //   26: ldc 'weapon'
    //   28: invokevirtual equals : (Ljava/lang/Object;)Z
    //   31: ifeq -> 47
    //   34: aload_0
    //   35: aload_1
    //   36: aload_2
    //   37: invokevirtual a : (Lnet/minecraft/client/renderer/BufferBuilder;Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   40: goto -> 47
    //   43: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   46: athrow
    //   47: aload #9
    //   49: ldc 'ballL'
    //   51: invokevirtual equals : (Ljava/lang/Object;)Z
    //   54: ifne -> 91
    //   57: aload #9
    //   59: ldc 'ballR'
    //   61: invokevirtual equals : (Ljava/lang/Object;)Z
    //   64: ifne -> 91
    //   67: goto -> 74
    //   70: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   73: athrow
    //   74: aload #9
    //   76: ldc 'cock'
    //   78: invokevirtual equals : (Ljava/lang/Object;)Z
    //   81: ifeq -> 94
    //   84: goto -> 91
    //   87: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   90: athrow
    //   91: fconst_1
    //   92: fstore #6
    //   94: aload_0
    //   95: aload_1
    //   96: aload_2
    //   97: invokevirtual getName : ()Ljava/lang/String;
    //   100: aload_2
    //   101: invokevirtual a : (Lnet/minecraft/client/renderer/BufferBuilder;Ljava/lang/String;Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   104: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   107: invokevirtual push : ()V
    //   110: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   113: aload_2
    //   114: invokevirtual translate : (Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   117: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   120: aload_2
    //   121: invokevirtual moveToPivot : (Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   124: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   127: aload_2
    //   128: invokevirtual rotate : (Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   131: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   134: aload_2
    //   135: invokevirtual scale : (Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   138: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   141: aload_2
    //   142: invokevirtual moveBackFromPivot : (Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   145: aload_2
    //   146: getfield isHidden : Z
    //   149: ifne -> 298
    //   152: aload_0
    //   153: getfield p : Ljava/util/HashSet;
    //   156: aload #9
    //   158: invokevirtual contains : (Ljava/lang/Object;)Z
    //   161: ifne -> 246
    //   164: goto -> 171
    //   167: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   170: athrow
    //   171: aload_2
    //   172: getfield childCubes : Ljava/util/List;
    //   175: invokeinterface iterator : ()Ljava/util/Iterator;
    //   180: astore #10
    //   182: aload #10
    //   184: invokeinterface hasNext : ()Z
    //   189: ifeq -> 246
    //   192: aload #10
    //   194: invokeinterface next : ()Ljava/lang/Object;
    //   199: checkcast software/bernie/geckolib3/geo/render/built/GeoCube
    //   202: astore #11
    //   204: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   207: invokevirtual push : ()V
    //   210: invokestatic func_179094_E : ()V
    //   213: aload_0
    //   214: aload_2
    //   215: putfield q : Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;
    //   218: aload_0
    //   219: aload_1
    //   220: aload #11
    //   222: fload_3
    //   223: fload #4
    //   225: fload #5
    //   227: fload #6
    //   229: dload #7
    //   231: invokevirtual a : (Lnet/minecraft/client/renderer/BufferBuilder;Lsoftware/bernie/geckolib3/geo/render/built/GeoCube;FFFFD)V
    //   234: invokestatic func_179121_F : ()V
    //   237: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   240: invokevirtual pop : ()V
    //   243: goto -> 182
    //   246: aload_2
    //   247: getfield childBones : Ljava/util/List;
    //   250: invokeinterface iterator : ()Ljava/util/Iterator;
    //   255: astore #10
    //   257: aload #10
    //   259: invokeinterface hasNext : ()Z
    //   264: ifeq -> 298
    //   267: aload #10
    //   269: invokeinterface next : ()Ljava/lang/Object;
    //   274: checkcast software/bernie/geckolib3/geo/render/built/GeoBone
    //   277: astore #11
    //   279: aload_0
    //   280: aload_1
    //   281: aload #11
    //   283: fload_3
    //   284: fload #4
    //   286: fload #5
    //   288: fload #6
    //   290: dload #7
    //   292: invokevirtual a : (Lnet/minecraft/client/renderer/BufferBuilder;Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;FFFFD)V
    //   295: goto -> 257
    //   298: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   301: invokevirtual pop : ()V
    //   304: return
    // Exception table:
    //   from	to	target	type
    //   0	14	14	java/lang/IllegalStateException
    //   24	40	43	java/lang/IllegalStateException
    //   47	67	70	java/lang/IllegalStateException
    //   57	84	87	java/lang/IllegalStateException
    //   94	164	167	java/lang/IllegalStateException
  }
  
  protected boolean c() {
    try {
      if (!this.j.n())
        return true; 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    try {
    
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    return (i.field_71474_y.field_74320_O != 0);
  }
  
  public void a(BufferBuilder paramBufferBuilder, GeoCube paramGeoCube, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, double paramDouble) {
    // Byte code:
    //   0: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   3: aload_2
    //   4: invokevirtual moveToPivot : (Lsoftware/bernie/geckolib3/geo/render/built/GeoCube;)V
    //   7: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   10: aload_2
    //   11: invokevirtual rotate : (Lsoftware/bernie/geckolib3/geo/render/built/GeoCube;)V
    //   14: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   17: aload_2
    //   18: invokevirtual moveBackFromPivot : (Lsoftware/bernie/geckolib3/geo/render/built/GeoCube;)V
    //   21: aload_2
    //   22: getfield quads : [Lsoftware/bernie/geckolib3/geo/render/built/GeoQuad;
    //   25: astore #9
    //   27: aload #9
    //   29: arraylength
    //   30: istore #10
    //   32: iconst_0
    //   33: istore #11
    //   35: iload #11
    //   37: iload #10
    //   39: if_icmpge -> 506
    //   42: aload #9
    //   44: iload #11
    //   46: aaload
    //   47: astore #12
    //   49: aload #12
    //   51: ifnonnull -> 61
    //   54: goto -> 500
    //   57: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   60: athrow
    //   61: new javax/vecmath/Vector3f
    //   64: dup
    //   65: aload #12
    //   67: getfield normal : Lnet/minecraft/util/math/Vec3i;
    //   70: invokevirtual func_177958_n : ()I
    //   73: i2f
    //   74: aload #12
    //   76: getfield normal : Lnet/minecraft/util/math/Vec3i;
    //   79: invokevirtual func_177956_o : ()I
    //   82: i2f
    //   83: aload #12
    //   85: getfield normal : Lnet/minecraft/util/math/Vec3i;
    //   88: invokevirtual func_177952_p : ()I
    //   91: i2f
    //   92: invokespecial <init> : (FFF)V
    //   95: astore #13
    //   97: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   100: invokevirtual getNormalMatrix : ()Ljavax/vecmath/Matrix3f;
    //   103: aload #13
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
    //   135: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   138: athrow
    //   139: aload #13
    //   141: invokevirtual getX : ()F
    //   144: fconst_0
    //   145: fcmpg
    //   146: ifge -> 175
    //   149: goto -> 156
    //   152: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   155: athrow
    //   156: aload #13
    //   158: dup
    //   159: getfield x : F
    //   162: ldc -1.0
    //   164: fmul
    //   165: putfield x : F
    //   168: goto -> 175
    //   171: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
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
    //   202: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   205: athrow
    //   206: aload #13
    //   208: invokevirtual getY : ()F
    //   211: fconst_0
    //   212: fcmpg
    //   213: ifge -> 242
    //   216: goto -> 223
    //   219: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   222: athrow
    //   223: aload #13
    //   225: dup
    //   226: getfield y : F
    //   229: ldc -1.0
    //   231: fmul
    //   232: putfield y : F
    //   235: goto -> 242
    //   238: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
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
    //   269: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   272: athrow
    //   273: aload #13
    //   275: invokevirtual getZ : ()F
    //   278: fconst_0
    //   279: fcmpg
    //   280: ifge -> 309
    //   283: goto -> 290
    //   286: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   289: athrow
    //   290: aload #13
    //   292: dup
    //   293: getfield z : F
    //   296: ldc -1.0
    //   298: fmul
    //   299: putfield z : F
    //   302: goto -> 309
    //   305: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   308: athrow
    //   309: aload_0
    //   310: aload_0
    //   311: getfield q : Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;
    //   314: new net/minecraft/util/math/Vec3d
    //   317: dup
    //   318: fload_3
    //   319: f2d
    //   320: fload #4
    //   322: f2d
    //   323: fload #5
    //   325: f2d
    //   326: invokespecial <init> : (DDD)V
    //   329: aload #13
    //   331: invokestatic a : (Lcom/trolmastercard/sexmod/c3;Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;Lnet/minecraft/util/math/Vec3d;Ljavax/vecmath/Vector3f;)Lnet/minecraft/util/math/Vec3d;
    //   334: astore #14
    //   336: aload #12
    //   338: getfield vertices : [Lsoftware/bernie/geckolib3/geo/render/built/GeoVertex;
    //   341: astore #15
    //   343: aload #15
    //   345: arraylength
    //   346: istore #16
    //   348: iconst_0
    //   349: istore #17
    //   351: iload #17
    //   353: iload #16
    //   355: if_icmpge -> 500
    //   358: aload #15
    //   360: iload #17
    //   362: aaload
    //   363: astore #18
    //   365: new javax/vecmath/Vector4f
    //   368: dup
    //   369: aload #18
    //   371: getfield position : Ljavax/vecmath/Vector3f;
    //   374: invokevirtual getX : ()F
    //   377: aload #18
    //   379: getfield position : Ljavax/vecmath/Vector3f;
    //   382: invokevirtual getY : ()F
    //   385: aload #18
    //   387: getfield position : Ljavax/vecmath/Vector3f;
    //   390: invokevirtual getZ : ()F
    //   393: fconst_1
    //   394: invokespecial <init> : (FFFF)V
    //   397: astore #19
    //   399: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   402: invokevirtual getModelMatrix : ()Ljavax/vecmath/Matrix4f;
    //   405: aload #19
    //   407: invokevirtual transform : (Ljavax/vecmath/Tuple4f;)V
    //   410: aload_1
    //   411: aload #19
    //   413: invokevirtual getX : ()F
    //   416: f2d
    //   417: aload #19
    //   419: invokevirtual getY : ()F
    //   422: f2d
    //   423: aload #19
    //   425: invokevirtual getZ : ()F
    //   428: f2d
    //   429: invokevirtual func_181662_b : (DDD)Lnet/minecraft/client/renderer/BufferBuilder;
    //   432: aload #18
    //   434: getfield textureU : F
    //   437: f2d
    //   438: dload #7
    //   440: dadd
    //   441: aload #18
    //   443: getfield textureV : F
    //   446: f2d
    //   447: invokevirtual func_187315_a : (DD)Lnet/minecraft/client/renderer/BufferBuilder;
    //   450: aload #14
    //   452: getfield field_72450_a : D
    //   455: d2f
    //   456: aload #14
    //   458: getfield field_72448_b : D
    //   461: d2f
    //   462: aload #14
    //   464: getfield field_72449_c : D
    //   467: d2f
    //   468: fload #6
    //   470: invokevirtual func_181666_a : (FFFF)Lnet/minecraft/client/renderer/BufferBuilder;
    //   473: aload #13
    //   475: invokevirtual getX : ()F
    //   478: aload #13
    //   480: invokevirtual getY : ()F
    //   483: aload #13
    //   485: invokevirtual getZ : ()F
    //   488: invokevirtual func_181663_c : (FFF)Lnet/minecraft/client/renderer/BufferBuilder;
    //   491: invokevirtual func_181675_d : ()V
    //   494: iinc #17, 1
    //   497: goto -> 351
    //   500: iinc #11, 1
    //   503: goto -> 35
    //   506: return
    // Exception table:
    //   from	to	target	type
    //   49	57	57	java/lang/IllegalStateException
    //   97	132	135	java/lang/IllegalStateException
    //   120	149	152	java/lang/IllegalStateException
    //   139	168	171	java/lang/IllegalStateException
    //   175	199	202	java/lang/IllegalStateException
    //   187	216	219	java/lang/IllegalStateException
    //   206	235	238	java/lang/IllegalStateException
    //   242	266	269	java/lang/IllegalStateException
    //   254	283	286	java/lang/IllegalStateException
    //   273	302	305	java/lang/IllegalStateException
  }
  
  protected ItemStack a() {
    String str = (String)((em)this.j).m.func_187225_a(em.h);
    byte b = -1;
    try {
      switch (str.hashCode()) {
        case 95761198:
          if (str.equals("doggy"))
            b = 0; 
          break;
        case -20842805:
          if (str.equals("blowjob"))
            b = 1; 
          break;
        case 109773592:
          if (str.equals("strip"))
            b = 2; 
          break;
        case 64419037:
          if (str.equals("boobjob"))
            b = 3; 
          break;
        case 2014427283:
          if (str.equals("touch_boobs"))
            b = 4; 
          break;
        case 113766:
          if (str.equals("sex"))
            b = 5; 
          break;
      } 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    try {
      switch (b) {
        case 0:
          return new ItemStack(Items.field_151045_i, 2);
        case 1:
          return new ItemStack(Items.field_151166_bC, 3);
        case 2:
          return new ItemStack(Items.field_151043_k, 1);
        case 3:
          return new ItemStack(Items.field_151079_bi, 2);
        case 4:
          return new ItemStack(Items.field_151115_aP, 2, 1);
        case 5:
          return new ItemStack(Items.field_151115_aP, 3, 0);
      } 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    return null;
  }
  
  protected void b(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone) {
    ItemStack itemStack = a();
    try {
      if (itemStack == null)
        return; 
    } catch (IllegalStateException illegalStateException) {
      throw b(null);
    } 
    ItemRenderer itemRenderer = Minecraft.func_71410_x().func_175597_ag();
    byte b = 0;
    while (true) {
      try {
        if (b < itemStack.func_190916_E()) {
          try {
            GlStateManager.func_179094_E();
            Tessellator.func_178181_a().func_78381_a();
            p.a(IGeoRenderer.MATRIX_STACK, paramGeoBone);
            GL11.glEnable(2896);
            GL11.glRotated(paramGeoBone.getRotationX() + 2.5D, 0.0D, 0.0D, 1.0D);
            GL11.glRotated(paramGeoBone.getRotationY(), 0.0D, 1.0D, 0.0D);
            GL11.glRotated(paramGeoBone.getRotationZ(), 1.0D, 0.0D, 0.0D);
            switch (b) {
              case 1:
                GL11.glRotated(-15.0D, 0.0D, 0.0D, 1.0D);
                GlStateManager.func_179137_b(0.0D, 0.0D, -0.025D);
                break;
              case 2:
                GL11.glRotated(15.0D, 0.0D, 0.0D, 1.0D);
                GlStateManager.func_179137_b(0.0D, 0.0D, 0.025D);
                break;
            } 
          } catch (IllegalStateException illegalStateException) {
            throw b(null);
          } 
          GlStateManager.func_179152_a(((em)this.j).n, ((em)this.j).n, ((em)this.j).n);
          itemRenderer.func_178099_a((EntityLivingBase)this.j, new ItemStack(itemStack.func_77973_b(), 1), ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND);
          func_110776_a(Objects.<ResourceLocation>requireNonNull(getEntityTexture((EntityLivingBase)this.j)));
          paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
          GL11.glDisable(2896);
          GlStateManager.func_179121_F();
          b++;
          continue;
        } 
      } catch (IllegalStateException illegalStateException) {
        throw b(null);
      } 
      break;
    } 
  }
  
  protected ItemStack a(@Nullable ItemStack paramItemStack) {
    return paramItemStack;
  }
  
  protected void a(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone) {
    // Byte code:
    //   0: aload_0
    //   1: getfield j : Lcom/trolmastercard/sexmod/em;
    //   4: ifnonnull -> 12
    //   7: return
    //   8: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   11: athrow
    //   12: aload_0
    //   13: getfield j : Lcom/trolmastercard/sexmod/em;
    //   16: instanceof com/trolmastercard/sexmod/e2
    //   19: ifne -> 27
    //   22: return
    //   23: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   26: athrow
    //   27: aload_0
    //   28: getfield j : Lcom/trolmastercard/sexmod/em;
    //   31: invokevirtual func_184212_Q : ()Lnet/minecraft/network/datasync/EntityDataManager;
    //   34: astore_3
    //   35: aload_0
    //   36: getfield j : Lcom/trolmastercard/sexmod/em;
    //   39: checkcast com/trolmastercard/sexmod/e2
    //   42: astore #4
    //   44: aload_3
    //   45: getstatic com/trolmastercard/sexmod/e2.M : Lnet/minecraft/network/datasync/DataParameter;
    //   48: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   51: checkcast java/lang/Integer
    //   54: invokevirtual intValue : ()I
    //   57: istore #5
    //   59: aload #4
    //   61: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   64: getstatic com/trolmastercard/sexmod/fp.BOW : Lcom/trolmastercard/sexmod/fp;
    //   67: if_acmpeq -> 82
    //   70: aload_0
    //   71: fconst_0
    //   72: putfield a : F
    //   75: goto -> 82
    //   78: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   81: athrow
    //   82: aconst_null
    //   83: astore #6
    //   85: iload #5
    //   87: iconst_1
    //   88: if_icmpne -> 106
    //   91: aload_3
    //   92: getstatic com/trolmastercard/sexmod/e2.L : Lnet/minecraft/network/datasync/DataParameter;
    //   95: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   98: checkcast net/minecraft/item/ItemStack
    //   101: astore #6
    //   103: goto -> 124
    //   106: iload #5
    //   108: iconst_2
    //   109: if_icmpne -> 124
    //   112: aload_3
    //   113: getstatic com/trolmastercard/sexmod/e2.R : Lnet/minecraft/network/datasync/DataParameter;
    //   116: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   119: checkcast net/minecraft/item/ItemStack
    //   122: astore #6
    //   124: aload_0
    //   125: aload #6
    //   127: invokevirtual a : (Lnet/minecraft/item/ItemStack;)Lnet/minecraft/item/ItemStack;
    //   130: astore #6
    //   132: aload #6
    //   134: ifnonnull -> 142
    //   137: return
    //   138: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   141: athrow
    //   142: aload #6
    //   144: invokevirtual func_77973_b : ()Lnet/minecraft/item/Item;
    //   147: getstatic net/minecraft/init/Items.field_151031_f : Lnet/minecraft/item/ItemBow;
    //   150: invokevirtual equals : (Ljava/lang/Object;)Z
    //   153: ifeq -> 222
    //   156: aload #4
    //   158: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   161: getstatic com/trolmastercard/sexmod/fp.BOW : Lcom/trolmastercard/sexmod/fp;
    //   164: if_acmpne -> 222
    //   167: goto -> 174
    //   170: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   173: athrow
    //   174: aload_0
    //   175: dup
    //   176: getfield a : F
    //   179: ldc 0.015
    //   181: fadd
    //   182: putfield a : F
    //   185: aload #4
    //   187: aload_0
    //   188: getfield a : F
    //   191: fneg
    //   192: ldc 20.0
    //   194: fmul
    //   195: aload #6
    //   197: invokevirtual func_77988_m : ()I
    //   200: i2f
    //   201: fadd
    //   202: invokestatic round : (F)I
    //   205: invokevirtual d : (I)V
    //   208: aload #4
    //   210: aload #6
    //   212: invokevirtual a : (Lnet/minecraft/item/ItemStack;)V
    //   215: goto -> 222
    //   218: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   221: athrow
    //   222: invokestatic func_179094_E : ()V
    //   225: invokestatic func_178181_a : ()Lnet/minecraft/client/renderer/Tessellator;
    //   228: invokevirtual func_78381_a : ()V
    //   231: getstatic com/trolmastercard/sexmod/d_.MATRIX_STACK : Lsoftware/bernie/geckolib3/util/MatrixStack;
    //   234: aload_2
    //   235: invokestatic a : (Lsoftware/bernie/geckolib3/util/MatrixStack;Lsoftware/bernie/geckolib3/geo/render/built/GeoBone;)V
    //   238: sipush #2896
    //   241: invokestatic glEnable : (I)V
    //   244: aload #6
    //   246: invokevirtual func_77973_b : ()Lnet/minecraft/item/Item;
    //   249: instanceof net/minecraft/item/ItemBow
    //   252: ifeq -> 274
    //   255: aload #4
    //   257: getfield K : I
    //   260: i2f
    //   261: fconst_1
    //   262: fconst_0
    //   263: fconst_0
    //   264: invokestatic glRotatef : (FFFF)V
    //   267: goto -> 358
    //   270: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   273: athrow
    //   274: aload #4
    //   276: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   279: getstatic com/trolmastercard/sexmod/fp.ATTACK : Lcom/trolmastercard/sexmod/fp;
    //   282: if_acmpne -> 346
    //   285: aload #4
    //   287: getfield S : I
    //   290: ifne -> 346
    //   293: goto -> 300
    //   296: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   299: athrow
    //   300: aload #4
    //   302: getfield V : Lnet/minecraft/util/math/Vec3d;
    //   305: getfield field_72450_a : D
    //   308: aload #4
    //   310: getfield V : Lnet/minecraft/util/math/Vec3d;
    //   313: getfield field_72448_b : D
    //   316: aload #4
    //   318: getfield V : Lnet/minecraft/util/math/Vec3d;
    //   321: getfield field_72449_c : D
    //   324: invokestatic func_179137_b : (DDD)V
    //   327: aload #4
    //   329: getfield O : I
    //   332: i2f
    //   333: fconst_1
    //   334: fconst_0
    //   335: fconst_0
    //   336: invokestatic glRotatef : (FFFF)V
    //   339: goto -> 358
    //   342: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   345: athrow
    //   346: aload #4
    //   348: getfield P : I
    //   351: i2f
    //   352: fconst_1
    //   353: fconst_0
    //   354: fconst_0
    //   355: invokestatic glRotatef : (FFFF)V
    //   358: invokestatic func_71410_x : ()Lnet/minecraft/client/Minecraft;
    //   361: invokevirtual func_175597_ag : ()Lnet/minecraft/client/renderer/ItemRenderer;
    //   364: aload_0
    //   365: getfield j : Lcom/trolmastercard/sexmod/em;
    //   368: aload #6
    //   370: getstatic net/minecraft/client/renderer/block/model/ItemCameraTransforms$TransformType.THIRD_PERSON_RIGHT_HAND : Lnet/minecraft/client/renderer/block/model/ItemCameraTransforms$TransformType;
    //   373: invokevirtual func_178099_a : (Lnet/minecraft/entity/EntityLivingBase;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/renderer/block/model/ItemCameraTransforms$TransformType;)V
    //   376: aload_0
    //   377: aload_0
    //   378: aload_0
    //   379: getfield j : Lcom/trolmastercard/sexmod/em;
    //   382: invokevirtual getEntityTexture : (Lnet/minecraft/entity/EntityLivingBase;)Lnet/minecraft/util/ResourceLocation;
    //   385: invokestatic requireNonNull : (Ljava/lang/Object;)Ljava/lang/Object;
    //   388: checkcast net/minecraft/util/ResourceLocation
    //   391: invokevirtual func_110776_a : (Lnet/minecraft/util/ResourceLocation;)V
    //   394: aload_1
    //   395: bipush #7
    //   397: getstatic net/minecraft/client/renderer/vertex/DefaultVertexFormats.field_181712_l : Lnet/minecraft/client/renderer/vertex/VertexFormat;
    //   400: invokevirtual func_181668_a : (ILnet/minecraft/client/renderer/vertex/VertexFormat;)V
    //   403: sipush #2896
    //   406: invokestatic glDisable : (I)V
    //   409: invokestatic func_179121_F : ()V
    //   412: return
    // Exception table:
    //   from	to	target	type
    //   0	8	8	java/lang/IllegalStateException
    //   12	23	23	java/lang/IllegalStateException
    //   59	75	78	java/lang/IllegalStateException
    //   132	138	138	java/lang/IllegalStateException
    //   142	167	170	java/lang/IllegalStateException
    //   156	215	218	java/lang/IllegalStateException
    //   222	270	270	java/lang/IllegalStateException
    //   274	293	296	java/lang/IllegalStateException
    //   285	342	342	java/lang/IllegalStateException
  }
  
  RayTraceResult a(Vec3d paramVec3d1, Vec3d paramVec3d2, World paramWorld) {
    // Byte code:
    //   0: aload_1
    //   1: getfield field_72450_a : D
    //   4: invokestatic isNaN : (D)Z
    //   7: ifne -> 44
    //   10: aload_1
    //   11: getfield field_72448_b : D
    //   14: invokestatic isNaN : (D)Z
    //   17: ifne -> 44
    //   20: goto -> 27
    //   23: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   26: athrow
    //   27: aload_1
    //   28: getfield field_72449_c : D
    //   31: invokestatic isNaN : (D)Z
    //   34: ifeq -> 50
    //   37: goto -> 44
    //   40: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   43: athrow
    //   44: aconst_null
    //   45: areturn
    //   46: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   49: athrow
    //   50: aload_2
    //   51: getfield field_72450_a : D
    //   54: invokestatic isNaN : (D)Z
    //   57: ifne -> 94
    //   60: aload_2
    //   61: getfield field_72448_b : D
    //   64: invokestatic isNaN : (D)Z
    //   67: ifne -> 94
    //   70: goto -> 77
    //   73: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   76: athrow
    //   77: aload_2
    //   78: getfield field_72449_c : D
    //   81: invokestatic isNaN : (D)Z
    //   84: ifeq -> 100
    //   87: goto -> 94
    //   90: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   93: athrow
    //   94: aconst_null
    //   95: areturn
    //   96: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   99: athrow
    //   100: aload_2
    //   101: getfield field_72450_a : D
    //   104: invokestatic func_76128_c : (D)I
    //   107: istore #4
    //   109: aload_2
    //   110: getfield field_72448_b : D
    //   113: invokestatic func_76128_c : (D)I
    //   116: istore #5
    //   118: aload_2
    //   119: getfield field_72449_c : D
    //   122: invokestatic func_76128_c : (D)I
    //   125: istore #6
    //   127: aload_1
    //   128: getfield field_72450_a : D
    //   131: invokestatic func_76128_c : (D)I
    //   134: istore #7
    //   136: aload_1
    //   137: getfield field_72448_b : D
    //   140: invokestatic func_76128_c : (D)I
    //   143: istore #8
    //   145: aload_1
    //   146: getfield field_72449_c : D
    //   149: invokestatic func_76128_c : (D)I
    //   152: istore #9
    //   154: new net/minecraft/util/math/BlockPos
    //   157: dup
    //   158: iload #7
    //   160: iload #8
    //   162: iload #9
    //   164: invokespecial <init> : (III)V
    //   167: astore #10
    //   169: aload_3
    //   170: aload #10
    //   172: invokevirtual func_180495_p : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;
    //   175: astore #11
    //   177: aload #11
    //   179: aload_3
    //   180: aload #10
    //   182: invokeinterface func_185890_d : (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/AxisAlignedBB;
    //   187: getstatic net/minecraft/block/Block.field_185506_k : Lnet/minecraft/util/math/AxisAlignedBB;
    //   190: if_acmpeq -> 233
    //   193: aload #11
    //   195: invokeinterface func_177230_c : ()Lnet/minecraft/block/Block;
    //   200: invokevirtual func_180664_k : ()Lnet/minecraft/util/BlockRenderLayer;
    //   203: getstatic net/minecraft/util/BlockRenderLayer.SOLID : Lnet/minecraft/util/BlockRenderLayer;
    //   206: if_acmpne -> 233
    //   209: goto -> 216
    //   212: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   215: athrow
    //   216: aload #11
    //   218: aload_3
    //   219: aload #10
    //   221: aload_1
    //   222: aload_2
    //   223: invokeinterface func_185910_a : (Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/RayTraceResult;
    //   228: areturn
    //   229: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   232: athrow
    //   233: sipush #200
    //   236: istore #12
    //   238: iload #12
    //   240: iinc #12, -1
    //   243: iflt -> 1010
    //   246: aload_1
    //   247: getfield field_72450_a : D
    //   250: invokestatic isNaN : (D)Z
    //   253: ifne -> 297
    //   256: goto -> 263
    //   259: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   262: athrow
    //   263: aload_1
    //   264: getfield field_72448_b : D
    //   267: invokestatic isNaN : (D)Z
    //   270: ifne -> 297
    //   273: goto -> 280
    //   276: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   279: athrow
    //   280: aload_1
    //   281: getfield field_72449_c : D
    //   284: invokestatic isNaN : (D)Z
    //   287: ifeq -> 303
    //   290: goto -> 297
    //   293: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   296: athrow
    //   297: aconst_null
    //   298: areturn
    //   299: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   302: athrow
    //   303: iload #7
    //   305: iload #4
    //   307: if_icmpne -> 344
    //   310: iload #8
    //   312: iload #5
    //   314: if_icmpne -> 344
    //   317: goto -> 324
    //   320: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   323: athrow
    //   324: iload #9
    //   326: iload #6
    //   328: if_icmpne -> 344
    //   331: goto -> 338
    //   334: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   337: athrow
    //   338: aconst_null
    //   339: areturn
    //   340: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   343: athrow
    //   344: iconst_1
    //   345: istore #13
    //   347: iconst_1
    //   348: istore #14
    //   350: iconst_1
    //   351: istore #15
    //   353: ldc2_w 999.0
    //   356: dstore #16
    //   358: ldc2_w 999.0
    //   361: dstore #18
    //   363: ldc2_w 999.0
    //   366: dstore #20
    //   368: iload #4
    //   370: iload #7
    //   372: if_icmple -> 385
    //   375: iload #7
    //   377: i2d
    //   378: dconst_1
    //   379: dadd
    //   380: dstore #16
    //   382: goto -> 405
    //   385: iload #4
    //   387: iload #7
    //   389: if_icmpge -> 402
    //   392: iload #7
    //   394: i2d
    //   395: dconst_0
    //   396: dadd
    //   397: dstore #16
    //   399: goto -> 405
    //   402: iconst_0
    //   403: istore #13
    //   405: iload #5
    //   407: iload #8
    //   409: if_icmple -> 422
    //   412: iload #8
    //   414: i2d
    //   415: dconst_1
    //   416: dadd
    //   417: dstore #18
    //   419: goto -> 442
    //   422: iload #5
    //   424: iload #8
    //   426: if_icmpge -> 439
    //   429: iload #8
    //   431: i2d
    //   432: dconst_0
    //   433: dadd
    //   434: dstore #18
    //   436: goto -> 442
    //   439: iconst_0
    //   440: istore #14
    //   442: iload #6
    //   444: iload #9
    //   446: if_icmple -> 459
    //   449: iload #9
    //   451: i2d
    //   452: dconst_1
    //   453: dadd
    //   454: dstore #20
    //   456: goto -> 479
    //   459: iload #6
    //   461: iload #9
    //   463: if_icmpge -> 476
    //   466: iload #9
    //   468: i2d
    //   469: dconst_0
    //   470: dadd
    //   471: dstore #20
    //   473: goto -> 479
    //   476: iconst_0
    //   477: istore #15
    //   479: ldc2_w 999.0
    //   482: dstore #22
    //   484: ldc2_w 999.0
    //   487: dstore #24
    //   489: ldc2_w 999.0
    //   492: dstore #26
    //   494: aload_2
    //   495: getfield field_72450_a : D
    //   498: aload_1
    //   499: getfield field_72450_a : D
    //   502: dsub
    //   503: dstore #28
    //   505: aload_2
    //   506: getfield field_72448_b : D
    //   509: aload_1
    //   510: getfield field_72448_b : D
    //   513: dsub
    //   514: dstore #30
    //   516: aload_2
    //   517: getfield field_72449_c : D
    //   520: aload_1
    //   521: getfield field_72449_c : D
    //   524: dsub
    //   525: dstore #32
    //   527: iload #13
    //   529: ifeq -> 544
    //   532: dload #16
    //   534: aload_1
    //   535: getfield field_72450_a : D
    //   538: dsub
    //   539: dload #28
    //   541: ddiv
    //   542: dstore #22
    //   544: iload #14
    //   546: ifeq -> 561
    //   549: dload #18
    //   551: aload_1
    //   552: getfield field_72448_b : D
    //   555: dsub
    //   556: dload #30
    //   558: ddiv
    //   559: dstore #24
    //   561: iload #15
    //   563: ifeq -> 578
    //   566: dload #20
    //   568: aload_1
    //   569: getfield field_72449_c : D
    //   572: dsub
    //   573: dload #32
    //   575: ddiv
    //   576: dstore #26
    //   578: dload #22
    //   580: ldc2_w -0.0
    //   583: dcmpl
    //   584: ifne -> 592
    //   587: ldc2_w -1.0E-4
    //   590: dstore #22
    //   592: dload #24
    //   594: ldc2_w -0.0
    //   597: dcmpl
    //   598: ifne -> 606
    //   601: ldc2_w -1.0E-4
    //   604: dstore #24
    //   606: dload #26
    //   608: ldc2_w -0.0
    //   611: dcmpl
    //   612: ifne -> 620
    //   615: ldc2_w -1.0E-4
    //   618: dstore #26
    //   620: dload #22
    //   622: dload #24
    //   624: dcmpg
    //   625: ifge -> 705
    //   628: dload #22
    //   630: dload #26
    //   632: dcmpg
    //   633: ifge -> 705
    //   636: goto -> 643
    //   639: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   642: athrow
    //   643: iload #4
    //   645: iload #7
    //   647: if_icmple -> 667
    //   650: goto -> 657
    //   653: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   656: athrow
    //   657: getstatic net/minecraft/util/EnumFacing.WEST : Lnet/minecraft/util/EnumFacing;
    //   660: goto -> 670
    //   663: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   666: athrow
    //   667: getstatic net/minecraft/util/EnumFacing.EAST : Lnet/minecraft/util/EnumFacing;
    //   670: astore #34
    //   672: new net/minecraft/util/math/Vec3d
    //   675: dup
    //   676: dload #16
    //   678: aload_1
    //   679: getfield field_72448_b : D
    //   682: dload #30
    //   684: dload #22
    //   686: dmul
    //   687: dadd
    //   688: aload_1
    //   689: getfield field_72449_c : D
    //   692: dload #32
    //   694: dload #22
    //   696: dmul
    //   697: dadd
    //   698: invokespecial <init> : (DDD)V
    //   701: astore_1
    //   702: goto -> 827
    //   705: dload #24
    //   707: dload #26
    //   709: dcmpg
    //   710: ifge -> 775
    //   713: iload #5
    //   715: iload #8
    //   717: if_icmple -> 737
    //   720: goto -> 727
    //   723: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   726: athrow
    //   727: getstatic net/minecraft/util/EnumFacing.DOWN : Lnet/minecraft/util/EnumFacing;
    //   730: goto -> 740
    //   733: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   736: athrow
    //   737: getstatic net/minecraft/util/EnumFacing.UP : Lnet/minecraft/util/EnumFacing;
    //   740: astore #34
    //   742: new net/minecraft/util/math/Vec3d
    //   745: dup
    //   746: aload_1
    //   747: getfield field_72450_a : D
    //   750: dload #28
    //   752: dload #24
    //   754: dmul
    //   755: dadd
    //   756: dload #18
    //   758: aload_1
    //   759: getfield field_72449_c : D
    //   762: dload #32
    //   764: dload #24
    //   766: dmul
    //   767: dadd
    //   768: invokespecial <init> : (DDD)V
    //   771: astore_1
    //   772: goto -> 827
    //   775: iload #6
    //   777: iload #9
    //   779: if_icmple -> 792
    //   782: getstatic net/minecraft/util/EnumFacing.NORTH : Lnet/minecraft/util/EnumFacing;
    //   785: goto -> 795
    //   788: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   791: athrow
    //   792: getstatic net/minecraft/util/EnumFacing.SOUTH : Lnet/minecraft/util/EnumFacing;
    //   795: astore #34
    //   797: new net/minecraft/util/math/Vec3d
    //   800: dup
    //   801: aload_1
    //   802: getfield field_72450_a : D
    //   805: dload #28
    //   807: dload #26
    //   809: dmul
    //   810: dadd
    //   811: aload_1
    //   812: getfield field_72448_b : D
    //   815: dload #30
    //   817: dload #26
    //   819: dmul
    //   820: dadd
    //   821: dload #20
    //   823: invokespecial <init> : (DDD)V
    //   826: astore_1
    //   827: aload_1
    //   828: getfield field_72450_a : D
    //   831: invokestatic func_76128_c : (D)I
    //   834: aload #34
    //   836: getstatic net/minecraft/util/EnumFacing.EAST : Lnet/minecraft/util/EnumFacing;
    //   839: if_acmpne -> 850
    //   842: iconst_1
    //   843: goto -> 851
    //   846: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   849: athrow
    //   850: iconst_0
    //   851: isub
    //   852: istore #7
    //   854: aload_1
    //   855: getfield field_72448_b : D
    //   858: invokestatic func_76128_c : (D)I
    //   861: aload #34
    //   863: getstatic net/minecraft/util/EnumFacing.UP : Lnet/minecraft/util/EnumFacing;
    //   866: if_acmpne -> 877
    //   869: iconst_1
    //   870: goto -> 878
    //   873: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   876: athrow
    //   877: iconst_0
    //   878: isub
    //   879: istore #8
    //   881: aload_1
    //   882: getfield field_72449_c : D
    //   885: invokestatic func_76128_c : (D)I
    //   888: aload #34
    //   890: getstatic net/minecraft/util/EnumFacing.SOUTH : Lnet/minecraft/util/EnumFacing;
    //   893: if_acmpne -> 904
    //   896: iconst_1
    //   897: goto -> 905
    //   900: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   903: athrow
    //   904: iconst_0
    //   905: isub
    //   906: istore #9
    //   908: new net/minecraft/util/math/BlockPos
    //   911: dup
    //   912: iload #7
    //   914: iload #8
    //   916: iload #9
    //   918: invokespecial <init> : (III)V
    //   921: astore #10
    //   923: aload_3
    //   924: aload #10
    //   926: invokevirtual func_180495_p : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;
    //   929: astore #35
    //   931: aload #35
    //   933: invokeinterface func_185904_a : ()Lnet/minecraft/block/material/Material;
    //   938: getstatic net/minecraft/block/material/Material.field_151567_E : Lnet/minecraft/block/material/Material;
    //   941: if_acmpeq -> 967
    //   944: aload #35
    //   946: aload_3
    //   947: aload #10
    //   949: invokeinterface func_185890_d : (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/AxisAlignedBB;
    //   954: getstatic net/minecraft/block/Block.field_185506_k : Lnet/minecraft/util/math/AxisAlignedBB;
    //   957: if_acmpeq -> 1007
    //   960: goto -> 967
    //   963: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   966: athrow
    //   967: aload #35
    //   969: invokeinterface func_177230_c : ()Lnet/minecraft/block/Block;
    //   974: invokevirtual func_180664_k : ()Lnet/minecraft/util/BlockRenderLayer;
    //   977: getstatic net/minecraft/util/BlockRenderLayer.SOLID : Lnet/minecraft/util/BlockRenderLayer;
    //   980: if_acmpne -> 1007
    //   983: goto -> 990
    //   986: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   989: athrow
    //   990: aload #35
    //   992: aload_3
    //   993: aload #10
    //   995: aload_1
    //   996: aload_2
    //   997: invokeinterface func_185910_a : (Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;)Lnet/minecraft/util/math/RayTraceResult;
    //   1002: areturn
    //   1003: invokestatic b : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   1006: athrow
    //   1007: goto -> 238
    //   1010: aconst_null
    //   1011: areturn
    // Exception table:
    //   from	to	target	type
    //   0	20	23	java/lang/IllegalStateException
    //   10	37	40	java/lang/IllegalStateException
    //   27	46	46	java/lang/IllegalStateException
    //   50	70	73	java/lang/IllegalStateException
    //   60	87	90	java/lang/IllegalStateException
    //   77	96	96	java/lang/IllegalStateException
    //   177	209	212	java/lang/IllegalStateException
    //   193	229	229	java/lang/IllegalStateException
    //   238	256	259	java/lang/IllegalStateException
    //   246	273	276	java/lang/IllegalStateException
    //   263	290	293	java/lang/IllegalStateException
    //   280	299	299	java/lang/IllegalStateException
    //   303	317	320	java/lang/IllegalStateException
    //   310	331	334	java/lang/IllegalStateException
    //   324	340	340	java/lang/IllegalStateException
    //   620	636	639	java/lang/IllegalStateException
    //   628	650	653	java/lang/IllegalStateException
    //   643	663	663	java/lang/IllegalStateException
    //   705	720	723	java/lang/IllegalStateException
    //   713	733	733	java/lang/IllegalStateException
    //   775	788	788	java/lang/IllegalStateException
    //   827	846	846	java/lang/IllegalStateException
    //   854	873	873	java/lang/IllegalStateException
    //   881	900	900	java/lang/IllegalStateException
    //   931	960	963	java/lang/IllegalStateException
    //   944	983	986	java/lang/IllegalStateException
    //   967	1003	1003	java/lang/IllegalStateException
  }
  
  private static Exception b(Exception paramException) {
    return paramException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\d_.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */