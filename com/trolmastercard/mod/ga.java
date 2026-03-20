package com.trolmastercard.sexmod;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ga {
  static final ResourceLocation b = new ResourceLocation("sexmod", "textures/cummy.png");
  
  static Minecraft c = Minecraft.func_71410_x();
  
  static List<ep> a = new ArrayList<>();
  
  @SideOnly(Side.CLIENT)
  @SubscribeEvent
  public void a(RenderWorldLastEvent paramRenderWorldLastEvent) {
    c.field_71446_o.func_110577_a(b);
    GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
    Tessellator tessellator = Tessellator.func_178181_a();
    BufferBuilder bufferBuilder = tessellator.func_178180_c();
    float f = paramRenderWorldLastEvent.getPartialTicks();
    try {
      GlStateManager.func_179140_f();
      GlStateManager.func_179141_d();
      if (c.field_71439_g == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    for (ep ep : a)
      ep.a(c, tessellator, bufferBuilder, f); 
    GlStateManager.func_179126_j();
    GlStateManager.func_179145_e();
  }
  
  @SideOnly(Side.CLIENT)
  @SubscribeEvent
  public void a(TickEvent.ClientTickEvent paramClientTickEvent) {
    try {
      if (paramClientTickEvent.phase == TickEvent.Phase.END)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    for (ep ep : a)
      ep.a(); 
  }
  
  public static void a(ep paramep) {
    a.add(paramep);
  }
  
  public static void a(int paramInt, ar paramar, b8 paramb8, em paramem, float paramFloat1, float paramFloat2) {
    a.add(new ep(paramInt, paramar, paramb8, paramem, paramFloat1, paramFloat2));
  }
  
  public static void a(@Nonnull em paramem) {
    ArrayList<ep> arrayList = new ArrayList();
    for (ep ep : a) {
      try {
        if (ep.e.f().equals(paramem.f()))
          arrayList.add(ep); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    } 
    a.removeAll(arrayList);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\ga.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */