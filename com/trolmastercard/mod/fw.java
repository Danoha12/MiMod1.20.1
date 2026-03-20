package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class fw implements IMessage {
  boolean a = false;
  
  String c;
  
  List<Integer> d = new ArrayList<>();
  
  UUID b;
  
  public fw() {}
  
  public fw(String paramString, UUID paramUUID) {
    this.c = paramString;
    this.b = paramUUID;
  }
  
  public fw(String paramString, UUID paramUUID, List<Integer> paramList) {
    this.c = paramString;
    this.b = paramUUID;
    this.d = paramList;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.c = ByteBufUtils.readUTF8String(paramByteBuf);
    this.b = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    int i = paramByteBuf.readInt();
    byte b = 0;
    try {
      while (b < i) {
        this.d.add(Integer.valueOf(paramByteBuf.readInt()));
        b++;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.a = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    ByteBufUtils.writeUTF8String(paramByteBuf, this.c);
    ByteBufUtils.writeUTF8String(paramByteBuf, this.b.toString());
    paramByteBuf.writeInt(this.d.size());
    Iterator<Integer> iterator = this.d.iterator();
    while (iterator.hasNext()) {
      int i = ((Integer)iterator.next()).intValue();
      paramByteBuf.writeInt(i);
    } 
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
  
  public static class a implements IMessageHandler<fw, IMessage> {
    public IMessage a(fw param1fw, MessageContext param1MessageContext) {
      try {
        if (param1fw.a)
          try {
            if (param1MessageContext.side == Side.SERVER) {
              FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                    em em = em.a(param1fw.b);
                    try {
                    
                    } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                      throw a(null);
                    } 
                    boolean bool = (param1fw.d.size() > 0) ? true : false;
                    boolean bool1 = false;
                    if (bool) {
                      bool1 = a(em, param1fw.d);
                      try {
                        if (bool1)
                          em.a(param1fw.d); 
                      } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                        throw a(null);
                      } 
                    } 
                    try {
                      if (!(em instanceof ei)) {
                        em.f(param1fw.c);
                        return;
                      } 
                    } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                      throw a(null);
                    } 
                    EntityPlayerMP entityPlayerMP = (param1MessageContext.getServerHandler()).field_147369_b;
                    NBTTagCompound nBTTagCompound = entityPlayerMP.getEntityData();
                    ei ei = ei.g((EntityPlayer)entityPlayerMP);
                    try {
                      if (ei == null)
                        return; 
                    } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                      throw a(null);
                    } 
                    fy fy = fy.a((Entity)ei);
                    try {
                      nBTTagCompound.func_74778_a("sexmod:CustomModel" + fy.toString(), param1fw.c);
                      if (bool)
                        try {
                          if (bool1)
                            nBTTagCompound.func_74778_a("sexmod:GirlSpecific" + fy.toString(), em.c(param1fw.d)); 
                        } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                          throw a(null);
                        }  
                    } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
                      throw a(null);
                    } 
                  });
              return null;
            } 
            System.out.println("received an invalid message @UploadModelString :(");
            return null;
          } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw a(null);
          }  
      } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
        throw a(null);
      } 
      System.out.println("received an invalid message @UploadModelString :(");
      return null;
    }
    
    boolean a(em param1em, List<Integer> param1List) {
      ArrayList<Integer> arrayList = param1em.D();
      try {
        byte b = 0;
        while (true) {
          try {
            if (b < arrayList.size()) {
              if (((Integer)arrayList.get(b)).intValue() <= ((Integer)param1List.get(b)).intValue())
                return false; 
              b++;
              continue;
            } 
          } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            throw a(null);
          } 
          return true;
        } 
      } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
        return false;
      } 
    }
    
    private static IndexOutOfBoundsException a(IndexOutOfBoundsException param1IndexOutOfBoundsException) {
      return param1IndexOutOfBoundsException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fw.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */