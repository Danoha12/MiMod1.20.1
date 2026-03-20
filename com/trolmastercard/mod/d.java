package com.trolmastercard.sexmod;

import net.minecraft.entity.Entity;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class d {
  public static boolean a(Entity paramEntity) {
    try {
      if (paramEntity instanceof net.minecraft.entity.monster.EntityCreeper)
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramEntity instanceof net.minecraft.entity.monster.EntityPigZombie)
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramEntity instanceof net.minecraft.entity.monster.EntityGuardian)
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramEntity instanceof net.minecraft.entity.monster.EntityEnderman)
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return true;
  }
  
  public static boolean a(World paramWorld, Vec3d paramVec3d, Entity paramEntity) {
    RayTraceResult rayTraceResult = paramWorld.func_147447_a(paramVec3d, paramEntity.func_174791_d().func_72441_c(0.0D, paramEntity.func_70047_e(), 0.0D), true, true, false);
    try {
      if (rayTraceResult == null)
        return true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (rayTraceResult.field_72313_a != RayTraceResult.Type.BLOCK);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\d.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */