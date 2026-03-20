package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class g4 implements IMessage {
  boolean e = false;
  
  String c;
  
  UUID b;
  
  UUID a;
  
  boolean d;
  
  public g4() {}
  
  public g4(String paramString, UUID paramUUID1, UUID paramUUID2, boolean paramBoolean) {
    this.c = paramString;
    this.b = paramUUID1;
    this.a = paramUUID2;
    this.d = paramBoolean;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.c = ByteBufUtils.readUTF8String(paramByteBuf);
    this.b = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.a = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.d = paramByteBuf.readBoolean();
    this.e = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    ByteBufUtils.writeUTF8String(paramByteBuf, this.c);
    ByteBufUtils.writeUTF8String(paramByteBuf, this.b.toString());
    ByteBufUtils.writeUTF8String(paramByteBuf, this.a.toString());
    paramByteBuf.writeBoolean(this.d);
  }
  
  public static class a implements IMessageHandler<g4, IMessage> {
    public IMessage a(g4 param1g4, MessageContext param1MessageContext) {
      try {
        if (!param1g4.e) {
          System.out.println("received an invalid message @SexPrompt :(");
          return null;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (param1MessageContext.side.equals(Side.CLIENT)) {
          w.a.a(new w.a(param1g4.c, param1g4.b, param1g4.a, param1g4.d));
          return null;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
            World world = (param1MessageContext.getServerHandler()).field_147369_b.field_70170_p;
            EntityPlayer entityPlayer1 = world.func_152378_a(param1g4.a);
            EntityPlayer entityPlayer2 = world.func_152378_a(param1g4.b);
            try {
              if (entityPlayer1 == null) {
                System.out.println("Sex prompt invalid -> female player not found");
                return;
              } 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            try {
              if (entityPlayer2 == null) {
                System.out.println("Sex prompt invalid -> male player not found");
                return;
              } 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            try {
            
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            ge.b.sendTo(new g4(param1g4.c, param1g4.b, param1g4.a, param1g4.d), param1g4.d ? (EntityPlayerMP)entityPlayer1 : (EntityPlayerMP)entityPlayer2);
          });
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\g4.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */