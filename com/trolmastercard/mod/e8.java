package com.trolmastercard.sexmod;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;

public class e8 extends ModelBase {
  private final ModelRenderer b;
  
  private final ModelRenderer a = new ModelRenderer(this, "glass");
  
  public e8() {
    this.a.func_78784_a(0, 0).func_78789_a(-4.0F, -4.0F, -4.0F, 8, 8, 8);
    this.b = new ModelRenderer(this, "cube");
    this.b.func_78784_a(32, 0).func_78789_a(-4.0F, -4.0F, -4.0F, 8, 8, 8);
  }
  
  public void func_78088_a(Entity paramEntity, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5, float paramFloat6) {
    GlStateManager.func_179094_E();
    GlStateManager.func_179152_a(2.0F, 2.0F, 2.0F);
    GlStateManager.func_179114_b(paramFloat2, 0.0F, 1.0F, 0.0F);
    GlStateManager.func_179114_b(60.0F, 0.7071F, 0.0F, 0.7071F);
    this.a.func_78785_a(paramFloat6);
    GlStateManager.func_179152_a(0.875F, 0.875F, 0.875F);
    GlStateManager.func_179114_b(60.0F, 0.7071F, 0.0F, 0.7071F);
    GlStateManager.func_179114_b(paramFloat2, 0.0F, 1.0F, 0.0F);
    this.a.func_78785_a(paramFloat6);
    GlStateManager.func_179152_a(0.875F, 0.875F, 0.875F);
    GlStateManager.func_179114_b(60.0F, 0.7071F, 0.0F, 0.7071F);
    GlStateManager.func_179114_b(paramFloat2, 0.0F, 1.0F, 0.0F);
    this.b.func_78785_a(paramFloat6);
    GlStateManager.func_179121_F();
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\e8.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */