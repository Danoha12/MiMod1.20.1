package com.trolmastercard.sexmod;

import net.minecraft.util.math.Vec3i;

public enum eh {
  RED(255, 0, 0),
  VIOLET(132, 30, 156),
  YELLOW(243, 247, 0),
  BROWN(105, 60, 9),
  TURKEY(0, 206, 217),
  BLUE(0, 0, 255);
  
  private final Vec3i b;
  
  eh(int paramInt1, int paramInt2, int paramInt3) {
    this.b = new Vec3i(paramInt1, paramInt2, paramInt3);
  }
  
  public Vec3i a() {
    return this.b;
  }
  
  public static eh a(Vec3i paramVec3i) {
    for (eh eh1 : values()) {
      try {
        if (paramVec3i.equals(eh1.a()))
          return eh1; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    } 
    return RED;
  }
  
  public static int a(eh parameh) {
    byte b = 0;
    for (eh eh1 : values()) {
      try {
        if (parameh == eh1)
          return b; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      b++;
    } 
    return b;
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\eh.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */