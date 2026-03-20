package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class g_ implements IMessage {
  boolean a = false;
  
  boolean b;
  
  public g_() {}
  
  public g_(boolean paramBoolean) {
    this.b = paramBoolean;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.b = paramByteBuf.readBoolean();
    this.a = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    paramByteBuf.writeBoolean(this.b);
  }
  
  public static class a implements IMessageHandler<g_, IMessage> {
    public IMessage a(g_ param1g_, MessageContext param1MessageContext) {
      try {
        if (param1g_.a)
          try {
            if (param1MessageContext.side.equals(Side.SERVER)) {
              FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                    em em = em.c((param1MessageContext.getServerHandler()).field_147369_b.getPersistentID());
                    try {
                      if (em instanceof f_)
                        ((f_)em).c(param1g_.b); 
                    } catch (RuntimeException runtimeException) {
                      throw a(null);
                    } 
                  });
              return null;
            } 
            System.out.println("received an invalid message @GalathRapePounce :(");
            return null;
          } catch (RuntimeException runtimeException) {
            throw a(null);
          }  
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      System.out.println("received an invalid message @GalathRapePounce :(");
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\g_.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */