package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.ArrayList;
import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.WorldServer;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class gg implements IMessage {
  boolean b;
  
  UUID a;
  
  public gg() {}
  
  public gg(UUID paramUUID) {
    this.a = paramUUID;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.a = UUID.fromString(ByteBufUtils.readUTF8String(paramByteBuf));
    this.b = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    ByteBufUtils.writeUTF8String(paramByteBuf, this.a.toString());
  }
  
  public static class a implements IMessageHandler<gg, IMessage> {
    public IMessage a(gg param1gg, MessageContext param1MessageContext) {
      try {
        if (param1gg.b)
          try {
            if (param1MessageContext.side == Side.SERVER) {
              FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                    ArrayList<em> arrayList = em.g(param1gg.a);
                    for (em em : arrayList) {
                      try {
                        if (em.field_70170_p.field_72995_K)
                          continue; 
                      } catch (RuntimeException runtimeException) {
                        throw a(null);
                      } 
                      try {
                        if (em.y() != fp.THROW_PEARL) {
                          em.b(fp.THROW_PEARL);
                          em.b((float)Math.atan2(em.field_70161_v - em.l.field_72449_c, em.field_70165_t - em.l.field_72450_a) * 57.29578F + 90.0F);
                          em.c(em.func_174791_d());
                          em.func_184212_Q().func_187227_b(em.G, Boolean.valueOf(true));
                          em.q = null;
                          continue;
                        } 
                      } catch (RuntimeException runtimeException) {
                        throw a(null);
                      } 
                      if (em.q == null) {
                        float f = (float)em.func_174791_d().func_72438_d(em.l);
                        em.q = new ho(em.field_70170_p, (EntityLivingBase)em);
                        em.q.func_70186_c(em.l.field_72450_a - em.field_70165_t, em.l.field_72448_b - em.field_70163_u, em.l.field_72449_c - em.field_70161_v, Math.min(4.0F, f * 0.1F), 0.0F);
                        em.field_70170_p.func_72838_d((Entity)em.q);
                        continue;
                      } 
                      WorldServer worldServer = (WorldServer)em.field_70170_p;
                      byte b = 0;
                      try {
                        while (b < 32) {
                          worldServer.func_180505_a(EnumParticleTypes.PORTAL, false, em.field_70165_t, em.field_70163_u + r.f.nextDouble() * 2.0D, em.field_70161_v, 32, 0.2D, 0.2D, 0.2D, r.f.nextGaussian(), new int[0]);
                          b++;
                        } 
                      } catch (RuntimeException runtimeException) {
                        throw a(null);
                      } 
                      em.func_70107_b(em.l.field_72450_a, em.l.field_72448_b, em.l.field_72449_c);
                      em.q = null;
                      em.b(fp.NULL);
                      em.func_184212_Q().func_187227_b(em.G, Boolean.valueOf(false));
                      em.x();
                    } 
                  });
              return null;
            } 
            System.out.println("received an invalid message @SendCompanionHome :(");
            return null;
          } catch (RuntimeException runtimeException) {
            throw a(null);
          }  
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      System.out.println("received an invalid message @SendCompanionHome :(");
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gg.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */