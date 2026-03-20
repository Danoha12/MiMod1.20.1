package com.trolmastercard.sexmod;

import net.minecraft.client.particle.ParticleDragonBreath;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class ez extends ParticleDragonBreath {
  public static final float a = 0.2F;
  
  public static final float c = 0.5F;
  
  public static float b = 0.2F;
  
  public ez(World paramWorld, double paramDouble1, double paramDouble2, double paramDouble3) {
    super(paramWorld, paramDouble1, paramDouble2, paramDouble3, 0.0D, 0.0D, 0.0D);
  }
  
  public void func_180434_a(BufferBuilder paramBufferBuilder, Entity paramEntity, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6) {
    this.field_70544_f = b;
    float f1 = this.field_94054_b / 16.0F;
    float f2 = f1 + 0.0624375F;
    float f3 = this.field_94055_c / 16.0F;
    float f4 = f3 + 0.0624375F;
    float f5 = 0.1F * this.field_70544_f;
    if (this.field_187119_C != null) {
      f1 = this.field_187119_C.func_94209_e();
      f2 = this.field_187119_C.func_94212_f();
      f3 = this.field_187119_C.func_94206_g();
      f4 = this.field_187119_C.func_94210_h();
    } 
    float f6 = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * paramFloat1 - field_70556_an);
    float f7 = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * paramFloat1 - field_70554_ao);
    float f8 = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * paramFloat1 - field_70555_ap);
    int i = func_189214_a(paramFloat1);
    int j = i >> 16 & 0xFFFF;
    int k = i & 0xFFFF;
    Vec3d[] arrayOfVec3d = { new Vec3d((-paramFloat2 * f5 - paramFloat5 * f5), (-paramFloat3 * f5), (-paramFloat4 * f5 - paramFloat6 * f5)), new Vec3d((-paramFloat2 * f5 + paramFloat5 * f5), (paramFloat3 * f5), (-paramFloat4 * f5 + paramFloat6 * f5)), new Vec3d((paramFloat2 * f5 + paramFloat5 * f5), (paramFloat3 * f5), (paramFloat4 * f5 + paramFloat6 * f5)), new Vec3d((paramFloat2 * f5 - paramFloat5 * f5), (-paramFloat3 * f5), (paramFloat4 * f5 - paramFloat6 * f5)) };
    if (this.field_190014_F != 0.0F) {
      float f9 = this.field_190014_F + (this.field_190014_F - this.field_190015_G) * paramFloat1;
      float f10 = MathHelper.func_76134_b(f9 * 0.5F);
      float f11 = MathHelper.func_76126_a(f9 * 0.5F) * (float)field_190016_K.field_72450_a;
      float f12 = MathHelper.func_76126_a(f9 * 0.5F) * (float)field_190016_K.field_72448_b;
      float f13 = MathHelper.func_76126_a(f9 * 0.5F) * (float)field_190016_K.field_72449_c;
      Vec3d vec3d = new Vec3d(f11, f12, f13);
      byte b = 0;
      try {
        while (b < 4) {
          arrayOfVec3d[b] = vec3d.func_186678_a(2.0D * arrayOfVec3d[b].func_72430_b(vec3d)).func_178787_e(arrayOfVec3d[b].func_186678_a((f10 * f10) - vec3d.func_72430_b(vec3d))).func_178787_e(vec3d.func_72431_c(arrayOfVec3d[b]).func_186678_a((2.0F * f10)));
          b++;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    } 
    paramBufferBuilder.func_181662_b(f6 + (arrayOfVec3d[0]).field_72450_a, f7 + (arrayOfVec3d[0]).field_72448_b, f8 + (arrayOfVec3d[0]).field_72449_c).func_187315_a(f2, f4).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
    paramBufferBuilder.func_181662_b(f6 + (arrayOfVec3d[1]).field_72450_a, f7 + (arrayOfVec3d[1]).field_72448_b, f8 + (arrayOfVec3d[1]).field_72449_c).func_187315_a(f2, f3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
    paramBufferBuilder.func_181662_b(f6 + (arrayOfVec3d[2]).field_72450_a, f7 + (arrayOfVec3d[2]).field_72448_b, f8 + (arrayOfVec3d[2]).field_72449_c).func_187315_a(f1, f3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
    paramBufferBuilder.func_181662_b(f6 + (arrayOfVec3d[3]).field_72450_a, f7 + (arrayOfVec3d[3]).field_72448_b, f8 + (arrayOfVec3d[3]).field_72449_c).func_187315_a(f1, f4).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\ez.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */