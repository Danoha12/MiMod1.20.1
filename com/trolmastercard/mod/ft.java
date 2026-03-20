package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class ft implements IMessage {
  boolean a;
  
  UUID c;
  
  NBTTagCompound b;
  
  public ft() {}
  
  public ft(UUID paramUUID, NBTTagCompound paramNBTTagCompound) {
    this.c = paramUUID;
    this.b = paramNBTTagCompound;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.c = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.b = ByteBufUtils.readTag(paramByteBuf);
    this.a = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    ByteBufUtils.writeUTF8String(paramByteBuf, this.c.toString());
    ByteBufUtils.writeTag(paramByteBuf, this.b);
  }
  
  public static class a implements IMessageHandler<ft, IMessage> {
    public IMessage a(ft param1ft, MessageContext param1MessageContext) {
      try {
        if (!param1ft.a) {
          System.out.println("received an invalid message @UpdateEquipment :(");
          return null;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
            ArrayList<em> arrayList = em.g(param1ft.c);
            for (em em : arrayList) {
              try {
                if (em instanceof e2)
                  ((e2)em).Q.deserializeNBT(param1ft.b); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
            } 
          });
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\ft.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */