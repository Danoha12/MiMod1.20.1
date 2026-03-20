package com.trolmastercard.sexmod;

import net.minecraft.util.math.Vec3d;

public class gc {
  public static double a(Vec3d paramVec3d1, Vec3d paramVec3d2) {
    double d1 = paramVec3d2.field_72450_a - paramVec3d1.field_72450_a;
    double d2 = paramVec3d2.field_72448_b - paramVec3d1.field_72448_b;
    double d3 = paramVec3d2.field_72449_c - paramVec3d1.field_72449_c;
    return Math.atan2(d3, Math.sqrt(d1 * d1 + d2 * d2));
  }
  
  public static float b(float paramFloat) {
    paramFloat %= 360.0F;
    if (paramFloat < 0.0F)
      paramFloat += 360.0F; 
    return paramFloat;
  }
  
  public static float a(float paramFloat) {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return ((paramFloat %= 360.0F) >= 0.0F) ? paramFloat : (paramFloat + 360.0F);
  }
  
  public static double a(double paramDouble) {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return ((paramDouble %= 360.0D) >= 0.0D) ? paramDouble : (paramDouble + 360.0D);
  }
  
  public static float c(float paramFloat) {
    return (float)(6.283185307179586D / 360.0D / paramFloat);
  }
  
  public static float c(double paramDouble) {
    return (float)(6.283185307179586D / 360.0D / paramDouble);
  }
  
  public static float d(float paramFloat) {
    return (float)(57.29577951308232D * paramFloat);
  }
  
  public static double b(double paramDouble) {
    return 57.29577951308232D * paramDouble;
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */