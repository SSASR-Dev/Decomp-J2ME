import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
    static GloftSORA u_gloftSORA_a;
    static UCls_d u_od_a = null;
    static Display u_display_a = null;

    public GloftSORA() {
        u_gloftSORA_a = this;
    }

    public final void startApp() {
        if (u_display_a == null) {
            u_display_a = Display.getDisplay(this);
        }

        if (u_od_a == null) {
            u_od_a = new UCls_d();
            u_display_a.setCurrent(u_od_a);
            new Thread(u_od_a).start();
        } else {
            u_display_a.setCurrent(u_od_a);
        }
    }

    public final void pauseApp() {
    }

    public final void destroyApp(boolean var0) {
        if (u_od_a != null) {
            UCls_d.um_a_17();
        }

        this.notifyDestroyed();
    }
}
