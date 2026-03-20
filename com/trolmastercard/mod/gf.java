package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class gf implements IMessage {
  boolean a = false;
  
  boolean b;
  
  public gf() {}
  
  public gf(boolean paramBoolean) {
    this.b = paramBoolean;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.b = paramByteBuf.readBoolean();
    this.a = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    paramByteBuf.writeBoolean(this.b);
  }
  
  public static class a implements IMessageHandler<gf, IMessage> {
    public IMessage a(gf param1gf, MessageContext param1MessageContext) {
      try {
        if (param1gf.a)
          try {
            if (param1MessageContext.side.equals(Side.CLIENT)) {
              v.f = param1gf.b;
              return null;
            } 
            System.out.println("received an invalid message @InformOfOwnership :(");
            return null;
          } catch (RuntimeException runtimeException) {
            throw a(null);
          }  
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      System.out.println("received an invalid message @InformOfOwnership :(");
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gf.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */