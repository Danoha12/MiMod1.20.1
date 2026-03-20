package com.trolmastercard.sexmod;

public class f7 {
  public static final f7 d = new f7(0.0F, 0.0F, 0.0F);
  
  public float a;
  
  public float c;
  
  public float b;
  
  public f7(float paramFloat1, float paramFloat2, float paramFloat3) {
    this.a = paramFloat1;
    this.c = paramFloat2;
    this.b = paramFloat3;
  }
  
  public f7 b(f7 paramf7) {
    return new f7(this.a - paramf7.a, this.c - paramf7.c, this.b - paramf7.b);
  }
  
  public f7 a(f7 paramf7) {
    return new f7(this.a + paramf7.a, this.c + paramf7.c, this.b + paramf7.b);
  }
  
  public f7 a(float paramFloat) {
    return new f7(this.a * paramFloat, this.c * paramFloat, this.b * paramFloat);
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\f7.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */