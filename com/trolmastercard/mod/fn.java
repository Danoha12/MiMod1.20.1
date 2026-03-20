package com.trolmastercard.sexmod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.SoundEvents;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.SoundKeyframeEvent;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

public class fn extends em {
  static final double Q = 0.699999988079071D;
  
  static final float W = 0.9F;
  
  static final double M = 100.0D;
  
  static final float L = 0.1F;
  
  static final int O = 2400;
  
  a S = a.IDLE;
  
  public static DataParameter<Integer> U = EntityDataManager.func_187226_a(fn.class, DataSerializers.field_187192_b).func_187156_b().func_187161_a(113);
  
  public static DataParameter<Float> R = EntityDataManager.func_187226_a(fn.class, DataSerializers.field_187193_c).func_187156_b().func_187161_a(112);
  
  public static DataParameter<Integer> T = EntityDataManager.func_187226_a(fn.class, DataSerializers.field_187192_b).func_187156_b().func_187161_a(111);
  
  int N = 0;
  
  boolean K = true;
  
  boolean V = false;
  
  int P = 0;
  
  public fn(World paramWorld) {
    super(paramWorld);
  }
  
  public String c() {
    return "Slime";
  }
  
  public float i() {
    return 1.6F;
  }
  
  public void b(fp paramfp) {
    try {
      if (y() == fp.CUMBLOWJOB)
        try {
          if (paramfp != fp.THRUSTBLOWJOB) {
            try {
              if (paramfp == fp.SUCKBLOWJOB)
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
      if (y() == fp.DOGGYCUM)
        try {
          if (paramfp != fp.DOGGYFAST) {
            try {
              if (paramfp == fp.DOGGYSLOW)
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
    super.b(paramfp);
  }
  
  @SideOnly(Side.CLIENT)
  public boolean t() {
    return false;
  }
  
  protected void func_184651_r() {}
  
  protected void func_70088_a() {
    super.func_70088_a();
    func_184212_Q().func_187214_a(T, Integer.valueOf(0));
    func_184212_Q().func_187214_a(R, Float.valueOf(0.0F));
    func_184212_Q().func_187214_a(U, Integer.valueOf(-1));
  }
  
  protected fp a(fp paramfp) {
    try {
      if (paramfp != fp.SUCKBLOWJOB) {
        try {
          if (paramfp == fp.THRUSTBLOWJOB)
            return fp.CUMBLOWJOB; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } else {
        return fp.CUMBLOWJOB;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramfp != fp.DOGGYSLOW)
        try {
          return (paramfp != fp.DOGGYFAST) ? null : fp.DOGGYCUM;
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return fp.DOGGYCUM;
  }
  
  protected fp c(fp paramfp) {
    try {
      if (paramfp == fp.SUCKBLOWJOB)
        return fp.THRUSTBLOWJOB; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.DOGGYSLOW)
        return fp.DOGGYFAST; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return null;
  }
  
  protected float func_175134_bD() {
    return 0.9F;
  }
  
  public void func_70014_b(NBTTagCompound paramNBTTagCompound) {
    super.func_70014_b(paramNBTTagCompound);
    paramNBTTagCompound.func_74768_a("hornyLevel", ((Integer)this.m.func_187225_a(T)).intValue());
    paramNBTTagCompound.func_74768_a("ticksUntilBirth", ((Integer)this.m.func_187225_a(U)).intValue());
  }
  
  public void func_70037_a(NBTTagCompound paramNBTTagCompound) {
    try {
      super.func_70037_a(paramNBTTagCompound);
      this.m.func_187227_b(T, Integer.valueOf(paramNBTTagCompound.func_74762_e("hornyLevel")));
      this.m.func_187227_b(U, Integer.valueOf(paramNBTTagCompound.func_74762_e("ticksUntilBirth")));
      if (((Integer)this.m.func_187225_a(T)).intValue() != 0)
        this.m.func_187227_b(D, Integer.valueOf(0)); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.field_70145_X = false;
    func_189654_d(false);
  }
  
  protected ResourceLocation func_184647_J() {
    return dz.b;
  }
  
  public void g() {
    this.m.func_187227_b(T, Integer.valueOf(0));
    this.m.func_187227_b(D, Integer.valueOf(1));
  }
  
  public void func_70619_bc() {
    try {
      super.func_70619_bc();
      a();
      c();
      if (func_70644_a(co.b))
        try {
          if (this.S == a.IDLE)
            try {
              if (((Integer)this.m.func_187225_a(U)).intValue() == -1) {
                try {
                  this.m.func_187227_b(T, Integer.valueOf(2));
                  if (((Integer)this.m.func_187225_a(D)).intValue() == 1)
                    b(fp.UNDRESS); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                func_184589_d(co.b);
              } 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            }  
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public void func_70071_h_() {
    try {
      super.func_70071_h_();
      if (y() == fp.NULL)
        b(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (((Integer)this.m.func_187225_a(T)).intValue() >= 2)
        try {
          if (this.field_70173_aa % 10 == 0)
            a(EnumParticleTypes.HEART, this); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (this.field_70170_p.field_72995_K) {
        d();
        i();
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  void i() {
    try {
      if (ae() == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayerSP entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
    try {
      if (!ae().equals(entityPlayerSP.getPersistentID()))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Vec3d vec3d1 = func_174791_d();
    Vec3d vec3d2 = ck.a(new Vec3d(0.0D, 0.0D, 0.6499999761581421D), I().floatValue());
    vec3d1 = vec3d1.func_178787_e(vec3d2);
    entityPlayerSP.func_70107_b(vec3d1.field_72450_a, vec3d1.field_72448_b, vec3d1.field_72449_c);
    entityPlayerSP.func_70016_h(0.0D, 0.0D, 0.0D);
  }
  
  void d() {
    int i = ((Integer)this.m.func_187225_a(U)).intValue();
    try {
      if (i == -1)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      a(EnumParticleTypes.SPELL_WITCH, this);
      if (i == 0)
        a(c.MISC_PLOB[0]); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  void c() {
    int i = ((Integer)this.m.func_187225_a(U)).intValue();
    try {
      if (i == -1)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      this.m.func_187227_b(U, Integer.valueOf(i - 1));
      if (--i >= 0)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ay ay = new ay(this.field_70170_p);
    ay.func_70107_b(this.field_70165_t, this.field_70163_u, this.field_70161_v);
    this.field_70170_p.func_72838_d((Entity)ay);
    this.m.func_187227_b(U, Integer.valueOf(-1));
  }
  
  void a() {
    int i = ((Integer)this.m.func_187225_a(T)).intValue();
    try {
      if (i < 2)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (i >= 4)
        try {
          if (this.field_70122_E)
            try {
              if (y() == fp.NULL) {
                c(func_174791_d());
                b(this.field_70177_z);
                this.m.func_187227_b(G, Boolean.valueOf(true));
                func_189654_d(true);
                this.field_70145_X = true;
                b(fp.STARTDOGGY);
                return;
              } 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            }  
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 1.0D);
    try {
      if (entityPlayer != null)
        try {
          if (entityPlayer.field_70122_E)
            try {
              if (d(entityPlayer) == null) {
                c(func_174791_d());
                b(this.field_70177_z);
                this.m.func_187227_b(G, Boolean.valueOf(true));
                func_189654_d(true);
                this.field_70145_X = true;
                entityPlayer.func_189654_d(true);
                entityPlayer.field_70145_X = true;
                ge.b.sendTo(new gz(false), (EntityPlayerMP)entityPlayer);
                e(entityPlayer.getPersistentID());
                entityPlayer.field_70177_z = I().floatValue();
                Vec3d vec3d = ck.a(new Vec3d(0.0D, 0.0D, 0.6499999761581421D), I().floatValue());
                try {
                  entityPlayer.func_70107_b(this.field_70165_t + vec3d.field_72450_a, this.field_70163_u, this.field_70161_v + vec3d.field_72449_c);
                  if (y() == fp.WAITDOGGY) {
                    b(fp.DOGGYSTART);
                  } else {
                    b(fp.SUCKBLOWJOB);
                  } 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                return;
              } 
              return;
            } catch (RuntimeException runtimeException) {
              throw a(null);
            }  
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  void b() {
    // Byte code:
    //   0: aload_0
    //   1: getfield field_70170_p : Lnet/minecraft/world/World;
    //   4: getfield field_72995_K : Z
    //   7: ifeq -> 118
    //   10: aload_0
    //   11: getfield N : I
    //   14: i2d
    //   15: ldc2_w 90.0
    //   18: dcmpl
    //   19: ifne -> 43
    //   22: goto -> 29
    //   25: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   28: athrow
    //   29: aload_0
    //   30: getstatic com/trolmastercard/sexmod/fn$a.JUMP_START : Lcom/trolmastercard/sexmod/fn$a;
    //   33: putfield S : Lcom/trolmastercard/sexmod/fn$a;
    //   36: goto -> 43
    //   39: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   42: athrow
    //   43: aload_0
    //   44: getfield K : Z
    //   47: ifne -> 83
    //   50: aload_0
    //   51: getfield field_70122_E : Z
    //   54: ifeq -> 83
    //   57: goto -> 64
    //   60: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   63: athrow
    //   64: aload_0
    //   65: getstatic com/trolmastercard/sexmod/fn$a.JUMP_END : Lcom/trolmastercard/sexmod/fn$a;
    //   68: putfield S : Lcom/trolmastercard/sexmod/fn$a;
    //   71: aload_0
    //   72: iconst_0
    //   73: putfield N : I
    //   76: goto -> 83
    //   79: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   82: athrow
    //   83: aload_0
    //   84: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   87: getstatic com/trolmastercard/sexmod/fn.R : Lnet/minecraft/network/datasync/DataParameter;
    //   90: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   93: checkcast java/lang/Float
    //   96: invokevirtual floatValue : ()F
    //   99: fstore_1
    //   100: aload_0
    //   101: fload_1
    //   102: putfield field_70177_z : F
    //   105: aload_0
    //   106: fload_1
    //   107: putfield field_70759_as : F
    //   110: aload_0
    //   111: fload_1
    //   112: putfield field_70761_aq : F
    //   115: goto -> 335
    //   118: aload_0
    //   119: getfield N : I
    //   122: i2d
    //   123: ldc2_w 85.0
    //   126: dcmpl
    //   127: ifne -> 154
    //   130: aload_0
    //   131: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   134: getstatic com/trolmastercard/sexmod/fn.R : Lnet/minecraft/network/datasync/DataParameter;
    //   137: aload_0
    //   138: invokevirtual e : ()F
    //   141: invokestatic valueOf : (F)Ljava/lang/Float;
    //   144: invokevirtual func_187227_b : (Lnet/minecraft/network/datasync/DataParameter;Ljava/lang/Object;)V
    //   147: goto -> 154
    //   150: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   153: athrow
    //   154: aload_0
    //   155: getfield N : I
    //   158: i2d
    //   159: ldc2_w 100.0
    //   162: dcmpl
    //   163: ifne -> 177
    //   166: aload_0
    //   167: invokevirtual h : ()V
    //   170: goto -> 177
    //   173: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   176: athrow
    //   177: aload_0
    //   178: getfield K : Z
    //   181: ifne -> 258
    //   184: aload_0
    //   185: getfield field_70122_E : Z
    //   188: ifeq -> 258
    //   191: goto -> 198
    //   194: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   197: athrow
    //   198: aload_0
    //   199: aload_0
    //   200: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   203: getstatic com/trolmastercard/sexmod/fn.U : Lnet/minecraft/network/datasync/DataParameter;
    //   206: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   209: checkcast java/lang/Integer
    //   212: invokevirtual intValue : ()I
    //   215: iconst_m1
    //   216: if_icmpne -> 254
    //   219: goto -> 226
    //   222: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   225: athrow
    //   226: aload_0
    //   227: invokevirtual func_70681_au : ()Ljava/util/Random;
    //   230: invokevirtual nextFloat : ()F
    //   233: ldc 0.1
    //   235: fcmpg
    //   236: ifge -> 254
    //   239: goto -> 246
    //   242: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   245: athrow
    //   246: iconst_1
    //   247: goto -> 255
    //   250: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   253: athrow
    //   254: iconst_0
    //   255: putfield V : Z
    //   258: aload_0
    //   259: getfield V : Z
    //   262: ifeq -> 335
    //   265: aload_0
    //   266: getfield N : I
    //   269: bipush #50
    //   271: if_icmpne -> 335
    //   274: goto -> 281
    //   277: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   280: athrow
    //   281: aload_0
    //   282: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   285: getstatic com/trolmastercard/sexmod/fn.T : Lnet/minecraft/network/datasync/DataParameter;
    //   288: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   291: checkcast java/lang/Integer
    //   294: invokevirtual intValue : ()I
    //   297: istore_1
    //   298: iload_1
    //   299: iconst_1
    //   300: iadd
    //   301: istore_2
    //   302: aload_0
    //   303: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   306: getstatic com/trolmastercard/sexmod/fn.T : Lnet/minecraft/network/datasync/DataParameter;
    //   309: iload_2
    //   310: invokestatic valueOf : (I)Ljava/lang/Integer;
    //   313: invokevirtual func_187227_b : (Lnet/minecraft/network/datasync/DataParameter;Ljava/lang/Object;)V
    //   316: iload_2
    //   317: iconst_1
    //   318: if_icmpne -> 335
    //   321: aload_0
    //   322: getstatic com/trolmastercard/sexmod/fp.UNDRESS : Lcom/trolmastercard/sexmod/fp;
    //   325: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   328: goto -> 335
    //   331: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   334: athrow
    //   335: aload_0
    //   336: getfield field_70122_E : Z
    //   339: ifeq -> 359
    //   342: aload_0
    //   343: dup
    //   344: getfield N : I
    //   347: iconst_1
    //   348: iadd
    //   349: putfield N : I
    //   352: goto -> 359
    //   355: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   358: athrow
    //   359: aload_0
    //   360: aload_0
    //   361: getfield field_70122_E : Z
    //   364: putfield K : Z
    //   367: return
    // Exception table:
    //   from	to	target	type
    //   0	22	25	java/lang/RuntimeException
    //   10	36	39	java/lang/RuntimeException
    //   43	57	60	java/lang/RuntimeException
    //   50	76	79	java/lang/RuntimeException
    //   118	147	150	java/lang/RuntimeException
    //   154	170	173	java/lang/RuntimeException
    //   177	191	194	java/lang/RuntimeException
    //   184	219	222	java/lang/RuntimeException
    //   198	239	242	java/lang/RuntimeException
    //   226	250	250	java/lang/RuntimeException
    //   258	274	277	java/lang/RuntimeException
    //   302	328	331	java/lang/RuntimeException
    //   335	352	355	java/lang/RuntimeException
  }
  
  void h() {
    this.field_70159_w = 0.0D;
    this.field_70181_x = 0.0D;
    this.field_70179_y = 0.0D;
    func_70664_aZ();
    float f = ((Float)this.m.func_187225_a(R)).floatValue();
    this.field_70177_z = f;
    this.field_70126_B = f;
    Vec3d vec3d = new Vec3d(0.0D, 0.0D, 0.699999988079071D);
    vec3d = ck.a(vec3d, f);
    this.field_70159_w = vec3d.field_72450_a;
    this.field_70179_y = vec3d.field_72449_c;
    this.N = 0;
  }
  
  float e() {
    int i = ((Integer)this.m.func_187225_a(T)).intValue();
    try {
      if (((Integer)this.m.func_187225_a(U)).intValue() != -1)
        return f(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (i < 2)
        return f(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 30.0D);
    try {
      if (entityPlayer == null)
        return f(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (d(entityPlayer) != null)
        return f(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (float)Math.atan2(this.field_70161_v - entityPlayer.field_70161_v, this.field_70165_t - entityPlayer.field_70165_t) * 57.29578F + 90.0F;
  }
  
  float f() {
    return r.f.nextFloat() * 360.0F;
  }
  
  public void func_180430_e(float paramFloat1, float paramFloat2) {}
  
  protected <E extends software.bernie.geckolib3.core.IAnimatable> PlayState a(AnimationEvent<E> paramAnimationEvent) {
    try {
      if (this.field_70170_p instanceof gj)
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    String str = paramAnimationEvent.getController().getName();
    byte b = -1;
    try {
      switch (str.hashCode()) {
        case 3128418:
          if (str.equals("eyes"))
            b = 0; 
          break;
        case -1422950858:
          if (str.equals("action"))
            b = 1; 
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      switch (b) {
        case 0:
          try {
            if (y() != fp.NULL) {
              try {
                if ((y()).autoBlink) {
                  a("animation.slime.fhappy", true, paramAnimationEvent);
                  break;
                } 
                a("animation.slime.null", true, paramAnimationEvent);
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          a("animation.slime.null", true, paramAnimationEvent);
        case 1:
          try {
            if (y() == fp.NULL) {
              a(this.S.a, true, paramAnimationEvent);
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          try {
            switch (b.a[y().ordinal()]) {
              case 1:
                a("animation.slime.undress", false, paramAnimationEvent);
                break;
              case 2:
                a("animation.slime.dress", false, paramAnimationEvent);
                break;
              case 3:
                a("animation.slime.strip", false, paramAnimationEvent);
                break;
              case 4:
                a("animation.slime.blowjobintro", false, paramAnimationEvent);
                break;
              case 5:
                a("animation.slime.blowjobsuck", true, paramAnimationEvent);
                break;
              case 6:
                a("animation.slime.blowjobthrust", true, paramAnimationEvent);
                break;
              case 7:
                a("animation.slime.blowjobcum", false, paramAnimationEvent);
                break;
              case 8:
                a("animation.slime.doggygoonbed", false, paramAnimationEvent);
                break;
              case 9:
                a("animation.slime.doggywait", true, paramAnimationEvent);
                break;
              case 10:
                a("animation.slime.doggystart", false, paramAnimationEvent);
                break;
              case 11:
                a("animation.slime.doggyslow", true, paramAnimationEvent);
                break;
              case 12:
                a("animation.slime.doggyfast", true, paramAnimationEvent);
                break;
              case 13:
                a("animation.slime.doggycum", false, paramAnimationEvent);
                break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return PlayState.CONTINUE;
  }
  
  public void registerControllers(AnimationData paramAnimationData) {
    AnimationController.ISoundListener iSoundListener = paramSoundKeyframeEvent -> {
        String str = paramSoundKeyframeEvent.sound;
        byte b = -1;
        try {
          switch (str.hashCode()) {
            case -291196098:
              if (str.equals("undress"))
                b = 0; 
              break;
            case 95849015:
              if (str.equals("dress"))
                b = 1; 
              break;
            case -558244113:
              if (str.equals("becomeNude"))
                b = 2; 
              break;
            case 1988710681:
              if (str.equals("sexUiOn"))
                b = 3; 
              break;
            case 1662545087:
              if (str.equals("bjiMSG10"))
                b = 4; 
              break;
            case 1662545088:
              if (str.equals("bjiMSG11"))
                b = 5; 
              break;
            case 1662545089:
              if (str.equals("bjiMSG12"))
                b = 6; 
              break;
            case -74758116:
              if (str.equals("bjtMSG1"))
                b = 7; 
              break;
            case -85156797:
              if (str.equals("bjiDone"))
                b = 8; 
              break;
            case -74998066:
              if (str.equals("bjtDone"))
                b = 9; 
              break;
            case 1982646231:
              if (str.equals("bjtReady"))
                b = 10; 
              break;
            case 441346873:
              if (str.equals("doggyfastReady"))
                b = 11; 
              break;
            case -90457973:
              if (str.equals("bjcMSG1"))
                b = 12; 
              break;
            case -90457972:
              if (str.equals("bjcMSG2"))
                b = 13; 
              break;
            case -2038339680:
              if (str.equals("doggyslowMSG2"))
                b = 14; 
              break;
            case -1370194640:
              if (str.equals("bjcBlackScreen"))
                b = 15; 
              break;
            case -90697923:
              if (str.equals("bjcDone"))
                b = 16; 
              break;
            case 1092262223:
              if (str.equals("doggyCumDone"))
                b = 17; 
              break;
            case 2106063356:
              if (str.equals("doggyGoOnBedMSG1"))
                b = 18; 
              break;
            case 2105823406:
              if (str.equals("doggyGoOnBedDone"))
                b = 19; 
              break;
            case -1648851740:
              if (str.equals("doggystartMSG1"))
                b = 20; 
              break;
            case -1648851739:
              if (str.equals("doggystartMSG2"))
                b = 21; 
              break;
            case -1648851738:
              if (str.equals("doggystartMSG3"))
                b = 22; 
              break;
            case -1648851737:
              if (str.equals("doggystartMSG4"))
                b = 23; 
              break;
            case -1648851736:
              if (str.equals("doggystartMSG5"))
                b = 24; 
              break;
            case -1649091690:
              if (str.equals("doggystartDone"))
                b = 25; 
              break;
            case -2038339681:
              if (str.equals("doggyslowMSG1"))
                b = 26; 
              break;
            case 14069882:
              if (str.equals("doggyfastMSG1"))
                b = 27; 
              break;
            case 13829932:
              if (str.equals("doggyfastDone"))
                b = 28; 
              break;
            case -572151107:
              if (str.equals("doggycumMSG1"))
                b = 29; 
              break;
            case 674057428:
              if (str.equals("jumpStart"))
                b = 30; 
              break;
            case -2072814986:
              if (str.equals("jumpStartDone"))
                b = 31; 
              break;
            case -2024608958:
              if (str.equals("jumpEndSound"))
                b = 32; 
              break;
            case -481399057:
              if (str.equals("jumpEndDone"))
                b = 33; 
              break;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        try {
          int i;
          switch (b) {
            case 0:
              try {
                if (e()) {
                  a("currentModel", "0");
                  b(fp.NULL);
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 1:
              try {
                if (e()) {
                  this.m.func_187227_b(D, Integer.valueOf(1));
                  b((fp)null);
                  r();
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 2:
              this.m.func_187227_b(D, Integer.valueOf(0));
              break;
            case 3:
              try {
                if (n())
                  try {
                    if (!ds.d)
                      ds.d(); 
                  } catch (RuntimeException runtimeException) {
                    throw a(null);
                  }  
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 4:
              try {
                if (n())
                  a(-0.4D, -0.8D, -0.2D, 60.0F, -3.0F); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 5:
              try {
                a(SoundEvents.field_187886_fs, 0.5F);
                if (n())
                  ds.a(0.02D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 6:
              try {
                if (r.f.nextInt(5) == 0)
                  a(SoundEvents.field_187882_fq, 0.5F); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                a(SoundEvents.field_187886_fs, 0.5F);
                if (n())
                  ds.a(0.02D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 7:
              try {
                a(SoundEvents.field_187878_fo);
                a(SoundEvents.field_187874_fm);
                if (n())
                  ds.a(0.04D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 8:
              try {
                b(fp.SUCKBLOWJOB);
                if (n())
                  ds.d(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 9:
              b(fp.SUCKBLOWJOB);
              break;
            case 10:
            case 11:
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
            case 12:
              a(SoundEvents.field_187882_fq);
              break;
            case 13:
              try {
                a(SoundEvents.field_187882_fq);
                if (n())
                  ds.c(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 14:
              a(SoundEvents.field_187878_fo);
              break;
            case 15:
              try {
                if (n())
                  fh.b(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 16:
            case 17:
              try {
                if (n()) {
                  ds.b();
                  r();
                  a("pregnant", String.valueOf(2400));
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 18:
              a(SoundEvents.field_187886_fs);
              this.r = this.field_70177_z;
              break;
            case 19:
              b(fp.WAITDOGGY);
              break;
            case 20:
              a(c.MISC_TOUCH[0]);
              break;
            case 21:
              a(c.MISC_TOUCH[1]);
              break;
            case 22:
              a(SoundEvents.field_187886_fs, 0.25F);
              break;
            case 23:
              a(c.a(c.MISC_SMALLINSERTS), 1.5F);
              break;
            case 24:
              a(c.a(c.MISC_POUNDING), 0.33F);
              a(SoundEvents.field_187878_fo);
              break;
            case 25:
              try {
                b(fp.DOGGYSLOW);
                if (n())
                  ds.d(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 26:
              a(c.a(c.MISC_POUNDING), 0.33F);
              i = r.f.nextInt(4);
              if (i == 0) {
                i = r.f.nextInt(2);
                try {
                  if (i == 0) {
                    a(SoundEvents.field_187882_fq);
                  } else {
                    a(SoundEvents.field_187886_fs);
                  } 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
              } else {
                a(SoundEvents.field_187878_fo);
              } 
              try {
                if (n())
                  ds.a(0.02D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 27:
              try {
                a(c.a(c.MISC_POUNDING), 0.75F);
                if (n())
                  ds.a(0.04D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              this.P++;
              if (this.P % 2 == 0) {
                int j = r.f.nextInt(2);
                try {
                  if (j == 0) {
                    a(SoundEvents.field_187882_fq);
                    break;
                  } 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                a(SoundEvents.field_187886_fs);
                break;
              } 
              a(SoundEvents.field_187878_fo);
              break;
            case 28:
              b(fp.DOGGYSLOW);
              break;
            case 29:
              a(c.MISC_CUMINFLATION[0], 4.0F);
              a(c.a(c.MISC_POUNDING), 2.0F);
              a(SoundEvents.field_187874_fm);
              break;
            case 30:
              a(SoundEvents.field_187882_fq);
              break;
            case 31:
              this.S = a.JUMP_AIR;
              break;
            case 32:
              a(SoundEvents.field_187886_fs);
              break;
            case 33:
              this.S = a.IDLE;
              break;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      };
    this.C.registerSoundListener(iSoundListener);
    paramAnimationData.addAnimationController(this.C);
    paramAnimationData.addAnimationController(this.s);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
  
  enum a {
    IDLE("animation.slime.idle"),
    JUMP_START("animation.slime.jumpstart"),
    JUMP_AIR("animation.slime.jumpair"),
    JUMP_END("animation.slime.jumpend");
    
    String a;
    
    public String a() {
      return this.a;
    }
    
    a(String param1String1) {
      this.a = param1String1;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fn.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */