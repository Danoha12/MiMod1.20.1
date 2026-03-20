package com.trolmastercard.sexmod;

import java.util.ConcurrentModificationException;
import java.util.HashSet;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.opengl.GL11;

@SideOnly(Side.CLIENT)
public class gm {
  static final Vec3i e = new Vec3i(255, 0, 0);
  
  static final Vec3i g = new Vec3i(0, 255, 0);
  
  static final Vec3i d = new Vec3i(0, 0, 255);
  
  static final ResourceLocation b = new ResourceLocation("sexmod", "textures/mark.png");
  
  static HashSet<BlockPos> f = new HashSet<>();
  
  static Minecraft a = Minecraft.func_71410_x();
  
  static TextureManager c = Minecraft.func_71410_x().func_110434_K();
  
  public static void a() {
    f.clear();
  }
  
  public static boolean a(BlockPos paramBlockPos) {
    return f.contains(paramBlockPos);
  }
  
  public static void b() {
    Tessellator tessellator = Tessellator.func_178181_a();
    BufferBuilder bufferBuilder = tessellator.func_178180_c();
    Vec3d vec3d = b6.a(r.k, r.j, a.func_184121_ak());
    GlStateManager.func_179094_E();
    GlStateManager.func_179129_p();
    GlStateManager.func_179097_i();
    c.func_110577_a(b);
    GlStateManager.func_179137_b(-vec3d.field_72450_a, -vec3d.field_72448_b, -vec3d.field_72449_c);
    bufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181709_i);
    try {
      for (BlockPos blockPos : f) {
        Vec3i vec3i = b(blockPos);
        a(bufferBuilder, blockPos, vec3i.func_177958_n(), vec3i.func_177956_o(), vec3i.func_177952_p());
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {}
    tessellator.func_78381_a();
    GlStateManager.func_179126_j();
    GlStateManager.func_179089_o();
    GlStateManager.func_179121_F();
  }
  
  static Vec3i b(BlockPos paramBlockPos) {
    Block block = (Minecraft.func_71410_x()).field_71441_e.func_180495_p(paramBlockPos).func_177230_c();
    try {
      if (block instanceof net.minecraft.block.BlockBed)
        return d; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (block instanceof net.minecraft.block.BlockChest)
        return g; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    return e;
  }
  
  static void a(BufferBuilder paramBufferBuilder, BlockPos paramBlockPos, int paramInt1, int paramInt2, int paramInt3) {
    paramBufferBuilder.func_181662_b(paramBlockPos.func_177958_n(), (paramBlockPos.func_177956_o() + 1), paramBlockPos.func_177952_p()).func_187315_a(0.0D, 1.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((1 + paramBlockPos.func_177958_n()), (paramBlockPos.func_177956_o() + 1), paramBlockPos.func_177952_p()).func_187315_a(1.0D, 1.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((1 + paramBlockPos.func_177958_n()), paramBlockPos.func_177956_o(), paramBlockPos.func_177952_p()).func_187315_a(1.0D, 0.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b(paramBlockPos.func_177958_n(), paramBlockPos.func_177956_o(), paramBlockPos.func_177952_p()).func_187315_a(0.0D, 0.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b(paramBlockPos.func_177958_n(), (paramBlockPos.func_177956_o() + 1), (1 + paramBlockPos.func_177952_p())).func_187315_a(0.0D, 1.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((1 + paramBlockPos.func_177958_n()), (paramBlockPos.func_177956_o() + 1), (1 + paramBlockPos.func_177952_p())).func_187315_a(1.0D, 1.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((1 + paramBlockPos.func_177958_n()), paramBlockPos.func_177956_o(), (1 + paramBlockPos.func_177952_p())).func_187315_a(1.0D, 0.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b(paramBlockPos.func_177958_n(), paramBlockPos.func_177956_o(), (1 + paramBlockPos.func_177952_p())).func_187315_a(0.0D, 0.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((1 + paramBlockPos.func_177958_n()), (paramBlockPos.func_177956_o() + 1), paramBlockPos.func_177952_p()).func_187315_a(0.0D, 1.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((1 + paramBlockPos.func_177958_n()), (paramBlockPos.func_177956_o() + 1), (1 + paramBlockPos.func_177952_p())).func_187315_a(1.0D, 1.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((1 + paramBlockPos.func_177958_n()), paramBlockPos.func_177956_o(), (1 + paramBlockPos.func_177952_p())).func_187315_a(1.0D, 0.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((1 + paramBlockPos.func_177958_n()), paramBlockPos.func_177956_o(), paramBlockPos.func_177952_p()).func_187315_a(0.0D, 0.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b(paramBlockPos.func_177958_n(), (paramBlockPos.func_177956_o() + 1), paramBlockPos.func_177952_p()).func_187315_a(0.0D, 1.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b(paramBlockPos.func_177958_n(), (paramBlockPos.func_177956_o() + 1), (1 + paramBlockPos.func_177952_p())).func_187315_a(1.0D, 1.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b(paramBlockPos.func_177958_n(), paramBlockPos.func_177956_o(), (1 + paramBlockPos.func_177952_p())).func_187315_a(1.0D, 0.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b(paramBlockPos.func_177958_n(), paramBlockPos.func_177956_o(), paramBlockPos.func_177952_p()).func_187315_a(0.0D, 0.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b(paramBlockPos.func_177958_n(), paramBlockPos.func_177956_o(), (1 + paramBlockPos.func_177952_p())).func_187315_a(0.0D, 1.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((1 + paramBlockPos.func_177958_n()), paramBlockPos.func_177956_o(), (1 + paramBlockPos.func_177952_p())).func_187315_a(1.0D, 1.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((1 + paramBlockPos.func_177958_n()), paramBlockPos.func_177956_o(), paramBlockPos.func_177952_p()).func_187315_a(1.0D, 0.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b(paramBlockPos.func_177958_n(), paramBlockPos.func_177956_o(), paramBlockPos.func_177952_p()).func_187315_a(0.0D, 0.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b(paramBlockPos.func_177958_n(), (paramBlockPos.func_177956_o() + 1), (1 + paramBlockPos.func_177952_p())).func_187315_a(0.0D, 1.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((1 + paramBlockPos.func_177958_n()), (paramBlockPos.func_177956_o() + 1), (1 + paramBlockPos.func_177952_p())).func_187315_a(1.0D, 1.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b((1 + paramBlockPos.func_177958_n()), (paramBlockPos.func_177956_o() + 1), paramBlockPos.func_177952_p()).func_187315_a(1.0D, 0.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
    paramBufferBuilder.func_181662_b(paramBlockPos.func_177958_n(), (paramBlockPos.func_177956_o() + 1), paramBlockPos.func_177952_p()).func_187315_a(0.0D, 0.0D).func_181669_b(paramInt1, paramInt2, paramInt3, 255).func_181675_d();
  }
  
  public static void a(HashSet<BlockPos> paramHashSet) {
    f.addAll(paramHashSet);
  }
  
  public static void b(HashSet<BlockPos> paramHashSet) {
    f.removeAll(paramHashSet);
  }
  
  @SubscribeEvent
  public void a(RenderWorldLastEvent paramRenderWorldLastEvent) {
    GlStateManager.func_179142_g();
    GL11.glDisable(2896);
    ItemStack itemStack = a.field_71439_g.func_184586_b(EnumHand.MAIN_HAND);
    if (itemStack.func_77973_b() != hy.b)
      itemStack = a.field_71439_g.func_184586_b(EnumHand.OFF_HAND); 
    try {
      if (itemStack.func_77973_b() == hy.b)
        b(); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    GlStateManager.func_179145_e();
    GlStateManager.func_179126_j();
    GlStateManager.func_179141_d();
    GL11.glEnable(2896);
  }
  
  @SideOnly(Side.CLIENT)
  @SubscribeEvent
  public void a(TickEvent.ClientTickEvent paramClientTickEvent) {
    try {
      if (paramClientTickEvent.phase == TickEvent.Phase.START)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    EntityPlayerSP entityPlayerSP = (Minecraft.func_71410_x()).field_71439_g;
    try {
      if (entityPlayerSP == null)
        return; 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    r.k = r.j;
    r.j = entityPlayerSP.func_174791_d();
  }
  
  private static ConcurrentModificationException a(ConcurrentModificationException paramConcurrentModificationException) {
    return paramConcurrentModificationException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gm.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */