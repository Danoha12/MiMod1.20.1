package com.trolmastercard.sexmod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MovementInput;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.client.event.InputUpdateEvent;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class d3 {
  private static boolean c = true;
  
  public static boolean d = false;
  
  public static boolean a = false;
  
  public static MovementInput b;
  
  @SubscribeEvent
  public void a(InputUpdateEvent paramInputUpdateEvent) {
    try {
      b = paramInputUpdateEvent.getMovementInput();
      d = b.field_78899_d;
      a = b.field_78901_c;
      if (c)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (b.field_78901_c)
        ei.i(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (b.field_78899_d)
        em.k((Minecraft.func_71410_x()).field_71439_g.getPersistentID()); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (b.field_78901_c)
        try {
          if (ds.c >= 1.0D)
            em.f((Minecraft.func_71410_x()).field_71439_g.getPersistentID()); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    b.field_187256_d = false;
    b.field_187255_c = false;
    b.field_187257_e = false;
    b.field_187258_f = false;
    b.field_78899_d = false;
    b.field_78901_c = false;
    b.field_192832_b = 0.0F;
    b.field_78902_a = 0.0F;
    (Minecraft.func_71410_x()).field_71439_g.func_70016_h(0.0D, 0.0D, 0.0D);
  }
  
  public static boolean b() {
    return c;
  }
  
  public static void a(boolean paramBoolean) {
    try {
      c = paramBoolean;
      if (!paramBoolean)
        a(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  static void a() {
    EntityPlayerSP entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
    try {
      if (!ei.e((EntityPlayer)entityPlayerSP))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    entityPlayerSP.func_146105_b((ITextComponent)new TextComponentString("Jump to get out of the animation"), true);
  }
  
  @SubscribeEvent
  public void a(MouseEvent paramMouseEvent) {
    try {
      if (!c)
        try {
          if (paramMouseEvent.isButtonstate())
            paramMouseEvent.setCanceled(true); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\d3.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */