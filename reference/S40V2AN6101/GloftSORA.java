import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
    static GloftSORA u_gloftSORA_a;
    static GameEngine u_oe_a = null;
    private static Display u_display_a = null;

    public GloftSORA() {
        u_gloftSORA_a = this;
    }

    public final void startApp() {
        if (u_display_a == null) {
            u_display_a = Display.getDisplay(this);
        }

        if (u_oe_a == null) {
            u_oe_a = new GameEngine();
            u_display_a.setCurrent(u_oe_a);
            new Thread(u_oe_a).start();
        } else {
            u_display_a.setCurrent(u_oe_a);
        }
    }

    public final void pauseApp() {
    }

    public final void destroyApp(boolean var0) {
        if (u_oe_a != null) {
            GameEngine.um_a_2();
        }

        this.notifyDestroyed();
    }
}
