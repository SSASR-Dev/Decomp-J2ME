import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static RacingGame u_oa_a = null;
//#else
    private static RacingGame u_ol_a = null;
//#endif
    public static GloftSORA instance;

    public GloftSORA() {
        instance = this;
    }

    public final void startApp() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_oa_a == null) {
            (u_oa_a = new RacingGame(this, Display.getDisplay(this))).um_g_310();
//#elif DEV_K850I_600KB
        if (u_ol_a == null) {
            (u_ol_a = new RacingGame(this, Display.getDisplay(this))).um_g_311();
//#else
        if (u_ol_a == null) {
            (u_ol_a = new RacingGame(this, Display.getDisplay(this))).um_g_309();
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_oa_a.um_b_219();
//#else
        u_ol_a.um_b_219();
//#endif
    }

    public final void pauseApp() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_oa_a.um_a_66();
//#else
        u_ol_a.um_a_66();
//#endif
    }

    public final void destroyApp(boolean var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_oa_a != null) {
            GameEngine.u_i_a_k2 = -1;
//#else
        if (u_ol_a != null) {
            GameEngine.u_i_a_w = -1;
//#endif
        }
    }
}
