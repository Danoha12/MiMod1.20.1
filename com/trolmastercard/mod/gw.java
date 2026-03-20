package com.trolmastercard.sexmod;

public enum gw {
  GIRL_SPECIFIC,
  HEAD(0, "customHead"),
  FOOT_L(60, "customShoeL"),
  FOOT_R(80, "customShoeR"),
  HAND_L(100, "customHandL"),
  HAND_R(120, "customHandR"),
  CUSTOM_BONE(140);
  
  public static final String SEPARATOR = "#";
  
  public int buttonIDPlus;
  
  public int buttonIDMinus;
  
  public String boneName = null;
  
  public int iconXPos = 0;
  
  gw(int paramInt1) {
    this.iconXPos = paramInt1;
  }
  
  gw(int paramInt1, String paramString1) {
    this.iconXPos = paramInt1;
    this.boneName = paramString1;
    this.buttonIDPlus = ++r.i;
    this.buttonIDMinus = ++r.i;
  }
  
  public static int a() {
    return (values()).length - 2;
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\gw.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */