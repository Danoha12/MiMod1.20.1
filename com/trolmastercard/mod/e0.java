package com.trolmastercard.sexmod;

import java.util.UUID;
import javax.vecmath.Vector4d;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAIWanderAvoidWater;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.SoundKeyframeEvent;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

public class e0 extends e2 implements bh, fg {
  static final int ae = 3;
  
  public boolean Y = false;
  
  int ag = 0;
  
  boolean af = false;
  
  int Z = 0;
  
  boolean ab = true;
  
  int ac = -1;
  
  boolean aa = false;
  
  final int[] ai = new int[] { 0, 180, -90, 90 };
  
  final Vec3d[][] ad = new Vec3d[][] { { new Vec3d(0.5D, 0.0D, -0.5D), new Vec3d(0.0D, 0.0D, -1.0D) }, { new Vec3d(0.5D, 0.0D, 1.5D), new Vec3d(0.0D, 0.0D, 1.0D) }, { new Vec3d(-0.5D, 0.0D, 0.5D), new Vec3d(-1.0D, 0.0D, 0.0D) }, { new Vec3d(1.5D, 0.0D, 0.5D), new Vec3d(1.0D, 0.0D, 0.0D) } };
  
  int ah = 1;
  
  public e0(World paramWorld) {
    super(paramWorld);
    func_70105_a(0.49F, 1.65F);
    this.P = 140;
    this.O = 50;
    this.K = 140;
    this.V = new Vec3d(0.0D, -0.029999997854232782D, -0.2D);
  }
  
  public String c() {
    return "Bia";
  }
  
  public float i() {
    return -0.2F;
  }
  
  public void c() {
    a("I am living here now nya~");
    a(c.GIRLS_BIA_BREATH, new int[0]);
  }
  
  public void b() {
    this.Y = true;
  }
  
  public void b(fp paramfp) {
    // Byte code:
    //   0: aload_0
    //   1: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   4: astore_2
    //   5: aload_2
    //   6: getstatic com/trolmastercard/sexmod/fp.ANAL_CUM : Lcom/trolmastercard/sexmod/fp;
    //   9: if_acmpeq -> 26
    //   12: aload_2
    //   13: getstatic com/trolmastercard/sexmod/fp.PRONE_DOGGY_CUM : Lcom/trolmastercard/sexmod/fp;
    //   16: if_acmpne -> 45
    //   19: goto -> 26
    //   22: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   25: athrow
    //   26: aload_0
    //   27: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   30: getstatic com/trolmastercard/sexmod/e0.h : Lnet/minecraft/network/datasync/DataParameter;
    //   33: ldc ''
    //   35: invokevirtual func_187227_b : (Lnet/minecraft/network/datasync/DataParameter;Ljava/lang/Object;)V
    //   38: goto -> 45
    //   41: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   44: athrow
    //   45: aload_2
    //   46: getstatic com/trolmastercard/sexmod/fp.ANAL_CUM : Lcom/trolmastercard/sexmod/fp;
    //   49: if_acmpne -> 85
    //   52: aload_1
    //   53: getstatic com/trolmastercard/sexmod/fp.ANAL_FAST : Lcom/trolmastercard/sexmod/fp;
    //   56: if_acmpeq -> 80
    //   59: goto -> 66
    //   62: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   65: athrow
    //   66: aload_1
    //   67: getstatic com/trolmastercard/sexmod/fp.ANAL_SLOW : Lcom/trolmastercard/sexmod/fp;
    //   70: if_acmpne -> 85
    //   73: goto -> 80
    //   76: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   79: athrow
    //   80: return
    //   81: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   84: athrow
    //   85: aload_2
    //   86: getstatic com/trolmastercard/sexmod/fp.PRONE_DOGGY_CUM : Lcom/trolmastercard/sexmod/fp;
    //   89: if_acmpne -> 125
    //   92: aload_1
    //   93: getstatic com/trolmastercard/sexmod/fp.PRONE_DOGGY_HARD : Lcom/trolmastercard/sexmod/fp;
    //   96: if_acmpeq -> 120
    //   99: goto -> 106
    //   102: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   105: athrow
    //   106: aload_1
    //   107: getstatic com/trolmastercard/sexmod/fp.PRONE_DOGGY_SOFT : Lcom/trolmastercard/sexmod/fp;
    //   110: if_acmpne -> 125
    //   113: goto -> 120
    //   116: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   119: athrow
    //   120: return
    //   121: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   124: athrow
    //   125: aload_0
    //   126: aload_1
    //   127: invokespecial b : (Lcom/trolmastercard/sexmod/fp;)V
    //   130: return
    // Exception table:
    //   from	to	target	type
    //   5	19	22	java/lang/NullPointerException
    //   12	38	41	java/lang/NullPointerException
    //   45	59	62	java/lang/NullPointerException
    //   52	73	76	java/lang/NullPointerException
    //   66	81	81	java/lang/NullPointerException
    //   85	99	102	java/lang/NullPointerException
    //   92	113	116	java/lang/NullPointerException
    //   106	121	121	java/lang/NullPointerException
  }
  
  protected ResourceLocation func_184647_J() {
    return dz.c;
  }
  
  public void func_70619_bc() {
    // Byte code:
    //   0: aload_0
    //   1: invokespecial func_70619_bc : ()V
    //   4: aload_0
    //   5: getfield ab : Z
    //   8: ifeq -> 33
    //   11: aload_0
    //   12: iconst_0
    //   13: invokevirtual func_189654_d : (Z)V
    //   16: aload_0
    //   17: iconst_0
    //   18: putfield field_70145_X : Z
    //   21: aload_0
    //   22: iconst_0
    //   23: putfield ab : Z
    //   26: goto -> 33
    //   29: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   32: athrow
    //   33: aload_0
    //   34: getfield Y : Z
    //   37: ifeq -> 227
    //   40: aload_0
    //   41: dup
    //   42: getfield ag : I
    //   45: iconst_1
    //   46: iadd
    //   47: putfield ag : I
    //   50: aload_0
    //   51: invokevirtual func_174791_d : ()Lnet/minecraft/util/math/Vec3d;
    //   54: aload_0
    //   55: invokevirtual o : ()Lnet/minecraft/util/math/Vec3d;
    //   58: invokevirtual equals : (Ljava/lang/Object;)Z
    //   61: ifne -> 87
    //   64: goto -> 71
    //   67: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   70: athrow
    //   71: aload_0
    //   72: getfield ag : I
    //   75: bipush #40
    //   77: if_icmple -> 156
    //   80: goto -> 87
    //   83: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   86: athrow
    //   87: aload_0
    //   88: iconst_0
    //   89: putfield Y : Z
    //   92: aload_0
    //   93: iconst_0
    //   94: putfield ag : I
    //   97: aload_0
    //   98: aload_0
    //   99: getfield field_70170_p : Lnet/minecraft/world/World;
    //   102: invokevirtual func_73046_m : ()Lnet/minecraft/server/MinecraftServer;
    //   105: invokevirtual func_184103_al : ()Lnet/minecraft/server/management/PlayerList;
    //   108: aload_0
    //   109: invokevirtual ae : ()Ljava/util/UUID;
    //   112: invokevirtual func_177451_a : (Ljava/util/UUID;)Lnet/minecraft/entity/player/EntityPlayerMP;
    //   115: getfield field_70177_z : F
    //   118: ldc 180.0
    //   120: fadd
    //   121: invokevirtual b : (F)V
    //   124: aload_0
    //   125: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   128: getstatic com/trolmastercard/sexmod/e0.G : Lnet/minecraft/network/datasync/DataParameter;
    //   131: iconst_1
    //   132: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   135: invokevirtual func_187227_b : (Lnet/minecraft/network/datasync/DataParameter;Ljava/lang/Object;)V
    //   138: aload_0
    //   139: invokevirtual func_70661_as : ()Lnet/minecraft/pathfinding/PathNavigate;
    //   142: invokevirtual func_75499_g : ()V
    //   145: aload_0
    //   146: invokevirtual U : ()V
    //   149: goto -> 227
    //   152: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   155: athrow
    //   156: aload_0
    //   157: aload_0
    //   158: invokevirtual I : ()Ljava/lang/Float;
    //   161: invokevirtual floatValue : ()F
    //   164: putfield field_70177_z : F
    //   167: getstatic com/trolmastercard/sexmod/e0.e : Lnet/minecraft/network/datasync/DataParameter;
    //   170: aconst_null
    //   171: invokevirtual equals : (Ljava/lang/Object;)Z
    //   174: pop
    //   175: goto -> 187
    //   178: astore_1
    //   179: aload_0
    //   180: aload_0
    //   181: invokevirtual aa : ()Lnet/minecraft/util/math/Vec3d;
    //   184: invokevirtual c : (Lnet/minecraft/util/math/Vec3d;)V
    //   187: aload_0
    //   188: iconst_0
    //   189: invokevirtual func_189654_d : (Z)V
    //   192: aload_0
    //   193: invokevirtual func_174791_d : ()Lnet/minecraft/util/math/Vec3d;
    //   196: aload_0
    //   197: invokevirtual o : ()Lnet/minecraft/util/math/Vec3d;
    //   200: bipush #40
    //   202: aload_0
    //   203: getfield ag : I
    //   206: isub
    //   207: invokestatic a : (Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;I)Lnet/minecraft/util/math/Vec3d;
    //   210: astore_1
    //   211: aload_0
    //   212: aload_1
    //   213: getfield field_72450_a : D
    //   216: aload_1
    //   217: getfield field_72448_b : D
    //   220: aload_1
    //   221: getfield field_72449_c : D
    //   224: invokevirtual func_70107_b : (DDD)V
    //   227: aload_0
    //   228: getfield af : Z
    //   231: ifeq -> 460
    //   234: aload_0
    //   235: invokevirtual func_174791_d : ()Lnet/minecraft/util/math/Vec3d;
    //   238: aload_0
    //   239: invokevirtual o : ()Lnet/minecraft/util/math/Vec3d;
    //   242: invokevirtual func_72438_d : (Lnet/minecraft/util/math/Vec3d;)D
    //   245: ldc2_w 0.6
    //   248: dcmpg
    //   249: iflt -> 276
    //   252: goto -> 259
    //   255: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   258: athrow
    //   259: aload_0
    //   260: getfield Z : I
    //   263: sipush #200
    //   266: if_icmple -> 379
    //   269: goto -> 276
    //   272: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   275: athrow
    //   276: aload_0
    //   277: iconst_0
    //   278: putfield af : Z
    //   281: aload_0
    //   282: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   285: getstatic com/trolmastercard/sexmod/e0.G : Lnet/minecraft/network/datasync/DataParameter;
    //   288: iconst_1
    //   289: invokestatic valueOf : (Z)Ljava/lang/Boolean;
    //   292: invokevirtual func_187227_b : (Lnet/minecraft/network/datasync/DataParameter;Ljava/lang/Object;)V
    //   295: aload_0
    //   296: iconst_0
    //   297: putfield Z : I
    //   300: aload_0
    //   301: iconst_1
    //   302: putfield field_70145_X : Z
    //   305: aload_0
    //   306: iconst_1
    //   307: invokevirtual func_189654_d : (Z)V
    //   310: aload_0
    //   311: dconst_0
    //   312: putfield field_70159_w : D
    //   315: aload_0
    //   316: dconst_0
    //   317: putfield field_70181_x : D
    //   320: aload_0
    //   321: dconst_0
    //   322: putfield field_70179_y : D
    //   325: ldc 'anal'
    //   327: aload_0
    //   328: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   331: getstatic com/trolmastercard/sexmod/e0.h : Lnet/minecraft/network/datasync/DataParameter;
    //   334: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   337: invokevirtual equals : (Ljava/lang/Object;)Z
    //   340: ifeq -> 369
    //   343: goto -> 350
    //   346: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   349: athrow
    //   350: aload_0
    //   351: getstatic com/trolmastercard/sexmod/fp.ANAL_PREPARE : Lcom/trolmastercard/sexmod/fp;
    //   354: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   357: aload_0
    //   358: iconst_0
    //   359: invokevirtual f : (I)V
    //   362: goto -> 460
    //   365: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   368: athrow
    //   369: aload_0
    //   370: getstatic com/trolmastercard/sexmod/fp.SITDOWN : Lcom/trolmastercard/sexmod/fp;
    //   373: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   376: goto -> 460
    //   379: aload_0
    //   380: dup
    //   381: getfield Z : I
    //   384: iconst_1
    //   385: iadd
    //   386: putfield Z : I
    //   389: aload_0
    //   390: getfield Z : I
    //   393: bipush #60
    //   395: if_icmpeq -> 414
    //   398: aload_0
    //   399: getfield Z : I
    //   402: bipush #120
    //   404: if_icmpne -> 460
    //   407: goto -> 414
    //   410: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   413: athrow
    //   414: aload_0
    //   415: invokevirtual func_70661_as : ()Lnet/minecraft/pathfinding/PathNavigate;
    //   418: invokevirtual func_75499_g : ()V
    //   421: aload_0
    //   422: invokevirtual func_70661_as : ()Lnet/minecraft/pathfinding/PathNavigate;
    //   425: aload_0
    //   426: invokevirtual o : ()Lnet/minecraft/util/math/Vec3d;
    //   429: getfield field_72450_a : D
    //   432: aload_0
    //   433: invokevirtual o : ()Lnet/minecraft/util/math/Vec3d;
    //   436: getfield field_72448_b : D
    //   439: aload_0
    //   440: invokevirtual o : ()Lnet/minecraft/util/math/Vec3d;
    //   443: getfield field_72449_c : D
    //   446: ldc2_w 0.35
    //   449: invokevirtual func_75492_a : (DDDD)Z
    //   452: pop
    //   453: goto -> 460
    //   456: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   459: athrow
    //   460: return
    // Exception table:
    //   from	to	target	type
    //   0	26	29	java/lang/NullPointerException
    //   33	64	67	java/lang/NullPointerException
    //   40	80	83	java/lang/NullPointerException
    //   71	152	152	java/lang/NullPointerException
    //   167	175	178	java/lang/NullPointerException
    //   227	252	255	java/lang/NullPointerException
    //   234	269	272	java/lang/NullPointerException
    //   259	343	346	java/lang/NullPointerException
    //   276	365	365	java/lang/NullPointerException
    //   379	407	410	java/lang/NullPointerException
    //   398	453	456	java/lang/NullPointerException
  }
  
  public boolean func_184645_a(EntityPlayer paramEntityPlayer, EnumHand paramEnumHand) {
    try {
      if (super.func_184645_a(paramEntityPlayer, paramEnumHand))
        return true; 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (y() == fp.SITDOWNIDLE)
        return true; 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    ItemStack itemStack = paramEntityPlayer.func_184586_b(paramEnumHand);
    try {
    
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    boolean bool = (itemStack.func_77973_b() == Items.field_151057_cb) ? true : false;
    try {
      if (bool) {
        itemStack.func_111282_a(paramEntityPlayer, (EntityLivingBase)this, paramEnumHand);
        return true;
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (this.field_70170_p.field_72995_K)
        try {
          if (!b(paramEntityPlayer))
            a(I18n.func_135052_a("bia.dialogue.busy", new Object[0])); 
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        }  
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    return true;
  }
  
  public boolean b(EntityPlayer paramEntityPlayer) {
    // Byte code:
    //   0: aload_0
    //   1: invokevirtual ae : ()Ljava/util/UUID;
    //   4: ifnonnull -> 124
    //   7: aload_0
    //   8: invokevirtual J : ()Z
    //   11: ifeq -> 59
    //   14: goto -> 21
    //   17: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   20: athrow
    //   21: aload_0
    //   22: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   25: getstatic com/trolmastercard/sexmod/e0.v : Lnet/minecraft/network/datasync/DataParameter;
    //   28: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   31: checkcast java/lang/String
    //   34: invokestatic func_71410_x : ()Lnet/minecraft/client/Minecraft;
    //   37: getfield field_71439_g : Lnet/minecraft/client/entity/EntityPlayerSP;
    //   40: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   43: invokevirtual toString : ()Ljava/lang/String;
    //   46: invokevirtual equals : (Ljava/lang/Object;)Z
    //   49: ifeq -> 124
    //   52: goto -> 59
    //   55: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   58: athrow
    //   59: iconst_3
    //   60: anewarray java/lang/String
    //   63: dup
    //   64: iconst_0
    //   65: aload_0
    //   66: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   69: getstatic com/trolmastercard/sexmod/e0.D : Lnet/minecraft/network/datasync/DataParameter;
    //   72: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   75: checkcast java/lang/Integer
    //   78: invokevirtual intValue : ()I
    //   81: iconst_1
    //   82: if_icmpne -> 101
    //   85: goto -> 92
    //   88: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   91: athrow
    //   92: ldc 'action.names.strip'
    //   94: goto -> 103
    //   97: invokestatic a : (Ljava/lang/NullPointerException;)Ljava/lang/NullPointerException;
    //   100: athrow
    //   101: ldc 'action.names.dressup'
    //   103: aastore
    //   104: dup
    //   105: iconst_1
    //   106: ldc 'action.names.talk'
    //   108: aastore
    //   109: dup
    //   110: iconst_2
    //   111: ldc 'action.names.headpat'
    //   113: aastore
    //   114: astore_2
    //   115: aload_1
    //   116: aload_0
    //   117: aload_2
    //   118: iconst_1
    //   119: invokestatic a : (Lnet/minecraft/entity/player/EntityPlayer;Lcom/trolmastercard/sexmod/em;[Ljava/lang/String;Z)V
    //   122: iconst_1
    //   123: ireturn
    //   124: iconst_0
    //   125: ireturn
    // Exception table:
    //   from	to	target	type
    //   0	14	17	java/lang/NullPointerException
    //   7	52	55	java/lang/NullPointerException
    //   21	85	88	java/lang/NullPointerException
    //   59	97	97	java/lang/NullPointerException
  }
  
  void b(EntityPlayer paramEntityPlayer) {
    a(paramEntityPlayer, this, new String[] { "action.names.anal", "doggy" }, false);
  }
  
  public void ac() {
    try {
      if (Q())
        try {
          if (!this.aa)
            r(); 
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        }  
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    this.aa = false;
  }
  
  public void func_70071_h_() {
    try {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K)
        try {
          if (n())
            try {
              if (y() == fp.PRONE_DOGGY_INTRO)
                try {
                  if (!fh.a())
                    ds.d(); 
                } catch (NullPointerException nullPointerException) {
                  throw a(null);
                }  
            } catch (NullPointerException nullPointerException) {
              throw a(null);
            }  
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        }  
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    d();
  }
  
  protected void V() {
    super.V();
    this.ac = -1;
  }
  
  void d() {
    fp fp = y();
    try {
      if (fp != fp.ANAL_WAIT)
        try {
          if (fp != fp.SITDOWNIDLE)
            return; 
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        }  
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_72890_a((Entity)this, 10.0D);
    try {
      if (entityPlayer == null)
        return; 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (entityPlayer.func_70032_d((Entity)this) > 1.0F)
        return; 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (this.ac == -1) {
        try {
          if (this.field_70170_p.field_72995_K) {
            fh.b();
            d3.a(false);
          } else {
            e(entityPlayer.getPersistentID());
          } 
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        } 
        this.ac = j;
        return;
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (--this.ac > 0)
        return; 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      this.ac = -1;
      entityPlayer.field_70145_X = true;
      entityPlayer.func_189654_d(true);
      if (fp == fp.ANAL_WAIT) {
        if (!this.field_70170_p.field_72995_K) {
          b(fp.ANAL_START);
          Vec3d vec3d = o().func_178787_e(ck.a(-0.3D, -1.0D, -0.5D, I().floatValue()));
          entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
        } else {
          try {
            if (n())
              ds.d(); 
          } catch (NullPointerException nullPointerException) {
            throw a(null);
          } 
        } 
        return;
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    float f = I().floatValue();
    entityPlayer.field_70177_z = f;
    entityPlayer.field_70125_A = 60.0F;
    if (!this.field_70170_p.field_72995_K) {
      f(0);
      b(fp.PRONE_DOGGY_INTRO);
      Vec3d vec3d1 = o();
      Vec3d vec3d2 = vec3d1.func_178787_e(ck.a(0.0D, 0.0D, 1.0D, f));
      c(vec3d2);
      Vec3d vec3d3 = vec3d1.func_178787_e(ck.a(0.0D, 1.1875D - entityPlayer.func_70047_e(), 0.5D, f));
      entityPlayer.func_70634_a(vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c);
      a(true);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  public void ag() {
    try {
      super.ag();
      if (y() != fp.PRONE_DOGGY_HARD)
        return; 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    int i = this.ah;
    try {
      do {
        this.ah = func_70681_au().nextInt(3) + 1;
      } while (i == this.ah);
      return;
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
  }
  
  public void g() {
    this.z = new EntityAIWanderAvoidWater(this, 0.35D);
    this.o = new df((EntityLiving)this, (Class)EntityPlayer.class, 3.0F, 1.0F);
    this.field_70714_bg.func_75776_a(5, (EntityAIBase)this.o);
    this.field_70714_bg.func_75776_a(5, (EntityAIBase)this.z);
  }
  
  public void a(String paramString, UUID paramUUID) {
    super.a(paramString, paramUUID);
    String str = paramString;
    byte b = -1;
    try {
      switch (str.hashCode()) {
        case -1483430326:
          if (str.equals("action.names.talk"))
            b = 0; 
          break;
        case 384784485:
          if (str.equals("action.names.headpat"))
            b = 1; 
          break;
        case -1483984202:
          if (str.equals("action.names.anal"))
            b = 2; 
          break;
        case 95761198:
          if (str.equals("doggy"))
            b = 3; 
          break;
        case 1506060468:
          if (str.equals("action.names.dressup"))
            b = 4; 
          break;
        case 1257948474:
          if (str.equals("action.names.strip"))
            b = 5; 
          break;
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      switch (b) {
        case 0:
          e((Minecraft.func_71410_x()).field_71439_g.getPersistentID());
          a("playerSheHasSexWith", (Minecraft.func_71410_x()).field_71439_g.getPersistentID().toString());
          a("animationFollowUp", "talkHorny");
          a(paramUUID);
          break;
        case 1:
          e((Minecraft.func_71410_x()).field_71439_g.getPersistentID());
          a("playerSheHasSexWith", (Minecraft.func_71410_x()).field_71439_g.getPersistentID().toString());
          a("animationFollowUp", "Headpat");
          a(paramUUID);
          break;
        case 2:
          a("animationFollowUp", "anal");
          b(fp.TALK_RESPONSE);
          this.aa = true;
          break;
        case 3:
          a("animationFollowUp", "doggy");
          b(fp.TALK_RESPONSE);
          this.aa = true;
          break;
        case 4:
        case 5:
          b(fp.STRIP);
          break;
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
  }
  
  public void func_70645_a(DamageSource paramDamageSource) {
    try {
      super.func_70645_a(paramDamageSource);
      if (this.field_70170_p.field_72995_K)
        return; 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    EntityItem entityItem = new EntityItem(this.field_70170_p, this.field_70165_t, this.field_70163_u, this.field_70161_v, new ItemStack(Blocks.field_150325_L, func_70681_au().nextInt(4), 12));
    this.field_70170_p.func_72838_d((Entity)entityItem);
  }
  
  void a(UUID paramUUID) {
    a(true, true, paramUUID);
    d3.a(false);
  }
  
  Vector4d a() {
    BlockPos blockPos = null;
    byte b = 0;
    while (!a(blockPos)) {
      blockPos = a(func_180425_c(), b);
      if (++b == 50)
        break; 
    } 
    try {
      if (blockPos != null)
        try {
          if (b != 50) {
            this.field_70714_bg.func_85156_a((EntityAIBase)this.z);
            this.field_70714_bg.func_85156_a((EntityAIBase)this.o);
            Vec3d vec3d1 = new Vec3d(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p());
            byte b1 = -1;
            for (byte b2 = 0; b2 < this.ad.length; b2++) {
              Vec3d vec3d3 = vec3d1.func_178787_e(this.ad[b2][1]);
              Vec3d vec3d4 = vec3d1.func_178788_d(this.ad[b2][1]);
              Block block = this.field_70170_p.func_180495_p(new BlockPos(vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c)).func_177230_c();
              try {
                if (block == Blocks.field_150350_a)
                  try {
                    if (cj.b(this.field_70170_p, new BlockPos(vec3d4)))
                      if (b1 == -1) {
                        b1 = b2;
                      } else {
                        double d1 = func_180425_c().func_177954_c((vec3d1.func_178787_e(this.ad[b1][0])).field_72450_a, (vec3d1.func_178787_e(this.ad[b1][0])).field_72448_b, (vec3d1.func_178787_e(this.ad[b1][0])).field_72449_c);
                        double d2 = func_180425_c().func_177954_c((vec3d1.func_178787_e(this.ad[b2][0])).field_72450_a, (vec3d1.func_178787_e(this.ad[b2][0])).field_72448_b, (vec3d1.func_178787_e(this.ad[b2][0])).field_72449_c);
                        if (d2 < d1)
                          b1 = b2; 
                      }  
                  } catch (NullPointerException nullPointerException) {
                    throw a(null);
                  }  
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
            } 
            try {
              if (b1 == -1) {
                a(c.GIRLS_BIA_BREATH[2]);
                a(I18n.func_135052_a("jenny.dialogue.nobedinsight", new Object[0]));
                return null;
              } 
            } catch (NullPointerException nullPointerException) {
              throw a(null);
            } 
            Vec3d vec3d2 = vec3d1.func_178787_e(this.ad[b1][0]);
            return new Vector4d(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c, this.ai[b1]);
          } 
          a(c.GIRLS_BIA_BREATH[2]);
          a(I18n.func_135052_a("jenny.dialogue.nobedinsight", new Object[0]));
          return null;
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        }  
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    a(c.GIRLS_BIA_BREATH[2]);
    a(I18n.func_135052_a("jenny.dialogue.nobedinsight", new Object[0]));
    return null;
  }
  
  boolean a(BlockPos paramBlockPos) {
    try {
      if (paramBlockPos == null)
        return false; 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (cj.b(this.field_70170_p, paramBlockPos.func_177978_c()))
        try {
          if (this.field_70170_p.func_175623_d(paramBlockPos.func_177968_d()))
            return true; 
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        }  
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (cj.b(this.field_70170_p, paramBlockPos.func_177974_f()))
        try {
          if (this.field_70170_p.func_175623_d(paramBlockPos.func_177976_e()))
            return true; 
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        }  
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (cj.b(this.field_70170_p, paramBlockPos.func_177968_d()))
        try {
          if (this.field_70170_p.func_175623_d(paramBlockPos.func_177978_c()))
            return true; 
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        }  
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (cj.b(this.field_70170_p, paramBlockPos.func_177976_e()))
        try {
          if (this.field_70170_p.func_175623_d(paramBlockPos.func_177974_f()))
            return true; 
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        }  
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    return false;
  }
  
  Vector4d b() {
    BlockPos blockPos = a(func_180425_c());
    try {
      if (blockPos == null) {
        a(c.GIRLS_BIA_BREATH[2]);
        a(I18n.func_135052_a("jenny.dialogue.nobedinsight", new Object[0]));
        return null;
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    this.field_70714_bg.func_85156_a((EntityAIBase)this.z);
    this.field_70714_bg.func_85156_a((EntityAIBase)this.o);
    Vec3d vec3d1 = new Vec3d(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p());
    byte b = -1;
    for (byte b1 = 0; b1 < this.ad.length; b1++) {
      Vec3d vec3d = vec3d1.func_178787_e(this.ad[b1][1]);
      try {
        if (this.field_70170_p.func_180495_p(new BlockPos(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c)).func_177230_c() == Blocks.field_150350_a)
          if (b == -1) {
            b = b1;
          } else {
            double d1 = func_180425_c().func_177954_c((vec3d1.func_178787_e(this.ad[b][0])).field_72450_a, (vec3d1.func_178787_e(this.ad[b][0])).field_72448_b, (vec3d1.func_178787_e(this.ad[b][0])).field_72449_c);
            double d2 = func_180425_c().func_177954_c((vec3d1.func_178787_e(this.ad[b1][0])).field_72450_a, (vec3d1.func_178787_e(this.ad[b1][0])).field_72448_b, (vec3d1.func_178787_e(this.ad[b1][0])).field_72449_c);
            if (d2 < d1)
              b = b1; 
          }  
      } catch (NullPointerException nullPointerException) {
        throw a(null);
      } 
    } 
    try {
      if (b == -1) {
        a(c.GIRLS_BIA_BREATH[2]);
        a(I18n.func_135052_a("jenny.dialogue.bedobscured", new Object[0]));
        return null;
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    Vec3d vec3d2 = vec3d1.func_178787_e(this.ad[b][0]);
    return new Vector4d(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c, this.ai[b]);
  }
  
  public void a() {
    String str = (String)this.m.func_187225_a(h);
    try {
    
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    Vector4d vector4d = str.equals("anal") ? b() : a();
    try {
      if (vector4d == null)
        return; 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    Vec3d vec3d = new Vec3d(vector4d.getX(), vector4d.getY(), vector4d.getZ());
    b((float)vector4d.getW());
    c(vec3d);
    this.r = I().floatValue();
    func_70661_as().func_75499_g();
    func_70661_as().func_75492_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, 0.35D);
    this.af = true;
    this.Z = 0;
  }
  
  protected fp c(fp paramfp) {
    try {
      if (paramfp == fp.ANAL_SLOW)
        return fp.ANAL_FAST; 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.PRONE_DOGGY_INTRO)
        return fp.PRONE_DOGGY_INSERT; 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    return null;
  }
  
  protected fp a(fp paramfp) {
    try {
      if (paramfp != fp.ANAL_SLOW) {
        try {
          if (paramfp == fp.ANAL_FAST)
            return fp.ANAL_CUM; 
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        } 
      } else {
        return fp.ANAL_CUM;
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (paramfp != fp.PRONE_DOGGY_SOFT)
        try {
          return (paramfp != fp.PRONE_DOGGY_HARD) ? null : fp.PRONE_DOGGY_CUM;
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        }  
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    return fp.PRONE_DOGGY_CUM;
  }
  
  protected void U() {
    String str = (String)this.m.func_187225_a(h);
    byte b = -1;
    try {
      switch (str.hashCode()) {
        case -1758027254:
          if (str.equals("talkHorny"))
            b = 0; 
          break;
        case -1834996061:
          if (str.equals("Headpat"))
            b = 1; 
          break;
        case 95761198:
          if (str.equals("doggy"))
            b = 2; 
          break;
        case 2998552:
          if (str.equals("anal"))
            b = 3; 
          break;
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      switch (b) {
        case 0:
          b(fp.TALK_HORNY);
          break;
        case 1:
          b(fp.HEAD_PAT);
          break;
        case 2:
        case 3:
          r();
          ge.b.sendToServer(new ac(f()));
          return;
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      if (this.field_70170_p.field_72995_K) {
        a("animationFollowUp", "");
      } else {
        this.m.func_187227_b(h, "");
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
  }
  
  public float T() {
    return 35.0F;
  }
  
  public float ai() {
    return 140.0F;
  }
  
  protected <E extends software.bernie.geckolib3.core.IAnimatable> PlayState a(AnimationEvent<E> paramAnimationEvent) {
    try {
      if (this.field_70170_p instanceof gj)
        return null; 
    } catch (NullPointerException nullPointerException) {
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
        case -103677777:
          if (str.equals("movement"))
            b = 1; 
          break;
        case -1422950858:
          if (str.equals("action"))
            b = 2; 
          break;
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    try {
      switch (b) {
        case 0:
          try {
            if (y() == fp.NULL) {
              try {
                if ((y()).autoBlink) {
                  a("animation.bia.fhappy", true, paramAnimationEvent);
                  break;
                } 
                a("animation.bia.null", true, paramAnimationEvent);
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              break;
            } 
          } catch (NullPointerException nullPointerException) {
            throw a(null);
          } 
          a("animation.bia.null", true, paramAnimationEvent);
        case 1:
          try {
            if (y() != fp.NULL) {
              a("animation.bia.null", true, paramAnimationEvent);
              break;
            } 
          } catch (NullPointerException nullPointerException) {
            throw a(null);
          } 
          try {
            if (func_184218_aH()) {
              a("animation.bia.sit", true, paramAnimationEvent);
              break;
            } 
          } catch (NullPointerException nullPointerException) {
            throw a(null);
          } 
          try {
            if (Math.abs(this.field_70169_q - this.field_70165_t) + Math.abs(this.field_70166_s - this.field_70161_v) > 0.0D) {
              try {
                switch (a.a[q().ordinal()]) {
                  case 1:
                    a("animation.bia.run", true, paramAnimationEvent);
                    break;
                  case 2:
                    a("animation.bia.fastwalk", true, paramAnimationEvent);
                    break;
                  case 3:
                    a("animation.bia.walk", true, paramAnimationEvent);
                    break;
                } 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              this.field_70177_z = this.field_70759_as;
              break;
            } 
          } catch (NullPointerException nullPointerException) {
            throw a(null);
          } 
          a("animation.bia.idle", true, paramAnimationEvent);
          break;
        case 2:
          try {
            switch (a.b[y().ordinal()]) {
              case 1:
                a("animation.bia.null", true, paramAnimationEvent);
                break;
              case 2:
                a("animation.bia.strip", false, paramAnimationEvent);
                break;
              case 3:
                a("animation.bia.attack" + this.S, false, paramAnimationEvent);
                break;
              case 4:
                a("animation.bia.bowcharge", false, paramAnimationEvent);
                break;
              case 5:
                a("animation.bia.ride", true, paramAnimationEvent);
                break;
              case 6:
                a("animation.bia.sit", true, paramAnimationEvent);
                break;
              case 7:
                a("animation.bia.throwpearl", false, paramAnimationEvent);
                break;
              case 8:
                a("animation.bia.downed", true, paramAnimationEvent);
                break;
              case 9:
                a("animation.bia.talk_horny2", true, paramAnimationEvent);
                break;
              case 10:
                a("animation.bia.talk_idle2", true, paramAnimationEvent);
                break;
              case 11:
                a("animation.bia.talk_response", true, paramAnimationEvent);
                break;
              case 12:
                a("animation.bia.anal_prepare", false, paramAnimationEvent);
                break;
              case 13:
                a("animation.bia.anal_wait", false, paramAnimationEvent);
                break;
              case 14:
                a("animation.bia.anal_start", true, paramAnimationEvent);
                break;
              case 15:
                a("animation.bia.anal_slow", true, paramAnimationEvent);
                break;
              case 16:
                a("animation.bia.anal_fast", true, paramAnimationEvent);
                break;
              case 17:
                a("animation.bia.anal_cum", false, paramAnimationEvent);
                break;
              case 18:
                a("animation.bia.headpat", false, paramAnimationEvent);
                break;
              case 19:
                a("animation.bia.sitdown", false, paramAnimationEvent);
                break;
              case 20:
                a("animation.bia.sitdownidle", true, paramAnimationEvent);
                break;
              case 21:
                a("animation.bia.prone_doggy_intro", true, paramAnimationEvent);
                break;
              case 22:
                a("animation.bia.prone_doggy_insert", true, paramAnimationEvent);
                break;
              case 23:
                a("animation.bia.prone_doggy_soft", true, paramAnimationEvent);
                break;
              case 24:
                a("animation.bia.prone_doggy_hard" + this.ah, true, paramAnimationEvent);
                break;
              case 25:
                a("animation.bia.prone_doggy_cum", true, paramAnimationEvent);
                break;
              case 26:
                a("animation.bia.wave_idle", true, paramAnimationEvent);
                break;
              case 27:
                a("animation.bia.wave", true, paramAnimationEvent);
                break;
            } 
          } catch (NullPointerException nullPointerException) {
            throw a(null);
          } 
          break;
      } 
    } catch (NullPointerException nullPointerException) {
      throw a(null);
    } 
    return PlayState.CONTINUE;
  }
  
  @SideOnly(Side.CLIENT)
  public void registerControllers(AnimationData paramAnimationData) {
    try {
      if (this.C == null)
        p(); 
    } catch (NullPointerException nullPointerException) {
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
            case -558244113:
              if (str.equals("becomeNude"))
                b = 1; 
              break;
            case -188461382:
              if (str.equals("stripDone"))
                b = 2; 
              break;
            case -188221432:
              if (str.equals("stripMSG1"))
                b = 3; 
              break;
            case 1988710681:
              if (str.equals("sexUiOn"))
                b = 4; 
              break;
            case 106540102:
              if (str.equals("pearl"))
                b = 5; 
              break;
            case 1902553459:
              if (str.equals("talk_hornyMSG1"))
                b = 6; 
              break;
            case 1902553460:
              if (str.equals("talk_hornyMSG2"))
                b = 7; 
              break;
            case 1902553461:
              if (str.equals("talk_hornyMSG3"))
                b = 8; 
              break;
            case 1902553462:
              if (str.equals("talk_hornyMSG4"))
                b = 9; 
              break;
            case 1902313509:
              if (str.equals("talk_hornyDone"))
                b = 10; 
              break;
            case 770079076:
              if (str.equals("talk_responseMSG1"))
                b = 11; 
              break;
            case 770079077:
              if (str.equals("talk_responseMSG2"))
                b = 12; 
              break;
            case 770079078:
              if (str.equals("talk_responseMSG3"))
                b = 13; 
              break;
            case 769839126:
              if (str.equals("talk_responseDone"))
                b = 14; 
              break;
            case -712528432:
              if (str.equals("anal_prepareMSG1"))
                b = 15; 
              break;
            case -712528431:
              if (str.equals("anal_prepareMSG2"))
                b = 16; 
              break;
            case -712768382:
              if (str.equals("anal_prepareDone"))
                b = 17; 
              break;
            case -193707541:
              if (str.equals("anal_startMSG1"))
                b = 18; 
              break;
            case 1723578003:
              if (str.equals("anal_fastMSG1"))
                b = 19; 
              break;
            case -328831560:
              if (str.equals("anal_slowMSG1"))
                b = 20; 
              break;
            case -193707540:
              if (str.equals("anal_startMSG2"))
                b = 21; 
              break;
            case 1723338053:
              if (str.equals("anal_fastDone"))
                b = 22; 
              break;
            case -193947491:
              if (str.equals("anal_startDone"))
                b = 23; 
              break;
            case -794100347:
              if (str.equals("anal_cumMSG2"))
                b = 24; 
              break;
            case 403702091:
              if (str.equals("blackScreen"))
                b = 25; 
              break;
            case -1823121897:
              if (str.equals("anal_cumBlackScreen"))
                b = 26; 
              break;
            case -1770106804:
              if (str.equals("doggy_cumDone"))
                b = 27; 
              break;
            case -794340298:
              if (str.equals("anal_cumDone"))
                b = 28; 
              break;
            case 1888271923:
              if (str.equals("headpatMSG1"))
                b = 29; 
              break;
            case 1888271924:
              if (str.equals("headpatMSG2"))
                b = 30; 
              break;
            case 1888271925:
              if (str.equals("headpatMSG3"))
                b = 31; 
              break;
            case 1888271926:
              if (str.equals("headpatMSG4"))
                b = 32; 
              break;
            case 1888031973:
              if (str.equals("headpatDone"))
                b = 33; 
              break;
            case -1729477776:
              if (str.equals("sitdownMSG1"))
                b = 34; 
              break;
            case -1729717726:
              if (str.equals("sitdownDone"))
                b = 35; 
              break;
            case 109526449:
              if (str.equals("slide"))
                b = 36; 
              break;
            case 106857100:
              if (str.equals("pound"))
                b = 37; 
              break;
            case -191850083:
              if (str.equals("doggyMoan"))
                b = 38; 
              break;
            case 495074306:
              if (str.equals("doggySwitch"))
                b = 39; 
              break;
            case -1648048447:
              if (str.equals("doggyReset"))
                b = 40; 
              break;
            case 98875:
              if (str.equals("cum"))
                b = 41; 
              break;
            case -1204456966:
              if (str.equals("orgasm1"))
                b = 42; 
              break;
            case -1204456965:
              if (str.equals("orgasm2"))
                b = 43; 
              break;
          } 
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        } 
        try {
          switch (b) {
            case 0:
              try {
                b(fp.NULL);
                if (++this.S == 3)
                  this.S = 0; 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              break;
            case 1:
              try {
                if (e()) {
                  try {
                  
                  } catch (NullPointerException nullPointerException) {
                    throw a(null);
                  } 
                  a("currentModel", (((Integer)this.m.func_187225_a(D)).intValue() == 1) ? "0" : "1");
                } 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              break;
            case 2:
              r();
              U();
              break;
            case 3:
              a(I18n.func_135052_a("bia.dialogue.hihi", new Object[0]));
              a(c.a(c.GIRLS_BIA_GIGGLE));
              break;
            case 4:
              try {
                if (n())
                  ds.d(); 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              break;
            case 5:
              ge.b.sendToServer(new gg(f()));
              break;
            case 6:
              a(I18n.func_135052_a("bia.dialogue.heya", new Object[0]));
              a(c.GIRLS_BIA_HEY, new int[0]);
              break;
            case 7:
              a(I18n.func_135052_a("bia.dialogue.horny", new Object[0]));
              a(c.GIRLS_BIA_GIGGLE[2]);
              break;
            case 8:
              a(I18n.func_135052_a("bia.dialogue.so", new Object[0]));
              a(c.GIRLS_BIA_BREATH[0]);
              break;
            case 9:
              a(I18n.func_135052_a("bia.dialogue.fun", new Object[0]));
              a(c.GIRLS_BIA_HUH[0]);
              break;
            case 10:
              try {
                b(fp.TALK_IDLE);
                if (n())
                  b((EntityPlayer)(Minecraft.func_71410_x()).field_71439_g); 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              break;
            case 11:
              a(I18n.func_135052_a("bia.dialogue.huh", new Object[0]));
              a(c.GIRLS_BIA_HUH[2]);
              break;
            case 12:
              a(I18n.func_135052_a("bia.dialogue.iuhm", new Object[0]));
              a(c.GIRLS_BIA_BREATH[1]);
              break;
            case 13:
              a(I18n.func_135052_a("bia.dialogue.yes", new Object[0]));
              a(c.GIRLS_BIA_GIGGLE[0]);
              break;
            case 14:
              try {
                if (n())
                  s(); 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              U();
              break;
            case 15:
              a(c.MISC_PLOB[0]);
              break;
            case 16:
              a(c.MISC_BEDRUSTLE[0]);
              break;
            case 17:
              try {
                b(fp.ANAL_WAIT);
                if (n())
                  ds.b(); 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              break;
            case 18:
              a(c.GIRLS_BIA_MMM[3]);
              a(c.MISC_POUNDING[34]);
              break;
            case 19:
              try {
                if (n())
                  ds.a(0.02D); 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
            case 20:
            case 21:
              try {
                if (n())
                  ds.a(0.02D); 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              a(c.a(c.MISC_POUNDING), 0.5F);
              a(c.a(c.GIRLS_BIA_AHH));
              break;
            case 22:
              try {
                if (!n())
                  break; 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              try {
                if (d3.d)
                  break; 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
            case 23:
              try {
                b(fp.ANAL_SLOW);
                if (n())
                  ds.d(); 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              break;
            case 24:
              a(c.a(c.GIRLS_BIA_AHH));
              break;
            case 25:
            case 26:
              try {
                if (n())
                  fh.b(); 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              break;
            case 27:
            case 28:
              try {
                if (n()) {
                  ds.b();
                  r();
                } 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              break;
            case 29:
              a(I18n.func_135052_a("bia.dialogue.headpats", new Object[0]));
              a(c.GIRLS_BIA_BREATH[0]);
              break;
            case 30:
              a(I18n.func_135052_a("bia.dialogue.hmm", new Object[0]));
              a(c.GIRLS_BIA_MMM[0]);
              break;
            case 31:
              a(I18n.func_135052_a("bia.dialogue.huh2", new Object[0]));
              a(c.GIRLS_BIA_HUH[0]);
              break;
            case 32:
              a(I18n.func_135052_a("bia.dialogue.thankyou", new Object[0]));
              a(c.GIRLS_BIA_GIGGLE[1]);
              break;
            case 33:
              r();
              break;
            case 34:
              a("come here big boy~");
              a(c.GIRLS_BIA_BREATH, new int[0]);
              break;
            case 35:
              b(fp.SITDOWNIDLE);
              break;
            case 36:
              try {
                a(c.a(c.MISC_SLIDE));
                if (n())
                  ds.a(0.005D); 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              break;
            case 37:
              a(c.MISC_POUNDING, new int[0]);
              break;
            case 38:
              try {
              
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              try {
                a(func_70681_au().nextBoolean() ? c.GIRLS_BIA_AHH : c.GIRLS_BIA_MMM, new int[0]);
                if (n())
                  ds.a(0.04D); 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              break;
            case 39:
              try {
                if (!n())
                  break; 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              try {
                if (d3.d)
                  b(fp.PRONE_DOGGY_HARD); 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              break;
            case 40:
              try {
                if (!n())
                  break; 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              try {
                if (!d3.d)
                  break; 
              } catch (NullPointerException nullPointerException) {
                throw a(null);
              } 
              N();
              break;
            case 41:
              a(c.MISC_INSERTS, 6.0F);
              break;
            case 42:
              a(c.GIRLS_BIA_MMM[6]);
              break;
            case 43:
              a(c.GIRLS_BIA_MMM[7]);
              break;
          } 
        } catch (NullPointerException nullPointerException) {
          throw a(null);
        } 
      };
    this.C.registerSoundListener(iSoundListener);
    paramAnimationData.addAnimationController(this.C);
    paramAnimationData.addAnimationController(this.E);
    paramAnimationData.addAnimationController(this.s);
  }
  
  private static NullPointerException a(NullPointerException paramNullPointerException) {
    return paramNullPointerException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\e0.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */