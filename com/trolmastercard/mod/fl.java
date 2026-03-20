package com.trolmastercard.sexmod;

import java.util.ArrayList;
import net.minecraft.entity.EntityLiving;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.math.BlockPos;

public class fl {
  public static BlockPos a(Path paramPath) {
    try {
      if (paramPath == null)
        return BlockPos.field_177992_a; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    PathPoint pathPoint = paramPath.func_75870_c();
    try {
      if (pathPoint == null)
        return BlockPos.field_177992_a; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return new BlockPos(pathPoint.field_75839_a, pathPoint.field_75837_b, pathPoint.field_75838_c);
  }
  
  public static BlockPos a(EntityLiving paramEntityLiving) {
    PathNavigate pathNavigate = paramEntityLiving.func_70661_as();
    Path path = pathNavigate.func_75505_d();
    return a(path);
  }
  
  public static boolean a(Path paramPath, BlockPos[] paramArrayOfBlockPos) {
    int i = paramPath.func_75874_d();
    ArrayList<PathPoint> arrayList = new ArrayList();
    byte b = 0;
    try {
      while (b < i) {
        arrayList.add(paramPath.func_75877_a(b));
        b++;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    for (PathPoint pathPoint : arrayList) {
      for (BlockPos blockPos : paramArrayOfBlockPos) {
        try {
          if (pathPoint.field_75839_a == blockPos.func_177958_n())
            try {
              if (pathPoint.field_75837_b == blockPos.func_177956_o())
                try {
                  if (pathPoint.field_75838_c == blockPos.func_177952_p())
                    return true; 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                }  
            } catch (RuntimeException runtimeException) {
              throw a(null);
            }  
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } 
    } 
    return false;
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */