package com.trolmastercard.sexmod;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.World;
import net.minecraftforge.client.event.RenderHandEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.SoundKeyframeEvent;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

public class eq extends ew implements ai {
  public static final float aI = 2.0F;
  
  public static final DataParameter<String> ax = EntityDataManager.func_187226_a(eq.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(122);
  
  public static final DataParameter<Boolean> aA = EntityDataManager.func_187226_a(eq.class, DataSerializers.field_187198_h).func_187156_b().func_187161_a(126);
  
  int aJ = 0;
  
  int az = -1;
  
  int aG = 0;
  
  fp aw = fp.NULL;
  
  int aE = -1;
  
  boolean aC = false;
  
  boolean aB = true;
  
  boolean ay = true;
  
  boolean aF = false;
  
  boolean aH = false;
  
  String aD = "";
  
  public eq(World paramWorld) {
    super(paramWorld);
  }
  
  public eq(World paramWorld, UUID paramUUID) {
    super(paramWorld, paramUUID);
  }
  
  public float i() {
    return 0.9F;
  }
  
  public at a(int paramInt) {
    return new fv();
  }
  
  public String c(int paramInt) {
    return "textures/entity/kobold/hand.png";
  }
  
  public Vec3i b(int paramInt) {
    String[] arrayOfString = a(this);
    try {
      if (arrayOfString.length < 8)
        return super.b(paramInt); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return by.values()[Integer.parseInt(arrayOfString[7])].a();
  }
  
  protected void func_70088_a() {
    super.func_70088_a();
    eh eh = eh.values()[func_70681_au().nextInt((eh.values()).length)];
    this.m.func_187214_a(au, new BlockPos(eh.a()));
    this.m.func_187214_a(as, e3.ax.name());
    this.m.func_187214_a(aA, Boolean.valueOf(false));
    this.m.func_187214_a(ax, "");
  }
  
  public void b(String paramString, UUID paramUUID) {
    try {
      if ("anal".equals(paramString)) {
        b(paramUUID);
        b(fp.NELSON_INTRO);
        a(ah(), fp.NELSON_INTRO);
        f(0);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("paizuri".equals(paramString)) {
        b(paramUUID);
        b(fp.PAIZURI_START);
        a(ah(), fp.PAIZURI_START);
        f(0);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  public boolean b(EntityPlayer paramEntityPlayer) {
    Minecraft.func_71410_x().func_147108_a(new m(this, paramEntityPlayer, new String[] { "anal", "paizuri" }, null, false));
    return true;
  }
  
  public EntityPlayer c(EntityPlayer paramEntityPlayer) {
    UUID uUID = e();
    try {
      if (uUID == null)
        return paramEntityPlayer; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
    try {
      if (entityPlayer == null)
        return paramEntityPlayer; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return entityPlayer;
  }
  
  public boolean d() {
    try {
      if (e() != null) {
        try {
          if (!(Minecraft.func_71410_x()).field_71439_g.getPersistentID().equals(m()));
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return false;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public boolean z() {
    UUID uUID = e();
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (uUID == null);
  }
  
  public Vec3d c(Vec3d paramVec3d, float paramFloat) {
    UUID uUID = e();
    try {
      if (uUID == null)
        return paramVec3d; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
    try {
      if (entityPlayer == null)
        return paramVec3d; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Vec3d vec3d1 = entityPlayer.func_174791_d();
    Vec3d vec3d2 = new Vec3d(entityPlayer.field_70142_S, entityPlayer.field_70137_T, entityPlayer.field_70136_U);
    return b6.a(vec3d2, vec3d1, paramFloat);
  }
  
  void c(EntityPlayer paramEntityPlayer) {
    try {
      if (y() != fp.NULL)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (e() != null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (e3.d(paramEntityPlayer.getPersistentID())) {
        paramEntityPlayer.func_146105_b((ITextComponent)new TextComponentString("you are already carrying a Goblin"), true);
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    a(paramEntityPlayer.getPersistentID());
    b(fp.PICK_UP);
    b(45);
    EntityPlayer entityPlayer = k();
    try {
      if (entityPlayer == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      entityPlayer.func_189654_d(true);
      entityPlayer.field_70145_X = true;
      if (this.field_70170_p.field_72995_K)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ge.b.sendTo(new gz(false), (EntityPlayerMP)entityPlayer);
  }
  
  protected String a(StringBuilder paramStringBuilder) {
    e4.a(paramStringBuilder, 3);
    e4.a(paramStringBuilder, 2);
    e4.a(paramStringBuilder, 2);
    e4.a(paramStringBuilder, 7);
    e4.a(paramStringBuilder, 7);
    e4.a(paramStringBuilder, 5);
    e4.a(paramStringBuilder, (g5.values()).length - 1);
    e4.a(paramStringBuilder, (by.values()).length - 1);
    e4.a(paramStringBuilder, (eh.values()).length - 1);
    e4.c(paramStringBuilder, 0);
    return paramStringBuilder.toString();
  }
  
  public ArrayList<Integer> D() {
    return new b();
  }
  
  public List<Integer> u() {
    return Collections.singletonList(Integer.valueOf(2));
  }
  
  protected void a() {
    dg.e();
    dy.c();
  }
  
  public float func_70047_e() {
    return 0.75F;
  }
  
  public boolean o() {
    try {
      if (!Q()) {
        try {
          if (e() != null);
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return false;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public boolean a(fp paramfp, EntityPlayer paramEntityPlayer) {
    UUID uUID = e();
    try {
      if (uUID == null)
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
    try {
      if (entityPlayer == null)
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f1 = paramEntityPlayer.field_70177_z;
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f2 = (paramfp == fp.PICK_UP) ? 180.0F : 0.0F;
    float f3 = entityPlayer.field_70177_z - 90.0F + f2;
    float f4 = entityPlayer.field_70177_z + 90.0F + f2;
    try {
      if (f1 < f3)
        paramEntityPlayer.field_70177_z = f3; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (f1 > f4)
        paramEntityPlayer.field_70177_z = f4; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f5 = paramEntityPlayer.field_70125_A;
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f6 = (paramfp == fp.PICK_UP) ? 0.0F : 37.5F;
    try {
      if (f5 > f6)
        paramEntityPlayer.field_70125_A = f6; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return true;
  }
  
  public Vec3d b(Vec3d paramVec3d, float paramFloat) {
    UUID uUID = e();
    try {
      if (uUID == null)
        return paramVec3d; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
    try {
      if (entityPlayer == null)
        return paramVec3d; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f1 = b6.a(entityPlayer.field_70760_ar, entityPlayer.field_70761_aq, paramFloat);
    null = paramVec3d;
    float f2 = 135.0F;
    fp fp1 = y();
    if (fp1 == fp.PICK_UP) {
      null = new Vec3d(paramVec3d.field_72450_a, paramVec3d.field_72448_b, -paramVec3d.field_72449_c);
      f2 += 40.0F;
    } else if (fp1 != fp.START_THROWING) {
      null = null.func_178786_a(0.0D, 2.0D, 0.0D);
    } 
    return ck.a(null, f1 + f2);
  }
  
  @SideOnly(Side.CLIENT)
  void f() {
    EntityPlayer entityPlayer = k();
    try {
      if (entityPlayer == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (y() == fp.START_THROWING)
        try {
          entityPlayer.field_70128_L = false;
          if (!this.field_70170_p.field_72996_f.contains(entityPlayer))
            this.field_70170_p.func_72838_d((Entity)entityPlayer); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public void func_70071_h_() {
    try {
      e3.e(this);
      d();
      j();
      super.func_70071_h_();
      if (!this.field_70170_p.field_72995_K)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    f();
    fp fp1 = y();
    d(fp1);
    c(fp1);
    this.aw = fp1;
  }
  
  public boolean E() {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (e() != null);
  }
  
  void j() {
    fp fp1 = y();
    try {
      if (fp1 == fp.THROWN)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (fp1 == fp.START_THROWING)
        try {
          if (a() > 15)
            return; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    UUID uUID = e();
    try {
      if (uUID == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer1 = this.field_70170_p.func_152378_a(uUID);
    try {
      if (entityPlayer1 == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer2 = k();
    try {
      if (entityPlayer2 == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    entityPlayer2.field_70145_X = true;
    entityPlayer2.func_189654_d(true);
    entityPlayer2.func_70107_b(entityPlayer1.field_70165_t, entityPlayer1.field_70163_u + 2.0D, entityPlayer1.field_70161_v);
  }
  
  void d() {
    eq eq1 = this;
    int i = eq1.a();
    try {
      if (i == -1)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    eq1.c(++i);
    EntityPlayer entityPlayer = k();
    try {
      if (entityPlayer == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    if (i == 15) {
      Vec3d vec3d1 = e3.b(this);
      float f1 = e3.d(this);
      float f2 = e3.c(this);
      try {
        if (this.field_70170_p.field_72995_K)
          try {
            if (f())
              d3.a(true); 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          }  
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      Vec3d vec3d2 = e3.a(new Vec3d(0.0D, 0.0D, 1.5D), f1, f2);
      try {
        entityPlayer.field_70159_w = vec3d2.field_72450_a;
        entityPlayer.field_70181_x = vec3d2.field_72448_b;
        entityPlayer.field_70179_y = vec3d2.field_72449_c;
        if (!this.field_70170_p.field_72995_K)
          b(f2); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    } 
    try {
      entityPlayer.field_70145_X = false;
      entityPlayer.func_189654_d(false);
      if (i == 39) {
        c(-1);
        b(fp.THROWN);
        e((UUID)null);
        a((UUID)null);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public void func_70619_bc() {
    super.func_70619_bc();
    e3.a(this);
    o();
    e();
  }
  
  void e() {
    try {
      if (y() != fp.STAND_UP)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (++this.aJ < 37)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.aJ = 0;
    b(fp.NULL);
  }
  
  void o() {
    try {
      if (y() != fp.THROWN)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = k();
    try {
      if (entityPlayer == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!entityPlayer.field_70122_E)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    int i = d() + 1;
    try {
      a(i);
      if (i < 30)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    a(0);
    b(fp.STAND_UP);
  }
  
  @Nullable
  public UUID e() {
    String str = (String)this.m.func_187225_a(ax);
    try {
      if ("".equals(str))
        return null; 
    } catch (Exception exception) {
      throw a(null);
    } 
    try {
      return UUID.fromString((String)this.m.func_187225_a(ax));
    } catch (Exception exception) {
      exception.printStackTrace();
      return null;
    } 
  }
  
  public void a(UUID paramUUID) {
    try {
      if (paramUUID == null) {
        this.m.func_187227_b(ax, "");
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.m.func_187227_b(ax, paramUUID.toString());
  }
  
  public EntityPlayer r() {
    UUID uUID = e();
    try {
      if (uUID == null)
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return this.field_70170_p.func_152378_a(uUID);
  }
  
  public void c(int paramInt) {
    this.az = paramInt;
  }
  
  public int a() {
    return this.az;
  }
  
  public void a(int paramInt) {
    this.aG = paramInt;
  }
  
  public int d() {
    return this.aG;
  }
  
  public void a(fp paramfp) {
    this.aw = paramfp;
  }
  
  public fp b() {
    return this.aw;
  }
  
  public void b(int paramInt) {
    this.aE = paramInt;
  }
  
  public int c() {
    return this.aE;
  }
  
  public void g() {
    try {
      super.g();
      this.m.func_187227_b(aA, Boolean.valueOf(false));
      if (e() == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    a((UUID)null);
    EntityPlayer entityPlayer = k();
    try {
      if (entityPlayer == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ge.b.sendTo(new gz(true), (EntityPlayerMP)entityPlayer);
  }
  
  @SideOnly(Side.CLIENT)
  void c(fp paramfp) {
    try {
      if (paramfp == fp.NELSON_FAST)
        try {
          if (this.aw != fp.NELSON_FAST)
            this.aF = false; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  void d(fp paramfp) {
    Minecraft minecraft = Minecraft.func_71410_x();
    try {
      if (!minecraft.field_71439_g.getPersistentID().equals(ae()))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (minecraft.field_71474_y.field_74320_O != 0)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      switch (c.a[paramfp.ordinal()]) {
        case 1:
        case 2:
        case 3:
        case 4:
          minecraft.field_71474_y.field_74320_O = 2;
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public void a(List<Integer> paramList) {
    StringBuilder stringBuilder = new StringBuilder();
    Iterator<Integer> iterator = paramList.iterator();
    while (iterator.hasNext()) {
      int i = ((Integer)iterator.next()).intValue();
      e4.c(stringBuilder, i);
    } 
    e4.c(stringBuilder, 1);
    this.m.func_187227_b(at, stringBuilder.toString());
  }
  
  @Nullable
  protected fp c(fp paramfp) {
    try {
      switch (c.a[paramfp.ordinal()]) {
        case 5:
        case 6:
          return fp.PAIZURI_FAST;
        case 7:
          return fp.BREEDING_FAST_0;
        case 8:
          return fp.BREEDING_FAST_2;
        case 4:
          return fp.NELSON_FAST;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return null;
  }
  
  public void b(fp paramfp) {
    fp fp1 = y();
    try {
      if (fp1 == fp.PAIZURI_CUM)
        try {
          if (paramfp != fp.PAIZURI_SLOW) {
            try {
              if (paramfp == fp.PAIZURI_FAST)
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
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (fp1 == fp.NELSON_CUM)
        try {
          if (paramfp != fp.NELSON_SLOW) {
            try {
              if (paramfp == fp.NELSON_FAST)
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
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (fp1 == fp.BREEDING_CUM_0)
        try {
          if (paramfp != fp.BREEDING_SLOW_0) {
            try {
              if (paramfp == fp.BREEDING_FAST_0)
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
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.PAIZURI_START)
        try {
          if (!this.field_70170_p.field_72995_K)
            m(); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.NELSON_INTRO)
        try {
          if (!this.field_70170_p.field_72995_K)
            q(); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.NELSON_CUM)
        this.m.func_187227_b(aA, Boolean.valueOf(true)); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (fp1 == fp.NELSON_CUM)
        try {
          if (paramfp != fp.NELSON_CUM)
            this.m.func_187227_b(aA, Boolean.valueOf(false)); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    super.b(paramfp);
  }
  
  void q() {
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(ae());
    try {
      if (entityPlayer == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    b(entityPlayer.field_70177_z);
    this.field_70145_X = true;
    func_189654_d(true);
    entityPlayer.func_189654_d(true);
    entityPlayer.field_70145_X = true;
    entityPlayer.func_70634_a(entityPlayer.field_70165_t, entityPlayer.field_70163_u, entityPlayer.field_70161_v - 1.0D);
  }
  
  void m() {
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(ae());
    try {
      if (entityPlayer == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    b(entityPlayer.field_70177_z + 180.0F);
    this.field_70145_X = true;
    func_189654_d(true);
    entityPlayer.func_189654_d(true);
    entityPlayer.field_70145_X = true;
    entityPlayer.func_70634_a(entityPlayer.field_70165_t, entityPlayer.field_70163_u - 0.5D, entityPlayer.field_70161_v - 0.6000000238418579D);
    entityPlayer.field_70125_A = 70.0F;
    entityPlayer.field_70127_C = 70.0F;
  }
  
  public boolean l() {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (e() == null);
  }
  
  public void b(EntityPlayer paramEntityPlayer) {
    try {
      if (!paramEntityPlayer.getPersistentID().equals(e()))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    s.a.a(this);
    a(false);
    b(fp.NULL);
    a((UUID)null);
  }
  
  protected fp a(fp paramfp) {
    try {
      switch (c.a[paramfp.ordinal()]) {
        case 6:
        case 9:
        case 10:
          return fp.PAIZURI_CUM;
        case 11:
          return fp.BREEDING_CUM_1;
        case 8:
        case 12:
          return fp.BREEDING_CUM_2;
        case 2:
        case 4:
          return fp.NELSON_CUM;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return null;
  }
  
  protected <E extends software.bernie.geckolib3.core.IAnimatable> PlayState a(AnimationEvent<E> paramAnimationEvent) {
    // Byte code:
    //   0: aload_0
    //   1: getfield field_70170_p : Lnet/minecraft/world/World;
    //   4: instanceof com/trolmastercard/sexmod/gj
    //   7: ifeq -> 18
    //   10: getstatic software/bernie/geckolib3/core/PlayState.STOP : Lsoftware/bernie/geckolib3/core/PlayState;
    //   13: areturn
    //   14: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   17: athrow
    //   18: aload_1
    //   19: invokevirtual getController : ()Lsoftware/bernie/geckolib3/core/controller/AnimationController;
    //   22: invokevirtual getName : ()Ljava/lang/String;
    //   25: astore_2
    //   26: iconst_m1
    //   27: istore_3
    //   28: aload_2
    //   29: invokevirtual hashCode : ()I
    //   32: lookupswitch default -> 114, -1422950858 -> 103, -103677777 -> 89, 3128418 -> 68
    //   68: aload_2
    //   69: ldc 'eyes'
    //   71: invokevirtual equals : (Ljava/lang/Object;)Z
    //   74: ifeq -> 114
    //   77: goto -> 84
    //   80: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   83: athrow
    //   84: iconst_0
    //   85: istore_3
    //   86: goto -> 114
    //   89: aload_2
    //   90: ldc 'movement'
    //   92: invokevirtual equals : (Ljava/lang/Object;)Z
    //   95: ifeq -> 114
    //   98: iconst_1
    //   99: istore_3
    //   100: goto -> 114
    //   103: aload_2
    //   104: ldc 'action'
    //   106: invokevirtual equals : (Ljava/lang/Object;)Z
    //   109: ifeq -> 114
    //   112: iconst_2
    //   113: istore_3
    //   114: iload_3
    //   115: tableswitch default -> 1262, 0 -> 140, 1 -> 200, 2 -> 517
    //   140: aload_0
    //   141: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   144: getstatic com/trolmastercard/sexmod/fp.NULL : Lcom/trolmastercard/sexmod/fp;
    //   147: if_acmpne -> 174
    //   150: goto -> 157
    //   153: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   156: athrow
    //   157: aload_0
    //   158: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   161: getfield autoBlink : Z
    //   164: ifne -> 189
    //   167: goto -> 174
    //   170: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   173: athrow
    //   174: aload_0
    //   175: ldc 'animation.goblin.null'
    //   177: iconst_1
    //   178: aload_1
    //   179: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   182: goto -> 1262
    //   185: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   188: athrow
    //   189: aload_0
    //   190: ldc 'animation.goblin.blink'
    //   192: iconst_1
    //   193: aload_1
    //   194: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   197: goto -> 1262
    //   200: aload_0
    //   201: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   204: getstatic com/trolmastercard/sexmod/fp.NULL : Lcom/trolmastercard/sexmod/fp;
    //   207: if_acmpeq -> 225
    //   210: aload_0
    //   211: ldc 'animation.goblin.null'
    //   213: iconst_1
    //   214: aload_1
    //   215: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   218: goto -> 1262
    //   221: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   224: athrow
    //   225: aload_0
    //   226: getfield ak : Z
    //   229: ifeq -> 247
    //   232: aload_0
    //   233: ldc 'animation.goblin.sit'
    //   235: iconst_1
    //   236: aload_1
    //   237: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   240: goto -> 1262
    //   243: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   246: athrow
    //   247: aload_0
    //   248: getfield E : Lsoftware/bernie/geckolib3/core/controller/AnimationController;
    //   251: invokevirtual getCurrentAnimation : ()Lsoftware/bernie/geckolib3/core/builder/Animation;
    //   254: ifnull -> 323
    //   257: aload_0
    //   258: getfield E : Lsoftware/bernie/geckolib3/core/controller/AnimationController;
    //   261: invokevirtual getCurrentAnimation : ()Lsoftware/bernie/geckolib3/core/builder/Animation;
    //   264: getfield animationName : Ljava/lang/String;
    //   267: ldc 'fly'
    //   269: invokevirtual contains : (Ljava/lang/CharSequence;)Z
    //   272: ifeq -> 323
    //   275: goto -> 282
    //   278: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   281: athrow
    //   282: aload_0
    //   283: getfield af : Z
    //   286: ifeq -> 323
    //   289: goto -> 296
    //   292: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   295: athrow
    //   296: aload_0
    //   297: aload_0
    //   298: getfield aC : Z
    //   301: ifne -> 319
    //   304: goto -> 311
    //   307: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   310: athrow
    //   311: iconst_1
    //   312: goto -> 320
    //   315: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   318: athrow
    //   319: iconst_0
    //   320: putfield aC : Z
    //   323: aload_0
    //   324: getfield af : Z
    //   327: ifne -> 382
    //   330: aload_0
    //   331: new java/lang/StringBuilder
    //   334: dup
    //   335: invokespecial <init> : ()V
    //   338: ldc 'animation.goblin.fly'
    //   340: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   343: aload_0
    //   344: getfield aC : Z
    //   347: ifeq -> 366
    //   350: goto -> 357
    //   353: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   356: athrow
    //   357: ldc '2'
    //   359: goto -> 368
    //   362: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   365: athrow
    //   366: ldc ''
    //   368: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   371: invokevirtual toString : ()Ljava/lang/String;
    //   374: iconst_1
    //   375: aload_1
    //   376: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   379: goto -> 1262
    //   382: aload_0
    //   383: getfield ao : Ljavax/vecmath/Vector2f;
    //   386: getfield x : F
    //   389: invokestatic abs : (F)F
    //   392: aload_0
    //   393: getfield ao : Ljavax/vecmath/Vector2f;
    //   396: getfield y : F
    //   399: invokestatic abs : (F)F
    //   402: fadd
    //   403: fconst_0
    //   404: fcmpl
    //   405: ifle -> 506
    //   408: aload_0
    //   409: getfield aj : Z
    //   412: ifeq -> 447
    //   415: goto -> 422
    //   418: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   421: athrow
    //   422: aload_0
    //   423: getfield E : Lsoftware/bernie/geckolib3/core/controller/AnimationController;
    //   426: ldc2_w 1.2000000476837158
    //   429: invokevirtual setAnimationSpeed : (D)V
    //   432: aload_0
    //   433: ldc 'animation.goblin.running'
    //   435: iconst_1
    //   436: aload_1
    //   437: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   440: goto -> 1262
    //   443: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   446: athrow
    //   447: aload_0
    //   448: getfield ao : Ljavax/vecmath/Vector2f;
    //   451: getfield y : F
    //   454: ldc -0.1
    //   456: fcmpl
    //   457: iflt -> 485
    //   460: aload_0
    //   461: getfield E : Lsoftware/bernie/geckolib3/core/controller/AnimationController;
    //   464: ldc2_w 2.0
    //   467: invokevirtual setAnimationSpeed : (D)V
    //   470: aload_0
    //   471: ldc 'animation.goblin.walk'
    //   473: iconst_1
    //   474: aload_1
    //   475: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   478: goto -> 1262
    //   481: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   484: athrow
    //   485: aload_0
    //   486: getfield E : Lsoftware/bernie/geckolib3/core/controller/AnimationController;
    //   489: ldc2_w 1.5
    //   492: invokevirtual setAnimationSpeed : (D)V
    //   495: aload_0
    //   496: ldc 'animation.goblin.backwards_walk'
    //   498: iconst_1
    //   499: aload_1
    //   500: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   503: goto -> 1262
    //   506: aload_0
    //   507: ldc 'animation.goblin.idle'
    //   509: iconst_1
    //   510: aload_1
    //   511: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   514: goto -> 1262
    //   517: invokestatic func_71410_x : ()Lnet/minecraft/client/Minecraft;
    //   520: astore #4
    //   522: aload #4
    //   524: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   527: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   530: aload_0
    //   531: invokevirtual e : ()Ljava/util/UUID;
    //   534: invokevirtual equals : (Ljava/lang/Object;)Z
    //   537: ifeq -> 567
    //   540: aload #4
    //   542: getfield field_71474_y : Lnet/minecraft/client/settings/GameSettings;
    //   545: getfield field_74320_O : I
    //   548: ifne -> 567
    //   551: goto -> 558
    //   554: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   557: athrow
    //   558: ldc '1'
    //   560: goto -> 569
    //   563: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   566: athrow
    //   567: ldc '3'
    //   569: astore #5
    //   571: getstatic com/trolmastercard/sexmod/eq$c.a : [I
    //   574: aload_0
    //   575: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   578: invokevirtual ordinal : ()I
    //   581: iaload
    //   582: tableswitch default -> 1262, 1 -> 979, 2 -> 934, 3 -> 878, 4 -> 889, 5 -> 1243, 6 -> 1190, 7 -> 1023, 8 -> 1068, 9 -> 1221, 10 -> 1232, 11 -> 1168, 12 -> 1124, 13 -> 720, 14 -> 735, 15 -> 758, 16 -> 781, 17 -> 792, 18 -> 803, 19 -> 814, 20 -> 825, 21 -> 856, 22 -> 867, 23 -> 990, 24 -> 1001, 25 -> 1012, 26 -> 1079, 27 -> 1135, 28 -> 1146, 29 -> 1157, 30 -> 1179, 31 -> 1254
    //   720: aload_0
    //   721: ldc 'animation.goblin.shoulder_idle'
    //   723: iconst_1
    //   724: aload_1
    //   725: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   728: goto -> 1262
    //   731: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   734: athrow
    //   735: aload_0
    //   736: ldc 'animation.goblin.pick_up_%sperson'
    //   738: iconst_1
    //   739: anewarray java/lang/Object
    //   742: dup
    //   743: iconst_0
    //   744: aload #5
    //   746: aastore
    //   747: invokestatic format : (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    //   750: iconst_1
    //   751: aload_1
    //   752: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   755: goto -> 1262
    //   758: aload_0
    //   759: ldc 'animation.goblin.throw_%sperson'
    //   761: iconst_1
    //   762: anewarray java/lang/Object
    //   765: dup
    //   766: iconst_0
    //   767: aload #5
    //   769: aastore
    //   770: invokestatic format : (Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;
    //   773: iconst_1
    //   774: aload_1
    //   775: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   778: goto -> 1262
    //   781: aload_0
    //   782: ldc 'animation.goblin.thrown'
    //   784: iconst_1
    //   785: aload_1
    //   786: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   789: goto -> 1262
    //   792: aload_0
    //   793: ldc 'animation.goblin.null'
    //   795: iconst_1
    //   796: aload_1
    //   797: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   800: goto -> 1262
    //   803: aload_0
    //   804: ldc 'animation.goblin.stand_up'
    //   806: iconst_0
    //   807: aload_1
    //   808: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   811: goto -> 1262
    //   814: aload_0
    //   815: ldc 'animation.goblin.strip'
    //   817: iconst_0
    //   818: aload_1
    //   819: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   822: goto -> 1262
    //   825: aload_0
    //   826: new java/lang/StringBuilder
    //   829: dup
    //   830: invokespecial <init> : ()V
    //   833: ldc 'animation.goblin.attack'
    //   835: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   838: aload_0
    //   839: getfield S : I
    //   842: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   845: invokevirtual toString : ()Ljava/lang/String;
    //   848: iconst_0
    //   849: aload_1
    //   850: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   853: goto -> 1262
    //   856: aload_0
    //   857: ldc 'animation.goblin.bowcharge'
    //   859: iconst_0
    //   860: aload_1
    //   861: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   864: goto -> 1262
    //   867: aload_0
    //   868: ldc 'animation.goblin.sit'
    //   870: iconst_1
    //   871: aload_1
    //   872: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   875: goto -> 1262
    //   878: aload_0
    //   879: ldc 'animation.goblin.nelson_intro'
    //   881: iconst_1
    //   882: aload_1
    //   883: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   886: goto -> 1262
    //   889: aload_0
    //   890: new java/lang/StringBuilder
    //   893: dup
    //   894: invokespecial <init> : ()V
    //   897: ldc 'animation.goblin.nelson_slow'
    //   899: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   902: aload_0
    //   903: getfield ay : Z
    //   906: ifeq -> 918
    //   909: ldc ''
    //   911: goto -> 920
    //   914: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   917: athrow
    //   918: ldc '2'
    //   920: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   923: invokevirtual toString : ()Ljava/lang/String;
    //   926: iconst_1
    //   927: aload_1
    //   928: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   931: goto -> 1262
    //   934: aload_0
    //   935: new java/lang/StringBuilder
    //   938: dup
    //   939: invokespecial <init> : ()V
    //   942: ldc 'animation.goblin.nelson_fast'
    //   944: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   947: aload_0
    //   948: getfield aF : Z
    //   951: ifeq -> 963
    //   954: ldc 'c'
    //   956: goto -> 965
    //   959: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   962: athrow
    //   963: ldc 's'
    //   965: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   968: invokevirtual toString : ()Ljava/lang/String;
    //   971: iconst_1
    //   972: aload_1
    //   973: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   976: goto -> 1262
    //   979: aload_0
    //   980: ldc 'animation.goblin.nelson_cum'
    //   982: iconst_1
    //   983: aload_1
    //   984: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   987: goto -> 1262
    //   990: aload_0
    //   991: ldc 'animation.goblin.breeding_intro_1'
    //   993: iconst_1
    //   994: aload_1
    //   995: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   998: goto -> 1262
    //   1001: aload_0
    //   1002: ldc 'animation.goblin.breeding_intro_2'
    //   1004: iconst_1
    //   1005: aload_1
    //   1006: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1009: goto -> 1262
    //   1012: aload_0
    //   1013: ldc 'animation.goblin.breeding_intro_3'
    //   1015: iconst_1
    //   1016: aload_1
    //   1017: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1020: goto -> 1262
    //   1023: aload_0
    //   1024: new java/lang/StringBuilder
    //   1027: dup
    //   1028: invokespecial <init> : ()V
    //   1031: ldc 'animation.goblin.breeding_slow_1'
    //   1033: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1036: aload_0
    //   1037: getfield aB : Z
    //   1040: ifeq -> 1052
    //   1043: ldc 'l'
    //   1045: goto -> 1054
    //   1048: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   1051: athrow
    //   1052: ldc 'r'
    //   1054: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1057: invokevirtual toString : ()Ljava/lang/String;
    //   1060: iconst_1
    //   1061: aload_1
    //   1062: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1065: goto -> 1262
    //   1068: aload_0
    //   1069: ldc 'animation.goblin.breeding_slow_3'
    //   1071: iconst_1
    //   1072: aload_1
    //   1073: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1076: goto -> 1262
    //   1079: aload_0
    //   1080: new java/lang/StringBuilder
    //   1083: dup
    //   1084: invokespecial <init> : ()V
    //   1087: ldc 'animation.goblin.breeding_fast_1'
    //   1089: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1092: aload_0
    //   1093: getfield aH : Z
    //   1096: ifeq -> 1108
    //   1099: ldc 'c'
    //   1101: goto -> 1110
    //   1104: invokestatic a : (Ljava/lang/Exception;)Ljava/lang/Exception;
    //   1107: athrow
    //   1108: ldc 's'
    //   1110: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1113: invokevirtual toString : ()Ljava/lang/String;
    //   1116: iconst_1
    //   1117: aload_1
    //   1118: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1121: goto -> 1262
    //   1124: aload_0
    //   1125: ldc 'animation.goblin.breeding_fast_3'
    //   1127: iconst_1
    //   1128: aload_1
    //   1129: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1132: goto -> 1262
    //   1135: aload_0
    //   1136: ldc 'animation.goblin.breeding_cum_1'
    //   1138: iconst_1
    //   1139: aload_1
    //   1140: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1143: goto -> 1262
    //   1146: aload_0
    //   1147: ldc 'animation.goblin.breeding_cum_2'
    //   1149: iconst_1
    //   1150: aload_1
    //   1151: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1154: goto -> 1262
    //   1157: aload_0
    //   1158: ldc 'animation.goblin.breeding_cum_3'
    //   1160: iconst_1
    //   1161: aload_1
    //   1162: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1165: goto -> 1262
    //   1168: aload_0
    //   1169: ldc 'animation.goblin.breeding_2'
    //   1171: iconst_1
    //   1172: aload_1
    //   1173: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1176: goto -> 1262
    //   1179: aload_0
    //   1180: ldc 'animation.goblin.paizuri_start'
    //   1182: iconst_1
    //   1183: aload_1
    //   1184: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1187: goto -> 1262
    //   1190: aload_0
    //   1191: new java/lang/StringBuilder
    //   1194: dup
    //   1195: invokespecial <init> : ()V
    //   1198: ldc 'animation.goblin.paizuri_slow'
    //   1200: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1203: aload_0
    //   1204: getfield aD : Ljava/lang/String;
    //   1207: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   1210: invokevirtual toString : ()Ljava/lang/String;
    //   1213: iconst_1
    //   1214: aload_1
    //   1215: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1218: goto -> 1262
    //   1221: aload_0
    //   1222: ldc 'animation.goblin.paizuri_fast'
    //   1224: iconst_1
    //   1225: aload_1
    //   1226: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1229: goto -> 1262
    //   1232: aload_0
    //   1233: ldc 'animation.goblin.paizuri_fast_countinues'
    //   1235: iconst_1
    //   1236: aload_1
    //   1237: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1240: goto -> 1262
    //   1243: aload_0
    //   1244: ldc 'animation.goblin.paizuri_idle'
    //   1246: iconst_1
    //   1247: aload_1
    //   1248: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1251: goto -> 1262
    //   1254: aload_0
    //   1255: ldc 'animation.goblin.paizuri_cum'
    //   1257: iconst_1
    //   1258: aload_1
    //   1259: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   1262: getstatic software/bernie/geckolib3/core/PlayState.CONTINUE : Lsoftware/bernie/geckolib3/core/PlayState;
    //   1265: areturn
    // Exception table:
    //   from	to	target	type
    //   0	14	14	java/lang/RuntimeException
    //   28	77	80	java/lang/RuntimeException
    //   114	150	153	java/lang/RuntimeException
    //   140	167	170	java/lang/RuntimeException
    //   157	185	185	java/lang/RuntimeException
    //   200	221	221	java/lang/RuntimeException
    //   225	243	243	java/lang/RuntimeException
    //   247	275	278	java/lang/RuntimeException
    //   257	289	292	java/lang/RuntimeException
    //   282	304	307	java/lang/RuntimeException
    //   296	315	315	java/lang/RuntimeException
    //   323	350	353	java/lang/RuntimeException
    //   330	362	362	java/lang/RuntimeException
    //   382	415	418	java/lang/RuntimeException
    //   408	443	443	java/lang/RuntimeException
    //   447	481	481	java/lang/RuntimeException
    //   522	551	554	java/lang/RuntimeException
    //   540	563	563	java/lang/RuntimeException
    //   571	731	731	java/lang/RuntimeException
    //   889	914	914	java/lang/RuntimeException
    //   934	959	959	java/lang/RuntimeException
    //   1023	1048	1048	java/lang/RuntimeException
    //   1079	1104	1104	java/lang/RuntimeException
  }
  
  @SideOnly(Side.CLIENT)
  public void registerControllers(AnimationData paramAnimationData) {
    try {
      if (this.C == null)
        p(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    AnimationController.ISoundListener iSoundListener = paramSoundKeyframeEvent -> {
        String str = paramSoundKeyframeEvent.sound;
        byte b = -1;
        try {
          switch (str.hashCode()) {
            case -1961942550:
              if (str.equals("attackDone"))
                b = 0; 
              break;
            case 555758782:
              if (str.equals("catchEh"))
                b = 1; 
              break;
            case 1911168065:
              if (str.equals("catchAkward"))
                b = 2; 
              break;
            case 1508781609:
              if (str.equals("catchWell"))
                b = 3; 
              break;
            case -1906421909:
              if (str.equals("catchRather"))
                b = 4; 
              break;
            case 555759027:
              if (str.equals("catchMe"))
                b = 5; 
              break;
            case 1508225245:
              if (str.equals("catchDone"))
                b = 6; 
              break;
            case 1937367685:
              if (str.equals("catchBjDone"))
                b = 7; 
              break;
            case -257095285:
              if (str.equals("paizuriChoice"))
                b = 8; 
              break;
            case -85206549:
              if (str.equals("paizuriBoth"))
                b = 9; 
              break;
            case -1471320445:
              if (str.equals("paizruiUse"))
                b = 10; 
              break;
            case 214655774:
              if (str.equals("paizuriSwitch"))
                b = 11; 
              break;
            case 110550847:
              if (str.equals("touch"))
                b = 12; 
              break;
            case 106857100:
              if (str.equals("pound"))
                b = 13; 
              break;
            case -362733489:
              if (str.equals("paizuri_startDone"))
                b = 14; 
              break;
            case 1179204456:
              if (str.equals("paizuriFastDone"))
                b = 15; 
              break;
            case -2086748547:
              if (str.equals("paizuriFastReady"))
                b = 16; 
              break;
            case -773653315:
              if (str.equals("paizuriFastContinuesReady"))
                b = 17; 
              break;
            case -1402440057:
              if (str.equals("neslon_fastBackSwitch"))
                b = 18; 
              break;
            case 1216022981:
              if (str.equals("smallPound"))
                b = 19; 
              break;
            case -1471338293:
              if (str.equals("paizruiCam"))
                b = 20; 
              break;
            case 403702091:
              if (str.equals("blackScreen"))
                b = 21; 
              break;
            case 403932052:
              if (str.equals("cumSound"))
                b = 22; 
              break;
            case -1255179071:
              if (str.equals("jumpCam"))
                b = 23; 
              break;
            case -1502522566:
              if (str.equals("breedingHmm"))
                b = 24; 
              break;
            case -816950732:
              if (str.equals("breedingFound"))
                b = 25; 
              break;
            case 414606590:
              if (str.equals("breedingEnough"))
                b = 26; 
              break;
            case 666280273:
              if (str.equals("breedingCam2"))
                b = 27; 
              break;
            case 642185664:
              if (str.equals("breedingIntroDone"))
                b = 28; 
              break;
            case -1257666335:
              if (str.equals("breeding_slow1Done"))
                b = 29; 
              break;
            case -2057479322:
              if (str.equals("breeding_fast1Done"))
                b = 30; 
              break;
            case 655269439:
              if (str.equals("breeding_fast1Ready"))
                b = 31; 
              break;
            case 98875:
              if (str.equals("cum"))
                b = 32; 
              break;
            case -1999384079:
              if (str.equals("breeding_intro_3Done"))
                b = 33; 
              break;
            case -1532770072:
              if (str.equals("breeding_3_wiggle"))
                b = 34; 
              break;
            case 1942611875:
              if (str.equals("breeding_fast_3Done"))
                b = 35; 
              break;
            case -2000307600:
              if (str.equals("breeding_intro_2Done"))
                b = 36; 
              break;
            case 1258509061:
              if (str.equals("breeding_cumCam"))
                b = 37; 
              break;
            case -1583482882:
              if (str.equals("neslon_introDone"))
                b = 38; 
              break;
            case 408494917:
              if (str.equals("nelson_slowDone"))
                b = 39; 
              break;
            case 45790400:
              if (str.equals("neslon_fastSwitch"))
                b = 40; 
              break;
            case 662391035:
              if (str.equals("nelsonFastDone"))
                b = 41; 
              break;
            case 989222323:
              if (str.equals("paizuriCumDone"))
                b = 42; 
              break;
            case -1186189829:
              if (str.equals("nelson_cumDone"))
                b = 43; 
              break;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        try {
          EntityPlayerSP entityPlayerSP;
          switch (b) {
            case 0:
              try {
                if (++this.S == 3)
                  this.S = 0; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 1:
              a("ehh..");
              a(c.MISC_PLOB);
              break;
            case 2:
              a("awkward..");
              a(c.MISC_PLOB);
              break;
            case 3:
              a("well...");
              a(c.MISC_PLOB);
              break;
            case 4:
              a("would you rather have this stupid... thing?");
              a(c.MISC_PLOB);
              break;
            case 5:
              a("...or use me?~");
              a(c.MISC_PLOB);
              break;
            case 6:
              try {
                if ("bj".equals(this.m.func_187225_a(h)))
                  b(fp.CATCH_BJ); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 7:
              b(fp.CATCH_BJ_IDLE);
              if (n()) {
                EntityPlayerSP entityPlayerSP1 = (Minecraft.func_71410_x()).field_71439_g;
                a((EntityPlayer)entityPlayerSP1, this, new String[] { "use her", "take ur stuff back" }, (ItemStack[])null, false);
              } 
              break;
            case 8:
              a("good choice!~");
              a(c.MISC_PLOB);
              break;
            case 9:
              a("...for both of us!");
              a(c.MISC_PLOB);
              break;
            case 10:
              a("now use me like a fuck toy!~");
              a(c.MISC_PLOB);
              break;
            case 11:
              try {
                if (func_70681_au().nextBoolean())
                  break; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
              
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              this.aD = "".equals(this.aD) ? "2" : "";
              break;
            case 12:
              a(c.MISC_TOUCH, 3.0F);
              break;
            case 13:
              try {
                a(c.MISC_POUNDING);
                if (n())
                  ds.a(0.03999999910593033D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 14:
              try {
                b(fp.PAIZURI_IDLE);
                if (n())
                  ds.d(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 15:
              b(fp.PAIZURI_SLOW);
              break;
            case 16:
              try {
                if (!n())
                  break; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (d3.d)
                  b(fp.PAIZURI_FAST_CONTINUES); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 17:
            case 18:
              try {
                if (n())
                  try {
                    if (d3.d)
                      N(); 
                  } catch (RuntimeException runtimeException) {
                    throw a(null);
                  }  
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 19:
              try {
                a(c.MISC_POUNDING, 0.25F);
                if (n())
                  ds.a(0.019999999552965164D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 20:
              try {
                if (!n())
                  break; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
              ((EntityPlayer)entityPlayerSP).field_70125_A = 70.0F;
              ((EntityPlayer)entityPlayerSP).field_70127_C = 70.0F;
              break;
            case 21:
              try {
                if (n())
                  fh.b(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 22:
              a(c.MISC_SMALLINSERTS, 3.0F);
              break;
            case 23:
              if (n()) {
                Minecraft minecraft = Minecraft.func_71410_x();
                minecraft.field_71439_g.field_70177_z = I().floatValue() + 170.0F;
                minecraft.field_71439_g.field_70125_A = -20.0F;
                minecraft.field_71439_g.field_70759_as = minecraft.field_71439_g.field_70177_z;
                minecraft.field_71474_y.field_74320_O = 2;
              } 
              break;
            case 24:
              if (n()) {
                Minecraft minecraft = Minecraft.func_71410_x();
                minecraft.field_71439_g.field_70177_z = I().floatValue() + 180.0F;
                minecraft.field_71439_g.field_70125_A = -15.0F;
                minecraft.field_71439_g.field_70759_as = minecraft.field_71439_g.field_70177_z;
                minecraft.field_71474_y.field_74320_O = 0;
              } 
              a("hmm...");
              a(c.MISC_PLOB);
              break;
            case 25:
              a("guess we found a worthy breeding partner!");
              a(c.MISC_PLOB);
              break;
            case 26:
              a("Eh.. go pin him down, before he runs off!");
              a(c.MISC_PLOB);
              break;
            case 27:
              if (n()) {
                Minecraft minecraft = Minecraft.func_71410_x();
                minecraft.field_71474_y.field_74320_O = 2;
                minecraft.field_71439_g.field_70177_z = I().floatValue() - 120.0F;
                minecraft.field_71439_g.field_70125_A = -30.0F;
              } 
            case 28:
              try {
                b(fp.BREEDING_SLOW_0);
                if (n())
                  ds.d(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 29:
              try {
                if (func_70681_au().nextBoolean()) {
                  try {
                  
                  } catch (RuntimeException runtimeException) {
                    throw a(null);
                  } 
                  this.aB = !this.aB;
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (n())
                  try {
                    if (d3.d) {
                      b(fp.BREEDING_FAST_0);
                      this.aH = false;
                    } 
                  } catch (RuntimeException runtimeException) {
                    throw a(null);
                  }  
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 30:
              try {
                b(fp.BREEDING_SLOW_0);
                if (!n())
                  break; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              this.aH = false;
              break;
            case 31:
              try {
                if (!n())
                  break; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (d3.d) {
                  this.aH = true;
                  N();
                  this.C.tickOffset = 0.0D;
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 32:
              a(c.MISC_SMALLINSERTS, 2.0F);
              break;
            case 33:
              b(fp.BREEDING_SLOW_2);
              break;
            case 34:
              try {
                if (func_70681_au().nextBoolean())
                  this.C.tickOffset = 0.0D; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 35:
              try {
                if (!n())
                  break; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (!d3.d)
                  b(fp.BREEDING_SLOW_2); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 36:
              b(fp.BREEDING_1);
              break;
            case 37:
              if (n()) {
                Minecraft minecraft = Minecraft.func_71410_x();
                minecraft.field_71474_y.field_74320_O = 0;
                minecraft.field_71439_g.field_70177_z = I().floatValue() + 180.0F;
                minecraft.field_71439_g.field_70125_A = -15.0F;
                minecraft.field_71439_g.field_70759_as = minecraft.field_71439_g.field_70177_z;
                minecraft.field_71474_y.field_74320_O = 0;
              } 
              break;
            case 38:
              try {
                b(fp.NELSON_SLOW);
                if (n())
                  ds.d(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 39:
              try {
                if (func_70681_au().nextBoolean()) {
                  try {
                  
                  } catch (RuntimeException runtimeException) {
                    throw a(null);
                  } 
                  this.ay = !this.ay;
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 40:
              try {
                if (!n()) {
                  this.aF = true;
                  return;
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (d3.d)
                  this.aF = true; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 41:
              try {
                this.aF = false;
                if (n())
                  b(fp.NELSON_SLOW); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 42:
            case 43:
              try {
                if (n()) {
                  r();
                  b(fp.NULL);
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      };
    this.C.registerSoundListener(iSoundListener);
    this.E.transitionLengthTicks = 2.0D;
    paramAnimationData.addAnimationController(this.C);
    paramAnimationData.addAnimationController(this.E);
    paramAnimationData.addAnimationController(this.s);
  }
  
  private static Exception a(Exception paramException) {
    return paramException;
  }
  
  public static class a {
    HashSet<EntityPlayer> a = new HashSet<>();
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void a(RenderHandEvent param1RenderHandEvent) {
      ei ei = ei.g((EntityPlayer)(Minecraft.func_71410_x()).field_71439_g);
      try {
        if (ei == null)
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (!(ei instanceof ai))
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (((ai)ei).e() != null)
          param1RenderHandEvent.setCanceled(true); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    }
    
    @SubscribeEvent
    public void a(TickEvent.PlayerTickEvent param1PlayerTickEvent) {
      EntityPlayer entityPlayer = param1PlayerTickEvent.player;
      try {
        if (entityPlayer == null)
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      a(entityPlayer);
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void a(TickEvent.RenderTickEvent param1RenderTickEvent) {
      try {
        if (param1RenderTickEvent.phase == TickEvent.Phase.END)
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      EntityPlayerSP entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
      try {
        if (entityPlayerSP == null)
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      a((EntityPlayer)entityPlayerSP);
    }
    
    void a(EntityPlayer param1EntityPlayer) {
      ei ei = ei.g(param1EntityPlayer);
      try {
        if (!(ei instanceof eq))
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      fp fp = ei.y();
      try {
        if (fp == fp.THROWN)
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (fp == fp.START_THROWING)
          try {
            if (((ai)ei).a() > 15)
              return; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          }  
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      UUID uUID = ((eq)ei).e();
      try {
        if (uUID == null)
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      EntityPlayer entityPlayer = param1EntityPlayer.field_70170_p.func_152378_a(uUID);
      try {
        if (entityPlayer == null)
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      param1EntityPlayer.field_70145_X = true;
      param1EntityPlayer.func_189654_d(true);
      ei.field_70145_X = true;
      ei.func_189654_d(true);
      param1EntityPlayer.func_70107_b(entityPlayer.field_70165_t, entityPlayer.field_70163_u + 2.0D, entityPlayer.field_70161_v);
      param1EntityPlayer.field_70142_S = entityPlayer.field_70142_S;
      entityPlayer.field_70137_T += 2.0D;
      param1EntityPlayer.field_70136_U = entityPlayer.field_70136_U;
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void a(RenderWorldLastEvent param1RenderWorldLastEvent) {
      Minecraft minecraft = Minecraft.func_71410_x();
      RenderManager renderManager = minecraft.func_175598_ae();
      EntityPlayerSP entityPlayerSP = minecraft.field_71439_g;
      try {
        if (minecraft.field_71439_g == null)
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      Vec3d vec3d = entityPlayerSP.func_174791_d();
      for (EntityPlayer entityPlayer : this.a) {
        Vec3d vec3d1 = entityPlayer.func_174791_d();
        Vec3d vec3d2 = vec3d1.func_178788_d(vec3d);
        renderManager.func_188391_a((Entity)entityPlayer, vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c, 69.0F, param1RenderWorldLastEvent.getPartialTicks(), true);
      } 
      GlStateManager.func_179145_e();
      GlStateManager.func_179126_j();
      GlStateManager.func_179141_d();
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void b(TickEvent.RenderTickEvent param1RenderTickEvent) {
      try {
        if (param1RenderTickEvent.phase == TickEvent.Phase.START) {
          b();
        } else {
          a();
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    }
    
    @SideOnly(Side.CLIENT)
    void a() {
      for (EntityPlayer entityPlayer : this.a)
        entityPlayer.field_70128_L = true; 
    }
    
    @SideOnly(Side.CLIENT)
    void b() {
      this.a.clear();
      Minecraft minecraft = Minecraft.func_71410_x();
      EntityPlayerSP entityPlayerSP = minecraft.field_71439_g;
      try {
        if (minecraft.field_71441_e == null)
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      for (EntityPlayer entityPlayer : minecraft.field_71441_e.field_73010_i) {
        try {
          if (entityPlayer == entityPlayerSP)
            continue; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        ei ei = ei.g(entityPlayer);
        try {
          if (!(ei instanceof eq))
            continue; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        eq eq = (eq)ei;
        try {
          if (eq.e() == null)
            continue; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        fp fp = eq.y();
        try {
          if (fp != fp.THROWN)
            try {
              if (fp != fp.START_THROWING) {
                this.a.add(entityPlayer);
                entityPlayer.field_70128_L = false;
                continue;
              } 
              return;
            } catch (RuntimeException runtimeException) {
              throw a(null);
            }  
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return;
      } 
    }
    
    @SubscribeEvent
    public void a(PlayerInteractEvent.EntityInteract param1EntityInteract) {
      EntityPlayer entityPlayer = param1EntityInteract.getEntityPlayer();
      try {
        if (!entityPlayer.func_70093_af())
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (!(param1EntityInteract.getTarget() instanceof EntityPlayer))
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      ei ei1 = ei.d(param1EntityInteract.getTarget().getPersistentID());
      try {
        if (!(ei1 instanceof eq))
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      ei ei2 = ei.d(entityPlayer.getPersistentID());
      try {
        if (ei2 != null)
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      ((eq)ei1).c(param1EntityInteract.getEntityPlayer());
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
  
  class b extends ArrayList<Integer> {
    b() {
      add(Integer.valueOf(4));
      add(Integer.valueOf(3));
      add(Integer.valueOf(3));
      add(Integer.valueOf(16));
      add(Integer.valueOf(16));
      add(Integer.valueOf(6));
      add(Integer.valueOf((g5.values()).length));
      add(Integer.valueOf((by.values()).length));
      add(Integer.valueOf((eh.values()).length));
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\eq.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */