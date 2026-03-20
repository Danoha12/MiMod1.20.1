package com.trolmastercard.sexmod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class hf extends Gui {
  static final ResourceLocation j = new ResourceLocation("sexmod", "textures/gui/galath_flight_ui.png");
  
  static final bl i = new bl(0, 77, 128, 41);
  
  static final bl w = new bl(0, 0, 23, 36);
  
  static final bl k = new bl(0, 36, 23, 36);
  
  static final bl p = new bl(23, 2, 20, 31);
  
  static long y = 3000L;
  
  static long n = 5000L;
  
  static final long l = 500L;
  
  static final float d = 150.0F;
  
  static final float m = 0.075F;
  
  static final float b = -11.25F;
  
  static final float[] x = new float[] { -14.25F, -15.5F, -16.875F };
  
  static final float h = 500.0F;
  
  static final float o = -0.15F;
  
  static final float r = 37.5F;
  
  static final float[] t = new float[] { 37.5F, 43.0F, 45.0F };
  
  static final int v = 70;
  
  static final int a = 70;
  
  static boolean q = false;
  
  static Minecraft c = Minecraft.func_71410_x();
  
  static int e = 3;
  
  static long s = 0L;
  
  static long f = 0L;
  
  static long u = 0L;
  
  static long g = 9223372036854775307L;
  
  public static boolean d() {
    try {
      if (e <= 0)
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (System.currentTimeMillis() - s > y);
  }
  
  public static void a() {
    e--;
    s = System.currentTimeMillis();
  }
  
  void b() {
    try {
      if (e == 3)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    long l = System.currentTimeMillis();
    try {
      if (l - Math.max(s, f) < n)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    e++;
    f = l;
  }
  
  @SubscribeEvent
  public void a(RenderGameOverlayEvent paramRenderGameOverlayEvent) {
    try {
      b();
      if (!q)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ScaledResolution scaledResolution = paramRenderGameOverlayEvent.getResolution();
    int i = scaledResolution.func_78326_a();
    int j = scaledResolution.func_78328_b();
    int k = i / 2;
    long l = System.currentTimeMillis();
    try {
      if (l - g > 500L) {
        e();
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    c.func_110434_K().func_110577_a(j);
    GlStateManager.func_179147_l();
    GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
    GlStateManager.func_179141_d();
    if (l < u + 500L) {
      f1 = (float)(l - u) / 500.0F;
    } else if (l < g + 500L) {
      f1 = 1.0F + (float)(g - l) / 500.0F;
    } else {
      f1 = 1.0F;
    } 
    float f1 = be.b(f1, 0.0F, 1.0F);
    GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, f1);
    a(i, k - i.c / 2, j - 70);
    a(p, (int)(k - 1.5F * w.c + 1.0F), j - 70 + 3);
    a(p, k - w.c / 2 + 1, j - 70 + 3);
    a(p, k + w.c / 2 + 1, j - 70 + 3);
    float f2 = (float)b6.b(Math.min(1.0F, (float)(l - s) / 150.0F));
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f3 = (f2 == 1.0F) ? be.b(1.0F - (float)(l - f) / 500.0F, 0.0F, 1.0F) : 0.0F;
    a(1, -1.5F * w.c, f3, f2, k, j, f1);
    a(2, -w.c / 2.0F, f3, f2, k, j, f1);
    a(3, w.c / 2.0F, f3, f2, k, j, f1);
  }
  
  void a(int paramInt1, float paramFloat1, float paramFloat2, float paramFloat3, int paramInt2, int paramInt3, float paramFloat4) {
    float f1;
    float f2;
    if (e >= paramInt1) {
      f1 = 0.0F;
    } else if (e < paramInt1 - 1) {
      f1 = 1.0F;
    } else {
      f1 = paramFloat3;
    } 
    if (e == paramInt1) {
      f2 = paramFloat2;
    } else {
      f2 = 0.0F;
    } 
    float f3 = 1.0F + f1 * 0.075F + f2 * -0.15F;
    GlStateManager.func_179094_E();
    GlStateManager.func_179152_a(f3, f3, f3);
    GlStateManager.func_179109_b(f1 * x[paramInt1 - 1] + f2 * t[paramInt1 - 1], f1 * -11.25F + f2 * 37.5F, 0.0F);
    GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, paramFloat4 - f1 - f2);
    a(w, (int)(paramInt2 + paramFloat1), paramInt3 - 70);
    GlStateManager.func_179117_G();
    GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, (float)Math.sin(Math.PI * f1) * 0.5F);
    a(k, (int)(paramInt2 + paramFloat1), paramInt3 - 70);
    GlStateManager.func_179121_F();
    GlStateManager.func_179117_G();
  }
  
  public static void f() {
    try {
      if (q)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    q = true;
    u = System.currentTimeMillis();
    g = 9223372036854775307L;
  }
  
  public static void c() {
    g = System.currentTimeMillis();
  }
  
  public static void e() {
    q = false;
    g = 9223372036854775307L;
    u = 0L;
  }
  
  void a(bl parambl, int paramInt1, int paramInt2) {
    func_73729_b(paramInt1, paramInt2, parambl.a, parambl.d, parambl.c, parambl.b);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\hf.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */