import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
    static GloftSORA u_gloftSORA_a;
    static RacingGame u_og_a = null;
    static Display u_display_a = null;

    public GloftSORA() {
        u_gloftSORA_a = this;
    }

    public final void startApp() {
        if (u_display_a == null) {
            u_display_a = Display.getDisplay(this);
        }

        if (u_og_a == null) {
            u_og_a = new RacingGame();
            u_display_a.setCurrent(u_og_a);
            new Thread(u_og_a).start();
        } else {
            u_display_a.setCurrent(u_og_a);
        }
    }

    public final void pauseApp() {
    }

    public final void destroyApp(boolean var0) {
        if (u_og_a != null) {
            RacingGame.um_a_49();
        }

        this.notifyDestroyed();
    }
}
