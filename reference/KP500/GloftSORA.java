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
            (u_oh_a = new RacingGame(this, Display.getDisplay(this))).um_g_332();
            if (RacingGame.u_oh_a.getWidth() == DeviceConfig.screenWidth) {
                UCls_s.u_z_a = false;
            }
        }

        try {
            u_str_a = this.getAppProperty("MIDlet-Version");
            if ("0.0.0".compareTo(u_str_a) == 0) {
                UCls_s.u_z_a = false;
                RacingGame.k_i_cU = DeviceConfig.screenWidth;
                RacingGame.k_i_cV = DeviceConfig.screenHeight;
            }
        } catch (Exception e) {
        }

        u_oh_a.um_b_238();
    }

    public final void pauseApp() {
        u_oh_a.um_a_62();
    }

    public final void destroyApp(boolean var0) {
        if (u_oh_a != null) {
            GameEngine.u_i_a = -1;
        }
    }
}
