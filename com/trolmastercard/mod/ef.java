package com.trolmastercard.sexmod;

import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.math.Vec3d;

public class ef {
  public static void a(BufferBuilder paramBufferBuilder, Tessellator paramTessellator, Minecraft paramMinecraft, b paramb) {
    Vec3d[] arrayOfVec3d1 = { new Vec3d(-paramb.f, -paramb.a, 0.0D), new Vec3d(-paramb.f, paramb.a, 0.0D), new Vec3d(paramb.f, paramb.a, 0.0D), new Vec3d(paramb.f, -paramb.a, 0.0D) };
    Vec3d vec3d1 = new Vec3d(0.0D, 0.0D, -paramb.g);
    Vec3d vec3d2 = ck.a(vec3d1.func_72432_b(), paramb.e);
    Vec3d[] arrayOfVec3d2 = new Vec3d[4];
    System.arraycopy(arrayOfVec3d1, 0, arrayOfVec3d2, 0, 4);
    ArrayList<Vec3d[]> arrayList = new ArrayList();
    float f = paramMinecraft.field_71439_g.field_70173_aa + paramMinecraft.func_184121_ak();
    byte b1;
    for (b1 = 0; b1 <= paramb.c; b1++) {
      Vec3d[] arrayOfVec3d = new Vec3d[4];
      float f1 = 1.0F - b1 / paramb.c;
      for (byte b2 = 0; b2 < 4; b2++) {
        Vec3d vec3d = arrayOfVec3d1[b2];
        arrayOfVec3d[b2] = (new Vec3d(vec3d.field_72450_a * f1, vec3d.field_72448_b, vec3d.field_72449_c)).func_178787_e(vec3d2);
      } 
      arrayList.add(arrayOfVec3d);
      vec3d1 = ck.a(vec3d1, paramb.i.a(b1, f), paramb.b.a(b1, f), paramb.d.a(b1, f));
      vec3d2 = vec3d2.func_178787_e(vec3d1);
    } 
    paramBufferBuilder.func_181668_a(7, DefaultVertexFormats.field_181706_f);
    a(paramBufferBuilder, arrayOfVec3d2, arrayList.get(0), paramb.h);
    for (b1 = 0; b1 < paramb.c - 1; b1++) {
      Vec3d[] arrayOfVec3d3 = arrayList.get(b1);
      Vec3d[] arrayOfVec3d4 = arrayList.get(b1 + 1);
      a(paramBufferBuilder, arrayOfVec3d3, arrayOfVec3d4, paramb.h);
    } 
    paramTessellator.func_78381_a();
  }
  
  static float a(float paramFloat1, float paramFloat2, float paramFloat3, int paramInt, float paramFloat4) {
    return (float)(Math.sin((paramFloat1 * paramFloat2 + paramFloat3 * paramInt)) * paramFloat4);
  }
  
  static void a(BufferBuilder paramBufferBuilder, Vec3d[] paramArrayOfVec3d1, Vec3d[] paramArrayOfVec3d2, gv paramgv) {
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d1[1]).field_72450_a, (paramArrayOfVec3d1[1]).field_72448_b, (paramArrayOfVec3d1[1]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d1[2]).field_72450_a, (paramArrayOfVec3d1[2]).field_72448_b, (paramArrayOfVec3d1[2]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d2[2]).field_72450_a, (paramArrayOfVec3d2[2]).field_72448_b, (paramArrayOfVec3d2[2]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d2[1]).field_72450_a, (paramArrayOfVec3d2[1]).field_72448_b, (paramArrayOfVec3d2[1]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d1[0]).field_72450_a, (paramArrayOfVec3d1[0]).field_72448_b, (paramArrayOfVec3d1[0]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d1[1]).field_72450_a, (paramArrayOfVec3d1[1]).field_72448_b, (paramArrayOfVec3d1[1]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d2[1]).field_72450_a, (paramArrayOfVec3d2[1]).field_72448_b, (paramArrayOfVec3d2[1]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d2[0]).field_72450_a, (paramArrayOfVec3d2[0]).field_72448_b, (paramArrayOfVec3d2[0]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d1[2]).field_72450_a, (paramArrayOfVec3d1[2]).field_72448_b, (paramArrayOfVec3d1[2]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d1[3]).field_72450_a, (paramArrayOfVec3d1[3]).field_72448_b, (paramArrayOfVec3d1[3]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d2[3]).field_72450_a, (paramArrayOfVec3d2[3]).field_72448_b, (paramArrayOfVec3d2[3]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d2[2]).field_72450_a, (paramArrayOfVec3d2[2]).field_72448_b, (paramArrayOfVec3d2[2]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d1[0]).field_72450_a, (paramArrayOfVec3d1[0]).field_72448_b, (paramArrayOfVec3d1[0]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d1[3]).field_72450_a, (paramArrayOfVec3d1[3]).field_72448_b, (paramArrayOfVec3d1[3]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d2[3]).field_72450_a, (paramArrayOfVec3d2[3]).field_72448_b, (paramArrayOfVec3d2[3]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
    paramBufferBuilder.func_181662_b((paramArrayOfVec3d2[0]).field_72450_a, (paramArrayOfVec3d2[0]).field_72448_b, (paramArrayOfVec3d2[0]).field_72449_c).func_181669_b(paramgv.a, paramgv.d, paramgv.c, paramgv.b).func_181675_d();
  }
  
  public static class b {
    public gv h;
    
    public float e;
    
    public int c;
    
    public float g;
    
    public ef.a i;
    
    public ef.a b;
    
    public ef.a d;
    
    public float f;
    
    public float a;
    
    public b(gv param1gv, float param1Float1, int param1Int, float param1Float2, ef.a param1a1, ef.a param1a2, ef.a param1a3, float param1Float3, float param1Float4) {
      this.h = param1gv;
      this.e = param1Float1;
      this.c = param1Int;
      this.g = param1Float2;
      this.i = param1a1;
      this.b = param1a2;
      this.d = param1a3;
      this.f = param1Float3;
      this.a = param1Float4;
    }
    
    public b a() {
      return new b(this.h, this.e, this.c, this.g, this.i, this.b, this.d, this.f, this.a);
    }
  }
  
  @FunctionalInterface
  public static interface a {
    float a(int param1Int, float param1Float);
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\ef.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */