package com.trolmastercard.sexmod;

import io.netty.buffer.ByteBuf;
import java.util.HashSet;
import java.util.UUID;
import net.minecraft.block.BlockChest;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;

public class h6 implements IMessage {
  boolean b = false;
  
  HashSet<BlockPos> c = new HashSet<>();
  
  boolean a;
  
  public h6() {}
  
  public h6(HashSet<BlockPos> paramHashSet, boolean paramBoolean) {
    this.c = paramHashSet;
    this.a = paramBoolean;
  }
  
  public h6(BlockPos paramBlockPos, boolean paramBoolean) {
    this.c.add(paramBlockPos);
    this.a = paramBoolean;
  }
  
  public void fromBytes(ByteBuf paramByteBuf) {
    this.a = paramByteBuf.readBoolean();
    int i = paramByteBuf.readInt();
    byte b = 0;
    try {
      while (b < i) {
        this.c.add(new BlockPos(paramByteBuf.readInt(), paramByteBuf.readInt(), paramByteBuf.readInt()));
        b++;
      } 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.b = true;
  }
  
  public void toBytes(ByteBuf paramByteBuf) {
    paramByteBuf.writeBoolean(this.a);
    paramByteBuf.writeInt(this.c.size());
    for (BlockPos blockPos : this.c) {
      paramByteBuf.writeInt(blockPos.func_177958_n());
      paramByteBuf.writeInt(blockPos.func_177956_o());
      paramByteBuf.writeInt(blockPos.func_177952_p());
    } 
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
  
  public static class a implements IMessageHandler<h6, IMessage> {
    public IMessage a(h6 param1h6, MessageContext param1MessageContext) {
      try {
        if (!param1h6.b) {
          System.out.println("received an invalid Message @SendBlocks :(");
          return null;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if (param1MessageContext.side.isClient()) {
          try {
            if (param1h6.a) {
              gm.a(param1h6.c);
            } else {
              gm.b(param1h6.c);
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          return null;
        } 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      FMLCommonHandler.instance().getMinecraftServerInstance().func_152344_a(() -> {
            UUID uUID1 = (param1MessageContext.getServerHandler()).field_147369_b.getPersistentID();
            UUID uUID2 = ax.a(uUID1);
            try {
              if (uUID2 == null)
                return; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            try {
              if (param1h6.c.size() != 1)
                return; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            World world = (param1MessageContext.getServerHandler()).field_147369_b.field_70170_p;
            for (BlockPos blockPos1 : param1h6.c) {
              IBlockState iBlockState = world.func_180495_p(blockPos1);
              BlockPos blockPos2 = null;
              if (iBlockState.func_177230_c() instanceof net.minecraft.block.BlockBed)
                blockPos2 = cj.a(blockPos1, iBlockState); 
              if (iBlockState.func_177230_c() instanceof BlockChest) {
                BlockChest.Type type = ((BlockChest)iBlockState.func_177230_c()).field_149956_a;
                try {
                  if (world.func_180495_p(blockPos1.func_177978_c()).func_177230_c() instanceof BlockChest && type.equals(((BlockChest)world.func_180495_p(blockPos1.func_177978_c()).func_177230_c()).field_149956_a))
                    blockPos2 = blockPos1.func_177978_c(); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                try {
                  if (world.func_180495_p(blockPos1.func_177974_f()).func_177230_c() instanceof BlockChest && type.equals(((BlockChest)world.func_180495_p(blockPos1.func_177974_f()).func_177230_c()).field_149956_a))
                    blockPos2 = blockPos1.func_177974_f(); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                try {
                  if (world.func_180495_p(blockPos1.func_177968_d()).func_177230_c() instanceof BlockChest && type.equals(((BlockChest)world.func_180495_p(blockPos1.func_177968_d()).func_177230_c()).field_149956_a))
                    blockPos2 = blockPos1.func_177968_d(); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
                try {
                  if (world.func_180495_p(blockPos1.func_177976_e()).func_177230_c() instanceof BlockChest && type.equals(((BlockChest)world.func_180495_p(blockPos1.func_177976_e()).func_177230_c()).field_149956_a))
                    blockPos2 = blockPos1.func_177976_e(); 
                } catch (RuntimeException runtimeException) {
                  throw a(null);
                } 
              } 
              try {
                if (blockPos2 == null)
                  try {
                    if (iBlockState.func_177230_c() instanceof net.minecraft.block.BlockBed)
                      return; 
                  } catch (RuntimeException runtimeException) {
                    throw a(null);
                  }  
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (param1h6.a) {
                  try {
                    if (iBlockState.func_177230_c() instanceof net.minecraft.block.BlockBed) {
                      ax.a(uUID2, blockPos1);
                      ax.a(uUID2, blockPos2);
                    } else {
                      ax.f(uUID2, blockPos1);
                      ax.f(uUID2, blockPos2);
                    } 
                  } catch (RuntimeException runtimeException) {
                    throw a(null);
                  } 
                } else {
                  try {
                    if (iBlockState.func_177230_c() instanceof net.minecraft.block.BlockBed) {
                      ax.e(uUID2, blockPos1);
                      ax.e(uUID2, blockPos2);
                    } else {
                      ax.d(uUID2, blockPos1);
                      ax.d(uUID2, blockPos2);
                    } 
                  } catch (RuntimeException runtimeException) {
                    throw a(null);
                  } 
                } 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              HashSet<BlockPos> hashSet = new HashSet();
              try {
                hashSet.add(blockPos1);
                if (blockPos2 != null)
                  hashSet.add(blockPos2); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              ge.b.sendTo(new h6(hashSet, param1h6.a), (param1MessageContext.getServerHandler()).field_147369_b);
            } 
          });
      return null;
    }
    
    private static RuntimeException a(RuntimeException param1RuntimeException) {
      return param1RuntimeException;
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\h6.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */