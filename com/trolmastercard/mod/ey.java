package com.trolmastercard.sexmod;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.client.event.PlayerSPPushOutOfBlocksEvent;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ey {
  static final int a = 3;
  
  @SubscribeEvent
  public void a(BlockEvent.BreakEvent paramBreakEvent) {
    Block block = paramBreakEvent.getState().func_177230_c();
    try {
      if (block != Blocks.field_150324_C)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    BlockPos blockPos = paramBreakEvent.getPos();
    AxisAlignedBB axisAlignedBB = new AxisAlignedBB((blockPos.func_177958_n() - 3), (blockPos.func_177956_o() - 3), (blockPos.func_177952_p() - 3), (blockPos.func_177958_n() + 3), (blockPos.func_177956_o() + 3), (blockPos.func_177952_p() + 3));
    List list = paramBreakEvent.getWorld().func_72872_a(em.class, axisAlignedBB);
    boolean bool = false;
    for (em em : list) {
      try {
        if (!em.field_70128_L && ((Boolean)em.func_184212_Q().func_187225_a(em.G)).booleanValue()) {
          bool = true;
          break;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    } 
    try {
      if (!bool)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    paramBreakEvent.getPlayer().func_146105_b((ITextComponent)new TextComponentString("this bed is currently used by a girl.. pls don't disturb okay? ... you are kinda mean rn"), true);
    paramBreakEvent.setCanceled(true);
  }
  
  @SubscribeEvent
  @SideOnly(Side.CLIENT)
  public void a(PlayerSPPushOutOfBlocksEvent paramPlayerSPPushOutOfBlocksEvent) {
    try {
      if (em.d(paramPlayerSPPushOutOfBlocksEvent.getEntityPlayer()) != null)
        paramPlayerSPPushOutOfBlocksEvent.setCanceled(true); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\ey.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */