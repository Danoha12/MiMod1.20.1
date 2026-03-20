package com.trolmastercard.sexmod;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAir;
import net.minecraft.block.BlockBanner;
import net.minecraft.block.BlockBush;
import net.minecraft.block.BlockButton;
import net.minecraft.block.BlockCarpet;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.block.BlockLadder;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.entity.MultiPartEntityPart;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import net.minecraft.network.play.server.SPacketParticles;
import net.minecraft.network.play.server.SPacketSoundEffect;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MovementInput;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.BossInfo;
import net.minecraft.world.BossInfoServer;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.event.entity.EntityMountEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.event.entity.player.PlayerWakeUpEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.SoundKeyframeEvent;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

public class f_ extends em implements IEntityMultiPart, b7 {
  public static final float a2 = 0.6F;
  
  public static final float b6 = 0.6F;
  
  public static final int bj = 10;
  
  public static final int an = 20;
  
  public static final float aU = 50.0F;
  
  public static final float ba = 40.0F;
  
  public static final int bM = 5;
  
  public static final int bs = 25;
  
  public static final float bJ = 30.0F;
  
  public static final float aA = 3.0F;
  
  public static final int a3 = 23;
  
  public static final int X = 45;
  
  public static final float ca = 0.3F;
  
  public static final float a8 = 9.0F;
  
  public static final float aX = 30.0F;
  
  public static final int bE = 24;
  
  public static final int aQ = 32;
  
  public static final int av = 5;
  
  public static final int bQ = 36;
  
  public static final int aR = 40;
  
  public static final int aB = 54;
  
  public static final int by = 10;
  
  public static final float b_ = 0.25F;
  
  public static final double ax = 3.0D;
  
  public static final double bF = 1.0D;
  
  public static final double bv = 1.5D;
  
  public static final double az = 0.30000001192092896D;
  
  public static final double ag = 40.0D;
  
  public static final double au = 5.0D;
  
  public static final double ae = 0.2D;
  
  public static final double aV = 3.0D;
  
  public static final double ar = 0.10000000149011612D;
  
  public static final double ai = 6.0D;
  
  public static final double ah = 50.0D;
  
  public static final double bR = 39.0D;
  
  public static final double bV = 58.0D;
  
  public static final double aZ = 2.0D;
  
  public static final double Q = 1.0D;
  
  public static final float aJ = 0.5F;
  
  public static final f7 aa = new f7(0.83137256F, 0.6862745F, 0.21568628F);
  
  public static final Vec3d bz = new Vec3d(-1.0493420362472534D, 2.0547213554382324D, -0.05048239231109619D);
  
  public static final Vec3d bC = new Vec3d(1.2522261142730713D, 1.435773253440857D, 0.23570987582206726D);
  
  public static final int aN = 10;
  
  public static final float ak = 0.2F;
  
  public static final int am = 5;
  
  public static final float T = 15.0F;
  
  public static final int aM = 48;
  
  public static final float be = 0.05F;
  
  public static final float a7 = 0.65F;
  
  public static final float bh = 0.9F;
  
  public static final float K = 45.0F;
  
  public static final float a0 = 1.0F;
  
  public static final float bn = 1.5F;
  
  public static final float ao = 110.0F;
  
  public static final int aj = 15;
  
  public static final float aw = 6.0F;
  
  public static final float bp = 0.94F;
  
  public static final int R = 13;
  
  public static final int bW = 40;
  
  public static final int bl = 25;
  
  public static final int aY = 38;
  
  public static final int N = 95;
  
  static final int bB = 10;
  
  static final int aI = 30;
  
  static final int bf = 175;
  
  static final float as = 2.0F;
  
  public static final float bo = 0.25F;
  
  public static final float Y = 1000.0F;
  
  public static final float bX = 15.0F;
  
  public static final float b9 = 5.0F;
  
  public static final int aW = 8000;
  
  public static final float aK = 0.1F;
  
  public static final float ac = 5.0F;
  
  public static final float b5 = -10.0F;
  
  public static final int bk = 16;
  
  public static final int br = 7;
  
  public static final int cb = 4;
  
  public static final float M = 0.5F;
  
  public static final float bi = 0.55F;
  
  static final Class<?>[] aS = new Class[] { BlockAir.class, BlockCarpet.class, BlockBush.class, BlockButton.class, BlockLadder.class, BlockTorch.class, BlockSign.class, BlockBanner.class };
  
  public static final DataParameter<Integer> bq = EntityDataManager.func_187226_a(f_.class, DataSerializers.field_187192_b).func_187156_b().func_187161_a(111);
  
  public static final DataParameter<Integer> aP = EntityDataManager.func_187226_a(f_.class, DataSerializers.field_187192_b).func_187156_b().func_187161_a(112);
  
  public static final DataParameter<Boolean> bN = EntityDataManager.func_187226_a(f_.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(113);
  
  public static final DataParameter<Boolean> b7 = EntityDataManager.func_187226_a(f_.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(114);
  
  public static final DataParameter<Boolean> ay = EntityDataManager.func_187226_a(f_.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(115);
  
  public static final DataParameter<Integer> bH = EntityDataManager.func_187226_a(f_.class, DataSerializers.field_187192_b).func_187156_b().func_187161_a(116);
  
  public static final DataParameter<String> b8 = EntityDataManager.func_187226_a(f_.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(117);
  
  public static final DataParameter<Boolean> bP = EntityDataManager.func_187226_a(f_.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(118);
  
  public static final DataParameter<Float> bO = EntityDataManager.func_187226_a(f_.class, DataSerializers.field_187193_c).func_187156_b().func_187161_a(119);
  
  public static final DataParameter<Boolean> L = EntityDataManager.func_187226_a(f_.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(120);
  
  public static final DataParameter<String> a4 = EntityDataManager.func_187226_a(f_.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(121);
  
  public static final DataParameter<Boolean> bT = EntityDataManager.func_187226_a(f_.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(122);
  
  public static final double b0 = 0.2D;
  
  public static final float bS = 5.0F;
  
  public static final int a1 = 60;
  
  BossInfoServer aO = new BossInfoServer((ITextComponent)new TextComponentString(c()), BossInfo.Color.RED, BossInfo.Overlay.PROGRESS);
  
  bb b2 = new bb(this, "energyBallHitBox", 0.75F, 0.75F);
  
  bb V = new bb(this, "energyBallHitBox", 0.75F, 0.75F);
  
  public h8 bZ = null;
  
  public Vec3d O = null;
  
  public Vec3d bL = null;
  
  public int aF = 0;
  
  public Vec3d bd = null;
  
  public List<EntityWitherSkeleton> bI = new ArrayList<>();
  
  public float aE = 0.0F;
  
  public long af = -1L;
  
  public long aH = -1L;
  
  public float bw = 0.0F;
  
  public float bm = 0.0F;
  
  boolean bU = false;
  
  public Vec3d aG = null;
  
  boolean bA = false;
  
  Vec3d bD;
  
  Vec3d W;
  
  Vec3d Z;
  
  float al = 0.0F;
  
  boolean U = false;
  
  public int ad = 0;
  
  double a9 = 0.0D;
  
  double bg = 0.0D;
  
  double b4 = 0.0D;
  
  double a_ = 0.0D;
  
  boolean bK = false;
  
  Path aq = null;
  
  BlockPos bG = null;
  
  int aC = 0;
  
  fp ab = null;
  
  int at = 0;
  
  int bY = 0;
  
  int b3 = 0;
  
  long bc = 0L;
  
  boolean S = false;
  
  boolean P = false;
  
  int b1 = 0;
  
  boolean aT = false;
  
  public boolean bx = false;
  
  public boolean a5 = false;
  
  public boolean aD = false;
  
  public boolean bt = false;
  
  public boolean ap = false;
  
  public boolean bu = false;
  
  public boolean aL = true;
  
  public boolean bb = false;
  
  boolean a6 = false;
  
  public f_(World paramWorld) {
    super(paramWorld);
  }
  
  public f_(World paramWorld, @Nonnull EntityPlayer paramEntityPlayer, Vec3d paramVec3d, boolean paramBoolean) {
    this(paramWorld);
    UUID uUID = paramEntityPlayer.getPersistentID();
    this.m.func_187227_b(v, uUID.toString());
    this.aO.func_186758_d(false);
    this.bG = new BlockPos(func_174791_d());
    String str = gy.a(uUID, fy.GALATH);
    try {
      if (str != null)
        super.g(str); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (paramBoolean)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (func_70681_au().nextFloat() > 0.1F) {
        b(fp.GALATH_SUMMON);
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    b(fp.MASTERBATE);
    b(180.0F - (float)gc.b(Math.atan2(paramVec3d.field_72450_a - paramEntityPlayer.field_70165_t, paramVec3d.field_72449_c - paramEntityPlayer.field_70161_v)));
    be.a(8000, () -> {
          EntityPlayer entityPlayer = z();
          try {
            if (entityPlayer == null)
              return; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          try {
            if (entityPlayer.field_70128_L)
              return; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          c(entityPlayer.func_174791_d());
          b(entityPlayer.field_70177_z + 180.0F);
          b(fp.RAPE_INTRO);
          e(entityPlayer.getPersistentID());
          a(true);
        });
  }
  
  public f_(World paramWorld, @Nonnull EntityPlayer paramEntityPlayer, Vec3d paramVec3d) {
    this(paramWorld, paramEntityPlayer, paramVec3d, false);
  }
  
  public void f(String paramString) {
    super.f(paramString);
    bj.a(this);
  }
  
  public String c() {
    return "Galath";
  }
  
  public float i() {
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return (aF() == null) ? 0.5F : 1.35F;
  }
  
  public float func_70047_e() {
    return 1.9F;
  }
  
  public boolean k() {
    return J();
  }
  
  public boolean func_96092_aw() {
    return false;
  }
  
  protected void func_70629_bd() {
    try {
      if (k())
        super.func_70629_bd(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  protected float func_189749_co() {
    try {
      if (k())
        return super.func_189749_co(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return 0.0F;
  }
  
  public boolean func_70090_H() {
    try {
      if (k())
        return super.func_70090_H(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return false;
  }
  
  public boolean func_70072_I() {
    try {
      if (k())
        return super.func_70072_I(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return false;
  }
  
  protected void func_70088_a() {
    super.func_70088_a();
    this.m.func_187214_a(bq, Integer.valueOf(-1));
    this.m.func_187214_a(aP, Integer.valueOf(0));
    this.m.func_187214_a(bN, Boolean.valueOf(true));
    this.m.func_187214_a(b7, Boolean.valueOf(true));
    this.m.func_187214_a(ay, Boolean.valueOf(false));
    this.m.func_187214_a(b8, "null");
    this.m.func_187214_a(bH, Integer.valueOf(-1));
    this.m.func_187214_a(bP, Boolean.valueOf(false));
    this.m.func_187214_a(bO, Float.valueOf(0.0F));
    this.m.func_187214_a(L, Boolean.valueOf(false));
    this.m.func_187214_a(a4, "");
    this.m.func_187214_a(bT, Boolean.valueOf(false));
  }
  
  protected void func_110147_ax() {
    func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111267_a);
    func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111266_c);
    func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111263_d);
    func_110140_aT().func_111150_b(SharedMonsterAttributes.field_188791_g);
    func_110140_aT().func_111150_b(SharedMonsterAttributes.field_189429_h);
    func_110140_aT().func_111150_b(SWIM_SPEED);
    func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111265_b).func_111128_a(50.0D);
    func_110140_aT().func_111150_b(SharedMonsterAttributes.field_193334_e);
    func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(110.0D);
    func_110148_a(SharedMonsterAttributes.field_193334_e).func_111128_a(0.6000000238418579D);
    func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.6000000238418579D);
  }
  
  protected void func_184651_r() {
    this.o = new df((EntityLiving)this, (Class)EntityPlayer.class, 3.0F, 1.0F);
    this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
    this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAITempt(this, 0.4D, false, new HashSet<>(I)));
    this.field_70714_bg.func_75776_a(3, new hz((EntityLiving)this));
    this.field_70714_bg.func_75776_a(5, (EntityAIBase)this.o);
  }
  
  public void func_184178_b(EntityPlayerMP paramEntityPlayerMP) {
    super.func_184178_b(paramEntityPlayerMP);
    this.aO.func_186760_a(paramEntityPlayerMP);
  }
  
  public void func_184203_c(EntityPlayerMP paramEntityPlayerMP) {
    super.func_184203_c(paramEntityPlayerMP);
    this.aO.func_186761_b(paramEntityPlayerMP);
  }
  
  public Vec3d o() {
    try {
      if (this.field_70170_p.field_72995_K)
        try {
          if (this.aG != null)
            return this.aG; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return super.o();
  }
  
  @Nullable
  public UUID aF() {
    String str = (String)this.m.func_187225_a(a4);
    try {
      if ("".equals(str))
        return null; 
    } catch (Exception exception) {
      throw a(null);
    } 
    try {
      return UUID.fromString(str);
    } catch (Exception exception) {
      return null;
    } 
  }
  
  @Nullable
  public f8 a(boolean paramBoolean) {
    UUID uUID = aF();
    try {
      if (uUID == null)
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    em em1 = paramBoolean ? a(uUID) : b(uUID);
    try {
      if (em1 instanceof f8)
        return (f8)em1; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return null;
  }
  
  @Nullable
  public static f8 a(em paramem, boolean paramBoolean) {
    try {
      if (!(paramem instanceof f_))
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return ((f_)paramem).a(paramBoolean);
  }
  
  public void a(@Nullable UUID paramUUID) {
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.m.func_187227_b(a4, (paramUUID == null) ? "" : paramUUID.toString());
  }
  
  public void aC() {
    this.bA = true;
    f8 f8 = a(true);
    try {
      if (f8 != null)
        f8.q(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  public void w() {
    fp fp1 = y();
    try {
      if (fp1 != fp.RAPE_ON_GOING)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.bZ = h8.CHANGE_POSITION;
    this.bZ.b(this);
    a(false);
    b(fp.FLY);
    EntityPlayer entityPlayer = S();
    try {
      e((UUID)null);
      if (entityPlayer != null)
        ge.b.sendTo(new gz(true), (EntityPlayerMP)entityPlayer); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    em.a(this, c.GIRLS_GALATH_DIALOG[0]);
  }
  
  public Vec3d B() {
    String[] arrayOfString = ((String)this.m.func_187225_a(b8)).split("\\|");
    return new Vec3d(Double.parseDouble(arrayOfString[0]), Double.parseDouble(arrayOfString[1]), Double.parseDouble(arrayOfString[2]));
  }
  
  public void e(@Nullable Vec3d paramVec3d) {
    this.m.func_187227_b(b8, paramVec3d.field_72450_a + "|" + paramVec3d.field_72448_b + "|" + paramVec3d.field_72449_c);
  }
  
  public int az() {
    return ((Integer)this.m.func_187225_a(bH)).intValue();
  }
  
  public void a(int paramInt) {
    this.m.func_187227_b(bH, Integer.valueOf(paramInt));
  }
  
  public boolean func_184222_aU() {
    return false;
  }
  
  public boolean b() {
    try {
      switch (b.a[y().ordinal()]) {
        default:
          return false;
        case 1:
        case 2:
        case 3:
        case 4:
          break;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return true;
  }
  
  void aa() {
    this.Z = new Vec3d(this.field_70159_w, this.field_70181_x, this.field_70179_y);
    this.bD = func_174791_d();
    this.W = func_174791_d().func_178787_e(this.Z);
    this.Z = this.Z.func_186678_a(0.9D);
  }
  
  public void func_70071_h_() {
    boolean bool = k();
    try {
      if (bool) {
        E();
      } else {
        c();
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      aa();
      super.func_70071_h_();
      if (bool) {
        au();
      } else {
        R();
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (this.field_70170_p.field_72995_K)
        X(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  public boolean B() {
    return false;
  }
  
  @SideOnly(Side.CLIENT)
  void X() {
    try {
      if (y() != fp.GIVE_COIN)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    int i = fp.GIVE_COIN.ticksPlaying[1];
    try {
      if (i == 95)
        cc.a((EntityPlayer)(Minecraft.func_71410_x()).field_71439_g, this); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (i > 25)
        try {
          if (i < 38) {
            Vec3d vec3d1 = func_174791_d();
            Vec3d vec3d2 = b("weapon").func_178787_e(vec3d1);
            Vec3d vec3d3 = b("offhand").func_178787_e(vec3d1);
            ez.b = 0.5F;
            float f;
            for (f = 0.0F; f < 1.0F; f += 0.2F) {
              Vec3d vec3d = b6.a(vec3d2, vec3d3, f);
              (Minecraft.func_71410_x()).field_71452_i.func_78873_a((Particle)new ez(this.field_70170_p, vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c));
            } 
            return;
          } 
          return;
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  void E() {
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    func_189654_d((ab() != null));
  }
  
  void au() {
    try {
      if (!func_70090_H())
        try {
          if (!func_189652_ae())
            try {
              if (this.field_70181_x < 0.0D)
                try {
                  if (y() != fp.MASTERBATE)
                    this.field_70181_x *= 0.4000000059604645D; 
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
    try {
      aB();
      aj();
      aq();
      aw();
      C();
      Y();
      o();
      if (M() == null)
        this.ap = false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  void o() {
    try {
      if (this.field_70170_p.field_72995_K)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (y() != fp.RAPE_CUM)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (fp.RAPE_CUM.ticksPlaying[0] < 28)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    a(false);
    b(fp.NULL);
    EntityPlayer entityPlayer = S();
    try {
      e((UUID)null);
      if (entityPlayer == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    entityPlayer.func_70634_a(entityPlayer.field_70165_t, Math.ceil(entityPlayer.field_70163_u) + 1.0D, entityPlayer.field_70161_v);
    ge.b.sendTo(new gz(true), (EntityPlayerMP)entityPlayer);
  }
  
  void Y() {
    try {
      if (this.field_70170_p.field_72995_K)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (y() != fp.CORRUPT_CUM)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (fp.CORRUPT_CUM.ticksPlaying[0] < 30)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    a(false);
    b(fp.NULL);
    EntityPlayer entityPlayer = S();
    try {
      e((UUID)null);
      if (entityPlayer == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    entityPlayer.func_70634_a(entityPlayer.field_70165_t, Math.ceil(entityPlayer.field_70163_u) + 1.0D, entityPlayer.field_70161_v);
    ge.b.sendTo(new gz(true), (EntityPlayerMP)entityPlayer);
  }
  
  static boolean a(BlockPos paramBlockPos, World paramWorld) {
    // Byte code:
    //   0: getstatic com/trolmastercard/sexmod/fq.c : Ljava/util/List;
    //   3: invokeinterface iterator : ()Ljava/util/Iterator;
    //   8: astore_2
    //   9: aload_2
    //   10: invokeinterface hasNext : ()Z
    //   15: ifeq -> 52
    //   18: aload_2
    //   19: invokeinterface next : ()Ljava/lang/Object;
    //   24: checkcast net/minecraft/util/math/BlockPos
    //   27: astore_3
    //   28: aload_0
    //   29: aload_3
    //   30: invokevirtual func_177951_i : (Lnet/minecraft/util/math/Vec3i;)D
    //   33: invokestatic sqrt : (D)D
    //   36: ldc2_w 1000.0
    //   39: dcmpg
    //   40: ifge -> 49
    //   43: iconst_0
    //   44: ireturn
    //   45: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   48: athrow
    //   49: goto -> 9
    //   52: invokestatic ad : ()Ljava/util/List;
    //   55: invokeinterface iterator : ()Ljava/util/Iterator;
    //   60: astore_2
    //   61: aload_2
    //   62: invokeinterface hasNext : ()Z
    //   67: ifeq -> 142
    //   70: aload_2
    //   71: invokeinterface next : ()Ljava/lang/Object;
    //   76: checkcast com/trolmastercard/sexmod/em
    //   79: astore_3
    //   80: aload_3
    //   81: getfield field_70170_p : Lnet/minecraft/world/World;
    //   84: getfield field_72995_K : Z
    //   87: ifeq -> 97
    //   90: goto -> 61
    //   93: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   96: athrow
    //   97: aload_3
    //   98: instanceof com/trolmastercard/sexmod/f_
    //   101: ifne -> 111
    //   104: goto -> 61
    //   107: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   110: athrow
    //   111: aload_3
    //   112: getfield field_70128_L : Z
    //   115: ifeq -> 125
    //   118: goto -> 61
    //   121: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   124: athrow
    //   125: aload_3
    //   126: aload_0
    //   127: invokevirtual func_174818_b : (Lnet/minecraft/util/math/BlockPos;)D
    //   130: ldc2_w 1000000.0
    //   133: dcmpg
    //   134: ifge -> 139
    //   137: iconst_0
    //   138: ireturn
    //   139: goto -> 61
    //   142: goto -> 146
    //   145: astore_2
    //   146: aload_0
    //   147: invokevirtual func_177956_o : ()I
    //   150: istore_2
    //   151: iload_2
    //   152: i2f
    //   153: ldc 15.0
    //   155: aload_0
    //   156: invokevirtual func_177956_o : ()I
    //   159: i2f
    //   160: fadd
    //   161: fcmpg
    //   162: ifge -> 215
    //   165: aload_1
    //   166: new net/minecraft/util/math/BlockPos
    //   169: dup
    //   170: aload_0
    //   171: invokevirtual func_177958_n : ()I
    //   174: iload_2
    //   175: aload_0
    //   176: invokevirtual func_177952_p : ()I
    //   179: invokespecial <init> : (III)V
    //   182: invokevirtual func_180495_p : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;
    //   185: invokeinterface func_177230_c : ()Lnet/minecraft/block/Block;
    //   190: getstatic net/minecraft/init/Blocks.field_150350_a : Lnet/minecraft/block/Block;
    //   193: if_acmpeq -> 209
    //   196: goto -> 203
    //   199: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   202: athrow
    //   203: iconst_0
    //   204: ireturn
    //   205: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   208: athrow
    //   209: iinc #2, 1
    //   212: goto -> 151
    //   215: aload_0
    //   216: invokevirtual func_177956_o : ()I
    //   219: istore_2
    //   220: iload_2
    //   221: i2f
    //   222: aload_0
    //   223: invokevirtual func_177956_o : ()I
    //   226: i2f
    //   227: ldc 5.0
    //   229: fsub
    //   230: fcmpl
    //   231: ifle -> 284
    //   234: aload_1
    //   235: new net/minecraft/util/math/BlockPos
    //   238: dup
    //   239: aload_0
    //   240: invokevirtual func_177958_n : ()I
    //   243: iload_2
    //   244: aload_0
    //   245: invokevirtual func_177952_p : ()I
    //   248: invokespecial <init> : (III)V
    //   251: invokevirtual func_180495_p : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;
    //   254: invokeinterface func_177230_c : ()Lnet/minecraft/block/Block;
    //   259: instanceof net/minecraft/block/BlockLiquid
    //   262: ifeq -> 278
    //   265: goto -> 272
    //   268: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   271: athrow
    //   272: iconst_0
    //   273: ireturn
    //   274: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   277: athrow
    //   278: iinc #2, -1
    //   281: goto -> 220
    //   284: iconst_1
    //   285: ireturn
    // Exception table:
    //   from	to	target	type
    //   28	45	45	java/util/ConcurrentModificationException
    //   52	138	145	java/util/ConcurrentModificationException
    //   80	93	93	java/util/ConcurrentModificationException
    //   97	107	107	java/util/ConcurrentModificationException
    //   111	121	121	java/util/ConcurrentModificationException
    //   139	142	145	java/util/ConcurrentModificationException
    //   151	196	199	java/util/ConcurrentModificationException
    //   165	205	205	java/util/ConcurrentModificationException
    //   220	265	268	java/util/ConcurrentModificationException
    //   234	274	274	java/util/ConcurrentModificationException
  }
  
  void aw() {
    EntityPlayer entityPlayer = ab();
    fp fp1 = y();
    try {
      if (entityPlayer == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (fp1 != fp.BOOST)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    boolean bool = g0.a() ? false : true;
    try {
      if (fp1.ticksPlaying[bool] < 13)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (fp1.ticksPlaying[bool] == 13)
        this.al = 6.0F; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    Vec3d vec3d = entityPlayer.func_70676_i(0.0F).func_72432_b();
    this.field_70159_w = vec3d.field_72450_a * this.al;
    this.field_70181_x = vec3d.field_72448_b * this.al;
    this.field_70179_y = vec3d.field_72449_c * this.al;
    this.al *= 0.94F;
  }
  
  void c() {
    n();
    j();
    ah();
  }
  
  void R() {
    try {
      a(this, 0.0F);
      h();
      aj();
      af();
      L();
      F();
      C();
      u();
      if (this.field_70170_p.field_72995_K)
        H(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  void u() {
    try {
      if (this.field_70170_p.field_72995_K)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (y() != fp.CORRUPT_CUM)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (fp.CORRUPT_CUM.ticksPlaying[0] >= 30)
        b(fp.GIVE_COIN); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  void C() {
    try {
      if (((Boolean)this.m.func_187225_a(L)).booleanValue()) {
        this.bb = true;
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      switch (b.a[y().ordinal()]) {
        case 5:
        case 6:
        case 7:
        case 8:
        case 9:
        case 10:
        case 11:
        case 12:
        case 13:
          this.bb = true;
        case 14:
          return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.bb = false;
  }
  
  public boolean m() {
    try {
      if (y() != fp.CORRUPT_INTRO)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return this.U;
  }
  
  void F() {
    try {
      if (!this.field_70170_p.field_72995_K)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (y() == fp.KNOCK_OUT_STAND_UP)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.aL = true;
  }
  
  void j() {
    this.aO.func_186735_a(func_110143_aJ() / func_110138_aP());
  }
  
  void n() {
    try {
      if (((Boolean)this.m.func_187225_a(bP)).booleanValue())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    func_189654_d((M() != null));
  }
  
  void L() {
    try {
      if (y() != fp.ATTACK_SWORD) {
        this.ap = false;
        this.bu = false;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  protected void func_85033_bc() {}
  
  public void func_70690_d(PotionEffect paramPotionEffect) {}
  
  void af() {
    try {
      if (!this.field_70170_p.field_72995_K)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (!this.bu)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    Vec3d vec3d1 = func_174791_d();
    Vec3d vec3d2 = b("weaponStart").func_178787_e(vec3d1);
    Vec3d vec3d3 = b("weaponEnd").func_178787_e(vec3d1);
    float f1 = 0.1F;
    Random random = func_70681_au();
    float f2 = 0.0F;
    while (f2 < 1.0F) {
      Vec3d vec3d = b6.a(vec3d2, vec3d3, f2);
      byte b1 = 0;
      while (true) {
        try {
          if (b1 < 3) {
            try {
            
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            } 
            try {
            
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            } 
            try {
            
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            } 
            this.field_70170_p.func_175688_a(EnumParticleTypes.DRAGON_BREATH, vec3d.field_72450_a + random.nextDouble() * 0.25D * (random.nextBoolean() ? true : -1), vec3d.field_72448_b + random.nextDouble() * 0.25D * (random.nextBoolean() ? true : -1), vec3d.field_72449_c + random.nextDouble() * 0.25D * (random.nextBoolean() ? true : -1), 0.0D, 0.0D, 0.0D, new int[0]);
            b1++;
            continue;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        f2 += f1;
      } 
    } 
    byte b = 0;
    while (true) {
      try {
        if (b < 3) {
          try {
          
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          try {
          
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          try {
          
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          try {
          
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          this.field_70170_p.func_175688_a(EnumParticleTypes.DRAGON_BREATH, vec3d3.field_72450_a + random.nextDouble() * 0.25D * (random.nextBoolean() ? true : -1) * (random.nextBoolean() ? true : -1), vec3d3.field_72448_b + random.nextDouble() * 0.25D * (random.nextBoolean() ? true : -1), vec3d3.field_72449_c + random.nextDouble() * 0.25D * (random.nextBoolean() ? true : -1), 0.0D, 0.0D, 0.0D, new int[0]);
          b++;
          continue;
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      break;
    } 
  }
  
  @SideOnly(Side.CLIENT)
  public void ag() {
    try {
      if (y() == fp.GALATH_DE_SUMMON)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.C.tickOffset = 0.0D;
  }
  
  public String ab() {
    EntityPlayer entityPlayer = z();
    try {
      if (entityPlayer == null)
        return super.ab(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return String.format("%s %s[%s]", new Object[] { super.ab(), TextFormatting.DARK_PURPLE, entityPlayer.func_70005_c_() });
  }
  
  void h() {
    try {
      this.b2.a = false;
      this.V.a = false;
      if (this.ad < 9.0F)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (this.ad > 30.0F)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.b2.a = true;
    this.V.a = true;
    boolean bool = ((Boolean)this.m.func_187225_a(ay)).booleanValue();
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    Vec3d vec3d1 = func_174791_d().func_178787_e(ck.a(bool ? ck.c(bz) : bz, 180.0F + this.field_70761_aq));
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    Vec3d vec3d2 = func_174791_d().func_178787_e(ck.a(bool ? ck.c(bC) : bC, 180.0F + this.field_70761_aq));
    this.b2.func_70012_b(vec3d1.field_72450_a, vec3d1.field_72448_b, vec3d1.field_72449_c, this.field_70761_aq, 0.0F);
    this.V.func_70012_b(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c, this.field_70761_aq, 0.0F);
    this.b2.func_70071_h_();
    this.V.func_70071_h_();
  }
  
  void ah() {
    try {
      if (y() != fp.SUMMON_SKELETON) {
        this.ad = 0;
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (this.ad++ > 45)
        this.ad = 0; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  public f2 d() {
    return new f2(this.a9, this.bg, this.b4, this.a_);
  }
  
  void aj() {
    this.b4 = this.a9;
    this.a_ = this.bg;
    Vec3d vec3d1 = this.W.func_178788_d(this.bD);
    Vec3d vec3d2 = ck.a(vec3d1, this.field_70761_aq + 180.0F);
    this.a9 = gc.c(be.b(vec3d2.field_72449_c * 40.0D, -50.0D, 50.0D));
    this.bg = gc.c(be.b(vec3d2.field_72450_a * 40.0D, -50.0D, 50.0D));
  }
  
  public void f(Vec3d paramVec3d) {
    try {
      if (((Boolean)this.m.func_187225_a(bP)).booleanValue())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      this.m.func_187227_b(bP, Boolean.valueOf(true));
      if (this.bZ != null)
        this.bZ.e(this); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.bZ = null;
    Vec3d vec3d1 = func_174791_d();
    Random random = func_70681_au();
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    Vec3d vec3d2 = (paramVec3d == null) ? (new Vec3d(random.nextDouble(), random.nextDouble(), random.nextDouble())).func_72432_b() : vec3d1.func_178788_d(paramVec3d).func_72432_b();
    func_70016_h(vec3d2.field_72450_a * 1.0D, 1.0D, vec3d2.field_72449_c * 1.0D);
    b(fp.KNOCK_OUT_FLY);
    func_189654_d(false);
    this.field_70145_X = false;
    func_70661_as().func_75499_g();
    a(this, c.GIRLS_GALATH_AAA, true);
  }
  
  void a(Entity paramEntity) {
    em.a(this, TextFormatting.YELLOW + "Galath is paralyzed! Now it's time to corrupt her");
    em.a(this, TextFormatting.GRAY + "(Walk to her and right click her)");
    ge.b.sendToAllTracking(new bv(func_174791_d(), true), (Entity)this);
    f((Vec3d)null);
    this.m.func_187227_b(L, Boolean.valueOf(true));
  }
  
  public void func_70619_bc() {
    try {
      if (this.P) {
        v.a(this);
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      P();
      super.func_70619_bc();
      this.o.a = x();
      if (k()) {
        ae();
      } else {
        an();
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  void P() {
    try {
      if (this.bK)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    f(bj.c(this));
    this.bK = true;
  }
  
  boolean x() {
    try {
      if (y() != fp.NULL)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (Math.abs(this.field_70159_w) + Math.abs(this.field_70179_y) > 0.01D)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return true;
  }
  
  void aq() {
    try {
      if (!this.field_70170_p.field_72995_K)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (ab() != null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = z();
    try {
      if (entityPlayer == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    d(entityPlayer);
  }
  
  void d(EntityPlayer paramEntityPlayer) {
    ei ei = ei.d(paramEntityPlayer.getPersistentID());
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    Vec3d vec3d1 = new Vec3d(paramEntityPlayer.field_70165_t, paramEntityPlayer.field_70163_u + ((ei == null) ? paramEntityPlayer.eyeHeight : ei.func_70047_e()), paramEntityPlayer.field_70161_v);
    Vec3d vec3d2 = new Vec3d(this.field_70165_t, this.field_70163_u + func_70047_e(), this.field_70161_v);
    double d1 = vec3d2.func_72438_d(vec3d1);
    double d2 = vec3d1.field_72448_b - vec3d2.field_72448_b;
    this.field_70125_A = (float)-(Math.sin(d2 / d1) * 57.29577951308232D);
  }
  
  void ae() {
    try {
      this.aO.func_186758_d(false);
      if (!v.c(this)) {
        v.a(this);
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (ab() != null) {
        y();
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      m();
      if (aF() == null) {
        aJ();
      } else {
        am();
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  void m() {
    try {
      if (!v.b(v.b(this)))
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    boolean bool = v();
    try {
      if (bool)
        Main.LOGGER.warn("mommy thinks she got no daughter but she actually does have one. Failsafe called. Hopefully its fixed"); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  void am() {
    try {
      if (ai())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.m.func_187227_b(bT, Boolean.valueOf(false));
    ao();
  }
  
  boolean ai() {
    // Byte code:
    //   0: aload_0
    //   1: invokestatic b : (Lcom/trolmastercard/sexmod/f_;)Ljava/util/UUID;
    //   4: astore_1
    //   5: aload_1
    //   6: ifnonnull -> 15
    //   9: iconst_0
    //   10: ireturn
    //   11: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   14: athrow
    //   15: aload_0
    //   16: getfield field_70170_p : Lnet/minecraft/world/World;
    //   19: aload_1
    //   20: invokevirtual func_152378_a : (Ljava/util/UUID;)Lnet/minecraft/entity/player/EntityPlayer;
    //   23: astore_2
    //   24: aload_2
    //   25: ifnonnull -> 34
    //   28: iconst_0
    //   29: ireturn
    //   30: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   33: athrow
    //   34: aload_2
    //   35: invokevirtual func_180425_c : ()Lnet/minecraft/util/math/BlockPos;
    //   38: astore_3
    //   39: aload_0
    //   40: aload_3
    //   41: invokevirtual a : (Lnet/minecraft/util/math/BlockPos;)Z
    //   44: ifne -> 53
    //   47: iconst_0
    //   48: ireturn
    //   49: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   52: athrow
    //   53: aload_0
    //   54: getfield bZ : Lcom/trolmastercard/sexmod/h8;
    //   57: ifnull -> 80
    //   60: aload_0
    //   61: getfield bZ : Lcom/trolmastercard/sexmod/h8;
    //   64: aload_0
    //   65: invokevirtual e : (Lcom/trolmastercard/sexmod/f_;)V
    //   68: aload_0
    //   69: aconst_null
    //   70: putfield bZ : Lcom/trolmastercard/sexmod/h8;
    //   73: goto -> 80
    //   76: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   79: athrow
    //   80: aload_0
    //   81: aload_2
    //   82: invokevirtual func_70032_d : (Lnet/minecraft/entity/Entity;)F
    //   85: fstore #4
    //   87: aload_0
    //   88: invokevirtual func_70661_as : ()Lnet/minecraft/pathfinding/PathNavigate;
    //   91: astore #5
    //   93: fload #4
    //   95: ldc 4.0
    //   97: fcmpg
    //   98: ifge -> 112
    //   101: aload #5
    //   103: invokevirtual func_75499_g : ()V
    //   106: iconst_0
    //   107: ireturn
    //   108: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   111: athrow
    //   112: fload #4
    //   114: ldc 16.0
    //   116: fcmpl
    //   117: ifle -> 136
    //   120: aload #5
    //   122: invokevirtual func_75499_g : ()V
    //   125: aload_0
    //   126: aload_2
    //   127: invokevirtual b : (Lnet/minecraft/entity/player/EntityPlayer;)V
    //   130: iconst_1
    //   131: ireturn
    //   132: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   135: athrow
    //   136: aload_0
    //   137: getfield aq : Lnet/minecraft/pathfinding/Path;
    //   140: invokestatic a : (Lnet/minecraft/pathfinding/Path;)Lnet/minecraft/util/math/BlockPos;
    //   143: aload_3
    //   144: invokevirtual func_177951_i : (Lnet/minecraft/util/math/Vec3i;)D
    //   147: ldc2_w 16.0
    //   150: dcmpl
    //   151: ifle -> 214
    //   154: aload_0
    //   155: getfield field_70122_E : Z
    //   158: ifne -> 174
    //   161: goto -> 168
    //   164: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   167: athrow
    //   168: iconst_1
    //   169: ireturn
    //   170: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   173: athrow
    //   174: aload_0
    //   175: aload_0
    //   176: aload_2
    //   177: aload_3
    //   178: invokevirtual a : (Lnet/minecraft/entity/player/EntityPlayer;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/pathfinding/Path;
    //   181: putfield aq : Lnet/minecraft/pathfinding/Path;
    //   184: aload_0
    //   185: getfield aq : Lnet/minecraft/pathfinding/Path;
    //   188: ifnonnull -> 203
    //   191: aload_0
    //   192: aload_2
    //   193: invokevirtual b : (Lnet/minecraft/entity/player/EntityPlayer;)V
    //   196: goto -> 214
    //   199: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   202: athrow
    //   203: aload #5
    //   205: aload_0
    //   206: getfield aq : Lnet/minecraft/pathfinding/Path;
    //   209: dconst_1
    //   210: invokevirtual func_75484_a : (Lnet/minecraft/pathfinding/Path;D)Z
    //   213: pop
    //   214: aload_0
    //   215: getfield aq : Lnet/minecraft/pathfinding/Path;
    //   218: ifnull -> 238
    //   221: aload_0
    //   222: getfield aq : Lnet/minecraft/pathfinding/Path;
    //   225: invokevirtual func_75879_b : ()Z
    //   228: ifeq -> 244
    //   231: goto -> 238
    //   234: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   237: athrow
    //   238: iconst_0
    //   239: ireturn
    //   240: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   243: athrow
    //   244: aload_2
    //   245: invokevirtual func_70051_ag : ()Z
    //   248: ifne -> 269
    //   251: aload_0
    //   252: aload_2
    //   253: invokevirtual func_70032_d : (Lnet/minecraft/entity/Entity;)F
    //   256: ldc 7.0
    //   258: fcmpl
    //   259: ifle -> 277
    //   262: goto -> 269
    //   265: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   268: athrow
    //   269: iconst_1
    //   270: goto -> 278
    //   273: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   276: athrow
    //   277: iconst_0
    //   278: istore #6
    //   280: iload #6
    //   282: ifeq -> 295
    //   285: ldc2_w 0.550000011920929
    //   288: goto -> 298
    //   291: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   294: athrow
    //   295: ldc2_w 0.5
    //   298: dstore #7
    //   300: fload #4
    //   302: ldc 5.0
    //   304: fdiv
    //   305: f2d
    //   306: invokestatic floor : (D)D
    //   309: ldc2_w 0.2
    //   312: dmul
    //   313: dstore #9
    //   315: dload #7
    //   317: dload #9
    //   319: dadd
    //   320: dstore #7
    //   322: aload_0
    //   323: invokevirtual func_70090_H : ()Z
    //   326: ifeq -> 337
    //   329: dload #7
    //   331: ldc2_w 60.0
    //   334: dmul
    //   335: dstore #7
    //   337: aload #5
    //   339: dload #7
    //   341: invokevirtual func_75489_a : (D)V
    //   344: aload_0
    //   345: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   348: getstatic com/trolmastercard/sexmod/f_.bT : Lnet/minecraft/network/datasync/DataParameter;
    //   351: iload #6
    //   353: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   356: invokevirtual func_187227_b : (Lnet/minecraft/network/datasync/DataParameter;Ljava/lang/Object;)V
    //   359: aload_0
    //   360: aconst_null
    //   361: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   364: iconst_1
    //   365: ireturn
    // Exception table:
    //   from	to	target	type
    //   5	11	11	java/util/ConcurrentModificationException
    //   24	30	30	java/util/ConcurrentModificationException
    //   39	49	49	java/util/ConcurrentModificationException
    //   53	73	76	java/util/ConcurrentModificationException
    //   93	108	108	java/util/ConcurrentModificationException
    //   112	132	132	java/util/ConcurrentModificationException
    //   136	161	164	java/util/ConcurrentModificationException
    //   154	170	170	java/util/ConcurrentModificationException
    //   174	199	199	java/util/ConcurrentModificationException
    //   214	231	234	java/util/ConcurrentModificationException
    //   221	240	240	java/util/ConcurrentModificationException
    //   244	262	265	java/util/ConcurrentModificationException
    //   251	273	273	java/util/ConcurrentModificationException
    //   280	291	291	java/util/ConcurrentModificationException
  }
  
  boolean a(BlockPos paramBlockPos) {
    try {
      if (this.bZ == null)
        return true; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    BlockPos blockPos = func_180425_c();
    int i = Math.abs(paramBlockPos.func_177958_n() - blockPos.func_177958_n()) + Math.abs(paramBlockPos.func_177958_n() - blockPos.func_177958_n());
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return (i > 16);
  }
  
  protected void b(EntityPlayer paramEntityPlayer) {
    BlockPos blockPos;
    byte b = 0;
    do {
      blockPos = paramEntityPlayer.func_180425_c().func_177982_a(r.f.nextInt(4), 0, r.f.nextInt(4));
    } while (++b < 20 && !func_184595_k(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p()));
    try {
      if (b >= 20)
        func_70107_b(paramEntityPlayer.field_70165_t, paramEntityPlayer.field_70163_u, paramEntityPlayer.field_70161_v); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.field_70159_w = 0.0D;
    this.field_70181_x = 0.0D;
    this.field_70179_y = 0.0D;
  }
  
  @Nullable
  Path a(EntityPlayer paramEntityPlayer, BlockPos paramBlockPos) {
    PathNavigate pathNavigate = func_70661_as();
    return pathNavigate.func_75494_a((Entity)paramEntityPlayer);
  }
  
  void aJ() {
    at();
    ay();
  }
  
  void y() {
    try {
      this.bG = null;
      this.aC = 0;
      if (this.bZ != null) {
        this.bZ.e(this);
        this.bZ = null;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  void at() {
    try {
      if (!this.field_70122_E)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (aF() != null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (y() == fp.HUG_MANG)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (v.b(v.f(f())))
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    BlockPos blockPos1 = func_180425_c();
    BlockPos blockPos2 = blockPos1.func_177963_a(-15.0D, -15.0D, -15.0D);
    BlockPos blockPos3 = blockPos1.func_177963_a(15.0D, 15.0D, 15.0D);
    AxisAlignedBB axisAlignedBB = new AxisAlignedBB(blockPos2, blockPos3);
    List list = this.field_70170_p.func_72872_a(f8.class, axisAlignedBB);
    f8 f8 = null;
    for (f8 f81 : list) {
      try {
        if (f81.field_70128_L)
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (f81.a(true) != null)
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      f8 = f81;
    } 
    try {
      if (f8 == null) {
        try {
          if (y() == fp.RUN) {
            b((fp)null);
            func_70661_as().func_75499_g();
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      this.f = func_70661_as();
      if (f8.func_70032_d((Entity)this) <= 3.65F) {
        this.f.func_75499_g();
        b(fp.HUG_MANG);
        this.field_70159_w = 0.0D;
        this.field_70181_x = 0.0D;
        this.field_70179_y = 0.0D;
        c(func_174791_d());
        a(true);
        a(f8.f());
        f8.a(f());
        f8.b(fp.RIDE_MOMMY_HEAD);
        v.e(f());
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    Vec3d vec3d1 = func_174791_d();
    Vec3d vec3d2 = f8.func_174791_d();
    Vec3d vec3d3 = vec3d2.func_178788_d(vec3d1);
    float f = (float)gc.b(Math.atan2(vec3d3.field_72449_c, vec3d3.field_72450_a)) - 90.0F;
    b(f);
    this.f.func_75499_g();
    this.f.func_75497_a((Entity)f8, 0.6499999761581421D);
    b(fp.RUN);
  }
  
  void ay() {
    // Byte code:
    //   0: aload_0
    //   1: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   4: astore_1
    //   5: aload_1
    //   6: getstatic com/trolmastercard/sexmod/fp.RUN : Lcom/trolmastercard/sexmod/fp;
    //   9: if_acmpne -> 17
    //   12: return
    //   13: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   16: athrow
    //   17: aload_1
    //   18: getstatic com/trolmastercard/sexmod/fp.HUG_MANG : Lcom/trolmastercard/sexmod/fp;
    //   21: if_acmpne -> 29
    //   24: return
    //   25: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   28: athrow
    //   29: aload_0
    //   30: invokevirtual Q : ()Z
    //   33: ifne -> 50
    //   36: aload_1
    //   37: getstatic com/trolmastercard/sexmod/fp.MASTERBATE : Lcom/trolmastercard/sexmod/fp;
    //   40: if_acmpne -> 62
    //   43: goto -> 50
    //   46: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   49: athrow
    //   50: aload_0
    //   51: invokevirtual func_70661_as : ()Lnet/minecraft/pathfinding/PathNavigate;
    //   54: invokevirtual func_75499_g : ()V
    //   57: return
    //   58: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   61: athrow
    //   62: aload_0
    //   63: getfield field_70170_p : Lnet/minecraft/world/World;
    //   66: aload_0
    //   67: ldc2_w 15.0
    //   70: invokevirtual func_72890_a : (Lnet/minecraft/entity/Entity;D)Lnet/minecraft/entity/player/EntityPlayer;
    //   73: astore_2
    //   74: aload_0
    //   75: invokevirtual J : ()Z
    //   78: ifeq -> 142
    //   81: aload_2
    //   82: ifnull -> 142
    //   85: goto -> 92
    //   88: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   91: athrow
    //   92: aload_2
    //   93: aload_0
    //   94: invokevirtual func_70032_d : (Lnet/minecraft/entity/Entity;)F
    //   97: fconst_2
    //   98: fcmpg
    //   99: ifge -> 142
    //   102: goto -> 109
    //   105: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   108: athrow
    //   109: aload_2
    //   110: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   113: aload_0
    //   114: invokevirtual O : ()Ljava/util/UUID;
    //   117: invokevirtual equals : (Ljava/lang/Object;)Z
    //   120: ifeq -> 142
    //   123: goto -> 130
    //   126: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   129: athrow
    //   130: aload_0
    //   131: invokevirtual func_70661_as : ()Lnet/minecraft/pathfinding/PathNavigate;
    //   134: invokevirtual func_75499_g : ()V
    //   137: return
    //   138: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   141: athrow
    //   142: aload_0
    //   143: getfield bG : Lnet/minecraft/util/math/BlockPos;
    //   146: ifnull -> 209
    //   149: aload_0
    //   150: aload_0
    //   151: getfield bG : Lnet/minecraft/util/math/BlockPos;
    //   154: invokevirtual func_177958_n : ()I
    //   157: i2d
    //   158: aload_0
    //   159: getfield bG : Lnet/minecraft/util/math/BlockPos;
    //   162: invokevirtual func_177956_o : ()I
    //   165: i2d
    //   166: aload_0
    //   167: getfield bG : Lnet/minecraft/util/math/BlockPos;
    //   170: invokevirtual func_177952_p : ()I
    //   173: i2d
    //   174: invokevirtual func_70011_f : (DDD)D
    //   177: aload_0
    //   178: invokevirtual i : ()D
    //   181: dcmpl
    //   182: ifgt -> 209
    //   185: goto -> 192
    //   188: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   191: athrow
    //   192: aload_0
    //   193: getfield aC : I
    //   196: sipush #175
    //   199: if_icmple -> 373
    //   202: goto -> 209
    //   205: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   208: athrow
    //   209: aload_0
    //   210: invokevirtual func_70681_au : ()Ljava/util/Random;
    //   213: invokevirtual nextBoolean : ()Z
    //   216: ifeq -> 234
    //   219: goto -> 226
    //   222: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   225: athrow
    //   226: iconst_1
    //   227: goto -> 235
    //   230: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   233: athrow
    //   234: iconst_m1
    //   235: aload_0
    //   236: invokevirtual func_70681_au : ()Ljava/util/Random;
    //   239: bipush #10
    //   241: invokevirtual nextInt : (I)I
    //   244: imul
    //   245: istore_3
    //   246: aload_0
    //   247: invokevirtual func_70681_au : ()Ljava/util/Random;
    //   250: invokevirtual nextBoolean : ()Z
    //   253: ifeq -> 264
    //   256: iconst_1
    //   257: goto -> 265
    //   260: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   263: athrow
    //   264: iconst_m1
    //   265: aload_0
    //   266: invokevirtual func_70681_au : ()Ljava/util/Random;
    //   269: bipush #10
    //   271: invokevirtual nextInt : (I)I
    //   274: imul
    //   275: istore #4
    //   277: aload_0
    //   278: getfield field_70170_p : Lnet/minecraft/world/World;
    //   281: getfield field_73011_w : Lnet/minecraft/world/WorldProvider;
    //   284: invokevirtual func_186058_p : ()Lnet/minecraft/world/DimensionType;
    //   287: getstatic net/minecraft/world/DimensionType.NETHER : Lnet/minecraft/world/DimensionType;
    //   290: if_acmpne -> 308
    //   293: aload_0
    //   294: getfield field_70163_u : D
    //   297: invokestatic ceil : (D)D
    //   300: d2i
    //   301: goto -> 334
    //   304: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   307: athrow
    //   308: aload_0
    //   309: getfield field_70170_p : Lnet/minecraft/world/World;
    //   312: aload_0
    //   313: invokevirtual func_180425_c : ()Lnet/minecraft/util/math/BlockPos;
    //   316: invokevirtual func_177958_n : ()I
    //   319: iload_3
    //   320: iadd
    //   321: aload_0
    //   322: invokevirtual func_180425_c : ()Lnet/minecraft/util/math/BlockPos;
    //   325: invokevirtual func_177952_p : ()I
    //   328: iload #4
    //   330: iadd
    //   331: invokestatic a : (Lnet/minecraft/world/World;II)I
    //   334: istore #5
    //   336: aload_0
    //   337: new net/minecraft/util/math/BlockPos
    //   340: dup
    //   341: aload_0
    //   342: invokevirtual func_180425_c : ()Lnet/minecraft/util/math/BlockPos;
    //   345: invokevirtual func_177958_n : ()I
    //   348: iload_3
    //   349: iadd
    //   350: iload #5
    //   352: aload_0
    //   353: invokevirtual func_180425_c : ()Lnet/minecraft/util/math/BlockPos;
    //   356: invokevirtual func_177952_p : ()I
    //   359: iload #4
    //   361: iadd
    //   362: invokespecial <init> : (III)V
    //   365: putfield bG : Lnet/minecraft/util/math/BlockPos;
    //   368: aload_0
    //   369: iconst_0
    //   370: putfield aC : I
    //   373: aload_0
    //   374: getfield bG : Lnet/minecraft/util/math/BlockPos;
    //   377: aload_0
    //   378: invokevirtual func_180425_c : ()Lnet/minecraft/util/math/BlockPos;
    //   381: invokevirtual func_177951_i : (Lnet/minecraft/util/math/Vec3i;)D
    //   384: invokestatic sqrt : (D)D
    //   387: ldc2_w 2.0
    //   390: dcmpl
    //   391: ifle -> 440
    //   394: aload_0
    //   395: invokevirtual func_70661_as : ()Lnet/minecraft/pathfinding/PathNavigate;
    //   398: aload_0
    //   399: getfield bG : Lnet/minecraft/util/math/BlockPos;
    //   402: invokevirtual func_177958_n : ()I
    //   405: i2d
    //   406: aload_0
    //   407: getfield bG : Lnet/minecraft/util/math/BlockPos;
    //   410: invokevirtual func_177956_o : ()I
    //   413: i2d
    //   414: aload_0
    //   415: getfield bG : Lnet/minecraft/util/math/BlockPos;
    //   418: invokevirtual func_177952_p : ()I
    //   421: i2d
    //   422: ldc2_w 0.3499999940395355
    //   425: invokevirtual func_75492_a : (DDDD)Z
    //   428: pop
    //   429: aload_0
    //   430: invokevirtual k : ()V
    //   433: goto -> 450
    //   436: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   439: athrow
    //   440: aload_0
    //   441: dup
    //   442: getfield aC : I
    //   445: iconst_1
    //   446: iadd
    //   447: putfield aC : I
    //   450: return
    // Exception table:
    //   from	to	target	type
    //   5	13	13	java/util/ConcurrentModificationException
    //   17	25	25	java/util/ConcurrentModificationException
    //   29	43	46	java/util/ConcurrentModificationException
    //   36	58	58	java/util/ConcurrentModificationException
    //   74	85	88	java/util/ConcurrentModificationException
    //   81	102	105	java/util/ConcurrentModificationException
    //   92	123	126	java/util/ConcurrentModificationException
    //   109	138	138	java/util/ConcurrentModificationException
    //   142	185	188	java/util/ConcurrentModificationException
    //   149	202	205	java/util/ConcurrentModificationException
    //   192	219	222	java/util/ConcurrentModificationException
    //   209	230	230	java/util/ConcurrentModificationException
    //   246	260	260	java/util/ConcurrentModificationException
    //   277	304	304	java/util/ConcurrentModificationException
    //   373	436	436	java/util/ConcurrentModificationException
  }
  
  BlockPos av() {
    UUID uUID = v.b(this);
    try {
      if (uUID == null)
        return BlockPos.field_177992_a; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
    try {
      if (entityPlayer == null)
        return BlockPos.field_177992_a; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return entityPlayer.func_180425_c();
  }
  
  double i() {
    return Math.sqrt(1800.0D);
  }
  
  @Nullable
  public EntityPlayer ab() {
    List<EntityPlayer> list = func_184188_bt();
    try {
      if (list.isEmpty())
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (list.get(0) instanceof EntityPlayer)
        return list.get(0); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return null;
  }
  
  @Nullable
  public UUID ax() {
    EntityPlayer entityPlayer = ab();
    try {
      if (entityPlayer == null)
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return entityPlayer.getPersistentID();
  }
  
  public void g(String paramString) {
    super.g(paramString);
    UUID uUID = O();
    try {
      if (uUID == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    gy.a(uUID, fy.GALATH, paramString);
  }
  
  public void d(Vec3d paramVec3d) {
    this.field_70159_w += paramVec3d.field_72450_a;
    this.field_70179_y += paramVec3d.field_72449_c;
    this.field_70181_x = paramVec3d.field_72448_b / 2.0D;
  }
  
  public void t() {
    e((UUID)null);
    b((fp)null);
  }
  
  void aB() {
    EntityPlayer entityPlayer = ab();
    try {
      if (entityPlayer == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.field_70760_ar = entityPlayer.field_70758_at;
    this.field_70761_aq = entityPlayer.field_70759_as;
  }
  
  void an() {
    this.aO.func_186758_d(true);
    ao();
    as();
  }
  
  void ao() {
    try {
      if (fp.a(this, new fp[] { fp.MASTERBATE, fp.HUG_MANG }))
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (ae() != null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    Q();
    I();
    D();
    q();
    J();
    T();
    S();
    b();
    ad();
    aG();
    aA();
    aD();
    O();
    Z();
  }
  
  void Q() {
    try {
      if (!k())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (M() != null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    int i = ((Integer)this.m.func_187225_a(bq)).intValue();
    try {
      if (i == -1)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (this.bZ != null)
        this.bZ.e(this); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.bZ = null;
    b(fp.NULL);
  }
  
  void as() {
    try {
      if (M() != null) {
        this.bG = null;
        this.aC = 0;
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (((Boolean)this.m.func_187225_a(L)).booleanValue())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (((Boolean)this.m.func_187225_a(bP)).booleanValue())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    ay();
  }
  
  public void b(fp paramfp) {
    fp fp1 = y();
    try {
      if (fp1 == fp.GALATH_DE_SUMMON)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (fp1 == fp.CORRUPT_CUM)
        try {
          if (paramfp != fp.CORRUPT_FAST) {
            try {
              if (paramfp == fp.CORRUPT_SLOW)
                return; 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            } 
          } else {
            return;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (fp1 == fp.RAPE_CUM)
        try {
          if (paramfp == fp.RAPE_ON_GOING)
            return; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (fp1 == fp.MORNING_BLOWJOB_CUM)
        try {
          if (paramfp != fp.MORNING_BLOWJOB_SLOW) {
            try {
              if (paramfp == fp.MORNING_BLOWJOB_FAST)
                return; 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            } 
          } else {
            return;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (!this.field_70170_p.field_72995_K)
        try {
          if (fp.a(fp1, new fp[] { fp.CORRUPT_CUM, fp.RAPE_CUM, fp.MORNING_BLOWJOB_CUM }))
            v.a(ae(), Long.valueOf(this.field_70170_p.func_82737_E())); 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.CORRUPT_SLOW) {
        try {
          this.aT = false;
          if (fp1 == fp.CORRUPT_INTRO)
            d(false); 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (k())
            try {
              if (fp1 == fp.NULL)
                d(true); 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            }  
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (fp1 == fp.GIVE_COIN)
        try {
          if (paramfp == fp.NULL)
            try {
              if (!this.field_70170_p.field_72995_K)
                ap(); 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            }  
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (fp1 == fp.HUG_MANG)
        try {
          if (paramfp == fp.NULL)
            al(); 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (fp1 == fp.MORNING_BLOWJOB_CUM)
        try {
          if (paramfp == fp.NULL)
            aE(); 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    super.b(paramfp);
  }
  
  void aE() {
    EntityPlayer entityPlayer = S();
    try {
      if (entityPlayer != null)
        s.a.a((EntityPlayerMP)entityPlayer); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    s.a.a(this);
  }
  
  void al() {
    a(false);
    f8 f8 = a(true);
    try {
      if (f8 == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    f8.c(true);
  }
  
  void ap() {
    EntityPlayer entityPlayer = S();
    try {
      if (entityPlayer == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    ItemStack itemStack = entityPlayer.func_184614_ca();
    try {
      entityPlayer.func_184611_a(EnumHand.MAIN_HAND, new ItemStack(cc.r));
      if (!itemStack.func_190926_b())
        entityPlayer.field_71071_by.func_70441_a(itemStack); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    ge.b.sendTo(new gz(true), (EntityPlayerMP)entityPlayer);
    e((UUID)null);
    a((EntityLivingBase)null);
    entityPlayer.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.GRAY + "Defeating a succubus makes her accept the victor as her master, granting him a coin to which her soul is bound. Using the coin summons her, offering services on demand. If her master uses the coin on her or goes too far, she returns to the coin"));
    v.a(this);
    entityPlayer.func_70634_a(entityPlayer.field_70165_t, Math.ceil(entityPlayer.field_70163_u) + 1.0D, entityPlayer.field_70161_v);
  }
  
  @SideOnly(Side.CLIENT)
  void H() {
    fp fp1 = y();
    try {
      if (this.ab != fp.CORRUPT_INTRO)
        try {
          if (fp1 == fp.CORRUPT_INTRO) {
            EntityPlayerSP entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
            try {
              if (!entityPlayerSP.getPersistentID().equals(ae())) {
                this.ab = fp1;
                return;
              } 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            } 
            try {
            
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            } 
            float f = k() ? 0.0F : (I().floatValue() + 180.0F);
            ((EntityPlayer)entityPlayerSP).field_70177_z = f;
            ((EntityPlayer)entityPlayerSP).field_70126_B = f;
            ((EntityPlayer)entityPlayerSP).field_70125_A = 80.0F;
            ((EntityPlayer)entityPlayerSP).field_70127_C = 80.0F;
            this.ab = fp1;
            return;
          } 
          this.ab = fp1;
          return;
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.ab = fp1;
  }
  
  void d(boolean paramBoolean) {
    Vec3d vec3d;
    EntityPlayer entityPlayer = S();
    try {
      if (entityPlayer == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    if (paramBoolean) {
      vec3d = (new Vec3d(-0.5D, (0.5F - entityPlayer.func_70047_e()), 0.4000000059604645D)).func_178787_e(o());
    } else {
      vec3d = ck.a(new Vec3d(0.5D, (0.5F - entityPlayer.func_70047_e()), 0.4000000059604645D), I().floatValue()).func_178787_e(o());
    } 
    entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
  }
  
  @SideOnly(Side.CLIENT)
  public float v() {
    Minecraft minecraft = Minecraft.func_71410_x();
    try {
      if (minecraft.field_71474_y.field_74320_O != 0)
        return 1.0F; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      switch (b.a[y().ordinal()]) {
        case 15:
          try {
            if (!this.U)
              break; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
        case 10:
        case 11:
        case 12:
          return 0.5F;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return 1.0F;
  }
  
  protected boolean X() {
    return false;
  }
  
  public boolean v() {
    try {
      if (a(true) != null)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    f8 f8 = new f8(this.field_70170_p);
    a(f8.f());
    f8.a(f());
    f8.c(true);
    f8.b(fp.RIDE_MOMMY_HEAD);
    f8.func_70634_a(this.field_70165_t, this.field_70163_u, this.field_70161_v);
    this.field_70170_p.func_72838_d((Entity)f8);
    return true;
  }
  
  void Z() {
    try {
      if (k())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    fp fp1 = y();
    try {
      if (fp1 != fp.RAPE_CUM) {
        this.at = 0;
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = S();
    try {
      if (entityPlayer == null) {
        this.at = 0;
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (++this.at != 15)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    entityPlayer.func_70097_a(new a3(this), 2.14748365E9F);
  }
  
  void O() {
    EntityLivingBase entityLivingBase = M();
    try {
      if (entityLivingBase == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    for (EntityWitherSkeleton entityWitherSkeleton : this.bI) {
      try {
        if (entityWitherSkeleton.field_70128_L)
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (entityLivingBase.func_70032_d((Entity)entityWitherSkeleton) < 15.0F)
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      ge.b.sendToAllTracking(new bv(entityWitherSkeleton.func_174791_d(), true), (Entity)this);
      entityWitherSkeleton.func_70106_y();
      this.field_70170_p.func_72900_e((Entity)entityWitherSkeleton);
    } 
  }
  
  void aD() {
    try {
      if (!((Boolean)this.m.func_187225_a(bP)).booleanValue())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    for (EntityWitherSkeleton entityWitherSkeleton : this.bI) {
      try {
        if (entityWitherSkeleton.field_70128_L)
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      ge.b.sendToAllTracking(new bv(entityWitherSkeleton.func_174791_d(), true), (Entity)this);
      entityWitherSkeleton.func_70106_y();
      this.field_70170_p.func_72900_e((Entity)entityWitherSkeleton);
    } 
    this.bI.clear();
  }
  
  public static void c(EntityPlayer paramEntityPlayer) {
    em em1 = em.a(v.b(paramEntityPlayer));
    try {
      if (em1 == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (em1.equals(paramEntityPlayer.func_184187_bx())) {
        em1.e(paramEntityPlayer.getPersistentID());
        em1.b(fp.CONTROLLED_FLIGHT);
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  void aA() {
    for (EntityWitherSkeleton entityWitherSkeleton : this.bI) {
      try {
        if (entityWitherSkeleton.field_70128_L)
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (entityWitherSkeleton.field_70173_aa % 10 != 0)
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      Set set = ((WorldServer)this.field_70170_p).func_73039_n().getTrackingPlayers((Entity)entityWitherSkeleton);
      for (EntityPlayer entityPlayer : set)
        ((EntityPlayerMP)entityPlayer).field_71135_a.func_147359_a((Packet)new SPacketParticles(EnumParticleTypes.DRAGON_BREATH, false, (float)entityWitherSkeleton.field_70165_t, (float)entityWitherSkeleton.field_70163_u, (float)entityWitherSkeleton.field_70161_v, 0.2F * be.a(), entityWitherSkeleton.func_70047_e() / 2.0F, 0.2F * be.a(), 0.0F, 5, new int[0])); 
    } 
  }
  
  void aG() {
    ArrayList<EntityWitherSkeleton> arrayList = new ArrayList();
    for (EntityWitherSkeleton entityWitherSkeleton : this.bI) {
      try {
        if (entityWitherSkeleton.field_70128_L)
          arrayList.add(entityWitherSkeleton); 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
    } 
    for (EntityWitherSkeleton entityWitherSkeleton : arrayList)
      this.bI.remove(entityWitherSkeleton); 
  }
  
  void ad() {
    try {
      if (y() != fp.KNOCK_OUT_STAND_UP)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.bY++;
    if (this.bY == 39.0D) {
      func_189654_d(true);
      func_70016_h(0.0D, 0.6000000238418579D, 0.0D);
      Vec3d vec3d1 = func_174791_d();
      Vec3d vec3d2 = vec3d1.func_178786_a(2.0D, 2.0D, 2.0D);
      Vec3d vec3d3 = vec3d1.func_72441_c(2.0D, 2.0D, 2.0D);
      AxisAlignedBB axisAlignedBB = new AxisAlignedBB(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c, vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c);
      List list = this.field_70170_p.func_72872_a(EntityLivingBase.class, axisAlignedBB);
      for (EntityLivingBase entityLivingBase : list) {
        try {
          if (entityLivingBase instanceof f_)
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        Vec3d vec3d4 = entityLivingBase.func_174791_d();
        Vec3d vec3d5 = vec3d4.func_178788_d(vec3d1).func_72432_b();
        try {
          entityLivingBase.field_70159_w = vec3d5.field_72450_a * 1.0D;
          entityLivingBase.field_70179_y = vec3d5.field_72449_c * 1.0D;
          entityLivingBase.field_70181_x = 1.0D;
          entityLivingBase.func_70097_a(new cs(this), 0.5F);
          if (!(entityLivingBase instanceof EntityPlayerMP))
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        EntityPlayerMP entityPlayerMP = (EntityPlayerMP)entityLivingBase;
        entityPlayerMP.field_71135_a.func_147359_a((Packet)new SPacketEntityVelocity((Entity)entityPlayerMP));
      } 
    } 
    try {
      if (this.bY < 58.0D)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    b(Vec3d.field_186680_a);
    this.m.func_187227_b(bP, Boolean.valueOf(false));
    this.bY = 0;
  }
  
  void b() {
    try {
      if (y() != fp.KNOCK_OUT_GROUND)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (((Boolean)this.m.func_187225_a(L)).booleanValue())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (++this.b3 < 50.0D)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    b(fp.KNOCK_OUT_STAND_UP);
    this.bY = 0;
    this.b3 = 0;
  }
  
  void S() {
    fp fp1 = y();
    try {
      if (fp1 != fp.KNOCK_OUT_GROUND)
        try {
          if (fp1 != fp.KNOCK_OUT_STAND_UP)
            return; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      this.field_70159_w = 0.0D;
      this.field_70179_y = 0.0D;
      if (((Boolean)this.m.func_187225_a(L)).booleanValue())
        this.field_70181_x = 0.0D; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  void T() {
    try {
      if (y() != fp.KNOCK_OUT_FLY)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    BlockPos blockPos = func_180425_c();
    if (this.field_70170_p.func_180495_p(blockPos).func_177230_c() instanceof net.minecraft.block.BlockLiquid) {
      BlockPos blockPos1;
      for (blockPos1 = blockPos; this.field_70170_p.func_180495_p(blockPos1.func_177984_a()).func_177230_c() instanceof net.minecraft.block.BlockLiquid; blockPos1 = blockPos1.func_177984_a());
      for (byte b = -1; b < 2; b++) {
        byte b1 = -1;
        try {
          while (b1 < 2) {
            this.field_70170_p.func_175656_a(blockPos1.func_177982_a(b, 0, b1), Blocks.field_150343_Z.func_176223_P());
            b1++;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
      } 
      blockPos1 = blockPos1.func_177984_a();
      func_70634_a(blockPos1.func_177958_n(), blockPos1.func_177956_o(), blockPos1.func_177952_p());
      c(new Vec3d((Vec3i)blockPos1));
      ge.b.sendToAllTracking(new bv(new Vec3d((Vec3i)blockPos1), true), (Entity)this);
      for (EntityPlayer entityPlayer : ((WorldServer)this.field_70170_p).func_73039_n().getTrackingPlayers((Entity)this))
        ((EntityPlayerMP)entityPlayer).field_71135_a.func_147359_a((Packet)new SPacketSoundEffect(SoundEvents.field_187659_cY, SoundCategory.AMBIENT, this.field_70165_t, this.field_70163_u, this.field_70161_v, 1.0F, 1.0F)); 
      b(fp.KNOCK_OUT_GROUND);
      return;
    } 
    try {
      if (!this.field_70122_E)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    b(fp.KNOCK_OUT_GROUND);
  }
  
  void J() {
    try {
      if (this.bZ != h8.CHANGE_POSITION)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    int i = ar();
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      this.field_70145_X = (i == 0);
      if (!this.field_70170_p.func_175623_d(func_180425_c()))
        this.field_70145_X = true; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  void q() {
    try {
      if (this.bZ == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.bZ.a(this);
  }
  
  void D() {
    try {
      if (M() == null) {
        aH();
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (this.bZ == null) {
        z();
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (this.bZ.c(this))
        z(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  void z() {
    try {
      if (((Boolean)this.m.func_187225_a(bP)).booleanValue())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    h8 h81 = this.bZ;
    try {
      if (ae() != null) {
        try {
          if (h81 != null)
            h81.e(this); 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        this.bZ = null;
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (h81 != null)
        try {
          if (h81.applyAttackCoolDown) {
            h81.e(this);
            this.bZ = h8.CHANGE_POSITION;
            this.bZ.b(this);
            return;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    h8[] arrayOfH8 = h8.values();
    while (true) {
      h8 h82 = arrayOfH8[func_70681_au().nextInt(arrayOfH8.length)];
      if (a(h82)) {
        try {
          this.bZ = h82;
          if (h81 != null)
            h81.e(this); 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        break;
      } 
    } 
    this.bZ.b(this);
  }
  
  boolean a(h8 paramh8) {
    try {
      if (paramh8.onlyDoThisOnPlayers)
        try {
          if (!(M() instanceof EntityPlayer))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return paramh8.d(this);
  }
  
  void aH() {
    this.bZ = null;
  }
  
  void I() {
    try {
      if (f())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (ae() != null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    boolean bool = k();
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    float f = bool ? 7.0F : 20.0F;
    Vec3d vec3d1 = new Vec3d(f, f, f);
    Vec3d vec3d2 = func_174791_d();
    Vec3d vec3d3 = vec3d2.func_178788_d(vec3d1);
    Vec3d vec3d4 = vec3d2.func_178787_e(vec3d1);
    AxisAlignedBB axisAlignedBB = new AxisAlignedBB(vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c, vec3d4.field_72450_a, vec3d4.field_72448_b, vec3d4.field_72449_c);
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    EntityLivingBase entityLivingBase = (EntityLivingBase)(bool ? a(axisAlignedBB) : b(axisAlignedBB));
    try {
      if (entityLivingBase == null) {
        aI();
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      a(entityLivingBase);
      em.a(this, c.GIRLS_GALATH_DIALOG[1], true);
      if (this.bZ != null)
        this.bZ.e(this); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.bZ = h8.CHANGE_POSITION;
    this.bZ.b(this);
  }
  
  EntityPlayer b(AxisAlignedBB paramAxisAlignedBB) {
    List<EntityPlayer> list = this.field_70170_p.func_175647_a(EntityPlayer.class, paramAxisAlignedBB, paramEntityPlayer -> {
          try {
            if (!ei.e(paramEntityPlayer))
              try {
                if (!paramEntityPlayer.func_184812_l_())
                  try {
                    if (!paramEntityPlayer.func_175149_v());
                  } catch (ConcurrentModificationException concurrentModificationException) {
                    throw a(null);
                  }  
              } catch (ConcurrentModificationException concurrentModificationException) {
                throw a(null);
              }  
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          return false;
        });
    try {
      if (list.isEmpty())
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return list.get(0);
  }
  
  EntityMob a(AxisAlignedBB paramAxisAlignedBB) {
    List list = this.field_70170_p.func_72872_a(EntityMob.class, paramAxisAlignedBB);
    try {
      if (list.isEmpty())
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    ArrayList<EntityMob> arrayList = new ArrayList();
    for (EntityMob entityMob : list) {
      try {
        if (d.a((Entity)entityMob))
          arrayList.add(entityMob); 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
    } 
    Vec3d vec3d = func_174791_d().func_72441_c(0.0D, func_70047_e(), 0.0D);
    for (EntityMob entityMob : arrayList) {
      try {
        if (d.a(this.field_70170_p, vec3d, (Entity)entityMob))
          return entityMob; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
    } 
    return null;
  }
  
  void aI() {
    try {
      if (M() == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      a((EntityLivingBase)null);
      if (this.bZ != null)
        this.bZ.e(this); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      this.bZ = null;
      if (((Boolean)this.m.func_187225_a(bP)).booleanValue())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    b(fp.NULL);
  }
  
  boolean f() {
    EntityLivingBase entityLivingBase = M();
    try {
      if (entityLivingBase == null)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (entityLivingBase.field_70128_L)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (entityLivingBase.field_71093_bK != this.field_71093_bK)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    float f1 = func_70032_d((Entity)entityLivingBase);
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    float f2 = k() ? 16.0F : 30.0F;
    try {
      if (f1 > f2)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (!(entityLivingBase instanceof EntityPlayer))
        return true; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = (EntityPlayer)entityLivingBase;
    try {
      if (em.c(entityPlayer.getPersistentID()) != null)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (entityPlayer.func_184812_l_())
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (entityPlayer.func_175149_v())
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return true;
  }
  
  @SideOnly(Side.CLIENT)
  public em E() {
    f8 f8 = a(false);
    try {
      if (f8 == null)
        return super.E(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    EntityPlayerSP entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
    try {
      if (entityPlayerSP.func_70093_af())
        return f8; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    entityPlayerSP.func_146105_b((ITextComponent)new TextComponentString(TextFormatting.GRAY + "[sneak] + [right click] if you want to edit Manglelie instead"), true);
    return super.E();
  }
  
  protected boolean func_184645_a(EntityPlayer paramEntityPlayer, EnumHand paramEnumHand) {
    try {
      if (k())
        return a(paramEntityPlayer, paramEnumHand); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return b(paramEntityPlayer, paramEnumHand);
  }
  
  boolean a(EntityPlayer paramEntityPlayer, EnumHand paramEnumHand) {
    try {
      if (!paramEntityPlayer.getPersistentID().equals(O()))
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (fp.a(this, new fp[] { fp.HUG_MANG, fp.RUN, fp.GALATH_SUMMON, fp.GALATH_DE_SUMMON, fp.MASTERBATE }))
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (!cc.r.equals(paramEntityPlayer.func_184586_b(EnumHand.OFF_HAND).func_77973_b()))
        try {
          if (!cc.r.equals(paramEntityPlayer.func_184586_b(EnumHand.MAIN_HAND).func_77973_b())) {
            String[] arrayOfString;
            a(c.GIRLS_GALATH_HUH, new int[0]);
            if (!paramEntityPlayer.field_70122_E) {
              arrayOfString = new String[] { "ride" };
            } else if (a(false) == null) {
              arrayOfString = new String[] { "cowgirl", "anal", "ride" };
            } else {
              arrayOfString = new String[] { "cowgirl", "anal", "threesome", "ride" };
            } 
            try {
              if (this.field_70170_p.field_72995_K)
                a(paramEntityPlayer, af(), arrayOfString, false); 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            } 
            return true;
          } 
          return false;
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return false;
  }
  
  @SideOnly(Side.CLIENT)
  public void a(String paramString, UUID paramUUID) {
    try {
      if ("ride".equals(paramString)) {
        hf.f();
        ge.b.sendToServer(new bk());
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if ("anal".equals(paramString)) {
        fh.b();
        d3.a(false);
        be.a(1200, () -> {
              EntityPlayerSP entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
              c(entityPlayerSP.func_174791_d());
              b(0.0F);
              e(entityPlayerSP.getPersistentID());
              a(true);
              b(fp.CORRUPT_SLOW);
            });
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if ("cowgirl".equals(paramString)) {
        fh.b();
        d3.a(false);
        be.a(1200, () -> {
              EntityPlayerSP entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
              c(entityPlayerSP.func_174791_d());
              b(((Entity)entityPlayerSP).field_70177_z + 180.0F);
              b(fp.RAPE_INTRO);
              e(entityPlayerSP.getPersistentID());
              a(true);
            });
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    if ("threesome".equals(paramString)) {
      f8 f8 = a(false);
      try {
        if (f8 == null)
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      fh.b();
      d3.a(false);
      be.a(1200, () -> {
            Minecraft minecraft = Minecraft.func_71410_x();
            EntityPlayerSP entityPlayerSP = minecraft.field_71439_g;
            minecraft.field_71474_y.field_74320_O = 1;
            paramf8.c(entityPlayerSP.func_174791_d());
            c(entityPlayerSP.func_174791_d());
            paramf8.b(((Entity)entityPlayerSP).field_70177_z + 180.0F);
            b(((Entity)entityPlayerSP).field_70177_z);
            paramf8.b(fp.THREESOME_SLOW);
            b(fp.PUSSY_LICKING);
            paramf8.e(entityPlayerSP.getPersistentID());
            e(entityPlayerSP.getPersistentID());
            paramf8.a(true);
            a(true);
          });
    } 
  }
  
  boolean b(EntityPlayer paramEntityPlayer, EnumHand paramEnumHand) {
    try {
      if (!((Boolean)this.m.func_187225_a(bP)).booleanValue())
        return super.func_184645_a(paramEntityPlayer, paramEnumHand); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (y() != fp.KNOCK_OUT_GROUND)
        return super.func_184645_a(paramEntityPlayer, paramEnumHand); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (this.field_70170_p.field_72995_K) {
        paramEntityPlayer.field_70177_z -= -128.0F;
        paramEntityPlayer.field_70125_A = 19.0F;
        return true;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    b(fp.CORRUPT_INTRO);
    e(paramEntityPlayer.getPersistentID());
    a(true);
    c(func_174791_d());
    b(paramEntityPlayer.field_70177_z);
    ge.b.sendTo(new gz(false), (EntityPlayerMP)paramEntityPlayer);
    paramEntityPlayer.func_70634_a(this.field_70165_t, this.field_70163_u, this.field_70161_v);
    return true;
  }
  
  @Nullable
  public Entity[] func_70021_al() {
    return new Entity[] { (Entity)this.V, (Entity)this.b2 };
  }
  
  public void a(@Nullable EntityLivingBase paramEntityLivingBase) {
    try {
      if (paramEntityLivingBase == null) {
        this.m.func_187227_b(bq, Integer.valueOf(-1));
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.m.func_187227_b(bq, Integer.valueOf(paramEntityLivingBase.func_145782_y()));
  }
  
  public int ar() {
    return ((Integer)this.m.func_187225_a(aP)).intValue();
  }
  
  public void b(int paramInt) {
    this.m.func_187227_b(aP, Integer.valueOf(paramInt));
  }
  
  public EntityLivingBase M() {
    int i = ((Integer)this.m.func_187225_a(bq)).intValue();
    try {
      if (-1 == i)
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return (EntityLivingBase)this.field_70170_p.func_73045_a(i);
  }
  
  public static Float a(f_ paramf_, float paramFloat) {
    fp fp1 = paramf_.y();
    try {
      if (fp1 != fp.FLY)
        try {
          if (fp1 != fp.SUMMON_SKELETON)
            try {
              if (fp1 != fp.RAPE_PREPARE)
                return null; 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            }  
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    EntityLivingBase entityLivingBase = paramf_.M();
    try {
      if (entityLivingBase == null)
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    Vec3d vec3d1 = b6.a(new Vec3d(entityLivingBase.field_70142_S, entityLivingBase.field_70137_T, entityLivingBase.field_70136_U), entityLivingBase.func_174791_d(), paramFloat);
    Vec3d vec3d2 = b6.a(new Vec3d(paramf_.field_70142_S, paramf_.field_70137_T, paramf_.field_70136_U), paramf_.func_174791_d(), paramFloat);
    Vec3d vec3d3 = vec3d1.func_178788_d(vec3d2);
    float f = (float)gc.b(Math.atan2(vec3d3.field_72449_c, vec3d3.field_72450_a)) - 90.0F;
    paramf_.field_70761_aq = f;
    paramf_.field_70760_ar = f;
    return Float.valueOf(f);
  }
  
  void c(float paramFloat) {
    try {
      if (!this.field_70170_p.field_72995_K)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (func_110143_aJ() - paramFloat <= 0.0F)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    long l = System.currentTimeMillis();
    try {
      if (l < this.bc + 1000L)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    a(c.GIRLS_GALATH_UUH, new int[0]);
    this.bc = l;
  }
  
  public boolean func_70097_a(DamageSource paramDamageSource, float paramFloat) {
    try {
      if (paramDamageSource.func_76347_k())
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (DamageSource.field_76369_e.equals(paramDamageSource))
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (DamageSource.field_76367_g.equals(paramDamageSource))
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (DamageSource.field_76379_h.equals(paramDamageSource))
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (DamageSource.field_188406_j.equals(paramDamageSource))
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    c(paramFloat);
    return super.func_70097_a(paramDamageSource, paramFloat);
  }
  
  public boolean func_70965_a(MultiPartEntityPart paramMultiPartEntityPart, DamageSource paramDamageSource, float paramFloat) {
    try {
      if (this.field_70170_p.field_72995_K)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (!(paramDamageSource.func_76346_g() instanceof EntityPlayer))
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (paramMultiPartEntityPart == this.V) {
        this.m.func_187227_b(b7, Boolean.valueOf(false));
        ge.b.sendToAllTracking(new bv(this.V.func_174791_d(), false), (Entity)this);
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (paramMultiPartEntityPart == this.b2) {
        this.m.func_187227_b(bN, Boolean.valueOf(false));
        ge.b.sendToAllTracking(new bv(this.b2.func_174791_d(), false), (Entity)this);
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return true;
  }
  
  public void g() {
    a((EntityLivingBase)null);
    aH();
  }
  
  public World func_82194_d() {
    return this.field_70170_p;
  }
  
  public void func_70015_d(int paramInt) {}
  
  public void func_180430_e(float paramFloat1, float paramFloat2) {}
  
  @Nullable
  protected fp c(fp paramfp) {
    return null;
  }
  
  protected fp a(fp paramfp) {
    try {
      if (paramfp != fp.CORRUPT_FAST)
        try {
          if (paramfp != fp.CORRUPT_SLOW) {
            try {
              if (paramfp == fp.RAPE_ON_GOING)
                return fp.RAPE_CUM; 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            } 
            try {
              if (fp.a(paramfp, new fp[] { fp.MORNING_BLOWJOB_SLOW, fp.MORNING_BLOWJOB_FAST }))
                this.S = true; 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            } 
            return null;
          } 
          return fp.CORRUPT_CUM;
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return fp.CORRUPT_CUM;
  }
  
  public boolean c() {
    return this.bb;
  }
  
  public boolean a() {
    try {
      switch (b.a[y().ordinal()]) {
        case 10:
        case 11:
        case 12:
        case 16:
          return false;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return true;
  }
  
  public void c(boolean paramBoolean) {
    fp fp1 = y();
    try {
      if (fp1 != fp.RAPE_ON_GOING)
        try {
          if (fp1 != fp.RAPE_INTRO)
            return; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = S();
    try {
      if (entityPlayer == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (0.0F >= entityPlayer.func_110143_aJ() - 1.0F)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (entityPlayer.field_71075_bZ.field_75098_d)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      entityPlayer.func_70097_a(new a3(this), 1.0F);
      if (paramBoolean)
        func_70691_i(1.5F); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  public void func_70014_b(NBTTagCompound paramNBTTagCompound) {
    try {
      super.func_70014_b(paramNBTTagCompound);
      paramNBTTagCompound.func_74778_a("sexmod:master", (String)this.m.func_187225_a(v));
      if (this.bA)
        paramNBTTagCompound.func_74757_a("sexmod:despawned", true); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  public void func_70037_a(NBTTagCompound paramNBTTagCompound) {
    try {
      super.func_70037_a(paramNBTTagCompound);
      this.m.func_187227_b(v, paramNBTTagCompound.func_74779_i("sexmod:master"));
      if (paramNBTTagCompound.func_74767_n("sexmod:despawned"))
        this.P = true; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    UUID uUID = O();
    if (uUID != null) {
      String str = gy.a(uUID, fy.GALATH);
      try {
        if (str != null)
          g(str); 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
    } 
  }
  
  public void ak() {
    try {
      if (y() == fp.MASTERBATE_SITTING)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    this.bx = true;
    b(fp.MASTERBATE_SITTING);
  }
  
  public void a() {
    this.a5 = true;
    b(fp.PUSSY_LICKING);
  }
  
  protected boolean a(fp paramfp, String paramString, boolean paramBoolean, AnimationEvent paramAnimationEvent) {
    try {
      if (paramfp == fp.MASTERBATE_SITTING)
        try {
          if (this.bx) {
            this.bx = false;
            a("animation.galath.masterbating_sitting", true, paramAnimationEvent, true);
            return true;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.MORNING_BLOWJOB_FAST)
        try {
          if (this.S) {
            b(fp.MORNING_BLOWJOB_CUM);
            return true;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.MORNING_BLOWJOB_FAST)
        try {
          if (this.aD) {
            a("animation.shared.bed_fast", true, paramAnimationEvent, true);
            this.aD = false;
            return true;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.MORNING_BLOWJOB_CUM) {
        b((fp)null);
        return true;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.PUSSY_LICKING)
        try {
          if (this.a5) {
            this.a5 = false;
            a("animation.galath.pussy_licking", true, paramAnimationEvent, true);
            return true;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.MORNING_BLOWJOB_SLOW)
        try {
          if (!this.S) {
            try {
              if (d3.d) {
                this.aD = true;
                b(fp.MORNING_BLOWJOB_FAST);
                a("animation.shared.bed_soft", true, paramAnimationEvent, true);
                return true;
              } 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            } 
          } else {
            this.aD = true;
            b(fp.MORNING_BLOWJOB_FAST);
            a("animation.shared.bed_soft", true, paramAnimationEvent, true);
            return true;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.MORNING_BLOWJOB_SLOW)
        try {
          if (this.bt) {
            this.bt = false;
            a("animation.shared.bed_slow", true, paramAnimationEvent, true);
            return true;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.MORNING_BLOWJOB_FAST)
        try {
          if (!d3.d) {
            b(fp.MORNING_BLOWJOB_SLOW);
            this.bt = true;
            a("animation.shared.bed_back", true, paramAnimationEvent, true);
            return true;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return false;
  }
  
  public float b(float paramFloat) {
    fp fp1 = y();
    try {
      if (fp1 == fp.PUSSY_LICKING)
        try {
          if (!this.a5)
            return 0.0F; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (fp1 == fp.MASTERBATE_SITTING)
        try {
          if (!this.bx)
            return 1.0F; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    float f = fp.d(this, paramFloat);
    try {
      if (fp1 == fp.MASTERBATE_SITTING)
        return f; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return 1.0F - f;
  }
  
  protected <E extends software.bernie.geckolib3.core.IAnimatable> PlayState a(AnimationEvent<E> paramAnimationEvent) {
    try {
      if (h()) {
        a("animation.galath.idle", true, paramAnimationEvent);
        return PlayState.CONTINUE;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    fp fp1 = y();
    AnimationController animationController = paramAnimationEvent.getController();
    try {
      animationController.setAnimationSpeed(1.0D);
      if (animationController.equals(this.s)) {
        try {
          if (fp1.autoBlink)
            try {
              if (fp1 != fp.GALATH_DE_SUMMON) {
                a("animation.galath.blink", true, paramAnimationEvent);
                return PlayState.CONTINUE;
              } 
              return PlayState.STOP;
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            }  
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        return PlayState.STOP;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (animationController.equals(this.E)) {
        try {
          if (fp1 != fp.NULL)
            return PlayState.STOP; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (!this.field_70122_E) {
            a("animation.galath.controlled_flight", true, paramAnimationEvent);
            return PlayState.CONTINUE;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        Vec3d vec3d = func_174791_d().func_178788_d(new Vec3d(this.field_70142_S, this.field_70137_T, this.field_70136_U));
        try {
          if (vec3d.equals(Vec3d.field_186680_a)) {
            a("animation.galath.idle", true, paramAnimationEvent);
            return PlayState.CONTINUE;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          this.field_70177_z = this.field_70759_as;
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        a("animation.galath." + (((Boolean)this.m.func_187225_a(bT)).booleanValue() ? "run" : "walk"), true, paramAnimationEvent);
        return PlayState.CONTINUE;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      switch (b.a[y().ordinal()]) {
        case 17:
          return PlayState.STOP;
        case 18:
          a("animation.galath.idle_flying", true, paramAnimationEvent);
          break;
        case 19:
          try {
          
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          a("animation.galath.summon_skeleton" + (((Boolean)this.m.func_187225_a(ay)).booleanValue() ? "Mirrored" : ""), true, paramAnimationEvent);
          break;
        case 20:
          a("animation.galath.attack", true, paramAnimationEvent);
          break;
        case 21:
          animationController.setAnimationSpeed(1.5D);
          a("animation.galath.knockout_air", true, paramAnimationEvent);
          break;
        case 22:
          a("animation.galath.knocked_out", true, paramAnimationEvent);
          break;
        case 23:
          a("animation.galath.knocked_out_stand_up", true, paramAnimationEvent);
          break;
        case 14:
          a("animation.galath.rape_prepare", true, paramAnimationEvent);
          break;
        case 8:
          a("animation.galath.rape_charge", true, paramAnimationEvent);
          break;
        case 5:
          a("animation.galath.rape_intro", true, paramAnimationEvent);
          break;
        case 6:
          a("animation.galath.rape" + this.b1, true, paramAnimationEvent);
          break;
        case 7:
          a("animation.galath.rape_cum", true, paramAnimationEvent);
          break;
        case 9:
          a("animation.galath.rape_cum_idle", true, paramAnimationEvent);
          break;
        case 11:
          try {
          
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          a("animation.galath.corrupt_" + (this.aT ? "hard" : "soft"), true, paramAnimationEvent);
          break;
        case 10:
          a("animation.galath.corrupt_slow", true, paramAnimationEvent);
          break;
        case 15:
          a("animation.galath.corrupt_intro", true, paramAnimationEvent);
          break;
        case 12:
          a("animation.galath.corrupt_cum", true, paramAnimationEvent);
          break;
        case 24:
          a("animation.galath.controlled_flight", true, paramAnimationEvent);
          break;
        case 25:
          a("animation.galath.boost", true, paramAnimationEvent);
          break;
        case 26:
          a("animation.galath.summon", false, paramAnimationEvent);
          break;
        case 27:
          try {
          
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          a("animation.galath.desummon" + (this.field_70122_E ? "_standing" : ""), true, paramAnimationEvent);
          break;
        case 28:
          a("animation.galath.give_coin", true, paramAnimationEvent);
          break;
        case 13:
          a("animation.galath.masterbate", true, paramAnimationEvent);
          break;
        case 29:
          animationController.setAnimationSpeed(0.7D);
          a("animation.galath.running", true, paramAnimationEvent);
          break;
        case 1:
          a("animation.galath.hug_mang", true, paramAnimationEvent);
          break;
        case 30:
          try {
          
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          a(this.a5 ? "animation.galath.pussy_licking_forward" : "animation.galath.pussy_licking", true, paramAnimationEvent);
          break;
        case 31:
          try {
          
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          a(this.bx ? "animation.galath.pussy_licking_back" : "animation.galath.masterbating_sitting", true, paramAnimationEvent);
          break;
        case 32:
          a("animation.galath.masterbating_sitting_cum", true, paramAnimationEvent);
          break;
        case 2:
          try {
          
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          a(this.bt ? "animation.shared.bed_back" : "animation.shared.bed_slow", true, paramAnimationEvent);
          break;
        case 3:
          try {
            if (this.aD) {
              a("animation.shared.bed_soft", true, paramAnimationEvent);
              break;
            } 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          a("animation.shared.bed_fast", 4, 0.75F, paramAnimationEvent);
          break;
        case 4:
          a("animation.shared.bed_cum", true, paramAnimationEvent);
          break;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return PlayState.CONTINUE;
  }
  
  @SideOnly(Side.CLIENT)
  public void registerControllers(AnimationData paramAnimationData) {
    this.C = new bz<>(this, "action", 0.0F, this::a);
    this.E = new AnimationController(this, "movement", 5.0F, this::a);
    this.s = new AnimationController(this, "eyes", 10.0F, this::a);
    this.C.registerSoundListener(paramSoundKeyframeEvent -> {
          String str = paramSoundKeyframeEvent.sound;
          byte b = -1;
          try {
            switch (str.hashCode()) {
              case -585360537:
                if (str.equals("goodTiming"))
                  b = 0; 
                break;
              case 103675:
                if (str.equals("huh"))
                  b = 1; 
                break;
              case -1246024133:
                if (str.equals("giggle"))
                  b = 2; 
                break;
              case 1655024617:
                if (str.equals("dialog1"))
                  b = 3; 
                break;
              case 3357007:
                if (str.equals("moan"))
                  b = 4; 
                break;
              case -1380923296:
                if (str.equals("breath"))
                  b = 5; 
                break;
              case 1655024621:
                if (str.equals("dialog5"))
                  b = 6; 
                break;
              case -346540413:
                if (str.equals("switchmoan"))
                  b = 7; 
                break;
              case -2067288246:
                if (str.equals("lightcharge"))
                  b = 8; 
                break;
              case -1727460341:
                if (str.equals("strongcharge"))
                  b = 9; 
                break;
              case 3206589:
                if (str.equals("hmph"))
                  b = 10; 
                break;
              case 98875:
                if (str.equals("cum"))
                  b = 11; 
                break;
              case 27957589:
                if (str.equals("giggle0"))
                  b = 12; 
                break;
              case -1008684777:
                if (str.equals("orgasm"))
                  b = 13; 
                break;
              case 106857100:
                if (str.equals("pound"))
                  b = 14; 
                break;
              case 3145589:
                if (str.equals("flap"))
                  b = 15; 
                break;
              case 1435722821:
                if (str.equals("startRenderSword"))
                  b = 16; 
                break;
              case -212662646:
                if (str.equals("stopFadeInParticles"))
                  b = 17; 
                break;
              case -2141741915:
                if (str.equals("stopRenderSword"))
                  b = 18; 
                break;
              case -1404452628:
                if (str.equals("dontDrawStars"))
                  b = 19; 
                break;
              case 1984820234:
                if (str.equals("setNude"))
                  b = 20; 
                break;
              case 1359834122:
                if (str.equals("rapeIntroDone"))
                  b = 21; 
                break;
              case 601780079:
                if (str.equals("rape_switch"))
                  b = 22; 
                break;
              case -685171440:
                if (str.equals("poundRape"))
                  b = 23; 
                break;
              case 307427987:
                if (str.equals("rapeHurt"))
                  b = 24; 
                break;
              case -1733398181:
                if (str.equals("enableRapeUI"))
                  b = 25; 
                break;
              case -512822760:
                if (str.equals("removeUI"))
                  b = 26; 
                break;
              case -579109508:
                if (str.equals("reloadRenderer"))
                  b = 27; 
                break;
              case 1807485857:
                if (str.equals("corruptSwitch"))
                  b = 28; 
                break;
              case -1039445027:
                if (str.equals("corrupt_hard"))
                  b = 29; 
                break;
              case 1652610425:
                if (str.equals("corrupt_hard_end"))
                  b = 30; 
                break;
              case -1422540326:
                if (str.equals("addCum"))
                  b = 31; 
                break;
              case 790301902:
                if (str.equals("clearcum"))
                  b = 32; 
                break;
              case -1715376832:
                if (str.equals("setCamCorrupt"))
                  b = 33; 
                break;
              case 2116667846:
                if (str.equals("enableBoyCam"))
                  b = 34; 
                break;
              case 1842010206:
                if (str.equals("masterbateCumming"))
                  b = 35; 
                break;
              case 1820219850:
                if (str.equals("creampie"))
                  b = 36; 
                break;
              case -587994899:
                if (str.equals("creampieGalath"))
                  b = 37; 
                break;
              case -1416525388:
                if (str.equals("blackScreenTamed"))
                  b = 38; 
                break;
              case 403702091:
                if (str.equals("blackScreen"))
                  b = 39; 
                break;
              case -1162824819:
                if (str.equals("blackScreenMaster"))
                  b = 40; 
                break;
              case 1221800163:
                if (str.equals("flapControlled"))
                  b = 41; 
                break;
              case 3056216:
                if (str.equals("clap"))
                  b = 42; 
                break;
              case -1800148089:
                if (str.equals("energysound"))
                  b = 43; 
                break;
              case -1605427542:
                if (str.equals("energy2"))
                  b = 44; 
                break;
              case -1137215501:
                if (str.equals("tpSound"))
                  b = 45; 
                break;
              case 3321509:
                if (str.equals("lick"))
                  b = 46; 
                break;
              case 1272567634:
                if (str.equals("setCoinLook"))
                  b = 47; 
                break;
              case 109332858:
                if (str.equals("sexui"))
                  b = 48; 
                break;
              case 1720746796:
                if (str.equals("boostSound"))
                  b = 49; 
                break;
            } 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          try {
            Vec3d vec3d1;
            Vec3d vec3d2;
            Vec3d vec3d3;
            Vec3d vec3d4;
            Vec3d vec3d5;
            Random random;
            int i;
            EntityPlayerSP entityPlayerSP1;
            Minecraft minecraft;
            float f;
            Vec3d vec3d6;
            EntityPlayerSP entityPlayerSP2;
            MovementInput movementInput;
            Vec2f vec2f;
            Vec3d vec3d7;
            switch (b) {
              case 0:
                a(c.GIRLS_GALATH_DIALOG[4]);
                a("Good timing boy~");
                break;
              case 1:
                a(c.GIRLS_GALATH_HUH, new int[0]);
                break;
              case 2:
                vec3d1 = A();
                this.field_70170_p.func_184134_a(vec3d1.field_72450_a, vec3d1.field_72448_b, vec3d1.field_72449_c, c.a(c.GIRLS_GALATH_GIGGLE), SoundCategory.HOSTILE, 1.0F, 1.0F, false);
                break;
              case 3:
                a(c.GIRLS_GALATH_DIALOG[1]);
                break;
              case 4:
                a(c.GIRLS_GALATH_MOAN, new int[0]);
                break;
              case 5:
                a(c.GIRLS_GALATH_BREATHING, new int[0]);
                break;
              case 6:
                a(c.GIRLS_GALATH_DIALOG[5]);
                break;
              case 7:
                try {
                  if (this.a6) {
                    a(c.GIRLS_GALATH_BREATHING, new int[0]);
                  } else {
                    try {
                    
                    } catch (ConcurrentModificationException concurrentModificationException) {
                      throw a(null);
                    } 
                    a(func_70681_au().nextBoolean() ? c.GIRLS_GALATH_MOAN : c.GIRLS_GALATH_AHH, new int[0]);
                  } 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                try {
                
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                this.a6 = !this.a6;
                break;
              case 8:
                vec3d1 = A();
                this.field_70170_p.func_184134_a(vec3d1.field_72450_a, vec3d1.field_72448_b, vec3d1.field_72449_c, c.a(c.GIRLS_GALATH_LIGHTCHARGE), SoundCategory.HOSTILE, 1.0F, 1.0F, false);
                break;
              case 9:
                a(c.GIRLS_GALATH_STRONGCHARGE, new int[0]);
                break;
              case 10:
                a(c.GIRLS_GALATH_HMPH, new int[0]);
                break;
              case 11:
                a(c.MISC_SMALLINSERTS, 2.0F);
                break;
              case 12:
                a(c.GIRLS_GALATH_GIGGLE[0]);
                break;
              case 13:
                a(c.GIRLS_GALATH_ORGASM, new int[0]);
                break;
              case 14:
                a(c.MISC_POUNDING, new int[0]);
                break;
              case 15:
                vec3d1 = A();
                this.field_70170_p.func_184134_a(vec3d1.field_72450_a, vec3d1.field_72448_b, vec3d1.field_72449_c, c.a(c.MISC_FLAP), SoundCategory.HOSTILE, 1.0F, 1.0F, false);
                break;
              case 16:
                this.ap = true;
                this.bu = true;
                break;
              case 17:
                this.bu = false;
                break;
              case 18:
                this.ap = false;
                this.bu = false;
                break;
              case 19:
                this.aL = false;
                break;
              case 20:
                this.bb = true;
                vec3d2 = func_174791_d();
                vec3d3 = b("slipR").func_178787_e(vec3d2);
                vec3d4 = b("slipL").func_178787_e(vec3d2);
                vec3d5 = b("turnable").func_178787_e(vec3d2);
                this.field_70170_p.func_175688_a(EnumParticleTypes.DRAGON_BREATH, vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c, 0.0D, 0.0D, 0.0D, new int[0]);
                this.field_70170_p.func_175688_a(EnumParticleTypes.DRAGON_BREATH, vec3d4.field_72450_a, vec3d4.field_72448_b, vec3d4.field_72449_c, 0.0D, 0.0D, 0.0D, new int[0]);
                this.field_70170_p.func_175688_a(EnumParticleTypes.DRAGON_BREATH, vec3d5.field_72450_a, vec3d5.field_72448_b, vec3d5.field_72449_c, 0.0D, 0.0D, 0.0D, new int[0]);
                break;
              case 21:
                try {
                  if (n())
                    b(fp.RAPE_ON_GOING); 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                break;
              case 22:
                random = func_70681_au();
                i = this.b1;
                try {
                  while (true) {
                    this.b1 = random.nextInt(3);
                    if (this.b1 != i) {
                      try {
                        if (!k()) {
                          try {
                            if (!n())
                              break; 
                          } catch (ConcurrentModificationException concurrentModificationException) {
                            throw a(null);
                          } 
                          EntityPlayerSP entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
                          try {
                            if (0.0F >= entityPlayerSP.func_110143_aJ() - 1.0F)
                              b(fp.RAPE_CUM); 
                          } catch (ConcurrentModificationException concurrentModificationException) {
                            throw a(null);
                          } 
                        } 
                      } catch (ConcurrentModificationException concurrentModificationException) {
                        throw a(null);
                      } 
                      break;
                    } 
                  } 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                break;
              case 23:
                try {
                  a(c.MISC_POUNDING, new int[0]);
                  if (!n())
                    break; 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                try {
                  if (k()) {
                    ds.a(0.029999999329447746D);
                    break;
                  } 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                ge.b.sendToServer(new g_(true));
                break;
              case 24:
                try {
                  if (!k())
                    try {
                      if (n())
                        ge.b.sendToServer(new g_(false)); 
                    } catch (ConcurrentModificationException concurrentModificationException) {
                      throw a(null);
                    }  
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                break;
              case 25:
                try {
                  if (!n())
                    break; 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                try {
                  if (k()) {
                    ds.a(false);
                    break;
                  } 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                gb.a();
                break;
              case 26:
                try {
                  if (!n())
                    break; 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                try {
                  if (k())
                    break; 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                gb.d();
                break;
              case 27:
                try {
                  if (!n())
                    return; 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                minecraft = Minecraft.func_71410_x();
                try {
                  if (minecraft.field_71474_y.field_74320_O != 0)
                    minecraft.field_71438_f.func_72712_a(); 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                break;
              case 28:
                try {
                  if (!n())
                    break; 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                try {
                  if (d3.d)
                    b(fp.CORRUPT_FAST); 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                break;
              case 29:
                try {
                  if (!n())
                    break; 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                try {
                  if (!d3.d)
                    break; 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                this.aT = true;
                N();
                break;
              case 30:
                b(fp.CORRUPT_SLOW);
                this.aT = false;
                break;
              case 31:
                ds.a(0.03D);
                break;
              case 32:
                ga.a(this);
                break;
              case 33:
                try {
                  if (!n())
                    return; 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                this.U = true;
                entityPlayerSP1 = (Minecraft.func_71410_x()).field_71439_g;
                f = I().floatValue() + 220.0F;
                vec3d6 = ck.a(new Vec3d(0.5D, (0.5F - entityPlayerSP1.func_70047_e()), 0.4000000059604645D), I().floatValue()).func_178787_e(o());
                ge.b.sendToServer(new a8(entityPlayerSP1.getPersistentID().toString(), vec3d6, f, 15.0F));
                ds.d();
                break;
              case 34:
                try {
                  if (!n())
                    break; 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                this.U = false;
                break;
              case 35:
                try {
                  if (a_.e)
                    ga.a(new ep(90, (), (), this, 0.3F, 0.3F)); 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                break;
              case 36:
                ga.a(new ep(100, (), (), this, 0.6F, 0.5F));
              case 37:
                try {
                  if (a_.e)
                    ga.a(new ep(130, (), (), this, 0.3F, 0.3F)); 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                a(c.a(c.MISC_SMALLINSERTS), 3.0F);
                break;
              case 38:
                try {
                  if (!k())
                    break; 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
              case 39:
                try {
                  if (n())
                    fh.b(); 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                break;
              case 40:
                try {
                  if ((Minecraft.func_71410_x()).field_71439_g.getPersistentID().equals(O())) {
                    fh.b();
                    d3.a(false);
                  } 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                break;
              case 41:
                try {
                  if (!n())
                    break; 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                hf.f();
                a(c.MISC_FLAP, new int[0]);
                minecraft = Minecraft.func_71410_x();
                entityPlayerSP2 = minecraft.field_71439_g;
                movementInput = entityPlayerSP2.field_71158_b;
                vec2f = movementInput.func_190020_b();
                try {
                  if (vec2f.field_189982_i == 0.0F)
                    try {
                      if (vec2f.field_189983_j == 0.0F)
                        break; 
                    } catch (ConcurrentModificationException concurrentModificationException) {
                      throw a(null);
                    }  
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                vec3d7 = ck.a(new Vec3d(-vec2f.field_189982_i, 0.0D, vec2f.field_189983_j), b6.a(entityPlayerSP2.field_70127_C, entityPlayerSP2.field_70125_A, minecraft.func_184121_ak()), b6.a(entityPlayerSP2.field_70758_at, entityPlayerSP2.field_70759_as, minecraft.func_184121_ak()));
                ge.b.sendToServer(new ct(vec3d7, f()));
                break;
              case 42:
                a(c.MISC_CLAP, new int[0]);
                break;
              case 43:
                a(c.MISC_BEEW[1]);
                break;
              case 44:
                a(c.MISC_BEEW[2]);
                break;
              case 45:
                a(c.MISC_WEOWEO[2]);
                break;
              case 46:
                a(c.a(c.GIRLS_ALLIE_LIPSOUND));
                break;
              case 47:
                try {
                  if (!n())
                    break; 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                entityPlayerSP1 = (Minecraft.func_71410_x()).field_71439_g;
                f = I().floatValue() + 180.0F;
                ((EntityPlayer)entityPlayerSP1).field_70177_z = f;
                ((EntityPlayer)entityPlayerSP1).field_70126_B = f;
                ((EntityPlayer)entityPlayerSP1).field_70125_A = 0.0F;
                ((EntityPlayer)entityPlayerSP1).field_70127_C = 0.0F;
                break;
              case 48:
                try {
                  if (n())
                    ds.d(); 
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw a(null);
                } 
                break;
              case 49:
                (Minecraft.func_71410_x()).field_71439_g.func_184185_a(c.a(c.GIRLS_GALATH_LIGHTCHARGE), 1.0F, 1.0F);
                (Minecraft.func_71410_x()).field_71439_g.func_184185_a(c.a(c.MISC_FLAP), 1.0F, 1.0F);
                break;
            } 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
        });
    paramAnimationData.addAnimationController(this.C);
    paramAnimationData.addAnimationController(this.s);
    paramAnimationData.addAnimationController(this.E);
  }
  
  private static Exception a(Exception paramException) {
    return paramException;
  }
  
  public static class a {
    boolean a(f_ param1f_) {
      try {
      
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      return (param1f_.ab() != null);
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void a(LivingSpawnEvent.CheckSpawn param1CheckSpawn) {
      Event.Result result = param1CheckSpawn.getResult();
      try {
        if (result == Event.Result.DENY)
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (param1CheckSpawn.isSpawner())
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      Entity entity = param1CheckSpawn.getEntity();
      try {
        if (!(entity instanceof EntityWitherSkeleton))
          try {
            if (!(entity instanceof net.minecraft.entity.monster.EntityBlaze))
              return; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          }  
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      BlockPos blockPos = entity.func_180425_c();
      World world = entity.field_70170_p;
      try {
        if (!f_.a(blockPos, world))
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      param1CheckSpawn.setResult(Event.Result.DENY);
      fq.a(blockPos, fq.c);
      f_ f_ = new f_(world);
      f_.func_70634_a(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p());
      world.func_72838_d((Entity)f_);
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void a(InputEvent.KeyInputEvent param1KeyInputEvent) {
      Minecraft minecraft = Minecraft.func_71410_x();
      try {
        if (!minecraft.field_71474_y.field_74314_A.func_151470_d())
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (!hf.d())
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        for (em em : em.ad()) {
          try {
            if (!em.field_70170_p.field_72995_K)
              continue; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          try {
            if (!(em instanceof f_))
              continue; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          try {
            if (!minecraft.field_71439_g.getPersistentID().equals(((f_)em).ax()))
              continue; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          hf.a();
          em.b(fp.BOOST);
          return;
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {}
    }
    
    @SubscribeEvent
    public void a(EntityMountEvent param1EntityMountEvent) {
      try {
        if (param1EntityMountEvent.isMounting())
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      Entity entity = param1EntityMountEvent.getEntityBeingMounted();
      try {
        if (!(entity instanceof f_))
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (entity.field_70170_p.field_72995_K) {
          hf.c();
          return;
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      ((f_)entity).t();
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public void a(LivingDeathEvent param1LivingDeathEvent) {
      Entity entity = param1LivingDeathEvent.getEntity();
      try {
        if (!(entity instanceof f_))
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (param1LivingDeathEvent.getSource().equals(DamageSource.field_76380_i))
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      f_ f_ = (f_)entity;
      try {
        if (f_.bU)
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (entity.field_70170_p.field_72995_K)
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (!f_.k()) {
          f_.a((Entity)f_.func_110142_aN().func_180135_h());
        } else {
          cc.a(f_);
          ge.b.sendToAllTracking(new ab(f_.f(), v.b(f_)), (Entity)f_);
          be.a(900, () -> v.a(param1f_));
          f_.bU = true;
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      f_.func_70606_j(1.0F);
      param1LivingDeathEvent.setCanceled(true);
    }
    
    @SubscribeEvent
    public void a(PlayerEvent.PlayerRespawnEvent param1PlayerRespawnEvent) {
      EntityPlayerMP entityPlayerMP = (EntityPlayerMP)param1PlayerRespawnEvent.player;
      em em = em.a(entityPlayerMP.getPersistentID(), Boolean.valueOf(true));
      try {
        if (!(em instanceof f_))
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      f_ f_ = (f_)em;
      try {
        f_.a((EntityLivingBase)null);
        s.a.a(em);
        ge.b.sendTo(new gz(true), entityPlayerMP);
        em.b((fp)null);
        if (f_.bZ == null)
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      f_.bZ.e(f_);
      f_.bZ = null;
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void a(RenderWorldLastEvent param1RenderWorldLastEvent) {
      Minecraft minecraft = Minecraft.func_71410_x();
      RenderManager renderManager = minecraft.func_175598_ae();
      float f = minecraft.func_184121_ak();
      try {
        for (em em : em.ad()) {
          try {
            if (!(em instanceof f_))
              continue; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          try {
            if (!em.field_70170_p.field_72995_K)
              continue; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          try {
            if (em.y() != fp.SUMMON_SKELETON)
              continue; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          double d1 = ((f_)em).ad;
          try {
            if (d1 < 9.0D)
              continue; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          try {
            if (d1 > 30.0D)
              continue; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          Vec3d vec3d = b6.a(new Vec3d(em.field_70142_S, em.field_70137_T, em.field_70136_U), em.func_174791_d(), f);
          double d2 = (d1 - 9.0D) / 21.0D;
          if (((Boolean)em.func_184212_Q().func_187225_a(f_.bN)).booleanValue()) {
            Vec3d vec3d1 = em.b("energyBallR");
            Vec3d vec3d2 = vec3d.func_178787_e(vec3d1);
            c4 c4 = new c4(em.field_70170_p, (f_)em);
            c4.g = d2;
            c4.func_70634_a(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c);
            renderManager.func_188391_a((Entity)c4, 0.0D, 0.0D, 0.0D, 0.0F, f, true);
            c4.func_70107_b(0.0D, -500.0D, 0.0D);
            c4.func_70106_y();
          } 
          if (((Boolean)em.func_184212_Q().func_187225_a(f_.b7)).booleanValue()) {
            Vec3d vec3d1 = em.b("energyBallL");
            Vec3d vec3d2 = vec3d.func_178787_e(vec3d1);
            c4 c4 = new c4(em.field_70170_p, (f_)em);
            c4.func_70634_a(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c);
            c4.g = d2;
            renderManager.func_188391_a((Entity)c4, 0.0D, 0.0D, 0.0D, 0.0F, f, true);
            c4.func_70107_b(0.0D, -500.0D, 0.0D);
            c4.func_70106_y();
          } 
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {}
      GlStateManager.func_179145_e();
      GlStateManager.func_179126_j();
      GlStateManager.func_179141_d();
    }
    
    boolean a(World param1World, BlockPos param1BlockPos, EnumFacing param1EnumFacing) {
      if (param1EnumFacing == EnumFacing.NORTH) {
        param1BlockPos = param1BlockPos.func_177976_e();
        try {
          if (a(param1World, param1BlockPos))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (a(param1World, param1BlockPos.func_177984_a()))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (a(param1World, param1BlockPos.func_177968_d()))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (a(param1World, param1BlockPos.func_177968_d().func_177984_a()))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        return true;
      } 
      if (param1EnumFacing == EnumFacing.WEST) {
        param1BlockPos = param1BlockPos.func_177968_d();
        try {
          if (a(param1World, param1BlockPos))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (a(param1World, param1BlockPos.func_177984_a()))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (a(param1World, param1BlockPos.func_177974_f()))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (a(param1World, param1BlockPos.func_177974_f().func_177984_a()))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        return true;
      } 
      if (param1EnumFacing == EnumFacing.SOUTH) {
        param1BlockPos = param1BlockPos.func_177974_f();
        try {
          if (a(param1World, param1BlockPos))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (a(param1World, param1BlockPos.func_177984_a()))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (a(param1World, param1BlockPos.func_177978_c()))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (a(param1World, param1BlockPos.func_177978_c().func_177984_a()))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        return true;
      } 
      if (param1EnumFacing == EnumFacing.EAST) {
        param1BlockPos = param1BlockPos.func_177978_c();
        try {
          if (a(param1World, param1BlockPos))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (a(param1World, param1BlockPos.func_177984_a()))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (a(param1World, param1BlockPos.func_177976_e()))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (a(param1World, param1BlockPos.func_177976_e().func_177984_a()))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        return true;
      } 
      Main.LOGGER.error("Weird bed orientation, when checking for space next to bed, on galaths morning blowjob animation: " + param1EnumFacing.func_176610_l());
      return false;
    }
    
    boolean a(World param1World, BlockPos param1BlockPos) {
      Block block = param1World.func_180495_p(param1BlockPos).func_177230_c();
      for (Class<?> clazz : f_.aS) {
        try {
          if (clazz.isInstance(block))
            return false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
      } 
      return true;
    }
    
    @SubscribeEvent
    public void a(PlayerWakeUpEvent param1PlayerWakeUpEvent) {
      float f;
      EntityPlayer entityPlayer = param1PlayerWakeUpEvent.getEntityPlayer();
      try {
        if (entityPlayer.field_70170_p.field_72995_K)
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (!v.a(entityPlayer.getPersistentID(), entityPlayer.field_70170_p))
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      Vec3d vec3d1 = entityPlayer.func_174791_d();
      BlockPos blockPos = new BlockPos(vec3d1);
      EnumFacing enumFacing = (EnumFacing)entityPlayer.field_70170_p.func_180495_p(blockPos).func_177229_b((IProperty)BlockHorizontal.field_185512_D);
      try {
        if (!a(entityPlayer.field_70170_p, blockPos, enumFacing)) {
          entityPlayer.func_145747_a((ITextComponent)new TextComponentString(String.format("%sFor Galath and Manglelie to %swake you up with a blowjob%s, you have to provide enough space to the %sright side%s of your bed. This includes the %stop and bottom half%s of the bed.", new Object[] { TextFormatting.GRAY, TextFormatting.DARK_RED, TextFormatting.GRAY, TextFormatting.DARK_RED, TextFormatting.GRAY, TextFormatting.DARK_RED, TextFormatting.GRAY })));
          return;
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      switch (f_.b.b[((EnumFacing)entityPlayer.field_70170_p.func_180495_p(blockPos).func_177229_b((IProperty)BlockHorizontal.field_185512_D)).ordinal()]) {
        default:
          f = 0.0F;
          break;
        case 1:
          f = 180.0F;
          break;
        case 2:
          f = -90.0F;
          break;
        case 3:
          f = 90.0F;
          break;
      } 
      Vec3d vec3d2 = new Vec3d(blockPos.func_177958_n() + 0.5D, blockPos.func_177956_o(), blockPos.func_177952_p() + 0.5D);
      UUID uUID = v.b(entityPlayer);
      try {
        if (uUID != null)
          v.a((f_)em.a(uUID)); 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      f_ f_ = new f_(entityPlayer.field_70170_p, entityPlayer, vec3d1, true);
      f_.func_70634_a(vec3d1.field_72450_a, vec3d1.field_72448_b, vec3d1.field_72449_c);
      entityPlayer.field_70170_p.func_72838_d((Entity)f_);
      v.a(entityPlayer, f_);
      f_.v();
      f_.c(vec3d2);
      f_.b(f);
      f_.a(true);
      f_.e(entityPlayer.getPersistentID());
      f_.b(fp.MORNING_BLOWJOB_SLOW);
      ge.b.sendTo(new gz(false), (EntityPlayerMP)entityPlayer);
      be.a(500, () -> {
            param1EntityPlayer.func_70634_a(param1Vec3d.field_72450_a, param1Vec3d.field_72448_b, param1Vec3d.field_72449_c);
            ge.b.sendTo(new aq(-10.0F, param1Float + 180.0F + 5.0F, 0), (EntityPlayerMP)param1EntityPlayer);
          });
    }
    
    private static ConcurrentModificationException a(ConcurrentModificationException param1ConcurrentModificationException) {
      return param1ConcurrentModificationException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\f_.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */