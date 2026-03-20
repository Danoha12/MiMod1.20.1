package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.util.EnumParticleTypes;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class en implements IMessage {
  boolean d = false;
  
  UUID c;
  
  String b;
  
  int a;
  
  public en() {}
  
  public en(UUID paramUUID, String paramString) {
    this.c = paramUUID;
    this.b = paramString;
    this.a = 1;
  }
  
  public en(UUID paramUUID, String paramString, int paramInt) {
    this.c = paramUUID;
    this.b = paramString;
    this.a = paramInt;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.c = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.b = ByteBufUtils.readUTF8String(paramByteBuf);
    this.a = paramByteBuf.readInt();
    this.d = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    ByteBufUtils.writeUTF8String(paramByteBuf, this.c.toString());
    ByteBufUtils.writeUTF8String(paramByteBuf, this.b);
    paramByteBuf.writeInt(this.a);
  }
  
  public static class a implements IMessageHandler<en, IMessage> {
    public IMessage a(en param1en, MessageContext param1MessageContext) {
      try {
        if (param1en.d)
          try {
            if (param1MessageContext.side.equals(Side.CLIENT)) {
              ArrayList<em> arrayList = em.g(param1en.c);
              for (em em : arrayList) {
                try {
                  if (!em.field_70170_p.field_72995_K)
                    continue; 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                byte b = 0;
                try {
                  while (b < param1en.a) {
                    em.a(EnumParticleTypes.func_186831_a(param1en.b), em);
                    b++;
                  } 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
              } 
              return null;
            } 
            System.out.println("received an invalid message @SpawnParticle :(");
            return null;
          } catch (RuntimeException runtimeException) {
            throw a(null);
          }  
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      System.out.println("received an invalid message @SpawnParticle :(");
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\en.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */