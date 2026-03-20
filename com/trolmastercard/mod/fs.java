package com.trolmastercard.sexmod;

import java.util.HashMap;
import java.util.UUID;

public class fs {
  static HashMap<UUID, em> a = new HashMap<>();
  
  public static void b(em paramem) {
    a.put(paramem.f(), paramem);
  }
  
  public static void a(em paramem) {
    a.remove(paramem.f());
  }
  
  public static void a() {
    a.clear();
  }
  
  public static em a(UUID paramUUID) {
    return a.get(paramUUID);
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fs.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */