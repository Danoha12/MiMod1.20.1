package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class gz implements IMessage {
  boolean a;
  
  boolean b;
  
  public gz(boolean paramBoolean) {
    this.b = paramBoolean;
    this.a = true;
  }
  
  public gz() {
    this.a = false;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.b = paramByteBuf.readBoolean();
    this.a = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    paramByteBuf.writeBoolean(this.b);
    this.a = true;
  }
  
  public static class a implements IMessageHandler<gz, IMessage> {
    public IMessage a(gz param1gz, MessageContext param1MessageContext) {
      try {
        if (param1gz.a)
          try {
            if (param1MessageContext.side == Side.CLIENT) {
              d3.a(param1gz.b);
              try {
                (Minecraft.func_71410_x()).field_71439_g.func_70016_h(0.0D, 0.0D, 0.0D);
              } catch (Exception exception) {}
              try {
                if (param1gz.b)
                  ds.c(); 
              } catch (Exception exception) {
                throw a(null);
              } 
              return null;
            } 
            System.out.println("received an invalid message @SetPlayerMovement :(");
            return null;
          } catch (Exception exception) {
            throw a(null);
          }  
      } catch (Exception exception) {
        throw a(null);
      } 
      System.out.println("received an invalid message @SetPlayerMovement :(");
      return null;
    }
    
    private static Exception a(Exception param1Exception) {
      return param1Exception;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gz.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */