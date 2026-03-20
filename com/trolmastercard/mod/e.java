package com.trolmastercard.sexmod;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.opengl.GL11;

public class e extends Render<al> {
  static final ResourceLocation g = new ResourceLocation("sexmod", "textures/entity/pyrocinical/standing.png");
  
  static final ResourceLocation f = new ResourceLocation("sexmod", "textures/entity/pyrocinical/praising.png");
  
  static final ResourceLocation a = new ResourceLocation("sexmod", "textures/entity/pyrocinical/walking1.png");
  
  static final ResourceLocation b = new ResourceLocation("sexmod", "textures/entity/pyrocinical/walking2.png");
  
  static final String e = "textures/entity/pyrocinical/fat/";
  
  static final int j = 30;
  
  static final float c = 1.4F;
  
  static final float h = 0.75F;
  
  Minecraft d = Minecraft.func_71410_x();
  
  ResourceLocation k = null;
  
  long i = 0L;
  
  public e(RenderManager paramRenderManager) {
    super(paramRenderManager);
  }
  
  @Nullable
  protected ResourceLocation a(al paramal) {
    return null;
  }
  
  public void a(al paramal, double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat1, float paramFloat2) {
    GL11.glDisable(2896);
    GlStateManager.func_179141_d();
    GlStateManager.func_179147_l();
    GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
    OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0F, 240.0F);
    EntityPlayerSP entityPlayerSP = this.d.field_71439_g;
    Vec3d vec3d1 = b6.a(new Vec3d(paramal.field_70142_S, paramal.field_70137_T, paramal.field_70136_U), paramal.func_174791_d(), paramFloat2);
    Vec3d vec3d2 = b6.a(new Vec3d(((EntityPlayer)entityPlayerSP).field_70142_S, ((EntityPlayer)entityPlayerSP).field_70137_T, ((EntityPlayer)entityPlayerSP).field_70136_U), entityPlayerSP.func_174791_d(), paramFloat2);
    Vec3d vec3d3 = vec3d1.func_178788_d(vec3d2);
    ResourceLocation resourceLocation = a(paramal, Math.abs(vec3d3.field_72450_a) + Math.abs(vec3d3.field_72448_b) + Math.abs(vec3d3.field_72449_c));
    this.d.field_71446_o.func_110577_a(resourceLocation);
    GlStateManager.func_179094_E();
    GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, b(paramal, paramFloat2));
    GlStateManager.func_179137_b(vec3d3.field_72450_a, vec3d3.field_72448_b + a(resourceLocation), vec3d3.field_72449_c);
    GlStateManager.func_179114_b(180.0F - this.field_76990_c.field_78735_i, 0.0F, 1.0F, 0.0F);
    float f = 1.4F + a(paramal, paramFloat2);
    GlStateManager.func_179152_a(f, f, f);
    Tessellator tessellator = Tessellator.func_178181_a();
    BufferBuilder bufferBuilder = tessellator.func_178180_c();
    bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
    bufferBuilder.func_181662_b(-1.0D, 0.0D, 0.0D).func_187315_a(0.0D, 1.0D).func_181675_d();
    bufferBuilder.func_181662_b(1.0D, 0.0D, 0.0D).func_187315_a(1.0D, 1.0D).func_181675_d();
    bufferBuilder.func_181662_b(1.0D, 2.0D, 0.0D).func_187315_a(1.0D, 0.0D).func_181675_d();
    bufferBuilder.func_181662_b(-1.0D, 2.0D, 0.0D).func_187315_a(0.0D, 0.0D).func_181675_d();
    tessellator.func_78381_a();
    GlStateManager.func_179121_F();
    GL11.glEnable(2896);
    GlStateManager.func_179118_c();
    OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, OpenGlHelper.lastBrightnessX, OpenGlHelper.lastBrightnessY);
    long l = System.currentTimeMillis();
    try {
      if (this.k != f)
        try {
          if (resourceLocation == f)
            try {
              if (l > this.i + 60000L) {
                this.d.field_71439_g.func_184185_a(c.MISC_PYRO[0], 1.0F, 1.0F);
                this.i = l;
              } 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            }  
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.k = resourceLocation;
  }
  
  ResourceLocation a(al paramal, double paramDouble) {
    try {
      if (paramal.a != -1)
        return new ResourceLocation("sexmod", String.format("%s%s.png", new Object[] { "textures/entity/pyrocinical/fat/", Integer.valueOf(b(paramal)) })); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramDouble < 3.0D)
        return f; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Vec3d vec3d = (new Vec3d(paramal.field_70142_S, paramal.field_70137_T, paramal.field_70136_U)).func_178788_d(paramal.func_174791_d());
    try {
      if (Math.abs(vec3d.field_72450_a) + Math.abs(vec3d.field_72448_b) + Math.abs(vec3d.field_72449_c) == 0.0D)
        return g; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (Math.sin((this.d.field_71439_g.field_70173_aa * 0.75F)) > 0.0D) ? a : b;
  }
  
  double a(ResourceLocation paramResourceLocation) {
    try {
      if (!a.equals(paramResourceLocation))
        try {
          if (!b.equals(paramResourceLocation))
            return 0.0D; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return Math.sin((this.d.field_71439_g.field_70173_aa * 0.75F)) * 0.10000000149011612D;
  }
  
  int b(al paramal) {
    try {
      if (paramal.a == -1)
        return 0; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (int)be.b((this.d.field_71439_g.field_70173_aa - paramal.a), 1.0F, 30.0F);
  }
  
  float a(al paramal, float paramFloat) {
    try {
      if (paramal.a == -1)
        return 0.0F; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    int i = b(paramal);
    try {
      if (i == 30)
        return 1.0F; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (i + paramFloat) / 30.0F;
  }
  
  float b(al paramal, float paramFloat) {
    try {
      if (paramal.a == -1)
        return 1.0F; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (this.d.field_71439_g.field_70173_aa - paramal.a > 120)
        return 0.0F; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    byte b = 90;
    float f1 = be.b((this.d.field_71439_g.field_70173_aa - paramal.a), b, 120.0F) - b;
    float f2 = (f1 + paramFloat) / 30.0F;
    return 1.0F - f2;
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\e.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */