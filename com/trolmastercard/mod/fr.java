package com.trolmastercard.sexmod;

import javax.swing.JFrame;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public class fr extends JFrame {
  public boolean a = false;
  
  @SubscribeEvent
  public void a(TickEvent.ClientTickEvent paramClientTickEvent) {
    try {
      if (this.a)
        return; 
    } catch (RuntimeException runtimeException) {
      throw a(null);
    } 
    this.a = true;
    g2.a();
  }
  
  private static RuntimeException a(RuntimeException paramRuntimeException) {
    return paramRuntimeException;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fr.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */