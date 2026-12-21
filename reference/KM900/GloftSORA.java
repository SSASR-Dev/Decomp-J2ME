import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
    private static RacingGame k_oh_a = null;
    public static GloftSORA instance;

    public GloftSORA() {
        instance = this;
    }

    public final void startApp() {
        if (k_oh_a == null) {
            (k_oh_a = new RacingGame(this, Display.getDisplay(this))).um_g_335();
        }

        k_oh_a.um_b_241();
    }

    public final void pauseApp() {
        k_oh_a.um_a_62();
    }

    public final void destroyApp(boolean var0) {
        if (k_oh_a != null) {
            GameEngine.loopState = -1;
        }
    }
}
