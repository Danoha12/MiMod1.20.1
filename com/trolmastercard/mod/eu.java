package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class eu implements IMessage {
  boolean c;
  
  UUID a;
  
  UUID b;
  
  String d;
  
  public eu() {}
  
  public eu(UUID paramUUID1, UUID paramUUID2, String paramString) {
    this.a = paramUUID1;
    this.b = paramUUID2;
    this.d = paramString;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.a = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.b = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.d = ByteBufUtils.readUTF8String(paramByteBuf);
    this.c = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    ByteBufUtils.writeUTF8String(paramByteBuf, this.a.toString());
    ByteBufUtils.writeUTF8String(paramByteBuf, this.b.toString());
    ByteBufUtils.writeUTF8String(paramByteBuf, this.d);
  }
  
  public static class a implements IMessageHandler<eu, IMessage> {
    public IMessage a(eu param1eu, MessageContext param1MessageContext) {
      try {
        if (param1eu.c)
          try {
            if (param1MessageContext.side == Side.SERVER) {
              FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                    ei ei = ei.d(param1eu.a);
                    try {
                      if (ei == null)
                        return; 
                    } catch (Exception exception) {
                      throw a(null);
                    } 
                    if (!FMLCommonHandler.instance().getMinecraftServerInstance().func_71262_S())
                      try {
                        for (em em : em.ad()) {
                          try {
                            if (!(em instanceof ei))
                              continue; 
                          } catch (Exception exception) {
                            throw a(null);
                          } 
                          ei = (ei)em;
                          try {
                            if (!ei.field_70170_p.field_72995_K)
                              try {
                                if (ei.m().equals(param1eu.a))
                                  break; 
                              } catch (Exception exception) {
                                throw a(null);
                              }  
                          } catch (Exception exception) {
                            throw a(null);
                          } 
                        } 
                      } catch (Exception exception) {} 
                    ei.b(param1eu.d, param1eu.b);
                  });
              return null;
            } 
            System.out.println("received an invalid message @StartStandingSexAnimation :(");
            return null;
          } catch (RuntimeException runtimeException) {
            throw a(null);
          }  
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      System.out.println("received an invalid message @StartStandingSexAnimation :(");
      return null;
    }
    
    private static Exception a(Exception param1Exception) {
      return param1Exception;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\eu.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */