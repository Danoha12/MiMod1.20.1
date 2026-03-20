package com.trolmastercard.sexmod;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import javax.annotation.Nullable;
import javax.vecmath.Vector4f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.geo.render.built.GeoModel;
import software.bernie.geckolib3.model.AnimatedGeoModel;

public class dx extends dm {
  static final HashSet<String> z = new HashSet<>(Arrays.asList(new String[] { 
          "kneeL", "kneeR", "shinL", "shinR", "armorHelmet", "sockL", "sockR", "braBoobL", "braBoobR", "armorNippleR", 
          "armorNippleL", "slip", "turnable", "static" }));
  
  public dx(RenderManager paramRenderManager, AnimatedGeoModel paramAnimatedGeoModel) {
    super(paramRenderManager, paramAnimatedGeoModel);
  }
  
  @Nullable
  protected f7 e(em paramem) {
    try {
      if (paramem.field_70170_p instanceof gj)
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (((b7)paramem).c())
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return da.y;
  }
  
  public HashSet<String> a() {
    HashSet<String> hashSet = da.E;
    da.E.addAll(gx.a);
    return da.E;
  }
  
  protected void b(Tessellator paramTessellator, BufferBuilder paramBufferBuilder, em paramem, f7 paramf7, float paramFloat) {
    a(paramTessellator, paramBufferBuilder, paramem, paramf7, paramFloat);
  }
  
  public void a(em paramem, double paramDouble1, double paramDouble2, double paramDouble3, float paramFloat1, float paramFloat2) {
    try {
      super.a(paramem, paramDouble1, paramDouble2, paramDouble3, paramFloat1, paramFloat2);
      if (i.field_71474_y.field_74320_O == 0)
        try {
          if (i.field_71439_g.getPersistentID().equals(((ei)paramem).m()))
            try {
              if (!paramem.Q())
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
    da.a(paramem, paramFloat2);
  }
  
  protected void a(boolean paramBoolean) {
    try {
      super.a(paramBoolean);
      if (paramBoolean)
        GlStateManager.func_179137_b(0.15D, 0.0D, 0.0D); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  protected void a(boolean paramBoolean1, boolean paramBoolean2) {
    try {
      super.a(paramBoolean1, paramBoolean2);
      if (paramBoolean1) {
        try {
          GlStateManager.func_179137_b(0.0D, -0.05D, -0.05D);
          GlStateManager.func_179114_b(15.0F, 1.0F, 0.0F, 0.0F);
          if (paramBoolean2) {
            GlStateManager.func_179137_b(0.3D, 0.2D, 0.0D);
            GlStateManager.func_179114_b(-30.0F, 1.0F, 0.0F, 0.0F);
            GlStateManager.func_179114_b(15.0F, 0.0F, 0.0F, 1.0F);
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } else {
        try {
          GlStateManager.func_179137_b(0.0D, 0.0D, 0.1D);
          GlStateManager.func_179114_b(30.0F, 1.0F, 0.0F, 0.0F);
          if (paramBoolean2)
            GlStateManager.func_179114_b(-29.0F, 1.0F, 0.0F, 0.0F); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  protected Vector4f a(String paramString, float paramFloat1, float paramFloat2, float paramFloat3) {
    try {
      if (!z.contains(paramString))
        return a(paramFloat1, paramFloat2, paramFloat3); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if ("armorHelmet".equals(paramString))
        return super.a(paramString, paramFloat1, paramFloat2, paramFloat3); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ItemStack itemStack = ItemStack.field_190927_a;
    String str = paramString;
    int i = -1;
    try {
      switch (str.hashCode()) {
        case -65677861:
          if (str.equals("braBoobL"))
            i = 0; 
          break;
        case -65677855:
          if (str.equals("braBoobR"))
            i = 1; 
          break;
        case -1626323745:
          if (str.equals("armorNippleR"))
            i = 2; 
          break;
        case -1626323751:
          if (str.equals("armorNippleL"))
            i = 3; 
          break;
        case 134582103:
          if (str.equals("turnable"))
            i = 4; 
          break;
        case -892481938:
          if (str.equals("static"))
            i = 5; 
          break;
        case 3533120:
          if (str.equals("slip"))
            i = 6; 
          break;
        case 109407570:
          if (str.equals("shinL"))
            i = 7; 
          break;
        case 109407576:
          if (str.equals("shinR"))
            i = 8; 
          break;
        case 109610248:
          if (str.equals("sockL"))
            i = 9; 
          break;
        case 109610254:
          if (str.equals("sockR"))
            i = 10; 
          break;
        case 102194025:
          if (str.equals("kneeL"))
            i = 11; 
          break;
        case 102194031:
          if (str.equals("kneeR"))
            i = 12; 
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    switch (i) {
      case 0:
      case 1:
      case 2:
      case 3:
        itemStack = (ItemStack)this.j.func_184212_Q().func_187225_a(e2.T);
        break;
      case 4:
      case 5:
      case 6:
        itemStack = (ItemStack)this.j.func_184212_Q().func_187225_a(e2.U);
        break;
      case 7:
      case 8:
      case 9:
      case 10:
      case 11:
      case 12:
        itemStack = (ItemStack)this.j.func_184212_Q().func_187225_a(e2.W);
        break;
    } 
    try {
      if (!(itemStack.func_77973_b() instanceof ItemArmor))
        return a(paramFloat1, paramFloat2, paramFloat3); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ItemArmor itemArmor = (ItemArmor)itemStack.func_77973_b();
    try {
      switch (a.a[itemArmor.func_82812_d().ordinal()]) {
        default:
          return new Vector4f(paramFloat1, paramFloat2, paramFloat3, -0.1875F);
        case 1:
          return new Vector4f(paramFloat1, paramFloat2, paramFloat3, -0.15625F);
        case 2:
        case 3:
          return new Vector4f(paramFloat1, paramFloat2, paramFloat3, -0.125F);
        case 4:
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    i = itemArmor.func_82814_b(itemStack);
    float f1 = (i >> 16 & 0xFF) / 255.0F;
    float f2 = (i >> 8 & 0xFF) / 255.0F;
    float f3 = (i & 0xFF) / 255.0F;
    paramFloat1 *= f1;
    paramFloat2 *= f2;
    paramFloat3 *= f3;
    return new Vector4f(paramFloat1, paramFloat2, paramFloat3, -0.09375F);
  }
  
  protected void a(GeoModel paramGeoModel, BufferBuilder paramBufferBuilder, em paramem, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4, float paramFloat5) {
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
          case 3029410:
            if (str.equals("body"))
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
  
  private static Exception a(Exception paramException) {
    return paramException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\dx.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */