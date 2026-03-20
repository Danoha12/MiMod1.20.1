package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class gd implements IMessage {
  boolean d = false;
  
  UUID c;
  
  int b;
  
  fp a;
  
  public gd() {}
  
  public gd(UUID paramUUID, int paramInt, fp paramfp) {
    this.c = paramUUID;
    this.b = paramInt;
    this.a = paramfp;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.c = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.b = paramByteBuf.readInt();
    this.a = fp.valueOf(ByteBufUtils.readUTF8String(paramByteBuf));
    this.d = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    ByteBufUtils.writeUTF8String(paramByteBuf, this.c.toString());
    paramByteBuf.writeInt(this.b);
    ByteBufUtils.writeUTF8String(paramByteBuf, this.a.toString());
  }
  
  public static class a implements IMessageHandler<gd, IMessage> {
    public IMessage a(gd param1gd, MessageContext param1MessageContext) {
      try {
        if (param1gd.d)
          try {
            if (param1MessageContext.side.equals(Side.CLIENT)) {
              ei ei = ei.d(param1gd.c);
              try {
                if (ei == null)
                  return null; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              ei.func_184212_Q().func_187227_b(em.J, param1gd.a.toString());
              ei.func_184212_Q().func_187227_b(em.D, Integer.valueOf(param1gd.b));
              return null;
            } 
            System.out.println("received an invalid message @ForcePlayerGirlUpdate :(");
            return null;
          } catch (RuntimeException runtimeException) {
            throw a(null);
          }  
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      System.out.println("received an invalid message @ForcePlayerGirlUpdate :(");
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gd.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */