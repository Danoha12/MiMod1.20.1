package com.trolmastercard.sexmod;

import java.io.File;
import java.util.ConcurrentModificationException;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class et implements IGuiHandler {
  File b;
  
  File c;
  
  boolean a = false;
  
  public et() {}
  
  public et(boolean paramBoolean) {
    a();
  }
  
  @SideOnly(Side.CLIENT)
  void a() {
    byte b = 2;
    if (b == 0)
      try {
        for (em em : em.ad()) {
          try {
            if (!em.field_70170_p.field_72995_K)
              try {
                if (em.func_180425_c().func_177958_n() == 5)
                  try {
                    if (em.func_180425_c().func_177956_o() == 7)
                      try {
                        if (em.func_180425_c().func_177952_p() == 5) {
                          try {
                            if (em instanceof eb)
                              new ca((eb)em, (Minecraft.func_71410_x()).field_71439_g.field_71071_by, UUID.randomUUID()); 
                          } catch (ConcurrentModificationException concurrentModificationException) {
                            throw a(null);
                          } 
                          new d4(em, (Minecraft.func_71410_x()).field_71439_g.field_71071_by, UUID.randomUUID());
                        } 
                      } catch (ConcurrentModificationException concurrentModificationException) {
                        throw a(null);
                      }  
                  } catch (ConcurrentModificationException concurrentModificationException) {
                    throw a(null);
                  }  
              } catch (ConcurrentModificationException concurrentModificationException) {
                throw a(null);
              }  
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {} 
    if (b == 1)
      try {
        for (em em : em.ad()) {
          try {
            if (!em.field_70170_p.field_72995_K)
              try {
                if (em instanceof IInventory)
                  try {
                    if (em.func_180425_c().func_177958_n() == 3)
                      try {
                        if (em.func_180425_c().func_177956_o() == 1 && em.func_180425_c().func_177952_p() == 7) {
                          IInventory iInventory = (IInventory)em;
                          new bx((IInventory)(Minecraft.func_71410_x()).field_71439_g.field_71071_by, iInventory, (EntityPlayer)(Minecraft.func_71410_x()).field_71439_g, UUID.randomUUID());
                        } 
                      } catch (ConcurrentModificationException concurrentModificationException) {
                        throw a(null);
                      }  
                  } catch (ConcurrentModificationException concurrentModificationException) {
                    throw a(null);
                  }  
              } catch (ConcurrentModificationException concurrentModificationException) {
                throw a(null);
              }  
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {} 
  }
  
  public Object getServerGuiElement(int paramInt1, EntityPlayer paramEntityPlayer, World paramWorld, int paramInt2, int paramInt3, int paramInt4) {
    if (paramInt1 == 0)
      try {
        for (em em : em.ad()) {
          try {
            if (!em.field_70170_p.field_72995_K)
              try {
                if (em.func_180425_c().func_177958_n() == paramInt2)
                  try {
                    if (em.func_180425_c().func_177956_o() == paramInt3)
                      try {
                        if (em.func_180425_c().func_177952_p() == paramInt4)
                          return (em instanceof eb) ? new ca((eb)em, paramEntityPlayer.field_71071_by, UUID.randomUUID()) : new d4(em, paramEntityPlayer.field_71071_by, UUID.randomUUID()); 
                      } catch (ConcurrentModificationException concurrentModificationException) {
                        throw a(null);
                      }  
                  } catch (ConcurrentModificationException concurrentModificationException) {
                    throw a(null);
                  }  
              } catch (ConcurrentModificationException concurrentModificationException) {
                throw a(null);
              }  
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {} 
    if (paramInt1 == 1)
      try {
        for (em em : em.ad()) {
          try {
            if (!em.field_70170_p.field_72995_K)
              try {
                if (em instanceof IInventory)
                  try {
                    if (em.func_180425_c().func_177958_n() == paramInt2)
                      try {
                        if (em.func_180425_c().func_177956_o() == paramInt3 && em.func_180425_c().func_177952_p() == paramInt4) {
                          IInventory iInventory = (IInventory)em;
                          return new bx((IInventory)paramEntityPlayer.field_71071_by, iInventory, paramEntityPlayer, UUID.randomUUID());
                        } 
                      } catch (ConcurrentModificationException concurrentModificationException) {
                        throw a(null);
                      }  
                  } catch (ConcurrentModificationException concurrentModificationException) {
                    throw a(null);
                  }  
              } catch (ConcurrentModificationException concurrentModificationException) {
                throw a(null);
              }  
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {} 
    return null;
  }
  
  public Object getClientGuiElement(int paramInt1, EntityPlayer paramEntityPlayer, World paramWorld, int paramInt2, int paramInt3, int paramInt4) {
    if (paramInt1 == 0)
      try {
        for (em em : em.ad()) {
          try {
            if (em.field_70170_p.field_72995_K)
              try {
                if (em.func_180425_c().func_177958_n() == paramInt2)
                  try {
                    if (em.func_180425_c().func_177956_o() == paramInt3)
                      try {
                        if (em.func_180425_c().func_177952_p() == paramInt4)
                          return (em instanceof eb) ? new az((eb)em, paramEntityPlayer.field_71071_by, UUID.randomUUID()) : new fb(em, paramEntityPlayer.field_71071_by, UUID.randomUUID()); 
                      } catch (ConcurrentModificationException concurrentModificationException) {
                        throw a(null);
                      }  
                  } catch (ConcurrentModificationException concurrentModificationException) {
                    throw a(null);
                  }  
              } catch (ConcurrentModificationException concurrentModificationException) {
                throw a(null);
              }  
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {} 
    if (paramInt1 == 1)
      try {
        for (em em : em.ad()) {
          try {
            if (em.field_70170_p.field_72995_K)
              try {
                if (em instanceof IInventory)
                  try {
                    if (em.func_180425_c().func_177958_n() == paramInt2)
                      try {
                        if (em.func_180425_c().func_177956_o() == paramInt3 && em.func_180425_c().func_177952_p() == paramInt4)
                          return new ek(paramEntityPlayer, em, UUID.randomUUID()); 
                      } catch (ConcurrentModificationException concurrentModificationException) {
                        throw a(null);
                      }  
                  } catch (ConcurrentModificationException concurrentModificationException) {
                    throw a(null);
                  }  
              } catch (ConcurrentModificationException concurrentModificationException) {
                throw a(null);
              }  
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {} 
    return null;
  }
  
  private static ConcurrentModificationException a(ConcurrentModificationException paramConcurrentModificationException) {
    return paramConcurrentModificationException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\et.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */