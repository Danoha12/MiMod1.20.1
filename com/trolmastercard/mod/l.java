package com.trolmastercard.sexmod;

import java.util.ConcurrentModificationException;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class l {
  Vec3d b = null;
  
  Vec3d a = null;
  
  @SubscribeEvent
  public void a(RenderPlayerEvent.Pre paramPre) {
    try {
      for (em em : em.ad()) {
        if (!em.field_70128_L && em.ae() != null) {
          try {
            if (em.y() == fp.NULL)
              continue; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          EntityPlayer entityPlayer = paramPre.getEntityPlayer();
          try {
            if ((em.y()).hasPlayer)
              try {
                if (em.ae().equals(entityPlayer.getPersistentID()) || em.ae().equals(entityPlayer.func_110124_au())) {
                  paramPre.setCanceled(true);
                  return;
                } 
              } catch (ConcurrentModificationException concurrentModificationException) {
                throw a(null);
              }  
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
        } 
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {}
  }
  
  @SubscribeEvent
  public void a(RenderHandEvent paramRenderHandEvent) {
    Minecraft minecraft = Minecraft.func_71410_x();
    EntityPlayerSP entityPlayerSP = minecraft.field_71439_g;
    ei ei = ei.g((EntityPlayer)entityPlayerSP);
    try {
      if (ei != null)
        try {
          if (ei.Q()) {
            paramRenderHandEvent.setCanceled(true);
            return;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      for (em em : em.ad()) {
        UUID uUID = em.ae();
        fp fp = em.y();
        if (!em.field_70128_L && uUID != null) {
          try {
            if (fp == null)
              continue; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          try {
            if (fp.hasPlayer)
              try {
                if (uUID.equals(entityPlayerSP.func_110124_au()) || uUID.equals(entityPlayerSP.getPersistentID())) {
                  paramRenderHandEvent.setCanceled(true);
                  return;
                } 
              } catch (ConcurrentModificationException concurrentModificationException) {
                throw a(null);
              }  
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
        } 
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {}
  }
  
  @SideOnly(Side.CLIENT)
  @SubscribeEvent
  public void a(TickEvent.RenderTickEvent paramRenderTickEvent) {
    Minecraft minecraft = Minecraft.func_71410_x();
    try {
      if (minecraft.field_71439_g == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (paramRenderTickEvent.phase == TickEvent.Phase.END) {
        try {
          if (this.b != null) {
            minecraft.field_71439_g.func_70107_b(this.b.field_72450_a, this.b.field_72448_b, this.b.field_72449_c);
            minecraft.field_71439_g.field_70142_S = this.a.field_72450_a;
            minecraft.field_71439_g.field_70137_T = this.a.field_72448_b;
            minecraft.field_71439_g.field_70136_U = this.a.field_72449_c;
            this.b = null;
            this.a = null;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (minecraft.field_71474_y.field_74320_O != 0)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    em em = em.a(minecraft.field_71439_g.getPersistentID(), Boolean.valueOf(false));
    try {
      if (em == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (!(em.y()).useBoyCam)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (em.m())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      this.b = minecraft.field_71439_g.func_174791_d();
      this.a = new Vec3d(minecraft.field_71439_g.field_70142_S, minecraft.field_71439_g.field_70137_T, minecraft.field_71439_g.field_70136_U);
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    Vec3d vec3d = em.Q() ? em.b("boyCam").func_178787_e(em.o()) : em.b("boyCam").func_178787_e(b6.a(new Vec3d(em.field_70142_S, em.field_70137_T, em.field_70136_U), em.func_174791_d(), paramRenderTickEvent.renderTickTime));
    minecraft.field_71439_g.field_70165_t = vec3d.field_72450_a;
    minecraft.field_71439_g.field_70163_u = vec3d.field_72448_b - minecraft.field_71439_g.func_70047_e();
    minecraft.field_71439_g.field_70161_v = vec3d.field_72449_c;
    minecraft.field_71439_g.field_70142_S = vec3d.field_72450_a;
    minecraft.field_71439_g.field_70137_T = vec3d.field_72448_b - minecraft.field_71439_g.func_70047_e();
    minecraft.field_71439_g.field_70136_U = vec3d.field_72449_c;
  }
  
  private static ConcurrentModificationException a(ConcurrentModificationException paramConcurrentModificationException) {
    return paramConcurrentModificationException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\l.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */