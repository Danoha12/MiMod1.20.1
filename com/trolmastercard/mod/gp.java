package com.trolmastercard.sexmod;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class gp extends ItemFishingRod {
  public static final gp a = new gp();
  
  public gp() {
    func_77656_e(64);
    func_77625_d(1);
    func_185043_a(new ResourceLocation("cast"), new a());
  }
  
  public static void a() {
    a.setRegistryName("sexmod", "luna_rod");
    a.func_77655_b("luna_rod");
    MinecraftForge.EVENT_BUS.register(gp.class);
  }
  
  @SubscribeEvent
  public static void a(RegistryEvent.Register<Item> paramRegister) {
    paramRegister.getRegistry().register((IForgeRegistryEntry)a);
  }
  
  @SideOnly(Side.CLIENT)
  @SubscribeEvent
  public static void a(ModelRegistryEvent paramModelRegistryEvent) {
    ModelLoader.setCustomModelResourceLocation((Item)a, 0, new ModelResourceLocation("fishing_rod"));
  }
  
  public ActionResult<ItemStack> a(World paramWorld, eb parameb, EnumHand paramEnumHand) {
    ItemStack itemStack = parameb.func_184586_b(paramEnumHand);
    if (parameb.av != null) {
      int i = parameb.av.c();
      itemStack.func_77972_a(i, (EntityLivingBase)parameb);
      parameb.func_184609_a(paramEnumHand);
      paramWorld.func_184148_a((EntityPlayer)null, parameb.field_70165_t, parameb.field_70163_u, parameb.field_70161_v, SoundEvents.field_193780_J, SoundCategory.NEUTRAL, 1.0F, 0.4F / (field_77697_d.nextFloat() * 0.4F + 0.8F));
    } else {
      paramWorld.func_184148_a((EntityPlayer)null, parameb.field_70165_t, parameb.field_70163_u, parameb.field_70161_v, SoundEvents.field_187612_G, SoundCategory.NEUTRAL, 0.5F, 0.4F / (field_77697_d.nextFloat() * 0.4F + 0.8F));
      if (!paramWorld.field_72995_K) {
        gi.b = parameb;
        double d = parameb.func_174791_d().func_72438_d(new Vec3d(parameb.ai.func_177958_n(), parameb.ai.func_177956_o(), parameb.ai.func_177952_p()));
        gi gi = new gi(paramWorld, parameb, d * eb.ap);
        int i = EnchantmentHelper.func_191528_c(itemStack);
        try {
          if (i > 0)
            gi.b(i); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        int j = EnchantmentHelper.func_191529_b(itemStack);
        try {
          if (j > 0)
            gi.a(j); 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        paramWorld.func_72838_d(gi);
      } 
      parameb.func_184609_a(paramEnumHand);
    } 
    return new ActionResult(EnumActionResult.SUCCESS, itemStack);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
  
  class a implements IItemPropertyGetter {
    @SideOnly(Side.CLIENT)
    public float func_185085_a(ItemStack param1ItemStack, @Nullable World param1World, @Nullable EntityLivingBase param1EntityLivingBase) {
      try {
        if (param1EntityLivingBase == null)
          return 0.0F; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (!(param1EntityLivingBase instanceof eb))
          return 0.0F; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
      
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      return ((Boolean)param1EntityLivingBase.func_184212_Q().func_187225_a(eb.af)).booleanValue() ? 1.0F : 0.0F;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gp.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */