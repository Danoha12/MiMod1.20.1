package com.trolmastercard.sexmod;

import net.minecraft.util.math.Vec3i;

public enum g5 {
  PURPLE(103, 39, 123),
  ORANGE(251, 153, 56),
  BLACK(30, 33, 38),
  BLUE(88, 83, 186),
  BROWN(63, 35, 34),
  PINK(247, 102, 109),
  RED(241, 69, 49),
  GREEN(75, 143, 106);
  
  private final Vec3i b;
  
  g5(int paramInt1, int paramInt2, int paramInt3) {
    this.b = new Vec3i(paramInt1, paramInt2, paramInt3);
  }
  
  public Vec3i a() {
    return this.b;
  }
  
  public static int a(g5 paramg5) {
    byte b = 0;
    for (g5 g51 : values()) {
      try {
        if (paramg5 == g51)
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


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\g5.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */