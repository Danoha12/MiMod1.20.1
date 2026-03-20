package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class fj implements IMessage {
  boolean a = false;
  
  boolean b;
  
  public fj() {}
  
  public fj(boolean paramBoolean) {
    this.b = paramBoolean;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.b = paramByteBuf.readBoolean();
    this.a = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    paramByteBuf.writeBoolean(this.b);
  }
  
  public static class a implements IMessageHandler<fj, IMessage> {
    public IMessage a(fj param1fj, MessageContext param1MessageContext) {
      try {
        if (param1fj.a)
          try {
            if (!param1MessageContext.side.isClient()) {
              FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                    UUID uUID = ax.a((param1MessageContext.getServerHandler()).field_147369_b.getPersistentID());
                    try {
                      if (uUID == null)
                        return; 
                    } catch (RuntimeException runtimeException) {
                      throw a(null);
                    } 
                    ax.a(uUID, param1fj.b);
                  });
              return null;
            } 
            System.out.println("received an invalid message @SetTribeFollowMode :(");
            return null;
          } catch (RuntimeException runtimeException) {
            throw a(null);
          }  
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      System.out.println("received an invalid message @SetTribeFollowMode :(");
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fj.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */