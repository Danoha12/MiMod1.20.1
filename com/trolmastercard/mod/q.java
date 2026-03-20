package com.trolmastercard.sexmod;

import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;
import java.util.function.Predicate;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

public class q {
  static final UUID b = UUID.fromString("b91e6484-8911-4def-ab04-9fa3452fca5f");
  
  static final UUID a = UUID.fromString("adf20149-2adc-4a9d-9af5-8e9aeda019d6");
  
  @SubscribeEvent
  public void a(PlayerEvent.PlayerLoggedInEvent paramPlayerLoggedInEvent) {
    EntityPlayerMP entityPlayerMP = paramPlayerLoggedInEvent.player.field_70170_p.func_73046_m().func_184103_al().func_177451_a(paramPlayerLoggedInEvent.player.getPersistentID());
    try {
      entityPlayerMP.func_82142_c(false);
      entityPlayerMP.func_189654_d(false);
      entityPlayerMP.field_70145_X = false;
      if (!entityPlayerMP.field_71075_bZ.field_75098_d)
        try {
          if (entityPlayerMP.field_71075_bZ.field_75100_b)
            entityPlayerMP.field_71075_bZ.field_75100_b = false; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    ge.b.sendTo(new gz(true), entityPlayerMP);
    ge.b.sendTo(new gf(v.c(entityPlayerMP.getPersistentID())), entityPlayerMP);
    for (ItemStack itemStack : entityPlayerMP.field_71071_by.field_70462_a) {
      try {
        if (itemStack.func_77973_b() == ap.b)
          try {
            if (itemStack.func_77942_o())
              itemStack.func_77978_p().func_186854_a("user", UUID.randomUUID()); 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          }  
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
    } 
    UUID uUID1 = ax.a(entityPlayerMP.getPersistentID());
    if (uUID1 != null) {
      HashSet<BlockPos> hashSet = ax.d(uUID1);
      ge.b.sendTo(new h6(hashSet, true), entityPlayerMP);
    } 
    ei.C();
    ei ei = ei.d(paramPlayerLoggedInEvent.player.getPersistentID());
    World world = FMLCommonHandler.instance().getMinecraftServerInstance().func_130014_f_();
    try {
      a(world, (EntityPlayer)entityPlayerMP, ei);
      if (ei != null) {
        ei.a(false);
        ei.b(fp.NULL);
        s.a.a(ei);
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    UUID uUID2 = paramPlayerLoggedInEvent.player.getPersistentID();
    try {
      if (uUID2.equals(b))
        a(world, (EntityPlayer)entityPlayerMP, uUID2); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    try {
      if (uUID2.equals(a))
        b(world, (EntityPlayer)entityPlayerMP, uUID2); 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    f_.c((EntityPlayer)entityPlayerMP);
  }
  
  void a(World paramWorld, EntityPlayer paramEntityPlayer, UUID paramUUID) {
    eg eg = new eg(paramWorld, paramUUID);
    eg.func_189654_d(true);
    eg.field_70145_X = true;
    eg.field_70159_w = 0.0D;
    eg.field_70181_x = 0.0D;
    eg.field_70179_y = 0.0D;
    eg.func_70107_b(paramEntityPlayer.field_70165_t, paramEntityPlayer.field_70163_u + 69.0D, paramEntityPlayer.field_70161_v);
    paramWorld.func_72838_d((Entity)eg);
    eg.B();
  }
  
  void b(World paramWorld, EntityPlayer paramEntityPlayer, UUID paramUUID) {
    ee ee = new ee(paramWorld, paramUUID);
    ee.func_189654_d(true);
    ee.field_70145_X = true;
    ee.field_70159_w = 0.0D;
    ee.field_70181_x = 0.0D;
    ee.field_70179_y = 0.0D;
    ee.func_70107_b(paramEntityPlayer.field_70165_t, paramEntityPlayer.field_70163_u + 69.0D, paramEntityPlayer.field_70161_v);
    paramWorld.func_72838_d((Entity)ee);
    ee.B();
  }
  
  void a(World paramWorld, EntityPlayer paramEntityPlayer, ei paramei) {
    Predicate predicate = paramei -> true;
    List list = paramWorld.func_175644_a(ei.class, predicate::test);
    for (ei ei1 : list) {
      try {
        if (!ei1.m().equals(paramEntityPlayer.getPersistentID()))
          continue; 
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      try {
        if (paramei != null)
          try {
            if (ei1.func_145782_y() == paramei.func_145782_y())
              continue; 
          } catch (ConcurrentModificationException concurrentModificationException) {
            throw a(null);
          }  
      } catch (ConcurrentModificationException concurrentModificationException) {
        throw a(null);
      } 
      paramWorld.func_72900_e((Entity)ei1);
    } 
  }
  
  @SubscribeEvent
  public void a(PlayerEvent.PlayerLoggedOutEvent paramPlayerLoggedOutEvent) {
    // Byte code:
    //   0: aload_1
    //   1: getfield player : Lnet/minecraft/entity/player/EntityPlayer;
    //   4: astore_2
    //   5: invokestatic ad : ()Ljava/util/List;
    //   8: invokeinterface iterator : ()Ljava/util/Iterator;
    //   13: astore_3
    //   14: aload_3
    //   15: invokeinterface hasNext : ()Z
    //   20: ifeq -> 239
    //   23: aload_3
    //   24: invokeinterface next : ()Ljava/lang/Object;
    //   29: checkcast com/trolmastercard/sexmod/em
    //   32: astore #4
    //   34: aload #4
    //   36: instanceof com/trolmastercard/sexmod/ei
    //   39: ifeq -> 58
    //   42: aload #4
    //   44: checkcast com/trolmastercard/sexmod/ei
    //   47: aload_2
    //   48: invokevirtual b : (Lnet/minecraft/entity/player/EntityPlayer;)V
    //   51: goto -> 58
    //   54: invokestatic a : (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
    //   57: athrow
    //   58: aload #4
    //   60: invokevirtual ae : ()Ljava/util/UUID;
    //   63: ifnonnull -> 73
    //   66: goto -> 14
    //   69: invokestatic a : (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
    //   72: athrow
    //   73: aload #4
    //   75: invokevirtual ae : ()Ljava/util/UUID;
    //   78: aload_2
    //   79: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   82: invokevirtual equals : (Ljava/lang/Object;)Z
    //   85: ifne -> 110
    //   88: aload #4
    //   90: invokevirtual ae : ()Ljava/util/UUID;
    //   93: aload_2
    //   94: invokevirtual func_110124_au : ()Ljava/util/UUID;
    //   97: invokevirtual equals : (Ljava/lang/Object;)Z
    //   100: ifeq -> 136
    //   103: goto -> 110
    //   106: invokestatic a : (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
    //   109: athrow
    //   110: aload #4
    //   112: invokestatic a : (Lcom/trolmastercard/sexmod/em;)V
    //   115: aload #4
    //   117: iconst_0
    //   118: invokevirtual a : (Z)V
    //   121: aload #4
    //   123: getstatic com/trolmastercard/sexmod/fp.NULL : Lcom/trolmastercard/sexmod/fp;
    //   126: invokevirtual b : (Lcom/trolmastercard/sexmod/fp;)V
    //   129: goto -> 136
    //   132: invokestatic a : (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
    //   135: athrow
    //   136: aload #4
    //   138: instanceof com/trolmastercard/sexmod/ei
    //   141: ifeq -> 236
    //   144: aload #4
    //   146: checkcast com/trolmastercard/sexmod/ei
    //   149: invokevirtual m : ()Ljava/util/UUID;
    //   152: aload_2
    //   153: invokevirtual getPersistentID : ()Ljava/util/UUID;
    //   156: invokevirtual equals : (Ljava/lang/Object;)Z
    //   159: ifeq -> 236
    //   162: goto -> 169
    //   165: invokestatic a : (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
    //   168: athrow
    //   169: aload #4
    //   171: invokevirtual ae : ()Ljava/util/UUID;
    //   174: ifnull -> 236
    //   177: goto -> 184
    //   180: invokestatic a : (Ljava/util/ConcurrentModificationException;)Ljava/util/ConcurrentModificationException;
    //   183: athrow
    //   184: aload_1
    //   185: getfield player : Lnet/minecraft/entity/player/EntityPlayer;
    //   188: getfield field_70170_p : Lnet/minecraft/world/World;
    //   191: aload #4
    //   193: invokevirtual ae : ()Ljava/util/UUID;
    //   196: invokevirtual func_152378_a : (Ljava/util/UUID;)Lnet/minecraft/entity/player/EntityPlayer;
    //   199: checkcast net/minecraft/entity/player/EntityPlayerMP
    //   202: astore #5
    //   204: getstatic com/trolmastercard/sexmod/ge.b : Lnet/minecraftforge/fml/common/network/simpleimpl/SimpleNetworkWrapper;
    //   207: new com/trolmastercard/sexmod/gz
    //   210: dup
    //   211: iconst_1
    //   212: invokespecial <init> : (Z)V
    //   215: aload #5
    //   217: invokevirtual sendTo : (Lnet/minecraftforge/fml/common/network/simpleimpl/IMessage;Lnet/minecraft/entity/player/EntityPlayerMP;)V
    //   220: aload #5
    //   222: invokestatic a : (Lnet/minecraft/entity/player/EntityPlayerMP;)V
    //   225: aload_2
    //   226: iconst_0
    //   227: invokevirtual func_82142_c : (Z)V
    //   230: aload #4
    //   232: aconst_null
    //   233: invokevirtual e : (Ljava/util/UUID;)V
    //   236: goto -> 14
    //   239: goto -> 243
    //   242: astore_3
    //   243: return
    // Exception table:
    //   from	to	target	type
    //   5	239	242	java/util/ConcurrentModificationException
    //   34	51	54	java/util/ConcurrentModificationException
    //   58	69	69	java/util/ConcurrentModificationException
    //   73	103	106	java/util/ConcurrentModificationException
    //   88	129	132	java/util/ConcurrentModificationException
    //   136	162	165	java/util/ConcurrentModificationException
    //   144	177	180	java/util/ConcurrentModificationException
  }
  
  private static ConcurrentModificationException a(ConcurrentModificationException paramConcurrentModificationException) {
    return paramConcurrentModificationException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\q.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */