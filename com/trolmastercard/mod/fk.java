package com.trolmastercard.sexmod;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import net.minecraftforge.fml.client.registry.RenderingRegistry;

public class fk {
  public static void a() {
    RenderingRegistry.registerEntityRenderingHandler(ff.class, paramRenderManager -> new dj(paramRenderManager, new c9(), -0.4D));
    RenderingRegistry.registerEntityRenderingHandler(ex.class, paramRenderManager -> new du(paramRenderManager, new c5(), -0.15D));
    RenderingRegistry.registerEntityRenderingHandler(el.class, paramRenderManager -> new dk(paramRenderManager, new cx(), 0.05D));
    RenderingRegistry.registerEntityRenderingHandler(fn.class, paramRenderManager -> new d1(paramRenderManager, new cr(), -0.2D));
    RenderingRegistry.registerEntityRenderingHandler(e0.class, paramRenderManager -> new dt(paramRenderManager, new cl(), -0.4D));
    RenderingRegistry.registerEntityRenderingHandler(ev.class, paramRenderManager -> new d8(paramRenderManager, new c2(), -0.4D));
    RenderingRegistry.registerEntityRenderingHandler(fz.class, paramRenderManager -> new dn(paramRenderManager, new c0(), -0.4D));
    RenderingRegistry.registerEntityRenderingHandler(ay.class, bp::new);
    RenderingRegistry.registerEntityRenderingHandler(eb.class, paramRenderManager -> new dp(paramRenderManager, new cg(), -0.4D));
    RenderingRegistry.registerEntityRenderingHandler(e3.class, paramRenderManager -> new dy(paramRenderManager, new ci(), -0.6D));
    RenderingRegistry.registerEntityRenderingHandler(f_.class, paramRenderManager -> new da(paramRenderManager, new cb(), -0.05D));
    RenderingRegistry.registerEntityRenderingHandler(i.class, paramRenderManager -> new cp(paramRenderManager, new k()));
    RenderingRegistry.registerEntityRenderingHandler(f8.class, paramRenderManager -> new dh(paramRenderManager, new ce(), -0.05D));
    RenderingRegistry.registerEntityRenderingHandler(eg.class, paramRenderManager -> new d0(paramRenderManager, new cl()));
    RenderingRegistry.registerEntityRenderingHandler(es.class, paramRenderManager -> new db(paramRenderManager, new c5()));
    RenderingRegistry.registerEntityRenderingHandler(ee.class, paramRenderManager -> new dl(paramRenderManager, new cx()));
    RenderingRegistry.registerEntityRenderingHandler(ec.class, paramRenderManager -> new d5(paramRenderManager, new cr()));
    RenderingRegistry.registerEntityRenderingHandler(e5.class, paramRenderManager -> new dv(paramRenderManager, new c2()));
    RenderingRegistry.registerEntityRenderingHandler(e9.class, paramRenderManager -> new d2(paramRenderManager, new c0()));
    RenderingRegistry.registerEntityRenderingHandler(ed.class, paramRenderManager -> new di(paramRenderManager, new cg()));
    RenderingRegistry.registerEntityRenderingHandler(e7.class, paramRenderManager -> new de(paramRenderManager, new c9()));
    RenderingRegistry.registerEntityRenderingHandler(eq.class, paramRenderManager -> new dg(paramRenderManager, new ci()));
    RenderingRegistry.registerEntityRenderingHandler(er.class, paramRenderManager -> new dx(paramRenderManager, new cb()));
    RenderingRegistry.registerEntityRenderingHandler(gi.class, fi::new);
    RenderingRegistry.registerEntityRenderingHandler(cy.class, paramRenderManager -> new b(paramRenderManager, new o()));
    RenderingRegistry.registerEntityRenderingHandler(c4.class, ag::new);
    RenderingRegistry.registerEntityRenderingHandler(al.class, e::new);
  }
}


/* Location:              C:\Users\geova\Downloads\Fapcraft 1.12.2 v1.1.jar!\com\trolmastercard\sexmod\fk.class
 * Java compiler version: 8 (52.0)
 * JD-Core Version:       1.1.3
 */