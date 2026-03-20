package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.HashSet;
import java.util.UUID;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;

public class fc implements IMessage {
  Boolean b = Boolean.valueOf(false);
  
  BlockPos a;
  
  public fc() {}
  
  public fc(BlockPos paramBlockPos) {
    this.a = paramBlockPos;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.a = new BlockPos(paramByteBuf.readInt(), paramByteBuf.readInt(), paramByteBuf.readInt());
    this.b = Boolean.valueOf(true);
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    paramByteBuf.writeInt(this.a.func_177958_n());
    paramByteBuf.writeInt(this.a.func_177956_o());
    paramByteBuf.writeInt(this.a.func_177952_p());
  }
  
  public static class a implements IMessageHandler<fc, IMessage> {
    public IMessage a(fc param1fc, MessageContext param1MessageContext) {
      try {
        if (param1fc.b.booleanValue())
          try {
            if (param1MessageContext.side.equals(Side.SERVER)) {
              FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
                    EntityPlayerMP entityPlayerMP = (param1MessageContext.getServerHandler()).field_147369_b;
                    UUID uUID = ax.a(entityPlayerMP.getPersistentID());
                    try {
                      if (uUID == null) {
                        System.out.println("not tribe for player");
                        return;
                      } 
                    } catch (RuntimeException runtimeException) {
                      throw a(null);
                    } 
                    int i = ax.h(uUID);
                    int j = (int)Math.floor(ax.j(uUID).size() / 2.0D);
                    try {
                      if (i > j) {
                        entityPlayerMP.func_145747_a((ITextComponent)new TextComponentString(String.format("Ur Tribe will only work for you, if %severyone%s of them has a %sbed", new Object[] { TextFormatting.RED, TextFormatting.WHITE, TextFormatting.RED })));
                        entityPlayerMP.func_145747_a((ITextComponent)new TextComponentString(String.format("%s%d/%d Beds", new Object[] { TextFormatting.YELLOW, Integer.valueOf(j), Integer.valueOf(i) })));
                        return;
                      } 
                    } catch (RuntimeException runtimeException) {
                      throw a(null);
                    } 
                    World world = ((EntityPlayer)entityPlayerMP).field_70170_p;
                    BlockPos blockPos = a(world, param1fc.a);
                    HashSet<BlockPos> hashSet = bs.a(world, blockPos, uUID);
                    ge.b.sendTo(new h6(hashSet, true), (param1MessageContext.getServerHandler()).field_147369_b);
                  });
              return null;
            } 
            System.out.println("received an invalid Message @FallTree :(");
            return null;
          } catch (RuntimeException runtimeException) {
            throw a(null);
          }  
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      System.out.println("received an invalid Message @FallTree :(");
      return null;
    }
    
    BlockPos a(World param1World, BlockPos param1BlockPos) {
      try {
        if (param1World.func_180495_p(param1BlockPos.func_177982_a(0, -1, 0)).func_177230_c() instanceof net.minecraft.block.BlockLog)
          return a(param1World, param1BlockPos.func_177982_a(0, -1, 0)); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (param1World.func_180495_p(param1BlockPos.func_177982_a(1, -1, 0)).func_177230_c() instanceof net.minecraft.block.BlockLog)
          return a(param1World, param1BlockPos.func_177982_a(1, -1, 0)); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (param1World.func_180495_p(param1BlockPos.func_177982_a(-1, -1, 0)).func_177230_c() instanceof net.minecraft.block.BlockLog)
          return a(param1World, param1BlockPos.func_177982_a(-1, -1, 0)); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (param1World.func_180495_p(param1BlockPos.func_177982_a(0, -1, 1)).func_177230_c() instanceof net.minecraft.block.BlockLog)
          return a(param1World, param1BlockPos.func_177982_a(0, -1, 1)); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (param1World.func_180495_p(param1BlockPos.func_177982_a(0, -1, -1)).func_177230_c() instanceof net.minecraft.block.BlockLog)
          return a(param1World, param1BlockPos.func_177982_a(0, -1, -1)); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (param1World.func_180495_p(param1BlockPos.func_177982_a(-1, -1, -1)).func_177230_c() instanceof net.minecraft.block.BlockLog)
          return a(param1World, param1BlockPos.func_177982_a(-1, -1, -1)); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (param1World.func_180495_p(param1BlockPos.func_177982_a(1, -1, 1)).func_177230_c() instanceof net.minecraft.block.BlockLog)
          return a(param1World, param1BlockPos.func_177982_a(1, -1, 1)); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (param1World.func_180495_p(param1BlockPos.func_177982_a(-1, -1, 1)).func_177230_c() instanceof net.minecraft.block.BlockLog)
          return a(param1World, param1BlockPos.func_177982_a(-1, -1, 1)); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (param1World.func_180495_p(param1BlockPos.func_177982_a(1, -1, -1)).func_177230_c() instanceof net.minecraft.block.BlockLog)
          return a(param1World, param1BlockPos.func_177982_a(1, -1, -1)); 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      return param1BlockPos;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fc.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */