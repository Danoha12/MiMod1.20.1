package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class gh implements IMessage {
  boolean b;
  
  String a;
  
  int d;
  
  UUID c;
  
  public gh(String paramString, int paramInt, UUID paramUUID) {
    this.a = paramString;
    this.d = paramInt;
    this.c = paramUUID;
    this.b = true;
  }
  
  public gh() {
    this.b = false;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    try {
      int i = paramByteBuf.readInt();
      byte[] arrayOfByte = new byte[i];
      byte b = 0;
      try {
        while (b < i) {
          arrayOfByte[b] = paramByteBuf.readByte();
          b++;
        } 
      } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
        throw a(null);
      } 
      this.a = new String(arrayOfByte);
      this.d = paramByteBuf.readInt();
      this.c = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
      this.b = true;
    } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
      this.b = false;
      System.out.println("couldn't read bytes @SendChatMessage :(");
      return;
    } 
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    paramByteBuf.writeInt((this.a.getBytes()).length);
    paramByteBuf.writeBytes(this.a.getBytes());
    paramByteBuf.writeInt(this.d);
    ByteBufUtils.writeUTF8String(paramByteBuf, this.c.toString());
  }
  
  private static IndexOutOfBoundsException a(IndexOutOfBoundsException paramIndexOutOfBoundsException) {
    return paramIndexOutOfBoundsException;
  }
  
  public static class a implements IMessageHandler<gh, IMessage> {
    public IMessage a(gh param1gh, MessageContext param1MessageContext) {
      try {
        if (!param1gh.b) {
          System.out.println("recieved an unvalid message @SendChatMessage :(");
          return null;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (param1MessageContext.side.isClient()) {
          (Minecraft.func_71410_x()).field_71439_g.func_145747_a((ITextComponent)new TextComponentString(param1gh.a));
        } else {
          FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                Vec3d vec3d = ((em)em.g(param1gh.c).get(0)).M();
                ge.b.sendToAllAround(new gh(param1gh.a, param1gh.d, param1gh.c), new NetworkRegistry.TargetPoint(param1gh.d, vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, 40.0D));
              });
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gh.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */