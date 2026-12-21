import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
    private static RacingGame u_of_a = null;
    public static GloftSORA instance;

    public GloftSORA() {
        instance = this;
    }

    public final void startApp() {
        if (u_of_a == null) {
            (u_of_a = new RacingGame(this, Display.getDisplay(this))).um_g_311();
        }

        u_of_a.um_b_221();
    }

    public final void pauseApp() {
        u_of_a.um_a_63();
    }

    public final void destroyApp(boolean var0) {
        if (u_of_a != null) {
            GameEngine.u_i_a = -1;
        }
    }
}
