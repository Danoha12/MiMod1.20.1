package com.trolmastercard.sexmod;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityWitherSkeleton;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.Packet;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.play.server.SPacketEntity;
import net.minecraft.network.play.server.SPacketEntityVelocity;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.network.NetworkRegistry;

public enum h8 {
  CHANGE_POSITION, SUMMON_SKELETON, ATTACK_SWORD, RAPE;
  
  final h_ a;
  
  final b2 f;
  
  final ao c;
  
  final u b;
  
  final g1 d;
  
  public final boolean applyAttackCoolDown;
  
  public final boolean onlyDoThisOnPlayers;
  
  h8(b2 paramb2, ao paramao, h_ paramh_, u paramu, boolean paramBoolean1, g1 paramg1, boolean paramBoolean2) {
    this.a = paramh_;
    this.f = paramb2;
    this.c = paramao;
    this.b = paramu;
    this.applyAttackCoolDown = paramBoolean1;
    this.d = paramg1;
    this.onlyDoThisOnPlayers = paramBoolean2;
  }
  
  public void b(f_ paramf_) {
    this.f.a(paramf_);
  }
  
  public boolean c(f_ paramf_) {
    return this.a.a(paramf_);
  }
  
  public void a(f_ paramf_) {
    this.c.a(paramf_);
  }
  
  public void e(f_ paramf_) {
    this.b.a(paramf_);
  }
  
  public boolean d(f_ paramf_) {
    return this.d.a(paramf_);
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
  
  static {
    CHANGE_POSITION = new h8("CHANGE_POSITION", 0, paramf_ -> {
          World world = paramf_.field_70170_p;
          BlockPos blockPos1 = paramf_.func_180425_c();
          BlockPos blockPos2 = paramf_.M().func_180425_c();
          ArrayList<Vec3i> arrayList = new ArrayList();
          HashMap<Object, Object> hashMap = new HashMap<>();
          boolean bool1 = false;
          try {
          
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          boolean bool2 = !world.func_175623_d(blockPos1.func_177977_b()) ? true : false;
          for (byte b = -10; b < 10; b++) {
            byte b1 = -10;
            while (b1 < 10) {
              byte b3 = -10;
              while (true)
                b1++; 
            } 
          } 
          if (!hashMap.isEmpty()) {
            ArrayList<Map.Entry> arrayList1 = new ArrayList(hashMap.entrySet());
            arrayList1.sort(());
            paramf_.O = new Vec3d((Vec3i)((Map.Entry)arrayList1.get(be.a(arrayList1.size() - 1))).getKey());
          } else {
            try {
              if (arrayList.isEmpty()) {
                paramf_.O = new Vec3d((Vec3i)blockPos2.func_177963_a(be.a(10.0F, true), be.a(10.0F, false), be.a(10.0F, true)));
              } else {
                paramf_.O = new Vec3d(arrayList.get(r.f.nextInt(arrayList.size())));
              } 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
          } 
          paramf_.bL = null;
          paramf_.b(0);
          paramf_.b(fp.FLY);
          ge.b.sendToAllTracking(new a1(paramf_.f()), (Entity)paramf_);
        }paramf_ -> {
          Vec3d vec3d1 = paramf_.func_174791_d();
          Vec3d vec3d2 = paramf_.O;
          try {
            if (vec3d2 == null)
              return; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          paramf_.bL = vec3d1;
          int i = paramf_.ar();
          try {
            paramf_.b(i + 1);
            if (i != 0)
              return; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          Vec3d vec3d3 = vec3d2.func_178788_d(vec3d1);
          Vec3d vec3d4 = vec3d3.func_72432_b();
          paramf_.field_70159_w = vec3d4.field_72450_a * 0.6000000238418579D;
          paramf_.field_70179_y = vec3d4.field_72449_c * 0.6000000238418579D;
          paramf_.field_70181_x = be.b(vec3d3.field_72448_b * 0.6000000238418579D, -0.6000000238418579D, 0.6000000238418579D);
        }paramf_ -> {
          try {
          
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          return (paramf_.ar() > 23);
        }paramf_ -> {
          paramf_.b(Vec3d.field_186680_a);
          paramf_.b(0);
          paramf_.bL = null;
        }false, paramf_ -> true, false);
    SUMMON_SKELETON = new h8("SUMMON_SKELETON", 1, paramf_ -> {
          paramf_.b(fp.SUMMON_SKELETON);
          paramf_.ad = 0;
          EntityDataManager entityDataManager = paramf_.func_184212_Q();
          entityDataManager.func_187227_b(f_.bN, Boolean.valueOf(true));
          entityDataManager.func_187227_b(f_.b7, Boolean.valueOf(true));
          entityDataManager.func_187227_b(f_.ay, Boolean.valueOf(paramf_.func_70681_au().nextBoolean()));
          em.a(paramf_, c.GIRLS_GALATH_STRONGCHARGE, true);
        }paramf_ -> {
          try {
            paramf_.b(Vec3d.field_186680_a);
            if (paramf_.ad != 30.0F)
              return; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          f_.a(paramf_, 0.0F);
          Vec3d vec3d1 = paramf_.func_174791_d();
          Vec3d vec3d2 = paramf_.M().func_174791_d();
          Random random = paramf_.func_70681_au();
          boolean bool = ((Boolean)paramf_.func_184212_Q().func_187225_a(f_.ay)).booleanValue();
          try {
            if (((Boolean)paramf_.func_184212_Q().func_187225_a(f_.bN)).booleanValue()) {
              try {
              
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              Vec3d vec3d3 = vec3d1.func_178787_e(ck.a(bool ? ck.c(f_.bz) : f_.bz, 180.0F + paramf_.field_70761_aq));
              Vec3d vec3d4 = vec3d2.func_178788_d(vec3d3).func_72432_b();
              vec3d4 = new Vec3d(vec3d4.field_72450_a + random.nextDouble() * 0.30000001192092896D, vec3d4.field_72448_b + random.nextDouble() * 0.30000001192092896D, vec3d4.field_72449_c + random.nextDouble() * 0.30000001192092896D);
              vec3d4 = vec3d4.func_72432_b();
              Vec3d vec3d5 = new Vec3d(vec3d4.field_72450_a * 0.4000000059604645D, vec3d4.field_72448_b * 0.4000000059604645D, vec3d4.field_72449_c * 0.4000000059604645D);
              c4 c4 = new c4(paramf_.field_70170_p, paramf_, vec3d5);
              c4.func_70634_a(vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c);
              paramf_.field_70170_p.func_72838_d((Entity)c4);
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          try {
            if (((Boolean)paramf_.func_184212_Q().func_187225_a(f_.b7)).booleanValue()) {
              try {
              
              } catch (RuntimeException runtimeException) {
                throw a(null);
              } 
              Vec3d vec3d3 = vec3d1.func_178787_e(ck.a(bool ? ck.c(f_.bC) : f_.bC, 180.0F + paramf_.field_70761_aq));
              Vec3d vec3d4 = vec3d2.func_178788_d(vec3d3).func_72432_b();
              vec3d4 = new Vec3d(vec3d4.field_72450_a + random.nextDouble() * 0.30000001192092896D, vec3d4.field_72448_b + random.nextDouble() * 0.30000001192092896D, vec3d4.field_72449_c + random.nextDouble() * 0.30000001192092896D);
              vec3d4 = vec3d4.func_72432_b();
              Vec3d vec3d5 = new Vec3d(vec3d4.field_72450_a * 0.4000000059604645D, vec3d4.field_72448_b * 0.4000000059604645D, vec3d4.field_72449_c * 0.4000000059604645D);
              c4 c4 = new c4(paramf_.field_70170_p, paramf_, vec3d5);
              c4.func_70634_a(vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c);
              paramf_.field_70170_p.func_72838_d((Entity)c4);
            } 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
        }paramf_ -> {
          try {
          
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          return (paramf_.ad >= 45);
        }paramf_ -> paramf_.ad = 0, true, paramf_ -> {
          try {
          
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          return (paramf_.bI.size() < 2);
        }true);
    ATTACK_SWORD = new h8("ATTACK_SWORD", 2, paramf_ -> {
          paramf_.a(0);
          paramf_.b(fp.ATTACK_SWORD);
          paramf_.b(Vec3d.field_186680_a);
          Vec3d vec3d1 = paramf_.func_174791_d();
          paramf_.e(vec3d1);
          Vec3d vec3d2 = paramf_.M().func_174791_d();
          g8 g8 = new g8(vec3d2.field_72450_a - vec3d1.field_72450_a, vec3d2.field_72449_c - vec3d1.field_72449_c);
          double d = gc.b(Math.atan2(g8.a, g8.b)) - 90.0D;
          paramf_.a(true);
          paramf_.c(vec3d1);
          paramf_.b((float)d);
          em.a(paramf_, c.GIRLS_GALATH_STRONGCHARGE, true);
        }paramf_ -> {
          EntityLivingBase entityLivingBase = paramf_.M();
          int i = paramf_.az() + 1;
          paramf_.a(i);
          if (be.a(i, 24.0D, 32.0D)) {
            Vec3d vec3d1 = entityLivingBase.func_174791_d().func_72441_c(0.0D, entityLivingBase.func_70047_e(), 0.0D);
            g8 g8 = new g8(vec3d1.field_72450_a - paramf_.field_70165_t, vec3d1.field_72449_c - paramf_.field_70161_v);
            double d = gc.b(Math.atan2(g8.a, g8.b)) - 90.0D;
            paramf_.b((float)d);
            Vec3d vec3d2 = ck.a(new Vec3d(0.0D, 0.0D, 3.0D), (float)(d + 180.0D));
            Vec3d vec3d3 = paramf_.B();
            Vec3d vec3d4 = vec3d1.func_178787_e(vec3d2);
            float f = (i - 24) / 8.0F;
            Vec3d vec3d5 = b6.a(vec3d3, vec3d4, f);
            paramf_.c(vec3d5);
          } else if (be.a(i, 32.0D, 54.0D)) {
            Vec3d vec3d1 = ck.a(new Vec3d(0.0D, 0.0D, 1.5D), paramf_.I().floatValue() + 180.0F);
            Vec3d vec3d2 = entityLivingBase.func_174791_d().func_178787_e(vec3d1);
            paramf_.c(vec3d2);
            cs cs = new cs(paramf_);
            try {
              entityLivingBase.field_70737_aN = 0;
              entityLivingBase.field_70172_ad = 0;
              if (i == 36)
                entityLivingBase.func_70097_a(cs, 5.0F); 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            try {
              if (i == 40)
                entityLivingBase.func_70097_a(cs, 5.0F); 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
          } else if (i == 54) {
            paramf_.a(false);
            paramf_.b(fp.FLY);
            Vec3d vec3d = paramf_.B().func_178788_d(paramf_.func_174791_d()).func_72432_b();
            paramf_.field_70159_w = vec3d.field_72450_a * 0.6000000238418579D;
            paramf_.field_70181_x = vec3d.field_72448_b * 0.6000000238418579D;
            paramf_.field_70179_y = vec3d.field_72449_c * 0.6000000238418579D;
            paramf_.b(1);
          } else {
            paramf_.b(paramf_.ar() + 1);
          } 
        }paramf_ -> {
          try {
          
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          return (paramf_.ar() > 23);
        }paramf_ -> {
          paramf_.b(0);
          paramf_.b(Vec3d.field_186680_a);
          paramf_.a(-1);
          paramf_.a(false);
        }true, paramf_ -> true, false);
    RAPE = new h8("RAPE", 3, paramf_ -> {
          paramf_.b(fp.RAPE_PREPARE);
          paramf_.aF = 0;
          paramf_.bd = null;
          paramf_.O = null;
          paramf_.func_184212_Q().func_187227_b(f_.bO, Float.valueOf(0.0F));
        }paramf_ -> {
          double d1;
          double d2;
          try {
            if (++paramf_.aF < 48)
              return; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          paramf_.b(fp.RAPE_CHARGE);
          EntityLivingBase entityLivingBase = paramf_.M();
          if (paramf_.bd == null) {
            paramf_.O = entityLivingBase.func_174791_d().func_72441_c(0.0D, (entityLivingBase.func_70047_e() / 2.0F), 0.0D);
            paramf_.bd = paramf_.func_174791_d();
            Vec3d vec3d = entityLivingBase.func_174791_d().func_178788_d(paramf_.func_174791_d()).func_72432_b();
            paramf_.b((float)(gc.b(Math.atan2(vec3d.field_72449_c, vec3d.field_72450_a)) - 90.0D));
          } 
          Vec3d vec3d1 = paramf_.func_174791_d();
          Vec3d vec3d2 = vec3d1.func_178786_a(0.6499999761581421D, 0.6499999761581421D, 0.6499999761581421D);
          Vec3d vec3d3 = vec3d1.func_72441_c(0.6499999761581421D, 0.6499999761581421D, 0.6499999761581421D);
          AxisAlignedBB axisAlignedBB = new AxisAlignedBB(vec3d2.field_72450_a, vec3d2.field_72448_b, vec3d2.field_72449_c, vec3d3.field_72450_a, vec3d3.field_72448_b, vec3d3.field_72449_c);
          List list = paramf_.field_70170_p.func_72872_a(EntityPlayer.class, axisAlignedBB);
          for (EntityPlayer entityPlayer : list) {
            try {
              if (entityPlayer.field_70128_L)
                continue; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            try {
              if (!entityPlayer.field_70122_E)
                continue; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            try {
              if (em.a(entityPlayer.getPersistentID(), Boolean.valueOf(true)) != null)
                continue; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            Vec3d vec3d8 = entityPlayer.func_174791_d();
            Vec3d vec3d9 = vec3d1.func_178788_d(vec3d8);
            Vec3d vec3d10 = ck.a(vec3d9, paramf_.I().floatValue());
            d1 = Math.abs(vec3d10.field_72450_a);
            try {
              if (d1 > 0.6499999761581421D)
                continue; 
            } catch (RuntimeException runtimeException) {
              throw a(null);
            } 
            for (EntityWitherSkeleton entityWitherSkeleton : paramf_.bI) {
              Vec3d vec3d = entityWitherSkeleton.func_174791_d();
              entityWitherSkeleton.field_70170_p.func_72900_e((Entity)entityWitherSkeleton);
              ge.b.sendToAllTracking(new bv(vec3d, true), new NetworkRegistry.TargetPoint(entityWitherSkeleton.field_71093_bK, vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, 50.0D));
            } 
            paramf_.bI.clear();
            EntityPlayerMP entityPlayerMP = (EntityPlayerMP)entityPlayer;
            paramf_.c(entityPlayer.func_174791_d());
            paramf_.e(entityPlayer.getPersistentID());
            paramf_.a(true);
            paramf_.b(fp.RAPE_INTRO);
            byte b = (byte)MathHelper.func_76141_d((paramf_.I().floatValue() + 180.0F) * 256.0F / 360.0F);
            ge.b.sendTo(new gz(false), entityPlayerMP);
            entityPlayerMP.field_71135_a.func_147359_a((Packet)new SPacketEntityVelocity(entityPlayerMP.func_145782_y(), 0.0D, 0.0D, 0.0D));
            entityPlayerMP.field_71135_a.func_147359_a((Packet)new SPacketEntity.S16PacketEntityLook(entityPlayerMP.func_145782_y(), b, (byte)-14, true));
            return;
          } 
          Vec3d vec3d4 = paramf_.bd;
          Vec3d vec3d5 = paramf_.O;
          Vec3d vec3d6 = vec3d5.func_178788_d(vec3d4);
          Vec3d vec3d7 = vec3d5.func_178787_e(vec3d6);
          vec3d7 = new Vec3d(vec3d7.field_72450_a, vec3d4.field_72448_b, vec3d7.field_72449_c);
          try {
          
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          boolean bool = (vec3d1.func_72438_d(new Vec3d(vec3d4.field_72450_a, vec3d1.field_72448_b, vec3d4.field_72449_c)) > vec3d1.func_72438_d(new Vec3d(vec3d7.field_72450_a, vec3d1.field_72448_b, vec3d7.field_72449_c))) ? true : false;
          if (bool) {
            d1 = ck.a(vec3d5, vec3d7, vec3d1);
            d2 = vec3d5.func_72438_d(vec3d7);
          } else {
            d1 = ck.a(vec3d4, vec3d5, vec3d1);
            d2 = vec3d4.func_72438_d(vec3d5);
          } 
          double d3 = d2 / 0.05000000074505806D;
          double d4 = 1.0D / d3 * 20.0D;
          d1 += d4;
          try {
            if (!bool)
              try {
                if (d1 < 0.8999999761581421D)
                  paramf_.O = entityLivingBase.func_174791_d().func_72441_c(0.0D, (entityLivingBase.func_70047_e() / 2.0F), 0.0D); 
              } catch (RuntimeException runtimeException) {
                throw a(null);
              }  
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          if (bool) {
            vec3d1 = new Vec3d(b6.b(vec3d5.field_72450_a, vec3d7.field_72450_a, Math.min(1.0D, d1)), b6.b(vec3d5.field_72448_b, vec3d7.field_72448_b, Math.min(1.0D, b6.a(d1))), b6.b(vec3d5.field_72449_c, vec3d7.field_72449_c, Math.min(1.0D, d1)));
          } else {
            vec3d1 = new Vec3d(b6.b(vec3d4.field_72450_a, vec3d5.field_72450_a, d1), b6.b(vec3d4.field_72448_b, vec3d5.field_72448_b, b6.g(d1)), b6.b(vec3d4.field_72449_c, vec3d5.field_72449_c, d1));
          } 
          try {
            paramf_.func_70107_b(vec3d1.field_72450_a, vec3d1.field_72448_b, vec3d1.field_72449_c);
            if (bool)
              paramf_.func_184212_Q().func_187227_b(f_.bO, Float.valueOf((float)d1)); 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
        }paramf_ -> {
          try {
            if (paramf_.y() == fp.RAPE_INTRO)
              return true; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          Vec3d vec3d1 = paramf_.bd;
          Vec3d vec3d2 = paramf_.O;
          try {
            if (vec3d1 == null)
              return false; 
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          Vec3d vec3d3 = vec3d2.func_178788_d(vec3d1);
          Vec3d vec3d4 = vec3d2.func_178787_e(vec3d3);
          vec3d4 = new Vec3d(vec3d4.field_72450_a, vec3d1.field_72448_b, vec3d4.field_72449_c);
          try {
          
          } catch (RuntimeException runtimeException) {
            throw a(null);
          } 
          return (paramf_.func_70011_f(vec3d4.field_72450_a, vec3d4.field_72448_b, vec3d4.field_72449_c) < 0.10000000149011612D);
        }paramf_ -> {
          paramf_.O = null;
          paramf_.bd = null;
          paramf_.aF = 0;
          paramf_.func_184212_Q().func_187227_b(f_.bO, Float.valueOf(0.0F));
        }true, paramf_ -> true, true);
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\h8.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */