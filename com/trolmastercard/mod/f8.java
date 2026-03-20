package com.trolmastercard.sexmod;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityTippedArrow;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.SoundKeyframeEvent;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

public class f8 extends em {
  public static final String ac = "sexmod:mommy";
  
  public static final float am = 60.0F;
  
  public static final float ag = 4.0F;
  
  public static final float P = 3.5F;
  
  public static final float ah = 28.0F;
  
  public static final float ae = 15.0F;
  
  public static final float K = 15.0F;
  
  public static final float L = 0.65F;
  
  public static final float ao = 3.65F;
  
  public static final float O = 6.0F;
  
  public static final float ak = 80.0F;
  
  public static final float X = 700.0F;
  
  public static final DataParameter<String> ad = EntityDataManager.func_187226_a(f8.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(111);
  
  public static final DataParameter<Boolean> ap = EntityDataManager.func_187226_a(f8.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(112);
  
  public static final DataParameter<Integer> ab = EntityDataManager.func_187226_a(f8.class, DataSerializers.field_187192_b).func_187156_b().func_187161_a(113);
  
  public static final DataParameter<String> al = EntityDataManager.func_187226_a(f8.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(114);
  
  public static final DataParameter<Boolean> ar = EntityDataManager.func_187226_a(f8.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(115);
  
  private UUID Q = null;
  
  public boolean aj = true;
  
  public Vec3d R = Vec3d.field_186680_a;
  
  public float V = 0.0F;
  
  boolean aq = true;
  
  boolean S = false;
  
  boolean U = false;
  
  public float af = 0.0F;
  
  public float W = 0.0F;
  
  public float T = 0.0F;
  
  public float ai = 0.0F;
  
  boolean aa = false;
  
  boolean Z = false;
  
  boolean N = false;
  
  boolean Y = false;
  
  boolean M = false;
  
  public int an = 2;
  
  public f8(World paramWorld) {
    super(paramWorld);
  }
  
  protected void func_70088_a() {
    super.func_70088_a();
    this.m.func_187214_a(ad, "");
    this.m.func_187214_a(ap, Boolean.valueOf(false));
    this.m.func_187214_a(ab, Integer.valueOf(-1));
    this.m.func_187214_a(al, "");
    this.m.func_187214_a(ar, Boolean.valueOf(false));
  }
  
  public String c() {
    return "Manglelie";
  }
  
  protected void func_184651_r() {
    super.func_184651_r();
    this.field_70714_bg.func_75776_a(1, (EntityAIBase)new bt(this, 20.0F, 1.0D, 1.2D));
  }
  
  public float i() {
    return 0.0F;
  }
  
  public void c(boolean paramBoolean) {
    this.m.func_187227_b(ap, Boolean.valueOf(paramBoolean));
  }
  
  public boolean r() {
    return ((Boolean)this.m.func_187225_a(ap)).booleanValue();
  }
  
  @Nullable
  public UUID v() {
    String str = (String)this.m.func_187225_a(ad);
    try {
      if ("".equals(str))
        return null; 
    } catch (Exception exception) {
      throw a(null);
    } 
    try {
      return UUID.fromString(str);
    } catch (Exception exception) {
      exception.printStackTrace();
      return null;
    } 
  }
  
  public boolean t() {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return !r();
  }
  
  @Nullable
  public f_ a(boolean paramBoolean) {
    UUID uUID = v();
    try {
      if (uUID == null)
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    em em1 = paramBoolean ? em.a(uUID) : em.b(uUID);
    try {
      if (!(em1 instanceof f_))
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (f_)em1;
  }
  
  public void a(UUID paramUUID) {
    try {
      if (paramUUID == null) {
        this.m.func_187227_b(ad, "");
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.m.func_187227_b(ad, paramUUID.toString());
  }
  
  public Float I() {
    float f = super.I().floatValue();
    if (ce.c(this))
      f += 180.0F; 
    return Float.valueOf(f);
  }
  
  public void q() {
    this.S = true;
  }
  
  public void func_70619_bc() {
    try {
      if (this.aa) {
        this.field_70170_p.func_72900_e((Entity)this);
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f();
    w();
    super.func_70619_bc();
    j();
    c();
    d();
    i();
    n();
    u();
    h();
    a();
    t();
  }
  
  void t() {
    try {
      if (v() != null)
        this.aq = false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (this.aq)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (a(true) == null) {
        System.out.println("removed non-wild mang for lack of mommy");
        this.field_70170_p.func_72900_e((Entity)this);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  void a() {
    f_ f_ = a(true);
    try {
      if (f_ == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (f_.aF() == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (f().equals(f_.aF()))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    System.out.println("removed non-wild mang cuz her mommy disowned her and got another mang");
    this.field_70170_p.func_72900_e((Entity)this);
  }
  
  public static f_ a(em paramem, boolean paramBoolean) {
    try {
      if (!(paramem instanceof f8))
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return ((f8)paramem).a(paramBoolean);
  }
  
  public long e() {
    String str = (String)this.m.func_187225_a(al);
    try {
      if ("".equals(str))
        return -1L; 
    } catch (Exception exception) {
      throw a(null);
    } 
    try {
      return Long.parseLong(str);
    } catch (Exception exception) {
      return -1L;
    } 
  }
  
  public void a(long paramLong) {
    this.m.func_187227_b(al, Long.toString(paramLong));
    this.U = false;
  }
  
  void h() {
    long l1 = e();
    try {
      if (l1 == -1L)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    long l2 = this.field_70170_p.func_82737_E();
    try {
      if ((float)l2 < 28.0F + (float)l1)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (this.U)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Entity entity = b();
    try {
      if (entity == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f_ f_ = a(true);
    try {
      if (f_ == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityTippedArrow entityTippedArrow = new EntityTippedArrow(this.field_70170_p, (EntityLivingBase)this);
    Vec3d vec3d1 = f_.func_174791_d().func_72441_c(0.0D, 3.5D, 0.0D);
    entityTippedArrow.func_70634_a(vec3d1.field_72450_a, vec3d1.field_72448_b, vec3d1.field_72449_c);
    Vec3d vec3d2 = entity.func_174791_d();
    Vec3d vec3d3 = vec3d2.func_178788_d(vec3d1).func_72432_b();
    ((EntityArrow)entityTippedArrow).field_70159_w = vec3d3.field_72450_a * 4.0D;
    ((EntityArrow)entityTippedArrow).field_70181_x = vec3d3.field_72448_b * 4.0D;
    ((EntityArrow)entityTippedArrow).field_70179_y = vec3d3.field_72449_c * 4.0D;
    em.a(f_, SoundEvents.field_187737_v, true);
    this.field_70170_p.func_72838_d((Entity)entityTippedArrow);
    this.U = true;
  }
  
  public void func_70690_d(PotionEffect paramPotionEffect) {}
  
  void u() {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    boolean bool = (v() != null) ? true : false;
    func_189654_d(bool);
    this.field_70145_X = bool;
  }
  
  public boolean func_70067_L() {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (v() == null);
  }
  
  @SideOnly(Side.CLIENT)
  public Vec3d a(Minecraft paramMinecraft, cy paramcy, EntityLivingBase paramEntityLivingBase, float paramFloat) {
    try {
      if (h())
        return super.a(paramMinecraft, paramcy, paramEntityLivingBase, paramFloat); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!r())
        return super.a(paramMinecraft, paramcy, paramEntityLivingBase, paramFloat); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f_ f_ = a(false);
    try {
      if (f_ == null)
        return super.a(paramMinecraft, paramcy, paramEntityLivingBase, paramFloat); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    dh.a(f_, paramFloat, paramcy);
    return dh.b(f_, paramFloat);
  }
  
  public float b(float paramFloat) {
    long l1 = e();
    try {
      if (l1 == -1L)
        return 0.0F; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    long l2 = this.field_70170_p.func_82737_E();
    float f = (float)(l2 - l1);
    return (f + paramFloat) / 28.0F;
  }
  
  @Nullable
  public Entity b() {
    int i = ((Integer)this.m.func_187225_a(ab)).intValue();
    try {
      if (i == -1)
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return this.field_70170_p.func_73045_a(i);
  }
  
  void a(int paramInt) {
    try {
      this.m.func_187227_b(ab, Integer.valueOf(paramInt));
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    a((paramInt == -1) ? -1L : this.field_70170_p.func_82737_E());
  }
  
  void d() {
    Entity entity = b();
    try {
      if (entity == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f_ f_ = a(true);
    try {
      if (f_ == null) {
        a(-1);
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!r()) {
        a(-1);
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (a(entity, f_))
        a(-1); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public static boolean a(Entity paramEntity, f_ paramf_) {
    try {
      if (paramEntity.field_70128_L)
        return true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramEntity.field_71093_bK != paramf_.field_71093_bK)
        return true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!d.a(paramEntity))
        return true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!d.a(paramf_.field_70170_p, paramf_.o().func_72441_c(0.0D, paramf_.func_70047_e(), 0.0D), paramEntity))
        return true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Vec3d vec3d1 = paramEntity.func_174791_d().func_178788_d(paramf_.func_174791_d());
    try {
      if (vec3d1.field_72450_a * vec3d1.field_72450_a + vec3d1.field_72449_c * vec3d1.field_72449_c > 225.0D)
        return true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Float float_ = f_.a(paramf_, 0.0F);
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f = (float_ == null) ? paramf_.field_70759_as : float_.floatValue();
    Vec3d vec3d2 = ck.a(vec3d1, f);
    try {
      if (vec3d2.field_72449_c < 0.0D)
        return true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return false;
  }
  
  void n() {
    try {
      if (b() != null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!r())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f_ f_ = a(true);
    try {
      if (f_ == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (f_.ae() != null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (f_.y() == fp.MASTERBATE)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    BlockPos blockPos1 = f_.func_180425_c();
    BlockPos blockPos2 = new BlockPos(15.0D, 15.0D, 15.0D);
    List list = this.field_70170_p.func_72872_a(EntityMob.class, new AxisAlignedBB(blockPos1.func_177971_a((Vec3i)blockPos2), blockPos1.func_177973_b((Vec3i)blockPos2)));
    for (EntityMob entityMob : list) {
      try {
        if (a((Entity)entityMob, f_))
          continue; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      a(entityMob.func_145782_y());
      return;
    } 
  }
  
  void i() {
    Entity entity = b();
    try {
      if (entity == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f_ f_ = a(true);
    try {
      if (f_ == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    long l1 = e();
    try {
      if (l1 == -1L)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    long l2 = this.field_70170_p.func_82737_E();
    long l3 = l2 - e();
    try {
      if ((float)l3 < 60.0F)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.U = false;
    a(-1);
  }
  
  void j() {
    try {
      if (this.Q == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    em em1 = em.a(this.Q);
    try {
      if (!(em1 instanceof f_))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f_ f_ = (f_)em1;
    try {
      a(this.Q);
      f_.a(f());
      c(true);
      b(fp.RIDE_MOMMY_HEAD);
      this.Q = null;
      if (f_.y() == fp.HUG_MANG) {
        f_.a(false);
        f_.b((fp)null);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public void b(fp paramfp) {
    try {
      if (y() == fp.THREESOME_CUM)
        try {
          if (fp.a(paramfp, new fp[] { fp.THREESOME_FAST, fp.THREESOME_SLOW }))
            return; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!this.field_70170_p.field_72995_K)
        try {
          if (paramfp == fp.THREESOME_CUM)
            v.a(ae(), Long.valueOf(this.field_70170_p.func_82737_E())); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    super.b(paramfp);
  }
  
  void w() {
    try {
      if (r()) {
        try {
          if (fp.a(this, new fp[] { fp.THREESOME_SLOW, fp.THREESOME_CUM, fp.THREESOME_FAST }))
            return; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } else {
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f_ f_ = a(true);
    try {
      if (f_ == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!f_.field_70128_L)
        try {
          if (f().equals(f_.aF())) {
            b(0.0F);
            c(f_.func_174791_d());
            a(true);
            return;
          } 
          Main.LOGGER.warn("A dead mommy has been saved onto a mang. Deleting her and creating a new one");
          this.field_70170_p.func_72900_e((Entity)this);
          return;
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Main.LOGGER.warn("A dead mommy has been saved onto a mang. Deleting her and creating a new one");
    this.field_70170_p.func_72900_e((Entity)this);
  }
  
  public void b(float paramFloat) {
    super.b(paramFloat);
  }
  
  public Vec3d a(Vec3d paramVec3d, float paramFloat) {
    try {
      if (!r())
        return paramVec3d; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (ce.c(this))
        return paramVec3d; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f_ f_ = a(false);
    try {
      if (f_ == null)
        return paramVec3d; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return dh.b(f_, paramFloat);
  }
  
  void c() {
    try {
      if (r())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (v() != null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    BlockPos blockPos1 = func_180425_c();
    BlockPos blockPos2 = blockPos1.func_177963_a(-15.0D, -15.0D, -15.0D);
    BlockPos blockPos3 = blockPos1.func_177963_a(15.0D, 15.0D, 15.0D);
    AxisAlignedBB axisAlignedBB = new AxisAlignedBB(blockPos2, blockPos3);
    List list = this.field_70170_p.func_72872_a(f_.class, axisAlignedBB);
    f_ f_ = null;
    for (f_ f_1 : list) {
      try {
        if (f_1.field_70128_L)
          continue; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (f_1.a(true) != null)
          continue; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (!f_1.field_70122_E)
          continue; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      f_ = f_1;
    } 
    try {
      if (f_ == null) {
        try {
          if (y() == fp.RUN) {
            b((fp)null);
            func_70661_as().func_75499_g();
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (y() == fp.RIDE_MOMMY_HEAD)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    b(fp.RUN);
    Vec3d vec3d1 = func_174791_d();
    Vec3d vec3d2 = f_.func_174791_d();
    Vec3d vec3d3 = vec3d2.func_178788_d(vec3d1);
    float f = (float)gc.b(Math.atan2(vec3d3.field_72449_c, vec3d3.field_72450_a)) - 90.0F;
    b(f);
    this.f = func_70661_as();
    this.f.func_75499_g();
    this.f.func_75497_a((Entity)f_, 0.6499999761581421D);
  }
  
  boolean a(Entity paramEntity, float paramFloat) {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f_ f_ = a((paramFloat == 1.0F));
    try {
      if (f_ == null)
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Vec3d vec3d = ak.a((Entity)this, paramFloat);
    return a(ak.a(paramEntity, paramFloat).func_178788_d(vec3d), f_, paramFloat);
  }
  
  boolean a(Vec3d paramVec3d, float paramFloat) {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f_ f_ = a((paramFloat == 1.0F));
    try {
      if (f_ == null)
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Vec3d vec3d = ak.a((Entity)this, paramFloat);
    return a(paramVec3d.func_178788_d(vec3d), f_, paramFloat);
  }
  
  boolean a(Vec3d paramVec3d, f_ paramf_, float paramFloat) {
    Vec3d vec3d = ck.a(paramVec3d, b6.b(paramf_.field_70758_at, paramf_.field_70759_as, paramFloat));
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (vec3d.field_72450_a > 0.35D);
  }
  
  public void func_70071_h_() {
    try {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K)
        m(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  void m() {
    try {
      if ((Minecraft.func_71410_x()).field_71439_g.field_70173_aa % 7.0F != 0.0F)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!dh.b(this))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f_ f_ = a(false);
    try {
      if (f_ == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Entity entity = o();
    try {
      if (entity == null) {
        this.af = 0.0F;
        this.W = 0.0F;
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Vec3d vec3d1 = entity.func_174791_d().func_72441_c(0.0D, entity.func_70047_e(), 0.0D);
    Vec3d vec3d2 = f_.func_174791_d().func_178787_e(f_.b("mangPos")).func_178787_e(b("head"));
    Vec3d vec3d3 = vec3d2.func_178788_d(vec3d1);
    float f = (float)(gc.b(Math.atan2(vec3d3.field_72449_c, vec3d3.field_72450_a)) + 90.0D);
    Float float_ = f_.a(f_, 0.0F);
    f -= f_.field_70759_as;
    if (float_ != null)
      f -= float_.floatValue(); 
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      this.af = (Math.abs(cj.a(0.0F, f)) < 80.0F) ? -gc.c(f) : 0.0F;
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.W = (this.af == 0.0F) ? 0.0F : (float)be.b(-vec3d3.field_72448_b / 2.0D, -0.75D, 0.75D);
  }
  
  public boolean func_70097_a(DamageSource paramDamageSource, float paramFloat) {
    try {
      if (paramDamageSource == DamageSource.field_76380_i)
        return super.func_70097_a(paramDamageSource, paramFloat); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f_ f_ = a(true);
    try {
      if (f_ == null)
        return super.func_70097_a(paramDamageSource, paramFloat); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f_.func_70097_a(paramDamageSource, paramFloat);
    return false;
  }
  
  @Nullable
  Entity o() {
    EntityPlayer entityPlayer;
    Entity entity = b();
    try {
      if (entity != null)
        return entity; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    for (EntityPlayer entityPlayer1 : this.field_70170_p.field_73010_i) {
      float f = entityPlayer1.func_70032_d((Entity)this);
      try {
        if (f > 6.0F)
          continue; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (entity == null || entity.func_70032_d((Entity)this) > f)
          entityPlayer = entityPlayer1; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    } 
    return (Entity)entityPlayer;
  }
  
  public void func_70014_b(NBTTagCompound paramNBTTagCompound) {
    super.func_70014_b(paramNBTTagCompound);
    UUID uUID = v();
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      paramNBTTagCompound.func_74778_a("sexmod:mommy", (uUID == null) ? "" : uUID.toString());
      paramNBTTagCompound.func_74757_a("sexmod:iswild", this.aq);
      if (this.S)
        paramNBTTagCompound.func_74757_a("sexmod:despawned", true); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public void func_70020_e(NBTTagCompound paramNBTTagCompound) {
    super.func_70020_e(paramNBTTagCompound);
    String str = paramNBTTagCompound.func_74779_i("sexmod:mommy");
    try {
      if (!"".equals(str))
        this.Q = UUID.fromString(str); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramNBTTagCompound.func_74767_n("sexmod:despawned"))
        this.aa = true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.aq = paramNBTTagCompound.func_74767_n("sexmod:iswild");
  }
  
  protected boolean X() {
    return false;
  }
  
  public void f(String paramString) {
    super.f(paramString);
    bj.a(this);
  }
  
  void f() {
    try {
      if (this.Z)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f(bj.c(this));
    this.Z = true;
  }
  
  @Nullable
  protected fp c(fp paramfp) {
    return null;
  }
  
  protected fp a(fp paramfp) {
    try {
      if (fp.a(paramfp, new fp[] { fp.THREESOME_FAST, fp.THREESOME_SLOW }))
        this.N = true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return null;
  }
  
  public void g() {
    try {
      if (r()) {
        b(fp.RIDE_MOMMY_HEAD);
        b(0.0F);
        this.m.func_187217_b(w);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public boolean func_70601_bi() {
    try {
      if (!super.func_70601_bi())
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    BlockPos blockPos = func_180425_c();
    ArrayList<BlockPos> arrayList = new ArrayList();
    arrayList.addAll(fq.c);
    arrayList.addAll(fq.b);
    for (BlockPos blockPos1 : arrayList) {
      try {
        if (Math.sqrt(blockPos.func_177951_i((Vec3i)blockPos1)) < 700.0D)
          return false; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    } 
    fq.a(blockPos, fq.b);
    return true;
  }
  
  protected boolean a(fp paramfp, String paramString, boolean paramBoolean, AnimationEvent paramAnimationEvent) {
    // Byte code:
    //   0: aload_1
    //   1: getstatic com/trolmastercard/sexmod/fp.THREESOME_CUM : Lcom/trolmastercard/sexmod/fp;
    //   4: if_acmpne -> 66
    //   7: aload_0
    //   8: iconst_0
    //   9: putfield N : Z
    //   12: aload_0
    //   13: iconst_0
    //   14: putfield Y : Z
    //   17: aload_0
    //   18: iconst_0
    //   19: putfield M : Z
    //   22: aload_0
    //   23: iconst_2
    //   24: putfield an : I
    //   27: aload_0
    //   28: invokevirtual r : ()V
    //   31: aload_0
    //   32: iconst_0
    //   33: invokevirtual a : (Z)Lcom/trolmastercard/sexmod/f_;
    //   36: astore #5
    //   38: aload #5
    //   40: ifnull -> 60
    //   43: aload #5
    //   45: invokevirtual r : ()V
    //   48: aload #5
    //   50: invokestatic a : (Lcom/trolmastercard/sexmod/em;)V
    //   53: goto -> 60
    //   56: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   59: athrow
    //   60: aload_0
    //   61: invokestatic a : (Lcom/trolmastercard/sexmod/em;)V
    //   64: iconst_1
    //   65: ireturn
    //   66: aload_0
    //   67: getfield N : Z
    //   70: ifeq -> 133
    //   73: aload_1
    //   74: getstatic com/trolmastercard/sexmod/fp.THREESOME_FAST : Lcom/trolmastercard/sexmod/fp;
    //   77: if_acmpne -> 133
    //   80: goto -> 87
    //   83: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   86: athrow
    //   87: aload_0
    //   88: getstatic com/trolmastercard/sexmod/fp.THREESOME_CUM : Lcom/trolmastercard/sexmod/fp;
    //   91: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   94: aload_0
    //   95: ldc 'animation.shared.double_holding_cum'
    //   97: iconst_1
    //   98: aload #4
    //   100: iconst_1
    //   101: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;Z)V
    //   104: aload_0
    //   105: iconst_0
    //   106: invokevirtual a : (Z)Lcom/trolmastercard/sexmod/f_;
    //   109: astore #5
    //   111: aload #5
    //   113: ifnull -> 131
    //   116: aload #5
    //   118: getstatic com/trolmastercard/sexmod/fp.MASTERBATE_SITTING_CUM : Lcom/trolmastercard/sexmod/fp;
    //   121: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   124: goto -> 131
    //   127: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   130: athrow
    //   131: iconst_1
    //   132: ireturn
    //   133: aload_0
    //   134: getfield N : Z
    //   137: ifne -> 151
    //   140: iload_3
    //   141: ifeq -> 213
    //   144: goto -> 151
    //   147: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   150: athrow
    //   151: aload_1
    //   152: getstatic com/trolmastercard/sexmod/fp.THREESOME_SLOW : Lcom/trolmastercard/sexmod/fp;
    //   155: if_acmpne -> 213
    //   158: goto -> 165
    //   161: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   164: athrow
    //   165: aload_0
    //   166: iconst_0
    //   167: putfield Y : Z
    //   170: aload_0
    //   171: getstatic com/trolmastercard/sexmod/fp.THREESOME_FAST : Lcom/trolmastercard/sexmod/fp;
    //   174: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   177: aload_0
    //   178: ldc 'animation.shared.double_holding_soft'
    //   180: iconst_1
    //   181: aload #4
    //   183: iconst_1
    //   184: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;Z)V
    //   187: aload_0
    //   188: iconst_0
    //   189: invokevirtual a : (Z)Lcom/trolmastercard/sexmod/f_;
    //   192: astore #5
    //   194: aload #5
    //   196: ifnull -> 211
    //   199: aload #5
    //   201: invokevirtual ak : ()V
    //   204: goto -> 211
    //   207: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   210: athrow
    //   211: iconst_1
    //   212: ireturn
    //   213: aload_0
    //   214: getfield N : Z
    //   217: ifeq -> 226
    //   220: iconst_0
    //   221: ireturn
    //   222: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   225: athrow
    //   226: iload_3
    //   227: ifeq -> 279
    //   230: aload_0
    //   231: getfield Y : Z
    //   234: ifne -> 279
    //   237: goto -> 244
    //   240: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   243: athrow
    //   244: aload_1
    //   245: getstatic com/trolmastercard/sexmod/fp.THREESOME_FAST : Lcom/trolmastercard/sexmod/fp;
    //   248: if_acmpne -> 279
    //   251: goto -> 258
    //   254: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   257: athrow
    //   258: aload_0
    //   259: iconst_1
    //   260: putfield Y : Z
    //   263: aload_0
    //   264: ldc 'animation.shared.double_holding_hard'
    //   266: iconst_1
    //   267: aload #4
    //   269: iconst_1
    //   270: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;Z)V
    //   273: iconst_1
    //   274: ireturn
    //   275: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   278: athrow
    //   279: iload_3
    //   280: ifne -> 345
    //   283: aload_1
    //   284: getstatic com/trolmastercard/sexmod/fp.THREESOME_FAST : Lcom/trolmastercard/sexmod/fp;
    //   287: if_acmpne -> 345
    //   290: goto -> 297
    //   293: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   296: athrow
    //   297: aload_0
    //   298: iconst_1
    //   299: putfield M : Z
    //   302: aload_0
    //   303: getstatic com/trolmastercard/sexmod/fp.THREESOME_SLOW : Lcom/trolmastercard/sexmod/fp;
    //   306: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   309: aload_0
    //   310: ldc 'animation.shared.double_holding_back'
    //   312: iconst_1
    //   313: aload #4
    //   315: iconst_1
    //   316: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;Z)V
    //   319: aload_0
    //   320: iconst_0
    //   321: invokevirtual a : (Z)Lcom/trolmastercard/sexmod/f_;
    //   324: astore #5
    //   326: aload #5
    //   328: ifnull -> 343
    //   331: aload #5
    //   333: invokevirtual a : ()V
    //   336: goto -> 343
    //   339: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   342: athrow
    //   343: iconst_1
    //   344: ireturn
    //   345: aload_0
    //   346: getfield M : Z
    //   349: ifeq -> 387
    //   352: aload_1
    //   353: getstatic com/trolmastercard/sexmod/fp.THREESOME_SLOW : Lcom/trolmastercard/sexmod/fp;
    //   356: if_acmpne -> 387
    //   359: goto -> 366
    //   362: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   365: athrow
    //   366: aload_0
    //   367: iconst_0
    //   368: putfield M : Z
    //   371: aload_0
    //   372: ldc 'animation.shared.double_holding_slow'
    //   374: iconst_1
    //   375: aload #4
    //   377: iconst_1
    //   378: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;Z)V
    //   381: iconst_1
    //   382: ireturn
    //   383: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   386: athrow
    //   387: iconst_0
    //   388: ireturn
    // Exception table:
    //   from	to	target	type
    //   38	53	56	java/lang/RuntimeException
    //   66	80	83	java/lang/RuntimeException
    //   111	124	127	java/lang/RuntimeException
    //   133	144	147	java/lang/RuntimeException
    //   140	158	161	java/lang/RuntimeException
    //   194	204	207	java/lang/RuntimeException
    //   213	222	222	java/lang/RuntimeException
    //   226	237	240	java/lang/RuntimeException
    //   230	251	254	java/lang/RuntimeException
    //   244	275	275	java/lang/RuntimeException
    //   279	290	293	java/lang/RuntimeException
    //   326	336	339	java/lang/RuntimeException
    //   345	359	362	java/lang/RuntimeException
    //   352	383	383	java/lang/RuntimeException
  }
  
  protected <E extends software.bernie.geckolib3.core.IAnimatable> PlayState a(AnimationEvent<E> paramAnimationEvent) {
    AnimationController animationController = paramAnimationEvent.getController();
    try {
      if (this.s == animationController) {
        try {
          if (b() == null)
            return PlayState.STOP; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        a("animation.manglelie.angry_face", true, paramAnimationEvent);
        return PlayState.CONTINUE;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (this.E == animationController) {
        try {
          if (y() == fp.NULL)
            try {
              if (!r()) {
                try {
                  if (Math.abs(this.field_70169_q - this.field_70165_t) + Math.abs(this.field_70166_s - this.field_70161_v) > 0.0D) {
                    try {
                      if (((Boolean)this.m.func_187225_a(ar)).booleanValue()) {
                        a("animation.manglelie.scared_run", true, paramAnimationEvent);
                      } else {
                        a("animation.manglelie.walk", true, paramAnimationEvent);
                      } 
                    } catch (RuntimeException runtimeException) {
                      throw a(null);
                    } 
                    this.field_70177_z = this.field_70759_as;
                    return PlayState.CONTINUE;
                  } 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                a("animation.manglelie.idle", true, paramAnimationEvent);
                return PlayState.CONTINUE;
              } 
              return PlayState.STOP;
            } catch (RuntimeException runtimeException) {
              throw a(null);
            }  
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return PlayState.STOP;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      switch (a.a[y().ordinal()]) {
        default:
          return PlayState.STOP;
        case 1:
          a("animation.manglelie.running", true, paramAnimationEvent);
          return PlayState.CONTINUE;
        case 2:
          a("animation.manglelie.sit_on_galath", true, paramAnimationEvent);
          return PlayState.CONTINUE;
        case 3:
          try {
            if (this.M) {
              a("animation.shared.double_holding_back", true, paramAnimationEvent);
            } else {
              a("animation.shared.double_holding_slow", 4, 0.33F, paramAnimationEvent);
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          return PlayState.CONTINUE;
        case 4:
          try {
            if (this.Y) {
              a("animation.shared.double_holding_hard", 3, 0.33F, paramAnimationEvent);
            } else {
              a("animation.shared.double_holding_soft", true, paramAnimationEvent);
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          return PlayState.CONTINUE;
        case 5:
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    a("animation.shared.double_holding_cum", true, paramAnimationEvent);
    return PlayState.CONTINUE;
  }
  
  public void registerControllers(AnimationData paramAnimationData) {
    paramAnimationData.addAnimationController(this.E);
    paramAnimationData.addAnimationController(this.s);
    this.C.registerSoundListener(paramSoundKeyframeEvent -> {
          String str = paramSoundKeyframeEvent.sound;
          byte b = -1;
          try {
            switch (str.hashCode()) {
              case 106857100:
                if (str.equals("pound"))
                  b = 0; 
                break;
              case 98752:
                if (str.equals("cs0"))
                  b = 1; 
                break;
              case 98753:
                if (str.equals("cs1"))
                  b = 2; 
                break;
              case 98754:
                if (str.equals("cs2"))
                  b = 3; 
                break;
              case 109332858:
                if (str.equals("sexui"))
                  b = 4; 
                break;
              case 1032466845:
                if (str.equals("doubleSemen0"))
                  b = 5; 
                break;
              case -1629262605:
                if (str.equals("doubleSemen"))
                  b = 6; 
                break;
              case 403702091:
                if (str.equals("blackScreen"))
                  b = 7; 
                break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          try {
            switch (b) {
              case 0:
                try {
                  a(c.MISC_POUNDING, new int[0]);
                  if (n())
                    ds.a(0.02D); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                break;
              case 1:
                this.an = 0;
                break;
              case 2:
                this.an = 1;
                break;
              case 3:
                this.an = 2;
                break;
              case 4:
                try {
                  if (n())
                    ds.d(); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                break;
              case 5:
                a(c.MISC_INSERTS, 6.0F);
                a(c.MISC_POUNDING, new int[0]);
              case 6:
                ga.a(new ep(10, (), (), this, 0.3F, 0.3F));
                break;
              case 7:
                try {
                  if (n())
                    fh.b(); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
        });
    paramAnimationData.addAnimationController(this.C);
  }
  
  private static Exception a(Exception paramException) {
    return paramException;
  }
  
  public static class b {
    @SubscribeEvent
    public void a(ProjectileImpactEvent.Arrow param1Arrow) {
      RayTraceResult rayTraceResult = param1Arrow.getRayTraceResult();
      EntityArrow entityArrow = param1Arrow.getArrow();
      try {
        if (!(entityArrow.field_70250_c instanceof f8))
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (rayTraceResult.field_72308_g instanceof em)
          param1Arrow.setCanceled(true); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\f8.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */