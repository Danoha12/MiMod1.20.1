package com.trolmastercard.sexmod;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import software.bernie.geckolib3.geo.render.built.GeoModel;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class d8 extends d_ {
  public d8(RenderManager paramRenderManager, AnimatedGeoModel<T> paramAnimatedGeoModel, double paramDouble) {
    super(paramRenderManager, paramAnimatedGeoModel, paramDouble);
  }
  
  public void a(GeoModel paramGeoModel, em paramem, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5) {
    ev ev = (ev)paramem;
    try {
      if (paramem.y() == fp.NULL)
        try {
          if (!paramem.h())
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
    ev.U = (ev.U == 1.0F) ? ev.U : (ev.U - 0.01F);
    paramFloat5 = ev.U;
    try {
      GlStateManager.func_179152_a(paramFloat5, paramFloat5, paramFloat5);
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    GlStateManager.func_179109_b(0.0F, (paramFloat5 == 1.0F) ? 0.0F : (3.0F - paramFloat5 * 3.0F), 0.0F);
    super.a(paramGeoModel, paramem, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5);
  }
  
  protected void a(double paramDouble1, double paramDouble2, double paramDouble3) {
    try {
      if (this.j.y() == fp.NULL)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (this.j.h())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ((this.j.y()).hideNameTag)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ((i.func_175598_ae()).field_78734_h == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    func_147906_a((Entity)this.j, this.j.ab(), paramDouble1, paramDouble2 + this.j.i(), paramDouble3, 300);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\d8.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */