package com.trolmastercard.sexmod;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

public class ep {
  static final int c = 30;
  
  static final int k = 6;
  
  static final int f = 6;
  
  static final float b = 0.15F;
  
  List<an> g = new ArrayList<>();
  
  final int a;
  
  final ar i;
  
  final b8 d;
  
  final em e;
  
  final float j;
  
  final float h;
  
  public ep(int paramInt, ar paramar, b8 paramb8, em paramem, float paramFloat1, float paramFloat2) {
    this.a = paramInt;
    this.i = paramar;
    this.d = paramb8;
    this.e = paramem;
    this.j = paramFloat1;
    this.h = paramFloat2;
  }
  
  void a(Minecraft paramMinecraft, Tessellator paramTessellator, BufferBuilder paramBufferBuilder, float paramFloat) {
    if (this.g.size() < this.a)
      for (byte b = 0; b < 6; b++) {
        Vec3d vec3d = this.i.a(this.e);
        this.g.add(new an((World)paramMinecraft.field_71441_e, this.d.a(this.e), new Vec3d(vec3d.field_72450_a + ((r.f.nextFloat() * 2.0F - 1.0F) * this.j), vec3d.field_72448_b + ((r.f.nextFloat() * 2.0F - 1.0F) * this.j), vec3d.field_72449_c + ((r.f.nextFloat() * 2.0F - 1.0F) * this.j))));
      }  
    GlStateManager.func_179129_p();
    GlStateManager.func_179118_c();
    Vec3d vec3d1 = b6.a(new Vec3d(paramMinecraft.field_71439_g.field_70142_S, paramMinecraft.field_71439_g.field_70137_T, paramMinecraft.field_71439_g.field_70136_U), paramMinecraft.field_71439_g.func_174791_d(), paramFloat);
    paramBufferBuilder.func_181668_a(9, DefaultVertexFormats.field_181706_f);
    b();
    Vec3d vec3d2 = null;
    for (an an : this.g) {
      Vec3d vec3d = b6.a(an.d, an.f, paramFloat);
      if (vec3d2 == null)
        vec3d2 = vec3d; 
      try {
        if (vec3d2.func_72438_d(vec3d) > this.h) {
          paramTessellator.func_78381_a();
          paramBufferBuilder.func_181668_a(9, DefaultVertexFormats.field_181706_f);
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      paramBufferBuilder.func_181662_b(vec3d.field_72450_a - vec3d1.field_72450_a, vec3d.field_72448_b - vec3d1.field_72448_b, vec3d.field_72449_c - vec3d1.field_72449_c).func_181669_b(255, 255, 255, 255).func_181675_d();
      vec3d2 = vec3d;
    } 
    paramTessellator.func_78381_a();
    GlStateManager.func_179089_o();
  }
  
  void a() {
    for (an an : this.g)
      an.a(); 
  }
  
  void b() {
    try {
      if (!this.g.isEmpty())
        try {
          if (this.g.size() > 1) {
            for (byte b = 1; b < this.g.size(); b++) {
              an an = this.g.get(b);
              Vec3d vec3d = an.f;
              int i = b - 1;
              while (true) {
                try {
                  if (i >= 0)
                    try {
                      if (vec3d.func_72438_d(((an)this.g.get(i)).f) < vec3d.func_72438_d(((an)this.g.get(i + 1)).f)) {
                        this.g.set(i + 1, this.g.get(i));
                        i--;
                        continue;
                      } 
                    } catch (RuntimeException runtimeException) {
                      throw a(null);
                    }  
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                break;
              } 
              this.g.set(i + 1, an);
            } 
            return;
          } 
          return;
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\ep.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */