package com.trolmastercard.sexmod;

import java.util.HashSet;
import javax.vecmath.Vector3f;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class d5 extends dm {
  Vector3f A = new Vector3f(0.0F, 0.0F, 0.0F);
  
  Vector3f D = new Vector3f(0.0F, 0.0F, 0.0F);
  
  Vector3f F = new Vector3f(0.0F, 0.0F, 0.0F);
  
  Vector3f E = new Vector3f(0.0F, 0.0F, 0.0F);
  
  Vector3f z = new Vector3f(0.0F, 0.0F, 0.0F);
  
  Vector3f B = new Vector3f(0.0F, 0.0F, 0.0F);
  
  Vector3f C = new Vector3f(0.0F, 0.0F, 0.0F);
  
  public d5(RenderManager paramRenderManager, AnimatedGeoModel paramAnimatedGeoModel) {
    super(paramRenderManager, paramAnimatedGeoModel);
  }
  
  protected void c() {
    GlStateManager.func_179109_b(0.0F, -1.25F, 0.0F);
    GlStateManager.func_179152_a(0.8F, 0.8F, 0.8F);
  }
  
  protected void a(String paramString, GeoBone paramGeoBone) {
    try {
      if ("slime".equals(paramString)) {
        this.F = new Vector3f(paramGeoBone.getRotationX(), paramGeoBone.getRotationY(), paramGeoBone.getRotationZ());
        this.A = new Vector3f(paramGeoBone.getScaleX(), paramGeoBone.getScaleY(), paramGeoBone.getScaleZ());
        this.D = new Vector3f(paramGeoBone.getPositionX(), paramGeoBone.getPositionY(), paramGeoBone.getPositionZ());
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("upperBody".equals(paramString))
        this.B = new Vector3f(paramGeoBone.getRotationX(), paramGeoBone.getRotationY(), paramGeoBone.getRotationZ()); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("torso".equals(paramString))
        this.E = new Vector3f(paramGeoBone.getRotationX(), paramGeoBone.getRotationY(), paramGeoBone.getRotationZ()); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("head".equals(paramString))
        this.C = new Vector3f(paramGeoBone.getRotationX(), paramGeoBone.getRotationY(), paramGeoBone.getRotationZ()); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("boobs".equals(paramString))
        this.z = new Vector3f(paramGeoBone.getRotationX(), paramGeoBone.getRotationY(), paramGeoBone.getRotationZ()); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("figure".equals(paramString)) {
        paramGeoBone.setRotationX(this.F.x);
        paramGeoBone.setRotationY(this.F.y);
        paramGeoBone.setRotationZ(this.F.z);
        paramGeoBone.setScaleX(this.A.x);
        paramGeoBone.setScaleY(this.A.y);
        paramGeoBone.setScaleZ(this.A.z);
        paramGeoBone.setPositionX(this.D.x);
        paramGeoBone.setPositionY(this.D.y);
        paramGeoBone.setPositionZ(this.D.z);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("dress".equals(paramString)) {
        paramGeoBone.setRotationX(this.B.x);
        paramGeoBone.setRotationY(this.B.y);
        paramGeoBone.setRotationZ(this.B.z);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("hat".equals(paramString)) {
        paramGeoBone.setRotationX(this.C.x);
        paramGeoBone.setRotationY(this.C.y);
        paramGeoBone.setRotationZ(this.C.z);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("boobsSlime".equals(paramString)) {
        paramGeoBone.setRotationX(this.z.x);
        paramGeoBone.setRotationY(this.z.y);
        paramGeoBone.setRotationZ(this.z.z);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  protected void a(boolean paramBoolean) {
    try {
      super.a(paramBoolean);
      if (paramBoolean) {
        GlStateManager.func_179109_b(0.15F, 0.0F, 0.0F);
      } else {
        GlStateManager.func_179137_b(-0.02D, 0.0D, 0.0D);
        GlStateManager.func_179114_b(90.0F, 1.0F, 0.0F, 0.0F);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public HashSet<String> a() {
    HashSet<String> hashSet = super.a();
    hashSet.add("figure");
    return hashSet;
  }
  
  protected void a(boolean paramBoolean1, boolean paramBoolean2) {
    try {
      super.a(paramBoolean1, paramBoolean2);
      if (paramBoolean1)
        try {
          if (!paramBoolean2) {
            GlStateManager.func_179137_b(-0.025D, -0.025D, 0.0D);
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
          if (paramBoolean2) {
            GlStateManager.func_179114_b(120.0F, 0.0F, 1.0F, 0.0F);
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
            GlStateManager.func_179137_b(0.0D, 0.4D, -0.1D);
            GlStateManager.func_179114_b(-30.0F, 1.0F, 0.0F, 0.0F);
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  protected void a(boolean paramBoolean, ItemStack paramItemStack) {
    try {
      super.a(paramBoolean, paramItemStack);
      switch (a.a[paramItemStack.func_77973_b().func_77661_b(paramItemStack).ordinal()]) {
        case 1:
        case 2:
          return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    GlStateManager.func_179114_b(paramBoolean ? 30.0F : 135.0F, 1.0F, 0.0F, 0.0F);
    GlStateManager.func_179137_b(0.0D, 0.05D, -0.05D);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\d5.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */