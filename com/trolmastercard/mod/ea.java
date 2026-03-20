package com.trolmastercard.sexmod;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.opengl.GL11;

public class ea extends GuiScreen {
  static final float j = 100.0F;
  
  static final float c = 15.0F;
  
  static final float k = 5.0F;
  
  static final float l = 0.5F;
  
  static final float b = 0.5F;
  
  static final ResourceLocation i = new ResourceLocation("sexmod", "textures/gui/command.png");
  
  float a = 0.0F;
  
  float g = 0.0F;
  
  float e = 0.0F;
  
  float d = 0.0F;
  
  float m = 0.0F;
  
  em f;
  
  boolean h = false;
  
  public ea(em paramem) {
    this.f = paramem;
    this.h = paramem instanceof e3;
  }
  
  public void func_146281_b() {
    try {
      super.func_146281_b();
      if (this.d == 0.0F)
        try {
          if (this.m == 0.0F)
            try {
              if (this.g == 0.0F)
                return; 
            } catch (NullPointerException nullPointerException) {
              throw a(null);
            }  
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        }  
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (this.g > 0.0F) {
        c();
        return;
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (!this.h)
        return; 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (this.d > this.m) {
        a();
      } else {
        b();
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
  }
  
  void a() {
    try {
      if (this.h)
        ((e3)this.f).c((Minecraft.func_71410_x()).field_71439_g.getPersistentID()); 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
  }
  
  void b() {
    ((e3)this.f).b((Minecraft.func_71410_x()).field_71439_g.getPersistentID());
  }
  
  void c() {
    try {
      if (this.f.ae() != null)
        return; 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    this.f.b(fp.START_THROWING);
  }
  
  public void func_146282_l() throws IOException {
    try {
      if (ClientProxy.keyBindings[0].func_151463_i() == Keyboard.getEventKey())
        try {
          if (!Keyboard.getEventKeyState()) {
            (Minecraft.func_71410_x()).field_71439_g.func_71053_j();
            return;
          } 
        } catch (IOException iOException) {
          throw a(null);
        }  
    } catch (IOException iOException) {
      throw a(null);
    } 
    super.func_146282_l();
  }
  
  public void func_73863_a(int paramInt1, int paramInt2, float paramFloat) {
    super.func_73863_a(paramInt1, paramInt2, paramFloat);
    GL11.glEnable(3042);
    OpenGlHelper.func_148821_a(770, 771, 1, 0);
    GL11.glBlendFunc(770, 771);
    try {
      this.a = Math.min(1.0F, this.a + this.field_146297_k.func_193989_ak() / 5.0F);
    } catch (NullPointerException nullPointerException) {}
    float f1 = (float)a(this.a);
    float f2 = (1.0F - f1) * 100.0F;
    try {
    
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      this.g += ((paramInt1 < this.field_146294_l / 2) ? true : -1) * this.field_146297_k.func_193989_ak();
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      this.e += ((paramInt1 > this.field_146294_l / 2) ? true : -1) * this.field_146297_k.func_193989_ak();
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      this.d += ((paramInt2 < this.field_146295_m / 2 - 1) ? true : -1) * this.field_146297_k.func_193989_ak();
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      this.m += ((paramInt2 > this.field_146295_m / 2) ? true : -1) * this.field_146297_k.func_193989_ak();
      this.g = be.b(this.g, 0.0F, 1.0F);
      this.e = be.b(this.e, 0.0F, 1.0F);
      this.d = be.b(this.d, 0.0F, 1.0F);
      this.m = be.b(this.m, 0.0F, 1.0F);
      GlStateManager.func_179094_E();
      GlStateManager.func_179109_b(this.field_146294_l / 2.0F, this.field_146295_m / 2.0F, 0.0F);
      GlStateManager.func_179152_a(f1, f1, f1);
      this.field_146297_k.field_71446_o.func_110577_a(i);
      GlStateManager.func_179094_E();
      GlStateManager.func_179152_a(1.0F + this.g * 0.5F, 1.0F + this.g * 0.5F, 1.0F);
      func_175174_a(-62.0F + f2 - this.g * 15.0F, f2 - 32.0F, 0, 0, 64, 64);
      func_175174_a(-62.0F + f2 - this.g * 15.0F, f2 - 32.0F, 64, 128, 64, 64);
      GlStateManager.func_179121_F();
      if (!this.h) {
        GlStateManager.func_179121_F();
        GL11.glDisable(3042);
        return;
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      GlStateManager.func_179094_E();
      GlStateManager.func_179152_a(1.0F - this.e, 1.0F - this.e, 1.0F);
      func_175174_a(-2.0F - f2 + this.e * 32.0F, -f2 - 32.0F, 0, 0, 64, 64);
      func_175174_a(-2.0F - f2 + this.e * 32.0F, -f2 - 32.0F, 0, 128, 64, 64);
      GlStateManager.func_179121_F();
      if (this.e > 0.0F) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(-1.0F + this.e + 1.0F + this.d * 0.5F, -1.0F + this.e + 1.0F + this.d * 0.5F, 1.0F);
        func_175174_a(-2.0F - f2 + this.d * 5.0F, -f2 - 64.0F - this.d * 5.0F / 2.0F, 0, 0, 64, 64);
        func_175174_a(-2.0F - f2 + this.d * 5.0F, -f2 - 64.0F - this.d * 5.0F / 2.0F, 128, 128, 64, 64);
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179152_a(-1.0F + this.e + 1.0F + this.m * 0.5F, -1.0F + this.e + 1.0F + this.m * 0.5F, 1.0F);
        func_175174_a(-2.0F - f2 + this.m * 5.0F, -f2 + this.m * 5.0F / 2.0F, 0, 0, 64, 64);
        func_175174_a(-2.0F - f2 + this.m * 5.0F, -f2 + this.m * 5.0F / 2.0F, 192, 128, 64, 64);
        GlStateManager.func_179121_F();
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    GlStateManager.func_179121_F();
    GL11.glDisable(3042);
  }
  
  double a(double paramDouble) {
    double d1 = 1.70158D;
    double d2 = d1 + 1.0D;
    return 1.0D + d2 * Math.pow(paramDouble - 1.0D, 3.0D) + d1 * Math.pow(paramDouble - 1.0D, 2.0D);
  }
  
  public boolean func_73868_f() {
    return false;
  }
  
  private static Exception a(Exception paramException) {
    return paramException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\ea.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */