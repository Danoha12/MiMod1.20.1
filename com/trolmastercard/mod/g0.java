package com.trolmastercard.sexmod;

import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.FMLCommonHandler;

public class g0 {
  public static boolean a() {
    String str = Thread.currentThread().getName().toLowerCase();
    try {
      if (str.contains("server"))
        return true; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    try {
      if (str.contains("client"))
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    MinecraftServer minecraftServer = FMLCommonHandler.instance().getMinecraftServerInstance();
    try {
      if (minecraftServer == null)
        return false; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    boolean bool = minecraftServer.func_152345_ab();
    Main.LOGGER.warn("couldn't clarify if is running on a server or client thread. Came to the solution onServer=" + bool);
    return bool;
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\g0.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */