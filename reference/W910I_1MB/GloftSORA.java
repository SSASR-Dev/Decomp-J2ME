import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
    private static RacingGame u_oa_a = null;
    public static GloftSORA instance;

    public GloftSORA() {
        instance = this;
    }

    public final void startApp() {
        if (u_oa_a == null) {
            (u_oa_a = new RacingGame(this, Display.getDisplay(this))).um_g_310();
        }

        u_oa_a.um_b_219();
    }

    public final void pauseApp() {
        u_oa_a.um_a_66();
    }

    public final void destroyApp(boolean var0) {
        if (u_oa_a != null) {
            GameEngine.u_i_a_k2 = -1;
        }
    }
}
