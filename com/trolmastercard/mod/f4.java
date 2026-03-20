package com.trolmastercard.sexmod;

import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class f4 {
  @SubscribeEvent
  public void a(PlayerInteractEvent.EntityInteractSpecific paramEntityInteractSpecific) {
    ItemStack itemStack;
    Entity entity = paramEntityInteractSpecific.getTarget();
    try {
      if (!(entity instanceof em))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = paramEntityInteractSpecific.getEntityPlayer();
    if (entityPlayer.func_184614_ca().func_77973_b() == Items.field_151057_cb) {
      itemStack = entityPlayer.func_184614_ca();
    } else if (entityPlayer.func_184592_cb().func_77973_b() == Items.field_151057_cb) {
      itemStack = entityPlayer.func_184592_cb();
    } else {
      return;
    } 
    String str = itemStack.func_82833_r();
    try {
      if ("".equals(str))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      ((em)entity).g(str);
      if (!entityPlayer.field_71075_bZ.field_75098_d)
        itemStack.func_190918_g(1); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    paramEntityInteractSpecific.setCanceled(true);
    paramEntityInteractSpecific.setResult(Event.Result.DENY);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\f4.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */