package com.trolmastercard.sexmod;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.profiler.Profiler;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.GameType;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomePlains;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class gj extends WorldClient {
  public Biome getBiomeForCoordsBody(BlockPos paramBlockPos) {
    return (Biome)new BiomePlains(false, (new Biome.BiomeProperties("Plains")).func_185398_c(0.125F).func_185400_d(0.05F).func_185400_d(0.8F).func_185395_b(0.4F));
  }
  
  public void func_175685_c(BlockPos paramBlockPos, Block paramBlock, boolean paramBoolean) {
    super.func_175685_c(paramBlockPos, paramBlock, paramBoolean);
  }
  
  public void markAndNotifyBlock(BlockPos paramBlockPos, Chunk paramChunk, IBlockState paramIBlockState1, IBlockState paramIBlockState2, int paramInt) {}
  
  public float getSunBrightnessFactor(float paramFloat) {
    return 1.0F;
  }
  
  @SideOnly(Side.CLIENT)
  public float getSunBrightnessBody(float paramFloat) {
    return 1.0F;
  }
  
  public void updateWeatherBody() {}
  
  public boolean canBlockFreezeBody(BlockPos paramBlockPos, boolean paramBoolean) {
    return false;
  }
  
  public boolean canSnowAtBody(BlockPos paramBlockPos, boolean paramBoolean) {
    return false;
  }
  
  public gj() {
    super(new f5(Minecraft.func_71410_x()), new WorldSettings(0L, GameType.SURVIVAL, false, false, WorldType.field_77138_c), 0, EnumDifficulty.HARD, new Profiler());
    this.field_73011_w.func_76558_a((World)this);
  }
  
  public boolean canMineBlockBody(EntityPlayer paramEntityPlayer, BlockPos paramBlockPos) {
    return false;
  }
  
  public boolean isSideSolid(BlockPos paramBlockPos, EnumFacing paramEnumFacing) {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (paramBlockPos.func_177956_o() <= 63);
  }
  
  public boolean isSideSolid(BlockPos paramBlockPos, EnumFacing paramEnumFacing, boolean paramBoolean) {
    try {
    
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return (paramBlockPos.func_177956_o() <= 63);
  }
  
  public int countEntities(EnumCreatureType paramEnumCreatureType, boolean paramBoolean) {
    return 0;
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gj.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */