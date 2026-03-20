package com.trolmastercard.sexmod;

import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class fb extends GuiContainer {
  static final ResourceLocation c = new ResourceLocation("sexmod", "textures/gui/girlinventory.png");
  
  UUID a;
  
  em b;
  
  UUID d;
  
  public fb(em paramem, InventoryPlayer paramInventoryPlayer, UUID paramUUID) {
    super(new d4(paramem, paramInventoryPlayer, paramUUID));
    this.a = paramUUID;
    this.b = paramem;
    this.d = paramInventoryPlayer.field_70458_d.getPersistentID();
  }
  
  public void func_73863_a(int paramInt1, int paramInt2, float paramFloat) {
    func_146276_q_();
    super.func_73863_a(paramInt1, paramInt2, paramFloat);
    func_191948_b(paramInt1, paramInt2);
  }
  
  public void func_146281_b() {
    super.func_146281_b();
    for (d4 d4 : d4.c) {
      if (d4.a.equals(this.a)) {
        ItemStack[] arrayOfItemStack = new ItemStack[42];
        (Minecraft.func_71410_x()).field_71439_g.field_71071_by.field_70462_a.toArray((Object[])arrayOfItemStack);
        arrayOfItemStack[36] = d4.func_75139_a(0).func_75211_c();
        arrayOfItemStack[37] = d4.func_75139_a(1).func_75211_c();
        arrayOfItemStack[38] = d4.func_75139_a(2).func_75211_c();
        arrayOfItemStack[39] = d4.func_75139_a(3).func_75211_c();
        arrayOfItemStack[40] = d4.func_75139_a(4).func_75211_c();
        arrayOfItemStack[41] = d4.func_75139_a(5).func_75211_c();
        ge.b.sendToServer(new b1(this.b.f(), this.d, arrayOfItemStack));
      } 
    } 
  }
  
  protected void func_146976_a(float paramFloat, int paramInt1, int paramInt2) {
    GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
    this.field_146297_k.field_71446_o.func_110577_a(c);
    func_73729_b(this.field_146294_l / 2 - 88, this.field_146295_m / 2 - 7 - 24, 33, 16, 176, 114);
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fb.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */