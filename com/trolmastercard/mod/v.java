package com.trolmastercard.sexmod;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.apache.logging.log4j.Level;

public class v extends WorldSavedData {
  public static boolean f = true;
  
  public static final float c = 60.0F;
  
  public static final String e = "sexmod:galath_owner_ship";
  
  public static final String d = "sexmod:ownershipdata";
  
  public static final String g = "sexmod:mangownershipdata";
  
  static final long a = 0L;
  
  static gl<UUID, UUID> h = new gl<>();
  
  static HashMap<UUID, Long> b = new HashMap<>();
  
  static HashSet<UUID> i = new HashSet<>();
  
  public v() {
    super("sexmod:galath_owner_ship");
  }
  
  public v(String paramString) {
    super("sexmod:galath_owner_ship");
  }
  
  public static void a() {
    i.clear();
    h.b();
  }
  
  public static void e(UUID paramUUID) {
    UUID uUID = f(paramUUID);
    try {
      if (uUID == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    i.add(uUID);
  }
  
  public static boolean b(UUID paramUUID) {
    return i.contains(paramUUID);
  }
  
  public static boolean c(f_ paramf_) {
    UUID uUID = h.b(paramf_.f());
    try {
      if (uUID == null)
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    World world = paramf_.field_70170_p;
    EntityPlayer entityPlayer = world.func_152378_a(uUID);
    try {
      if (entityPlayer == null)
        return true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (entityPlayer.field_71093_bK != paramf_.field_71093_bK)
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (entityPlayer.func_70032_d((Entity)paramf_) > 60.0F)
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return true;
  }
  
  public static boolean b(EntityPlayer paramEntityPlayer, f_ paramf_) {
    return paramf_.f().equals(h.c(paramEntityPlayer.getPersistentID()));
  }
  
  public static void a(f_ paramf_) {
    f8 f8 = paramf_.a(true);
    try {
      if (f8 != null)
        paramf_.field_70170_p.func_72900_e((Entity)f8); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    UUID uUID = h.b(paramf_.f());
    try {
      if (uUID == null) {
        paramf_.field_70170_p.func_72900_e((Entity)paramf_);
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    World world = paramf_.field_70170_p;
    EntityPlayer entityPlayer = world.func_152378_a(uUID);
    try {
      paramf_.field_70170_p.func_72900_e((Entity)paramf_);
      h.a(uUID);
      if (entityPlayer != null)
        ge.b.sendTo(new gf(false), (EntityPlayerMP)entityPlayer); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  public static boolean c(UUID paramUUID) {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (h.c(paramUUID) != null);
  }
  
  public static UUID f(UUID paramUUID) {
    return h.b(paramUUID);
  }
  
  public static UUID b(f_ paramf_) {
    try {
      if (paramf_ == null)
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return f(paramf_.f());
  }
  
  public static UUID a(UUID paramUUID) {
    return h.c(paramUUID);
  }
  
  public static UUID b(EntityPlayer paramEntityPlayer) {
    try {
      if (paramEntityPlayer == null)
        return null; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return a(paramEntityPlayer.getPersistentID());
  }
  
  public static void a(UUID paramUUID1, UUID paramUUID2) {
    h.a(paramUUID1, paramUUID2);
  }
  
  public static void a(EntityPlayer paramEntityPlayer, f_ paramf_) {
    try {
      if (paramEntityPlayer == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramf_ == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    a(paramEntityPlayer.getPersistentID(), paramf_.f());
  }
  
  public static void d(UUID paramUUID) {
    h.a(paramUUID);
  }
  
  public static void a(EntityPlayer paramEntityPlayer) {
    try {
      if (paramEntityPlayer == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    d(paramEntityPlayer.getPersistentID());
  }
  
  public static boolean a(UUID paramUUID, World paramWorld) {
    Long long_ = b.get(paramUUID);
    try {
      if (!b(paramUUID))
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (long_ == null)
        return true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (paramWorld.func_82737_E() - long_.longValue() > 0L);
  }
  
  public static void a(UUID paramUUID, Long paramLong) {
    try {
      if (paramUUID == null) {
        Main.LOGGER.log(Level.WARN, "tried to save last cum dosage time on NULL player");
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    b.put(paramUUID, paramLong);
  }
  
  @SubscribeEvent
  public void a(TickEvent.ServerTickEvent paramServerTickEvent) {
    try {
      if (paramServerTickEvent.phase != TickEvent.Phase.END)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    World world = FMLCommonHandler.instance().getMinecraftServerInstance().func_130014_f_();
    ArrayList<EntityPlayer> arrayList = new ArrayList();
    for (Map.Entry<UUID, UUID> entry : h.c()) {
      UUID uUID1 = (UUID)entry.getKey();
      UUID uUID2 = (UUID)entry.getValue();
      EntityPlayer entityPlayer = world.func_152378_a(uUID1);
      try {
        if (entityPlayer == null)
          continue; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (em.a(uUID2) == null)
          arrayList.add(entityPlayer); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    } 
    for (EntityPlayer entityPlayer : arrayList) {
      h.a(entityPlayer.getPersistentID());
      ge.b.sendTo(new gf(false), (EntityPlayerMP)entityPlayer);
    } 
  }
  
  @SubscribeEvent
  public void a(WorldEvent.Save paramSave) {
    World world = paramSave.getWorld();
    world.func_175693_T().func_75745_a("sexmod:galath_owner_ship", this);
    func_76185_a();
  }
  
  @SubscribeEvent
  public void a(WorldEvent.Load paramLoad) {
    World world = paramLoad.getWorld();
    world.func_175693_T().func_75742_a(v.class, "sexmod:galath_owner_ship");
  }
  
  public void func_76184_a(NBTTagCompound paramNBTTagCompound) {
    NBTTagCompound nBTTagCompound1 = paramNBTTagCompound.func_74775_l("sexmod:ownershipdata");
    int i = nBTTagCompound1.func_74762_e("amount");
    for (byte b1 = 0;; b1++) {
      if (b1 < i) {
        UUID uUID1 = nBTTagCompound1.func_186857_a("master" + b1);
        UUID uUID2 = nBTTagCompound1.func_186857_a("galath" + b1);
        long l = nBTTagCompound1.func_74763_f("lastcumdosage" + b1);
        try {
          if (uUID1 != null) {
            try {
              if (uUID2 != null) {
                h.a(uUID1, uUID2);
                b.put(uUID1, Long.valueOf(l));
                continue;
              } 
              Main.LOGGER.fatal("OMFG WHOOP WHOOP SAVING DIDNT WORK CORRECTLY AAAAAAAAAAA");
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            continue;
          } 
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
      } else {
        break;
      } 
      Main.LOGGER.fatal("OMFG WHOOP WHOOP SAVING DIDNT WORK CORRECTLY AAAAAAAAAAA");
    } 
    NBTTagCompound nBTTagCompound2 = paramNBTTagCompound.func_74775_l("sexmod:mangownershipdata");
    for (byte b2 = 0;; b2++) {
      try {
        if (!nBTTagCompound2.func_186855_b("mang" + b2)) {
          paramNBTTagCompound.func_74782_a("sexmod:mangownershipdata", (NBTBase)new NBTTagCompound());
          paramNBTTagCompound.func_74782_a("sexmod:ownershipdata", (NBTBase)new NBTTagCompound());
          return;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      i.add(nBTTagCompound2.func_186857_a("mang" + b2));
    } 
  }
  
  public NBTTagCompound func_189551_b(NBTTagCompound paramNBTTagCompound) {
    NBTTagCompound nBTTagCompound1 = new NBTTagCompound();
    nBTTagCompound1.func_74768_a("amount", h.e());
    byte b = 0;
    for (Map.Entry<UUID, UUID> entry : h.c()) {
      UUID uUID1 = (UUID)entry.getKey();
      UUID uUID2 = (UUID)entry.getValue();
      Long long_ = b.get(uUID1);
      if (long_ == null)
        long_ = Long.valueOf(0L); 
      nBTTagCompound1.func_186854_a("galath" + b, uUID2);
      nBTTagCompound1.func_186854_a("master" + b, uUID1);
      nBTTagCompound1.func_74772_a("lastcumdosage" + b, long_.longValue());
      b++;
    } 
    NBTTagCompound nBTTagCompound2 = new NBTTagCompound();
    b = 0;
    for (UUID uUID : i)
      nBTTagCompound2.func_186854_a("mang" + b++, uUID); 
    paramNBTTagCompound.func_74782_a("sexmod:ownershipdata", (NBTBase)nBTTagCompound1);
    paramNBTTagCompound.func_74782_a("sexmod:mangownershipdata", (NBTBase)nBTTagCompound2);
    return paramNBTTagCompound;
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\v.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */