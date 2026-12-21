import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
    private static RacingGame u_og_a = null;
    public static GloftSORA instance;

    public GloftSORA() {
        instance = this;
    }

    public final void startApp() {
        if (u_og_a == null) {
            (u_og_a = new RacingGame(this, Display.getDisplay(this))).um_g_309();
        }

        u_og_a.um_b_219();
    }

    public final void pauseApp() {
        u_og_a.um_a_62();
    }

    public final void destroyApp(boolean var0) {
        if (u_og_a != null) {
            GameEngine.u_i_a = -1;
        }
    }
}
