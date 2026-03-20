package com.trolmastercard.sexmod;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class fq extends WorldSavedData {
  public static final List<BlockPos> c = new ArrayList<>();
  
  public static final List<BlockPos> b = new ArrayList<>();
  
  static final String d = "sexmod:galath_spawn_list";
  
  static final String a = "sexmod:galath_spawn_list";
  
  public fq() {
    super("sexmod:galath_spawn_list");
  }
  
  public fq(String paramString) {
    super("sexmod:galath_spawn_list");
  }
  
  public static void a(BlockPos paramBlockPos, List<BlockPos> paramList) {
    paramList.add(paramBlockPos);
  }
  
  @SubscribeEvent
  public void a(WorldEvent.Save paramSave) {
    World world = paramSave.getWorld();
    world.func_175693_T().func_75745_a("sexmod:galath_spawn_list", this);
    func_76185_a();
  }
  
  @SubscribeEvent
  public void a(WorldEvent.Load paramLoad) {
    World world = paramLoad.getWorld();
    world.func_175693_T().func_75742_a(fq.class, "sexmod:galath_spawn_list");
  }
  
  public void func_76184_a(NBTTagCompound paramNBTTagCompound) {
    NBTTagCompound nBTTagCompound = paramNBTTagCompound.func_74775_l("sexmod:galath_spawn_list");
    b(nBTTagCompound, "", c);
    b(nBTTagCompound, "mang", b);
  }
  
  public NBTTagCompound func_189551_b(NBTTagCompound paramNBTTagCompound) {
    NBTTagCompound nBTTagCompound = new NBTTagCompound();
    a(nBTTagCompound, "", c);
    a(nBTTagCompound, "mang", b);
    paramNBTTagCompound.func_74782_a("sexmod:galath_spawn_list", (NBTBase)nBTTagCompound);
    return paramNBTTagCompound;
  }
  
  void a(NBTTagCompound paramNBTTagCompound, String paramString, List<BlockPos> paramList) {
    paramNBTTagCompound.func_74768_a("sexmod:pos_amount" + paramString, paramList.size());
    byte b = 0;
    for (BlockPos blockPos : paramList) {
      paramNBTTagCompound.func_74768_a("sexmod:x" + paramString + b, blockPos.func_177958_n());
      paramNBTTagCompound.func_74768_a("sexmod:y" + paramString + b, blockPos.func_177956_o());
      paramNBTTagCompound.func_74768_a("sexmod:z" + paramString + b, blockPos.func_177952_p());
      b++;
    } 
  }
  
  void b(NBTTagCompound paramNBTTagCompound, String paramString, List<BlockPos> paramList) {
    paramList.clear();
    int i = paramNBTTagCompound.func_74762_e("sexmod:pos_amount" + paramString);
    byte b = 0;
    try {
      while (b < i) {
        paramList.add(new BlockPos(paramNBTTagCompound.func_74762_e("sexmod:x" + paramString + b), paramNBTTagCompound.func_74762_e("sexmod:y" + paramString + b), paramNBTTagCompound.func_74762_e("sexmod:z" + paramString + b)));
        b++;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fq.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */