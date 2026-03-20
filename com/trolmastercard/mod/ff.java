package com.trolmastercard.sexmod;

import com.google.common.base.Optional;
import com.google.common.collect.UnmodifiableIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import javax.vecmath.Vector4d;
import net.minecraft.block.Block;
import net.minecraft.block.BlockLog;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemStackHandler;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.SoundKeyframeEvent;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;
import software.bernie.geckolib3.resource.GeckoLibCache;

public class ff extends e4 implements bh, IInventory, dr {
  public static final EyeAndKoboldColor aJ = EyeAndKoboldColor.PURPLE;
  
  public static final float Y = 0.25F;
  
  static final int ar = 20;
  
  static final int ag = 2;
  
  static final int aG = 30;
  
  static final int ah = 84;
  
  static final int a3 = 32;
  
  static final int a1 = 5;
  
  static final float ae = 1.5F;
  
  static final float aW = 20.0F;
  
  static final double au = 10.0D;
  
  static final double ay = 2.0D;
  
  static final double al = 3.0D;
  
  static final int aQ = 300;
  
  static final int aq = 5;
  
  static final int aO = 100;
  
  static final int aB = 100;
  
  static final int ac = 2;
  
  static final float am = 2.0F;
  
  static final int aw = 300;
  
  static final float aj = 0.2F;
  
  static final double aH = 0.7D;
  
  static final int aa = 142;
  
  public static final DataParameter<Float> aE = EntityDataManager.func_187226_a(ff.class, DataSerializers.field_187193_c).func_187156_b().func_187161_a(122);
  
  public static final DataParameter<String> T = EntityDataManager.func_187226_a(ff.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(123);
  
  public static final DataParameter<Boolean> aC = EntityDataManager.func_187226_a(ff.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(124);
  
  public static final DataParameter<Boolean> aZ = EntityDataManager.func_187226_a(ff.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(125);
  
  public static final DataParameter<String> aU = EntityDataManager.func_187226_a(ff.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(126);
  
  public static final DataParameter<Boolean> ak = EntityDataManager.func_187226_a(ff.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(127);
  
  public static final DataParameter<Boolean> at = EntityDataManager.func_187226_a(ff.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(128);
  
  public static final DataParameter<Optional<UUID>> aL = EntityDataManager.func_187226_a(ff.class, DataSerializers.field_187203_m).func_187156_b().func_187161_a(129);
  
  public static final int av = 24;
  
  public static double af = 69.0D;
  
  public static List<Vector4d> aY = new ArrayList<>();
  
  ItemStackHandler X = new ItemStackHandler(27);
  
  public String as = null;
  
  boolean az = false;
  
  int aP = 0;
  
  int U = 0;
  
  boolean a2 = false;
  
  int aD = 0;
  
  int a5 = 0;
  
  float S = Float.MAX_VALUE;
  
  static long aV = Long.MIN_VALUE;
  
  String[] an = new String[] { 
      "What the fuck did you just fucking say about me, you little bitch? I'll have you know I graduated top of my class in the Navy Seals, and I've been involved in numerous secret raids on Al-Quaeda, and I have over 300 confirmed kills. I am trained in gorilla warfare and I'm the top sniper in the entire US armed forces. You are nothing to me but just another target. I will wipe you the fuck out with precision the likes of which has never been seen before on this Earth, mark my fucking words. You think you can get away with saying that shit to me over the Internet? Think again, fucker. As we speak I am contacting my secret network of spies across the USA and your IP is being traced right now so you better prepare for the storm, maggot. The storm that wipes out the pathetic little thing you call your life. You're fucking dead, kid. I can be anywhere, anytime, and I can kill you in over seven hundred ways, and that's just with my bare hands. Not only am I extensively trained in unarmed combat, but I have access to the entire arsenal of the United States Marine Corps and I will use it to its full extent to wipe your miserable ass off the face of the continent, you little shit. If only you could have known what unholy retribution your little \"clever\" comment was about to bring down upon you, maybe you would have held your fucking tongue. But you couldn't, you didn't, and now you're paying the price, you goddamn idiot. I will shit fury all over you and you will drown in it. You're fucking dead, kiddo.", "suck my iron cock you worthless piece of shit!", "you'll die a fucking virgin!", "not even Johnny sins would wanna stick his cock up ur ass", "fuck you with ur borderline illegal fetishes!", "ur cum tastes terrible!", "I've always faked my orgasms when having sex with you!", "Not even Jenny would fuck you for 6 diamonds!", "U look like u'd use a shovel to mine diamonds, fucking idiot!", "Why tf does ur cock smell like my asshole???", 
      "do all of us a favor and hit [ALT]+[F4]!", "I'm about to say the N word!", "you are under attack retard", "Eat my ass!", "my tongue is longer than ur fucking dick bitch!", "Ligma titties!", "touch some grass bitch!" };
  
  IBlockState R = null;
  
  IBlockState aX = null;
  
  BlockPos aF = null;
  
  boolean ao = true;
  
  Vec3d aS = Vec3d.field_186680_a;
  
  BlockPos aM = null;
  
  BlockPos aI = null;
  
  int ai = 0;
  
  int Z = 0;
  
  int aK = 0;
  
  int a0 = 0;
  
  boolean ax = false;
  
  BlockPos ap = null;
  
  int ab = 0;
  
  int aR = 24;
  
  int W = 0;
  
  ItemStack ad = null;
  
  public boolean aA = false;
  
  int V = -1;
  
  boolean a4 = true;
  
  boolean aT = false;
  
  public boolean Q = false;
  
  int aN = 0;
  
  public ff(World paramWorld) {
    super(paramWorld);
    func_70105_a(0.5F, 0.99F);
  }
  
  ff(World paramWorld, UUID paramUUID, float paramFloat) {
    this(paramWorld);
    this.m.func_187227_b(aL, Optional.of(paramUUID));
    this.m.func_187227_b(aE, Float.valueOf(paramFloat));
  }
  
  public static ff a(World paramWorld, UUID paramUUID) {
    float f = j();
    return a(paramWorld, paramUUID, f);
  }
  
  public static ff a(World paramWorld, UUID paramUUID, float paramFloat) {
    af = 10.0D - paramFloat * 25.0D;
    return new ff(paramWorld, paramUUID, paramFloat);
  }
  
  protected String a(StringBuilder paramStringBuilder) {
    b(paramStringBuilder, 8);
    b(paramStringBuilder, 3);
    b(paramStringBuilder);
    b(paramStringBuilder);
    a(paramStringBuilder, 2);
    a(paramStringBuilder, 2);
    a(paramStringBuilder, 1);
    a(paramStringBuilder, 1);
    return paramStringBuilder.toString();
  }
  
  public ArrayList<Integer> D() {
    return new a();
  }
  
  public ArrayList<Integer> L() {
    ArrayList<Integer> arrayList = new ArrayList();
    arrayList.add(Integer.valueOf(Math.round(((Float)this.m.func_187225_a(aE)).floatValue() * 100.0F / 0.25F)));
    arrayList.add(Integer.valueOf(EyeAndKoboldColor.indexOf(EyeAndKoboldColor.safeValueOf((String)this.m.func_187225_a(N)))));
    arrayList.add(Integer.valueOf(EyeAndKoboldColor.indexOf(EyeAndKoboldColor.safeValueOf((Vec3i)this.m.func_187225_a(K)))));
    return arrayList;
  }
  
  public void a(List<Integer> paramList) {
    StringBuilder stringBuilder = new StringBuilder();
    for (byte b = 0; b < paramList.size(); b++) {
      int i = ((Integer)paramList.get(b)).intValue();
      try {
        String str1;
        String str2;
        switch (b) {
          case 0:
            this.m.func_187227_b(aE, Float.valueOf(i / 100.0F * 0.25F));
            break;
          case 1:
            str1 = (String)this.m.func_187225_a(N);
            str2 = EyeAndKoboldColor.values()[i].toString();
            try {
              if (!str2.equals(str1))
                this.aA = true; 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
            this.m.func_187227_b(N, str2);
            break;
          case 2:
            this.m.func_187227_b(K, new BlockPos(EyeAndKoboldColor.values()[i].getMainColor()));
            break;
          default:
            c(stringBuilder, i);
            break;
        } 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
    } 
    this.m.func_187227_b(M, stringBuilder.toString());
    dj.c();
  }
  
  void m() {
    try {
      if (this.d == null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    StringBuilder stringBuilder = new StringBuilder();
    for (byte b = 0; b < this.d.size(); b++) {
      Map.Entry entry = this.d.get(b);
      int i = ((Integer)((Map.Entry)entry.getValue()).getValue()).intValue();
      try {
        switch (b) {
          case 0:
            this.m.func_187227_b(aE, Float.valueOf(i / 100.0F * 0.25F));
            break;
          case 1:
            this.m.func_187227_b(N, EyeAndKoboldColor.values()[i].toString());
            break;
          case 2:
            this.m.func_187227_b(K, new BlockPos(EyeAndKoboldColor.values()[i].getMainColor()));
            break;
          default:
            c(stringBuilder, i);
            break;
        } 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
    } 
    this.m.func_187227_b(M, stringBuilder.toString());
    dj.c();
  }
  
  public e1 g(int paramInt) {
    try {
      switch (paramInt) {
        case 0:
          return new e1(160, 0);
        case 1:
          return new e1(180, 0);
        case 2:
          return new e1(200, 0);
        case 3:
          return new e1(220, 0);
        case 4:
          return new e1(227, 20);
        case 5:
          return new e1(140, 40);
        case 6:
          return new e1(160, 40);
        case 7:
          return new e1(180, 40);
        case 8:
          return new e1(227, 40);
        case 9:
          return new e1(0, 130);
        case 10:
          return new e1(20, 130);
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    return e1.a;
  }
  
  public String c() {
    return (String)this.m.func_187225_a(T);
  }
  
  public float i() {
    return 0.2F - 0.25F - ((Float)this.m.func_187225_a(aE)).floatValue();
  }
  
  public float func_70047_e() {
    return 0.94F;
  }
  
  public static float j() {
    return (float)(Math.random() * 0.25D);
  }
  
  protected void func_70088_a() {
    super.func_70088_a();
    EyeAndKoboldColor eyeAndKoboldColor = EyeAndKoboldColor.values()[func_70681_au().nextInt((EyeAndKoboldColor.values()).length)];
    this.m.func_187214_a(K, new BlockPos(eyeAndKoboldColor.getMainColor()));
    this.m.func_187214_a(N, aJ.name());
    this.m.func_187214_a(aL, Optional.absent());
    this.m.func_187214_a(aE, Float.valueOf(0.0F));
    this.m.func_187214_a(T, ba.values()[func_70681_au().nextInt((ba.values()).length)].toString());
    this.m.func_187214_a(aC, Boolean.valueOf(false));
    this.m.func_187214_a(aZ, Boolean.valueOf(false));
    this.m.func_187214_a(aU, "null");
    this.m.func_187214_a(ak, Boolean.valueOf(false));
    this.m.func_187214_a(at, Boolean.valueOf(false));
  }
  
  protected void func_184651_r() {
    this.o = new df((EntityLiving)this, (Class)EntityPlayer.class, 3.0F, 1.0F);
    this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
    this.field_70714_bg.func_75776_a(2, (EntityAIBase)new EntityAITempt(this, 0.4D, false, new HashSet<>(I)));
    this.field_70714_bg.func_75776_a(3, new hz((EntityLiving)this));
    this.field_70714_bg.func_75776_a(5, (EntityAIBase)this.o);
  }
  
  protected float func_175134_bD() {
    return 0.45F;
  }
  
  protected void func_110147_ax() {
    super.func_110147_ax();
    func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(af);
    func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.5D);
    func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(30.0D);
  }
  
  public boolean func_70104_M() {
    return true;
  }
  
  protected boolean func_184645_a(EntityPlayer paramEntityPlayer, EnumHand paramEnumHand) {
    try {
      if (ae() != null)
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    ItemStack itemStack1 = paramEntityPlayer.func_184586_b(EnumHand.MAIN_HAND);
    if (!itemStack1.func_77973_b().equals(Items.field_151057_cb))
      itemStack1 = paramEntityPlayer.func_184586_b(EnumHand.OFF_HAND); 
    try {
      if (itemStack1.func_77973_b().equals(Items.field_151057_cb))
        try {
          if (paramEntityPlayer.getPersistentID().toString().equals(this.m.func_187225_a(v))) {
            this.m.func_187227_b(T, itemStack1.func_82833_r());
            itemStack1.func_190918_g(1);
            return true;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (((Boolean)this.m.func_187225_a(aC)).booleanValue())
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (y() == fp.SLEEP)
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    ItemStack itemStack2 = paramEntityPlayer.func_184586_b(EnumHand.MAIN_HAND);
    if (itemStack2.func_77973_b() != hy.b)
      itemStack2 = paramEntityPlayer.func_184586_b(EnumHand.OFF_HAND); 
    try {
      if (!J())
        try {
          if (itemStack2.func_77973_b() == hy.b) {
            try {
              if (!this.field_70170_p.field_72995_K)
                return true; 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
            Optional optional = (Optional)this.m.func_187225_a(aL);
            try {
              if (!optional.isPresent())
                return true; 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
            try {
              if (!aY.isEmpty())
                return true; 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
            m((UUID)optional.get());
            return true;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (J())
        try {
          if (itemStack2.func_77973_b() == hy.b)
            try {
              if (((String)this.m.func_187225_a(v)).equals(paramEntityPlayer.getPersistentID().toString())) {
                paramEntityPlayer.openGui(Main.instance, 1, this.field_70170_p, func_180425_c().func_177958_n(), func_180425_c().func_177956_o(), func_180425_c().func_177952_p());
                return true;
              } 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            }  
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (this.field_70170_p.field_72995_K) {
        try {
          if (J())
            try {
              if (((String)this.m.func_187225_a(v)).equals(paramEntityPlayer.getPersistentID().toString()))
                a(c.GIRLS_KOBOLD_MASTER); 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            }  
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
        b(paramEntityPlayer);
      } else {
        e(paramEntityPlayer.getPersistentID());
        func_70661_as().func_75499_g();
        b((float)(Math.atan2(this.field_70161_v - paramEntityPlayer.field_70161_v, this.field_70165_t - paramEntityPlayer.field_70165_t) * 57.29577951308232D + 90.0D));
        c(new Vec3d(this.field_70165_t, Math.floor(this.field_70163_u), this.field_70161_v));
        this.m.func_187227_b(G, Boolean.valueOf(true));
        b(fp.NULL);
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    return true;
  }
  
  @SideOnly(Side.CLIENT)
  void m(UUID paramUUID) {
    Minecraft.func_71410_x().func_147108_a(new g7(paramUUID));
  }
  
  @SideOnly(Side.CLIENT)
  public boolean b(EntityPlayer paramEntityPlayer) {
    try {
      if (J())
        try {
          if (paramEntityPlayer.getPersistentID().toString().equals(this.m.func_187225_a(v))) {
            Minecraft.func_71410_x().func_147108_a(new m(this, paramEntityPlayer, new String[] { "anal", "oral", "mating" }, null, false));
            return true;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (func_70660_b(co.b) != null) {
        Minecraft.func_71410_x().func_147108_a(new m(this, paramEntityPlayer, new String[] { "anal", "oral" }, null, false));
        return true;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    Minecraft.func_71410_x().func_147108_a(new m(this, paramEntityPlayer, new String[] { "anal", "oral" }, new ItemStack[] { new ItemStack(Items.field_151043_k, 3), new ItemStack(Items.field_151035_b) }false));
    return true;
  }
  
  @SideOnly(Side.CLIENT)
  public void ac() {
    try {
      if (this.az) {
        this.az = false;
        return;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    e((UUID)null);
    a("shouldbeattargetpos", "false");
  }
  
  public void r() {
    this.Q = false;
    super.r();
  }
  
  protected void a(boolean paramBoolean, UUID paramUUID) {
    a(paramBoolean, true, paramUUID);
    d3.a(false);
  }
  
  public void a(String paramString, UUID paramUUID) {
    try {
      this.az = true;
      if ("oral".equals(paramString)) {
        a("animationFollowUp", fp.STARTBLOWJOB.toString());
        a(true, paramUUID);
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if ("anal".equals(paramString)) {
        a("animationFollowUp", fp.KOBOLD_ANAL_START.toString());
        a(true, paramUUID);
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if ("mating".equals(paramString)) {
        a("animationFollowUp", fp.MATING_PRESS_START.toString());
        a(true, paramUUID);
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
  }
  
  public void b() {
    this.a2 = true;
    this.m.func_187227_b(G, Boolean.valueOf(false));
  }
  
  protected void a() {
    dj.c();
  }
  
  boolean g() {
    try {
      if (!this.a2)
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    this.aD++;
    this.field_70145_X = false;
    func_189654_d(false);
    if (this.aD > 40) {
      this.a2 = false;
      this.aD = 0;
      EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(ae());
      b(entityPlayer.field_70177_z + 180.0F);
      this.m.func_187227_b(G, Boolean.valueOf(true));
      entityPlayer.field_70145_X = true;
      entityPlayer.func_189654_d(true);
      this.field_70145_X = true;
      func_189654_d(true);
      func_70661_as().func_75499_g();
      U();
      return true;
    } 
    this.field_70177_z = I().floatValue();
    func_189654_d(false);
    Vec3d vec3d = b6.a(func_174791_d(), o(), 40 - this.aD);
    func_70107_b(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    b(fp.NULL);
    Optional optional = (Optional)this.m.func_187225_a(aL);
    try {
      if (!optional.isPresent())
        return true; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    Collection<bs> collection = ax.p((UUID)optional.get());
    try {
      if (collection == null)
        return true; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    for (bs bs : collection)
      bs.c(this); 
    return true;
  }
  
  void o(UUID paramUUID) {
    try {
      if (this.V == -1)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (++this.V < 132)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      this.V = -1;
      if (y() != fp.MATING_PRESS_CUM)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    UUID uUID = ae();
    try {
      if (uUID == null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
    try {
      if (entityPlayer == null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    EyeAndKoboldColor eyeAndKoboldColor = ax.l(paramUUID);
    ItemStack itemStack = new ItemStack(c7.a, 1, eyeAndKoboldColor.getWoolMeta());
    NBTTagCompound nBTTagCompound = itemStack.func_77978_p();
    if (nBTTagCompound == null)
      nBTTagCompound = new NBTTagCompound(); 
    nBTTagCompound.func_74778_a("tribeID", paramUUID.toString());
    nBTTagCompound.func_74778_a("tribeColor", eyeAndKoboldColor.toString());
    itemStack.func_77982_d(nBTTagCompound);
    entityPlayer.field_71071_by.func_70441_a(itemStack);
  }
  
  public void func_70619_bc() {
    super.func_70619_bc();
    this.ax = false;
    Optional optional = (Optional)this.m.func_187225_a(aL);
    if (optional.isPresent()) {
      o((UUID)optional.get());
      ax.k((UUID)optional.get());
      EntityPlayer entityPlayer = z();
      try {
        if (entityPlayer != null)
          ax.a((UUID)optional.get(), entityPlayer.getPersistentID()); 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
    } 
    try {
      if (g())
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (ae() != null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (!((Boolean)this.m.func_187225_a(aC)).booleanValue()) {
        try {
          if (func_110143_aJ() != func_110138_aP())
            try {
              if (++this.a5 >= 100) {
                func_70606_j(func_110143_aJ() + 2.0F);
                this.a5 = 0;
                ge.b.sendToAllTracking(new en(f(), EnumParticleTypes.HEART.func_179346_b()), (Entity)this);
              } 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            }  
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
      } else {
        this.a5 = 0;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (!((Boolean)this.m.func_187225_a(G)).booleanValue())
        func_189654_d(false); 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (!optional.isPresent())
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      this.aP--;
      if (y() == fp.ATTACK) {
        try {
          func_70661_as().func_75499_g();
          this.field_70177_z = I().floatValue();
          this.field_70759_as = I().floatValue();
          this.U++;
          if (22 == this.U)
            u(); 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
        if (32 == this.U) {
          HashSet<EntityLivingBase> hashSet1 = ax.e((UUID)optional.get());
          HashSet<EntityLivingBase> hashSet2 = new HashSet();
          for (EntityLivingBase entityLivingBase : hashSet1) {
            try {
              if (entityLivingBase.func_70032_d((Entity)this) > 2.0F)
                continue; 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
            try {
              entityLivingBase.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), 5.0F);
              if (entityLivingBase.field_70128_L)
                hashSet2.add(entityLivingBase); 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
          } 
          for (EntityLivingBase entityLivingBase : hashSet2)
            ax.b((UUID)optional.get(), entityLivingBase); 
        } 
        try {
          if (84 <= this.U) {
            b(fp.NULL);
            this.m.func_187227_b(G, Boolean.valueOf(false));
            this.U = 0;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
        return;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    this.m.func_187227_b(aC, Boolean.valueOf(c((UUID)optional.get(), false)));
    this.m.func_187227_b(aZ, Boolean.valueOf(ax.e((UUID)optional.get(), this)));
    this.m.func_187227_b(ak, Boolean.valueOf(ax.c((UUID)optional.get())));
    d();
    h();
    this.o.a = o();
  }
  
  public void func_70071_h_() {
    super.func_70071_h_();
    t();
    v();
    q();
    w();
    m();
  }
  
  void w() {
    try {
      if (!this.field_70170_p.field_72995_K)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (this.field_70170_p.func_82737_E() - 300L < aV)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (!J())
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (y() != fp.NULL)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (!"".equals(this.m.func_187225_a(h)))
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (((Boolean)this.m.func_187225_a(ak)).booleanValue())
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    String str = (String)this.m.func_187225_a(v);
    EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 10.0D);
    try {
      if (entityPlayer == null) {
        this.S = Float.MAX_VALUE;
        return;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (!entityPlayer.getPersistentID().toString().equals(str))
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    float f = func_70032_d((Entity)entityPlayer);
    try {
      if (f < 2.0F)
        try {
          if (this.S > 2.0F) {
            b(c.a(c.GIRLS_KOBOLD_HEYMASTER));
            a("Hey master!");
            aV = this.field_70170_p.func_82737_E();
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    this.S = f;
  }
  
  void q() {
    try {
      if (!this.field_70170_p.field_72995_K)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (y() == fp.SLEEP)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (!((Boolean)this.m.func_187225_a(ak)).booleanValue())
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (!J())
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(UUID.fromString((String)this.m.func_187225_a(v)));
    try {
      if (entityPlayer == null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    b(entityPlayer);
  }
  
  void t() {
    try {
      if (((Boolean)this.m.func_187225_a(aC)).booleanValue())
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (J())
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    Optional optional = (Optional)this.m.func_187225_a(aL);
    try {
      if (!optional.isPresent())
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    for (EntityPlayer entityPlayer : this.field_70170_p.field_73010_i) {
      double d1 = entityPlayer.func_174791_d().func_72438_d(func_174791_d());
      double d2 = d1;
      if (!this.field_70170_p.field_72995_K)
        for (ff ff1 : ax.n((UUID)optional.get())) {
          double d = entityPlayer.func_174791_d().func_72438_d(ff1.func_174791_d());
          if (d < d2)
            d2 = d; 
        }  
      try {
        if (d2 > 10.0D)
          continue; 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      try {
        if (entityPlayer.func_184586_b(EnumHand.MAIN_HAND).func_77973_b() != hy.b)
          try {
            if (entityPlayer.func_184586_b(EnumHand.OFF_HAND).func_77973_b() != hy.b)
              return; 
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          }  
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      PathNavigate pathNavigate = func_70661_as();
      try {
        pathNavigate.func_75499_g();
        if (this.field_70170_p.field_72995_K) {
          b(entityPlayer);
        } else if (d1 > 2.0D) {
          BlockPos blockPos = c(entityPlayer.func_180425_c());
          pathNavigate.func_75492_a(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p(), 0.3499999940395355D);
        } 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      return;
    } 
  }
  
  protected void U() {
    // Byte code:
    //   0: aload_0
    //   1: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   4: getstatic com/trolmastercard/sexmod/em.h : Lnet/minecraft/network/datasync/DataParameter;
    //   7: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   10: checkcast java/lang/String
    //   13: astore_1
    //   14: aload_0
    //   15: getstatic com/trolmastercard/sexmod/co.b : Lnet/minecraft/potion/Potion;
    //   18: invokevirtual func_70660_b : (Lnet/minecraft/potion/Potion;)Lnet/minecraft/potion/PotionEffect;
    //   21: ifnull -> 32
    //   24: iconst_1
    //   25: goto -> 33
    //   28: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   31: athrow
    //   32: iconst_0
    //   33: istore_2
    //   34: iconst_0
    //   35: istore_3
    //   36: aload_0
    //   37: invokevirtual J : ()Z
    //   40: ifeq -> 67
    //   43: aload_0
    //   44: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   47: getstatic com/trolmastercard/sexmod/ff.v : Lnet/minecraft/network/datasync/DataParameter;
    //   50: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   53: checkcast java/lang/String
    //   56: aload_0
    //   57: invokevirtual ae : ()Ljava/util/UUID;
    //   60: invokevirtual toString : ()Ljava/lang/String;
    //   63: invokevirtual equals : (Ljava/lang/Object;)Z
    //   66: istore_3
    //   67: iload_2
    //   68: ifne -> 90
    //   71: iload_3
    //   72: ifne -> 90
    //   75: goto -> 82
    //   78: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   81: athrow
    //   82: iconst_1
    //   83: goto -> 91
    //   86: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   89: athrow
    //   90: iconst_0
    //   91: istore #4
    //   93: aload_1
    //   94: getstatic com/trolmastercard/sexmod/fp.STARTBLOWJOB : Lcom/trolmastercard/sexmod/fp;
    //   97: invokevirtual toString : ()Ljava/lang/String;
    //   100: invokevirtual equals : (Ljava/lang/Object;)Z
    //   103: ifeq -> 156
    //   106: iload #4
    //   108: ifeq -> 135
    //   111: goto -> 118
    //   114: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   117: athrow
    //   118: aload_0
    //   119: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   122: getstatic com/trolmastercard/sexmod/fp.PAYMENT : Lcom/trolmastercard/sexmod/fp;
    //   125: if_acmpne -> 149
    //   128: goto -> 135
    //   131: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   134: athrow
    //   135: aload_0
    //   136: getstatic com/trolmastercard/sexmod/fp.STARTBLOWJOB : Lcom/trolmastercard/sexmod/fp;
    //   139: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   142: goto -> 156
    //   145: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   148: athrow
    //   149: aload_0
    //   150: getstatic com/trolmastercard/sexmod/fp.PAYMENT : Lcom/trolmastercard/sexmod/fp;
    //   153: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   156: aload_1
    //   157: getstatic com/trolmastercard/sexmod/fp.KOBOLD_ANAL_START : Lcom/trolmastercard/sexmod/fp;
    //   160: invokevirtual toString : ()Ljava/lang/String;
    //   163: invokevirtual equals : (Ljava/lang/Object;)Z
    //   166: ifeq -> 219
    //   169: iload #4
    //   171: ifeq -> 198
    //   174: goto -> 181
    //   177: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   180: athrow
    //   181: aload_0
    //   182: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   185: getstatic com/trolmastercard/sexmod/fp.PAYMENT : Lcom/trolmastercard/sexmod/fp;
    //   188: if_acmpne -> 212
    //   191: goto -> 198
    //   194: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   197: athrow
    //   198: aload_0
    //   199: getstatic com/trolmastercard/sexmod/fp.KOBOLD_ANAL_START : Lcom/trolmastercard/sexmod/fp;
    //   202: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   205: goto -> 219
    //   208: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   211: athrow
    //   212: aload_0
    //   213: getstatic com/trolmastercard/sexmod/fp.PAYMENT : Lcom/trolmastercard/sexmod/fp;
    //   216: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   219: aload_1
    //   220: getstatic com/trolmastercard/sexmod/fp.MATING_PRESS_START : Lcom/trolmastercard/sexmod/fp;
    //   223: invokevirtual toString : ()Ljava/lang/String;
    //   226: invokevirtual equals : (Ljava/lang/Object;)Z
    //   229: ifeq -> 246
    //   232: aload_0
    //   233: getstatic com/trolmastercard/sexmod/fp.MATING_PRESS_START : Lcom/trolmastercard/sexmod/fp;
    //   236: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   239: goto -> 246
    //   242: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   245: athrow
    //   246: return
    // Exception table:
    //   from	to	target	type
    //   14	28	28	java/lang/IllegalArgumentException
    //   67	75	78	java/lang/IllegalArgumentException
    //   71	86	86	java/lang/IllegalArgumentException
    //   93	111	114	java/lang/IllegalArgumentException
    //   106	128	131	java/lang/IllegalArgumentException
    //   118	145	145	java/lang/IllegalArgumentException
    //   156	174	177	java/lang/IllegalArgumentException
    //   169	191	194	java/lang/IllegalArgumentException
    //   181	208	208	java/lang/IllegalArgumentException
    //   219	239	242	java/lang/IllegalArgumentException
  }
  
  void v() {
    try {
      if (!this.field_70170_p.field_72995_K)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    UUID uUID = ae();
    try {
      if (uUID == null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (!((Boolean)this.m.func_187225_a(G)).booleanValue())
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (y() != fp.NULL)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
    try {
      if (entityPlayer == null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    b(entityPlayer);
  }
  
  void b(EntityPlayer paramEntityPlayer) {
    ei ei = ei.d(paramEntityPlayer.getPersistentID());
    try {
    
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    Vec3d vec3d1 = new Vec3d(paramEntityPlayer.field_70165_t, paramEntityPlayer.field_70163_u + ((ei == null) ? paramEntityPlayer.eyeHeight : ei.func_70047_e()), paramEntityPlayer.field_70161_v);
    Vec3d vec3d2 = new Vec3d(this.field_70165_t, this.field_70163_u + func_70047_e(), this.field_70161_v);
    double d1 = vec3d2.func_72438_d(vec3d1);
    double d2 = vec3d1.field_72448_b - vec3d2.field_72448_b;
    this.field_70125_A = (float)-(Math.sin(d2 / d1) * 57.29577951308232D);
  }
  
  void u() {}
  
  boolean o() {
    try {
      if (y() != fp.NULL)
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (Math.abs(this.field_70159_w) + Math.abs(this.field_70179_y) > 0.01D)
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (a())
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    return true;
  }
  
  void d() {
    Optional optional = (Optional)this.m.func_187225_a(aL);
    try {
      if (!optional.isPresent())
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    UUID uUID = (UUID)optional.get();
    try {
      if (!((Boolean)this.m.func_187225_a(aC)).booleanValue())
        try {
          if (ax.c(uUID)) {
            try {
              if (!J())
                return; 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
            EntityPlayer entityPlayer = z();
            try {
              if (entityPlayer == null)
                return; 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
            for (bs bs : ax.p(uUID)) {
              try {
                if (bs.b(this)) {
                  bs.c(this);
                  b(fp.NULL);
                  this.m.func_187227_b(G, Boolean.valueOf(false));
                } 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
            } 
            this.field_70145_X = false;
            func_189654_d(false);
            PathNavigate pathNavigate = func_70661_as();
            double d = func_174791_d().func_72438_d(entityPlayer.func_174791_d());
            try {
              if (d > 2.0D)
                try {
                  pathNavigate.func_75497_a((Entity)entityPlayer, a(entityPlayer, d));
                  k();
                  if (d > 15.0D)
                    c(entityPlayer); 
                } catch (IllegalArgumentException illegalArgumentException) {
                  throw a(null);
                }  
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
            return;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (ax.e(uUID, this)) {
        b(uUID);
      } else {
        n(uUID);
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
  }
  
  protected double a(EntityPlayer paramEntityPlayer, double paramDouble) {
    double d1;
    if (paramEntityPlayer.func_70051_ag()) {
      d1 = 0.7D;
    } else {
      d1 = 0.35D;
    } 
    double d2 = Math.floor(paramDouble / 5.0D) * 0.3D;
    d1 += d2;
    if (func_70090_H())
      d1 *= 60.0D; 
    return d1;
  }
  
  void s(UUID paramUUID) {
    BlockPos blockPos = ax.m(paramUUID);
    try {
      if (blockPos == null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (this.aX != null)
        this.field_70170_p.func_175656_a(blockPos, this.aX); 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (this.R != null)
        this.field_70170_p.func_175656_a(blockPos.func_177982_a(0, -1, 0), this.R); 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
  }
  
  void b(UUID paramUUID) {
    try {
      if (d(paramUUID))
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (!J())
        try {
          if (ax.g(paramUUID)) {
            func_70661_as().func_75499_g();
            this.aM = null;
            return;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    fm fm1 = ax.i(paramUUID);
    fm fm2 = p();
    try {
      if (fm1 != fm2)
        try {
          ax.a(paramUUID, fm2);
          switch (b.a[fm2.ordinal()]) {
            case 1:
              p(paramUUID);
              ax.b(paramUUID, (BlockPos)null);
              h("okay resting time owo");
              break;
            case 2:
              s(paramUUID);
              q(paramUUID);
              break;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      switch (b.a[fm2.ordinal()]) {
        case 2:
          this.aF = null;
          c(paramUUID);
          break;
        case 1:
          l(paramUUID);
          break;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
  }
  
  void p(UUID paramUUID) {
    Collection<bs> collection = ax.p(paramUUID);
    try {
      if (collection == null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    for (bs bs : collection)
      bs.a(); 
  }
  
  void q(UUID paramUUID) {
    try {
      if (!J())
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    List<ff> list = ax.n(paramUUID);
    for (ff ff1 : list) {
      try {
        ax.b(ff1);
        if (ff1.ae() != null)
          continue; 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      ff1.field_70145_X = false;
      ff1.func_189654_d(false);
      ff1.func_184212_Q().func_187227_b(G, Boolean.valueOf(false));
      ff1.b(fp.NULL);
    } 
  }
  
  void l(UUID paramUUID) {
    Collection<bs> collection = ax.p(paramUUID);
    if (collection != null)
      for (bs bs : collection)
        bs.c(this);  
    try {
      if (J()) {
        i(paramUUID);
      } else {
        a(paramUUID);
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
  }
  
  void i(UUID paramUUID) {
    BlockPos[] arrayOfBlockPos = ax.a(this);
    if (arrayOfBlockPos != null) {
      Vec3d vec3d1 = new Vec3d((arrayOfBlockPos[0].func_177958_n() + 0.5F), arrayOfBlockPos[0].func_177956_o() + 0.5625D, (arrayOfBlockPos[0].func_177952_p() + 0.5F));
      Vec3d vec3d2 = new Vec3d((arrayOfBlockPos[1].func_177958_n() + 0.5F), arrayOfBlockPos[1].func_177956_o() + 0.5625D, (arrayOfBlockPos[1].func_177952_p() + 0.5F));
      try {
      
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      boolean bool = ((vec3d1.func_178788_d(vec3d2)).field_72450_a == 0.0D) ? true : false;
      Vec3d vec3d3 = b6.a(vec3d1, vec3d2, 0.5D);
      try {
        this.m.func_187227_b(G, Boolean.valueOf(true));
        c(vec3d3);
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      b(bool ? 0.0F : 90.0F);
      this.field_70145_X = true;
      func_189654_d(true);
      return;
    } 
    HashSet<BlockPos> hashSet = ax.j(paramUUID);
    BlockPos blockPos = null;
    try {
      if (hashSet == null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    for (BlockPos blockPos1 : hashSet) {
      IBlockState iBlockState = this.field_70170_p.func_180495_p(blockPos1);
      boolean bool = false;
      UnmodifiableIterator<Map.Entry> unmodifiableIterator = iBlockState.func_177228_b().entrySet().iterator();
      while (unmodifiableIterator.hasNext()) {
        Map.Entry entry = unmodifiableIterator.next();
        if (entry.getKey() instanceof net.minecraft.block.properties.PropertyBool) {
          bool = Boolean.valueOf(((Boolean)entry.getValue()).booleanValue()).booleanValue();
          break;
        } 
      } 
      try {
        if (bool)
          continue; 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      try {
        if (ax.a(blockPos1))
          continue; 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      if (blockPos == null) {
        blockPos = blockPos1;
        continue;
      } 
      if (func_174818_b(blockPos) > func_174818_b(blockPos1))
        blockPos = blockPos1; 
    } 
    try {
      if (blockPos == null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (blockPos.func_185332_f((int)this.field_70165_t, (int)this.field_70163_u, (int)this.field_70161_v) > 2.0D) {
        try {
          if (Math.abs(blockPos.func_177973_b((Vec3i)func_180425_c()).func_177956_o()) > 4) {
            b(blockPos.func_177982_a(0, 1, 0));
          } else {
            BlockPos blockPos1 = c(blockPos);
            try {
              func_70661_as().func_75492_a(blockPos1.func_177958_n(), blockPos1.func_177956_o(), blockPos1.func_177952_p(), 0.3499999940395355D);
              if (func_70661_as().func_75505_d() == null)
                b(blockPos.func_177982_a(0, 1, 0)); 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
        return;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    ax.a(this, blockPos);
    b(fp.SLEEP);
  }
  
  void a(UUID paramUUID) {
    BlockPos blockPos = ax.m(paramUUID);
    try {
      if (blockPos == null && ax.e(paramUUID, this)) {
        BlockPos blockPos1 = func_180425_c().func_177982_a(1, 0, 0);
        this.R = this.field_70170_p.func_180495_p(blockPos1.func_177982_a(0, -1, 0));
        this.aX = this.field_70170_p.func_180495_p(blockPos1);
        this.field_70170_p.func_175656_a(blockPos1.func_177982_a(0, -1, 0), Blocks.field_150424_aL.func_176223_P());
        this.field_70170_p.func_175656_a(blockPos1, dw.a.func_176223_P());
        ax.b(paramUUID, blockPos1);
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (blockPos == null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (this.aF == null) {
        try {
        
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
        try {
        
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
        this.aF = blockPos.func_177982_a((func_70681_au().nextBoolean() ? 1 : -1) * (func_70681_au().nextInt(2) + 1), 0, (func_70681_au().nextBoolean() ? 1 : -1) * (func_70681_au().nextInt(2) + 1));
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    func_70661_as().func_75492_a(this.aF.func_177958_n(), this.aF.func_177956_o(), this.aF.func_177952_p(), 0.3499999940395355D);
    k();
  }
  
  void c(UUID paramUUID) {
    try {
      if (J()) {
        ax.b(paramUUID, (BlockPos)null);
        g(paramUUID);
        return;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    Collection<bs> collection = ax.p(paramUUID);
    try {
      if (collection == null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (this.ao) {
        this.aM = null;
        b(paramUUID, collection);
      } else {
        a(paramUUID, collection);
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
  }
  
  void b(UUID paramUUID, Collection<bs> paramCollection) {
    try {
      if (paramCollection.isEmpty()) {
        this.ao = false;
        r(paramUUID);
        h("Lets go somewhere else");
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
  }
  
  void a(UUID paramUUID, Collection<bs> paramCollection) {
    // Byte code:
    //   0: aload_1
    //   1: invokestatic m : (Ljava/util/UUID;)Lnet/minecraft/util/math/BlockPos;
    //   4: astore_3
    //   5: aload_3
    //   6: ifnonnull -> 19
    //   9: aload_0
    //   10: aload_1
    //   11: invokevirtual r : (Ljava/util/UUID;)V
    //   14: return
    //   15: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   18: athrow
    //   19: aload_0
    //   20: getfield field_70173_aa : I
    //   23: bipush #40
    //   25: irem
    //   26: ifne -> 75
    //   29: aload_0
    //   30: getfield aS : Lnet/minecraft/util/math/Vec3d;
    //   33: aload_0
    //   34: invokevirtual func_174791_d : ()Lnet/minecraft/util/math/Vec3d;
    //   37: invokevirtual equals : (Ljava/lang/Object;)Z
    //   40: ifeq -> 67
    //   43: goto -> 50
    //   46: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   49: athrow
    //   50: aload_0
    //   51: aload_1
    //   52: invokevirtual r : (Ljava/util/UUID;)V
    //   55: aload_0
    //   56: aconst_null
    //   57: putfield aM : Lnet/minecraft/util/math/BlockPos;
    //   60: goto -> 67
    //   63: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   66: athrow
    //   67: aload_0
    //   68: aload_0
    //   69: invokevirtual func_174791_d : ()Lnet/minecraft/util/math/Vec3d;
    //   72: putfield aS : Lnet/minecraft/util/math/Vec3d;
    //   75: aload_0
    //   76: getfield aM : Lnet/minecraft/util/math/BlockPos;
    //   79: ifnull -> 118
    //   82: aload_0
    //   83: getfield aM : Lnet/minecraft/util/math/BlockPos;
    //   86: aload_0
    //   87: getfield field_70165_t : D
    //   90: d2i
    //   91: aload_0
    //   92: getfield field_70163_u : D
    //   95: d2i
    //   96: aload_0
    //   97: getfield field_70161_v : D
    //   100: d2i
    //   101: invokevirtual func_185332_f : (III)D
    //   104: ldc2_w 4.0
    //   107: dcmpg
    //   108: ifge -> 134
    //   111: goto -> 118
    //   114: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   117: athrow
    //   118: aload_0
    //   119: aload_0
    //   120: aload_1
    //   121: invokevirtual t : (Ljava/util/UUID;)Lnet/minecraft/util/math/BlockPos;
    //   124: putfield aM : Lnet/minecraft/util/math/BlockPos;
    //   127: goto -> 134
    //   130: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   133: athrow
    //   134: aload_0
    //   135: invokevirtual func_70661_as : ()Lnet/minecraft/pathfinding/PathNavigate;
    //   138: aload_0
    //   139: getfield aM : Lnet/minecraft/util/math/BlockPos;
    //   142: invokevirtual func_177958_n : ()I
    //   145: i2d
    //   146: aload_0
    //   147: getfield aM : Lnet/minecraft/util/math/BlockPos;
    //   150: invokevirtual func_177956_o : ()I
    //   153: i2d
    //   154: aload_0
    //   155: getfield aM : Lnet/minecraft/util/math/BlockPos;
    //   158: invokevirtual func_177952_p : ()I
    //   161: i2d
    //   162: ldc2_w 0.3499999940395355
    //   165: invokevirtual func_75492_a : (DDDD)Z
    //   168: pop
    //   169: aload_0
    //   170: invokevirtual k : ()V
    //   173: aload_0
    //   174: invokevirtual func_180425_c : ()Lnet/minecraft/util/math/BlockPos;
    //   177: aload_3
    //   178: invokevirtual func_177951_i : (Lnet/minecraft/util/math/Vec3i;)D
    //   181: invokestatic sqrt : (D)D
    //   184: ldc2_w 5.0
    //   187: dcmpl
    //   188: ifle -> 196
    //   191: return
    //   192: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   195: athrow
    //   196: aload_0
    //   197: iconst_1
    //   198: putfield ao : Z
    //   201: aload_0
    //   202: ldc 'Time to work bitches!'
    //   204: invokevirtual h : (Ljava/lang/String;)V
    //   207: aload_1
    //   208: invokestatic h : (Ljava/util/UUID;)I
    //   211: istore #4
    //   213: iconst_1
    //   214: istore #5
    //   216: iload #5
    //   218: iload #4
    //   220: if_icmpge -> 239
    //   223: aload_0
    //   224: aload_1
    //   225: aload_2
    //   226: invokevirtual c : (Ljava/util/UUID;Ljava/util/Collection;)V
    //   229: iinc #5, 1
    //   232: goto -> 216
    //   235: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   238: athrow
    //   239: aload_1
    //   240: aconst_null
    //   241: invokestatic b : (Ljava/util/UUID;Lnet/minecraft/util/math/BlockPos;)V
    //   244: return
    // Exception table:
    //   from	to	target	type
    //   5	15	15	java/lang/IllegalArgumentException
    //   19	43	46	java/lang/IllegalArgumentException
    //   29	60	63	java/lang/IllegalArgumentException
    //   75	111	114	java/lang/IllegalArgumentException
    //   82	127	130	java/lang/IllegalArgumentException
    //   134	192	192	java/lang/IllegalArgumentException
    //   216	235	235	java/lang/IllegalArgumentException
  }
  
  protected void c(EntityPlayer paramEntityPlayer) {
    BlockPos blockPos;
    byte b = 0;
    do {
      blockPos = paramEntityPlayer.func_180425_c().func_177982_a(r.f.nextInt(10), 0, r.f.nextInt(10));
    } while (++b < 20 && !func_184595_k(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p()));
    try {
      if (b == 20)
        func_70107_b(paramEntityPlayer.field_70165_t, paramEntityPlayer.field_70163_u, paramEntityPlayer.field_70161_v); 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    this.field_70159_w = 0.0D;
    this.field_70181_x = 0.0D;
    this.field_70179_y = 0.0D;
  }
  
  BlockPos t(UUID paramUUID) {
    BlockPos blockPos = ax.m(paramUUID);
    try {
      if (blockPos == null)
        return BlockPos.field_177992_a; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    return c(blockPos);
  }
  
  BlockPos c(BlockPos paramBlockPos) {
    BlockPos blockPos1 = func_180425_c();
    BlockPos blockPos2 = paramBlockPos.func_177973_b((Vec3i)blockPos1);
    try {
      if (Math.abs(blockPos2.func_177958_n()) + Math.abs(blockPos2.func_177952_p()) < 20)
        return paramBlockPos; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    double d1 = Math.min(Math.abs(blockPos2.func_177958_n()), Math.abs(blockPos2.func_177952_p()));
    double d2 = Math.max(Math.abs(blockPos2.func_177958_n()), Math.abs(blockPos2.func_177952_p()));
    double d3 = d1 / (d2 + d1);
    try {
    
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
    
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    int i = (int)((((blockPos2.func_177958_n() > 0) ? 1 : -1) * 20) * ((d1 == Math.abs(blockPos2.func_177958_n())) ? d3 : (1.0D - d3)));
    try {
    
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
    
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    int j = (int)((((blockPos2.func_177952_p() > 0) ? 1 : -1) * 20) * ((d1 == Math.abs(blockPos2.func_177952_p())) ? d3 : (1.0D - d3)));
    null = func_180425_c().func_177982_a(i, 0, j);
    return new BlockPos(null.func_177958_n(), cj.a(this.field_70170_p, null.func_177958_n(), null.func_177952_p()) + 1, null.func_177952_p());
  }
  
  void r(UUID paramUUID) {
    BlockPos blockPos;
    byte b = 0;
    while (true) {
      b++;
      blockPos = func_180425_c();
      try {
      
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      blockPos = blockPos.func_177982_a((50 + func_70681_au().nextInt(50)) * (func_70681_au().nextBoolean() ? 1 : -1), 0, (50 + func_70681_au().nextInt(50)) * (func_70681_au().nextBoolean() ? 1 : -1));
      blockPos = new BlockPos(blockPos.func_177958_n(), cj.a(this.field_70170_p, blockPos.func_177958_n(), blockPos.func_177952_p()), blockPos.func_177952_p());
      try {
        if (blockPos.func_177956_o() > 0) {
          try {
            if (!func_70661_as().func_188555_b(blockPos))
              continue; 
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          } 
          break;
        } 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      continue;
      if (b >= 100)
        break; 
    } 
    ax.b(paramUUID, blockPos);
  }
  
  void c(UUID paramUUID, Collection<bs> paramCollection) {
    List<BlockPos> list = a(func_180425_c(), BlockLog.class, 30, 4, (HashSet<Biome>)null);
    BlockPos blockPos = null;
    for (BlockPos blockPos1 : list) {
      Block block = this.field_70170_p.func_180495_p(blockPos1.func_177977_b()).func_177230_c();
      if (!(block instanceof BlockLog)) {
        try {
          if (block == Blocks.field_150350_a)
            continue; 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
        boolean bool = false;
        for (bs bs : paramCollection) {
          if (bs.c(blockPos1)) {
            bool = true;
            break;
          } 
        } 
        if (!bool) {
          blockPos = blockPos1;
          break;
        } 
      } 
    } 
    try {
      if (blockPos == null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    bs.a(this.field_70170_p, blockPos, paramUUID);
    h("Someone, go fall this tree!");
  }
  
  fm p() {
    long l = this.field_70170_p.func_72820_D();
    try {
      if (l < 12000L)
        return fm.ACTIVE; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    return fm.REST;
  }
  
  boolean d(UUID paramUUID) {
    return c(paramUUID, true);
  }
  
  boolean c(UUID paramUUID, boolean paramBoolean) {
    EntityLivingBase entityLivingBase;
    HashSet<EntityLivingBase> hashSet = ax.e(paramUUID);
    ff ff1 = ax.f(paramUUID);
    try {
      if (ff1 == null)
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    for (ff ff2 : this.field_70170_p.func_72872_a(ff.class, new AxisAlignedBB(ff1.field_70165_t - 30.0D, ff1.field_70163_u - 30.0D, ff1.field_70161_v - 30.0D, ff1.field_70165_t + 30.0D, ff1.field_70163_u + 30.0D, ff1.field_70161_v + 30.0D))) {
      try {
        if (!func_70685_l((Entity)ff2))
          continue; 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      try {
        if (ff2.J())
          try {
            if (J())
              continue; 
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          }  
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      Optional optional = (Optional)ff2.func_184212_Q().func_187225_a(aL);
      try {
        if (!optional.isPresent()) {
          hashSet.add(ff2);
          continue;
        } 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      try {
        if (!((UUID)optional.get()).equals(paramUUID))
          hashSet.add(ff2); 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
    } 
    Entity entity = null;
    ArrayList<EntityLivingBase> arrayList = new ArrayList();
    for (EntityLivingBase entityLivingBase1 : hashSet) {
      try {
        if (entityLivingBase1.field_70128_L) {
          arrayList.add(entityLivingBase1);
          continue;
        } 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      try {
        if (ff1.func_70032_d((Entity)entityLivingBase1) > 30.0F)
          continue; 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      try {
        if (entity == null || func_70032_d(entity) > func_70032_d((Entity)entityLivingBase1))
          entityLivingBase = entityLivingBase1; 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
    } 
    for (EntityLivingBase entityLivingBase1 : arrayList)
      ax.b(paramUUID, entityLivingBase1); 
    try {
      if (entityLivingBase == null)
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (!paramBoolean)
        return true; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (y() != fp.ATTACK) {
        this.m.func_187227_b(G, Boolean.valueOf(false));
        b(fp.NULL);
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    BlockPos blockPos = c(entityLivingBase.func_180425_c());
    try {
      func_70661_as().func_75492_a(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p(), 0.7D);
      k();
      if (func_70032_d((Entity)entityLivingBase) > 1.5F)
        return true; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (this.aP > 0)
        return true; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    float f = (float)(Math.atan2(this.field_70161_v - entityLivingBase.field_70161_v, this.field_70165_t - entityLivingBase.field_70165_t) * 57.29577951308232D + 90.0D);
    b(f);
    b(fp.ATTACK);
    this.aP = 84;
    return true;
  }
  
  void n(UUID paramUUID) {
    try {
      if (d(paramUUID))
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    fm fm = ax.i(paramUUID);
    try {
      switch (b.a[fm.ordinal()]) {
        case 1:
          l(paramUUID);
          break;
        case 2:
          this.aF = null;
          h(paramUUID);
          break;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
  }
  
  void h(UUID paramUUID) {
    // Byte code:
    //   0: aload_1
    //   1: invokestatic m : (Ljava/util/UUID;)Lnet/minecraft/util/math/BlockPos;
    //   4: astore_2
    //   5: aload_2
    //   6: ifnonnull -> 24
    //   9: aload_0
    //   10: aconst_null
    //   11: putfield aM : Lnet/minecraft/util/math/BlockPos;
    //   14: aload_0
    //   15: aload_1
    //   16: invokevirtual g : (Ljava/util/UUID;)V
    //   19: return
    //   20: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   23: athrow
    //   24: aload_1
    //   25: invokestatic f : (Ljava/util/UUID;)Lcom/trolmastercard/sexmod/ff;
    //   28: astore_3
    //   29: aload_1
    //   30: invokestatic g : (Ljava/util/UUID;)Z
    //   33: ifeq -> 53
    //   36: aload_0
    //   37: invokevirtual func_70661_as : ()Lnet/minecraft/pathfinding/PathNavigate;
    //   40: invokevirtual func_75499_g : ()V
    //   43: aload_0
    //   44: aconst_null
    //   45: putfield aM : Lnet/minecraft/util/math/BlockPos;
    //   48: return
    //   49: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   52: athrow
    //   53: aload_3
    //   54: ifnonnull -> 92
    //   57: getstatic java/lang/System.out : Ljava/io/PrintStream;
    //   60: new java/lang/StringBuilder
    //   63: dup
    //   64: invokespecial <init> : ()V
    //   67: ldc 'leader of tribe '
    //   69: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   72: aload_1
    //   73: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   76: ldc ' is null'
    //   78: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   81: invokevirtual toString : ()Ljava/lang/String;
    //   84: invokevirtual println : (Ljava/lang/String;)V
    //   87: return
    //   88: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   91: athrow
    //   92: aload_3
    //   93: aload_0
    //   94: invokevirtual func_70032_d : (Lnet/minecraft/entity/Entity;)F
    //   97: ldc 20.0
    //   99: fcmpl
    //   100: ifle -> 131
    //   103: aload_0
    //   104: aload_3
    //   105: getfield field_70165_t : D
    //   108: aload_3
    //   109: getfield field_70163_u : D
    //   112: aload_3
    //   113: getfield field_70161_v : D
    //   116: invokevirtual func_70107_b : (DDD)V
    //   119: aload_0
    //   120: aconst_null
    //   121: putfield aM : Lnet/minecraft/util/math/BlockPos;
    //   124: goto -> 131
    //   127: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   130: athrow
    //   131: aload_0
    //   132: getfield field_70173_aa : I
    //   135: bipush #40
    //   137: irem
    //   138: ifne -> 186
    //   141: aload_0
    //   142: getfield aS : Lnet/minecraft/util/math/Vec3d;
    //   145: aload_0
    //   146: invokevirtual func_174791_d : ()Lnet/minecraft/util/math/Vec3d;
    //   149: invokevirtual equals : (Ljava/lang/Object;)Z
    //   152: ifeq -> 178
    //   155: goto -> 162
    //   158: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   161: athrow
    //   162: aload_0
    //   163: aload_0
    //   164: aload_1
    //   165: invokevirtual t : (Ljava/util/UUID;)Lnet/minecraft/util/math/BlockPos;
    //   168: putfield aM : Lnet/minecraft/util/math/BlockPos;
    //   171: goto -> 178
    //   174: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   177: athrow
    //   178: aload_0
    //   179: aload_0
    //   180: invokevirtual func_174791_d : ()Lnet/minecraft/util/math/Vec3d;
    //   183: putfield aS : Lnet/minecraft/util/math/Vec3d;
    //   186: aload_0
    //   187: getfield aM : Lnet/minecraft/util/math/BlockPos;
    //   190: ifnull -> 229
    //   193: aload_0
    //   194: getfield aM : Lnet/minecraft/util/math/BlockPos;
    //   197: aload_0
    //   198: getfield field_70165_t : D
    //   201: d2i
    //   202: aload_0
    //   203: getfield field_70163_u : D
    //   206: d2i
    //   207: aload_0
    //   208: getfield field_70161_v : D
    //   211: d2i
    //   212: invokevirtual func_185332_f : (III)D
    //   215: ldc2_w 4.0
    //   218: dcmpg
    //   219: ifge -> 245
    //   222: goto -> 229
    //   225: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   228: athrow
    //   229: aload_0
    //   230: aload_0
    //   231: aload_1
    //   232: invokevirtual t : (Ljava/util/UUID;)Lnet/minecraft/util/math/BlockPos;
    //   235: putfield aM : Lnet/minecraft/util/math/BlockPos;
    //   238: goto -> 245
    //   241: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   244: athrow
    //   245: aload_0
    //   246: invokevirtual func_70661_as : ()Lnet/minecraft/pathfinding/PathNavigate;
    //   249: aload_0
    //   250: getfield aM : Lnet/minecraft/util/math/BlockPos;
    //   253: invokevirtual func_177958_n : ()I
    //   256: i2d
    //   257: aload_0
    //   258: getfield aM : Lnet/minecraft/util/math/BlockPos;
    //   261: invokevirtual func_177956_o : ()I
    //   264: i2d
    //   265: aload_0
    //   266: getfield aM : Lnet/minecraft/util/math/BlockPos;
    //   269: invokevirtual func_177952_p : ()I
    //   272: i2d
    //   273: ldc2_w 0.3499999940395355
    //   276: invokevirtual func_75492_a : (DDDD)Z
    //   279: pop
    //   280: aload_0
    //   281: invokevirtual k : ()V
    //   284: return
    // Exception table:
    //   from	to	target	type
    //   5	20	20	java/lang/IllegalArgumentException
    //   29	49	49	java/lang/IllegalArgumentException
    //   53	88	88	java/lang/IllegalArgumentException
    //   92	124	127	java/lang/IllegalArgumentException
    //   131	155	158	java/lang/IllegalArgumentException
    //   141	171	174	java/lang/IllegalArgumentException
    //   186	222	225	java/lang/IllegalArgumentException
    //   193	238	241	java/lang/IllegalArgumentException
  }
  
  void g(UUID paramUUID) {
    try {
      if (ae() != null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    Collection<bs> collection = ax.p(paramUUID);
    try {
      if (collection == null)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    bs bs = null;
    for (bs bs1 : collection) {
      if (bs1.b(this)) {
        bs = bs1;
        break;
      } 
    } 
    if (bs == null)
      for (bs bs1 : collection) {
        try {
          if (J())
            try {
              if (!c(paramUUID, bs1))
                continue; 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            }  
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
        try {
          if (!a(bs1)) {
            this.ax = true;
            continue;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
        if (bs1.a(this)) {
          bs = bs1;
          try {
            this.aI = null;
            if (bs1.d() == bs.a.FALL_TREE) {
              h("Ima fall this tree owo");
              break;
            } 
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          } 
          h("Ima go mine uwu");
          b(bs1.b());
          this.field_70170_p.func_175656_a(bs1.b(), Blocks.field_150350_a.func_176223_P());
          break;
        } 
      }  
    try {
      if (bs == null) {
        u(paramUUID);
        return;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (bs.d() == bs.a.FALL_TREE)
        a(paramUUID, bs.b(), bs); 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (bs.d() == bs.a.MINE)
        b(paramUUID, bs); 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
  }
  
  void b(BlockPos paramBlockPos) {
    ge.b.sendToAllTracking(new en(f(), EnumParticleTypes.PORTAL.func_179346_b(), 30), new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 30.0D));
    func_70107_b((0.5F + paramBlockPos.func_177958_n()), paramBlockPos.func_177956_o(), (0.5F + paramBlockPos.func_177952_p()));
    ge.b.sendToAllTracking(new en(f(), EnumParticleTypes.PORTAL.func_179346_b(), 30), new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u, this.field_70161_v, 30.0D));
  }
  
  void b(UUID paramUUID, bs parambs) {
    try {
      if (y() != fp.MINE) {
        a(paramUUID, parambs);
        return;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    this.Z--;
    this.ai--;
    if (this.ai == 0) {
      IBlockState iBlockState1 = this.field_70170_p.func_180495_p(this.aI.func_177984_a());
      if (!(iBlockState1.func_177230_c() instanceof net.minecraft.block.BlockFalling)) {
        parambs.a(this.aI);
        EntityPlayer entityPlayer = z();
        try {
          if (entityPlayer != null)
            ge.b.sendTo(new h6(this.aI, false), (EntityPlayerMP)entityPlayer); 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
      } 
      IBlockState iBlockState2 = this.field_70170_p.func_180495_p(this.aI);
      b(new ItemStack(iBlockState2.func_177230_c().func_180660_a(iBlockState2, func_70681_au(), 0), 1, iBlockState2.func_177230_c().func_180651_a(iBlockState2)));
      this.field_70170_p.func_175655_b(this.aI, false);
    } 
    try {
      if (this.Z <= 0) {
        this.Z = 100;
        this.ai = 24;
        b(fp.NULL);
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
  }
  
  void a(UUID paramUUID, bs parambs) {
    // Byte code:
    //   0: aload_0
    //   1: invokevirtual func_70661_as : ()Lnet/minecraft/pathfinding/PathNavigate;
    //   4: astore_3
    //   5: aload_0
    //   6: getfield aI : Lnet/minecraft/util/math/BlockPos;
    //   9: ifnull -> 33
    //   12: aload_2
    //   13: invokevirtual g : ()Ljava/util/HashSet;
    //   16: aload_0
    //   17: getfield aI : Lnet/minecraft/util/math/BlockPos;
    //   20: invokevirtual contains : (Ljava/lang/Object;)Z
    //   23: ifne -> 281
    //   26: goto -> 33
    //   29: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   32: athrow
    //   33: aload_0
    //   34: aload_0
    //   35: aload_2
    //   36: aload_1
    //   37: invokevirtual a : (Lcom/trolmastercard/sexmod/bs;Ljava/util/UUID;)Lnet/minecraft/util/math/BlockPos;
    //   40: putfield aI : Lnet/minecraft/util/math/BlockPos;
    //   43: aload_0
    //   44: getfield aI : Lnet/minecraft/util/math/BlockPos;
    //   47: ifnonnull -> 172
    //   50: goto -> 57
    //   53: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   56: athrow
    //   57: aload_2
    //   58: invokevirtual g : ()Ljava/util/HashSet;
    //   61: invokevirtual isEmpty : ()Z
    //   64: istore #4
    //   66: aload_1
    //   67: aload_2
    //   68: invokestatic a : (Ljava/util/UUID;Lcom/trolmastercard/sexmod/bs;)Ljava/util/HashSet;
    //   71: astore #5
    //   73: aload_1
    //   74: invokestatic b : (Ljava/util/UUID;)Ljava/util/UUID;
    //   77: astore #6
    //   79: aload #6
    //   81: ifnonnull -> 89
    //   84: return
    //   85: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   88: athrow
    //   89: aload_0
    //   90: getfield field_70170_p : Lnet/minecraft/world/World;
    //   93: aload #6
    //   95: invokevirtual func_152378_a : (Ljava/util/UUID;)Lnet/minecraft/entity/player/EntityPlayer;
    //   98: astore #7
    //   100: aload #7
    //   102: ifnonnull -> 110
    //   105: return
    //   106: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   109: athrow
    //   110: iload #4
    //   112: ifne -> 150
    //   115: aload #7
    //   117: new net/minecraft/util/text/TextComponentString
    //   120: dup
    //   121: ldc '<%s> It's impossible to mine here...'
    //   123: iconst_1
    //   124: anewarray java/lang/Object
    //   127: dup
    //   128: iconst_0
    //   129: aload_0
    //   130: invokevirtual c : ()Ljava/lang/String;
    //   133: aastore
    //   134: invokestatic format : (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    //   137: invokespecial <init> : (Ljava/lang/String;)V
    //   140: invokevirtual func_145747_a : (Lnet/minecraft/util/text/ITextComponent;)V
    //   143: goto -> 150
    //   146: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   149: athrow
    //   150: getstatic com/trolmastercard/sexmod/ge.b : Lnet/minecraftforge/fml/common/network/simpleimpl/SimpleNetworkWrapper;
    //   153: new com/trolmastercard/sexmod/h6
    //   156: dup
    //   157: aload #5
    //   159: iconst_0
    //   160: invokespecial <init> : (Ljava/util/HashSet;Z)V
    //   163: aload #7
    //   165: checkcast net/minecraft/entity/player/EntityPlayerMP
    //   168: invokevirtual sendTo : (Lnet/minecraftforge/fml/common/network/simpleimpl/IMessage;Lnet/minecraft/entity/player/EntityPlayerMP;)V
    //   171: return
    //   172: aload_0
    //   173: invokevirtual func_180425_c : ()Lnet/minecraft/util/math/BlockPos;
    //   176: invokevirtual func_177956_o : ()I
    //   179: aload_2
    //   180: invokevirtual b : ()Lnet/minecraft/util/math/BlockPos;
    //   183: invokevirtual func_177956_o : ()I
    //   186: isub
    //   187: invokestatic abs : (I)I
    //   190: iconst_3
    //   191: if_icmple -> 235
    //   194: aload_2
    //   195: invokevirtual b : ()Lnet/minecraft/util/math/BlockPos;
    //   198: aload_2
    //   199: invokevirtual f : ()Lnet/minecraft/util/EnumFacing;
    //   202: invokevirtual func_176734_d : ()Lnet/minecraft/util/EnumFacing;
    //   205: invokevirtual func_176730_m : ()Lnet/minecraft/util/math/Vec3i;
    //   208: invokevirtual func_177971_a : (Lnet/minecraft/util/math/Vec3i;)Lnet/minecraft/util/math/BlockPos;
    //   211: astore #4
    //   213: aload_0
    //   214: getfield field_70170_p : Lnet/minecraft/world/World;
    //   217: aload #4
    //   219: getstatic net/minecraft/init/Blocks.field_150350_a : Lnet/minecraft/block/Block;
    //   222: invokevirtual func_176223_P : ()Lnet/minecraft/block/state/IBlockState;
    //   225: invokevirtual func_175656_a : (Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Z
    //   228: pop
    //   229: aload_0
    //   230: aload #4
    //   232: invokevirtual b : (Lnet/minecraft/util/math/BlockPos;)V
    //   235: aload_0
    //   236: getfield aI : Lnet/minecraft/util/math/BlockPos;
    //   239: aload_2
    //   240: invokevirtual f : ()Lnet/minecraft/util/EnumFacing;
    //   243: invokevirtual func_176734_d : ()Lnet/minecraft/util/EnumFacing;
    //   246: invokevirtual func_176730_m : ()Lnet/minecraft/util/math/Vec3i;
    //   249: invokevirtual func_177971_a : (Lnet/minecraft/util/math/Vec3i;)Lnet/minecraft/util/math/BlockPos;
    //   252: astore #4
    //   254: aload_3
    //   255: aload #4
    //   257: invokevirtual func_177958_n : ()I
    //   260: i2d
    //   261: aload #4
    //   263: invokevirtual func_177956_o : ()I
    //   266: i2d
    //   267: aload #4
    //   269: invokevirtual func_177952_p : ()I
    //   272: i2d
    //   273: ldc2_w 0.3499999940395355
    //   276: invokevirtual func_75492_a : (DDDD)Z
    //   279: pop
    //   280: return
    //   281: aload_0
    //   282: getfield field_70170_p : Lnet/minecraft/world/World;
    //   285: aload_0
    //   286: getfield aI : Lnet/minecraft/util/math/BlockPos;
    //   289: invokevirtual func_180495_p : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;
    //   292: astore #4
    //   294: aload_0
    //   295: new net/minecraft/item/ItemStack
    //   298: dup
    //   299: aload #4
    //   301: invokeinterface func_177230_c : ()Lnet/minecraft/block/Block;
    //   306: aload #4
    //   308: getstatic com/trolmastercard/sexmod/r.f : Ljava/util/Random;
    //   311: iconst_0
    //   312: invokevirtual func_180660_a : (Lnet/minecraft/block/state/IBlockState;Ljava/util/Random;I)Lnet/minecraft/item/Item;
    //   315: invokespecial <init> : (Lnet/minecraft/item/Item;)V
    //   318: invokevirtual a : (Lnet/minecraft/item/ItemStack;)Z
    //   321: ifne -> 341
    //   324: aload_0
    //   325: iconst_1
    //   326: putfield ax : Z
    //   329: aload_0
    //   330: aload_1
    //   331: iconst_1
    //   332: invokevirtual b : (Ljava/util/UUID;Z)Z
    //   335: pop
    //   336: return
    //   337: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   340: athrow
    //   341: aload_0
    //   342: getfield field_70159_w : D
    //   345: dconst_0
    //   346: dcmpl
    //   347: ifne -> 445
    //   350: aload_0
    //   351: getfield field_70179_y : D
    //   354: dconst_0
    //   355: dcmpl
    //   356: ifne -> 445
    //   359: goto -> 366
    //   362: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   365: athrow
    //   366: aload_0
    //   367: getfield field_70122_E : Z
    //   370: ifeq -> 445
    //   373: goto -> 380
    //   376: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   379: athrow
    //   380: aload_0
    //   381: aload_0
    //   382: getfield aI : Lnet/minecraft/util/math/BlockPos;
    //   385: invokevirtual func_177958_n : ()I
    //   388: i2d
    //   389: aload_0
    //   390: getfield aI : Lnet/minecraft/util/math/BlockPos;
    //   393: invokevirtual func_177956_o : ()I
    //   396: i2d
    //   397: aload_0
    //   398: getfield aI : Lnet/minecraft/util/math/BlockPos;
    //   401: invokevirtual func_177952_p : ()I
    //   404: i2d
    //   405: invokevirtual func_70011_f : (DDD)D
    //   408: ldc2_w 3.0
    //   411: dcmpl
    //   412: ifgt -> 445
    //   415: goto -> 422
    //   418: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   421: athrow
    //   422: aload_0
    //   423: dup
    //   424: getfield aK : I
    //   427: iconst_1
    //   428: iadd
    //   429: dup_x1
    //   430: putfield aK : I
    //   433: bipush #10
    //   435: if_icmpge -> 491
    //   438: goto -> 445
    //   441: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   444: athrow
    //   445: aload_0
    //   446: getfield aI : Lnet/minecraft/util/math/BlockPos;
    //   449: aload_2
    //   450: invokevirtual f : ()Lnet/minecraft/util/EnumFacing;
    //   453: invokevirtual func_176734_d : ()Lnet/minecraft/util/EnumFacing;
    //   456: invokevirtual func_176730_m : ()Lnet/minecraft/util/math/Vec3i;
    //   459: invokevirtual func_177971_a : (Lnet/minecraft/util/math/Vec3i;)Lnet/minecraft/util/math/BlockPos;
    //   462: astore #5
    //   464: aload_3
    //   465: aload #5
    //   467: invokevirtual func_177958_n : ()I
    //   470: i2d
    //   471: aload #5
    //   473: invokevirtual func_177956_o : ()I
    //   476: i2d
    //   477: aload #5
    //   479: invokevirtual func_177952_p : ()I
    //   482: i2d
    //   483: ldc2_w 0.3499999940395355
    //   486: invokevirtual func_75492_a : (DDDD)Z
    //   489: pop
    //   490: return
    //   491: aload_3
    //   492: invokevirtual func_75499_g : ()V
    //   495: aload_0
    //   496: iconst_0
    //   497: putfield aK : I
    //   500: aload_0
    //   501: getstatic com/trolmastercard/sexmod/fp.MINE : Lcom/trolmastercard/sexmod/fp;
    //   504: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   507: aload_0
    //   508: aload_0
    //   509: getfield field_70161_v : D
    //   512: aload_0
    //   513: getfield aI : Lnet/minecraft/util/math/BlockPos;
    //   516: invokevirtual func_177952_p : ()I
    //   519: i2d
    //   520: dsub
    //   521: aload_0
    //   522: getfield field_70165_t : D
    //   525: aload_0
    //   526: getfield aI : Lnet/minecraft/util/math/BlockPos;
    //   529: invokevirtual func_177958_n : ()I
    //   532: i2d
    //   533: dsub
    //   534: invokestatic atan2 : (DD)D
    //   537: ldc2_w 57.29577951308232
    //   540: dmul
    //   541: ldc2_w 90.0
    //   544: dadd
    //   545: d2f
    //   546: putfield field_70759_as : F
    //   549: aload_0
    //   550: aload_0
    //   551: getfield field_70759_as : F
    //   554: putfield field_70177_z : F
    //   557: aload_0
    //   558: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   561: getstatic com/trolmastercard/sexmod/ff.at : Lnet/minecraft/network/datasync/DataParameter;
    //   564: iconst_0
    //   565: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   568: invokevirtual func_187227_b : (Lnet/minecraft/network/datasync/DataParameter;Ljava/lang/Object;)V
    //   571: return
    // Exception table:
    //   from	to	target	type
    //   5	26	29	java/lang/IllegalArgumentException
    //   12	50	53	java/lang/IllegalArgumentException
    //   79	85	85	java/lang/IllegalArgumentException
    //   100	106	106	java/lang/IllegalArgumentException
    //   110	143	146	java/lang/IllegalArgumentException
    //   294	337	337	java/lang/IllegalArgumentException
    //   341	359	362	java/lang/IllegalArgumentException
    //   350	373	376	java/lang/IllegalArgumentException
    //   366	415	418	java/lang/IllegalArgumentException
    //   380	438	441	java/lang/IllegalArgumentException
  }
  
  BlockPos a(bs parambs, UUID paramUUID) {
    // Byte code:
    //   0: aload_1
    //   1: invokevirtual g : ()Ljava/util/HashSet;
    //   4: astore_3
    //   5: aload_1
    //   6: invokevirtual f : ()Lnet/minecraft/util/EnumFacing;
    //   9: astore #4
    //   11: new java/util/ArrayList
    //   14: dup
    //   15: invokespecial <init> : ()V
    //   18: astore #5
    //   20: aconst_null
    //   21: astore #6
    //   23: aload_3
    //   24: invokevirtual isEmpty : ()Z
    //   27: ifeq -> 36
    //   30: aconst_null
    //   31: areturn
    //   32: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   35: athrow
    //   36: aload_3
    //   37: invokevirtual iterator : ()Ljava/util/Iterator;
    //   40: astore #7
    //   42: aload #7
    //   44: invokeinterface hasNext : ()Z
    //   49: ifeq -> 303
    //   52: aload #7
    //   54: invokeinterface next : ()Ljava/lang/Object;
    //   59: checkcast net/minecraft/util/math/BlockPos
    //   62: astore #8
    //   64: getstatic com/trolmastercard/sexmod/ff$b.b : [I
    //   67: aload #4
    //   69: invokevirtual ordinal : ()I
    //   72: iaload
    //   73: tableswitch default -> 300, 1 -> 104, 2 -> 159, 3 -> 207, 4 -> 255
    //   104: aload #6
    //   106: ifnull -> 136
    //   109: goto -> 116
    //   112: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   115: athrow
    //   116: aload #8
    //   118: invokevirtual func_177952_p : ()I
    //   121: aload #6
    //   123: invokevirtual intValue : ()I
    //   126: if_icmplt -> 300
    //   129: goto -> 136
    //   132: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   135: athrow
    //   136: aload #8
    //   138: invokevirtual func_177952_p : ()I
    //   141: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   144: astore #6
    //   146: aload #5
    //   148: aload #8
    //   150: invokeinterface add : (Ljava/lang/Object;)Z
    //   155: pop
    //   156: goto -> 300
    //   159: aload #6
    //   161: ifnull -> 184
    //   164: aload #8
    //   166: invokevirtual func_177952_p : ()I
    //   169: aload #6
    //   171: invokevirtual intValue : ()I
    //   174: if_icmpgt -> 300
    //   177: goto -> 184
    //   180: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   183: athrow
    //   184: aload #8
    //   186: invokevirtual func_177952_p : ()I
    //   189: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   192: astore #6
    //   194: aload #5
    //   196: aload #8
    //   198: invokeinterface add : (Ljava/lang/Object;)Z
    //   203: pop
    //   204: goto -> 300
    //   207: aload #6
    //   209: ifnull -> 232
    //   212: aload #8
    //   214: invokevirtual func_177958_n : ()I
    //   217: aload #6
    //   219: invokevirtual intValue : ()I
    //   222: if_icmpgt -> 300
    //   225: goto -> 232
    //   228: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   231: athrow
    //   232: aload #8
    //   234: invokevirtual func_177958_n : ()I
    //   237: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   240: astore #6
    //   242: aload #5
    //   244: aload #8
    //   246: invokeinterface add : (Ljava/lang/Object;)Z
    //   251: pop
    //   252: goto -> 300
    //   255: aload #6
    //   257: ifnull -> 280
    //   260: aload #8
    //   262: invokevirtual func_177958_n : ()I
    //   265: aload #6
    //   267: invokevirtual intValue : ()I
    //   270: if_icmplt -> 300
    //   273: goto -> 280
    //   276: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   279: athrow
    //   280: aload #8
    //   282: invokevirtual func_177958_n : ()I
    //   285: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   288: astore #6
    //   290: aload #5
    //   292: aload #8
    //   294: invokeinterface add : (Ljava/lang/Object;)Z
    //   299: pop
    //   300: goto -> 42
    //   303: new java/util/ArrayList
    //   306: dup
    //   307: invokespecial <init> : ()V
    //   310: astore #7
    //   312: aload #5
    //   314: invokeinterface iterator : ()Ljava/util/Iterator;
    //   319: astore #8
    //   321: aload #8
    //   323: invokeinterface hasNext : ()Z
    //   328: ifeq -> 466
    //   331: aload #8
    //   333: invokeinterface next : ()Ljava/lang/Object;
    //   338: checkcast net/minecraft/util/math/BlockPos
    //   341: astore #9
    //   343: aload #4
    //   345: getstatic net/minecraft/util/EnumFacing.NORTH : Lnet/minecraft/util/EnumFacing;
    //   348: if_acmpeq -> 366
    //   351: aload #4
    //   353: getstatic net/minecraft/util/EnumFacing.SOUTH : Lnet/minecraft/util/EnumFacing;
    //   356: if_acmpne -> 403
    //   359: goto -> 366
    //   362: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   365: athrow
    //   366: aload #9
    //   368: invokevirtual func_177952_p : ()I
    //   371: aload #6
    //   373: invokevirtual intValue : ()I
    //   376: if_icmpne -> 403
    //   379: goto -> 386
    //   382: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   385: athrow
    //   386: aload #7
    //   388: aload #9
    //   390: invokeinterface add : (Ljava/lang/Object;)Z
    //   395: pop
    //   396: goto -> 403
    //   399: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   402: athrow
    //   403: aload #4
    //   405: getstatic net/minecraft/util/EnumFacing.EAST : Lnet/minecraft/util/EnumFacing;
    //   408: if_acmpeq -> 426
    //   411: aload #4
    //   413: getstatic net/minecraft/util/EnumFacing.WEST : Lnet/minecraft/util/EnumFacing;
    //   416: if_acmpne -> 463
    //   419: goto -> 426
    //   422: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   425: athrow
    //   426: aload #9
    //   428: invokevirtual func_177958_n : ()I
    //   431: aload #6
    //   433: invokevirtual intValue : ()I
    //   436: if_icmpne -> 463
    //   439: goto -> 446
    //   442: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   445: athrow
    //   446: aload #7
    //   448: aload #9
    //   450: invokeinterface add : (Ljava/lang/Object;)Z
    //   455: pop
    //   456: goto -> 463
    //   459: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   462: athrow
    //   463: goto -> 321
    //   466: aload #7
    //   468: invokeinterface isEmpty : ()Z
    //   473: ifeq -> 482
    //   476: aconst_null
    //   477: areturn
    //   478: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   481: athrow
    //   482: new java/util/ArrayList
    //   485: dup
    //   486: invokespecial <init> : ()V
    //   489: astore #8
    //   491: aload_1
    //   492: invokevirtual f : ()Lnet/minecraft/util/EnumFacing;
    //   495: astore #9
    //   497: aload_1
    //   498: invokevirtual b : ()Lnet/minecraft/util/math/BlockPos;
    //   501: astore #10
    //   503: aload #9
    //   505: invokevirtual func_176740_k : ()Lnet/minecraft/util/EnumFacing$Axis;
    //   508: getstatic net/minecraft/util/EnumFacing$Axis.Z : Lnet/minecraft/util/EnumFacing$Axis;
    //   511: if_acmpne -> 932
    //   514: new net/minecraft/util/math/BlockPos
    //   517: dup
    //   518: aload #10
    //   520: invokevirtual func_177958_n : ()I
    //   523: aload #10
    //   525: invokevirtual func_177956_o : ()I
    //   528: aload #7
    //   530: iconst_0
    //   531: invokeinterface get : (I)Ljava/lang/Object;
    //   536: checkcast net/minecraft/util/math/BlockPos
    //   539: invokevirtual func_177952_p : ()I
    //   542: invokespecial <init> : (III)V
    //   545: astore #11
    //   547: aload #9
    //   549: getstatic net/minecraft/util/EnumFacing.NORTH : Lnet/minecraft/util/EnumFacing;
    //   552: if_acmpne -> 565
    //   555: aload #11
    //   557: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   560: astore #11
    //   562: goto -> 572
    //   565: aload #11
    //   567: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   570: astore #11
    //   572: aload #8
    //   574: aload #11
    //   576: invokevirtual func_177977_b : ()Lnet/minecraft/util/math/BlockPos;
    //   579: invokeinterface add : (Ljava/lang/Object;)Z
    //   584: pop
    //   585: aload #8
    //   587: aload #11
    //   589: invokevirtual func_177977_b : ()Lnet/minecraft/util/math/BlockPos;
    //   592: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   595: invokeinterface add : (Ljava/lang/Object;)Z
    //   600: pop
    //   601: aload #8
    //   603: aload #11
    //   605: invokevirtual func_177977_b : ()Lnet/minecraft/util/math/BlockPos;
    //   608: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   611: invokeinterface add : (Ljava/lang/Object;)Z
    //   616: pop
    //   617: aload #8
    //   619: aload #11
    //   621: invokeinterface add : (Ljava/lang/Object;)Z
    //   626: pop
    //   627: aload #8
    //   629: aload #11
    //   631: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   634: invokeinterface add : (Ljava/lang/Object;)Z
    //   639: pop
    //   640: aload #8
    //   642: aload #11
    //   644: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   647: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   650: invokeinterface add : (Ljava/lang/Object;)Z
    //   655: pop
    //   656: aload #8
    //   658: aload #11
    //   660: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   663: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   666: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   669: invokeinterface add : (Ljava/lang/Object;)Z
    //   674: pop
    //   675: aload #8
    //   677: aload #11
    //   679: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   682: invokeinterface add : (Ljava/lang/Object;)Z
    //   687: pop
    //   688: aload #8
    //   690: aload #11
    //   692: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   695: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   698: invokeinterface add : (Ljava/lang/Object;)Z
    //   703: pop
    //   704: aload #8
    //   706: aload #11
    //   708: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   711: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   714: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   717: invokeinterface add : (Ljava/lang/Object;)Z
    //   722: pop
    //   723: aload #8
    //   725: aload #11
    //   727: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   730: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   733: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   736: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   739: invokeinterface add : (Ljava/lang/Object;)Z
    //   744: pop
    //   745: aload #8
    //   747: aload #11
    //   749: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   752: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   755: invokeinterface add : (Ljava/lang/Object;)Z
    //   760: pop
    //   761: aload #8
    //   763: aload #11
    //   765: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   768: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   771: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   774: invokeinterface add : (Ljava/lang/Object;)Z
    //   779: pop
    //   780: aload #8
    //   782: aload #11
    //   784: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   787: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   790: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   793: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   796: invokeinterface add : (Ljava/lang/Object;)Z
    //   801: pop
    //   802: aload #8
    //   804: aload #11
    //   806: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   809: invokeinterface add : (Ljava/lang/Object;)Z
    //   814: pop
    //   815: aload #8
    //   817: aload #11
    //   819: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   822: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   825: invokeinterface add : (Ljava/lang/Object;)Z
    //   830: pop
    //   831: aload #8
    //   833: aload #11
    //   835: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   838: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   841: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   844: invokeinterface add : (Ljava/lang/Object;)Z
    //   849: pop
    //   850: aload #8
    //   852: aload #11
    //   854: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   857: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   860: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   863: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   866: invokeinterface add : (Ljava/lang/Object;)Z
    //   871: pop
    //   872: aload #8
    //   874: aload #11
    //   876: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   879: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   882: invokeinterface add : (Ljava/lang/Object;)Z
    //   887: pop
    //   888: aload #8
    //   890: aload #11
    //   892: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   895: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   898: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   901: invokeinterface add : (Ljava/lang/Object;)Z
    //   906: pop
    //   907: aload #8
    //   909: aload #11
    //   911: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   914: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   917: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   920: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   923: invokeinterface add : (Ljava/lang/Object;)Z
    //   928: pop
    //   929: goto -> 1347
    //   932: new net/minecraft/util/math/BlockPos
    //   935: dup
    //   936: aload #7
    //   938: iconst_0
    //   939: invokeinterface get : (I)Ljava/lang/Object;
    //   944: checkcast net/minecraft/util/math/BlockPos
    //   947: invokevirtual func_177958_n : ()I
    //   950: aload #10
    //   952: invokevirtual func_177956_o : ()I
    //   955: aload #10
    //   957: invokevirtual func_177952_p : ()I
    //   960: invokespecial <init> : (III)V
    //   963: astore #11
    //   965: aload #9
    //   967: getstatic net/minecraft/util/EnumFacing.EAST : Lnet/minecraft/util/EnumFacing;
    //   970: if_acmpne -> 983
    //   973: aload #11
    //   975: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   978: astore #11
    //   980: goto -> 990
    //   983: aload #11
    //   985: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   988: astore #11
    //   990: aload #8
    //   992: aload #11
    //   994: invokevirtual func_177977_b : ()Lnet/minecraft/util/math/BlockPos;
    //   997: invokeinterface add : (Ljava/lang/Object;)Z
    //   1002: pop
    //   1003: aload #8
    //   1005: aload #11
    //   1007: invokevirtual func_177977_b : ()Lnet/minecraft/util/math/BlockPos;
    //   1010: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   1013: invokeinterface add : (Ljava/lang/Object;)Z
    //   1018: pop
    //   1019: aload #8
    //   1021: aload #11
    //   1023: invokevirtual func_177977_b : ()Lnet/minecraft/util/math/BlockPos;
    //   1026: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   1029: invokeinterface add : (Ljava/lang/Object;)Z
    //   1034: pop
    //   1035: aload #8
    //   1037: aload #11
    //   1039: invokeinterface add : (Ljava/lang/Object;)Z
    //   1044: pop
    //   1045: aload #8
    //   1047: aload #11
    //   1049: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1052: invokeinterface add : (Ljava/lang/Object;)Z
    //   1057: pop
    //   1058: aload #8
    //   1060: aload #11
    //   1062: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1065: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1068: invokeinterface add : (Ljava/lang/Object;)Z
    //   1073: pop
    //   1074: aload #8
    //   1076: aload #11
    //   1078: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1081: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1084: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1087: invokeinterface add : (Ljava/lang/Object;)Z
    //   1092: pop
    //   1093: aload #8
    //   1095: aload #11
    //   1097: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   1100: invokeinterface add : (Ljava/lang/Object;)Z
    //   1105: pop
    //   1106: aload #8
    //   1108: aload #11
    //   1110: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   1113: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1116: invokeinterface add : (Ljava/lang/Object;)Z
    //   1121: pop
    //   1122: aload #8
    //   1124: aload #11
    //   1126: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   1129: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1132: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1135: invokeinterface add : (Ljava/lang/Object;)Z
    //   1140: pop
    //   1141: aload #8
    //   1143: aload #11
    //   1145: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   1148: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1151: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1154: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1157: invokeinterface add : (Ljava/lang/Object;)Z
    //   1162: pop
    //   1163: aload #8
    //   1165: aload #11
    //   1167: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   1170: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   1173: invokeinterface add : (Ljava/lang/Object;)Z
    //   1178: pop
    //   1179: aload #8
    //   1181: aload #11
    //   1183: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   1186: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   1189: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1192: invokeinterface add : (Ljava/lang/Object;)Z
    //   1197: pop
    //   1198: aload #8
    //   1200: aload #11
    //   1202: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   1205: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   1208: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1211: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1214: invokeinterface add : (Ljava/lang/Object;)Z
    //   1219: pop
    //   1220: aload #8
    //   1222: aload #11
    //   1224: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   1227: invokeinterface add : (Ljava/lang/Object;)Z
    //   1232: pop
    //   1233: aload #8
    //   1235: aload #11
    //   1237: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   1240: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1243: invokeinterface add : (Ljava/lang/Object;)Z
    //   1248: pop
    //   1249: aload #8
    //   1251: aload #11
    //   1253: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   1256: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1259: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1262: invokeinterface add : (Ljava/lang/Object;)Z
    //   1267: pop
    //   1268: aload #8
    //   1270: aload #11
    //   1272: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   1275: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1278: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1281: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1284: invokeinterface add : (Ljava/lang/Object;)Z
    //   1289: pop
    //   1290: aload #8
    //   1292: aload #11
    //   1294: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   1297: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   1300: invokeinterface add : (Ljava/lang/Object;)Z
    //   1305: pop
    //   1306: aload #8
    //   1308: aload #11
    //   1310: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   1313: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   1316: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1319: invokeinterface add : (Ljava/lang/Object;)Z
    //   1324: pop
    //   1325: aload #8
    //   1327: aload #11
    //   1329: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   1332: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   1335: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1338: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   1341: invokeinterface add : (Ljava/lang/Object;)Z
    //   1346: pop
    //   1347: new java/util/HashSet
    //   1350: dup
    //   1351: invokespecial <init> : ()V
    //   1354: astore #12
    //   1356: aload #8
    //   1358: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1363: astore #13
    //   1365: aload #13
    //   1367: invokeinterface hasNext : ()Z
    //   1372: ifeq -> 1461
    //   1375: aload #13
    //   1377: invokeinterface next : ()Ljava/lang/Object;
    //   1382: checkcast net/minecraft/util/math/BlockPos
    //   1385: astore #14
    //   1387: aload_0
    //   1388: getfield field_70170_p : Lnet/minecraft/world/World;
    //   1391: aload #14
    //   1393: invokevirtual func_180495_p : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;
    //   1396: invokeinterface func_185904_a : ()Lnet/minecraft/block/material/Material;
    //   1401: invokevirtual func_76224_d : ()Z
    //   1404: ifeq -> 1458
    //   1407: aload_0
    //   1408: getfield field_70170_p : Lnet/minecraft/world/World;
    //   1411: aload #14
    //   1413: getstatic net/minecraft/init/Blocks.field_150347_e : Lnet/minecraft/block/Block;
    //   1416: invokevirtual func_176223_P : ()Lnet/minecraft/block/state/IBlockState;
    //   1419: iconst_2
    //   1420: invokevirtual func_180501_a : (Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;I)Z
    //   1423: pop
    //   1424: aload #7
    //   1426: aload #14
    //   1428: invokeinterface contains : (Ljava/lang/Object;)Z
    //   1433: ifeq -> 1458
    //   1436: goto -> 1443
    //   1439: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   1442: athrow
    //   1443: aload #12
    //   1445: aload #14
    //   1447: invokevirtual add : (Ljava/lang/Object;)Z
    //   1450: pop
    //   1451: goto -> 1458
    //   1454: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   1457: athrow
    //   1458: goto -> 1365
    //   1461: aload #12
    //   1463: invokevirtual isEmpty : ()Z
    //   1466: ifne -> 1514
    //   1469: aload_1
    //   1470: aload #12
    //   1472: invokevirtual a : (Ljava/util/HashSet;)V
    //   1475: aload_0
    //   1476: invokevirtual z : ()Lnet/minecraft/entity/player/EntityPlayer;
    //   1479: astore #13
    //   1481: aload #13
    //   1483: ifnull -> 1514
    //   1486: getstatic com/trolmastercard/sexmod/ge.b : Lnet/minecraftforge/fml/common/network/simpleimpl/SimpleNetworkWrapper;
    //   1489: new com/trolmastercard/sexmod/h6
    //   1492: dup
    //   1493: aload #12
    //   1495: iconst_1
    //   1496: invokespecial <init> : (Ljava/util/HashSet;Z)V
    //   1499: aload #13
    //   1501: checkcast net/minecraft/entity/player/EntityPlayerMP
    //   1504: invokevirtual sendTo : (Lnet/minecraftforge/fml/common/network/simpleimpl/IMessage;Lnet/minecraft/entity/player/EntityPlayerMP;)V
    //   1507: goto -> 1514
    //   1510: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   1513: athrow
    //   1514: aload #8
    //   1516: invokeinterface clear : ()V
    //   1521: aload #8
    //   1523: aload #11
    //   1525: invokevirtual func_177977_b : ()Lnet/minecraft/util/math/BlockPos;
    //   1528: invokeinterface add : (Ljava/lang/Object;)Z
    //   1533: pop
    //   1534: aload #9
    //   1536: invokevirtual func_176740_k : ()Lnet/minecraft/util/EnumFacing$Axis;
    //   1539: getstatic net/minecraft/util/EnumFacing$Axis.Z : Lnet/minecraft/util/EnumFacing$Axis;
    //   1542: if_acmpne -> 1584
    //   1545: aload #8
    //   1547: aload #11
    //   1549: invokevirtual func_177977_b : ()Lnet/minecraft/util/math/BlockPos;
    //   1552: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   1555: invokeinterface add : (Ljava/lang/Object;)Z
    //   1560: pop
    //   1561: aload #8
    //   1563: aload #11
    //   1565: invokevirtual func_177977_b : ()Lnet/minecraft/util/math/BlockPos;
    //   1568: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   1571: invokeinterface add : (Ljava/lang/Object;)Z
    //   1576: pop
    //   1577: goto -> 1616
    //   1580: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   1583: athrow
    //   1584: aload #8
    //   1586: aload #11
    //   1588: invokevirtual func_177977_b : ()Lnet/minecraft/util/math/BlockPos;
    //   1591: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   1594: invokeinterface add : (Ljava/lang/Object;)Z
    //   1599: pop
    //   1600: aload #8
    //   1602: aload #11
    //   1604: invokevirtual func_177977_b : ()Lnet/minecraft/util/math/BlockPos;
    //   1607: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   1610: invokeinterface add : (Ljava/lang/Object;)Z
    //   1615: pop
    //   1616: aload #8
    //   1618: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1623: astore #13
    //   1625: aload #13
    //   1627: invokeinterface hasNext : ()Z
    //   1632: ifeq -> 1699
    //   1635: aload #13
    //   1637: invokeinterface next : ()Ljava/lang/Object;
    //   1642: checkcast net/minecraft/util/math/BlockPos
    //   1645: astore #14
    //   1647: aload_0
    //   1648: getfield field_70170_p : Lnet/minecraft/world/World;
    //   1651: aload #14
    //   1653: invokevirtual func_180495_p : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;
    //   1656: invokeinterface func_177230_c : ()Lnet/minecraft/block/Block;
    //   1661: aload_0
    //   1662: getfield field_70170_p : Lnet/minecraft/world/World;
    //   1665: aload #14
    //   1667: invokevirtual func_176205_b : (Lnet/minecraft/world/IBlockAccess;Lnet/minecraft/util/math/BlockPos;)Z
    //   1670: ifeq -> 1696
    //   1673: aload_0
    //   1674: getfield field_70170_p : Lnet/minecraft/world/World;
    //   1677: aload #14
    //   1679: getstatic net/minecraft/init/Blocks.field_150347_e : Lnet/minecraft/block/Block;
    //   1682: invokevirtual func_176223_P : ()Lnet/minecraft/block/state/IBlockState;
    //   1685: invokevirtual func_175656_a : (Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/state/IBlockState;)Z
    //   1688: pop
    //   1689: goto -> 1696
    //   1692: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   1695: athrow
    //   1696: goto -> 1625
    //   1699: new java/util/HashSet
    //   1702: dup
    //   1703: invokespecial <init> : ()V
    //   1706: astore #13
    //   1708: aload #7
    //   1710: invokeinterface iterator : ()Ljava/util/Iterator;
    //   1715: astore #14
    //   1717: aload #14
    //   1719: invokeinterface hasNext : ()Z
    //   1724: ifeq -> 1781
    //   1727: aload #14
    //   1729: invokeinterface next : ()Ljava/lang/Object;
    //   1734: checkcast net/minecraft/util/math/BlockPos
    //   1737: astore #15
    //   1739: aload_0
    //   1740: getfield field_70170_p : Lnet/minecraft/world/World;
    //   1743: aload #15
    //   1745: invokevirtual func_180495_p : (Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/block/state/IBlockState;
    //   1748: invokeinterface func_177230_c : ()Lnet/minecraft/block/Block;
    //   1753: astore #16
    //   1755: aload #16
    //   1757: getstatic net/minecraft/init/Blocks.field_150350_a : Lnet/minecraft/block/Block;
    //   1760: if_acmpne -> 1778
    //   1763: aload #13
    //   1765: aload #15
    //   1767: invokevirtual add : (Ljava/lang/Object;)Z
    //   1770: pop
    //   1771: goto -> 1778
    //   1774: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   1777: athrow
    //   1778: goto -> 1717
    //   1781: aload #13
    //   1783: invokevirtual isEmpty : ()Z
    //   1786: ifne -> 1860
    //   1789: aload #7
    //   1791: aload #13
    //   1793: invokeinterface removeAll : (Ljava/util/Collection;)Z
    //   1798: pop
    //   1799: aload_1
    //   1800: aload #13
    //   1802: invokevirtual b : (Ljava/util/HashSet;)V
    //   1805: aload_2
    //   1806: invokestatic b : (Ljava/util/UUID;)Ljava/util/UUID;
    //   1809: astore #14
    //   1811: aload #14
    //   1813: ifnull -> 1860
    //   1816: aload_0
    //   1817: getfield field_70170_p : Lnet/minecraft/world/World;
    //   1820: aload #14
    //   1822: invokevirtual func_152378_a : (Ljava/util/UUID;)Lnet/minecraft/entity/player/EntityPlayer;
    //   1825: astore #15
    //   1827: aload #15
    //   1829: ifnull -> 1860
    //   1832: getstatic com/trolmastercard/sexmod/ge.b : Lnet/minecraftforge/fml/common/network/simpleimpl/SimpleNetworkWrapper;
    //   1835: new com/trolmastercard/sexmod/h6
    //   1838: dup
    //   1839: aload #13
    //   1841: iconst_0
    //   1842: invokespecial <init> : (Ljava/util/HashSet;Z)V
    //   1845: aload #15
    //   1847: checkcast net/minecraft/entity/player/EntityPlayerMP
    //   1850: invokevirtual sendTo : (Lnet/minecraftforge/fml/common/network/simpleimpl/IMessage;Lnet/minecraft/entity/player/EntityPlayerMP;)V
    //   1853: goto -> 1860
    //   1856: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   1859: athrow
    //   1860: aload #7
    //   1862: invokeinterface isEmpty : ()Z
    //   1867: ifeq -> 1881
    //   1870: aload_0
    //   1871: aload_1
    //   1872: aload_2
    //   1873: invokevirtual a : (Lcom/trolmastercard/sexmod/bs;Ljava/util/UUID;)Lnet/minecraft/util/math/BlockPos;
    //   1876: areturn
    //   1877: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   1880: athrow
    //   1881: aconst_null
    //   1882: astore #14
    //   1884: aload_1
    //   1885: invokevirtual c : ()Ljava/util/List;
    //   1888: astore #15
    //   1890: iconst_0
    //   1891: istore #16
    //   1893: iload #16
    //   1895: aload #15
    //   1897: invokeinterface size : ()I
    //   1902: if_icmpge -> 2156
    //   1905: aload #15
    //   1907: iload #16
    //   1909: invokeinterface get : (I)Ljava/lang/Object;
    //   1914: checkcast com/trolmastercard/sexmod/ff
    //   1917: invokevirtual func_145782_y : ()I
    //   1920: aload_0
    //   1921: invokevirtual func_145782_y : ()I
    //   1924: if_icmpeq -> 1941
    //   1927: goto -> 1934
    //   1930: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   1933: athrow
    //   1934: goto -> 2150
    //   1937: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   1940: athrow
    //   1941: iload #16
    //   1943: ifne -> 2010
    //   1946: aload_0
    //   1947: aload #7
    //   1949: iconst_m1
    //   1950: aload_1
    //   1951: invokevirtual f : ()Lnet/minecraft/util/EnumFacing;
    //   1954: aload_1
    //   1955: invokevirtual b : ()Lnet/minecraft/util/math/BlockPos;
    //   1958: invokevirtual a : (Ljava/util/List;ILnet/minecraft/util/EnumFacing;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;
    //   1961: astore #14
    //   1963: aload #14
    //   1965: ifnonnull -> 2156
    //   1968: aload_0
    //   1969: aload #7
    //   1971: iconst_0
    //   1972: aload_1
    //   1973: invokevirtual f : ()Lnet/minecraft/util/EnumFacing;
    //   1976: aload_1
    //   1977: invokevirtual b : ()Lnet/minecraft/util/math/BlockPos;
    //   1980: invokevirtual a : (Ljava/util/List;ILnet/minecraft/util/EnumFacing;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;
    //   1983: astore #14
    //   1985: aload #14
    //   1987: ifnonnull -> 2156
    //   1990: aload_0
    //   1991: aload #7
    //   1993: iconst_1
    //   1994: aload_1
    //   1995: invokevirtual f : ()Lnet/minecraft/util/EnumFacing;
    //   1998: aload_1
    //   1999: invokevirtual b : ()Lnet/minecraft/util/math/BlockPos;
    //   2002: invokevirtual a : (Ljava/util/List;ILnet/minecraft/util/EnumFacing;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;
    //   2005: astore #14
    //   2007: goto -> 2156
    //   2010: iload #16
    //   2012: iconst_1
    //   2013: if_icmpne -> 2080
    //   2016: aload_0
    //   2017: aload #7
    //   2019: iconst_1
    //   2020: aload_1
    //   2021: invokevirtual f : ()Lnet/minecraft/util/EnumFacing;
    //   2024: aload_1
    //   2025: invokevirtual b : ()Lnet/minecraft/util/math/BlockPos;
    //   2028: invokevirtual a : (Ljava/util/List;ILnet/minecraft/util/EnumFacing;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;
    //   2031: astore #14
    //   2033: aload #14
    //   2035: ifnonnull -> 2156
    //   2038: aload_0
    //   2039: aload #7
    //   2041: iconst_0
    //   2042: aload_1
    //   2043: invokevirtual f : ()Lnet/minecraft/util/EnumFacing;
    //   2046: aload_1
    //   2047: invokevirtual b : ()Lnet/minecraft/util/math/BlockPos;
    //   2050: invokevirtual a : (Ljava/util/List;ILnet/minecraft/util/EnumFacing;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;
    //   2053: astore #14
    //   2055: aload #14
    //   2057: ifnonnull -> 2156
    //   2060: aload_0
    //   2061: aload #7
    //   2063: iconst_m1
    //   2064: aload_1
    //   2065: invokevirtual f : ()Lnet/minecraft/util/EnumFacing;
    //   2068: aload_1
    //   2069: invokevirtual b : ()Lnet/minecraft/util/math/BlockPos;
    //   2072: invokevirtual a : (Ljava/util/List;ILnet/minecraft/util/EnumFacing;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;
    //   2075: astore #14
    //   2077: goto -> 2156
    //   2080: iload #16
    //   2082: iconst_2
    //   2083: if_icmpne -> 2150
    //   2086: aload_0
    //   2087: aload #7
    //   2089: iconst_0
    //   2090: aload_1
    //   2091: invokevirtual f : ()Lnet/minecraft/util/EnumFacing;
    //   2094: aload_1
    //   2095: invokevirtual b : ()Lnet/minecraft/util/math/BlockPos;
    //   2098: invokevirtual a : (Ljava/util/List;ILnet/minecraft/util/EnumFacing;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;
    //   2101: astore #14
    //   2103: aload #14
    //   2105: ifnonnull -> 2156
    //   2108: aload_0
    //   2109: aload #7
    //   2111: iconst_1
    //   2112: aload_1
    //   2113: invokevirtual f : ()Lnet/minecraft/util/EnumFacing;
    //   2116: aload_1
    //   2117: invokevirtual b : ()Lnet/minecraft/util/math/BlockPos;
    //   2120: invokevirtual a : (Ljava/util/List;ILnet/minecraft/util/EnumFacing;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;
    //   2123: astore #14
    //   2125: aload #14
    //   2127: ifnonnull -> 2156
    //   2130: aload_0
    //   2131: aload #7
    //   2133: iconst_m1
    //   2134: aload_1
    //   2135: invokevirtual f : ()Lnet/minecraft/util/EnumFacing;
    //   2138: aload_1
    //   2139: invokevirtual b : ()Lnet/minecraft/util/math/BlockPos;
    //   2142: invokevirtual a : (Ljava/util/List;ILnet/minecraft/util/EnumFacing;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/util/math/BlockPos;
    //   2145: astore #14
    //   2147: goto -> 2156
    //   2150: iinc #16, 1
    //   2153: goto -> 1893
    //   2156: aload #14
    //   2158: areturn
    // Exception table:
    //   from	to	target	type
    //   23	32	32	java/lang/IllegalArgumentException
    //   64	109	112	java/lang/IllegalArgumentException
    //   104	129	132	java/lang/IllegalArgumentException
    //   159	177	180	java/lang/IllegalArgumentException
    //   207	225	228	java/lang/IllegalArgumentException
    //   255	273	276	java/lang/IllegalArgumentException
    //   343	359	362	java/lang/IllegalArgumentException
    //   351	379	382	java/lang/IllegalArgumentException
    //   366	396	399	java/lang/IllegalArgumentException
    //   403	419	422	java/lang/IllegalArgumentException
    //   411	439	442	java/lang/IllegalArgumentException
    //   426	456	459	java/lang/IllegalArgumentException
    //   466	478	478	java/lang/IllegalArgumentException
    //   1387	1436	1439	java/lang/IllegalArgumentException
    //   1407	1451	1454	java/lang/IllegalArgumentException
    //   1481	1507	1510	java/lang/IllegalArgumentException
    //   1514	1580	1580	java/lang/IllegalArgumentException
    //   1647	1689	1692	java/lang/IllegalArgumentException
    //   1755	1771	1774	java/lang/IllegalArgumentException
    //   1827	1853	1856	java/lang/IllegalArgumentException
    //   1860	1877	1877	java/lang/IllegalArgumentException
    //   1893	1927	1930	java/lang/IllegalArgumentException
    //   1905	1937	1937	java/lang/IllegalArgumentException
  }
  
  @Nullable
  BlockPos a(List<BlockPos> paramList, int paramInt, EnumFacing paramEnumFacing, BlockPos paramBlockPos) {
    // Byte code:
    //   0: aload_1
    //   1: invokeinterface isEmpty : ()Z
    //   6: ifeq -> 15
    //   9: aconst_null
    //   10: areturn
    //   11: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   14: athrow
    //   15: new java/util/ArrayList
    //   18: dup
    //   19: invokespecial <init> : ()V
    //   22: astore #5
    //   24: new java/util/ArrayList
    //   27: dup
    //   28: invokespecial <init> : ()V
    //   31: astore #6
    //   33: new java/util/ArrayList
    //   36: dup
    //   37: invokespecial <init> : ()V
    //   40: astore #7
    //   42: aload_3
    //   43: getstatic net/minecraft/util/EnumFacing.SOUTH : Lnet/minecraft/util/EnumFacing;
    //   46: if_acmpeq -> 63
    //   49: aload_3
    //   50: getstatic net/minecraft/util/EnumFacing.WEST : Lnet/minecraft/util/EnumFacing;
    //   53: if_acmpne -> 71
    //   56: goto -> 63
    //   59: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   62: athrow
    //   63: iconst_m1
    //   64: goto -> 72
    //   67: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   70: athrow
    //   71: iconst_1
    //   72: istore #8
    //   74: aload_3
    //   75: invokevirtual func_176740_k : ()Lnet/minecraft/util/EnumFacing$Axis;
    //   78: getstatic net/minecraft/util/EnumFacing$Axis.Z : Lnet/minecraft/util/EnumFacing$Axis;
    //   81: if_acmpne -> 498
    //   84: new net/minecraft/util/math/BlockPos
    //   87: dup
    //   88: aload #4
    //   90: invokevirtual func_177958_n : ()I
    //   93: aload #4
    //   95: invokevirtual func_177956_o : ()I
    //   98: aload_1
    //   99: iconst_0
    //   100: invokeinterface get : (I)Ljava/lang/Object;
    //   105: checkcast net/minecraft/util/math/BlockPos
    //   108: invokevirtual func_177952_p : ()I
    //   111: invokespecial <init> : (III)V
    //   114: astore #9
    //   116: aload #7
    //   118: aload #9
    //   120: invokeinterface add : (Ljava/lang/Object;)Z
    //   125: pop
    //   126: aload #7
    //   128: aload #9
    //   130: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   133: invokeinterface add : (Ljava/lang/Object;)Z
    //   138: pop
    //   139: aload #7
    //   141: aload #9
    //   143: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   146: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   149: invokeinterface add : (Ljava/lang/Object;)Z
    //   154: pop
    //   155: aload #7
    //   157: aload #9
    //   159: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   162: invokeinterface add : (Ljava/lang/Object;)Z
    //   167: pop
    //   168: aload #7
    //   170: aload #9
    //   172: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   175: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   178: invokeinterface add : (Ljava/lang/Object;)Z
    //   183: pop
    //   184: aload #7
    //   186: aload #9
    //   188: invokevirtual func_177976_e : ()Lnet/minecraft/util/math/BlockPos;
    //   191: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   194: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   197: invokeinterface add : (Ljava/lang/Object;)Z
    //   202: pop
    //   203: aload #7
    //   205: aload #9
    //   207: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   210: invokeinterface add : (Ljava/lang/Object;)Z
    //   215: pop
    //   216: aload #7
    //   218: aload #9
    //   220: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   223: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   226: invokeinterface add : (Ljava/lang/Object;)Z
    //   231: pop
    //   232: aload #7
    //   234: aload #9
    //   236: invokevirtual func_177974_f : ()Lnet/minecraft/util/math/BlockPos;
    //   239: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   242: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   245: invokeinterface add : (Ljava/lang/Object;)Z
    //   250: pop
    //   251: iload_2
    //   252: ifne -> 383
    //   255: aload #7
    //   257: invokeinterface iterator : ()Ljava/util/Iterator;
    //   262: astore #10
    //   264: aload #10
    //   266: invokeinterface hasNext : ()Z
    //   271: ifeq -> 318
    //   274: aload #10
    //   276: invokeinterface next : ()Ljava/lang/Object;
    //   281: checkcast net/minecraft/util/math/BlockPos
    //   284: astore #11
    //   286: aload #6
    //   288: aload #11
    //   290: iconst_2
    //   291: invokevirtual func_177965_g : (I)Lnet/minecraft/util/math/BlockPos;
    //   294: invokeinterface add : (Ljava/lang/Object;)Z
    //   299: pop
    //   300: aload #6
    //   302: aload #11
    //   304: bipush #-2
    //   306: invokevirtual func_177965_g : (I)Lnet/minecraft/util/math/BlockPos;
    //   309: invokeinterface add : (Ljava/lang/Object;)Z
    //   314: pop
    //   315: goto -> 264
    //   318: aload_1
    //   319: invokeinterface iterator : ()Ljava/util/Iterator;
    //   324: astore #10
    //   326: aload #10
    //   328: invokeinterface hasNext : ()Z
    //   333: ifeq -> 380
    //   336: aload #10
    //   338: invokeinterface next : ()Ljava/lang/Object;
    //   343: checkcast net/minecraft/util/math/BlockPos
    //   346: astore #11
    //   348: aload #6
    //   350: aload #11
    //   352: invokeinterface contains : (Ljava/lang/Object;)Z
    //   357: ifne -> 377
    //   360: aload #5
    //   362: aload #11
    //   364: invokeinterface add : (Ljava/lang/Object;)Z
    //   369: pop
    //   370: goto -> 377
    //   373: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   376: athrow
    //   377: goto -> 326
    //   380: goto -> 498
    //   383: aload #7
    //   385: invokeinterface iterator : ()Ljava/util/Iterator;
    //   390: astore #10
    //   392: aload #10
    //   394: invokeinterface hasNext : ()Z
    //   399: ifeq -> 436
    //   402: aload #10
    //   404: invokeinterface next : ()Ljava/lang/Object;
    //   409: checkcast net/minecraft/util/math/BlockPos
    //   412: astore #11
    //   414: aload #6
    //   416: aload #11
    //   418: iload #8
    //   420: iconst_2
    //   421: imul
    //   422: iload_2
    //   423: imul
    //   424: invokevirtual func_177965_g : (I)Lnet/minecraft/util/math/BlockPos;
    //   427: invokeinterface add : (Ljava/lang/Object;)Z
    //   432: pop
    //   433: goto -> 392
    //   436: aload #6
    //   438: invokeinterface iterator : ()Ljava/util/Iterator;
    //   443: astore #10
    //   445: aload #10
    //   447: invokeinterface hasNext : ()Z
    //   452: ifeq -> 498
    //   455: aload #10
    //   457: invokeinterface next : ()Ljava/lang/Object;
    //   462: checkcast net/minecraft/util/math/BlockPos
    //   465: astore #11
    //   467: aload_1
    //   468: aload #11
    //   470: invokeinterface contains : (Ljava/lang/Object;)Z
    //   475: ifeq -> 495
    //   478: aload #5
    //   480: aload #11
    //   482: invokeinterface add : (Ljava/lang/Object;)Z
    //   487: pop
    //   488: goto -> 495
    //   491: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   494: athrow
    //   495: goto -> 445
    //   498: aload_3
    //   499: invokevirtual func_176740_k : ()Lnet/minecraft/util/EnumFacing$Axis;
    //   502: getstatic net/minecraft/util/EnumFacing$Axis.X : Lnet/minecraft/util/EnumFacing$Axis;
    //   505: if_acmpne -> 922
    //   508: new net/minecraft/util/math/BlockPos
    //   511: dup
    //   512: aload_1
    //   513: iconst_0
    //   514: invokeinterface get : (I)Ljava/lang/Object;
    //   519: checkcast net/minecraft/util/math/BlockPos
    //   522: invokevirtual func_177958_n : ()I
    //   525: aload #4
    //   527: invokevirtual func_177956_o : ()I
    //   530: aload #4
    //   532: invokevirtual func_177952_p : ()I
    //   535: invokespecial <init> : (III)V
    //   538: astore #9
    //   540: aload #7
    //   542: aload #9
    //   544: invokeinterface add : (Ljava/lang/Object;)Z
    //   549: pop
    //   550: aload #7
    //   552: aload #9
    //   554: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   557: invokeinterface add : (Ljava/lang/Object;)Z
    //   562: pop
    //   563: aload #7
    //   565: aload #9
    //   567: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   570: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   573: invokeinterface add : (Ljava/lang/Object;)Z
    //   578: pop
    //   579: aload #7
    //   581: aload #9
    //   583: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   586: invokeinterface add : (Ljava/lang/Object;)Z
    //   591: pop
    //   592: aload #7
    //   594: aload #9
    //   596: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   599: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   602: invokeinterface add : (Ljava/lang/Object;)Z
    //   607: pop
    //   608: aload #7
    //   610: aload #9
    //   612: invokevirtual func_177978_c : ()Lnet/minecraft/util/math/BlockPos;
    //   615: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   618: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   621: invokeinterface add : (Ljava/lang/Object;)Z
    //   626: pop
    //   627: aload #7
    //   629: aload #9
    //   631: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   634: invokeinterface add : (Ljava/lang/Object;)Z
    //   639: pop
    //   640: aload #7
    //   642: aload #9
    //   644: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   647: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   650: invokeinterface add : (Ljava/lang/Object;)Z
    //   655: pop
    //   656: aload #7
    //   658: aload #9
    //   660: invokevirtual func_177968_d : ()Lnet/minecraft/util/math/BlockPos;
    //   663: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   666: invokevirtual func_177984_a : ()Lnet/minecraft/util/math/BlockPos;
    //   669: invokeinterface add : (Ljava/lang/Object;)Z
    //   674: pop
    //   675: iload_2
    //   676: ifne -> 807
    //   679: aload #7
    //   681: invokeinterface iterator : ()Ljava/util/Iterator;
    //   686: astore #10
    //   688: aload #10
    //   690: invokeinterface hasNext : ()Z
    //   695: ifeq -> 742
    //   698: aload #10
    //   700: invokeinterface next : ()Ljava/lang/Object;
    //   705: checkcast net/minecraft/util/math/BlockPos
    //   708: astore #11
    //   710: aload #6
    //   712: aload #11
    //   714: iconst_2
    //   715: invokevirtual func_177970_e : (I)Lnet/minecraft/util/math/BlockPos;
    //   718: invokeinterface add : (Ljava/lang/Object;)Z
    //   723: pop
    //   724: aload #6
    //   726: aload #11
    //   728: bipush #-2
    //   730: invokevirtual func_177970_e : (I)Lnet/minecraft/util/math/BlockPos;
    //   733: invokeinterface add : (Ljava/lang/Object;)Z
    //   738: pop
    //   739: goto -> 688
    //   742: aload_1
    //   743: invokeinterface iterator : ()Ljava/util/Iterator;
    //   748: astore #10
    //   750: aload #10
    //   752: invokeinterface hasNext : ()Z
    //   757: ifeq -> 804
    //   760: aload #10
    //   762: invokeinterface next : ()Ljava/lang/Object;
    //   767: checkcast net/minecraft/util/math/BlockPos
    //   770: astore #11
    //   772: aload #6
    //   774: aload #11
    //   776: invokeinterface contains : (Ljava/lang/Object;)Z
    //   781: ifne -> 801
    //   784: aload #5
    //   786: aload #11
    //   788: invokeinterface add : (Ljava/lang/Object;)Z
    //   793: pop
    //   794: goto -> 801
    //   797: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   800: athrow
    //   801: goto -> 750
    //   804: goto -> 922
    //   807: aload #7
    //   809: invokeinterface iterator : ()Ljava/util/Iterator;
    //   814: astore #10
    //   816: aload #10
    //   818: invokeinterface hasNext : ()Z
    //   823: ifeq -> 860
    //   826: aload #10
    //   828: invokeinterface next : ()Ljava/lang/Object;
    //   833: checkcast net/minecraft/util/math/BlockPos
    //   836: astore #11
    //   838: aload #6
    //   840: aload #11
    //   842: iload #8
    //   844: iconst_2
    //   845: imul
    //   846: iload_2
    //   847: imul
    //   848: invokevirtual func_177970_e : (I)Lnet/minecraft/util/math/BlockPos;
    //   851: invokeinterface add : (Ljava/lang/Object;)Z
    //   856: pop
    //   857: goto -> 816
    //   860: aload #6
    //   862: invokeinterface iterator : ()Ljava/util/Iterator;
    //   867: astore #10
    //   869: aload #10
    //   871: invokeinterface hasNext : ()Z
    //   876: ifeq -> 922
    //   879: aload #10
    //   881: invokeinterface next : ()Ljava/lang/Object;
    //   886: checkcast net/minecraft/util/math/BlockPos
    //   889: astore #11
    //   891: aload_1
    //   892: aload #11
    //   894: invokeinterface contains : (Ljava/lang/Object;)Z
    //   899: ifeq -> 919
    //   902: aload #5
    //   904: aload #11
    //   906: invokeinterface add : (Ljava/lang/Object;)Z
    //   911: pop
    //   912: goto -> 919
    //   915: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   918: athrow
    //   919: goto -> 869
    //   922: aload #5
    //   924: invokeinterface isEmpty : ()Z
    //   929: ifeq -> 938
    //   932: aconst_null
    //   933: areturn
    //   934: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   937: athrow
    //   938: aload #5
    //   940: aload_0
    //   941: invokevirtual func_70681_au : ()Ljava/util/Random;
    //   944: aload #5
    //   946: invokeinterface size : ()I
    //   951: invokevirtual nextInt : (I)I
    //   954: invokeinterface get : (I)Ljava/lang/Object;
    //   959: checkcast net/minecraft/util/math/BlockPos
    //   962: areturn
    // Exception table:
    //   from	to	target	type
    //   0	11	11	java/lang/IllegalArgumentException
    //   42	56	59	java/lang/IllegalArgumentException
    //   49	67	67	java/lang/IllegalArgumentException
    //   348	370	373	java/lang/IllegalArgumentException
    //   467	488	491	java/lang/IllegalArgumentException
    //   772	794	797	java/lang/IllegalArgumentException
    //   891	912	915	java/lang/IllegalArgumentException
    //   922	934	934	java/lang/IllegalArgumentException
  }
  
  void u(UUID paramUUID) {
    try {
      if (b(paramUUID, false))
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    e();
  }
  
  void e() {
    // Byte code:
    //   0: aload_0
    //   1: getfield field_70170_p : Lnet/minecraft/world/World;
    //   4: aload_0
    //   5: ldc2_w 15.0
    //   8: invokevirtual func_72890_a : (Lnet/minecraft/entity/Entity;D)Lnet/minecraft/entity/player/EntityPlayer;
    //   11: astore_1
    //   12: aload_0
    //   13: invokevirtual J : ()Z
    //   16: ifeq -> 92
    //   19: aload_1
    //   20: ifnull -> 92
    //   23: goto -> 30
    //   26: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   29: athrow
    //   30: aload_1
    //   31: aload_0
    //   32: invokevirtual func_70032_d : (Lnet/minecraft/entity/Entity;)F
    //   35: fconst_2
    //   36: fcmpg
    //   37: ifge -> 92
    //   40: goto -> 47
    //   43: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   46: athrow
    //   47: aload_0
    //   48: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   51: getstatic com/trolmastercard/sexmod/ff.v : Lnet/minecraft/network/datasync/DataParameter;
    //   54: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   57: checkcast java/lang/String
    //   60: aload_1
    //   61: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   64: invokevirtual toString : ()Ljava/lang/String;
    //   67: invokevirtual equals : (Ljava/lang/Object;)Z
    //   70: ifeq -> 92
    //   73: goto -> 80
    //   76: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   79: athrow
    //   80: aload_0
    //   81: invokevirtual func_70661_as : ()Lnet/minecraft/pathfinding/PathNavigate;
    //   84: invokevirtual func_75499_g : ()V
    //   87: return
    //   88: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   91: athrow
    //   92: aload_0
    //   93: getfield ap : Lnet/minecraft/util/math/BlockPos;
    //   96: ifnull -> 158
    //   99: aload_0
    //   100: aload_0
    //   101: getfield ap : Lnet/minecraft/util/math/BlockPos;
    //   104: invokevirtual func_177958_n : ()I
    //   107: i2d
    //   108: aload_0
    //   109: getfield ap : Lnet/minecraft/util/math/BlockPos;
    //   112: invokevirtual func_177956_o : ()I
    //   115: i2d
    //   116: aload_0
    //   117: getfield ap : Lnet/minecraft/util/math/BlockPos;
    //   120: invokevirtual func_177952_p : ()I
    //   123: i2d
    //   124: invokevirtual func_70011_f : (DDD)D
    //   127: aload_0
    //   128: invokevirtual n : ()D
    //   131: dcmpl
    //   132: ifgt -> 158
    //   135: goto -> 142
    //   138: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   141: athrow
    //   142: aload_0
    //   143: getfield ab : I
    //   146: bipush #100
    //   148: if_icmple -> 286
    //   151: goto -> 158
    //   154: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   157: athrow
    //   158: aload_0
    //   159: invokevirtual func_70681_au : ()Ljava/util/Random;
    //   162: invokevirtual nextBoolean : ()Z
    //   165: ifeq -> 183
    //   168: goto -> 175
    //   171: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   174: athrow
    //   175: iconst_1
    //   176: goto -> 184
    //   179: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   182: athrow
    //   183: iconst_m1
    //   184: aload_0
    //   185: invokevirtual func_70681_au : ()Ljava/util/Random;
    //   188: iconst_5
    //   189: invokevirtual nextInt : (I)I
    //   192: imul
    //   193: istore_2
    //   194: aload_0
    //   195: invokevirtual func_70681_au : ()Ljava/util/Random;
    //   198: invokevirtual nextBoolean : ()Z
    //   201: ifeq -> 212
    //   204: iconst_1
    //   205: goto -> 213
    //   208: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   211: athrow
    //   212: iconst_m1
    //   213: aload_0
    //   214: invokevirtual func_70681_au : ()Ljava/util/Random;
    //   217: iconst_5
    //   218: invokevirtual nextInt : (I)I
    //   221: imul
    //   222: istore_3
    //   223: aload_0
    //   224: getfield field_70170_p : Lnet/minecraft/world/World;
    //   227: aload_0
    //   228: invokevirtual func_180425_c : ()Lnet/minecraft/util/math/BlockPos;
    //   231: invokevirtual func_177958_n : ()I
    //   234: iload_2
    //   235: iadd
    //   236: aload_0
    //   237: invokevirtual func_180425_c : ()Lnet/minecraft/util/math/BlockPos;
    //   240: invokevirtual func_177952_p : ()I
    //   243: iload_3
    //   244: iadd
    //   245: invokestatic a : (Lnet/minecraft/world/World;II)I
    //   248: istore #4
    //   250: aload_0
    //   251: new net/minecraft/util/math/BlockPos
    //   254: dup
    //   255: aload_0
    //   256: invokevirtual func_180425_c : ()Lnet/minecraft/util/math/BlockPos;
    //   259: invokevirtual func_177958_n : ()I
    //   262: iload_2
    //   263: iadd
    //   264: iload #4
    //   266: aload_0
    //   267: invokevirtual func_180425_c : ()Lnet/minecraft/util/math/BlockPos;
    //   270: invokevirtual func_177952_p : ()I
    //   273: iload_3
    //   274: iadd
    //   275: invokespecial <init> : (III)V
    //   278: putfield ap : Lnet/minecraft/util/math/BlockPos;
    //   281: aload_0
    //   282: iconst_0
    //   283: putfield ab : I
    //   286: aload_0
    //   287: getfield ap : Lnet/minecraft/util/math/BlockPos;
    //   290: aload_0
    //   291: invokevirtual func_180425_c : ()Lnet/minecraft/util/math/BlockPos;
    //   294: invokevirtual func_177951_i : (Lnet/minecraft/util/math/Vec3i;)D
    //   297: invokestatic sqrt : (D)D
    //   300: ldc2_w 2.0
    //   303: dcmpl
    //   304: ifle -> 353
    //   307: aload_0
    //   308: invokevirtual func_70661_as : ()Lnet/minecraft/pathfinding/PathNavigate;
    //   311: aload_0
    //   312: getfield ap : Lnet/minecraft/util/math/BlockPos;
    //   315: invokevirtual func_177958_n : ()I
    //   318: i2d
    //   319: aload_0
    //   320: getfield ap : Lnet/minecraft/util/math/BlockPos;
    //   323: invokevirtual func_177956_o : ()I
    //   326: i2d
    //   327: aload_0
    //   328: getfield ap : Lnet/minecraft/util/math/BlockPos;
    //   331: invokevirtual func_177952_p : ()I
    //   334: i2d
    //   335: ldc2_w 0.3499999940395355
    //   338: invokevirtual func_75492_a : (DDDD)Z
    //   341: pop
    //   342: aload_0
    //   343: invokevirtual k : ()V
    //   346: goto -> 363
    //   349: invokestatic a : (Ljava/lang/IllegalArgumentException;)Ljava/lang/IllegalArgumentException;
    //   352: athrow
    //   353: aload_0
    //   354: dup
    //   355: getfield ab : I
    //   358: iconst_1
    //   359: iadd
    //   360: putfield ab : I
    //   363: return
    // Exception table:
    //   from	to	target	type
    //   12	23	26	java/lang/IllegalArgumentException
    //   19	40	43	java/lang/IllegalArgumentException
    //   30	73	76	java/lang/IllegalArgumentException
    //   47	88	88	java/lang/IllegalArgumentException
    //   92	135	138	java/lang/IllegalArgumentException
    //   99	151	154	java/lang/IllegalArgumentException
    //   142	168	171	java/lang/IllegalArgumentException
    //   158	179	179	java/lang/IllegalArgumentException
    //   194	208	208	java/lang/IllegalArgumentException
    //   286	349	349	java/lang/IllegalArgumentException
  }
  
  double n() {
    return Math.sqrt(800.0D);
  }
  
  boolean b(UUID paramUUID, boolean paramBoolean) {
    try {
      if (f())
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (a(paramUUID, paramBoolean)) {
        this.a0 = 0;
        return true;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (--this.a0 < 0)
        try {
          if (this.ax) {
            this.a0 = 300;
            EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(UUID.fromString((String)this.m.func_187225_a(v)));
            EyeAndKoboldColor eyeAndKoboldColor = EyeAndKoboldColor.valueOf((String)this.m.func_187225_a(N));
            try {
              if (entityPlayer != null)
                entityPlayer.func_146105_b((ITextComponent)new TextComponentString(eyeAndKoboldColor.getTextColor() + c() + "s " + TextFormatting.WHITE + "inventory is full and there are either no chests to put her items in or said chests are full as well"), false); 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
            return false;
          } 
          return false;
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    return false;
  }
  
  boolean a(UUID paramUUID, boolean paramBoolean) {
    HashSet<BlockPos> hashSet = ax.q(paramUUID);
    try {
      if (hashSet == null)
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    BlockPos blockPos = null;
    for (BlockPos blockPos1 : hashSet) {
      TileEntityChest tileEntityChest = (TileEntityChest)this.field_70170_p.func_175625_s(blockPos1);
      IItemHandler iItemHandler = tileEntityChest.getSingleChestHandler();
      boolean bool = false;
      for (byte b = 0; b < this.X.getSlots(); b++) {
        ItemStack itemStack = this.X.getStackInSlot(b);
        try {
          if (!itemStack.func_190926_b()) {
            for (byte b1 = 0; b1 < iItemHandler.getSlots(); b1++) {
              ItemStack itemStack1 = iItemHandler.insertItem(b1, itemStack, true);
              if (itemStack1.func_190916_E() != itemStack.func_190916_E()) {
                bool = true;
                break;
              } 
            } 
            try {
              if (bool)
                break; 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
      } 
      try {
        if (!bool)
          continue; 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      if (blockPos == null) {
        blockPos = blockPos1;
        continue;
      } 
      if (func_174818_b(blockPos) > func_174818_b(blockPos1))
        blockPos = blockPos1; 
    } 
    try {
      if (blockPos == null)
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    if (func_70011_f(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p()) < 2.0D) {
      TileEntityChest tileEntityChest = (TileEntityChest)this.field_70170_p.func_175625_s(blockPos);
      IItemHandler iItemHandler = tileEntityChest.getSingleChestHandler();
      for (byte b = 0; b < this.X.getSlots(); b++) {
        ItemStack itemStack = this.X.getStackInSlot(b);
        try {
          if (!itemStack.func_190926_b())
            for (byte b1 = 0; b1 < iItemHandler.getSlots(); b1++) {
              ItemStack itemStack1 = iItemHandler.insertItem(b1, itemStack, false);
              try {
                if (itemStack1.func_190916_E() <= 0) {
                  this.X.setStackInSlot(b, ItemStack.field_190927_a);
                  break;
                } 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              this.X.setStackInSlot(b, itemStack1);
              itemStack = itemStack1;
            }  
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
      } 
      this.field_70170_p.func_184133_a(null, blockPos, SoundEvents.field_187654_U, SoundCategory.BLOCKS, 1.0F, 1.0F);
      return true;
    } 
    try {
      if (Math.abs(blockPos.func_177956_o() - func_180425_c().func_177956_o()) > 4) {
        try {
          if (paramBoolean) {
            b(blockPos);
          } else {
            return false;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
      } else {
        PathNavigate pathNavigate = func_70661_as();
        BlockPos blockPos1 = c(blockPos);
        try {
          pathNavigate.func_75492_a(blockPos1.func_177958_n(), blockPos1.func_177956_o(), blockPos1.func_177952_p(), 0.3499999940395355D);
          if (pathNavigate.func_75505_d() == null)
            try {
              if (paramBoolean) {
                b(blockPos);
              } else {
                return false;
              } 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            }  
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    return true;
  }
  
  boolean c(UUID paramUUID, bs parambs) {
    List<ff> list = ax.n(paramUUID);
    Collection<bs> collection = ax.p(paramUUID);
    ff ff1 = null;
    Vec3d vec3d = new Vec3d(parambs.b().func_177958_n(), parambs.b().func_177956_o(), parambs.b().func_177952_p());
    for (ff ff2 : list) {
      boolean bool = false;
      for (bs bs1 : collection) {
        if (bs1.b(ff2)) {
          bool = true;
          break;
        } 
      } 
      try {
        if (bool)
          continue; 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      try {
        if (ff2.ae() != null)
          continue; 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      if (ff1 == null) {
        ff1 = ff2;
        continue;
      } 
      if (ff1.func_174791_d().func_72438_d(vec3d) > ff2.func_174791_d().func_72438_d(vec3d))
        ff1 = ff2; 
    } 
    return equals(ff1);
  }
  
  void a(UUID paramUUID, bs parambs, BlockPos paramBlockPos) {
    if (this.ad == null) {
      this.aR = 24;
      this.W = 0;
      b(fp.NULL);
      this.m.func_187227_b(G, Boolean.valueOf(false));
      EntityPlayer entityPlayer1 = z();
      HashSet<BlockPos> hashSet1 = parambs.g();
      try {
        if (entityPlayer1 != null)
          try {
            if (!hashSet1.isEmpty())
              ge.b.sendTo(new h6(hashSet1, false), (EntityPlayerMP)entityPlayer1); 
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          }  
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      ax.b(paramUUID, this);
      return;
    } 
    try {
      switch (this.ad.func_77960_j()) {
        case 3:
        case 5:
          this.field_70170_p.func_175656_a(paramBlockPos, Blocks.field_150345_g.getStateForPlacement(this.field_70170_p, paramBlockPos, EnumFacing.NORTH, paramBlockPos.func_177958_n(), paramBlockPos.func_177956_o(), paramBlockPos.func_177952_p(), this.ad.func_77960_j(), (EntityLivingBase)this, EnumHand.MAIN_HAND));
          this.field_70170_p.func_175656_a(paramBlockPos.func_177978_c(), Blocks.field_150345_g.getStateForPlacement(this.field_70170_p, paramBlockPos.func_177978_c(), EnumFacing.NORTH, paramBlockPos.func_177958_n(), paramBlockPos.func_177956_o(), (paramBlockPos.func_177952_p() + 1), this.ad.func_77960_j(), (EntityLivingBase)this, EnumHand.MAIN_HAND));
          this.field_70170_p.func_175656_a(paramBlockPos.func_177976_e(), Blocks.field_150345_g.getStateForPlacement(this.field_70170_p, paramBlockPos.func_177976_e(), EnumFacing.NORTH, (paramBlockPos.func_177958_n() + 1), paramBlockPos.func_177956_o(), paramBlockPos.func_177952_p(), this.ad.func_77960_j(), (EntityLivingBase)this, EnumHand.MAIN_HAND));
          this.field_70170_p.func_175656_a(paramBlockPos.func_177978_c().func_177976_e(), Blocks.field_150345_g.getStateForPlacement(this.field_70170_p, paramBlockPos.func_177978_c().func_177976_e(), EnumFacing.NORTH, (paramBlockPos.func_177958_n() + 1), paramBlockPos.func_177956_o(), (paramBlockPos.func_177952_p() + 1), this.ad.func_77960_j(), (EntityLivingBase)this, EnumHand.MAIN_HAND));
          break;
        default:
          this.field_70170_p.func_175656_a(paramBlockPos, Blocks.field_150345_g.getStateForPlacement(this.field_70170_p, paramBlockPos, EnumFacing.NORTH, paramBlockPos.func_177958_n(), paramBlockPos.func_177956_o(), paramBlockPos.func_177952_p(), this.ad.func_77960_j(), (EntityLivingBase)this, EnumHand.MAIN_HAND));
          break;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    this.aR = 24;
    this.W = 0;
    this.ad = null;
    b(fp.NULL);
    a(false);
    EntityPlayer entityPlayer = z();
    HashSet<BlockPos> hashSet = parambs.g();
    try {
      if (entityPlayer != null)
        try {
          if (!hashSet.isEmpty())
            ge.b.sendTo(new h6(hashSet, false), (EntityPlayerMP)entityPlayer); 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    ax.b(paramUUID, this);
  }
  
  void a(UUID paramUUID, BlockPos paramBlockPos, bs parambs) {
    try {
      if (y() != fp.MINE) {
        a(paramBlockPos, paramUUID);
        return;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      this.W--;
      if (this.W > 0)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (this.W == 0)
        ge.b.sendToAllAround(new a1(f()), P()); 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (this.field_70170_p.func_180495_p(paramBlockPos).func_177230_c() == Blocks.field_150350_a) {
        a(paramUUID, parambs, paramBlockPos);
        return;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      this.aR--;
      if (this.aR >= 0)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    this.aR = 24;
    this.W = 78;
    HashSet<BlockPos> hashSet1 = new HashSet();
    EntityPlayer entityPlayer = z();
    for (BlockPos blockPos : parambs.g()) {
      try {
        if (this.field_70170_p.func_180495_p(blockPos).func_177230_c() == Blocks.field_150350_a) {
          hashSet1.add(blockPos);
          continue;
        } 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      try {
        if (blockPos.func_177958_n() == paramBlockPos.func_177958_n())
          try {
            if (blockPos.func_177952_p() == paramBlockPos.func_177952_p())
              continue; 
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          }  
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      try {
        ItemStack itemStack = this.field_70170_p.func_180495_p(blockPos).func_177230_c().func_185473_a(this.field_70170_p, paramBlockPos, this.field_70170_p.func_180495_p(paramBlockPos));
        try {
          if (itemStack.func_77973_b() != Items.field_190931_a)
            b(itemStack); 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
      } catch (IllegalArgumentException illegalArgumentException) {
        Main.LOGGER.error("Couldn't get an item out of the block that a kobold just destroyed when falling a tree. As a result, the block wasn't added into the kobolds inventory. If you see this message, pls tell trol about it and send her the following stacktrace. Do you maybe remember what block the kobold just removed? Stacktrace follwing:");
        Main.LOGGER.warn("block in question: " + this.field_70170_p.func_180495_p(blockPos).func_177230_c().func_149739_a());
        Main.LOGGER.error(illegalArgumentException.getMessage());
      } 
      try {
        this.ad = a(blockPos);
        this.field_70170_p.func_175655_b(blockPos, false);
        parambs.a(blockPos);
        parambs.b(hashSet1);
        hashSet1.add(blockPos);
        if (entityPlayer != null)
          ge.b.sendTo(new h6(hashSet1, false), (EntityPlayerMP)entityPlayer); 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      return;
    } 
    try {
      ItemStack itemStack = this.field_70170_p.func_180495_p(paramBlockPos).func_177230_c().func_185473_a(this.field_70170_p, paramBlockPos, this.field_70170_p.func_180495_p(paramBlockPos));
      try {
        if (itemStack.func_77973_b() != Items.field_190931_a)
          b(itemStack); 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      Main.LOGGER.error("Couldn't get an item out of the block that a kobold just destroyed when falling a tree. As a result, the block wasn't added into the kobolds inventory. If you see this message, pls tell trol about it and send her the following stacktrace. Do you maybe remember what block the kobold just removed? Stacktrace follwing:");
      Main.LOGGER.warn("block in question: " + this.field_70170_p.func_180495_p(paramBlockPos).func_177230_c().func_149739_a());
      Main.LOGGER.error(illegalArgumentException.getMessage());
    } 
    this.ad = a(paramBlockPos);
    this.field_70170_p.func_175655_b(paramBlockPos, false);
    byte b1 = 0;
    for (BlockPos blockPos : parambs.g()) {
      try {
        if (this.field_70170_p.func_180495_p(blockPos).func_177230_c() instanceof BlockLog)
          b1++; 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
    } 
    HashSet<BlockPos> hashSet2 = new HashSet();
    byte b2 = 0;
    try {
      while (b2 < b1) {
        hashSet2.add(paramBlockPos.func_177982_a(0, b2, 0));
        b2++;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    HashSet<BlockPos> hashSet3 = new HashSet();
    for (BlockPos blockPos : parambs.g()) {
      try {
        if (!hashSet2.contains(blockPos))
          hashSet3.add(blockPos); 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
    } 
    try {
      if (!hashSet3.isEmpty())
        try {
          if (entityPlayer != null)
            ge.b.sendTo(new h6(hashSet3, false), (EntityPlayerMP)entityPlayer); 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    for (byte b3 = 1;; b3++) {
      BlockPos blockPos = paramBlockPos.func_177982_a(0, b3, 0);
      IBlockState iBlockState = this.field_70170_p.func_180495_p(blockPos);
      if (this.field_70170_p.func_180495_p(blockPos).func_177230_c() instanceof BlockLog) {
        this.field_70170_p.func_175655_b(blockPos, false);
        EntityFallingBlock entityFallingBlock = new EntityFallingBlock(this.field_70170_p, blockPos.func_177958_n() + 0.5D, blockPos.func_177956_o(), blockPos.func_177952_p() + 0.5D, iBlockState);
        entityFallingBlock.field_145812_b = 1;
        this.field_70170_p.func_72838_d((Entity)entityFallingBlock);
      } 
      try {
        if (!parambs.g().contains(blockPos))
          break; 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
    } 
  }
  
  ItemStack a(BlockPos paramBlockPos) {
    ItemStack itemStack;
    try {
      itemStack = this.field_70170_p.func_180495_p(paramBlockPos).func_177230_c().func_185473_a(this.field_70170_p, paramBlockPos, this.field_70170_p.func_180495_p(paramBlockPos));
    } catch (IllegalArgumentException illegalArgumentException) {
      Main.LOGGER.error("Couldn't turn a wooden block into an item to get its meta data. As a result the kobold is just gonna plant a oak saplinig instead. If you see this message, pls tell trol about it and send her the following stacktrace. Do you maybe remember what block the kobold just removed? Stacktrace follwing:");
      Main.LOGGER.warn("block in question: " + this.field_70170_p.func_180495_p(paramBlockPos).func_177230_c().func_149739_a());
      Main.LOGGER.error(illegalArgumentException.getMessage());
      return new ItemStack(Blocks.field_150345_g, 1, 0);
    } 
    int i = ItemBlock.func_150891_b(itemStack.func_77973_b());
    int j = itemStack.func_77973_b().getMetadata(itemStack);
    try {
      if (i == 17)
        try {
          if (j == 1)
            return new ItemStack(Blocks.field_150345_g, 1, 1); 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (i == 17)
        try {
          if (j == 2)
            return new ItemStack(Blocks.field_150345_g, 1, 2); 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (i == 17)
        try {
          if (j == 3)
            return new ItemStack(Blocks.field_150345_g, 1, 3); 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (i == 162)
        try {
          if (j == 0)
            return new ItemStack(Blocks.field_150345_g, 1, 4); 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (i == 162)
        try {
          if (j == 1)
            return new ItemStack(Blocks.field_150345_g, 1, 5); 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    return new ItemStack(Blocks.field_150345_g, 1, 0);
  }
  
  void a(BlockPos paramBlockPos, UUID paramUUID) {
    BlockPos blockPos = null;
    ArrayList<BlockPos> arrayList = new ArrayList();
    try {
      if (this.field_70170_p.func_180495_p(paramBlockPos.func_177978_c().func_177977_b()).func_185917_h())
        try {
          if (!this.field_70170_p.func_180495_p(paramBlockPos.func_177978_c()).func_185913_b())
            arrayList.add(paramBlockPos.func_177978_c()); 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (this.field_70170_p.func_180495_p(paramBlockPos.func_177974_f().func_177977_b()).func_185917_h())
        try {
          if (!this.field_70170_p.func_180495_p(paramBlockPos.func_177974_f()).func_185913_b())
            arrayList.add(paramBlockPos.func_177974_f()); 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (this.field_70170_p.func_180495_p(paramBlockPos.func_177968_d().func_177977_b()).func_185917_h())
        try {
          if (!this.field_70170_p.func_180495_p(paramBlockPos.func_177968_d()).func_185913_b())
            arrayList.add(paramBlockPos.func_177968_d()); 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (this.field_70170_p.func_180495_p(paramBlockPos.func_177976_e().func_177977_b()).func_185917_h())
        try {
          if (!this.field_70170_p.func_180495_p(paramBlockPos.func_177976_e()).func_185913_b())
            arrayList.add(paramBlockPos.func_177976_e()); 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    for (BlockPos blockPos1 : arrayList) {
      if (blockPos == null) {
        blockPos = blockPos1;
        continue;
      } 
      double d1 = (new Vec3d((blockPos.func_177958_n() + 0.5F), blockPos.func_177956_o(), (blockPos.func_177952_p() + 0.5F))).func_72438_d(func_174791_d());
      double d2 = (new Vec3d((blockPos1.func_177958_n() + 0.5F), blockPos1.func_177956_o(), (blockPos1.func_177952_p() + 0.5F))).func_72438_d(func_174791_d());
      if (d2 < d1)
        blockPos = blockPos1; 
    } 
    if (blockPos == null) {
      ax.b(paramUUID, this);
      EntityPlayer entityPlayer = z();
      try {
        if (entityPlayer == null)
          return; 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      entityPlayer.func_146105_b((ITextComponent)new TextComponentString("Your kobolds cannot fall this tree because it starts underground"), true);
      return;
    } 
    try {
      if (func_180425_c().func_185332_f(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p()) > 1.0D) {
        try {
          if (Math.abs(func_180425_c().func_177956_o() - blockPos.func_177956_o()) > 4) {
            b(blockPos);
            return;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
        BlockPos blockPos1 = c(blockPos);
        func_70661_as().func_75492_a(blockPos1.func_177958_n() + 0.5D, blockPos1.func_177956_o(), blockPos1.func_177952_p() + 0.5D, 0.35D);
        k();
        return;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    float f = 0.0F;
    if (blockPos.func_177973_b((Vec3i)paramBlockPos).equals(new BlockPos(0, 0, -1)))
      f = 0.0F; 
    if (blockPos.func_177973_b((Vec3i)paramBlockPos).equals(new BlockPos(1, 0, 0)))
      f = 90.0F; 
    if (blockPos.func_177973_b((Vec3i)paramBlockPos).equals(new BlockPos(0, 0, 1)))
      f = 180.0F; 
    if (blockPos.func_177973_b((Vec3i)paramBlockPos).equals(new BlockPos(-1, 0, 0)))
      f = -90.0F; 
    c(new Vec3d(blockPos.func_177958_n() + 0.5D, blockPos.func_177956_o(), blockPos.func_177952_p() + 0.5D));
    b(f);
    this.m.func_187227_b(G, Boolean.valueOf(true));
    this.m.func_187227_b(at, Boolean.valueOf(true));
    b(fp.MINE);
    this.field_70170_p.func_175655_b(blockPos.func_177984_a(), false);
  }
  
  void h() {
    try {
      if (this.aA)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    Optional optional = (Optional)this.m.func_187225_a(aL);
    try {
      if (!optional.isPresent())
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    this.m.func_187227_b(N, ax.l((UUID)optional.get()).toString());
  }
  
  public void b(fp paramfp) {
    try {
      if (y() == fp.MATING_PRESS_CUM)
        try {
          if (paramfp != fp.MATING_PRESS_SOFT) {
            try {
              if (paramfp == fp.MATING_PRESS_HARD)
                return; 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
          } else {
            return;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (y() == fp.KOBOLD_ANAL_CUM)
        try {
          if (paramfp != fp.KOBOLD_ANAL_SLOW) {
            try {
              if (paramfp == fp.KOBOLD_ANAL_FAST)
                return; 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
          } else {
            return;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (y() == fp.CUMBLOWJOB)
        try {
          if (paramfp != fp.SUCKBLOWJOB) {
            try {
              if (paramfp == fp.THRUSTBLOWJOB)
                return; 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
          } else {
            return;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.MATING_PRESS_CUM)
        this.V = 0; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    super.b(paramfp);
  }
  
  public void func_70645_a(DamageSource paramDamageSource) {
    try {
      super.func_70645_a(paramDamageSource);
      if (this.field_70170_p.field_72995_K)
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    Optional optional = (Optional)this.m.func_187225_a(aL);
    try {
      if (!optional.isPresent())
        return; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    UUID uUID = (UUID)optional.get();
    ax.a(uUID, this);
    if (J()) {
      EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(UUID.fromString((String)func_184212_Q().func_187225_a(v)));
      try {
        if (entityPlayer != null)
          entityPlayer.func_145747_a((ITextComponent)new TextComponentString(String.format("%s%s%s has perished %suwu", new Object[] { TextFormatting.RED, c(), TextFormatting.WHITE, TextFormatting.RED }))); 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
    } 
  }
  
  protected fp c(fp paramfp) {
    try {
      if (paramfp == fp.SUCKBLOWJOB_BLINK)
        return fp.THRUSTBLOWJOB; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.KOBOLD_ANAL_SLOW)
        return fp.KOBOLD_ANAL_FAST; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    return null;
  }
  
  protected fp a(fp paramfp) {
    try {
      if (paramfp != fp.THRUSTBLOWJOB) {
        try {
          if (paramfp == fp.SUCKBLOWJOB_BLINK)
            return fp.CUMBLOWJOB; 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
      } else {
        return fp.CUMBLOWJOB;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (paramfp != fp.KOBOLD_ANAL_SLOW) {
        try {
          if (paramfp == fp.KOBOLD_ANAL_FAST)
            return fp.KOBOLD_ANAL_CUM; 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
      } else {
        return fp.KOBOLD_ANAL_CUM;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (paramfp != fp.MATING_PRESS_HARD)
        try {
          return (paramfp != fp.MATING_PRESS_SOFT) ? null : fp.MATING_PRESS_CUM;
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    return fp.MATING_PRESS_CUM;
  }
  
  public void func_70014_b(NBTTagCompound paramNBTTagCompound) {
    super.func_70014_b(paramNBTTagCompound);
    paramNBTTagCompound.func_74776_a("body_size", ((Float)this.m.func_187225_a(aE)).floatValue());
    paramNBTTagCompound.func_74768_a("eyeColorX", ((BlockPos)this.m.func_187225_a(K)).func_177958_n());
    paramNBTTagCompound.func_74768_a("eyeColorY", ((BlockPos)this.m.func_187225_a(K)).func_177956_o());
    paramNBTTagCompound.func_74768_a("eyeColorZ", ((BlockPos)this.m.func_187225_a(K)).func_177952_p());
    paramNBTTagCompound.func_74778_a("model", (String)this.m.func_187225_a(M));
    paramNBTTagCompound.func_74778_a("name", (String)this.m.func_187225_a(T));
    paramNBTTagCompound.func_74778_a("master", (String)this.m.func_187225_a(v));
    paramNBTTagCompound.func_74782_a("inventory", (NBTBase)this.X.serializeNBT());
    paramNBTTagCompound.func_74778_a("bodyColor", (String)this.m.func_187225_a(N));
    paramNBTTagCompound.func_74757_a("editedColorManually", this.aA);
    Optional optional = (Optional)this.m.func_187225_a(aL);
    try {
      if (optional.isPresent()) {
        paramNBTTagCompound.func_186854_a("tribeId", (UUID)optional.get());
        paramNBTTagCompound.func_74757_a("isLeader", ax.e((UUID)optional.get(), this));
        paramNBTTagCompound.func_74778_a("tribeName", (String)this.m.func_187225_a(aU));
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
  }
  
  public void func_70037_a(NBTTagCompound paramNBTTagCompound) {
    super.func_70037_a(paramNBTTagCompound);
    String str1 = paramNBTTagCompound.func_74779_i("model");
    try {
      if (!"".equals(str1))
        this.m.func_187227_b(M, str1); 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    BlockPos blockPos = new BlockPos(paramNBTTagCompound.func_74762_e("eyeColorX"), paramNBTTagCompound.func_74762_e("eyeColorY"), paramNBTTagCompound.func_74762_e("eyeColorZ"));
    try {
      if (!BlockPos.field_177992_a.equals(blockPos))
        this.m.func_187227_b(K, blockPos); 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    this.m.func_187227_b(aE, Float.valueOf(paramNBTTagCompound.func_74760_g("body_size")));
    this.m.func_187227_b(T, paramNBTTagCompound.func_74779_i("name"));
    this.m.func_187227_b(v, paramNBTTagCompound.func_74779_i("master"));
    this.X.deserializeNBT(paramNBTTagCompound.func_74775_l("inventory"));
    String str2 = paramNBTTagCompound.func_74779_i("bodyColor");
    try {
      if (!"".equals(str2))
        this.m.func_187227_b(N, paramNBTTagCompound.func_74779_i("bodyColor")); 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    this.aA = paramNBTTagCompound.func_74767_n("editedColorManually");
    UUID uUID = paramNBTTagCompound.func_186857_a("tribeId");
    try {
      if (uUID != null)
        try {
          if (!this.field_70128_L) {
            try {
              this.m.func_187227_b(aL, Optional.of(uUID));
              if (!ax.o(uUID))
                ax.a(uUID, EyeAndKoboldColor.valueOf((String)this.m.func_187225_a(N))); 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
            try {
              ax.c(uUID, this);
              if (paramNBTTagCompound.func_74767_n("isLeader"))
                ax.d(uUID, this); 
            } catch (IllegalArgumentException illegalArgumentException) {
              throw a(null);
            } 
            this.m.func_187227_b(aU, paramNBTTagCompound.func_74779_i("tribeName"));
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        }  
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
  }
  
  public boolean a() {
    try {
      if (h())
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    Block block = this.field_70170_p.func_180495_p(func_180425_c().func_177982_a(0, 1, 0)).func_177230_c();
    try {
    
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    return !block.func_176205_b((IBlockAccess)this.field_70170_p, func_180425_c().func_177982_a(0, 1, 0));
  }
  
  boolean f() {
    byte b = 0;
    while (true) {
      try {
        if (b < this.X.getSlots()) {
          try {
            if (!this.X.getStackInSlot(b).func_190926_b())
              return false; 
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          } 
          b++;
          continue;
        } 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
      return true;
    } 
  }
  
  boolean a(bs parambs) {
    ArrayList<ItemStack> arrayList = new ArrayList();
    for (BlockPos blockPos : parambs.g()) {
      try {
        IBlockState iBlockState = this.field_70170_p.func_180495_p(blockPos);
        ItemStack itemStack = iBlockState.func_177230_c().func_185473_a(this.field_70170_p, blockPos, iBlockState);
        arrayList.add(itemStack);
      } catch (IllegalArgumentException illegalArgumentException) {}
    } 
    return a(arrayList);
  }
  
  boolean a(ItemStack paramItemStack) {
    return a(this.X, paramItemStack, true, false);
  }
  
  boolean a(List<ItemStack> paramList) {
    ItemStackHandler itemStackHandler = new ItemStackHandler(this.X.getSlots());
    byte b = 0;
    try {
      while (b < itemStackHandler.getSlots()) {
        itemStackHandler.setStackInSlot(b, this.X.getStackInSlot(b));
        b++;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    for (ItemStack itemStack : paramList) {
      try {
        if (!a(itemStackHandler, itemStack, true, false))
          return false; 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
    } 
    return true;
  }
  
  boolean b(ItemStack paramItemStack) {
    return a(this.X, paramItemStack, false, true);
  }
  
  boolean a(ItemStackHandler paramItemStackHandler, ItemStack paramItemStack, boolean paramBoolean1, boolean paramBoolean2) {
    byte b;
    for (b = 0; b < paramItemStackHandler.getSlots(); b++) {
      ItemStack itemStack = paramItemStackHandler.getStackInSlot(b);
      try {
        if (itemStack.func_77973_b() == paramItemStack.func_77973_b())
          try {
            if (itemStack.func_77960_j() == paramItemStack.func_77960_j()) {
              int i = itemStack.func_77976_d();
              try {
                if (i > paramItemStack.func_190916_E() + itemStack.func_190916_E()) {
                  try {
                    if (!paramBoolean1)
                      itemStack.func_190920_e(itemStack.func_190916_E() + paramItemStack.func_190916_E()); 
                  } catch (IllegalArgumentException illegalArgumentException) {
                    throw a(null);
                  } 
                  return true;
                } 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              int j = i - itemStack.func_190916_E();
              itemStack.func_190920_e(i);
              paramItemStack.func_190920_e(paramItemStack.func_190916_E() - j);
            } 
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          }  
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
    } 
    for (b = 0; b < paramItemStackHandler.getSlots(); b++) {
      ItemStack itemStack = paramItemStackHandler.getStackInSlot(b);
      try {
        if (itemStack.func_77973_b() == Items.field_190931_a) {
          try {
            if (!paramBoolean1)
              paramItemStackHandler.setStackInSlot(b, paramItemStack); 
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          } 
          return true;
        } 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
    } 
    try {
      if (paramBoolean1)
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (!paramBoolean2)
        return false; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    EntityItem entityItem = new EntityItem(this.field_70170_p);
    entityItem.func_92058_a(paramItemStack);
    entityItem.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
    this.field_70170_p.func_72838_d((Entity)entityItem);
    return false;
  }
  
  void b(SoundEvent paramSoundEvent, float paramFloat) {
    float f1 = 0.25F - ((Float)this.m.func_187225_a(aE)).floatValue();
    double d = (f1 / 0.25F);
    float f2 = (float)b6.b(0.8999999761581421D, 1.100000023841858D, d);
    a(paramSoundEvent, paramFloat, f2);
  }
  
  void b(SoundEvent paramSoundEvent) {
    b(paramSoundEvent, 1.0F);
  }
  
  void a(SoundEvent[] paramArrayOfSoundEvent) {
    b(paramArrayOfSoundEvent, 1.0F);
  }
  
  void b(SoundEvent[] paramArrayOfSoundEvent, float paramFloat) {
    b(paramArrayOfSoundEvent[func_70681_au().nextInt(paramArrayOfSoundEvent.length)], paramFloat);
  }
  
  protected <E extends software.bernie.geckolib3.core.IAnimatable> PlayState a(AnimationEvent<E> paramAnimationEvent) {
    try {
      if (this.field_70170_p instanceof gj)
        return PlayState.STOP; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      if (this.C == null)
        p(); 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    float f = 0.25F - ((Float)func_184212_Q().func_187225_a(aE)).floatValue();
    (GeckoLibCache.getInstance()).parser.setValue("size", f);
    String str = paramAnimationEvent.getController().getName();
    byte b = -1;
    try {
      switch (str.hashCode()) {
        case 3128418:
          if (str.equals("eyes"))
            b = 0; 
          break;
        case -103677777:
          if (str.equals("movement"))
            b = 1; 
          break;
        case -1422950858:
          if (str.equals("action"))
            b = 2; 
          break;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    try {
      double d;
      switch (b) {
        case 0:
          try {
            if (y() != fp.NULL) {
              a("animation.kobold.null", true, paramAnimationEvent);
              break;
            } 
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          } 
          a("animation.kobold.blink", true, paramAnimationEvent);
          break;
        case 1:
          try {
            if (y() != fp.NULL) {
              a("animation.kobold.null", true, paramAnimationEvent);
              break;
            } 
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          } 
          try {
            if (func_184218_aH()) {
              a("animation.kobold.sit", true, paramAnimationEvent);
              break;
            } 
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          } 
          d = Math.abs(this.field_70169_q - this.field_70165_t) + Math.abs(this.field_70166_s - this.field_70161_v);
          try {
            if (!((Boolean)this.m.func_187225_a(G)).booleanValue())
              try {
                if (d > 0.0D) {
                  try {
                    if (this.field_70122_E && Math.abs(Math.abs(this.field_70167_r) - Math.abs(this.field_70163_u)) < 0.10000000149011612D) {
                      this.field_70177_z = this.field_70759_as;
                      double d1 = 1.0D + (f * 2.0F);
                      try {
                        this.E.setAnimationSpeed(d1);
                        if (a()) {
                          a("animation.kobold.crouch_walk", true, paramAnimationEvent);
                          break;
                        } 
                      } catch (IllegalArgumentException illegalArgumentException) {
                        throw a(null);
                      } 
                      try {
                        if (((Boolean)this.m.func_187225_a(aC)).booleanValue()) {
                          a("animation.kobold.run_armed", true, paramAnimationEvent);
                          break;
                        } 
                      } catch (IllegalArgumentException illegalArgumentException) {
                        throw a(null);
                      } 
                      try {
                        if (d > 0.20000000298023224D) {
                          a("animation.kobold.run", true, paramAnimationEvent);
                          break;
                        } 
                      } catch (IllegalArgumentException illegalArgumentException) {
                        throw a(null);
                      } 
                      a("animation.kobold.walk", true, paramAnimationEvent);
                      break;
                    } 
                  } catch (IllegalArgumentException illegalArgumentException) {
                    throw a(null);
                  } 
                  a("animation.kobold.fly", true, paramAnimationEvent);
                  break;
                } 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              }  
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          } 
          try {
            if (a()) {
              a("animation.kobold.crouch_idle", true, paramAnimationEvent);
              break;
            } 
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          } 
          try {
          
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          } 
          a(((Boolean)this.m.func_187225_a(aC)).booleanValue() ? "animation.kobold.idle_armed" : "animation.kobold.idle", true, paramAnimationEvent);
          break;
        case 2:
          try {
            String str1;
            String str2;
            switch (b.c[y().ordinal()]) {
              case 1:
                a("animation.kobold.null", true, paramAnimationEvent);
                break;
              case 2:
                a("animation.kobold.attack", false, paramAnimationEvent);
                break;
              case 3:
              case 4:
                a("animation.kobold.sit", true, paramAnimationEvent);
                break;
              case 5:
                a("animation.kobold.fall_tree", true, paramAnimationEvent);
                break;
              case 6:
                a("animation.kobold.paymentBackpack", true, paramAnimationEvent);
                break;
              case 7:
                a("animation.kobold.blowjobStart", false, paramAnimationEvent);
                break;
              case 8:
                try {
                
                } catch (IllegalArgumentException illegalArgumentException) {
                  throw a(null);
                } 
                str1 = this.a4 ? "R" : "L";
                try {
                
                } catch (IllegalArgumentException illegalArgumentException) {
                  throw a(null);
                } 
                str2 = this.aT ? "Switch" : "";
                a("animation.kobold.blowjobSlow" + str1 + str2, true, paramAnimationEvent);
                break;
              case 9:
                a("animation.kobold.blowjobFast", true, paramAnimationEvent);
                break;
              case 10:
                a("animation.kobold.blowjobCum", false, paramAnimationEvent);
                break;
              case 11:
                a("animation.kobold.analStart", false, paramAnimationEvent);
                break;
              case 12:
                a("animation.kobold.analSoft", true, paramAnimationEvent);
                break;
              case 13:
                a("animation.kobold.analHard", true, paramAnimationEvent);
                break;
              case 14:
                a("animation.kobold.analCum", true, paramAnimationEvent);
                break;
              case 15:
                a("animation.kobold.sleep", true, paramAnimationEvent);
                break;
              case 16:
                a("animation.kobold.mating_press_start", false, paramAnimationEvent);
                break;
              case 17:
                a("animation.kobold.mating_press_soft", true, paramAnimationEvent);
                break;
              case 18:
                a("animation.kobold.mating_press_hard", true, paramAnimationEvent);
                break;
              case 19:
                a("animation.kobold.mating_press_cum", true, paramAnimationEvent);
                break;
            } 
          } catch (IllegalArgumentException illegalArgumentException) {
            throw a(null);
          } 
          break;
      } 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    return PlayState.CONTINUE;
  }
  
  @SideOnly(Side.CLIENT)
  public void registerControllers(AnimationData paramAnimationData) {
    try {
      if (this.C == null)
        p(); 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    AnimationController.ISoundListener iSoundListener = paramSoundKeyframeEvent -> {
        String str = paramSoundKeyframeEvent.sound;
        byte b = -1;
        try {
          switch (str.hashCode()) {
            case -676816985:
              if (str.equals("attackSound"))
                b = 0; 
              break;
            case -1540620298:
              if (str.equals("paymentMSG1"))
                b = 1; 
              break;
            case 3443919:
              if (str.equals("plob"))
                b = 2; 
              break;
            case 403702091:
              if (str.equals("blackScreen"))
                b = 3; 
              break;
            case -1540860248:
              if (str.equals("paymentDone"))
                b = 4; 
              break;
            case 1272160711:
              if (str.equals("blowjobStartMSG1"))
                b = 5; 
              break;
            case 1272160712:
              if (str.equals("blowjobStartMSG2"))
                b = 6; 
              break;
            case 1259653724:
              if (str.equals("lipsound"))
                b = 7; 
              break;
            case 110550847:
              if (str.equals("touch"))
                b = 8; 
              break;
            case 1271920761:
              if (str.equals("blowjobStartDone"))
                b = 9; 
              break;
            case -889473228:
              if (str.equals("switch"))
                b = 10; 
              break;
            case 1611717615:
              if (str.equals("endSwitch"))
                b = 11; 
              break;
            case 1077887465:
              if (str.equals("blowjobFastDone"))
                b = 12; 
              break;
            case 1121200173:
              if (str.equals("cumLoud"))
                b = 13; 
              break;
            case 402251961:
              if (str.equals("cumQuiet"))
                b = 14; 
              break;
            case 153907237:
              if (str.equals("analCumDone"))
                b = 15; 
              break;
            case 2094332690:
              if (str.equals("blowjobCumDone"))
                b = 16; 
              break;
            case 538866892:
              if (str.equals("analStartDone"))
                b = 17; 
              break;
            case 1402854725:
              if (str.equals("analStartCam"))
                b = 18; 
              break;
            case 809204182:
              if (str.equals("pounding"))
                b = 19; 
              break;
            case -1665766456:
              if (str.equals("analFastRapid"))
                b = 20; 
              break;
            case -1026028358:
              if (str.equals("analDone"))
                b = 21; 
              break;
            case -1025922525:
              if (str.equals("analHard"))
                b = 22; 
              break;
            case -1025581726:
              if (str.equals("analSoft"))
                b = 23; 
              break;
            case 98875:
              if (str.equals("cum"))
                b = 24; 
              break;
            case -1246024133:
              if (str.equals("giggle"))
                b = 25; 
              break;
            case 3357007:
              if (str.equals("moan"))
                b = 26; 
              break;
            case -316463951:
              if (str.equals("moanMating"))
                b = 27; 
              break;
            case 201728403:
              if (str.equals("analHardMSG1"))
                b = 28; 
              break;
            case -1008684777:
              if (str.equals("orgasm"))
                b = 29; 
              break;
            case -1380923296:
              if (str.equals("breath"))
                b = 30; 
              break;
            case 103048:
              if (str.equals("haa"))
                b = 31; 
              break;
            case -1598910135:
              if (str.equals("interested"))
                b = 32; 
              break;
            case 119524:
              if (str.equals("yep"))
                b = 33; 
              break;
            case -1388060265:
              if (str.equals("bjmoan"))
                b = 34; 
              break;
            case -888451209:
              if (str.equals("blowjobStartbreath"))
                b = 35; 
              break;
            case 791865837:
              if (str.equals("matingCam"))
                b = 36; 
              break;
            case 2073184843:
              if (str.equals("mating_press_startDone"))
                b = 37; 
              break;
            case 1913550566:
              if (str.equals("mating_press_hardDone"))
                b = 38; 
              break;
            case 2118446816:
              if (str.equals("mating_press_softReady"))
                b = 39; 
              break;
            case -796855617:
              if (str.equals("mating_press_hardReady"))
                b = 40; 
              break;
            case -2015095026:
              if (str.equals("mating_cum_cam"))
                b = 41; 
              break;
            case -1349304506:
              if (str.equals("cumMsg"))
                b = 42; 
              break;
            case 1839619727:
              if (str.equals("renderEgg"))
                b = 43; 
              break;
            case 1178966372:
              if (str.equals("mating_press_cumDone"))
                b = 44; 
              break;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
        try {
          EntityPlayerSP entityPlayerSP;
          Vec3d vec3d1;
          int i;
          Vec3d vec3d2;
          switch (b) {
            case 0:
              a(SoundEvents.field_187727_dV);
              break;
            case 1:
              a(ae(), "I'd like to use ur services owo");
              a(c.MISC_PLOB, new int[0]);
              break;
            case 2:
              a(c.MISC_PLOB, new int[0]);
              break;
            case 3:
              try {
                if (n())
                  fh.b(); 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 4:
              try {
                if (n())
                  U(); 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 5:
              try {
                if (!n())
                  break; 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
              vec3d1 = ck.a(new Vec3d(0.0D, 0.625D - entityPlayerSP.func_70047_e(), -1.0D), I().floatValue() + 180.0F);
              ge.b.sendToServer(new a8(ae().toString(), o().func_178787_e(vec3d1), I().floatValue() + 180.0F, 0.0F));
              break;
            case 6:
              try {
                if (!n())
                  break; 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
              vec3d1 = ck.a(new Vec3d(0.5D, 0.5D - entityPlayerSP.func_70047_e(), -0.6875D), I().floatValue() + 180.0F);
              ge.b.sendToServer(new a8(ae().toString(), o().func_178787_e(vec3d1), I().floatValue() + 180.0F - 40.0F, 0.0F));
              break;
            case 7:
              try {
                if (func_70681_au().nextBoolean()) {
                  a(c.GIRLS_ALLIE_LIPSOUND, 1.5F);
                } else {
                  a(c.GIRLS_JENNY_LIPSOUND, 1.5F);
                } 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              ds.a(0.019999999552965164D);
              break;
            case 8:
              a(c.MISC_TOUCH, new int[0]);
              break;
            case 9:
              try {
                b(fp.SUCKBLOWJOB_BLINK);
                this.aT = false;
                this.a4 = true;
                if (n())
                  ds.d(); 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 10:
              this.aT = func_70681_au().nextBoolean();
              this.C.clearAnimationCache();
              break;
            case 11:
              try {
                this.aT = false;
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              this.a4 = !this.a4;
              this.C.clearAnimationCache();
              break;
            case 12:
              try {
                if (!n())
                  break; 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              try {
                if (!d3.d)
                  b(fp.SUCKBLOWJOB_BLINK); 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 13:
              a(c.MISC_SMALLINSERTS, 3.0F);
              break;
            case 14:
              a(c.MISC_SMALLINSERTS, 1.5F);
              break;
            case 15:
            case 16:
              try {
                if (n()) {
                  r();
                  ds.c();
                } 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 17:
              try {
                b(fp.KOBOLD_ANAL_SLOW);
                if (n())
                  ds.d(); 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 18:
              try {
                if (!n())
                  break; 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
              vec3d1 = ck.a(new Vec3d(0.0D, 0.5625D - entityPlayerSP.func_70047_e(), 0.5625D), I().floatValue() + 180.0F);
              ge.b.sendToServer(new a8(ae().toString(), o().func_178787_e(vec3d1), I().floatValue(), 0.0F));
              break;
            case 19:
              a(c.MISC_POUNDING, new int[0]);
              break;
            case 20:
              try {
                if (!n())
                  break; 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              try {
                if (d3.d) {
                  try {
                    if (y() == fp.KOBOLD_ANAL_FAST)
                      this.C.tickOffset = 0.0D; 
                  } catch (IllegalArgumentException illegalArgumentException) {
                    throw a(null);
                  } 
                  b(fp.KOBOLD_ANAL_FAST);
                } 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 21:
              try {
                if (y() == fp.KOBOLD_ANAL_FAST)
                  b(fp.KOBOLD_ANAL_SLOW); 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 22:
              try {
                if (n())
                  ds.a(0.03999999910593033D); 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 23:
              try {
                if (n())
                  ds.a(0.019999999552965164D); 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 24:
              a(c.MISC_SMALLINSERTS, 2.0F);
              break;
            case 25:
              a(c.GIRLS_KOBOLD_GIGGLE);
              break;
            case 26:
              a(c.GIRLS_KOBOLD_MOAN);
              break;
            case 27:
              try {
                this.aN--;
                if (this.aN <= 0) {
                  this.aN = 3;
                  a(c.GIRLS_KOBOLD_MOAN);
                } 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 28:
              try {
                this.aN--;
                if (this.aN <= 0) {
                  this.aN = 4;
                  a(c.GIRLS_KOBOLD_MOAN);
                } 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 29:
              a(c.GIRLS_KOBOLD_ORGASM);
              break;
            case 30:
              b(c.GIRLS_KOBOLD_LIGHTBREATHING, 0.5F);
              break;
            case 31:
              b(c.GIRLS_KOBOLD_HAA, 0.7F);
              break;
            case 32:
              a(c.GIRLS_KOBOLD_INTERESTED);
              break;
            case 33:
              a(c.GIRLS_KOBOLD_YEP);
              break;
            case 34:
              b(c.a(c.GIRLS_KOBOLD_BJMOAN));
              break;
            case 35:
              i = func_70681_au().nextInt(3);
              b(c.GIRLS_KOBOLD_LIGHTBREATHING[i]);
              break;
            case 36:
              try {
                if (!n())
                  break; 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
              vec3d2 = new Vec3d(0.0D, 0.4375D - ((EntityPlayer)entityPlayerSP).eyeHeight, -0.6875D);
              vec3d2 = ck.a(vec3d2, I().floatValue() + 180.0F);
              vec3d2 = vec3d2.func_178787_e(o());
              ge.b.sendToServer(new a8(entityPlayerSP.getPersistentID().toString(), vec3d2, I().floatValue() + 180.0F, 10.0F));
              break;
            case 37:
              try {
                if (n())
                  ds.d(); 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
            case 38:
              try {
                if (n())
                  b(fp.MATING_PRESS_SOFT); 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 39:
              try {
                if (n())
                  ds.a(0.03999999910593033D); 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              try {
                if (n())
                  try {
                    if (d3.d)
                      b(fp.MATING_PRESS_HARD); 
                  } catch (IllegalArgumentException illegalArgumentException) {
                    throw a(null);
                  }  
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 40:
              try {
                if (n())
                  ds.a(0.03999999910593033D); 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              try {
                if (n())
                  try {
                    if (d3.d)
                      N(); 
                  } catch (IllegalArgumentException illegalArgumentException) {
                    throw a(null);
                  }  
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
            case 41:
              try {
                if (!n())
                  break; 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
              vec3d2 = new Vec3d(0.0D, 1.1875D - ((EntityPlayer)entityPlayerSP).eyeHeight, 0.125D);
              vec3d2 = ck.a(vec3d2, I().floatValue() + 180.0F);
              vec3d2 = vec3d2.func_178787_e(o());
              ge.b.sendToServer(new a8(entityPlayerSP.getPersistentID().toString(), vec3d2, I().floatValue() + 180.0F, 70.0F));
              break;
            case 42:
              a("I.. hope I am satisfying you sir");
              b(c.GIRLS_KOBOLD_SAD[func_70681_au().nextInt(1)]);
              break;
            case 43:
              this.Q = true;
              a(c.MISC_PLOB, 0.5F);
              break;
            case 44:
              try {
                if (n())
                  r(); 
              } catch (IllegalArgumentException illegalArgumentException) {
                throw a(null);
              } 
              break;
          } 
        } catch (IllegalArgumentException illegalArgumentException) {
          throw a(null);
        } 
      };
    this.E.transitionLengthTicks = 10.0D;
    this.C.registerSoundListener(iSoundListener);
    paramAnimationData.addAnimationController(this.C);
    paramAnimationData.addAnimationController(this.E);
    paramAnimationData.addAnimationController(this.s);
  }
  
  public int func_70302_i_() {
    return 27;
  }
  
  public boolean func_191420_l() {
    return false;
  }
  
  public ItemStack func_70301_a(int paramInt) {
    try {
      if (paramInt >= this.X.getSlots())
        return ItemStack.field_190927_a; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    return this.X.getStackInSlot(paramInt);
  }
  
  public ItemStack func_70298_a(int paramInt1, int paramInt2) {
    return this.X.extractItem(paramInt1, paramInt2, false);
  }
  
  public ItemStack func_70304_b(int paramInt) {
    return this.X.extractItem(paramInt, this.X.getStackInSlot(paramInt).func_190916_E(), false);
  }
  
  public void func_70299_a(int paramInt, ItemStack paramItemStack) {
    this.X.setStackInSlot(paramInt, paramItemStack);
  }
  
  public int func_70297_j_() {
    return 64;
  }
  
  public void func_70296_d() {}
  
  public boolean func_70300_a(EntityPlayer paramEntityPlayer) {
    return true;
  }
  
  public void func_174889_b(EntityPlayer paramEntityPlayer) {}
  
  public void func_174886_c(EntityPlayer paramEntityPlayer) {}
  
  public boolean func_94041_b(int paramInt, ItemStack paramItemStack) {
    return true;
  }
  
  public int func_174887_a_(int paramInt) {
    return paramInt;
  }
  
  public void func_174885_b(int paramInt1, int paramInt2) {}
  
  public int func_174890_g() {
    return 0;
  }
  
  public void func_174888_l() {}
  
  private static IllegalArgumentException a(IllegalArgumentException paramIllegalArgumentException) {
    return paramIllegalArgumentException;
  }
  
  public static class c {
    int a = 0;
    
    @SubscribeEvent
    public void a(LivingDeathEvent param1LivingDeathEvent) {
      if (param1LivingDeathEvent.getEntityLiving() instanceof ff) {
        ff ff = (ff)param1LivingDeathEvent.getEntityLiving();
        try {
          if (ff.field_70170_p.field_72995_K)
            return; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        for (byte b = 0; b < ff.X.getSlots(); b++) {
          ItemStack itemStack = ff.X.getStackInSlot(b);
          try {
            if (itemStack.func_77973_b() != Items.field_190931_a)
              ff.func_145779_a(itemStack.func_77973_b(), itemStack.func_190916_E()); 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
        } 
      } 
    }
    
    @SubscribeEvent
    public void b(LivingHurtEvent param1LivingHurtEvent) {
      Entity entity1 = param1LivingHurtEvent.getEntity();
      World world = entity1.func_130014_f_();
      try {
        if (world.field_72995_K)
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (!(entity1 instanceof ff))
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      ff ff = (ff)entity1;
      Optional optional = (Optional)ff.func_184212_Q().func_187225_a(ff.aL);
      try {
        if (!optional.isPresent())
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      Entity entity2 = param1LivingHurtEvent.getSource().func_76346_g();
      try {
        if (entity2 == null)
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (!(entity2 instanceof EntityLivingBase))
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      if (entity2 instanceof EntityPlayer) {
        EntityPlayer entityPlayer1 = (EntityPlayer)entity2;
        try {
          if (entityPlayer1.field_71075_bZ.field_75098_d)
            return; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (entityPlayer1.equals(ff.z()))
            return; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
      } 
      EntityPlayer entityPlayer = ff.z();
      try {
        if (entityPlayer != null)
          entityPlayer.func_146105_b((ITextComponent)new TextComponentString(TextFormatting.RED + "Your Tribe is under Attack!"), true); 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      ax.a((UUID)optional.get(), (EntityLivingBase)entity2);
    }
    
    @SubscribeEvent
    public void a(WorldEvent.Unload param1Unload) {
      try {
        for (em em : em.ad()) {
          try {
            if (!(em instanceof ff))
              continue; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          ff ff = (ff)em;
          Optional optional = (Optional)ff.func_184212_Q().func_187225_a(ff.aL);
          try {
            if (!optional.isPresent())
              continue; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          try {
            if (!ax.e((UUID)optional.get(), ff))
              continue; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          } 
          ff.s((UUID)optional.get());
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {}
    }
    
    @SubscribeEvent
    public void a(LivingHurtEvent param1LivingHurtEvent) {
      try {
        if (param1LivingHurtEvent.getSource() != DamageSource.field_76368_d)
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      Entity entity = param1LivingHurtEvent.getEntity();
      try {
        if (entity instanceof ff) {
          entity.func_70107_b(entity.field_70165_t, entity.field_70163_u + 1.0D, entity.field_70161_v);
          param1LivingHurtEvent.setCanceled(true);
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void a(TickEvent.ClientTickEvent param1ClientTickEvent) {
      WorldClient worldClient = (Minecraft.func_71410_x()).field_71441_e;
      try {
        if (worldClient == null)
          return; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (++this.a % 20 == 0)
          ge.b.sendToServer(new b3()); 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
    }
    
    private static ConcurrentModificationException a(ConcurrentModificationException param1ConcurrentModificationException) {
      return param1ConcurrentModificationException;
    }
  }
  
  class a extends ArrayList<Integer> {
    a() {
      add(Integer.valueOf(101));
      add(Integer.valueOf((EyeAndKoboldColor.values()).length));
      add(Integer.valueOf((EyeAndKoboldColor.values()).length));
      add(Integer.valueOf(8));
      add(Integer.valueOf(3));
      add(Integer.valueOf(101));
      add(Integer.valueOf(101));
      add(Integer.valueOf(3));
      add(Integer.valueOf(3));
      add(Integer.valueOf(4));
      add(Integer.valueOf(2));
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\ff.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */