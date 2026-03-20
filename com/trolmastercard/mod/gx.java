package com.trolmastercard.sexmod;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import javax.vecmath.Vector3f;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.Vec3d;
import software.bernie.geckolib3.core.processor.IBone;
import software.bernie.geckolib3.geo.render.built.GeoBone;

public class gx {
  public static final Vec3d c = new Vec3d(0.95D, 0.65D, 0.85D);
  
  public static final Vec3d e = new Vec3d(0.0D, 0.2D, 0.3D);
  
  public static final float f = 0.1F;
  
  public static final HashSet<String> a = new a();
  
  protected static HashMap<c3, HashMap<String, Boolean>> d = new HashMap<>();
  
  public static Vec3d b;
  
  static boolean a(c3 paramc3, GeoBone paramGeoBone) {
    HashMap<Object, Object> hashMap = (HashMap)d.get(paramc3);
    if (hashMap == null) {
      hashMap = new HashMap<>();
      boolean bool1 = paramc3.a(paramc3.a(), paramGeoBone);
      hashMap.put(paramGeoBone.getName(), Boolean.valueOf(bool1));
      d.put(paramc3, hashMap);
      return bool1;
    } 
    Boolean bool = (Boolean)hashMap.get(paramGeoBone.getName());
    if (bool == null) {
      bool = Boolean.valueOf(paramc3.a(paramc3.a(), paramGeoBone));
      hashMap.put(paramGeoBone.getName(), bool);
      d.put(paramc3, hashMap);
      return bool.booleanValue();
    } 
    return bool.booleanValue();
  }
  
  public static Vec3d a(c3 paramc3, GeoBone paramGeoBone, Vec3d paramVec3d, Vector3f paramVector3f) {
    try {
      if (!a(paramc3, paramGeoBone))
        return paramVec3d; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return a(paramVec3d, paramVector3f, b);
  }
  
  public static Vec3d a(Vec3d paramVec3d1, Vector3f paramVector3f, Vec3d paramVec3d2) {
    double d1 = ck.a(paramVector3f, paramVec3d2);
    double d2 = b6.e(Math.abs(d1));
    d2 *= 0.10000000149011612D;
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return b6.a(paramVec3d1, (d1 > 0.0D) ? c : e, d2);
  }
  
  public static void a(EntityLivingBase paramEntityLivingBase, float paramFloat) {
    b = cj.a(paramEntityLivingBase, paramFloat);
  }
  
  public static void a(List<IBone> paramList, HashSet<String> paramHashSet, c3 paramc3) {
    try {
      if (d.get(paramc3) != null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    HashMap<Object, Object> hashMap = new HashMap<>();
    for (IBone iBone : paramList)
      hashMap.put(iBone.getName(), Boolean.valueOf(paramc3.a(paramHashSet, (GeoBone)iBone))); 
    d.put(paramc3, hashMap);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
  
  static class a extends HashSet<String> {
    a() {
      add("boobs");
      add("booty");
      add("vagina");
      add("fuckhole");
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gx.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */