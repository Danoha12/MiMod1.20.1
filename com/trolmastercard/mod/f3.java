package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class f3 implements IMessage {
  boolean b = false;
  
  UUID a;
  
  UUID c;
  
  public f3() {}
  
  public f3(UUID paramUUID1, UUID paramUUID2) {
    this.a = paramUUID1;
    this.c = paramUUID2;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.a = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.c = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.b = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    ByteBufUtils.writeUTF8String(paramByteBuf, this.a.toString());
    ByteBufUtils.writeUTF8String(paramByteBuf, this.c.toString());
  }
  
  public static class a implements IMessageHandler<f3, IMessage> {
    public IMessage a(f3 param1f3, MessageContext param1MessageContext) {
      try {
        if (!param1f3.b) {
          System.out.println("received an invalid message @BeeOpenChest :(");
          return null;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
            ArrayList<em> arrayList = em.g(param1f3.a);
            for (em em : arrayList) {
              try {
                if (em.field_70170_p.field_72995_K)
                  continue; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (!(em instanceof fz))
                  continue; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              fz fz = (fz)em;
              try {
                if (!((Boolean)fz.func_184212_Q().func_187225_a(fz.M)).booleanValue())
                  continue; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              EntityPlayerMP entityPlayerMP = (EntityPlayerMP)fz.field_70170_p.func_152378_a(param1f3.c);
              try {
                if (entityPlayerMP == null)
                  continue; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              entityPlayerMP.openGui(Main.instance, 1, em.field_70170_p, em.func_180425_c().func_177958_n(), em.func_180425_c().func_177956_o(), em.func_180425_c().func_177952_p());
              return;
            } 
          });
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\f3.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */