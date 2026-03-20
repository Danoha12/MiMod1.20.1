package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.List;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.server.management.PlayerList;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class g9 implements IMessage {
  boolean c = false;
  
  UUID d;
  
  UUID a;
  
  String b;
  
  public g9() {}
  
  public g9(UUID paramUUID1, UUID paramUUID2, String paramString) {
    this.d = paramUUID1;
    this.a = paramUUID2;
    this.b = paramString;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.d = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.a = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.b = ByteBufUtils.readUTF8String(paramByteBuf);
    this.c = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    ByteBufUtils.writeUTF8String(paramByteBuf, this.d.toString());
    ByteBufUtils.writeUTF8String(paramByteBuf, this.a.toString());
    ByteBufUtils.writeUTF8String(paramByteBuf, this.b);
  }
  
  public static class a implements IMessageHandler<g9, IMessage> {
    public IMessage a(g9 param1g9, MessageContext param1MessageContext) {
      try {
        if (param1g9.c)
          try {
            if (param1MessageContext.side == Side.SERVER) {
              FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                    List<ff> list = ax.n(param1g9.d);
                    EyeAndKoboldColor eyeAndKoboldColor = null;
                    for (ff ff : list) {
                      try {
                        if (ff.J())
                          continue; 
                      } catch (RuntimeException runtimeException) {
                        throw a(null);
                      } 
                      EntityDataManager entityDataManager = ff.func_184212_Q();
                      entityDataManager.func_187227_b(em.v, param1g9.a.toString());
                      entityDataManager.func_187227_b(ff.aU, param1g9.b);
                      eyeAndKoboldColor = EyeAndKoboldColor.valueOf((String)entityDataManager.func_187225_a(ff.N));
                    } 
                    try {
                      if (eyeAndKoboldColor == null)
                        return; 
                    } catch (RuntimeException runtimeException) {
                      throw a(null);
                    } 
                    PlayerList playerList = FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al();
                    String str = (param1MessageContext.getServerHandler()).field_147369_b.func_70005_c_();
                    for (EntityPlayer entityPlayer : playerList.func_181057_v()) {
                      entityPlayer.func_145747_a((ITextComponent)new TextComponentString(String.format("%s formed the " + eyeAndKoboldColor.getTextColor() + "%s " + TextFormatting.WHITE + "Tribe", new Object[] { str, param1g9.b })));
                    } 
                    ax.a(param1g9.d, true);
                    ax.a(param1g9.d, (param1MessageContext.getServerHandler()).field_147369_b.getPersistentID());
                  });
              return null;
            } 
            System.out.println("received an invalid message @ClaimTribe :(");
            return null;
          } catch (RuntimeException runtimeException) {
            throw a(null);
          }  
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      System.out.println("received an invalid message @ClaimTribe :(");
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\g9.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */