package com.trolmastercard.sexmod;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.pathfinding.PathNavigate;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public abstract class f extends EntityAIBase {
  public em d;
  
  public EntityPlayer a;
  
  public PathNavigate c;
  
  public EntityDataManager e;
  
  public a f = a.IDLE;
  
  public static final double g = 0.5D;
  
  public static final double h = 0.7D;
  
  public static final int b = 60;
  
  public f(em paramem) {
    this.d = paramem;
    this.c = paramem.func_70661_as();
    this.e = paramem.func_184212_Q();
  }
  
  protected void c() {
    BlockPos blockPos;
    byte b = 0;
    do {
      blockPos = this.a.func_180425_c().func_177982_a(r.f.nextInt(10), 0, r.f.nextInt(10));
    } while (++b < 20 && !this.d.func_184595_k(blockPos.func_177958_n(), blockPos.func_177956_o(), blockPos.func_177952_p()));
    try {
      if (b >= 20)
        this.d.func_70107_b(this.a.field_70165_t, this.a.field_70163_u, this.a.field_70161_v); 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    this.d.field_70159_w = 0.0D;
    this.d.field_70181_x = 0.0D;
    this.d.field_70179_y = 0.0D;
  }
  
  protected double b() {
    double d1;
    em.a a1;
    float f1 = this.d.func_70032_d((Entity)this.a);
    if (this.a.func_70051_ag()) {
      d1 = 0.7D;
      a1 = em.a.RUN;
    } else {
      d1 = 0.5D;
      a1 = em.a.WALK;
    } 
    double d2 = Math.floor((f1 / 5.0F)) * 0.2D;
    d1 += d2;
    if (this.d.func_70090_H()) {
      d1 *= 60.0D;
      a1 = em.a.WALK;
    } 
    this.c.func_75489_a(d1);
    this.d.a(a1);
    return d1;
  }
  
  public void func_75251_c() {
    this.c.func_75499_g();
    this.f = a.IDLE;
    this.d.b(fp.NULL);
    this.e.func_187227_b(em.v, "");
    this.c = null;
    this.e = null;
    this.a = null;
  }
  
  public boolean func_75250_a() {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    return !((String)this.d.func_184212_Q().func_187225_a(em.v)).equals("");
  }
  
  public boolean func_75253_b() {
    String str = (String)this.e.func_187225_a(em.v);
    try {
      if (!str.equals(""))
        try {
          if (this.d.field_70170_p.func_152378_a(UUID.fromString(str)) != null);
        } catch (RuntimeException runtimeException) {
          throw b(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    return false;
  }
  
  public void func_75249_e() {
    this.c = this.d.func_70661_as();
    this.e = this.d.func_184212_Q();
    this.a = this.d.field_70170_p.func_152378_a(UUID.fromString((String)this.e.func_187225_a(em.v)));
  }
  
  public void func_75246_d() {
    try {
      this.f = a();
      if (this.d.o != null) {
        try {
        
        } catch (RuntimeException runtimeException) {
          throw b(null);
        } 
        this.d.o.a = (this.f == a.IDLE);
      } 
    } catch (RuntimeException runtimeException) {
      throw b(null);
    } 
    a(this.f);
  }
  
  protected abstract a a();
  
  protected abstract void a(a parama);
  
  @SubscribeEvent
  public void a(LivingDeathEvent paramLivingDeathEvent) {
    if (paramLivingDeathEvent.getEntityLiving() instanceof em) {
      em em1 = (em)paramLivingDeathEvent.getEntityLiving();
      try {
        if (!((String)em1.func_184212_Q().func_187225_a(em.v)).equals(""))
          paramLivingDeathEvent.setCanceled(true); 
      } catch (RuntimeException runtimeException) {
        throw b(null);
      } 
    } 
  }
  
  private static RuntimeException b(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
  
  public enum a {
    ATTACK, FOLLOW, IDLE, RIDE, DOWNED;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\f.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */