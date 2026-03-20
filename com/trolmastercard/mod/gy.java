package com.trolmastercard.sexmod;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class gy extends WorldSavedData {
  static final String a = "sexmod:customstaticgirlnames";
  
  static final HashMap<UUID, HashMap<fy, String>> b = new HashMap<>();
  
  public gy() {
    super("sexmod:customstaticgirlnames");
  }
  
  public gy(String paramString) {
    super("sexmod:customstaticgirlnames");
  }
  
  @SubscribeEvent
  public void a(WorldEvent.Save paramSave) {
    World world = paramSave.getWorld();
    world.func_175693_T().func_75745_a("sexmod:customstaticgirlnames", this);
    func_76185_a();
  }
  
  @SubscribeEvent
  public void a(WorldEvent.Load paramLoad) {
    World world = paramLoad.getWorld();
    world.func_175693_T().func_75742_a(gy.class, "sexmod:customstaticgirlnames");
  }
  
  public static void a(UUID paramUUID, fy paramfy, String paramString) {
    HashMap<Object, Object> hashMap = (HashMap)b.get(paramUUID);
    if (hashMap == null)
      hashMap = new HashMap<>(); 
    hashMap.put(paramfy, paramString);
    b.put(paramUUID, hashMap);
  }
  
  @Nullable
  public static String a(UUID paramUUID, fy paramfy) {
    HashMap hashMap = b.get(paramUUID);
    try {
      if (hashMap == null)
        return null; 
    } catch (IllegalArgumentException illegalArgumentException) {
      throw a(null);
    } 
    return (String)hashMap.get(paramfy);
  }
  
  public void func_76184_a(NBTTagCompound paramNBTTagCompound) {
    for (String str : paramNBTTagCompound.func_150296_c()) {
      UUID uUID;
      try {
        uUID = UUID.fromString(str);
      } catch (IllegalArgumentException illegalArgumentException) {
        continue;
      } 
      b.put(uUID, a(paramNBTTagCompound.func_74775_l(str)));
    } 
  }
  
  public NBTTagCompound func_189551_b(NBTTagCompound paramNBTTagCompound) {
    for (Map.Entry<UUID, HashMap<fy, String>> entry : b.entrySet()) {
      UUID uUID = (UUID)entry.getKey();
      paramNBTTagCompound.func_74782_a(uUID.toString(), (NBTBase)a((HashMap<fy, String>)entry.getValue()));
    } 
    return paramNBTTagCompound;
  }
  
  private NBTTagCompound a(HashMap<fy, String> paramHashMap) {
    NBTTagCompound nBTTagCompound = new NBTTagCompound();
    for (Map.Entry<fy, String> entry : paramHashMap.entrySet())
      nBTTagCompound.func_74778_a(((fy)entry.getKey()).name(), (String)entry.getValue()); 
    return nBTTagCompound;
  }
  
  private HashMap<fy, String> a(NBTTagCompound paramNBTTagCompound) {
    HashMap<Object, Object> hashMap = new HashMap<>();
    for (fy fy : fy.values()) {
      String str = paramNBTTagCompound.func_74779_i(fy.name());
      try {
        if (!"".equals(str))
          hashMap.put(fy, str); 
      } catch (IllegalArgumentException illegalArgumentException) {
        throw a(null);
      } 
    } 
    return (HashMap)hashMap;
  }
  
  private static IllegalArgumentException a(IllegalArgumentException paramIllegalArgumentException) {
    return paramIllegalArgumentException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gy.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */