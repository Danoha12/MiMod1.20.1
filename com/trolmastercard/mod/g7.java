package com.trolmastercard.sexmod;

import java.io.IOException;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;

public class g7 extends GuiScreen {
  static final int b = 15;
  
  static final int a = 100;
  
  static final int c = 20;
  
  UUID e;
  
  GuiTextField d;
  
  public g7(UUID paramUUID) {
    this.e = paramUUID;
  }
  
  public boolean func_73868_f() {
    return false;
  }
  
  public void func_73866_w_() {
    super.func_73866_w_();
    this.d = new GuiTextField(0, this.field_146297_k.field_71466_p, this.field_146294_l / 2 - 50, this.field_146295_m / 2 - 10, 100, 20);
    this.d.func_146195_b(true);
    this.field_146292_n.add(new GuiButton(0, this.field_146294_l / 2 - 25, this.field_146295_m / 2 + 20, 50, 20, "set"));
  }
  
  public void func_73876_c() {
    this.d.func_146178_a();
    super.func_73876_c();
  }
  
  public void func_73863_a(int paramInt1, int paramInt2, float paramFloat) {
    func_146279_a("Name Tribe", this.field_146294_l / 2 - 39, this.field_146295_m / 2 - 10);
    this.d.func_146194_f();
    super.func_73863_a(paramInt1, paramInt2, paramFloat);
  }
  
  protected void func_73869_a(char paramChar, int paramInt) throws IOException {
    this.d.func_146201_a(paramChar, paramInt);
    String str = this.d.func_146179_b();
    try {
      if (str.length() > 15)
        this.d.func_146180_a(str.substring(0, 15)); 
    } catch (IOException iOException) {
      throw a(null);
    } 
    super.func_73869_a(paramChar, paramInt);
  }
  
  protected void func_146284_a(GuiButton paramGuiButton) throws IOException {
    super.func_146284_a(paramGuiButton);
    String str = this.d.func_146179_b().trim();
    try {
      if (str.length() == 0)
        return; 
    } catch (IOException iOException) {
      throw a(null);
    } 
    ge.b.sendToServer(new g9(this.e, (Minecraft.func_71410_x()).field_71439_g.getPersistentID(), str));
    (Minecraft.func_71410_x()).field_71439_g.func_71053_j();
  }
  
  private static IOException a(IOException paramIOException) {
    return paramIOException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\g7.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */