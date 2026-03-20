package com.trolmastercard.sexmod;

import com.mojang.realmsclient.util.Pair;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.play.server.SPacketSoundEffect;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.apache.logging.log4j.Level;
import software.bernie.geckolib3.core.IAnimatable;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.builder.AnimationBuilder;
import software.bernie.geckolib3.core.builder.ILoopType;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;
import software.bernie.geckolib3.core.manager.AnimationFactory;
import software.bernie.geckolib3.core.processor.AnimationProcessor;
import software.bernie.geckolib3.core.processor.IBone;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.model.AnimatedGeoModel;
import software.bernie.geckolib3.model.provider.GeoModelProvider;
import software.bernie.geckolib3.renderers.geo.GeoEntityRenderer;
import software.bernie.geckolib3.util.MatrixStack;

public abstract class em extends EntityCreature implements IAnimatable {
  public static int j = 22;
  
  protected static final long t = 20L;
  
  private final AnimationFactory g = new AnimationFactory(this);
  
  public EntityAIWanderAvoidWater z;
  
  public df o;
  
  public static HashSet<em> k = new HashSet<>();
  
  public Vec3d B;
  
  protected float r;
  
  protected EntityDataManager m;
  
  public PathNavigate f;
  
  public Vec3d l = Vec3d.field_186680_a;
  
  public EntityEnderPearl q;
  
  public float n = 1.0F;
  
  public boolean F = false;
  
  private boolean i = false;
  
  HashMap<String, Vec3d> x = new HashMap<>();
  
  public static final DataParameter<String> v = EntityDataManager.func_187226_a(em.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(110);
  
  public static final DataParameter<Boolean> G = EntityDataManager.func_187226_a(em.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(109);
  
  public static final DataParameter<String> e = EntityDataManager.func_187226_a(em.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(108);
  
  public static final DataParameter<Float> w = EntityDataManager.func_187226_a(em.class, DataSerializers.field_187193_c).func_187156_b().func_187161_a(107);
  
  public static final DataParameter<String> u = EntityDataManager.func_187226_a(em.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(106);
  
  public static final DataParameter<Integer> D = EntityDataManager.func_187226_a(em.class, DataSerializers.field_187192_b).func_187156_b().func_187161_a(105);
  
  public static final DataParameter<String> J = EntityDataManager.func_187226_a(em.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(104);
  
  public static final DataParameter<String> h = EntityDataManager.func_187226_a(em.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(103);
  
  public static final DataParameter<String> y = EntityDataManager.func_187226_a(em.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(102);
  
  public static final DataParameter<String> a = EntityDataManager.func_187226_a(em.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(101);
  
  public static final DataParameter<String> b = EntityDataManager.func_187226_a(em.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(100);
  
  public static final DataParameter<String> c = EntityDataManager.func_187226_a(em.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(99);
  
  protected static final List<Item> I = Arrays.asList(new Item[] { Items.field_151166_bC, Items.field_151045_i, Items.field_151043_k, Items.field_151079_bi });
  
  public AnimationController C;
  
  public AnimationController E;
  
  public AnimationController s;
  
  HashMap<String, Pair<Integer, Integer>> A = new HashMap<>();
  
  AnimationProcessor<?> H = null;
  
  public List<String> p = new ArrayList<>();
  
  protected List<Map.Entry<gw, Map.Entry<List<String>, Integer>>> d = null;
  
  public void a(a parama) {
    this.m.func_187227_b(a, parama.toString());
  }
  
  public a q() {
    return a.valueOf((String)this.m.func_187225_a(a));
  }
  
  @SideOnly(Side.CLIENT)
  protected void a(String paramString1, String paramString2) {
    ge.b.sendToServer(new n(f(), paramString1, paramString2));
  }
  
  public UUID f() {
    try {
      return UUID.fromString((String)this.m.func_187225_a(u));
    } catch (Exception exception) {
      UUID uUID = UUID.randomUUID();
      this.m.func_187227_b(u, uUID.toString());
      return uUID;
    } 
  }
  
  public fp y() {
    return fp.valueOf((String)this.m.func_187225_a(J));
  }
  
  public void b(fp paramfp) {
    fp fp1 = y();
    try {
      if (fp1 == paramfp)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (paramfp == fp.ATTACK)
        try {
          if (fp1 != fp.NULL)
            return; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    paramfp = (paramfp == null) ? fp.NULL : paramfp;
    try {
      if (this.field_70170_p.field_72995_K) {
        a("currentAction", paramfp.toString());
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    fp1.ticksPlaying = new int[] { 0, 0 };
    this.m.func_187227_b(J, paramfp.toString());
  }
  
  public int ah() {
    return ((Integer)this.m.func_187225_a(D)).intValue();
  }
  
  public void f(int paramInt) {
    try {
      if (this.field_70170_p.field_72995_K) {
        a("currentModel", "0");
      } else {
        this.m.func_187227_b(D, Integer.valueOf(paramInt));
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  public boolean m() {
    return false;
  }
  
  @Nullable
  public EntityPlayer S() {
    UUID uUID = ae();
    try {
      if (uUID == null)
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return this.field_70170_p.func_152378_a(uUID);
  }
  
  public static void a(em paramem, String paramString) {
    for (EntityPlayer entityPlayer : cj.a((Entity)paramem))
      entityPlayer.func_145747_a((ITextComponent)new TextComponentString(paramString)); 
  }
  
  public static void a(em paramem, SoundEvent paramSoundEvent, boolean paramBoolean) {
    Vec3d vec3d = paramem.func_174791_d();
    for (EntityPlayer entityPlayer : cj.a((Entity)paramem)) {
      Vec3d vec3d1;
      if (!paramBoolean) {
        vec3d1 = vec3d;
      } else {
        Vec3d vec3d2 = entityPlayer.func_174791_d();
        Vec3d vec3d3 = vec3d.func_178788_d(vec3d2).func_72432_b();
        vec3d1 = vec3d2.func_178787_e(vec3d3);
      } 
      ((EntityPlayerMP)entityPlayer).field_71135_a.func_147359_a((Packet)new SPacketSoundEffect(paramSoundEvent, SoundCategory.AMBIENT, vec3d1.field_72450_a, vec3d1.field_72448_b, vec3d1.field_72449_c, 1.0F, 1.0F));
    } 
  }
  
  public static void a(em paramem, SoundEvent paramSoundEvent) {
    a(paramem, paramSoundEvent, false);
  }
  
  public static void a(em paramem, SoundEvent[] paramArrayOfSoundEvent) {
    a(paramem, c.a(paramArrayOfSoundEvent));
  }
  
  public static void a(em paramem, SoundEvent[] paramArrayOfSoundEvent, boolean paramBoolean) {
    a(paramem, c.a(paramArrayOfSoundEvent), paramBoolean);
  }
  
  @SideOnly(Side.CLIENT)
  public Vec3d A() {
    Vec3d vec3d1 = (Minecraft.func_71410_x()).field_71439_g.func_174791_d();
    Vec3d vec3d2 = func_174791_d();
    Vec3d vec3d3 = vec3d2.func_178788_d(vec3d1).func_72432_b();
    return vec3d1.func_178787_e(vec3d3);
  }
  
  @Nullable
  public UUID ae() {
    String str = (String)this.m.func_187225_a(y);
    try {
      if (str.equals("null"))
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return UUID.fromString(str);
  }
  
  public void e(UUID paramUUID) {
    try {
      if (this.field_70170_p.field_72995_K) {
        try {
          if (paramUUID == null) {
            a("playerSheHasSexWith", (String)null);
          } else {
            a("playerSheHasSexWith", paramUUID.toString());
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (paramUUID == null) {
        this.m.func_187227_b(y, "null");
      } else {
        this.m.func_187227_b(y, paramUUID.toString());
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  public void a(@Nonnull EntityPlayer paramEntityPlayer) {
    e(paramEntityPlayer.getPersistentID());
  }
  
  public Vec3d o() {
    String[] arrayOfString = ((String)this.m.func_187225_a(e)).split("\\|");
    return new Vec3d(Double.parseDouble(arrayOfString[0]), Double.parseDouble(arrayOfString[1]), Double.parseDouble(arrayOfString[2]));
  }
  
  public void c(Vec3d paramVec3d) {
    if (this.field_70170_p.field_72995_K) {
      String str = paramVec3d.field_72450_a + "f" + paramVec3d.field_72448_b + "f" + paramVec3d.field_72449_c + "f";
      a("targetPos", str);
      return;
    } 
    this.m.func_187227_b(e, paramVec3d.field_72450_a + "|" + paramVec3d.field_72448_b + "|" + paramVec3d.field_72449_c);
  }
  
  public void a(Vec3d paramVec3d) {
    this.m.func_187227_b(e, paramVec3d.field_72450_a + "|" + paramVec3d.field_72448_b + "|" + paramVec3d.field_72449_c);
  }
  
  public Float I() {
    return (Float)this.m.func_187225_a(w);
  }
  
  public void b(float paramFloat) {
    this.m.func_187227_b(w, Float.valueOf(paramFloat));
  }
  
  public void a(boolean paramBoolean) {
    try {
      if (this.field_70170_p.field_72995_K) {
        a("shouldbeattargetpos", String.valueOf(paramBoolean));
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    this.m.func_187227_b(G, Boolean.valueOf(paramBoolean));
  }
  
  public boolean Q() {
    return ((Boolean)this.m.func_187225_a(G)).booleanValue();
  }
  
  protected boolean func_70692_ba() {
    return false;
  }
  
  protected em(World paramWorld) {
    super(paramWorld);
    if (paramWorld.field_72995_K)
      p(); 
    try {
      if (paramWorld.field_72995_K)
        try {
          if (paramWorld instanceof gj)
            return; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    PathNavigate pathNavigate = func_70661_as();
    try {
      if (pathNavigate instanceof PathNavigateGround)
        ((PathNavigateGround)pathNavigate).func_179688_b(true); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  protected void p() {
    this.C = new AnimationController(this, "action", 0.0F, this::a);
    this.E = new AnimationController(this, "movement", 5.0F, this::a);
    this.s = new AnimationController(this, "eyes", 10.0F, this::a);
  }
  
  protected void func_70088_a() {
    super.func_70088_a();
    this.f = func_70661_as();
    this.m = func_184212_Q();
    this.m.func_187214_a(u, UUID.randomUUID().toString());
    this.m.func_187214_a(D, Integer.valueOf(1));
    this.m.func_187214_a(J, fp.NULL.toString());
    this.m.func_187214_a(h, "");
    this.m.func_187214_a(y, "null");
    this.m.func_187214_a(G, Boolean.valueOf(false));
    this.m.func_187214_a(w, Float.valueOf(0.0F));
    this.m.func_187214_a(e, "0|0|0");
    this.m.func_187214_a(v, "");
    this.m.func_187214_a(a, a.WALK.toString());
    this.m.func_187214_a(b, "");
    this.m.func_187214_a(c, "");
  }
  
  public void b(boolean paramBoolean) {
    try {
      this.i = paramBoolean;
      if (paramBoolean) {
        fs.b(this);
      } else {
        fs.a(this);
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  public boolean h() {
    return this.i;
  }
  
  public static List<em> ad() {
    try {
      if (!g0.a())
        return Z(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    WorldServer[] arrayOfWorldServer = (FMLCommonHandler.instance().getMinecraftServerInstance()).field_71305_c;
    try {
      if (arrayOfWorldServer.length == 0)
        return new ArrayList<>(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    ArrayList<em> arrayList = new ArrayList();
    for (WorldServer worldServer : arrayOfWorldServer)
      arrayList.addAll(worldServer.func_175644_a(em.class, paramem -> true)); 
    return arrayList;
  }
  
  @SideOnly(Side.CLIENT)
  private static List<em> Z() {
    WorldClient worldClient = (Minecraft.func_71410_x()).field_71441_e;
    try {
      if (worldClient == null)
        return new ArrayList<>(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return worldClient.func_175644_a(em.class, paramem -> true);
  }
  
  public boolean B() {
    return true;
  }
  
  protected void func_110147_ax() {
    super.func_110147_ax();
    func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(20.0D);
    func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.5D);
    func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(30.0D);
  }
  
  protected void func_184651_r() {
    this.z = new EntityAIWanderAvoidWater(this, 0.35D);
    this.o = new df((EntityLiving)this, (Class)EntityPlayer.class, 3.0F, 1.0F);
    this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
    this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAITempt(this, 0.4D, false, new HashSet<>(I)));
    this.field_70714_bg.func_75776_a(3, new hz((EntityLiving)this));
    this.field_70714_bg.func_75776_a(5, (EntityAIBase)this.o);
    this.field_70714_bg.func_75776_a(5, (EntityAIBase)this.z);
  }
  
  public void func_70014_b(NBTTagCompound paramNBTTagCompound) {
    paramNBTTagCompound.func_74780_a("homeX", this.l.field_72450_a);
    paramNBTTagCompound.func_74780_a("homeY", this.l.field_72448_b);
    paramNBTTagCompound.func_74780_a("homeZ", this.l.field_72449_c);
    paramNBTTagCompound.func_74778_a("girlID", (String)this.m.func_187225_a(u));
    String str = w();
    try {
      if (!"".equals(str))
        paramNBTTagCompound.func_74778_a("sexmod:customname", str); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (X())
        paramNBTTagCompound.func_74778_a("sexmod:customModel", C()); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    super.func_70014_b(paramNBTTagCompound);
  }
  
  protected boolean X() {
    return a((Entity)this);
  }
  
  public void func_70037_a(NBTTagCompound paramNBTTagCompound) {
    super.func_70037_a(paramNBTTagCompound);
    this.l = new Vec3d(paramNBTTagCompound.func_74769_h("homeX"), paramNBTTagCompound.func_74769_h("homeY"), paramNBTTagCompound.func_74769_h("homeZ"));
    String str1 = paramNBTTagCompound.func_74779_i("sexmod:customname");
    try {
      if (!"".equals(str1))
        g(str1); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    String str2 = paramNBTTagCompound.func_74779_i("girlID");
    try {
      if ("".equals(str2))
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    UUID uUID = UUID.fromString(str2);
    boolean bool = false;
    for (em em1 : g(uUID)) {
      try {
        if (em1.field_70170_p.field_72995_K)
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw c(null);
      } 
      try {
        if (em1 == this)
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw c(null);
      } 
      try {
        if (em1.field_70128_L)
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw c(null);
      } 
      try {
        if (!em1.isAddedToWorld())
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw c(null);
      } 
      bool = true;
    } 
    try {
      if (bool) {
        Main.LOGGER.log(Level.WARN, String.format("got a duped %s with id '%s'. Deleted her", new Object[] { c(), uUID }));
        this.field_70170_p.func_72900_e((Entity)this);
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      this.m.func_187227_b(u, uUID.toString());
      if (X())
        f(paramNBTTagCompound.func_74779_i("sexmod:customModel")); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  public boolean d() {
    return true;
  }
  
  public void func_70016_h(double paramDouble1, double paramDouble2, double paramDouble3) {
    this.field_70159_w = paramDouble1;
    this.field_70181_x = paramDouble2;
    this.field_70179_y = paramDouble3;
  }
  
  public void b(Vec3d paramVec3d) {
    this.field_70159_w = paramVec3d.field_72450_a;
    this.field_70181_x = paramVec3d.field_72448_b;
    this.field_70179_y = paramVec3d.field_72449_c;
  }
  
  public Vec3d j() {
    return new Vec3d(this.field_70142_S, this.field_70137_T, this.field_70136_U);
  }
  
  public void func_70619_bc() {
    try {
      if (((Boolean)this.m.func_187225_a(G)).booleanValue()) {
        func_70034_d(I().floatValue());
        func_70080_a((o()).field_72450_a, (o()).field_72448_b, (o()).field_72449_c, I().floatValue(), 0.0F);
        func_70101_b(I().floatValue(), this.field_70125_A);
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (this.l.equals(Vec3d.field_186680_a))
        this.l = new Vec3d((Vec3i)func_180425_c()); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    G();
  }
  
  public void func_70071_h_() {
    super.func_70071_h_();
    l();
  }
  
  protected void G() {
    try {
      if (!br.e)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    HashSet<String> hashSet1 = Y();
    fy fy = fy.a((Entity)this);
    HashSet<String> hashSet2 = new HashSet();
    String str = br.h();
    for (String str1 : hashSet1) {
      try {
        if (!"".equals(br.a(str1, str))) {
          hashSet2.add(str1);
          continue;
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw c(null);
      } 
      HashSet<fy> hashSet = br.a(str1);
      try {
        if (hashSet == null) {
          hashSet2.add(str1);
          continue;
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw c(null);
      } 
      try {
        if (hashSet.isEmpty())
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw c(null);
      } 
      try {
        if (!hashSet.contains(fy))
          hashSet2.add(str1); 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw c(null);
      } 
    } 
    try {
      if (hashSet2.isEmpty())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    hashSet1.removeAll(hashSet2);
    f(a(hashSet1));
  }
  
  protected void l() {
    fp fp = y();
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      fp.ticksPlaying[this.field_70170_p.field_72995_K ? 1 : 0] = fp.ticksPlaying[this.field_70170_p.field_72995_K ? 1 : 0] + 1;
      if (fp.ticksPlaying[this.field_70170_p.field_72995_K ? 1 : 0] + 1 < fp.length)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (fp.followUp == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (!this.field_70170_p.field_72995_K)
        b(fp.followUp); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  protected void k() {
    Path path = func_70661_as().func_75505_d();
    try {
      if (path == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (!this.field_70122_E) {
        try {
          if (func_70090_H())
            return; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
      } else {
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    int i = path.func_75873_e();
    int j = path.func_75874_d();
    try {
      if (j != i)
        try {
          if (j - 1 != i) {
            PathPoint pathPoint1 = path.func_75877_a(i);
            PathPoint pathPoint2 = path.func_75877_a(i + 1);
            Vec3d vec3d = new Vec3d((pathPoint2.field_75839_a - pathPoint1.field_75839_a), (pathPoint2.field_75837_b - pathPoint1.field_75837_b), (pathPoint2.field_75838_c - pathPoint1.field_75838_c));
            this.field_70159_w = vec3d.field_72450_a / 7.0D;
            this.field_70179_y = vec3d.field_72449_c / 7.0D;
            return;
          } 
          return;
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  public void g() {}
  
  @SideOnly(Side.CLIENT)
  public boolean b(EntityPlayer paramEntityPlayer) {
    return false;
  }
  
  @SideOnly(Side.CLIENT)
  protected static void a(EntityPlayer paramEntityPlayer, em paramem) {
    Minecraft.func_71410_x().func_147108_a(new m(paramem, paramEntityPlayer));
  }
  
  @SideOnly(Side.CLIENT)
  protected static void a(EntityPlayer paramEntityPlayer, em paramem, String[] paramArrayOfString, ItemStack[] paramArrayOfItemStack, boolean paramBoolean) {
    Minecraft.func_71410_x().func_147108_a(new m(paramem, paramEntityPlayer, paramArrayOfString, paramArrayOfItemStack, paramBoolean));
  }
  
  @SideOnly(Side.CLIENT)
  protected static void a(EntityPlayer paramEntityPlayer, em paramem, String[] paramArrayOfString, boolean paramBoolean) {
    Minecraft.func_71410_x().func_147108_a(new m(paramem, paramEntityPlayer, paramArrayOfString, null, paramBoolean));
  }
  
  public void a(ItemStack paramItemStack) {
    this.field_184627_bm = paramItemStack;
  }
  
  public void d(int paramInt) {
    this.field_184628_bn = paramInt;
  }
  
  public Vec3d M() {
    return new Vec3d(this.field_70169_q, this.field_70167_r, this.field_70166_s);
  }
  
  protected static Vec3d a(em paramem) {
    return new Vec3d(paramem.field_70169_q, paramem.field_70167_r, paramem.field_70166_s);
  }
  
  public em af() {
    return this;
  }
  
  public void x() {
    try {
      if (this.field_70170_p.field_72995_K) {
        a("master", "");
        a("walk speed", a.WALK.toString());
      } else {
        this.m.func_187227_b(v, "");
        this.m.func_187227_b(a, a.WALK.toString());
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  protected void a(EntityPlayerMP paramEntityPlayerMP, boolean paramBoolean) {
    paramEntityPlayerMP.field_70159_w = 0.0D;
    paramEntityPlayerMP.field_70181_x = 0.0D;
    paramEntityPlayerMP.field_70179_y = 0.0D;
    if (paramBoolean) {
      Vec3d vec3d = a(0.35D);
      paramEntityPlayerMP.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    } 
  }
  
  public void j(UUID paramUUID) {
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(paramUUID);
    entityPlayer.field_70159_w = 0.0D;
    entityPlayer.field_70181_x = 0.0D;
    entityPlayer.field_70179_y = 0.0D;
    Vec3d vec3d = a(0.35D);
    entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    b(entityPlayer.field_70759_as + 180.0F);
  }
  
  protected void a(boolean paramBoolean1, boolean paramBoolean2, UUID paramUUID) {
    try {
      if (this.field_70170_p.field_72995_K) {
        ge.b.sendToServer(new dc(f(), paramUUID, paramBoolean1, paramBoolean2));
      } else {
        dc.a.a(f(), paramUUID, paramBoolean1, paramBoolean2);
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  public static em b(UUID paramUUID) {
    try {
      if (paramUUID == null)
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    for (em em1 : g(paramUUID)) {
      try {
        if (em1.field_70170_p.field_72995_K)
          return em1; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw c(null);
      } 
    } 
    return null;
  }
  
  public static em a(UUID paramUUID) {
    try {
      if (paramUUID == null)
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    for (em em1 : g(paramUUID)) {
      try {
        if (!em1.field_70170_p.field_72995_K)
          return em1; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw c(null);
      } 
    } 
    return null;
  }
  
  public static ArrayList<em> g(UUID paramUUID) {
    ArrayList<em> arrayList = new ArrayList();
    try {
      for (em em1 : ad()) {
        try {
          if (em1 == null)
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        try {
          if (em1.f().equals(paramUUID))
            arrayList.add(em1); 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      System.out.println("had a ConcurrentModificationException while cycling through the girl list... hopefully nothin borke owo");
      concurrentModificationException.printStackTrace();
    } 
    return arrayList;
  }
  
  protected BlockPos a(BlockPos paramBlockPos) {
    return a(paramBlockPos, 1);
  }
  
  public BlockPos a(BlockPos paramBlockPos, int paramInt) {
    return a(paramBlockPos, paramInt, Blocks.field_150324_C, 22, 3, (HashSet<Biome>)null);
  }
  
  public void W() {
    this.m.func_187227_b(field_184621_as, Byte.valueOf("1"));
  }
  
  public void K() {
    this.m.func_187227_b(field_184621_as, Byte.valueOf("0"));
  }
  
  public BlockPos a(BlockPos paramBlockPos, int paramInt1, Block paramBlock, int paramInt2, int paramInt3, @Nullable HashSet<Biome> paramHashSet) {
    byte b1 = 1;
    int i = -1;
    BlockPos blockPos = paramBlockPos;
    byte b2 = 0;
    while (b1 < paramInt2) {
      for (byte b = 0; b < 2; b++) {
        i *= -1;
        byte b3 = 0;
        while (b3 < b1) {
          blockPos = blockPos.func_177982_a(0, 0, i);
          int j = -paramInt3;
          while (true) {
            try {
              if (j < paramInt3 + 1) {
                try {
                  if (this.field_70170_p.func_180495_p(blockPos.func_177982_a(0, j, i)).func_177230_c() == paramBlock)
                    try {
                      if (++b2 >= paramInt1)
                        try {
                          if (paramHashSet != null) {
                            try {
                              if (paramHashSet.contains(this.field_70170_p.func_180494_b(blockPos.func_177982_a(i, j, 0))))
                                return blockPos.func_177982_a(0, j, i); 
                            } catch (ConcurrentModificationException concurrentModificationException) {
                              throw c(null);
                            } 
                          } else {
                            return blockPos.func_177982_a(0, j, i);
                          } 
                        } catch (ConcurrentModificationException concurrentModificationException) {
                          throw c(null);
                        }  
                    } catch (ConcurrentModificationException concurrentModificationException) {
                      throw c(null);
                    }  
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw c(null);
                } 
                j++;
                continue;
              } 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw c(null);
            } 
            b3++;
          } 
        } 
        b3 = 0;
        while (b3 < b1) {
          blockPos = blockPos.func_177982_a(i, 0, 0);
          int j = -paramInt3;
          while (true) {
            try {
              if (j < paramInt3 + 1) {
                try {
                  if (this.field_70170_p.func_180495_p(blockPos.func_177982_a(i, j, 0)).func_177230_c() == paramBlock)
                    try {
                      if (++b2 >= paramInt1)
                        try {
                          if (paramHashSet != null) {
                            try {
                              if (paramHashSet.contains(this.field_70170_p.func_180494_b(blockPos.func_177982_a(i, j, 0))))
                                return blockPos.func_177982_a(i, j, 0); 
                            } catch (ConcurrentModificationException concurrentModificationException) {
                              throw c(null);
                            } 
                          } else {
                            return blockPos.func_177982_a(i, j, 0);
                          } 
                        } catch (ConcurrentModificationException concurrentModificationException) {
                          throw c(null);
                        }  
                    } catch (ConcurrentModificationException concurrentModificationException) {
                      throw c(null);
                    }  
                } catch (ConcurrentModificationException concurrentModificationException) {
                  throw c(null);
                } 
                j++;
                continue;
              } 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw c(null);
            } 
            b3++;
          } 
        } 
        b1++;
      } 
    } 
    return null;
  }
  
  protected List<BlockPos> a(BlockPos paramBlockPos, Class paramClass, int paramInt1, int paramInt2, @Nullable HashSet<Biome> paramHashSet) {
    byte b = 1;
    int i = -1;
    BlockPos blockPos = paramBlockPos;
    ArrayList<BlockPos> arrayList = new ArrayList();
    while (b < paramInt1) {
      for (byte b1 = 0; b1 < 2; b1++) {
        i *= -1;
        byte b2 = 0;
        while (b2 < b) {
          blockPos = blockPos.func_177982_a(0, 0, i);
          int j = -paramInt2;
          while (true)
            b2++; 
        } 
        b2 = 0;
        while (b2 < b) {
          blockPos = blockPos.func_177982_a(i, 0, 0);
          int j = -paramInt2;
          while (true)
            b2++; 
        } 
        b++;
      } 
    } 
    return arrayList;
  }
  
  public boolean J() {
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return !((String)this.m.func_187225_a(v)).equals("");
  }
  
  @Nullable
  public UUID O() {
    String str = (String)this.m.func_187225_a(v);
    try {
      if ("".equals(str))
        return null; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw c(null);
    } 
    try {
      return UUID.fromString(str);
    } catch (IllegalArgumentException illegalArgumentException) {
      return null;
    } 
  }
  
  @Nullable
  public EntityPlayer z() {
    UUID uUID = O();
    try {
      if (uUID == null)
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return this.field_70170_p.func_152378_a(uUID);
  }
  
  protected ResourceLocation func_184647_J() {
    return dz.d;
  }
  
  @SideOnly(Side.CLIENT)
  public void a(String paramString, UUID paramUUID) {}
  
  @SideOnly(Side.CLIENT)
  protected abstract <E extends IAnimatable> PlayState a(AnimationEvent<E> paramAnimationEvent);
  
  @SideOnly(Side.CLIENT)
  protected boolean a(fp paramfp, String paramString, boolean paramBoolean, AnimationEvent paramAnimationEvent) {
    return false;
  }
  
  @SideOnly(Side.CLIENT)
  protected void a(String paramString, boolean paramBoolean1, AnimationEvent paramAnimationEvent, boolean paramBoolean2) {
    try {
      if (!paramBoolean2)
        try {
          if (fp.b(this, paramAnimationEvent.getPartialTick()))
            try {
              if (a(y(), paramString, d3.d, paramAnimationEvent))
                return; 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw c(null);
            }  
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    ILoopType.EDefaultLoopTypes eDefaultLoopTypes = paramBoolean1 ? ILoopType.EDefaultLoopTypes.LOOP : ILoopType.EDefaultLoopTypes.HOLD_ON_LAST_FRAME;
    paramAnimationEvent.getController().setAnimation((new AnimationBuilder()).addAnimation(paramString, (ILoopType)eDefaultLoopTypes));
    (paramAnimationEvent.getController()).transitionLengthTicks = 0.0D;
  }
  
  @SideOnly(Side.CLIENT)
  protected void a(String paramString, boolean paramBoolean, AnimationEvent paramAnimationEvent) {
    a(paramString, paramBoolean, paramAnimationEvent, false);
  }
  
  @SideOnly(Side.CLIENT)
  protected void a(String paramString, int paramInt, float paramFloat, AnimationEvent paramAnimationEvent, boolean paramBoolean) {
    try {
      if (!paramBoolean)
        try {
          if (fp.b(this, paramAnimationEvent.getPartialTick()))
            try {
              if (a(y(), paramString, d3.d, paramAnimationEvent))
                return; 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw c(null);
            }  
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    AnimationController animationController = paramAnimationEvent.getController();
    Pair pair = this.A.get(paramString);
    if (pair == null)
      pair = Pair.of(Integer.valueOf(0), Integer.valueOf(0)); 
    int i = ((Integer)pair.first()).intValue();
    int j = ((Integer)pair.second()).intValue();
    try {
      if (!fp.b(this, paramAnimationEvent.getPartialTick())) {
        try {
        
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        paramAnimationEvent.getController().setAnimation((new AnimationBuilder()).addAnimation((i == 0) ? paramString : (paramString + i), (ILoopType)ILoopType.EDefaultLoopTypes.LOOP));
        (paramAnimationEvent.getController()).transitionLengthTicks = 0.0D;
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    int k = a(i, j, paramInt, paramFloat);
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      animationController.setAnimation((new AnimationBuilder()).addAnimation((k == 0) ? paramString : (paramString + k), (ILoopType)ILoopType.EDefaultLoopTypes.LOOP));
      animationController.transitionLengthTicks = 0.0D;
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    this.A.put(paramString, Pair.of(Integer.valueOf(k), Integer.valueOf((k == 0) ? j : k)));
  }
  
  @SideOnly(Side.CLIENT)
  protected void a(String paramString, int paramInt, float paramFloat, AnimationEvent paramAnimationEvent) {
    a(paramString, paramInt, paramFloat, paramAnimationEvent, false);
  }
  
  int a(int paramInt1, int paramInt2, int paramInt3, float paramFloat) {
    int i;
    try {
      if (paramInt1 != 0)
        return 0; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    Random random = func_70681_au();
    try {
      if (random.nextFloat() > paramFloat)
        return 0; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    while (true) {
      i = random.nextInt(paramInt3);
      if (i != paramInt2) {
        try {
          if (i == 0)
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        break;
      } 
      continue;
      if (paramInt3 <= 2)
        break; 
    } 
    return i;
  }
  
  @SideOnly(Side.CLIENT)
  public abstract void registerControllers(AnimationData paramAnimationData);
  
  protected void s() {
    try {
      if (this.field_70170_p.field_72995_K)
        try {
          if (n()) {
            this.B = null;
            ge.b.sendToServer(new s(f(), true));
            return;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (!this.field_70170_p.field_72995_K)
        s.a.a((EntityPlayerMP)this.field_70170_p.func_152378_a(ae())); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  public static em c(EntityPlayer paramEntityPlayer) {
    try {
      if (paramEntityPlayer == null)
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return i(paramEntityPlayer.getPersistentID());
  }
  
  @SideOnly(Side.CLIENT)
  public Vec3d a(Minecraft paramMinecraft, cy paramcy, EntityLivingBase paramEntityLivingBase, float paramFloat) {
    return b.a(paramMinecraft, paramcy, paramEntityLivingBase, this, paramFloat);
  }
  
  public static em i(@Nonnull UUID paramUUID) {
    return a(paramUUID, (Boolean)null);
  }
  
  public static em a(@Nonnull UUID paramUUID, Boolean paramBoolean) {
    try {
      for (em em1 : ad()) {
        try {
          if (em1.field_70128_L)
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        try {
          if (!paramUUID.equals(em1.ae()))
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        if (paramBoolean == null)
          return em1; 
        boolean bool = em1.field_70170_p.field_72995_K;
        try {
          if (bool && !paramBoolean.booleanValue())
            return em1; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        try {
          if (!bool && paramBoolean.booleanValue())
            return em1; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {}
    return null;
  }
  
  @Nullable
  public static em c(@Nonnull UUID paramUUID) {
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    boolean bool = (FMLCommonHandler.instance().getMinecraftServerInstance() == null);
    try {
      for (em em1 : ad()) {
        try {
          if (em1.field_70128_L)
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        boolean bool1 = em1.field_70170_p.field_72995_K;
        try {
          if (bool1 == bool && paramUUID.equals(em1.ae()))
            return em1; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {}
    return null;
  }
  
  public static em d(@Nonnull EntityPlayer paramEntityPlayer) {
    return c(paramEntityPlayer.getPersistentID());
  }
  
  @SideOnly(Side.CLIENT)
  public void ac() {}
  
  public void r() {
    try {
      this.B = null;
      func_189654_d(false);
      b((fp)null);
      if (this.field_70170_p.field_72995_K)
        V(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  protected void V() {
    try {
      if (n()) {
        d3.a(true);
        (Minecraft.func_71410_x()).field_71439_g.func_82142_c(false);
        ge.b.sendToServer(new s(f()));
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  public static void k(UUID paramUUID) {
    try {
      for (em em1 : ad()) {
        UUID uUID = em1.ae();
        try {
          if (uUID == null)
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        try {
          if (!uUID.equals(paramUUID))
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        fp fp = em1.c(em1.y());
        if (fp == null)
          return; 
        em1.b(fp);
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {}
  }
  
  @SideOnly(Side.CLIENT)
  public static void f(UUID paramUUID) {
    try {
      for (em em1 : ad()) {
        try {
          if (em1.field_70128_L)
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        try {
          if (!em1.field_70170_p.field_72995_K)
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        UUID uUID = em1.ae();
        try {
          if (uUID == null)
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        try {
          if (!uUID.equals(paramUUID))
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        fp fp = em1.a(em1.y());
        try {
          if (fp == null)
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        em1.b(fp);
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {}
  }
  
  public void N() {
    ag();
    ge.b.sendToServer(new a1(f()));
  }
  
  @SideOnly(Side.CLIENT)
  public void ag() {
    this.C.tickOffset = 0.0D;
  }
  
  @SideOnly(Side.CLIENT)
  @Nullable
  protected abstract fp c(fp paramfp);
  
  @SideOnly(Side.CLIENT)
  protected abstract fp a(fp paramfp);
  
  public NetworkRegistry.TargetPoint P() {
    return new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 50.0D);
  }
  
  protected void a(double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat1, float paramFloat2) {
    try {
      if (ae() == null) {
        System.out.println("couldnt move camera because the player isn't set");
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(ae());
    try {
      if (this.B == null)
        this.B = entityPlayer.func_174791_d(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    Vec3d vec3d = this.B;
    vec3d = vec3d.func_72441_c(-Math.sin((this.r + 90.0F) * 0.017453292519943295D) * paramDouble1, 0.0D, Math.cos((this.r + 90.0F) * 0.017453292519943295D) * paramDouble1);
    vec3d = vec3d.func_72441_c(0.0D, paramDouble2, 0.0D);
    vec3d = vec3d.func_72441_c(-Math.sin(this.r * 0.017453292519943295D) * paramDouble3, 0.0D, Math.cos(this.r * 0.017453292519943295D) * paramDouble3);
    try {
      if (this.field_70170_p.field_72995_K) {
        ge.b.sendToServer(new a8(entityPlayer.getPersistentID().toString(), vec3d, this.r + paramFloat1, paramFloat2));
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    entityPlayer.func_70080_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, this.r + paramFloat1, paramFloat2);
    entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    this.field_70159_w = 0.0D;
    this.field_70181_x = 0.0D;
    this.field_70179_y = 0.0D;
  }
  
  @SideOnly(Side.CLIENT)
  protected boolean n() {
    try {
      if (!this.field_70170_p.field_72995_K)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    EntityPlayerSP entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
    try {
      if (!entityPlayerSP.getPersistentID().equals(ae())) {
        try {
          if (entityPlayerSP.func_110124_au().equals(ae()));
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        return false;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  protected void U() {}
  
  public void g(String paramString) {
    this.m.func_187227_b(c, paramString);
  }
  
  public String w() {
    return (String)this.m.func_187225_a(c);
  }
  
  public abstract String c();
  
  public String ab() {
    String str = (String)this.m.func_187225_a(c);
    try {
      if (!"".equals(str))
        return str; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return c();
  }
  
  public abstract float i();
  
  @SideOnly(Side.CLIENT)
  public boolean t() {
    return true;
  }
  
  public void h(String paramString) {
    try {
      if (!this.field_70170_p.field_72995_K) {
        ge.b.sendToAllAround(new gh(String.format("<%s> %s", new Object[] { ab(), paramString }), this.field_71093_bK, f()), new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 40.0D));
      } else {
        try {
          if (n())
            ge.b.sendToServer(new gh(String.format("<%s> %s", new Object[] { ab(), paramString }), this.field_71093_bK, f())); 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  protected void b(String paramString, boolean paramBoolean) {
    try {
      if (!paramBoolean)
        h(paramString); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (!this.field_70170_p.field_72995_K) {
        ge.b.sendToAllAround(new gh(paramString, this.field_71093_bK, f()), new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 40.0D));
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (n())
        ge.b.sendToServer(new gh(paramString, this.field_71093_bK, f())); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  protected void a(String paramString) {
    try {
      if (this.field_70170_p.field_72995_K)
        (Minecraft.func_71410_x()).field_71439_g.func_145747_a((ITextComponent)new TextComponentString(String.format("<%s> %s", new Object[] { ab(), paramString }))); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  protected void a(UUID paramUUID, String paramString) {
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(paramUUID);
    try {
      if (entityPlayer == null) {
        System.out.println("Player with UUID " + paramUUID.toString() + " not found");
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (this.field_70170_p.field_72995_K)
        (Minecraft.func_71410_x()).field_71439_g.func_145747_a((ITextComponent)new TextComponentString("<" + entityPlayer.func_70005_c_() + "> " + paramString)); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  public void a(SoundEvent paramSoundEvent, float paramFloat1, float paramFloat2) {
    this.field_70170_p.func_184134_a(func_180425_c().func_177958_n(), func_180425_c().func_177956_o(), func_180425_c().func_177952_p(), paramSoundEvent, SoundCategory.NEUTRAL, paramFloat1, paramFloat2, false);
  }
  
  public void a(SoundEvent paramSoundEvent) {
    a(paramSoundEvent, 1.0F, 1.0F);
  }
  
  public void a(SoundEvent[] paramArrayOfSoundEvent, int... paramVarArgs) {
    try {
      if (paramVarArgs.length == 0) {
        a(paramArrayOfSoundEvent[func_70681_au().nextInt(paramArrayOfSoundEvent.length)]);
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    a(paramArrayOfSoundEvent[paramVarArgs[func_70681_au().nextInt(paramVarArgs.length)]], 1.0F, 1.0F);
  }
  
  public void a(SoundEvent[] paramArrayOfSoundEvent, float paramFloat) {
    a(paramArrayOfSoundEvent[func_70681_au().nextInt(paramArrayOfSoundEvent.length)], paramFloat, 1.0F);
  }
  
  public void a(SoundEvent paramSoundEvent, float paramFloat) {
    a(paramSoundEvent, paramFloat, 1.0F);
  }
  
  public static boolean a(Entity paramEntity) {
    try {
      if (paramEntity == null)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (!(paramEntity instanceof em))
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return !(paramEntity instanceof ei);
  }
  
  @SideOnly(Side.CLIENT)
  public em E() {
    return this;
  }
  
  @SideOnly(Side.CLIENT)
  public boolean e() {
    EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 50.0D);
    try {
      if (entityPlayer == null)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return entityPlayer.getPersistentID().equals((Minecraft.func_71410_x()).field_71439_g.getPersistentID());
  }
  
  public Vec3d aa() {
    return a(1.0D);
  }
  
  public Vec3d a(double paramDouble) {
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(ae());
    float f = entityPlayer.field_70177_z;
    return entityPlayer.func_174791_d().func_72441_c(-Math.sin(f * 0.017453292519943295D) * paramDouble, 0.0D, Math.cos(f * 0.017453292519943295D) * paramDouble);
  }
  
  public Vec3d a(Vec3d paramVec3d, float paramFloat) {
    return paramVec3d;
  }
  
  public static void a(EnumParticleTypes paramEnumParticleTypes, em paramem) {
    double d1 = r.f.nextGaussian() * 0.02D;
    double d2 = r.f.nextGaussian() * 0.02D;
    double d3 = r.f.nextGaussian() * 0.02D;
    paramem.field_70170_p.func_175688_a(paramEnumParticleTypes, paramem.field_70165_t + (r.f.nextFloat() * paramem.field_70130_N * 2.0F) - paramem.field_70130_N, paramem.field_70163_u + 0.5D + (r.f.nextFloat() * paramem.field_70131_O), paramem.field_70161_v + (r.f.nextFloat() * paramem.field_70130_N * 2.0F) - paramem.field_70130_N, d1, d2, d3, new int[0]);
  }
  
  public static void a(EnumParticleTypes paramEnumParticleTypes, em paramem, int paramInt) {
    byte b = 0;
    try {
      while (b < paramInt) {
        a(paramEnumParticleTypes, paramem);
        b++;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
  }
  
  public AnimationFactory getFactory() {
    return this.g;
  }
  
  public boolean func_70104_M() {
    return false;
  }
  
  @SideOnly(Side.CLIENT)
  protected SoundEvent func_184639_G() {
    try {
      if (func_70681_au().nextInt(10000) == 0) {
        try {
          if (this.field_70170_p.field_72995_K)
            try {
              if ((Minecraft.func_71410_x()).field_71439_g.func_174791_d().func_72438_d(func_174791_d()) < 10.0D)
                a("whopa"); 
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw c(null);
            }  
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        return c.a(c.MISC_FART);
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return null;
  }
  
  public float T() {
    return 0.0F;
  }
  
  public float ai() {
    return 0.0F;
  }
  
  @SideOnly(Side.CLIENT)
  public MatrixStack a(String paramString, boolean paramBoolean) {
    try {
      if (this.H == null)
        this.H = b(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    IBone iBone = this.H.getBone(paramString);
    try {
      if (iBone == null) {
        try {
          if (!cv.e.contains(paramString)) {
            Main.LOGGER.log(Level.WARN, String.format("The bone '%s' does not exist on %s. Bone model matrix couldn't be calculated", new Object[] { paramString, c() }));
            this.p.remove(paramString);
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        return new MatrixStack();
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    GeoBone geoBone1 = (GeoBone)iBone;
    ArrayList<GeoBone> arrayList = new ArrayList();
    for (GeoBone geoBone2 = geoBone1; geoBone2.parent != null; geoBone2 = geoBone) {
      GeoBone geoBone = geoBone2.parent;
      arrayList.add(geoBone);
    } 
    Collections.reverse(arrayList);
    null = new MatrixStack();
    try {
      if (Q()) {
        null.rotateY((float)-Math.toRadians(I().floatValue()));
      } else {
        try {
          if (paramBoolean)
            null.rotateY((float)-Math.toRadians(b6.a(this.field_70760_ar, this.field_70761_aq, Minecraft.func_71410_x().func_184121_ak()))); 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    for (GeoBone geoBone : arrayList) {
      null.translate(geoBone);
      null.moveToPivot(geoBone);
      null.rotate(geoBone);
      null.scale(geoBone);
      null.moveBackFromPivot(geoBone);
    } 
    null.translate(geoBone1);
    null.moveToPivot(geoBone1);
    null.rotate(geoBone1);
    null.scale(geoBone1);
    return a(null);
  }
  
  protected MatrixStack a(MatrixStack paramMatrixStack) {
    return paramMatrixStack;
  }
  
  @SideOnly(Side.CLIENT)
  public Vec3d b(String paramString) {
    Vec3d vec3d = this.x.get(paramString);
    try {
      if (vec3d != null)
        return vec3d; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (!this.p.contains(paramString))
        this.p.add(paramString); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return Vec3d.field_186680_a;
  }
  
  @SideOnly(Side.CLIENT)
  public Vec3d d(String paramString) {
    return b(paramString).func_178787_e(func_174791_d());
  }
  
  public void a(String paramString, Vec3d paramVec3d) {
    this.x.put(paramString, paramVec3d);
  }
  
  @SideOnly(Side.CLIENT)
  public float R() {
    AnimationProcessor<?> animationProcessor = b();
    IBone iBone = animationProcessor.getBone("girlCam");
    try {
      if (iBone == null)
        return 0.0F; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    float f = iBone.getPivotY();
    f = a(f);
    return f / 16.0F;
  }
  
  @SideOnly(Side.CLIENT)
  public float v() {
    return 1.0F;
  }
  
  protected float a(float paramFloat) {
    return paramFloat;
  }
  
  public AnimatedGeoModel<? extends em> a() {
    Minecraft minecraft = Minecraft.func_71410_x();
    Render render = minecraft.func_175598_ae().func_78713_a((Entity)this);
    try {
      if (render == null)
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (!(render instanceof d_))
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    GeoEntityRenderer geoEntityRenderer = (GeoEntityRenderer)render;
    GeoModelProvider geoModelProvider = geoEntityRenderer.getGeoModelProvider();
    try {
      if (geoModelProvider == null)
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (!(geoModelProvider instanceof AnimatedGeoModel))
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return (AnimatedGeoModel<? extends em>)geoModelProvider;
  }
  
  public AnimationProcessor<?> b() {
    return a().getAnimationProcessor();
  }
  
  public boolean h(int paramInt) {
    ArrayList<Integer> arrayList = D();
    try {
      if (arrayList.size() - 1 < paramInt)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return (((Integer)arrayList.get(paramInt)).intValue() == 101);
  }
  
  public e1 g(int paramInt) {
    return e1.a;
  }
  
  public void a(List<Integer> paramList) {
    try {
      if (!(this instanceof e4))
        try {
          if (!(this instanceof ew))
            return; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    StringBuilder stringBuilder = new StringBuilder();
    Iterator<Integer> iterator = paramList.iterator();
    while (iterator.hasNext()) {
      int i = ((Integer)iterator.next()).intValue();
      e4.c(stringBuilder, i);
    } 
    this.m.func_187227_b(e4.M, stringBuilder.toString());
  }
  
  public String F() {
    try {
      if (!(this instanceof e4))
        try {
          return !(this instanceof ew) ? "" : (String)this.m.func_187225_a(e4.M);
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return (String)this.m.func_187225_a(e4.M);
  }
  
  public static String c(List<Integer> paramList) {
    StringBuilder stringBuilder = new StringBuilder();
    Iterator<Integer> iterator = paramList.iterator();
    while (iterator.hasNext()) {
      int i = ((Integer)iterator.next()).intValue();
      stringBuilder.append(i);
      stringBuilder.append("-");
    } 
    return stringBuilder.toString();
  }
  
  public static List<Integer> c(String paramString) {
    ArrayList<Integer> arrayList = new ArrayList();
    String[] arrayOfString = paramString.split("-");
    for (String str : arrayOfString)
      arrayList.add(Integer.valueOf(Integer.parseInt(str))); 
    return arrayList;
  }
  
  public static List<Integer> h(UUID paramUUID) {
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    em em1 = (Main.proxy instanceof ClientProxy) ? b(paramUUID) : a(paramUUID);
    ArrayList<Integer> arrayList = new ArrayList<>(em1.L());
    try {
      if (!(em1 instanceof e4)) {
        try {
          if (em1 instanceof ew) {
            arrayList.addAll(c((String)em1.func_184212_Q().func_187225_a(e4.M)));
            return arrayList;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        return arrayList;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    arrayList.addAll(c((String)em1.func_184212_Q().func_187225_a(e4.M)));
    return arrayList;
  }
  
  public ArrayList<Integer> L() {
    return new ArrayList<>();
  }
  
  public List<Map.Entry<gw, Map.Entry<List<String>, Integer>>> d(UUID paramUUID) {
    try {
      if (this.d != null)
        return this.d; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    ArrayList<Integer> arrayList = D();
    try {
      if (arrayList.isEmpty()) {
        this.d = new ArrayList<>();
        return this.d;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    ArrayList<Map.Entry<gw, Map.Entry<List<String>, Integer>>> arrayList1 = new ArrayList();
    List<Integer> list = h(paramUUID);
    byte b = 0;
    try {
      while (b < arrayList.size()) {
        arrayList1.add(new AbstractMap.SimpleEntry<>(gw.GIRL_SPECIFIC, new AbstractMap.SimpleEntry<>(e(((Integer)arrayList.get(b)).intValue()), list.get(b))));
        b++;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    this.d = arrayList1;
    return arrayList1;
  }
  
  public void b(List<Map.Entry<gw, Map.Entry<List<String>, Integer>>> paramList) {
    this.d = paramList;
  }
  
  public void a(int paramInt1, int paramInt2) {
    try {
      if (this.d == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (this.d.size() - 1 < paramInt1)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    Map.Entry<gw, Map.Entry<List<String>, Integer>> entry = this.d.get(paramInt1);
    ((Map.Entry)entry.getValue()).setValue(Integer.valueOf(paramInt2));
    this.d.set(paramInt1, entry);
  }
  
  public void e(String paramString) {
    try {
      if (!(this instanceof e4)) {
        try {
          if (this instanceof ew) {
            this.m.func_187227_b(e4.M, paramString);
            return;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw c(null);
        } 
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    this.m.func_187227_b(e4.M, paramString);
  }
  
  private List<String> e(int paramInt) {
    ArrayList<String> arrayList = new ArrayList();
    byte b = 0;
    try {
      while (b < paramInt) {
        arrayList.add("");
        b++;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    return arrayList;
  }
  
  public ArrayList<Integer> D() {
    return new ArrayList<>();
  }
  
  public List<Integer> u() {
    return new ArrayList<>();
  }
  
  public void f(String paramString) {
    this.m.func_187227_b(b, paramString);
  }
  
  public String C() {
    return (String)this.m.func_187225_a(b);
  }
  
  public static String a(HashSet<String> paramHashSet) {
    try {
      if (paramHashSet == null)
        return ""; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    try {
      if (paramHashSet.isEmpty())
        return ""; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw c(null);
    } 
    StringBuilder stringBuilder = new StringBuilder();
    for (String str : paramHashSet) {
      stringBuilder.append(str);
      stringBuilder.append("#");
    } 
    return stringBuilder.toString();
  }
  
  public HashSet<String> Y() {
    String str = C();
    String[] arrayOfString = str.split("#");
    HashSet<String> hashSet = new HashSet();
    for (String str1 : arrayOfString) {
      try {
        if (!"".equals(str1))
          try {
            if (!"cross".equals(str1))
              hashSet.add(str1); 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw c(null);
          }  
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw c(null);
      } 
    } 
    return hashSet;
  }
  
  @SideOnly(Side.CLIENT)
  public boolean H() {
    return true;
  }
  
  private static RuntimeException c(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
  
  public enum a {
    WALK, FAST_WALK, RUN;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\em.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */