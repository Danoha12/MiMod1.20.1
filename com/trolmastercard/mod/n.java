package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class n implements IMessage {
  boolean b;
  
  UUID d;
  
  String a;
  
  String c;
  
  public n() {
    this.b = false;
  }
  
  public n(UUID paramUUID, String paramString1, String paramString2) {
    this.d = paramUUID;
    this.a = paramString1;
    this.c = paramString2;
    this.b = true;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.d = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.a = ByteBufUtils.readUTF8String(paramByteBuf);
    this.c = ByteBufUtils.readUTF8String(paramByteBuf);
    this.b = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    try {
      ByteBufUtils.writeUTF8String(paramByteBuf, this.d.toString());
      ByteBufUtils.writeUTF8String(paramByteBuf, this.a);
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ByteBufUtils.writeUTF8String(paramByteBuf, (this.c == null) ? "null" : this.c);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
  
  public static class a implements IMessageHandler<n, IMessage> {
    public IMessage a(n param1n, MessageContext param1MessageContext) {
      try {
        if (!param1n.b) {
          System.out.println("received an invalid message @ChangeDataParameter :(");
          return null;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
            em em = em.a(param1n.d);
            try {
              if (em == null)
                return; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            String str = param1n.a;
            byte b = -1;
            try {
              switch (str.hashCode()) {
                case -1287492899:
                  if (str.equals("pregnant"))
                    b = 0; 
                  break;
                case 1452134704:
                  if (str.equals("currentModel"))
                    b = 1; 
                  break;
                case 1712351503:
                  if (str.equals("currentAction"))
                    b = 2; 
                  break;
                case 679533008:
                  if (str.equals("animationFollowUp"))
                    b = 3; 
                  break;
                case -1206220351:
                  if (str.equals("playerSheHasSexWith"))
                    b = 4; 
                  break;
                case -815590653:
                  if (str.equals("targetPos"))
                    b = 5; 
                  break;
                case -1081267614:
                  if (str.equals("master"))
                    b = 6; 
                  break;
                case -395351248:
                  if (str.equals("walk speed"))
                    b = 7; 
                  break;
                case -1243330214:
                  if (str.equals("shouldbeattargetpos"))
                    b = 8; 
                  break;
              } 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            try {
              String[] arrayOfString;
              Vec3d vec3d;
              switch (b) {
                case 0:
                  em.func_184212_Q().func_187227_b(fn.U, Integer.valueOf(param1n.c));
                  break;
                case 1:
                  em.func_184212_Q().func_187227_b(em.D, Integer.valueOf(param1n.c));
                  break;
                case 2:
                  try {
                    if (fp.valueOf(param1n.c) == fp.ATTACK)
                      try {
                        if (em.y() != fp.NULL)
                          break; 
                      } catch (RuntimeException runtimeException) {
                        throw a(null);
                      }  
                  } catch (RuntimeException runtimeException) {
                    throw a(null);
                  } 
                  em.b(fp.valueOf(param1n.c));
                  break;
                case 3:
                  em.func_184212_Q().func_187227_b(em.h, param1n.c);
                  break;
                case 4:
                  try {
                    if (param1n.c.equals("null")) {
                      em.e((UUID)null);
                      break;
                    } 
                  } catch (RuntimeException runtimeException) {
                    throw a(null);
                  } 
                  em.e(UUID.fromString(param1n.c));
                  break;
                case 5:
                  arrayOfString = param1n.c.split("f");
                  vec3d = new Vec3d(Double.parseDouble(arrayOfString[0]), Double.parseDouble(arrayOfString[1]), Double.parseDouble(arrayOfString[2]));
                  em.c(vec3d);
                  break;
                case 6:
                  em.func_184212_Q().func_187227_b(em.v, param1n.c);
                  break;
                case 7:
                  em.func_184212_Q().func_187227_b(em.a, param1n.c);
                  break;
                case 8:
                  em.func_184212_Q().func_187227_b(em.G, Boolean.valueOf(param1n.c));
                  break;
              } 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
          });
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\n.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */