package com.trolmastercard.sexmod;

import java.util.List;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.ItemStackHandler;

public abstract class e2 extends em {
  public int S = 1;
  
  public int P;
  
  public int O = 0;
  
  public int K;
  
  public Vec3d V = Vec3d.field_186680_a;
  
  public boolean N;
  
  public ItemStackHandler Q = new ItemStackHandler(7);
  
  public static final DataParameter<ItemStack> L = EntityDataManager.func_187226_a(e2.class, DataSerializers.field_187196_f).func_187156_b().func_187161_a(117);
  
  public static final DataParameter<ItemStack> R = EntityDataManager.func_187226_a(e2.class, DataSerializers.field_187196_f).func_187156_b().func_187161_a(116);
  
  public static final DataParameter<ItemStack> X = EntityDataManager.func_187226_a(e2.class, DataSerializers.field_187196_f).func_187156_b().func_187161_a(115);
  
  public static final DataParameter<ItemStack> T = EntityDataManager.func_187226_a(e2.class, DataSerializers.field_187196_f).func_187156_b().func_187161_a(114);
  
  public static final DataParameter<ItemStack> U = EntityDataManager.func_187226_a(e2.class, DataSerializers.field_187196_f).func_187156_b().func_187161_a(113);
  
  public static final DataParameter<ItemStack> W = EntityDataManager.func_187226_a(e2.class, DataSerializers.field_187196_f).func_187156_b().func_187161_a(112);
  
  public static final DataParameter<Integer> M = EntityDataManager.func_187226_a(e2.class, DataSerializers.field_187192_b).func_187156_b().func_187161_a(111);
  
  protected e2(World paramWorld) {
    super(paramWorld);
    if (this.Q.getStackInSlot(0) == ItemStack.field_190927_a)
      this.Q.setStackInSlot(0, new ItemStack(Items.field_151040_l)); 
    try {
      if (this.Q.getStackInSlot(1) == ItemStack.field_190927_a)
        this.Q.setStackInSlot(1, new ItemStack((Item)Items.field_151031_f)); 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
  }
  
  protected void func_70088_a() {
    super.func_70088_a();
    this.m.func_187214_a(M, Integer.valueOf(0));
    this.m.func_187214_a(L, ItemStack.field_190927_a);
    this.m.func_187214_a(R, ItemStack.field_190927_a);
    this.m.func_187214_a(X, ItemStack.field_190927_a);
    this.m.func_187214_a(T, ItemStack.field_190927_a);
    this.m.func_187214_a(U, ItemStack.field_190927_a);
    this.m.func_187214_a(W, ItemStack.field_190927_a);
  }
  
  protected void func_184651_r() {
    super.func_184651_r();
    this.field_70714_bg.func_75776_a(1, new g(this));
  }
  
  public void c() {}
  
  public void func_70619_bc() {
    try {
      super.func_70619_bc();
      if (this.field_70173_aa % 80 == 0)
        try {
          if (func_110143_aJ() != func_110138_aP())
            try {
              if (!J()) {
                func_70691_i(1.0F);
              } else {
                List list = this.field_70170_p.func_72872_a(EntityMob.class, new AxisAlignedBB(new BlockPos(this.field_70165_t - 7.0D, this.field_70163_u - 1.0D, this.field_70161_v - 7.0D), new BlockPos(this.field_70165_t + 7.0D, this.field_70163_u + 1.0D, this.field_70161_v + 7.0D)));
                try {
                
                } catch (RuntimeException runtimeException) {
                  throw b(null);
                } 
                boolean bool = list.isEmpty() ? true : true;
                func_70691_i(bool);
                ((WorldServer)this.field_70170_p).func_180505_a(EnumParticleTypes.HEART, false, this.field_70165_t, this.field_70163_u + 1.0D + r.f.nextDouble(), this.field_70161_v, bool, 1.0D, 1.0D, 1.0D, r.f.nextGaussian(), new int[0]);
              } 
            } catch (RuntimeException runtimeException) {
              throw b(null);
            }  
        } catch (RuntimeException runtimeException) {
          throw b(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    try {
      if (this.N)
        try {
          if (!J())
            this.N = false; 
        } catch (RuntimeException runtimeException) {
          throw b(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    this.m.func_187227_b(field_184621_as, Byte.valueOf("1"));
    this.m.func_187227_b(L, this.Q.getStackInSlot(0));
    this.m.func_187227_b(R, this.Q.getStackInSlot(1));
    this.m.func_187227_b(X, this.Q.getStackInSlot(2));
    this.m.func_187227_b(T, this.Q.getStackInSlot(3));
    this.m.func_187227_b(U, this.Q.getStackInSlot(4));
    this.m.func_187227_b(W, this.Q.getStackInSlot(5));
  }
  
  @SideOnly(Side.CLIENT)
  public void a(String paramString, UUID paramUUID) {
    try {
      if ("action.names.followme".equals(paramString)) {
        a("master", paramUUID.toString());
      } else {
        try {
          if ("action.names.stopfollowme".equals(paramString)) {
            x();
          } else if ("action.names.equipment".equals(paramString)) {
            EntityPlayerSP entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
            ge.b.sendToServer(new bo(f(), entityPlayerSP.getPersistentID()));
          } else {
            try {
              if ("action.names.gohome".equals(paramString)) {
                x();
                ge.b.sendToServer(new gg(f()));
              } else {
                try {
                  if ("action.names.setnewhome".equals(paramString)) {
                    c();
                    ge.b.sendToServer(new a6(f(), new Vec3d((Vec3i)func_180425_c())));
                  } 
                } catch (RuntimeException runtimeException) {
                  throw b(null);
                } 
              } 
            } catch (RuntimeException runtimeException) {
              throw b(null);
            } 
          } 
        } catch (RuntimeException runtimeException) {
          throw b(null);
        } 
      } 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
  }
  
  public void func_70014_b(NBTTagCompound paramNBTTagCompound) {
    paramNBTTagCompound.func_74782_a("inventory", (NBTBase)this.Q.serializeNBT());
    super.func_70014_b(paramNBTTagCompound);
  }
  
  public void func_70037_a(NBTTagCompound paramNBTTagCompound) {
    super.func_70037_a(paramNBTTagCompound);
    this.Q.deserializeNBT(paramNBTTagCompound.func_74775_l("inventory"));
  }
  
  public boolean hasCapability(Capability<?> paramCapability, EnumFacing paramEnumFacing) {
    try {
      if (paramCapability != CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) {
        try {
          if (super.hasCapability(paramCapability, paramEnumFacing));
        } catch (RuntimeException runtimeException) {
          throw b(null);
        } 
        return false;
      } 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
  }
  
  public <T> T getCapability(Capability<T> paramCapability, EnumFacing paramEnumFacing) {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    return (paramCapability == CapabilityItemHandler.ITEM_HANDLER_CAPABILITY) ? (T)this.Q : (T)super.getCapability(paramCapability, paramEnumFacing);
  }
  
  private static RuntimeException b(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\e2.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */