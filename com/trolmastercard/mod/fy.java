package com.trolmastercard.sexmod;

import net.minecraft.entity.Entity;

public enum fy {
  JENNY((Class)ex.class, 177013, (Class)es.class, 12388645),
  ELLIE((Class)el.class, 228922, (Class)ee.class, 46348348),
  BIA((Class)e0.class, 230053, (Class)eg.class, 65456415),
  SLIME((Class)fn.class, 168597, (Class)ec.class, 54816432),
  BEE((Class)fz.class, 4663354, (Class)e9.class, 48648638),
  ALLIE((Class)ev.class, 5614613, (Class)e5.class, 64867483),
  LUNA((Class)eb.class, 6816463, (Class)ed.class, 81234824),
  KOBOLD((Class)ff.class, 5648456, (Class)e7.class, 62484851, true),
  GOBLIN((Class)e3.class, 4567275, (Class)eq.class, 6584344, true),
  GALATH((Class)f_.class, 314351, (Class)er.class, 652535516),
  MANGLELIE((Class)f8.class, 618151);
  
  public final int npcID;
  
  public final int playerID;
  
  public final Class<? extends em> npcClass;
  
  public final Class<? extends ei> playerClass;
  
  public final boolean isNpcOnly;
  
  public final int editorID;
  
  public final boolean hasSpecifics;
  
  fy(Class<? extends em> paramClass, int paramInt1, Class<? extends ei> paramClass1, int paramInt2, boolean paramBoolean) {
    this.npcID = paramInt1;
    this.playerID = paramInt2;
    this.npcClass = paramClass;
    this.playerClass = paramClass1;
    this.isNpcOnly = false;
    this.hasSpecifics = paramBoolean;
    this.editorID = r.b++;
  }
  
  fy(Class<? extends em> paramClass, int paramInt1, Class<? extends ei> paramClass1, int paramInt2) {
    this.npcID = paramInt1;
    this.playerID = paramInt2;
    this.npcClass = paramClass;
    this.playerClass = paramClass1;
    this.isNpcOnly = false;
    this.hasSpecifics = false;
    this.editorID = r.b++;
  }
  
  fy(Class<? extends em> paramClass, int paramInt1) {
    this.npcID = paramInt1;
    this.npcClass = paramClass;
    this.isNpcOnly = true;
    this.hasSpecifics = false;
    this.editorID = r.b++;
    this.playerClass = null;
    this.playerID = 0;
  }
  
  public static fy a(String paramString) {
    for (fy fy1 : values()) {
      try {
        if (fy1.toString().equalsIgnoreCase(paramString))
          return fy1; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    } 
    return JENNY;
  }
  
  public static fy a(Entity paramEntity) {
    try {
      if (!(paramEntity instanceof em))
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    em em = (em)paramEntity;
    Class<?> clazz = em.getClass();
    for (fy fy1 : values()) {
      try {
        if (clazz.equals(fy1.npcClass))
          return fy1; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (clazz.equals(fy1.playerClass))
          return fy1; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    } 
    return null;
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */