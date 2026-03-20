package com.trolmastercard.sexmod;

import javax.vecmath.Vector4f;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class de extends d9 {
  public de(RenderManager paramRenderManager, AnimatedGeoModel paramAnimatedGeoModel) {
    super(paramRenderManager, paramAnimatedGeoModel);
  }
  
  protected Vec3i a(String paramString) {
    EntityDataManager entityDataManager = this.j.func_184212_Q();
    EyeAndKoboldColor eyeAndKoboldColor = EyeAndKoboldColor.valueOf((String)entityDataManager.func_187225_a(ff.N));
    BlockPos blockPos = (BlockPos)entityDataManager.func_187225_a(ff.K);
    try {
      if (dj.t.contains(paramString))
        return eyeAndKoboldColor.getMainColor(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (dj.u.contains(paramString))
        return eyeAndKoboldColor.getSecondaryColor(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!"irisR".equals(paramString))
        try {
          return (Vec3i)(!"irisL".equals(paramString) ? z : blockPos);
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (Vec3i)blockPos;
  }
  
  protected Vector4f a(String paramString, float paramFloat1, float paramFloat2, float paramFloat3) {
    if ("mouth".equals(paramString)) {
      String[] arrayOfString = e4.a((em)this.j);
      int i = Integer.parseInt(arrayOfString[7]);
      try {
        if (i == 1)
          return new Vector4f(paramFloat1, paramFloat2, paramFloat3, -0.078125F); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    } 
    return super.a(paramString, paramFloat1, paramFloat2, paramFloat3);
  }
  
  protected void d() {
    float f = 0.25F - ((Float)this.j.func_184212_Q().func_187225_a(e7.aA)).floatValue();
    GlStateManager.func_179152_a(1.0F - f, 1.0F - f, 1.0F - f);
  }
  
  protected void b() {
    float f = 0.25F - ((Float)this.j.func_184212_Q().func_187225_a(e7.aA)).floatValue();
    double d = 1.0D / (1.0D - f);
    GlStateManager.func_179139_a(d, d, d);
  }
  
  protected void c() {
    GlStateManager.func_179137_b(0.0D, -0.800000011920929D, 0.05D);
    GlStateManager.func_179139_a(0.5D, 0.5D, 0.5D);
  }
  
  protected void a(boolean paramBoolean, ItemStack paramItemStack) {
    try {
      super.a(paramBoolean, paramItemStack);
      if (paramItemStack.func_77973_b().func_77661_b(paramItemStack) == EnumAction.BOW) {
        try {
          if (!paramBoolean)
            GlStateManager.func_179114_b(170.0F, 1.0F, 0.0F, 0.0F); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        try {
          if (paramBoolean)
            GlStateManager.func_179109_b(0.1F, 0.0F, 0.0F); 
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
    GlStateManager.func_179114_b(paramBoolean ? 80.0F : 180.0F, 1.0F, 0.0F, 0.0F);
  }
  
  protected void a(boolean paramBoolean1, boolean paramBoolean2) {
    try {
      super.a(paramBoolean1, paramBoolean2);
      if (paramBoolean1) {
        try {
          if (paramBoolean2) {
            GlStateManager.func_179137_b(0.06D, 0.0D, -0.13D);
            GlStateManager.func_179114_b(60.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.func_179114_b(38.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.func_179114_b(90.0F, 0.0F, 0.0F, 1.0F);
          } else {
            GlStateManager.func_179114_b(90.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.func_179137_b(0.0D, -0.30000001192092896D, -0.13D);
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } else {
        try {
          if (paramBoolean2) {
            GlStateManager.func_179114_b(150.0F, 0.0F, 1.0F, 0.0F);
            GlStateManager.func_179137_b(0.0D, -0.35D, 0.0D);
          } else {
            GlStateManager.func_179137_b(0.0D, -0.1D, -0.08299999684095383D);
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
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\de.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */