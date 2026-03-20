package com.trolmastercard.sexmod;

import java.io.IOException;
import java.util.HashSet;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.opengl.GL11;
import software.bernie.geckolib3.core.processor.IBone;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoCube;
import software.bernie.geckolib3.geo.render.built.GeoModel;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class da extends d_<f_> implements c3 {
  public static final int D = 14;
  
  public static final HashSet<String> E = new a();
  
  public static final f7 y = new f7(0.0F, 0.0F, 0.0F);
  
  static final gv H = new gv(152, 45, 62, 255);
  
  static final gv I = new gv(84, 66, 88, 255);
  
  static final bm C = new bm(0.25F, 0.125F);
  
  static final bm x = new bm(0.375F, 0.125F);
  
  static final float F = 0.125F;
  
  static final ResourceLocation w = new ResourceLocation("sexmod", "textures/star.png");
  
  static final int v = 105;
  
  static final int A = 125;
  
  static final float B = 0.0296875F;
  
  static final float J = 0.06484375F;
  
  static final float z = 0.026124999F;
  
  static final float u = 0.0570625F;
  
  static final ef.b G;
  
  static final ef.b t;
  
  boolean r = false;
  
  float s = 0.0F;
  
  public da(RenderManager paramRenderManager, AnimatedGeoModel<f_> paramAnimatedGeoModel, double paramDouble) {
    super(paramRenderManager, paramAnimatedGeoModel, paramDouble);
  }
  
  @Nullable
  protected f7 a(f_ paramf_) {
    try {
      if (paramf_.field_70170_p instanceof gj)
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramf_.bb)
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return y;
  }
  
  public HashSet<String> a() {
    try {
      if (!this.r) {
        E.addAll(gx.a);
        E.addAll(dh.B);
        this.r = true;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return E;
  }
  
  protected void b(Tessellator paramTessellator, BufferBuilder paramBufferBuilder, em paramem, f7 paramf7, float paramFloat) {
    a(paramTessellator, paramBufferBuilder, paramem, paramf7, paramFloat);
  }
  
  protected void b(f_ paramf_) {
    try {
      if (paramf_.y() != fp.MASTERBATE)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f = paramf_.I().floatValue();
    paramf_.field_70177_z = f;
    paramf_.field_70760_ar = f;
    paramf_.field_70761_aq = f;
    paramf_.field_70758_at = f;
    paramf_.field_70759_as = f;
  }
  
  public void a(f_ paramf_, double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat1, float paramFloat2) {
    Vec3d vec3d = a(paramf_, paramFloat2);
    try {
      if (vec3d != null)
        paramf_.a(vec3d); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      paramf_.aG = vec3d;
      f_.a(paramf_, paramFloat2);
      d(paramf_);
      c(paramf_);
      super.a(paramf_, paramDouble1, paramDouble2, paramDouble3, paramFloat1, paramFloat2);
      a(paramf_, paramFloat2);
      if (paramf_.b())
        dh.a(paramf_, paramFloat2); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  void c(f_ paramf_) {
    try {
      if (paramf_.y() != fp.RAPE_CHARGE)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    paramf_.field_70761_aq = paramf_.I().floatValue();
    paramf_.field_70760_ar = paramf_.field_70761_aq;
  }
  
  void d(f_ paramf_) {
    try {
      if (!((Boolean)paramf_.func_184212_Q().func_187225_a(f_.bP)).booleanValue())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Vec3d vec3d1 = new Vec3d(paramf_.field_70142_S, paramf_.field_70137_T, paramf_.field_70136_U);
    Vec3d vec3d2 = paramf_.func_174791_d().func_178788_d(vec3d1);
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    boolean bool = (Math.abs(vec3d2.field_72450_a) + Math.abs(vec3d2.field_72449_c) < 0.05000000074505806D) ? true : false;
    try {
      if (bool) {
        paramf_.field_70761_aq = this.s;
        paramf_.field_70760_ar = this.s;
      } else {
        float f = (float)(gc.b(Math.atan2(vec3d2.field_72449_c, vec3d2.field_72450_a)) - 90.0D);
        paramf_.field_70761_aq = f;
        paramf_.field_70760_ar = f;
        this.s = f;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  @Nullable
  public static Vec3d a(f_ paramf_, float paramFloat) {
    float f = paramf_.az();
    try {
      if (f == -1.0F) {
        paramf_.af = -1L;
        paramf_.aH = -1L;
        return null;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityLivingBase entityLivingBase = paramf_.M();
    try {
      if (entityLivingBase == null)
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Vec3d vec3d = b6.a(new Vec3d(entityLivingBase.field_70169_q, entityLivingBase.field_70167_r, entityLivingBase.field_70166_s), entityLivingBase.func_174791_d(), paramFloat);
    try {
      if (f == 24.0F)
        try {
          if (paramf_.af == -1L) {
            paramf_.af = i.field_71441_e.func_82737_E();
            paramf_.aH = paramf_.af + 8L;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    if (be.a(f, 24.0D, 32.0D)) {
      Vec3d vec3d1 = ck.a(new Vec3d(0.0D, 0.0D, 3.0D), paramf_.I().floatValue() + 180.0F);
      Vec3d vec3d2 = paramf_.B();
      Vec3d vec3d3 = vec3d.func_72441_c(0.0D, entityLivingBase.func_70047_e(), 0.0D).func_178787_e(vec3d1);
      float f1 = ((float)i.field_71441_e.func_82737_E() + paramFloat - (float)paramf_.af) / (float)(paramf_.aH - paramf_.af);
      return b6.a(vec3d2, vec3d3, f1);
    } 
    if (be.a(f, 32.0D, 54.0D)) {
      Vec3d vec3d1 = ck.a(new Vec3d(0.0D, 0.0D, 1.5D), paramf_.I().floatValue() + 180.0F);
      return vec3d.func_178787_e(vec3d1);
    } 
    return null;
  }
  
  public static void a(em paramem, float paramFloat) {
    EntityPlayerSP entityPlayerSP = i.field_71439_g;
    try {
      if (entityPlayerSP == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Tessellator tessellator = Tessellator.func_178181_a();
    BufferBuilder bufferBuilder = tessellator.func_178180_c();
    GlStateManager.func_179094_E();
    af.a(i, paramem, paramFloat);
    i.func_110434_K().func_110577_a(e);
    GlStateManager.func_179129_p();
    GlStateManager.func_179140_f();
    a(paramem, bufferBuilder, tessellator, b6.a(paramem.field_70760_ar, paramem.field_70761_aq, paramFloat));
    b(paramem, bufferBuilder, tessellator, paramFloat);
    a(paramem, bufferBuilder, tessellator);
    GlStateManager.func_179121_F();
    GlStateManager.func_179089_o();
    GlStateManager.func_179145_e();
  }
  
  static void b(em paramem, BufferBuilder paramBufferBuilder, Tessellator paramTessellator, float paramFloat) {
    try {
      if (!(paramem instanceof f_))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!((Boolean)paramem.func_184212_Q().func_187225_a(f_.bP)).booleanValue())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (((Boolean)paramem.func_184212_Q().func_187225_a(f_.L)).booleanValue())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    GlStateManager.func_179094_E();
    Vec3d vec3d = paramem.b("stars");
    GlStateManager.func_179137_b(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    float f1 = (float)i.field_71441_e.func_82737_E() + paramFloat;
    float f2 = (float)(Math.sin(f1 * 0.2D) * 5.0D);
    float f3 = (float)(Math.cos(f1 * 0.2D) * 5.0D);
    float f4 = (float)(f1 * 3.0D);
    GlStateManager.func_179114_b(f2, 1.0F, 0.0F, 0.0F);
    GlStateManager.func_179114_b(f4, 0.0F, 1.0F, 0.0F);
    GlStateManager.func_179114_b(f3, 0.0F, 0.0F, 1.0F);
    float f5 = gc.c(9.0D);
    f7 f71 = f_.aa;
    i.func_110434_K().func_110577_a(e);
    paramBufferBuilder.func_181668_a(3, DefaultVertexFormats.field_181709_i);
    GlStateManager.func_187441_d(a(paramem, paramFloat, 1.0F, 3.0F));
    float f6;
    for (f6 = 0.0F; f6 < 6.283185307179586D; f6 += f5) {
      double d1 = Math.sin(f6) * 0.30000001192092896D;
      double d2 = Math.cos(f6) * 0.30000001192092896D;
      paramBufferBuilder.func_181662_b(d1, 0.0D, d2).func_187315_a(0.0D, 0.0D).func_181666_a(f71.a, f71.c, f71.b, 1.0F).func_181675_d();
    } 
    paramTessellator.func_78381_a();
    i.func_110434_K().func_110577_a(w);
    paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
    f5 = gc.c(60.0D);
    for (f6 = 0.0F; f6 < 6.283185307179586D; f6 += f5) {
      double d1 = Math.sin(f6) * 0.30000001192092896D;
      double d2 = Math.cos(f6) * 0.30000001192092896D;
      paramBufferBuilder.func_181662_b(d1 - 0.10000000149011612D, 0.10000000149011612D, d2).func_187315_a(0.0D, 0.0D).func_181666_a(1.0F, 1.0F, 1.0F, 1.0F).func_181675_d();
      paramBufferBuilder.func_181662_b(d1 + 0.10000000149011612D, 0.10000000149011612D, d2).func_187315_a(1.0D, 0.0D).func_181666_a(1.0F, 1.0F, 1.0F, 1.0F).func_181675_d();
      paramBufferBuilder.func_181662_b(d1 + 0.10000000149011612D, -0.10000000149011612D, d2).func_187315_a(1.0D, 1.0D).func_181666_a(1.0F, 1.0F, 1.0F, 1.0F).func_181675_d();
      paramBufferBuilder.func_181662_b(d1 - 0.10000000149011612D, -0.10000000149011612D, d2).func_187315_a(0.0D, 1.0D).func_181666_a(1.0F, 1.0F, 1.0F, 1.0F).func_181675_d();
    } 
    paramTessellator.func_78381_a();
    GlStateManager.func_179121_F();
  }
  
  static void a(em paramem, BufferBuilder paramBufferBuilder, Tessellator paramTessellator, float paramFloat) {
    try {
      if (paramem.y() == fp.GIVE_COIN)
        try {
          if (fp.GIVE_COIN.ticksPlaying[1] > 100)
            return; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
    Vec3d[][] arrayOfVec3d1 = af.a(paramem, paramFloat, "hairStrandStartR", "hairStrandMidR", "hairStrandEndR", 0.0296875F, 0.06484375F, 0.026124999F, 0.0570625F, "head");
    Vec3d[][] arrayOfVec3d2 = af.a(paramem, paramFloat, "hairStrandStartL", "hairStrandMidL", "hairStrandEndL", 0.0296875F, 0.06484375F, 0.026124999F, 0.0570625F, "head");
    af.a(paramBufferBuilder, arrayOfVec3d1, I);
    af.a(paramBufferBuilder, arrayOfVec3d2, I);
    paramTessellator.func_78381_a();
  }
  
  static void a(em paramem, BufferBuilder paramBufferBuilder, Tessellator paramTessellator) {
    try {
      if (!((b7)paramem).a())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    i.func_110434_K().func_110577_a(cb.h);
    Vec3d[] arrayOfVec3d1 = new Vec3d[14];
    Vec3d[] arrayOfVec3d2 = new Vec3d[14];
    byte b1 = 0;
    try {
      while (b1 < 14) {
        arrayOfVec3d1[b1] = paramem.b("wingRV" + b1);
        arrayOfVec3d2[b1] = paramem.b("wingLV" + b1);
        b1++;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    a(paramBufferBuilder, paramTessellator, arrayOfVec3d1);
    a(paramBufferBuilder, paramTessellator, arrayOfVec3d2);
  }
  
  static void a(BufferBuilder paramBufferBuilder, Tessellator paramTessellator, Vec3d[] paramArrayOfVec3d) {
    paramBufferBuilder.func_181668_a(4, DefaultVertexFormats.field_181709_i);
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d[0]).field_72450_a, (paramArrayOfVec3d[0]).field_72448_b, (paramArrayOfVec3d[0]).field_72449_c).func_187315_a(C.c, C.a).func_181669_b(255, 255, 255, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d[1]).field_72450_a, (paramArrayOfVec3d[1]).field_72448_b, (paramArrayOfVec3d[1]).field_72449_c).func_187315_a((C.c + 0.125F), C.a).func_181669_b(255, 255, 255, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d[2]).field_72450_a, (paramArrayOfVec3d[2]).field_72448_b, (paramArrayOfVec3d[2]).field_72449_c).func_187315_a((C.c + 0.125F), (C.a + 0.125F)).func_181669_b(255, 255, 255, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d[11]).field_72450_a, (paramArrayOfVec3d[11]).field_72448_b, (paramArrayOfVec3d[11]).field_72449_c).func_187315_a(C.c, C.a).func_181669_b(255, 255, 255, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d[12]).field_72450_a, (paramArrayOfVec3d[12]).field_72448_b, (paramArrayOfVec3d[12]).field_72449_c).func_187315_a((C.c + 0.125F), C.a).func_181669_b(255, 255, 255, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d[13]).field_72450_a, (paramArrayOfVec3d[13]).field_72448_b, (paramArrayOfVec3d[13]).field_72449_c).func_187315_a((C.c + 0.125F), (C.a + 0.125F)).func_181669_b(255, 255, 255, 255).func_181675_d();
    paramTessellator.func_78381_a();
    paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d[3]).field_72450_a, (paramArrayOfVec3d[3]).field_72448_b, (paramArrayOfVec3d[3]).field_72449_c).func_187315_a(x.c, (x.a + 0.125F)).func_181669_b(255, 255, 255, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d[4]).field_72450_a, (paramArrayOfVec3d[4]).field_72448_b, (paramArrayOfVec3d[4]).field_72449_c).func_187315_a(x.c, x.a).func_181669_b(255, 255, 255, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d[5]).field_72450_a, (paramArrayOfVec3d[5]).field_72448_b, (paramArrayOfVec3d[5]).field_72449_c).func_187315_a((x.c + 0.125F), x.a).func_181669_b(255, 255, 255, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d[6]).field_72450_a, (paramArrayOfVec3d[6]).field_72448_b, (paramArrayOfVec3d[6]).field_72449_c).func_187315_a((x.c + 0.125F), (x.a + 0.125F)).func_181669_b(255, 255, 255, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d[7]).field_72450_a, (paramArrayOfVec3d[7]).field_72448_b, (paramArrayOfVec3d[7]).field_72449_c).func_187315_a(x.c, (x.a + 0.125F)).func_181669_b(255, 255, 255, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d[8]).field_72450_a, (paramArrayOfVec3d[8]).field_72448_b, (paramArrayOfVec3d[8]).field_72449_c).func_187315_a(x.c, x.a).func_181669_b(255, 255, 255, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d[9]).field_72450_a, (paramArrayOfVec3d[9]).field_72448_b, (paramArrayOfVec3d[9]).field_72449_c).func_187315_a((x.c + 0.125F), x.a).func_181669_b(255, 255, 255, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d[10]).field_72450_a, (paramArrayOfVec3d[10]).field_72448_b, (paramArrayOfVec3d[10]).field_72449_c).func_187315_a((x.c + 0.125F), (x.a + 0.125F)).func_181669_b(255, 255, 255, 255).func_181675_d();
    paramTessellator.func_78381_a();
  }
  
  protected void a(GeoModel paramGeoModel, BufferBuilder paramBufferBuilder, f_ paramf_, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5) {
    GeoBone geoBone1 = paramGeoModel.topLevelBones.get(0);
    GeoBone geoBone2 = null;
    GeoBone geoBone3 = null;
    GeoBone geoBone4 = null;
    GeoBone geoBone5 = null;
    for (GeoBone geoBone : geoBone1.childBones) {
      String str = geoBone.getName();
      byte b1 = -1;
      try {
        switch (str.hashCode()) {
          case 109761491:
            if (str.equals("steve"))
              b1 = 0; 
            break;
          case 3029410:
            if (str.equals("body"))
              b1 = 1; 
            break;
          case 3059345:
            if (str.equals("coin"))
              b1 = 2; 
            break;
          case 93911760:
            if (str.equals("body2"))
              b1 = 3; 
            break;
        } 
      } catch (IOException iOException) {
        throw a(null);
      } 
      switch (b1) {
        case 0:
          geoBone4 = geoBone;
        case 1:
          geoBone2 = geoBone;
        case 2:
          geoBone3 = geoBone;
        case 3:
          geoBone5 = geoBone;
      } 
    } 
    MATRIX_STACK.push();
    MATRIX_STACK.translate(geoBone1);
    MATRIX_STACK.moveToPivot(geoBone1);
    MATRIX_STACK.rotate(geoBone1);
    MATRIX_STACK.scale(geoBone1);
    MATRIX_STACK.moveBackFromPivot(geoBone1);
    renderRecursively(paramBufferBuilder, geoBone2, paramFloat1, paramFloat2, paramFloat3, paramFloat4);
    Tessellator.func_178181_a().func_78381_a();
    a(paramBufferBuilder, geoBone3, paramf_, paramFloat5);
    paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
    try {
      (Minecraft.func_71410_x()).field_71446_o.func_110577_a(d(this.j));
    } catch (IOException iOException) {
      iOException.printStackTrace();
    } 
    try {
      renderRecursively(paramBufferBuilder, geoBone4, paramFloat1, paramFloat2, paramFloat3, this.j.v());
      Tessellator.func_178181_a().func_78381_a();
      if (geoBone5 != null) {
        paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
        (Minecraft.func_71410_x()).field_71446_o.func_110577_a(ce.j);
        renderRecursively(paramBufferBuilder, geoBone5, paramFloat1, paramFloat2, paramFloat3, this.j.v());
        Tessellator.func_178181_a().func_78381_a();
      } 
    } catch (IOException iOException) {
      throw a(null);
    } 
    MATRIX_STACK.pop();
  }
  
  protected void a(BufferBuilder paramBufferBuilder, String paramString, GeoBone paramGeoBone) {
    String str = paramString;
    byte b1 = -1;
    try {
      switch (str.hashCode()) {
        case -129402903:
          if (str.equals("hairBack"))
            b1 = 0; 
          break;
        case 1851354257:
          if (str.equals("hairDownSideL"))
            b1 = 1; 
          break;
        case 1851354263:
          if (str.equals("hairDownSideR"))
            b1 = 2; 
          break;
        case 3198432:
          if (str.equals("head"))
            b1 = 3; 
          break;
        case -791821796:
          if (str.equals("weapon"))
            b1 = 4; 
          break;
        case -868095228:
          if (str.equals("tongue"))
            b1 = 5; 
          break;
        case -1304612943:
          if (str.equals("mangTongue"))
            b1 = 6; 
          break;
        case 99151443:
          if (str.equals("head3"))
            b1 = 7; 
          break;
        case 100470425:
          if (str.equals("irisL"))
            b1 = 8; 
          break;
        case 100470431:
          if (str.equals("irisR"))
            b1 = 9; 
          break;
        case 1358970225:
          if (str.equals("irsisFaceR2"))
            b1 = 10; 
          break;
        case 1358970226:
          if (str.equals("irsisFaceR3"))
            b1 = 11; 
          break;
        case 3002736:
          if (str.equals("armL"))
            b1 = 12; 
          break;
        case 3002742:
          if (str.equals("armR"))
            b1 = 13; 
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      IBone iBone;
      float f1;
      float f2;
      fp fp;
      EntityLivingBase entityLivingBase;
      float f3;
      Vec3d vec3d1;
      Vec3d vec3d2;
      Vec3d vec3d3;
      float f4;
      float f5;
      double d;
      switch (b1) {
        case 0:
          try {
            if (i.func_147113_T())
              break; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          iBone = this.j.b().getBone("head");
          f1 = gc.d(iBone.getRotationX());
          try {
            if (f1 < 0.0F) {
              paramGeoBone.setRotationX(gc.c(-f1));
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          f2 = Math.min(1.0F, f1 / 45.0F);
          paramGeoBone.setRotationX(gc.c(-f1));
          paramGeoBone.setPositionY(paramGeoBone.getPositionY() + f2 * 1.5F);
          break;
        case 1:
        case 2:
          try {
            if (i.func_147113_T())
              break; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          iBone = this.j.b().getBone("head");
          f1 = gc.d(iBone.getRotationX());
          try {
            if (f1 < 0.0F) {
              paramGeoBone.setRotationX(gc.c(-f1 / 2.0F));
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          f2 = Math.min(1.0F, f1 / 45.0F);
          paramGeoBone.setRotationX(gc.c(-f1));
          paramGeoBone.setPositionY(paramGeoBone.getPositionY() + f2);
          break;
        case 3:
          c(paramGeoBone);
          fp = this.j.y();
          try {
            if (fp != fp.FLY)
              try {
                if (fp != fp.ATTACK_SWORD)
                  break; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              }  
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          entityLivingBase = this.j.M();
          try {
            if (entityLivingBase == null)
              break; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          f3 = i.func_184121_ak();
          vec3d1 = b6.a(new Vec3d(this.j.field_70142_S, this.j.field_70137_T, this.j.field_70136_U), this.j.func_174791_d(), f3);
          vec3d2 = b6.a(new Vec3d(entityLivingBase.field_70142_S, entityLivingBase.field_70137_T, entityLivingBase.field_70136_U), this.j.func_174791_d(), f3);
          vec3d3 = vec3d1.func_178788_d(vec3d2);
          f4 = (float)(ck.a(vec3d3, this.j.field_70761_aq)).field_72449_c;
          f1 = (float)Math.atan2(vec3d3.field_72448_b, f4);
          break;
        case 4:
          try {
            if (!this.j.ap)
              break; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          GlStateManager.func_179094_E();
          Tessellator.func_178181_a().func_78381_a();
          p.a(MATRIX_STACK, paramGeoBone);
          GL11.glEnable(2896);
          GlStateManager.func_179139_a(1.5D, 1.0D, 2.0D);
          GlStateManager.func_179137_b(0.0D, 0.0D, 0.05D);
          GlStateManager.func_179114_b(110.0F, 1.0F, 0.0F, 0.0F);
          Minecraft.func_71410_x().func_175597_ag().func_178099_a((EntityLivingBase)this.j, new ItemStack(Items.field_151040_l), ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND);
          func_110776_a(Objects.<ResourceLocation>requireNonNull(getEntityTexture((EntityLivingBase)this.j)));
          paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
          GL11.glDisable(2896);
          GlStateManager.func_179121_F();
          break;
        case 5:
          e(paramBufferBuilder, paramGeoBone);
          break;
        case 6:
          c(paramBufferBuilder, paramGeoBone);
          break;
        case 7:
          d(paramGeoBone);
          break;
        case 8:
        case 9:
          a(paramGeoBone);
          break;
        case 10:
        case 11:
          b(paramGeoBone);
          break;
        case 12:
        case 13:
          try {
            if (this.j.y() != fp.RAPE_CHARGE)
              break; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          entityLivingBase = this.j.M();
          try {
            if (entityLivingBase == null)
              break; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          f5 = this.j.field_70761_aq;
          vec3d3 = entityLivingBase.func_174791_d().func_178788_d(this.j.func_174791_d());
          vec3d3 = ck.a(vec3d3, f5);
          d = -be.b(vec3d3.field_72450_a, -1.0D, 1.0D);
          paramGeoBone.setRotationZ(paramGeoBone.getRotationZ() + gc.c(45.0D * d));
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (this.j.b())
        dh.a(this.j, paramString, paramGeoBone, true); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  void e(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone) {
    try {
      if (fp.a(this.j, new fp[] { fp.PUSSY_LICKING, fp.MASTERBATE_SITTING })) {
        f(paramBufferBuilder, paramGeoBone);
      } else {
        try {
          if (fp.a(this.j, new fp[] { fp.MORNING_BLOWJOB_SLOW }))
            d(paramBufferBuilder, paramGeoBone); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  void c(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone) {
    try {
      if (!fp.a(this.j, new fp[] { fp.MORNING_BLOWJOB_SLOW }))
        try {
          if (!this.j.aD)
            return; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f = this.j.aD ? (1.0F - Math.min(0.29F, fp.a(this.j, i.func_184121_ak())) / 0.29F) : 1.0F;
    a(paramBufferBuilder, paramGeoBone, f);
    func_110776_a(ce.j);
  }
  
  void d(GeoBone paramGeoBone) {
    try {
      if (!fp.a(this.j, new fp[] { fp.MORNING_BLOWJOB_SLOW, fp.MORNING_BLOWJOB_FAST }))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (i.func_147113_T())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f1 = i.field_71439_g.field_70173_aa + i.func_184121_ak();
    float f2 = (float)(Math.sin((f1 * 0.1F)) * 0.10000000149011612D) + 0.2F;
    float f3 = (float)Math.sin((f1 * 0.1F)) * 0.1F;
    try {
      if (fp.a(this.j, new fp[] { fp.MORNING_BLOWJOB_SLOW })) {
        paramGeoBone.setRotationY(paramGeoBone.getRotationY() + f2);
        paramGeoBone.setRotationZ(paramGeoBone.getRotationZ() + f3);
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!this.j.aD)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f4 = 1.0F - Math.min(0.5F, fp.a(this.j, i.func_184121_ak())) / 0.5F;
    paramGeoBone.setRotationY(paramGeoBone.getRotationY() + f2 * f4);
    paramGeoBone.setRotationZ(paramGeoBone.getRotationZ() + f3 * f4);
  }
  
  void c(GeoBone paramGeoBone) {
    try {
      if (!fp.a(this.j, new fp[] { fp.MORNING_BLOWJOB_SLOW, fp.MORNING_BLOWJOB_FAST }))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (i.func_147113_T())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f1 = i.field_71439_g.field_70173_aa + i.func_184121_ak();
    float f2 = (float)Math.sin((f1 * -0.1F)) * 0.1F;
    float f3 = (float)Math.sin((f1 * 0.1F)) * 0.1F;
    try {
      if (fp.a(this.j, new fp[] { fp.MORNING_BLOWJOB_SLOW })) {
        paramGeoBone.setRotationY(paramGeoBone.getRotationY() + f2);
        paramGeoBone.setRotationZ(paramGeoBone.getRotationZ() + f3);
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!this.j.aD)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f4 = Math.min(0.5F, fp.a(this.j, i.func_184121_ak())) / 0.5F;
    paramGeoBone.setRotationY(paramGeoBone.getRotationY() + f2 * f4);
    paramGeoBone.setRotationZ(paramGeoBone.getRotationZ() + f3 * f4);
  }
  
  void a(GeoBone paramGeoBone) {
    try {
      if (!fp.a(this.j, new fp[] { fp.MORNING_BLOWJOB_SLOW }))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (i.func_147113_T())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f = i.field_71439_g.field_70173_aa + i.func_184121_ak();
    paramGeoBone.setPositionX((float)(paramGeoBone.getPositionX() + Math.sin((f * 0.1F)) * -0.10000000149011612D));
  }
  
  void b(GeoBone paramGeoBone) {
    try {
      if (!fp.a(this.j, new fp[] { fp.MORNING_BLOWJOB_SLOW }))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (i.func_147113_T())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f = i.field_71439_g.field_70173_aa + i.func_184121_ak();
    paramGeoBone.setPositionX((float)(paramGeoBone.getPositionX() + Math.sin((f * 0.1F)) * -0.15000000596046448D));
  }
  
  void a(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone, float paramFloat) {
    float f1 = fp.d(this.j, i.func_184121_ak());
    float f2 = paramFloat * (float)(0.019999999552965164D * (-0.4000000059604645D * Math.cos(6.283185307179586D * f1 + 1.05D) + 0.6000000238418579D));
    ef.b b1 = new ef.b(H, 0.0F, 12, f2, (paramInt, paramFloat3) -> paramFloat1 * (float)(Math.cos(6.283185307179586D * paramFloat2 + 0.3499999940395355D + (-0.2F * paramInt)) * -10.0D), (paramInt, paramFloat) -> 0.0F, (paramInt, paramFloat3) -> paramFloat1 * (float)(Math.cos(6.283185307179586D * paramFloat2 + 1.25D + (-0.1F * paramInt)) * -5.0D), 0.03F, 0.005F);
    a(paramBufferBuilder, paramGeoBone, b1);
  }
  
  void d(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone) {
    float f = fp.d(this.j, i.func_184121_ak());
    ef.b b1 = new ef.b(H, 0.0F, 12, 0.02F, (paramInt, paramFloat2) -> (float)(Math.cos(6.283185307179586D * paramFloat1 + (-0.2F * paramInt)) * 15.0D), (paramInt, paramFloat2) -> (float)(Math.cos(6.283185307179586D * paramFloat1 + (-0.2F * paramInt)) * 5.0D), (paramInt, paramFloat) -> 0.0F, 0.03F, 0.005F);
    a(paramBufferBuilder, paramGeoBone, b1);
  }
  
  void f(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone) {
    float f = this.j.b(i.func_184121_ak());
    try {
      if (f == 0.0F) {
        a(paramBufferBuilder, paramGeoBone, G);
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (f == 1.0F) {
        a(paramBufferBuilder, paramGeoBone, t);
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ef.b b1 = G.a();
    b1.g = b6.a(G.g, 0.0F, f);
    b1.e = b6.a(G.e, 0.0F, f);
    a(paramBufferBuilder, paramGeoBone, b1);
  }
  
  void a(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone, ef.b paramb) {
    GlStateManager.func_179094_E();
    Tessellator.func_178181_a().func_78381_a();
    p.a(MATRIX_STACK, paramGeoBone);
    GlStateManager.func_179129_p();
    func_110776_a(e);
    ef.a(paramBufferBuilder, Tessellator.func_178181_a(), i, paramb);
    func_110776_a(Objects.<ResourceLocation>requireNonNull(getEntityTexture((EntityLivingBase)this.j)));
    paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
    GlStateManager.func_179089_o();
    GlStateManager.func_179121_F();
  }
  
  void a(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone, f_ paramf_, float paramFloat) {
    try {
      if (paramf_.y() != fp.GIVE_COIN)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    n = paramBufferBuilder;
    paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
    MATRIX_STACK.push();
    MATRIX_STACK.translate(paramGeoBone);
    MATRIX_STACK.moveToPivot(paramGeoBone);
    MATRIX_STACK.rotate(paramGeoBone);
    MATRIX_STACK.scale(paramGeoBone);
    MATRIX_STACK.moveBackFromPivot(paramGeoBone);
    if (!this.p.contains(paramGeoBone.getName()))
      for (GeoCube geoCube : paramGeoBone.childCubes) {
        MATRIX_STACK.push();
        GlStateManager.func_179094_E();
        this.q = paramGeoBone;
        a(paramBufferBuilder, geoCube, 1.0F, 1.0F, 1.0F, 1.0F, 0.0D);
        GlStateManager.func_179121_F();
        MATRIX_STACK.pop();
      }  
    Tessellator.func_178181_a().func_78381_a();
    GeoBone geoBone = paramGeoBone.childBones.get(0);
    paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
    GL11.glDisable(2896);
    float f1 = be.b(fp.GIVE_COIN.ticksPlaying[1] + paramFloat, 105.0F, 125.0F);
    float f2 = (f1 - 105.0F) / 20.0F;
    float f3 = b6.a(120.0F, 240.0F, f2);
    f7 f71 = b6.a(av.f, av.e, f2);
    float f4 = OpenGlHelper.lastBrightnessX;
    float f5 = OpenGlHelper.lastBrightnessY;
    OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, f3, f3);
    MATRIX_STACK.push();
    MATRIX_STACK.translate(geoBone);
    MATRIX_STACK.moveToPivot(geoBone);
    MATRIX_STACK.rotate(geoBone);
    MATRIX_STACK.scale(geoBone);
    MATRIX_STACK.moveBackFromPivot(geoBone);
    if (!this.p.contains(geoBone.getName()))
      for (GeoCube geoCube : geoBone.childCubes) {
        MATRIX_STACK.push();
        GlStateManager.func_179094_E();
        this.q = geoBone;
        a(paramBufferBuilder, geoCube, f71.a, f71.c, f71.b, 1.0F, 0.0D);
        GlStateManager.func_179121_F();
        MATRIX_STACK.pop();
      }  
    MATRIX_STACK.pop();
    MATRIX_STACK.pop();
    Tessellator.func_178181_a().func_78381_a();
    GL11.glEnable(2896);
    OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, f4, f5);
  }
  
  protected Vec3d a(f_ paramf_, float paramFloat, Vec3d paramVec3d) {
    if (paramf_.y() == fp.RUN) {
      float f = paramf_.I().floatValue();
      paramf_.field_70177_z = f;
      paramf_.field_70760_ar = f;
      paramf_.field_70761_aq = f;
      paramf_.field_70758_at = f;
      paramf_.field_70759_as = f;
    } 
    return paramVec3d;
  }
  
  static {
    G = new ef.b(H, 0.1F, 12, 0.035F, (paramInt, paramFloat) -> (float)(Math.sin(paramFloat * 0.3D + -0.2D * paramInt) * 15.0D), (paramInt, paramFloat) -> (float)(Math.sin(paramFloat * -0.15D + -0.2D * paramInt) * 3.0D), (paramInt, paramFloat) -> 0.0F, 0.03F, 0.005F);
    t = new ef.b(H, 0.0F, 12, 0.0F, (paramInt, paramFloat) -> (float)(Math.sin(paramFloat * 0.3D + -0.2D * paramInt) * 15.0D), (paramInt, paramFloat) -> (float)(Math.sin(paramFloat * -0.15D + -0.2D * paramInt) * 3.0D), (paramInt, paramFloat) -> 0.0F, 0.03F, 0.005F);
  }
  
  private static Exception a(Exception paramException) {
    return paramException;
  }
  
  static class a extends HashSet<String> {
    a() {
      add("static");
      add("turnable");
      add("slip");
      add("boobs");
      add("booty");
      add("vagina");
      add("fuckhole");
      add("futaBallLR");
      add("futaBallLL");
      add("coin");
      add("pentagram");
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\da.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */