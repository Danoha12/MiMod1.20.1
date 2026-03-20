package com.trolmastercard.sexmod;

public class e1 {
  public static final e1 a = new e1(0, 0);
  
  public int c;
  
  public int b;
  
  public e1(int paramInt1, int paramInt2) {
    this.c = paramInt1;
    this.b = paramInt2;
  }
  
  public float a(int paramInt1, int paramInt2) {
    float f1 = (paramInt1 - this.c);
    float f2 = (paramInt2 - this.b);
    return (float)Math.sqrt((f1 * f1 + f2 * f2));
  }
  
  public String toString() {
    return String.format("(%s, %s)", new Object[] { Integer.valueOf(this.c), Integer.valueOf(this.b) });
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\e1.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */