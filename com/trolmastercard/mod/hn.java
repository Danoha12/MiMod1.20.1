package com.trolmastercard.sexmod;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.Vec3i;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.renderers.geo.GeoItemRenderer;

public class hn extends GeoItemRenderer<c7> {
  ItemStack a = null;
  
  public hn() {
    super(new f6());
  }
  
  public void a(c7 paramc7, ItemStack paramItemStack) {
    this.a = paramItemStack;
    super.render(paramc7, paramItemStack);
  }
  
  public void renderRecursively(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4) {
    String str = paramGeoBone.getName();
    if ("shell".equals(str)) {
      paramFloat1 = cp.b.getRed() / 255.0F;
      paramFloat2 = cp.b.getGreen() / 255.0F;
      paramFloat3 = cp.b.getBlue() / 255.0F;
    } 
    if ("colorSpots".equals(str)) {
      Vec3i vec3i = a(this.a).getMainColor();
      paramFloat1 = vec3i.func_177958_n() / 255.0F;
      paramFloat2 = vec3i.func_177956_o() / 255.0F;
      paramFloat3 = vec3i.func_177952_p() / 255.0F;
    } 
    super.renderRecursively(paramBufferBuilder, paramGeoBone, paramFloat1, paramFloat2, paramFloat3, paramFloat4);
  }
  
  EyeAndKoboldColor a(ItemStack paramItemStack) {
    return EyeAndKoboldColor.getColorByWoolId(paramItemStack.func_77960_j());
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\hn.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */