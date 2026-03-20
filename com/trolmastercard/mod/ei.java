package com.trolmastercard.sexmod;

import com.google.common.base.Optional;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import javax.vecmath.Vector2f;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public abstract class ei extends e2 {
  public static final String aa = "sexmod:CustomModel";
  
  public static final String ae = "sexmod:GirlSpecific";
  
  public static final float ac = 0.0F;
  
  public static final int am = 100;
  
  public static final int Y = 65;
  
  public static boolean ag = true;
  
  public Vector2f ao = new Vector2f(0.0F, 0.0F);
  
  public boolean ad = false;
  
  public boolean aj = false;
  
  public boolean ak = false;
  
  public boolean af = true;
  
  public boolean ah = false;
  
  protected static final DataParameter<Optional<UUID>> ai = EntityDataManager.func_187226_a(em.class, DataSerializers.field_187203_m).func_187156_b().func_187161_a(118);
  
  public static Hashtable<UUID, ei> al = new Hashtable<>();
  
  public static List<ei> Z = new ArrayList<>();
  
  int an = -1;
  
  public boolean ab = true;
  
  protected ei(World paramWorld) {
    super(paramWorld);
    func_70105_a(0.01F, 0.01F);
    Z.add(this);
  }
  
  protected ei(World paramWorld, UUID paramUUID) {
    this(paramWorld);
    this.m.func_187227_b(ai, Optional.of(paramUUID));
  }
  
  @Nullable
  public static ei d(UUID paramUUID) {
    return al.get(paramUUID);
  }
  
  @Nullable
  public static ei g(@Nonnull EntityPlayer paramEntityPlayer) {
    return al.get(paramEntityPlayer.getPersistentID());
  }
  
  @Nullable
  public static ei a(UUID paramUUID) {
    try {
      for (em em : ad()) {
        try {
          if (em.field_70170_p.field_72995_K)
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        try {
          if (!(em instanceof ei))
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        ei ei1 = (ei)em;
        if (paramUUID.equals(ei1.m()))
          return ei1; 
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {}
    return null;
  }
  
  public NetworkRegistry.TargetPoint P() {
    return new NetworkRegistry.TargetPoint(this.field_71093_bK, this.field_70165_t, this.field_70163_u - 0.0D, this.field_70161_v, 50.0D);
  }
  
  public void a(int paramInt, fp paramfp) {
    ge.b.sendToAllTracking(new gd(m(), paramInt, paramfp), P());
  }
  
  public EntityPlayer c(EntityPlayer paramEntityPlayer) {
    return paramEntityPlayer;
  }
  
  public boolean z() {
    return true;
  }
  
  public Vec3d c(Vec3d paramVec3d, float paramFloat) {
    return paramVec3d;
  }
  
  public boolean func_70067_L() {
    return false;
  }
  
  public boolean v() {
    return true;
  }
  
  public boolean q() {
    return false;
  }
  
  @SideOnly(Side.CLIENT)
  public void H() {}
  
  public boolean p() {
    return true;
  }
  
  public boolean a(String paramString) {
    return false;
  }
  
  public boolean A() {
    return true;
  }
  
  public String c() {
    if (((Optional)this.m.func_187225_a(ai)).isPresent()) {
      EntityPlayer entityPlayer = this.field_70170_p.func_152378_a((UUID)((Optional)this.m.func_187225_a(ai)).get());
      try {
        if (entityPlayer != null)
          return entityPlayer.func_70005_c_(); 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
    } 
    return "anonymous horny girl";
  }
  
  public void u() {}
  
  public abstract void b(String paramString, UUID paramUUID);
  
  public abstract at a(int paramInt);
  
  public abstract String c(int paramInt);
  
  public Vec3i b(int paramInt) {
    return new Vec3i(255, 255, 255);
  }
  
  public boolean func_70104_M() {
    return false;
  }
  
  public boolean func_70058_J() {
    return true;
  }
  
  public boolean F() {
    return false;
  }
  
  protected void func_70088_a() {
    super.func_70088_a();
    this.m.func_187214_a(ai, Optional.absent());
  }
  
  @SideOnly(Side.CLIENT)
  public static void i() {
    ei ei1 = d((Minecraft.func_71410_x()).field_71439_g.getPersistentID());
    try {
      if (ei1 == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    ei1.r();
  }
  
  public void r() {
    try {
      this.B = null;
      func_189654_d(false);
      if (this.field_70170_p.field_72995_K)
        V(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  protected void V() {
    try {
      if (n() || f()) {
        d3.a(true);
        EntityPlayerSP entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
        entityPlayerSP.func_82142_c(false);
        entityPlayerSP.func_189654_d(false);
        ((EntityPlayer)entityPlayerSP).field_70145_X = false;
        this.m.func_187227_b(G, Boolean.valueOf(false));
        ge.b.sendToServer(new s(f()));
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  public boolean H() {
    Minecraft minecraft = Minecraft.func_71410_x();
    try {
      if (f()) {
        try {
          if (minecraft.field_71474_y.field_74320_O != 0);
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        return false;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  protected void c(boolean paramBoolean) {
    try {
      if (!ag)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (m() == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(m());
    try {
      if (entityPlayer == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      entityPlayer.field_71075_bZ.field_75101_c = paramBoolean;
      if (!paramBoolean)
        entityPlayer.field_71075_bZ.field_75100_b = false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    entityPlayer.func_71016_p();
  }
  
  public static boolean e(UUID paramUUID) {
    C();
    for (Map.Entry<UUID, ei> entry : al.entrySet()) {
      UUID uUID = (UUID)entry.getKey();
      try {
        if (paramUUID.equals(uUID))
          return true; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
    } 
    return false;
  }
  
  public static boolean e(EntityPlayer paramEntityPlayer) {
    try {
      if (paramEntityPlayer == null)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return e(paramEntityPlayer.getPersistentID());
  }
  
  public AxisAlignedBB func_174813_aQ() {
    return super.func_174813_aQ().func_72317_d(0.0D, 0.5D, 0.0D);
  }
  
  protected EntityPlayer j() {
    List list = this.field_70170_p.field_73010_i;
    EntityPlayer entityPlayer = null;
    for (EntityPlayer entityPlayer1 : list) {
      try {
        if (entityPlayer1.getPersistentID().equals(((Optional)this.m.func_187225_a(ai)).get()))
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      if (entityPlayer == null) {
        entityPlayer = entityPlayer1;
        continue;
      } 
      double d1 = entityPlayer.func_70092_e((w()).field_72450_a, (w()).field_72448_b, (w()).field_72449_c);
      double d2 = entityPlayer1.func_70092_e((w()).field_72450_a, (w()).field_72448_b, (w()).field_72449_c);
      if (d2 < d1)
        entityPlayer = entityPlayer1; 
    } 
    return entityPlayer;
  }
  
  @SideOnly(Side.CLIENT)
  public boolean e() {
    EntityPlayer entityPlayer = j();
    try {
      if (entityPlayer == null)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return entityPlayer.getPersistentID().equals((Minecraft.func_71410_x()).field_71439_g.getPersistentID());
  }
  
  public Vec3d w() {
    return new Vec3d(this.field_70165_t, this.field_70163_u - 0.0D, this.field_70161_v);
  }
  
  protected void b(UUID paramUUID) {
    EntityPlayerMP entityPlayerMP1 = (EntityPlayerMP)this.field_70170_p.func_152378_a(paramUUID);
    EntityPlayerMP entityPlayerMP2 = (EntityPlayerMP)this.field_70170_p.func_152378_a((UUID)((Optional)this.m.func_187225_a(ai)).get());
    ge.b.sendTo(new gz(false), entityPlayerMP1);
    ge.b.sendTo(new gz(false), entityPlayerMP2);
    e(paramUUID);
    this.field_70177_z = 0.0F;
    this.field_70759_as = 0.0F;
    entityPlayerMP1.field_70177_z = 180.0F;
    entityPlayerMP1.field_70759_as = 180.0F;
    entityPlayerMP1.func_189654_d(true);
    entityPlayerMP1.field_70145_X = true;
    Vec3d vec3d = func_174791_d();
    entityPlayerMP1.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c + 1.0D);
    entityPlayerMP1.field_71075_bZ.field_75100_b = true;
    entityPlayerMP2.field_71075_bZ.field_75100_b = true;
    j(paramUUID);
    this.m.func_187227_b(G, Boolean.valueOf(true));
    c(vec3d);
    b(0.0F);
  }
  
  protected void func_180429_a(BlockPos paramBlockPos, Block paramBlock) {
    super.func_180429_a(paramBlockPos, paramBlock);
  }
  
  public AxisAlignedBB a(EntityPlayer paramEntityPlayer) {
    return paramEntityPlayer.func_174813_aQ();
  }
  
  public void func_70071_h_() {
    try {
      this.field_70145_X = true;
      func_189654_d(true);
      super.func_70071_h_();
      D();
      if (!this.field_70170_p.field_72995_K)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (f())
        w.a.a(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  void h() {
    (Minecraft.func_71410_x()).field_71439_g.eyeHeight = func_70047_e();
  }
  
  @SideOnly(Side.CLIENT)
  public boolean f() {
    try {
      if (!((Optional)this.m.func_187225_a(ai)).isPresent())
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return ((UUID)((Optional)this.m.func_187225_a(ai)).get()).equals((Minecraft.func_71410_x()).field_71439_g.getPersistentID());
  }
  
  public boolean E() {
    return false;
  }
  
  void d(EntityPlayer paramEntityPlayer) {
    NBTTagCompound nBTTagCompound = paramEntityPlayer.getEntityData();
    String str = nBTTagCompound.func_74779_i("sexmod:CustomModel" + fy.a((Entity)this));
    f(str);
  }
  
  public void func_70619_bc() {
    C();
    l();
    G();
    UUID uUID = m();
    try {
      if (uUID == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
    try {
      if (entityPlayer == null) {
        func_70634_a(this.field_70165_t, 0.0D, this.field_70161_v);
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    d(entityPlayer);
    if (Q()) {
      Vec3d vec3d = o();
      func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    } else {
      func_70634_a(entityPlayer.field_70165_t, entityPlayer.field_70163_u + 0.0D, entityPlayer.field_70161_v);
    } 
    fp fp = y();
    try {
      if (fp == fp.NULL)
        try {
          if (entityPlayer.field_82175_bq)
            b(fp.ATTACK); 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (fp == fp.ATTACK)
        try {
          if (!entityPlayer.field_82175_bq)
            b(fp.NULL); 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  void D() {
    try {
      if (this.an == -1)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      this.an++;
      if (!this.field_70170_p.field_72995_K)
        try {
          if (this.an == 65) {
            try {
            
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            } 
            f((ah() == 0) ? 1 : 0);
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (this.an < 100)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (y() != fp.STRIP)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (this.field_70170_p.field_72995_K) {
        n();
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    b(fp.NULL);
  }
  
  @SideOnly(Side.CLIENT)
  void n() {
    if (f()) {
      Minecraft minecraft = Minecraft.func_71410_x();
      minecraft.field_71474_y.field_74320_O = 0;
      minecraft.field_71460_t.func_175066_a(minecraft.func_175606_aa());
      d3.a(true);
    } 
  }
  
  public boolean o() {
    return Q();
  }
  
  public Vec3d b(Vec3d paramVec3d, float paramFloat) {
    return paramVec3d;
  }
  
  public boolean a(fp paramfp, EntityPlayer paramEntityPlayer) {
    return false;
  }
  
  public boolean l() {
    return true;
  }
  
  public void b(EntityPlayer paramEntityPlayer) {}
  
  public void b(fp paramfp) {
    try {
      if (!this.field_70170_p.field_72995_K)
        try {
          if (paramfp == fp.NULL)
            try {
              if (Q()) {
                System.out.println("prevented a potential animation break");
                return;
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
      if (paramfp == fp.STRIP) {
        try {
        
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        this.an = this.field_70170_p.field_72995_K ? 5 : 0;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    super.b(paramfp);
  }
  
  void f(EntityPlayer paramEntityPlayer) {
    this.m.func_187227_b(X, ItemStack.field_190927_a);
    this.m.func_187227_b(T, ItemStack.field_190927_a);
    this.m.func_187227_b(U, ItemStack.field_190927_a);
    this.m.func_187227_b(W, ItemStack.field_190927_a);
    for (ItemStack itemStack : paramEntityPlayer.func_184193_aE()) {
      try {
        if (itemStack.func_77973_b() instanceof net.minecraft.item.ItemElytra) {
          this.m.func_187227_b(T, itemStack);
          continue;
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (!(itemStack.func_77973_b() instanceof ItemArmor))
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      ItemArmor itemArmor = (ItemArmor)itemStack.func_77973_b();
      try {
        switch (a.a[itemArmor.func_185083_B_().ordinal()]) {
          case 1:
            this.m.func_187227_b(X, itemStack);
          case 2:
            this.m.func_187227_b(T, itemStack);
          case 3:
            this.m.func_187227_b(U, itemStack);
          case 4:
            this.m.func_187227_b(W, itemStack);
        } 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
    } 
  }
  
  public UUID m() {
    try {
      if (((Optional)this.m.func_187225_a(ai)).isPresent())
        return (UUID)((Optional)this.m.func_187225_a(ai)).get(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return null;
  }
  
  @Nullable
  public EntityPlayer k() {
    UUID uUID = m();
    try {
      if (uUID == null)
        return null; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return this.field_70170_p.func_152378_a(uUID);
  }
  
  public void a(Optional<UUID> paramOptional) {
    this.m.func_187227_b(ai, paramOptional);
  }
  
  public void y() {}
  
  public void B() {}
  
  public static void C() {
    ArrayList<ei> arrayList = new ArrayList();
    try {
      for (ei ei1 : Z) {
        try {
          if (ei1.m() != null) {
            al.put(ei1.m(), ei1);
            arrayList.add(ei1);
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {}
    for (ei ei1 : arrayList)
      Z.remove(ei1); 
    t();
  }
  
  static void t() {
    ArrayList arrayList = new ArrayList();
    for (Map.Entry<UUID, ei> entry : al.entrySet()) {
      try {
        if (((ei)entry.getValue()).field_70128_L)
          arrayList.add(entry.getKey()); 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
    } 
    for (UUID uUID : arrayList)
      al.remove(uUID); 
  }
  
  protected boolean c(UUID paramUUID) {
    try {
      if (paramUUID == null)
        return false; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    ei ei1 = d(paramUUID);
    try {
    
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return (ei1 != null);
  }
  
  public void a(String paramString, UUID paramUUID) {
    try {
      if (a(paramString))
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (!((Optional)this.m.func_187225_a(ai)).isPresent())
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    ge.b.sendToServer(new g4(paramString, paramUUID, (UUID)((Optional)this.m.func_187225_a(ai)).get(), this.ab));
    this.ab = true;
  }
  
  public void func_70014_b(NBTTagCompound paramNBTTagCompound) {
    super.func_70014_b(paramNBTTagCompound);
    paramNBTTagCompound.func_74778_a("owner", ((UUID)((Optional)this.m.func_187225_a(ai)).get()).toString());
  }
  
  public void func_70037_a(NBTTagCompound paramNBTTagCompound) {
    super.func_70037_a(paramNBTTagCompound);
    this.m.func_187227_b(ai, Optional.of(UUID.fromString(paramNBTTagCompound.func_74779_i("owner"))));
    Z.add(this);
  }
  
  public void a(SoundEvent paramSoundEvent, float paramFloat1, float paramFloat2) {
    Vec3d vec3d = w();
    try {
      if (this.field_70170_p.field_72995_K) {
        this.field_70170_p.func_184134_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, paramSoundEvent, SoundCategory.NEUTRAL, paramFloat1, paramFloat2, false);
      } else {
        this.field_70170_p.func_184133_a(null, new BlockPos(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c), paramSoundEvent, SoundCategory.PLAYERS, paramFloat1, paramFloat2);
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
  }
  
  public void a(SoundEvent paramSoundEvent) {
    a(paramSoundEvent, 1.0F, 1.0F);
  }
  
  public void a(SoundEvent[] paramArrayOfSoundEvent) {
    a(paramArrayOfSoundEvent[func_70681_au().nextInt(paramArrayOfSoundEvent.length)], 1.0F, 1.0F);
  }
  
  public void a(SoundEvent paramSoundEvent, float paramFloat) {
    a(paramSoundEvent, paramFloat, 1.0F);
  }
  
  protected void U() {}
  
  private static ConcurrentModificationException a(ConcurrentModificationException paramConcurrentModificationException) {
    return paramConcurrentModificationException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\ei.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */