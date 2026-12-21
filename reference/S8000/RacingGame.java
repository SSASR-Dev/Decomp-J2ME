import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class RacingGame extends GameEngine implements RainConstants, KIfc_r {
    private static boolean hasSoundQuestion = false;
    private static int previousGameState;
    static int gameState;
    private static int u_i_ba;
    private static boolean u_z_m;
    private static boolean u_z_n;
    private static int u_i_bb;
    private static int u_i_bc;
    private static boolean u_z_o;
    private static Graphics u_graphics_b = UCls_t.u_graphics_a;
    private static Graphics u_graphics_c;
    private static boolean u_z_p = false;
    private static int u_i_bd = -1;
    private static int[] u_ai_t;
    static int stateStackDepth;
    private static int k_i_i;
    private static int k_i_j;
    private static int k_i_k;
    private static int k_i_l;
    private static int k_i_m;
    private static int k_i_n;
    private static int k_i_o;
    private static int k_i_p;
    private static boolean k_z_f;
    private static int k_i_q = -1;
    private static int k_i_r = -1;
    private static String[] k_astr_a;
    private static short[] k_as_a;
    private static int k_i_s;
    private static int k_i_t;
    static short[] k_as_b;
    private static int k_i_u;
    private static int k_i_v;
    private static int k_i_w;
    private static int[] k_ai_d;
    private static int[] k_ai_e;
    private static int[] k_ai_f;
    private static int k_i_x;
    private static boolean k_z_g;
    private static boolean k_z_h = false;
    static int k_i_y = -1;
    private static boolean k_z_i = false;
    static int engineClassPercent;
    private static long u_j_a;
    private static long u_j_b;
    private static int u_i_bu;
    private static boolean u_z_u;
    private static boolean u_z_v = false;
    private static final int u_i_bv;
    private static int[] u_ai_x = new int[u_i_bv = DeviceConfig.screenWidth];
    private static int u_i_bw;
    private static int u_i_bx;
    private static int u_i_by;
    private static boolean u_z_w;
    private static int u_i_bz = milliToFixed(500);
    private static String u_str_b;
    private static String u_str_c;
    private static int u_i_bA;
    private static int u_i_bB = DeviceConfig.screenHeight - 28 * DeviceConfig.screenHeight / 320;
    private static int[] u_ai_y;
    private static int[] u_ai_z;
    private static int[][] u_aai_c;
    private static int[][] u_aai_d;
    private static boolean u_z_x;
    private static boolean u_z_y;
    private static boolean u_z_z = false;
    private static String u_str_d;
    private static String u_str_e;
    private static boolean u_z_A;
    private static int[] u_ai_A = new int[]{150, 35, 33, 34, 82, 41};
    private static int[] u_ai_B = new int[]{17, 46, 30, 31, 32, 7};
    private static int[] u_ai_C = new int[]{158, 160, 159, 162, 163, 164};
    private static int u_i_bC;
    private static int u_i_bD;
    private static boolean u_z_B;
    private static int u_i_bE;
    private static int u_i_bF;
    private static int u_i_bG;
    private static boolean u_z_C = true;
    private static boolean u_z_D = false;
    private static boolean u_z_E = false;
    private static String u_str_f = null;
    private static boolean u_z_F = false;
    private static int[] u_ai_D = new int[]{7, 6};
    private static int[] u_ai_E = new int[]{16, 17};
    private static int[][] u_aai_e = new int[][]{{60, 61, 62, 63, 65, 66}};
    private static String u_str_g;
    private static String[] u_astr_b;
    private static String u_str_h;
    private static int u_i_bH;
    private static int u_i_bI;
    private static int[] u_ai_F = new int[]{93, 94, 102, 98, 97, 96};
    private static byte u_b_b;
    private static int[] u_ai_G = new int[]{194, 195, 196, 198};
    private static int[] u_ai_H = new int[]{14, 14, 14, 14};
    private static int[] u_ai_I = new int[]{170, 171, 172, 173};
    private static int[] u_ai_J = new int[]{197, 30, 193, 192, 157};
    private static int[] u_ai_K = new int[]{18, 18, 14, 15, 45};
    private static int[] u_ai_L = new int[]{166, 165, 167, 168, 169};
    private static int[] u_ai_M = new int[]{14, 14, 14};
    private static int[] u_ai_N = new int[]{68, 69, 70};
    private static int[] u_ai_O = new int[]{200, 201, 202, 203};
    private static int[] u_ai_P = new int[6];
    private static int[] u_ai_Q = new int[6];
    private static int[] u_ai_R = new int[]{8, 6, 4, 3, 2, 1};
    private static boolean u_z_G = false;
    private static int u_i_bJ;
    private static boolean u_z_H = false;
    private static int u_i_bK;
    private static int[][] u_aai_f = new int[][]{{71, 72, 73, 74}};
    private static int[][] u_aai_g = new int[][]{{0, 1, 2}, {1, 2, 3}, {2, 3, 4}, {3, 4, 5}};
    private static int u_i_bL = 0;
    private static int u_i_bM = 0;
    private static int u_i_bN;
    private static int u_i_bO;
    private static int u_i_bP;
    private static int[] u_ai_S = new int[]{12, 148, 16};
    private static int[] u_ai_T = new int[]{59, 60};
    private static int u_i_bQ;
    private static int u_i_bR;
    private static String u_str_i;
    private static int[] u_ai_U = new int[]{1, 5, 2, 3, 6, 8};
    private static int[] u_ai_V = new int[]{-1, 9, 34, 35, 8, 7};
    private static int[] u_ai_W = new int[]{1, 2, 3, 6, 8};
    private static int[] u_ai_X = new int[]{-1, 34, 35, 8, 7};
    private static int u_i_bS = 0;
    private static int u_i_bT;
    private static int[] u_ai_Y = new int[]{59, 60};
    private static int[] u_ai_Z = new int[]{92, 66, 22};
    private static int[] u_ai_aa = new int[]{66, 22};
    private static int u_i_bU;
    private static boolean u_z_I;
    private static String u_str_j;
    private static String u_str_k;
    private static int u_i_bV;
    private static boolean u_z_J = false;
    private static int u_i_bW = milliToFixed(1000);
    private static int u_i_bX;
    private static int u_i_bY;
    private static int u_i_bZ;
    private static int[] u_ai_ab = new int[6];
    private static int u_i_ca;
    private static int u_i_cb;
    private static int u_i_cc;
    private static int u_i_cd;
    private static int u_i_ce;
    private static boolean u_z_K = false;
    private static int[] u_ai_ac = new int[6];
    private static int[] u_ai_ad = new int[6];
    private static boolean u_z_L;
    static int[] dynamicRoadObjects;
    private static boolean u_z_M;
    private static int u_i_cf = 120 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int[][] u_aai_h;
    private static int[][] u_aai_i;
    private static int u_i_cg;
    static int[] u_ai_d;
    static boolean u_z_a;
    private static int[][] u_aai_j;
    private static int[][][] u_aaai_c;
    private static int[] u_ai_ae = new int[]{36, 37, 38};
    private static SimpleAudioPlayer u_oac_a;
    private static boolean u_z_N = true;
    private static boolean u_z_O = false;
    private static short[][] u_aas_a;
    private static short[] u_as_d;
    private static short[] u_as_e;
    private static byte[][][] u_aaab_a;
    private static short[] u_as_f;
    private static short[][] u_aas_b;
    private static short[] u_as_g;
    private static byte[][] u_aab_a;
    private static byte[] u_ab_g;
    private static byte[] u_ab_h;
    private static byte[][] u_aab_b;
    private static byte[][] u_aab_c;
    private static byte[][] u_aab_d;
    private static byte[][] u_aab_e;
    private static int[][][] u_aaai_d;
    private static short[] u_as_h;
    private static short[][] u_aas_c;
    private static short[][] u_aas_d;
    private static short[] u_as_i;
    private static int[] u_ai_af;
    private static int u_i_ch;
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
    private static int CAMERA_LAG_MIN = GameEngine.fixedToInt(450 * -(GameEngine.FIXED_HALF >> 2));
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
    private static int u_i_ct = 0 + screenHeight / 2;
    private static int u_i_cu;
    private static int u_i_cv;
    private static int u_i_cw;
    private static int u_i_cx;
    private static int u_i_cy;
    private static int[] u_ai_ag;
    private static int u_i_cz = milliToFixed(8000);
    private static SoundManager u_ox_a;
    private static boolean u_z_P;
    private static boolean u_z_Q;
    private static int u_i_cA;
    static int u_i_D = 0;
    private static int u_i_cB;
    private static int u_i_cC;
    private static int[] u_ai_ah;
    private static int u_i_cD;
    private static int u_i_cE;
    private static int u_i_cF;
    private static int[] u_ai_ai;
    private static int u_i_cG;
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
    static SpriteAnimator movingHazardAnimator;
    static AlphaSpriteAnimator[] u_aop_a;
    static int u_i_S;
    static int u_i_T;
    private static int u_i_dL;
    private static int u_i_dM;
    static int u_i_U;
    static int u_i_V;
    private static int[][] u_aai_k;
    private static Image[] u_aimage_a;
    private static Image u_image_a;
    private static int[] u_ai_ax = new int[]{6, 6, 8, 3, 8, 2, 8, 1, 6, 6, 3, 9, 6, 4, 7, 3, 6, 4};
    private static int u_i_dN;
    private static int u_i_dO;
    private static boolean u_z_aa;
    static final int u_i_W;
    static final int u_i_X = (u_i_W = milliToFixed(400)) >> 1;
    static int u_i_Y;
    private static byte[] u_ab_o;
    private static short[] u_as_l;
    private static byte[] u_ab_p;
    private static int[] u_ai_ay;
    private static int[] u_ai_az;
    private static int u_i_dP;
    private static int u_i_dQ;
    private static int u_i_dR;
    private static int u_i_dS;
    private static int[] u_ai_aA;
    private static int[] u_ai_aB;
    private static boolean u_z_ab;
    private static int[] u_ai_aC;
    private static int u_i_dT;
    private static int u_i_dU;
    static int resultLateral;
    static int resultProgress;
    static int resultSegment;
    static int convertedLateral;
    static int convertedProgress;
    private static int u_i_dV = 127 << DeviceConfig.fixedPointShift;
    private static int u_i_dW = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    private static int u_i_dX = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    private static int u_i_dY = 67 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int u_i_dZ = u_i_dX / 2;
    private static int[][][] u_aaai_e;
    private static int u_i_ea;
    public static int u_i_ae;
    public static int u_i_af;
    private static int u_i_eb;
    private static int u_i_ec;
    private static boolean u_z_ac;
    private static int u_i_ed;
    static int u_i_ag = DeviceConfig.screenHeight;
    static int u_i_ah = DeviceConfig.screenWidth;
    private static int u_i_ee = -1;
    private static int u_i_ef = -1;
    private static int u_i_eg = -1;
    private static int u_i_eh = -1;
    private static int u_i_ei = -1;
    private static int u_i_ej = -1;
    private static int u_i_ek = -1;
    private static int u_i_el = -1;
    private static int u_i_em = -1;
    private static int u_i_en = -1;
    private static boolean u_z_ad = false;
    private static int[] u_ai_aD = new int[4];
    private static boolean u_z_ae = false;
    private static boolean u_z_af = false;
    private static boolean u_z_ag = false;
    private static boolean u_z_ah = false;
    private static int[][] u_aai_l;
    private static int[] u_ai_aE;
    private static int u_i_eo = 8;
    private static int u_i_ep = 0;
    private static int[][] u_aai_m;
    private static int[] u_ai_aF = null;
    private static boolean u_z_ai = false;
    private static int[][] u_aai_n;
    private static boolean u_z_aj = false;
    private static int[][] u_aai_o;
    private static int u_i_eq = -1;
    private static int[][] u_aai_p;
    private static int[][] u_aai_q;
    private static int[][] u_aai_r;
    private static int[] u_ai_aG;
    private static int[][] u_aai_s;
    private static int u_i_er = 5;
    private static int u_i_es = 5;
    private static int u_i_et = DeviceConfig.screenWidth / 10;
    private static int u_i_eu = 0;
    private static boolean u_z_ak = false;
    private static boolean u_z_al = false;
    static boolean u_z_e;
    private static String u_str_l;
    private static Image[] u_aimage_b;
    private static AnimatedSprite[] u_aol_c;
    static AnimatedSprite[] menuSprites;
    static AnimatedSprite[] u_aol_b;
    private static boolean u_z_am;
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
    private static int[] k_ai_aA;
    private static int[] k_ai_aB;
    private static int[] k_ai_aC;
    private static int[] k_ai_aD;
    private static short[] k_as_l;
    private static RaceEntity[][] k_aaos_a;
    private static int k_i_dQ;
    private static int[] k_ai_aE;
    private static int[] k_ai_aF;
    private static int[] k_ai_aG;
    private static int[] k_ai_aH;
    private static int[] k_ai_aI;
    private static int[] k_ai_aJ;
    private static int k_i_dR;
    private static int[] k_ai_aK;
    private static short[][][] k_aaas_a;
    private static short[][] k_aas_f;
    private static int k_i_dS;
    private static int[] k_ai_aL;
    private static int[][] k_aai_E;
    private static byte[] k_ab_j;
    private static int k_i_dT;
    private static int[] k_ai_aM;
    private static int[] k_ai_aN;
    private static int[] k_ai_aO;
    static byte[] k_ab_k;
    static int k_i_dU;
    private static int k_i_dV;
    private static byte[] k_ab_l;
    private static short[] k_as_m;
    static short[] k_as_n;
    static byte[] k_ab_m;
    static byte[] k_ab_n;
    static int[] k_ai_aP;
    private static byte[] k_ab_o;
    private static byte[] k_ab_p;
    static int[] k_ai_aQ;
    static byte[] segmentRoadsideImage;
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
    private static int u_i_eX;
    private static int u_i_eY;
    private static int u_i_eZ;
    private static int u_i_fa;
    private static int u_i_fb;
    private static int[] u_ai_bc;
    private static int u_i_fc;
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
    static int raceFrameCount;
    private static boolean[] u_az_a;
    private static int[] u_ai_be;
    private static boolean[] u_az_b;
    private static boolean[] u_az_c;
    static int[] u_ai_r;
    static AnimatedSprite u_ol_a;
    static int[] u_ai_s;
    static int u_i_aD;
    private static int u_i_fg;
    private static int u_i_fh;
    private static long u_j_d;
    static int u_i_aE;
    static int driftCameraYaw;
    private static int u_i_fi;
    static int u_i_aG;
    private static int u_i_fj;
    private static int u_i_fk;
    private static int u_i_fl;
    private static int u_i_fm;
    private static int u_i_fn;
    private static int u_i_fo;
    private static int u_i_fp;
    private static int u_i_fq;
    private static int u_i_fr;
    private static int u_i_fs;
    private static int u_i_ft;
    private static int u_i_fu;
    private static int u_i_fv;
    private static int u_i_fw;
    static boolean isRaceFinished;
    private static boolean u_z_ao;
    private static int[] u_ai_bf;
    private static int[] u_ai_bg;
    private static int u_i_fx;
    private static boolean u_z_ap;
    private static int u_i_fy;
    private static int u_i_fz;
    private static boolean u_z_aq;
    private static int u_i_fA;
    private static int u_i_fB;
    private static int u_i_fC;
    private static int u_i_fD;
    private static int u_i_fE;
    static int weatherIntensity;
    private static int u_i_fF;
    private static short[] u_as_q;
    private static int u_i_fG;
    private static boolean u_z_ar = false;
    private static boolean u_z_as = true;
    private static byte[] u_ab_u;
    private static int u_i_fH;
    private static int u_i_fI;
    private static int[] u_ai_bh = null;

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

    private static void um_e_320(int var0) {
        u_i_ba = var0;
        u_z_m = true;
    }

    private static void um_f_331(int var0) throws Exception {
        switch (gameState) {
            case -1:
                if (var0 == 1) {
                    GameEngine.loopState = -1;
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
                int var1 = var0;
                if (var0 == 0) {
                    byte[] bytes;
                    if ((bytes = GameEngine.loadRms("Sonic_Racing")) == null) {
                        um_T_51();
                        saveGameData();
                        boolean var3 = false;
                    } else if (bytes[0] != SaveRecordLayout.RECORD_SIZE) {
                        um_T_51();
                        saveGameData();
                        boolean var4 = false;
                    } else {
                        k_i_x = bytes[1];
                        unlockedDriverFlags = readIntLE(bytes, 2);
                        unlockedTrackFlags = readIntLE(bytes, 6);
                        unlockedClassFlags = readIntLE(bytes, 10);
                        k_i_cj = bytes[14];
                        k_i_ck = bytes[15];
                        completedCupFlags = readIntLE(bytes, 16);
                        u_z_as = bytes[17] > 0;
                        unlockedCupFlags = readIntLE(bytes, 19);

                        for (int var5 = 0; var5 < 6; var5++) {
                            unusedSavedInts[var5] = readIntLE(bytes, 23 + (var5 << 2));
                        }

                        for (int var6 = 0; var6 < cupMedalFlags.length; var6++) {
                            cupMedalFlags[var6] = readIntLE(bytes, 47 + (var6 << 2));
                        }

                        newCupFlags = readIntLE(bytes, SaveRecordLayout.NEW_CUP_FLAGS_OFFSET);
                        isVibrationEnabled = bytes[SaveRecordLayout.VIBRATION_FLAG_OFFSET] == 1;
                        boolean var7 = true;
                    }

                    numberBuffer = new StringBuffer();
                    u_az_a = new boolean[65];
                    u_ai_be = new int[65];
                    u_az_c = new boolean[368];
                    u_az_b = new boolean[24];
                    GameEngine.um_a_150("/1", 0, 1);
                    String text = "UTF-8";
                    GameEngine.u_str_a = "UTF-8";
                    u_aimage_b = new Image[22];
                    u_aol_c = new AnimatedSprite[6];
                    menuSprites = new AnimatedSprite[65];
                    u_aol_b = new AnimatedSprite[92];
                    initSoundSystem();
                    boolean var9 = false;
                    k_z_g = false;
                    boolean var10 = false;
                    k_z_M = false;
                    k_z_N = false;
                    k_z_M = false;
                    k_z_N = false;
                    u_z_e = false;
                    u_z_am = false;
                    u_i_fn = 0;
                    u_i_fo = 0;
                    u_i_fp = 0;
                    u_i_fq = 0;
                    u_i_fr = DeviceConfig.screenWidth;
                    u_i_fs = DeviceConfig.screenHeight;
                    u_i_fu = 0;
                    u_i_fv = 0;
                    u_i_ft = 0 + u_i_fs;
                    u_aai_i = new int[10][2];
                    u_i_cg = 0;
                    UCls_c.um_a_188(false);
                    UCls_c.um_a_63();
                    KCls_v.km_a_260(true);
                    KCls_v.km_b_407();
                    k_as_b = new short[48];
                }

                if (var1 == 1) {
                    u_str_l = "/EN";
                    um_g_340(2);
                }
                break;
            case 2:
                int var11 = var0;
                if (var0 == 0) {
                    GameEngine.um_a_144("/9");
                    menuSprites[0] = loadSpriteImpl(0, 1, 255, true, true);
                    GameEngine.closePackStream();
                    readSoundQuestionProperty();
                    u_z_am = true;
                    u_z_x = false;
                    um_c_285(-1, -1);
                }

                if (var11 == 1) {
                    if (u_i_bc > 12000 && u_z_x) {
                        if (!hasSoundQuestion) {
                            u_z_y = true;
                            boolean var12 = true;
                            k_z_g = true;
                            um_a_78(4, 5);
                            um_g_340(4);
                        } else {
                            um_g_340(3);
                        }
                    }

                    if (!u_z_am && !u_z_x) {
                        if (menuSprites[3] == null || menuSprites[4] == null || menuSprites[6] == null) {
                            GameEngine.um_a_144("/9");
                            menuSprites[3] = loadSpriteImpl(3, 1, 255, false, false);
                            menuSprites[4] = loadSpriteImpl(4, 1, 255, true, true);
                            menuSprites[63] = loadSpriteImpl(63, 1, 255, true, true);
                            menuSprites[6] = loadSpriteImpl(6, 1, 255, true, true);
                            menuSprites[7] = loadSpriteImpl(7, 1, 255, true, true);
                            GameEngine.closePackStream();
                        }

                        u_ai_r = AnimatedSprite.sharedDecodeBuffer;
                        GameEngine.um_a_147(u_str_l, 0);
                        (k_astr_a = new String[4])[0] = GameEngine.um_b_244(1);
                        k_astr_a[1] = GameEngine.um_b_244(0);
                        k_astr_a[2] = GameEngine.um_b_244(2);
                        k_astr_a[3] = GameEngine.um_b_244(5);
                        if (u_aol_c[0] == null) {
                            GameEngine.um_a_144("/4");
                            u_aol_c[0] = loadSpriteImpl(0, 15, 255, true, true);
                            u_aol_c[2] = loadSpriteImpl(2, 15, 255, true, true);
                            if (u_aol_c[1] == null) {
                                u_aol_c[1] = loadSpriteImpl(1, 15, 255, true, true);
                            }

                            short[] shorts = (short[])GameEngine.um_a_68(3);
                            u_aol_c[0].um_a_215(shorts);
                            shorts = (short[])GameEngine.um_a_68(5);
                            u_aol_c[2].um_a_215(shorts);
                            shorts = (short[])GameEngine.um_a_68(4);
                            u_aol_c[1].um_a_215(shorts);
                            GameEngine.closePackStream();
                        }

                        u_z_x = true;
                    }
                }

                if (var11 == 2 && (u_z_am || GameEngine.hasJustResumed || u_i_bc > 3500)) {
                    if (u_i_bc < 7000) {
                        int var14 = 16777215;
                        GameEngine.graphics.setColor(var14);
                        int screenHeight2 = DeviceConfig.screenHeight;
                        int screenWidth2 = DeviceConfig.screenWidth;
                        GameEngine.um_c_295(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
                        byte var17 = 0;
                        if (u_i_bc > 3500) {
                            var17 = 1;
                        }

                        AnimatedSprite sprite = menuSprites[0];
                        Graphics graphics = GameEngine.graphics;
                        int var20 = (DeviceConfig.screenWidth >> 1) - (menuSprites[0].um_f_330(var17) >> 1);
                        int var21 = (DeviceConfig.screenHeight >> 1) - (menuSprites[0].um_g_339(var17) >> 1);
                        int var22 = var20;
                        byte var23 = var17;
                        Graphics g = graphics;
                        sprite.um_a_163(g, var23, var22, var21, 0, 0, 0);
                    } else if (u_i_bc < 10000) {
                        GameEngine.graphics.setColor(0);
                        int screenHeight3 = DeviceConfig.screenHeight;
                        int screenWidth3 = DeviceConfig.screenWidth;
                        GameEngine.um_c_295(GameEngine.graphics, 0, 0, screenWidth3, screenHeight3);
                        u_aol_c[2].um_a_72(1);
                        short[] shorts2 = u_aol_c[2].um_a_149(GameEngine.um_b_244(9), screenWidth - 20);
                        AnimatedSprite sprite2;
                        (sprite2 = u_aol_c[2]).u_i_c = 25;
                        AnimatedSprite sprite3 = u_aol_c[2];
                        Graphics graphics2 = GameEngine.graphics;
                        String text2 = GameEngine.um_b_244(9);
                        int var32 = u_i_ct;
                        int screenCenterX2 = screenCenterX;
                        short[] shorts3 = shorts2;
                        String text3 = text2;
                        Graphics g2 = graphics2;
                        sprite3.um_a_167(g2, text3, shorts3, screenCenterX2, var32, 0, -1, 3, -1);
                    } else {
                        GameEngine.graphics.setColor(0);
                        int screenHeight4 = DeviceConfig.screenHeight;
                        int screenWidth4 = DeviceConfig.screenWidth;
                        GameEngine.um_c_295(GameEngine.graphics, 0, 0, screenWidth4, screenHeight4);
                        u_aol_c[2].um_a_72(1);
                        short[] shorts4 = u_aol_c[2].um_a_149(GameEngine.um_b_244(10), screenWidth - 20);
                        AnimatedSprite sprite4;
                        (sprite4 = u_aol_c[2]).u_i_c = 25;
                        AnimatedSprite sprite5 = u_aol_c[2];
                        Graphics graphics3 = GameEngine.graphics;
                        String text4 = GameEngine.um_b_244(10);
                        int var44 = u_i_ct;
                        int screenCenterX3 = screenCenterX;
                        short[] shorts5 = shorts4;
                        String text5 = text4;
                        Graphics g3 = graphics3;
                        sprite5.um_a_167(g3, text5, shorts5, screenCenterX3, var44, 0, -1, 3, -1);
                    }

                    u_z_am = false;
                }

                if (var11 == 3) {
                    unloadMenuSprite(0);
                }
                break;
            case 3:
                int var49 = var0;
                if (var0 == 0) {
                    u_aol_c[2].um_d_298();
                    GameEngine.um_a_147(u_str_l, 2);
                    setPopupTitle(9);
                    um_a_126(2, u_ai_D);
                    um_c_285(1, -1);
                    GameEngine.um_a_144("/9");
                    if (menuSprites[5] == null) {
                        um_a_120(5, true);
                        um_b_249(5, 0);
                    }

                    GameEngine.closePackStream();
                    u_z_y = false;
                    u_z_am = true;
                    u_z_z = false;
                }

                if (var49 == 1) {
                    um_as_235();
                    int justReleasedKey = GameEngine.getJustReleasedKey();
                    if (GameEngine.hasJustResumed) {
                        u_z_y = false;
                    }

                    if (justReleasedKey == 1 || justReleasedKey == 2) {
                        u_z_y = !u_z_y;
                        u_z_am = true;
                    }

                    if (justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11 || um_n_392()) {
                        um_a_188(u_z_y);
                        um_a_109(0, 21, false, 0);
                        um_a_78(4, 5);
                        um_g_340(4);
                    }
                }

                boolean var51;
                if (var49 == 2 && (var51 = u_z_am | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite6 = menuSprites[5];
                    Graphics graphics4 = GameEngine.graphics;
                    sprite6.um_a_163(graphics4, 0, 0, 0, 0, 0, 0);
                    sprite6 = menuSprites[5];
                    Graphics graphics5 = GameEngine.graphics;
                    sprite6.um_a_163(graphics5, 1, 0, 0, 0, 0, 0);
                    km_d_557(u_z_y ? 1 : 0, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_am = false;
                }
                break;
            case 4:
                int var55 = var0;
                if (var0 == 0) {
                    showOnDisplay();
                    u_aol_c[2].um_d_298();
                    um_c_285(-1, -1);
                    int var56 = k_i_o;
                    k_z_f = false;
                    k_i_n = 0;
                    k_i_j = 0;
                    k_i_k = 0;
                    k_i_i = var56;
                    k_i_l = getLoadStepCount(var56);
                    int var57 = k_i_i;
                    k_i_m = (k_i_i & 2) != 0 ? 229 : ((var57 & 4) != 0 ? 148 : ((var57 & 8) != 0 ? 229 : 0));
                    um_v_421();
                    u_z_am = true;
                }

                if (var55 == 3) {
                    k_i_o = 0;
                    u_str_d = null;
                    u_str_e = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }
                }

                if (var55 == 1) {
                    if ((k_i_i & 2) != 0) {
                        um_d_315(false);
                    } else if ((k_i_i & 8) != 0) {
                        um_d_315(true);
                    } else if ((k_i_i & 4) != 0) {
                        um_M_37();
                    }

                    if (!k_z_f) {
                        k_i_n++;
                        if (++k_i_j >= k_i_l) {
                            k_i_n = k_i_m;
                            if ((k_i_i & 2) != 0) {
                                k_i_i &= -3;
                            } else if ((k_i_i & 4) != 0) {
                                k_i_i &= -5;
                            } else if ((k_i_i & 8) != 0) {
                                k_i_i &= -9;
                            }

                            if (k_i_i == 0) {
                                k_z_f = true;
                            } else {
                                k_i_j = 0;
                                k_i_l = getLoadStepCount(k_i_i);
                            }
                        }
                    }

                    if (k_z_f) {
                        if (k_i_p == 38 || k_i_p == 5 || k_i_p == 6 || k_i_p == 17) {
                            pushOrRewindToState(k_i_p);
                            u_z_am = true;
                            break;
                        }

                        um_g_341(milliToFixed(GameEngine.k_i_fe));
                        u_z_am = true;
                        int var58;
                        if ((var58 = GameEngine.getJustReleasedKey()) == 5 || var58 == 11 || km_C_10()) {
                            pushOrRewindToState(k_i_p);
                            if (k_i_p == 40 || k_i_p == 41) {
                                menuSprites[5].um_c_277();
                                unloadMenuSprite(5);
                                menuSprites[8].um_c_277();
                                unloadMenuSprite(8);
                                menuSprites[10].um_c_277();
                                unloadMenuSprite(10);
                                if (u_i_eN >= 0) {
                                    menuSprites[u_i_eN].um_a_72(0);
                                    menuSprites[u_i_eN].um_a_85(0, 0, -1, -1);
                                    menuSprites[u_i_eN].um_b_241();
                                    u_i_eS = menuSprites[u_i_eN].um_f_330(0);
                                    menuSprites[u_i_eN].um_g_339(0);
                                } else {
                                    u_i_eS = DeviceConfig.screenWidth << 1;
                                }

                                menuSprites[playerSpriteId].um_a_85(0, 0, -1, -1);
                                menuSprites[playerSpriteId].um_b_241();
                            }
                        }
                    }
                }

                if (var55 == 2) {
                    int var59 = ((menuSprites[5] == null && menuSprites[8] == null) ? 1 : 0);
                    int var60 = ((u_z_am | GameEngine.hasJustResumed && (var59 == 0)) ? 1 : 0);
                    int screenHeight5 = DeviceConfig.screenHeight;
                    var59 = DeviceConfig.screenWidth;
                    GameEngine.um_b_271(GameEngine.graphics, 0, 0, var59, screenHeight5);
                    if (((var60) != 0)) {
                        AnimatedSprite sprite7 = menuSprites[5];
                        Graphics graphics6 = GameEngine.graphics;
                        sprite7.um_a_163(graphics6, 0, 0, 0, 0, 0, 0);
                        sprite7 = menuSprites[5];
                        Graphics graphics7 = GameEngine.graphics;
                        sprite7.um_a_163(graphics7, 1, 0, 0, 0, 0, 0);
                        if (k_z_f) {
                            if (um_i_356() && previousGameState != 3) {
                                u_aol_c[2].um_a_72(0);
                                sprite7 = u_aol_c[2];
                                String text6 = u_str_e;
                                Graphics graphics8 = GameEngine.graphics;
                                sprite7.um_a_166(graphics8, text6, 10, 430, 36, true);
                            }
                        } else {
                            u_aol_c[0].um_a_72(0);
                            sprite7 = u_aol_c[0];
                            String text7 = u_str_d;
                            Graphics graphics9 = GameEngine.graphics;
                            sprite7.um_a_166(graphics9, text7, 10, 430, 36, true);
                        }

                        u_z_am = false;
                    }

                    screenHeight5 = k_i_m == 0 ? 100 : k_i_m;
                    if (((k_i_o & 2) != 0 || (k_i_o & 8) != 0) && (var60 != 0)) {
                        byte var69 = 0;
                        int var70 = raceThumbnailFrame[var69];
                        AnimatedSprite sprite8 = menuSprites[8];
                        int screenCenterX4 = screenCenterX;
                        Graphics graphics10 = GameEngine.graphics;
                        sprite8.um_a_163(graphics10, 0, screenCenterX4, 0, 0, 0, 0);
                        if (u_z_G) {
                            if (u_i_bJ == 2) {
                                menuSprites[10].um_a_72(0);
                                var70 = 16711680;
                                GameEngine.graphics.setColor(var70);
                                sprite8 = menuSprites[10];
                                var60 = u_aai_g[k_as_b[16]][0];
                                Graphics graphics11 = GameEngine.graphics;
                                sprite8.um_a_163(graphics11, var60, 15, 130, 0, 0, 0);
                                if (u_i_bJ > 0) {
                                    GameEngine.um_d_310(15, 130, 141, 70);
                                }

                                sprite8 = menuSprites[10];
                                var60 = u_aai_g[k_as_b[16]][1];
                                Graphics graphics12 = GameEngine.graphics;
                                sprite8.um_a_163(graphics12, var60, 75, 140, 0, 0, 0);
                                if (u_i_bJ > 1) {
                                    GameEngine.um_d_310(75, 140, 141, 70);
                                }

                                sprite8 = menuSprites[10];
                                int var76 = u_aai_g[k_as_b[16]][u_i_bJ];
                                int var77 = 15 + u_i_bJ * 60;
                                var60 = 130 + u_i_bJ * 10;
                                var59 = var77;
                                var55 = var76;
                                graphics10 = GameEngine.graphics;
                                sprite8.um_a_163(graphics10, var55, var59, var60, 0, 0, 0);
                            } else {
                                menuSprites[10].um_a_72(u_i_bJ == 2 ? 0 : 1);
                                sprite8 = menuSprites[10];
                                var60 = u_aai_g[k_as_b[16]][2];
                                Graphics graphics13 = GameEngine.graphics;
                                sprite8.um_a_163(graphics13, var60, 135, 150, 0, 0, 0);
                                menuSprites[10].um_a_72(u_i_bJ > 1 ? 0 : 1);
                                sprite8 = menuSprites[10];
                                int var79 = u_aai_g[k_as_b[16]][1];
                                Graphics graphics14 = GameEngine.graphics;
                                sprite8.um_a_163(graphics14, var79, 75, 140, 0, 0, 0);
                                int var81 = 16711680;
                                GameEngine.graphics.setColor(var81);
                                if (u_i_bJ > 1) {
                                    GameEngine.um_d_310(75, 140, 141, 70);
                                }

                                menuSprites[10].um_a_72(0);
                                sprite8 = menuSprites[10];
                                int var82 = u_aai_g[k_as_b[16]][0];
                                Graphics graphics15 = GameEngine.graphics;
                                sprite8.um_a_163(graphics15, var82, 15, 130, 0, 0, 0);
                                if (u_i_bJ > 0) {
                                    GameEngine.um_d_310(15, 130, 141, 70);
                                }

                                menuSprites[10].um_a_72(0);
                                sprite8 = menuSprites[10];
                                int var84 = u_aai_g[k_as_b[16]][u_i_bJ];
                                int var85 = 15 + u_i_bJ * 60;
                                int var86 = 130 + u_i_bJ * 10;
                                int var87 = var85;
                                int var88 = var84;
                                Graphics graphics16 = GameEngine.graphics;
                                sprite8.um_a_163(graphics16, var88, var87, var86, 0, 0, 0);
                            }
                        } else {
                            menuSprites[10].um_a_72(0);
                            sprite8 = menuSprites[10];
                            byte var90 = (byte)var70;
                            Graphics graphics17 = GameEngine.graphics;
                            sprite8.um_a_163(graphics17, var90, 100, 130, 0, 0, 0);
                        }

                        int var92 = u_aai_j[getDriverField(u_i_bO, 0)][3];
                        if (menuSprites[var92] != null) {
                            u_aol_c[0].um_a_72(0);
                            sprite8 = u_aol_c[0];
                            Graphics graphics18 = GameEngine.graphics;
                            String raceTrackName = getRaceTrackName(0);
                            int var95 = DeviceConfig.screenWidth >> 1;
                            String text8 = raceTrackName;
                            Graphics g4 = graphics18;
                            sprite8.um_a_166(g4, text8, var95, 10, 17, true);
                            int[] ints = new int[4];
                            menuSprites[var92].um_a_211(ints, 0, 0, 0, 0);
                            sprite8 = menuSprites[var92];
                            Graphics graphics19 = GameEngine.graphics;
                            sprite8.um_a_163(graphics19, 0, 550, 370, 0, 0, 0);
                            sprite8 = menuSprites[8];
                            int var100 = KIfc_m.u_i_h;
                            int screenWidth5 = DeviceConfig.screenWidth;
                            Graphics graphics20 = GameEngine.graphics;
                            sprite8.um_a_163(graphics20, 1, screenWidth5, var100, 1, 0, 0);
                            sprite8 = u_aol_c[1];
                            graphics18 = GameEngine.graphics;
                            raceTrackName = u_str_g;
                            int var103 = DeviceConfig.screenWidth - (menuSprites[8].um_f_330(1) >> 1);
                            int var104 = KIfc_m.u_i_h + 2;
                            int var105 = var103;
                            String text9 = raceTrackName;
                            Graphics g5 = graphics18;
                            sprite8.um_a_166(g5, text9, var105, var104, 17, true);
                        }

                        u_aol_c[2].um_a_72(1);
                        short[] shorts6 = u_aol_c[2].um_a_149(u_str_h, 400);
                        sprite8 = u_aol_c[2];
                        Graphics graphics21 = GameEngine.graphics;
                        String text10 = u_str_h;
                        int var111 = 220 + (110 - shorts6[0] * u_aol_c[2].um_d_297() >> 1);
                        short[] shorts7 = shorts6;
                        String text11 = text10;
                        Graphics g6 = graphics21;
                        sprite8.um_a_167(g6, text11, shorts7, 450, var111, 0, -1, 24, -1);
                    }

                    int var115;
                    if ((var115 = UIfc_d.u_i_a * k_i_n / screenHeight5) > UIfc_d.u_i_a) {
                        var115 = UIfc_d.u_i_a;
                    }

                    GameEngine.graphics.setColor(0);
                    var59 = UIfc_d.u_i_a;
                    GameEngine.um_c_295(GameEngine.graphics, 0, 453, var59, 27);
                    screenHeight5 = var115;
                    GameEngine.um_b_271(GameEngine.graphics, 3, 455, screenHeight5, 26);
                    byte var116 = 23;
                    int var117 = var115;
                    short var118 = 455;
                    boolean var119 = false;
                    Graphics graphics22 = GameEngine.graphics;
                    GameEngine.graphics.setColor(8914952);
                    graphics22.fillRect(0, 455, var117, 23);
                    var59 = DeviceConfig.screenHeight;
                    int screenWidth6 = DeviceConfig.screenWidth;
                    GameEngine.um_b_271(GameEngine.graphics, 0, 0, screenWidth6, var59);
                }
                break;
            case 5:
                int var122 = var0;
                if (var0 == 0) {
                    um_v_421();
                    u_z_am = true;
                    um_b_259(0, 5, false);
                    saveGameData();
                    k_i_ck = 100000;
                }

                if (var122 == 1) {
                    int justReleasedKey2 = GameEngine.getJustReleasedKey();
                    um_g_341(milliToFixed(GameEngine.k_i_fe));
                    if (u_z_A != um_i_356()) {
                        u_z_A = !u_z_A;
                        u_z_am = true;
                    }

                    if (justReleasedKey2 == 5 || justReleasedKey2 == 11 || km_C_10()) {
                        um_g_340(6);
                    }
                }

                if (var122 == 2 && u_z_am) {
                    AnimatedSprite sprite9 = menuSprites[1];
                    Graphics graphics23 = GameEngine.graphics;
                    sprite9.um_a_163(graphics23, 0, 0, 0, 0, 0, 0);
                    sprite9 = menuSprites[2];
                    Graphics graphics24 = GameEngine.graphics;
                    sprite9.um_a_163(graphics24, 0, 0, 0, 0, 0, 0);
                    if (u_z_A) {
                        u_aol_c[0].um_a_72(2);
                        short[] shorts8 = u_aol_c[0].um_a_149(GameEngine.um_b_244(22), DeviceConfig.screenWidth);
                        sprite9 = u_aol_c[0];
                        Graphics graphics25 = GameEngine.graphics;
                        String text12 = GameEngine.um_b_244(22);
                        int var130 = DeviceConfig.screenWidth >> 1;
                        int var131 = UIfc_z.u_i_b;
                        int var132 = var130;
                        short[] shorts9 = shorts8;
                        String text13 = text12;
                        Graphics g7 = graphics25;
                        sprite9.um_a_167(g7, text13, shorts9, var132, var131, 0, -1, 17, -1);
                    }

                    u_z_am = false;
                }
                break;
            case 6:
                int var136 = var0;
                if (var0 == 0) {
                    um_l_382(6);
                    um_m_388(k_as_b[6]);
                    setScreenTitle(27);
                    um_c_285(-1, -1);
                    u_z_am = true;
                    u_i_bF = 0;
                    u_z_G = false;
                    GameEngine.mapKey(false, 50, 8);
                    GameEngine.mapKey(false, 52, 10);
                    GameEngine.mapKey(false, 54, 12);
                    GameEngine.mapKey(false, 56, 14);
                    GameEngine.mapKey(false, 53, 11);
                    if (previousGameState == 4 || previousGameState == 46) {
                        um_b_259(0, 5, false);
                    }

                    um_a_203(u_ai_C);
                }

                if (var136 == 3) {
                    k_as_b[6] = (short)k_i_s;
                    k_i_u = 6;
                }

                if (var136 == 1) {
                    if (um_j_364()) {
                        u_z_am = true;
                        break;
                    }

                    um_ab_218();
                    byte var137 = -1;
                    if (!InGamePromotion.um_a_64()) {
                        var137 = -3;
                    }

                    if (u_i_bF > 0) {
                        u_i_bF--;
                    }

                    if (u_i_bC == 0 && !u_z_B && u_i_bF == 0 && um_a_102(1, var137, 3, 3, false, false)) {
                        u_z_B = true;
                        u_i_bE = 6;
                        u_i_bF = 8;
                    }

                    if (u_z_B) {
                        if (u_i_bF == 0) {
                            u_i_bD = Math.max(-360, u_i_bD - 128);
                        }
                    } else {
                        u_i_bC = Math.max(0, u_i_bC - 128);
                    }

                    if (u_z_B && u_i_bD == -360 && u_i_bE == 1) {
                        if (k_i_s < 0) {
                            u_z_B = false;
                        } else if (u_ai_B[k_i_s] != -1) {
                            if (u_ai_B[k_i_s] == 17 && !um_k_375(3)) {
                                um_g_340(45);
                            } else {
                                um_g_340(u_ai_B[k_i_s]);
                            }
                        }
                    }

                    um_y_430();
                }

                if (var136 == 2) {
                    um_b_263(6, u_ai_A);
                    um_x_427();
                }
                break;
            case 7:
                int var138 = var0;
                if (var0 == 0) {
                    um_n_394(2);
                    um_o_400(0);
                    if (u_z_e) {
                        setScreenTitle(8);
                        um_a_126(2, u_ai_E);
                        setPopupTitle(14);
                    } else {
                        setScreenTitle(24);
                        um_a_126(2, u_ai_D);
                        setPopupTitle(25);
                    }

                    um_c_285(-1, -1);
                    u_z_z = false;
                }

                if (var138 == 4) {
                    um_o_400(0);
                }

                if (var138 == 5) {
                    um_o_400(0);
                }

                if (var138 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_400(0);
                        u_z_o = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (k_i_v == 0) {
                            um_l_379();
                        } else if (k_i_v == 1) {
                            showOnDisplay();
                            um_g_340(-1);
                        }
                    }
                }

                boolean var139;
                if (var138 == 2 && (var139 = u_z_am | GameEngine.hasJustResumed)) {
                    if (u_z_e) {
                        switch (u_i_bT) {
                            case 41:
                                um_ae_221();
                                break;
                            case 42:
                            case 43:
                                um_q_405();
                        }
                    } else {
                        um_b_263(6, u_ai_A);
                    }

                    km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_am = false;
                }
                break;
            case 8:
                int var140 = var0;
                if (var0 == 0) {
                    um_n_394(2);
                    um_o_400(0);
                    um_g_343(7, 14);
                    um_a_126(2, u_ai_E);
                    um_c_285(1, 2);
                    u_z_z = false;
                }

                if (var140 == 4) {
                    um_o_400(0);
                }

                if (var140 == 5) {
                    um_o_400(0);
                }

                if (var140 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_400(0);
                        u_z_o = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (k_i_v == 0) {
                            um_l_379();
                        } else if (k_i_v == 1) {
                            um_a_78(4, 6);
                            pushOrRewindToState(4);
                            u_z_G = false;
                            u_z_e = false;
                        }
                    }
                }

                boolean var141;
                if (var140 == 2 && (var141 = u_z_am | GameEngine.hasJustResumed)) {
                    switch (u_i_bT) {
                        case 41:
                            um_ae_221();
                            break;
                        case 42:
                        case 43:
                            um_q_405();
                    }

                    km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_am = false;
                }
                break;
            case 9:
                int var142 = var0;
                if (var0 == 0) {
                    um_n_394(2);
                    um_o_400(0);
                    setPopupTitle(15);
                    um_a_126(2, u_ai_E);
                    um_c_285(1, 2);
                    u_z_z = false;
                }

                if (var142 == 4) {
                    um_o_400(0);
                }

                if (var142 == 5) {
                    um_o_400(0);
                }

                if (var142 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_400(0);
                        u_z_o = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (k_i_v == 0) {
                            um_l_379();
                        } else if (k_i_v == 1) {
                            isRaceLoaded = false;
                            showOnDisplay();
                            pushOrRewindToState(40);
                        }
                    }
                }

                boolean var143;
                if (var142 == 2 && (var143 = u_z_am | GameEngine.hasJustResumed)) {
                    switch (u_i_bT) {
                        case 41:
                            um_ae_221();
                            break;
                        case 42:
                        case 43:
                            um_q_405();
                    }

                    km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_am = false;
                }
                break;
            case 10:
                int var144 = var0;
                if (var0 == 0) {
                    um_n_394(2);
                    um_o_400(0);
                    setScreenTitle(16);
                    setPopupTitle(25);
                    um_a_126(2, u_ai_D);
                    um_c_285(1, 2);
                    u_z_am = true;
                    u_z_z = false;
                }

                if (var144 == 4) {
                    um_o_400(0);
                }

                if (var144 == 5) {
                    um_o_400(0);
                }

                if (var144 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_400(0);
                        u_z_o = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (k_i_v == 1) {
                            um_T_51();
                            initRecordTables();
                            um_o_397();
                            um_n_391();
                            saveGameData();
                        }

                        um_l_379();
                    }
                }

                boolean var145;
                if (var144 == 2 && (var145 = u_z_am | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite10 = menuSprites[5];
                    Graphics graphics26 = GameEngine.graphics;
                    sprite10.um_a_163(graphics26, 0, 0, 0, 0, 0, 0);
                    sprite10 = menuSprites[5];
                    Graphics graphics27 = GameEngine.graphics;
                    sprite10.um_a_163(graphics27, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    sprite10 = menuSprites[8];
                    int var149 = screenBottom - 48;
                    int screenCenterX5 = screenCenterX;
                    Graphics graphics28 = GameEngine.graphics;
                    sprite10.um_a_163(graphics28, 0, screenCenterX5, var149, 0, 0, 0);
                    km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_am = false;
                }
                break;
            case 12:
                km_N_52(var0);
                break;
            case 14:
                int var152 = var0;
                if (var0 == 0) {
                    um_l_382(um_h_345());
                    um_m_388(k_as_b[14]);
                    setScreenTitle(32);
                    um_c_285(1, 2);
                    u_z_am = true;
                    u_i_bN = u_i_bO = k_i_s;
                    u_i_bP = 0;
                    um_a_203(u_ai_F);
                    u_i_bH = 0;
                    u_i_bI = -1;
                }

                if (var152 == 3) {
                    k_as_b[14] = (short)k_i_s;
                }

                if (var152 == 1) {
                    int var153 = k_i_s;
                    int var154 = menuSprites[getDriverPortraitSpriteId(k_i_s)].paletteCount;
                    if (u_i_bH == 0) {
                        boolean var155 = um_i_359(k_i_s);
                        um_av_238();
                        int var156 = var155 ? 7 : 5;
                        int var157 = var155 ? 7 : 5;
                        um_c_285(var155 ? 1 : -1, 2);
                        if ((!handleMenuInputWithFlag(var154, var156, var157, true) || u_i_bH != 0) && !u_z_aj) {
                            u_i_bN = u_i_bO;
                            u_i_bO = k_i_s;
                            u_i_bP = k_as_a[k_i_s];
                            if (var153 != k_i_s) {
                                u_i_bH = 300;
                            }

                            u_i_bI = -1;
                        } else {
                            u_z_aj = false;
                            u_i_bw = u_i_bO;
                            u_str_h = GameEngine.um_b_244(263 + GameEngine.randomRange(0, 7));
                            if (u_z_G) {
                                um_g_340(16);
                            } else {
                                um_g_340(12);
                            }
                        }

                        boolean keyJustReleased = GameEngine.isKeyJustReleased(1) || GameEngine.isKeyJustReleased(8);
                        boolean keyJustReleased2 = GameEngine.isKeyJustReleased(2) || GameEngine.isKeyJustReleased(14);
                        boolean keyJustReleased3 = GameEngine.isKeyJustReleased(3) || GameEngine.isKeyJustReleased(10);
                        boolean keyJustReleased4 = GameEngine.isKeyJustReleased(4) || GameEngine.isKeyJustReleased(12);
                        boolean var162 = false;
                        int var163 = um_h_345();
                        if (keyJustReleased && u_i_bH == 0) {
                            k_i_s = (var163 / 2 + k_i_s) % var163;
                        }

                        if (keyJustReleased2 && u_i_bH == 0) {
                            k_i_s = (var163 * 3 / 2 + k_i_s) % var163;
                        }

                        if ((k_i_s & 1) == 0) {
                            if (keyJustReleased3 && u_i_bH == 0) {
                                var162 = true;
                                k_i_s++;
                            }
                        } else if (keyJustReleased4 && u_i_bH == 0) {
                            var162 = true;
                            k_i_s--;
                        }

                        if ((keyJustReleased || keyJustReleased2 || var162) && u_i_bH == 0) {
                            u_z_am = true;
                            u_i_bN = u_i_bO;
                            u_i_bO = k_i_s;
                            u_i_bP = k_as_a[k_i_s];
                            if (var153 != k_i_s) {
                                u_i_bH = 300;
                            }

                            u_i_bI = 1;
                        }

                        if (!var155) {
                            um_y_430();
                        }
                    } else if ((u_i_bH = u_i_bH - GameEngine.k_i_fe) < 0) {
                        u_i_bH = 0;
                    }
                }

                if (var152 == 2) {
                    AnimatedSprite sprite11 = menuSprites[5];
                    Graphics graphics29 = GameEngine.graphics;
                    sprite11.um_a_163(graphics29, 0, 0, 0, 0, 0, 0);
                    sprite11 = menuSprites[5];
                    Graphics graphics30 = GameEngine.graphics;
                    sprite11.um_a_163(graphics30, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    sprite11 = menuSprites[8];
                    int var167 = screenBottom - 48;
                    int screenCenterX6 = screenCenterX;
                    graphics29 = GameEngine.graphics;
                    sprite11.um_a_163(graphics29, 0, screenCenterX6, var167, 0, 0, 0);
                    um_B_4();
                    if (!um_i_359(k_i_s)) {
                        um_x_427();
                    }
                }
                break;
            case 15:
                int var169 = var0;
                if (var0 == 0) {
                    um_l_382(4);
                    um_m_388(k_as_b[15]);
                    u_i_bF = 0;
                    setScreenTitle(192);
                    um_c_285(1, 2);
                    um_a_203(u_ai_I);
                    u_z_am = true;
                }

                if (var169 == 3) {
                    k_as_b[15] = (short)k_i_s;
                    k_i_u = 15;
                }

                if (var169 == 1) {
                    if (u_i_bF > 0) {
                        u_i_bF--;
                    }

                    if (u_i_bC == 0 && !u_z_B && u_i_bF == 0 && handleMenuInput(1, 7, 3)) {
                        u_z_B = true;
                        u_i_bE = 4;
                        u_i_bF = 8;
                    }

                    if (u_z_B) {
                        if (u_i_bF == 0) {
                            u_i_bD = Math.max(-360, u_i_bD - 128);
                        }
                    } else {
                        u_i_bC = Math.max(0, u_i_bC - 128);
                    }

                    if (u_z_B && u_i_bD == -360 && u_i_bE == 1) {
                        if (k_i_s < 0) {
                            u_z_B = false;
                        } else if (u_ai_H[k_i_s] != -1) {
                            selectedEventCategory = 0 + k_i_s + 2;
                            um_g_340(u_ai_H[k_i_s]);
                        }
                    }

                    um_y_430();
                }

                if (var169 == 2) {
                    um_b_263(4, u_ai_G);
                    um_x_427();
                }
                break;
            case 16:
                km_S_67(var0);
                break;
            case 17:
                int var170 = var0;
                if (var0 == 0) {
                    um_l_382(5);
                    um_m_388(k_as_b[17]);
                    u_z_G = false;
                    setScreenTitle(150);
                    um_c_285(1, 2);
                    um_a_203(u_ai_L);
                    u_z_am = true;
                    u_i_bF = 0;
                    um_v_421();
                    if (!isSoundPlaying(0) && (previousGameState == 4 || previousGameState == 38)) {
                        um_b_259(0, 5, false);
                    }
                }

                if (var170 == 3) {
                    k_as_b[17] = (short)k_i_s;
                    k_i_u = 17;
                }

                if (var170 == 1) {
                    if (u_i_bF > 0) {
                        u_i_bF--;
                    }

                    if (u_i_bC == 0 && !u_z_B && u_i_bF == 0) {
                        if (handleMenuInput(1, 3, 3)) {
                            u_z_B = true;
                            u_i_bE = 5;
                            u_i_bF = 8;
                        }

                        if (GameEngine.isKeyJustPressed(19) || um_q_406()) {
                            um_l_379();
                            um_l_379();
                            um_g_340(6);
                        }
                    }

                    if (u_z_B) {
                        if (u_i_bF == 0) {
                            u_i_bD = Math.max(-360, u_i_bD - 128);
                        }
                    } else {
                        u_i_bC = Math.max(0, u_i_bC - 128);
                    }

                    if (u_z_B && u_i_bD == -360 && u_i_bE == 1) {
                        if (k_i_s < 0) {
                            u_z_B = false;
                        } else if (u_ai_K[k_i_s] != -1) {
                            if (k_i_s == 1) {
                                selectedEventCategory = 0;
                            } else if (k_i_s == 2) {
                                selectedEventCategory = 1;
                            } else if (k_i_s == 0) {
                                selectedEventCategory = 0;
                                u_z_G = true;
                            }

                            if (k_i_s != 4) {
                                um_g_340(u_ai_K[k_i_s]);
                            } else {
                                um_R_47();
                                um_a_78(2, 41);
                                um_g_340(4);
                            }
                        }
                    }

                    um_y_430();
                    um_g_341(milliToFixed(GameEngine.k_i_fe));
                }

                if (var170 == 2) {
                    um_b_263(5, u_ai_J);
                    um_x_427();
                }
                break;
            case 18:
                um_s_414(var0);
                break;
            case 30:
                km_T_70(var0);
                break;
            case 31:
                int var171 = var0;
                if (var0 == 0) {
                    um_l_382(21);
                    um_m_388(0);
                    setScreenTitle(34);
                    um_c_285(-1, 2);
                    u_i_bQ = 310;
                    u_z_am = true;
                    u_z_ag = false;
                }

                if (var171 == 1) {
                    u_i_bG++;
                    u_z_ag = false;
                    handleMenuInputWithFlag(1, 5, 5, true);
                }

                int var172;
                if (var171 == 2 && ((var172 = ((u_z_am | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
                    AnimatedSprite sprite12 = menuSprites[5];
                    Graphics graphics31 = GameEngine.graphics;
                    sprite12.um_a_163(graphics31, 0, 0, 0, 0, 0, 0);
                    sprite12 = menuSprites[5];
                    Graphics graphics32 = GameEngine.graphics;
                    sprite12.um_a_163(graphics32, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    GameEngine.setTranslucentFillColor(-1442840576);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 48, screenWidth, 0 + screenBottom - 96);
                    sprite12 = menuSprites[8];
                    var172 = screenBottom - 48;
                    var171 = screenCenterX;
                    Graphics graphics33 = GameEngine.graphics;
                    sprite12.um_a_163(graphics33, 0, var171, var172, 0, 0, 0);
                    int var177 = menuSprites[7].um_f_330(0);
                    int var178 = menuSprites[7].um_a_67(0);
                    int var179 = u_i_D / 2 % var178;
                    sprite12 = menuSprites[7];
                    Graphics graphics34 = GameEngine.graphics;
                    int var181 = um_k_372() && u_i_eq == 1 ? var179 : 0;
                    int var182 = DeviceConfig.screenWidth - (var177 >> 1);
                    int var183 = DeviceConfig.screenHeight >> 1;
                    int var184 = var182;
                    var178 = var181;
                    graphics31 = graphics34;
                    sprite12.um_a_164(graphics31, 1, var178, var184, var183, 0, 0, 0);
                    sprite12 = menuSprites[7];
                    graphics34 = GameEngine.graphics;
                    var181 = um_k_372() && u_i_eq == 0 ? var179 : 0;
                    var182 = var177 >> 1;
                    int var185 = DeviceConfig.screenHeight >> 1;
                    var172 = (var182);
                    int var186 = var181;
                    Graphics g8 = graphics34;
                    sprite12.um_a_164(g8, 0, var186, var172, var185, 0, 0, 0);
                    int var188;
                    String text14 = GameEngine.um_b_244(var188 = 104 + (k_i_s << 1));
                    short[] shorts10 = u_aol_c[2].um_a_149(text14, 440);
                    sprite12 = u_aol_c[2];
                    var178 = KIfc_j.k_i_a;
                    short[] shorts11 = shorts10;
                    String text15 = text14;
                    Graphics graphics35 = GameEngine.graphics;
                    sprite12.um_a_167(graphics35, text15, shorts11, var178, 80, 0, -1, 17, -1);
                    String text16 = GameEngine.um_b_244(var183 = 103 + (k_i_s << 1));
                    short[] shorts12;
                    if ((shorts12 = u_aol_c[2].um_a_149(text16, 440))[0] > 6) {
                        var171 = shorts12[0] * (u_aol_c[2].um_d_297() + u_aol_c[2].um_c_276());
                        if (u_i_bQ >= 310 - var171) {
                            u_i_bQ--;
                        }

                        if (u_i_bQ < 310 - var171) {
                            u_i_bQ = 310;
                        }
                    } else {
                        u_i_bQ = 120;
                    }

                    um_e_325(0, 117, DeviceConfig.screenWidth, 190);
                    sprite12 = u_aol_c[2];
                    int var196 = u_i_bQ;
                    int var197 = KIfc_j.k_i_a;
                    short[] shorts13 = shorts12;
                    String text17 = text16;
                    Graphics graphics36 = GameEngine.graphics;
                    sprite12.um_a_167(graphics36, text17, shorts13, var197, var196, 0, -1, 17, -1);
                    byte var201 = -1;
                    switch (var183) {
                        case 113:
                            var201 = 2;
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
                            var201 = 3;
                            break;
                        case 117:
                            var201 = 6;
                            break;
                        case 119:
                            var201 = 7;
                            break;
                        case 121:
                            var201 = 1;
                            break;
                        case 123:
                            var201 = 0;
                            break;
                        case 125:
                            var201 = 4;
                            break;
                        case 127:
                            var201 = 5;
                    }

                    um_e_325(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                    if (var201 >= 0) {
                        sprite12 = menuSprites[26];
                        byte var202 = var201;
                        Graphics graphics37 = GameEngine.graphics;
                        sprite12.um_a_163(graphics37, var202, 370, 330, 0, 0, 0);
                    }

                    u_aol_c[2].um_a_72(3);
                    numberBuffer.delete(0, numberBuffer.length());
                    numberBuffer.append("< ");
                    numberBuffer.append(k_i_s + 1);
                    numberBuffer.append("/");
                    numberBuffer.append(21);
                    numberBuffer.append(" >");
                    sprite12 = u_aol_c[2];
                    graphics34 = GameEngine.graphics;
                    String text18 = numberBuffer.toString();
                    int var205 = KIfc_j.k_i_b;
                    String text19 = text18;
                    Graphics g9 = graphics34;
                    sprite12.um_a_166(g9, text19, var205, 400, 17, true);
                }
                break;
            case 32:
                stateAbout(var0);
                break;
            case 33:
                um_w_426(var0);
                break;
            case 34:
                km_Y_82(var0);
                break;
            case 35:
                um_x_429(var0);
                break;
            case 36:
                um_z_435(var0);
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
                int var208 = var0;
                if (var0 == 0) {
                    if (!isRaceLoaded) {
                        um_r_409();
                    }

                    um_ag_223();
                    isFireHeldAtStart = -1;
                    um_c_285(4, -1);
                    um_s_412();
                    u_z_e = false;
                    startBoostCharge = 0;
                }

                if (var208 == 1) {
                    um_at_236();
                    int justReleasedKey3 = GameEngine.getJustReleasedKey();
                    um_ad_220();
                    if (justReleasedKey3 == 5 || justReleasedKey3 == 11 || km_C_10()) {
                        isFireHeldAtStart = 0;
                    }

                    if (justReleasedKey3 == 18 || GameEngine.hasJustResumed && !u_z_e) {
                        u_z_e = true;
                        u_i_bS = 0;
                        um_g_340(33);
                    }

                    km_H_29();
                }

                if (var208 == 2) {
                    um_ae_221();
                    if (selectedEventCategory == 6) {
                        km_aH_327();
                    }
                }
                break;
            case 42:
                um_D_12(var0);
                break;
            case 43:
                um_F_18(var0);
                break;
            case 45:
                int var210 = var0;
                if (var0 == 0) {
                    um_n_394(2);
                    um_o_400(0);
                    setPopupTitle(26);
                    um_a_126(2, u_ai_D);
                    um_c_285(1, 2);
                    u_z_z = false;
                    u_z_am = true;
                }

                if (var210 == 4) {
                    um_o_400(0);
                }

                if (var210 == 5) {
                    um_o_400(0);
                }

                if (var210 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_400(0);
                        u_z_o = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        um_l_379();
                        um_O_42(3);
                        saveGameData();
                        if (k_i_v == 0) {
                            pushOrRewindToState(17);
                        } else {
                            um_R_47();
                            um_a_78(2, 41);
                            um_g_340(4);
                        }
                    }
                }

                boolean var211;
                if (var210 == 2 && (var211 = u_z_am | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite13 = menuSprites[5];
                    Graphics graphics38 = GameEngine.graphics;
                    sprite13.um_a_163(graphics38, 0, 0, 0, 0, 0, 0);
                    sprite13 = menuSprites[5];
                    Graphics graphics39 = GameEngine.graphics;
                    sprite13.um_a_163(graphics39, 1, 0, 0, 0, 0, 0);
                    sprite13 = menuSprites[8];
                    int var215 = screenBottom - 48;
                    int screenCenterX7 = screenCenterX;
                    Graphics graphics40 = GameEngine.graphics;
                    sprite13.um_a_163(graphics40, 0, screenCenterX7, var215, 0, 0, 0);
                    km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                }
                break;
            case 46:
                um_H_24(var0);
        }

        if (var0 == 2 && gameState != 33 && gameState != 34) {
            u_i_D++;
            raceFrameCount++;
        }
    }

    public final void um_a_63() {
        if (!u_z_p) {
            u_z_p = true;

            try {
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (isSoundPlaying(0)) {
                    u_i_bd = um_a_62();
                } else {
                    u_i_bd = -1;
                }

                um_f_331(5);
                showOnDisplay();
                SoundManager.postRelease(0);
            } catch (Exception e) {
            }

            super.um_a_63();
        }
    }

    public final void um_b_241() {
        if (u_z_p) {
            try {
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (gameState != 42 && km_g_603(u_i_bd)) {
                    boolean var0 = false;
                    int var1 = u_i_bd;
                    boolean var2 = false;
                    um_a_109(0, var1, var0, 0);
                }

                um_f_331(4);
            } catch (Exception e) {
            }

            u_z_p = false;
            super.um_b_241();
        }
    }

    private static void um_g_340(int var0) {
        if (stateStackDepth < 32) {
            um_e_320(var0);
            u_ai_t[stateStackDepth++] = var0;
        }
    }

    private static void um_l_379() {
        if (stateStackDepth > 0) {
            um_e_320(u_ai_t[--stateStackDepth - 1]);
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
            um_l_379();
        } else {
            um_g_340(var0);
        }
    }

    static int getStackedState(int var0) {
        return var0 <= 32 && var0 > 0 ? u_ai_t[var0 - 1] : 0;
    }

    private static void um_a_78(int var0, int var1) {
        k_i_o = var0;
        k_i_p = var1;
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
        (sprite = new AnimatedSprite()).um_a_195(GameEngine.um_a_74(var0), 0);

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
                    sprite.um_a_85(var7, 0, -1, -1);
                }
            }
        }

        if (var1 == 0 && var3) {
            sprite.um_a_85(0, 0, -1, -1);
        }

        if (var3 && var4) {
            sprite.um_b_241();
        }

        return sprite;
    }

    private static void initSoundSystem() {
        try {
            GameEngine.loadMimeTypeTable("/0");
            SoundManager.um_b_246(24);
            SoundManager.um_e_320(100);
        } catch (Exception e) {
        }
    }

    private static void markSpriteForRaceEx(int var0, boolean var1, boolean var2) {
        u_az_c[var0 << 2] = true;
        u_az_c[(var0 << 2) + 1] = var1;
        u_az_c[(var0 << 2) + 2] = var2;
    }

    private static void requireMenuSprite(int var0) {
        if (var0 >= 0) {
            u_az_a[var0] = true;
        }
    }

    private static void requireMenuSpriteWith(int var0, int var1, boolean var2, boolean var3) {
        if (var0 >= 0) {
            if (var0 == 61) {
                var2 = true;
                var3 = true;
            }

            var1 = (var1 = 1 | (var2 ? 65536 : 0)) | (var3 ? 131072 : 0);
            u_az_a[var0] = true;
            u_ai_be[var0] = var1;
        }
    }

    private static AnimatedSprite loadSpriteSimple(int var0, boolean var1, int var2, int var3) {
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).um_a_195(GameEngine.um_a_74(var0), 0);
        if (var1) {
            for (int var5 = 0; var5 < sprite.paletteCount; var5++) {
                sprite.um_a_85(var5, 0, -1, -1);
            }

            sprite.um_b_241();
        }

        return sprite;
    }

    private static void um_a_120(int var0, boolean var1) {
        menuSprites[var0] = loadSpriteSimple(var0, var1, 0, -1);
    }

    private static void prepareMenuSprite(int var0) {
        menuSprites[var0].um_a_85(0, 0, -1, -1);
        menuSprites[var0].um_b_241();
    }

    private static void um_b_249(int var0, int var1) {
        AnimatedSprite sprite;
        (sprite = menuSprites[var0]).um_a_81(0, var1, -1);
        menuSprites[var0].um_b_241();
    }

    private static void unloadMenuSprite(int var0) {
        if (var0 >= 0) {
            if (menuSprites[var0] != null) {
                menuSprites[var0].um_a_63();
            }

            menuSprites[var0] = null;
        }
    }

    private static void um_c_285(int var0, int var1) {
        k_i_r = var0;
        k_i_q = var1;
    }

    private static String getSoftKeyLabel(int var0) {
        return var0 < 4 && var0 > -1 ? k_astr_a[var0] : null;
    }

    private static boolean km_j_635() {
        return selectedEventCategory == 6 && gameState == 42;
    }

    private static void um_l_382(int var0) {
        if (k_as_a == null) {
            k_as_a = new short[32];
        } else {
            for (int var1 = 0; var1 < 32; var1++) {
                k_as_a[var1] = 0;
            }
        }

        u_i_bE = var0;
        k_i_s = 0;
        k_i_t = var0;
        u_z_B = false;
    }

    private static void um_m_388(int var0) {
        if (var0 >= k_i_t && k_i_t != 0) {
            var0 %= k_i_t;
        }

        k_i_s = var0;
    }

    private static boolean handleMenuInput(int var0, int var1, int var2) {
        return um_a_102(1, -1, var1, var2, false, false);
    }

    private static boolean handleMenuInputWithFlag(int var0, int var1, int var2, boolean var3) {
        return um_a_102(var0, -1, var1, var2, var3, false);
    }

    private static boolean um_a_105(int var0, int var1, int var2, boolean var3, boolean var4, boolean var5) {
        return um_a_102(1, -1, 7, var2, false, var4);
    }

    private static boolean um_a_102(int var0, int var1, int var2, int var3, boolean var4, boolean param5) { int var5 = param5 ? 1 : 0;
        int[][] ints = null;
        switch (gameState) {
            case 6:
                int var7 = k_i_t;
                if (!InGamePromotion.um_a_64() && gameState == 6) {
                    var7--;
                }

                ints = um_a_83(k_i_t, 10, 70 + (UIfc_z.u_i_d - UIfc_z.u_i_e * var7) / 2);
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
                ints = um_a_83(k_i_t, 10, 70 + (UIfc_z.u_i_d - UIfc_z.u_i_e * 6) / 2);
                break;
            case 15:
                ints = um_a_83(k_i_t, 10, 70 + (UIfc_z.u_i_d - UIfc_z.u_i_e * k_i_t) / 2);
                break;
            case 17:
                ints = um_a_83(k_i_t, 10, 70 + (UIfc_z.u_i_d - UIfc_z.u_i_e * k_i_t) / 2);
                break;
            case 18:
                u_z_ag = false;
                u_z_ah = false;
                break;
            case 30:
                ints = um_a_83(
                    k_i_t,
                    (DeviceConfig.screenWidth >> 1) - (menuSprites[63].um_f_330(3) >> 1),
                    (DeviceConfig.screenHeight - menuSprites[63].um_g_339(3) * k_i_t >> 1) - -22
                );
                break;
            case 31:
                um_m_389(k_i_t);
                u_aai_o = null;
                break;
            case 32:
                ints = null;
                u_z_ag = false;
                u_z_ah = false;
                break;
            case 34:
                ints = um_a_206(new int[k_i_t]);
        }

        if (ints != null) {
            u_z_ag = false;
            u_z_ah = false;
            if (gameState != 33 && gameState != 14 && gameState != 12 && gameState != 16) {
                for (int var8 = 0; var8 < ints.length; var8++) {
                    if (um_b_275(ints[var8])) {
                        u_z_z = true;
                        k_i_s = var8;
                        u_z_am = true;
                        u_z_ag = true;
                    }

                    if (um_a_204(ints[var8])) {
                        u_z_z = true;
                        k_i_s = var8;
                        u_z_am = true;
                        u_z_ah = true;
                    }
                }
            }
        }

        var5 = GameEngine.getJustReleasedKey();
        if (var4) {
            switch (var5) {
                case 1:
                case 8:
                    var5 = 3;
                    break;
                case 2:
                case 14:
                    var5 = 4;
                    break;
                case 3:
                case 10:
                    var5 = 1;
                    break;
                case 4:
                case 12:
                    var5 = 2;
                case 5:
                case 6:
                case 7:
                case 9:
                case 11:
                case 13:
            }
        }

        var4 = GameEngine.isKeyHeld(18) || GameEngine.isKeyHeld(5) || GameEngine.isKeyHeld(11) || um_n_392();
        boolean var9 = u_z_ag;
        if ((var2 & 1) != 0) {
            if (var4 || var5 != 1 && var5 != 8) {
                if (var4 || var5 != 2 && var5 != 14) {
                    if (var4 || var5 != 3 && var5 != 10 && !u_z_ah) {
                        if (!var4 && (var5 == 4 || var5 == 12 || u_z_ah) && var0 > 1) {
                            k_as_a[k_i_s] = (short)((k_as_a[k_i_s] + 1) % var0);
                            var9 = true;
                        }
                    } else if (var0 > 1) {
                        k_as_a[k_i_s] = (short)((k_as_a[k_i_s] - 1 + var0) % var0);
                        var9 = true;
                    }
                } else if (k_i_t > 1) {
                    var0 = k_i_s;

                    do {
                        k_i_s = (k_i_s + 1) % k_i_t;
                    } while ((var1 & 1 << k_i_s) == 0 && k_i_s != var0);

                    if (var0 != k_i_s) {
                        var9 = true;
                    }
                }
            } else {
                var0 = k_i_s;

                do {
                    k_i_s = (k_i_s - 1 + k_i_t) % k_i_t;
                } while ((var1 & 1 << k_i_s) == 0 && k_i_s != var0);

                if (var0 != k_i_s) {
                    var9 = true;
                }
            }

            if (var9) {
                u_z_am = true;
                if (gameState != 6 && gameState != 33 && gameState != 17 && gameState != 15) {
                    u_i_bA = DeviceConfig.screenWidth;
                    u_i_bG = 0;
                }

                u_i_bQ = 310;
            }
        }

        if ((var2 & 2) == 0 || var5 != 18 && var5 != 5 && var5 != 11 && !u_z_ah && !um_n_392()) {
            if ((var2 & 4) != 0 && var5 == 19 || um_q_406()) {
                um_l_379();
                u_i_bG = 0;
            }

            return false;
        } else {
            if ((var3 & 2) != 0 && gameState != 30 && gameState != 34 && (!k_z_h || gameState != 33 || k_i_s != 0)) {
                um_a_109(0, 21, false, 0);
            }

            u_i_bG = 0;
            return true;
        }
    }

    private static void um_n_394(int var0) {
        k_i_v = 0;
        k_i_w = var0;
    }

    private static void um_a_126(int var0, int[] ints) {
        u_i_cy = var0;
        u_ai_ag = ints;
    }

    private static void um_o_400(int var0) {
        k_i_v = 0;
        u_z_am = true;
    }

    private static boolean handlePopupNavigation(int var0, int var1) {
        return um_a_108(var0, var1, false);
    }

    private static boolean um_a_108(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        int[][] ints;
        if ((ints = um_a_206(u_ai_ag)) != null) {
            u_z_ae = false;
            u_z_af = false;

            for (int var4 = 0; var4 < u_ai_ag.length; var4++) {
                if (um_b_275(ints[var4])) {
                    u_z_z = true;
                    k_i_v = var4;
                    u_z_am = true;
                    u_z_ae = true;
                }

                if (um_a_204(ints[var4])) {
                    u_z_z = true;
                    k_i_v = var4;
                    u_z_am = true;
                    u_z_af = true;
                }
            }
        }

        var2 = GameEngine.getJustReleasedKey();
        boolean keyHeld = GameEngine.isKeyHeld(18) || GameEngine.isKeyHeld(5) || GameEngine.isKeyHeld(11) || um_n_392();
        boolean var6 = u_z_ae;
        if ((var0 & 1) != 0) {
            if (keyHeld || var2 != 1 && var2 != 8) {
                if (!keyHeld && (var2 == 2 || var2 == 14) && k_i_w > 1) {
                    k_i_v = (k_i_v + 1) % k_i_w;
                    var6 = true;
                }
            } else if (k_i_w > 1) {
                k_i_v = (k_i_v - 1 + k_i_w) % k_i_w;
                var6 = true;
            }

            if (var6) {
                u_z_am = true;
            }
        }

        if ((var0 & 2) == 0 || var2 != 18 && var2 != 5 && var2 != 11 && !u_z_af && !um_n_392()) {
            if ((var0 & 4) != 0 && var2 == 19 || um_q_406()) {
                um_l_379();
            }

            return false;
        } else {
            if ((var1 & 2) != 0) {
                if (gameState != 30 && gameState != 34) {
                    um_a_109(0, 21, false, 0);
                }

                try {
                    Thread.sleep(200L);
                } catch (InterruptedException var7) {
                    var7.printStackTrace();
                }
            }

            return true;
        }
    }

    private static void um_n_391() throws Exception {
        if (k_ai_e != null) {
            byte[] bytes;
            (bytes = new byte[(k_ai_e.length << 2) + (k_ai_f.length << 2) + 1])[0] = (byte)(k_ai_e.length + k_ai_f.length);

            for (int var1 = 0; var1 < k_ai_e.length; var1++) {
                writeIntLE(bytes, 1 + (var1 << 2), k_ai_e[var1]);
            }

            for (int var2 = 0; var2 < k_ai_f.length; var2++) {
                writeIntLE(bytes, 1 + (var2 << 2) + (k_ai_e.length << 2), k_ai_f[var2]);
            }

            GameEngine.saveRms("Sonic_Racing_Mode_Record", bytes);
        }
    }

    private static void um_o_397() throws Exception {
        if (k_ai_d != null) {
            byte[] bytes;
            (bytes = new byte[(k_ai_d.length << 2) + 1])[0] = (byte)k_ai_d.length;

            for (int var1 = 0; var1 < k_ai_d.length; var1++) {
                writeIntLE(bytes, 1 + (var1 << 2), k_ai_d[var1]);
            }

            GameEngine.saveRms("Sonic_Racing_Time_Attack", bytes);
        }
    }

    private static void saveGameData() throws Exception {
        byte[] bytes;
        (bytes = new byte[SaveRecordLayout.RECORD_SIZE])[0] = (byte)SaveRecordLayout.RECORD_SIZE;
        bytes[1] = (byte)k_i_x;
        writeIntLE(bytes, 2, unlockedDriverFlags);
        writeIntLE(bytes, 6, unlockedTrackFlags);
        writeIntLE(bytes, 10, unlockedClassFlags);
        bytes[14] = (byte)k_i_cj;
        bytes[15] = (byte)k_i_ck;
        writeIntLE(bytes, 16, completedCupFlags);
        bytes[17] = (byte)(u_z_as ? 1 : 0);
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

    private static void um_a_188(boolean var0) {
        k_z_g = var0;
    }

    private static boolean isSoundPlaying(int var0) {
        if (k_z_g) {
            try {
                if (u_z_N) {
                    return SoundManager.um_a_73(0);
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

    private static int km_B_7(int var0) {
        if (k_z_i && var0 == 11) {
            return 12;
        }

        byte var1;
        switch (var0) {
            case 11:
                var1 = 1;
                break;
            case 12:
            case 13:
            case 19:
            default:
                var1 = 0;
                break;
            case 14:
                var1 = 8;
                break;
            case 15:
                var1 = 6;
                break;
            case 16:
                var1 = 9;
                break;
            case 17:
                var1 = 10;
                break;
            case 18:
                var1 = 4;
                break;
            case 20:
                var1 = 7;
                break;
            case 21:
                var1 = 5;
                break;
            case 22:
                var1 = 2;
                break;
            case 23:
                var1 = 3;
        }

        return var1;
    }

    private static void um_b_259(int var0, int var1, boolean var2) {
        um_a_109(0, var1, var2, 0);
    }

    static void um_a_109(int var0, int var1, boolean var2, int var3) {
        if (k_z_g) {
            if (var1 < 0) {
                return;
            }

            try {
                if (!u_az_b[var1]) {
                    return;
                }

                if (u_z_N) {
                    if (SoundManager.um_a_73(var0) && !km_g_603(var1)) {
                        if (km_g_603(k_i_y)) {
                            return;
                        }

                        if (km_B_7(var1) < km_B_7(SoundManager.getChannelSoundId(var0))) {
                            return;
                        }

                        if (km_B_7(var1) < km_B_7(k_i_y)) {
                            return;
                        }
                    }

                    if (var1 > 7) {
                        var3 = 7;
                    }

                    SoundManager.um_a_89(var0, var1, 1, 100, var3);
                    k_i_y = var1;
                } else {
                    if (u_oac_a == null) {
                        return;
                    }

                    if (SimpleAudioPlayer.isPlaying() && !km_g_603(var1)) {
                        if (km_g_603(k_i_y)) {
                            return;
                        }

                        if (km_B_7(var1) < km_B_7(SoundManager.getChannelSoundId(var0))) {
                            return;
                        }
                    }

                    u_oac_a.km_a_146(var1, var2 ? 1 : 0, true);
                    k_i_y = var1;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            if (k_z_i && var1 == 11) {
                k_z_i = false;
            }
        }
    }

    private static void um_p_404(int var0) {
        try {
            if (!u_z_N) {
                if (u_oac_a != null) {
                    u_oac_a.queueStop();
                }

                return;
            }

            k_i_y = -1;
            SoundManager.um_d_303(0);
        } catch (Exception e) {
        }
    }

    static void showOnDisplay() {
        um_a_62();
        if (u_z_N) {
            if (um_a_62() != 21) {
                um_p_404(0);
                return;
            }
        } else if (u_oac_a != null) {
            u_oac_a.queueStop();
        }
    }

    static int um_a_62() {
        if (k_z_g) {
            if (u_z_N) {
                return k_i_y;
            }

            if (u_oac_a == null) {
                u_oac_a = new SimpleAudioPlayer(24, false);
            }

            return u_oac_a.currentSoundId;
        } else {
            return -1;
        }
    }

    private static void um_q_405() {
        um_b_274(false);
        if (!isRaceFinished) {
            int var0;
            int var1 = (var0 = menuSprites[64].um_f_330(1)) >> 2;
            int var2 = DeviceConfig.screenWidth - var0 - var1;
            int var3 = menuSprites[64].um_g_339(1);
            int var4 = (DeviceConfig.screenHeight >> 1) - var3 / 2;
            if (km_b_408()) {
                AnimatedSprite sprite = menuSprites[64];
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_163(graphics, 1, var1, var4, 0, 0, 0);
            } else {
                AnimatedSprite sprite2 = menuSprites[64];
                Graphics graphics2 = GameEngine.graphics;
                sprite2.um_a_163(graphics2, 0, var1, var4, 0, 0, 0);
            }

            if (km_e_570()) {
                AnimatedSprite sprite3 = menuSprites[64];
                Graphics graphics3 = GameEngine.graphics;
                sprite3.um_a_163(graphics3, 3, var2, var4, 0, 0, 0);
            } else {
                AnimatedSprite sprite4 = menuSprites[64];
                Graphics graphics4 = GameEngine.graphics;
                sprite4.um_a_163(graphics4, 2, var2, var4, 0, 0, 0);
            }

            var0 = menuSprites[64].um_g_339(4);
            var1 = DeviceConfig.screenHeight - var0 - 10;
            if (selectedEventCategory == 6) {
                var1 = DeviceConfig.screenHeight - var0 - menuSprites[63].um_g_339(3);
            }

            if (um_a_64()) {
                AnimatedSprite sprite5 = menuSprites[64];
                var2 = var1;
                Graphics graphics5 = GameEngine.graphics;
                sprite5.um_a_163(graphics5, 5, 15, var2, 0, 0, 0);
            } else {
                AnimatedSprite sprite6 = menuSprites[64];
                var2 = var1;
                Graphics graphics6 = GameEngine.graphics;
                sprite6.um_a_163(graphics6, 4, 15, var2, 0, 0, 0);
            }
        }

        drawWeatherType1();
        if (!isRaceFinished) {
            um_ai_225();
            if (selectedEventCategory == 6) {
                km_aH_327();
            }
        }

        if (isRaceFinished) {
            if (u_z_Q && um_i_356()) {
                u_aol_c[2].um_a_72(0);
                AnimatedSprite sprite7 = u_aol_c[2];
                Graphics graphics7 = GameEngine.graphics;
                String text = GameEngine.um_b_244(50);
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
                    u_ox_a.um_a_63();
                    if (u_z_Q) {
                        AnimatedSprite sprite8 = menuSprites[15];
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
                    if (u_z_P) {
                        if (u_z_ao) {
                            u_ox_a.um_a_63();
                            if (u_z_Q) {
                                AnimatedSprite sprite9 = menuSprites[15];
                                int var32 = 14 + playerRacer.racePosition;
                                int var33 = RaceHudLayout.LOSE_PICTURE_Y;
                                int var34 = RaceHudLayout.LOSE_PICTURE_X;
                                int var35 = var32;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite9.um_a_163(graphics9, var35, var34, var33, 0, 0, 0);
                            }
                        } else {
                            u_ox_a.um_a_63();
                            AnimatedSprite sprite10 = menuSprites[15];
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

    private static void um_r_409() {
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
            lapCount = k_as_b[13] + 1;
        }

        u_ai_s = new int[racers.length];
        u_ai_bg = new int[lapCount];
        u_i_fx = 0;
        u_i_fy = 0;
        u_z_ap = true;
        var0 = 0;
        u_i_fz = milliToFixed(trackInfoE[raceTrackIndex[var0]][0] * 10);
        isRaceLoaded = true;
        u_z_aq = false;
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
                    timeAttackMedalTimes[var2] = k_ai_d[k_as_b[12] * 3 + var2];
                }

                if (timeAttackMedalTimes[0] == 0) {
                    hasNoRecordYet = true;
                } else {
                    hasNoRecordYet = false;
                    u_i_ca = timeAttackMedalTimes[0];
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
                um_k_377(0, milliToFixed(GameEngine.randomRange(8, 12) * 1000));
                isStopAndGoPenaltyActive = false;
                stopAndGoViolationCount = 0;
                stopAndGoTime = 0;
                if ((stopAndGoBestScore = k_ai_e[k_as_b[12]]) == 0) {
                    hasNoRecordYet = true;
                } else {
                    u_i_ca = stopAndGoBestScore;
                    hasNoRecordYet = false;
                }
                break;
            case 5:
                lastButNotLeastScore = 0;
                lastButNotLeastTickMs = System.currentTimeMillis();
                if ((lastButNotLeastBestScore = k_ai_f[k_as_b[12]]) == 0) {
                    hasNoRecordYet = true;
                } else {
                    hasNoRecordYet = false;
                }
            case 6:
            default:
                break;
            case 7:
                u_i_cG = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var5 = u_i_cE = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints3 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                u_i_cF = var5 + ints3[raceVariantIndex[var0]][7];
                u_ai_ai = new int[3];

                for (int var7 = 0; var7 < u_ai_ai.length; var7++) {
                    var0 = 0;
                    int[][] ints4 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_ai[var7] = milliToFixed(ints4[raceVariantIndex[var0]][var7 + 1]);
                }
                break;
            case 8:
                u_i_cD = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var9 = u_i_cB = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints5 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                u_i_cC = var9 + ints5[raceVariantIndex[var0]][7];
                u_ai_ah = new int[3];

                for (int var11 = 0; var11 < u_ai_ah.length; var11++) {
                    var0 = 0;
                    int[][] ints6 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_ah[var11] = milliToFixed(ints6[raceVariantIndex[var0]][var11 + 1]);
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
        u_i_fg = 0;
        u_i_fh = -1;
        u_j_d = -1L;
        u_i_aD = 50 + (k_as_b[18] - 1) * 25;
        int var25 = GameEngine.FIXED_ONE * u_i_aD / 100;
        RaceEntity.u_i_aq = um_b_251(RaceEntity.u_i_ak, RaceEntity.u_i_al, var25);
        RaceEntity.u_i_ar = um_b_251(RaceEntity.u_i_am, RaceEntity.u_i_an, var25);
        RaceEntity.u_i_as = um_b_251(RaceEntity.u_i_ao, RaceEntity.u_i_ap, var25);
        km_aE_322(1);
        playerRacer.isActive = true;
        playerRacer.currentGear = 1;
        RaceEntity.u_i_F = 0;
        RaceEntity.k_i_X = 0;
        um_af_222();
        cameraPitch = 0;
        backgroundYawAccum = 0;
        backgroundPitchAccum = 0;
        u_z_M = false;
        raceStartPhase = 0;
        cameraYaw = 0;
        cameraYawExtra = 0;
        cameraLateral = playerRacer.lateralPosition;
        cameraProgress = 0;
        cameraSegment = 0;
        u_i_eV = 0;
        u_i_eX = 0;
        u_i_eY = 0;
        u_i_eQ = 0;
        randomizeSpeedLines();
        RaceEntity.um_c_277();
        RaceEntity.resetDustPuffs();
        um_ac_219();
        raceFrameCount = 0;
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
        u_z_aa = true;
        u_i_Y = 0;
        u_as_l = new short[segmentCount << 3];
        u_ab_p = new byte[segmentCount << 2];
        u_ab_o = new byte[segmentCount * 3];
        u_ai_ay = new int[128];
        u_ai_az = new int[64];
        um_b_274(false);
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
        um_U_54(0);
        AnimatedSprite sprite = u_aol_c[2];
        String text = GameEngine.um_b_244(30);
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
            k_ai_aP[var0] = 0;
            k_ab_m[var0] = 0;
            k_ab_n[var0] = 0;
        }
    }

    private static void um_s_412() {
        u_j_b = u_j_a = System.currentTimeMillis();
        u_i_bu = 0;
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
            u_i_bu++;
            int var3;
            if ((var3 = (int)(System.currentTimeMillis() - u_j_b)) <= 0) {
                var3 = 1;
            }

            int var4 = u_i_bu * 100000 / var3;
            if (u_z_v) {
                GameEngine.graphics.setColor(0);
                int screenWidth2 = DeviceConfig.screenWidth;
                int font = GameEngine.graphics.getFont().getHeight();
                int var7 = screenWidth2;
                GameEngine.um_c_295(GameEngine.graphics, 0, 0, var7, font);
                var7 = 16777215;
                GameEngine.graphics.setColor(var7);
                GameEngine.um_a_151(
                    "Fps:" + var2 / 100 + "." + var2 % 100 + " - Avg fps:" + var4 / 100 + "." + var4 % 100 + "seg:" + playerRacer.segmentIndex, 0, 0, 20
                );
            }

            u_j_a = System.currentTimeMillis();
        }
    }

    private static void um_u_418() {
        u_z_u = !u_z_u;
    }

    private static void um_v_421() {
        int var0 = u_i_bz;
        byte var1 = -1;
        u_i_by = var0 << 1;
        u_z_w = true;
        u_i_bx = var0;
    }

    private static boolean um_i_356() {
        if (u_z_w) {
            return u_i_by > u_i_bx;
        } else {
            return u_i_by > 0 ? u_i_by / u_i_bx % 2 == 0 : false;
        }
    }

    private static boolean um_g_341(int var0) {
        if ((u_i_by -= var0) < 0) {
            if (!u_z_w) {
                u_i_by = 0;
                return true;
            }

            u_i_by = u_i_by + (u_i_bx << 1);
        }

        return false;
    }

    private static void setScreenTitle(int var0) {
        u_str_b = GameEngine.um_b_244(var0);
        AnimatedSprite sprite = u_aol_c[0];
        String text = u_str_b;
        sprite.um_a_158(text, null);
    }

    private static void drawTitleBar() {
        if (u_str_c != u_str_b) {
            u_str_c = u_str_b;
        }

        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        int var0 = DeviceConfig.screenWidth >> 1;
        AnimatedSprite sprite = menuSprites[8];
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_163(graphics, 0, var0, 0, 0, 0, 0);
        u_aol_c[0].um_a_72(0);
        sprite = u_aol_c[0];
        String text = u_str_c;
        sprite.um_a_158(text, null);
        sprite = u_aol_c[0];
        int var4 = var0 + -4;
        String text2 = u_str_c;
        Graphics graphics2 = GameEngine.graphics;
        sprite.um_a_166(graphics2, text2, var4, 8, 17, true);
    }

    private static void um_a_203(int[] ints) {
        u_ai_y = ints;
        u_ai_z = new int[ints.length];

        for (int var1 = 0; var1 < u_ai_y.length; var1++) {
            AnimatedSprite sprite = u_aol_c[2];
            String text = GameEngine.um_b_244(u_ai_y[var1]);
            sprite.um_a_158(text, null);
            u_ai_z[var1] = AnimatedSprite.textWidth;
        }

        u_i_bA = DeviceConfig.screenWidth;
    }

    private static void um_x_427() {
        if (k_i_s < u_ai_y.length && k_i_s >= 0) {
            u_aol_c[2].um_a_72(1);
            AnimatedSprite sprite = u_aol_c[2];
            String text = GameEngine.um_b_244(u_ai_y[k_i_s]);
            sprite.um_a_158(text, null);
            sprite = u_aol_c[2];
            Graphics graphics = GameEngine.graphics;
            String text2 = GameEngine.um_b_244(u_ai_y[k_i_s]);
            int var4 = u_i_bB;
            int var5 = u_i_bA;
            String text3 = text2;
            Graphics g = graphics;
            sprite.um_a_166(g, text3, var5, var4, 0, true);
        }
    }

    private static void um_y_430() {
        if (k_i_s < u_ai_y.length && k_i_s >= 0) {
            if (-(u_i_bA -= 4) > u_ai_z[k_i_s]) {
                u_i_bA = DeviceConfig.screenWidth;
            }
        }
    }

    private static void setItemDescriptionTable(int[][] ints) {
        u_aai_c = ints;
        u_aai_d = new int[ints.length][];

        for (int var1 = 0; var1 < ints.length; var1++) {
            u_aai_d[var1] = new int[ints[var1].length];

            for (int var2 = 0; var2 < ints[var1].length; var2++) {
                AnimatedSprite sprite = u_aol_c[2];
                String text = GameEngine.um_b_244(ints[var1][var2]);
                sprite.um_a_158(text, null);
                u_aai_d[var1][var2] = AnimatedSprite.textWidth;
            }
        }

        u_i_bA = DeviceConfig.screenWidth;
    }

    private static void drawTableItemDescription(int var0, int var1) {
        GameEngine.graphics.setColor(0);
        GameEngine.graphics.fillRect(0, u_i_bB - 3, screenWidth, 3);
        u_aol_c[2].um_a_72(1);
        AnimatedSprite sprite = u_aol_c[2];
        String text = GameEngine.um_b_244(u_aai_c[0][var1]);
        sprite.um_a_158(text, null);
        sprite = u_aol_c[2];
        Graphics graphics = GameEngine.graphics;
        String text2 = GameEngine.um_b_244(u_aai_c[0][var1]);
        int var6 = u_i_bB;
        int var7 = u_i_bA;
        text = text2;
        Graphics g = graphics;
        sprite.um_a_166(g, text, var7, var6, 0, true);
    }

    private static void um_e_323(int var0, int var1) {
        if (-(u_i_bA -= 4) > u_aai_d[0][var1]) {
            u_i_bA = DeviceConfig.screenWidth;
        }
    }

    private static void um_z_433() {
        if ((k_i_o & 8) != 0) {
            GameEngine.um_j_363();
            GameEngine.um_a_147(u_str_l, 2);
            GameEngine.closePackStream();
            if (u_z_G) {
                um_b_262(u_aai_g[k_as_b[16]][u_i_bJ], true);
            } else if (u_i_bU > 0) {
                um_b_262(u_i_bU, false);
            }
        }

        GameEngine.um_a_144("/9");
        menuSprites[8] = null;
        um_a_120(8, true);
        AnimatedSprite sprite;
        (sprite = menuSprites[8]).um_a_81(0, 0, -1);
        um_b_249(8, 1);
        menuSprites[5] = null;
        um_a_120(5, true);
        if ((k_i_o & 2) != 0 || (k_i_o & 8) != 0) {
            unloadMenuSprite(10);
            um_a_120(10, false);
            int[] ints = AnimatedSprite.um_a_127(4, (int[])menuSprites[10].um_a_68(0));
            menuSprites[10].um_a_126(1, ints);
            menuSprites[10].paletteCount++;
        }

        GameEngine.closePackStream();
        u_ai_r = AnimatedSprite.sharedDecodeBuffer;
        if (u_aol_c[0] == null) {
            GameEngine.um_a_144("/4");
            u_aol_c[0] = loadSpriteImpl(0, 15, 255, true, true);
            short[] shorts = (short[])GameEngine.um_a_68(3);
            u_aol_c[0].um_a_215(shorts);
            GameEngine.closePackStream();
        }

        GameEngine.um_j_363();
        GameEngine.um_a_147(u_str_l, 1);
        u_str_d = GameEngine.um_b_244(0);
        u_str_e = GameEngine.um_b_244(1);
        GameEngine.closePackStream();
    }

    private static void um_b_263(int var0, int[] ints) {
        int var2 = ((u_z_am | GameEngine.hasJustResumed) ? 1 : 0);
        um_g_341(milliToFixed(GameEngine.k_i_fe));
        if (((var2) != 0)) {
            if (menuSprites[1] != null) {
                menuSprites[1].um_c_277();
                unloadMenuSprite(1);
            }

            if (menuSprites[2] != null) {
                menuSprites[2].um_c_277();
                unloadMenuSprite(2);
            }

            AnimatedSprite sprite = menuSprites[5];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[5];
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[8];
            int var5 = screenBottom - 48;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, screenCenterX2, var5, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[8];
            Graphics graphics2 = GameEngine.graphics;
            int var8 = screenCenterX + (menuSprites[8].um_f_330(6) >> 1) - 35;
            var5 = u_i_ct >> 1;
            screenCenterX2 = var8;
            graphics = graphics2;
            sprite.um_a_163(graphics, 6, screenCenterX2, var5, 0, 0, 0);
            if (gameState == 7) {
                return;
            }

            if (areCheatsEnabled) {
                sprite = u_aol_c[2];
                String text = "CHEAT ENABLED";
                graphics = GameEngine.graphics;
                sprite.um_a_166(graphics, text, 0, 0, 20, true);
            }

            var2 = var0;
            boolean var10;
            if (!(var10 = InGamePromotion.um_a_64()) && gameState == 6) {
                var2--;
            }

            var2 = 70 + (UIfc_z.u_i_d - UIfc_z.u_i_e * var2) / 2;
            screenCenterX2 = menuSprites[63].um_g_339(0);
            var5 = menuSprites[63].um_f_330(0);
            if (!u_z_B) {
                u_i_bE = 1;
            }

            u_i_bD--;

            for (int i = 0; i < var0 - (u_z_B ? 0 : u_i_bE - 1); i++) {
                u_aol_c[1].um_a_72(1);
                if (i == 1 && gameState == 6) {
                    if (!var10) {
                        continue;
                    }

                    u_aol_c[1].um_a_72(3);
                }

                if (i == k_i_s) {
                    u_aol_c[1].um_a_72(2 - (u_i_bF & 1));
                }

                int var12 = 10;
                if (!u_z_B) {
                    var12 = 10;
                    if (var10 && i == 1 && gameState == 6 && u_i_bE == 1 && u_z_as && um_i_356()) {
                        GameEngine.graphics.drawImage(u_aimage_b[5], 371, var2, 20);
                    }
                } else if (u_i_bF != 0) {
                    u_i_bD = 10;
                } else {
                    if (u_i_bD > 10) {
                        u_i_bD = 10;
                    }

                    if (i == var0 - u_i_bE) {
                        var12 = Math.max(u_i_bD, -360);
                    } else if (i > var0 - u_i_bE) {
                        var12 = 10;
                    } else {
                        var12 = -360;
                    }

                    if (u_i_bD <= -360 && u_i_bE > 1) {
                        u_i_bD = 10;
                        u_i_bE = Math.max(1, u_i_bE - 1);
                    }
                }

                sprite = menuSprites[63];
                var8 = i == k_i_s ? 0 : 1;
                int var13 = var2 + -22;
                int var14 = var12;
                int var15 = var8;
                Graphics graphics3 = GameEngine.graphics;
                sprite.um_a_163(graphics3, var15, var14, var13, 0, 0, 0);
                GameEngine.graphics.setClip(var12 + 10, 0, var5 - 20, DeviceConfig.screenHeight);
                u_z_E = false;
                if (i == k_i_s && !u_z_B) {
                    u_z_E = true;
                }

                String text2 = GameEngine.um_b_244(ints[i]);
                int var18 = var5 - 20;
                String text3 = text2;
                int var20;
                if (!u_z_C) {
                    var20 = 0;
                } else if (text3 == null) {
                    var20 = 0;
                } else {
                    if (u_z_E && (u_str_f == null || !text3.equals(u_str_f))) {
                        u_z_D = true;
                        u_str_f = text3;
                    }

                    AnimatedSprite sprite2 = u_aol_c[1];
                    String text4 = text3;
                    sprite2.um_a_158(text4, null);
                    var12 = AnimatedSprite.textWidth;
                    if (AnimatedSprite.textWidth <= var18) {
                        var20 = 0;
                    } else {
                        var18 = var12 - var18 >> 1;
                        var18 += 10;
                        if (!u_z_E) {
                            var20 = var18;
                        } else {
                            int var23 = menuSprites[63].um_f_330(0);
                            if (gameState == 33) {
                                var23 = menuSprites[63].um_f_330(2);
                            }

                            if (var23 > 20) {
                                var23 -= 20;
                            }

                            if (u_z_D) {
                                u_i_bG = var12;
                                u_z_D = false;
                            }

                            if (u_i_bG < 0 || u_i_bG > var12 + var23) {
                                u_i_bG = var12 + var23;
                            }

                            int var24;
                            var20 = var24 = var18 + (u_i_bG-- - var12);
                        }
                    }
                }

                var12 += var20;
                sprite = u_aol_c[1];
                graphics2 = GameEngine.graphics;
                String text5 = GameEngine.um_b_244(ints[i]);
                int var26 = var12 + (var5 >> 1);
                var14 = var2 + -22 + (screenCenterX2 >> 1);
                var15 = var26;
                String text6 = text5;
                Graphics g = graphics2;
                sprite.um_a_166(g, text6, var15, var14, 3, true);
                var2 += screenCenterX2;
                GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            }
        }
    }

    private static void updateTrackInfoLines() {
        if (u_astr_b == null) {
            u_astr_b = new String[2];
        }

        switch (selectedEventCategory) {
            case 1:
                formatTime(k_ai_d[k_as_a[0] * 3], true, true, false);
                u_astr_b[0] = GameEngine.um_b_244(174);
                u_astr_b[1] = numberBuffer.toString();
                return;
            case 2:
            case 3:
            default:
                byte var0 = 0;
                u_astr_b[0] = GameEngine.um_b_244(151 + raceEventType[var0]);
                u_astr_b[1] = "";
                return;
            case 4:
                formatTime(k_ai_e[k_as_a[0]], true, true, false);
                u_astr_b[0] = GameEngine.um_b_244(174);
                u_astr_b[1] = numberBuffer.toString();
                return;
            case 5:
                char var1 = GameEngine.um_b_244(176).toCharArray()[0];
                formatThousands(k_ai_f[k_as_a[0]], var1, false);
                u_astr_b[0] = GameEngine.um_b_244(175);
                u_astr_b[1] = numberBuffer.toString();
        }
    }

    private static void km_N_52(int var0) {
        if (var0 == 0) {
            u_i_bH = 0;
            u_i_bI = 0;
            if (selectedEventCategory == 0) {
                um_l_382(2);
                um_m_388(0);
                k_as_a[0] = k_as_b[12];
                k_as_a[1] = 2;
            } else {
                um_l_382(1);
                um_m_388(0);
                k_as_a[0] = k_as_b[12];
                k_as_b[18] = 1;
            }

            setScreenTitle(31);
            um_c_285(1, 2);
            u_z_am = true;
            um_Y_60();
            if (k_as_a[0] >= eventsByType[selectedEventCategory].length) {
                k_as_a[0] = 0;
            }

            raceTrackSlot[0] = eventsByType[selectedEventCategory][k_as_a[0]][0];
            raceTrackIndex[0] = eventsByType[selectedEventCategory][k_as_a[0]][0];
            raceVariantIndex[0] = eventsByType[selectedEventCategory][k_as_a[0]][1];
            raceThumbnailFrame[0] = 0;
            raceSecondaryImageFrame[0] = 0;
            updateTrackInfoLines();
            setItemDescriptionTable(u_aai_e);
        }

        if (var0 == 3) {
            k_as_b[12] = k_as_a[0];
            if (selectedEventCategory == 0) {
                k_as_b[13] = k_as_a[1];
            }
        }

        if (var0 == 1) {
            if (u_i_bH != 0) {
                return;
            }

            int var1 = 1;
            switch (k_i_s) {
                case 0:
                    var1 = eventsByType[selectedEventCategory].length;
                    break;
                case 1:
                    var1 = 5;
            }

            boolean var2;
            if (!(var2 = um_j_367(k_as_a[0]))) {
                um_e_323(0, k_as_a[0]);
            }

            int var3 = var2 ? 7 : 5;
            int var4 = var2 ? 7 : 5;
            um_c_285(var2 ? 1 : -1, 2);
            if ((handleMenuInputWithFlag(var1, var3, var4, false) || um_m_389(var1)) && var2) {
                byte var5 = 0;
                raceModeNames[0] = GameEngine.um_b_244(151 + raceEventType[var5]);
                var5 = 0;
                raceModeHints[0] = GameEngine.um_b_244(177 + raceEventType[var5]);
                isTutorialRace = true;
                if (selectedEventCategory == 0) {
                    um_a_78(2, 40);
                } else {
                    um_a_78(2, 41);
                }

                um_g_340(4);
            } else {
                if (raceTrackSlot[0] > eventsByType[selectedEventCategory][k_as_a[0]][0]) {
                    u_i_bI = -1;
                    if (raceTrackSlot[0] == eventsByType[selectedEventCategory].length - 1 && eventsByType[selectedEventCategory][k_as_a[0]][0] == 0) {
                        u_i_bI = 1;
                    }
                } else if (raceTrackSlot[0] < eventsByType[selectedEventCategory][k_as_a[0]][0]) {
                    u_i_bI = 1;
                    if (raceTrackSlot[0] == 0 && eventsByType[selectedEventCategory][k_as_a[0]][0] == eventsByType[selectedEventCategory].length - 1) {
                        u_i_bI = -1;
                    }
                }

                raceTrackSlot[0] = eventsByType[selectedEventCategory][k_as_a[0]][0];
                raceTrackIndex[0] = eventsByType[selectedEventCategory][k_as_a[0]][0];
                raceVariantIndex[0] = eventsByType[selectedEventCategory][k_as_a[0]][1];
                raceThumbnailFrame[0] = (byte)um_F_17(eventsByType[selectedEventCategory][k_as_a[0]][0]);
                raceSecondaryImageFrame[0] = (byte)um_G_20(eventsByType[selectedEventCategory][k_as_a[0]][0]);
                raceEventType[0] = (byte)selectedEventCategory;
                byte var6 = 0;
                int[][] ints = eventParams[raceTrackIndex[var6]];
                var6 = 0;
                var1 = ints[raceVariantIndex[var6]][4];
                var6 = 0;
                raceTrackNames[0] = GameEngine.um_b_244(trackNameTextIds[raceTrackIndex[var6]][var1]);
                updateTrackInfoLines();
                um_g_341(milliToFixed(GameEngine.k_i_fe));
            }
        }

        if (var0 == 2) {
            if (u_i_bI != 0) {
                if (u_i_bI == -1) {
                    if ((u_i_bH += 32) >= screenCenterX) {
                        u_i_bH = 0;
                        u_i_bI = 0;
                    }
                } else if (u_i_bI == 1 && (u_i_bH -= 32) <= -screenCenterX) {
                    u_i_bH = 0;
                    u_i_bI = 0;
                }
            }

            AnimatedSprite sprite = menuSprites[5];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[5];
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[8];
            int var10 = screenBottom - 48;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, screenCenterX2, var10, 0, 0, 0);
            byte var12 = 0;
            um_g_344(raceTrackIndex[var12], KIfc_m.k_i_b + 1, KIfc_m.k_i_c + 8, 10054707);
            var12 = 0;
            um_g_344(raceTrackIndex[var12], KIfc_m.k_i_b, KIfc_m.k_i_c + 2, 0);
            var12 = 0;
            um_g_344(raceTrackIndex[var12], KIfc_m.k_i_b, KIfc_m.k_i_c, um_j_367(k_as_a[0]) ? 16711680 : 9803157);
            screenCenterX2 = menuSprites[7].um_a_67(1);
            var10 = u_i_D / 2 % screenCenterX2;
            int var13 = KIfc_m.k_i_e;
            int var14 = KIfc_m.k_i_d;
            var0 = KIfc_m.k_i_f;
            sprite = menuSprites[7];
            Graphics graphics2 = GameEngine.graphics;
            int var16 = um_k_372() && u_i_eq == 1 ? var10 : 0;
            int var17 = var0;
            int var18 = var16;
            Graphics g = graphics2;
            sprite.um_a_164(g, 1, var18, var13, var0, 0, 0, 0);
            sprite = menuSprites[7];
            graphics2 = GameEngine.graphics;
            screenCenterX2 = um_k_372() && u_i_eq == 0 ? var10 : 0;
            graphics = graphics2;
            sprite.um_a_164(graphics, 0, screenCenterX2, var14, var17, 0, 0, 0);
            if (k_i_t > 1) {
                int var20 = KIfc_m.k_i_e;
                var14 = KIfc_m.k_i_d;
                var0 = KIfc_m.k_i_f + 245;
                sprite = menuSprites[7];
                graphics2 = GameEngine.graphics;
                var16 = um_k_372() && u_i_eq == 3 ? var10 : 0;
                var17 = var0;
                var18 = var20;
                int var21 = var16;
                Graphics g2 = graphics2;
                sprite.um_a_164(g2, 1, var21, var18, var17, 0, 0, 0);
                sprite = menuSprites[7];
                graphics2 = GameEngine.graphics;
                var16 = um_k_372() && u_i_eq == 2 ? var10 : 0;
                int var23 = var0;
                var10 = var14;
                screenCenterX2 = var16;
                graphics = graphics2;
                sprite.um_a_164(graphics, 0, screenCenterX2, var10, var23, 0, 0, 0);
            }

            if (!um_j_367(k_as_a[0])) {
                drawTableItemDescription(0, k_as_a[0]);
            }

            var0 = eventsByType[selectedEventCategory].length;
            var12 = 0;
            byte var24;
            screenCenterX2 = ((var24 = raceTrackIndex[var12]) - 1 + var0) % var0;
            var10 = (var24 + 1 + var0) % var0;
            var14 = (screenCenterX2 - 1 + var0) % var0;
            var0 = (var10 + 1 + var0) % var0;
            int var25 = u_aol_c[0].um_d_297();
            GameEngine.setTranslucentFillColor(-1157627904);
            u_aol_c[1].um_a_72(3);
            u_aol_c[2].um_a_72(1);
            if (selectedEventCategory != 0) {
                if (selectedEventCategory != 1 && selectedEventCategory != 4 && selectedEventCategory != 5) {
                    sprite = u_aol_c[2];
                    String text = u_astr_b[0];
                    int var27 = screenCenterX + -4;
                    int var28 = KIfc_m.k_i_f + 75;
                    int var29 = var27;
                    String text2 = text;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_166(graphics3, text2, var29, var28, 17, true);
                } else {
                    sprite = u_aol_c[2];
                    String text3 = u_astr_b[0] + " " + u_astr_b[1];
                    int var33 = screenCenterX + -4;
                    int var34 = KIfc_m.k_i_f + 75;
                    int var35 = var33;
                    String text4 = text3;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.um_a_166(graphics4, text4, var35, var34, 17, true);
                }
            } else {
                u_aol_c[1].um_a_72(3);
                sprite = u_aol_c[1];
                graphics2 = GameEngine.graphics;
                String text5 = GameEngine.um_b_244(50) + (k_as_a[1] + 1);
                int var39 = screenCenterX + -4;
                int var40 = KIfc_m.k_i_f + 245 - (var25 >> 1);
                int var41 = var39;
                String text6 = text5;
                Graphics g3 = graphics2;
                sprite.um_a_166(g3, text6, var41, var40, 17, true);
            }

            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 48, DeviceConfig.screenWidth, 32);
            sprite = u_aol_c[1];
            var12 = 0;
            String text7 = raceTrackNames[var12];
            int var45 = screenCenterX + -4;
            String text8 = text7;
            Graphics graphics5 = GameEngine.graphics;
            sprite.um_a_166(graphics5, text8, var45, 49, 17, true);
            boolean var48 = um_j_367(var14);
            boolean var49 = um_j_367(screenCenterX2);
            boolean var50 = um_j_367(var24);
            boolean var51 = um_j_367(var10);
            int var52 = ((um_j_367(var0)) ? 1 : 0);
            if (u_i_bH == 0) {
                if (!var49) {
                    sprite = menuSprites[10];
                    var52 = KIfc_m.k_i_p + 144;
                    int var53 = screenCenterX2;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.um_a_163(graphics6, var53, var52, 265, 0, 0, 0);
                }

                if (!var50) {
                    sprite = menuSprites[10];
                    var52 = KIfc_m.k_i_q + 144;
                    byte var55 = var24;
                    Graphics graphics7 = GameEngine.graphics;
                    sprite.um_a_163(graphics7, var55, var52, 265, 0, 0, 0);
                }

                if (!var51) {
                    sprite = menuSprites[10];
                    var52 = KIfc_m.k_i_r + 144;
                    int var57 = var10;
                    Graphics graphics8 = GameEngine.graphics;
                    sprite.um_a_163(graphics8, var57, var52, 265, 0, 0, 0);
                }

                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 263, DeviceConfig.screenWidth, 72);
                if (var49) {
                    sprite = menuSprites[10];
                    int var59 = KIfc_m.k_i_p + 144;
                    var14 = screenCenterX2;
                    Graphics graphics9 = GameEngine.graphics;
                    sprite.um_a_163(graphics9, var14, var59, 265, 0, 0, 0);
                }

                if (var50) {
                    sprite = menuSprites[10];
                    int var61 = KIfc_m.k_i_q + 144;
                    byte var62 = var24;
                    graphics = GameEngine.graphics;
                    sprite.um_a_163(graphics, var62, var61, 265, 0, 0, 0);
                }

                if (var51) {
                    sprite = menuSprites[10];
                    int var63 = KIfc_m.k_i_r + 144;
                    int var64 = var10;
                    Graphics graphics10 = GameEngine.graphics;
                    sprite.um_a_163(graphics10, var64, var63, 265, 0, 0, 0);
                }
            } else {
                if (u_i_bI == -1) {
                    if (!var49) {
                        sprite = menuSprites[10];
                        int var66 = -472 + u_i_bH;
                        int var67 = screenCenterX2;
                        Graphics graphics11 = GameEngine.graphics;
                        sprite.um_a_163(graphics11, var67, var66, 265, 0, 0, 0);
                    }

                    if (!var50) {
                        sprite = menuSprites[10];
                        int var69 = KIfc_m.k_i_p + 144 + u_i_bH;
                        byte var70 = var24;
                        Graphics graphics12 = GameEngine.graphics;
                        sprite.um_a_163(graphics12, var70, var69, 265, 0, 0, 0);
                    }

                    if (!var51) {
                        sprite = menuSprites[10];
                        int var72 = KIfc_m.k_i_q + 144 + u_i_bH;
                        int var73 = var10;
                        Graphics graphics13 = GameEngine.graphics;
                        sprite.um_a_163(graphics13, var73, var72, 265, 0, 0, 0);
                    }

                    if ((var52 == 0)) {
                        sprite = menuSprites[10];
                        int var75 = KIfc_m.k_i_r + 144 + u_i_bH;
                        int var76 = var0;
                        Graphics graphics14 = GameEngine.graphics;
                        sprite.um_a_163(graphics14, var76, var75, 265, 0, 0, 0);
                    }
                } else if (u_i_bI == 1) {
                    if (!var48) {
                        sprite = menuSprites[10];
                        int var78 = KIfc_m.k_i_p + 144 + u_i_bH;
                        int var79 = var14;
                        Graphics graphics15 = GameEngine.graphics;
                        sprite.um_a_163(graphics15, var79, var78, 265, 0, 0, 0);
                    }

                    if (!var49) {
                        sprite = menuSprites[10];
                        int var81 = KIfc_m.k_i_q + 144 + u_i_bH;
                        int var82 = screenCenterX2;
                        Graphics graphics16 = GameEngine.graphics;
                        sprite.um_a_163(graphics16, var82, var81, 265, 0, 0, 0);
                    }

                    if (!var50) {
                        sprite = menuSprites[10];
                        int var84 = KIfc_m.k_i_r + 144 + u_i_bH;
                        byte var85 = var24;
                        Graphics graphics17 = GameEngine.graphics;
                        sprite.um_a_163(graphics17, var85, var84, 265, 0, 0, 0);
                    }

                    if (!var51) {
                        sprite = menuSprites[10];
                        int var87 = KIfc_m.k_i_s + 144 + u_i_bH;
                        int var88 = var10;
                        Graphics graphics18 = GameEngine.graphics;
                        sprite.um_a_163(graphics18, var88, var87, 265, 0, 0, 0);
                    }
                }

                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 263, DeviceConfig.screenWidth, 72);
                if (u_i_bI == -1) {
                    if (var49) {
                        sprite = menuSprites[10];
                        int var90 = -472 + u_i_bH;
                        int var91 = screenCenterX2;
                        Graphics graphics19 = GameEngine.graphics;
                        sprite.um_a_163(graphics19, var91, var90, 265, 0, 0, 0);
                    }

                    if (var50) {
                        sprite = menuSprites[10];
                        int var93 = KIfc_m.k_i_p + 144 + u_i_bH;
                        byte var94 = var24;
                        Graphics graphics20 = GameEngine.graphics;
                        sprite.um_a_163(graphics20, var94, var93, 265, 0, 0, 0);
                    }

                    if (var51) {
                        sprite = menuSprites[10];
                        int var96 = KIfc_m.k_i_q + 144 + u_i_bH;
                        int var97 = var10;
                        Graphics graphics21 = GameEngine.graphics;
                        sprite.um_a_163(graphics21, var97, var96, 265, 0, 0, 0);
                    }

                    if (((var52) != 0)) {
                        sprite = menuSprites[10];
                        int var99 = KIfc_m.k_i_r + 144 + u_i_bH;
                        int var100 = var0;
                        Graphics graphics22 = GameEngine.graphics;
                        sprite.um_a_163(graphics22, var100, var99, 265, 0, 0, 0);
                    }
                } else if (u_i_bI == 1) {
                    if (var48) {
                        sprite = menuSprites[10];
                        int var102 = KIfc_m.k_i_p + 144 + u_i_bH;
                        int var103 = var14;
                        Graphics graphics23 = GameEngine.graphics;
                        sprite.um_a_163(graphics23, var103, var102, 265, 0, 0, 0);
                    }

                    if (var49) {
                        sprite = menuSprites[10];
                        int var105 = KIfc_m.k_i_q + 144 + u_i_bH;
                        int var106 = screenCenterX2;
                        Graphics graphics24 = GameEngine.graphics;
                        sprite.um_a_163(graphics24, var106, var105, 265, 0, 0, 0);
                    }

                    if (var50) {
                        sprite = menuSprites[10];
                        int var108 = KIfc_m.k_i_r + 144 + u_i_bH;
                        byte var109 = var24;
                        Graphics graphics25 = GameEngine.graphics;
                        sprite.um_a_163(graphics25, var109, var108, 265, 0, 0, 0);
                    }

                    if (var51) {
                        sprite = menuSprites[10];
                        int var111 = KIfc_m.k_i_s + 144 + u_i_bH;
                        int var112 = var10;
                        Graphics graphics26 = GameEngine.graphics;
                        sprite.um_a_163(graphics26, var112, var111, 265, 0, 0, 0);
                    }
                }
            }

            if (um_i_356() && um_j_367(k_as_a[0])) {
                sprite = u_aol_c[2];
                graphics2 = GameEngine.graphics;
                String text9 = GameEngine.um_b_244(22);
                int var115 = DeviceConfig.screenWidth >> 1;
                int var116 = DeviceConfig.screenHeight - 35;
                int var117 = var115;
                String text10 = text9;
                Graphics g4 = graphics2;
                sprite.um_a_166(g4, text10, var117, var116, 3, true);
            }
        }
    }

    private static void um_B_4() {
        int var0 = um_h_345();
        GameEngine.setTranslucentFillColor(-872415232);
        int var1 = ((um_i_359(k_i_s)) ? 1 : 0);

        for (int var2 = 0; var2 < var0; var2++) {
            int var3 = 45 + var2 % 3 * 131;
            int var4 = KIfc_m.u_i_g + var2 / 3 * 105;
            if (var2 == k_i_s) {
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(var3 - 2, var4 - 2, 65, 65);
                GameEngine.graphics.setColor(16711680);
                GameEngine.graphics.fillRect(var3 + 7, var4 + 7, 65, 65);
            }

            if (var2 != u_i_bO || (var1 == 0)) {
                AnimatedSprite sprite = menuSprites[61];
                int var6 = var4;
                int var7 = var3;
                int var8 = var2;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_163(graphics, var8, var7, var6, 0, 0, 0);
            }

            if (!um_i_359(var2)) {
                GameEngine.setTranslucentFillColor(-1879048192);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var3 + 2, var4 + 2, 65, 65);
            }
        }

        int var10 = 45 + u_i_bO % 3 * 131;
        int var11 = KIfc_m.u_i_g + u_i_bO / 3 * 105;
        if (((var1) != 0)) {
            switch (u_b_b) {
                case 1:
                case 2:
                    AnimatedSprite sprite2 = menuSprites[61];
                    int var13 = var11;
                    int var14 = var10;
                    var11 = u_i_bO;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_163(graphics2, var11, var14, var13, 0, 0, 0);
                    break;
                case 3:
                case 4:
                    AnimatedSprite sprite3 = menuSprites[61];
                    int var17 = u_i_bO + var0;
                    int var18 = var10 - 10;
                    int var19 = var11 - 8;
                    int var20 = var18;
                    var11 = var17;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite3.um_a_163(graphics3, var11, var20, var19, 0, 0, 0);
                    break;
                case 5:
                case 6:
                    AnimatedSprite sprite4 = menuSprites[61];
                    int var23 = u_i_bO + var0;
                    int var24 = var10 - 6;
                    int var25 = var11 - 8;
                    int var26 = var24;
                    var11 = var23;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite4.um_a_163(graphics4, var11, var26, var25, 0, 0, 0);
                    break;
                default:
                    AnimatedSprite sprite5 = menuSprites[61];
                    int var29 = u_i_bO + var0;
                    int var30 = var10 - 8;
                    int var31 = var11 - 8;
                    int var32 = var30;
                    var11 = var29;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite5.um_a_163(graphics5, var11, var32, var31, 0, 0, 0);
            }
        }

        String text = GameEngine.um_b_244(getDriverNameTextId(u_i_bN));
        u_str_g = GameEngine.um_b_244(getDriverNameTextId(u_i_bO));
        AnimatedSprite sprite6 = u_aol_c[0];
        String text2 = text;
        sprite6.um_a_158(text2, null);
        menuSprites[8].um_g_339(1);
        menuSprites[8].um_f_330(1);
        sprite6 = menuSprites[8];
        int var37 = KIfc_m.u_i_h;
        int screenWidth2 = DeviceConfig.screenWidth;
        Graphics graphics6 = GameEngine.graphics;
        sprite6.um_a_163(graphics6, 1, screenWidth2, var37, 1, 0, 0);
        u_aol_c[1].um_a_72(1);
        sprite6 = u_aol_c[1];
        Graphics graphics7 = GameEngine.graphics;
        int var41 = DeviceConfig.screenWidth - (menuSprites[8].um_f_330(1) >> 1);
        var37 = KIfc_m.u_i_h + 2;
        screenWidth2 = var41;
        String text3 = text;
        Graphics g = graphics7;
        sprite6.um_a_166(g, text3, screenWidth2, var37, 17, true);
        if (u_i_bH == 0) {
            u_b_b = 0;
            screenWidth2 = getDriverPortraitSpriteId(u_i_bO);
            menuSprites[screenWidth2].um_a_72(((var1) != 0) ? 0 : 1);
            sprite6 = menuSprites[screenWidth2];
            Graphics graphics8 = GameEngine.graphics;
            sprite6.um_a_163(graphics8, 0, 500, 300, 0, 0, 0);
        } else {
            u_b_b++;
            screenWidth2 = u_i_bI * DeviceConfig.screenWidth * (300 - u_i_bH) / 300;
            var0 = u_i_bI * (DeviceConfig.screenWidth >> 4) * u_i_bH / 300;
            menuSprites[getDriverPortraitSpriteId(u_i_bN)].um_a_72(um_i_359(u_i_bN) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(u_i_bN)];
            screenWidth2 = 500 - screenWidth2;
            Graphics graphics9 = GameEngine.graphics;
            sprite6.um_a_163(graphics9, 0, screenWidth2, 300, 0, 0, 0);
            menuSprites[getDriverPortraitSpriteId(u_i_bO)].um_a_72(((var1) != 0) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(u_i_bO)];
            var10 = var0 + 500;
            Graphics graphics10 = GameEngine.graphics;
            sprite6.um_a_163(graphics10, 0, var10, 300, 0, 0, 0);
        }

        int var47 = 370;
        var47 = (short)150;
        u_aol_c[2].um_a_72(1);
        sprite6 = u_aol_c[2];
        graphics7 = GameEngine.graphics;
        String text4 = GameEngine.um_b_244(189);
        Graphics g2 = graphics7;
        sprite6.um_a_166(g2, text4, 150, 370, 40, true);
        sprite6 = u_aol_c[2];
        graphics7 = GameEngine.graphics;
        String text5 = GameEngine.um_b_244(187);
        Graphics g3 = graphics7;
        sprite6.um_a_166(g3, text5, 150, 390, 40, true);
        sprite6 = u_aol_c[2];
        graphics7 = GameEngine.graphics;
        String text6 = GameEngine.um_b_244(188);
        Graphics g4 = graphics7;
        sprite6.um_a_166(g4, text6, 150, 410, 40, true);
        var47 = u_i_bO * 3;
        var1 = u_ai_ax[var47] * 46 / 9 * (300 - u_i_bH) / 300;
        var10 = u_ai_ax[var47 + 1] * 46 / 9 * (300 - u_i_bH) / 300;
        var11 = u_ai_ax[var47 + 2] * 46 / 9 * (300 - u_i_bH) / 300;
        sprite6 = menuSprites[8];
        Graphics graphics11 = GameEngine.graphics;
        sprite6.um_a_163(graphics11, 2, 155, 358, 0, 0, 0);
        sprite6 = menuSprites[8];
        Graphics graphics12 = GameEngine.graphics;
        sprite6.um_a_163(graphics12, 2, 155, 378, 0, 0, 0);
        sprite6 = menuSprites[8];
        Graphics graphics13 = GameEngine.graphics;
        sprite6.um_a_163(graphics13, 2, 155, 398, 0, 0, 0);
        GameEngine.graphics.setClip(155, 358, var1, 12);
        sprite6 = menuSprites[8];
        int var57 = 3 + (u_ai_ax[var47] >= 5 ? 1 : 0);
        Graphics graphics14 = GameEngine.graphics;
        sprite6.um_a_163(graphics14, var57, 155, 358, 0, 0, 0);
        GameEngine.graphics.setClip(155, 378, var10, 12);
        sprite6 = menuSprites[8];
        int var59 = 3 + (u_ai_ax[var47 + 1] >= 5 ? 1 : 0);
        Graphics graphics15 = GameEngine.graphics;
        sprite6.um_a_163(graphics15, var59, 155, 378, 0, 0, 0);
        GameEngine.graphics.setClip(155, 398, var11, 12);
        sprite6 = menuSprites[8];
        int var61 = 3 + (u_ai_ax[var47 + 2] >= 5 ? 1 : 0);
        Graphics graphics16 = GameEngine.graphics;
        sprite6.um_a_163(graphics16, var61, 155, 398, 0, 0, 0);
        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        sprite6 = menuSprites[8];
        int var63 = var1 + 155;
        Graphics graphics17 = GameEngine.graphics;
        sprite6.um_a_163(graphics17, 5, var63, 358, 0, 0, 0);
        sprite6 = menuSprites[8];
        int var65 = var10 + 155;
        Graphics graphics18 = GameEngine.graphics;
        sprite6.um_a_163(graphics18, 5, var65, 378, 0, 0, 0);
        sprite6 = menuSprites[8];
        int var67 = var11 + 155;
        Graphics graphics19 = GameEngine.graphics;
        sprite6.um_a_163(graphics19, 5, var67, 398, 0, 0, 0);
    }

    private static void um_s_414(int var0) {
        if (var0 == 0) {
            um_l_382(3);
            um_m_388(k_as_b[18]);
            setScreenTitle(46);
            um_c_285(1, 2);
            um_a_203(u_ai_N);
            u_z_am = true;
            k_i_s = -1;
        }

        if (var0 == 3) {
            k_as_b[18] = (short)k_i_s;
        }

        if (var0 == 1) {
            int var1;
            int var2 = (((var1 = ((um_k_375(k_i_s)) ? 1 : 0)) != 0)) ? 7 : 5;
            int var3 = ((var1) != 0) ? 7 : 5;
            um_c_285(((var1) != 0) ? 1 : -1, 2);
            var1 = (byte)3;
            var1 = 3;
            Object obj = null;
            obj = new int[var1][4];
            var1--;

            while (var1 >= 0) {
                int var5 = 77 + var1 * 4 + var1 * 240;
                int var6 = 70 + var1 * 20;
                int var7 = menuSprites[11].um_f_330(var1);
                int var8 = menuSprites[11].um_g_339(var1);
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
                        if (um_b_275(ints[var11])) {
                            u_z_z = true;
                            k_i_s = var11;
                            u_z_am = true;
                        }

                        if (um_a_204(ints[var11])) {
                            u_z_z = true;
                            k_i_s = var11;
                            u_z_am = true;
                            var9 = true;
                            break label92;
                        }
                    }
                }

                var9 = false;
            }

            boolean var12 = var9;
            if (!um_k_375(k_i_s)) {
                var12 = false;
            }

            if ((handleMenuInputWithFlag(1, var2, var3, true) || var12) && u_ai_M[k_i_s] != -1) {
                um_g_340(u_ai_M[k_i_s]);
            }

            if (GameEngine.isKeyJustPressed(19)) {
                um_l_379();
                um_l_379();
                um_g_340(17);
            }

            um_y_430();
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[5];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[5];
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[8];
            int var15 = screenBottom - 48;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, screenCenterX2, var15, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[8];
            var15 = u_i_ct;
            screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 6, screenCenterX2, var15, 0, 0, 0);

            for (int var17 = 2; var17 >= 0; var17--) {
                if (um_k_375(var17)) {
                    menuSprites[11].um_a_72(0);
                } else {
                    menuSprites[11].um_a_72(1);
                }

                int var18 = 77 + var17 * 4 + var17 * 240;
                screenCenterX2 = 70 + var17 * 20;
                sprite = menuSprites[11];
                int var19 = screenCenterX2;
                int var20 = var18;
                int var21 = var17;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_163(graphics2, var21, var20, var19, 0, 0, 0);
                if (var17 == k_i_s) {
                    sprite = menuSprites[11];
                    int var23 = 3 + u_i_D % 6;
                    var21 = screenCenterX2;
                    int var24 = var18;
                    var15 = var23;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_163(graphics3, var15, var24, var21, 0, 0, 0);
                }
            }

            if (!um_k_375(k_i_s)) {
                um_x_427();
            }
        }
    }

    private static void um_b_262(int var0, boolean param1) { int var1 = param1 ? 1 : 0;
        selectedEventCategory = 0;
        um_Y_60();
        RaceEffects.um_f_328();
        raceTrackSlot[0] = (byte)var0;
        raceTrackIndex[0] = (byte)var0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        if (((var1) != 0)) {
            raceModeNames[0] = GameEngine.um_b_244(199);
        } else {
            var1 = 0;
            raceModeNames[0] = GameEngine.um_b_244(151 + raceEventType[var1]);
        }

        var1 = 0;
        raceModeHints[0] = GameEngine.um_b_244(177 + raceEventType[var1]);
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
        raceTrackNames[0] = GameEngine.um_b_244(trackNameTextIds[raceTrackIndex[var1]][var0]);
        GameEngine.um_b_244(174);
        u_str_h = GameEngine.um_b_244(263 + GameEngine.randomRange(0, 7));
    }

    private static void km_S_67(int var0) {
        if (var0 == 0) {
            um_l_382(1);

            for (int var1 = 0; var1 < u_ai_Q.length; var1++) {
                u_ai_Q[var1] = 0;
                u_ai_P[var1] = 0;
            }

            u_z_H = false;
            um_m_388(0);
            k_as_a[0] = k_as_b[16];
            setScreenTitle(199);
            um_c_285(1, 2);
            setItemDescriptionTable(u_aai_f);
            um_v_421();
            u_z_am = true;
            u_i_bM = k_as_b[16];
            u_i_bL = 100;
        }

        if (var0 == 3) {
            k_as_b[16] = k_as_a[0];
        }

        if (var0 == 1) {
            int var2 = 1;
            switch (k_i_s) {
                case 0:
                    var2 = u_ai_O.length;
                default:
                    boolean var3 = um_d_307(k_as_a[0], k_as_b[18]);
                    um_e_323(0, k_as_a[0]);
                    um_g_341(milliToFixed(GameEngine.k_i_fe));
                    um_c_285(var3 ? 1 : -1, 2);
                    int var4 = var3 ? 7 : 5;
                    int var5 = var3 ? 7 : 5;
                    if ((u_i_bL += 30) >= 100) {
                        if (u_z_B) {
                            u_z_G = true;
                            u_i_bJ = 0;
                            um_b_262(u_aai_g[k_as_a[0]][u_i_bJ], u_z_G);
                            if (selectedEventCategory == 0) {
                                um_a_78(2, 40);
                            } else {
                                um_a_78(2, 41);
                            }

                            um_g_340(4);
                        } else {
                            u_i_bM = k_as_a[0];
                        }
                    }

                    if (handleMenuInputWithFlag(var2, var4, var5, false) || um_m_389(var2) && var3) {
                        u_z_B = true;
                    }
            }
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[5];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[5];
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[8];
            int var8 = screenBottom - 48;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, screenCenterX2, var8, 0, 0, 0);
            screenCenterX2 = u_i_bM;
            int var10 = ((var8 = cupMedalFlags[screenCenterX2] >> k_as_b[18] * 3) & 1) + ((var8 & 2) >> 1) + ((var8 & 4) >> 2);
            var0 = (DeviceConfig.screenWidth >> 1) - (var10 * KIfc_m.u_i_p + (var10 - 1) * KIfc_m.u_i_q >> 1);

            for (int var11 = 0; var11 < var10; var11++) {
                if ((var8 & 4) != 0) {
                    sprite = menuSprites[14];
                    int var12 = var0 + var11 * KIfc_m.u_i_p + var11 * KIfc_m.u_i_q;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite.um_a_163(graphics2, 8, var12, 257, 0, 0, 0);
                    var8 &= -5;
                } else if ((var8 & 2) != 0) {
                    sprite = menuSprites[14];
                    int var14 = var0 + var11 * KIfc_m.u_i_p + var11 * KIfc_m.u_i_q;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_163(graphics3, 7, var14, 257, 0, 0, 0);
                    var8 &= -3;
                } else if ((var8 & 1) != 0) {
                    sprite = menuSprites[14];
                    int var16 = var0 + var11 * KIfc_m.u_i_p + var11 * KIfc_m.u_i_q;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.um_a_163(graphics4, 6, var16, 257, 0, 0, 0);
                    var8 &= -2;
                }
            }

            if (var10 == 0) {
                menuSprites[10].um_a_72(1);
            }

            sprite = menuSprites[10];
            int var18 = screenCenterX2 + 6;
            int var19 = DeviceConfig.screenWidth >> 1;
            var8 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, var8, var19, 250, 0, 0, 0);
            if (var10 == 0) {
                menuSprites[10].um_a_72(0);
            }

            int var20 = menuSprites[7].um_a_67(1);
            var0 = u_i_D / 2 % var20;
            sprite = menuSprites[7];
            Graphics graphics5 = GameEngine.graphics;
            var18 = um_k_372() && u_i_eq == 1 ? var0 : 0;
            int var22 = KIfc_m.k_i_f + 80;
            var19 = KIfc_m.k_i_e;
            var10 = var18;
            Graphics g = graphics5;
            sprite.um_a_164(g, 1, var10, var19, var22, 0, 0, 0);
            sprite = menuSprites[7];
            graphics5 = GameEngine.graphics;
            var18 = um_k_372() && u_i_eq == 0 ? var0 : 0;
            var19 = KIfc_m.k_i_f + 80;
            var10 = KIfc_m.k_i_d;
            var8 = var18;
            graphics = graphics5;
            sprite.um_a_164(graphics, 0, var8, var10, var19, 0, 0, 0);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 48, DeviceConfig.screenWidth, 32);
            sprite = u_aol_c[1];
            graphics5 = GameEngine.graphics;
            String text = GameEngine.um_b_244(u_ai_O[u_i_bM]);
            int var25 = screenCenterX + -4;
            String text2 = text;
            Graphics g2 = graphics5;
            sprite.um_a_166(g2, text2, var25, 49, 17, true);
            var0 = (var0 = DeviceConfig.screenWidth >> 1) - 71;
            int var28 = KIfc_m.u_i_o;
            sprite = menuSprites[10];
            var18 = u_aai_g[screenCenterX2][0];
            int var29 = var0 - 142;
            int var30 = var28;
            var22 = var29;
            var19 = var18;
            Graphics graphics6 = GameEngine.graphics;
            sprite.um_a_163(graphics6, var19, var22, var30, 0, 0, 0);
            sprite = menuSprites[10];
            var18 = u_aai_g[screenCenterX2][1];
            var30 = var28;
            var22 = var0;
            var19 = var18;
            Graphics graphics7 = GameEngine.graphics;
            sprite.um_a_163(graphics7, var19, var22, var30, 0, 0, 0);
            sprite = menuSprites[10];
            var18 = u_aai_g[screenCenterX2][2];
            var29 = var0 + 142;
            var10 = var28;
            var8 = var29;
            screenCenterX2 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, screenCenterX2, var8, var10, 0, 0, 0);
            int screenHeight2 = DeviceConfig.screenHeight;
            var0 = DeviceConfig.screenWidth;
            GameEngine.um_b_271(GameEngine.graphics, 0, 0, var0, screenHeight2);
            boolean var34;
            if (!(var34 = um_d_307(k_as_a[0], k_as_a[18]))) {
                sprite = menuSprites[60];
                var8 = screenCenterX;
                Graphics graphics8 = GameEngine.graphics;
                sprite.um_a_163(graphics8, 0, var8, 205, 0, 0, 0);
                drawTableItemDescription(0, k_as_a[0]);
            }

            short var36 = k_as_b[18];
            int var37 = u_i_bM;
            if ((newCupFlags & 1 << var37 + var36 * u_ai_O.length) != 0 && um_i_356()) {
                Image image = u_aimage_b[5];
                screenCenterX2 = KIfc_r.k_i_fk;
                Image image2 = image;
                GameEngine.um_a_169(GameEngine.graphics, image2, screenCenterX2, 200, 20);
            }

            if (um_i_356() && var34) {
                sprite = u_aol_c[2];
                graphics5 = GameEngine.graphics;
                String text3 = GameEngine.um_b_244(22);
                var29 = DeviceConfig.screenWidth >> 1;
                int var41 = DeviceConfig.screenHeight - 35;
                int var42 = var29;
                String text4 = text3;
                Graphics g3 = graphics5;
                sprite.um_a_166(g3, text4, var42, var41, 3, true);
            }

            if (var34) {
                um_m_389(1);
            }
        }
    }

    private static void km_T_70(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 2;
            if (um_k_375(3)) {
                var1 = 3;
            }

            um_l_382(var1);
            um_m_388(k_as_b[30]);
            setScreenTitle(33);
            um_c_285(1, 2);
            u_z_am = true;
            u_z_z = false;
        }

        if (var0 == 3) {
            saveGameData();
        }

        if (var0 == 1 && um_a_105(1, 7, 7, false, k_i_s == 0, false)) {
            switch (k_i_s) {
                case 0:
                    boolean var2;
                    if (!(k_z_g = var2 = !k_z_g)) {
                        showOnDisplay();
                    } else {
                        boolean var3 = false;
                        byte var4 = 5;
                        var2 = false;
                        um_a_109(0, var4, var3, 0);
                    }
                    break;
                case 1:
                    um_a_109(0, 21, false, 0);
                    boolean var5;
                    if (isVibrationEnabled = var5 = !isVibrationEnabled) {
                        GameEngine.um_c_282(100);
                    }
                    break;
                case 2:
                    um_a_109(0, 21, false, 0);
                    um_g_340(10);
            }
        }

        if (var0 == 2 && u_z_am) {
            AnimatedSprite sprite = menuSprites[5];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[5];
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[8];
            int var8 = screenBottom - 48;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, screenCenterX2, var8, 0, 0, 0);
            int[] ints = new int[4];
            menuSprites[3].um_a_112(0, 0, ints, 0);
            var0 = DeviceConfig.screenWidth >> 1;
            int var11 = u_ai_S.length - 1;
            if (um_k_375(3)) {
                var11 = u_ai_S.length;
            }

            var8 = menuSprites[63].um_g_339(3);
            int var12 = menuSprites[63].um_f_330(3);
            screenCenterX2 = 0 + (DeviceConfig.screenHeight - var8 * var11 >> 1);

            for (int var13 = 0; var13 < var11; var13++) {
                u_aol_c[1].um_a_72(1);
                if (var13 == k_i_s && u_z_z) {
                    sprite = menuSprites[63];
                    int var14 = var0 - (var12 >> 1);
                    int var15 = screenCenterX2 + var8 * var13;
                    int var16 = var14;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite.um_a_163(graphics2, 2, var16, var15, 0, 0, 0);
                    u_aol_c[1].um_a_72(2);
                } else {
                    sprite = menuSprites[63];
                    int var18 = var0 - (var12 >> 1);
                    int var19 = screenCenterX2 + var8 * var13;
                    int var20 = var18;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_163(graphics3, 3, var20, var19, 0, 0, 0);
                }

                sprite = u_aol_c[1];
                Graphics graphics4 = GameEngine.graphics;
                String text = GameEngine.um_b_244(u_ai_S[var13]);
                int var24 = var0 - (var13 == 2 ? 0 : var12 >> 3);
                int var25 = screenCenterX2 + var13 * var8 + (var8 >> 1);
                int var26 = var24;
                String text2 = text;
                Graphics g = graphics4;
                sprite.um_a_166(g, text2, var26, var25, 3, true);
                switch (var13) {
                    case 0:
                        sprite = u_aol_c[1];
                        graphics4 = GameEngine.graphics;
                        text = GameEngine.um_b_244(k_z_g ? 19 : 20);
                        var24 = var0 + (var12 >> 2) + (var12 >> 4);
                        var25 = screenCenterX2 + var13 * var8 + (var8 >> 1);
                        var26 = var24;
                        text2 = text;
                        g = graphics4;
                        sprite.um_a_166(g, text2, var26, var25, 3, true);
                        break;
                    case 1:
                        sprite = u_aol_c[1];
                        graphics4 = GameEngine.graphics;
                        text = GameEngine.um_b_244(isVibrationEnabled ? 19 : 20);
                        var24 = var0 + (var12 >> 2) + (var12 >> 4);
                        var25 = screenCenterX2 + var13 * var8 + (var8 >> 1);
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
            um_l_382(1);
            um_m_388(0);
            setScreenTitle(82);
            um_c_285(-1, 2);
            u_z_am = true;
            u_i_bQ = 80 + AboutLayout.TEXT_AREA_HEIGHT;
            u_i_bR = 215;
            if ((u_str_i = GloftSORA.instance.getAppProperty("MIDlet-Version")) == null || u_str_i.length() == 0) {
                u_str_i = "0.0.0";
            }
        }

        if (var0 == 1 && !handleMenuInput(1, 5, 5)) {
            u_i_bQ -= 2;
            if (GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14)) {
                u_i_bQ -= 2;
            }
        }

        int var1;
        if (var0 == 2 && ((var1 = ((u_z_am | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            AnimatedSprite sprite = menuSprites[5];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, 0, 0, 0, 0, 0);
            drawTitleBar();
            GameEngine.setTranslucentFillColor(-1442840576);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 48, screenWidth, 0 + screenBottom - 96);
            sprite = menuSprites[8];
            int var4 = screenBottom - 48;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 0, screenCenterX2, var4, 0, 0, 0);
            var1 = u_i_bQ;
            int var6 = u_i_bR;
            screenCenterX2 = 0;
            um_e_325(0, 80, DeviceConfig.screenWidth, AboutLayout.TEXT_AREA_HEIGHT);

            while (var1 <= 80 + AboutLayout.TEXT_AREA_HEIGHT && var6 <= 261) {
                String text;
                int var8;
                if (var6 == 216) {
                    var8 = 0;
                    numberBuffer.delete(0, numberBuffer.length());
                    numberBuffer.append(GameEngine.um_b_244(var6));
                    numberBuffer.append(' ');
                    numberBuffer.append(u_str_i);
                    text = numberBuffer.toString();
                    sprite = u_aol_c[2];
                    String text2 = text;
                    sprite.um_a_158(text2, null);
                } else {
                    var8 = 3;
                    String text3;
                    int var11;
                    if ((var11 = (text3 = GameEngine.um_b_244(var6)).indexOf(94)) != -1) {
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

                    sprite = u_aol_c[2];
                    String text4 = text;
                    sprite.um_a_158(text4, null);
                }

                u_aol_c[2].um_a_72(var8);
                short[] shorts = u_aol_c[2].um_a_149(text, 550);
                sprite = u_aol_c[2];
                int var16 = DeviceConfig.screenWidth >> 1;
                int var17 = var1;
                int var18 = var16;
                short[] shorts2 = shorts;
                String text5 = text;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_167(graphics2, text5, shorts2, var18, var17, 0, -1, 17, -1);
                sprite = u_aol_c[2];
                String text6 = text;
                sprite.um_a_158(text6, null);
                if (AnimatedSprite.textWidth > 550) {
                    u_aol_c[2].um_a_146(text, 550);
                }

                var8 = shorts[0];
                if (var6 == 216) {
                    var8 += 2;
                }

                var1 += var8 * (u_aol_c[2].um_c_276() + u_aol_c[2].um_b_240());
                if (var6 == u_i_bR) {
                    screenCenterX2 = var8 * (u_aol_c[2].um_c_276() + u_aol_c[2].um_b_240());
                }

                var6++;
            }

            um_e_325(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            if (u_i_bQ + screenCenterX2 < 80) {
                u_i_bQ += screenCenterX2;
                if (++u_i_bR > 261) {
                    u_i_bQ = 80 + AboutLayout.TEXT_AREA_HEIGHT;
                    u_i_bR = 215;
                }
            }
        }
    }

    private static void um_w_426(int var0) {
        if (var0 == 0) {
            int var1 = 0;
            um_g_343(0, -1);
            if (!u_z_G && selectedEventCategory != 6) {
                um_a_126(1, u_ai_U);
                um_l_382(6);
            } else {
                um_a_126(1, u_ai_W);
                um_l_382(5);
            }

            um_m_388(u_i_bS);
            u_i_bT = getStackedState(stateStackDepth - 1);
            um_c_285(1, 2);
            u_z_am = true;
            if (DeviceConfig.stopSoundsOnPause || !GameEngine.hasJustResumed) {
                k_z_h = isSoundPlaying(0);
                var1 = um_a_62();
                if (k_z_h && var1 >= 8) {
                    k_z_h = false;
                }

                showOnDisplay();
            }

            u_z_z = false;
        }

        if (var0 == 3) {
            if (u_i_ba == 42 && !isRaceFinished) {
                u_z_e = false;
            }

            u_z_am = true;
            u_i_bS = k_i_s;
        }

        if (var0 == 1) {
            if (isSoundPlaying(0) && km_g_603(k_i_y)) {
                um_p_404(0);
            }

            if (um_j_364()) {
                u_z_am = true;
                return;
            }

            um_ab_218();
            if ((u_aai_m = um_a_206(u_ai_ag)) != null) {
                for (int var2 = 0; var2 < u_aai_m.length; var2++) {
                    if (um_b_275(u_aai_m[var2])) {
                        k_i_s = var2;
                        u_z_am = true;
                        u_z_z = true;
                    }

                    if (um_a_204(u_aai_m[var2])) {
                        u_z_z = true;
                        um_a_109(0, 21, false, 0);
                        if (k_i_s == 0) {
                            um_l_379();
                        } else if (u_ai_V[k_i_s] != -1) {
                            if (!u_z_G && selectedEventCategory != 6) {
                                um_g_340(u_ai_V[k_i_s]);
                            } else {
                                um_g_340(u_ai_X[k_i_s]);
                            }
                        }
                    }
                }
            }

            if (handleMenuInput(1, 7, 7)) {
                if (k_i_s == 0) {
                    um_l_379();
                } else if (u_ai_V[k_i_s] != -1) {
                    if (!u_z_G && selectedEventCategory != 6) {
                        um_g_340(u_ai_V[k_i_s]);
                    } else {
                        um_g_340(u_ai_X[k_i_s]);
                    }
                }

                u_i_bS = k_i_s;
            }
        }

        if (var0 == 2) {
            switch (u_i_bT) {
                case 41:
                    um_ae_221();
                    break;
                case 42:
                case 43:
                    um_q_405();
            }

            km_d_557(k_i_s, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            u_z_am = false;
        }
    }

    private static void um_x_429(int var0) {
        if (var0 == 0) {
            byte var1 = 62;
            um_g_343(62, -1);
            um_a_126(1, null);
            um_l_382(1);
            um_m_388(0);
            um_c_285(-1, 2);
            u_z_am = true;
        }

        if (var0 == 1) {
            handleMenuInputWithFlag(1, 5, 5, true);
        }

        int var2;
        if (var0 == 2 && ((var2 = ((u_z_am | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            switch (u_i_bT) {
                case 41:
                    um_ae_221();
                    break;
                case 42:
                case 43:
                    um_q_405();
            }

            var2 = DeviceConfig.screenWidth >> 1;
            int var3 = DeviceConfig.screenHeight >> 1;
            um_i_361(var2, var3);
            drawPopupHeadline(var2, var3);
            int[] ints = new int[4];
            menuSprites[4].um_a_112(u_i_cy, 0, ints, 0);
            u_aol_c[2].um_a_72(1);
            short[] shorts = u_aol_c[2].um_a_149(GameEngine.um_b_244(25 + k_i_s), screenWidth - 200);
            AnimatedSprite sprite = u_aol_c[2];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_244(25 + k_i_s);
            short[] shorts2 = shorts;
            String text2 = text;
            Graphics g = graphics;
            sprite.um_a_167(g, text2, shorts2, 100, 260, 0, -1, 6, -1);
            u_z_am = false;
        }
    }

    private static void km_Y_82(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 2;
            um_g_343(2, -1);
            um_a_126(2, u_ai_Y);
            um_l_382(2);
            um_m_388(0);
            um_c_285(1, 2);
            u_z_z = false;
            u_z_am = true;
        }

        if (var0 == 1) {
            boolean var2;
            int var3 = (var2 = k_i_s == 0) ? 2 : 0;
            if (um_a_105(1, 7, var3, false, var2, false)) {
                u_z_am = true;
                switch (k_i_s) {
                    case 0:
                        boolean var4;
                        if (!(k_z_g = var4 = !k_z_g)) {
                            showOnDisplay();
                        } else {
                            um_a_109(0, 21, false, 0);
                        }
                        break;
                    case 1:
                        um_a_109(0, 21, false, 0);
                        boolean var5;
                        isVibrationEnabled = var5 = !isVibrationEnabled;
                        saveGameData();
                        if (isVibrationEnabled) {
                            GameEngine.um_c_282(100);
                        }
                }
            }
        }

        int var6;
        if (var0 == 2 && ((var6 = ((u_z_am | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            switch (u_i_bT) {
                case 41:
                    um_ae_221();
                    break;
                case 42:
                case 43:
                    um_q_405();
            }

            var6 = DeviceConfig.screenWidth >> 1;
            int var7 = DeviceConfig.screenHeight >> 1;
            um_i_361(var6, var7);
            drawPopupHeadline(var6, var7);
            int[] ints = new int[4];
            menuSprites[4].um_a_112(u_i_cy, 0, ints, 0);
            int var9 = u_ai_S.length - 1;
            int var10 = menuSprites[63].um_g_339(3);
            int var11 = menuSprites[63].um_f_330(3);
            var7 += ints[1];

            for (int var12 = 0; var12 < var9; var12++) {
                u_aol_c[1].um_a_72(1);
                if (var12 == k_i_s && u_z_z) {
                    AnimatedSprite sprite = menuSprites[63];
                    int var14 = var6 - (var11 >> 1);
                    int var15 = var7 + var10 * var12;
                    int var16 = var14;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_163(graphics, 2, var16, var15, 0, 0, 0);
                    u_aol_c[1].um_a_72(2);
                } else {
                    AnimatedSprite sprite2 = menuSprites[63];
                    int var19 = var6 - (var11 >> 1);
                    int var20 = var7 + var10 * var12;
                    int var21 = var19;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_163(graphics2, 3, var21, var20, 0, 0, 0);
                }

                AnimatedSprite sprite3 = u_aol_c[1];
                Graphics graphics3 = GameEngine.graphics;
                String text = GameEngine.um_b_244(u_ai_T[var12]);
                int var26 = var6 - (var12 == 2 ? 0 : var11 >> 3);
                int var27 = var7 + var12 * var10 + (var10 >> 1);
                int var28 = var26;
                String text2 = text;
                Graphics g = graphics3;
                sprite3.um_a_166(g, text2, var28, var27, 3, true);
                switch (var12) {
                    case 0:
                        sprite3 = u_aol_c[1];
                        graphics3 = GameEngine.graphics;
                        text = GameEngine.um_b_244(k_z_g ? 57 : 58);
                        var26 = var6 + (var11 >> 2) + (var11 >> 4);
                        var27 = var7 + var12 * var10 + (var10 >> 1);
                        var28 = var26;
                        text2 = text;
                        g = graphics3;
                        sprite3.um_a_166(g, text2, var28, var27, 3, true);
                        break;
                    case 1:
                        sprite3 = u_aol_c[1];
                        graphics3 = GameEngine.graphics;
                        text = GameEngine.um_b_244(isVibrationEnabled ? 57 : 58);
                        var26 = var6 + (var11 >> 2) + (var11 >> 4);
                        var27 = var7 + var12 * var10 + (var10 >> 1);
                        var28 = var26;
                        text2 = text;
                        g = graphics3;
                        sprite3.um_a_166(g, text2, var28, var27, 3, true);
                }
            }

            u_z_am = false;
        }
    }

    private static void um_z_435(int var0) {
        int var1 = 0;
        int var2 = raceTrackIndex[var1] + 1;
        boolean var3 = selectedEventCategory != 0 || var2 >= eventsByType[selectedEventCategory].length || !um_j_367(var2);
        if (var0 == 0) {
            var1 = var3 ? 2 : 3;
            int[] ints = var3 ? u_ai_aa : u_ai_Z;
            um_n_394(var1);
            um_o_400(0);
            if (var3) {
                byte var5 = 15;
                um_g_343(15, -1);
            } else {
                byte var6 = 91;
                um_g_343(91, -1);
            }

            um_a_126(2, ints);
            u_z_am = true;
            u_i_bU = -1;
            um_c_285(1, -1);
            u_z_z = false;
        }

        if (var0 == 4) {
            um_o_400(0);
        }

        if (var0 == 5) {
            um_o_400(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed) {
                um_o_400(0);
                u_z_o = false;
            }

            byte var7 = 3;
            byte var8 = 3;
            if (um_a_108(3, var7, false)) {
                if (k_i_v == (var3 ? 1 : 2)) {
                    isRaceLoaded = false;
                    showOnDisplay();
                    um_a_78(4, k_i_u);
                    pushOrRewindToState(4);
                } else if (k_i_v == (var3 ? 0 : 1)) {
                    isRaceLoaded = false;
                    showOnDisplay();
                    pushOrRewindToState(40);
                } else if (k_i_v == 0 && !var3) {
                    u_i_bU = var2;
                    if (selectedEventCategory == 0) {
                        um_a_78(8, 40);
                    } else {
                        um_a_78(8, 41);
                    }

                    um_g_340(4);
                    u_z_am = false;
                    return;
                }
            }
        }

        boolean var9;
        if (var0 == 2 && (var9 = u_z_am | GameEngine.hasJustResumed)) {
            um_b_274(false);
            km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
        }
    }

    private static void um_A_3(int var0) throws Exception {
        if (var0 == 0) {
            newlyUnlockedTracks = null;
            newlyUnlockedDrivers = null;
            short var1 = k_as_b[16];
            int var2 = k_as_b[18];
            short var3 = var1;
            newCupFlags = newCupFlags & ~(1 << var3 + var2 * u_ai_O.length);
            unlockedTrackMessageIndex = 0;
            unlockedDriverMessageIndex = 0;
            u_str_j = GameEngine.um_b_244(u_i_bK < 3 ? 76 : 75);
            if (u_i_bK < 3) {
                u_str_k = GameEngine.um_b_244(205 + u_i_bK);
                var1 = k_as_b[16];
                short var4 = k_as_b[18];
                int var5 = u_i_bK;
                var2 = var4;
                var3 = var1;
                cupMedalFlags[var3] = cupMedalFlags[var3] | 1 << var2 * 3 + var5;
                saveGameData();
                u_i_bV = menuSprites[30].um_a_67(4);
            } else {
                u_str_k = GameEngine.um_b_244(204);
            }

            if (u_z_H) {
                var1 = k_as_b[16];
                var2 = k_as_b[18];
                var3 = var1;
                if (!isCupCompleted(var1, var2)) {
                    if (var2 == 0) {
                        if (!isCupCompleted(var3, 1)) {
                            switch (var3) {
                                case 0:
                                    um_N_40(3);
                                    um_N_40(4);
                                    newlyUnlockedTracks = new int[]{3, 4};
                                    um_m_390(1, 0);
                                    um_l_384(1, 0);
                                    um_m_390(1, 1);
                                    um_l_384(1, 1);
                                    break;
                                case 1:
                                    um_N_40(5);
                                    newlyUnlockedTracks = new int[]{5};
                                    um_m_390(2, 0);
                                    um_l_384(2, 0);
                                    um_m_390(2, 1);
                                    um_l_384(2, 1);
                                    break;
                                case 2:
                                    um_m_390(3, 0);
                                    um_l_384(3, 0);
                                    um_m_390(3, 1);
                                    um_l_384(3, 1);
                                case 3:
                            }
                        }

                        if (um_h_350(0)) {
                            um_M_38(3);
                            newlyUnlockedDrivers = new int[]{3};
                        }
                    } else if (var2 == 1) {
                        if (!isCupCompleted(var3, 0)) {
                            switch (var3) {
                                case 0:
                                    um_N_40(3);
                                    um_N_40(4);
                                    newlyUnlockedTracks = new int[]{3, 4};
                                    um_m_390(1, 0);
                                    um_l_384(1, 0);
                                    um_m_390(1, 1);
                                    um_l_384(1, 1);
                                    break;
                                case 1:
                                    um_N_40(5);
                                    newlyUnlockedTracks = new int[]{5};
                                    um_m_390(2, 0);
                                    um_l_384(2, 0);
                                    um_m_390(2, 1);
                                    um_l_384(2, 1);
                                    break;
                                case 2:
                                    um_m_390(3, 0);
                                    um_l_384(3, 0);
                                    um_m_390(3, 1);
                                    um_l_384(3, 1);
                                case 3:
                            }
                        }

                        if (um_h_350(1)) {
                            byte var6 = 2;

                            for (int var7 = 0; var7 < u_ai_O.length; var7++) {
                                um_m_390(var7, 2);
                            }

                            var6 = 2;

                            for (int var8 = 0; var8 < u_ai_O.length; var8++) {
                                um_l_384(var8, 2);
                            }

                            um_O_42(2);
                            um_M_38(4);
                            newlyUnlockedDrivers = new int[]{4};
                        }
                    } else if (var2 == 2 && um_h_350(2)) {
                        um_M_38(5);
                        newlyUnlockedDrivers = new int[]{5};
                        u_z_J = true;
                    }

                    int var9 = var2;
                    short var10 = var3;
                    completedCupFlags = completedCupFlags | 1 << var9 * u_ai_O.length + var10;
                    saveGameData();
                }
            }

            u_z_I = true;
            int var11 = u_i_bK < 3 ? 6 : 7;
            boolean var12 = false;
            var2 = var11;
            boolean var13 = false;
            um_a_109(0, var2, var12, 0);
            setScreenTitle(199);
            um_v_421();
            u_z_am = true;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            u_z_am = true;
            um_g_341(frameDeltaFixed);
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
                        pushOrRewindToState(k_i_u);
                    }
                }
            }
        }

        if (var0 == 2) {
            if (u_z_am | GameEngine.hasJustResumed) {
                AnimatedSprite sprite = menuSprites[5];
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_163(graphics, 0, 0, 0, 0, 0, 0);
                sprite = menuSprites[5];
                graphics = GameEngine.graphics;
                sprite.um_a_163(graphics, 1, 0, 0, 0, 0, 0);
                drawTitleBar();
                int var18 = DeviceConfig.screenHeight >> 1;
                if (u_z_I) {
                    if (u_i_bK < 3) {
                        menuSprites[30].um_a_72(u_i_bK);
                        sprite = menuSprites[30];
                        int var19 = u_i_D % u_i_bV;
                        int var20 = DeviceConfig.screenHeight >> 1;
                        int screenCenterX2 = screenCenterX;
                        int var22 = var19;
                        Graphics graphics2 = GameEngine.graphics;
                        sprite.um_a_164(graphics2, 4, var22, screenCenterX2, var20, 0, 0, 0);
                    }

                    u_aol_c[2].um_a_72(1);
                    short[] shorts = u_aol_c[2].um_a_149(u_str_k, 550);
                    sprite = u_aol_c[2];
                    int var25 = DeviceConfig.screenWidth >> 1;
                    int var26 = var18 + KIfc_r.u_i_aU;
                    int var27 = var25;
                    short[] shorts2 = shorts;
                    String text = u_str_k;
                    graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, text, shorts2, var27, var26, 0, -1, 17, -1);
                } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length) {
                    sprite = menuSprites[10];
                    int var30 = newlyUnlockedTracks[unlockedTrackMessageIndex];
                    int var31 = KIfc_r.u_i_p;
                    int var32 = KIfc_r.u_i_n;
                    int var33 = var30;
                    graphics = GameEngine.graphics;
                    sprite.um_a_163(graphics, var33, var32, var31, 0, 0, 0);
                    u_str_k = GameEngine.um_b_244(43)
                        + " "
                        + GameEngine.um_b_244(trackNameTextIds[newlyUnlockedTracks[unlockedTrackMessageIndex]][0])
                        + GameEngine.um_b_244(44);
                    u_aol_c[2].um_a_72(1);
                    short[] shorts3 = u_aol_c[2].um_a_149(u_str_k, 550);
                    sprite = u_aol_c[2];
                    int var35 = DeviceConfig.screenWidth >> 1;
                    int var36 = var18 + KIfc_r.u_i_aV;
                    var31 = var35;
                    short[] shorts4 = shorts3;
                    String text2 = u_str_k;
                    graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, text2, shorts4, var31, var36, 0, -1, 17, -1);
                } else if (newlyUnlockedDrivers != null && unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                    sprite = menuSprites[61];
                    int var39 = newlyUnlockedDrivers[unlockedDriverMessageIndex] + 6;
                    int var40 = KIfc_r.u_i_p;
                    int var41 = KIfc_r.u_i_o;
                    int var42 = var39;
                    graphics = GameEngine.graphics;
                    sprite.um_a_163(graphics, var42, var41, var40, 0, 0, 0);
                    u_str_k = GameEngine.um_b_244(42) + " " + GameEngine.um_b_244(getDriverNameTextId(newlyUnlockedDrivers[unlockedDriverMessageIndex]));
                    u_aol_c[2].um_a_72(1);
                    short[] shorts5 = u_aol_c[2].um_a_149(u_str_k, 550);
                    sprite = u_aol_c[2];
                    int var44 = DeviceConfig.screenWidth >> 1;
                    int var45 = var18 + KIfc_r.u_i_aV;
                    var40 = var44;
                    short[] shorts6 = shorts5;
                    String text3 = u_str_k;
                    graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, text3, shorts6, var40, var45, 0, -1, 17, -1);
                }

                u_aol_c[0].um_a_72(3);
                sprite = u_aol_c[0];
                String text4 = u_str_j;
                sprite.um_a_158(text4, null);
                int var49 = DeviceConfig.screenWidth - AnimatedSprite.textWidth - 4 >> 1;
                sprite = u_aol_c[0];
                int var50 = var18 - 140;
                String text5 = u_str_j;
                graphics = GameEngine.graphics;
                sprite.um_a_166(graphics, text5, var49, var50, 20, true);
            }

            if (um_i_356()) {
                u_aol_c[2].um_a_72(0);
                AnimatedSprite sprite2 = u_aol_c[2];
                Graphics graphics3 = GameEngine.graphics;
                String text6 = GameEngine.um_b_244(22);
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
                um_r_409();
            }

            um_ah_224();
            um_c_285(3, -1);
            u_z_e = true;
            um_v_421();
        }

        if (var0 == 3) {
            showOnDisplay();
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int var2;
            um_g_341(var2 = milliToFixed(GameEngine.k_i_fe));
            var2 = var2;
            boolean var3 = false;
            if (u_i_bX == 1) {
                if ((u_i_bY += var2) >= u_i_bW) {
                    u_i_bX = 0;
                    if ((u_i_bZ += 2) >= racers.length) {
                        var3 = true;
                    }
                }
            } else if (u_i_bX == 0) {
                int var4 = racers[u_i_bZ].segmentIndex;
                int var5;
                if ((var5 = racers[u_i_bZ].segmentProgress - cameraDistanceBehind) < 0) {
                    var5 += 1024;
                    if (--var4 < 0) {
                        var4 += segmentCount;
                    }
                }

                maybeCameraPreset = u_i_fw;
                previousCameraYaw = cameraYaw;
                um_c_290(-RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(50), var2), 0, false);
                cameraPitch = um_b_251(cameraPitch, segmentSlope[cameraSegment], var2 * 6);
                if (cameraSegment < var4 || cameraSegment == var4 && cameraProgress <= var5) {
                    cameraProgress = var5;
                    cameraSegment = var4;
                    u_i_bY = 0;
                    u_i_bX = 1;
                }
            }

            if (var3 || justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11 || km_C_10() || um_n_392()) {
                um_g_340(41);
            }
        }

        if (var0 == 2) {
            um_b_274(false);
            if (um_i_356()) {
                u_aol_c[2].um_a_72(0);
                AnimatedSprite sprite = u_aol_c[2];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_244(50);
                int var9 = DeviceConfig.screenWidth >> 1;
                int var10 = DeviceConfig.screenHeight - 45;
                int var11 = var9;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_166(g, text2, var11, var10, 17, true);
            }

            if (u_i_bX == 1) {
                int[] ints = new int[4];

                for (int var15 = 1; var15 >= 0; var15--) {
                    var0 = racers[u_i_bZ - var15].screenX;
                    int var16 = racers[u_i_bZ - var15].screenY - GameEngine.fixedToInt(racers[u_i_bZ - var15].spriteScale * 50);
                    int var17 = 0;
                    AnimatedSprite sprite2 = u_aol_c[2];
                    String text3 = racers[u_i_bZ - var15].driverName;
                    sprite2.um_a_158(text3, null);
                    int textWidth = AnimatedSprite.textWidth;
                    menuSprites[62].um_a_112(10, 2, ints, 0);
                    if (ints[2] < textWidth) {
                        var17 = textWidth - ints[2];
                    }

                    menuSprites[62].um_a_112(10, 0, ints, 0);
                    textWidth = 0;
                    if (var0 + ints[0] + var17 + ints[2] > DeviceConfig.screenWidth) {
                        textWidth = var0 + ints[0] + var17 + ints[2] - DeviceConfig.screenWidth;
                    }

                    GameEngine.setTranslucentFillColor(-1150917018);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var0 - textWidth + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    menuSprites[62].um_a_112(10, 1, ints, 0);
                    GameEngine.graphics.setColor(0);
                    GameEngine.graphics.fillRect(var0 - textWidth + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    sprite2 = menuSprites[62];
                    int var21 = var16;
                    int var22 = var0;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_163(graphics2, 10, var22, var21, 0, 0, 0);
                    menuSprites[62].um_a_112(10, 2, ints, 0);
                    u_aol_c[2].um_a_72(0);
                    sprite2 = u_aol_c[2];
                    int var24 = var0 - textWidth + ints[0] + (var17 + ints[2] >> 1);
                    int var25 = var16 + ints[1];
                    textWidth = var24;
                    String text4 = racers[u_i_bZ - var15].driverName;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite2.um_a_166(graphics3, text4, textWidth, var25, 17, true);
                }
            }
        }
    }

    private static void um_C_9(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_409();
            }

            if (!isRaceFinished) {
                boolean var1 = true;
                int var2 = u_i_aE;
                boolean var3 = false;
                um_a_109(0, var2, var1, 0);
            }

            um_Q_46(0);
            um_c_285(3, -1);
            u_z_e = true;
            um_v_421();
        }

        if (var0 == 3) {
            k_z_h = false;
        }

        if (var0 == 1) {
            int var4;
            boolean var5;
            var4 = GameEngine.getJustReleasedKey();
            int var6;
            um_g_341(var6 = milliToFixed(GameEngine.k_i_fe));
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
                    maybeCameraPreset = u_i_fw;
                    previousCameraYaw = cameraYaw;
                    um_c_290(RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(var10), var6), 0, false);
                    cameraPitch = um_b_251(cameraPitch, segmentSlope[cameraSegment], var6 * 6);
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

                    um_Q_46(introPathIndex);
                }

                var5 = false;
            } else {
                var5 = true;
            }

            if (var5 || var4 == 18 || var4 == 5 || var4 == 11 || km_C_10() || um_n_392()) {
                byte var12 = 0;
                if (raceEventType[var12] == 0) {
                    um_g_340(39);
                } else {
                    um_g_340(41);
                }
            }
        }

        if (var0 == 2) {
            um_b_274(false);
            if (um_i_356()) {
                u_aol_c[2].um_a_72(0);
                AnimatedSprite sprite = u_aol_c[2];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_244(50);
                int var16 = DeviceConfig.screenWidth >> 1;
                int var17 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var18 = var16;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_166(g, text2, var18, var17, 17, true);
            }
        }
    }

    private static void um_D_12(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_409();
            }

            um_c_285(isRaceFinished ? -1 : 4, -1);
            u_z_e = false;
            if ((previousGameState == 41 || k_z_h || u_i_bd > -1 && u_i_bd < 8) && !isRaceFinished) {
                if (playerRacer.powerState != 32) {
                    boolean var1 = true;
                    int var2 = u_i_aE;
                    boolean var3 = false;
                    um_a_109(0, var2, var1, 0);
                } else {
                    boolean var4 = true;
                    byte var5 = 4;
                    boolean var6 = false;
                    um_a_109(0, var5, var4, 0);
                }
            }
        }

        if (var0 == 1) {
            int var7;
            boolean var8;
            label642: {
                um_at_236();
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
                            u_z_H = (u_i_bK = u_i_bJ) == 0;
                            um_a_78(4, 38);
                            pushOrRewindToState(4);
                            var8 = true;
                            break label642;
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
                                    u_z_ao = playerRacer.racePosition < 3;
                                    break;
                                case 2:
                                case 11:
                                    u_z_ao = playerRacer.racePosition == 0;
                                case 4:
                                case 5:
                                case 6:
                            }

                            isRaceFinished = true;
                            um_O_41();
                            isInstantFinishArmed = false;
                            var8 = true;
                            break label642;
                        }
                    }
                }

                var8 = false;
            }

            if (var8) {
                return;
            }

            if (um_a_86(0, 0, 60, 60)) {
                u_i_eu++;
            }

            if (um_a_86(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight) && !um_b_255(0, 0, 60, 60)) {
                u_i_eu = 0;
            }

            if (u_i_eu >= 5) {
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
                        u_z_ao = playerRacer.racePosition < 3;
                        break;
                    case 2:
                    case 11:
                        u_z_ao = playerRacer.racePosition == 0;
                    case 4:
                    case 5:
                    case 6:
                }

                isRaceFinished = true;
                um_O_41();
                isInstantFinishArmed = false;
                u_i_eu = 0;
                var8 = true;
            } else {
                var8 = false;
            }

            if (var8) {
                return;
            }

            if (isRaceFinished) {
                um_c_285(-1, -1);
            }

            frameDeltaFixed = milliToFixed(GameEngine.k_i_fe);
            if (!isRaceFinished) {
                int var12 = 0;
                label557:
                switch (raceEventType[var12]) {
                    case 0:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            u_z_ao = playerRacer.racePosition < 3;
                        }
                        break;
                    case 1:
                        var12 = frameDeltaFixed;
                        RaceEntity playerRacer2 = playerRacer;
                        int var14 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
                        if (hasNoRecordYet) {
                            u_i_ca = timeAttackTime;
                        }

                        if (var14 >= timeAttackZoneEnd) {
                            isRaceFinished = true;
                            if (u_z_ao = timeAttackTime <= timeAttackMedalTimes[2]) {
                                for (int var15 = 0; var15 < timeAttackMedalTimes.length; var15++) {
                                    if (timeAttackTime <= timeAttackMedalTimes[var15]) {
                                        playerRacer2.racePosition = var15;
                                        insertTimeAttackRecord(var15, timeAttackTime);
                                        um_o_397();
                                        break;
                                    }
                                }
                            }

                            if (hasNoRecordYet) {
                                u_z_ao = true;
                                playerRacer2.racePosition = 0;
                                insertTimeAttackRecord(0, timeAttackTime);
                                um_o_397();
                            }
                        } else {
                            timeAttackTime += var12;
                        }
                        break;
                    case 2:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            byte var16 = 0;
                            int[][] ints = eventParams[raceTrackIndex[var16]];
                            var16 = 0;
                            u_z_ao = playerRacer.ringCount >= ints[raceVariantIndex[var16]][1];
                        }
                        break;
                    case 3:
                        var12 = frameDeltaFixed;
                        RaceEntity playerRacer3 = playerRacer;
                        int var19;
                        if ((var19 = playerRacer.segmentIndex + playerRacer3.lap * segmentCount) >= driftZoneEnd) {
                            isRaceFinished = true;
                            u_z_ao = false;
                            playerRacer3.racePosition = 3;

                            for (int var20 = 0; var20 < driftMedalScores.length; var20++) {
                                if (driftScore >= driftMedalScores[var20]) {
                                    playerRacer3.racePosition = var20;
                                    u_z_ao = true;
                                    break label557;
                                }
                            }
                        } else if (playerRacer3.driftDirection != 0 && playerRacer3.speed != 0) {
                            driftScore += var12 / 10;
                        }
                        break;
                    case 4:
                        var12 = frameDeltaFixed;
                        RaceEntity playerRacer4 = playerRacer;
                        if (hasNoRecordYet) {
                            u_i_ca = stopAndGoTime;
                        }

                        if (playerRacer4.lap > lapCount) {
                            isRaceFinished = true;
                            u_z_ao = false;
                            playerRacer4.racePosition = 3;
                            if (stopAndGoTime <= stopAndGoBestScore || hasNoRecordYet) {
                                u_z_ao = true;
                                playerRacer4.racePosition = 0;
                                k_ai_e[k_as_b[12]] = stopAndGoTime;
                                um_n_391();
                            }
                        } else {
                            stopAndGoPhaseTimer -= var12;
                            switch (stopAndGoLightFrame) {
                                case 0:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_k_377(1, stopAndGoPhaseTime1);
                                    }
                                    break;
                                case 1:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_k_377(2, stopAndGoPhaseTime2);
                                    }
                                    break;
                                case 2:
                                    if (playerRacer4.speed != 0 && !isStopAndGoPenaltyActive) {
                                        isStopAndGoPenaltyActive = true;
                                        stopAndGoTime = stopAndGoTime + STOP_AND_GO_PENALTY_TIME;
                                        stopAndGoViolationCount++;
                                        playerRacer4.applyHit(16384, playerRacer4.speed, null);
                                        um_k_377(2, STOP_AND_GO_PENALTY_COOLDOWN);
                                    }

                                    if (stopAndGoPhaseTimer <= 0) {
                                        if (!isStopAndGoPenaltyActive) {
                                            playerRacer.u_i_L = 2;
                                            playerRacer.itemUsesLeft = 1;
                                        }

                                        isStopAndGoPenaltyActive = false;
                                        um_k_377(0, stopAndGoPhaseTime2);
                                    }
                            }

                            stopAndGoTime += var12;
                        }
                        break;
                    case 5:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            if (hasNoRecordYet) {
                                lastButNotLeastBestScore = lastButNotLeastScore;
                            }

                            if (playerRacer.racePosition == 0) {
                                if (lastButNotLeastScore > k_ai_f[k_as_b[12]]) {
                                    k_ai_f[k_as_b[12]] = lastButNotLeastScore;
                                    um_n_391();
                                }

                                u_z_ao = true;
                            } else {
                                u_z_ao = false;
                            }
                        } else if (System.currentTimeMillis() - lastButNotLeastTickMs > 1000L && playerRacer.lap != 0) {
                            lastButNotLeastTickMs = System.currentTimeMillis();
                            lastButNotLeastScore = lastButNotLeastScore + LAST_BUT_NOT_LEAST_POINTS_BY_POSITION[playerRacer.racePosition];
                        }
                        break;
                    case 6:
                        var12 = frameDeltaFixed;
                        if (tutorialStep <= 9) {
                            if (isFireHeldAtStart > 0) {
                                if ((isFireHeldAtStart -= var12 << 8) < 0) {
                                    tutorialStep++;
                                    isFireHeldAtStart = 0;
                                    tutorialRingBase = playerRacer.ringCount = 0;
                                }
                            } else {
                                int var22;
                                if ((var22 = GameEngine.getJustPressedKey()) != 17 && !um_n_392()) {
                                    switch (tutorialStep) {
                                        case 0:
                                            if (var22 == 10 || var22 == 3 || km_b_408()) {
                                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                            }
                                            break;
                                        case 1:
                                            if (var22 == 12 || var22 == 4 || km_e_570()) {
                                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                            }
                                            break;
                                        case 2:
                                            if (playerRacer.speed == 0) {
                                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                            }
                                            break;
                                        case 3:
                                            if (var22 == 6 || um_a_64()) {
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
                                                playerRacer.u_i_N = 4;
                                                playerRacer.u_i_O = 1;
                                            }
                                            break;
                                        case 7:
                                            playerRacer.um_b_274(false);
                                            if (playerRacer.ringCount >= 10) {
                                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                            }
                                        case 8:
                                        case 9:
                                    }
                                } else {
                                    um_a_78(4, 17);
                                    pushOrRewindToState(4);
                                }
                            }
                        }
                        break;
                    case 7:
                        var12 = frameDeltaFixed;
                        RaceEntity playerRacer5 = playerRacer;
                        int var24 = playerRacer.segmentIndex + playerRacer5.lap * segmentCount;
                        if ((playerRacer5.k_i_Q == 0 || playerRacer5.k_i_Q == 3) && !playerRacer5.k_z_i) {
                            if (u_i_cG > u_ai_ai[2]) {
                                u_i_cG = u_ai_ai[2];
                                isRaceFinished = true;
                                u_z_ao = false;
                                playerRacer5.racePosition = 3;
                            } else if (var24 >= u_i_cF) {
                                isRaceFinished = true;
                                u_z_ao = true;

                                for (int var25 = 0; var25 < u_ai_ai.length; var25++) {
                                    if (u_i_cG <= u_ai_ai[var25]) {
                                        playerRacer5.racePosition = var25;
                                        break label557;
                                    }
                                }
                            } else {
                                u_i_cG += var12;
                            }
                        } else {
                            isRaceFinished = true;
                            u_z_ao = false;
                            playerRacer5.racePosition = 3;
                        }
                        break;
                    case 8:
                        var12 = frameDeltaFixed;
                        RaceEntity playerRacer6 = playerRacer;
                        int var27 = playerRacer.segmentIndex + playerRacer6.lap * segmentCount;
                        if (u_i_cD > u_ai_ah[2] || playerRacer6.k_i_Q == 2) {
                            u_i_cD = u_ai_ah[2];
                            isRaceFinished = true;
                            u_z_ao = false;
                            playerRacer6.racePosition = 3;
                        } else if (var27 >= u_i_cC + 2) {
                            isRaceFinished = true;
                            u_z_ao = false;
                            playerRacer6.racePosition = 3;
                        } else if (var27 >= u_i_cC && var27 < u_i_cC + 2 && playerRacer6.speed == 0) {
                            isRaceFinished = true;
                            u_z_ao = true;

                            for (int var28 = 0; var28 < u_ai_ah.length; var28++) {
                                if (u_i_cD <= u_ai_ah[var28]) {
                                    playerRacer6.racePosition = var28;
                                    break label557;
                                }
                            }
                        } else {
                            u_i_cD += var12;
                        }
                        break;
                    case 9:
                        var12 = frameDeltaFixed;
                        RaceEntity playerRacer7 = playerRacer;
                        int var30 = playerRacer.segmentIndex + playerRacer7.lap * segmentCount;
                        if ((playerRacer7.k_i_Q == 0 || playerRacer7.k_i_Q == 3) && !playerRacer7.k_z_i) {
                            if (maybeEventTimerEvent9 > medalTimesEvent9[2]) {
                                maybeEventTimerEvent9 = medalTimesEvent9[2];
                                isRaceFinished = true;
                                u_z_ao = false;
                                playerRacer7.racePosition = 3;
                            } else if (var30 >= eventZoneEndEvent9) {
                                isRaceFinished = true;
                                u_z_ao = true;

                                for (int var31 = 0; var31 < medalTimesEvent9.length; var31++) {
                                    if (maybeEventTimerEvent9 <= medalTimesEvent9[var31]) {
                                        playerRacer7.racePosition = var31;
                                        break label557;
                                    }
                                }
                            } else {
                                maybeEventTimerEvent9 += var12;
                            }
                        } else {
                            isRaceFinished = true;
                            u_z_ao = false;
                            playerRacer7.racePosition = 3;
                        }
                        break;
                    case 10:
                        var12 = frameDeltaFixed;
                        RaceEntity playerRacer8 = playerRacer;
                        if (eventTimerEvent10 > medalTimesEvent10[2]) {
                            u_i_cD = medalTimesEvent10[2];
                            isRaceFinished = true;
                            u_z_ao = false;
                            playerRacer8.racePosition = 3;
                        } else {
                            eventTimerEvent10 += var12;
                        }
                        break;
                    case 11:
                        RaceEntity playerRacer9 = playerRacer;
                        int var34;
                        if ((var34 = playerRacer.segmentIndex + playerRacer9.lap * segmentCount) >= eventZoneEndEvent11) {
                            isRaceFinished = true;
                            u_z_ao = playerRacer.racePosition == 0;
                        }
                }

                if (isRaceFinished) {
                    um_O_41();
                }
            }

            if (isRaceFinished) {
                if (playerRacer.previousLap != playerRacer.lap && playerRacer.previousLap == lapCount) {
                    for (int var35 = 0; var35 < racers.length; var35++) {
                        RaceEntity racer;
                        if ((racer = racers[var35]).lap <= lapCount) {
                            int var37 = GameEngine.fixedDivide(
                                RaceEntity.trackUnitsToMeters(
                                        ((lapCount - racer.lap + 1) * segmentCount - racer.segmentIndex + 1 << 10) - racer.segmentProgress
                                    )
                                    << DeviceConfig.fixedPointShift,
                                kmhToFixedMetersPerSecond(200)
                            );
                            u_ai_s[racers[var35].racerId] = u_ai_s[racers[var35].racerId] + var37;
                        }

                        u_ai_s[racers[var35].racerId] = u_ai_s[racers[var35].racerId] + racers[var35].racePosition * 50;
                    }
                }
            } else {
                for (int var38 = 0; var38 < racers.length; var38++) {
                    int var39 = racers[var38].lap;
                    if (racers[var38].lap <= lapCount) {
                        u_ai_s[racers[var38].racerId] = u_ai_s[racers[var38].racerId] + frameDeltaFixed;
                    }
                }

                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (lap > lapCount) {
                    lap = lapCount;
                }

                u_ai_bg[lap - 1] = u_ai_bg[lap - 1] + frameDeltaFixed;
            }

            if (!isRaceFinished && playerRacer.previousLap != playerRacer.lap && playerRacer.lap > 1) {
                int var41;
                if ((var41 = playerRacer.lap - 2) >= lapCount) {
                    var41 = lapCount - 1;
                }

                int var42 = u_ai_bg[var41];
                u_i_fx = RaceHudLayout.u_i_f;
                if (u_i_fz > var42) {
                    u_i_fz = var42;
                }
            }

            um_L_36(frameDeltaFixed);
            um_V_56(frameDeltaFixed);
            randomizeSpeedLines();
            if (isRaceFinished) {
                label434: {
                    playerRacer.headingAngle = 0;
                    u_z_Q = false;
                    u_z_P = false;
                    byte var43 = 0;
                    switch (raceEventType[var43]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            u_i_cA = u_i_cA + frameDeltaFixed;
                        case 2:
                        case 3:
                            u_z_P = true;
                            u_ox_a.um_a_72(50);
                            if (!u_ox_a.isAnimationFinished()) {
                                break label434;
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
                                u_z_P = true;
                                if (u_z_ao) {
                                    u_ox_a.um_a_72(50);
                                    if (!u_ox_a.isAnimationFinished()) {
                                        break label434;
                                    }
                                }
                                break;
                            }
                        default:
                            break label434;
                    }

                    u_z_Q = true;
                }

                int justReleasedKey = GameEngine.getJustReleasedKey();
                um_g_341(milliToFixed(GameEngine.k_i_fe));
                if ((
                        justReleasedKey == 5
                            || justReleasedKey == 11
                            || u_i_cA > u_i_cz && selectedEventCategory == 0
                            || (u_i_eg != -1 || u_i_eh != -1)
                                && (
                                    u_i_eg >= u_i_ee && u_i_eg <= u_i_ag - u_i_ef && u_i_eh > u_i_ah - 21 && u_i_eh < u_i_ah
                                        || u_i_eh >= 0 && u_i_eh <= u_i_ah - 21
                                )
                    )
                    && u_z_Q) {
                    k_i_cm = 0;
                    byte var45 = 0;
                    switch (raceEventType[var45]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            um_g_340(43);
                            break;
                        case 2:
                        case 3:
                            pushOrRewindToState(36);
                            break;
                        case 6:
                            um_a_78(4, 6);
                            pushOrRewindToState(4);
                            break;
                        default:
                            um_a_78(4, 38);
                            pushOrRewindToState(4);
                    }
                }
            }

            if ((var7 == 18 || GameEngine.hasJustResumed && !u_z_e) && !isRaceFinished) {
                u_z_e = true;
                u_i_bS = 0;
                um_g_340(33);
            }
        }

        if (var0 == 2) {
            um_q_405();
        }
    }

    private static void drawScoreResult() {
        if (playerRacer.racePosition != 0) {
            GameEngine.setTranslucentFillColor(Integer.MIN_VALUE);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            AnimatedSprite sprite = menuSprites[15];
            int var1 = RaceHudLayout.LOSE_PICTURE_Y;
            int var2 = RaceHudLayout.LOSE_PICTURE_X;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, 13, var2, var1, 0, 0, 0);
        } else {
            int[] ints = new int[4];
            menuSprites[4].um_a_112(3, 0, ints, 0);
            int var5 = DeviceConfig.screenWidth - menuSprites[4].um_f_330(0) >> 1;
            int var6 = ints[2];
            int var7 = DeviceConfig.screenHeight - ints[3] - 5 >> 1;

            for (int var8 = 0; var8 < 2; var8++) {
                if (var8 % 2 == 0) {
                    GameEngine.setTranslucentFillColor(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var5 + ints[0], var7 + ints[1], var6, 72);
                } else {
                    GameEngine.setTranslucentFillColor(-2130706433);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var5 + ints[0], var7 + ints[1] + 72, var6, 72);
                }
            }

            AnimatedSprite sprite2 = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite2.um_a_163(graphics2, 3, var5, var7, 0, 0, 0);
            u_aol_c[1].um_a_72(1);
            sprite2 = u_aol_c[1];
            Graphics graphics3 = GameEngine.graphics;
            String text = GameEngine.um_b_244(54);
            int var13 = DeviceConfig.screenWidth >> 1;
            int var14 = var7 + 4;
            int var15 = var13;
            String text2 = text;
            Graphics g = graphics3;
            sprite2.um_a_166(g, text2, var15, var14, 17, true);
            int var18 = RaceResultsLayout.FIRST_ROW_Y;

            for (int var19 = 0; var19 < 1; var19++) {
                var6 = var7 + 62;
                var15 = playerRacer.characterType;
                sprite2 = menuSprites[61];
                graphics3 = GameEngine.graphics;
                int var20 = var5 + 4;
                int var21 = var6 + 15 - (menuSprites[61].um_g_339(var15) >> 1);
                int var22 = var20;
                Graphics g2 = graphics3;
                sprite2.um_a_163(g2, var15, var22, var21, 0, 0, 0);
                char var24 = GameEngine.um_b_244(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var24, false);
                u_aol_c[0].um_a_72(3);
                sprite2 = u_aol_c[0];
                graphics3 = GameEngine.graphics;
                text = numberBuffer.toString();
                var13 = var5 + var18 + 110;
                var22 = var6 + 10;
                int var25 = var13;
                String text3 = text;
                Graphics g3 = graphics3;
                sprite2.um_a_166(g3, text3, var25, var22, 20, true);
            }

            var6 = var7 + 62 + 72;
            sprite2 = u_aol_c[2];
            graphics3 = GameEngine.graphics;
            text = GameEngine.um_b_244(49);
            var13 = var5 + 4;
            int var28 = var6 + 10 + 2;
            var14 = var13;
            String text4 = text;
            Graphics g4 = graphics3;
            sprite2.um_a_166(g4, text4, var14, var28, 20, true);
            char var31 = GameEngine.um_b_244(81).toCharArray()[0];
            formatThousands(lastButNotLeastBestScore, var31, false);
            sprite2 = u_aol_c[0];
            graphics3 = GameEngine.graphics;
            text = numberBuffer.toString();
            var13 = var5 + var18 + 110;
            int var32 = var6 + 10 + 4;
            var6 = var13;
            String text5 = text;
            Graphics g5 = graphics3;
            sprite2.um_a_166(g5, text5, var6, var32, 20, true);
        }

        if (um_i_356()) {
            u_aol_c[2].um_a_72(0);
            AnimatedSprite sprite3 = u_aol_c[2];
            Graphics graphics4 = GameEngine.graphics;
            String text6 = GameEngine.um_b_244(50);
            int var38 = DeviceConfig.screenWidth >> 1;
            int var39 = DeviceConfig.screenHeight - 14;
            int var40 = var38;
            String text7 = text6;
            Graphics g6 = graphics4;
            sprite3.um_a_166(g6, text7, var40, var39, 3, true);
        }
    }

    private static void drawTimeResult(int var0) {
        int[] ints = new int[4];
        menuSprites[4].um_a_112(3, 0, ints, 0);
        int var2 = DeviceConfig.screenWidth - menuSprites[4].um_f_330(3) >> 1;
        int var3 = ints[2];
        int var4 = DeviceConfig.screenHeight - ints[3] - 5 >> 1;

        for (int var5 = 0; var5 < 2; var5++) {
            if (var5 % 2 == 0) {
                GameEngine.setTranslucentFillColor(-1726934767);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var2 + ints[0], var4 + ints[1], var3, 72);
            } else {
                GameEngine.setTranslucentFillColor(-2130706433);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var2 + ints[0], var4 + ints[1] + 72, var3, 72);
            }
        }

        AnimatedSprite sprite = menuSprites[4];
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_163(graphics, 3, var2, var4, 0, 0, 0);
        u_aol_c[1].um_a_72(1);
        sprite = u_aol_c[1];
        String text = GameEngine.um_b_244(54);
        sprite.um_a_158(text, null);
        sprite = u_aol_c[1];
        Graphics graphics2 = GameEngine.graphics;
        String text2 = GameEngine.um_b_244(54);
        int var11 = DeviceConfig.screenWidth - AnimatedSprite.textWidth >> 1;
        int var12 = var4 + 4;
        int var13 = var11;
        String text3 = text2;
        Graphics g = graphics2;
        sprite.um_a_166(g, text3, var13, var12, 20, true);
        int var16 = RaceResultsLayout.FIRST_ROW_Y;

        for (int var17 = 0; var17 < 1; var17++) {
            var3 = var4 + 62;
            var13 = playerRacer.characterType;
            sprite = menuSprites[61];
            graphics2 = GameEngine.graphics;
            int var18 = var2 + 4;
            int var19 = var3 + 15 - (menuSprites[61].um_g_339(var13) >> 1);
            int var20 = var18;
            Graphics g2 = graphics2;
            sprite.um_a_163(g2, var13, var20, var19, 0, 0, 0);
            formatTime(var0, true, true, false);
            u_aol_c[0].um_a_72(3);
            sprite = u_aol_c[0];
            graphics2 = GameEngine.graphics;
            text2 = numberBuffer.toString();
            var11 = var2 + var16 + 110;
            var20 = var3 + 10;
            int var22 = var11;
            String text4 = text2;
            Graphics g3 = graphics2;
            sprite.um_a_166(g3, text4, var22, var20, 20, true);
        }

        var3 = var4 + 62 + 72;
        sprite = u_aol_c[2];
        graphics2 = GameEngine.graphics;
        text2 = GameEngine.um_b_244(46);
        var11 = var2 + 4;
        var12 = var3 + 10 + 6;
        var13 = var11;
        text3 = text2;
        Graphics g4 = graphics2;
        sprite.um_a_166(g4, text3, var13, var12, 20, true);
        formatTime(u_i_ca, true, true, false);
        sprite = u_aol_c[0];
        graphics2 = GameEngine.graphics;
        text2 = numberBuffer.toString();
        var11 = var2 + var16 + 110;
        var3 = var3 + 10 + 4;
        int var26 = var11;
        String text5 = text2;
        Graphics g5 = graphics2;
        sprite.um_a_166(g5, text5, var26, var3, 20, true);
        if (um_i_356()) {
            u_aol_c[2].um_a_72(0);
            sprite = u_aol_c[2];
            graphics2 = GameEngine.graphics;
            text2 = GameEngine.um_b_244(50);
            var11 = DeviceConfig.screenWidth >> 1;
            var3 = DeviceConfig.screenHeight - 14;
            int var29 = var11;
            String text6 = text2;
            Graphics g6 = graphics2;
            sprite.um_a_166(g6, text6, var29, var3, 3, true);
        }
    }

    private static void um_F_18(int var0) {
        if (var0 == 0) {
            u_z_L = false;
            if (u_z_G) {
                for (int var1 = 0; var1 < racers.length; var1++) {
                    u_ai_P[racers[var1].characterType] = u_ai_Q[racers[var1].characterType];
                    u_ai_Q[racers[var1].characterType] = u_ai_Q[racers[var1].characterType] + u_ai_R[var1];
                }

                byte[][] bytes = new byte[u_ai_Q.length][2];

                for (int var3 = 0; var3 < u_ai_Q.length; var3++) {
                    bytes[var3][0] = (byte)u_ai_Q[var3];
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

                for (int var8 = 0; var8 < u_ai_ab.length; var8++) {
                    u_ai_ab[var8] = bytes[var8][1];
                }

                int var9 = 0;

                for (int var10 = 0; var10 < u_ai_ab.length; var10++) {
                    if (playerRacer.characterType == u_ai_ab[var10]) {
                        var9 = var10;
                        break;
                    }
                }

                u_i_bK = var9;
                u_z_H = var9 == 0;
            }

            um_c_285(-1, -1);
            um_v_421();
            u_i_cb = racers.length <= 6 ? racers.length : 6;
            u_i_cc = 0;
            u_i_cd = 0;
            u_i_ce = 0;
            u_z_K = false;
        }

        if (var0 == 1) {
            um_L_36(frameDeltaFixed = milliToFixed(GameEngine.k_i_fe));
            if (km_C_10()) {
                u_z_L = true;
            }

            playerRacer.headingAngle = 0;
            int justReleasedKey = GameEngine.getJustReleasedKey();
            um_g_341(milliToFixed(GameEngine.k_i_fe));
            switch (u_i_ce) {
                case 0:
                    switch (selectedEventCategory) {
                        case 0:
                            if (u_i_cd < 140) {
                                u_i_cd += 30;
                            } else if (u_i_cc < u_i_cb) {
                                if (u_z_L) {
                                    u_i_cc = u_i_cb;
                                    return;
                                }

                                u_i_cc++;
                                u_i_cd = 0;
                            } else {
                                u_z_K = true;
                            }
                            break;
                        case 1:
                        case 4:
                        case 5:
                            u_i_cc = u_i_cb;
                            u_z_K = true;
                        case 2:
                        case 3:
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) && u_z_K) {
                        if (u_z_G) {
                            u_i_ce++;
                            u_i_cd = 140;
                        } else if (0 == raceCount - 1) {
                            pushOrRewindToState(36);
                        } else {
                            um_a_78(8, 40);
                            pushOrRewindToState(4);
                        }

                        u_z_K = false;
                    }
                    break;
                case 1:
                    if ((u_i_cd -= 30) <= 0) {
                        u_i_cd = 0;
                        u_i_ce++;
                    }
                    break;
                case 2:
                    if ((u_i_cd += 30) > 140) {
                        u_i_cd = 140;
                        u_i_ce++;
                    }
                    break;
                case 3:
                    u_z_K = true;

                    for (int var12 = 0; var12 < racers.length; var12++) {
                        if (u_ai_P[racers[var12].characterType] < u_ai_Q[racers[var12].characterType]) {
                            u_ai_P[racers[var12].characterType]++;
                            u_z_K = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) && u_z_K) {
                        u_i_ce++;
                        u_z_K = false;

                        for (int var13 = 0; var13 < racers.length; var13++) {
                            if (u_ai_P[racers[var13].characterType] < u_ai_Q[racers[var13].characterType]) {
                                u_ai_P[racers[var13].characterType] = u_ai_Q[racers[var13].characterType];
                            }
                        }

                        boolean var14 = false;

                        for (int var15 = 0; var15 < u_ai_ab.length; var15++) {
                            RaceEntity racer = um_d_302(u_ai_ab[var15]);
                            if (u_ai_ad[racer.racePosition] > u_ai_ac[var15]) {
                                u_ai_ad[racer.racePosition] = u_ai_ad[racer.racePosition] - 10;
                                if (u_ai_ad[racer.racePosition] < u_ai_ac[var15]) {
                                    u_ai_ad[racer.racePosition] = u_ai_ac[var15];
                                }

                                var14 = true;
                            } else if (u_ai_ad[racer.racePosition] < u_ai_ac[var15]) {
                                u_ai_ad[racer.racePosition] = u_ai_ad[racer.racePosition] + 10;
                                if (u_ai_ad[racer.racePosition] > u_ai_ac[var15]) {
                                    u_ai_ad[racer.racePosition] = u_ai_ac[var15];
                                }

                                var14 = true;
                            }
                        }

                        if (u_i_bJ == 0 || !var14) {
                            if (++u_i_bJ >= u_aai_g[k_as_b[16]].length) {
                                um_a_78(4, 38);
                                pushOrRewindToState(4);
                            } else {
                                um_a_78(8, 40);
                                pushOrRewindToState(4);
                            }
                        }
                    }
                    break;
                case 4:
                    u_z_K = true;

                    for (int var17 = 0; var17 < u_ai_ab.length; var17++) {
                        RaceEntity racer2 = um_d_302(u_ai_ab[var17]);
                        if (u_ai_ad[racer2.racePosition] > u_ai_ac[var17]) {
                            u_ai_ad[racer2.racePosition] = u_ai_ad[racer2.racePosition] - 10;
                            if (u_ai_ad[racer2.racePosition] < u_ai_ac[var17]) {
                                u_ai_ad[racer2.racePosition] = u_ai_ac[var17];
                            }

                            u_z_K = false;
                        } else if (u_ai_ad[racer2.racePosition] < u_ai_ac[var17]) {
                            u_ai_ad[racer2.racePosition] = u_ai_ad[racer2.racePosition] + 10;
                            if (u_ai_ad[racer2.racePosition] > u_ai_ac[var17]) {
                                u_ai_ad[racer2.racePosition] = u_ai_ac[var17];
                            }

                            u_z_K = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) && u_z_K) {
                        u_z_K = false;
                        if (++u_i_bJ >= u_aai_g[k_as_b[16]].length) {
                            um_a_78(4, 38);
                            pushOrRewindToState(4);
                        } else {
                            um_a_78(8, 40);
                            pushOrRewindToState(4);
                        }
                    }
            }
        }

        if (var0 == 2) {
            um_b_274(false);
            switch (selectedEventCategory) {
                case 0:
                    int var19 = racers.length <= 6 ? racers.length : 6;
                    int[] ints = new int[4];
                    menuSprites[4].um_a_112(0, 0, ints, 0);
                    int var21 = var19;
                    int var22 = DeviceConfig.screenWidth - menuSprites[4].um_f_330(0) >> 1;
                    var0 = ints[2];

                    for (int var23 = 0; var23 < var21; var23++) {
                        if (var23 % 2 == 0) {
                            GameEngine.setTranslucentFillColor(-2130706433);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, var22 + ints[0], 5 + ints[1] + var23 * 72, var0, 72);
                        } else {
                            GameEngine.setTranslucentFillColor(-1726934767);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, var22 + ints[0], 5 + ints[1] + var23 * 72, var0, 72);
                        }
                    }

                    menuSprites[4].um_a_112(0, 1, ints, 0);
                    GameEngine.setTranslucentFillColor(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var22 + ints[0], 5 + ints[1], ints[2], var21 * 72);
                    AnimatedSprite sprite = menuSprites[4];
                    int var25 = var22;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_163(graphics, 0, var25, 5, 0, 0, 0);
                    var0 = RaceResultsLayout.FIRST_ROW_Y;
                    label312:
                    switch (u_i_ce) {
                        case 0:
                        case 1:
                            boolean var27 = !um_i_356() && u_i_ce == 0;
                            u_aol_c[1].um_a_72(1);
                            if (u_i_ce == 1) {
                                int var28 = u_i_cd * DeviceConfig.screenWidth / 140;
                                GameEngine.um_b_271(GameEngine.graphics, 0, 0, var28, 30);
                            }

                            sprite = u_aol_c[1];
                            Graphics graphics2 = GameEngine.graphics;
                            String text = GameEngine.um_b_244(54);
                            int var31 = DeviceConfig.screenWidth >> 1;
                            String text2 = text;
                            Graphics g = graphics2;
                            sprite.um_a_166(g, text2, var31, 8, 17, true);
                            if (u_i_ce == 1) {
                                var21 = DeviceConfig.screenHeight;
                                int screenWidth2 = DeviceConfig.screenWidth;
                                GameEngine.um_b_271(GameEngine.graphics, 0, 0, screenWidth2, var21);
                            }

                            for (int var35 = 0; var35 < var19; var35++) {
                                RaceEntity racer3;
                                if (var35 == var19 - 1 && playerRacer.racePosition >= var19) {
                                    racer3 = playerRacer;
                                    var31 = playerRacer.racePosition + 1;
                                } else {
                                    racer3 = racers[var35];
                                    var31 = var35 + 1;
                                }

                                int var37 = 67 + var35 * 72;
                                int var38 = racer3.k_i_aq;
                                if (racer3.entityKind == 0 && var27) {
                                    var38 = racer3.characterType;
                                    u_aol_c[0].um_a_72(3);
                                    sprite = u_aol_c[0];
                                    graphics2 = GameEngine.graphics;
                                    text = String.valueOf(var31);
                                    int var39 = var37 + 10;
                                    int var40 = var22;
                                    String text3 = text;
                                    Graphics g2 = graphics2;
                                    sprite.um_a_166(g2, text3, var40, var39, 20, true);
                                } else {
                                    u_aol_c[0].um_a_72(0);
                                    sprite = u_aol_c[0];
                                    graphics2 = GameEngine.graphics;
                                    text = String.valueOf(var31);
                                    int var43 = var37 + 10;
                                    int var44 = var22;
                                    String text4 = text;
                                    Graphics g3 = graphics2;
                                    sprite.um_a_166(g3, text4, var44, var43, 20, true);
                                }

                                sprite = menuSprites[61];
                                graphics2 = GameEngine.graphics;
                                int var47 = var22 + var0 - (menuSprites[61].um_f_330(var38) >> 1);
                                int var48 = var37 + 15 - (menuSprites[61].um_g_339(var38) >> 1);
                                int var49 = var47;
                                int var50 = var38;
                                Graphics g4 = graphics2;
                                sprite.um_a_163(g4, var50, var49, var48, 0, 0, 0);
                                formatTime(u_ai_s[racer3.racerId], true, true, false);
                                sprite = u_aol_c[0];
                                graphics2 = GameEngine.graphics;
                                text = numberBuffer.toString();
                                var47 = var22 + var0 + (menuSprites[61].um_f_330(var38) >> 1) + 5;
                                int var52 = var37 + 10;
                                int var53 = var47;
                                String text5 = text;
                                Graphics g5 = graphics2;
                                sprite.um_a_166(g5, text5, var53, var52, 20, true);
                                int screenHeight2 = DeviceConfig.screenHeight;
                                int screenWidth3 = DeviceConfig.screenWidth;
                                GameEngine.um_b_271(GameEngine.graphics, 0, 0, screenWidth3, screenHeight2);
                                if (u_i_cc == var35 && !u_z_L) {
                                    break label312;
                                }
                            }
                            break;
                        case 2:
                        case 3:
                            boolean var58 = !um_i_356() && u_i_ce == 3;
                            u_aol_c[1].um_a_72(1);
                            if (u_i_ce == 2) {
                                int var59 = u_i_cd * DeviceConfig.screenWidth / 140;
                                GameEngine.um_b_271(GameEngine.graphics, 0, 0, var59, 30);
                            }

                            sprite = u_aol_c[1];
                            Graphics graphics3 = GameEngine.graphics;
                            String text6 = GameEngine.um_b_244(63);
                            int var62 = DeviceConfig.screenWidth >> 1;
                            String text7 = text6;
                            Graphics g6 = graphics3;
                            sprite.um_a_166(g6, text7, var62, 8, 17, true);
                            if (u_i_ce == 2) {
                                var21 = DeviceConfig.screenHeight;
                                int screenWidth4 = DeviceConfig.screenWidth;
                                GameEngine.um_b_271(GameEngine.graphics, 0, 0, screenWidth4, var21);
                            }

                            for (int var66 = 0; var66 < var19; var66++) {
                                RaceEntity racer4;
                                int var68;
                                if (var66 == var19 - 1 && playerRacer.racePosition >= var19) {
                                    racer4 = playerRacer;
                                    var68 = playerRacer.racePosition + 1;
                                } else {
                                    racer4 = racers[var66];
                                    var68 = var66 + 1;
                                }

                                int var69 = 67 + var66 * 72;
                                int var70 = racer4.k_i_aq;
                                if (racer4.entityKind == 0 && var58) {
                                    var70 = racer4.characterType;
                                    u_aol_c[0].um_a_72(3);
                                    sprite = u_aol_c[0];
                                    graphics3 = GameEngine.graphics;
                                    text6 = String.valueOf(var68);
                                    int var71 = var69 + 10;
                                    int var72 = var22;
                                    String text8 = text6;
                                    Graphics g7 = graphics3;
                                    sprite.um_a_166(g7, text8, var72, var71, 20, true);
                                } else {
                                    u_aol_c[0].um_a_72(0);
                                    sprite = u_aol_c[0];
                                    graphics3 = GameEngine.graphics;
                                    text6 = String.valueOf(var68);
                                    int var75 = var69 + 10;
                                    int var76 = var22;
                                    String text9 = text6;
                                    Graphics g8 = graphics3;
                                    sprite.um_a_166(g8, text9, var76, var75, 20, true);
                                }

                                sprite = menuSprites[61];
                                graphics3 = GameEngine.graphics;
                                int var79 = var22 + var0 - (menuSprites[61].um_f_330(var70) >> 1);
                                int var80 = var69 + 15 - (menuSprites[61].um_g_339(var70) >> 1);
                                int var81 = var79;
                                int var82 = var70;
                                Graphics g9 = graphics3;
                                sprite.um_a_163(g9, var82, var81, var80, 0, 0, 0);
                                if (u_i_ce == 2) {
                                    int var84 = var22 + var0 + 45;
                                    int var85 = var69 + 10;
                                    var82 = u_i_cd;
                                    int var86 = var85;
                                    var68 = var84;
                                    GameEngine.um_b_271(GameEngine.graphics, var68, var86, var82, 57);
                                }

                                u_ai_ac[var66] = var69;
                                u_ai_ad[var66] = var69;
                                sprite = u_aol_c[0];
                                graphics3 = GameEngine.graphics;
                                text6 = u_ai_P[racer4.characterType] + "";
                                var79 = var22 + var0 + (menuSprites[61].um_f_330(var70) << 1);
                                int var87 = var69 + 10;
                                int var88 = var79;
                                String text10 = text6;
                                Graphics g10 = graphics3;
                                sprite.um_a_166(g10, text10, var88, var87, 24, true);
                                u_aol_c[2].um_a_72(0);
                                if (u_ai_P[racer4.characterType] > 1) {
                                    sprite = u_aol_c[2];
                                    graphics3 = GameEngine.graphics;
                                    text6 = GameEngine.um_b_244(64);
                                    var79 = var22 + var0 + (menuSprites[61].um_f_330(var70) << 1) + 20;
                                    int var91 = var69 + 10 + 5;
                                    int var92 = var79;
                                    String text11 = text6;
                                    Graphics g11 = graphics3;
                                    sprite.um_a_166(g11, text11, var92, var91, 20, true);
                                } else {
                                    sprite = u_aol_c[2];
                                    graphics3 = GameEngine.graphics;
                                    text6 = GameEngine.um_b_244(65);
                                    var79 = var22 + var0 + (menuSprites[61].um_f_330(var70) << 1) + 20;
                                    int var95 = var69 + 10 + 5;
                                    int var96 = var79;
                                    String text12 = text6;
                                    Graphics g12 = graphics3;
                                    sprite.um_a_166(g12, text12, var96, var95, 20, true);
                                }

                                int screenHeight3 = DeviceConfig.screenHeight;
                                int screenWidth5 = DeviceConfig.screenWidth;
                                GameEngine.um_b_271(GameEngine.graphics, 0, 0, screenWidth5, screenHeight3);
                            }
                            break;
                        case 4:
                            u_aol_c[1].um_a_72(1);
                            sprite = u_aol_c[1];
                            Graphics graphics4 = GameEngine.graphics;
                            String text13 = GameEngine.um_b_244(63);
                            int var103 = DeviceConfig.screenWidth >> 1;
                            String text14 = text13;
                            Graphics g13 = graphics4;
                            sprite.um_a_166(g13, text14, var103, 8, 17, true);

                            for (int var106 = var19 - 1; var106 >= 0; var106--) {
                                int var107 = var106 + 1;
                                RaceEntity racer5 = um_d_302(u_ai_ab[var106]);
                                int var109 = u_ai_ad[racer5.racePosition];
                                int var110 = racer5.k_i_aq;
                                if (racer5.entityKind == 0 && !um_i_356()) {
                                    var110 = racer5.characterType;
                                    u_aol_c[0].um_a_72(3);
                                    sprite = u_aol_c[0];
                                    graphics4 = GameEngine.graphics;
                                    text13 = String.valueOf(var107);
                                    int var111 = var109 + 10;
                                    int var112 = var22;
                                    String text15 = text13;
                                    Graphics g14 = graphics4;
                                    sprite.um_a_166(g14, text15, var112, var111, 20, true);
                                } else {
                                    u_aol_c[0].um_a_72(0);
                                    sprite = u_aol_c[0];
                                    graphics4 = GameEngine.graphics;
                                    text13 = String.valueOf(var107);
                                    int var115 = var109 + 10;
                                    int var116 = var22;
                                    String text16 = text13;
                                    Graphics g15 = graphics4;
                                    sprite.um_a_166(g15, text16, var116, var115, 20, true);
                                }

                                sprite = menuSprites[61];
                                graphics4 = GameEngine.graphics;
                                int var119 = var22 + var0 - (menuSprites[61].um_f_330(var110) >> 1);
                                int var120 = var109 + 15 - (menuSprites[61].um_g_339(var110) >> 1);
                                var107 = var119;
                                int var121 = var110;
                                Graphics g16 = graphics4;
                                sprite.um_a_163(g16, var121, var107, var120, 0, 0, 0);
                                sprite = u_aol_c[0];
                                graphics4 = GameEngine.graphics;
                                text13 = u_ai_P[u_ai_ab[var106]] + "";
                                var119 = var22 + var0 + (menuSprites[61].um_f_330(var110) << 1);
                                int var123 = var109 + 10;
                                int var124 = var119;
                                String text17 = text13;
                                Graphics g17 = graphics4;
                                sprite.um_a_166(g17, text17, var124, var123, 24, true);
                                u_aol_c[2].um_a_72(0);
                                if (u_ai_P[u_ai_ab[var106]] > 1) {
                                    sprite = u_aol_c[2];
                                    graphics4 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_244(64);
                                    var119 = var22 + var0 + (menuSprites[61].um_f_330(var110) << 1) + 20;
                                    int var127 = var109 + 10 + 5;
                                    int var128 = var119;
                                    String text18 = text13;
                                    Graphics g18 = graphics4;
                                    sprite.um_a_166(g18, text18, var128, var127, 20, true);
                                } else {
                                    sprite = u_aol_c[2];
                                    graphics4 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_244(65);
                                    var119 = var22 + var0 + (menuSprites[61].um_f_330(var110) << 1) + 20;
                                    int var131 = var109 + 10 + 5;
                                    int var132 = var119;
                                    String text19 = text13;
                                    Graphics g19 = graphics4;
                                    sprite.um_a_166(g19, text19, var132, var131, 20, true);
                                }
                            }
                    }

                    if (um_i_356() && (u_z_K || u_z_L)) {
                        u_aol_c[2].um_a_72(0);
                        sprite = u_aol_c[2];
                        Graphics graphics5 = GameEngine.graphics;
                        String text20 = GameEngine.um_b_244(50);
                        int var137 = DeviceConfig.screenWidth >> 1;
                        int var138 = DeviceConfig.screenHeight - 10;
                        int var139 = var137;
                        String text21 = text20;
                        Graphics g20 = graphics5;
                        sprite.um_a_166(g20, text21, var139, var138, 3, true);
                    }

                    return;
                case 1:
                    drawTimeResult(u_ai_s[playerRacer.racerId]);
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
            um_c_285(0, -1);
            u_z_am = true;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            um_g_341(milliToFixed(GameEngine.k_i_fe));
            if (justReleasedKey == 18 || km_C_10()) {
                um_g_340(46);
            }
        }

        if (var0 == 2) {
            GameEngine.graphics.setColor(0);
            GameEngine.graphics.fillRect(0, 0, screenWidth, screenHeight);
            String text = GameEngine.um_b_244(186);
            u_aol_c[2].um_a_72(1);
            short[] shorts = u_aol_c[2].um_a_149(text, 440);
            AnimatedSprite sprite = u_aol_c[2];
            int var5 = u_i_ct;
            int screenCenterX2 = screenCenterX;
            short[] shorts2 = shorts;
            String text2 = text;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, text2, shorts2, screenCenterX2, var5, 0, -1, 3, -1);
            if (um_i_356()) {
                u_aol_c[2].um_a_72(0);
                sprite = u_aol_c[2];
                Graphics graphics2 = GameEngine.graphics;
                String text3 = GameEngine.um_b_244(22);
                int var12 = DeviceConfig.screenWidth >> 1;
                screenCenterX2 = DeviceConfig.screenHeight - 30;
                int var13 = var12;
                text2 = text3;
                Graphics g = graphics2;
                sprite.um_a_166(g, text2, var13, screenCenterX2, 3, true);
            }
        }
    }

    private static void um_H_24(int var0) throws Exception {
        if (var0 == 0) {
            showOnDisplay();
            um_c_285(-1, -1);
            GameEngine.mapKey(false, 50, 1);
            GameEngine.mapKey(false, 52, 3);
            GameEngine.mapKey(false, 54, 4);
            GameEngine.mapKey(false, 56, 2);
            GameEngine.mapKey(false, 53, 5);
            u_z_as = false;
            saveGameData();
            InGamePromotion.um_a_147(GameEngine.um_b_244(149), 0);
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
                RaceEffects.effectPool[var6].um_a_85(34, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 3:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_85(35, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 4:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_85(31, 8, 5000, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 5:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_85(28, 0, 4200, 1);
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
                GameEngine.um_a_141(ints, 0, ints2, 0, var3);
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

    private static void um_a_212(int[] ints, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        if (var1 < var2 && var3 <= var4 && var5 <= var6) {
            var7 = DeviceConfig.screenWidth;
            var8 = DeviceConfig.screenHeight;
            if (var2 > 0 && var1 < var8) {
                var9 = u_i_cu;
                int var10 = u_i_cv;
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
                                int[] ints2 = u_ai_r;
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
                                                System.arraycopy(u_ai_x, 0, ints2, var22, var6);
                                            }
                                        }

                                        if (var12 != var4) {
                                            if (var12 > var4) {
                                                var12 = var4;
                                            } else {
                                                System.arraycopy(u_ai_x, 0, ints2, var22 + var12 - var10, var4 - var12);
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
                                    um_a_171(GameEngine.graphics, ints2, 0, var7, var10, var1, var7, var11, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static void um_b_274(boolean param0) { int var0 = param0 ? 1 : 0;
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
        int var13 = var4;
        int var14 = GameEngine.fixedToInt(playerRacer.segmentProgress * GameEngine.cos(var11 - GameEngine.ANGLE_90));
        if (playerRacer.segmentIndex != cameraSegment) {
            var14 += GameEngine.fixedToInt(GameEngine.cos(segmentSlope[cameraSegment] - cameraPitch - GameEngine.ANGLE_90) << 10);
        }

        int var15 = var3 - (var14 + maybeSmoothedPlayerValue);
        int var16 = 0;

        int var17;
        for (var17 = 0; var17 < 15; var17++) {
            k_as_l[var17] = 0;
            k_ai_aQ[var17] = var10;
            int var18 = -GameEngine.cos(var10 - GameEngine.ANGLE_90);
            var16 = GameEngine.cos(var11);
            var11 = GameEngine.cos(var11 - GameEngine.ANGLE_90);
            slotSegmentIndex[var17] = var9;
            slotCameraX[var17] = var12;
            slotCameraDepth[var17] = var13;
            maybeSlotCameraY[var17] = var15;
            slotDirX[var17] = var18;
            slotDirZ[var17] = var16;
            slotDirY[var17] = var11;
            var3 = var12 - roadHalfWidth;
            var0 = (var13);
            var1 = var15;
            var12 += convertFixedPointBits(var18, DeviceConfig.fixedPointShift, 10);
            var13 += convertFixedPointBits(var16, DeviceConfig.fixedPointShift, 10);
            var15 += convertFixedPointBits(var11, DeviceConfig.fixedPointShift, 10);
            var6 = var12 - roadHalfWidth;
            var7 = var13;
            var8 = var15;
            int var19 = var8;
            int var20 = var7;
            int var21 = var6;
            int var22 = var1;
            int var23 = var0;
            int var24 = var3;
            int var25 = var16;
            int var26 = var13;
            int var27 = var17;
            k_ai_aJ[var27] = 0;
            k_ai_aA[var27] = 0;
            if (var20 >= 200) {
                if (var23 < 200) {
                    var24 += (var21 - var24) * (200 - var23) / (var20 - var23);
                    var22 += (var19 - var22) * (200 - var23) / (var20 - var23);
                    var23 = 200;
                }

                var1 = maybeCameraPresetParam;
                var0 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var23;
                int var28 = maybeCameraPreset - GameEngine.fixedToInt(var22 * var0);
                int var29 = screenCenterX + GameEngine.fixedToInt(var24 * var0);
                int var30;
                if ((var30 = GameEngine.fixedToInt((roadHalfWidth << 1) * var0)) < 50) {
                    var29 += var30 - 50 >> 1;
                    var30 = 50;
                } else if (var30 > 3200) {
                    int var31 = var30 - 3200;
                    var29 += (var31 >> 1) + var31 * cameraLateral / (roadHalfWidth << 1);
                    var30 = 3200;
                }

                k_ai_aH[var27] = var29;
                k_ai_aI[var27] = var28;
                k_ai_aJ[var27] = var30;
            }

            if (var20 >= 200) {
                if ((var23 = var26 - convertFixedPointBits(var25, DeviceConfig.fixedPointShift, 10)) < 10) {
                    var23 = 10;
                }

                int maybeCameraPresetParam2 = maybeCameraPresetParam;
                k_ai_aE[var27] = Math.abs((maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var23);
                if (var23 < 200) {
                    var23 = 200;
                }

                var0 = (maybeCameraPresetParam);
                k_ai_aA[var27] = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var23;
            }

            var9 = nextSegment(var9);
            var10 += segmentCurve[var9];
            var11 = segmentSlope[var9] - cameraPitch;
        }

        k_ai_aJ[var17] = 0;
        k_ai_aA[var17] = 0;
        if (var7 >= 200 && var16 > 0) {
            var10 = maybeCameraPresetParam;
            int var33 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var7;
            int var34 = maybeCameraPreset - GameEngine.fixedToInt(var8 * var33);
            int var35 = screenCenterX + GameEngine.fixedToInt(var6 * var33);
            var10 = GameEngine.fixedToInt((roadHalfWidth << 1) * var33);
            slotCameraX[var17] = var12;
            slotCameraDepth[var17] = var13;
            maybeSlotCameraY[var17] = var15;
            if (var10 < 50) {
                var35 += var10 - 50 >> 1;
                var10 = 50;
            }

            k_ai_aH[var17] = var35;
            k_ai_aI[var17] = var34;
            k_ai_aJ[var17] = var10;
            k_ai_aA[var17] = var33;
        }

        var0 = (cameraSegment);
        var1 = cameraSegment;

        for (int var36 = 0; var36 < 15; var36++) {
            if (++var1 >= segmentCount) {
                var1 = 0;
            }

            for (int var37 = 0; var37 < 4; var37++) {
                var3 = var37;
                var11 = var0;
                if ((u_ab_o[var11 * 3] & 1 << var3) != 0 && segmentRoadsideImage[(var0 << 1) + 1] != 5) {
                    var3 = var37 << 1;
                    boolean var38 = true;
                    int var39 = u_as_l[(var0 << 3) + var3 + 1];
                    var9 = slotCameraX[var36] + ((slotCameraX[var36 + 1] - slotCameraX[var36]) * var39 >> 10) + u_as_l[(var0 << 3) + var3];
                    var10 = maybeSlotCameraY[var36] + ((maybeSlotCameraY[var36 + 1] - maybeSlotCameraY[var36]) * var39 >> 10);
                    if ((var39 = var39 + slotCameraDepth[var36]) < 200) {
                        if ((var6 = um_j_368(var0, var37)) >= 0 && var36 < 14) {
                            var12 = var6 << 1;
                            var13 = slotCameraDepth[var36 + 1] + u_as_l[(var1 << 3) + var12 + 1];
                            var15 = slotCameraX[var36 + 1]
                                + (slotCameraX[var36 + 2] - slotCameraX[var36 + 1]) * u_as_l[(var1 << 3) + var12 + 1] / 1024
                                + u_as_l[(var1 << 3) + var12];
                            var7 = maybeSlotCameraY[var36 + 1]
                                + (maybeSlotCameraY[var36 + 2] - maybeSlotCameraY[var36 + 1]) * u_as_l[(var1 << 3) + var12 + 1] / 1024;
                            var9 += (var15 - var9) * (200 - var39) / (var13 - var39);
                            var10 += (var7 - var10) * (200 - var39) / (var13 - var39);
                            var39 = 200;
                        } else {
                            var38 = false;
                        }
                    }

                    if (var38) {
                        var16 = maybeCameraPresetParam;
                        var6 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var39;
                        u_ai_ay[(var36 << 3) + var3 + 1] = maybeCameraPreset - GameEngine.fixedToInt(var10 * var6);
                        u_ai_ay[(var36 << 3) + var3] = screenCenterX + GameEngine.fixedToInt(var9 * var6);
                        u_ai_az[(var36 << 2) + var37] = GameEngine.fixedToInt(var6 * 16);
                    } else {
                        u_ai_az[(var36 << 2) + var37] = 0;
                    }
                } else {
                    u_ai_az[(var36 << 2) + var37] = 0;
                }
            }

            var0 = (var1);
        }

        int var40 = 0;
        int var41 = 0;
        int var42 = 0;
        int var43 = u_i_eR;
        if (u_i_eR < k_ai_aI[15]) {
            var43 = k_ai_aI[15];
        }

        GameEngine.graphics.setColor(k_ai_al[5]);
        GameEngine.graphics.fillRect(0, 0, DeviceConfig.screenWidth, var43);
        if (u_i_eN >= 0) {
            if ((var6 = menuSprites[u_i_eN].um_a_62()) > 2) {
                if ((raceFrameCount & 2) == 0 && ++u_i_ea > var6 - 1) {
                    u_i_ea -= var6 - 1;
                }
            } else if (var6 > 1) {
                u_i_ea = 1;
            }

            boolean var44 = (raceFrameCount & 2) == 0 && var6 == 2 || var6 > 2;
            var13 = u_i_eO;
            AnimatedSprite sprite = menuSprites[u_i_eN];
            var3 = var43;
            var11 = u_i_eQ;
            var16 = var13;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, var16, var11, var3, 0, 0, 0);
            if (var44) {
                sprite = menuSprites[u_i_eN];
                int var47 = var43;
                var8 = u_i_eQ;
                var7 = u_i_ea;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_163(graphics2, var7, var8, var47, 0, 0, 0);
            }

            if (u_i_eQ > 0) {
                sprite = menuSprites[u_i_eN];
                int var49 = u_i_eQ - u_i_eS;
                var14 = var43;
                int var50 = var49;
                var13 = var13;
                Graphics graphics3 = GameEngine.graphics;
                sprite.um_a_163(graphics3, var13, var50, var14, 0, 0, 0);
                if (var44) {
                    sprite = menuSprites[u_i_eN];
                    var49 = u_i_eQ - u_i_eS;
                    int var52 = var43;
                    int var53 = var49;
                    var50 = u_i_ea;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.um_a_163(graphics4, var50, var53, var52, 0, 0, 0);
                }
            } else if (u_i_eQ + u_i_eS < DeviceConfig.screenWidth) {
                sprite = menuSprites[u_i_eN];
                int var55 = u_i_eQ + u_i_eS;
                int var56 = var43;
                int var57 = var55;
                int var58 = var13;
                Graphics graphics5 = GameEngine.graphics;
                sprite.um_a_163(graphics5, var58, var57, var56, 0, 0, 0);
                if (var44) {
                    sprite = menuSprites[u_i_eN];
                    var55 = u_i_eQ + u_i_eS;
                    int var60 = var43;
                    int var61 = var55;
                    int var62 = u_i_ea;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.um_a_163(graphics6, var62, var61, var60, 0, 0, 0);
                }
            }
        }

        if (u_image_a != null) {
            var6 = u_image_a.getWidth();
            var12 = DeviceConfig.screenWidth / var6;

            for (int var64 = 0; var64 < var12; var64++) {
                GameEngine.graphics.drawImage(u_image_a, var64 * var6, var43 - 20, 0);
            }
        }

        um_e_325(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        var42 = 1;
        var42 = 0;
        int var65 = 0;
        int var66 = 0;
        int var67 = 0;
        int var68 = 0;
        int var69 = 0;
        int var70 = 0;
        int var71 = 0;
        int var72 = 0;
        k_i_dQ = u_i_ft;
        var41 = u_i_ft;
        var40 = u_i_fv - u_i_fn;
        var4 = u_i_fr;
        var3 = var40 + var4;
        int var73 = 0;
        int var74 = 0;
        boolean var75 = u_ab_u != null;

        for (int var76 = 14; var76 >= 0; var76--) {
            boolean var77 = false;
            boolean var78 = false;
            int var79;
            if (k_ai_aJ[var76] != 0 && k_ai_aJ[var76 + 1] != 0 && Math.abs(var79 = k_ai_aQ[var76]) < u_i_cf) {
                var17 = slotSegmentIndex[var76];
                if (var75) {
                    var73 = u_ab_u[var17];
                    var74 = u_ab_u[(var17 + 1) % segmentCount];
                }

                k_ai_aB[var76] = var41;
                k_ai_aC[var76] = var40;
                k_ai_aD[var76] = var4;
                var43 = k_ai_aH[var76];
                var9 = k_ai_aI[var76];
                var10 = k_ai_aJ[var76];
                var11 = k_ai_aH[var76 + 1];
                var6 = k_ai_aI[var76 + 1];
                var12 = k_ai_aJ[var76 + 1];
                int var80 = segmentRoadFlags[var17] & 1;
                int var81 = segmentRoadFlags[var17] >> 1 & 1;
                if (var80 <= 0 && var81 <= 0) {
                    var15 = var43;
                    var7 = var11;
                    var16 = var10;
                    var11 = var12;
                    k_ai_aF[var76] = -roadHalfWidth;
                    k_ai_aG[var76] = roadHalfWidth;
                } else if (var80 + var81 >= laneDivisions) {
                    var15 = var43 + (var10 >> 1);
                    var7 = var11 + (var12 >> 1);
                    var16 = 0;
                    var11 = 0;
                } else {
                    int var82 = var10 / laneDivisions;
                    var14 = var12 / laneDivisions;
                    var8 = var82 * var80;
                    int var83 = var14 * var80;
                    var15 = var43 + var8;
                    var16 = var10 - (var8 + var82 * var81);
                    var7 = var11 + var83;
                    var11 = var12 - (var83 + var14 * var81);
                    k_ai_aF[var76] = -roadHalfWidth + laneWidth * var80;
                    k_ai_aG[var76] = roadHalfWidth - laneWidth * var81;
                }

                if (var80 != var66 || var81 != var67) {
                    var70 = 0;
                }

                var66 = var80;
                var67 = var81;
                if (var9 >= u_i_fu && var6 <= u_i_ft) {
                    int var84;
                    if ((var10 = slotCameraDepth[var76]) > k_i_dI) {
                        var84 = (var10 - k_i_dI << 8) / (15360 - k_i_dI);
                    } else {
                        var84 = 0;
                    }

                    if (var6 < u_i_fu) {
                        var6 = u_i_fu;
                    }

                    if (k_ai_aD[var76] > 0) {
                        var42 = (var17 & 1) == 0 ? 0 : 1;
                        var65 = getRoadPaletteValue(2, var17, var42);
                        var42 = getRoadPaletteValue(1, var17, var42);
                        var65 = blendColors(k_i_dG, var65, var84);
                        var42 = blendColors(k_i_dG, var42, var84);
                        var80 = getRoadPaletteValue(2, var17, 2);
                        var12 = getRoadPaletteValue(1, var17, 2);
                        var80 = blendColors(k_i_dG, var80, var84);
                        var12 = blendColors(k_i_dG, var12, var84);
                        if ((k_ab_o[var17] & 192) == 64) {
                            var14 = k_ab_o[var17] & 15;
                            var8 = k_aai_E[var14][var17 & 1] & 16777215;
                            boolean var85 = false;
                            boolean var86 = false;
                            var43 = (var17 + 1) % segmentCount;
                            if ((k_ab_o[var43] & 192) != 64) {
                                var85 = true;
                                var86 = true;
                                var70 = 0;
                            } else if ((k_ab_j[k_ab_o[var43] & 15] & 1) == 0 && (k_ab_j[var14] & 1) != 0) {
                                var85 = true;
                                var70 = 0;
                            } else if ((k_ab_j[k_ab_o[var43] & 15] & 2) == 0 && (k_ab_j[var14] & 2) != 0) {
                                var86 = true;
                                var70 = 0;
                            }

                            if (((var10 = k_aai_E[var14][var17 & 1]) & 16777215) != 16711935) {
                                var10 = blendColors(k_i_dH, var10, var84);
                            }

                            var84 = k_ai_aL[var14];
                            var81 = k_ai_aA[var76];
                            if ((var70 == 0)) {
                                var71 = 0;
                                var72 = 0;
                                byte var87 = k_ab_j[var14];
                                var13 = k_ai_aA[var76 + 1];
                                int var88 = GameEngine.fixedToInt(var84 * var13);
                                if ((var87 & 1) != 0) {
                                    var68 = var7 - var88;
                                    var71 = 1;
                                }

                                if ((var87 & 2) != 0) {
                                    var69 = var7 + var11 + var88;
                                    var72 = 1;
                                }

                                var70 = 1;
                            }

                            var84 = GameEngine.fixedToInt(var84 * var81);
                            var43 = 0;
                            if (var8 != 1193046) {
                                if (((var71) != 0)) {
                                    int var89 = var68;
                                    var68 = var8 = var15 - var84;
                                    int var90 = var15 + 4;
                                    int var91 = var7 + 4;
                                    int var92 = var12;
                                    boolean var93 = var85;
                                    int var94 = var10;
                                    int var95 = var42;
                                    int var96 = var40;
                                    int var97 = var6;
                                    int var98 = var9;
                                    int var99 = var91;
                                    int var100 = var90;
                                    int var101 = var89;
                                    int var102 = var8;
                                    int var103 = var98;
                                    int var104;
                                    int var105;
                                    int var106;
                                    if (var101 > var102) {
                                        if (var102 < var96) {
                                            var103 = var97 + (var98 - var97) * (var96 - var101) / (var102 - var101) + 1;
                                            var102 = var96;
                                        }

                                        var103--;
                                        var104 = var102;
                                        var106 = var103;
                                        var105 = var101;
                                    } else {
                                        if (var101 < var96) {
                                            var101 = var96;
                                        }

                                        var104 = var101;
                                        var106 = var97;
                                        var105 = var102;
                                    }

                                    int var107;
                                    if ((var107 = Math.max(var100, var99)) > var96) {
                                        if (var105 > var96) {
                                            if (var93) {
                                                GameEngine.graphics.setColor(var92);
                                                int var108 = var101;
                                                fillRectClipped(0, var97, Math.max(var102, var108), u_i_ft - var97);
                                            }

                                            if (var102 > var101) {
                                                GameEngine.graphics.setColor(var94);
                                                um_a_90(var105, var103, var101, var97, var104, var103);
                                                fillRectClipped(var104, var103, var105 - var104, u_i_ft - var103);
                                            }

                                            GameEngine.graphics.setColor(var95);
                                            um_a_90(var105, var103, var101, var97, var102, var106);
                                            if (var103 != var98) {
                                                fillRectClipped(var104, var103, var105 - var104, var98 - var103);
                                            }
                                        }

                                        GameEngine.graphics.setColor(var95);
                                        if (var107 > var105) {
                                            fillRectClipped(var105, var97, var107 - var105, var98 - var97);
                                        }
                                    }

                                    var77 = true;
                                    int var109 = var7;
                                    var43 = Math.max(var15, var109);
                                }

                                if (((var72) != 0)) {
                                    int var110 = var69;
                                    var69 = var8 = var15 + var16 + var84;
                                    int var111 = var15 + var16 - 4;
                                    int var112 = var7 + var11 - 4;
                                    int var113 = var80;
                                    boolean var114 = var86;
                                    int var115 = var10;
                                    int var116 = var65;
                                    int var117 = var3;
                                    int var118 = var43;
                                    int var119 = var6;
                                    int var120 = var9;
                                    int var121 = var112;
                                    int var122 = var111;
                                    int var123 = var110;
                                    int var124 = var8;
                                    int var125 = var120;
                                    int var126;
                                    int var127;
                                    int var128;
                                    if (var123 < var124) {
                                        if (var124 > var117) {
                                            var125 = var119 + (var120 - var119) * (var117 - var123) / (var124 - var123) + 1;
                                            var124 = var117;
                                        }

                                        var125--;
                                        var126 = var124;
                                        var127 = var123;
                                        var128 = var125;
                                    } else {
                                        if (var123 > var117) {
                                            var123 = var117;
                                        }

                                        var126 = var123;
                                        var127 = var124;
                                        var128 = var119;
                                    }

                                    int var129;
                                    if ((var129 = Math.min(var122, var121)) < var117) {
                                        if (var127 < var117) {
                                            if (var114) {
                                                GameEngine.graphics.setColor(var113);
                                                int var130 = var123;
                                                int var131 = Math.min(var124, var130);
                                                int var132 = var123;
                                                fillRectClipped(var131, var119, u_i_fr - Math.min(var124, var132), u_i_ft - var119);
                                            }

                                            if (var124 < var123) {
                                                GameEngine.graphics.setColor(var115);
                                                um_a_90(var127, var125, var123, var119, var126, var125);
                                                fillRectClipped(var127, var125, var126 - var127, u_i_ft - var125);
                                            }

                                            GameEngine.graphics.setColor(var116);
                                            um_a_90(var127, var125, var123, var119, var124, var128);
                                            if (var125 != var120) {
                                                fillRectClipped(var123, var125, var126 - var127, var120 - var125);
                                            }
                                        }

                                        GameEngine.graphics.setColor(var116);
                                        if (var129 < var127) {
                                            if (var129 < var118) {
                                                var129 = var118;
                                            }

                                            fillRectClipped(var129, var119, var127 - var129, var120 - var119);
                                        }
                                    }

                                    var78 = true;
                                }
                            } else {
                                if (((var71) != 0)) {
                                    var77 = true;
                                }

                                if (((var72) != 0)) {
                                    var78 = true;
                                }
                            }
                        }

                        int var133 = var74;
                        int var134 = var73;
                        int var135 = var65;
                        int var136 = var42;
                        int var137 = var3;
                        int var138 = var40;
                        int var139 = var6;
                        int var140 = var9;
                        int var141 = var11;
                        int var142 = var16;
                        int var143 = var7;
                        int var144 = var15;
                        boolean var145 = var78;
                        boolean var146 = var77;
                        boolean groundHillFalling = isGroundHillFalling(var134);
                        boolean groundHillFalling2 = isGroundHillFalling(var133);
                        var134 = (var134 & 127) << 1;
                        var133 = (var133 & 127) << 1;
                        boolean var149 = var134 != 0 && !groundHillFalling;
                        boolean var150 = var133 != 0 && !groundHillFalling2;
                        if (!var146) {
                            int var151 = Math.min(Math.max(var144, var143) + 4, var137);
                            if (var138 < var151) {
                                int var152 = var136;
                                GameEngine.graphics.setColor(var136);
                                if (!groundHillFalling && !groundHillFalling2) {
                                    fillRectClipped(var138, var139, var151 - var138, var140 - var139);
                                } else if (var134 != 0 && var144 > var138) {
                                    int var153 = var140 - GameEngine.fixedToInt(GameEngine.tan(var134) * (var144 - var138 + 4));
                                    if (var140 >= u_i_ft && var153 < u_i_ft) {
                                        int var154 = u_i_fH;
                                        GameEngine.graphics.setColor(var154);
                                        um_a_90(var138, var153, var138, var140, var144, var140);
                                    }

                                    GameEngine.graphics.setColor(var152);
                                    um_a_90(var138, var153, var144, var140, var143, var139);
                                    if (var133 != 0) {
                                        int var155;
                                        if ((var155 = var139 - GameEngine.fixedToInt(GameEngine.tan(var133) * (var143 - var138 + 4))) < var153) {
                                            um_a_90(var138, var153, var143, var139, var138, var155);
                                        }
                                    } else if (var139 < var153) {
                                        um_a_90(var138, var139, var138, var153, var143, var139);
                                    }
                                } else {
                                    fillRectClipped(var138, var139, var151 - var138, var140 - var139);
                                    if (var133 != 0) {
                                        int var156 = var139 - GameEngine.fixedToInt(GameEngine.tan(var133) * (var143 - var138 + 4));
                                        um_a_90(var138, var156, var138, var139, var143, var139);
                                    }
                                }
                            }
                        }

                        if (!var145) {
                            var144 += var142;
                            var143 += var141;
                            int var157 = Math.max(Math.min(var144, var143) - 4, var138);
                            if (var137 > var157) {
                                int var158 = var135;
                                GameEngine.graphics.setColor(var135);
                                if (!var149 && !var150) {
                                    fillRectClipped(var157, var139, var137 - var157, var140 - var139);
                                } else if (var134 != 0 && var144 < var137) {
                                    int var159 = var140 - GameEngine.fixedToInt(GameEngine.tan(var134) * (var137 - var144 + 4));
                                    GameEngine.graphics.setColor(var158);
                                    if (var140 >= u_i_ft && var159 < u_i_ft) {
                                        int var160 = u_i_fI;
                                        GameEngine.graphics.setColor(var160);
                                        um_a_90(var144, var140, var137, var140, var137, var159);
                                    }

                                    um_a_90(var144, var140, var137, var159, var143, var139);
                                    if (var133 != 0) {
                                        int var161;
                                        if (var137 > var143
                                            && (var161 = var139 - GameEngine.fixedToInt(GameEngine.tan(var133) * (var137 - var143 + 4))) < var159) {
                                            um_a_90(var143, var139, var137, var159, var137, var161);
                                        }
                                    } else if (var139 < var159) {
                                        um_a_90(var143, var139, var137, var159, var137, var139);
                                    }
                                } else {
                                    fillRectClipped(var157, var139, var137 - var157, var140 - var139);
                                    if (var133 != 0 && var137 > var143) {
                                        int var162 = var139 - GameEngine.fixedToInt(GameEngine.tan(var133) * (var137 - var143 + 4));
                                        um_a_90(var137, var162, var143, var139, var137, var139);
                                    }
                                }
                            }
                        }
                    }
                }

                if (var9 >= u_i_ft) {
                    if (var75 && u_ab_u[var17] != 0) {
                        u_i_fH = var42;
                        u_i_fI = var65;
                    } else {
                        u_i_fH = 16711935;
                        u_i_fI = 16711935;
                    }
                }

                if (var76 + 1 < 15) {
                    var17 = slotSegmentIndex[var76 + 1];
                }

                if ((k_ab_o[var17] & 32) != 0) {
                    var70 = 0;
                }
            }
        }

        k_ai_aC[15] = var40;
        k_ai_aD[15] = var4;
        var42 = cameraSegment - 1;
        int[] ints = u_ai_aC;
        int[] ints2 = u_ai_r;
        var10 = u_i_dT;
        var43 = u_i_dU;
        int var165 = UIfc_j.u_i_a;
        int var166 = 240;
        u_i_dP = 240;
        u_i_dQ = var165;
        u_i_dR = var43;
        u_i_dS = var10;
        u_ai_aA = ints2;
        var10 = ints2.length;
        var14 = 0;
        int[] ints3 = ints2;

        while (var14 + u_i_bv <= var10) {
            System.arraycopy(u_ai_x, 0, ints3, var14, u_i_bv);
            var14 += u_i_bv;
        }

        if (var14 < var10) {
            System.arraycopy(u_ai_x, 0, ints3, var14, var10 - var14);
        }

        u_ai_aB = ints;
        u_z_ab = false;

        for (int var168 = 0; var168 < 15; var168++) {
            if (++var42 >= segmentCount) {
                var42 = 0;
            }

            for (int var169 = 0; var169 < 4; var169++) {
                if (u_ai_az[(var168 << 2) + var169] != 0 && (var17 = um_j_368(var42, var169)) >= 0 && u_ai_az[(var168 + 1 << 2) + var17] != 0) {
                    var41 = var169 << 1;
                    var43 = u_ai_ay[(var168 << 3) + var41 + 1];
                    var9 = u_ai_ay[(var168 << 3) + var41] - u_ai_az[(var168 << 2) + var169];
                    var10 = u_ai_ay[(var168 << 3) + var41] + u_ai_az[(var168 << 2) + var169];
                    var11 = var17 << 1;
                    var6 = u_ai_ay[(var168 + 1 << 3) + var11] - u_ai_az[(var168 + 1 << 2) + var17];
                    var12 = u_ai_ay[(var168 + 1 << 3) + var11] + u_ai_az[(var168 + 1 << 2) + var17];
                    if ((var13 = u_ai_ay[(var168 + 1 << 3) + var11 + 1]) < var43
                        && var43 > 0
                        && (var10 > 0 || var12 > 0)
                        && var13 < DeviceConfig.screenHeight
                        && (var9 < DeviceConfig.screenWidth || var6 < DeviceConfig.screenHeight)) {
                        int var170 = var13 - k_ai_aI[15];
                        int var171 = var43 - k_ai_aI[15];
                        byte var172 = 4;
                        var13 = var171;
                        int var173 = var10;
                        var10 = var9;
                        var43 = var170;
                        var165 = var12;
                        var166 = var6;
                        new StringBuffer().append("drawXPerspective the topY is").append(var43).append(". The bottomY is ").append(var13);
                        var14 = var13 - var43;
                        int var174 = 1 << DeviceConfig.fixedPointShift;
                        int var175 = ((var41 = var10 - var166) << DeviceConfig.fixedPointShift) / var14;
                        int var176 = ((var41 = var173 - var165) << DeviceConfig.fixedPointShift) / var14;
                        if (var43 < 0) {
                            var166 = GameEngine.fixedToInt((var166 << DeviceConfig.fixedPointShift) - var175 * var43);
                            var165 = GameEngine.fixedToInt((var165 << DeviceConfig.fixedPointShift) - var176 * var43);
                            var43 = 0;
                        }

                        if (var13 > u_i_dQ) {
                            var13 = u_i_dQ;
                        }

                        var67 = 0;
                        var66 = 0 << DeviceConfig.fixedPointShift;
                        var69 = var166 << DeviceConfig.fixedPointShift;
                        var70 = var165 << DeviceConfig.fixedPointShift;
                        int var177 = var43;
                        int var178 = var43 * u_i_dP;

                        while (var177 < var13) {
                            var71 = GameEngine.fixedToInt(var69);
                            var72 = GameEngine.fixedToInt(var70);
                            if (var71 <= var72 && var72 >= 0 && var71 <= u_i_dP - 1) {
                                u_z_ab = true;
                                int var179;
                                var68 = (var179 = var67 * u_i_dR) << DeviceConfig.fixedPointShift;
                                int var180;
                                var73 = ((var180 = u_i_dR - 1) << DeviceConfig.fixedPointShift) / (var72 - var71);
                                if (var71 < 0) {
                                    var68 -= var71 * var73;
                                    var71 = 0;
                                }

                                if (var72 >= u_i_dP) {
                                    var72 = u_i_dP - 1;
                                }

                                while (var71 < var72) {
                                    var74 = GameEngine.fixedToInt(var68);
                                    u_ai_aA[var178 + var71] = u_ai_aB[var74];
                                    var68 += var73;
                                    var71++;
                                }
                            }

                            var69 += var175;
                            var70 += var176;
                            var178 += u_i_dP;
                            if ((var67 = GameEngine.fixedToInt(var66 += var174)) >= u_i_dS) {
                                var66 = (var67 -= u_i_dS) << DeviceConfig.fixedPointShift;
                            }

                            var177++;
                        }
                    }
                }
            }
        }

        if (u_z_ab) {
            int var181 = k_ai_aI[15];
            var6 = u_i_dQ;
            var41 = u_i_dP;
            var42 = var181;
            var11 = u_i_dP;
            int[] ints4 = u_ai_aA;
            Graphics graphics7 = GameEngine.graphics;
            GameEngine.um_a_172(GameEngine.graphics, ints4, 0, var11, 0, var42, var41, var6, true, true, 0);
            u_z_ab = false;
        }

        for (int var184 = 0; var184 < racers.length; var184++) {
            projectRaceEntity(racers[var184], true);
        }

        for (int var185 = 0; var185 < itemProjectiles.length; var185++) {
            if (itemProjectiles[var185].isActive) {
                projectRaceEntity(itemProjectiles[var185], true);
            }
        }

        if (u_i_dO == 1) {
            um_ar_234();
        }

        um_c_296(false);
        RaceEffects.um_h_346();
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

    static int um_f_330(int var0) {
        return maybeBranchTableA[2];
    }

    static int um_g_339(int var0) {
        return maybeBranchTableA[3];
    }

    static int um_h_348(int var0) {
        return maybeBranchTableB[0];
    }

    static int um_i_357(int var0) {
        return maybeBranchTableB[1];
    }

    private static void projectRaceEntity(RaceEntity racer, boolean param1) { int var1 = param1 ? 1 : 0;
        racer.visibleSlot = -1;
        if (racer.isActive) {
            var1 = ((var1) != 0) ? 0 : 16;
            int var2 = -1;

            for (int var3 = var1; var3 < var1 + 15; var3++) {
                if (racer.segmentIndex == slotSegmentIndex[var3]) {
                    var2 = var3;
                    break;
                }
            }

            if (var2 >= 0) {
                racer.visibleSlot = var2;
                if ((var2 < var1 + 15 - 1 || var2 == var1 + 15 - 1 && racer.segmentProgress < cameraProgress) && racer.projectToScreen(var2)) {
                    short var4 = k_as_l[var2];
                    RaceEntity[] var5 = k_aaos_a[var2];
                    int var6 = 0;
                    if (var4 < var5.length) {
                        while (var6 < var4 && var5[var6].segmentProgress >= racer.segmentProgress) {
                            var6++;
                        }

                        for (int var7 = var4; var7 > var6; var7--) {
                            var5[var7] = var5[var7 - 1];
                        }

                        var5[var6] = racer;
                        k_as_l[var2]++;
                    }
                }
            }
        }
    }

    private static void um_f_334(int var0, int var1) {
        int var2 = var0 - u_i_fn;
        int var3 = var1 - u_i_fo;
        int var4 = var2;
        GameEngine.graphics.translate(var4, var3);
        u_i_fn = var0;
        u_i_fo = var1;
    }

    private static void um_e_325(int var0, int var1, int var2, int var3) {
        int var4 = 0 - u_i_fn;
        var1 -= u_i_fo;
        var0 = var4;
        GameEngine.um_b_271(GameEngine.graphics, var0, var1, var2, var3);
    }

    private static void fillRectClipped(int var0, int var1, int var2, int var3) {
        int var4;
        int var5 = (var4 = GameEngine.um_a_159(GameEngine.graphics)) + GameEngine.um_c_293(GameEngine.graphics);
        int var6;
        int var7 = (var6 = GameEngine.um_b_269(GameEngine.graphics)) + GameEngine.um_d_313(GameEngine.graphics);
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
            GameEngine.um_c_295(GameEngine.graphics, var0, var1, var2, var3);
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

    private static int[] um_a_65() {
        if (u_aai_h == null) {
            u_aai_h = new int[1][1024];
        }

        return u_aai_h[0];
    }

    static void um_a_171(Graphics g, int[] ints, int var2, int var3, int var4, int var5, int var6, int var7, boolean param8) { int var8 = param8 ? 1 : 0;
        if ((var8 = ((var6 * var7))) <= 1024) {
            int[] ints2 = um_a_65();

            for (int var10 = 0; var10 < var8; var10++) {
                ints2[var10] = ints[var10];
            }

            ints = ints2;
            GameEngine.um_a_172(g, ints, 0, var3, var4, var5, var6, var7, true, true, 0);
        } else {
            int var11 = 1024 / var6;
            int var12 = 0;
            int[] ints3 = um_a_65();

            for (int var14 = 0; var14 < var7; var14 += var11) {
                if ((var8 = ((var7 - var14))) > var11) {
                    var8 = (var11);
                }

                for (int var15 = 0; var15 < var8 * var6; var15++) {
                    ints3[var15] = ints[var12 + var15];
                }

                var12 += var8 * var6;
                int var16 = var5 + var14;
                int var17 = var8;
                int var18 = var16;
                int[] ints4 = ints3;
                GameEngine.um_a_172(g, ints4, 0, var3, var4, var18, var6, var17, true, true, 0);
            }
        }
    }

    private static void drawSpeedLines() {
        if (playerRacer.boostTimer > 0) {
            int var0 = u_i_fr - 2;
            int var1 = u_i_fs - 2;
            int var2 = var0;
            int var3 = 1;
            int var4 = 1;
            int var5 = 1 - u_i_fn;
            var3 -= u_i_fo;
            var4 = var5;
            GameEngine.um_a_162(GameEngine.graphics, var4, var3, var2, var1);

            for (int var6 = 0; var6 < 10; var6++) {
                int var7;
                if ((((var7 = (((var6 % 2 == 1) ? 1 : 0) == 0) ? 1 : 0)) != 0) || playerRacer.driftDirection != 0) {
                    var2 = GameEngine.cos(u_aai_i[var6][0] - GameEngine.ANGLE_90) << 4;
                    var1 = GameEngine.cos(u_aai_i[var6][0]) << 4;
                    int var8 = (60 + u_aai_i[var6][1]) / 10;
                    if (u_aai_i[var6][0] >= 624 && u_aai_i[var6][0] <= 1416) {
                        var7 = playerRacer.driftDirection != 0 && (var7 != 0) ? 16740864 : 13683912;
                        GameEngine.graphics.setColor(var7);
                    } else {
                        var7 = playerRacer.driftDirection != 0 && ((var7) != 0) ? 16733184 : 16777215;
                        GameEngine.graphics.setColor(var7);
                    }

                    GameEngine.um_c_289(
                        RaceHudLayout.k_i_h + GameEngine.fixedToInt(var2 * 20),
                        RaceHudLayout.k_i_i + GameEngine.fixedToInt(var1 * 20),
                        RaceHudLayout.k_i_h - u_i_cg + GameEngine.fixedToInt(var2 * var8),
                        RaceHudLayout.k_i_i + GameEngine.fixedToInt(var1 * var8)
                    );
                }
            }

            um_e_325(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        }
    }

    private static void randomizeSpeedLines() {
        for (int var0 = 0; var0 < 10; var0++) {
            u_aai_i[var0][0] = GameEngine.randomRange(0, GameEngine.ANGLE_FULL_CIRCLE);
            u_aai_i[var0][1] = GameEngine.randomRange(0, 50);
        }
    }

    private static void um_c_296(boolean var0) { Image image = null;
        if (u_i_Y > 0 && (u_i_Y = u_i_Y - frameDeltaFixed) < 0) {
            u_i_Y = 0;
        }

        u_z_a = false;
        u_i_cg = (slotCameraX[3] - slotCameraX[0]) / 10;

        for (int var1 = 12; var1 >= 0; var1--) {
            for (byte var2 = 0; var2 <= (var0 ? 16 : 0); var2 += 16) {
                int var3 = var1 + var2;
                int var4 = slotSegmentIndex[var3];
                um_e_325(0, 0, DeviceConfig.screenWidth, k_ai_aB[var3]);
                int var5;
                if ((var2 == 0 || slotSegmentIndex[var3] != slotSegmentIndex[var3 - var2]) && Math.abs(var5 = k_ai_aQ[var3]) < u_i_cf) {
                    for (int var6 = 0; var6 < objectSlotsPerSegment; var6++) {
                        short var7;
                        if ((var7 = k_as_n[var4 * objectSlotsPerSegment + var6]) != 0 && var3 <= var2 + 15 && (var7 & '\uf000') == 4096 && (var7 & 768) != 0
                            )
                         {
                            drawSceneryObjectIfVisible(var7, var3, 0);
                        }
                    }
                }
            }
        }

        int var8 = 1;
        k_i_dQ = u_i_ft;
        int var9 = u_i_ft;
        int var10 = u_i_fv - u_i_fn;
        var8 = u_i_fr;

        for (int var11 = 0; var11 < 15; var11++) {
            int var12;
            if (k_ai_aJ[var11] != 0 && k_ai_aJ[var11 + 1] != 0 && Math.abs(var12 = k_ai_aQ[var11]) < u_i_cf) {
                int var13 = slotSegmentIndex[var11];
                k_ai_aB[var11] = var9;
                k_ai_aC[var11] = var10;
                k_ai_aD[var11] = var8;
                int var14 = k_ai_aH[var11];
                int var15 = k_ai_aI[var11];
                int var16 = k_ai_aJ[var11];
                int var17 = k_ai_aH[var11 + 1];
                int var18 = k_ai_aI[var11 + 1];
                int var19 = k_ai_aJ[var11 + 1];
                int var20 = segmentRoadFlags[var13] & 1;
                int var21 = segmentRoadFlags[var13] >> 1 & 1;
                if (var15 >= u_i_fu && var18 <= u_i_ft) {
                    if (var15 < var18) {
                        if (var15 < var9) {
                            var9 = var15 + 1;
                        }

                        k_ai_aB[var11] = var9;
                    } else if (var15 >= var18) {
                        int var22 = var15;
                        if (var15 >= k_i_dQ) {
                            var22 = k_i_dQ - 1;
                        } else if (var22 >= u_i_ft) {
                            var22 = u_i_ft - 1;
                        }

                        if (var18 < u_i_fu) {
                            var18 = u_i_fu;
                        }

                        if (var22 >= var18 && k_ai_aD[var11] > 0) {
                            var12 = (var17 - var14 << 16) / (var18 - var15 - 1);
                            int var23 = (var19 - var16 << 16) / (var18 - var15 - 1);
                            var14 = (var14 << 16) + (var22 - var15) * var12;
                            var16 = (var16 << 16) + (var22 - var15) * var23;
                            if (var20 + var21 >= laneDivisions) {
                                k_i_dQ = var18;
                            } else {
                                if (segmentRoadsideImage[(var13 << 1) + 1] != 6) {
                                    Image[] images = k_aaimage_a[segmentRoadsideImage[var13 << 1]];

                                    while (var22 >= var18) {
                                        var19 = 0;

                                        int var25;
                                        int var26;
                                        do {
                                            var25 = var13 = var16 >> 16;
                                            var13 >>= 1;
                                            var13 -= 50;
                                            if ((var13 = (var13 >> 3) + var19++) >= images.length - 1) {
                                                var13 = images.length - 1;
                                                var26 = (image = images[var13]).getWidth() << 1;
                                                break;
                                            }

                                            if (var13 < 0) {
                                                var13 = 0;
                                            }
                                        } while ((var26 = (image = images[var13]).getWidth() << 1) < var25);

                                        var26 -= var25;
                                        var19 = var14 >> 16;
                                        int var28 = var26 >> 1;
                                        var26 = k_as_k[var13] * var20;
                                        var19 += var26;
                                        int var29;
                                        var25 = (var29 = var25 - var26) - var21 * k_as_k[var13];
                                        if ((var26 = var19 - k_ai_aC[var11]) < 0) {
                                            var25 += var26;
                                            var28 -= var26;
                                            var19 = k_ai_aC[var11];
                                        }

                                        if ((var26 = k_ai_aC[var11] + k_ai_aD[var11] - (var19 + var25)) < 0) {
                                            var25 += var26;
                                        }

                                        if (var25 > 0) {
                                            var26 = var25;
                                            if (var28 + var26 > image.getWidth()) {
                                                var26 = image.getWidth() - var28;
                                            }

                                            if (var19 + var26 > 0) {
                                                GameEngine.graphics.setClip(var19, var22, var26, 1);
                                                GameEngine.graphics.drawImage(image, var19 - var28, var22, 0);
                                                GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                                            }

                                            if (var19 + var26 < DeviceConfig.screenWidth) {
                                                var13 = var25 - var26;
                                                GameEngine.drawRegion(image, image.getWidth() - var13, 0, var13, 1, 2, var19 + var26, var22, 20);
                                            }
                                        }

                                        var22--;
                                        var14 -= var12;
                                        var16 -= var23;
                                    }
                                } else {
                                    GameEngine.graphics.setColor(4009287);
                                    GameEngine.graphics.fillRect(-10, var18, screenWidth + 20, var15 - var18);
                                }

                                k_i_dQ = var22 + 1;
                            }
                        }
                    }
                }
            }
        }

        k_ai_aC[15] = var10;
        k_ai_aD[15] = var8;

        for (int var30 = 12; var30 >= 0; var30--) {
            for (byte var31 = 0; var31 <= (var0 ? 16 : 0); var31 += 16) {
                int var32 = var30 + var31;
                int var33;
                if ((var31 == 0 || slotSegmentIndex[var32] != slotSegmentIndex[var32 - var31]) && Math.abs(var33 = k_ai_aQ[var32]) < u_i_cf) {
                    um_e_325(0, 0, DeviceConfig.screenWidth, k_ai_aB[var32]);
                    var33 = slotSegmentIndex[var32];
                    var8 = slotCameraDepth[var32];
                    if (var33 == 0 && var8 > 200) {
                        var8 = 16777215;
                        drawStartLineRow(3, var32, var8);
                        drawStartLineRow(2, var32, var8);
                        drawStartLineRow(1, var32, var8);
                        drawStartLineRow(0, var32, var8);
                    }

                    for (int var34 = 0; var34 < objectSlotsPerSegment; var34++) {
                        int var35;
                        if ((var35 = k_as_n[var33 * objectSlotsPerSegment + var34]) != 0 && var32 <= var31 + 15) {
                            if ((var35 & 61440) == 20480) {
                                drawSceneryObjectIfVisible(7, var32, -2560 + ((var35 & 15) << 9));
                            } else if ((var35 & 61440) == 28672) {
                                drawSceneryObjectIfVisible(8, var32, -1536 + ((var35 & 15) << 9));
                            } else if ((var35 & 61440) != 16384 && (var35 & 61440) != 40960) {
                                if ((var35 & 61440) == 4096) {
                                    boolean var36 = (var35 & 0xFF) == u_i_U;
                                    boolean var37 = (var35 & 2048) != 0;
                                    if ((var35 & 0xFF) > 3 && !var36) {
                                        if ((var35 & 768) == 0) {
                                            drawSceneryObjectIfVisible(var35, var32, 0);
                                        }
                                    } else if (selectedEventCategory == 0 && var36 && var36 && k_ai_aP[var33] != 1) {
                                        if (var37) {
                                            if (u_i_T > roadHalfWidth - laneWidth || u_i_T < -roadHalfWidth + laneWidth) {
                                                u_i_T = (u_i_dM = -u_i_dM) > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints = RaceEffects.projectToScreen(var32, u_i_T, 0, 0);
                                            var35 = u_i_dM > 0 ? 1 : 0;
                                            if (ints != null && movingHazardAnimator != null) {
                                                movingHazardAnimator.um_b_254(ints[0], ints[1], Math.min(ints[2], 4096), var35);
                                            }

                                            if (gameState == 42) {
                                                u_i_T = u_i_T + u_i_dM;
                                            }
                                        } else {
                                            if (u_i_S > roadHalfWidth - laneWidth || u_i_S < -roadHalfWidth + laneWidth) {
                                                u_i_S = (u_i_dL = -u_i_dL) > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints2 = RaceEffects.projectToScreen(var32, u_i_S, 0, 0);
                                            var35 = u_i_dL > 0 ? 1 : 0;
                                            if (ints2 != null && movingHazardAnimator != null) {
                                                movingHazardAnimator.um_b_254(ints2[0], ints2[1], Math.min(ints2[2], 4096), var35);
                                            }

                                            if (gameState == 42) {
                                                u_i_S = u_i_S + u_i_dL;
                                            }
                                        }
                                    }
                                } else if ((var35 & 61440) == 8192) {
                                    var9 = var32;
                                    short var40 = (short)var35;
                                    var10 = (var35 & 3840) >> 8;
                                    int var41 = 0;
                                    if (raceVariantIndex[var41] == var10) {
                                        var35 = (short)(var40 & 255);
                                        var41 = (byte)0;
                                        int[][] ints3 = eventExtraInts[raceTrackIndex[var41]];
                                        var41 = (byte)0;
                                        int var43;
                                        var41 = ((var43 = ints3[raceVariantIndex[var41]][var35]) & 28672) >> 12;
                                        int var44 = (var43 & 256);
                                        boolean var45 = (var43 & 32768) != 0;
                                        if ((
                                                var41 == playerRacer.lap
                                                    || var45
                                                    || var41 == playerRacer.lap + 1 && playerRacer.segmentIndex + 15 >= segmentCount + slotSegmentIndex[var9]
                                            )
                                            && ((var44 != 0) && u_i_dO == 2 || (var44 == 0))) {
                                            int var46 = var43 & 3072;
                                            if ((var43 & 0xFF000000) == -16777216) {
                                                int var47;
                                                switch (var47 = var43 & 0xFF) {
                                                    case 1:
                                                        if (selectedEventCategory != 6 || tutorialStep == 4) {
                                                            int var48 = var43;
                                                            var35 = (short)(var9);
                                                            var10 = (var48 & 983040) >> 16;
                                                            var9 = -1536 + (var10 << 9);
                                                            int[] ints4;
                                                            if ((ints4 = RaceEffects.projectToScreen(var35, var9, 0, 0)) != null
                                                                && RaceEffects.k_ob_a != null
                                                                && (k_ab_m[slotSegmentIndex[var35]] & 1 << var10) == 0) {
                                                                if (u_ai_d[var10] != -99999) {
                                                                    u_ai_d[var10] = var9;
                                                                }

                                                                u_z_a = true;
                                                                RaceEffects.k_ob_a.um_b_254(ints4[0], ints4[1], Math.min(ints4[2], 4096), 0);
                                                            }
                                                        }
                                                        break;
                                                    case 2:
                                                    case 10:
                                                        if (var47 == 10
                                                            ? selectedEventCategory != 6 || tutorialStep >= 8
                                                            : selectedEventCategory != 6 || tutorialStep >= 7) {
                                                            boolean var50 = var47 == 10;
                                                            int var51 = var43;
                                                            var35 = (short)(var9);
                                                            var9 = (var51 & 983040) >> 16;
                                                            var44 = -1536 + (var9 << 9);
                                                            int[] ints5;
                                                            if ((ints5 = RaceEffects.projectToScreen(var35, var44, 0, 0)) != null
                                                                && RaceEffects.sharedAnimatorB != null
                                                                && RaceEffects.sharedAlphaAnimatorB != null
                                                                && (k_ab_n[slotSegmentIndex[var35]] & 1 << var9) == 0) {
                                                                if (var50) {
                                                                    RaceEffects.sharedAlphaAnimatorB.um_b_254(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                } else {
                                                                    RaceEffects.sharedAnimatorB.um_b_254(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case 3:
                                                    case 11:
                                                        if (selectedEventCategory != 6) {
                                                            int var53 = laneWidth >> 1;
                                                            int var54 = (var43 & 983040) >> 16;
                                                            drawBoostPad(var53 + var54 * laneWidth - roadHalfWidth, var9, var47 == 11);
                                                        }
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 9:
                                                    default:
                                                        break;
                                                    case 7:
                                                        if (selectedEventCategory != 6 || tutorialStep >= 8) {
                                                            drawSceneryObjectIfVisible(7, var9, -2560 + ((var43 & 983040) >> 16 << 9));
                                                        }
                                                        break;
                                                    case 8:
                                                        drawSceneryObjectIfVisible(8, var9, -1536 + ((var43 & 983040) >> 16 << 9));
                                                }
                                            } else if ((var43 & 0xFF) > 3) {
                                                um_h_353(var43, var9, 0, var46);
                                            }
                                        }
                                    }
                                }
                            } else if (selectedEventCategory != 6) {
                                var9 = laneWidth >> 1;
                                var10 = var35 & 15;
                                drawBoostPad(var9 + var10 * laneWidth - roadHalfWidth, var32, (var35 & 61440) == 40960);
                            }
                        }
                    }

                    if (dynamicRoadObjects != null) {
                        for (byte var55 = 0; var55 < dynamicRoadObjects.length; var55 += 4) {
                            var9 = dynamicRoadObjects[var55] & 65535;
                            var10 = dynamicRoadObjects[var55] >>> 24;
                            int var56 = dynamicRoadObjects[var55] >> 16 & 0xFF;
                            int[] ints6;
                            if (var9 == var33
                                && (
                                        ints6 = RaceEffects.projectToScreen(
                                            var32, dynamicRoadObjects[var55 + 1], dynamicRoadObjects[var55 + 2], dynamicRoadObjects[var55 + 3]
                                        )
                                    )
                                    != null) {
                                switch (var10) {
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                        RaceEffects.um_a_89(var56, ints6[0], ints6[1], Math.min(ints6[2] << 1, 4096), 1);
                                        break;
                                    default:
                                        new StringBuffer().append("some added item to be draw. type:").append(var10);
                                }
                            }
                        }
                    }
                }
            }

            for (byte var58 = 0; var58 <= (var0 ? 16 : 0); var58 += 16) {
                int var59 = var30 + var58;
                um_e_325(0, 0, DeviceConfig.screenWidth, k_ai_aB[var59]);
                int var60;
                if ((var58 == 0 || slotSegmentIndex[var59] != slotSegmentIndex[var59 - var58])
                    && Math.abs(var60 = k_ai_aQ[var59]) < u_i_cf
                    && var59 <= var58 + 15) {
                    RaceEntity[] var61 = k_aaos_a[var59];
                    short var62 = k_as_l[var59];

                    for (int var63 = 0; var63 < var62; var63++) {
                        var61[var63].um_a_63();
                    }
                }
            }
        }

        um_e_325(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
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
        um_a_90(var8, var5, var12, var10, var13, var10);
        um_a_90(var8, var5, var13, var10, var9, var5);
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
                um_a_90(var8, var5, var12, var10, var13, var10);
                um_a_90(var8, var5, var13, var10, var9, var5);
                var8 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam2);
                var9 = screenCenterX + GameEngine.fixedToInt((var3 - (var6 >> 1)) * maybeCameraPresetParam2);
                var12 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam3);
                var13 = screenCenterX + GameEngine.fixedToInt((var3 - (var6 >> 1)) * maybeCameraPresetParam3);
                um_a_90(var8, var5, var12, var10, var13, var10);
                um_a_90(var8, var5, var13, var10, var9, var5);
            }
        }
    }

    private static void loadDriverStats() {
        if (u_aai_j == null) {
            int var0;
            u_aai_j = new int[var0 = um_h_345()][24];
            u_aaai_c = new int[var0][2][];

            try {
                GameEngine.um_a_144("/3");

                for (int var1 = 0; var1 < var0; var1++) {
                    GameEngine.um_w_425(var1);
                    u_aai_j[var1][1] = GameEngine.readByte() & 0xFF;
                    u_aai_j[var1][2] = GameEngine.readByte() & 0xFF;
                    u_aai_j[var1][3] = GameEngine.readByte() & 0xFF;
                    u_aai_j[var1][4] = GameEngine.readByte() & 0xFF;
                    u_aai_j[var1][5] = GameEngine.readShortLE();
                    u_aai_j[var1][6] = GameEngine.readShortLE();
                    u_aai_j[var1][0] = kmhToFixedMetersPerSecond(GameEngine.readShortLE());
                    int var2 = GameEngine.readByte() & 0xFF;
                    u_aaai_c[var1][0] = new int[var2 + 1];
                    u_aaai_c[var1][0][0] = 0;

                    for (int var3 = 0; var3 < var2; var3++) {
                        u_aaai_c[var1][0][var3 + 1] = kmhToFixedMetersPerSecond(GameEngine.readShortLE());
                    }

                    var2 = GameEngine.readByte() & 0xFF;
                    u_aaai_c[var1][1] = new int[var2 + 1];
                    u_aaai_c[var1][1][0] = 0;

                    for (int var4 = 0; var4 < var2; var4++) {
                        u_aaai_c[var1][1][var4 + 1] = milliToFixed(GameEngine.readShortLE());
                    }

                    u_aai_j[var1][7] = GameEngine.readShortLE() << DeviceConfig.fixedPointShift;
                    int[] ints = u_aai_j[var1];
                    int var6 = GameEngine.readShortLE();
                    byte var7 = 8;
                    ints[8] = convertFixedPointBits(var6, 8, DeviceConfig.fixedPointShift);
                    u_aai_j[var1][9] = (GameEngine.readByte() & 0xFF) * GameEngine.ANGLE_FULL_CIRCLE / 360;
                    u_aai_j[var1][10] = GameEngine.readShortLE();
                    u_aai_j[var1][11] = GameEngine.readByte() & 0xFF;

                    for (int var8 = 0; var8 < 11; var8++) {
                        u_aai_j[var1][var8 + 12] = GameEngine.readByte() & 0xFF;
                    }

                    u_aai_j[var1][23] = (GameEngine.readByte() & 0xFF) * 10;
                }

                GameEngine.closePackStream();
                return;
            } catch (Exception e) {
            }
        }
    }

    static final void applyDriverStats(int var0, RaceEntity racer) {
        if (u_aai_j == null) {
            loadDriverStats();
        }

        int var2 = u_aaai_c[var0][0].length;
        racer.gearTopSpeeds = new int[var2];

        for (int var3 = 0; var3 < var2; var3++) {
            racer.gearTopSpeeds[var3] = u_aaai_c[var0][0][var3];
        }

        racer.maybeBoostSpeedLimit = racer.getTopSpeed() + racer.getTopSpeed() / 10;
        var2 = u_aaai_c[var0][1].length;
        racer.gearAccelResistance = new int[var2];

        for (int var4 = 0; var4 < var2; var4++) {
            racer.gearAccelResistance[var4] = u_aaai_c[var0][1][var4];
            if (racer.gearAccelResistance[var4] == 0) {
                racer.gearAccelResistance[var4] = 5000;
            }
        }

        racer.baseDeceleration = u_aai_j[var0][7];
        racer.baseSteeringRate = u_aai_j[var0][9];
        racer.mass = u_aai_j[var0][10];
        racer.driftMinSpeed = RacerTuning.DRIFT_MIN_SPEED;
        racer.hitboxWidths = new int[12];

        for (int var5 = 0; var5 < 12; var5++) {
            racer.hitboxWidths[var5] = u_aai_j[var0][var5 + 12];
        }

        racer.um_a_89(0, 0, 0, 0, 0);
    }

    private static int getDriverSpriteId(int var0) {
        return u_aai_j[getDriverField(var0, 0)][1];
    }

    private static int getDriverSecondarySpriteId(int var0) {
        return u_aai_j[getDriverField(var0, 0)][2];
    }

    private static int getDriverPortraitSpriteId(int var0) {
        return u_aai_j[getDriverField(var0, 0)][3];
    }

    private static int getDriverNameTextId(int var0) {
        return u_aai_j[getDriverField(var0, 0)][5];
    }

    private static int getCharacterTypeForSprite(int var0) {
        switch (var0) {
            case 41:
                return 0;
            case 42:
            case 44:
            case 46:
            case 48:
            case 50:
            default:
                return 0;
            case 43:
                return 1;
            case 45:
                return 5;
            case 47:
                return 2;
            case 49:
                return 4;
            case 51:
                return 3;
        }
    }

    static RaceEntity um_a_71(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (racers[var1].racerId == var0) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void km_aa_354() {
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
        if (u_ai_af != null) {
            u_ai_af = null;
        }

        u_ai_af = new int[10];

        for (int var0 = 0; var0 < u_ai_af.length; var0++) {
            u_ai_af[var0] = -1;
        }

        u_ai_af[0] = u_i_bw;
        u_i_ch = 1;

        for (int var1 = 0; var1 < racers.length - 1; var1++) {
            racers[var1].racerId = var1;

            int var2;
            do {
                var2 = u_i_bw;
                int var3 = 0;

                int var4;
                while (true) {
                    if (var3 >= u_aas_a.length) {
                        var4 = -1;
                        break;
                    }

                    short var5 = u_as_e[var3];
                    if (var2 < var5) {
                        var4 = var3;
                        break;
                    }

                    var2 -= var5;
                    var3++;
                }

                var2 = var4;
                short var6 = u_as_e[var2];
                int var7 = 0;

                for (int var8 = 0; var8 < var2; var8++) {
                    var7 += u_as_e[var8];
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

                for (int var15 = 0; var15 < u_ai_af.length; var15++) {
                    if (u_ai_af[var15] == var13) {
                        var14 = true;
                        break;
                    }
                }

                if (!var14) {
                    u_ai_af[u_i_ch] = var13;
                    u_i_ch++;
                    var4 = var13;
                } else {
                    var4 = -1;
                }

                var2 = var4;
                racers[var1].k_i_aq = var2;
            } while (racers[var1].k_i_aq == -1);

            racers[var1].spriteId = getDriverSpriteId(var2);
            racers[var1].maybeSecondarySpriteId = getDriverSecondarySpriteId(var2);
            racers[var1].driverName = GameEngine.um_b_244(getDriverNameTextId(var2));
            racers[var1].characterType = getCharacterTypeForSprite(racers[var1].spriteId);
            racers[var1].initAsAiRacer(var1);
            if (selectedEventCategory == 6) {
                racers[var1].isActive = false;
            }
        }
    }

    private static void km_ad_360() {
        playerRacer.paletteIndex = 0;
        menuSprites[playerSpriteId].um_a_72(0);
        menuSprites[playerSpriteId].um_a_82(0, 1, 127);
        playerRacer.allStarAnimFrameCount = menuSprites[playerSpriteId].um_a_67(3);
        playerRacer.allStarLoopFrames = 1;

        for (int var0 = 0; var0 < 10; var0++) {
            UCls_c.um_a_81(playerSpriteId, var0, 4);
        }

        UCls_c.um_b_252(playerSpriteId, 4, 4);

        for (int var1 = 43; var1 <= 48; var1++) {
            UCls_c.um_a_81(playerSpriteId, var1, 4);
        }

        UCls_c.um_a_81(playerSpriteId, 23, 4);
        UCls_c.um_b_252(playerSpriteId, 2, 4);
        UCls_c.um_b_252(playerSpriteId, 5, 4);
        RaceEntity.k_ok_a = menuSprites[playerSpriteId];
        RaceEntity.k_ok_b = menuSprites[52];
        RaceEntity.k_i_aa = menuSprites[playerSpriteId].um_a_67(2);
        RaceEntity.k_ok_c = menuSprites[57];
        RaceEntity.k_oo_g = new AlphaSpriteAnimator(playerSpriteId, 2, RacerTuning.WALL_CRASH_TIME, 1, false);
        RaceEntity.k_oo_h = new SpriteAnimator(53, 0, RacerTuning.WALL_CRASH_TIME, 1, false);
    }

    private static void setupAiKartSprites() {
        for (int var0 = 0; var0 < racers.length; var0++) {
            int var1 = racers[var0].spriteId;
            if (racers[var0].spriteId != playerSpriteId) {
                racers[var0].paletteIndex = 0;
                racers[var0].allStarAnimFrameCount = menuSprites[var1].um_a_67(3);
                racers[var0].allStarLoopFrames = 1;
                menuSprites[racers[var0].spriteId].um_a_82(0, 1, 127);
                UCls_c.um_a_81(var1, 5, 4);
                UCls_c.um_a_81(var1, 2, 4);
            }
        }

        for (int i = 0; i < um_h_345(); i++) {
            int var3;
            if ((var3 = getDriverSpriteId(i)) != playerSpriteId) {
                unloadMenuSprite(var3);
            }
        }
    }

    private static void setupProjectileSprites() {
        for (int var0 = 0; var0 < u_ai_ae.length; var0++) {
            int var1 = menuSprites[u_ai_ae[var0]].um_a_62();

            for (int var2 = 0; var2 < var1; var2++) {
                UCls_c.um_a_81(u_ai_ae[var0], var2, 4);
            }
        }

        for (int var3 = 0; var3 < u_ai_ae.length; var3++) {
            unloadMenuSprite(u_ai_ae[var3]);
        }
    }

    private static void um_L_34() {
        requireMenuSprite(playerSpriteId);
        requireMenuSprite(55);
        requireMenuSprite(52);
        requireMenuSprite(57);
        requireMenuSprite(58);
        requireMenuSprite(31);
        requireMenuSprite(32);
        requireMenuSprite(34);
        requireMenuSprite(35);
        requireMenuSprite(33);
        requireMenuSprite(62);
        requireMenuSprite(14);
        requireMenuSprite(15);
        requireMenuSprite(12);
        if (selectedEventCategory == 6) {
            requireMenuSprite(13);
        }

        requireMenuSprite(30);
        requireMenuSprite(26);
        if (menuSprites[25] == null) {
            requireMenuSprite(25);
        }

        requireMenuSprite(27);
        requireMenuSprite(28);
        requireMenuSprite(56);
        requireMenuSprite(29);

        for (int var0 = 0; var0 < u_ai_ae.length; var0++) {
            requireMenuSprite(u_ai_ae[var0]);
        }

        byte var1 = 0;
        if (raceEventType[var1] == 4) {
            requireMenuSprite(39);
        }

        for (int i = 0; i < um_h_345(); i++) {
            requireMenuSpriteWith(getDriverSpriteId(i), 1, false, false);
        }

        requireMenuSpriteWith(53, 1, false, false);
        requireMenuSprite(59);
        requireMenuSprite(64);
    }

    private static void releaseResultPicture(SoundManager var0) {
        if (var0 != null) {
            if (var0.sprite != null) {
                var0.sprite.um_a_63();
            }

            var0.sprite = null;
        }
    }

    private static void um_I_27(int var0) {
        switch (var0) {
            case 19:
                UCls_c.um_a_78(62, 22);
                prepareMenuSprite(62);
                return;
            case 20:
                prepareMenuSprite(14);
                prepareMenuSprite(15);
                menuSprites[12].um_a_85(0, 0, -1, -1);
                menuSprites[12].um_b_241();
                if (selectedEventCategory == 6) {
                    prepareMenuSprite(13);
                    return;
                }
                break;
            case 21:
                prepareMenuSprite(52);
                return;
            case 22:
                menuSprites[53].um_a_85(0, 0, -1, -1);
                menuSprites[53].um_b_241();
                menuSprites[32].um_a_78(0, 187);
                return;
            case 23:
                menuSprites[59].um_b_249(0, 1);
                prepareMenuSprite(59);
                return;
            case 24:
                var0 = -872415232 | maybeOverlayColor & 16777215;
                menuSprites[55].um_a_78(0, var0);
                prepareMenuSprite(55);
                prepareMenuSprite(64);
                menuSprites[64].um_a_85(0, 0, -1, -1);
                menuSprites[64].um_b_241();
                return;
            case 25:
                AnimatedSprite sprite;
                (sprite = menuSprites[26]).um_a_81(0, 18, -1);

                for (int var2 = 0; var2 <= 17; var2++) {
                    AnimatedSprite sprite2 = menuSprites[26];
                    int var4 = var2;
                    sprite2.um_a_81(0, var4, -1);
                }
            case 26:
        }
    }

    private static void um_d_315(boolean param0) { int var0 = param0 ? 1 : 0;
        switch (k_i_j) {
            case 0:
                if (((var0) != 0)) {
                    um_e_326(false);
                } else {
                    u_aaai_e = null;
                    unloadMenuSprite(1);
                    unloadMenuSprite(2);
                    unloadMenuSprite(3);
                    unloadMenuSprite(11);
                    unloadMenuSprite(60);

                    for (int i = 0; i < um_h_345(); i++) {
                        if ((var0 = ((getDriverSpriteId(i)))) >= 0) {
                            unloadMenuSprite(var0);
                        }

                        int var2;
                        if ((var2 = getDriverPortraitSpriteId(i)) >= 0 && i != u_i_bO) {
                            unloadMenuSprite(var2);
                        }
                    }

                    u_aimage_b[5] = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }
                }

                byte var3 = 0;
                int var4 = 0 + raceTrackIndex[var3];

                try {
                    GameEngine.um_a_144("/7");
                    byte[] bytes = GameEngine.um_a_74(var4);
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

                u_ai_r = AnimatedSprite.sharedDecodeBuffer;
                um_z_433();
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
                    slotSegmentIndex = new int[32];
                    slotCameraX = new int[32];
                    slotCameraDepth = new int[32];
                    maybeSlotCameraY = new int[32];
                    k_ai_aQ = new int[32];
                    slotDirX = new int[32];
                    slotDirZ = new int[32];
                    slotDirY = new int[32];
                    k_ai_aA = new int[32];
                    k_ai_aB = new int[32];
                    k_ai_aC = new int[32];
                    k_ai_aD = new int[32];
                    k_as_l = new short[32];
                    k_aaos_a = new RaceEntity[32][10];
                    k_ai_aH = new int[32];
                    k_ai_aI = new int[32];
                    k_ai_aJ = new int[32];
                    k_ai_aE = new int[32];
                    k_ai_aF = new int[32];
                    k_ai_aG = new int[32];
                    u_ai_bc = new int[4];
                    return;
                }
                break;
            case 6:
                byte var9 = 0;
                um_J_30(raceTrackIndex[var9]);
                engineClassPercent = 70 + 15 * k_as_b[18];
                if (selectedEventCategory == 6) {
                    engineClassPercent = 70;
                    return;
                }
                break;
            case 7:
                GameEngine.um_a_144("/9");
                if (menuSprites[4] == null) {
                    menuSprites[4] = loadSpriteImpl(4, 1, 255, false, false);
                }

                if (u_i_eN >= 0) {
                    um_a_120(u_i_eN, false);
                }

                if (u_i_eU >= 0) {
                    um_a_120(u_i_eU, false);
                }

                GameEngine.closePackStream();
                u_i_fb = k_ai_al[5];
                k_i_dG = k_ai_al[7];
                k_i_dH = k_ai_al[9];
                if (u_i_eN < 0) {
                    u_i_eS = DeviceConfig.screenWidth << 1;
                }

                var0 = (u_i_eS);
                u_i_eT = (u_i_eS << DeviceConfig.fixedPointShift) / 360;
                u_i_fa = (u_i_eZ = DeviceConfig.screenWidth << 1) << DeviceConfig.fixedPointShift;
                if (u_i_eU >= 0) {
                    menuSprites[u_i_eU].um_a_85(0, 0, -1, -1);
                    menuSprites[u_i_eU].um_b_241();
                }

                k_aaimage_a = new Image[k_as_j.length][194];
                k_aimage_c = new Image[k_as_j.length];
                GameEngine.um_a_144("/10");
                k_i_k = 0;
                return;
            case 8:
                um_ao_231();
                if (u_aimage_a == null) {
                    u_aimage_a = new Image[3];
                }

                if (u_aai_k == null) {
                    u_aai_k = new int[3][];
                }

                try {
                    u_aimage_a[0] = loadImageFromPack(1);
                    u_aimage_a[1] = loadImageFromPack(2);
                    u_aimage_a[2] = loadImageFromPack(0);
                    break;
                } catch (Exception e2) {
                    return;
                }
            case 9:
                k_aimage_c[k_i_k] = loadImageFromPack(k_as_j[k_i_k]);
                if (++k_i_k < k_as_j.length) {
                    k_i_j--;
                    return;
                }

                k_i_k = 0;
                return;
            case 10:
                int var11 = k_i_k++;
                if (k_aimage_c[var11] != null) {
                    u_i_cu = k_aimage_c[var11].getWidth();
                    u_i_cv = k_aimage_c[var11].getHeight();
                    if (k_ai_am == null || k_ai_am.length != u_i_cu * u_i_cv) {
                        k_ai_am = null;
                        k_ai_am = new int[u_i_cu * u_i_cv];
                    }

                    getImageRgb(k_aimage_c[var11], k_ai_am, 0, u_i_cu, 0, 0, u_i_cu, u_i_cv);
                    k_aimage_c[var11] = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    var0 = 0;
                    int var12 = 0;
                    if (u_i_dO == 2) {
                        var12 = (u_i_dN - 50 << 7) / 100;
                        var0 = 1052693;
                    }

                    um_a_214(k_ai_am, k_aaimage_a[var11], 50, 1600, k_ai_al[3], k_ai_al[4], k_ai_al[2], var0, var12);
                }

                if (k_i_k < k_as_j.length) {
                    k_i_j--;
                    return;
                }

                k_i_k = 0;
                return;
            case 11:
                k_as_k = new short[194];

                for (int var13 = 0; var13 < 194; var13++) {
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
                GameEngine.um_j_363();
                GameEngine.um_a_147(u_str_l, 2);
                GameEngine.closePackStream();
                if (!u_z_G || u_i_bJ == 0) {
                    GameEngine.um_a_144("/3");
                    km_aa_354();
                    (playerRacer = new RaceEntity(0)).k_i_aq = getDriverField(u_i_bw, 0);
                    applyDriverStats(playerRacer.k_i_aq, playerRacer);
                    playerSpriteId = getDriverSpriteId(u_i_bw);
                    playerSecondarySpriteId = getDriverSecondarySpriteId(u_i_bw);
                    playerRacer.spriteId = playerSpriteId;
                    playerRacer.maybeSecondarySpriteId = playerSecondarySpriteId;
                    playerRacer.driverName = GameEngine.um_b_244(getDriverNameTextId(u_i_bw));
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
                if (!u_z_G || u_i_bJ == 0) {
                    um_H_22();
                }

                GameEngine.closePackStream();
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 14:
                GameEngine.um_j_363();
                GameEngine.um_a_147(u_str_l, 3);
                GameEngine.closePackStream();
                return;
            case 15:
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 16:
                um_L_34();
                GameEngine.um_a_144("/9");
                return;
            case 17:
                while (k_i_k < 65 && !u_az_a[k_i_k]) {
                    k_i_k++;
                    k_i_n++;
                }

                if (k_i_k < 65) {
                    boolean var15 = false;
                    if (k_i_k == 30) {
                        var15 = true;
                    }

                    um_a_120(k_i_k, var15);
                    u_az_a[k_i_k] = false;
                    k_i_k++;
                    k_i_j--;
                    return;
                }

                k_i_k = 0;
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
                um_I_27(k_i_j);
                return;
            case 27:
                u_ol_a = menuSprites[62];
                RaceEffects.km_a_87();
                RaceEntity.u_op_a = new AlphaSpriteAnimator(false);
                byte var16 = 0;
                um_W_58(raceTrackIndex[var16]);
                KCls_v.um_b_252(25, 0, 2);
                unloadMenuSprite(25);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                menuSprites[30].paletteCount = 1;
                KCls_v.um_b_252(30, 0, 6);
                KCls_v.um_b_252(30, 3, 2);
                KCls_v.um_b_252(30, 1, 5);
                KCls_v.um_b_252(30, 2, 2);
                KCls_v.um_b_252(27, 0, 6);
                unloadMenuSprite(27);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                KCls_v.um_b_252(31, 7, 6);
                KCls_v.um_b_252(31, 3, 6);
                UCls_c.um_b_252(31, 6, 6);
                KCls_v.um_a_81(31, 9, 6);
                UCls_c.um_b_252(31, 0, 6);
                UCls_c.um_b_252(31, 1, 6);
                UCls_c.um_b_252(31, 8, 6);
                UCls_c.um_b_252(31, 2, 6);
                unloadMenuSprite(31);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                UCls_c.um_b_252(58, 0, 4);
                unloadMenuSprite(58);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                KCls_v.um_b_252(32, 0, 5);
                UCls_c.um_b_252(32, 1, 6);
                unloadMenuSprite(32);
                UCls_c.um_b_252(28, 0, 6);
                unloadMenuSprite(28);
                UCls_c.um_b_252(34, 0, 6);
                unloadMenuSprite(34);
                KCls_v.um_b_252(56, 0, 2);
                KCls_v.um_b_252(56, 1, 2);
                KCls_v.um_b_252(56, 2, 2);
                unloadMenuSprite(56);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                UCls_c.um_b_252(35, 0, 6);
                unloadMenuSprite(35);
                UCls_c.um_b_252(33, 0, 6);
                unloadMenuSprite(33);
                UCls_c.um_a_78(29, 0);
                UCls_c.um_a_78(29, 1);
                UCls_c.um_a_78(29, 2);
                unloadMenuSprite(29);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                for (int var17 = 0; var17 < racers.length; var17++) {
                    racers[var17].u_op_b = new AlphaSpriteAnimator(false);
                    racers[var17].u_ob_a = new SpriteAnimator(false);
                    racers[var17].u_op_e = new AlphaSpriteAnimator(false);
                    racers[var17].u_op_d = new AlphaSpriteAnimator(false);
                    racers[var17].u_op_c = new AlphaSpriteAnimator(false);
                    racers[var17].u_ob_b = new SpriteAnimator(false);
                    racers[var17].u_op_f = new AlphaSpriteAnimator(false);
                }

                KCls_v.um_a_81(26, 21, 4);
                return;
            case 28:
                KCls_v.um_a_81(53, 0, 2);
                KCls_v.um_a_81(53, 1, 2);
                KCls_v.um_a_81(53, 2, 2);
                KCls_v.um_a_81(53, 3, 2);
                KCls_v.um_a_81(53, 4, 2);
                KCls_v.um_a_81(53, 5, 2);
                KCls_v.um_a_78(53, 0);
                unloadMenuSprite(53);
                return;
            case 29:
                setupAiKartSprites();
                setupProjectileSprites();
                return;
            case 30:
                km_ad_360();
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 31:
                k_i_k = 0;
                GameEngine.um_a_144("/12");
                return;
            case 32:
                um_ap_232();
                return;
            case 33:
                prepareRaceSprites();
                return;
            case 34:
                for (int var18 = 0; var18 < 92; var18++) {
                    int var19 = var18;
                    u_aol_b[var19] = null;
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 35:
                byte var20 = 0;
                switch (raceTrackSlot[var20]) {
                    case 0:
                        u_i_aE = 0;
                        return;
                    case 1:
                        u_i_aE = 1;
                        return;
                    case 2:
                    case 4:
                        u_i_aE = 2;
                        return;
                    case 3:
                    case 5:
                        u_i_aE = 3;
                    default:
                        return;
                }
            case 36:
                return;
            case 37:
                return;
            case 38:
                GameEngine.atan2(100, 0);
                u_i_Y = 0;
                return;
            case 39:
                isRaceLoaded = false;
        }
    }

    private static void um_e_326(boolean var0) {
        if (var0) {
            slotSegmentIndex = null;
            slotCameraX = null;
            slotCameraDepth = null;
            maybeSlotCameraY = null;
            k_ai_aQ = null;
            slotDirX = null;
            slotDirZ = null;
            slotDirY = null;
            k_ai_aA = null;
            k_ai_aB = null;
            k_ai_aC = null;
            k_ai_aD = null;
            k_as_l = null;
            k_aaos_a = null;
            k_ai_aH = null;
            k_ai_aI = null;
            k_ai_aJ = null;
            k_ai_aE = null;
            k_ai_aF = null;
            k_ai_aG = null;
            u_ai_bc = null;
            k_as_p = null;
        }

        u_ol_a = null;
        RaceEntity.k_ok_b = null;
        RaceEntity.k_ok_a = null;
        RaceEntity.u_op_a = null;
        RaceEntity.k_ok_c = null;
        RaceEntity.k_oo_g = null;
        RaceEntity.k_oo_h = null;
        unloadMenuSprite(playerSpriteId);
        unloadMenuSprite(55);
        unloadMenuSprite(52);
        unloadMenuSprite(57);
        unloadMenuSprite(56);
        unloadMenuSprite(58);
        unloadMenuSprite(31);
        unloadMenuSprite(32);
        unloadMenuSprite(34);
        unloadMenuSprite(35);
        unloadMenuSprite(33);
        unloadMenuSprite(14);
        unloadMenuSprite(62);
        UCls_c.um_b_249(62, 22);
        unloadMenuSprite(12);
        unloadMenuSprite(13);
        unloadMenuSprite(15);
        unloadMenuSprite(26);
        unloadMenuSprite(30);
        unloadMenuSprite(25);
        unloadMenuSprite(27);
        unloadMenuSprite(28);
        unloadMenuSprite(29);

        for (int var1 = 0; var1 < u_ai_ae.length; var1++) {
            unloadMenuSprite(u_ai_ae[var1]);
        }

        unloadMenuSprite(53);
        unloadMenuSprite(59);
        releaseResultPicture(u_ox_a);
        releaseResultPicture(null);
        unloadMenuSprite(64);
        KCls_v.um_b_249(53, 0);
        KCls_v.um_b_249(53, 1);
        KCls_v.um_b_249(53, 2);
        KCls_v.um_b_249(53, 3);
        KCls_v.um_b_249(53, 4);
        KCls_v.um_b_249(53, 5);
        KCls_v.um_c_285(53, 0);
        RaceEffects.um_f_328();
        if (u_i_V >= 0) {
            UCls_c.um_c_285(25, u_i_V);
        }

        UCls_c.um_c_285(58, 0);
        UCls_c.um_c_285(31, 0);
        if (u_az_c != null) {
            for (int var2 = 0; var2 < 92; var2++) {
                if (u_az_c[var2 << 2]) {
                    u_az_c[var2 << 2] = false;
                    if (u_az_c[(var2 << 2) + 1]) {
                        u_az_c[(var2 << 2) + 1] = false;
                        UCls_c.um_b_259(var2, 0, true);
                    } else {
                        u_az_c[(var2 << 2) + 1] = false;
                        UCls_c.um_a_107(var2, 0, true);
                    }
                }
            }
        }

        if (playerRacer != null) {
            for (int var3 = 0; var3 < 10; var3++) {
                UCls_c.um_b_249(playerSpriteId, var3);
            }

            for (int var4 = 43; var4 <= 48; var4++) {
                UCls_c.um_b_249(playerSpriteId, var4);
            }

            UCls_c.um_b_249(playerSpriteId, 23);
            UCls_c.um_c_285(playerSpriteId, 2);
            UCls_c.um_c_285(playerSpriteId, 5);
        }

        if (racers != null) {
            for (int var5 = 0; var5 < racers.length - 1; var5++) {
                if (racers[var5] != null) {
                    int var6 = racers[var5].spriteId;
                    UCls_c.um_b_249(racers[var5].spriteId, 5);
                    UCls_c.um_b_249(var6, 2);
                    UCls_c.um_b_249(var6, 13);
                    UCls_c.um_b_249(var6, 16);
                }
            }
        }

        KCls_v.um_c_285(25, 0);
        KCls_v.um_c_285(30, 0);
        KCls_v.um_c_285(30, 3);
        KCls_v.um_c_285(30, 1);
        KCls_v.um_c_285(30, 2);
        KCls_v.um_c_285(27, 0);
        KCls_v.um_c_285(31, 7);
        KCls_v.um_c_285(31, 3);
        UCls_c.um_c_285(31, 6);
        KCls_v.um_b_249(31, 9);
        UCls_c.um_c_285(31, 0);
        UCls_c.um_c_285(31, 1);
        UCls_c.um_c_285(31, 8);
        UCls_c.um_c_285(31, 2);
        UCls_c.um_c_285(58, 0);
        KCls_v.um_c_285(32, 0);
        UCls_c.um_c_285(32, 1);
        UCls_c.um_c_285(28, 0);
        UCls_c.um_c_285(34, 0);
        KCls_v.um_c_285(56, 0);
        KCls_v.um_c_285(56, 1);
        KCls_v.um_c_285(56, 2);
        UCls_c.um_c_285(35, 0);
        UCls_c.um_c_285(33, 0);
        UCls_c.um_b_249(29, 0);
        UCls_c.um_b_249(29, 1);
        UCls_c.um_b_249(29, 2);
        KCls_v.um_b_249(26, 21);
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        u_aai_h = null;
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

        if (u_i_eN >= 0) {
            unloadMenuSprite(u_i_eN);
        }

        if (u_i_eU >= 0) {
            unloadMenuSprite(u_i_eU);
        }

        u_ai_aC = null;
        k_ai_al = null;
        k_as_j = null;
        k_ai_aK = null;
        if (k_aaas_a != null) {
            for (int var9 = 0; var9 < k_aaas_a.length; var9++) {
                if (k_aaas_a[var9] != null) {
                    for (int var10 = 0; var10 < k_aaas_a[var9].length; var10++) {
                        k_aaas_a[var9][var10] = null;
                    }

                    k_aaas_a[var9] = null;
                }
            }

            k_aaas_a = null;
        }

        if (k_aas_f != null) {
            for (int var11 = 0; var11 < k_aas_f.length; var11++) {
                k_aas_f[var11] = null;
            }

            k_aas_f = null;
        }

        k_ai_aL = null;
        k_ab_j = null;
        if (k_aai_E != null) {
            for (int var12 = 0; var12 < k_aai_E.length; var12++) {
                k_aai_E[var12] = null;
            }

            k_aai_E = null;
        }

        k_ai_aM = null;
        k_ab_l = null;
        k_as_m = null;
        u_ai_bf = null;
        segmentCurve = null;
        segmentSlope = null;
        segmentRoadFlags = null;
        k_as_i = null;
        trackLongTableA = null;
        trackLongPairTable = null;
        k_ai_aN = null;
        k_ai_aO = null;
        k_ab_k = null;
        u_ab_u = null;
        segmentRoadsideImage = null;
        k_as_n = null;
        k_ab_o = null;
        k_ab_p = null;
        if (introCameraPaths != null) {
            for (int var13 = 0; var13 < introCameraPaths.length; var13++) {
                introCameraPaths[var13] = null;
            }

            introCameraPaths = null;
        }

        u_as_q = null;
        maybeBranchTableA = null;
        maybeBranchTableB = null;
        k_ai_am = null;
        k_aimage_c = null;
        u_aai_k = null;
        u_aimage_a = null;
        u_image_a = null;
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
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    private static Image loadImageFromPack(int var0) {
        if (var0 < 0) {
            return null;
        }

        byte[] bytes;
        Image image = Image.createImage(bytes = GameEngine.um_a_74(var0), 0, bytes.length);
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
        switch (k_i_j) {
            case 0:
                um_e_326(true);
                GameEngine.mapKey(false, 50, 8);
                GameEngine.mapKey(false, 52, 10);
                GameEngine.mapKey(false, 54, 12);
                GameEngine.mapKey(false, 56, 14);
                GameEngine.mapKey(false, 53, 11);
                um_z_433();
                return;
            case 1:
                GameEngine.um_a_147(u_str_l, 2);
                GameEngine.um_a_144("/6");
                GameEngine.um_w_425(0);
                int var0;
                u_aas_a = new short[var0 = GameEngine.readByte() & 0xFF][];
                u_as_d = new short[var0];
                u_as_e = new short[var0 + 1];
                u_aaab_a = new byte[var0][][];

                for (int var1 = 0; var1 < var0; var1++) {
                    for (int var2 = 0; var2 < 1; var2++) {
                        u_as_d[var1 + var2] = (short)GameEngine.readShortLE();
                    }
                }

                for (int var3 = 0; var3 < var0; var3++) {
                    int var4 = GameEngine.readByte() & 0xFF;
                    u_aas_a[var3] = new short[var4 * 10];
                    u_as_e[var3] = (short)var4;
                    u_aaab_a[var3] = new byte[var4][];

                    for (int var5 = 0; var5 < u_aas_a[var3].length; var5++) {
                        if (var5 % 10 == 9) {
                            u_aas_a[var3][var5] = (short)GameEngine.readShortLE();
                        } else {
                            u_aas_a[var3][var5] = (short)(GameEngine.readByte() & 0xFF);
                        }
                    }
                }

                for (int var6 = 0; var6 < var0; var6++) {
                    u_as_e[var0] = (short)(u_as_e[var0] + u_as_e[var6]);
                }

                for (int var7 = 0; var7 < var0; var7++) {
                    for (int var8 = 0; var8 < u_aaab_a[var7].length; var8++) {
                        int var9 = GameEngine.readByte() & 0xFF;
                        u_aaab_a[var7][var8] = new byte[var9];

                        for (int var10 = 0; var10 < var9; var10++) {
                            u_aaab_a[var7][var8][var10] = (byte)GameEngine.readByte();
                        }
                    }
                }

                u_as_f = new short[(GameEngine.readByte() & 0xFF) << 3];

                for (int var11 = 0; var11 < u_as_f.length; var11++) {
                    u_as_f[var11] = (short)readSignedByte();
                }

                int var12;
                u_aas_b = new short[var12 = GameEngine.readByte() & 0xFF][];
                u_as_g = new short[var12];

                for (int var13 = 0; var13 < var12; var13++) {
                    for (int var14 = 0; var14 < 1; var14++) {
                        u_as_g[var13 + var14] = (short)GameEngine.readShortLE();
                    }
                }

                for (int var15 = 0; var15 < var12; var15++) {
                    int var16 = GameEngine.readByte() & 0xFF;
                    u_aas_b[var15] = new short[var16 * 3];

                    for (int var17 = 0; var17 < u_aas_b[var15].length; var17++) {
                        u_aas_b[var15][var17] = (short)(GameEngine.readByte() & 0xFF);
                    }
                }

                int var18;
                u_aab_a = new byte[var18 = GameEngine.readByte() & 0xFF][var12 + 1];
                u_ab_g = new byte[var18];
                u_ab_h = new byte[var18 * 3];
                u_aab_b = new byte[var18][var12 * 3];
                u_aab_c = new byte[var18][];
                u_aab_d = new byte[var18][];
                u_aab_e = new byte[var18][];
                u_aaai_d = new int[var18][][];
                u_as_h = new short[var18];
                u_aas_c = new short[var18][];

                for (int var19 = 0; var19 < var18; var19++) {
                    for (int var20 = 0; var20 < 1; var20++) {
                        u_as_h[var19 + var20] = (short)GameEngine.readShortLE();
                    }
                }

                for (int var21 = 0; var21 < var18; var21++) {
                    for (int var22 = 0; var22 < var12 + 1; var22++) {
                        u_aab_a[var21][var22] = (byte)GameEngine.readByte();
                    }
                }

                for (int var23 = 0; var23 < var18; var23++) {
                    u_ab_g[var23] = (byte)GameEngine.readByte();
                }

                for (int var24 = 0; var24 < var18; var24++) {
                    u_aas_c[var24] = new short[u_ab_g[var24]];

                    for (int var25 = 0; var25 < u_aas_c[var24].length; var25++) {
                        u_aas_c[var24][var25] = (short)GameEngine.readShortLE();
                    }
                }

                for (int var26 = 0; var26 < u_ab_h.length; var26++) {
                    if (var26 == 1) {
                        u_ab_h[var26] = (byte)readSignedByte();
                    } else {
                        u_ab_h[var26] = (byte)GameEngine.readByte();
                    }
                }

                for (int var27 = 0; var27 < var18; var27++) {
                    for (int var28 = 0; var28 < u_aab_b[var27].length; var28++) {
                        if (var27 == 1) {
                            u_aab_b[var27][var28] = (byte)readSignedByte();
                        } else {
                            u_aab_b[var27][var28] = (byte)GameEngine.readByte();
                        }
                    }
                }

                for (int var29 = 0; var29 < var18; var29++) {
                    u_aab_c[var29] = new byte[u_ab_g[var29] * 3];

                    for (int var30 = 0; var30 < u_aab_c[var29].length; var30++) {
                        if (var29 == 1) {
                            u_aab_c[var29][var30] = (byte)readSignedByte();
                        } else {
                            u_aab_c[var29][var30] = (byte)GameEngine.readByte();
                        }
                    }
                }

                for (int var31 = 0; var31 < var18; var31++) {
                    u_aab_d[var31] = new byte[u_ab_g[var31]];

                    for (int var32 = 0; var32 < u_aab_d[var31].length; var32++) {
                        u_aab_d[var31][var32] = (byte)GameEngine.readByte();
                    }
                }

                for (int var33 = 0; var33 < var18; var33++) {
                    u_aab_e[var33] = new byte[u_ab_g[var33]];

                    for (int var34 = 0; var34 < u_aab_e[var33].length; var34++) {
                        u_aab_e[var33][var34] = (byte)GameEngine.readByte();
                    }
                }

                for (int var35 = 0; var35 < var18; var35++) {
                    u_aaai_d[var35] = new int[u_ab_g[var35]][];

                    for (int var36 = 0; var36 < u_aaai_d[var35].length; var36++) {
                        int var37 = GameEngine.readByte() & 0xFF;
                        u_aaai_d[var35][var36] = new int[var37 * 13];

                        for (int var38 = 0; var38 < u_aaai_d[var35][var36].length; var38++) {
                            if (var38 % 13 == 11 || var38 % 13 == 12) {
                                u_aaai_d[var35][var36][var38] = GameEngine.readIntLE();
                            } else if (var38 % 13 == 9) {
                                u_aaai_d[var35][var36][var38] = GameEngine.readShortLE();
                            } else {
                                u_aaai_d[var35][var36][var38] = readSignedByte();
                            }
                        }
                    }
                }

                int var39;
                u_aas_d = new short[var39 = GameEngine.readByte() & 0xFF][];
                u_as_i = new short[var39];

                for (int var40 = 0; var40 < var39; var40++) {
                    for (int var41 = 0; var41 < 1; var41++) {
                        u_as_i[var40 + var41] = (short)GameEngine.readShortLE();
                    }
                }

                for (int var42 = 0; var42 < var39; var42++) {
                    int var43 = GameEngine.readByte() & 0xFF;
                    u_aas_d[var42] = new short[var43 * 5];

                    for (int var44 = 0; var44 < u_aas_d[var42].length; var44++) {
                        u_aas_d[var42][var44] = (short)(GameEngine.readByte() & 0xFF);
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
                byte[] bytes = new byte[u_as_f.length / 8 * 7];
                byte[] bytes2 = new byte[u_as_f.length / 8 * 7];
                GameEngine.um_a_144("/14");

                for (int var47 = 0; var47 < u_as_f.length / 8; var47++) {
                    var0 = var47;
                    short var48;
                    if ((var48 = u_as_f[(var0 << 3) + 1]) != -1) {
                        GameEngine.um_w_425(var48);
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
                    if (k_ai_d != null) {
                        if (bytes3 != null && bytes3[0] == k_ai_d.length) {
                            for (int var65 = 0; var65 < k_ai_d.length; var65++) {
                                k_ai_d[var65] = readIntLE(bytes3, 1 + (var65 << 2));
                            }
                        } else {
                            um_o_397();
                        }
                    }

                    byte[] bytes4 = GameEngine.loadRms("Sonic_Racing_Mode_Record");
                    if (k_ai_e != null) {
                        if (bytes4 != null && bytes4[0] == k_ai_e.length + k_ai_f.length) {
                            for (int var67 = 0; var67 < k_ai_e.length; var67++) {
                                k_ai_e[var67] = readIntLE(bytes4, 1 + (var67 << 2));
                            }

                            for (int var68 = 0; var68 < k_ai_f.length; var68++) {
                                k_ai_f[var68] = readIntLE(bytes4, 1 + (var68 << 2) + (k_ai_e.length << 2));
                            }
                        } else {
                            um_n_391();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

                for (int var70 = 0; var70 < u_as_f.length / 8; var70++) {
                    var0 = um_E_14(var70);
                    var39 = GameEngine.fixedDivide(u_i_dZ, u_i_dV);
                    GameEngine.um_a_144("/13");
                    GameEngine.um_w_425(var0);
                    if (u_aaai_e == null) {
                        u_aaai_e = new int[6][3][];
                    }

                    u_aaai_e[var0][0] = new int[36];
                    u_aaai_e[var0][1] = new int[36];
                    u_aaai_e[var0][2] = new int[36];

                    for (int var71 = 0; var71 < 36; var71++) {
                        u_aaai_e[var0][0][var71] = GameEngine.readShortLE();
                        var18 = GameEngine.fixedMultiply(readSignedByte() << DeviceConfig.fixedPointShift, var39);
                        u_aaai_e[var0][1][var71] = var18;
                        var18 = GameEngine.fixedMultiply(readSignedByte() << DeviceConfig.fixedPointShift, var39);
                        u_aaai_e[var0][2][var71] = var18;
                    }

                    GameEngine.closePackStream();
                }
                break;
            case 2:
                GameEngine.um_a_144("/10");
                u_aimage_b[5] = loadImageFromPack(5);
                GameEngine.closePackStream();
                return;
            case 3:
                if (k_i_p == 5) {
                    requireMenuSpriteWith(1, 1, true, true);
                }

                requireMenuSpriteWith(2, 1, true, true);
                requireMenuSpriteWith(3, 1, false, false);
                if (menuSprites[25] == null) {
                    requireMenuSpriteWith(25, 1, false, false);
                }

                requireMenuSprite(10);
                requireMenuSprite(11);
                requireMenuSpriteWith(60, 1, true, true);
                requireMenuSpriteWith(9, 1, true, true);
                requireMenuSprite(61);
                requireMenuSpriteWith(14, 1, false, false);
                requireMenuSprite(30);
                requireMenuSprite(26);

                for (int i = 0; i < um_h_345(); i++) {
                    requireMenuSpriteWith(getDriverSpriteId(i), 1, false, false);
                    requireMenuSpriteWith(getDriverPortraitSpriteId(i), 1, false, false);
                }

                menuSprites[8] = null;
                requireMenuSpriteWith(8, 1, true, true);
                k_i_k = 0;
                GameEngine.um_a_144("/9");
                return;
            case 4:
                while (k_i_k < 65 && !u_az_a[k_i_k]) {
                    k_i_k++;
                    k_i_n++;
                }

                if (k_i_k < 65) {
                    um_a_120(k_i_k, false);
                    k_i_k++;
                    k_i_j--;
                    return;
                }

                k_i_k = 0;
                return;
            case 5:
                for (int var73 = 0; var73 <= 5; var73++) {
                    AnimatedSprite sprite = menuSprites[61];
                    int var75 = var73;
                    sprite.um_a_81(0, var75, -1);
                }

                GameEngine.closePackStream();
                k_i_k = 0;
                return;
            case 6:
                while (k_i_k < 65 && !u_az_a[k_i_k]) {
                    k_i_k++;
                    k_i_n++;
                }

                if (k_i_k >= 65) {
                    k_i_k = 0;
                    return;
                }

                int var76 = k_i_k;
                if (k_i_k >= 0) {
                    AnimatedSprite sprite2 = menuSprites[var76];
                    int var78;
                    boolean var79 = ((var78 = u_ai_be[var76]) & 65536) != 0;
                    boolean var80 = (var78 & 131072) != 0;
                    var78 &= 65535;

                    for (int var81 = 0; var78 >> var81 != 0; var81++) {
                        if ((var78 >> var81 & 1) != 0 && var79) {
                            sprite2.um_a_85(var81, 0, -1, -1);
                        }
                    }

                    if (var78 == 0 && var79) {
                        sprite2.um_a_85(0, 0, -1, -1);
                    }

                    if (var79 && var80) {
                        sprite2.um_b_241();
                    }
                }

                u_az_a[k_i_k] = false;
                k_i_k++;
                k_i_j--;
                return;
            case 7:
                int[] ints = AnimatedSprite.um_a_127(4, (int[])menuSprites[10].um_a_68(0));
                menuSprites[10].um_a_126(1, ints);
                menuSprites[10].paletteCount++;
                menuSprites[11].um_a_128(4, (int[])menuSprites[11].um_a_68(0), 1);

                for (int i2 = 0; i2 < um_h_345(); i2++) {
                    int var84;
                    if ((var84 = getDriverPortraitSpriteId(i2)) >= 0) {
                        int[] ints2 = AnimatedSprite.um_a_127(4, (int[])menuSprites[var84].um_a_68(0));
                        menuSprites[var84].um_a_126(1, ints2);
                        menuSprites[var84].paletteCount++;
                    }
                }

                if (menuSprites[5] != null) {
                    um_b_249(5, 0);
                }

                if (menuSprites[8] != null) {
                    menuSprites[8].um_a_85(0, 0, -1, -1);
                    menuSprites[8].um_b_241();
                    return;
                }
                break;
            case 8:
                for (int i3 = 0; i3 < um_h_345(); i3++) {
                    int var87;
                    if ((var87 = getDriverSpriteId(i3)) >= 0) {
                        unloadMenuSprite(var87);
                    }
                }
                break;
            case 9:
                return;
            case 10:
                GameEngine.um_a_144("/4");
                return;
            case 11:
                if (u_aol_c[2] == null) {
                    u_aol_c[2] = loadSpriteImpl(2, 15, 255, true, true);
                }

                if (u_aol_c[1] == null) {
                    u_aol_c[1] = loadSpriteImpl(1, 15, 255, true, true);
                    return;
                }
                break;
            case 12:
                short[] shorts = (short[])GameEngine.um_a_68(5);
                u_aol_c[2].um_a_215(shorts);
                shorts = (short[])GameEngine.um_a_68(4);
                u_aol_c[1].um_a_215(shorts);
                return;
            case 13:
                GameEngine.closePackStream();
                return;
            case 14:
                if (u_z_O) {
                    return;
                }

                GameEngine.um_a_144("/8");
                return;
            case 15:
                if (u_z_O) {
                    return;
                }

                if (!u_z_N && u_oac_a == null) {
                    u_oac_a = new SimpleAudioPlayer(24, false);
                }

                for (int var89 = 0; var89 < 24; var89++) {
                    byte[] bytes5;
                    if ((bytes5 = GameEngine.um_a_74(var89)).length > 0) {
                        u_az_b[var89] = true;
                        if (u_z_N) {
                            SoundManager.um_a_201(bytes5, GameEngine.u_i_j2, var89, false);
                        } else {
                            SimpleAudioPlayer.setSoundData(var89, bytes5, SimpleAudioPlayer.formatForId(var89));
                        }
                    } else {
                        u_az_b[var89] = false;
                    }
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 16:
                if (u_z_O) {
                    return;
                }

                u_z_O = true;
                GameEngine.closePackStream();
                break;
            case 17:
                InGamePromotion.um_a_177(GloftSORA.instance, GameEngine.u_oo_a, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                (u_ai_bh = new int[24])[0] = 0;
                u_ai_bh[1] = 21;
                u_ai_bh[2] = 32;
                u_ai_bh[3] = 23;
                u_ai_bh[4] = 24;
                u_ai_bh[5] = 25;
                u_ai_bh[16] = 0;
                u_ai_bh[18] = 25;
                u_ai_bh[19] = 26;
                u_ai_bh[10] = 23;
                u_ai_bh[12] = 24;
                u_ai_bh[11] = 25;
                return;
        }
    }

    private static int um_h_345() {
        return u_as_e[u_as_e.length - 1];
    }

    private static int getDriverField(int var0, int var1) {
        for (int var2 = 0; var2 < u_aas_a.length; var2++) {
            short var3 = u_as_e[var2];
            if (var0 < var3) {
                return u_aas_a[var2][var0 * 10 + var1];
            }

            var0 -= var3;
        }

        return -1;
    }

    private static int um_E_14(int var0) {
        return u_as_f[var0 << 3];
    }

    private static int um_F_17(int var0) {
        return u_as_f[(var0 << 3) + 2];
    }

    private static int um_G_20(int var0) {
        return u_as_f[(var0 << 3) + 3];
    }

    private static int um_H_23(int var0) {
        return u_as_f[(var0 << 3) + 7];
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

    private static void um_J_30(int var0) {
        if (u_ai_d == null) {
            u_ai_d = new int[10];
        }

        u_i_fG = GameEngine.FIXED_ONE;
        GameEngine.um_a_144("/13");
        GameEngine.um_w_425(var0);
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
        if ((u_i_fc = GameEngine.readByte() & 0xFF) != 0) {
            for (int var3 = 0; var3 < u_i_fc; var3++) {
                GameEngine.skipPackBytes(4);
            }
        }

        u_i_fA = GameEngine.readByte() & 0xFF;
        u_i_fB = GameEngine.readByte() & 0xFF;
        u_i_fC = GameEngine.readByte() & 0xFF;
        u_i_fD = GameEngine.readByte() & 0xFF;
        u_i_fE = GameEngine.readByte() & 0xFF;
        weatherIntensity = GameEngine.randomRange(u_i_fD, u_i_fE);
        u_i_fF = u_i_fF + GameEngine.randomRange(2, 5);
        int var4;
        if ((var4 = GameEngine.randomRange(0, 100)) < u_i_fA) {
            u_i_dO = 2;
        } else if (var4 < u_i_fA + u_i_fC) {
            u_i_dO = 3;
        } else if (var4 < u_i_fB) {
            u_i_dO = 0;
        } else {
            u_i_dO = 1;
        }

        u_i_dN = GameEngine.randomRange(50, 150);
        if (var0 == 3 || var0 == 5) {
            u_i_dO = 0;
        }

        if (var0 == 0) {
            u_i_dO = 1;
        }

        k_ai_al[13] = GameEngine.readByte() & 0xFF;
        if ((k_i_dR = GameEngine.readShortLE()) > 0) {
            k_ai_aK = new int[k_i_dR];
            k_aaas_a = new short[k_i_dR][][];
            k_aas_f = new short[k_i_dR][];

            for (int var5 = 0; var5 < k_i_dR; var5++) {
                if ((var4 = GameEngine.readByte() & 0xFF) > 0) {
                    k_aas_f[var5] = new short[var4 << 1];

                    for (int var6 = 0; var6 < k_aas_f[var5].length; var6++) {
                        k_aas_f[var5][var6] = (short)GameEngine.readShortLE();
                    }
                }

                k_ai_aK[var5] = GameEngine.readByte() & 0xFF;
                k_aaas_a[var5] = new short[k_ai_aK[var5]][];
                int var7 = 0;

                for (int var8 = 0; var8 < k_ai_aK[var5]; var8++) {
                    byte var9;
                    if ((var9 = (byte)GameEngine.readByte()) == 0) {
                        k_aaas_a[var5][var8] = new short[4];
                        k_aaas_a[var5][var8][0] = var9;
                        k_aaas_a[var5][var8][1] = (short)(GameEngine.readByte() & 0xFF);
                        k_aaas_a[var5][var8][2] = (short)(GameEngine.readByte() & 0xFF);
                        k_aaas_a[var5][var8][3] = (short)(GameEngine.readByte() & 0xFF);
                        var7 = (k_aaas_a[var5][var8][1] << 16) + (k_aaas_a[var5][var8][2] << 8) + k_aaas_a[var5][var8][3];
                    } else if (var9 == 1) {
                        k_aaas_a[var5][var8] = new short[9];
                        k_aaas_a[var5][var8][0] = var9;
                        k_aaas_a[var5][var8][2] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][3] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][4] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][5] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][6] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][7] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][8] = (short)GameEngine.readShortLE();
                    } else if (var9 == 2) {
                        k_aaas_a[var5][var8] = new short[12];
                        k_aaas_a[var5][var8][0] = var9;
                        k_aaas_a[var5][var8][2] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][3] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][4] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][5] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][6] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][7] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][8] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][9] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][10] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][11] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][1] = (short)GameEngine.readShortLE();
                        if ((k_aaas_a[var5][var8][1] & 4096) != 0) {
                            markSpriteForRaceEx(var7 & 0xFF, false, true);
                        }
                    } else if (var9 == 3) {
                        k_aaas_a[var5][var8] = new short[9];
                        k_aaas_a[var5][var8][0] = var9;
                        k_aaas_a[var5][var8][2] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][3] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][4] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][5] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][6] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][7] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][8] = (short)GameEngine.readShortLE();
                    } else if (var9 == 6) {
                        k_aaas_a[var5][var8] = new short[12];
                        k_aaas_a[var5][var8][0] = var9;
                        k_aaas_a[var5][var8][8] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][2] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][3] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][4] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][5] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][6] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][7] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][9] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][1] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][10] = (short)GameEngine.readShortLE();
                        k_aaas_a[var5][var8][11] = (short)GameEngine.readShortLE();
                        int var10 = k_aaas_a[var5][var8][8] & 255;
                        boolean var11 = k_aaas_a[var5][var8][10] > 0;
                        markSpriteForRaceEx(var10, var11, false);
                    }
                }
            }
        }

        if ((k_i_dS = GameEngine.readShortLE()) > 0) {
            k_ai_aL = new int[k_i_dS];
            k_ab_j = new byte[k_i_dS];
            k_aai_E = new int[k_i_dS][2];

            for (int var12 = 0; var12 < k_i_dS; var12++) {
                k_ai_aL[var12] = GameEngine.readShortLE();
                k_ab_j[var12] = (byte)GameEngine.readByte();

                for (int var13 = 0; var13 < 2; var13++) {
                    k_aai_E[var12][var13] = readRgbColor();
                }
            }
        }

        if ((k_i_dT = GameEngine.readByte() & 0xFF) > 0) {
            k_ai_aM = new int[k_i_dT * 13];

            for (int var14 = 0; var14 < k_i_dT; var14++) {
                k_ai_aM[var14 * 13] = readRgbColor();
                k_ai_aM[var14 * 13 + 1] = readRgbColor();
                k_ai_aM[var14 * 13 + 2] = readRgbColor();
                k_ai_aM[var14 * 13 + 5] = GameEngine.readByte() & 0xFF;
                k_ai_aM[var14 * 13 + 6] = GameEngine.readByte() & 0xFF;
                k_ai_aM[var14 * 13 + 7] = GameEngine.readShortLE();
                k_ai_aM[var14 * 13 + 8] = GameEngine.readByte() & 0xFF;
                k_ai_aM[var14 * 13 + 9] = GameEngine.readByte() & 0xFF;
                k_ai_aM[var14 * 13 + 10] = GameEngine.readByte() & 0xFF;
                k_ai_aM[var14 * 13 + 11] = GameEngine.readByte() & 0xFF;
                k_ai_aM[var14 * 13 + 12] = GameEngine.readByte() & 0xFF;
            }
        }

        if ((k_i_dV = GameEngine.readShortLE()) > 0) {
            k_ab_l = new byte[k_i_dV];
            k_as_m = new short[k_i_dV];

            for (int var15 = 0; var15 < k_i_dV; var15++) {
                k_ab_l[var15] = (byte)GameEngine.readByte();
                k_as_m[var15] = (short)GameEngine.readShortLE();
            }
        }

        segmentCount = GameEngine.readShortLE();
        objectSlotsPerSegment = GameEngine.readByte() & 0xFF;
        k_ai_al[0] = readSignedByte();
        u_i_eW = readSignedShort();
        u_i_eU = -1;
        u_ai_bf = new int[3];

        for (int var16 = 0; var16 < u_ai_bf.length; var16++) {
            u_ai_bf[var16] = milliToFixed((GameEngine.readByte() & 0xFF) * 1000);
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

            segmentSlope[var17] = GameEngine.fixedToInt(var1 * GameEngine.ANGLE_FULL_CIRCLE / 360 * u_i_fG);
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

        k_ai_aN = new int[segmentCount];
        k_ai_aO = new int[segmentCount];

        for (int var21 = 0; var21 < segmentCount; var21++) {
            k_ai_aN[var21] = GameEngine.readByte() & 0xFF;
            k_ai_aO[var21] = GameEngine.readByte() & 0xFF;
        }

        k_i_dU = GameEngine.readShortLE();
        k_ab_k = new byte[segmentCount];

        for (int var22 = 0; var22 < segmentCount; var22++) {
            k_ab_k[var22] = (byte)GameEngine.readByte();
        }

        if (GameEngine.readShortLE() == segmentCount) {
            if (u_ab_u == null || u_ab_u.length != segmentCount) {
                u_ab_u = null;
                u_ab_u = new byte[segmentCount];
            }

            for (int var23 = 0; var23 < segmentCount; var23++) {
                u_ab_u[var23] = (byte)GameEngine.readByte();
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

        k_as_n = new short[var0 = segmentCount * objectSlotsPerSegment];

        for (int var26 = 0; var26 < var0; var26++) {
            k_as_n[var26] = (short)GameEngine.readShortLE();
        }

        k_ab_m = new byte[segmentCount];
        k_ab_n = new byte[segmentCount];
        k_ai_aP = new int[segmentCount];
        k_ab_o = new byte[segmentCount];

        for (int var27 = 0; var27 < segmentCount; var27++) {
            k_ab_o[var27] = (byte)GameEngine.readByte();
        }

        k_ab_p = new byte[segmentCount];

        for (int var28 = 0; var28 < segmentCount; var28++) {
            k_ab_p[var28] = (byte)GameEngine.readByte();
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
                u_as_q = new short[var0 * 3];

                for (int var31 = 0; var31 < var0; var31++) {
                    var1 = var31 * 3;
                    u_as_q[var1] = (short)GameEngine.readShortLE();
                    u_as_q[var1 + 1] = (short)(GameEngine.readByte() & 0xFF);
                    u_as_q[var1 + 2] = (short)(GameEngine.readByte() & 0xFF);
                }
            } else {
                GameEngine.skipPackBytes(var0 << 2);
            }
        } else {
            isTutorialRace = false;
        }

        u_i_eN = readSignedByte();
        u_i_eO = GameEngine.readByte() & 0xFF;
        u_i_eR = u_i_eP = readSignedShort();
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

    public static int um_j_365(int var0) {
        int var1;
        return ((var1 = segmentSlope[var0]) << DeviceConfig.fixedPointShift) / u_i_fG;
    }

    private static void um_a_214(int[] ints, Image[] images, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        int var9 = 50;
        int var10 = 0;

        while (var9 <= 1600) {
            int var11 = 0;
            if (var9 >= var5) {
                var11 = -((var9 - var5 << 7) / (1600 - var5));
            } else if (var9 <= var4) {
                var11 = (var9 - var4 << 6) / (50 - var4);
            }

            var3 = (var3 = 256000 / var9) * (u_i_cv - 1) / var6 % u_i_cv;
            int var12 = var11;
            int var13 = var8;
            int var14 = var7;
            boolean var15 = true;
            int var16 = var3;
            int var17 = var9;
            int[] ints2 = u_ai_r;
            int[] ints3 = ints;
            int var20 = (u_i_cu << 8) / var17;

            for (int var21 = 0; var21 < 1; var21++) {
                int var22 = var16 + var21;

                while (var22 >= u_i_cv) {
                    var22 -= u_i_cv;
                }

                var22 = u_i_cu * var22 << 8;
                int var23 = var21 * var17;

                for (int var24 = 0; var24 < var17; var24++) {
                    int var25 = ints3[var22 >> 8];
                    if (((var22 >> 8) + 1) % u_i_cu != 0) {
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

            images[var10++] = Image.createRGBImage(u_ai_r, var9, 1, false);
            var9 += 8;
        }
    }

    private static void initRecordTables() {
        k_ai_d = new int[eventsByType[1].length * 3];
        k_ai_e = new int[eventsByType[4].length];
        k_ai_f = new int[eventsByType[5].length];

        for (int var0 = 0; var0 < eventsByType[1].length; var0++) {
            for (int var1 = 0; var1 < 3; var1++) {
                k_ai_d[var0 * 3 + var1] = eventParams[eventsByType[1][var0][0]][eventsByType[1][var0][1]][var1 + 1];
            }
        }

        for (int var2 = 0; var2 < eventsByType[4].length; var2++) {
            k_ai_e[var2] = eventParams[eventsByType[4][var2][0]][eventsByType[4][var2][1]][1];
        }

        for (int var3 = 0; var3 < eventsByType[5].length; var3++) {
            k_ai_f[var3] = eventParams[eventsByType[5][var3][0]][eventsByType[5][var3][1]][1];
        }
    }

    private static void setPopupTitle(int var0) {
        um_g_343(var0, -1);
    }

    private static void um_g_343(int var0, int var1) {
        u_i_cw = var0;
        u_i_cx = var1;
    }

    private static void drawPopupHeadline(int var0, int var1) {
        if (u_i_cw >= 0) {
            int[] ints = new int[4];
            menuSprites[4].um_a_112(u_i_cy, 1, ints, 0);
            u_aol_c[2].um_a_72(1);
            AnimatedSprite sprite = u_aol_c[2];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_244(u_i_cw);
            int var6 = var0 + ints[0];
            int var7 = var1 + ints[1];
            int var8 = var6;
            String text2 = text;
            Graphics g = graphics;
            sprite.um_a_166(g, text2, var8, var7, 17, true);
        }
    }

    private static void um_i_361(int var0, int var1) {
        int[] ints = new int[4];
        menuSprites[4].um_a_112(u_i_cy, 0, ints, 0);
        if (gameState == 35 || gameState == 9 || gameState == 33 || gameState == 34 || gameState == 8 || gameState == 7) {
            GameEngine.setTranslucentFillColor(-1156579328);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        }

        AnimatedSprite sprite = menuSprites[4];
        int var4 = u_i_cy;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_163(graphics, var4, var0, var1, 0, 0, 0);
        if (u_ai_ag != null) {
            int length = u_ai_ag.length;
            int var7 = menuSprites[63].um_g_339(3);
            var4 = menuSprites[63].um_f_330(3);

            for (int var8 = 0; var8 < length; var8++) {
                sprite = menuSprites[63];
                int var9 = var0 - (var4 >> 1);
                int var10 = var1 + ints[1] + var7 * var8;
                int var11 = var9;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_163(graphics2, 3, var11, var10, 0, 0, 0);
            }
        }
    }

    private static void km_d_557(int var0, int var1, int var2) {
        um_i_361(var1, var2);
        drawPopupHeadline(var1, var2);
        int[] ints = new int[4];
        menuSprites[4].um_a_112(u_i_cy, 0, ints, 0);
        int length = u_ai_ag.length;
        int var5 = menuSprites[63].um_g_339(3);
        int var6 = menuSprites[63].um_f_330(3);
        var1 -= var6 >> 1;
        var2 += ints[1];
        menuSprites[4].um_a_112(u_i_cy, 1, ints, 0);

        for (int var7 = 0; var7 < length; var7++) {
            u_aol_c[1].um_a_72(1);
            if (var7 == var0 && u_z_z) {
                AnimatedSprite sprite = menuSprites[63];
                int var9 = var2 + var7 * var5;
                int var10 = var1;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_163(graphics, 2, var10, var9, 0, 0, 0);
                u_aol_c[1].um_a_72(2);
            }

            AnimatedSprite sprite2 = u_aol_c[1];
            Graphics graphics2 = GameEngine.graphics;
            String text = GameEngine.um_b_244(u_ai_ag[var7]);
            int var15 = screenCenterX + -4;
            int var16 = var2 + var7 * var5 + (var5 >> 1);
            int var17 = var15;
            String text2 = text;
            Graphics g = graphics2;
            sprite2.um_a_166(g, text2, var17, var16, 3, true);
        }
    }

    private static void um_O_41() {
        u_z_P = false;
        um_p_404(0);
        int var0 = u_z_ao ? 6 : 7;
        boolean var1 = false;
        int var2 = var0;
        boolean var3 = false;
        um_a_109(0, var2, var1, 0);
        um_c_285(-1, -1);
        um_v_421();
        (u_ox_a = new SoundManager(menuSprites[15], RaceHudLayout.k_i_j, RaceHudLayout.k_i_k)).um_a_78(0, 1);
        u_i_cA = 0;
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
        var0 = var0 == 2 ? k_ai_aN[var1] : k_ai_aO[var1];
        return k_ai_aM[var0 * 13 + var2];
    }

    static RaceEntity um_b_245(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].racerId) {
                return racers[var1];
            }
        }

        return null;
    }

    private static RaceEntity um_d_302(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].characterType) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void um_L_36(int var0) {
        int var1 = milliToFixed(100);
        if (var0 > var1) {
            var0 = var1;
        }

        var1 = playerRacer.segmentIndex;
        isSharpCurveAhead = false;
        if (segmentCurve[var1] != 0) {
            int var2;
            if ((var2 = getCurveRunSum(var1)) < 0) {
                var2 = -var2;
            }

            if (var2 > SHARP_CURVE_ANGLE) {
                isSharpCurveAhead = true;
            }
        }

        var1 = var0;
        playerRacer.um_c_282(var1);
        int var3 = playerRacer.lap - 1 < 0 ? 0 : (playerRacer.lap - 1) * segmentCount + playerRacer.segmentIndex;
        int var4 = u_i_fg;
        if (var3 <= 20) {
            u_i_fg = 0;
        } else if (var3 <= totalSegments / 3) {
            u_i_fg = 1;
        } else if (var3 <= (totalSegments << 1) / 3) {
            u_i_fg = 2;
        } else {
            u_i_fg = 3;
        }

        if (u_i_fg != var4) {
            u_j_d = -1L;
        }

        if (u_i_fg != 0) {
            for (int var5 = 0; var5 < racers.length - 1; var5++) {
                RaceEntity racer;
                if ((racer = racers[var5]) != playerRacer) {
                    if (racer.aiPaceMode == 2 && racer.racePosition > playerRacer.racePosition) {
                        racer.um_e_320(4);
                    }

                    if (racer.aiPaceMode == 3 && racer.racePosition < playerRacer.racePosition) {
                        racer.um_e_320(4);
                    }
                }
            }
        }

        label289: {
            switch (u_i_fg) {
                case 0:
                    if (u_j_d < 0L) {
                        u_j_d = GameEngine.u_i_c2;
                        u_i_fh = playerRacer.racePosition;
                        km_aE_322(1);
                    } else if (GameEngine.u_i_c2 - u_j_d > 3500L) {
                        u_i_fh = playerRacer.racePosition;
                        u_j_d = GameEngine.u_i_c2;
                    }
                    break label289;
                case 1:
                    if (u_j_d >= 0L) {
                        if (GameEngine.u_i_c2 - u_j_d > 3500L) {
                            if (playerRacer.racePosition >= u_i_fh && playerRacer.racePosition != 0) {
                                if (playerRacer.racePosition > u_i_fh || playerRacer.racePosition == racers.length - 1) {
                                    assignSlowDownToRacerAhead();
                                }
                            } else {
                                assignCatchUpToRacerBehind();
                            }

                            u_i_fh = playerRacer.racePosition;
                            u_j_d = GameEngine.u_i_c2;
                        }
                        break label289;
                    }

                    u_i_fh = playerRacer.racePosition;
                    u_j_d = GameEngine.u_i_c2;
                    break;
                case 2:
                    if (u_j_d < 0L) {
                        u_j_d = GameEngine.u_i_c2;
                        u_i_fh = playerRacer.racePosition;
                    } else if (GameEngine.u_i_c2 - u_j_d > 2500L) {
                        if (playerRacer.racePosition >= u_i_fh && playerRacer.racePosition != 0) {
                            assignSlowDownToRacerAhead();
                        } else {
                            assignCatchUpToRacerBehind();
                        }

                        u_i_fh = playerRacer.racePosition;
                        u_j_d = GameEngine.u_i_c2;
                    }
                    break label289;
                case 3:
                    if (u_j_d >= 0L) {
                        if (GameEngine.u_i_c2 - u_j_d > 1500L) {
                            if (playerRacer.racePosition == racers.length - 1) {
                                assignSlowDownToRacerAhead();
                                break label289;
                            }
                            break;
                        }
                    } else {
                        u_j_d = GameEngine.u_i_c2;
                        u_i_fh = playerRacer.racePosition;
                    }
                default:
                    break label289;
            }

            km_aE_322(4);
        }

        for (int var7 = 0; var7 < racers.length; var7++) {
            if (racers[var7] != playerRacer) {
                racers[var7].um_c_282(var1);
            }
        }

        RaceEffects.maybeSpawnTimedEvent();
        RaceEntity[] itemProjectiles2 = itemProjectiles;

        for (int var9 = 0; var9 < itemProjectiles2.length; var9++) {
            if (itemProjectiles2[var9].isActive) {
                itemProjectiles2[var9].um_d_303(var1);
                if (itemProjectiles2[var9].u_i_L != 11) {
                    itemProjectiles2[var9].updateTimers(var1);
                }
            }
        }

        itemProjectiles2 = itemProjectiles;

        for (int var10 = 0; var10 < itemProjectiles2.length; var10++) {
            if (itemProjectiles2[var10].isActive && itemProjectiles2[var10].k_i_T == 0) {
                if (itemProjectiles2[var10].u_i_L != 11) {
                    itemProjectiles2[var10].um_a_188(false);
                }

                for (int var11 = 0; var11 < racers.length; var11++) {
                    RaceEntity racer2 = itemProjectiles2[var10];
                    RaceEntity racer3 = racers[var11];
                    if (Math.abs(racer2.segmentIndex - racer3.segmentIndex) <= 1 && itemProjectiles2[var10].k_i_aL != racers[var11].racerId) {
                        var3 = racers[var11].hitboxWidths[5] + itemProjectiles2[var10].hitboxWidths[5];
                        var4 = Math.abs(var4 = itemProjectiles2[var10].lateralPosition - racers[var11].lateralPosition);
                        if (itemProjectiles2[var10].u_i_L == 3
                            && itemProjectiles2[var10].projectileTargetId == racers[var11].racerId
                            && (var4 < var3 || itemProjectiles2[var10].projectileDirection != 0)) {
                            if (itemProjectiles2[var10].projectileDirection != 0) {
                                playerRacer.u_i_J = 100 << DeviceConfig.fixedPointShift;
                            }

                            if (itemProjectiles2[var10].k_i_aL == playerRacer.racerId) {
                                k_z_i = true;
                                um_a_109(0, 11, false, 0);
                            }

                            if (selectedEventCategory == 6) {
                                if (tutorialStep == 5 || tutorialStep == 6) {
                                    racers[var11].applyHit(16384, 0, null);
                                    if (!racers[var11].u_z_k) {
                                        racers[var11].u_z_k = true;
                                        racers[var11].heightAboveGround = 0;
                                        racers[var11].u_i_at = 6;
                                    }

                                    if (tutorialStep == 5 && itemProjectiles2[var10].projectileDirection == 0
                                        || tutorialStep == 6 && itemProjectiles2[var10].projectileDirection != 0) {
                                        isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                    }
                                }
                            } else if (racers[var11].powerState != 1 && racers[var11].powerState != 32 && racers[var11].powerState != 4) {
                                racers[var11].applyHit(16384, 0, null);
                                racers[var11].u_op_e.um_a_85(34, 0, 4200, 1);
                                if (!racers[var11].u_z_k) {
                                    racers[var11].u_z_k = true;
                                    racers[var11].heightAboveGround = 0;
                                    racers[var11].u_i_at = 6;
                                }
                            }

                            itemProjectiles2[var10].deactivate();
                            break;
                        }

                        if ((itemProjectiles2[var10].u_i_L == 6 || itemProjectiles2[var10].u_i_L == 0) && var4 < var3) {
                            if (racers[var11].powerState != 1 && racers[var11].powerState != 32 && racers[var11].powerState != 4) {
                                if (racers[var11].u_i_N != -1) {
                                    racers[var11].um_b_274(true);
                                } else {
                                    racers[var11].applyHit(16384, 0, null);
                                    if (!racers[var11].u_z_k) {
                                        racers[var11].u_z_k = true;
                                        racers[var11].heightAboveGround = 0;
                                        racers[var11].u_i_at = 6;
                                    }
                                }

                                if (itemProjectiles2[var10].k_i_aL == playerRacer.racerId) {
                                    um_a_109(0, 11, false, 0);
                                }
                            }

                            itemProjectiles2[var10].deactivate();
                            break;
                        }
                    }
                }
            }
        }

        RaceEffects.updateEffects(var0);
        RaceEffects.togglePopupHeight();
        if (!isRaceFinished) {
            int var14 = 0;
            if (raceEventType[var14] != 10) {
                var14 = RaceEntity.lastKnownSegment;
                int lastKnownLateral = RaceEntity.lastKnownLateral;
                int lastKnownProgress = RaceEntity.lastKnownProgress;
                if (lastKnownLateral != playerRacer.lateralPosition || lastKnownProgress != playerRacer.segmentProgress) {
                    var3 = playerRacer.lateralPosition - lastKnownLateral;
                    var4 = playerRacer.segmentProgress - lastKnownProgress + (playerRacer.segmentIndex - var14 << 10);
                    playerRacer.correctPosition(var14, lastKnownLateral, lastKnownProgress, var3, var4);
                }

                um_a_72(var0);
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
            int var19;
            var19 = Math.abs(var19 = playerRacer.lateralPosition - racerAtPosition.lateralPosition);
            var3 = RaceEntity.getSegmentDistance(racerAtPosition.segmentIndex, racerAtPosition.segmentProgress, playerRacer.segmentIndex, playerRacer.segmentProgress);
            var4 = playerRacer.hitboxWidths[5];
            if (var3 > 0 && var3 < RaceEntity.k_i_aR && var19 < var4) {
                playerRacer.isSlipstreaming = true;
                if (isSlipstreaming != playerRacer.isSlipstreaming) {
                    RaceEntity.u_op_a.um_a_85(58, 0, 1000, -1);
                }

                RaceEntity.u_op_a.um_a_72(frameDeltaFixed);
            }
        }

        um_P_43();
        um_R_48(var0);
    }

    private static void um_P_43() {
        u_i_eQ = (
                u_i_eQ = GameEngine.fixedToInt(
                    ((backgroundYawAccum = backgroundYawAccum + (previousCameraYaw - cameraYaw)) * 360 >> DeviceConfig.angleShift) % 360 * u_i_eT
                )
            )
            % u_i_eS;
        u_i_eV = GameEngine.fixedToInt(GameEngine.fixedMultiply(backgroundYawAccum, u_i_fa));
        u_i_eV = Math.max(0, Math.min(DeviceConfig.screenWidth - u_i_eZ, u_i_eV));
        if (u_i_D % 5 == 0) {
            u_i_eY++;
        }

        if (u_i_eY == u_i_eZ) {
            u_i_eY = 0;
        }

        u_i_eX = u_i_eV + u_i_eY;
        int var0 = 0 >> DeviceConfig.angleShift >> 1;
        u_i_eR = u_i_eP + (var0 >> 1);
        if (u_i_eV > 0) {
            while (u_i_eV > 0) {
                u_i_eV = u_i_eV - u_i_eZ;
            }
        } else if (u_i_eV < -u_i_eZ) {
            while (u_i_eV < -u_i_eZ) {
                u_i_eV = u_i_eV + u_i_eZ;
            }
        }

        if (u_i_eX > 0) {
            while (u_i_eX > 0) {
                u_i_eX = u_i_eX - u_i_eZ;
            }
        } else if (u_i_eX < -u_i_eZ) {
            while (u_i_eX < -u_i_eZ) {
                u_i_eX = u_i_eX + u_i_eZ;
            }
        }
    }

    private static void sortRacePositions() {
        RaceEntity racer;
        for (int i = racers.length - 1; i > 0 && (racer = racers[i - 1]).lap <= lapCount; i--) {
            if (racers[i].racePosition > racer.racePosition && racers[i].um_a_180(racer) > 0) {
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

    static int um_b_251(int var0, int var1, int var2) {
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
        if (k_ai_d[k_as_b[12] * 3] == 0) {
            for (int var2 = 0; var2 < 3; var2++) {
                k_ai_d[k_as_b[12] * 3 + var2] = var1;
            }
        } else {
            int var3 = 2;

            for (int var4 = 0; var4 < 2 - var0; var4++) {
                k_ai_d[k_as_b[12] * 3 + var3] = k_ai_d[k_as_b[12] * 3 + var3 - 1];
                var3--;
            }

            k_ai_d[k_as_b[12] * 3 + var3] = var1;
        }
    }

    private static void um_k_377(int var0, int var1) {
        stopAndGoLightFrame = var0;
        stopAndGoPhaseTimer = var1;
    }

    private static void um_R_47() {
        selectedEventCategory = 6;
        um_Y_60();
        raceTrackSlot[0] = 0;
        raceTrackIndex[0] = 0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        raceModeNames[0] = GameEngine.um_b_244(157);
        byte var0 = 0;
        raceModeHints[0] = GameEngine.um_b_244(177 + raceEventType[var0]);
        isTutorialRace = true;
        raceThumbnailFrame[0] = (byte)um_F_17(0);
        raceSecondaryImageFrame[0] = (byte)um_G_20(0);
        var0 = 0;
        int[][] ints = eventParams[raceTrackIndex[var0]];
        var0 = 0;
        raceEventType[0] = (byte)ints[raceVariantIndex[var0]][0];
        raceTrackNames[0] = GameEngine.um_b_244(59);
        u_i_bO = 0;
        u_i_bw = 0;
        u_str_g = GameEngine.um_b_244(getDriverNameTextId(u_i_bO));
        GameEngine.um_b_244(174);
        tutorialStep = 0;
        isFireHeldAtStart = 0;
        tutorialRingBase = 0;
        u_str_h = GameEngine.um_b_244(263 + GameEngine.randomRange(0, 7));
    }

    private static void km_aH_327() {
        if (tutorialStep <= 9) {
            if (gameState == 42 || gameState == 41) {
                if (gameState != 41 || isFireHeldAtStart == -1) {
                    GameEngine.setTranslucentFillColor(-1157627904);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, KIfc_u.k_i_a, 180);
                    if (isFireHeldAtStart > 0 && tutorialStep < 9) {
                        u_aol_c[2].um_a_72(2);
                        if (isFireHeldAtStart % 3 >= 1) {
                            AnimatedSprite sprite = u_aol_c[2];
                            Graphics graphics = GameEngine.graphics;
                            String text = GameEngine.um_b_244(80);
                            int var3 = KIfc_u.k_i_b;
                            String text2 = text;
                            Graphics g = graphics;
                            sprite.um_a_166(g, text2, var3, 177, 33, true);
                        }
                    } else if (gameState == 41 && isFireHeldAtStart == -1) {
                        u_aol_c[2].um_a_72(1);
                        short[] shorts = u_aol_c[2].um_a_149(GameEngine.um_b_244(79), 620);
                        AnimatedSprite sprite2 = u_aol_c[2];
                        Graphics graphics2 = GameEngine.graphics;
                        String text3 = GameEngine.um_b_244(79);
                        int var10 = KIfc_u.k_i_c;
                        short[] shorts2 = shorts;
                        String text4 = text3;
                        Graphics g2 = graphics2;
                        sprite2.um_a_167(g2, text4, shorts2, var10, 15, 0, -1, 17, -1);
                        sprite2 = u_aol_c[2];
                        graphics2 = GameEngine.graphics;
                        text3 = GameEngine.um_b_244(50);
                        int var14 = KIfc_u.k_i_b;
                        text4 = text3;
                        g2 = graphics2;
                        sprite2.um_a_166(g2, text4, var14, 177, 33, true);
                        if (GameEngine.getJustPressedKey() == 17 || um_n_392()) {
                            um_a_78(4, 17);
                            pushOrRewindToState(4);
                        }
                    }

                    if (gameState == 42) {
                        if (tutorialStep >= 0 && tutorialStep <= 3 || tutorialStep == 5 || tutorialStep == 6) {
                            um_g_341(3000);
                            int var15;
                            int var16 = (var15 = menuSprites[64].um_f_330(1)) >> 2;
                            var15 = DeviceConfig.screenWidth - var15 - (var15 >> 2);
                            int var17 = menuSprites[64].um_g_339(1);
                            var17 = (DeviceConfig.screenHeight >> 1) - var17 / 2;
                            int var18 = menuSprites[64].um_g_339(4);
                            var18 = DeviceConfig.screenHeight - var18 - menuSprites[63].um_g_339(3);
                            switch (tutorialStep) {
                                case 0:
                                    if (um_i_356() && !km_b_408()) {
                                        AnimatedSprite sprite3 = menuSprites[64];
                                        var18 = var17;
                                        var17 = var16;
                                        Graphics graphics3 = GameEngine.graphics;
                                        sprite3.um_a_163(graphics3, 1, var17, var18, 0, 0, 0);
                                        break;
                                    }

                                    AnimatedSprite sprite4 = menuSprites[64];
                                    var18 = var17;
                                    var17 = var16;
                                    Graphics graphics4 = GameEngine.graphics;
                                    sprite4.um_a_163(graphics4, 0, var17, var18, 0, 0, 0);
                                    break;
                                case 1:
                                    if (um_i_356() && !km_e_570()) {
                                        AnimatedSprite sprite5 = menuSprites[64];
                                        var18 = var17;
                                        var17 = var15;
                                        Graphics graphics5 = GameEngine.graphics;
                                        sprite5.um_a_163(graphics5, 3, var17, var18, 0, 0, 0);
                                    } else {
                                        AnimatedSprite sprite6 = menuSprites[64];
                                        var18 = var17;
                                        var17 = var15;
                                        Graphics graphics6 = GameEngine.graphics;
                                        sprite6.um_a_163(graphics6, 2, var17, var18, 0, 0, 0);
                                    }
                                case 2:
                                default:
                                    break;
                                case 3:
                                    if (um_i_356() && !um_a_64()) {
                                        AnimatedSprite sprite7 = menuSprites[64];
                                        var17 = var18;
                                        Graphics graphics7 = GameEngine.graphics;
                                        sprite7.um_a_163(graphics7, 5, 15, var17, 0, 0, 0);
                                    } else {
                                        AnimatedSprite sprite8 = menuSprites[64];
                                        var17 = var18;
                                        Graphics graphics8 = GameEngine.graphics;
                                        sprite8.um_a_163(graphics8, 4, 15, var17, 0, 0, 0);
                                    }
                            }
                        }

                        if (tutorialStep == 4) {
                            RaceEffects.k_ob_a.um_b_254(50, 85, 2048, 0);
                        } else if (tutorialStep == 7) {
                            km_bl_497();
                            RaceEffects.sharedAnimatorB.um_b_254(50, 70, 2048, 0);
                            u_aol_c[2].um_a_72(2);
                            if (playerRacer.ringCount < 10) {
                                AnimatedSprite sprite9 = u_aol_c[2];
                                String text5 = "X" + playerRacer.ringCount;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite9.um_a_166(graphics9, text5, 750, 177, 33, true);
                            }
                        } else if (tutorialStep == 5 || tutorialStep == 6) {
                            AnimatedSprite sprite10 = menuSprites[26];
                            Graphics graphics10 = GameEngine.graphics;
                            sprite10.um_a_163(graphics10, 18, 10, 15, 0, 0, 0);
                            sprite10 = menuSprites[26];
                            graphics10 = GameEngine.graphics;
                            sprite10.um_a_163(graphics10, 3, 10, 15, 0, 0, 0);
                        } else if (tutorialStep == 8) {
                            AnimatedSprite sprite11 = menuSprites[12];
                            Graphics graphics11 = GameEngine.graphics;
                            sprite11.um_a_163(graphics11, 8, 50, 85, 0, 0, 0);
                        }

                        u_aol_c[2].um_a_72(1);
                        short[] shorts3 = u_aol_c[2].um_a_149(GameEngine.um_b_244(69 + tutorialStep), 620);
                        AnimatedSprite sprite12 = u_aol_c[2];
                        Graphics graphics12 = GameEngine.graphics;
                        String text6 = GameEngine.um_b_244(69 + tutorialStep);
                        int var42 = KIfc_u.k_i_c;
                        short[] shorts4 = shorts3;
                        String text7 = text6;
                        Graphics g3 = graphics12;
                        sprite12.um_a_167(g3, text7, shorts4, var42, 15, 0, -1, 17, -1);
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

        um_M_38(0);
        um_N_40(0);
    }

    private static boolean isCupCompleted(int var0, int var1) {
        return (completedCupFlags & 1 << var1 * u_ai_O.length + var0) != 0;
    }

    private static void um_l_384(int var0, int var1) {
        newCupFlags = newCupFlags | 1 << var0 + var1 * u_ai_O.length;
    }

    private static void um_m_390(int var0, int var1) {
        unlockedCupFlags = unlockedCupFlags | 1 << var0 + var1 * u_ai_O.length;
    }

    private static void um_U_53() {
        unlockedCupFlags = -1;
    }

    private static boolean um_d_307(int var0, int var1) {
        return (unlockedCupFlags & 1 << var0 + var1 * u_ai_O.length) != 0;
    }

    private static void um_M_38(int var0) {
        unlockedDriverFlags |= 1 << var0;
    }

    private static void um_V_55() {
        for (int i = 0; i < um_h_345(); i++) {
            um_M_38(i);
        }
    }

    private static boolean um_h_350(int var0) {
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

    private static boolean um_i_359(int var0) {
        return (unlockedDriverFlags & 1 << var0) != 0;
    }

    private static void um_N_40(int var0) {
        unlockedTrackFlags |= 1 << var0;
    }

    private static void um_W_57() {
        for (int var0 = 0; var0 < u_as_f.length / 8; var0++) {
            um_N_40(var0);
        }
    }

    private static boolean um_j_367(int var0) {
        return (unlockedTrackFlags & 1 << var0) != 0;
    }

    private static void um_O_42(int var0) {
        unlockedClassFlags |= 1 << var0;
    }

    private static void um_X_59() {
        for (int var0 = 0; var0 < u_aas_b.length; var0++) {
            um_O_42(var0);
        }
    }

    private static boolean um_k_375(int var0) {
        return (unlockedClassFlags & 1 << var0) != 0;
    }

    private static void um_Y_60() {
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

    static int um_n_393(int var0) {
        return raceTrackIndex[var0];
    }

    private static String getRaceTrackName(int var0) {
        return raceTrackNames[var0];
    }

    static int um_o_399(int var0) {
        return raceVariantIndex[var0];
    }

    static int um_p_403(int var0) {
        return raceEventType[var0];
    }

    private static void km_aE_322(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            racers[var1].um_e_320(var0);
        }
    }

    private static void assignCatchUpToRacerBehind() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankBehind());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankBehind())
        ) {
            if (racer.aiPaceMode != 3 && racer.um_a_180(playerRacer) <= -8192) {
                racer.um_e_320(3);
                return;
            }
        }
    }

    private static void assignSlowDownToRacerAhead() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankAhead());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankAhead())
        ) {
            if (racer.aiPaceMode != 2 && racer.um_a_180(playerRacer) >= 8192) {
                racer.um_e_320(2);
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
            um_u_418();
        }

        if (debugCodeProgress == debugCodeKeys.length) {
            debugToggle = !debugToggle;
            debugCodeProgress = 0;
            areDebugKeysEnabled = !areDebugKeysEnabled;
            isInstantFinishArmed = false;
            isInstantFinishLocked = false;
        }
    }

    static void um_a_181(RaceEntity racer) {
        if (areCheatsEnabled) {
            if (racer == playerRacer) {
                if (debugCodeProgress == itemCheatPrefixKeys.length) {
                    int var1;
                    if ((var1 = GameEngine.getJustReleasedKey()) >= 7 && var1 <= 15) {
                        racer.u_i_M = var1 - 7;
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
    }

    private static boolean um_j_364() {
        if (um_a_86(0, 0, 60, 60)) {
            u_i_eu++;
        }

        if (um_a_86(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight) && !um_b_255(0, 0, 60, 60)) {
            u_i_eu = 0;
        }

        if (u_i_eu >= 5) {
            u_z_ak = true;
            u_z_v = !u_z_v;
            u_i_eu = 0;
        }

        if (GameEngine.isKeyJustReleased(cheatCodeKeys[cheatCodeProgress])) {
            cheatCodeProgress++;
        } else if (GameEngine.getJustReleasedKey() != -1) {
            cheatCodeProgress = 0;
        }

        if (GameEngine.isKeyJustReleased(17)) {
            um_u_418();
        }

        if (u_z_ak) {
            cheatCodeProgress = 0;
            isInstantFinishArmed = false;
            isInstantFinishLocked = false;
            areCheatsEnabled = !areCheatsEnabled;
            u_z_ak = !u_z_ak;
            u_z_u = true;
            um_V_55();
            um_X_59();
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
                um_X_59();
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

    private static void um_Q_46(int var0) {
        if (introCameraPaths != null) {
            um_ah_224();
            introPathIndex = var0;
            introKeyframe = 0;
            cameraSegment = um_I_26(0);
            previousCameraYaw = cameraYaw = um_K_32(introKeyframe);
            cameraLateral = 0;
            appliedCameraHeight = cameraHeight = um_J_29(introKeyframe);
        }
    }

    static void um_a_85(int var0, int var1, int var2, int var3) {
        if (!isRaceFinished) {
            if (u_i_aG <= 0 || u_i_fm <= var3) {
                u_i_fi = var0;
                u_i_fj = var1;
                u_i_fk = var2;
                u_i_fm = var3;
                u_i_fl = 1;
                u_i_aG = var0;
            }
        }
    }

    private static void um_ac_219() {
        u_i_aG = 0;
        um_f_334(0, 0);
    }

    private static void um_R_48(int var0) {
        if (isRaceFinished) {
            um_ac_219();
        } else {
            if (u_i_aG > 0) {
                int var1;
                var1 = ((var1 = u_i_aG * u_i_fm) << DeviceConfig.fixedPointShift) / u_i_fi;
                int var2 = GameEngine.fixedToInt(u_i_fj * var1) * u_i_fl;
                var1 = GameEngine.fixedToInt(u_i_fk * var1) * u_i_fl;
                um_f_334(var2, var1);
                u_i_fl = -u_i_fl;
                if ((u_i_aG -= var0) <= 0) {
                    um_f_334(0, 0);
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

    private static void um_S_50(int var0) {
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
        int raceStartPhase2 = raceStartPhase;
        um_R_48(frameDeltaFixed);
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
                um_S_50(1);
                if (!um_l_383(2)) {
                    um_U_54(1);
                }
                break;
            case 1:
                if (um_l_383(2)) {
                    byte var1 = 0;
                    if (raceEventType[var1] == 11) {
                        um_S_50(2);
                    } else {
                        um_S_50(3);
                    }
                }
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                if ((countdownTimerMs = countdownTimerMs - GameEngine.k_i_fe) <= 0) {
                    countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.k_i_fe;
                    countdownTimerMs = 0;
                    if (!isSoundPlaying(0) || countdownSoundTimerMs < 0) {
                        um_S_50(raceStartPhase + 1);
                    }
                }
                break;
            case 6:
                if ((countdownTimerMs = countdownTimerMs - GameEngine.k_i_fe) <= 0) {
                    countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.k_i_fe;
                    countdownTimerMs = 0;
                    if (!isSoundPlaying(0) || countdownSoundTimerMs < 0) {
                        um_S_50(raceStartPhase + 1);
                    }
                } else if (!k_z_L) {
                    if (!GameEngine.isKeyHeld(5) && !GameEngine.isKeyHeld(11)) {
                        int var2 = RaceEntity.k_ok_a.um_f_330(5);
                        int var3 = RaceEntity.k_ok_a.um_g_339(5);
                        int var4 = DeviceConfig.screenWidth - var2 >> 1;
                        int var5 = DeviceConfig.screenHeight - var3;
                        if (!um_b_255(var4, var5, var2, var3)) {
                            break;
                        }
                    }

                    if (!k_z_L) {
                        um_a_85(5000, 0, 1, 1);
                    }

                    playerRacer.boostTimer = 4096;
                    k_z_L = true;
                }
                break;
            case 7:
                k_z_L = false;
                um_g_340(42);
        }

        if (raceStartPhase != raceStartPhase2 && raceStartPhase >= 2 && raceStartPhase <= 6) {
            if (raceStartPhase < 6) {
                um_a_109(0, 9, false, 15);
            } else {
                um_a_109(0, 8, false, 15);
            }
        }

        playerRacer.updateDustEmission(GameEngine.k_i_fe);
    }

    private static void um_ae_221() {
        um_b_274(false);
        int var0 = countdownTimerMs / 100;
        if (raceStartPhase >= 3 && raceStartPhase <= 6) {
            int var1 = 0;
            if (raceEventType[var1] != 11) {
                var1 = raceStartPhase - 3;
                int var2 = menuSprites[62].um_a_67(var1);
                var2 = Math.min(10 - var0, var2 - 1);
                AnimatedSprite sprite = menuSprites[62];
                int screenCenterX2 = screenCenterX;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_164(graphics, var1, var2, screenCenterX2, 220, 0, 0, 0);
            }
        }

        if (raceStartPhase == 6 && var0 < 7) {
            UCls_c.um_a_98(62, 22, GameEngine.FIXED_ONE * (var0 + 1), screenCenterX, 220, 0, false, 255 - 51 * (var0 >> 1), true);
        }

        drawWeatherType1();
        um_V_56(GameEngine.k_i_fe);
        um_ai_225();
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

    private static void um_af_222() {
        k_i_ci = 0;
        um_T_52(0);
    }

    private static void um_T_52(int var0) {
        k_i_ci = var0;
        if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 329;
            cameraDistanceBehind = 450;
            u_i_fw = CameraHorizonPresets.MODE0_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 271;
            cameraDistanceBehind = 200;
            u_i_fw = CameraHorizonPresets.MODE1_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 227;
            cameraDistanceBehind = 76;
            u_i_fw = CameraHorizonPresets.MODE2_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 1280;
            cameraDistanceBehind = 450;
            u_i_fw = CameraHorizonPresets.MODE3_VALUE;
            cameraPitchOffset = 0;
        }

        appliedCameraHeight = cameraHeight;
        maybeSmoothedPlayerValue = 0;
        maybeBoostCameraLag = 0;
        maybeCameraPreset = u_i_fw;
    }

    static int um_b_240() {
        return k_i_ci;
    }

    private static void um_ag_223() {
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
        RaceEntity.k_i_Y = 0;
        RaceEntity.k_i_Z = 0;
        cameraPitch = segmentSlope[cameraSegment];
        byte var0 = 0;
        if (raceEventType[var0] == 10) {
            cameraYaw = (cameraYaw = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360)
                + (segmentCurve[playerRacer.segmentIndex] * (1024 - playerRacer.segmentProgress) >> 10);
            cameraLateral = playerRacer.lateralPosition - GameEngine.fixedToInt(GameEngine.tan(cameraYaw) * cameraDistanceBehind);
            RaceEntity.k_i_Y = -4;
            previousCameraYaw = cameraYaw;
        }

        um_af_222();
    }

    static void um_a_72(int var0) {
        if (isRaceFinished) {
            um_T_52(0);
        }

        label260: {
            label278: {
                maybeCameraPreset = u_i_fw;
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

                                        if ((var11 = um_b_251(0, var7 - maybeBoostCameraLag, CAMERA_LAG_GROW_RATE)) == 0) {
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
                                playerRacer.um_b_274(false);
                            }
                        } else {
                            k_i_fN = 0;
                            if (maybeBoostCameraLag != 0) {
                                if ((var7 = um_b_251(0, 0 - maybeBoostCameraLag, CAMERA_LAG_RELEASE_RATE)) == 0) {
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

                        maybeBoostCameraLag = um_b_251(maybeBoostCameraLag, CAMERA_LAG_MIN, var7);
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

                if (playerRacer.k_i_Q == 2) {
                    if (cameraSegment == playerRacer.segmentIndex) {
                        if (playerRacer.k_i_R == 2) {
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
                        if (playerRacer.k_i_R == 2) {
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
            um_c_290(RaceEntity.distanceInTrackUnits(playerRacer.speed * 7 >> 3, var0), var16, true);
        }

        cameraPitch = um_b_251(cameraPitch, segmentSlope[cameraSegment], var0 * 6);
    }

    private static void um_ah_224() {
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
        RaceEntity.k_i_Y = 0;
        RaceEntity.k_i_Z = 0;
        cameraPitch = segmentSlope[cameraSegment];
        u_i_bX = 0;
        u_i_bY = 0;
        u_i_bZ = 1;
        um_af_222();
    }

    private static void um_c_290(int var0, int var1, boolean var2) {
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

    private static void um_ai_225() {
        um_f_334(0, 0);
        if (k_i_cq != 0) {
            if ((k_i_cm & 1) != 0 && selectedEventCategory != 6) {
                for (int var0 = 0; var0 < racers.length; var0++) {
                    RaceEntity racer;
                    int var2 = (racer = racers[var0]).k_i_aq;
                    int var3 = 10 + var0 * 80;
                    if (racer.entityKind == 0) {
                        var2 = racer.characterType;
                    }

                    AnimatedSprite sprite = menuSprites[61];
                    int var5 = var3;
                    int var6 = var2;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_163(graphics, var6, var5, 1, 0, 0, 0);
                }

                int var8;
                if (gameState != 42 && gameState != 41) {
                    var8 = KIfc_r.u_i_aN;
                } else {
                    var8 = KIfc_r.u_i_aN;
                }

                int var9 = var8;
                int var10 = 540;
                AnimatedSprite sprite2 = menuSprites[12];
                int var12 = var9;
                var10 = playerRacer.racePosition;
                Graphics graphics2 = GameEngine.graphics;
                sprite2.um_a_163(graphics2, var10, 540, var9, 0, 0, 0);
                sprite2 = menuSprites[15];
                int var14 = playerRacer.racePosition + 17;
                Graphics graphics3 = GameEngine.graphics;
                sprite2.um_a_163(graphics3, var14, 540, var12, 0, 0, 0);
            }

            if ((k_i_cm & 512) != 0) {
                u_aol_c[2].um_a_72(0);
                AnimatedSprite sprite3 = u_aol_c[2];
                String text = GameEngine.um_b_244(45);
                sprite3.um_a_158(text, null);
                sprite3 = u_aol_c[2];
                Graphics graphics4 = GameEngine.graphics;
                String text2 = GameEngine.um_b_244(45);
                int var20 = 275 - AnimatedSprite.textWidth;
                String text3 = text2;
                Graphics g = graphics4;
                sprite3.um_a_166(g, text3, var20, 6, 20, true);
                GameEngine.graphics.setColor(16777215);
                GameEngine.graphics.fillRect(175, 35, 100, 36);
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(177, 37, 96, 32);
                numberBuffer.delete(0, numberBuffer.length());
                numberBuffer.append(playerRacer.ringCount);
                numberBuffer.append("/");
                byte var23 = 0;
                int[][] ints = eventParams[raceTrackIndex[var23]];
                var23 = 0;
                numberBuffer.append(ints[raceVariantIndex[var23]][1]);
                u_aol_c[2].um_a_72(0);
                sprite3 = u_aol_c[2];
                graphics4 = GameEngine.graphics;
                String text4 = numberBuffer.toString();
                Graphics g2 = graphics4;
                sprite3.um_a_166(g2, text4, 225, 53, 3, true);
            }

            if ((k_i_cm & 8) != 0 && selectedEventCategory != 6) {
                int var27 = KIfc_r.u_i_aO;
                int var28 = 440;
                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (playerRacer.lap > lapCount) {
                    lap = lapCount;
                }

                AnimatedSprite sprite4 = menuSprites[12];
                int var31 = lap - 1;
                Graphics graphics5 = GameEngine.graphics;
                sprite4.um_a_163(graphics5, var31, 440, var27, 0, 0, 0);
                int var33 = 16777215;
                GameEngine.graphics.setColor(var33);
                u_aol_c[2].um_a_72(1);
                sprite4 = u_aol_c[2];
                String text5 = GameEngine.um_b_244(30);
                sprite4.um_a_158(text5, null);
                int var35 = AnimatedSprite.textWidth + 6;
                var28 = AnimatedSprite.u_i_b + 4;
                var31 = menuSprites[12].um_f_330(lap - 1);
                int var36 = menuSprites[12].um_g_339(lap - 1);
                var27 -= var36 >> 1;
                sprite4 = u_aol_c[2];
                String text6 = "/" + lapCount;
                sprite4.um_a_158(text6, null);
                int var38 = AnimatedSprite.textWidth + 4;
                GameEngine.um_c_295(GameEngine.graphics, 440 - var35 - var31, var27 - (var28 >> 1), var35, var28);
                GameEngine.um_c_295(GameEngine.graphics, var31 + 440, var27 - (var28 >> 1), var38, var28);
                lap = 6326472;
                GameEngine.graphics.setColor(lap);
                int var39 = 440 - var35 - var31 + 1;
                int var40 = var27 - (var28 >> 1) + 2;
                int var41 = var35 - 4;
                int var42 = var28 - 4;
                int var43 = var41;
                lap = var40;
                var36 = var39;
                GameEngine.um_c_295(GameEngine.graphics, var36, lap, var43, var42);
                int var44 = var31 + 440 + 1;
                var40 = var27 - (var28 >> 1) + 2;
                var41 = var38 - 4;
                var43 = var28 - 4;
                var38 = var41;
                var36 = var40;
                lap = var44;
                GameEngine.um_c_295(GameEngine.graphics, lap, var36, var38, var43);
                var43 = 16777215;
                GameEngine.graphics.setColor(var43);
                u_aol_c[2].um_a_72(1);
                sprite4 = u_aol_c[2];
                Graphics graphics6 = GameEngine.graphics;
                String text7 = GameEngine.um_b_244(30);
                int var47 = 440 - var35 - var31 + 2;
                var43 = var27 - (var28 >> 1) + 2;
                var38 = var47;
                String text8 = text7;
                graphics5 = graphics6;
                sprite4.um_a_166(graphics5, text8, var38, var43, 20, true);
                sprite4 = u_aol_c[2];
                String text9 = "/" + lapCount;
                var47 = var31 + 440 + 1;
                var31 = var27 - (var28 >> 1) + 2;
                int var50 = var47;
                String text10 = text9;
                Graphics graphics7 = GameEngine.graphics;
                sprite4.um_a_166(graphics7, text10, var50, var31, 20, true);
            }

            if ((k_i_cm & 524288) != 0 && selectedEventCategory != 6) {
                km_bl_497();
            }

            if ((k_i_cm & 64) != 0) {
                um_ak_227();
            }

            if ((k_i_cm & 128) != 0) {
                um_al_228();
            }

            if ((k_i_cm & 256) != 0 && gameState == 42) {
                AnimatedSprite sprite5 = menuSprites[14];
                Graphics graphics8 = GameEngine.graphics;
                sprite5.um_a_163(graphics8, 9, 0, 130, 0, 0, 0);
                formatTime(u_i_cD, true, true, false);
                String text11;
                int var56 = (text11 = numberBuffer.toString()).indexOf(46);
                u_aol_c[2].um_a_72(1);
                sprite5 = u_aol_c[2];
                Graphics graphics9 = GameEngine.graphics;
                String text12 = text11.substring(0, var56);
                Graphics g3 = graphics9;
                sprite5.um_a_166(g3, text12, 25, 135, 20, true);
                u_aol_c[2].um_a_72(1);
                sprite5 = u_aol_c[2];
                graphics9 = GameEngine.graphics;
                String text13 = text11.substring(var56);
                g3 = graphics9;
                sprite5.um_a_166(g3, text13, 63, 135, 20, true);
            }

            if ((k_i_cm & 1024) != 0 && gameState == 42) {
                AnimatedSprite sprite6 = menuSprites[14];
                Graphics graphics10 = GameEngine.graphics;
                sprite6.um_a_163(graphics10, 9, 0, 130, 0, 0, 0);
                formatTime(u_i_cG, true, true, false);
                String text14;
                int var64 = (text14 = numberBuffer.toString()).indexOf(46);
                u_aol_c[2].um_a_72(1);
                sprite6 = u_aol_c[2];
                Graphics graphics11 = GameEngine.graphics;
                String text15 = text14.substring(0, var64 + 1);
                Graphics g4 = graphics11;
                sprite6.um_a_166(g4, text15, 25, 135, 20, true);
                u_aol_c[2].um_a_72(1);
                sprite6 = u_aol_c[2];
                graphics11 = GameEngine.graphics;
                String text16 = text14.substring(var64 + 1);
                g4 = graphics11;
                sprite6.um_a_166(g4, text16, 63, 135, 20, true);
            }

            if ((k_i_cm & 2048) != 0) {
                km_v_726(u_i_ca, timeAttackTime);
            }

            if ((k_i_cm & 4096) != 0 && gameState == 42) {
                int var69 = GameEngine.um_b_244(81).toCharArray()[0];
                formatThousands(driftScore, (char)var69, false);
                u_aol_c[2].um_a_72(1);
                AnimatedSprite sprite7 = u_aol_c[2];
                Graphics graphics12 = GameEngine.graphics;
                String text17 = GameEngine.um_b_244(48) + numberBuffer.toString();
                int var73 = DeviceConfig.screenWidth >> 1;
                int var74 = DeviceConfig.screenHeight >> 1;
                var69 = var73;
                String text18 = text17;
                Graphics g5 = graphics12;
                sprite7.um_a_166(g5, text18, var69, var74, 17, true);
            }

            if ((k_i_cm & 131072) != 0) {
                if (gameState == 42) {
                    if (isStopAndGoPenaltyActive) {
                        GameEngine.setTranslucentFillColor(Integer.MIN_VALUE);
                        GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                    }

                    AnimatedSprite sprite8 = menuSprites[39];
                    int stopAndGoLightFrame2 = stopAndGoLightFrame;
                    Graphics graphics13 = GameEngine.graphics;
                    sprite8.um_a_163(graphics13, stopAndGoLightFrame2, 120, 100, 0, 0, 0);
                }

                km_v_726(u_i_ca, stopAndGoTime);
            }

            if ((k_i_cm & 262144) != 0 && gameState == 42) {
                char var80 = GameEngine.um_b_244(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var80, false);
                String text19 = GameEngine.um_b_244(48) + numberBuffer.toString();
                u_aol_c[2].um_a_72(1);
                AnimatedSprite sprite9 = u_aol_c[2];
                int var83 = DeviceConfig.screenWidth >> 1;
                int var84 = DeviceConfig.screenHeight >> 1;
                int var85 = var83;
                String text20 = text19;
                Graphics graphics14 = GameEngine.graphics;
                sprite9.um_a_166(graphics14, text20, var85, var84, 17, true);
            }

            if ((k_i_cm & 8192) != 0 && gameState == 42) {
                AnimatedSprite sprite10 = menuSprites[14];
                Graphics graphics15 = GameEngine.graphics;
                sprite10.um_a_163(graphics15, 9, 0, 130, 0, 0, 0);
                formatTime(maybeEventTimerEvent9, true, true, false);
                String text21;
                int var91 = (text21 = numberBuffer.toString()).indexOf(46);
                u_aol_c[2].um_a_72(1);
                sprite10 = u_aol_c[2];
                Graphics graphics16 = GameEngine.graphics;
                String text22 = text21.substring(0, var91 + 1);
                Graphics g6 = graphics16;
                sprite10.um_a_166(g6, text22, 25, 135, 20, true);
                u_aol_c[2].um_a_72(1);
                sprite10 = u_aol_c[2];
                graphics16 = GameEngine.graphics;
                String text23 = text21.substring(var91 + 1);
                g6 = graphics16;
                sprite10.um_a_166(g6, text23, 63, 135, 20, true);
            }

            if ((k_i_cm & 65536) != 0) {
                if (k_i_fO >= 0) {
                    int var96;
                    formatTime(var96 = k_ai_ba[k_i_fO], true, true, false);
                    u_aol_c[2].um_a_72(1);
                    AnimatedSprite sprite11 = u_aol_c[2];
                    Graphics graphics17 = GameEngine.graphics;
                    String text24 = numberBuffer.toString();
                    Graphics g7 = graphics17;
                    sprite11.um_a_166(g7, text24, 145, 110, 24, true);
                    if (++k_i_fP > 50) {
                        k_i_fP = 0;
                        k_i_fO = -1;
                    }
                }

                if (k_i_fQ >= 0) {
                    int var101 = k_ai_ba[k_i_fQ + 1] - k_ai_ba[k_i_fQ];
                    if (k_ai_ba[k_i_fQ + 2] > 0) {
                        var101 = -var101;
                        u_aol_c[2].um_a_72(2);
                    } else {
                        u_aol_c[2].um_a_72(0);
                    }

                    formatTime(var101, true, true, true);
                    AnimatedSprite sprite12 = u_aol_c[2];
                    Graphics graphics18 = GameEngine.graphics;
                    String text25 = numberBuffer.toString();
                    Graphics g8 = graphics18;
                    sprite12.um_a_166(g8, text25, 145, 130, 24, true);
                    if (++k_i_fR > 50) {
                        k_i_fR = 0;
                        k_i_fQ = -1;
                    }
                }
            }

            if ((k_i_cm & 1048576) != 0) {
                int var106 = playerRacer.u_i_L;
                int var107 = playerRacer.u_i_L;
                int lastUsedItem = playerRacer.lastUsedItem;
                boolean var109 = selectedEventCategory != 6;
                if (tutorialStep == 6) {
                    var107 = 3;
                    var106 = 3;
                }

                switch (playerRacer.u_i_L) {
                    case 0:
                    case 3:
                    case 6:
                        if (playerRacer.u_i_N == -1 && playerRacer.itemRouletteTimer <= 0) {
                            playerRacer.u_i_L = -1;
                        }
                }

                if (var106 != -1) {
                    AnimatedSprite sprite13 = menuSprites[26];
                    Graphics graphics19 = GameEngine.graphics;
                    sprite13.um_a_163(graphics19, 18, 683, 363, 0, 0, 0);
                    if (var107 == 8) {
                        var107 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                    }

                    sprite13 = menuSprites[26];
                    int var112 = var107;
                    Graphics graphics20 = GameEngine.graphics;
                    sprite13.um_a_163(graphics20, var112, 683, 363, 0, 0, 0);
                    if (playerRacer.itemRouletteTimer <= 0 && var109) {
                        u_aol_c[2].um_a_72(0);
                        sprite13 = u_aol_c[2];
                        Graphics graphics21 = GameEngine.graphics;
                        String text26 = GameEngine.um_b_244(var106 + 82);
                        var112 = KIfc_r.u_i_aO + 6;
                        String text27 = text26;
                        Graphics g9 = graphics21;
                        sprite13.um_a_166(g9, text27, 440, var112, 17, true);
                    }

                    if (playerRacer.u_z_e || u_z_ai) {
                        GameEngine.setTranslucentFillColor(-1156579328);
                        GameEngine.fillRectTranslucent(
                            GameEngine.graphics,
                            683 + menuSprites[26].um_b_248(18, 0),
                            363 + menuSprites[26].um_c_284(18, 0),
                            menuSprites[26].um_f_330(18),
                            menuSprites[26].um_g_339(18)
                        );
                        return;
                    }
                } else if (lastUsedItem != -1 && playerRacer.lastUsedItemTimer > 0) {
                    var107 = lastUsedItem;
                    AnimatedSprite sprite14 = menuSprites[26];
                    Graphics graphics22 = GameEngine.graphics;
                    sprite14.um_a_163(graphics22, 18, 683, 363, 0, 0, 0);
                    if ((u_i_D & 1) == 1) {
                        if (var107 == 8) {
                            var107 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                        }

                        sprite14 = menuSprites[26];
                        int var120 = var107;
                        Graphics graphics23 = GameEngine.graphics;
                        sprite14.um_a_163(graphics23, var120, 683, 363, 0, 0, 0);
                        if (var109) {
                            u_aol_c[2].um_a_72(0);
                            sprite14 = u_aol_c[2];
                            Graphics graphics24 = GameEngine.graphics;
                            String text28 = GameEngine.um_b_244(lastUsedItem + 82);
                            var120 = KIfc_r.u_i_aO + 6;
                            String text29 = text28;
                            Graphics g10 = graphics24;
                            sprite14.um_a_166(g10, text29, 440, var120, 17, true);
                        }

                        if (u_ai_aF == null) {
                            um_au_237();
                        }

                        if (um_b_275(u_ai_aF)) {
                            GameEngine.setTranslucentFillColor(16711680);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, u_ai_aF[0] - 1, u_ai_aF[1] - 1, u_ai_aF[2] + 2, u_ai_aF[3] + 2);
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
        sprite.um_a_211(u_ai_bc, var1, 0, 0, 0);
        int var6;
        int var7;
        return Math.abs(var6 = u_ai_bc[0]) + Math.abs(var7 = u_ai_bc[2]);
    }

    private static boolean um_l_383(int var0) {
        return 2 == k_i_cq;
    }

    private static void um_U_54(int var0) {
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

    private static void um_V_56(int var0) {
        if (playerRacer.segmentIndex != k_i_cn) {
            k_i_cn = playerRacer.segmentIndex;
        }

        switch (k_i_cq) {
            case 1:
                k_i_co -= var0;
                k_i_cp = 100 * k_i_co / 800;
                if (k_i_co <= 0) {
                    k_i_co = 0;
                    um_U_54(2);
                    return;
                }
                break;
            case 2:
                if ((k_i_cm & 4) != 0) {
                    var0 = var0;
                    if (u_i_fx > 0) {
                        u_i_fx -= var0;
                        if (u_i_fy > 0) {
                            u_i_fy -= var0;
                            return;
                        }

                        u_z_ap = !u_z_ap;
                        u_i_fy = RaceHudLayout.u_i_e;
                    }
                }
        }
    }

    static final int um_a_77(int var0, int var1) {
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
        short var0 = 90;
        if (gameState == 42 || gameState == 41 || gameState == 33) {
            if (selectedEventCategory == 6) {
                var0 = 130;
            } else {
                var0 = 90;
            }
        }

        if (k_i_cs != playerRacer.ringCount) {
            k_i_cs = k_i_cs + (playerRacer.ringCount - k_i_cs > 0 ? 1 : -1);
        }

        AnimatedSprite sprite = menuSprites[12];
        Graphics graphics = GameEngine.graphics;
        int var3 = var0 + menuSprites[30].um_g_339(17) + 4;
        Graphics g = graphics;
        sprite.um_a_163(g, 6, 10, var3, 0, 0, 0);
        int var5 = var0 + menuSprites[30].um_g_339(17) + 4;
        int var6 = k_i_cs * 99 / 10;
        int var7 = var5;
        GameEngine.um_b_271(GameEngine.graphics, 10, var7, var6, 10);
        sprite = menuSprites[12];
        graphics = GameEngine.graphics;
        var3 = var0 + menuSprites[30].um_g_339(17) + 4;
        g = graphics;
        sprite.um_a_163(g, 7, 10, var3, 0, 0, 0);
        int screenHeight2 = DeviceConfig.screenHeight;
        var7 = DeviceConfig.screenWidth;
        GameEngine.um_b_271(GameEngine.graphics, 0, 0, var7, screenHeight2);
        sprite = menuSprites[30];
        int var9 = var0;
        g = GameEngine.graphics;
        sprite.um_a_163(g, 17, 10, var9, 0, 0, 0);
        u_aol_c[2].um_a_72(0);
        sprite = u_aol_c[2];
        graphics = GameEngine.graphics;
        String text = "X " + playerRacer.ringCount;
        int var11 = 10 + menuSprites[30].um_f_330(17) + 4;
        int var12 = var0 + 6;
        var9 = var11;
        String text2 = text;
        Graphics g2 = graphics;
        sprite.um_a_166(g2, text2, var9, var12, 20, true);
    }

    static RaceEntity um_c_281(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (racers[var1].racePosition == var0) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void um_ak_227() {
        for (int var0 = 0; var0 < 3; var0++) {
            AnimatedSprite sprite = menuSprites[14];
            int var2 = var0 + 6;
            int var3 = 10 + var0 * 25;
            int var4 = var2;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, var4, 200, var3, 0, 0, 0);
            byte var6 = 0;
            int[][] ints = eventParams[raceTrackIndex[var6]];
            var6 = 0;
            formatTime(milliToFixed(ints[raceVariantIndex[var6]][var0 + 1]), true, true, false);
            u_aol_c[2].um_a_72(1);
            sprite = u_aol_c[2];
            Graphics graphics2 = GameEngine.graphics;
            String text = numberBuffer.toString();
            var3 = 10 + var0 * 25 + 2;
            String text2 = text;
            graphics = graphics2;
            sprite.um_a_166(graphics, text2, 320, var3, 24, true);
        }
    }

    private static void um_al_228() {
        for (int var0 = 0; var0 < 3; var0++) {
            AnimatedSprite sprite = menuSprites[14];
            int var2 = var0 + 6;
            int var3 = 10 + var0 * 25;
            int var4 = var2;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_163(graphics, var4, 200, var3, 0, 0, 0);
            char var6 = GameEngine.um_b_244(81).toCharArray()[0];
            u_aol_c[2].um_a_72(1);
            byte var7 = 0;
            int[][] ints = eventParams[raceTrackIndex[var7]];
            byte var9 = 0;
            formatThousands(ints[raceVariantIndex[var9]][var0 + 1], var6, false);
            sprite = u_aol_c[2];
            Graphics graphics2 = GameEngine.graphics;
            String text = numberBuffer.toString();
            var3 = 10 + var0 * 25 + 2;
            String text2 = text;
            graphics = graphics2;
            sprite.um_a_166(graphics, text2, 300, var3, 24, true);
        }
    }

    private static void km_v_726(int var0, int var1) {
        if (gameState == 42) {
            AnimatedSprite sprite = u_aol_c[2];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_244(46);
            Graphics g = graphics;
            sprite.um_a_166(g, text, 245, 10, 24, true);
            formatTime(var0, true, true, false);
            u_aol_c[2].um_a_72(1);
            sprite = u_aol_c[2];
            graphics = GameEngine.graphics;
            String text2 = numberBuffer.toString();
            int var7 = DeviceConfig.screenWidth - 5 - menuSprites[63].um_f_330(u_i_eo);
            String text3 = text2;
            Graphics g2 = graphics;
            sprite.um_a_166(g2, text3, var7, 10, 24, true);
            sprite = u_aol_c[2];
            graphics = GameEngine.graphics;
            String text4 = GameEngine.um_b_244(47);
            g2 = graphics;
            sprite.um_a_166(g2, text4, 245, 35, 24, true);
            formatTime(var1, true, true, false);
            String text5 = numberBuffer.toString();
            u_aol_c[2].um_a_72(1);
            sprite = u_aol_c[2];
            graphics = GameEngine.graphics;
            int var12 = DeviceConfig.screenWidth - 5 - menuSprites[63].um_f_330(u_i_eo);
            String text6 = text5;
            Graphics g3 = graphics;
            sprite.um_a_166(g3, text6, var12, 35, 24, true);
        }
    }

    private static void um_W_58(int var0) {
        u_i_V = -1;
        u_i_dL = 20;
        u_i_dM = -20;
        short var1 = 1000;
        switch (var0) {
            case 0:
                u_i_V = 2;
                u_i_U = 6;
                break;
            case 1:
                u_i_V = 5;
                u_i_U = 6;
                break;
            case 2:
                u_i_V = 4;
                u_i_U = 6;
                break;
            case 3:
                u_i_V = 3;
                u_i_U = 6;
                u_aop_a = new AlphaSpriteAnimator[5];

                for (int var2 = 0; var2 < 5; var2++) {
                    UCls_c.um_b_252(25, var2 + 8, 1);
                    u_aop_a[var2] = new AlphaSpriteAnimator(false);
                    u_aop_a[var2].um_a_85(25, var2 + 8, 1000, 0);
                }

                u_i_dL >>= 1;
                u_i_dM >>= 1;
                break;
            case 4:
                u_i_V = 6;
                u_i_U = 6;
                break;
            case 5:
                u_i_V = 13;
                u_i_U = 6;
                var1 = 7000;
                break;
            default:
                u_i_V = -1;
                u_i_U = 6;
        }

        u_i_T = roadHalfWidth;
        u_i_S = -roadHalfWidth;
        if (u_i_V >= 0) {
            KCls_v.um_b_252(25, u_i_V, 6);
            (movingHazardAnimator = new SpriteAnimator(false)).um_a_85(25, u_i_V, var1, -1);
        }
    }

    static void releaseTrackHazard() {
        KCls_v.um_c_285(25, u_i_V);
        movingHazardAnimator = null;

        for (int var0 = 0; var0 < 5; var0++) {
            UCls_c.um_c_285(25, var0 + 8);
        }

        u_aop_a = null;
    }

    private static void convertBoostPadImages() {
        for (int var0 = 0; var0 < 3; var0++) {
            if (u_aimage_a[var0] == null) {
                return;
            }

            int var1 = u_aimage_a[var0].getWidth();
            int var2 = u_aimage_a[var0].getHeight();
            u_aai_k[var0] = new int[var1 * var2];
            getImageRgb(u_aimage_a[var0], u_aai_k[var0], 0, var1, 0, 0, var1, var2);

            for (int var3 = 0; var3 < u_aai_k[var0].length; var3++) {
                if ((u_aai_k[var0][var3] & 16777215) == 16711935) {
                    u_aai_k[var0][var3] = u_aai_k[var0][var3] & 16777215;
                }
            }

            u_aimage_a[var0] = null;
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
                um_a_212(u_aai_k[2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
                return;
            }

            var2 = raceFrameCount >> 4 & 1;
            var2 = Math.max(0, Math.min(var2, 1));
            um_a_212(u_aai_k[var2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
        }
    }

    private static void createHazeGradientImage(int var0, int var1, int var2) {
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        label40: {
            u_image_a = null;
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
                    int var6 = um_b_251(0, 170, GameEngine.FIXED_ONE * var5 / 20);
                    int var7 = var5 * 40 + var4;
                    ints[var7] = 16777215;
                    ints[var7] |= var6 << 24;
                }
            }

            u_image_a = Image.createRGBImage(ints, 40, 20, true);
        }

        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    private static void drawWeatherType1() {
        if (u_z_aa) {
            try {
                switch (u_i_dO) {
                    case 0:
                        return;
                    case 1:
                        if (u_z_ac) {
                            int var0 = u_i_ed;
                            int var1 = u_i_ec;
                            int var2 = 0;
                            int length = RainConstants.SUN_GLARE_OFFSETS.length;

                            for (int var4 = 0; var4 < length; var4++) {
                                int var5 = RainConstants.SUN_GLARE_OFFSETS[var4] + var1;
                                if (var4 > 0) {
                                    var2 += u_i_eb
                                        * (RainConstants.SUN_GLARE_OFFSETS[var4] - RainConstants.SUN_GLARE_OFFSETS[var4 - 1])
                                        / (RainConstants.SUN_GLARE_OFFSETS[1] - RainConstants.SUN_GLARE_OFFSETS[0]);
                                }

                                int var6 = var0 - var2;
                                AnimatedSprite sprite = menuSprites[59];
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

    private static final int um_j_368(int var0, int var1) {
        return u_ab_p[(var0 << 2) + var1];
    }

    private static final void um_ao_231() {
        Image image;
        u_i_dU = (image = loadImageFromPack(k_ai_al[13])).getWidth();
        u_i_dT = image.getHeight();
        u_ai_aC = new int[u_i_dU * u_i_dT];
        image.getRGB(u_ai_aC, 0, u_i_dU, 0, 0, u_i_dU, u_i_dT);

        for (int var1 = u_ai_aC.length - 1; var1 >= 0; var1--) {
            u_ai_aC[var1] = u_ai_aC[var1] & 1895825407;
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

    private static void um_g_344(int var0, int var1, int var2, int var3) {
        int var4 = u_i_dX >> 1;
        int var5 = u_i_dX >> 1;
        boolean var6 = false;
        int var7 = var3;
        int var8 = var5;
        int var9 = var4;
        var3 = u_i_dW;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        int var10 = 0;
        int var11 = 0;
        int[][] ints = u_aaai_e[var0];

        for (int var13 = 0; var13 <= 36; var13++) {
            int var14 = var13 % 36;
            int var15 = (GameEngine.u_i_c2 >> 4) + ints[0][var14];
            int var16 = ints[1][var14];
            int var17 = ints[2][var14];
            var14 = GameEngine.fixedMultiply(var16, GameEngine.cos(var15 - GameEngine.ANGLE_90));
            var17 = var17;
            var15 = GameEngine.fixedMultiply(var16, GameEngine.cos(var15));
            int var18 = GameEngine.fixedMultiply(var17, GameEngine.cos(u_i_dY));
            var17 = u_i_dY;
            var18 = GameEngine.subtractInt(var18, GameEngine.fixedMultiply(var15, GameEngine.cos(u_i_dY - GameEngine.ANGLE_90)));
            var17 = u_i_dY;
            var17 = GameEngine.addInt(
                GameEngine.fixedMultiply(var18, GameEngine.cos(u_i_dY - GameEngine.ANGLE_90)), GameEngine.fixedMultiply(var15, GameEngine.cos(u_i_dY))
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

    private static void um_ap_232() {
        while (k_i_k < 92 && !u_az_c[k_i_k << 2]) {
            k_i_k++;
            k_i_n++;
        }

        if (k_i_k < 92) {
            int var0 = 0;
            var0 = k_i_k;
            u_aol_b[var0] = loadSpriteSimple(var0, false, 0, -1);
            k_i_k++;
            k_i_j--;
        } else {
            k_i_k = 0;
            GameEngine.closePackStream();
        }
    }

    private static void prepareRaceSprites() {
        for (int var0 = 0; var0 < 92; var0++) {
            if (u_az_c[var0 << 2]) {
                if (u_az_c[(var0 << 2) + 1]) {
                    UCls_c.um_a_113(var0, 0, null, 6, true, true);
                } else if (u_az_c[(var0 << 2) + 2]) {
                    AnimatedSprite sprite;
                    int var2 = (sprite = u_aol_b[var0]).um_a_62();

                    for (int var3 = 0; var3 < var2; var3++) {
                        UCls_c.um_a_114(var0, var3, null, true, false);
                    }
                } else {
                    AnimatedSprite sprite2;
                    int var5 = (sprite2 = u_aol_b[var0]).um_a_62();

                    for (int var6 = 0; var6 < var5; var6++) {
                        UCls_c.um_a_114(var0, var6, null, true, true);
                    }
                }
            }
        }
    }

    public static final boolean getSceneryCollisionRange(int var0, int var1) {
        int var2 = var0 & 0xFF;
        if ((var0 & 0xFF000000) != -16777216 && k_aas_f[var2] != null) {
            int var3;
            if ((var3 = (var0 & 2048)) != 0) {
                var3 = getLeftLaneBlockEdge(var1);
                u_i_ae = -k_aas_f[var2][1] + var3;
                u_i_af = -k_aas_f[var2][0] + var3;
            } else {
                var3 = ((getRightLaneBlockEdge(var1)));
                u_i_ae = k_aas_f[var2][0] + var3;
                u_i_af = k_aas_f[var2][1] + var3;
            }

            return true;
        } else {
            return false;
        }
    }

    private static void drawSceneryObjectIfVisible(int var0, int var1, int var2) {
        if (segmentRoadsideImage[(slotSegmentIndex[var1] << 1) + 1] != 6) {
            um_h_353(var0, var1, var2, var0 & 3072);
        }
    }

    public static boolean isEventObjectForCurrentVariant(int var0) {
        var0 = (var0 & 3840) >> 8;
        byte var1 = 0;
        return raceVariantIndex[var1] == var0;
    }

    public static int um_s_413(int var0) {
        var0 &= 255;
        byte var1 = 0;
        int[][] ints = eventExtraInts[raceTrackIndex[var1]];
        var1 = 0;
        int var3;
        return ((var3 = ints[raceVariantIndex[var1]][var0]) & 32768) != 0 ? playerRacer.lap : (var3 & 28672) >> 12;
    }

    private static void um_h_353(int var0, int var1, int var2, int var3) {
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

        int var14 = k_ai_aK[var4];

        for (int var15 = 0; var15 < var14; var15++) {
            short[] shorts;
            if ((shorts = k_aaas_a[var4][var15])[0] == 0) {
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
                            var31 = var30 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? k_ai_aF[var1] : k_ai_aG[var1]);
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
                        if ((var51 <= 15360 || var48 <= 15360 || var45 <= 15360)
                            && (var51 > 10 || var48 > 10 || var45 > 10)
                            && ((var41 & 256) == 0 || var51 <= 11520 || var48 <= 11520 || var45 <= 11520)) {
                            if ((var41 & 4096) != 0) {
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

                                    UCls_c.um_a_72(var42 >> 8 & 0xFF);
                                    if (var51 == var48 && var48 == var45) {
                                        int var65 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var39;
                                        int var66 = Math.abs(var38) * var65 / UCls_c.um_a_101(var42 & 0xFF, 0, 0, GameEngine.FIXED_ONE, true);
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

                                        UCls_c.um_a_98(var67, 0, var66, var68, var57, var63 ? 1 : 0, true, 0, false);
                                    } else {
                                        UCls_c.um_a_93(var42 & 0xFF, 0, var56, var58, var57, var59, var60, var61, var63 ? 1 : 0, true);
                                    }

                                    UCls_c.um_a_63();
                                }
                            } else {
                                int var72 = 0;
                                if (var51 > k_i_dI) {
                                    var72 = (var51 - k_i_dI << 8) / (15360 - k_i_dI);
                                }

                                if (var72 != 0) {
                                    if ((var41 & 512) != 0) {
                                        var42 = blendColors(getSunGlareColorFor(u_i_eb, (var52 + var49 + var46) / 3, k_i_dG), var42, var72);
                                    } else {
                                        var42 = blendColors(um_k_376(u_i_eb, (var52 + var49 + var46) / 3), var42, var72);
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
                                        um_a_90(var104, var105, var106, var107, var108, var109);
                                        var106 = var108;
                                        var107 = var109;
                                        var46 = var102 + ((var96 << DeviceConfig.fixedPointShift) / var98 * var101 >> DeviceConfig.fixedPointShift);
                                        var44 = var103 + ((var100 << DeviceConfig.fixedPointShift) / var98 * var101 >> DeviceConfig.fixedPointShift);
                                        var108 = screenCenterX + var46 * maybeCameraPresetParam / 10;
                                        var109 = maybeCameraPreset - var44 * maybeCameraPresetParam / 10;
                                        um_a_90(var104, var105, var106, var107, var108, var109);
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
                                        um_a_90(var119, var120, var121, var122, var123, var124);
                                        var123 = var121;
                                        var124 = var122;
                                        var49 = var117 + ((var110 << DeviceConfig.fixedPointShift) / var112 * var116 >> DeviceConfig.fixedPointShift);
                                        var47 = var118 + ((var114 << DeviceConfig.fixedPointShift) / var112 * var116 >> DeviceConfig.fixedPointShift);
                                        var121 = screenCenterX + var49 * maybeCameraPresetParam / 10;
                                        var122 = maybeCameraPreset - var47 * maybeCameraPresetParam / 10;
                                        um_a_90(var119, var120, var121, var122, var123, var124);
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
                                        um_a_90(var134, var135, var136, var137, var138, var139);
                                        var134 = var138;
                                        var135 = var139;
                                        var46 = var132 + ((var126 << DeviceConfig.fixedPointShift) / var128 * var131 >> DeviceConfig.fixedPointShift);
                                        var44 = var133 + ((var130 << DeviceConfig.fixedPointShift) / var128 * var131 >> DeviceConfig.fixedPointShift);
                                        var138 = screenCenterX + var46 * maybeCameraPresetParam / 10;
                                        var139 = maybeCameraPreset - var44 * maybeCameraPresetParam / 10;
                                        um_a_90(var134, var135, var136, var137, var138, var139);
                                        continue;
                                    }
                                }

                                int var140 = screenCenterX + var52 * maybeCameraPresetParam / var51;
                                int var141 = maybeCameraPreset - var50 * maybeCameraPresetParam / var51;
                                int var142 = screenCenterX + var49 * maybeCameraPresetParam / var48;
                                int var143 = maybeCameraPreset - var47 * maybeCameraPresetParam / var48;
                                int var144 = screenCenterX + var46 * maybeCameraPresetParam / var45;
                                int var145 = maybeCameraPreset - var44 * maybeCameraPresetParam / var45;
                                um_a_90(var140, var141, var142, var143, var144, var145);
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
                        int var154 = var153 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? k_ai_aF[var1] : k_ai_aG[var1]);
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
                                var162 = (var151 - k_i_dI << 8) / (15360 - k_i_dI);
                            }

                            if (var162 != 0) {
                                var155 = k_i_dH;
                                if (u_i_dO == 1) {
                                    var155 = um_k_376(u_i_eb, (var153 + var154) / 2);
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
                        int var172 = var171 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? k_ai_aF[var1] : k_ai_aG[var1]);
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
                                var178 = (var169 - k_i_dI << 8) / (15360 - k_i_dI);
                            }

                            if (var178 != 0) {
                                int var179 = k_i_dH;
                                if (u_i_dO == 1) {
                                    var179 = um_k_376(u_i_eb, (var171 + var172) / 2);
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
                            int var186 = (var185 = GameEngine.um_a_159(GameEngine.graphics)) + GameEngine.um_c_293(GameEngine.graphics);
                            int var187;
                            int var188 = (var187 = GameEngine.um_b_269(GameEngine.graphics)) + GameEngine.um_d_313(GameEngine.graphics);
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
                                GameEngine.um_c_289(var184, var183, var182, var181);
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
                            var199 = (var2 != 0 ? roadHalfWidth + var2 : k_ai_aF[var1]) - var196 + var11 * var192 / 1024 + var8 * (1024 - var192) / 1024;
                            var200 = (var2 != 0 ? roadHalfWidth + var2 : k_ai_aF[var1]) - var197 + var11 * var193 / 1024 + var8 * (1024 - var193) / 1024;
                        } else {
                            var199 = (var2 != 0 ? roadHalfWidth + var2 : k_ai_aG[var1]) + var196 + var11 * var192 / 1024 + var8 * (1024 - var192) / 1024;
                            var200 = (var2 != 0 ? roadHalfWidth + var2 : k_ai_aG[var1]) + var197 + var11 * var193 / 1024 + var8 * (1024 - var193) / 1024;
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
                            int var202 = GameEngine.u_i_c2 % var0;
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
                            if ((var203 = var196 / UCls_c.um_a_101(var195, 0, 0, GameEngine.FIXED_ONE, true)) > GameEngine.FIXED_ONE) {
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

                            UCls_c.um_a_95(var195, 0, var203, var204, var201, var7 ? 1 : 0, var202, var0, true, false);
                        } else {
                            var194 = 0;
                            int var208;
                            if (((var208 = shorts[11]) & 15) == 2) {
                                int var209 = var208 >> 4;
                                int var210 = u_ai_s[racers[(var209 - 1) / 7].racerId];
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
                            if ((var213 = var196 / UCls_c.um_a_101(var195, var194, 0, GameEngine.FIXED_ONE, true)) > GameEngine.FIXED_ONE) {
                                var201 -= var198 * var191 / var213;
                            } else {
                                var201 -= var198 * var191 >> DeviceConfig.fixedPointShift;
                            }

                            UCls_c.um_a_72(0);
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

                            UCls_c.um_a_98(var195, var194, var213, var214, var201, var7 ? 1 : 0, true, 0, false);
                        }
                    }
                }
            }
        }
    }

    private static void um_a_90(int var0, int var1, int var2, int var3, int var4, int var5) {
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

    private static void um_ar_234() {
        u_i_ec = u_i_eW + 70;
        u_i_ed = (u_i_ed = u_i_eV + 167) % u_i_eZ;

        while (u_i_ed < 0) {
            u_i_ed = u_i_ed + u_i_eZ;
        }

        boolean var0;
        label25: {
            byte var1 = segmentRoadsideImage[playerRacer.segmentIndex << 1];
            if (k_as_j[var1] != 7 && k_as_j[var1] != 13 && k_as_j[var1] != 8) {
                var1 = 0;
                if (raceTrackIndex[var1] != 3) {
                    var0 = true;
                    break label25;
                }
            }

            var0 = false;
        }

        u_z_ac = var0;
        if (u_i_ed >= -20 && u_i_ed <= 0 + u_i_fr + 20) {
            int var2;
            u_i_eb = var2 = u_i_ed - (0 + u_i_fr / 2);
        } else {
            u_i_eb >>= 1;
            u_z_ac = false;
        }
    }

    private static int um_k_376(int var0, int var1) {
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
        if (UCls_t.u_z_a) {
            u_i_em = var1;
            u_i_en = u_i_ag - var0;
        } else {
            u_i_em = var0;
            u_i_en = var1;
        }

        InGamePromotion.km_b_419(u_i_em, u_i_en);
    }

    protected final void pointerReleased(int var0, int var1) {
        if (UCls_t.u_z_a) {
            u_i_em = var1;
            u_i_en = u_i_ag - var0;
            u_i_ei = var1;
            u_i_ej = u_i_ag - var0;
        } else {
            u_i_em = var0;
            u_i_en = var1;
            u_i_ei = var0;
            u_i_ej = var1;
        }

        u_z_ad = true;
        InGamePromotion.km_a_105(u_i_ei, u_i_ej);
    }

    protected final void pointerDragged(int var0, int var1) {
        if (UCls_t.u_z_a) {
            u_i_em = var1;
            u_i_en = u_i_ag - var0;
        } else {
            u_i_em = var0;
            u_i_en = var1;
        }

        InGamePromotion.km_c_522(u_i_em, u_i_en);
    }

    private static boolean um_a_204(int[] ints) {
        return um_a_86(ints[0], ints[1], ints[2], ints[3]);
    }

    private static boolean um_a_86(int var0, int var1, int var2, int var3) {
        return km_a_120(u_i_eg, u_i_eh, var0, var1, var2, var3);
    }

    private static boolean um_b_275(int[] ints) {
        return um_b_255(ints[0], ints[1], ints[2], ints[3]);
    }

    private static boolean um_k_372() {
        return u_i_em != -1
            && u_i_en != -1
            && (u_ai_aD == null ? false : (u_ai_aD.length < 4 ? false : km_a_120(u_i_ek, u_i_el, u_ai_aD[0], u_ai_aD[1], u_ai_aD[2], u_ai_aD[3])));
    }

    private static boolean um_b_255(int var0, int var1, int var2, int var3) {
        return km_a_120(u_i_ek, u_i_el, var0, var1, var2, var3);
    }

    private static boolean km_a_120(int var0, int var1, int var2, int var3, int var4, int var5) {
        return var0 == -1 && var1 == -1 ? false : var0 >= var2 && var0 <= var2 + var4 && var1 >= var3 && var1 <= var3 + var5;
    }

    private static int[][] um_a_206(int[] ints) {
        int[][] ints2 = null;
        int var2;
        ints2 = new int[var2 = ints.length][4];
        int[] ints3 = new int[4];
        menuSprites[4].um_a_112(u_i_cy, 0, ints3, 0);
        int var4 = menuSprites[63].um_g_339(3);
        int var5 = menuSprites[63].um_f_330(3);
        int var6 = DeviceConfig.screenWidth >> 1;
        int var7 = (DeviceConfig.screenHeight >> 1) + ints3[1];

        for (int var8 = 0; var8 < var2; var8++) {
            (ints2[var8])[0] = var6 - (var5 >> 1);
            (ints2[var8])[1] = var7 + var8 * var4;
            (ints2[var8])[2] = var5;
            (ints2[var8])[3] = var4;
        }

        return (int[][])ints2;
    }

    private static int[][] um_a_83(int var0, int var1, int var2) {
        int[][] ints = null;
        ints = new int[var0][4];
        int var4 = menuSprites[63].um_f_330(1);
        int var5 = menuSprites[63].um_g_339(1);

        for (int var6 = 0; var6 < var0; var6++) {
            (ints[var6])[0] = var1;
            (ints[var6])[1] = var2 + -22;
            if (gameState == 6 && !InGamePromotion.um_a_64() && var6 == 1) {
                (ints[var6])[2] = 0;
                (ints[var6])[3] = 0;
            } else {
                (ints[var6])[2] = var4;
                (ints[var6])[3] = var5;
                var2 += var5;
            }
        }

        return (int[][])ints;
    }

    private static void um_as_235() {
        if (u_aai_l == null) {
            u_aai_l = um_a_206(u_ai_D);
        }

        if (u_aai_l != null) {
            for (int var0 = 0; var0 < u_ai_D.length; var0++) {
                if (um_b_275(u_aai_l[var0])) {
                    if (var0 == 0) {
                        u_z_y = false;
                    }

                    if (var0 == 1) {
                        u_z_y = true;
                    }

                    u_z_z = true;
                    u_z_am = true;
                }

                if (um_a_204(u_aai_l[var0])) {
                    u_z_z = true;
                    boolean var1 = u_z_y;
                    k_z_g = u_z_y;
                    um_a_78(4, 5);
                    um_g_340(4);
                }
            }
        }
    }

    private static boolean km_C_10() {
        return um_a_86(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
    }

    private static void um_at_236() {
        if (menuSprites[63] != null) {
            if (u_ai_aE == null && u_ai_aE == null) {
                u_ai_aE = new int[4];
                int var0 = menuSprites[63].um_f_330(8) << 1;
                int var1 = DeviceConfig.screenWidth - var0;
                u_ai_aE[0] = var1;
                u_ai_aE[1] = 0;
                u_ai_aE[2] = var0;
                u_ai_aE[3] = var0;
            }

            if (um_b_275(u_ai_aE)) {
                u_i_eo = 7;
            } else {
                u_i_eo = 8;
            }

            if (um_a_204(u_ai_aE)) {
                u_z_e = true;
                um_g_340(33);
            }
        }
    }

    static boolean um_a_64() {
        if (!km_E_18()) {
            return false;
        }

        int var0 = menuSprites[64].um_g_339(4);
        int var1 = DeviceConfig.screenHeight - var0 - 10;
        if (selectedEventCategory == 6) {
            var1 = DeviceConfig.screenHeight - var0 - menuSprites[63].um_g_339(3);
        }

        return um_b_255(15, var1, var0, var0);
    }

    static boolean km_b_408() {
        if (!km_E_18()) {
            return false;
        } else {
            return um_a_64()
                ? false
                : um_b_255(0, (DeviceConfig.screenHeight >> 1) - (menuSprites[64].um_g_339(0) >> 1), DeviceConfig.screenWidth >> 1, menuSprites[64].um_g_339(0))
                    && !um_c_278();
        }
    }

    static boolean um_c_278() {
        if (u_z_e) {
            return false;
        }

        if (gameState == 42 && selectedEventCategory == 6 && tutorialStep != 7) {
            return false;
        }

        short var0 = 90;
        int var1 = menuSprites[12].um_f_330(6);
        int var2 = (menuSprites[12].um_g_339(6) << 1) + menuSprites[30].um_g_339(17);
        if (selectedEventCategory == 6) {
            var0 = 130;
        }

        return um_b_255(0, var0, var1 << 1, var2);
    }

    static boolean um_d_299() {
        if (!u_z_e && (playerRacer.u_i_L == 3 || selectedEventCategory == 6)) {
            if (u_ai_aF == null) {
                um_au_237();
            }

            if (um_b_275(u_ai_aF) && ++u_i_ep > 15) {
                u_i_ep = 0;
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
            return um_a_64()
                ? false
                : um_b_255(
                    DeviceConfig.screenWidth >> 1,
                    (DeviceConfig.screenHeight >> 1) - (menuSprites[64].um_g_339(2) >> 1),
                    DeviceConfig.screenWidth >> 1,
                    menuSprites[64].um_g_339(2)
                );
        }
    }

    static boolean km_f_587() {
        if (!km_E_18()) {
            return false;
        }

        int var0 = RaceEntity.k_ok_a.um_f_330(5);
        int var1 = RaceEntity.k_ok_a.um_g_339(5);
        int var2 = DeviceConfig.screenWidth - var0 >> 1;
        int var3 = DeviceConfig.screenHeight - var1;
        return um_b_255(var2, var3, var0, var1);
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

    private static void um_au_237() {
        if (u_ai_aF == null) {
            (u_ai_aF = new int[4])[0] = 683;
            u_ai_aF[1] = 363;
            u_ai_aF[2] = menuSprites[26].um_f_330(18);
            u_ai_aF[3] = menuSprites[26].um_g_339(18);
        }
    }

    static boolean um_g_338() {
        if (u_ai_aF == null) {
            um_au_237();
        }

        if (um_b_275(u_ai_aF)) {
            u_z_ai = true;
        } else {
            u_z_ai = false;
        }

        if (um_a_204(u_ai_aF)) {
            u_z_ai = false;
            return true;
        } else {
            return false;
        }
    }

    private static void um_av_238() {
        if (u_aai_n == null && u_aai_n == null) {
            u_aai_n = new int[um_h_345()][4];
            int var0 = um_h_345();

            for (int var1 = 0; var1 < var0; var1++) {
                int var2 = 45 + var1 % 3 * 131;
                int var3 = KIfc_m.u_i_g + var1 / 3 * 108;
                u_aai_n[var1][0] = var2;
                u_aai_n[var1][1] = var3;
                u_aai_n[var1][2] = 105;
                u_aai_n[var1][3] = 105;
            }
        }

        int driverPortraitSpriteId = getDriverPortraitSpriteId(u_i_bO);
        int var5 = menuSprites[driverPortraitSpriteId].um_f_330(0);
        driverPortraitSpriteId = menuSprites[driverPortraitSpriteId].um_g_339(0);
        int var6 = k_i_s;

        for (int i = 0; i < um_h_345(); i++) {
            if (um_b_275(u_aai_n[i])) {
                k_i_s = i;
                u_i_bN = u_i_bO;
                u_i_bO = k_i_s;
                u_i_bP = k_as_a[k_i_s];
                if (var6 != k_i_s) {
                    u_i_bH = 300;
                }

                u_i_bI = -1;
                u_z_am = true;
            }

            if ((um_a_204(u_aai_n[i]) || um_a_86(500, 300 - driverPortraitSpriteId, var5, driverPortraitSpriteId)) && u_i_bH == 0 && um_i_359(k_i_s)) {
                u_i_bw = u_i_bO;
                u_z_aj = true;
            }
        }
    }

    private static boolean um_m_389(int var0) {
        if (gameState == 31) {
            if (u_aai_p == null) {
                u_aai_p = new int[2][4];
                int var1 = menuSprites[7].um_f_330(0);
                u_aai_p[0][0] = var1 / 3 - (var1 >> 1);
                u_aai_p[0][1] = (DeviceConfig.screenHeight >> 1) - var1 / 2;
                u_aai_p[0][2] = var1 << 1;
                u_aai_p[0][3] = var1;
                u_aai_p[1][0] = DeviceConfig.screenWidth - var1 / 3 - var1 - (var1 >> 1);
                u_aai_p[1][1] = (DeviceConfig.screenHeight >> 1) - var1 / 2;
                u_aai_p[1][2] = var1 << 1;
                u_aai_p[1][3] = var1;
            }

            u_aai_o = u_aai_p;
        } else if (gameState != 18 && gameState != 16) {
            if (u_aai_q == null) {
                u_aai_q = new int[4][4];
                int var2 = menuSprites[7].um_f_330(0);
                u_aai_q[0][0] = KIfc_m.k_i_d - var2;
                u_aai_q[0][1] = KIfc_m.k_i_f - (var2 << 1);
                u_aai_q[0][2] = var2 << 2;
                u_aai_q[0][3] = var2 << 2;
                u_aai_q[2][0] = KIfc_m.k_i_d - (var2 << 1);
                u_aai_q[2][1] = KIfc_m.k_i_f + 245 - (var2 << 1);
                u_aai_q[2][2] = var2 << 2;
                u_aai_q[2][3] = var2 << 2;
                u_aai_q[1][0] = KIfc_m.k_i_e - var2 * 3;
                u_aai_q[1][1] = KIfc_m.k_i_f - (var2 << 1);
                u_aai_q[1][2] = var2 << 2;
                u_aai_q[1][3] = var2 << 2;
                u_aai_q[3][0] = KIfc_m.k_i_e - var2 * 3;
                u_aai_q[3][1] = KIfc_m.k_i_f + 245 - (var2 << 1);
                u_aai_q[3][2] = var2 << 2;
                u_aai_q[3][3] = var2 * 3;
            }

            u_aai_o = u_aai_q;
        } else {
            if (u_aai_r == null) {
                u_aai_r = new int[2][4];
                int var3 = menuSprites[7].um_f_330(0);
                u_aai_r[0][0] = KIfc_m.k_i_d - (var3 >> 1);
                u_aai_r[0][1] = KIfc_m.k_i_f + 80 - (var3 << 1);
                u_aai_r[0][2] = var3 << 1;
                u_aai_r[0][3] = var3 << 2;
                u_aai_r[1][0] = KIfc_m.k_i_e - var3 - (var3 >> 1);
                u_aai_r[1][1] = KIfc_m.k_i_f + 80 - (var3 << 1);
                u_aai_r[1][2] = var3 << 1;
                u_aai_r[1][3] = var3 << 2;
            }

            u_aai_o = u_aai_r;
        }

        if (u_ai_aG == null && u_ai_aG == null) {
            (u_ai_aG = new int[4])[0] = DeviceConfig.screenWidth - 140 >> 1;
            u_ai_aG[1] = 115;
            u_ai_aG[2] = 140;
            u_ai_aG[3] = 140;
        }

        for (int var4 = 0; var4 < u_aai_o.length; var4++) {
            if (um_b_275(u_aai_o[var4])) {
                int[] ints;
                if ((ints = u_aai_o[var4]).length >= 4) {
                    for (int var6 = 0; var6 < 4; var6++) {
                        u_ai_aD[var6] = ints[var6];
                    }
                }

                if (u_aai_o.length == 4) {
                    u_i_eq = var4;
                    k_i_s = var4 >> 1;
                }

                if (u_aai_o.length == 2) {
                    u_i_eq = var4;
                }
            }

            if (um_a_204(u_aai_o[var4]) && var0 > 1) {
                switch (var4) {
                    case 0:
                        if (gameState != 31 && gameState != 18) {
                            k_as_a[k_i_s] = (short)((k_as_a[k_i_s] - 1 + var0) % var0);
                            u_i_bA = DeviceConfig.screenWidth;
                        } else {
                            u_z_ag = true;
                            k_i_s = (k_i_s - 1 + k_i_t) % k_i_t;
                        }
                        break;
                    case 1:
                        if (gameState != 31 && gameState != 18) {
                            k_as_a[k_i_s] = (short)((k_as_a[k_i_s] + 1) % var0);
                            u_i_bA = DeviceConfig.screenWidth;
                        } else {
                            u_z_ag = true;
                            k_i_s = (k_i_s + 1) % k_i_t;
                        }
                        break;
                    case 2:
                        k_as_a[k_i_s] = (short)((k_as_a[k_i_s] - 1 + var0) % var0);
                        break;
                    case 3:
                        k_as_a[k_i_s] = (short)((k_as_a[k_i_s] + 1) % var0);
                        break;
                    case 4:
                        k_as_a[k_i_s] = (short)((k_as_a[k_i_s] - 1 + var0) % var0);
                        break;
                    case 5:
                        k_as_a[k_i_s] = (short)((k_as_a[k_i_s] + 1) % var0);
                }
            }
        }

        if (gameState == 31) {
            return false;
        }

        if (um_n_392()) {
            return true;
        }

        int var7 = 0;
        switch (gameState) {
            case 12:
            case 16:
                var7 = 1;
            default:
                if (((var7) != 0)) {
                    int var8 = u_aai_o[0][0] + u_aai_o[0][2];
                    int var9 = u_aai_o[1][0];
                    int screenHeight2 = DeviceConfig.screenHeight;
                    var0 = var9;
                    boolean var11 = false;
                    var7 = var8;
                    if (um_a_86(var8, 0, var0 - var7, screenHeight2)) {
                        if (!um_q_406()) {
                            return true;
                        }

                        return false;
                    }
                }

                return false;
        }
    }

    private static void km_bW_484() {
        u_aai_s = new int[2][4];
        int var0 = menuSprites[63].um_f_330(4);
        int var1 = menuSprites[63].um_g_339(4) - 4;
        if (k_i_r >= 0 && getSoftKeyLabel(k_i_r) != null) {
            u_aai_s[0][0] = -8;
            u_aai_s[0][1] = DeviceConfig.screenHeight - var1;
            u_aai_s[0][2] = var0;
            u_aai_s[0][3] = var1;
        }

        if (km_j_635() && getSoftKeyLabel(3) != null) {
            u_aai_s[0][0] = -8;
            u_aai_s[0][1] = DeviceConfig.screenHeight - var1;
            u_aai_s[0][2] = var0;
            u_aai_s[0][3] = var1;
        }

        if (k_i_q >= 0 && getSoftKeyLabel(k_i_q) != null) {
            u_aai_s[1][0] = DeviceConfig.screenWidth - var0 + 4;
            u_aai_s[1][1] = DeviceConfig.screenHeight - var1;
            u_aai_s[1][2] = var0;
            u_aai_s[1][3] = var1;
        }
    }

    private static boolean um_n_392() {
        if (!km_I_34()) {
            return false;
        }

        km_bW_484();
        if (um_b_275(u_aai_s[0])) {
            u_i_er = 4;
        } else {
            u_i_er = 5;
        }

        return um_a_204(u_aai_s[0]);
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

    private static boolean um_q_406() {
        if (!km_G_26()) {
            return false;
        }

        km_bW_484();
        if (um_b_275(u_aai_s[1])) {
            u_i_es = 4;
        } else {
            u_i_es = 5;
        }

        return um_a_204(u_aai_s[1]);
    }

    private static boolean isGroundHillFalling(int var0) {
        return (var0 & 128) != 0;
    }

    RacingGame(Object obj, Object obj2) {
        super(obj, obj2);
        gameState = 1;
        previousGameState = -1;
        u_i_ba = -1;
        u_z_m = false;
        u_z_n = true;
        u_i_bb = 0;
        u_i_bc = 0;
        u_ai_t = new int[32];
        stateStackDepth = 0;
        um_g_340(1);
    }

    final void um_f_328() {
        try {
            u_graphics_c = GameEngine.graphics;
            GameEngine.graphics = u_graphics_b;
            if (u_z_n) {
                if (gameState != 42) {
                    GameEngine.um_h_346();
                }

                u_z_n = false;
                u_i_bb = 0;
                u_i_bc = 0;
                um_f_331(0);
            }

            um_f_331(1);
            int screenHeight2 = DeviceConfig.screenHeight;
            int screenWidth2 = DeviceConfig.screenWidth;
            GameEngine.um_b_271(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
            um_f_331(2);
            if (u_z_m) {
                um_f_331(3);
                u_z_m = false;
                u_z_n = true;
                previousGameState = gameState;
                gameState = u_i_ba;
                u_i_ba = -1;
            }

            Graphics graphics = GameEngine.graphics;
            if (k_i_r >= 0) {
                String text;
                if (km_I_34() && (text = getSoftKeyLabel(k_i_r)) != null) {
                    um_n_392();
                    AnimatedSprite sprite = menuSprites[63];
                    int var5 = u_aai_s[0][0];
                    int var6 = u_aai_s[0][1];
                    int var7 = var5;
                    int var8 = u_i_er;
                    Graphics g = graphics;
                    sprite.um_a_163(g, var8, var7, var6, 0, 0, 0);
                    u_aol_c[2].um_a_72(1);
                    sprite = u_aol_c[2];
                    var5 = u_aai_s[0][0] + u_aai_s[0][2] >> 1;
                    var7 = DeviceConfig.screenHeight - u_aai_s[0][3] / 2;
                    var8 = var5;
                    String text2 = text;
                    Graphics g2 = graphics;
                    sprite.um_a_166(g2, text2, var8, var7, 3, true);
                }

                if (k_i_r == 4 && !isRaceFinished) {
                    AnimatedSprite sprite2 = menuSprites[63];
                    int var13 = u_i_eo;
                    int var14 = u_ai_aE[0] + menuSprites[63].um_f_330(8);
                    int var15 = u_ai_aE[1];
                    int var16 = var14;
                    int var17 = var13;
                    Graphics g3 = graphics;
                    sprite2.um_a_163(g3, var17, var16, var15, 0, 0, 0);
                }
            }

            String text3;
            if (k_i_q >= 0 && km_G_26() && (text3 = getSoftKeyLabel(k_i_q)) != null) {
                um_q_406();
                AnimatedSprite sprite3 = menuSprites[63];
                int var21 = u_aai_s[1][0];
                int var22 = u_aai_s[1][1];
                int var23 = var21;
                int var24 = u_i_es;
                Graphics g4 = graphics;
                sprite3.um_a_163(g4, var24, var23, var22, 0, 0, 0);
                u_aol_c[2].um_a_72(1);
                sprite3 = u_aol_c[2];
                var21 = DeviceConfig.screenWidth - (DeviceConfig.screenWidth - u_aai_s[1][0] >> 1);
                var23 = DeviceConfig.screenHeight - u_aai_s[1][3] / 2;
                var24 = var21;
                String text4 = text3;
                Graphics g5 = graphics;
                sprite3.um_a_166(g5, text4, var24, var23, 3, true);
            }

            if (km_j_635()) {
                Graphics g6 = graphics;
                String text5;
                if ((text5 = getSoftKeyLabel(3)) != null) {
                    um_n_392();
                    AnimatedSprite sprite4 = menuSprites[63];
                    int var31 = u_aai_s[0][0];
                    int var32 = u_aai_s[0][1];
                    int var33 = var31;
                    int var34 = u_i_er;
                    Graphics g7 = g6;
                    sprite4.um_a_163(g7, var34, var33, var32, 0, 0, 0);
                    u_aol_c[2].um_a_72(1);
                    sprite4 = u_aol_c[2];
                    var31 = u_aai_s[0][0] + u_aai_s[0][2] >> 1;
                    var34 = DeviceConfig.screenHeight - u_aai_s[0][3] / 2;
                    int var36 = var31;
                    String text6 = text5;
                    Graphics g8 = g6;
                    sprite4.um_a_166(g8, text6, var36, var34, 3, true);
                }
            }

            u_i_bb++;
            u_i_bc = u_i_bc + GameEngine.k_i_fe;
            if (u_z_N) {
                SoundManager.um_b_241();
            } else if (u_oac_a != null) {
                u_oac_a.updateWithoutThread();
            }

            u_i_ek = u_i_em;
            u_i_el = u_i_en;
            if (u_z_ad) {
                u_i_em = -1;
                u_i_en = -1;
                u_z_ad = false;
            }

            u_i_eg = u_i_ei;
            u_i_eh = u_i_ej;
            u_i_ei = -1;
            u_i_ej = -1;
            UCls_t.um_a_168(u_graphics_c, UCls_t.u_image_a);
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
