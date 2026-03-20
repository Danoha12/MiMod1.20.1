package com.trolmastercard.sexmod;

import java.io.IOException;
import java.util.HashSet;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import org.lwjgl.opengl.GL11;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoModel;
import software.bernie.geckolib3.model.AnimatedGeoModel;
import software.bernie.geckolib3.renderers.geo.IGeoRenderer;

public class dh extends d_<f8> {
  static final gv C = new gv(115, 108, 188, 255);
  
  static final f7 D = new f7(0.05F, 0.04F, 0.0F);
  
  static final f7 v = new f7(0.0F, 0.065F, 0.0F);
  
  static final f7 z = new f7(0.0F, 0.03F, 0.03F);
  
  static final gv r = new gv(63, 59, 150, 255);
  
  static final gv x = new gv(79, 74, 188, 255);
  
  static final float A = 0.5F;
  
  static final float w = 0.5F;
  
  static final int s = 40;
  
  static final float y = 0.01F;
  
  static final float t = 0.03F;
  
  public static final HashSet<String> B = new b();
  
  boolean u = false;
  
  public dh(RenderManager paramRenderManager, AnimatedGeoModel<f8> paramAnimatedGeoModel, double paramDouble) {
    super(paramRenderManager, paramAnimatedGeoModel, paramDouble);
  }
  
  public HashSet<String> a() {
    try {
      if (!this.u) {
        B.addAll(gx.a);
        this.u = true;
      } 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    return B;
  }
  
  public void a(f8 paramf8, double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat1, float paramFloat2) {
    try {
      if (d(paramf8))
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    try {
      if (a(paramf8))
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    try {
      if (c(paramf8, 0.5F))
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    try {
      if (c(paramf8))
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    super.a(paramf8, paramDouble1, paramDouble2, paramDouble3, paramFloat1, paramFloat2);
    a(paramf8, paramFloat2);
  }
  
  boolean c(f8 paramf8) {
    f_ f_ = paramf8.a(false);
    try {
      if (f_ == null)
        return false; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    try {
      switch (a.a[f_.y().ordinal()]) {
        case 1:
        case 2:
          return true;
      } 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    return false;
  }
  
  boolean a(f8 paramf8) {
    try {
      if (paramf8.y() != fp.RIDE_MOMMY_HEAD)
        return false; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    try {
    
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    return (paramf8.a(false) == null);
  }
  
  boolean d(f8 paramf8) {
    f_ f_ = paramf8.a(false);
    try {
      if (f_ == null)
        return false; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    try {
      if (f_.field_70128_L) {
        paramf8.a((UUID)null);
        return false;
      } 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    return f_.b();
  }
  
  public void func_76979_b(Entity paramEntity, double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat1, float paramFloat2) {
    try {
      if (!(paramEntity instanceof f8)) {
        super.func_76979_b(paramEntity, paramDouble1, paramDouble2, paramDouble3, paramFloat1, paramFloat2);
        return;
      } 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    f8 f8 = (f8)paramEntity;
    try {
      if (d(f8))
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    try {
      if (f8.r())
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    super.func_76979_b(paramEntity, paramDouble1, paramDouble2, paramDouble3, paramFloat1, paramFloat2);
  }
  
  static boolean c(em paramem, float paramFloat) {
    try {
      if (!(paramem instanceof f8))
        return false; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    f_ f_ = ((f8)paramem).a(false);
    try {
      if (f_ == null)
        return false; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    try {
    
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    return (f_.bm < paramFloat);
  }
  
  public static void a(em paramem, float paramFloat) {
    EntityPlayerSP entityPlayerSP = i.field_71439_g;
    try {
      if (entityPlayerSP == null)
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    try {
      if (c(paramem, 0.5F))
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    Tessellator tessellator = Tessellator.func_178181_a();
    BufferBuilder bufferBuilder = tessellator.func_178180_c();
    try {
      GlStateManager.func_179094_E();
      if (paramem.h()) {
        GlStateManager.func_179137_b(0.0D, 0.01D, 0.0D);
      } else {
        af.a(i, paramem, paramFloat);
        b(paramem, paramFloat);
      } 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    i.func_110434_K().func_110577_a(e);
    GlStateManager.func_179129_p();
    GlStateManager.func_179140_f();
    a(paramem, bufferBuilder, tessellator, a(paramem, paramFloat));
    a(paramem, bufferBuilder, tessellator);
    GlStateManager.func_179121_F();
    GlStateManager.func_179089_o();
    GlStateManager.func_179145_e();
  }
  
  static void b(em paramem, float paramFloat) {
    try {
      if (!(paramem instanceof f8))
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    f8 f8 = (f8)paramem;
    try {
      if (!f8.r())
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    try {
      if (ce.c(f8))
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    f_ f_ = f8.a(false);
    try {
      if (f_ == null)
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    GlStateManager.func_179114_b(-b6.b(paramem.field_70760_ar, paramem.field_70761_aq, paramFloat), 0.0F, 1.0F, 0.0F);
  }
  
  static boolean a(em paramem) {
    if (paramem instanceof f_)
      paramem = ((f_)paramem).a(false); 
    try {
      if (paramem == null)
        return false; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    try {
    
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    return !fp.a(paramem, new fp[] { fp.THREESOME_SLOW, fp.THREESOME_FAST, fp.THREESOME_CUM });
  }
  
  static void a(em paramem, BufferBuilder paramBufferBuilder, Tessellator paramTessellator) {
    try {
      if (!a(paramem))
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181706_f);
    byte b = 0;
    try {
      while (b < 39) {
        a(paramem, paramBufferBuilder, b, b + 1);
        b++;
      } 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    a(paramem, paramBufferBuilder, 39, 0);
    paramTessellator.func_78381_a();
  }
  
  static void a(em paramem, BufferBuilder paramBufferBuilder, int paramInt1, int paramInt2) {
    Vec3d vec3d1 = paramem.b("skirt_" + paramInt1 + "_0");
    Vec3d vec3d2 = paramem.b("skirt_" + paramInt1 + "_1");
    Vec3d vec3d3 = paramem.b("skirt_" + paramInt1 + "_2");
    Vec3d vec3d4 = paramem.b("skirt_" + paramInt2 + "_0");
    Vec3d vec3d5 = paramem.b("skirt_" + paramInt2 + "_1");
    Vec3d vec3d6 = paramem.b("skirt_" + paramInt2 + "_2");
    try {
    
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    gv gv1 = (paramInt1 % 2 == 0) ? x : r;
    paramBufferBuilder.func_181662_b(vec3d1.field_72450_a, vec3d1.field_72448_b, vec3d1.field_72449_c).func_181669_b(gv1.a, gv1.d, gv1.c, gv1.b).func_181675_d();
    paramBufferBuilder.func_181662_b(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c).func_181669_b(gv1.a, gv1.d, gv1.c, gv1.b).func_181675_d();
    paramBufferBuilder.func_181662_b(vec3d5.field_72450_a, vec3d5.field_72448_b, vec3d5.field_72449_c).func_181669_b(gv1.a, gv1.d, gv1.c, gv1.b).func_181675_d();
    paramBufferBuilder.func_181662_b(vec3d4.field_72450_a, vec3d4.field_72448_b, vec3d4.field_72449_c).func_181669_b(gv1.a, gv1.d, gv1.c, gv1.b).func_181675_d();
    paramBufferBuilder.func_181662_b(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c).func_181669_b(gv1.a, gv1.d, gv1.c, gv1.b).func_181675_d();
    paramBufferBuilder.func_181662_b(vec3d5.field_72450_a, vec3d5.field_72448_b, vec3d5.field_72449_c).func_181669_b(gv1.a, gv1.d, gv1.c, gv1.b).func_181675_d();
    paramBufferBuilder.func_181662_b(vec3d6.field_72450_a, vec3d6.field_72448_b, vec3d6.field_72449_c).func_181669_b(gv1.a, gv1.d, gv1.c, gv1.b).func_181675_d();
    paramBufferBuilder.func_181662_b(vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c).func_181669_b(gv1.a, gv1.d, gv1.c, gv1.b).func_181675_d();
  }
  
  protected void a(BufferBuilder paramBufferBuilder, String paramString, GeoBone paramGeoBone) {
    a(this.j, paramString, paramGeoBone, false);
    Entity entity = this.j.b();
    try {
      if (entity == null)
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    try {
      if ("weapon".equals(paramString))
        try {
          if (this.j.a(entity, i.func_184121_ak()))
            a(paramBufferBuilder, paramGeoBone, true); 
        } catch (NumberFormatException numberFormatException) {
          throw a(null);
        }  
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    try {
      if ("offhand".equals(paramString))
        try {
          if (!this.j.a(entity, i.func_184121_ak()))
            a(paramBufferBuilder, paramGeoBone, false); 
        } catch (NumberFormatException numberFormatException) {
          throw a(null);
        }  
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
  }
  
  void a(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone, boolean paramBoolean) {
    ItemRenderer itemRenderer = Minecraft.func_71410_x().func_175597_ag();
    try {
      GlStateManager.func_179094_E();
      Tessellator.func_178181_a().func_78381_a();
      p.a(IGeoRenderer.MATRIX_STACK, paramGeoBone);
      GL11.glEnable(2896);
      GlStateManager.func_179147_l();
      GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
      if (paramBoolean) {
        GlStateManager.func_179137_b(-0.01D, 0.0D, 0.0D);
        GlStateManager.func_179114_b(120.0F, 1.0F, 0.0F, 0.0F);
      } else {
        GlStateManager.func_179137_b(0.15D, 0.0D, -0.05D);
        GlStateManager.func_179114_b(-140.0F, 1.0F, 0.0F, 0.0F);
      } 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    GlStateManager.func_179139_a(0.7D, 0.7D, 0.7D);
    ItemStack itemStack = new ItemStack((Item)Items.field_151031_f);
    float f = this.j.b(i.func_184121_ak());
    if (f < 1.0F) {
      float f1 = (float)b6.e(f);
      this.j.d((int)(11.0F * (1.0F - f1) + 71980.0F));
      this.j.a(itemStack);
      this.j.func_184598_c(EnumHand.MAIN_HAND);
      this.j.W();
    } else {
      this.j.a(ItemStack.field_190927_a);
      this.j.K();
    } 
    itemRenderer.func_178099_a((EntityLivingBase)this.j, itemStack, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND);
    paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
    func_110776_a(Objects.<ResourceLocation>requireNonNull(getEntityTexture((EntityLivingBase)this.j)));
    GL11.glDisable(2896);
    GlStateManager.func_179121_F();
    GlStateManager.func_179147_l();
    GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
  }
  
  public static void a(em paramem, String paramString, GeoBone paramGeoBone, boolean paramBoolean) {
    try {
      if (!paramString.contains("skirt_"))
        return; 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    int i = a(paramString);
    try {
      if (be.a(i, 17.0D, 35.0D)) {
        try {
          if (i.func_147113_T())
            return; 
        } catch (NumberFormatException numberFormatException) {
          throw a(null);
        } 
        try {
        
        } catch (NumberFormatException numberFormatException) {
          throw a(null);
        } 
        String str = (i < 26) ? "cheekL" : "cheekR";
        if (paramBoolean)
          str = str + "2"; 
        float f = gc.d(paramem.b().getBone(str).getRotationX());
        try {
          if (f < 0.0F)
            return; 
        } catch (NumberFormatException numberFormatException) {
          throw a(null);
        } 
        paramGeoBone.setPositionY(paramGeoBone.getPositionY() + f * 0.01F);
      } 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    try {
      if (be.a(i, 1.0D, 11.0D)) {
        try {
          if (!paramString.endsWith("1"))
            return; 
        } catch (NumberFormatException numberFormatException) {
          throw a(null);
        } 
        try {
        
        } catch (NumberFormatException numberFormatException) {
          throw a(null);
        } 
        String str = (i < 6) ? "legR" : "legL";
        if (paramBoolean)
          str = str + "2"; 
        float f = gc.d(paramem.b().getBone(str).getRotationX());
        try {
          if (f < 0.0F)
            return; 
        } catch (NumberFormatException numberFormatException) {
          throw a(null);
        } 
        paramGeoBone.setRotationX(gc.c(f));
        paramGeoBone.setPositionY(gc.c(f * 0.03F));
      } 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
  }
  
  static int a(String paramString) {
    int i = paramString.indexOf('_');
    int j = paramString.indexOf('_', i + 1);
    try {
      if (i != -1 && j != -1) {
        String str = paramString.substring(i + 1, j);
        try {
          return Integer.parseInt(str);
        } catch (NumberFormatException numberFormatException) {
          return -1;
        } 
      } 
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    return -1;
  }
  
  protected void a(GeoModel paramGeoModel, BufferBuilder paramBufferBuilder, f8 paramf8, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5) {
    try {
      if (!ce.c(paramf8)) {
        super.a(paramGeoModel, paramBufferBuilder, paramf8, paramFloat1, paramFloat2, paramFloat3, paramFloat4, paramFloat5);
        return;
      } 
    } catch (IOException iOException) {
      throw a(null);
    } 
    GeoBone geoBone1 = paramGeoModel.topLevelBones.get(0);
    GeoBone geoBone2 = null;
    GeoBone geoBone3 = null;
    for (GeoBone geoBone : geoBone1.childBones) {
      String str = geoBone.getName();
      byte b = -1;
      try {
        switch (str.hashCode()) {
          case 109761491:
            if (str.equals("steve"))
              b = 0; 
            break;
          case 93911760:
            if (str.equals("body2"))
              b = 1; 
            break;
        } 
      } catch (IOException iOException) {
        throw a(null);
      } 
      switch (b) {
        case 0:
          geoBone3 = geoBone;
        case 1:
          geoBone2 = geoBone;
      } 
    } 
    MATRIX_STACK.push();
    MATRIX_STACK.translate(geoBone1);
    MATRIX_STACK.moveToPivot(geoBone1);
    MATRIX_STACK.rotate(geoBone1);
    MATRIX_STACK.scale(geoBone1);
    MATRIX_STACK.moveBackFromPivot(geoBone1);
    renderRecursively(paramBufferBuilder, geoBone2, paramFloat1, paramFloat2, paramFloat3, paramFloat4);
    Tessellator.func_178181_a().func_78381_a();
    paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
    try {
      (Minecraft.func_71410_x()).field_71446_o.func_110577_a(d(this.j));
    } catch (IOException iOException) {
      iOException.printStackTrace();
    } 
    renderRecursively(paramBufferBuilder, geoBone3, paramFloat1, paramFloat2, paramFloat3, this.j.v());
    Tessellator.func_178181_a().func_78381_a();
    MATRIX_STACK.pop();
  }
  
  static void a(em paramem, BufferBuilder paramBufferBuilder, Tessellator paramTessellator, float paramFloat) {
    paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
    Vec3d[][] arrayOfVec3d1 = af.a(paramem, paramFloat, "clothBoobLconStart", "clothBoobLconEnd", D, v);
    Vec3d[][] arrayOfVec3d2 = af.a(paramem, paramFloat, "clothBoobRconStart", "clothBoobRconEnd", D, v);
    Vec3d[][] arrayOfVec3d3 = af.a(paramem, paramFloat, "clothBoobMidconStart", "clothBoobMidconEnd", z, z);
    af.a(paramBufferBuilder, arrayOfVec3d1, C);
    af.a(paramBufferBuilder, arrayOfVec3d2, C);
    af.a(paramBufferBuilder, arrayOfVec3d3, C);
    paramTessellator.func_78381_a();
  }
  
  public boolean a(HashSet paramHashSet, GeoBone paramGeoBone) {
    while (paramGeoBone.parent != null) {
      String str = paramGeoBone.getName();
      try {
        if (str.contains("clothBoob"))
          return true; 
      } catch (NumberFormatException numberFormatException) {
        throw a(null);
      } 
      try {
        if (paramHashSet.contains(str))
          return false; 
      } catch (NumberFormatException numberFormatException) {
        throw a(null);
      } 
      try {
        if (str.startsWith("armor"))
          return false; 
      } catch (NumberFormatException numberFormatException) {
        throw a(null);
      } 
      paramGeoBone = paramGeoBone.parent;
    } 
    return true;
  }
  
  protected Vec3d a(f8 paramf8, float paramFloat, Vec3d paramVec3d) {
    if (paramf8.y() == fp.RUN) {
      float f = paramf8.I().floatValue();
      paramf8.field_70177_z = f;
      paramf8.field_70760_ar = f;
      paramf8.field_70761_aq = f;
      paramf8.field_70758_at = f;
      paramf8.field_70759_as = f;
      return paramVec3d;
    } 
    if (b(paramf8)) {
      f_ f_ = paramf8.a(false);
      try {
        if (f_ != null) {
          a(f_, paramFloat, (EntityLivingBase)paramf8);
          return b(f_, paramFloat);
        } 
      } catch (NumberFormatException numberFormatException) {
        throw a(null);
      } 
    } 
    return paramVec3d;
  }
  
  public static void a(f_ paramf_, float paramFloat, EntityLivingBase paramEntityLivingBase) {
    boolean bool = paramf_.Q();
    try {
    
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    float f1 = bool ? paramf_.I().floatValue() : paramf_.field_70759_as;
    try {
    
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    float f2 = bool ? paramf_.I().floatValue() : paramf_.field_70758_at;
    Float float_ = f_.a(paramf_, paramFloat);
    if (float_ != null) {
      f1 = float_.floatValue();
      f2 = float_.floatValue();
    } 
    paramEntityLivingBase.field_70177_z = f1;
    paramEntityLivingBase.field_70760_ar = f2;
    paramEntityLivingBase.field_70761_aq = f1;
    paramEntityLivingBase.field_70758_at = f2;
    paramEntityLivingBase.field_70759_as = f1;
  }
  
  public static boolean b(f8 paramf8) {
    try {
      if (paramf8.r())
        try {
          if (!ce.c(paramf8));
        } catch (NumberFormatException numberFormatException) {
          throw a(null);
        }  
    } catch (NumberFormatException numberFormatException) {
      throw a(null);
    } 
    return false;
  }
  
  public static Vec3d b(f_ paramf_, float paramFloat) {
    return ak.a((Entity)paramf_, (EntityPlayer)i.field_71439_g, paramFloat).func_178787_e(paramf_.b("mangPos"));
  }
  
  public static Vec3d a(f_ paramf_, float paramFloat) {
    return ak.a((Entity)paramf_, paramFloat).func_178787_e(paramf_.b("mangPos"));
  }
  
  private static Exception a(Exception paramException) {
    return paramException;
  }
  
  static class b extends HashSet<String> {
    b() {
      add("boobs2");
      add("booty2");
      add("vagina2");
      add("fuckhole2");
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\dh.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */