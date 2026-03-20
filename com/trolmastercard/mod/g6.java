package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class g6 implements IMessage {
  boolean a = false;
  
  HashMap<String, Float> b = new HashMap<>();
  
  public g6() {}
  
  public g6(HashMap<String, Float> paramHashMap) {
    this.b = paramHashMap;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    int i;
    try {
      if (!(Main.proxy instanceof ClientProxy)) {
        this.a = true;
        return;
      } 
    } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
      throw a(null);
    } 
    try {
      if (!br.b())
        return; 
    } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
      throw a(null);
    } 
    try {
      i = paramByteBuf.readInt();
    } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
      this.a = true;
      return;
    } 
    byte b = 0;
    try {
      while (b < i) {
        this.b.put(ByteBufUtils.readUTF8String(paramByteBuf), Float.valueOf(paramByteBuf.readFloat()));
        b++;
      } 
    } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
      throw a(null);
    } 
    this.a = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    try {
      if (Main.proxy instanceof ClientProxy)
        return; 
    } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
      throw a(null);
    } 
    paramByteBuf.writeInt(this.b.size());
    for (Map.Entry<String, Float> entry : this.b.entrySet()) {
      ByteBufUtils.writeUTF8String(paramByteBuf, (String)entry.getKey());
      paramByteBuf.writeFloat(((Float)entry.getValue()).floatValue());
    } 
  }
  
  private static IndexOutOfBoundsException a(IndexOutOfBoundsException paramIndexOutOfBoundsException) {
    return paramIndexOutOfBoundsException;
  }
  
  public static class a implements IMessageHandler<g6, IMessage> {
    public IMessage a(g6 param1g6, MessageContext param1MessageContext) {
      try {
        if (!param1g6.a) {
          System.out.println("received an invalid Message @RequestServerModelAvailability :(");
          return null;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (param1MessageContext.side.isClient()) {
          try {
            if (!br.b())
              return null; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          ArrayList<String> arrayList = new ArrayList();
          for (Map.Entry<String, Float> entry : param1g6.b.entrySet()) {
            String str = (String)entry.getKey();
            try {
              if (!br.f(str)) {
                arrayList.add(str);
                continue;
              } 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            float f1 = br.i(str);
            float f2 = ((Float)entry.getValue()).floatValue();
            try {
              if (f2 > f1)
                arrayList.add(str); 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
          } 
          return new cu(arrayList);
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> ge.b.sendTo(new g6(br.e()), (param1MessageContext.getServerHandler()).field_147369_b));
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\g6.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */