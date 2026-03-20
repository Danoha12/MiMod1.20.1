package com.trolmastercard.sexmod;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.DataParameter;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public abstract class ew extends ei {
  public static final DataParameter<String> as = EntityDataManager.func_187226_a(ew.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(119);
  
  public static final DataParameter<BlockPos> au = EntityDataManager.func_187226_a(ew.class, DataSerializers.field_187200_j).func_187156_b().func_187161_a(120);
  
  public static final DataParameter<String> at = EntityDataManager.func_187226_a(ew.class, DataSerializers.field_187194_d).func_187156_b().func_187161_a(121);
  
  boolean ar = true;
  
  String ap = null;
  
  String av = null;
  
  BlockPos aq = null;
  
  protected ew(World paramWorld) {
    super(paramWorld);
  }
  
  protected ew(World paramWorld, UUID paramUUID) {
    super(paramWorld, paramUUID);
  }
  
  protected void func_70088_a() {
    try {
      super.func_70088_a();
      if (this.field_70170_p.field_72995_K)
        try {
          if (this.field_70170_p instanceof gj)
            return; 
        } catch (RuntimeException runtimeException) {
          throw d(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw d(null);
    } 
    this.m.func_187214_a(at, a(new StringBuilder()));
  }
  
  protected abstract String a(StringBuilder paramStringBuilder);
  
  public static String[] a(em paramem) {
    return ((String)paramem.func_184212_Q().func_187225_a(at)).split("-");
  }
  
  public void func_70071_h_() {
    try {
      super.func_70071_h_();
      b();
      if (!this.ar)
        return; 
    } catch (RuntimeException runtimeException) {
      throw d(null);
    } 
    try {
      if (this.field_70170_p.field_72995_K) {
        a();
        this.ar = true;
        return;
      } 
    } catch (RuntimeException runtimeException) {
      throw d(null);
    } 
    EntityPlayer entityPlayer = k();
    try {
      if (entityPlayer == null)
        return; 
    } catch (RuntimeException runtimeException) {
      throw d(null);
    } 
    String str = entityPlayer.getEntityData().func_74779_i("sexmod:GirlSpecific" + fy.a((Entity)this));
    try {
      this.ar = false;
      if (!"".equals(str))
        a(c(str)); 
    } catch (RuntimeException runtimeException) {
      throw d(null);
    } 
  }
  
  void b() {
    // Byte code:
    //   0: aload_0
    //   1: getfield field_70170_p : Lnet/minecraft/world/World;
    //   4: getfield field_72995_K : Z
    //   7: ifne -> 15
    //   10: return
    //   11: invokestatic d : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   14: athrow
    //   15: aload_0
    //   16: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   19: getstatic com/trolmastercard/sexmod/ew.as : Lnet/minecraft/network/datasync/DataParameter;
    //   22: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   25: checkcast java/lang/String
    //   28: astore_1
    //   29: aload_0
    //   30: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   33: getstatic com/trolmastercard/sexmod/ew.at : Lnet/minecraft/network/datasync/DataParameter;
    //   36: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   39: checkcast java/lang/String
    //   42: astore_2
    //   43: aload_0
    //   44: getfield m : Lnet/minecraft/network/datasync/EntityDataManager;
    //   47: getstatic com/trolmastercard/sexmod/ew.au : Lnet/minecraft/network/datasync/DataParameter;
    //   50: invokevirtual func_187225_a : (Lnet/minecraft/network/datasync/DataParameter;)Ljava/lang/Object;
    //   53: checkcast net/minecraft/util/math/BlockPos
    //   56: astore_3
    //   57: aload_0
    //   58: getfield ap : Ljava/lang/String;
    //   61: ifnonnull -> 84
    //   64: aload_0
    //   65: aload_1
    //   66: putfield ap : Ljava/lang/String;
    //   69: aload_0
    //   70: aload_2
    //   71: putfield av : Ljava/lang/String;
    //   74: aload_0
    //   75: aload_3
    //   76: putfield aq : Lnet/minecraft/util/math/BlockPos;
    //   79: return
    //   80: invokestatic d : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   83: athrow
    //   84: aload_0
    //   85: getfield av : Ljava/lang/String;
    //   88: aload_2
    //   89: invokevirtual equals : (Ljava/lang/Object;)Z
    //   92: ifeq -> 131
    //   95: aload_0
    //   96: getfield ap : Ljava/lang/String;
    //   99: aload_1
    //   100: invokevirtual equals : (Ljava/lang/Object;)Z
    //   103: ifeq -> 131
    //   106: goto -> 113
    //   109: invokestatic d : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   112: athrow
    //   113: aload_0
    //   114: getfield aq : Lnet/minecraft/util/math/BlockPos;
    //   117: aload_3
    //   118: invokevirtual equals : (Ljava/lang/Object;)Z
    //   121: ifne -> 142
    //   124: goto -> 131
    //   127: invokestatic d : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   130: athrow
    //   131: aload_0
    //   132: invokevirtual a : ()V
    //   135: goto -> 142
    //   138: invokestatic d : (Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;
    //   141: athrow
    //   142: aload_0
    //   143: aload_1
    //   144: putfield ap : Ljava/lang/String;
    //   147: aload_0
    //   148: aload_2
    //   149: putfield av : Ljava/lang/String;
    //   152: aload_0
    //   153: aload_3
    //   154: putfield aq : Lnet/minecraft/util/math/BlockPos;
    //   157: return
    // Exception table:
    //   from	to	target	type
    //   0	11	11	java/lang/RuntimeException
    //   57	80	80	java/lang/RuntimeException
    //   84	106	109	java/lang/RuntimeException
    //   95	124	127	java/lang/RuntimeException
    //   113	135	138	java/lang/RuntimeException
  }
  
  protected abstract void a();
  
  private static RuntimeException d(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\ew.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */