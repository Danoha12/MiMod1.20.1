package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class s implements IMessage {
  boolean b;
  
  UUID c;
  
  boolean a;
  
  public s() {
    this.b = false;
  }
  
  public s(UUID paramUUID) {
    this.c = paramUUID;
    this.a = false;
    this.b = true;
  }
  
  public s(UUID paramUUID, boolean paramBoolean) {
    this.c = paramUUID;
    this.a = paramBoolean;
    this.b = true;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.c = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.a = paramByteBuf.readBoolean();
    this.b = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    ByteBufUtils.writeUTF8String(paramByteBuf, this.c.toString());
    paramByteBuf.writeBoolean(this.a);
    this.b = true;
  }
  
  public static class a implements IMessageHandler<s, IMessage> {
    public static void a(em param1em) {
      try {
        param1em.g();
        if (param1em instanceof ei && param1em.field_70170_p.func_152378_a(((ei)param1em).m()) != null) {
          ge.b.sendTo(new gz(true), (EntityPlayerMP)FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(param1em.field_71093_bK).func_152378_a(((ei)param1em).m()));
          param1em.func_184212_Q().func_187227_b(em.D, Integer.valueOf(1));
          EntityPlayer entityPlayer = param1em.field_70170_p.func_152378_a(((ei)param1em).m());
          entityPlayer.field_71075_bZ.field_75100_b = false;
          entityPlayer.func_189654_d(false);
          entityPlayer.field_70145_X = false;
          param1em.a(false);
          param1em.b(fp.NULL);
          if (param1em.ae() != null) {
            EntityPlayer entityPlayer1 = param1em.field_70170_p.func_152378_a(param1em.ae());
            try {
              if (entityPlayer1 != null) {
                entityPlayer1.field_71075_bZ.field_75100_b = false;
                entityPlayer1.func_189654_d(false);
                entityPlayer1.field_70145_X = false;
              } 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
          } 
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      param1em.a(false);
      param1em.e((UUID)null);
      param1em.B = null;
      param1em.func_189654_d(false);
      param1em.field_70145_X = false;
      World world = param1em.field_70170_p;
      Vec3d vec3d;
      for (vec3d = param1em.func_174791_d(); world.func_180495_p(new BlockPos(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c)).func_177230_c() != Blocks.field_150350_a; vec3d = vec3d.func_72441_c(0.0D, 1.0D, 0.0D));
      param1em.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
    }
    
    public static void a(EntityPlayerMP param1EntityPlayerMP) {
      try {
        if (param1EntityPlayerMP == null)
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      World world = param1EntityPlayerMP.field_70170_p;
      Vec3d vec3d;
      for (vec3d = param1EntityPlayerMP.func_174791_d(); world.func_180495_p(new BlockPos(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c)).func_177230_c() != Blocks.field_150350_a; vec3d = vec3d.func_72441_c(0.0D, 1.0D, 0.0D));
      param1EntityPlayerMP.func_70634_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c);
      param1EntityPlayerMP.func_82142_c(false);
      param1EntityPlayerMP.field_70145_X = false;
      param1EntityPlayerMP.func_189654_d(false);
      param1EntityPlayerMP.field_71075_bZ.field_75100_b = false;
      ge.b.sendTo(new gz(true), param1EntityPlayerMP);
    }
    
    public IMessage a(s param1s, MessageContext param1MessageContext) {
      try {
        if (param1s.b)
          try {
            if (param1MessageContext.side == Side.SERVER) {
              FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                    ArrayList<em> arrayList = em.g(param1s.c);
                    for (em em : arrayList) {
                      try {
                        if (em.field_70170_p.field_72995_K)
                          continue; 
                      } catch (RuntimeException runtimeException) {
                        throw a(null);
                      } 
                      try {
                        if (em.ae() != null)
                          a(FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_177451_a(em.ae())); 
                      } catch (RuntimeException runtimeException) {
                        throw a(null);
                      } 
                      try {
                        if (param1s.a)
                          continue; 
                      } catch (RuntimeException runtimeException) {
                        throw a(null);
                      } 
                      a(em);
                    } 
                  });
              return null;
            } 
            System.out.println("recieved an unvalid message @ResetGirl :(");
            return null;
          } catch (RuntimeException runtimeException) {
            throw a(null);
          }  
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      System.out.println("recieved an unvalid message @ResetGirl :(");
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\s.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */