import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
    static RacingGame game = null;
    public static GloftSORA instance;

    public GloftSORA() {
        instance = this;
    }

    public final void startApp() {
        if (game == null) {
            game = new RacingGame(this, Display.getDisplay(this));
            game.start();
        }

        game.resume();
    }

    public final void pauseApp() {
        game.pause();
    }

    public final void destroyApp(boolean var0) {
        if (game != null) {
            GameEngine.loopState = -1;
        }
    }
}
