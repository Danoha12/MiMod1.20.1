package com.trolmastercard.sexmod;

import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.client.IClientCommand;

public class fd extends CommandBase implements IClientCommand {
  public static final fd a = new fd();
  
  public String func_71517_b() {
    return "whitelistserver";
  }
  
  public String func_71518_a(ICommandSender paramICommandSender) {
    return "/whitelistserver";
  }
  
  public boolean allowUsageWithoutPrefix(ICommandSender paramICommandSender, String paramString) {
    return false;
  }
  
  public boolean func_184882_a(MinecraftServer paramMinecraftServer, ICommandSender paramICommandSender) {
    return true;
  }
  
  public void func_184881_a(MinecraftServer paramMinecraftServer, ICommandSender paramICommandSender, String[] paramArrayOfString) throws CommandException {
    // Byte code:
    //   0: invokestatic g : ()Ljava/lang/String;
    //   3: astore #4
    //   5: aload #4
    //   7: ifnonnull -> 49
    //   10: aload_2
    //   11: new net/minecraft/util/text/TextComponentString
    //   14: dup
    //   15: new java/lang/StringBuilder
    //   18: dup
    //   19: invokespecial <init> : ()V
    //   22: getstatic net/minecraft/util/text/TextFormatting.YELLOW : Lnet/minecraft/util/text/TextFormatting;
    //   25: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   28: ldc 'This is a multiplayer feature only'
    //   30: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   33: invokevirtual toString : ()Ljava/lang/String;
    //   36: invokespecial <init> : (Ljava/lang/String;)V
    //   39: invokeinterface func_145747_a : (Lnet/minecraft/util/text/ITextComponent;)V
    //   44: return
    //   45: invokestatic a : (Lnet/minecraft/command/CommandException;)Lnet/minecraft/command/CommandException;
    //   48: athrow
    //   49: aload #4
    //   51: invokestatic l : (Ljava/lang/String;)Z
    //   54: ifeq -> 96
    //   57: aload_2
    //   58: new net/minecraft/util/text/TextComponentString
    //   61: dup
    //   62: new java/lang/StringBuilder
    //   65: dup
    //   66: invokespecial <init> : ()V
    //   69: getstatic net/minecraft/util/text/TextFormatting.GREEN : Lnet/minecraft/util/text/TextFormatting;
    //   72: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   75: ldc 'Server is already whitelisted :)'
    //   77: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   80: invokevirtual toString : ()Ljava/lang/String;
    //   83: invokespecial <init> : (Ljava/lang/String;)V
    //   86: invokeinterface func_145747_a : (Lnet/minecraft/util/text/ITextComponent;)V
    //   91: return
    //   92: invokestatic a : (Lnet/minecraft/command/CommandException;)Lnet/minecraft/command/CommandException;
    //   95: athrow
    //   96: aload_3
    //   97: arraylength
    //   98: ifle -> 127
    //   101: ldc 'confirm'
    //   103: aload_3
    //   104: iconst_0
    //   105: aaload
    //   106: invokevirtual equals : (Ljava/lang/Object;)Z
    //   109: ifeq -> 127
    //   112: goto -> 119
    //   115: invokestatic a : (Lnet/minecraft/command/CommandException;)Lnet/minecraft/command/CommandException;
    //   118: athrow
    //   119: iconst_1
    //   120: goto -> 128
    //   123: invokestatic a : (Lnet/minecraft/command/CommandException;)Lnet/minecraft/command/CommandException;
    //   126: athrow
    //   127: iconst_0
    //   128: istore #5
    //   130: iload #5
    //   132: ifne -> 276
    //   135: aload_2
    //   136: new net/minecraft/util/text/TextComponentString
    //   139: dup
    //   140: new java/lang/StringBuilder
    //   143: dup
    //   144: invokespecial <init> : ()V
    //   147: getstatic net/minecraft/util/text/TextFormatting.YELLOW : Lnet/minecraft/util/text/TextFormatting;
    //   150: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   153: ldc 'By whitelisting this server, you allow the server to send you the custom models that are used on it'
    //   155: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   158: invokevirtual toString : ()Ljava/lang/String;
    //   161: invokespecial <init> : (Ljava/lang/String;)V
    //   164: invokeinterface func_145747_a : (Lnet/minecraft/util/text/ITextComponent;)V
    //   169: aload_2
    //   170: new net/minecraft/util/text/TextComponentString
    //   173: dup
    //   174: new java/lang/StringBuilder
    //   177: dup
    //   178: invokespecial <init> : ()V
    //   181: getstatic net/minecraft/util/text/TextFormatting.RED : Lnet/minecraft/util/text/TextFormatting;
    //   184: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   187: ldc 'ONLY WHITELIST SERVERS, WHOSE SERVER OWNER YOU KNOW AND TRUST'
    //   189: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   192: invokevirtual toString : ()Ljava/lang/String;
    //   195: invokespecial <init> : (Ljava/lang/String;)V
    //   198: invokeinterface func_145747_a : (Lnet/minecraft/util/text/ITextComponent;)V
    //   203: aload_2
    //   204: new net/minecraft/util/text/TextComponentString
    //   207: dup
    //   208: new java/lang/StringBuilder
    //   211: dup
    //   212: invokespecial <init> : ()V
    //   215: getstatic net/minecraft/util/text/TextFormatting.YELLOW : Lnet/minecraft/util/text/TextFormatting;
    //   218: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   221: ldc 'to confirm your decision type:'
    //   223: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   226: invokevirtual toString : ()Ljava/lang/String;
    //   229: invokespecial <init> : (Ljava/lang/String;)V
    //   232: invokeinterface func_145747_a : (Lnet/minecraft/util/text/ITextComponent;)V
    //   237: aload_2
    //   238: new net/minecraft/util/text/TextComponentString
    //   241: dup
    //   242: new java/lang/StringBuilder
    //   245: dup
    //   246: invokespecial <init> : ()V
    //   249: getstatic net/minecraft/util/text/TextFormatting.GREEN : Lnet/minecraft/util/text/TextFormatting;
    //   252: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   255: ldc '/whitelistserver confirm'
    //   257: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   260: invokevirtual toString : ()Ljava/lang/String;
    //   263: invokespecial <init> : (Ljava/lang/String;)V
    //   266: invokeinterface func_145747_a : (Lnet/minecraft/util/text/ITextComponent;)V
    //   271: return
    //   272: invokestatic a : (Lnet/minecraft/command/CommandException;)Lnet/minecraft/command/CommandException;
    //   275: athrow
    //   276: aload #4
    //   278: invokestatic h : (Ljava/lang/String;)V
    //   281: aload_2
    //   282: new net/minecraft/util/text/TextComponentString
    //   285: dup
    //   286: new java/lang/StringBuilder
    //   289: dup
    //   290: invokespecial <init> : ()V
    //   293: getstatic net/minecraft/util/text/TextFormatting.GREEN : Lnet/minecraft/util/text/TextFormatting;
    //   296: invokevirtual append : (Ljava/lang/Object;)Ljava/lang/StringBuilder;
    //   299: ldc 'confirmed :)'
    //   301: invokevirtual append : (Ljava/lang/String;)Ljava/lang/StringBuilder;
    //   304: invokevirtual toString : ()Ljava/lang/String;
    //   307: invokespecial <init> : (Ljava/lang/String;)V
    //   310: invokeinterface func_145747_a : (Lnet/minecraft/util/text/ITextComponent;)V
    //   315: invokestatic a : ()V
    //   318: return
    // Exception table:
    //   from	to	target	type
    //   5	45	45	net/minecraft/command/CommandException
    //   49	92	92	net/minecraft/command/CommandException
    //   96	112	115	net/minecraft/command/CommandException
    //   101	123	123	net/minecraft/command/CommandException
    //   130	272	272	net/minecraft/command/CommandException
  }
  
  private static CommandException a(CommandException paramCommandException) {
    return paramCommandException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fd.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */