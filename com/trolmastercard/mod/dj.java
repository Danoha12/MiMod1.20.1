package com.trolmastercard.sexmod;

import java.util.Arrays;
import java.util.HashSet;
import javax.annotation.Nullable;
import javax.vecmath.Vector3f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3i;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class dj extends d6<ff> {
  static final HashSet<String> t = new HashSet<>(Arrays.asList(new String[] { 
          "colorSpots", "neck", "head", "snout", "midSectionR", "midSectionL", "innerCheekLR", "innerCheekRR", "gayL", "gayR", 
          "legR", "legL", "shinL", "toesL", "kneeL", "curvesL", "shinR", "toesR", "kneeR", "curvesR", 
          "sideL", "sideR", "hip", "torsoL", "torsoR", "armR", "lowerArmR", "ellbowR", "armL", "lowerArmL", 
          "ellbowL", "hornUL", "hornUR", "tail", "tail2", "tail3", "tail4", "tail5", "hornDL2", "hornDR2", 
          "hornDR3M", "hornDL3M", "frecklesAL1", "frecklesAL2", "frecklesAR1", "frecklesAR2", "frecklesHL1", "frecklesHL2", "frecklesHR1", "frecklesHR2" }));
  
  static final HashSet<String> u = new HashSet<>(Arrays.asList(new String[] { 
          "boobR", "boobL", "frontNeck", "Rside", "Lside", "frontAndInside", "innerCheekLL", "innerCheekRL", "layer", "layer2", 
          "down", "down2", "down3", "down4", "down5", "fuckhole", "hornDR3S", "hornDL3S", "assholeCoverUp", "assholeCoverUp2" }));
  
  Minecraft w = Minecraft.func_71410_x();
  
  Vector3f v;
  
  public dj(RenderManager paramRenderManager, AnimatedGeoModel paramAnimatedGeoModel, double paramDouble) {
    super(paramRenderManager, paramAnimatedGeoModel, paramDouble);
  }
  
  protected Vec3i a(String paramString) {
    EntityDataManager entityDataManager = this.j.func_184212_Q();
    EyeAndKoboldColor eyeAndKoboldColor = EyeAndKoboldColor.valueOf((String)entityDataManager.func_187225_a(ff.N));
    BlockPos blockPos = (BlockPos)entityDataManager.func_187225_a(ff.K);
    try {
      if (t.contains(paramString))
        return eyeAndKoboldColor.getMainColor(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (u.contains(paramString))
        return eyeAndKoboldColor.getSecondaryColor(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!"irisR".equals(paramString))
        try {
          return (Vec3i)(!"irisL".equals(paramString) ? r : blockPos);
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (Vec3i)blockPos;
  }
  
  protected ItemStack a(@Nullable ItemStack paramItemStack) {
    try {
      switch (a.a[this.j.y().ordinal()]) {
        case 1:
          try {
            if (((Boolean)this.j.func_184212_Q().func_187225_a(ff.at)).booleanValue())
              return new ItemStack(Items.field_151036_c); 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          return new ItemStack(Items.field_151035_b);
        case 2:
          try {
            if (((Boolean)this.j.func_184212_Q().func_187225_a(ff.aC)).booleanValue())
              return new ItemStack(Items.field_151040_l); 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          break;
        case 3:
          return new ItemStack(Items.field_151040_l);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return paramItemStack;
  }
  
  public void a(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, double paramDouble) {
    try {
      if (this.j.field_70170_p instanceof gj)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    String str = paramGeoBone.getName();
    if ("blowOpening".equals(str))
      paramDouble = 0.0D; 
    if ("mouth".equals(str)) {
      String[] arrayOfString = e4.a(this.j);
      int i = Integer.parseInt(arrayOfString[7]);
      if (i == 1)
        paramDouble = -0.078125D; 
    } 
    super.a(paramBufferBuilder, paramGeoBone, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramDouble);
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
  
  protected ItemStack a() {
    String str = (String)this.j.func_184212_Q().func_187225_a(em.h);
    try {
      if ("STARTBLOWJOB".equals(str))
        return new ItemStack(Items.field_151035_b); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("ANAL_START".equals(str))
        return new ItemStack(Items.field_151043_k, 3); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return null;
  }
  
  public void a(ff paramff, double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat1, float paramFloat2) {
    String str = (String)paramff.func_184212_Q().func_187225_a(e4.N);
    try {
      if (paramff.as == null)
        paramff.as = str; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!paramff.as.equals(str)) {
        c();
        paramff.as = str;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.v = new Vector3f((float)paramDouble1, (float)paramDouble2, (float)paramDouble3);
    super.a(paramff, paramDouble1, paramDouble2, paramDouble3, paramFloat1, paramFloat2);
  }
  
  protected void a(double paramDouble1, double paramDouble2, double paramDouble3) {
    EntityDataManager entityDataManager = this.j.func_184212_Q();
    String str = (String)entityDataManager.func_187225_a(ff.aU);
    try {
      if ("null".equals(str)) {
        super.a(paramDouble1, paramDouble2, paramDouble3);
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EyeAndKoboldColor eyeAndKoboldColor = EyeAndKoboldColor.valueOf((String)entityDataManager.func_187225_a(ff.N));
    str = eyeAndKoboldColor.getTextColor() + " -" + str + "-";
    func_147906_a((Entity)this.j, this.j.ab() + str, paramDouble1, paramDouble2 + this.j.i(), paramDouble3, 300);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\dj.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */