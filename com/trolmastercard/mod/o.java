package com.trolmastercard.sexmod;

import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class o extends AnimatedGeoModel<cy> {
  public ResourceLocation a(cy paramcy) {
    try {
      if (paramcy.f)
        return new ResourceLocation("sexmod", "geo/cross.geo.json"); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return br.k(paramcy.a());
  }
  
  public ResourceLocation c(cy paramcy) {
    try {
      if (paramcy.f)
        return new ResourceLocation("sexmod", "textures/cross.png"); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return br.c(paramcy.a());
  }
  
  public ResourceLocation b(cy paramcy) {
    return new ResourceLocation("sexmod", "animations/slime/slime.animation.json");
  }
  
  public void a(cy paramcy, Integer paramInteger, @Nullable AnimationEvent paramAnimationEvent) {}
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\o.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */