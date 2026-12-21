import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
    static RacingGame k_oh_a = null;
    public static GloftSORA instance;

    public GloftSORA() {
        instance = this;
    }

    public final void startApp() {
        if (k_oh_a == null) {
            k_oh_a = new RacingGame(this, Display.getDisplay(this));
            k_oh_a.start();
        }

        k_oh_a.resume();
    }

    public final void pauseApp() {
        k_oh_a.km_a_87();
    }

    public final void destroyApp(boolean var0) {
        if (k_oh_a != null) {
            GameEngine.loopState = -1;
        }
    }
}
