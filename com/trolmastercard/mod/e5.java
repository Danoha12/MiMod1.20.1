package com.trolmastercard.sexmod;

import java.util.UUID;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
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

public class e5 extends ei {
  static final double au = 4.0D;
  
  static final double at = 4.0D;
  
  public float aq = 0.0F;
  
  EntityPlayer as = null;
  
  boolean ap = false;
  
  int ar = 1;
  
  int av = 1;
  
  protected e5(World paramWorld) {
    super(paramWorld);
  }
  
  public e5(World paramWorld, UUID paramUUID) {
    super(paramWorld, paramUUID);
  }
  
  public float i() {
    return 1.9F + this.aq;
  }
  
  public float func_70047_e() {
    return 1.63F;
  }
  
  public boolean v() {
    return false;
  }
  
  public at a(int paramInt) {
    return new f1();
  }
  
  public String c(int paramInt) {
    return "textures/entity/allie/hand.png";
  }
  
  public void b(String paramString, UUID paramUUID) {
    try {
      if ("action.names.deepthroat".equals(paramString)) {
        b(fp.DEEPTHROAT_START);
        a(ah(), fp.DEEPTHROAT_START);
        b(paramUUID);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("Reverse cowgirl".equals(paramString)) {
        b(fp.REVERSE_COWGIRL_START);
        a(0, fp.REVERSE_COWGIRL_START);
        b(paramUUID);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public boolean b(EntityPlayer paramEntityPlayer) {
    a(paramEntityPlayer, this, new String[] { "action.names.deepthroat", "Reverse cowgirl" }, false);
    return true;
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
    super.b(paramfp);
  }
  
  public boolean F() {
    try {
      switch (a.a[y().ordinal()]) {
        case 1:
        case 2:
        case 3:
        case 4:
        case 5:
        case 6:
          return true;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return false;
  }
  
  public void func_70619_bc() {
    try {
      super.func_70619_bc();
      if (m() == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(m());
    try {
      if (entityPlayer != null)
        try {
          if (this.as == null)
            c(true); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.as = entityPlayer;
  }
  
  public void func_70071_h_() {
    try {
      super.func_70071_h_();
      if (this.field_70170_p.field_72995_K)
        a(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  void a() {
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
  
  public void B() {
    c(true);
  }
  
  public void y() {
    c(false);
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
            case 1463928904:
              if (str.equals("deepthroat_prepareMSG1"))
                b = 1; 
              break;
            case 1463928905:
              if (str.equals("deepthroat_prepareMSG2"))
                b = 2; 
              break;
            case 1319834923:
              if (str.equals("blackscreen"))
                b = 3; 
              break;
            case 1463688954:
              if (str.equals("deepthroat_prepareDone"))
                b = 4; 
              break;
            case -941330661:
              if (str.equals("deepthroat_fastMSG1"))
                b = 5; 
              break;
            case -941570611:
              if (str.equals("deepthroat_fastDone"))
                b = 6; 
              break;
            case -1201737451:
              if (str.equals("deepthroat_startDone"))
                b = 7; 
              break;
            case 1301227072:
              if (str.equals("deepthroat_slowMSG1"))
                b = 8; 
              break;
            case -1295707140:
              if (str.equals("deepthroat_cumMSG1"))
                b = 9; 
              break;
            case -584662331:
              if (str.equals("cowgirl_cumDone"))
                b = 10; 
              break;
            case -1295947090:
              if (str.equals("deepthroat_cumDone"))
                b = 11; 
              break;
            case 713758766:
              if (str.equals("deepthroat_normal_prepareMSG1"))
                b = 12; 
              break;
            case -1246024133:
              if (str.equals("giggle"))
                b = 13; 
              break;
            case 809204182:
              if (str.equals("pounding"))
                b = 14; 
              break;
            case 3357007:
              if (str.equals("moan"))
                b = 15; 
              break;
            case 108237:
              if (str.equals("mmm"))
                b = 16; 
              break;
            case 109526449:
              if (str.equals("slide"))
                b = 17; 
              break;
            case -1083986192:
              if (str.equals("slowMoan"))
                b = 18; 
              break;
            case -788491030:
              if (str.equals("cowgirlSlowDone"))
                b = 19; 
              break;
            case 968423371:
              if (str.equals("fastMoan"))
                b = 20; 
              break;
            case -1173633360:
              if (str.equals("fastSwitch"))
                b = 21; 
              break;
            case 1534823792:
              if (str.equals("openSexUi"))
                b = 22; 
              break;
            case 98875:
              if (str.equals("cum"))
                b = 23; 
              break;
            case 1019998507:
              if (str.equals("aftermoan"))
                b = 24; 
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
              try {
                if (++this.S == 3)
                  this.S = 0; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 1:
              a(I18n.func_135052_a("allie.dialogue.hihi", new Object[0]));
              a(c.MISC_PLOB[0]);
              break;
            case 2:
              a(I18n.func_135052_a("allie.dialogue.boys", new Object[0]));
              a(c.MISC_PLOB[0]);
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
                b(fp.DEEPTHROAT_START);
                if (n()) {
                  ge.b.sendToServer(new dc(f(), ae(), false, true));
                  this.r = this.field_70177_z + 180.0F;
                  a(0.0D, 0.0D, 1.350000023841858D, 0.0F, 30.0F);
                  ds.b();
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 5:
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
            case 6:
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
            case 7:
              b(fp.DEEPTHROAT_SLOW);
              break;
            case 8:
              try {
                a(c.a(c.GIRLS_ALLIE_LIPSOUND));
                if (n()) {
                  ds.d();
                  ds.a(0.019999999552965164D);
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 9:
              a(c.a(c.GIRLS_ALLIE_LIPSOUND));
              a(c.a(c.MISC_CUMINFLATION), 1.5F);
              break;
            case 10:
            case 11:
              try {
                if (n())
                  r(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 12:
              a(I18n.func_135052_a("allie.dialogue.alright", new Object[0]));
              a(c.a(c.MISC_PLOB));
              break;
            case 13:
              a(c.GIRLS_ALLIE_GIGGLE);
              break;
            case 14:
              a(c.MISC_POUNDING);
              break;
            case 15:
              a(c.GIRLS_ALLIE_MOAN);
              break;
            case 16:
              a(c.a(c.GIRLS_ALLIE_MMM));
              break;
            case 17:
              a(c.MISC_SLIDE, new int[] { 0, 1, 4, 6 });
              break;
            case 18:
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
            case 19:
              i = this.ar;
              try {
                do {
                  this.ar = func_70681_au().nextInt(3) + 1;
                } while (this.ar == i);
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 20:
              try {
                if (n())
                  ds.a(0.03999999910593033D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (!this.ap) {
                  a(c.a(c.GIRLS_ALLIE_MOAN));
                  this.ap = true;
                  break;
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              this.ap = false;
              break;
            case 21:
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
              i = this.av;
              try {
                do {
                  this.av = func_70681_au().nextInt(3) + 1;
                } while (this.av == i);
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 22:
              try {
                if (n())
                  ds.d(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 23:
              a(c.MISC_INSERTS, 6.0F);
              break;
            case 24:
              a(c.GIRLS_ALLIE_AFTERSESSIONMOAN);
              break;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      };
    this.C.registerSoundListener(iSoundListener);
    paramAnimationData.addAnimationController(this.C);
    paramAnimationData.addAnimationController(this.E);
  }
  
  protected <E extends software.bernie.geckolib3.core.IAnimatable> PlayState a(AnimationEvent<E> paramAnimationEvent) {
    try {
      if (this.field_70170_p instanceof gj)
        return PlayState.STOP; 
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
      double d;
      switch (b) {
        case 0:
          try {
            if (y() == fp.NULL) {
              try {
                if ((y()).autoBlink) {
                  a("animation.bia.blink", true, paramAnimationEvent);
                  break;
                } 
                a("animation.allie.null", true, paramAnimationEvent);
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          a("animation.allie.null", true, paramAnimationEvent);
        case 1:
          d = 4.0D * (Math.abs(this.field_70165_t - this.field_70142_S) + Math.abs(this.field_70163_u - this.field_70137_T) + Math.abs(this.field_70161_v - this.field_70136_U));
          d = Math.min(1.0D + d, 4.0D);
          this.E.setAnimationSpeed(d);
          a("animation.allie.tail", true, paramAnimationEvent);
          break;
        case 2:
          try {
            switch (a.a[y().ordinal()]) {
              case 7:
                a("animation.allie.null", true, paramAnimationEvent);
                break;
              case 8:
                a("animation.allie.summon", false, paramAnimationEvent);
                break;
              case 9:
                a("animation.allie.summon_normal", false, paramAnimationEvent);
                break;
              case 10:
                a("animation.allie.summon_normal_wait", true, paramAnimationEvent);
                break;
              case 11:
                a("animation.allie.summon_wait", true, paramAnimationEvent);
                break;
              case 5:
                a("animation.allie.deepthroat_prepare", false, paramAnimationEvent);
                break;
              case 1:
                a("animation.allie.deepthroat_normal_prepare", false, paramAnimationEvent);
                break;
              case 2:
                a("animation.allie.deepthroat_start", false, paramAnimationEvent);
                break;
              case 6:
                a("animation.allie.deepthroat_slow", true, paramAnimationEvent);
                break;
              case 4:
                a("animation.allie.deepthroat_fast", true, paramAnimationEvent);
                break;
              case 3:
                a("animation.allie.deepthroat_cum", false, paramAnimationEvent);
                break;
              case 12:
                a("animation.allie.rich", false, paramAnimationEvent);
                break;
              case 13:
                a("animation.allie.rich_normal", false, paramAnimationEvent);
                break;
              case 14:
                a("animation.allie.summon_sand", false, paramAnimationEvent);
                break;
              case 15:
                a("animation.allie.attack" + this.S, false, paramAnimationEvent);
                break;
              case 16:
                a("animation.allie.bowcharge", false, paramAnimationEvent);
                break;
              case 17:
                a("animation.allie.reverse_cowgirl_start", true, paramAnimationEvent);
                break;
              case 18:
                a("animation.allie.reverse_cowgirl_slow" + this.ar, true, paramAnimationEvent);
                break;
              case 19:
                a("animation.allie.reverse_cowgirl_fastc" + this.av, true, paramAnimationEvent);
                break;
              case 20:
                a("animation.allie.reverse_cowgirl_fasts", true, paramAnimationEvent);
                break;
              case 21:
                a("animation.allie.reverse_cowgirl_cum", true, paramAnimationEvent);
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
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\e5.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */