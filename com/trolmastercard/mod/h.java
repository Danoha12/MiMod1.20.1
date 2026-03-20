package com.trolmastercard.sexmod;

import net.minecraft.entity.Entity;

public class h extends f {
  int j = 0;
  
  int i = 0;
  
  public h(em paramem) {
    super(paramem);
  }
  
  public void func_75251_c() {
    super.func_75251_c();
    this.d.field_70747_aH = 0.02F;
  }
  
  protected f.a a() {
    float f1 = this.d.func_70032_d((Entity)this.a);
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    boolean bool = (f1 > 5.0F) ? true : false;
    try {
      if (this.d.ae() == null)
        try {
          if (!bool)
            try {
              if (this.f == f.a.FOLLOW)
                if (++this.j > 60) {
                  bool = false;
                  this.j = 0;
                } else {
                  bool = true;
                }  
            } catch (RuntimeException runtimeException) {
              throw a(null);
            }  
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (bool)
        return f.a.FOLLOW; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return f.a.IDLE;
  }
  
  protected void a(f.a parama) {
    double d;
    switch (a.a[parama.ordinal()]) {
      case 1:
        d = this.d.func_70032_d((Entity)this.a);
        try {
          if (this.c.func_111269_d() > d) {
            this.c.func_75499_g();
            this.c.func_75497_a((Entity)this.a, 0.5D);
          } else {
            c();
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        this.i = 300;
        b();
        break;
      case 2:
        b();
        break;
    } 
  }
  
  protected double b() {
    float f1 = this.d.func_70032_d((Entity)this.a);
    float f2 = 0.02F;
    double d = Math.min(0.7D, Math.floor((f1 / 3.0F)) * 0.05D);
    f2 = (float)(f2 + d);
    this.d.field_70747_aH = f2;
    return f2;
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\h.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */