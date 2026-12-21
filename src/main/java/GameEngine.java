//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1 || DEV_Z140V || DEV_ZV10
//#else
import java.io.ByteArrayInputStream;
//#endif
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
//#if DEV_S40V3A || DEV_V8
    private static Graphics u_graphics_b = null;
    static boolean u_z_h;
    static int u_i_a2;
    private static long u_j_a;
//#elif DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
    private static Graphics u_graphics_b = null;
    static boolean u_z_h;
    static int u_i_a;
    private static long u_j_a;
//#elif DEV_GS290 || DEV_KP500
    private static Graphics u_graphics_a = null;
    static boolean u_z_h;
    static int u_i_a;
    private static long u_j_a;
//#elif DEV_F480 || DEV_GTM8800 || DEV_KM900 || DEV_S8000 || DEV_SGHI900 || DEV_X1 || DEV_Z140V || DEV_ZV10
    private static Graphics screenGraphics = null;
    static boolean isPaused;
    static int loopState;
    private static long frameStartTimeMs;
    private static long lastPaintTimeMs;
//#else
    private static Graphics screenGraphics = null;
    static boolean isPaused;
    static int loopState;
    static long frameStartTimeMs;
    static long lastPaintTimeMs;
//#endif
    static boolean hasJustResumed;
//#if DEV_S40V3A || DEV_V8
    static int canvasWidth = DeviceConfig.screenWidth;
    static int canvasHeight = DeviceConfig.screenHeight;
    private static Display display;
    private static boolean isFrameInProgress;
    private static MIDlet midlet;
    private static int frameIntervalMs = 1000 / DeviceConfig.targetFramesPerSecond;
    private long lastLoopTimeMs;
    private static int maybeLoopDelayMs = -1;
    private static Image backBuffer = null;
    private static Graphics backBufferGraphics = null;
    private static boolean isBackBufferEnabled = true;
    static int frameDeltaMs;
    private static long u_j_c;
    static int u_i_e2;
    static int u_i_f2;
    static GameEngine u_ok_a;
    static byte[] u_ab_f;
    private static byte[] u_ab_a;
    private static int u_i_c;
    private static int u_i_d;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h;
    private static int u_i_i = -9999;
    private static int u_i_j;
    private static Hashtable u_hashtable_a;
    private static Hashtable u_hashtable_b;
    static final int FIXED_ONE;
    static final int FIXED_HALF = (FIXED_ONE = 1 << DeviceConfig.fixedPointShift) >> 1;
    private static Random random;
//#elif DEV_S40V51MB
    static int canvasWidth = DeviceConfig.screenWidth;
    static int canvasHeight = DeviceConfig.screenHeight;
    private static Display display;
    private static boolean isFrameInProgress;
    private static MIDlet midlet;
    private static int frameIntervalMs = 1000 / DeviceConfig.targetFramesPerSecond;
    private long lastLoopTimeMs;
    private static int maybeLoopDelayMs = -1;
    private static Image backBuffer = null;
    private static Graphics backBufferGraphics = null;
    private static boolean isBackBufferEnabled = true;
    static int frameDeltaMs;
    private static long u_j_c;
    static int u_i_e2;
    static int u_i_f2;
    static GameEngine u_ol_a;
    static byte[] u_ab_g;
    private static byte[] u_ab_a;
    private static int u_i_d;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h;
    private static int u_i_i;
    private static int u_i_j = -9999;
    private static int u_i_k;
    private static Hashtable u_hashtable_a;
    private static Hashtable u_hashtable_b;
    static final int FIXED_ONE;
    static final int FIXED_HALF = (FIXED_ONE = 1 << DeviceConfig.fixedPointShift) >> 1;
    private static Random random;
//#elif DEV_S40V5600KB
    static int canvasWidth = DeviceConfig.screenWidth;
    static int canvasHeight = DeviceConfig.screenHeight;
    private static Display display;
    private static boolean isFrameInProgress;
    private static MIDlet midlet;
    private static int frameIntervalMs = 1000 / DeviceConfig.targetFramesPerSecond;
    private long lastLoopTimeMs;
    private static int maybeLoopDelayMs = -1;
    private static Image backBuffer = null;
    private static Graphics backBufferGraphics = null;
    private static boolean isBackBufferEnabled = true;
    static int frameDeltaMs;
    private static long u_j_c;
    static int u_i_e2;
    static int u_i_f2;
    static GameEngine u_ol_a;
    static byte[] u_ab_f;
    private static byte[] u_ab_a;
    private static int u_i_d;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h;
    private static int u_i_i;
    private static int u_i_j = -9999;
    private static int u_i_k;
    private static Hashtable u_hashtable_a;
    private static Hashtable u_hashtable_b;
    static final int FIXED_ONE;
    static final int FIXED_HALF = (FIXED_ONE = 1 << DeviceConfig.fixedPointShift) >> 1;
    private static Random random;
//#elif DEV_S40V6C300
    private static int canvasWidth = DeviceConfig.screenWidth;
    private static int canvasHeight = DeviceConfig.screenHeight;
    private static Display display;
    private static boolean isFrameInProgress;
    private static MIDlet midlet;
    private static int frameIntervalMs = 1000 / DeviceConfig.targetFramesPerSecond;
    private long lastLoopTimeMs;
    private static int maybeLoopDelayMs = -1;
    private static Image backBuffer = null;
    private static Graphics backBufferGraphics = null;
    private static boolean isBackBufferEnabled = true;
    static int frameDeltaMs;
    private static long u_j_c;
    static int u_i_c2;
    static int u_i_d2;
    static GameEngine u_ol_a;
    static byte[] u_ab_f;
    private static byte[] u_ab_a;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h;
    private static int u_i_i;
    private static int u_i_j;
    private static int u_i_k;
    private static int u_i_l = -9999;
    private static int u_i_m;
    private static Hashtable u_hashtable_a;
    private static Hashtable u_hashtable_b;
    static final int FIXED_ONE;
    static final int FIXED_HALF = (FIXED_ONE = 1 << DeviceConfig.fixedPointShift) >> 1;
    private static Random random;
//#elif DEV_KU990
    static int canvasWidth = DeviceConfig.screenWidth;
    static int canvasHeight = DeviceConfig.screenHeight;
    static Display display;
    private static boolean isFrameInProgress;
    static MIDlet midlet;
    private static int frameIntervalMs = 1000 / DeviceConfig.targetFramesPerSecond;
    private long lastLoopTimeMs;
    static int maybeLoopDelayMs = -1;
    private static Image backBuffer = null;
    private static Graphics backBufferGraphics = null;
    static boolean isBackBufferEnabled = true;
    static int frameDeltaMs;
    private static long previousFrameTimeMs;
    static int totalElapsedMs;
    static int frameCounter;
    static GameEngine k_on_a;
    static byte[] k_ab_s;
    static byte[] k_ab_t;
    static int k_i_fh;
    static int k_i_fi;
    static int k_i_fj;
    static int k_i_fk;
    static int k_i_fl;
    static int k_i_fm;
    static int k_i_fn = -9999;
    static int k_i_fo;
    private static Hashtable k_hashtable_a;
    private static Hashtable k_hashtable_b;
    static final int FIXED_ONE = 1 << DeviceConfig.fixedPointShift;
    static final int FIXED_HALF = FIXED_ONE >> 1;
    static Random random;
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
    private static int k_i_fb = DeviceConfig.screenWidth;
    private static int k_i_fc = DeviceConfig.screenHeight;
    private static Display k_display_a;
    private static boolean k_z_a;
    private static MIDlet k_mIDlet_a;
    private static int k_i_b = 1000 / DeviceConfig.targetFramesPerSecond;
    private long k_j_a;
    private static int k_i_fd = -1;
    private static Image k_image_a = null;
    private static Graphics k_graphics_d = null;
    private static boolean k_z_ak = true;
    static int k_i_fe;
    private static long k_j_b;
    static int k_i_ff;
    static int k_i_fg;
    static GameEngine k_on_a;
    static byte[] k_ab_s;
    private static byte[] k_ab_t;
    private static int k_i_fh;
    private static int k_i_fi;
    private static int k_i_fj;
    private static int k_i_fk;
    private static int k_i_fl;
    private static int k_i_fm;
    private static int k_i_fn = -9999;
    private static int k_i_fo;
    private static Hashtable k_hashtable_a;
    private static Hashtable k_hashtable_b;
    static final int FIXED_ONE;
    static final int FIXED_HALF = (FIXED_ONE = 1 << DeviceConfig.fixedPointShift) >> 1;
    private static Random random;
//#elif DEV_KE970
    private static int canvasWidth = DeviceConfig.screenWidth;
    private static int canvasHeight = DeviceConfig.screenHeight;
    private static Display display;
    private static boolean isFrameInProgress;
    private static MIDlet midlet;
    private static int frameIntervalMs = 1000 / DeviceConfig.targetFramesPerSecond;
    private long lastLoopTimeMs;
    private static int maybeLoopDelayMs = -1;
    private static Image backBuffer = null;
    private static Graphics backBufferGraphics = null;
    private static boolean isBackBufferEnabled = true;
    static int frameDeltaMs;
    private static long u_j_c;
    static int u_i_c;
    static int u_i_d2;
    static GameEngine u_om_a;
    static byte[] u_ab_f;
    private static byte[] u_ab_a;
    private static int u_i_h;
    private static int u_i_i;
    private static int u_i_j;
    private static int u_i_k;
    private static int u_i_l;
    private static int u_i_m;
    private static int u_i_n = -9999;
    private static int u_i_o;
    private static Hashtable u_hashtable_a;
    private static Hashtable u_hashtable_b;
    static final int FIXED_ONE;
    static final int FIXED_HALF = (FIXED_ONE = 1 << DeviceConfig.fixedPointShift) >> 1;
    private static Random random;
//#elif DEV_KS360
    private static int canvasWidth = DeviceConfig.screenWidth;
    private static int canvasHeight = DeviceConfig.screenHeight;
    private static Display display;
    private static boolean isFrameInProgress;
    private static MIDlet midlet;
    private static int frameIntervalMs = 1000 / DeviceConfig.targetFramesPerSecond;
    private long lastLoopTimeMs;
    private static int maybeLoopDelayMs = -1;
    private static Image backBuffer = null;
    private static Graphics backBufferGraphics = null;
    private static boolean isBackBufferEnabled = true;
    static int frameDeltaMs;
    private static long u_j_c;
    static int u_i_c2;
    static int u_i_aH;
    static GameEngine u_om_a;
    static byte[] u_ab_f;
    private static byte[] u_ab_a;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h;
    private static int u_i_i;
    private static int u_i_j;
    private static int u_i_k;
    private static int u_i_l = -9999;
    private static int u_i_m;
    private static Hashtable u_hashtable_a;
    private static Hashtable u_hashtable_b;
    static final int FIXED_ONE;
    static final int FIXED_HALF = (FIXED_ONE = 1 << DeviceConfig.fixedPointShift) >> 1;
    private static Random random;
//#elif DEV_S8000
    private static int k_i_fb = DeviceConfig.screenWidth;
    private static int k_i_fc = DeviceConfig.screenHeight;
    private static Display k_display_a;
    private static boolean k_z_a;
    private static MIDlet k_mIDlet_a;
    private static int k_i_b = 1000 / DeviceConfig.targetFramesPerSecond;
    private long k_j_a;
    private static int k_i_fd = -1;
    private static Image k_image_a = null;
    private static Graphics k_graphics_d = null;
    private static boolean k_z_ak = true;
    static int k_i_fe;
    private static long u_j_d;
    static int u_i_c2;
    static int u_i_d2;
    static GameEngine u_oo_a;
    static byte[] u_ab_f;
    private static byte[] u_ab_a;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h;
    private static int u_i_i;
    private static int u_i_j;
    private static int u_i_k;
    private static int u_i_l = -9999;
    private static int u_i_m;
    private static Hashtable u_hashtable_a;
    private static Hashtable u_hashtable_b;
    static final int FIXED_ONE;
    static final int FIXED_HALF = (FIXED_ONE = 1 << DeviceConfig.fixedPointShift) >> 1;
    private static Random random;
//#elif DEV_F480
    private static int k_i_fb = DeviceConfig.screenWidth;
    private static int k_i_fc = DeviceConfig.screenHeight;
    private static Display k_display_a;
    private static boolean k_z_a;
    private static MIDlet k_mIDlet_a;
    private static int k_i_b = 1000 / DeviceConfig.targetFramesPerSecond;
    private long k_j_a;
    private static int k_i_fd = -1;
    private static Image k_image_a = null;
    private static Graphics k_graphics_d = null;
    private static boolean k_z_ak = true;
    static int k_i_fe;
    private static long u_j_d;
    static int u_i_c2;
    static int u_i_d2;
    static GameEngine u_om_a;
    static byte[] u_ab_f;
    private static byte[] u_ab_a;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h;
    private static int u_i_i;
    private static int u_i_j;
    private static int u_i_k;
    private static int u_i_l = -9999;
    private static int u_i_m;
    private static Hashtable u_hashtable_a;
    private static Hashtable u_hashtable_b;
    static final int FIXED_ONE;
    static final int FIXED_HALF = (FIXED_ONE = 1 << DeviceConfig.fixedPointShift) >> 1;
    private static Random random;
//#elif DEV_Z140V || DEV_ZV10
    private static int canvasWidth = DeviceConfig.screenWidth;
    private static int canvasHeight = DeviceConfig.screenHeight;
    private static Display display;
    private static boolean isFrameInProgress;
    private static MIDlet midlet;
    private static int frameIntervalMs = 1000 / DeviceConfig.targetFramesPerSecond;
    private long lastLoopTimeMs;
    private static int maybeLoopDelayMs = -1;
    private static Image backBuffer = null;
    private static Graphics backBufferGraphics = null;
    private static boolean isBackBufferEnabled = true;
    static int frameDeltaMs;
    private static long u_j_d;
    static int u_i_c2;
    static int u_i_d2;
    static GameEngine u_ou_a;
    static byte[] u_ab_f;
    private static byte[] u_ab_a;
    private static int u_i_e;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h;
    private static int u_i_i;
    private static int u_i_j;
    private static int u_i_k = -9999;
    private static int u_i_l;
    private static Hashtable u_hashtable_a;
    private static Hashtable u_hashtable_b;
    static final int FIXED_ONE;
    static final int FIXED_HALF = (FIXED_ONE = 1 << DeviceConfig.fixedPointShift) >> 1;
    private static Random random;
//#elif DEV_C702
    static int canvasWidth = DeviceConfig.screenWidth;
    static int canvasHeight = DeviceConfig.screenHeight;
    private static Display display;
    private static boolean isFrameInProgress;
    private static MIDlet midlet;
    private static int frameIntervalMs = 1000 / DeviceConfig.targetFramesPerSecond;
    private long lastLoopTimeMs;
    private static int maybeLoopDelayMs = -1;
    private static Image backBuffer = null;
    private static Graphics backBufferGraphics = null;
    private static boolean isBackBufferEnabled = true;
    static int frameDeltaMs;
    private static long u_j_c;
    static int u_i_c;
    static int u_i_d2;
    static GameEngine u_ol_a;
    static byte[] u_ab_f;
    private static byte[] u_ab_a;
    private static int u_i_h;
    private static int u_i_i;
    private static int u_i_j;
    private static int u_i_k;
    private static int u_i_l;
    private static int u_i_m;
    private static int u_i_n = -9999;
    private static int u_i_o;
    private static Hashtable u_hashtable_a;
    private static Hashtable u_hashtable_b;
    static final int FIXED_ONE;
    static final int FIXED_HALF = (FIXED_ONE = 1 << DeviceConfig.fixedPointShift) >> 1;
    private static Random random;
//#elif CFG_screenHeight_360
    private static int k_i_fb = DeviceConfig.screenWidth;
    private static int k_i_fc = DeviceConfig.screenHeight;
    static Display k_display_a;
    private static boolean k_z_a;
    private static MIDlet k_mIDlet_a;
    private static int k_i_b = 1000 / DeviceConfig.targetFramesPerSecond;
    private long k_j_a;
    private static int k_i_fd = -1;
    private static Image k_image_a = null;
    private static Graphics k_graphics_d = null;
    private static boolean k_z_ak = true;
    static int k_i_fe;
    private static long k_j_b;
    static int k_i_ff;
    static int k_i_fg;
    static GameEngine u_om_a;
    static byte[] u_ab_f;
    private static byte[] u_ab_a;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h;
    private static int u_i_i;
    private static int u_i_j;
    private static int u_i_k;
    private static int u_i_l = -9999;
    private static int u_i_m;
    private static Hashtable u_hashtable_a;
    private static Hashtable u_hashtable_b;
    static final int FIXED_ONE;
    static final int FIXED_HALF = (FIXED_ONE = 1 << DeviceConfig.fixedPointShift) >> 1;
    private static Random random;
//#elif DEV_X1
    private static int k_i_fb = DeviceConfig.screenWidth;
    private static int k_i_fc = DeviceConfig.screenHeight;
    private static Display k_display_a;
    private static boolean k_z_a;
    private static MIDlet k_mIDlet_a;
    private static int k_i_b = 1000 / DeviceConfig.targetFramesPerSecond;
    private long k_j_a;
    private static int k_i_fd = -1;
    private static Image k_image_a = null;
    private static Graphics k_graphics_d = null;
    private static boolean k_z_ak = true;
    static int k_i_fe;
    private static long k_j_b;
    static int k_i_ff;
    static int k_i_fg;
    static GameEngine u_oo_a;
    static byte[] u_ab_f;
    private static byte[] u_ab_a;
    private static int u_i_f;
    private static int u_i_g;
    private static int u_i_h;
    private static int u_i_i;
    private static int u_i_j;
    private static int u_i_k;
    private static int u_i_l = -9999;
    private static int u_i_m;
    private static Hashtable u_hashtable_a;
    private static Hashtable u_hashtable_b;
    static final int FIXED_ONE;
    static final int FIXED_HALF = (FIXED_ONE = 1 << DeviceConfig.fixedPointShift) >> 1;
    private static Random random;
//#else
    static int canvasWidth = DeviceConfig.screenWidth;
    static int canvasHeight = DeviceConfig.screenHeight;
    static Display display;
    private static boolean isFrameInProgress;
    static MIDlet midlet;
    private static int frameIntervalMs = 1000 / DeviceConfig.targetFramesPerSecond;
    private long lastLoopTimeMs;
    static int maybeLoopDelayMs = -1;
    private static Image backBuffer = null;
    private static Graphics backBufferGraphics = null;
    static boolean isBackBufferEnabled = true;
    static int frameDeltaMs;
    private static long previousFrameTimeMs;
    static int totalElapsedMs;
    static int frameCounter;
    static GameEngine instance;
    static byte[] frameKeyStates;
    static byte[] liveKeyStates;
    static int justPressedMask;
    static int justReleasedMask;
    static int heldKeyMask;
    static int heldMask;
    static int pressedSinceFrameMask;
    static int releasedSinceFrameMask;
    static int currentKeyCode = -9999;
    static int maybeKeyBlockTimeMs;
    private static Hashtable keyCodeToLogicalKey;
    private static Hashtable navKeyToLogicalKey;
    static final int FIXED_ONE = 1 << DeviceConfig.fixedPointShift;
    static final int FIXED_HALF = FIXED_ONE >> 1;
    static Random random;
//#endif
    static int intersectionX;
    static int intersectionY;
    private static int[] cosTable;
    private static int[] atanTable;
    static final int ANGLE_FULL_CIRCLE = 1 << DeviceConfig.angleShift;
    static final int ANGLE_90 = 90 * ANGLE_FULL_CIRCLE / 360;
    static final int ANGLE_180 = 180 * ANGLE_FULL_CIRCLE / 360;
    static final int ANGLE_270 = 270 * ANGLE_FULL_CIRCLE / 360;
//#if CFG_skipNotifyDestroyedOnExit
    private static int ANGLE_360 = 360 * ANGLE_FULL_CIRCLE / 360;
//#else
    static final int ANGLE_360 = 360 * ANGLE_FULL_CIRCLE / 360;
//#endif
    static final int FIXED_PI = 1686629713 >> 29 - DeviceConfig.fixedPointShift;
    static final int maybeAngleUnitsPerDegree = fixedDivide(1 << DeviceConfig.angleShift, 360);
//#if DEV_S40V3A
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_l;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_m;
    static int u_i_aR;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static long u_j_d;
    private static int u_i_n = 0;
    private static int u_i_o;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_c;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_p;
    private static int[] u_ai_e;
    private static boolean u_z_d = false;
    static final boolean u_z_j = false;
    private static boolean u_z_e = false;
    static int u_i_aS = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_k;
    static int u_i_aT;
    static int u_i_aU;
    private static Image u_image_b = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_q = 0;
    private static int u_i_r = 0;
//#elif DEV_S40V51MB || DEV_S40V5600KB
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_m;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_n;
    static int u_i_aU;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static long u_j_d;
    private static int u_i_o = 0;
    private static int u_i_p;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_c;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_q;
    private static int[] u_ai_e;
    private static boolean u_z_d = false;
    static final boolean u_z_j = false;
    private static boolean u_z_e = false;
    static int u_i_aV = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_k;
    static int u_i_aW;
    static int u_i_aX;
    private static Image u_image_b = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_r = 0;
    private static int u_i_s = 0;
//#elif DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_o;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_p;
    static int u_i_aS;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static long u_j_d;
    private static int u_i_q = 0;
    private static int u_i_r;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_c;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_s;
    private static int[] u_ai_e;
    private static Image u_image_b;
    private static boolean u_z_d = false;
    static final boolean u_z_j = false;
    private static boolean u_z_e = false;
    static int u_i_aT = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_k;
    static int u_i_aU;
    static int u_i_aV;
    private static Image u_image_c = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_t = 0;
    private static int u_i_u = 0;
//#elif DEV_GS290 || DEV_KP500
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_o;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_p;
    static int u_i_aU;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static long u_j_d;
    private static int u_i_q = 0;
    private static int u_i_r;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_c;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_s;
    private static int[] u_ai_e;
    private static Image u_image_b;
    private static boolean u_z_d = false;
    static final boolean u_z_j = false;
    private static boolean u_z_e = false;
    static int u_i_aV = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_k;
    static int u_i_aW;
    static int u_i_aX;
    private static Image u_image_c = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_t = 0;
    private static int u_i_u = 0;
//#elif DEV_KE970
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_q;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_r;
    static int u_i_aS;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static long u_j_d;
    private static int u_i_s = 0;
    private static int u_i_t;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_c;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_u;
    private static int[] u_ai_e;
    private static Image u_image_b;
    private static boolean u_z_d = false;
    static final boolean u_z_j = false;
    private static boolean u_z_e = false;
    static int u_i_aT = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_k;
    static int u_i_aU;
    static int u_i_aV;
    private static Image u_image_c = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_v = 0;
    private static int u_i_w = 0;
//#elif DEV_KM900
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_o;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_p;
    static int u_i_aT;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static long u_j_e;
    private static int u_i_q = 0;
    private static int u_i_r;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_c;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_s;
    private static int[] u_ai_e;
    private static Image u_image_b;
    private static boolean u_z_d = false;
    static final boolean u_z_j = false;
    private static boolean u_z_e = false;
    static int u_i_aU = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_k;
    static int u_i_aV;
    static int u_i_aW;
    private static Image u_image_c = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_t = 0;
    private static int u_i_u = 0;
//#elif DEV_V8
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_l;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_m;
    static int u_i_aR;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static byte[] u_ab_c;
    private static int u_i_n;
    private static long u_j_d;
    private static long u_j_e;
    private static byte[] u_ab_d;
    private static int u_i_o;
    private static short[] u_as_b;
    private static long u_j_f;
    private static int u_i_p = 0;
    private static int u_i_q;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_e;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_r;
    private static int[] u_ai_e;
    private static boolean u_z_d = false;
    static final boolean u_z_j = false;
    private static boolean u_z_e = false;
    static int u_i_aS = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_k;
    static int u_i_aT;
    static int u_i_aU;
    private static Image u_image_b = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_s = 0;
    private static int u_i_t = 0;
//#elif DEV_GTM8800
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_o;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_p;
    static int u_i_aU;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static long u_j_e;
    private static int u_i_q = 0;
    private static int u_i_r;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_c;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_s;
    private static int[] u_ai_e;
    private static Image u_image_b;
    private static boolean u_z_d = false;
    static final boolean u_z_j = false;
    private static boolean u_z_e = false;
    static int u_i_aV = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_k;
    static int u_i_aW;
    static int u_i_aX;
    private static Image u_image_c = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_t = 0;
    private static int u_i_u = 0;
//#elif DEV_SGHI900
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_o;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_p;
    static int u_i_aS;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static long u_j_e;
    private static int u_i_q = 0;
    private static int u_i_r;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_c;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_s;
    private static int[] u_ai_e;
    private static Image u_image_b;
    private static boolean u_z_d = false;
    static final boolean u_z_j = false;
    private static boolean u_z_e = false;
    static int u_i_aT = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_k;
    static int u_i_aU;
    static int u_i_aV;
    private static Image u_image_c = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_t = 0;
    private static int u_i_u = 0;
//#elif DEV_S8000
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_o;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_p;
    static int u_i_j2;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static long u_j_e;
    private static int u_i_q = 0;
    private static int u_i_r;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_c;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_s;
    private static int[] u_ai_e;
    private static Image u_image_b;
    private static boolean u_z_d = false;
    static final boolean u_z_j = false;
    private static boolean u_z_e = false;
    static int u_i_aW = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_k;
    static int u_i_aX;
    static int u_i_aY;
    private static Image u_image_c = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_t = 0;
    private static int u_i_u = 0;
//#elif DEV_F480
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_o;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_p;
    static int u_i_aV;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static long u_j_e;
    private static int u_i_q = 0;
    private static int u_i_r;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_c;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_s;
    private static int[] u_ai_e;
    private static Image u_image_b;
    private static boolean u_z_d = false;
    static final boolean u_z_j = false;
    private static boolean u_z_e = false;
    static int u_i_aW = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_k;
    static int u_i_aX;
    static int u_i_aY;
    private static Image u_image_c = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_t = 0;
    private static int u_i_u = 0;
//#elif DEV_Z140V || DEV_ZV10
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_n;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_o;
    static int u_i_l2;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static long u_j_e;
    private static int u_i_p = 0;
    private static int u_i_q;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_c;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_r;
    private static int[] u_ai_e;
    private static boolean u_z_d = false;
    static final boolean u_z_i = false;
    private static boolean u_z_e = false;
    static int u_i_m2 = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_j;
    static int u_i_aU;
    static int u_i_n2;
    private static Image u_image_b = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_s = 0;
    private static int u_i_t = 0;
//#elif DEV_C702
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_q;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_r;
    static int u_i_aS;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static long u_j_d;
    private static int u_i_s = 0;
    private static int u_i_t;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_c;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_u;
    private static int[] u_ai_e;
    private static boolean u_z_d = false;
    static final boolean u_z_j = false;
    private static boolean u_z_e = false;
    static int u_i_aT = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_k;
    static int u_i_aU;
    static int u_i_aV;
    private static Image u_image_b = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_v = 0;
    private static int u_i_w = 0;
//#elif DEV_X1
    private static int[][] u_aai_a = new int[2][2];
    private static String u_str_b;
    private static InputStream u_inputStream_a;
    private static int u_i_o;
    private static short u_s_a;
    private static int[] u_ai_c;
    private static short u_s_b;
    private static short[] u_as_a;
    private static int u_i_p;
    static int u_i_j2;
    private static boolean u_z_c;
    private static byte[] u_ab_b;
    private static byte[][] u_aab_a;
    private static long u_j_e;
    private static int u_i_q = 0;
    private static int u_i_r;
    static String u_str_a = "UTF-8";
    private static byte[] u_ab_c;
    private static int[] u_ai_d;
    private static String[] u_astr_a;
    private static RecordStore u_recordStore_a;
    private static int u_i_s;
    private static int[] u_ai_e;
    private static Image u_image_b;
    private static boolean u_z_d = false;
    static final boolean u_z_j = false;
    private static boolean u_z_e = false;
    static int u_i_k2 = 0;
    static int[][] u_aai_b = null;
    static boolean u_z_k;
    static int u_i_aU;
    static int u_i_aV;
    private static Image u_image_c = null;
    private static Graphics u_graphics_d = null;
    private static int u_i_t = 0;
    private static int u_i_u = 0;
//#else
    static int[][] clippedLinePoints = new int[2][2];
    private static String currentPackName;
    private static InputStream packStream;
    private static int packStreamPosition;
    private static short packEntryCount;
    private static int[] partEntryOffsets;
    private static short packPartCount;
    private static short[] packPartFirstEntry;
    private static int currentPackPart;
    static int entryTypeId;
    private static boolean isEntryCompressed;
    private static byte[] skipBuffer;
    static byte[][] mimeTypeTable;
    private static byte[][] resourceCache;
    private static Hashtable resourceIdByName;
    private static Hashtable resourceSizeByName;
    static byte[] lzmaInput;
    static int lzmaInputLength;
    static long lzmaRange;
    static long lzmaCode;
    static byte[] decompressedEntry;
    static int lzmaInputPos;
    private static short[] lzmaProbabilities;
    private static long vibrationBlockedUntilMs;
    private static int typedReadByteCount = 0;
    static int stringCount;
    static String textEncoding = "UTF-8";
    private static byte[] stringData;
    private static int[] stringOffsets;
    private static String[] stringCache;
    private static int[] tableSlotByEntry;
    private static byte[][] tableData;
    static int[] tableStringCount;
    private static int[][] tableOffsets;
    private static String[][] tableStringCache;
    private static RecordStore currentRecordStore;
    private static byte[] rmsPackData;
    private static String rmsAuthorizationMode;
    private static String rmsSuiteName;
    private static int translucentFillColor;
    private static int[] fillBuffer;
    private static Image fillImage;
    static final boolean hasScreenCaptureEffects = DeviceConfig.hasImageEffects
        && (
            DeviceConfig.hasScreenEffect0
                || DeviceConfig.hasScreenEffect1
                || DeviceConfig.hasScreenEffect2
                || DeviceConfig.hasScreenEffect3
                || DeviceConfig.hasScreenEffect4
                || DeviceConfig.hasScreenEffect9
                || DeviceConfig.hasBlendEffect5
                || DeviceConfig.hasBlendEffect6
        );
    static final boolean hasPixelEffects = DeviceConfig.hasBlendEffect5
        || DeviceConfig.hasBlendEffect6
        || DeviceConfig.hasGrayscaleEffect
        || DeviceConfig.hasHighlightBandEffect
        || DeviceConfig.hasConstantAlphaEffect
        || DeviceConfig.hasScaleAlphaEffect;
    static boolean maybeIsEffectFrameActive = false;
    static int enabledEffectMask = 0;
    static int[][] effectParams = (int[][])null;
    static boolean resultHasAlpha;
    static int resultWidth;
    static int resultHeight;
    static Image effectFrameImage = null;
    static Graphics effectFrameGraphics = null;
    static int pendingEffectMask = 0;
    static int maybeEffectFrameCounter = 0;
//#endif

//#if CFG_useCallSerially
    abstract void um_f_305();
//#elif DEV_S40V6C300
    abstract void um_f_307();
//#elif DEV_GS290 || DEV_KP500
    abstract void um_f_323();
//#elif DEV_KE970
    abstract void um_f_301();
//#elif DEV_KM900
    abstract void um_f_326();
//#elif DEV_KS360
    abstract void um_f_302();
//#elif DEV_V8
    abstract void um_f_299();
//#elif DEV_GTM8800
    abstract void um_f_327();
//#elif DEV_SGHI900
    abstract void um_f_322();
//#elif DEV_S8000
    abstract void um_f_328();
//#elif DEV_F480
    abstract void um_f_325();
//#elif DEV_Z140V || DEV_ZV10
    abstract void um_f_308();
//#elif DEV_C702
    abstract void um_f_303();
//#elif CFG_screenHeight_360
    abstract void um_f_324();
//#elif DEV_X1
    abstract void um_e_317();
//#else
    abstract void updateAndRender() throws Exception;
//#endif

    public GameEngine(Object var0, Object var1) {
//#if DEV_S40V3A || DEV_V8
        u_ok_a = this;
        u_i_a2 = -1;
        isFrameInProgress = true;
        midlet = (MIDlet)var0;
        display = (Display)var1;
//#elif DEV_C702 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
        u_ol_a = this;
        u_i_a = -1;
        isFrameInProgress = true;
        midlet = (MIDlet)var0;
        display = (Display)var1;
//#elif DEV_KU990
        k_on_a = this;
        loopState = -1;
        isFrameInProgress = true;
        midlet = (MIDlet)var0;
        display = (Display)var1;
//#elif DEV_GS290 || DEV_KP500
        k_on_a = this;
        u_i_a = -1;
        k_z_a = true;
        k_mIDlet_a = (MIDlet)var0;
        k_display_a = (Display)var1;
//#elif CFG_screenHeight_304
        u_om_a = this;
        u_i_a = -1;
        isFrameInProgress = true;
        midlet = (MIDlet)var0;
        display = (Display)var1;
//#elif DEV_GTM8800 || DEV_KM900 || DEV_SGHI900
        k_on_a = this;
        loopState = -1;
        k_z_a = true;
        k_mIDlet_a = (MIDlet)var0;
        k_display_a = (Display)var1;
//#elif CFG_screenHeight_480
        u_oo_a = this;
        loopState = -1;
        k_z_a = true;
        k_mIDlet_a = (MIDlet)var0;
        k_display_a = (Display)var1;
//#elif DEV_F480
        u_om_a = this;
        loopState = -1;
        k_z_a = true;
        k_mIDlet_a = (MIDlet)var0;
        k_display_a = (Display)var1;
//#elif DEV_Z140V || DEV_ZV10
        u_ou_a = this;
        loopState = -1;
        isFrameInProgress = true;
        midlet = (MIDlet)var0;
        display = (Display)var1;
//#elif CFG_screenHeight_360
        u_om_a = this;
        u_i_a = -1;
        k_z_a = true;
        k_mIDlet_a = (MIDlet)var0;
        k_display_a = (Display)var1;
//#else
        instance = this;
        loopState = -1;
        isFrameInProgress = true;
        midlet = (MIDlet)var0;
        display = (Display)var1;
//#endif
        this.showOnDisplay();
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
        u_hashtable_b = new Hashtable();
        (u_hashtable_a = new Hashtable()).put(new Integer(48), new Integer(6));
        u_hashtable_a.put(new Integer(49), new Integer(7));
        u_hashtable_a.put(new Integer(50), new Integer(1));
        u_hashtable_a.put(new Integer(51), new Integer(9));
        u_hashtable_a.put(new Integer(52), new Integer(3));
        u_hashtable_a.put(new Integer(53), new Integer(5));
        u_hashtable_a.put(new Integer(54), new Integer(4));
        u_hashtable_a.put(new Integer(55), new Integer(13));
        u_hashtable_a.put(new Integer(56), new Integer(2));
        u_hashtable_a.put(new Integer(57), new Integer(15));
        u_hashtable_a.put(new Integer(35), new Integer(17));
        u_hashtable_a.put(new Integer(42), new Integer(16));
        if (DeviceConfig.mapSoftKeysInStandardOrder) {
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(18));
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(19));
        } else {
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(19));
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(18));
        }

        u_hashtable_b.put(new Integer(DeviceConfig.keyFire), new Integer(5));
        u_hashtable_b.put(new Integer(DeviceConfig.keyUp), new Integer(1));
        u_hashtable_b.put(new Integer(DeviceConfig.keyDown), new Integer(2));
        u_hashtable_b.put(new Integer(DeviceConfig.keyLeft), new Integer(3));
        u_hashtable_b.put(new Integer(DeviceConfig.keyRight), new Integer(4));
        u_j_c = System.currentTimeMillis();
        this.lastLoopTimeMs = u_j_c;
//#elif DEV_GS290
        k_hashtable_b = new Hashtable();
        (k_hashtable_a = new Hashtable()).put(new Integer(48), new Integer(6));
        k_hashtable_a.put(new Integer(49), new Integer(7));
        k_hashtable_a.put(new Integer(50), new Integer(1));
        k_hashtable_a.put(new Integer(51), new Integer(9));
        k_hashtable_a.put(new Integer(52), new Integer(3));
        k_hashtable_a.put(new Integer(53), new Integer(5));
        k_hashtable_a.put(new Integer(54), new Integer(4));
        k_hashtable_a.put(new Integer(55), new Integer(13));
        k_hashtable_a.put(new Integer(56), new Integer(2));
        k_hashtable_a.put(new Integer(57), new Integer(15));
        k_hashtable_a.put(new Integer(35), new Integer(17));
        k_hashtable_a.put(new Integer(42), new Integer(16));
        k_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(19));
        k_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(18));
        k_hashtable_b.put(new Integer(DeviceConfig.keyFire), new Integer(5));
        k_hashtable_b.put(new Integer(DeviceConfig.keyUp), new Integer(1));
        k_hashtable_b.put(new Integer(DeviceConfig.keyDown), new Integer(2));
        k_hashtable_b.put(new Integer(DeviceConfig.keyLeft), new Integer(3));
        k_hashtable_b.put(new Integer(DeviceConfig.keyRight), new Integer(4));
        k_j_b = System.currentTimeMillis();
        this.k_j_a = k_j_b;
//#elif DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
        k_hashtable_b = new Hashtable();
        (k_hashtable_a = new Hashtable()).put(new Integer(48), new Integer(6));
        k_hashtable_a.put(new Integer(49), new Integer(7));
        k_hashtable_a.put(new Integer(50), new Integer(1));
        k_hashtable_a.put(new Integer(51), new Integer(9));
        k_hashtable_a.put(new Integer(52), new Integer(3));
        k_hashtable_a.put(new Integer(53), new Integer(5));
        k_hashtable_a.put(new Integer(54), new Integer(4));
        k_hashtable_a.put(new Integer(55), new Integer(13));
        k_hashtable_a.put(new Integer(56), new Integer(2));
        k_hashtable_a.put(new Integer(57), new Integer(15));
        k_hashtable_a.put(new Integer(35), new Integer(17));
        k_hashtable_a.put(new Integer(42), new Integer(16));
        if (DeviceConfig.mapSoftKeysInStandardOrder) {
            k_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(18));
            k_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(19));
        } else {
            k_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(19));
            k_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(18));
        }

        k_hashtable_b.put(new Integer(DeviceConfig.keyFire), new Integer(5));
        k_hashtable_b.put(new Integer(DeviceConfig.keyUp), new Integer(1));
        k_hashtable_b.put(new Integer(DeviceConfig.keyDown), new Integer(2));
        k_hashtable_b.put(new Integer(DeviceConfig.keyLeft), new Integer(3));
        k_hashtable_b.put(new Integer(DeviceConfig.keyRight), new Integer(4));
        k_j_b = System.currentTimeMillis();
        this.k_j_a = k_j_b;
//#elif DEV_V8
        u_hashtable_b = new Hashtable();
        (u_hashtable_a = new Hashtable()).put(new Integer(48), new Integer(6));
        u_hashtable_a.put(new Integer(49), new Integer(7));
        u_hashtable_a.put(new Integer(50), new Integer(1));
        u_hashtable_a.put(new Integer(51), new Integer(9));
        u_hashtable_a.put(new Integer(52), new Integer(3));
        u_hashtable_a.put(new Integer(53), new Integer(5));
        u_hashtable_a.put(new Integer(54), new Integer(4));
        u_hashtable_a.put(new Integer(55), new Integer(13));
        u_hashtable_a.put(new Integer(56), new Integer(2));
        u_hashtable_a.put(new Integer(57), new Integer(15));
        u_hashtable_a.put(new Integer(35), new Integer(17));
        u_hashtable_a.put(new Integer(42), new Integer(16));
        u_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(19));
        u_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(18));
        u_hashtable_b.put(new Integer(DeviceConfig.keyFire), new Integer(5));
        u_hashtable_b.put(new Integer(DeviceConfig.keyUp), new Integer(1));
        u_hashtable_b.put(new Integer(DeviceConfig.keyDown), new Integer(2));
        u_hashtable_b.put(new Integer(DeviceConfig.keyLeft), new Integer(3));
        u_hashtable_b.put(new Integer(DeviceConfig.keyRight), new Integer(4));
        u_j_c = System.currentTimeMillis();
        this.lastLoopTimeMs = u_j_c;
//#elif DEV_F480 || DEV_S8000
        u_hashtable_b = new Hashtable();
        (u_hashtable_a = new Hashtable()).put(new Integer(48), new Integer(6));
        u_hashtable_a.put(new Integer(49), new Integer(7));
        u_hashtable_a.put(new Integer(50), new Integer(1));
        u_hashtable_a.put(new Integer(51), new Integer(9));
        u_hashtable_a.put(new Integer(52), new Integer(3));
        u_hashtable_a.put(new Integer(53), new Integer(5));
        u_hashtable_a.put(new Integer(54), new Integer(4));
        u_hashtable_a.put(new Integer(55), new Integer(13));
        u_hashtable_a.put(new Integer(56), new Integer(2));
        u_hashtable_a.put(new Integer(57), new Integer(15));
        u_hashtable_a.put(new Integer(35), new Integer(17));
        u_hashtable_a.put(new Integer(42), new Integer(16));
        if (DeviceConfig.mapSoftKeysInStandardOrder) {
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(18));
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(19));
        } else {
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(19));
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(18));
        }

        u_hashtable_b.put(new Integer(DeviceConfig.keyFire), new Integer(5));
        u_hashtable_b.put(new Integer(DeviceConfig.keyUp), new Integer(1));
        u_hashtable_b.put(new Integer(DeviceConfig.keyDown), new Integer(2));
        u_hashtable_b.put(new Integer(DeviceConfig.keyLeft), new Integer(3));
        u_hashtable_b.put(new Integer(DeviceConfig.keyRight), new Integer(4));
        u_j_d = System.currentTimeMillis();
        this.k_j_a = u_j_d;
//#elif DEV_Z140V || DEV_ZV10
        u_hashtable_b = new Hashtable();
        (u_hashtable_a = new Hashtable()).put(new Integer(48), new Integer(6));
        u_hashtable_a.put(new Integer(49), new Integer(7));
        u_hashtable_a.put(new Integer(50), new Integer(1));
        u_hashtable_a.put(new Integer(51), new Integer(9));
        u_hashtable_a.put(new Integer(52), new Integer(3));
        u_hashtable_a.put(new Integer(53), new Integer(5));
        u_hashtable_a.put(new Integer(54), new Integer(4));
        u_hashtable_a.put(new Integer(55), new Integer(13));
        u_hashtable_a.put(new Integer(56), new Integer(2));
        u_hashtable_a.put(new Integer(57), new Integer(15));
        u_hashtable_a.put(new Integer(35), new Integer(17));
        u_hashtable_a.put(new Integer(42), new Integer(16));
        if (DeviceConfig.mapSoftKeysInStandardOrder) {
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(18));
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(19));
        } else {
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(19));
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(18));
        }

        u_hashtable_b.put(new Integer(DeviceConfig.keyFire), new Integer(5));
        u_hashtable_b.put(new Integer(DeviceConfig.keyUp), new Integer(1));
        u_hashtable_b.put(new Integer(DeviceConfig.keyDown), new Integer(2));
        u_hashtable_b.put(new Integer(DeviceConfig.keyLeft), new Integer(3));
        u_hashtable_b.put(new Integer(DeviceConfig.keyRight), new Integer(4));
        u_j_d = System.currentTimeMillis();
        this.lastLoopTimeMs = u_j_d;
//#elif DEV_KURARA || DEV_P100 || DEV_X1
        u_hashtable_b = new Hashtable();
        (u_hashtable_a = new Hashtable()).put(new Integer(48), new Integer(6));
        u_hashtable_a.put(new Integer(49), new Integer(7));
        u_hashtable_a.put(new Integer(50), new Integer(1));
        u_hashtable_a.put(new Integer(51), new Integer(9));
        u_hashtable_a.put(new Integer(52), new Integer(3));
        u_hashtable_a.put(new Integer(53), new Integer(5));
        u_hashtable_a.put(new Integer(54), new Integer(4));
        u_hashtable_a.put(new Integer(55), new Integer(13));
        u_hashtable_a.put(new Integer(56), new Integer(2));
        u_hashtable_a.put(new Integer(57), new Integer(15));
        u_hashtable_a.put(new Integer(35), new Integer(17));
        u_hashtable_a.put(new Integer(42), new Integer(16));
        if (DeviceConfig.mapSoftKeysInStandardOrder) {
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(18));
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(19));
        } else {
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(19));
            u_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(18));
        }

        u_hashtable_b.put(new Integer(DeviceConfig.keyFire), new Integer(5));
        u_hashtable_b.put(new Integer(DeviceConfig.keyUp), new Integer(1));
        u_hashtable_b.put(new Integer(DeviceConfig.keyDown), new Integer(2));
        u_hashtable_b.put(new Integer(DeviceConfig.keyLeft), new Integer(3));
        u_hashtable_b.put(new Integer(DeviceConfig.keyRight), new Integer(4));
        k_j_b = System.currentTimeMillis();
        this.k_j_a = k_j_b;
//#else
        initKeyMaps();
        previousFrameTimeMs = System.currentTimeMillis();
        this.lastLoopTimeMs = previousFrameTimeMs;
//#endif
    }

//#if DEV_S40V3A
    protected final void um_g_313() {
        if (u_i_a2 < 0) {
            canvasWidth = DeviceConfig.screenWidth;
            canvasHeight = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                u_ab_f = new byte[24];
                u_ab_a = new byte[24];
//#elif DEV_S40V51MB
    protected final void um_g_313() {
        if (u_i_a < 0) {
            canvasWidth = DeviceConfig.screenWidth;
            canvasHeight = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                u_ab_g = new byte[24];
                u_ab_a = new byte[24];
//#elif DEV_S40V5600KB
    protected final void um_g_313() {
        if (u_i_a < 0) {
            canvasWidth = DeviceConfig.screenWidth;
            canvasHeight = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                u_ab_f = new byte[24];
                u_ab_a = new byte[24];
//#elif DEV_S40V6C300
    protected final void um_g_315() {
        if (u_i_a < 0) {
            canvasWidth = DeviceConfig.screenWidth;
            canvasHeight = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                u_ab_f = new byte[24];
                u_ab_a = new byte[24];
//#elif DEV_KU990
    protected final void start() {
        if (loopState < 0) {
            canvasWidth = DeviceConfig.screenWidth;
            canvasHeight = DeviceConfig.screenHeight;
            if (DeviceConfig.trackKeyHoldFrames) {
                k_ab_s = new byte[24];
                k_ab_t = new byte[24];
//#elif DEV_GS290 || DEV_KP500
    protected final void um_g_332() {
        if (u_i_a < 0) {
            k_i_fb = DeviceConfig.screenWidth;
            k_i_fc = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                k_ab_s = new byte[24];
                k_ab_t = new byte[24];
//#elif DEV_KE970
    protected final void um_g_309() {
        if (u_i_a < 0) {
            canvasWidth = DeviceConfig.screenWidth;
            canvasHeight = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                u_ab_f = new byte[24];
                u_ab_a = new byte[24];
//#elif DEV_KM900
    protected final void um_g_335() {
        if (loopState < 0) {
            k_i_fb = DeviceConfig.screenWidth;
            k_i_fc = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                k_ab_s = new byte[24];
                k_ab_t = new byte[24];
//#elif DEV_KS360
    protected final void um_g_310() {
        if (u_i_a < 0) {
            canvasWidth = DeviceConfig.screenWidth;
            canvasHeight = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                u_ab_f = new byte[24];
                u_ab_a = new byte[24];
//#elif DEV_V8
    protected final void um_g_307() {
        if (u_i_a2 < 0) {
            canvasWidth = DeviceConfig.screenWidth;
            canvasHeight = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                u_ab_f = new byte[24];
                u_ab_a = new byte[24];
//#elif DEV_GTM8800
    protected final void um_g_336() {
        if (loopState < 0) {
            k_i_fb = DeviceConfig.screenWidth;
            k_i_fc = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                k_ab_s = new byte[24];
                k_ab_t = new byte[24];
//#elif DEV_SGHI900
    protected final void um_g_331() {
        if (loopState < 0) {
            k_i_fb = DeviceConfig.screenWidth;
            k_i_fc = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                k_ab_s = new byte[24];
                k_ab_t = new byte[24];
//#elif DEV_S8000
    protected final void um_g_337() {
        if (loopState < 0) {
            k_i_fb = DeviceConfig.screenWidth;
            k_i_fc = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                u_ab_f = new byte[24];
                u_ab_a = new byte[24];
//#elif DEV_F480
    protected final void um_g_334() {
        if (loopState < 0) {
            k_i_fb = DeviceConfig.screenWidth;
            k_i_fc = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                u_ab_f = new byte[24];
                u_ab_a = new byte[24];
//#elif DEV_Z140V || DEV_ZV10
    protected final void um_g_316() {
        if (loopState < 0) {
            canvasWidth = DeviceConfig.screenWidth;
            canvasHeight = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                u_ab_f = new byte[24];
                u_ab_a = new byte[24];
//#elif DEV_C702
    protected final void um_g_311() {
        if (u_i_a < 0) {
            canvasWidth = DeviceConfig.screenWidth;
            canvasHeight = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                u_ab_f = new byte[24];
                u_ab_a = new byte[24];
//#elif CFG_screenHeight_360
    protected final void um_g_333() {
        if (u_i_a < 0) {
            k_i_fb = DeviceConfig.screenWidth;
            k_i_fc = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                u_ab_f = new byte[24];
                u_ab_a = new byte[24];
//#elif DEV_X1
    protected final void um_f_328() {
        if (loopState < 0) {
            k_i_fb = DeviceConfig.screenWidth;
            k_i_fc = DeviceConfig.screenHeight;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                u_ab_f = new byte[24];
                u_ab_a = new byte[24];
//#else
    protected final void start() {
        if (loopState < 0) {
            canvasWidth = DeviceConfig.screenWidth;
            canvasHeight = DeviceConfig.screenHeight;
            if (DeviceConfig.trackKeyHoldFrames) {
                frameKeyStates = new byte[24];
                liveKeyStates = new byte[24];
//#endif
            }

//#if CFG_skipNotifyDestroyedOnExit
            long var0 = System.currentTimeMillis();
            if (random == null) {
                random = new Random(var0);
            } else {
                random.setSeed(var0);
//#else
            if (DeviceConfig.hasOffscreenBuffer) {
                if (DeviceConfig.squareOffscreenBuffer) {
                    byte var0;
                    backBuffer = Image.createImage(var0 = (byte)(this.getWidth() > this.getHeight() ? this.getWidth() : this.getHeight()), var0);
                } else {
                    backBuffer = Image.createImage(this.getWidth(), this.getHeight());
                }

                backBufferGraphics = backBuffer.getGraphics();
//#endif
            }

//#if DEV_S40V3A
            u_i_a2 = 0;
            if (DeviceConfig.useCallSerially) {
                if (display != null) {
                    display.callSerially(this);
                    return;
                }
            } else {
                new Thread(this).start();
            }
//#elif DEV_S40V51MB || DEV_S40V5600KB
            u_i_a = 0;
            if (DeviceConfig.useCallSerially) {
                if (display != null) {
                    display.callSerially(this);
                    return;
                }
            } else {
                new Thread(this).start();
            }
//#elif DEV_C702 || DEV_GS290 || DEV_KE970 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300
            u_i_a = 0;
            new Thread(this).start();
//#elif DEV_F480 || DEV_GTM8800 || DEV_KM900 || DEV_S8000 || DEV_SGHI900 || DEV_X1 || DEV_Z140V || DEV_ZV10
            loopState = 0;
            new Thread(this).start();
//#elif DEV_V8
            u_i_a2 = 0;
            new Thread(this).start();
//#else
            seedRandom(System.currentTimeMillis());
            loopState = 0;
            if (DeviceConfig.useCallSerially) {
                if (display != null) {
                    display.callSerially(this);
                    return;
                }
            } else {
                new Thread(this).start();
            }
//#endif
        }
    }

//#if DEV_S40V3A
    protected void um_a_65() {
        if (!u_z_h) {
            u_z_h = true;
            SoundManager.um_c_258();
//#elif DEV_S40V51MB || DEV_S40V5600KB
    protected void um_a_64() {
        if (!u_z_h) {
            u_z_h = true;
            SoundManager.um_c_258();
//#elif DEV_S40V6C300
    protected void um_a_65() {
        if (!u_z_h) {
            u_z_h = true;
            SoundManager.um_c_260();
//#elif DEV_KU990
    protected static void releaseResources() {
        if (DeviceConfig.trackKeyHoldFrames) {
            k_ab_s = null;
            k_ab_t = null;
        }

        if (DeviceConfig.hasOffscreenBuffer) {
            backBuffer = null;
            backBufferGraphics = null;
        }

        mimeTypeTable = (byte[][])null;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
//#elif DEV_GS290 || DEV_KP500
    protected void um_a_62() {
        if (!u_z_h) {
            u_z_h = true;
            SoundManager.um_c_275();
//#elif DEV_KE970
    protected void um_a_62() {
        if (!u_z_h) {
            u_z_h = true;
            SoundManager.um_c_254();
//#elif DEV_KM900
    protected void um_a_62() {
        if (!isPaused) {
            isPaused = true;
            SoundManager.um_c_278();
//#elif DEV_KS360
    protected void um_a_61() {
        if (!u_z_h) {
            u_z_h = true;
            SoundManager.um_c_255();
//#elif DEV_V8
    protected void um_a_61() {
        if (!u_z_h) {
            u_z_h = true;
            SoundManager.um_c_252();
//#elif DEV_GTM8800
    protected void um_a_64() {
        if (!isPaused) {
            isPaused = true;
            SoundManager.um_c_280();
//#elif DEV_SGHI900
    protected void um_a_63() {
        if (!isPaused) {
            isPaused = true;
            SoundManager.um_c_274();
//#elif DEV_F480 || DEV_S8000
    protected void um_a_63() {
        if (!isPaused) {
            isPaused = true;
            SoundManager.um_c_277();
//#elif DEV_Z140V || DEV_ZV10
    protected void um_a_65() {
        if (!isPaused) {
            isPaused = true;
            SoundManager.um_b_224();
//#elif DEV_C702
    protected void um_a_63() {
        if (!u_z_h) {
            u_z_h = true;
            SoundManager.um_c_256();
//#elif DEV_KURARA
    protected void um_a_61() {
        if (!u_z_h) {
            u_z_h = true;
            SoundManager.um_b_238();
//#elif DEV_P100
    protected void um_a_63() {
        if (!u_z_h) {
            u_z_h = true;
            SoundManager.um_b_239();
//#elif DEV_X1
    protected void um_a_68() {
        if (!isPaused) {
            isPaused = true;
            SoundManager.um_c_277();
//#else
    protected static void releaseResources() {
        if (DeviceConfig.trackKeyHoldFrames) {
            frameKeyStates = null;
            liveKeyStates = null;
        }

        if (DeviceConfig.hasOffscreenBuffer) {
            backBuffer = null;
            backBufferGraphics = null;
        }

        mimeTypeTable = (byte[][])null;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
//#endif
        }
    }

//#if CFG_useCallSerially
    protected void um_b_222() {
        if (u_z_h) {
//#elif DEV_S40V6C300
    protected void um_b_225() {
        if (u_z_h) {
//#elif DEV_KU990
    protected void km_a_87() {
        if (!isPaused) {
            isPaused = true;
            SoundManager.onGamePaused();
        }
    }

    protected void resume() {
        if (isPaused) {
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
    protected void um_b_238() {
        if (u_z_h) {
//#elif CFG_screenHeight_304
    protected void um_b_219() {
        if (u_z_h) {
//#elif DEV_KM900 || DEV_S8000 || DEV_X1
    protected void um_b_241() {
        if (isPaused) {
//#elif DEV_V8
    protected void um_b_217() {
        if (u_z_h) {
//#elif DEV_GTM8800
    protected void um_b_242() {
        if (isPaused) {
//#elif DEV_SGHI900
    protected void um_b_235() {
        if (isPaused) {
//#elif DEV_F480
    protected void um_b_240() {
        if (isPaused) {
//#elif DEV_Z140V || DEV_ZV10
    protected void um_b_224() {
        if (isPaused) {
//#elif DEV_C702
    protected void um_b_221() {
        if (u_z_h) {
//#elif DEV_P100
    protected void um_b_239() {
        if (u_z_h) {
//#else
    protected void pause() {
        if (!isPaused) {
            isPaused = true;
            SoundManager.onGamePaused();
        }
    }

    protected void resume() {
        if (isPaused) {
//#endif
            long var0;
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8
            u_j_a = var0 = System.currentTimeMillis();
            u_j_c = var0;
            this.lastLoopTimeMs = var0;
            u_z_h = false;
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA || DEV_P100
            u_j_a = var0 = System.currentTimeMillis();
            k_j_b = var0;
            this.k_j_a = var0;
            u_z_h = false;
//#elif DEV_GTM8800 || DEV_KM900 || DEV_SGHI900 || DEV_X1
            frameStartTimeMs = var0 = System.currentTimeMillis();
            k_j_b = var0;
            this.k_j_a = var0;
            isPaused = false;
//#elif DEV_F480 || DEV_S8000
            frameStartTimeMs = var0 = System.currentTimeMillis();
            u_j_d = var0;
            this.k_j_a = var0;
            isPaused = false;
//#elif DEV_Z140V || DEV_ZV10
            frameStartTimeMs = var0 = System.currentTimeMillis();
            u_j_d = var0;
            this.lastLoopTimeMs = var0;
            isPaused = false;
//#else
            frameStartTimeMs = var0 = System.currentTimeMillis();
            previousFrameTimeMs = var0;
            this.lastLoopTimeMs = var0;
            isPaused = false;
//#endif
            this.showOnDisplay();
            hasJustResumed = true;
//#if DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
            if (DeviceConfig.repaintOnResume && !k_z_a) {
//#else
            if (DeviceConfig.repaintOnResume && !isFrameInProgress) {
//#endif
                this.repaint();
            }

//#if CFG_useCallSerially
            um_h_321();
//#elif DEV_S40V6C300
            um_h_323();
//#elif DEV_KU990
            km_l_654();
//#elif DEV_GS290 || DEV_KP500
            um_h_341();
//#elif DEV_KE970
            um_h_317();
//#elif DEV_KM900
            um_h_344();
//#elif DEV_KS360
            um_h_318();
//#elif DEV_V8
            um_h_315();
//#elif DEV_GTM8800
            um_h_345();
//#elif DEV_SGHI900
            um_h_340();
//#elif DEV_S8000
            um_h_346();
//#elif DEV_F480
            um_h_343();
//#elif DEV_Z140V || DEV_ZV10
            um_h_324();
//#elif DEV_C702
            um_h_319();
//#elif CFG_screenHeight_360
            um_h_342();
//#elif DEV_X1
            um_g_337();
//#else
            clearKeyStates();
//#endif
        }
    }

    public void hideNotify() {
//#if DEV_S40V3A || DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
        this.um_a_65();
//#elif DEV_GTM8800 || DEV_S40V51MB || DEV_S40V5600KB
        this.um_a_64();
//#elif DEV_KU990
        this.km_a_87();
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500
        this.um_a_62();
//#elif DEV_KS360 || DEV_KURARA || DEV_V8
        this.um_a_61();
//#elif DEV_C702 || DEV_F480 || DEV_P100 || DEV_S8000 || DEV_SGHI900
        this.um_a_63();
//#elif DEV_X1
        this.um_a_68();
//#else
        this.pause();
//#endif
    }

    public void showNotify() {
//#if CFG_useCallSerially
        this.um_b_222();
//#elif DEV_S40V6C300
        this.um_b_225();
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
        this.um_b_238();
//#elif CFG_screenHeight_304
        this.um_b_219();
//#elif DEV_KM900 || DEV_S8000 || DEV_X1
        this.um_b_241();
//#elif DEV_V8
        this.um_b_217();
//#elif DEV_GTM8800
        this.um_b_242();
//#elif DEV_SGHI900
        this.um_b_235();
//#elif DEV_F480
        this.um_b_240();
//#elif DEV_Z140V || DEV_ZV10
        this.um_b_224();
//#elif DEV_C702
        this.um_b_221();
//#elif DEV_P100
        this.um_b_239();
//#else
        this.resume();
//#endif
    }

    public void sizeChanged(int var0, int var1) {
//#if DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
        k_i_fb = var0;
        k_i_fc = var1;
//#else
        canvasWidth = var0;
        canvasHeight = var1;
//#endif
    }

//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
    private void showOnDisplay() {
        if (display != null && display.getCurrent() != this) {
            display.setCurrent(this);
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
    private void showOnDisplay() {
        if (k_display_a != null && k_display_a.getCurrent() != this) {
            k_display_a.setCurrent(this);
//#else
    protected final void showOnDisplay() {
        if (display != null && display.getCurrent() != this) {
            display.setCurrent(this);
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        this.setFullScreenMode(true);
//#elif DEV_KU990
        if (!DeviceConfig.skipFullScreenMode) {
            this.setFullScreenMode(true);
        }
    }

    protected static void initKeyMaps() {
        resetKeyMaps();
        k_hashtable_a.put(new Integer(48), new Integer(6));
        k_hashtable_a.put(new Integer(49), new Integer(7));
        k_hashtable_a.put(new Integer(50), new Integer(1));
        k_hashtable_a.put(new Integer(51), new Integer(9));
        k_hashtable_a.put(new Integer(52), new Integer(3));
        k_hashtable_a.put(new Integer(53), new Integer(5));
        k_hashtable_a.put(new Integer(54), new Integer(4));
        k_hashtable_a.put(new Integer(55), new Integer(13));
        k_hashtable_a.put(new Integer(56), new Integer(2));
        k_hashtable_a.put(new Integer(57), new Integer(15));
        k_hashtable_a.put(new Integer(35), new Integer(17));
        k_hashtable_a.put(new Integer(42), new Integer(16));
        if (DeviceConfig.mapSoftKeysInStandardOrder) {
            k_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(18));
            k_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(19));
        } else {
            k_hashtable_a.put(new Integer(DeviceConfig.keySoftLeft), new Integer(19));
            k_hashtable_a.put(new Integer(DeviceConfig.keySoftRight), new Integer(18));
        }

        if (DeviceConfig.hasExtraKeys) {
            k_hashtable_a.put(new Integer(DeviceConfig.keyExtra1), new Integer(22));
            k_hashtable_a.put(new Integer(DeviceConfig.keyExtra2), new Integer(23));
        }

        k_hashtable_b.put(new Integer(DeviceConfig.keyFire), new Integer(5));
        k_hashtable_b.put(new Integer(DeviceConfig.keyUp), new Integer(1));
        k_hashtable_b.put(new Integer(DeviceConfig.keyDown), new Integer(2));
        k_hashtable_b.put(new Integer(DeviceConfig.keyLeft), new Integer(3));
        k_hashtable_b.put(new Integer(DeviceConfig.keyRight), new Integer(4));
//#else
        if (!DeviceConfig.skipFullScreenMode) {
            this.setFullScreenMode(true);
        }
    }

    protected static void initKeyMaps() {
        resetKeyMaps();
        keyCodeToLogicalKey.put(new Integer(48), new Integer(6));
        keyCodeToLogicalKey.put(new Integer(49), new Integer(7));
        keyCodeToLogicalKey.put(new Integer(50), new Integer(1));
        keyCodeToLogicalKey.put(new Integer(51), new Integer(9));
        keyCodeToLogicalKey.put(new Integer(52), new Integer(3));
        keyCodeToLogicalKey.put(new Integer(53), new Integer(5));
        keyCodeToLogicalKey.put(new Integer(54), new Integer(4));
        keyCodeToLogicalKey.put(new Integer(55), new Integer(13));
        keyCodeToLogicalKey.put(new Integer(56), new Integer(2));
        keyCodeToLogicalKey.put(new Integer(57), new Integer(15));
        keyCodeToLogicalKey.put(new Integer(35), new Integer(17));
        keyCodeToLogicalKey.put(new Integer(42), new Integer(16));
        if (DeviceConfig.mapSoftKeysInStandardOrder) {
            keyCodeToLogicalKey.put(new Integer(DeviceConfig.keySoftLeft), new Integer(18));
            keyCodeToLogicalKey.put(new Integer(DeviceConfig.keySoftRight), new Integer(19));
        } else {
            keyCodeToLogicalKey.put(new Integer(DeviceConfig.keySoftLeft), new Integer(19));
            keyCodeToLogicalKey.put(new Integer(DeviceConfig.keySoftRight), new Integer(18));
        }

        if (DeviceConfig.hasExtraKeys) {
            keyCodeToLogicalKey.put(new Integer(DeviceConfig.keyExtra1), new Integer(22));
            keyCodeToLogicalKey.put(new Integer(DeviceConfig.keyExtra2), new Integer(23));
        }

        navKeyToLogicalKey.put(new Integer(DeviceConfig.keyFire), new Integer(5));
        navKeyToLogicalKey.put(new Integer(DeviceConfig.keyUp), new Integer(1));
        navKeyToLogicalKey.put(new Integer(DeviceConfig.keyDown), new Integer(2));
        navKeyToLogicalKey.put(new Integer(DeviceConfig.keyLeft), new Integer(3));
        navKeyToLogicalKey.put(new Integer(DeviceConfig.keyRight), new Integer(4));
//#endif
    }

    public void run() {
        try {
//#if DEV_S40V3A
            if (!DeviceConfig.useCallSerially) {
                this.showOnDisplay();
            }

            isFrameInProgress = false;

            while (u_i_a2 >= 0) {
                if (u_z_h) {
                    this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, System.currentTimeMillis());
                    if (DeviceConfig.sleepBetweenFrames) {
                        Thread.sleep(DeviceConfig.pausedSleepMs);
                    } else {
                        Thread.yield();
                    }
                } else {
//#elif DEV_S40V51MB || DEV_S40V5600KB
            if (!DeviceConfig.useCallSerially) {
                this.showOnDisplay();
            }

            isFrameInProgress = false;

            while (u_i_a >= 0) {
                if (u_z_h) {
                    this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, System.currentTimeMillis());
                    if (DeviceConfig.sleepBetweenFrames) {
                        Thread.sleep(DeviceConfig.pausedSleepMs);
                    } else {
                        Thread.yield();
                    }
                } else {
//#elif DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V6C300
            this.showOnDisplay();
            isFrameInProgress = false;

            while (u_i_a >= 0) {
                if (!u_z_h) {
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA || DEV_P100
            this.showOnDisplay();
            k_z_a = false;

            while (u_i_a >= 0) {
                if (!u_z_h) {
//#elif DEV_F480 || DEV_GTM8800 || DEV_KM900 || DEV_S8000 || DEV_SGHI900 || DEV_X1
            this.showOnDisplay();
            k_z_a = false;

            while (loopState >= 0) {
                if (!isPaused) {
//#elif DEV_V8
            this.showOnDisplay();
            isFrameInProgress = false;

            while (u_i_a2 >= 0) {
                if (!u_z_h) {
//#elif DEV_Z140V || DEV_ZV10
            this.showOnDisplay();
            isFrameInProgress = false;

            while (loopState >= 0) {
                if (!isPaused) {
//#else
            if (!DeviceConfig.useCallSerially) {
                this.showOnDisplay();
            }

            isFrameInProgress = false;

            while (loopState >= 0) {
                if (!isPaused) {
//#endif
                    this.repaint();
//#if !CFG_callServiceRepaints
//#else
                    if (DeviceConfig.callServiceRepaints) {
                        this.serviceRepaints();
                    }

//#endif
                    hasJustResumed = false;
                    long var0 = System.currentTimeMillis();
//#if DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
                    this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, var0);
                    if (DeviceConfig.sleepBetweenFrames) {
                        Thread.sleep(Math.max(1L, frameIntervalMs - (var0 - this.lastLoopTimeMs)));
                    } else {
                        while (var0 - this.lastLoopTimeMs < frameIntervalMs) {
                            Thread.yield();
                            var0 = System.currentTimeMillis();
                            this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, var0);
                        }
//#elif DEV_F480 || DEV_GS290 || DEV_KM900 || DEV_KP500

                    for (this.k_j_a = Math.min(this.k_j_a, var0); var0 - this.k_j_a < k_i_b; this.k_j_a = Math.min(this.k_j_a, var0)) {
                        Thread.yield();
                        var0 = System.currentTimeMillis();
//#elif DEV_GTM8800 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
                    this.k_j_a = Math.min(this.k_j_a, var0);
                    if (DeviceConfig.sleepBetweenFrames) {
                        Thread.sleep(Math.max(1L, k_i_b - (var0 - this.k_j_a)));
                    } else {
                        while (var0 - this.k_j_a < k_i_b) {
                            Thread.yield();
                            var0 = System.currentTimeMillis();
                            this.k_j_a = Math.min(this.k_j_a, var0);
                        }
//#elif DEV_C702

                    for (this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, var0);
                        var0 - this.lastLoopTimeMs < frameIntervalMs;
                        this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, var0)
                    ) {
                        Thread.yield();
                        var0 = System.currentTimeMillis();
//#else
                    this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, var0);
                    if (DeviceConfig.allowFrameDelayOverride && maybeLoopDelayMs >= 0) {
                        if (maybeLoopDelayMs == 0) {
                            Thread.yield();
                        } else {
                            Thread.sleep(maybeLoopDelayMs);
                        }
                    } else if (DeviceConfig.sleepBetweenFrames) {
                        Thread.sleep(Math.max(1L, frameIntervalMs - (var0 - this.lastLoopTimeMs)));
                    } else {
                        while (var0 - this.lastLoopTimeMs < frameIntervalMs) {
                            Thread.yield();
                            var0 = System.currentTimeMillis();
                            this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, var0);
                        }
//#endif
                    }

//#if CFG_useCallSerially
                    this.lastLoopTimeMs = System.currentTimeMillis();
                }

                if (DeviceConfig.useCallSerially) {
                    display.callSerially(this);
                    return;
                }
//#elif DEV_KE970 || DEV_KS360 || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
                    this.lastLoopTimeMs = System.currentTimeMillis();
                } else {
                    this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, System.currentTimeMillis());
                    if (DeviceConfig.sleepBetweenFrames) {
                        Thread.sleep(DeviceConfig.pausedSleepMs);
                    } else {
                        Thread.yield();
                    }
                }
//#elif DEV_F480 || DEV_GS290 || DEV_KM900 || DEV_KP500
                    this.k_j_a = System.currentTimeMillis();
                } else {
                    this.k_j_a = Math.min(this.k_j_a, System.currentTimeMillis());
                    Thread.yield();
                }
//#elif DEV_GTM8800 || DEV_KURARA || DEV_P100 || DEV_S8000 || DEV_SGHI900 || DEV_X1
                    this.k_j_a = System.currentTimeMillis();
                } else {
                    this.k_j_a = Math.min(this.k_j_a, System.currentTimeMillis());
                    if (DeviceConfig.sleepBetweenFrames) {
                        Thread.sleep(DeviceConfig.pausedSleepMs);
                    } else {
                        Thread.yield();
                    }
                }
//#elif DEV_C702
                    this.lastLoopTimeMs = System.currentTimeMillis();
                } else {
                    this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, System.currentTimeMillis());
                    Thread.yield();
                }
//#else
                    this.lastLoopTimeMs = System.currentTimeMillis();
                } else {
                    this.lastLoopTimeMs = Math.min(this.lastLoopTimeMs, System.currentTimeMillis());
                    if (DeviceConfig.sleepBetweenFrames) {
                        Thread.sleep(DeviceConfig.pausedSleepMs);
                    } else {
                        Thread.yield();
                    }
                }

                if (DeviceConfig.useCallSerially) {
                    display.callSerially(this);
                    return;
                }
//#endif
            }
        } catch (Exception var1) {
//#if DEV_S40V3A || DEV_V8
            u_i_a2 = -1;
//#elif DEV_C702 || DEV_GS290 || DEV_KE970 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
            u_i_a = -1;
//#else
            loopState = -1;
//#endif
        }

//#if DEV_C702 || DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            u_ab_f = null;
            u_ab_a = null;
//#elif DEV_S40V51MB
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            u_ab_g = null;
            u_ab_a = null;
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            k_ab_s = null;
            k_ab_t = null;
//#else
        releaseResources();
        if (!DeviceConfig.skipNotifyDestroyedOnExit) {
            midlet.notifyDestroyed();
//#endif
        }
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_V8 || DEV_Z140V || DEV_ZV10

        u_aab_a = null;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        midlet.notifyDestroyed();
//#elif DEV_S40V6C300

        u_aab_a = null;
        midlet.notifyDestroyed();
//#elif DEV_F480 || DEV_GS290 || DEV_KP500 || DEV_S8000 || DEV_X1

        u_aab_a = null;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        k_mIDlet_a.notifyDestroyed();
//#elif DEV_GTM8800 || DEV_KM900 || DEV_KURARA || DEV_P100 || DEV_SGHI900

        u_aab_a = null;
        k_mIDlet_a.notifyDestroyed();
//#else
//#endif
    }

    public void paint(Graphics var0) {
//#if DEV_S40V3A
        var0 = var0;
        if (!u_z_h && !isFrameInProgress) {
            isFrameInProgress = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var1 = 0; var1 < 24; var1++) {
                    u_ab_f[var1] = u_ab_a[var1];
                    if (u_ab_a[var1] != 0) {
                        if (u_ab_a[var1] < 0) {
                            u_ab_a[var1] = 0;
                        } else if (u_ab_a[var1] < 126) {
                            u_ab_a[var1]++;
                            if (var1 >= 18) {
                                u_ab_a[var1] = (byte)(-u_ab_a[var1]);
                            }
                        }
                    }
                }
            } else {
                u_i_c = u_i_g;
                u_i_d = u_i_h;
                u_i_e = u_i_f;
                u_i_g = 0;
                u_i_h = 0;
            }

            if (u_i_j > 0) {
                if (DeviceConfig.trackElapsedFrameTime && u_i_j != Integer.MAX_VALUE) {
                    u_i_j = u_i_j - frameDeltaMs;
                }

                um_h_321();
            }

            u_j_a = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((frameDeltaMs = (int)(u_j_a - u_j_c)) < 0) {
                    frameDeltaMs = 0;
                }

                if (frameDeltaMs > 1000) {
                    frameDeltaMs = 1000;
                }

                u_j_c = u_j_a;
                u_i_e2 = u_i_e2 + frameDeltaMs;
            }

            u_i_f2++;

            try {
                if (u_z_d && u_i_q != 0) {
                    u_graphics_b = null;
                    graphics = null;
                } else {
                    u_graphics_b = var0;
                    graphics = var0;
                }

                this.um_f_305();
            } catch (Exception var2) {
                u_i_a2 = -1;
            }

            isFrameInProgress = false;
//#elif DEV_S40V51MB
        var0 = var0;
        if (!u_z_h && !isFrameInProgress) {
            isFrameInProgress = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var1 = 0; var1 < 24; var1++) {
                    u_ab_g[var1] = u_ab_a[var1];
                    if (u_ab_a[var1] != 0) {
                        if (u_ab_a[var1] < 0) {
                            u_ab_a[var1] = 0;
                        } else if (u_ab_a[var1] < 126) {
                            u_ab_a[var1]++;
                            if (var1 >= 18) {
                                u_ab_a[var1] = (byte)(-u_ab_a[var1]);
                            }
                        }
                    }
                }
            } else {
                u_i_d = u_i_h;
                u_i_e = u_i_i;
                u_i_f = u_i_g;
                u_i_h = 0;
                u_i_i = 0;
            }

            if (u_i_k > 0) {
                if (DeviceConfig.trackElapsedFrameTime && u_i_k != Integer.MAX_VALUE) {
                    u_i_k = u_i_k - frameDeltaMs;
                }

                um_h_321();
            }

            u_j_a = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((frameDeltaMs = (int)(u_j_a - u_j_c)) < 0) {
                    frameDeltaMs = 0;
                }

                if (frameDeltaMs > 1000) {
                    frameDeltaMs = 1000;
                }

                u_j_c = u_j_a;
                u_i_e2 = u_i_e2 + frameDeltaMs;
            }

            u_i_f2++;

            try {
                if (u_z_d && u_i_r != 0) {
                    u_graphics_b = null;
                    graphics = null;
                } else {
                    u_graphics_b = var0;
                    graphics = var0;
                }

                this.um_f_305();
            } catch (Exception var2) {
                u_i_a = -1;
            }

            isFrameInProgress = false;
//#elif DEV_S40V5600KB
        var0 = var0;
        if (!u_z_h && !isFrameInProgress) {
            isFrameInProgress = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var1 = 0; var1 < 24; var1++) {
                    u_ab_f[var1] = u_ab_a[var1];
                    if (u_ab_a[var1] != 0) {
                        if (u_ab_a[var1] < 0) {
                            u_ab_a[var1] = 0;
                        } else if (u_ab_a[var1] < 126) {
                            u_ab_a[var1]++;
                            if (var1 >= 18) {
                                u_ab_a[var1] = (byte)(-u_ab_a[var1]);
                            }
                        }
                    }
                }
            } else {
                u_i_d = u_i_h;
                u_i_e = u_i_i;
                u_i_f = u_i_g;
                u_i_h = 0;
                u_i_i = 0;
            }

            if (u_i_k > 0) {
                if (DeviceConfig.trackElapsedFrameTime && u_i_k != Integer.MAX_VALUE) {
                    u_i_k = u_i_k - frameDeltaMs;
                }

                um_h_321();
            }

            u_j_a = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((frameDeltaMs = (int)(u_j_a - u_j_c)) < 0) {
                    frameDeltaMs = 0;
                }

                if (frameDeltaMs > 1000) {
                    frameDeltaMs = 1000;
                }

                u_j_c = u_j_a;
                u_i_e2 = u_i_e2 + frameDeltaMs;
            }

            u_i_f2++;

            try {
                if (u_z_d && u_i_r != 0) {
                    u_graphics_b = null;
                    graphics = null;
                } else {
                    u_graphics_b = var0;
                    graphics = var0;
                }

                this.um_f_305();
            } catch (Exception var2) {
                u_i_a = -1;
            }

            isFrameInProgress = false;
//#elif DEV_S40V6C300
        var0 = var0;
        if (!u_z_h && !isFrameInProgress) {
            isFrameInProgress = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var1 = 0; var1 < 24; var1++) {
                    u_ab_f[var1] = u_ab_a[var1];
                    if (u_ab_a[var1] != 0) {
                        if (u_ab_a[var1] < 0) {
                            u_ab_a[var1] = 0;
                        } else if (u_ab_a[var1] < 126) {
                            u_ab_a[var1]++;
                            if (var1 >= 18) {
                                u_ab_a[var1] = (byte)(-u_ab_a[var1]);
                            }
                        }
                    }
                }
            } else {
                u_i_f = u_i_j;
                u_i_g = u_i_k;
                u_i_h = u_i_i;
                u_i_j = 0;
                u_i_k = 0;
            }

            if (u_i_m > 0) {
                if (DeviceConfig.trackElapsedFrameTime && u_i_m != Integer.MAX_VALUE) {
                    u_i_m = u_i_m - frameDeltaMs;
                }

                um_h_323();
            }

            u_j_a = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((frameDeltaMs = (int)(u_j_a - u_j_c)) < 0) {
                    frameDeltaMs = 0;
                }

                if (frameDeltaMs > 1000) {
                    frameDeltaMs = 1000;
                }

                u_j_c = u_j_a;
                u_i_c2 = u_i_c2 + frameDeltaMs;
            }

            u_i_d2++;

            try {
                if (u_z_d && u_i_t != 0) {
                    u_graphics_b = null;
                    graphics = null;
                } else {
                    u_graphics_b = var0;
                    graphics = var0;
                }

                this.um_f_307();
            } catch (Exception var2) {
                u_i_a = -1;
            }

            isFrameInProgress = false;
//#elif DEV_KU990
        this.paintFrame(var0);
    }

    private void paintFrame(Graphics var0) {
        if (DeviceConfig.detectPauseByPaintGap) {
            long var1 = System.currentTimeMillis() - lastPaintTimeMs;
            lastPaintTimeMs = System.currentTimeMillis();
            if (var1 > DeviceConfig.pauseGapThresholdMs && lastPaintTimeMs != 0L) {
                this.km_a_87();
                this.resume();
            }
        }

        if (!isPaused && !isFrameInProgress) {
            isFrameInProgress = true;
            km_c_513();
            if (DeviceConfig.hasDrawSuppressDebugKey && isKeyJustPressed(6)) {
                AnimatedSprite.isDrawSuppressed = !AnimatedSprite.isDrawSuppressed;
            }

            frameStartTimeMs = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                frameDeltaMs = (int)(frameStartTimeMs - previousFrameTimeMs);
                if (frameDeltaMs < 0) {
                    frameDeltaMs = 0;
                }

                if (frameDeltaMs > 1000) {
                    frameDeltaMs = 1000;
                }

                previousFrameTimeMs = frameStartTimeMs;
                totalElapsedMs = totalElapsedMs + frameDeltaMs;
            }

            frameCounter++;

            try {
                if (DeviceConfig.hasOffscreenBuffer && isBackBufferEnabled) {
                    graphics = screenGraphics = backBufferGraphics;
                    this.updateAndRender();
                    if (DeviceConfig.useCustomOffscreenBlit) {
                        AnimatedSprite.drawScaledScreen(var0, backBuffer);
                    } else {
                        var0.drawImage(backBuffer, 0, 0, 20);
                    }
                } else {
                    if (hasScreenCaptureEffects && hasPendingEffectRedraw()) {
                        graphics = screenGraphics = effectFrameGraphics;
                    } else {
                        screenGraphics = var0;
                        graphics = var0;
                    }

                    this.updateAndRender();
                    if (hasScreenCaptureEffects && maybeIsEffectFrameActive) {
                        boolean var2 = false;
                        if (DeviceConfig.hasScreenEffect1) {
                            if (effectParams[1][4] != 0) {
                                var2 = true;
                            }

                            effectParams[1][4] = 0;
                        }

                        if (hasPendingEffectRedraw()) {
                            if (!var2) {
                                var0.drawImage(effectFrameImage, 0, 0, 20);
                            }

                            maybeEffectFrameCounter = 0;
                        }
                    }
                }
            } catch (Exception var3) {
                loopState = -1;
            }

            if (DeviceConfig.lowMemoryGcThresholdBytes > 0 && Runtime.getRuntime().freeMemory() < DeviceConfig.lowMemoryGcThresholdBytes) {
                System.gc();
            }

            isFrameInProgress = false;
//#elif DEV_GS290 || DEV_KP500
        var0 = var0;
        if (!u_z_h && !k_z_a) {
            k_z_a = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var1 = 0; var1 < 24; var1++) {
                    k_ab_s[var1] = k_ab_t[var1];
                    if (k_ab_t[var1] != 0) {
                        if (k_ab_t[var1] < 0) {
                            k_ab_t[var1] = 0;
                        } else if (k_ab_t[var1] < 126) {
                            k_ab_t[var1]++;
                            if (var1 >= 18) {
                                k_ab_t[var1] = (byte)(-k_ab_t[var1]);
                            }
                        }
                    }
                }
            } else {
                k_i_fh = k_i_fl;
                k_i_fi = k_i_fm;
                k_i_fj = k_i_fk;
                k_i_fl = 0;
                k_i_fm = 0;
            }

            if (k_i_fo > 0) {
                if (DeviceConfig.trackElapsedFrameTime && k_i_fo != Integer.MAX_VALUE) {
                    k_i_fo = k_i_fo - k_i_fe;
                }

                um_h_341();
            }

            u_j_a = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((k_i_fe = (int)(u_j_a - k_j_b)) < 0) {
                    k_i_fe = 0;
                }

                if (k_i_fe > 1000) {
                    k_i_fe = 1000;
                }

                k_j_b = u_j_a;
                k_i_ff = k_i_ff + k_i_fe;
            }

            k_i_fg++;

            try {
                if (u_z_d && u_i_t != 0) {
                    u_graphics_a = null;
                    graphics = null;
                } else {
                    u_graphics_a = var0;
                    graphics = var0;
                }

                this.um_f_323();
            } catch (Exception var2) {
                u_i_a = -1;
            }

            k_z_a = false;
//#elif DEV_KE970
        var0 = var0;
        if (!u_z_h && !isFrameInProgress) {
            isFrameInProgress = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var1 = 0; var1 < 24; var1++) {
                    u_ab_f[var1] = u_ab_a[var1];
                    if (u_ab_a[var1] != 0) {
                        if (u_ab_a[var1] < 0) {
                            u_ab_a[var1] = 0;
                        } else if (u_ab_a[var1] < 126) {
                            u_ab_a[var1]++;
                            if (var1 >= 18) {
                                u_ab_a[var1] = (byte)(-u_ab_a[var1]);
                            }
                        }
                    }
                }
            } else {
                u_i_h = u_i_l;
                u_i_i = u_i_m;
                u_i_j = u_i_k;
                u_i_l = 0;
                u_i_m = 0;
            }

            if (u_i_o > 0) {
                if (DeviceConfig.trackElapsedFrameTime && u_i_o != Integer.MAX_VALUE) {
                    u_i_o = u_i_o - frameDeltaMs;
                }

                um_h_317();
            }

            u_j_a = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((frameDeltaMs = (int)(u_j_a - u_j_c)) < 0) {
                    frameDeltaMs = 0;
                }

                if (frameDeltaMs > 1000) {
                    frameDeltaMs = 1000;
                }

                u_j_c = u_j_a;
                u_i_c = u_i_c + frameDeltaMs;
            }

            u_i_d2++;

            try {
                if (u_z_d && u_i_v != 0) {
                    u_graphics_b = null;
                    graphics = null;
                } else {
                    u_graphics_b = var0;
                    graphics = var0;
                }

                this.um_f_301();
            } catch (Exception var2) {
                u_i_a = -1;
            }

            isFrameInProgress = false;
//#elif DEV_KM900
        var0 = var0;
        if (DeviceConfig.detectPauseByPaintGap) {
            long var1 = System.currentTimeMillis() - lastPaintTimeMs;
            lastPaintTimeMs = System.currentTimeMillis();
            if (var1 > DeviceConfig.pauseGapThresholdMs && lastPaintTimeMs != 0L) {
                this.um_a_62();
                this.um_b_241();
            }
        }

        if (!isPaused && !k_z_a) {
            k_z_a = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var2 = 0; var2 < 24; var2++) {
                    k_ab_s[var2] = k_ab_t[var2];
                    if (k_ab_t[var2] != 0) {
                        if (k_ab_t[var2] < 0) {
                            k_ab_t[var2] = 0;
                        } else if (k_ab_t[var2] < 126) {
                            k_ab_t[var2]++;
                            if (var2 >= 18) {
                                k_ab_t[var2] = (byte)(-k_ab_t[var2]);
                            }
                        }
                    }
                }
            } else {
                k_i_fh = k_i_fl;
                k_i_fi = k_i_fm;
                k_i_fj = k_i_fk;
                k_i_fl = 0;
                k_i_fm = 0;
            }

            if (k_i_fo > 0) {
                if (DeviceConfig.trackElapsedFrameTime && k_i_fo != Integer.MAX_VALUE) {
                    k_i_fo = k_i_fo - k_i_fe;
                }

                um_h_344();
            }

            frameStartTimeMs = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((k_i_fe = (int)(frameStartTimeMs - k_j_b)) < 0) {
                    k_i_fe = 0;
                }

                if (k_i_fe > 1000) {
                    k_i_fe = 1000;
                }

                k_j_b = frameStartTimeMs;
                k_i_ff = k_i_ff + k_i_fe;
            }

            k_i_fg++;

            try {
                if (u_z_d && u_i_t != 0) {
                    screenGraphics = null;
                    graphics = null;
                } else {
                    screenGraphics = var0;
                    graphics = var0;
                }

                this.um_f_326();
            } catch (Exception var3) {
                loopState = -1;
            }

            k_z_a = false;
//#elif DEV_KS360
        var0 = var0;
        if (!u_z_h && !isFrameInProgress) {
            isFrameInProgress = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var1 = 0; var1 < 24; var1++) {
                    u_ab_f[var1] = u_ab_a[var1];
                    if (u_ab_a[var1] != 0) {
                        if (u_ab_a[var1] < 0) {
                            u_ab_a[var1] = 0;
                        } else if (u_ab_a[var1] < 126) {
                            u_ab_a[var1]++;
                            if (var1 >= 18) {
                                u_ab_a[var1] = (byte)(-u_ab_a[var1]);
                            }
                        }
                    }
                }
            } else {
                u_i_f = u_i_j;
                u_i_g = u_i_k;
                u_i_h = u_i_i;
                u_i_j = 0;
                u_i_k = 0;
            }

            if (u_i_m > 0) {
                if (DeviceConfig.trackElapsedFrameTime && u_i_m != Integer.MAX_VALUE) {
                    u_i_m = u_i_m - frameDeltaMs;
                }

                um_h_318();
            }

            u_j_a = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((frameDeltaMs = (int)(u_j_a - u_j_c)) < 0) {
                    frameDeltaMs = 0;
                }

                if (frameDeltaMs > 1000) {
                    frameDeltaMs = 1000;
                }

                u_j_c = u_j_a;
                u_i_c2 = u_i_c2 + frameDeltaMs;
            }

            u_i_aH++;

            try {
                if (u_z_d && u_i_t != 0) {
                    u_graphics_b = null;
                    graphics = null;
                } else {
                    u_graphics_b = var0;
                    graphics = var0;
                }

                this.um_f_302();
            } catch (Exception var2) {
                u_i_a = -1;
            }

            isFrameInProgress = false;
//#elif DEV_V8
        var0 = var0;
        if (!u_z_h && !isFrameInProgress) {
            isFrameInProgress = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var1 = 0; var1 < 24; var1++) {
                    u_ab_f[var1] = u_ab_a[var1];
                    if (u_ab_a[var1] != 0) {
                        if (u_ab_a[var1] < 0) {
                            u_ab_a[var1] = 0;
                        } else if (u_ab_a[var1] < 126) {
                            u_ab_a[var1]++;
                            if (var1 >= 18) {
                                u_ab_a[var1] = (byte)(-u_ab_a[var1]);
                            }
                        }
                    }
                }
            } else {
                u_i_c = u_i_g;
                u_i_d = u_i_h;
                u_i_e = u_i_f;
                u_i_g = 0;
                u_i_h = 0;
            }

            if (u_i_j > 0) {
                if (DeviceConfig.trackElapsedFrameTime && u_i_j != Integer.MAX_VALUE) {
                    u_i_j = u_i_j - frameDeltaMs;
                }

                um_h_315();
            }

            u_j_a = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((frameDeltaMs = (int)(u_j_a - u_j_c)) < 0) {
                    frameDeltaMs = 0;
                }

                if (frameDeltaMs > 1000) {
                    frameDeltaMs = 1000;
                }

                u_j_c = u_j_a;
                u_i_e2 = u_i_e2 + frameDeltaMs;
            }

            u_i_f2++;

            try {
                if (u_z_d && u_i_s != 0) {
                    u_graphics_b = null;
                    graphics = null;
                } else {
                    u_graphics_b = var0;
                    graphics = var0;
                }

                this.um_f_299();
            } catch (Exception var2) {
                u_i_a2 = -1;
            }

            isFrameInProgress = false;
//#elif DEV_GTM8800
        var0 = var0;
        if (DeviceConfig.detectPauseByPaintGap) {
            long var1 = System.currentTimeMillis() - lastPaintTimeMs;
            lastPaintTimeMs = System.currentTimeMillis();
            if (var1 > DeviceConfig.pauseGapThresholdMs && lastPaintTimeMs != 0L) {
                this.um_a_64();
                this.um_b_242();
            }
        }

        if (!isPaused && !k_z_a) {
            k_z_a = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var2 = 0; var2 < 24; var2++) {
                    k_ab_s[var2] = k_ab_t[var2];
                    if (k_ab_t[var2] != 0) {
                        if (k_ab_t[var2] < 0) {
                            k_ab_t[var2] = 0;
                        } else if (k_ab_t[var2] < 126) {
                            k_ab_t[var2]++;
                            if (var2 >= 18) {
                                k_ab_t[var2] = (byte)(-k_ab_t[var2]);
                            }
                        }
                    }
                }
            } else {
                k_i_fh = k_i_fl;
                k_i_fi = k_i_fm;
                k_i_fj = k_i_fk;
                k_i_fl = 0;
                k_i_fm = 0;
            }

            if (k_i_fo > 0) {
                if (DeviceConfig.trackElapsedFrameTime && k_i_fo != Integer.MAX_VALUE) {
                    k_i_fo = k_i_fo - k_i_fe;
                }

                um_h_345();
            }

            frameStartTimeMs = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((k_i_fe = (int)(frameStartTimeMs - k_j_b)) < 0) {
                    k_i_fe = 0;
                }

                if (k_i_fe > 1000) {
                    k_i_fe = 1000;
                }

                k_j_b = frameStartTimeMs;
                k_i_ff = k_i_ff + k_i_fe;
            }

            k_i_fg++;

            try {
                if (u_z_d && u_i_t != 0) {
                    screenGraphics = null;
                    graphics = null;
                } else {
                    screenGraphics = var0;
                    graphics = var0;
                }

                this.um_f_327();
            } catch (Exception var3) {
                loopState = -1;
            }

            k_z_a = false;
//#elif DEV_SGHI900
        var0 = var0;
        if (DeviceConfig.detectPauseByPaintGap) {
            long var1 = System.currentTimeMillis() - lastPaintTimeMs;
            lastPaintTimeMs = System.currentTimeMillis();
            if (var1 > DeviceConfig.pauseGapThresholdMs && lastPaintTimeMs != 0L) {
                this.um_a_63();
                this.um_b_235();
            }
        }

        if (!isPaused && !k_z_a) {
            k_z_a = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var2 = 0; var2 < 24; var2++) {
                    k_ab_s[var2] = k_ab_t[var2];
                    if (k_ab_t[var2] != 0) {
                        if (k_ab_t[var2] < 0) {
                            k_ab_t[var2] = 0;
                        } else if (k_ab_t[var2] < 126) {
                            k_ab_t[var2]++;
                            if (var2 >= 18) {
                                k_ab_t[var2] = (byte)(-k_ab_t[var2]);
                            }
                        }
                    }
                }
            } else {
                k_i_fh = k_i_fl;
                k_i_fi = k_i_fm;
                k_i_fj = k_i_fk;
                k_i_fl = 0;
                k_i_fm = 0;
            }

            if (k_i_fo > 0) {
                if (DeviceConfig.trackElapsedFrameTime && k_i_fo != Integer.MAX_VALUE) {
                    k_i_fo = k_i_fo - k_i_fe;
                }

                um_h_340();
            }

            frameStartTimeMs = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((k_i_fe = (int)(frameStartTimeMs - k_j_b)) < 0) {
                    k_i_fe = 0;
                }

                if (k_i_fe > 1000) {
                    k_i_fe = 1000;
                }

                k_j_b = frameStartTimeMs;
                k_i_ff = k_i_ff + k_i_fe;
            }

            k_i_fg++;

            try {
                if (u_z_d && u_i_t != 0) {
                    screenGraphics = null;
                    graphics = null;
                } else {
                    screenGraphics = var0;
                    graphics = var0;
                }

                this.um_f_322();
            } catch (Exception var3) {
                loopState = -1;
            }

            k_z_a = false;
//#elif DEV_S8000
        var0 = var0;
        if (DeviceConfig.detectPauseByPaintGap) {
            long var1 = System.currentTimeMillis() - lastPaintTimeMs;
            lastPaintTimeMs = System.currentTimeMillis();
            if (var1 > DeviceConfig.pauseGapThresholdMs && lastPaintTimeMs != 0L) {
                this.um_a_63();
                this.um_b_241();
            }
        }

        if (!isPaused && !k_z_a) {
            k_z_a = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var2 = 0; var2 < 24; var2++) {
                    u_ab_f[var2] = u_ab_a[var2];
                    if (u_ab_a[var2] != 0) {
                        if (u_ab_a[var2] < 0) {
                            u_ab_a[var2] = 0;
                        } else if (u_ab_a[var2] < 126) {
                            u_ab_a[var2]++;
                            if (var2 >= 18) {
                                u_ab_a[var2] = (byte)(-u_ab_a[var2]);
                            }
                        }
                    }
                }
            } else {
                u_i_f = u_i_j;
                u_i_g = u_i_k;
                u_i_h = u_i_i;
                u_i_j = 0;
                u_i_k = 0;
            }

            if (u_i_m > 0) {
                if (DeviceConfig.trackElapsedFrameTime && u_i_m != Integer.MAX_VALUE) {
                    u_i_m = u_i_m - k_i_fe;
                }

                um_h_346();
            }

            frameStartTimeMs = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((k_i_fe = (int)(frameStartTimeMs - u_j_d)) < 0) {
                    k_i_fe = 0;
                }

                if (k_i_fe > 1000) {
                    k_i_fe = 1000;
                }

                u_j_d = frameStartTimeMs;
                u_i_c2 = u_i_c2 + k_i_fe;
            }

            u_i_d2++;

            try {
                if (u_z_d && u_i_t != 0) {
                    screenGraphics = null;
                    graphics = null;
                } else {
                    screenGraphics = var0;
                    graphics = var0;
                }

                this.um_f_328();
            } catch (Exception var3) {
                loopState = -1;
            }

            k_z_a = false;
//#elif DEV_F480
        var0 = var0;
        if (DeviceConfig.detectPauseByPaintGap) {
            long var1 = System.currentTimeMillis() - lastPaintTimeMs;
            lastPaintTimeMs = System.currentTimeMillis();
            if (var1 > DeviceConfig.pauseGapThresholdMs && lastPaintTimeMs != 0L) {
                this.um_a_63();
                this.um_b_240();
            }
        }

        if (!isPaused && !k_z_a) {
            k_z_a = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var2 = 0; var2 < 24; var2++) {
                    u_ab_f[var2] = u_ab_a[var2];
                    if (u_ab_a[var2] != 0) {
                        if (u_ab_a[var2] < 0) {
                            u_ab_a[var2] = 0;
                        } else if (u_ab_a[var2] < 126) {
                            u_ab_a[var2]++;
                            if (var2 >= 18) {
                                u_ab_a[var2] = (byte)(-u_ab_a[var2]);
                            }
                        }
                    }
                }
            } else {
                u_i_f = u_i_j;
                u_i_g = u_i_k;
                u_i_h = u_i_i;
                u_i_j = 0;
                u_i_k = 0;
            }

            if (u_i_m > 0) {
                if (DeviceConfig.trackElapsedFrameTime && u_i_m != Integer.MAX_VALUE) {
                    u_i_m = u_i_m - k_i_fe;
                }

                um_h_343();
            }

            frameStartTimeMs = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((k_i_fe = (int)(frameStartTimeMs - u_j_d)) < 0) {
                    k_i_fe = 0;
                }

                if (k_i_fe > 1000) {
                    k_i_fe = 1000;
                }

                u_j_d = frameStartTimeMs;
                u_i_c2 = u_i_c2 + k_i_fe;
            }

            u_i_d2++;

            try {
                if (u_z_d && u_i_t != 0) {
                    screenGraphics = null;
                    graphics = null;
                } else {
                    screenGraphics = var0;
                    graphics = var0;
                }

                this.um_f_325();
            } catch (Exception var3) {
                loopState = -1;
            }

            k_z_a = false;
//#elif DEV_Z140V || DEV_ZV10
        var0 = var0;
        if (DeviceConfig.detectPauseByPaintGap) {
            long var1 = System.currentTimeMillis() - lastPaintTimeMs;
            lastPaintTimeMs = System.currentTimeMillis();
            if (var1 > DeviceConfig.pauseGapThresholdMs && lastPaintTimeMs != 0L) {
                this.um_a_65();
                this.um_b_224();
            }
        }

        if (!isPaused && !isFrameInProgress) {
            isFrameInProgress = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var2 = 0; var2 < 24; var2++) {
                    u_ab_f[var2] = u_ab_a[var2];
                    if (u_ab_a[var2] != 0) {
                        if (u_ab_a[var2] < 0) {
                            u_ab_a[var2] = 0;
                        } else if (u_ab_a[var2] < 126) {
                            u_ab_a[var2]++;
                            if (var2 >= 18) {
                                u_ab_a[var2] = (byte)(-u_ab_a[var2]);
                            }
                        }
                    }
                }
            } else {
                u_i_e = u_i_i;
                u_i_f = u_i_j;
                u_i_g = u_i_h;
                u_i_i = 0;
                u_i_j = 0;
            }

            if (u_i_l > 0) {
                if (DeviceConfig.trackElapsedFrameTime && u_i_l != Integer.MAX_VALUE) {
                    u_i_l = u_i_l - frameDeltaMs;
                }

                um_h_324();
            }

            frameStartTimeMs = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((frameDeltaMs = (int)(frameStartTimeMs - u_j_d)) < 0) {
                    frameDeltaMs = 0;
                }

                if (frameDeltaMs > 1000) {
                    frameDeltaMs = 1000;
                }

                u_j_d = frameStartTimeMs;
                u_i_c2 = u_i_c2 + frameDeltaMs;
            }

            u_i_d2++;

            try {
                if (u_z_d && u_i_s != 0) {
                    screenGraphics = null;
                    graphics = null;
                } else {
                    screenGraphics = var0;
                    graphics = var0;
                }

                this.um_f_308();
            } catch (Exception var3) {
                loopState = -1;
            }

            isFrameInProgress = false;
//#elif DEV_C702
        var0 = var0;
        if (!u_z_h && !isFrameInProgress) {
            isFrameInProgress = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var1 = 0; var1 < 24; var1++) {
                    u_ab_f[var1] = u_ab_a[var1];
                    if (u_ab_a[var1] != 0) {
                        if (u_ab_a[var1] < 0) {
                            u_ab_a[var1] = 0;
                        } else if (u_ab_a[var1] < 126) {
                            u_ab_a[var1]++;
                            if (var1 >= 18) {
                                u_ab_a[var1] = (byte)(-u_ab_a[var1]);
                            }
                        }
                    }
                }
            } else {
                u_i_h = u_i_l;
                u_i_i = u_i_m;
                u_i_j = u_i_k;
                u_i_l = 0;
                u_i_m = 0;
            }

            if (u_i_o > 0) {
                if (DeviceConfig.trackElapsedFrameTime && u_i_o != Integer.MAX_VALUE) {
                    u_i_o = u_i_o - frameDeltaMs;
                }

                um_h_319();
            }

            u_j_a = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((frameDeltaMs = (int)(u_j_a - u_j_c)) < 0) {
                    frameDeltaMs = 0;
                }

                if (frameDeltaMs > 1000) {
                    frameDeltaMs = 1000;
                }

                u_j_c = u_j_a;
                u_i_c = u_i_c + frameDeltaMs;
            }

            u_i_d2++;

            try {
                if (u_z_d && u_i_v != 0) {
                    u_graphics_b = null;
                    graphics = null;
                } else {
                    u_graphics_b = var0;
                    graphics = var0;
                }

                this.um_f_303();
            } catch (Exception var2) {
                u_i_a = -1;
            }

            isFrameInProgress = false;
//#elif CFG_screenHeight_360
        var0 = var0;
        if (!u_z_h && !k_z_a) {
            k_z_a = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var1 = 0; var1 < 24; var1++) {
                    u_ab_f[var1] = u_ab_a[var1];
                    if (u_ab_a[var1] != 0) {
                        if (u_ab_a[var1] < 0) {
                            u_ab_a[var1] = 0;
                        } else if (u_ab_a[var1] < 126) {
                            u_ab_a[var1]++;
                            if (var1 >= 18) {
                                u_ab_a[var1] = (byte)(-u_ab_a[var1]);
                            }
                        }
                    }
                }
            } else {
                u_i_f = u_i_j;
                u_i_g = u_i_k;
                u_i_h = u_i_i;
                u_i_j = 0;
                u_i_k = 0;
            }

            if (u_i_m > 0) {
                if (DeviceConfig.trackElapsedFrameTime && u_i_m != Integer.MAX_VALUE) {
                    u_i_m = u_i_m - k_i_fe;
                }

                um_h_342();
            }

            u_j_a = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((k_i_fe = (int)(u_j_a - k_j_b)) < 0) {
                    k_i_fe = 0;
                }

                if (k_i_fe > 1000) {
                    k_i_fe = 1000;
                }

                k_j_b = u_j_a;
                k_i_ff = k_i_ff + k_i_fe;
            }

            k_i_fg++;

            try {
                if (u_z_d && u_i_t != 0) {
                    u_graphics_b = null;
                    graphics = null;
                } else {
                    u_graphics_b = var0;
                    graphics = var0;
                }

                this.um_f_324();
            } catch (Exception var2) {
                u_i_a = -1;
            }

            k_z_a = false;
//#elif DEV_X1
        var0 = var0;
        if (DeviceConfig.detectPauseByPaintGap) {
            long var1 = System.currentTimeMillis() - lastPaintTimeMs;
            lastPaintTimeMs = System.currentTimeMillis();
            if (var1 > DeviceConfig.pauseGapThresholdMs && lastPaintTimeMs != 0L) {
                this.um_a_68();
                this.um_b_241();
            }
        }

        if (!isPaused && !k_z_a) {
            k_z_a = true;
            if (DeviceConfig.skipNotifyDestroyedOnExit) {
                for (int var2 = 0; var2 < 24; var2++) {
                    u_ab_f[var2] = u_ab_a[var2];
                    if (u_ab_a[var2] != 0) {
                        if (u_ab_a[var2] < 0) {
                            u_ab_a[var2] = 0;
                        } else if (u_ab_a[var2] < 126) {
                            u_ab_a[var2]++;
                            if (var2 >= 18) {
                                u_ab_a[var2] = (byte)(-u_ab_a[var2]);
                            }
                        }
                    }
                }
            } else {
                u_i_f = u_i_j;
                u_i_g = u_i_k;
                u_i_h = u_i_i;
                u_i_j = 0;
                u_i_k = 0;
            }

            if (u_i_m > 0) {
                if (DeviceConfig.trackElapsedFrameTime && u_i_m != Integer.MAX_VALUE) {
                    u_i_m = u_i_m - k_i_fe;
                }

                um_g_337();
            }

            frameStartTimeMs = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                if ((k_i_fe = (int)(frameStartTimeMs - k_j_b)) < 0) {
                    k_i_fe = 0;
                }

                if (k_i_fe > 1000) {
                    k_i_fe = 1000;
                }

                k_j_b = frameStartTimeMs;
                k_i_ff = k_i_ff + k_i_fe;
            }

            k_i_fg++;

            try {
                if (u_z_d && u_i_t != 0) {
                    screenGraphics = null;
                    graphics = null;
                } else {
                    screenGraphics = var0;
                    graphics = var0;
                }

                this.um_e_317();
            } catch (Exception var3) {
                loopState = -1;
            }

            k_z_a = false;
//#else
        this.paintFrame(var0);
    }

    private void paintFrame(Graphics var0) {
        if (DeviceConfig.detectPauseByPaintGap) {
            long var1 = System.currentTimeMillis() - lastPaintTimeMs;
            lastPaintTimeMs = System.currentTimeMillis();
            if (var1 > DeviceConfig.pauseGapThresholdMs && lastPaintTimeMs != 0L) {
                this.pause();
                this.resume();
            }
        }

        if (!isPaused && !isFrameInProgress) {
            isFrameInProgress = true;
            updateKeyStates();
            if (DeviceConfig.hasDrawSuppressDebugKey && isKeyJustPressed(6)) {
                AnimatedSprite.isDrawSuppressed = !AnimatedSprite.isDrawSuppressed;
            }

            frameStartTimeMs = System.currentTimeMillis();
            if (DeviceConfig.trackElapsedFrameTime) {
                frameDeltaMs = (int)(frameStartTimeMs - previousFrameTimeMs);
                if (frameDeltaMs < 0) {
                    frameDeltaMs = 0;
                }

                if (frameDeltaMs > 1000) {
                    frameDeltaMs = 1000;
                }

                previousFrameTimeMs = frameStartTimeMs;
                totalElapsedMs = totalElapsedMs + frameDeltaMs;
            }

            frameCounter++;

            try {
                if (DeviceConfig.hasOffscreenBuffer && isBackBufferEnabled) {
                    graphics = screenGraphics = backBufferGraphics;
                    this.updateAndRender();
                    if (DeviceConfig.useCustomOffscreenBlit) {
                        AnimatedSprite.drawScaledScreen(var0, backBuffer);
                    } else {
                        var0.drawImage(backBuffer, 0, 0, 20);
                    }
                } else {
                    if (hasScreenCaptureEffects && hasPendingEffectRedraw()) {
                        graphics = screenGraphics = effectFrameGraphics;
                    } else {
                        screenGraphics = var0;
                        graphics = var0;
                    }

                    this.updateAndRender();
                    if (hasScreenCaptureEffects && maybeIsEffectFrameActive) {
                        boolean var2 = false;
                        if (DeviceConfig.hasScreenEffect1) {
                            if (effectParams[1][4] != 0) {
                                var2 = true;
                            }

                            effectParams[1][4] = 0;
                        }

                        if (hasPendingEffectRedraw()) {
                            if (!var2) {
                                var0.drawImage(effectFrameImage, 0, 0, 20);
                            }

                            maybeEffectFrameCounter = 0;
                        }
                    }
                }
            } catch (Exception var3) {
                loopState = -1;
            }

            if (DeviceConfig.lowMemoryGcThresholdBytes > 0 && Runtime.getRuntime().freeMemory() < DeviceConfig.lowMemoryGcThresholdBytes) {
                System.gc();
            }

            isFrameInProgress = false;
//#endif
        }
    }

    protected void keyPressed(int var0) {
//#if DEV_C702 || DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            byte var1 = translateKeyCode(var0);
            if (u_ab_a != null) {
                if (u_ab_a[var1] <= 0) {
                    if (u_ab_a[var1] < 0) {
                        u_ab_a[var1] = 0;
                    }
//#elif DEV_KU990
        if (DeviceConfig.releasePreviousKeyOnNewPress) {
            if (k_i_fn != var0 && k_i_fn != -9999) {
                this.keyReleased(k_i_fn);
            }
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            byte var1 = translateKeyCode(var0);
            if (k_ab_t != null) {
                if (k_ab_t[var1] <= 0) {
                    if (k_ab_t[var1] < 0) {
                        k_ab_t[var1] = 0;
                    }
//#else
        if (DeviceConfig.releasePreviousKeyOnNewPress) {
            if (currentKeyCode != var0 && currentKeyCode != -9999) {
                this.keyReleased(currentKeyCode);
            }
//#endif

//#if DEV_C702 || DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                    if (u_ab_a[var1] < 126) {
                        u_ab_a[var1]++;
                    }
//#elif DEV_KU990
            k_i_fn = var0;
        }

        if (DeviceConfig.trackKeyHoldFrames) {
            byte var1 = translateKeyCode(var0);
            if (k_ab_t != null && k_ab_t[var1] <= 0) {
                if (k_ab_t[var1] < 0) {
                    k_ab_t[var1] = 0;
                }

                if (k_ab_t[var1] < 126) {
                    k_ab_t[var1]++;
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
                    if (k_ab_t[var1] < 126) {
                        k_ab_t[var1]++;
                    }
//#else
            currentKeyCode = var0;
        }

        if (DeviceConfig.trackKeyHoldFrames) {
            byte var1 = translateKeyCode(var0);
            if (liveKeyStates != null && liveKeyStates[var1] <= 0) {
                if (liveKeyStates[var1] < 0) {
                    liveKeyStates[var1] = 0;
                }

                if (liveKeyStates[var1] < 126) {
                    liveKeyStates[var1]++;
//#endif
                }
            }
        } else {
            int var2 = 1 << translateKeyCode(var0);
//#if DEV_S40V3A || DEV_V8
            u_i_g |= var2;
            u_i_f |= var2;
//#elif DEV_S40V51MB || DEV_S40V5600KB
            u_i_h |= var2;
            u_i_g |= var2;
//#elif DEV_F480 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_X1
            u_i_j |= var2;
            u_i_i |= var2;
//#elif CFG_screenWidth_400
            k_i_fl |= var2;
            k_i_fk |= var2;
//#elif CFG_hasModuleRemapTables
            u_i_l |= var2;
            u_i_k |= var2;
//#elif DEV_Z140V || DEV_ZV10
            u_i_i |= var2;
            u_i_h |= var2;
//#else
            pressedSinceFrameMask |= var2;
            heldMask |= var2;
//#endif
        }
    }

    protected void keyReleased(int var0) {
//#if CFG_skipNotifyDestroyedOnExit
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
//#elif DEV_KU990
        if (DeviceConfig.releasePreviousKeyOnNewPress && var0 == k_i_fn) {
            k_i_fn = -9999;
        }

        if (DeviceConfig.trackKeyHoldFrames) {
//#else
        if (DeviceConfig.releasePreviousKeyOnNewPress && var0 == currentKeyCode) {
            currentKeyCode = -9999;
        }

        if (DeviceConfig.trackKeyHoldFrames) {
//#endif
            byte var1 = translateKeyCode(var0);
//#if DEV_C702 || DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
            if (u_ab_a != null) {
                if (u_ab_a[var1] > 0) {
                    u_ab_a[var1] = (byte)(-u_ab_a[var1]);
                }
//#elif DEV_KU990
            if (k_ab_t != null && k_ab_t[var1] > 0) {
                k_ab_t[var1] = (byte)(k_ab_t[var1] * -1);
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
            if (k_ab_t != null) {
                if (k_ab_t[var1] > 0) {
                    k_ab_t[var1] = (byte)(-k_ab_t[var1]);
                }
//#else
            if (liveKeyStates != null && liveKeyStates[var1] > 0) {
                liveKeyStates[var1] = (byte)(liveKeyStates[var1] * -1);
//#endif
            }
        } else {
            int var2 = 1 << translateKeyCode(var0);
//#if DEV_S40V3A || DEV_V8
            u_i_h |= var2;
            u_i_f &= ~var2;
//#elif DEV_S40V51MB || DEV_S40V5600KB
            u_i_i |= var2;
            u_i_g &= ~var2;
//#elif DEV_F480 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_X1
            u_i_k |= var2;
            u_i_i &= ~var2;
//#elif CFG_screenWidth_400
            k_i_fm |= var2;
            k_i_fk &= ~var2;
//#elif CFG_hasModuleRemapTables
            u_i_m |= var2;
            u_i_k &= ~var2;
//#elif DEV_Z140V || DEV_ZV10
            u_i_j |= var2;
            u_i_h &= ~var2;
//#else
            releasedSinceFrameMask |= var2;
            heldMask &= ~var2;
//#endif
        }
    }

//#if DEV_C702 || DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
    public static void mapKey(boolean var0, int var1, int var2) {
        Integer var3 = new Integer(var1);
        Hashtable var4 = u_hashtable_a;
        if ((Integer)u_hashtable_a.get(var3) != null) {
            var4.remove(var3);
//#elif DEV_KU990
    private static void km_c_513() {
        if (DeviceConfig.trackKeyHoldFrames) {
            for (int var0 = 0; var0 < 24; var0++) {
                k_ab_s[var0] = k_ab_t[var0];
                if (k_ab_t[var0] != 0) {
                    if (k_ab_t[var0] < 0) {
                        k_ab_t[var0] = 0;
                    } else if (k_ab_t[var0] < 126) {
                        k_ab_t[var0]++;
                        if (var0 >= 18) {
                            k_ab_t[var0] = (byte)(k_ab_t[var0] * -1);
                        }
                    }
                }
            }
        } else {
            k_i_fh = k_i_fl;
            k_i_fi = k_i_fm;
            k_i_fj = k_i_fk;
            k_i_fl = 0;
            k_i_fm = 0;
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
    public static void mapKey(boolean var0, int var1, int var2) {
        Integer var3 = new Integer(var1);
        Hashtable var4 = k_hashtable_a;
        if ((Integer)k_hashtable_a.get(var3) != null) {
            var4.remove(var3);
//#else
    private static void updateKeyStates() {
        if (DeviceConfig.trackKeyHoldFrames) {
            for (int var0 = 0; var0 < 24; var0++) {
                frameKeyStates[var0] = liveKeyStates[var0];
                if (liveKeyStates[var0] != 0) {
                    if (liveKeyStates[var0] < 0) {
                        liveKeyStates[var0] = 0;
                    } else if (liveKeyStates[var0] < 126) {
                        liveKeyStates[var0]++;
                        if (var0 >= 18) {
                            liveKeyStates[var0] = (byte)(liveKeyStates[var0] * -1);
                        }
                    }
                }
            }
        } else {
            justPressedMask = pressedSinceFrameMask;
            justReleasedMask = releasedSinceFrameMask;
            heldKeyMask = heldMask;
            pressedSinceFrameMask = 0;
            releasedSinceFrameMask = 0;
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        var4.put(var3, new Integer(var2));
//#elif DEV_KU990
        if (k_i_fo > 0) {
            if (DeviceConfig.trackElapsedFrameTime && k_i_fo != Integer.MAX_VALUE) {
                k_i_fo = k_i_fo - frameDeltaMs;
            }

            km_l_654();
        }
    }

    public static void resetKeyMaps() {
        k_hashtable_b = new Hashtable();
        k_hashtable_a = new Hashtable();
    }

    public static void mapKey(boolean var0, int var1, int var2) {
        Hashtable var3 = null;
        Integer var4 = new Integer(var1);
        if (var0) {
            var3 = k_hashtable_b;
        } else {
            var3 = k_hashtable_a;
        }

        if ((Integer)var3.get(var4) != null) {
            var3.remove(var4);
        }

        var3.put(var4, new Integer(var2));
//#else
        if (maybeKeyBlockTimeMs > 0) {
            if (DeviceConfig.trackElapsedFrameTime && maybeKeyBlockTimeMs != Integer.MAX_VALUE) {
                maybeKeyBlockTimeMs = maybeKeyBlockTimeMs - frameDeltaMs;
            }

            clearKeyStates();
        }
    }

    public static void resetKeyMaps() {
        navKeyToLogicalKey = new Hashtable();
        keyCodeToLogicalKey = new Hashtable();
    }

    public static void mapKey(boolean var0, int var1, int var2) {
        Hashtable var3 = null;
        Integer var4 = new Integer(var1);
        if (var0) {
            var3 = navKeyToLogicalKey;
        } else {
            var3 = keyCodeToLogicalKey;
        }

        if ((Integer)var3.get(var4) != null) {
            var3.remove(var4);
        }

        var3.put(var4, new Integer(var2));
//#endif
    }

    private static byte translateKeyCode(int var0) {
//#if CFG_skipNotifyDestroyedOnExit
//#else
        if (DeviceConfig.negateNegativeKeyCodes && var0 < 0) {
            var0 *= -1;
        }

//#endif
        Integer var1 = new Integer(var0);
//#if DEV_C702 || DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
        if (u_hashtable_a == null) {
//#elif CFG_screenWidth_400
        if (k_hashtable_a == null) {
//#else
        if (keyCodeToLogicalKey == null) {
//#endif
            return 0;
        } else {
            Integer var2;
//#if DEV_C702 || DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
            if ((var2 = (Integer)u_hashtable_a.get(var1)) != null) {
//#elif CFG_screenWidth_400
            if ((var2 = (Integer)k_hashtable_a.get(var1)) != null) {
//#else
            if ((var2 = (Integer)keyCodeToLogicalKey.get(var1)) != null) {
//#endif
                return var2.byteValue();
            } else {
//#if DEV_C702 || DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                return (var2 = (Integer)u_hashtable_b.get(var1)) != null ? var2.byteValue() : 0;
//#elif CFG_screenWidth_400
                return (var2 = (Integer)k_hashtable_b.get(var1)) != null ? var2.byteValue() : 0;
//#else
                return (var2 = (Integer)navKeyToLogicalKey.get(var1)) != null ? var2.byteValue() : 0;
//#endif
            }
        }
    }

//#if DEV_S40V3A || DEV_S40V5600KB
    public static void um_h_321() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (u_ab_f != null && u_ab_a != null) {
//#elif DEV_S40V51MB
    public static void um_h_321() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (u_ab_g != null && u_ab_a != null) {
//#elif DEV_S40V6C300
    public static void um_h_323() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (u_ab_f != null && u_ab_a != null) {
//#elif DEV_KU990
    public static void km_l_654() {
        if (DeviceConfig.trackKeyHoldFrames) {
            if (k_ab_s != null && k_ab_t != null) {
//#elif DEV_GS290 || DEV_KP500
    public static void um_h_341() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (k_ab_s != null && k_ab_t != null) {
//#elif DEV_KE970
    public static void um_h_317() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (u_ab_f != null && u_ab_a != null) {
//#elif DEV_KM900
    public static void um_h_344() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (k_ab_s != null && k_ab_t != null) {
//#elif DEV_KS360
    public static void um_h_318() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (u_ab_f != null && u_ab_a != null) {
//#elif DEV_V8
    public static void um_h_315() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (u_ab_f != null && u_ab_a != null) {
//#elif DEV_GTM8800
    public static void um_h_345() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (k_ab_s != null && k_ab_t != null) {
//#elif DEV_SGHI900
    public static void um_h_340() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (k_ab_s != null && k_ab_t != null) {
//#elif DEV_S8000
    public static void um_h_346() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (u_ab_f != null && u_ab_a != null) {
//#elif DEV_F480
    public static void um_h_343() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (u_ab_f != null && u_ab_a != null) {
//#elif DEV_Z140V || DEV_ZV10
    public static void um_h_324() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (u_ab_f != null && u_ab_a != null) {
//#elif DEV_C702
    public static void um_h_319() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (u_ab_f != null && u_ab_a != null) {
//#elif CFG_screenHeight_360
    public static void um_h_342() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (u_ab_f != null && u_ab_a != null) {
//#elif DEV_X1
    public static void um_g_337() {
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
            if (u_ab_f != null && u_ab_a != null) {
//#else
    public static void clearKeyStates() {
        if (DeviceConfig.trackKeyHoldFrames) {
            if (frameKeyStates != null && liveKeyStates != null) {
//#endif
                for (int var0 = 0; var0 < 24; var0++) {
//#if DEV_C702 || DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                    u_ab_f[var0] = 0;
                    u_ab_a[var0] = 0;
//#elif DEV_S40V51MB
                    u_ab_g[var0] = 0;
                    u_ab_a[var0] = 0;
//#elif CFG_screenWidth_400
                    k_ab_s[var0] = 0;
                    k_ab_t[var0] = 0;
//#else
                    frameKeyStates[var0] = 0;
                    liveKeyStates[var0] = 0;
//#endif
                }

                return;
            }
        } else {
//#if DEV_S40V3A || DEV_V8
            u_i_c = 0;
            u_i_d = 0;
            u_i_e = 0;
            u_i_f = 0;
            u_i_g = 0;
            u_i_h = 0;
//#elif DEV_S40V51MB || DEV_S40V5600KB
            u_i_d = 0;
            u_i_e = 0;
            u_i_f = 0;
            u_i_g = 0;
            u_i_h = 0;
            u_i_i = 0;
//#elif DEV_F480 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_X1
            u_i_f = 0;
            u_i_g = 0;
            u_i_h = 0;
            u_i_i = 0;
            u_i_j = 0;
            u_i_k = 0;
//#elif CFG_screenWidth_400
            k_i_fh = 0;
            k_i_fi = 0;
            k_i_fj = 0;
            k_i_fk = 0;
            k_i_fl = 0;
            k_i_fm = 0;
//#elif CFG_hasModuleRemapTables
            u_i_h = 0;
            u_i_i = 0;
            u_i_j = 0;
            u_i_k = 0;
            u_i_l = 0;
            u_i_m = 0;
//#elif DEV_Z140V || DEV_ZV10
            u_i_e = 0;
            u_i_f = 0;
            u_i_g = 0;
            u_i_h = 0;
            u_i_i = 0;
            u_i_j = 0;
//#else
            justPressedMask = 0;
            justReleasedMask = 0;
            heldKeyMask = 0;
            heldMask = 0;
            pressedSinceFrameMask = 0;
            releasedSinceFrameMask = 0;
//#endif
        }
    }

    public static boolean isKeyHeld(int var0) {
//#if DEV_S40V3A || DEV_V8
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] > 0 : (u_i_e & 1 << var0) != 0;
//#elif DEV_S40V51MB
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_g[var0] > 0 : (u_i_f & 1 << var0) != 0;
//#elif DEV_S40V5600KB
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] > 0 : (u_i_f & 1 << var0) != 0;
//#elif DEV_F480 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_X1
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] > 0 : (u_i_h & 1 << var0) != 0;
//#elif DEV_KU990
        return DeviceConfig.trackKeyHoldFrames ? k_ab_s[var0] > 0 : (k_i_fj & 1 << var0) != 0;
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
        return DeviceConfig.skipNotifyDestroyedOnExit ? k_ab_s[var0] > 0 : (k_i_fj & 1 << var0) != 0;
//#elif CFG_hasModuleRemapTables
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] > 0 : (u_i_j & 1 << var0) != 0;
//#elif DEV_Z140V || DEV_ZV10
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] > 0 : (u_i_g & 1 << var0) != 0;
//#else
        return DeviceConfig.trackKeyHoldFrames ? frameKeyStates[var0] > 0 : (heldKeyMask & 1 << var0) != 0;
//#endif
    }

    public static int getJustPressedKey() {
//#if CFG_skipNotifyDestroyedOnExit
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
//#else
        if (DeviceConfig.trackKeyHoldFrames) {
//#endif
            int var0 = 24;

            while (--var0 >= 0) {
//#if DEV_C702 || DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                if (u_ab_f[var0] == 1) {
//#elif DEV_S40V51MB
                if (u_ab_g[var0] == 1) {
//#elif CFG_screenWidth_400
                if (k_ab_s[var0] == 1) {
//#else
                if (frameKeyStates[var0] == 1) {
//#endif
                    return var0;
                }
            }

            return -1;
        } else {
//#if DEV_S40V3A || DEV_V8
            if (u_i_c == 0) {
//#elif DEV_S40V51MB || DEV_S40V5600KB
            if (u_i_d == 0) {
//#elif DEV_F480 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_X1
            if (u_i_f == 0) {
//#elif CFG_screenWidth_400
            if (k_i_fh == 0) {
//#elif CFG_hasModuleRemapTables
            if (u_i_h == 0) {
//#elif DEV_Z140V || DEV_ZV10
            if (u_i_e == 0) {
//#else
            if (justPressedMask == 0) {
//#endif
                return -1;
            }

            int var1 = 24;

            while (--var1 >= 0) {
//#if DEV_S40V3A || DEV_V8
                if ((u_i_c & 1 << var1) != 0) {
//#elif DEV_S40V51MB || DEV_S40V5600KB
                if ((u_i_d & 1 << var1) != 0) {
//#elif DEV_F480 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_X1
                if ((u_i_f & 1 << var1) != 0) {
//#elif CFG_screenWidth_400
                if ((k_i_fh & 1 << var1) != 0) {
//#elif CFG_hasModuleRemapTables
                if ((u_i_h & 1 << var1) != 0) {
//#elif DEV_Z140V || DEV_ZV10
                if ((u_i_e & 1 << var1) != 0) {
//#else
                if ((justPressedMask & 1 << var1) != 0) {
//#endif
                    return var1;
                }
            }

            return -1;
        }
    }

    public static int getJustReleasedKey() {
//#if CFG_skipNotifyDestroyedOnExit
        if (DeviceConfig.skipNotifyDestroyedOnExit) {
//#else
        if (DeviceConfig.trackKeyHoldFrames) {
//#endif
            int var0 = 24;

            while (--var0 >= 0) {
//#if DEV_C702 || DEV_F480 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
                if (u_ab_f[var0] < 0) {
//#elif DEV_S40V51MB
                if (u_ab_g[var0] < 0) {
//#elif CFG_screenWidth_400
                if (k_ab_s[var0] < 0) {
//#else
                if (frameKeyStates[var0] < 0) {
//#endif
                    return var0;
                }
            }

            return -1;
        } else {
//#if DEV_S40V3A || DEV_V8
            if (u_i_d == 0) {
//#elif DEV_S40V51MB || DEV_S40V5600KB
            if (u_i_e == 0) {
//#elif DEV_F480 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_X1
            if (u_i_g == 0) {
//#elif CFG_screenWidth_400
            if (k_i_fi == 0) {
//#elif CFG_hasModuleRemapTables
            if (u_i_i == 0) {
//#elif DEV_Z140V || DEV_ZV10
            if (u_i_f == 0) {
//#else
            if (justReleasedMask == 0) {
//#endif
                return -1;
            }

            int var1 = 24;

            while (--var1 >= 0) {
//#if DEV_S40V3A || DEV_V8
                if ((u_i_d & 1 << var1) != 0) {
//#elif DEV_S40V51MB || DEV_S40V5600KB
                if ((u_i_e & 1 << var1) != 0) {
//#elif DEV_F480 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_X1
                if ((u_i_g & 1 << var1) != 0) {
//#elif CFG_screenWidth_400
                if ((k_i_fi & 1 << var1) != 0) {
//#elif CFG_hasModuleRemapTables
                if ((u_i_i & 1 << var1) != 0) {
//#elif DEV_Z140V || DEV_ZV10
                if ((u_i_f & 1 << var1) != 0) {
//#else
                if ((justReleasedMask & 1 << var1) != 0) {
//#endif
                    return var1;
                }
            }

            return -1;
        }
    }

    public static boolean isKeyJustPressed(int var0) {
//#if DEV_S40V3A || DEV_V8
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] == 1 : (u_i_c & 1 << var0) != 0;
//#elif DEV_S40V51MB
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_g[var0] == 1 : (u_i_d & 1 << var0) != 0;
//#elif DEV_S40V5600KB
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] == 1 : (u_i_d & 1 << var0) != 0;
//#elif DEV_F480 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_X1
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] == 1 : (u_i_f & 1 << var0) != 0;
//#elif DEV_KU990
        return DeviceConfig.trackKeyHoldFrames ? k_ab_s[var0] == 1 : (k_i_fh & 1 << var0) != 0;
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
        return DeviceConfig.skipNotifyDestroyedOnExit ? k_ab_s[var0] == 1 : (k_i_fh & 1 << var0) != 0;
//#elif CFG_hasModuleRemapTables
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] == 1 : (u_i_h & 1 << var0) != 0;
//#elif DEV_Z140V || DEV_ZV10
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] == 1 : (u_i_e & 1 << var0) != 0;
//#else
        return DeviceConfig.trackKeyHoldFrames ? frameKeyStates[var0] == 1 : (justPressedMask & 1 << var0) != 0;
//#endif
    }

    public static boolean isKeyJustReleased(int var0) {
//#if DEV_S40V3A || DEV_V8
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] < 0 : (u_i_d & 1 << var0) != 0;
//#elif DEV_S40V51MB
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_g[var0] < 0 : (u_i_e & 1 << var0) != 0;
//#elif DEV_S40V5600KB
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] < 0 : (u_i_e & 1 << var0) != 0;
//#elif DEV_F480 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_X1
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] < 0 : (u_i_g & 1 << var0) != 0;
//#elif DEV_KU990
        return DeviceConfig.trackKeyHoldFrames ? k_ab_s[var0] < 0 : (k_i_fi & 1 << var0) != 0;
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
        return DeviceConfig.skipNotifyDestroyedOnExit ? k_ab_s[var0] < 0 : (k_i_fi & 1 << var0) != 0;
//#elif CFG_hasModuleRemapTables
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] < 0 : (u_i_i & 1 << var0) != 0;
//#elif DEV_Z140V || DEV_ZV10
        return DeviceConfig.skipNotifyDestroyedOnExit ? u_ab_f[var0] < 0 : (u_i_f & 1 << var0) != 0;
//#else
        return DeviceConfig.trackKeyHoldFrames ? frameKeyStates[var0] < 0 : (justReleasedMask & 1 << var0) != 0;
//#endif
    }

//#if DEV_S40V3A
    static void um_a_154(String var0, int var1, int var2) {
        um_a_148(var0);
        cosTable = (int[])um_a_69(0);
        um_a_69(1);
        closePackStream();
//#elif DEV_S40V51MB || DEV_S40V5600KB
    static void um_a_153(String var0, int var1, int var2) {
        um_a_147(var0);
        cosTable = (int[])um_a_68(0);
        um_a_68(1);
        closePackStream();
//#elif DEV_S40V6C300
    static void um_a_154(String var0, int var1, int var2) {
        um_a_148(var0);
        cosTable = (int[])um_a_69(0);
        um_a_69(1);
        um_i_331();
//#elif DEV_GS290 || DEV_KP500
    static void um_a_150(String var0, int var1, int var2) {
        um_a_143(var0);
        cosTable = (int[])um_a_66(0);
        um_a_66(1);
        closePackStream();
//#elif DEV_KE970
    static void um_a_150(String var0, int var1, int var2) {
        um_a_144(var0);
        cosTable = (int[])um_a_66(0);
        um_a_66(1);
        closePackStream();
//#elif DEV_KM900
    static void um_a_150(String var0, int var1, int var2) {
        um_a_143(var0);
        cosTable = (int[])um_a_66(0);
        um_a_66(1);
        um_i_353();
//#elif DEV_KS360
    static void um_a_150(String var0, int var1, int var2) {
        um_a_144(var0);
        cosTable = (int[])um_a_65(0);
        um_a_65(1);
        closePackStream();
//#elif DEV_V8
    static void um_a_148(String var0, int var1, int var2) {
        um_a_142(var0);
        cosTable = (int[])um_a_65(0);
        um_a_65(1);
        closePackStream();
//#elif DEV_GTM8800
    static void um_a_153(String var0, int var1, int var2) {
        um_a_146(var0);
        cosTable = (int[])um_a_68(0);
        um_a_68(1);
        um_i_354();
//#elif DEV_SGHI900
    static void um_a_152(String var0, int var1, int var2) {
        um_a_145(var0);
        cosTable = (int[])um_a_67(0);
        um_a_67(1);
        um_i_349();
//#elif DEV_S8000
    static void um_a_150(String var0, int var1, int var2) {
        um_a_144(var0);
        cosTable = (int[])um_a_68(0);
        um_a_68(1);
        closePackStream();
//#elif DEV_F480
    static void um_a_154(String var0, int var1, int var2) {
        um_a_148(var0);
        cosTable = (int[])um_a_68(0);
        um_a_68(1);
        closePackStream();
//#elif DEV_Z140V || DEV_ZV10
    static void um_a_155(String var0, int var1, int var2) {
        um_a_149(var0);
        cosTable = (int[])um_a_69(0);
        um_a_69(1);
        closePackStream();
//#elif DEV_C702
    static void um_a_151(String var0, int var1, int var2) {
        um_a_145(var0);
        cosTable = (int[])um_a_67(0);
        um_a_67(1);
        closePackStream();
//#elif DEV_KURARA
    static void um_a_152(String var0, int var1, int var2) {
        um_a_145(var0);
        cosTable = (int[])um_a_66(0);
        um_a_66(1);
        um_i_351();
//#elif DEV_P100
    static void um_a_154(String var0, int var1, int var2) {
        um_a_147(var0);
        cosTable = (int[])um_a_68(0);
        um_a_68(1);
        um_i_351();
//#elif DEV_X1
    static void um_a_155(String var0, int var1, int var2) {
        um_a_149(var0);
        cosTable = (int[])um_a_72(0);
        um_a_72(1);
        closePackStream();
//#else
    static void loadTrigTables(String var0, int var1, int var2) throws Exception {
        openPack(var0);
        if (var1 >= 0) {
            cosTable = (int[])readPackEntryAsArray(var1);
        } else {
            cosTable = null;
        }

        if (var2 >= 0) {
            readPackEntryAsArray(var2);
        }

        closePackStream();
//#endif
    }

    static final int fixedToInt(int var0) {
        return var0 + (FIXED_ONE >> 1) >> DeviceConfig.fixedPointShift;
    }

//#if CFG_skipNotifyDestroyedOnExit
    private static boolean haveSameSign(long var0, long var1) {
//#else
    static final boolean haveSameSign(long var0, long var1) {
//#endif
        return (var0 ^ var1) >= 0L;
//#if CFG_skipNotifyDestroyedOnExit
//#else
    }

    static final void seedRandom(long var0) {
        if (random == null) {
            random = new Random(var0);
        } else {
            random.setSeed(var0);
        }
//#endif
    }

    static int randomRange(int var0, int var1) {
        if (var1 != var0) {
            int var2;
            if ((var2 = random.nextInt()) < 0) {
//#if CFG_skipNotifyDestroyedOnExit
                var2 = -var2;
//#else
                var2 *= -1;
//#endif
            }

            return var0 + var2 % (var1 - var0);
        } else {
            return var1;
        }
    }

    static int cos(int var0) {
        if (var0 < 0) {
//#if CFG_skipNotifyDestroyedOnExit
            var0 = -var0;
//#else
            var0 *= -1;
//#endif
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

    static int tan(int var0) {
        int var1;
//#if CFG_skipNotifyDestroyedOnExit
        return (var1 = cos(var0)) == 0 ? Integer.MAX_VALUE : (cos(ANGLE_90 - var0) << DeviceConfig.fixedPointShift) / var1;
//#else
        if ((var1 = cos(var0)) == 0) {
            return Integer.MAX_VALUE;
        }

        int var2 = var0;
        return (cos(ANGLE_90 - var2) << DeviceConfig.fixedPointShift) / var1;
//#endif
    }

    private static int findAngleForTan(int var0, int var1, int var2) {
        for (int var3 = var0; var3 < var1; var3++) {
            if (tan(var3) <= var2 && var2 < tan(var3 + 1)) {
                return var3;
            }
        }

//#if CFG_skipNotifyDestroyedOnExit
        if (var0 == ANGLE_90 || var1 == ANGLE_90) {
            return ANGLE_90;
        } else {
//#else
        if (var0 != ANGLE_90 && var1 != ANGLE_90) {
//#endif
            return var0 != ANGLE_270 && var1 != ANGLE_270 ? 0 : ANGLE_270;
//#if CFG_skipNotifyDestroyedOnExit
//#else
        } else {
            return ANGLE_90;
//#endif
        }
    }

//#if DEV_S40V3A || DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
    private static int um_a_78(int var0, int var1) {
//#elif DEV_F480 || DEV_GTM8800 || DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000
    private static int um_a_77(int var0, int var1) {
//#elif DEV_KU990
    static int km_d_553(int var0, int var1) {
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KURARA
    private static int um_a_75(int var0, int var1) {
//#elif DEV_KS360 || DEV_V8
    private static int um_a_74(int var0, int var1) {
//#elif DEV_C702 || DEV_SGHI900
    private static int um_a_76(int var0, int var1) {
//#elif DEV_X1
    private static int um_a_81(int var0, int var1) {
//#else
    static int atan2Search(int var0, int var1) {
//#endif
        if (var0 > 0) {
            if (var1 > 0) {
                return findAngleForTan(0, ANGLE_90, var1 * FIXED_ONE / var0);
            } else {
                return var1 == 0 ? 0 : findAngleForTan(ANGLE_270, ANGLE_360, var1 * FIXED_ONE / var0);
            }
        } else if (var0 == 0) {
            if (var1 > 0) {
                return ANGLE_90;
            } else {
                return var1 == 0 ? 0 : ANGLE_270;
            }
        } else if (var1 > 0) {
            return findAngleForTan(ANGLE_90, ANGLE_180, var1 * FIXED_ONE / var0);
        } else {
            return var1 == 0 ? ANGLE_180 : findAngleForTan(ANGLE_180, ANGLE_270, var1 * FIXED_ONE / var0);
        }
    }

    static int atan2(int var0, int var1) {
        if (!DeviceConfig.useAtanLookupTable) {
//#if DEV_S40V3A || DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
            return um_a_78(var0, var1);
//#elif DEV_F480 || DEV_GTM8800 || DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000
            return um_a_77(var0, var1);
//#elif DEV_KU990
            return km_d_553(var0, var1);
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KURARA
            return um_a_75(var0, var1);
//#elif DEV_KS360 || DEV_V8
            return um_a_74(var0, var1);
//#elif DEV_C702 || DEV_SGHI900
            return um_a_76(var0, var1);
//#elif DEV_X1
            return um_a_81(var0, var1);
//#else
            return atan2Search(var0, var1);
//#endif
        }

        if (atanTable == null) {
            atanTable = new int[FIXED_ONE + 1];

            for (int var2 = 0; var2 < FIXED_ONE + 1; var2++) {
//#if DEV_S40V3A || DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
                atanTable[var2] = um_a_78(FIXED_ONE, var2);
//#elif DEV_F480 || DEV_GTM8800 || DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB || DEV_S8000
                atanTable[var2] = um_a_77(FIXED_ONE, var2);
//#elif DEV_KU990
                atanTable[var2] = km_d_553(FIXED_ONE, var2);
//#elif DEV_GS290 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KURARA
                atanTable[var2] = um_a_75(FIXED_ONE, var2);
//#elif DEV_KS360 || DEV_V8
                atanTable[var2] = um_a_74(FIXED_ONE, var2);
//#elif DEV_C702 || DEV_SGHI900
                atanTable[var2] = um_a_76(FIXED_ONE, var2);
//#elif DEV_X1
                atanTable[var2] = um_a_81(FIXED_ONE, var2);
//#else
                atanTable[var2] = atan2Search(FIXED_ONE, var2);
//#endif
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
                    int var3 = var1 * FIXED_ONE / var0;
                    return atanTable[var3];
                } else {
                    int var4 = var0 * FIXED_ONE / var1;
                    return ANGLE_90 - atanTable[var4];
                }
            } else {
//#if CFG_skipNotifyDestroyedOnExit
                var1 = -var1;
//#else
                var1 *= -1;
//#endif
                if (var0 >= var1) {
                    int var5 = var1 * FIXED_ONE / var0;
                    return ANGLE_360 - atanTable[var5];
                } else {
                    int var6 = var0 * FIXED_ONE / var1;
                    return ANGLE_270 + atanTable[var6];
                }
            }
        } else {
//#if CFG_skipNotifyDestroyedOnExit
            var0 = -var0;
//#else
            var0 *= -1;
//#endif
            if (var1 >= 0) {
                if (var0 >= var1) {
                    int var7 = var1 * FIXED_ONE / var0;
                    return ANGLE_180 - atanTable[var7];
                } else {
                    int var8 = var0 * FIXED_ONE / var1;
                    return ANGLE_90 + atanTable[var8];
                }
            } else {
//#if CFG_skipNotifyDestroyedOnExit
                var1 = -var1;
//#else
                var1 *= -1;
//#endif
                if (var0 >= var1) {
                    int var9 = var1 * FIXED_ONE / var0;
                    return ANGLE_180 + atanTable[var9];
                } else {
                    int var10 = var0 * FIXED_ONE / var1;
                    return ANGLE_270 - atanTable[var10];
                }
            }
        }
    }

    static int intersectSegments(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        long var8 = var2 - var0;
        long var9 = var4 - var6;
        int var10;
//#if CFG_skipNotifyDestroyedOnExit
//#else
        int var11;
//#endif
        if (var8 < 0L) {
//#if CFG_skipNotifyDestroyedOnExit
            var2 = var2;
            var10 = var0;
        } else {
//#else
//#endif
            var10 = var2;
//#if CFG_skipNotifyDestroyedOnExit
            var2 = var0;
//#else
            var11 = var0;
        } else {
            var11 = var2;
            var10 = var0;
//#endif
        }

        if (var9 > 0L) {
//#if CFG_skipNotifyDestroyedOnExit
            if (var10 < var6 || var4 < var2) {
//#else
            if (var11 < var6 || var4 < var10) {
//#endif
                return 0;
            }
//#if CFG_skipNotifyDestroyedOnExit
        } else if (var10 < var4 || var6 < var2) {
//#else
        } else if (var11 < var4 || var6 < var10) {
//#endif
            return 0;
        }

//#if CFG_skipNotifyDestroyedOnExit
        long var11 = var3 - var1;
        long var12 = var5 - var7;
        if (var11 < 0L) {
            var2 = var3;
            var3 = var1;
//#else
        long var12 = var3 - var1;
        long var13 = var5 - var7;
        int var14;
        int var15;
        if (var12 < 0L) {
            var14 = var3;
            var15 = var1;
//#endif
        } else {
//#if CFG_skipNotifyDestroyedOnExit
            var3 = var3;
            var2 = var1;
//#else
            var15 = var3;
            var14 = var1;
//#endif
        }

//#if CFG_skipNotifyDestroyedOnExit
        if (var12 > 0L) {
            if (var3 < var7 || var5 < var2) {
//#else
        if (var13 > 0L) {
            if (var15 < var7 || var5 < var14) {
//#endif
                return 0;
            }
//#if CFG_skipNotifyDestroyedOnExit
        } else if (var3 < var5 || var7 < var2) {
//#else
        } else if (var15 < var5 || var7 < var14) {
//#endif
            return 0;
        }

//#if CFG_skipNotifyDestroyedOnExit
        long var13 = var0 - var4;
        long var14 = var1 - var5;
        long var15 = var12 * var13 - var9 * var14;
        long var16;
        if ((var16 = var11 * var9 - var8 * var12) > 0L) {
            if (var15 < 0L || var15 > var16) {
//#else
        long var16 = var0 - var4;
        long var17 = var1 - var5;
        long var18 = var13 * var16 - var9 * var17;
        long var19;
        if ((var19 = var12 * var9 - var8 * var13) > 0L) {
            if (var18 < 0L || var18 > var19) {
//#endif
                return 0;
            }
//#if CFG_skipNotifyDestroyedOnExit
        } else if (var15 > 0L || var15 < var16) {
//#else
        } else if (var18 > 0L || var18 < var19) {
//#endif
            return 0;
        }

//#if CFG_skipNotifyDestroyedOnExit
        long var17 = var8 * var14 - var11 * var13;
        if (var16 > 0L) {
            if (var17 < 0L || var17 > var16) {
//#else
        long var20 = var8 * var17 - var12 * var16;
        if (var19 > 0L) {
            if (var20 < 0L || var20 > var19) {
//#endif
                return 0;
            }
//#if CFG_skipNotifyDestroyedOnExit
        } else if (var17 > 0L || var17 < var16) {
//#else
        } else if (var20 > 0L || var20 < var19) {
//#endif
            return 0;
        }

//#if CFG_skipNotifyDestroyedOnExit
        if (var16 == 0L) {
//#else
        if (var19 == 0L) {
//#endif
            return -1;
        }

//#if CFG_skipNotifyDestroyedOnExit
        long var18;
        long var19 = haveSameSign(var18 = var15 * var8, var16) ? var16 >> 1 : -var16 >> 1;
        intersectionX = (int)(var0 + (var18 + var19) / var16);
        var19 = haveSameSign(var18 = var15 * var11, var16) ? var16 >> 1 : -var16 >> 1;
        intersectionY = (int)(var1 + (var18 + var19) / var16);
//#else
        long var21;
        long var22 = haveSameSign(var21 = var18 * var8, var19) ? var19 >> 1 : -var19 >> 1;
        intersectionX = (int)(var0 + (var21 + var22) / var19);
        var22 = haveSameSign(var21 = var18 * var12, var19) ? var19 >> 1 : -var19 >> 1;
        intersectionY = (int)(var1 + (var21 + var22) / var19);
//#endif
        return 1;
    }

    static int addInt(int var0, int var1) {
        return (int)((long)var0 + var1);
    }

    static int subtractInt(int var0, int var1) {
        return (int)((long)var0 - var1);
    }

    static int fixedMultiply(int var0, int var1) {
        return (int)((long)var0 * var1 + (FIXED_ONE >> 1) >> DeviceConfig.fixedPointShift);
    }

    static int fixedDivide(int var0, int var1) {
        return (int)(((long)var0 << DeviceConfig.fixedPointShift << 1) / var1 + 1L) >> 1;
    }

    static int intersectLineWithRect(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
//#if CFG_skipNotifyDestroyedOnExit
        var6 = var4 + var6;
        var7 = var5 + var7;
//#else
        int var8 = var4;
        int var9 = var4 + var6;
        int var10 = var5;
        int var11 = var5 + var7;
        int var12;
        int var13;
        int var14;
        int var15;
//#endif
        if (var0 - var2 == 0) {
//#if CFG_skipNotifyDestroyedOnExit
            if (var2 < var4 || var2 > var6) {
//#else
            if (var2 < var8 || var2 > var9) {
//#endif
                return 0;
            }

//#if CFG_skipNotifyDestroyedOnExit
            var0 = var2;
            var1 = var5;
            var2 = var2;
            var3 = var7;
//#else
            var12 = var2;
            var13 = var10;
            var14 = var2;
            var15 = var11;
//#endif
        } else {
//#if CFG_skipNotifyDestroyedOnExit
            int var8;
            if ((var8 = fixedDivide(var1 - var3, var0 - var2)) == 0) {
                if (var3 < var5 || var3 > var7) {
//#else
            int var16;
            if ((var16 = fixedDivide(var1 - var3, var0 - var2)) == 0) {
                if (var3 < var10 || var3 > var11) {
//#endif
                    return 0;
                }

//#if CFG_skipNotifyDestroyedOnExit
                var0 = var4;
                var1 = var3;
                var2 = var6;
                var3 = var3;
//#else
                var12 = var8;
                var13 = var3;
                var14 = var9;
                var15 = var3;
//#endif
            } else {
//#if CFG_skipNotifyDestroyedOnExit
                int var9 = -fixedMultiply(var8, var2) + var3;
                var0 = var4;
                if ((var1 = fixedMultiply(var8, var4) + var9) < var5 || var1 > var7) {
                    var1 = var1 < var5 ? var5 : var7;
                    if ((var0 = fixedDivide(var9 - var1, -var8)) < var4 || var0 > var6) {
//#else
                int var17 = -fixedMultiply(var16, var2) + var3;
                var12 = var8;
                if ((var13 = fixedMultiply(var16, var12) + var17) < var10 || var13 > var11) {
                    var13 = var13 < var10 ? var10 : var11;
                    if ((var12 = fixedDivide(var17 - var13, -var16)) < var8 || var12 > var9) {
//#endif
                        return 0;
                    }
                }

//#if CFG_skipNotifyDestroyedOnExit
                var2 = var6;
                if ((var3 = fixedMultiply(var8, var2) + var9) < var5 || var3 > var7) {
                    var3 = var3 < var5 ? var5 : var7;
                    if ((var2 = fixedDivide(var9 - var3, -var8)) < var4 || var2 > var6) {
//#else
                var14 = var9;
                if ((var15 = fixedMultiply(var16, var14) + var17) < var10 || var15 > var11) {
                    var15 = var15 < var10 ? var10 : var11;
                    if ((var14 = fixedDivide(var17 - var15, -var16)) < var8 || var14 > var9) {
//#endif
                        return 0;
                    }
                }
            }
        }

//#if CFG_skipNotifyDestroyedOnExit
        u_aai_a[0][0] = var0;
        u_aai_a[0][1] = var1;
        u_aai_a[1][0] = var2;
        u_aai_a[1][1] = var3;
        return var0 == var2 && var1 == var3 ? 2 : 4;
//#else
        clippedLinePoints[0][0] = var12;
        clippedLinePoints[0][1] = var13;
        clippedLinePoints[1][0] = var14;
        clippedLinePoints[1][1] = var15;
        return var12 == var14 && var13 == var15 ? 2 : 4;
//#endif
    }

//#if DEV_F480 || DEV_S40V3A
    static void um_a_148(String var0) {
        if (u_str_b == null || var0.compareTo(u_str_b) != 0) {
            closePackStream();
            u_str_b = var0;
            u_inputStream_a = getResourceStream(var0);
            u_s_a = (short)readShortLE();
            u_as_a = new short[u_s_b = (short)readShortLE()];
//#elif DEV_S40V51MB || DEV_S40V5600KB
    static void um_a_147(String var0) {
        if (u_str_b == null || var0.compareTo(u_str_b) != 0) {
            closePackStream();
            u_str_b = var0;
            u_inputStream_a = getResourceStream(var0);
            u_s_a = (short)readShortLE();
            u_as_a = new short[u_s_b = (short)readShortLE()];
//#elif DEV_S40V6C300
    static void um_a_148(String var0) {
        if (u_str_b == null || var0.compareTo(u_str_b) != 0) {
            um_i_331();
            u_str_b = var0;
            u_inputStream_a = getResourceStream(var0);
            u_s_a = (short)readShortLE();
            u_as_a = new short[u_s_b = (short)readShortLE()];
//#elif DEV_GS290 || DEV_KP500
    static void um_a_143(String var0) {
        if (u_str_b == null || var0.compareTo(u_str_b) != 0) {
            closePackStream();
            u_str_b = var0;
            u_inputStream_a = getResourceStream(var0);
            u_s_a = (short)readShortLE();
            u_as_a = new short[u_s_b = (short)readShortLE()];
//#elif DEV_KE970 || DEV_KS360 || DEV_S8000
    static void um_a_144(String var0) {
        if (u_str_b == null || var0.compareTo(u_str_b) != 0) {
            closePackStream();
            u_str_b = var0;
            u_inputStream_a = getResourceStream(var0);
            u_s_a = (short)readShortLE();
            u_as_a = new short[u_s_b = (short)readShortLE()];
//#elif DEV_KM900
    static void um_a_143(String var0) {
        if (u_str_b == null || var0.compareTo(u_str_b) != 0) {
            um_i_353();
            u_str_b = var0;
            u_inputStream_a = getResourceStream(var0);
            u_s_a = (short)readShortLE();
            u_as_a = new short[u_s_b = (short)readShortLE()];
//#elif DEV_V8
    static void um_a_142(String var0) {
        if (u_str_b == null || var0.compareTo(u_str_b) != 0) {
            closePackStream();
            u_str_b = var0;
            u_inputStream_a = getResourceStream(var0);
            u_s_a = (short)readShortLE();
            u_as_a = new short[u_s_b = (short)readShortLE()];
//#elif DEV_GTM8800
    static void um_a_146(String var0) {
        if (u_str_b == null || var0.compareTo(u_str_b) != 0) {
            um_i_354();
            u_str_b = var0;
            u_inputStream_a = getResourceStream(var0);
            u_s_a = (short)readShortLE();
            u_as_a = new short[u_s_b = (short)readShortLE()];
//#elif DEV_SGHI900
    static void um_a_145(String var0) {
        if (u_str_b == null || var0.compareTo(u_str_b) != 0) {
            um_i_349();
            u_str_b = var0;
            u_inputStream_a = getResourceStream(var0);
            u_s_a = (short)readShortLE();
            u_as_a = new short[u_s_b = (short)readShortLE()];
//#elif DEV_X1 || DEV_Z140V || DEV_ZV10
    static void um_a_149(String var0) {
        if (u_str_b == null || var0.compareTo(u_str_b) != 0) {
            closePackStream();
            u_str_b = var0;
            u_inputStream_a = getResourceStream(var0);
            u_s_a = (short)readShortLE();
            u_as_a = new short[u_s_b = (short)readShortLE()];
//#elif DEV_C702
    static void um_a_145(String var0) {
        if (u_str_b == null || var0.compareTo(u_str_b) != 0) {
            closePackStream();
            u_str_b = var0;
            u_inputStream_a = getResourceStream(var0);
            u_s_a = (short)readShortLE();
            u_as_a = new short[u_s_b = (short)readShortLE()];
//#elif DEV_KURARA
    static void um_a_145(String var0) {
        if (u_str_b == null || var0.compareTo(u_str_b) != 0) {
            um_i_351();
            u_str_b = var0;
            u_inputStream_a = getResourceStream(var0);
            u_s_a = (short)readShortLE();
            u_as_a = new short[u_s_b = (short)readShortLE()];
//#elif DEV_P100
    static void um_a_147(String var0) {
        if (u_str_b == null || var0.compareTo(u_str_b) != 0) {
            um_i_351();
            u_str_b = var0;
            u_inputStream_a = getResourceStream(var0);
            u_s_a = (short)readShortLE();
            u_as_a = new short[u_s_b = (short)readShortLE()];
//#else
    public static InputStream getResourceStream(String var0) {
        return "".getClass().getResourceAsStream(var0);
    }
//#endif

//#if CFG_skipNotifyDestroyedOnExit
            for (int var1 = 0; var1 < u_s_b; var1++) {
                u_as_a[var1] = (short)readShortLE();
//#else
    static void openPack(String var0) {
        if (currentPackName == null || var0.compareTo(currentPackName) != 0) {
            closePackStream();
            currentPackName = var0;
            packStream = openResource(currentPackName);
            packEntryCount = (short)readShortLE();
            packPartCount = (short)readShortLE();
            packPartFirstEntry = new short[packPartCount];

            for (int var1 = 0; var1 < packPartCount; var1++) {
                packPartFirstEntry[var1] = (short)readShortLE();
//#endif
            }

//#if DEV_S40V3A || DEV_V8
            u_i_m = 0;
//#elif DEV_S40V51MB || DEV_S40V5600KB
            u_i_n = 0;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
            u_i_p = 0;
//#elif CFG_hasModuleRemapTables
            u_i_r = 0;
//#elif DEV_Z140V || DEV_ZV10
            u_i_o = 0;
//#else
            currentPackPart = 0;
//#endif
            readPartOffsets();
        }
    }

//#if DEV_C702 || DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KE970 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1 || DEV_Z140V || DEV_ZV10
    private static InputStream getResourceStream(String var0) {
        var0 = var0;
        return "".getClass().getResourceAsStream(var0);
//#elif DEV_V8
    private static InputStream getResourceStream(String var0) {
        var0 = var0;
        return "".getClass().getResourceAsStream(var0);
    }

    private static void readPartOffsets() {
        int var0;
        if (u_i_m == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_m];
        } else {
            var0 = u_as_a[u_i_m + 1] - u_as_a[u_i_m];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_l = 0;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int um_w_382(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_m != var1) {
            u_i_m = var1;
            closePackStream();
            if (u_i_m == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_142(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_m);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_m == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_142(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_m);
            }
        }

        var0 -= u_as_a[u_i_m];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_l != var1) {
            if (u_i_l > var1) {
                closePackStream();
                if (u_i_m == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_m);
                }
            } else {
                var1 -= u_i_l;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aR = readByte() & 0xFF;
            if (DeviceConfig.hasLzmaCompressedResources && u_i_aR >= 127) {
                u_i_aR -= 127;
                u_z_c = true;
            }

            var0--;
        }

        return var0;
    }

    static byte[] um_a_71(int var0) {
        var0 = um_w_382(var0);
        byte[] var1 = null;
        if (DeviceConfig.hasLzmaCompressedResources && u_z_c) {
            try {
                int var2 = var0;
                InputStream var3 = u_inputStream_a;
                if (DeviceConfig.hasLzmaCompressedResources) {
                    byte[] var4 = new byte[13];
                    byte[] var5 = new byte[var2 - 13];
                    readFullyCounted(var3, var4, 0, 13);
                    readFullyCounted(var3, var5, 0, var2 - 13);
                    int[] var6 = new int[5];

                    for (int var7 = 0; var7 < 5; var7++) {
                        var6[var7] = var4[var7] & 255;
                    }

                    var2 = 0;

                    for (int var8 = 0; var8 < 4; var8++) {
                        var2 += (var4[var8 + 5] & 255) << (var8 << 3);
                    }

                    int var9;
                    int var10 = (var9 = var6[0]) / 45;
                    int var11;
                    int var12 = (var11 = var9 % 45) / 9;
                    int var13 = var11 % 9;
                    var9 = 1846 + (768 << var13 + var12);
                    u_ab_d = new byte[var2];
                    u_as_b = new short[var9];
                    int var14 = var9 << 1;
                    int var15 = var2;
                    byte[] var16 = var5;
                    int var17 = var10;
                    int var18 = var12;
                    var2 = var13;
                    int var19 = var14;
                    int var20 = var16.length;
                    int var21 = 1846 + (768 << var2 + var18);
                    short[] var22 = u_as_b;
                    int var23 = 0;
                    boolean var24 = false;
                    int var25 = 0;
                    int var26 = 1;
                    int var27 = 1;
                    int var28 = 1;
                    int var29 = 1;
                    int var30 = 0;
                    int var31 = (1 << var17) - 1;
                    int var32 = (1 << var18) - 1;
                    if (var19 >= var21 << 1) {
                        for (int var33 = 0; var33 < var21; var33++) {
                            var22[var33] = 1024;
                        }

                        int var34 = var20;
                        u_ab_c = var16;
                        u_i_n = var34;
                        u_i_o = 0;
                        u_j_e = 0L;
                        u_j_d = 4294967295L;

                        for (int var35 = 0; var35 < 5; var35++) {
                            u_j_e = u_j_e << 8 | um_a_60();
                        }

                        while (var30 < var15) {
                            int var36 = var30 & var31;
                            if (lzmaDecodeBit(0 + (var23 << 4) + var36) == 0) {
                                var9 = 1846 + 768 * (((var30 & var32) << var2) + ((var25 & 0xFF) >> 8 - var2));
                                if (var23 < 4) {
                                    var23 = 0;
                                } else if (var23 < 10) {
                                    var23 -= 3;
                                } else {
                                    var23 -= 6;
                                }

                                if (var24) {
                                    byte var37 = u_ab_d[var30 - var26];
                                    byte var38 = var37;
                                    var9 = var9;
                                    int var39 = 1;

                                    do {
                                        int var40 = var38 >> 7 & 1;
                                        var38 = (byte)(var38 << 1);
                                        int var41 = lzmaDecodeBit(var9 + (var40 + 1 << 8) + var39);
                                        var39 = var39 << 1 | var41;
                                        if (var40 != var41) {
                                            while (var39 < 256) {
                                                var39 = var39 << 1 | lzmaDecodeBit(var9 + var39);
                                            }
                                            break;
                                        }
                                    } while (var39 < 256);

                                    var25 = var39 & 0xFF;
                                    var24 = false;
                                } else {
                                    var9 = var9;
                                    var34 = 1;

                                    while ((var34 = var34 << 1 | lzmaDecodeBit(var9 + var34)) < 256) {
                                    }

                                    var25 = var34 & 0xFF;
                                }

                                u_ab_d[var30++] = (byte)var25;
                            } else {
                                var24 = true;
                                int var42;
                                if (lzmaDecodeBit(var23 + 192) == 1) {
                                    if (lzmaDecodeBit(var23 + 204) == 0) {
                                        if (lzmaDecodeBit(240 + (var23 << 4) + var36) == 0) {
                                            var23 = (byte)(var23 < 7 ? 9 : 11);
                                            var25 = u_ab_d[var30 - var26] & 255;
                                            u_ab_d[var30++] = (byte)var25;
                                            continue;
                                        }
                                    } else {
                                        if (lzmaDecodeBit(var23 + 216) == 0) {
                                            var9 = var27;
                                        } else {
                                            if (lzmaDecodeBit(var23 + 228) == 0) {
                                                var9 = var28;
                                            } else {
                                                var9 = var29;
                                                var29 = var28;
                                            }

                                            var28 = var27;
                                        }

                                        var27 = var26;
                                        var26 = var9;
                                    }

                                    var42 = lzmaDecodeLength(1332, var36);
                                    var23 = (byte)(var23 < 7 ? 8 : 11);
                                } else {
                                    var29 = var28;
                                    var28 = var27;
                                    var27 = var26;
                                    var23 = (byte)(var23 < 7 ? 7 : 10);
                                    var42 = lzmaDecodeLength(818, var36);
                                    if ((var9 = lzmaDecodeBitTree(432 + ((var42 < 4 ? var42 : 3) << 6), 6)) < 4) {
                                        var26 = var9;
                                    } else {
                                        var20 = (var9 >> 1) - 1;
                                        var26 = (2 | var9 & 1) << var20;
                                        if (var9 < 14) {
                                            var26 += lzmaDecodeReverseBitTree(var26 + 688 - var9 - 1, var20);
                                        } else {
                                            var9 = var20 - 4;
                                            long var43 = u_j_d;
                                            long var44 = u_j_e;
                                            int var45 = 0;

                                            for (int var46 = var9; var46 > 0; var46--) {
                                                var43 >>= 1;
                                                var45 <<= 1;
                                                if (var44 >= var43) {
                                                    var44 -= var43;
                                                    var45 |= 1;
                                                }

                                                if (var43 < 16777216L) {
                                                    var43 <<= 8;
                                                    var44 = var44 << 8 | um_a_60();
                                                }
                                            }

                                            u_j_d = var43;
                                            u_j_e = var44;
                                            int var47;
                                            var26 = (var47 = var26 + (var45 << 4)) + lzmaDecodeReverseBitTree(802, 4);
                                        }
                                    }

                                    var26++;
                                }

                                int var48 = var42 + 2;

                                while (true) {
                                    var25 = u_ab_d[var30 - var26] & 255;
                                    u_ab_d[var30++] = (byte)var25;
                                    if (--var48 <= 0 || var30 >= var15) {
                                        break;
                                    }
                                }
                            }
                        }
                    }

                    u_as_b = null;
                    u_ab_c = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }
                }

                u_i_l += var0;
                var1 = u_ab_d;
                u_ab_d = null;
            } catch (Exception var49) {
            }
        } else {
            readFully(var1 = new byte[var0], 0, var1.length);
        }

        return var1;
//#else
    private static InputStream openResource(String var0) {
        InputStream var1;
        if (DeviceConfig.readResourcesFromRecordStore && !var0.startsWith("/")) {
            var1 = openRmsAsStream(var0);
        } else if (DeviceConfig.cacheResourcesInMemory) {
            if (resourceIdByName == null) {
                resourceIdByName = new Hashtable();
                resourceSizeByName = new Hashtable();

                try {
                    packStream = getResourceStream("/999");
                    int var2;
                    resourceCache = new byte[var2 = readIntLE()][];

                    for (int var3 = 0; var3 < var2; var3++) {
                        byte[] var4 = new byte[readIntLE()];
                        packStream.read(var4);
                        String var5 = new String(var4);
                        int var6 = readIntLE();
                        resourceIdByName.put("/" + var5, new Integer(var3));
                        resourceSizeByName.put("/" + var5, new Integer(var6));
                    }

                    closePackStream();
                } catch (Exception var7) {
                }
            }

            int var8 = ((Integer)resourceIdByName.get(var0)).intValue();
            if (resourceCache[var8] == null) {
                int var9 = ((Integer)resourceSizeByName.get(var0)).intValue();
                resourceCache[var8] = new byte[var9];

                try {
                    packStream = getResourceStream(var0);
                    packStream.read(resourceCache[var8]);
                    packStream.close();
                    packStream = null;
                } catch (Exception var10) {
                    new StringBuffer().append("   Exception while reading file to cache : ").append(var0);
                }
            }

            var1 = new ByteArrayInputStream(resourceCache[var8]);
        } else {
            var1 = getResourceStream(var0);
        }

        return var1;
//#endif
    }

//#if DEV_S40V3A
    private static void readPartOffsets() {
        int var0;
        if (u_i_m == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_m];
        } else {
            var0 = u_as_a[u_i_m + 1] - u_as_a[u_i_m];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_l = 0;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int um_w_389(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_m != var1) {
            u_i_m = var1;
            closePackStream();
            if (u_i_m == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_148(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_m);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_m == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_148(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_m);
            }
        }

        var0 -= u_as_a[u_i_m];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_l != var1) {
            if (u_i_l > var1) {
                closePackStream();
                if (u_i_m == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_m);
                }
            } else {
                var1 -= u_i_l;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aR = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_75(int var0) {
        var0 = um_w_389(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_S40V51MB || DEV_S40V5600KB
    private static void readPartOffsets() {
        int var0;
        if (u_i_n == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_n];
        } else {
            var0 = u_as_a[u_i_n + 1] - u_as_a[u_i_n];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_m = 0;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int um_w_388(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_n != var1) {
            u_i_n = var1;
            closePackStream();
            if (u_i_n == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_147(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_n);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_n == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_147(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_n);
            }
        }

        var0 -= u_as_a[u_i_n];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_m != var1) {
            if (u_i_m > var1) {
                closePackStream();
                if (u_i_n == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_n);
                }
            } else {
                var1 -= u_i_m;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aU = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_74(int var0) {
        var0 = um_w_388(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_S40V6C300
    private static void readPartOffsets() {
        int var0;
        if (u_i_p == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_p];
        } else {
            var0 = u_as_a[u_i_p + 1] - u_as_a[u_i_p];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void um_i_331() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_o = 0;
    }

    static int um_w_390(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_p != var1) {
            u_i_p = var1;
            um_i_331();
            if (u_i_p == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_148(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_p == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_148(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
            }
        }

        var0 -= u_as_a[u_i_p];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_o != var1) {
            if (u_i_o > var1) {
                um_i_331();
                if (u_i_p == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                }
            } else {
                var1 -= u_i_o;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aS = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_75(int var0) {
        var0 = um_w_390(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_KU990
    private static void readPartOffsets() {
        int var0;
        if (currentPackPart == packPartCount - 1) {
            var0 = packEntryCount - packPartFirstEntry[currentPackPart];
        } else {
            var0 = packPartFirstEntry[currentPackPart + 1] - packPartFirstEntry[currentPackPart];
        }

        partEntryOffsets = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            partEntryOffsets[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (packStream != null) {
            try {
                packStream.close();
            } catch (Exception var0) {
            }

            packStream = null;
        }

        packStreamPosition = 0;
        if (DeviceConfig.readResourcesFromRecordStore) {
            rmsPackData = null;
        }

        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int openPackEntry(int var0) {
        int var1 = packPartCount - 1;

        while (var1 >= 0 && packPartFirstEntry[var1] > var0) {
            var1--;
        }

        if (currentPackPart != var1) {
            currentPackPart = var1;
            closePackStream();
            if (currentPackPart == 0) {
                String var2 = currentPackName;
                currentPackName = null;
                openPack(var2);
            } else {
                packStream = openResource(currentPackName + "." + currentPackPart);
                readPartOffsets();
            }
        } else if (packStream == null) {
            if (currentPackPart == 0) {
                String var3 = currentPackName;
                currentPackName = null;
                openPack(var3);
            } else {
                packStream = openResource(currentPackName + "." + currentPackPart);
            }
        }

        var0 -= packPartFirstEntry[currentPackPart];
        int var4 = partEntryOffsets[var0];
        int var5 = partEntryOffsets[var0 + 1] - partEntryOffsets[var0];
        km_b_413(var4);
        isEntryCompressed = false;
        if (var5 > 0) {
            entryTypeId = readByte() & 0xFF;
            if (DeviceConfig.hasLzmaCompressedResources && entryTypeId >= 127) {
                entryTypeId -= 127;
                isEntryCompressed = true;
            }

            var5--;
        }

        return var5;
    }

    static byte[] readPackEntry(int var0) {
        int var1 = openPackEntry(var0);
        byte[] var2 = null;
        if (DeviceConfig.hasLzmaCompressedResources && isEntryCompressed) {
            try {
                decompressLzmaEntry(packStream, var1);
                packStreamPosition += var1;
                var2 = decompressedEntry;
                decompressedEntry = null;
            } catch (Exception var3) {
            }
        } else {
            readFully(var2 = new byte[var1], 0, var2.length);
        }

        return var2;
    }

    static void km_b_413(int var0) {
        if (packStreamPosition != var0) {
            if (packStreamPosition > var0) {
                closePackStream();
                if (currentPackPart == 0) {
                    packStream = openResource(currentPackName);
                } else {
                    packStream = openResource(currentPackName + "." + currentPackPart);
                }
            } else {
                var0 -= packStreamPosition;
            }

            skipPackBytes(var0);
        }
    }

//#elif DEV_GS290 || DEV_KP500
    private static void readPartOffsets() {
        int var0;
        if (u_i_p == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_p];
        } else {
            var0 = u_as_a[u_i_p + 1] - u_as_a[u_i_p];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_o = 0;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int um_w_426(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_p != var1) {
            u_i_p = var1;
            closePackStream();
            if (u_i_p == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_143(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_p == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_143(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
            }
        }

        var0 -= u_as_a[u_i_p];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_o != var1) {
            if (u_i_o > var1) {
                closePackStream();
                if (u_i_p == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                }
            } else {
                var1 -= u_i_o;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aU = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_72(int var0) {
        var0 = um_w_426(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_KE970
    private static void readPartOffsets() {
        int var0;
        if (u_i_r == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_r];
        } else {
            var0 = u_as_a[u_i_r + 1] - u_as_a[u_i_r];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_q = 0;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int um_w_383(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_r != var1) {
            u_i_r = var1;
            closePackStream();
            if (u_i_r == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_144(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_r);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_r == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_144(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_r);
            }
        }

        var0 -= u_as_a[u_i_r];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_q != var1) {
            if (u_i_q > var1) {
                closePackStream();
                if (u_i_r == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_r);
                }
            } else {
                var1 -= u_i_q;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aS = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_72(int var0) {
        var0 = um_w_383(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_KM900
    private static void readPartOffsets() {
        int var0;
        if (u_i_p == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_p];
        } else {
            var0 = u_as_a[u_i_p + 1] - u_as_a[u_i_p];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void um_i_353() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_o = 0;
    }

    static int um_w_428(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_p != var1) {
            u_i_p = var1;
            um_i_353();
            if (u_i_p == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_143(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_p == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_143(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
            }
        }

        var0 -= u_as_a[u_i_p];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_o != var1) {
            if (u_i_o > var1) {
                um_i_353();
                if (u_i_p == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                }
            } else {
                var1 -= u_i_o;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aT = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_72(int var0) {
        var0 = um_w_428(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_KS360
    private static void readPartOffsets() {
        int var0;
        if (u_i_p == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_p];
        } else {
            var0 = u_as_a[u_i_p + 1] - u_as_a[u_i_p];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_o = 0;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int um_w_385(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_p != var1) {
            u_i_p = var1;
            closePackStream();
            if (u_i_p == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_144(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_p == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_144(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
            }
        }

        var0 -= u_as_a[u_i_p];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_o != var1) {
            if (u_i_o > var1) {
                closePackStream();
                if (u_i_p == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                }
            } else {
                var1 -= u_i_o;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aS = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_71(int var0) {
        var0 = um_w_385(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_V8
//#elif DEV_GTM8800
    private static void readPartOffsets() {
        int var0;
        if (u_i_p == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_p];
        } else {
            var0 = u_as_a[u_i_p + 1] - u_as_a[u_i_p];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void um_i_354() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_o = 0;
    }

    static int um_w_430(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_p != var1) {
            u_i_p = var1;
            um_i_354();
            if (u_i_p == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_146(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_p == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_146(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
            }
        }

        var0 -= u_as_a[u_i_p];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_o != var1) {
            if (u_i_o > var1) {
                um_i_354();
                if (u_i_p == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                }
            } else {
                var1 -= u_i_o;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aU = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_74(int var0) {
        var0 = um_w_430(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_SGHI900
    private static void readPartOffsets() {
        int var0;
        if (u_i_p == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_p];
        } else {
            var0 = u_as_a[u_i_p + 1] - u_as_a[u_i_p];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void um_i_349() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_o = 0;
    }

    static int um_w_425(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_p != var1) {
            u_i_p = var1;
            um_i_349();
            if (u_i_p == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_145(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_p == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_145(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
            }
        }

        var0 -= u_as_a[u_i_p];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_o != var1) {
            if (u_i_o > var1) {
                um_i_349();
                if (u_i_p == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                }
            } else {
                var1 -= u_i_o;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aS = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_73(int var0) {
        var0 = um_w_425(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_S8000
    private static void readPartOffsets() {
        int var0;
        if (u_i_p == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_p];
        } else {
            var0 = u_as_a[u_i_p + 1] - u_as_a[u_i_p];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_o = 0;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int um_w_425(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_p != var1) {
            u_i_p = var1;
            closePackStream();
            if (u_i_p == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_144(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_p == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_144(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
            }
        }

        var0 -= u_as_a[u_i_p];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_o != var1) {
            if (u_i_o > var1) {
                closePackStream();
                if (u_i_p == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                }
            } else {
                var1 -= u_i_o;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_j2 = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_74(int var0) {
        var0 = um_w_425(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_F480
    private static void readPartOffsets() {
        int var0;
        if (u_i_p == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_p];
        } else {
            var0 = u_as_a[u_i_p + 1] - u_as_a[u_i_p];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_o = 0;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int um_w_428(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_p != var1) {
            u_i_p = var1;
            closePackStream();
            if (u_i_p == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_148(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_p == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_148(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
            }
        }

        var0 -= u_as_a[u_i_p];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_o != var1) {
            if (u_i_o > var1) {
                closePackStream();
                if (u_i_p == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                }
            } else {
                var1 -= u_i_o;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aV = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_74(int var0) {
        var0 = um_w_428(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_Z140V || DEV_ZV10
    private static void readPartOffsets() {
        int var0;
        if (u_i_o == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_o];
        } else {
            var0 = u_as_a[u_i_o + 1] - u_as_a[u_i_o];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_n = 0;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int um_z_401(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_o != var1) {
            u_i_o = var1;
            closePackStream();
            if (u_i_o == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_149(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_o);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_o == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_149(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_o);
            }
        }

        var0 -= u_as_a[u_i_o];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_n != var1) {
            if (u_i_n > var1) {
                closePackStream();
                if (u_i_o == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_o);
                }
            } else {
                var1 -= u_i_n;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_l2 = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_75(int var0) {
        var0 = um_z_401(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_C702
    private static void readPartOffsets() {
        int var0;
        if (u_i_r == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_r];
        } else {
            var0 = u_as_a[u_i_r + 1] - u_as_a[u_i_r];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_q = 0;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int um_w_385(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_r != var1) {
            u_i_r = var1;
            closePackStream();
            if (u_i_r == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_145(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_r);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_r == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_145(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_r);
            }
        }

        var0 -= u_as_a[u_i_r];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_q != var1) {
            if (u_i_q > var1) {
                closePackStream();
                if (u_i_r == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_r);
                }
            } else {
                var1 -= u_i_q;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aS = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_73(int var0) {
        var0 = um_w_385(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_KURARA
    private static void readPartOffsets() {
        int var0;
        if (u_i_p == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_p];
        } else {
            var0 = u_as_a[u_i_p + 1] - u_as_a[u_i_p];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void um_i_351() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_o = 0;
    }

    static int um_w_429(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_p != var1) {
            u_i_p = var1;
            um_i_351();
            if (u_i_p == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_145(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_p == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_145(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
            }
        }

        var0 -= u_as_a[u_i_p];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_o != var1) {
            if (u_i_o > var1) {
                um_i_351();
                if (u_i_p == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                }
            } else {
                var1 -= u_i_o;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aS = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_72(int var0) {
        var0 = um_w_429(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_P100
    private static void readPartOffsets() {
        int var0;
        if (u_i_p == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_p];
        } else {
            var0 = u_as_a[u_i_p + 1] - u_as_a[u_i_p];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void um_i_351() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_o = 0;
    }

    static int um_w_429(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_p != var1) {
            u_i_p = var1;
            um_i_351();
            if (u_i_p == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_147(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_p == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_147(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
            }
        }

        var0 -= u_as_a[u_i_p];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_o != var1) {
            if (u_i_o > var1) {
                um_i_351();
                if (u_i_p == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                }
            } else {
                var1 -= u_i_o;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_aS = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_74(int var0) {
        var0 = um_w_429(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#elif DEV_X1
    private static void readPartOffsets() {
        int var0;
        if (u_i_p == u_s_b - 1) {
            var0 = u_s_a - u_as_a[u_i_p];
        } else {
            var0 = u_as_a[u_i_p + 1] - u_as_a[u_i_p];
        }

        u_ai_c = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            u_ai_c[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (u_inputStream_a != null) {
            try {
                u_inputStream_a.close();
            } catch (Exception var0) {
            }

            u_inputStream_a = null;
        }

        u_i_o = 0;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int um_x_426(int var0) {
        int var1 = u_s_b - 1;

        while (var1 >= 0 && u_as_a[var1] > var0) {
            var1--;
        }

        if (u_i_p != var1) {
            u_i_p = var1;
            closePackStream();
            if (u_i_p == 0) {
                String var2 = u_str_b;
                u_str_b = null;
                um_a_149(var2);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                readPartOffsets();
            }
        } else if (u_inputStream_a == null) {
            if (u_i_p == 0) {
                String var3 = u_str_b;
                u_str_b = null;
                um_a_149(var3);
            } else {
                u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
            }
        }

        var0 -= u_as_a[u_i_p];
        var1 = u_ai_c[var0];
        var0 = u_ai_c[var0 + 1] - u_ai_c[var0];
        var1 = var1;
        if (u_i_o != var1) {
            if (u_i_o > var1) {
                closePackStream();
                if (u_i_p == 0) {
                    u_inputStream_a = getResourceStream(u_str_b);
                } else {
                    u_inputStream_a = getResourceStream(u_str_b + "." + u_i_p);
                }
            } else {
                var1 -= u_i_o;
            }

            skipPackBytes(var1);
        }

        u_z_c = false;
        if (var0 > 0) {
            u_i_j2 = readByte() & 0xFF;
            var0--;
        }

        return var0;
    }

    static byte[] um_a_78(int var0) {
        var0 = um_x_426(var0);
        byte[] var1 = null;
        readFully((byte[])(var1 = new byte[var0]), 0, var1.length);
        return (byte[])var1;
    }

//#else
    private static void readPartOffsets() {
        int var0;
        if (currentPackPart == packPartCount - 1) {
            var0 = packEntryCount - packPartFirstEntry[currentPackPart];
        } else {
            var0 = packPartFirstEntry[currentPackPart + 1] - packPartFirstEntry[currentPackPart];
        }

        partEntryOffsets = new int[var0 + 1];

        for (int var1 = 0; var1 < var0 + 1; var1++) {
            partEntryOffsets[var1] = readIntLE();
        }
    }

    static void closePackStream() {
        if (packStream != null) {
            try {
                packStream.close();
            } catch (Exception var0) {
            }

            packStream = null;
        }

        packStreamPosition = 0;
        if (DeviceConfig.readResourcesFromRecordStore) {
            rmsPackData = null;
        }

        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    static int openPackEntry(int var0) {
        int var1 = packPartCount - 1;

        while (var1 >= 0 && packPartFirstEntry[var1] > var0) {
            var1--;
        }

        if (currentPackPart != var1) {
            currentPackPart = var1;
            closePackStream();
            if (currentPackPart == 0) {
                String var2 = currentPackName;
                currentPackName = null;
                openPack(var2);
            } else {
                packStream = openResource(currentPackName + "." + currentPackPart);
                readPartOffsets();
            }
        } else if (packStream == null) {
            if (currentPackPart == 0) {
                String var3 = currentPackName;
                currentPackName = null;
                openPack(var3);
            } else {
                packStream = openResource(currentPackName + "." + currentPackPart);
            }
        }

        var0 -= packPartFirstEntry[currentPackPart];
        int var4 = partEntryOffsets[var0];
        int var5 = partEntryOffsets[var0 + 1] - partEntryOffsets[var0];
        seekPackStream(var4);
        isEntryCompressed = false;
        if (var5 > 0) {
            entryTypeId = readByte() & 0xFF;
            if (DeviceConfig.hasLzmaCompressedResources && entryTypeId >= 127) {
                entryTypeId -= 127;
                isEntryCompressed = true;
            }

            var5--;
        }

        return var5;
    }

    static byte[] readPackEntry(int var0) {
        int var1 = openPackEntry(var0);
        byte[] var2 = null;
        if (DeviceConfig.hasLzmaCompressedResources && isEntryCompressed) {
            try {
                decompressLzmaEntry(packStream, var1);
                packStreamPosition += var1;
                var2 = decompressedEntry;
                decompressedEntry = null;
            } catch (Exception var3) {
            }
        } else {
            readFully(var2 = new byte[var1], 0, var2.length);
        }

        return var2;
    }

    static void seekPackStream(int var0) {
        if (packStreamPosition != var0) {
            if (packStreamPosition > var0) {
                closePackStream();
                if (currentPackPart == 0) {
                    packStream = openResource(currentPackName);
                } else {
                    packStream = openResource(currentPackName + "." + currentPackPart);
                }
            } else {
                var0 -= packStreamPosition;
            }

            skipPackBytes(var0);
        }
    }

//#endif
    static void skipPackBytes(int var0) {
        if (var0 != 0) {
            if (DeviceConfig.readSkipBufferSize == 0) {
//#if DEV_S40V3A || DEV_V8
                u_i_l += var0;
//#elif DEV_S40V51MB || DEV_S40V5600KB
                u_i_m += var0;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
                u_i_o += var0;
//#elif CFG_hasModuleRemapTables
                u_i_q += var0;
//#elif DEV_Z140V || DEV_ZV10
                u_i_n += var0;
//#else
                packStreamPosition += var0;
//#endif

                try {
                    while (var0 > 0) {
//#if CFG_skipNotifyDestroyedOnExit
                        var0 = (int)(var0 - u_inputStream_a.skip(var0));
//#else
                        var0 = (int)(var0 - packStream.skip(var0));
//#endif
                    }
                } catch (Exception var1) {
                }
            } else {
//#if CFG_skipNotifyDestroyedOnExit
                if (u_ab_b == null) {
                    u_ab_b = new byte[DeviceConfig.readSkipBufferSize];
//#else
                if (skipBuffer == null) {
                    skipBuffer = new byte[DeviceConfig.readSkipBufferSize];
//#endif
                }

                while (var0 > DeviceConfig.readSkipBufferSize) {
//#if CFG_skipNotifyDestroyedOnExit
                    readFully(u_ab_b, 0, DeviceConfig.readSkipBufferSize);
//#else
                    readFully(skipBuffer, 0, DeviceConfig.readSkipBufferSize);
//#endif
                    var0 -= DeviceConfig.readSkipBufferSize;
                }

                if (var0 > 0) {
//#if CFG_skipNotifyDestroyedOnExit
                    readFully(u_ab_b, 0, var0);
//#else
                    readFully(skipBuffer, 0, var0);
//#endif
                }
            }
        }
    }

    static int readByte() {
        int var0 = 0;

        try {
//#if CFG_skipNotifyDestroyedOnExit
            var0 = u_inputStream_a.read();
//#else
            var0 = packStream.read();
//#endif
        } catch (Exception var1) {
        }

//#if DEV_S40V3A || DEV_V8
        u_i_l++;
//#elif DEV_S40V51MB || DEV_S40V5600KB
        u_i_m++;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
        u_i_o++;
//#elif CFG_hasModuleRemapTables
        u_i_q++;
//#elif DEV_Z140V || DEV_ZV10
        u_i_n++;
//#else
        packStreamPosition++;
//#endif
        return var0;
    }

    static int readShortLE() {
        return readByte() & 0xFF | (readByte() & 0xFF) << 8;
    }

    static int readIntLE() {
        return readByte() & 0xFF | (readByte() & 0xFF) << 8 | (readByte() & 0xFF) << 16 | (readByte() & 0xFF) << 24;
    }

//#if CFG_skipNotifyDestroyedOnExit
    private static int readFully(byte[] var0, int var1, int var2) {
        var1 = 0;
        int var3 = var2;
//#else
    static int readFully(byte[] var0, int var1, int var2) {
        int var3 = var1;
        int var4 = var2;
        int var5 = 0;
//#endif

        try {
//#if CFG_skipNotifyDestroyedOnExit
            while (var3 > 0) {
                int var4 = u_inputStream_a.read(var0, var1, var3);
                var3 -= var4;
                var1 += var4;
//#else
            while (var4 > 0) {
                var5 = packStream.read(var0, var3, var4);
                var4 -= var5;
                var3 += var5;
//#endif
            }
//#if CFG_skipNotifyDestroyedOnExit
        } catch (Exception var5) {
//#else
        } catch (Exception var6) {
//#endif
        }

//#if DEV_S40V3A || DEV_V8
        u_i_l += var2;
//#elif DEV_S40V51MB || DEV_S40V5600KB
        u_i_m += var2;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
        u_i_o += var2;
//#elif CFG_hasModuleRemapTables
        u_i_q += var2;
//#elif DEV_Z140V || DEV_ZV10
        u_i_n += var2;
//#else
        packStreamPosition += var2;
//#endif
        return var2;
    }

//#if DEV_S40V3A
    static Object um_a_69(int var0) {
        um_w_389(var0);
        u_i_n = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_l = u_i_l + u_i_n;
//#elif DEV_S40V51MB || DEV_S40V5600KB
    static Object um_a_68(int var0) {
        um_w_388(var0);
        u_i_o = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_m = u_i_m + u_i_o;
//#elif DEV_S40V6C300
    static Object um_a_69(int var0) {
        um_w_390(var0);
        u_i_q = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_o = u_i_o + u_i_q;
//#elif DEV_GS290 || DEV_KP500
    static Object um_a_66(int var0) {
        um_w_426(var0);
        u_i_q = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_o = u_i_o + u_i_q;
//#elif DEV_KE970
    static Object um_a_66(int var0) {
        um_w_383(var0);
        u_i_s = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_q = u_i_q + u_i_s;
//#elif DEV_KM900
    static Object um_a_66(int var0) {
        um_w_428(var0);
        u_i_q = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_o = u_i_o + u_i_q;
//#elif DEV_KS360
    static Object um_a_65(int var0) {
        um_w_385(var0);
        u_i_q = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_o = u_i_o + u_i_q;
//#elif DEV_V8
    static Object um_a_65(int var0) {
        um_w_382(var0);
        u_i_p = 0;
        Object var1;
        if (DeviceConfig.hasLzmaCompressedResources && u_z_c) {
            byte[] var2 = um_a_71(var0);
            var1 = readTypedArray(new ByteArrayInputStream(var2));
        } else {
            var1 = readTypedArray(u_inputStream_a);
            u_i_l = u_i_l + u_i_p;
        }

//#elif DEV_GTM8800
    static Object um_a_68(int var0) {
        um_w_430(var0);
        u_i_q = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_o = u_i_o + u_i_q;
//#elif DEV_SGHI900
    static Object um_a_67(int var0) {
        um_w_425(var0);
        u_i_q = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_o = u_i_o + u_i_q;
//#elif DEV_S8000
    static Object um_a_68(int var0) {
        um_w_425(var0);
        u_i_q = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_o = u_i_o + u_i_q;
//#elif DEV_F480
    static Object um_a_68(int var0) {
        um_w_428(var0);
        u_i_q = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_o = u_i_o + u_i_q;
//#elif DEV_Z140V || DEV_ZV10
    static Object um_a_69(int var0) {
        um_z_401(var0);
        u_i_p = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_n = u_i_n + u_i_p;
//#elif DEV_C702
    static Object um_a_67(int var0) {
        um_w_385(var0);
        u_i_s = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_q = u_i_q + u_i_s;
//#elif DEV_KURARA
    static Object um_a_66(int var0) {
        um_w_429(var0);
        u_i_q = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_o = u_i_o + u_i_q;
//#elif DEV_P100
    static Object um_a_68(int var0) {
        um_w_429(var0);
        u_i_q = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_o = u_i_o + u_i_q;
//#elif DEV_X1
    static Object um_a_72(int var0) {
        um_x_426(var0);
        u_i_q = 0;
        Object var1 = readTypedArray(u_inputStream_a);
        u_i_o = u_i_o + u_i_q;
//#else
    static Object readPackEntryAsArray(int var0) {
        openPackEntry(var0);
        typedReadByteCount = 0;
        Object var1;
        if (DeviceConfig.hasLzmaCompressedResources && isEntryCompressed) {
            byte[] var2 = readPackEntry(var0);
            var1 = readTypedArray(new ByteArrayInputStream(var2));
        } else {
            var1 = readTypedArray(packStream);
            packStreamPosition = packStreamPosition + typedReadByteCount;
        }

//#endif
        return var1;
    }

    static void loadMimeTypeTable(String var0) {
//#if CFG_skipNotifyDestroyedOnExit
        if (u_aab_a == null) {
            InputStream var1 = u_inputStream_a;
            u_inputStream_a = getResourceStream(var0);
//#else
        if (mimeTypeTable == null) {
            InputStream var1 = packStream;
            packStream = openResource(var0);
//#endif
            int var2;
//#if CFG_skipNotifyDestroyedOnExit
            u_aab_a = new byte[var2 = readByte()][];
//#else
            mimeTypeTable = new byte[var2 = readByte()][];
//#endif

            for (int var3 = 0; var3 < var2; var3++) {
                int var4 = readByte();
//#if CFG_skipNotifyDestroyedOnExit
                u_aab_a[var3] = new byte[var4];
                readFully(u_aab_a[var3], 0, var4);
//#else
                mimeTypeTable[var3] = new byte[var4];
                readFully(mimeTypeTable[var3], 0, var4);
//#endif
            }

            try {
//#if CFG_skipNotifyDestroyedOnExit
                u_inputStream_a.close();
//#else
                packStream.close();
//#endif
            } catch (Exception var5) {
            }

//#if CFG_skipNotifyDestroyedOnExit
            u_inputStream_a = var1;
//#else
            packStream = var1;
//#endif
        }
    }

    static String getMimeType(int var0) {
//#if CFG_skipNotifyDestroyedOnExit
        if (var0 >= u_aab_a.length) {
//#else
        if (var0 >= mimeTypeTable.length) {
//#endif
            return "";
        }

        try {
//#if CFG_skipNotifyDestroyedOnExit
            return new String(u_aab_a[var0], "UTF-8");
//#else
            return new String(mimeTypeTable[var0], "UTF-8");
//#endif
        } catch (Exception var1) {
            return "";
        }
    }

//#if DEV_S40V3A
    static final int um_a_164(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_251(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_274(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_293(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_167(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_253(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_166(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_270(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_276(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_290(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_90(int var0, int var1, int var2, int var3, int var4, int var5) {
        graphics.drawArc(var0, var1, var2, var3, 0, 360);
    }

    static final void um_a_155(String var0, int var1, int var2, int var3) {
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
//#elif DEV_S40V51MB
    static final int um_a_163(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_251(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_274(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_293(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_166(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_253(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_165(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_270(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_276(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_290(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_154(String var0, int var1, int var2, int var3) {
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
//#elif DEV_S40V5600KB
    static final int um_a_163(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_251(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_274(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_293(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_166(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_253(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_165(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_270(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_276(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_290(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_89(int var0, int var1, int var2, int var3, int var4, int var5) {
        graphics.drawArc(var0, var1, var2, var3, 0, 360);
    }

    static final void um_a_154(String var0, int var1, int var2, int var3) {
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
//#elif DEV_S40V6C300
    static final int um_a_163(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_253(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_276(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_295(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_166(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_255(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_165(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_272(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_278(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_292(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_90(int var0, int var1, int var2, int var3, int var4, int var5) {
        graphics.drawArc(var0, var1, var2, var3, 0, 360);
    }

    static final void um_a_155(String var0, int var1, int var2, int var3) {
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
//#elif DEV_KU990
    private static int km_a_85() {
        return lzmaInputPos == lzmaInputLength ? 255 : lzmaInput[lzmaInputPos++] & 0xFF;
    }

    private static void km_a_273(byte[] var0, int var1) {
        lzmaInput = var0;
        lzmaInputLength = var1;
        lzmaInputPos = 0;
        lzmaCode = 0L;
        lzmaRange = 4294967295L;

        for (int var2 = 0; var2 < 5; var2++) {
            lzmaCode = lzmaCode << 8 | km_a_85();
        }
//#elif DEV_GS290 || DEV_KP500
    static final int um_a_159(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_266(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_291(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_310(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_162(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_268(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_161(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_287(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_293(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_307(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_151(String var0, int var1, int var2, int var3) {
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
//#elif DEV_KE970
    static final int um_a_159(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_247(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_270(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_289(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_162(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_249(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_161(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_266(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_272(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_286(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_87(int var0, int var1, int var2, int var3, int var4, int var5) {
        graphics.drawArc(var0, var1, var2, var3, 0, 360);
    }

    static final void um_a_151(String var0, int var1, int var2, int var3) {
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
//#elif DEV_KM900
    static final int um_a_159(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_269(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_294(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_313(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_162(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_271(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_161(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_290(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_296(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_310(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_88(int var0, int var1, int var2, int var3, int var4, int var5) {
        graphics.drawArc(var0, var1, var2, var3, 0, 360);
    }

    static final void um_a_151(String var0, int var1, int var2, int var3) {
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
//#elif DEV_KS360
    static final int um_a_159(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_248(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_271(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_290(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_162(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_250(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_161(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_267(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_273(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_287(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_151(String var0, int var1, int var2, int var3) {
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
//#elif DEV_V8
    private static int um_a_60() {
        return u_i_o == u_i_n ? 255 : u_ab_c[u_i_o++] & 0xFF;
//#elif DEV_GTM8800
    static final int um_a_162(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_271(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_296(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_314(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_165(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_273(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_164(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_292(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_298(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_311(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_154(String var0, int var1, int var2, int var3) {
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
//#elif DEV_SGHI900
    static final int um_a_161(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_265(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_290(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_309(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_164(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_267(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_163(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_286(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_292(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_306(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_153(String var0, int var1, int var2, int var3) {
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
//#elif DEV_S8000
    static final int um_a_159(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_269(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_293(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_313(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_162(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_271(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_161(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_289(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_295(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_310(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_151(String var0, int var1, int var2, int var3) {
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
//#elif DEV_F480
    static final int um_a_163(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_268(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_293(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_312(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_166(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_270(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_165(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_289(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_295(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_309(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_155(String var0, int var1, int var2, int var3) {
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
//#elif DEV_Z140V || DEV_ZV10
    static final int um_a_164(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_253(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_276(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_295(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_167(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_255(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_166(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_272(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_278(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_292(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_90(int var0, int var1, int var2, int var3, int var4, int var5) {
        graphics.drawArc(var0, var1, var2, var3, 0, 360);
    }

    static final void um_a_156(String var0, int var1, int var2, int var3) {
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
//#elif DEV_C702
    static final int um_a_160(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_249(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_272(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_291(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_163(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_251(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_162(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_268(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_274(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_288(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_88(int var0, int var1, int var2, int var3, int var4, int var5) {
        graphics.drawArc(var0, var1, var2, var3, 0, 360);
    }

    static final void um_a_152(String var0, int var1, int var2, int var3) {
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
//#elif DEV_KURARA
    static final int um_a_161(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_266(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_291(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_311(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_164(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_268(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_163(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_287(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_293(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_308(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_153(String var0, int var1, int var2, int var3) {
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
//#elif DEV_P100
    static final int um_a_163(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_267(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_292(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_311(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_166(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_269(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_165(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_288(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_294(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_308(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_155(String var0, int var1, int var2, int var3) {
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
//#elif DEV_X1
    static final int um_a_165(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_269(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_293(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_313(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_168(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_271(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_167(Graphics var0) {
        return var0 != null;
    }

    static final void um_b_254(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_295(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_c_289(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_94(int var0, int var1, int var2, int var3, int var4, int var5) {
        graphics.drawArc(var0, var1, var2, var3, 0, 360);
    }

    static final void um_a_156(String var0, int var1, int var2, int var3) {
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
//#else
    private static int lzmaReadByte() {
        return lzmaInputPos == lzmaInputLength ? 255 : lzmaInput[lzmaInputPos++] & 0xFF;
    }

    private static void initLzmaDecoder(byte[] var0, int var1) {
        lzmaInput = var0;
        lzmaInputLength = var1;
        lzmaInputPos = 0;
        lzmaCode = 0L;
        lzmaRange = 4294967295L;

        for (int var2 = 0; var2 < 5; var2++) {
            lzmaCode = lzmaCode << 8 | lzmaReadByte();
        }
//#endif
    }

//#if DEV_S40V3A
    static final void um_a_173(Graphics var0, Image var1, int var2, int var3, int var4) {
        try {
            var0.drawImage(var1, var2, var3, 20);
        } catch (Exception var5) {
        }
    }

    static final void um_a_177(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var3 + 0 >= var0.getWidth()) {
                var3 += var0.getWidth() - (var3 + 0);
            }

            if (var4 + 0 >= var0.getHeight()) {
                var4 += var0.getHeight() - (var4 + 0);
//#elif DEV_S40V51MB || DEV_S40V5600KB
    static final void um_a_172(Graphics var0, Image var1, int var2, int var3, int var4) {
        try {
            var0.drawImage(var1, var2, var3, 20);
        } catch (Exception var5) {
        }
    }

    static final void um_a_176(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var3 + 0 >= var0.getWidth()) {
                var3 += var0.getWidth() - (var3 + 0);
            }

            if (var4 + 0 >= var0.getHeight()) {
                var4 += var0.getHeight() - (var4 + 0);
//#elif DEV_GTM8800 || DEV_P100 || DEV_S40V6C300
    static final void um_a_172(Graphics var0, Image var1, int var2, int var3, int var4) {
        try {
            var0.drawImage(var1, var2, var3, 20);
        } catch (Exception var5) {
        }
    }

    static final void drawRegion(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var1 < 0) {
                var3 += var1;
                var1 = 0;
            }

            if (var1 + var3 >= var0.getWidth()) {
                var3 += var0.getWidth() - (var1 + var3);
            }

            if (var4 + 0 >= var0.getHeight()) {
                var4 += var0.getHeight() - (var4 + 0);
//#elif DEV_KU990
    private static int getStackedState(int var0) {
        long var1 = (lzmaRange >> 11) * lzmaProbabilities[var0];
        if (lzmaCode < var1) {
            lzmaRange = var1;
            lzmaProbabilities[var0] = (short)(lzmaProbabilities[var0] + (2048 - lzmaProbabilities[var0] >> 5));
            if (lzmaRange < 16777216L) {
                lzmaCode = lzmaCode << 8 | km_a_85();
                lzmaRange <<= 8;
            }

            return 0;
        } else {
            lzmaRange -= var1;
            lzmaCode -= var1;
            lzmaProbabilities[var0] = (short)(lzmaProbabilities[var0] - (lzmaProbabilities[var0] >> 5));
            if (lzmaRange < 16777216L) {
                lzmaCode = lzmaCode << 8 | km_a_85();
                lzmaRange <<= 8;
            }

            return 1;
        }
    }

    private static int lzmaDecodeMatchedLiteral(int var0, byte var1) {
        int var2 = 1;

        do {
            int var3 = var1 >> 7 & 1;
            var1 = (byte)(var1 << 1);
            int var4 = getStackedState(var0 + (1 + var3 << 8) + var2);
            var2 = var2 << 1 | var4;
            if (var3 != var4) {
                while (var2 < 256) {
                    var2 = var2 << 1 | getStackedState(var0 + var2);
                }
                break;
            }
        } while (var2 < 256);

        return var2;
    }

    private static int lzmaDecodeByteTree(int var0) {
        int var1 = 1;

        while ((var1 = var1 << 1 | getStackedState(var0 + var1)) < 256) {
        }

        return var1;
    }

    private static int lzmaDecodeBitTree(int var0, int var1) {
        int var2 = 1;

        for (int var3 = var1; var3 > 0; var3--) {
            var2 = (var2 << 1) + getStackedState(var0 + var2);
        }

        return var2 - (1 << var1);
    }

    private static int lzmaDecodeLength(int var0, int var1) {
        if (getStackedState(var0 + 0) == 0) {
            return lzmaDecodeBitTree(var0 + 2 + (var1 << 3), 3);
        } else {
            return getStackedState(var0 + 1) == 0 ? 8 + lzmaDecodeBitTree(var0 + 130 + (var1 << 3), 3) : 16 + lzmaDecodeBitTree(var0 + 258, 8);
        }
    }

    private static int lzmaDecodeReverseBitTree(int var0, int var1) {
        int var2 = 1;
        int var3 = 0;

        for (int var4 = 0; var4 < var1; var4++) {
            int var5 = getStackedState(var0 + var2);
            var2 = (var2 << 1) + var5;
            var3 |= var5 << var4;
        }

        return var3;
    }

    private static int lzmaDecodeDirectBits(int var0) {
        long var1 = lzmaRange;
        long var2 = lzmaCode;
        byte var3 = 0;

        for (int var4 = var0; var4 > 0; var4--) {
            var1 >>= 1;
            var3 = (byte)(var3 << 1);
            if (var2 >= var1) {
                var2 -= var1;
                var3 = (byte)(var3 | 1);
            }

            if (var1 < 16777216L) {
                var1 <<= 8;
                var2 = var2 << 8 | km_a_85();
            }
        }

        lzmaRange = var1;
        lzmaCode = var2;
        return var3;
    }

    private static void lzmaDecode(int var0, int var1, int var2, int var3, byte[] var4, int var5) {
        int var6 = var4.length;
        int var7 = 1846 + (768 << var1 + var2);
        short[] var8 = lzmaProbabilities;
        byte var9 = 0;
        boolean var10 = false;
        int var11 = 0;
        int var12 = 1;
        int var13 = 1;
        int var14 = 1;
        int var15 = 1;
        int var16 = 0;
        int var17 = (1 << var3) - 1;
        int var18 = (1 << var2) - 1;
        int var19 = 0;
        if (var0 >= var7 << 1) {
            for (int var20 = 0; var20 < var7; var20++) {
                var8[var20] = 1024;
            }

            km_a_273(var4, var6);

            while (var16 < var5) {
                int var21 = var16 & var17;
                if (getStackedState(0 + (var9 << 4) + var21) == 0) {
                    int var22 = 1846 + 768 * (((var16 & var18) << var1) + ((var11 & 0xFF) >> 8 - var1));
                    if (var9 < 4) {
                        var9 = 0;
                    } else if (var9 < 10) {
                        var9 = (byte)(var9 - 3);
                    } else {
                        var9 = (byte)(var9 - 6);
                    }

                    if (var10) {
                        byte var23 = decompressedEntry[var16 - var12];
                        var11 = lzmaDecodeMatchedLiteral(var22, var23) & 0xFF;
                        var10 = false;
                    } else {
                        var11 = lzmaDecodeByteTree(var22) & 0xFF;
                    }

                    decompressedEntry[var16++] = (byte)var11;
                } else {
                    var10 = true;
                    if (getStackedState(192 + var9) == 1) {
                        if (getStackedState(204 + var9) == 0) {
                            if (getStackedState(240 + (var9 << 4) + var21) == 0) {
                                var9 = (byte)(var9 < 7 ? 9 : 11);
                                var11 = decompressedEntry[var16 - var12] & 255;
                                decompressedEntry[var16++] = (byte)var11;
                                continue;
                            }
                        } else {
                            int var24;
                            if (getStackedState(216 + var9) == 0) {
                                var24 = var13;
                            } else {
                                if (getStackedState(228 + var9) == 0) {
                                    var24 = var14;
                                } else {
                                    var24 = var15;
                                    var15 = var14;
                                }

                                var14 = var13;
                            }

                            var13 = var12;
                            var12 = var24;
                        }

                        var19 = lzmaDecodeLength(1332, var21);
                        var9 = (byte)(var9 < 7 ? 8 : 11);
                    } else {
                        var15 = var14;
                        var14 = var13;
                        var13 = var12;
                        var9 = (byte)(var9 < 7 ? 7 : 10);
                        var19 = lzmaDecodeLength(818, var21);
                        int var25;
                        if ((var25 = lzmaDecodeBitTree(432 + ((var19 < 4 ? var19 : 3) << 6), 6)) >= 4) {
                            int var26 = (var25 >> 1) - 1;
                            var12 = (2 | var25 & 1) << var26;
                            if (var25 < 14) {
                                var12 += lzmaDecodeReverseBitTree(688 + var12 - var25 - 1, var26);
                            } else {
                                int var27;
                                var12 = (var27 = var12 + (lzmaDecodeDirectBits(var26 - 4) << 4)) + lzmaDecodeReverseBitTree(802, 4);
                            }
                        } else {
                            var12 = var25;
                        }

                        var12++;
                    }

                    var19 += 2;

                    while (true) {
                        var11 = decompressedEntry[var16 - var12] & 255;
                        decompressedEntry[var16++] = (byte)var11;
                        if (--var19 <= 0 || var16 >= var5) {
                            break;
                        }
                    }
                }
            }
        }
    }

    private static void decompressLzmaEntry(InputStream var0, int var1) throws Exception {
        if (DeviceConfig.hasLzmaCompressedResources) {
            byte[] var2 = new byte[13];
            byte[] var3 = new byte[var1 - 13];
            readFullyCounted(var0, var2, 0, 13);
            readFullyCounted(var0, var3, 0, var1 - 13);
            int[] var4 = new int[5];

            for (int var5 = 0; var5 < 5; var5++) {
                var4[var5] = var2[var5] & 255;
            }

            int var6 = 0;

            for (int var7 = 0; var7 < 4; var7++) {
                var6 += (var2[var7 + 5] & 255) << (var7 << 3);
            }

            int var8;
            int var9 = (var8 = var4[0]) / 45;
            int var10;
            int var11 = (var10 = var8 % 45) / 9;
            int var12 = var10 % 9;
            int var13 = 1846 + (768 << var12 + var11);
            decompressedEntry = new byte[var6];
            lzmaProbabilities = new short[var13];
            lzmaDecode(var13 * 2, var12, var11, var9, var3, var6);
            lzmaProbabilities = null;
            lzmaInput = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
    }

    static final void setColorRgb(int var0, int var1, int var2) {
        graphics.setColor(0xFF000000 | var0 << 16 | var1 << 8 | var2);
    }

    static final void setColorRgbPlain(int var0, int var1, int var2) {
        graphics.setColor(var0 << 16 | var1 << 8 | var2);
    }

    static final int getClipX(Graphics var0) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? AnimatedSprite.softwareClipX : var0.getClipX();
    }

    static final int getClipY(Graphics var0) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? AnimatedSprite.softwareClipY : var0.getClipY();
    }

    static final int getClipWidth(Graphics var0) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? AnimatedSprite.softwareClipWidth : var0.getClipWidth();
    }

    static final int getClipHeight(Graphics var0) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? AnimatedSprite.softwareClipHeight : var0.getClipHeight();
    }

    static final void clipRect(Graphics var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.softwareClipWidth = AnimatedSprite.softwareClipWidth + AnimatedSprite.softwareClipX;
            AnimatedSprite.softwareClipHeight = AnimatedSprite.softwareClipHeight + AnimatedSprite.softwareClipY;
            var3 += var1;
            var4 += var2;
            AnimatedSprite.softwareClipX = AnimatedSprite.softwareClipX > var1 ? AnimatedSprite.softwareClipX : var1;
            AnimatedSprite.softwareClipY = AnimatedSprite.softwareClipY > var2 ? AnimatedSprite.softwareClipY : var2;
            AnimatedSprite.softwareClipWidth = AnimatedSprite.softwareClipWidth < var3 ? AnimatedSprite.softwareClipWidth : var3;
            AnimatedSprite.softwareClipHeight = AnimatedSprite.softwareClipHeight < var4 ? AnimatedSprite.softwareClipHeight : var4;
            AnimatedSprite.softwareClipWidth = AnimatedSprite.softwareClipWidth - AnimatedSprite.softwareClipX;
            AnimatedSprite.softwareClipHeight = AnimatedSprite.softwareClipHeight - AnimatedSprite.softwareClipY;
        } else {
            var0.clipRect(var1, var2, var3, var4);
        }
    }

    static final void setClip(Graphics var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
            var1 = AnimatedSprite.scaleX(var1);
            var2 = AnimatedSprite.scaleY(var2);
            var3 = AnimatedSprite.scaleX(var3);
            var4 = AnimatedSprite.scaleY(var4);
        }

        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.softwareClipX = var1;
            AnimatedSprite.softwareClipY = var2;
            AnimatedSprite.softwareClipWidth = var3;
            AnimatedSprite.softwareClipHeight = var4;
        } else {
            var0.setClip(var1, var2, var3, var4);
            if (DeviceConfig.clipRectAfterSetClip) {
                var0.clipRect(var1, var2, var3, var4);
            }
        }
    }

    static final boolean hasDrawTarget(Graphics var0) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? true : var0 != null;
    }

    static final void drawLine(int var0, int var1, int var2, int var3) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.drawLineInBuffer(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                AnimatedSprite.maybeSoftwareFrameBufferStride,
                var0,
                var1,
                var2,
                var3,
                0xFF000000 | graphics.getColor()
            );
        } else {
            if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
                var0 = AnimatedSprite.scaleX(var0);
                var1 = AnimatedSprite.scaleY(var1);
                var2 = AnimatedSprite.scaleX(var2);
                var3 = AnimatedSprite.scaleY(var3);
            }

            if (DeviceConfig.maybeSortLineEndpointsByY && var1 > var3) {
                int var4 = var0;
                var0 = var2;
                var2 = var4;
                var4 = var1;
                var1 = var3;
                var3 = var4;
            }

            graphics.drawLine(var0, var1, var2, var3);
        }
    }

    static final void fillRect(Graphics var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
            var1 = AnimatedSprite.scaleX(var1);
            var2 = AnimatedSprite.scaleY(var2);
            var3 = AnimatedSprite.scaleX(var3);
            var4 = AnimatedSprite.scaleY(var4);
        }

        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.fillRectInBuffer(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                AnimatedSprite.maybeSoftwareFrameBufferStride,
                var1,
                var2,
                var3,
                var4,
                0xFF000000 | var0.getColor()
            );
        } else if (DeviceConfig.maybeFillAlphaRectViaImage) {
            Image var5;
            Graphics var6;
            (var6 = (var5 = Image.createImage(var3, var4)).getGraphics()).setColor(var0.getColor());
            var6.fillRect(0, 0, var3, var4);
            var0.drawImage(var5, var1, var2, 0);
        } else {
            var0.fillRect(var1, var2, var3, var4);
        }
    }

    static final void drawRect(int var0, int var1, int var2, int var3) {
        if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
            var0 = AnimatedSprite.scaleX(var0);
            var1 = AnimatedSprite.scaleY(var1);
            var2 = AnimatedSprite.scaleX(var2);
            var3 = AnimatedSprite.scaleY(var3);
        }

        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.drawRectInBuffer(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                AnimatedSprite.maybeSoftwareFrameBufferStride,
                var0,
                var1,
                var2,
                var3,
                0xFF000000 | graphics.getColor()
            );
        } else {
            graphics.drawRect(var0, var1, var2, var3);
        }
    }

    private static final int nextSegment(int var0) {
        if ((var0 & 2) != 0) {
            int var1;
            var0 = (var1 = var0 & -3) | 64;
        }

        return var0;
    }

    static final void km_a_204(String var0, int var1, int var2, int var3) {
        var3 = nextSegment(var3);
        if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
            var1 = AnimatedSprite.scaleX(var1);
            var2 = AnimatedSprite.scaleY(var2);
        }

        try {
            graphics.drawString(var0, var1, var2, var3);
        } catch (Exception var4) {
        }
    }

    static final void drawImage(Graphics var0, Image var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            int var5 = var1.getWidth();
            int var6 = var1.getHeight();
            if ((var4 & 8) == 8) {
                var2 -= var5;
            } else if ((var4 & 1) == 1) {
                var2 -= var5 >> 1;
            }

            if ((var4 & 32) == 32) {
                var3 -= var6;
            } else if ((var4 & 2) == 2) {
                var3 -= var6 >> 1;
            }

            int[] var7;
            int var8 = (var7 = AnimatedSprite.getSharedDecodeBuffer(null)).length / var5;

            for (int var9 = 0; var8 != 0; var9 += var8) {
                var8 = var8 < var6 - var9 ? var8 : var6 - var9;
                getRgb(var1, var7, 0, var5, 0, var9, var5, var8);
                int var10 = var3 + var9;
                int var11 = var8;
                int var12 = var5;
                int var13 = var10;
                int var14 = var2;
                int var15 = var5;
                int[] var16 = var7;
                drawRgb(var0, var16, 0, var15, var14, var13, var12, var11, false, true, 0);
            }
        } else {
            try {
                var0.drawImage(var1, var2, var3, var4);
            } catch (Exception var17) {
            }
        }
    }

    static final void drawRegion(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var1 < 0) {
                var3 += var1;
                var1 = 0;
            }

            if (var1 + var3 >= var0.getWidth()) {
                var3 += var0.getWidth() - (var1 + var3);
            }

            if (var2 < 0) {
                var4 += var2;
                var2 = 0;
            }

            if (var2 + var4 >= var0.getHeight()) {
                var4 += var0.getHeight() - (var2 + var4);
//#elif DEV_GS290 || DEV_KP500
    static final void um_a_169(Graphics var0, Image var1, int var2, int var3, int var4) {
        try {
            var0.drawImage(var1, var2, var3, 20);
        } catch (Exception var5) {
        }
    }

    static final void um_a_173(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var3 + 0 >= var0.getWidth()) {
                var3 += var0.getWidth() - (var3 + 0);
            }

            if (var4 + 0 >= var0.getHeight()) {
                var4 += var0.getHeight() - (var4 + 0);
//#elif CFG_screenHeight_304
    static final void um_a_168(Graphics var0, Image var1, int var2, int var3, int var4) {
        try {
            var0.drawImage(var1, var2, var3, 20);
        } catch (Exception var5) {
        }
    }

    static final void drawRegion(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var1 < 0) {
                var3 += var1;
                var1 = 0;
            }

            if (var1 + var3 >= var0.getWidth()) {
                var3 += var0.getWidth() - (var1 + var3);
            }

            if (var4 + 0 >= var0.getHeight()) {
                var4 += var0.getHeight() - (var4 + 0);
//#elif DEV_KM900
    static final void um_a_168(Graphics var0, Image var1, int var2, int var3, int var4) {
        try {
            var0.drawImage(var1, var2, var3, 20);
        } catch (Exception var5) {
        }
    }

    static final void um_a_173(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var3 + 0 >= var0.getWidth()) {
                var3 += var0.getWidth() - (var3 + 0);
            }

            if (var4 + 0 >= var0.getHeight()) {
                var4 += var0.getHeight() - (var4 + 0);
//#elif DEV_V8
    private static int lzmaDecodeBit(int var0) {
        long var1 = (u_j_d >> 11) * u_as_b[var0];
        if (u_j_e < var1) {
            u_j_d = var1;
            u_as_b[var0] = (short)(u_as_b[var0] + (2048 - u_as_b[var0] >> 5));
            if (u_j_d < 16777216L) {
                u_j_e = u_j_e << 8 | um_a_60();
                u_j_d <<= 8;
            }

            return 0;
        } else {
            u_j_d -= var1;
            u_j_e -= var1;
            u_as_b[var0] = (short)(u_as_b[var0] - (u_as_b[var0] >> 5));
            if (u_j_d < 16777216L) {
                u_j_e = u_j_e << 8 | um_a_60();
                u_j_d <<= 8;
            }

            return 1;
        }
    }

    private static int lzmaDecodeBitTree(int var0, int var1) {
        int var2 = 1;

        for (int var3 = var1; var3 > 0; var3--) {
            var2 = (var2 << 1) + lzmaDecodeBit(var0 + var2);
        }

        return var2 - (1 << var1);
    }

    private static int lzmaDecodeLength(int var0, int var1) {
        if (lzmaDecodeBit(var0) == 0) {
            return lzmaDecodeBitTree(var0 + 2 + (var1 << 3), 3);
        } else {
            return lzmaDecodeBit(var0 + 1) == 0 ? 8 + lzmaDecodeBitTree(var0 + 130 + (var1 << 3), 3) : 16 + lzmaDecodeBitTree(var0 + 258, 8);
        }
    }

    private static int lzmaDecodeReverseBitTree(int var0, int var1) {
        int var2 = 1;
        int var3 = 0;

        for (int var4 = 0; var4 < var1; var4++) {
            int var5 = lzmaDecodeBit(var0 + var2);
            var2 = (var2 << 1) + var5;
            var3 |= var5 << var4;
        }

        return var3;
    }

    static final int um_a_157(Graphics var0) {
        return var0.getClipX();
    }

    static final int um_b_245(Graphics var0) {
        return var0.getClipY();
    }

    static final int um_c_268(Graphics var0) {
        return var0.getClipWidth();
    }

    static final int um_d_287(Graphics var0) {
        return var0.getClipHeight();
    }

    static final void um_a_160(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.clipRect(var1, var2, var3, var4);
    }

    static final void um_b_247(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.setClip(var1, var2, var3, var4);
    }

    static final boolean um_a_159(Graphics var0) {
        return var0 != null;
    }

    static final void um_c_264(int var0, int var1, int var2, int var3) {
        graphics.drawLine(var0, var1, var2, var3);
    }

    static final void um_c_270(Graphics var0, int var1, int var2, int var3, int var4) {
        var0.fillRect(var1, var2, var3, var4);
    }

    static final void um_d_284(int var0, int var1, int var2, int var3) {
        graphics.drawRect(var0, var1, var2, var3);
    }

    static final void um_a_86(int var0, int var1, int var2, int var3, int var4, int var5) {
        graphics.drawArc(var0, var1, var2, var3, 0, 360);
    }

    static final void um_a_149(String var0, int var1, int var2, int var3) {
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

    static final void um_a_167(Graphics var0, Image var1, int var2, int var3, int var4) {
        try {
            var0.drawImage(var1, var2, var3, 20);
        } catch (Exception var5) {
        }
    }

    static final void drawRegion(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var1 < 0) {
                var3 += var1;
                var1 = 0;
            }

            if (var1 + var3 >= var0.getWidth()) {
                var3 += var0.getWidth() - (var1 + var3);
            }

            if (var4 + 0 >= var0.getHeight()) {
                var4 += var0.getHeight() - (var4 + 0);
//#elif DEV_SGHI900
    static final void um_a_170(Graphics var0, Image var1, int var2, int var3, int var4) {
        try {
            var0.drawImage(var1, var2, var3, 20);
        } catch (Exception var5) {
        }
    }

    static final void um_a_174(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var3 + 0 >= var0.getWidth()) {
                var3 += var0.getWidth() - (var3 + 0);
            }

            if (var4 + 0 >= var0.getHeight()) {
                var4 += var0.getHeight() - (var4 + 0);
//#elif DEV_C702 || DEV_S8000
    static final void um_a_169(Graphics var0, Image var1, int var2, int var3, int var4) {
        try {
            var0.drawImage(var1, var2, var3, 20);
        } catch (Exception var5) {
        }
    }

    static final void drawRegion(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var1 < 0) {
                var3 += var1;
                var1 = 0;
            }

            if (var1 + var3 >= var0.getWidth()) {
                var3 += var0.getWidth() - (var1 + var3);
            }

            if (var4 + 0 >= var0.getHeight()) {
                var4 += var0.getHeight() - (var4 + 0);
//#elif DEV_F480
    static final void um_a_173(Graphics var0, Image var1, int var2, int var3, int var4) {
        try {
            var0.drawImage(var1, var2, var3, 20);
        } catch (Exception var5) {
        }
    }

    static final void drawRegion(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var1 < 0) {
                var3 += var1;
                var1 = 0;
            }

            if (var1 + var3 >= var0.getWidth()) {
                var3 += var0.getWidth() - (var1 + var3);
            }

            if (var4 + 0 >= var0.getHeight()) {
                var4 += var0.getHeight() - (var4 + 0);
//#elif DEV_X1 || DEV_Z140V || DEV_ZV10
    static final void um_a_174(Graphics var0, Image var1, int var2, int var3, int var4) {
        try {
            var0.drawImage(var1, var2, var3, 20);
        } catch (Exception var5) {
        }
    }

    static final void drawRegion(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var1 < 0) {
                var3 += var1;
                var1 = 0;
            }

            if (var1 + var3 >= var0.getWidth()) {
                var3 += var0.getWidth() - (var1 + var3);
            }

            if (var4 + 0 >= var0.getHeight()) {
                var4 += var0.getHeight() - (var4 + 0);
//#elif DEV_KURARA
    static final void um_a_170(Graphics var0, Image var1, int var2, int var3, int var4) {
        try {
            var0.drawImage(var1, var2, var3, 20);
        } catch (Exception var5) {
        }
    }

    static final void drawRegion(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var1 < 0) {
                var3 += var1;
                var1 = 0;
            }

            if (var1 + var3 >= var0.getWidth()) {
                var3 += var0.getWidth() - (var1 + var3);
            }

            if (var4 + 0 >= var0.getHeight()) {
                var4 += var0.getHeight() - (var4 + 0);
//#else
    private static int lzmaDecodeBit(int var0) {
        long var1 = (lzmaRange >> 11) * lzmaProbabilities[var0];
        if (lzmaCode < var1) {
            lzmaRange = var1;
            lzmaProbabilities[var0] = (short)(lzmaProbabilities[var0] + (2048 - lzmaProbabilities[var0] >> 5));
            if (lzmaRange < 16777216L) {
                lzmaCode = lzmaCode << 8 | lzmaReadByte();
                lzmaRange <<= 8;
            }

            return 0;
        } else {
            lzmaRange -= var1;
            lzmaCode -= var1;
            lzmaProbabilities[var0] = (short)(lzmaProbabilities[var0] - (lzmaProbabilities[var0] >> 5));
            if (lzmaRange < 16777216L) {
                lzmaCode = lzmaCode << 8 | lzmaReadByte();
                lzmaRange <<= 8;
            }

            return 1;
        }
    }

    private static int lzmaDecodeMatchedLiteral(int var0, byte var1) {
        int var2 = 1;

        do {
            int var3 = var1 >> 7 & 1;
            var1 = (byte)(var1 << 1);
            int var4 = lzmaDecodeBit(var0 + (1 + var3 << 8) + var2);
            var2 = var2 << 1 | var4;
            if (var3 != var4) {
                while (var2 < 256) {
                    var2 = var2 << 1 | lzmaDecodeBit(var0 + var2);
                }
                break;
            }
        } while (var2 < 256);

        return var2;
    }

    private static int lzmaDecodeByteTree(int var0) {
        int var1 = 1;

        while ((var1 = var1 << 1 | lzmaDecodeBit(var0 + var1)) < 256) {
        }

        return var1;
    }

    private static int lzmaDecodeBitTree(int var0, int var1) {
        int var2 = 1;

        for (int var3 = var1; var3 > 0; var3--) {
            var2 = (var2 << 1) + lzmaDecodeBit(var0 + var2);
        }

        return var2 - (1 << var1);
    }

    private static int lzmaDecodeLength(int var0, int var1) {
        if (lzmaDecodeBit(var0 + 0) == 0) {
            return lzmaDecodeBitTree(var0 + 2 + (var1 << 3), 3);
        } else {
            return lzmaDecodeBit(var0 + 1) == 0 ? 8 + lzmaDecodeBitTree(var0 + 130 + (var1 << 3), 3) : 16 + lzmaDecodeBitTree(var0 + 258, 8);
        }
    }

    private static int lzmaDecodeReverseBitTree(int var0, int var1) {
        int var2 = 1;
        int var3 = 0;

        for (int var4 = 0; var4 < var1; var4++) {
            int var5 = lzmaDecodeBit(var0 + var2);
            var2 = (var2 << 1) + var5;
            var3 |= var5 << var4;
        }

        return var3;
    }

    private static int lzmaDecodeDirectBits(int var0) {
        long var1 = lzmaRange;
        long var2 = lzmaCode;
        byte var3 = 0;

        for (int var4 = var0; var4 > 0; var4--) {
            var1 >>= 1;
            var3 = (byte)(var3 << 1);
            if (var2 >= var1) {
                var2 -= var1;
                var3 = (byte)(var3 | 1);
            }

            if (var1 < 16777216L) {
                var1 <<= 8;
                var2 = var2 << 8 | lzmaReadByte();
            }
        }

        lzmaRange = var1;
        lzmaCode = var2;
        return var3;
    }

    private static void lzmaDecode(int var0, int var1, int var2, int var3, byte[] var4, int var5) {
        int var6 = var4.length;
        int var7 = 1846 + (768 << var1 + var2);
        short[] var8 = lzmaProbabilities;
        byte var9 = 0;
        boolean var10 = false;
        int var11 = 0;
        int var12 = 1;
        int var13 = 1;
        int var14 = 1;
        int var15 = 1;
        int var16 = 0;
        int var17 = (1 << var3) - 1;
        int var18 = (1 << var2) - 1;
        int var19 = 0;
        if (var0 >= var7 << 1) {
            for (int var20 = 0; var20 < var7; var20++) {
                var8[var20] = 1024;
            }

            initLzmaDecoder(var4, var6);

            while (var16 < var5) {
                int var21 = var16 & var17;
                if (lzmaDecodeBit(0 + (var9 << 4) + var21) == 0) {
                    int var22 = 1846 + 768 * (((var16 & var18) << var1) + ((var11 & 0xFF) >> 8 - var1));
                    if (var9 < 4) {
                        var9 = 0;
                    } else if (var9 < 10) {
                        var9 = (byte)(var9 - 3);
                    } else {
                        var9 = (byte)(var9 - 6);
                    }

                    if (var10) {
                        byte var23 = decompressedEntry[var16 - var12];
                        var11 = lzmaDecodeMatchedLiteral(var22, var23) & 0xFF;
                        var10 = false;
                    } else {
                        var11 = lzmaDecodeByteTree(var22) & 0xFF;
                    }

                    decompressedEntry[var16++] = (byte)var11;
                } else {
                    var10 = true;
                    if (lzmaDecodeBit(192 + var9) == 1) {
                        if (lzmaDecodeBit(204 + var9) == 0) {
                            if (lzmaDecodeBit(240 + (var9 << 4) + var21) == 0) {
                                var9 = (byte)(var9 < 7 ? 9 : 11);
                                var11 = decompressedEntry[var16 - var12] & 255;
                                decompressedEntry[var16++] = (byte)var11;
                                continue;
                            }
                        } else {
                            int var24;
                            if (lzmaDecodeBit(216 + var9) == 0) {
                                var24 = var13;
                            } else {
                                if (lzmaDecodeBit(228 + var9) == 0) {
                                    var24 = var14;
                                } else {
                                    var24 = var15;
                                    var15 = var14;
                                }

                                var14 = var13;
                            }

                            var13 = var12;
                            var12 = var24;
                        }

                        var19 = lzmaDecodeLength(1332, var21);
                        var9 = (byte)(var9 < 7 ? 8 : 11);
                    } else {
                        var15 = var14;
                        var14 = var13;
                        var13 = var12;
                        var9 = (byte)(var9 < 7 ? 7 : 10);
                        var19 = lzmaDecodeLength(818, var21);
                        int var25;
                        if ((var25 = lzmaDecodeBitTree(432 + ((var19 < 4 ? var19 : 3) << 6), 6)) >= 4) {
                            int var26 = (var25 >> 1) - 1;
                            var12 = (2 | var25 & 1) << var26;
                            if (var25 < 14) {
                                var12 += lzmaDecodeReverseBitTree(688 + var12 - var25 - 1, var26);
                            } else {
                                int var27;
                                var12 = (var27 = var12 + (lzmaDecodeDirectBits(var26 - 4) << 4)) + lzmaDecodeReverseBitTree(802, 4);
                            }
                        } else {
                            var12 = var25;
                        }

                        var12++;
                    }

                    var19 += 2;

                    while (true) {
                        var11 = decompressedEntry[var16 - var12] & 255;
                        decompressedEntry[var16++] = (byte)var11;
                        if (--var19 <= 0 || var16 >= var5) {
                            break;
                        }
                    }
                }
            }
        }
    }

    private static void decompressLzmaEntry(InputStream var0, int var1) throws Exception {
        if (DeviceConfig.hasLzmaCompressedResources) {
            byte[] var2 = new byte[13];
            byte[] var3 = new byte[var1 - 13];
            readFullyCounted(var0, var2, 0, 13);
            readFullyCounted(var0, var3, 0, var1 - 13);
            int[] var4 = new int[5];

            for (int var5 = 0; var5 < 5; var5++) {
                var4[var5] = var2[var5] & 255;
            }

            int var6 = 0;

            for (int var7 = 0; var7 < 4; var7++) {
                var6 += (var2[var7 + 5] & 255) << (var7 << 3);
            }

            int var8;
            int var9 = (var8 = var4[0]) / 45;
            int var10;
            int var11 = (var10 = var8 % 45) / 9;
            int var12 = var10 % 9;
            int var13 = 1846 + (768 << var12 + var11);
            decompressedEntry = new byte[var6];
            lzmaProbabilities = new short[var13];
            lzmaDecode(var13 * 2, var12, var11, var9, var3, var6);
            lzmaProbabilities = null;
            lzmaInput = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
    }

    static final void setColorRgb(int var0, int var1, int var2) {
        graphics.setColor(0xFF000000 | var0 << 16 | var1 << 8 | var2);
    }

    static final void setColorRgbPlain(int var0, int var1, int var2) {
        graphics.setColor(var0 << 16 | var1 << 8 | var2);
    }

    static final int getClipX(Graphics var0) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? AnimatedSprite.softwareClipX : var0.getClipX();
    }

    static final int getClipY(Graphics var0) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? AnimatedSprite.softwareClipY : var0.getClipY();
    }

    static final int getClipWidth(Graphics var0) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? AnimatedSprite.softwareClipWidth : var0.getClipWidth();
    }

    static final int getClipHeight(Graphics var0) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? AnimatedSprite.softwareClipHeight : var0.getClipHeight();
    }

    static final void clipRect(Graphics var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.softwareClipWidth = AnimatedSprite.softwareClipWidth + AnimatedSprite.softwareClipX;
            AnimatedSprite.softwareClipHeight = AnimatedSprite.softwareClipHeight + AnimatedSprite.softwareClipY;
            var3 += var1;
            var4 += var2;
            AnimatedSprite.softwareClipX = AnimatedSprite.softwareClipX > var1 ? AnimatedSprite.softwareClipX : var1;
            AnimatedSprite.softwareClipY = AnimatedSprite.softwareClipY > var2 ? AnimatedSprite.softwareClipY : var2;
            AnimatedSprite.softwareClipWidth = AnimatedSprite.softwareClipWidth < var3 ? AnimatedSprite.softwareClipWidth : var3;
            AnimatedSprite.softwareClipHeight = AnimatedSprite.softwareClipHeight < var4 ? AnimatedSprite.softwareClipHeight : var4;
            AnimatedSprite.softwareClipWidth = AnimatedSprite.softwareClipWidth - AnimatedSprite.softwareClipX;
            AnimatedSprite.softwareClipHeight = AnimatedSprite.softwareClipHeight - AnimatedSprite.softwareClipY;
        } else {
            var0.clipRect(var1, var2, var3, var4);
        }
    }

    static final void setClip(Graphics var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
            var1 = AnimatedSprite.scaleX(var1);
            var2 = AnimatedSprite.scaleY(var2);
            var3 = AnimatedSprite.scaleX(var3);
            var4 = AnimatedSprite.scaleY(var4);
        }

        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.softwareClipX = var1;
            AnimatedSprite.softwareClipY = var2;
            AnimatedSprite.softwareClipWidth = var3;
            AnimatedSprite.softwareClipHeight = var4;
        } else {
            var0.setClip(var1, var2, var3, var4);
            if (DeviceConfig.clipRectAfterSetClip) {
                var0.clipRect(var1, var2, var3, var4);
            }
        }
    }

    static final boolean hasDrawTarget(Graphics var0) {
        return DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null ? true : var0 != null;
    }

    static final void drawLine(int var0, int var1, int var2, int var3) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.drawLineInBuffer(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                AnimatedSprite.maybeSoftwareFrameBufferStride,
                var0,
                var1,
                var2,
                var3,
                0xFF000000 | graphics.getColor()
            );
        } else {
            if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
                var0 = AnimatedSprite.scaleX(var0);
                var1 = AnimatedSprite.scaleY(var1);
                var2 = AnimatedSprite.scaleX(var2);
                var3 = AnimatedSprite.scaleY(var3);
            }

            if (DeviceConfig.maybeSortLineEndpointsByY && var1 > var3) {
                int var4 = var0;
                var0 = var2;
                var2 = var4;
                var4 = var1;
                var1 = var3;
                var3 = var4;
            }

            graphics.drawLine(var0, var1, var2, var3);
        }
    }

    static final void fillRect(Graphics var0, int var1, int var2, int var3, int var4) {
        if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
            var1 = AnimatedSprite.scaleX(var1);
            var2 = AnimatedSprite.scaleY(var2);
            var3 = AnimatedSprite.scaleX(var3);
            var4 = AnimatedSprite.scaleY(var4);
        }

        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.fillRectInBuffer(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                AnimatedSprite.maybeSoftwareFrameBufferStride,
                var1,
                var2,
                var3,
                var4,
                0xFF000000 | var0.getColor()
            );
        } else if (DeviceConfig.maybeFillAlphaRectViaImage) {
            Image var5;
            Graphics var6;
            (var6 = (var5 = Image.createImage(var3, var4)).getGraphics()).setColor(var0.getColor());
            var6.fillRect(0, 0, var3, var4);
            var0.drawImage(var5, var1, var2, 0);
        } else {
            var0.fillRect(var1, var2, var3, var4);
        }
    }

    static final void drawRect(int var0, int var1, int var2, int var3) {
        if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
            var0 = AnimatedSprite.scaleX(var0);
            var1 = AnimatedSprite.scaleY(var1);
            var2 = AnimatedSprite.scaleX(var2);
            var3 = AnimatedSprite.scaleY(var3);
        }

        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.drawRectInBuffer(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                AnimatedSprite.maybeSoftwareFrameBufferStride,
                var0,
                var1,
                var2,
                var3,
                0xFF000000 | graphics.getColor()
            );
        } else {
            graphics.drawRect(var0, var1, var2, var3);
        }
    }

    static final void drawArc(int var0, int var1, int var2, int var3, int var4, int var5) {
        if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
            var0 = AnimatedSprite.scaleX(var0);
            var1 = AnimatedSprite.scaleY(var1);
            var2 = AnimatedSprite.scaleX(var2);
            var3 = AnimatedSprite.scaleY(var3);
        }

        graphics.drawArc(var0, var1, var2, var3, var4, var5);
    }

    static final void drawImage(Graphics var0, Image var1, int var2, int var3, int var4) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            int var5 = var1.getWidth();
            int var6 = var1.getHeight();
            if ((var4 & 8) == 8) {
                var2 -= var5;
            } else if ((var4 & 1) == 1) {
                var2 -= var5 >> 1;
            }

            if ((var4 & 32) == 32) {
                var3 -= var6;
            } else if ((var4 & 2) == 2) {
                var3 -= var6 >> 1;
            }

            int[] var7;
            int var8 = (var7 = AnimatedSprite.getSharedDecodeBuffer(null)).length / var5;

            for (int var9 = 0; var8 != 0; var9 += var8) {
                var8 = var8 < var6 - var9 ? var8 : var6 - var9;
                getRgb(var1, var7, 0, var5, 0, var9, var5, var8);
                int var10 = var3 + var9;
                int var11 = var8;
                int var12 = var5;
                int var13 = var10;
                int var14 = var2;
                int var15 = var5;
                int[] var16 = var7;
                drawRgb(var0, var16, 0, var15, var14, var13, var12, var11, false, true, 0);
            }
        } else {
            try {
                var0.drawImage(var1, var2, var3, var4);
            } catch (Exception var17) {
            }
        }
    }

    static final void drawRegion(Image var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        if (DeviceConfig.clipDrawRegionManually) {
            if (var1 < 0) {
                var3 += var1;
                var1 = 0;
            }

            if (var1 + var3 >= var0.getWidth()) {
                var3 += var0.getWidth() - (var1 + var3);
            }

            if (var2 < 0) {
                var4 += var2;
                var2 = 0;
            }

            if (var2 + var4 >= var0.getHeight()) {
                var4 += var0.getHeight() - (var2 + var4);
//#endif
            }

            if (var4 <= 0 || var3 <= 0) {
                return;
            }
        }

        try {
//#if DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_SGHI900
            graphics.drawRegion(var0, 0, 0, var3, var4, var5, var6, var7, 20);
        } catch (Exception var9) {
//#elif DEV_C702 || DEV_F480 || DEV_GTM8800 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_V8 || DEV_X1 || DEV_Z140V || DEV_ZV10
            graphics.drawRegion(var0, var1, 0, var3, var4, var5, var6, var7, 20);
        } catch (Exception var9) {
//#else
            if (!DeviceConfig.emulateDrawRegionViaCreateImage) {
                graphics.drawRegion(var0, var1, var2, var3, var4, var5, var6, var7, var8);
                return;
            }

            Image var9 = Image.createImage(var0, var1, var2, var3, var4, var5);
            graphics.drawImage(var9, var6, var7, var8);
        } catch (Exception var10) {
//#endif
        }
    }

//#if DEV_C702 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300 || DEV_V8 || DEV_Z140V || DEV_ZV10
    static final Image createRgbImage(int[] var0, int var1, int var2, boolean var3) {
        Image var4;
        if (DeviceConfig.forceAlphaInRgbImages) {
            var4 = Image.createRGBImage(var0, var1, var2, true);
        } else {
            var4 = Image.createRGBImage(var0, var1, var2, var3);
//#elif DEV_GS290 || DEV_KP500
    static final Image um_a_212(int[] var0, int var1, int var2, boolean var3) {
        return Image.createRGBImage(var0, var1, var2, var3);
    }

    static final void um_a_171(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_209(var1, var6, var7, var10);
//#elif DEV_KE970
    static final Image um_a_205(int[] var0, int var1, int var2, boolean var3) {
        return Image.createRGBImage(var0, var1, var2, var3);
    }

    static final void um_a_170(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean param8, boolean param9, int var10) { int var9 = param9 ? 1 : 0; int var8 = param8 ? 1 : 0; int[] var15 = null;
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_202(var1, var6, var7, var10);
//#elif DEV_KM900
    static final Image um_a_212(int[] var0, int var1, int var2, boolean var3) {
        return Image.createRGBImage(var0, var1, var2, var3);
    }

    static final void um_a_170(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean param8, boolean param9, int var10) { int var9 = param9 ? 1 : 0; int var8 = param8 ? 1 : 0; int[] var15 = null;
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_209(var1, var6, var7, var10);
//#elif DEV_KS360
    static final Image um_a_206(int[] var0, int var1, int var2, boolean var3) {
        return Image.createRGBImage(var0, var1, var2, var3);
    }

    static final void um_a_170(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_203(var1, var6, var7, var10);
//#elif DEV_GTM8800
    static final Image um_a_216(int[] var0, int var1, int var2, boolean var3) {
        return Image.createRGBImage(var0, var1, var2, var3);
    }

    static final void um_a_174(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean param8, boolean param9, int var10) { int var9 = param9 ? 1 : 0; int var8 = param8 ? 1 : 0; int[] var15 = null;
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_213(var1, var6, var7, var10);
//#elif DEV_SGHI900
    static final Image um_a_212(int[] var0, int var1, int var2, boolean var3) {
        return Image.createRGBImage(var0, var1, var2, var3);
    }

    static final void um_a_172(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean param8, boolean param9, int var10) { int var9 = param9 ? 1 : 0; int var8 = param8 ? 1 : 0; int[] var15 = null;
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_209(var1, var6, var7, var10);
//#elif DEV_S8000
    static final Image um_a_213(int[] var0, int var1, int var2, boolean var3) {
        return Image.createRGBImage(var0, var1, var2, var3);
    }

    static final void um_a_172(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_210(var1, var6, var7, var10);
//#elif DEV_F480 || DEV_X1
    static final Image um_a_216(int[] var0, int var1, int var2, boolean var3) {
        return Image.createRGBImage(var0, var1, var2, var3);
    }

    static final void um_a_176(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_213(var1, var6, var7, var10);
//#elif DEV_KURARA
    static final Image um_a_212(int[] var0, int var1, int var2, boolean var3) {
        return Image.createRGBImage(var0, var1, var2, var3);
    }

    static final void um_a_173(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_209(var1, var6, var7, var10);
//#elif DEV_P100
    static final Image um_a_214(int[] var0, int var1, int var2, boolean var3) {
        return Image.createRGBImage(var0, var1, var2, var3);
    }

    static final void um_a_175(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_211(var1, var6, var7, var10);
//#else
    static final Image createRgbImage(int[] var0, int var1, int var2, boolean var3) {
        Image var4 = null;
        if (DeviceConfig.forceAlphaInRgbImages) {
            var4 = Image.createRGBImage(var0, var1, var2, true);
        } else {
            var4 = Image.createRGBImage(var0, var1, var2, var3);
//#endif
        }

//#if DEV_S40V3A
        return var4;
    }

    static final void um_a_175(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean param8, boolean param9, int var10) { int var9 = param9 ? 1 : 0; int var8 = param8 ? 1 : 0; int[] var15 = null;
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_207(var1, var6, var7, var10);
        }

        boolean var11;
        label63: {
            if (DeviceConfig.clipRgbDrawToScreenManuallyAlt) {
                int var12 = var2 % var3;
                int var13 = var2 / var3;
                var9 = var7;
                var7 = var6;
                var6 = var13;
                int var14 = var12;
                var2 = var3;
                var1 = var1;
                var11 = (var8 != 0);
                var10 = var9;
                var9 = (var7);
                var8 = var5;
                var7 = var4;
                var6 = var6;
                var5 = var14;
                var4 = var2;
                var15 = var1;
                var2 = canvasHeight;
                int var16 = canvasWidth;
                var0 = var0;
                var5 += var6 * var4;
                if (var0 != u_graphics_b && !DeviceConfig.clipRgbDrawToGraphicsClip) {
                    break label63;
                }

                if (var7 < var16 && var7 + var9 > 0 && var8 < var2 && var8 + var10 > 0) {
                    if (DeviceConfig.clipRgbDrawToGraphicsClip) {
                        Graphics var17 = graphics;
                        var6 = graphics.getClipX();
                        var17 = graphics;
                        int var18 = graphics.getClipY();
                        var17 = graphics;
                        int var19 = graphics.getClipWidth();
                        var17 = graphics;
                        int var20 = graphics.getClipHeight();
                        if (var6 >= var16 || var6 + var19 <= 0 || var18 >= var2 || var18 + var20 <= 0) {
                            return;
                        }
                    }

                    if (var7 <= 0) {
                        var5 -= var7;
                        var9 += var7;
                        var7 = 0;
                    }

                    if (var7 + var9 >= var16) {
                        var9 = var16 - var7;
                    }

                    if (var8 + var10 >= var2) {
                        var10 = var2 - var8;
                    }

                    if (var8 <= 0) {
                        var5 -= var8 * var4;
                        var10 += var8;
                        var8 = 0;
                    }
                    break label63;
                }
            } else {
                var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, (var8 != 0));
            }

            return;
        }

        var0.drawRGB(var15, var5, var4, var7, var8, var9, var10, var11);
    }

    public static void um_c_263(int var0) {
//#elif DEV_S40V51MB || DEV_S40V5600KB
        return var4;
    }

    static final void um_a_174(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean param8, boolean param9, int var10) { int var9 = param9 ? 1 : 0; int var8 = param8 ? 1 : 0; int[] var15 = null;
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_206(var1, var6, var7, var10);
        }

        boolean var11;
        label63: {
            if (DeviceConfig.clipRgbDrawToScreenManuallyAlt) {
                int var12 = var2 % var3;
                int var13 = var2 / var3;
                var9 = var7;
                var7 = var6;
                var6 = var13;
                int var14 = var12;
                var2 = var3;
                var1 = var1;
                var11 = (var8 != 0);
                var10 = var9;
                var9 = (var7);
                var8 = var5;
                var7 = var4;
                var6 = var6;
                var5 = var14;
                var4 = var2;
                var15 = var1;
                var2 = canvasHeight;
                int var16 = canvasWidth;
                var0 = var0;
                var5 += var6 * var4;
                if (var0 != u_graphics_b && !DeviceConfig.clipRgbDrawToGraphicsClip) {
                    break label63;
                }

                if (var7 < var16 && var7 + var9 > 0 && var8 < var2 && var8 + var10 > 0) {
                    if (DeviceConfig.clipRgbDrawToGraphicsClip) {
                        Graphics var17 = graphics;
                        var6 = graphics.getClipX();
                        var17 = graphics;
                        int var18 = graphics.getClipY();
                        var17 = graphics;
                        int var19 = graphics.getClipWidth();
                        var17 = graphics;
                        int var20 = graphics.getClipHeight();
                        if (var6 >= var16 || var6 + var19 <= 0 || var18 >= var2 || var18 + var20 <= 0) {
                            return;
                        }
                    }

                    if (var7 <= 0) {
                        var5 -= var7;
                        var9 += var7;
                        var7 = 0;
                    }

                    if (var7 + var9 >= var16) {
                        var9 = var16 - var7;
                    }

                    if (var8 + var10 >= var2) {
                        var10 = var2 - var8;
                    }

                    if (var8 <= 0) {
                        var5 -= var8 * var4;
                        var10 += var8;
                        var8 = 0;
                    }
                    break label63;
                }
            } else {
                var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, (var8 != 0));
            }

            return;
        }

        var0.drawRGB(var15, var5, var4, var7, var8, var9, var10, var11);
    }

    public static void um_c_263(int var0) {
//#elif DEV_S40V6C300
        return var4;
    }

    static final void um_a_174(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean param8, boolean param9, int var10) { int var9 = param9 ? 1 : 0; int var8 = param8 ? 1 : 0;
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_208(var1, var6, var7, var10);
        }

        if (!DeviceConfig.clipRgbDrawToScreenManually && !DeviceConfig.clipRgbDrawToScreenManuallyAlt) {
            if (DeviceConfig.compensateRgbDrawTranslate) {
                var9 = var0.getTranslateX();
                var10 = var0.getTranslateY();
                var0.translate(-var9, -var10);
                var0.drawRGB(var1, var2, var3, var4 + var9, var5 + var10, var6, var7, (var8 != 0));
                var0.translate(var9, var10);
            } else {
                var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, (var8 != 0));
            }
        } else {
            int var11 = var2 % var3;
            int var12 = var2 / var3;
            var9 = (var7);
            var7 = var6;
            var6 = var12;
            int var13 = var11;
            var2 = var3;
            var1 = var1;
            boolean var14 = (var8 != 0);
            var10 = var9;
            var9 = (var7);
            var8 = var5;
            var7 = var4;
            var6 = var6;
            var5 = var13;
            var4 = var2;
            int[] var15 = var1;
            var2 = canvasHeight;
            int var16 = canvasWidth;
            var0 = var0;
            int var17 = 0;
            int var18 = 0;
            if (DeviceConfig.compensateRgbDrawTranslate) {
                var17 = var0.getTranslateX();
                var18 = var0.getTranslateY();
                var0.translate(-var17, -var18);
                var7 += var17;
                var8 += var18;
            }

            var5 += var6 * var4;
            if (var0 == u_graphics_b || DeviceConfig.clipRgbDrawToGraphicsClip) {
                if (var7 >= var16 || var7 + var9 <= 0 || var8 >= var2 || var8 + var10 <= 0) {
                    return;
                }

                if (DeviceConfig.clipRgbDrawToGraphicsClip) {
                    Graphics var19 = graphics;
                    var6 = graphics.getClipX();
                    var19 = graphics;
                    int var20 = graphics.getClipY();
                    var19 = graphics;
                    int var21 = graphics.getClipWidth();
                    var19 = graphics;
                    int var22 = graphics.getClipHeight();
                    if (var6 >= var16 || var6 + var21 <= 0 || var20 >= var2 || var20 + var22 <= 0) {
                        return;
                    }
                }

                if (var7 <= 0) {
                    var5 -= var7;
                    var9 += var7;
                    var7 = 0;
                }

                if (var7 + var9 >= var16) {
                    var9 = var16 - var7;
                }

                if (var8 + var10 >= var2) {
                    var10 = var2 - var8;
                }

                if (var8 <= 0) {
                    var5 -= var8 * var4;
                    var10 += var8;
                    var8 = 0;
                }
            }

            if (DeviceConfig.compactRgbArrayBeforeDraw && var5 > 0) {
                var6 = var15.length;
                int var23 = 0;

                for (int var24 = var5; var24 < var6; var24++) {
                    var15[var23++] = var15[var24];
                }

                var5 = 0;
            }

            var0.drawRGB(var15, var5, var4, var7, var8, var9, var10, var14);
            if (DeviceConfig.compensateRgbDrawTranslate) {
                var0.translate(var17, var18);
            }
        }
    }

    public static void um_c_265(int var0) {
//#elif DEV_KU990
        return var4;
    }

    static final void drawRgb(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.drawRgbToBuffer(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                AnimatedSprite.maybeSoftwareFrameBufferStride,
                var4,
                var5,
                var1,
                var6,
                var7,
                var8 ? (var9 ? 2 : 1) : 0,
                var10
            );
        } else {
            if (var10 != 0) {
                if ((var10 & 4) != 0) {
                    var3 = var6;
                    var6 = var7;
                    var7 = var3;
                    var3 = var6;
                }

                var1 = AnimatedSprite.transformPixels(var1, var6, var7, var10);
            }

            if (DeviceConfig.drawRgbViaImage) {
                Image var11 = createRgbImage(var1, var6, var7, var8);
                var0.drawImage(var11, var4, var5, 0);
            } else if (DeviceConfig.clipRgbDrawToScreenManually || DeviceConfig.clipRgbDrawToScreenManuallyAlt) {
                int var12 = var2 % var3;
                int var13 = var2 / var3;
                boolean var14 = var8;
                int var15 = var7;
                int var16 = var6;
                int var17 = var5;
                int var18 = var4;
                int var19 = var13;
                int var20 = var12;
                int var21 = var3;
                int[] var22 = var1;
                drawRgbClipped(var0, canvasWidth, canvasHeight, var22, var21, var20, var19, var18, var17, var16, var15, var14);
            } else if (DeviceConfig.compensateRgbDrawTranslate) {
                int var23 = var0.getTranslateX();
                int var24 = var0.getTranslateY();
                var0.translate(-var23, -var24);
                var0.drawRGB(var1, var2, var3, var4 + var23, var5 + var24, var6, var7, var8);
                var0.translate(var23, var24);
            } else {
                var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, var8);
            }
        }
    }

    public static final void drawRgbClipped(
        Graphics var0, int var1, int var2, int[] var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, boolean var11
    ) {
        int var12 = 0;
        int var13 = 0;
        if (DeviceConfig.compensateRgbDrawTranslate) {
            var12 = var0.getTranslateX();
            var13 = var0.getTranslateY();
            var0.translate(-var12, -var13);
            var7 += var12;
            var8 += var13;
        }

        int var14 = var5 + var6 * var4;
        if (var0 == screenGraphics || DeviceConfig.clipRgbDrawToGraphicsClip) {
            if (var7 >= var1 || var7 + var9 <= 0 || var8 >= var2 || var8 + var10 <= 0) {
                return;
            }

            if (DeviceConfig.clipRgbDrawToGraphicsClip) {
                int var15 = getClipX(graphics);
                int var16 = getClipY(graphics);
                int var17 = getClipWidth(graphics);
                int var18 = getClipHeight(graphics);
                if (var15 >= var1 || var15 + var17 <= 0 || var16 >= var2 || var16 + var18 <= 0) {
                    return;
                }
            }

            if (var7 <= 0) {
                var14 -= var7;
                var9 += var7;
                var7 = 0;
            }

            if (var7 + var9 >= var1) {
                var9 = var1 - var7;
            }

            if (var8 + var10 >= var2) {
                var10 = var2 - var8;
            }

            if (var8 <= 0) {
                var14 -= var8 * var4;
                var10 += var8;
                var8 = 0;
            }
        }

        if (DeviceConfig.compactRgbArrayBeforeDraw && var14 > 0) {
            int var19 = var3.length;
            int var20 = 0;

            for (int var21 = var14; var21 < var19; var21++) {
                var3[var20++] = var3[var21];
            }

            var14 = 0;
        }

        var0.drawRGB(var3, var14, var4, var7, var8, var9, var10, var11);
        if (DeviceConfig.compensateRgbDrawTranslate) {
            var0.translate(var12, var13);
        }
    }

    static final int km_x_734(int var0) {
        return DeviceConfig.k_i_h != -1 && (var0 & 16777215) == 16711935 ? DeviceConfig.k_i_h : graphics.getDisplayColor(var0);
    }

    public static void vibrate(int var0) {
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
        var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, var8);
    }

    public static void um_c_280(int var0) {
//#elif DEV_KE970
        boolean var11;
        label56: {
            if (!DeviceConfig.clipRgbDrawToScreenManually && !DeviceConfig.clipRgbDrawToScreenManuallyAlt) {
                var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, (var8 != 0));
            } else {
                int var12 = var2 % var3;
                int var13 = var2 / var3;
                var9 = var7;
                var7 = var6;
                var6 = var13;
                int var14 = var12;
                var2 = var3;
                var1 = var1;
                var11 = (var8 != 0);
                var10 = var9;
                var9 = (var7);
                var8 = var5;
                var7 = var4;
                var6 = var6;
                var5 = var14;
                var4 = var2;
                var15 = var1;
                var2 = canvasHeight;
                int var16 = canvasWidth;
                var0 = var0;
                var5 += var6 * var4;
                if (var0 != u_graphics_b) {
                    break label56;
                }

                if (var7 < var16 && var7 + var9 > 0 && var8 < var2 && var8 + var10 > 0) {
                    if (var7 <= 0) {
                        var5 -= var7;
                        var9 += var7;
                        var7 = 0;
                    }

                    if (var7 + var9 >= var16) {
                        var9 = var16 - var7;
                    }

                    if (var8 + var10 >= var2) {
                        var10 = var2 - var8;
                    }

                    if (var8 <= 0) {
                        var5 -= var8 * var4;
                        var10 += var8;
                        var8 = 0;
                    }
                    break label56;
                }
            }

            return;
        }

        var0.drawRGB(var15, var5, var4, var7, var8, var9, var10, var11);
    }

    public static void um_c_259(int var0) {
//#elif DEV_KM900
        boolean var11;
        label45: {
            if (DeviceConfig.clipRgbDrawToScreenManually) {
                int var12 = var2 % var3;
                int var13 = var2 / var3;
                var9 = var7;
                var7 = var6;
                var6 = var13;
                int var14 = var12;
                var2 = var3;
                var1 = var1;
                var11 = (var8 != 0);
                var10 = var9;
                var9 = (var7);
                var8 = var5;
                var7 = var4;
                var6 = var6;
                var5 = var14;
                var4 = var2;
                var15 = var1;
                var2 = k_i_fc;
                int var16 = k_i_fb;
                var0 = var0;
                var5 += var6 * var4;
                if (var0 != screenGraphics) {
                    break label45;
                }

                if (var7 < var16 && var7 + var9 > 0 && var8 < var2 && var8 + var10 > 0) {
                    if (var7 <= 0) {
                        var5 -= var7;
                        var9 += var7;
                        var7 = 0;
                    }

                    if (var7 + var9 >= var16) {
                        var9 = var16 - var7;
                    }

                    if (var8 + var10 >= var2) {
                        var10 = var2 - var8;
                    }

                    if (var8 <= 0) {
                        var5 -= var8 * var4;
                        var10 += var8;
                        var8 = 0;
                    }
                    break label45;
                }
            } else {
                var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, (var8 != 0));
            }

            return;
        }

        var0.drawRGB(var15, var5, var4, var7, var8, var9, var10, var11);
    }

    public static void um_c_283(int var0) {
//#elif DEV_KS360
        var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, var8);
    }

    public static void um_c_260(int var0) {
//#elif DEV_V8
        return var4;
    }

    static final void um_a_169(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean param8, boolean param9, int var10) { int var9 = param9 ? 1 : 0; int var8 = param8 ? 1 : 0; int[] var15 = null;
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_202(var1, var6, var7, var10);
        }

        boolean var11;
        label63: {
            if (DeviceConfig.clipRgbDrawToScreenManuallyAlt) {
                int var12 = var2 % var3;
                int var13 = var2 / var3;
                var9 = var7;
                var7 = var6;
                var6 = var13;
                int var14 = var12;
                var2 = var3;
                var1 = var1;
                var11 = (var8 != 0);
                var10 = var9;
                var9 = (var7);
                var8 = var5;
                var7 = var4;
                var6 = var6;
                var5 = var14;
                var4 = var2;
                var15 = var1;
                var2 = canvasHeight;
                int var16 = canvasWidth;
                var0 = var0;
                var5 += var6 * var4;
                if (var0 != u_graphics_b && !DeviceConfig.clipRgbDrawToGraphicsClip) {
                    break label63;
                }

                if (var7 < var16 && var7 + var9 > 0 && var8 < var2 && var8 + var10 > 0) {
                    if (DeviceConfig.clipRgbDrawToGraphicsClip) {
                        Graphics var17 = graphics;
                        var6 = graphics.getClipX();
                        var17 = graphics;
                        int var18 = graphics.getClipY();
                        var17 = graphics;
                        int var19 = graphics.getClipWidth();
                        var17 = graphics;
                        int var20 = graphics.getClipHeight();
                        if (var6 >= var16 || var6 + var19 <= 0 || var18 >= var2 || var18 + var20 <= 0) {
                            return;
                        }
                    }

                    if (var7 <= 0) {
                        var5 -= var7;
                        var9 += var7;
                        var7 = 0;
                    }

                    if (var7 + var9 >= var16) {
                        var9 = var16 - var7;
                    }

                    if (var8 + var10 >= var2) {
                        var10 = var2 - var8;
                    }

                    if (var8 <= 0) {
                        var5 -= var8 * var4;
                        var10 += var8;
                        var8 = 0;
                    }
                    break label63;
                }
            } else {
                var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, (var8 != 0));
            }

            return;
        }

        var0.drawRGB(var15, var5, var4, var7, var8, var9, var10, var11);
    }

    public static void um_c_257(int var0) {
//#elif DEV_GTM8800
        boolean var11;
        label45: {
            if (DeviceConfig.clipRgbDrawToScreenManually) {
                int var12 = var2 % var3;
                int var13 = var2 / var3;
                var9 = var7;
                var7 = var6;
                var6 = var13;
                int var14 = var12;
                var2 = var3;
                var1 = var1;
                var11 = (var8 != 0);
                var10 = var9;
                var9 = (var7);
                var8 = var5;
                var7 = var4;
                var6 = var6;
                var5 = var14;
                var4 = var2;
                var15 = var1;
                var2 = k_i_fc;
                int var16 = k_i_fb;
                var0 = var0;
                var5 += var6 * var4;
                if (var0 != screenGraphics) {
                    break label45;
                }

                if (var7 < var16 && var7 + var9 > 0 && var8 < var2 && var8 + var10 > 0) {
                    if (var7 <= 0) {
                        var5 -= var7;
                        var9 += var7;
                        var7 = 0;
                    }

                    if (var7 + var9 >= var16) {
                        var9 = var16 - var7;
                    }

                    if (var8 + var10 >= var2) {
                        var10 = var2 - var8;
                    }

                    if (var8 <= 0) {
                        var5 -= var8 * var4;
                        var10 += var8;
                        var8 = 0;
                    }
                    break label45;
                }
            } else {
                var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, (var8 != 0));
            }

            return;
        }

        var0.drawRGB(var15, var5, var4, var7, var8, var9, var10, var11);
    }

    static final int um_x_433(int var0) {
        return DeviceConfig.k_i_h != -1 ? DeviceConfig.k_i_h : graphics.getDisplayColor(var0);
    }

    public static void um_c_285(int var0) {
//#elif DEV_SGHI900
        boolean var11;
        label45: {
            if (DeviceConfig.clipRgbDrawToScreenManually) {
                int var12 = var2 % var3;
                int var13 = var2 / var3;
                var9 = var7;
                var7 = var6;
                var6 = var13;
                int var14 = var12;
                var2 = var3;
                var1 = var1;
                var11 = (var8 != 0);
                var10 = var9;
                var9 = (var7);
                var8 = var5;
                var7 = var4;
                var6 = var6;
                var5 = var14;
                var4 = var2;
                var15 = var1;
                var2 = k_i_fc;
                int var16 = k_i_fb;
                var0 = var0;
                var5 += var6 * var4;
                if (var0 != screenGraphics) {
                    break label45;
                }

                if (var7 < var16 && var7 + var9 > 0 && var8 < var2 && var8 + var10 > 0) {
                    if (var7 <= 0) {
                        var5 -= var7;
                        var9 += var7;
                        var7 = 0;
                    }

                    if (var7 + var9 >= var16) {
                        var9 = var16 - var7;
                    }

                    if (var8 + var10 >= var2) {
                        var10 = var2 - var8;
                    }

                    if (var8 <= 0) {
                        var5 -= var8 * var4;
                        var10 += var8;
                        var8 = 0;
                    }
                    break label45;
                }
            } else {
                var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, (var8 != 0));
            }

            return;
        }

        var0.drawRGB(var15, var5, var4, var7, var8, var9, var10, var11);
    }

    public static void um_c_279(int var0) {
//#elif DEV_F480 || DEV_S8000
        var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, var8);
    }

    public static void um_c_282(int var0) {
//#elif DEV_Z140V || DEV_ZV10
        return var4;
    }

    static final void um_a_176(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean param8, boolean param9, int var10) { int var9 = param9 ? 1 : 0; int var8 = param8 ? 1 : 0; int[] var15 = null;
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_210(var1, var6, var7, var10);
        }

        boolean var11;
        label63: {
            if (DeviceConfig.clipRgbDrawToScreenManuallyAlt) {
                int var12 = var2 % var3;
                int var13 = var2 / var3;
                var9 = var7;
                var7 = var6;
                var6 = var13;
                int var14 = var12;
                var2 = var3;
                var1 = var1;
                var11 = (var8 != 0);
                var10 = var9;
                var9 = (var7);
                var8 = var5;
                var7 = var4;
                var6 = var6;
                var5 = var14;
                var4 = var2;
                var15 = var1;
                var2 = canvasHeight;
                int var16 = canvasWidth;
                var0 = var0;
                var5 += var6 * var4;
                if (var0 != screenGraphics && !DeviceConfig.clipRgbDrawToGraphicsClip) {
                    break label63;
                }

                if (var7 < var16 && var7 + var9 > 0 && var8 < var2 && var8 + var10 > 0) {
                    if (DeviceConfig.clipRgbDrawToGraphicsClip) {
                        Graphics var17 = graphics;
                        var6 = graphics.getClipX();
                        var17 = graphics;
                        int var18 = graphics.getClipY();
                        var17 = graphics;
                        int var19 = graphics.getClipWidth();
                        var17 = graphics;
                        int var20 = graphics.getClipHeight();
                        if (var6 >= var16 || var6 + var19 <= 0 || var18 >= var2 || var18 + var20 <= 0) {
                            return;
                        }
                    }

                    if (var7 <= 0) {
                        var5 -= var7;
                        var9 += var7;
                        var7 = 0;
                    }

                    if (var7 + var9 >= var16) {
                        var9 = var16 - var7;
                    }

                    if (var8 + var10 >= var2) {
                        var10 = var2 - var8;
                    }

                    if (var8 <= 0) {
                        var5 -= var8 * var4;
                        var10 += var8;
                        var8 = 0;
                    }
                    break label63;
                }
            } else {
                var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, (var8 != 0));
            }

            return;
        }

        var0.drawRGB(var15, var5, var4, var7, var8, var9, var10, var11);
    }

    public static void um_c_265(int var0) {
//#elif DEV_C702
        return var4;
    }

    static final void um_a_171(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean param8, boolean param9, int var10) { int var9 = param9 ? 1 : 0; int var8 = param8 ? 1 : 0; int[] var15 = null;
        if (var10 != 0) {
            if ((var10 & 4) != 0) {
                var3 = var6;
                var6 = var7;
                var7 = var3;
                var3 = var6;
            }

            var1 = AnimatedSprite.um_a_204(var1, var6, var7, var10);
        }

        boolean var11;
        label45: {
            if (DeviceConfig.clipRgbDrawToScreenManually) {
                int var12 = var2 % var3;
                int var13 = var2 / var3;
                var9 = var7;
                var7 = var6;
                var6 = var13;
                int var14 = var12;
                var2 = var3;
                var1 = var1;
                var11 = (var8 != 0);
                var10 = var9;
                var9 = (var7);
                var8 = var5;
                var7 = var4;
                var6 = var6;
                var5 = var14;
                var4 = var2;
                var15 = var1;
                var2 = canvasHeight;
                int var16 = canvasWidth;
                var0 = var0;
                var5 += var6 * var4;
                if (var0 != u_graphics_b) {
                    break label45;
                }

                if (var7 < var16 && var7 + var9 > 0 && var8 < var2 && var8 + var10 > 0) {
                    if (var7 <= 0) {
                        var5 -= var7;
                        var9 += var7;
                        var7 = 0;
                    }

                    if (var7 + var9 >= var16) {
                        var9 = var16 - var7;
                    }

                    if (var8 + var10 >= var2) {
                        var10 = var2 - var8;
                    }

                    if (var8 <= 0) {
                        var5 -= var8 * var4;
                        var10 += var8;
                        var8 = 0;
                    }
                    break label45;
                }
            } else {
                var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, (var8 != 0));
            }

            return;
        }

        var0.drawRGB(var15, var5, var4, var7, var8, var9, var10, var11);
    }

    public static void um_c_261(int var0) {
//#elif DEV_P100
        var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, var8);
    }

    public static void um_c_281(int var0) {
//#elif DEV_X1
        var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, var8);
    }

    static final int um_y_429(int var0) {
        return DeviceConfig.k_i_h != -1 ? DeviceConfig.k_i_h : graphics.getDisplayColor(var0);
    }

    public static void um_d_303(int var0) {
//#else
        return var4;
    }

    static final void drawRgb(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, int var10) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.drawRgbToBuffer(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                AnimatedSprite.maybeSoftwareFrameBufferStride,
                var4,
                var5,
                var1,
                var6,
                var7,
                var8 ? (var9 ? 2 : 1) : 0,
                var10
            );
        } else {
            if (var10 != 0) {
                if ((var10 & 4) != 0) {
                    var3 = var6;
                    var6 = var7;
                    var7 = var3;
                    var3 = var6;
                }

                var1 = AnimatedSprite.transformPixels(var1, var6, var7, var10);
            }

            if (DeviceConfig.drawRgbViaImage) {
                Image var11 = createRgbImage(var1, var6, var7, var8);
                var0.drawImage(var11, var4, var5, 0);
            } else if (DeviceConfig.clipRgbDrawToScreenManually || DeviceConfig.clipRgbDrawToScreenManuallyAlt) {
                int var12 = var2 % var3;
                int var13 = var2 / var3;
                boolean var14 = var8;
                int var15 = var7;
                int var16 = var6;
                int var17 = var5;
                int var18 = var4;
                int var19 = var13;
                int var20 = var12;
                int var21 = var3;
                int[] var22 = var1;
                drawRgbClipped(var0, canvasWidth, canvasHeight, var22, var21, var20, var19, var18, var17, var16, var15, var14);
            } else if (DeviceConfig.compensateRgbDrawTranslate) {
                int var23 = var0.getTranslateX();
                int var24 = var0.getTranslateY();
                var0.translate(-var23, -var24);
                var0.drawRGB(var1, var2, var3, var4 + var23, var5 + var24, var6, var7, var8);
                var0.translate(var23, var24);
            } else {
                var0.drawRGB(var1, var2, var3, var4, var5, var6, var7, var8);
            }
        }
    }

    public static final void drawRgbClipped(
        Graphics var0, int var1, int var2, int[] var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, boolean var11
    ) {
        int var12 = 0;
        int var13 = 0;
        if (DeviceConfig.compensateRgbDrawTranslate) {
            var12 = var0.getTranslateX();
            var13 = var0.getTranslateY();
            var0.translate(-var12, -var13);
            var7 += var12;
            var8 += var13;
        }

        int var14 = var5 + var6 * var4;
        if (var0 == screenGraphics || DeviceConfig.clipRgbDrawToGraphicsClip) {
            if (var7 >= var1 || var7 + var9 <= 0 || var8 >= var2 || var8 + var10 <= 0) {
                return;
            }

            if (DeviceConfig.clipRgbDrawToGraphicsClip) {
                int var15 = getClipX(graphics);
                int var16 = getClipY(graphics);
                int var17 = getClipWidth(graphics);
                int var18 = getClipHeight(graphics);
                if (var15 >= var1 || var15 + var17 <= 0 || var16 >= var2 || var16 + var18 <= 0) {
                    return;
                }
            }

            if (var7 <= 0) {
                var14 -= var7;
                var9 += var7;
                var7 = 0;
            }

            if (var7 + var9 >= var1) {
                var9 = var1 - var7;
            }

            if (var8 + var10 >= var2) {
                var10 = var2 - var8;
            }

            if (var8 <= 0) {
                var14 -= var8 * var4;
                var10 += var8;
                var8 = 0;
            }
        }

        if (DeviceConfig.compactRgbArrayBeforeDraw && var14 > 0) {
            int var19 = var3.length;
            int var20 = 0;

            for (int var21 = var14; var21 < var19; var21++) {
                var3[var20++] = var3[var21];
            }

            var14 = 0;
        }

        var0.drawRGB(var3, var14, var4, var7, var8, var9, var10, var11);
        if (DeviceConfig.compensateRgbDrawTranslate) {
            var0.translate(var12, var13);
        }
    }

    public static void vibrate(int var0) {
//#endif
        try {
//#if DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_S40V6C300
            if (u_j_d < u_j_a) {
                display.vibrate(100);
                u_j_d = u_j_a + 200L;
//#elif DEV_GS290 || DEV_KP500
            if (u_j_d < u_j_a) {
                k_display_a.vibrate(100);
                u_j_d = u_j_a + 200L;
//#elif DEV_F480 || DEV_GTM8800 || DEV_KM900 || DEV_S8000 || DEV_SGHI900 || DEV_X1
            if (u_j_e < frameStartTimeMs) {
                k_display_a.vibrate(100);
                u_j_e = frameStartTimeMs + 200L;
//#elif DEV_V8
            if (u_j_f < u_j_a) {
                display.vibrate(100);
                u_j_f = u_j_a + 200L;
//#elif DEV_Z140V || DEV_ZV10
            if (u_j_e < frameStartTimeMs) {
                display.vibrate(100);
                u_j_e = frameStartTimeMs + 200L;
//#elif CFG_screenHeight_360
            if (u_j_d < u_j_a) {
                k_display_a.vibrate(var0);
                u_j_d = u_j_a + 200L;
//#else
            if (vibrationBlockedUntilMs < frameStartTimeMs) {
                if (DeviceConfig.flashBacklightForVibration) {
                    display.flashBacklight(var0);
                } else {
                    display.vibrate(var0);
                }

                vibrationBlockedUntilMs = frameStartTimeMs + 200L;
//#endif
            }
        } catch (Exception var1) {
        }
    }

//#if CFG_useCallSerially
    public static final void um_b_255(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
//#elif DEV_S40V6C300
    public static final Image um_a_197(byte[] var0, int var1, int var2) {
        return Image.createImage(var0, var1, var2);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_SGHI900
    public static final Image um_a_196(byte[] var0, int var1, int var2) {
        return Image.createImage(var0, var1, var2);
//#elif DEV_KE970
    public static final void um_b_251(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
//#elif DEV_KS360
    public static final void um_b_252(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
//#elif DEV_V8
    public static final void um_b_249(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
//#elif DEV_GTM8800 || DEV_Z140V || DEV_ZV10
    public static final Image um_a_200(byte[] var0, int var1, int var2) {
        return Image.createImage(var0, var1, var2);
//#elif DEV_S8000
    public static final void um_b_273(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
//#elif DEV_F480
    public static final void um_b_272(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
//#elif DEV_C702
    public static final void um_b_253(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
//#elif DEV_KURARA
    public static final void um_b_270(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
//#elif DEV_P100
    public static final void um_b_271(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
//#elif DEV_X1
    public static final Image um_a_201(byte[] var0, int var1, int var2) {
        return Image.createImage(var0, var1, var2);
//#else
    public static final Image createImage(byte[] var0, int var1, int var2) {
        return DeviceConfig.normalizeColorKeyOnCreateImage ? normalizeColorKey(Image.createImage(var0, var1, var2)) : Image.createImage(var0, var1, var2);
//#endif
    }

//#if DEV_F480 || DEV_S40V3A
    static void um_a_145(Object var0, int var1, Object var2, int var3, int var4) {
        System.arraycopy(var0, 0, var2, 0, var4);
//#elif DEV_P100 || DEV_S40V51MB || DEV_S40V5600KB
    static void um_a_144(Object var0, int var1, Object var2, int var3, int var4) {
        System.arraycopy(var0, 0, var2, 0, var4);
//#elif DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
    public static final void um_b_257(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
//#elif DEV_GS290 || DEV_KP500
    public static final void um_b_270(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
//#elif DEV_KE970 || DEV_KS360 || DEV_S8000
    static void um_a_141(Object var0, int var1, Object var2, int var3, int var4) {
        System.arraycopy(var0, 0, var2, 0, var4);
//#elif DEV_KM900 || DEV_X1
    public static final void um_b_273(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
//#elif DEV_V8
    static void um_a_139(Object var0, int var1, Object var2, int var3, int var4) {
        System.arraycopy(var0, 0, var2, 0, var4);
//#elif DEV_GTM8800
    public static final void um_b_275(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
//#elif DEV_SGHI900
    public static final void um_b_269(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
//#elif DEV_C702 || DEV_KURARA
    static void um_a_142(Object var0, int var1, Object var2, int var3, int var4) {
        System.arraycopy(var0, 0, var2, 0, var4);
//#else
    public static final Image normalizeColorKey(Image var0) {
        int var1 = var0.getWidth();
        int var2 = var0.getHeight();
        int var3 = var1 * var2;
        Image var4;
        Graphics var5;
        (var5 = (var4 = Image.createImage(var1, var2)).getGraphics()).setColor(16711935);
        var5.fillRect(0, 0, var1, var2);
        var5.drawImage(var0, 0, 0, 0);
        int[] var6 = AnimatedSprite.sharedDecodeBuffer;
        if (AnimatedSprite.sharedDecodeBuffer == null || var6.length < var3) {
            var6 = new int[var1 * var2];
        }

        getRgb(var4, var6, 0, var1, 0, 0, var1, var2);

        for (int var7 = var3 - 1; var7 >= 0; var7--) {
            if ((var6[var7] & 16777215) == 16711935) {
                var6[var7] = 16711935;
            }
        }

        return Image.createRGBImage(var6, var1, var2, true);
//#endif
    }

//#if !CFG_hasPaletteVariantImages
    private static Object readTypedArray(InputStream var0) {
//#elif DEV_S40V6C300
    static void um_a_145(Object var0, int var1, Object var2, int var3, int var4) {
        System.arraycopy(var0, 0, var2, 0, var4);
    }

    private static Object readTypedArray(InputStream var0) {
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500
    static void um_a_140(Object var0, int var1, Object var2, int var3, int var4) {
        System.arraycopy(var0, 0, var2, 0, var4);
    }

    private static Object readTypedArray(InputStream var0) {
//#elif DEV_GTM8800
    static void um_a_143(Object var0, int var1, Object var2, int var3, int var4) {
        System.arraycopy(var0, 0, var2, 0, var4);
    }

    private static Object readTypedArray(InputStream var0) {
//#elif DEV_SGHI900
    static void um_a_142(Object var0, int var1, Object var2, int var3, int var4) {
        System.arraycopy(var0, 0, var2, 0, var4);
    }

    private static Object readTypedArray(InputStream var0) {
//#elif DEV_X1 || DEV_Z140V || DEV_ZV10
    static void um_a_146(Object var0, int var1, Object var2, int var3, int var4) {
        System.arraycopy(var0, 0, var2, 0, var4);
    }

    private static Object readTypedArray(InputStream var0) {
//#else
    public static final void getRgb(Image var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        var0.getRGB(var1, var2, var3, var4, var5, var6, var7);
        if (DeviceConfig.normalizeMagentaOnGetRgb) {
            int var8 = var2 + var6 * var7;

            while (var8-- > var2) {
                if ((var1[var8] & 16777215) == 16711935) {
                    var1[var8] = 16711935;
                }
            }
        }
    }

    static void copyArray(Object var0, int var1, Object var2, int var3, int var4) throws Exception {
        System.arraycopy(var0, var1, var2, var3, var4);
    }

    static Object readTypedArray(InputStream var0) {
//#endif
        Object var1 = null;

        try {
            int var2;
            int var3 = (var2 = readByteCounted(var0)) >> 4;
            int var4 = var2 & 7;
//#if CFG_skipNotifyDestroyedOnExit
//#else
            int var5;
//#endif
            if ((var2 & 8) != 0) {
//#if CFG_skipNotifyDestroyedOnExit
                var2 = readShortLECounted(var0);
//#else
                var5 = readShortLECounted(var0);
//#endif
            } else {
//#if CFG_skipNotifyDestroyedOnExit
                var2 = readByteCounted(var0);
//#else
                var5 = readByteCounted(var0);
//#endif
            }

            switch (var4) {
                case 0:
//#if CFG_skipNotifyDestroyedOnExit
                    byte[] var5 = new byte[var2];
//#else
                    byte[] var6 = new byte[var5];
//#endif

//#if CFG_skipNotifyDestroyedOnExit
                    for (int var6 = 0; var6 < var2; var6++) {
                        var5[var6] = (byte)readByteCounted(var0);
//#else
                    for (int var7 = 0; var7 < var5; var7++) {
                        var6[var7] = (byte)readByteCounted(var0);
//#endif
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    var1 = var5;
//#else
                    var1 = var6;
//#endif
                    break;
                case 1:
//#if CFG_skipNotifyDestroyedOnExit
                    short[] var7 = new short[var2];
//#else
                    short[] var8 = new short[var5];
//#endif
                    if (var3 == 0) {
//#if CFG_skipNotifyDestroyedOnExit
                        for (int var8 = 0; var8 < var2; var8++) {
                            var7[var8] = (byte)readByteCounted(var0);
//#else
                        for (int var9 = 0; var9 < var5; var9++) {
                            var8[var9] = (byte)readByteCounted(var0);
//#endif
                        }
                    } else {
//#if CFG_skipNotifyDestroyedOnExit
                        for (int var9 = 0; var9 < var2; var9++) {
                            var7[var9] = (short)readShortLECounted(var0);
//#else
                        for (int var10 = 0; var10 < var5; var10++) {
                            var8[var10] = (short)readShortLECounted(var0);
//#endif
                        }
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    var1 = var7;
//#else
                    var1 = var8;
//#endif
                    break;
                case 2:
//#if CFG_skipNotifyDestroyedOnExit
                    int[] var10 = new int[var2];
//#else
                    int[] var11 = new int[var5];
//#endif
                    if (var3 == 0) {
//#if CFG_skipNotifyDestroyedOnExit
                        for (int var11 = 0; var11 < var2; var11++) {
                            var10[var11] = (byte)readByteCounted(var0);
//#else
                        for (int var12 = 0; var12 < var5; var12++) {
                            var11[var12] = (byte)readByteCounted(var0);
//#endif
                        }
                    } else if (var3 == 1) {
//#if CFG_skipNotifyDestroyedOnExit
                        for (int var12 = 0; var12 < var2; var12++) {
                            var10[var12] = (short)readShortLECounted(var0);
//#else
                        for (int var13 = 0; var13 < var5; var13++) {
                            var11[var13] = (short)readShortLECounted(var0);
//#endif
                        }
                    } else {
//#if CFG_skipNotifyDestroyedOnExit
                        for (int var13 = 0; var13 < var2; var13++) {
                            var10[var13] = readIntLECounted(var0);
//#else
                        for (int var14 = 0; var14 < var5; var14++) {
                            var11[var14] = readIntLECounted(var0);
//#endif
                        }
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    var1 = var10;
//#else
                    var1 = var11;
//#endif
                    break;
                default:
//#if CFG_skipNotifyDestroyedOnExit
                    Object[] var14;
//#else
                    Object[] var15;
//#endif
                    switch (var4 = var4 & 3) {
                        case 0:
                            if (var3 == 2) {
//#if CFG_skipNotifyDestroyedOnExit
                                var14 = (Object[])(new byte[var2][]);
//#else
                                var15 = (Object[])(new byte[var5][]);
//#endif
                            } else {
//#if CFG_skipNotifyDestroyedOnExit
                                var14 = (Object[])(new byte[var2][][]);
//#else
                                var15 = (Object[])(new byte[var5][][]);
//#endif
                            }
                            break;
                        case 1:
                            if (var3 == 2) {
//#if CFG_skipNotifyDestroyedOnExit
                                var14 = (Object[])(new short[var2][]);
//#else
                                var15 = (Object[])(new short[var5][]);
//#endif
                            } else {
//#if CFG_skipNotifyDestroyedOnExit
                                var14 = (Object[])(new short[var2][][]);
//#else
                                var15 = (Object[])(new short[var5][][]);
//#endif
                            }
                            break;
                        default:
                            if (var3 == 2) {
//#if CFG_skipNotifyDestroyedOnExit
                                var14 = (Object[])(new int[var2][]);
//#else
                                var15 = (Object[])(new int[var5][]);
//#endif
                            } else {
//#if CFG_skipNotifyDestroyedOnExit
                                var14 = (Object[])(new int[var2][][]);
//#else
                                var15 = (Object[])(new int[var5][][]);
//#endif
                            }
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    for (int var15 = 0; var15 < var2; var15++) {
                        var14[var15] = readTypedArray(var0);
//#else
                    for (int var16 = 0; var16 < var5; var16++) {
                        var15[var16] = readTypedArray(var0);
//#endif
                    }

//#if CFG_skipNotifyDestroyedOnExit
                    var1 = var14;
//#else
                    var1 = var15;
//#endif
            }
//#if CFG_skipNotifyDestroyedOnExit
        } catch (Exception var16) {
//#else
        } catch (Exception var17) {
//#endif
        }

        return var1;
    }

//#if CFG_skipNotifyDestroyedOnExit
    private static int readByteCounted(InputStream var0) throws Exception {
//#else
    static int readByteCounted(InputStream var0) throws Exception {
//#endif
        int var1;
        if ((var1 = var0.read()) >= 0) {
//#if DEV_S40V3A
            u_i_n++;
//#elif DEV_S40V51MB || DEV_S40V5600KB
            u_i_o++;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
            u_i_q++;
//#elif CFG_hasModuleRemapTables
            u_i_s++;
//#elif DEV_V8 || DEV_Z140V || DEV_ZV10
            u_i_p++;
//#else
            typedReadByteCount++;
//#endif
        }

        return var1;
    }

//#if CFG_skipNotifyDestroyedOnExit
    private static int readShortLECounted(InputStream var0) throws Exception {
//#else
    static int readShortLECounted(InputStream var0) throws Exception {
//#endif
        return readByteCounted(var0) & 0xFF | (readByteCounted(var0) & 0xFF) << 8;
    }

//#if CFG_skipNotifyDestroyedOnExit
    private static int readIntLECounted(InputStream var0) throws Exception {
//#else
    static int readIntLECounted(InputStream var0) throws Exception {
//#endif
        return readByteCounted(var0) & 0xFF | (readByteCounted(var0) & 0xFF) << 8 | (readByteCounted(var0) & 0xFF) << 16 | (readByteCounted(var0) & 0xFF) << 24;
    }

//#if CFG_skipNotifyDestroyedOnExit
    private static int readFullyCounted(InputStream var0, byte[] var1, int var2, int var3) {
        var2 = 0;
        int var4 = var3;
//#else
    static int readFullyCounted(InputStream var0, byte[] var1, int var2, int var3) {
        int var4 = var2;
        int var5 = var3;
        int var6 = 0;
//#endif

        try {
//#if CFG_skipNotifyDestroyedOnExit
            while (var4 > 0) {
                int var5 = var0.read(var1, var2, var4);
                var4 -= var5;
                var2 += var5;
//#else
            while (var5 > 0) {
                var6 = var0.read(var1, var4, var5);
                var5 -= var6;
                var4 += var6;
//#endif
            }
//#if CFG_skipNotifyDestroyedOnExit
        } catch (Exception var6) {
//#else
        } catch (Exception var7) {
//#endif
        }

//#if DEV_S40V3A
        u_i_n += var3;
//#elif DEV_S40V51MB || DEV_S40V5600KB
        u_i_o += var3;
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
        u_i_q += var3;
//#elif CFG_hasModuleRemapTables
        u_i_s += var3;
//#elif DEV_V8 || DEV_Z140V || DEV_ZV10
        u_i_p += var3;
//#else
        typedReadByteCount += var3;
//#endif
        return var3;
    }

//#if DEV_S40V3A
    private static int um_d_292(InputStream var0) {
        try {
            u_ai_d = new int[(u_i_o = readIntLECounted(var0)) + 1];
//#elif DEV_S40V51MB || DEV_S40V5600KB
    private static int um_d_292(InputStream var0) {
        try {
            u_ai_d = new int[(u_i_p = readIntLECounted(var0)) + 1];
//#elif DEV_S40V6C300
    private static int um_d_294(InputStream var0) {
        try {
            u_ai_d = new int[(u_i_r = readIntLECounted(var0)) + 1];
//#elif DEV_GS290 || DEV_KP500
    private static int um_d_309(InputStream var0) {
        try {
            u_ai_d = new int[(u_i_r = readIntLECounted(var0)) + 1];
//#elif DEV_KE970
    private static int um_d_288(InputStream var0) {
        try {
            u_ai_d = new int[(u_i_t = readIntLECounted(var0)) + 1];
//#elif DEV_KM900 || DEV_S8000 || DEV_X1
    private static int um_d_312(InputStream var0) {
        try {
            u_ai_d = new int[(u_i_r = readIntLECounted(var0)) + 1];
//#elif DEV_KS360
    private static int um_d_289(InputStream var0) {
        try {
            u_ai_d = new int[(u_i_r = readIntLECounted(var0)) + 1];
//#elif DEV_V8
    private static int um_d_286(InputStream var0) {
        try {
            u_ai_d = new int[(u_i_q = readIntLECounted(var0)) + 1];
//#elif DEV_GTM8800
    private static int um_d_313(InputStream var0) {
        try {
            u_ai_d = new int[(u_i_r = readIntLECounted(var0)) + 1];
//#elif DEV_SGHI900
    private static int um_d_308(InputStream var0) {
        try {
            u_ai_d = new int[(u_i_r = readIntLECounted(var0)) + 1];
//#elif DEV_F480
    private static int um_d_311(InputStream var0) {
        try {
            u_ai_d = new int[(u_i_r = readIntLECounted(var0)) + 1];
//#elif DEV_Z140V || DEV_ZV10
    private static int um_d_294(InputStream var0) {
        try {
            u_ai_d = new int[(u_i_q = readIntLECounted(var0)) + 1];
//#elif DEV_C702
    private static int um_d_290(InputStream var0) {
        try {
            u_ai_d = new int[(u_i_t = readIntLECounted(var0)) + 1];
//#elif CFG_screenHeight_360
    private static int um_d_310(InputStream var0) {
        try {
            u_ai_d = new int[(u_i_r = readIntLECounted(var0)) + 1];
//#else
    private static int readStringTable(InputStream var0) {
        if (DeviceConfig.useChunkedStringTable) {
            int var1 = 0;
//#endif

//#if DEV_S40V3A
            for (int var1 = 1; var1 < u_i_o + 1; var1++) {
                u_ai_d[var1] = readIntLECounted(var0);
//#elif DEV_S40V51MB || DEV_S40V5600KB
            for (int var1 = 1; var1 < u_i_p + 1; var1++) {
                u_ai_d[var1] = readIntLECounted(var0);
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
            for (int var1 = 1; var1 < u_i_r + 1; var1++) {
                u_ai_d[var1] = readIntLECounted(var0);
//#elif CFG_hasModuleRemapTables
            for (int var1 = 1; var1 < u_i_t + 1; var1++) {
                u_ai_d[var1] = readIntLECounted(var0);
//#elif DEV_V8 || DEV_Z140V || DEV_ZV10
            for (int var1 = 1; var1 < u_i_q + 1; var1++) {
                u_ai_d[var1] = readIntLECounted(var0);
//#else
            try {
                var1 = readByteCounted(var0);
                tableStringCount[var1] = readIntLECounted(var0);
                if (tableStringCount[var1] > 1 << DeviceConfig.stringChunkShift) {
                    tableStringCount[var1] = 1 << DeviceConfig.stringChunkShift;
                }

                tableOffsets[var1] = new int[tableStringCount[var1] + 1];

                for (int var2 = 1; var2 < tableStringCount[var1] + 1; var2++) {
                    tableOffsets[var1][var2] = readIntLECounted(var0);
                }

                tableData[var1] = new byte[tableOffsets[var1][tableStringCount[var1]]];
                readFullyCounted(var0, tableData[var1], 0, tableData[var1].length);
            } catch (Exception var3) {
                new StringBuffer().append("exception during loading ").append(var3);
//#endif
            }

//#if DEV_S40V3A
            u_ab_c = new byte[u_ai_d[u_i_o]];
            readFullyCounted(var0, u_ab_c, 0, u_ab_c.length);
        } catch (Exception var2) {
        }
//#elif DEV_S40V51MB || DEV_S40V5600KB
            u_ab_c = new byte[u_ai_d[u_i_p]];
            readFullyCounted(var0, u_ab_c, 0, u_ab_c.length);
        } catch (Exception var2) {
        }
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
            u_ab_c = new byte[u_ai_d[u_i_r]];
            readFullyCounted(var0, u_ab_c, 0, u_ab_c.length);
        } catch (Exception var2) {
        }
//#elif CFG_hasModuleRemapTables
            u_ab_c = new byte[u_ai_d[u_i_t]];
            readFullyCounted(var0, u_ab_c, 0, u_ab_c.length);
        } catch (Exception var2) {
        }
//#elif DEV_V8
            u_ab_e = new byte[u_ai_d[u_i_q]];
            readFullyCounted(var0, u_ab_e, 0, u_ab_e.length);
        } catch (Exception var2) {
        }
//#elif DEV_Z140V || DEV_ZV10
            u_ab_c = new byte[u_ai_d[u_i_q]];
            readFullyCounted(var0, u_ab_c, 0, u_ab_c.length);
        } catch (Exception var2) {
        }
//#else
            return var1;
        } else {
            try {
                stringCount = readIntLECounted(var0);
                stringOffsets = new int[stringCount + 1];
//#endif

//#if DEV_S40V3A
        return u_ab_c.length + (u_i_o + 1 << 2);
    }

    static void um_a_151(String var0, int var1) {
        um_j_336();
        um_a_148(var0);
        um_w_389(var1);
        um_d_292(u_inputStream_a);
        closePackStream();
        if (DeviceConfig.cacheDecodedStrings) {
            String[] var2 = new String[u_i_o];

            for (int var3 = 0; var3 < u_i_o; var3++) {
                var2[var3] = um_b_225(var3);
            }

            u_astr_a = var2;
            u_ai_d = null;
            u_ab_c = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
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
//#elif DEV_S40V51MB || DEV_S40V5600KB
        return u_ab_c.length + (u_i_p + 1 << 2);
    }

    static void um_a_150(String var0, int var1) {
        um_j_336();
        um_a_147(var0);
        um_w_388(var1);
        um_d_292(u_inputStream_a);
        closePackStream();
        if (DeviceConfig.cacheDecodedStrings) {
            String[] var2 = new String[u_i_p];

            for (int var3 = 0; var3 < u_i_p; var3++) {
                var2[var3] = um_b_225(var3);
            }

            u_astr_a = var2;
            u_ai_d = null;
            u_ab_c = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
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
//#elif DEV_S40V6C300
        return u_ab_c.length + (u_i_r + 1 << 2);
    }

    static void um_a_151(String var0, int var1) {
        um_j_338();
        um_a_148(var0);
        um_w_390(var1);
        um_d_294(u_inputStream_a);
        um_i_331();
        if (DeviceConfig.cacheDecodedStrings) {
            String[] var2 = new String[u_i_r];

            for (int var3 = 0; var3 < u_i_r; var3++) {
                var2[var3] = um_b_228(var3);
            }

            u_astr_a = var2;
            u_ai_d = null;
            u_ab_c = null;
        }
    }

    static String um_b_228(int var0) {
        if (DeviceConfig.cacheDecodedStrings && u_astr_a != null) {
            return u_astr_a[var0];
        }

        try {
            int var1;
            return (var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0 ? null : new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_338() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_r; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_r = 0;
//#elif DEV_GS290 || DEV_KP500
        return u_ab_c.length + (u_i_r + 1 << 2);
    }

    static void um_a_147(String var0, int var1) {
        um_j_358();
        um_a_143(var0);
        um_w_426(var1);
        um_d_309(u_inputStream_a);
        closePackStream();
        if (DeviceConfig.cacheDecodedStrings) {
            String[] var2 = new String[u_i_r];

            for (int var3 = 0; var3 < u_i_r; var3++) {
                var2[var3] = um_b_241(var3);
            }

            u_astr_a = var2;
            u_ai_d = null;
            u_ab_c = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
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
//#elif DEV_KE970
        return u_ab_c.length + (u_i_t + 1 << 2);
    }

    static void um_a_147(String var0, int var1) {
        um_j_332();
        um_a_144(var0);
        um_w_383(var1);
        um_d_288(u_inputStream_a);
        closePackStream();
    }

    static String um_b_222(int var0) {
        try {
            int var1;
            return (var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0 ? null : new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_332() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_t; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_t = 0;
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

    private static void um_c_269(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
//#elif DEV_KM900
        return u_ab_c.length + (u_i_r + 1 << 2);
    }

    static void um_a_147(String var0, int var1) {
        um_j_361();
        um_a_143(var0);
        um_w_428(var1);
        um_d_312(u_inputStream_a);
        um_i_353();
        if (DeviceConfig.cacheDecodedStrings) {
            String[] var2 = new String[u_i_r];

            for (int var3 = 0; var3 < u_i_r; var3++) {
                var2[var3] = um_b_244(var3);
            }

            u_astr_a = var2;
            u_ai_d = null;
            u_ab_c = null;
        }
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
//#elif DEV_KS360
        return u_ab_c.length + (u_i_r + 1 << 2);
    }

    static void um_a_147(String var0, int var1) {
        um_j_333();
        um_a_144(var0);
        um_w_385(var1);
        um_d_289(u_inputStream_a);
        closePackStream();
        if (DeviceConfig.cacheDecodedStrings) {
            String[] var2 = new String[u_i_r];

            for (int var3 = 0; var3 < u_i_r; var3++) {
                var2[var3] = um_b_222(var3);
            }

            u_astr_a = var2;
            u_ai_d = null;
            u_ab_c = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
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
//#elif DEV_V8
        return u_ab_e.length + (u_i_q + 1 << 2);
    }

    static void um_a_145(String var0, int var1) {
        um_j_330();
        um_a_142(var0);
        um_w_382(var1);
        if (DeviceConfig.hasLzmaCompressedResources && u_z_c) {
            byte[] var2 = um_a_71(var1);
            um_d_286(new ByteArrayInputStream(var2));
        } else {
            um_d_286(u_inputStream_a);
        }

        closePackStream();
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
//#elif DEV_GTM8800
        return u_ab_c.length + (u_i_r + 1 << 2);
    }

    static void um_a_150(String var0, int var1) {
        um_j_362();
        um_a_146(var0);
        um_w_430(var1);
        um_d_313(u_inputStream_a);
        um_i_354();
        if (DeviceConfig.cacheDecodedStrings) {
            String[] var2 = new String[u_i_r];

            for (int var3 = 0; var3 < u_i_r; var3++) {
                var2[var3] = um_b_245(var3);
            }

            u_astr_a = var2;
            u_ai_d = null;
            u_ab_c = null;
        }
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
//#elif DEV_SGHI900
        return u_ab_c.length + (u_i_r + 1 << 2);
    }

    static void um_a_149(String var0, int var1) {
        um_j_357();
        um_a_145(var0);
        um_w_425(var1);
        um_d_308(u_inputStream_a);
        um_i_349();
        if (DeviceConfig.cacheDecodedStrings) {
            String[] var2 = new String[u_i_r];

            for (int var3 = 0; var3 < u_i_r; var3++) {
                var2[var3] = um_b_238(var3);
            }

            u_astr_a = var2;
            u_ai_d = null;
            u_ab_c = null;
        }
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
//#elif DEV_S8000
        return u_ab_c.length + (u_i_r + 1 << 2);
    }

    static void um_a_147(String var0, int var1) {
        um_j_363();
        um_a_144(var0);
        um_w_425(var1);
        um_d_312(u_inputStream_a);
        closePackStream();
        if (DeviceConfig.cacheDecodedStrings) {
            String[] var2 = new String[u_i_r];

            for (int var3 = 0; var3 < u_i_r; var3++) {
                var2[var3] = um_b_244(var3);
            }

            u_astr_a = var2;
            u_ai_d = null;
            u_ab_c = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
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
//#elif DEV_F480
        return u_ab_c.length + (u_i_r + 1 << 2);
    }

    static void um_a_151(String var0, int var1) {
        um_j_360();
        um_a_148(var0);
        um_w_428(var1);
        um_d_311(u_inputStream_a);
        closePackStream();
        if (DeviceConfig.cacheDecodedStrings) {
            String[] var2 = new String[u_i_r];

            for (int var3 = 0; var3 < u_i_r; var3++) {
                var2[var3] = um_b_243(var3);
            }

            u_astr_a = var2;
            u_ai_d = null;
            u_ab_c = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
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
//#elif DEV_Z140V || DEV_ZV10
        return u_ab_c.length + (u_i_q + 1 << 2);
    }

    static void um_a_152(String var0, int var1) {
        um_j_339();
        um_a_149(var0);
        um_z_401(var1);
        um_d_294(u_inputStream_a);
        closePackStream();
        if (DeviceConfig.cacheDecodedStrings) {
            String[] var2 = new String[u_i_q];

            for (int var3 = 0; var3 < u_i_q; var3++) {
                var2[var3] = um_b_227(var3);
            }

            u_astr_a = var2;
            u_ai_d = null;
            u_ab_c = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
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
//#elif DEV_C702
        return u_ab_c.length + (u_i_t + 1 << 2);
    }

    static void um_a_148(String var0, int var1) {
        um_j_334();
        um_a_145(var0);
        um_w_385(var1);
        um_d_290(u_inputStream_a);
        closePackStream();
    }

    static String um_b_224(int var0) {
        try {
            int var1;
            return (var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0 ? null : new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_334() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_t; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_t = 0;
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

    private static void um_c_271(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
//#elif DEV_KURARA
        return u_ab_c.length + (u_i_r + 1 << 2);
    }

    static void um_a_149(String var0, int var1) {
        um_j_359();
        um_a_145(var0);
        um_w_429(var1);
        um_d_310(u_inputStream_a);
        um_i_351();
        if (DeviceConfig.cacheDecodedStrings) {
            String[] var2 = new String[u_i_r];

            for (int var3 = 0; var3 < u_i_r; var3++) {
                var2[var3] = um_b_241(var3);
            }

            u_astr_a = var2;
            u_ai_d = null;
            u_ab_c = null;
        }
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
//#elif DEV_P100
        return u_ab_c.length + (u_i_r + 1 << 2);
    }

    static void um_a_151(String var0, int var1) {
        um_j_359();
        um_a_147(var0);
        um_w_429(var1);
        um_d_310(u_inputStream_a);
        um_i_351();
        if (DeviceConfig.cacheDecodedStrings) {
            String[] var2 = new String[u_i_r];

            for (int var3 = 0; var3 < u_i_r; var3++) {
                var2[var3] = um_b_242(var3);
            }

            u_astr_a = var2;
            u_ai_d = null;
            u_ab_c = null;
        }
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
//#elif DEV_X1
        return u_ab_c.length + (u_i_r + 1 << 2);
    }

    static void um_a_152(String var0, int var1) {
        um_i_354();
        um_a_149(var0);
        um_x_426(var1);
        um_d_312(u_inputStream_a);
        closePackStream();
        if (DeviceConfig.cacheDecodedStrings) {
            String[] var2 = new String[u_i_r];

            for (int var3 = 0; var3 < u_i_r; var3++) {
                var2[var3] = um_b_244(var3);
            }

            u_astr_a = var2;
            u_ai_d = null;
            u_ab_c = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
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
//#else
                for (int var4 = 1; var4 < stringCount + 1; var4++) {
                    stringOffsets[var4] = readIntLECounted(var0);
                }

                stringData = new byte[stringOffsets[stringCount]];
                readFullyCounted(var0, stringData, 0, stringData.length);
            } catch (Exception var5) {
            }

            return stringData.length + (stringCount + 1 << 2);
        }
    }

    static void loadStringTable(String var0, int var1) {
        if (DeviceConfig.useChunkedStringTable) {
            unloadStringTable(var1);
        } else {
            unloadAllStrings();
        }

        openPack(var0);
        openPackEntry(var1);
        if (DeviceConfig.useChunkedStringTable) {
            if (tableSlotByEntry == null) {
                tableSlotByEntry = new int[DeviceConfig.maxStringTableChunks];

                for (int var2 = 0; var2 < DeviceConfig.maxStringTableChunks; var2++) {
                    tableSlotByEntry[var2] = -1;
                }

                tableData = new byte[DeviceConfig.maxStringTableChunks][];
                tableOffsets = new int[DeviceConfig.maxStringTableChunks][];
                tableStringCount = new int[DeviceConfig.maxStringTableChunks];
                if (DeviceConfig.cacheDecodedStrings) {
                    tableStringCache = new String[DeviceConfig.maxStringTableChunks][];
                }
            }

            if (DeviceConfig.hasLzmaCompressedResources && isEntryCompressed) {
                byte[] var3 = readPackEntry(var1);
                ByteArrayInputStream var4 = new ByteArrayInputStream(var3);
                tableSlotByEntry[var1] = readStringTable(var4);
            } else {
                tableSlotByEntry[var1] = readStringTable(packStream);
            }

            closePackStream();
            if (DeviceConfig.cacheDecodedStrings) {
                cacheStringTable(tableSlotByEntry[var1]);
                return;
            }
        } else {
            if (DeviceConfig.hasLzmaCompressedResources && isEntryCompressed) {
                byte[] var5 = readPackEntry(var1);
                readStringTable(new ByteArrayInputStream(var5));
            } else {
                readStringTable(packStream);
            }

            closePackStream();
            if (DeviceConfig.cacheDecodedStrings) {
                cacheAllStrings();
            }
        }
    }

    static String decodeUtf8(byte[] var0, int var1, int var2) {
        char[] var3 = new char[var2];
        int var4 = 0;
        int var5 = var1;
        int var6 = var1 + var2;

        while (var5 < var6) {
            if ((var0[var5] & 128) == 0) {
                var3[var4++] = (char)var0[var5++];
            } else if ((var0[var5] & 224) != 224 || var5 + 2 >= var6 || (var0[var5 + 1] & 192) != 128 || (var0[var5 + 2] & 192) != 128) {
                if ((var0[var5] & 192) != 192 || var5 + 1 >= var6 || (var0[var5 + 1] & 192) != 128) {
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
//#endif
    }

//#if DEV_S40V3A
    static String um_b_225(int var0) {
        if (DeviceConfig.cacheDecodedStrings && u_astr_a != null) {
            return u_astr_a[var0];
        }

        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_c, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_c, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_336() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_o; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_o = 0;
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

    private static void um_c_273(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    static byte[] loadRms(String var0) throws Exception {
//#elif DEV_S40V51MB || DEV_S40V5600KB
    static String um_b_225(int var0) {
        if (DeviceConfig.cacheDecodedStrings && u_astr_a != null) {
            return u_astr_a[var0];
        }

        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_c, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_c, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_336() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_p; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_p = 0;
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

    private static void um_c_273(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    static byte[] loadRms(String var0) throws Exception {
//#elif DEV_S40V6C300
    private static void closeRecordStore() {
        if (u_recordStore_a != null) {
            try {
                u_recordStore_a.closeRecordStore();
            } catch (RecordStoreException var0) {
            }

            u_recordStore_a = null;
        }
    }

    private static void um_c_275(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    static byte[] loadRms(String var0) throws Exception {
//#elif DEV_GS290 || DEV_KP500
    static String um_b_241(int var0) {
        if (DeviceConfig.cacheDecodedStrings && u_astr_a != null) {
            return u_astr_a[var0];
        }

        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_c, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_c, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_358() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_r; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_r = 0;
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

    private static void um_c_290(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    static byte[] loadRms(String var0) throws Exception {
//#elif CFG_hasModuleRemapTables
    static byte[] loadRms(String var0) throws Exception {
//#elif DEV_KM900
    static String um_b_244(int var0) {
        if (DeviceConfig.cacheDecodedStrings && u_astr_a != null) {
            return u_astr_a[var0];
        }

        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_c, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_c, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_361() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_r; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_r = 0;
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

    private static void um_c_293(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    static byte[] loadRms(String var0) throws Exception {
//#elif DEV_KS360
    static String um_b_222(int var0) {
        if (DeviceConfig.cacheDecodedStrings && u_astr_a != null) {
            return u_astr_a[var0];
        }

        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_c, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_c, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_333() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_r; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_r = 0;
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

    private static void um_c_270(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    static byte[] loadRms(String var0) throws Exception {
//#elif DEV_V8
    static String um_b_220(int var0) {
        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_e, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_e, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_e, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_330() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_q; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_e = null;
        u_i_q = 0;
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

    static byte[] loadRms(String var0) throws Exception {
//#elif DEV_GTM8800
    static String um_b_245(int var0) {
        if (DeviceConfig.cacheDecodedStrings && u_astr_a != null) {
            return u_astr_a[var0];
        }

        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_c, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_c, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_362() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_r; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_r = 0;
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

    private static void um_c_295(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    static byte[] loadRms(String var0) throws Exception {
//#elif DEV_SGHI900
    static String um_b_238(int var0) {
        if (DeviceConfig.cacheDecodedStrings && u_astr_a != null) {
            return u_astr_a[var0];
        }

        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_c, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_c, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_357() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_r; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_r = 0;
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

    private static void um_c_289(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    static byte[] loadRms(String var0) throws Exception {
//#elif DEV_S8000
    static String um_b_244(int var0) {
        if (DeviceConfig.cacheDecodedStrings && u_astr_a != null) {
            return u_astr_a[var0];
        }

        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_c, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_c, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_363() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_r; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_r = 0;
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

    private static void um_c_292(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    static byte[] loadRms(String var0) throws Exception {
//#elif DEV_F480
    static String um_b_243(int var0) {
        if (DeviceConfig.cacheDecodedStrings && u_astr_a != null) {
            return u_astr_a[var0];
        }

        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_c, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_c, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_360() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_r; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_r = 0;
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

    private static void um_c_292(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    static byte[] loadRms(String var0) throws Exception {
//#elif DEV_Z140V || DEV_ZV10
    static String um_b_227(int var0) {
        if (DeviceConfig.cacheDecodedStrings && u_astr_a != null) {
            return u_astr_a[var0];
        }

        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_c, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_c, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_339() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_q; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_q = 0;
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

    private static void um_c_275(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    static byte[] loadRms(String var0) throws Exception {
//#elif DEV_KURARA
    static String um_b_241(int var0) {
        if (DeviceConfig.cacheDecodedStrings && u_astr_a != null) {
            return u_astr_a[var0];
        }

        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_c, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_c, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_359() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_r; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_r = 0;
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

    private static void um_c_290(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    static byte[] loadRms(String var0) throws Exception {
//#elif DEV_P100
    static String um_b_242(int var0) {
        if (DeviceConfig.cacheDecodedStrings && u_astr_a != null) {
            return u_astr_a[var0];
        }

        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_c, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_c, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_j_359() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_r; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_r = 0;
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

    private static void um_c_291(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    static byte[] loadRms(String var0) throws Exception {
//#elif DEV_X1
    static String um_b_244(int var0) {
        if (DeviceConfig.cacheDecodedStrings && u_astr_a != null) {
            return u_astr_a[var0];
        }

        try {
            int var1;
            if ((var1 = u_ai_d[var0 + 1] - u_ai_d[var0]) == 0) {
                return null;
            } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                return !u_str_a.equals("UTF-8") ? new String(u_ab_c, u_ai_d[var0], var1, u_str_a) : decodeUtf8(u_ab_c, u_ai_d[var0], var1);
            } else {
                return new String(u_ab_c, u_ai_d[var0], var1, u_str_a);
            }
        } catch (Exception var2) {
            return null;
        }
    }

    static void um_i_354() {
        if (u_astr_a != null) {
            for (int var0 = 0; var0 < u_i_r; var0++) {
                u_astr_a[var0] = null;
            }

            u_astr_a = null;
        }

        u_ai_d = null;
        u_ab_c = null;
        u_i_r = 0;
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

    private static void um_c_292(String var0) throws Exception {
        u_recordStore_a = RecordStore.openRecordStore(var0, true);
    }

    static byte[] loadRms(String var0) throws Exception {
//#else
    static String getString(int var0) {
        if (DeviceConfig.useChunkedStringTable) {
            int var1 = var0 >> DeviceConfig.stringChunkShift;
            int var2 = var0 & (1 << DeviceConfig.stringChunkShift) - 1;
            if (DeviceConfig.cacheDecodedStrings && tableStringCache != null && tableStringCache[var1] != null) {
                return tableStringCache[var1][var2];
            }

            try {
                int var3;
                if ((var3 = tableOffsets[var1][var2 + 1] - tableOffsets[var1][var2]) == 0) {
                    return null;
                } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                    return !textEncoding.equals("UTF-8")
                        ? new String(tableData[var1], tableOffsets[var1][var2], var3, textEncoding)
                        : decodeUtf8(tableData[var1], tableOffsets[var1][var2], var3);
                } else {
                    return new String(tableData[var1], tableOffsets[var1][var2], var3, textEncoding);
                }
            } catch (Exception var4) {
                return null;
            }
        } else {
            if (DeviceConfig.cacheDecodedStrings && stringCache != null) {
                return stringCache[var0];
            }

            try {
                int var5;
                if ((var5 = stringOffsets[var0 + 1] - stringOffsets[var0]) == 0) {
                    return null;
                } else if (DeviceConfig.useBuiltInUtf8Decoder) {
                    return !textEncoding.equals("UTF-8")
                        ? new String(stringData, stringOffsets[var0], var5, textEncoding)
                        : decodeUtf8(stringData, stringOffsets[var0], var5);
                } else {
                    return new String(stringData, stringOffsets[var0], var5, textEncoding);
                }
            } catch (Exception var6) {
                return null;
            }
        }
    }

    static void cacheAllStrings() {
        if (DeviceConfig.useChunkedStringTable) {
            for (int var0 = 0; var0 < DeviceConfig.maxStringTableChunks; var0++) {
                cacheStringTable(var0);
            }
        } else {
            boolean var1 = false;
            String[] var2 = new String[stringCount];

            for (int var3 = 0; var3 < stringCount; var3++) {
                var2[var3] = getString(var3);
            }

            stringCache = var2;
            stringOffsets = null;
            stringData = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
    }

    static void cacheStringTable(int var0) {
        if (DeviceConfig.useChunkedStringTable && tableStringCount[var0] != 0) {
            String[] var1 = new String[tableStringCount[var0]];

            for (int var2 = 0; var2 < tableStringCount[var0]; var2++) {
                var1[var2] = getString(var2 + (var0 << DeviceConfig.stringChunkShift));
            }

            tableStringCache[var0] = var1;
            tableOffsets[var0] = null;
            tableData[var0] = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
    }

    static void unloadAllStrings() {
        if (DeviceConfig.useChunkedStringTable) {
            for (int var0 = 0; var0 < DeviceConfig.maxStringTableChunks; var0++) {
                unloadStringTable(var0);
            }
        } else {
            if (stringCache != null) {
                for (int var1 = 0; var1 < stringCount; var1++) {
                    stringCache[var1] = null;
                }

                stringCache = null;
            }

            stringOffsets = null;
            stringData = null;
            stringCount = 0;
        }
    }

    static void unloadStringTable(int var0) {
        if (DeviceConfig.useChunkedStringTable && tableSlotByEntry != null) {
            int var1;
            if ((var1 = tableSlotByEntry[var0]) == -1) {
                return;
            }

            if (tableStringCache[var1] != null) {
                for (int var2 = 0; var2 < tableStringCount[var1]; var2++) {
                    tableStringCache[var1][var2] = null;
                }

                tableStringCache[var1] = null;
            }

            tableOffsets[var1] = null;
            tableData[var1] = null;
            tableStringCount[var1] = 0;
            tableSlotByEntry[var0] = -1;
        }
    }

    private static void closeRecordStore() {
        if (currentRecordStore != null) {
            try {
                currentRecordStore.closeRecordStore();
            } catch (RecordStoreException var0) {
            }

            currentRecordStore = null;
        }
    }

    private static void openRecordStore(String var0) throws RecordStoreException {
        if (DeviceConfig.openRecordStoreWithVendor && rmsAuthorizationMode != null && rmsSuiteName != null) {
            currentRecordStore = RecordStore.openRecordStore(var0, rmsAuthorizationMode, rmsSuiteName);
        } else {
            currentRecordStore = RecordStore.openRecordStore(var0, true);
        }
    }

    static byte[] loadRms(String var0) {
//#endif
        if (DeviceConfig.recordChunkSize <= 0) {
            return readRmsSingleRecord(var0);
        }

        boolean var1 = false;
        int var2 = 0;
        int var3 = 0;

        try {
            for (; !var1; closeRecordStore()) {
//#if CFG_useCallSerially
                um_c_273(var0 + var2);
                if (u_recordStore_a.getNumRecords() > 0) {
                    var3 += u_recordStore_a.getRecordSize(1);
//#elif DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
                um_c_275(var0 + var2);
                if (u_recordStore_a.getNumRecords() > 0) {
                    var3 += u_recordStore_a.getRecordSize(1);
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
                um_c_290(var0 + var2);
                if (u_recordStore_a.getNumRecords() > 0) {
                    var3 += u_recordStore_a.getRecordSize(1);
//#elif DEV_KE970
                um_c_269(var0 + var2);
                if (u_recordStore_a.getNumRecords() > 0) {
                    var3 += u_recordStore_a.getRecordSize(1);
//#elif DEV_KM900
                um_c_293(var0 + var2);
                if (u_recordStore_a.getNumRecords() > 0) {
                    var3 += u_recordStore_a.getRecordSize(1);
//#elif DEV_KS360
                um_c_270(var0 + var2);
                if (u_recordStore_a.getNumRecords() > 0) {
                    var3 += u_recordStore_a.getRecordSize(1);
//#elif DEV_V8
                um_c_267(var0 + var2);
                if (u_recordStore_a.getNumRecords() > 0) {
                    var3 += u_recordStore_a.getRecordSize(1);
//#elif DEV_GTM8800
                um_c_295(var0 + var2);
                if (u_recordStore_a.getNumRecords() > 0) {
                    var3 += u_recordStore_a.getRecordSize(1);
//#elif DEV_SGHI900
                um_c_289(var0 + var2);
                if (u_recordStore_a.getNumRecords() > 0) {
                    var3 += u_recordStore_a.getRecordSize(1);
//#elif DEV_F480 || DEV_S8000 || DEV_X1
                um_c_292(var0 + var2);
                if (u_recordStore_a.getNumRecords() > 0) {
                    var3 += u_recordStore_a.getRecordSize(1);
//#elif DEV_C702
                um_c_271(var0 + var2);
                if (u_recordStore_a.getNumRecords() > 0) {
                    var3 += u_recordStore_a.getRecordSize(1);
//#elif DEV_P100
                um_c_291(var0 + var2);
                if (u_recordStore_a.getNumRecords() > 0) {
                    var3 += u_recordStore_a.getRecordSize(1);
//#else
                openRecordStore(var0 + var2);
                if (currentRecordStore.getNumRecords() > 0) {
                    var3 += currentRecordStore.getRecordSize(1);
//#endif
                    var2++;
                } else {
                    var1 = true;
                }
            }
        } catch (Exception var4) {
            new StringBuffer().append("ERROR! Failed reading from RMS: ").append(var4);
        }

        if (var3 <= 0) {
            return null;
        }

        byte[] var5 = new byte[var3];
//#if CFG_skipNotifyDestroyedOnExit
        var3 = 0;
//#else
        int var6 = 0;
//#endif

//#if CFG_skipNotifyDestroyedOnExit
        for (int var6 = 0; var6 < var2; var6++) {
            byte[] var7;
            System.arraycopy(var7 = loadRms(var0 + var6), 0, var5, var3, var7.length);
            var3 += var7.length;
//#else
        for (int var7 = 0; var7 < var2; var7++) {
            byte[] var8;
            System.arraycopy(var8 = loadRms(var0 + var7), 0, var5, var6, var8.length);
            var6 += var8.length;
//#endif
        }

        return var5;
    }

//#if CFG_skipNotifyDestroyedOnExit
    private static byte[] readRmsSingleRecord(String var0) throws Exception {
//#else
    private static byte[] readRmsSingleRecord(String var0) {
//#endif
        byte[] var1 = null;

        try {
//#if CFG_useCallSerially
            um_c_273(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                var1 = u_recordStore_a.getRecord(1);
//#elif DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
            um_c_275(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                var1 = u_recordStore_a.getRecord(1);
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
            um_c_290(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                var1 = u_recordStore_a.getRecord(1);
//#elif DEV_KE970
            um_c_269(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                var1 = u_recordStore_a.getRecord(1);
//#elif DEV_KM900
            um_c_293(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                var1 = u_recordStore_a.getRecord(1);
//#elif DEV_KS360
            um_c_270(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                var1 = u_recordStore_a.getRecord(1);
//#elif DEV_V8
            um_c_267(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                var1 = u_recordStore_a.getRecord(1);
//#elif DEV_GTM8800
            um_c_295(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                var1 = u_recordStore_a.getRecord(1);
//#elif DEV_SGHI900
            um_c_289(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                var1 = u_recordStore_a.getRecord(1);
//#elif DEV_F480 || DEV_S8000 || DEV_X1
            um_c_292(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                var1 = u_recordStore_a.getRecord(1);
//#elif DEV_C702
            um_c_271(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                var1 = u_recordStore_a.getRecord(1);
//#elif DEV_P100
            um_c_291(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                var1 = u_recordStore_a.getRecord(1);
//#else
            openRecordStore(var0);
            if (currentRecordStore.getNumRecords() > 0) {
                var1 = currentRecordStore.getRecord(1);
//#endif
            }
        } catch (RecordStoreException var2) {
            new StringBuffer().append("ERROR! Failed reading from RMS: ").append(var2);
            var1 = null;
        }

        closeRecordStore();
        return var1;
    }

//#if CFG_skipNotifyDestroyedOnExit
    static void saveRms(String var0, byte[] var1) throws Exception {
//#else
    static void saveRms(String var0, byte[] var1) {
//#endif
        if (DeviceConfig.recordChunkSize > 0) {
            int var2 = 0;
            int var3 = var1.length;

            for (int var4 = 0; var3 > 0; var4++) {
                writeRmsRecord(var0 + var4, var1, var2, DeviceConfig.recordChunkSize < var3 ? DeviceConfig.recordChunkSize : var3);
                var2 += DeviceConfig.recordChunkSize;
                var3 -= DeviceConfig.recordChunkSize;
            }
        } else {
            writeRmsRecord(var0, var1, 0, var1.length);
        }
    }

//#if CFG_skipNotifyDestroyedOnExit
    private static void writeRmsRecord(String var0, byte[] var1, int var2, int var3) throws Exception {
//#else
    private static void writeRmsRecord(String var0, byte[] var1, int var2, int var3) {
//#endif
        try {
//#if CFG_useCallSerially
            um_c_273(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, var1, var2, var3);
//#elif DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
            um_c_275(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, var1, var2, var3);
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
            um_c_290(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, var1, var2, var3);
//#elif DEV_KE970
            um_c_269(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, var1, var2, var3);
//#elif DEV_KM900
            um_c_293(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, var1, var2, var3);
//#elif DEV_KS360
            um_c_270(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, var1, var2, var3);
//#elif DEV_V8
            um_c_267(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, var1, var2, var3);
//#elif DEV_GTM8800
            um_c_295(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, var1, var2, var3);
//#elif DEV_SGHI900
            um_c_289(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, var1, var2, var3);
//#elif DEV_F480 || DEV_S8000 || DEV_X1
            um_c_292(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, var1, var2, var3);
//#elif DEV_C702
            um_c_271(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, var1, var2, var3);
//#elif DEV_P100
            um_c_291(var0);
            if (u_recordStore_a.getNumRecords() > 0) {
                u_recordStore_a.setRecord(1, var1, var2, var3);
//#else
            openRecordStore(var0);
            if (currentRecordStore.getNumRecords() > 0) {
                currentRecordStore.setRecord(1, var1, var2, var3);
//#endif
            } else {
//#if CFG_skipNotifyDestroyedOnExit
                u_recordStore_a.addRecord(var1, var2, var3);
//#else
                currentRecordStore.addRecord(var1, var2, var3);
//#endif
            }
        } catch (RecordStoreException var4) {
        }

        closeRecordStore();
    }

//#if DEV_S40V3A
    public static void um_d_283(int var0) {
        if (var0 != u_i_p || u_ai_e == null) {
            u_i_p = var0;
            if (u_ai_e == null) {
                u_ai_e = new int[DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize];
//#elif DEV_S40V51MB || DEV_S40V5600KB
    public static void um_d_283(int var0) {
        if (var0 != u_i_q || u_ai_e == null) {
            u_i_q = var0;
            if (u_ai_e == null) {
                u_ai_e = new int[DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize];
//#elif DEV_F480 || DEV_GS290 || DEV_GTM8800 || DEV_KM900 || DEV_KP500 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_S8000 || DEV_SGHI900 || DEV_X1
    public static void setTranslucentFillColor(int var0) {
        if (var0 != u_i_s || DeviceConfig.useImageForTranslucentFillTile && u_image_b == null || !DeviceConfig.useImageForTranslucentFillTile && u_ai_e == null
            )
         {
            u_i_s = var0;
            if (DeviceConfig.useImageForTranslucentFillTile
                && DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize < DeviceConfig.spriteScratchBufferSize) {
                u_ai_e = AnimatedSprite.sharedDecodeBuffer;
            }

            if (u_ai_e == null) {
                u_ai_e = new int[DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize];
//#elif DEV_KE970
    public static void setTranslucentFillColor(int var0) {
        if (var0 != u_i_u || DeviceConfig.useImageForTranslucentFillTile && u_image_b == null || !DeviceConfig.useImageForTranslucentFillTile && u_ai_e == null
            )
         {
            u_i_u = var0;
            if (DeviceConfig.useImageForTranslucentFillTile
                && DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize < DeviceConfig.spriteScratchBufferSize) {
                u_ai_e = AnimatedSprite.sharedDecodeBuffer;
            }

            if (u_ai_e == null) {
                u_ai_e = new int[DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize];
//#elif DEV_V8
    public static void um_d_277(int var0) {
        if (var0 != u_i_r || u_ai_e == null) {
            u_i_r = var0;
            if (u_ai_e == null) {
                u_ai_e = new int[DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize];
//#elif DEV_Z140V || DEV_ZV10
    public static void um_d_285(int var0) {
        if (var0 != u_i_r || u_ai_e == null) {
            u_i_r = var0;
            if (u_ai_e == null) {
                u_ai_e = new int[DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize];
//#elif DEV_C702
    public static void um_d_281(int var0) {
        if (var0 != u_i_u || u_ai_e == null) {
            u_i_u = var0;
            if (u_ai_e == null) {
                u_ai_e = new int[DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize];
//#else
    private static InputStream openRmsAsStream(String var0) {
        rmsPackData = null;

        try {
            rmsPackData = loadRms(var0);
        } catch (Exception var1) {
        }

        return rmsPackData != null ? new ByteArrayInputStream(rmsPackData) : null;
    }

    public static void setTranslucentFillColor(int var0) {
        if (var0 != translucentFillColor
            || DeviceConfig.useImageForTranslucentFillTile && fillImage == null
            || !DeviceConfig.useImageForTranslucentFillTile && fillBuffer == null) {
            translucentFillColor = var0;
            if (DeviceConfig.useImageForTranslucentFillTile
                && DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize < DeviceConfig.spriteScratchBufferSize) {
                fillBuffer = AnimatedSprite.sharedDecodeBuffer;
            }

            if (fillBuffer == null) {
                fillBuffer = new int[DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize];
//#endif
            }

            int var1 = DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize;

            while (var1 > 0) {
//#if DEV_C702 || DEV_S40V3A || DEV_S40V51MB || DEV_S40V5600KB || DEV_V8 || DEV_Z140V || DEV_ZV10
                u_ai_e[--var1] = var0;
//#elif DEV_S40V6C300
                u_ai_e[--var1] = var0;
            }

            if (DeviceConfig.useImageForTranslucentFillTile) {
                u_image_b = createRgbImage(u_ai_e, DeviceConfig.translucentFillTileSize, DeviceConfig.translucentFillTileSize, true);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_SGHI900
                u_ai_e[--var1] = var0;
            }

            if (DeviceConfig.useImageForTranslucentFillTile) {
                u_image_b = um_a_212(u_ai_e, DeviceConfig.translucentFillTileSize, DeviceConfig.translucentFillTileSize, true);
//#elif DEV_KE970
                u_ai_e[--var1] = var0;
            }

            if (DeviceConfig.useImageForTranslucentFillTile) {
                u_image_b = um_a_205(u_ai_e, DeviceConfig.translucentFillTileSize, DeviceConfig.translucentFillTileSize, true);
//#elif DEV_KS360
                u_ai_e[--var1] = var0;
            }

            if (DeviceConfig.useImageForTranslucentFillTile) {
                u_image_b = um_a_206(u_ai_e, DeviceConfig.translucentFillTileSize, DeviceConfig.translucentFillTileSize, true);
//#elif DEV_F480 || DEV_GTM8800 || DEV_X1
                u_ai_e[--var1] = var0;
            }

            if (DeviceConfig.useImageForTranslucentFillTile) {
                u_image_b = um_a_216(u_ai_e, DeviceConfig.translucentFillTileSize, DeviceConfig.translucentFillTileSize, true);
//#elif DEV_S8000
                u_ai_e[--var1] = var0;
            }

            if (DeviceConfig.useImageForTranslucentFillTile) {
                u_image_b = um_a_213(u_ai_e, DeviceConfig.translucentFillTileSize, DeviceConfig.translucentFillTileSize, true);
//#elif DEV_P100
                u_ai_e[--var1] = var0;
            }

            if (DeviceConfig.useImageForTranslucentFillTile) {
                u_image_b = um_a_214(u_ai_e, DeviceConfig.translucentFillTileSize, DeviceConfig.translucentFillTileSize, true);
//#else
                fillBuffer[--var1] = var0;
            }

            if (DeviceConfig.useImageForTranslucentFillTile) {
                fillImage = createRgbImage(fillBuffer, DeviceConfig.translucentFillTileSize, DeviceConfig.translucentFillTileSize, true);
//#endif
            }
        }
    }

    public static void fillRectTranslucent(Graphics var0, int var1, int var2, int var3, int var4) {
//#if CFG_skipNotifyDestroyedOnExit
        int var5 = var0.getClipX();
        int var6 = var0.getClipY();
        int var7 = var0.getClipWidth();
        int var8 = var0.getClipHeight();
//#else
        if (DeviceConfig.maybeSupportsScaledRendering && AnimatedSprite.isScaledRendering) {
            var1 = AnimatedSprite.scaleX(var1);
            var2 = AnimatedSprite.scaleY(var2);
            var3 = AnimatedSprite.scaleX(var3);
            var4 = AnimatedSprite.scaleY(var4);
        }

        int var5 = getClipX(var0);
        int var6 = getClipY(var0);
        int var7 = getClipWidth(var0);
        int var8 = getClipHeight(var0);
//#endif
        int var9 = var1 > var5 ? var1 : var5;
        int var10 = var2 > var6 ? var2 : var6;
//#if DEV_S40V3A
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_253(var0, var9, var10, var3, var4);
            if (var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_175(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_S40V51MB || DEV_S40V5600KB
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_253(var0, var9, var10, var3, var4);
            if (var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_174(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_S40V6C300
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_255(var0, var9, var10, var3, var4);
            if (!DeviceConfig.useImageForTranslucentFillTile && var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_174(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_GS290 || DEV_KP500
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_268(var0, var9, var10, var3, var4);
            if (!DeviceConfig.useImageForTranslucentFillTile && var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_171(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_KE970
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_249(var0, var9, var10, var3, var4);
            if (!DeviceConfig.useImageForTranslucentFillTile && var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_170(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_KM900
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_271(var0, var9, var10, var3, var4);
            if (!DeviceConfig.useImageForTranslucentFillTile && var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_170(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_KS360
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_250(var0, var9, var10, var3, var4);
            if (!DeviceConfig.useImageForTranslucentFillTile && var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_170(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_V8
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_247(var0, var9, var10, var3, var4);
            if (var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_169(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_GTM8800
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_273(var0, var9, var10, var3, var4);
            if (!DeviceConfig.useImageForTranslucentFillTile && var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_174(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_SGHI900
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_267(var0, var9, var10, var3, var4);
            if (!DeviceConfig.useImageForTranslucentFillTile && var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_172(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_S8000
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_271(var0, var9, var10, var3, var4);
            if (!DeviceConfig.useImageForTranslucentFillTile && var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_172(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_F480
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_270(var0, var9, var10, var3, var4);
            if (!DeviceConfig.useImageForTranslucentFillTile && var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_176(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_Z140V || DEV_ZV10
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_255(var0, var9, var10, var3, var4);
            if (var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_176(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_C702
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_251(var0, var9, var10, var3, var4);
            if (var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_171(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_KURARA
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_268(var0, var9, var10, var3, var4);
            if (!DeviceConfig.useImageForTranslucentFillTile && var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_173(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_P100
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_269(var0, var9, var10, var3, var4);
            if (!DeviceConfig.useImageForTranslucentFillTile && var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_175(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#elif DEV_X1
        var3 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        var4 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var3 > 0 && var4 > 0) {
            um_b_271(var0, var9, var10, var3, var4);
            if (!DeviceConfig.useImageForTranslucentFillTile && var3 * var4 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var11 = var4;
                int var12 = var3;
                int var13 = var10;
                var4 = var9;
                var3 = var3;
                int[] var14 = u_ai_e;
                um_a_176(var0, var14, 0, var3, var4, var13, var12, var11, true, true, 0);
//#else
        int var11 = (var1 + var3 < var5 + var7 ? var1 + var3 : var5 + var7) - var9;
        int var12 = (var2 + var4 < var6 + var8 ? var2 + var4 : var6 + var8) - var10;
        if (var11 > 0 && var12 > 0) {
            setClip(var0, var9, var10, var11, var12);
            if (!DeviceConfig.useImageForTranslucentFillTile && var11 * var12 < DeviceConfig.translucentFillTileSize * DeviceConfig.translucentFillTileSize) {
                int var13 = var12;
                int var14 = var11;
                int var15 = var10;
                int var16 = var9;
                int var17 = var11;
                int[] var18 = fillBuffer;
                drawRgb(var0, var18, 0, var17, var16, var15, var14, var13, true, true, 0);
//#endif
            } else {
//#if CFG_skipNotifyDestroyedOnExit
                var3 += var9;
                var4 += var10;
//#else
                var11 += var9;
                var12 += var10;
//#endif

//#if DEV_S40V3A
                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        int var17 = DeviceConfig.translucentFillTileSize;
                        int var18 = DeviceConfig.translucentFillTileSize;
                        int var19 = var16;
                        int var20 = var15;
                        int var21 = DeviceConfig.translucentFillTileSize;
                        int[] var22 = u_ai_e;
                        um_a_175(var0, var22, 0, var21, var20, var19, var18, var17, true, true, 0);
//#elif DEV_S40V51MB || DEV_S40V5600KB
                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        int var17 = DeviceConfig.translucentFillTileSize;
                        int var18 = DeviceConfig.translucentFillTileSize;
                        int var19 = var16;
                        int var20 = var15;
                        int var21 = DeviceConfig.translucentFillTileSize;
                        int[] var22 = u_ai_e;
                        um_a_174(var0, var22, 0, var21, var20, var19, var18, var17, true, true, 0);
//#elif DEV_GTM8800 || DEV_S40V6C300
                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        if (DeviceConfig.useImageForTranslucentFillTile) {
                            um_a_172(var0, u_image_b, var15, var16, 20);
                        } else {
                            int var17 = DeviceConfig.translucentFillTileSize;
                            int var18 = DeviceConfig.translucentFillTileSize;
                            int var19 = var16;
                            int var20 = var15;
                            int var21 = DeviceConfig.translucentFillTileSize;
                            int[] var22 = u_ai_e;
                            um_a_174(var0, var22, 0, var21, var20, var19, var18, var17, true, true, 0);
                        }
//#elif DEV_GS290 || DEV_KP500
                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        if (DeviceConfig.useImageForTranslucentFillTile) {
                            um_a_169(var0, u_image_b, var15, var16, 20);
                        } else {
                            int var17 = DeviceConfig.translucentFillTileSize;
                            int var18 = DeviceConfig.translucentFillTileSize;
                            int var19 = var16;
                            int var20 = var15;
                            int var21 = DeviceConfig.translucentFillTileSize;
                            int[] var22 = u_ai_e;
                            um_a_171(var0, var22, 0, var21, var20, var19, var18, var17, true, true, 0);
                        }
//#elif DEV_KE970 || DEV_KM900 || DEV_KS360
                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        if (DeviceConfig.useImageForTranslucentFillTile) {
                            um_a_168(var0, u_image_b, var15, var16, 20);
                        } else {
                            int var17 = DeviceConfig.translucentFillTileSize;
                            int var18 = DeviceConfig.translucentFillTileSize;
                            int var19 = var16;
                            int var20 = var15;
                            int var21 = DeviceConfig.translucentFillTileSize;
                            int[] var22 = u_ai_e;
                            um_a_170(var0, var22, 0, var21, var20, var19, var18, var17, true, true, 0);
                        }
//#elif DEV_V8
                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        int var17 = DeviceConfig.translucentFillTileSize;
                        int var18 = DeviceConfig.translucentFillTileSize;
                        int var19 = var16;
                        int var20 = var15;
                        int var21 = DeviceConfig.translucentFillTileSize;
                        int[] var22 = u_ai_e;
                        um_a_169(var0, var22, 0, var21, var20, var19, var18, var17, true, true, 0);
//#elif DEV_SGHI900
                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        if (DeviceConfig.useImageForTranslucentFillTile) {
                            um_a_170(var0, u_image_b, var15, var16, 20);
                        } else {
                            int var17 = DeviceConfig.translucentFillTileSize;
                            int var18 = DeviceConfig.translucentFillTileSize;
                            int var19 = var16;
                            int var20 = var15;
                            int var21 = DeviceConfig.translucentFillTileSize;
                            int[] var22 = u_ai_e;
                            um_a_172(var0, var22, 0, var21, var20, var19, var18, var17, true, true, 0);
                        }
//#elif DEV_S8000
                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        if (DeviceConfig.useImageForTranslucentFillTile) {
                            um_a_169(var0, u_image_b, var15, var16, 20);
                        } else {
                            int var17 = DeviceConfig.translucentFillTileSize;
                            int var18 = DeviceConfig.translucentFillTileSize;
                            int var19 = var16;
                            int var20 = var15;
                            int var21 = DeviceConfig.translucentFillTileSize;
                            int[] var22 = u_ai_e;
                            um_a_172(var0, var22, 0, var21, var20, var19, var18, var17, true, true, 0);
                        }
//#elif DEV_F480
                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        if (DeviceConfig.useImageForTranslucentFillTile) {
                            um_a_173(var0, u_image_b, var15, var16, 20);
                        } else {
                            int var17 = DeviceConfig.translucentFillTileSize;
                            int var18 = DeviceConfig.translucentFillTileSize;
                            int var19 = var16;
                            int var20 = var15;
                            int var21 = DeviceConfig.translucentFillTileSize;
                            int[] var22 = u_ai_e;
                            um_a_176(var0, var22, 0, var21, var20, var19, var18, var17, true, true, 0);
                        }
//#elif DEV_Z140V || DEV_ZV10
                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        int var17 = DeviceConfig.translucentFillTileSize;
                        int var18 = DeviceConfig.translucentFillTileSize;
                        int var19 = var16;
                        int var20 = var15;
                        int var21 = DeviceConfig.translucentFillTileSize;
                        int[] var22 = u_ai_e;
                        um_a_176(var0, var22, 0, var21, var20, var19, var18, var17, true, true, 0);
//#elif DEV_C702
                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        int var17 = DeviceConfig.translucentFillTileSize;
                        int var18 = DeviceConfig.translucentFillTileSize;
                        int var19 = var16;
                        int var20 = var15;
                        int var21 = DeviceConfig.translucentFillTileSize;
                        int[] var22 = u_ai_e;
                        um_a_171(var0, var22, 0, var21, var20, var19, var18, var17, true, true, 0);
//#elif DEV_KURARA
                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        if (DeviceConfig.useImageForTranslucentFillTile) {
                            um_a_170(var0, u_image_b, var15, var16, 20);
                        } else {
                            int var17 = DeviceConfig.translucentFillTileSize;
                            int var18 = DeviceConfig.translucentFillTileSize;
                            int var19 = var16;
                            int var20 = var15;
                            int var21 = DeviceConfig.translucentFillTileSize;
                            int[] var22 = u_ai_e;
                            um_a_173(var0, var22, 0, var21, var20, var19, var18, var17, true, true, 0);
                        }
//#elif DEV_P100
                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        if (DeviceConfig.useImageForTranslucentFillTile) {
                            um_a_172(var0, u_image_b, var15, var16, 20);
                        } else {
                            int var17 = DeviceConfig.translucentFillTileSize;
                            int var18 = DeviceConfig.translucentFillTileSize;
                            int var19 = var16;
                            int var20 = var15;
                            int var21 = DeviceConfig.translucentFillTileSize;
                            int[] var22 = u_ai_e;
                            um_a_175(var0, var22, 0, var21, var20, var19, var18, var17, true, true, 0);
                        }
//#elif DEV_X1
                for (int var15 = var9; var15 < var3; var15 += DeviceConfig.translucentFillTileSize) {
                    for (int var16 = var10; var16 < var4; var16 += DeviceConfig.translucentFillTileSize) {
                        if (DeviceConfig.useImageForTranslucentFillTile) {
                            um_a_174(var0, u_image_b, var15, var16, 20);
                        } else {
                            int var17 = DeviceConfig.translucentFillTileSize;
                            int var18 = DeviceConfig.translucentFillTileSize;
                            int var19 = var16;
                            int var20 = var15;
                            int var21 = DeviceConfig.translucentFillTileSize;
                            int[] var22 = u_ai_e;
                            um_a_176(var0, var22, 0, var21, var20, var19, var18, var17, true, true, 0);
                        }
//#else
                for (int var19 = var9; var19 < var11; var19 += DeviceConfig.translucentFillTileSize) {
                    for (int var20 = var10; var20 < var12; var20 += DeviceConfig.translucentFillTileSize) {
                        if (DeviceConfig.useImageForTranslucentFillTile) {
                            drawImage(var0, fillImage, var19, var20, 20);
                        } else {
                            int var21 = DeviceConfig.translucentFillTileSize;
                            int var22 = DeviceConfig.translucentFillTileSize;
                            int var23 = var20;
                            int var24 = var19;
                            int var25 = DeviceConfig.translucentFillTileSize;
                            int[] var26 = fillBuffer;
                            drawRgb(var0, var26, 0, var25, var24, var23, var22, var21, true, true, 0);
                        }
//#endif
                    }
                }
            }

//#if CFG_useCallSerially
            um_b_253(var0, var5, var6, var7, var8);
//#elif DEV_S40V6C300 || DEV_Z140V || DEV_ZV10
            um_b_255(var0, var5, var6, var7, var8);
//#elif DEV_KU990
            setClip(var0, var5, var6, var7, var8);
        }
    }

    static void drawAlphaRect(Graphics var0, int var1, int var2, int var3, int var4, int var5) {
        int var6 = var5 >> 24 & 0xFF;
        var5 &= 16777215;
        drawAlphaLine(var0, var1 + 1, var2, var1 + var3, var2, var5, var6, var6);
        drawAlphaLine(var0, var1, var2, var1, var2 + var4, var5, var6, var6);
        drawAlphaLine(var0, var1 + var3, var2 + var4, var1 + var3, var2, var5, var6, var6);
        drawAlphaLine(var0, var1 + var3 + 1, var2 + var4, var1, var2 + var4, var5, var6, var6);
    }

    private static final void blendAdditive(int[] var0, int var1, int var2, int var3, int[] var4, int var5, int var6, int var7, int var8, int var9) {
        int var10 = 0;
        int var11 = var5;

        while (var11 != var7) {
            int var12 = var1 + var2;

            for (int var13 = var8; var13 >= 0; var13--) {
                int var14 = var0[var12];
                int var15 = var4[var10];
                int var16 = var14 & 0xFF0000;
                int var17 = var14 & 0xFF00;
                int var18 = var14 & 0xFF;
                int var19 = var15 & 0xFF0000;
                int var20 = var15 & 0xFF00;
                int var21 = var15 & 0xFF;
                int var22;
                if ((var22 = var16 + var19) > 16711680) {
                    var22 = 16711680;
                }

                int var23;
                if ((var23 = var17 + var20) > 65280) {
                    var23 = 65280;
                }

                int var24;
                if ((var24 = var18 + var21) > 255) {
                    var24 = 255;
                }

                var4[var10] = 0xFF000000 | var22 | var23 | var24;
                var12 += var9;
                var10++;
            }

            var1 += var3;
            var11 += var6;
        }
    }

    private static final void blendModulate(int[] var0, int var1, int var2, int var3, int[] var4, int var5, int var6, int var7, int var8, int var9) {
        int var10 = 0;
        int var11 = var5;

        while (var11 != var7) {
            int var12 = var1 + var2;

            for (int var13 = var8; var13 >= 0; var13--) {
                int var14 = var0[var12];
                int var15 = var4[var10];
                int var16 = (var14 & 0xFF0000) >> 16;
                int var17 = (var14 & 0xFF00) >> 8;
                int var18 = var14 & 0xFF;
                int var19 = (var15 & 0xFF0000) >> 16;
                int var20 = (var15 & 0xFF00) >> 8;
                int var21 = var15 & 0xFF;
                int var22;
                if ((var22 = (var16 * var19 >> 6) + var19) > 255) {
                    var22 = 255;
                }

                int var23;
                if ((var23 = (var17 * var20 >> 6) + var20) > 255) {
                    var23 = 255;
                }

                int var24;
                if ((var24 = (var18 * var21 >> 6) + var21) > 255) {
                    var24 = 255;
                }

                var4[var10] = 0xFF000000 | var22 << 16 | var23 << 8 | var24;
                var12 += var9;
                var10++;
            }

            var1 += var3;
            var11 += var6;
        }
    }

    private static final int[] applyGrayscale(int[] var0, int[] var1, int var2, int var3, int var4, boolean var5, boolean var6) {
        int var7 = var2;
        if (var4 < 0) {
            if (var3 <= 0) {
                while (var7 != 0) {
                    int var8;
                    int var9 = ((var8 = var0[--var7]) & 0xFF0000) >> 16 & 0xFF;
                    var1[var7] = var8 & -65536 | var9 << 8 | var9;
                }
            } else if (var3 < 255) {
                while (var7 != 0) {
                    int var10;
                    int var11 = ((var10 = var0[--var7]) & 0xFF0000) >> 16 & 0xFF;
                    var1[var7] = var10 & -65536;
                    int var12 = (var10 & 0xFF00) >> 8 & 0xFF;
                    int var13 = var11 + ((var12 - var11) * var3 >> 8);
                    var1[var7] |= (var13 & 0xFF) << 8;
                    var12 = var10 & 0xFF;
                    int var14 = var11 + ((var12 - var11) * var3 >> 8);
                    var1[var7] |= var14 & 0xFF;
                }
            } else {
                var1 = var0;
            }
        } else {
            resultHasAlpha = true;
            if (var6) {
                while (var7 != 0) {
                    int var15;
                    int var16 = ((var15 = var0[--var7]) & 0xFF0000) >> 16 & 0xFF;
                    int var17 = ((var0[var7] >> 24 & 0xFF) * var4 >> 8 & 0xFF) << 24;
                    var1[var7] = var17 | var16 << 16 | var16 << 8 | var16;
                }
            } else if (var5) {
                var4 <<= 24;

                while (var7 != 0) {
                    int var18;
                    if (((var18 = var0[--var7]) & 16711935) != 16711935) {
                        int var19 = (var18 & 0xFF0000) >> 16 & 0xFF;
                        var1[var7] = var4 | var19 << 16 | var19 << 8 | var19;
                    } else {
                        var1[var7] = 0;
                    }
                }
            } else {
                var4 <<= 24;

                while (var7 != 0) {
                    int var20;
                    int var21 = ((var20 = var0[--var7]) & 0xFF0000) >> 16 & 0xFF;
                    var1[var7] = var4 | var21 << 16 | var21 << 8 | var21;
                }
            }
        }

        return var1;
    }

    private static final int[] applyConstantAlpha(int[] var0, int[] var1, int var2, int var3, boolean var4, boolean var5) {
        var3 = (var3 < 0 ? 0 : (var3 > 255 ? 255 : var3)) & 0xFF;
        if (var5) {
            while (var2 > 0) {
                int var6 = ((var0[--var2] >> 24 & 0xFF) * var3 >> 8 & 0xFF) << 24;
                var1[var2] = var0[var2] & 16777215 | var6;
            }
        } else if (var4) {
            var3 <<= 24;

            while (var2 > 0) {
                if ((var0[--var2] & 16777215) != 16711935) {
                    var1[var2] = var0[var2] & 16777215 | var3;
                } else {
                    var1[var2] = 0;
                }
            }
        } else {
            var3 <<= 24;

            while (var2 > 0) {
                var1[--var2] = var0[var2] & 16777215 | var3;
            }
        }

        resultHasAlpha = true;
        return var1;
    }

    private static final int[] applyScaleAndAlpha(
        Graphics var0, int[] var1, int[] var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, boolean var10
    ) {
        int var11 = var1.length;
        int var12 = 0;
        int var13 = var5 * var7 / 100 + 1;
        int var14 = var6 * var7 / 100 + 1;
        int var15;
        int var16 = var15 = var2.length / var13;
        int var17 = var4;
        if (var8 < 0) {
            for (int var18 = 0; var18 < var14; var18++) {
                int var19 = var14;
                int var20 = var6;
                int var21 = var18 * var20 / var19 * var5;

                for (int var22 = 0; var22 < var13; var22++) {
                    int var23 = var13;
                    int var24 = var5;
                    int var25;
                    if ((var25 = var21 + var22 * var24 / var23) < var11) {
                        var2[var12++] = var1[var25];
                    } else {
                        var2[var12++] = 0;
                    }
                }

                if (--var16 == 0) {
                    drawRgbSimple(var0, var2, 0, var13, var3, var17, var13, var15, var9);
                    var17 += var15;
                    var16 = var15;
                    var12 = 0;
                }
            }
        } else if (!var10 && !var9) {
            var9 = true;
            var8 <<= 24;

            for (int var26 = 0; var26 < var14; var26++) {
                int var27 = var14;
                int var28 = var6;
                int var29 = var26 * var28 / var27 * var5;

                for (int var30 = 0; var30 < var13; var30++) {
                    int var31 = var13;
                    int var32 = var5;
                    int var33;
                    if ((var33 = var29 + var30 * var32 / var31) < var11) {
                        var2[var12++] = var8 | var1[var33] & 16777215;
                    } else {
                        var2[var12++] = 0;
                    }
                }

                if (--var16 == 0) {
                    drawRgbSimple(var0, var2, 0, var13, var3, var17, var13, var15, true);
                    var17 += var15;
                    var16 = var15;
                    var12 = 0;
                }
            }
        } else if (!var10 && var9) {
            var9 = true;
            var8 <<= 24;

            for (int var34 = 0; var34 < var14; var34++) {
                int var35 = var14;
                int var36 = var6;
                int var37 = var34 * var36 / var35 * var5;

                for (int var38 = 0; var38 < var13; var38++) {
                    int var39 = var13;
                    int var40 = var5;
                    int var41;
                    if ((var41 = var37 + var38 * var40 / var39) < var11) {
                        int var42;
                        if ((var42 = var1[var41] & 16777215) != 16711935) {
                            var2[var12++] = var8 | var42;
                        } else {
                            var2[var12++] = 0;
                        }
                    } else {
                        var2[var12++] = 0;
                    }
                }

                if (--var16 == 0) {
                    drawRgbSimple(var0, var2, 0, var13, var3, var17, var13, var15, true);
                    var17 += var15;
                    var16 = var15;
                    var12 = 0;
                }
            }
        } else {
            var9 = true;

            for (int var43 = 0; var43 < var14; var43++) {
                int var44 = var14;
                int var45 = var6;
                int var46 = var43 * var45 / var44 * var5;

                for (int var47 = 0; var47 < var13; var47++) {
                    int var48 = var13;
                    int var49 = var5;
                    int var50;
                    if ((var50 = var46 + var47 * var49 / var48) < var11) {
                        int var51 = ((var1[var50] >> 24 & 0xFF) * var8 >> 8 & 0xFF) << 24;
                        var2[var12++] = var51 | var1[var50] & 16777215;
                    } else {
                        var2[var12++] = 0;
                    }
                }

                if (--var16 == 0) {
                    drawRgbSimple(var0, var2, 0, var13, var3, var17, var13, var15, true);
                    var17 += var15;
                    var16 = var15;
                    var12 = 0;
                }
            }
        }

        if (var16 != var15) {
            drawRgbSimple(var0, var2, 0, var13, var3, var17, var13, var15 - var16, var9);
        }

        return null;
    }

    private static final int[] applyHighlightBand(Graphics var0, int[] var1, int[] var2, int var3, int var4, int var5, int var6, boolean var7) {
        if (DeviceConfig.hasHighlightBandEffect) {
            int var8 = effectParams[8][1];
            int var9 = effectParams[8][2];
            int var10 = effectParams[8][3] & 16777215;
            int var11 = effectParams[8][5];
            int var12 = (1 << var11) - 1;
            int var13 = 0;
            if (effectParams[8][4] != 0) {
                int var14;
                var8 = (var14 = var8 - var3) - (var9 >> 1);
            }

            drawRgbSimple(var0, var1, 0, var5, var3, var4, var5, var6, true);
            if (!var7) {
                for (int var15 = 0; var15 < var6; var15++) {
                    for (int var16 = 0; var16 < var5; var16++) {
                        int var17 = 0;
                        if (var16 > var8 && var16 < var8 + var9 && (var1[var13] & 0xFF000000) != 0) {
                            var17 = var12
                                - (((var16 - (var8 + (var9 >> 1)) < 0 ? -(var16 - (var8 + (var9 >> 1))) : var16 - (var8 + (var9 >> 1))) << var11) - 1)
                                    / (var9 >> 1);
                        }

                        var2[var13] = (var17 & 0xFF) << 24 | var10;
                        var13++;
                    }
                }
            } else {
                for (int var18 = 0; var18 < var6; var18++) {
                    for (int var19 = 0; var19 < var5; var19++) {
                        int var20 = 0;
                        if (var19 > var8 && var19 < var8 + var9 && (var1[var13] & 0xFF000000) != 0) {
                            var20 = var12
                                - ((var19 - (var8 + (var9 >> 1)) < 0 ? -(var19 - (var8 + (var9 >> 1))) : var19 - (var8 + (var9 >> 1))) << var11) / (var9 >> 1);
                        }

                        int var21 = (var1[var13] >> 24 & 0xFF) * var20 >> 8;
                        var2[var13] = (var21 & 0xFF) << 24 | var10;
                        var13++;
                    }
                }
            }

            resultHasAlpha = true;
            return var2;
        } else {
            return null;
        }
    }

    static final void applyAlphaGradient(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        if (var3 != 32 && var3 != 16) {
            if (var3 == 4 || var3 == 8) {
                if (var6 < 0) {
                    var6 = (var6 < 0 ? -var6 : var6) * var1 / 100;
                }

                if (var7 < 0) {
                    var7 = (var7 < 0 ? -var7 : var7) * var1 / 100;
                }

                if (var3 == 8) {
                    int var8 = var4;
                    var4 = var5;
                    var5 = var8;
                    var8 = var6;
                    var6 = var7;
                    var7 = var8;
                }

                int var9 = var5 - var4;
                int var10 = var4;
                int var11 = var1 - 1 - (0 > var6 - 1 ? 0 : var6 - 1) - (0 > var7 - 1 ? 0 : var7 - 1);
                var6 = var1 - var6;
                var9 = var11 == 0 ? 0 : (var9 << 16) / var11;
                int var12;
                int var13 = (var12 = var10 << 16) << 8 & 0xFF000000;
                int var14 = var1 * var2;
                int var15 = var1;

                while (var15 > 0) {
                    var15--;

                    for (int var16 = --var14; var16 >= 0; var16 -= var1) {
                        if ((var0[var16] & 0xFF000000) != 0) {
                            var0[var16] = var13 | var0[var16] & 16777215;
                        }
                    }

                    if (var15 >= var7 && var15 <= var6) {
                        var13 = (var12 += var9) << 8 & 0xFF000000;
                    }
                }
            }
        } else {
            if (var6 < 0) {
                var6 = (var6 < 0 ? -var6 : var6) * var2 / 100;
            }

            if (var7 < 0) {
                var7 = (var7 < 0 ? -var7 : var7) * var2 / 100;
            }

            if (var3 == 32) {
                int var17 = var4;
                var4 = var5;
                var5 = var17;
                var17 = var6;
                var6 = var7;
                var7 = var17;
            }

            int var18 = var5 - var4;
            int var19 = var4;
            int var20 = var2 - 1 - (0 > var6 - 1 ? 0 : var6 - 1) - (0 > var7 - 1 ? 0 : var7 - 1);
            var6 = var2 - var6;
            var18 = var20 == 0 ? 0 : (var18 << 16) / var20;
            int var21;
            int var22 = (var21 = var19 << 16) << 8 & 0xFF000000;
            int var23 = var1 * var2;
            int var24 = var2;

            while (var24 > 0) {
                var24--;
                int var25 = var1;

                while (var25 > 0) {
                    var25--;
                    if ((var0[--var23] & 0xFF000000) != 0) {
                        var0[var23] = var22 | var0[var23] & 16777215;
                    }
                }

                if (var24 >= var7 && var24 <= var6) {
                    var22 = (var21 += var18) << 8 & 0xFF000000;
                }
            }
        }
    }

    static final int grayscaleFromRed(int var0) {
        int var1 = (var0 & 0xFF0000) >> 16 & 0xFF;
        return var0 & -65536 | var1 << 8 | var1;
    }

    private static final void captureScreenRegion(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.copyBufferRegion(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                var0,
                var1,
                var2,
                var3,
                var4,
                var5,
                var6
            );
        } else if (hasScreenCaptureEffects) {
            getRgb(effectFrameImage, var0, var1, var2, var3, var4, var5, var6);
        }
    }

    private static final void drawRgbSimple(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
        boolean var9 = var8;
        int var10 = var7;
        int var11 = var6;
        int var12 = var5;
        int var13 = var4;
        int var14 = var3;
        int var15 = var2;
        int[] var16 = var1;
        drawRgb(var0, var16, var15, var14, var13, var12, var11, var10, var9, true, 0);
    }

    static final void resetImageEffectParams(int var0) {
        switch (var0) {
            case 0:
                if (DeviceConfig.hasScreenEffect0) {
                    effectParams[0][4] = 250;
                    return;
                }
                break;
            case 1:
                if (DeviceConfig.hasScreenEffect1) {
                    effectParams[1][3] = 250;
                    return;
                }
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            default:
                break;
            case 7:
                if (DeviceConfig.hasGrayscaleEffect) {
                    effectParams[7][1] = -1;
                    effectParams[7][0] = -1;
                    effectParams[7][2] = 0;
                    return;
                }
                break;
            case 8:
                if (DeviceConfig.hasHighlightBandEffect) {
                    effectParams[8][1] = 0;
                    effectParams[8][2] = 40;
                    effectParams[8][3] = 16777215;
                    effectParams[8][4] = 0;
                    effectParams[8][5] = 8;
                    effectParams[8][0] = -1;
                    return;
                }
                break;
            case 9:
                if (DeviceConfig.hasScreenEffect9) {
                    effectParams[9][0] = 172;
                    effectParams[9][1] = 104;
                    effectParams[9][2] = 2;
                    effectParams[9][3] = 0;
                    effectParams[9][4] = 0;
                    effectParams[9][5] = 0;
                    effectParams[9][6] = 1 << DeviceConfig.fixedPointShift;
                    effectParams[9][7] = 2 << DeviceConfig.fixedPointShift;
                    effectParams[9][8] = 4;
                    effectParams[9][9] = 4;
                    effectParams[9][10] = 16;
                    effectParams[9][11] = 112;
                    effectParams[9][12] = 64;
                    effectParams[9][13] = 72;
                    effectParams[9][14] = 3;
                    return;
                }
                break;
            case 10:
                if (DeviceConfig.hasConstantAlphaEffect) {
                    effectParams[10][1] = 255;
                    effectParams[10][0] = -1;
                    return;
                }
                break;
            case 11:
                if (DeviceConfig.hasScaleAlphaEffect) {
                    effectParams[11][1] = 100;
                    effectParams[11][2] = -1;
                    effectParams[11][0] = -1;
                }
        }
    }

    static final void km_i_626(int var0) {
        pendingEffectMask |= 1 << var0;
    }

    static final boolean hasPendingEffectRedraw() {
        return maybeEffectFrameCounter != 0 || pendingEffectMask != 0;
    }

    static final void enableImageEffect(int var0, boolean var1) {
        enabledEffectMask |= 1 << var0;
        if (!hasScreenCaptureEffects && !DeviceConfig.hasSoftwareFrameBuffer && (1 << var0 & 639) != 0) {
            enabledEffectMask &= -640;
        }

        if ((1 << var0 & 31) != 0) {
            km_i_626(var0);
        }

        if (var1) {
            resetImageEffectParams(var0);
        }
    }

    static final boolean isImageEffectEnabled(int var0) {
        return (enabledEffectMask & 1 << var0) != 0;
    }

    private static final boolean resolveTriState(boolean var0, int var1) {
        if (var1 == 1) {
            return false;
        } else {
            return var1 == 2 ? true : var0;
//#elif DEV_GS290 || DEV_KP500 || DEV_KURARA
            um_b_268(var0, var5, var6, var7, var8);
//#elif DEV_KE970
            um_b_249(var0, var5, var6, var7, var8);
//#elif DEV_KM900 || DEV_S8000 || DEV_X1
            um_b_271(var0, var5, var6, var7, var8);
//#elif DEV_KS360
            um_b_250(var0, var5, var6, var7, var8);
//#elif DEV_V8
            um_b_247(var0, var5, var6, var7, var8);
//#elif DEV_GTM8800
            um_b_273(var0, var5, var6, var7, var8);
//#elif DEV_SGHI900
            um_b_267(var0, var5, var6, var7, var8);
//#elif DEV_F480
            um_b_270(var0, var5, var6, var7, var8);
//#elif DEV_C702
            um_b_251(var0, var5, var6, var7, var8);
//#elif DEV_P100
            um_b_269(var0, var5, var6, var7, var8);
//#else
            setClip(var0, var5, var6, var7, var8);
        }
    }

    static void drawAlphaRect(Graphics var0, int var1, int var2, int var3, int var4, int var5) {
        int var6 = var5 >> 24 & 0xFF;
        var5 &= 16777215;
        drawAlphaLine(var0, var1 + 1, var2, var1 + var3, var2, var5, var6, var6);
        drawAlphaLine(var0, var1, var2, var1, var2 + var4, var5, var6, var6);
        drawAlphaLine(var0, var1 + var3, var2 + var4, var1 + var3, var2, var5, var6, var6);
        drawAlphaLine(var0, var1 + var3 + 1, var2 + var4, var1, var2 + var4, var5, var6, var6);
    }

    private static final void blendAdditive(int[] var0, int var1, int var2, int var3, int[] var4, int var5, int var6, int var7, int var8, int var9) {
        int var10 = 0;
        int var11 = var5;

        while (var11 != var7) {
            int var12 = var1 + var2;

            for (int var13 = var8; var13 >= 0; var13--) {
                int var14 = var0[var12];
                int var15 = var4[var10];
                int var16 = var14 & 0xFF0000;
                int var17 = var14 & 0xFF00;
                int var18 = var14 & 0xFF;
                int var19 = var15 & 0xFF0000;
                int var20 = var15 & 0xFF00;
                int var21 = var15 & 0xFF;
                int var22;
                if ((var22 = var16 + var19) > 16711680) {
                    var22 = 16711680;
                }

                int var23;
                if ((var23 = var17 + var20) > 65280) {
                    var23 = 65280;
                }

                int var24;
                if ((var24 = var18 + var21) > 255) {
                    var24 = 255;
                }

                var4[var10] = 0xFF000000 | var22 | var23 | var24;
                var12 += var9;
                var10++;
            }

            var1 += var3;
            var11 += var6;
        }
    }

    private static final void blendModulate(int[] var0, int var1, int var2, int var3, int[] var4, int var5, int var6, int var7, int var8, int var9) {
        int var10 = 0;
        int var11 = var5;

        while (var11 != var7) {
            int var12 = var1 + var2;

            for (int var13 = var8; var13 >= 0; var13--) {
                int var14 = var0[var12];
                int var15 = var4[var10];
                int var16 = (var14 & 0xFF0000) >> 16;
                int var17 = (var14 & 0xFF00) >> 8;
                int var18 = var14 & 0xFF;
                int var19 = (var15 & 0xFF0000) >> 16;
                int var20 = (var15 & 0xFF00) >> 8;
                int var21 = var15 & 0xFF;
                int var22;
                if ((var22 = (var16 * var19 >> 6) + var19) > 255) {
                    var22 = 255;
                }

                int var23;
                if ((var23 = (var17 * var20 >> 6) + var20) > 255) {
                    var23 = 255;
                }

                int var24;
                if ((var24 = (var18 * var21 >> 6) + var21) > 255) {
                    var24 = 255;
                }

                var4[var10] = 0xFF000000 | var22 << 16 | var23 << 8 | var24;
                var12 += var9;
                var10++;
            }

            var1 += var3;
            var11 += var6;
        }
    }

    private static final int[] applyGrayscale(int[] var0, int[] var1, int var2, int var3, int var4, boolean var5, boolean var6) {
        int var7 = var2;
        if (var4 < 0) {
            if (var3 <= 0) {
                while (var7 != 0) {
                    int var8;
                    int var9 = ((var8 = var0[--var7]) & 0xFF0000) >> 16 & 0xFF;
                    var1[var7] = var8 & -65536 | var9 << 8 | var9;
                }
            } else if (var3 < 255) {
                while (var7 != 0) {
                    int var10;
                    int var11 = ((var10 = var0[--var7]) & 0xFF0000) >> 16 & 0xFF;
                    var1[var7] = var10 & -65536;
                    int var12 = (var10 & 0xFF00) >> 8 & 0xFF;
                    int var13 = var11 + ((var12 - var11) * var3 >> 8);
                    var1[var7] |= (var13 & 0xFF) << 8;
                    var12 = var10 & 0xFF;
                    int var14 = var11 + ((var12 - var11) * var3 >> 8);
                    var1[var7] |= var14 & 0xFF;
                }
            } else {
                var1 = var0;
            }
        } else {
            resultHasAlpha = true;
            if (var6) {
                while (var7 != 0) {
                    int var15;
                    int var16 = ((var15 = var0[--var7]) & 0xFF0000) >> 16 & 0xFF;
                    int var17 = ((var0[var7] >> 24 & 0xFF) * var4 >> 8 & 0xFF) << 24;
                    var1[var7] = var17 | var16 << 16 | var16 << 8 | var16;
                }
            } else if (var5) {
                var4 <<= 24;

                while (var7 != 0) {
                    int var18;
                    if (((var18 = var0[--var7]) & 16711935) != 16711935) {
                        int var19 = (var18 & 0xFF0000) >> 16 & 0xFF;
                        var1[var7] = var4 | var19 << 16 | var19 << 8 | var19;
                    } else {
                        var1[var7] = 0;
                    }
                }
            } else {
                var4 <<= 24;

                while (var7 != 0) {
                    int var20;
                    int var21 = ((var20 = var0[--var7]) & 0xFF0000) >> 16 & 0xFF;
                    var1[var7] = var4 | var21 << 16 | var21 << 8 | var21;
                }
            }
        }

        return var1;
    }

    private static final int[] applyConstantAlpha(int[] var0, int[] var1, int var2, int var3, boolean var4, boolean var5) {
        var3 = (var3 < 0 ? 0 : (var3 > 255 ? 255 : var3)) & 0xFF;
        if (var5) {
            while (var2 > 0) {
                int var6 = ((var0[--var2] >> 24 & 0xFF) * var3 >> 8 & 0xFF) << 24;
                var1[var2] = var0[var2] & 16777215 | var6;
            }
        } else if (var4) {
            var3 <<= 24;

            while (var2 > 0) {
                if ((var0[--var2] & 16777215) != 16711935) {
                    var1[var2] = var0[var2] & 16777215 | var3;
                } else {
                    var1[var2] = 0;
                }
            }
        } else {
            var3 <<= 24;

            while (var2 > 0) {
                var1[--var2] = var0[var2] & 16777215 | var3;
            }
        }

        resultHasAlpha = true;
        return var1;
    }

    private static final int[] applyScaleAndAlpha(
        Graphics var0, int[] var1, int[] var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, boolean var10
    ) {
        int var11 = var1.length;
        int var12 = 0;
        int var13 = var5 * var7 / 100 + 1;
        int var14 = var6 * var7 / 100 + 1;
        int var15;
        int var16 = var15 = var2.length / var13;
        int var17 = var4;
        if (var8 < 0) {
            for (int var18 = 0; var18 < var14; var18++) {
                int var19 = var14;
                int var20 = var6;
                int var21 = var18 * var20 / var19 * var5;

                for (int var22 = 0; var22 < var13; var22++) {
                    int var23 = var13;
                    int var24 = var5;
                    int var25;
                    if ((var25 = var21 + var22 * var24 / var23) < var11) {
                        var2[var12++] = var1[var25];
                    } else {
                        var2[var12++] = 0;
                    }
                }

                if (--var16 == 0) {
                    drawRgbSimple(var0, var2, 0, var13, var3, var17, var13, var15, var9);
                    var17 += var15;
                    var16 = var15;
                    var12 = 0;
                }
            }
        } else if (!var10 && !var9) {
            var9 = true;
            var8 <<= 24;

            for (int var26 = 0; var26 < var14; var26++) {
                int var27 = var14;
                int var28 = var6;
                int var29 = var26 * var28 / var27 * var5;

                for (int var30 = 0; var30 < var13; var30++) {
                    int var31 = var13;
                    int var32 = var5;
                    int var33;
                    if ((var33 = var29 + var30 * var32 / var31) < var11) {
                        var2[var12++] = var8 | var1[var33] & 16777215;
                    } else {
                        var2[var12++] = 0;
                    }
                }

                if (--var16 == 0) {
                    drawRgbSimple(var0, var2, 0, var13, var3, var17, var13, var15, true);
                    var17 += var15;
                    var16 = var15;
                    var12 = 0;
                }
            }
        } else if (!var10 && var9) {
            var9 = true;
            var8 <<= 24;

            for (int var34 = 0; var34 < var14; var34++) {
                int var35 = var14;
                int var36 = var6;
                int var37 = var34 * var36 / var35 * var5;

                for (int var38 = 0; var38 < var13; var38++) {
                    int var39 = var13;
                    int var40 = var5;
                    int var41;
                    if ((var41 = var37 + var38 * var40 / var39) < var11) {
                        int var42;
                        if ((var42 = var1[var41] & 16777215) != 16711935) {
                            var2[var12++] = var8 | var42;
                        } else {
                            var2[var12++] = 0;
                        }
                    } else {
                        var2[var12++] = 0;
                    }
                }

                if (--var16 == 0) {
                    drawRgbSimple(var0, var2, 0, var13, var3, var17, var13, var15, true);
                    var17 += var15;
                    var16 = var15;
                    var12 = 0;
                }
            }
        } else {
            var9 = true;

            for (int var43 = 0; var43 < var14; var43++) {
                int var44 = var14;
                int var45 = var6;
                int var46 = var43 * var45 / var44 * var5;

                for (int var47 = 0; var47 < var13; var47++) {
                    int var48 = var13;
                    int var49 = var5;
                    int var50;
                    if ((var50 = var46 + var47 * var49 / var48) < var11) {
                        int var51 = ((var1[var50] >> 24 & 0xFF) * var8 >> 8 & 0xFF) << 24;
                        var2[var12++] = var51 | var1[var50] & 16777215;
                    } else {
                        var2[var12++] = 0;
                    }
                }

                if (--var16 == 0) {
                    drawRgbSimple(var0, var2, 0, var13, var3, var17, var13, var15, true);
                    var17 += var15;
                    var16 = var15;
                    var12 = 0;
                }
            }
        }

        if (var16 != var15) {
            drawRgbSimple(var0, var2, 0, var13, var3, var17, var13, var15 - var16, var9);
        }

        return null;
    }

    private static final int[] applyHighlightBand(Graphics var0, int[] var1, int[] var2, int var3, int var4, int var5, int var6, boolean var7) {
        if (DeviceConfig.hasHighlightBandEffect) {
            int var8 = effectParams[8][1];
            int var9 = effectParams[8][2];
            int var10 = effectParams[8][3] & 16777215;
            int var11 = effectParams[8][5];
            int var12 = (1 << var11) - 1;
            int var13 = 0;
            if (effectParams[8][4] != 0) {
                int var14;
                var8 = (var14 = var8 - var3) - (var9 >> 1);
            }

            drawRgbSimple(var0, var1, 0, var5, var3, var4, var5, var6, true);
            if (!var7) {
                for (int var15 = 0; var15 < var6; var15++) {
                    for (int var16 = 0; var16 < var5; var16++) {
                        int var17 = 0;
                        if (var16 > var8 && var16 < var8 + var9 && (var1[var13] & 0xFF000000) != 0) {
                            var17 = var12
                                - (((var16 - (var8 + (var9 >> 1)) < 0 ? -(var16 - (var8 + (var9 >> 1))) : var16 - (var8 + (var9 >> 1))) << var11) - 1)
                                    / (var9 >> 1);
                        }

                        var2[var13] = (var17 & 0xFF) << 24 | var10;
                        var13++;
                    }
                }
            } else {
                for (int var18 = 0; var18 < var6; var18++) {
                    for (int var19 = 0; var19 < var5; var19++) {
                        int var20 = 0;
                        if (var19 > var8 && var19 < var8 + var9 && (var1[var13] & 0xFF000000) != 0) {
                            var20 = var12
                                - ((var19 - (var8 + (var9 >> 1)) < 0 ? -(var19 - (var8 + (var9 >> 1))) : var19 - (var8 + (var9 >> 1))) << var11) / (var9 >> 1);
                        }

                        int var21 = (var1[var13] >> 24 & 0xFF) * var20 >> 8;
                        var2[var13] = (var21 & 0xFF) << 24 | var10;
                        var13++;
                    }
                }
            }

            resultHasAlpha = true;
            return var2;
        } else {
            return null;
        }
    }

    static final void applyAlphaGradient(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        if (var3 != 32 && var3 != 16) {
            if (var3 == 4 || var3 == 8) {
                if (var6 < 0) {
                    var6 = (var6 < 0 ? -var6 : var6) * var1 / 100;
                }

                if (var7 < 0) {
                    var7 = (var7 < 0 ? -var7 : var7) * var1 / 100;
                }

                if (var3 == 8) {
                    int var8 = var4;
                    var4 = var5;
                    var5 = var8;
                    var8 = var6;
                    var6 = var7;
                    var7 = var8;
                }

                int var9 = var5 - var4;
                int var10 = var4;
                int var11 = var1 - 1 - (0 > var6 - 1 ? 0 : var6 - 1) - (0 > var7 - 1 ? 0 : var7 - 1);
                var6 = var1 - var6;
                var9 = var11 == 0 ? 0 : (var9 << 16) / var11;
                int var12;
                int var13 = (var12 = var10 << 16) << 8 & 0xFF000000;
                int var14 = var1 * var2;
                int var15 = var1;

                while (var15 > 0) {
                    var15--;

                    for (int var16 = --var14; var16 >= 0; var16 -= var1) {
                        if ((var0[var16] & 0xFF000000) != 0) {
                            var0[var16] = var13 | var0[var16] & 16777215;
                        }
                    }

                    if (var15 >= var7 && var15 <= var6) {
                        var13 = (var12 += var9) << 8 & 0xFF000000;
                    }
                }
            }
        } else {
            if (var6 < 0) {
                var6 = (var6 < 0 ? -var6 : var6) * var2 / 100;
            }

            if (var7 < 0) {
                var7 = (var7 < 0 ? -var7 : var7) * var2 / 100;
            }

            if (var3 == 32) {
                int var17 = var4;
                var4 = var5;
                var5 = var17;
                var17 = var6;
                var6 = var7;
                var7 = var17;
            }

            int var18 = var5 - var4;
            int var19 = var4;
            int var20 = var2 - 1 - (0 > var6 - 1 ? 0 : var6 - 1) - (0 > var7 - 1 ? 0 : var7 - 1);
            var6 = var2 - var6;
            var18 = var20 == 0 ? 0 : (var18 << 16) / var20;
            int var21;
            int var22 = (var21 = var19 << 16) << 8 & 0xFF000000;
            int var23 = var1 * var2;
            int var24 = var2;

            while (var24 > 0) {
                var24--;
                int var25 = var1;

                while (var25 > 0) {
                    var25--;
                    if ((var0[--var23] & 0xFF000000) != 0) {
                        var0[var23] = var22 | var0[var23] & 16777215;
                    }
                }

                if (var24 >= var7 && var24 <= var6) {
                    var22 = (var21 += var18) << 8 & 0xFF000000;
                }
            }
        }
    }

    static final int grayscaleFromRed(int var0) {
        int var1 = (var0 & 0xFF0000) >> 16 & 0xFF;
        return var0 & -65536 | var1 << 8 | var1;
    }

    private static final void captureScreenRegion(int[] var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        if (DeviceConfig.hasSoftwareFrameBuffer && AnimatedSprite.softwareFrameBuffer != null) {
            AnimatedSprite.copyBufferRegion(
                AnimatedSprite.softwareFrameBuffer,
                AnimatedSprite.softwareFrameBufferWidth,
                AnimatedSprite.softwareFrameBufferHeight,
                var0,
                var1,
                var2,
                var3,
                var4,
                var5,
                var6
            );
        } else if (hasScreenCaptureEffects) {
            getRgb(effectFrameImage, var0, var1, var2, var3, var4, var5, var6);
        }
    }

    private static final void drawRgbSimple(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, int var7, boolean var8) {
        boolean var9 = var8;
        int var10 = var7;
        int var11 = var6;
        int var12 = var5;
        int var13 = var4;
        int var14 = var3;
        int var15 = var2;
        int[] var16 = var1;
        drawRgb(var0, var16, var15, var14, var13, var12, var11, var10, var9, true, 0);
    }

    static final void resetImageEffectParams(int var0) {
        switch (var0) {
            case 0:
                if (DeviceConfig.hasScreenEffect0) {
                    effectParams[0][4] = 250;
                    return;
                }
                break;
            case 1:
                if (DeviceConfig.hasScreenEffect1) {
                    effectParams[1][3] = 250;
                    return;
                }
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            default:
                break;
            case 7:
                if (DeviceConfig.hasGrayscaleEffect) {
                    effectParams[7][1] = -1;
                    effectParams[7][0] = -1;
                    effectParams[7][2] = 0;
                    return;
                }
                break;
            case 8:
                if (DeviceConfig.hasHighlightBandEffect) {
                    effectParams[8][1] = 0;
                    effectParams[8][2] = 40;
                    effectParams[8][3] = 16777215;
                    effectParams[8][4] = 0;
                    effectParams[8][5] = 8;
                    effectParams[8][0] = -1;
                    return;
                }
                break;
            case 9:
                if (DeviceConfig.hasScreenEffect9) {
                    effectParams[9][0] = 172;
                    effectParams[9][1] = 104;
                    effectParams[9][2] = 2;
                    effectParams[9][3] = 0;
                    effectParams[9][4] = 0;
                    effectParams[9][5] = 0;
                    effectParams[9][6] = 1 << DeviceConfig.fixedPointShift;
                    effectParams[9][7] = 2 << DeviceConfig.fixedPointShift;
                    effectParams[9][8] = 4;
                    effectParams[9][9] = 4;
                    effectParams[9][10] = 16;
                    effectParams[9][11] = 112;
                    effectParams[9][12] = 64;
                    effectParams[9][13] = 72;
                    effectParams[9][14] = 3;
                    return;
                }
                break;
            case 10:
                if (DeviceConfig.hasConstantAlphaEffect) {
                    effectParams[10][1] = 255;
                    effectParams[10][0] = -1;
                    return;
                }
                break;
            case 11:
                if (DeviceConfig.hasScaleAlphaEffect) {
                    effectParams[11][1] = 100;
                    effectParams[11][2] = -1;
                    effectParams[11][0] = -1;
                }
        }
    }

    static final void requestEffectRedraw(int var0) {
        pendingEffectMask |= 1 << var0;
    }

    static final boolean hasPendingEffectRedraw() {
        return maybeEffectFrameCounter != 0 || pendingEffectMask != 0;
    }

    static final void enableImageEffect(int var0, boolean var1) {
        enabledEffectMask |= 1 << var0;
        if (!hasScreenCaptureEffects && !DeviceConfig.hasSoftwareFrameBuffer && (1 << var0 & 639) != 0) {
            enabledEffectMask &= -640;
        }

        if ((1 << var0 & 31) != 0) {
            requestEffectRedraw(var0);
        }

        if (var1) {
            resetImageEffectParams(var0);
        }
    }

    static final boolean isImageEffectEnabled(int var0) {
        return (enabledEffectMask & 1 << var0) != 0;
    }

    private static final boolean resolveTriState(boolean var0, int var1) {
        if (var1 == 1) {
            return false;
        } else {
            return var1 == 2 ? true : var0;
//#endif
        }
    }

    static final int[] applyImageEffectsToImage(Graphics var0, Image var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
//#if DEV_S40V3A
        int[] var9 = AnimatedSprite.um_a_203(null);
        um_b_255(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_176(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_S40V51MB || DEV_S40V5600KB
        int[] var9 = AnimatedSprite.um_a_202(null);
        um_b_255(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_175(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_S40V6C300
        int[] var9 = AnimatedSprite.um_a_204(null);
        um_b_257(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_175(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_GS290 || DEV_KP500
        int[] var9 = AnimatedSprite.um_a_204(null);
        um_b_270(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_172(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_KE970
        int[] var9 = AnimatedSprite.um_a_198(null);
        um_b_251(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_171(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_KM900
        int[] var9 = AnimatedSprite.um_a_204(null);
        um_b_273(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_171(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_KS360
        int[] var9 = AnimatedSprite.um_a_199(null);
        um_b_252(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_171(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_V8
        int[] var9 = AnimatedSprite.um_a_198(null);
        um_b_249(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_170(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_GTM8800
        int[] var9 = AnimatedSprite.um_a_208(null);
        um_b_275(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_175(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_SGHI900
        int[] var9 = AnimatedSprite.um_a_204(null);
        um_b_269(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_173(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_S8000
        int[] var9 = AnimatedSprite.um_a_205(null);
        um_b_273(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_173(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_F480
        int[] var9 = AnimatedSprite.um_a_207(null);
        um_b_272(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_177(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_Z140V || DEV_ZV10
        int[] var9 = AnimatedSprite.um_a_206(null);
        um_b_257(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_177(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_C702
        int[] var9 = AnimatedSprite.um_a_200(null);
        um_b_253(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_172(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_KURARA
        int[] var9 = AnimatedSprite.um_a_203(null);
        um_b_270(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_174(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_P100
        int[] var9 = AnimatedSprite.um_a_205(null);
        um_b_271(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_176(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#elif DEV_X1
        int[] var9 = AnimatedSprite.um_a_208(null);
        um_b_273(var1, var9, 0, var4, 0, 0, var4, var5);
        return um_a_177(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#else
        int[] var9 = AnimatedSprite.getSharedDecodeBuffer(null);
        getRgb(var1, var9, 0, var4, 0, 0, var4, var5);
        return applyImageEffects(var0, var9, var2, var3, var4, var5, var6, var7, var8);
//#endif
    }

//#if DEV_S40V3A
    static final int[] um_a_176(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aT = var4;
        u_i_aU = var5;
        if ((u_i_aS & 3456) != 0) {
//#elif DEV_GTM8800 || DEV_S40V51MB || DEV_S40V5600KB
    static final int[] um_a_175(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aW = var4;
        u_i_aX = var5;
        if ((u_i_aV & 3456) != 0) {
//#elif DEV_S40V6C300
    static final int[] um_a_175(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aU = var4;
        u_i_aV = var5;
        if ((u_i_aT & 3456) != 0) {
//#elif DEV_GS290 || DEV_KP500
    static final int[] um_a_172(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aW = var4;
        u_i_aX = var5;
        if ((u_i_aV & 3456) != 0) {
//#elif CFG_screenHeight_304
    static final int[] um_a_171(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aU = var4;
        u_i_aV = var5;
        if ((u_i_aT & 3456) != 0) {
//#elif DEV_KM900
    static final int[] um_a_171(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aV = var4;
        u_i_aW = var5;
        if ((u_i_aU & 3456) != 0) {
//#elif DEV_V8
    static final int[] um_a_170(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aT = var4;
        u_i_aU = var5;
        if ((u_i_aS & 3456) != 0) {
//#elif DEV_SGHI900
    static final int[] um_a_173(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aU = var4;
        u_i_aV = var5;
        if ((u_i_aT & 3456) != 0) {
//#elif DEV_S8000
    static final int[] um_a_173(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aX = var4;
        u_i_aY = var5;
        if ((u_i_aW & 3456) != 0) {
//#elif DEV_F480
    static final int[] um_a_177(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aX = var4;
        u_i_aY = var5;
        if ((u_i_aW & 3456) != 0) {
//#elif DEV_Z140V || DEV_ZV10
    static final int[] um_a_177(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_j = var7;
        u_i_aU = var4;
        u_i_n2 = var5;
        if ((u_i_m2 & 3456) != 0) {
//#elif DEV_C702
    static final int[] um_a_172(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aU = var4;
        u_i_aV = var5;
        if ((u_i_aT & 3456) != 0) {
//#elif DEV_KURARA
    static final int[] um_a_174(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aU = var4;
        u_i_aV = var5;
        if ((u_i_aT & 3456) != 0) {
//#elif DEV_P100
    static final int[] um_a_176(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aU = var4;
        u_i_aV = var5;
        if ((u_i_aT & 3456) != 0) {
//#elif DEV_X1
    static final int[] um_a_177(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        u_z_k = var7;
        u_i_aU = var4;
        u_i_aV = var5;
        if ((u_i_k2 & 3456) != 0) {
//#else
    static final int[] applyImageEffects(Graphics var0, int[] var1, int var2, int var3, int var4, int var5, int var6, boolean var7, boolean var8) {
        resultHasAlpha = var7;
        resultWidth = var4;
        resultHeight = var5;
        if ((enabledEffectMask & 3456) != 0) {
//#endif
            if ((var6 & 4) != 0) {
//#if DEV_S40V3A || DEV_V8
                u_i_aT = var5;
                u_i_aU = var4;
                var4 = u_i_aT;
                var5 = u_i_aU;
//#elif DEV_GS290 || DEV_GTM8800 || DEV_KP500 || DEV_S40V51MB || DEV_S40V5600KB
                u_i_aW = var5;
                u_i_aX = var4;
                var4 = u_i_aW;
                var5 = u_i_aX;
//#elif DEV_C702 || DEV_KE970 || DEV_KS360 || DEV_KURARA || DEV_P100 || DEV_S40V6C300 || DEV_SGHI900 || DEV_X1
                u_i_aU = var5;
                u_i_aV = var4;
                var4 = u_i_aU;
                var5 = u_i_aV;
//#elif DEV_KM900
                u_i_aV = var5;
                u_i_aW = var4;
                var4 = u_i_aV;
                var5 = u_i_aW;
//#elif DEV_F480 || DEV_S8000
                u_i_aX = var5;
                u_i_aY = var4;
                var4 = u_i_aX;
                var5 = u_i_aY;
//#elif DEV_Z140V || DEV_ZV10
                u_i_aU = var5;
                u_i_n2 = var4;
                var4 = u_i_aU;
                var5 = u_i_n2;
//#else
                resultWidth = var5;
                resultHeight = var4;
                var4 = resultWidth;
                var5 = resultHeight;
//#endif
            }

//#if DEV_S40V3A
            var1 = AnimatedSprite.um_a_207(var1, var4, var5, var6);
//#elif DEV_S40V51MB || DEV_S40V5600KB
            var1 = AnimatedSprite.um_a_206(var1, var4, var5, var6);
//#elif DEV_S40V6C300
            var1 = AnimatedSprite.um_a_208(var1, var4, var5, var6);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_SGHI900
            var1 = AnimatedSprite.um_a_209(var1, var4, var5, var6);
//#elif DEV_KE970 || DEV_V8
            var1 = AnimatedSprite.um_a_202(var1, var4, var5, var6);
//#elif DEV_KS360
            var1 = AnimatedSprite.um_a_203(var1, var4, var5, var6);
//#elif DEV_F480 || DEV_GTM8800 || DEV_X1
            var1 = AnimatedSprite.um_a_213(var1, var4, var5, var6);
//#elif DEV_S8000 || DEV_Z140V || DEV_ZV10
            var1 = AnimatedSprite.um_a_210(var1, var4, var5, var6);
//#elif DEV_C702
            var1 = AnimatedSprite.um_a_204(var1, var4, var5, var6);
//#elif DEV_P100
            var1 = AnimatedSprite.um_a_211(var1, var4, var5, var6);
//#else
            var1 = AnimatedSprite.transformPixels(var1, var4, var5, var6);
//#endif
        }

//#if DEV_S40V3A
        AnimatedSprite.um_a_206(var1, var4, var5);
//#elif DEV_S40V51MB || DEV_S40V5600KB
        AnimatedSprite.um_a_205(var1, var4, var5);
//#elif DEV_S40V6C300
        AnimatedSprite.um_a_207(var1, var4, var5);
//#elif DEV_GS290 || DEV_KM900 || DEV_KP500 || DEV_KURARA || DEV_SGHI900
        AnimatedSprite.um_a_208(var1, var4, var5);
//#elif DEV_KE970 || DEV_V8
        AnimatedSprite.um_a_201(var1, var4, var5);
//#elif DEV_KS360
        AnimatedSprite.um_a_202(var1, var4, var5);
//#elif DEV_F480 || DEV_GTM8800 || DEV_X1
        AnimatedSprite.um_a_212(var1, var4, var5);
//#elif DEV_S8000 || DEV_Z140V || DEV_ZV10
        AnimatedSprite.um_a_209(var1, var4, var5);
//#elif DEV_C702
        AnimatedSprite.um_a_203(var1, var4, var5);
//#elif DEV_P100
        AnimatedSprite.um_a_210(var1, var4, var5);
//#else
        int[] var9 = AnimatedSprite.getTransformTarget(var1, var4, var5);
        if ((enabledEffectMask & 2048) != 0) {
            if (DeviceConfig.hasScaleAlphaEffect) {
                var8 = resolveTriState(var8, effectParams[11][0]);
                if (effectParams[11][1] == 100 && effectParams[11][2] == -1) {
                    return var1;
                }

                return applyScaleAndAlpha(var0, var1, var9, var2, var3, var4, var5, effectParams[11][1], effectParams[11][2], var7, var8);
            }
        } else if ((enabledEffectMask & 1024) != 0) {
            if (DeviceConfig.hasConstantAlphaEffect) {
                var8 = resolveTriState(var8, effectParams[10][0]);
                return applyConstantAlpha(var1, var9, var4 * var5, effectParams[10][1], var7, var8);
            }
        } else if ((enabledEffectMask & 128) != 0) {
            if (DeviceConfig.hasGrayscaleEffect) {
                var8 = resolveTriState(var8, effectParams[7][0]);
                return applyGrayscale(var1, var9, var4 * var5, effectParams[7][2], effectParams[7][1], var7, var8);
            }
        } else if ((enabledEffectMask & 256) != 0) {
            if (DeviceConfig.hasHighlightBandEffect) {
                var8 = resolveTriState(var8, effectParams[8][0]);
                return applyHighlightBand(var0, var1, var9, var2, var3, var4, var5, var8);
            }
        } else if ((enabledEffectMask & 32) != 0) {
            if (DeviceConfig.hasBlendEffect5) {
                return blendWithBackground(var0, var1, var9, var2, var3, var4, var5, var6, (enabledEffectMask & 32) != 0, (enabledEffectMask & 64) != 0, true);
            }
        } else if ((enabledEffectMask & 64) != 0 && DeviceConfig.hasBlendEffect6) {
            return blendWithBackground(var0, var1, var9, var2, var3, var4, var5, var6, (enabledEffectMask & 32) != 0, (enabledEffectMask & 64) != 0, true);
        }

//#endif
        return null;
//#if DEV_S40V3A
    }

    public static void um_a_91(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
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
            um_c_270(var0, var12, var10, var12);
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

        int[] var10 = AnimatedSprite.um_a_203(null);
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
                    um_a_175(graphics, var24, 0, var5, var6, var1, var7, var3, true, true, 0);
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
                um_a_175(graphics, var26, 0, var2, var0, var6, var5, var7, true, true, 0);
                var1 += var11;
                var8 -= var11;
            }
        }
    }
//#elif DEV_S40V51MB || DEV_S40V5600KB
    }

    public static void um_a_90(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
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
            um_c_270(var0, var12, var10, var12);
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

        int[] var10 = AnimatedSprite.um_a_202(null);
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
                    um_a_174(graphics, var24, 0, var5, var6, var1, var7, var3, true, true, 0);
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
                um_a_174(graphics, var26, 0, var2, var0, var6, var5, var7, true, true, 0);
                var1 += var11;
                var8 -= var11;
            }
        }
    }
//#elif DEV_S40V6C300
    }

    public static void um_a_91(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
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
            um_c_272(var0, var12, var10, var12);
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

        int[] var10 = AnimatedSprite.um_a_204(null);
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
                    um_a_174(graphics, var24, 0, var5, var6, var1, var7, var3, true, true, 0);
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
                um_a_174(graphics, var26, 0, var2, var0, var6, var5, var7, true, true, 0);
                var1 += var11;
                var8 -= var11;
            }
        }
    }
//#elif DEV_GS290 || DEV_KP500
    }

    public static void um_a_90(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        var0 = 112;
        int[] var7 = AnimatedSprite.um_a_204(null);
        var5 = 112 < var7.length / 88 ? 112 : var7.length / 88;
        int var8 = (255 << 16) / 87;
        var6 = 0;
        int var9 = -(var5 * 88) + 1;
        var2 = 0;

        for (int var10 = 0; var10 < 88; var10++) {
            for (int var11 = var5; --var11 >= 0; var2 += 88) {
                var7[var2] = var4;
            }

            var4 = (var6 += var8) << 8 & 0xFF000000;
            var2 += var9;
        }

        while (var0 > 0) {
            var9 = var5 < var0 ? var5 : var0;
            var6 = var1;
            int[] var12 = var7;
            Graphics var13 = graphics;
            um_a_171(graphics, var12, 0, 88, 312, var6, 88, var9, true, true, 0);
            var1 += var5;
            var0 -= var5;
        }
    }
//#elif DEV_KE970
    }

    public static void um_a_88(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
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
            um_c_266(var0, var12, var10, var12);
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

        int[] var10 = AnimatedSprite.um_a_198(null);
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
                    um_a_170(graphics, var24, 0, var5, var6, var1, var7, var3, true, true, 0);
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
                um_a_170(graphics, var26, 0, var2, var0, var6, var5, var7, true, true, 0);
                var1 += var11;
                var8 -= var11;
            }
        }
    }
//#elif DEV_KM900 || DEV_KURARA || DEV_P100 || DEV_S8000
    }
//#elif DEV_KS360
    }

    public static void um_a_87(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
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
            um_c_267(var0, var12, var10, var12);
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

        int[] var10 = AnimatedSprite.um_a_199(null);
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
                    um_a_170(graphics, var24, 0, var5, var6, var1, var7, var3, true, true, 0);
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
                um_a_170(graphics, var26, 0, var2, var0, var6, var5, var7, true, true, 0);
                var1 += var11;
                var8 -= var11;
            }
        }
    }
//#elif DEV_V8
    }

    public static void um_a_87(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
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

        int[] var10 = AnimatedSprite.um_a_198(null);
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
                    um_a_169(graphics, var24, 0, var5, var6, var1, var7, var3, true, true, 0);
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
                um_a_169(graphics, var26, 0, var2, var0, var6, var5, var7, true, true, 0);
                var1 += var11;
                var8 -= var11;
            }
        }
    }
//#elif DEV_GTM8800
    }

    public static void um_a_92(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = var0 + var2 - 1;
        int var11 = var1 + var3 - 1;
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
            um_c_292(var0, var12, var10, var12);
            var2 += var7;
            var3 += var8;
            var4 += var9;
        }
    }

    public static void um_b_259(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        var0 = 112;
        int[] var7 = AnimatedSprite.um_a_208(null);
        var5 = 112 < var7.length / 88 ? 112 : var7.length / 88;
        int var8 = (255 << 16) / 87;
        var6 = 0;
        int var9 = -(var5 * 88) + 1;
        var2 = 0;

        for (int var10 = 0; var10 < 88; var10++) {
            for (int var11 = var5; --var11 >= 0; var2 += 88) {
                var7[var2] = var4;
            }

            var4 = (var6 += var8) << 8 & 0xFF000000;
            var2 += var9;
        }

        while (var0 > 0) {
            var9 = var5 < var0 ? var5 : var0;
            var6 = var1;
            int[] var12 = var7;
            Graphics var13 = graphics;
            um_a_174(graphics, var12, 0, 88, 312, var6, 88, var9, true, true, 0);
            var1 += var5;
            var0 -= var5;
        }
    }
//#elif DEV_SGHI900
    }

    public static void um_a_91(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = var0 + var2 - 1;
        int var11 = var1 + var3 - 1;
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
            um_c_286(var0, var12, var10, var12);
            var2 += var7;
            var3 += var8;
            var4 += var9;
        }
    }

    public static void um_b_252(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        var0 = 112;
        int[] var7 = AnimatedSprite.um_a_204(null);
        var5 = 112 < var7.length / 88 ? 112 : var7.length / 88;
        int var8 = (255 << 16) / 87;
        var6 = 0;
        int var9 = -(var5 * 88) + 1;
        var2 = 0;

        for (int var10 = 0; var10 < 88; var10++) {
            for (int var11 = var5; --var11 >= 0; var2 += 88) {
                var7[var2] = var4;
            }

            var4 = (var6 += var8) << 8 & 0xFF000000;
            var2 += var9;
        }

        while (var0 > 0) {
            var9 = var5 < var0 ? var5 : var0;
            var6 = var1;
            int[] var12 = var7;
            Graphics var13 = graphics;
            um_a_172(graphics, var12, 0, 88, 312, var6, 88, var9, true, true, 0);
            var1 += var5;
            var0 -= var5;
        }
    }
//#elif DEV_F480
    }

    public static void um_a_92(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        var0 = 112;
        int[] var7 = AnimatedSprite.um_a_207(null);
        var5 = 112 < var7.length / 88 ? 112 : var7.length / 88;
        int var8 = (255 << 16) / 87;
        var6 = 0;
        int var9 = -(var5 * 88) + 1;
        var2 = 0;

        for (int var10 = 0; var10 < 88; var10++) {
            for (int var11 = var5; --var11 >= 0; var2 += 88) {
                var7[var2] = var4;
            }

            var4 = (var6 += var8) << 8 & 0xFF000000;
            var2 += var9;
        }

        while (var0 > 0) {
            var9 = var5 < var0 ? var5 : var0;
            var6 = var1;
            int[] var12 = var7;
            Graphics var13 = graphics;
            um_a_176(graphics, var12, 0, 88, 85, var6, 88, var9, true, true, 0);
            var1 += var5;
            var0 -= var5;
        }
    }
//#elif DEV_Z140V || DEV_ZV10
    }

    public static void um_a_91(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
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
            um_c_272(var0, var12, var10, var12);
            var2 += var7;
            var3 += var8;
            var4 += var9;
        }
    }

    public static void fillGradientRectAlpha(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        var3 = var2;
        int var7 = 6;
        if (var6 == 16 || var6 == 32) {
            var3 = 6;
            var7 = var2;
        }

        if (var6 == 4 || var6 == 16) {
            int var8 = var4;
            var4 = var5;
            var5 = var8;
        }

        int[] var9 = AnimatedSprite.um_a_206(null);
        int var10 = var7 < var9.length / var3 ? var7 : var9.length / var3;
        int var11 = var4 >>> 24;
        int var12 = var4 >> 16 & 0xFF;
        int var13 = var4 >> 8 & 0xFF;
        int var14 = var4 & 0xFF;
        int var15 = var5 >>> 24;
        int var16 = var5 >> 16 & 0xFF;
        int var17 = var5 >> 8 & 0xFF;
        var5 &= 255;
        var3--;
        int var18 = (var15 - var11 << 16) / var3;
        var16 = (var16 - var12 << 16) / var3;
        int var19 = (var17 - var13 << 16) / var3;
        int var20 = (var5 - var14 << 16) / var3;
        var3++;
        var11 <<= 16;
        var12 <<= 16;
        var13 <<= 16;
        var14 <<= 16;
        if (var6 != 4 && var6 != 8) {
            var17 = 1;
            var5 = 0;
        } else {
            var17 = var2;
            var5 = -(var2 * var10) + 1;
        }

        var15 = 0;

        for (int var21 = 0; var21 < var3; var21++) {
            for (int var22 = var10; --var22 >= 0; var15 += var17) {
                var9[var15] = var4;
            }

            var11 += var18;
            var12 += var16;
            var13 += var19;
            var14 += var20;
            var4 = var11 << 8 & 0xFF000000 | var12 & 0xFF0000 | var13 >> 8 & 0xFF00 | var14 >> 16 & 0xFF;
            var15 += var5;
        }

        if (var6 != 4 && var6 != 8) {
            if (var6 == 16 || var6 == 32) {
                while (var7 > 0) {
                    var6 = var10 < var7 ? var10 : var7;
                    var5 = var0;
                    var4 = var10;
                    int[] var23 = var9;
                    Graphics var24 = graphics;
                    um_a_176(graphics, var23, 0, var4, var5, var1, var6, 6, true, true, 0);
                    var0 += var10;
                    var7 -= var10;
                }
            }
        } else {
            while (var7 > 0) {
                var15 = var10 < var7 ? var10 : var7;
                var6 = var1;
                var5 = var2;
                int[] var25 = var9;
                Graphics var26 = graphics;
                um_a_176(graphics, var25, 0, var2, var0, var6, var5, var15, true, true, 0);
                var1 += var10;
                var7 -= var10;
            }
        }
    }
//#elif DEV_C702
    }

    public static void um_a_89(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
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
            um_c_268(var0, var12, var10, var12);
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

        int[] var10 = AnimatedSprite.um_a_200(null);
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
                    um_a_171(graphics, var24, 0, var5, var6, var1, var7, var3, true, true, 0);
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
                um_a_171(graphics, var26, 0, var2, var0, var6, var5, var7, true, true, 0);
                var1 += var11;
                var8 -= var11;
            }
        }
    }
//#elif DEV_X1
    }

    public static void um_a_96(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = var0 + var2 - 1;
        int var11 = var1 + var3 - 1;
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
            um_b_254(var0, var12, var10, var12);
            var2 += var7;
            var3 += var8;
            var4 += var9;
        }
    }
//#else
    }

    static final int[] blendWithBackground(
        Graphics var0, int[] var1, int[] var2, int var3, int var4, int var5, int var6, int var7, boolean var8, boolean var9, boolean var10
    ) {
        int var11 = 0;
        int var12 = 0;
        int var13 = var5;
        int var14 = var6;
        int var15 = var5;
        int var16 = var6;
        int var17 = getClipX(var0);
        int var18 = getClipY(var0);
        int var19 = getClipWidth(var0);
        int var20 = getClipHeight(var0);
        if ((var7 & 4) != 0) {
            var13 = var16;
            var14 = var15;
        }

        var15 = var13;
        var16 = var14;
        if (var4 + var16 > var20 + var18) {
            var16 = var20 + var18 - var4;
        }

        if (var3 + var15 > var19 + var17) {
            var15 = var19 + var17 - var3;
        }

        if (var3 < var17) {
            var11 = var17 - var3;
            var15 = var13 - var11;
            var3 = 0;
        }

        if (var4 < var18) {
            var12 = var18 - var4;
            var16 = var14 - var12;
            var4 = 0;
        }

        if (var13 <= 0 || var15 <= 0) {
            return var1;
        }

        if (var14 > 0 && var16 > 0) {
            if (var10) {
                captureScreenRegion(var2, 0, var15, var3, var4, var15, var16);
            }

            if (var15 != var13 || var16 != var14) {
                for (int var21 = var16 - 1; var21 >= 0; var21--) {
                    System.arraycopy(var2, var21 * var15, var2, var11 + (var21 + var12) * var13, var15);
                }
            }

            if ((var7 & 4) != 0) {
                int var22 = 0;
                int var23 = var14;
                byte var24 = 1;
                if ((var7 & 1) != 0) {
                    var22 = var14 - 1;
                    var23 = -1;
                    var24 = -1;
                }

                int var25 = var13 - 1;
                int var26 = -var14;
                int var27 = (var13 - 1) * var14;
                if ((var7 & 2) != 0) {
                    var26 = var14;
                    var27 = 0;
                }

                byte var28 = var24;
                int var29 = var22;
                if (var8) {
                    blendAdditive(var1, var29, var27, var28, var2, var22, var24, var23, var25, var26);
                }

                if (var9) {
                    blendModulate(var1, var29, var27, var28, var2, var22, var24, var23, var25, var26);
                }
            } else {
                int var30 = 0;
                int var31 = var14;
                byte var32 = 1;
                if ((var7 & 2) != 0) {
                    var30 = var14 - 1;
                    var31 = -1;
                    var32 = -1;
                }

                int var33 = var13 - 1;
                byte var34 = 1;
                int var35 = 0;
                if ((var7 & 1) != 0) {
                    var34 = -1;
                    var35 = var13 - 1;
                }

                int var36 = var32 * var5;
                int var37 = var30 * var5;
                if (var8) {
                    blendAdditive(var1, var37, var35, var36, var2, var30, var32, var31, var33, var34);
                }

                if (var9) {
                    blendModulate(var1, var37, var35, var36, var2, var30, var32, var31, var33, var34);
                }
            }

            resultWidth = var13;
            resultHeight = var14;
            resultHasAlpha = false;
            return var2;
        } else {
            return var1;
        }
    }

    public static void fillGradientRect(int var0, int var1, int var2, int var3, int var4, int var5, int var6) {
        int var7 = var4 >> 16 & 0xFF;
        int var8 = var4 >> 8 & 0xFF;
        int var9 = var4 >> 0 & 0xFF;
        int var10 = var5 >> 16 & 0xFF;
        int var11 = var5 >> 8 & 0xFF;
        int var12 = var5 >> 0 & 0xFF;
        int var13 = var10 - var7;
        int var14 = var11 - var8;
        int var15 = var12 - var9;
        int var16 = var0 + var2 - 1;
        int var17 = var1 + var3 - 1;
        var7 <<= 16;
        var8 <<= 16;
        var9 <<= 16;
        if (var6 == 4) {
            int var18 = var16 - var0;
            var13 = (var13 << 16) / var18;
            var14 = (var14 << 16) / var18;
            var15 = (var15 << 16) / var18;

            for (int var19 = var16; var19 >= var0; var19--) {
                setColorRgb(var7 >> 16, var8 >> 16, var9 >> 16);
                drawLine(var19, var1, var19, var17);
                var7 += var13;
                var8 += var14;
                var9 += var15;
            }
        } else if (var6 == 8) {
            int var20 = var16 - var0;
            var13 = (var13 << 16) / var20;
            var14 = (var14 << 16) / var20;
            var15 = (var15 << 16) / var20;

            for (int var21 = var0; var21 <= var16; var21++) {
                setColorRgb(var7 >> 16, var8 >> 16, var9 >> 16);
                drawLine(var21, var1, var21, var17);
                var7 += var13;
                var8 += var14;
                var9 += var15;
            }
        } else if (var6 == 16) {
            int var22 = var17 - var1;
            var13 = (var13 << 16) / var22;
            var14 = (var14 << 16) / var22;
            var15 = (var15 << 16) / var22;

            for (int var23 = var17; var23 >= var1; var23--) {
                setColorRgb(var7 >> 16, var8 >> 16, var9 >> 16);
                drawLine(var0, var23, var16, var23);
                var7 += var13;
                var8 += var14;
                var9 += var15;
            }
        } else if (var6 == 32) {
            int var24 = var17 - var1;
            var13 = (var13 << 16) / var24;
            var14 = (var14 << 16) / var24;
            var15 = (var15 << 16) / var24;

            for (int var25 = var1; var25 <= var17; var25++) {
                setColorRgb(var7 >> 16, var8 >> 16, var9 >> 16);
                drawLine(var0, var25, var16, var25);
                var7 += var13;
                var8 += var14;
                var9 += var15;
            }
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

        int[] var10 = AnimatedSprite.getSharedDecodeBuffer(null);
        int var11 = var8 < var10.length / var7 ? var8 : var10.length / var7;
        int var12 = var4 >> 24 & 0xFF;
        int var13 = var4 >> 16 & 0xFF;
        int var14 = var4 >> 8 & 0xFF;
        int var15 = var4 >> 0 & 0xFF;
        int var16 = var5 >> 24 & 0xFF;
        int var17 = var5 >> 16 & 0xFF;
        int var18 = var5 >> 8 & 0xFF;
        int var19 = var5 >> 0 & 0xFF;
        var7--;
        int var20 = (var16 - var12 << 16) / var7;
        int var21 = (var17 - var13 << 16) / var7;
        int var22 = (var18 - var14 << 16) / var7;
        int var23 = (var19 - var15 << 16) / var7;
        var7++;
        var12 <<= 16;
        var13 <<= 16;
        var14 <<= 16;
        var15 <<= 16;
        if (var6 != 4 && var6 != 8) {
            var18 = 1;
            var19 = 0;
        } else {
            var18 = var2;
            var19 = -(var2 * var11) + 1;
        }

        int var24 = 0;

        for (int var25 = 0; var25 < var7; var25++) {
            for (int var26 = var11; --var26 >= 0; var24 += var18) {
                var10[var24] = var4;
            }

            var12 += var20;
            var13 += var21;
            var14 += var22;
            var15 += var23;
            var4 = var12 << 8 & 0xFF000000 | var13 & 0xFF0000 | var14 >> 8 & 0xFF00 | var15 >> 16 & 0xFF;
            var24 += var19;
        }

        if (var6 != 4 && var6 != 8) {
            if (var6 == 16 || var6 == 32) {
                while (var8 > 0) {
                    int var27 = var11 < var8 ? var11 : var8;
                    int var28 = var3;
                    int var29 = var27;
                    int var30 = var1;
                    int var31 = var0;
                    int var32 = var11;
                    int[] var33 = var10;
                    Graphics var34 = graphics;
                    drawRgb(graphics, var33, 0, var32, var31, var30, var29, var28, true, true, 0);
                    var0 += var11;
                    var8 -= var11;
                }
            }
        } else {
            while (var8 > 0) {
                int var35 = var11 < var8 ? var11 : var8;
                int var36 = var2;
                int var37 = var1;
                int var38 = var0;
                int var39 = var2;
                int[] var40 = var10;
                Graphics var41 = graphics;
                drawRgb(graphics, var40, 0, var39, var38, var37, var36, var35, true, true, 0);
                var1 += var11;
                var8 -= var11;
            }
        }
    }

    static void drawAlphaLine(Graphics var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
        int var8 = var3 - var1;
        int var9 = var4 - var2;
        if ((var8 < 0 ? -var8 : var8) > (var9 < 0 ? -var9 : var9)) {
            if (var3 < var1) {
                int var10 = var1;
                var1 = var3;
                var3 = var10;
                var10 = var2;
                var2 = var4;
                var4 = var10;
                var10 = var6;
                var6 = var7;
                var7 = var10;
            }

            var8 = var3 - var1;
            var9 = var4 - var2;
            int var11 = 0;
            if (var8 != 0) {
                var11 = (var9 << 16) / var8;
            }

            int var12 = var1;
            int var13 = (var2 << 16) + var11 * (var12 - var1);
            int var14 = var12;
            int var15 = var13 + var11;
            int var16 = var3;
            int var17 = 0;
            if (var8 != 0) {
                var17 = (var7 - var6 << 16) / var8;
            }

            int[] var18 = AnimatedSprite.getSharedDecodeBuffer(null);
            var6 <<= 16;

            for (int var19 = var14; var19 < var16; var19++) {
                int var20 = var15 >> 16;
                int var21 = var15 & 65535;
                int var22;
                int var23 = ((var22 = 65535 - var21) >> 8) * var6 & 0xFF000000;
                var18[0] = var23 | var5;
                var23 = (var21 >> 8) * var6 & 0xFF000000;
                var18[1] = var23 | var5;
                int var24 = var20;
                int var25 = var19;
                int[] var26 = var18;
                drawRgb(var0, var26, 0, 1, var25, var24, 1, 2, true, true, 0);
                var15 += var11;
                var6 += var17;
            }
        } else {
            if (var4 < var2) {
                int var27 = var1;
                var1 = var3;
                var3 = var27;
                var27 = var2;
                var2 = var4;
                var4 = var27;
                var27 = var6;
                var6 = var7;
                var7 = var27;
            }

            var8 = var3 - var1;
            var9 = var4 - var2;
            int var28 = 0;
            if (var9 != 0) {
                var28 = (var8 << 16) / var9;
            }

            int var29 = var2;
            int var30 = (var1 << 16) + var28 * (var29 - var2);
            int var31 = var29;
            int var32 = var30 + var28;
            int var33 = var4;
            int var34 = 0;
            if (var9 != 0) {
                var34 = (var7 - var6 << 16) / var9;
            }

            var6 <<= 16;
            int[] var35 = AnimatedSprite.sharedDecodeBuffer;

            for (int var36 = var31; var36 < var33; var36++) {
                int var37 = var32 >> 16;
                int var38 = var32 & 65535;
                int var39;
                int var40 = ((var39 = 65535 - var38) >> 8) * var6 & 0xFF000000;
                var35[0] = var40 | var5;
                var40 = (var38 >> 8) * var6 & 0xFF000000;
                var35[1] = var40 | var5;
                int var41 = var36;
                int var42 = var37;
                int[] var43 = var35;
                drawRgb(var0, var43, 0, 2, var42, var41, 2, 1, true, true, 0);
                var32 += var28;
                var6 += var34;
            }
        }
    }
//#endif
}
