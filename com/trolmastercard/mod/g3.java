package com.trolmastercard.sexmod;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.init.Biomes;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.Rotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.IChunkProvider;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraft.world.storage.WorldSavedData;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class g3 extends WorldSavedData implements IWorldGenerator {
  static final String j = "sexmod:generation";
  
  static final int h = 156;
  
  static final int a = 62;
  
  static final int b = 6;
  
  final double f = 0.004000000189989805D;
  
  public static boolean i = true;
  
  final List<b> e = new ArrayList<>();
  
  final List<a> d = new ArrayList<>();
  
  private static g3 g = null;
  
  static boolean c = true;
  
  public static g3 b() {
    try {
      if (g == null)
        g = new g3(); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return g;
  }
  
  public g3(String paramString) {
    this();
  }
  
  private g3() {
    super("sexmod:generation");
    g = this;
    this.e.add(new b("ellie", new HashSet<>(Arrays.asList(new Biome[] { Biomes.field_150578_U, Biomes.field_150584_S, Biomes.field_76768_g, Biomes.field_150585_R }, )), new Vec3i(30, 27, 26), 9, true));
    this.e.add(new b("jenny", new HashSet<>(Arrays.asList(new Biome[] { Biomes.field_76772_c, Biomes.field_76767_f }, )), new Vec3i(9, 4, 9), 1, true));
    this.e.add(new b("ellie", new HashSet<>(Arrays.asList(new Biome[] { Biomes.field_150578_U, Biomes.field_150584_S, Biomes.field_76768_g, Biomes.field_150585_R }, )), new Vec3i(30, 27, 26), 9, true));
    this.e.add(new b("bia", new HashSet<>(Arrays.asList(new Biome[] { Biomes.field_185448_Z, Biomes.field_150583_P }, )), new Vec3i(11, 9, 15), 2, true));
    this.e.add(new b("luna", new HashSet<>(Arrays.asList(new Biome[] { Biomes.field_76771_b, Biomes.field_150575_M }, )), new Vec3i(3, 7, 10), 0, false));
  }
  
  public void a() {
    this.d.clear();
  }
  
  @SubscribeEvent
  public void a(WorldEvent.Save paramSave) {
    World world = paramSave.getWorld();
    world.func_175693_T().func_75745_a("sexmod:generation", this);
    func_76185_a();
  }
  
  @SubscribeEvent
  public void a(WorldEvent.Load paramLoad) {
    World world = paramLoad.getWorld();
    world.func_175693_T().func_75742_a(g3.class, "sexmod:generation");
  }
  
  public void func_76184_a(NBTTagCompound paramNBTTagCompound) {
    a();
    NBTTagCompound nBTTagCompound = paramNBTTagCompound.func_74775_l("sexmod:generation");
    for (byte b = 0;; b++) {
      String str1 = nBTTagCompound.func_74779_i("sexmod:name" + b);
      String str2 = nBTTagCompound.func_74779_i("sexmod:pos" + b);
      try {
        if ("".equals(str1))
          break; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      try {
        if ("".equals(str2))
          break; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      this.d.add(new a(a(str2), str1));
    } 
  }
  
  public NBTTagCompound func_189551_b(NBTTagCompound paramNBTTagCompound) {
    paramNBTTagCompound.func_74782_a("sexmod:generation", (NBTBase)new NBTTagCompound());
    NBTTagCompound nBTTagCompound = new NBTTagCompound();
    byte b = 0;
    for (a a : this.d) {
      nBTTagCompound.func_74778_a("sexmod:name" + b, a.a);
      nBTTagCompound.func_74778_a("sexmod:pos" + b++, a(a.b));
    } 
    paramNBTTagCompound.func_74782_a("sexmod:generation", (NBTBase)nBTTagCompound);
    return paramNBTTagCompound;
  }
  
  static String a(e1 parame1) {
    return parame1.c + "|" + parame1.b;
  }
  
  static e1 a(String paramString) {
    String[] arrayOfString = paramString.split("\\|");
    return new e1(Integer.parseInt(arrayOfString[0]), Integer.parseInt(arrayOfString[1]));
  }
  
  public void generate(Random paramRandom, int paramInt1, int paramInt2, World paramWorld, IChunkGenerator paramIChunkGenerator, IChunkProvider paramIChunkProvider) {
    try {
      if (!i)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (paramWorld.func_175624_G() == WorldType.field_77138_c)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    b(paramWorld, paramRandom, paramInt1, paramInt2);
    a(paramWorld, paramRandom, paramInt1, paramInt2);
    a(paramRandom, paramInt1, paramInt2, paramWorld);
  }
  
  void a(Random paramRandom, int paramInt1, int paramInt2, World paramWorld) {
    try {
      if (!c)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    c = false;
    for (b b : this.e)
      a(b, paramRandom, paramInt1, paramInt2, paramWorld); 
    c = true;
  }
  
  void a(b paramb, Random paramRandom, int paramInt1, int paramInt2, World paramWorld) {
    for (a a : this.d) {
      try {
      
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
      boolean bool1 = a.a.equals(paramb.f) ? true : true;
      try {
        if (a.b.a(paramInt1, paramInt2) < bool1)
          return; 
      } catch (RuntimeException runtimeException) {
        throw a(null);
      } 
    } 
    int i = paramb.c.func_177958_n();
    int j = paramb.c.func_177952_p();
    int k = paramInt1 * 16 + (16 - i) / 2;
    int m = paramInt2 * 16 + (16 - j) / 2;
    Biome biome = paramWorld.field_73011_w.getBiomeForCoords(new BlockPos(k, 80, m));
    try {
      if (!paramb.e.contains(biome))
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    int n = Integer.MIN_VALUE;
    int i1 = Integer.MAX_VALUE;
    int i2;
    for (i2 = k; i2 < k + i; i2++) {
      for (int i4 = m; i4 < m + j; i4++) {
        int i5 = cj.a(paramWorld, i2, i4);
        try {
          if (paramb.d)
            try {
              if (paramWorld.func_180495_p(new BlockPos(i2, i5, i4)).func_177230_c() == Blocks.field_150355_j)
                return; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            }  
        } catch (RuntimeException runtimeException) {
          throw a(null);
        } 
        if (i5 > n)
          n = i5; 
        if (i5 < i1)
          i1 = i5; 
      } 
    } 
    try {
      if (n - i1 > paramb.a)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    i2 = n;
    try {
      this.d.add(new a(new e1(paramInt1, paramInt2), paramb.f));
      paramb.b.func_180709_b(paramWorld, paramRandom, new BlockPos(k, i2, m));
      if (!paramb.d)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    boolean bool = true;
    for (int i3 = i2 - 1; bool; i3--) {
      bool = false;
      Vec3i vec3i = new Vec3i(i + 2, 0, j + 2);
      k--;
      m--;
      for (int i4 = k; i4 < k + vec3i.func_177958_n(); i4++) {
        for (int i5 = m; i5 < m + vec3i.func_177952_p(); i5++) {
          BlockPos blockPos = new BlockPos(i4, i3, i5);
          IBlockState iBlockState = paramWorld.func_180495_p(blockPos);
          try {
            if (iBlockState.func_177230_c().func_176205_b((IBlockAccess)paramWorld, blockPos)) {
              try {
              
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              iBlockState = paramWorld.func_175678_i(blockPos) ? Blocks.field_150349_c.func_176223_P() : Blocks.field_150346_d.func_176223_P();
              paramWorld.func_175656_a(blockPos, iBlockState);
              bool = true;
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
        } 
      } 
    } 
  }
  
  void b(World paramWorld, Random paramRandom, int paramInt1, int paramInt2) {
    try {
      if (paramRandom.nextDouble() > 0.004000000189989805D)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    int i = paramInt1 * 16 + 8;
    int j = paramInt2 * 16 + 8;
    int k = cj.a(paramWorld, i, j);
    try {
      if (paramWorld.func_180495_p(new BlockPos(i, k, j)).func_185904_a().func_76224_d())
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    ax.a(paramWorld, new Vec3d(i, k, j));
  }
  
  void a(World paramWorld, Random paramRandom, int paramInt1, int paramInt2) {
    int i = 16 * paramInt1 + 3;
    int j = 16 * paramInt2 + 3;
    int k = paramRandom.nextInt(255);
    BlockPos blockPos = new BlockPos(i, k, j);
    ArrayList arrayList = new ArrayList();
    for (byte b = 0; b <= e3.ah.func_177958_n(); b++) {
      for (byte b1 = -1; b1 <= e3.ah.func_177956_o(); b1++) {
        byte b2 = 0;
        while (true)
          b2++; 
        continue;
      } 
    } 
    try {
      if (arrayList.size() != 0)
        try {
          if (arrayList.size() <= 4) {
            Rotation rotation;
            BlockPos blockPos1 = null;
            for (BlockPos blockPos2 : arrayList) {
              BlockPos blockPos3 = blockPos2;
              BlockPos blockPos4 = blockPos.func_177982_a(6, 0, 6);
              blockPos3 = blockPos3.func_177973_b((Vec3i)blockPos4);
              try {
                if (Math.abs(blockPos3.func_177958_n()) == Math.abs(blockPos3.func_177952_p()))
                  continue; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (Math.abs(blockPos3.func_177958_n()) == Math.abs(blockPos3.func_177952_p()) - 1)
                  continue; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              try {
                if (Math.abs(blockPos3.func_177958_n()) - 1 == Math.abs(blockPos3.func_177952_p()))
                  continue; 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              blockPos1 = blockPos3;
            } 
            try {
              if (blockPos1 == null)
                return; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            Vec3i vec3i = new Vec3i(0, 0, 0);
            float f = 0.0F;
            if (blockPos1.func_177952_p() == -6) {
              rotation = Rotation.NONE;
              vec3d = e3.aB;
              f = 180.0F;
            } else if (blockPos1.func_177958_n() == 5) {
              rotation = Rotation.CLOCKWISE_90;
              vec3d = e3.ao;
              vec3i = new Vec3i(e3.ah.func_177958_n() - 1, 0, 0);
              f = -90.0F;
            } else if (blockPos1.func_177952_p() == 5) {
              rotation = Rotation.CLOCKWISE_180;
              vec3d = e3.aM;
              vec3i = new Vec3i(e3.ah.func_177958_n() - 1, 0, e3.ah.func_177952_p() - 1);
            } else {
              rotation = Rotation.COUNTERCLOCKWISE_90;
              vec3d = e3.U;
              vec3i = new Vec3i(0, 0, e3.ah.func_177952_p() - 1);
              f = 90.0F;
            } 
            (new b4("goblin")).a(paramWorld, blockPos.func_177982_a(0, -1, 0).func_177971_a(vec3i), rotation);
            vec3d.func_72441_c(vec3i.func_177958_n(), vec3i.func_177956_o(), vec3i.func_177952_p());
            Vec3d vec3d = new Vec3d(blockPos.func_177958_n() + vec3d.field_72450_a + 0.5D, blockPos.func_177956_o() + vec3d.field_72448_b, blockPos.func_177952_p() + vec3d.field_72449_c + 0.5D);
            e3 e3 = new e3(paramWorld, true, f, vec3d);
            e3.field_98038_p = true;
            paramWorld.func_72838_d((Entity)e3);
            paramWorld.func_72964_e(paramInt1, paramInt2).func_76630_e();
            return;
          } 
          return;
        } catch (RuntimeException runtimeException) {
          throw a(null);
        }  
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
  
  static class a {
    e1 b;
    
    String a;
    
    public a(e1 param1e1, String param1String) {
      this.b = param1e1;
      this.a = param1String;
    }
  }
  
  static class b {
    public final String f;
    
    public final b4 b;
    
    public final HashSet<Biome> e;
    
    public final Vec3i c;
    
    public final boolean d;
    
    public final int a;
    
    public b(String param1String, HashSet<Biome> param1HashSet, Vec3i param1Vec3i, int param1Int, boolean param1Boolean) {
      this.f = param1String;
      this.e = param1HashSet;
      this.c = param1Vec3i;
      this.d = param1Boolean;
      this.a = param1Int;
      this.b = new b4(param1String);
    }
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\g3.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */