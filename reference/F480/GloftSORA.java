import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
    private static RacingGame u_og_a = null;
    private static String u_str_a;
    public static GloftSORA instance;

    public GloftSORA() {
        instance = this;
    }

    public final void startApp() {
        if (u_og_a == null) {
            (u_og_a = new RacingGame(this, Display.getDisplay(this))).um_g_334();
        }

        try {
            u_str_a = this.getAppProperty("MIDlet-Version");
            if ("0.0.0".compareTo(u_str_a) == 0) {
                UCls_s.u_z_a = false;
                RacingGame.u_i_ag = DeviceConfig.screenWidth;
                RacingGame.u_i_ah = DeviceConfig.screenHeight;
            }
        } catch (Exception e) {
        }

        u_og_a.um_b_240();
    }

    public final void pauseApp() {
        u_og_a.um_a_63();
    }

    public final void destroyApp(boolean var0) {
        if (u_og_a != null) {
            GameEngine.loopState = -1;
        }
    }
}
