package com.trolmastercard.sexmod;

import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.controller.AnimationController;
import software.bernie.geckolib3.core.event.SoundKeyframeEvent;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

public class e9 extends ei {
  protected e9(World paramWorld) {
    super(paramWorld);
  }
  
  public e9(World paramWorld, UUID paramUUID) {
    super(paramWorld, paramUUID);
  }
  
  public void B() {
    c(true);
  }
  
  public void y() {
    c(false);
  }
  
  public float i() {
    return 1.4F;
  }
  
  public float func_70047_e() {
    return 1.3F;
  }
  
  public at a(int paramInt) {
    return new a7();
  }
  
  public String c(int paramInt) {
    return "textures/entity/bee/hand.png";
  }
  
  public void b(String paramString, UUID paramUUID) {
    a(0, fp.CITIZEN_START);
    f(0);
    b(fp.CITIZEN_START);
    b(paramUUID);
    EntityPlayer entityPlayer = this.field_70170_p.func_152378_a(paramUUID);
    try {
      if (entityPlayer == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Vec3d vec3d = a(-0.2D);
    entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
  }
  
  public boolean b(EntityPlayer paramEntityPlayer) {
    a(paramEntityPlayer, this, new String[] { "action.names.sex" }, false);
    return true;
  }
  
  public void b(fp paramfp) {
    try {
      if (y() == fp.CITIZEN_CUM)
        try {
          if (paramfp != fp.CITIZEN_FAST) {
            try {
              if (paramfp == fp.COWGIRLSLOW)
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
  
  public void func_70071_h_() {
    super.func_70071_h_();
  }
  
  public boolean v() {
    return false;
  }
  
  protected fp c(fp paramfp) {
    try {
      if (paramfp == fp.CITIZEN_SLOW)
        return fp.CITIZEN_FAST; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return null;
  }
  
  protected fp a(fp paramfp) {
    try {
      if (paramfp != fp.CITIZEN_FAST)
        try {
          return (paramfp != fp.CITIZEN_SLOW) ? null : fp.CITIZEN_CUM;
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return fp.CITIZEN_CUM;
  }
  
  public void g() {
    super.g();
    f(1);
  }
  
  protected <E extends software.bernie.geckolib3.core.IAnimatable> PlayState a(AnimationEvent<E> paramAnimationEvent) {
    String str = paramAnimationEvent.getController().getName();
    byte b = -1;
    try {
      switch (str.hashCode()) {
        case -103677777:
          if (str.equals("movement"))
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
              a("animation.bee.null", true, paramAnimationEvent);
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          a("animation.bee.idle", true, paramAnimationEvent);
          break;
        case 1:
          try {
            switch (a.a[y().ordinal()]) {
              case 1:
                a("animation.bee.null", false, paramAnimationEvent);
                break;
              case 2:
                a("animation.bee.sex_start", false, paramAnimationEvent);
                break;
              case 3:
                a("animation.bee.sex_slow", true, paramAnimationEvent);
                break;
              case 4:
                a("animation.bee.sex_fast", true, paramAnimationEvent);
                break;
              case 5:
                a("animation.bee.sex_cum", false, paramAnimationEvent);
                break;
              case 6:
                a("animation.bee.throw_pearl", true, paramAnimationEvent);
                break;
              case 7:
                a("animation.bee.attack" + this.S, false, paramAnimationEvent);
                break;
              case 8:
                a("animation.bee.bowcharge", false, paramAnimationEvent);
                break;
              case 9:
                a("animation.bee.ride", true, paramAnimationEvent);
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
            case 106540102:
              if (str.equals("pearl"))
                b = 1; 
              break;
            case 307064358:
              if (str.equals("resetCumPercentage"))
                b = 2; 
              break;
            case -191720699:
              if (str.equals("sex_fastMSG1"))
                b = 3; 
              break;
            case 561574841:
              if (str.equals("sex_startMSG1"))
                b = 4; 
              break;
            case -1643193842:
              if (str.equals("sex_fastReady"))
                b = 5; 
              break;
            case -191960649:
              if (str.equals("sex_fastDone"))
                b = 6; 
              break;
            case 561334891:
              if (str.equals("sex_startDone"))
                b = 7; 
              break;
            case -1825715502:
              if (str.equals("sex_cumMSG1"))
                b = 8; 
              break;
            case 1319834923:
              if (str.equals("blackscreen"))
                b = 9; 
              break;
            case -1825955452:
              if (str.equals("sex_cumDone"))
                b = 10; 
              break;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        try {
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
              try {
                if (e())
                  try {
                    if (y() == fp.THROW_PEARL)
                      ge.b.sendToServer(new gg(f())); 
                  } catch (RuntimeException runtimeException) {
                    throw a(null);
                  }  
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 2:
              try {
                if (n())
                  ds.b(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 3:
              try {
                a(c.a(c.MISC_POUNDING));
                if (n())
                  ds.a(0.03999999910593033D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 4:
              try {
                a(c.a(c.MISC_POUNDING));
                if (n())
                  ds.a(0.019999999552965164D); 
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
              try {
                if (d3.d)
                  N(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 6:
              try {
                if (!n())
                  break; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (d3.d)
                  break; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
            case 7:
              try {
                b(fp.CITIZEN_SLOW);
                if (n())
                  ds.d(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 8:
              a(c.a(c.MISC_CUMINFLATION), 2.0F);
              a(c.a(c.MISC_POUNDING));
              break;
            case 9:
              try {
                if (n())
                  fh.b(); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            case 10:
              try {
                if (n()) {
                  ds.b();
                  r();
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
    paramAnimationData.addAnimationController(this.C);
    paramAnimationData.addAnimationController(this.E);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\e9.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */