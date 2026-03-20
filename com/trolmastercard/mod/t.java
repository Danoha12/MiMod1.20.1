package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class t implements IMessage {
  boolean c = false;
  
  UUID a;
  
  ItemStack b;
  
  public t() {}
  
  public t(UUID paramUUID, ItemStack paramItemStack) {
    this.a = paramUUID;
    this.b = paramItemStack;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.a = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.b = ByteBufUtils.readItemStack(paramByteBuf);
    this.c = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    ByteBufUtils.writeUTF8String(paramByteBuf, this.a.toString());
    ByteBufUtils.writeItemStack(paramByteBuf, this.b);
  }
  
  public static class a implements IMessageHandler<t, IMessage> {
    public IMessage a(t param1t, MessageContext param1MessageContext) {
      try {
        if (param1t.c)
          try {
            if (param1MessageContext.side == Side.SERVER) {
              FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                    InventoryPlayer inventoryPlayer = (FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_177451_a(param1t.a)).field_71071_by;
                    for (byte b = 0; b < inventoryPlayer.func_70302_i_(); b++) {
                      ItemStack itemStack = inventoryPlayer.func_70301_a(b);
                      try {
                        if (itemStack.func_77973_b().equals(param1t.b.func_77973_b())) {
                          itemStack.func_190918_g(param1t.b.func_190916_E());
                          break;
                        } 
                      } catch (RuntimeException runtimeException) {
                        throw a(null);
                      } 
                    } 
                  });
              return null;
            } 
            System.out.println("recieved an unvalid message @RemoveItems :(");
            return null;
          } catch (RuntimeException runtimeException) {
            throw a(null);
          }  
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      System.out.println("recieved an unvalid message @RemoveItems :(");
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\t.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */