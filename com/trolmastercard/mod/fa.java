package com.trolmastercard.sexmod;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.vecmath.Tuple3f;
import javax.vecmath.Vector2f;
import javax.vecmath.Vector3f;
import javax.vecmath.Vector4d;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.math.Vec3d;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.renderers.geo.GeoItemRenderer;
import software.bernie.geckolib3.renderers.geo.IGeoRenderer;

public class fa extends GeoItemRenderer<hy> {
  private static final ResourceLocation c = new ResourceLocation("textures/entity/endercrystal/endercrystal.png");
  
  private final e8 q = new e8();
  
  static final float p = 10.0F;
  
  static final float f = 1.5F;
  
  static final float m = 0.175F;
  
  static final float r = 0.1F;
  
  static final float g = 0.04F;
  
  static final float d = 8.0F;
  
  static final float i = 6.0F;
  
  static final float a = 1.3F;
  
  static final Vector2f[] l = new Vector2f[] { new Vector2f(1.0F, 0.0F), new Vector2f(0.0F, 1.0F), new Vector2f(0.0F, 0.0F), new Vector2f(0.5F, 0.5F), new Vector2f(0.75F, 0.25F), new Vector2f(0.25F, 0.75F), new Vector2f(0.25F, 0.75F) };
  
  static boolean o = false;
  
  Minecraft e = Minecraft.func_71410_x();
  
  Vector2f j;
  
  double b = 0.0D;
  
  EntityPlayer k;
  
  ItemStack h;
  
  static HashMap<ItemStack, Vector3f> n = new HashMap<>();
  
  public fa() {
    super(new bc());
  }
  
  public static boolean b() {
    return o;
  }
  
  public static void a() {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    o = !o;
  }
  
  public void a(hy paramhy, ItemStack paramItemStack) {
    EntityPlayer entityPlayer = null;
    for (EntityPlayer entityPlayer1 : this.e.field_71441_e.field_73010_i) {
      if (entityPlayer1.field_71071_by.field_70462_a.contains(paramItemStack)) {
        entityPlayer = entityPlayer1;
        break;
      } 
      if (entityPlayer1.field_71071_by.field_184439_c.contains(paramItemStack)) {
        entityPlayer = entityPlayer1;
        break;
      } 
    } 
    if (entityPlayer != null) {
      double d1 = entityPlayer.field_70165_t - entityPlayer.field_70142_S;
      double d2 = entityPlayer.field_70161_v - entityPlayer.field_70136_U;
      double d3 = 0.017453292519943295D * entityPlayer.field_70177_z;
      this.j = new Vector2f((float)(d1 * Math.cos(d3) + d2 * Math.sin(d3)), (float)(-d1 * Math.sin(d3) + d2 * Math.cos(d3)));
    } else {
      this.j = new Vector2f(0.0F, 0.0F);
    } 
    try {
      if (!Minecraft.func_71410_x().func_147113_T())
        this.b = ((Minecraft.func_71410_x()).field_71439_g.field_70173_aa + this.e.func_184121_ak()); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.h = paramItemStack;
    this.k = entityPlayer;
    super.render(paramhy, paramItemStack);
  }
  
  public void renderRecursively(BufferBuilder paramBufferBuilder, GeoBone paramGeoBone, float paramFloat1, float paramFloat2, float paramFloat3, float paramFloat4) {
    if ("staff".equals(paramGeoBone.getName())) {
      GlStateManager.func_179094_E();
      Tessellator.func_178181_a().func_78381_a();
      p.a(IGeoRenderer.MATRIX_STACK, paramGeoBone);
      GlStateManager.func_179137_b(0.0D, 1.5D + 0.001D * Math.sin(0.005D * this.b) + 0.001D, 0.0D);
      Vector3f vector3f = n.get(this.h);
      GlStateManager.func_179139_a(d(), d(), d());
      if (vector3f == null)
        vector3f = new Vector3f(0.0F, 0.0F, 0.0F); 
      try {
      
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      vector3f.add((Tuple3f)new Vector3f(this.j.x, (this.k == null) ? 0.0F : (float)(this.k.field_70163_u - this.k.field_70137_T), this.j.y));
      GlStateManager.func_179114_b(vector3f.z * 10.0F, 1.0F, 0.0F, 0.0F);
      GlStateManager.func_179114_b(vector3f.x * 10.0F, 0.0F, 1.0F, 0.0F);
      GlStateManager.func_179114_b(-vector3f.y * 10.0F, 0.0F, 0.0F, 1.0F);
      GlStateManager.func_179114_b((float)(this.b * 0.10000000149011612D), 1.0F, 1.0F, 1.0F);
      n.put(this.h, vector3f);
      this.e.func_110434_K().func_110577_a(c);
      this.q.func_78088_a((Entity)(Minecraft.func_71410_x()).field_71439_g, 0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.0625F);
      GlStateManager.func_179121_F();
      if (this.k != null)
        c(); 
      this.e.func_110434_K().func_110577_a((new bc()).a(null));
      paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181712_l);
    } 
    super.renderRecursively(paramBufferBuilder, paramGeoBone, paramFloat1, paramFloat2, paramFloat3, paramFloat4);
  }
  
  void c() {
    ArrayList<Integer> arrayList = new ArrayList();
    ArrayList<Vec3d> arrayList1 = new ArrayList();
    for (Vector4d vector4d : ff.aY) {
      arrayList.add(Integer.valueOf((int)vector4d.getW()));
      arrayList1.add(new Vec3d(vector4d.getX(), vector4d.getY(), vector4d.getZ()));
    } 
    try {
      if (arrayList.size() == 0)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (o) {
        a(arrayList, arrayList1);
      } else {
        a(arrayList);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  void a(List<Integer> paramList, List<Vec3d> paramList1) {
    for (byte b = 0; b < paramList.size(); b++) {
      float f1 = b6.a(this.k.field_70758_at, this.k.field_70759_as, this.e.func_184121_ak());
      float f2 = b6.a(this.k.field_70127_C, this.k.field_70125_A, this.e.func_184121_ak());
      Vec3d vec3d1 = b6.a(new Vec3d(this.k.field_70169_q, this.k.field_70167_r + this.k.func_70047_e(), this.k.field_70166_s), this.k.func_174791_d().func_72441_c(0.0D, this.k.func_70047_e(), 0.0D), this.e.func_184121_ak());
      Vec3d vec3d2 = vec3d1.func_178788_d(paramList1.get(b));
      vec3d2 = ck.a(vec3d2, -f2, f1);
      double d1 = Math.abs(vec3d2.field_72450_a) + Math.abs(vec3d2.field_72449_c) + Math.abs(vec3d2.field_72448_b);
      double d2 = -vec3d2.field_72450_a / d1;
      double d3 = -vec3d2.field_72448_b / d1;
      double d4 = vec3d2.field_72449_c / d1;
      d2 = a(d2);
      d3 = a(d3);
      d4 = a(d4);
      d2 *= 1.2999999523162842D;
      d3 *= 1.2999999523162842D;
      d4 *= 1.2999999523162842D;
      b(((Integer)paramList.get(b)).intValue(), (float)d2, (float)d3, (float)d4);
    } 
  }
  
  void a(List<Integer> paramList) {
    float f1 = 1.0F / paramList.size();
    float f2 = 0.0F;
    for (byte b = 0; b < paramList.size(); b++) {
      f2 += f1;
      a(((Integer)paramList.get(b)).intValue(), 1.0F - f2, 0.0F + f2, (float)b6.b(0.800000011920929D, 1.2000000476837158D, b / paramList.size()));
    } 
  }
  
  double a(double paramDouble) {
    return paramDouble * Math.sqrt(1.0D - paramDouble * paramDouble / 2.0D);
  }
  
  double d() {
    return 0.17499999701976776D + 0.025D * Math.sin(0.005D * this.b) + 0.025D;
  }
  
  void a(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3) {
    a(new ItemStack(Blocks.field_150325_L, 1, paramInt), paramFloat1, paramFloat2, paramFloat3);
  }
  
  void b(int paramInt, float paramFloat1, float paramFloat2, float paramFloat3) {
    b(new ItemStack(Blocks.field_150325_L, 1, paramInt), paramFloat1, paramFloat2, paramFloat3);
  }
  
  void b(ItemStack paramItemStack, float paramFloat1, float paramFloat2, float paramFloat3) {
    GlStateManager.func_179094_E();
    GlStateManager.func_179137_b(0.0D, 1.5D + 0.001D * Math.sin(0.005D * this.b) + 0.001D, 0.0D);
    GlStateManager.func_179152_a(0.04F, 0.04F, 0.04F);
    GlStateManager.func_179109_b(paramFloat1 * 6.0F, paramFloat2 * 6.0F, paramFloat3 * 6.0F);
    this.e.func_175597_ag().func_178099_a((EntityLivingBase)(Minecraft.func_71410_x()).field_71439_g, paramItemStack, ItemCameraTransforms.TransformType.NONE);
    GlStateManager.func_179121_F();
  }
  
  void a(ItemStack paramItemStack, float paramFloat1, float paramFloat2, float paramFloat3) {
    GlStateManager.func_179094_E();
    GlStateManager.func_179137_b(0.0D, 1.5D + 0.001D * Math.sin(0.005D * this.b) + 0.001D, 0.0D);
    GlStateManager.func_179152_a(0.04F, 0.04F, 0.04F);
    GlStateManager.func_179114_b((float)(this.b * 8.0D * paramFloat3), 0.0F, paramFloat1, paramFloat2);
    GlStateManager.func_179109_b(6.0F, 0.0F, 0.0F);
    this.e.func_175597_ag().func_178099_a((EntityLivingBase)(Minecraft.func_71410_x()).field_71439_g, paramItemStack, ItemCameraTransforms.TransformType.NONE);
    GlStateManager.func_179121_F();
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fa.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */