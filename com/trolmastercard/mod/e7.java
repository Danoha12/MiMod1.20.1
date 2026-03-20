package com.trolmastercard.sexmod;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.SoundEvent;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.SoundKeyframeEvent;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;
import software.bernie.geckolib3.resource.GeckoLibCache;
import software.bernie.geckolib3.util.MatrixStack;

public class e7 extends ew implements dr {
  public static final EyeAndKoboldColor aw = EyeAndKoboldColor.PURPLE;
  
  public static final DataParameter<Float> aA = EntityDataManager.func_187226_a(e7.class, DataSerializers.field_187193_c).func_187156_b().func_187161_a(122);
  
  boolean aB = false;
  
  boolean az = true;
  
  boolean ay = false;
  
  int ax = 0;
  
  protected e7(World paramWorld) {
    super(paramWorld);
  }
  
  public e7(World paramWorld, UUID paramUUID) {
    super(paramWorld, paramUUID);
  }
  
  protected void func_70088_a() {
    super.func_70088_a();
    EyeAndKoboldColor eyeAndKoboldColor = EyeAndKoboldColor.values()[func_70681_au().nextInt((EyeAndKoboldColor.values()).length)];
    this.m.func_187214_a(au, new BlockPos(eyeAndKoboldColor.getMainColor()));
    this.m.func_187214_a(as, aw.name());
    this.m.func_187214_a(aA, Float.valueOf(0.0F));
  }
  
  public AxisAlignedBB a(EntityPlayer paramEntityPlayer) {
    float f1 = 0.6F;
    float f2 = 0.9F;
    float f3 = f1 / 2.0F;
    return new AxisAlignedBB(paramEntityPlayer.field_70165_t - f3, paramEntityPlayer.field_70163_u, paramEntityPlayer.field_70161_v - f3, paramEntityPlayer.field_70165_t + f3, paramEntityPlayer.field_70163_u + f2, paramEntityPlayer.field_70161_v + f3);
  }
  
  public void a(List<Integer> paramList) {
    StringBuilder stringBuilder = new StringBuilder();
    for (byte b = 0; b < paramList.size(); b++) {
      int i = ((Integer)paramList.get(b)).intValue();
      try {
        switch (b) {
          case 0:
            this.m.func_187227_b(aA, Float.valueOf(i / 100.0F * 0.25F));
            break;
          case 1:
            this.m.func_187227_b(as, EyeAndKoboldColor.values()[i].toString());
            break;
          case 2:
            this.m.func_187227_b(au, new BlockPos(EyeAndKoboldColor.values()[i].getMainColor()));
            break;
          default:
            e4.c(stringBuilder, i);
            break;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    } 
    try {
      this.m.func_187227_b(at, stringBuilder.toString());
      if (this.field_70170_p.field_72995_K)
        de.e(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public ArrayList<Integer> L() {
    ArrayList<Integer> arrayList = new ArrayList();
    arrayList.add(Integer.valueOf(Math.round(((Float)this.m.func_187225_a(aA)).floatValue() * 100.0F / 0.25F)));
    arrayList.add(Integer.valueOf(EyeAndKoboldColor.indexOf(EyeAndKoboldColor.safeValueOf((String)this.m.func_187225_a(as)))));
    arrayList.add(Integer.valueOf(EyeAndKoboldColor.indexOf(EyeAndKoboldColor.safeValueOf((Vec3i)this.m.func_187225_a(au)))));
    return arrayList;
  }
  
  protected String a(StringBuilder paramStringBuilder) {
    e4.b(paramStringBuilder, 8);
    e4.b(paramStringBuilder, 3);
    e4.b(paramStringBuilder);
    e4.b(paramStringBuilder);
    e4.a(paramStringBuilder, 2);
    e4.a(paramStringBuilder, 2);
    e4.a(paramStringBuilder, 1);
    e4.a(paramStringBuilder, 1);
    return paramStringBuilder.toString();
  }
  
  public ArrayList<Integer> D() {
    return new b();
  }
  
  protected void a() {
    de.e();
    dj.c();
  }
  
  public float i() {
    float f = 0.25F - ((Float)this.m.func_187225_a(aA)).floatValue();
    return 1.4F - f;
  }
  
  public void b(String paramString, UUID paramUUID) {
    try {
      if ("anal".equals(paramString)) {
        b(paramUUID);
        b(fp.KOBOLD_ANAL_START);
        a(ah(), fp.KOBOLD_ANAL_START);
        f(0);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("oral".equals(paramString)) {
        b(paramUUID);
        b(fp.STARTBLOWJOB);
        a(ah(), fp.STARTBLOWJOB);
        f(0);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("mating".equals(paramString)) {
        b(paramUUID);
        b(fp.MATING_PRESS_START);
        a(ah(), fp.MATING_PRESS_START);
        f(0);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  public boolean b(EntityPlayer paramEntityPlayer) {
    Minecraft.func_71410_x().func_147108_a(new m(this, paramEntityPlayer, new String[] { "anal", "oral", "mating" }, null, false));
    return true;
  }
  
  public boolean a() {
    Block block = this.field_70170_p.func_180495_p(func_180425_c().func_177982_a(0, 1, 0)).func_177230_c();
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return !block.func_176205_b((IBlockAccess)this.field_70170_p, func_180425_c().func_177982_a(0, 1, 0));
  }
  
  protected MatrixStack a(MatrixStack paramMatrixStack) {
    float f = 0.25F - ((Float)this.m.func_187225_a(aA)).floatValue();
    paramMatrixStack.scale(1.0F - f, 1.0F - f, 1.0F - f);
    return paramMatrixStack;
  }
  
  protected float a(float paramFloat) {
    float f = 1.0F - 0.25F - ((Float)this.m.func_187225_a(aA)).floatValue();
    return paramFloat * f;
  }
  
  public at a(int paramInt) {
    return new fv();
  }
  
  public String c(int paramInt) {
    return "textures/entity/kobold/hand.png";
  }
  
  public Vec3i b(int paramInt) {
    try {
      return EyeAndKoboldColor.valueOf((String)this.m.func_187225_a(as)).getMainColor();
    } catch (Exception exception) {
      exception.printStackTrace();
      return super.b(paramInt);
    } 
  }
  
  @Nullable
  protected fp c(fp paramfp) {
    try {
      if (paramfp == fp.SUCKBLOWJOB_BLINK)
        return fp.THRUSTBLOWJOB; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.KOBOLD_ANAL_SLOW)
        return fp.KOBOLD_ANAL_FAST; 
    } catch (RuntimeException runtimeException) {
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
      if (paramfp != fp.KOBOLD_ANAL_SLOW) {
        try {
          if (paramfp == fp.KOBOLD_ANAL_FAST)
            return fp.KOBOLD_ANAL_CUM; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } else {
        return fp.KOBOLD_ANAL_CUM;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramfp != fp.MATING_PRESS_HARD)
        try {
          return (paramfp != fp.MATING_PRESS_SOFT) ? null : fp.MATING_PRESS_CUM;
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return fp.MATING_PRESS_CUM;
  }
  
  public void b(fp paramfp) {
    fp fp1 = y();
    try {
      if (fp1 == fp.MATING_PRESS_CUM)
        try {
          if (paramfp != fp.MATING_PRESS_SOFT) {
            try {
              if (paramfp == fp.MATING_PRESS_HARD)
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
      if (fp1 == fp.KOBOLD_ANAL_CUM)
        try {
          if (paramfp != fp.KOBOLD_ANAL_SLOW) {
            try {
              if (paramfp == fp.KOBOLD_ANAL_FAST)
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
      if (fp1 == fp.CUMBLOWJOB)
        try {
          if (paramfp != fp.SUCKBLOWJOB) {
            try {
              if (paramfp == fp.THRUSTBLOWJOB)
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
  
  protected <E extends software.bernie.geckolib3.core.IAnimatable> PlayState a(AnimationEvent<E> paramAnimationEvent) {
    try {
      if (this.field_70170_p instanceof gj)
        return PlayState.STOP; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f = 0.25F - ((Float)func_184212_Q().func_187225_a(ff.aE)).floatValue();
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
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      switch (b) {
        case 0:
          try {
            if (y() == fp.NULL) {
              try {
                if ((y()).autoBlink) {
                  a("animation.kobold.blink", true, paramAnimationEvent);
                  break;
                } 
                a("animation.kobold.null", true, paramAnimationEvent);
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          a("animation.kobold.null", true, paramAnimationEvent);
        case 1:
          try {
            if (y() != fp.NULL) {
              a("animation.kobold.null", true, paramAnimationEvent);
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          try {
            if (this.ak) {
              a("animation.kobold.sit", true, paramAnimationEvent);
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          try {
            if (this.E.getCurrentAnimation() != null)
              try {
                if ((this.E.getCurrentAnimation()).animationName.contains("fly"))
                  try {
                    if (this.af) {
                      try {
                      
                      } catch (RuntimeException runtimeException) {
                        throw a(null);
                      } 
                      this.aB = !this.aB;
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
            if (!this.af) {
              try {
              
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              a("animation.kobold.fly" + (this.aB ? "2" : ""), true, paramAnimationEvent);
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          try {
            if (Math.abs(this.ao.x) + Math.abs(this.ao.y) > 0.0F) {
              try {
                if (this.aj) {
                  this.E.setAnimationSpeed(1.2000000476837158D);
                  a("animation.kobold.run", true, paramAnimationEvent);
                  break;
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (this.ao.y >= -0.1F) {
                  this.E.setAnimationSpeed(2.0D);
                  a("animation.kobold.walk", true, paramAnimationEvent);
                  break;
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              this.E.setAnimationSpeed(1.75D);
              a("animation.kobold.backwards_walk", true, paramAnimationEvent);
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          a("animation.kobold.idle", true, paramAnimationEvent);
          break;
        case 2:
          try {
            String str1;
            String str2;
            switch (a.a[y().ordinal()]) {
              case 1:
                a("animation.kobold.null", true, paramAnimationEvent);
                break;
              case 2:
                a("animation.kobold.strip", false, paramAnimationEvent);
                break;
              case 3:
                a("animation.kobold.attack" + this.S, false, paramAnimationEvent);
                break;
              case 4:
                a("animation.kobold.bowcharge", false, paramAnimationEvent);
                break;
              case 5:
                a("animation.kobold.sit", true, paramAnimationEvent);
                break;
              case 6:
                a("animation.kobold.fall_tree", true, paramAnimationEvent);
                break;
              case 7:
                a("animation.kobold.paymentBackpack", true, paramAnimationEvent);
                break;
              case 8:
                a("animation.kobold.blowjobStart", false, paramAnimationEvent);
                break;
              case 9:
                try {
                
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                str1 = this.az ? "R" : "L";
                try {
                
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                str2 = this.ay ? "Switch" : "";
                a("animation.kobold.blowjobSlow" + str1 + str2, true, paramAnimationEvent);
                break;
              case 10:
                a("animation.kobold.blowjobFast", true, paramAnimationEvent);
                break;
              case 11:
                a("animation.kobold.blowjobCum", false, paramAnimationEvent);
                break;
              case 12:
                a("animation.kobold.analStart", false, paramAnimationEvent);
                break;
              case 13:
                a("animation.kobold.analSoft", true, paramAnimationEvent);
                break;
              case 14:
                a("animation.kobold.analHard", true, paramAnimationEvent);
                break;
              case 15:
                a("animation.kobold.analCum", true, paramAnimationEvent);
                break;
              case 16:
                a("animation.kobold.sleep", true, paramAnimationEvent);
                break;
              case 17:
                a("animation.kobold.mating_press_start", false, paramAnimationEvent);
                break;
              case 18:
                a("animation.kobold.mating_press_soft", true, paramAnimationEvent);
                break;
              case 19:
                a("animation.kobold.mating_press_hard", true, paramAnimationEvent);
                break;
              case 20:
                a("animation.kobold.mating_press_cum", true, paramAnimationEvent);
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
  
  void b(SoundEvent paramSoundEvent) {
    b(paramSoundEvent, 1.0F);
  }
  
  void b(SoundEvent[] paramArrayOfSoundEvent) {
    b(paramArrayOfSoundEvent, 1.0F);
  }
  
  void b(SoundEvent[] paramArrayOfSoundEvent, float paramFloat) {
    b(paramArrayOfSoundEvent[func_70681_au().nextInt(paramArrayOfSoundEvent.length)], paramFloat);
  }
  
  void b(SoundEvent paramSoundEvent, float paramFloat) {
    float f1 = 0.25F - ((Float)this.m.func_187225_a(aA)).floatValue();
    double d = (f1 / 0.25F);
    float f2 = (float)b6.b(0.8999999761581421D, 1.100000023841858D, d);
    a(paramSoundEvent, paramFloat, f2);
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
            case 1178966372:
              if (str.equals("mating_press_cumDone"))
                b = 43; 
              break;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        try {
          EntityPlayerSP entityPlayerSP;
          Vec3d vec3d1;
          int i;
          Vec3d vec3d2;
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
              a(ae(), "I'd like to use ur services owo");
              a(c.MISC_PLOB);
              break;
            case 2:
              a(c.MISC_PLOB);
              break;
            case 3:
              try {
                if (n())
                  fh.b(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 4:
              try {
                if (n())
                  U(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 5:
              try {
                if (!n())
                  break; 
              } catch (RuntimeException runtimeException) {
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
              } catch (RuntimeException runtimeException) {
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
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              ds.a(0.019999999552965164D);
              break;
            case 8:
              a(c.MISC_TOUCH);
              break;
            case 9:
              try {
                b(fp.SUCKBLOWJOB_BLINK);
                this.ay = false;
                this.az = true;
                if (n())
                  ds.d(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 10:
              this.ay = func_70681_au().nextBoolean();
              this.C.clearAnimationCache();
              break;
            case 11:
              try {
                this.ay = false;
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              this.az = !this.az;
              this.C.clearAnimationCache();
              break;
            case 12:
              try {
                if (!n())
                  break; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (!d3.d)
                  b(fp.SUCKBLOWJOB_BLINK); 
              } catch (RuntimeException runtimeException) {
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
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 17:
              try {
                b(fp.KOBOLD_ANAL_SLOW);
                if (n())
                  ds.d(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 18:
              try {
                if (!n())
                  break; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
              vec3d1 = ck.a(new Vec3d(0.0D, 0.5625D - entityPlayerSP.func_70047_e(), 0.5625D), I().floatValue() + 180.0F);
              ge.b.sendToServer(new a8(ae().toString(), o().func_178787_e(vec3d1), I().floatValue(), 0.0F));
              break;
            case 19:
              a(c.MISC_POUNDING);
              break;
            case 20:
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
              try {
                if (y() == fp.KOBOLD_ANAL_FAST) {
                  N();
                  break;
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              b(fp.KOBOLD_ANAL_FAST);
              break;
            case 21:
              try {
                if (y() == fp.KOBOLD_ANAL_FAST)
                  b(fp.KOBOLD_ANAL_SLOW); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 22:
              try {
                if (n())
                  ds.a(0.03999999910593033D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 23:
              try {
                if (n())
                  ds.a(0.019999999552965164D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 24:
              a(c.MISC_SMALLINSERTS, 2.0F);
              break;
            case 25:
              b(c.GIRLS_KOBOLD_GIGGLE);
              break;
            case 26:
              b(c.GIRLS_KOBOLD_MOAN);
              break;
            case 27:
              try {
                this.ax--;
                if (this.ax <= 0) {
                  this.ax = 3;
                  b(c.GIRLS_KOBOLD_MOAN);
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 28:
              try {
                this.ax--;
                if (this.ax <= 0) {
                  this.ax = 4;
                  b(c.GIRLS_KOBOLD_MOAN);
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 29:
              b(c.GIRLS_KOBOLD_ORGASM);
              break;
            case 30:
              b(c.GIRLS_KOBOLD_LIGHTBREATHING, 0.5F);
              break;
            case 31:
              b(c.GIRLS_KOBOLD_HAA, 0.7F);
              break;
            case 32:
              b(c.GIRLS_KOBOLD_INTERESTED);
              break;
            case 33:
              b(c.GIRLS_KOBOLD_YEP);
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
              } catch (RuntimeException runtimeException) {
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
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
            case 38:
              try {
                if (n())
                  b(fp.MATING_PRESS_SOFT); 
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
                if (n())
                  try {
                    if (d3.d)
                      b(fp.MATING_PRESS_HARD); 
                  } catch (RuntimeException runtimeException) {
                    throw a(null);
                  }  
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 40:
              try {
                if (n())
                  ds.a(0.03999999910593033D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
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
            case 41:
              try {
                if (!n())
                  break; 
              } catch (RuntimeException runtimeException) {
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
              try {
                if (n())
                  r(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      };
    this.E.transitionLengthTicks = 3.0D;
    this.C.registerSoundListener(iSoundListener);
    paramAnimationData.addAnimationController(this.C);
    paramAnimationData.addAnimationController(this.E);
    paramAnimationData.addAnimationController(this.s);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
  
  class b extends ArrayList<Integer> {
    b() {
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


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\e7.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */