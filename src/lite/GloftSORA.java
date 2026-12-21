import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
    static GloftSORA u_gloftSORA_a;
    static UCls_g u_og_a = null;
    private static Display u_display_a = null;

    public GloftSORA() {
        u_gloftSORA_a = this;
    }

    public final void startApp() {
        if (u_display_a == null) {
            u_display_a = Display.getDisplay(this);
        }

        if (u_og_a == null) {
            u_og_a = new UCls_g();
            u_display_a.setCurrent(u_og_a);
            new Thread(u_og_a).start();
//#if DEV_D900 || DEV_U600
//#else
        } else {
            u_display_a.setCurrent(u_og_a);
//#endif
        }
    }

    public final void pauseApp() {
//#if DEV_D900 || DEV_S40V2AN5200
//#else
        UCls_g.um_a_34();
//#endif
    }

    public final void destroyApp(boolean var0) {
        if (u_og_a != null) {
//#if DEV_U8360
            UCls_g.um_b_127_d();
//#else
            UCls_g.um_b_126();
//#endif
        }

        this.notifyDestroyed();
    }
}
