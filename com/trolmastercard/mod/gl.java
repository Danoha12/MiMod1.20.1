package com.trolmastercard.sexmod;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class gl<K, V> {
  private final HashMap<K, V> b = new HashMap<>();
  
  private final HashMap<V, K> a = new HashMap<>();
  
  public void a(K paramK, V paramV) {
    V v = this.b.put(paramK, paramV);
    this.a.remove(v);
    this.a.put(paramV, paramK);
  }
  
  public V c(K paramK) {
    return this.b.get(paramK);
  }
  
  public K b(V paramV) {
    return this.a.get(paramV);
  }
  
  public int e() {
    return this.b.size();
  }
  
  public void a(K paramK) {
    V v = this.b.get(paramK);
    try {
      if (v != null) {
        this.b.remove(paramK);
        this.a.remove(v);
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public Set<Map.Entry<K, V>> c() {
    return this.b.entrySet();
  }
  
  public Set<K> a() {
    return this.b.keySet();
  }
  
  public Set<V> d() {
    return this.a.keySet();
  }
  
  public void b() {
    this.a.clear();
    this.b.clear();
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gl.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */