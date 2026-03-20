package com.trolmastercard.sexmod;

import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class ek extends GuiContainer {
  private static final ResourceLocation f = new ResourceLocation("textures/gui/container/generic_54.png");
  
  private final IInventory e;
  
  private final IInventory d;
  
  private final int g;
  
  UUID c;
  
  em b;
  
  UUID a;
  
  public ek(EntityPlayer paramEntityPlayer, em paramem, UUID paramUUID) {
    super(new bx((IInventory)paramEntityPlayer.field_71071_by, (IInventory)paramem, paramEntityPlayer, paramUUID));
    this.c = paramUUID;
    this.b = paramem;
    this.a = paramEntityPlayer.getPersistentID();
    this.e = (IInventory)paramEntityPlayer.field_71071_by;
    this.d = (IInventory)paramem;
    this.field_146291_p = false;
    this.g = ((IInventory)paramem).func_70302_i_() / 9;
    this.field_147000_g = 114 + this.g * 18;
  }
  
  public void func_73863_a(int paramInt1, int paramInt2, float paramFloat) {
    func_146276_q_();
    super.func_73863_a(paramInt1, paramInt2, paramFloat);
    func_191948_b(paramInt1, paramInt2);
  }
  
  protected void func_146979_b(int paramInt1, int paramInt2) {
    this.field_146289_q.func_78276_b(this.b.c(), 8, 6, 4210752);
    this.field_146289_q.func_78276_b(this.e.func_145748_c_().func_150260_c(), 8, this.field_147000_g - 96 + 2, 4210752);
  }
  
  protected void func_146976_a(float paramFloat, int paramInt1, int paramInt2) {
    GlStateManager.func_179131_c(1.0F, 1.0F, 1.0F, 1.0F);
    this.field_146297_k.func_110434_K().func_110577_a(f);
    int i = (this.field_146294_l - this.field_146999_f) / 2;
    int j = (this.field_146295_m - this.field_147000_g) / 2;
    func_73729_b(i, j, 0, 0, this.field_146999_f, this.g * 18 + 17);
    func_73729_b(i, j + this.g * 18 + 17, 0, 126, this.field_146999_f, 96);
  }
  
  public void func_146281_b() {
    super.func_146281_b();
    for (d4 d4 : d4.c) {
      if (d4.a.equals(this.c)) {
        ItemStack[] arrayOfItemStack = new ItemStack[63];
        (Minecraft.func_71410_x()).field_71439_g.field_71071_by.field_70462_a.toArray((Object[])arrayOfItemStack);
        byte b = 0;
        try {
          while (b < 27) {
            arrayOfItemStack[b + 36] = d4.func_75139_a(b).func_75211_c();
            b++;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        ge.b.sendToServer(new b1(this.b.f(), this.a, arrayOfItemStack));
      } 
    } 
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\ek.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */