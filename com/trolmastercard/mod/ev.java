package com.trolmastercard.sexmod;

import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.SoundKeyframeEvent;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

public class ev extends em {
  public static final int Q = 300;
  
  public static final int K = 8;
  
  public static final Vec3d O = new Vec3d(0.5D, 1.0D, 0.0D);
  
  float U = 1.0F;
  
  public boolean P = false;
  
  public static final DataParameter<ItemStack> N = EntityDataManager.func_187226_a(ev.class, DataSerializers.field_187196_f).func_187156_b().func_187161_a(111);
  
  boolean S = true;
  
  int T = 1;
  
  int L = 1;
  
  boolean M = false;
  
  boolean R = false;
  
  public ev(World paramWorld) {
    super(paramWorld);
    func_70105_a((float)O.field_72450_a, (float)O.field_72448_b);
  }
  
  public ev(World paramWorld, ItemStack paramItemStack) {
    this(paramWorld);
    this.m.func_187227_b(N, paramItemStack);
  }
  
  public String c() {
    return "Allie";
  }
  
  public float i() {
    return 1.0F;
  }
  
  protected void func_70088_a() {
    super.func_70088_a();
    this.m.func_187214_a(N, ItemStack.field_190927_a);
  }
  
  public boolean f() {
    NBTTagCompound nBTTagCompound = ((ItemStack)this.m.func_187225_a(N)).func_77978_p();
    try {
      if (nBTTagCompound == null)
        return true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (nBTTagCompound.func_74762_e("sexmodUses") == 1);
  }
  
  public void func_70619_bc() {
    try {
      super.func_70619_bc();
      if (y() == fp.NULL)
        this.field_70170_p.func_72900_e((Entity)this); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    UUID uUID = ae();
    try {
      if (uUID == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(uUID);
    try {
      if (entityPlayer == null)
        this.field_70170_p.func_72900_e((Entity)this); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  public void ac() {
    try {
      if (!this.R)
        this.P = true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public void func_70071_h_() {
    try {
      super.func_70071_h_();
      if (this.U != 1.0F)
        try {
          if (this.U != -69.0F)
            try {
              if (this.U <= 0.0F) {
                try {
                  if (n()) {
                    ge.b.sendToServer(new cz(f()));
                    d3.a(true);
                  } 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                this.U = -69.0F;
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
    try {
      if (!this.field_70170_p.field_72995_K)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (this.P)
        c(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (this.S)
        d(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    b();
  }
  
  void b() {
    try {
      if (this.field_70173_aa % 10 != 0)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    int i = func_70681_au().nextInt(8);
    Vec3d vec3d = b("tail" + i).func_178787_e(func_174791_d());
    this.field_70170_p.func_175688_a(EnumParticleTypes.PORTAL, vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, func_70681_au().nextGaussian() * 0.009999999776482582D, func_70681_au().nextGaussian() * 0.009999999776482582D, func_70681_au().nextGaussian() * 0.009999999776482582D, new int[0]);
  }
  
  @SideOnly(Side.CLIENT)
  void d() {
    this.S = false;
    cj.a(this.field_70170_p, EnumParticleTypes.PORTAL, func_174791_d(), 300, 0.75D, 1.5D);
  }
  
  @SideOnly(Side.CLIENT)
  void c() {
    b((EntityPlayer)(Minecraft.func_71410_x()).field_71439_g);
    this.P = false;
  }
  
  public boolean b(EntityPlayer paramEntityPlayer) {
    this.R = false;
    String[] arrayOfString = { "action.names.makemerichallie", "action.names.deepthroat", "Reverse cowgirl" };
    a(paramEntityPlayer, this, arrayOfString, false);
    return true;
  }
  
  protected fp c(fp paramfp) {
    try {
      if (paramfp == fp.DEEPTHROAT_SLOW)
        return fp.DEEPTHROAT_FAST; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.REVERSE_COWGIRL_SLOW)
        return fp.REVERSE_COWGIRL_FAST_START; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return null;
  }
  
  protected fp a(fp paramfp) {
    try {
      if (paramfp != fp.DEEPTHROAT_FAST) {
        try {
          if (paramfp == fp.DEEPTHROAT_SLOW)
            return fp.DEEPTHROAT_CUM; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } else {
        return fp.DEEPTHROAT_CUM;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramfp != fp.REVERSE_COWGIRL_SLOW)
        try {
          if (paramfp != fp.REVERSE_COWGIRL_FAST_START)
            try {
              return (paramfp != fp.REVERSE_COWGIRL_FAST_CONTINUES) ? null : fp.REVERSE_COWGIRL_CUM;
            } catch (RuntimeException runtimeException) {
              throw a(null);
            }  
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return fp.REVERSE_COWGIRL_CUM;
  }
  
  public void b(fp paramfp) {
    try {
      if (y() == fp.DEEPTHROAT_CUM)
        try {
          if (paramfp != fp.DEEPTHROAT_FAST) {
            try {
              if (paramfp == fp.DEEPTHROAT_SLOW)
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
      if (y() == fp.REVERSE_COWGIRL_CUM)
        try {
          if (paramfp != fp.REVERSE_COWGIRL_SLOW) {
            try {
              if (paramfp != fp.REVERSE_COWGIRL_FAST_START) {
                try {
                  if (paramfp == fp.REVERSE_COWGIRL_FAST_CONTINUES)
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
      if (!this.field_70170_p.field_72995_K)
        try {
          if (paramfp == fp.REVERSE_COWGIRL_START)
            a(); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    super.b(paramfp);
  }
  
  void a() {
    EntityPlayer entityPlayer = S();
    try {
      if (entityPlayer == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Vec3d vec3d = o();
    entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
  }
  
  protected <E extends software.bernie.geckolib3.core.IAnimatable> PlayState a(AnimationEvent<E> paramAnimationEvent) {
    // Byte code:
    //   0: aload_0
    //   1: getfield field_70170_p : Lnet/minecraft/world/World;
    //   4: instanceof com/trolmastercard/sexmod/gj
    //   7: ifeq -> 18
    //   10: getstatic software/bernie/geckolib3/core/PlayState.STOP : Lsoftware/bernie/geckolib3/core/PlayState;
    //   13: areturn
    //   14: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
    //   80: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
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
    //   115: tableswitch default -> 535, 0 -> 140, 1 -> 189, 2 -> 200
    //   140: aload_0
    //   141: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   144: getstatic com/trolmastercard/sexmod/fp.NULL : Lcom/trolmastercard/sexmod/fp;
    //   147: if_acmpne -> 174
    //   150: goto -> 157
    //   153: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   156: athrow
    //   157: aload_0
    //   158: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   161: getfield autoBlink : Z
    //   164: ifne -> 535
    //   167: goto -> 174
    //   170: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   173: athrow
    //   174: aload_0
    //   175: ldc 'animation.allie.null'
    //   177: iconst_1
    //   178: aload_1
    //   179: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   182: goto -> 535
    //   185: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   188: athrow
    //   189: aload_0
    //   190: ldc 'animation.allie.tail'
    //   192: iconst_1
    //   193: aload_1
    //   194: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   197: goto -> 535
    //   200: getstatic com/trolmastercard/sexmod/ev$a.a : [I
    //   203: aload_0
    //   204: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   207: invokevirtual ordinal : ()I
    //   210: iaload
    //   211: tableswitch default -> 535, 1 -> 296, 2 -> 311, 3 -> 322, 4 -> 333, 5 -> 344, 6 -> 355, 7 -> 366, 8 -> 377, 9 -> 388, 10 -> 399, 11 -> 410, 12 -> 421, 13 -> 432, 14 -> 443, 15 -> 454, 16 -> 485, 17 -> 516, 18 -> 527
    //   296: aload_0
    //   297: ldc 'animation.allie.summon'
    //   299: iconst_0
    //   300: aload_1
    //   301: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   304: goto -> 535
    //   307: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   310: athrow
    //   311: aload_0
    //   312: ldc 'animation.allie.summon_normal'
    //   314: iconst_0
    //   315: aload_1
    //   316: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   319: goto -> 535
    //   322: aload_0
    //   323: ldc 'animation.allie.summon_normal_wait'
    //   325: iconst_1
    //   326: aload_1
    //   327: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   330: goto -> 535
    //   333: aload_0
    //   334: ldc 'animation.allie.summon_wait'
    //   336: iconst_1
    //   337: aload_1
    //   338: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   341: goto -> 535
    //   344: aload_0
    //   345: ldc 'animation.allie.deepthroat_prepare'
    //   347: iconst_0
    //   348: aload_1
    //   349: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   352: goto -> 535
    //   355: aload_0
    //   356: ldc 'animation.allie.deepthroat_normal_prepare'
    //   358: iconst_0
    //   359: aload_1
    //   360: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   363: goto -> 535
    //   366: aload_0
    //   367: ldc 'animation.allie.deepthroat_start'
    //   369: iconst_0
    //   370: aload_1
    //   371: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   374: goto -> 535
    //   377: aload_0
    //   378: ldc 'animation.allie.deepthroat_slow'
    //   380: iconst_1
    //   381: aload_1
    //   382: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   385: goto -> 535
    //   388: aload_0
    //   389: ldc 'animation.allie.deepthroat_fast'
    //   391: iconst_1
    //   392: aload_1
    //   393: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   396: goto -> 535
    //   399: aload_0
    //   400: ldc 'animation.allie.deepthroat_cum'
    //   402: iconst_0
    //   403: aload_1
    //   404: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   407: goto -> 535
    //   410: aload_0
    //   411: ldc 'animation.allie.rich'
    //   413: iconst_0
    //   414: aload_1
    //   415: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   418: goto -> 535
    //   421: aload_0
    //   422: ldc 'animation.allie.rich_normal'
    //   424: iconst_0
    //   425: aload_1
    //   426: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   429: goto -> 535
    //   432: aload_0
    //   433: ldc 'animation.allie.summon_sand'
    //   435: iconst_0
    //   436: aload_1
    //   437: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   440: goto -> 535
    //   443: aload_0
    //   444: ldc 'animation.allie.reverse_cowgirl_start'
    //   446: iconst_1
    //   447: aload_1
    //   448: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   451: goto -> 535
    //   454: aload_0
    //   455: new java/lang/StringBuilder
    //   458: dup
    //   459: invokespecial <init> : ()V
    //   462: ldc 'animation.allie.reverse_cowgirl_slow'
    //   464: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   467: aload_0
    //   468: getfield T : I
    //   471: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   474: invokevirtual toString : ()Ljava/lang/String;
    //   477: iconst_1
    //   478: aload_1
    //   479: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   482: goto -> 535
    //   485: aload_0
    //   486: new java/lang/StringBuilder
    //   489: dup
    //   490: invokespecial <init> : ()V
    //   493: ldc 'animation.allie.reverse_cowgirl_fastc'
    //   495: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   498: aload_0
    //   499: getfield L : I
    //   502: invokevirtual append : (I)Ljava/lang/StringBuilder;
    //   505: invokevirtual toString : ()Ljava/lang/String;
    //   508: iconst_1
    //   509: aload_1
    //   510: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   513: goto -> 535
    //   516: aload_0
    //   517: ldc 'animation.allie.reverse_cowgirl_fasts'
    //   519: iconst_1
    //   520: aload_1
    //   521: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   524: goto -> 535
    //   527: aload_0
    //   528: ldc 'animation.allie.reverse_cowgirl_cum'
    //   530: iconst_1
    //   531: aload_1
    //   532: invokevirtual a : (Ljava/lang/String;ZLsoftware/bernie/geckolib3/core/event/predicate/AnimationEvent;)V
    //   535: getstatic software/bernie/geckolib3/core/PlayState.CONTINUE : Lsoftware/bernie/geckolib3/core/PlayState;
    //   538: areturn
    // Exception table:
    //   from	to	target	type
    //   0	14	14	java/lang/RuntimeException
    //   28	77	80	java/lang/RuntimeException
    //   114	150	153	java/lang/RuntimeException
    //   140	167	170	java/lang/RuntimeException
    //   157	185	185	java/lang/RuntimeException
    //   200	307	307	java/lang/RuntimeException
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
            case 80226641:
              if (str.equals("summonMSG1"))
                b = 0; 
              break;
            case 80226642:
              if (str.equals("summonMSG2"))
                b = 1; 
              break;
            case 80226643:
              if (str.equals("summonMSG3"))
                b = 2; 
              break;
            case 80226644:
              if (str.equals("summonMSG4"))
                b = 3; 
              break;
            case 80226645:
              if (str.equals("summonMSG5"))
                b = 4; 
              break;
            case 80226646:
              if (str.equals("summonMSG6"))
                b = 5; 
              break;
            case 80226647:
              if (str.equals("summonMSG7"))
                b = 6; 
              break;
            case 80226648:
              if (str.equals("summonMSG8"))
                b = 7; 
              break;
            case 79986691:
              if (str.equals("summonDone"))
                b = 8; 
              break;
            case 1463928904:
              if (str.equals("deepthroat_prepareMSG1"))
                b = 9; 
              break;
            case 1463928905:
              if (str.equals("deepthroat_prepareMSG2"))
                b = 10; 
              break;
            case -907690001:
              if (str.equals("scream"))
                b = 11; 
              break;
            case 1319834923:
              if (str.equals("blackscreen"))
                b = 12; 
              break;
            case 1463688954:
              if (str.equals("deepthroat_prepareDone"))
                b = 13; 
              break;
            case -941570611:
              if (str.equals("deepthroat_fastDone"))
                b = 14; 
              break;
            case -1201737451:
              if (str.equals("deepthroat_startDone"))
                b = 15; 
              break;
            case -941330661:
              if (str.equals("deepthroat_fastMSG1"))
                b = 16; 
              break;
            case 1301227072:
              if (str.equals("deepthroat_slowMSG1"))
                b = 17; 
              break;
            case -1295707140:
              if (str.equals("deepthroat_cumMSG1"))
                b = 18; 
              break;
            case -584662331:
              if (str.equals("cowgirl_cumDone"))
                b = 19; 
              break;
            case -1295947090:
              if (str.equals("deepthroat_cumDone"))
                b = 20; 
              break;
            case 1895538805:
              if (str.equals("summon_normalMSG1"))
                b = 21; 
              break;
            case 1895538806:
              if (str.equals("summon_normalMSG2"))
                b = 22; 
              break;
            case 1895538807:
              if (str.equals("summon_normalMSG3"))
                b = 23; 
              break;
            case 1895538808:
              if (str.equals("summon_normalMSG4"))
                b = 24; 
              break;
            case 1895538809:
              if (str.equals("summon_normalMSG5"))
                b = 25; 
              break;
            case 1895298855:
              if (str.equals("summon_normalDone"))
                b = 26; 
              break;
            case 713758766:
              if (str.equals("deepthroat_normal_prepareMSG1"))
                b = 27; 
              break;
            case -843793805:
              if (str.equals("rich_MSG1"))
                b = 28; 
              break;
            case -177721437:
              if (str.equals("disappear"))
                b = 29; 
              break;
            case 1865841938:
              if (str.equals("summon_sandMSG1"))
                b = 30; 
              break;
            case 1865841939:
              if (str.equals("summon_sandMSG2"))
                b = 31; 
              break;
            case -1246024133:
              if (str.equals("giggle"))
                b = 32; 
              break;
            case 809204182:
              if (str.equals("pounding"))
                b = 33; 
              break;
            case 3357007:
              if (str.equals("moan"))
                b = 34; 
              break;
            case 108237:
              if (str.equals("mmm"))
                b = 35; 
              break;
            case 109526449:
              if (str.equals("slide"))
                b = 36; 
              break;
            case -1083986192:
              if (str.equals("slowMoan"))
                b = 37; 
              break;
            case -788491030:
              if (str.equals("cowgirlSlowDone"))
                b = 38; 
              break;
            case 968423371:
              if (str.equals("fastMoan"))
                b = 39; 
              break;
            case -1173633360:
              if (str.equals("fastSwitch"))
                b = 40; 
              break;
            case 1534823792:
              if (str.equals("openSexUi"))
                b = 41; 
              break;
            case 98875:
              if (str.equals("cum"))
                b = 42; 
              break;
            case 1019998507:
              if (str.equals("aftermoan"))
                b = 43; 
              break;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        try {
          int i;
          fp fp;
          switch (b) {
            case 0:
              a(I18n.func_135052_a("allie.dialogue.summon1", new Object[0]));
              a(c.GIRLS_ALLIE_SCAWY[0], 0.5F);
              break;
            case 1:
              a(I18n.func_135052_a("allie.dialogue.summon2", new Object[0]));
              a(c.GIRLS_ALLIE_GIGGLE[func_70681_au().nextInt(4)]);
              break;
            case 2:
              a(I18n.func_135052_a("allie.dialogue.summon3", new Object[0]));
              break;
            case 3:
              a(I18n.func_135052_a("allie.dialogue.summon4", new Object[0]));
              a(c.GIRLS_ALLIE_LIGHTBREATHING[2]);
              break;
            case 4:
              a(I18n.func_135052_a("allie.dialogue.summon5", new Object[0]));
              a(c.GIRLS_ALLIE_HMPH[4]);
              break;
            case 5:
              a(I18n.func_135052_a("allie.dialogue.summon6", new Object[0]));
              a(c.GIRLS_ALLIE_GIGGLE[3]);
              break;
            case 6:
              a(I18n.func_135052_a("allie.dialogue.summon7", new Object[0]));
              break;
            case 7:
              try {
                a(I18n.func_135052_a("allie.dialogue.summon8", new Object[0]));
                a(c.GIRLS_ALLIE_HUH, new int[0]);
                if (n())
                  b(this.field_70170_p.func_152378_a(ae())); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 8:
              b(fp.SUMMON_WAIT);
              break;
            case 9:
              a(I18n.func_135052_a("allie.dialogue.hihi", new Object[0]));
              a(c.GIRLS_ALLIE_GIGGLE, new int[0]);
              break;
            case 10:
              a(I18n.func_135052_a("allie.dialogue.boys", new Object[0]));
              a(c.GIRLS_ALLIE_SIGH[0]);
              break;
            case 11:
              a(c.MISC_SCREAM, new int[0]);
              break;
            case 12:
              try {
                if (n())
                  fh.b(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 13:
              try {
                if (!n())
                  break; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if ("reverse_cowgirl".equals(this.m.func_187225_a(h))) {
                  this.field_70125_A = 30.0F;
                  b(fp.REVERSE_COWGIRL_START);
                  break;
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              b(fp.DEEPTHROAT_START);
              ge.b.sendToServer(new dc(f(), ae(), false, true));
              this.r = this.field_70177_z + 180.0F;
              a(0.0D, 0.0D, 1.350000023841858D, 0.0F, 30.0F);
              ds.b();
              break;
            case 14:
              try {
                if (n())
                  try {
                    if (!d3.d)
                      b(fp.DEEPTHROAT_SLOW); 
                  } catch (RuntimeException runtimeException) {
                    throw a(null);
                  }  
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 15:
              b(fp.DEEPTHROAT_SLOW);
              break;
            case 16:
              try {
                a(c.a(c.GIRLS_ALLIE_BJMOAN));
                if (n()) {
                  ds.d();
                  ds.a(0.03999999910593033D);
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 17:
              try {
                if (func_70681_au().nextFloat() > 0.33F) {
                  a(c.a(c.GIRLS_ALLIE_LIPSOUND));
                } else {
                  a(c.a(c.GIRLS_ALLIE_BJMOAN));
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (n()) {
                  ds.d();
                  ds.a(0.019999999552965164D);
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 18:
              a(c.a(c.GIRLS_ALLIE_MOAN));
              a(c.a(c.GIRLS_ALLIE_LIPSOUND));
              a(c.a(c.MISC_CUMINFLATION), 1.5F);
              break;
            case 19:
            case 20:
              try {
                if (n()) {
                  r();
                  ge.b.sendToServer(new cz(f()));
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 21:
              a(I18n.func_135052_a("allie.dialogue.sup", new Object[0]));
              a(c.GIRLS_ALLIE_GIGGLE[func_70681_au().nextInt(4)]);
              break;
            case 22:
              a(I18n.func_135052_a("allie.dialogue.youhave", new Object[0]));
              break;
            case 23:
              try {
                if (((ItemStack)this.m.func_187225_a(N)).func_77978_p().func_74762_e("sexmodUses") == 2) {
                  a(I18n.func_135052_a("allie.dialogue.2wishes", new Object[0]));
                } else {
                  a(I18n.func_135052_a("allie.dialogue.1wish", new Object[0]));
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              a(c.GIRLS_ALLIE_HMPH[4]);
              break;
            case 24:
              a("So...");
              break;
            case 25:
              a(I18n.func_135052_a("allie.dialogue.tellme", new Object[0]));
              a(c.GIRLS_ALLIE_HUH, new int[0]);
              break;
            case 26:
              try {
                b(fp.SUMMON_NORMAL_WAIT);
                if (n())
                  b((EntityPlayer)(Minecraft.func_71410_x()).field_71439_g); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 27:
              a(I18n.func_135052_a("allie.dialogue.alright", new Object[0]));
              a(c.a(c.GIRLS_ALLIE_GIGGLE));
              break;
            case 28:
              try {
                a(I18n.func_135052_a("allie.dialogue.wishgranted", new Object[0]));
                a(c.a(c.MISC_PLOB));
                if (n())
                  ge.b.sendToServer(new bw(func_174791_d())); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 29:
              this.U = 0.99F;
              break;
            case 30:
              a(I18n.func_135052_a("allie.dialogue.nooo", new Object[0]));
              a(c.GIRLS_ALLIE_SCAWY[2]);
              break;
            case 31:
              try {
                if (e())
                  b(I18n.func_135052_a("allie.dialogue.phobia", new Object[0]), true); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 32:
              a(c.GIRLS_ALLIE_GIGGLE, new int[0]);
              break;
            case 33:
              a(c.MISC_POUNDING, new int[0]);
              break;
            case 34:
              a(c.GIRLS_ALLIE_MOAN, new int[0]);
              break;
            case 35:
              a(c.a(c.GIRLS_ALLIE_MMM));
              break;
            case 36:
              a(c.MISC_SLIDE, new int[] { 0, 1, 4, 6 });
              break;
            case 37:
              try {
                if (func_70681_au().nextBoolean())
                  a(c.a(c.GIRLS_ALLIE_AHH)); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (n())
                  ds.a(0.019999999552965164D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 38:
              i = this.T;
              try {
                do {
                  this.T = func_70681_au().nextInt(3) + 1;
                } while (this.T == i);
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 39:
              try {
                if (n())
                  ds.a(0.03999999910593033D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (!this.M) {
                  a(c.a(c.GIRLS_ALLIE_MOAN));
                  this.M = true;
                  break;
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              this.M = false;
              break;
            case 40:
              try {
                if (!n())
                  break; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (!d3.d)
                  break; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              fp = y();
              try {
                if (fp == fp.REVERSE_COWGIRL_FAST_START) {
                  b(fp.REVERSE_COWGIRL_FAST_CONTINUES);
                  break;
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              N();
              i = this.L;
              try {
                do {
                  this.L = func_70681_au().nextInt(3) + 1;
                } while (this.L == i);
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 41:
              try {
                if (n())
                  ds.d(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 42:
              a(c.MISC_INSERTS, 6.0F);
              break;
            case 43:
              a(c.GIRLS_ALLIE_AFTERSESSIONMOAN, new int[0]);
              break;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      };
    this.C.registerSoundListener(iSoundListener);
    paramAnimationData.addAnimationController(this.C);
    paramAnimationData.addAnimationController(this.E);
    paramAnimationData.addAnimationController(this.s);
  }
  
  public void a(String paramString, UUID paramUUID) {
    try {
      this.R = true;
      if ("action.names.makemerichallie".equals(paramString)) {
        try {
        
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        b(f() ? fp.RICH_FIRST_TIME : fp.RICH_NORMAL);
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      a("animationFollowUp", "action.names.deepthroat".equals(paramString) ? "deepthroat" : "reverse_cowgirl");
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    b(f() ? fp.ALLIE_PREPARE_FIRST_TIME : fp.ALLIE_PREPARE_NORMAL);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\ev.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */