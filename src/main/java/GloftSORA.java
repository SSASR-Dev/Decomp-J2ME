import javax.microedition.lcdui.Display;
import javax.microedition.midlet.MIDlet;

public final class GloftSORA extends MIDlet {
//#if DEV_S40V3A || DEV_V8
    private static RacingGame u_oe_a = null;
//#elif DEV_C702 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
    private static RacingGame u_of_a = null;
//#elif DEV_KU990 || DEV_SGHI900 || DEV_X1
    static RacingGame k_oh_a = null;
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KP500 || DEV_S8000
    private static RacingGame u_oh_a = null;
    private static String u_str_a;
//#elif DEV_KE970 || DEV_KURARA || DEV_P100
    private static RacingGame u_og_a = null;
//#elif DEV_KM900
    private static RacingGame k_oh_a = null;
//#elif DEV_KS360
    static RacingGame u_og_a = null;
//#elif DEV_F480
    private static RacingGame u_og_a = null;
    private static String u_str_a;
//#elif DEV_Z140V || DEV_ZV10
    private static RacingGame u_oa_a = null;
//#else
    static RacingGame game = null;
//#endif
    public static GloftSORA instance;

    public GloftSORA() {
        instance = this;
    }

    public final void startApp() {
//#if DEV_S40V3A
        if (u_oe_a == null) {
            (u_oe_a = new RacingGame(this, Display.getDisplay(this))).um_g_313();
//#elif DEV_S40V51MB || DEV_S40V5600KB
        if (u_of_a == null) {
            (u_of_a = new RacingGame(this, Display.getDisplay(this))).um_g_313();
//#elif DEV_S40V6C300
        if (u_of_a == null) {
            (u_of_a = new RacingGame(this, Display.getDisplay(this))).um_g_315();
//#elif DEV_KU990
        if (k_oh_a == null) {
            k_oh_a = new RacingGame(this, Display.getDisplay(this));
            k_oh_a.start();
//#elif DEV_GS290 || DEV_KP500
        if (u_oh_a == null) {
            (u_oh_a = new RacingGame(this, Display.getDisplay(this))).um_g_332();
            if (RacingGame.u_oh_a.getWidth() == DeviceConfig.screenWidth) {
                UCls_s.u_z_a = false;
            }
//#elif DEV_KE970
        if (u_og_a == null) {
            (u_og_a = new RacingGame(this, Display.getDisplay(this))).um_g_309();
//#elif DEV_KM900
        if (k_oh_a == null) {
            (k_oh_a = new RacingGame(this, Display.getDisplay(this))).um_g_335();
//#elif DEV_KS360
        if (u_og_a == null) {
            (u_og_a = new RacingGame(this, Display.getDisplay(this))).um_g_310();
//#elif DEV_V8
        if (u_oe_a == null) {
            (u_oe_a = new RacingGame(this, Display.getDisplay(this))).um_g_307();
//#elif DEV_GTM8800
        if (u_oh_a == null) {
            (u_oh_a = new RacingGame(this, Display.getDisplay(this))).um_g_336();
//#elif DEV_SGHI900
        if (k_oh_a == null) {
            (k_oh_a = new RacingGame(this, Display.getDisplay(this))).um_g_331();
//#elif DEV_S8000
        if (u_oh_a == null) {
            (u_oh_a = new RacingGame(this, Display.getDisplay(this))).um_g_337();
//#elif DEV_F480
        if (u_og_a == null) {
            (u_og_a = new RacingGame(this, Display.getDisplay(this))).um_g_334();
//#elif DEV_Z140V || DEV_ZV10
        if (u_oa_a == null) {
            (u_oa_a = new RacingGame(this, Display.getDisplay(this))).um_g_316();
//#elif DEV_C702
        if (u_of_a == null) {
            (u_of_a = new RacingGame(this, Display.getDisplay(this))).um_g_311();
//#elif DEV_KURARA
        if (u_og_a == null) {
            (u_og_a = new RacingGame(this, null)).um_g_333();
            (GameEngine.k_display_a = Display.getDisplay(this)).setCurrent(u_og_a);
        } else {
            GameEngine.k_display_a.setCurrent(u_og_a);
            u_og_a.um_b_238();
//#elif DEV_P100
        if (u_og_a == null) {
            (u_og_a = new RacingGame(this, null)).um_g_333();
            (GameEngine.k_display_a = Display.getDisplay(this)).setCurrent(u_og_a);
        } else {
            GameEngine.k_display_a.setCurrent(u_og_a);
            u_og_a.um_b_239();
//#elif DEV_X1
        if (k_oh_a == null) {
            (k_oh_a = new RacingGame(this, Display.getDisplay(this))).um_f_328();
//#else
        if (game == null) {
            game = new RacingGame(this, Display.getDisplay(this));
            game.start();
//#endif
        }
//#if DEV_S40V3A

        u_oe_a.um_b_222();
//#elif DEV_S40V51MB || DEV_S40V5600KB

        u_of_a.um_b_222();
//#elif DEV_S40V6C300

        u_of_a.um_b_225();
//#elif DEV_KU990

        k_oh_a.resume();
//#elif DEV_GS290 || DEV_KP500

        try {
            u_str_a = this.getAppProperty("MIDlet-Version");
            if ("0.0.0".compareTo(u_str_a) == 0) {
                UCls_s.u_z_a = false;
                RacingGame.k_i_cU = DeviceConfig.screenWidth;
                RacingGame.k_i_cV = DeviceConfig.screenHeight;
            }
        } catch (Exception var0) {
        }

        u_oh_a.um_b_238();
//#elif CFG_screenHeight_304

        u_og_a.um_b_219();
//#elif DEV_KM900 || DEV_X1

        k_oh_a.um_b_241();
//#elif DEV_V8

        u_oe_a.um_b_217();
//#elif DEV_GTM8800

        try {
            u_str_a = this.getAppProperty("MIDlet-Version");
            if ("0.0.0".compareTo(u_str_a) == 0) {
                UCls_s.u_z_a = false;
                RacingGame.k_i_cU = DeviceConfig.screenWidth;
                RacingGame.k_i_cV = DeviceConfig.screenHeight;
            }
        } catch (Exception var0) {
        }

        u_oh_a.um_b_242();
//#elif DEV_SGHI900

        k_oh_a.um_b_235();
//#elif DEV_S8000

        try {
            u_str_a = this.getAppProperty("MIDlet-Version");
            if ("0.0.0".compareTo(u_str_a) == 0) {
                UCls_t.u_z_a = false;
                RacingGame.u_i_ag = DeviceConfig.screenWidth;
                RacingGame.u_i_ah = DeviceConfig.screenHeight;
            }
        } catch (Exception var0) {
        }

        u_oh_a.um_b_241();
//#elif DEV_F480

        try {
            u_str_a = this.getAppProperty("MIDlet-Version");
            if ("0.0.0".compareTo(u_str_a) == 0) {
                UCls_s.u_z_a = false;
                RacingGame.u_i_ag = DeviceConfig.screenWidth;
                RacingGame.u_i_ah = DeviceConfig.screenHeight;
            }
        } catch (Exception var0) {
        }

        u_og_a.um_b_240();
//#elif DEV_Z140V || DEV_ZV10

        u_oa_a.um_b_224();
//#elif DEV_C702

        u_of_a.um_b_221();
//#elif CFG_screenHeight_360
//#else

        game.resume();
//#endif
    }

    public final void pauseApp() {
//#if DEV_S40V3A
        u_oe_a.um_a_65();
//#elif DEV_S40V51MB || DEV_S40V5600KB
        u_of_a.um_a_64();
//#elif DEV_S40V6C300
        u_of_a.um_a_65();
//#elif DEV_KU990
        k_oh_a.km_a_87();
//#elif DEV_GS290 || DEV_KP500
        u_oh_a.um_a_62();
//#elif DEV_KE970
        u_og_a.um_a_62();
//#elif DEV_KM900
        k_oh_a.um_a_62();
//#elif DEV_KS360 || DEV_KURARA
        u_og_a.um_a_61();
//#elif DEV_V8
        u_oe_a.um_a_61();
//#elif DEV_GTM8800
        u_oh_a.um_a_64();
//#elif DEV_SGHI900
        k_oh_a.um_a_63();
//#elif DEV_S8000
        u_oh_a.um_a_63();
//#elif DEV_F480 || DEV_P100
        u_og_a.um_a_63();
//#elif DEV_Z140V || DEV_ZV10
        u_oa_a.um_a_65();
//#elif DEV_C702
        u_of_a.um_a_63();
//#elif DEV_X1
        k_oh_a.um_a_68();
//#else
        game.pause();
//#endif
    }

    public final void destroyApp(boolean var0) {
//#if DEV_S40V3A || DEV_V8
        if (u_oe_a != null) {
            GameEngine.u_i_a2 = -1;
//#elif DEV_C702 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
        if (u_of_a != null) {
            GameEngine.u_i_a = -1;
//#elif DEV_KM900 || DEV_KU990 || DEV_SGHI900 || DEV_X1
        if (k_oh_a != null) {
            GameEngine.loopState = -1;
//#elif DEV_GS290 || DEV_KP500
        if (u_oh_a != null) {
            GameEngine.u_i_a = -1;
//#elif DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100
        if (u_og_a != null) {
            GameEngine.u_i_a = -1;
//#elif DEV_GTM8800 || DEV_S8000
        if (u_oh_a != null) {
            GameEngine.loopState = -1;
//#elif DEV_F480
        if (u_og_a != null) {
            GameEngine.loopState = -1;
//#elif DEV_Z140V || DEV_ZV10
        if (u_oa_a != null) {
            GameEngine.loopState = -1;
//#else
        if (game != null) {
            GameEngine.loopState = -1;
//#endif
        }
    }
}
