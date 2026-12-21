import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class RacingGame extends GameEngine implements RainConstants, KIfc_r {
    private static boolean hasSoundQuestion = false;
    private static int previousGameState;
    static int gameState;
    private static int u_i_aZ;
    private static boolean u_z_m;
    private static boolean u_z_n;
    private static int u_i_ba;
    private static int u_i_bb;
    private static boolean u_z_o;
    private static Graphics u_graphics_c = UCls_s.u_graphics_a;
    static Graphics u_graphics_a;
    private static boolean u_z_p = false;
    private static int u_i_bc = -1;
    private static int[] u_ai_t;
    static int stateStackDepth;
    private static int u_i_bd;
    private static int u_i_be;
    private static int u_i_bf;
    private static int u_i_bg;
    private static int u_i_bh;
    private static int u_i_bi;
    private static int u_i_bj;
    private static int u_i_bk;
    private static boolean u_z_q;
    private static int u_i_bl = -1;
    private static int u_i_bm = -1;
    private static String[] u_astr_a;
    private static short[] u_as_c;
    private static int u_i_bn;
    private static int u_i_bo;
    static short[] u_as_a;
    private static int u_i_bp;
    private static int u_i_bq;
    private static int u_i_br;
    private static int[] u_ai_u;
    private static int[] u_ai_v;
    private static int[] u_ai_w;
    private static int u_i_bs;
    private static boolean u_z_r;
    private static boolean u_z_s = false;
    static int u_i_d = -1;
    private static boolean u_z_t = false;
    private static double u_d_a = 0.0;
    private static double u_d_b = 0.0;
    private static double u_d_c = 0.0;
    private static int[] u_ai_x = new int[]{
        8000, 8000, 8000, 8000, 7000, 31000, 6000, 3000, 365, 365, 0, 731, 600, 1567, 1515, 3187, 574, 1567, 574, 783, 522, 600, 731
    };
    static int engineClassPercent;
    private static long u_j_a;
    private static long u_j_b;
    private static int u_i_bt;
    private static boolean u_z_u;
    private static boolean u_z_v = false;
    private static final int u_i_bu;
    private static int[] u_ai_y = new int[u_i_bu = DeviceConfig.screenWidth];
    private static int u_i_bv;
    private static int u_i_bw;
    private static int u_i_bx;
    private static boolean u_z_w;
    private static int u_i_by = milliToFixed(500);
    private static String u_str_b;
    private static String u_str_c;
    private static int u_i_bz;
    private static int u_i_bA = DeviceConfig.screenHeight - 31;
    private static int[] u_ai_z;
    private static int[] u_ai_A;
    private static int[][] u_aai_c;
    private static int[][] u_aai_d;
    private static boolean u_z_x;
    private static boolean u_z_y;
    private static boolean u_z_z = false;
    private static String u_str_d;
    private static String u_str_e;
    private static boolean u_z_A;
    private static int[] u_ai_B = new int[]{150, 35, 33, 34, 82, 41};
    private static int[] u_ai_C = new int[]{17, 46, 30, 31, 32, 7};
    private static int[] u_ai_D = new int[]{158, 160, 159, 162, 163, 164};
    private static int u_i_bB = -1;
    private static int u_i_bC = 3;
    private static int u_i_bD = 3 + 2;
    private static int u_i_bE = -1;
    private static boolean u_z_B;
    private static int u_i_bF;
    private static int u_i_bG;
    private static int u_i_bH;
    private static boolean u_z_C = true;
    private static boolean u_z_D = false;
    private static boolean u_z_E = false;
    private static String u_str_f = null;
    private static boolean u_z_F = false;
    private static int[] u_ai_E = new int[]{7, 6};
    private static int[] u_ai_F = new int[]{16, 17};
    private static int[][] u_aai_e = new int[][]{{60, 61, 62, 63, 65, 66}};
    private static String u_str_g;
    private static String[] u_astr_b;
    private static String u_str_h;
    private static int u_i_bI;
    private static int u_i_bJ;
    private static int[] u_ai_G = new int[]{93, 94, 102, 98, 97, 96};
    private static byte u_b_b;
    private static int[] u_ai_H = new int[]{194, 195, 196, 198};
    private static int[] u_ai_I = new int[]{14, 14, 14, 14};
    private static int[] u_ai_J = new int[]{170, 171, 172, 173};
    private static int[] u_ai_K = new int[]{197, 30, 193, 192, 157};
    private static int[] u_ai_L = new int[]{18, 18, 14, 15, 45};
    private static int[] u_ai_M = new int[]{166, 165, 167, 168, 169};
    private static int[] u_ai_N = new int[]{14, 14, 14};
    private static int[] u_ai_O = new int[]{68, 69, 70};
    private static int[] u_ai_P = new int[]{200, 201, 202, 203};
    private static int[] u_ai_Q = new int[6];
    private static int[] u_ai_R = new int[6];
    private static int[] u_ai_S = new int[]{8, 6, 4, 3, 2, 1};
    private static boolean u_z_G = false;
    private static int u_i_bK;
    private static boolean u_z_H = false;
    private static int u_i_bL;
    private static int[][] u_aai_f = new int[][]{{71, 72, 73, 74}};
    private static int[][] u_aai_g = new int[][]{{0, 1, 2}, {1, 2, 3}, {2, 3, 4}, {3, 4, 5}};
    private static int u_i_bM = 0;
    private static int u_i_bN = 0;
    private static int u_i_bO;
    private static int u_i_bP;
    private static int u_i_bQ;
    private static int[] u_ai_T = new int[]{12, 148, 16};
    private static int[] u_ai_U = new int[]{59, 60};
    private static int u_i_bR;
    private static int u_i_bS;
    private static String u_str_i;
    private static int[] u_ai_V = new int[]{1, 5, 2, 3, 6, 8};
    private static int[] u_ai_W = new int[]{-1, 9, 34, 35, 8, 7};
    private static int[] u_ai_X = new int[]{1, 2, 3, 6, 8};
    private static int[] u_ai_Y = new int[]{-1, 34, 35, 8, 7};
    private static int u_i_bT = 0;
    private static int u_i_bU;
    private static int[] u_ai_Z = new int[]{59, 60};
    private static int[] u_ai_aa = new int[]{92, 66, 22};
    private static int[] u_ai_ab = new int[]{66, 22};
    private static int u_i_bV;
    private static boolean u_z_I;
    private static String u_str_j;
    private static String u_str_k;
    private static int u_i_bW;
    private static boolean u_z_J = false;
    private static int u_i_bX = milliToFixed(1000);
    private static int u_i_bY;
    private static int u_i_bZ;
    private static int u_i_ca;
    private static int[] u_ai_ac = new int[6];
    private static int u_i_cb;
    private static int u_i_cc;
    private static int u_i_cd;
    private static int u_i_ce;
    private static int u_i_cf;
    private static boolean u_z_K = false;
    private static int[] u_ai_ad = new int[6];
    private static int[] u_ai_ae = new int[6];
    private static boolean u_z_L;
    static int[] dynamicRoadObjects;
    private static boolean k_z_y;
    private static int k_i_al = 120 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int[][] k_aai_f;
    private static int k_i_am;
    static int[] k_ai_N;
    static boolean k_z_z;
    private static int[][] k_aai_g;
    private static int[][][] k_aaai_a;
    private static int[] k_ai_O = new int[]{35, 36, 37};
    private static SimpleAudioPlayer k_oab_a;
    private static boolean k_z_A = true;
    private static boolean k_z_B = false;
    private static short[][] k_aas_a;
    private static short[] k_as_c;
    private static short[] k_as_d;
    private static byte[][][] k_aaab_a;
    private static short[] k_as_e;
    private static short[][] k_aas_b;
    private static short[] k_as_f;
    private static byte[][] k_aab_a;
    private static byte[] k_ab_a;
    private static byte[] k_ab_b;
    private static byte[][] k_aab_b;
    private static byte[][] k_aab_c;
    private static byte[][] k_aab_d;
    private static byte[][] k_aab_e;
    private static int[][][] k_aaai_b;
    private static short[] k_as_g;
    private static short[][] k_aas_c;
    private static short[][] k_aas_d;
    private static short[] k_as_h;
    private static int[] k_ai_P;
    private static int k_i_an;
    static final int SHARP_CURVE_ANGLE = 40 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int DRIFT_CAMERA_YAW_MIN = 5 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int DRIFT_CAMERA_YAW_MAX = 15 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int DRIFT_CAMERA_YAW_DEFAULT = 10 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int MAX_HEADING_ANGLE = 25 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int UNUSED_ANGLE_20 = 20 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int CRASH_SPIN_ANGLE_AT_HIGH_SPEED = 3 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int CRASH_SPIN_ANGLE_AT_LOW_SPEED = 2 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int CRASH_SPIN_HIGH_SPEED = kmhToFixedMetersPerSecond(300);
    static final int CRASH_SPIN_LOW_SPEED = kmhToFixedMetersPerSecond(80);
    static final int ANGLE_UNITS_PER_RADIAN = (GameEngine.ANGLE_FULL_CIRCLE << DeviceConfig.fixedPointShift) / (GameEngine.FIXED_PI << 1);
    static final int STEERING_ASSIST_GAIN = (GameEngine.FIXED_ONE << 2) / 10;
    static final int STEERING_GAIN = GameEngine.FIXED_ONE * 15 / 10;
    private static int UNUSED_FIXED_0_1 = GameEngine.FIXED_ONE / 10;
    static final int STEER_GAIN_HIGH_SPEED = kmhToFixedMetersPerSecond(320);
    static final int STEER_GAIN_MID_SPEED = kmhToFixedMetersPerSecond(200);
    static final int MIN_PLAYER_SPEED = kmhToFixedMetersPerSecond(20);
    private static int UNUSED_SPEED_50 = kmhToFixedMetersPerSecond(50);
    static final int[][] surfaceTypes = new int[][]{
        {10649185, 12226669, 1, 4, DeviceConfig.screenHeight >> 3, 90, -10, 97, 10},
        {3685657, 5330215, 2, 7, DeviceConfig.screenHeight >> 3, 80, -20, 94, -10},
        {5263440, 4210752, 0, -1, DeviceConfig.screenHeight >> 3, 100, 0, 100, 0},
        {8691364, 12832206, 3, 1, DeviceConfig.screenHeight >> 3, 100, 0, 100, 0},
        {10649185, 12226669, 4, -1, DeviceConfig.screenHeight >> 3, 90, -10, 97, 10},
        {3436411, 5928572, 5, 10, DeviceConfig.screenHeight >> 3, 100, 0, 100, 0},
        {10649185, 12226669, 4, -1, DeviceConfig.screenHeight >> 3, 90, -10, 97, 10}
    };
    static final int STEER_ANGLE_LIMIT = 25 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int STRAIGHT_STEER_LIMIT_LOW_SPEED = 19 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int STRAIGHT_STEER_LIMIT_MID_SPEED = 10 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int STRAIGHT_STEER_LIMIT_HIGH_SPEED = 5 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int STRAIGHT_STEER_MIN_NUDGE = 1 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int[] aiSkillTable = new int[]{
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100,
        100
    };
    private static int CAMERA_LAG_MIN = GameEngine.fixedToInt(1087 * -(GameEngine.FIXED_HALF >> 2));
    private static int CAMERA_LAG_RELEASE_RATE = GameEngine.FIXED_ONE * 10 / 55;
    private static int CAMERA_LAG_GROW_RATE = GameEngine.FIXED_ONE / 10;
    private static int CAMERA_LAG_ACCEL_DIVISOR = GameEngine.FIXED_ONE >> 1;
    private static int CAMERA_LAG_PULL_SCALE = GameEngine.FIXED_ONE >> 2;
    static final int SHAKE_DURATION_SIDE_HIT = milliToFixed(400);
    static final int SHAKE_DURATION_HEAVY = milliToFixed(800);
    static final int SHAKE_DURATION_LIGHT = milliToFixed(250);
    private static int screenWidth = DeviceConfig.screenWidth;
    private static int screenHeight = DeviceConfig.screenHeight;
    private static int screenBottom = 0 + screenHeight;
    static final int screenCenterX = 0 + screenWidth / 2;
    private static int k_i_aX = 0 + screenHeight / 2;
    private static int k_i_fL;
    private static int k_i_fM;
    private static int k_i_aY;
    private static int k_i_aZ;
    private static int k_i_ba;
    private static int[] k_ai_R;
    private static int k_i_bb = milliToFixed(8000);
    private static SoundManager k_ow_a;
    private static boolean k_z_C;
    private static boolean k_z_D;
    private static int k_i_bc;
    private static int k_i_bd;
    private static int k_i_be;
    private static int[] k_ai_S;
    private static int k_i_bf;
    private static int k_i_bg;
    private static int k_i_bh;
    private static int[] k_ai_T;
    private static int k_i_bi;
    static int timeAttackZoneStart;
    private static int timeAttackZoneEnd;
    private static int[] timeAttackMedalTimes;
    private static int timeAttackTime;
    private static boolean hasNoRecordYet;
    static int driftZoneStart;
    private static int driftZoneEnd;
    private static int[] driftMedalScores;
    private static int driftScore;
    private static int stopAndGoPhaseTime1 = milliToFixed(6000);
    private static int stopAndGoPhaseTime2 = milliToFixed(8000);
    private static int STOP_AND_GO_PENALTY_COOLDOWN = milliToFixed(3000);
    private static int STOP_AND_GO_PENALTY_TIME = milliToFixed(10000);
    private static int stopAndGoLightFrame;
    private static int stopAndGoPhaseTimer;
    static boolean isStopAndGoPenaltyActive;
    private static int stopAndGoBestScore;
    private static int stopAndGoViolationCount;
    private static int stopAndGoTime;
    private static int lastButNotLeastScore;
    private static int lastButNotLeastBestScore;
    private static int[] LAST_BUT_NOT_LEAST_POINTS_BY_POSITION = new int[]{1, 2, 3, 4, 5, 6};
    private static long lastButNotLeastTickMs;
    private static int tutorialRingBase;
    static int tutorialStep;
    static int isFireHeldAtStart;
    static final int TUTORIAL_STEP_DONE_TIME = 500 << DeviceConfig.fixedPointShift;
    private static int eventZoneStartEvent9;
    private static int eventZoneEndEvent9;
    private static int[] medalTimesEvent9;
    private static int maybeEventTimerEvent9;
    static final int LAST_EVENT10_CONTINUE_TIME = milliToFixed(8000);
    private static int eventTimerEvent10;
    static int eventPhaseTimerEvent10;
    static int eventCounterEvent10;
    private static int[] medalTimesEvent10;
    private static int eventStateEvent10;
    private static int eventZoneStartEvent11;
    private static int eventZoneEndEvent11;
    private static boolean isTutorialRace;
    private static int unlockedDriverFlags;
    private static int unlockedTrackFlags;
    private static int unlockedClassFlags;
    private static int completedCupFlags;
    private static int unlockedCupFlags;
    private static int[] unusedSavedInts = new int[6];
    private static int[] newlyUnlockedTracks;
    private static int unlockedTrackMessageIndex;
    private static int unlockedDriverMessageIndex;
    private static int[] newlyUnlockedDrivers;
    static int[] cupMedalFlags = new int[4];
    private static int newCupFlags = 0;
    private static byte[] raceTrackSlot;
    private static byte[] raceTrackIndex;
    private static String[] raceTrackNames;
    private static byte[] raceThumbnailFrame;
    private static byte[] raceSecondaryImageFrame;
    private static byte[] raceVariantIndex;
    private static String[] raceModeNames;
    private static String[] raceModeHints;
    private static byte[] raceEventType;
    static int currentRaceIndex;
    private static int raceCount;
    static int selectedEventCategory;
    static int ringLimit;
    private static int[] cheatCodeKeys = new int[]{9, 9, 13, 15, 16};
    private static boolean debugToggle;
    private static int[] debugCodeKeys = new int[]{7, 9, 13, 15, 16};
    private static int debugCodeProgress;
    private static boolean areDebugKeysEnabled;
    private static int[] itemCheatPrefixKeys = new int[]{7, 9};
    private static int cheatCodeProgress;
    static boolean areCheatsEnabled;
    private static boolean isInstantFinishArmed;
    private static boolean isInstantFinishLocked;
    private static short[][] introCameraPaths;
    private static int introPathIndex;
    private static int introKeyframe;
    static boolean isVibrationEnabled;
    private static StringBuffer numberBuffer;
    private static int START_BOOST_MAX_CHARGE = milliToFixed(1000);
    static int countdownTimerMs;
    private static int startCountdownRemainingMs;
    private static int countdownSoundTimerMs;
    static int startBoostCharge;
    private static boolean k_z_L;
    private static boolean k_z_M;
    private static boolean k_z_N;
    private static int[] k_ai_ae = new int[]{milliToFixed(400)};
    private static int[] k_ai_af = new int[]{25 * GameEngine.ANGLE_FULL_CIRCLE / 360};
    private static int k_i_ci;
    private static int k_i_fN;
    private static int k_i_cj;
    private static int k_i_ck;
    private static int k_i_cl;
    private static int k_i_cm;
    private static int k_i_cn;
    private static int k_i_co;
    private static int k_i_cp;
    private static int k_i_cq;
    private static short[][][] k_aaas_b;
    private static int[] k_ai_ba;
    private static int k_i_fO;
    private static int k_i_fP;
    private static int k_i_fQ;
    private static int k_i_fR;
    private static int k_i_fS;
    private static short[] k_as_p;
    private static int k_i_cr = DeviceConfig.screenHeight - 20;
    private static int k_i_cs = 0;
    static final int k_i_ct = milliToFixed(3000);
    private static short[] k_as_i;
    static UCls_b k_ob_a;
    static AlphaSpriteAnimator[] k_aoo_a;
    static int k_i_cu;
    static int k_i_cv;
    private static int k_i_cw;
    private static int k_i_cx;
    static int k_i_cy;
    static int k_i_cz;
    private static int[][] k_aai_i;
    private static Image[] k_aimage_a;
    private static Image k_image_a;
    private static int[] k_ai_ag = new int[]{6, 6, 8, 3, 8, 2, 8, 1, 6, 6, 3, 9, 6, 4, 7, 3, 6, 4};
    private static int k_i_cA;
    private static int k_i_cB;
    private static boolean k_z_O;
    static final int k_i_cC;
    static final int k_i_cD = (k_i_cC = milliToFixed(400)) >> 1;
    static int k_i_cE;
    static int resultLateral;
    static int resultProgress;
    static int resultSegment;
    static int convertedLateral;
    static int convertedProgress;
    private static int k_i_cK = 127 << DeviceConfig.fixedPointShift;
    private static int k_i_cL = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    private static int k_i_cM = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    private static int k_i_cN = 67 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int k_i_cO = k_i_cM / 2;
    private static int[][][] k_aaai_c;
    private static int k_i_cP;
    private static Image k_image_b = null;
    private static Graphics k_graphics_a = null;
    public static int k_i_cQ;
    public static int k_i_cR;
    private static int k_i_cS;
    private static int k_i_cT;
    private static boolean k_z_as;
    private static int k_i_fT;
    static int k_i_cU = DeviceConfig.screenHeight;
    static int k_i_cV = DeviceConfig.screenWidth;
    private static int k_i_cW = -1;
    private static int k_i_cX = -1;
    private static int k_i_cY = -1;
    private static int k_i_cZ = -1;
    private static int k_i_da = -1;
    private static int k_i_db = -1;
    private static int k_i_dc = -1;
    private static int k_i_dd = -1;
    private static int k_i_de = -1;
    private static int k_i_df = -1;
    private static boolean k_z_P = false;
    private static int[] k_ai_ah = new int[4];
    private static boolean k_z_Q = false;
    private static boolean k_z_R = false;
    private static boolean k_z_S = false;
    private static boolean k_z_T = false;
    private static int[][] k_aai_j;
    private static int[] k_ai_ai;
    private static int k_i_dg = 8;
    private static int k_i_dh = 0;
    private static int[][] k_aai_k;
    private static int[] k_ai_aj = null;
    private static boolean k_z_U = false;
    private static int[][] k_aai_l;
    private static boolean k_z_V = false;
    private static int[][] k_aai_m;
    private static int k_i_di = -1;
    private static int[][] k_aai_n;
    private static int[][] k_aai_o;
    private static int[][] k_aai_p;
    private static int[] k_ai_ak;
    private static int[][] k_aai_q;
    private static int k_i_dj = 5;
    private static int k_i_dk = 5;
    private static int k_i_dl = DeviceConfig.screenWidth / 10;
    private static int k_i_dm = 0;
    private static boolean k_z_W = false;
    private static boolean k_z_X = false;
    static boolean k_z_Y;
    private static String k_str_k;
    private static Image[] k_aimage_b;
    private static AnimatedSprite[] k_aok_a;
    static AnimatedSprite[] menuSprites;
    static AnimatedSprite[] k_aok_c;
    private static boolean k_z_Z;
    static int maybeCameraPresetParam;
    private static int appliedCameraHeight;
    private static int targetCameraYaw;
    private static int previousCameraYaw;
    static int cameraYaw;
    static int cameraYawExtra;
    private static int cameraPitch;
    private static int cameraPitchOffset;
    static int cameraSegment;
    static int cameraProgress;
    static int cameraLateral;
    private static int maybeSmoothedPlayerValue;
    private static int backgroundYawAccum;
    private static int backgroundPitchAccum;
    static int maybeCameraPreset;
    private static int cameraHeight;
    static int cameraDistanceBehind;
    static int maybeBoostCameraLag;
    static int lapCount;
    private static int[] k_ai_al;
    private static short[] k_as_j;
    private static int[] k_ai_am;
    private static Image[] k_aimage_c;
    private static int k_i_dG;
    private static int k_i_dH;
    private static int k_i_dI;
    private static Image[][] k_aaimage_a;
    static int roadHalfWidth;
    static int shoulderWidth;
    private static int maybeOverlayColor;
    static byte laneDivisions;
    private static short[] k_as_k;
    static int laneWidth;
    static int segmentCount;
    static int totalSegments;
    static int objectSlotsPerSegment;
    static int[] segmentCurve;
    private static int[] segmentSlope;
    static byte[] segmentRoadFlags;
    private static int[] trackLongTableA;
    private static int[] trackLongPairTable;
    static int[] maybeBranchTableA;
    static int[] maybeBranchTableB;
    private static int[][] trackNameTextIds;
    private static int[][] trackInfoB;
    private static int[][] trackInfoC;
    private static int[][] trackInfoD;
    private static int[][] trackInfoE;
    private static int[][] trackInfoF;
    private static int[][] trackInfoG;
    private static int[][] trackInfoH;
    private static int[][] trackInfoI;
    private static int[][] trackInfoJ;
    static int[][][] eventParams;
    private static int[][][] eventLapBonus;
    private static int[][] eventLapBonusCount;
    private static int[][][] eventCollectibles;
    private static int[][] eventCollectibleCount;
    static int[][][] eventExtraInts;
    private static int[][] eventExtraIntCount;
    private static byte[][][] eventsByType;
    private static int[] slotSegmentIndex;
    static int[] slotCameraX;
    static int[] slotCameraDepth;
    static int[] maybeSlotCameraY;
    static int[] slotDirX;
    static int[] slotDirZ;
    static int[] slotDirY;
    private static int[] u_ai_aJ;
    private static int[] u_ai_aK;
    private static int[] u_ai_aL;
    private static int[] u_ai_aM;
    private static short[] u_as_n;
    private static RaceEntity[][] u_aaor_a;
    private static int u_i_eD;
    private static int[] u_ai_aN;
    private static int[] u_ai_aO;
    private static int[] u_ai_aP;
    private static int[] u_ai_aQ;
    private static int[] u_ai_aR;
    private static int[] u_ai_aS;
    private static int u_i_eE;
    private static int[] u_ai_aT;
    private static short[][][] u_aaas_b;
    private static short[][] u_aas_f;
    private static int u_i_eF;
    private static int[] u_ai_aU;
    private static int[][] u_aai_F;
    private static byte[] u_ab_o;
    private static int u_i_eG;
    private static int[] u_ai_aV;
    private static int[] u_ai_aW;
    private static int[] u_ai_aX;
    static byte[] u_ab_b;
    static int u_i_ax;
    private static int u_i_eH;
    private static byte[] u_ab_p;
    private static short[] u_as_o;
    static short[] u_as_b;
    static byte[] u_ab_c;
    static byte[] u_ab_d;
    static int[] u_ai_p;
    private static byte[] u_ab_q;
    private static byte[] u_ab_r;
    static int[] u_ai_q;
    static byte[] segmentRoadsideImage;
    private static int u_i_eI;
    private static int u_i_eJ;
    private static int u_i_eK;
    private static int u_i_eL;
    private static int u_i_eM;
    private static int u_i_eN;
    private static int u_i_eO;
    private static int u_i_eP;
    private static int u_i_eQ;
    private static int u_i_eR;
    private static int u_i_eS;
    private static int u_i_eT;
    private static int u_i_eU;
    private static int u_i_eV;
    private static int u_i_eW;
    private static int[] u_ai_aY;
    private static int u_i_eX;
    static RaceEntity playerRacer;
    static int postDriftLeanFrame;
    static int postDriftLeanDirection;
    static RaceEntity[] racers;
    static RaceEntity[] itemProjectiles;
    private static int[] racerGridOrder;
    private static int raceStartPhase;
    private static int playerSpriteId;
    private static int playerSecondarySpriteId;
    static boolean isSharpCurveAhead;
    private static boolean isRaceLoaded;
    static int frameDeltaFixed;
    static int k_i_et;
    private static boolean[] k_az_a;
    private static int[] k_ai_aT;
    private static boolean[] k_az_b;
    private static boolean[] k_az_c;
    static int[] k_ai_aU;
    static AnimatedSprite k_ok_a;
    static int[] k_ai_aV;
    static int k_i_eu;
    private static int k_i_ev;
    private static int k_i_ew;
    private static long k_j_b;
    static int k_i_ex;
    static int driftCameraYaw;
    private static int u_i_fd;
    static int u_i_aF;
    private static int u_i_fe;
    private static int u_i_ff;
    private static int u_i_fg;
    private static int u_i_fh;
    private static int u_i_fi;
    private static int u_i_fj;
    private static int u_i_fk;
    private static int u_i_fl;
    private static int u_i_fm;
    private static int u_i_fn;
    private static int u_i_fo;
    private static int u_i_fp;
    private static int u_i_fq;
    private static int u_i_fr;
    static boolean isRaceFinished;
    private static boolean u_z_an;
    private static int[] u_ai_bb;
    private static int[] u_ai_bc;
    private static int u_i_fs;
    private static boolean u_z_ao;
    private static int u_i_ft;
    private static int u_i_fu;
    private static boolean u_z_ap;
    static RacingGame u_oh_a;
    private static int u_i_fv;
    private static int u_i_fw;
    private static int u_i_fx;
    private static int u_i_fy;
    private static int u_i_fz;
    static int weatherIntensity;
    private static int u_i_fA;
    private static short[] u_as_p;
    private static int u_i_fB;
    private static boolean u_z_aq = false;
    private static boolean u_z_ar = true;
    private static byte[] u_ab_s;
    private static int u_i_fC;
    private static int u_i_fD;
    private static int[] u_ai_bd = null;

    private static void readSoundQuestionProperty() {
        hasSoundQuestion = true;

        try {
            String text;
            if ((text = GloftSORA.instance.getAppProperty("HAS-SOUND-QUESTION")) != null) {
                text = text.trim();
            }

            if (text != null && text.length() != 0 && text.compareTo("0") == 0) {
                hasSoundQuestion = false;
            }
        } catch (Exception e) {
        }
    }

    private static void um_e_316(int var0) {
        u_i_aZ = var0;
        u_z_m = true;
    }

    private static void um_f_326(int var0) throws Exception {
        switch (gameState) {
            case -1:
                if (var0 == 1) {
                    GameEngine.u_i_a = -1;
                }
            case 0:
            case 11:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 44:
            default:
                break;
            case 1:
                if ((var0 = var0) == 0) {
                    byte[] bytes;
                    if ((bytes = GameEngine.loadRms("Sonic_Racing")) == null) {
                        um_T_51();
                        saveGameData();
                        boolean var2 = false;
                    } else if (bytes[0] != SaveRecordLayout.RECORD_SIZE) {
                        um_T_51();
                        saveGameData();
                        boolean var3 = false;
                    } else {
                        u_i_bs = bytes[1];
                        unlockedDriverFlags = readIntLE(bytes, 2);
                        unlockedTrackFlags = readIntLE(bytes, 6);
                        unlockedClassFlags = readIntLE(bytes, 10);
                        k_i_cj = bytes[14];
                        k_i_ck = bytes[15];
                        completedCupFlags = readIntLE(bytes, 16);
                        u_z_ar = bytes[17] > 0;
                        unlockedCupFlags = readIntLE(bytes, 19);

                        for (int var4 = 0; var4 < 6; var4++) {
                            unusedSavedInts[var4] = readIntLE(bytes, 23 + (var4 << 2));
                        }

                        for (int var5 = 0; var5 < cupMedalFlags.length; var5++) {
                            cupMedalFlags[var5] = readIntLE(bytes, 47 + (var5 << 2));
                        }

                        newCupFlags = readIntLE(bytes, SaveRecordLayout.NEW_CUP_FLAGS_OFFSET);
                        isVibrationEnabled = bytes[SaveRecordLayout.VIBRATION_FLAG_OFFSET] == 1;
                        boolean var6 = true;
                    }

                    numberBuffer = new StringBuffer();
                    k_az_a = new boolean[64];
                    k_ai_aT = new int[64];
                    k_az_c = new boolean[368];
                    k_az_b = new boolean[23];
                    GameEngine.um_a_150("/1", 0, 1);
                    String text = "UTF-8";
                    GameEngine.u_str_a = "UTF-8";
                    k_aimage_b = new Image[20];
                    k_aok_a = new AnimatedSprite[6];
                    menuSprites = new AnimatedSprite[64];
                    k_aok_c = new AnimatedSprite[92];
                    initSoundSystem();
                    boolean var8 = false;
                    u_z_r = false;
                    boolean var9 = false;
                    k_z_M = false;
                    k_z_N = false;
                    k_z_M = false;
                    k_z_N = false;
                    k_z_Y = false;
                    k_z_Z = false;
                    u_i_fi = 0;
                    u_i_fj = 0;
                    u_i_fk = 0;
                    u_i_fl = 0;
                    u_i_fm = DeviceConfig.screenWidth;
                    u_i_fn = DeviceConfig.screenHeight;
                    u_i_fp = 0;
                    u_i_fq = 0;
                    u_i_fo = 0 + u_i_fn;
                    k_aai_f = new int[10][2];
                    k_i_am = 0;
                    UCls_c.um_a_186(false);
                    UCls_c.um_b_238();
                    UCls_v.um_a_186(true);
                    UCls_v.um_b_238();
                    u_as_a = new short[48];
                }

                if (var0 == 1) {
                    k_str_k = "/EN";
                    um_g_335(2);
                }
                break;
            case 2:
                if ((var0 = var0) == 0) {
                    GameEngine.um_a_143("/9");
                    menuSprites[0] = loadSpriteImpl(0, 1, 255, true, true);
                    GameEngine.closePackStream();
                    readSoundQuestionProperty();
                    k_z_Z = true;
                    u_z_x = false;
                    um_c_283(-1, -1);
                }

                if (var0 == 1) {
                    if (u_i_bb > 11000 && u_z_x) {
                        if (!hasSoundQuestion) {
                            u_z_y = true;
                            boolean var10 = true;
                            u_z_r = true;
                            um_a_76(4, 5);
                            um_g_335(4);
                        } else {
                            um_g_335(3);
                        }
                    }

                    if (!k_z_Z && !u_z_x) {
                        if (menuSprites[2] == null || menuSprites[3] == null || menuSprites[5] == null) {
                            GameEngine.um_a_143("/9");
                            menuSprites[2] = loadSpriteImpl(2, 1, 255, false, false);
                            menuSprites[3] = loadSpriteImpl(3, 1, 255, true, true);
                            menuSprites[62] = loadSpriteImpl(62, 1, 255, true, true);
                            menuSprites[5] = loadSpriteImpl(5, 1, 255, true, true);
                            menuSprites[6] = loadSpriteImpl(6, 1, 255, true, true);
                            GameEngine.closePackStream();
                        }

                        k_ai_aU = AnimatedSprite.sharedDecodeBuffer;
                        GameEngine.um_a_147(k_str_k, 0);
                        (u_astr_a = new String[4])[0] = GameEngine.um_b_241(1);
                        u_astr_a[1] = GameEngine.um_b_241(0);
                        u_astr_a[2] = GameEngine.um_b_241(2);
                        u_astr_a[3] = GameEngine.um_b_241(5);
                        if (k_aok_a[0] == null) {
                            GameEngine.um_a_143("/4");
                            k_aok_a[0] = loadSpriteImpl(0, 15, 255, true, true);
                            k_aok_a[1] = loadSpriteImpl(1, 15, 255, true, true);
                            short[] shorts = (short[])GameEngine.um_a_66(3);
                            k_aok_a[0].um_a_214(shorts);
                            shorts = (short[])GameEngine.um_a_66(4);
                            k_aok_a[1].um_a_214(shorts);
                            GameEngine.closePackStream();
                        }

                        u_z_x = true;
                    }
                }

                if (var0 == 2 && (k_z_Z || GameEngine.hasJustResumed || u_i_bb > 3000)) {
                    if (u_i_bb < 6000) {
                        int var12 = 16777215;
                        GameEngine.graphics.setColor(var12);
                        int screenHeight2 = DeviceConfig.screenHeight;
                        var12 = DeviceConfig.screenWidth;
                        GameEngine.um_c_293(GameEngine.graphics, 0, 0, var12, screenHeight2);
                        byte var14 = 0;
                        if (u_i_bb > 3000) {
                            var14 = 1;
                        }

                        AnimatedSprite sprite = menuSprites[0];
                        Graphics graphics = GameEngine.graphics;
                        int var17 = (DeviceConfig.screenWidth >> 1) - (menuSprites[0].um_f_325(var14) >> 1);
                        int var18 = (DeviceConfig.screenHeight >> 1) - (menuSprites[0].um_g_334(var14) >> 1);
                        screenHeight2 = var17;
                        byte var19 = var14;
                        Graphics g = graphics;
                        sprite.um_a_163(g, var19, screenHeight2, var18, 0, 0, 0);
                    } else if (u_i_bb < 9000) {
                        GameEngine.graphics.setColor(0);
                        int screenHeight3 = DeviceConfig.screenHeight;
                        int screenWidth2 = DeviceConfig.screenWidth;
                        GameEngine.um_c_293(GameEngine.graphics, 0, 0, screenWidth2, screenHeight3);
                        k_aok_a[1].um_a_70(1);
                        short[] shorts2 = k_aok_a[1].um_a_149(GameEngine.um_b_241(9), screenWidth - 20);
                        AnimatedSprite sprite2;
                        (sprite2 = k_aok_a[1]).u_i_c = 25;
                        AnimatedSprite sprite3 = k_aok_a[1];
                        Graphics graphics2 = GameEngine.graphics;
                        String text2 = GameEngine.um_b_241(9);
                        int var28 = k_i_aX;
                        int screenCenterX2 = screenCenterX;
                        short[] shorts3 = shorts2;
                        String text3 = text2;
                        Graphics g2 = graphics2;
                        sprite3.um_a_167(g2, text3, shorts3, screenCenterX2, var28, 0, -1, 3, -1);
                    } else {
                        GameEngine.graphics.setColor(0);
                        int screenHeight4 = DeviceConfig.screenHeight;
                        int screenWidth3 = DeviceConfig.screenWidth;
                        GameEngine.um_c_293(GameEngine.graphics, 0, 0, screenWidth3, screenHeight4);
                        k_aok_a[1].um_a_70(1);
                        short[] shorts4 = k_aok_a[1].um_a_149(GameEngine.um_b_241(10), screenWidth - 20);
                        AnimatedSprite sprite4;
                        (sprite4 = k_aok_a[1]).u_i_c = 25;
                        AnimatedSprite sprite5 = k_aok_a[1];
                        Graphics graphics3 = GameEngine.graphics;
                        String text4 = GameEngine.um_b_241(10);
                        int var40 = k_i_aX;
                        int screenCenterX3 = screenCenterX;
                        short[] shorts5 = shorts4;
                        String text5 = text4;
                        Graphics g3 = graphics3;
                        sprite5.um_a_167(g3, text5, shorts5, screenCenterX3, var40, 0, -1, 3, -1);
                    }

                    k_z_Z = false;
                }

                if (var0 == 3) {
                    unloadMenuSprite(0);
                }
                break;
            case 3:
                if ((var0 = var0) == 0) {
                    k_aok_a[1].um_d_296();
                    GameEngine.um_a_147(k_str_k, 2);
                    byte var45 = 9;
                    um_g_338(9, -1);
                    um_a_125(2, u_ai_E);
                    um_c_283(1, -1);
                    GameEngine.um_a_143("/9");
                    if (menuSprites[4] == null) {
                        um_a_119(4, true);
                    }

                    GameEngine.closePackStream();
                    u_z_y = false;
                    k_z_Z = true;
                    u_z_z = false;
                }

                if (var0 == 1) {
                    um_ao_231();
                    int justReleasedKey = GameEngine.getJustReleasedKey();
                    if (GameEngine.hasJustResumed) {
                        u_z_y = false;
                    }

                    if (justReleasedKey == 1 || justReleasedKey == 2) {
                        u_z_y = !u_z_y;
                        k_z_Z = true;
                    }

                    if (justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11 || um_r_407()) {
                        boolean var47 = u_z_y;
                        u_z_r = u_z_y;
                        um_a_108(0, 20, false, 0);
                        um_a_76(4, 5);
                        um_g_335(4);
                    }
                }

                boolean var48;
                if (var0 == 2 && (var48 = k_z_Z | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite6 = menuSprites[4];
                    Graphics graphics4 = GameEngine.graphics;
                    sprite6.um_a_163(graphics4, 0, 0, 0, 0, 0, 0);
                    sprite6 = menuSprites[4];
                    Graphics graphics5 = GameEngine.graphics;
                    sprite6.um_a_163(graphics5, 1, 0, 0, 0, 0, 0);
                    km_d_557(u_z_y ? 1 : 0, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    k_z_Z = false;
                }
                break;
            case 4:
                if ((var0 = var0) == 0) {
                    showOnDisplay();
                    k_aok_a[1].um_d_296();
                    um_c_283(-1, -1);
                    int var52 = u_i_bj;
                    u_z_q = false;
                    u_i_bi = 0;
                    u_i_be = 0;
                    u_i_bf = 0;
                    u_i_bd = var52;
                    u_i_bg = getLoadStepCount(var52);
                    int var53 = u_i_bd;
                    u_i_bh = (u_i_bd & 2) != 0 ? 227 : ((var53 & 4) != 0 ? 146 : ((var53 & 8) != 0 ? 227 : 0));
                    um_u_418();
                    k_z_Z = true;
                }

                if (var0 == 3) {
                    unloadMenuSprite(23);
                    u_i_bj = 0;
                    u_str_d = null;
                    u_str_e = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }
                }

                if (var0 == 1) {
                    if ((u_i_bd & 2) != 0) {
                        um_b_271(false);
                    } else if ((u_i_bd & 8) != 0) {
                        um_b_271(true);
                    } else if ((u_i_bd & 4) != 0) {
                        um_M_37();
                    }

                    if (!u_z_q) {
                        u_i_bi++;
                        if (++u_i_be >= u_i_bg) {
                            u_i_bi = u_i_bh;
                            if ((u_i_bd & 2) != 0) {
                                u_i_bd &= -3;
                            } else if ((u_i_bd & 4) != 0) {
                                u_i_bd &= -5;
                            } else if ((u_i_bd & 8) != 0) {
                                u_i_bd &= -9;
                            }

                            if (u_i_bd == 0) {
                                u_z_q = true;
                            } else {
                                u_i_be = 0;
                                u_i_bg = getLoadStepCount(u_i_bd);
                            }
                        }
                    }

                    if (u_z_q) {
                        if (u_i_bk == 38 || u_i_bk == 5 || u_i_bk == 6 || u_i_bk == 17) {
                            pushOrRewindToState(u_i_bk);
                            k_z_Z = true;
                            break;
                        }

                        um_g_336(milliToFixed(GameEngine.k_i_fe));
                        k_z_Z = true;
                        int var54;
                        if ((var54 = GameEngine.getJustReleasedKey()) == 5 || var54 == 11 || km_C_10()) {
                            pushOrRewindToState(u_i_bk);
                            if (u_i_bk == 40 || u_i_bk == 41) {
                                int var55;
                                if ((var55 = getDriverPortraitSpriteId(u_i_bP)) >= 0) {
                                    unloadMenuSprite(var55);
                                }

                                menuSprites[4].um_c_275();
                                unloadMenuSprite(4);
                                menuSprites[7].um_c_275();
                                unloadMenuSprite(7);
                                menuSprites[9].um_c_275();
                                unloadMenuSprite(9);
                                menuSprites[playerSpriteId].um_a_83(0, 0, -1, -1);
                                menuSprites[playerSpriteId].um_b_238();
                            }
                        }
                    }
                }

                if (var0 == 2) {
                    int var56 = ((menuSprites[4] == null && menuSprites[7] == null) ? 1 : 0);
                    int var57 = ((k_z_Z | GameEngine.hasJustResumed && (var56 == 0)) ? 1 : 0);
                    int screenHeight5 = DeviceConfig.screenHeight;
                    int screenWidth4 = DeviceConfig.screenWidth;
                    GameEngine.um_b_268(GameEngine.graphics, 0, 0, screenWidth4, screenHeight5);
                    if (((var57) != 0)) {
                        AnimatedSprite sprite7 = menuSprites[4];
                        Graphics graphics6 = GameEngine.graphics;
                        sprite7.um_a_163(graphics6, 0, 0, 0, 0, 0, 0);
                        sprite7 = menuSprites[4];
                        Graphics graphics7 = GameEngine.graphics;
                        sprite7.um_a_163(graphics7, 1, 0, 0, 0, 0, 0);
                        if (u_z_q) {
                            if (um_i_351() && previousGameState != 3) {
                                k_aok_a[1].um_a_70(0);
                                sprite7 = k_aok_a[1];
                                int var63 = KIfc_d.k_i_a;
                                String text6 = u_str_e;
                                Graphics graphics8 = GameEngine.graphics;
                                sprite7.um_a_166(graphics8, text6, 10, var63, 36, true);
                            }
                        } else {
                            k_aok_a[0].um_a_70(0);
                            sprite7 = k_aok_a[0];
                            int var66 = KIfc_d.k_i_a;
                            String text7 = u_str_d;
                            Graphics graphics9 = GameEngine.graphics;
                            sprite7.um_a_166(graphics9, text7, 10, var66, 36, true);
                        }

                        k_z_Z = false;
                    }

                    int var69 = u_i_bh == 0 ? 100 : u_i_bh;
                    if (((u_i_bj & 2) != 0 || (u_i_bj & 8) != 0) && (var57 != 0)) {
                        byte var70 = 0;
                        int var71 = raceThumbnailFrame[var70];
                        AnimatedSprite sprite8 = menuSprites[7];
                        var57 = screenCenterX;
                        Graphics graphics10 = GameEngine.graphics;
                        sprite8.um_a_163(graphics10, 0, var57, 0, 0, 0, 0);
                        if (u_z_G) {
                            if (u_i_bK == 2) {
                                menuSprites[9].um_a_70(0);
                                int var74 = 16711680;
                                GameEngine.graphics.setColor(var74);
                                sprite8 = menuSprites[9];
                                int var75 = u_aai_g[u_as_a[16]][0];
                                Graphics graphics11 = GameEngine.graphics;
                                sprite8.um_a_163(graphics11, var75, 15, 90, 0, 0, 0);
                                if (u_i_bK > 0) {
                                    GameEngine.um_d_307(15, 90, 95, 47);
                                }

                                sprite8 = menuSprites[9];
                                var57 = u_aai_g[u_as_a[16]][1];
                                Graphics graphics12 = GameEngine.graphics;
                                sprite8.um_a_163(graphics12, var57, 75, 100, 0, 0, 0);
                                if (u_i_bK > 1) {
                                    GameEngine.um_d_307(75, 100, 95, 47);
                                }

                                sprite8 = menuSprites[9];
                                int var78 = u_aai_g[u_as_a[16]][u_i_bK];
                                int var79 = 15 + u_i_bK * 60;
                                int var80 = 90 + u_i_bK * 10;
                                var71 = var79;
                                var56 = var78;
                                Graphics graphics13 = GameEngine.graphics;
                                sprite8.um_a_163(graphics13, var56, var71, var80, 0, 0, 0);
                            } else {
                                menuSprites[9].um_a_70(u_i_bK == 2 ? 0 : 1);
                                sprite8 = menuSprites[9];
                                var57 = u_aai_g[u_as_a[16]][2];
                                Graphics graphics14 = GameEngine.graphics;
                                sprite8.um_a_163(graphics14, var57, 135, 110, 0, 0, 0);
                                menuSprites[9].um_a_70(u_i_bK > 1 ? 0 : 1);
                                sprite8 = menuSprites[9];
                                var56 = u_aai_g[u_as_a[16]][1];
                                Graphics graphics15 = GameEngine.graphics;
                                sprite8.um_a_163(graphics15, var56, 75, 100, 0, 0, 0);
                                int var84 = 16711680;
                                GameEngine.graphics.setColor(var84);
                                if (u_i_bK > 1) {
                                    GameEngine.um_d_307(75, 100, 95, 47);
                                }

                                menuSprites[9].um_a_70(0);
                                sprite8 = menuSprites[9];
                                int var85 = u_aai_g[u_as_a[16]][0];
                                Graphics graphics16 = GameEngine.graphics;
                                sprite8.um_a_163(graphics16, var85, 15, 90, 0, 0, 0);
                                if (u_i_bK > 0) {
                                    GameEngine.um_d_307(15, 90, 95, 47);
                                }

                                menuSprites[9].um_a_70(0);
                                sprite8 = menuSprites[9];
                                int var87 = u_aai_g[u_as_a[16]][u_i_bK];
                                int var88 = 15 + u_i_bK * 60;
                                var85 = 90 + u_i_bK * 10;
                                var71 = var88;
                                var57 = var87;
                                Graphics graphics17 = GameEngine.graphics;
                                sprite8.um_a_163(graphics17, var57, var71, var85, 0, 0, 0);
                            }
                        } else {
                            menuSprites[9].um_a_70(0);
                            sprite8 = menuSprites[9];
                            byte var90 = (byte)var71;
                            Graphics graphics18 = GameEngine.graphics;
                            sprite8.um_a_163(graphics18, var90, 20, 90, 0, 0, 0);
                        }

                        int var92 = k_aai_g[getDriverField(u_i_bP, 0)][3];
                        if (menuSprites[var92] != null) {
                            k_aok_a[0].um_a_70(0);
                            sprite8 = k_aok_a[0];
                            byte var93 = 0;
                            String text8 = raceTrackNames[var93];
                            int var95 = DeviceConfig.screenWidth >> 1;
                            String text9 = text8;
                            Graphics graphics19 = GameEngine.graphics;
                            sprite8.um_a_166(graphics19, text9, var95, 10, 17, true);
                            int[] ints = new int[4];
                            menuSprites[var92].um_a_210(ints, 0, 0, 0, 0);
                            sprite8 = menuSprites[var92];
                            Graphics graphics20 = GameEngine.graphics;
                            sprite8.um_a_163(graphics20, 0, 270, 160, 0, 0, 0);
                            sprite8 = menuSprites[7];
                            int var100 = KIfc_m.u_i_g;
                            int screenWidth5 = DeviceConfig.screenWidth;
                            Graphics graphics21 = GameEngine.graphics;
                            sprite8.um_a_163(graphics21, 1, screenWidth5, var100, 1, 0, 0);
                            sprite8 = k_aok_a[2];
                            Graphics graphics22 = GameEngine.graphics;
                            text8 = u_str_g;
                            int var104 = DeviceConfig.screenWidth - (menuSprites[7].um_f_325(1) >> 1);
                            int var105 = KIfc_m.u_i_g + 2;
                            int var106 = var104;
                            String text10 = text8;
                            Graphics g4 = graphics22;
                            sprite8.um_a_166(g4, text10, var106, var105, 17, true);
                        }

                        k_aok_a[1].um_a_70(1);
                        short[] shorts6 = k_aok_a[1].um_a_149(u_str_h, 390);
                        sprite8 = k_aok_a[1];
                        Graphics graphics23 = GameEngine.graphics;
                        String text11 = u_str_h;
                        int var112 = 115 + (110 - shorts6[0] * k_aok_a[1].um_d_295() >> 1);
                        short[] shorts7 = shorts6;
                        String text12 = text11;
                        Graphics g5 = graphics23;
                        sprite8.um_a_167(g5, text12, shorts7, 396, var112, 0, -1, 24, -1);
                    }

                    AnimatedSprite sprite9 = menuSprites[23];
                    int var117;
                    if ((var117 = KIfc_d.k_i_c * u_i_bi / var69) > KIfc_d.k_i_c) {
                        var117 = KIfc_d.k_i_c;
                    }

                    GameEngine.graphics.setColor(0);
                    int var118 = KIfc_d.k_i_c;
                    int var119 = KIfc_d.k_i_d;
                    GameEngine.um_c_293(GameEngine.graphics, 0, var119, var118, 14);
                    int var120 = var117;
                    int var121 = KIfc_d.k_i_b;
                    GameEngine.um_b_268(GameEngine.graphics, 3, var121, var120, 10);
                    int var122 = var117 - KIfc_d.k_i_c;
                    int var123 = KIfc_d.k_i_b;
                    int var124 = var122;
                    Graphics graphics24 = GameEngine.graphics;
                    sprite9.um_a_163(graphics24, 0, var124, var123, 0, 0, 0);
                    int screenHeight6 = DeviceConfig.screenHeight;
                    int screenWidth6 = DeviceConfig.screenWidth;
                    GameEngine.um_b_268(GameEngine.graphics, 0, 0, screenWidth6, screenHeight6);
                }
                break;
            case 5:
                if ((var0 = var0) == 0) {
                    um_u_418();
                    k_z_Z = true;
                    boolean var128 = false;
                    byte var129 = 5;
                    boolean var130 = false;
                    um_a_108(0, var129, var128, 0);
                    saveGameData();
                    k_i_ck = 100000;
                }

                if (var0 == 1) {
                    int justReleasedKey2 = GameEngine.getJustReleasedKey();
                    um_g_336(milliToFixed(GameEngine.k_i_fe));
                    if (u_z_A != um_i_351()) {
                        u_z_A = !u_z_A;
                        k_z_Z = true;
                    }

                    if (justReleasedKey2 == 5 || justReleasedKey2 == 11 || km_C_10()) {
                        um_g_335(6);
                    }
                }

                if (var0 == 2 && k_z_Z) {
                    AnimatedSprite sprite10 = menuSprites[1];
                    Graphics graphics25 = GameEngine.graphics;
                    sprite10.um_a_163(graphics25, 0, 0, 0, 0, 0, 0);
                    if (u_z_A) {
                        k_aok_a[0].um_a_70(2);
                        sprite10 = k_aok_a[0];
                        Graphics graphics26 = GameEngine.graphics;
                        String text13 = GameEngine.um_b_241(22);
                        int var136 = DeviceConfig.screenWidth >> 1;
                        var0 = KIfc_y.k_i_b;
                        int var137 = var136;
                        String text14 = text13;
                        Graphics g6 = graphics26;
                        sprite10.um_a_166(g6, text14, var137, var0, 33, true);
                    }

                    k_z_Z = false;
                }
                break;
            case 6:
                if ((var0 = var0) == 0) {
                    um_l_376(6);
                    um_m_383(u_as_a[6]);
                    setScreenTitle(27);
                    um_c_283(-1, -1);
                    k_z_Z = true;
                    u_i_bG = 0;
                    u_z_G = false;
                    GameEngine.mapKey(false, 50, 8);
                    GameEngine.mapKey(false, 52, 10);
                    GameEngine.mapKey(false, 54, 12);
                    GameEngine.mapKey(false, 56, 14);
                    GameEngine.mapKey(false, 53, 11);
                    if (previousGameState == 4 || previousGameState == 46) {
                        boolean var140 = false;
                        byte var141 = 5;
                        boolean var142 = false;
                        um_a_108(0, var141, var140, 0);
                    }

                    um_a_202(u_ai_D);
                }

                if (var0 == 3) {
                    u_as_a[6] = (short)u_i_bn;
                    u_i_bp = 6;
                }

                if (var0 == 1) {
                    if (um_m_381()) {
                        k_z_Z = true;
                        break;
                    }

                    um_ab_218();
                    if (u_i_bG > 0) {
                        u_i_bG--;
                    }

                    if (!u_z_B && u_i_bG == 0 && um_a_80(1, 3, 3)) {
                        u_z_B = true;
                        u_i_bF = 6;
                        u_i_bG = 8;
                    }

                    if (u_z_B && u_i_bF == 1 && !um_i_354(u_i_bo)) {
                        int var143 = km_h_610();
                        u_i_bn = u_i_bn + u_i_bB + var143;
                        if (u_ai_C[u_i_bn] != -1) {
                            if (u_ai_C[u_i_bn] == 17 && !um_m_384(3)) {
                                um_g_335(45);
                            } else {
                                um_g_335(u_ai_C[u_i_bn]);
                            }
                        }

                        u_i_bn = u_i_bn - u_i_bB - var143;
                    }

                    um_x_428();
                }

                if (var0 == 2) {
                    km_b_438(6, u_ai_B);
                    um_w_425();
                }
                break;
            case 7:
                if ((var0 = var0) == 0) {
                    um_n_389(2);
                    um_o_395(0);
                    if (k_z_Y) {
                        setScreenTitle(8);
                        um_a_125(2, u_ai_F);
                        byte var144 = 14;
                        um_g_338(14, -1);
                    } else {
                        setScreenTitle(24);
                        um_a_125(2, u_ai_E);
                        byte var145 = 25;
                        um_g_338(25, -1);
                    }

                    um_c_283(-1, -1);
                    u_z_z = false;
                }

                if (var0 == 4) {
                    um_o_395(0);
                }

                if (var0 == 5) {
                    um_o_395(0);
                }

                if (var0 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_395(0);
                        u_z_o = false;
                    }

                    if (um_b_247(7, 7)) {
                        if (u_i_bq == 0) {
                            um_l_373();
                        } else if (u_i_bq == 1) {
                            showOnDisplay();
                            um_g_335(-1);
                        }
                    }
                }

                boolean var146;
                if (var0 == 2 && (var146 = k_z_Z | GameEngine.hasJustResumed)) {
                    if (k_z_Y) {
                        switch (u_i_bU) {
                            case 41:
                                um_ad_220();
                                break;
                            case 42:
                            case 43:
                                um_q_402();
                        }
                    } else {
                        km_b_438(6, u_ai_B);
                    }

                    km_d_557(u_i_bq, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    k_z_Z = false;
                }
                break;
            case 8:
                if ((var0 = var0) == 0) {
                    um_n_389(2);
                    um_o_395(0);
                    um_g_338(7, 14);
                    um_a_125(2, u_ai_F);
                    um_c_283(1, 2);
                    u_z_z = false;
                }

                if (var0 == 4) {
                    um_o_395(0);
                }

                if (var0 == 5) {
                    um_o_395(0);
                }

                if (var0 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_395(0);
                        u_z_o = false;
                    }

                    if (um_b_247(7, 7)) {
                        if (u_i_bq == 0) {
                            um_l_373();
                        } else if (u_i_bq == 1) {
                            um_a_76(4, 6);
                            pushOrRewindToState(4);
                            u_z_G = false;
                            k_z_Y = false;
                        }
                    }
                }

                boolean var147;
                if (var0 == 2 && (var147 = k_z_Z | GameEngine.hasJustResumed)) {
                    switch (u_i_bU) {
                        case 41:
                            um_ad_220();
                            break;
                        case 42:
                        case 43:
                            um_q_402();
                    }

                    km_d_557(u_i_bq, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    k_z_Z = false;
                }
                break;
            case 9:
                if ((var0 = var0) == 0) {
                    um_n_389(2);
                    um_o_395(0);
                    byte var148 = 15;
                    um_g_338(15, -1);
                    um_a_125(2, u_ai_F);
                    um_c_283(1, 2);
                    u_z_z = false;
                }

                if (var0 == 4) {
                    um_o_395(0);
                }

                if (var0 == 5) {
                    um_o_395(0);
                }

                if (var0 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_395(0);
                        u_z_o = false;
                    }

                    if (um_b_247(7, 7)) {
                        if (u_i_bq == 0) {
                            um_l_373();
                        } else if (u_i_bq == 1) {
                            isRaceLoaded = false;
                            showOnDisplay();
                            pushOrRewindToState(40);
                        }
                    }
                }

                boolean var149;
                if (var0 == 2 && (var149 = k_z_Z | GameEngine.hasJustResumed)) {
                    switch (u_i_bU) {
                        case 41:
                            um_ad_220();
                            break;
                        case 42:
                        case 43:
                            um_q_402();
                    }

                    km_d_557(u_i_bq, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    k_z_Z = false;
                }
                break;
            case 10:
                if ((var0 = var0) == 0) {
                    um_n_389(2);
                    um_o_395(0);
                    setScreenTitle(16);
                    byte var150 = 25;
                    um_g_338(25, -1);
                    um_a_125(2, u_ai_E);
                    um_c_283(1, 2);
                    k_z_Z = true;
                    u_z_z = false;
                }

                if (var0 == 4) {
                    um_o_395(0);
                }

                if (var0 == 5) {
                    um_o_395(0);
                }

                if (var0 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_395(0);
                        u_z_o = false;
                    }

                    if (um_b_247(7, 7)) {
                        if (u_i_bq == 1) {
                            um_T_51();
                            initRecordTables();
                            um_o_392();
                            um_n_386();
                            saveGameData();
                        }

                        um_l_373();
                    }
                }

                boolean var151;
                if (var0 == 2 && (var151 = k_z_Z | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite11 = menuSprites[4];
                    Graphics graphics27 = GameEngine.graphics;
                    sprite11.um_a_163(graphics27, 0, 0, 0, 0, 0, 0);
                    sprite11 = menuSprites[4];
                    Graphics graphics28 = GameEngine.graphics;
                    sprite11.um_a_163(graphics28, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    sprite11 = menuSprites[7];
                    int var155 = screenBottom - 32;
                    int screenCenterX4 = screenCenterX;
                    graphics28 = GameEngine.graphics;
                    sprite11.um_a_163(graphics28, 0, screenCenterX4, var155, 0, 0, 0);
                    km_d_557(u_i_bq, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    k_z_Z = false;
                }
                break;
            case 12:
                km_N_52(var0);
                break;
            case 14:
                if ((var0 = var0) == 0) {
                    um_l_376(um_i_349());
                    um_m_383(u_as_a[14]);
                    setScreenTitle(32);
                    um_c_283(1, 2);
                    k_z_Z = true;
                    u_i_bO = u_i_bP = u_i_bn;
                    u_i_bQ = 0;
                    um_a_202(u_ai_G);
                    u_i_bI = 0;
                    u_i_bJ = -1;
                }

                if (var0 == 3) {
                    u_as_a[14] = (short)u_i_bn;
                }

                if (var0 == 1) {
                    int var157 = u_i_bn;
                    int var158 = menuSprites[getDriverPortraitSpriteId(u_i_bn)].paletteCount;
                    if (u_i_bI == 0) {
                        boolean var159 = um_k_370(u_i_bn);
                        um_as_235();
                        int var160 = var159 ? 7 : 5;
                        int var161 = var159 ? 7 : 5;
                        um_c_283(var159 ? 1 : -1, 2);
                        if ((!handleMenuInputWithFlag(var158, var160, var161, true) || u_i_bI != 0) && !k_z_V) {
                            u_i_bO = u_i_bP;
                            u_i_bP = u_i_bn;
                            u_i_bQ = u_as_c[u_i_bn];
                            if (var157 != u_i_bn) {
                                u_i_bI = 300;
                            }

                            u_i_bJ = -1;
                        } else {
                            k_z_V = false;
                            u_i_bv = u_i_bP;
                            u_str_h = GameEngine.um_b_241(263 + GameEngine.randomRange(0, 7));
                            if (u_z_G) {
                                um_g_335(16);
                            } else {
                                um_g_335(12);
                            }
                        }

                        boolean keyJustReleased = GameEngine.isKeyJustReleased(1) || GameEngine.isKeyJustReleased(8);
                        boolean keyJustReleased2 = GameEngine.isKeyJustReleased(2) || GameEngine.isKeyJustReleased(14);
                        boolean keyJustReleased3 = GameEngine.isKeyJustReleased(3) || GameEngine.isKeyJustReleased(10);
                        boolean keyJustReleased4 = GameEngine.isKeyJustReleased(4) || GameEngine.isKeyJustReleased(12);
                        boolean var166 = false;
                        int var167 = um_i_349();
                        if (keyJustReleased && u_i_bI == 0) {
                            u_i_bn = (var167 / 2 + u_i_bn) % var167;
                        }

                        if (keyJustReleased2 && u_i_bI == 0) {
                            u_i_bn = (var167 * 3 / 2 + u_i_bn) % var167;
                        }

                        if ((u_i_bn & 1) == 0) {
                            if (keyJustReleased3 && u_i_bI == 0) {
                                var166 = true;
                                u_i_bn++;
                            }
                        } else if (keyJustReleased4 && u_i_bI == 0) {
                            var166 = true;
                            u_i_bn--;
                        }

                        if ((keyJustReleased || keyJustReleased2 || var166) && u_i_bI == 0) {
                            k_z_Z = true;
                            u_i_bO = u_i_bP;
                            u_i_bP = u_i_bn;
                            u_i_bQ = u_as_c[u_i_bn];
                            if (var157 != u_i_bn) {
                                u_i_bI = 300;
                            }

                            u_i_bJ = 1;
                        }

                        if (!var159) {
                            um_x_428();
                        }
                    } else if ((u_i_bI = u_i_bI - GameEngine.k_i_fe) < 0) {
                        u_i_bI = 0;
                    }
                }

                if (var0 == 2) {
                    AnimatedSprite sprite12 = menuSprites[4];
                    Graphics graphics29 = GameEngine.graphics;
                    sprite12.um_a_163(graphics29, 0, 0, 0, 0, 0, 0);
                    sprite12 = menuSprites[4];
                    Graphics graphics30 = GameEngine.graphics;
                    sprite12.um_a_163(graphics30, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    sprite12 = menuSprites[7];
                    var0 = screenBottom - 32;
                    int screenCenterX5 = screenCenterX;
                    Graphics graphics31 = GameEngine.graphics;
                    sprite12.um_a_163(graphics31, 0, screenCenterX5, var0, 0, 0, 0);
                    um_B_4();
                    if (!um_k_370(u_i_bn)) {
                        um_w_425();
                    }
                }
                break;
            case 15:
                if ((var0 = var0) == 0) {
                    um_l_376(4);
                    um_m_383(u_as_a[15]);
                    u_i_bG = 0;
                    setScreenTitle(192);
                    um_c_283(1, 2);
                    um_a_202(u_ai_J);
                    k_z_Z = true;
                }

                if (var0 == 3) {
                    u_as_a[15] = (short)u_i_bn;
                    u_i_bp = 15;
                }

                if (var0 == 1) {
                    if (u_i_bG > 0) {
                        u_i_bG--;
                    }

                    if (!u_z_B && u_i_bG == 0 && um_a_80(1, 7, 3)) {
                        u_z_B = true;
                        u_i_bF = 4;
                        u_i_bG = 8;
                    }

                    if (u_z_B && u_i_bF == 1 && !um_i_354(u_i_bo)) {
                        u_i_bn = u_i_bn + u_i_bB;
                        if (u_ai_I[u_i_bn] != -1) {
                            selectedEventCategory = 0 + u_i_bn + 2;
                            um_g_335(u_ai_I[u_i_bn]);
                        }

                        u_i_bn = u_i_bn - u_i_bB;
                    }

                    um_x_428();
                }

                if (var0 == 2) {
                    km_b_438(4, u_ai_H);
                    um_w_425();
                }
                break;
            case 16:
                km_S_67(var0);
                break;
            case 17:
                if ((var0 = var0) == 0) {
                    um_l_376(5);
                    um_m_383(u_as_a[17]);
                    u_z_G = false;
                    setScreenTitle(150);
                    um_c_283(1, 2);
                    um_a_202(u_ai_M);
                    k_z_Z = true;
                    u_i_bG = 0;
                    um_u_418();
                    if (!isSoundPlaying(0) && (previousGameState == 4 || previousGameState == 38)) {
                        boolean var173 = false;
                        byte var174 = 5;
                        boolean var175 = false;
                        um_a_108(0, var174, var173, 0);
                    }
                }

                if (var0 == 3) {
                    u_as_a[17] = (short)u_i_bn;
                    u_i_bp = 17;
                }

                if (var0 == 1) {
                    if (u_i_bG > 0) {
                        u_i_bG--;
                    }

                    if (!u_z_B && u_i_bG == 0) {
                        if (um_a_80(1, 7, 3)) {
                            u_z_B = true;
                            u_i_bF = 5;
                            u_i_bG = 8;
                        }

                        if (GameEngine.isKeyJustPressed(19) || um_u_419()) {
                            um_l_373();
                            um_l_373();
                            um_g_335(6);
                        }
                    }

                    if (u_z_B && u_i_bF == 1 && !um_i_354(u_i_bo)) {
                        u_i_bn = u_i_bn + u_i_bB;
                        if (u_ai_L[u_i_bn] != -1) {
                            if (u_i_bn == 1) {
                                selectedEventCategory = 0;
                            } else if (u_i_bn == 2) {
                                selectedEventCategory = 1;
                            } else if (u_i_bn == 0) {
                                selectedEventCategory = 0;
                                u_z_G = true;
                            }

                            if (u_i_bn != 4) {
                                um_g_335(u_ai_L[u_i_bn]);
                            } else {
                                um_R_47();
                                um_a_76(2, 41);
                                um_g_335(4);
                            }
                        }

                        u_i_bn = u_i_bn - u_i_bB;
                    }

                    um_x_428();
                    um_g_336(milliToFixed(GameEngine.k_i_fe));
                }

                if (var0 == 2) {
                    km_b_438(5, u_ai_K);
                    um_w_425();
                }
                break;
            case 18:
                um_t_417(var0);
                break;
            case 30:
                km_T_70(var0);
                break;
            case 31:
                if ((var0 = var0) == 0) {
                    um_l_376(21);
                    um_m_383(0);
                    setScreenTitle(34);
                    um_c_283(-1, 2);
                    u_i_bR = 145;
                    k_z_Z = true;
                    k_z_S = false;
                }

                if (var0 == 1) {
                    u_i_bH++;
                    k_z_S = false;
                    handleMenuInputWithFlag(1, 5, 5, true);
                }

                int var176;
                if (var0 == 2 && ((var176 = ((k_z_Z | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
                    AnimatedSprite sprite13 = menuSprites[4];
                    Graphics graphics32 = GameEngine.graphics;
                    sprite13.um_a_163(graphics32, 0, 0, 0, 0, 0, 0);
                    sprite13 = menuSprites[4];
                    Graphics graphics33 = GameEngine.graphics;
                    sprite13.um_a_163(graphics33, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    GameEngine.setTranslucentFillColor(-1442840576);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, screenWidth, 0 + screenBottom - 64);
                    sprite13 = menuSprites[7];
                    int var180 = screenBottom - 32;
                    var176 = screenCenterX;
                    Graphics graphics34 = GameEngine.graphics;
                    sprite13.um_a_163(graphics34, 0, var176, var180, 0, 0, 0);
                    int var182 = menuSprites[6].um_f_325(0);
                    int var183 = menuSprites[6].um_a_65(0);
                    var180 = GameEngine.k_i_fg / 2 % var183;
                    sprite13 = menuSprites[6];
                    Graphics graphics35 = GameEngine.graphics;
                    int var185 = um_n_387() && k_i_di == 1 ? var180 : 0;
                    int var186 = DeviceConfig.screenWidth - (var182 >> 1);
                    var176 = DeviceConfig.screenHeight >> 1;
                    var0 = var186;
                    int var187 = var185;
                    Graphics g7 = graphics35;
                    sprite13.um_a_164(g7, 1, var187, var0, var176, 0, 0, 0);
                    sprite13 = menuSprites[6];
                    graphics35 = GameEngine.graphics;
                    var185 = um_n_387() && k_i_di == 0 ? var180 : 0;
                    var186 = var182 >> 1;
                    int var189 = DeviceConfig.screenHeight >> 1;
                    var183 = var186;
                    var182 = var185;
                    Graphics g8 = graphics35;
                    sprite13.um_a_164(g8, 0, var182, var183, var189, 0, 0, 0);
                    int var191;
                    String text15 = GameEngine.um_b_241(var191 = 104 + (u_i_bn << 1));
                    short[] shorts8 = k_aok_a[1].um_a_149(text15, 310);
                    sprite13 = k_aok_a[1];
                    var183 = KIfc_j.k_i_a;
                    short[] shorts9 = shorts8;
                    String text16 = text15;
                    Graphics graphics36 = GameEngine.graphics;
                    sprite13.um_a_167(graphics36, text16, shorts9, var183, 40, 0, -1, 17, -1);
                    String text17 = GameEngine.um_b_241(var187 = 103 + (u_i_bn << 1));
                    short[] shorts10;
                    if ((shorts10 = k_aok_a[1].um_a_149(text17, 310))[0] > 5) {
                        int var199 = shorts10[0] * (k_aok_a[1].um_d_295() + k_aok_a[1].um_c_274());
                        if (u_i_bR >= 65 - var199) {
                            u_i_bR--;
                        }

                        if (u_i_bR < 65 - var199) {
                            u_i_bR = 145;
                        }
                    } else {
                        u_i_bR = 65;
                    }

                    um_e_321(0, 62, DeviceConfig.screenWidth, 80);
                    sprite13 = k_aok_a[1];
                    int var200 = u_i_bR;
                    var0 = KIfc_j.k_i_a;
                    short[] shorts11 = shorts10;
                    String text18 = text17;
                    Graphics graphics37 = GameEngine.graphics;
                    sprite13.um_a_167(graphics37, text18, shorts11, var0, var200, 0, -1, 17, -1);
                    byte var204 = -1;
                    switch (var187) {
                        case 113:
                            var204 = 2;
                        case 114:
                        case 116:
                        case 118:
                        case 120:
                        case 122:
                        case 124:
                        case 126:
                        default:
                            break;
                        case 115:
                            var204 = 3;
                            break;
                        case 117:
                            var204 = 6;
                            break;
                        case 119:
                            var204 = 7;
                            break;
                        case 121:
                            var204 = 1;
                            break;
                        case 123:
                            var204 = 0;
                            break;
                        case 125:
                            var204 = 4;
                            break;
                        case 127:
                            var204 = 5;
                    }

                    um_e_321(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                    if (var204 >= 0) {
                        sprite13 = menuSprites[25];
                        byte var205 = var204;
                        Graphics graphics38 = GameEngine.graphics;
                        sprite13.um_a_163(graphics38, var205, 190, 170, 0, 0, 0);
                    }

                    k_aok_a[1].um_a_70(3);
                    numberBuffer.delete(0, numberBuffer.length());
                    numberBuffer.append("< ");
                    numberBuffer.append(u_i_bn + 1);
                    numberBuffer.append("/");
                    numberBuffer.append(21);
                    numberBuffer.append(" >");
                    sprite13 = k_aok_a[1];
                    graphics35 = GameEngine.graphics;
                    String text19 = numberBuffer.toString();
                    int var208 = KIfc_j.k_i_b;
                    String text20 = text19;
                    Graphics g9 = graphics35;
                    sprite13.um_a_166(g9, text20, var208, 210, 17, true);
                }
                break;
            case 32:
                stateAbout(var0);
                break;
            case 33:
                if ((var0 = var0) == 0) {
                    boolean var211 = false;
                    um_g_338(0, -1);
                    if (!u_z_G && selectedEventCategory != 6) {
                        um_a_125(1, u_ai_V);
                        um_l_376(6);
                    } else {
                        um_a_125(1, u_ai_X);
                        um_l_376(5);
                    }

                    um_m_383(u_i_bT);
                    u_i_bU = getStackedState(stateStackDepth - 1);
                    um_c_283(1, 2);
                    k_z_Z = true;
                    if (DeviceConfig.stopSoundsOnPause || !GameEngine.hasJustResumed) {
                        u_z_s = isSoundPlaying(0);
                        int var212 = km_a_85();
                        if (u_z_s && var212 >= 8) {
                            u_z_s = false;
                        }

                        showOnDisplay();
                    }

                    u_z_z = false;
                    u_i_bC = 4;
                    u_i_bD = 6;
                }

                if (var0 == 3) {
                    if (u_i_aZ == 42 && !isRaceFinished) {
                        um_b_256(0, k_i_ex, false);
                        k_z_Y = false;
                    }

                    k_z_Z = true;
                    u_i_bT = u_i_bn;
                    u_i_bC = 3;
                    u_i_bD = 5;
                }

                if (var0 == 1) {
                    if (isSoundPlaying(0) && km_g_603(u_i_d)) {
                        km_y_740(0);
                    }

                    if (um_m_381()) {
                        k_z_Z = true;
                        break;
                    }

                    um_ab_218();
                    um_aq_233();
                    if (um_a_80(1, 7, 7)) {
                        if (u_i_bn == 0) {
                            um_l_373();
                        } else if (u_ai_W[u_i_bn] != -1) {
                            if (!u_z_G && selectedEventCategory != 6) {
                                um_g_335(u_ai_W[u_i_bn]);
                            } else {
                                um_g_335(u_ai_Y[u_i_bn]);
                            }
                        }

                        u_i_bT = u_i_bn;
                    }
                }

                if (var0 == 2) {
                    switch (u_i_bU) {
                        case 41:
                            um_ad_220();
                            break;
                        case 42:
                        case 43:
                            um_q_402();
                    }

                    km_d_557(u_i_bn, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    k_z_Z = false;
                }
                break;
            case 34:
                km_Y_82(var0);
                break;
            case 35:
                stateInGameHelp(var0);
                break;
            case 36:
                um_z_436(var0);
                break;
            case 37:
                km_ai_371(var0);
                break;
            case 38:
                um_A_3(var0);
                break;
            case 39:
                km_ab_357(var0);
                break;
            case 40:
                um_C_9(var0);
                break;
            case 41:
                um_D_12(var0);
                break;
            case 42:
                um_E_15(var0);
                break;
            case 43:
                um_G_21(var0);
                break;
            case 45:
                if ((var0 = var0) == 0) {
                    um_n_389(2);
                    um_o_395(0);
                    byte var213 = 26;
                    um_g_338(26, -1);
                    um_a_125(2, u_ai_E);
                    um_c_283(1, 2);
                    u_z_z = false;
                    k_z_Z = true;
                }

                if (var0 == 4) {
                    um_o_395(0);
                }

                if (var0 == 5) {
                    um_o_395(0);
                }

                if (var0 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_395(0);
                        u_z_o = false;
                    }

                    if (um_b_247(7, 7)) {
                        um_l_373();
                        um_N_40(3);
                        saveGameData();
                        if (u_i_bq == 0) {
                            pushOrRewindToState(17);
                        } else {
                            um_R_47();
                            um_a_76(2, 41);
                            um_g_335(4);
                        }
                    }
                }

                boolean var214;
                if (var0 == 2 && (var214 = k_z_Z | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite14 = menuSprites[4];
                    Graphics graphics39 = GameEngine.graphics;
                    sprite14.um_a_163(graphics39, 0, 0, 0, 0, 0, 0);
                    sprite14 = menuSprites[4];
                    Graphics graphics40 = GameEngine.graphics;
                    sprite14.um_a_163(graphics40, 1, 0, 0, 0, 0, 0);
                    sprite14 = menuSprites[7];
                    int var218 = screenBottom - 32;
                    int screenCenterX6 = screenCenterX;
                    graphics40 = GameEngine.graphics;
                    sprite14.um_a_163(graphics40, 0, screenCenterX6, var218, 0, 0, 0);
                    km_d_557(u_i_bq, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                }
                break;
            case 46:
                um_I_27(var0);
        }

        k_i_et++;
    }

    public final void um_a_62() {
        if (!u_z_p) {
            u_z_p = true;

            try {
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (isSoundPlaying(0)) {
                    u_i_bc = km_a_85();
                } else {
                    u_i_bc = -1;
                }

                um_f_326(5);
                showOnDisplay();
                SoundManager.postRelease(0);
            } catch (Exception e) {
            }

            super.um_a_62();
        }
    }

    public final void um_b_238() {
        if (u_z_p) {
            try {
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (gameState != 42 && km_g_603(u_i_bc)) {
                    boolean var0 = false;
                    int var1 = u_i_bc;
                    boolean var2 = false;
                    um_a_108(0, var1, var0, 0);
                }

                um_f_326(4);
            } catch (Exception e) {
            }

            u_z_p = false;
            super.um_b_238();
        }
    }

    private static void um_g_335(int var0) {
        if (stateStackDepth < 32) {
            um_e_316(var0);
            u_ai_t[stateStackDepth++] = var0;
        }
    }

    private static void um_l_373() {
        if (stateStackDepth > 0) {
            um_e_316(u_ai_t[--stateStackDepth - 1]);
        }
    }

    private static void pushOrRewindToState(int var0) {
        int stateStackDepth2 = stateStackDepth;
        boolean var2 = false;

        for (int var3 = stateStackDepth2; var3 > 1; var3--) {
            if (var0 == u_ai_t[var3 - 2]) {
                var2 = true;
                stateStackDepth = var3;
                break;
            }
        }

        if (var2) {
            um_l_373();
        } else {
            um_g_335(var0);
        }
    }

    static int getStackedState(int var0) {
        return var0 <= 32 && var0 > 0 ? u_ai_t[var0 - 1] : 0;
    }

    private static void um_a_76(int var0, int var1) {
        u_i_bj = var0;
        u_i_bk = var1;
    }

    private static int getLoadStepCount(int var0) {
        if ((var0 & 2) != 0) {
            return 40;
        } else if ((var0 & 4) != 0) {
            return 18;
        } else {
            return (var0 & 8) != 0 ? 40 : 0;
        }
    }

    private static AnimatedSprite loadSpriteImpl(int var0, int var1, int var2, boolean var3, boolean var4) {
        var4 = var4;
        var3 = var3;
        short var5 = 255;
        var1 = var1;
        var0 = var0;
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).um_a_193(GameEngine.um_a_72(var0), 0);

        for (int var7 = 0; var1 >> var7 != 0; var7++) {
            if ((var1 >> var7 & 1) != 0) {
                if (var5 != 255) {
                    int[] ints = sprite.palettes[var7];

                    for (int var9 = 0; var9 < ints.length; var9++) {
                        if (ints[var9] != 16253176) {
                            ints[var9] &= 16777215;
                            ints[var9] |= var5 << 24;
                        }
                    }
                }

                if (var3) {
                    sprite.um_a_83(var7, 0, -1, -1);
                }
            }
        }

        if (var1 == 0 && var3) {
            sprite.um_a_83(0, 0, -1, -1);
        }

        if (var3 && var4) {
            sprite.um_b_238();
        }

        return sprite;
    }

    private static void initSoundSystem() {
        try {
            GameEngine.loadMimeTypeTable("/0");
            SoundManager.um_b_243(23);
            SoundManager.um_e_316(100);
        } catch (Exception e) {
        }
    }

    private static void markSpriteForRaceEx(int var0, boolean var1, boolean var2) {
        k_az_c[var0 << 2] = true;
        k_az_c[(var0 << 2) + 1] = var1;
        k_az_c[(var0 << 2) + 2] = var2;
    }

    private static void requireMenuSprite(int var0) {
        if (var0 >= 0) {
            k_az_a[var0] = true;
        }
    }

    private static void requireMenuSpriteWith(int var0, int var1, boolean var2, boolean var3) {
        if (var0 >= 0) {
            if (var0 == 60) {
                var2 = true;
                var3 = true;
            }

            var1 = (var1 = 1 | (var2 ? 65536 : 0)) | (var3 ? 131072 : 0);
            k_az_a[var0] = true;
            k_ai_aT[var0] = var1;
        }
    }

    private static AnimatedSprite loadSpriteSimple(int var0, boolean var1, int var2, int var3) {
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).um_a_193(GameEngine.um_a_72(var0), 0);
        if (var1) {
            for (int var5 = 0; var5 < sprite.paletteCount; var5++) {
                sprite.um_a_83(var5, 0, -1, -1);
            }

            sprite.um_b_238();
        }

        return sprite;
    }

    private static void um_a_119(int var0, boolean var1) {
        menuSprites[var0] = loadSpriteSimple(var0, var1, 0, -1);
    }

    private static void prepareMenuSprite(int var0) {
        menuSprites[var0].um_a_83(0, 0, -1, -1);
        menuSprites[var0].um_b_238();
    }

    private static void um_b_246(int var0, int var1) {
        AnimatedSprite sprite;
        (sprite = menuSprites[var0]).um_a_79(0, var1, -1);
        menuSprites[var0].um_b_238();
    }

    private static void unloadMenuSprite(int var0) {
        if (var0 >= 0) {
            if (menuSprites[var0] != null) {
                menuSprites[var0].um_a_62();
            }

            menuSprites[var0] = null;
        }
    }

    private static void um_c_283(int var0, int var1) {
        u_i_bm = var0;
        u_i_bl = var1;
    }

    private static String getSoftKeyLabel(int var0) {
        return var0 < 4 && var0 > -1 ? u_astr_a[var0] : null;
    }

    private static boolean km_j_635() {
        return selectedEventCategory == 6 && gameState == 42;
    }

    private static void um_l_376(int var0) {
        if (u_as_c == null) {
            u_as_c = new short[32];
        } else {
            for (int var1 = 0; var1 < 32; var1++) {
                u_as_c[var1] = 0;
            }
        }

        u_i_bF = var0;
        u_i_bn = 0;
        u_i_bo = var0;
        u_z_B = false;
        um_z_434();
    }

    private static void um_m_383(int var0) {
        if (var0 >= u_i_bo && u_i_bo != 0) {
            var0 %= u_i_bo;
        }

        u_i_bn = var0;
        um_z_434();
    }

    private static boolean um_a_80(int var0, int var1, int var2) {
        return um_a_104(1, var1, var2, false, false);
    }

    private static boolean handleMenuInputWithFlag(int var0, int var1, int var2, boolean var3) {
        return um_a_104(var0, var1, var2, var3, false);
    }

    private static boolean um_a_105(int var0, int var1, int var2, boolean var3, boolean var4, boolean var5) {
        return um_a_104(1, 7, var2, false, var4);
    }

    private static boolean um_a_104(int var0, int var1, int var2, boolean var3, boolean param4) { int var4 = param4 ? 1 : 0;
        int[][] ints = null;
        switch (gameState) {
            case 6:
                int var6 = u_i_bo;
                if (!InGamePromotion.um_a_63() && gameState == 6) {
                    var6--;
                }

                ints = km_a_111(u_i_bo, 5, 8 + (KIfc_y.k_i_d - var6 * 28) / 2);
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 16:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 33:
            default:
                ints = km_a_111(u_i_bo, 5, 8 + (KIfc_y.k_i_d - 168) / 2);
                break;
            case 15:
                ints = km_a_111(u_i_bo, 5, 8 + (KIfc_y.k_i_d - 28 * u_i_bo) / 2);
                break;
            case 17:
                ints = km_a_111(u_i_bo, 5, 8 + (KIfc_y.k_i_d - 28 * u_i_bo) / 2);
                break;
            case 18:
                k_z_S = false;
                k_z_T = false;
                break;
            case 30:
                ints = km_a_111(
                    u_i_bo,
                    (DeviceConfig.screenWidth >> 1) - (menuSprites[62].um_f_325(3) >> 1),
                    (DeviceConfig.screenHeight - menuSprites[62].um_g_334(3) * u_i_bo >> 1) - 10
                );
                break;
            case 31:
                um_o_396(u_i_bo);
                k_aai_m = null;
                break;
            case 32:
                ints = null;
                k_z_S = false;
                k_z_T = false;
                break;
            case 34:
                ints = km_a_289(new int[u_i_bo]);
        }

        if (ints != null) {
            k_z_S = false;
            k_z_T = false;
            if (gameState != 33 && gameState != 14 && gameState != 12 && gameState != 16) {
                for (int var7 = 0; var7 < ints.length; var7++) {
                    if (um_b_273(ints[var7])) {
                        u_z_z = true;
                        if (var7 == 0 || var7 == ints.length - 1) {
                            switch (gameState) {
                                case 6:
                                case 15:
                                case 17:
                                    km_b_457(ints[var7]);
                            }
                        }

                        u_i_bn = var7;
                        k_z_Z = true;
                        k_z_S = true;
                    }

                    if (um_a_203(ints[var7])) {
                        u_z_z = true;
                        u_i_bn = var7;
                        k_z_Z = true;
                        k_z_T = true;
                    }
                }
            }
        }

        var4 = GameEngine.getJustReleasedKey();
        if (var3) {
            switch (var4) {
                case 1:
                case 8:
                    var4 = 3;
                    break;
                case 2:
                case 14:
                    var4 = 4;
                    break;
                case 3:
                case 10:
                    var4 = 1;
                    break;
                case 4:
                case 12:
                    var4 = 2;
                case 5:
                case 6:
                case 7:
                case 9:
                case 11:
                case 13:
            }
        }

        var3 = GameEngine.isKeyHeld(18) || GameEngine.isKeyHeld(5) || GameEngine.isKeyHeld(11) || um_r_407();
        boolean var8 = k_z_S;
        if ((var1 & 1) != 0) {
            if (var3 || var4 != 1 && var4 != 8) {
                if (var3 || var4 != 2 && var4 != 14) {
                    if (var3 || var4 != 3 && var4 != 10 && !k_z_T) {
                        if (!var3 && (var4 == 4 || var4 == 12 || k_z_T) && var0 > 1) {
                            u_as_c[u_i_bn] = (short)((u_as_c[u_i_bn] + 1) % var0);
                            var8 = true;
                        }
                    } else if (var0 > 1) {
                        u_as_c[u_i_bn] = (short)((u_as_c[u_i_bn] - 1 + var0) % var0);
                        var8 = true;
                    }
                } else {
                    if (!um_h_345(1)) {
                        u_i_bn = (u_i_bn + 1) % u_i_bo;
                    }

                    var8 = true;
                }
            } else {
                if (!um_h_345(0)) {
                    u_i_bn = (u_i_bn - 1 + u_i_bo) % u_i_bo;
                }

                var8 = true;
            }

            if (var8) {
                k_z_Z = true;
                if (gameState != 6 && gameState != 33 && gameState != 17 && gameState != 15) {
                    u_i_bz = DeviceConfig.screenWidth;
                    u_i_bH = 0;
                }

                u_i_bR = 145;
            }
        }

        if ((var1 & 2) == 0 || var4 != 18 && var4 != 5 && var4 != 11 && !k_z_T && !um_r_407()) {
            if ((var1 & 4) != 0 && var4 == 19 || um_u_419()) {
                um_l_373();
                u_i_bH = 0;
            }

            return false;
        } else {
            if ((var2 & 2) != 0 && gameState != 30 && gameState != 34 && (!u_z_s || gameState != 33 || u_i_bn != 0)) {
                um_a_108(0, 20, false, 0);
            }

            u_i_bH = 0;
            return true;
        }
    }

    private static void um_n_389(int var0) {
        u_i_bq = 0;
        u_i_br = var0;
    }

    private static void um_a_125(int var0, int[] ints) {
        k_i_ba = var0;
        k_ai_R = ints;
    }

    private static void um_o_395(int var0) {
        u_i_bq = 0;
        k_z_Z = true;
    }

    private static boolean um_b_247(int var0, int var1) {
        boolean var2 = false;
        var1 = var1;
        var0 = var0;
        int[][] ints;
        if ((ints = km_a_289(k_ai_R)) != null) {
            k_z_Q = false;
            k_z_R = false;

            for (int var4 = 0; var4 < k_ai_R.length; var4++) {
                if (um_b_273(ints[var4])) {
                    u_z_z = true;
                    u_i_bq = var4;
                    k_z_Z = true;
                    k_z_Q = true;
                }

                if (um_a_203(ints[var4])) {
                    u_z_z = true;
                    u_i_bq = var4;
                    k_z_Z = true;
                    k_z_R = true;
                }
            }
        }

        int justReleasedKey = GameEngine.getJustReleasedKey();
        boolean keyHeld = GameEngine.isKeyHeld(18) || GameEngine.isKeyHeld(5) || GameEngine.isKeyHeld(11) || um_r_407();
        boolean var7 = k_z_Q;
        if ((var0 & 1) != 0) {
            if (keyHeld || justReleasedKey != 1 && justReleasedKey != 8) {
                if (!keyHeld && (justReleasedKey == 2 || justReleasedKey == 14) && u_i_br > 1) {
                    u_i_bq = (u_i_bq + 1) % u_i_br;
                    var7 = true;
                }
            } else if (u_i_br > 1) {
                u_i_bq = (u_i_bq - 1 + u_i_br) % u_i_br;
                var7 = true;
            }

            if (var7) {
                k_z_Z = true;
            }
        }

        if ((var0 & 2) == 0 || justReleasedKey != 18 && justReleasedKey != 5 && justReleasedKey != 11 && !k_z_R && !um_r_407()) {
            if ((var0 & 4) != 0 && justReleasedKey == 19 || um_u_419()) {
                um_l_373();
            }

            return false;
        } else {
            if ((var1 & 2) != 0) {
                if (gameState != 30 && gameState != 34) {
                    um_a_108(0, 20, false, 0);
                }

                Thread.yield();
            }

            return true;
        }
    }

    private static void um_n_386() throws Exception {
        if (u_ai_v != null) {
            byte[] bytes;
            (bytes = new byte[(u_ai_v.length << 2) + (u_ai_w.length << 2) + 1])[0] = (byte)(u_ai_v.length + u_ai_w.length);

            for (int var1 = 0; var1 < u_ai_v.length; var1++) {
                writeIntLE(bytes, 1 + (var1 << 2), u_ai_v[var1]);
            }

            for (int var2 = 0; var2 < u_ai_w.length; var2++) {
                writeIntLE(bytes, 1 + (var2 << 2) + (u_ai_v.length << 2), u_ai_w[var2]);
            }

            GameEngine.saveRms("Sonic_Racing_Mode_Record", bytes);
        }
    }

    private static void um_o_392() throws Exception {
        if (u_ai_u != null) {
            byte[] bytes;
            (bytes = new byte[(u_ai_u.length << 2) + 1])[0] = (byte)u_ai_u.length;

            for (int var1 = 0; var1 < u_ai_u.length; var1++) {
                writeIntLE(bytes, 1 + (var1 << 2), u_ai_u[var1]);
            }

            GameEngine.saveRms("Sonic_Racing_Time_Attack", bytes);
        }
    }

    private static void saveGameData() throws Exception {
        byte[] bytes;
        (bytes = new byte[SaveRecordLayout.RECORD_SIZE])[0] = (byte)SaveRecordLayout.RECORD_SIZE;
        bytes[1] = (byte)u_i_bs;
        writeIntLE(bytes, 2, unlockedDriverFlags);
        writeIntLE(bytes, 6, unlockedTrackFlags);
        writeIntLE(bytes, 10, unlockedClassFlags);
        bytes[14] = (byte)k_i_cj;
        bytes[15] = (byte)k_i_ck;
        writeIntLE(bytes, 16, completedCupFlags);
        bytes[17] = (byte)(u_z_ar ? 1 : 0);
        writeIntLE(bytes, 19, unlockedCupFlags);

        for (int var1 = 0; var1 < 6; var1++) {
            writeIntLE(bytes, 23 + (var1 << 2), unusedSavedInts[var1]);
        }

        for (int var2 = 0; var2 < cupMedalFlags.length; var2++) {
            writeIntLE(bytes, 47 + (var2 << 2), cupMedalFlags[var2]);
        }

        writeIntLE(bytes, SaveRecordLayout.NEW_CUP_FLAGS_OFFSET, newCupFlags);
        bytes[SaveRecordLayout.VIBRATION_FLAG_OFFSET] = (byte)(isVibrationEnabled ? 1 : 0);
        GameEngine.saveRms("Sonic_Racing", bytes);
    }

    private static void writeIntLE(byte[] bytes, int var1, int var2) {
        for (int var3 = 0; var3 < 4; var3++) {
            bytes[var1 + var3] = (byte)var2;
            var2 >>= 8;
        }
    }

    private static int readIntLE(byte[] bytes, int var1) {
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            var2 += (bytes[var1 + var3] & 255) << var3 * 8;
        }

        return var2;
    }

    private static boolean isSoundPlaying(int var0) {
        if (u_z_r) {
            try {
                if (k_z_A) {
                    return SoundManager.um_a_71(0);
                }

                return SimpleAudioPlayer.isPlaying();
            } catch (Exception e) {
            }
        }

        return false;
    }

    private static boolean km_g_603(int var0) {
        return var0 == -1 ? false : var0 <= 7;
    }

    private static int um_y_432(int var0) {
        if (u_z_t && var0 == 11) {
            return 12;
        }

        byte var1;
        switch (var0) {
            case 11:
                var1 = 1;
                break;
            case 12:
            case 18:
            default:
                var1 = 0;
                break;
            case 13:
                var1 = 8;
                break;
            case 14:
                var1 = 6;
                break;
            case 15:
                var1 = 9;
                break;
            case 16:
                var1 = 10;
                break;
            case 17:
                var1 = 4;
                break;
            case 19:
                var1 = 7;
                break;
            case 20:
                var1 = 5;
                break;
            case 21:
                var1 = 2;
                break;
            case 22:
                var1 = 3;
        }

        return var1;
    }

    private static void um_b_256(int var0, int var1, boolean var2) {
        um_a_108(0, var1, var2, 0);
    }

    static void um_a_108(int var0, int var1, boolean param2, int var3) { int var2 = param2 ? 1 : 0;
        if (u_z_r) {
            if (var1 < 0) {
                return;
            }

            try {
                if (!k_az_b[var1]) {
                    return;
                }

                if (k_z_A) {
                    if ((var2 = SoundManager.um_a_71(var0) ? 0 : 1) != 0) {
                        u_d_b = u_d_b + (System.currentTimeMillis() - u_d_c);
                        u_d_c = System.currentTimeMillis();
                        var2 = ((u_d_b < u_d_a) ? 1 : 0);
                    }

                    if ((var2 != 0) && !km_g_603(var1)) {
                        if (km_g_603(u_i_d)) {
                            return;
                        }

                        if (um_y_432(var1) < um_y_432(SoundManager.getChannelSoundId(var0))) {
                            return;
                        }

                        if (um_y_432(var1) < um_y_432(u_i_d)) {
                            return;
                        }
                    }

                    if (var1 > 7) {
                        var3 = 7;
                    }

                    var2 = var1;
                    if (var1 < 0) {
                        u_d_a = 0.0;
                        u_d_b = 0.0;
                    } else if (var2 < u_ai_x.length) {
                        u_d_a = u_ai_x[var2];
                        u_d_b = 0.0;
                        u_d_c = System.currentTimeMillis();
                    }

                    if (var1 == 4) {
                        SoundManager.um_a_87(var0, var1, 3, 100, var3);
                    } else {
                        SoundManager.um_a_87(var0, var1, 1, 100, var3);
                    }

                    u_i_d = var1;
                } else {
                    if (k_oab_a == null) {
                        return;
                    }

                    if (SimpleAudioPlayer.isPlaying() && !km_g_603(var1)) {
                        if (km_g_603(u_i_d)) {
                            return;
                        }

                        if (um_y_432(var1) < um_y_432(SoundManager.getChannelSoundId(var0))) {
                            return;
                        }
                    }

                    k_oab_a.km_a_146(var1, var2, true);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            if (u_z_t && var1 == 11) {
                u_z_t = false;
            }
        }
    }

    private static void km_y_740(int var0) {
        try {
            if (!k_z_A) {
                if (k_oab_a != null) {
                    k_oab_a.queueStop();
                }

                return;
            }

            u_i_d = -1;
            SoundManager.um_d_300(0);
        } catch (Exception e) {
        }
    }

    static void showOnDisplay() {
        km_a_85();
        if (k_z_A) {
            if (km_a_85() != 20) {
                km_y_740(0);
                return;
            }
        } else if (k_oab_a != null) {
            k_oab_a.queueStop();
        }
    }

    static int km_a_85() {
        if (u_z_r) {
            if (k_z_A) {
                return u_i_d;
            }

            if (k_oab_a == null) {
                k_oab_a = new SimpleAudioPlayer(23, false);
            }

            return k_oab_a.currentSoundId;
        } else {
            return -1;
        }
    }

    private static void um_q_402() {
        um_a_186(false);
        if (!isRaceFinished) {
            int var0;
            int var1 = (var0 = menuSprites[63].um_f_325(1)) >> 2;
            int var2 = DeviceConfig.screenWidth - var0 - var1;
            int var3 = menuSprites[63].um_g_334(1);
            int var4 = (DeviceConfig.screenHeight >> 1) - var3 / 2;
            if (km_b_408()) {
                AnimatedSprite sprite = menuSprites[63];
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_163(graphics, 1, var1, var4, 0, 0, 0);
            } else {
                AnimatedSprite sprite2 = menuSprites[63];
                Graphics graphics2 = GameEngine.graphics;
                sprite2.um_a_163(graphics2, 0, var1, var4, 0, 0, 0);
            }

            if (km_e_570()) {
                AnimatedSprite sprite3 = menuSprites[63];
                Graphics graphics3 = GameEngine.graphics;
                sprite3.um_a_163(graphics3, 3, var2, var4, 0, 0, 0);
            } else {
                AnimatedSprite sprite4 = menuSprites[63];
                Graphics graphics4 = GameEngine.graphics;
                sprite4.um_a_163(graphics4, 2, var2, var4, 0, 0, 0);
            }

            var0 = menuSprites[63].um_g_334(4);
            var1 = DeviceConfig.screenHeight - var0 - 10;
            if (selectedEventCategory == 6) {
                var1 = DeviceConfig.screenHeight - var0 - menuSprites[62].um_g_334(3);
            }

            if (um_a_63()) {
                AnimatedSprite sprite5 = menuSprites[63];
                var2 = var1;
                Graphics graphics5 = GameEngine.graphics;
                sprite5.um_a_163(graphics5, 5, 15, var2, 0, 0, 0);
            } else {
                AnimatedSprite sprite6 = menuSprites[63];
                var2 = var1;
                Graphics graphics6 = GameEngine.graphics;
                sprite6.um_a_163(graphics6, 4, 15, var2, 0, 0, 0);
            }
        }

        drawWeatherType1();
        if (!isRaceFinished) {
            um_ag_223();
            if (selectedEventCategory == 6) {
                km_aH_327();
            }
        }

        if (isRaceFinished) {
            if (k_z_D && um_i_351()) {
                k_aok_a[1].um_a_70(0);
                AnimatedSprite sprite7 = k_aok_a[1];
                Graphics graphics7 = GameEngine.graphics;
                String text = GameEngine.um_b_241(50);
                int var20 = DeviceConfig.screenWidth >> 1;
                int var21 = DeviceConfig.screenHeight - 14;
                int var22 = var20;
                String text2 = text;
                Graphics g = graphics7;
                sprite7.um_a_166(g, text2, var22, var21, 3, true);
            }

            byte var25 = 0;
            switch (raceEventType[var25]) {
                case 0:
                case 5:
                    k_ow_a.um_a_62();
                    if (k_z_D) {
                        AnimatedSprite sprite8 = menuSprites[14];
                        int var27 = RaceHudLayout.LOSE_PICTURE_Y;
                        int var28 = RaceHudLayout.LOSE_PICTURE_X;
                        int racePosition = playerRacer.racePosition;
                        Graphics graphics8 = GameEngine.graphics;
                        sprite8.um_a_163(graphics8, racePosition, var28, var27, 0, 0, 0);
                    }
                    break;
                case 1:
                case 2:
                case 3:
                case 4:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                    if (k_z_C) {
                        if (u_z_an) {
                            k_ow_a.um_a_62();
                            if (k_z_D) {
                                AnimatedSprite sprite9 = menuSprites[14];
                                int var32 = 14 + playerRacer.racePosition;
                                int var33 = RaceHudLayout.LOSE_PICTURE_Y;
                                int var34 = RaceHudLayout.LOSE_PICTURE_X;
                                int var35 = var32;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite9.um_a_163(graphics9, var35, var34, var33, 0, 0, 0);
                            }
                        } else {
                            k_ow_a.um_a_62();
                            AnimatedSprite sprite10 = menuSprites[14];
                            int var38 = RaceHudLayout.LOSE_PICTURE_Y;
                            int var39 = RaceHudLayout.LOSE_PICTURE_X;
                            Graphics graphics10 = GameEngine.graphics;
                            sprite10.um_a_163(graphics10, 13, var39, var38, 0, 0, 0);
                        }
                    }
            }
        }

        km_H_29();
    }

    private static void um_r_406() {
        RaceEntity.isItemBoxEffectActive = false;
        RaceEntity.isRingEffectActive = false;
        RaceEntity.isCrashEffectActive = false;
        resetSegmentMarks();
        dynamicRoadObjects = null;
        RaceEffects.initEffectPool();
        RaceEntity.deactivateAllProjectiles();
        k_i_cs = 0;
        byte var0 = 0;
        int[][] ints = eventParams[raceTrackIndex[var0]];
        var0 = 0;
        lapCount = ints[raceVariantIndex[var0]][5];
        var0 = 0;
        if (raceEventType[var0] == 0 && !u_z_G) {
            lapCount = u_as_a[13] + 1;
        }

        k_ai_aV = new int[racers.length];
        u_ai_bc = new int[lapCount];
        u_i_fs = 0;
        u_i_ft = 0;
        u_z_ao = true;
        var0 = 0;
        u_i_fu = milliToFixed(trackInfoE[raceTrackIndex[var0]][0] * 10);
        isRaceLoaded = true;
        u_z_ap = false;
        isRaceFinished = false;
        isStopAndGoPenaltyActive = false;
        var0 = 0;
        switch (raceEventType[var0]) {
            case 0:
            case 2:
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                ringLimit = ints[raceVariantIndex[var0]][1];
                break;
            case 1:
            case 12:
                timeAttackTime = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                timeAttackZoneStart = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                timeAttackZoneEnd = ints[raceVariantIndex[var0]][7];
                if (timeAttackZoneStart == -1) {
                    timeAttackZoneStart = segmentCount - 1;
                }

                if (timeAttackZoneEnd == -1) {
                    timeAttackZoneEnd = segmentCount;
                }

                timeAttackZoneEnd = timeAttackZoneEnd + timeAttackZoneStart + 1;
                timeAttackMedalTimes = new int[3];

                for (int var2 = 0; var2 < timeAttackMedalTimes.length; var2++) {
                    timeAttackMedalTimes[var2] = u_ai_u[u_as_a[12] * 3 + var2];
                }

                if (timeAttackMedalTimes[0] == 0) {
                    hasNoRecordYet = true;
                } else {
                    hasNoRecordYet = false;
                    u_i_cb = timeAttackMedalTimes[0];
                }
                break;
            case 3:
                driftScore = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                driftZoneStart = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                driftZoneEnd = ints[raceVariantIndex[var0]][7];
                if (driftZoneStart == -1) {
                    driftZoneStart = segmentCount - 1;
                }

                if (driftZoneEnd == -1) {
                    driftZoneEnd = segmentCount;
                }

                driftZoneEnd = driftZoneEnd + driftZoneStart + 1;
                driftMedalScores = new int[3];

                for (int var3 = 0; var3 < driftMedalScores.length; var3++) {
                    var0 = 0;
                    int[][] ints2 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    driftMedalScores[var3] = ints2[raceVariantIndex[var0]][var3 + 1];
                }
                break;
            case 4:
                um_k_371(0, milliToFixed(GameEngine.randomRange(8, 12) * 1000));
                isStopAndGoPenaltyActive = false;
                stopAndGoViolationCount = 0;
                stopAndGoTime = 0;
                if ((stopAndGoBestScore = u_ai_v[u_as_a[12]]) == 0) {
                    hasNoRecordYet = true;
                } else {
                    u_i_cb = stopAndGoBestScore;
                    hasNoRecordYet = false;
                }
                break;
            case 5:
                lastButNotLeastScore = 0;
                lastButNotLeastTickMs = System.currentTimeMillis();
                if ((lastButNotLeastBestScore = u_ai_w[u_as_a[12]]) == 0) {
                    hasNoRecordYet = true;
                } else {
                    hasNoRecordYet = false;
                }
            case 6:
            default:
                break;
            case 7:
                k_i_bi = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var5 = k_i_bg = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints3 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                k_i_bh = var5 + ints3[raceVariantIndex[var0]][7];
                k_ai_T = new int[3];

                for (int var7 = 0; var7 < k_ai_T.length; var7++) {
                    var0 = 0;
                    int[][] ints4 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    k_ai_T[var7] = milliToFixed(ints4[raceVariantIndex[var0]][var7 + 1]);
                }
                break;
            case 8:
                k_i_bf = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var9 = k_i_bd = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints5 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                k_i_be = var9 + ints5[raceVariantIndex[var0]][7];
                k_ai_S = new int[3];

                for (int var11 = 0; var11 < k_ai_S.length; var11++) {
                    var0 = 0;
                    int[][] ints6 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    k_ai_S[var11] = milliToFixed(ints6[raceVariantIndex[var0]][var11 + 1]);
                }
                break;
            case 9:
                maybeEventTimerEvent9 = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var13 = eventZoneStartEvent9 = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints7 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                eventZoneEndEvent9 = var13 + ints7[raceVariantIndex[var0]][7];
                medalTimesEvent9 = new int[3];

                for (int var15 = 0; var15 < medalTimesEvent9.length; var15++) {
                    var0 = 0;
                    int[][] ints8 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    medalTimesEvent9[var15] = milliToFixed(ints8[raceVariantIndex[var0]][var15 + 1]);
                }
                break;
            case 10:
                eventTimerEvent10 = 0;
                eventPhaseTimerEvent10 = 0;
                eventCounterEvent10 = 0;
                medalTimesEvent10 = new int[3];

                for (int var17 = 0; var17 < medalTimesEvent10.length; var17++) {
                    var0 = 0;
                    int[][] ints9 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    medalTimesEvent10[var17] = milliToFixed(ints9[raceVariantIndex[var0]][var17 + 1]);
                }

                eventStateEvent10 = 0;
                break;
            case 11:
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var19 = eventZoneStartEvent11 = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints10 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                eventZoneEndEvent11 = var19 + ints10[raceVariantIndex[var0]][7];
        }

        if (racerGridOrder == null) {
            racerGridOrder = new int[racers.length];

            for (int var21 = 0; var21 < racers.length; var21++) {
                racerGridOrder[var21] = racers[var21].racerId;
            }
        } else {
            for (int var22 = 0; var22 < racers.length; var22++) {
                if (racers[var22].racerId != racerGridOrder[var22]) {
                    for (int var23 = var22 + 1; var23 < racers.length; var23++) {
                        if (racers[var23].racerId == racerGridOrder[var22]) {
                            RaceEntity racer = racers[var22];
                            racers[var22] = racers[var23];
                            racers[var23] = racer;
                            break;
                        }
                    }
                }
            }
        }

        RaceEffects.resetEventTimer();
        RaceEntity.placeRacersOnStartGrid();
        k_i_ev = 0;
        k_i_ew = -1;
        k_j_b = -1L;
        k_i_eu = 50 + (u_as_a[18] - 1) * 25;
        int var25 = GameEngine.FIXED_ONE * k_i_eu / 100;
        RaceEntity.u_i_aq = um_b_248(RaceEntity.u_i_ak, RaceEntity.u_i_al, var25);
        RaceEntity.u_i_ar = um_b_248(RaceEntity.u_i_am, RaceEntity.u_i_an, var25);
        RaceEntity.u_i_as = um_b_248(RaceEntity.u_i_ao, RaceEntity.u_i_ap, var25);
        um_O_42(1);
        playerRacer.isActive = true;
        playerRacer.currentGear = 1;
        RaceEntity.u_i_F = 0;
        RaceEntity.u_i_B = 0;
        um_ae_221();
        cameraPitch = 0;
        backgroundYawAccum = 0;
        backgroundPitchAccum = 0;
        k_z_y = false;
        raceStartPhase = 0;
        cameraYaw = 0;
        cameraYawExtra = 0;
        cameraLateral = playerRacer.lateralPosition;
        cameraProgress = 0;
        cameraSegment = 0;
        u_i_eQ = 0;
        u_i_eS = 0;
        u_i_eT = 0;
        u_i_eL = 0;
        randomizeSpeedLines();
        RaceEntity.um_b_238();
        um_ac_219();
        k_i_et = 0;
        RaceEntity.u_i_G = 0;
        var0 = 0;
        ints = eventCollectibles[raceTrackIndex[var0]];
        var0 = 0;
        if (ints[raceVariantIndex[var0]] != null) {
            int var26 = 0;

            while (true) {
                var0 = 0;
                int[] ints11 = eventCollectibleCount[raceTrackIndex[var0]];
                var0 = 0;
                if (var26 >= ints11[raceVariantIndex[var0]]) {
                    break;
                }

                var0 = 0;
                ints = eventCollectibles[raceTrackIndex[var0]];
                var0 = 0;
                ints[raceVariantIndex[var0]][var26 * 6 + 5] = 0;
                var26++;
            }
        }

        isSharpCurveAhead = false;
        k_z_O = true;
        k_i_cE = 0;
        um_a_186(false);
        um_P_43();
        int var28 = 0;
        int var29 = 0;
        var0 = 0;
        switch (raceEventType[var0]) {
            case 0:
                var28 = 0;
                var29 = 1114159;
                var29 = 1114159 | 524288;
                break;
            case 1:
                var28 = 4;
                var29 = 1640486;
                break;
            case 2:
                var28 = 1;
                var29 = 1049126;
                break;
            case 3:
                var28 = 5;
                var29 = 1642630;
                break;
            case 4:
                var28 = 9;
                var29 = 1703968;
                break;
            case 5:
                var28 = 10;
                var29 = 1900591;
                break;
            case 6:
                var28 = 0;
                var29 = 1114159;
                var29 = 1114159 | 524288;
                break;
            case 7:
                var28 = 3;
                var29 = 1115206;
                break;
            case 8:
                var28 = 2;
                var29 = 1114438;
                break;
            case 9:
                var28 = 6;
                var29 = 73798;
                break;
            case 10:
                var28 = 7;
                var29 = 16384;
                break;
            case 11:
                var28 = 8;
                var29 = 1146886;
                break;
            case 12:
                var28 = 11;
                var29 = 65583;
        }

        var29 = var29;
        k_i_cl = var28;
        k_i_cm = var29;
        um_T_52(0);
        AnimatedSprite sprite = k_aok_a[1];
        String text = GameEngine.um_b_241(30);
        sprite.um_a_158(text, null);
        sortRacePositions();
        totalSegments = lapCount * segmentCount;
        k_i_fN = 0;
        if (k_aaas_b != null) {
            var0 = 0;
            short[][] shorts = k_aaas_b[raceTrackIndex[var0]];
            var0 = 0;
            if (shorts[raceVariantIndex[var0]] != null) {
                var0 = 0;
                shorts = k_aaas_b[raceTrackIndex[var0]];
                var0 = 0;
                label116:
                if (shorts[raceVariantIndex[var0]].length > 0) {
                    if (k_ai_ba != null) {
                        int length = k_ai_ba.length;
                        var0 = 0;
                        short[][] shorts2 = k_aaas_b[raceTrackIndex[var0]];
                        var0 = 0;
                        if (length == shorts2[raceVariantIndex[var0]].length * 3) {
                            var28 = 0;

                            while (true) {
                                if (var28 >= k_ai_ba.length) {
                                    break label116;
                                }

                                k_ai_ba[var28] = 0;
                                var28++;
                            }
                        }
                    }

                    k_ai_ba = null;
                    var0 = 0;
                    shorts = k_aaas_b[raceTrackIndex[var0]];
                    var0 = 0;
                    k_ai_ba = new int[shorts[raceVariantIndex[var0]].length * 3];
                }
            }
        }

        k_i_fO = -1;
        k_i_fQ = -1;
        k_i_fP = 0;
        k_i_fR = 0;
    }

    public static void resetSegmentMarks() {
        for (int var0 = 0; var0 < segmentCount; var0++) {
            u_ai_p[var0] = 0;
            u_ab_c[var0] = 0;
            u_ab_d[var0] = 0;
        }
    }

    private static void km_H_29() {
        if (u_z_u && areCheatsEnabled) {
            Font defaultFont = Font.getDefaultFont();
            GameEngine.graphics.setFont(defaultFont);
            int var1;
            if ((var1 = (int)(System.currentTimeMillis() - u_j_a)) <= 0) {
                var1 = 1;
            }

            int var2 = 100000 / var1;
            u_i_bt++;
            int var3;
            if ((var3 = (int)(System.currentTimeMillis() - u_j_b)) <= 0) {
                var3 = 1;
            }

            int var4 = u_i_bt * 100000 / var3;
            if (u_z_v) {
                GameEngine.graphics.setColor(0);
                int screenWidth2 = DeviceConfig.screenWidth;
                int font = GameEngine.graphics.getFont().getHeight();
                int var7 = screenWidth2;
                GameEngine.um_c_293(GameEngine.graphics, 0, 0, var7, font);
                var7 = 16777215;
                GameEngine.graphics.setColor(var7);
                GameEngine.um_a_151(
                    "Fps:" + var2 / 100 + "." + var2 % 100 + " - Avg fps:" + var4 / 100 + "." + var4 % 100 + "seg:" + playerRacer.segmentIndex, 0, 0, 20
                );
            }

            u_j_a = System.currentTimeMillis();
        }
    }

    private static void um_t_414() {
        u_z_u = !u_z_u;
    }

    private static void um_u_418() {
        int var0 = u_i_by;
        byte var1 = -1;
        u_i_bx = var0 << 1;
        u_z_w = true;
        u_i_bw = var0;
    }

    private static boolean um_i_351() {
        if (u_z_w) {
            return u_i_bx > u_i_bw;
        } else {
            return u_i_bx > 0 ? u_i_bx / u_i_bw % 2 == 0 : false;
        }
    }

    private static boolean um_g_336(int var0) {
        if ((u_i_bx -= var0) < 0) {
            if (!u_z_w) {
                u_i_bx = 0;
                return true;
            }

            u_i_bx = u_i_bx + (u_i_bw << 1);
        }

        return false;
    }

    private static void setScreenTitle(int var0) {
        u_str_b = GameEngine.um_b_241(var0);
        AnimatedSprite sprite = k_aok_a[0];
        String text = u_str_b;
        sprite.um_a_158(text, null);
    }

    private static void drawTitleBar() {
        if (u_str_c != u_str_b) {
            u_str_c = u_str_b;
        }

        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        int var0 = DeviceConfig.screenWidth >> 1;
        AnimatedSprite sprite = menuSprites[7];
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_163(graphics, 0, var0, 0, 0, 0, 0);
        k_aok_a[0].um_a_70(0);
        sprite = k_aok_a[0];
        String text = u_str_c;
        sprite.um_a_158(text, null);
        sprite = k_aok_a[0];
        int var4 = var0 + -4;
        String text2 = u_str_c;
        Graphics graphics2 = GameEngine.graphics;
        sprite.um_a_166(graphics2, text2, var4, 8, 17, true);
    }

    private static void um_a_202(int[] ints) {
        u_ai_z = ints;
        u_ai_A = new int[ints.length];

        for (int var1 = 0; var1 < u_ai_z.length; var1++) {
            AnimatedSprite sprite = k_aok_a[1];
            String text = GameEngine.um_b_241(u_ai_z[var1]);
            sprite.um_a_158(text, null);
            u_ai_A[var1] = AnimatedSprite.textWidth;
        }

        u_i_bz = DeviceConfig.screenWidth;
    }

    private static boolean um_j_359() {
        boolean var0 = false;
        switch (gameState) {
            case 6:
            case 15:
            case 17:
            case 33:
                var0 = true;
            default:
                return var0;
        }
    }

    private static void um_w_425() {
        int var0 = km_h_610();
        if (um_j_359()) {
            if (u_i_bn >= u_i_bD - 1 || u_i_bn <= 0) {
                return;
            }

            u_i_bn = u_i_bn + u_i_bB + var0;
        } else if (u_i_bn >= u_ai_z.length || u_i_bn < 0) {
            return;
        }

        k_aok_a[1].um_a_70(1);
        AnimatedSprite sprite = k_aok_a[1];
        String text = GameEngine.um_b_241(u_ai_z[u_i_bn]);
        sprite.um_a_158(text, null);
        sprite = k_aok_a[1];
        Graphics graphics = GameEngine.graphics;
        String text2 = GameEngine.um_b_241(u_ai_z[u_i_bn]);
        int var5 = u_i_bA;
        int var6 = u_i_bz;
        String text3 = text2;
        Graphics g = graphics;
        sprite.um_a_166(g, text3, var6, var5, 0, true);
        if (um_j_359()) {
            u_i_bn = u_i_bn - u_i_bB - var0;
        }
    }

    private static void um_x_428() {
        int var0 = km_h_610();
        if (um_j_359()) {
            if (u_i_bn >= u_i_bD - 1 || u_i_bn <= 0) {
                return;
            }

            u_i_bn = u_i_bn + u_i_bB + var0;
        } else if (u_i_bn >= u_ai_z.length || u_i_bn < 0) {
            return;
        }

        if (-(u_i_bz -= 4) > u_ai_A[u_i_bn]) {
            u_i_bz = DeviceConfig.screenWidth;
        }

        if (um_j_359()) {
            u_i_bn = u_i_bn - u_i_bB - var0;
        }
    }

    private static void setItemDescriptionTable(int[][] ints) {
        u_aai_c = ints;
        u_aai_d = new int[ints.length][];

        for (int var1 = 0; var1 < ints.length; var1++) {
            u_aai_d[var1] = new int[ints[var1].length];

            for (int var2 = 0; var2 < ints[var1].length; var2++) {
                AnimatedSprite sprite = k_aok_a[1];
                String text = GameEngine.um_b_241(ints[var1][var2]);
                sprite.um_a_158(text, null);
                u_aai_d[var1][var2] = AnimatedSprite.textWidth;
            }
        }

        u_i_bz = DeviceConfig.screenWidth;
    }

    private static void drawTableItemDescription(int var0, int var1) {
        GameEngine.graphics.setColor(0);
        GameEngine.graphics.fillRect(0, u_i_bA - 3, screenWidth, 3);
        k_aok_a[1].um_a_70(1);
        AnimatedSprite sprite = k_aok_a[1];
        String text = GameEngine.um_b_241(u_aai_c[0][var1]);
        sprite.um_a_158(text, null);
        sprite = k_aok_a[1];
        Graphics graphics = GameEngine.graphics;
        String text2 = GameEngine.um_b_241(u_aai_c[0][var1]);
        int var6 = u_i_bA;
        int var7 = u_i_bz;
        text = text2;
        Graphics g = graphics;
        sprite.um_a_166(g, text, var7, var6, 0, true);
    }

    private static void um_e_319(int var0, int var1) {
        if (-(u_i_bz -= 4) > u_aai_d[0][var1]) {
            u_i_bz = DeviceConfig.screenWidth;
        }
    }

    private static void um_y_431() {
        if ((u_i_bj & 8) != 0) {
            GameEngine.um_j_358();
            GameEngine.um_a_147(k_str_k, 2);
            GameEngine.closePackStream();
            if (u_z_G) {
                um_b_259(u_aai_g[u_as_a[16]][u_i_bK], true);
            } else if (u_i_bV > 0) {
                um_b_259(u_i_bV, false);
            }
        }

        GameEngine.um_a_143("/9");
        if (menuSprites[23] == null) {
            um_a_119(23, true);
        }

        menuSprites[7] = null;
        um_a_119(7, true);
        AnimatedSprite sprite;
        (sprite = menuSprites[7]).um_a_79(0, 0, -1);
        um_b_246(7, 1);
        menuSprites[4] = null;
        um_a_119(4, true);
        if ((u_i_bj & 2) != 0 || (u_i_bj & 8) != 0) {
            unloadMenuSprite(9);
            um_a_119(9, false);
            int[] ints = AnimatedSprite.um_a_126(4, (int[])menuSprites[9].um_a_66(0));
            menuSprites[9].um_a_125(1, ints);
            menuSprites[9].paletteCount++;
            int var2;
            if ((var2 = getDriverPortraitSpriteId(u_i_bP)) >= 0 && menuSprites[var2] == null) {
                um_a_119(var2, false);
            }
        }

        GameEngine.closePackStream();
        k_ai_aU = AnimatedSprite.sharedDecodeBuffer;
        if (k_aok_a[0] == null) {
            GameEngine.um_a_143("/4");
            k_aok_a[0] = loadSpriteImpl(0, 15, 255, true, true);
            short[] shorts = (short[])GameEngine.um_a_66(3);
            k_aok_a[0].um_a_214(shorts);
            GameEngine.closePackStream();
        }

        GameEngine.um_j_358();
        GameEngine.um_a_147(k_str_k, 1);
        u_str_d = GameEngine.um_b_241(0);
        u_str_e = GameEngine.um_b_241(1);
        GameEngine.closePackStream();
    }

    private static void um_z_434() {
        if (6 == gameState || 33 == gameState || 17 == gameState || 15 == gameState || 6 == gameState) {
            u_i_bE = -1;
            u_i_bB = -1;
            u_i_bn = -1;
        }
    }

    private static void km_b_438(int var0, int[] ints) {
        boolean var2 = k_z_Z | GameEngine.hasJustResumed;
        um_g_336(milliToFixed(GameEngine.k_i_fe));
        if (var2) {
            if (menuSprites[1] != null) {
                menuSprites[1].um_c_275();
                unloadMenuSprite(1);
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var5 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, screenCenterX2, var5, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            Graphics graphics2 = GameEngine.graphics;
            int var8 = screenCenterX + (menuSprites[7].um_f_325(6) >> 1) - 8;
            var5 = k_i_aX >> 1;
            screenCenterX2 = var8;
            graphics = graphics2;
            sprite.um_a_163(graphics, 6, screenCenterX2, var5, 0, 0, 0);
            if (gameState == 7) {
                return;
            }

            if (areCheatsEnabled) {
                sprite = k_aok_a[1];
                String text = "CHEAT ENABLED";
                graphics = GameEngine.graphics;
                sprite.um_a_166(graphics, text, 0, 0, 20, true);
            }

            var2 = InGamePromotion.um_a_63();
            screenCenterX2 = 0;
            if (!u_z_B) {
                u_i_bF = 1;
            }

            if (u_i_bn == 0 || u_i_bn == u_i_bD - 1) {
                u_i_bF = 1;
            }

            if (u_i_bF > 1) {
                u_i_bF--;
            }

            if (u_i_bF > 1) {
                u_i_bF--;
            }

            var5 = menuSprites[62].um_g_334(0);
            int var10 = menuSprites[62].um_f_325(0);
            int var11 = -(var5 >> 1);
            var5 += 4;
            int var12 = var11 + (DeviceConfig.screenHeight - var5 * u_i_bD >> 1);

            for (int var13 = 0; var13 < u_i_bD; var13++) {
                if (var13 == 0) {
                    if (km_q_693()) {
                        sprite = menuSprites[62];
                        var8 = var13 == u_i_bn && um_n_387() ? 9 : 10;
                        int var14 = var12 + 10;
                        int var15 = var8;
                        Graphics graphics3 = GameEngine.graphics;
                        sprite.um_a_163(graphics3, var15, 5, var14, 0, 0, 0);
                    }
                } else if (var13 == u_i_bD - 1) {
                    if (km_r_699()) {
                        sprite = menuSprites[62];
                        var8 = var13 == u_i_bn && um_n_387() ? 11 : 12;
                        int var17 = var12 + 10;
                        int var18 = var8;
                        Graphics graphics4 = GameEngine.graphics;
                        sprite.um_a_163(graphics4, var18, 5, var17, 0, 0, 0);
                    }
                } else {
                    if (u_i_bn != 0 && u_i_bn != u_i_bD - 1) {
                        u_i_bE = u_i_bn;
                    }

                    sprite = menuSprites[62];
                    var8 = var13 == u_i_bE ? 0 : 1;
                    int var20 = var12 + 10;
                    int var21 = var8;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite.um_a_163(graphics5, var21, 5, var20, 0, 0, 0);
                    k_aok_a[2].um_a_70(1);
                    if (var13 + u_i_bB == 1 && gameState == 6) {
                        if (!var2) {
                            screenCenterX2++;
                        } else {
                            k_aok_a[2].um_a_70(3);
                        }
                    }

                    if (var2 && var13 + u_i_bB == 1 && gameState == 6 && u_i_bF == 1 && u_z_ar && um_i_351()) {
                        GameEngine.graphics.drawImage(k_aimage_b[3], 223, var12 + 22, 20);
                    }

                    if (var13 == u_i_bE) {
                        k_aok_a[2].um_a_70(2 - (u_i_bG & 1));
                    }

                    GameEngine.graphics.setClip(13, 0, var10 - 16, DeviceConfig.screenHeight);
                    u_z_E = false;
                    if (var13 == u_i_bE && !u_z_B) {
                        u_z_E = true;
                    }

                    int var23 = 5 + km_a_198(GameEngine.um_b_241(ints[var13 + u_i_bB + screenCenterX2]), var10 - 16);
                    sprite = k_aok_a[2];
                    graphics2 = GameEngine.graphics;
                    String text2 = GameEngine.um_b_241(ints[var13 + u_i_bB + screenCenterX2]);
                    int var25 = var23 + (var10 >> 1);
                    int var26 = var12 + 10 + (var5 - 4 >> 1);
                    var20 = var25;
                    String text3 = text2;
                    graphics5 = graphics2;
                    sprite.um_a_166(graphics5, text3, var20, var26, 3, true);
                }

                var12 += var5;
                GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            }
        }
    }

    private static int km_a_198(String text, int var1) {
        if (!u_z_C) {
            return 0;
        }

        if (text == null) {
            return 0;
        }

        if (u_z_E && (u_str_f == null || !text.equals(u_str_f))) {
            u_z_D = true;
            u_str_f = text;
        }

        AnimatedSprite sprite = k_aok_a[2];
        String text2 = text;
        sprite.um_a_158(text2, null);
        int textWidth = AnimatedSprite.textWidth;
        if (AnimatedSprite.textWidth <= var1) {
            return 0;
        }

        var1 = textWidth - var1 >> 1;
        var1 += 8;
        if (!u_z_E) {
            return var1;
        }

        int var5 = menuSprites[62].um_f_325(0);
        if (gameState == 33) {
            var5 = menuSprites[62].um_f_325(2);
        }

        if (var5 > 16) {
            var5 -= 16;
        }

        if (u_z_D) {
            u_i_bH = textWidth;
            u_z_D = false;
        }

        if (u_i_bH < 0 || u_i_bH > textWidth + var5) {
            u_i_bH = textWidth + var5;
        }

        int var6;
        return var6 = var1 + (u_i_bH-- - textWidth);
    }

    private static int km_h_610() {
        int var0 = 0;
        if (gameState != 6) {
            return 0;
        }

        if (!InGamePromotion.um_a_63() && u_i_bB < 1 && u_i_bE + u_i_bB >= 1) {
            var0++;
        }

        return var0;
    }

    private static void km_G_28(int var0) {
        if (gameState == 6) {
            if (var0 == 0 && !InGamePromotion.um_a_63() && u_i_bB == 0) {
                u_i_bB++;
            }

            if (var0 == 1 && !InGamePromotion.um_a_63() && u_i_bB == 0) {
                u_i_bB--;
            }
        }
    }

    private static void updateTrackInfoLines() {
        if (u_astr_b == null) {
            u_astr_b = new String[2];
        }

        switch (selectedEventCategory) {
            case 1:
                formatTime(u_ai_u[u_as_c[0] * 3], true, true, false);
                u_astr_b[0] = GameEngine.um_b_241(174);
                u_astr_b[1] = numberBuffer.toString();
                return;
            case 2:
            case 3:
            default:
                byte var0 = 0;
                u_astr_b[0] = GameEngine.um_b_241(151 + raceEventType[var0]);
                u_astr_b[1] = "";
                return;
            case 4:
                formatTime(u_ai_v[u_as_c[0]], true, true, false);
                u_astr_b[0] = GameEngine.um_b_241(174);
                u_astr_b[1] = numberBuffer.toString();
                return;
            case 5:
                char var1 = GameEngine.um_b_241(176).toCharArray()[0];
                formatThousands(u_ai_w[u_as_c[0]], var1, false);
                u_astr_b[0] = GameEngine.um_b_241(175);
                u_astr_b[1] = numberBuffer.toString();
        }
    }

    private static void km_N_52(int var0) {
        if (var0 == 0) {
            u_i_bI = 0;
            u_i_bJ = 0;
            if (selectedEventCategory == 0) {
                um_l_376(2);
                um_m_383(0);
                u_as_c[0] = u_as_a[12];
                u_as_c[1] = 2;
            } else {
                um_l_376(1);
                um_m_383(0);
                u_as_c[0] = u_as_a[12];
                u_as_a[18] = 1;
            }

            setScreenTitle(31);
            um_c_283(1, 2);
            k_z_Z = true;
            um_Y_59();
            if (u_as_c[0] >= eventsByType[selectedEventCategory].length) {
                u_as_c[0] = 0;
            }

            raceTrackSlot[0] = eventsByType[selectedEventCategory][u_as_c[0]][0];
            raceTrackIndex[0] = eventsByType[selectedEventCategory][u_as_c[0]][0];
            raceVariantIndex[0] = eventsByType[selectedEventCategory][u_as_c[0]][1];
            raceThumbnailFrame[0] = 0;
            raceSecondaryImageFrame[0] = 0;
            updateTrackInfoLines();
            setItemDescriptionTable(u_aai_e);
        }

        if (var0 == 3) {
            u_as_a[12] = u_as_c[0];
            if (selectedEventCategory == 0) {
                u_as_a[13] = u_as_c[1];
            }
        }

        if (var0 == 1) {
            if (u_i_bI != 0) {
                return;
            }

            int var1 = 1;
            switch (u_i_bn) {
                case 0:
                    var1 = eventsByType[selectedEventCategory].length;
                    break;
                case 1:
                    var1 = 5;
            }

            boolean var2;
            if (!(var2 = um_l_377(u_as_c[0]))) {
                um_e_319(0, u_as_c[0]);
            }

            int var3 = var2 ? 7 : 5;
            int var4 = var2 ? 7 : 5;
            um_c_283(var2 ? 1 : -1, 2);
            if ((handleMenuInputWithFlag(var1, var3, var4, false) || um_o_396(var1)) && var2) {
                byte var5 = 0;
                raceModeNames[0] = GameEngine.um_b_241(151 + raceEventType[var5]);
                var5 = 0;
                raceModeHints[0] = GameEngine.um_b_241(177 + raceEventType[var5]);
                isTutorialRace = true;
                if (selectedEventCategory == 0) {
                    um_a_76(2, 40);
                } else {
                    um_a_76(2, 41);
                }

                um_g_335(4);
            } else {
                if (raceTrackSlot[0] > eventsByType[selectedEventCategory][u_as_c[0]][0]) {
                    u_i_bJ = -1;
                    if (raceTrackSlot[0] == eventsByType[selectedEventCategory].length - 1 && eventsByType[selectedEventCategory][u_as_c[0]][0] == 0) {
                        u_i_bJ = 1;
                    }
                } else if (raceTrackSlot[0] < eventsByType[selectedEventCategory][u_as_c[0]][0]) {
                    u_i_bJ = 1;
                    if (raceTrackSlot[0] == 0 && eventsByType[selectedEventCategory][u_as_c[0]][0] == eventsByType[selectedEventCategory].length - 1) {
                        u_i_bJ = -1;
                    }
                }

                raceTrackSlot[0] = eventsByType[selectedEventCategory][u_as_c[0]][0];
                raceTrackIndex[0] = eventsByType[selectedEventCategory][u_as_c[0]][0];
                raceVariantIndex[0] = eventsByType[selectedEventCategory][u_as_c[0]][1];
                raceThumbnailFrame[0] = (byte)um_F_17(eventsByType[selectedEventCategory][u_as_c[0]][0]);
                raceSecondaryImageFrame[0] = (byte)um_G_20(eventsByType[selectedEventCategory][u_as_c[0]][0]);
                raceEventType[0] = (byte)selectedEventCategory;
                byte var6 = 0;
                int[][] ints = eventParams[raceTrackIndex[var6]];
                var6 = 0;
                var1 = ints[raceVariantIndex[var6]][4];
                var6 = 0;
                raceTrackNames[0] = GameEngine.um_b_241(trackNameTextIds[raceTrackIndex[var6]][var1]);
                updateTrackInfoLines();
                um_g_336(milliToFixed(GameEngine.k_i_fe));
            }
        }

        if (var0 == 2) {
            if (u_i_bJ != 0) {
                if (u_i_bJ == -1) {
                    if ((u_i_bI += 32) >= screenCenterX) {
                        u_i_bI = 0;
                        u_i_bJ = 0;
                    }
                } else if (u_i_bJ == 1 && (u_i_bI -= 32) <= -screenCenterX) {
                    u_i_bI = 0;
                    u_i_bJ = 0;
                }
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var10 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, screenCenterX2, var10, 0, 0, 0);
            byte var12 = 0;
            um_g_339(raceTrackIndex[var12], KIfc_m.k_i_b + 1, KIfc_m.k_i_c + 8, 10054707);
            var12 = 0;
            um_g_339(raceTrackIndex[var12], KIfc_m.k_i_b, KIfc_m.k_i_c + 2, 0);
            var12 = 0;
            um_g_339(raceTrackIndex[var12], KIfc_m.k_i_b, KIfc_m.k_i_c, um_l_377(u_as_c[0]) ? 16711680 : 9803157);
            screenCenterX2 = menuSprites[6].um_a_65(1);
            var10 = GameEngine.k_i_fg / 2 % screenCenterX2;
            int var13 = KIfc_m.k_i_e;
            int var14 = KIfc_m.k_i_d;
            var0 = KIfc_m.k_i_f;
            sprite = menuSprites[6];
            Graphics graphics2 = GameEngine.graphics;
            int var16 = um_n_387() && k_i_di == 1 ? var10 : 0;
            int var17 = var0;
            int var18 = var16;
            Graphics g = graphics2;
            sprite.um_a_164(g, 1, var18, var13, var0, 0, 0, 0);
            sprite = menuSprites[6];
            graphics2 = GameEngine.graphics;
            screenCenterX2 = um_n_387() && k_i_di == 0 ? var10 : 0;
            graphics = graphics2;
            sprite.um_a_164(graphics, 0, screenCenterX2, var14, var17, 0, 0, 0);
            if (u_i_bo > 1) {
                int var20 = KIfc_m.k_i_e;
                var14 = KIfc_m.k_i_d;
                var0 = KIfc_m.k_i_f + 110;
                sprite = menuSprites[6];
                graphics2 = GameEngine.graphics;
                var16 = um_n_387() && k_i_di == 3 ? var10 : 0;
                var17 = var0;
                var18 = var20;
                int var21 = var16;
                Graphics g2 = graphics2;
                sprite.um_a_164(g2, 1, var21, var18, var17, 0, 0, 0);
                sprite = menuSprites[6];
                graphics2 = GameEngine.graphics;
                var16 = um_n_387() && k_i_di == 2 ? var10 : 0;
                int var23 = var0;
                var10 = var14;
                screenCenterX2 = var16;
                graphics = graphics2;
                sprite.um_a_164(graphics, 0, screenCenterX2, var10, var23, 0, 0, 0);
            }

            if (!um_l_377(u_as_c[0])) {
                drawTableItemDescription(0, u_as_c[0]);
            }

            var0 = eventsByType[selectedEventCategory].length;
            var12 = 0;
            byte var24;
            screenCenterX2 = ((var24 = raceTrackIndex[var12]) - 1 + var0) % var0;
            var10 = (var24 + 1 + var0) % var0;
            var14 = (screenCenterX2 - 1 + var0) % var0;
            var0 = (var10 + 1 + var0) % var0;
            int var25 = k_aok_a[0].um_d_295();
            GameEngine.setTranslucentFillColor(-1157627904);
            k_aok_a[2].um_a_70(3);
            k_aok_a[1].um_a_70(1);
            if (selectedEventCategory != 0) {
                if (selectedEventCategory != 1 && selectedEventCategory != 4 && selectedEventCategory != 5) {
                    sprite = k_aok_a[1];
                    String text = u_astr_b[0];
                    int var27 = screenCenterX + -4;
                    int var28 = KIfc_m.k_i_f + 107;
                    int var29 = var27;
                    String text2 = text;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_166(graphics3, text2, var29, var28, 17, true);
                } else {
                    sprite = k_aok_a[1];
                    String text3 = u_astr_b[0] + " " + u_astr_b[1];
                    int var33 = screenCenterX + -4;
                    int var34 = KIfc_m.k_i_f + 107;
                    int var35 = var33;
                    String text4 = text3;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.um_a_166(graphics4, text4, var35, var34, 17, true);
                }
            } else {
                k_aok_a[2].um_a_70(3);
                sprite = k_aok_a[2];
                graphics2 = GameEngine.graphics;
                String text5 = GameEngine.um_b_241(50) + (u_as_c[1] + 1);
                int var39 = screenCenterX + -4;
                int var40 = KIfc_m.k_i_f + 110 - (var25 >> 1);
                int var41 = var39;
                String text6 = text5;
                Graphics g3 = graphics2;
                sprite.um_a_166(g3, text6, var41, var40, 17, true);
            }

            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, DeviceConfig.screenWidth, 22);
            sprite = k_aok_a[2];
            var12 = 0;
            String text7 = raceTrackNames[var12];
            int var45 = screenCenterX + -4;
            String text8 = text7;
            Graphics graphics5 = GameEngine.graphics;
            sprite.um_a_166(graphics5, text8, var45, 33, 17, true);
            boolean var48 = um_l_377(var14);
            boolean var49 = um_l_377(screenCenterX2);
            boolean var50 = um_l_377(var24);
            boolean var51 = um_l_377(var10);
            int var52 = ((um_l_377(var0)) ? 1 : 0);
            if (u_i_bI == 0) {
                if (!var49) {
                    sprite = menuSprites[9];
                    var52 = KIfc_m.k_i_p + 96;
                    int var53 = screenCenterX2;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.um_a_163(graphics6, var53, var52, 110, 0, 0, 0);
                }

                if (!var50) {
                    sprite = menuSprites[9];
                    var52 = KIfc_m.k_i_q + 96;
                    byte var55 = var24;
                    Graphics graphics7 = GameEngine.graphics;
                    sprite.um_a_163(graphics7, var55, var52, 110, 0, 0, 0);
                }

                if (!var51) {
                    sprite = menuSprites[9];
                    var52 = KIfc_m.k_i_r + 96;
                    int var57 = var10;
                    Graphics graphics8 = GameEngine.graphics;
                    sprite.um_a_163(graphics8, var57, var52, 110, 0, 0, 0);
                }

                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 110, DeviceConfig.screenWidth, 48);
                if (var49) {
                    sprite = menuSprites[9];
                    int var59 = KIfc_m.k_i_p + 96;
                    var14 = screenCenterX2;
                    Graphics graphics9 = GameEngine.graphics;
                    sprite.um_a_163(graphics9, var14, var59, 110, 0, 0, 0);
                }

                if (var50) {
                    sprite = menuSprites[9];
                    int var61 = KIfc_m.k_i_q + 96;
                    byte var62 = var24;
                    graphics = GameEngine.graphics;
                    sprite.um_a_163(graphics, var62, var61, 110, 0, 0, 0);
                }

                if (var51) {
                    sprite = menuSprites[9];
                    int var63 = KIfc_m.k_i_r + 96;
                    int var64 = var10;
                    Graphics graphics10 = GameEngine.graphics;
                    sprite.um_a_163(graphics10, var64, var63, 110, 0, 0, 0);
                }
            } else {
                if (u_i_bJ == -1) {
                    if (!var49) {
                        sprite = menuSprites[9];
                        int var66 = -250 + u_i_bI;
                        int var67 = screenCenterX2;
                        Graphics graphics11 = GameEngine.graphics;
                        sprite.um_a_163(graphics11, var67, var66, 110, 0, 0, 0);
                    }

                    if (!var50) {
                        sprite = menuSprites[9];
                        int var69 = KIfc_m.k_i_p + 96 + u_i_bI;
                        byte var70 = var24;
                        Graphics graphics12 = GameEngine.graphics;
                        sprite.um_a_163(graphics12, var70, var69, 110, 0, 0, 0);
                    }

                    if (!var51) {
                        sprite = menuSprites[9];
                        int var72 = KIfc_m.k_i_q + 96 + u_i_bI;
                        int var73 = var10;
                        Graphics graphics13 = GameEngine.graphics;
                        sprite.um_a_163(graphics13, var73, var72, 110, 0, 0, 0);
                    }

                    if ((var52 == 0)) {
                        sprite = menuSprites[9];
                        int var75 = KIfc_m.k_i_r + 96 + u_i_bI;
                        int var76 = var0;
                        Graphics graphics14 = GameEngine.graphics;
                        sprite.um_a_163(graphics14, var76, var75, 110, 0, 0, 0);
                    }
                } else if (u_i_bJ == 1) {
                    if (!var48) {
                        sprite = menuSprites[9];
                        int var78 = KIfc_m.k_i_p + 96 + u_i_bI;
                        int var79 = var14;
                        Graphics graphics15 = GameEngine.graphics;
                        sprite.um_a_163(graphics15, var79, var78, 110, 0, 0, 0);
                    }

                    if (!var49) {
                        sprite = menuSprites[9];
                        int var81 = KIfc_m.k_i_q + 96 + u_i_bI;
                        int var82 = screenCenterX2;
                        Graphics graphics16 = GameEngine.graphics;
                        sprite.um_a_163(graphics16, var82, var81, 110, 0, 0, 0);
                    }

                    if (!var50) {
                        sprite = menuSprites[9];
                        int var84 = KIfc_m.k_i_r + 96 + u_i_bI;
                        byte var85 = var24;
                        Graphics graphics17 = GameEngine.graphics;
                        sprite.um_a_163(graphics17, var85, var84, 110, 0, 0, 0);
                    }

                    if (!var51) {
                        sprite = menuSprites[9];
                        int var87 = KIfc_m.k_i_s + 96 + u_i_bI;
                        int var88 = var10;
                        Graphics graphics18 = GameEngine.graphics;
                        sprite.um_a_163(graphics18, var88, var87, 110, 0, 0, 0);
                    }
                }

                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 110, DeviceConfig.screenWidth, 48);
                if (u_i_bJ == -1) {
                    if (var49) {
                        sprite = menuSprites[9];
                        int var90 = -250 + u_i_bI;
                        int var91 = screenCenterX2;
                        Graphics graphics19 = GameEngine.graphics;
                        sprite.um_a_163(graphics19, var91, var90, 110, 0, 0, 0);
                    }

                    if (var50) {
                        sprite = menuSprites[9];
                        int var93 = KIfc_m.k_i_p + 96 + u_i_bI;
                        byte var94 = var24;
                        Graphics graphics20 = GameEngine.graphics;
                        sprite.um_a_163(graphics20, var94, var93, 110, 0, 0, 0);
                    }

                    if (var51) {
                        sprite = menuSprites[9];
                        int var96 = KIfc_m.k_i_q + 96 + u_i_bI;
                        int var97 = var10;
                        Graphics graphics21 = GameEngine.graphics;
                        sprite.um_a_163(graphics21, var97, var96, 110, 0, 0, 0);
                    }

                    if (((var52) != 0)) {
                        sprite = menuSprites[9];
                        int var99 = KIfc_m.k_i_r + 96 + u_i_bI;
                        int var100 = var0;
                        Graphics graphics22 = GameEngine.graphics;
                        sprite.um_a_163(graphics22, var100, var99, 110, 0, 0, 0);
                    }
                } else if (u_i_bJ == 1) {
                    if (var48) {
                        sprite = menuSprites[9];
                        int var102 = KIfc_m.k_i_p + 96 + u_i_bI;
                        int var103 = var14;
                        Graphics graphics23 = GameEngine.graphics;
                        sprite.um_a_163(graphics23, var103, var102, 110, 0, 0, 0);
                    }

                    if (var49) {
                        sprite = menuSprites[9];
                        int var105 = KIfc_m.k_i_q + 96 + u_i_bI;
                        int var106 = screenCenterX2;
                        Graphics graphics24 = GameEngine.graphics;
                        sprite.um_a_163(graphics24, var106, var105, 110, 0, 0, 0);
                    }

                    if (var50) {
                        sprite = menuSprites[9];
                        int var108 = KIfc_m.k_i_r + 96 + u_i_bI;
                        byte var109 = var24;
                        Graphics graphics25 = GameEngine.graphics;
                        sprite.um_a_163(graphics25, var109, var108, 110, 0, 0, 0);
                    }

                    if (var51) {
                        sprite = menuSprites[9];
                        int var111 = KIfc_m.k_i_s + 96 + u_i_bI;
                        int var112 = var10;
                        Graphics graphics26 = GameEngine.graphics;
                        sprite.um_a_163(graphics26, var112, var111, 110, 0, 0, 0);
                    }
                }
            }

            if (um_i_351() && um_l_377(u_as_c[0])) {
                sprite = k_aok_a[1];
                graphics2 = GameEngine.graphics;
                String text9 = GameEngine.um_b_241(22);
                int var115 = DeviceConfig.screenWidth >> 1;
                int var116 = DeviceConfig.screenHeight - 40;
                int var117 = var115;
                String text10 = text9;
                Graphics g4 = graphics2;
                sprite.um_a_166(g4, text10, var117, var116, 3, true);
            }
        }
    }

    private static void um_B_4() {
        int var0 = um_i_349();
        GameEngine.setTranslucentFillColor(-872415232);
        int var1 = ((um_k_370(u_i_bn)) ? 1 : 0);

        for (int var2 = 0; var2 < var0; var2++) {
            int var3 = 25 + var2 % 3 * 62;
            int var4 = 55 + var2 / 3 * 50;
            if (var2 == u_i_bn) {
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(var3 - 2, var4 - 2, 32, 32);
                GameEngine.graphics.setColor(16711680);
                GameEngine.graphics.fillRect(var3 + 7, var4 + 7, 32, 32);
            }

            if (var2 != u_i_bP || (var1 == 0)) {
                AnimatedSprite sprite = menuSprites[60];
                int var6 = var4;
                int var7 = var3;
                int var8 = var2;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_163(graphics, var8, var7, var6, 0, 0, 0);
            }

            if (!um_k_370(var2)) {
                GameEngine.setTranslucentFillColor(-1879048192);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var3 + 2, var4 + 2, 32, 32);
            }
        }

        int var10 = 25 + u_i_bP % 3 * 62;
        int var11 = 55 + u_i_bP / 3 * 50;
        if (((var1) != 0)) {
            switch (u_b_b) {
                case 1:
                case 2:
                    AnimatedSprite sprite2 = menuSprites[60];
                    int var13 = var11;
                    int var14 = var10;
                    var11 = u_i_bP;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_163(graphics2, var11, var14, var13, 0, 0, 0);
                    break;
                case 3:
                case 4:
                    AnimatedSprite sprite3 = menuSprites[60];
                    int var17 = u_i_bP + var0;
                    int var18 = var10 - 10;
                    int var19 = var11 - 8;
                    int var20 = var18;
                    var11 = var17;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite3.um_a_163(graphics3, var11, var20, var19, 0, 0, 0);
                    break;
                case 5:
                case 6:
                    AnimatedSprite sprite4 = menuSprites[60];
                    int var23 = u_i_bP + var0;
                    int var24 = var10 - 6;
                    int var25 = var11 - 8;
                    int var26 = var24;
                    var11 = var23;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite4.um_a_163(graphics4, var11, var26, var25, 0, 0, 0);
                    break;
                default:
                    AnimatedSprite sprite5 = menuSprites[60];
                    int var29 = u_i_bP + var0;
                    int var30 = var10 - 8;
                    int var31 = var11 - 8;
                    int var32 = var30;
                    var11 = var29;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite5.um_a_163(graphics5, var11, var32, var31, 0, 0, 0);
            }
        }

        String text = GameEngine.um_b_241(getDriverNameTextId(u_i_bO));
        u_str_g = GameEngine.um_b_241(getDriverNameTextId(u_i_bP));
        AnimatedSprite sprite6 = k_aok_a[0];
        String text2 = text;
        sprite6.um_a_158(text2, null);
        menuSprites[7].um_g_334(1);
        menuSprites[7].um_f_325(1);
        sprite6 = menuSprites[7];
        int var37 = KIfc_m.u_i_g;
        int screenWidth2 = DeviceConfig.screenWidth;
        Graphics graphics6 = GameEngine.graphics;
        sprite6.um_a_163(graphics6, 1, screenWidth2, var37, 1, 0, 0);
        k_aok_a[2].um_a_70(1);
        sprite6 = k_aok_a[2];
        Graphics graphics7 = GameEngine.graphics;
        int var41 = DeviceConfig.screenWidth - (menuSprites[7].um_f_325(1) >> 1);
        var37 = KIfc_m.u_i_g + 2;
        screenWidth2 = var41;
        String text3 = text;
        Graphics g = graphics7;
        sprite6.um_a_166(g, text3, screenWidth2, var37, 17, true);
        if (u_i_bI == 0) {
            u_b_b = 0;
            screenWidth2 = getDriverPortraitSpriteId(u_i_bP);
            menuSprites[screenWidth2].um_a_70(((var1) != 0) ? 0 : 1);
            sprite6 = menuSprites[screenWidth2];
            Graphics graphics8 = GameEngine.graphics;
            sprite6.um_a_163(graphics8, 0, 250, 160, 0, 0, 0);
        } else {
            u_b_b++;
            screenWidth2 = u_i_bJ * DeviceConfig.screenWidth * (300 - u_i_bI) / 300;
            var0 = u_i_bJ * (DeviceConfig.screenWidth >> 4) * u_i_bI / 300;
            menuSprites[getDriverPortraitSpriteId(u_i_bO)].um_a_70(um_k_370(u_i_bO) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(u_i_bO)];
            screenWidth2 = 250 - screenWidth2;
            Graphics graphics9 = GameEngine.graphics;
            sprite6.um_a_163(graphics9, 0, screenWidth2, 160, 0, 0, 0);
            menuSprites[getDriverPortraitSpriteId(u_i_bP)].um_a_70(((var1) != 0) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(u_i_bP)];
            var10 = var0 + 250;
            Graphics graphics10 = GameEngine.graphics;
            sprite6.um_a_163(graphics10, 0, var10, 160, 0, 0, 0);
        }

        GameEngine.um_a_90(312, 160, 88, 112, 0, -16777216, 8);
        int var47 = 175;
        var47 = (short)330;
        k_aok_a[1].um_a_70(1);
        sprite6 = k_aok_a[1];
        graphics7 = GameEngine.graphics;
        String text4 = GameEngine.um_b_241(189);
        Graphics g2 = graphics7;
        sprite6.um_a_166(g2, text4, 330, 175, 40, true);
        sprite6 = k_aok_a[1];
        graphics7 = GameEngine.graphics;
        String text5 = GameEngine.um_b_241(187);
        Graphics g3 = graphics7;
        sprite6.um_a_166(g3, text5, 330, 190, 40, true);
        sprite6 = k_aok_a[1];
        graphics7 = GameEngine.graphics;
        String text6 = GameEngine.um_b_241(188);
        Graphics g4 = graphics7;
        sprite6.um_a_166(g4, text6, 330, 205, 40, true);
        var47 = u_i_bP * 3;
        var1 = k_ai_ag[var47] * 46 / 9;
        var10 = k_ai_ag[var47 + 1] * 46 / 9;
        var11 = k_ai_ag[var47 + 2] * 46 / 9;
        sprite6 = menuSprites[7];
        Graphics graphics11 = GameEngine.graphics;
        sprite6.um_a_163(graphics11, 2, 335, 167, 0, 0, 0);
        sprite6 = menuSprites[7];
        Graphics graphics12 = GameEngine.graphics;
        sprite6.um_a_163(graphics12, 2, 335, 182, 0, 0, 0);
        sprite6 = menuSprites[7];
        Graphics graphics13 = GameEngine.graphics;
        sprite6.um_a_163(graphics13, 2, 335, 197, 0, 0, 0);
        GameEngine.graphics.setClip(335, 167, var1, 8);
        sprite6 = menuSprites[7];
        int var57 = 3 + (k_ai_ag[var47] >= 5 ? 1 : 0);
        Graphics graphics14 = GameEngine.graphics;
        sprite6.um_a_163(graphics14, var57, 335, 167, 0, 0, 0);
        GameEngine.graphics.setClip(335, 182, var10, 8);
        sprite6 = menuSprites[7];
        int var59 = 3 + (k_ai_ag[var47 + 1] >= 5 ? 1 : 0);
        Graphics graphics15 = GameEngine.graphics;
        sprite6.um_a_163(graphics15, var59, 335, 182, 0, 0, 0);
        GameEngine.graphics.setClip(335, 197, var11, 8);
        sprite6 = menuSprites[7];
        int var61 = 3 + (k_ai_ag[var47 + 2] >= 5 ? 1 : 0);
        Graphics graphics16 = GameEngine.graphics;
        sprite6.um_a_163(graphics16, var61, 335, 197, 0, 0, 0);
        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        sprite6 = menuSprites[7];
        int var63 = var1 + 335;
        Graphics graphics17 = GameEngine.graphics;
        sprite6.um_a_163(graphics17, 5, var63, 167, 0, 0, 0);
        sprite6 = menuSprites[7];
        int var65 = var10 + 335;
        Graphics graphics18 = GameEngine.graphics;
        sprite6.um_a_163(graphics18, 5, var65, 182, 0, 0, 0);
        sprite6 = menuSprites[7];
        int var67 = var11 + 335;
        Graphics graphics19 = GameEngine.graphics;
        sprite6.um_a_163(graphics19, 5, var67, 197, 0, 0, 0);
    }

    private static boolean um_h_345(int var0) {
        boolean var1 = false;
        switch (gameState) {
            case 6:
            case 15:
            case 17:
            case 33:
                if (u_i_bn < 0) {
                    u_i_bn = 0;
                }

                if (u_i_bn > u_i_bC) {
                    u_i_bn = u_i_bC;
                }

                if (var0 == 0 && u_i_bn <= 1) {
                    if (u_i_bB > -1) {
                        u_i_bB--;
                        u_i_bn = 1;
                    } else {
                        u_i_bB = u_i_bo - u_i_bC - 1;
                        u_i_bn = u_i_bC;
                    }

                    var1 = true;
                }

                if (var0 == 1 && u_i_bn >= u_i_bC) {
                    if (u_i_bB < u_i_bo - u_i_bC - 1) {
                        u_i_bB++;
                        u_i_bn = u_i_bC;
                    } else {
                        u_i_bB = -1;
                        u_i_bn = 1;
                    }

                    var1 = true;
                }
            default:
                return var1;
        }
    }

    private static boolean um_i_354(int var0) {
        if (u_i_bn == 0) {
            u_i_bG = 0;
            if (u_i_bB > -1) {
                u_i_bB--;
                km_G_28(1);
            } else {
                u_i_bB = var0 - u_i_bC - 1;
            }

            u_z_B = false;
            u_i_bn = u_i_bE;
            return true;
        } else if (u_i_bn == u_i_bD - 1) {
            u_i_bG = 0;
            if (u_i_bB < var0 - u_i_bC - 1) {
                u_i_bB++;
                km_G_28(0);
            } else {
                u_i_bB = -1;
            }

            u_z_B = false;
            u_i_bn = u_i_bE;
            return true;
        } else {
            boolean var1;
            if (u_i_bE <= -1) {
                u_z_B = false;
                var1 = false;
            } else if (u_i_bn < 0) {
                u_z_B = false;
                var1 = false;
            } else {
                u_i_bn = u_i_bE;
                var1 = true;
            }

            return !var1;
        }
    }

    private static void um_t_417(int var0) {
        if (var0 == 0) {
            um_l_376(3);
            um_m_383(u_as_a[18]);
            setScreenTitle(46);
            um_c_283(1, 2);
            um_a_202(u_ai_O);
            k_z_Z = true;
            u_i_bn = -1;
        }

        if (var0 == 3) {
            u_as_a[18] = (short)u_i_bn;
        }

        if (var0 == 1) {
            int var1;
            int var2 = (((var1 = ((um_m_384(u_i_bn)) ? 1 : 0)) != 0)) ? 7 : 5;
            int var3 = ((var1) != 0) ? 7 : 5;
            um_c_283(((var1) != 0) ? 1 : -1, 2);
            var1 = (byte)3;
            var1 = 3;
            Object obj = null;
            obj = new int[var1][4];
            var1--;

            while (var1 >= 0) {
                int var5 = 7 + var1 * 4 + var1 * 74;
                int var6 = 70 + var1 * 20;
                int var7 = menuSprites[10].um_f_325(var1);
                int var8 = menuSprites[10].um_g_334(var1);
                ((int[])((Object[])obj)[var1])[0] = var5;
                ((int[])((Object[])obj)[var1])[1] = var6;
                ((int[])((Object[])obj)[var1])[2] = var7;
                ((int[])((Object[])obj)[var1])[3] = var8;
                var1--;
            }

            boolean var9;
            label92: {
                int[][] ints = (int[][])obj;
                if (obj != null) {
                    for (int var11 = 0; var11 < 3; var11++) {
                        if (um_b_273(ints[var11])) {
                            u_z_z = true;
                            u_i_bn = var11;
                            k_z_Z = true;
                        }

                        if (um_a_203(ints[var11])) {
                            u_z_z = true;
                            u_i_bn = var11;
                            k_z_Z = true;
                            var9 = true;
                            break label92;
                        }
                    }
                }

                var9 = false;
            }

            boolean var12 = var9;
            if (!um_m_384(u_i_bn)) {
                var12 = false;
            }

            if ((handleMenuInputWithFlag(1, var2, var3, true) || var12) && u_ai_N[u_i_bn] != -1) {
                um_g_335(u_ai_N[u_i_bn]);
            }

            if (GameEngine.isKeyJustPressed(19)) {
                um_l_373();
                um_l_373();
                um_g_335(17);
            }

            um_x_428();
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var15 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, screenCenterX2, var15, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 6, 285, 60, 0, 0, 0);

            for (int var17 = 2; var17 >= 0; var17--) {
                if (um_m_384(var17)) {
                    menuSprites[10].um_a_70(0);
                } else {
                    menuSprites[10].um_a_70(1);
                }

                int var18 = 7 + var17 * 4 + var17 * 74;
                screenCenterX2 = 70 + var17 * 20;
                sprite = menuSprites[10];
                int var19 = screenCenterX2;
                int var20 = var18;
                int var21 = var17;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_163(graphics2, var21, var20, var19, 0, 0, 0);
                if (var17 == u_i_bn) {
                    sprite = menuSprites[10];
                    int var23 = 3 + GameEngine.k_i_fg % 6;
                    var21 = screenCenterX2;
                    int var24 = var18;
                    var15 = var23;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_163(graphics3, var15, var24, var21, 0, 0, 0);
                }
            }

            if (!um_m_384(u_i_bn)) {
                um_w_425();
            }
        }
    }

    private static void um_b_259(int var0, boolean param1) { int var1 = param1 ? 1 : 0;
        selectedEventCategory = 0;
        um_Y_59();
        RaceEffects.um_f_323();
        raceTrackSlot[0] = (byte)var0;
        raceTrackIndex[0] = (byte)var0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        if (((var1) != 0)) {
            raceModeNames[0] = GameEngine.um_b_241(199);
        } else {
            var1 = 0;
            raceModeNames[0] = GameEngine.um_b_241(151 + raceEventType[var1]);
        }

        var1 = 0;
        raceModeHints[0] = GameEngine.um_b_241(177 + raceEventType[var1]);
        isTutorialRace = true;
        raceThumbnailFrame[0] = (byte)um_F_17(var0);
        raceSecondaryImageFrame[0] = (byte)um_G_20(var0);
        var1 = 0;
        int[][] ints = eventParams[raceTrackIndex[var1]];
        var1 = 0;
        raceEventType[0] = (byte)ints[raceVariantIndex[var1]][0];
        var1 = 0;
        int[][] ints2 = eventParams[raceTrackIndex[var1]];
        var1 = 0;
        var0 = ints2[raceVariantIndex[var1]][4];
        var1 = 0;
        raceTrackNames[0] = GameEngine.um_b_241(trackNameTextIds[raceTrackIndex[var1]][var0]);
        GameEngine.um_b_241(174);
        u_str_h = GameEngine.um_b_241(263 + GameEngine.randomRange(0, 7));
    }

    private static void km_S_67(int var0) {
        if (var0 == 0) {
            um_l_376(1);

            for (int var1 = 0; var1 < u_ai_R.length; var1++) {
                u_ai_R[var1] = 0;
                u_ai_Q[var1] = 0;
            }

            u_z_H = false;
            um_m_383(0);
            u_as_c[0] = u_as_a[16];
            setScreenTitle(199);
            um_c_283(1, 2);
            setItemDescriptionTable(u_aai_f);
            um_u_418();
            k_z_Z = true;
            u_i_bN = u_as_a[16];
            u_i_bM = 100;
        }

        if (var0 == 3) {
            u_as_a[16] = u_as_c[0];
        }

        if (var0 == 1) {
            int var2 = 1;
            switch (u_i_bn) {
                case 0:
                    var2 = u_ai_P.length;
                default:
                    boolean var3 = um_d_304(u_as_c[0], u_as_a[18]);
                    um_e_319(0, u_as_c[0]);
                    um_g_336(milliToFixed(GameEngine.k_i_fe));
                    um_c_283(var3 ? 1 : -1, 2);
                    int var4 = var3 ? 7 : 5;
                    int var5 = var3 ? 7 : 5;
                    if ((u_i_bM += 30) >= 100) {
                        if (u_z_B) {
                            u_z_G = true;
                            u_i_bK = 0;
                            um_b_259(u_aai_g[u_as_c[0]][u_i_bK], u_z_G);
                            if (selectedEventCategory == 0) {
                                um_a_76(2, 40);
                            } else {
                                um_a_76(2, 41);
                            }

                            um_g_335(4);
                        } else {
                            u_i_bN = u_as_c[0];
                        }
                    }

                    if (handleMenuInputWithFlag(var2, var4, var5, false) || um_o_396(var2) && var3) {
                        u_z_B = true;
                    }
            }
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var8 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, screenCenterX2, var8, 0, 0, 0);
            screenCenterX2 = u_i_bN;
            int var10 = ((var8 = cupMedalFlags[screenCenterX2] >> u_as_a[18] * 3) & 1) + ((var8 & 2) >> 1) + ((var8 & 4) >> 2);
            var0 = (DeviceConfig.screenWidth >> 1) - (var10 * 14 + (var10 - 1) * 5 >> 1);

            for (int var11 = 0; var11 < var10; var11++) {
                if ((var8 & 4) != 0) {
                    sprite = menuSprites[13];
                    int var12 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite.um_a_163(graphics2, 2, var12, 128, 0, 0, 0);
                    var8 &= -5;
                } else if ((var8 & 2) != 0) {
                    sprite = menuSprites[13];
                    int var14 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_163(graphics3, 1, var14, 128, 0, 0, 0);
                    var8 &= -3;
                } else if ((var8 & 1) != 0) {
                    sprite = menuSprites[13];
                    int var16 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.um_a_163(graphics4, 0, var16, 128, 0, 0, 0);
                    var8 &= -2;
                }
            }

            if (var10 == 0) {
                menuSprites[9].um_a_70(1);
            }

            sprite = menuSprites[9];
            int var18 = screenCenterX2 + 6;
            int var19 = DeviceConfig.screenWidth >> 1;
            var8 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, var8, var19, 126, 0, 0, 0);
            if (var10 == 0) {
                menuSprites[9].um_a_70(0);
            }

            int var20 = menuSprites[6].um_a_65(1);
            var0 = GameEngine.k_i_fg / 2 % var20;
            sprite = menuSprites[6];
            Graphics graphics5 = GameEngine.graphics;
            var18 = um_n_387() && k_i_di == 1 ? var0 : 0;
            int var22 = KIfc_m.k_i_f + 50;
            var19 = KIfc_m.k_i_e;
            var10 = var18;
            Graphics g = graphics5;
            sprite.um_a_164(g, 1, var10, var19, var22, 0, 0, 0);
            sprite = menuSprites[6];
            graphics5 = GameEngine.graphics;
            var18 = um_n_387() && k_i_di == 0 ? var0 : 0;
            var19 = KIfc_m.k_i_f + 50;
            var10 = KIfc_m.k_i_d;
            var8 = var18;
            graphics = graphics5;
            sprite.um_a_164(graphics, 0, var8, var10, var19, 0, 0, 0);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, DeviceConfig.screenWidth, 22);
            sprite = k_aok_a[2];
            graphics5 = GameEngine.graphics;
            String text = GameEngine.um_b_241(u_ai_P[u_i_bN]);
            var10 = screenCenterX + -4;
            String text2 = text;
            graphics = graphics5;
            sprite.um_a_166(graphics, text2, var10, 33, 17, true);
            var0 = (var0 = DeviceConfig.screenWidth >> 1) - 48;
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][0];
            var19 = var0 - 96;
            var10 = var18;
            Graphics graphics6 = GameEngine.graphics;
            sprite.um_a_163(graphics6, var10, var19, 150, 0, 0, 0);
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][1];
            var19 = var0;
            var10 = var18;
            Graphics graphics7 = GameEngine.graphics;
            sprite.um_a_163(graphics7, var10, var19, 150, 0, 0, 0);
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][2];
            var8 = var0 + 96;
            screenCenterX2 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, screenCenterX2, var8, 150, 0, 0, 0);
            int screenHeight2 = DeviceConfig.screenHeight;
            int screenWidth2 = DeviceConfig.screenWidth;
            GameEngine.um_b_268(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
            boolean var30;
            if (!(var30 = um_d_304(u_as_c[0], u_as_c[18]))) {
                sprite = menuSprites[59];
                var8 = screenCenterX;
                Graphics graphics8 = GameEngine.graphics;
                sprite.um_a_163(graphics8, 0, var8, 110, 0, 0, 0);
                drawTableItemDescription(0, u_as_c[0]);
            }

            short var32 = u_as_a[18];
            int var33 = u_i_bN;
            if ((newCupFlags & 1 << var33 + var32 * u_ai_P.length) != 0 && um_i_351()) {
                Image image = k_aimage_b[3];
                int var35 = KIfc_r.k_i_fk;
                Image image2 = image;
                GameEngine.um_a_169(GameEngine.graphics, image2, var35, 93, 20);
            }

            if (um_i_351() && var30) {
                sprite = k_aok_a[1];
                graphics5 = GameEngine.graphics;
                String text3 = GameEngine.um_b_241(22);
                int var38 = DeviceConfig.screenWidth >> 1;
                int var39 = DeviceConfig.screenHeight - 40;
                var10 = var38;
                String text4 = text3;
                Graphics g2 = graphics5;
                sprite.um_a_166(g2, text4, var10, var39, 3, true);
            }

            if (var30) {
                um_o_396(1);
            }
        }
    }

    private static void km_T_70(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 2;
            if (um_m_384(3)) {
                var1 = 3;
            }

            um_l_376(var1);
            um_m_383(u_as_a[30]);
            setScreenTitle(33);
            um_c_283(1, 2);
            k_z_Z = true;
            u_z_z = false;
        }

        if (var0 == 3) {
            saveGameData();
        }

        if (var0 == 1 && um_a_105(1, 7, 7, false, u_i_bn == 0, false)) {
            switch (u_i_bn) {
                case 0:
                    boolean var2;
                    if (!(u_z_r = var2 = !u_z_r)) {
                        showOnDisplay();
                    } else {
                        boolean var3 = false;
                        byte var4 = 5;
                        var2 = false;
                        um_a_108(0, var4, var3, 0);
                    }
                    break;
                case 1:
                    um_a_108(0, 20, false, 0);
                    boolean var5;
                    if (isVibrationEnabled = var5 = !isVibrationEnabled) {
                        GameEngine.um_c_280(100);
                    }
                    break;
                case 2:
                    um_a_108(0, 20, false, 0);
                    um_g_335(10);
            }
        }

        if (var0 == 2 && k_z_Z) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var8 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, screenCenterX2, var8, 0, 0, 0);
            int[] ints = new int[4];
            menuSprites[2].um_a_111(0, 0, ints, 0);
            var0 = DeviceConfig.screenWidth >> 1;
            int var11 = u_ai_T.length - 1;
            if (um_m_384(3)) {
                var11 = u_ai_T.length;
            }

            var8 = menuSprites[62].um_g_334(3);
            screenCenterX2 = 0 - (var8 >> 1);
            screenCenterX2 += 10;
            var8 += 4;
            int var12 = menuSprites[62].um_f_325(3);
            screenCenterX2 += DeviceConfig.screenHeight - var8 * var11 >> 1;

            for (int var13 = 0; var13 < var11; var13++) {
                k_aok_a[0].um_a_70(1);
                if (var13 == u_i_bn && u_z_z) {
                    sprite = menuSprites[62];
                    int var14 = var0 - (var12 >> 1);
                    int var15 = screenCenterX2 + var8 * var13;
                    int var16 = var14;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite.um_a_163(graphics2, 2, var16, var15, 0, 0, 0);
                    k_aok_a[0].um_a_70(2);
                } else {
                    sprite = menuSprites[62];
                    int var18 = var0 - (var12 >> 1);
                    int var19 = screenCenterX2 + var8 * var13;
                    int var20 = var18;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_163(graphics3, 3, var20, var19, 0, 0, 0);
                }

                sprite = k_aok_a[0];
                Graphics graphics4 = GameEngine.graphics;
                String text = GameEngine.um_b_241(u_ai_T[var13]);
                int var24 = var0 - (var13 == 2 ? 0 : var12 >> 3);
                int var25 = screenCenterX2 + var13 * var8 + (var8 - 4 >> 1);
                int var26 = var24;
                String text2 = text;
                Graphics g = graphics4;
                sprite.um_a_166(g, text2, var26, var25, 3, true);
                switch (var13) {
                    case 0:
                        sprite = k_aok_a[0];
                        graphics4 = GameEngine.graphics;
                        text = GameEngine.um_b_241(u_z_r ? 19 : 20);
                        var24 = var0 + (var12 >> 2) + (var12 >> 4);
                        var25 = screenCenterX2 + var13 * var8 + (var8 - 4 >> 1);
                        var26 = var24;
                        text2 = text;
                        g = graphics4;
                        sprite.um_a_166(g, text2, var26, var25, 3, true);
                        break;
                    case 1:
                        sprite = k_aok_a[0];
                        graphics4 = GameEngine.graphics;
                        text = GameEngine.um_b_241(isVibrationEnabled ? 19 : 20);
                        var24 = var0 + (var12 >> 2) + (var12 >> 4);
                        var25 = screenCenterX2 + var13 * var8 + (var8 - 4 >> 1);
                        var26 = var24;
                        text2 = text;
                        g = graphics4;
                        sprite.um_a_166(g, text2, var26, var25, 3, true);
                }
            }
        }
    }

    private static void stateAbout(int var0) {
        if (var0 == 0) {
            um_l_376(1);
            um_m_383(0);
            setScreenTitle(82);
            um_c_283(-1, 2);
            k_z_Z = true;
            u_i_bR = 200;
            u_i_bS = 215;
            if ((u_str_i = GloftSORA.instance.getAppProperty("MIDlet-Version")) == null || u_str_i.length() == 0) {
                u_str_i = "0.0.0";
            }
        }

        if (var0 == 1 && !um_a_80(1, 5, 5)) {
            u_i_bR -= 2;
            if (GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14)) {
                u_i_bR -= 2;
            }
        }

        int var1;
        if (var0 == 2 && ((var1 = ((k_z_Z | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, 0, 0, 0, 0, 0);
            drawTitleBar();
            GameEngine.setTranslucentFillColor(-1442840576);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, screenWidth, 0 + screenBottom - 64);
            sprite = menuSprites[7];
            int var4 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, screenCenterX2, var4, 0, 0, 0);
            var1 = u_i_bR;
            int var6 = u_i_bS;
            screenCenterX2 = 0;
            um_e_321(0, 40, DeviceConfig.screenWidth, 160);

            while (var1 <= 200 && var6 <= 261) {
                String text;
                int var8;
                if (var6 == 216) {
                    var8 = 0;
                    numberBuffer.delete(0, numberBuffer.length());
                    numberBuffer.append(GameEngine.um_b_241(var6));
                    numberBuffer.append(' ');
                    numberBuffer.append(u_str_i);
                    text = numberBuffer.toString();
                    sprite = k_aok_a[1];
                    String text2 = text;
                    sprite.um_a_158(text2, null);
                } else {
                    var8 = 3;
                    String text3;
                    int var11;
                    if ((var11 = (text3 = GameEngine.um_b_241(var6)).indexOf(94)) != -1) {
                        numberBuffer.delete(0, numberBuffer.length());
                        int var12 = 0;
                        int var13 = var11;

                        while (var11 != -1) {
                            if (var12 != -1 && var13 != -1) {
                                numberBuffer.append(text3.substring(var12, var13));
                                numberBuffer.append('\n');
                            }

                            var12 = var11 + 1;
                            if ((var13 = var11 = text3.indexOf(94, var11 + 1)) == -1 && var12 < text3.length()) {
                                numberBuffer.append(text3.substring(var12));
                            }
                        }

                        text3 = numberBuffer.toString();
                    }

                    text = text3;
                    if (text3 == null) {
                        var6++;
                        continue;
                    }

                    sprite = k_aok_a[1];
                    String text4 = text;
                    sprite.um_a_158(text4, null);
                }

                k_aok_a[1].um_a_70(var8);
                short[] shorts = k_aok_a[1].um_a_149(text, KIfc_i.k_i_a);
                sprite = k_aok_a[1];
                int var16 = DeviceConfig.screenWidth >> 1;
                int var17 = var1;
                int var18 = var16;
                short[] shorts2 = shorts;
                String text5 = text;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_167(graphics2, text5, shorts2, var18, var17, 0, -1, 17, -1);
                sprite = k_aok_a[1];
                String text6 = text;
                sprite.um_a_158(text6, null);
                if (AnimatedSprite.textWidth > KIfc_i.k_i_a) {
                    k_aok_a[1].um_a_146(text, KIfc_i.k_i_a);
                }

                var8 = shorts[0];
                if (var6 == 216) {
                    var8 += 2;
                }

                var1 += var8 * (k_aok_a[1].um_c_274() + k_aok_a[1].um_b_237());
                if (var6 == u_i_bS) {
                    screenCenterX2 = var8 * (k_aok_a[1].um_c_274() + k_aok_a[1].um_b_237());
                }

                var6++;
            }

            um_e_321(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            if (u_i_bR + screenCenterX2 < 40) {
                u_i_bR += screenCenterX2;
                if (++u_i_bS > 261) {
                    u_i_bR = 200;
                    u_i_bS = 215;
                }
            }
        }
    }

    private static void stateInGameHelp(int var0) {
        if (var0 == 0) {
            byte var1 = 62;
            um_g_338(62, -1);
            um_a_125(1, null);
            um_l_376(1);
            um_m_383(0);
            um_c_283(-1, 2);
            k_z_Z = true;
        }

        if (var0 == 1) {
            handleMenuInputWithFlag(1, 5, 5, true);
        }

        int var2;
        if (var0 == 2 && ((var2 = ((k_z_Z | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            switch (u_i_bU) {
                case 41:
                    um_ad_220();
                    break;
                case 42:
                case 43:
                    um_q_402();
            }

            var2 = DeviceConfig.screenWidth >> 1;
            int var3 = DeviceConfig.screenHeight >> 1;
            km_k_651(var2, var3);
            drawPopupHeadline(var2, var3);
            int[] ints = new int[4];
            menuSprites[3].um_a_111(k_i_ba, 0, ints, 0);
            k_aok_a[1].um_a_70(1);
            short[] shorts = k_aok_a[1].um_a_149(GameEngine.um_b_241(25 + u_i_bn), screenWidth - 20);
            AnimatedSprite sprite = k_aok_a[1];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_241(25 + u_i_bn);
            short[] shorts2 = shorts;
            String text2 = text;
            Graphics g = graphics;
            sprite.um_a_167(g, text2, shorts2, 10, 120, 0, -1, 6, -1);
            k_z_Z = false;
        }
    }

    private static void km_Y_82(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 2;
            um_g_338(2, -1);
            um_a_125(2, u_ai_Z);
            um_l_376(2);
            um_m_383(0);
            um_c_283(1, 2);
            u_z_z = false;
            k_z_Z = true;
        }

        if (var0 == 1) {
            boolean var2;
            int var3 = (var2 = u_i_bn == 0) ? 2 : 0;
            if (um_a_105(1, 7, var3, false, var2, false)) {
                k_z_Z = true;
                switch (u_i_bn) {
                    case 0:
                        boolean var4;
                        if (!(u_z_r = var4 = !u_z_r)) {
                            showOnDisplay();
                        } else {
                            um_a_108(0, 20, false, 0);
                        }
                        break;
                    case 1:
                        um_a_108(0, 20, false, 0);
                        boolean var5;
                        isVibrationEnabled = var5 = !isVibrationEnabled;
                        saveGameData();
                        if (isVibrationEnabled) {
                            GameEngine.um_c_280(100);
                        }
                }
            }
        }

        int var6;
        if (var0 == 2 && ((var6 = ((k_z_Z | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            switch (u_i_bU) {
                case 41:
                    um_ad_220();
                    break;
                case 42:
                case 43:
                    um_q_402();
            }

            var6 = DeviceConfig.screenWidth >> 1;
            int var7 = DeviceConfig.screenHeight >> 1;
            km_k_651(var6, var7);
            drawPopupHeadline(var6, var7);
            int[] ints = new int[4];
            menuSprites[3].um_a_111(k_i_ba, 0, ints, 0);
            int var9 = u_ai_T.length - 1;
            int var10 = menuSprites[62].um_g_334(3);
            var10 += 4;
            int var11 = menuSprites[62].um_f_325(3);
            var7 += ints[1];
            var7 += 26;

            for (int var12 = 0; var12 < var9; var12++) {
                k_aok_a[2].um_a_70(1);
                if (var12 == u_i_bn && u_z_z) {
                    AnimatedSprite sprite = menuSprites[62];
                    int var14 = var6 - (var11 >> 1);
                    int var15 = var7 + var10 * var12;
                    int var16 = var14;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_163(graphics, 2, var16, var15, 0, 0, 0);
                    k_aok_a[2].um_a_70(2);
                } else {
                    AnimatedSprite sprite2 = menuSprites[62];
                    int var19 = var6 - (var11 >> 1);
                    int var20 = var7 + var10 * var12;
                    int var21 = var19;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_163(graphics2, 3, var21, var20, 0, 0, 0);
                }

                AnimatedSprite sprite3 = k_aok_a[2];
                Graphics graphics3 = GameEngine.graphics;
                String text = GameEngine.um_b_241(u_ai_U[var12]);
                int var26 = var6 - (var12 == 2 ? 0 : var11 >> 3);
                int var27 = var7 + var12 * var10 + (var10 - 4 >> 1);
                int var28 = var26;
                String text2 = text;
                Graphics g = graphics3;
                sprite3.um_a_166(g, text2, var28, var27, 3, true);
                switch (var12) {
                    case 0:
                        sprite3 = k_aok_a[2];
                        graphics3 = GameEngine.graphics;
                        text = GameEngine.um_b_241(u_z_r ? 57 : 58);
                        var26 = var6 + (var11 >> 2) + (var11 >> 4);
                        var27 = var7 + var12 * var10 + (var10 - 4 >> 1);
                        var28 = var26;
                        text2 = text;
                        g = graphics3;
                        sprite3.um_a_166(g, text2, var28, var27, 3, true);
                        break;
                    case 1:
                        sprite3 = k_aok_a[2];
                        graphics3 = GameEngine.graphics;
                        text = GameEngine.um_b_241(isVibrationEnabled ? 57 : 58);
                        var26 = var6 + (var11 >> 2) + (var11 >> 4);
                        var27 = var7 + var12 * var10 + (var10 - 4 >> 1);
                        var28 = var26;
                        text2 = text;
                        g = graphics3;
                        sprite3.um_a_166(g, text2, var28, var27, 3, true);
                }
            }

            k_z_Z = false;
        }
    }

    private static void um_z_436(int var0) {
        int var1 = 0;
        int var2 = raceTrackIndex[var1] + 1;
        boolean var3 = selectedEventCategory != 0 || var2 >= eventsByType[selectedEventCategory].length || !um_l_377(var2);
        if (var0 == 0) {
            var1 = var3 ? 2 : 3;
            int[] ints = var3 ? u_ai_ab : u_ai_aa;
            um_n_389(var1);
            um_o_395(0);
            if (var3) {
                byte var5 = 15;
                um_g_338(15, -1);
            } else {
                byte var6 = 91;
                um_g_338(91, -1);
            }

            um_a_125(2, ints);
            k_z_Z = true;
            u_i_bV = -1;
            um_c_283(1, -1);
            u_z_z = false;
        }

        if (var0 == 4) {
            um_o_395(0);
        }

        if (var0 == 5) {
            um_o_395(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed) {
                um_o_395(0);
                u_z_o = false;
            }

            if (um_b_247(3, 3)) {
                if (u_i_bq == (var3 ? 1 : 2)) {
                    isRaceLoaded = false;
                    showOnDisplay();
                    um_a_76(4, u_i_bp);
                    pushOrRewindToState(4);
                } else if (u_i_bq == (var3 ? 0 : 1)) {
                    isRaceLoaded = false;
                    showOnDisplay();
                    pushOrRewindToState(40);
                } else if (u_i_bq == 0 && !var3) {
                    u_i_bV = var2;
                    if (selectedEventCategory == 0) {
                        um_a_76(8, 40);
                    } else {
                        um_a_76(8, 41);
                    }

                    um_g_335(4);
                    k_z_Z = false;
                    return;
                }
            }
        }

        boolean var7;
        if (var0 == 2 && (var7 = k_z_Z | GameEngine.hasJustResumed)) {
            um_a_186(false);
            km_d_557(u_i_bq, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
        }
    }

    private static void um_A_3(int var0) throws Exception {
        if (var0 == 0) {
            newlyUnlockedTracks = null;
            newlyUnlockedDrivers = null;
            short var1 = u_as_a[16];
            int var2 = u_as_a[18];
            short var3 = var1;
            newCupFlags = newCupFlags & ~(1 << var3 + var2 * u_ai_P.length);
            unlockedTrackMessageIndex = 0;
            unlockedDriverMessageIndex = 0;
            u_str_j = GameEngine.um_b_241(u_i_bL < 3 ? 76 : 75);
            if (u_i_bL < 3) {
                u_str_k = GameEngine.um_b_241(205 + u_i_bL);
                var1 = u_as_a[16];
                short var4 = u_as_a[18];
                int var5 = u_i_bL;
                var2 = var4;
                var3 = var1;
                cupMedalFlags[var3] = cupMedalFlags[var3] | 1 << var2 * 3 + var5;
                saveGameData();
                u_i_bW = menuSprites[29].um_a_65(4);
            } else {
                u_str_k = GameEngine.um_b_241(204);
            }

            if (u_z_H) {
                var1 = u_as_a[16];
                var2 = u_as_a[18];
                var3 = var1;
                if (!isCupCompleted(var1, var2)) {
                    if (var2 == 0) {
                        if (!isCupCompleted(var3, 1)) {
                            switch (var3) {
                                case 0:
                                    um_M_38(3);
                                    um_M_38(4);
                                    newlyUnlockedTracks = new int[]{3, 4};
                                    um_m_385(1, 0);
                                    um_l_378(1, 0);
                                    um_m_385(1, 1);
                                    um_l_378(1, 1);
                                    break;
                                case 1:
                                    um_M_38(5);
                                    newlyUnlockedTracks = new int[]{5};
                                    um_m_385(2, 0);
                                    um_l_378(2, 0);
                                    um_m_385(2, 1);
                                    um_l_378(2, 1);
                                    break;
                                case 2:
                                    um_m_385(3, 0);
                                    um_l_378(3, 0);
                                    um_m_385(3, 1);
                                    um_l_378(3, 1);
                                case 3:
                            }
                        }

                        if (um_j_362(0)) {
                            um_L_36(3);
                            newlyUnlockedDrivers = new int[]{3};
                        }
                    } else if (var2 == 1) {
                        if (!isCupCompleted(var3, 0)) {
                            switch (var3) {
                                case 0:
                                    um_M_38(3);
                                    um_M_38(4);
                                    newlyUnlockedTracks = new int[]{3, 4};
                                    um_m_385(1, 0);
                                    um_l_378(1, 0);
                                    um_m_385(1, 1);
                                    um_l_378(1, 1);
                                    break;
                                case 1:
                                    um_M_38(5);
                                    newlyUnlockedTracks = new int[]{5};
                                    um_m_385(2, 0);
                                    um_l_378(2, 0);
                                    um_m_385(2, 1);
                                    um_l_378(2, 1);
                                    break;
                                case 2:
                                    um_m_385(3, 0);
                                    um_l_378(3, 0);
                                    um_m_385(3, 1);
                                    um_l_378(3, 1);
                                case 3:
                            }
                        }

                        if (um_j_362(1)) {
                            byte var6 = 2;

                            for (int var7 = 0; var7 < u_ai_P.length; var7++) {
                                um_m_385(var7, 2);
                            }

                            var6 = 2;

                            for (int var8 = 0; var8 < u_ai_P.length; var8++) {
                                um_l_378(var8, 2);
                            }

                            um_N_40(2);
                            um_L_36(4);
                            newlyUnlockedDrivers = new int[]{4};
                        }
                    } else if (var2 == 2 && um_j_362(2)) {
                        um_L_36(5);
                        newlyUnlockedDrivers = new int[]{5};
                        u_z_J = true;
                    }

                    int var9 = var2;
                    short var10 = var3;
                    completedCupFlags = completedCupFlags | 1 << var9 * u_ai_P.length + var10;
                    saveGameData();
                }
            }

            u_z_I = true;
            int var11 = u_i_bL < 3 ? 6 : 7;
            boolean var12 = false;
            var2 = var11;
            boolean var13 = false;
            um_a_108(0, var2, var12, 0);
            setScreenTitle(199);
            um_u_418();
            k_z_Z = true;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            k_z_Z = true;
            um_g_336(frameDeltaFixed);
            boolean var15 = false;
            if (justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) {
                label129: {
                    if (u_z_I) {
                        u_z_I = false;
                        if (newlyUnlockedDrivers != null || newlyUnlockedTracks != null) {
                            break label129;
                        }
                    } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length
                        ? ++unlockedTrackMessageIndex < newlyUnlockedTracks.length || newlyUnlockedDrivers != null
                        : newlyUnlockedDrivers != null
                            && unlockedDriverMessageIndex < newlyUnlockedDrivers.length
                            && ++unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                        break label129;
                    }

                    var15 = true;
                }

                if (var15) {
                    if (u_z_J) {
                        u_z_J = false;
                        u_z_G = false;
                        pushOrRewindToState(37);
                    } else {
                        u_z_G = false;
                        pushOrRewindToState(u_i_bp);
                    }
                }
            }
        }

        if (var0 == 2) {
            if (k_z_Z | GameEngine.hasJustResumed) {
                AnimatedSprite sprite = menuSprites[4];
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_163(graphics, 0, 0, 0, 0, 0, 0);
                sprite = menuSprites[4];
                graphics = GameEngine.graphics;
                sprite.um_a_163(graphics, 1, 0, 0, 0, 0, 0);
                drawTitleBar();
                int var18 = DeviceConfig.screenHeight >> 1;
                if (u_z_I) {
                    if (u_i_bL < 3) {
                        menuSprites[29].um_a_70(u_i_bL);
                        sprite = menuSprites[29];
                        int var19 = GameEngine.k_i_fg % u_i_bW;
                        int var20 = DeviceConfig.screenHeight >> 1;
                        int screenCenterX2 = screenCenterX;
                        int var22 = var19;
                        Graphics graphics2 = GameEngine.graphics;
                        sprite.um_a_164(graphics2, 4, var22, screenCenterX2, var20, 0, 0, 0);
                    }

                    k_aok_a[1].um_a_70(1);
                    short[] shorts = k_aok_a[1].um_a_149(u_str_k, KIfc_i.k_i_a);
                    sprite = k_aok_a[1];
                    int var25 = DeviceConfig.screenWidth >> 1;
                    int var26 = var18 + 72;
                    int var27 = var25;
                    short[] shorts2 = shorts;
                    String text = u_str_k;
                    graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, text, shorts2, var27, var26, 0, -1, 17, -1);
                } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length) {
                    sprite = menuSprites[9];
                    int var30 = newlyUnlockedTracks[unlockedTrackMessageIndex];
                    int var31 = KIfc_r.k_i_fg;
                    int var32 = var30;
                    graphics = GameEngine.graphics;
                    sprite.um_a_163(graphics, var32, var31, 80, 0, 0, 0);
                    u_str_k = GameEngine.um_b_241(43)
                        + " "
                        + GameEngine.um_b_241(trackNameTextIds[newlyUnlockedTracks[unlockedTrackMessageIndex]][0])
                        + GameEngine.um_b_241(44);
                    k_aok_a[1].um_a_70(1);
                    short[] shorts3 = k_aok_a[1].um_a_149(u_str_k, KIfc_i.k_i_a);
                    sprite = k_aok_a[1];
                    int var34 = DeviceConfig.screenWidth >> 1;
                    int var35 = var18 + KIfc_r.k_i_fi;
                    int var36 = var34;
                    short[] shorts4 = shorts3;
                    String text2 = u_str_k;
                    graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, text2, shorts4, var36, var35, 0, -1, 17, -1);
                } else if (newlyUnlockedDrivers != null && unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                    sprite = menuSprites[60];
                    int var39 = newlyUnlockedDrivers[unlockedDriverMessageIndex] + 6;
                    int var40 = KIfc_r.k_i_fh;
                    int var41 = var39;
                    graphics = GameEngine.graphics;
                    sprite.um_a_163(graphics, var41, var40, 80, 0, 0, 0);
                    u_str_k = GameEngine.um_b_241(42) + " " + GameEngine.um_b_241(getDriverNameTextId(newlyUnlockedDrivers[unlockedDriverMessageIndex]));
                    k_aok_a[1].um_a_70(1);
                    short[] shorts5 = k_aok_a[1].um_a_149(u_str_k, KIfc_i.k_i_a);
                    sprite = k_aok_a[1];
                    int var43 = DeviceConfig.screenWidth >> 1;
                    int var44 = var18 + KIfc_r.k_i_fi;
                    int var45 = var43;
                    short[] shorts6 = shorts5;
                    String text3 = u_str_k;
                    graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, text3, shorts6, var45, var44, 0, -1, 17, -1);
                }

                k_aok_a[0].um_a_70(3);
                sprite = k_aok_a[0];
                String text4 = u_str_j;
                sprite.um_a_158(text4, null);
                int var49 = DeviceConfig.screenWidth - AnimatedSprite.textWidth - 4 >> 1;
                sprite = k_aok_a[0];
                int var50 = var18 - 79;
                String text5 = u_str_j;
                graphics = GameEngine.graphics;
                sprite.um_a_166(graphics, text5, var49, var50, 20, true);
            }

            if (um_i_351()) {
                k_aok_a[1].um_a_70(0);
                AnimatedSprite sprite2 = k_aok_a[1];
                Graphics graphics3 = GameEngine.graphics;
                String text6 = GameEngine.um_b_241(22);
                int var55 = DeviceConfig.screenWidth >> 1;
                int var56 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var57 = var55;
                String text7 = text6;
                Graphics g = graphics3;
                sprite2.um_a_166(g, text7, var57, var56, 17, true);
            }
        }
    }

    private static void km_ab_357(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_406();
            }

            um_af_222();
            um_c_283(3, -1);
            k_z_Y = true;
            um_u_418();
        }

        if (var0 == 3) {
            showOnDisplay();
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int var2;
            um_g_336(var2 = milliToFixed(GameEngine.k_i_fe));
            var2 = var2;
            boolean var3 = false;
            if (u_i_bY == 1) {
                if ((u_i_bZ += var2) >= u_i_bX) {
                    u_i_bY = 0;
                    if ((u_i_ca += 2) >= racers.length) {
                        var3 = true;
                    }
                }
            } else if (u_i_bY == 0) {
                int var4 = racers[u_i_ca].segmentIndex;
                int var5;
                if ((var5 = racers[u_i_ca].segmentProgress - cameraDistanceBehind) < 0) {
                    var5 += 1024;
                    if (--var4 < 0) {
                        var4 += segmentCount;
                    }
                }

                maybeCameraPreset = u_i_fr;
                previousCameraYaw = cameraYaw;
                um_c_288(-RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(50), var2), 0, false);
                cameraPitch = um_b_248(cameraPitch, segmentSlope[cameraSegment], var2 * 6);
                if (cameraSegment < var4 || cameraSegment == var4 && cameraProgress <= var5) {
                    cameraProgress = var5;
                    cameraSegment = var4;
                    u_i_bZ = 0;
                    u_i_bY = 1;
                }
            }

            if (var3 || justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11 || km_C_10() || um_r_407()) {
                um_g_335(41);
            }
        }

        if (var0 == 2) {
            um_a_186(false);
            if (um_i_351()) {
                k_aok_a[1].um_a_70(0);
                AnimatedSprite sprite = k_aok_a[1];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_241(50);
                int var9 = DeviceConfig.screenWidth >> 1;
                int var10 = DeviceConfig.screenHeight - 45;
                int var11 = var9;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_166(g, text2, var11, var10, 17, true);
            }

            if (u_i_bY == 1) {
                int[] ints = new int[4];

                for (int var15 = 1; var15 >= 0; var15--) {
                    var0 = racers[u_i_ca - var15].screenX;
                    int var16 = racers[u_i_ca - var15].screenY - GameEngine.fixedToInt(racers[u_i_ca - var15].spriteScale * 50);
                    int var17 = 0;
                    AnimatedSprite sprite2 = k_aok_a[1];
                    String text3 = racers[u_i_ca - var15].driverName;
                    sprite2.um_a_158(text3, null);
                    int textWidth = AnimatedSprite.textWidth;
                    menuSprites[61].um_a_111(10, 2, ints, 0);
                    if (ints[2] < textWidth) {
                        var17 = textWidth - ints[2];
                    }

                    menuSprites[61].um_a_111(10, 0, ints, 0);
                    textWidth = 0;
                    if (var0 + ints[0] + var17 + ints[2] > DeviceConfig.screenWidth) {
                        textWidth = var0 + ints[0] + var17 + ints[2] - DeviceConfig.screenWidth;
                    }

                    GameEngine.setTranslucentFillColor(-1150917018);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var0 - textWidth + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    menuSprites[61].um_a_111(10, 1, ints, 0);
                    GameEngine.graphics.setColor(0);
                    GameEngine.graphics.fillRect(var0 - textWidth + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    sprite2 = menuSprites[61];
                    int var21 = var16;
                    int var22 = var0;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_163(graphics2, 10, var22, var21, 0, 0, 0);
                    menuSprites[61].um_a_111(10, 2, ints, 0);
                    k_aok_a[1].um_a_70(0);
                    sprite2 = k_aok_a[1];
                    int var24 = var0 - textWidth + ints[0] + (var17 + ints[2] >> 1);
                    int var25 = var16 + ints[1];
                    textWidth = var24;
                    String text4 = racers[u_i_ca - var15].driverName;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite2.um_a_166(graphics3, text4, textWidth, var25, 17, true);
                }
            }
        }
    }

    private static void um_C_9(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_406();
            }

            if (!isRaceFinished) {
                boolean var1 = true;
                int var2 = k_i_ex;
                boolean var3 = false;
                um_a_108(0, var2, var1, 0);
            }

            um_P_44(0);
            um_c_283(3, -1);
            k_z_Y = true;
            um_u_418();
        }

        if (var0 == 3) {
            u_z_s = false;
        }

        if (var0 == 1) {
            int var4;
            boolean var5;
            var4 = GameEngine.getJustReleasedKey();
            int var6;
            um_g_336(var6 = milliToFixed(GameEngine.k_i_fe));
            var6 = var6;
            label58:
            if (introCameraPaths != null) {
                int var7 = introCameraPaths[introPathIndex].length / 4 - 1;
                if (introKeyframe < var7) {
                    var7 = um_I_26(introKeyframe + 1) - um_I_26(introKeyframe) << 10;
                    int var8 = um_K_32(introKeyframe + 1) - um_K_32(introKeyframe);
                    int var9 = um_J_29(introKeyframe + 1) - um_J_29(introKeyframe);
                    int var10 = um_L_35(introKeyframe + 1) - um_L_35(introKeyframe);
                    int var11 = cameraProgress + (cameraSegment - um_I_26(introKeyframe) << 10);
                    var10 = um_L_35(introKeyframe) + var10 * var11 / var7;
                    maybeCameraPreset = u_i_fr;
                    previousCameraYaw = cameraYaw;
                    um_c_288(RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(var10), var6), 0, false);
                    cameraPitch = um_b_248(cameraPitch, segmentSlope[cameraSegment], var6 * 6);
                    var11 = cameraProgress + (cameraSegment - um_I_26(introKeyframe) << 10);
                    cameraYawExtra = um_K_32(introKeyframe) + var8 * var11 / var7;
                    appliedCameraHeight = cameraHeight = um_J_29(introKeyframe) + var9 * var11 / var7;
                    if (cameraSegment >= um_I_26(introKeyframe + 1)) {
                        introKeyframe++;
                    }
                } else {
                    if (++introPathIndex >= introCameraPaths.length) {
                        var5 = true;
                        break label58;
                    }

                    um_P_44(introPathIndex);
                }

                var5 = false;
            } else {
                var5 = true;
            }

            if (var5 || var4 == 18 || var4 == 5 || var4 == 11 || km_C_10() || um_r_407()) {
                byte var12 = 0;
                if (raceEventType[var12] == 0) {
                    um_g_335(39);
                } else {
                    um_g_335(41);
                }
            }
        }

        if (var0 == 2) {
            um_a_186(false);
            if (um_i_351()) {
                k_aok_a[1].um_a_70(0);
                AnimatedSprite sprite = k_aok_a[1];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_241(50);
                int var16 = DeviceConfig.screenWidth >> 1;
                int var17 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var18 = var16;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_166(g, text2, var18, var17, 17, true);
            }
        }
    }

    private static void um_D_12(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_406();
            }

            cameraSegment = playerRacer.segmentIndex;
            if ((cameraProgress = playerRacer.segmentProgress - cameraDistanceBehind) < 0) {
                cameraProgress += 1024;
                if (--cameraSegment < 0) {
                    cameraSegment = cameraSegment + segmentCount;
                }
            }

            cameraYaw = 0;
            previousCameraYaw = 0;
            backgroundYawAccum = 0;
            cameraYawExtra = 0;
            cameraLateral = playerRacer.lateralPosition;
            RaceEntity.u_i_C = 0;
            RaceEntity.u_i_D = 0;
            cameraPitch = segmentSlope[cameraSegment];
            byte var1 = 0;
            if (raceEventType[var1] == 10) {
                cameraYaw = (cameraYaw = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360)
                    + (segmentCurve[playerRacer.segmentIndex] * (1024 - playerRacer.segmentProgress) >> 10);
                cameraLateral = playerRacer.lateralPosition - GameEngine.fixedToInt(GameEngine.tan(cameraYaw) * cameraDistanceBehind);
                RaceEntity.u_i_C = -4;
                previousCameraYaw = cameraYaw;
            }

            um_ae_221();
            isFireHeldAtStart = -1;
            um_c_283(4, -1);
            u_j_b = u_j_a = System.currentTimeMillis();
            u_i_bt = 0;
            k_z_Y = false;
            startBoostCharge = 0;
        }

        if (var0 == 1) {
            um_ap_232();
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int raceStartPhase2 = raceStartPhase;
            um_Q_46(frameDeltaFixed);
            if (k_z_L) {
                startBoostCharge = startBoostCharge + milliToFixed(GameEngine.k_i_fe);
                playerRacer.boostTimer = startBoostCharge << 1;
                if (startBoostCharge > START_BOOST_MAX_CHARGE) {
                    startBoostCharge = START_BOOST_MAX_CHARGE;
                    k_z_L = false;
                }
            }

            switch (raceStartPhase) {
                case 0:
                    k_z_L = false;
                    um_R_48(1);
                    if (!um_n_390(2)) {
                        um_T_52(1);
                    }
                    break;
                case 1:
                    if (um_n_390(2)) {
                        byte var4 = 0;
                        if (raceEventType[var4] == 11) {
                            um_R_48(2);
                        } else {
                            um_R_48(3);
                        }
                    }
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                    if ((countdownTimerMs = countdownTimerMs - GameEngine.k_i_fe) > 0) {
                        break;
                    }

                    countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.k_i_fe;
                    countdownTimerMs = 0;
                    if (!isSoundPlaying(0) || countdownSoundTimerMs < 0) {
                        um_R_48(raceStartPhase + 1);
                    }
                    break;
                case 6:
                    if ((countdownTimerMs = countdownTimerMs - GameEngine.k_i_fe) <= 0) {
                        countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.k_i_fe;
                        countdownTimerMs = 0;
                        if (!isSoundPlaying(0) || countdownSoundTimerMs < 0) {
                            um_R_48(raceStartPhase + 1);
                        }
                    } else {
                        if (k_z_L) {
                            break;
                        }

                        if (!GameEngine.isKeyHeld(5) && !GameEngine.isKeyHeld(11)) {
                            int var5 = RaceEntity.k_ok_a.um_f_325(5);
                            int var6 = RaceEntity.k_ok_a.um_g_334(5);
                            int var7 = DeviceConfig.screenWidth - var5 >> 1;
                            int var8 = DeviceConfig.screenHeight - var6;
                            if (!um_b_252(var7, var8, var5, var6)) {
                                break;
                            }
                        }

                        if (!k_z_L) {
                            um_a_83(5000, 0, 1, 1);
                        }

                        playerRacer.boostTimer = 4096;
                        k_z_L = true;
                    }
                    break;
                case 7:
                    k_z_L = false;
                    um_g_335(42);
            }

            if (raceStartPhase != raceStartPhase2 && raceStartPhase >= 2 && raceStartPhase <= 6) {
                if (raceStartPhase < 6) {
                    um_a_108(0, 9, false, 15);
                } else {
                    um_a_108(0, 8, false, 15);
                }
            }

            if (justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) {
                isFireHeldAtStart = 0;
            }

            if (justReleasedKey == 18 || GameEngine.hasJustResumed && !k_z_Y) {
                k_z_Y = true;
                u_i_bT = 0;
                um_g_335(33);
            }

            km_H_29();
        }

        if (var0 == 2) {
            um_ad_220();
            if (selectedEventCategory == 6) {
                km_aH_327();
            }
        }
    }

    private static void um_E_15(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_406();
            }

            um_c_283(isRaceFinished ? -1 : 4, -1);
            k_z_Y = false;
            if ((previousGameState == 41 || u_z_s || u_i_bc > -1 && u_i_bc < 8) && !isRaceFinished) {
                if (playerRacer.powerState != 32) {
                    boolean var1 = true;
                    int var2 = k_i_ex;
                    boolean var3 = false;
                    um_a_108(0, var2, var1, 0);
                } else {
                    boolean var4 = true;
                    byte var5 = 4;
                    boolean var6 = false;
                    um_a_108(0, var5, var4, 0);
                }
            }
        }

        if (var0 == 1) {
            int var7;
            boolean var8;
            label971: {
                um_ap_232();
                int var9 = var7 = GameEngine.getJustReleasedKey();
                if (areCheatsEnabled || areDebugKeysEnabled) {
                    if (var9 == 5) {
                        var9 = 11;
                    } else if (var9 == 1) {
                        var9 = 8;
                    } else if (var9 == 2) {
                        var9 = 14;
                    } else if (var9 == 3) {
                        var9 = 10;
                    } else if (var9 == 4) {
                        var9 = 12;
                    }

                    if (var9 == 17) {
                        isInstantFinishArmed = !isInstantFinishArmed;
                    } else {
                        if (u_z_G && var9 == 16) {
                            u_z_H = (u_i_bL = u_i_bK) == 0;
                            um_a_76(4, 38);
                            pushOrRewindToState(4);
                            var8 = true;
                            break label971;
                        }

                        if (isInstantFinishArmed && var9 >= 7 && var9 <= 15) {
                            playerRacer.lap = lapCount;
                            byte var10 = 0;
                            switch (raceEventType[var10]) {
                                case 0:
                                case 1:
                                case 3:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                    u_z_an = playerRacer.racePosition < 3;
                                    break;
                                case 2:
                                case 11:
                                    u_z_an = playerRacer.racePosition == 0;
                                case 4:
                                case 5:
                                case 6:
                            }

                            isRaceFinished = true;
                            um_O_41();
                            isInstantFinishArmed = false;
                            var8 = true;
                            break label971;
                        }
                    }
                }

                var8 = false;
            }

            if (var8) {
                return;
            }

            if (um_a_84(0, 0, 60, 60)) {
                k_i_dm++;
            }

            if (um_a_84(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight) && !um_b_252(0, 0, 60, 60)) {
                k_i_dm = 0;
            }

            if (k_i_dm >= 5) {
                playerRacer.lap = lapCount;
                byte var11 = 0;
                switch (raceEventType[var11]) {
                    case 0:
                    case 1:
                    case 3:
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                        u_z_an = playerRacer.racePosition < 3;
                        break;
                    case 2:
                    case 11:
                        u_z_an = playerRacer.racePosition == 0;
                    case 4:
                    case 5:
                    case 6:
                }

                isRaceFinished = true;
                um_O_41();
                isInstantFinishArmed = false;
                k_i_dm = 0;
                var8 = true;
            } else {
                var8 = false;
            }

            if (var8) {
                return;
            }

            if (isRaceFinished) {
                um_c_283(-1, -1);
            }

            frameDeltaFixed = milliToFixed(GameEngine.k_i_fe);
            if (!isRaceFinished) {
                int var12 = 0;
                label864:
                switch (raceEventType[var12]) {
                    case 0:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            u_z_an = playerRacer.racePosition < 3;
                        }
                        break;
                    case 1:
                        int frameDeltaFixed2 = frameDeltaFixed;
                        RaceEntity playerRacer2 = playerRacer;
                        int var15 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
                        if (hasNoRecordYet) {
                            u_i_cb = timeAttackTime;
                        }

                        if (var15 >= timeAttackZoneEnd) {
                            isRaceFinished = true;
                            if (u_z_an = timeAttackTime <= timeAttackMedalTimes[2]) {
                                for (int var16 = 0; var16 < timeAttackMedalTimes.length; var16++) {
                                    if (timeAttackTime <= timeAttackMedalTimes[var16]) {
                                        playerRacer2.racePosition = var16;
                                        insertTimeAttackRecord(var16, timeAttackTime);
                                        um_o_392();
                                        break;
                                    }
                                }
                            }

                            if (hasNoRecordYet) {
                                u_z_an = true;
                                playerRacer2.racePosition = 0;
                                insertTimeAttackRecord(0, timeAttackTime);
                                um_o_392();
                            }
                        } else {
                            timeAttackTime += frameDeltaFixed2;
                        }
                        break;
                    case 2:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            byte var17 = 0;
                            int[][] ints = eventParams[raceTrackIndex[var17]];
                            var17 = 0;
                            u_z_an = playerRacer.ringCount >= ints[raceVariantIndex[var17]][1];
                        }
                        break;
                    case 3:
                        int frameDeltaFixed3 = frameDeltaFixed;
                        RaceEntity playerRacer3 = playerRacer;
                        int var21;
                        if ((var21 = playerRacer.segmentIndex + playerRacer3.lap * segmentCount) >= driftZoneEnd) {
                            isRaceFinished = true;
                            u_z_an = false;
                            playerRacer3.racePosition = 3;

                            for (int var22 = 0; var22 < driftMedalScores.length; var22++) {
                                if (driftScore >= driftMedalScores[var22]) {
                                    playerRacer3.racePosition = var22;
                                    u_z_an = true;
                                    break label864;
                                }
                            }
                        } else if (playerRacer3.driftDirection != 0 && playerRacer3.speed != 0) {
                            driftScore += frameDeltaFixed3 / 10;
                        }
                        break;
                    case 4:
                        int frameDeltaFixed4 = frameDeltaFixed;
                        RaceEntity playerRacer4 = playerRacer;
                        if (hasNoRecordYet) {
                            u_i_cb = stopAndGoTime;
                        }

                        if (playerRacer4.lap > lapCount) {
                            isRaceFinished = true;
                            u_z_an = false;
                            playerRacer4.racePosition = 3;
                            if (stopAndGoTime <= stopAndGoBestScore || hasNoRecordYet) {
                                u_z_an = true;
                                playerRacer4.racePosition = 0;
                                u_ai_v[u_as_a[12]] = stopAndGoTime;
                                um_n_386();
                            }
                        } else {
                            stopAndGoPhaseTimer -= frameDeltaFixed4;
                            switch (stopAndGoLightFrame) {
                                case 0:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_k_371(1, stopAndGoPhaseTime1);
                                    }
                                    break;
                                case 1:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_k_371(2, stopAndGoPhaseTime2);
                                    }
                                    break;
                                case 2:
                                    if (playerRacer4.speed != 0 && !isStopAndGoPenaltyActive) {
                                        isStopAndGoPenaltyActive = true;
                                        stopAndGoTime = stopAndGoTime + STOP_AND_GO_PENALTY_TIME;
                                        stopAndGoViolationCount++;
                                        playerRacer4.applyHit(16384, playerRacer4.speed, null);
                                        um_k_371(2, STOP_AND_GO_PENALTY_COOLDOWN);
                                    }

                                    if (stopAndGoPhaseTimer <= 0) {
                                        if (!isStopAndGoPenaltyActive) {
                                            playerRacer.u_i_L = 2;
                                            playerRacer.itemUsesLeft = 1;
                                        }

                                        isStopAndGoPenaltyActive = false;
                                        um_k_371(0, stopAndGoPhaseTime2);
                                    }
                            }

                            stopAndGoTime += frameDeltaFixed4;
                        }
                        break;
                    case 5:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            if (hasNoRecordYet) {
                                lastButNotLeastBestScore = lastButNotLeastScore;
                            }

                            if (playerRacer.racePosition == 0) {
                                if (lastButNotLeastScore > u_ai_w[u_as_a[12]]) {
                                    u_ai_w[u_as_a[12]] = lastButNotLeastScore;
                                    um_n_386();
                                }

                                u_z_an = true;
                            } else {
                                u_z_an = false;
                            }
                        } else if (System.currentTimeMillis() - lastButNotLeastTickMs > 1000L && playerRacer.lap != 0) {
                            lastButNotLeastTickMs = System.currentTimeMillis();
                            lastButNotLeastScore = lastButNotLeastScore + LAST_BUT_NOT_LEAST_POINTS_BY_POSITION[playerRacer.racePosition];
                        }
                        break;
                    case 6:
                        int frameDeltaFixed5 = frameDeltaFixed;
                        if (tutorialStep <= 9) {
                            if (isFireHeldAtStart > 0) {
                                if ((isFireHeldAtStart -= frameDeltaFixed5 << 8) < 0) {
                                    tutorialStep++;
                                    isFireHeldAtStart = 0;
                                    tutorialRingBase = playerRacer.ringCount = 0;
                                }
                            } else if ((var12 = GameEngine.getJustPressedKey()) != 17 && !um_r_407()) {
                                switch (tutorialStep) {
                                    case 0:
                                        if (var12 == 10 || var12 == 3 || km_b_408()) {
                                            isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                        }
                                        break;
                                    case 1:
                                        if (var12 == 12 || var12 == 4 || km_e_570()) {
                                            isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                        }
                                        break;
                                    case 2:
                                        if (playerRacer.speed == 0) {
                                            isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                        }
                                        break;
                                    case 3:
                                        if (var12 == 6 || um_a_63()) {
                                            isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                        }
                                        break;
                                    case 4:
                                        if (playerRacer.itemRouletteTimer > 0) {
                                            isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                        }
                                        break;
                                    case 5:
                                    case 6:
                                        if (isFireHeldAtStart == 0) {
                                            playerRacer.trailingItemKind = 4;
                                            playerRacer.trailingItemCount = 1;
                                        }
                                        break;
                                    case 7:
                                        playerRacer.consumeTrailingItem(false);
                                        if (playerRacer.ringCount >= 10) {
                                            isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                        }
                                    case 8:
                                    case 9:
                                }
                            } else {
                                um_a_76(4, 17);
                                pushOrRewindToState(4);
                            }
                        }
                        break;
                    case 7:
                        int frameDeltaFixed6 = frameDeltaFixed;
                        RaceEntity playerRacer5 = playerRacer;
                        int var28 = playerRacer.segmentIndex + playerRacer5.lap * segmentCount;
                        if ((playerRacer5.u_i_y == 0 || playerRacer5.u_i_y == 3) && !playerRacer5.u_z_c) {
                            if (k_i_bi > k_ai_T[2]) {
                                k_i_bi = k_ai_T[2];
                                isRaceFinished = true;
                                u_z_an = false;
                                playerRacer5.racePosition = 3;
                            } else if (var28 >= k_i_bh) {
                                isRaceFinished = true;
                                u_z_an = true;

                                for (int var29 = 0; var29 < k_ai_T.length; var29++) {
                                    if (k_i_bi <= k_ai_T[var29]) {
                                        playerRacer5.racePosition = var29;
                                        break label864;
                                    }
                                }
                            } else {
                                k_i_bi += frameDeltaFixed6;
                            }
                        } else {
                            isRaceFinished = true;
                            u_z_an = false;
                            playerRacer5.racePosition = 3;
                        }
                        break;
                    case 8:
                        int frameDeltaFixed7 = frameDeltaFixed;
                        RaceEntity playerRacer6 = playerRacer;
                        int var32 = playerRacer.segmentIndex + playerRacer6.lap * segmentCount;
                        if (k_i_bf > k_ai_S[2] || playerRacer6.u_i_y == 2) {
                            k_i_bf = k_ai_S[2];
                            isRaceFinished = true;
                            u_z_an = false;
                            playerRacer6.racePosition = 3;
                        } else if (var32 >= k_i_be + 2) {
                            isRaceFinished = true;
                            u_z_an = false;
                            playerRacer6.racePosition = 3;
                        } else if (var32 >= k_i_be && var32 < k_i_be + 2 && playerRacer6.speed == 0) {
                            isRaceFinished = true;
                            u_z_an = true;

                            for (int var33 = 0; var33 < k_ai_S.length; var33++) {
                                if (k_i_bf <= k_ai_S[var33]) {
                                    playerRacer6.racePosition = var33;
                                    break label864;
                                }
                            }
                        } else {
                            k_i_bf += frameDeltaFixed7;
                        }
                        break;
                    case 9:
                        int frameDeltaFixed8 = frameDeltaFixed;
                        RaceEntity playerRacer7 = playerRacer;
                        int var36 = playerRacer.segmentIndex + playerRacer7.lap * segmentCount;
                        if ((playerRacer7.u_i_y == 0 || playerRacer7.u_i_y == 3) && !playerRacer7.u_z_c) {
                            if (maybeEventTimerEvent9 > medalTimesEvent9[2]) {
                                maybeEventTimerEvent9 = medalTimesEvent9[2];
                                isRaceFinished = true;
                                u_z_an = false;
                                playerRacer7.racePosition = 3;
                            } else if (var36 >= eventZoneEndEvent9) {
                                isRaceFinished = true;
                                u_z_an = true;

                                for (int var37 = 0; var37 < medalTimesEvent9.length; var37++) {
                                    if (maybeEventTimerEvent9 <= medalTimesEvent9[var37]) {
                                        playerRacer7.racePosition = var37;
                                        break label864;
                                    }
                                }
                            } else {
                                maybeEventTimerEvent9 += frameDeltaFixed8;
                            }
                        } else {
                            isRaceFinished = true;
                            u_z_an = false;
                            playerRacer7.racePosition = 3;
                        }
                        break;
                    case 10:
                        int frameDeltaFixed9 = frameDeltaFixed;
                        RaceEntity playerRacer8 = playerRacer;
                        if (eventTimerEvent10 > medalTimesEvent10[2]) {
                            k_i_bf = medalTimesEvent10[2];
                            isRaceFinished = true;
                            u_z_an = false;
                            playerRacer8.racePosition = 3;
                        } else {
                            eventTimerEvent10 += frameDeltaFixed9;
                        }
                        break;
                    case 11:
                        RaceEntity playerRacer9 = playerRacer;
                        if ((var12 = playerRacer.segmentIndex + playerRacer9.lap * segmentCount) >= eventZoneEndEvent11) {
                            isRaceFinished = true;
                            u_z_an = playerRacer.racePosition == 0;
                        }
                }

                if (isRaceFinished) {
                    um_O_41();
                }
            }

            if (isRaceFinished) {
                if (playerRacer.previousLap != playerRacer.lap && playerRacer.previousLap == lapCount) {
                    for (int var41 = 0; var41 < racers.length; var41++) {
                        RaceEntity racer;
                        if ((racer = racers[var41]).lap <= lapCount) {
                            int var43 = GameEngine.fixedDivide(
                                RaceEntity.trackUnitsToMeters(
                                        ((lapCount - racer.lap + 1) * segmentCount - racer.segmentIndex + 1 << 10) - racer.segmentProgress
                                    )
                                    << DeviceConfig.fixedPointShift,
                                kmhToFixedMetersPerSecond(200)
                            );
                            k_ai_aV[racers[var41].racerId] = k_ai_aV[racers[var41].racerId] + var43;
                        }

                        k_ai_aV[racers[var41].racerId] = k_ai_aV[racers[var41].racerId] + racers[var41].racePosition * 50;
                    }
                }
            } else {
                for (int var44 = 0; var44 < racers.length; var44++) {
                    int var45 = racers[var44].lap;
                    if (racers[var44].lap <= lapCount) {
                        k_ai_aV[racers[var44].racerId] = k_ai_aV[racers[var44].racerId] + frameDeltaFixed;
                    }
                }

                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (lap > lapCount) {
                    lap = lapCount;
                }

                u_ai_bc[lap - 1] = u_ai_bc[lap - 1] + frameDeltaFixed;
            }

            if (!isRaceFinished && playerRacer.previousLap != playerRacer.lap && playerRacer.lap > 1) {
                int var47;
                if ((var47 = playerRacer.lap - 2) >= lapCount) {
                    var47 = lapCount - 1;
                }

                int var48 = u_ai_bc[var47];
                u_i_fs = RaceHudLayout.k_i_g;
                if (u_i_fu > var48) {
                    u_i_fu = var48;
                }
            }

            int frameDeltaFixed10 = frameDeltaFixed;
            int var50 = milliToFixed(100);
            if (frameDeltaFixed10 > var50) {
                frameDeltaFixed10 = var50;
            }

            var50 = playerRacer.segmentIndex;
            isSharpCurveAhead = false;
            if (segmentCurve[var50] != 0) {
                int var51;
                if ((var51 = getCurveRunSum(var50)) < 0) {
                    var51 = -var51;
                }

                if (var51 > SHARP_CURVE_ANGLE) {
                    isSharpCurveAhead = true;
                }
            }

            var50 = frameDeltaFixed10;
            playerRacer.um_c_280(var50);
            int var52 = playerRacer.lap - 1 < 0 ? 0 : (playerRacer.lap - 1) * segmentCount + playerRacer.segmentIndex;
            int var53 = k_i_ev;
            if (var52 <= 20) {
                k_i_ev = 0;
            } else if (var52 <= totalSegments / 3) {
                k_i_ev = 1;
            } else if (var52 <= (totalSegments << 1) / 3) {
                k_i_ev = 2;
            } else {
                k_i_ev = 3;
            }

            if (k_i_ev != var53) {
                k_j_b = -1L;
            }

            if (k_i_ev != 0) {
                for (int var54 = 0; var54 < racers.length - 1; var54++) {
                    RaceEntity racer2;
                    if ((racer2 = racers[var54]) != playerRacer) {
                        if (racer2.aiPaceMode == 2 && racer2.racePosition > playerRacer.racePosition) {
                            racer2.um_e_316(4);
                        }

                        if (racer2.aiPaceMode == 3 && racer2.racePosition < playerRacer.racePosition) {
                            racer2.um_e_316(4);
                        }
                    }
                }
            }

            label730: {
                switch (k_i_ev) {
                    case 0:
                        if (k_j_b < 0L) {
                            k_j_b = GameEngine.k_i_ff;
                            k_i_ew = playerRacer.racePosition;
                            um_O_42(1);
                        } else if (GameEngine.k_i_ff - k_j_b > 3500L) {
                            k_i_ew = playerRacer.racePosition;
                            k_j_b = GameEngine.k_i_ff;
                        }
                        break label730;
                    case 1:
                        if (k_j_b >= 0L) {
                            if (GameEngine.k_i_ff - k_j_b <= 3500L) {
                                break label730;
                            }

                            if (playerRacer.racePosition >= k_i_ew && playerRacer.racePosition != 0) {
                                if (playerRacer.racePosition > k_i_ew || playerRacer.racePosition == racers.length - 1) {
                                    assignSlowDownToRacerAhead();
                                }
                            } else {
                                assignCatchUpToRacerBehind();
                            }

                            k_i_ew = playerRacer.racePosition;
                            k_j_b = GameEngine.k_i_ff;
                            break label730;
                        }

                        k_i_ew = playerRacer.racePosition;
                        k_j_b = GameEngine.k_i_ff;
                        break;
                    case 2:
                        if (k_j_b < 0L) {
                            k_j_b = GameEngine.k_i_ff;
                            k_i_ew = playerRacer.racePosition;
                            break label730;
                        }

                        if (GameEngine.k_i_ff - k_j_b <= 2500L) {
                            break label730;
                        }

                        if (playerRacer.racePosition >= k_i_ew && playerRacer.racePosition != 0) {
                            assignSlowDownToRacerAhead();
                        } else {
                            assignCatchUpToRacerBehind();
                        }

                        k_i_ew = playerRacer.racePosition;
                        k_j_b = GameEngine.k_i_ff;
                        break label730;
                    case 3:
                        if (k_j_b >= 0L) {
                            if (GameEngine.k_i_ff - k_j_b > 1500L) {
                                if (playerRacer.racePosition == racers.length - 1) {
                                    assignSlowDownToRacerAhead();
                                    break label730;
                                }
                                break;
                            }
                        } else {
                            k_j_b = GameEngine.k_i_ff;
                            k_i_ew = playerRacer.racePosition;
                        }
                    default:
                        break label730;
                }

                um_O_42(4);
            }

            for (int var56 = 0; var56 < racers.length; var56++) {
                if (racers[var56] != playerRacer) {
                    racers[var56].um_c_280(var50);
                }
            }

            RaceEffects.maybeSpawnTimedEvent();
            RaceEntity[] itemProjectiles2 = itemProjectiles;

            for (int var58 = 0; var58 < itemProjectiles2.length; var58++) {
                if (itemProjectiles2[var58].isActive) {
                    itemProjectiles2[var58].um_d_300(var50);
                    if (itemProjectiles2[var58].u_i_L != 11) {
                        itemProjectiles2[var58].um_a_70(var50);
                    }
                }
            }

            itemProjectiles2 = itemProjectiles;

            for (int var59 = 0; var59 < itemProjectiles2.length; var59++) {
                if (itemProjectiles2[var59].isActive && itemProjectiles2[var59].u_i_A == 0) {
                    if (itemProjectiles2[var59].u_i_L != 11) {
                        itemProjectiles2[var59].um_a_186(false);
                    }

                    for (int var60 = 0; var60 < racers.length; var60++) {
                        RaceEntity racer3 = itemProjectiles2[var59];
                        RaceEntity racer4 = racers[var60];
                        if (Math.abs(racer3.segmentIndex - racer4.segmentIndex) <= 1 && itemProjectiles2[var59].k_i_aL != racers[var60].racerId) {
                            var52 = racers[var60].hitboxWidths[5] + itemProjectiles2[var59].hitboxWidths[5];
                            var53 = Math.abs(var53 = itemProjectiles2[var59].lateralPosition - racers[var60].lateralPosition);
                            if (itemProjectiles2[var59].u_i_L == 3
                                && itemProjectiles2[var59].projectileTargetId == racers[var60].racerId
                                && (var53 < var52 || itemProjectiles2[var59].projectileDirection != 0)) {
                                if (itemProjectiles2[var59].projectileDirection != 0) {
                                    playerRacer.u_i_J = 100 << DeviceConfig.fixedPointShift;
                                }

                                if (itemProjectiles2[var59].k_i_aL == playerRacer.racerId) {
                                    u_z_t = true;
                                    um_a_108(0, 11, false, 0);
                                }

                                if (selectedEventCategory == 6) {
                                    if (tutorialStep == 5 || tutorialStep == 6) {
                                        racers[var60].applyHit(16384, 0, null);
                                        if (!racers[var60].u_z_k) {
                                            racers[var60].u_z_k = true;
                                            racers[var60].heightAboveGround = 0;
                                            racers[var60].u_i_at = 6;
                                        }

                                        if (tutorialStep == 5 && itemProjectiles2[var59].projectileDirection == 0
                                            || tutorialStep == 6 && itemProjectiles2[var59].projectileDirection != 0) {
                                            isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                        }
                                    }
                                } else if (racers[var60].powerState != 1 && racers[var60].powerState != 32 && racers[var60].powerState != 4) {
                                    racers[var60].applyHit(16384, 0, null);
                                    racers[var60].u_oo_f.um_a_83(33, 0, 4200, 1);
                                    if (!racers[var60].u_z_k) {
                                        racers[var60].u_z_k = true;
                                        racers[var60].heightAboveGround = 0;
                                        racers[var60].u_i_at = 6;
                                    }
                                }

                                itemProjectiles2[var59].deactivate();
                                break;
                            }

                            if ((itemProjectiles2[var59].u_i_L == 6 || itemProjectiles2[var59].u_i_L == 0) && var53 < var52) {
                                if (racers[var60].powerState != 1 && racers[var60].powerState != 32 && racers[var60].powerState != 4) {
                                    if (racers[var60].trailingItemKind != -1) {
                                        racers[var60].consumeTrailingItem(true);
                                    } else {
                                        racers[var60].applyHit(16384, 0, null);
                                        if (!racers[var60].u_z_k) {
                                            racers[var60].u_z_k = true;
                                            racers[var60].heightAboveGround = 0;
                                            racers[var60].u_i_at = 6;
                                        }
                                    }

                                    if (itemProjectiles2[var59].k_i_aL == playerRacer.racerId) {
                                        um_a_108(0, 11, false, 0);
                                    }
                                }

                                itemProjectiles2[var59].deactivate();
                                break;
                            }
                        }
                    }
                }
            }

            RaceEffects.updateEffects(frameDeltaFixed10);
            RaceEffects.togglePopupHeight();
            if (!isRaceFinished) {
                int var63 = 0;
                if (raceEventType[var63] != 10) {
                    int lastKnownSegment = RaceEntity.lastKnownSegment;
                    int lastKnownLateral = RaceEntity.lastKnownLateral;
                    var63 = RaceEntity.lastKnownProgress;
                    if (lastKnownLateral != playerRacer.lateralPosition || var63 != playerRacer.segmentProgress) {
                        var52 = playerRacer.lateralPosition - lastKnownLateral;
                        var53 = playerRacer.segmentProgress - var63 + (playerRacer.segmentIndex - lastKnownSegment << 10);
                        playerRacer.correctPosition(lastKnownSegment, lastKnownLateral, var63, var52, var53);
                    }

                    um_a_70(frameDeltaFixed10);
                    playerRacer.updateSteerLean();
                }
            }

            if (!isRaceFinished) {
                sortRacePositions();
            }

            RaceEntity racerAtPosition = RaceEntity.getRacerAtPosition(playerRacer.racePosition - 1);
            boolean isSlipstreaming = playerRacer.isSlipstreaming;
            playerRacer.isSlipstreaming = false;
            if (racerAtPosition != null) {
                var50 = Math.abs(var50 = playerRacer.lateralPosition - racerAtPosition.lateralPosition);
                var52 = RaceEntity.getSegmentDistance(racerAtPosition.segmentIndex, racerAtPosition.segmentProgress, playerRacer.segmentIndex, playerRacer.segmentProgress);
                var53 = playerRacer.hitboxWidths[5];
                if (var52 > 0 && var52 < RaceEntity.k_i_aR && var50 < var53) {
                    playerRacer.isSlipstreaming = true;
                    if (isSlipstreaming != playerRacer.isSlipstreaming) {
                        RaceEntity.u_oo_a.um_a_83(57, 0, 1000, -1);
                    }

                    RaceEntity.u_oo_a.um_a_70(frameDeltaFixed);
                }
            }

            um_P_43();
            um_Q_46(frameDeltaFixed10);
            um_U_54(frameDeltaFixed);
            randomizeSpeedLines();
            if (isRaceFinished) {
                label618: {
                    playerRacer.headingAngle = 0;
                    k_z_D = false;
                    k_z_C = false;
                    byte var68 = 0;
                    switch (raceEventType[var68]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            k_i_bc = k_i_bc + frameDeltaFixed;
                        case 2:
                        case 3:
                            k_z_C = true;
                            k_ow_a.um_a_70(50);
                            if (!k_ow_a.isAnimationFinished()) {
                                break label618;
                            }
                            break;
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            if (playerRacer.speed == 0 && maybeBoostCameraLag == 0) {
                                k_z_C = true;
                                if (u_z_an) {
                                    k_ow_a.um_a_70(50);
                                    if (!k_ow_a.isAnimationFinished()) {
                                        break label618;
                                    }
                                }
                                break;
                            }
                        default:
                            break label618;
                    }

                    k_z_D = true;
                }

                frameDeltaFixed10 = GameEngine.getJustReleasedKey();
                um_g_336(milliToFixed(GameEngine.k_i_fe));
                if ((
                        frameDeltaFixed10 == 5
                            || frameDeltaFixed10 == 11
                            || k_i_bc > k_i_bb && selectedEventCategory == 0
                            || (k_i_cY != -1 || k_i_cZ != -1)
                                && (
                                    k_i_cY >= k_i_cW && k_i_cY <= k_i_cU - k_i_cX && k_i_cZ > k_i_cV - 21 && k_i_cZ < k_i_cV
                                        || k_i_cZ >= 0 && k_i_cZ <= k_i_cV - 21
                                )
                    )
                    && k_z_D) {
                    k_i_cm = 0;
                    byte var69 = 0;
                    switch (raceEventType[var69]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            um_g_335(43);
                            break;
                        case 2:
                        case 3:
                            pushOrRewindToState(36);
                            break;
                        case 6:
                            um_a_76(4, 6);
                            pushOrRewindToState(4);
                            break;
                        default:
                            um_a_76(4, 38);
                            pushOrRewindToState(4);
                    }
                }
            }

            if ((var7 == 18 || GameEngine.hasJustResumed && !k_z_Y) && !isRaceFinished) {
                k_z_Y = true;
                u_i_bT = 0;
                um_g_335(33);
            }
        }

        if (var0 == 2) {
            um_q_402();
        }
    }

    private static void drawScoreResult() {
        if (playerRacer.racePosition != 0) {
            GameEngine.setTranslucentFillColor(Integer.MIN_VALUE);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            AnimatedSprite sprite = menuSprites[14];
            int var1 = RaceHudLayout.LOSE_PICTURE_Y;
            int var2 = RaceHudLayout.LOSE_PICTURE_X;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 13, var2, var1, 0, 0, 0);
        } else {
            int[] ints = new int[4];
            menuSprites[3].um_a_111(3, 0, ints, 0);
            int var5 = DeviceConfig.screenWidth - menuSprites[3].um_f_325(0) >> 1;
            int var6 = ints[2];
            int var7 = DeviceConfig.screenHeight - ints[3] >> 1;

            for (int var8 = 0; var8 < 2; var8++) {
                if (var8 % 2 == 0) {
                    GameEngine.setTranslucentFillColor(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var5 + ints[0], var7 + ints[1], var6, 35);
                } else {
                    GameEngine.setTranslucentFillColor(-2130706433);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var5 + ints[0], var7 + ints[1] + 35, var6, 35);
                }
            }

            AnimatedSprite sprite2 = menuSprites[3];
            Graphics graphics2 = GameEngine.graphics;
            sprite2.um_a_163(graphics2, 3, var5, var7, 0, 0, 0);
            k_aok_a[2].um_a_70(1);
            sprite2 = k_aok_a[2];
            Graphics graphics3 = GameEngine.graphics;
            String text = GameEngine.um_b_241(54);
            int var13 = DeviceConfig.screenWidth >> 1;
            int var14 = var7 + 4;
            int var15 = var13;
            String text2 = text;
            Graphics g = graphics3;
            sprite2.um_a_166(g, text2, var15, var14, 17, true);
            var6 = RaceResultsLayout.FIRST_ROW_Y;
            int var18 = RaceResultsLayout.PORTRAIT_X;

            for (int var19 = 0; var19 < 1; var19++) {
                int var20 = var7 + var6;
                var14 = playerRacer.characterType;
                sprite2 = menuSprites[60];
                graphics3 = GameEngine.graphics;
                int var21 = var5 + 4;
                int var22 = var20 + 20 - (menuSprites[60].um_g_334(var14) >> 1);
                int var23 = var21;
                Graphics g2 = graphics3;
                sprite2.um_a_163(g2, var14, var23, var22, 0, 0, 0);
                char var25 = GameEngine.um_b_241(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var25, false);
                k_aok_a[0].um_a_70(3);
                sprite2 = k_aok_a[0];
                graphics3 = GameEngine.graphics;
                text = numberBuffer.toString();
                var13 = var5 + var18 + 110;
                var23 = var20 + 8;
                int var26 = var13;
                String text3 = text;
                Graphics g3 = graphics3;
                sprite2.um_a_166(g3, text3, var26, var23, 20, true);
            }

            int var29 = var7 + var6 + 35;
            sprite2 = k_aok_a[1];
            graphics3 = GameEngine.graphics;
            text = GameEngine.um_b_241(49);
            var13 = var5 + 4;
            int var30 = var29 + 8 + 2;
            var14 = var13;
            String text4 = text;
            Graphics g4 = graphics3;
            sprite2.um_a_166(g4, text4, var14, var30, 20, true);
            char var33 = GameEngine.um_b_241(81).toCharArray()[0];
            formatThousands(lastButNotLeastBestScore, var33, false);
            sprite2 = k_aok_a[0];
            graphics3 = GameEngine.graphics;
            text = numberBuffer.toString();
            var13 = var5 + var18 + 110;
            int var34 = var29 + 8 + 4;
            var6 = var13;
            String text5 = text;
            Graphics g5 = graphics3;
            sprite2.um_a_166(g5, text5, var6, var34, 20, true);
        }

        if (um_i_351()) {
            k_aok_a[1].um_a_70(0);
            AnimatedSprite sprite3 = k_aok_a[1];
            Graphics graphics4 = GameEngine.graphics;
            String text6 = GameEngine.um_b_241(50);
            int var40 = DeviceConfig.screenWidth >> 1;
            int var41 = DeviceConfig.screenHeight - 14;
            int var42 = var40;
            String text7 = text6;
            Graphics g6 = graphics4;
            sprite3.um_a_166(g6, text7, var42, var41, 3, true);
        }
    }

    private static void drawTimeResult(int var0) {
        int[] ints = new int[4];
        menuSprites[3].um_a_111(3, 0, ints, 0);
        int var2 = DeviceConfig.screenWidth - menuSprites[3].um_f_325(3) >> 1;
        int var3 = ints[2];
        int var4 = DeviceConfig.screenHeight - ints[3] >> 1;

        for (int var5 = 0; var5 < 2; var5++) {
            if (var5 % 2 == 0) {
                GameEngine.setTranslucentFillColor(-1726934767);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var2 + ints[0], var4 + ints[1], var3, 35);
            } else {
                GameEngine.setTranslucentFillColor(-2130706433);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var2 + ints[0], var4 + ints[1] + 35, var3, 35);
            }
        }

        AnimatedSprite sprite = menuSprites[3];
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_163(graphics, 3, var2, var4, 0, 0, 0);
        k_aok_a[2].um_a_70(1);
        sprite = k_aok_a[2];
        String text = GameEngine.um_b_241(54);
        sprite.um_a_158(text, null);
        sprite = k_aok_a[2];
        Graphics graphics2 = GameEngine.graphics;
        String text2 = GameEngine.um_b_241(54);
        int var11 = DeviceConfig.screenWidth - AnimatedSprite.textWidth >> 1;
        int var12 = var4 + 4;
        int var13 = var11;
        String text3 = text2;
        Graphics g = graphics2;
        sprite.um_a_166(g, text3, var13, var12, 20, true);
        var3 = RaceResultsLayout.FIRST_ROW_Y;
        int var16 = RaceResultsLayout.PORTRAIT_X;

        for (int var17 = 0; var17 < 1; var17++) {
            int var18 = var4 + var3;
            var12 = playerRacer.characterType;
            sprite = menuSprites[60];
            graphics2 = GameEngine.graphics;
            int var19 = var2 + 4;
            int var20 = var18 + 20 - (menuSprites[60].um_g_334(var12) >> 1);
            int var21 = var19;
            Graphics g2 = graphics2;
            sprite.um_a_163(g2, var12, var21, var20, 0, 0, 0);
            formatTime(var0, true, true, false);
            k_aok_a[0].um_a_70(3);
            sprite = k_aok_a[0];
            graphics2 = GameEngine.graphics;
            text2 = numberBuffer.toString();
            var11 = var2 + var16 + 70;
            var21 = var18 + 8;
            int var23 = var11;
            String text4 = text2;
            Graphics g3 = graphics2;
            sprite.um_a_166(g3, text4, var23, var21, 20, true);
        }

        int var26 = var4 + var3 + 35;
        sprite = k_aok_a[1];
        graphics2 = GameEngine.graphics;
        text2 = GameEngine.um_b_241(46);
        var11 = var2 + 4;
        var12 = var26 + 8 + 6;
        var13 = var11;
        String text5 = text2;
        Graphics g4 = graphics2;
        sprite.um_a_166(g4, text5, var13, var12, 20, true);
        formatTime(u_i_cb, true, true, false);
        sprite = k_aok_a[0];
        graphics2 = GameEngine.graphics;
        text2 = numberBuffer.toString();
        var11 = var2 + var16 + 70;
        var3 = var26 + 8 + 4;
        int var29 = var11;
        String text6 = text2;
        Graphics g5 = graphics2;
        sprite.um_a_166(g5, text6, var29, var3, 20, true);
        if (um_i_351()) {
            k_aok_a[1].um_a_70(0);
            sprite = k_aok_a[1];
            graphics2 = GameEngine.graphics;
            text2 = GameEngine.um_b_241(50);
            var11 = DeviceConfig.screenWidth >> 1;
            var3 = DeviceConfig.screenHeight - 14;
            int var32 = var11;
            String text7 = text2;
            Graphics g6 = graphics2;
            sprite.um_a_166(g6, text7, var32, var3, 3, true);
        }
    }

    private static void um_G_21(int var0) {
        if (var0 == 0) {
            u_z_L = false;
            if (u_z_G) {
                for (int var1 = 0; var1 < racers.length; var1++) {
                    u_ai_Q[racers[var1].characterType] = u_ai_R[racers[var1].characterType];
                    u_ai_R[racers[var1].characterType] = u_ai_R[racers[var1].characterType] + u_ai_S[var1];
                }

                byte[][] bytes = new byte[u_ai_R.length][2];

                for (int var3 = 0; var3 < u_ai_R.length; var3++) {
                    bytes[var3][0] = (byte)u_ai_R[var3];
                    bytes[var3][1] = (byte)var3;
                }

                for (int var4 = 0; var4 < bytes.length; var4++) {
                    for (int var5 = var4 + 1; var5 < bytes.length; var5++) {
                        if (bytes[var5][0] > bytes[var4][0]) {
                            byte var6 = bytes[var5][0];
                            bytes[var5][0] = bytes[var4][0];
                            bytes[var4][0] = var6;
                            byte var7 = bytes[var5][1];
                            bytes[var5][1] = bytes[var4][1];
                            bytes[var4][1] = var7;
                        }
                    }
                }

                for (int var8 = 0; var8 < u_ai_ac.length; var8++) {
                    u_ai_ac[var8] = bytes[var8][1];
                }

                int var9 = 0;

                for (int var10 = 0; var10 < u_ai_ac.length; var10++) {
                    if (playerRacer.characterType == u_ai_ac[var10]) {
                        var9 = var10;
                        break;
                    }
                }

                u_i_bL = var9;
                u_z_H = var9 == 0;
            }

            um_c_283(-1, -1);
            um_u_418();
            u_i_cc = racers.length <= 6 ? racers.length : 6;
            u_i_cd = 0;
            u_i_ce = 0;
            u_i_cf = 0;
            u_z_K = false;
        }

        if (var0 == 1) {
            frameDeltaFixed = milliToFixed(GameEngine.k_i_fe);
            if (km_C_10()) {
                u_z_L = true;
            }

            playerRacer.headingAngle = 0;
            int justReleasedKey = GameEngine.getJustReleasedKey();
            um_g_336(milliToFixed(GameEngine.k_i_fe));
            switch (u_i_cf) {
                case 0:
                    switch (selectedEventCategory) {
                        case 0:
                            if (u_i_ce < 140) {
                                u_i_ce += 30;
                            } else if (u_i_cd < u_i_cc) {
                                if (u_z_L) {
                                    u_i_cd = u_i_cc;
                                    return;
                                }

                                u_i_cd++;
                                u_i_ce = 0;
                            } else {
                                u_z_K = true;
                            }
                            break;
                        case 1:
                        case 4:
                        case 5:
                            u_i_cd = u_i_cc;
                            u_z_K = true;
                        case 2:
                        case 3:
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) && u_z_K) {
                        if (u_z_G) {
                            u_i_cf++;
                            u_i_ce = 140;
                        } else if (0 == raceCount - 1) {
                            pushOrRewindToState(36);
                        } else {
                            um_a_76(8, 40);
                            pushOrRewindToState(4);
                        }

                        u_z_K = false;
                    }
                    break;
                case 1:
                    if ((u_i_ce -= 30) <= 0) {
                        u_i_ce = 0;
                        u_i_cf++;
                    }
                    break;
                case 2:
                    if ((u_i_ce += 30) > 140) {
                        u_i_ce = 140;
                        u_i_cf++;
                    }
                    break;
                case 3:
                    u_z_K = true;

                    for (int var12 = 0; var12 < racers.length; var12++) {
                        if (u_ai_Q[racers[var12].characterType] < u_ai_R[racers[var12].characterType]) {
                            u_ai_Q[racers[var12].characterType]++;
                            u_z_K = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) && u_z_K) {
                        u_i_cf++;
                        u_z_K = false;

                        for (int var13 = 0; var13 < racers.length; var13++) {
                            if (u_ai_Q[racers[var13].characterType] < u_ai_R[racers[var13].characterType]) {
                                u_ai_Q[racers[var13].characterType] = u_ai_R[racers[var13].characterType];
                            }
                        }

                        boolean var14 = false;

                        for (int var15 = 0; var15 < u_ai_ac.length; var15++) {
                            RaceEntity racer = um_d_299(u_ai_ac[var15]);
                            if (u_ai_ae[racer.racePosition] > u_ai_ad[var15]) {
                                u_ai_ae[racer.racePosition] = u_ai_ae[racer.racePosition] - 10;
                                if (u_ai_ae[racer.racePosition] < u_ai_ad[var15]) {
                                    u_ai_ae[racer.racePosition] = u_ai_ad[var15];
                                }

                                var14 = true;
                            } else if (u_ai_ae[racer.racePosition] < u_ai_ad[var15]) {
                                u_ai_ae[racer.racePosition] = u_ai_ae[racer.racePosition] + 10;
                                if (u_ai_ae[racer.racePosition] > u_ai_ad[var15]) {
                                    u_ai_ae[racer.racePosition] = u_ai_ad[var15];
                                }

                                var14 = true;
                            }
                        }

                        if (u_i_bK == 0 || !var14) {
                            if (++u_i_bK >= u_aai_g[u_as_a[16]].length) {
                                um_a_76(4, 38);
                                pushOrRewindToState(4);
                            } else {
                                um_a_76(8, 40);
                                pushOrRewindToState(4);
                            }
                        }
                    }
                    break;
                case 4:
                    u_z_K = true;

                    for (int var17 = 0; var17 < u_ai_ac.length; var17++) {
                        RaceEntity racer2 = um_d_299(u_ai_ac[var17]);
                        if (u_ai_ae[racer2.racePosition] > u_ai_ad[var17]) {
                            u_ai_ae[racer2.racePosition] = u_ai_ae[racer2.racePosition] - 10;
                            if (u_ai_ae[racer2.racePosition] < u_ai_ad[var17]) {
                                u_ai_ae[racer2.racePosition] = u_ai_ad[var17];
                            }

                            u_z_K = false;
                        } else if (u_ai_ae[racer2.racePosition] < u_ai_ad[var17]) {
                            u_ai_ae[racer2.racePosition] = u_ai_ae[racer2.racePosition] + 10;
                            if (u_ai_ae[racer2.racePosition] > u_ai_ad[var17]) {
                                u_ai_ae[racer2.racePosition] = u_ai_ad[var17];
                            }

                            u_z_K = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) && u_z_K) {
                        u_z_K = false;
                        if (++u_i_bK >= u_aai_g[u_as_a[16]].length) {
                            um_a_76(4, 38);
                            pushOrRewindToState(4);
                        } else {
                            um_a_76(8, 40);
                            pushOrRewindToState(4);
                        }
                    }
            }
        }

        if (var0 == 2) {
            um_a_186(false);
            switch (selectedEventCategory) {
                case 0:
                    int var19 = racers.length <= 6 ? racers.length : 6;
                    int[] ints = new int[4];
                    menuSprites[3].um_a_111(0, 0, ints, 0);
                    int var21 = var19;
                    int var22 = DeviceConfig.screenWidth - menuSprites[3].um_f_325(0) >> 1;
                    var0 = ints[2];

                    for (int var23 = 0; var23 < var21; var23++) {
                        if (var23 % 2 == 0) {
                            GameEngine.setTranslucentFillColor(-2130706433);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, var22 + ints[0], 0 + ints[1] + var23 * 35, var0, 35);
                        } else {
                            GameEngine.setTranslucentFillColor(-1726934767);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, var22 + ints[0], 0 + ints[1] + var23 * 35, var0, 35);
                        }
                    }

                    menuSprites[3].um_a_111(0, 1, ints, 0);
                    GameEngine.setTranslucentFillColor(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var22 + ints[0], 0 + ints[1], ints[2], var21 * 35);
                    AnimatedSprite sprite = menuSprites[3];
                    int var25 = var22;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_163(graphics, 0, var25, 0, 0, 0, 0);
                    int var27 = RaceResultsLayout.k_i_a;
                    int var28 = RaceResultsLayout.FIRST_ROW_Y;
                    var0 = RaceResultsLayout.PORTRAIT_X;
                    label312:
                    switch (u_i_cf) {
                        case 0:
                        case 1:
                            boolean var29 = !um_i_351() && u_i_cf == 0;
                            k_aok_a[2].um_a_70(1);
                            if (u_i_cf == 1) {
                                int var30 = u_i_ce * DeviceConfig.screenWidth / 140;
                                GameEngine.um_b_268(GameEngine.graphics, 0, 0, var30, 28);
                            }

                            sprite = k_aok_a[2];
                            Graphics graphics2 = GameEngine.graphics;
                            String text = GameEngine.um_b_241(54);
                            int var33 = DeviceConfig.screenWidth >> 1;
                            String text2 = text;
                            Graphics g = graphics2;
                            sprite.um_a_166(g, text2, var33, 6, 17, true);
                            if (u_i_cf == 1) {
                                int screenHeight2 = DeviceConfig.screenHeight;
                                int screenWidth2 = DeviceConfig.screenWidth;
                                GameEngine.um_b_268(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
                            }

                            for (int var38 = 0; var38 < var19; var38++) {
                                RaceEntity racer3;
                                if (var38 == var19 - 1 && playerRacer.racePosition >= var19) {
                                    racer3 = playerRacer;
                                    var33 = playerRacer.racePosition + 1;
                                } else {
                                    racer3 = racers[var38];
                                    var33 = var38 + 1;
                                }

                                var21 = var28 + 0 + var38 * 35;
                                int var40 = racer3.k_i_aq;
                                if (racer3.entityKind == 0 && var29) {
                                    var40 = racer3.characterType;
                                    k_aok_a[0].um_a_70(3);
                                    sprite = k_aok_a[0];
                                    graphics2 = GameEngine.graphics;
                                    text = String.valueOf(var33);
                                    int var41 = var22 + var27;
                                    int var42 = var21 + 8;
                                    int var43 = var41;
                                    String text3 = text;
                                    Graphics g2 = graphics2;
                                    sprite.um_a_166(g2, text3, var43, var42, 20, true);
                                } else {
                                    k_aok_a[0].um_a_70(0);
                                    sprite = k_aok_a[0];
                                    graphics2 = GameEngine.graphics;
                                    text = String.valueOf(var33);
                                    int var46 = var22 + var27;
                                    int var47 = var21 + 8;
                                    int var48 = var46;
                                    String text4 = text;
                                    Graphics g3 = graphics2;
                                    sprite.um_a_166(g3, text4, var48, var47, 20, true);
                                }

                                sprite = menuSprites[60];
                                graphics2 = GameEngine.graphics;
                                int var51 = var22 + var0 - (menuSprites[60].um_f_325(var40) >> 1);
                                int var52 = var21 + 20 - (menuSprites[60].um_g_334(var40) >> 1);
                                int var53 = var51;
                                int var54 = var40;
                                Graphics g4 = graphics2;
                                sprite.um_a_163(g4, var54, var53, var52, 0, 0, 0);
                                formatTime(k_ai_aV[racer3.racerId], true, true, false);
                                sprite = k_aok_a[0];
                                graphics2 = GameEngine.graphics;
                                text = numberBuffer.toString();
                                var51 = var22 + var0 + (menuSprites[60].um_f_325(var40) >> 1) + 5;
                                int var56 = var21 + 8;
                                var40 = var51;
                                String text5 = text;
                                Graphics g5 = graphics2;
                                sprite.um_a_166(g5, text5, var40, var56, 20, true);
                                int screenHeight3 = DeviceConfig.screenHeight;
                                int screenWidth3 = DeviceConfig.screenWidth;
                                GameEngine.um_b_268(GameEngine.graphics, 0, 0, screenWidth3, screenHeight3);
                                if (u_i_cd == var38 && !u_z_L) {
                                    break label312;
                                }
                            }
                            break;
                        case 2:
                        case 3:
                            boolean var61 = !um_i_351() && u_i_cf == 3;
                            k_aok_a[2].um_a_70(1);
                            if (u_i_cf == 2) {
                                int var62 = u_i_ce * DeviceConfig.screenWidth / 140;
                                GameEngine.um_b_268(GameEngine.graphics, 0, 0, var62, 28);
                            }

                            sprite = k_aok_a[2];
                            Graphics graphics3 = GameEngine.graphics;
                            String text6 = GameEngine.um_b_241(63);
                            int var65 = DeviceConfig.screenWidth >> 1;
                            String text7 = text6;
                            Graphics g6 = graphics3;
                            sprite.um_a_166(g6, text7, var65, 6, 17, true);
                            if (u_i_cf == 2) {
                                int screenHeight4 = DeviceConfig.screenHeight;
                                int screenWidth4 = DeviceConfig.screenWidth;
                                GameEngine.um_b_268(GameEngine.graphics, 0, 0, screenWidth4, screenHeight4);
                            }

                            for (int var70 = 0; var70 < var19; var70++) {
                                RaceEntity racer4;
                                if (var70 == var19 - 1 && playerRacer.racePosition >= var19) {
                                    racer4 = playerRacer;
                                    var65 = playerRacer.racePosition + 1;
                                } else {
                                    racer4 = racers[var70];
                                    var65 = var70 + 1;
                                }

                                var21 = var28 + 0 + var70 * 35;
                                int var72 = racer4.k_i_aq;
                                if (racer4.entityKind == 0 && var61) {
                                    var72 = racer4.characterType;
                                    k_aok_a[0].um_a_70(3);
                                    sprite = k_aok_a[0];
                                    graphics3 = GameEngine.graphics;
                                    text6 = String.valueOf(var65);
                                    int var73 = var22 + var27;
                                    int var74 = var21 + 8;
                                    int var75 = var73;
                                    String text8 = text6;
                                    Graphics g7 = graphics3;
                                    sprite.um_a_166(g7, text8, var75, var74, 20, true);
                                } else {
                                    k_aok_a[0].um_a_70(0);
                                    sprite = k_aok_a[0];
                                    graphics3 = GameEngine.graphics;
                                    text6 = String.valueOf(var65);
                                    int var78 = var22 + var27;
                                    int var79 = var21 + 8;
                                    int var80 = var78;
                                    String text9 = text6;
                                    Graphics g8 = graphics3;
                                    sprite.um_a_166(g8, text9, var80, var79, 20, true);
                                }

                                sprite = menuSprites[60];
                                graphics3 = GameEngine.graphics;
                                int var83 = var22 + var0 - (menuSprites[60].um_f_325(var72) >> 1);
                                int var84 = var21 + 20 - (menuSprites[60].um_g_334(var72) >> 1);
                                int var85 = var83;
                                int var86 = var72;
                                Graphics g9 = graphics3;
                                sprite.um_a_163(g9, var86, var85, var84, 0, 0, 0);
                                if (u_i_cf == 2) {
                                    int var88 = var22 + var0 + 45;
                                    int var89 = var21 + 8;
                                    int var90 = u_i_ce;
                                    int var91 = var89;
                                    int var92 = var88;
                                    GameEngine.um_b_268(GameEngine.graphics, var92, var91, var90, 20);
                                }

                                u_ai_ad[var70] = var21;
                                u_ai_ae[var70] = var21;
                                sprite = k_aok_a[0];
                                graphics3 = GameEngine.graphics;
                                text6 = u_ai_Q[racer4.characterType] + "";
                                var83 = var22 + var0 + (menuSprites[60].um_f_325(var72) << 1);
                                int var93 = var21 + 8;
                                int var94 = var83;
                                String text10 = text6;
                                Graphics g10 = graphics3;
                                sprite.um_a_166(g10, text10, var94, var93, 24, true);
                                k_aok_a[1].um_a_70(0);
                                if (u_ai_Q[racer4.characterType] > 1) {
                                    sprite = k_aok_a[1];
                                    graphics3 = GameEngine.graphics;
                                    text6 = GameEngine.um_b_241(64);
                                    var83 = var22 + var0 + (menuSprites[60].um_f_325(var72) << 1) + 20;
                                    int var97 = var21 + 8 + 5;
                                    int var98 = var83;
                                    String text11 = text6;
                                    Graphics g11 = graphics3;
                                    sprite.um_a_166(g11, text11, var98, var97, 20, true);
                                } else {
                                    sprite = k_aok_a[1];
                                    graphics3 = GameEngine.graphics;
                                    text6 = GameEngine.um_b_241(65);
                                    var83 = var22 + var0 + (menuSprites[60].um_f_325(var72) << 1) + 20;
                                    int var101 = var21 + 8 + 5;
                                    int var102 = var83;
                                    String text12 = text6;
                                    Graphics g12 = graphics3;
                                    sprite.um_a_166(g12, text12, var102, var101, 20, true);
                                }

                                int screenHeight5 = DeviceConfig.screenHeight;
                                int screenWidth5 = DeviceConfig.screenWidth;
                                GameEngine.um_b_268(GameEngine.graphics, 0, 0, screenWidth5, screenHeight5);
                            }
                            break;
                        case 4:
                            k_aok_a[2].um_a_70(1);
                            sprite = k_aok_a[2];
                            Graphics graphics4 = GameEngine.graphics;
                            String text13 = GameEngine.um_b_241(63);
                            int var109 = DeviceConfig.screenWidth >> 1;
                            String text14 = text13;
                            Graphics g13 = graphics4;
                            sprite.um_a_166(g13, text14, var109, 6, 17, true);

                            for (int var112 = var19 - 1; var112 >= 0; var112--) {
                                int var113 = var112 + 1;
                                RaceEntity racer5 = um_d_299(u_ai_ac[var112]);
                                var21 = u_ai_ae[racer5.racePosition];
                                int var115 = racer5.k_i_aq;
                                if (racer5.entityKind == 0 && !um_i_351()) {
                                    var115 = racer5.characterType;
                                    k_aok_a[0].um_a_70(3);
                                    sprite = k_aok_a[0];
                                    graphics4 = GameEngine.graphics;
                                    text13 = String.valueOf(var113);
                                    int var116 = var22 + var27;
                                    int var117 = var21 + 8;
                                    int var118 = var116;
                                    String text15 = text13;
                                    Graphics g14 = graphics4;
                                    sprite.um_a_166(g14, text15, var118, var117, 20, true);
                                } else {
                                    k_aok_a[0].um_a_70(0);
                                    sprite = k_aok_a[0];
                                    graphics4 = GameEngine.graphics;
                                    text13 = String.valueOf(var113);
                                    int var121 = var22 + var27;
                                    int var122 = var21 + 8;
                                    int var123 = var121;
                                    String text16 = text13;
                                    Graphics g15 = graphics4;
                                    sprite.um_a_166(g15, text16, var123, var122, 20, true);
                                }

                                sprite = menuSprites[60];
                                graphics4 = GameEngine.graphics;
                                int var126 = var22 + var0 - (menuSprites[60].um_f_325(var115) >> 1);
                                var113 = var21 + 20 - (menuSprites[60].um_g_334(var115) >> 1);
                                int var127 = var126;
                                int var128 = var115;
                                Graphics g16 = graphics4;
                                sprite.um_a_163(g16, var128, var127, var113, 0, 0, 0);
                                sprite = k_aok_a[0];
                                graphics4 = GameEngine.graphics;
                                text13 = u_ai_Q[u_ai_ac[var112]] + "";
                                var126 = var22 + var0 + (menuSprites[60].um_f_325(var115) << 1);
                                int var130 = var21 + 8;
                                int var131 = var126;
                                String text17 = text13;
                                Graphics g17 = graphics4;
                                sprite.um_a_166(g17, text17, var131, var130, 24, true);
                                k_aok_a[1].um_a_70(0);
                                if (u_ai_Q[u_ai_ac[var112]] > 1) {
                                    sprite = k_aok_a[1];
                                    graphics4 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_241(64);
                                    var126 = var22 + var0 + (menuSprites[60].um_f_325(var115) << 1) + 20;
                                    int var134 = var21 + 8 + 5;
                                    int var135 = var126;
                                    String text18 = text13;
                                    Graphics g18 = graphics4;
                                    sprite.um_a_166(g18, text18, var135, var134, 20, true);
                                } else {
                                    sprite = k_aok_a[1];
                                    graphics4 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_241(65);
                                    var126 = var22 + var0 + (menuSprites[60].um_f_325(var115) << 1) + 20;
                                    int var138 = var21 + 8 + 5;
                                    int var139 = var126;
                                    String text19 = text13;
                                    Graphics g19 = graphics4;
                                    sprite.um_a_166(g19, text19, var139, var138, 20, true);
                                }
                            }
                    }

                    if (um_i_351() && (u_z_K || u_z_L)) {
                        k_aok_a[1].um_a_70(0);
                        sprite = k_aok_a[1];
                        Graphics graphics5 = GameEngine.graphics;
                        String text20 = GameEngine.um_b_241(50);
                        int var144 = DeviceConfig.screenWidth >> 1;
                        int var145 = DeviceConfig.screenHeight - 10;
                        int var146 = var144;
                        String text21 = text20;
                        Graphics g20 = graphics5;
                        sprite.um_a_166(g20, text21, var146, var145, 3, true);
                    }

                    return;
                case 1:
                    drawTimeResult(k_ai_aV[playerRacer.racerId]);
                    return;
                case 2:
                case 3:
                default:
                    break;
                case 4:
                    int stopAndGoTime2 = stopAndGoTime;
                    drawTimeResult(stopAndGoTime);
                    break;
                case 5:
                    drawScoreResult();
                    return;
            }
        }
    }

    private static void km_ai_371(int var0) {
        if (var0 == 0) {
            um_c_283(0, -1);
            k_z_Z = true;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            um_g_336(milliToFixed(GameEngine.k_i_fe));
            if (justReleasedKey == 18 || km_C_10()) {
                um_g_335(46);
            }
        }

        if (var0 == 2) {
            GameEngine.graphics.setColor(0);
            GameEngine.graphics.fillRect(0, 0, screenWidth, screenHeight);
            String text = GameEngine.um_b_241(186);
            k_aok_a[1].um_a_70(1);
            short[] shorts = k_aok_a[1].um_a_149(text, 310);
            AnimatedSprite sprite = k_aok_a[1];
            int var5 = k_i_aX;
            int screenCenterX2 = screenCenterX;
            short[] shorts2 = shorts;
            String text2 = text;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, text2, shorts2, screenCenterX2, var5, 0, -1, 3, -1);
            if (um_i_351()) {
                k_aok_a[1].um_a_70(0);
                sprite = k_aok_a[1];
                Graphics graphics2 = GameEngine.graphics;
                String text3 = GameEngine.um_b_241(22);
                int var12 = DeviceConfig.screenWidth >> 1;
                screenCenterX2 = DeviceConfig.screenHeight - 30;
                int var13 = var12;
                text2 = text3;
                Graphics g = graphics2;
                sprite.um_a_166(g, text2, var13, screenCenterX2, 3, true);
            }
        }
    }

    private static void um_I_27(int var0) throws Exception {
        if (var0 == 0) {
            showOnDisplay();
            um_c_283(-1, -1);
            GameEngine.mapKey(false, 50, 1);
            GameEngine.mapKey(false, 52, 3);
            GameEngine.mapKey(false, 54, 4);
            GameEngine.mapKey(false, 56, 2);
            GameEngine.mapKey(false, 53, 5);
            u_z_ar = false;
            saveGameData();
            InGamePromotion.um_a_147(GameEngine.um_b_241(149), 0);
        }

        if (var0 == 3) {
            GameEngine.mapKey(false, 50, 8);
            GameEngine.mapKey(false, 52, 10);
            GameEngine.mapKey(false, 54, 12);
            GameEngine.mapKey(false, 56, 14);
            GameEngine.mapKey(false, 53, 11);
        }

        if (var0 == 1) {
            byte var1;
            switch (GameEngine.getJustReleasedKey()) {
                case 1:
                    var1 = 21;
                    break;
                case 2:
                    var1 = 32;
                    break;
                case 3:
                    var1 = 23;
                    break;
                case 4:
                    var1 = 24;
                    break;
                case 5:
                case 18:
                    var1 = 25;
                    break;
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                default:
                    var1 = 0;
                    break;
                case 19:
                    var1 = 26;
            }

            if (InGamePromotion.km_a_97(var1)) {
                pushOrRewindToState(6);
            }
        }

        if (var0 == 2) {
            try {
                InGamePromotion.um_a_160(GameEngine.graphics);
            } catch (Throwable t) {
            }
        }

        if (var0 == 4) {
            InGamePromotion.setSuspended(false);
        }

        if (var0 == 5) {
            InGamePromotion.setSuspended(true);
        }
    }

    static void addDynamicRoadObject(int var0, int var1, int var2, int var3, int var4) {
        if (dynamicRoadObjects == null) {
            dynamicRoadObjects = new int[4];
        } else {
            dynamicRoadObjects = growIntArray(dynamicRoadObjects, 4);
        }

        int var5 = dynamicRoadObjects.length - 4;
        int var6;
        switch (var0) {
            case 2:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_83(33, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 3:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_83(34, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 4:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_83(30, 8, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 5:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_83(27, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            default:
                var6 = 0;
        }

        dynamicRoadObjects[var5] = (var0 & 0xFF) << 24 | (var6 & 0xFF) << 16 | var1 & 65535;
        dynamicRoadObjects[var5 + 1] = var2;
        dynamicRoadObjects[var5 + 2] = var3;
        dynamicRoadObjects[var5 + 3] = var4;
    }

    static int[] growIntArray(int[] ints, int var1) {
        int[] ints2;
        if (ints == null) {
            ints2 = new int[var1];
        } else {
            int var3;
            ints2 = new int[var3 = Math.max(0, ints.length + var1)];
            var3 = Math.min(var3, ints.length);

            try {
                GameEngine.um_a_140(ints, 0, ints2, 0, var3);
            } catch (Exception e) {
            }
        }

        for (int var5 = ints2.length - 1; var5 >= ints2.length - var1; var5--) {
            ints2[var5] = -1;
        }

        return ints2;
    }

    static int[] removeIntRange(int[] ints, int var1, int var2) {
        if (ints != null && var1 >= 0 && var1 < ints.length && 4 <= ints.length) {
            int[] ints2 = new int[Math.max(0, ints.length - 4)];

            for (int var4 = 0; var4 < var1; var4++) {
                ints2[var4] = ints[var4];
            }

            for (int var5 = var1 + 4; var5 < ints.length; var5++) {
                ints2[var5 - 4] = ints[var5];
            }

            return ints2;
        } else {
            return null;
        }
    }

    static void insertIntDescending(int[] ints, int var1) {
        int var2 = 0;

        for (int var3 = 0; var3 < ints.length; var3++) {
            if (var1 > ints[var3]) {
                var2 = var3;
                break;
            }
        }

        for (int var4 = ints.length - 1; var4 > var2; var4--) {
            ints[var4] = ints[var4 - 1];
        }

        ints[var2] = var1;
    }

    static int getLeftLaneBlockEdge(int var0) {
        var0 = segmentRoadFlags[var0] & 1;
        return -roadHalfWidth + var0 * laneWidth;
    }

    static int getRightLaneBlockEdge(int var0) {
        var0 = segmentRoadFlags[var0] >> 1 & 1;
        return roadHalfWidth - var0 * laneWidth;
    }

    private static void um_a_211(int[] ints, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        if (var1 < var2 && var3 <= var4 && var5 <= var6) {
            var7 = DeviceConfig.screenWidth;
            var8 = DeviceConfig.screenHeight;
            if (var2 > 0 && var1 < var8) {
                var9 = k_i_fL;
                int var10 = k_i_fM;
                if (var3 <= var4 && var5 <= var6) {
                    int var11;
                    int var12 = var11 = var2 - var1;
                    int var13;
                    int var14 = (var13 = var10 << DeviceConfig.fixedPointShift) / var12;
                    int var15 = 0;
                    int var16 = var5 - var3;
                    int var17 = var6 - var4;
                    var16 = (var16 << DeviceConfig.fixedPointShift) / var12;
                    var17 = (var17 << DeviceConfig.fixedPointShift) / var12;
                    int var18 = var3 << DeviceConfig.fixedPointShift;
                    int var19 = var4 << DeviceConfig.fixedPointShift;
                    if (var1 < 0) {
                        int var20 = 0 - var1;
                        if ((var11 = var12 - var20) <= 0) {
                            return;
                        }

                        if ((var15 = 0 + var14 * var20) < 0 || var15 >= var13) {
                            return;
                        }

                        var18 += var16 * var20;
                        var19 += var17 * var20;
                        var3 = GameEngine.fixedToInt(var18);
                        var4 = GameEngine.fixedToInt(var19);
                        var1 = 0;
                    }

                    int var21;
                    if ((var21 = GameEngine.fixedToInt(var15)) >= 0 && var21 < var10) {
                        if (var2 > var8) {
                            var10 = var2 - var8;
                            if ((var11 -= var10) <= 0) {
                                return;
                            }

                            var5 = GameEngine.fixedToInt((var5 << DeviceConfig.fixedPointShift) - var16 * var10);
                            var6 = GameEngine.fixedToInt((var6 << DeviceConfig.fixedPointShift) - var17 * var10);
                            var2 = var8;
                        }

                        var10 = var3 <= var5 ? var3 : var5;
                        var4 = var4 >= var6 ? var4 : var6;
                        if (var10 < var7 && var4 > 0) {
                            if (var10 < 0) {
                                var10 = 0;
                            }

                            if (var4 > var7) {
                                var4 = var7;
                            }

                            if ((var7 = var4 - var10) > 0) {
                                var8 = GameEngine.fixedToInt(var18);
                                var12 = GameEngine.fixedToInt(var19);
                                int var22 = 0;
                                int[] ints2 = k_ai_aU;
                                boolean var24 = var6 <= var10;
                                boolean var25 = var5 >= var4;
                                int var26 = (GameEngine.FIXED_ONE << 1) / 3;

                                for (int var27 = var1; var27 < var2; var27++) {
                                    if (var8 >= var4) {
                                        if (var25) {
                                            var11 -= var2 - var27;
                                            break;
                                        }
                                    } else if (var12 <= var10) {
                                        if (var24) {
                                            var11 -= var2 - var27;
                                            break;
                                        }
                                    } else if (var8 < var12) {
                                        var5 = 0;
                                        int var28 = var22;
                                        var13 = var21 * var9;
                                        int var29 = (((var3 = (var9 << DeviceConfig.fixedPointShift) / (var12 - var8)) < var26) ? 1 : 0);
                                        if (var8 != var10) {
                                            if (var8 < var10) {
                                                var5 = 0 + var3 * (var10 - var8);
                                                var8 = var10;
                                            } else {
                                                var6 = var8 - var10;
                                                var28 += var6;
                                                System.arraycopy(u_ai_y, 0, ints2, var22, var6);
                                            }
                                        }

                                        if (var12 != var4) {
                                            if (var12 > var4) {
                                                var12 = var4;
                                            } else {
                                                System.arraycopy(u_ai_y, 0, ints2, var22 + var12 - var10, var4 - var12);
                                            }
                                        }

                                        if (((var29) != 0)) {
                                            var29 = 0;
                                            int var30 = ints[var13];

                                            while (var8 < var12) {
                                                var6 = var5 >> DeviceConfig.fixedPointShift;
                                                if (var29 != var6) {
                                                    var13 += var6 - var29;
                                                    var30 = ints[var13];
                                                    var29 = var6;
                                                }

                                                ints2[var28] = var30;
                                                var28++;
                                                var5 += var3;
                                                var8++;
                                            }
                                        } else {
                                            while (var8 < var12) {
                                                ints2[var28] = ints[var13 + (var5 >> DeviceConfig.fixedPointShift)];
                                                var28++;
                                                var5 += var3;
                                                var8++;
                                            }
                                        }
                                    }

                                    var22 += var7;
                                    var18 += var16;
                                    var19 += var17;
                                    var15 += var14;
                                    var8 = var18 >> DeviceConfig.fixedPointShift;
                                    var12 = var19 >> DeviceConfig.fixedPointShift;
                                    var21 = var15 >> DeviceConfig.fixedPointShift;
                                }

                                if (var11 > 0) {
                                    var6 = var11;
                                    var5 = var7;
                                    var4 = var1;
                                    var3 = var10;
                                    var2 = var7;
                                    int[] ints3 = ints2;
                                    Graphics graphics = GameEngine.graphics;
                                    GameEngine.um_a_171(GameEngine.graphics, ints3, 0, var2, var3, var4, var5, var6, true, true, 0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static void um_a_186(boolean param0) { int var0 = param0 ? 1 : 0;
        var0 = nextSegment(cameraSegment);
        int var1;
        if (segmentCurve[var0] != 0) {
            var1 = cameraLateral;
            var0 = var0;
            var0 = segmentCurve[var0] == 0
                ? 1024
                : (
                    segmentCurve[var0] > 0
                        ? 1024 + GameEngine.fixedToInt((roadHalfWidth + var1) * GameEngine.tan(segmentCurve[var0]))
                        : 1024 + GameEngine.fixedToInt((roadHalfWidth - var1) * GameEngine.tan(-segmentCurve[var0]))
                );
            var1 = (cameraProgress << 10) / var0;
        } else {
            var1 = cameraProgress;
        }

        if (cameraYaw + cameraYawExtra != 0) {
            var1 = GameEngine.fixedToInt(var1 * GameEngine.cos(cameraYaw + cameraYawExtra));
            var0 = -(cameraLateral - GameEngine.fixedToInt(GameEngine.tan(cameraYaw + cameraYawExtra) * var1));
        } else {
            var0 = ((-cameraLateral));
        }

        var1 = -var1;
        int var2 = cameraYaw + cameraYawExtra;
        int var3 = -appliedCameraHeight;
        int var4 = var1;
        int var5 = var0;
        var1 = var2;
        var0 = (cameraSegment);
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = var0;
        int var10 = var1;
        int var11 = segmentSlope[var0] - cameraPitch;
        int var12 = var5;
        var1 = var4;
        int var13 = GameEngine.fixedToInt(playerRacer.segmentProgress * GameEngine.cos(var11 - GameEngine.ANGLE_90));
        if (playerRacer.segmentIndex != cameraSegment) {
            var13 += GameEngine.fixedToInt(GameEngine.cos(segmentSlope[cameraSegment] - cameraPitch - GameEngine.ANGLE_90) << 10);
        }

        int var14 = var3 - (var13 + maybeSmoothedPlayerValue);
        int var15 = 0;

        for (var0 = 0; var0 < 10; var0++) {
            u_as_n[var0] = 0;
            u_ai_q[var0] = var10;
            int var16 = -GameEngine.cos(var10 - GameEngine.ANGLE_90);
            var15 = GameEngine.cos(var11);
            var11 = GameEngine.cos(var11 - GameEngine.ANGLE_90);
            slotSegmentIndex[var0] = var9;
            slotCameraX[var0] = var12;
            slotCameraDepth[var0] = var1;
            maybeSlotCameraY[var0] = var14;
            slotDirX[var0] = var16;
            slotDirZ[var0] = var15;
            slotDirY[var0] = var11;
            var5 = var12 - roadHalfWidth;
            var4 = var1;
            var3 = var14;
            var12 += convertFixedPointBits(var16, DeviceConfig.fixedPointShift, 10);
            var1 += convertFixedPointBits(var15, DeviceConfig.fixedPointShift, 10);
            var14 += convertFixedPointBits(var11, DeviceConfig.fixedPointShift, 10);
            var6 = var12 - roadHalfWidth;
            var7 = var1;
            var8 = var14;
            int var17 = var8;
            int var18 = var7;
            int var19 = var6;
            int var20 = var3;
            int var21 = var4;
            int var22 = var5;
            int var23 = var15;
            int var24 = var1;
            int var25 = var0;
            u_ai_aS[var25] = 0;
            u_ai_aJ[var25] = 0;
            if (var18 >= 200) {
                if (var21 < 200) {
                    var22 += (var19 - var22) * (200 - var21) / (var18 - var21);
                    var20 += (var17 - var20) * (200 - var21) / (var18 - var21);
                    var21 = 200;
                }

                var4 = maybeCameraPresetParam;
                var4 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var21;
                int var26 = maybeCameraPreset - GameEngine.fixedToInt(var20 * var4);
                int var27 = screenCenterX + GameEngine.fixedToInt(var22 * var4);
                int var28 = GameEngine.fixedToInt((roadHalfWidth << 1) * var4);
                var26 = var26 + 1 & -2;
                u_ai_aQ[var25] = var27;
                u_ai_aR[var25] = var26;
                u_ai_aS[var25] = var28;
            }

            if (var18 >= 200) {
                if ((var21 = var24 - convertFixedPointBits(var23, DeviceConfig.fixedPointShift, 10)) < 10) {
                    var21 = 10;
                }

                int maybeCameraPresetParam2 = maybeCameraPresetParam;
                u_ai_aN[var25] = Math.abs((maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var21);
                if (var21 < 200) {
                    var21 = 200;
                }

                int maybeCameraPresetParam3 = maybeCameraPresetParam;
                u_ai_aJ[var25] = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var21;
            }

            var9 = nextSegment(var9);
            var10 += segmentCurve[var9];
            var11 = segmentSlope[var9] - cameraPitch;
        }

        u_ai_aS[var0] = 0;
        u_ai_aJ[var0] = 0;
        if (var7 >= 200 && var15 > 0) {
            int maybeCameraPresetParam4 = maybeCameraPresetParam;
            int var32 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var7;
            var10 = maybeCameraPreset - GameEngine.fixedToInt(var8 * var32);
            int var33 = screenCenterX + GameEngine.fixedToInt(var6 * var32);
            var8 = GameEngine.fixedToInt((roadHalfWidth << 1) * var32);
            var10 = var10 + 1 & -2;
            slotCameraX[var0] = var12;
            slotCameraDepth[var0] = var1;
            maybeSlotCameraY[var0] = var14;
            if (var8 < 25) {
                var33 += var8 - 25 >> 1;
                var8 = 25;
            }

            u_ai_aQ[var0] = var33;
            u_ai_aR[var0] = var10;
            u_ai_aS[var0] = var8;
            u_ai_aJ[var0] = var32;
        }

        if (k_image_b == null) {
            Graphics g = k_graphics_a = (k_image_b = Image.createImage(DeviceConfig.screenWidth, KIfc_r.k_i_fl)).getGraphics();
            int var35 = 0;
            int var36 = -50;
            int var37 = 0;
            Graphics g2 = g;
            var9 = u_i_eM;
            if (u_i_eM < u_ai_aR[10]) {
                var9 = u_ai_aR[10];
            }

            g2.setColor(k_ai_al[5]);
            g2.fillRect(0, 0, DeviceConfig.screenWidth, var9 + -50);
            if (u_i_eI >= 0) {
                if ((var12 = menuSprites[u_i_eI].um_a_61()) > 2) {
                    if ((k_i_et & 2) == 0 && ++k_i_cP > var12 - 1) {
                        k_i_cP -= var12 - 1;
                    }
                } else if (var12 > 1) {
                    k_i_cP = 1;
                }

                var37 = (((k_i_et & 2) == 0 && var12 == 2 || var12 > 2) ? 1 : 0);
                var14 = u_i_eJ;
                AnimatedSprite sprite = menuSprites[u_i_eI];
                var35 = var9 + -50;
                var36 = u_i_eL;
                var11 = var14;
                Graphics g3 = g2;
                sprite.um_a_163(g3, var11, var36, var35, 0, 0, 0);
                if (((var37) != 0)) {
                    AnimatedSprite sprite2 = menuSprites[u_i_eI];
                    var10 = var9 + -50;
                    int var42 = u_i_eL;
                    var8 = k_i_cP;
                    Graphics g4 = g2;
                    sprite2.um_a_163(g4, var8, var42, var10, 0, 0, 0);
                }

                if (u_i_eL > 0) {
                    AnimatedSprite sprite3 = menuSprites[u_i_eI];
                    int var45 = u_i_eL - u_i_eN;
                    int var46 = var9 + -50;
                    var13 = var45;
                    int var47 = var14;
                    Graphics g5 = g2;
                    sprite3.um_a_163(g5, var47, var13, var46, 0, 0, 0);
                    if (((var37) != 0)) {
                        AnimatedSprite sprite4 = menuSprites[u_i_eI];
                        var45 = u_i_eL - u_i_eN;
                        int var50 = var9 + -50;
                        int var51 = var45;
                        var46 = k_i_cP;
                        Graphics g6 = g2;
                        sprite4.um_a_163(g6, var46, var51, var50, 0, 0, 0);
                    }
                } else if (u_i_eL + u_i_eN < DeviceConfig.screenWidth) {
                    AnimatedSprite sprite5 = menuSprites[u_i_eI];
                    int var54 = u_i_eL + u_i_eN;
                    int var55 = var9 + -50;
                    int var56 = var54;
                    int var57 = var14;
                    Graphics g7 = g2;
                    sprite5.um_a_163(g7, var57, var56, var55, 0, 0, 0);
                    if (((var37) != 0)) {
                        AnimatedSprite sprite6 = menuSprites[u_i_eI];
                        var54 = u_i_eL + u_i_eN;
                        var35 = var9 + -50;
                        int var60 = var54;
                        int var61 = k_i_cP;
                        Graphics g8 = g2;
                        sprite6.um_a_163(g8, var61, var60, var35, 0, 0, 0);
                    }
                }
            }

            if (k_image_a != null) {
                var12 = k_image_a.getWidth();
                var37 = DeviceConfig.screenWidth / var12;

                for (int var63 = 0; var63 < var37; var63++) {
                    g2.drawImage(k_image_a, var63 * var12, var9 - 20, 0);
                }
            }

            GameEngine.graphics.drawImage(k_image_b, 0, 0, 0);
            menuSprites[u_i_eI] = null;
        } else {
            GameEngine.graphics.drawImage(k_image_b, 0, 0, 0);
        }

        um_e_321(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        int var64 = 1;
        int var65 = 0;
        int var66 = 0;
        int var67 = 0;
        int var68 = 0;
        int var69 = 0;
        int var70 = 0;
        int var71 = 0;
        int var72 = 0;
        int var73 = 0;
        u_i_eD = u_i_fo;
        var1 = u_i_fo;
        var5 = u_i_fq - u_i_fi;
        var4 = u_i_fm;
        var3 = var5 + var4;
        int var74 = 0;
        int var75 = 0;
        int var76 = ((u_ab_s != null) ? 1 : 0);

        for (int var77 = 9; var77 >= 0; var77--) {
            boolean var78 = false;
            boolean var79 = false;
            int var80;
            if (u_ai_aS[var77] != 0 && u_ai_aS[var77 + 1] != 0 && Math.abs(var80 = u_ai_q[var77]) < k_i_al) {
                var64 = slotSegmentIndex[var77];
                if (((var76) != 0)) {
                    var74 = u_ab_s[var64];
                    var75 = u_ab_s[(var64 + 1) % segmentCount];
                }

                u_ai_aK[var77] = var1;
                u_ai_aL[var77] = var5;
                u_ai_aM[var77] = var4;
                var14 = u_ai_aQ[var77];
                var9 = u_ai_aR[var77];
                var10 = u_ai_aS[var77];
                var11 = u_ai_aQ[var77 + 1];
                var6 = u_ai_aR[var77 + 1];
                var12 = u_ai_aS[var77 + 1];
                int var81 = segmentRoadFlags[var64] & 1;
                int var82 = segmentRoadFlags[var64] >> 1 & 1;
                if (var81 <= 0 && var82 <= 0) {
                    var14 = var14;
                    var7 = var11;
                    var15 = var10;
                    var11 = var12;
                    u_ai_aO[var77] = -roadHalfWidth;
                    u_ai_aP[var77] = roadHalfWidth;
                } else if (var81 + var82 >= laneDivisions) {
                    var14 += var10 >> 1;
                    var7 = var11 + (var12 >> 1);
                    var15 = 0;
                    var11 = 0;
                } else {
                    int var83 = var10 / laneDivisions;
                    var13 = var12 / laneDivisions;
                    var8 = var83 * var81;
                    int var84 = var13 * var81;
                    var14 += var8;
                    var15 = var10 - (var8 + var83 * var82);
                    var7 = var11 + var84;
                    var11 = var12 - (var84 + var13 * var82);
                    u_ai_aO[var77] = -roadHalfWidth + laneWidth * var81;
                    u_ai_aP[var77] = roadHalfWidth - laneWidth * var82;
                }

                if (var81 != var67 || var82 != var68) {
                    var71 = 0;
                }

                var67 = var81;
                var68 = var82;
                if (var9 >= u_i_fp && var6 <= u_i_fo) {
                    int var85;
                    if ((var8 = slotCameraDepth[var77]) > k_i_dI) {
                        var85 = (var8 - k_i_dI << 8) / (10240 - k_i_dI);
                    } else {
                        var85 = 0;
                    }

                    if (var6 < u_i_fp) {
                        var6 = u_i_fp;
                    }

                    if (u_ai_aM[var77] > 0) {
                        int var86 = (var64 & 1) == 0 ? 0 : 1;
                        var66 = getRoadPaletteValue(2, var64, var86);
                        var65 = getRoadPaletteValue(1, var64, var86);
                        var66 = blendColors(k_i_dG, var66, var85);
                        var65 = blendColors(k_i_dG, var65, var85);
                        int roadPaletteValue = getRoadPaletteValue(2, var64, 2);
                        int roadPaletteValue2 = getRoadPaletteValue(1, var64, 2);
                        roadPaletteValue = blendColors(k_i_dG, roadPaletteValue, var85);
                        roadPaletteValue2 = blendColors(k_i_dG, roadPaletteValue2, var85);
                        if ((u_ab_q[var64] & 192) == 64) {
                            var13 = u_ab_q[var64] & 15;
                            var8 = u_aai_F[var13][var64 & 1] & 16777215;
                            boolean var89 = false;
                            boolean var90 = false;
                            var10 = (var64 + 1) % segmentCount;
                            if ((u_ab_q[var10] & 192) != 64) {
                                var89 = true;
                                var90 = true;
                                var71 = 0;
                            } else if ((u_ab_o[u_ab_q[var10] & 15] & 1) == 0 && (u_ab_o[var13] & 1) != 0) {
                                var89 = true;
                                var71 = 0;
                            } else if ((u_ab_o[u_ab_q[var10] & 15] & 2) == 0 && (u_ab_o[var13] & 2) != 0) {
                                var90 = true;
                                var71 = 0;
                            }

                            if (((var81 = u_aai_F[var13][var64 & 1]) & 16777215) != 16711935) {
                                var81 = blendColors(k_i_dH, var81, var85);
                            }

                            var86 = u_ai_aU[var13];
                            int var91 = u_ai_aJ[var77];
                            if ((var71 == 0)) {
                                var72 = 0;
                                var73 = 0;
                                byte var92 = u_ab_o[var13];
                                var12 = u_ai_aJ[var77 + 1];
                                var85 = GameEngine.fixedToInt(var86 * var12);
                                if ((var92 & 1) != 0) {
                                    var69 = var7 - var85;
                                    var72 = 1;
                                }

                                if ((var92 & 2) != 0) {
                                    var70 = var7 + var11 + var85;
                                    var73 = 1;
                                }

                                var71 = 1;
                            }

                            var86 = GameEngine.fixedToInt(var86 * var91);
                            var10 = 0;
                            if (var8 != 1193046) {
                                if (((var72) != 0)) {
                                    var85 = var69;
                                    var69 = var8 = var14 - var86;
                                    int var93 = var14 + 4;
                                    int var94 = var7 + 4;
                                    int var95 = roadPaletteValue2;
                                    boolean var96 = var89;
                                    int var97 = var81;
                                    int var98 = var65;
                                    int var99 = var5;
                                    int var100 = var6;
                                    int var101 = var9;
                                    int var102 = var94;
                                    int var103 = var93;
                                    int var104 = var85;
                                    int var105 = var8;
                                    int var106 = var101;
                                    int var107;
                                    int var108;
                                    int var109;
                                    if (var104 > var105) {
                                        if (var105 < var99) {
                                            var106 = var100 + (var101 - var100) * (var99 - var104) / (var105 - var104) + 1;
                                            var105 = var99;
                                        }

                                        var106--;
                                        var107 = var105;
                                        var109 = var106;
                                        var108 = var104;
                                    } else {
                                        if (var104 < var99) {
                                            var104 = var99;
                                        }

                                        var107 = var104;
                                        var109 = var100;
                                        var108 = var105;
                                    }

                                    int var110;
                                    if ((var110 = Math.max(var103, var102)) > var99) {
                                        if (var108 > var99) {
                                            if (var96) {
                                                GameEngine.graphics.setColor(var95);
                                                int var111 = var104;
                                                fillRectClipped(0, var100, Math.max(var105, var111), u_i_fo - var100);
                                            }

                                            if (var105 > var104) {
                                                GameEngine.graphics.setColor(var97);
                                                um_a_88(var108, var106, var104, var100, var107, var106);
                                                fillRectClipped(var107, var106, var108 - var107, u_i_fo - var106);
                                            }

                                            GameEngine.graphics.setColor(var98);
                                            um_a_88(var108, var106, var104, var100, var105, var109);
                                            if (var106 != var101) {
                                                fillRectClipped(var107, var106, var108 - var107, var101 - var106);
                                            }
                                        }

                                        GameEngine.graphics.setColor(var98);
                                        if (var110 > var108) {
                                            fillRectClipped(var108, var100, var110 - var108, var101 - var100);
                                        }
                                    }

                                    var78 = true;
                                    int var112 = var7;
                                    var10 = Math.max(var14, var112);
                                }

                                if (((var73) != 0)) {
                                    var85 = var70;
                                    var70 = var8 = var14 + var15 + var86;
                                    int var113 = var14 + var15 - 4;
                                    int var114 = var7 + var11 - 4;
                                    int var115 = roadPaletteValue;
                                    boolean var116 = var90;
                                    int var117 = var81;
                                    int var118 = var66;
                                    int var119 = var3;
                                    int var120 = var10;
                                    int var121 = var6;
                                    int var122 = var9;
                                    int var123 = var114;
                                    int var124 = var113;
                                    int var125 = var85;
                                    int var126 = var8;
                                    int var127 = var122;
                                    int var128;
                                    int var129;
                                    int var130;
                                    if (var125 < var126) {
                                        if (var126 > var119) {
                                            var127 = var121 + (var122 - var121) * (var119 - var125) / (var126 - var125) + 1;
                                            var126 = var119;
                                        }

                                        var127--;
                                        var128 = var126;
                                        var129 = var125;
                                        var130 = var127;
                                    } else {
                                        if (var125 > var119) {
                                            var125 = var119;
                                        }

                                        var128 = var125;
                                        var129 = var126;
                                        var130 = var121;
                                    }

                                    int var131;
                                    if ((var131 = Math.min(var124, var123)) < var119) {
                                        if (var129 < var119) {
                                            if (var116) {
                                                GameEngine.graphics.setColor(var115);
                                                int var132 = var125;
                                                int var133 = Math.min(var126, var132);
                                                int var134 = var125;
                                                fillRectClipped(var133, var121, u_i_fm - Math.min(var126, var134), u_i_fo - var121);
                                            }

                                            if (var126 < var125) {
                                                GameEngine.graphics.setColor(var117);
                                                um_a_88(var129, var127, var125, var121, var128, var127);
                                                fillRectClipped(var129, var127, var128 - var129, u_i_fo - var127);
                                            }

                                            GameEngine.graphics.setColor(var118);
                                            um_a_88(var129, var127, var125, var121, var126, var130);
                                            if (var127 != var122) {
                                                fillRectClipped(var125, var127, var128 - var129, var122 - var127);
                                            }
                                        }

                                        GameEngine.graphics.setColor(var118);
                                        if (var131 < var129) {
                                            if (var131 < var120) {
                                                var131 = var120;
                                            }

                                            fillRectClipped(var131, var121, var129 - var131, var122 - var121);
                                        }
                                    }

                                    var79 = true;
                                }
                            } else {
                                if (((var72) != 0)) {
                                    var78 = true;
                                }

                                if (((var73) != 0)) {
                                    var79 = true;
                                }
                            }
                        }

                        int var135 = var75;
                        int var136 = var74;
                        int var137 = var66;
                        int var138 = var65;
                        int var139 = var3;
                        int var140 = var5;
                        int var141 = var6;
                        int var142 = var9;
                        int var143 = var11;
                        int var144 = var15;
                        int var145 = var7;
                        int var146 = var14;
                        boolean var147 = var79;
                        boolean var148 = var78;
                        boolean groundHillFalling = isGroundHillFalling(var136);
                        boolean groundHillFalling2 = isGroundHillFalling(var135);
                        var136 = (var136 & 127) << 1;
                        var135 = (var135 & 127) << 1;
                        boolean var151 = var136 != 0 && !groundHillFalling;
                        boolean var152 = var135 != 0 && !groundHillFalling2;
                        if (!var148) {
                            int var153 = Math.min(Math.max(var146, var145) + 4, var139);
                            if (var140 < var153) {
                                int var154 = var138;
                                GameEngine.graphics.setColor(var138);
                                if (!groundHillFalling && !groundHillFalling2) {
                                    fillRectClipped(var140, var141, var153 - var140, var142 - var141);
                                } else if (var136 != 0 && var146 > var140) {
                                    int var155 = var142 - GameEngine.fixedToInt(GameEngine.tan(var136) * (var146 - var140 + 4));
                                    if (var142 >= u_i_fo && var155 < u_i_fo) {
                                        int var156 = u_i_fC;
                                        GameEngine.graphics.setColor(var156);
                                        um_a_88(var140, var155, var140, var142, var146, var142);
                                    }

                                    GameEngine.graphics.setColor(var154);
                                    um_a_88(var140, var155, var146, var142, var145, var141);
                                    if (var135 != 0) {
                                        int var157;
                                        if ((var157 = var141 - GameEngine.fixedToInt(GameEngine.tan(var135) * (var145 - var140 + 4))) < var155) {
                                            um_a_88(var140, var155, var145, var141, var140, var157);
                                        }
                                    } else if (var141 < var155) {
                                        um_a_88(var140, var141, var140, var155, var145, var141);
                                    }
                                } else {
                                    fillRectClipped(var140, var141, var153 - var140, var142 - var141);
                                    if (var135 != 0) {
                                        int var158 = var141 - GameEngine.fixedToInt(GameEngine.tan(var135) * (var145 - var140 + 4));
                                        um_a_88(var140, var158, var140, var141, var145, var141);
                                    }
                                }
                            }
                        }

                        if (!var147) {
                            var146 += var144;
                            var145 += var143;
                            int var159 = Math.max(Math.min(var146, var145) - 4, var140);
                            if (var139 > var159) {
                                int var160 = var137;
                                GameEngine.graphics.setColor(var137);
                                if (!var151 && !var152) {
                                    fillRectClipped(var159, var141, var139 - var159, var142 - var141);
                                } else if (var136 != 0 && var146 < var139) {
                                    int var161 = var142 - GameEngine.fixedToInt(GameEngine.tan(var136) * (var139 - var146 + 4));
                                    GameEngine.graphics.setColor(var160);
                                    if (var142 >= u_i_fo && var161 < u_i_fo) {
                                        int var162 = u_i_fD;
                                        GameEngine.graphics.setColor(var162);
                                        um_a_88(var146, var142, var139, var142, var139, var161);
                                    }

                                    um_a_88(var146, var142, var139, var161, var145, var141);
                                    if (var135 != 0) {
                                        int var163;
                                        if (var139 > var145
                                            && (var163 = var141 - GameEngine.fixedToInt(GameEngine.tan(var135) * (var139 - var145 + 4))) < var161) {
                                            um_a_88(var145, var141, var139, var161, var139, var163);
                                        }
                                    } else if (var141 < var161) {
                                        um_a_88(var145, var141, var139, var161, var139, var141);
                                    }
                                } else {
                                    fillRectClipped(var159, var141, var139 - var159, var142 - var141);
                                    if (var135 != 0 && var139 > var145) {
                                        int var164 = var141 - GameEngine.fixedToInt(GameEngine.tan(var135) * (var139 - var145 + 4));
                                        um_a_88(var139, var164, var145, var141, var139, var141);
                                    }
                                }
                            }
                        }
                    }
                }

                if (var9 >= u_i_fo) {
                    if ((var76 != 0) && u_ab_s[var64] != 0) {
                        u_i_fC = var65;
                        u_i_fD = var66;
                    } else {
                        u_i_fC = 16711935;
                        u_i_fD = 16711935;
                    }
                }

                if (var77 + 1 < 10) {
                    var64 = slotSegmentIndex[var77 + 1];
                }

                if ((u_ab_q[var64] & 32) != 0) {
                    var71 = 0;
                }
            }
        }

        u_ai_aL[10] = var5;
        u_ai_aM[10] = var4;

        for (int var165 = 0; var165 < racers.length; var165++) {
            projectRaceEntity(racers[var165], true);
        }

        for (int var166 = 0; var166 < itemProjectiles.length; var166++) {
            if (itemProjectiles[var166].isActive) {
                projectRaceEntity(itemProjectiles[var166], true);
            }
        }

        if (k_i_cB == 1) {
            k_i_cT = u_i_eR + 70;
            k_i_fT = (k_i_fT = u_i_eQ + 167) % u_i_eU;

            while (k_i_fT < 0) {
                k_i_fT = k_i_fT + u_i_eU;
            }

            boolean var167;
            label863: {
                byte var168 = segmentRoadsideImage[playerRacer.segmentIndex << 1];
                if (k_as_j[var168] != 5 && k_as_j[var168] != 11 && k_as_j[var168] != 6) {
                    byte var169 = 0;
                    if (raceTrackIndex[var169] != 3) {
                        var167 = true;
                        break label863;
                    }
                }

                var167 = false;
            }

            k_z_as = var167;
            if (k_i_fT >= -20 && k_i_fT <= 0 + u_i_fm + 20) {
                k_i_cS = var4 = k_i_fT - (0 + u_i_fm / 2);
            } else {
                k_i_cS >>= 1;
                k_z_as = false;
            }
        }

        boolean var170 = false;
        if (k_i_cE > 0 && (k_i_cE = k_i_cE - frameDeltaFixed) < 0) {
            k_i_cE = 0;
        }

        k_z_z = false;
        k_i_am = (slotCameraX[3] - slotCameraX[0]) / 10;

        for (int var171 = 7; var171 >= 0; var171--) {
            for (byte var172 = 0; var172 <= (var170 ? 11 : 0); var172 += 11) {
                var1 = var171 + var172;
                var5 = slotSegmentIndex[var1];
                um_e_321(0, 0, DeviceConfig.screenWidth, u_ai_aK[var1]);
                if ((var172 == 0 || slotSegmentIndex[var1] != slotSegmentIndex[var1 - var172]) && Math.abs(var65 = u_ai_q[var1]) < k_i_al) {
                    for (int var173 = 0; var173 < objectSlotsPerSegment; var173++) {
                        short var174;
                        if ((var174 = u_as_b[var5 * objectSlotsPerSegment + var173]) != 0
                            && var1 <= var172 + 10
                            && (var174 & '\uf000') == 4096
                            && (var174 & 768) != 0) {
                            drawSceneryObjectIfVisible(var174, var1, 0);
                        }
                    }
                }
            }
        }

        int var175 = 1;
        u_i_eD = u_i_fo;
        int var176 = u_i_fo;
        var67 = u_i_fq - u_i_fi;
        var68 = u_i_fm;

        for (int var177 = 0; var177 < 10; var177++) {
            int var178;
            if (u_ai_aS[var177] != 0 && u_ai_aS[var177 + 1] != 0 && Math.abs(var178 = u_ai_q[var177]) < k_i_al) {
                var70 = slotSegmentIndex[var177];
                u_ai_aK[var177] = var176;
                u_ai_aL[var177] = var67;
                u_ai_aM[var177] = var68;
                var71 = u_ai_aQ[var177];
                var72 = u_ai_aR[var177];
                var73 = u_ai_aS[var177];
                int var179 = u_ai_aQ[var177 + 1];
                int var180 = u_ai_aR[var177 + 1];
                var74 = u_ai_aS[var177 + 1];
                int var181 = segmentRoadFlags[var70] & 1;
                int var182 = segmentRoadFlags[var70] >> 1 & 1;
                if (var72 >= u_i_fp && var180 <= u_i_fo) {
                    if (var72 < var180) {
                        if (var72 < var176) {
                            var176 = var72 + 1;
                        }

                        u_ai_aK[var177] = var176;
                    } else if (var72 >= var180) {
                        int var183 = var72;
                        if (var72 >= u_i_eD) {
                            var183 = u_i_eD - 2;
                        } else if (var183 >= u_i_fo) {
                            var183 = u_i_fo - 2;
                        }

                        if (var180 < u_i_fp) {
                            var180 = u_i_fp;
                        }

                        if (var183 >= var180 && u_ai_aM[var177] > 0) {
                            int var184 = (var179 - var71 << 16) / (var180 - var72 - 1);
                            var8 = (var74 - var73 << 16) / (var180 - var72 - 1);
                            int var185 = (var71 << 16) + (var183 - var72) * var184;
                            int var186 = (var73 << 16) + (var183 - var72) * var8;
                            var184 <<= 1;
                            var8 <<= 1;
                            if (var181 + var182 >= laneDivisions) {
                                u_i_eD = var180;
                            } else {
                                if (segmentRoadsideImage[(var70 << 1) + 1] != 6) {
                                    Image[] images = k_aaimage_a[segmentRoadsideImage[var70 << 1]];

                                    while (var183 >= var180) {
                                        int var188 = 0;

                                        Image image;
                                        int var190;
                                        do {
                                            var190 = var75 = var186 >> 16;
                                            var75 >>= 1;
                                            var75 -= 25;
                                            if ((var75 = (var75 >> 3) + var188++) >= images.length - 1) {
                                                var75 = images.length - 1;
                                                (image = images[var75]).getWidth();
                                                break;
                                            }

                                            if (var75 < 0) {
                                                var75 = 0;
                                            }
                                        } while ((image = images[var75]).getWidth() << 1 < var190);

                                        int var191 = var185 >> 16;
                                        int var192 = k_as_k[var75] * var181;
                                        var191 += var192;
                                        if ((var190 = (var190 = var190 - var192) - var182 * k_as_k[var75]) > 0) {
                                            int width = image.getWidth();
                                            int var194 = var191 + (var190 >> 1);
                                            int var195 = width >> 1;
                                            int var196 = 1;

                                            while (width + (var196 - 1) * var195 < var190 >> 1) {
                                                var196++;
                                            }

                                            GameEngine.graphics.setClip(var191, var183, var190 >> 1, 2);

                                            for (int var197 = 0; var197 < var196; var197++) {
                                                if (var194 - (var196 - 1 - var197) * var195 > 0) {
                                                    GameEngine.graphics.drawImage(image, var194 - (var196 - 1 - var197) * var195, var183, 24);
                                                }
                                            }

                                            GameEngine.graphics.setClip(var194, var183, var190 >> 1, 2);

                                            for (int var198 = 0; var198 < var196; var198++) {
                                                if (var194 + (var196 - 1 - var198) * var195 < DeviceConfig.screenWidth) {
                                                    GameEngine.graphics
                                                        .drawRegion(image, 0, 0, width, 2, 2, var194 + (var196 - 1 - var198) * var195, var183, 20);
                                                }
                                            }

                                            GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                                        }

                                        var183 -= 2;
                                        var185 -= var184;
                                        var186 -= var8;
                                    }
                                } else {
                                    GameEngine.graphics.setColor(4009287);
                                    GameEngine.graphics.fillRect(-10, var180, screenWidth + 20, var72 - var180);
                                }

                                u_i_eD = var183 + 2;
                            }
                        }
                    }
                }
            }
        }

        u_ai_aL[10] = var67;
        u_ai_aM[10] = var68;

        for (int var199 = 7; var199 >= 0; var199--) {
            for (byte var200 = 0; var200 <= (var170 ? 11 : 0); var200 += 11) {
                var1 = var199 + var200;
                if ((var200 == 0 || slotSegmentIndex[var1] != slotSegmentIndex[var1 - var200]) && Math.abs(var66 = u_ai_q[var1]) < k_i_al) {
                    um_e_321(0, 0, DeviceConfig.screenWidth, u_ai_aK[var1]);
                    var5 = slotSegmentIndex[var1];
                    var14 = slotCameraDepth[var1];
                    if (var5 == 0 && var14 > 200) {
                        var6 = 16777215;
                        drawStartLineRow(3, var1, var6);
                        drawStartLineRow(2, var1, var6);
                        drawStartLineRow(1, var1, var6);
                        drawStartLineRow(0, var1, var6);
                    }

                    for (int var201 = 0; var201 < objectSlotsPerSegment; var201++) {
                        short var202;
                        if ((var202 = u_as_b[var5 * objectSlotsPerSegment + var201]) != 0 && var1 <= var200 + 10) {
                            if ((var202 & '\uf000') == 20480) {
                                drawSceneryObjectIfVisible(7, var1, -2560 + ((var202 & 15) << 9));
                            } else if ((var202 & '\uf000') == 28672) {
                                drawSceneryObjectIfVisible(8, var1, -1536 + ((var202 & 15) << 9));
                            } else if ((var202 & '\uf000') != 16384 && (var202 & '\uf000') != 40960) {
                                if ((var202 & '\uf000') == 4096) {
                                    boolean var203 = (var202 & 255) == k_i_cy;
                                    boolean var204 = (var202 & 2048) != 0;
                                    if ((var202 & 255) > 3 && !var203) {
                                        if ((var202 & 768) == 0) {
                                            drawSceneryObjectIfVisible(var202, var1, 0);
                                        }
                                    } else if (selectedEventCategory == 0 && var203 && var203 && u_ai_p[var5] != 1) {
                                        if (var204) {
                                            if (k_i_cv > roadHalfWidth - laneWidth || k_i_cv < -roadHalfWidth + laneWidth) {
                                                k_i_cv = (k_i_cx = -k_i_cx) > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints = RaceEffects.projectToScreen(var1, k_i_cv, 0, 0);
                                            var175 = k_i_cx > 0 ? 1 : 0;
                                            if (ints != null && k_ob_a != null) {
                                                k_ob_a.um_b_251(ints[0], ints[1], Math.min(ints[2], 4096), var175);
                                            }

                                            if (gameState == 42) {
                                                k_i_cv = k_i_cv + k_i_cx;
                                            }
                                        } else {
                                            if (k_i_cu > roadHalfWidth - laneWidth || k_i_cu < -roadHalfWidth + laneWidth) {
                                                k_i_cu = (k_i_cw = -k_i_cw) > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints2 = RaceEffects.projectToScreen(var1, k_i_cu, 0, 0);
                                            var175 = k_i_cw > 0 ? 1 : 0;
                                            if (ints2 != null && k_ob_a != null) {
                                                k_ob_a.um_b_251(ints2[0], ints2[1], Math.min(ints2[2], 4096), var175);
                                            }

                                            if (gameState == 42) {
                                                k_i_cu = k_i_cu + k_i_cw;
                                            }
                                        }
                                    }
                                } else if ((var202 & '\uf000') == 8192) {
                                    var176 = var1;
                                    short var207 = var202;
                                    var67 = (var202 & 3840) >> 8;
                                    byte var208 = 0;
                                    if (raceVariantIndex[var208] == var67) {
                                        var68 = var207 & 255;
                                        var208 = 0;
                                        int[][] ints3 = eventExtraInts[raceTrackIndex[var208]];
                                        var208 = 0;
                                        var70 = ((var69 = ints3[raceVariantIndex[var208]][var68]) & 28672) >> 12;
                                        boolean var210 = (var69 & 256) != 0;
                                        boolean var211 = (var69 & 32768) != 0;
                                        if ((
                                                var70 == playerRacer.lap
                                                    || var211
                                                    || var70 == playerRacer.lap + 1
                                                        && playerRacer.segmentIndex + 10 >= segmentCount + slotSegmentIndex[var176]
                                            )
                                            && (var210 && k_i_cB == 2 || !var210)) {
                                            var73 = var69 & 3072;
                                            if ((var69 & 0xFF000000) == -16777216) {
                                                int var212;
                                                switch (var212 = var69 & 0xFF) {
                                                    case 1:
                                                        if (selectedEventCategory != 6 || tutorialStep == 4) {
                                                            var4 = var69;
                                                            var76 = var176;
                                                            var3 = (var4 & 983040) >> 16;
                                                            var4 = -1536 + (var3 << 9);
                                                            int[] ints4;
                                                            if ((ints4 = RaceEffects.projectToScreen(var76, var4, 0, 0)) != null
                                                                && RaceEffects.k_ob_a != null
                                                                && (u_ab_c[slotSegmentIndex[var76]] & 1 << var3) == 0) {
                                                                if (k_ai_N[var3] != -99999) {
                                                                    k_ai_N[var3] = var4;
                                                                }

                                                                k_z_z = true;
                                                                RaceEffects.k_ob_a.um_b_251(ints4[0], ints4[1], Math.min(ints4[2], 4096), 0);
                                                            }
                                                        }
                                                        break;
                                                    case 2:
                                                    case 10:
                                                        if (var212 == 10
                                                            ? selectedEventCategory != 6 || tutorialStep >= 8
                                                            : selectedEventCategory != 6 || tutorialStep >= 7) {
                                                            boolean var214 = var212 == 10;
                                                            var4 = var69;
                                                            var76 = var176;
                                                            var4 = (var4 & 983040) >> 16;
                                                            int var215 = -1536 + (var4 << 9);
                                                            int[] ints5;
                                                            if ((ints5 = RaceEffects.projectToScreen(var76, var215, 0, 0)) != null
                                                                && RaceEffects.k_ob_c != null
                                                                && RaceEffects.u_oo_b != null
                                                                && (u_ab_d[slotSegmentIndex[var76]] & 1 << var4) == 0) {
                                                                if (var214) {
                                                                    RaceEffects.u_oo_b.um_b_251(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                } else {
                                                                    RaceEffects.k_ob_c.um_b_251(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case 3:
                                                    case 11:
                                                        if (selectedEventCategory != 6) {
                                                            int var217 = laneWidth >> 1;
                                                            var74 = (var69 & 983040) >> 16;
                                                            drawBoostPad(var217 + var74 * laneWidth - roadHalfWidth, var176, var212 == 11);
                                                        }
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 9:
                                                    default:
                                                        break;
                                                    case 7:
                                                        if (selectedEventCategory != 6 || tutorialStep >= 8) {
                                                            drawSceneryObjectIfVisible(7, var176, -2560 + ((var69 & 983040) >> 16 << 9));
                                                        }
                                                        break;
                                                    case 8:
                                                        drawSceneryObjectIfVisible(8, var176, -1536 + ((var69 & 983040) >> 16 << 9));
                                                }
                                            } else if ((var69 & 0xFF) > 3) {
                                                um_h_348(var69, var176, 0, var73);
                                            }
                                        }
                                    }
                                }
                            } else if (selectedEventCategory != 6) {
                                var12 = laneWidth >> 1;
                                int var218 = var202 & 15;
                                drawBoostPad(var12 + var218 * laneWidth - roadHalfWidth, var1, (var202 & '\uf000') == 40960);
                            }
                        }
                    }

                    if (dynamicRoadObjects != null) {
                        for (byte var219 = 0; var219 < dynamicRoadObjects.length; var219 += 4) {
                            var12 = dynamicRoadObjects[var219] & 65535;
                            int var220 = dynamicRoadObjects[var219] >>> 24;
                            var13 = dynamicRoadObjects[var219] >> 16 & 0xFF;
                            int[] ints6;
                            if (var12 == var5
                                && (
                                        ints6 = RaceEffects.projectToScreen(
                                            var1, dynamicRoadObjects[var219 + 1], dynamicRoadObjects[var219 + 2], dynamicRoadObjects[var219 + 3]
                                        )
                                    )
                                    != null) {
                                switch (var220) {
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                        RaceEffects.um_a_87(var13, ints6[0], ints6[1], Math.min(ints6[2] << 1, 4096), 1);
                                        break;
                                    default:
                                        new StringBuffer().append("some added item to be draw. type:").append(var220);
                                }
                            }
                        }
                    }
                }
            }

            for (byte var222 = 0; var222 <= (var170 ? 11 : 0); var222 += 11) {
                var1 = var199 + var222;
                um_e_321(0, 0, DeviceConfig.screenWidth, u_ai_aK[var1]);
                int var223;
                if ((var222 == 0 || slotSegmentIndex[var1] != slotSegmentIndex[var1 - var222])
                    && Math.abs(var223 = u_ai_q[var1]) < k_i_al
                    && var1 <= var222 + 10) {
                    RaceEntity[] var224 = u_aaor_a[var1];
                    short var225 = u_as_n[var1];

                    for (int var226 = 0; var226 < var225; var226++) {
                        var224[var226].um_a_62();
                    }
                }
            }
        }

        um_e_321(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        RaceEffects.km_h_611();
        RaceEffects.drawPopups();
        drawSpeedLines();
    }

    static int nextSegment(int var0) {
        if (++var0 >= segmentCount) {
            var0 = 0;
        }

        return var0;
    }

    static int previousSegment(int var0) {
        if (--var0 < 0) {
            var0 = segmentCount - 1;
        }

        return var0;
    }

    static int um_f_325(int var0) {
        return maybeBranchTableA[2];
    }

    static int um_g_334(int var0) {
        return maybeBranchTableA[3];
    }

    static int um_h_343(int var0) {
        return maybeBranchTableB[0];
    }

    static int um_i_352(int var0) {
        return maybeBranchTableB[1];
    }

    private static void projectRaceEntity(RaceEntity racer, boolean param1) { int var1 = param1 ? 1 : 0;
        racer.visibleSlot = -1;
        if (racer.isActive) {
            var1 = ((var1) != 0) ? 0 : 11;
            int var2 = -1;

            for (int var3 = var1; var3 < var1 + 10; var3++) {
                if (racer.segmentIndex == slotSegmentIndex[var3]) {
                    var2 = var3;
                    break;
                }
            }

            if (var2 >= 0) {
                racer.visibleSlot = var2;
                if ((var2 < var1 + 10 - 1 || var2 == var1 + 10 - 1 && racer.segmentProgress < cameraProgress) && racer.projectToScreen(var2)) {
                    short var4 = u_as_n[var2];
                    RaceEntity[] var5 = u_aaor_a[var2];
                    int var6 = 0;
                    if (var4 < var5.length) {
                        while (var6 < var4 && var5[var6].segmentProgress >= racer.segmentProgress) {
                            var6++;
                        }

                        for (int var7 = var4; var7 > var6; var7--) {
                            var5[var7] = var5[var7 - 1];
                        }

                        var5[var6] = racer;
                        u_as_n[var2]++;
                    }
                }
            }
        }
    }

    private static void um_f_329(int var0, int var1) {
        int var2 = var0 - u_i_fi;
        int var3 = var1 - u_i_fj;
        int var4 = var2;
        GameEngine.graphics.translate(var4, var3);
        u_i_fi = var0;
        u_i_fj = var1;
    }

    private static void um_e_321(int var0, int var1, int var2, int var3) {
        int var4 = 0 - u_i_fi;
        var1 -= u_i_fj;
        var0 = var4;
        GameEngine.um_b_268(GameEngine.graphics, var0, var1, var2, var3);
    }

    private static void fillRectClipped(int var0, int var1, int var2, int var3) {
        int var4;
        int var5 = (var4 = GameEngine.um_a_159(GameEngine.graphics)) + GameEngine.um_c_291(GameEngine.graphics);
        int var6;
        int var7 = (var6 = GameEngine.um_b_266(GameEngine.graphics)) + GameEngine.um_d_310(GameEngine.graphics);
        if (var0 < var5 && var0 + var2 >= var4 && var1 < var7 && var1 + var3 >= var6) {
            if (var0 < var4) {
                var4 -= var0;
                var0 += var4;
                var2 -= var4;
            }

            if (var0 + var2 >= var5) {
                var4 = var0 + var2 - var5;
                var2 -= var4;
            }

            if (var1 < var6) {
                var4 = var6 - var1;
                var1 += var4;
                var3 -= var4;
            }

            if (var1 + var3 >= var7) {
                var4 = var1 + var3 - var7;
                var3 -= var4;
            }

            var3 = var3;
            var2 = var2;
            var1 = var1;
            var0 = var0;
            GameEngine.um_c_293(GameEngine.graphics, var0, var1, var2, var3);
        }
    }

    private static int blendColors(int var0, int var1, int var2) {
        int var3 = 16711680;
        int var4 = -16777216;
        if (var2 <= 0) {
            return var1;
        }

        if (var2 >= 256) {
            return var0;
        }

        int var5 = 256 - var2;

        while (var3 > 0) {
            var4 |= (var0 & var3) * var2 + (var1 & var3) * var5 >> 8 & var3;
            var3 >>= 8;
        }

        return var4;
    }

    private static void drawSpeedLines() {
        if (playerRacer.boostTimer > 0) {
            int var0 = u_i_fm - 2;
            int var1 = u_i_fn - 2;
            int var2 = var0;
            int var3 = 1;
            int var4 = 1;
            int var5 = 1 - u_i_fi;
            var3 -= u_i_fj;
            var4 = var5;
            GameEngine.um_a_162(GameEngine.graphics, var4, var3, var2, var1);

            for (int var6 = 0; var6 < 10; var6++) {
                int var7;
                if ((((var7 = (((var6 % 2 == 1) ? 1 : 0) == 0) ? 1 : 0)) != 0) || playerRacer.driftDirection != 0) {
                    var2 = GameEngine.cos(k_aai_f[var6][0] - GameEngine.ANGLE_90) << 4;
                    var1 = GameEngine.cos(k_aai_f[var6][0]) << 4;
                    int var8 = (60 + k_aai_f[var6][1]) / 10;
                    if (k_aai_f[var6][0] >= 624 && k_aai_f[var6][0] <= 1416) {
                        var7 = playerRacer.driftDirection != 0 && (var7 != 0) ? 16740864 : 13683912;
                        GameEngine.graphics.setColor(var7);
                    } else {
                        var7 = playerRacer.driftDirection != 0 && ((var7) != 0) ? 16733184 : 16777215;
                        GameEngine.graphics.setColor(var7);
                    }

                    GameEngine.um_c_287(
                        RaceHudLayout.k_i_h + GameEngine.fixedToInt(var2 * 20),
                        RaceHudLayout.k_i_i + GameEngine.fixedToInt(var1 * 20),
                        RaceHudLayout.k_i_h - k_i_am + GameEngine.fixedToInt(var2 * var8),
                        RaceHudLayout.k_i_i + GameEngine.fixedToInt(var1 * var8)
                    );
                }
            }

            um_e_321(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        }
    }

    private static void randomizeSpeedLines() {
        for (int var0 = 0; var0 < 10; var0++) {
            k_aai_f[var0][0] = GameEngine.randomRange(0, GameEngine.ANGLE_FULL_CIRCLE);
            k_aai_f[var0][1] = GameEngine.randomRange(0, 50);
        }
    }

    private static void drawStartLineRow(int var0, int var1, int var2) {
        int var3 = laneDivisions >> 1;
        int var4 = segmentRoadFlags[var1] & 1;
        int var5 = segmentRoadFlags[var1] >> 1 & 1;
        int var6 = (roadHalfWidth << 1) / laneDivisions;
        var4 = slotCameraX[var1] + (var3 - var4) * -var6;
        var3 = slotCameraX[var1] + (var3 - var5) * var6;
        if ((var5 = GameEngine.fixedToInt((slotDirZ[var1] << 7) * var0) + slotCameraDepth[var1]) == 0) {
            var5 = 1;
        }

        int maybeCameraPresetParam2 = maybeCameraPresetParam;
        maybeCameraPresetParam2 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var5;
        int var8 = screenCenterX + GameEngine.fixedToInt(var4 * maybeCameraPresetParam2);
        int var9 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam2);
        var5 = maybeCameraPreset - GameEngine.fixedToInt(maybeSlotCameraY[var1] * maybeCameraPresetParam2);
        int var10;
        if ((var10 = GameEngine.fixedToInt((slotDirZ[var1] << 7) * (var0 + 1)) + slotCameraDepth[var1]) == 0) {
            var10 = 1;
        }

        int maybeCameraPresetParam3 = maybeCameraPresetParam;
        maybeCameraPresetParam3 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var10;
        int var12 = screenCenterX + GameEngine.fixedToInt(var4 * maybeCameraPresetParam3);
        int var13 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam3);
        var10 = maybeCameraPreset - GameEngine.fixedToInt(maybeSlotCameraY[var1] * maybeCameraPresetParam3);
        var2 = var2;
        GameEngine.graphics.setColor(var2);
        um_a_88(var8, var5, var12, var10, var13, var10);
        um_a_88(var8, var5, var13, var10, var9, var5);
        var2 = 16711680;
        GameEngine.graphics.setColor(var2);

        for (; var4 <= slotCameraX[var1]; var4 += var6 >> 1) {
            var3 -= var6 >> 1;
            var2 = (var0 & 1) == 0 ? 0 : var6 >> 1;
            if ((slotCameraX[var1] - var4) % var6 == var2) {
                var8 = screenCenterX + GameEngine.fixedToInt(var4 * maybeCameraPresetParam2);
                var9 = screenCenterX + GameEngine.fixedToInt((var4 + (var6 >> 1)) * maybeCameraPresetParam2);
                var12 = screenCenterX + GameEngine.fixedToInt(var4 * maybeCameraPresetParam3);
                var13 = screenCenterX + GameEngine.fixedToInt((var4 + (var6 >> 1)) * maybeCameraPresetParam3);
                um_a_88(var8, var5, var12, var10, var13, var10);
                um_a_88(var8, var5, var13, var10, var9, var5);
                var8 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam2);
                var9 = screenCenterX + GameEngine.fixedToInt((var3 - (var6 >> 1)) * maybeCameraPresetParam2);
                var12 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam3);
                var13 = screenCenterX + GameEngine.fixedToInt((var3 - (var6 >> 1)) * maybeCameraPresetParam3);
                um_a_88(var8, var5, var12, var10, var13, var10);
                um_a_88(var8, var5, var13, var10, var9, var5);
            }
        }
    }

    private static void loadDriverStats() {
        if (k_aai_g == null) {
            int var0;
            k_aai_g = new int[var0 = um_i_349()][24];
            k_aaai_a = new int[var0][2][];

            try {
                GameEngine.um_a_143("/3");

                for (int var1 = 0; var1 < var0; var1++) {
                    GameEngine.um_w_426(var1);
                    k_aai_g[var1][1] = GameEngine.readByte() & 0xFF;
                    k_aai_g[var1][2] = GameEngine.readByte() & 0xFF;
                    k_aai_g[var1][3] = GameEngine.readByte() & 0xFF;
                    k_aai_g[var1][4] = GameEngine.readByte() & 0xFF;
                    k_aai_g[var1][5] = GameEngine.readShortLE();
                    k_aai_g[var1][6] = GameEngine.readShortLE();
                    k_aai_g[var1][0] = kmhToFixedMetersPerSecond(GameEngine.readShortLE());
                    int var2 = GameEngine.readByte() & 0xFF;
                    k_aaai_a[var1][0] = new int[var2 + 1];
                    k_aaai_a[var1][0][0] = 0;

                    for (int var3 = 0; var3 < var2; var3++) {
                        k_aaai_a[var1][0][var3 + 1] = kmhToFixedMetersPerSecond(GameEngine.readShortLE());
                    }

                    var2 = GameEngine.readByte() & 0xFF;
                    k_aaai_a[var1][1] = new int[var2 + 1];
                    k_aaai_a[var1][1][0] = 0;

                    for (int var4 = 0; var4 < var2; var4++) {
                        k_aaai_a[var1][1][var4 + 1] = milliToFixed(GameEngine.readShortLE());
                    }

                    k_aai_g[var1][7] = GameEngine.readShortLE() << DeviceConfig.fixedPointShift;
                    int[] ints = k_aai_g[var1];
                    int var6 = GameEngine.readShortLE();
                    byte var7 = 8;
                    ints[8] = convertFixedPointBits(var6, 8, DeviceConfig.fixedPointShift);
                    k_aai_g[var1][9] = (GameEngine.readByte() & 0xFF) * GameEngine.ANGLE_FULL_CIRCLE / 360;
                    k_aai_g[var1][10] = GameEngine.readShortLE();
                    k_aai_g[var1][11] = GameEngine.readByte() & 0xFF;

                    for (int var8 = 0; var8 < 11; var8++) {
                        k_aai_g[var1][var8 + 12] = GameEngine.readByte() & 0xFF;
                    }

                    k_aai_g[var1][23] = (GameEngine.readByte() & 0xFF) * 10;
                }

                GameEngine.closePackStream();
                return;
            } catch (Exception e) {
            }
        }
    }

    static final void applyDriverStats(int var0, RaceEntity racer) {
        if (k_aai_g == null) {
            loadDriverStats();
        }

        int var2 = k_aaai_a[var0][0].length;
        racer.gearTopSpeeds = new int[var2];

        for (int var3 = 0; var3 < var2; var3++) {
            racer.gearTopSpeeds[var3] = k_aaai_a[var0][0][var3];
        }

        racer.maybeBoostSpeedLimit = racer.getTopSpeed() + racer.getTopSpeed() / 10;
        var2 = k_aaai_a[var0][1].length;
        racer.gearAccelResistance = new int[var2];

        for (int var4 = 0; var4 < var2; var4++) {
            racer.gearAccelResistance[var4] = k_aaai_a[var0][1][var4];
            if (racer.gearAccelResistance[var4] == 0) {
                racer.gearAccelResistance[var4] = 5000;
            }
        }

        racer.baseDeceleration = k_aai_g[var0][7];
        racer.baseSteeringRate = k_aai_g[var0][9];
        racer.mass = k_aai_g[var0][10];
        racer.driftMinSpeed = RacerTuning.DRIFT_MIN_SPEED;
        racer.hitboxWidths = new int[12];

        for (int var5 = 0; var5 < 12; var5++) {
            racer.hitboxWidths[var5] = k_aai_g[var0][var5 + 12];
        }

        racer.um_a_87(0, 0, 0, 0, 0);
    }

    private static int getDriverSpriteId(int var0) {
        return k_aai_g[getDriverField(var0, 0)][1];
    }

    private static int getDriverSecondarySpriteId(int var0) {
        return k_aai_g[getDriverField(var0, 0)][2];
    }

    private static int getDriverPortraitSpriteId(int var0) {
        return k_aai_g[getDriverField(var0, 0)][3];
    }

    private static int getDriverNameTextId(int var0) {
        return k_aai_g[getDriverField(var0, 0)][5];
    }

    private static int getCharacterTypeForSprite(int var0) {
        switch (var0) {
            case 40:
                return 0;
            case 41:
            case 43:
            case 45:
            case 47:
            case 49:
            default:
                return 0;
            case 42:
                return 1;
            case 44:
                return 5;
            case 46:
                return 2;
            case 48:
                return 4;
            case 50:
                return 3;
        }
    }

    static RaceEntity um_a_69(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (racers[var1].racerId == var0) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void um_G_19() {
        int var0 = 0;
        int[][] ints = eventParams[raceTrackIndex[var0]];
        var0 = (byte)0;
        var0 = ints[raceVariantIndex[var0]][16];
        if (selectedEventCategory == 6) {
            var0 = 2;
        }

        racers = new RaceEntity[var0];

        for (int var2 = 0; var2 < var0 - 1; var2++) {
            racers[var2] = new RaceEntity();
        }
    }

    private static void um_H_22() {
        if (k_ai_P != null) {
            k_ai_P = null;
        }

        k_ai_P = new int[10];

        for (int var0 = 0; var0 < k_ai_P.length; var0++) {
            k_ai_P[var0] = -1;
        }

        k_ai_P[0] = u_i_bv;
        k_i_an = 1;

        for (int var1 = 0; var1 < racers.length - 1; var1++) {
            racers[var1].racerId = var1;

            int var2;
            do {
                var2 = u_i_bv;
                int var3 = 0;

                int var4;
                while (true) {
                    if (var3 >= k_aas_a.length) {
                        var4 = -1;
                        break;
                    }

                    short var5 = k_as_d[var3];
                    if (var2 < var5) {
                        var4 = var3;
                        break;
                    }

                    var2 -= var5;
                    var3++;
                }

                var2 = var4;
                short var6 = k_as_d[var2];
                int var7 = 0;

                for (int var8 = 0; var8 < var2; var8++) {
                    var7 += k_as_d[var8];
                }

                int var9 = 0;
                int[] ints = new int[var6];
                byte var11 = 0;
                if (um_H_23(raceTrackSlot[var11]) != -1) {
                    for (int var12 = 0; var12 < var6; var12++) {
                        var4 = getDriverField(var12 + var7, 8);
                        var11 = 0;
                        if (var4 == um_H_23(raceTrackSlot[var11])) {
                            ints[var9++] = var12;
                        }
                    }
                } else {
                    while (var9 < var6) {
                        ints[var9] = var9++;
                    }
                }

                int var13 = ints[GameEngine.randomRange(0, 6)];
                boolean var14 = false;

                for (int var15 = 0; var15 < k_ai_P.length; var15++) {
                    if (k_ai_P[var15] == var13) {
                        var14 = true;
                        break;
                    }
                }

                if (!var14) {
                    k_ai_P[k_i_an] = var13;
                    k_i_an++;
                    var4 = var13;
                } else {
                    var4 = -1;
                }

                var2 = var4;
                racers[var1].k_i_aq = var2;
            } while (racers[var1].k_i_aq == -1);

            racers[var1].spriteId = getDriverSpriteId(var2);
            racers[var1].maybeSecondarySpriteId = getDriverSecondarySpriteId(var2);
            racers[var1].driverName = GameEngine.um_b_241(getDriverNameTextId(var2));
            racers[var1].characterType = getCharacterTypeForSprite(racers[var1].spriteId);
            racers[var1].initAsAiRacer(var1);
            if (selectedEventCategory == 6) {
                racers[var1].isActive = false;
            }
        }
    }

    private static void um_I_25() {
        playerRacer.paletteIndex = 0;
        menuSprites[playerSpriteId].um_a_70(0);
        menuSprites[playerSpriteId].um_a_80(0, 1, 127);
        playerRacer.allStarAnimFrameCount = menuSprites[playerSpriteId].um_a_65(3);
        playerRacer.allStarLoopFrames = 1;

        for (int var0 = 0; var0 < 10; var0++) {
            UCls_c.um_a_79(playerSpriteId, var0, 3);
        }

        UCls_c.um_b_249(playerSpriteId, 4, 3);

        for (int var1 = 43; var1 <= 48; var1++) {
            UCls_c.um_a_79(playerSpriteId, var1, 3);
        }

        UCls_c.um_a_79(playerSpriteId, 23, 3);
        UCls_c.um_b_249(playerSpriteId, 2, 3);
        UCls_c.um_b_249(playerSpriteId, 5, 3);
        RaceEntity.k_ok_a = menuSprites[playerSpriteId];
        RaceEntity.u_ok_b = menuSprites[51];
        RaceEntity.u_i_E = menuSprites[playerSpriteId].um_a_65(2);
        RaceEntity.u_ok_c = menuSprites[56];
        RaceEntity.u_oo_h = new AlphaSpriteAnimator(playerSpriteId, 2, RacerTuning.WALL_CRASH_TIME, 1, false);
        RaceEntity.u_oo_i = new AlphaSpriteAnimator(52, 0, RacerTuning.WALL_CRASH_TIME, 1, false);
    }

    private static void km_ae_362() {
        for (int var0 = 0; var0 < racers.length; var0++) {
            int var1 = racers[var0].spriteId;
            if (racers[var0].spriteId != playerSpriteId) {
                racers[var0].paletteIndex = 0;
                racers[var0].allStarAnimFrameCount = menuSprites[var1].um_a_65(3);
                racers[var0].allStarLoopFrames = 1;
                menuSprites[racers[var0].spriteId].um_a_80(0, 1, 127);
                UCls_c.um_a_101(var1, 5, 3, true);
                UCls_c.um_a_101(var1, 2, 3, true);
            }
        }

        for (int i = 0; i < um_i_349(); i++) {
            int var3;
            if ((var3 = getDriverSpriteId(i)) != playerSpriteId) {
                unloadMenuSprite(var3);
            }
        }
    }

    private static void setupProjectileSprites() {
        for (int var0 = 0; var0 < k_ai_O.length; var0++) {
            int var1 = menuSprites[k_ai_O[var0]].um_a_61();

            for (int var2 = 0; var2 < var1; var2++) {
                UCls_c.um_a_79(k_ai_O[var0], var2, 3);
            }
        }

        for (int var3 = 0; var3 < k_ai_O.length; var3++) {
            unloadMenuSprite(k_ai_O[var3]);
        }
    }

    private static void um_L_34() {
        requireMenuSprite(playerSpriteId);
        requireMenuSprite(54);
        requireMenuSprite(51);
        requireMenuSprite(56);
        requireMenuSprite(57);
        requireMenuSprite(30);
        requireMenuSprite(31);
        requireMenuSprite(33);
        requireMenuSprite(34);
        requireMenuSprite(32);
        requireMenuSprite(61);
        requireMenuSprite(13);
        requireMenuSprite(14);
        requireMenuSprite(11);
        if (selectedEventCategory == 6) {
            requireMenuSprite(12);
        }

        requireMenuSprite(29);
        requireMenuSprite(25);
        if (menuSprites[24] == null) {
            requireMenuSprite(24);
        }

        requireMenuSprite(26);
        requireMenuSprite(27);
        requireMenuSprite(55);
        requireMenuSprite(28);

        for (int var0 = 0; var0 < k_ai_O.length; var0++) {
            requireMenuSprite(k_ai_O[var0]);
        }

        byte var1 = 0;
        if (raceEventType[var1] == 4) {
            requireMenuSprite(38);
        }

        for (int i = 0; i < um_i_349(); i++) {
            requireMenuSpriteWith(getDriverSpriteId(i), 1, false, false);
        }

        requireMenuSprite(58);
        requireMenuSprite(63);
    }

    private static void releaseResultPicture(SoundManager var0) {
        if (var0 != null) {
            if (var0.sprite != null) {
                var0.sprite.um_a_62();
            }

            var0.sprite = null;
        }
    }

    private static void um_J_30(int var0) {
        switch (var0) {
            case 19:
                UCls_c.um_a_76(61, 22);
                prepareMenuSprite(61);
                return;
            case 20:
                prepareMenuSprite(13);
                prepareMenuSprite(14);
                menuSprites[11].um_a_83(0, 0, -1, -1);
                menuSprites[11].um_b_238();
                if (selectedEventCategory == 6) {
                    prepareMenuSprite(12);
                    return;
                }
                break;
            case 21:
                prepareMenuSprite(51);
                return;
            case 22:
                menuSprites[31].um_a_76(0, 187);
                return;
            case 23:
                menuSprites[58].um_b_246(0, 1);
                prepareMenuSprite(58);
                return;
            case 24:
                var0 = -872415232 | maybeOverlayColor & 16777215;
                menuSprites[54].um_a_76(0, var0);
                prepareMenuSprite(54);
                prepareMenuSprite(63);
                return;
            case 25:
                AnimatedSprite sprite;
                (sprite = menuSprites[25]).um_a_79(0, 18, -1);

                for (int var2 = 0; var2 <= 8; var2++) {
                    AnimatedSprite sprite2 = menuSprites[25];
                    int var4 = var2;
                    sprite2.um_a_79(0, var4, -1);
                }

                AnimatedSprite sprite3;
                (sprite3 = menuSprites[31]).um_b_249(0, 0, -1);
            case 26:
        }
    }

    private static void um_b_271(boolean param0) { int var0 = param0 ? 1 : 0;
        switch (u_i_be) {
            case 0:
                if (((var0) != 0)) {
                    um_c_294(false);
                } else {
                    k_aaai_c = null;
                    unloadMenuSprite(1);
                    unloadMenuSprite(2);
                    unloadMenuSprite(10);
                    unloadMenuSprite(59);

                    for (int i = 0; i < um_i_349(); i++) {
                        if ((var0 = ((getDriverSpriteId(i)))) >= 0) {
                            unloadMenuSprite(var0);
                        }

                        int var2;
                        if ((var2 = getDriverPortraitSpriteId(i)) >= 0 && i != u_i_bP) {
                            unloadMenuSprite(var2);
                        }
                    }

                    k_aimage_b[3] = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }
                }

                byte var3 = 0;
                int var4 = 0 + raceTrackIndex[var3];

                try {
                    GameEngine.um_a_143("/7");
                    byte[] bytes = GameEngine.um_a_72(var4);
                    GameEngine.closePackStream();
                    DataInputStream in;
                    k_as_p = new short[(k_i_fS = (in = new DataInputStream(new ByteArrayInputStream(bytes))).readShort()) * 3];

                    for (int var7 = 0; var7 < k_i_fS; var7++) {
                        k_as_p[var7 * 3] = in.readShort();
                        k_as_p[var7 * 3 + 1] = in.readByte();
                        k_as_p[var7 * 3 + 2] = in.readByte();
                    }
                } catch (Exception e) {
                    new StringBuffer().append("loadMiniMap: ").append(e);
                }

                k_ai_aU = AnimatedSprite.sharedDecodeBuffer;
                um_y_431();
                return;
            case 1:
                return;
            case 2:
                return;
            case 3:
                return;
            case 4:
                return;
            case 5:
                if ((var0 == 0)) {
                    slotSegmentIndex = new int[22];
                    slotCameraX = new int[22];
                    slotCameraDepth = new int[22];
                    maybeSlotCameraY = new int[22];
                    u_ai_q = new int[22];
                    slotDirX = new int[22];
                    slotDirZ = new int[22];
                    slotDirY = new int[22];
                    u_ai_aJ = new int[22];
                    u_ai_aK = new int[22];
                    u_ai_aL = new int[22];
                    u_ai_aM = new int[22];
                    u_as_n = new short[22];
                    u_aaor_a = new RaceEntity[22][10];
                    u_ai_aQ = new int[22];
                    u_ai_aR = new int[22];
                    u_ai_aS = new int[22];
                    u_ai_aN = new int[22];
                    u_ai_aO = new int[22];
                    u_ai_aP = new int[22];
                    u_ai_aY = new int[4];
                    return;
                }
                break;
            case 6:
                byte var9 = 0;
                um_K_33(raceTrackIndex[var9]);
                engineClassPercent = 70 + 15 * u_as_a[18];
                if (selectedEventCategory == 6) {
                    engineClassPercent = 70;
                    return;
                }
                break;
            case 7:
                GameEngine.um_a_143("/9");
                if (menuSprites[3] == null) {
                    menuSprites[3] = loadSpriteImpl(3, 1, 255, false, false);
                }

                if (u_i_eI >= 0) {
                    um_a_119(u_i_eI, false);
                }

                if (u_i_eP >= 0) {
                    um_a_119(u_i_eP, false);
                }

                GameEngine.closePackStream();
                u_i_eW = k_ai_al[5];
                k_i_dG = k_ai_al[7];
                k_i_dH = k_ai_al[9];
                if (u_i_eI >= 0) {
                    menuSprites[u_i_eI].um_a_70(0);
                    menuSprites[u_i_eI].um_a_83(0, 0, -1, -1);
                    menuSprites[u_i_eI].um_b_238();
                    u_i_eN = menuSprites[u_i_eI].um_f_325(0);
                    menuSprites[u_i_eI].um_g_334(0);
                } else {
                    u_i_eN = DeviceConfig.screenWidth << 1;
                }

                var0 = (u_i_eN);
                u_i_eO = (u_i_eN << DeviceConfig.fixedPointShift) / 360;
                u_i_eV = (u_i_eU = DeviceConfig.screenWidth << 1) << DeviceConfig.fixedPointShift;
                if (u_i_eP >= 0) {
                    menuSprites[u_i_eP].um_a_83(0, 0, -1, -1);
                    menuSprites[u_i_eP].um_b_238();
                }

                k_aaimage_a = new Image[k_as_j.length][147];
                k_aimage_c = new Image[k_as_j.length];
                GameEngine.um_a_143("/10");
                u_i_bf = 0;
                return;
            case 8:
                if (k_aimage_a == null) {
                    k_aimage_a = new Image[3];
                }

                if (k_aai_i == null) {
                    k_aai_i = new int[3][];
                }

                try {
                    k_aimage_a[0] = loadImageFromPack(1);
                    k_aimage_a[1] = loadImageFromPack(2);
                    k_aimage_a[2] = loadImageFromPack(0);
                    break;
                } catch (Exception e2) {
                    return;
                }
            case 9:
                k_aimage_c[u_i_bf] = loadImageFromPack(k_as_j[u_i_bf]);
                if (++u_i_bf < k_as_j.length) {
                    u_i_be--;
                    return;
                }

                u_i_bf = 0;
                return;
            case 10:
                int var11 = u_i_bf++;
                if (k_aimage_c[var11] != null) {
                    k_i_fL = k_aimage_c[var11].getWidth();
                    k_i_fM = k_aimage_c[var11].getHeight();
                    if (k_ai_am == null || k_ai_am.length != k_i_fL * k_i_fM) {
                        k_ai_am = null;
                        k_ai_am = new int[k_i_fL * k_i_fM];
                    }

                    getImageRgb(k_aimage_c[var11], k_ai_am, 0, k_i_fL, 0, 0, k_i_fL, k_i_fM);
                    k_aimage_c[var11] = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    var0 = 0;
                    int var12 = 0;
                    if (k_i_cB == 2) {
                        var12 = (k_i_cA - 50 << 7) / 100;
                        var0 = 1052693;
                    }

                    um_a_213(k_ai_am, k_aaimage_a[var11], 25, 1200, k_ai_al[3], k_ai_al[4], k_ai_al[2], var0, var12);
                }

                if (u_i_bf < k_as_j.length) {
                    u_i_be--;
                    return;
                }

                u_i_bf = 0;
                return;
            case 11:
                k_as_k = new short[147];

                for (int var13 = 0; var13 < 147; var13++) {
                    if (k_aaimage_a[0][var13] != null) {
                        k_as_k[var13] = (short)(k_aaimage_a[0][var13].getWidth() / (laneDivisions >> 1));
                    }
                }

                k_ai_am = null;
                convertBoostPadImages();
                createHazeGradientImage(0, 40, 20);
                GameEngine.closePackStream();
                return;
            case 12:
                GameEngine.um_j_358();
                GameEngine.um_a_147(k_str_k, 2);
                GameEngine.closePackStream();
                if (!u_z_G || u_i_bK == 0) {
                    GameEngine.um_a_143("/3");
                    um_G_19();
                    (playerRacer = new RaceEntity(0)).k_i_aq = getDriverField(u_i_bv, 0);
                    applyDriverStats(playerRacer.k_i_aq, playerRacer);
                    playerSpriteId = getDriverSpriteId(u_i_bv);
                    playerSecondarySpriteId = getDriverSecondarySpriteId(u_i_bv);
                    playerRacer.spriteId = playerSpriteId;
                    playerRacer.maybeSecondarySpriteId = playerSecondarySpriteId;
                    playerRacer.driverName = GameEngine.um_b_241(getDriverNameTextId(u_i_bv));
                    playerRacer.characterType = getCharacterTypeForSprite(playerSpriteId);
                    racers[racers.length - 1] = playerRacer;
                    GameEngine.closePackStream();
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                itemProjectiles = new RaceEntity[10];

                for (int var14 = 0; var14 < 10; var14++) {
                    itemProjectiles[var14] = new RaceEntity(2);
                    itemProjectiles[var14].gearTopSpeeds = new int[1];
                    itemProjectiles[var14].gearTopSpeeds[0] = 341333;
                }
                break;
            case 13:
                if (!u_z_G || u_i_bK == 0) {
                    um_H_22();
                }

                GameEngine.closePackStream();
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 14:
                GameEngine.um_j_358();
                GameEngine.um_a_147(k_str_k, 3);
                GameEngine.closePackStream();
                return;
            case 15:
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 16:
                um_L_34();
                GameEngine.um_a_143("/9");
                return;
            case 17:
                while (u_i_bf < 64 && !k_az_a[u_i_bf]) {
                    u_i_bf++;
                    u_i_bi++;
                }

                if (u_i_bf < 64) {
                    boolean var15 = false;
                    if (u_i_bf == 14) {
                        var15 = true;
                    }

                    if (u_i_bf == 29) {
                        var15 = true;
                    }

                    um_a_119(u_i_bf, var15);
                    if (u_i_bf == 29) {
                        AnimatedSprite sprite;
                        (sprite = menuSprites[29]).um_a_79(0, 21, -1);
                    }

                    k_az_a[u_i_bf] = false;
                    u_i_bf++;
                    u_i_be--;
                    return;
                }

                u_i_bf = 0;
                GameEngine.closePackStream();
                return;
            case 18:
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                um_J_30(u_i_be);
                return;
            case 27:
                k_ok_a = menuSprites[61];
                RaceEffects.km_a_87();
                RaceEntity.u_oo_a = new AlphaSpriteAnimator(false);
                byte var17 = 0;
                um_V_56(raceTrackIndex[var17]);
                UCls_c.um_b_249(24, 0, 3);
                unloadMenuSprite(24);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                menuSprites[29].paletteCount = 1;
                UCls_v.um_b_249(29, 0, 3);
                UCls_c.um_b_249(29, 3, 3);
                UCls_c.um_b_249(29, 1, 3);
                UCls_c.um_b_249(29, 2, 3);
                UCls_v.um_b_249(26, 0, 3);
                unloadMenuSprite(26);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                UCls_v.um_b_249(30, 7, 3);
                UCls_v.um_b_249(30, 3, 3);
                UCls_c.um_b_249(30, 6, 3);
                UCls_v.um_a_79(30, 19, 3);
                UCls_c.um_b_249(30, 0, 3);
                UCls_c.um_b_249(30, 1, 3);
                UCls_c.um_b_249(30, 8, 3);
                UCls_c.um_b_249(30, 2, 3);
                unloadMenuSprite(30);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                UCls_c.um_b_249(57, 0, 3);
                unloadMenuSprite(57);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                UCls_c.um_b_249(31, 0, 3);
                UCls_c.um_b_249(31, 2, 3);
                UCls_c.um_b_249(27, 0, 3);
                unloadMenuSprite(27);
                UCls_c.um_b_249(33, 0, 3);
                unloadMenuSprite(33);
                UCls_c.um_b_249(55, 0, 3);
                UCls_c.um_b_249(55, 1, 3);
                UCls_c.um_b_249(55, 2, 3);
                unloadMenuSprite(55);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                UCls_c.um_b_249(34, 0, 3);
                unloadMenuSprite(34);
                UCls_c.um_b_249(32, 0, 3);
                unloadMenuSprite(32);
                UCls_c.um_a_76(28, 0);
                UCls_c.um_a_76(28, 1);
                UCls_c.um_a_76(28, 2);
                unloadMenuSprite(28);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                for (int var18 = 0; var18 < racers.length; var18++) {
                    racers[var18].u_oo_b = new AlphaSpriteAnimator(false);
                    racers[var18].u_oo_e = new AlphaSpriteAnimator(false);
                    racers[var18].u_oo_f = new AlphaSpriteAnimator(false);
                    racers[var18].u_oo_d = new AlphaSpriteAnimator(false);
                    racers[var18].u_oo_c = new AlphaSpriteAnimator(false);
                    racers[var18].u_ob_a = new UCls_b(false);
                    racers[var18].u_oo_g = new AlphaSpriteAnimator(false);
                }

                UCls_v.um_a_79(25, 21, 3);
                return;
            case 28:
                return;
            case 29:
                km_ae_362();
                setupProjectileSprites();
                return;
            case 30:
                um_I_25();
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 31:
                u_i_bf = 0;
                GameEngine.um_a_143("/12");
                return;
            case 32:
                um_am_229();
                return;
            case 33:
                prepareRaceSprites();
                return;
            case 34:
                for (int var19 = 0; var19 < 92; var19++) {
                    int var20 = var19;
                    k_aok_c[var20] = null;
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 35:
                byte var21 = 0;
                switch (raceTrackSlot[var21]) {
                    case 0:
                        k_i_ex = 0;
                        return;
                    case 1:
                        k_i_ex = 1;
                        return;
                    case 2:
                    case 4:
                        k_i_ex = 2;
                        return;
                    case 3:
                    case 5:
                        k_i_ex = 3;
                    default:
                        return;
                }
            case 36:
                return;
            case 37:
                return;
            case 38:
                GameEngine.atan2(100, 0);
                k_i_cE = 0;
                return;
            case 39:
                isRaceLoaded = false;
        }
    }

    private static void um_c_294(boolean var0) {
        if (var0) {
            slotSegmentIndex = null;
            slotCameraX = null;
            slotCameraDepth = null;
            maybeSlotCameraY = null;
            u_ai_q = null;
            slotDirX = null;
            slotDirZ = null;
            slotDirY = null;
            u_ai_aJ = null;
            u_ai_aK = null;
            u_ai_aL = null;
            u_ai_aM = null;
            u_as_n = null;
            u_aaor_a = null;
            u_ai_aQ = null;
            u_ai_aR = null;
            u_ai_aS = null;
            u_ai_aN = null;
            u_ai_aO = null;
            u_ai_aP = null;
            u_ai_aY = null;
            k_as_p = null;
        }

        k_ok_a = null;
        RaceEntity.u_ok_b = null;
        RaceEntity.k_ok_a = null;
        RaceEntity.u_oo_a = null;
        RaceEntity.u_ok_c = null;
        RaceEntity.u_oo_h = null;
        RaceEntity.u_oo_i = null;
        unloadMenuSprite(playerSpriteId);
        unloadMenuSprite(54);
        unloadMenuSprite(51);
        unloadMenuSprite(56);
        unloadMenuSprite(55);
        unloadMenuSprite(57);
        unloadMenuSprite(30);
        unloadMenuSprite(31);
        unloadMenuSprite(33);
        unloadMenuSprite(34);
        unloadMenuSprite(32);
        unloadMenuSprite(13);
        unloadMenuSprite(61);
        UCls_c.um_b_246(61, 22);
        unloadMenuSprite(11);
        unloadMenuSprite(12);
        unloadMenuSprite(14);
        unloadMenuSprite(25);
        unloadMenuSprite(29);
        unloadMenuSprite(24);
        unloadMenuSprite(26);
        unloadMenuSprite(27);
        unloadMenuSprite(28);

        for (int var1 = 0; var1 < k_ai_O.length; var1++) {
            unloadMenuSprite(k_ai_O[var1]);
        }

        unloadMenuSprite(58);
        releaseResultPicture(k_ow_a);
        releaseResultPicture(null);
        unloadMenuSprite(63);
        UCls_c.um_b_246(52, 0);
        UCls_c.um_b_246(52, 1);
        UCls_c.um_b_246(52, 2);
        UCls_c.um_b_246(52, 3);
        UCls_c.um_b_246(52, 4);
        UCls_c.um_b_246(52, 5);
        UCls_c.um_c_283(52, 0);
        RaceEffects.um_f_323();
        if (k_i_cz >= 0) {
            UCls_c.um_c_283(24, k_i_cz);
        }

        UCls_c.um_c_283(57, 0);
        UCls_c.um_c_283(30, 0);
        if (k_az_c != null) {
            for (int var2 = 0; var2 < 92; var2++) {
                if (k_az_c[var2 << 2]) {
                    k_az_c[var2 << 2] = false;
                    if (k_az_c[(var2 << 2) + 1]) {
                        k_az_c[(var2 << 2) + 1] = false;
                        UCls_c.um_b_256(var2, 0, true);
                    } else {
                        k_az_c[(var2 << 2) + 1] = false;
                        UCls_c.um_a_107(var2, 0, true);
                    }
                }
            }
        }

        if (playerRacer != null) {
            for (int var3 = 0; var3 < 10; var3++) {
                UCls_c.um_b_246(playerSpriteId, var3);
            }

            for (int var4 = 43; var4 <= 48; var4++) {
                UCls_c.um_b_246(playerSpriteId, var4);
            }

            UCls_c.um_b_246(playerSpriteId, 23);
            UCls_c.um_c_283(playerSpriteId, 2);
            UCls_c.um_c_283(playerSpriteId, 5);
        }

        if (racers != null) {
            for (int var5 = 0; var5 < racers.length - 1; var5++) {
                if (racers[var5] != null) {
                    int var6 = racers[var5].spriteId;
                    UCls_c.um_b_246(racers[var5].spriteId, 5);
                    UCls_c.um_b_246(var6, 2);
                    UCls_c.um_b_246(var6, 13);
                    UCls_c.um_b_246(var6, 16);
                }
            }
        }

        UCls_c.um_c_283(24, 0);
        UCls_v.um_b_246(29, 0);
        UCls_c.um_c_283(29, 3);
        UCls_c.um_c_283(29, 1);
        UCls_c.um_c_283(29, 2);
        UCls_v.um_b_246(26, 0);
        UCls_v.um_b_246(30, 7);
        UCls_v.um_b_246(30, 3);
        UCls_c.um_c_283(30, 6);
        UCls_v.um_a_76(30, 19);
        UCls_c.um_c_283(30, 0);
        UCls_c.um_c_283(30, 1);
        UCls_c.um_c_283(30, 8);
        UCls_c.um_c_283(30, 2);
        UCls_c.um_c_283(57, 0);
        UCls_c.um_c_283(31, 0);
        UCls_c.um_c_283(31, 2);
        UCls_c.um_c_283(27, 0);
        UCls_c.um_c_283(33, 0);
        UCls_c.um_c_283(55, 0);
        UCls_c.um_c_283(55, 1);
        UCls_c.um_c_283(55, 2);
        UCls_c.um_c_283(34, 0);
        UCls_c.um_c_283(32, 0);
        UCls_c.um_b_246(28, 0);
        UCls_c.um_b_246(28, 1);
        UCls_c.um_b_246(28, 2);
        UCls_v.um_a_76(25, 21);
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        UCls_c.um_a_62();
        UCls_v.um_a_62();
        UCls_c.um_a_186(false);
        UCls_c.um_b_238();
        UCls_v.um_a_186(true);
        UCls_v.um_b_238();
        if (!var0) {
            for (int var7 = 0; var7 < racers.length; var7++) {
                racerGridOrder[var7] = racers[var7].racerId;
            }
        } else {
            if (racers != null) {
                for (int var8 = 0; var8 < racers.length; var8++) {
                    racers[var8] = null;
                }

                racers = null;
            }

            racerGridOrder = null;
            playerRacer = null;
        }

        if (u_i_eI >= 0) {
            unloadMenuSprite(u_i_eI);
        }

        if (u_i_eP >= 0) {
            unloadMenuSprite(u_i_eP);
        }

        k_ai_al = null;
        k_as_j = null;
        u_ai_aT = null;
        if (u_aaas_b != null) {
            for (int var9 = 0; var9 < u_aaas_b.length; var9++) {
                if (u_aaas_b[var9] != null) {
                    for (int var10 = 0; var10 < u_aaas_b[var9].length; var10++) {
                        u_aaas_b[var9][var10] = null;
                    }

                    u_aaas_b[var9] = null;
                }
            }

            u_aaas_b = null;
        }

        if (u_aas_f != null) {
            for (int var11 = 0; var11 < u_aas_f.length; var11++) {
                u_aas_f[var11] = null;
            }

            u_aas_f = null;
        }

        u_ai_aU = null;
        u_ab_o = null;
        if (u_aai_F != null) {
            for (int var12 = 0; var12 < u_aai_F.length; var12++) {
                u_aai_F[var12] = null;
            }

            u_aai_F = null;
        }

        u_ai_aV = null;
        u_ab_p = null;
        u_as_o = null;
        u_ai_bb = null;
        segmentCurve = null;
        segmentSlope = null;
        segmentRoadFlags = null;
        k_as_i = null;
        trackLongTableA = null;
        trackLongPairTable = null;
        u_ai_aW = null;
        u_ai_aX = null;
        u_ab_b = null;
        u_ab_s = null;
        segmentRoadsideImage = null;
        u_as_b = null;
        u_ab_q = null;
        u_ab_r = null;
        if (introCameraPaths != null) {
            for (int var13 = 0; var13 < introCameraPaths.length; var13++) {
                introCameraPaths[var13] = null;
            }

            introCameraPaths = null;
        }

        u_as_p = null;
        maybeBranchTableA = null;
        maybeBranchTableB = null;
        k_ai_am = null;
        k_aimage_c = null;
        k_aai_i = null;
        k_aimage_a = null;
        k_image_a = null;
        if (k_aaimage_a != null) {
            for (int var14 = 0; var14 < k_aaimage_a.length; var14++) {
                k_aaimage_a[var14] = null;
            }

            k_aaimage_a = null;
        }

        k_as_p = null;
        k_i_fS = 0;
        if (itemProjectiles != null) {
            for (int var15 = 0; var15 < itemProjectiles.length; var15++) {
                itemProjectiles[var15] = null;
            }

            itemProjectiles = null;
        }

        if (introCameraPaths != null) {
            for (int var16 = 0; var16 < introCameraPaths.length; var16++) {
                introCameraPaths[var16] = null;
            }

            introCameraPaths = null;
        }

        um_ac_219();
        k_image_b = null;
        k_graphics_a = null;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    private static Image loadImageFromPack(int var0) {
        if (var0 < 0) {
            return null;
        }

        byte[] bytes;
        Image image = Image.createImage(bytes = GameEngine.um_a_72(var0), 0, bytes.length);
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        return image;
    }

    static void getImageRgb(Image image, int[] ints, int var2, int var3, int var4, int var5, int var6, int var7) {
        image.getRGB(ints, 0, var6, 0, 0, var6, var7);
        if ((var3 = (var4 = var3 - var6) * var7) != 0) {
            for (int var8 = var7 - 1; var8 >= 0; var8--) {
                var3 -= var4;
                var5 = var8 * var6;

                for (int var9 = 0; var9 < var6; var9++) {
                    ints[var5 + var3 + var9] = ints[var5 + var9];
                    ints[var5 + var9] = 0;
                }
            }
        }
    }

    private static void um_M_37() {
        switch (u_i_be) {
            case 0:
                um_c_294(true);
                GameEngine.mapKey(false, 50, 8);
                GameEngine.mapKey(false, 52, 10);
                GameEngine.mapKey(false, 54, 12);
                GameEngine.mapKey(false, 56, 14);
                GameEngine.mapKey(false, 53, 11);
                um_y_431();
                return;
            case 1:
                GameEngine.um_a_147(k_str_k, 2);
                GameEngine.um_a_143("/6");
                GameEngine.um_w_426(0);
                int var0;
                k_aas_a = new short[var0 = GameEngine.readByte() & 0xFF][];
                k_as_c = new short[var0];
                k_as_d = new short[var0 + 1];
                k_aaab_a = new byte[var0][][];

                for (int var1 = 0; var1 < var0; var1++) {
                    for (int var2 = 0; var2 < 1; var2++) {
                        k_as_c[var1 + var2] = (short)GameEngine.readShortLE();
                    }
                }

                for (int var3 = 0; var3 < var0; var3++) {
                    int var4 = GameEngine.readByte() & 0xFF;
                    k_aas_a[var3] = new short[var4 * 10];
                    k_as_d[var3] = (short)var4;
                    k_aaab_a[var3] = new byte[var4][];

                    for (int var5 = 0; var5 < k_aas_a[var3].length; var5++) {
                        if (var5 % 10 == 9) {
                            k_aas_a[var3][var5] = (short)GameEngine.readShortLE();
                        } else {
                            k_aas_a[var3][var5] = (short)(GameEngine.readByte() & 0xFF);
                        }
                    }
                }

                for (int var6 = 0; var6 < var0; var6++) {
                    k_as_d[var0] = (short)(k_as_d[var0] + k_as_d[var6]);
                }

                for (int var7 = 0; var7 < var0; var7++) {
                    for (int var8 = 0; var8 < k_aaab_a[var7].length; var8++) {
                        int var9 = GameEngine.readByte() & 0xFF;
                        k_aaab_a[var7][var8] = new byte[var9];

                        for (int var10 = 0; var10 < var9; var10++) {
                            k_aaab_a[var7][var8][var10] = (byte)GameEngine.readByte();
                        }
                    }
                }

                k_as_e = new short[(GameEngine.readByte() & 0xFF) << 3];

                for (int var11 = 0; var11 < k_as_e.length; var11++) {
                    k_as_e[var11] = (short)readSignedByte();
                }

                int var12;
                k_aas_b = new short[var12 = GameEngine.readByte() & 0xFF][];
                k_as_f = new short[var12];

                for (int var13 = 0; var13 < var12; var13++) {
                    for (int var14 = 0; var14 < 1; var14++) {
                        k_as_f[var13 + var14] = (short)GameEngine.readShortLE();
                    }
                }

                for (int var15 = 0; var15 < var12; var15++) {
                    int var16 = GameEngine.readByte() & 0xFF;
                    k_aas_b[var15] = new short[var16 * 3];

                    for (int var17 = 0; var17 < k_aas_b[var15].length; var17++) {
                        k_aas_b[var15][var17] = (short)(GameEngine.readByte() & 0xFF);
                    }
                }

                int var18;
                k_aab_a = new byte[var18 = GameEngine.readByte() & 0xFF][var12 + 1];
                k_ab_a = new byte[var18];
                k_ab_b = new byte[var18 * 3];
                k_aab_b = new byte[var18][var12 * 3];
                k_aab_c = new byte[var18][];
                k_aab_d = new byte[var18][];
                k_aab_e = new byte[var18][];
                k_aaai_b = new int[var18][][];
                k_as_g = new short[var18];
                k_aas_c = new short[var18][];

                for (int var19 = 0; var19 < var18; var19++) {
                    for (int var20 = 0; var20 < 1; var20++) {
                        k_as_g[var19 + var20] = (short)GameEngine.readShortLE();
                    }
                }

                for (int var21 = 0; var21 < var18; var21++) {
                    for (int var22 = 0; var22 < var12 + 1; var22++) {
                        k_aab_a[var21][var22] = (byte)GameEngine.readByte();
                    }
                }

                for (int var23 = 0; var23 < var18; var23++) {
                    k_ab_a[var23] = (byte)GameEngine.readByte();
                }

                for (int var24 = 0; var24 < var18; var24++) {
                    k_aas_c[var24] = new short[k_ab_a[var24]];

                    for (int var25 = 0; var25 < k_aas_c[var24].length; var25++) {
                        k_aas_c[var24][var25] = (short)GameEngine.readShortLE();
                    }
                }

                for (int var26 = 0; var26 < k_ab_b.length; var26++) {
                    if (var26 == 1) {
                        k_ab_b[var26] = (byte)readSignedByte();
                    } else {
                        k_ab_b[var26] = (byte)GameEngine.readByte();
                    }
                }

                for (int var27 = 0; var27 < var18; var27++) {
                    for (int var28 = 0; var28 < k_aab_b[var27].length; var28++) {
                        if (var27 == 1) {
                            k_aab_b[var27][var28] = (byte)readSignedByte();
                        } else {
                            k_aab_b[var27][var28] = (byte)GameEngine.readByte();
                        }
                    }
                }

                for (int var29 = 0; var29 < var18; var29++) {
                    k_aab_c[var29] = new byte[k_ab_a[var29] * 3];

                    for (int var30 = 0; var30 < k_aab_c[var29].length; var30++) {
                        if (var29 == 1) {
                            k_aab_c[var29][var30] = (byte)readSignedByte();
                        } else {
                            k_aab_c[var29][var30] = (byte)GameEngine.readByte();
                        }
                    }
                }

                for (int var31 = 0; var31 < var18; var31++) {
                    k_aab_d[var31] = new byte[k_ab_a[var31]];

                    for (int var32 = 0; var32 < k_aab_d[var31].length; var32++) {
                        k_aab_d[var31][var32] = (byte)GameEngine.readByte();
                    }
                }

                for (int var33 = 0; var33 < var18; var33++) {
                    k_aab_e[var33] = new byte[k_ab_a[var33]];

                    for (int var34 = 0; var34 < k_aab_e[var33].length; var34++) {
                        k_aab_e[var33][var34] = (byte)GameEngine.readByte();
                    }
                }

                for (int var35 = 0; var35 < var18; var35++) {
                    k_aaai_b[var35] = new int[k_ab_a[var35]][];

                    for (int var36 = 0; var36 < k_aaai_b[var35].length; var36++) {
                        int var37 = GameEngine.readByte() & 0xFF;
                        k_aaai_b[var35][var36] = new int[var37 * 13];

                        for (int var38 = 0; var38 < k_aaai_b[var35][var36].length; var38++) {
                            if (var38 % 13 == 11 || var38 % 13 == 12) {
                                k_aaai_b[var35][var36][var38] = GameEngine.readIntLE();
                            } else if (var38 % 13 == 9) {
                                k_aaai_b[var35][var36][var38] = GameEngine.readShortLE();
                            } else {
                                k_aaai_b[var35][var36][var38] = readSignedByte();
                            }
                        }
                    }
                }

                int var39;
                k_aas_d = new short[var39 = GameEngine.readByte() & 0xFF][];
                k_as_h = new short[var39];

                for (int var40 = 0; var40 < var39; var40++) {
                    for (int var41 = 0; var41 < 1; var41++) {
                        k_as_h[var40 + var41] = (short)GameEngine.readShortLE();
                    }
                }

                for (int var42 = 0; var42 < var39; var42++) {
                    int var43 = GameEngine.readByte() & 0xFF;
                    k_aas_d[var42] = new short[var43 * 5];

                    for (int var44 = 0; var44 < k_aas_d[var42].length; var44++) {
                        k_aas_d[var42][var44] = (short)(GameEngine.readByte() & 0xFF);
                    }
                }

                GameEngine.closePackStream();
                loadDriverStats();
                eventParams = new int[6][][];
                eventLapBonus = new int[6][][];
                eventLapBonusCount = new int[6][];
                eventCollectibles = new int[6][][];
                eventCollectibleCount = new int[6][];
                eventExtraInts = new int[6][][];
                eventExtraIntCount = new int[6][];
                trackNameTextIds = new int[6][];
                trackInfoB = new int[6][];
                trackInfoC = new int[6][];
                trackInfoD = new int[6][];
                trackInfoE = new int[6][];
                trackInfoF = new int[6][];
                trackInfoG = new int[6][];
                trackInfoH = new int[6][];
                trackInfoI = new int[6][];
                trackInfoJ = new int[6][];
                eventsByType = new byte[7][][];
                byte[] bytes = new byte[k_as_e.length / 8 * 7];
                byte[] bytes2 = new byte[k_as_e.length / 8 * 7];
                GameEngine.um_a_143("/14");

                for (int var47 = 0; var47 < k_as_e.length / 8; var47++) {
                    var0 = var47;
                    short var48;
                    if ((var48 = k_as_e[(var0 << 3) + 1]) != -1) {
                        GameEngine.um_w_426(var48);
                        var0 = GameEngine.readByte() & 0xFF;
                        trackNameTextIds[var48] = new int[var0];
                        trackInfoB[var48] = new int[var0];
                        trackInfoC[var48] = new int[var0];
                        trackInfoD[var48] = new int[var0];
                        trackInfoE[var48] = new int[var0];
                        trackInfoF[var48] = new int[var0];
                        trackInfoG[var48] = new int[var0];
                        trackInfoH[var48] = new int[var0];
                        trackInfoI[var48] = new int[var0];
                        trackInfoJ[var48] = new int[var0];

                        for (int var49 = 0; var49 < var0; var49++) {
                            trackNameTextIds[var48][var49] = GameEngine.readShortLE();
                            trackInfoB[var48][var49] = GameEngine.readShortLE();
                            trackInfoC[var48][var49] = GameEngine.readShortLE();
                            trackInfoD[var48][var49] = GameEngine.readByte() & 0xFF;
                            trackInfoE[var48][var49] = GameEngine.readIntLE();
                            trackInfoF[var48][var49] = readSignedByte();
                            trackInfoG[var48][var49] = readSignedByte();
                            trackInfoH[var48][var49] = GameEngine.readByte() & 0xFF;
                            trackInfoI[var48][var49] = GameEngine.readByte() & 0xFF;
                            trackInfoJ[var48][var49] = GameEngine.readByte() & 0xFF;
                        }

                        int var50 = GameEngine.readByte() & 0xFF;
                        eventParams[var48] = new int[var50][17];
                        eventLapBonus[var48] = new int[var50][];
                        eventLapBonusCount[var48] = new int[var50];
                        eventCollectibles[var48] = new int[var50][];
                        eventCollectibleCount[var48] = new int[var50];
                        eventExtraInts[var48] = new int[var50][];
                        eventExtraIntCount[var48] = new int[var50];

                        for (int var51 = 0; var51 < var50; var51++) {
                            eventParams[var48][var51][0] = GameEngine.readByte() & 0xFF;
                            eventParams[var48][var51][1] = readSignedInt();
                            eventParams[var48][var51][2] = readSignedInt();
                            eventParams[var48][var51][3] = readSignedInt();
                            eventParams[var48][var51][4] = GameEngine.readByte() & 0xFF;
                            eventParams[var48][var51][5] = GameEngine.readByte() & 0xFF;
                            eventParams[var48][var51][6] = readSignedShort();
                            eventParams[var48][var51][7] = readSignedShort();
                            eventParams[var48][var51][8] = readSignedByte();
                            eventParams[var48][var51][9] = readSignedByte();
                            eventParams[var48][var51][10] = readSignedByte();
                            eventParams[var48][var51][11] = readSignedByte();
                            eventParams[var48][var51][12] = GameEngine.readShortLE();
                            eventParams[var48][var51][13] = readSignedByte();
                            eventParams[var48][var51][14] = readSignedByte();
                            eventParams[var48][var51][15] = GameEngine.readByte() & 0xFF;
                            eventParams[var48][var51][16] = GameEngine.readByte() & 0xFF;
                            var12 = GameEngine.readByte() & 0xFF;
                            eventLapBonusCount[var48][var51] = var12;
                            eventLapBonus[var48][var51] = new int[var12 * 3];

                            for (int var52 = 0; var52 < var12; var52++) {
                                eventLapBonus[var48][var51][var52 * 3] = GameEngine.readShortLE();
                                eventLapBonus[var48][var51][var52 * 3 + 1] = GameEngine.readByte() & 0xFF;
                                eventLapBonus[var48][var51][var52 * 3 + 2] = GameEngine.readShortLE();
                            }

                            var18 = GameEngine.readByte() & 0xFF;
                            eventCollectibleCount[var48][var51] = var18;
                            eventCollectibles[var48][var51] = new int[var18 * 6];

                            for (int var53 = 0; var53 < var18; var53++) {
                                eventCollectibles[var48][var51][var53 * 6] = GameEngine.readByte() & 0xFF;
                                eventCollectibles[var48][var51][var53 * 6 + 1] = (short)GameEngine.readShortLE();
                                eventCollectibles[var48][var51][var53 * 6 + 2] = GameEngine.readByte() & 0xFF;
                                eventCollectibles[var48][var51][var53 * 6 + 3] = (short)GameEngine.readShortLE();
                                eventCollectibles[var48][var51][var53 * 6 + 4] = (short)GameEngine.readShortLE();
                                eventCollectibles[var48][var51][var53 * 6 + 5] = 0;
                            }

                            if ((var39 = GameEngine.readByte() & 0xFF) > 0) {
                                for (int var54 = 0; var54 < var39; var54++) {
                                    GameEngine.readByte();
                                    GameEngine.readShortLE();
                                    GameEngine.readShortLE();
                                    GameEngine.readShortLE();
                                }
                            }

                            int var55;
                            if ((var55 = GameEngine.readByte() & 0xFF) > 0) {
                                eventExtraIntCount[var48][var51] = var55;
                                eventExtraInts[var48][var51] = new int[var55];

                                for (int var56 = 0; var56 < var55; var56++) {
                                    eventExtraInts[var48][var51][var56] = GameEngine.readIntLE();
                                }
                            }

                            int var57 = um_E_14(var47);
                            var18 = var51;
                            var12 = var57;
                            var0 = var50;
                            if (k_aaas_b == null) {
                                k_aaas_b = new short[6][][];
                            }

                            if (k_aaas_b[var12] == null) {
                                k_aaas_b[var12] = new short[var0][];
                            }

                            if ((var0 = readSignedShort()) > 0) {
                                k_aaas_b[var12][var18] = new short[var0];

                                for (int var58 = 0; var58 < var0; var58++) {
                                    k_aaas_b[var12][var18][var58] = (short)readSignedShort();
                                }
                            }

                            if (eventParams[var48][var51][0] < 7) {
                                bytes[var47 * 7 + eventParams[var48][var51][0]] = 1;
                                bytes2[var47 * 7 + eventParams[var48][var51][0]] = (byte)var51;
                            }
                        }
                    }
                }

                GameEngine.closePackStream();

                for (int var59 = 0; var59 < 7; var59++) {
                    int var60 = 0;

                    for (int var61 = var59; var61 < bytes.length; var61 += 7) {
                        var60 += bytes[var61];
                    }

                    eventsByType[var59] = new byte[var60][2];
                    int var62 = 0;

                    for (int var63 = var59; var63 < bytes.length; var63 += 7) {
                        if (bytes[var63] == 1) {
                            eventsByType[var59][var62][0] = (byte)(var63 / 7);
                            eventsByType[var59][var62][1] = bytes2[var63];
                            var62++;
                        }
                    }
                }

                initRecordTables();

                try {
                    byte[] bytes3 = GameEngine.loadRms("Sonic_Racing_Time_Attack");
                    if (u_ai_u != null) {
                        if (bytes3 != null && bytes3[0] == u_ai_u.length) {
                            for (int var65 = 0; var65 < u_ai_u.length; var65++) {
                                u_ai_u[var65] = readIntLE(bytes3, 1 + (var65 << 2));
                            }
                        } else {
                            um_o_392();
                        }
                    }

                    byte[] bytes4 = GameEngine.loadRms("Sonic_Racing_Mode_Record");
                    if (u_ai_v != null) {
                        if (bytes4 != null && bytes4[0] == u_ai_v.length + u_ai_w.length) {
                            for (int var67 = 0; var67 < u_ai_v.length; var67++) {
                                u_ai_v[var67] = readIntLE(bytes4, 1 + (var67 << 2));
                            }

                            for (int var68 = 0; var68 < u_ai_w.length; var68++) {
                                u_ai_w[var68] = readIntLE(bytes4, 1 + (var68 << 2) + (u_ai_v.length << 2));
                            }
                        } else {
                            um_n_386();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

                for (int var70 = 0; var70 < k_as_e.length / 8; var70++) {
                    var0 = um_E_14(var70);
                    var39 = GameEngine.fixedDivide(k_i_cO, k_i_cK);
                    GameEngine.um_a_143("/13");
                    GameEngine.um_w_426(var0);
                    if (k_aaai_c == null) {
                        k_aaai_c = new int[6][3][];
                    }

                    k_aaai_c[var0][0] = new int[36];
                    k_aaai_c[var0][1] = new int[36];
                    k_aaai_c[var0][2] = new int[36];

                    for (int var71 = 0; var71 < 36; var71++) {
                        k_aaai_c[var0][0][var71] = GameEngine.readShortLE();
                        var18 = GameEngine.fixedMultiply(readSignedByte() << DeviceConfig.fixedPointShift, var39);
                        k_aaai_c[var0][1][var71] = var18;
                        var18 = GameEngine.fixedMultiply(readSignedByte() << DeviceConfig.fixedPointShift, var39);
                        k_aaai_c[var0][2][var71] = var18;
                    }

                    GameEngine.closePackStream();
                }
                break;
            case 2:
                GameEngine.um_a_143("/10");
                k_aimage_b[3] = loadImageFromPack(3);
                GameEngine.closePackStream();
                return;
            case 3:
                if (u_i_bk == 5) {
                    requireMenuSpriteWith(1, 1, true, true);
                }

                requireMenuSpriteWith(2, 1, false, false);
                if (menuSprites[24] == null) {
                    requireMenuSpriteWith(24, 1, false, false);
                }

                requireMenuSprite(9);
                requireMenuSprite(10);
                requireMenuSpriteWith(59, 1, true, true);
                requireMenuSpriteWith(8, 1, true, true);
                requireMenuSpriteWith(60, 1, true, true);
                requireMenuSpriteWith(13, 1, false, false);
                requireMenuSprite(29);
                requireMenuSprite(25);

                for (int i = 0; i < um_i_349(); i++) {
                    requireMenuSpriteWith(getDriverSpriteId(i), 1, false, false);
                    requireMenuSpriteWith(getDriverPortraitSpriteId(i), 1, false, false);
                }

                menuSprites[7] = null;
                requireMenuSpriteWith(7, 1, true, true);
                u_i_bf = 0;
                GameEngine.um_a_143("/9");
                return;
            case 4:
                while (u_i_bf < 64 && !k_az_a[u_i_bf]) {
                    u_i_bf++;
                    u_i_bi++;
                }

                if (u_i_bf < 64) {
                    um_a_119(u_i_bf, false);
                    u_i_bf++;
                    u_i_be--;
                    return;
                }

                u_i_bf = 0;
                return;
            case 5:
                GameEngine.closePackStream();
                u_i_bf = 0;
                return;
            case 6:
                while (u_i_bf < 64 && !k_az_a[u_i_bf]) {
                    u_i_bf++;
                    u_i_bi++;
                }

                if (u_i_bf >= 64) {
                    u_i_bf = 0;
                    return;
                }

                int var73 = u_i_bf;
                if (u_i_bf >= 0) {
                    AnimatedSprite sprite = menuSprites[var73];
                    int var75;
                    boolean var76 = ((var75 = k_ai_aT[var73]) & 65536) != 0;
                    boolean var77 = (var75 & 131072) != 0;
                    var75 &= 65535;

                    for (int var78 = 0; var75 >> var78 != 0; var78++) {
                        if ((var75 >> var78 & 1) != 0 && var76) {
                            sprite.um_a_83(var78, 0, -1, -1);
                        }
                    }

                    if (var75 == 0 && var76) {
                        sprite.um_a_83(0, 0, -1, -1);
                    }

                    if (var76 && var77) {
                        sprite.um_b_238();
                    }
                }

                k_az_a[u_i_bf] = false;
                u_i_bf++;
                u_i_be--;
                return;
            case 7:
                int[] ints = AnimatedSprite.um_a_126(4, (int[])menuSprites[9].um_a_66(0));
                menuSprites[9].um_a_125(1, ints);
                menuSprites[9].paletteCount++;
                menuSprites[10].um_a_127(4, (int[])menuSprites[10].um_a_66(0), 1);

                for (int i2 = 0; i2 < um_i_349(); i2++) {
                    int var81;
                    if ((var81 = getDriverPortraitSpriteId(i2)) >= 0) {
                        int[] ints2 = AnimatedSprite.um_a_126(4, (int[])menuSprites[var81].um_a_66(0));
                        menuSprites[var81].um_a_125(1, ints2);
                        menuSprites[var81].paletteCount++;
                    }
                }

                if (menuSprites[4] != null) {
                    um_b_246(4, 0);
                }

                if (menuSprites[7] != null) {
                    menuSprites[7].um_a_83(0, 0, -1, -1);
                    menuSprites[7].um_b_238();
                    return;
                }
                break;
            case 8:
                for (int i3 = 0; i3 < um_i_349(); i3++) {
                    int var84;
                    if ((var84 = getDriverSpriteId(i3)) >= 0) {
                        unloadMenuSprite(var84);
                    }
                }
                break;
            case 9:
                return;
            case 10:
                GameEngine.um_a_143("/4");
                return;
            case 11:
                if (k_aok_a[1] == null) {
                    k_aok_a[1] = loadSpriteImpl(1, 15, 255, true, true);
                }

                if (k_aok_a[2] == null) {
                    k_aok_a[2] = loadSpriteImpl(2, 15, 255, true, true);
                    return;
                }
                break;
            case 12:
                short[] shorts = (short[])GameEngine.um_a_66(4);
                k_aok_a[1].um_a_214(shorts);
                shorts = (short[])GameEngine.um_a_66(5);
                k_aok_a[2].um_a_214(shorts);
                return;
            case 13:
                GameEngine.closePackStream();
                return;
            case 14:
                if (k_z_B) {
                    return;
                }

                GameEngine.um_a_143("/8");
                return;
            case 15:
                if (k_z_B) {
                    return;
                }

                if (!k_z_A && k_oab_a == null) {
                    k_oab_a = new SimpleAudioPlayer(23, false);
                }

                for (int var86 = 0; var86 < 23; var86++) {
                    byte[] bytes5;
                    if ((bytes5 = GameEngine.um_a_72(var86)).length > 0) {
                        k_az_b[var86] = true;
                        if (k_z_A) {
                            SoundManager.um_a_200(bytes5, GameEngine.u_i_aU, var86, false);
                        } else {
                            SimpleAudioPlayer.setSoundData(var86, bytes5, SimpleAudioPlayer.formatForId(var86));
                        }
                    } else {
                        k_az_b[var86] = false;
                    }
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 16:
                if (k_z_B) {
                    return;
                }

                k_z_B = true;
                GameEngine.closePackStream();
                break;
            case 17:
                InGamePromotion.um_a_175(GloftSORA.instance, GameEngine.k_on_a, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                (u_ai_bd = new int[24])[0] = 0;
                u_ai_bd[1] = 21;
                u_ai_bd[2] = 32;
                u_ai_bd[3] = 23;
                u_ai_bd[4] = 24;
                u_ai_bd[5] = 25;
                u_ai_bd[16] = 0;
                u_ai_bd[18] = 25;
                u_ai_bd[19] = 26;
                u_ai_bd[10] = 23;
                u_ai_bd[12] = 24;
                u_ai_bd[11] = 25;
                return;
        }
    }

    private static int um_i_349() {
        return k_as_d[k_as_d.length - 1];
    }

    private static int getDriverField(int var0, int var1) {
        for (int var2 = 0; var2 < k_aas_a.length; var2++) {
            short var3 = k_as_d[var2];
            if (var0 < var3) {
                return k_aas_a[var2][var0 * 10 + var1];
            }

            var0 -= var3;
        }

        return -1;
    }

    private static int um_E_14(int var0) {
        return k_as_e[var0 << 3];
    }

    private static int um_F_17(int var0) {
        return k_as_e[(var0 << 3) + 2];
    }

    private static int um_G_20(int var0) {
        return k_as_e[(var0 << 3) + 3];
    }

    private static int um_H_23(int var0) {
        return k_as_e[(var0 << 3) + 7];
    }

    private static int readRgbColor() {
        return 0xFF000000 | (GameEngine.readByte() & 0xFF) << 16 | (GameEngine.readByte() & 0xFF & 0xFF) << 8 | GameEngine.readByte() & 0xFF & 0xFF;
    }

    private static int readSignedByte() {
        int var0;
        if (((var0 = GameEngine.readByte()) & 128) >> 7 == 1) {
            var0 = -((~var0 & 127) + 1);
        } else {
            var0 &= 127;
        }

        return var0;
    }

    private static int readSignedShort() {
        int var0;
        if (((var0 = GameEngine.readShortLE()) & 32768) >> 15 == 1) {
            var0 = -((~var0 & 32767) + 1);
        } else {
            var0 &= 32767;
        }

        return var0;
    }

    private static int readSignedInt() {
        int var0;
        if (((var0 = GameEngine.readIntLE()) & -2147483648) >> 31 == 1) {
            var0 = -((~var0 & 2147483647) + 1);
        } else {
            var0 &= Integer.MAX_VALUE;
        }

        return var0;
    }

    private static void um_K_33(int var0) {
        if (k_ai_N == null) {
            k_ai_N = new int[10];
        }

        u_i_fB = GameEngine.FIXED_ONE;
        GameEngine.um_a_143("/13");
        GameEngine.um_w_426(var0);
        k_ai_al = new int[14];
        GameEngine.skipPackBytes(144);
        k_ai_al[5] = readRgbColor();
        k_ai_al[6] = readRgbColor();
        readRgbColor();
        k_ai_al[7] = readRgbColor();
        k_ai_al[8] = readRgbColor();
        k_ai_al[9] = readRgbColor();
        k_ai_al[10] = readRgbColor();
        k_i_dI = GameEngine.readShortLE();
        int var1;
        k_as_j = new short[var1 = GameEngine.readByte() & 0xFF];

        for (int var2 = 0; var2 < var1; var2++) {
            k_as_j[var2] = (short)GameEngine.readByte();
        }

        k_ai_al[2] = GameEngine.readShortLE();
        k_ai_al[3] = GameEngine.readShortLE();
        k_ai_al[4] = GameEngine.readShortLE();
        roadHalfWidth = GameEngine.readShortLE();
        shoulderWidth = GameEngine.readShortLE();
        laneDivisions = (byte)(((byte)GameEngine.readByte() & 240) >> 4);
        laneWidth = (roadHalfWidth << 1) / laneDivisions;
        readRgbColor();
        maybeOverlayColor = readRgbColor();
        k_ai_al[11] = readRgbColor();
        k_ai_al[12] = readRgbColor();
        if ((u_i_eX = GameEngine.readByte() & 0xFF) != 0) {
            for (int var3 = 0; var3 < u_i_eX; var3++) {
                GameEngine.skipPackBytes(4);
            }
        }

        u_i_fv = GameEngine.readByte() & 0xFF;
        u_i_fw = GameEngine.readByte() & 0xFF;
        u_i_fx = GameEngine.readByte() & 0xFF;
        u_i_fy = GameEngine.readByte() & 0xFF;
        u_i_fz = GameEngine.readByte() & 0xFF;
        weatherIntensity = GameEngine.randomRange(u_i_fy, u_i_fz);
        u_i_fA = u_i_fA + GameEngine.randomRange(2, 5);
        int var4;
        if ((var4 = GameEngine.randomRange(0, 100)) < u_i_fv) {
            k_i_cB = 2;
        } else if (var4 < u_i_fv + u_i_fx) {
            k_i_cB = 3;
        } else if (var4 < u_i_fw) {
            k_i_cB = 0;
        } else {
            k_i_cB = 1;
        }

        k_i_cA = GameEngine.randomRange(50, 150);
        if (var0 == 3 || var0 == 5) {
            k_i_cB = 0;
        }

        if (var0 == 0) {
            k_i_cB = 1;
        }

        k_ai_al[13] = GameEngine.readByte() & 0xFF;
        if ((u_i_eE = GameEngine.readShortLE()) > 0) {
            u_ai_aT = new int[u_i_eE];
            u_aaas_b = new short[u_i_eE][][];
            u_aas_f = new short[u_i_eE][];

            for (int var5 = 0; var5 < u_i_eE; var5++) {
                if ((var4 = GameEngine.readByte() & 0xFF) > 0) {
                    u_aas_f[var5] = new short[var4 << 1];

                    for (int var6 = 0; var6 < u_aas_f[var5].length; var6++) {
                        u_aas_f[var5][var6] = (short)GameEngine.readShortLE();
                    }
                }

                u_ai_aT[var5] = GameEngine.readByte() & 0xFF;
                u_aaas_b[var5] = new short[u_ai_aT[var5]][];
                int var7 = 0;

                for (int var8 = 0; var8 < u_ai_aT[var5]; var8++) {
                    byte var9;
                    if ((var9 = (byte)GameEngine.readByte()) == 0) {
                        u_aaas_b[var5][var8] = new short[4];
                        u_aaas_b[var5][var8][0] = var9;
                        u_aaas_b[var5][var8][1] = (short)(GameEngine.readByte() & 0xFF);
                        u_aaas_b[var5][var8][2] = (short)(GameEngine.readByte() & 0xFF);
                        u_aaas_b[var5][var8][3] = (short)(GameEngine.readByte() & 0xFF);
                        var7 = (u_aaas_b[var5][var8][1] << 16) + (u_aaas_b[var5][var8][2] << 8) + u_aaas_b[var5][var8][3];
                    } else if (var9 == 1) {
                        u_aaas_b[var5][var8] = new short[9];
                        u_aaas_b[var5][var8][0] = var9;
                        u_aaas_b[var5][var8][2] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][3] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][4] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][5] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][6] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][7] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][8] = (short)GameEngine.readShortLE();
                    } else if (var9 == 2) {
                        u_aaas_b[var5][var8] = new short[12];
                        u_aaas_b[var5][var8][0] = var9;
                        u_aaas_b[var5][var8][2] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][3] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][4] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][5] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][6] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][7] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][8] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][9] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][10] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][11] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][1] = (short)GameEngine.readShortLE();
                        if ((u_aaas_b[var5][var8][1] & 4096) != 0) {
                            markSpriteForRaceEx(var7 & 0xFF, false, true);
                        }
                    } else if (var9 == 3) {
                        u_aaas_b[var5][var8] = new short[9];
                        u_aaas_b[var5][var8][0] = var9;
                        u_aaas_b[var5][var8][2] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][3] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][4] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][5] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][6] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][7] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][8] = (short)GameEngine.readShortLE();
                    } else if (var9 == 6) {
                        u_aaas_b[var5][var8] = new short[12];
                        u_aaas_b[var5][var8][0] = var9;
                        u_aaas_b[var5][var8][8] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][2] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][3] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][4] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][5] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][6] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][7] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][9] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][1] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][10] = (short)GameEngine.readShortLE();
                        u_aaas_b[var5][var8][11] = (short)GameEngine.readShortLE();
                        int var10 = u_aaas_b[var5][var8][8] & 255;
                        boolean var11 = u_aaas_b[var5][var8][10] > 0;
                        markSpriteForRaceEx(var10, var11, false);
                    }
                }
            }
        }

        if ((u_i_eF = GameEngine.readShortLE()) > 0) {
            u_ai_aU = new int[u_i_eF];
            u_ab_o = new byte[u_i_eF];
            u_aai_F = new int[u_i_eF][2];

            for (int var12 = 0; var12 < u_i_eF; var12++) {
                u_ai_aU[var12] = GameEngine.readShortLE();
                u_ab_o[var12] = (byte)GameEngine.readByte();

                for (int var13 = 0; var13 < 2; var13++) {
                    u_aai_F[var12][var13] = readRgbColor();
                }
            }
        }

        if ((u_i_eG = GameEngine.readByte() & 0xFF) > 0) {
            u_ai_aV = new int[u_i_eG * 13];

            for (int var14 = 0; var14 < u_i_eG; var14++) {
                u_ai_aV[var14 * 13] = readRgbColor();
                u_ai_aV[var14 * 13 + 1] = readRgbColor();
                u_ai_aV[var14 * 13 + 2] = readRgbColor();
                u_ai_aV[var14 * 13 + 5] = GameEngine.readByte() & 0xFF;
                u_ai_aV[var14 * 13 + 6] = GameEngine.readByte() & 0xFF;
                u_ai_aV[var14 * 13 + 7] = GameEngine.readShortLE();
                u_ai_aV[var14 * 13 + 8] = GameEngine.readByte() & 0xFF;
                u_ai_aV[var14 * 13 + 9] = GameEngine.readByte() & 0xFF;
                u_ai_aV[var14 * 13 + 10] = GameEngine.readByte() & 0xFF;
                u_ai_aV[var14 * 13 + 11] = GameEngine.readByte() & 0xFF;
                u_ai_aV[var14 * 13 + 12] = GameEngine.readByte() & 0xFF;
            }
        }

        if ((u_i_eH = GameEngine.readShortLE()) > 0) {
            u_ab_p = new byte[u_i_eH];
            u_as_o = new short[u_i_eH];

            for (int var15 = 0; var15 < u_i_eH; var15++) {
                u_ab_p[var15] = (byte)GameEngine.readByte();
                u_as_o[var15] = (short)GameEngine.readShortLE();
            }
        }

        segmentCount = GameEngine.readShortLE();
        objectSlotsPerSegment = GameEngine.readByte() & 0xFF;
        k_ai_al[0] = readSignedByte();
        u_i_eR = readSignedShort();
        u_i_eP = -1;
        u_ai_bb = new int[3];

        for (int var16 = 0; var16 < u_ai_bb.length; var16++) {
            u_ai_bb[var16] = milliToFixed((GameEngine.readByte() & 0xFF) * 1000);
        }

        segmentCurve = new int[segmentCount];
        segmentSlope = new int[segmentCount];
        segmentRoadFlags = new byte[segmentCount];

        for (int var17 = 0; var17 < segmentCount; var17++) {
            if ((var0 = GameEngine.readByte()) > 127) {
                var0 -= 256;
            }

            segmentCurve[var17] = var0 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            if ((var1 = (var0 = GameEngine.readShortLE()) >> 7 & 31) > 15) {
                var1 -= 32;
            }

            segmentSlope[var17] = GameEngine.fixedToInt(var1 * GameEngine.ANGLE_FULL_CIRCLE / 360 * u_i_fB);
            var1 = var0 & 127;
            segmentRoadFlags[var17] = (byte)var1;
        }

        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readByte();
        if ((var0 = readSignedShort()) > 0) {
            k_as_i = new short[var0];

            for (int i = 0; i < var0; k_as_i[i++] = (short)readSignedShort()) {
                k_as_i[i++] = (short)readSignedShort();
                k_as_i[i++] = (short)readSignedShort();
                k_as_i[i++] = (short)readSignedShort();
                k_as_i[i++] = (short)readSignedShort();
                k_as_i[i++] = (short)readSignedShort();
            }
        }

        if ((var0 = GameEngine.readShortLE()) > 0) {
            trackLongTableA = new int[var0];

            for (int var19 = 0; var19 < trackLongTableA.length; var19++) {
                trackLongTableA[var19] = GameEngine.readIntLE();
            }
        }

        if ((var0 = GameEngine.readShortLE()) > 0) {
            trackLongPairTable = new int[var0 << 1];

            for (byte var20 = 0; var20 < trackLongPairTable.length; var20 += 2) {
                trackLongPairTable[var20] = GameEngine.readIntLE();
                trackLongPairTable[var20 + 1] = GameEngine.readIntLE();
            }
        }

        u_ai_aW = new int[segmentCount];
        u_ai_aX = new int[segmentCount];

        for (int var21 = 0; var21 < segmentCount; var21++) {
            u_ai_aW[var21] = GameEngine.readByte() & 0xFF;
            u_ai_aX[var21] = GameEngine.readByte() & 0xFF;
        }

        u_i_ax = GameEngine.readShortLE();
        u_ab_b = new byte[segmentCount];

        for (int var22 = 0; var22 < segmentCount; var22++) {
            u_ab_b[var22] = (byte)GameEngine.readByte();
        }

        if (GameEngine.readShortLE() == segmentCount) {
            if (u_ab_s == null || u_ab_s.length != segmentCount) {
                u_ab_s = null;
                u_ab_s = new byte[segmentCount];
            }

            for (int var23 = 0; var23 < segmentCount; var23++) {
                u_ab_s[var23] = (byte)GameEngine.readByte();
            }
        }

        if ((var0 = GameEngine.readShortLE()) > 0) {
            for (int var24 = 0; var24 < var0; var24++) {
                GameEngine.readByte();
            }
        }

        segmentRoadsideImage = new byte[segmentCount << 1];

        for (int var25 = 0; var25 < segmentCount; var25++) {
            segmentRoadsideImage[var25 << 1] = (byte)GameEngine.readByte();
            segmentRoadsideImage[(var25 << 1) + 1] = (byte)GameEngine.readByte();
        }

        u_as_b = new short[var0 = segmentCount * objectSlotsPerSegment];

        for (int var26 = 0; var26 < var0; var26++) {
            u_as_b[var26] = (short)GameEngine.readShortLE();
        }

        u_ab_c = new byte[segmentCount];
        u_ab_d = new byte[segmentCount];
        u_ai_p = new int[segmentCount];
        u_ab_q = new byte[segmentCount];

        for (int var27 = 0; var27 < segmentCount; var27++) {
            u_ab_q[var27] = (byte)GameEngine.readByte();
        }

        u_ab_r = new byte[segmentCount];

        for (int var28 = 0; var28 < segmentCount; var28++) {
            u_ab_r[var28] = (byte)GameEngine.readByte();
        }

        if ((var1 = GameEngine.readByte() & 0xFF) > 0) {
            introCameraPaths = new short[var1][];

            for (int var29 = 0; var29 < var1; var29++) {
                introCameraPaths[var29] = new short[(GameEngine.readByte() & 0xFF) << 2];

                for (int var30 = 0; var30 < introCameraPaths[var29].length; var30++) {
                    introCameraPaths[var29][var30] = (short)readSignedShort();
                }
            }
        }

        if ((var0 = GameEngine.readShortLE()) > 0) {
            if (isTutorialRace) {
                u_as_p = new short[var0 * 3];

                for (int var31 = 0; var31 < var0; var31++) {
                    var1 = var31 * 3;
                    u_as_p[var1] = (short)GameEngine.readShortLE();
                    u_as_p[var1 + 1] = (short)(GameEngine.readByte() & 0xFF);
                    u_as_p[var1 + 2] = (short)(GameEngine.readByte() & 0xFF);
                }
            } else {
                GameEngine.skipPackBytes(var0 << 2);
            }
        } else {
            isTutorialRace = false;
        }

        u_i_eI = readSignedByte();
        u_i_eJ = GameEngine.readByte() & 0xFF;
        u_i_eM = u_i_eK = readSignedShort();
        if ((var0 = readSignedShort()) > 0) {
            maybeBranchTableA = new int[var0 << 2];

            for (byte var32 = 0; var32 < var0; var32 += 4) {
                maybeBranchTableA[var32] = readSignedShort();
                maybeBranchTableA[var32 + 1] = readSignedShort();
                maybeBranchTableA[var32 + 2] = readSignedShort();
                maybeBranchTableA[var32 + 3] = readSignedShort();
            }
        }

        if ((var0 = readSignedShort()) > 0) {
            maybeBranchTableB = new int[var0 << 2];

            for (byte var33 = 0; var33 < var0; var33 += 4) {
                maybeBranchTableB[var33] = readSignedShort();
                maybeBranchTableB[var33 + 1] = readSignedShort();
                maybeBranchTableB[var33 + 2] = readSignedShort();
                maybeBranchTableB[var33 + 3] = readSignedShort();
            }
        }

        GameEngine.closePackStream();
    }

    public static int um_j_360(int var0) {
        int var1;
        return ((var1 = segmentSlope[var0]) << DeviceConfig.fixedPointShift) / u_i_fB;
    }

    private static void um_a_213(int[] ints, Image[] images, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        int var9 = 25;
        int var10 = 0;

        while (var9 <= 1200) {
            int var11 = 0;
            if (var9 >= var5) {
                var11 = -((var9 - var5 << 7) / (1200 - var5));
            } else if (var9 <= var4) {
                var11 = (var9 - var4 << 6) / (25 - var4);
            }

            var3 = (var3 = 256000 / var9) * (k_i_fM - 1) / var6 % k_i_fM;
            int var12 = var11;
            int var13 = var8;
            int var14 = var7;
            byte var15 = 2;
            int var16 = var3;
            int var17 = var9;
            int[] ints2 = k_ai_aU;
            int[] ints3 = ints;
            int var20 = (k_i_fL << 8) / var17;

            for (int var21 = 0; var21 < 2; var21++) {
                int var22 = var16 + var21;

                while (var22 >= k_i_fM) {
                    var22 -= k_i_fM;
                }

                var22 = k_i_fL * var22 << 8;
                int var23 = var21 * var17;

                for (int var24 = 0; var24 < var17; var24++) {
                    int var25 = ints3[var22 >> 8];
                    if (((var22 >> 8) + 1) % k_i_fL != 0) {
                        int var26;
                        var25 = blendColors(var26 = ints3[(var22 >> 8) + 1], var25, var22 & 0xFF);
                    }

                    int var27 = var12;
                    var25 = var25;
                    int var28;
                    var27 = (var28 = var27 * 255) >> 8;
                    int var29 = (var25 >> 16 & 0xFF) + var27;
                    int var30 = (var25 >> 8 & 0xFF) + var27;
                    var25 = (var25 & 0xFF) + var27;
                    if (var29 < 0) {
                        var29 = 0;
                    } else if (var29 > 255) {
                        var29 = 255;
                    }

                    if (var30 < 0) {
                        var30 = 0;
                    } else if (var30 > 255) {
                        var30 = 255;
                    }

                    if (var25 < 0) {
                        var25 = 0;
                    } else if (var25 > 255) {
                        var25 = 255;
                    }

                    var25 = -16777216 + (var29 << 16) + (var30 << 8) + var25;
                    if (var13 != 0) {
                        var25 = blendColors(var14, var25, var13);
                    }

                    ints2[var23 + var24] = var25;
                    var22 += var20;
                }
            }

            images[var10++] = Image.createRGBImage(k_ai_aU, var9, 2, false);
            var9 += 8;
        }
    }

    private static void initRecordTables() {
        u_ai_u = new int[eventsByType[1].length * 3];
        u_ai_v = new int[eventsByType[4].length];
        u_ai_w = new int[eventsByType[5].length];

        for (int var0 = 0; var0 < eventsByType[1].length; var0++) {
            for (int var1 = 0; var1 < 3; var1++) {
                u_ai_u[var0 * 3 + var1] = eventParams[eventsByType[1][var0][0]][eventsByType[1][var0][1]][var1 + 1];
            }
        }

        for (int var2 = 0; var2 < eventsByType[4].length; var2++) {
            u_ai_v[var2] = eventParams[eventsByType[4][var2][0]][eventsByType[4][var2][1]][1];
        }

        for (int var3 = 0; var3 < eventsByType[5].length; var3++) {
            u_ai_w[var3] = eventParams[eventsByType[5][var3][0]][eventsByType[5][var3][1]][1];
        }
    }

    private static void um_g_338(int var0, int var1) {
        k_i_aY = var0;
        k_i_aZ = var1;
    }

    private static void drawPopupHeadline(int var0, int var1) {
        if (k_i_aY >= 0) {
            int[] ints = new int[4];
            menuSprites[3].um_a_111(k_i_ba, 1, ints, 0);
            k_aok_a[1].um_a_70(1);
            AnimatedSprite sprite = k_aok_a[1];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_241(k_i_aY);
            int var6 = var0 + ints[0];
            int var7 = var1 + ints[1];
            int var8 = var6;
            String text2 = text;
            Graphics g = graphics;
            sprite.um_a_166(g, text2, var8, var7, 17, true);
        }
    }

    private static boolean km_q_693() {
        boolean var0 = true;
        if (u_i_bB == -1) {
            var0 = false;
        }

        return var0;
    }

    private static boolean km_r_699() {
        boolean var0 = true;
        if (u_i_bB == u_i_bo - u_i_bC - 1) {
            var0 = false;
        }

        return var0;
    }

    private static void km_k_651(int var0, int var1) {
        int[] ints = new int[4];
        menuSprites[3].um_a_111(k_i_ba, 0, ints, 0);
        if (gameState == 35 || gameState == 9 || gameState == 33 || gameState == 34 || gameState == 8 || gameState == 7) {
            GameEngine.setTranslucentFillColor(-1156579328);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        }

        AnimatedSprite sprite = menuSprites[3];
        int var4 = k_i_ba;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_163(graphics, var4, var0, var1, 0, 0, 0);
        if (gameState != 34) {
            if (gameState == 33) {
                int var6 = menuSprites[62].um_g_334(3);
                int var7 = menuSprites[62].um_f_325(3);
                var4 = menuSprites[62].um_f_325(0);
                var0 = DeviceConfig.screenWidth >> 1;
                var1 = -(var6 >> 1);
                var1 += 4;
                var6 += 4;
                var1 += 26;
                var1 += DeviceConfig.screenHeight - var6 * u_i_bD >> 1;

                for (int var8 = 0; var8 < u_i_bD; var8++) {
                    if (var8 == 0) {
                        if (km_q_693()) {
                            sprite = menuSprites[62];
                            int var9 = var8 == u_i_bn && um_n_387() ? 9 : 10;
                            int var10 = var0 - (var4 >> 1);
                            int var11 = var1;
                            int var12 = var10;
                            int var13 = var9;
                            Graphics graphics2 = GameEngine.graphics;
                            sprite.um_a_163(graphics2, var13, var12, var11, 0, 0, 0);
                        }
                    } else if (var8 == u_i_bD - 1) {
                        if (km_r_699()) {
                            sprite = menuSprites[62];
                            int var15 = var8 == u_i_bn && um_n_387() ? 11 : 12;
                            int var16 = var0 - (var4 >> 1);
                            int var17 = var1;
                            int var18 = var16;
                            int var19 = var15;
                            Graphics graphics3 = GameEngine.graphics;
                            sprite.um_a_163(graphics3, var19, var18, var17, 0, 0, 0);
                        }
                    } else {
                        if (u_i_bn != 0 && u_i_bn != u_i_bD - 1) {
                            u_i_bE = u_i_bn;
                        }

                        if (var8 == u_i_bE) {
                            k_aok_a[0].um_a_70(2);
                        } else {
                            k_aok_a[0].um_a_70(1);
                        }

                        sprite = menuSprites[62];
                        int var21 = var8 == u_i_bE ? 2 : 3;
                        int var22 = var0 - (var7 >> 1);
                        int var23 = var1;
                        int var24 = var22;
                        int var25 = var21;
                        Graphics graphics4 = GameEngine.graphics;
                        sprite.um_a_163(graphics4, var25, var24, var23, 0, 0, 0);
                        GameEngine.graphics.setClip(var0 - (var7 >> 1) + 8, 0, var7 - 16, DeviceConfig.screenHeight);
                        u_z_E = false;
                        if (var8 == u_i_bE && !u_z_B) {
                            u_z_E = true;
                        }

                        int var27 = 0 + km_a_198(GameEngine.um_b_241(k_ai_R[var8 + u_i_bB]), var7 - 16);
                        sprite = k_aok_a[0];
                        Graphics graphics5 = GameEngine.graphics;
                        String text = GameEngine.um_b_241(k_ai_R[var8 + u_i_bB]);
                        var22 = var0 + var27;
                        var23 = var1 + (var6 - 4 >> 1);
                        var24 = var22;
                        String text2 = text;
                        graphics4 = graphics5;
                        sprite.um_a_166(graphics4, text2, var24, var23, 3, true);
                    }

                    var1 += var6;
                    GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                }
            } else if (k_ai_R != null) {
                int length = k_ai_R.length;
                int var32 = menuSprites[62].um_g_334(3);
                var4 = menuSprites[62].um_f_325(3);
                int var33 = var32 + 4;
                var1 += 26;

                for (int var34 = 0; var34 < length; var34++) {
                    sprite = menuSprites[62];
                    int var35 = var0 - (var4 >> 1);
                    int var36 = var1 + ints[1] + var33 * var34;
                    int var37 = var35;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.um_a_163(graphics6, 3, var37, var36, 0, 0, 0);
                }
            }
        }
    }

    private static void km_d_557(int var0, int var1, int var2) {
        km_k_651(var1, var2);
        drawPopupHeadline(var1, var2);
        if (gameState != 33) {
            int[] ints = new int[4];
            menuSprites[3].um_a_111(k_i_ba, 0, ints, 0);
            int length = k_ai_R.length;
            int var5 = menuSprites[62].um_g_334(3);
            var5 += 4;
            int var6 = menuSprites[62].um_f_325(3);
            var1 -= var6 >> 1;
            var2 += ints[1];
            var2 += 26;
            menuSprites[3].um_a_111(k_i_ba, 1, ints, 0);

            for (int var7 = 0; var7 < length; var7++) {
                k_aok_a[0].um_a_70(1);
                if (var7 == var0 && u_z_z) {
                    AnimatedSprite sprite = menuSprites[62];
                    int var9 = var2 + var7 * var5;
                    int var10 = var1;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_163(graphics, 2, var10, var9, 0, 0, 0);
                    k_aok_a[0].um_a_70(2);
                }

                AnimatedSprite sprite2 = k_aok_a[0];
                Graphics graphics2 = GameEngine.graphics;
                String text = GameEngine.um_b_241(k_ai_R[var7]);
                int var15 = screenCenterX + -4;
                int var16 = var2 + var7 * var5 + (var5 >> 1);
                int var17 = var15;
                String text2 = text;
                Graphics g = graphics2;
                sprite2.um_a_166(g, text2, var17, var16, 3, true);
            }
        }
    }

    private static void um_O_41() {
        k_z_C = false;
        km_y_740(0);
        int var0 = u_z_an ? 6 : 7;
        boolean var1 = false;
        int var2 = var0;
        boolean var3 = false;
        um_a_108(0, var2, var1, 0);
        um_c_283(-1, -1);
        um_u_418();
        (k_ow_a = new SoundManager(menuSprites[14], RaceHudLayout.k_i_j, RaceHudLayout.k_i_k)).um_a_76(0, 1);
        k_i_bc = 0;
    }

    static int getCurveRunSum(int var0) {
        int var1 = 0;
        int var2 = var0;
        if (segmentCurve[var0] == 0) {
            return 0;
        }

        while (segmentCurve[var0] * segmentCurve[var2] > 0) {
            var1 += segmentCurve[var2];
            if ((var2 = (var2 + 1) % segmentCount) == var0) {
                break;
            }
        }

        return var1;
    }

    static int getRoadPaletteValue(int var0, int var1, int var2) {
        var0 = var0 == 2 ? u_ai_aW[var1] : u_ai_aX[var1];
        return u_ai_aV[var0 * 13 + var2];
    }

    static RaceEntity um_b_242(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].racerId) {
                return racers[var1];
            }
        }

        return null;
    }

    private static RaceEntity um_d_299(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].characterType) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void um_P_43() {
        u_i_eL = (
                u_i_eL = GameEngine.fixedToInt(
                    ((backgroundYawAccum = backgroundYawAccum + (previousCameraYaw - cameraYaw)) * 360 >> DeviceConfig.angleShift) % 360 * u_i_eO
                )
            )
            % u_i_eN;
        u_i_eQ = GameEngine.fixedToInt(GameEngine.fixedMultiply(backgroundYawAccum, u_i_eV));
        u_i_eQ = Math.max(0, Math.min(DeviceConfig.screenWidth - u_i_eU, u_i_eQ));
        if (GameEngine.k_i_fg % 5 == 0) {
            u_i_eT++;
        }

        if (u_i_eT == u_i_eU) {
            u_i_eT = 0;
        }

        u_i_eS = u_i_eQ + u_i_eT;
        int var0 = 0 >> DeviceConfig.angleShift >> 1;
        u_i_eM = u_i_eK + (var0 >> 1);
        if (u_i_eQ > 0) {
            while (u_i_eQ > 0) {
                u_i_eQ = u_i_eQ - u_i_eU;
            }
        } else if (u_i_eQ < -u_i_eU) {
            while (u_i_eQ < -u_i_eU) {
                u_i_eQ = u_i_eQ + u_i_eU;
            }
        }

        if (u_i_eS > 0) {
            while (u_i_eS > 0) {
                u_i_eS = u_i_eS - u_i_eU;
            }
        } else if (u_i_eS < -u_i_eU) {
            while (u_i_eS < -u_i_eU) {
                u_i_eS = u_i_eS + u_i_eU;
            }
        }
    }

    private static void sortRacePositions() {
        RaceEntity racer;
        for (int i = racers.length - 1; i > 0 && (racer = racers[i - 1]).lap <= lapCount; i--) {
            if (racers[i].racePosition > racer.racePosition && racers[i].um_a_178(racer) > 0) {
                racers[i].racePosition = i - 1;
                racers[i - 1].racePosition = i;
                racer = racers[i];
                racers[i] = racers[i - 1];
                racers[i - 1] = racer;
            }
        }
    }

    static int milliToFixed(int var0) {
        return (var0 << DeviceConfig.fixedPointShift) / 1000;
    }

    static int kmhToFixedMetersPerSecond(int var0) {
        return (var0 << DeviceConfig.fixedPointShift) * 10 / 36;
    }

    static int um_b_248(int var0, int var1, int var2) {
        int var3 = GameEngine.FIXED_ONE;
        boolean var4 = false;
        return var0 + GameEngine.fixedMultiply(Math.min(Math.max(var2, 0), var3), var1 - var0);
    }

    private static int convertFixedPointBits(int var0, int var1, int var2) {
        if (var2 > var1) {
            return var0 << var2 - var1;
        } else {
            return var2 < var1 ? var0 >> var1 - var2 : var0;
        }
    }

    private static void insertTimeAttackRecord(int var0, int var1) {
        if (u_ai_u[u_as_a[12] * 3] == 0) {
            for (int var2 = 0; var2 < 3; var2++) {
                u_ai_u[u_as_a[12] * 3 + var2] = var1;
            }
        } else {
            int var3 = 2;

            for (int var4 = 0; var4 < 2 - var0; var4++) {
                u_ai_u[u_as_a[12] * 3 + var3] = u_ai_u[u_as_a[12] * 3 + var3 - 1];
                var3--;
            }

            u_ai_u[u_as_a[12] * 3 + var3] = var1;
        }
    }

    private static void um_k_371(int var0, int var1) {
        stopAndGoLightFrame = var0;
        stopAndGoPhaseTimer = var1;
    }

    private static void um_R_47() {
        selectedEventCategory = 6;
        um_Y_59();
        raceTrackSlot[0] = 0;
        raceTrackIndex[0] = 0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        raceModeNames[0] = GameEngine.um_b_241(157);
        byte var0 = 0;
        raceModeHints[0] = GameEngine.um_b_241(177 + raceEventType[var0]);
        isTutorialRace = true;
        raceThumbnailFrame[0] = (byte)um_F_17(0);
        raceSecondaryImageFrame[0] = (byte)um_G_20(0);
        var0 = 0;
        int[][] ints = eventParams[raceTrackIndex[var0]];
        var0 = 0;
        raceEventType[0] = (byte)ints[raceVariantIndex[var0]][0];
        raceTrackNames[0] = GameEngine.um_b_241(59);
        u_i_bP = 0;
        u_i_bv = 0;
        u_str_g = GameEngine.um_b_241(getDriverNameTextId(u_i_bP));
        GameEngine.um_b_241(174);
        tutorialStep = 0;
        isFireHeldAtStart = 0;
        tutorialRingBase = 0;
        u_str_h = GameEngine.um_b_241(263 + GameEngine.randomRange(0, 7));
    }

    private static void km_aH_327() {
        if (tutorialStep <= 9) {
            if (gameState == 42 || gameState == 41) {
                if (gameState != 41 || isFireHeldAtStart == -1) {
                    GameEngine.setTranslucentFillColor(-1157627904);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, KIfc_u.k_i_a, 105);
                    if (isFireHeldAtStart > 0 && tutorialStep < 9) {
                        k_aok_a[1].um_a_70(2);
                        if (isFireHeldAtStart % 3 >= 1) {
                            AnimatedSprite sprite = k_aok_a[1];
                            Graphics graphics = GameEngine.graphics;
                            String text = GameEngine.um_b_241(80);
                            int var3 = KIfc_u.k_i_b;
                            String text2 = text;
                            Graphics g = graphics;
                            sprite.um_a_166(g, text2, var3, 102, 33, true);
                        }
                    } else if (gameState == 41 && isFireHeldAtStart == -1) {
                        k_aok_a[1].um_a_70(1);
                        short[] shorts = k_aok_a[1].um_a_149(GameEngine.um_b_241(79), KIfc_u.k_i_d);
                        AnimatedSprite sprite2 = k_aok_a[1];
                        Graphics graphics2 = GameEngine.graphics;
                        String text3 = GameEngine.um_b_241(79);
                        int var10 = KIfc_u.k_i_c;
                        short[] shorts2 = shorts;
                        String text4 = text3;
                        Graphics g2 = graphics2;
                        sprite2.um_a_167(g2, text4, shorts2, var10, 5, 0, -1, 17, -1);
                        sprite2 = k_aok_a[1];
                        graphics2 = GameEngine.graphics;
                        text3 = GameEngine.um_b_241(50);
                        int var14 = KIfc_u.k_i_b;
                        text4 = text3;
                        g2 = graphics2;
                        sprite2.um_a_166(g2, text4, var14, 102, 33, true);
                        if (GameEngine.getJustPressedKey() == 17 || um_r_407()) {
                            um_a_76(4, 17);
                            pushOrRewindToState(4);
                        }
                    }

                    if (gameState == 42) {
                        if (tutorialStep >= 0 && tutorialStep <= 3 || tutorialStep == 5 || tutorialStep == 6) {
                            um_g_336(3000);
                            int var15;
                            int var16 = (var15 = menuSprites[63].um_f_325(1)) >> 2;
                            var15 = DeviceConfig.screenWidth - var15 - (var15 >> 2);
                            int var17 = menuSprites[63].um_g_334(1);
                            var17 = (DeviceConfig.screenHeight >> 1) - var17 / 2;
                            int var18 = menuSprites[63].um_g_334(4);
                            var18 = DeviceConfig.screenHeight - var18 - menuSprites[62].um_g_334(3);
                            switch (tutorialStep) {
                                case 0:
                                    if (um_i_351() && !km_b_408()) {
                                        AnimatedSprite sprite3 = menuSprites[63];
                                        var18 = var17;
                                        var17 = var16;
                                        Graphics graphics3 = GameEngine.graphics;
                                        sprite3.um_a_163(graphics3, 1, var17, var18, 0, 0, 0);
                                        break;
                                    }

                                    AnimatedSprite sprite4 = menuSprites[63];
                                    var18 = var17;
                                    var17 = var16;
                                    Graphics graphics4 = GameEngine.graphics;
                                    sprite4.um_a_163(graphics4, 0, var17, var18, 0, 0, 0);
                                    break;
                                case 1:
                                    if (um_i_351() && !km_e_570()) {
                                        AnimatedSprite sprite5 = menuSprites[63];
                                        var18 = var17;
                                        var17 = var15;
                                        Graphics graphics5 = GameEngine.graphics;
                                        sprite5.um_a_163(graphics5, 3, var17, var18, 0, 0, 0);
                                    } else {
                                        AnimatedSprite sprite6 = menuSprites[63];
                                        var18 = var17;
                                        var17 = var15;
                                        Graphics graphics6 = GameEngine.graphics;
                                        sprite6.um_a_163(graphics6, 2, var17, var18, 0, 0, 0);
                                    }
                                case 2:
                                default:
                                    break;
                                case 3:
                                    if (um_i_351() && !um_a_63()) {
                                        AnimatedSprite sprite7 = menuSprites[63];
                                        var17 = var18;
                                        Graphics graphics7 = GameEngine.graphics;
                                        sprite7.um_a_163(graphics7, 5, 15, var17, 0, 0, 0);
                                    } else {
                                        AnimatedSprite sprite8 = menuSprites[63];
                                        var17 = var18;
                                        Graphics graphics8 = GameEngine.graphics;
                                        sprite8.um_a_163(graphics8, 4, 15, var17, 0, 0, 0);
                                    }
                            }
                        }

                        if (tutorialStep == 4) {
                            RaceEffects.k_ob_a.um_b_251(20, 70, 2048, 0);
                        } else if (tutorialStep == 7) {
                            km_bl_497();
                            RaceEffects.k_ob_c.um_b_251(20, 50, 2048, 0);
                            k_aok_a[1].um_a_70(2);
                            if (playerRacer.ringCount < 10) {
                                AnimatedSprite sprite9 = k_aok_a[1];
                                String text5 = "X" + playerRacer.ringCount;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite9.um_a_166(graphics9, text5, 370, 102, 33, true);
                            }
                        } else if (tutorialStep == 5 || tutorialStep == 6) {
                            AnimatedSprite sprite10 = menuSprites[25];
                            Graphics graphics10 = GameEngine.graphics;
                            sprite10.um_a_163(graphics10, 18, 10, 25, 0, 0, 0);
                            sprite10 = menuSprites[25];
                            graphics10 = GameEngine.graphics;
                            sprite10.um_a_163(graphics10, 3, 10, 25, 0, 0, 0);
                        } else if (tutorialStep == 8) {
                            AnimatedSprite sprite11 = menuSprites[11];
                            Graphics graphics11 = GameEngine.graphics;
                            sprite11.um_a_163(graphics11, 8, 20, 70, 0, 0, 0);
                        }

                        k_aok_a[1].um_a_70(1);
                        short[] shorts3 = k_aok_a[1].um_a_149(GameEngine.um_b_241(69 + tutorialStep), KIfc_u.k_i_d);
                        AnimatedSprite sprite12 = k_aok_a[1];
                        Graphics graphics12 = GameEngine.graphics;
                        String text6 = GameEngine.um_b_241(69 + tutorialStep);
                        int var42 = KIfc_u.k_i_c;
                        short[] shorts4 = shorts3;
                        String text7 = text6;
                        Graphics g3 = graphics12;
                        sprite12.um_a_167(g3, text7, shorts4, var42, 5, 0, -1, 17, -1);
                    }
                }
            }
        }
    }

    private static void um_T_51() {
        unlockedDriverFlags = 7;
        unlockedTrackFlags = 7;
        unlockedClassFlags = 3;
        unlockedCupFlags = 17;
        completedCupFlags = 0;
        newCupFlags = 0;

        for (int var0 = 0; var0 < unusedSavedInts.length; var0++) {
            unusedSavedInts[var0] = 0;
        }

        for (int var1 = 0; var1 < cupMedalFlags.length; var1++) {
            cupMedalFlags[var1] = 0;
        }

        um_L_36(0);
        um_M_38(0);
    }

    private static boolean isCupCompleted(int var0, int var1) {
        return (completedCupFlags & 1 << var1 * u_ai_P.length + var0) != 0;
    }

    private static void um_l_378(int var0, int var1) {
        newCupFlags = newCupFlags | 1 << var0 + var1 * u_ai_P.length;
    }

    private static void um_m_385(int var0, int var1) {
        unlockedCupFlags = unlockedCupFlags | 1 << var0 + var1 * u_ai_P.length;
    }

    private static void um_U_53() {
        unlockedCupFlags = -1;
    }

    private static boolean um_d_304(int var0, int var1) {
        return (unlockedCupFlags & 1 << var0 + var1 * u_ai_P.length) != 0;
    }

    private static void um_L_36(int var0) {
        unlockedDriverFlags |= 1 << var0;
    }

    private static void um_V_55() {
        for (int i = 0; i < um_i_349(); i++) {
            um_L_36(i);
        }
    }

    private static boolean um_j_362(int var0) {
        for (int var1 = 0; var1 < cupMedalFlags.length; var1++) {
            int var2 = 0;
            int var3 = var0;
            var2 = var1;
            if ((cupMedalFlags[var2] & 1 << var3 * 3) == 0) {
                return false;
            }
        }

        return true;
    }

    private static boolean um_k_370(int var0) {
        return (unlockedDriverFlags & 1 << var0) != 0;
    }

    private static void um_M_38(int var0) {
        unlockedTrackFlags |= 1 << var0;
    }

    private static void um_W_57() {
        for (int var0 = 0; var0 < k_as_e.length / 8; var0++) {
            um_M_38(var0);
        }
    }

    private static boolean um_l_377(int var0) {
        return (unlockedTrackFlags & 1 << var0) != 0;
    }

    private static void um_N_40(int var0) {
        unlockedClassFlags |= 1 << var0;
    }

    private static void um_X_58() {
        for (int var0 = 0; var0 < k_aas_b.length; var0++) {
            um_N_40(var0);
        }
    }

    private static boolean um_m_384(int var0) {
        return (unlockedClassFlags & 1 << var0) != 0;
    }

    private static void um_Y_59() {
        currentRaceIndex = 0;
        raceCount = 1;
        if (raceTrackSlot == null) {
            raceTrackSlot = new byte[4];
        }

        if (raceTrackIndex == null) {
            raceTrackIndex = new byte[4];
        }

        if (raceTrackNames == null) {
            raceTrackNames = new String[4];
        }

        if (raceThumbnailFrame == null) {
            raceThumbnailFrame = new byte[4];
        }

        if (raceSecondaryImageFrame == null) {
            raceSecondaryImageFrame = new byte[4];
        }

        if (raceVariantIndex == null) {
            raceVariantIndex = new byte[4];
        }

        if (raceModeNames == null) {
            raceModeNames = new String[4];
        }

        if (raceModeHints == null) {
            raceModeHints = new String[4];
        }

        if (raceEventType == null) {
            raceEventType = new byte[4];
        }
    }

    static int um_n_388(int var0) {
        return raceTrackIndex[var0];
    }

    static int um_o_394(int var0) {
        return raceVariantIndex[var0];
    }

    static int um_p_399(int var0) {
        return raceEventType[var0];
    }

    private static void um_O_42(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            racers[var1].um_e_316(var0);
        }
    }

    private static void assignCatchUpToRacerBehind() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankBehind());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankBehind())
        ) {
            if (racer.aiPaceMode != 3 && racer.um_a_178(playerRacer) <= -8192) {
                racer.um_e_316(3);
                return;
            }
        }
    }

    private static void assignSlowDownToRacerAhead() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankAhead());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankAhead())
        ) {
            if (racer.aiPaceMode != 2 && racer.um_a_178(playerRacer) >= 8192) {
                racer.um_e_316(2);
                return;
            }
        }
    }

    private static void um_ab_218() {
        if (GameEngine.isKeyJustReleased(debugCodeKeys[debugCodeProgress])) {
            debugCodeProgress++;
        } else if (GameEngine.getJustReleasedKey() != -1) {
            debugCodeProgress = 0;
        }

        if (GameEngine.isKeyJustReleased(17) && debugToggle) {
            um_t_414();
        }

        if (debugCodeProgress == debugCodeKeys.length) {
            debugToggle = !debugToggle;
            debugCodeProgress = 0;
            areDebugKeysEnabled = !areDebugKeysEnabled;
            isInstantFinishArmed = false;
            isInstantFinishLocked = false;
        }
    }

    static void maybeHandleItemCheat(RaceEntity racer) {
        if (racer == playerRacer) {
            if (debugCodeProgress == itemCheatPrefixKeys.length) {
                int var1;
                if ((var1 = GameEngine.getJustReleasedKey()) >= 7 && var1 <= 15) {
                    racer.forcedNextItem = var1 - 7;
                    debugCodeProgress = 0;
                    return;
                }
            } else {
                if (GameEngine.isKeyJustReleased(itemCheatPrefixKeys[debugCodeProgress])) {
                    debugCodeProgress++;
                    return;
                }

                if (GameEngine.getJustReleasedKey() != -1) {
                    debugCodeProgress = 0;
                }
            }
        }
    }

    private static boolean um_m_381() {
        if (um_a_84(0, 0, 60, 60)) {
            k_i_dm++;
        }

        if (um_a_84(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight) && !um_b_252(0, 0, 60, 60)) {
            k_i_dm = 0;
        }

        if (k_i_dm >= 5) {
            k_z_W = true;
            u_z_v = !u_z_v;
            k_i_dm = 0;
        }

        if (GameEngine.isKeyJustReleased(cheatCodeKeys[cheatCodeProgress])) {
            cheatCodeProgress++;
        } else if (GameEngine.getJustReleasedKey() != -1) {
            cheatCodeProgress = 0;
        }

        if (GameEngine.isKeyJustReleased(17)) {
            um_t_414();
        }

        if (k_z_W) {
            cheatCodeProgress = 0;
            isInstantFinishArmed = false;
            isInstantFinishLocked = false;
            areCheatsEnabled = !areCheatsEnabled;
            k_z_W = !k_z_W;
            u_z_u = true;
            um_V_55();
            um_X_58();
            um_W_57();
            um_U_53();
            return true;
        }

        if (cheatCodeProgress == cheatCodeKeys.length) {
            cheatCodeProgress = 0;
            areCheatsEnabled = !areCheatsEnabled;
            isInstantFinishArmed = false;
            isInstantFinishLocked = false;
            if (areCheatsEnabled) {
                um_V_55();
                um_X_58();
                um_W_57();
                um_U_53();
            }

            return true;
        } else {
            return false;
        }
    }

    private static int um_I_26(int var0) {
        return introCameraPaths[introPathIndex][var0 << 2];
    }

    private static int um_J_29(int var0) {
        return introCameraPaths[introPathIndex][(var0 << 2) + 1];
    }

    private static int um_K_32(int var0) {
        return introCameraPaths[introPathIndex][(var0 << 2) + 2] * GameEngine.ANGLE_FULL_CIRCLE / 360;
    }

    private static int um_L_35(int var0) {
        return introCameraPaths[introPathIndex][(var0 << 2) + 3] * GameEngine.ANGLE_FULL_CIRCLE / 360;
    }

    private static void um_P_44(int var0) {
        if (introCameraPaths != null) {
            um_af_222();
            introPathIndex = var0;
            introKeyframe = 0;
            cameraSegment = um_I_26(0);
            previousCameraYaw = cameraYaw = um_K_32(introKeyframe);
            cameraLateral = 0;
            appliedCameraHeight = cameraHeight = um_J_29(introKeyframe);
        }
    }

    static void um_a_83(int var0, int var1, int var2, int var3) {
        if (!isRaceFinished) {
            if (u_i_aF <= 0 || u_i_fh <= var3) {
                u_i_fd = var0;
                u_i_fe = var1;
                u_i_ff = var2;
                u_i_fh = var3;
                u_i_fg = 1;
                u_i_aF = var0;
            }
        }
    }

    private static void um_ac_219() {
        u_i_aF = 0;
        um_f_329(0, 0);
    }

    private static void um_Q_46(int var0) {
        if (isRaceFinished) {
            um_ac_219();
        } else {
            if (u_i_aF > 0) {
                int var1;
                var1 = ((var1 = u_i_aF * u_i_fh) << DeviceConfig.fixedPointShift) / u_i_fd;
                int var2 = GameEngine.fixedToInt(u_i_fe * var1) * u_i_fg;
                var1 = GameEngine.fixedToInt(u_i_ff * var1) * u_i_fg;
                um_f_329(var2, var1);
                u_i_fg = -u_i_fg;
                if ((u_i_aF -= var0) <= 0) {
                    um_f_329(0, 0);
                    return;
                }
            }
        }
    }

    private static void formatTime(int var0, boolean param1, boolean param2, boolean var3) { int var2 = param2 ? 1 : 0; int var1 = param1 ? 1 : 0;
        var2 = var0;
        var1 = Math.abs(var0) & GameEngine.FIXED_ONE - 1;
        var2 = Math.abs(var2) >> DeviceConfig.fixedPointShift;
        numberBuffer.delete(0, numberBuffer.length());
        int var4 = var2 / 60;
        if (var3) {
            if (var0 > 0) {
                numberBuffer.append('+');
            } else {
                numberBuffer.append('-');
            }
        }

        if (var4 < 10) {
            numberBuffer.append('0');
        }

        numberBuffer.append(var4);
        numberBuffer.append(':');
        if ((var0 = var2 % 60) < 10) {
            numberBuffer.append('0');
        }

        numberBuffer.append(var0);
        numberBuffer.append('.');
        if ((var1 = var1 * 100 / GameEngine.FIXED_ONE) < 10) {
            numberBuffer.append('0');
        }

        numberBuffer.append(var1);
        numberBuffer.append('0');
    }

    private static void um_R_48(int var0) {
        switch (var0) {
            case 2:
                startCountdownRemainingMs = 4000;
                countdownTimerMs = 1000;
                countdownSoundTimerMs = 1000;
                break;
            case 3:
                startCountdownRemainingMs = 3000;
                countdownTimerMs = 1000;
                countdownSoundTimerMs = 1000;
                break;
            case 4:
                startCountdownRemainingMs = 2000;
                countdownTimerMs = 1000;
                countdownSoundTimerMs = 1000;
                break;
            case 5:
                startCountdownRemainingMs = 1000;
                countdownTimerMs = 1000;
                countdownSoundTimerMs = 1000;
                break;
            case 6:
                startCountdownRemainingMs = 0;
                countdownTimerMs = 1000;
                countdownSoundTimerMs = 1000;
        }

        raceStartPhase = var0;
    }

    private static void um_ad_220() {
        um_a_186(false);
        int var0 = countdownTimerMs / 100;
        if (raceStartPhase >= 3 && raceStartPhase <= 6) {
            int var1 = 0;
            if (raceEventType[var1] != 11) {
                var1 = raceStartPhase - 3;
                int var2 = menuSprites[61].um_a_65(var1);
                var2 = Math.min(10 - var0, var2 - 1);
                AnimatedSprite sprite = menuSprites[61];
                int screenCenterX2 = screenCenterX;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_164(graphics, var1, var2, screenCenterX2, 100, 0, 0, 0);
            }
        }

        if (raceStartPhase == 6 && var0 < 7) {
            UCls_c.um_a_97(61, 22, GameEngine.FIXED_ONE * (var0 + 1), screenCenterX, 100, 0, false, 255 - 51 * (var0 >> 1), true);
        }

        drawWeatherType1();
        um_U_54(GameEngine.k_i_fe);
        um_ag_223();
    }

    private static void formatThousands(int var0, char var1, boolean var2) {
        numberBuffer.delete(0, numberBuffer.length());
        numberBuffer.append(var0);
        int var3;
        if ((var3 = (var0 = numberBuffer.length()) % 3) == 1 && var2 && var0 <= 4 || var3 == 0) {
            var3 += 3;
        }

        char[] chars = new char[var0];
        numberBuffer.getChars(0, var0, chars, 0);
        numberBuffer.delete(0, numberBuffer.length());

        for (int var5 = 0; var5 < var0; var5++) {
            if (var5 == var3) {
                numberBuffer.append(var1);
                var3 += 3;
            }

            numberBuffer.append(chars[var5]);
        }
    }

    private static void um_ae_221() {
        k_i_ci = 0;
        um_S_50(0);
    }

    private static void um_S_50(int var0) {
        k_i_ci = var0;
        if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 426;
            cameraDistanceBehind = 1087;
            u_i_fr = CameraHorizonPresets.MODE0_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 146;
            cameraDistanceBehind = 200;
            u_i_fr = CameraHorizonPresets.MODE1_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 102;
            cameraDistanceBehind = 100;
            u_i_fr = CameraHorizonPresets.MODE2_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 1280;
            cameraDistanceBehind = 450;
            u_i_fr = CameraHorizonPresets.MODE3_VALUE;
            cameraPitchOffset = 0;
        }

        appliedCameraHeight = cameraHeight;
        maybeSmoothedPlayerValue = 0;
        maybeBoostCameraLag = 0;
        maybeCameraPreset = u_i_fr;
    }

    static int um_b_237() {
        return k_i_ci;
    }

    static void um_a_70(int var0) {
        if (isRaceFinished) {
            um_S_50(0);
        }

        label260: {
            label278: {
                maybeCameraPreset = u_i_fr;
                previousCameraYaw = cameraYaw;
                int maybeSmoothedPlayerValue2 = maybeSmoothedPlayerValue;
                int var2;
                int var3 = Math.max(var2 = var0 * 5, 0);
                int var4 = GameEngine.FIXED_ONE;
                maybeSmoothedPlayerValue = maybeSmoothedPlayerValue2
                        + (Math.min(var3, var4) * (playerRacer.heightAboveGround - maybeSmoothedPlayerValue) >> DeviceConfig.fixedPointShift)
                    >> 1;
                if (isRaceFinished) {
                    byte var5 = 0;
                    if (raceEventType[var5] == 0) {
                        break label278;
                    }

                    var5 = 0;
                    if (raceEventType[var5] == 2) {
                        break label278;
                    }
                }

                if (playerRacer.speed <= 0 && !playerRacer.u_z_d && !playerRacer.k_z_q) {
                    break label260;
                }

                var2 = var0;
                convertToSegmentFrame(playerRacer.lateralPosition, playerRacer.segmentProgress, playerRacer.segmentIndex, cameraSegment);
                if (playerRacer.driftDirection == 0) {
                    targetCameraYaw = playerRacer.bodyAngle;
                    var4 = MAX_HEADING_ANGLE;
                } else {
                    targetCameraYaw = (Math.abs(playerRacer.headingAngle) + driftCameraYaw) * playerRacer.driftDirection;
                    var4 = SHARP_CURVE_ANGLE;
                }

                if (playerRacer.segmentIndex != cameraSegment && (playerRacer.segmentIndex > cameraSegment || playerRacer.lap != playerRacer.previousLap)) {
                    int segmentIndex = playerRacer.segmentIndex;

                    while (segmentIndex != cameraSegment) {
                        targetCameraYaw = targetCameraYaw - segmentCurve[segmentIndex];
                        if (--segmentIndex < 0) {
                            segmentIndex += segmentCount;
                        }
                    }
                }

                int var7;
                if ((var7 = targetCameraYaw - cameraYaw) != 0) {
                    int var8 = k_ai_ae[k_i_ci];
                    int var9 = k_ai_af[k_i_ci];
                    if (var7 * var2 / var8 == 0) {
                        cameraYaw = targetCameraYaw;
                    } else {
                        if (var2 < var8) {
                            var7 = var7 * var2 / var8;
                        }

                        if (Math.abs(var7) > var9) {
                            var7 = var7 > 0 ? var9 : -var9;
                        }

                        cameraYaw += var7;
                    }
                }

                if (Math.abs(cameraYaw) > var4) {
                    cameraYaw = cameraYaw > 0 ? var4 : -var4;
                }

                var2 = cameraDistanceBehind;
                if (maybeBoostCameraLag == 0) {
                    k_i_fN = 0;
                }

                if (k_i_ci == 0) {
                    k_i_fN += var0;
                    if (playerRacer.u_z_e) {
                        k_i_fN += var0 << 1;
                    }

                    var4 = playerRacer.speed - playerRacer.previousSpeed;
                    if (playerRacer.u_i_J > 0 || maybeBoostCameraLag > 0 && playerRacer.boostTimer <= 0) {
                        var4 = -720;
                    }

                    if (playerRacer.u_i_J > 0) {
                        playerRacer.u_i_J -= var0 << 5;
                        if (playerRacer.u_i_J < 0) {
                            playerRacer.u_i_J = 0;
                            playerRacer.u_z_e = false;
                            playerRacer.u_i_K = -1;
                            maybeBoostCameraLag = 0;
                            k_i_fN = 0;
                        }
                    }

                    if ((var4 >= 0 || playerRacer.u_z_e) && playerRacer.u_i_J <= 0) {
                        if (RaceEntity.previousGear >= playerRacer.gearTopSpeeds.length - 1
                            || playerRacer.boostTimer > 0
                            || playerRacer.u_z_e && playerRacer.u_i_J == 0) {
                            var7 = playerRacer.u_z_e ? 3200 : 300;
                            if (playerRacer.driftDirection != 0) {
                                var7 = 100;
                            }

                            boolean var10 = false;
                            if (maybeBoostCameraLag < var7) {
                                int var11 = playerRacer.gearAccelResistance[RaceEntity.previousGear];
                                if ((var11 = var7 * k_i_fN / var11) >= var7) {
                                    if (maybeBoostCameraLag < var7) {
                                        if (maybeBoostCameraLag >> 10 == var7 >> 10) {
                                            var10 = true;
                                        }

                                        if ((var11 = um_b_248(0, var7 - maybeBoostCameraLag, CAMERA_LAG_GROW_RATE)) == 0) {
                                            maybeBoostCameraLag = var7;
                                        } else {
                                            maybeBoostCameraLag += var11;
                                        }
                                    }
                                } else if (var11 > maybeBoostCameraLag) {
                                    maybeBoostCameraLag = var11;
                                }
                            }

                            if (playerRacer.u_z_e && var10) {
                                if (!playerRacer.u_z_f) {
                                    RaceEntity.spawnProjectile(3, playerRacer, 1, false);
                                }

                                playerRacer.u_z_f = true;
                                playerRacer.consumeTrailingItem(false);
                            }
                        } else {
                            k_i_fN = 0;
                            if (maybeBoostCameraLag != 0) {
                                if ((var7 = um_b_248(0, 0 - maybeBoostCameraLag, CAMERA_LAG_RELEASE_RATE)) == 0) {
                                    maybeBoostCameraLag = 0;
                                } else {
                                    maybeBoostCameraLag += var7;
                                }
                            }
                        }
                    } else {
                        k_i_fN = 0;
                        if ((var7 = -CAMERA_LAG_PULL_SCALE * var4 / CAMERA_LAG_ACCEL_DIVISOR) > CAMERA_LAG_PULL_SCALE << 2) {
                            var7 = CAMERA_LAG_PULL_SCALE << 1;
                        }

                        maybeBoostCameraLag = um_b_248(maybeBoostCameraLag, CAMERA_LAG_MIN, var7);
                    }

                    var2 += maybeBoostCameraLag;
                }

                var4 = GameEngine.ANGLE_180 + cameraYaw;
                if (playerRacer.segmentIndex != cameraSegment) {
                    var7 = playerRacer.segmentIndex;

                    while (var7 != cameraSegment) {
                        var4 += segmentCurve[var7];
                        if (--var7 < 0) {
                            var7 += segmentCount;
                        }
                    }
                }

                moveByHeading(playerRacer.segmentIndex, playerRacer.lateralPosition, playerRacer.segmentProgress, var2, var4, true, false);
                cameraLateral = resultLateral;
                cameraProgress = resultProgress;
                if (cameraSegment != resultSegment) {
                    boolean var12 = false;
                    if (resultSegment > cameraSegment || cameraSegment - resultSegment > segmentCount >> 1) {
                        var12 = true;
                    }

                    for (int var13 = cameraSegment; var13 != resultSegment; previousCameraYaw = previousCameraYaw + segmentCurve[var13]) {
                        if (var12) {
                            var13 = nextSegment(var13);
                        } else {
                            var13 = previousSegment(var13);
                        }

                        cameraYaw = cameraYaw + segmentCurve[var13];
                    }

                    cameraSegment = resultSegment;
                }

                if (playerRacer.u_i_y == 2) {
                    if (cameraSegment == playerRacer.segmentIndex) {
                        if (playerRacer.u_i_z == 2) {
                            if (cameraLateral > playerRacer.lateralPosition) {
                                cameraLateral = playerRacer.lateralPosition;
                                if ((cameraProgress = playerRacer.segmentProgress - var2) < 0) {
                                    cameraProgress = 0;
                                }

                                cameraYaw = 0;
                            }
                        } else if (cameraLateral < playerRacer.lateralPosition) {
                            cameraLateral = playerRacer.lateralPosition;
                            if ((cameraProgress = playerRacer.segmentProgress - var2) < 0) {
                                cameraProgress = 0;
                            }

                            cameraYaw = 0;
                        }
                    } else {
                        convertToSegmentFrame(playerRacer.lateralPosition, playerRacer.segmentProgress, playerRacer.segmentIndex, cameraSegment);
                        var7 = convertedLateral;
                        var4 = convertedProgress;
                        if (playerRacer.u_i_z == 2) {
                            if (cameraLateral > var7) {
                                cameraLateral = var7;
                                cameraProgress = var4 - var2;
                                convertToSegmentFrame(playerRacer.lateralPosition, 0, playerRacer.segmentIndex, cameraSegment);
                                int convertedProgress2 = convertedProgress;
                                if (cameraProgress > convertedProgress2) {
                                    cameraProgress = convertedProgress2 - 1;
                                }

                                cameraYaw = 0;
                            }
                        } else if (cameraLateral < var7) {
                            cameraLateral = var7;
                            cameraProgress = var4 - var2;
                            convertToSegmentFrame(playerRacer.lateralPosition, 0, playerRacer.segmentIndex, cameraSegment);
                            int convertedProgress3 = convertedProgress;
                            if (cameraProgress > convertedProgress3) {
                                cameraProgress = convertedProgress3 - 1;
                            }

                            cameraYaw = 0;
                        }
                    }
                }
                break label260;
            }

            int var16 = 8 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            int roadCenterLateral = RaceEntity.getRoadCenterLateral() - cameraLateral;
            var16 = var16 * roadCenterLateral / roadHalfWidth;
            um_c_288(RaceEntity.distanceInTrackUnits(playerRacer.speed * 7 >> 3, var0), var16, true);
        }

        cameraPitch = um_b_248(cameraPitch, segmentSlope[cameraSegment], var0 * 6);
    }

    private static void um_af_222() {
        cameraSegment = segmentCount - 1;
        cameraProgress = 0;
        if (cameraSegment < 0) {
            cameraSegment = cameraSegment + segmentCount;
        }

        cameraYaw = 0;
        previousCameraYaw = 0;
        backgroundYawAccum = 0;
        cameraYawExtra = 0;
        cameraLateral = -Math.abs(playerRacer.lateralPosition);
        RaceEntity.u_i_C = 0;
        RaceEntity.u_i_D = 0;
        cameraPitch = segmentSlope[cameraSegment];
        u_i_bY = 0;
        u_i_bZ = 0;
        u_i_ca = 1;
        um_ae_221();
    }

    private static void um_c_288(int var0, int var1, boolean var2) {
        moveByHeading(cameraSegment, cameraLateral, cameraProgress, var0, var1, true, false);
        if (var2) {
            cameraLateral = resultLateral;
        }

        cameraProgress = resultProgress;
        if (cameraSegment != resultSegment) {
            boolean var3 = false;
            if (resultSegment > cameraSegment || cameraSegment - resultSegment > segmentCount >> 1) {
                var3 = true;
            }

            for (int var4 = cameraSegment; var4 != resultSegment; previousCameraYaw = previousCameraYaw + segmentCurve[var4]) {
                if (var3) {
                    var4 = nextSegment(var4);
                } else {
                    var4 = previousSegment(var4);
                }
            }

            cameraSegment = resultSegment;
        }

        var1 = nextSegment(cameraSegment);
        if (segmentCurve[var1] != 0) {
            if (segmentCurve[var1] > 0) {
                var0 = 1024 + GameEngine.fixedToInt((roadHalfWidth + cameraLateral) * GameEngine.tan(segmentCurve[var1]));
            } else {
                var0 = 1024 + GameEngine.fixedToInt((roadHalfWidth - cameraLateral) * GameEngine.tan(-segmentCurve[var1]));
            }

            var0 = (cameraProgress << 10) / var0;
        } else {
            var0 = cameraProgress;
        }

        cameraYaw = segmentCurve[cameraSegment] * (1024 - var0) / 1024;
    }

    private static void um_ag_223() {
        um_f_329(0, 0);
        if (k_i_cq != 0) {
            if ((k_i_cm & 1) != 0 && selectedEventCategory != 6) {
                for (int var0 = 0; var0 < racers.length; var0++) {
                    RaceEntity racer;
                    int var2 = (racer = racers[var0]).k_i_aq;
                    int var3 = 10 + var0 * 45;
                    if (racer.entityKind == 0) {
                        var2 = racer.characterType;
                    }

                    AnimatedSprite sprite = menuSprites[60];
                    int var5 = var3;
                    int var6 = var2;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_163(graphics, var6, var5, 1, 0, 0, 0);
                }

                byte var8 = 68;
                int var9 = KIfc_r.k_i_fe;
                AnimatedSprite sprite2 = menuSprites[11];
                int var11 = var9;
                int racePosition = playerRacer.racePosition;
                Graphics graphics2 = GameEngine.graphics;
                sprite2.um_a_163(graphics2, racePosition, var9, 68, 0, 0, 0);
                sprite2 = menuSprites[14];
                int var14 = playerRacer.racePosition + 17;
                graphics2 = GameEngine.graphics;
                sprite2.um_a_163(graphics2, var14, var11, 68, 0, 0, 0);
            }

            if ((k_i_cm & 512) != 0) {
                k_aok_a[1].um_a_70(0);
                AnimatedSprite sprite3 = k_aok_a[1];
                String text = GameEngine.um_b_241(45);
                sprite3.um_a_158(text, null);
                sprite3 = k_aok_a[1];
                Graphics graphics3 = GameEngine.graphics;
                String text2 = GameEngine.um_b_241(45);
                int var19 = 235 - AnimatedSprite.textWidth;
                String text3 = text2;
                Graphics g = graphics3;
                sprite3.um_a_166(g, text3, var19, 6, 20, true);
                GameEngine.graphics.setColor(16777215);
                GameEngine.graphics.fillRect(175, 25, 60, 36);
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(177, 27, 56, 32);
                numberBuffer.delete(0, numberBuffer.length());
                numberBuffer.append(playerRacer.ringCount);
                numberBuffer.append("/");
                byte var22 = 0;
                int[][] ints = eventParams[raceTrackIndex[var22]];
                var22 = 0;
                numberBuffer.append(ints[raceVariantIndex[var22]][1]);
                k_aok_a[1].um_a_70(0);
                sprite3 = k_aok_a[1];
                graphics3 = GameEngine.graphics;
                String text4 = numberBuffer.toString();
                Graphics g2 = graphics3;
                sprite3.um_a_166(g2, text4, 205, 43, 3, true);
            }

            if ((k_i_cm & 8) != 0 && selectedEventCategory != 6) {
                int var26 = 68;
                int var27 = KIfc_r.k_i_ff;
                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (playerRacer.lap > lapCount) {
                    lap = lapCount;
                }

                AnimatedSprite sprite4 = menuSprites[11];
                int var30 = lap - 1;
                Graphics graphics4 = GameEngine.graphics;
                sprite4.um_a_163(graphics4, var30, var27, 68, 0, 0, 0);
                var26 = 16777215;
                GameEngine.graphics.setColor(var26);
                k_aok_a[1].um_a_70(1);
                sprite4 = k_aok_a[1];
                String text5 = GameEngine.um_b_241(30);
                sprite4.um_a_158(text5, null);
                int var33 = AnimatedSprite.textWidth + 6;
                int var34 = AnimatedSprite.u_i_b + 4;
                int var35 = menuSprites[11].um_f_325(lap - 1);
                var30 = menuSprites[11].um_g_334(lap - 1);
                var26 = 68 - (var30 >> 1);
                sprite4 = k_aok_a[1];
                String text6 = "/" + lapCount;
                sprite4.um_a_158(text6, null);
                int var37 = AnimatedSprite.textWidth + 4;
                GameEngine.um_c_293(GameEngine.graphics, var27 - var33 - var35, var26 - (var34 >> 1), var33, var34);
                GameEngine.um_c_293(GameEngine.graphics, var27 + var35, var26 - (var34 >> 1), var37, var34);
                lap = 6326472;
                GameEngine.graphics.setColor(lap);
                int var38 = var27 - var33 - var35 + 1;
                int var39 = var26 - (var34 >> 1) + 2;
                int var40 = var33 - 4;
                int var41 = var34 - 4;
                int var42 = var40;
                var30 = var39;
                lap = var38;
                GameEngine.um_c_293(GameEngine.graphics, lap, var30, var42, var41);
                int var43 = var27 + var35 + 1;
                var39 = var26 - (var34 >> 1) + 2;
                var40 = var37 - 4;
                var42 = var34 - 4;
                var37 = var40;
                var30 = var39;
                lap = var43;
                GameEngine.um_c_293(GameEngine.graphics, lap, var30, var37, var42);
                var30 = 16777215;
                GameEngine.graphics.setColor(var30);
                k_aok_a[1].um_a_70(1);
                sprite4 = k_aok_a[1];
                Graphics graphics5 = GameEngine.graphics;
                String text7 = GameEngine.um_b_241(30);
                int var46 = var27 - var33 - var35 + 2;
                var30 = var26 - (var34 >> 1) + 2;
                int var47 = var46;
                String text8 = text7;
                Graphics g3 = graphics5;
                sprite4.um_a_166(g3, text8, var47, var30, 20, true);
                sprite4 = k_aok_a[1];
                String text9 = "/" + lapCount;
                var46 = var27 + var35 + 1;
                lap = var26 - (var34 >> 1) + 2;
                var27 = var46;
                String text10 = text9;
                Graphics graphics6 = GameEngine.graphics;
                sprite4.um_a_166(graphics6, text10, var27, lap, 20, true);
            }

            if ((k_i_cm & 524288) != 0 && selectedEventCategory != 6) {
                km_bl_497();
            }

            if ((k_i_cm & 64) != 0) {
                km_bm_498();
            }

            if ((k_i_cm & 128) != 0) {
                km_bn_499();
            }

            if ((k_i_cm & 256) != 0 && gameState == 42) {
                AnimatedSprite sprite5 = menuSprites[13];
                Graphics graphics7 = GameEngine.graphics;
                sprite5.um_a_163(graphics7, 3, 70, 130, 0, 0, 0);
                formatTime(k_i_bf, true, true, false);
                String text11;
                int var56 = (text11 = numberBuffer.toString()).indexOf(46);
                k_aok_a[1].um_a_70(1);
                sprite5 = k_aok_a[1];
                Graphics graphics8 = GameEngine.graphics;
                String text12 = text11.substring(0, var56);
                graphics7 = graphics8;
                sprite5.um_a_166(graphics7, text12, 85, 135, 20, true);
                k_aok_a[1].um_a_70(1);
                sprite5 = k_aok_a[1];
                graphics8 = GameEngine.graphics;
                String text13 = text11.substring(var56);
                Graphics g4 = graphics8;
                sprite5.um_a_166(g4, text13, 133, 135, 20, true);
            }

            if ((k_i_cm & 1024) != 0 && gameState == 42) {
                AnimatedSprite sprite6 = menuSprites[13];
                Graphics graphics9 = GameEngine.graphics;
                sprite6.um_a_163(graphics9, 3, 70, 130, 0, 0, 0);
                formatTime(k_i_bi, true, true, false);
                String text14;
                int var64 = (text14 = numberBuffer.toString()).indexOf(46);
                k_aok_a[1].um_a_70(1);
                sprite6 = k_aok_a[1];
                Graphics graphics10 = GameEngine.graphics;
                String text15 = text14.substring(0, var64 + 1);
                graphics9 = graphics10;
                sprite6.um_a_166(graphics9, text15, 85, 135, 20, true);
                k_aok_a[1].um_a_70(1);
                sprite6 = k_aok_a[1];
                graphics10 = GameEngine.graphics;
                String text16 = text14.substring(var64 + 1);
                Graphics g5 = graphics10;
                sprite6.um_a_166(g5, text16, 133, 135, 20, true);
            }

            if ((k_i_cm & 2048) != 0) {
                km_v_726(u_i_cb, timeAttackTime);
            }

            if ((k_i_cm & 4096) != 0 && gameState == 42) {
                char var69 = GameEngine.um_b_241(81).toCharArray()[0];
                formatThousands(driftScore, var69, false);
                k_aok_a[1].um_a_70(1);
                AnimatedSprite sprite7 = k_aok_a[1];
                Graphics graphics11 = GameEngine.graphics;
                String text17 = GameEngine.um_b_241(48) + numberBuffer.toString();
                int var73 = DeviceConfig.screenWidth >> 1;
                int var74 = DeviceConfig.screenHeight >> 1;
                int var75 = var73;
                String text18 = text17;
                Graphics g6 = graphics11;
                sprite7.um_a_166(g6, text18, var75, var74, 17, true);
            }

            if ((k_i_cm & 131072) != 0) {
                if (gameState == 42) {
                    if (isStopAndGoPenaltyActive) {
                        GameEngine.setTranslucentFillColor(Integer.MIN_VALUE);
                        GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                    }

                    AnimatedSprite sprite8 = menuSprites[38];
                    int stopAndGoLightFrame2 = stopAndGoLightFrame;
                    Graphics graphics12 = GameEngine.graphics;
                    sprite8.um_a_163(graphics12, stopAndGoLightFrame2, 120, 100, 0, 0, 0);
                }

                km_v_726(u_i_cb, stopAndGoTime);
            }

            if ((k_i_cm & 262144) != 0 && gameState == 42) {
                char var81 = GameEngine.um_b_241(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var81, false);
                String text19 = GameEngine.um_b_241(48) + numberBuffer.toString();
                k_aok_a[1].um_a_70(1);
                AnimatedSprite sprite9 = k_aok_a[1];
                int var84 = DeviceConfig.screenWidth >> 1;
                int var85 = DeviceConfig.screenHeight >> 1;
                int var86 = var84;
                String text20 = text19;
                Graphics graphics13 = GameEngine.graphics;
                sprite9.um_a_166(graphics13, text20, var86, var85, 17, true);
            }

            if ((k_i_cm & 8192) != 0 && gameState == 42) {
                AnimatedSprite sprite10 = menuSprites[13];
                Graphics graphics14 = GameEngine.graphics;
                sprite10.um_a_163(graphics14, 3, 70, 130, 0, 0, 0);
                formatTime(maybeEventTimerEvent9, true, true, false);
                String text21;
                int var92 = (text21 = numberBuffer.toString()).indexOf(46);
                k_aok_a[1].um_a_70(1);
                sprite10 = k_aok_a[1];
                Graphics graphics15 = GameEngine.graphics;
                String text22 = text21.substring(0, var92 + 1);
                graphics14 = graphics15;
                sprite10.um_a_166(graphics14, text22, 85, 135, 20, true);
                k_aok_a[1].um_a_70(1);
                sprite10 = k_aok_a[1];
                graphics15 = GameEngine.graphics;
                String text23 = text21.substring(var92 + 1);
                Graphics g7 = graphics15;
                sprite10.um_a_166(g7, text23, 133, 135, 20, true);
            }

            if ((k_i_cm & 65536) != 0) {
                if (k_i_fO >= 0) {
                    int var97;
                    formatTime(var97 = k_ai_ba[k_i_fO], true, true, false);
                    k_aok_a[1].um_a_70(1);
                    AnimatedSprite sprite11 = k_aok_a[1];
                    Graphics graphics16 = GameEngine.graphics;
                    String text24 = numberBuffer.toString();
                    Graphics g8 = graphics16;
                    sprite11.um_a_166(g8, text24, 145, 110, 24, true);
                    if (++k_i_fP > 50) {
                        k_i_fP = 0;
                        k_i_fO = -1;
                    }
                }

                if (k_i_fQ >= 0) {
                    int var102 = k_ai_ba[k_i_fQ + 1] - k_ai_ba[k_i_fQ];
                    if (k_ai_ba[k_i_fQ + 2] > 0) {
                        var102 = -var102;
                        k_aok_a[1].um_a_70(2);
                    } else {
                        k_aok_a[1].um_a_70(0);
                    }

                    formatTime(var102, true, true, true);
                    AnimatedSprite sprite12 = k_aok_a[1];
                    Graphics graphics17 = GameEngine.graphics;
                    String text25 = numberBuffer.toString();
                    Graphics g9 = graphics17;
                    sprite12.um_a_166(g9, text25, 145, 130, 24, true);
                    if (++k_i_fR > 50) {
                        k_i_fR = 0;
                        k_i_fQ = -1;
                    }
                }
            }

            if ((k_i_cm & 1048576) != 0) {
                int var107 = playerRacer.u_i_L;
                int var108 = playerRacer.u_i_L;
                int lastUsedItem = playerRacer.lastUsedItem;
                boolean var110 = selectedEventCategory != 6;
                if (tutorialStep == 6) {
                    var108 = 3;
                    var107 = 3;
                }

                switch (playerRacer.u_i_L) {
                    case 0:
                    case 3:
                    case 6:
                        if (playerRacer.trailingItemKind == -1 && playerRacer.itemRouletteTimer <= 0) {
                            playerRacer.u_i_L = -1;
                        }
                }

                if (var107 != -1) {
                    AnimatedSprite sprite13 = menuSprites[25];
                    int var112 = RaceHudLayout.k_i_a;
                    Graphics graphics18 = GameEngine.graphics;
                    sprite13.um_a_163(graphics18, 18, var112, 190, 0, 0, 0);
                    if (var108 == 8) {
                        var108 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                    }

                    sprite13 = menuSprites[25];
                    int var114 = RaceHudLayout.k_i_a;
                    var112 = var108;
                    Graphics graphics19 = GameEngine.graphics;
                    sprite13.um_a_163(graphics19, var112, var114, 190, 0, 0, 0);
                    if (playerRacer.itemRouletteTimer <= 0 && var110) {
                        k_aok_a[1].um_a_70(0);
                        sprite13 = k_aok_a[1];
                        Graphics graphics20 = GameEngine.graphics;
                        String text26 = GameEngine.um_b_241(var107 + 82);
                        int var118 = KIfc_r.k_i_ff;
                        String text27 = text26;
                        Graphics g10 = graphics20;
                        sprite13.um_a_166(g10, text27, var118, 74, 17, true);
                    }

                    if (playerRacer.u_z_e || k_z_U) {
                        GameEngine.setTranslucentFillColor(-1156579328);
                        GameEngine.fillRectTranslucent(
                            GameEngine.graphics,
                            RaceHudLayout.k_i_a + menuSprites[25].um_b_245(18, 0),
                            190 + menuSprites[25].um_c_282(18, 0),
                            menuSprites[25].um_f_325(18),
                            menuSprites[25].um_g_334(18)
                        );
                        return;
                    }
                } else if (lastUsedItem != -1 && playerRacer.lastUsedItemTimer > 0) {
                    var108 = lastUsedItem;
                    AnimatedSprite sprite14 = menuSprites[25];
                    int var122 = RaceHudLayout.k_i_a;
                    Graphics graphics21 = GameEngine.graphics;
                    sprite14.um_a_163(graphics21, 18, var122, 190, 0, 0, 0);
                    if ((GameEngine.k_i_fg & 1) == 1) {
                        if (var108 == 8) {
                            var108 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                        }

                        sprite14 = menuSprites[25];
                        int var124 = RaceHudLayout.k_i_a;
                        int var125 = var108;
                        Graphics graphics22 = GameEngine.graphics;
                        sprite14.um_a_163(graphics22, var125, var124, 190, 0, 0, 0);
                        if (var110) {
                            k_aok_a[1].um_a_70(0);
                            sprite14 = k_aok_a[1];
                            Graphics graphics23 = GameEngine.graphics;
                            String text28 = GameEngine.um_b_241(lastUsedItem + 82);
                            int var129 = KIfc_r.k_i_ff;
                            String text29 = text28;
                            Graphics g11 = graphics23;
                            sprite14.um_a_166(g11, text29, var129, 74, 17, true);
                        }

                        if (k_ai_aj == null) {
                            um_ar_234();
                        }

                        if (um_b_273(k_ai_aj)) {
                            GameEngine.setTranslucentFillColor(16711680);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, k_ai_aj[0] - 1, k_ai_aj[1] - 1, k_ai_aj[2] + 2, k_ai_aj[3] + 2);
                        }
                    }

                    playerRacer.lastUsedItemTimer = playerRacer.lastUsedItemTimer - frameDeltaFixed;
                }
            }
        }
    }

    static int drawSpriteFrameAndMeasure(AnimatedSprite sprite, int var1, int var2, int var3, int var4) {
        var1 = var2 + 0;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_163(graphics, var1, var3, var4, 0, 0, 0);
        sprite.um_a_210(u_ai_aY, var1, 0, 0, 0);
        int var6;
        int var7;
        return Math.abs(var6 = u_ai_aY[0]) + Math.abs(var7 = u_ai_aY[2]);
    }

    private static boolean um_n_390(int var0) {
        return 2 == k_i_cq;
    }

    private static void um_T_52(int var0) {
        switch (var0) {
            case 0:
            case 1:
                k_i_cp = 100;
                k_i_co = 800;
                break;
            case 2:
                k_i_cp = 0;
                k_i_co = 0;
        }

        k_i_cq = var0;
    }

    private static void um_U_54(int var0) {
        if (playerRacer.segmentIndex != k_i_cn) {
            k_i_cn = playerRacer.segmentIndex;
        }

        switch (k_i_cq) {
            case 1:
                k_i_co -= var0;
                k_i_cp = 100 * k_i_co / 800;
                if (k_i_co <= 0) {
                    k_i_co = 0;
                    um_T_52(2);
                    return;
                }
                break;
            case 2:
                if ((k_i_cm & 4) != 0) {
                    var0 = var0;
                    if (u_i_fs > 0) {
                        u_i_fs -= var0;
                        if (u_i_ft > 0) {
                            u_i_ft -= var0;
                            return;
                        }

                        u_z_ao = !u_z_ao;
                        u_i_ft = RaceHudLayout.k_i_f;
                    }
                }
        }
    }

    static final int um_a_75(int var0, int var1) {
        if (k_aaas_b != null) {
            short var2 = 0;
            short[][] shorts = k_aaas_b[raceTrackIndex[var2]];
            var2 = (byte)0;
            if (shorts[raceVariantIndex[var2]] != null) {
                if (var1 >= 1 && var1 <= lapCount) {
                    var0 += (var1 - 1) * segmentCount;
                    var2 = (byte)0;
                    shorts = k_aaas_b[raceTrackIndex[var2]];
                    var2 = (byte)0;
                    var1 = shorts[raceVariantIndex[var2]].length - 1;
                    int var4 = 0;
                    var1 = var1;
                    int var5 = -1;

                    while (var4 <= var1) {
                        int var6 = var4 + (var1 - var4 >> 1);
                        var2 = (byte)0;
                        shorts = k_aaas_b[raceTrackIndex[var2]];
                        var2 = (byte)0;
                        if ((var2 = shorts[raceVariantIndex[var2]][var6]) == var0) {
                            var5 = var6;
                            break;
                        }

                        if (var0 > var2) {
                            var4 = var6 + 1;
                        } else {
                            var1 = var6 - 1;
                        }
                    }

                    return var5;
                }

                return -1;
            }
        }

        return -1;
    }

    static final void recordCheckpointTime(int var0, int var1, boolean var2) {
        if (k_ai_ba != null) {
            var0 *= 3;
            if (k_ai_ba[var0] == 0) {
                k_ai_ba[var0] = var1;
                if (var2) {
                    k_ai_ba[var0 + 2] = 1;
                    k_i_fO = var0;
                    k_i_fP = 0;
                } else {
                    k_ai_ba[var0 + 2] = -1;
                }
            } else {
                if (!var2 && k_ai_ba[var0 + 2] == 1 && k_ai_ba[var0 + 1] == 0 || var2 && k_ai_ba[var0 + 2] != 1) {
                    k_ai_ba[var0 + 1] = var1;
                    if (var2) {
                        k_i_fO = var0 + 1;
                        k_i_fP = 0;
                    }

                    k_i_fQ = var0;
                    k_i_fR = 0;
                }
            }
        }
    }

    static int findMiniMapPoint(int var0, int var1) {
        if (var0 >= k_as_p[(k_i_fS - 1) * 3]) {
            return k_i_fS - 1;
        }

        if (k_as_p[var1 * 3] > var0) {
            var1 = 0;
        }

        short var2;
        do {
            if (++var1 >= k_i_fS) {
                var1 = 0;
            }
        } while ((var2 = k_as_p[var1 * 3]) <= var0);

        return var1 == 0 ? k_i_fS - 1 : var1 - 1;
    }

    private static void km_bl_497() {
        byte var0 = 55;
        if (gameState == 42 || gameState == 41 || gameState == 33) {
            if (selectedEventCategory == 6) {
                var0 = 65;
            } else {
                var0 = 55;
            }
        }

        if (k_i_cs != playerRacer.ringCount) {
            k_i_cs = k_i_cs + (playerRacer.ringCount - k_i_cs > 0 ? 1 : -1);
        }

        AnimatedSprite sprite = menuSprites[11];
        Graphics graphics = GameEngine.graphics;
        int var3 = var0 + menuSprites[29].um_g_334(21) + 4;
        Graphics g = graphics;
        sprite.um_a_163(g, 6, 10, var3, 0, 0, 0);
        int var5 = var0 + menuSprites[29].um_g_334(21) + 4;
        int var6 = k_i_cs * 66 / 10;
        int var7 = var5;
        GameEngine.um_b_268(GameEngine.graphics, 10, var7, var6, 10);
        sprite = menuSprites[11];
        graphics = GameEngine.graphics;
        var3 = var0 + menuSprites[29].um_g_334(21) + 4;
        g = graphics;
        sprite.um_a_163(g, 7, 10, var3, 0, 0, 0);
        int screenHeight2 = DeviceConfig.screenHeight;
        var7 = DeviceConfig.screenWidth;
        GameEngine.um_b_268(GameEngine.graphics, 0, 0, var7, screenHeight2);
        sprite = menuSprites[29];
        int var9 = var0;
        g = GameEngine.graphics;
        sprite.um_a_163(g, 21, 10, var9, 0, 0, 0);
        k_aok_a[1].um_a_70(0);
        sprite = k_aok_a[1];
        graphics = GameEngine.graphics;
        String text = "X " + playerRacer.ringCount;
        int var11 = 10 + menuSprites[29].um_f_325(21) + 4;
        int var12 = var0 + 6;
        var9 = var11;
        String text2 = text;
        Graphics g2 = graphics;
        sprite.um_a_166(g2, text2, var9, var12, 20, true);
    }

    static RaceEntity um_c_279(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (racers[var1].racePosition == var0) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void km_bm_498() {
        for (int var0 = 0; var0 < 3; var0++) {
            AnimatedSprite sprite = menuSprites[13];
            int var2 = var0 + 0;
            int var3 = 10 + var0 * 15;
            int var4 = var2;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, var4, 140, var3, 0, 0, 0);
            byte var6 = 0;
            int[][] ints = eventParams[raceTrackIndex[var6]];
            var6 = 0;
            formatTime(milliToFixed(ints[raceVariantIndex[var6]][var0 + 1]), true, true, false);
            k_aok_a[1].um_a_70(1);
            sprite = k_aok_a[1];
            Graphics graphics2 = GameEngine.graphics;
            String text = numberBuffer.toString();
            var3 = 10 + var0 * 15 + 2;
            String text2 = text;
            graphics = graphics2;
            sprite.um_a_166(graphics, text2, 228, var3, 24, true);
        }
    }

    private static void km_bn_499() {
        for (int var0 = 0; var0 < 3; var0++) {
            AnimatedSprite sprite = menuSprites[13];
            int var2 = var0 + 0;
            int var3 = 10 + var0 * 15;
            int var4 = var2;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, var4, 140, var3, 0, 0, 0);
            char var6 = GameEngine.um_b_241(81).toCharArray()[0];
            k_aok_a[1].um_a_70(1);
            byte var7 = 0;
            int[][] ints = eventParams[raceTrackIndex[var7]];
            byte var9 = 0;
            formatThousands(ints[raceVariantIndex[var9]][var0 + 1], var6, false);
            sprite = k_aok_a[1];
            Graphics graphics2 = GameEngine.graphics;
            String text = numberBuffer.toString();
            var3 = 10 + var0 * 15 + 2;
            String text2 = text;
            graphics = graphics2;
            sprite.um_a_166(graphics, text2, 208, var3, 24, true);
        }
    }

    private static void km_v_726(int var0, int var1) {
        if (gameState == 42) {
            AnimatedSprite sprite = k_aok_a[1];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_241(46);
            Graphics g = graphics;
            sprite.um_a_166(g, text, 153, 10, 24, true);
            formatTime(var0, true, true, false);
            k_aok_a[1].um_a_70(1);
            sprite = k_aok_a[1];
            graphics = GameEngine.graphics;
            String text2 = numberBuffer.toString();
            int var7 = DeviceConfig.screenWidth - 5 - menuSprites[62].um_f_325(k_i_dg);
            String text3 = text2;
            Graphics g2 = graphics;
            sprite.um_a_166(g2, text3, var7, 10, 24, true);
            sprite = k_aok_a[1];
            graphics = GameEngine.graphics;
            String text4 = GameEngine.um_b_241(47);
            g2 = graphics;
            sprite.um_a_166(g2, text4, 153, 25, 24, true);
            formatTime(var1, true, true, false);
            String text5 = numberBuffer.toString();
            k_aok_a[1].um_a_70(1);
            sprite = k_aok_a[1];
            graphics = GameEngine.graphics;
            int var12 = DeviceConfig.screenWidth - 5 - menuSprites[62].um_f_325(k_i_dg);
            String text6 = text5;
            Graphics g3 = graphics;
            sprite.um_a_166(g3, text6, var12, 25, 24, true);
        }
    }

    private static void um_V_56(int var0) {
        k_i_cz = -1;
        k_i_cw = 20;
        k_i_cx = -20;
        short var1 = 1000;
        switch (var0) {
            case 0:
                k_i_cz = 2;
                k_i_cy = 6;
                break;
            case 1:
                k_i_cz = 5;
                k_i_cy = 6;
                break;
            case 2:
                k_i_cz = 4;
                k_i_cy = 6;
                break;
            case 3:
                k_i_cz = 3;
                k_i_cy = 6;
                k_aoo_a = new AlphaSpriteAnimator[5];

                for (int var2 = 0; var2 < 5; var2++) {
                    UCls_c.um_b_249(24, var2 + 8, 1);
                    k_aoo_a[var2] = new AlphaSpriteAnimator(false);
                    k_aoo_a[var2].um_a_83(24, var2 + 8, 1000, 0);
                }

                k_i_cw >>= 1;
                k_i_cx >>= 1;
                break;
            case 4:
                k_i_cz = 6;
                k_i_cy = 6;
                break;
            case 5:
                k_i_cz = 13;
                k_i_cy = 6;
                var1 = 7000;
                break;
            default:
                k_i_cz = -1;
                k_i_cy = 6;
        }

        k_i_cv = roadHalfWidth;
        k_i_cu = -roadHalfWidth;
        if (k_i_cz >= 0) {
            UCls_v.um_b_249(24, k_i_cz, 3);
            (k_ob_a = new UCls_b(false)).um_a_83(24, k_i_cz, var1, -1);
        }
    }

    static void releaseTrackHazard() {
        UCls_v.um_b_246(24, k_i_cz);
        k_ob_a = null;

        for (int var0 = 0; var0 < 5; var0++) {
            UCls_c.um_c_283(24, var0 + 8);
        }

        k_aoo_a = null;
    }

    private static void convertBoostPadImages() {
        for (int var0 = 0; var0 < 3; var0++) {
            if (k_aimage_a[var0] == null) {
                return;
            }

            int var1 = k_aimage_a[var0].getWidth();
            int var2 = k_aimage_a[var0].getHeight();
            k_aai_i[var0] = new int[var1 * var2];
            getImageRgb(k_aimage_a[var0], k_aai_i[var0], 0, var1, 0, 0, var1, var2);

            for (int var3 = 0; var3 < k_aai_i[var0].length; var3++) {
                if ((k_aai_i[var0][var3] & 16777215) == 16711935) {
                    k_aai_i[var0][var3] = k_aai_i[var0][var3] & 16777215;
                }
            }

            k_aimage_a[var0] = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
    }

    private static void drawBoostPad(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        int laneWidth2 = laneWidth;
        int var4 = 1024;
        if (((var2) != 0)) {
            laneWidth2 <<= 1;
            var4 = 2048;
        }

        int var5 = slotCameraX[var1];
        int var6 = slotCameraX[var1 + 1];
        int var7 = slotCameraDepth[var1];
        int var8 = slotCameraDepth[var1 + 1];
        int var9 = maybeSlotCameraY[var1];
        var1 = maybeSlotCameraY[var1 + 1];
        int var10 = var5 - var6 << DeviceConfig.fixedPointShift >> DeviceConfig.fixedPointShift;
        int var11 = var7 - var8 << DeviceConfig.fixedPointShift >> DeviceConfig.fixedPointShift;
        var1 = var9 - var1 << DeviceConfig.fixedPointShift >> DeviceConfig.fixedPointShift;
        var6 = var5;
        var8 = var7;
        int var12 = var9;
        int var13 = var7 - (var11 * 80 >> DeviceConfig.fixedPointShift);
        var10 = var5 - (var10 * (var4 - 80) >> DeviceConfig.fixedPointShift);
        int var14 = var7 - (var11 * (var4 - 80) >> DeviceConfig.fixedPointShift);
        var9 -= var1 * (var4 - 80) >> DeviceConfig.fixedPointShift;
        var5 = var7 - (var11 * var4 >> DeviceConfig.fixedPointShift);
        var7 = laneWidth2 >> 1;
        var1 = var0 - var7 + var10;
        laneWidth2 = var0 + var7 + var10;
        var4 = var0 - var7 + var6;
        var0 = var0 + var7 + var6;
        if (var5 > 200 && var8 != 0 && var14 != 0 && var13 != 0) {
            var6 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var8;
            var8 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var14;
            var1 = screenCenterX + (var1 * var8 >> DeviceConfig.fixedPointShift);
            laneWidth2 = screenCenterX + (laneWidth2 * var8 >> DeviceConfig.fixedPointShift);
            var4 = screenCenterX + (var4 * var6 >> DeviceConfig.fixedPointShift);
            var0 = screenCenterX + (var0 * var6 >> DeviceConfig.fixedPointShift);
            var6 = CameraHorizonPresets.MODE0_VALUE - (var12 * var6 >> DeviceConfig.fixedPointShift);
            var8 = CameraHorizonPresets.MODE0_VALUE - (var9 * var8 >> DeviceConfig.fixedPointShift);
            if (((var2) != 0)) {
                um_a_211(k_aai_i[2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
                return;
            }

            var2 = k_i_et >> 4 & 1;
            var2 = Math.max(0, Math.min(var2, 1));
            um_a_211(k_aai_i[var2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
        }
    }

    private static void createHazeGradientImage(int var0, int var1, int var2) {
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        label40: {
            k_image_a = null;
            var1 = var0;
            if (raceTrackIndex[var1] != 3) {
                var1 = var0;
                if (raceTrackIndex[var1] != 5) {
                    break label40;
                }
            }

            int[] ints = new int[800];

            for (int var4 = 0; var4 < 40; var4++) {
                for (int var5 = 0; var5 < 20; var5++) {
                    int var6 = um_b_248(0, 170, GameEngine.FIXED_ONE * var5 / 20);
                    int var7 = var5 * 40 + var4;
                    ints[var7] = 16777215;
                    ints[var7] |= var6 << 24;
                }
            }

            k_image_a = Image.createRGBImage(ints, 40, 20, true);
        }

        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    private static void drawWeatherType1() {
        if (k_z_O) {
            try {
                switch (k_i_cB) {
                    case 0:
                        return;
                    case 1:
                        if (k_z_as) {
                            int var0 = k_i_fT;
                            int var1 = k_i_cT;
                            int var2 = 0;
                            int length = RainConstants.SUN_GLARE_OFFSETS.length;

                            for (int var4 = 0; var4 < length; var4++) {
                                int var5 = RainConstants.SUN_GLARE_OFFSETS[var4] + var1;
                                if (var4 > 0) {
                                    var2 += k_i_cS
                                        * (RainConstants.SUN_GLARE_OFFSETS[var4] - RainConstants.SUN_GLARE_OFFSETS[var4 - 1])
                                        / (RainConstants.SUN_GLARE_OFFSETS[1] - RainConstants.SUN_GLARE_OFFSETS[0]);
                                }

                                int var6 = var0 - var2;
                                AnimatedSprite sprite = menuSprites[58];
                                int var8 = var4 + 0;
                                int var9 = var5;
                                int var10 = var6;
                                int var11 = var8;
                                Graphics graphics = GameEngine.graphics;
                                sprite.um_a_163(graphics, var11, var10, var9, 0, 0, 0);
                            }
                        }
                    case 2:
                    case 3:
                }
            } catch (Exception e) {
                new StringBuffer().append("Draw Weather: ").append(e);
            }
        }
    }

    static int getLeftRoadEdge(int var0) {
        int var1 = -roadHalfWidth;
        if ((segmentRoadFlags[var0] & 1) != 0) {
            var1 += laneWidth;
        }

        if ((segmentRoadFlags[var0] >>> 2 & 3) != 0) {
            var1 -= shoulderWidth;
        }

        return var1;
    }

    static int getRightRoadEdge(int var0) {
        int roadHalfWidth2 = roadHalfWidth;
        if ((segmentRoadFlags[var0] >>> 1 & 1) != 0) {
            roadHalfWidth2 -= laneWidth;
        }

        if ((segmentRoadFlags[var0] >>> 4 & 3) != 0) {
            roadHalfWidth2 += shoulderWidth;
        }

        return roadHalfWidth2;
    }

    static boolean maybeMoveLaterallyWithWalls(int var0, int var1, int var2, int var3, int var4, boolean var5) {
        int var6 = 0;
        int var7 = 0;
        byte var8 = 0;
        boolean var9 = false;
        int var10 = -roadHalfWidth - shoulderWidth - cameraDistanceBehind;
        int var11 = roadHalfWidth + shoulderWidth + cameraDistanceBehind;

        while (true) {
            int var12 = var1 + var3;
            if (!var5) {
                var6 = getLeftRoadEdge(var0);
                var7 = getRightRoadEdge(var0);
                if (var12 > var7) {
                    var9 = true;
                    if (var3 > 0) {
                        var4 = var4 * (var7 - var1) / var3;
                        var3 = var7 - var1;
                    } else {
                        var3 = var7 - var1;
                        var4 = 0;
                    }
                } else if (var12 < var6) {
                    var9 = true;
                    if (var3 < 0) {
                        var4 = var4 * (var6 - var1) / var3;
                        var3 = var6 - var1;
                    } else {
                        var3 = var6 - var1;
                        var4 = 0;
                    }
                }

                if (var9) {
                    var12 = var1 + var3;
                }
            }

            if (var3 == 0 && var4 == 0) {
                resultProgress = var2;
                resultLateral = var1;
                resultSegment = var0;
                return var9;
            }

            int var13;
            if ((var13 = var2 + var4) < 0) {
                if (var8 > 0) {
                    new StringBuffer()
                        .append("Move Exception! original x: ")
                        .append(var1)
                        .append(" y: ")
                        .append(var2)
                        .append(" seg: ")
                        .append(var0)
                        .append(" dstX: ")
                        .append(var12)
                        .append(" dstY: ")
                        .append(var13)
                        .append(" isCamera: ")
                        .append(var5);
                    resultProgress = var2;
                    resultLateral = var1;
                    resultSegment = var0;
                    return var9;
                }

                var8 = -1;
                if (var4 < 0) {
                    int var14 = var3 * (var2 + 1) / var4;
                    var3 += var14;
                    var1 -= var14;
                    var4 += var2 + 1;
                    var2 = 0;
                }

                int var15 = previousSegment(var0);
                int var16;
                if ((var16 = segmentCurve[var0]) == 0) {
                    var2 += 1023;
                } else {
                    convertToSegmentFrame(var1, var2, var0, var15);
                    var1 = convertedLateral;
                    var2 = convertedProgress;
                    var0 = GameEngine.cos(var16);
                    var12 = GameEngine.cos(var16 - GameEngine.ANGLE_90);
                    var4 = GameEngine.fixedToInt((var3 = GameEngine.fixedToInt(var3 * var0 - var4 * var12)) * var12 + var4 * var0);
                }

                var0 = var15;
            } else {
                if (var8 < 0) {
                    resultProgress = var13;
                    resultLateral = var12;
                    resultSegment = var0;
                    return var9;
                }

                var8 = 1;
                int var17 = nextSegment(var0);
                int var18 = segmentCurve[var17];
                int var19 = 1024;
                int var20 = 0;
                if (var18 != 0) {
                    var6 = var10;
                    var7 = var11;
                    var20 = GameEngine.cos(var18 - GameEngine.ANGLE_90);
                    if (var18 > 0) {
                        var19 = 1024 - GameEngine.fixedToInt((-roadHalfWidth - var6) * var20);
                    } else {
                        var19 = 1024 - GameEngine.fixedToInt((var7 - roadHalfWidth) * -var20);
                    }
                }

                if (var13 < var19) {
                    resultProgress = var13;
                    resultLateral = var12;
                    resultSegment = var0;
                    return var9;
                }

                if (var18 != 0) {
                    int var21;
                    int var22 = var21 = var19;
                    if (var18 > 0) {
                        var22 = 1024 + GameEngine.fixedToInt((roadHalfWidth + var7) * var20);
                    } else {
                        var21 = 1024 + GameEngine.fixedToInt((roadHalfWidth - var6) * -var20);
                    }

                    switch (GameEngine.intersectSegments(var1, var2, var12, var13, var6, var21, var7, var22)) {
                        case -1:
                        case 1:
                            int var23 = var12 - GameEngine.intersectionX;
                            var4 = var13 - GameEngine.intersectionY;
                            var0 = GameEngine.cos(-var18);
                            var12 = -var20;
                            var4 = GameEngine.fixedToInt((var3 = GameEngine.fixedToInt(var23 * var0 - var4 * var12)) * var12 + var4 * var0);
                            var1 = GameEngine.intersectionX;
                            var2 = 0;
                            var0 = var17;
                            break;
                        case 0:
                            resultProgress = var13;
                            resultLateral = var12;
                            resultSegment = var0;
                            return var9;
                    }
                } else {
                    if (var4 > 0) {
                        var19 = (1024 - var2) * var3 / var4;
                        var1 += var19;
                        var3 -= var19;
                        var4 -= 1024 - var2;
                        var2 = 0;
                    } else {
                        var2 -= 1024;
                    }

                    var0 = var17;
                }
            }
        }
    }

    static boolean moveByHeading(int var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
        int var7 = GameEngine.fixedMultiply(GameEngine.cos(var4 - GameEngine.ANGLE_90), var3);
        var3 = GameEngine.fixedToInt(GameEngine.cos(var4 < 0 ? var4 + GameEngine.ANGLE_FULL_CIRCLE : var4) * var3);
        if (!var5 && var6 && (var1 > 1024 && var7 > 0 || var1 < -1024 && var7 < 0)) {
            var7 = 0;
        }

        return maybeMoveLaterallyWithWalls(var0, var1, var2, var7, var3, var5);
    }

    static void convertToSegmentFrame(int var0, int var1, int var2, int var3) {
        int var4 = var2;

        while (var4 != var3) {
            if ((var2 = var4 - 1) < 0) {
                var2 += segmentCount;
            }

            if (segmentCurve[var4] != 0) {
                int var5 = GameEngine.cos(segmentCurve[var4]);
                int var6 = GameEngine.tan(segmentCurve[var4]);
                int var7 = 0;
                if (var5 != 0) {
                    var7 = GameEngine.fixedDivide(var1, var5);
                }

                var0 += GameEngine.fixedToInt(-var6 * var1);
                if (segmentCurve[var4] > 0) {
                    var1 = GameEngine.fixedToInt((roadHalfWidth + var0) * var6) + 1024 + var7;
                } else {
                    var1 = GameEngine.fixedToInt((var0 - roadHalfWidth) * var6) + 1024 + var7;
                }
            } else {
                var1 += 1024;
            }

            var4 = var2;
        }

        convertedLateral = var0;
        convertedProgress = var1;
    }

    private static void um_g_339(int var0, int var1, int var2, int var3) {
        int var4 = k_i_cM >> 1;
        int var5 = k_i_cM >> 1;
        boolean var6 = false;
        int var7 = var3;
        int var8 = var5;
        int var9 = var4;
        var3 = k_i_cL;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        int var10 = 0;
        int var11 = 0;
        int[][] ints = k_aaai_c[var0];

        for (int var13 = 0; var13 <= 36; var13++) {
            int var14 = var13 % 36;
            int var15 = (GameEngine.k_i_ff >> 4) + ints[0][var14];
            int var16 = ints[1][var14];
            int var17 = ints[2][var14];
            var14 = GameEngine.fixedMultiply(var16, GameEngine.cos(var15 - GameEngine.ANGLE_90));
            var17 = var17;
            var15 = GameEngine.fixedMultiply(var16, GameEngine.cos(var15));
            int var18 = GameEngine.fixedMultiply(var17, GameEngine.cos(k_i_cN));
            var17 = k_i_cN;
            var18 = GameEngine.subtractInt(var18, GameEngine.fixedMultiply(var15, GameEngine.cos(k_i_cN - GameEngine.ANGLE_90)));
            var17 = k_i_cN;
            var17 = GameEngine.addInt(
                GameEngine.fixedMultiply(var18, GameEngine.cos(k_i_cN - GameEngine.ANGLE_90)), GameEngine.fixedMultiply(var15, GameEngine.cos(k_i_cN))
            );
            var15 = GameEngine.addInt(var3, var15);
            var14 = GameEngine.fixedDivide(GameEngine.fixedMultiply(var14, var9), var15);
            var17 = GameEngine.fixedDivide(GameEngine.fixedMultiply(var17, var8), var15);
            var14 = var1 + GameEngine.fixedToInt(var14);
            var17 = var2 - GameEngine.fixedToInt(var17);
            if (var13 > 0) {
                GameEngine.graphics.setColor(var7);
                GameEngine.graphics.drawLine(var10, var11 - 1, var14, var17 - 1);
                GameEngine.graphics.drawLine(var10, var11, var14, var17);
                GameEngine.graphics.drawLine(var10, var11 + 1, var14, var17 + 1);
                GameEngine.graphics.drawLine(var10 + 1, var11, var14 + 1, var17);
            }

            var10 = var14;
            var11 = var17;
        }
    }

    private static void um_am_229() {
        while (u_i_bf < 92 && !k_az_c[u_i_bf << 2]) {
            u_i_bf++;
            u_i_bi++;
        }

        if (u_i_bf < 92) {
            int var0 = 0;
            var0 = u_i_bf;
            k_aok_c[var0] = loadSpriteSimple(var0, false, 0, -1);
            u_i_bf++;
            u_i_be--;
        } else {
            u_i_bf = 0;
            GameEngine.closePackStream();
        }
    }

    private static void prepareRaceSprites() {
        for (int var0 = 0; var0 < 92; var0++) {
            if (k_az_c[var0 << 2]) {
                if (k_az_c[(var0 << 2) + 1]) {
                    UCls_c.um_a_112(var0, 0, null, 3, true, true);
                } else if (k_az_c[(var0 << 2) + 2]) {
                    AnimatedSprite sprite;
                    int var2 = (sprite = k_aok_c[var0]).um_a_61();

                    for (int var3 = 0; var3 < var2; var3++) {
                        UCls_c.um_a_113(var0, var3, null, true, false);
                    }
                } else {
                    AnimatedSprite sprite2;
                    int var5 = (sprite2 = k_aok_c[var0]).um_a_61();

                    for (int var6 = 0; var6 < var5; var6++) {
                        UCls_c.um_a_113(var0, var6, null, true, true);
                    }
                }
            }
        }
    }

    public static final boolean getSceneryCollisionRange(int var0, int var1) {
        int var2 = var0 & 0xFF;
        if ((var0 & 0xFF000000) != -16777216 && u_aas_f[var2] != null) {
            int var3;
            if ((var3 = (var0 & 2048)) != 0) {
                var3 = getLeftLaneBlockEdge(var1);
                k_i_cQ = -u_aas_f[var2][1] + var3;
                k_i_cR = -u_aas_f[var2][0] + var3;
            } else {
                var3 = ((getRightLaneBlockEdge(var1)));
                k_i_cQ = u_aas_f[var2][0] + var3;
                k_i_cR = u_aas_f[var2][1] + var3;
            }

            return true;
        } else {
            return false;
        }
    }

    private static void drawSceneryObjectIfVisible(int var0, int var1, int var2) {
        if (segmentRoadsideImage[(slotSegmentIndex[var1] << 1) + 1] != 6) {
            um_h_348(var0, var1, var2, var0 & 3072);
        }
    }

    public static boolean isEventObjectForCurrentVariant(int var0) {
        var0 = (var0 & 3840) >> 8;
        byte var1 = 0;
        return raceVariantIndex[var1] == var0;
    }

    public static int um_s_412(int var0) {
        var0 &= 255;
        byte var1 = 0;
        int[][] ints = eventExtraInts[raceTrackIndex[var1]];
        var1 = 0;
        int var3;
        return ((var3 = ints[raceVariantIndex[var1]][var0]) & 32768) != 0 ? playerRacer.lap : (var3 & 28672) >> 12;
    }

    private static void um_h_348(int var0, int var1, int var2, int var3) {
        int var4 = var0 & 0xFF;
        int var5 = 0;
        boolean var6 = (var3 & 2048) != 0;
        boolean var7 = (var3 & 1024) != 0;
        int var8 = slotCameraX[var1];
        int var9 = slotCameraDepth[var1];
        int var10 = maybeSlotCameraY[var1];
        int var11 = slotCameraX[var1 + 1];
        int var12 = slotCameraDepth[var1 + 1];
        int var13 = maybeSlotCameraY[var1 + 1];
        if ((var0 & 768) != 0) {
            var10 -= roadHalfWidth * 3 / 4;
            var13 -= roadHalfWidth * 5 / 4;
        }

        int var14 = u_ai_aT[var4];

        for (int var15 = 0; var15 < var14; var15++) {
            short[] shorts;
            if ((shorts = u_aaas_b[var4][var15])[0] == 0) {
                var5 = shorts[3] + (shorts[2] << 8) + (shorts[1] << 16);
            } else if (shorts[0] == 2) {
                int var17;
                if (((var17 = shorts[11]) != 2 || var1 < 11) && (var17 != 3 || var1 < 7) && (var17 != 4 || var1 >= 11)) {
                    int var18 = shorts[3] + slotCameraDepth[var1];
                    int var19 = Math.max(Math.max(shorts[2], shorts[5]), shorts[8]) - Math.min(Math.min(shorts[2], shorts[5]), shorts[8]);
                    short var20 = shorts[3];
                    short var21 = shorts[6];
                    short var22 = shorts[9];
                    int var23 = 1024 - var20;
                    int var24 = 1024 - var21;
                    int var25 = 1024 - var22;
                    int var26 = (var12 * var20 >> 10) + (var9 * var23 >> 10);
                    int var27 = (var12 * var21 >> 10) + (var9 * var24 >> 10);
                    int var28 = (var12 * var22 >> 10) + (var9 * var25 >> 10);
                    int var29;
                    if (((var29 = (short)(var26 > var27 ? var26 : var27)) > var28 ? var29 : var28) >= 10) {
                        int var30;
                        int var31;
                        if ((shorts[1] & 16384) != 0) {
                            var31 = var30 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aO[var1] : u_ai_aP[var1]);
                            var17 = var30;
                        } else {
                            var30 = var2;
                            var31 = var2;
                            var17 = var2;
                        }

                        var29 = (byte)(shorts[2]);
                        short var32 = shorts[5];
                        int var33 = shorts[8];
                        int var34 = shorts[4];
                        short var35 = shorts[7];
                        short var36 = shorts[10];
                        if (var6) {
                            var30 += -var29 + (var11 * var20 >> 10) + (var8 * var23 >> 10);
                            var31 += -var32 + (var11 * var21 >> 10) + (var8 * var24 >> 10);
                            var17 += -var33 + (var11 * var22 >> 10) + (var8 * var25 >> 10);
                        } else {
                            var30 += var29 + (var11 * var20 >> 10) + (var8 * var23 >> 10);
                            var31 += var32 + (var11 * var21 >> 10) + (var8 * var24 >> 10);
                            var17 += var33 + (var11 * var22 >> 10) + (var8 * var25 >> 10);
                        }

                        var33 = var34 + (var13 * var20 >> 10) + (var10 * var23 >> 10);
                        var34 = var35 + (var13 * var21 >> 10) + (var10 * var24 >> 10);
                        var24 = var36 + (var13 * var22 >> 10) + (var10 * var25 >> 10);
                        var23 = var36 + (var13 * var20 >> 10) + (var10 * var23 >> 10);
                        short var37 = shorts[1];
                        int var38 = var19;
                        int var39 = var18;
                        int var40 = var3;
                        short var41 = var37;
                        int var42 = var5;
                        int var43 = var23;
                        int var44 = var24;
                        int var45 = var28;
                        int var46 = var17;
                        int var47 = var34;
                        int var48 = var27;
                        int var49 = var31;
                        int var50 = var33;
                        int var51 = var26;
                        int var52 = var30;
                        if ((var51 <= 10240 || var48 <= 10240 || var45 <= 10240)
                            && (var51 > 10 || var48 > 10 || var45 > 10)
                            && ((var41 & 256) == 0 || var51 <= 7680 || var48 <= 7680 || var45 <= 7680)) {
                            if ((var41 & 4096) != 0) {
                                if ((var42 & 0xFF) == 16
                                    || (var42 & 0xFF) == 9
                                    || (var42 & 0xFF) == 29
                                    || (var42 & 0xFF) == 39
                                    || (var42 & 0xFF) == 74
                                    || (var42 & 0xFF) == 75) {
                                    if (var51 < 10) {
                                        var51 = 10;
                                    }

                                    if (var45 < 10) {
                                        int var53 = var49 - var52;
                                        int var54 = var48 - var51;
                                        int var55 = 10 - var51;
                                        var49 = var52 + ((var53 << DeviceConfig.fixedPointShift) / var54 * var55 >> DeviceConfig.fixedPointShift);
                                        var48 = 10;
                                        var45 = 10;
                                    }

                                    if (var48 >= 10) {
                                        int var56 = screenCenterX + var52 * maybeCameraPresetParam / var51;
                                        int var57 = maybeCameraPreset - var50 * maybeCameraPresetParam / var51;
                                        int var58 = screenCenterX + var49 * maybeCameraPresetParam / var48;
                                        int var59 = maybeCameraPreset - var47 * maybeCameraPresetParam / var48;
                                        int var60 = maybeCameraPreset - var44 * maybeCameraPresetParam / var45;
                                        int var61 = maybeCameraPreset - var43 * maybeCameraPresetParam / var51;
                                        boolean var62 = (var40 & 2048) != 0;
                                        boolean var63 = (var40 & 1024) != 0;
                                        if (var56 > var58) {
                                            if (!var62) {
                                                continue;
                                            }

                                            int var64 = var56;
                                            var56 = var58;
                                            var58 = var64;
                                            var64 = var57;
                                            var57 = var59;
                                            var59 = var64;
                                            var64 = var60;
                                            var60 = var61;
                                            var61 = var64;
                                        } else if (var56 < var56 && var62) {
                                            continue;
                                        }

                                        UCls_c.um_a_70(var42 >> 8 & 0xFF);
                                        if (var51 == var48 && var48 == var45) {
                                            int var65 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var39;
                                            int var66 = Math.abs(var38) * var65 / UCls_c.um_a_100(var42 & 0xFF, 0, 0, GameEngine.FIXED_ONE, true);
                                            int var67 = var42 & 0xFF;
                                            int var68;
                                            if (var63) {
                                                if (var62) {
                                                    int var69 = var58;
                                                    var68 = Math.max(var56, var69);
                                                } else {
                                                    int var70 = var58;
                                                    var68 = Math.min(var56, var70);
                                                }

                                                var68 += 1;
                                            } else {
                                                int var71 = var58;
                                                var68 = Math.min(var56, var71);
                                            }

                                            UCls_c.um_a_97(var67, 0, var66, var68, var57, var63 ? 1 : 0, true, 0, false);
                                        } else {
                                            UCls_c.um_a_92(var42 & 0xFF, 0, var56, var58, var57, var59, var60, var61, var63 ? 1 : 0, true);
                                        }

                                        UCls_c.um_b_238();
                                    }
                                }
                            } else {
                                int var72 = 0;
                                if (var51 > k_i_dI) {
                                    var72 = (var51 - k_i_dI << 8) / (10240 - k_i_dI);
                                }

                                if (var72 != 0) {
                                    if ((var41 & 512) != 0) {
                                        var42 = blendColors(getSunGlareColorFor(k_i_cS, (var52 + var49 + var46) / 3, k_i_dG), var42, var72);
                                    } else {
                                        var42 = blendColors(um_j_363(k_i_cS, (var52 + var49 + var46) / 3), var42, var72);
                                    }
                                }

                                int var73 = var42;
                                GameEngine.graphics.setColor(var73);
                                if (var51 < 10 && var48 < 10) {
                                    int var74 = var52 - var46;
                                    int var75 = var49 - var46;
                                    int var76 = var51 - var45;
                                    int var77 = var48 - var45;
                                    int var78 = var50 - var44;
                                    int var79 = var47 - var44;
                                    int var80 = 10 - var45;
                                    var52 = var46 + ((var74 << DeviceConfig.fixedPointShift) / var76 * var80 >> DeviceConfig.fixedPointShift);
                                    var49 = var46 + ((var75 << DeviceConfig.fixedPointShift) / var77 * var80 >> DeviceConfig.fixedPointShift);
                                    var50 = var44 + ((var78 << DeviceConfig.fixedPointShift) / var76 * var80 >> DeviceConfig.fixedPointShift);
                                    var47 = var44 + ((var79 << DeviceConfig.fixedPointShift) / var77 * var80 >> DeviceConfig.fixedPointShift);
                                    var51 = 10;
                                    var48 = 10;
                                } else if (var48 < 10 && var45 < 10) {
                                    int var81 = var49 - var52;
                                    int var82 = var46 - var52;
                                    int var83 = var48 - var51;
                                    int var84 = var45 - var51;
                                    int var85 = var47 - var50;
                                    int var86 = var44 - var50;
                                    int var87 = 10 - var51;
                                    var49 = var52 + ((var81 << DeviceConfig.fixedPointShift) / var83 * var87 >> DeviceConfig.fixedPointShift);
                                    var46 = var52 + ((var82 << DeviceConfig.fixedPointShift) / var84 * var87 >> DeviceConfig.fixedPointShift);
                                    var47 = var50 + ((var85 << DeviceConfig.fixedPointShift) / var83 * var87 >> DeviceConfig.fixedPointShift);
                                    var44 = var50 + ((var86 << DeviceConfig.fixedPointShift) / var84 * var87 >> DeviceConfig.fixedPointShift);
                                    var48 = 10;
                                    var45 = 10;
                                } else if (var51 < 10 && var45 < 10) {
                                    int var88 = var52 - var49;
                                    int var89 = var46 - var49;
                                    int var90 = var51 - var48;
                                    int var91 = var45 - var48;
                                    int var92 = var50 - var47;
                                    int var93 = var44 - var47;
                                    int var94 = 10 - var48;
                                    var52 = var49 + ((var88 << DeviceConfig.fixedPointShift) / var90 * var94 >> DeviceConfig.fixedPointShift);
                                    var46 = var49 + ((var89 << DeviceConfig.fixedPointShift) / var91 * var94 >> DeviceConfig.fixedPointShift);
                                    var50 = var47 + ((var92 << DeviceConfig.fixedPointShift) / var90 * var94 >> DeviceConfig.fixedPointShift);
                                    var44 = var47 + ((var93 << DeviceConfig.fixedPointShift) / var91 * var94 >> DeviceConfig.fixedPointShift);
                                    var51 = 10;
                                    var45 = 10;
                                } else {
                                    if (var51 < 10) {
                                        int var95 = var49 - var52;
                                        int var96 = var46 - var52;
                                        int var97 = var48 - var51;
                                        int var98 = var45 - var51;
                                        int var99 = var47 - var50;
                                        int var100 = var44 - var50;
                                        int var101 = 10 - var51;
                                        int var102 = var52;
                                        int var103 = var50;
                                        var52 += (var95 << DeviceConfig.fixedPointShift) / var97 * var101 >> DeviceConfig.fixedPointShift;
                                        var50 += (var99 << DeviceConfig.fixedPointShift) / var97 * var101 >> DeviceConfig.fixedPointShift;
                                        int var104 = screenCenterX + var52 * maybeCameraPresetParam / 10;
                                        int var105 = maybeCameraPreset - var50 * maybeCameraPresetParam / 10;
                                        int var106 = screenCenterX + var49 * maybeCameraPresetParam / var48;
                                        int var107 = maybeCameraPreset - var47 * maybeCameraPresetParam / var48;
                                        int var108 = screenCenterX + var46 * maybeCameraPresetParam / var45;
                                        int var109 = maybeCameraPreset - var44 * maybeCameraPresetParam / var45;
                                        um_a_88(var104, var105, var106, var107, var108, var109);
                                        var106 = var108;
                                        var107 = var109;
                                        var46 = var102 + ((var96 << DeviceConfig.fixedPointShift) / var98 * var101 >> DeviceConfig.fixedPointShift);
                                        var44 = var103 + ((var100 << DeviceConfig.fixedPointShift) / var98 * var101 >> DeviceConfig.fixedPointShift);
                                        var108 = screenCenterX + var46 * maybeCameraPresetParam / 10;
                                        var109 = maybeCameraPreset - var44 * maybeCameraPresetParam / 10;
                                        um_a_88(var104, var105, var106, var107, var108, var109);
                                        continue;
                                    }

                                    if (var48 < 10) {
                                        int var110 = var52 - var49;
                                        int var111 = var46 - var49;
                                        int var112 = var51 - var48;
                                        int var113 = var45 - var48;
                                        int var114 = var50 - var47;
                                        int var115 = var44 - var47;
                                        int var116 = 10 - var48;
                                        int var117 = var49;
                                        int var118 = var47;
                                        var49 += (var111 << DeviceConfig.fixedPointShift) / var113 * var116 >> DeviceConfig.fixedPointShift;
                                        var47 += (var115 << DeviceConfig.fixedPointShift) / var113 * var116 >> DeviceConfig.fixedPointShift;
                                        int var119 = screenCenterX + var52 * maybeCameraPresetParam / var51;
                                        int var120 = maybeCameraPreset - var50 * maybeCameraPresetParam / var51;
                                        int var121 = screenCenterX + var49 * maybeCameraPresetParam / 10;
                                        int var122 = maybeCameraPreset - var47 * maybeCameraPresetParam / 10;
                                        int var123 = screenCenterX + var46 * maybeCameraPresetParam / var45;
                                        int var124 = maybeCameraPreset - var44 * maybeCameraPresetParam / var45;
                                        um_a_88(var119, var120, var121, var122, var123, var124);
                                        var123 = var121;
                                        var124 = var122;
                                        var49 = var117 + ((var110 << DeviceConfig.fixedPointShift) / var112 * var116 >> DeviceConfig.fixedPointShift);
                                        var47 = var118 + ((var114 << DeviceConfig.fixedPointShift) / var112 * var116 >> DeviceConfig.fixedPointShift);
                                        var121 = screenCenterX + var49 * maybeCameraPresetParam / 10;
                                        var122 = maybeCameraPreset - var47 * maybeCameraPresetParam / 10;
                                        um_a_88(var119, var120, var121, var122, var123, var124);
                                        continue;
                                    }

                                    if (var45 < 10) {
                                        int var125 = var52 - var46;
                                        int var126 = var49 - var46;
                                        int var127 = var51 - var45;
                                        int var128 = var48 - var45;
                                        int var129 = var50 - var44;
                                        int var130 = var47 - var44;
                                        int var131 = 10 - var45;
                                        int var132 = var46;
                                        int var133 = var44;
                                        var46 += (var125 << DeviceConfig.fixedPointShift) / var127 * var131 >> DeviceConfig.fixedPointShift;
                                        var44 += (var129 << DeviceConfig.fixedPointShift) / var127 * var131 >> DeviceConfig.fixedPointShift;
                                        int var134 = screenCenterX + var52 * maybeCameraPresetParam / var51;
                                        int var135 = maybeCameraPreset - var50 * maybeCameraPresetParam / var51;
                                        int var136 = screenCenterX + var49 * maybeCameraPresetParam / var48;
                                        int var137 = maybeCameraPreset - var47 * maybeCameraPresetParam / var48;
                                        int var138 = screenCenterX + var46 * maybeCameraPresetParam / 10;
                                        int var139 = maybeCameraPreset - var44 * maybeCameraPresetParam / 10;
                                        um_a_88(var134, var135, var136, var137, var138, var139);
                                        var134 = var138;
                                        var135 = var139;
                                        var46 = var132 + ((var126 << DeviceConfig.fixedPointShift) / var128 * var131 >> DeviceConfig.fixedPointShift);
                                        var44 = var133 + ((var130 << DeviceConfig.fixedPointShift) / var128 * var131 >> DeviceConfig.fixedPointShift);
                                        var138 = screenCenterX + var46 * maybeCameraPresetParam / 10;
                                        var139 = maybeCameraPreset - var44 * maybeCameraPresetParam / 10;
                                        um_a_88(var134, var135, var136, var137, var138, var139);
                                        continue;
                                    }
                                }

                                int var140 = screenCenterX + var52 * maybeCameraPresetParam / var51;
                                int var141 = maybeCameraPreset - var50 * maybeCameraPresetParam / var51;
                                int var142 = screenCenterX + var49 * maybeCameraPresetParam / var48;
                                int var143 = maybeCameraPreset - var47 * maybeCameraPresetParam / var48;
                                int var144 = screenCenterX + var46 * maybeCameraPresetParam / var45;
                                int var145 = maybeCameraPreset - var44 * maybeCameraPresetParam / var45;
                                um_a_88(var140, var141, var142, var143, var144, var145);
                            }
                        }
                    }
                }
            } else if (shorts[0] == 1) {
                short var146;
                if (((var146 = shorts[8]) != 2 || var1 < 11) && (var146 != 3 || var1 < 7) && (var146 != 4 || var1 >= 11)) {
                    short var147 = shorts[3];
                    short var148 = shorts[6];
                    int var149 = 1024 - var147;
                    int var150 = 1024 - var148;
                    int var151;
                    if ((var151 = (var12 * var147 >> 10) + (var9 * var149 >> 10)) >= 10) {
                        int var152 = (var12 * var148 >> 10) + (var9 * var150 >> 10);
                        int var153;
                        int var154 = var153 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aO[var1] : u_ai_aP[var1]);
                        int var155 = shorts[2];
                        short var156 = shorts[5];
                        int var157 = shorts[4];
                        short var158 = shorts[7];
                        if (var6) {
                            var153 += -var155 + (var11 * var147 >> 10) + (var8 * var149 >> 10);
                            var154 += -var156 + (var11 * var148 >> 10) + (var8 * var150 >> 10);
                        } else {
                            var153 += var155 + (var11 * var147 >> 10) + (var8 * var149 >> 10);
                            var154 += var156 + (var11 * var148 >> 10) + (var8 * var150 >> 10);
                        }

                        int var159 = var157 + (var13 * var147 >> 10) + (var10 * var149 >> 10);
                        var157 = var158 + (var13 * var148 >> 10) + (var10 * var150 >> 10);
                        var153 = screenCenterX + var153 * maybeCameraPresetParam / var151;
                        var154 = screenCenterX + var154 * maybeCameraPresetParam / var152;
                        var159 = maybeCameraPreset - var159 * maybeCameraPresetParam / var151;
                        var157 = maybeCameraPreset - var157 * maybeCameraPresetParam / var152;
                        if (var153 != var154 || var159 != var157) {
                            if (var153 > var154) {
                                int var160 = var153;
                                var153 = var154;
                                var154 = var160;
                            }

                            if (var159 > var157) {
                                int var161 = var159;
                                var159 = var157;
                                var157 = var161;
                            }

                            int var162 = 0;
                            if (var151 > k_i_dI) {
                                var162 = (var151 - k_i_dI << 8) / (10240 - k_i_dI);
                            }

                            if (var162 != 0) {
                                var155 = k_i_dH;
                                if (k_i_cB == 1) {
                                    var155 = um_j_363(k_i_cS, (var153 + var154) / 2);
                                }

                                var5 = blendColors(var155, var5, var162);
                            }

                            int var163 = var5;
                            GameEngine.graphics.setColor(var163);
                            fillRectClipped(var153, var159, var154 - var153, var157 - var159);
                        }
                    }
                }
            } else if (shorts[0] == 3) {
                short var164;
                if (((var164 = shorts[8]) != 2 || var1 < 11) && (var164 != 3 || var1 < 7) && (var164 != 4 || var1 >= 11)) {
                    short var165 = shorts[3];
                    short var166 = shorts[6];
                    int var167 = 1024 - var165;
                    int var168 = 1024 - var166;
                    int var169 = (var12 * var165 >> 10) + (var9 * var167 >> 10);
                    int var170 = (var12 * var166 >> 10) + (var9 * var168 >> 10);
                    if (var169 >= 10 || var170 >= 10) {
                        int var171;
                        int var172 = var171 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aO[var1] : u_ai_aP[var1]);
                        short var173 = shorts[2];
                        short var174 = shorts[5];
                        int var175 = shorts[4];
                        short var176 = shorts[7];
                        int var177 = var175 + (var13 * var165 >> 10) + (var10 * var167 >> 10);
                        var175 = var176 + (var13 * var166 >> 10) + (var10 * var168 >> 10);
                        if (var6) {
                            var171 += -var173 + (var11 * var165 >> 10) + (var8 * var167 >> 10);
                            var172 += -var174 + (var11 * var166 >> 10) + (var8 * var168 >> 10);
                        } else {
                            var171 += var173 + (var11 * var165 >> 10) + (var8 * var167 >> 10);
                            var172 += var174 + (var11 * var166 >> 10) + (var8 * var168 >> 10);
                        }

                        if (var169 < 10) {
                            var171 = var172 - (var172 - var171) * (var170 - 10) / (var170 - var169);
                            var177 = var175 - (var175 - var177) * (var170 - 10) / (var170 - var169);
                            var169 = 10;
                        } else if (var170 < 10) {
                            var172 = var171 - (var171 - var172) * (var169 - 10) / (var169 - var170);
                            var175 = var177 - (var177 - var175) * (var169 - 10) / (var169 - var170);
                            var170 = 10;
                        }

                        var171 = screenCenterX + var171 * maybeCameraPresetParam / var169;
                        var172 = screenCenterX + var172 * maybeCameraPresetParam / var170;
                        var177 = maybeCameraPreset - var177 * maybeCameraPresetParam / var169;
                        var175 = maybeCameraPreset - var175 * maybeCameraPresetParam / var170;
                        if (var171 != var172 || var177 != var175) {
                            int var178 = 0;
                            if (var169 > k_i_dI) {
                                var178 = (var169 - k_i_dI << 8) / (10240 - k_i_dI);
                            }

                            if (var178 != 0) {
                                int var179 = k_i_dH;
                                if (k_i_cB == 1) {
                                    var179 = um_j_363(k_i_cS, (var171 + var172) / 2);
                                }

                                var5 = blendColors(var179, var5, var178);
                            }

                            int var180 = var5;
                            GameEngine.graphics.setColor(var180);
                            int var181 = var175;
                            int var182 = var172;
                            int var183 = var177;
                            int var184 = var171;
                            int var185;
                            int var186 = (var185 = GameEngine.um_a_159(GameEngine.graphics)) + GameEngine.um_c_291(GameEngine.graphics);
                            int var187;
                            int var188 = (var187 = GameEngine.um_b_266(GameEngine.graphics)) + GameEngine.um_d_310(GameEngine.graphics);
                            int var189;
                            int var190;
                            if (var184 < var182) {
                                if (var184 >= var186 || var182 < var185) {
                                    continue;
                                }

                                var189 = var184;
                                var190 = var182;
                                if (var184 < var185) {
                                    var183 += (var181 - var183) * (var185 - var184) / (var182 - var184);
                                    var184 = var185;
                                    var189 = var185;
                                }

                                if (var182 >= var186) {
                                    var181 -= (var181 - var183) * (var182 - var186 + 1) / (var182 - var184);
                                    var190 = var182 = var186 - 1;
                                }
                            } else if (var184 == var182) {
                                if (var183 == var181
                                    || var184 >= var186
                                    || var184 < var185
                                    || Math.max(var183, var181) < var187
                                    || Math.min(var183, var181) >= var188) {
                                    continue;
                                }

                                var190 = var184;
                                var189 = var184;
                            } else {
                                if (var182 >= var186 || var184 < var185) {
                                    continue;
                                }

                                var189 = var182;
                                var190 = var184;
                                if (var182 < var185) {
                                    var181 += (var183 - var181) * (var185 - var182) / (var184 - var182);
                                    var182 = var185;
                                    var189 = var185;
                                }

                                if (var184 >= var186) {
                                    var183 -= (var183 - var181) * (var184 - var186 + 1) / (var184 - var182);
                                    var190 = var184 = var186 - 1;
                                }
                            }

                            if (var183 < var181
                                ? var183 < var188 && var181 >= var187
                                : (
                                    var183 == var181
                                        ? var184 != var182 && var183 < var188 && var183 >= var187 && var189 < var186 && var190 >= var185
                                        : var181 < var188 && var183 >= var187
                                )) {
                                GameEngine.um_c_287(var184, var183, var182, var181);
                            }
                        }
                    }
                }
            } else {
                int var191;
                if (shorts[0] == 6 && ((var191 = shorts[9]) != 2 || var1 < 11) && (var191 != 3 || var1 < 7) && (var191 != 4 || var1 >= 11)) {
                    short var192 = shorts[3];
                    short var193 = shorts[6];
                    int var194;
                    if ((var194 = slotCameraDepth[var1] + var192) >= 10) {
                        int var195 = shorts[8] & 255;
                        int var196 = shorts[2];
                        short var197 = shorts[5];
                        short var198 = shorts[4];
                        int var199;
                        int var200;
                        if (var6) {
                            var199 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aO[var1]) - var196 + var11 * var192 / 1024 + var8 * (1024 - var192) / 1024;
                            var200 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aO[var1]) - var197 + var11 * var193 / 1024 + var8 * (1024 - var193) / 1024;
                        } else {
                            var199 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aP[var1]) + var196 + var11 * var192 / 1024 + var8 * (1024 - var192) / 1024;
                            var200 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aP[var1]) + var197 + var11 * var193 / 1024 + var8 * (1024 - var193) / 1024;
                        }

                        int var201 = maybeSlotCameraY[var1 + 1] * var192 / 1024 + maybeSlotCameraY[var1] * (1024 - var192) / 1024;
                        var191 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var194;
                        var196 = Math.abs(var194 = var200 - var199) * var191;
                        var199 = screenCenterX + (var199 * var191 >> DeviceConfig.fixedPointShift);
                        var200 = screenCenterX + (var200 * var191 >> DeviceConfig.fixedPointShift);
                        var201 = maybeCameraPreset - GameEngine.fixedToInt(var201 * var191);
                        if (shorts[10] != 0) {
                            var194 = shorts[11] & 15;
                            var0 = shorts[10];
                            int var202 = GameEngine.k_i_ff % var0;
                            if (var194 == 1 && gameState == 41 && raceStartPhase < 3) {
                                var202 = 0;
                            } else if (var194 == 1 && gameState != 41) {
                                var202 = var0 - 1;
                            } else if (var194 == 1) {
                                var0 = 4000;
                                var202 = 4000 - (startCountdownRemainingMs + countdownTimerMs);
                                var0++;
                            }

                            int var203;
                            if ((var203 = var196 / UCls_c.um_a_100(var195, 0, 0, GameEngine.FIXED_ONE, true)) > GameEngine.FIXED_ONE) {
                                var201 -= var198 * var191 / var203;
                            } else {
                                var201 -= var198 * var191 >> DeviceConfig.fixedPointShift;
                            }

                            int var204;
                            if (var7) {
                                if (var6) {
                                    int var205 = var200;
                                    var204 = Math.max(var199, var205);
                                } else {
                                    int var206 = var200;
                                    var204 = Math.min(var199, var206);
                                }
                            } else {
                                int var207 = var200;
                                var204 = Math.min(var199, var207);
                            }

                            UCls_c.um_a_93(var195, 0, var203, var204, var201, var7 ? 1 : 0, var202, var0, true, false);
                        } else {
                            var194 = 0;
                            int var208;
                            if (((var208 = shorts[11]) & 15) == 2) {
                                int var209 = var208 >> 4;
                                int var210 = k_ai_aV[racers[(var209 - 1) / 7].racerId];
                                var209 = (var209 - 1) % 7 + 1;
                                var208 = (Math.abs(var210) & GameEngine.FIXED_ONE - 1) * 999 / GameEngine.FIXED_ONE;
                                int var211;
                                int var212 = (var211 = Math.abs(var210) >> DeviceConfig.fixedPointShift) / 60;
                                var210 = var211 % 60;
                                switch (var209) {
                                    case 1:
                                        var194 = var212 / 10;
                                        break;
                                    case 2:
                                        var194 = var212 % 10;
                                        break;
                                    case 3:
                                        var194 = var210 / 10;
                                        break;
                                    case 4:
                                        var194 = var210 % 10;
                                        break;
                                    case 5:
                                        var194 = var208 / 100;
                                        break;
                                    case 6:
                                        var194 = var208 % 100 / 10;
                                        break;
                                    case 7:
                                        var194 = var208 % 10;
                                }

                                var194++;
                            }

                            int var213;
                            if ((var213 = var196 / UCls_c.um_a_100(var195, var194, 0, GameEngine.FIXED_ONE, true)) > GameEngine.FIXED_ONE) {
                                var201 -= var198 * var191 / var213;
                            } else {
                                var201 -= var198 * var191 >> DeviceConfig.fixedPointShift;
                            }

                            UCls_c.um_a_70(0);
                            int var214;
                            if (var7) {
                                if (var6) {
                                    var191 = (short)(var200);
                                    var214 = Math.max(var199, var191);
                                } else {
                                    var191 = (short)(var200);
                                    var214 = Math.min(var199, var191);
                                }
                            } else {
                                int var215 = var200;
                                var214 = Math.min(var199, var215);
                            }

                            UCls_c.um_a_97(var195, var194, var213, var214, var201, var7 ? 1 : 0, true, 0, false);
                        }
                    }
                }
            }
        }
    }

    private static void um_a_88(int var0, int var1, int var2, int var3, int var4, int var5) {
        int screenHeight2 = DeviceConfig.screenHeight;
        int screenWidth2 = DeviceConfig.screenWidth;
        int var8 = Math.min(var3, var5);
        if (Math.min(var1, var8) <= screenHeight2) {
            var8 = Math.max(var3, var5);
            if (Math.max(var1, var8) >= 0) {
                var8 = Math.min(var2, var4);
                if (Math.min(var0, var8) <= screenWidth2) {
                    var8 = Math.max(var2, var4);
                    if (Math.max(var0, var8) >= 0) {
                        if ((var2 - var0) * (var5 - var1) != (var4 - var0) * (var3 - var1)) {
                            int var9 = 0;
                            int var10 = 0;
                            if (var0 < 0) {
                                var9 = 1;
                            } else if (var0 >= screenWidth2) {
                                var10 = 1;
                            }

                            if (var2 < 0) {
                                var9 |= 2;
                            } else if (var2 >= screenWidth2) {
                                var10 |= 2;
                            }

                            if (var4 < 0) {
                                var9 |= 4;
                            } else if (var4 >= screenWidth2) {
                                var10 |= 4;
                            }

                            switch (var9) {
                                case 0:
                                case 1:
                                case 2:
                                case 4:
                                default:
                                    break;
                                case 3:
                                    var1 += (var5 - var1) * (0 - var0) / (var4 - var0);
                                    var3 += (var5 - var3) * (0 - var2) / (var4 - var2);
                                    var2 = 0;
                                    var0 = 0;
                                    break;
                                case 5:
                                    var1 += (var3 - var1) * (0 - var0) / (var2 - var0);
                                    var5 += (var3 - var5) * (0 - var4) / (var2 - var4);
                                    var4 = 0;
                                    var0 = 0;
                                    break;
                                case 6:
                                    var3 += (var1 - var3) * (0 - var2) / (var0 - var2);
                                    var5 += (var1 - var5) * (0 - var4) / (var0 - var4);
                                    var4 = 0;
                                    var2 = 0;
                                    break;
                                case 7:
                                    return;
                            }

                            switch (var10) {
                                case 0:
                                case 1:
                                case 2:
                                case 4:
                                default:
                                    break;
                                case 3:
                                    var1 += (var5 - var1) * (screenWidth2 - var0 - 1) / (var4 - var0);
                                    var3 += (var5 - var3) * (screenWidth2 - var2 - 1) / (var4 - var2);
                                    var0 = var2 = screenWidth2 - 1;
                                    break;
                                case 5:
                                    var1 += (var3 - var1) * (screenWidth2 - var0 - 1) / (var2 - var0);
                                    var5 += (var3 - var5) * (screenWidth2 - var4 - 1) / (var2 - var4);
                                    var0 = var4 = screenWidth2 - 1;
                                    break;
                                case 6:
                                    var3 += (var1 - var3) * (screenWidth2 - var2 - 1) / (var0 - var2);
                                    var5 += (var1 - var5) * (screenWidth2 - var4 - 1) / (var0 - var4);
                                    var2 = var4 = screenWidth2 - 1;
                                    break;
                                case 7:
                                    return;
                            }

                            int var11 = 0;
                            var9 = 0;
                            if (var1 < 0) {
                                var11 = 1;
                            } else if (var1 >= screenHeight2) {
                                var9 = 1;
                            }

                            if (var3 < 0) {
                                var11 |= 2;
                            } else if (var3 >= screenHeight2) {
                                var9 |= 2;
                            }

                            if (var5 < 0) {
                                var11 |= 4;
                            } else if (var5 >= screenHeight2) {
                                var9 |= 4;
                            }

                            switch (var11) {
                                case 0:
                                case 1:
                                case 2:
                                case 4:
                                default:
                                    break;
                                case 3:
                                    var0 += (var4 - var0) * (0 - var1) / (var5 - var1);
                                    var2 += (var4 - var2) * (0 - var3) / (var5 - var3);
                                    var3 = 0;
                                    var1 = 0;
                                    break;
                                case 5:
                                    var0 += (var2 - var0) * (0 - var1) / (var3 - var1);
                                    var4 += (var2 - var4) * (0 - var5) / (var3 - var5);
                                    var5 = 0;
                                    var1 = 0;
                                    break;
                                case 6:
                                    var2 += (var0 - var2) * (0 - var3) / (var1 - var3);
                                    var4 += (var0 - var4) * (0 - var5) / (var1 - var5);
                                    var5 = 0;
                                    var3 = 0;
                                    break;
                                case 7:
                                    return;
                            }

                            switch (var9) {
                                case 0:
                                case 1:
                                case 2:
                                case 4:
                                default:
                                    break;
                                case 3:
                                    var0 += (var4 - var0) * (screenHeight2 - var1 - 1) / (var5 - var1);
                                    var2 += (var4 - var2) * (screenHeight2 - var3 - 1) / (var5 - var3);
                                    var1 = var3 = screenHeight2 - 1;
                                    break;
                                case 5:
                                    var0 += (var2 - var0) * (screenHeight2 - var1 - 1) / (var3 - var1);
                                    var4 += (var2 - var4) * (screenHeight2 - var5 - 1) / (var3 - var5);
                                    var1 = var5 = screenHeight2 - 1;
                                    break;
                                case 6:
                                    var2 += (var0 - var2) * (screenHeight2 - var3 - 1) / (var1 - var3);
                                    var4 += (var0 - var4) * (screenHeight2 - var5 - 1) / (var1 - var5);
                                    var3 = var5 = screenHeight2 - 1;
                                    break;
                                case 7:
                                    return;
                            }

                            var5 = var5;
                            var4 = var4;
                            var3 = var3;
                            var2 = var2;
                            var1 = var1;
                            var0 = var0;
                            GameEngine.graphics.fillTriangle(var0, var1, var2, var3, var4, var5);
                        }
                    }
                }
            }
        }
    }

    private static int um_j_363(int var0, int var1) {
        return getSunGlareColorFor(var0, var1, k_i_dH);
    }

    private static int getSunGlareColorFor(int var0, int var1, int var2) {
        if ((var0 = var0 - var1) <= 10) {
            return -1;
        }

        if (var0 >= 10) {
            return var2;
        }

        var1 = var2 >>> 8 & 0xFF;
        int var3 = var2 >>> 4 & 0xFF;
        int var4 = var2 & 0xFF;
        int var5 = 255 - var1;
        int var6 = 255 - var3;
        int var7 = 255 - var4;
        var5 = var1 + (var0 - 10) * var5 / 190;
        var6 = var3 + (var0 - 10) * var6 / 190;
        var7 = var4 + (var0 - 10) * var7 / 190;
        if (var5 > 255) {
            var5 = 255;
        }

        if (var6 > 255) {
            var6 = 255;
        }

        if (var7 > 255) {
            var7 = 255;
        }

        return var2 & 0xFF000000 | var5 << 8 | var6 << 4 | var7;
    }

    protected final void pointerPressed(int var0, int var1) {
        if (UCls_s.u_z_a) {
            k_i_de = var1;
            k_i_df = k_i_cU - var0;
        } else {
            k_i_de = var0;
            k_i_df = var1;
        }

        InGamePromotion.km_b_419(k_i_de, k_i_df);
    }

    protected final void pointerReleased(int var0, int var1) {
        if (UCls_s.u_z_a) {
            k_i_de = var1;
            k_i_df = k_i_cU - var0;
            k_i_da = var1;
            k_i_db = k_i_cU - var0;
        } else {
            k_i_de = var0;
            k_i_df = var1;
            k_i_da = var0;
            k_i_db = var1;
        }

        k_z_P = true;
        InGamePromotion.km_a_105(k_i_da, k_i_db);
    }

    protected final void pointerDragged(int var0, int var1) {
        if (UCls_s.u_z_a) {
            k_i_de = var1;
            k_i_df = k_i_cU - var0;
        } else {
            k_i_de = var0;
            k_i_df = var1;
        }

        InGamePromotion.km_c_522(k_i_de, k_i_df);
    }

    private static boolean um_a_203(int[] ints) {
        return um_a_84(ints[0], ints[1], ints[2], ints[3]);
    }

    private static boolean um_a_84(int var0, int var1, int var2, int var3) {
        return km_a_120(k_i_cY, k_i_cZ, var0, var1, var2, var3);
    }

    private static boolean um_b_273(int[] ints) {
        return um_b_252(ints[0], ints[1], ints[2], ints[3]);
    }

    private static void km_b_457(int[] ints) {
        if (ints.length >= 4) {
            for (int var1 = 0; var1 < 4; var1++) {
                k_ai_ah[var1] = ints[var1];
            }
        }
    }

    private static boolean um_n_387() {
        return k_i_de != -1
            && k_i_df != -1
            && (k_ai_ah == null ? false : (k_ai_ah.length < 4 ? false : km_a_120(k_i_dc, k_i_dd, k_ai_ah[0], k_ai_ah[1], k_ai_ah[2], k_ai_ah[3])));
    }

    private static boolean um_b_252(int var0, int var1, int var2, int var3) {
        return km_a_120(k_i_dc, k_i_dd, var0, var1, var2, var3);
    }

    private static boolean km_a_120(int var0, int var1, int var2, int var3, int var4, int var5) {
        return var0 == -1 && var1 == -1 ? false : var0 >= var2 && var0 <= var2 + var4 && var1 >= var3 && var1 <= var3 + var5;
    }

    private static int[][] km_a_289(int[] ints) {
        int[][] ints2 = null;
        int length = ints.length;
        if (gameState == 33) {
            length = u_i_bD;
        }

        ints2 = new int[length][4];
        int[] ints3 = new int[4];
        menuSprites[3].um_a_111(k_i_ba, 0, ints3, 0);
        int var4 = menuSprites[62].um_g_334(3);
        int var5 = menuSprites[62].um_f_325(3);
        int var6 = DeviceConfig.screenWidth >> 1;
        int var7 = (DeviceConfig.screenHeight >> 1) + ints3[1];
        int var8 = var7 + 26;
        if (gameState == 33) {
            var6 = DeviceConfig.screenWidth >> 1;
            int var9 = -(var4 >> 1);
            int var10 = var9 + 4;
            var4 += 4;
            int var11 = var10 + 26;
            var8 = var11 + (DeviceConfig.screenHeight - var4 * u_i_bD >> 1);
        } else {
            var4 += 4;
        }

        for (int var12 = 0; var12 < length; var12++) {
            (ints2[var12])[0] = var6 - (var5 >> 1);
            (ints2[var12])[1] = var8 + var12 * var4;
            (ints2[var12])[2] = var5;
            (ints2[var12])[3] = var4;
        }

        if (um_o_393()) {
            ints2 = um_a_216((int[][])ints2, var5);
        }

        return (int[][])ints2;
    }

    private static int[][] km_a_111(int var0, int var1, int var2) {
        switch (gameState) {
            case 6:
                var0 = u_i_bD;
                break;
            case 15:
                var0 = u_i_bD;
                break;
            case 17:
                var0 = u_i_bD;
            case 30:
            case 34:
                break;
            default:
                if (var0 > u_i_bC) {
                    var0 = u_i_bD;
                }
        }

        int[][] ints = null;
        ints = new int[var0][4];
        int var4 = menuSprites[62].um_f_325(1);
        int var5 = menuSprites[62].um_g_334(1);
        switch (gameState) {
            case 6:
            case 15:
            case 17:
            case 30:
            case 34:
                var2 = -(var5 >> 1);
                var5 += 4;
            default:
                switch (gameState) {
                    case 6:
                        var2 += DeviceConfig.screenHeight - var5 * u_i_bD >> 1;
                        break;
                    case 15:
                        var2 += DeviceConfig.screenHeight - var5 * u_i_bD >> 1;
                        break;
                    case 17:
                        var2 += DeviceConfig.screenHeight - var5 * u_i_bD >> 1;
                        break;
                    case 30:
                    case 34:
                        var2 += DeviceConfig.screenHeight - var5 * var0 >> 1;
                        break;
                    default:
                        var2 += DeviceConfig.screenHeight - var5 * u_i_bD >> 1;
                }

                for (int var6 = 0; var6 < var0; var6++) {
                    (ints[var6])[0] = var1;
                    (ints[var6])[1] = var2 + 10;
                    (ints[var6])[2] = var4;
                    (ints[var6])[3] = var5;
                    var2 += var5;
                }

                if (um_o_393()) {
                    ints = um_a_216((int[][])ints, var4);
                }

                return (int[][])ints;
        }
    }

    private static boolean um_o_393() {
        boolean var0 = false;
        switch (gameState) {
            case 6:
            case 15:
            case 17:
            case 33:
                var0 = true;
            default:
                return var0;
        }
    }

    private static int[][] um_a_216(int[][] ints, int var1) {
        if (ints == null) {
            return null;
        }

        int var2 = menuSprites[62].um_f_325(9);
        if (!km_q_693()) {
            ints[0][0] = 0;
            ints[0][2] = 0;
        } else {
            ints[0][0] = ints[0][0] + (var1 - var2 >> 1);
            ints[0][2] = var2;
        }

        if (!km_r_699()) {
            ints[u_i_bD - 1][0] = 0;
            ints[u_i_bD - 1][2] = 0;
        } else {
            ints[u_i_bD - 1][0] = ints[u_i_bD - 1][0] + (var1 - var2 >> 1);
            ints[u_i_bD - 1][2] = var2;
        }

        return ints;
    }

    private static void um_ao_231() {
        if (k_aai_j == null) {
            k_aai_j = km_a_289(u_ai_E);
        }

        if (k_aai_j != null) {
            for (int var0 = 0; var0 < u_ai_E.length; var0++) {
                if (um_b_273(k_aai_j[var0])) {
                    if (var0 == 0) {
                        u_z_y = false;
                    }

                    if (var0 == 1) {
                        u_z_y = true;
                    }

                    u_z_z = true;
                    k_z_Z = true;
                }

                if (um_a_203(k_aai_j[var0])) {
                    u_z_z = true;
                    boolean var1 = u_z_y;
                    u_z_r = u_z_y;
                    um_a_76(4, 5);
                    um_g_335(4);
                }
            }
        }
    }

    private static boolean km_C_10() {
        return um_a_84(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
    }

    private static void um_ap_232() {
        if (menuSprites[62] != null) {
            if (k_ai_ai == null && k_ai_ai == null) {
                k_ai_ai = new int[4];
                int var0 = menuSprites[62].um_f_325(8);
                int var1 = DeviceConfig.screenWidth - var0;
                k_ai_ai[0] = var1;
                k_ai_ai[1] = 0;
                k_ai_ai[2] = var0;
                k_ai_ai[3] = var0;
            }

            if (um_b_273(k_ai_ai)) {
                k_i_dg = 7;
            } else {
                k_i_dg = 8;
            }

            if (um_a_203(k_ai_ai)) {
                k_z_Y = true;
                um_g_335(33);
            }
        }
    }

    static boolean um_a_63() {
        if (!km_E_18()) {
            return false;
        }

        int var0 = menuSprites[63].um_g_334(4);
        int var1 = DeviceConfig.screenHeight - var0 - 10;
        if (selectedEventCategory == 6) {
            var1 = DeviceConfig.screenHeight - var0 - menuSprites[62].um_g_334(3);
        }

        return um_b_252(15, var1, var0, var0);
    }

    static boolean km_b_408() {
        if (!km_E_18()) {
            return false;
        } else {
            return um_a_63()
                ? false
                : um_b_252(0, (DeviceConfig.screenHeight >> 1) - (menuSprites[63].um_g_334(0) >> 1), DeviceConfig.screenWidth >> 1, menuSprites[63].um_g_334(0))
                    && !um_c_276();
        }
    }

    static boolean um_c_276() {
        if (k_z_Y) {
            return false;
        }

        if (gameState == 42 && selectedEventCategory == 6 && tutorialStep != 7) {
            return false;
        }

        byte var0 = 55;
        int var1 = menuSprites[11].um_f_325(6);
        int var2 = (menuSprites[11].um_g_334(6) << 1) + menuSprites[29].um_g_334(21);
        if (selectedEventCategory == 6) {
            var0 = 65;
        }

        return um_b_252(0, var0, var1 << 1, var2);
    }

    static boolean um_d_297() {
        if (!k_z_Y && (playerRacer.u_i_L == 3 || selectedEventCategory == 6)) {
            if (k_ai_aj == null) {
                um_ar_234();
            }

            if (um_b_273(k_ai_aj) && ++k_i_dh > 15) {
                k_i_dh = 0;
                playerRacer.u_i_L = -1;
                return true;
            } else {
                return false;
            }
        } else {
            return false;
        }
    }

    static boolean km_e_570() {
        if (!km_E_18()) {
            return false;
        } else {
            return um_a_63()
                ? false
                : um_b_252(
                    DeviceConfig.screenWidth >> 1,
                    (DeviceConfig.screenHeight >> 1) - (menuSprites[63].um_g_334(2) >> 1),
                    DeviceConfig.screenWidth >> 1,
                    menuSprites[63].um_g_334(2)
                );
        }
    }

    static boolean km_f_587() {
        if (!km_E_18()) {
            return false;
        }

        int var0 = RaceEntity.k_ok_a.um_f_325(5);
        int var1 = RaceEntity.k_ok_a.um_g_334(5);
        int var2 = DeviceConfig.screenWidth - var0 >> 1;
        int var3 = DeviceConfig.screenHeight - var1;
        return um_b_252(var2, var3, var0, var1);
    }

    private static boolean km_E_18() {
        boolean var0 = false;
        switch (gameState) {
            case 42:
                var0 = true;
            default:
                return var0;
        }
    }

    private static void um_aq_233() {
        if ((k_aai_k = km_a_289(k_ai_R)) != null) {
            if (gameState == 33) {
                for (int var0 = 0; var0 < u_i_bD; var0++) {
                    if (um_b_273(k_aai_k[var0])) {
                        if (var0 == 0 || var0 == u_i_bD - 1) {
                            km_b_457(k_aai_k[var0]);
                        }

                        u_i_bn = var0;
                        k_z_Z = true;
                    }

                    if (um_a_203(k_aai_k[var0])) {
                        if (!um_i_354(k_ai_R.length)) {
                            if ((u_i_bn = u_i_bn + u_i_bB) == 0) {
                                um_l_373();
                            } else if (k_ai_R.length == 6) {
                                if (u_ai_W[u_i_bn] != -1) {
                                    um_g_335(u_ai_W[u_i_bn]);
                                }
                            } else if (u_ai_Y[u_i_bn] != -1) {
                                um_g_335(u_ai_Y[u_i_bn]);
                            }

                            um_a_108(0, 20, false, 0);
                            u_i_bn = u_i_bn - u_i_bB;
                        } else {
                            um_a_108(0, 20, false, 0);
                        }
                    }
                }
            } else {
                for (int var1 = 0; var1 < k_aai_k.length; var1++) {
                    if (um_b_273(k_aai_k[var1])) {
                        u_i_bn = var1;
                        k_z_Z = true;
                        u_z_z = true;
                    }

                    if (um_a_203(k_aai_k[var1])) {
                        u_z_z = true;
                        um_a_108(0, 20, false, 0);
                        if (u_i_bn == 0) {
                            um_l_373();
                        } else if (u_ai_W[u_i_bn] != -1) {
                            if (!u_z_G && selectedEventCategory != 6) {
                                um_g_335(u_ai_W[u_i_bn]);
                            } else {
                                um_g_335(u_ai_Y[u_i_bn]);
                            }
                        }
                    }
                }
            }
        }
    }

    private static void um_ar_234() {
        if (k_ai_aj == null) {
            (k_ai_aj = new int[4])[0] = RaceHudLayout.k_i_a;
            k_ai_aj[1] = 190;
            k_ai_aj[2] = menuSprites[25].um_f_325(18);
            k_ai_aj[3] = menuSprites[25].um_g_334(18);
        }
    }

    static boolean um_g_333() {
        if (k_ai_aj == null) {
            um_ar_234();
        }

        if (um_b_273(k_ai_aj)) {
            k_z_U = true;
        } else {
            k_z_U = false;
        }

        if (um_a_203(k_ai_aj)) {
            k_z_U = false;
            return true;
        } else {
            return false;
        }
    }

    private static void um_as_235() {
        if (k_aai_l == null && k_aai_l == null) {
            k_aai_l = new int[um_i_349()][4];
            int var0 = um_i_349();

            for (int var1 = 0; var1 < var0; var1++) {
                int var2 = 25 + var1 % 3 * 62;
                int var3 = 55 + var1 / 3 * 53;
                k_aai_l[var1][0] = var2;
                k_aai_l[var1][1] = var3;
                k_aai_l[var1][2] = 50;
                k_aai_l[var1][3] = 50;
            }
        }

        int driverPortraitSpriteId = getDriverPortraitSpriteId(u_i_bP);
        int var5 = menuSprites[driverPortraitSpriteId].um_f_325(0);
        driverPortraitSpriteId = menuSprites[driverPortraitSpriteId].um_g_334(0);
        int var6 = u_i_bn;

        for (int i = 0; i < um_i_349(); i++) {
            if (um_b_273(k_aai_l[i])) {
                u_i_bn = i;
                u_i_bO = u_i_bP;
                u_i_bP = u_i_bn;
                u_i_bQ = u_as_c[u_i_bn];
                if (var6 != u_i_bn) {
                    u_i_bI = 300;
                }

                u_i_bJ = -1;
                k_z_Z = true;
            }

            if ((um_a_203(k_aai_l[i]) || um_a_84(250, 160 - driverPortraitSpriteId, var5, driverPortraitSpriteId)) && u_i_bI == 0 && um_k_370(u_i_bn)) {
                u_i_bv = u_i_bP;
                k_z_V = true;
            }
        }
    }

    private static boolean um_o_396(int var0) {
        if (gameState == 31) {
            if (k_aai_n == null) {
                k_aai_n = new int[2][4];
                int var1 = menuSprites[6].um_f_325(0);
                k_aai_n[0][0] = var1 / 3 - (var1 >> 1);
                k_aai_n[0][1] = (DeviceConfig.screenHeight >> 1) - var1 / 2;
                k_aai_n[0][2] = var1 << 1;
                k_aai_n[0][3] = var1;
                k_aai_n[1][0] = DeviceConfig.screenWidth - var1 / 3 - var1 - (var1 >> 1);
                k_aai_n[1][1] = (DeviceConfig.screenHeight >> 1) - var1 / 2;
                k_aai_n[1][2] = var1 << 1;
                k_aai_n[1][3] = var1;
            }

            k_aai_m = k_aai_n;
        } else if (gameState != 18 && gameState != 16) {
            if (k_aai_o == null) {
                k_aai_o = new int[4][4];
                int var2 = menuSprites[6].um_f_325(0);
                k_aai_o[0][0] = KIfc_m.k_i_d - var2 / 2;
                k_aai_o[0][1] = KIfc_m.k_i_f - var2;
                k_aai_o[0][2] = var2 << 1;
                k_aai_o[0][3] = var2 << 1;
                k_aai_o[2][0] = k_aai_o[0][0];
                k_aai_o[2][1] = k_aai_o[0][1] + 110;
                k_aai_o[2][2] = var2 << 1;
                k_aai_o[2][3] = var2 << 1;
                k_aai_o[1][0] = KIfc_m.k_i_e - var2;
                k_aai_o[1][1] = KIfc_m.k_i_f - var2;
                k_aai_o[1][2] = var2 << 1;
                k_aai_o[1][3] = var2 << 1;
                k_aai_o[3][0] = k_aai_o[1][0];
                k_aai_o[3][1] = k_aai_o[1][1] + 110 + -13;
                k_aai_o[3][2] = var2 << 1;
                k_aai_o[3][3] = var2 << 1;
            }

            k_aai_m = k_aai_o;
        } else {
            if (k_aai_p == null) {
                k_aai_p = new int[2][4];
                int var3 = menuSprites[6].um_f_325(0);
                k_aai_p[0][0] = KIfc_m.k_i_d - (var3 >> 1);
                k_aai_p[0][1] = KIfc_m.k_i_f + 50 - var3;
                k_aai_p[0][2] = var3 << 1;
                k_aai_p[0][3] = var3 << 1;
                k_aai_p[1][0] = KIfc_m.k_i_e - var3 - (var3 >> 1);
                k_aai_p[1][1] = k_aai_p[0][1];
                k_aai_p[1][2] = k_aai_p[0][2];
                k_aai_p[1][3] = k_aai_p[0][3];
            }

            k_aai_m = k_aai_p;
        }

        if (k_ai_ak == null && k_ai_ak == null) {
            (k_ai_ak = new int[4])[0] = DeviceConfig.screenWidth - 70 >> 1;
            k_ai_ak[1] = 55;
            k_ai_ak[2] = 70;
            k_ai_ak[3] = 70;
        }

        for (int var4 = 0; var4 < k_aai_m.length; var4++) {
            if (um_b_273(k_aai_m[var4])) {
                km_b_457(k_aai_m[var4]);
                if (k_aai_m.length == 4) {
                    k_i_di = var4;
                    u_i_bn = var4 >> 1;
                }

                if (k_aai_m.length == 2) {
                    k_i_di = var4;
                }
            }

            if (um_a_203(k_aai_m[var4]) && var0 > 1) {
                switch (var4) {
                    case 0:
                        if (gameState != 31 && gameState != 18) {
                            u_as_c[u_i_bn] = (short)((u_as_c[u_i_bn] - 1 + var0) % var0);
                        } else {
                            k_z_S = true;
                            u_i_bn = (u_i_bn - 1 + u_i_bo) % u_i_bo;
                        }
                        break;
                    case 1:
                        if (gameState != 31 && gameState != 18) {
                            u_as_c[u_i_bn] = (short)((u_as_c[u_i_bn] + 1) % var0);
                        } else {
                            k_z_S = true;
                            u_i_bn = (u_i_bn + 1) % u_i_bo;
                        }
                        break;
                    case 2:
                        u_as_c[u_i_bn] = (short)((u_as_c[u_i_bn] - 1 + var0) % var0);
                        break;
                    case 3:
                        u_as_c[u_i_bn] = (short)((u_as_c[u_i_bn] + 1) % var0);
                        break;
                    case 4:
                        u_as_c[u_i_bn] = (short)((u_as_c[u_i_bn] - 1 + var0) % var0);
                        break;
                    case 5:
                        u_as_c[u_i_bn] = (short)((u_as_c[u_i_bn] + 1) % var0);
                }
            }
        }

        if (gameState == 31) {
            return false;
        }

        if (um_r_407()) {
            return true;
        }

        int var5 = 0;
        switch (gameState) {
            case 12:
            case 16:
                var5 = 1;
            default:
                if (((var5) != 0)) {
                    int var6 = k_aai_m[0][0] + k_aai_m[0][2];
                    int var7 = k_aai_m[1][0];
                    int screenHeight2 = DeviceConfig.screenHeight;
                    int var9 = var7;
                    boolean var10 = false;
                    var5 = var6;
                    if (um_a_84(var6, 0, var9 - var5, screenHeight2)) {
                        if (!um_u_419()) {
                            return true;
                        }

                        return false;
                    }
                }

                return false;
        }
    }

    private static void km_bW_484() {
        k_aai_q = new int[2][4];
        int var0 = menuSprites[62].um_f_325(4);
        int var1 = menuSprites[62].um_g_334(4) - 4;
        if (u_i_bm >= 0 && getSoftKeyLabel(u_i_bm) != null) {
            k_aai_q[0][0] = -8;
            k_aai_q[0][1] = DeviceConfig.screenHeight - var1;
            k_aai_q[0][2] = var0;
            k_aai_q[0][3] = var1;
        }

        if (km_j_635() && getSoftKeyLabel(3) != null) {
            k_aai_q[0][0] = -8;
            k_aai_q[0][1] = DeviceConfig.screenHeight - var1;
            k_aai_q[0][2] = var0;
            k_aai_q[0][3] = var1;
        }

        if (u_i_bl >= 0 && getSoftKeyLabel(u_i_bl) != null) {
            k_aai_q[1][0] = DeviceConfig.screenWidth - var0 + 4;
            k_aai_q[1][1] = DeviceConfig.screenHeight - var1;
            k_aai_q[1][2] = var0;
            k_aai_q[1][3] = var1;
        }
    }

    private static boolean um_r_407() {
        if (!km_I_34()) {
            return false;
        }

        km_bW_484();
        if (um_b_273(k_aai_q[0])) {
            k_i_dj = 4;
        } else {
            k_i_dj = 5;
        }

        return um_a_203(k_aai_q[0]);
    }

    private static boolean km_G_26() {
        boolean var0 = false;
        switch (gameState) {
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 30:
            case 31:
            case 32:
            case 34:
            case 35:
                var0 = true;
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 33:
            default:
                return var0;
        }
    }

    private static boolean km_I_34() {
        boolean var0 = false;
        if (km_j_635()) {
            var0 = true;
        }

        return var0;
    }

    private static boolean um_u_419() {
        if (!km_G_26()) {
            return false;
        }

        km_bW_484();
        if (um_b_273(k_aai_q[1])) {
            k_i_dk = 4;
        } else {
            k_i_dk = 5;
        }

        return um_a_203(k_aai_q[1]);
    }

    private static boolean isGroundHillFalling(int var0) {
        return (var0 & 128) != 0;
    }

    RacingGame(Object obj, Object obj2) {
        super(obj, obj2);
        u_oh_a = this;
        gameState = 1;
        previousGameState = -1;
        u_i_aZ = -1;
        u_z_m = false;
        u_z_n = true;
        u_i_ba = 0;
        u_i_bb = 0;
        u_ai_t = new int[32];
        stateStackDepth = 0;
        um_g_335(1);
    }

    final void um_f_323() {
        try {
            u_graphics_a = GameEngine.graphics;
            GameEngine.graphics = u_graphics_c;
            if (u_z_n) {
                if (gameState != 42) {
                    GameEngine.um_h_341();
                }

                u_z_n = false;
                u_i_ba = 0;
                u_i_bb = 0;
                um_f_326(0);
            }

            um_f_326(1);
            int screenHeight2 = DeviceConfig.screenHeight;
            int screenWidth2 = DeviceConfig.screenWidth;
            GameEngine.um_b_268(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
            um_f_326(2);
            if (u_z_m) {
                um_f_326(3);
                u_z_m = false;
                u_z_n = true;
                previousGameState = gameState;
                gameState = u_i_aZ;
                u_i_aZ = -1;
            }

            Graphics graphics = GameEngine.graphics;
            if (u_i_bm >= 0) {
                String text;
                if (km_I_34() && (text = getSoftKeyLabel(u_i_bm)) != null) {
                    um_r_407();
                    AnimatedSprite sprite = menuSprites[62];
                    int var5 = k_aai_q[0][0];
                    int var6 = k_aai_q[0][1];
                    int var7 = var5;
                    int var8 = k_i_dj;
                    Graphics g = graphics;
                    sprite.um_a_163(g, var8, var7, var6, 0, 0, 0);
                    k_aok_a[1].um_a_70(1);
                    sprite = k_aok_a[1];
                    var5 = k_aai_q[0][0] + k_aai_q[0][2] >> 1;
                    var7 = DeviceConfig.screenHeight - k_aai_q[0][3] / 2;
                    var8 = var5;
                    String text2 = text;
                    Graphics g2 = graphics;
                    sprite.um_a_166(g2, text2, var8, var7, 3, true);
                }

                if (u_i_bm == 4 && !isRaceFinished) {
                    AnimatedSprite sprite2 = menuSprites[62];
                    int var13 = k_ai_ai[0];
                    int var14 = k_ai_ai[1];
                    int var15 = var13;
                    int var16 = k_i_dg;
                    Graphics g3 = graphics;
                    sprite2.um_a_163(g3, var16, var15, var14, 0, 0, 0);
                }
            }

            String text3;
            if (u_i_bl >= 0 && km_G_26() && (text3 = getSoftKeyLabel(u_i_bl)) != null) {
                um_u_419();
                AnimatedSprite sprite3 = menuSprites[62];
                int var20 = k_aai_q[1][0];
                int var21 = k_aai_q[1][1];
                int var22 = var20;
                int var23 = k_i_dk;
                Graphics g4 = graphics;
                sprite3.um_a_163(g4, var23, var22, var21, 0, 0, 0);
                k_aok_a[1].um_a_70(1);
                sprite3 = k_aok_a[1];
                var20 = DeviceConfig.screenWidth - (DeviceConfig.screenWidth - k_aai_q[1][0] >> 1);
                var22 = DeviceConfig.screenHeight - k_aai_q[1][3] / 2;
                var23 = var20;
                String text4 = text3;
                Graphics g5 = graphics;
                sprite3.um_a_166(g5, text4, var23, var22, 3, true);
            }

            if (km_j_635()) {
                Graphics g6 = graphics;
                String text5;
                if ((text5 = getSoftKeyLabel(3)) != null) {
                    um_r_407();
                    AnimatedSprite sprite4 = menuSprites[62];
                    int var30 = k_aai_q[0][0];
                    int var31 = k_aai_q[0][1];
                    int var32 = var30;
                    int var33 = k_i_dj;
                    Graphics g7 = g6;
                    sprite4.um_a_163(g7, var33, var32, var31, 0, 0, 0);
                    k_aok_a[1].um_a_70(1);
                    sprite4 = k_aok_a[1];
                    var30 = k_aai_q[0][0] + k_aai_q[0][2] >> 1;
                    var33 = DeviceConfig.screenHeight - k_aai_q[0][3] / 2;
                    int var35 = var30;
                    String text6 = text5;
                    Graphics g8 = g6;
                    sprite4.um_a_166(g8, text6, var35, var33, 3, true);
                }
            }

            u_i_ba++;
            u_i_bb = u_i_bb + GameEngine.k_i_fe;
            if (k_z_A) {
                SoundManager.update();
            } else if (k_oab_a != null) {
                k_oab_a.updateWithoutThread();
            }

            k_i_dc = k_i_de;
            k_i_dd = k_i_df;
            if (k_z_P) {
                k_i_de = -1;
                k_i_df = -1;
                k_z_P = false;
            }

            k_i_cY = k_i_da;
            k_i_cZ = k_i_db;
            k_i_da = -1;
            k_i_db = -1;
            UCls_s.um_a_168(u_graphics_a, UCls_s.u_image_a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    static {
        int[] ints = new int[]{47, 48, 49};
        String[] strings = new String[]{"LEVEL 1", "LEVEL 2", "LEVEL 3"};
        int var2 = GameEngine.ANGLE_FULL_CIRCLE;
        ints = new int[]{65280, 16711680, 16711680, 16711680};
        ints = new int[]{milliToFixed(400), milliToFixed(300), milliToFixed(200)};
        ints = new int[]{16711680, 65280, 16776960};
    }
}
