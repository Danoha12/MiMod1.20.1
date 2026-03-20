package com.trolmastercard.sexmod;

import java.util.Map;
import java.util.Objects;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.model.AnimatedGeoModel;
import software.bernie.geckolib3.renderers.geo.IGeoRenderer;

public class dp extends d_ {
  float r;
  
  public dp(RenderManager paramRenderManager, AnimatedGeoModel<T> paramAnimatedGeoModel, double paramDouble) {
    super(paramRenderManager, paramAnimatedGeoModel, paramDouble);
  }
  
  protected ItemStack a(@Nullable ItemStack paramItemStack) {
    ItemStack itemStack1;
    ItemStack itemStack2;
    Map map;
    switch (a.a[this.j.y().ordinal()]) {
      case 1:
      case 2:
        itemStack1 = ((eb)this.j).ao;
        itemStack2 = (ItemStack)this.j.func_184212_Q().func_187225_a(eb.az);
        try {
          if (itemStack2.equals(ItemStack.field_190927_a))
            return itemStack1; 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        map = EnchantmentHelper.func_82781_a(itemStack2);
        EnchantmentHelper.func_82782_a(map, itemStack1);
        this.j.func_184611_a(EnumHand.MAIN_HAND, itemStack1);
        return itemStack1;
    } 
    return paramItemStack;
  }
  
  boolean a() {
    return ((Boolean)this.j.func_184212_Q().func_187225_a(em.G)).booleanValue();
  }
  
  protected void a(BufferBuilder paramBufferBuilder, String paramString, GeoBone paramGeoBone) {
    try {
      if (Minecraft.func_71410_x().func_147113_T())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    String str = paramString;
    byte b = -1;
    try {
      switch (str.hashCode()) {
        case 3198432:
          if (str.equals("head"))
            b = 0; 
          break;
        case 2120576361:
          if (str.equals("backHair"))
            b = 1; 
          break;
        case -1870254695:
          if (str.equals("sideHairR"))
            b = 2; 
          break;
        case -1870254701:
          if (str.equals("sideHairL"))
            b = 3; 
          break;
        case -345841663:
          if (str.equals("frontHairL"))
            b = 4; 
          break;
        case -345841657:
          if (str.equals("frontHairR"))
            b = 5; 
          break;
        case -1548738978:
          if (str.equals("offhand"))
            b = 6; 
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      double d;
      float f;
      eb eb;
      ItemStack itemStack;
      switch (b) {
        case 0:
          this.r = paramGeoBone.getRotationX();
          break;
        case 1:
          try {
            if (a())
              break; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          d = (this.r / gc.c(45.0F));
          f = (float)b6.b(0.0D, 0.75D, d);
          paramGeoBone.setPositionZ(f);
          paramGeoBone.setPositionY(f);
          paramGeoBone.setRotationX(-this.r);
          break;
        case 2:
        case 3:
          try {
            if (a())
              break; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          d = (this.r / gc.c(45.0F));
          f = (float)b6.b(0.0D, 1.2999999523162842D, d);
          paramGeoBone.setPositionZ(-f);
          paramGeoBone.setPositionY(f);
        case 4:
        case 5:
          try {
            if (a())
              break; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          paramGeoBone.setRotationX(-this.r);
          break;
        case 6:
          eb = (eb)this.j;
          itemStack = (ItemStack)this.j.func_184212_Q().func_187225_a(eb.ag);
          try {
            if (itemStack.equals(ItemStack.field_190927_a))
              break; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          try {
            if (eb.Z != 1.0F)
              break; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          GlStateManager.func_179094_E();
          Tessellator.func_178181_a().func_78381_a();
          p.a(IGeoRenderer.MATRIX_STACK, paramGeoBone);
          GlStateManager.func_179114_b(90.0F, 1.0F, 0.0F, 0.0F);
          GlStateManager.func_179152_a(eb.aa, eb.aa, eb.aa);
          Minecraft.func_71410_x().func_175597_ag().func_178099_a((EntityLivingBase)this.j, itemStack, ItemCameraTransforms.TransformType.THIRD_PERSON_RIGHT_HAND);
          d_.n.func_181668_a(7, DefaultVertexFormats.field_181712_l);
          func_110776_a(Objects.<ResourceLocation>requireNonNull(getEntityTexture((EntityLivingBase)this.j)));
          GlStateManager.func_179121_F();
          break;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\dp.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */