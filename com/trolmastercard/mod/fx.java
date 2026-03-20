package com.trolmastercard.sexmod;

import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.client.IClientCommand;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class fx extends CommandBase implements IClientCommand {
  public static final fx a = new fx();
  
  public boolean allowUsageWithoutPrefix(ICommandSender paramICommandSender, String paramString) {
    return false;
  }
  
  public String func_71517_b() {
    return "setmodelcode";
  }
  
  public String func_71518_a(ICommandSender paramICommandSender) {
    return "/setmodelcode";
  }
  
  public boolean func_184882_a(MinecraftServer paramMinecraftServer, ICommandSender paramICommandSender) {
    return true;
  }
  
  public void func_184881_a(MinecraftServer paramMinecraftServer, ICommandSender paramICommandSender, String[] paramArrayOfString) throws CommandException {
    Minecraft minecraft = Minecraft.func_71410_x();
    EntityPlayerSP entityPlayerSP = minecraft.field_71439_g;
    String str1 = "";
    String str2 = "";
    if (paramArrayOfString.length > 0) {
      String[] arrayOfString = paramArrayOfString[0].split("\\$");
      str1 = arrayOfString[0];
      if (arrayOfString.length > 1)
        str2 = arrayOfString[1]; 
    } 
    RayTraceResult rayTraceResult = (Minecraft.func_71410_x()).field_71476_x;
    em em = a(rayTraceResult);
    try {
      if (em == null) {
        entityPlayerSP.func_146105_b((ITextComponent)new TextComponentString("You gotta transform into the girl you want to apply the model-code to"), true);
        return;
      } 
    } catch (CommandException commandException) {
      throw a(null);
    } 
    try {
      if ("".equals(str2)) {
        ge.b.sendToServer(new fw(str1, em.f()));
        entityPlayerSP.func_146105_b((ITextComponent)new TextComponentString(a(em)), true);
        return;
      } 
    } catch (CommandException commandException) {
      throw a(null);
    } 
    ge.b.sendToServer(new fw(str1, em.f(), em.c(str2)));
    entityPlayerSP.func_146105_b((ITextComponent)new TextComponentString(a(em)), true);
  }
  
  String a(em paramem) {
    try {
      if (paramem instanceof ei)
        return TextFormatting.YELLOW + "applied model code to your player-" + be.b(fy.a((Entity)paramem).toString()); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return TextFormatting.YELLOW + "applied model code to this " + paramem.c();
  }
  
  @SideOnly(Side.CLIENT)
  em a(RayTraceResult paramRayTraceResult) {
    try {
      if (paramRayTraceResult == null)
        return ei.g((EntityPlayer)(Minecraft.func_71410_x()).field_71439_g); 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (em.a(paramRayTraceResult.field_72308_g))
        return (em)paramRayTraceResult.field_72308_g; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    return ei.g((EntityPlayer)(Minecraft.func_71410_x()).field_71439_g);
  }
  
  private static Exception a(Exception paramException) {
    return paramException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fx.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */