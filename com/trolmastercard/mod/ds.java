package com.trolmastercard.sexmod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class ds extends Gui {
  static ResourceLocation e = new ResourceLocation("sexmod", "textures/gui/buttons.png");
  
  static ResourceLocation b = new ResourceLocation("sexmod", "textures/gui/hornymeter.png");
  
  public static boolean d = false;
  
  public static double c = 0.0D;
  
  static double a = c;
  
  static float f = 0.0F;
  
  static float g = 0.0F;
  
  static boolean i = false;
  
  static boolean h = true;
  
  public static void d() {
    try {
      if (d)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    b();
    d = true;
    h = true;
  }
  
  public static void a(boolean paramBoolean) {
    try {
      if (d)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    b();
    d = true;
    h = paramBoolean;
  }
  
  public static void c() {
    b();
    d = false;
    h = true;
  }
  
  public static boolean a() {
    return d;
  }
  
  @SubscribeEvent
  public void a(RenderGameOverlayEvent paramRenderGameOverlayEvent) {
    try {
      if (d && paramRenderGameOverlayEvent.getType() == RenderGameOverlayEvent.ElementType.TEXT) {
        Minecraft minecraft = Minecraft.func_71410_x();
        try {
          if (f < 1.0F) {
            f += minecraft.func_193989_ak() / 25.0F;
          } else {
            f = 1.0F;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        try {
          GL11.glPushMatrix();
          minecraft.field_71446_o.func_110577_a(e);
          GL11.glScalef(0.35F, 0.35F, 0.35F);
          if (c >= 1.0D) {
            try {
              if (d3.a)
                i = true; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            try {
            
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            byte b = i ? 54 : 0;
            func_73729_b(240, 160, 0, 108 + b, 256, 52);
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        try {
          if (h)
            try {
              if (!i) {
                try {
                
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                boolean bool = d3.d ? true : false;
                func_73729_b((int)b6.a(-200.0F, 98.0F, f), 405, 0, bool, 158, 54);
              } 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            }  
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        GL11.glScalef(2.857143F, 2.857143F, 2.857143F);
        minecraft.field_71446_o.func_110577_a(b);
        GL11.glScalef(0.75F, 0.75F, 0.75F);
        func_73729_b(10, (int)b6.a(-200.0F, 10.0F, f), 0, 0, 146, 175);
        a = b6.b(a, c, minecraft.func_193989_ak());
        int i = (int)b6.b(0.0D, 160.0D, a);
        int j = (int)b6.b(167.0D, 8.0D, a);
        double d = b6.b(178.0D, 18.0D, a);
        try {
          if (!i) {
            func_73729_b(67, (int)b6.b(-45.0D, d, f), 159, j, 32, i);
            func_73729_b(120, (int)b6.b(-58.0D, b6.b(178.0D, 149.0D, 1.0D - a), f), 212, (int)b6.b(169.0D, 141.0D, 1.0D - a), 28, (int)b6.b(1.0D, 29.0D, 1.0D - a));
            func_73729_b(18, (int)b6.b(-58.0D, b6.b(178.0D, 149.0D, 1.0D - a), f), 212, (int)b6.b(169.0D, 141.0D, 1.0D - a), 28, (int)b6.b(1.0D, 29.0D, 1.0D - a));
          } else {
            g += minecraft.func_193989_ak() / 15.0F;
            func_73729_b(67, (int)b6.a(18.0F, -300.0F, g), 159, 8, 32, 160);
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        GL11.glPopMatrix();
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public static void a(double paramDouble) {
    try {
      c += paramDouble;
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    c = (c > 1.0D) ? 1.0D : c;
  }
  
  public static void b() {
    c = 0.0D;
    i = false;
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\ds.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */