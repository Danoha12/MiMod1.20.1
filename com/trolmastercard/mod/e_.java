package com.trolmastercard.sexmod;

import javax.vecmath.Vector2f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.client.event.RenderPlayerEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class e_ {
  public static final float c = 1.2345679F;
  
  Vec3d b = null;
  
  Vec3d d = null;
  
  ei a = null;
  
  boolean e = false;
  
  @SideOnly(Side.CLIENT)
  @SubscribeEvent
  public void a(RenderPlayerEvent.Pre paramPre) {
    try {
      if (paramPre.getPartialRenderTick() == 1.2345679F)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ei.C();
    ei ei1 = ei.d(paramPre.getEntityPlayer().getPersistentID());
    try {
      if (ei1 == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    paramPre.setCanceled(true);
    a(ei1, paramPre.getEntityPlayer(), paramPre.getX(), paramPre.getY(), paramPre.getZ(), paramPre.getPartialRenderTick());
  }
  
  @SideOnly(Side.CLIENT)
  public static void a(ei paramei, EntityPlayer paramEntityPlayer, double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat) {
    Minecraft minecraft = Minecraft.func_71410_x();
    paramEntityPlayer = paramei.c(paramEntityPlayer);
    try {
      if (paramEntityPlayer.func_98034_c((EntityPlayer)minecraft.field_71439_g))
        try {
          if (!paramei.E())
            return; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    RenderManager renderManager = minecraft.func_175598_ae();
    try {
      paramei.field_70177_z = paramEntityPlayer.field_70177_z;
      paramei.field_70758_at = paramEntityPlayer.field_70758_at;
      paramei.field_70759_as = paramEntityPlayer.field_70759_as;
      paramei.field_70127_C = paramEntityPlayer.field_70127_C;
      paramei.field_70125_A = paramEntityPlayer.field_70125_A;
      paramei.field_70126_B = paramEntityPlayer.field_70126_B;
      paramei.field_70169_q = paramEntityPlayer.field_70169_q;
      paramei.field_70167_r = paramEntityPlayer.field_70167_r;
      paramei.field_70166_s = paramEntityPlayer.field_70166_s;
      paramei.field_70142_S = paramEntityPlayer.field_70142_S;
      paramei.field_70137_T = paramEntityPlayer.field_70137_T;
      paramei.field_70136_U = paramEntityPlayer.field_70136_U;
      paramei.field_70761_aq = paramEntityPlayer.field_70761_aq;
      paramei.field_70760_ar = paramEntityPlayer.field_70760_ar;
      paramei.ad = paramEntityPlayer.func_70093_af();
      paramei.aj = paramEntityPlayer.func_70051_ag();
      paramei.ak = paramEntityPlayer.func_184218_aH();
      paramei.af = paramEntityPlayer.field_70122_E;
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    paramei.ah = (paramEntityPlayer.func_184605_cv() != 0);
    double d1 = paramEntityPlayer.field_70142_S - paramEntityPlayer.field_70165_t;
    double d2 = paramEntityPlayer.field_70161_v - paramEntityPlayer.field_70136_U;
    double d3 = 0.017453292519943295D * paramEntityPlayer.field_70177_z;
    try {
      paramei.ao = new Vector2f((float)(d1 * Math.cos(d3) + d2 * Math.sin(d3)), (float)(d1 * Math.sin(d3) + d2 * Math.cos(d3)));
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    float f = paramei.z() ? a(paramei, paramEntityPlayer) : 0.0F;
    dm.v = true;
    renderManager.func_188391_a((Entity)paramei, paramDouble1, paramDouble2 + f, paramDouble3, 90.0F, paramFloat, false);
  }
  
  static float a(ei paramei, EntityPlayer paramEntityPlayer) {
    // Byte code:
    //   0: aload_0
    //   1: invokevirtual func_184212_Q : ()Lnet/minecraft/network/datasync/EntityDataManager;
    //   4: getstatic com/trolmastercard/sexmod/em.G : Lnet/minecraft/network/datasync/DataParameter;
    //   7: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   10: checkcast java/lang/Boolean
    //   13: invokevirtual booleanValue : ()Z
    //   16: ifeq -> 25
    //   19: fconst_0
    //   20: freturn
    //   21: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   24: athrow
    //   25: aload_1
    //   26: invokevirtual func_184614_ca : ()Lnet/minecraft/item/ItemStack;
    //   29: invokevirtual func_77973_b : ()Lnet/minecraft/item/Item;
    //   32: instanceof net/minecraft/item/ItemBow
    //   35: ifne -> 58
    //   38: aload_1
    //   39: invokevirtual func_184592_cb : ()Lnet/minecraft/item/ItemStack;
    //   42: invokevirtual func_77973_b : ()Lnet/minecraft/item/Item;
    //   45: instanceof net/minecraft/item/ItemBow
    //   48: ifeq -> 86
    //   51: goto -> 58
    //   54: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   57: athrow
    //   58: aload_0
    //   59: getfield ah : Z
    //   62: ifeq -> 86
    //   65: goto -> 72
    //   68: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   71: athrow
    //   72: aload_0
    //   73: getstatic com/trolmastercard/sexmod/fp.BOW : Lcom/trolmastercard/sexmod/fp;
    //   76: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   79: goto -> 86
    //   82: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   85: athrow
    //   86: aload_0
    //   87: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   90: getstatic com/trolmastercard/sexmod/fp.BOW : Lcom/trolmastercard/sexmod/fp;
    //   93: if_acmpne -> 124
    //   96: aload_0
    //   97: getfield ah : Z
    //   100: ifne -> 124
    //   103: goto -> 110
    //   106: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   109: athrow
    //   110: aload_0
    //   111: getstatic com/trolmastercard/sexmod/fp.NULL : Lcom/trolmastercard/sexmod/fp;
    //   114: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   117: goto -> 124
    //   120: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   123: athrow
    //   124: aload_0
    //   125: invokevirtual y : ()Lcom/trolmastercard/sexmod/fp;
    //   128: getstatic com/trolmastercard/sexmod/fp.BOW : Lcom/trolmastercard/sexmod/fp;
    //   131: if_acmpne -> 165
    //   134: aload_0
    //   135: aload_0
    //   136: getfield field_70759_as : F
    //   139: putfield field_70177_z : F
    //   142: aload_0
    //   143: aload_0
    //   144: getfield field_70759_as : F
    //   147: putfield field_70761_aq : F
    //   150: aload_0
    //   151: aload_0
    //   152: getfield field_70758_at : F
    //   155: putfield field_70760_ar : F
    //   158: goto -> 165
    //   161: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   164: athrow
    //   165: aload_0
    //   166: getfield ak : Z
    //   169: ifeq -> 201
    //   172: aload_1
    //   173: invokevirtual func_184187_bx : ()Lnet/minecraft/entity/Entity;
    //   176: instanceof net/minecraft/entity/item/EntityBoat
    //   179: ifeq -> 198
    //   182: goto -> 189
    //   185: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   188: athrow
    //   189: ldc 0.4
    //   191: goto -> 200
    //   194: invokestatic a : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   197: athrow
    //   198: ldc 0.2
    //   200: freturn
    //   201: fconst_0
    //   202: freturn
    // Exception table:
    //   from	to	target	type
    //   0	21	21	java/lang/RuntimeException
    //   25	51	54	java/lang/RuntimeException
    //   38	65	68	java/lang/RuntimeException
    //   58	79	82	java/lang/RuntimeException
    //   86	103	106	java/lang/RuntimeException
    //   96	117	120	java/lang/RuntimeException
    //   124	158	161	java/lang/RuntimeException
    //   165	182	185	java/lang/RuntimeException
    //   172	194	194	java/lang/RuntimeException
  }
  
  @SideOnly(Side.CLIENT)
  @SubscribeEvent
  public void a(TickEvent.RenderTickEvent paramRenderTickEvent) {
    Minecraft minecraft = Minecraft.func_71410_x();
    try {
      if (minecraft.field_71439_g == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramRenderTickEvent.phase == TickEvent.Phase.END) {
        try {
          if (this.b != null) {
            minecraft.field_71439_g.func_70107_b(this.b.field_72450_a, this.b.field_72448_b, this.b.field_72449_c);
            minecraft.field_71439_g.field_70142_S = this.d.field_72450_a;
            minecraft.field_71439_g.field_70137_T = this.d.field_72448_b;
            minecraft.field_71439_g.field_70136_U = this.d.field_72449_c;
            this.b = null;
            this.d = null;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (minecraft.field_71474_y.field_74320_O != 0)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ei ei1 = ei.d(minecraft.field_71439_g.getPersistentID());
    try {
      if (ei1 == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!ei1.o())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.b = minecraft.field_71439_g.func_174791_d();
    this.d = new Vec3d(minecraft.field_71439_g.field_70142_S, minecraft.field_71439_g.field_70137_T, minecraft.field_71439_g.field_70136_U);
    Vec3d vec3d = ei1.b("girlCam");
    vec3d = ei1.b(vec3d, paramRenderTickEvent.renderTickTime);
    vec3d = vec3d.func_178787_e(b6.a(this.d, this.b, paramRenderTickEvent.renderTickTime));
    minecraft.field_71439_g.field_70165_t = vec3d.field_72450_a;
    minecraft.field_71439_g.field_70163_u = vec3d.field_72448_b - minecraft.field_71439_g.func_70047_e();
    minecraft.field_71439_g.field_70161_v = vec3d.field_72449_c;
    minecraft.field_71439_g.field_70142_S = vec3d.field_72450_a;
    minecraft.field_71439_g.field_70137_T = vec3d.field_72448_b - minecraft.field_71439_g.func_70047_e();
    minecraft.field_71439_g.field_70136_U = vec3d.field_72449_c;
    fp fp = ei1.y();
    float f = ei1.I().floatValue();
    try {
      if (ei1.a(fp, (EntityPlayer)minecraft.field_71439_g))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    if (fp.flipGirlYaw)
      f += 180.0F; 
    try {
      if (minecraft.field_71439_g.field_70125_A > fp.maxGirlPitch) {
        minecraft.field_71439_g.field_70125_A = fp.maxGirlPitch;
        minecraft.field_71439_g.field_70127_C = fp.maxGirlPitch;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (minecraft.field_71439_g.field_70125_A < fp.minGirlPitch) {
        minecraft.field_71439_g.field_70125_A = fp.minGirlPitch;
        minecraft.field_71439_g.field_70127_C = fp.minGirlPitch;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (minecraft.field_71439_g.field_70177_z > f + 90.0F) {
        minecraft.field_71439_g.field_70177_z = f + 90.0F;
        minecraft.field_71439_g.field_70126_B = f + 90.0F;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (minecraft.field_71439_g.field_70177_z < f - 90.0F) {
        minecraft.field_71439_g.field_70177_z = f - 90.0F;
        minecraft.field_71439_g.field_70126_B = f - 90.0F;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  @SideOnly(Side.CLIENT)
  @SubscribeEvent
  public void a(EntityViewRenderEvent.CameraSetup paramCameraSetup) {
    Minecraft minecraft = Minecraft.func_71410_x();
    try {
      if (minecraft.field_71439_g == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ei ei1 = ei.d(minecraft.field_71439_g.getPersistentID());
    try {
      if (ei1 == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!ei1.F())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (!ei1.Q())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    paramCameraSetup.setRoll(180.0F);
    paramCameraSetup.setPitch(-paramCameraSetup.getPitch());
    paramCameraSetup.setYaw(-paramCameraSetup.getYaw());
  }
  
  @SideOnly(Side.CLIENT)
  @SubscribeEvent
  public void a(RenderWorldLastEvent paramRenderWorldLastEvent) {
    Minecraft minecraft = Minecraft.func_71410_x();
    try {
      if (this.b == null)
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
    ei ei1 = ei.d(minecraft.field_71439_g.getPersistentID());
    try {
      if (ei1 == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    Vec3d vec3d1 = minecraft.field_71439_g.func_174791_d();
    Vec3d vec3d2 = b6.a(this.d, this.b, paramRenderWorldLastEvent.getPartialTicks());
    Vec3d vec3d3 = vec3d2.func_178788_d(vec3d1);
    a(ei1, (EntityPlayer)minecraft.field_71439_g, vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c, paramRenderWorldLastEvent.getPartialTicks());
    GlStateManager.func_179145_e();
    GlStateManager.func_179126_j();
    GlStateManager.func_179141_d();
  }
  
  @SideOnly(Side.CLIENT)
  @SubscribeEvent
  public void b(TickEvent.RenderTickEvent paramRenderTickEvent) {
    Minecraft minecraft = Minecraft.func_71410_x();
    try {
      if (minecraft.field_71439_g == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramRenderTickEvent.phase == TickEvent.Phase.END)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ei ei1 = ei.d(minecraft.field_71439_g.getPersistentID());
    try {
      if (ei1 == null) {
        try {
          if (this.e) {
            this.e = false;
            minecraft.field_71439_g.eyeHeight = minecraft.field_71439_g.getDefaultEyeHeight();
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (ei1.Q()) {
        try {
          if (this.e) {
            this.e = false;
            minecraft.field_71439_g.eyeHeight = minecraft.field_71439_g.getDefaultEyeHeight();
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (this.a != ei1) {
        a(ei1, (EntityPlayer)minecraft.field_71439_g, 0.0D, 500.0D, 0.0D, paramRenderTickEvent.renderTickTime);
        this.a = ei1;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    minecraft.field_71439_g.eyeHeight = ei1.R();
    this.e = true;
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\e_.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */