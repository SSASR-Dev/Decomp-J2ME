import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
    private static RacingGame u_ol_a = null;
    public static GloftSORA instance;

    public GloftSORA() {
        instance = this;
    }

    public final void startApp() {
        if (u_ol_a == null) {
            (u_ol_a = new RacingGame(this, Display.getDisplay(this))).um_g_311();
        }

        u_ol_a.um_b_219();
    }

    public final void pauseApp() {
        u_ol_a.um_a_66();
    }

    public final void destroyApp(boolean var0) {
        if (u_ol_a != null) {
            GameEngine.u_i_a_w = -1;
        }
    }
}
