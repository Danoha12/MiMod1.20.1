package com.trolmastercard.sexmod;

import java.util.ArrayList;
import java.util.Collection;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec2f;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class dv extends dm {
  static final float E = 8.0F;
  
  static final float K = 1.68F;
  
  static final float M = 5.0F;
  
  static Collection<dv> J = new ArrayList<>();
  
  double C = 0.0D;
  
  double z = 0.0D;
  
  double A = 0.0D;
  
  double D = 0.0D;
  
  float F = 0.0F;
  
  float B = 0.0F;
  
  float G;
  
  float I;
  
  double H = 0.0D;
  
  double L = 0.0D;
  
  public dv(RenderManager paramRenderManager, AnimatedGeoModel paramAnimatedGeoModel) {
    super(paramRenderManager, paramAnimatedGeoModel);
    J.add(this);
  }
  
  protected void c() {
    GlStateManager.func_179109_b(0.0F, -1.1F, 0.0F);
    GlStateManager.func_179152_a(0.7F, 0.7F, 0.7F);
  }
  
  protected void a(boolean paramBoolean, ItemStack paramItemStack) {
    try {
      super.a(paramBoolean, paramItemStack);
      switch (b.a[paramItemStack.func_77973_b().func_77661_b(paramItemStack).ordinal()]) {
        case 1:
        case 2:
          return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!paramBoolean)
        GlStateManager.func_179114_b(20.0F, 1.0F, 0.0F, 0.0F); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    GlStateManager.func_179137_b(0.0D, 0.05D, 0.0D);
  }
  
  protected void a(boolean paramBoolean) {
    try {
      super.a(paramBoolean);
      if (paramBoolean) {
        GlStateManager.func_179137_b(0.15D, 0.0D, 0.0D);
      } else {
        GlStateManager.func_179137_b(-0.05D, 0.0D, 0.0D);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  protected void a(boolean paramBoolean1, boolean paramBoolean2) {
    try {
      super.a(paramBoolean1, paramBoolean2);
      if (paramBoolean1)
        try {
          if (!paramBoolean2) {
            GlStateManager.func_179137_b(-0.025D, -0.1D, -0.1D);
            GlStateManager.func_179114_b(10.0F, 1.0F, 0.0F, 0.0F);
            return;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!paramBoolean1)
        try {
          if (!paramBoolean2) {
            GlStateManager.func_179137_b(-0.05D, -0.125D, 0.125D);
            GlStateManager.func_179114_b(50.0F, 1.0F, 0.0F, 0.0F);
            return;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  protected void a(String paramString, GeoBone paramGeoBone) {
    try {
      if (((Boolean)this.w.func_184212_Q().func_187225_a(em.G)).booleanValue())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("tail".equals(paramString))
        a(paramGeoBone, 0.0F, 0.0F, 1.0F); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("body".equals(paramString))
        a(paramGeoBone); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (this.w.y() == fp.BOW)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("armL".equals(paramString))
        a(paramGeoBone, 0.0F, -0.34906584F, 0.15F); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (this.w.y() == fp.ATTACK)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("armR".equals(paramString))
        a(paramGeoBone, 0.0F, 0.34906584F, 0.15F); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  void a(GeoBone paramGeoBone, float paramFloat1, float paramFloat2, float paramFloat3) {
    double d1 = this.C - this.A;
    double d2 = this.z - this.D;
    double d3 = 0.017453292519943295D * this.w.field_70177_z;
    Vec2f vec2f = new Vec2f((float)(d1 * Math.cos(d3) + d2 * Math.sin(d3)), (float)(-d1 * Math.sin(d3) + d2 * Math.cos(d3)));
    this.G = vec2f.field_189983_j * -8.0F;
    this.I = vec2f.field_189982_i * 8.0F;
    this.G = be.b(this.G, -1.68F, 1.68F);
    this.I = be.b(this.I, -1.68F, 1.68F);
    this.G = b6.a(this.F, this.G, this.y);
    this.I = b6.a(this.B, this.I, this.y);
    paramGeoBone.setRotationX(paramFloat1 + this.G * paramFloat3);
    paramGeoBone.setRotationZ(paramFloat2 + this.I * paramFloat3);
  }
  
  void a(GeoBone paramGeoBone) {
    double d1 = this.C - this.A;
    double d2 = this.z - this.D;
    try {
      this.L = (Math.abs(d1) + Math.abs(d2)) * 5.0D;
      this.L = be.b((float)this.L, 0.0F, 1.0F);
      paramGeoBone.setPositionY((float)b6.a(5.0D, 0.0D, b6.b(this.H, this.L, this.y)));
      if (this.w instanceof e5)
        ((e5)this.w).aq = (float)b6.a(0.30000001192092896D, 0.0D, b6.b(this.H, this.L, this.y)); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  void a() {
    try {
      if (this.w == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      this.F = this.G;
      this.B = this.I;
      this.H = this.L;
      if (this.w.m() == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = ((em)this.j).field_70170_p.func_152378_a(this.w.m());
    try {
      if (entityPlayer == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.A = this.C;
    this.D = this.z;
    this.C = entityPlayer.field_70165_t;
    this.z = entityPlayer.field_70161_v;
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
  
  public static class a {
    @SubscribeEvent
    public void a(TickEvent.ClientTickEvent param1ClientTickEvent) {
      for (dv dv : dv.J)
        dv.a(); 
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\dv.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */