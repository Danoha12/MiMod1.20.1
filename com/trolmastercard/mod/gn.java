package com.trolmastercard.sexmod;

import java.util.ConcurrentModificationException;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.entity.Entity;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextFormatting;

public class gn extends CommandBase {
  public static final gn a = new gn();
  
  public String func_71517_b() {
    return "locatenearestgoblinlair";
  }
  
  public String func_71518_a(ICommandSender paramICommandSender) {
    return "/locatenearestgoblinlair";
  }
  
  public void func_184881_a(MinecraftServer paramMinecraftServer, ICommandSender paramICommandSender, String[] paramArrayOfString) throws CommandException {
    Entity entity = paramICommandSender.func_174793_f();
    try {
      if (entity != null)
        try {
          if (entity.field_71093_bK != 0) {
            try {
            
            } catch (ConcurrentModificationException concurrentModificationException) {
              throw a(null);
            } 
            paramICommandSender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.YELLOW + "goblin lairs don't exist in the " + ((entity.field_71093_bK == -1) ? (TextFormatting.RED + "Nether") : (TextFormatting.DARK_PURPLE + "End"))));
            return;
          } 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        }  
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    e3 e3 = null;
    try {
      for (em em : em.ad()) {
        try {
          if (!(em instanceof e3))
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        e3 e31 = (e3)em;
        try {
          if (!e31.aX)
            continue; 
        } catch (ConcurrentModificationException concurrentModificationException) {
          throw a(null);
        } 
        if (e3 == null) {
          e3 = e31;
          continue;
        } 
        if (e31.func_174818_b(paramICommandSender.func_180425_c()) < e3.func_174818_b(paramICommandSender.func_180425_c()))
          e3 = e31; 
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {}
    try {
      if (e3 == null) {
        paramICommandSender.func_145747_a((ITextComponent)new TextComponentString(TextFormatting.RED + "No nearby goblin lair found uwu"));
        return;
      } 
    } catch (ConcurrentModificationException concurrentModificationException) {
      throw a(null);
    } 
    BlockPos blockPos = e3.func_180425_c();
    paramICommandSender.func_145747_a((ITextComponent)new TextComponentString(String.format("%sgoblin lair found at %s%s %s%s %s%s", new Object[] { TextFormatting.YELLOW, TextFormatting.RED, Integer.valueOf(blockPos.func_177958_n()), TextFormatting.GREEN, Integer.valueOf(blockPos.func_177956_o()), TextFormatting.BLUE, Integer.valueOf(blockPos.func_177952_p()) })));
  }
  
  private static ConcurrentModificationException a(ConcurrentModificationException paramConcurrentModificationException) {
    return paramConcurrentModificationException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gn.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */