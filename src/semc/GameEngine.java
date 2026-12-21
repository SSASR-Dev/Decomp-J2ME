import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Hashtable;
import java.util.Random;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;
import javax.microedition.rms.RecordStore;
import javax.microedition.rms.RecordStoreException;

public abstract class GameEngine extends Canvas implements Runnable {
    public static Graphics graphics = null;
    private static Graphics u_graphics_b = null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    static boolean u_z_h_k;
    static int u_i_a_k2;
    private static long u_j_a_k;
//#else
    static boolean u_z_h_w;
    static int u_i_a_w;
    private static long u_j_a_w;
//#endif
    static boolean hasJustResumed;
    static int canvasWidth = 240;
    static int canvasHeight = 320;
    private static Display display;
    private static boolean isFrameInProgress;
    private static MIDlet midlet;
    private static int frameIntervalMs = 83;
    private long lastLoopTimeMs;
    private static int maybeLoopDelayMs = -1;
    private static Image backBuffer = null;
    private static Graphics backBufferGraphics = null;
    private static boolean isBackBufferEnabled = true;
    static int frameDeltaMs;
    private static long k_j_b;
    static int k_i_ff;
    static int k_i_fg;
//#if DEV_W910I_1MB
    static GameEngine u_ok_a;
    static byte[] u_ab_g_k;
    private static byte[] u_ab_a_k;
    private static int u_i_c_k = -9999;
    private static int u_i_d_k;
    private static Hashtable u_hashtable_a_k;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
    static GameEngine u_ow_a;
    static byte[] u_ab_f_w;
    private static byte[] u_ab_a_w;
    private static int u_i_d_w = -9999;
    private static int u_i_e_w;
    private static Hashtable u_hashtable_a_w;
//#elif DEV_W910I_600KB
    static GameEngine u_ok_a;
    static byte[] u_ab_f_k;
    private static byte[] u_ab_a_k;
    private static int u_i_c_k = -9999;
    private static int u_i_d_k;
    private static Hashtable u_hashtable_a_k;
//#else
    static GameEngine u_ow_a;
    static byte[] u_ab_g_w;
    private static byte[] u_ab_a_w;
    private static int u_i_d_w = -9999;
    private static int u_i_e_w;
    private static Hashtable u_hashtable_a_w;
//#endif
    private static Hashtable u_hashtable_b;
    static final int FIXED_ONE = 4096;
    static final int FIXED_HALF = 4096 >> 1;
    private static Random random;
    static int intersectionX;
    static int intersectionY;
    private static int[] cosTable;
    private static int[] atanTable;
    static final int ANGLE_FULL_CIRCLE = 2048;
    static final int ANGLE_90 = 90 * ANGLE_FULL_CIRCLE / 360;
    static final int ANGLE_180 = 180 * ANGLE_FULL_CIRCLE / 360;
    static final int ANGLE_270 = 270 * ANGLE_FULL_CIRCLE / 360;
    private static int ANGLE_360 = 360 * ANGLE_FULL_CIRCLE / 360;
    static final int FIXED_PI = 12867;
    static final int maybeAngleUnitsPerDegree = fixedDivide(2048, 360);
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static int[][] u_aai_a_k = new int[2][2];
    private static String u_str_b_k;
//#else
    private static int[][] u_aai_a_w = new int[2][2];
    private static String u_str_b_w;
//#endif
    private static InputStream u_inputStream_a;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static int u_i_f_k;
    private static byte[] u_ab_b_k;
    private static int u_i_g_k;
    private static int u_i_h_k;
    private static short u_s_a_k;
    private static int[] u_ai_c_k;
    private static short u_s_b_k;
    private static short[] u_as_a_k;
    private static int u_i_i_k;
    static int u_i_aT;
    private static boolean u_z_c_k;
    private static byte[] u_ab_c_k;
    private static byte[][] u_aab_a_k;
    private static long u_j_d_k;
    private static int u_i_j_k = 0;
    private static int u_i_k_k;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_d_k;
    private static int[] u_ai_d_k;
    private static String[] u_astr_a_k;
//#else
    private static int u_i_g_w;
    private static byte[] u_ab_b_w;
    private static int u_i_h_w;
    private static int u_i_i_w;
    private static short u_s_a_w;
    private static int[] u_ai_c_w;
    private static short u_s_b_w;
    private static short[] u_as_a_w;
    private static int u_i_j_w;
    static int u_i_aT_w;
    private static boolean u_z_c_w;
    private static byte[] u_ab_c_w;
    private static byte[][] u_aab_a_w;
    private static long u_j_d_w;
    private static int u_i_k_w = 0;
    private static int u_i_l_w;
    static String u_str_a_w = "UTF-8";
    private static byte[] u_ab_d_w;
    private static int[] u_ai_d_w;
    private static String[] u_astr_a_w;
//#endif
    private static RecordStore u_recordStore_a;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static int u_i_l_k;
    private static int[] u_ai_e_k;
    private static boolean u_z_d_k = false;
    static final boolean u_z_j_k = false;
    private static boolean u_z_e_k = false;
    static int u_i_aU = 0;
    static int[][] u_aai_b = null;
    private static Image u_image_b = null;
//#else
    private static int u_i_m_w;
    private static int[] u_ai_e_w;
    private static boolean u_z_d_w = false;
    static final boolean u_z_j_w = false;
    private static boolean u_z_e_w = false;
    static int u_i_aU_w = 0;
    static int[][] u_aai_b_w = null;
    private static Image u_image_b_w = null;
//#endif
    private static Graphics u_graphics_d = null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static int u_i_m_k = 0;
    private static int u_i_n_k = 0;
//#else
    private static int u_i_n_w = 0;
    private static int u_i_o_w = 0;
//#endif

//#if DEV_K850I_600KB || DEV_W910I_1MB || DEV_W910I_600KB
    abstract void um_f_302() throws Exception;
//#else
    abstract void um_f_301() throws Exception;
//#endif

    public GameEngine(Object var0, Object var1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_ok_a = this;
        u_i_a_k2 = -1;
//#else
        u_ow_a = this;
        u_i_a_w = -1;
//#endif
        isFrameInProgress = true;
        midlet = (MIDlet)var0;
        display = (Display)var1;
        this.showOnDisplay();
        u_hashtable_b = new Hashtable();
//#if DEV_W910I_1MB || DEV_W910I_600KB
        (u_hashtable_a_k = new Hashtable()).put(new Integer(48), new Integer(6));
        u_hashtable_a_k.put(new Integer(49), new Integer(7));
        u_hashtable_a_k.put(new Integer(50), new Integer(1));
        u_hashtable_a_k.put(new Integer(51), new Integer(9));
        u_hashtable_a_k.put(new Integer(52), new Integer(3));
        u_hashtable_a_k.put(new Integer(53), new Integer(5));
        u_hashtable_a_k.put(new Integer(54), new Integer(4));
        u_hashtable_a_k.put(new Integer(55), new Integer(13));
        u_hashtable_a_k.put(new Integer(56), new Integer(2));
        u_hashtable_a_k.put(new Integer(57), new Integer(15));
        u_hashtable_a_k.put(new Integer(35), new Integer(17));
        u_hashtable_a_k.put(new Integer(42), new Integer(16));
        u_hashtable_a_k.put(new Integer(-6), new Integer(18));
        u_hashtable_a_k.put(new Integer(-7), new Integer(19));
//#else
        (u_hashtable_a_w = new Hashtable()).put(new Integer(48), new Integer(6));
        u_hashtable_a_w.put(new Integer(49), new Integer(7));
        u_hashtable_a_w.put(new Integer(50), new Integer(1));
        u_hashtable_a_w.put(new Integer(51), new Integer(9));
        u_hashtable_a_w.put(new Integer(52), new Integer(3));
        u_hashtable_a_w.put(new Integer(53), new Integer(5));
        u_hashtable_a_w.put(new Integer(54), new Integer(4));
        u_hashtable_a_w.put(new Integer(55), new Integer(13));
        u_hashtable_a_w.put(new Integer(56), new Integer(2));
        u_hashtable_a_w.put(new Integer(57), new Integer(15));
        u_hashtable_a_w.put(new Integer(35), new Integer(17));
        u_hashtable_a_w.put(new Integer(42), new Integer(16));
        u_hashtable_a_w.put(new Integer(-6), new Integer(18));
        u_hashtable_a_w.put(new Integer(-7), new Integer(19));
//#endif
        u_hashtable_b.put(new Integer(-5), new Integer(5));
        u_hashtable_b.put(new Integer(-1), new Integer(1));
        u_hashtable_b.put(new Integer(-2), new Integer(2));
        u_hashtable_b.put(new Integer(-3), new Integer(3));
        u_hashtable_b.put(new Integer(-4), new Integer(4));
        k_j_b = System.currentTimeMillis();
        this.lastLoopTimeMs = k_j_b;
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    protected final void um_g_310() {
        if (u_i_a_k2 < 0) {
//#elif DEV_K850I_600KB
    protected final void um_g_311() {
        if (u_i_a_w < 0) {
//#else
    protected final void um_g_309() {
        if (u_i_a_w < 0) {
//#endif
            canvasWidth = 240;
            canvasHeight = 320;
//#if DEV_W910I_1MB
            u_ab_g_k = new byte[24];
            u_ab_a_k = new byte[24];
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            u_ab_f_w = new byte[24];
            u_ab_a_w = new byte[24];
//#elif DEV_W910I_600KB
            u_ab_f_k = new byte[24];
            u_ab_a_k = new byte[24];
//#else
            u_ab_g_w = new byte[24];
            u_ab_a_w = new byte[24];
//#endif
            long var0 = System.currentTimeMillis();
            if (random == null) {
                random = new Random(var0);
            } else {
                random.setSeed(var0);
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_i_a_k2 = 0;
//#else
            u_i_a_w = 0;
//#endif
            new Thread(this).start();
        }
    }

    protected void um_a_66() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (!u_z_h_k) {
            u_z_h_k = true;
//#else
        if (!u_z_h_w) {
            u_z_h_w = true;
//#endif
            SoundManager.um_c_252();
        }
    }

    protected void um_b_219() {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_z_h_k) {
//#else
        if (u_z_h_w) {
//#endif
            long var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_j_a_k = var0 = System.currentTimeMillis();
//#else
            u_j_a_w = var0 = System.currentTimeMillis();
//#endif
            k_j_b = var0;
            this.lastLoopTimeMs = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_z_h_k = false;
//#else
            u_z_h_w = false;
//#endif
            this.showOnDisplay();
            hasJustResumed = true;
            if (!isFrameInProgress) {
                this.repaint();
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            um_h_318();
//#elif DEV_K850I_600KB
            um_h_319();
//#else
            um_h_317();
//#endif
        }
    }

    public void hideNotify() {
        this.um_a_66();
    }

    public void showNotify() {
        this.um_b_219();
    }

    public void sizeChanged(int var0, int var1) {
        canvasWidth = var0;
        canvasHeight = var1;
    }

    private void showOnDisplay() {
        if (display != null && display.getCurrent() != this) {
            display.setCurrent(this);
        }

        this.setFullScreenMode(true);
    }

    public void run() {
        try {
            this.showOnDisplay();
            isFrameInProgress = false;

//#if DEV_W910I_1MB || DEV_W910I_600KB
            while (u_i_a_k2 >= 0) {
                if (!u_z_h_k) {
//#else
            while (u_i_a_w >= 0) {
                if (!u_z_h_w) {
//#endif
                    this.repaint();
                    this.serviceRepaints();
                    hasJustResumed = false;
                    long var0 = System.currentTimeMillis();
                    this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, var0);
                    Thread.sleep(Math.max(1L, frameIntervalMs - (var0 - this.lastLoopTimeMs)));
                    this.lastLoopTimeMs = System.currentTimeMillis();
                } else {
                    this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, System.currentTimeMillis());
                    Thread.sleep(1L);
                }
            }
        } catch (Exception var1) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_i_a_k2 = -1;
//#else
            u_i_a_w = -1;
//#endif
        }

//#if DEV_W910I_1MB
        u_ab_g_k = null;
        u_ab_a_k = null;
        u_aab_a_k = null;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        u_ab_f_w = null;
        u_ab_a_w = null;
        u_aab_a_w = null;
//#elif DEV_W910I_600KB
        u_ab_f_k = null;
        u_ab_a_k = null;
        u_aab_a_k = null;
//#else
        u_ab_g_w = null;
        u_ab_a_w = null;
        u_aab_a_w = null;
//#endif
        System.gc();
        midlet.notifyDestroyed();
    }

    public void paint(Graphics var0) {
        var0 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (!u_z_h_k && !isFrameInProgress) {
//#else
        if (!u_z_h_w && !isFrameInProgress) {
//#endif
            isFrameInProgress = true;

            for (int var1 = 0; var1 < 24; var1++) {
//#if DEV_W910I_1MB
                u_ab_g_k[var1] = u_ab_a_k[var1];
                if (u_ab_a_k[var1] != 0) {
                    if (u_ab_a_k[var1] < 0) {
                        u_ab_a_k[var1] = 0;
                    } else if (u_ab_a_k[var1] < 126) {
                        u_ab_a_k[var1]++;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                u_ab_f_w[var1] = u_ab_a_w[var1];
                if (u_ab_a_w[var1] != 0) {
                    if (u_ab_a_w[var1] < 0) {
                        u_ab_a_w[var1] = 0;
                    } else if (u_ab_a_w[var1] < 126) {
                        u_ab_a_w[var1]++;
//#elif DEV_W910I_600KB
                u_ab_f_k[var1] = u_ab_a_k[var1];
                if (u_ab_a_k[var1] != 0) {
                    if (u_ab_a_k[var1] < 0) {
                        u_ab_a_k[var1] = 0;
                    } else if (u_ab_a_k[var1] < 126) {
                        u_ab_a_k[var1]++;
//#else
                u_ab_g_w[var1] = u_ab_a_w[var1];
                if (u_ab_a_w[var1] != 0) {
                    if (u_ab_a_w[var1] < 0) {
                        u_ab_a_w[var1] = 0;
                    } else if (u_ab_a_w[var1] < 126) {
                        u_ab_a_w[var1]++;
//#endif
                        if (var1 >= 18) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                            u_ab_a_k[var1] = (byte)(-u_ab_a_k[var1]);
//#else
                            u_ab_a_w[var1] = (byte)(-u_ab_a_w[var1]);
//#endif
                        }
                    }
                }
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_i_d_k > 0) {
                if (u_i_d_k != Integer.MAX_VALUE) {
                    u_i_d_k = u_i_d_k - frameDeltaMs;
//#else
            if (u_i_e_w > 0) {
                if (u_i_e_w != Integer.MAX_VALUE) {
                    u_i_e_w = u_i_e_w - frameDeltaMs;
//#endif
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                um_h_318();
//#elif DEV_K850I_600KB
                um_h_319();
//#else
                um_h_317();
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            if ((frameDeltaMs = (int)((u_j_a_k = System.currentTimeMillis()) - k_j_b)) < 0) {
//#else
            if ((frameDeltaMs = (int)((u_j_a_w = System.currentTimeMillis()) - k_j_b)) < 0) {
//#endif
                frameDeltaMs = 0;
            }

            if (frameDeltaMs > 1000) {
                frameDeltaMs = 1000;
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            k_j_b = u_j_a_k;
//#else
            k_j_b = u_j_a_w;
//#endif
            k_i_ff = k_i_ff + frameDeltaMs;
            k_i_fg++;

            try {
                u_graphics_b = var0;
                graphics = var0;
//#if DEV_K850I_600KB || DEV_W910I_1MB || DEV_W910I_600KB
                this.um_f_302();
//#else
                this.um_f_301();
//#endif
            } catch (Exception var2) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_i_a_k2 = -1;
//#else
                u_i_a_w = -1;
//#endif
            }

            isFrameInProgress = false;
        }
    }

    protected void keyPressed(int var0) {
        byte var1 = translateKeyCode(var0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_ab_a_k != null) {
            if (u_ab_a_k[var1] <= 0) {
                if (u_ab_a_k[var1] < 0) {
                    u_ab_a_k[var1] = 0;
//#else
        if (u_ab_a_w != null) {
            if (u_ab_a_w[var1] <= 0) {
                if (u_ab_a_w[var1] < 0) {
                    u_ab_a_w[var1] = 0;
//#endif
                }

//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (u_ab_a_k[var1] < 126) {
                    u_ab_a_k[var1]++;
//#else
                if (u_ab_a_w[var1] < 126) {
                    u_ab_a_w[var1]++;
//#endif
                }
            }
        }
    }

    protected void keyReleased(int var0) {
        byte var1 = translateKeyCode(var0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_ab_a_k != null) {
            if (u_ab_a_k[var1] > 0) {
                u_ab_a_k[var1] = (byte)(-u_ab_a_k[var1]);
//#else
        if (u_ab_a_w != null) {
            if (u_ab_a_w[var1] > 0) {
                u_ab_a_w[var1] = (byte)(-u_ab_a_w[var1]);
//#endif
            }
        }
    }

    public static void mapKey(boolean var0, int var1, int var2) {
        Integer var3 = new Integer(var1);
//#if DEV_W910I_1MB || DEV_W910I_600KB
        Hashtable var4 = u_hashtable_a_k;
        if ((Integer)u_hashtable_a_k.get(var3) != null) {
//#else
        Hashtable var4 = u_hashtable_a_w;
        if ((Integer)u_hashtable_a_w.get(var3) != null) {
//#endif
            var4.remove(var3);
        }

        var4.put(var3, new Integer(var2));
    }

    private static byte translateKeyCode(int var0) {
        Integer var1 = new Integer(var0);
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_hashtable_a_k == null) {
//#else
        if (u_hashtable_a_w == null) {
//#endif
            return 0;
        } else {
            Integer var2;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if ((var2 = (Integer)u_hashtable_a_k.get(var1)) != null) {
//#else
            if ((var2 = (Integer)u_hashtable_a_w.get(var1)) != null) {
//#endif
                return var2.byteValue();
            } else {
                return (var2 = (Integer)u_hashtable_b.get(var1)) != null ? var2.byteValue() : 0;
            }
        }
    }

//#if DEV_W910I_1MB
    public static void um_h_318() {
        if (u_ab_g_k != null && u_ab_a_k != null) {
//#elif DEV_K800I_600KB
    public static void um_h_317() {
        if (u_ab_f_w != null && u_ab_a_w != null) {
//#elif DEV_W910I_600KB
    public static void um_h_318() {
        if (u_ab_f_k != null && u_ab_a_k != null) {
//#elif DEV_K850I_600KB
    public static void um_h_319() {
        if (u_ab_f_w != null && u_ab_a_w != null) {
//#else
    public static void um_h_317() {
        if (u_ab_g_w != null && u_ab_a_w != null) {
//#endif
            for (int var0 = 0; var0 < 24; var0++) {
//#if DEV_W910I_1MB
                u_ab_g_k[var0] = 0;
                u_ab_a_k[var0] = 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                u_ab_f_w[var0] = 0;
                u_ab_a_w[var0] = 0;
//#elif DEV_W910I_600KB
                u_ab_f_k[var0] = 0;
                u_ab_a_k[var0] = 0;
//#else
                u_ab_g_w[var0] = 0;
                u_ab_a_w[var0] = 0;
//#endif
            }
        }
    }

    public static boolean um_b_225(int var0) {
//#if DEV_W910I_1MB
        return u_ab_g_k[var0] > 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        return u_ab_f_w[var0] > 0;
//#elif DEV_W910I_600KB
        return u_ab_f_k[var0] > 0;
//#else
        return u_ab_g_w[var0] > 0;
//#endif
    }

    public static int um_b_218() {
        int var0 = 24;

        while (--var0 >= 0) {
//#if DEV_W910I_1MB
            if (u_ab_g_k[var0] == 1) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            if (u_ab_f_w[var0] == 1) {
//#elif DEV_W910I_600KB
            if (u_ab_f_k[var0] == 1) {
//#else
            if (u_ab_g_w[var0] == 1) {
//#endif
                return var0;
            }
        }

        return -1;
    }

    public static int um_c_251() {
        int var0 = 24;

        while (--var0 >= 0) {
//#if DEV_W910I_1MB
            if (u_ab_g_k[var0] < 0) {
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            if (u_ab_f_w[var0] < 0) {
//#elif DEV_W910I_600KB
            if (u_ab_f_k[var0] < 0) {
//#else
            if (u_ab_g_w[var0] < 0) {
//#endif
                return var0;
            }
        }

        return -1;
    }

    public static boolean um_c_258(int var0) {
//#if DEV_W910I_1MB
        return u_ab_g_k[var0] == 1;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        return u_ab_f_w[var0] == 1;
//#elif DEV_W910I_600KB
        return u_ab_f_k[var0] == 1;
//#else
        return u_ab_g_w[var0] == 1;
//#endif
    }

    public static boolean um_d_279(int var0) {
//#if DEV_W910I_1MB
        return u_ab_g_k[var0] < 0;
//#elif DEV_K800I_600KB || DEV_K850I_600KB
        return u_ab_f_w[var0] < 0;
//#elif DEV_W910I_600KB
        return u_ab_f_k[var0] < 0;
//#else
        return u_ab_g_w[var0] < 0;
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_a_152(String var0, int var1, int var2) {
        um_a_147(var0);
        cosTable = (int[])um_a_70(0);
        um_a_70(1);
        um_i_326();
//#elif DEV_K850I_600KB
    static void um_a_156(String var0, int var1, int var2) {
        um_a_151(var0);
        cosTable = (int[])um_a_71(0);
        um_a_71(1);
        um_i_327();
//#else
    static void um_a_156(String var0, int var1, int var2) {
        um_a_151(var0);
        cosTable = (int[])um_a_71(0);
        um_a_71(1);
        um_i_325();
//#endif
    }

    static final int fixedToInt(int var0) {
        return var0 + (FIXED_ONE >> 1) >> 12;
    }

    private static boolean haveSameSign(long var0, long var1) {
        return (var0 ^ var1) >= 0L;
    }

    static int randomRange(int var0, int var1) {
        if (var1 != var0) {
            int var2;
            if ((var2 = random.nextInt()) < 0) {
                var2 = -var2;
            }

            return var0 + var2 % (var1 - var0);
        } else {
            return var1;
        }
    }

    static int cos(int var0) {
        if (var0 < 0) {
            var0 = -var0;
        }

        if ((var0 = var0 & ANGLE_360 - 1) <= ANGLE_90) {
            return cosTable[var0];
        } else if (var0 < ANGLE_180) {
            var0 = ANGLE_180 - var0;
            return -cosTable[var0];
        } else if (var0 <= ANGLE_270) {
            var0 -= ANGLE_180;
            return -cosTable[var0];
        } else {
            var0 = ANGLE_360 - var0;
            return cosTable[var0];
        }
    }

//#if DEV_K850I_600KB
    static int um_w_385(int var0) {
//#else
    static int um_w_383(int var0) {
//#endif
        int var1;
        return (var1 = cos(var0)) == 0 ? Integer.MAX_VALUE : (cos(ANGLE_90 - var0) << 12) / var1;
    }

    private static int findAngleForTan(int var0, int var1, int var2) {
        for (int var3 = var0; var3 < var1; var3++) {
//#if DEV_K850I_600KB
            if (um_w_385(var3) <= var2 && var2 < um_w_385(var3 + 1)) {
//#else
            if (um_w_383(var3) <= var2 && var2 < um_w_383(var3 + 1)) {
//#endif
                return var3;
            }
        }

        if (var0 == ANGLE_90 || var1 == ANGLE_90) {
            return ANGLE_90;
        } else {
            return var0 != ANGLE_270 && var1 != ANGLE_270 ? 0 : ANGLE_270;
        }
    }

    static int um_d_280(int var0, int var1) {
        if (atanTable == null) {
            atanTable = new int[FIXED_ONE + 1];

            for (int var2 = 0; var2 < FIXED_ONE + 1; var2++) {
                int var3 = var2;
                int var4 = FIXED_ONE;
                atanTable[var2] = FIXED_ONE > 0
                    ? (
                        var3 > 0
                            ? findAngleForTan(0, ANGLE_90, var3 * FIXED_ONE / var4)
                            : (var3 == 0 ? 0 : findAngleForTan(ANGLE_270, ANGLE_360, var3 * FIXED_ONE / var4))
                    )
                    : (
                        var4 == 0
                            ? (var3 > 0 ? ANGLE_90 : (var3 == 0 ? 0 : ANGLE_270))
                            : (
                                var3 > 0
                                    ? findAngleForTan(ANGLE_90, ANGLE_180, var3 * FIXED_ONE / var4)
                                    : (var3 == 0 ? ANGLE_180 : findAngleForTan(ANGLE_180, ANGLE_270, var3 * FIXED_ONE / var4))
                            )
                    );
            }
        }

        if (var0 == 0) {
            if (var1 > 0) {
                return ANGLE_90;
            } else {
                return var1 == 0 ? 0 : ANGLE_270;
            }
        } else if (var0 > 0) {
            if (var1 >= 0) {
                if (var0 >= var1) {
                    int var5 = var1 * FIXED_ONE / var0;
                    return atanTable[var5];
                } else {
                    int var6 = var0 * FIXED_ONE / var1;
                    return ANGLE_90 - atanTable[var6];
                }
            } else {
                var1 = -var1;
                if (var0 >= var1) {
                    int var7 = var1 * FIXED_ONE / var0;
                    return ANGLE_360 - atanTable[var7];
                } else {
                    int var8 = var0 * FIXED_ONE / var1;
                    return ANGLE_270 + atanTable[var8];
                }
            }
        } else {
            var0 = -var0;
            if (var1 >= 0) {
                if (var0 >= var1) {
                    int var9 = var1 * FIXED_ONE / var0;
                    return ANGLE_180 - atanTable[var9];
                } else {
                    int var10 = var0 * FIXED_ONE / var1;
                    return ANGLE_90 + atanTable[var10];
                }
            } else {
                var1 = -var1;
                if (var0 >= var1) {
                    int var11 = var1 * FIXED_ONE / var0;
                    return ANGLE_180 + atanTable[var11];
                } else {
                    int var12 = var0 * FIXED_ONE / var1;
                    return ANGLE_270 - atanTable[var12];
                }
            }
        }
    }

    static int intersectSegments(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        long var8 = var2 - var0;
        long var9 = var4 - var6;
        int var10;
        if (var8 < 0L) {
            var2 = var2;
            var10 = var0;
        } else {
            var10 = var2;
            var2 = var0;
        }

        if (var9 > 0L) {
            if (var10 < var6 || var4 < var2) {
                return 0;
            }
        } else if (var10 < var4 || var6 < var2) {
            return 0;
        }

        long var11 = var3 - var1;
        long var12 = var5 - var7;
        if (var11 < 0L) {
            var2 = var3;
            var3 = var1;
        } else {
            var3 = var3;
            var2 = var1;
        }

        if (var12 > 0L) {
            if (var3 < var7 || var5 < var2) {
                return 0;
            }
        } else if (var3 < var5 || var7 < var2) {
            return 0;
        }

        long var13 = var0 - var4;
        long var14 = var1 - var5;
        long var15 = var12 * var13 - var9 * var14;
        long var16;
        if ((var16 = var11 * var9 - var8 * var12) > 0L) {
            if (var15 < 0L || var15 > var16) {
                return 0;
            }
        } else if (var15 > 0L || var15 < var16) {
            return 0;
        }

        long var17 = var8 * var14 - var11 * var13;
        if (var16 > 0L) {
            if (var17 < 0L || var17 > var16) {
                return 0;
            }
        } else if (var17 > 0L || var17 < var16) {
            return 0;
        }

        if (var16 == 0L) {
            return -1;
        }

        long var18;
        long var19 = haveSameSign(var18 = var15 * var8, var16) ? var16 >> 1 : -var16 >> 1;
        intersectionX = (int)(var0 + (var18 + var19) / var16);
        var19 = haveSameSign(var18 = var15 * var11, var16) ? var16 >> 1 : -var16 >> 1;
        intersectionY = (int)(var1 + (var18 + var19) / var16);
        return 1;
    }

    static int fixedMultiply(int var0, int var1) {
        return (int)((long)var0 * var1 + (FIXED_ONE >> 1) >> 12);
    }

    static int fixedDivide(int var0, int var1) {
        return (int)(((long)var0 << 12 << 1) / var1 + 1L) >> 1;
    }

    static int intersectLineWithRect(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var6 = var4 + var6;
        var7 = var5 + var7;
        if (var0 - var2 == 0) {
            if (var2 < var4 || var2 > var6) {
                return 0;
            }

            var0 = var2;
            var1 = var5;
            var2 = var2;
            var3 = var7;
        } else {
            int var8;
            if ((var8 = fixedDivide(var1 - var3, var0 - var2)) == 0) {
                if (var3 < var5 || var3 > var7) {
                    return 0;
                }

                var0 = var4;
                var1 = var3;
                var2 = var6;
                var3 = var3;
            } else {
                int var9 = -fixedMultiply(var8, var2) + var3;
                var0 = var4;
                if ((var1 = fixedMultiply(var8, var4) + var9) < var5 || var1 > var7) {
                    var1 = var1 < var5 ? var5 : var7;
                    if ((var0 = fixedDivide(var9 - var1, -var8)) < var4 || var0 > var6) {
                        return 0;
                    }
                }

                var2 = var6;
                if ((var3 = fixedMultiply(var8, var2) + var9) < var5 || var3 > var7) {
                    var3 = var3 < var5 ? var5 : var7;
                    if ((var2 = fixedDivide(var9 - var3, -var8)) < var4 || var2 > var6) {
                        return 0;
                    }
                }
            }
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_aai_a_k[0][0] = var0;
        u_aai_a_k[0][1] = var1;
        u_aai_a_k[1][0] = var2;
        u_aai_a_k[1][1] = var3;
//#else
        u_aai_a_w[0][0] = var0;
        u_aai_a_w[0][1] = var1;
        u_aai_a_w[1][0] = var2;
        u_aai_a_w[1][1] = var3;
//#endif
        return var0 == var2 && var1 == var3 ? 2 : 4;
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_a_147(String var0) {
        u_i_f_k = 1;
//#else
    static void um_a_151(String var0) {
        u_i_g_w = 1;
//#endif
        boolean var1 = false;
        Object var2 = null;
        var0 = var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_str_b_k == null || var0 == null || var0.compareTo(u_str_b_k) != 0) {
            um_i_326();
            u_str_b_k = var0;
            u_ab_b_k = null;
            u_i_g_k = 0;
            u_inputStream_a = um_a_145(u_str_b_k);
            u_s_a_k = (short)readShortLE();
            u_as_a_k = new short[u_s_b_k = (short)readShortLE()];
//#elif DEV_K850I_600KB
        if (u_str_b_w == null || var0 == null || var0.compareTo(u_str_b_w) != 0) {
            um_i_327();
            u_str_b_w = var0;
            u_ab_b_w = null;
            u_i_h_w = 0;
            u_inputStream_a = um_a_149(u_str_b_w);
            u_s_a_w = (short)readShortLE();
            u_as_a_w = new short[u_s_b_w = (short)readShortLE()];
//#else
        if (u_str_b_w == null || var0 == null || var0.compareTo(u_str_b_w) != 0) {
            um_i_325();
            u_str_b_w = var0;
            u_ab_b_w = null;
            u_i_h_w = 0;
            u_inputStream_a = um_a_149(u_str_b_w);
            u_s_a_w = (short)readShortLE();
            u_as_a_w = new short[u_s_b_w = (short)readShortLE()];
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
            for (int var3 = 0; var3 < u_s_b_k; var3++) {
                u_as_a_k[var3] = (short)readShortLE();
//#else
            for (int var3 = 0; var3 < u_s_b_w; var3++) {
                u_as_a_w[var3] = (short)readShortLE();
//#endif
            }

//#if DEV_W910I_1MB
            u_i_i_k = 0;
            km_e_569();
//#elif DEV_K800I_600KB || DEV_K850I_600KB
            u_i_j_w = 0;
            releaseTrackHazard();
//#elif DEV_W910I_600KB
            u_i_i_k = 0;
            releaseTrackHazard();
//#else
            u_i_j_w = 0;
            km_e_569();
//#endif
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    private static InputStream um_a_145(String var0) {
//#else
    private static InputStream um_a_149(String var0) {
//#endif
        InputStream var1 = null;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_i_f_k == 3) {
            var1 = new ByteArrayInputStream(u_ab_b_k, u_i_g_k, u_ab_b_k.length - u_i_g_k);
        } else if (u_i_f_k != 2 && u_i_f_k == 1) {
//#else
        if (u_i_g_w == 3) {
            var1 = new ByteArrayInputStream(u_ab_b_w, u_i_h_w, u_ab_b_w.length - u_i_h_w);
        } else if (u_i_g_w != 2 && u_i_g_w == 1) {
//#endif
            var0 = var0;
            var1 = "".getClass().getResourceAsStream(var0);
        }

        return var1;
    }

//#if DEV_K800I_600KB || DEV_K850I_600KB || DEV_W910I_600KB
    private static void releaseTrackHazard() {
//#else
    private static void km_e_569() {
//#endif
        int var0;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_i_i_k == u_s_b_k - 1) {
            var0 = u_s_a_k - u_as_a_k[u_i_i_k];
//#else
        if (u_i_j_w == u_s_b_w - 1) {
            var0 = u_s_a_w - u_as_a_w[u_i_j_w];
//#endif
        } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            var0 = u_as_a_k[u_i_i_k + 1] - u_as_a_k[u_i_i_k];
//#else
            var0 = u_as_a_w[u_i_j_w + 1] - u_as_a_w[u_i_j_w];
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_ai_c_k = new int[var0 + 1];
//#else
        u_ai_c_w = new int[var0 + 1];
//#endif

        for (int var1 = 0; var1 < var0 + 1; var1++) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_ai_c_k[var1] = readIntLE();
//#else
            u_ai_c_w[var1] = readIntLE();
//#endif
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_i_326() {
//#elif DEV_K850I_600KB
    static void um_i_327() {
//#else
    static void um_i_325() {
//#endif
        drawSurfaceParticles();
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_i_f_k == 3) {
            u_ab_b_k = null;
//#else
        if (u_i_g_w == 3) {
            u_ab_b_w = null;
//#endif
        }

        System.gc();
    }

    private static void drawSurfaceParticles() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_h_k = 0;
//#else
        u_i_i_w = 0;
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static int um_x_386(int var0) {
        int var1 = u_s_b_k - 1;
//#elif DEV_K850I_600KB
    static int um_x_388(int var0) {
        int var1 = u_s_b_w - 1;
//#else
    static int um_x_386(int var0) {
        int var1 = u_s_b_w - 1;
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
        while (var1 >= 0 && u_as_a_k[var1] > var0) {
//#else
        while (var1 >= 0 && u_as_a_w[var1] > var0) {
//#endif
            var1--;
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_i_i_k != var1) {
            u_i_i_k = var1;
            um_i_326();
            if (u_i_i_k == 0) {
                String var2 = u_str_b_k;
                u_str_b_k = null;
                um_a_147(var2);
//#elif DEV_K850I_600KB
        if (u_i_j_w != var1) {
            u_i_j_w = var1;
            um_i_327();
            if (u_i_j_w == 0) {
                String var2 = u_str_b_w;
                u_str_b_w = null;
                um_a_151(var2);
//#else
        if (u_i_j_w != var1) {
            u_i_j_w = var1;
            um_i_325();
            if (u_i_j_w == 0) {
                String var2 = u_str_b_w;
                u_str_b_w = null;
                um_a_151(var2);
//#endif
            } else {
//#if DEV_W910I_1MB
                u_inputStream_a = um_a_145(u_str_b_k + "." + u_i_i_k);
                km_e_569();
//#elif DEV_K800I_600KB || DEV_K850I_600KB
                u_inputStream_a = um_a_149(u_str_b_w + "." + u_i_j_w);
                releaseTrackHazard();
//#elif DEV_W910I_600KB
                u_inputStream_a = um_a_145(u_str_b_k + "." + u_i_i_k);
                releaseTrackHazard();
//#else
                u_inputStream_a = um_a_149(u_str_b_w + "." + u_i_j_w);
                km_e_569();
//#endif
            }
        } else if (u_inputStream_a == null) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_i_i_k == 0) {
                String var3 = u_str_b_k;
                u_str_b_k = null;
                um_a_147(var3);
//#else
            if (u_i_j_w == 0) {
                String var3 = u_str_b_w;
                u_str_b_w = null;
                um_a_151(var3);
//#endif
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_inputStream_a = um_a_145(u_str_b_k + "." + u_i_i_k);
//#else
                u_inputStream_a = um_a_149(u_str_b_w + "." + u_i_j_w);
//#endif
            }
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        var0 -= u_as_a_k[u_i_i_k];
        var1 = u_ai_c_k[var0];
        var0 = u_ai_c_k[var0 + 1] - u_ai_c_k[var0];
//#else
        var0 -= u_as_a_w[u_i_j_w];
        var1 = u_ai_c_w[var0];
        var0 = u_ai_c_w[var0 + 1] - u_ai_c_w[var0];
//#endif
        var1 = var1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_i_h_k != var1) {
            if (u_i_h_k > var1) {
//#else
        if (u_i_i_w != var1) {
            if (u_i_i_w > var1) {
//#endif
                drawSurfaceParticles();
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (u_i_i_k == 0) {
                    u_inputStream_a = um_a_145(u_str_b_k);
//#else
                if (u_i_j_w == 0) {
                    u_inputStream_a = um_a_149(u_str_b_w);
//#endif
                } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    u_inputStream_a = um_a_145(u_str_b_k + "." + u_i_i_k);
//#else
                    u_inputStream_a = um_a_149(u_str_b_w + "." + u_i_j_w);
//#endif
                }
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                var1 -= u_i_h_k;
//#else
                var1 -= u_i_i_w;
//#endif
            }

            um_c_257(var1);
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_z_c_k = false;
//#else
        u_z_c_w = false;
//#endif
        if (var0 > 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_i_aT = readByte() & 0xFF;
//#else
            u_i_aT_w = readByte() & 0xFF;
//#endif
            var0--;
        }

        return var0;
    }

    static byte[] um_a_76(int var0) {
//#if DEV_K850I_600KB
        var0 = um_x_388(var0);
//#else
        var0 = um_x_386(var0);
//#endif
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

    static void um_c_257(int var0) {
        if (var0 != 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_i_f_k == 3) {
                u_i_h_k += var0;
//#else
            if (u_i_g_w == 3) {
                u_i_i_w += var0;
//#endif

                try {
                    while (var0 > 0) {
                        var0 = (int)(var0 - u_inputStream_a.skip(var0));
                    }
                } catch (Exception var1) {
                }
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                if (u_ab_c_k == null) {
                    u_ab_c_k = new byte[256];
//#else
                if (u_ab_c_w == null) {
                    u_ab_c_w = new byte[256];
//#endif
                }

                while (var0 > 256) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    readFully(u_ab_c_k, 0, 256);
//#else
                    readFully(u_ab_c_w, 0, 256);
//#endif
                    var0 -= 256;
                }

                if (var0 > 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    readFully(u_ab_c_k, 0, var0);
//#else
                    readFully(u_ab_c_w, 0, var0);
//#endif
                }
            }
        }
    }

    static int readByte() {
        int var0 = 0;

        try {
            var0 = u_inputStream_a.read();
        } catch (Exception var1) {
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_h_k++;
//#else
        u_i_i_w++;
//#endif
        return var0;
    }

    static int readShortLE() {
        return readByte() & 0xFF | (readByte() & 0xFF) << 8;
    }

    static int readIntLE() {
        return readByte() & 0xFF | (readByte() & 0xFF) << 8 | (readByte() & 0xFF) << 16 | (readByte() & 0xFF) << 24;
    }

    private static int readFully(byte[] var0, int var1, int var2) {
        var1 = 0;
        int var3 = var2;

        try {
            while (var3 > 0) {
                int var4 = u_inputStream_a.read(var0, var1, var3);
                var3 -= var4;
                var1 += var4;
            }
        } catch (Exception var5) {
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_h_k += var2;
//#else
        u_i_i_w += var2;
//#endif
        return var2;
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static Object um_a_70(int var0) {
        um_x_386(var0);
        u_i_j_k = 0;
//#elif DEV_K850I_600KB
    static Object um_a_71(int var0) {
        um_x_388(var0);
        u_i_k_w = 0;
//#else
    static Object um_a_71(int var0) {
        um_x_386(var0);
        u_i_k_w = 0;
//#endif
        Object var1 = readTypedArray(u_inputStream_a);
//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_h_k = u_i_h_k + u_i_j_k;
//#else
        u_i_i_w = u_i_i_w + u_i_k_w;
//#endif
        return var1;
    }

    static void loadMimeTypeTable(String var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (u_aab_a_k == null) {
//#else
        if (u_aab_a_w == null) {
//#endif
            InputStream var1 = u_inputStream_a;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_inputStream_a = um_a_145(var0);
//#else
            u_inputStream_a = um_a_149(var0);
//#endif
            int var2;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_aab_a_k = new byte[var2 = readByte()][];
//#else
            u_aab_a_w = new byte[var2 = readByte()][];
//#endif

            for (int var3 = 0; var3 < var2; var3++) {
                int var4 = readByte();
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_aab_a_k[var3] = new byte[var4];
                readFully(u_aab_a_k[var3], 0, var4);
//#else
                u_aab_a_w[var3] = new byte[var4];
                readFully(u_aab_a_w[var3], 0, var4);
//#endif
            }

            try {
                u_inputStream_a.close();
            } catch (Exception var5) {
            }

            u_inputStream_a = var1;
        }
    }

    static String getMimeType(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (var0 >= u_aab_a_k.length) {
//#else
        if (var0 >= u_aab_a_w.length) {
//#endif
            return "";
        }

        try {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            return new String(u_aab_a_k[var0], "UTF-8");
//#else
            return new String(u_aab_a_w[var0], "UTF-8");
//#endif
        } catch (Exception var1) {
            return "";
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static final int um_a_161(Graphics var0) {
//#else
    static final int um_a_165(Graphics var0) {
//#endif
        return var0.getClipX();
    }

    static final int um_b_247(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_268(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_288(Graphics var0) {
        return var0.getClipHeight();
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static final void um_a_164(Graphics var0, int var1, int var2, int var3, int var4) {
//#else
    static final void um_a_168(Graphics var0, int var1, int var2, int var3, int var4) {
//#endif
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_249(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static final boolean um_a_163(Graphics var0) {
//#else
    static final boolean um_a_167(Graphics var0) {
//#endif
        return var0 != null;
    }

    static final void um_c_264(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_270(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_285(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
//#if DEV_K800I_600KB || DEV_K850I_600KB
    }

    static final void um_a_91(int var0, int var1, int var2, int var3, int var4, int var5) {
        graphics.drawArc(var0, var1, var2, var3, 0, 360);
//#else
//#endif
    }

//#if DEV_W910I_1MB
    static final void um_a_153(String var0, int var1, int var2, int var3) {
//#elif DEV_W910I_600KB
    static final void um_a_91(int var0, int var1, int var2, int var3, int var4, int var5) {
        graphics.drawArc(var0, var1, var2, var3, 0, 360);
    }

    static final void um_a_153(String var0, int var1, int var2, int var3) {
//#else
    static final void um_a_157(String var0, int var1, int var2, int var3) {
//#endif
        var1 = 20;
        if ((20 & 2) != 0) {
            int var4;
            var1 = (var4 = var1 & -3) | 64;
        }

        var3 = var1;

        try {
            graphics.drawString(var0, 0, 0, var3);
        } catch (Exception var5) {
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static final void um_a_170(Graphics var0, Image var1, int var2, int var3, int var4) {
//#else
    static final void um_a_174(Graphics var0, Image var1, int var2, int var3, int var4) {
//#endif
        try {
            var0.drawImage(var1, var2, var3, 20);
        } catch (Exception var5) {
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static final void um_a_172(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
//#else
    static final void um_a_176(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
//#endif
        if (var3 + 0 >= var0.getWidth()) {
            var3 += var0.getWidth() - (var3 + 0);
        }

        if (var4 + 0 >= var0.getHeight()) {
            var4 += var0.getHeight() - (var4 + 0);
        }

        if (var4 > 0 && var3 > 0) {
            try {
                graphics.drawRegion(var0, 0, 0, var3, var4, var5, var6, var7, 20);
            } catch (Exception var9) {
            }
        }
    }

    static final Image um_a_204(int[] var0, int var1, int var2, boolean var3) {
        return Image.createRGBImage(var0, var1, var2, var3);
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static final void um_a_171(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
//#else
    static final void um_a_175(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
//#endif
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_201(var1, var6, var7, var10);
        }

        var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, var8);
    }

    public static void um_d_278(int var0) {
        try {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if (u_j_d_k < u_j_a_k) {
//#else
            if (u_j_d_w < u_j_a_w) {
//#endif
                display.vibrate(100);
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_j_d_k = u_j_a_k + 200L;
//#else
                u_j_d_w = u_j_a_w + 200L;
//#endif
            }
        } catch (Exception var1) {
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_a_144(Object var0, int var1, Object var2, int var3, int var4) {
//#else
    static void um_a_148(Object var0, int var1, Object var2, int var3, int var4) {
//#endif
        System.arraycopy(var0, 0, var2, 0, var4);
    }

    private static Object readTypedArray(InputStream var0) {
        Object var1 = null;

        try {
            int var2;
            int var3 = (var2 = readByteCounted(var0)) >> 4;
            int var4 = var2 & 7;
            if ((var2 & 8) != 0) {
                var2 = readShortLECounted(var0);
            } else {
                var2 = readByteCounted(var0);
            }

            switch (var4) {
                case 0:
                    byte[] var5 = new byte[var2];

                    for (int var6 = 0; var6 < var2; var6++) {
                        var5[var6] = (byte)readByteCounted(var0);
                    }

                    var1 = var5;
                    break;
                case 1:
                    short[] var7 = new short[var2];
                    if (var3 == 0) {
                        for (int var8 = 0; var8 < var2; var8++) {
                            var7[var8] = (byte)readByteCounted(var0);
                        }
                    } else {
                        for (int var9 = 0; var9 < var2; var9++) {
                            var7[var9] = (short)readShortLECounted(var0);
                        }
                    }

                    var1 = var7;
                    break;
                case 2:
                    int[] var10 = new int[var2];
                    if (var3 == 0) {
                        for (int var11 = 0; var11 < var2; var11++) {
                            var10[var11] = (byte)readByteCounted(var0);
                        }
                    } else if (var3 == 1) {
                        for (int var12 = 0; var12 < var2; var12++) {
                            var10[var12] = (short)readShortLECounted(var0);
                        }
                    } else {
                        for (int var13 = 0; var13 < var2; var13++) {
                            var10[var13] = readIntLECounted(var0);
                        }
                    }

                    var1 = var10;
                    break;
                default:
                    Object[] var14;
                    switch (var4 = var4 & 3) {
                        case 0:
                            if (var3 == 2) {
                                var14 = (Object[])(new byte[var2][]);
                            } else {
                                var14 = (Object[])(new byte[var2][][]);
                            }
                            break;
                        case 1:
                            if (var3 == 2) {
                                var14 = (Object[])(new short[var2][]);
                            } else {
                                var14 = (Object[])(new short[var2][][]);
                            }
                            break;
                        default:
                            if (var3 == 2) {
                                var14 = (Object[])(new int[var2][]);
                            } else {
                                var14 = (Object[])(new int[var2][][]);
                            }
                    }

                    for (int var15 = 0; var15 < var2; var15++) {
                        var14[var15] = readTypedArray(var0);
                    }

                    var1 = var14;
            }
        } catch (Exception var16) {
        }

        return var1;
    }

    private static int readByteCounted(InputStream var0) throws Exception {
        int var1;
        if ((var1 = var0.read()) >= 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_i_j_k++;
//#else
            u_i_k_w++;
//#endif
        }

        return var1;
    }

    private static int readShortLECounted(InputStream var0) throws Exception {
        return readByteCounted(var0) & 0xFF | (readByteCounted(var0) & 0xFF) << 8;
    }

    private static int readIntLECounted(InputStream var0) throws Exception {
        return readByteCounted(var0) & 0xFF | (readByteCounted(var0) & 0xFF) << 8 | (readByteCounted(var0) & 0xFF) << 16 | (readByteCounted(var0) & 0xFF) << 24;
    }

    private static int readFullyCounted(InputStream var0, byte[] var1, int var2, int var3) {
        var2 = 0;
        int var4 = var3;

        try {
            while (var4 > 0) {
                int var5 = var0.read(var1, var2, var4);
                var4 -= var5;
                var2 += var5;
            }
        } catch (Exception var6) {
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_i_j_k += var3;
//#else
        u_i_k_w += var3;
//#endif
        return var3;
    }

    private static int um_d_287(InputStream var0) {
        try {
//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_ai_d_k = new int[(u_i_k_k = readIntLECounted(var0)) + 1];
//#else
            u_ai_d_w = new int[(u_i_l_w = readIntLECounted(var0)) + 1];
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
            for (int var1 = 1; var1 < u_i_k_k + 1; var1++) {
                u_ai_d_k[var1] = readIntLECounted(var0);
//#else
            for (int var1 = 1; var1 < u_i_l_w + 1; var1++) {
                u_ai_d_w[var1] = readIntLECounted(var0);
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_ab_d_k = new byte[u_ai_d_k[u_i_k_k]];
            readFullyCounted(var0, u_ab_d_k, 0, u_ab_d_k.length);
//#else
            u_ab_d_w = new byte[u_ai_d_w[u_i_l_w]];
            readFullyCounted(var0, u_ab_d_w, 0, u_ab_d_w.length);
//#endif
        } catch (Exception var2) {
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        return u_ab_d_k.length + (u_i_k_k + 1 << 2);
//#else
        return u_ab_d_w.length + (u_i_l_w + 1 << 2);
//#endif
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_a_150(String var0, int var1) {
        um_j_333();
        um_a_147(var0);
        um_x_386(var1);
//#elif DEV_K850I_600KB
    static void um_a_154(String var0, int var1) {
        um_j_334();
        um_a_151(var0);
        um_x_388(var1);
//#else
    static void um_a_154(String var0, int var1) {
        um_j_332();
        um_a_151(var0);
        um_x_386(var1);
//#endif
        um_d_287(u_inputStream_a);
//#if DEV_W910I_1MB || DEV_W910I_600KB
        um_i_326();
        String[] var2 = new String[u_i_k_k];
//#elif DEV_K850I_600KB
        um_i_327();
        String[] var2 = new String[u_i_l_w];
//#else
        um_i_325();
        String[] var2 = new String[u_i_l_w];
//#endif

//#if DEV_W910I_1MB || DEV_W910I_600KB
        for (int var3 = 0; var3 < u_i_k_k; var3++) {
            var2[var3] = um_b_222(var3);
//#else
        for (int var3 = 0; var3 < u_i_l_w; var3++) {
            var2[var3] = um_b_223(var3);
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_astr_a_k = var2;
        u_ai_d_k = null;
        u_ab_d_k = null;
//#else
        u_astr_a_w = var2;
        u_ai_d_w = null;
        u_ab_d_w = null;
//#endif
        System.gc();
    }

    private static String decodeUtf8(byte[] var0, int var1, int var2) {
        char[] var3 = new char[var2];
        int var4 = 0;
        int var5 = var1;
        var1 += var2;

        while (var5 < var1) {
            if ((var0[var5] & 128) == 0) {
                var3[var4++] = (char)var0[var5++];
            } else if ((var0[var5] & 224) != 224 || var5 + 2 >= var1 || (var0[var5 + 1] & 192) != 128 || (var0[var5 + 2] & 192) != 128) {
                if ((var0[var5] & 192) != 192 || var5 + 1 >= var1 || (var0[var5 + 1] & 192) != 128) {
                    return "";
                }

                var3[var4++] = (char)((var0[var5] & 31) << 6 | var0[var5 + 1] & 63);
                var5 += 2;
            } else {
                var3[var4++] = (char)((var0[var5] & 15) << 12 | (var0[var5 + 1] & 63) << 6 | var0[var5 + 2] & 63);
                var5 += 3;
            }
        }

        return new String(var3, 0, var4);
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static String um_b_222(int var0) {
        if (u_astr_a_k != null) {
            return u_astr_a_k[var0];
//#else
    static String um_b_223(int var0) {
        if (u_astr_a_w != null) {
            return u_astr_a_w[var0];
//#endif
        }

        try {
            int var1;
//#if DEV_W910I_1MB || DEV_W910I_600KB
            if ((var1 = u_ai_d_k[var0 + 1] - u_ai_d_k[var0]) == 0) {
//#else
            if ((var1 = u_ai_d_w[var0 + 1] - u_ai_d_w[var0]) == 0) {
//#endif
                return null;
            } else {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                return !u_str_a.equals("UTF-8") ? new String(u_ab_d_k, u_ai_d_k[var0], var1, u_str_a) : decodeUtf8(u_ab_d_k, u_ai_d_k[var0], var1);
//#else
                return !u_str_a_w.equals("UTF-8") ? new String(u_ab_d_w, u_ai_d_w[var0], var1, u_str_a_w) : decodeUtf8(u_ab_d_w, u_ai_d_w[var0], var1);
//#endif
            }
        } catch (Exception var2) {
            return null;
        }
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_j_333() {
        if (u_astr_a_k != null) {
            for (int var0 = 0; var0 < u_i_k_k; var0++) {
                u_astr_a_k[var0] = null;
//#elif DEV_K850I_600KB
    static void um_j_334() {
        if (u_astr_a_w != null) {
            for (int var0 = 0; var0 < u_i_l_w; var0++) {
                u_astr_a_w[var0] = null;
//#else
    static void um_j_332() {
        if (u_astr_a_w != null) {
            for (int var0 = 0; var0 < u_i_l_w; var0++) {
                u_astr_a_w[var0] = null;
//#endif
            }

//#if DEV_W910I_1MB || DEV_W910I_600KB
            u_astr_a_k = null;
//#else
            u_astr_a_w = null;
//#endif
        }

//#if DEV_W910I_1MB || DEV_W910I_600KB
        u_ai_d_k = null;
        u_ab_d_k = null;
        u_i_k_k = 0;
//#else
        u_ai_d_w = null;
        u_ab_d_w = null;
        u_i_l_w = 0;
//#endif
    }

    private static void closeRecordStore() {
        if (u_recordStore_a != null) {
            try {
                u_recordStore_a.closeRecordStore();
            } catch (RecordStoreException var0) {
            }

            u_recordStore_a = null;
        }
    }

    private static void um_c_267(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static byte[] um_a_148(String var0) throws Exception {
//#else
    static byte[] um_a_152(String var0) throws Exception {
//#endif
        return readRmsSingleRecord(var0);
    }

    private static byte[] readRmsSingleRecord(String var0) throws Exception {
        byte[] var1 = null;

        try {
            um_c_267(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                var1 = u_recordStore_a.getRecord(1);
            }
        } catch (RecordStoreException var2) {
            new StringBuffer().append("ERROR! Failed reading from RMS: ").append(var2);
            var1 = null;
        }

        closeRecordStore();
        return var1;
    }

//#if DEV_W910I_1MB || DEV_W910I_600KB
    static void um_a_159(String var0, byte[] var1) throws Exception {
//#else
    static void um_a_163(String var0, byte[] var1) throws Exception {
//#endif
        int var2 = var1.length;
        boolean var3 = false;
        var1 = var1;
        var0 = var0;

        try {
            um_c_267(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, var1, 0, var2);
            } else {
                u_recordStore_a.addRecord(var1, 0, var2);
            }
        } catch (RecordStoreException var4) {
        }

        closeRecordStore();
    }

    public static void um_e_294(int var0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
        if (var0 != u_i_l_k || u_ai_e_k == null) {
            u_i_l_k = var0;
            if (u_ai_e_k == null) {
                u_ai_e_k = new int[4096];
//#else
        if (var0 != u_i_m_w || u_ai_e_w == null) {
            u_i_m_w = var0;
            if (u_ai_e_w == null) {
                u_ai_e_w = new int[4096];
//#endif
            }

            int var1 = 4096;

            while (var1 > 0) {
//#if DEV_W910I_1MB || DEV_W910I_600KB
                u_ai_e_k[--var1] = var0;
//#else
                u_ai_e_w[--var1] = var0;
//#endif
            }
        }
    }

    public static void fillRectTranslucent(Graphics var0, int var1, int var2, int var3, int var4) {
        int var5 = var0.getClipX();
        int var6 = var0.getClipY();
        int var7 = var0.getClipWidth();
        int var8 = var0.getClipHeight();
        int var9 = var1 > var5 ? var1 : var5;
        int var10 = var2 > var6 ? var2 : var6;
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_249(var0, var9, var10, var3, var4);
            if (var3 * var4 < 4096) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                int[] var14 = u_ai_e_k;
                um_a_171(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#else
                int[] var14 = u_ai_e_w;
                um_a_175(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#endif
            } else {
                var3 += var9;
                var4 += var10;

                for (int var15 = var9; var15 < var3; var15 += 64) {
                    for (int var16 = var10; var16 < var4; var16 += 64) {
                        int var17 = var16;
                        int var18 = var15;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                        int[] var19 = u_ai_e_k;
                        um_a_171(var0, var19, 0, 64, var18, var17, 64, 64, true, true, 0);
//#else
                        int[] var19 = u_ai_e_w;
                        um_a_175(var0, var19, 0, 64, var18, var17, 64, 64, true, true, 0);
//#endif
                    }
                }
            }

            um_b_249(var0, var5, var6, var7, var8);
        }
    }

    public static void um_a_92(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = var0 + var2 - 1;
        int var11 = var1 + 14 - 1;
        var2 = 156 << 16;
        var3 = 185 << 16;
        var4 = 242 << 16;
        var9 = var11 - var1;
        var7 = (-115 << 16) / var9;
        var8 = (-85 << 16) / var9;
        var9 = (-67 << 16) / var9;

        for (int var12 = var1; var12 <= var11; var12++) {
            int var13 = var2 >> 16;
            int var14 = var3 >> 16;
            int var15 = var4 >> 16;
            int var16 = var14;
            int var17 = var13;
            graphics.setColor(0xFF000000 | var17 << 16 | var16 << 8 | var15);
            um_c_264(var0, var12, var10, var12);
            var2 += var7;
            var3 += var8;
            var4 += var9;
        }
    }

    public static void fillGradientRectAlpha(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        int var7 = var2;
        int var8 = var3;
        if (var6 == 16 || var6 == 32) {
            var7 = var3;
            var8 = var2;
        }

        if (var6 == 4 || var6 == 16) {
            int var9 = var4;
            var4 = var5;
            var5 = var9;
        }

        int[] var10 = AnimatedSprite.um_a_197(null);
        int var11 = var8 < var10.length / var7 ? var8 : var10.length / var7;
        int var12 = var4 >>> 24;
        int var13 = var4 >> 16 & 0xFF;
        int var14 = var4 >> 8 & 0xFF;
        int var15 = var4 & 0xFF;
        int var16 = var5 >>> 24;
        int var17 = var5 >> 16 & 0xFF;
        int var18 = var5 >> 8 & 0xFF;
        var5 &= 255;
        var7--;
        int var19 = (var16 - var12 << 16) / var7;
        var17 = (var17 - var13 << 16) / var7;
        int var20 = (var18 - var14 << 16) / var7;
        int var21 = (var5 - var15 << 16) / var7;
        var7++;
        var12 <<= 16;
        var13 <<= 16;
        var14 <<= 16;
        var15 <<= 16;
        if (var6 != 4 && var6 != 8) {
            var18 = 1;
            var5 = 0;
        } else {
            var18 = var2;
            var5 = -(var2 * var11) + 1;
        }

        var16 = 0;

        for (int var22 = 0; var22 < var7; var22++) {
            for (int var23 = var11; --var23 >= 0; var16 += var18) {
                var10[var16] = var4;
            }

            var12 += var19;
            var13 += var17;
            var14 += var20;
            var15 += var21;
            var4 = var12 << 8 & 0xFF000000 | var13 & 0xFF0000 | var14 >> 8 & 0xFF00 | var15 >> 16 & 0xFF;
            var16 += var5;
        }

        if (var6 != 4 && var6 != 8) {
            if (var6 == 16 || var6 == 32) {
                while (var8 > 0) {
                    var7 = var11 < var8 ? var11 : var8;
                    var6 = var0;
                    var5 = var11;
                    int[] var24 = var10;
                    Graphics var25 = graphics;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                    um_a_171(graphics, var24, 0, var5, var6, var1, var7, var3, true, true, 0);
//#else
                    um_a_175(graphics, var24, 0, var5, var6, var1, var7, var3, true, true, 0);
//#endif
                    var0 += var11;
                    var8 -= var11;
                }
            }
        } else {
            while (var8 > 0) {
                var7 = var11 < var8 ? var11 : var8;
                var6 = var1;
                var5 = var2;
                int[] var26 = var10;
                Graphics var27 = graphics;
//#if DEV_W910I_1MB || DEV_W910I_600KB
                um_a_171(graphics, var26, 0, var2, var0, var6, var5, var7, true, true, 0);
//#else
                um_a_175(graphics, var26, 0, var2, var0, var6, var5, var7, true, true, 0);
//#endif
                var1 += var11;
                var8 -= var11;
            }
        }
    }
}
