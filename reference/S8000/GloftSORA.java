import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
    private static RacingGame u_oh_a = null;
    private static String u_str_a;
    public static GloftSORA instance;

    public GloftSORA() {
        instance = this;
    }

    public final void startApp() {
        if (u_oh_a == null) {
            (u_oh_a = new RacingGame(this, Display.getDisplay(this))).um_g_337();
        }

        try {
            u_str_a = this.getAppProperty("MIDlet-Version");
            if ("0.0.0".compareTo(u_str_a) == 0) {
                UCls_t.u_z_a = false;
                RacingGame.u_i_ag = DeviceConfig.screenWidth;
                RacingGame.u_i_ah = DeviceConfig.screenHeight;
            }
        } catch (Exception e) {
        }

        u_oh_a.um_b_241();
    }

    public final void pauseApp() {
        u_oh_a.um_a_63();
    }

    public final void destroyApp(boolean var0) {
        if (u_oh_a != null) {
            GameEngine.loopState = -1;
        }
    }
}
