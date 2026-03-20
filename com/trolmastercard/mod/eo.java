package com.trolmastercard.sexmod;

import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class eo {
  @SubscribeEvent(priority = EventPriority.LOW)
  public void a(LivingDeathEvent paramLivingDeathEvent) {
    if (paramLivingDeathEvent.getEntity() instanceof em) {
      em em = (em)paramLivingDeathEvent.getEntity();
      em.ad().remove(em);
    } 
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\eo.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */