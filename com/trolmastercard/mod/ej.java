package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class ej implements IMessage {
  boolean b = false;
  
  UUID a;
  
  public ej() {}
  
  public ej(UUID paramUUID) {
    this.a = paramUUID;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.a = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.b = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    ByteBufUtils.writeUTF8String(paramByteBuf, this.a.toString());
  }
  
  public static class a implements IMessageHandler<ej, IMessage> {
    public IMessage a(ej param1ej, MessageContext param1MessageContext) {
      try {
        if (param1ej.b)
          try {
            if (param1MessageContext.side == Side.SERVER) {
              FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                    ArrayList<em> arrayList = em.g(param1ej.a);
                    for (em em : arrayList) {
                      try {
                        if (em.field_70170_p.field_72995_K)
                          continue; 
                      } catch (RuntimeException runtimeException) {
                        throw a(null);
                      } 
                      try {
                        if (!(em instanceof eb))
                          continue; 
                      } catch (RuntimeException runtimeException) {
                        throw a(null);
                      } 
                      eb eb = (eb)em;
                      ItemStack itemStack = eb.ao;
                      gp gp = (gp)itemStack.func_77973_b();
                      gp.a((param1MessageContext.getServerHandler()).field_147369_b.field_70170_p, eb, EnumHand.MAIN_HAND);
                    } 
                  });
              return null;
            } 
            System.out.println("received an invalid message @CatActivateFishing :(");
            return null;
          } catch (RuntimeException runtimeException) {
            throw a(null);
          }  
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      System.out.println("received an invalid message @CatActivateFishing :(");
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\ej.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */