package com.trolmastercard.sexmod;

import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWanderAvoidWaterFlying;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.play.server.SPacketParticles;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateFlying;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.SoundKeyframeEvent;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

public class fz extends fo {
  public float N = 3200.0F;
  
  int P = 0;
  
  static final float O = 4800.0F;
  
  static final float Q = 10.0F;
  
  public static final DataParameter<Boolean> M = EntityDataManager.func_187226_a(fz.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(112);
  
  public fz(World paramWorld) {
    super(paramWorld);
    func_70105_a(0.3F, 1.5F);
  }
  
  public String c() {
    return "Bee";
  }
  
  public float i() {
    return -0.1F;
  }
  
  protected void func_70088_a() {
    super.func_70088_a();
    this.m.func_187214_a(M, Boolean.valueOf(false));
  }
  
  protected PathNavigate func_175447_b(World paramWorld) {
    PathNavigateFlying pathNavigateFlying = new PathNavigateFlying((EntityLiving)this, paramWorld);
    pathNavigateFlying.func_192879_a(false);
    pathNavigateFlying.func_192877_c(true);
    pathNavigateFlying.func_192878_b(true);
    this.f = (PathNavigate)pathNavigateFlying;
    return (PathNavigate)pathNavigateFlying;
  }
  
  protected void func_110147_ax() {
    func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111267_a);
    func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111266_c);
    func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111263_d);
    func_110140_aT().func_111150_b(SharedMonsterAttributes.field_188791_g);
    func_110140_aT().func_111150_b(SharedMonsterAttributes.field_189429_h);
    func_110140_aT().func_111150_b(SWIM_SPEED);
    func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111265_b).func_111128_a(16.0D);
    func_110140_aT().func_111150_b(SharedMonsterAttributes.field_193334_e);
    func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(12.0D);
    func_110148_a(SharedMonsterAttributes.field_193334_e).func_111128_a(0.4000000059604645D);
    func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.20000000298023224D);
  }
  
  protected void func_184651_r() {
    this.o = new df((EntityLiving)this, (Class)EntityPlayer.class, 3.0F, 1.0F);
    this.field_70714_bg.func_75776_a(0, new h(this));
    this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAIPanic(this, 1.25D));
    this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
    this.field_70714_bg.func_75776_a(2, (EntityAIBase)this.o);
    this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIWanderAvoidWaterFlying(this, 1.0D));
  }
  
  public void func_70619_bc() {
    try {
      super.func_70619_bc();
      if (func_70644_a(co.b))
        try {
          if (this.N < 4800.0F)
            try {
              if (ae() == null) {
                func_184589_d(co.b);
                this.N = 6.9420184E7F;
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
      c();
      if (y().equals(fp.CITIZEN_CUM))
        this.P = Math.max(1, this.P); 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    a();
    b();
  }
  
  public void b(fp paramfp) {
    try {
      if (y() == fp.CITIZEN_CUM)
        try {
          if (paramfp != fp.CITIZEN_FAST) {
            try {
              if (paramfp == fp.COWGIRLSLOW)
                return; 
            } catch (RuntimeException runtimeException) {
              throw b(null);
            } 
          } else {
            return;
          } 
        } catch (RuntimeException runtimeException) {
          throw b(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    super.b(paramfp);
  }
  
  void c() {
    try {
      if (ae() != null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    try {
      if (J())
        return; 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    try {
      this.N++;
      if (this.N < 4800.0F)
        return; 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 10.0D);
    try {
      if (entityPlayer == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    try {
      if (d(entityPlayer) != null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    try {
      if (ei.e(entityPlayer))
        return; 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    if (entityPlayer.func_70032_d((Entity)this) < 1.5F) {
      this.N = 0.0F;
      e(entityPlayer.getPersistentID());
      this.m.func_187227_b(G, Boolean.valueOf(true));
      c(aa());
      b(entityPlayer.field_70177_z - 180.0F);
      this.f.func_75499_g();
      ge.b.sendTo(new gz(false), (EntityPlayerMP)entityPlayer);
      b(fp.CITIZEN_START);
      Vec3d vec3d = a(0.2D);
      entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    } else {
      this.f.func_75499_g();
      this.f.func_75497_a((Entity)entityPlayer, 1.0D);
    } 
  }
  
  void b() {
    RayTraceResult rayTraceResult = this.field_70170_p.func_72933_a(func_174791_d(), new Vec3d(this.field_70165_t, 0.0D, this.field_70161_v));
    try {
      if (rayTraceResult == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    BlockPos blockPos = rayTraceResult.func_178782_a();
    double d = this.field_70163_u - blockPos.func_177956_o();
    try {
      if (d > 3.0D)
        try {
          if (this.field_70181_x > 0.0D)
            this.field_70181_x = 0.0D; 
        } catch (RuntimeException runtimeException) {
          throw b(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
  }
  
  void a() {
    try {
      if (this.P == 0)
        return; 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    try {
      this.P++;
      if (((Boolean)this.m.func_187225_a(M)).booleanValue()) {
        if (this.P < 40) {
          for (EntityPlayer entityPlayer : this.field_70170_p.field_73010_i) {
            try {
              if (entityPlayer.func_70032_d((Entity)this) < 15.0F)
                ((EntityPlayerMP)entityPlayer).field_71135_a.func_147359_a((Packet)new SPacketParticles(EnumParticleTypes.HEART, true, (float)this.field_70165_t, (float)this.field_70163_u + 0.3F, (float)this.field_70161_v, 0.2F, 0.3F, 0.2F, 0.25F, 1, new int[0])); 
            } catch (RuntimeException runtimeException) {
              throw b(null);
            } 
          } 
        } else {
          this.P = 0;
        } 
      } else if (this.P < 200) {
        for (EntityPlayer entityPlayer : this.field_70170_p.field_73010_i) {
          try {
            if (entityPlayer.func_70032_d((Entity)this) < 15.0F)
              ((EntityPlayerMP)entityPlayer).field_71135_a.func_147359_a((Packet)new SPacketParticles(EnumParticleTypes.SPELL, true, (float)this.field_70165_t, (float)this.field_70163_u + 0.3F, (float)this.field_70161_v, 0.2F, 0.3F, 0.2F, 0.25F, 1, new int[0])); 
          } catch (RuntimeException runtimeException) {
            throw b(null);
          } 
        } 
      } else {
        try {
          if (this.P == 200) {
            this.m.func_187227_b(M, Boolean.valueOf(func_70681_au().nextBoolean()));
          } else if (this.P < 250) {
            for (EntityPlayer entityPlayer : this.field_70170_p.field_73010_i) {
              try {
                if (entityPlayer.func_70032_d((Entity)this) < 15.0F) {
                  try {
                  
                  } catch (RuntimeException runtimeException) {
                    throw b(null);
                  } 
                  ((EntityPlayerMP)entityPlayer).field_71135_a.func_147359_a((Packet)new SPacketParticles(((Boolean)this.m.func_187225_a(M)).booleanValue() ? EnumParticleTypes.HEART : EnumParticleTypes.VILLAGER_ANGRY, true, (float)this.field_70165_t, (float)this.field_70163_u + 0.3F, (float)this.field_70161_v, 0.2F, 0.3F, 0.2F, 0.25F, 3, new int[0]));
                } 
              } catch (RuntimeException runtimeException) {
                throw b(null);
              } 
            } 
          } else {
            this.P = 0;
          } 
        } catch (RuntimeException runtimeException) {
          throw b(null);
        } 
      } 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    for (EntityPlayer entityPlayer : this.field_70170_p.field_73010_i) {
      try {
        if (entityPlayer.func_70032_d((Entity)this) < 15.0F)
          ((EntityPlayerMP)entityPlayer).field_71135_a.func_147359_a((Packet)new SPacketParticles(EnumParticleTypes.SPELL, true, (float)this.field_70165_t, (float)this.field_70163_u + 0.3F, (float)this.field_70161_v, 0.2F, 0.3F, 0.2F, 0.25F, 10, new int[0])); 
      } catch (RuntimeException runtimeException) {
        throw b(null);
      } 
    } 
  }
  
  public void func_70071_h_() {
    try {
      super.func_70071_h_();
      if (this.N < 4800.0F)
        try {
          if (!this.field_70122_E)
            try {
              if (this.field_70181_x < 0.0D)
                this.field_70181_x *= 0.4D; 
            } catch (RuntimeException runtimeException) {
              throw b(null);
            }  
        } catch (RuntimeException runtimeException) {
          throw b(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
  }
  
  public void func_180430_e(float paramFloat1, float paramFloat2) {}
  
  protected boolean func_184645_a(EntityPlayer paramEntityPlayer, EnumHand paramEnumHand) {
    try {
      if (((Boolean)this.m.func_187225_a(M)).booleanValue())
        try {
          if (!((Boolean)this.m.func_187225_a(K)).booleanValue())
            try {
              if (paramEntityPlayer.func_184586_b(paramEnumHand).func_77973_b() == Item.func_150898_a((Block)Blocks.field_150486_ae)) {
                this.m.func_187227_b(K, Boolean.valueOf(true));
                paramEntityPlayer.func_184586_b(paramEnumHand).func_190918_g(1);
                return super.func_184645_a(paramEntityPlayer, paramEnumHand);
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
      if (this.field_70170_p.field_72995_K)
        try {
          if (((Boolean)this.m.func_187225_a(M)).booleanValue())
            b(paramEntityPlayer); 
        } catch (RuntimeException runtimeException) {
          throw b(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    return super.func_184645_a(paramEntityPlayer, paramEnumHand);
  }
  
  @SideOnly(Side.CLIENT)
  void b(EntityPlayer paramEntityPlayer) {
    Minecraft.func_71410_x().func_147108_a(new ch(this, paramEntityPlayer));
  }
  
  public boolean b(EntityPlayer paramEntityPlayer) {
    return false;
  }
  
  public void a(String paramString, UUID paramUUID) {}
  
  protected fp c(fp paramfp) {
    try {
      if (paramfp == fp.CITIZEN_SLOW)
        return fp.CITIZEN_FAST; 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    return null;
  }
  
  protected fp a(fp paramfp) {
    try {
      if (paramfp != fp.CITIZEN_FAST)
        try {
          return (paramfp != fp.CITIZEN_SLOW) ? null : fp.CITIZEN_CUM;
        } catch (RuntimeException runtimeException) {
          throw b(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    return fp.CITIZEN_CUM;
  }
  
  protected void U() {}
  
  public void func_70014_b(NBTTagCompound paramNBTTagCompound) {
    super.func_70014_b(paramNBTTagCompound);
    paramNBTTagCompound.func_74757_a("isTamed", ((Boolean)this.m.func_187225_a(M)).booleanValue());
    paramNBTTagCompound.func_74757_a("hasChest", ((Boolean)this.m.func_187225_a(K)).booleanValue());
    paramNBTTagCompound.func_74782_a("inventory", (NBTBase)this.L.serializeNBT());
  }
  
  public void func_70020_e(NBTTagCompound paramNBTTagCompound) {
    try {
      super.func_70020_e(paramNBTTagCompound);
      if (paramNBTTagCompound.func_74764_b("isTamed"))
        this.m.func_187227_b(M, Boolean.valueOf(paramNBTTagCompound.func_74767_n("isTamed"))); 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    this.m.func_187227_b(K, Boolean.valueOf(paramNBTTagCompound.func_74767_n("hasChest")));
    this.L.deserializeNBT(paramNBTTagCompound.func_74775_l("inventory"));
  }
  
  @SideOnly(Side.CLIENT)
  protected <E extends software.bernie.geckolib3.core.IAnimatable> PlayState a(AnimationEvent<E> paramAnimationEvent) {
    try {
      if (this.field_70170_p instanceof gj)
        return PlayState.STOP; 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    String str = paramAnimationEvent.getController().getName();
    byte b = -1;
    try {
      switch (str.hashCode()) {
        case -103677777:
          if (str.equals("movement"))
            b = 0; 
          break;
        case -1422950858:
          if (str.equals("action"))
            b = 1; 
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    try {
      switch (b) {
        case 0:
          try {
            if (y() != fp.NULL) {
              a("animation.bee.null", true, paramAnimationEvent);
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw b(null);
          } 
          try {
          
          } catch (RuntimeException runtimeException) {
            throw b(null);
          } 
          a("animation.bee." + (((Boolean)this.m.func_187225_a(K)).booleanValue() ? "idle_has_chest" : "idle"), true, paramAnimationEvent);
          break;
        case 1:
          try {
            switch (a.a[y().ordinal()]) {
              case 1:
                a("animation.bee.sex_start", false, paramAnimationEvent);
                break;
              case 2:
                a("animation.bee.sex_slow", true, paramAnimationEvent);
                break;
              case 3:
                a("animation.bee.sex_fast", true, paramAnimationEvent);
                break;
              case 4:
                a("animation.bee.sex_cum", false, paramAnimationEvent);
                break;
              case 5:
                a("animation.bee.throw_pearl", true, paramAnimationEvent);
                break;
            } 
          } catch (RuntimeException runtimeException) {
            throw b(null);
          } 
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    return PlayState.CONTINUE;
  }
  
  public void registerControllers(AnimationData paramAnimationData) {
    try {
      if (this.C == null)
        p(); 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    AnimationController.ISoundListener iSoundListener = paramSoundKeyframeEvent -> {
        String str = paramSoundKeyframeEvent.sound;
        byte b = -1;
        try {
          switch (str.hashCode()) {
            case 106540102:
              if (str.equals("pearl"))
                b = 0; 
              break;
            case 307064358:
              if (str.equals("resetCumPercentage"))
                b = 1; 
              break;
            case -191720699:
              if (str.equals("sex_fastMSG1"))
                b = 2; 
              break;
            case 561574841:
              if (str.equals("sex_startMSG1"))
                b = 3; 
              break;
            case -191960649:
              if (str.equals("sex_fastDone"))
                b = 4; 
              break;
            case 561334891:
              if (str.equals("sex_startDone"))
                b = 5; 
              break;
            case -1825715502:
              if (str.equals("sex_cumMSG1"))
                b = 6; 
              break;
            case 1319834923:
              if (str.equals("blackscreen"))
                b = 7; 
              break;
            case -1825955452:
              if (str.equals("sex_cumDone"))
                b = 8; 
              break;
            case -1643193842:
              if (str.equals("sex_fastReady"))
                b = 9; 
              break;
          } 
        } catch (RuntimeException runtimeException) {
          throw b(null);
        } 
        try {
          switch (b) {
            case 0:
              try {
                if (e())
                  try {
                    if (y() == fp.THROW_PEARL)
                      ge.b.sendToServer(new gg(f())); 
                  } catch (RuntimeException runtimeException) {
                    throw b(null);
                  }  
              } catch (RuntimeException runtimeException) {
                throw b(null);
              } 
              break;
            case 1:
              try {
                if (n())
                  ds.b(); 
              } catch (RuntimeException runtimeException) {
                throw b(null);
              } 
              break;
            case 2:
              try {
                a(c.a(c.MISC_POUNDING));
                if (n())
                  ds.a(0.03999999910593033D); 
              } catch (RuntimeException runtimeException) {
                throw b(null);
              } 
              break;
            case 3:
              try {
                a(c.a(c.MISC_POUNDING));
                if (n())
                  ds.a(0.019999999552965164D); 
              } catch (RuntimeException runtimeException) {
                throw b(null);
              } 
              break;
            case 4:
              try {
                if (!n())
                  break; 
              } catch (RuntimeException runtimeException) {
                throw b(null);
              } 
              try {
                if (d3.d)
                  break; 
              } catch (RuntimeException runtimeException) {
                throw b(null);
              } 
            case 5:
              try {
                b(fp.CITIZEN_SLOW);
                if (n())
                  ds.d(); 
              } catch (RuntimeException runtimeException) {
                throw b(null);
              } 
              break;
            case 6:
              a(c.a(c.MISC_CUMINFLATION), 2.0F);
              a(c.a(c.MISC_POUNDING));
              break;
            case 7:
              try {
                if (n())
                  fh.b(); 
              } catch (RuntimeException runtimeException) {
                throw b(null);
              } 
              break;
            case 8:
              try {
                if (n()) {
                  ds.b();
                  r();
                } 
              } catch (RuntimeException runtimeException) {
                throw b(null);
              } 
              break;
            case 9:
              try {
                if (!n())
                  break; 
              } catch (RuntimeException runtimeException) {
                throw b(null);
              } 
              try {
                if (d3.d)
                  N(); 
              } catch (RuntimeException runtimeException) {
                throw b(null);
              } 
              break;
          } 
        } catch (RuntimeException runtimeException) {
          throw b(null);
        } 
      };
    this.C.registerSoundListener(iSoundListener);
    paramAnimationData.addAnimationController(this.C);
    paramAnimationData.addAnimationController(this.E);
    paramAnimationData.addAnimationController(this.s);
  }
  
  private static RuntimeException b(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fz.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */