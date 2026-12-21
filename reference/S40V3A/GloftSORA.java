import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
    private static RacingGame u_oe_a = null;
    public static GloftSORA instance;

    public GloftSORA() {
        instance = this;
    }

    public final void startApp() {
        if (u_oe_a == null) {
            (u_oe_a = new RacingGame(this, Display.getDisplay(this))).um_g_313();
        }

        u_oe_a.um_b_222();
    }

    public final void pauseApp() {
        u_oe_a.um_a_65();
    }

    public final void destroyApp(boolean var0) {
        if (u_oe_a != null) {
            GameEngine.u_i_a2 = -1;
        }
    }
}
