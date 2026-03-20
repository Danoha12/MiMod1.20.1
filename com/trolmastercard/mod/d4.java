package com.trolmastercard.sexmod;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;

public class d4 extends Container {
  em b;
  
  public Slot[] d;
  
  public UUID a;
  
  public static List<d4> c = new ArrayList<>();
  
  public d4(em paramem, InventoryPlayer paramInventoryPlayer, UUID paramUUID) {
    this.a = paramUUID;
    c.add(this);
    if (paramem.hasCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.NORTH)) {
      IItemHandler iItemHandler = (IItemHandler)paramem.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, EnumFacing.NORTH);
      this.b = paramem;
      this.d = new Slot[] { (Slot)new fe(fe.b.WEAPON, iItemHandler, fe.b.WEAPON.id, 31, 60), (Slot)new fe(fe.b.BOW, iItemHandler, fe.b.BOW.id, 50, 60), (Slot)new fe(fe.b.HELMET, iItemHandler, fe.b.HELMET.id, 72, 60), (Slot)new fe(fe.b.CHEST_PLATE, iItemHandler, fe.b.CHEST_PLATE.id, 91, 60), (Slot)new fe(fe.b.PANTS, iItemHandler, fe.b.PANTS.id, 110, 60), (Slot)new fe(fe.b.SHOES, iItemHandler, fe.b.SHOES.id, 129, 60) };
      ArrayList<Slot> arrayList = new ArrayList();
      byte b;
      for (b = 0; b < 3; b++) {
        byte b1 = 0;
        try {
          while (b1 < 9) {
            arrayList.add(new Slot((IInventory)paramInventoryPlayer, b1 + b * 9 + 9, 8 + b1 * 18, 84 + b * 18));
            b1++;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } 
      b = 0;
      try {
        while (b < 9) {
          arrayList.add(new Slot((IInventory)paramInventoryPlayer, b, 8 + b * 18, 142));
          b++;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      for (Slot slot : this.d)
        func_75146_a(slot); 
      for (Slot slot : arrayList)
        func_75146_a(slot); 
    } 
  }
  
  public ItemStack func_82846_b(EntityPlayer paramEntityPlayer, int paramInt) {
    ItemStack itemStack = ItemStack.field_190927_a;
    Slot slot = this.field_75151_b.get(paramInt);
    try {
      if (slot != null && slot.func_75216_d()) {
        ItemStack itemStack1 = slot.func_75211_c();
        itemStack = itemStack1.func_77946_l();
        int i = this.field_75151_b.size() - paramEntityPlayer.field_71071_by.field_70462_a.size();
        try {
          if (paramInt < i) {
            try {
              if (!func_75135_a(itemStack1, i, this.field_75151_b.size(), true))
                return ItemStack.field_190927_a; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
          } else {
            try {
              if (!func_75135_a(itemStack1, 0, i, false))
                return ItemStack.field_190927_a; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        try {
          if (itemStack1.func_190916_E() == 0) {
            slot.func_75215_d(ItemStack.field_190927_a);
          } else {
            slot.func_75218_e();
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        slot.func_190901_a(paramEntityPlayer, itemStack1);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return itemStack;
  }
  
  public void func_75141_a(int paramInt, ItemStack paramItemStack) {
    super.func_75141_a(paramInt, paramItemStack);
  }
  
  public boolean func_75145_c(EntityPlayer paramEntityPlayer) {
    return true;
  }
  
  public void func_75134_a(EntityPlayer paramEntityPlayer) {
    super.func_75134_a(paramEntityPlayer);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\d4.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */