package com.trolmastercard.sexmod;

import java.util.Random;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MovementInput;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import software.bernie.geckolib3.core.PlayState;
import software.bernie.geckolib3.core.event.SoundKeyframeEvent;
import software.bernie.geckolib3.core.event.predicate.AnimationEvent;
import software.bernie.geckolib3.core.manager.AnimationData;

public class er extends ei implements b7 {
  boolean ap = false;
  
  int ar = 0;
  
  boolean as = false;
  
  boolean aq = false;
  
  public er(World paramWorld) {
    super(paramWorld);
  }
  
  public er(World paramWorld, UUID paramUUID) {
    super(paramWorld, paramUUID);
  }
  
  public at a(int paramInt) {
    return new a5();
  }
  
  public String c(int paramInt) {
    return "textures/entity/galath/hand.png";
  }
  
  @Nullable
  protected fp c(fp paramfp) {
    return null;
  }
  
  protected fp a(fp paramfp) {
    try {
      if (paramfp != fp.CORRUPT_FAST)
        try {
          if (paramfp != fp.CORRUPT_SLOW) {
            try {
              if (paramfp == fp.RAPE_ON_GOING)
                return fp.RAPE_CUM; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            return null;
          } 
          return fp.CORRUPT_CUM;
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return fp.CORRUPT_CUM;
  }
  
  public float i() {
    return 2.3F;
  }
  
  public void b(String paramString, UUID paramUUID) {
    try {
      if ("cowgirl".equals(paramString)) {
        b(paramUUID);
        b(fp.RAPE_INTRO);
        a(ah(), fp.RAPE_INTRO);
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("mating press".equals(paramString)) {
        b(paramUUID);
        b(fp.CORRUPT_SLOW);
        a(ah(), fp.CORRUPT_SLOW);
        a();
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public void b(fp paramfp) {
    fp fp1 = y();
    try {
      if (fp1 == fp.CORRUPT_CUM)
        try {
          if (paramfp != fp.CORRUPT_FAST) {
            try {
              if (paramfp == fp.CORRUPT_SLOW)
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
      if (fp1 == fp.RAPE_CUM)
        try {
          if (paramfp == fp.RAPE_ON_GOING)
            return; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (fp1 == fp.RAPE_CUM)
        try {
          if (paramfp == fp.RAPE_CUM_IDLE)
            return; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramfp == fp.CORRUPT_SLOW)
        this.as = false; 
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
    Vec3d vec3d = ck.a(new Vec3d(0.5D, (0.5F - entityPlayer.func_70047_e()), 0.4000000059604645D), I().floatValue()).func_178787_e(o());
    entityPlayer.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
  }
  
  public boolean b() {
    return false;
  }
  
  public boolean b(EntityPlayer paramEntityPlayer) {
    a(paramEntityPlayer, this, new String[] { "cowgirl", "mating press", "ride" }, false);
    return true;
  }
  
  public boolean v() {
    return false;
  }
  
  public boolean A() {
    return false;
  }
  
  public f2 d() {
    return new f2(0.0D, 0.0D, 0.0D, 0.0D);
  }
  
  public boolean c() {
    try {
      if (ah() != 0) {
        try {
          if (this.ap);
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return false;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public boolean a() {
    try {
      switch (a.a[y().ordinal()]) {
        case 1:
        case 2:
        case 3:
        case 4:
          return false;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return true;
  }
  
  public void B() {
    c(true);
  }
  
  public void func_70071_h_() {
    try {
      super.func_70071_h_();
      b();
      if (this.field_70170_p.field_72995_K)
        d(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  void d() {
    try {
      if (!n())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (y() != fp.RAPE_INTRO)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ds.a(false);
  }
  
  void b() {
    try {
      switch (a.a[y().ordinal()]) {
        case 1:
        case 2:
        case 3:
        case 5:
        case 6:
        case 7:
        case 8:
        case 9:
          this.ap = true;
          return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.ap = false;
  }
  
  boolean g() {
    EntityPlayer entityPlayer = k();
    try {
      if (entityPlayer == null)
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (this.field_70170_p.func_180495_p(entityPlayer.func_180425_c().func_177984_a().func_177984_a()).func_177230_c() != Blocks.field_150350_a);
  }
  
  protected <E extends software.bernie.geckolib3.core.IAnimatable> PlayState a(AnimationEvent<E> paramAnimationEvent) {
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
                  a("animation.galath.blink", true, paramAnimationEvent);
                  break;
                } 
                a("animation.galath.null", true, paramAnimationEvent);
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          a("animation.galath.null", true, paramAnimationEvent);
        case 1:
          try {
            this.E.setAnimationSpeed(1.0D);
            if (y() != fp.NULL) {
              a("animation.galath.null", true, paramAnimationEvent);
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          try {
            if (this.ak) {
              a("animation.galath.sit", true, paramAnimationEvent);
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          try {
            if (!this.af) {
              a("animation.galath.controlled_flight", true, paramAnimationEvent);
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          try {
            if (Math.abs(this.ao.x) + Math.abs(this.ao.y) == 0.0F) {
              try {
              
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              a(g() ? "animation.galath.crouchidle" : "animation.galath.idle", true, paramAnimationEvent);
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          try {
            if (this.aj) {
              try {
                this.E.setAnimationSpeed(1.5D);
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              a(g() ? "animation.galath.crouchwalk" : "animation.galath.run", true, paramAnimationEvent);
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          try {
            if (this.ao.y >= -0.1F) {
              try {
                this.E.setAnimationSpeed(2.0D);
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              a(g() ? "animation.galath.crouchwalk" : "animation.galath.walk", true, paramAnimationEvent);
              break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          try {
            this.E.setAnimationSpeed(1.5D);
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          a(g() ? "animation.galath.crouchwalk" : "animation.galath.backwards_walk", true, paramAnimationEvent);
          break;
        case 2:
          try {
            switch (a.a[y().ordinal()]) {
              case 10:
                return PlayState.STOP;
              case 11:
                a("animation.galath.strip", true, paramAnimationEvent);
                break;
              case 12:
                a("animation.galath.attack" + this.S, true, paramAnimationEvent);
                break;
              case 13:
                a("animation.galath.bowcharge", true, paramAnimationEvent);
                break;
              case 14:
              case 15:
                a("animation.galath.sit", true, paramAnimationEvent);
                break;
              case 5:
                a("animation.galath.rape_intro", true, paramAnimationEvent);
                break;
              case 6:
                a("animation.galath.rape" + this.ar, true, paramAnimationEvent);
                break;
              case 7:
                a("animation.galath.rape_cum", true, paramAnimationEvent);
                break;
              case 9:
                a("animation.galath.rape_cum_idle", true, paramAnimationEvent);
                break;
              case 2:
                try {
                
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                a("animation.galath.corrupt_" + (this.as ? "hard" : "soft"), true, paramAnimationEvent);
                break;
              case 3:
                a("animation.galath.corrupt_slow", true, paramAnimationEvent);
                break;
              case 16:
                a("animation.galath.corrupt_intro", true, paramAnimationEvent);
                break;
              case 1:
                a("animation.galath.corrupt_cum", true, paramAnimationEvent);
                break;
              case 17:
                a("animation.galath.controlled_flight", true, paramAnimationEvent);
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
  
  @SideOnly(Side.CLIENT)
  public void registerControllers(AnimationData paramAnimationData) {
    p();
    this.C.registerSoundListener(paramSoundKeyframeEvent -> {
          String str = paramSoundKeyframeEvent.sound;
          byte b = -1;
          try {
            switch (str.hashCode()) {
              case -1961942550:
                if (str.equals("attackDone"))
                  b = 0; 
                break;
              case 98875:
                if (str.equals("cum"))
                  b = 1; 
                break;
              case 106857100:
                if (str.equals("pound"))
                  b = 2; 
                break;
              case 3145589:
                if (str.equals("flap"))
                  b = 3; 
                break;
              case 1984820234:
                if (str.equals("setNude"))
                  b = 4; 
                break;
              case 1359834122:
                if (str.equals("rapeIntroDone"))
                  b = 5; 
                break;
              case 601780079:
                if (str.equals("rape_switch"))
                  b = 6; 
                break;
              case -685171440:
                if (str.equals("poundRape"))
                  b = 7; 
                break;
              case -1733398181:
                if (str.equals("enableRapeUI"))
                  b = 8; 
                break;
              case -579109508:
                if (str.equals("reloadRenderer"))
                  b = 9; 
                break;
              case 1807485857:
                if (str.equals("corruptSwitch"))
                  b = 10; 
                break;
              case -1039445027:
                if (str.equals("corrupt_hard"))
                  b = 11; 
                break;
              case 1652610425:
                if (str.equals("corrupt_hard_end"))
                  b = 12; 
                break;
              case -1422540326:
                if (str.equals("addCum"))
                  b = 13; 
                break;
              case 790301902:
                if (str.equals("clearcum"))
                  b = 14; 
                break;
              case 108404047:
                if (str.equals("reset"))
                  b = 15; 
                break;
              case -1715376832:
                if (str.equals("setCamCorrupt"))
                  b = 16; 
                break;
              case 2116667846:
                if (str.equals("enableBoyCam"))
                  b = 17; 
                break;
              case 1820219850:
                if (str.equals("creampie"))
                  b = 18; 
                break;
              case -1416525388:
                if (str.equals("blackScreenTamed"))
                  b = 19; 
                break;
              case 403702091:
                if (str.equals("blackScreen"))
                  b = 20; 
                break;
              case 1221800163:
                if (str.equals("flapControlled"))
                  b = 21; 
                break;
              case 3056216:
                if (str.equals("clap"))
                  b = 22; 
                break;
              case -1800148089:
                if (str.equals("energysound"))
                  b = 23; 
                break;
              case -1605427542:
                if (str.equals("energy2"))
                  b = 24; 
                break;
              case -1137215501:
                if (str.equals("tpSound"))
                  b = 25; 
                break;
              case 109332858:
                if (str.equals("sexui"))
                  b = 26; 
                break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          try {
            Vec3d vec3d1;
            Vec3d vec3d2;
            Vec3d vec3d3;
            Vec3d vec3d4;
            Random random;
            int i;
            Minecraft minecraft;
            EntityPlayerSP entityPlayerSP1;
            float f;
            Vec3d vec3d5;
            EntityPlayerSP entityPlayerSP2;
            MovementInput movementInput;
            Vec2f vec2f;
            Vec3d vec3d6;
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
                a(c.MISC_SMALLINSERTS, 2.0F);
                break;
              case 2:
                a(c.MISC_POUNDING);
                break;
              case 3:
                a(c.MISC_FLAP);
                break;
              case 4:
                this.ap = true;
                vec3d1 = func_174791_d();
                vec3d2 = b("slipR").func_178787_e(vec3d1);
                vec3d3 = b("slipL").func_178787_e(vec3d1);
                vec3d4 = b("turnable").func_178787_e(vec3d1);
                this.field_70170_p.func_175688_a(EnumParticleTypes.DRAGON_BREATH, vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c, 0.0D, 0.0D, 0.0D, new int[0]);
                this.field_70170_p.func_175688_a(EnumParticleTypes.DRAGON_BREATH, vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c, 0.0D, 0.0D, 0.0D, new int[0]);
                this.field_70170_p.func_175688_a(EnumParticleTypes.DRAGON_BREATH, vec3d4.field_72450_a, vec3d4.field_72448_b, vec3d4.field_72449_c, 0.0D, 0.0D, 0.0D, new int[0]);
                break;
              case 5:
                try {
                  if (n())
                    b(fp.RAPE_ON_GOING); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                break;
              case 6:
                random = func_70681_au();
                i = this.ar;
                try {
                  do {
                    this.ar = random.nextInt(3);
                  } while (this.ar == i);
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                break;
              case 7:
                try {
                  a(c.MISC_POUNDING);
                  if (n())
                    ds.a(0.029999999329447746D); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                break;
              case 8:
                try {
                  if (n())
                    ds.a(false); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                break;
              case 9:
                try {
                  if (!n())
                    return; 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                minecraft = Minecraft.func_71410_x();
                try {
                  if (minecraft.field_71474_y.field_74320_O != 0)
                    minecraft.field_71438_f.func_72712_a(); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                break;
              case 10:
                try {
                  if (!n())
                    break; 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                try {
                  if (d3.d)
                    b(fp.CORRUPT_FAST); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                break;
              case 11:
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
                this.as = true;
                N();
                break;
              case 12:
                b(fp.CORRUPT_SLOW);
                this.as = false;
                break;
              case 13:
                ds.a(0.03D);
                break;
              case 14:
                ga.a(this);
              case 15:
                try {
                  if (n())
                    r(); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                break;
              case 16:
                try {
                  if (!n())
                    return; 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                this.aq = true;
                entityPlayerSP1 = (Minecraft.func_71410_x()).field_71439_g;
                f = I().floatValue() + 220.0F;
                vec3d5 = ck.a(new Vec3d(0.5D, (0.5F - entityPlayerSP1.func_70047_e()), 0.4000000059604645D), I().floatValue()).func_178787_e(o());
                ge.b.sendToServer(new a8(entityPlayerSP1.getPersistentID().toString(), vec3d5, f, 15.0F));
                ds.d();
                break;
              case 17:
                try {
                  if (!n())
                    break; 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                this.aq = false;
                break;
              case 18:
                ga.a(new ep(130, (), (), this, 0.3F, 0.3F));
                ga.a(new ep(100, (), (), this, 0.6F, 0.5F));
                a(c.a(c.MISC_SMALLINSERTS), 3.0F);
                break;
              case 19:
              case 20:
                try {
                  if (n())
                    fh.b(); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                break;
              case 21:
                try {
                  if (!n())
                    break; 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                hf.f();
                a(c.MISC_FLAP);
                minecraft = Minecraft.func_71410_x();
                entityPlayerSP2 = minecraft.field_71439_g;
                movementInput = entityPlayerSP2.field_71158_b;
                vec2f = movementInput.func_190020_b();
                try {
                  if (vec2f.field_189982_i == 0.0F)
                    try {
                      if (vec2f.field_189983_j == 0.0F)
                        break; 
                    } catch (RuntimeException runtimeException) {
                      throw a(null);
                    }  
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                vec3d6 = ck.a(new Vec3d(-vec2f.field_189982_i, 0.0D, vec2f.field_189983_j), b6.a(entityPlayerSP2.field_70127_C, entityPlayerSP2.field_70125_A, minecraft.func_184121_ak()), b6.a(entityPlayerSP2.field_70758_at, entityPlayerSP2.field_70759_as, minecraft.func_184121_ak()));
                ge.b.sendToServer(new ct(vec3d6, f()));
                break;
              case 22:
                a(c.MISC_CLAP);
                break;
              case 23:
                a(c.MISC_BEEW[1]);
                break;
              case 24:
                a(c.MISC_BEEW[2]);
                break;
              case 25:
                a(c.MISC_WEOWEO[2]);
                break;
              case 26:
                try {
                  if (n())
                    ds.d(); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                break;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
        });
    paramAnimationData.addAnimationController(this.C);
    paramAnimationData.addAnimationController(this.s);
    paramAnimationData.addAnimationController(this.E);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\er.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */