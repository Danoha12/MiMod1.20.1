package com.trolmastercard.sexmod;

import java.nio.FloatBuffer;
import javax.vecmath.Matrix4f;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.BufferUtils;
import software.bernie.geckolib3.geo.render.built.GeoBone;
import software.bernie.geckolib3.util.MatrixStack;

public class p {
  public static final float[] b = new float[16];
  
  public static final FloatBuffer c = BufferUtils.createFloatBuffer(16);
  
  private static final Matrix4f a = new Matrix4f();
  
  public static void a(MatrixStack paramMatrixStack, GeoBone paramGeoBone) {
    a.set(paramMatrixStack.getModelMatrix());
    a.transpose();
    a(b, a);
    c.clear();
    c.put(b);
    c.flip();
    GlStateManager.func_179110_a(c);
    GlStateManager.func_179109_b(paramGeoBone.rotationPointX / 16.0F, paramGeoBone.rotationPointY / 16.0F, paramGeoBone.rotationPointZ / 16.0F);
  }
  
  public static void a(float[] paramArrayOffloat, Matrix4f paramMatrix4f) {
    paramArrayOffloat[0] = paramMatrix4f.m00;
    paramArrayOffloat[1] = paramMatrix4f.m01;
    paramArrayOffloat[2] = paramMatrix4f.m02;
    paramArrayOffloat[3] = paramMatrix4f.m03;
    paramArrayOffloat[4] = paramMatrix4f.m10;
    paramArrayOffloat[5] = paramMatrix4f.m11;
    paramArrayOffloat[6] = paramMatrix4f.m12;
    paramArrayOffloat[7] = paramMatrix4f.m13;
    paramArrayOffloat[8] = paramMatrix4f.m20;
    paramArrayOffloat[9] = paramMatrix4f.m21;
    paramArrayOffloat[10] = paramMatrix4f.m22;
    paramArrayOffloat[11] = paramMatrix4f.m23;
    paramArrayOffloat[12] = paramMatrix4f.m30;
    paramArrayOffloat[13] = paramMatrix4f.m31;
    paramArrayOffloat[14] = paramMatrix4f.m32;
    paramArrayOffloat[15] = paramMatrix4f.m33;
  }
  
  public static Matrix4f a(Matrix4f paramMatrix4f1, Matrix4f paramMatrix4f2) {
    Matrix4f matrix4f = (Matrix4f)paramMatrix4f2.clone();
    matrix4f.mul(paramMatrix4f1);
    return matrix4f;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\p.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */