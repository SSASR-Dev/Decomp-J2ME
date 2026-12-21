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
    private static Graphics u_graphics_b = UCls_s.u_graphics_a;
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
    private static int u_i_bB = DeviceConfig.screenHeight - 30;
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
    private static int u_i_bC = -1;
    private static int u_i_bD = 3;
    private static int u_i_bE = 3 + 2;
    private static int u_i_bF = -1;
    private static boolean u_z_B;
    private static int u_i_bG;
    private static int u_i_bH;
    private static int u_i_bI;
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
    private static int u_i_bJ;
    private static int u_i_bK;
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
    private static int u_i_bL;
    private static boolean u_z_H = false;
    private static int u_i_bM;
    private static int[][] u_aai_f = new int[][]{{71, 72, 73, 74}};
    private static int[][] u_aai_g = new int[][]{{0, 1, 2}, {1, 2, 3}, {2, 3, 4}, {3, 4, 5}};
    private static int u_i_bN = 0;
    private static int u_i_bO = 0;
    private static int u_i_bP;
    private static int u_i_bQ;
    private static int u_i_bR;
    private static int[] u_ai_S = new int[]{12, 148, 16};
    private static int[] u_ai_T = new int[]{59, 60};
    private static int u_i_bS;
    private static int u_i_bT;
    private static String u_str_i;
    private static int[] u_ai_U = new int[]{1, 5, 2, 3, 6, 8};
    private static int[] u_ai_V = new int[]{-1, 9, 34, 35, 8, 7};
    private static int[] u_ai_W = new int[]{1, 2, 3, 6, 8};
    private static int[] u_ai_X = new int[]{-1, 34, 35, 8, 7};
    private static int u_i_bU = 0;
    private static int u_i_bV;
    private static int[] u_ai_Y = new int[]{59, 60};
    private static int[] u_ai_Z = new int[]{92, 66, 22};
    private static int[] u_ai_aa = new int[]{66, 22};
    private static int u_i_bW;
    private static boolean u_z_I;
    private static String u_str_j;
    private static String u_str_k;
    private static int u_i_bX;
    private static boolean u_z_J = false;
    private static int u_i_bY = milliToFixed(1000);
    private static int u_i_bZ;
    private static int u_i_ca;
    private static int u_i_cb;
    private static int[] u_ai_ab = new int[6];
    private static int u_i_cc;
    private static int u_i_cd;
    private static int u_i_ce;
    private static int u_i_cf;
    private static int u_i_cg;
    private static boolean u_z_K = false;
    private static int[] u_ai_ac = new int[6];
    private static int[] u_ai_ad = new int[6];
    private static boolean u_z_L;
    static int[] dynamicRoadObjects;
    private static boolean u_z_M;
    private static int u_i_ch = 120 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int[][] u_aai_h;
    private static int[][] u_aai_i;
    private static int u_i_ci;
    static int[] u_ai_d;
    static boolean u_z_a;
    private static int[][] u_aai_j;
    private static int[][][] u_aaai_c;
    private static int[] u_ai_ae = new int[]{35, 36, 37};
    private static SimpleAudioPlayer u_oz_a;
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
    private static int u_i_cj;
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
    private static int u_i_cv = 0 + screenHeight / 2;
    private static int u_i_cw;
    private static int u_i_cx;
    private static int u_i_cy;
    private static int u_i_cz;
    private static int u_i_cA;
    private static int[] u_ai_ag;
    private static int u_i_cB = milliToFixed(8000);
    private static SoundManager u_ov_a;
    private static boolean u_z_P;
    private static boolean u_z_Q;
    private static int u_i_cC;
    static int u_i_D = 0;
    private static int u_i_cD;
    private static int u_i_cE;
    private static int[] u_ai_ah;
    private static int u_i_cF;
    private static int u_i_cG;
    private static int u_i_cH;
    private static int[] u_ai_ai;
    private static int u_i_cI;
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
    static AlphaSpriteAnimator[] u_aon_a;
    static int u_i_S;
    static int u_i_T;
    private static int u_i_dN;
    private static int u_i_dO;
    static int u_i_U;
    static int u_i_V;
    private static int[][] u_aai_k;
    private static Image[] u_aimage_a;
    private static Image u_image_a;
    private static int[] u_ai_ax = new int[]{6, 6, 8, 3, 8, 2, 8, 1, 6, 6, 3, 9, 6, 4, 7, 3, 6, 4};
    private static int u_i_dP;
    private static int u_i_dQ;
    private static boolean u_z_aa;
    static final int u_i_W;
    static final int u_i_X = (u_i_W = milliToFixed(400)) >> 1;
    static int u_i_Y;
    static int resultLateral;
    static int resultProgress;
    static int resultSegment;
    static int convertedLateral;
    static int convertedProgress;
    private static int u_i_dR = 127 << DeviceConfig.fixedPointShift;
    private static int u_i_dS = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    private static int u_i_dT = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    private static int u_i_dU = 67 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int u_i_dV = u_i_dT / 2;
    private static int[][][] u_aaai_e;
    private static int u_i_dW;
    public static int u_i_ae;
    public static int u_i_af;
    private static final int u_i_dX = DeviceConfig.screenWidth;
    private static final int u_i_dY = DeviceConfig.screenHeight;
    private static boolean[] u_az_a = new boolean[4];
    private static int u_i_dZ = 3;
    private static int u_i_ea;
    private static int u_i_eb;
    private static boolean u_z_ab;
    private static int u_i_ec;
    static int u_i_ag = DeviceConfig.screenHeight;
    static int u_i_ah = DeviceConfig.screenWidth;
    private static int u_i_ed = -1;
    private static int u_i_ee = -1;
    private static int u_i_ef = -1;
    private static int u_i_eg = -1;
    private static int u_i_eh = -1;
    private static int u_i_ei = -1;
    private static int u_i_ej = -1;
    private static int u_i_ek = -1;
    private static int u_i_el = -1;
    private static int u_i_em = -1;
    private static boolean u_z_ac = false;
    private static int[] u_ai_ay = new int[4];
    private static boolean u_z_ad = false;
    private static boolean u_z_ae = false;
    private static boolean u_z_af = false;
    private static boolean u_z_ag = false;
    private static int[][] u_aai_l;
    private static int[] u_ai_az;
    private static int u_i_en = 8;
    private static int u_i_eo = 0;
    private static int[][] u_aai_m;
    private static int[] u_ai_aA = null;
    private static boolean u_z_ah = false;
    private static int[][] u_aai_n;
    private static boolean u_z_ai = false;
    private static int[][] u_aai_o;
    private static int u_i_ep = -1;
    private static int[][] u_aai_p;
    private static int[][] u_aai_q;
    private static int[][] u_aai_r;
    private static int[] u_ai_aB;
    private static int[][] u_aai_s;
    private static int u_i_eq = 5;
    private static int u_i_er = 5;
    private static int u_i_es = DeviceConfig.screenWidth / 10;
    private static int u_i_et = 0;
    private static boolean u_z_aj = false;
    private static boolean u_z_ak = false;
    static boolean u_z_e;
    private static String u_str_l;
    private static Image[] u_aimage_b;
    private static AnimatedSprite[] u_aoj_c;
    static AnimatedSprite[] menuSprites;
    static AnimatedSprite[] u_aoj_b;
    private static boolean u_z_al;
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
    private static int[] u_ai_aI;
    private static int[] u_ai_aJ;
    private static int[] u_ai_aK;
    private static int[] u_ai_aL;
    private static short[] u_as_n;
    private static RaceEntity[][] u_aaoq_a;
    private static int u_i_eH;
    private static int[] u_ai_aM;
    private static int[] u_ai_aN;
    private static int[] u_ai_aO;
    private static int[] u_ai_aP;
    private static int[] u_ai_aQ;
    private static int[] u_ai_aR;
    private static int u_i_eI;
    private static int[] u_ai_aS;
    private static short[][][] u_aaas_b;
    private static short[][] u_aas_f;
    private static int u_i_eJ;
    private static int[] u_ai_aT;
    private static int[][] u_aai_G;
    private static byte[] u_ab_o;
    private static int u_i_eK;
    private static int[] u_ai_aU;
    private static int[] u_ai_aV;
    private static int[] u_ai_aW;
    static byte[] u_ab_b;
    static int u_i_ay;
    private static int u_i_eL;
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
    private static int u_i_eX;
    private static int u_i_eY;
    private static int u_i_eZ;
    private static int u_i_fa;
    private static int[] u_ai_aX;
    private static int u_i_fb;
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
    private static boolean[] u_az_b;
    private static int[] u_ai_aZ;
    private static boolean[] u_az_c;
    private static boolean[] u_az_d;
    static int[] u_ai_r;
    static AnimatedSprite u_oj_a;
    static int[] u_ai_s;
    static int u_i_aD;
    private static int u_i_ff;
    private static int u_i_fg;
    private static long u_j_d;
    static int u_i_aE;
    static int driftCameraYaw;
    private static int u_i_fh;
    static int u_i_aG;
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
    private static int u_i_fs;
    private static int u_i_ft;
    private static int u_i_fu;
    private static int u_i_fv;
    static boolean isRaceFinished;
    private static boolean u_z_an;
    private static int[] u_ai_ba;
    private static int[] u_ai_bb;
    private static int u_i_fw;
    private static boolean u_z_ao;
    private static int u_i_fx;
    private static int u_i_fy;
    private static boolean u_z_ap;
    private static int u_i_fz;
    private static int u_i_fA;
    private static int u_i_fB;
    private static int u_i_fC;
    private static int u_i_fD;
    static int weatherIntensity;
    private static int u_i_fE;
    private static short[] u_as_p;
    private static int u_i_fF;
    private static boolean u_z_aq = false;
    private static boolean u_z_ar = true;
    private static byte[] u_ab_s;
    private static int u_i_fG;
    private static int u_i_fH;
    private static int[] u_ai_bc = null;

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

    private static void um_e_318(int var0) {
        u_i_ba = var0;
        u_z_m = true;
    }

    private static void um_f_328(int var0) throws Exception {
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
                        um_S_49();
                        saveGameData();
                        boolean var3 = false;
                    } else if (bytes[0] != SaveRecordLayout.RECORD_SIZE) {
                        um_S_49();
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
                        u_z_ar = bytes[17] > 0;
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
                    u_az_b = new boolean[64];
                    u_ai_aZ = new int[64];
                    u_az_d = new boolean[368];
                    u_az_c = new boolean[28];
                    GameEngine.um_a_154("/1", 0, 1);
                    String text = "UTF-8";
                    GameEngine.u_str_a = "UTF-8";
                    u_aimage_b = new Image[20];
                    u_aoj_c = new AnimatedSprite[6];
                    menuSprites = new AnimatedSprite[64];
                    u_aoj_b = new AnimatedSprite[92];
                    initSoundSystem();
                    boolean var9 = false;
                    k_z_g = false;
                    boolean var10 = false;
                    k_z_M = false;
                    k_z_N = false;
                    k_z_M = false;
                    k_z_N = false;
                    u_z_e = false;
                    u_z_al = false;
                    u_i_fm = 0;
                    u_i_fn = 0;
                    u_i_fo = 0;
                    u_i_fp = 0;
                    u_i_fq = DeviceConfig.screenWidth;
                    u_i_fr = DeviceConfig.screenHeight;
                    u_i_ft = 0;
                    u_i_fu = 0;
                    u_i_fs = 0 + u_i_fr;
                    u_aai_i = new int[10][2];
                    u_i_ci = 0;
                    UCls_c.um_a_190(false);
                    UCls_c.um_a_63();
                    KCls_v.km_a_260(true);
                    KCls_v.km_b_407();
                    k_as_b = new short[48];
                }

                if (var1 == 1) {
                    u_str_l = "/EN";
                    um_g_337(2);
                }
                break;
            case 2:
                int var11 = var0;
                if (var0 == 0) {
                    GameEngine.um_a_148("/9");
                    menuSprites[0] = loadSpriteImpl(0, 1, 255, true, true);
                    GameEngine.closePackStream();
                    readSoundQuestionProperty();
                    u_z_al = true;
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
                            um_g_337(4);
                        } else {
                            um_g_337(3);
                        }
                    }

                    if (!u_z_al && !u_z_x) {
                        if (menuSprites[2] == null || menuSprites[3] == null || menuSprites[5] == null) {
                            GameEngine.um_a_148("/9");
                            menuSprites[2] = loadSpriteImpl(2, 1, 255, false, false);
                            menuSprites[3] = loadSpriteImpl(3, 1, 255, true, true);
                            menuSprites[62] = loadSpriteImpl(62, 1, 255, true, true);
                            menuSprites[5] = loadSpriteImpl(5, 1, 255, true, true);
                            menuSprites[6] = loadSpriteImpl(6, 1, 255, true, true);
                            GameEngine.closePackStream();
                        }

                        u_ai_r = AnimatedSprite.sharedDecodeBuffer;
                        GameEngine.um_a_151(u_str_l, 0);
                        (k_astr_a = new String[4])[0] = GameEngine.um_b_243(1);
                        k_astr_a[1] = GameEngine.um_b_243(0);
                        k_astr_a[2] = GameEngine.um_b_243(2);
                        k_astr_a[3] = GameEngine.um_b_243(5);
                        if (u_aoj_c[0] == null) {
                            GameEngine.um_a_148("/4");
                            u_aoj_c[0] = loadSpriteImpl(0, 15, 255, true, true);
                            u_aoj_c[2] = loadSpriteImpl(2, 15, 255, true, true);
                            short[] shorts = (short[])GameEngine.um_a_68(3);
                            u_aoj_c[0].um_a_218(shorts);
                            shorts = (short[])GameEngine.um_a_68(5);
                            u_aoj_c[2].um_a_218(shorts);
                            GameEngine.closePackStream();
                        }

                        u_z_x = true;
                    }
                }

                if (var11 == 2 && (u_z_al || GameEngine.hasJustResumed || u_i_bc > 3500)) {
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
                        int var20 = (DeviceConfig.screenWidth >> 1) - (menuSprites[0].um_f_327(var17) >> 1);
                        int var21 = (DeviceConfig.screenHeight >> 1) - (menuSprites[0].um_g_336(var17) >> 1);
                        int var22 = var20;
                        byte var23 = var17;
                        Graphics g = graphics;
                        sprite.um_a_167(g, var23, var22, var21, 0, 0, 0);
                    } else if (u_i_bc < 10000) {
                        GameEngine.graphics.setColor(0);
                        int screenHeight3 = DeviceConfig.screenHeight;
                        int screenWidth3 = DeviceConfig.screenWidth;
                        GameEngine.um_c_295(GameEngine.graphics, 0, 0, screenWidth3, screenHeight3);
                        u_aoj_c[2].um_a_72(1);
                        short[] shorts2 = u_aoj_c[2].um_a_153(GameEngine.um_b_243(9), screenWidth - 20);
                        AnimatedSprite sprite2;
                        (sprite2 = u_aoj_c[2]).u_i_c = 25;
                        AnimatedSprite sprite3 = u_aoj_c[2];
                        Graphics graphics2 = GameEngine.graphics;
                        String text2 = GameEngine.um_b_243(9);
                        int var32 = u_i_cv;
                        int screenCenterX2 = screenCenterX;
                        short[] shorts3 = shorts2;
                        String text3 = text2;
                        Graphics g2 = graphics2;
                        sprite3.um_a_171(g2, text3, shorts3, screenCenterX2, var32, 0, -1, 3, -1);
                    } else {
                        GameEngine.graphics.setColor(0);
                        int screenHeight4 = DeviceConfig.screenHeight;
                        int screenWidth4 = DeviceConfig.screenWidth;
                        GameEngine.um_c_295(GameEngine.graphics, 0, 0, screenWidth4, screenHeight4);
                        u_aoj_c[2].um_a_72(1);
                        short[] shorts4 = u_aoj_c[2].um_a_153(GameEngine.um_b_243(10), screenWidth - 20);
                        AnimatedSprite sprite4;
                        (sprite4 = u_aoj_c[2]).u_i_c = 25;
                        AnimatedSprite sprite5 = u_aoj_c[2];
                        Graphics graphics3 = GameEngine.graphics;
                        String text4 = GameEngine.um_b_243(10);
                        int var44 = u_i_cv;
                        int screenCenterX3 = screenCenterX;
                        short[] shorts5 = shorts4;
                        String text5 = text4;
                        Graphics g3 = graphics3;
                        sprite5.um_a_171(g3, text5, shorts5, screenCenterX3, var44, 0, -1, 3, -1);
                    }

                    u_z_al = false;
                }

                if (var11 == 3) {
                    unloadMenuSprite(0);
                }
                break;
            case 3:
                int var49 = var0;
                if (var0 == 0) {
                    u_aoj_c[2].um_d_298();
                    GameEngine.um_a_151(u_str_l, 2);
                    byte var50 = 9;
                    um_g_340(9, -1);
                    um_a_128(2, u_ai_D);
                    um_c_285(1, -1);
                    GameEngine.um_a_148("/9");
                    if (menuSprites[4] == null) {
                        um_a_122(4, true);
                        um_b_248(4, 0);
                    }

                    GameEngine.closePackStream();
                    u_z_y = false;
                    u_z_al = true;
                    u_z_z = false;
                }

                if (var49 == 1) {
                    um_an_234();
                    int justReleasedKey = GameEngine.getJustReleasedKey();
                    if (GameEngine.hasJustResumed) {
                        u_z_y = false;
                    }

                    if (justReleasedKey == 1 || justReleasedKey == 2) {
                        u_z_y = !u_z_y;
                        u_z_al = true;
                    }

                    if (justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11 || um_r_409()) {
                        boolean var52 = u_z_y;
                        k_z_g = u_z_y;
                        km_a_148(0, 25, false, 0);
                        um_a_78(4, 5);
                        um_g_337(4);
                    }
                }

                boolean var53;
                if (var49 == 2 && (var53 = u_z_al | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite6 = menuSprites[4];
                    Graphics graphics4 = GameEngine.graphics;
                    sprite6.um_a_167(graphics4, 0, 0, 0, 0, 0, 0);
                    sprite6 = menuSprites[4];
                    Graphics graphics5 = GameEngine.graphics;
                    sprite6.um_a_167(graphics5, 1, 0, 0, 0, 0, 0);
                    km_d_557(u_z_y ? 1 : 0, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_al = false;
                }
                break;
            case 4:
                int var57 = var0;
                if (var0 == 0) {
                    showOnDisplay();
                    u_aoj_c[2].um_d_298();
                    um_c_285(-1, -1);
                    if ((k_i_o & 8) != 0) {
                        GameEngine.um_j_360();
                        GameEngine.um_a_151(u_str_l, 2);
                        GameEngine.closePackStream();
                        if (u_z_G) {
                            um_b_261(u_aai_g[k_as_b[16]][u_i_bL], true);
                        } else if (u_i_bW > 0) {
                            um_b_261(u_i_bW, false);
                        }
                    }

                    GameEngine.um_a_148("/9");
                    if (menuSprites[23] == null) {
                        um_a_122(23, true);
                    }

                    menuSprites[7] = null;
                    um_a_122(7, true);
                    AnimatedSprite sprite7;
                    (sprite7 = menuSprites[7]).um_a_81(0, 0, -1);
                    um_b_248(7, 1);
                    menuSprites[4] = null;
                    um_a_122(4, true);
                    if ((k_i_o & 2) != 0 || (k_i_o & 8) != 0) {
                        unloadMenuSprite(9);
                        um_a_122(9, false);
                        int[] ints = AnimatedSprite.um_a_129(4, (int[])menuSprites[9].um_a_68(0));
                        menuSprites[9].um_a_128(1, ints);
                        menuSprites[9].paletteCount++;
                    }

                    GameEngine.closePackStream();
                    u_ai_r = AnimatedSprite.sharedDecodeBuffer;
                    if (u_aoj_c[0] == null) {
                        GameEngine.um_a_148("/4");
                        u_aoj_c[0] = loadSpriteImpl(0, 15, 255, true, true);
                        short[] shorts6 = (short[])GameEngine.um_a_68(3);
                        u_aoj_c[0].um_a_218(shorts6);
                        GameEngine.closePackStream();
                    }

                    GameEngine.um_j_360();
                    GameEngine.um_a_151(u_str_l, 1);
                    u_str_d = GameEngine.um_b_243(0);
                    u_str_e = GameEngine.um_b_243(1);
                    GameEngine.closePackStream();
                    int var61 = k_i_o;
                    k_z_f = false;
                    k_i_n = 0;
                    k_i_j = 0;
                    k_i_k = 0;
                    k_i_i = var61;
                    k_i_l = getLoadStepCount(var61);
                    int var62 = k_i_i;
                    k_i_m = (k_i_i & 2) != 0 ? 232 : ((var62 & 4) != 0 ? 146 : ((var62 & 8) != 0 ? 232 : 0));
                    um_u_420();
                    u_z_al = true;
                }

                if (var57 == 3) {
                    unloadMenuSprite(23);
                    k_i_o = 0;
                    u_str_d = null;
                    u_str_e = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }
                }

                if (var57 == 1) {
                    if ((k_i_i & 2) != 0) {
                        um_b_273(false);
                    } else if ((k_i_i & 8) != 0) {
                        um_b_273(true);
                    } else if ((k_i_i & 4) != 0) {
                        um_L_34();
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
                            u_z_al = true;
                            break;
                        }

                        um_g_338(milliToFixed(GameEngine.k_i_fe));
                        u_z_al = true;
                        int var63;
                        if ((var63 = GameEngine.getJustReleasedKey()) == 5 || var63 == 11 || km_C_10()) {
                            pushOrRewindToState(k_i_p);
                            if (k_i_p == 40 || k_i_p == 41) {
                                menuSprites[4].um_c_277();
                                unloadMenuSprite(4);
                                menuSprites[7].um_c_277();
                                unloadMenuSprite(7);
                                menuSprites[9].um_c_277();
                                unloadMenuSprite(9);
                                if (u_i_eM >= 0) {
                                    menuSprites[u_i_eM].um_a_72(0);
                                    menuSprites[u_i_eM].um_a_85(0, 0, -1, -1);
                                    menuSprites[u_i_eM].um_b_240();
                                    u_i_eR = menuSprites[u_i_eM].um_f_327(0);
                                    menuSprites[u_i_eM].um_g_336(0);
                                } else {
                                    u_i_eR = DeviceConfig.screenWidth << 1;
                                }

                                menuSprites[playerSpriteId].um_a_85(0, 0, -1, -1);
                                menuSprites[playerSpriteId].um_b_240();
                            }
                        }
                    }
                }

                if (var57 == 2) {
                    int var64 = ((menuSprites[4] == null && menuSprites[7] == null) ? 1 : 0);
                    int var65 = ((u_z_al | GameEngine.hasJustResumed && (var64 == 0)) ? 1 : 0);
                    int screenHeight5 = DeviceConfig.screenHeight;
                    var64 = DeviceConfig.screenWidth;
                    GameEngine.um_b_270(GameEngine.graphics, 0, 0, var64, screenHeight5);
                    if (((var65) != 0)) {
                        AnimatedSprite sprite8 = menuSprites[4];
                        Graphics graphics6 = GameEngine.graphics;
                        sprite8.um_a_167(graphics6, 0, 0, 0, 0, 0, 0);
                        sprite8 = menuSprites[4];
                        Graphics graphics7 = GameEngine.graphics;
                        sprite8.um_a_167(graphics7, 1, 0, 0, 0, 0, 0);
                        if (k_z_f) {
                            if (um_i_353() && previousGameState != 3) {
                                u_aoj_c[2].um_a_72(0);
                                sprite8 = u_aoj_c[2];
                                String text6 = u_str_e;
                                Graphics graphics8 = GameEngine.graphics;
                                sprite8.um_a_170(graphics8, text6, 5, 224, 36, true);
                            }
                        } else {
                            u_aoj_c[0].um_a_72(0);
                            sprite8 = u_aoj_c[0];
                            String text7 = u_str_d;
                            Graphics graphics9 = GameEngine.graphics;
                            sprite8.um_a_170(graphics9, text7, 5, 224, 36, true);
                        }

                        u_z_al = false;
                    }

                    screenHeight5 = k_i_m == 0 ? 100 : k_i_m;
                    if (((k_i_o & 2) != 0 || (k_i_o & 8) != 0) && (var65 != 0)) {
                        byte var74 = 0;
                        int var75 = raceThumbnailFrame[var74];
                        AnimatedSprite sprite9 = menuSprites[7];
                        int screenCenterX4 = screenCenterX;
                        Graphics graphics10 = GameEngine.graphics;
                        sprite9.um_a_167(graphics10, 0, screenCenterX4, 0, 0, 0, 0);
                        if (u_z_G) {
                            if (u_i_bL == 2) {
                                menuSprites[9].um_a_72(0);
                                var75 = 16711680;
                                GameEngine.graphics.setColor(var75);
                                sprite9 = menuSprites[9];
                                var65 = u_aai_g[k_as_b[16]][0];
                                Graphics graphics11 = GameEngine.graphics;
                                sprite9.um_a_167(graphics11, var65, 15, 65, 0, 0, 0);
                                if (u_i_bL > 0) {
                                    GameEngine.um_d_309(15, 65, 95, 47);
                                }

                                sprite9 = menuSprites[9];
                                var65 = u_aai_g[k_as_b[16]][1];
                                Graphics graphics12 = GameEngine.graphics;
                                sprite9.um_a_167(graphics12, var65, 65, 70, 0, 0, 0);
                                if (u_i_bL > 1) {
                                    GameEngine.um_d_309(65, 70, 95, 47);
                                }

                                sprite9 = menuSprites[9];
                                int var81 = u_aai_g[k_as_b[16]][u_i_bL];
                                int var82 = 15 + u_i_bL * 50;
                                var65 = 65 + u_i_bL * 5;
                                var64 = var82;
                                var57 = var81;
                                graphics10 = GameEngine.graphics;
                                sprite9.um_a_167(graphics10, var57, var64, var65, 0, 0, 0);
                            } else {
                                menuSprites[9].um_a_72(u_i_bL == 2 ? 0 : 1);
                                sprite9 = menuSprites[9];
                                var65 = u_aai_g[k_as_b[16]][2];
                                Graphics graphics13 = GameEngine.graphics;
                                sprite9.um_a_167(graphics13, var65, 115, 75, 0, 0, 0);
                                menuSprites[9].um_a_72(u_i_bL > 1 ? 0 : 1);
                                sprite9 = menuSprites[9];
                                int var84 = u_aai_g[k_as_b[16]][1];
                                Graphics graphics14 = GameEngine.graphics;
                                sprite9.um_a_167(graphics14, var84, 65, 70, 0, 0, 0);
                                int var86 = 16711680;
                                GameEngine.graphics.setColor(var86);
                                if (u_i_bL > 1) {
                                    GameEngine.um_d_309(65, 70, 95, 47);
                                }

                                menuSprites[9].um_a_72(0);
                                sprite9 = menuSprites[9];
                                int var87 = u_aai_g[k_as_b[16]][0];
                                Graphics graphics15 = GameEngine.graphics;
                                sprite9.um_a_167(graphics15, var87, 15, 65, 0, 0, 0);
                                if (u_i_bL > 0) {
                                    GameEngine.um_d_309(15, 65, 95, 47);
                                }

                                menuSprites[9].um_a_72(0);
                                sprite9 = menuSprites[9];
                                int var89 = u_aai_g[k_as_b[16]][u_i_bL];
                                int var90 = 15 + u_i_bL * 50;
                                int var91 = 65 + u_i_bL * 5;
                                int var92 = var90;
                                int var93 = var89;
                                Graphics graphics16 = GameEngine.graphics;
                                sprite9.um_a_167(graphics16, var93, var92, var91, 0, 0, 0);
                            }
                        } else {
                            menuSprites[9].um_a_72(0);
                            sprite9 = menuSprites[9];
                            byte var95 = (byte)var75;
                            Graphics graphics17 = GameEngine.graphics;
                            sprite9.um_a_167(graphics17, var95, 50, 65, 0, 0, 0);
                        }

                        int var97 = u_aai_j[getDriverField(u_i_bQ, 0)][3];
                        if (menuSprites[var97] != null) {
                            u_aoj_c[0].um_a_72(0);
                            sprite9 = u_aoj_c[0];
                            byte var98 = 0;
                            String text8 = raceTrackNames[var98];
                            int var100 = DeviceConfig.screenWidth >> 1;
                            String text9 = text8;
                            Graphics graphics18 = GameEngine.graphics;
                            sprite9.um_a_170(graphics18, text9, var100, 10, 17, true);
                            int[] ints2 = new int[4];
                            menuSprites[var97].um_a_214(ints2, 0, 0, 0, 0);
                            sprite9 = menuSprites[var97];
                            Graphics graphics19 = GameEngine.graphics;
                            sprite9.um_a_167(graphics19, 0, 200, 190, 0, 0, 0);
                            sprite9 = menuSprites[7];
                            int screenWidth5 = DeviceConfig.screenWidth;
                            Graphics graphics20 = GameEngine.graphics;
                            sprite9.um_a_167(graphics20, 1, screenWidth5, 40, 1, 0, 0);
                            sprite9 = u_aoj_c[1];
                            Graphics graphics21 = GameEngine.graphics;
                            text8 = u_str_g;
                            int var108 = DeviceConfig.screenWidth - (menuSprites[7].um_f_327(1) >> 1);
                            String text10 = text8;
                            Graphics g4 = graphics21;
                            sprite9.um_a_170(g4, text10, var108, 42, 17, true);
                        }

                        u_aoj_c[2].um_a_72(1);
                        short[] shorts7 = u_aoj_c[2].um_a_153(u_str_h, 190);
                        sprite9 = u_aoj_c[2];
                        Graphics graphics22 = GameEngine.graphics;
                        String text11 = u_str_h;
                        int var114 = 100 + (100 - shorts7[0] * u_aoj_c[2].um_d_297() >> 1);
                        short[] shorts8 = shorts7;
                        String text12 = text11;
                        Graphics g5 = graphics22;
                        sprite9.um_a_171(g5, text12, shorts8, 190, var114, 0, -1, 24, -1);
                    }

                    AnimatedSprite sprite10 = menuSprites[23];
                    int var119;
                    if ((var119 = 320 * k_i_n / screenHeight5) > 320) {
                        var119 = 320;
                    }

                    GameEngine.graphics.setColor(0);
                    GameEngine.um_c_295(GameEngine.graphics, 0, 226, 320, 14);
                    screenHeight5 = var119;
                    GameEngine.um_b_270(GameEngine.graphics, 0, 228, screenHeight5, 10);
                    int var120 = var119 - 320;
                    Graphics graphics23 = GameEngine.graphics;
                    sprite10.um_a_167(graphics23, 0, var120, 228, 0, 0, 0);
                    var64 = DeviceConfig.screenHeight;
                    int screenWidth6 = DeviceConfig.screenWidth;
                    GameEngine.um_b_270(GameEngine.graphics, 0, 0, screenWidth6, var64);
                }
                break;
            case 5:
                int var123 = var0;
                if (var0 == 0) {
                    um_u_420();
                    u_z_al = true;
                    boolean var124 = false;
                    byte var125 = 9;
                    boolean var126 = false;
                    km_a_148(0, var125, var124, 0);
                    saveGameData();
                    k_i_ck = 100000;
                }

                if (var123 == 1) {
                    int justReleasedKey2 = GameEngine.getJustReleasedKey();
                    um_g_338(milliToFixed(GameEngine.k_i_fe));
                    if (u_z_A != um_i_353()) {
                        u_z_A = !u_z_A;
                        u_z_al = true;
                    }

                    if (justReleasedKey2 == 5 || justReleasedKey2 == 11 || km_C_10()) {
                        um_g_337(6);
                    }
                }

                if (var123 == 2 && u_z_al) {
                    AnimatedSprite sprite11 = menuSprites[1];
                    Graphics graphics24 = GameEngine.graphics;
                    sprite11.um_a_167(graphics24, 0, 0, 0, 0, 0, 0);
                    if (u_z_A) {
                        u_aoj_c[0].um_a_72(2);
                        short[] shorts9 = u_aoj_c[0].um_a_153(GameEngine.um_b_243(22), DeviceConfig.screenWidth);
                        sprite11 = u_aoj_c[0];
                        Graphics graphics25 = GameEngine.graphics;
                        String text13 = GameEngine.um_b_243(22);
                        int var133 = DeviceConfig.screenWidth >> 1;
                        short[] shorts10 = shorts9;
                        String text14 = text13;
                        Graphics g6 = graphics25;
                        sprite11.um_a_171(g6, text14, shorts10, var133, 180, 0, -1, 17, -1);
                    }

                    u_z_al = false;
                }
                break;
            case 6:
                int var137 = var0;
                if (var0 == 0) {
                    um_l_378(6);
                    um_m_385(k_as_b[6]);
                    setScreenTitle(27);
                    um_c_285(-1, -1);
                    u_z_al = true;
                    u_i_bH = 0;
                    u_z_G = false;
                    GameEngine.mapKey(false, 50, 8);
                    GameEngine.mapKey(false, 52, 10);
                    GameEngine.mapKey(false, 54, 12);
                    GameEngine.mapKey(false, 56, 14);
                    GameEngine.mapKey(false, 53, 11);
                    if (previousGameState == 4 || previousGameState == 46) {
                        boolean var138 = false;
                        byte var139 = 9;
                        boolean var140 = false;
                        km_a_148(0, var139, var138, 0);
                    }

                    um_a_205(u_ai_C);
                }

                if (var137 == 3) {
                    k_as_b[6] = (short)k_i_s;
                    k_i_u = 6;
                }

                if (var137 == 1) {
                    if (um_n_389()) {
                        u_z_al = true;
                        break;
                    }

                    um_aa_221();
                    if (u_i_bH > 0) {
                        u_i_bH--;
                    }

                    if (!u_z_B && u_i_bH == 0 && um_a_82(1, 3, 3)) {
                        u_z_B = true;
                        u_i_bG = 6;
                        u_i_bH = 8;
                    }

                    if (u_z_B && u_i_bG == 1 && !um_k_369()) {
                        int var141 = km_h_610();
                        k_i_s = k_i_s + u_i_bC + var141;
                        if (u_ai_B[k_i_s] != -1) {
                            if (u_ai_B[k_i_s] == 17 && !um_l_379(3)) {
                                um_g_337(45);
                            } else {
                                um_g_337(u_ai_B[k_i_s]);
                            }
                        }

                        k_i_s = k_i_s - u_i_bC - var141;
                    }

                    um_x_430();
                }

                if (var137 == 2) {
                    um_b_262(6, u_ai_A);
                    um_w_427();
                }
                break;
            case 7:
                int var142 = var0;
                if (var0 == 0) {
                    um_n_391(2);
                    um_o_397(0);
                    if (u_z_e) {
                        setScreenTitle(8);
                        um_a_128(2, u_ai_E);
                        byte var143 = 14;
                        um_g_340(14, -1);
                    } else {
                        setScreenTitle(24);
                        um_a_128(2, u_ai_D);
                        byte var144 = 25;
                        um_g_340(25, -1);
                    }

                    um_c_285(-1, -1);
                    u_z_z = false;
                }

                if (var142 == 4) {
                    um_o_397(0);
                }

                if (var142 == 5) {
                    um_o_397(0);
                }

                if (var142 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_397(0);
                        u_z_o = false;
                    }

                    byte var145 = 7;
                    byte var146 = 7;
                    if (um_a_110(7, var145, false)) {
                        if (k_i_v == 0) {
                            um_l_375();
                        } else if (k_i_v == 1) {
                            showOnDisplay();
                            um_g_337(-1);
                        }
                    }
                }

                boolean var147;
                if (var142 == 2 && (var147 = u_z_al | GameEngine.hasJustResumed)) {
                    if (u_z_e) {
                        switch (u_i_bV) {
                            case 41:
                                um_ac_223();
                                break;
                            case 42:
                            case 43:
                                um_q_404();
                        }
                    } else {
                        um_b_262(6, u_ai_A);
                    }

                    km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_al = false;
                }
                break;
            case 8:
                int var148 = var0;
                if (var0 == 0) {
                    um_n_391(2);
                    um_o_397(0);
                    um_g_340(7, 14);
                    um_a_128(2, u_ai_E);
                    um_c_285(1, 2);
                    u_z_z = false;
                }

                if (var148 == 4) {
                    um_o_397(0);
                }

                if (var148 == 5) {
                    um_o_397(0);
                }

                if (var148 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_397(0);
                        u_z_o = false;
                    }

                    byte var149 = 7;
                    byte var150 = 7;
                    if (um_a_110(7, var149, false)) {
                        if (k_i_v == 0) {
                            um_l_375();
                        } else if (k_i_v == 1) {
                            um_a_78(4, 6);
                            pushOrRewindToState(4);
                            u_z_G = false;
                            u_z_e = false;
                        }
                    }
                }

                boolean var151;
                if (var148 == 2 && (var151 = u_z_al | GameEngine.hasJustResumed)) {
                    switch (u_i_bV) {
                        case 41:
                            um_ac_223();
                            break;
                        case 42:
                        case 43:
                            um_q_404();
                    }

                    km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_al = false;
                }
                break;
            case 9:
                int var152 = var0;
                if (var0 == 0) {
                    um_n_391(2);
                    um_o_397(0);
                    byte var153 = 15;
                    um_g_340(15, -1);
                    um_a_128(2, u_ai_E);
                    um_c_285(1, 2);
                    u_z_z = false;
                }

                if (var152 == 4) {
                    um_o_397(0);
                }

                if (var152 == 5) {
                    um_o_397(0);
                }

                if (var152 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_397(0);
                        u_z_o = false;
                    }

                    byte var154 = 7;
                    byte var155 = 7;
                    if (um_a_110(7, var154, false)) {
                        if (k_i_v == 0) {
                            um_l_375();
                        } else if (k_i_v == 1) {
                            isRaceLoaded = false;
                            showOnDisplay();
                            pushOrRewindToState(40);
                        }
                    }
                }

                boolean var156;
                if (var152 == 2 && (var156 = u_z_al | GameEngine.hasJustResumed)) {
                    switch (u_i_bV) {
                        case 41:
                            um_ac_223();
                            break;
                        case 42:
                        case 43:
                            um_q_404();
                    }

                    km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_al = false;
                }
                break;
            case 10:
                int var157 = var0;
                if (var0 == 0) {
                    um_n_391(2);
                    um_o_397(0);
                    setScreenTitle(16);
                    byte var158 = 25;
                    um_g_340(25, -1);
                    um_a_128(2, u_ai_D);
                    um_c_285(1, 2);
                    u_z_al = true;
                    u_z_z = false;
                }

                if (var157 == 4) {
                    um_o_397(0);
                }

                if (var157 == 5) {
                    um_o_397(0);
                }

                if (var157 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_397(0);
                        u_z_o = false;
                    }

                    byte var159 = 7;
                    byte var160 = 7;
                    if (um_a_110(7, var159, false)) {
                        if (k_i_v == 1) {
                            um_S_49();
                            initRecordTables();
                            um_o_394();
                            um_n_388();
                            saveGameData();
                        }

                        um_l_375();
                    }
                }

                boolean var161;
                if (var157 == 2 && (var161 = u_z_al | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite12 = menuSprites[4];
                    Graphics graphics26 = GameEngine.graphics;
                    sprite12.um_a_167(graphics26, 0, 0, 0, 0, 0, 0);
                    sprite12 = menuSprites[4];
                    Graphics graphics27 = GameEngine.graphics;
                    sprite12.um_a_167(graphics27, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    sprite12 = menuSprites[7];
                    int var165 = screenBottom - 32;
                    int screenCenterX5 = screenCenterX;
                    Graphics graphics28 = GameEngine.graphics;
                    sprite12.um_a_167(graphics28, 0, screenCenterX5, var165, 0, 0, 0);
                    km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_al = false;
                }
                break;
            case 12:
                km_N_52(var0);
                break;
            case 14:
                int var168 = var0;
                if (var0 == 0) {
                    um_l_378(um_i_351());
                    um_m_385(k_as_b[14]);
                    setScreenTitle(32);
                    um_c_285(1, 2);
                    u_z_al = true;
                    u_i_bP = u_i_bQ = k_i_s;
                    u_i_bR = 0;
                    um_a_205(u_ai_F);
                    u_i_bJ = 0;
                    u_i_bK = -1;
                }

                if (var168 == 3) {
                    k_as_b[14] = (short)k_i_s;
                }

                if (var168 == 1) {
                    int var169 = k_i_s;
                    int var170 = menuSprites[getDriverPortraitSpriteId(k_i_s)].paletteCount;
                    if (u_i_bJ == 0) {
                        boolean var171 = um_j_364(k_i_s);
                        um_aq_237();
                        int var172 = var171 ? 7 : 5;
                        int var173 = var171 ? 7 : 5;
                        um_c_285(var171 ? 1 : -1, 2);
                        if ((!handleMenuInputWithFlag(var170, var172, var173, true) || u_i_bJ != 0) && !u_z_ai) {
                            u_i_bP = u_i_bQ;
                            u_i_bQ = k_i_s;
                            u_i_bR = k_as_a[k_i_s];
                            if (var169 != k_i_s) {
                                u_i_bJ = 300;
                            }

                            u_i_bK = -1;
                        } else {
                            u_z_ai = false;
                            u_i_bw = u_i_bQ;
                            u_str_h = GameEngine.um_b_243(263 + GameEngine.randomRange(0, 7));
                            if (u_z_G) {
                                um_g_337(16);
                            } else {
                                um_g_337(12);
                            }
                        }

                        boolean keyJustReleased = GameEngine.isKeyJustReleased(1) || GameEngine.isKeyJustReleased(8);
                        boolean keyJustReleased2 = GameEngine.isKeyJustReleased(2) || GameEngine.isKeyJustReleased(14);
                        boolean keyJustReleased3 = GameEngine.isKeyJustReleased(3) || GameEngine.isKeyJustReleased(10);
                        boolean keyJustReleased4 = GameEngine.isKeyJustReleased(4) || GameEngine.isKeyJustReleased(12);
                        boolean var178 = false;
                        int var179 = um_i_351();
                        if (keyJustReleased && u_i_bJ == 0) {
                            k_i_s = (var179 / 2 + k_i_s) % var179;
                        }

                        if (keyJustReleased2 && u_i_bJ == 0) {
                            k_i_s = (var179 * 3 / 2 + k_i_s) % var179;
                        }

                        if ((k_i_s & 1) == 0) {
                            if (keyJustReleased3 && u_i_bJ == 0) {
                                var178 = true;
                                k_i_s++;
                            }
                        } else if (keyJustReleased4 && u_i_bJ == 0) {
                            var178 = true;
                            k_i_s--;
                        }

                        if ((keyJustReleased || keyJustReleased2 || var178) && u_i_bJ == 0) {
                            u_z_al = true;
                            u_i_bP = u_i_bQ;
                            u_i_bQ = k_i_s;
                            u_i_bR = k_as_a[k_i_s];
                            if (var169 != k_i_s) {
                                u_i_bJ = 300;
                            }

                            u_i_bK = 1;
                        }

                        if (!var171) {
                            um_x_430();
                        }
                    } else if ((u_i_bJ = u_i_bJ - GameEngine.k_i_fe) < 0) {
                        u_i_bJ = 0;
                    }
                }

                if (var168 == 2) {
                    AnimatedSprite sprite13 = menuSprites[4];
                    Graphics graphics29 = GameEngine.graphics;
                    sprite13.um_a_167(graphics29, 0, 0, 0, 0, 0, 0);
                    sprite13 = menuSprites[4];
                    Graphics graphics30 = GameEngine.graphics;
                    sprite13.um_a_167(graphics30, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    sprite13 = menuSprites[7];
                    int var183 = screenBottom - 32;
                    int screenCenterX6 = screenCenterX;
                    graphics29 = GameEngine.graphics;
                    sprite13.um_a_167(graphics29, 0, screenCenterX6, var183, 0, 0, 0);
                    um_A_1();
                    if (!um_j_364(k_i_s)) {
                        um_w_427();
                    }
                }
                break;
            case 15:
                int var185 = var0;
                if (var0 == 0) {
                    um_l_378(4);
                    um_m_385(k_as_b[15]);
                    u_i_bH = 0;
                    setScreenTitle(192);
                    um_c_285(1, 2);
                    um_a_205(u_ai_I);
                    u_z_al = true;
                }

                if (var185 == 3) {
                    k_as_b[15] = (short)k_i_s;
                    k_i_u = 15;
                }

                if (var185 == 1) {
                    if (u_i_bH > 0) {
                        u_i_bH--;
                    }

                    if (!u_z_B && u_i_bH == 0 && um_a_82(1, 7, 3)) {
                        u_z_B = true;
                        u_i_bG = 4;
                        u_i_bH = 8;
                    }

                    if (u_z_B && u_i_bG == 1 && !um_k_369()) {
                        k_i_s = k_i_s + u_i_bC;
                        if (u_ai_H[k_i_s] != -1) {
                            selectedEventCategory = 0 + k_i_s + 2;
                            um_g_337(u_ai_H[k_i_s]);
                        }

                        k_i_s = k_i_s - u_i_bC;
                    }

                    um_x_430();
                }

                if (var185 == 2) {
                    um_b_262(4, u_ai_G);
                    um_w_427();
                }
                break;
            case 16:
                km_S_67(var0);
                break;
            case 17:
                int var186 = var0;
                if (var0 == 0) {
                    um_l_378(5);
                    um_m_385(k_as_b[17]);
                    u_z_G = false;
                    setScreenTitle(150);
                    um_c_285(1, 2);
                    um_a_205(u_ai_L);
                    u_z_al = true;
                    u_i_bH = 0;
                    um_u_420();
                    if (!isSoundPlaying(0) && (previousGameState == 4 || previousGameState == 38)) {
                        um_b_258(0, 9, false);
                    }
                }

                if (var186 == 3) {
                    k_as_b[17] = (short)k_i_s;
                    k_i_u = 17;
                }

                if (var186 == 1) {
                    if (u_i_bH > 0) {
                        u_i_bH--;
                    }

                    if (!u_z_B && u_i_bH == 0) {
                        if (um_a_82(1, 7, 3)) {
                            u_z_B = true;
                            u_i_bG = 5;
                            u_i_bH = 8;
                        }

                        if (GameEngine.isKeyJustPressed(19) || um_u_421()) {
                            um_l_375();
                            um_l_375();
                            um_g_337(6);
                        }
                    }

                    if (u_z_B && u_i_bG == 1 && !um_k_369()) {
                        k_i_s = k_i_s + u_i_bC;
                        if (u_ai_K[k_i_s] != -1) {
                            if (k_i_s == 1) {
                                selectedEventCategory = 0;
                            } else if (k_i_s == 2) {
                                selectedEventCategory = 1;
                            } else if (k_i_s == 0) {
                                selectedEventCategory = 0;
                                u_z_G = true;
                            }

                            if (k_i_s != 4) {
                                um_g_337(u_ai_K[k_i_s]);
                            } else {
                                um_Q_45();
                                um_a_78(2, 41);
                                um_g_337(4);
                            }
                        }

                        k_i_s = k_i_s - u_i_bC;
                    }

                    um_x_430();
                    um_g_338(milliToFixed(GameEngine.k_i_fe));
                }

                if (var186 == 2) {
                    um_b_262(5, u_ai_J);
                    um_w_427();
                }
                break;
            case 18:
                um_t_419(var0);
                break;
            case 30:
                km_T_70(var0);
                break;
            case 31:
                int var187 = var0;
                if (var0 == 0) {
                    um_l_378(21);
                    um_m_385(0);
                    setScreenTitle(34);
                    um_c_285(-1, 2);
                    u_i_bS = 156;
                    u_z_al = true;
                    u_z_af = false;
                }

                if (var187 == 1) {
                    u_i_bI++;
                    u_z_af = false;
                    handleMenuInputWithFlag(1, 5, 5, true);
                }

                int var188;
                if (var187 == 2 && ((var188 = ((u_z_al | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
                    AnimatedSprite sprite14 = menuSprites[4];
                    Graphics graphics31 = GameEngine.graphics;
                    sprite14.um_a_167(graphics31, 0, 0, 0, 0, 0, 0);
                    sprite14 = menuSprites[4];
                    Graphics graphics32 = GameEngine.graphics;
                    sprite14.um_a_167(graphics32, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    GameEngine.setTranslucentFillColor(-1442840576);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, screenWidth, 0 + screenBottom - 64);
                    sprite14 = menuSprites[7];
                    var188 = screenBottom - 32;
                    var187 = screenCenterX;
                    Graphics graphics33 = GameEngine.graphics;
                    sprite14.um_a_167(graphics33, 0, var187, var188, 0, 0, 0);
                    int var193 = menuSprites[6].um_f_327(0);
                    int var194 = menuSprites[6].um_a_67(0);
                    int var195 = u_i_D / 2 % var194;
                    sprite14 = menuSprites[6];
                    Graphics graphics34 = GameEngine.graphics;
                    int var197 = um_o_395() && u_i_ep == 1 ? var195 : 0;
                    int var198 = DeviceConfig.screenWidth - (var193 >> 1);
                    int var199 = DeviceConfig.screenHeight >> 1;
                    int var200 = var198;
                    var194 = var197;
                    graphics31 = graphics34;
                    sprite14.um_a_168(graphics31, 1, var194, var200, var199, 0, 0, 0);
                    sprite14 = menuSprites[6];
                    graphics34 = GameEngine.graphics;
                    var197 = um_o_395() && u_i_ep == 0 ? var195 : 0;
                    var198 = var193 >> 1;
                    int var201 = DeviceConfig.screenHeight >> 1;
                    var188 = (var198);
                    int var202 = var197;
                    Graphics g7 = graphics34;
                    sprite14.um_a_168(g7, 0, var202, var188, var201, 0, 0, 0);
                    int var204;
                    String text15 = GameEngine.um_b_243(var204 = 104 + (k_i_s << 1));
                    short[] shorts11 = u_aoj_c[2].um_a_153(text15, 200);
                    sprite14 = u_aoj_c[2];
                    var194 = KIfc_j.k_i_a;
                    short[] shorts12 = shorts11;
                    String text16 = text15;
                    Graphics graphics35 = GameEngine.graphics;
                    sprite14.um_a_171(graphics35, text16, shorts12, var194, 35, 0, -1, 17, -1);
                    String text17 = GameEngine.um_b_243(var199 = 103 + (k_i_s << 1));
                    short[] shorts13;
                    if ((shorts13 = u_aoj_c[2].um_a_153(text17, 200))[0] > 4) {
                        var187 = shorts13[0] * (u_aoj_c[2].um_d_297() + u_aoj_c[2].um_c_276());
                        if (u_i_bS >= 70 - var187) {
                            u_i_bS -= 2;
                        }

                        if (u_i_bS < 70 - var187) {
                            u_i_bS = 156;
                        }
                    } else {
                        u_i_bS = 70;
                    }

                    um_e_323(0, 67, DeviceConfig.screenWidth, 86);
                    sprite14 = u_aoj_c[2];
                    int var212 = u_i_bS;
                    int var213 = KIfc_j.k_i_a;
                    short[] shorts14 = shorts13;
                    String text18 = text17;
                    Graphics graphics36 = GameEngine.graphics;
                    sprite14.um_a_171(graphics36, text18, shorts14, var213, var212, 0, -1, 17, -1);
                    byte var217 = -1;
                    switch (var199) {
                        case 113:
                            var217 = 2;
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
                            var217 = 3;
                            break;
                        case 117:
                            var217 = 6;
                            break;
                        case 119:
                            var217 = 7;
                            break;
                        case 121:
                            var217 = 1;
                            break;
                        case 123:
                            var217 = 0;
                            break;
                        case 125:
                            var217 = 4;
                            break;
                        case 127:
                            var217 = 5;
                    }

                    um_e_323(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                    if (var217 >= 0) {
                        sprite14 = menuSprites[25];
                        byte var218 = var217;
                        Graphics graphics37 = GameEngine.graphics;
                        sprite14.um_a_167(graphics37, var218, 145, 166, 0, 0, 0);
                    }

                    u_aoj_c[2].um_a_72(3);
                    numberBuffer.delete(0, numberBuffer.length());
                    numberBuffer.append("< ");
                    numberBuffer.append(k_i_s + 1);
                    numberBuffer.append("/");
                    numberBuffer.append(21);
                    numberBuffer.append(" >");
                    sprite14 = u_aoj_c[2];
                    graphics34 = GameEngine.graphics;
                    String text19 = numberBuffer.toString();
                    int var221 = KIfc_j.k_i_b;
                    String text20 = text19;
                    Graphics g8 = graphics34;
                    sprite14.um_a_170(g8, text20, var221, 197, 17, true);
                }
                break;
            case 32:
                stateAbout(var0);
                break;
            case 33:
                um_x_432(var0);
                break;
            case 34:
                km_Y_82(var0);
                break;
            case 35:
                um_y_435(var0);
                break;
            case 36:
                um_A_3(var0);
                break;
            case 37:
                km_ai_371(var0);
                break;
            case 38:
                um_B_6(var0);
                break;
            case 39:
                km_ab_357(var0);
                break;
            case 40:
                um_D_12(var0);
                break;
            case 41:
                um_E_15(var0);
                break;
            case 42:
                um_F_18(var0);
                break;
            case 43:
                um_H_24(var0);
                break;
            case 45:
                int var224 = var0;
                if (var0 == 0) {
                    um_n_391(2);
                    um_o_397(0);
                    byte var225 = 26;
                    um_g_340(26, -1);
                    um_a_128(2, u_ai_D);
                    um_c_285(1, 2);
                    u_z_z = false;
                    u_z_al = true;
                }

                if (var224 == 4) {
                    um_o_397(0);
                }

                if (var224 == 5) {
                    um_o_397(0);
                }

                if (var224 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_397(0);
                        u_z_o = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        um_l_375();
                        um_O_42(3);
                        saveGameData();
                        if (k_i_v == 0) {
                            pushOrRewindToState(17);
                        } else {
                            um_Q_45();
                            um_a_78(2, 41);
                            um_g_337(4);
                        }
                    }
                }

                boolean var226;
                if (var224 == 2 && (var226 = u_z_al | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite15 = menuSprites[4];
                    Graphics graphics38 = GameEngine.graphics;
                    sprite15.um_a_167(graphics38, 0, 0, 0, 0, 0, 0);
                    sprite15 = menuSprites[4];
                    Graphics graphics39 = GameEngine.graphics;
                    sprite15.um_a_167(graphics39, 1, 0, 0, 0, 0, 0);
                    sprite15 = menuSprites[7];
                    int var230 = screenBottom - 32;
                    int screenCenterX7 = screenCenterX;
                    Graphics graphics40 = GameEngine.graphics;
                    sprite15.um_a_167(graphics40, 0, screenCenterX7, var230, 0, 0, 0);
                    km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                }
                break;
            case 46:
                um_J_30(var0);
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

                um_f_328(5);
                showOnDisplay();
                SoundManager.postRelease(0);
            } catch (Exception e) {
            }

            super.um_a_63();
        }
    }

    public final void um_b_240() {
        if (u_z_p) {
            try {
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (gameState != 42 && km_g_603(u_i_bd)) {
                    boolean var0 = false;
                    int var1 = u_i_bd;
                    boolean var2 = false;
                    km_a_148(0, var1, var0, 0);
                }

                um_f_328(4);
            } catch (Exception e) {
            }

            u_z_p = false;
            super.um_b_240();
        }
    }

    private static void um_g_337(int var0) {
        if (stateStackDepth < 32) {
            um_e_318(var0);
            u_ai_t[stateStackDepth++] = var0;
        }
    }

    private static void um_l_375() {
        if (stateStackDepth > 0) {
            um_e_318(u_ai_t[--stateStackDepth - 1]);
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
            um_l_375();
        } else {
            um_g_337(var0);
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
        (sprite = new AnimatedSprite()).um_a_197(GameEngine.um_a_74(var0), 0);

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
            sprite.um_b_240();
        }

        return sprite;
    }

    private static void initSoundSystem() {
        try {
            GameEngine.loadMimeTypeTable("/0");
            SoundManager.um_b_245(28);
            SoundManager.um_e_318(100);
        } catch (Exception e) {
        }
    }

    private static void markSpriteForRaceEx(int var0, boolean var1, boolean var2) {
        u_az_d[var0 << 2] = true;
        u_az_d[(var0 << 2) + 1] = var1;
        u_az_d[(var0 << 2) + 2] = var2;
    }

    private static void requireMenuSprite(int var0) {
        if (var0 >= 0) {
            u_az_b[var0] = true;
        }
    }

    private static void requireMenuSpriteWith(int var0, int var1, boolean var2, boolean var3) {
        if (var0 >= 0) {
            if (var0 == 60) {
                var2 = true;
                var3 = true;
            }

            var1 = (var1 = 1 | (var2 ? 65536 : 0)) | (var3 ? 131072 : 0);
            u_az_b[var0] = true;
            u_ai_aZ[var0] = var1;
        }
    }

    private static AnimatedSprite loadSpriteSimple(int var0, boolean var1, int var2, int var3) {
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).um_a_197(GameEngine.um_a_74(var0), 0);
        if (var1) {
            for (int var5 = 0; var5 < sprite.paletteCount; var5++) {
                sprite.um_a_85(var5, 0, -1, -1);
            }

            sprite.um_b_240();
        }

        return sprite;
    }

    private static void um_a_122(int var0, boolean var1) {
        menuSprites[var0] = loadSpriteSimple(var0, var1, 0, -1);
    }

    private static void prepareMenuSprite(int var0) {
        menuSprites[var0].um_a_85(0, 0, -1, -1);
        menuSprites[var0].um_b_240();
    }

    private static void um_b_248(int var0, int var1) {
        AnimatedSprite sprite;
        (sprite = menuSprites[var0]).um_a_81(0, var1, -1);
        menuSprites[var0].um_b_240();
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

    private static void um_l_378(int var0) {
        if (k_as_a == null) {
            k_as_a = new short[32];
        } else {
            for (int var1 = 0; var1 < 32; var1++) {
                k_as_a[var1] = 0;
            }
        }

        u_i_bG = var0;
        k_i_s = 0;
        k_i_t = var0;
        u_z_B = false;
        um_y_433();
    }

    private static void um_m_385(int var0) {
        if (var0 >= k_i_t && k_i_t != 0) {
            var0 %= k_i_t;
        }

        k_i_s = var0;
        um_y_433();
    }

    private static boolean um_a_82(int var0, int var1, int var2) {
        return um_a_106(1, var1, var2, false, false);
    }

    private static boolean handleMenuInputWithFlag(int var0, int var1, int var2, boolean var3) {
        return um_a_106(var0, var1, var2, var3, false);
    }

    private static boolean um_a_107(int var0, int var1, int var2, boolean var3, boolean var4, boolean var5) {
        return um_a_106(1, 7, var2, false, var4);
    }

    private static boolean um_a_106(int var0, int var1, int var2, boolean var3, boolean param4) { int var4 = param4 ? 1 : 0;
        int[][] ints = null;
        switch (gameState) {
            case 6:
                int var6 = k_i_t;
                if (!InGamePromotion.um_a_64() && gameState == 6) {
                    var6--;
                }

                ints = um_a_83(k_i_t, 0, 0 + (230 - var6 * 28) / 2);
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
                ints = um_a_83(k_i_t, 0, 31);
                break;
            case 15:
                ints = um_a_83(k_i_t, 0, 0 + (230 - 28 * k_i_t) / 2);
                break;
            case 17:
                ints = um_a_83(k_i_t, 0, 0 + (230 - 28 * k_i_t) / 2);
                break;
            case 18:
                u_z_af = false;
                u_z_ag = false;
                break;
            case 30:
                ints = um_a_83(
                    k_i_t,
                    (DeviceConfig.screenWidth >> 1) - (menuSprites[62].um_f_327(3) >> 1),
                    (DeviceConfig.screenHeight - menuSprites[62].um_g_336(3) * k_i_t >> 1) - 8
                );
                break;
            case 31:
                um_o_398(k_i_t);
                u_aai_o = null;
                break;
            case 32:
                ints = null;
                u_z_af = false;
                u_z_ag = false;
                break;
            case 34:
                ints = km_a_289(new int[k_i_t]);
        }

        if (ints != null) {
            u_z_af = false;
            u_z_ag = false;
            if (gameState != 33 && gameState != 14 && gameState != 12 && gameState != 16) {
                for (int var7 = 0; var7 < ints.length; var7++) {
                    if (um_b_275(ints[var7])) {
                        u_z_z = true;
                        if (var7 == 0 || var7 == ints.length - 1) {
                            switch (gameState) {
                                case 6:
                                case 15:
                                case 17:
                                    km_b_457(ints[var7]);
                            }
                        }

                        k_i_s = var7;
                        u_z_al = true;
                        u_z_af = true;
                    }

                    if (um_a_206(ints[var7])) {
                        u_z_z = true;
                        k_i_s = var7;
                        u_z_al = true;
                        u_z_ag = true;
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

        var3 = GameEngine.isKeyHeld(18) || GameEngine.isKeyHeld(5) || GameEngine.isKeyHeld(11) || um_r_409();
        boolean var8 = u_z_af;
        if ((var1 & 1) != 0) {
            if (var3 || var4 != 1 && var4 != 8) {
                if (var3 || var4 != 2 && var4 != 14) {
                    if (var3 || var4 != 3 && var4 != 10 && !u_z_ag) {
                        if (!var3 && (var4 == 4 || var4 == 12 || u_z_ag) && var0 > 1) {
                            k_as_a[k_i_s] = (short)((k_as_a[k_i_s] + 1) % var0);
                            var8 = true;
                        }
                    } else if (var0 > 1) {
                        k_as_a[k_i_s] = (short)((k_as_a[k_i_s] - 1 + var0) % var0);
                        var8 = true;
                    }
                } else {
                    if (!um_h_347(1)) {
                        k_i_s = (k_i_s + 1) % k_i_t;
                    }

                    var8 = true;
                }
            } else {
                if (!um_h_347(0)) {
                    k_i_s = (k_i_s - 1 + k_i_t) % k_i_t;
                }

                var8 = true;
            }

            if (var8) {
                u_z_al = true;
                if (gameState != 6 && gameState != 33 && gameState != 17 && gameState != 15) {
                    u_i_bA = DeviceConfig.screenWidth;
                    u_i_bI = 0;
                }

                u_i_bS = 156;
            }
        }

        if ((var1 & 2) == 0 || var4 != 18 && var4 != 5 && var4 != 11 && !u_z_ag && !um_r_409()) {
            if ((var1 & 4) != 0 && var4 == 19 || um_u_421()) {
                um_l_375();
                u_i_bI = 0;
            }

            return false;
        } else {
            if ((var2 & 2) != 0 && gameState != 30 && gameState != 34 && (!k_z_h || gameState != 33 || k_i_s != 0)) {
                km_a_148(0, 25, false, 0);
            }

            u_i_bI = 0;
            return true;
        }
    }

    private static void um_n_391(int var0) {
        k_i_v = 0;
        k_i_w = var0;
    }

    private static void um_a_128(int var0, int[] ints) {
        u_i_cA = var0;
        u_ai_ag = ints;
    }

    private static void um_o_397(int var0) {
        k_i_v = 0;
        u_z_al = true;
    }

    private static boolean handlePopupNavigation(int var0, int var1) {
        return um_a_110(var0, var1, false);
    }

    private static boolean um_a_110(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        int[][] ints;
        if ((ints = km_a_289(u_ai_ag)) != null) {
            u_z_ad = false;
            u_z_ae = false;

            for (int var4 = 0; var4 < u_ai_ag.length; var4++) {
                if (um_b_275(ints[var4])) {
                    u_z_z = true;
                    k_i_v = var4;
                    u_z_al = true;
                    u_z_ad = true;
                }

                if (um_a_206(ints[var4])) {
                    u_z_z = true;
                    k_i_v = var4;
                    u_z_al = true;
                    u_z_ae = true;
                }
            }
        }

        var2 = GameEngine.getJustReleasedKey();
        boolean keyHeld = GameEngine.isKeyHeld(18) || GameEngine.isKeyHeld(5) || GameEngine.isKeyHeld(11) || um_r_409();
        boolean var6 = u_z_ad;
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
                u_z_al = true;
            }
        }

        if ((var0 & 2) == 0 || var2 != 18 && var2 != 5 && var2 != 11 && !u_z_ae && !um_r_409()) {
            if ((var0 & 4) != 0 && var2 == 19 || um_u_421()) {
                um_l_375();
            }

            return false;
        } else {
            if ((var1 & 2) != 0) {
                if (gameState != 30 && gameState != 34) {
                    km_a_148(0, 25, false, 0);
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

    private static void um_n_388() throws Exception {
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

    private static void um_o_394() throws Exception {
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
        return var0 == -1 ? false : var0 <= 11;
    }

    private static int km_B_7(int var0) {
        if (k_z_i && var0 == 15) {
            return 12;
        }

        byte var1;
        switch (var0) {
            case 15:
                var1 = 1;
                break;
            case 16:
            case 17:
            case 23:
            default:
                var1 = 0;
                break;
            case 18:
                var1 = 8;
                break;
            case 19:
                var1 = 6;
                break;
            case 20:
                var1 = 9;
                break;
            case 21:
                var1 = 10;
                break;
            case 22:
                var1 = 4;
                break;
            case 24:
                var1 = 7;
                break;
            case 25:
                var1 = 5;
                break;
            case 26:
                var1 = 2;
                break;
            case 27:
                var1 = 3;
        }

        return var1;
    }

    private static void um_b_258(int var0, int var1, boolean var2) {
        km_a_148(0, var1, var2, 0);
    }

    static void km_a_148(int var0, int var1, boolean var2, int var3) {
        if (k_z_g) {
            if (var1 < 0) {
                return;
            }

            try {
                if (!u_az_c[var1]) {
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

                    if (var1 > 11) {
                        var3 = 7;
                    }

                    if (var1 == 8) {
                        SoundManager.um_a_89(var0, var1, 3, 100, var3);
                    } else {
                        SoundManager.um_a_89(var0, var1, 1, 100, var3);
                    }

                    k_i_y = var1;
                } else {
                    if (u_oz_a == null) {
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

                    u_oz_a.km_a_146(var1, var2 ? 1 : 0, true);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            if (k_z_i && var1 == 15) {
                k_z_i = false;
            }
        }
    }

    private static void um_p_402(int var0) {
        try {
            if (!u_z_N) {
                if (u_oz_a != null) {
                    u_oz_a.queueStop();
                }

                return;
            }

            k_i_y = -1;
            SoundManager.um_d_302(0);
        } catch (Exception e) {
        }
    }

    static void showOnDisplay() {
        um_a_62();
        if (u_z_N) {
            if (um_a_62() != 25) {
                um_p_402(0);
                return;
            }
        } else if (u_oz_a != null) {
            u_oz_a.queueStop();
        }
    }

    static int um_a_62() {
        if (k_z_g) {
            if (u_z_N) {
                return k_i_y;
            }

            if (u_oz_a == null) {
                u_oz_a = new SimpleAudioPlayer(28, false);
            }

            return u_oz_a.currentSoundId;
        } else {
            return -1;
        }
    }

    private static void um_q_404() {
        um_a_190(false);
        if (!isRaceFinished) {
            int var0;
            int var1 = (var0 = menuSprites[63].um_f_327(1)) >> 2;
            int var2 = DeviceConfig.screenWidth - var0 - var1;
            int var3 = menuSprites[63].um_g_336(1);
            int var4 = (DeviceConfig.screenHeight >> 1) - var3 / 2;
            if (km_b_408()) {
                AnimatedSprite sprite = menuSprites[63];
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_167(graphics, 1, var1, var4, 0, 0, 0);
            } else {
                AnimatedSprite sprite2 = menuSprites[63];
                Graphics graphics2 = GameEngine.graphics;
                sprite2.um_a_167(graphics2, 0, var1, var4, 0, 0, 0);
            }

            if (km_e_570()) {
                AnimatedSprite sprite3 = menuSprites[63];
                Graphics graphics3 = GameEngine.graphics;
                sprite3.um_a_167(graphics3, 3, var2, var4, 0, 0, 0);
            } else {
                AnimatedSprite sprite4 = menuSprites[63];
                Graphics graphics4 = GameEngine.graphics;
                sprite4.um_a_167(graphics4, 2, var2, var4, 0, 0, 0);
            }

            var0 = menuSprites[63].um_g_336(4);
            var1 = DeviceConfig.screenHeight - var0 - 10;
            if (selectedEventCategory == 6) {
                var1 = DeviceConfig.screenHeight - var0 - menuSprites[62].um_g_336(3);
            }

            if (km_a_88()) {
                AnimatedSprite sprite5 = menuSprites[63];
                var2 = var1;
                Graphics graphics5 = GameEngine.graphics;
                sprite5.um_a_167(graphics5, 5, 15, var2, 0, 0, 0);
            } else {
                AnimatedSprite sprite6 = menuSprites[63];
                var2 = var1;
                Graphics graphics6 = GameEngine.graphics;
                sprite6.um_a_167(graphics6, 4, 15, var2, 0, 0, 0);
            }
        }

        drawWeatherType1();
        if (!isRaceFinished) {
            um_af_226();
            if (selectedEventCategory == 6) {
                km_aH_327();
            }
        }

        if (isRaceFinished) {
            if (u_z_Q && um_i_353()) {
                u_aoj_c[2].um_a_72(0);
                AnimatedSprite sprite7 = u_aoj_c[2];
                Graphics graphics7 = GameEngine.graphics;
                String text = GameEngine.um_b_243(50);
                int var20 = DeviceConfig.screenWidth >> 1;
                int var21 = DeviceConfig.screenHeight - 14;
                int var22 = var20;
                String text2 = text;
                Graphics g = graphics7;
                sprite7.um_a_170(g, text2, var22, var21, 3, true);
            }

            byte var25 = 0;
            switch (raceEventType[var25]) {
                case 0:
                case 5:
                    u_ov_a.um_a_63();
                    if (u_z_Q) {
                        AnimatedSprite sprite8 = menuSprites[14];
                        int var27 = RaceHudLayout.LOSE_PICTURE_Y;
                        int var28 = RaceHudLayout.LOSE_PICTURE_X;
                        int racePosition = playerRacer.racePosition;
                        Graphics graphics8 = GameEngine.graphics;
                        sprite8.um_a_167(graphics8, racePosition, var28, var27, 0, 0, 0);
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
                        if (u_z_an) {
                            u_ov_a.um_a_63();
                            if (u_z_Q) {
                                AnimatedSprite sprite9 = menuSprites[14];
                                int var32 = 14 + playerRacer.racePosition;
                                int var33 = RaceHudLayout.LOSE_PICTURE_Y;
                                int var34 = RaceHudLayout.LOSE_PICTURE_X;
                                int var35 = var32;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite9.um_a_167(graphics9, var35, var34, var33, 0, 0, 0);
                            }
                        } else {
                            u_ov_a.um_a_63();
                            AnimatedSprite sprite10 = menuSprites[14];
                            int var38 = RaceHudLayout.LOSE_PICTURE_Y;
                            int var39 = RaceHudLayout.LOSE_PICTURE_X;
                            Graphics graphics10 = GameEngine.graphics;
                            sprite10.um_a_167(graphics10, 13, var39, var38, 0, 0, 0);
                        }
                    }
            }
        }

        km_H_29();
    }

    private static void um_r_408() {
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
        u_ai_bb = new int[lapCount];
        u_i_fw = 0;
        u_i_fx = 0;
        u_z_ao = true;
        var0 = 0;
        u_i_fy = milliToFixed(trackInfoE[raceTrackIndex[var0]][0] * 10);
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
                    timeAttackMedalTimes[var2] = k_ai_d[k_as_b[12] * 3 + var2];
                }

                if (timeAttackMedalTimes[0] == 0) {
                    hasNoRecordYet = true;
                } else {
                    hasNoRecordYet = false;
                    u_i_cc = timeAttackMedalTimes[0];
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
                um_k_373(0, milliToFixed(GameEngine.randomRange(8, 12) * 1000));
                isStopAndGoPenaltyActive = false;
                stopAndGoViolationCount = 0;
                stopAndGoTime = 0;
                if ((stopAndGoBestScore = k_ai_e[k_as_b[12]]) == 0) {
                    hasNoRecordYet = true;
                } else {
                    u_i_cc = stopAndGoBestScore;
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
                u_i_cI = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var5 = u_i_cG = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints3 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                u_i_cH = var5 + ints3[raceVariantIndex[var0]][7];
                u_ai_ai = new int[3];

                for (int var7 = 0; var7 < u_ai_ai.length; var7++) {
                    var0 = 0;
                    int[][] ints4 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_ai[var7] = milliToFixed(ints4[raceVariantIndex[var0]][var7 + 1]);
                }
                break;
            case 8:
                u_i_cF = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var9 = u_i_cD = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints5 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                u_i_cE = var9 + ints5[raceVariantIndex[var0]][7];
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
        u_i_ff = 0;
        u_i_fg = -1;
        u_j_d = -1L;
        u_i_aD = 50 + (k_as_b[18] - 1) * 25;
        int var25 = GameEngine.FIXED_ONE * u_i_aD / 100;
        RaceEntity.u_i_aq = um_b_250(RaceEntity.u_i_ak, RaceEntity.u_i_al, var25);
        RaceEntity.u_i_ar = um_b_250(RaceEntity.u_i_am, RaceEntity.u_i_an, var25);
        RaceEntity.u_i_as = um_b_250(RaceEntity.u_i_ao, RaceEntity.u_i_ap, var25);
        um_P_44(1);
        playerRacer.isActive = true;
        playerRacer.currentGear = 1;
        RaceEntity.u_i_F = 0;
        RaceEntity.u_i_B = 0;
        um_ad_224();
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
        u_i_eU = 0;
        u_i_eW = 0;
        u_i_eX = 0;
        u_i_eP = 0;
        randomizeSpeedLines();
        RaceEntity.um_c_277();
        RaceEntity.resetDustPuffs();
        um_ab_222();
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
        um_a_190(false);
        um_O_41();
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
        AnimatedSprite sprite = u_aoj_c[2];
        String text = GameEngine.um_b_243(30);
        sprite.um_a_162(text, null);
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
                GameEngine.um_a_155(
                    "Fps:" + var2 / 100 + "." + var2 % 100 + " - Avg fps:" + var4 / 100 + "." + var4 % 100 + "seg:" + playerRacer.segmentIndex, 0, 0, 20
                );
            }

            u_j_a = System.currentTimeMillis();
        }
    }

    private static void um_t_416() {
        u_z_u = !u_z_u;
    }

    private static void um_u_420() {
        int var0 = u_i_bz;
        byte var1 = -1;
        u_i_by = var0 << 1;
        u_z_w = true;
        u_i_bx = var0;
    }

    private static boolean um_i_353() {
        if (u_z_w) {
            return u_i_by > u_i_bx;
        } else {
            return u_i_by > 0 ? u_i_by / u_i_bx % 2 == 0 : false;
        }
    }

    private static boolean um_g_338(int var0) {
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
        u_str_b = GameEngine.um_b_243(var0);
        AnimatedSprite sprite = u_aoj_c[0];
        String text = u_str_b;
        sprite.um_a_162(text, null);
    }

    private static void drawTitleBar() {
        if (u_str_c != u_str_b) {
            u_str_c = u_str_b;
        }

        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        int var0 = DeviceConfig.screenWidth >> 1;
        AnimatedSprite sprite = menuSprites[7];
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_167(graphics, 0, var0, 0, 0, 0, 0);
        u_aoj_c[0].um_a_72(0);
        sprite = u_aoj_c[0];
        String text = u_str_c;
        sprite.um_a_162(text, null);
        sprite = u_aoj_c[0];
        int var4 = var0 + -4;
        String text2 = u_str_c;
        Graphics graphics2 = GameEngine.graphics;
        sprite.um_a_170(graphics2, text2, var4, 8, 17, true);
    }

    private static void um_a_205(int[] ints) {
        u_ai_y = ints;
        u_ai_z = new int[ints.length];

        for (int var1 = 0; var1 < u_ai_y.length; var1++) {
            AnimatedSprite sprite = u_aoj_c[2];
            String text = GameEngine.um_b_243(u_ai_y[var1]);
            sprite.um_a_162(text, null);
            u_ai_z[var1] = AnimatedSprite.textWidth;
        }

        u_i_bA = DeviceConfig.screenWidth;
    }

    private static boolean um_j_361() {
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

    private static void um_w_427() {
        int var0 = km_h_610();
        if (um_j_361()) {
            if (k_i_s >= u_i_bE - 1 || k_i_s <= 0) {
                return;
            }

            k_i_s = k_i_s + u_i_bC + var0;
        } else if (k_i_s >= u_ai_y.length || k_i_s < 0) {
            return;
        }

        u_aoj_c[2].um_a_72(1);
        AnimatedSprite sprite = u_aoj_c[2];
        String text = GameEngine.um_b_243(u_ai_y[k_i_s]);
        sprite.um_a_162(text, null);
        sprite = u_aoj_c[2];
        Graphics graphics = GameEngine.graphics;
        String text2 = GameEngine.um_b_243(u_ai_y[k_i_s]);
        int var5 = u_i_bB;
        int var6 = u_i_bA;
        String text3 = text2;
        Graphics g = graphics;
        sprite.um_a_170(g, text3, var6, var5, 0, true);
        if (um_j_361()) {
            k_i_s = k_i_s - u_i_bC - var0;
        }
    }

    private static void um_x_430() {
        int var0 = km_h_610();
        if (um_j_361()) {
            if (k_i_s >= u_i_bE - 1 || k_i_s <= 0) {
                return;
            }

            k_i_s = k_i_s + u_i_bC + var0;
        } else if (k_i_s >= u_ai_y.length || k_i_s < 0) {
            return;
        }

        if (-(u_i_bA -= 4) > u_ai_z[k_i_s]) {
            u_i_bA = DeviceConfig.screenWidth;
        }

        if (um_j_361()) {
            k_i_s = k_i_s - u_i_bC - var0;
        }
    }

    private static void setItemDescriptionTable(int[][] ints) {
        u_aai_c = ints;
        u_aai_d = new int[ints.length][];

        for (int var1 = 0; var1 < ints.length; var1++) {
            u_aai_d[var1] = new int[ints[var1].length];

            for (int var2 = 0; var2 < ints[var1].length; var2++) {
                AnimatedSprite sprite = u_aoj_c[2];
                String text = GameEngine.um_b_243(ints[var1][var2]);
                sprite.um_a_162(text, null);
                u_aai_d[var1][var2] = AnimatedSprite.textWidth;
            }
        }

        u_i_bA = DeviceConfig.screenWidth;
    }

    private static void drawTableItemDescription(int var0, int var1) {
        GameEngine.graphics.setColor(0);
        GameEngine.graphics.fillRect(0, u_i_bB - 3, screenWidth, 3);
        u_aoj_c[2].um_a_72(1);
        AnimatedSprite sprite = u_aoj_c[2];
        String text = GameEngine.um_b_243(u_aai_c[0][var1]);
        sprite.um_a_162(text, null);
        sprite = u_aoj_c[2];
        Graphics graphics = GameEngine.graphics;
        String text2 = GameEngine.um_b_243(u_aai_c[0][var1]);
        int var6 = u_i_bB;
        int var7 = u_i_bA;
        text = text2;
        Graphics g = graphics;
        sprite.um_a_170(g, text, var7, var6, 0, true);
    }

    private static void um_e_321(int var0, int var1) {
        if (-(u_i_bA -= 4) > u_aai_d[0][var1]) {
            u_i_bA = DeviceConfig.screenWidth;
        }
    }

    private static void um_y_433() {
        if (6 == gameState || 33 == gameState || 17 == gameState || 15 == gameState || 6 == gameState) {
            u_i_bF = -1;
            u_i_bC = -1;
            k_i_s = -1;
        }
    }

    private static void um_b_262(int var0, int[] ints) {
        boolean var2 = u_z_al | GameEngine.hasJustResumed;
        um_g_338(milliToFixed(GameEngine.k_i_fe));
        if (var2) {
            if (menuSprites[1] != null) {
                menuSprites[1].um_c_277();
                unloadMenuSprite(1);
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var5 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, screenCenterX2, var5, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            Graphics graphics2 = GameEngine.graphics;
            int var8 = screenCenterX + (menuSprites[7].um_f_327(6) >> 1) - 36;
            var5 = u_i_cv >> 1;
            screenCenterX2 = var8;
            graphics = graphics2;
            sprite.um_a_167(graphics, 6, screenCenterX2, var5, 0, 0, 0);
            if (gameState == 7) {
                return;
            }

            if (areCheatsEnabled) {
                sprite = u_aoj_c[2];
                String text = "CHEAT ENABLED";
                graphics = GameEngine.graphics;
                sprite.um_a_170(graphics, text, 0, 0, 20, true);
            }

            var2 = InGamePromotion.um_a_64();
            screenCenterX2 = 0;
            if (!u_z_B) {
                u_i_bG = 1;
            }

            if (k_i_s == 0 || k_i_s == u_i_bE - 1) {
                u_i_bG = 1;
            }

            if (u_i_bG > 1) {
                u_i_bG--;
            }

            if (u_i_bG > 1) {
                u_i_bG--;
            }

            var5 = menuSprites[62].um_g_336(0);
            int var10 = menuSprites[62].um_f_327(0);
            int var11 = -(var5 >> 1);
            var5 += 3;
            int var12 = var11 + (DeviceConfig.screenHeight - var5 * u_i_bE >> 1);

            for (int var13 = 0; var13 < u_i_bE; var13++) {
                if (var13 == 0) {
                    if (km_q_693()) {
                        sprite = menuSprites[62];
                        var8 = var13 == k_i_s && um_o_395() ? 9 : 10;
                        int var14 = var12 + 8;
                        int var15 = var8;
                        Graphics graphics3 = GameEngine.graphics;
                        sprite.um_a_167(graphics3, var15, 0, var14, 0, 0, 0);
                    }
                } else if (var13 == u_i_bE - 1) {
                    if (km_r_699()) {
                        sprite = menuSprites[62];
                        var8 = var13 == k_i_s && um_o_395() ? 11 : 12;
                        int var17 = var12 + 8;
                        int var18 = var8;
                        Graphics graphics4 = GameEngine.graphics;
                        sprite.um_a_167(graphics4, var18, 0, var17, 0, 0, 0);
                    }
                } else {
                    if (k_i_s != 0 && k_i_s != u_i_bE - 1) {
                        u_i_bF = k_i_s;
                    }

                    sprite = menuSprites[62];
                    var8 = var13 == u_i_bF ? 0 : 1;
                    int var20 = var12 + 8;
                    int var21 = var8;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite.um_a_167(graphics5, var21, 0, var20, 0, 0, 0);
                    u_aoj_c[1].um_a_72(1);
                    if (var13 + u_i_bC == 1 && gameState == 6) {
                        if (!var2) {
                            screenCenterX2++;
                        } else {
                            u_aoj_c[1].um_a_72(3);
                        }
                    }

                    if (var2 && var13 + u_i_bC == 1 && gameState == 6 && u_i_bG == 1 && u_z_ar && um_i_353()) {
                        GameEngine.graphics.drawImage(u_aimage_b[3], 203, var12 + 12, 20);
                    }

                    if (var13 == u_i_bF) {
                        u_aoj_c[1].um_a_72(2 - (u_i_bH & 1));
                    }

                    GameEngine.graphics.setClip(10, 0, var10 - 20, DeviceConfig.screenHeight);
                    u_z_E = false;
                    if (var13 == u_i_bF && !u_z_B) {
                        u_z_E = true;
                    }

                    String text2 = GameEngine.um_b_243(ints[var13 + u_i_bC + screenCenterX2]);
                    int var24 = var10 - 20;
                    String text3 = text2;
                    int var26;
                    if (!u_z_C) {
                        var26 = 0;
                    } else if (text3 == null) {
                        var26 = 0;
                    } else {
                        if (u_z_E && (u_str_f == null || !text3.equals(u_str_f))) {
                            u_z_D = true;
                            u_str_f = text3;
                        }

                        AnimatedSprite sprite2 = u_aoj_c[1];
                        String text4 = text3;
                        sprite2.um_a_162(text4, null);
                        int textWidth = AnimatedSprite.textWidth;
                        if (AnimatedSprite.textWidth <= var24) {
                            var26 = 0;
                        } else {
                            int var30 = textWidth - var24 >> 1;
                            int var31 = var30 + 10;
                            if (!u_z_E) {
                                var26 = var31;
                            } else {
                                var21 = menuSprites[62].um_f_327(0);
                                if (gameState == 33) {
                                    var21 = menuSprites[62].um_f_327(2);
                                }

                                if (var21 > 20) {
                                    var21 -= 20;
                                }

                                if (u_z_D) {
                                    u_i_bI = textWidth;
                                    u_z_D = false;
                                }

                                if (u_i_bI < 0 || u_i_bI > textWidth + var21) {
                                    u_i_bI = textWidth + var21;
                                }

                                int var32;
                                var26 = var32 = var31 + (u_i_bI-- - textWidth);
                            }
                        }
                    }

                    int var33 = 0 + var26;
                    sprite = u_aoj_c[1];
                    graphics2 = GameEngine.graphics;
                    String text5 = GameEngine.um_b_243(ints[var13 + u_i_bC + screenCenterX2]);
                    int var35 = var33 + (var10 >> 1);
                    int var36 = var12 + 8 + (var5 - 3 >> 1);
                    var20 = var35;
                    String text6 = text5;
                    graphics5 = graphics2;
                    sprite.um_a_170(graphics5, text6, var20, var36, 3, true);
                }

                var12 += var5;
                GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            }
        }
    }

    private static int km_h_610() {
        int var0 = 0;
        if (gameState != 6) {
            return 0;
        }

        if (!InGamePromotion.um_a_64() && u_i_bC < 1 && u_i_bF + u_i_bC >= 1) {
            var0++;
        }

        return var0;
    }

    private static void km_G_28(int var0) {
        if (gameState == 6) {
            if (var0 == 0 && !InGamePromotion.um_a_64() && u_i_bC == 0) {
                u_i_bC++;
            }

            if (var0 == 1 && !InGamePromotion.um_a_64() && u_i_bC == 0) {
                u_i_bC--;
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
                u_astr_b[0] = GameEngine.um_b_243(174);
                u_astr_b[1] = numberBuffer.toString();
                return;
            case 2:
            case 3:
            default:
                byte var0 = 0;
                u_astr_b[0] = GameEngine.um_b_243(151 + raceEventType[var0]);
                u_astr_b[1] = "";
                return;
            case 4:
                formatTime(k_ai_e[k_as_a[0]], true, true, false);
                u_astr_b[0] = GameEngine.um_b_243(174);
                u_astr_b[1] = numberBuffer.toString();
                return;
            case 5:
                char var1 = GameEngine.um_b_243(176).toCharArray()[0];
                formatThousands(k_ai_f[k_as_a[0]], var1, false);
                u_astr_b[0] = GameEngine.um_b_243(175);
                u_astr_b[1] = numberBuffer.toString();
        }
    }

    private static void km_N_52(int var0) {
        if (var0 == 0) {
            u_i_bJ = 0;
            u_i_bK = 0;
            if (selectedEventCategory == 0) {
                um_l_378(2);
                um_m_385(0);
                k_as_a[0] = k_as_b[12];
                k_as_a[1] = 2;
            } else {
                um_l_378(1);
                um_m_385(0);
                k_as_a[0] = k_as_b[12];
                k_as_b[18] = 1;
            }

            setScreenTitle(31);
            um_c_285(1, 2);
            u_z_al = true;
            um_X_59();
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
            if (u_i_bJ != 0) {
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
            if (!(var2 = um_k_372(k_as_a[0]))) {
                um_e_321(0, k_as_a[0]);
            }

            int var3 = var2 ? 7 : 5;
            int var4 = var2 ? 7 : 5;
            um_c_285(var2 ? 1 : -1, 2);
            if ((handleMenuInputWithFlag(var1, var3, var4, false) || um_o_398(var1)) && var2) {
                byte var5 = 0;
                raceModeNames[0] = GameEngine.um_b_243(151 + raceEventType[var5]);
                var5 = 0;
                raceModeHints[0] = GameEngine.um_b_243(177 + raceEventType[var5]);
                isTutorialRace = true;
                if (selectedEventCategory == 0) {
                    um_a_78(2, 40);
                } else {
                    um_a_78(2, 41);
                }

                um_g_337(4);
            } else {
                if (raceTrackSlot[0] > eventsByType[selectedEventCategory][k_as_a[0]][0]) {
                    u_i_bK = -1;
                    if (raceTrackSlot[0] == eventsByType[selectedEventCategory].length - 1 && eventsByType[selectedEventCategory][k_as_a[0]][0] == 0) {
                        u_i_bK = 1;
                    }
                } else if (raceTrackSlot[0] < eventsByType[selectedEventCategory][k_as_a[0]][0]) {
                    u_i_bK = 1;
                    if (raceTrackSlot[0] == 0 && eventsByType[selectedEventCategory][k_as_a[0]][0] == eventsByType[selectedEventCategory].length - 1) {
                        u_i_bK = -1;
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
                raceTrackNames[0] = GameEngine.um_b_243(trackNameTextIds[raceTrackIndex[var6]][var1]);
                updateTrackInfoLines();
                um_g_338(milliToFixed(GameEngine.k_i_fe));
            }
        }

        if (var0 == 2) {
            if (u_i_bK != 0) {
                if (u_i_bK == -1) {
                    if ((u_i_bJ += 16) >= screenCenterX) {
                        u_i_bJ = 0;
                        u_i_bK = 0;
                    }
                } else if (u_i_bK == 1 && (u_i_bJ -= 16) <= -screenCenterX) {
                    u_i_bJ = 0;
                    u_i_bK = 0;
                }
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var10 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, screenCenterX2, var10, 0, 0, 0);
            byte var12 = 0;
            um_g_341(raceTrackIndex[var12], 161, 98, 10054707);
            var12 = 0;
            um_g_341(raceTrackIndex[var12], 160, 92, 0);
            var12 = 0;
            um_g_341(raceTrackIndex[var12], 160, 90, um_k_372(k_as_a[0]) ? 16711680 : 9803157);
            screenCenterX2 = menuSprites[6].um_a_67(1);
            var10 = u_i_D / 2 % screenCenterX2;
            sprite = menuSprites[6];
            Graphics graphics2 = GameEngine.graphics;
            screenCenterX2 = um_o_395() && u_i_ep == 1 ? var10 : 0;
            graphics = graphics2;
            sprite.um_a_168(graphics, 1, screenCenterX2, 305, 75, 0, 0, 0);
            sprite = menuSprites[6];
            graphics2 = GameEngine.graphics;
            screenCenterX2 = um_o_395() && u_i_ep == 0 ? var10 : 0;
            graphics = graphics2;
            sprite.um_a_168(graphics, 0, screenCenterX2, 15, 75, 0, 0, 0);
            if (k_i_t > 1) {
                sprite = menuSprites[6];
                graphics2 = GameEngine.graphics;
                screenCenterX2 = um_o_395() && u_i_ep == 3 ? var10 : 0;
                graphics = graphics2;
                sprite.um_a_168(graphics, 1, screenCenterX2, 305, 185, 0, 0, 0);
                sprite = menuSprites[6];
                graphics2 = GameEngine.graphics;
                screenCenterX2 = um_o_395() && u_i_ep == 2 ? var10 : 0;
                graphics = graphics2;
                sprite.um_a_168(graphics, 0, screenCenterX2, 15, 185, 0, 0, 0);
            }

            if (!um_k_372(k_as_a[0])) {
                drawTableItemDescription(0, k_as_a[0]);
            }

            var0 = eventsByType[selectedEventCategory].length;
            var12 = 0;
            byte var14;
            screenCenterX2 = ((var14 = raceTrackIndex[var12]) - 1 + var0) % var0;
            var10 = (var14 + 1 + var0) % var0;
            int var15 = (screenCenterX2 - 1 + var0) % var0;
            var0 = (var10 + 1 + var0) % var0;
            int var16 = u_aoj_c[0].um_d_297();
            GameEngine.setTranslucentFillColor(-1157627904);
            u_aoj_c[1].um_a_72(3);
            u_aoj_c[2].um_a_72(1);
            if (selectedEventCategory != 0) {
                if (selectedEventCategory != 1 && selectedEventCategory != 4 && selectedEventCategory != 5) {
                    sprite = u_aoj_c[2];
                    String text = u_astr_b[0];
                    int var18 = screenCenterX + -4;
                    String text2 = text;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_170(graphics3, text2, var18, 187, 17, true);
                } else {
                    sprite = u_aoj_c[2];
                    String text3 = u_astr_b[0] + " " + u_astr_b[1];
                    int var22 = screenCenterX + -4;
                    String text4 = text3;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.um_a_170(graphics4, text4, var22, 187, 17, true);
                }
            } else {
                u_aoj_c[1].um_a_72(3);
                sprite = u_aoj_c[1];
                graphics2 = GameEngine.graphics;
                String text5 = GameEngine.um_b_243(50) + (k_as_a[1] + 1);
                int var26 = screenCenterX + -4;
                int var27 = 185 - (var16 >> 1);
                int var28 = var26;
                String text6 = text5;
                Graphics g = graphics2;
                sprite.um_a_170(g, text6, var28, var27, 17, true);
            }

            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 33, DeviceConfig.screenWidth, 22);
            sprite = u_aoj_c[1];
            var12 = 0;
            String text7 = raceTrackNames[var12];
            int var32 = screenCenterX + -4;
            String text8 = text7;
            Graphics graphics5 = GameEngine.graphics;
            sprite.um_a_170(graphics5, text8, var32, 34, 17, true);
            int var35 = ((um_k_372(var15)) ? 1 : 0);
            boolean var36 = um_k_372(screenCenterX2);
            boolean var37 = um_k_372(var14);
            boolean var38 = um_k_372(var10);
            int var39 = ((um_k_372(var0)) ? 1 : 0);
            if (u_i_bJ == 0) {
                if (!var36) {
                    sprite = menuSprites[9];
                    var39 = KIfc_m.k_i_p + 96;
                    var35 = screenCenterX2;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.um_a_167(graphics6, var35, var39, 120, 0, 0, 0);
                }

                if (!var37) {
                    sprite = menuSprites[9];
                    var39 = KIfc_m.k_i_q + 96;
                    byte var41 = var14;
                    Graphics graphics7 = GameEngine.graphics;
                    sprite.um_a_167(graphics7, var41, var39, 120, 0, 0, 0);
                }

                if (!var38) {
                    sprite = menuSprites[9];
                    var39 = KIfc_m.k_i_r + 96;
                    var35 = var10;
                    Graphics graphics8 = GameEngine.graphics;
                    sprite.um_a_167(graphics8, var35, var39, 120, 0, 0, 0);
                }

                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 118, DeviceConfig.screenWidth, 52);
                if (var36) {
                    sprite = menuSprites[9];
                    var35 = KIfc_m.k_i_p + 96;
                    var15 = screenCenterX2;
                    Graphics graphics9 = GameEngine.graphics;
                    sprite.um_a_167(graphics9, var15, var35, 120, 0, 0, 0);
                }

                if (var37) {
                    sprite = menuSprites[9];
                    var15 = KIfc_m.k_i_q + 96;
                    byte var45 = var14;
                    graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, var45, var15, 120, 0, 0, 0);
                }

                if (var38) {
                    sprite = menuSprites[9];
                    int var46 = KIfc_m.k_i_r + 96;
                    screenCenterX2 = var10;
                    graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, screenCenterX2, var46, 120, 0, 0, 0);
                }
            } else {
                if (u_i_bK == -1) {
                    if (!var36) {
                        sprite = menuSprites[9];
                        int var47 = -208 + u_i_bJ;
                        int var48 = screenCenterX2;
                        Graphics graphics10 = GameEngine.graphics;
                        sprite.um_a_167(graphics10, var48, var47, 120, 0, 0, 0);
                    }

                    if (!var37) {
                        sprite = menuSprites[9];
                        int var50 = KIfc_m.k_i_p + 96 + u_i_bJ;
                        byte var51 = var14;
                        Graphics graphics11 = GameEngine.graphics;
                        sprite.um_a_167(graphics11, var51, var50, 120, 0, 0, 0);
                    }

                    if (!var38) {
                        sprite = menuSprites[9];
                        int var53 = KIfc_m.k_i_q + 96 + u_i_bJ;
                        int var54 = var10;
                        Graphics graphics12 = GameEngine.graphics;
                        sprite.um_a_167(graphics12, var54, var53, 120, 0, 0, 0);
                    }

                    if ((var39 == 0)) {
                        sprite = menuSprites[9];
                        int var56 = KIfc_m.k_i_r + 96 + u_i_bJ;
                        int var57 = var0;
                        Graphics graphics13 = GameEngine.graphics;
                        sprite.um_a_167(graphics13, var57, var56, 120, 0, 0, 0);
                    }
                } else if (u_i_bK == 1) {
                    if ((var35 == 0)) {
                        sprite = menuSprites[9];
                        int var59 = KIfc_m.k_i_p + 96 + u_i_bJ;
                        int var60 = var15;
                        Graphics graphics14 = GameEngine.graphics;
                        sprite.um_a_167(graphics14, var60, var59, 120, 0, 0, 0);
                    }

                    if (!var36) {
                        sprite = menuSprites[9];
                        int var62 = KIfc_m.k_i_q + 96 + u_i_bJ;
                        int var63 = screenCenterX2;
                        Graphics graphics15 = GameEngine.graphics;
                        sprite.um_a_167(graphics15, var63, var62, 120, 0, 0, 0);
                    }

                    if (!var37) {
                        sprite = menuSprites[9];
                        int var65 = KIfc_m.k_i_r + 96 + u_i_bJ;
                        byte var66 = var14;
                        Graphics graphics16 = GameEngine.graphics;
                        sprite.um_a_167(graphics16, var66, var65, 120, 0, 0, 0);
                    }

                    if (!var38) {
                        sprite = menuSprites[9];
                        int var68 = KIfc_m.k_i_s + 96 + u_i_bJ;
                        int var69 = var10;
                        Graphics graphics17 = GameEngine.graphics;
                        sprite.um_a_167(graphics17, var69, var68, 120, 0, 0, 0);
                    }
                }

                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 118, DeviceConfig.screenWidth, 52);
                if (u_i_bK == -1) {
                    if (var36) {
                        sprite = menuSprites[9];
                        int var71 = -208 + u_i_bJ;
                        int var72 = screenCenterX2;
                        Graphics graphics18 = GameEngine.graphics;
                        sprite.um_a_167(graphics18, var72, var71, 120, 0, 0, 0);
                    }

                    if (var37) {
                        sprite = menuSprites[9];
                        int var74 = KIfc_m.k_i_p + 96 + u_i_bJ;
                        byte var75 = var14;
                        Graphics graphics19 = GameEngine.graphics;
                        sprite.um_a_167(graphics19, var75, var74, 120, 0, 0, 0);
                    }

                    if (var38) {
                        sprite = menuSprites[9];
                        int var77 = KIfc_m.k_i_q + 96 + u_i_bJ;
                        int var78 = var10;
                        Graphics graphics20 = GameEngine.graphics;
                        sprite.um_a_167(graphics20, var78, var77, 120, 0, 0, 0);
                    }

                    if (((var39) != 0)) {
                        sprite = menuSprites[9];
                        int var80 = KIfc_m.k_i_r + 96 + u_i_bJ;
                        int var81 = var0;
                        Graphics graphics21 = GameEngine.graphics;
                        sprite.um_a_167(graphics21, var81, var80, 120, 0, 0, 0);
                    }
                } else if (u_i_bK == 1) {
                    if (((var35) != 0)) {
                        sprite = menuSprites[9];
                        int var83 = KIfc_m.k_i_p + 96 + u_i_bJ;
                        int var84 = var15;
                        Graphics graphics22 = GameEngine.graphics;
                        sprite.um_a_167(graphics22, var84, var83, 120, 0, 0, 0);
                    }

                    if (var36) {
                        sprite = menuSprites[9];
                        int var86 = KIfc_m.k_i_q + 96 + u_i_bJ;
                        int var87 = screenCenterX2;
                        Graphics graphics23 = GameEngine.graphics;
                        sprite.um_a_167(graphics23, var87, var86, 120, 0, 0, 0);
                    }

                    if (var37) {
                        sprite = menuSprites[9];
                        int var89 = KIfc_m.k_i_r + 96 + u_i_bJ;
                        byte var90 = var14;
                        Graphics graphics24 = GameEngine.graphics;
                        sprite.um_a_167(graphics24, var90, var89, 120, 0, 0, 0);
                    }

                    if (var38) {
                        sprite = menuSprites[9];
                        int var92 = KIfc_m.k_i_s + 96 + u_i_bJ;
                        int var93 = var10;
                        Graphics graphics25 = GameEngine.graphics;
                        sprite.um_a_167(graphics25, var93, var92, 120, 0, 0, 0);
                    }
                }
            }

            if (um_i_353() && um_k_372(k_as_a[0])) {
                sprite = u_aoj_c[2];
                graphics2 = GameEngine.graphics;
                text7 = GameEngine.um_b_243(22);
                int var95 = DeviceConfig.screenWidth >> 1;
                int var96 = DeviceConfig.screenHeight - 35;
                int var97 = var95;
                String text9 = text7;
                Graphics g2 = graphics2;
                sprite.um_a_170(g2, text9, var97, var96, 3, true);
            }
        }
    }

    private static void um_A_1() {
        int var0 = um_i_351();
        GameEngine.setTranslucentFillColor(-872415232);
        int var1 = ((um_j_364(k_i_s)) ? 1 : 0);

        for (int var2 = 0; var2 < var0; var2++) {
            int var3 = 30 + var2 % 3 * 56;
            int var4 = 40 + var2 / 3 * 45;
            if (var2 == k_i_s) {
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(var3 - 2, var4 - 2, 32, 32);
                GameEngine.graphics.setColor(16711680);
                GameEngine.graphics.fillRect(var3 + 7, var4 + 7, 32, 32);
            }

            if (var2 != u_i_bQ || (var1 == 0)) {
                AnimatedSprite sprite = menuSprites[60];
                int var6 = var4;
                int var7 = var3;
                int var8 = var2;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_167(graphics, var8, var7, var6, 0, 0, 0);
            }

            if (!um_j_364(var2)) {
                GameEngine.setTranslucentFillColor(-1879048192);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var3 + 2, var4 + 2, 32, 32);
            }
        }

        int var10 = 30 + u_i_bQ % 3 * 56;
        int var11 = 40 + u_i_bQ / 3 * 45;
        if (((var1) != 0)) {
            switch (u_b_b) {
                case 1:
                case 2:
                    AnimatedSprite sprite2 = menuSprites[60];
                    int var13 = var11;
                    int var14 = var10;
                    var11 = u_i_bQ;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_167(graphics2, var11, var14, var13, 0, 0, 0);
                    break;
                case 3:
                case 4:
                    AnimatedSprite sprite3 = menuSprites[60];
                    int var17 = u_i_bQ + var0;
                    int var18 = var10 - 10;
                    int var19 = var11 - 8;
                    int var20 = var18;
                    var11 = var17;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite3.um_a_167(graphics3, var11, var20, var19, 0, 0, 0);
                    break;
                case 5:
                case 6:
                    AnimatedSprite sprite4 = menuSprites[60];
                    int var23 = u_i_bQ + var0;
                    int var24 = var10 - 6;
                    int var25 = var11 - 8;
                    int var26 = var24;
                    var11 = var23;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite4.um_a_167(graphics4, var11, var26, var25, 0, 0, 0);
                    break;
                default:
                    AnimatedSprite sprite5 = menuSprites[60];
                    int var29 = u_i_bQ + var0;
                    int var30 = var10 - 8;
                    int var31 = var11 - 8;
                    int var32 = var30;
                    var11 = var29;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite5.um_a_167(graphics5, var11, var32, var31, 0, 0, 0);
            }
        }

        String text = GameEngine.um_b_243(getDriverNameTextId(u_i_bP));
        u_str_g = GameEngine.um_b_243(getDriverNameTextId(u_i_bQ));
        AnimatedSprite sprite6 = u_aoj_c[0];
        String text2 = text;
        sprite6.um_a_162(text2, null);
        menuSprites[7].um_g_336(1);
        menuSprites[7].um_f_327(1);
        sprite6 = menuSprites[7];
        int var37 = DeviceConfig.screenWidth + 20;
        Graphics graphics6 = GameEngine.graphics;
        sprite6.um_a_167(graphics6, 1, var37, 40, 1, 0, 0);
        u_aoj_c[1].um_a_72(1);
        sprite6 = u_aoj_c[1];
        Graphics graphics7 = GameEngine.graphics;
        var37 = DeviceConfig.screenWidth - (menuSprites[7].um_f_327(1) >> 1) + 20;
        String text3 = text;
        Graphics g = graphics7;
        sprite6.um_a_170(g, text3, var37, 42, 17, true);
        if (u_i_bJ == 0) {
            u_b_b = 0;
            var37 = getDriverPortraitSpriteId(u_i_bQ);
            menuSprites[var37].um_a_72(((var1) != 0) ? 0 : 1);
            sprite6 = menuSprites[var37];
            Graphics graphics8 = GameEngine.graphics;
            sprite6.um_a_167(graphics8, 0, 200, 170, 0, 0, 0);
        } else {
            u_b_b++;
            var37 = u_i_bK * DeviceConfig.screenWidth * (300 - u_i_bJ) / 300;
            var0 = u_i_bK * (DeviceConfig.screenWidth >> 4) * u_i_bJ / 300;
            menuSprites[getDriverPortraitSpriteId(u_i_bP)].um_a_72(um_j_364(u_i_bP) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(u_i_bP)];
            var37 = 200 - var37;
            Graphics graphics9 = GameEngine.graphics;
            sprite6.um_a_167(graphics9, 0, var37, 170, 0, 0, 0);
            menuSprites[getDriverPortraitSpriteId(u_i_bQ)].um_a_72(((var1) != 0) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(u_i_bQ)];
            var10 = var0 + 200;
            Graphics graphics10 = GameEngine.graphics;
            sprite6.um_a_167(graphics10, 0, var10, 170, 0, 0, 0);
        }

        GameEngine.um_a_92(85, 146, 88, 112, 0, -16777216, 8);
        short var45 = 165;
        int var46 = 65;
        u_aoj_c[2].um_a_72(1);
        sprite6 = u_aoj_c[2];
        graphics7 = GameEngine.graphics;
        String text4 = GameEngine.um_b_243(189);
        Graphics g2 = graphics7;
        sprite6.um_a_170(g2, text4, 65, 165, 40, true);
        sprite6 = u_aoj_c[2];
        graphics7 = GameEngine.graphics;
        String text5 = GameEngine.um_b_243(187);
        Graphics g3 = graphics7;
        sprite6.um_a_170(g3, text5, 65, 185, 40, true);
        sprite6 = u_aoj_c[2];
        graphics7 = GameEngine.graphics;
        String text6 = GameEngine.um_b_243(188);
        Graphics g4 = graphics7;
        sprite6.um_a_170(g4, text6, 65, 205, 40, true);
        var46 = u_i_bQ * 3;
        var1 = u_ai_ax[var46] * 46 / 9 * (300 - u_i_bJ) / 300;
        var10 = u_ai_ax[var46 + 1] * 46 / 9 * (300 - u_i_bJ) / 300;
        var11 = u_ai_ax[var46 + 2] * 46 / 9 * (300 - u_i_bJ) / 300;
        sprite6 = menuSprites[7];
        Graphics graphics11 = GameEngine.graphics;
        sprite6.um_a_167(graphics11, 2, 70, 153, 0, 0, 0);
        sprite6 = menuSprites[7];
        graphics11 = GameEngine.graphics;
        sprite6.um_a_167(graphics11, 2, 70, 173, 0, 0, 0);
        sprite6 = menuSprites[7];
        graphics11 = GameEngine.graphics;
        sprite6.um_a_167(graphics11, 2, 70, 193, 0, 0, 0);
        GameEngine.graphics.setClip(70, 153, var1, 12);
        sprite6 = menuSprites[7];
        int var54 = 3 + (u_ai_ax[var46] >= 5 ? 1 : 0);
        graphics11 = GameEngine.graphics;
        sprite6.um_a_167(graphics11, var54, 70, 153, 0, 0, 0);
        GameEngine.graphics.setClip(70, 173, var10, 12);
        sprite6 = menuSprites[7];
        int var55 = 3 + (u_ai_ax[var46 + 1] >= 5 ? 1 : 0);
        Graphics graphics12 = GameEngine.graphics;
        sprite6.um_a_167(graphics12, var55, 70, 173, 0, 0, 0);
        GameEngine.graphics.setClip(70, 193, var11, 12);
        sprite6 = menuSprites[7];
        int var57 = 3 + (u_ai_ax[var46 + 2] >= 5 ? 1 : 0);
        Graphics graphics13 = GameEngine.graphics;
        sprite6.um_a_167(graphics13, var57, 70, 193, 0, 0, 0);
        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        sprite6 = menuSprites[7];
        int var59 = var1 + 70;
        Graphics graphics14 = GameEngine.graphics;
        sprite6.um_a_167(graphics14, 5, var59, 153, 0, 0, 0);
        sprite6 = menuSprites[7];
        int var61 = var10 + 70;
        Graphics graphics15 = GameEngine.graphics;
        sprite6.um_a_167(graphics15, 5, var61, 173, 0, 0, 0);
        sprite6 = menuSprites[7];
        int var63 = var11 + 70;
        Graphics graphics16 = GameEngine.graphics;
        sprite6.um_a_167(graphics16, 5, var63, 193, 0, 0, 0);
    }

    private static boolean um_h_347(int var0) {
        boolean var1 = false;
        switch (gameState) {
            case 6:
            case 15:
            case 17:
            case 33:
                if (k_i_s < 0) {
                    k_i_s = 0;
                }

                if (k_i_s > u_i_bD) {
                    k_i_s = u_i_bD;
                }

                if (var0 == 0 && k_i_s <= 1) {
                    if (u_i_bC > -1) {
                        u_i_bC--;
                        k_i_s = 1;
                    } else {
                        u_i_bC = k_i_t - u_i_bD - 1;
                        k_i_s = u_i_bD;
                    }

                    var1 = true;
                }

                if (var0 == 1 && k_i_s >= u_i_bD) {
                    if (u_i_bC < k_i_t - u_i_bD - 1) {
                        u_i_bC++;
                        k_i_s = u_i_bD;
                    } else {
                        u_i_bC = -1;
                        k_i_s = 1;
                    }

                    var1 = true;
                }
            default:
                return var1;
        }
    }

    private static boolean um_k_369() {
        int var0 = k_i_t;
        if (k_i_s == 0) {
            u_i_bH = 0;
            if (u_i_bC > -1) {
                u_i_bC--;
                km_G_28(1);
            } else {
                u_i_bC = var0 - u_i_bD - 1;
            }

            u_z_B = false;
            k_i_s = u_i_bF;
            return true;
        } else if (k_i_s == u_i_bE - 1) {
            u_i_bH = 0;
            if (u_i_bC < var0 - u_i_bD - 1) {
                u_i_bC++;
                km_G_28(0);
            } else {
                u_i_bC = -1;
            }

            u_z_B = false;
            k_i_s = u_i_bF;
            return true;
        } else {
            boolean var1;
            if (u_i_bF <= -1) {
                u_z_B = false;
                var1 = false;
            } else if (k_i_s < 0) {
                u_z_B = false;
                var1 = false;
            } else {
                k_i_s = u_i_bF;
                var1 = true;
            }

            return !var1;
        }
    }

    private static void um_t_419(int var0) {
        if (var0 == 0) {
            um_l_378(3);
            um_m_385(k_as_b[18]);
            setScreenTitle(46);
            um_c_285(1, 2);
            um_a_205(u_ai_N);
            u_z_al = true;
            k_i_s = -1;
        }

        if (var0 == 3) {
            k_as_b[18] = (short)k_i_s;
        }

        if (var0 == 1) {
            int var1;
            int var2 = (((var1 = ((um_l_379(k_i_s)) ? 1 : 0)) != 0)) ? 7 : 5;
            int var3 = ((var1) != 0) ? 7 : 5;
            um_c_285(((var1) != 0) ? 1 : -1, 2);
            var1 = (byte)3;
            var1 = 3;
            Object obj = null;
            obj = new int[var1][4];
            var1--;

            while (var1 >= 0) {
                int var5 = 27 + var1 * 24 + var1 * 74;
                int var6 = 35 + var1 * 5;
                int var7 = menuSprites[10].um_f_327(var1);
                int var8 = menuSprites[10].um_g_336(var1);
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
                            u_z_al = true;
                        }

                        if (um_a_206(ints[var11])) {
                            u_z_z = true;
                            k_i_s = var11;
                            u_z_al = true;
                            var9 = true;
                            break label92;
                        }
                    }
                }

                var9 = false;
            }

            boolean var12 = var9;
            if (!um_l_379(k_i_s)) {
                var12 = false;
            }

            if ((handleMenuInputWithFlag(1, var2, var3, true) || var12) && u_ai_M[k_i_s] != -1) {
                um_g_337(u_ai_M[k_i_s]);
            }

            if (GameEngine.isKeyJustPressed(19)) {
                um_l_375();
                um_l_375();
                um_g_337(17);
            }

            um_x_430();
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var15 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, screenCenterX2, var15, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            var15 = u_i_cv + -40;
            screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 6, screenCenterX2, var15, 0, 0, 0);

            for (int var17 = 2; var17 >= 0; var17--) {
                if (um_l_379(var17)) {
                    menuSprites[10].um_a_72(0);
                } else {
                    menuSprites[10].um_a_72(1);
                }

                int var18 = 27 + var17 * 24 + var17 * 74;
                screenCenterX2 = 35 + var17 * 5;
                sprite = menuSprites[10];
                int var19 = screenCenterX2;
                int var20 = var18;
                int var21 = var17;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_167(graphics2, var21, var20, var19, 0, 0, 0);
                if (var17 == k_i_s) {
                    sprite = menuSprites[10];
                    int var23 = 3 + u_i_D % 6;
                    var21 = screenCenterX2;
                    int var24 = var18;
                    var15 = var23;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_167(graphics3, var15, var24, var21, 0, 0, 0);
                }
            }

            if (!um_l_379(k_i_s)) {
                um_w_427();
            }
        }
    }

    private static void um_b_261(int var0, boolean param1) { int var1 = param1 ? 1 : 0;
        selectedEventCategory = 0;
        um_X_59();
        RaceEffects.releaseEffects();
        raceTrackSlot[0] = (byte)var0;
        raceTrackIndex[0] = (byte)var0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        if (((var1) != 0)) {
            raceModeNames[0] = GameEngine.um_b_243(199);
        } else {
            var1 = 0;
            raceModeNames[0] = GameEngine.um_b_243(151 + raceEventType[var1]);
        }

        var1 = 0;
        raceModeHints[0] = GameEngine.um_b_243(177 + raceEventType[var1]);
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
        raceTrackNames[0] = GameEngine.um_b_243(trackNameTextIds[raceTrackIndex[var1]][var0]);
        GameEngine.um_b_243(174);
        u_str_h = GameEngine.um_b_243(263 + GameEngine.randomRange(0, 7));
    }

    private static void km_S_67(int var0) {
        if (var0 == 0) {
            um_l_378(1);

            for (int var1 = 0; var1 < u_ai_Q.length; var1++) {
                u_ai_Q[var1] = 0;
                u_ai_P[var1] = 0;
            }

            u_z_H = false;
            um_m_385(0);
            k_as_a[0] = k_as_b[16];
            setScreenTitle(199);
            um_c_285(1, 2);
            setItemDescriptionTable(u_aai_f);
            um_u_420();
            u_z_al = true;
            u_i_bO = k_as_b[16];
            u_i_bN = 100;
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
                    boolean var3 = um_d_306(k_as_a[0], k_as_b[18]);
                    um_e_321(0, k_as_a[0]);
                    um_g_338(milliToFixed(GameEngine.k_i_fe));
                    um_c_285(var3 ? 1 : -1, 2);
                    int var4 = var3 ? 7 : 5;
                    int var5 = var3 ? 7 : 5;
                    if ((u_i_bN += 30) >= 100) {
                        if (u_z_B) {
                            u_z_G = true;
                            u_i_bL = 0;
                            um_b_261(u_aai_g[k_as_a[0]][u_i_bL], u_z_G);
                            if (selectedEventCategory == 0) {
                                um_a_78(2, 40);
                            } else {
                                um_a_78(2, 41);
                            }

                            um_g_337(4);
                        } else {
                            u_i_bO = k_as_a[0];
                        }
                    }

                    if (handleMenuInputWithFlag(var2, var4, var5, false) || um_o_398(var2) && var3) {
                        u_z_B = true;
                    }
            }
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var8 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, screenCenterX2, var8, 0, 0, 0);
            screenCenterX2 = u_i_bO;
            int var10 = ((var8 = cupMedalFlags[screenCenterX2] >> k_as_b[18] * 3) & 1) + ((var8 & 2) >> 1) + ((var8 & 4) >> 2);
            var0 = (DeviceConfig.screenWidth >> 1) - (var10 * 14 + (var10 - 1) * 5 >> 1);

            for (int var11 = 0; var11 < var10; var11++) {
                if ((var8 & 4) != 0) {
                    sprite = menuSprites[13];
                    int var12 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite.um_a_167(graphics2, 2, var12, 130, 0, 0, 0);
                    var8 &= -5;
                } else if ((var8 & 2) != 0) {
                    sprite = menuSprites[13];
                    int var14 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_167(graphics3, 1, var14, 130, 0, 0, 0);
                    var8 &= -3;
                } else if ((var8 & 1) != 0) {
                    sprite = menuSprites[13];
                    int var16 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.um_a_167(graphics4, 0, var16, 130, 0, 0, 0);
                    var8 &= -2;
                }
            }

            if (var10 == 0) {
                menuSprites[9].um_a_72(1);
            }

            sprite = menuSprites[9];
            int var18 = screenCenterX2 + 6;
            int var19 = DeviceConfig.screenWidth >> 1;
            var8 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, var8, var19, 130, 0, 0, 0);
            if (var10 == 0) {
                menuSprites[9].um_a_72(0);
            }

            int var20 = menuSprites[6].um_a_67(1);
            var0 = u_i_D / 2 % var20;
            sprite = menuSprites[6];
            Graphics graphics5 = GameEngine.graphics;
            var10 = um_o_395() && u_i_ep == 1 ? var0 : 0;
            Graphics g = graphics5;
            sprite.um_a_168(g, 1, var10, 305, 125, 0, 0, 0);
            sprite = menuSprites[6];
            graphics5 = GameEngine.graphics;
            var8 = um_o_395() && u_i_ep == 0 ? var0 : 0;
            graphics = graphics5;
            sprite.um_a_168(graphics, 0, var8, 15, 125, 0, 0, 0);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 33, DeviceConfig.screenWidth, 22);
            sprite = u_aoj_c[1];
            graphics5 = GameEngine.graphics;
            String text = GameEngine.um_b_243(u_ai_O[u_i_bO]);
            var10 = screenCenterX + -4;
            String text2 = text;
            graphics = graphics5;
            sprite.um_a_170(graphics, text2, var10, 34, 17, true);
            var0 = (var0 = DeviceConfig.screenWidth >> 1) - 48;
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][0];
            var19 = var0 - 96;
            var10 = var18;
            Graphics graphics6 = GameEngine.graphics;
            sprite.um_a_167(graphics6, var10, var19, 149, 0, 0, 0);
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][1];
            var19 = var0;
            var10 = var18;
            Graphics graphics7 = GameEngine.graphics;
            sprite.um_a_167(graphics7, var10, var19, 149, 0, 0, 0);
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][2];
            var8 = var0 + 96;
            screenCenterX2 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, screenCenterX2, var8, 149, 0, 0, 0);
            int screenHeight2 = DeviceConfig.screenHeight;
            var0 = DeviceConfig.screenWidth;
            GameEngine.um_b_270(GameEngine.graphics, 0, 0, var0, screenHeight2);
            boolean var28;
            if (!(var28 = um_d_306(k_as_a[0], k_as_a[18]))) {
                sprite = menuSprites[59];
                var8 = screenCenterX;
                Graphics graphics8 = GameEngine.graphics;
                sprite.um_a_167(graphics8, 0, var8, 105, 0, 0, 0);
                drawTableItemDescription(0, k_as_a[0]);
            }

            short var30 = k_as_b[18];
            int var31 = u_i_bO;
            if ((newCupFlags & 1 << var31 + var30 * u_ai_O.length) != 0 && um_i_353()) {
                Image image = u_aimage_b[3];
                screenCenterX2 = KIfc_r.k_i_fk;
                Image image2 = image;
                GameEngine.um_a_173(GameEngine.graphics, image2, screenCenterX2, 93, 20);
            }

            if (um_i_353() && var28) {
                sprite = u_aoj_c[2];
                graphics5 = GameEngine.graphics;
                String text3 = GameEngine.um_b_243(22);
                int var35 = DeviceConfig.screenWidth >> 1;
                int var36 = DeviceConfig.screenHeight - 35;
                var10 = var35;
                String text4 = text3;
                Graphics g2 = graphics5;
                sprite.um_a_170(g2, text4, var10, var36, 3, true);
            }

            if (var28) {
                um_o_398(1);
            }
        }
    }

    private static void km_T_70(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 2;
            if (um_l_379(3)) {
                var1 = 3;
            }

            um_l_378(var1);
            um_m_385(k_as_b[30]);
            setScreenTitle(33);
            um_c_285(1, 2);
            u_z_al = true;
            u_z_z = false;
        }

        if (var0 == 3) {
            saveGameData();
        }

        if (var0 == 1 && um_a_107(1, 7, 7, false, k_i_s == 0, false)) {
            switch (k_i_s) {
                case 0:
                    boolean var2;
                    if (!(k_z_g = var2 = !k_z_g)) {
                        showOnDisplay();
                    } else {
                        boolean var3 = false;
                        byte var4 = 9;
                        var2 = false;
                        km_a_148(0, var4, var3, 0);
                    }
                    break;
                case 1:
                    km_a_148(0, 25, false, 0);
                    boolean var5;
                    if (isVibrationEnabled = var5 = !isVibrationEnabled) {
                        GameEngine.um_c_282(100);
                    }
                    break;
                case 2:
                    km_a_148(0, 25, false, 0);
                    um_g_337(10);
            }
        }

        if (var0 == 2 && u_z_al) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var8 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, screenCenterX2, var8, 0, 0, 0);
            int[] ints = new int[4];
            menuSprites[2].um_a_114(0, 0, ints, 0);
            var0 = DeviceConfig.screenWidth >> 1;
            int var11 = u_ai_S.length - 1;
            if (um_l_379(3)) {
                var11 = u_ai_S.length;
            }

            var8 = menuSprites[62].um_g_336(3);
            screenCenterX2 = 0 - (var8 >> 1);
            screenCenterX2 += 8;
            var8 += 3;
            int var12 = menuSprites[62].um_f_327(3);
            screenCenterX2 += DeviceConfig.screenHeight - var8 * var11 >> 1;

            for (int var13 = 0; var13 < var11; var13++) {
                u_aoj_c[0].um_a_72(1);
                if (var13 == k_i_s && u_z_z) {
                    sprite = menuSprites[62];
                    int var14 = var0 - (var12 >> 1);
                    int var15 = screenCenterX2 + var8 * var13;
                    int var16 = var14;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite.um_a_167(graphics2, 2, var16, var15, 0, 0, 0);
                    u_aoj_c[0].um_a_72(2);
                } else {
                    sprite = menuSprites[62];
                    int var18 = var0 - (var12 >> 1);
                    int var19 = screenCenterX2 + var8 * var13;
                    int var20 = var18;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_167(graphics3, 3, var20, var19, 0, 0, 0);
                }

                sprite = u_aoj_c[0];
                Graphics graphics4 = GameEngine.graphics;
                String text = GameEngine.um_b_243(u_ai_S[var13]);
                int var24 = var0 - (var13 == 2 ? 0 : var12 >> 3);
                int var25 = screenCenterX2 + var13 * var8 + (var8 - 3 >> 1);
                int var26 = var24;
                String text2 = text;
                Graphics g = graphics4;
                sprite.um_a_170(g, text2, var26, var25, 3, true);
                switch (var13) {
                    case 0:
                        sprite = u_aoj_c[0];
                        graphics4 = GameEngine.graphics;
                        text = GameEngine.um_b_243(k_z_g ? 19 : 20);
                        var24 = var0 + (var12 >> 2) + (var12 >> 4);
                        var25 = screenCenterX2 + var13 * var8 + (var8 - 3 >> 1);
                        var26 = var24;
                        text2 = text;
                        g = graphics4;
                        sprite.um_a_170(g, text2, var26, var25, 3, true);
                        break;
                    case 1:
                        sprite = u_aoj_c[0];
                        graphics4 = GameEngine.graphics;
                        text = GameEngine.um_b_243(isVibrationEnabled ? 19 : 20);
                        var24 = var0 + (var12 >> 2) + (var12 >> 4);
                        var25 = screenCenterX2 + var13 * var8 + (var8 - 3 >> 1);
                        var26 = var24;
                        text2 = text;
                        g = graphics4;
                        sprite.um_a_170(g, text2, var26, var25, 3, true);
                }
            }
        }
    }

    private static void stateAbout(int var0) {
        if (var0 == 0) {
            um_l_378(1);
            um_m_385(0);
            setScreenTitle(82);
            um_c_285(-1, 2);
            u_z_al = true;
            u_i_bS = 40 + AboutLayout.TEXT_AREA_HEIGHT;
            u_i_bT = 215;
            if ((u_str_i = GloftSORA.instance.getAppProperty("MIDlet-Version")) == null || u_str_i.length() == 0) {
                u_str_i = "0.0.0";
            }
        }

        if (var0 == 1 && !um_a_82(1, 5, 5)) {
            u_i_bS -= 2;
            if (GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14)) {
                u_i_bS -= 2;
            }
        }

        int var1;
        if (var0 == 2 && ((var1 = ((u_z_al | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, 0, 0, 0, 0, 0);
            drawTitleBar();
            GameEngine.setTranslucentFillColor(-1442840576);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, screenWidth, 0 + screenBottom - 64);
            sprite = menuSprites[7];
            int var4 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, screenCenterX2, var4, 0, 0, 0);
            var1 = u_i_bS;
            int var6 = u_i_bT;
            screenCenterX2 = 0;
            um_e_323(0, 40, DeviceConfig.screenWidth, AboutLayout.TEXT_AREA_HEIGHT);

            while (var1 <= 40 + AboutLayout.TEXT_AREA_HEIGHT && var6 <= 261) {
                String text;
                int var8;
                if (var6 == 216) {
                    var8 = 0;
                    numberBuffer.delete(0, numberBuffer.length());
                    numberBuffer.append(GameEngine.um_b_243(var6));
                    numberBuffer.append(' ');
                    numberBuffer.append(u_str_i);
                    text = numberBuffer.toString();
                    sprite = u_aoj_c[2];
                    String text2 = text;
                    sprite.um_a_162(text2, null);
                } else {
                    var8 = 3;
                    String text3;
                    int var11;
                    if ((var11 = (text3 = GameEngine.um_b_243(var6)).indexOf(94)) != -1) {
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

                    sprite = u_aoj_c[2];
                    String text4 = text;
                    sprite.um_a_162(text4, null);
                }

                u_aoj_c[2].um_a_72(var8);
                short[] shorts = u_aoj_c[2].um_a_153(text, 218);
                sprite = u_aoj_c[2];
                int var16 = DeviceConfig.screenWidth >> 1;
                int var17 = var1;
                int var18 = var16;
                short[] shorts2 = shorts;
                String text5 = text;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_171(graphics2, text5, shorts2, var18, var17, 0, -1, 17, -1);
                sprite = u_aoj_c[2];
                String text6 = text;
                sprite.um_a_162(text6, null);
                if (AnimatedSprite.textWidth > 218) {
                    u_aoj_c[2].um_a_150(text, 218);
                }

                var8 = shorts[0];
                if (var6 == 216) {
                    var8 += 2;
                }

                var1 += var8 * (u_aoj_c[2].um_c_276() + u_aoj_c[2].um_b_239());
                if (var6 == u_i_bT) {
                    screenCenterX2 = var8 * (u_aoj_c[2].um_c_276() + u_aoj_c[2].um_b_239());
                }

                var6++;
            }

            um_e_323(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            if (u_i_bS + screenCenterX2 < 40) {
                u_i_bS += screenCenterX2;
                if (++u_i_bT > 261) {
                    u_i_bS = 40 + AboutLayout.TEXT_AREA_HEIGHT;
                    u_i_bT = 215;
                }
            }
        }
    }

    private static void um_x_432(int var0) {
        if (var0 == 0) {
            int var1 = 0;
            um_g_340(0, -1);
            if (!u_z_G && selectedEventCategory != 6) {
                um_a_128(1, u_ai_U);
                um_l_378(6);
            } else {
                um_a_128(1, u_ai_W);
                um_l_378(5);
            }

            um_m_385(u_i_bU);
            u_i_bV = getStackedState(stateStackDepth - 1);
            um_c_285(1, 2);
            u_z_al = true;
            if (DeviceConfig.stopSoundsOnPause || !GameEngine.hasJustResumed) {
                k_z_h = isSoundPlaying(0);
                var1 = um_a_62();
                if (k_z_h && var1 >= 12) {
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

            u_z_al = true;
            u_i_bU = k_i_s;
        }

        if (var0 == 1) {
            if (isSoundPlaying(0) && km_g_603(k_i_y)) {
                um_p_402(0);
            }

            if (um_n_389()) {
                u_z_al = true;
                return;
            }

            um_aa_221();
            if ((u_aai_m = km_a_289(u_ai_ag)) != null) {
                for (int var2 = 0; var2 < u_aai_m.length; var2++) {
                    if (um_b_275(u_aai_m[var2])) {
                        k_i_s = var2;
                        u_z_al = true;
                        u_z_z = true;
                    }

                    if (um_a_206(u_aai_m[var2])) {
                        u_z_z = true;
                        km_a_148(0, 25, false, 0);
                        if (k_i_s == 0) {
                            um_l_375();
                        } else if (u_ai_V[k_i_s] != -1) {
                            if (!u_z_G && selectedEventCategory != 6) {
                                um_g_337(u_ai_V[k_i_s]);
                            } else {
                                um_g_337(u_ai_X[k_i_s]);
                            }
                        }
                    }
                }
            }

            if (um_a_82(1, 7, 7)) {
                if (k_i_s == 0) {
                    um_l_375();
                } else if (u_ai_V[k_i_s] != -1) {
                    if (!u_z_G && selectedEventCategory != 6) {
                        um_g_337(u_ai_V[k_i_s]);
                    } else {
                        um_g_337(u_ai_X[k_i_s]);
                    }
                }

                u_i_bU = k_i_s;
            }
        }

        if (var0 == 2) {
            switch (u_i_bV) {
                case 41:
                    um_ac_223();
                    break;
                case 42:
                case 43:
                    um_q_404();
            }

            km_d_557(k_i_s, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            u_z_al = false;
        }
    }

    private static void um_y_435(int var0) {
        if (var0 == 0) {
            byte var1 = 62;
            um_g_340(62, -1);
            um_a_128(1, null);
            um_l_378(1);
            um_m_385(0);
            um_c_285(-1, 2);
            u_z_al = true;
        }

        if (var0 == 1) {
            handleMenuInputWithFlag(1, 5, 5, true);
        }

        int var2;
        if (var0 == 2 && ((var2 = ((u_z_al | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            switch (u_i_bV) {
                case 41:
                    um_ac_223();
                    break;
                case 42:
                case 43:
                    um_q_404();
            }

            var2 = DeviceConfig.screenWidth >> 1;
            int var3 = DeviceConfig.screenHeight >> 1;
            um_i_358(var2, var3);
            drawPopupHeadline(var2, var3);
            int[] ints = new int[4];
            menuSprites[3].um_a_114(u_i_cA, 0, ints, 0);
            u_aoj_c[2].um_a_72(1);
            short[] shorts = u_aoj_c[2].um_a_153(GameEngine.um_b_243(25 + k_i_s), screenWidth - 20);
            AnimatedSprite sprite = u_aoj_c[2];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_243(25 + k_i_s);
            short[] shorts2 = shorts;
            String text2 = text;
            Graphics g = graphics;
            sprite.um_a_171(g, text2, shorts2, 5, 120, 0, -1, 6, -1);
            u_z_al = false;
        }
    }

    private static void km_Y_82(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 2;
            um_g_340(2, -1);
            um_a_128(2, u_ai_Y);
            um_l_378(2);
            um_m_385(0);
            um_c_285(1, 2);
            u_z_z = false;
            u_z_al = true;
        }

        if (var0 == 1) {
            boolean var2;
            int var3 = (var2 = k_i_s == 0) ? 2 : 0;
            if (um_a_107(1, 7, var3, false, var2, false)) {
                u_z_al = true;
                switch (k_i_s) {
                    case 0:
                        boolean var4;
                        if (!(k_z_g = var4 = !k_z_g)) {
                            showOnDisplay();
                        } else {
                            km_a_148(0, 25, false, 0);
                        }
                        break;
                    case 1:
                        km_a_148(0, 25, false, 0);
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
        if (var0 == 2 && ((var6 = ((u_z_al | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            switch (u_i_bV) {
                case 41:
                    um_ac_223();
                    break;
                case 42:
                case 43:
                    um_q_404();
            }

            var6 = DeviceConfig.screenWidth >> 1;
            int var7 = DeviceConfig.screenHeight >> 1;
            um_i_358(var6, var7);
            drawPopupHeadline(var6, var7);
            int[] ints = new int[4];
            menuSprites[3].um_a_114(u_i_cA, 0, ints, 0);
            int var9 = u_ai_S.length - 1;
            int var10 = menuSprites[62].um_g_336(3);
            var10 += 3;
            int var11 = menuSprites[62].um_f_327(3);
            var7 += ints[1];
            var7 += 4;

            for (int var12 = 0; var12 < var9; var12++) {
                u_aoj_c[1].um_a_72(1);
                if (var12 == k_i_s && u_z_z) {
                    AnimatedSprite sprite = menuSprites[62];
                    int var14 = var6 - (var11 >> 1);
                    int var15 = var7 + var10 * var12;
                    int var16 = var14;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, 2, var16, var15, 0, 0, 0);
                    u_aoj_c[1].um_a_72(2);
                } else {
                    AnimatedSprite sprite2 = menuSprites[62];
                    int var19 = var6 - (var11 >> 1);
                    int var20 = var7 + var10 * var12;
                    int var21 = var19;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_167(graphics2, 3, var21, var20, 0, 0, 0);
                }

                AnimatedSprite sprite3 = u_aoj_c[1];
                Graphics graphics3 = GameEngine.graphics;
                String text = GameEngine.um_b_243(u_ai_T[var12]);
                int var26 = var6 - (var12 == 2 ? 0 : var11 >> 3);
                int var27 = var7 + var12 * var10 + (var10 - 3 >> 1);
                int var28 = var26;
                String text2 = text;
                Graphics g = graphics3;
                sprite3.um_a_170(g, text2, var28, var27, 3, true);
                switch (var12) {
                    case 0:
                        sprite3 = u_aoj_c[1];
                        graphics3 = GameEngine.graphics;
                        text = GameEngine.um_b_243(k_z_g ? 57 : 58);
                        var26 = var6 + (var11 >> 2) + (var11 >> 4);
                        var27 = var7 + var12 * var10 + (var10 - 3 >> 1);
                        var28 = var26;
                        text2 = text;
                        g = graphics3;
                        sprite3.um_a_170(g, text2, var28, var27, 3, true);
                        break;
                    case 1:
                        sprite3 = u_aoj_c[1];
                        graphics3 = GameEngine.graphics;
                        text = GameEngine.um_b_243(isVibrationEnabled ? 57 : 58);
                        var26 = var6 + (var11 >> 2) + (var11 >> 4);
                        var27 = var7 + var12 * var10 + (var10 - 3 >> 1);
                        var28 = var26;
                        text2 = text;
                        g = graphics3;
                        sprite3.um_a_170(g, text2, var28, var27, 3, true);
                }
            }

            u_z_al = false;
        }
    }

    private static void um_A_3(int var0) {
        int var1 = 0;
        int var2 = raceTrackIndex[var1] + 1;
        boolean var3 = selectedEventCategory != 0 || var2 >= eventsByType[selectedEventCategory].length || !um_k_372(var2);
        if (var0 == 0) {
            var1 = var3 ? 2 : 3;
            int[] ints = var3 ? u_ai_aa : u_ai_Z;
            um_n_391(var1);
            um_o_397(0);
            if (var3) {
                byte var5 = 15;
                um_g_340(15, -1);
            } else {
                byte var6 = 91;
                um_g_340(91, -1);
            }

            um_a_128(2, ints);
            u_z_al = true;
            u_i_bW = -1;
            um_c_285(1, -1);
            u_z_z = false;
        }

        if (var0 == 4) {
            um_o_397(0);
        }

        if (var0 == 5) {
            um_o_397(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed) {
                um_o_397(0);
                u_z_o = false;
            }

            byte var7 = 3;
            byte var8 = 3;
            if (um_a_110(3, var7, false)) {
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
                    u_i_bW = var2;
                    if (selectedEventCategory == 0) {
                        um_a_78(8, 40);
                    } else {
                        um_a_78(8, 41);
                    }

                    um_g_337(4);
                    u_z_al = false;
                    return;
                }
            }
        }

        boolean var9;
        if (var0 == 2 && (var9 = u_z_al | GameEngine.hasJustResumed)) {
            um_a_190(false);
            km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
        }
    }

    private static void um_B_6(int var0) throws Exception {
        if (var0 == 0) {
            newlyUnlockedTracks = null;
            newlyUnlockedDrivers = null;
            short var1 = k_as_b[16];
            int var2 = k_as_b[18];
            short var3 = var1;
            newCupFlags = newCupFlags & ~(1 << var3 + var2 * u_ai_O.length);
            unlockedTrackMessageIndex = 0;
            unlockedDriverMessageIndex = 0;
            u_str_j = GameEngine.um_b_243(u_i_bM < 3 ? 76 : 75);
            if (u_i_bM < 3) {
                u_str_k = GameEngine.um_b_243(205 + u_i_bM);
                var1 = k_as_b[16];
                short var4 = k_as_b[18];
                int var5 = u_i_bM;
                var2 = var4;
                var3 = var1;
                cupMedalFlags[var3] = cupMedalFlags[var3] | 1 << var2 * 3 + var5;
                saveGameData();
                u_i_bX = menuSprites[29].um_a_67(4);
            } else {
                u_str_k = GameEngine.um_b_243(204);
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
                                    um_m_387(1, 0);
                                    um_l_380(1, 0);
                                    um_m_387(1, 1);
                                    um_l_380(1, 1);
                                    break;
                                case 1:
                                    um_N_40(5);
                                    newlyUnlockedTracks = new int[]{5};
                                    um_m_387(2, 0);
                                    um_l_380(2, 0);
                                    um_m_387(2, 1);
                                    um_l_380(2, 1);
                                    break;
                                case 2:
                                    um_m_387(3, 0);
                                    um_l_380(3, 0);
                                    um_m_387(3, 1);
                                    um_l_380(3, 1);
                                case 3:
                            }
                        }

                        if (um_i_356(0)) {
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
                                    um_m_387(1, 0);
                                    um_l_380(1, 0);
                                    um_m_387(1, 1);
                                    um_l_380(1, 1);
                                    break;
                                case 1:
                                    um_N_40(5);
                                    newlyUnlockedTracks = new int[]{5};
                                    um_m_387(2, 0);
                                    um_l_380(2, 0);
                                    um_m_387(2, 1);
                                    um_l_380(2, 1);
                                    break;
                                case 2:
                                    um_m_387(3, 0);
                                    um_l_380(3, 0);
                                    um_m_387(3, 1);
                                    um_l_380(3, 1);
                                case 3:
                            }
                        }

                        if (um_i_356(1)) {
                            byte var6 = 2;

                            for (int var7 = 0; var7 < u_ai_O.length; var7++) {
                                um_m_387(var7, 2);
                            }

                            var6 = 2;

                            for (int var8 = 0; var8 < u_ai_O.length; var8++) {
                                um_l_380(var8, 2);
                            }

                            um_O_42(2);
                            um_M_38(4);
                            newlyUnlockedDrivers = new int[]{4};
                        }
                    } else if (var2 == 2 && um_i_356(2)) {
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
            int var11 = u_i_bM < 3 ? 10 : 11;
            boolean var12 = false;
            var2 = var11;
            boolean var13 = false;
            km_a_148(0, var2, var12, 0);
            setScreenTitle(199);
            um_u_420();
            u_z_al = true;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            u_z_al = true;
            um_g_338(frameDeltaFixed);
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
            if (u_z_al | GameEngine.hasJustResumed) {
                AnimatedSprite sprite = menuSprites[4];
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_167(graphics, 0, 0, 0, 0, 0, 0);
                sprite = menuSprites[4];
                graphics = GameEngine.graphics;
                sprite.um_a_167(graphics, 1, 0, 0, 0, 0, 0);
                drawTitleBar();
                int var18 = DeviceConfig.screenHeight >> 1;
                if (u_z_I) {
                    if (u_i_bM < 3) {
                        menuSprites[29].um_a_72(u_i_bM);
                        sprite = menuSprites[29];
                        int var19 = u_i_D % u_i_bX;
                        int var20 = DeviceConfig.screenHeight >> 1;
                        int screenCenterX2 = screenCenterX;
                        int var22 = var19;
                        Graphics graphics2 = GameEngine.graphics;
                        sprite.um_a_168(graphics2, 4, var22, screenCenterX2, var20, 0, 0, 0);
                    }

                    u_aoj_c[2].um_a_72(1);
                    short[] shorts = u_aoj_c[2].um_a_153(u_str_k, 218);
                    sprite = u_aoj_c[2];
                    int var25 = DeviceConfig.screenWidth >> 1;
                    int var26 = var18 + 72;
                    int var27 = var25;
                    short[] shorts2 = shorts;
                    String text = u_str_k;
                    graphics = GameEngine.graphics;
                    sprite.um_a_171(graphics, text, shorts2, var27, var26, 0, -1, 17, -1);
                } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length) {
                    sprite = menuSprites[9];
                    int var30 = newlyUnlockedTracks[unlockedTrackMessageIndex];
                    int var31 = KIfc_r.k_i_fg;
                    int var32 = var30;
                    graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, var32, var31, 80, 0, 0, 0);
                    u_str_k = GameEngine.um_b_243(43)
                        + " "
                        + GameEngine.um_b_243(trackNameTextIds[newlyUnlockedTracks[unlockedTrackMessageIndex]][0])
                        + GameEngine.um_b_243(44);
                    u_aoj_c[2].um_a_72(1);
                    short[] shorts3 = u_aoj_c[2].um_a_153(u_str_k, 218);
                    sprite = u_aoj_c[2];
                    int var34 = DeviceConfig.screenWidth >> 1;
                    int var35 = var18 + KIfc_r.k_i_fi;
                    int var36 = var34;
                    short[] shorts4 = shorts3;
                    String text2 = u_str_k;
                    graphics = GameEngine.graphics;
                    sprite.um_a_171(graphics, text2, shorts4, var36, var35, 0, -1, 17, -1);
                } else if (newlyUnlockedDrivers != null && unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                    sprite = menuSprites[60];
                    int var39 = newlyUnlockedDrivers[unlockedDriverMessageIndex] + 6;
                    int var40 = KIfc_r.k_i_fh;
                    int var41 = var39;
                    graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, var41, var40, 80, 0, 0, 0);
                    u_str_k = GameEngine.um_b_243(42) + " " + GameEngine.um_b_243(getDriverNameTextId(newlyUnlockedDrivers[unlockedDriverMessageIndex]));
                    u_aoj_c[2].um_a_72(1);
                    short[] shorts5 = u_aoj_c[2].um_a_153(u_str_k, 218);
                    sprite = u_aoj_c[2];
                    int var43 = DeviceConfig.screenWidth >> 1;
                    int var44 = var18 + KIfc_r.k_i_fi;
                    int var45 = var43;
                    short[] shorts6 = shorts5;
                    String text3 = u_str_k;
                    graphics = GameEngine.graphics;
                    sprite.um_a_171(graphics, text3, shorts6, var45, var44, 0, -1, 17, -1);
                }

                u_aoj_c[0].um_a_72(3);
                sprite = u_aoj_c[0];
                String text4 = u_str_j;
                sprite.um_a_162(text4, null);
                int var49 = DeviceConfig.screenWidth - AnimatedSprite.textWidth - 4 >> 1;
                sprite = u_aoj_c[0];
                int var50 = var18 - 79;
                String text5 = u_str_j;
                graphics = GameEngine.graphics;
                sprite.um_a_170(graphics, text5, var49, var50, 20, true);
            }

            if (um_i_353()) {
                u_aoj_c[2].um_a_72(0);
                AnimatedSprite sprite2 = u_aoj_c[2];
                Graphics graphics3 = GameEngine.graphics;
                String text6 = GameEngine.um_b_243(22);
                int var55 = DeviceConfig.screenWidth >> 1;
                int var56 = DeviceConfig.screenHeight - 15;
                int var57 = var55;
                String text7 = text6;
                Graphics g = graphics3;
                sprite2.um_a_170(g, text7, var57, var56, 17, true);
            }
        }
    }

    private static void km_ab_357(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_408();
            }

            um_ae_225();
            um_c_285(3, -1);
            u_z_e = true;
            um_u_420();
        }

        if (var0 == 3) {
            showOnDisplay();
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int var2;
            um_g_338(var2 = milliToFixed(GameEngine.k_i_fe));
            var2 = var2;
            boolean var3 = false;
            if (u_i_bZ == 1) {
                if ((u_i_ca += var2) >= u_i_bY) {
                    u_i_bZ = 0;
                    if ((u_i_cb += 2) >= racers.length) {
                        var3 = true;
                    }
                }
            } else if (u_i_bZ == 0) {
                int var4 = racers[u_i_cb].segmentIndex;
                int var5;
                if ((var5 = racers[u_i_cb].segmentProgress - cameraDistanceBehind) < 0) {
                    var5 += 1024;
                    if (--var4 < 0) {
                        var4 += segmentCount;
                    }
                }

                maybeCameraPreset = u_i_fv;
                previousCameraYaw = cameraYaw;
                um_c_290(-RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(50), var2), 0, false);
                cameraPitch = um_b_250(cameraPitch, segmentSlope[cameraSegment], var2 * 6);
                if (cameraSegment < var4 || cameraSegment == var4 && cameraProgress <= var5) {
                    cameraProgress = var5;
                    cameraSegment = var4;
                    u_i_ca = 0;
                    u_i_bZ = 1;
                }
            }

            if (var3 || justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11 || km_C_10() || um_r_409()) {
                um_g_337(41);
            }
        }

        if (var0 == 2) {
            um_a_190(false);
            if (um_i_353()) {
                u_aoj_c[2].um_a_72(0);
                AnimatedSprite sprite = u_aoj_c[2];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_243(50);
                int var9 = DeviceConfig.screenWidth >> 1;
                int var10 = DeviceConfig.screenHeight - 45;
                int var11 = var9;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_170(g, text2, var11, var10, 17, true);
            }

            if (u_i_bZ == 1) {
                int[] ints = new int[4];

                for (int var15 = 1; var15 >= 0; var15--) {
                    var0 = racers[u_i_cb - var15].screenX;
                    int var16 = racers[u_i_cb - var15].screenY - GameEngine.fixedToInt(racers[u_i_cb - var15].spriteScale * 50);
                    int var17 = 0;
                    AnimatedSprite sprite2 = u_aoj_c[2];
                    String text3 = racers[u_i_cb - var15].driverName;
                    sprite2.um_a_162(text3, null);
                    int textWidth = AnimatedSprite.textWidth;
                    menuSprites[61].um_a_114(10, 2, ints, 0);
                    if (ints[2] < textWidth) {
                        var17 = textWidth - ints[2];
                    }

                    menuSprites[61].um_a_114(10, 0, ints, 0);
                    textWidth = 0;
                    if (var0 + ints[0] + var17 + ints[2] > DeviceConfig.screenWidth) {
                        textWidth = var0 + ints[0] + var17 + ints[2] - DeviceConfig.screenWidth;
                    }

                    GameEngine.setTranslucentFillColor(-1150917018);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var0 - textWidth + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    menuSprites[61].um_a_114(10, 1, ints, 0);
                    GameEngine.graphics.setColor(0);
                    GameEngine.graphics.fillRect(var0 - textWidth + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    sprite2 = menuSprites[61];
                    int var21 = var16;
                    int var22 = var0;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_167(graphics2, 10, var22, var21, 0, 0, 0);
                    menuSprites[61].um_a_114(10, 2, ints, 0);
                    u_aoj_c[2].um_a_72(0);
                    sprite2 = u_aoj_c[2];
                    int var24 = var0 - textWidth + ints[0] + (var17 + ints[2] >> 1);
                    int var25 = var16 + ints[1];
                    textWidth = var24;
                    String text4 = racers[u_i_cb - var15].driverName;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite2.um_a_170(graphics3, text4, textWidth, var25, 17, true);
                }
            }
        }
    }

    private static void um_D_12(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_408();
            }

            if (!isRaceFinished) {
                boolean var1 = true;
                int var2 = u_i_aE;
                boolean var3 = false;
                km_a_148(0, var2, var1, 0);
            }

            um_Q_46(0);
            um_c_285(3, -1);
            u_z_e = true;
            um_u_420();
        }

        if (var0 == 3) {
            k_z_h = false;
        }

        if (var0 == 1) {
            int var4;
            boolean var5;
            var4 = GameEngine.getJustReleasedKey();
            int var6;
            um_g_338(var6 = milliToFixed(GameEngine.k_i_fe));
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
                    maybeCameraPreset = u_i_fv;
                    previousCameraYaw = cameraYaw;
                    um_c_290(RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(var10), var6), 0, false);
                    cameraPitch = um_b_250(cameraPitch, segmentSlope[cameraSegment], var6 * 6);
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

            if (var5 || var4 == 18 || var4 == 5 || var4 == 11 || km_C_10() || um_r_409()) {
                byte var12 = 0;
                if (raceEventType[var12] == 0) {
                    um_g_337(39);
                } else {
                    um_g_337(41);
                }
            }
        }

        if (var0 == 2) {
            um_a_190(false);
            if (um_i_353()) {
                u_aoj_c[2].um_a_72(0);
                AnimatedSprite sprite = u_aoj_c[2];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_243(50);
                int var16 = DeviceConfig.screenWidth >> 1;
                int var17 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var18 = var16;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_170(g, text2, var18, var17, 17, true);
            }
        }
    }

    private static void um_E_15(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_408();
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

            um_ad_224();
            isFireHeldAtStart = -1;
            um_c_285(4, -1);
            u_j_b = u_j_a = System.currentTimeMillis();
            u_i_bu = 0;
            u_z_e = false;
            startBoostCharge = 0;
        }

        if (var0 == 1) {
            um_ao_235();
            int justReleasedKey = GameEngine.getJustReleasedKey();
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
                    if (!um_m_386(2)) {
                        um_U_54(1);
                    }
                    break;
                case 1:
                    if (um_m_386(2)) {
                        byte var4 = 0;
                        if (raceEventType[var4] == 11) {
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
                    if ((countdownTimerMs = countdownTimerMs - GameEngine.k_i_fe) > 0) {
                        break;
                    }

                    countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.k_i_fe;
                    countdownTimerMs = 0;
                    if (!isSoundPlaying(0) || countdownSoundTimerMs < 0) {
                        um_S_50(raceStartPhase + 1);
                    }
                    break;
                case 6:
                    if ((countdownTimerMs = countdownTimerMs - GameEngine.k_i_fe) <= 0) {
                        countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.k_i_fe;
                        countdownTimerMs = 0;
                        if (!isSoundPlaying(0) || countdownSoundTimerMs < 0) {
                            um_S_50(raceStartPhase + 1);
                        }
                    } else {
                        if (k_z_L) {
                            break;
                        }

                        if (!GameEngine.isKeyHeld(5) && !GameEngine.isKeyHeld(11)) {
                            int var5 = RaceEntity.k_ok_a.um_f_327(5);
                            int var6 = RaceEntity.k_ok_a.um_g_336(5);
                            int var7 = DeviceConfig.screenWidth - var5 >> 1;
                            int var8 = DeviceConfig.screenHeight - var6;
                            if (!um_b_254(var7, var8, var5, var6)) {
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
                    um_g_337(42);
            }

            if (raceStartPhase != raceStartPhase2 && raceStartPhase >= 2 && raceStartPhase <= 6) {
                if (raceStartPhase < 6) {
                    km_a_148(0, 13, false, 15);
                } else {
                    km_a_148(0, 12, false, 15);
                }
            }

            playerRacer.updateDustEmission(GameEngine.k_i_fe);
            if (justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) {
                isFireHeldAtStart = 0;
            }

            if (justReleasedKey == 18 || GameEngine.hasJustResumed && !u_z_e) {
                u_z_e = true;
                u_i_bU = 0;
                um_g_337(33);
            }

            km_H_29();
        }

        if (var0 == 2) {
            um_ac_223();
            if (selectedEventCategory == 6) {
                km_aH_327();
            }
        }
    }

    private static void um_F_18(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_408();
            }

            um_c_285(isRaceFinished ? -1 : 4, -1);
            u_z_e = false;
            if ((previousGameState == 41 || k_z_h || u_i_bd > -1 && u_i_bd < 12) && !isRaceFinished) {
                if (playerRacer.powerState != 32) {
                    boolean var1 = true;
                    int var2 = u_i_aE;
                    boolean var3 = false;
                    km_a_148(0, var2, var1, 0);
                } else {
                    boolean var4 = true;
                    byte var5 = 8;
                    boolean var6 = false;
                    km_a_148(0, var5, var4, 0);
                }
            }
        }

        if (var0 == 1) {
            int var7;
            boolean var8;
            label971: {
                um_ao_235();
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
                            u_z_H = (u_i_bM = u_i_bL) == 0;
                            um_a_78(4, 38);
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
                            um_N_39();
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

            if (um_a_86(0, 0, 60, 60)) {
                u_i_et++;
            }

            if (um_a_86(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight) && !um_b_254(0, 0, 60, 60)) {
                u_i_et = 0;
            }

            if (u_i_et >= 5) {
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
                um_N_39();
                isInstantFinishArmed = false;
                u_i_et = 0;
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
                            u_i_cc = timeAttackTime;
                        }

                        if (var15 >= timeAttackZoneEnd) {
                            isRaceFinished = true;
                            if (u_z_an = timeAttackTime <= timeAttackMedalTimes[2]) {
                                for (int var16 = 0; var16 < timeAttackMedalTimes.length; var16++) {
                                    if (timeAttackTime <= timeAttackMedalTimes[var16]) {
                                        playerRacer2.racePosition = var16;
                                        insertTimeAttackRecord(var16, timeAttackTime);
                                        um_o_394();
                                        break;
                                    }
                                }
                            }

                            if (hasNoRecordYet) {
                                u_z_an = true;
                                playerRacer2.racePosition = 0;
                                insertTimeAttackRecord(0, timeAttackTime);
                                um_o_394();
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
                            u_i_cc = stopAndGoTime;
                        }

                        if (playerRacer4.lap > lapCount) {
                            isRaceFinished = true;
                            u_z_an = false;
                            playerRacer4.racePosition = 3;
                            if (stopAndGoTime <= stopAndGoBestScore || hasNoRecordYet) {
                                u_z_an = true;
                                playerRacer4.racePosition = 0;
                                k_ai_e[k_as_b[12]] = stopAndGoTime;
                                um_n_388();
                            }
                        } else {
                            stopAndGoPhaseTimer -= frameDeltaFixed4;
                            switch (stopAndGoLightFrame) {
                                case 0:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_k_373(1, stopAndGoPhaseTime1);
                                    }
                                    break;
                                case 1:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_k_373(2, stopAndGoPhaseTime2);
                                    }
                                    break;
                                case 2:
                                    if (playerRacer4.speed != 0 && !isStopAndGoPenaltyActive) {
                                        isStopAndGoPenaltyActive = true;
                                        stopAndGoTime = stopAndGoTime + STOP_AND_GO_PENALTY_TIME;
                                        stopAndGoViolationCount++;
                                        playerRacer4.applyHit(16384, playerRacer4.speed, null);
                                        um_k_373(2, STOP_AND_GO_PENALTY_COOLDOWN);
                                    }

                                    if (stopAndGoPhaseTimer <= 0) {
                                        if (!isStopAndGoPenaltyActive) {
                                            playerRacer.u_i_L = 2;
                                            playerRacer.itemUsesLeft = 1;
                                        }

                                        isStopAndGoPenaltyActive = false;
                                        um_k_373(0, stopAndGoPhaseTime2);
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
                                if (lastButNotLeastScore > k_ai_f[k_as_b[12]]) {
                                    k_ai_f[k_as_b[12]] = lastButNotLeastScore;
                                    um_n_388();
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
                            } else if ((var12 = GameEngine.getJustPressedKey()) != 17 && !um_r_409()) {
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
                                        if (var12 == 6 || km_a_88()) {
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
                                um_a_78(4, 17);
                                pushOrRewindToState(4);
                            }
                        }
                        break;
                    case 7:
                        int frameDeltaFixed6 = frameDeltaFixed;
                        RaceEntity playerRacer5 = playerRacer;
                        int var28 = playerRacer.segmentIndex + playerRacer5.lap * segmentCount;
                        if ((playerRacer5.u_i_y == 0 || playerRacer5.u_i_y == 3) && !playerRacer5.u_z_c) {
                            if (u_i_cI > u_ai_ai[2]) {
                                u_i_cI = u_ai_ai[2];
                                isRaceFinished = true;
                                u_z_an = false;
                                playerRacer5.racePosition = 3;
                            } else if (var28 >= u_i_cH) {
                                isRaceFinished = true;
                                u_z_an = true;

                                for (int var29 = 0; var29 < u_ai_ai.length; var29++) {
                                    if (u_i_cI <= u_ai_ai[var29]) {
                                        playerRacer5.racePosition = var29;
                                        break label864;
                                    }
                                }
                            } else {
                                u_i_cI += frameDeltaFixed6;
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
                        if (u_i_cF > u_ai_ah[2] || playerRacer6.u_i_y == 2) {
                            u_i_cF = u_ai_ah[2];
                            isRaceFinished = true;
                            u_z_an = false;
                            playerRacer6.racePosition = 3;
                        } else if (var32 >= u_i_cE + 2) {
                            isRaceFinished = true;
                            u_z_an = false;
                            playerRacer6.racePosition = 3;
                        } else if (var32 >= u_i_cE && var32 < u_i_cE + 2 && playerRacer6.speed == 0) {
                            isRaceFinished = true;
                            u_z_an = true;

                            for (int var33 = 0; var33 < u_ai_ah.length; var33++) {
                                if (u_i_cF <= u_ai_ah[var33]) {
                                    playerRacer6.racePosition = var33;
                                    break label864;
                                }
                            }
                        } else {
                            u_i_cF += frameDeltaFixed7;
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
                            u_i_cF = medalTimesEvent10[2];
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
                    um_N_39();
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
                            u_ai_s[racers[var41].racerId] = u_ai_s[racers[var41].racerId] + var43;
                        }

                        u_ai_s[racers[var41].racerId] = u_ai_s[racers[var41].racerId] + racers[var41].racePosition * 50;
                    }
                }
            } else {
                for (int var44 = 0; var44 < racers.length; var44++) {
                    int var45 = racers[var44].lap;
                    if (racers[var44].lap <= lapCount) {
                        u_ai_s[racers[var44].racerId] = u_ai_s[racers[var44].racerId] + frameDeltaFixed;
                    }
                }

                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (lap > lapCount) {
                    lap = lapCount;
                }

                u_ai_bb[lap - 1] = u_ai_bb[lap - 1] + frameDeltaFixed;
            }

            if (!isRaceFinished && playerRacer.previousLap != playerRacer.lap && playerRacer.lap > 1) {
                int var47;
                if ((var47 = playerRacer.lap - 2) >= lapCount) {
                    var47 = lapCount - 1;
                }

                int var48 = u_ai_bb[var47];
                u_i_fw = RaceHudLayout.u_i_f;
                if (u_i_fy > var48) {
                    u_i_fy = var48;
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
            playerRacer.um_c_282(var50);
            int var52 = playerRacer.lap - 1 < 0 ? 0 : (playerRacer.lap - 1) * segmentCount + playerRacer.segmentIndex;
            int var53 = u_i_ff;
            if (var52 <= 20) {
                u_i_ff = 0;
            } else if (var52 <= totalSegments / 3) {
                u_i_ff = 1;
            } else if (var52 <= (totalSegments << 1) / 3) {
                u_i_ff = 2;
            } else {
                u_i_ff = 3;
            }

            if (u_i_ff != var53) {
                u_j_d = -1L;
            }

            if (u_i_ff != 0) {
                for (int var54 = 0; var54 < racers.length - 1; var54++) {
                    RaceEntity racer2;
                    if ((racer2 = racers[var54]) != playerRacer) {
                        if (racer2.aiPaceMode == 2 && racer2.racePosition > playerRacer.racePosition) {
                            racer2.um_e_318(4);
                        }

                        if (racer2.aiPaceMode == 3 && racer2.racePosition < playerRacer.racePosition) {
                            racer2.um_e_318(4);
                        }
                    }
                }
            }

            label730: {
                switch (u_i_ff) {
                    case 0:
                        if (u_j_d < 0L) {
                            u_j_d = GameEngine.u_i_c2;
                            u_i_fg = playerRacer.racePosition;
                            um_P_44(1);
                        } else if (GameEngine.u_i_c2 - u_j_d > 3500L) {
                            u_i_fg = playerRacer.racePosition;
                            u_j_d = GameEngine.u_i_c2;
                        }
                        break label730;
                    case 1:
                        if (u_j_d >= 0L) {
                            if (GameEngine.u_i_c2 - u_j_d <= 3500L) {
                                break label730;
                            }

                            if (playerRacer.racePosition >= u_i_fg && playerRacer.racePosition != 0) {
                                if (playerRacer.racePosition > u_i_fg || playerRacer.racePosition == racers.length - 1) {
                                    assignSlowDownToRacerAhead();
                                }
                            } else {
                                assignCatchUpToRacerBehind();
                            }

                            u_i_fg = playerRacer.racePosition;
                            u_j_d = GameEngine.u_i_c2;
                            break label730;
                        }

                        u_i_fg = playerRacer.racePosition;
                        u_j_d = GameEngine.u_i_c2;
                        break;
                    case 2:
                        if (u_j_d < 0L) {
                            u_j_d = GameEngine.u_i_c2;
                            u_i_fg = playerRacer.racePosition;
                            break label730;
                        }

                        if (GameEngine.u_i_c2 - u_j_d <= 2500L) {
                            break label730;
                        }

                        if (playerRacer.racePosition >= u_i_fg && playerRacer.racePosition != 0) {
                            assignSlowDownToRacerAhead();
                        } else {
                            assignCatchUpToRacerBehind();
                        }

                        u_i_fg = playerRacer.racePosition;
                        u_j_d = GameEngine.u_i_c2;
                        break label730;
                    case 3:
                        if (u_j_d >= 0L) {
                            if (GameEngine.u_i_c2 - u_j_d > 1500L) {
                                if (playerRacer.racePosition == racers.length - 1) {
                                    assignSlowDownToRacerAhead();
                                    break label730;
                                }
                                break;
                            }
                        } else {
                            u_j_d = GameEngine.u_i_c2;
                            u_i_fg = playerRacer.racePosition;
                        }
                    default:
                        break label730;
                }

                um_P_44(4);
            }

            for (int var56 = 0; var56 < racers.length; var56++) {
                if (racers[var56] != playerRacer) {
                    racers[var56].um_c_282(var50);
                }
            }

            RaceEffects.maybeSpawnTimedEvent();
            RaceEntity[] itemProjectiles2 = itemProjectiles;

            for (int var58 = 0; var58 < itemProjectiles2.length; var58++) {
                if (itemProjectiles2[var58].isActive) {
                    itemProjectiles2[var58].um_d_302(var50);
                    if (itemProjectiles2[var58].u_i_L != 11) {
                        itemProjectiles2[var58].updateTimers(var50);
                    }
                }
            }

            itemProjectiles2 = itemProjectiles;

            for (int var59 = 0; var59 < itemProjectiles2.length; var59++) {
                if (itemProjectiles2[var59].isActive && itemProjectiles2[var59].u_i_A == 0) {
                    if (itemProjectiles2[var59].u_i_L != 11) {
                        itemProjectiles2[var59].um_a_190(false);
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
                                    k_z_i = true;
                                    km_a_148(0, 15, false, 0);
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
                                    racers[var60].u_on_e.um_a_85(33, 0, 4200, 1);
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
                                        km_a_148(0, 15, false, 0);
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

                    um_a_72(frameDeltaFixed10);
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
                        RaceEntity.u_on_a.um_a_85(57, 0, 1000, -1);
                    }

                    RaceEntity.u_on_a.um_a_72(frameDeltaFixed);
                }
            }

            um_O_41();
            um_R_48(frameDeltaFixed10);
            um_V_56(frameDeltaFixed);
            randomizeSpeedLines();
            if (isRaceFinished) {
                label618: {
                    playerRacer.headingAngle = 0;
                    u_z_Q = false;
                    u_z_P = false;
                    byte var68 = 0;
                    switch (raceEventType[var68]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            u_i_cC = u_i_cC + frameDeltaFixed;
                        case 2:
                        case 3:
                            u_z_P = true;
                            u_ov_a.um_a_72(50);
                            if (!u_ov_a.isAnimationFinished()) {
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
                                u_z_P = true;
                                if (u_z_an) {
                                    u_ov_a.um_a_72(50);
                                    if (!u_ov_a.isAnimationFinished()) {
                                        break label618;
                                    }
                                }
                                break;
                            }
                        default:
                            break label618;
                    }

                    u_z_Q = true;
                }

                frameDeltaFixed10 = GameEngine.getJustReleasedKey();
                um_g_338(milliToFixed(GameEngine.k_i_fe));
                if ((
                        frameDeltaFixed10 == 5
                            || frameDeltaFixed10 == 11
                            || u_i_cC > u_i_cB && selectedEventCategory == 0
                            || (u_i_ef != -1 || u_i_eg != -1)
                                && (
                                    u_i_ef >= u_i_ed && u_i_ef <= u_i_ag - u_i_ee && u_i_eg > u_i_ah - 21 && u_i_eg < u_i_ah
                                        || u_i_eg >= 0 && u_i_eg <= u_i_ah - 21
                                )
                    )
                    && u_z_Q) {
                    k_i_cm = 0;
                    byte var69 = 0;
                    switch (raceEventType[var69]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            um_g_337(43);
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
                u_i_bU = 0;
                um_g_337(33);
            }
        }

        if (var0 == 2) {
            um_q_404();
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
            sprite.um_a_167(graphics, 13, var2, var1, 0, 0, 0);
        } else {
            int[] ints = new int[4];
            menuSprites[3].um_a_114(3, 0, ints, 0);
            int var5 = DeviceConfig.screenWidth - menuSprites[3].um_f_327(0) >> 1;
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
            sprite2.um_a_167(graphics2, 3, var5, var7, 0, 0, 0);
            u_aoj_c[1].um_a_72(1);
            sprite2 = u_aoj_c[1];
            Graphics graphics3 = GameEngine.graphics;
            String text = GameEngine.um_b_243(54);
            int var13 = DeviceConfig.screenWidth >> 1;
            int var14 = var7 + 4;
            int var15 = var13;
            String text2 = text;
            Graphics g = graphics3;
            sprite2.um_a_170(g, text2, var15, var14, 17, true);
            int var18 = RaceResultsLayout.FIRST_ROW_Y;

            for (int var19 = 0; var19 < 1; var19++) {
                var6 = var7 + var18;
                var15 = playerRacer.characterType;
                sprite2 = menuSprites[60];
                graphics3 = GameEngine.graphics;
                int var20 = var5 + 4;
                int var21 = var6 + 21 - (menuSprites[60].um_g_336(var15) >> 1);
                int var22 = var20;
                Graphics g2 = graphics3;
                sprite2.um_a_167(g2, var15, var22, var21, 0, 0, 0);
                char var24 = GameEngine.um_b_243(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var24, false);
                u_aoj_c[0].um_a_72(3);
                sprite2 = u_aoj_c[0];
                graphics3 = GameEngine.graphics;
                text = numberBuffer.toString();
                var13 = var5 + 65 + 110;
                var22 = var6 + 8;
                int var25 = var13;
                String text3 = text;
                Graphics g3 = graphics3;
                sprite2.um_a_170(g3, text3, var25, var22, 20, true);
            }

            var6 = var7 + var18 + 35;
            sprite2 = u_aoj_c[2];
            graphics3 = GameEngine.graphics;
            text = GameEngine.um_b_243(49);
            var13 = var5 + 4;
            var14 = var6 + 8 + 2;
            var15 = var13;
            text2 = text;
            Graphics g4 = graphics3;
            sprite2.um_a_170(g4, text2, var15, var14, 20, true);
            char var29 = GameEngine.um_b_243(81).toCharArray()[0];
            formatThousands(lastButNotLeastBestScore, var29, false);
            sprite2 = u_aoj_c[0];
            graphics3 = GameEngine.graphics;
            text = numberBuffer.toString();
            var13 = var5 + 65 + 110;
            int var30 = var6 + 8 + 4;
            var6 = var13;
            String text4 = text;
            Graphics g5 = graphics3;
            sprite2.um_a_170(g5, text4, var6, var30, 20, true);
        }

        if (um_i_353()) {
            u_aoj_c[2].um_a_72(0);
            AnimatedSprite sprite3 = u_aoj_c[2];
            Graphics graphics4 = GameEngine.graphics;
            String text5 = GameEngine.um_b_243(50);
            int var36 = DeviceConfig.screenWidth >> 1;
            int var37 = DeviceConfig.screenHeight - 14;
            int var38 = var36;
            String text6 = text5;
            Graphics g6 = graphics4;
            sprite3.um_a_170(g6, text6, var38, var37, 3, true);
        }
    }

    private static void drawTimeResult(int var0) {
        int[] ints = new int[4];
        menuSprites[3].um_a_114(3, 0, ints, 0);
        int var2 = DeviceConfig.screenWidth - menuSprites[3].um_f_327(3) >> 1;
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
        sprite.um_a_167(graphics, 3, var2, var4, 0, 0, 0);
        u_aoj_c[1].um_a_72(1);
        sprite = u_aoj_c[1];
        String text = GameEngine.um_b_243(54);
        sprite.um_a_162(text, null);
        sprite = u_aoj_c[1];
        Graphics graphics2 = GameEngine.graphics;
        String text2 = GameEngine.um_b_243(54);
        int var11 = DeviceConfig.screenWidth - AnimatedSprite.textWidth >> 1;
        int var12 = var4 + 4;
        int var13 = var11;
        String text3 = text2;
        Graphics g = graphics2;
        sprite.um_a_170(g, text3, var13, var12, 20, true);
        int var16 = RaceResultsLayout.FIRST_ROW_Y;

        for (int var17 = 0; var17 < 1; var17++) {
            var3 = var4 + var16;
            var13 = playerRacer.characterType;
            sprite = menuSprites[60];
            graphics2 = GameEngine.graphics;
            int var18 = var2 + 4;
            int var19 = var3 + 21 - (menuSprites[60].um_g_336(var13) >> 1);
            int var20 = var18;
            Graphics g2 = graphics2;
            sprite.um_a_167(g2, var13, var20, var19, 0, 0, 0);
            formatTime(var0, true, true, false);
            u_aoj_c[0].um_a_72(3);
            sprite = u_aoj_c[0];
            graphics2 = GameEngine.graphics;
            text2 = numberBuffer.toString();
            var11 = var2 + 65 + 70;
            var20 = var3 + 8;
            int var22 = var11;
            String text4 = text2;
            Graphics g3 = graphics2;
            sprite.um_a_170(g3, text4, var22, var20, 20, true);
        }

        var3 = var4 + var16 + 35;
        sprite = u_aoj_c[2];
        graphics2 = GameEngine.graphics;
        text2 = GameEngine.um_b_243(46);
        var11 = var2 + 4;
        var13 = var3 + 8 + 6;
        int var25 = var11;
        String text5 = text2;
        Graphics g4 = graphics2;
        sprite.um_a_170(g4, text5, var25, var13, 20, true);
        formatTime(u_i_cc, true, true, false);
        sprite = u_aoj_c[0];
        graphics2 = GameEngine.graphics;
        text2 = numberBuffer.toString();
        var11 = var2 + 65 + 70;
        var3 = var3 + 8 + 4;
        int var28 = var11;
        String text6 = text2;
        Graphics g5 = graphics2;
        sprite.um_a_170(g5, text6, var28, var3, 20, true);
        if (um_i_353()) {
            u_aoj_c[2].um_a_72(0);
            sprite = u_aoj_c[2];
            graphics2 = GameEngine.graphics;
            text2 = GameEngine.um_b_243(50);
            var11 = DeviceConfig.screenWidth >> 1;
            var3 = DeviceConfig.screenHeight - 14;
            int var31 = var11;
            String text7 = text2;
            Graphics g6 = graphics2;
            sprite.um_a_170(g6, text7, var31, var3, 3, true);
        }
    }

    private static void um_H_24(int var0) {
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

                u_i_bM = var9;
                u_z_H = var9 == 0;
            }

            um_c_285(-1, -1);
            um_u_420();
            u_i_cd = racers.length <= 6 ? racers.length : 6;
            u_i_ce = 0;
            u_i_cf = 0;
            u_i_cg = 0;
            u_z_K = false;
        }

        if (var0 == 1) {
            frameDeltaFixed = milliToFixed(GameEngine.k_i_fe);
            if (km_C_10()) {
                u_z_L = true;
            }

            playerRacer.headingAngle = 0;
            int justReleasedKey = GameEngine.getJustReleasedKey();
            um_g_338(milliToFixed(GameEngine.k_i_fe));
            switch (u_i_cg) {
                case 0:
                    switch (selectedEventCategory) {
                        case 0:
                            if (u_i_cf < 140) {
                                u_i_cf += 30;
                            } else if (u_i_ce < u_i_cd) {
                                if (u_z_L) {
                                    u_i_ce = u_i_cd;
                                    return;
                                }

                                u_i_ce++;
                                u_i_cf = 0;
                            } else {
                                u_z_K = true;
                            }
                            break;
                        case 1:
                        case 4:
                        case 5:
                            u_i_ce = u_i_cd;
                            u_z_K = true;
                        case 2:
                        case 3:
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) && u_z_K) {
                        if (u_z_G) {
                            u_i_cg++;
                            u_i_cf = 140;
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
                    if ((u_i_cf -= 30) <= 0) {
                        u_i_cf = 0;
                        u_i_cg++;
                    }
                    break;
                case 2:
                    if ((u_i_cf += 30) > 140) {
                        u_i_cf = 140;
                        u_i_cg++;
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
                        u_i_cg++;
                        u_z_K = false;

                        for (int var13 = 0; var13 < racers.length; var13++) {
                            if (u_ai_P[racers[var13].characterType] < u_ai_Q[racers[var13].characterType]) {
                                u_ai_P[racers[var13].characterType] = u_ai_Q[racers[var13].characterType];
                            }
                        }

                        boolean var14 = false;

                        for (int var15 = 0; var15 < u_ai_ab.length; var15++) {
                            RaceEntity racer = um_d_301(u_ai_ab[var15]);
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

                        if (u_i_bL == 0 || !var14) {
                            if (++u_i_bL >= u_aai_g[k_as_b[16]].length) {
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
                        RaceEntity racer2 = um_d_301(u_ai_ab[var17]);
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
                        if (++u_i_bL >= u_aai_g[k_as_b[16]].length) {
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
            um_a_190(false);
            switch (selectedEventCategory) {
                case 0:
                    int var19 = racers.length <= 6 ? racers.length : 6;
                    int[] ints = new int[4];
                    menuSprites[3].um_a_114(0, 0, ints, 0);
                    int var21 = var19;
                    int var22 = DeviceConfig.screenWidth - menuSprites[3].um_f_327(0) >> 1;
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

                    menuSprites[3].um_a_114(0, 1, ints, 0);
                    GameEngine.setTranslucentFillColor(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var22 + ints[0], 0 + ints[1], ints[2], var21 * 35);
                    AnimatedSprite sprite = menuSprites[3];
                    int var25 = var22;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, 0, var25, 0, 0, 0, 0);
                    var0 = RaceResultsLayout.FIRST_ROW_Y;
                    label312:
                    switch (u_i_cg) {
                        case 0:
                        case 1:
                            boolean var27 = !um_i_353() && u_i_cg == 0;
                            u_aoj_c[1].um_a_72(1);
                            if (u_i_cg == 1) {
                                int var28 = u_i_cf * DeviceConfig.screenWidth / 140;
                                GameEngine.um_b_270(GameEngine.graphics, 0, 0, var28, 28);
                            }

                            sprite = u_aoj_c[1];
                            Graphics graphics2 = GameEngine.graphics;
                            String text = GameEngine.um_b_243(54);
                            int var31 = DeviceConfig.screenWidth >> 1;
                            String text2 = text;
                            Graphics g = graphics2;
                            sprite.um_a_170(g, text2, var31, 6, 17, true);
                            if (u_i_cg == 1) {
                                var21 = DeviceConfig.screenHeight;
                                int screenWidth2 = DeviceConfig.screenWidth;
                                GameEngine.um_b_270(GameEngine.graphics, 0, 0, screenWidth2, var21);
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

                                int var37 = var0 + 0 + var35 * 35;
                                int var38 = racer3.k_i_aq;
                                if (racer3.entityKind == 0 && var27) {
                                    var38 = racer3.characterType;
                                    u_aoj_c[0].um_a_72(3);
                                    sprite = u_aoj_c[0];
                                    graphics2 = GameEngine.graphics;
                                    text = String.valueOf(var31);
                                    int var39 = var22 + 8;
                                    int var40 = var37 + 8;
                                    int var41 = var39;
                                    String text3 = text;
                                    Graphics g2 = graphics2;
                                    sprite.um_a_170(g2, text3, var41, var40, 20, true);
                                } else {
                                    u_aoj_c[0].um_a_72(0);
                                    sprite = u_aoj_c[0];
                                    graphics2 = GameEngine.graphics;
                                    text = String.valueOf(var31);
                                    int var44 = var22 + 8;
                                    int var45 = var37 + 8;
                                    int var46 = var44;
                                    String text4 = text;
                                    Graphics g3 = graphics2;
                                    sprite.um_a_170(g3, text4, var46, var45, 20, true);
                                }

                                sprite = menuSprites[60];
                                graphics2 = GameEngine.graphics;
                                int var49 = var22 + 65 - (menuSprites[60].um_f_327(var38) >> 1);
                                int var50 = var37 + 21 - (menuSprites[60].um_g_336(var38) >> 1);
                                int var51 = var49;
                                int var52 = var38;
                                Graphics g4 = graphics2;
                                sprite.um_a_167(g4, var52, var51, var50, 0, 0, 0);
                                formatTime(u_ai_s[racer3.racerId], true, true, false);
                                sprite = u_aoj_c[0];
                                graphics2 = GameEngine.graphics;
                                text = numberBuffer.toString();
                                var49 = var22 + 65 + (menuSprites[60].um_f_327(var38) >> 1) + 5;
                                int var54 = var37 + 8;
                                int var55 = var49;
                                String text5 = text;
                                Graphics g5 = graphics2;
                                sprite.um_a_170(g5, text5, var55, var54, 20, true);
                                int screenHeight2 = DeviceConfig.screenHeight;
                                int screenWidth3 = DeviceConfig.screenWidth;
                                GameEngine.um_b_270(GameEngine.graphics, 0, 0, screenWidth3, screenHeight2);
                                if (u_i_ce == var35 && !u_z_L) {
                                    break label312;
                                }
                            }
                            break;
                        case 2:
                        case 3:
                            boolean var60 = !um_i_353() && u_i_cg == 3;
                            u_aoj_c[1].um_a_72(1);
                            if (u_i_cg == 2) {
                                int var61 = u_i_cf * DeviceConfig.screenWidth / 140;
                                GameEngine.um_b_270(GameEngine.graphics, 0, 0, var61, 28);
                            }

                            sprite = u_aoj_c[1];
                            Graphics graphics3 = GameEngine.graphics;
                            String text6 = GameEngine.um_b_243(63);
                            int var64 = DeviceConfig.screenWidth >> 1;
                            String text7 = text6;
                            Graphics g6 = graphics3;
                            sprite.um_a_170(g6, text7, var64, 6, 17, true);
                            if (u_i_cg == 2) {
                                var21 = DeviceConfig.screenHeight;
                                int screenWidth4 = DeviceConfig.screenWidth;
                                GameEngine.um_b_270(GameEngine.graphics, 0, 0, screenWidth4, var21);
                            }

                            for (int var68 = 0; var68 < var19; var68++) {
                                RaceEntity racer4;
                                int var70;
                                if (var68 == var19 - 1 && playerRacer.racePosition >= var19) {
                                    racer4 = playerRacer;
                                    var70 = playerRacer.racePosition + 1;
                                } else {
                                    racer4 = racers[var68];
                                    var70 = var68 + 1;
                                }

                                int var71 = var0 + 0 + var68 * 35;
                                int var72 = racer4.k_i_aq;
                                if (racer4.entityKind == 0 && var60) {
                                    var72 = racer4.characterType;
                                    u_aoj_c[0].um_a_72(3);
                                    sprite = u_aoj_c[0];
                                    graphics3 = GameEngine.graphics;
                                    text6 = String.valueOf(var70);
                                    int var73 = var22 + 8;
                                    int var74 = var71 + 8;
                                    int var75 = var73;
                                    String text8 = text6;
                                    Graphics g7 = graphics3;
                                    sprite.um_a_170(g7, text8, var75, var74, 20, true);
                                } else {
                                    u_aoj_c[0].um_a_72(0);
                                    sprite = u_aoj_c[0];
                                    graphics3 = GameEngine.graphics;
                                    text6 = String.valueOf(var70);
                                    int var78 = var22 + 8;
                                    int var79 = var71 + 8;
                                    int var80 = var78;
                                    String text9 = text6;
                                    Graphics g8 = graphics3;
                                    sprite.um_a_170(g8, text9, var80, var79, 20, true);
                                }

                                sprite = menuSprites[60];
                                graphics3 = GameEngine.graphics;
                                int var83 = var22 + 65 - (menuSprites[60].um_f_327(var72) >> 1);
                                int var84 = var71 + 21 - (menuSprites[60].um_g_336(var72) >> 1);
                                int var85 = var83;
                                int var86 = var72;
                                Graphics g9 = graphics3;
                                sprite.um_a_167(g9, var86, var85, var84, 0, 0, 0);
                                if (u_i_cg == 2) {
                                    int var88 = var22 + 65 + 45;
                                    int var89 = var71 + 8;
                                    var86 = u_i_cf;
                                    int var90 = var89;
                                    var70 = var88;
                                    GameEngine.um_b_270(GameEngine.graphics, var70, var90, var86, 20);
                                }

                                u_ai_ac[var68] = var71;
                                u_ai_ad[var68] = var71;
                                sprite = u_aoj_c[0];
                                graphics3 = GameEngine.graphics;
                                text6 = u_ai_P[racer4.characterType] + "";
                                var83 = var22 + 65 + (menuSprites[60].um_f_327(var72) << 1);
                                int var91 = var71 + 8;
                                int var92 = var83;
                                String text10 = text6;
                                Graphics g10 = graphics3;
                                sprite.um_a_170(g10, text10, var92, var91, 24, true);
                                u_aoj_c[2].um_a_72(0);
                                if (u_ai_P[racer4.characterType] > 1) {
                                    sprite = u_aoj_c[2];
                                    graphics3 = GameEngine.graphics;
                                    text6 = GameEngine.um_b_243(64);
                                    var83 = var22 + 65 + (menuSprites[60].um_f_327(var72) << 1) + 20;
                                    int var95 = var71 + 8 + 5;
                                    int var96 = var83;
                                    String text11 = text6;
                                    Graphics g11 = graphics3;
                                    sprite.um_a_170(g11, text11, var96, var95, 20, true);
                                } else {
                                    sprite = u_aoj_c[2];
                                    graphics3 = GameEngine.graphics;
                                    text6 = GameEngine.um_b_243(65);
                                    var83 = var22 + 65 + (menuSprites[60].um_f_327(var72) << 1) + 20;
                                    int var99 = var71 + 8 + 5;
                                    int var100 = var83;
                                    String text12 = text6;
                                    Graphics g12 = graphics3;
                                    sprite.um_a_170(g12, text12, var100, var99, 20, true);
                                }

                                int screenHeight3 = DeviceConfig.screenHeight;
                                int screenWidth5 = DeviceConfig.screenWidth;
                                GameEngine.um_b_270(GameEngine.graphics, 0, 0, screenWidth5, screenHeight3);
                            }
                            break;
                        case 4:
                            u_aoj_c[1].um_a_72(1);
                            sprite = u_aoj_c[1];
                            Graphics graphics4 = GameEngine.graphics;
                            String text13 = GameEngine.um_b_243(63);
                            int var107 = DeviceConfig.screenWidth >> 1;
                            String text14 = text13;
                            Graphics g13 = graphics4;
                            sprite.um_a_170(g13, text14, var107, 6, 17, true);

                            for (int var110 = var19 - 1; var110 >= 0; var110--) {
                                int var111 = var110 + 1;
                                RaceEntity racer5 = um_d_301(u_ai_ab[var110]);
                                int var113 = u_ai_ad[racer5.racePosition];
                                int var114 = racer5.k_i_aq;
                                if (racer5.entityKind == 0 && !um_i_353()) {
                                    var114 = racer5.characterType;
                                    u_aoj_c[0].um_a_72(3);
                                    sprite = u_aoj_c[0];
                                    graphics4 = GameEngine.graphics;
                                    text13 = String.valueOf(var111);
                                    int var115 = var22 + 8;
                                    int var116 = var113 + 8;
                                    int var117 = var115;
                                    String text15 = text13;
                                    Graphics g14 = graphics4;
                                    sprite.um_a_170(g14, text15, var117, var116, 20, true);
                                } else {
                                    u_aoj_c[0].um_a_72(0);
                                    sprite = u_aoj_c[0];
                                    graphics4 = GameEngine.graphics;
                                    text13 = String.valueOf(var111);
                                    int var120 = var22 + 8;
                                    int var121 = var113 + 8;
                                    int var122 = var120;
                                    String text16 = text13;
                                    Graphics g15 = graphics4;
                                    sprite.um_a_170(g15, text16, var122, var121, 20, true);
                                }

                                sprite = menuSprites[60];
                                graphics4 = GameEngine.graphics;
                                int var125 = var22 + 65 - (menuSprites[60].um_f_327(var114) >> 1);
                                var111 = var113 + 21 - (menuSprites[60].um_g_336(var114) >> 1);
                                int var126 = var125;
                                int var127 = var114;
                                Graphics g16 = graphics4;
                                sprite.um_a_167(g16, var127, var126, var111, 0, 0, 0);
                                sprite = u_aoj_c[0];
                                graphics4 = GameEngine.graphics;
                                text13 = u_ai_P[u_ai_ab[var110]] + "";
                                var125 = var22 + 65 + (menuSprites[60].um_f_327(var114) << 1);
                                int var129 = var113 + 8;
                                int var130 = var125;
                                String text17 = text13;
                                Graphics g17 = graphics4;
                                sprite.um_a_170(g17, text17, var130, var129, 24, true);
                                u_aoj_c[2].um_a_72(0);
                                if (u_ai_P[u_ai_ab[var110]] > 1) {
                                    sprite = u_aoj_c[2];
                                    graphics4 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_243(64);
                                    var125 = var22 + 65 + (menuSprites[60].um_f_327(var114) << 1) + 20;
                                    int var133 = var113 + 8 + 5;
                                    int var134 = var125;
                                    String text18 = text13;
                                    Graphics g18 = graphics4;
                                    sprite.um_a_170(g18, text18, var134, var133, 20, true);
                                } else {
                                    sprite = u_aoj_c[2];
                                    graphics4 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_243(65);
                                    var125 = var22 + 65 + (menuSprites[60].um_f_327(var114) << 1) + 20;
                                    int var137 = var113 + 8 + 5;
                                    int var138 = var125;
                                    String text19 = text13;
                                    Graphics g19 = graphics4;
                                    sprite.um_a_170(g19, text19, var138, var137, 20, true);
                                }
                            }
                    }

                    if (um_i_353() && (u_z_K || u_z_L)) {
                        u_aoj_c[2].um_a_72(0);
                        sprite = u_aoj_c[2];
                        Graphics graphics5 = GameEngine.graphics;
                        String text20 = GameEngine.um_b_243(50);
                        int var143 = DeviceConfig.screenWidth >> 1;
                        int var144 = DeviceConfig.screenHeight - 10;
                        int var145 = var143;
                        String text21 = text20;
                        Graphics g20 = graphics5;
                        sprite.um_a_170(g20, text21, var145, var144, 3, true);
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
            u_z_al = true;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            um_g_338(milliToFixed(GameEngine.k_i_fe));
            if (justReleasedKey == 18 || km_C_10()) {
                um_g_337(46);
            }
        }

        if (var0 == 2) {
            GameEngine.graphics.setColor(0);
            GameEngine.graphics.fillRect(0, 0, screenWidth, screenHeight);
            String text = GameEngine.um_b_243(186);
            u_aoj_c[2].um_a_72(1);
            short[] shorts = u_aoj_c[2].um_a_153(text, 200);
            AnimatedSprite sprite = u_aoj_c[2];
            int var5 = u_i_cv;
            int screenCenterX2 = screenCenterX;
            short[] shorts2 = shorts;
            String text2 = text;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_171(graphics, text2, shorts2, screenCenterX2, var5, 0, -1, 3, -1);
            if (um_i_353()) {
                u_aoj_c[2].um_a_72(0);
                sprite = u_aoj_c[2];
                Graphics graphics2 = GameEngine.graphics;
                String text3 = GameEngine.um_b_243(22);
                int var12 = DeviceConfig.screenWidth >> 1;
                screenCenterX2 = DeviceConfig.screenHeight - 30;
                int var13 = var12;
                text2 = text3;
                Graphics g = graphics2;
                sprite.um_a_170(g, text2, var13, screenCenterX2, 3, true);
            }
        }
    }

    private static void um_J_30(int var0) throws Exception {
        if (var0 == 0) {
            showOnDisplay();
            um_c_285(-1, -1);
            GameEngine.mapKey(false, 50, 1);
            GameEngine.mapKey(false, 52, 3);
            GameEngine.mapKey(false, 54, 4);
            GameEngine.mapKey(false, 56, 2);
            GameEngine.mapKey(false, 53, 5);
            u_z_ar = false;
            saveGameData();
            InGamePromotion.um_a_151(GameEngine.um_b_243(149), 0);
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
                InGamePromotion.um_a_164(GameEngine.graphics);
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
                RaceEffects.effectPool[var6].um_a_85(33, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 3:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_85(34, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 4:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_85(30, 8, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 5:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_85(27, 0, 4200, 1);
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
                GameEngine.um_a_145(ints, 0, ints2, 0, var3);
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

    private static void um_a_215(int[] ints, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        if (var1 < var2 && var3 <= var4 && var5 <= var6) {
            var7 = DeviceConfig.screenWidth;
            var8 = DeviceConfig.screenHeight;
            if (var2 > 0 && var1 < var8) {
                var9 = u_i_cw;
                int var10 = u_i_cx;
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
                                    um_a_175(GameEngine.graphics, ints2, 0, var7, var10, var1, var7, var11, true);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static void um_a_190(boolean param0) { int var0 = param0 ? 1 : 0;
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

        for (var0 = 0; var0 < 15; var0++) {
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
            u_ai_aR[var25] = 0;
            u_ai_aI[var25] = 0;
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
                u_ai_aP[var25] = var27;
                u_ai_aQ[var25] = var26;
                u_ai_aR[var25] = var28;
            }

            if (var18 >= 200) {
                if ((var21 = var24 - convertFixedPointBits(var23, DeviceConfig.fixedPointShift, 10)) < 10) {
                    var21 = 10;
                }

                int maybeCameraPresetParam2 = maybeCameraPresetParam;
                u_ai_aM[var25] = Math.abs((maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var21);
                if (var21 < 200) {
                    var21 = 200;
                }

                int maybeCameraPresetParam3 = maybeCameraPresetParam;
                u_ai_aI[var25] = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var21;
            }

            var9 = nextSegment(var9);
            var10 += segmentCurve[var9];
            var11 = segmentSlope[var9] - cameraPitch;
        }

        u_ai_aR[var0] = 0;
        u_ai_aI[var0] = 0;
        if (var7 >= 200 && var15 > 0) {
            int maybeCameraPresetParam4 = maybeCameraPresetParam;
            int var32 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var7;
            var10 = maybeCameraPreset - GameEngine.fixedToInt(var8 * var32);
            int var33 = screenCenterX + GameEngine.fixedToInt(var6 * var32);
            var8 = GameEngine.fixedToInt((roadHalfWidth << 1) * var32);
            slotCameraX[var0] = var12;
            slotCameraDepth[var0] = var1;
            maybeSlotCameraY[var0] = var14;
            if (var8 < 25) {
                var33 += var8 - 25 >> 1;
                var8 = 25;
            }

            u_ai_aP[var0] = var33;
            u_ai_aQ[var0] = var10;
            u_ai_aR[var0] = var8;
            u_ai_aI[var0] = var32;
        }

        int var34 = 0;
        int var35 = -80;
        int var36 = 0;
        int var37 = u_i_eQ;
        if (u_i_eQ < u_ai_aQ[15]) {
            var37 = u_ai_aQ[15];
        }

        GameEngine.graphics.setColor(k_ai_al[5]);
        GameEngine.graphics.fillRect(0, 0, DeviceConfig.screenWidth, var37 + -80);
        if (u_i_eM >= 0) {
            if ((var6 = menuSprites[u_i_eM].um_a_62()) > 2) {
                if ((raceFrameCount & 2) == 0 && ++u_i_dW > var6 - 1) {
                    u_i_dW -= var6 - 1;
                }
            } else if (var6 > 1) {
                u_i_dW = 1;
            }

            boolean var38 = (raceFrameCount & 2) == 0 && var6 == 2 || var6 > 2;
            var35 = u_i_eN;
            AnimatedSprite sprite = menuSprites[u_i_eM];
            var34 = var37 + -80;
            var11 = u_i_eP;
            var15 = var35;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, var15, var11, var34, 0, 0, 0);
            if (var38) {
                sprite = menuSprites[u_i_eM];
                int var41 = var37 + -80;
                var8 = u_i_eP;
                var7 = u_i_dW;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_167(graphics2, var7, var8, var41, 0, 0, 0);
            }

            if (u_i_eP > 0) {
                sprite = menuSprites[u_i_eM];
                int var43 = u_i_eP - u_i_eR;
                var13 = var37 + -80;
                int var44 = var43;
                int var45 = var35;
                Graphics graphics3 = GameEngine.graphics;
                sprite.um_a_167(graphics3, var45, var44, var13, 0, 0, 0);
                if (var38) {
                    sprite = menuSprites[u_i_eM];
                    var43 = u_i_eP - u_i_eR;
                    int var47 = var37 + -80;
                    var45 = var43;
                    int var48 = u_i_dW;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.um_a_167(graphics4, var48, var45, var47, 0, 0, 0);
                }
            } else if (u_i_eP + u_i_eR < DeviceConfig.screenWidth) {
                sprite = menuSprites[u_i_eM];
                int var50 = u_i_eP + u_i_eR;
                int var51 = var37 + -80;
                int var52 = var50;
                int var53 = var35;
                Graphics graphics5 = GameEngine.graphics;
                sprite.um_a_167(graphics5, var53, var52, var51, 0, 0, 0);
                if (var38) {
                    sprite = menuSprites[u_i_eM];
                    var50 = u_i_eP + u_i_eR;
                    int var55 = var37 + -80;
                    int var56 = var50;
                    int var57 = u_i_dW;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.um_a_167(graphics6, var57, var56, var55, 0, 0, 0);
                }
            }
        }

        if (u_image_a != null) {
            var6 = u_image_a.getWidth();
            var12 = DeviceConfig.screenWidth / var6;

            for (int var59 = 0; var59 < var12; var59++) {
                GameEngine.graphics.drawImage(u_image_a, var59 * var6, var37 - 20, 0);
            }
        }

        um_e_323(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        var36 = 1;
        int var60 = 0;
        int var61 = 0;
        int var62 = 0;
        int var63 = 0;
        int var64 = 0;
        int var65 = 0;
        int var66 = 0;
        int var67 = 0;
        int var68 = 0;
        u_i_eH = u_i_fs;
        var35 = u_i_fs;
        var34 = u_i_fu - u_i_fm;
        var4 = u_i_fq;
        var3 = var34 + var4;
        int var69 = 0;
        int var70 = 0;
        int var71 = ((u_ab_s != null) ? 1 : 0);

        for (int var72 = 14; var72 >= 0; var72--) {
            boolean var73 = false;
            boolean var74 = false;
            int var75;
            if (u_ai_aR[var72] != 0 && u_ai_aR[var72 + 1] != 0 && Math.abs(var75 = u_ai_q[var72]) < u_i_ch) {
                var36 = slotSegmentIndex[var72];
                if (((var71) != 0)) {
                    var69 = u_ab_s[var36];
                    var70 = u_ab_s[(var36 + 1) % segmentCount];
                }

                u_ai_aJ[var72] = var35;
                u_ai_aK[var72] = var34;
                u_ai_aL[var72] = var4;
                var37 = u_ai_aP[var72];
                var9 = u_ai_aQ[var72];
                var10 = u_ai_aR[var72];
                var11 = u_ai_aP[var72 + 1];
                var6 = u_ai_aQ[var72 + 1];
                var12 = u_ai_aR[var72 + 1];
                int var76 = segmentRoadFlags[var36] & 1;
                int var77 = segmentRoadFlags[var36] >> 1 & 1;
                if (var76 <= 0 && var77 <= 0) {
                    var14 = var37;
                    var7 = var11;
                    var15 = var10;
                    var11 = var12;
                    u_ai_aN[var72] = -roadHalfWidth;
                    u_ai_aO[var72] = roadHalfWidth;
                } else if (var76 + var77 >= laneDivisions) {
                    var14 = var37 + (var10 >> 1);
                    var7 = var11 + (var12 >> 1);
                    var15 = 0;
                    var11 = 0;
                } else {
                    int var78 = var10 / laneDivisions;
                    var13 = var12 / laneDivisions;
                    var8 = var78 * var76;
                    int var79 = var13 * var76;
                    var14 = var37 + var8;
                    var15 = var10 - (var8 + var78 * var77);
                    var7 = var11 + var79;
                    var11 = var12 - (var79 + var13 * var77);
                    u_ai_aN[var72] = -roadHalfWidth + laneWidth * var76;
                    u_ai_aO[var72] = roadHalfWidth - laneWidth * var77;
                }

                if (var76 != var62 || var77 != var63) {
                    var66 = 0;
                }

                var62 = var76;
                var63 = var77;
                if (var9 >= u_i_ft && var6 <= u_i_fs) {
                    int var80;
                    if ((var8 = slotCameraDepth[var72]) > k_i_dI) {
                        var80 = (var8 - k_i_dI << 8) / (15360 - k_i_dI);
                    } else {
                        var80 = 0;
                    }

                    if (var6 < u_i_ft) {
                        var6 = u_i_ft;
                    }

                    if (u_ai_aL[var72] > 0) {
                        var37 = (var36 & 1) == 0 ? 0 : 1;
                        var61 = getRoadPaletteValue(2, var36, var37);
                        var60 = getRoadPaletteValue(1, var36, var37);
                        var61 = blendColors(k_i_dG, var61, var80);
                        var60 = blendColors(k_i_dG, var60, var80);
                        int roadPaletteValue = getRoadPaletteValue(2, var36, 2);
                        var12 = getRoadPaletteValue(1, var36, 2);
                        roadPaletteValue = blendColors(k_i_dG, roadPaletteValue, var80);
                        var12 = blendColors(k_i_dG, var12, var80);
                        if ((u_ab_q[var36] & 192) == 64) {
                            var13 = u_ab_q[var36] & 15;
                            var8 = u_aai_G[var13][var36 & 1] & 16777215;
                            boolean var82 = false;
                            boolean var83 = false;
                            var37 = (var36 + 1) % segmentCount;
                            if ((u_ab_q[var37] & 192) != 64) {
                                var82 = true;
                                var83 = true;
                                var66 = 0;
                            } else if ((u_ab_o[u_ab_q[var37] & 15] & 1) == 0 && (u_ab_o[var13] & 1) != 0) {
                                var82 = true;
                                var66 = 0;
                            } else if ((u_ab_o[u_ab_q[var37] & 15] & 2) == 0 && (u_ab_o[var13] & 2) != 0) {
                                var83 = true;
                                var66 = 0;
                            }

                            if (((var37 = u_aai_G[var13][var36 & 1]) & 16777215) != 16711935) {
                                var37 = blendColors(k_i_dH, var37, var80);
                            }

                            int var84 = u_ai_aT[var13];
                            int var85 = u_ai_aI[var72];
                            if ((var66 == 0)) {
                                var67 = 0;
                                var68 = 0;
                                byte var86 = u_ab_o[var13];
                                var76 = u_ai_aI[var72 + 1];
                                var80 = GameEngine.fixedToInt(var84 * var76);
                                if ((var86 & 1) != 0) {
                                    var64 = var7 - var80;
                                    var67 = 1;
                                }

                                if ((var86 & 2) != 0) {
                                    var65 = var7 + var11 + var80;
                                    var68 = 1;
                                }

                                var66 = 1;
                            }

                            var84 = GameEngine.fixedToInt(var84 * var85);
                            var10 = 0;
                            if (var8 != 1193046) {
                                if (((var67) != 0)) {
                                    var80 = var64;
                                    var64 = var8 = var14 - var84;
                                    int var87 = var14 + 4;
                                    int var88 = var7 + 4;
                                    int var89 = var12;
                                    boolean var90 = var82;
                                    int var91 = var37;
                                    int var92 = var60;
                                    int var93 = var34;
                                    int var94 = var6;
                                    int var95 = var9;
                                    int var96 = var88;
                                    int var97 = var87;
                                    int var98 = var80;
                                    int var99 = var8;
                                    int var100 = var95;
                                    int var101;
                                    int var102;
                                    int var103;
                                    if (var98 > var99) {
                                        if (var99 < var93) {
                                            var100 = var94 + (var95 - var94) * (var93 - var98) / (var99 - var98) + 1;
                                            var99 = var93;
                                        }

                                        var100--;
                                        var101 = var99;
                                        var103 = var100;
                                        var102 = var98;
                                    } else {
                                        if (var98 < var93) {
                                            var98 = var93;
                                        }

                                        var101 = var98;
                                        var103 = var94;
                                        var102 = var99;
                                    }

                                    int var104;
                                    if ((var104 = Math.max(var97, var96)) > var93) {
                                        if (var102 > var93) {
                                            if (var90) {
                                                GameEngine.graphics.setColor(var89);
                                                int var105 = var98;
                                                fillRectClipped(0, var94, Math.max(var99, var105), u_i_fs - var94);
                                            }

                                            if (var99 > var98) {
                                                GameEngine.graphics.setColor(var91);
                                                um_a_90(var102, var100, var98, var94, var101, var100);
                                                fillRectClipped(var101, var100, var102 - var101, u_i_fs - var100);
                                            }

                                            GameEngine.graphics.setColor(var92);
                                            um_a_90(var102, var100, var98, var94, var99, var103);
                                            if (var100 != var95) {
                                                fillRectClipped(var101, var100, var102 - var101, var95 - var100);
                                            }
                                        }

                                        GameEngine.graphics.setColor(var92);
                                        if (var104 > var102) {
                                            fillRectClipped(var102, var94, var104 - var102, var95 - var94);
                                        }
                                    }

                                    var73 = true;
                                    int var106 = var7;
                                    var10 = Math.max(var14, var106);
                                }

                                if (((var68) != 0)) {
                                    var80 = var65;
                                    var65 = var8 = var14 + var15 + var84;
                                    int var107 = var14 + var15 - 4;
                                    int var108 = var7 + var11 - 4;
                                    int var109 = roadPaletteValue;
                                    boolean var110 = var83;
                                    int var111 = var37;
                                    int var112 = var61;
                                    int var113 = var3;
                                    int var114 = var10;
                                    int var115 = var6;
                                    int var116 = var9;
                                    int var117 = var108;
                                    int var118 = var107;
                                    int var119 = var80;
                                    int var120 = var8;
                                    int var121 = var116;
                                    int var122;
                                    int var123;
                                    int var124;
                                    if (var119 < var120) {
                                        if (var120 > var113) {
                                            var121 = var115 + (var116 - var115) * (var113 - var119) / (var120 - var119) + 1;
                                            var120 = var113;
                                        }

                                        var121--;
                                        var122 = var120;
                                        var123 = var119;
                                        var124 = var121;
                                    } else {
                                        if (var119 > var113) {
                                            var119 = var113;
                                        }

                                        var122 = var119;
                                        var123 = var120;
                                        var124 = var115;
                                    }

                                    int var125;
                                    if ((var125 = Math.min(var118, var117)) < var113) {
                                        if (var123 < var113) {
                                            if (var110) {
                                                GameEngine.graphics.setColor(var109);
                                                int var126 = var119;
                                                int var127 = Math.min(var120, var126);
                                                int var128 = var119;
                                                fillRectClipped(var127, var115, u_i_fq - Math.min(var120, var128), u_i_fs - var115);
                                            }

                                            if (var120 < var119) {
                                                GameEngine.graphics.setColor(var111);
                                                um_a_90(var123, var121, var119, var115, var122, var121);
                                                fillRectClipped(var123, var121, var122 - var123, u_i_fs - var121);
                                            }

                                            GameEngine.graphics.setColor(var112);
                                            um_a_90(var123, var121, var119, var115, var120, var124);
                                            if (var121 != var116) {
                                                fillRectClipped(var119, var121, var122 - var123, var116 - var121);
                                            }
                                        }

                                        GameEngine.graphics.setColor(var112);
                                        if (var125 < var123) {
                                            if (var125 < var114) {
                                                var125 = var114;
                                            }

                                            fillRectClipped(var125, var115, var123 - var125, var116 - var115);
                                        }
                                    }

                                    var74 = true;
                                }
                            } else {
                                if (((var67) != 0)) {
                                    var73 = true;
                                }

                                if (((var68) != 0)) {
                                    var74 = true;
                                }
                            }
                        }

                        int var129 = var70;
                        int var130 = var69;
                        int var131 = var61;
                        int var132 = var60;
                        int var133 = var3;
                        int var134 = var34;
                        int var135 = var6;
                        int var136 = var9;
                        int var137 = var11;
                        int var138 = var15;
                        int var139 = var7;
                        int var140 = var14;
                        boolean var141 = var74;
                        boolean var142 = var73;
                        boolean groundHillFalling = isGroundHillFalling(var130);
                        boolean groundHillFalling2 = isGroundHillFalling(var129);
                        var130 = (var130 & 127) << 1;
                        var129 = (var129 & 127) << 1;
                        boolean var145 = var130 != 0 && !groundHillFalling;
                        boolean var146 = var129 != 0 && !groundHillFalling2;
                        if (!var142) {
                            int var147 = Math.min(Math.max(var140, var139) + 4, var133);
                            if (var134 < var147) {
                                int var148 = var132;
                                GameEngine.graphics.setColor(var132);
                                if (!groundHillFalling && !groundHillFalling2) {
                                    fillRectClipped(var134, var135, var147 - var134, var136 - var135);
                                } else if (var130 != 0 && var140 > var134) {
                                    int var149 = var136 - GameEngine.fixedToInt(GameEngine.tan(var130) * (var140 - var134 + 4));
                                    if (var136 >= u_i_fs && var149 < u_i_fs) {
                                        int var150 = u_i_fG;
                                        GameEngine.graphics.setColor(var150);
                                        um_a_90(var134, var149, var134, var136, var140, var136);
                                    }

                                    GameEngine.graphics.setColor(var148);
                                    um_a_90(var134, var149, var140, var136, var139, var135);
                                    if (var129 != 0) {
                                        int var151;
                                        if ((var151 = var135 - GameEngine.fixedToInt(GameEngine.tan(var129) * (var139 - var134 + 4))) < var149) {
                                            um_a_90(var134, var149, var139, var135, var134, var151);
                                        }
                                    } else if (var135 < var149) {
                                        um_a_90(var134, var135, var134, var149, var139, var135);
                                    }
                                } else {
                                    fillRectClipped(var134, var135, var147 - var134, var136 - var135);
                                    if (var129 != 0) {
                                        int var152 = var135 - GameEngine.fixedToInt(GameEngine.tan(var129) * (var139 - var134 + 4));
                                        um_a_90(var134, var152, var134, var135, var139, var135);
                                    }
                                }
                            }
                        }

                        if (!var141) {
                            var140 += var138;
                            var139 += var137;
                            int var153 = Math.max(Math.min(var140, var139) - 4, var134);
                            if (var133 > var153) {
                                int var154 = var131;
                                GameEngine.graphics.setColor(var131);
                                if (!var145 && !var146) {
                                    fillRectClipped(var153, var135, var133 - var153, var136 - var135);
                                } else if (var130 != 0 && var140 < var133) {
                                    int var155 = var136 - GameEngine.fixedToInt(GameEngine.tan(var130) * (var133 - var140 + 4));
                                    GameEngine.graphics.setColor(var154);
                                    if (var136 >= u_i_fs && var155 < u_i_fs) {
                                        int var156 = u_i_fH;
                                        GameEngine.graphics.setColor(var156);
                                        um_a_90(var140, var136, var133, var136, var133, var155);
                                    }

                                    um_a_90(var140, var136, var133, var155, var139, var135);
                                    if (var129 != 0) {
                                        int var157;
                                        if (var133 > var139
                                            && (var157 = var135 - GameEngine.fixedToInt(GameEngine.tan(var129) * (var133 - var139 + 4))) < var155) {
                                            um_a_90(var139, var135, var133, var155, var133, var157);
                                        }
                                    } else if (var135 < var155) {
                                        um_a_90(var139, var135, var133, var155, var133, var135);
                                    }
                                } else {
                                    fillRectClipped(var153, var135, var133 - var153, var136 - var135);
                                    if (var129 != 0 && var133 > var139) {
                                        int var158 = var135 - GameEngine.fixedToInt(GameEngine.tan(var129) * (var133 - var139 + 4));
                                        um_a_90(var133, var158, var139, var135, var133, var135);
                                    }
                                }
                            }
                        }
                    }
                }

                if (var9 >= u_i_fs) {
                    if ((var71 != 0) && u_ab_s[var36] != 0) {
                        u_i_fG = var60;
                        u_i_fH = var61;
                    } else {
                        u_i_fG = 16711935;
                        u_i_fH = 16711935;
                    }
                }

                if (var72 + 1 < 15) {
                    var36 = slotSegmentIndex[var72 + 1];
                }

                if ((u_ab_q[var36] & 32) != 0) {
                    var66 = 0;
                }
            }
        }

        u_ai_aK[15] = var34;
        u_ai_aL[15] = var4;

        for (int var159 = 0; var159 < racers.length; var159++) {
            projectRaceEntity(racers[var159], true);
        }

        for (int var160 = 0; var160 < itemProjectiles.length; var160++) {
            if (itemProjectiles[var160].isActive) {
                projectRaceEntity(itemProjectiles[var160], true);
            }
        }

        if (u_i_dQ == 1) {
            u_i_eb = u_i_eV + 70;
            u_i_ec = (u_i_ec = u_i_eU + 167) % u_i_eY;

            while (u_i_ec < 0) {
                u_i_ec = u_i_ec + u_i_eY;
            }

            boolean var161;
            label840: {
                byte var162 = segmentRoadsideImage[playerRacer.segmentIndex << 1];
                if (k_as_j[var162] != 5 && k_as_j[var162] != 11 && k_as_j[var162] != 6) {
                    byte var163 = 0;
                    if (raceTrackIndex[var163] != 3) {
                        var161 = true;
                        break label840;
                    }
                }

                var161 = false;
            }

            u_z_ab = var161;
            if (u_i_ec >= -20 && u_i_ec <= 0 + u_i_fq + 20) {
                u_i_ea = var4 = u_i_ec - (0 + u_i_fq / 2);
            } else {
                u_i_ea >>= 1;
                u_z_ab = false;
            }
        }

        boolean var164 = false;
        if (u_i_Y > 0 && (u_i_Y = u_i_Y - frameDeltaFixed) < 0) {
            u_i_Y = 0;
        }

        u_z_a = false;
        u_i_ci = (slotCameraX[3] - slotCameraX[0]) / 10;

        for (int var165 = 12; var165 >= 0; var165--) {
            for (byte var166 = 0; var166 <= (var164 ? 16 : 0); var166 += 16) {
                var35 = var165 + var166;
                var34 = slotSegmentIndex[var35];
                um_e_323(0, 0, DeviceConfig.screenWidth, u_ai_aJ[var35]);
                if ((var166 == 0 || slotSegmentIndex[var35] != slotSegmentIndex[var35 - var166]) && Math.abs(var60 = u_ai_q[var35]) < u_i_ch) {
                    for (int var167 = 0; var167 < objectSlotsPerSegment; var167++) {
                        short var168;
                        if ((var168 = u_as_b[var34 * objectSlotsPerSegment + var167]) != 0
                            && var35 <= var166 + 15
                            && (var168 & '\uf000') == 4096
                            && (var168 & 768) != 0) {
                            drawSceneryObjectIfVisible(var168, var35, 0);
                        }
                    }
                }
            }
        }

        int var169 = 1;
        u_i_eH = u_i_fs;
        int var170 = u_i_fs;
        var62 = u_i_fu - u_i_fm;
        var63 = u_i_fq;

        for (int var171 = 0; var171 < 15; var171++) {
            int var172;
            if (u_ai_aR[var171] != 0 && u_ai_aR[var171 + 1] != 0 && Math.abs(var172 = u_ai_q[var171]) < u_i_ch) {
                var65 = slotSegmentIndex[var171];
                u_ai_aJ[var171] = var170;
                u_ai_aK[var171] = var62;
                u_ai_aL[var171] = var63;
                var66 = u_ai_aP[var171];
                var67 = u_ai_aQ[var171];
                var68 = u_ai_aR[var171];
                int var173 = u_ai_aP[var171 + 1];
                int var174 = u_ai_aQ[var171 + 1];
                var69 = u_ai_aR[var171 + 1];
                int var175 = segmentRoadFlags[var65] & 1;
                int var176 = segmentRoadFlags[var65] >> 1 & 1;
                if (var67 >= u_i_ft && var174 <= u_i_fs) {
                    if (var67 < var174) {
                        if (var67 < var170) {
                            var170 = var67 + 1;
                        }

                        u_ai_aJ[var171] = var170;
                    } else if (var67 >= var174) {
                        var37 = var67;
                        if (var67 >= u_i_eH) {
                            var37 = u_i_eH - 1;
                        } else if (var37 >= u_i_fs) {
                            var37 = u_i_fs - 1;
                        }

                        if (var174 < u_i_ft) {
                            var174 = u_i_ft;
                        }

                        if (var37 >= var174 && u_ai_aL[var171] > 0) {
                            var12 = (var173 - var66 << 16) / (var174 - var67 - 1);
                            var8 = (var69 - var68 << 16) / (var174 - var67 - 1);
                            int var177 = (var66 << 16) + (var37 - var67) * var12;
                            int var178 = (var68 << 16) + (var37 - var67) * var8;
                            if (var175 + var176 >= laneDivisions) {
                                u_i_eH = var174;
                            } else {
                                if (segmentRoadsideImage[(var65 << 1) + 1] != 6) {
                                    Image[] images = k_aaimage_a[segmentRoadsideImage[var65 << 1]];

                                    while (var37 >= var174) {
                                        int var180 = 0;

                                        Image image;
                                        int var182;
                                        int var183;
                                        do {
                                            var182 = var70 = var178 >> 16;
                                            var70 >>= 1;
                                            var70 -= 25;
                                            if ((var70 = (var70 >> 3) + var180++) >= images.length - 1) {
                                                var70 = images.length - 1;
                                                var183 = (image = images[var70]).getWidth() << 1;
                                                break;
                                            }

                                            if (var70 < 0) {
                                                var70 = 0;
                                            }
                                        } while ((var183 = (image = images[var70]).getWidth() << 1) < var182);

                                        int var184 = var183 - var182;
                                        int var185 = var177 >> 16;
                                        int var186 = var184 >> 1;
                                        int var187 = k_as_k[var70] * var175;
                                        var185 += var187;
                                        int var188;
                                        var182 = (var188 = var182 - var187) - var176 * k_as_k[var70];
                                        int var189;
                                        if ((var189 = var185 - u_ai_aK[var171]) < 0) {
                                            var182 += var189;
                                            var186 -= var189;
                                            var185 = u_ai_aK[var171];
                                        }

                                        if ((var189 = u_ai_aK[var171] + u_ai_aL[var171] - (var185 + var182)) < 0) {
                                            var182 += var189;
                                        }

                                        if (var182 > 0) {
                                            int var190 = var182;
                                            if (var186 + var190 > image.getWidth()) {
                                                var190 = image.getWidth() - var186;
                                            }

                                            if (var185 + var190 > 0) {
                                                GameEngine.graphics.setClip(var185, var37, var190, 1);
                                                GameEngine.graphics.drawImage(image, var185 - var186, var37, 0);
                                                GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                                            }

                                            if (var185 + var190 < DeviceConfig.screenWidth) {
                                                int var191 = var182 - var190;
                                                GameEngine.drawRegion(image, image.getWidth() - var191, 0, var191, 1, 2, var185 + var190, var37, 20);
                                            }
                                        }

                                        var37--;
                                        var177 -= var12;
                                        var178 -= var8;
                                    }
                                } else {
                                    GameEngine.graphics.setColor(4009287);
                                    GameEngine.graphics.fillRect(-10, var174, screenWidth + 20, var67 - var174);
                                }

                                u_i_eH = var37 + 1;
                            }
                        }
                    }
                }
            }
        }

        u_ai_aK[15] = var62;
        u_ai_aL[15] = var63;

        for (int var192 = 12; var192 >= 0; var192--) {
            for (byte var193 = 0; var193 <= (var164 ? 16 : 0); var193 += 16) {
                var35 = var192 + var193;
                if ((var193 == 0 || slotSegmentIndex[var35] != slotSegmentIndex[var35 - var193]) && Math.abs(var61 = u_ai_q[var35]) < u_i_ch) {
                    um_e_323(0, 0, DeviceConfig.screenWidth, u_ai_aJ[var35]);
                    var34 = slotSegmentIndex[var35];
                    var37 = slotCameraDepth[var35];
                    if (var34 == 0 && var37 > 200) {
                        var6 = 16777215;
                        drawStartLineRow(3, var35, var6);
                        drawStartLineRow(2, var35, var6);
                        drawStartLineRow(1, var35, var6);
                        drawStartLineRow(0, var35, var6);
                    }

                    for (int var194 = 0; var194 < objectSlotsPerSegment; var194++) {
                        short var195;
                        if ((var195 = u_as_b[var34 * objectSlotsPerSegment + var194]) != 0 && var35 <= var193 + 15) {
                            if ((var195 & '\uf000') == 20480) {
                                drawSceneryObjectIfVisible(7, var35, -2560 + ((var195 & 15) << 9));
                            } else if ((var195 & '\uf000') == 28672) {
                                drawSceneryObjectIfVisible(8, var35, -1536 + ((var195 & 15) << 9));
                            } else if ((var195 & '\uf000') != 16384 && (var195 & '\uf000') != 40960) {
                                if ((var195 & '\uf000') == 4096) {
                                    var169 = (((var195 & 255) == u_i_U) ? 1 : 0);
                                    boolean var196 = (var195 & 2048) != 0;
                                    if ((var195 & 255) > 3 && (var169 == 0)) {
                                        if ((var195 & 768) == 0) {
                                            drawSceneryObjectIfVisible(var195, var35, 0);
                                        }
                                    } else if (selectedEventCategory == 0 && (var169 != 0) && (var169 != 0) && u_ai_p[var34] != 1) {
                                        if (var196) {
                                            if (u_i_T > roadHalfWidth - laneWidth || u_i_T < -roadHalfWidth + laneWidth) {
                                                u_i_T = (u_i_dO = -u_i_dO) > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints = RaceEffects.projectToScreen(var35, u_i_T, 0, 0);
                                            var37 = u_i_dO > 0 ? 1 : 0;
                                            if (ints != null && movingHazardAnimator != null) {
                                                movingHazardAnimator.um_b_253(ints[0], ints[1], Math.min(ints[2], 4096), var37);
                                            }

                                            if (gameState == 42) {
                                                u_i_T = u_i_T + u_i_dO;
                                            }
                                        } else {
                                            if (u_i_S > roadHalfWidth - laneWidth || u_i_S < -roadHalfWidth + laneWidth) {
                                                u_i_S = (u_i_dN = -u_i_dN) > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints2 = RaceEffects.projectToScreen(var35, u_i_S, 0, 0);
                                            var37 = u_i_dN > 0 ? 1 : 0;
                                            if (ints2 != null && movingHazardAnimator != null) {
                                                movingHazardAnimator.um_b_253(ints2[0], ints2[1], Math.min(ints2[2], 4096), var37);
                                            }

                                            if (gameState == 42) {
                                                u_i_S = u_i_S + u_i_dN;
                                            }
                                        }
                                    }
                                } else if ((var195 & '\uf000') == 8192) {
                                    var170 = var35;
                                    var169 = var195;
                                    var62 = (var195 & 3840) >> 8;
                                    byte var199 = 0;
                                    if (raceVariantIndex[var199] == var62) {
                                        var63 = var169 & 255;
                                        var199 = 0;
                                        int[][] ints3 = eventExtraInts[raceTrackIndex[var199]];
                                        var199 = 0;
                                        var65 = ((var64 = ints3[raceVariantIndex[var199]][var63]) & 28672) >> 12;
                                        boolean var201 = (var64 & 256) != 0;
                                        boolean var202 = (var64 & 32768) != 0;
                                        if ((
                                                var65 == playerRacer.lap
                                                    || var202
                                                    || var65 == playerRacer.lap + 1
                                                        && playerRacer.segmentIndex + 15 >= segmentCount + slotSegmentIndex[var170]
                                            )
                                            && (var201 && u_i_dQ == 2 || !var201)) {
                                            var68 = var64 & 3072;
                                            if ((var64 & 0xFF000000) == -16777216) {
                                                int var203;
                                                switch (var203 = var64 & 0xFF) {
                                                    case 1:
                                                        if (selectedEventCategory != 6 || tutorialStep == 4) {
                                                            var4 = var64;
                                                            var71 = var170;
                                                            var3 = (var4 & 983040) >> 16;
                                                            var4 = -1536 + (var3 << 9);
                                                            int[] ints4;
                                                            if ((ints4 = RaceEffects.projectToScreen(var71, var4, 0, 0)) != null
                                                                && RaceEffects.k_ob_a != null
                                                                && (u_ab_c[slotSegmentIndex[var71]] & 1 << var3) == 0) {
                                                                if (u_ai_d[var3] != -99999) {
                                                                    u_ai_d[var3] = var4;
                                                                }

                                                                u_z_a = true;
                                                                RaceEffects.k_ob_a.um_b_253(ints4[0], ints4[1], Math.min(ints4[2], 4096), 0);
                                                            }
                                                        }
                                                        break;
                                                    case 2:
                                                    case 10:
                                                        if (var203 == 10
                                                            ? selectedEventCategory != 6 || tutorialStep >= 8
                                                            : selectedEventCategory != 6 || tutorialStep >= 7) {
                                                            boolean var205 = var203 == 10;
                                                            var4 = var64;
                                                            var71 = var170;
                                                            var4 = (var4 & 983040) >> 16;
                                                            int var206 = -1536 + (var4 << 9);
                                                            int[] ints5;
                                                            if ((ints5 = RaceEffects.projectToScreen(var71, var206, 0, 0)) != null
                                                                && RaceEffects.sharedAnimatorB != null
                                                                && RaceEffects.sharedAlphaAnimatorB != null
                                                                && (u_ab_d[slotSegmentIndex[var71]] & 1 << var4) == 0) {
                                                                if (var205) {
                                                                    RaceEffects.sharedAlphaAnimatorB
                                                                        .um_b_253(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                } else {
                                                                    RaceEffects.sharedAnimatorB.um_b_253(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case 3:
                                                    case 11:
                                                        if (selectedEventCategory != 6) {
                                                            int var208 = laneWidth >> 1;
                                                            var69 = (var64 & 983040) >> 16;
                                                            drawBoostPad(var208 + var69 * laneWidth - roadHalfWidth, var170, var203 == 11);
                                                        }
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 9:
                                                    default:
                                                        break;
                                                    case 7:
                                                        if (selectedEventCategory != 6 || tutorialStep >= 8) {
                                                            drawSceneryObjectIfVisible(7, var170, -2560 + ((var64 & 983040) >> 16 << 9));
                                                        }
                                                        break;
                                                    case 8:
                                                        drawSceneryObjectIfVisible(8, var170, -1536 + ((var64 & 983040) >> 16 << 9));
                                                }
                                            } else if ((var64 & 0xFF) > 3) {
                                                um_h_350(var64, var170, 0, var68);
                                            }
                                        }
                                    }
                                }
                            } else if (selectedEventCategory != 6) {
                                var169 = laneWidth >> 1;
                                int var209 = var195 & 15;
                                drawBoostPad(var169 + var209 * laneWidth - roadHalfWidth, var35, (var195 & '\uf000') == 40960);
                            }
                        }
                    }

                    if (dynamicRoadObjects != null) {
                        for (byte var210 = 0; var210 < dynamicRoadObjects.length; var210 += 4) {
                            var169 = dynamicRoadObjects[var210] & 65535;
                            int var211 = dynamicRoadObjects[var210] >>> 24;
                            var13 = dynamicRoadObjects[var210] >> 16 & 0xFF;
                            int[] ints6;
                            if (var169 == var34
                                && (
                                        ints6 = RaceEffects.projectToScreen(
                                            var35, dynamicRoadObjects[var210 + 1], dynamicRoadObjects[var210 + 2], dynamicRoadObjects[var210 + 3]
                                        )
                                    )
                                    != null) {
                                switch (var211) {
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                        RaceEffects.um_a_89(var13, ints6[0], ints6[1], Math.min(ints6[2] << 1, 4096), 1);
                                        break;
                                    default:
                                        new StringBuffer().append("some added item to be draw. type:").append(var211);
                                }
                            }
                        }
                    }
                }
            }

            for (byte var213 = 0; var213 <= (var164 ? 16 : 0); var213 += 16) {
                var35 = var192 + var213;
                um_e_323(0, 0, DeviceConfig.screenWidth, u_ai_aJ[var35]);
                int var214;
                if ((var213 == 0 || slotSegmentIndex[var35] != slotSegmentIndex[var35 - var213])
                    && Math.abs(var214 = u_ai_q[var35]) < u_i_ch
                    && var35 <= var213 + 15) {
                    RaceEntity[] var215 = u_aaoq_a[var35];
                    short var216 = u_as_n[var35];

                    for (int var217 = 0; var217 < var216; var217++) {
                        var215[var217].um_a_63();
                    }
                }
            }
        }

        um_e_323(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        RaceEffects.um_h_343();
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

    static int um_f_327(int var0) {
        return maybeBranchTableA[2];
    }

    static int um_g_336(int var0) {
        return maybeBranchTableA[3];
    }

    static int um_h_345(int var0) {
        return maybeBranchTableB[0];
    }

    static int um_i_354(int var0) {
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
                    short var4 = u_as_n[var2];
                    RaceEntity[] var5 = u_aaoq_a[var2];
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

    private static void um_f_331(int var0, int var1) {
        int var2 = var0 - u_i_fm;
        int var3 = var1 - u_i_fn;
        int var4 = var2;
        GameEngine.graphics.translate(var4, var3);
        u_i_fm = var0;
        u_i_fn = var1;
    }

    private static void um_e_323(int var0, int var1, int var2, int var3) {
        int var4 = 0 - u_i_fm;
        var1 -= u_i_fn;
        var0 = var4;
        GameEngine.um_b_270(GameEngine.graphics, var0, var1, var2, var3);
    }

    private static void fillRectClipped(int var0, int var1, int var2, int var3) {
        int var4;
        int var5 = (var4 = GameEngine.um_a_163(GameEngine.graphics)) + GameEngine.um_c_293(GameEngine.graphics);
        int var6;
        int var7 = (var6 = GameEngine.um_b_268(GameEngine.graphics)) + GameEngine.um_d_312(GameEngine.graphics);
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

    static void um_a_175(Graphics g, int[] ints, int var2, int var3, int var4, int var5, int var6, int var7, boolean param8) { int var8 = param8 ? 1 : 0;
        if ((var8 = ((var6 * var7))) <= 1024) {
            int[] ints2 = um_a_65();

            for (int var10 = 0; var10 < var8; var10++) {
                ints2[var10] = ints[var10];
            }

            ints = ints2;
            GameEngine.um_a_176(g, ints, 0, var3, var4, var5, var6, var7, true, true, 0);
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
                GameEngine.um_a_176(g, ints4, 0, var3, var4, var18, var6, var17, true, true, 0);
            }
        }
    }

    private static void drawSpeedLines() {
        if (playerRacer.boostTimer > 0) {
            int var0 = u_i_fq - 2;
            int var1 = u_i_fr - 2;
            int var2 = var0;
            int var3 = 1;
            int var4 = 1;
            int var5 = 1 - u_i_fm;
            var3 -= u_i_fn;
            var4 = var5;
            GameEngine.um_a_166(GameEngine.graphics, var4, var3, var2, var1);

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
                        120 + GameEngine.fixedToInt(var2 * 20),
                        170 + GameEngine.fixedToInt(var1 * 20),
                        120 - u_i_ci + GameEngine.fixedToInt(var2 * var8),
                        170 + GameEngine.fixedToInt(var1 * var8)
                    );
                }
            }

            um_e_323(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        }
    }

    private static void randomizeSpeedLines() {
        for (int var0 = 0; var0 < 10; var0++) {
            u_aai_i[var0][0] = GameEngine.randomRange(0, GameEngine.ANGLE_FULL_CIRCLE);
            u_aai_i[var0][1] = GameEngine.randomRange(0, 50);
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
            u_aai_j = new int[var0 = um_i_351()][24];
            u_aaai_c = new int[var0][2][];

            try {
                GameEngine.um_a_148("/3");

                for (int var1 = 0; var1 < var0; var1++) {
                    GameEngine.um_w_428(var1);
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

    static RaceEntity um_a_71(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (racers[var1].racerId == var0) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void um_F_16() {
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

    private static void um_G_19() {
        if (u_ai_af != null) {
            u_ai_af = null;
        }

        u_ai_af = new int[10];

        for (int var0 = 0; var0 < u_ai_af.length; var0++) {
            u_ai_af[var0] = -1;
        }

        u_ai_af[0] = u_i_bw;
        u_i_cj = 1;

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
                    u_ai_af[u_i_cj] = var13;
                    u_i_cj++;
                    var4 = var13;
                } else {
                    var4 = -1;
                }

                var2 = var4;
                racers[var1].k_i_aq = var2;
            } while (racers[var1].k_i_aq == -1);

            racers[var1].spriteId = getDriverSpriteId(var2);
            racers[var1].maybeSecondarySpriteId = getDriverSecondarySpriteId(var2);
            racers[var1].driverName = GameEngine.um_b_243(getDriverNameTextId(var2));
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

        UCls_c.um_b_251(playerSpriteId, 4, 4);

        for (int var1 = 43; var1 <= 48; var1++) {
            UCls_c.um_a_81(playerSpriteId, var1, 4);
        }

        UCls_c.um_a_81(playerSpriteId, 23, 4);
        UCls_c.um_b_251(playerSpriteId, 2, 4);
        UCls_c.um_b_251(playerSpriteId, 5, 4);
        RaceEntity.k_ok_a = menuSprites[playerSpriteId];
        RaceEntity.k_ok_b = menuSprites[51];
        RaceEntity.k_i_aa = menuSprites[playerSpriteId].um_a_67(2);
        RaceEntity.k_ok_c = menuSprites[56];
        RaceEntity.k_oo_g = new AlphaSpriteAnimator(playerSpriteId, 2, RacerTuning.WALL_CRASH_TIME, 1, false);
        RaceEntity.k_oo_h = new SpriteAnimator(52, 0, RacerTuning.WALL_CRASH_TIME, 1, false);
    }

    private static void km_ae_362() {
        for (int var0 = 0; var0 < racers.length; var0++) {
            int var1 = racers[var0].spriteId;
            if (racers[var0].spriteId != playerSpriteId) {
                racers[var0].paletteIndex = 0;
                racers[var0].allStarAnimFrameCount = menuSprites[var1].um_a_67(3);
                racers[var0].allStarLoopFrames = 1;
                menuSprites[racers[var0].spriteId].um_a_82(0, 1, 127);
                UCls_c.um_a_103(var1, 5, 4, true);
                UCls_c.um_a_103(var1, 2, 4, true);
            }
        }

        for (int i = 0; i < um_i_351(); i++) {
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

    private static void um_K_31() {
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

        for (int var0 = 0; var0 < u_ai_ae.length; var0++) {
            requireMenuSprite(u_ai_ae[var0]);
        }

        byte var1 = 0;
        if (raceEventType[var1] == 4) {
            requireMenuSprite(38);
        }

        for (int i = 0; i < um_i_351(); i++) {
            requireMenuSpriteWith(getDriverSpriteId(i), 1, false, false);
        }

        requireMenuSpriteWith(52, 1, false, false);
        requireMenuSprite(58);
        requireMenuSprite(63);
    }

    private static void releaseResultPicture(SoundManager var0) {
        if (var0 != null) {
            if (var0.sprite != null) {
                var0.sprite.um_a_63();
            }

            var0.sprite = null;
        }
    }

    private static void um_K_33(int var0) {
        switch (var0) {
            case 19:
                UCls_c.um_a_78(61, 22);
                prepareMenuSprite(61);
                return;
            case 20:
                prepareMenuSprite(13);
                prepareMenuSprite(14);
                menuSprites[11].um_a_85(0, 0, -1, -1);
                menuSprites[11].um_b_240();
                if (selectedEventCategory == 6) {
                    prepareMenuSprite(12);
                    return;
                }
                break;
            case 21:
                prepareMenuSprite(51);
                return;
            case 22:
                menuSprites[52].um_a_85(0, 0, -1, -1);
                menuSprites[52].um_b_240();
                menuSprites[31].um_a_78(0, 187);
                return;
            case 23:
                menuSprites[58].um_b_248(0, 1);
                prepareMenuSprite(58);
                return;
            case 24:
                var0 = -872415232 | maybeOverlayColor & 16777215;
                menuSprites[54].um_a_78(0, var0);
                prepareMenuSprite(54);
                prepareMenuSprite(63);
                menuSprites[63].um_a_85(0, 0, -1, -1);
                menuSprites[63].um_b_240();
                return;
            case 25:
                AnimatedSprite sprite;
                (sprite = menuSprites[25]).um_a_81(0, 18, -1);

                for (int var2 = 0; var2 <= 17; var2++) {
                    AnimatedSprite sprite2 = menuSprites[25];
                    int var4 = var2;
                    sprite2.um_a_81(0, var4, -1);
                }
            case 26:
        }
    }

    private static void um_b_273(boolean param0) { int var0 = param0 ? 1 : 0;
        switch (k_i_j) {
            case 0:
                if (((var0) != 0)) {
                    um_c_296(false);
                } else {
                    u_aaai_e = null;
                    unloadMenuSprite(1);
                    unloadMenuSprite(2);
                    unloadMenuSprite(10);
                    unloadMenuSprite(59);

                    for (int i = 0; i < um_i_351(); i++) {
                        if ((var0 = ((getDriverSpriteId(i)))) >= 0) {
                            unloadMenuSprite(var0);
                        }

                        int var2;
                        if ((var2 = getDriverPortraitSpriteId(i)) >= 0 && i != u_i_bQ) {
                            unloadMenuSprite(var2);
                        }
                    }

                    u_aimage_b[3] = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }
                }

                byte var3 = 0;
                int var4 = 0 + raceTrackIndex[var3];

                try {
                    GameEngine.um_a_148("/7");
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
                    u_ai_q = new int[32];
                    slotDirX = new int[32];
                    slotDirZ = new int[32];
                    slotDirY = new int[32];
                    u_ai_aI = new int[32];
                    u_ai_aJ = new int[32];
                    u_ai_aK = new int[32];
                    u_ai_aL = new int[32];
                    u_as_n = new short[32];
                    u_aaoq_a = new RaceEntity[32][10];
                    u_ai_aP = new int[32];
                    u_ai_aQ = new int[32];
                    u_ai_aR = new int[32];
                    u_ai_aM = new int[32];
                    u_ai_aN = new int[32];
                    u_ai_aO = new int[32];
                    u_ai_aX = new int[4];
                    return;
                }
                break;
            case 6:
                byte var9 = 0;
                um_L_36(raceTrackIndex[var9]);
                engineClassPercent = 70 + 15 * k_as_b[18];
                if (selectedEventCategory == 6) {
                    engineClassPercent = 70;
                    return;
                }
                break;
            case 7:
                GameEngine.um_a_148("/9");
                if (menuSprites[3] == null) {
                    menuSprites[3] = loadSpriteImpl(3, 1, 255, false, false);
                }

                if (u_i_eM >= 0) {
                    um_a_122(u_i_eM, false);
                }

                if (u_i_eT >= 0) {
                    um_a_122(u_i_eT, false);
                }

                GameEngine.closePackStream();
                u_i_fa = k_ai_al[5];
                k_i_dG = k_ai_al[7];
                k_i_dH = k_ai_al[9];
                if (u_i_eM < 0) {
                    u_i_eR = DeviceConfig.screenWidth << 1;
                }

                var0 = (u_i_eR);
                u_i_eS = (u_i_eR << DeviceConfig.fixedPointShift) / 360;
                u_i_eZ = (u_i_eY = DeviceConfig.screenWidth << 1) << DeviceConfig.fixedPointShift;
                if (u_i_eT >= 0) {
                    menuSprites[u_i_eT].um_a_85(0, 0, -1, -1);
                    menuSprites[u_i_eT].um_b_240();
                }

                k_aaimage_a = new Image[k_as_j.length][147];
                k_aimage_c = new Image[k_as_j.length];
                GameEngine.um_a_148("/10");
                k_i_k = 0;
                return;
            case 8:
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
                    u_i_cw = k_aimage_c[var11].getWidth();
                    u_i_cx = k_aimage_c[var11].getHeight();
                    if (k_ai_am == null || k_ai_am.length != u_i_cw * u_i_cx) {
                        k_ai_am = null;
                        k_ai_am = new int[u_i_cw * u_i_cx];
                    }

                    getImageRgb(k_aimage_c[var11], k_ai_am, 0, u_i_cw, 0, 0, u_i_cw, u_i_cx);
                    k_aimage_c[var11] = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    var0 = 0;
                    int var12 = 0;
                    if (u_i_dQ == 2) {
                        var12 = (u_i_dP - 50 << 7) / 100;
                        var0 = 1052693;
                    }

                    um_a_217(k_ai_am, k_aaimage_a[var11], 25, 1200, k_ai_al[3], k_ai_al[4], k_ai_al[2], var0, var12);
                }

                if (k_i_k < k_as_j.length) {
                    k_i_j--;
                    return;
                }

                k_i_k = 0;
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
                GameEngine.um_j_360();
                GameEngine.um_a_151(u_str_l, 2);
                GameEngine.closePackStream();
                if (!u_z_G || u_i_bL == 0) {
                    GameEngine.um_a_148("/3");
                    um_F_16();
                    (playerRacer = new RaceEntity(0)).k_i_aq = getDriverField(u_i_bw, 0);
                    applyDriverStats(playerRacer.k_i_aq, playerRacer);
                    playerSpriteId = getDriverSpriteId(u_i_bw);
                    playerSecondarySpriteId = getDriverSecondarySpriteId(u_i_bw);
                    playerRacer.spriteId = playerSpriteId;
                    playerRacer.maybeSecondarySpriteId = playerSecondarySpriteId;
                    playerRacer.driverName = GameEngine.um_b_243(getDriverNameTextId(u_i_bw));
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
                if (!u_z_G || u_i_bL == 0) {
                    um_G_19();
                }

                GameEngine.closePackStream();
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 14:
                GameEngine.um_j_360();
                GameEngine.um_a_151(u_str_l, 3);
                GameEngine.closePackStream();
                return;
            case 15:
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 16:
                um_K_31();
                GameEngine.um_a_148("/9");
                return;
            case 17:
                while (k_i_k < 64 && !u_az_b[k_i_k]) {
                    k_i_k++;
                    k_i_n++;
                }

                if (k_i_k < 64) {
                    boolean var15 = false;
                    if (k_i_k == 14) {
                        var15 = true;
                    }

                    if (k_i_k == 29) {
                        var15 = true;
                    }

                    um_a_122(k_i_k, var15);
                    u_az_b[k_i_k] = false;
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
                um_K_33(k_i_j);
                return;
            case 27:
                u_oj_a = menuSprites[61];
                RaceEffects.km_a_87();
                RaceEntity.u_on_a = new AlphaSpriteAnimator(false);
                byte var16 = 0;
                um_W_58(raceTrackIndex[var16]);
                KCls_v.um_b_251(24, 0, 2);
                unloadMenuSprite(24);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                menuSprites[29].paletteCount = 1;
                KCls_v.um_b_251(29, 0, 6);
                KCls_v.um_b_251(29, 3, 2);
                KCls_v.um_b_251(29, 1, 5);
                KCls_v.um_b_251(29, 2, 2);
                KCls_v.um_b_251(26, 0, 6);
                unloadMenuSprite(26);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                KCls_v.um_b_251(30, 7, 6);
                KCls_v.um_b_251(30, 3, 6);
                UCls_c.um_b_251(30, 6, 6);
                KCls_v.um_a_81(30, 19, 6);
                UCls_c.um_b_251(30, 0, 6);
                UCls_c.um_b_251(30, 1, 6);
                UCls_c.um_b_251(30, 8, 6);
                UCls_c.um_b_251(30, 2, 6);
                unloadMenuSprite(30);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                UCls_c.um_b_251(57, 0, 4);
                unloadMenuSprite(57);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                KCls_v.um_b_251(31, 0, 5);
                UCls_c.um_b_251(31, 1, 6);
                unloadMenuSprite(31);
                UCls_c.um_b_251(27, 0, 6);
                unloadMenuSprite(27);
                UCls_c.um_b_251(33, 0, 6);
                unloadMenuSprite(33);
                KCls_v.um_b_251(55, 0, 2);
                KCls_v.um_b_251(55, 1, 2);
                KCls_v.um_b_251(55, 2, 2);
                unloadMenuSprite(55);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                UCls_c.um_b_251(34, 0, 6);
                unloadMenuSprite(34);
                UCls_c.um_b_251(32, 0, 6);
                unloadMenuSprite(32);
                UCls_c.um_a_78(28, 0);
                UCls_c.um_a_78(28, 1);
                UCls_c.um_a_78(28, 2);
                unloadMenuSprite(28);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                for (int var17 = 0; var17 < racers.length; var17++) {
                    racers[var17].u_on_b = new AlphaSpriteAnimator(false);
                    racers[var17].u_ob_a = new SpriteAnimator(false);
                    racers[var17].u_on_e = new AlphaSpriteAnimator(false);
                    racers[var17].u_on_d = new AlphaSpriteAnimator(false);
                    racers[var17].u_on_c = new AlphaSpriteAnimator(false);
                    racers[var17].u_ob_b = new SpriteAnimator(false);
                    racers[var17].u_on_f = new AlphaSpriteAnimator(false);
                }

                KCls_v.um_a_81(25, 21, 4);
                return;
            case 28:
                KCls_v.um_a_81(52, 0, 2);
                KCls_v.um_a_81(52, 1, 2);
                KCls_v.um_a_81(52, 2, 2);
                KCls_v.um_a_81(52, 3, 2);
                KCls_v.um_a_81(52, 4, 2);
                KCls_v.um_a_81(52, 5, 2);
                KCls_v.um_a_78(52, 0);
                unloadMenuSprite(52);
                return;
            case 29:
                km_ae_362();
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
                GameEngine.um_a_148("/12");
                return;
            case 32:
                um_al_232();
                return;
            case 33:
                prepareRaceSprites();
                return;
            case 34:
                for (int var18 = 0; var18 < 92; var18++) {
                    int var19 = var18;
                    u_aoj_b[var19] = null;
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

    private static void um_c_296(boolean var0) {
        if (var0) {
            slotSegmentIndex = null;
            slotCameraX = null;
            slotCameraDepth = null;
            maybeSlotCameraY = null;
            u_ai_q = null;
            slotDirX = null;
            slotDirZ = null;
            slotDirY = null;
            u_ai_aI = null;
            u_ai_aJ = null;
            u_ai_aK = null;
            u_ai_aL = null;
            u_as_n = null;
            u_aaoq_a = null;
            u_ai_aP = null;
            u_ai_aQ = null;
            u_ai_aR = null;
            u_ai_aM = null;
            u_ai_aN = null;
            u_ai_aO = null;
            u_ai_aX = null;
            k_as_p = null;
            u_oj_a = null;
            RaceEntity.k_ok_b = null;
            RaceEntity.k_ok_a = null;
            RaceEntity.u_on_a = null;
            RaceEntity.k_ok_c = null;
            RaceEntity.k_oo_g = null;
            RaceEntity.k_oo_h = null;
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
            UCls_c.um_b_248(61, 22);
            unloadMenuSprite(11);
            unloadMenuSprite(12);
            unloadMenuSprite(14);
            unloadMenuSprite(25);
            unloadMenuSprite(29);
            unloadMenuSprite(24);
            unloadMenuSprite(26);
            unloadMenuSprite(27);
            unloadMenuSprite(28);

            for (int var1 = 0; var1 < u_ai_ae.length; var1++) {
                unloadMenuSprite(u_ai_ae[var1]);
            }

            unloadMenuSprite(52);
            unloadMenuSprite(58);
            releaseResultPicture(u_ov_a);
            releaseResultPicture(null);
            unloadMenuSprite(63);
            KCls_v.um_b_248(52, 0);
            KCls_v.um_b_248(52, 1);
            KCls_v.um_b_248(52, 2);
            KCls_v.um_b_248(52, 3);
            KCls_v.um_b_248(52, 4);
            KCls_v.um_b_248(52, 5);
            KCls_v.um_c_285(52, 0);
            RaceEffects.releaseEffects();
            if (u_i_V >= 0) {
                UCls_c.um_c_285(24, u_i_V);
            }

            UCls_c.um_c_285(57, 0);
            UCls_c.um_c_285(30, 0);
            if (u_az_d != null) {
                for (int var2 = 0; var2 < 92; var2++) {
                    if (u_az_d[var2 << 2]) {
                        u_az_d[var2 << 2] = false;
                        if (u_az_d[(var2 << 2) + 1]) {
                            u_az_d[(var2 << 2) + 1] = false;
                            UCls_c.um_b_258(var2, 0, true);
                        } else {
                            u_az_d[(var2 << 2) + 1] = false;
                            UCls_c.um_a_109(var2, 0, true);
                        }
                    }
                }
            }

            if (playerRacer != null) {
                for (int var3 = 0; var3 < 10; var3++) {
                    UCls_c.um_b_248(playerSpriteId, var3);
                }

                for (int var4 = 43; var4 <= 48; var4++) {
                    UCls_c.um_b_248(playerSpriteId, var4);
                }

                UCls_c.um_b_248(playerSpriteId, 23);
                UCls_c.um_c_285(playerSpriteId, 2);
                UCls_c.um_c_285(playerSpriteId, 5);
            }

            if (racers != null) {
                for (int var5 = 0; var5 < racers.length - 1; var5++) {
                    if (racers[var5] != null) {
                        int var6 = racers[var5].spriteId;
                        UCls_c.um_b_248(racers[var5].spriteId, 5);
                        UCls_c.um_b_248(var6, 2);
                        UCls_c.um_b_248(var6, 13);
                        UCls_c.um_b_248(var6, 16);
                    }
                }
            }

            KCls_v.um_c_285(24, 0);
            KCls_v.um_c_285(29, 0);
            KCls_v.um_c_285(29, 3);
            KCls_v.um_c_285(29, 1);
            KCls_v.um_c_285(29, 2);
            KCls_v.um_c_285(26, 0);
            KCls_v.um_c_285(30, 7);
            KCls_v.um_c_285(30, 3);
            UCls_c.um_c_285(30, 6);
            KCls_v.um_b_248(30, 19);
            UCls_c.um_c_285(30, 0);
            UCls_c.um_c_285(30, 1);
            UCls_c.um_c_285(30, 8);
            UCls_c.um_c_285(30, 2);
            UCls_c.um_c_285(57, 0);
            KCls_v.um_c_285(31, 0);
            UCls_c.um_c_285(31, 1);
            UCls_c.um_c_285(27, 0);
            UCls_c.um_c_285(33, 0);
            KCls_v.um_c_285(55, 0);
            KCls_v.um_c_285(55, 1);
            KCls_v.um_c_285(55, 2);
            UCls_c.um_c_285(34, 0);
            UCls_c.um_c_285(32, 0);
            UCls_c.um_b_248(28, 0);
            UCls_c.um_b_248(28, 1);
            UCls_c.um_b_248(28, 2);
            KCls_v.um_b_248(25, 21);
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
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

        if (u_i_eM >= 0) {
            unloadMenuSprite(u_i_eM);
        }

        if (u_i_eT >= 0) {
            unloadMenuSprite(u_i_eT);
        }

        k_ai_al = null;
        k_as_j = null;
        u_ai_aS = null;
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

        u_ai_aT = null;
        u_ab_o = null;
        if (u_aai_G != null) {
            for (int var12 = 0; var12 < u_aai_G.length; var12++) {
                u_aai_G[var12] = null;
            }

            u_aai_G = null;
        }

        u_ai_aU = null;
        u_ab_p = null;
        u_as_o = null;
        u_ai_ba = null;
        segmentCurve = null;
        segmentSlope = null;
        segmentRoadFlags = null;
        k_as_i = null;
        trackLongTableA = null;
        trackLongPairTable = null;
        u_ai_aV = null;
        u_ai_aW = null;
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

        um_ab_222();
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

    private static void um_L_34() {
        switch (k_i_j) {
            case 0:
                um_c_296(true);
                GameEngine.mapKey(false, 50, 8);
                GameEngine.mapKey(false, 52, 10);
                GameEngine.mapKey(false, 54, 12);
                GameEngine.mapKey(false, 56, 14);
                GameEngine.mapKey(false, 53, 11);
                return;
            case 1:
                GameEngine.um_a_151(u_str_l, 2);
                GameEngine.um_a_148("/6");
                GameEngine.um_w_428(0);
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
                GameEngine.um_a_148("/14");

                for (int var47 = 0; var47 < u_as_f.length / 8; var47++) {
                    var0 = var47;
                    short var48;
                    if ((var48 = u_as_f[(var0 << 3) + 1]) != -1) {
                        GameEngine.um_w_428(var48);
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
                            um_o_394();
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
                            um_n_388();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

                for (int var70 = 0; var70 < u_as_f.length / 8; var70++) {
                    var0 = um_E_14(var70);
                    var39 = GameEngine.fixedDivide(u_i_dV, u_i_dR);
                    GameEngine.um_a_148("/13");
                    GameEngine.um_w_428(var0);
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
                GameEngine.um_a_148("/10");
                u_aimage_b[3] = loadImageFromPack(3);
                GameEngine.closePackStream();
                return;
            case 3:
                if (k_i_p == 5) {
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

                for (int i = 0; i < um_i_351(); i++) {
                    requireMenuSpriteWith(getDriverSpriteId(i), 1, false, false);
                    requireMenuSpriteWith(getDriverPortraitSpriteId(i), 1, false, false);
                }

                menuSprites[7] = null;
                requireMenuSpriteWith(7, 1, true, true);
                k_i_k = 0;
                GameEngine.um_a_148("/9");
                return;
            case 4:
                while (k_i_k < 64 && !u_az_b[k_i_k]) {
                    k_i_k++;
                    k_i_n++;
                }

                if (k_i_k < 64) {
                    um_a_122(k_i_k, false);
                    k_i_k++;
                    k_i_j--;
                    return;
                }

                k_i_k = 0;
                return;
            case 5:
                GameEngine.closePackStream();
                k_i_k = 0;
                return;
            case 6:
                while (k_i_k < 64 && !u_az_b[k_i_k]) {
                    k_i_k++;
                    k_i_n++;
                }

                if (k_i_k >= 64) {
                    k_i_k = 0;
                    return;
                }

                int var73 = k_i_k;
                if (k_i_k >= 0) {
                    AnimatedSprite sprite = menuSprites[var73];
                    int var75;
                    boolean var76 = ((var75 = u_ai_aZ[var73]) & 65536) != 0;
                    boolean var77 = (var75 & 131072) != 0;
                    var75 &= 65535;

                    for (int var78 = 0; var75 >> var78 != 0; var78++) {
                        if ((var75 >> var78 & 1) != 0 && var76) {
                            sprite.um_a_85(var78, 0, -1, -1);
                        }
                    }

                    if (var75 == 0 && var76) {
                        sprite.um_a_85(0, 0, -1, -1);
                    }

                    if (var76 && var77) {
                        sprite.um_b_240();
                    }
                }

                u_az_b[k_i_k] = false;
                k_i_k++;
                k_i_j--;
                return;
            case 7:
                int[] ints = AnimatedSprite.um_a_129(4, (int[])menuSprites[9].um_a_68(0));
                menuSprites[9].um_a_128(1, ints);
                menuSprites[9].paletteCount++;
                menuSprites[10].um_a_130(4, (int[])menuSprites[10].um_a_68(0), 1);

                for (int i2 = 0; i2 < um_i_351(); i2++) {
                    int var81;
                    if ((var81 = getDriverPortraitSpriteId(i2)) >= 0) {
                        int[] ints2 = AnimatedSprite.um_a_129(4, (int[])menuSprites[var81].um_a_68(0));
                        menuSprites[var81].um_a_128(1, ints2);
                        menuSprites[var81].paletteCount++;
                    }
                }

                if (menuSprites[4] != null) {
                    um_b_248(4, 0);
                }

                if (menuSprites[7] != null) {
                    menuSprites[7].um_a_85(0, 0, -1, -1);
                    menuSprites[7].um_b_240();
                    return;
                }
                break;
            case 8:
                for (int i3 = 0; i3 < um_i_351(); i3++) {
                    int var84;
                    if ((var84 = getDriverSpriteId(i3)) >= 0) {
                        unloadMenuSprite(var84);
                    }
                }
                break;
            case 9:
                return;
            case 10:
                GameEngine.um_a_148("/4");
                return;
            case 11:
                if (u_aoj_c[2] == null) {
                    u_aoj_c[2] = loadSpriteImpl(2, 15, 255, true, true);
                }

                if (u_aoj_c[1] == null) {
                    u_aoj_c[1] = loadSpriteImpl(1, 15, 255, true, true);
                    return;
                }
                break;
            case 12:
                short[] shorts = (short[])GameEngine.um_a_68(5);
                u_aoj_c[2].um_a_218(shorts);
                shorts = (short[])GameEngine.um_a_68(4);
                u_aoj_c[1].um_a_218(shorts);
                return;
            case 13:
                GameEngine.closePackStream();
                return;
            case 14:
                if (u_z_O) {
                    return;
                }

                GameEngine.um_a_148("/8");
                return;
            case 15:
                if (u_z_O) {
                    return;
                }

                if (!u_z_N && u_oz_a == null) {
                    u_oz_a = new SimpleAudioPlayer(28, false);
                }

                for (int var86 = 0; var86 < 28; var86++) {
                    byte[] bytes5;
                    if ((bytes5 = GameEngine.um_a_74(var86)).length > 0) {
                        u_az_c[var86] = true;
                        if (u_z_N) {
                            SoundManager.um_a_203(bytes5, GameEngine.u_i_aV, var86, false);
                        } else {
                            SimpleAudioPlayer.setSoundData(var86, bytes5, SimpleAudioPlayer.formatForId(var86));
                        }
                    } else {
                        u_az_c[var86] = false;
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
                InGamePromotion.um_a_181(GloftSORA.instance, GameEngine.u_om_a, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                (u_ai_bc = new int[24])[0] = 0;
                u_ai_bc[1] = 21;
                u_ai_bc[2] = 32;
                u_ai_bc[3] = 23;
                u_ai_bc[4] = 24;
                u_ai_bc[5] = 25;
                u_ai_bc[16] = 0;
                u_ai_bc[18] = 25;
                u_ai_bc[19] = 26;
                u_ai_bc[10] = 23;
                u_ai_bc[12] = 24;
                u_ai_bc[11] = 25;
                return;
        }
    }

    private static int um_i_351() {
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

    private static void um_L_36(int var0) {
        if (u_ai_d == null) {
            u_ai_d = new int[10];
        }

        u_i_fF = GameEngine.FIXED_ONE;
        GameEngine.um_a_148("/13");
        GameEngine.um_w_428(var0);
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
        if ((u_i_fb = GameEngine.readByte() & 0xFF) != 0) {
            for (int var3 = 0; var3 < u_i_fb; var3++) {
                GameEngine.skipPackBytes(4);
            }
        }

        u_i_fz = GameEngine.readByte() & 0xFF;
        u_i_fA = GameEngine.readByte() & 0xFF;
        u_i_fB = GameEngine.readByte() & 0xFF;
        u_i_fC = GameEngine.readByte() & 0xFF;
        u_i_fD = GameEngine.readByte() & 0xFF;
        weatherIntensity = GameEngine.randomRange(u_i_fC, u_i_fD);
        u_i_fE = u_i_fE + GameEngine.randomRange(2, 5);
        int var4;
        if ((var4 = GameEngine.randomRange(0, 100)) < u_i_fz) {
            u_i_dQ = 2;
        } else if (var4 < u_i_fz + u_i_fB) {
            u_i_dQ = 3;
        } else if (var4 < u_i_fA) {
            u_i_dQ = 0;
        } else {
            u_i_dQ = 1;
        }

        u_i_dP = GameEngine.randomRange(50, 150);
        if (var0 == 3 || var0 == 5) {
            u_i_dQ = 0;
        }

        if (var0 == 0) {
            u_i_dQ = 1;
        }

        k_ai_al[13] = GameEngine.readByte() & 0xFF;
        if ((u_i_eI = GameEngine.readShortLE()) > 0) {
            u_ai_aS = new int[u_i_eI];
            u_aaas_b = new short[u_i_eI][][];
            u_aas_f = new short[u_i_eI][];

            for (int var5 = 0; var5 < u_i_eI; var5++) {
                if ((var4 = GameEngine.readByte() & 0xFF) > 0) {
                    u_aas_f[var5] = new short[var4 << 1];

                    for (int var6 = 0; var6 < u_aas_f[var5].length; var6++) {
                        u_aas_f[var5][var6] = (short)GameEngine.readShortLE();
                    }
                }

                u_ai_aS[var5] = GameEngine.readByte() & 0xFF;
                u_aaas_b[var5] = new short[u_ai_aS[var5]][];
                int var7 = 0;

                for (int var8 = 0; var8 < u_ai_aS[var5]; var8++) {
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

        if ((u_i_eJ = GameEngine.readShortLE()) > 0) {
            u_ai_aT = new int[u_i_eJ];
            u_ab_o = new byte[u_i_eJ];
            u_aai_G = new int[u_i_eJ][2];

            for (int var12 = 0; var12 < u_i_eJ; var12++) {
                u_ai_aT[var12] = GameEngine.readShortLE();
                u_ab_o[var12] = (byte)GameEngine.readByte();

                for (int var13 = 0; var13 < 2; var13++) {
                    u_aai_G[var12][var13] = readRgbColor();
                }
            }
        }

        if ((u_i_eK = GameEngine.readByte() & 0xFF) > 0) {
            u_ai_aU = new int[u_i_eK * 13];

            for (int var14 = 0; var14 < u_i_eK; var14++) {
                u_ai_aU[var14 * 13] = readRgbColor();
                u_ai_aU[var14 * 13 + 1] = readRgbColor();
                u_ai_aU[var14 * 13 + 2] = readRgbColor();
                u_ai_aU[var14 * 13 + 5] = GameEngine.readByte() & 0xFF;
                u_ai_aU[var14 * 13 + 6] = GameEngine.readByte() & 0xFF;
                u_ai_aU[var14 * 13 + 7] = GameEngine.readShortLE();
                u_ai_aU[var14 * 13 + 8] = GameEngine.readByte() & 0xFF;
                u_ai_aU[var14 * 13 + 9] = GameEngine.readByte() & 0xFF;
                u_ai_aU[var14 * 13 + 10] = GameEngine.readByte() & 0xFF;
                u_ai_aU[var14 * 13 + 11] = GameEngine.readByte() & 0xFF;
                u_ai_aU[var14 * 13 + 12] = GameEngine.readByte() & 0xFF;
            }
        }

        if ((u_i_eL = GameEngine.readShortLE()) > 0) {
            u_ab_p = new byte[u_i_eL];
            u_as_o = new short[u_i_eL];

            for (int var15 = 0; var15 < u_i_eL; var15++) {
                u_ab_p[var15] = (byte)GameEngine.readByte();
                u_as_o[var15] = (short)GameEngine.readShortLE();
            }
        }

        segmentCount = GameEngine.readShortLE();
        objectSlotsPerSegment = GameEngine.readByte() & 0xFF;
        k_ai_al[0] = readSignedByte();
        u_i_eV = readSignedShort();
        u_i_eT = -1;
        u_ai_ba = new int[3];

        for (int var16 = 0; var16 < u_ai_ba.length; var16++) {
            u_ai_ba[var16] = milliToFixed((GameEngine.readByte() & 0xFF) * 1000);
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

            segmentSlope[var17] = GameEngine.fixedToInt(var1 * GameEngine.ANGLE_FULL_CIRCLE / 360 * u_i_fF);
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

        u_ai_aV = new int[segmentCount];
        u_ai_aW = new int[segmentCount];

        for (int var21 = 0; var21 < segmentCount; var21++) {
            u_ai_aV[var21] = GameEngine.readByte() & 0xFF;
            u_ai_aW[var21] = GameEngine.readByte() & 0xFF;
        }

        u_i_ay = GameEngine.readShortLE();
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

        u_i_eM = readSignedByte();
        u_i_eN = GameEngine.readByte() & 0xFF;
        u_i_eQ = u_i_eO = readSignedShort();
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

    public static int um_j_362(int var0) {
        int var1;
        return ((var1 = segmentSlope[var0]) << DeviceConfig.fixedPointShift) / u_i_fF;
    }

    private static void um_a_217(int[] ints, Image[] images, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        int var9 = 25;
        int var10 = 0;

        while (var9 <= 1200) {
            int var11 = 0;
            if (var9 >= var5) {
                var11 = -((var9 - var5 << 7) / (1200 - var5));
            } else if (var9 <= var4) {
                var11 = (var9 - var4 << 6) / (25 - var4);
            }

            var3 = (var3 = 256000 / var9) * (u_i_cx - 1) / var6 % u_i_cx;
            int var12 = var11;
            int var13 = var8;
            int var14 = var7;
            boolean var15 = true;
            int var16 = var3;
            int var17 = var9;
            int[] ints2 = u_ai_r;
            int[] ints3 = ints;
            int var20 = (u_i_cw << 8) / var17;

            for (int var21 = 0; var21 < 1; var21++) {
                int var22 = var16 + var21;

                while (var22 >= u_i_cx) {
                    var22 -= u_i_cx;
                }

                var22 = u_i_cw * var22 << 8;
                int var23 = var21 * var17;

                for (int var24 = 0; var24 < var17; var24++) {
                    int var25 = ints3[var22 >> 8];
                    if (((var22 >> 8) + 1) % u_i_cw != 0) {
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

    private static void um_g_340(int var0, int var1) {
        u_i_cy = var0;
        u_i_cz = var1;
    }

    private static void drawPopupHeadline(int var0, int var1) {
        if (u_i_cy >= 0) {
            int[] ints = new int[4];
            menuSprites[3].um_a_114(u_i_cA, 1, ints, 0);
            u_aoj_c[2].um_a_72(1);
            AnimatedSprite sprite = u_aoj_c[2];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_243(u_i_cy);
            int var6 = var0 + ints[0];
            int var7 = var1 + ints[1];
            int var8 = var6;
            String text2 = text;
            Graphics g = graphics;
            sprite.um_a_170(g, text2, var8, var7, 17, true);
        }
    }

    private static boolean km_q_693() {
        boolean var0 = true;
        if (u_i_bC == -1) {
            var0 = false;
        }

        return var0;
    }

    private static boolean km_r_699() {
        boolean var0 = true;
        if (u_i_bC == k_i_t - u_i_bD - 1) {
            var0 = false;
        }

        return var0;
    }

    private static void um_i_358(int var0, int var1) {
        int[] ints = new int[4];
        menuSprites[3].um_a_114(u_i_cA, 0, ints, 0);
        if (gameState == 35 || gameState == 9 || gameState == 33 || gameState == 34 || gameState == 8 || gameState == 7) {
            GameEngine.setTranslucentFillColor(-1156579328);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        }

        AnimatedSprite sprite = menuSprites[3];
        int var4 = u_i_cA;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_167(graphics, var4, var0, var1, 0, 0, 0);
        if (u_ai_ag != null) {
            int length = u_ai_ag.length;
            int var7 = menuSprites[62].um_g_336(3);
            var4 = menuSprites[62].um_f_327(3);
            if (gameState != 33) {
                var7 += 3;
            }

            var1 += 4;

            for (int var8 = 0; var8 < length; var8++) {
                sprite = menuSprites[62];
                int var9 = var0 - (var4 >> 1);
                int var10 = var1 + ints[1] + var7 * var8;
                int var11 = var9;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_167(graphics2, 3, var11, var10, 0, 0, 0);
            }
        }
    }

    private static void km_d_557(int var0, int var1, int var2) {
        um_i_358(var1, var2);
        drawPopupHeadline(var1, var2);
        int[] ints = new int[4];
        menuSprites[3].um_a_114(u_i_cA, 0, ints, 0);
        int length = u_ai_ag.length;
        int var5 = menuSprites[62].um_g_336(3);
        if (gameState != 33) {
            var5 += 3;
        }

        int var6 = menuSprites[62].um_f_327(3);
        var1 -= var6 >> 1;
        var2 += ints[1];
        var2 += 4;
        menuSprites[3].um_a_114(u_i_cA, 1, ints, 0);

        for (int var7 = 0; var7 < length; var7++) {
            u_aoj_c[0].um_a_72(1);
            if (var7 == var0 && u_z_z) {
                AnimatedSprite sprite = menuSprites[62];
                int var9 = var2 + var7 * var5;
                int var10 = var1;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_167(graphics, 2, var10, var9, 0, 0, 0);
                u_aoj_c[0].um_a_72(2);
            }

            AnimatedSprite sprite2 = u_aoj_c[0];
            Graphics graphics2 = GameEngine.graphics;
            String text = GameEngine.um_b_243(u_ai_ag[var7]);
            int var15 = screenCenterX + -4;
            int var16 = var2 + var7 * var5 + (var5 >> 1);
            int var17 = var15;
            String text2 = text;
            Graphics g = graphics2;
            sprite2.um_a_170(g, text2, var17, var16, 3, true);
        }
    }

    private static void um_N_39() {
        u_z_P = false;
        um_p_402(0);
        int var0 = u_z_an ? 10 : 11;
        boolean var1 = false;
        int var2 = var0;
        boolean var3 = false;
        km_a_148(0, var2, var1, 0);
        um_c_285(-1, -1);
        um_u_420();
        (u_ov_a = new SoundManager(menuSprites[14], RaceHudLayout.u_i_g, RaceHudLayout.u_i_h)).um_a_78(0, 1);
        u_i_cC = 0;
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
        var0 = var0 == 2 ? u_ai_aV[var1] : u_ai_aW[var1];
        return u_ai_aU[var0 * 13 + var2];
    }

    static RaceEntity um_b_244(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].racerId) {
                return racers[var1];
            }
        }

        return null;
    }

    private static RaceEntity um_d_301(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].characterType) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void um_O_41() {
        u_i_eP = (
                u_i_eP = GameEngine.fixedToInt(
                    ((backgroundYawAccum = backgroundYawAccum + (previousCameraYaw - cameraYaw)) * 360 >> DeviceConfig.angleShift) % 360 * u_i_eS
                )
            )
            % u_i_eR;
        u_i_eU = GameEngine.fixedToInt(GameEngine.fixedMultiply(backgroundYawAccum, u_i_eZ));
        u_i_eU = Math.max(0, Math.min(DeviceConfig.screenWidth - u_i_eY, u_i_eU));
        if (u_i_D % 5 == 0) {
            u_i_eX++;
        }

        if (u_i_eX == u_i_eY) {
            u_i_eX = 0;
        }

        u_i_eW = u_i_eU + u_i_eX;
        int var0 = 0 >> DeviceConfig.angleShift >> 1;
        u_i_eQ = u_i_eO + (var0 >> 1);
        if (u_i_eU > 0) {
            while (u_i_eU > 0) {
                u_i_eU = u_i_eU - u_i_eY;
            }
        } else if (u_i_eU < -u_i_eY) {
            while (u_i_eU < -u_i_eY) {
                u_i_eU = u_i_eU + u_i_eY;
            }
        }

        if (u_i_eW > 0) {
            while (u_i_eW > 0) {
                u_i_eW = u_i_eW - u_i_eY;
            }
        } else if (u_i_eW < -u_i_eY) {
            while (u_i_eW < -u_i_eY) {
                u_i_eW = u_i_eW + u_i_eY;
            }
        }
    }

    private static void sortRacePositions() {
        RaceEntity racer;
        for (int i = racers.length - 1; i > 0 && (racer = racers[i - 1]).lap <= lapCount; i--) {
            if (racers[i].racePosition > racer.racePosition && racers[i].um_a_182(racer) > 0) {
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

    static int um_b_250(int var0, int var1, int var2) {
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

    private static void um_k_373(int var0, int var1) {
        stopAndGoLightFrame = var0;
        stopAndGoPhaseTimer = var1;
    }

    private static void um_Q_45() {
        selectedEventCategory = 6;
        um_X_59();
        raceTrackSlot[0] = 0;
        raceTrackIndex[0] = 0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        raceModeNames[0] = GameEngine.um_b_243(157);
        byte var0 = 0;
        raceModeHints[0] = GameEngine.um_b_243(177 + raceEventType[var0]);
        isTutorialRace = true;
        raceThumbnailFrame[0] = (byte)um_F_17(0);
        raceSecondaryImageFrame[0] = (byte)um_G_20(0);
        var0 = 0;
        int[][] ints = eventParams[raceTrackIndex[var0]];
        var0 = 0;
        raceEventType[0] = (byte)ints[raceVariantIndex[var0]][0];
        raceTrackNames[0] = GameEngine.um_b_243(59);
        u_i_bQ = 0;
        u_i_bw = 0;
        u_str_g = GameEngine.um_b_243(getDriverNameTextId(u_i_bQ));
        GameEngine.um_b_243(174);
        tutorialStep = 0;
        isFireHeldAtStart = 0;
        tutorialRingBase = 0;
        u_str_h = GameEngine.um_b_243(263 + GameEngine.randomRange(0, 7));
    }

    private static void km_aH_327() {
        if (tutorialStep <= 9) {
            if (gameState == 42 || gameState == 41) {
                if (gameState != 41 || isFireHeldAtStart == -1) {
                    GameEngine.setTranslucentFillColor(-1157627904);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, KIfc_u.k_i_a, 105);
                    if (isFireHeldAtStart > 0 && tutorialStep < 9) {
                        u_aoj_c[2].um_a_72(2);
                        if (isFireHeldAtStart % 3 >= 1) {
                            AnimatedSprite sprite = u_aoj_c[2];
                            Graphics graphics = GameEngine.graphics;
                            String text = GameEngine.um_b_243(80);
                            int var3 = KIfc_u.k_i_b;
                            String text2 = text;
                            Graphics g = graphics;
                            sprite.um_a_170(g, text2, var3, 102, 33, true);
                        }
                    } else if (gameState == 41 && isFireHeldAtStart == -1) {
                        u_aoj_c[2].um_a_72(1);
                        short[] shorts = u_aoj_c[2].um_a_153(GameEngine.um_b_243(79), 270);
                        AnimatedSprite sprite2 = u_aoj_c[2];
                        Graphics graphics2 = GameEngine.graphics;
                        String text3 = GameEngine.um_b_243(79);
                        short[] shorts2 = shorts;
                        String text4 = text3;
                        Graphics g2 = graphics2;
                        sprite2.um_a_171(g2, text4, shorts2, 145, 5, 0, -1, 17, -1);
                        sprite2 = u_aoj_c[2];
                        graphics2 = GameEngine.graphics;
                        text3 = GameEngine.um_b_243(50);
                        int var13 = KIfc_u.k_i_b;
                        text4 = text3;
                        g2 = graphics2;
                        sprite2.um_a_170(g2, text4, var13, 102, 33, true);
                        if (GameEngine.getJustPressedKey() == 17 || um_r_409()) {
                            um_a_78(4, 17);
                            pushOrRewindToState(4);
                        }
                    }

                    if (gameState == 42) {
                        if (tutorialStep >= 0 && tutorialStep <= 3 || tutorialStep == 5 || tutorialStep == 6) {
                            um_g_338(3000);
                            int var14;
                            int var15 = (var14 = menuSprites[63].um_f_327(1)) >> 2;
                            var14 = DeviceConfig.screenWidth - var14 - (var14 >> 2);
                            int var16 = menuSprites[63].um_g_336(1);
                            var16 = (DeviceConfig.screenHeight >> 1) - var16 / 2;
                            int var17 = menuSprites[63].um_g_336(4);
                            var17 = DeviceConfig.screenHeight - var17 - menuSprites[62].um_g_336(3);
                            switch (tutorialStep) {
                                case 0:
                                    if (um_i_353() && !km_b_408()) {
                                        AnimatedSprite sprite3 = menuSprites[63];
                                        var17 = var16;
                                        var16 = var15;
                                        Graphics graphics3 = GameEngine.graphics;
                                        sprite3.um_a_167(graphics3, 1, var16, var17, 0, 0, 0);
                                        break;
                                    }

                                    AnimatedSprite sprite4 = menuSprites[63];
                                    var17 = var16;
                                    var16 = var15;
                                    Graphics graphics4 = GameEngine.graphics;
                                    sprite4.um_a_167(graphics4, 0, var16, var17, 0, 0, 0);
                                    break;
                                case 1:
                                    if (um_i_353() && !km_e_570()) {
                                        AnimatedSprite sprite5 = menuSprites[63];
                                        var17 = var16;
                                        var16 = var14;
                                        Graphics graphics5 = GameEngine.graphics;
                                        sprite5.um_a_167(graphics5, 3, var16, var17, 0, 0, 0);
                                    } else {
                                        AnimatedSprite sprite6 = menuSprites[63];
                                        var17 = var16;
                                        var16 = var14;
                                        Graphics graphics6 = GameEngine.graphics;
                                        sprite6.um_a_167(graphics6, 2, var16, var17, 0, 0, 0);
                                    }
                                case 2:
                                default:
                                    break;
                                case 3:
                                    if (um_i_353() && !km_a_88()) {
                                        AnimatedSprite sprite7 = menuSprites[63];
                                        var16 = var17;
                                        Graphics graphics7 = GameEngine.graphics;
                                        sprite7.um_a_167(graphics7, 5, 15, var16, 0, 0, 0);
                                    } else {
                                        AnimatedSprite sprite8 = menuSprites[63];
                                        var16 = var17;
                                        Graphics graphics8 = GameEngine.graphics;
                                        sprite8.um_a_167(graphics8, 4, 15, var16, 0, 0, 0);
                                    }
                            }
                        }

                        if (tutorialStep == 4) {
                            RaceEffects.k_ob_a.um_b_253(220, 100, 2048, 0);
                        } else if (tutorialStep == 7) {
                            km_bl_497();
                            RaceEffects.sharedAnimatorB.um_b_253(220, 100, 2048, 0);
                            u_aoj_c[2].um_a_72(2);
                            if (playerRacer.ringCount < 10) {
                                AnimatedSprite sprite9 = u_aoj_c[2];
                                String text5 = "X" + playerRacer.ringCount;
                                int var32 = KIfc_u.k_i_b;
                                String text6 = text5;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite9.um_a_170(graphics9, text6, var32, 102, 33, true);
                            }
                        } else if (tutorialStep == 5 || tutorialStep == 6) {
                            AnimatedSprite sprite10 = menuSprites[25];
                            Graphics graphics10 = GameEngine.graphics;
                            sprite10.um_a_167(graphics10, 18, 20, 60, 0, 0, 0);
                            sprite10 = menuSprites[25];
                            graphics10 = GameEngine.graphics;
                            sprite10.um_a_167(graphics10, 3, 20, 60, 0, 0, 0);
                        } else if (tutorialStep == 8) {
                            AnimatedSprite sprite11 = menuSprites[11];
                            Graphics graphics11 = GameEngine.graphics;
                            sprite11.um_a_167(graphics11, 8, 220, 100, 0, 0, 0);
                        }

                        u_aoj_c[2].um_a_72(1);
                        short[] shorts3 = u_aoj_c[2].um_a_153(GameEngine.um_b_243(69 + tutorialStep), 270);
                        AnimatedSprite sprite12 = u_aoj_c[2];
                        Graphics graphics12 = GameEngine.graphics;
                        String text7 = GameEngine.um_b_243(69 + tutorialStep);
                        short[] shorts4 = shorts3;
                        String text8 = text7;
                        Graphics g3 = graphics12;
                        sprite12.um_a_171(g3, text8, shorts4, 145, 5, 0, -1, 17, -1);
                    }
                }
            }
        }
    }

    private static void um_S_49() {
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

    private static void um_l_380(int var0, int var1) {
        newCupFlags = newCupFlags | 1 << var0 + var1 * u_ai_O.length;
    }

    private static void um_m_387(int var0, int var1) {
        unlockedCupFlags = unlockedCupFlags | 1 << var0 + var1 * u_ai_O.length;
    }

    private static void um_T_51() {
        unlockedCupFlags = -1;
    }

    private static boolean um_d_306(int var0, int var1) {
        return (unlockedCupFlags & 1 << var0 + var1 * u_ai_O.length) != 0;
    }

    private static void um_M_38(int var0) {
        unlockedDriverFlags |= 1 << var0;
    }

    private static void um_U_53() {
        for (int i = 0; i < um_i_351(); i++) {
            um_M_38(i);
        }
    }

    private static boolean um_i_356(int var0) {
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

    private static boolean um_j_364(int var0) {
        return (unlockedDriverFlags & 1 << var0) != 0;
    }

    private static void um_N_40(int var0) {
        unlockedTrackFlags |= 1 << var0;
    }

    private static void um_V_55() {
        for (int var0 = 0; var0 < u_as_f.length / 8; var0++) {
            um_N_40(var0);
        }
    }

    private static boolean um_k_372(int var0) {
        return (unlockedTrackFlags & 1 << var0) != 0;
    }

    private static void um_O_42(int var0) {
        unlockedClassFlags |= 1 << var0;
    }

    private static void um_W_57() {
        for (int var0 = 0; var0 < u_aas_b.length; var0++) {
            um_O_42(var0);
        }
    }

    private static boolean um_l_379(int var0) {
        return (unlockedClassFlags & 1 << var0) != 0;
    }

    private static void um_X_59() {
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

    static int um_n_390(int var0) {
        return raceTrackIndex[var0];
    }

    static int um_o_396(int var0) {
        return raceVariantIndex[var0];
    }

    static int um_p_401(int var0) {
        return raceEventType[var0];
    }

    private static void um_P_44(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            racers[var1].um_e_318(var0);
        }
    }

    private static void assignCatchUpToRacerBehind() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankBehind());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankBehind())
        ) {
            if (racer.aiPaceMode != 3 && racer.um_a_182(playerRacer) <= -8192) {
                racer.um_e_318(3);
                return;
            }
        }
    }

    private static void assignSlowDownToRacerAhead() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankAhead());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankAhead())
        ) {
            if (racer.aiPaceMode != 2 && racer.um_a_182(playerRacer) >= 8192) {
                racer.um_e_318(2);
                return;
            }
        }
    }

    private static void um_aa_221() {
        if (GameEngine.isKeyJustReleased(debugCodeKeys[debugCodeProgress])) {
            debugCodeProgress++;
        } else if (GameEngine.getJustReleasedKey() != -1) {
            debugCodeProgress = 0;
        }

        if (GameEngine.isKeyJustReleased(17) && debugToggle) {
            um_t_416();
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

    private static boolean um_n_389() {
        if (um_a_86(0, 0, 60, 60)) {
            u_i_et++;
        }

        if (um_a_86(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight) && !um_b_254(0, 0, 60, 60)) {
            u_i_et = 0;
        }

        if (u_i_et >= 5) {
            u_z_aj = true;
            u_z_v = !u_z_v;
            u_i_et = 0;
        }

        if (GameEngine.isKeyJustReleased(cheatCodeKeys[cheatCodeProgress])) {
            cheatCodeProgress++;
        } else if (GameEngine.getJustReleasedKey() != -1) {
            cheatCodeProgress = 0;
        }

        if (GameEngine.isKeyJustReleased(17)) {
            um_t_416();
        }

        if (u_z_aj) {
            cheatCodeProgress = 0;
            isInstantFinishArmed = false;
            isInstantFinishLocked = false;
            areCheatsEnabled = !areCheatsEnabled;
            u_z_aj = !u_z_aj;
            u_z_u = true;
            um_U_53();
            um_W_57();
            um_V_55();
            um_T_51();
            return true;
        }

        if (cheatCodeProgress == cheatCodeKeys.length) {
            cheatCodeProgress = 0;
            areCheatsEnabled = !areCheatsEnabled;
            isInstantFinishArmed = false;
            isInstantFinishLocked = false;
            if (areCheatsEnabled) {
                um_U_53();
                um_W_57();
                um_V_55();
                um_T_51();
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
            um_ae_225();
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
            if (u_i_aG <= 0 || u_i_fl <= var3) {
                u_i_fh = var0;
                u_i_fi = var1;
                u_i_fj = var2;
                u_i_fl = var3;
                u_i_fk = 1;
                u_i_aG = var0;
            }
        }
    }

    private static void um_ab_222() {
        u_i_aG = 0;
        um_f_331(0, 0);
    }

    private static void um_R_48(int var0) {
        if (isRaceFinished) {
            um_ab_222();
        } else {
            if (u_i_aG > 0) {
                int var1;
                var1 = ((var1 = u_i_aG * u_i_fl) << DeviceConfig.fixedPointShift) / u_i_fh;
                int var2 = GameEngine.fixedToInt(u_i_fi * var1) * u_i_fk;
                var1 = GameEngine.fixedToInt(u_i_fj * var1) * u_i_fk;
                um_f_331(var2, var1);
                u_i_fk = -u_i_fk;
                if ((u_i_aG -= var0) <= 0) {
                    um_f_331(0, 0);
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

    private static void um_ac_223() {
        um_a_190(false);
        int var0 = countdownTimerMs / 100;
        if (raceStartPhase >= 3 && raceStartPhase <= 6) {
            int var1 = 0;
            if (raceEventType[var1] != 11) {
                var1 = raceStartPhase - 3;
                int var2 = menuSprites[61].um_a_67(var1);
                var2 = Math.min(10 - var0, var2 - 1);
                AnimatedSprite sprite = menuSprites[61];
                int screenCenterX2 = screenCenterX;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_168(graphics, var1, var2, screenCenterX2, 100, 0, 0, 0);
            }
        }

        if (raceStartPhase == 6 && var0 < 7) {
            UCls_c.um_a_99(61, 22, GameEngine.FIXED_ONE * (var0 + 1), screenCenterX, 100, 0, false, 255 - 51 * (var0 >> 1), true);
        }

        drawWeatherType1();
        um_V_56(GameEngine.k_i_fe);
        um_af_226();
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

    private static void um_ad_224() {
        k_i_ci = 0;
        um_T_52(0);
    }

    private static void um_T_52(int var0) {
        k_i_ci = var0;
        if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 426;
            cameraDistanceBehind = 1087;
            u_i_fv = CameraHorizonPresets.MODE0_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 146;
            cameraDistanceBehind = 200;
            u_i_fv = CameraHorizonPresets.MODE1_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 102;
            cameraDistanceBehind = 100;
            u_i_fv = CameraHorizonPresets.MODE2_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 1280;
            cameraDistanceBehind = 450;
            u_i_fv = CameraHorizonPresets.MODE3_VALUE;
            cameraPitchOffset = 0;
        }

        appliedCameraHeight = cameraHeight;
        maybeSmoothedPlayerValue = 0;
        maybeBoostCameraLag = 0;
        maybeCameraPreset = u_i_fv;
    }

    static int um_b_239() {
        return k_i_ci;
    }

    static void um_a_72(int var0) {
        if (isRaceFinished) {
            um_T_52(0);
        }

        label260: {
            label278: {
                maybeCameraPreset = u_i_fv;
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
                        var4 = -820;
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

                                        if ((var11 = um_b_250(0, var7 - maybeBoostCameraLag, CAMERA_LAG_GROW_RATE)) == 0) {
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
                                if ((var7 = um_b_250(0, 0 - maybeBoostCameraLag, CAMERA_LAG_RELEASE_RATE)) == 0) {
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

                        maybeBoostCameraLag = um_b_250(maybeBoostCameraLag, CAMERA_LAG_MIN, var7);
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
            um_c_290(RaceEntity.distanceInTrackUnits(playerRacer.speed * 7 >> 3, var0), var16, true);
        }

        cameraPitch = um_b_250(cameraPitch, segmentSlope[cameraSegment], var0 * 6);
    }

    private static void um_ae_225() {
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
        u_i_bZ = 0;
        u_i_ca = 0;
        u_i_cb = 1;
        um_ad_224();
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

    private static void um_af_226() {
        um_f_331(0, 0);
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
                    sprite.um_a_167(graphics, var6, var5, 1, 0, 0, 0);
                }

                byte var8 = 68;
                int var9 = KIfc_r.k_i_fe;
                AnimatedSprite sprite2 = menuSprites[11];
                int var11 = var9;
                int racePosition = playerRacer.racePosition;
                Graphics graphics2 = GameEngine.graphics;
                sprite2.um_a_167(graphics2, racePosition, var9, 68, 0, 0, 0);
                sprite2 = menuSprites[14];
                int var14 = playerRacer.racePosition + 17;
                Graphics graphics3 = GameEngine.graphics;
                sprite2.um_a_167(graphics3, var14, var11, 68, 0, 0, 0);
            }

            if ((k_i_cm & 512) != 0) {
                u_aoj_c[2].um_a_72(0);
                AnimatedSprite sprite3 = u_aoj_c[2];
                String text = GameEngine.um_b_243(45);
                sprite3.um_a_162(text, null);
                sprite3 = u_aoj_c[2];
                Graphics graphics4 = GameEngine.graphics;
                String text2 = GameEngine.um_b_243(45);
                int var20 = 235 - AnimatedSprite.textWidth;
                String text3 = text2;
                Graphics g = graphics4;
                sprite3.um_a_170(g, text3, var20, 6, 20, true);
                GameEngine.graphics.setColor(16777215);
                GameEngine.graphics.fillRect(175, 25, 60, 36);
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(177, 27, 56, 32);
                numberBuffer.delete(0, numberBuffer.length());
                numberBuffer.append(playerRacer.ringCount);
                numberBuffer.append("/");
                byte var23 = 0;
                int[][] ints = eventParams[raceTrackIndex[var23]];
                var23 = 0;
                numberBuffer.append(ints[raceVariantIndex[var23]][1]);
                u_aoj_c[2].um_a_72(0);
                sprite3 = u_aoj_c[2];
                graphics4 = GameEngine.graphics;
                String text4 = numberBuffer.toString();
                Graphics g2 = graphics4;
                sprite3.um_a_170(g2, text4, 205, 43, 3, true);
            }

            if ((k_i_cm & 8) != 0 && selectedEventCategory != 6) {
                int var27 = 68;
                int var28 = KIfc_r.k_i_ff;
                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (playerRacer.lap > lapCount) {
                    lap = lapCount;
                }

                AnimatedSprite sprite4 = menuSprites[11];
                int var31 = lap - 1;
                Graphics graphics5 = GameEngine.graphics;
                sprite4.um_a_167(graphics5, var31, var28, 68, 0, 0, 0);
                int var33 = 16777215;
                GameEngine.graphics.setColor(var33);
                u_aoj_c[2].um_a_72(1);
                sprite4 = u_aoj_c[2];
                String text5 = GameEngine.um_b_243(30);
                sprite4.um_a_162(text5, null);
                int var35 = AnimatedSprite.textWidth + 6;
                var31 = AnimatedSprite.u_i_b + 4;
                int var36 = menuSprites[11].um_f_327(lap - 1);
                int var37 = menuSprites[11].um_g_336(lap - 1);
                var27 = 68 - (var37 >> 1);
                sprite4 = u_aoj_c[2];
                String text6 = "/" + lapCount;
                sprite4.um_a_162(text6, null);
                int var39 = AnimatedSprite.textWidth + 4;
                GameEngine.um_c_295(GameEngine.graphics, var28 - var35 - var36, var27 - (var31 >> 1), var35, var31);
                GameEngine.um_c_295(GameEngine.graphics, var28 + var36, var27 - (var31 >> 1), var39, var31);
                lap = 6326472;
                GameEngine.graphics.setColor(lap);
                int var40 = var28 - var35 - var36 + 1;
                int var41 = var27 - (var31 >> 1) + 2;
                int var42 = var35 - 4;
                int var43 = var31 - 4;
                var37 = var42;
                lap = var41;
                int var44 = var40;
                GameEngine.um_c_295(GameEngine.graphics, var44, lap, var37, var43);
                int var45 = var28 + var36 + 1;
                var41 = var27 - (var31 >> 1) + 2;
                var42 = var39 - 4;
                var44 = var31 - 4;
                var39 = var42;
                var37 = var41;
                lap = var45;
                GameEngine.um_c_295(GameEngine.graphics, lap, var37, var39, var44);
                var37 = 16777215;
                GameEngine.graphics.setColor(var37);
                u_aoj_c[2].um_a_72(1);
                sprite4 = u_aoj_c[2];
                Graphics graphics6 = GameEngine.graphics;
                String text7 = GameEngine.um_b_243(30);
                int var48 = var28 - var35 - var36 + 2;
                var44 = var27 - (var31 >> 1) + 2;
                var39 = var48;
                String text8 = text7;
                graphics5 = graphics6;
                sprite4.um_a_170(graphics5, text8, var39, var44, 20, true);
                sprite4 = u_aoj_c[2];
                String text9 = "/" + lapCount;
                var48 = var28 + var36 + 1;
                var31 = var27 - (var31 >> 1) + 2;
                int var51 = var48;
                String text10 = text9;
                Graphics graphics7 = GameEngine.graphics;
                sprite4.um_a_170(graphics7, text10, var51, var31, 20, true);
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
                Graphics graphics8 = GameEngine.graphics;
                sprite5.um_a_167(graphics8, 3, 110, 70, 0, 0, 0);
                formatTime(u_i_cF, true, true, false);
                String text11;
                int var57 = (text11 = numberBuffer.toString()).indexOf(46);
                u_aoj_c[2].um_a_72(1);
                sprite5 = u_aoj_c[2];
                Graphics graphics9 = GameEngine.graphics;
                String text12 = text11.substring(0, var57);
                Graphics g3 = graphics9;
                sprite5.um_a_170(g3, text12, 125, 75, 20, true);
                u_aoj_c[2].um_a_72(1);
                sprite5 = u_aoj_c[2];
                graphics9 = GameEngine.graphics;
                text12 = text11.substring(var57);
                g3 = graphics9;
                sprite5.um_a_170(g3, text12, 173, 75, 20, true);
            }

            if ((k_i_cm & 1024) != 0 && gameState == 42) {
                AnimatedSprite sprite6 = menuSprites[13];
                Graphics graphics10 = GameEngine.graphics;
                sprite6.um_a_167(graphics10, 3, 110, 70, 0, 0, 0);
                formatTime(u_i_cI, true, true, false);
                String text13;
                int var64 = (text13 = numberBuffer.toString()).indexOf(46);
                u_aoj_c[2].um_a_72(1);
                sprite6 = u_aoj_c[2];
                Graphics graphics11 = GameEngine.graphics;
                String text14 = text13.substring(0, var64 + 1);
                Graphics g4 = graphics11;
                sprite6.um_a_170(g4, text14, 125, 75, 20, true);
                u_aoj_c[2].um_a_72(1);
                sprite6 = u_aoj_c[2];
                graphics11 = GameEngine.graphics;
                text14 = text13.substring(var64 + 1);
                g4 = graphics11;
                sprite6.um_a_170(g4, text14, 173, 75, 20, true);
            }

            if ((k_i_cm & 2048) != 0) {
                km_v_726(u_i_cc, timeAttackTime);
            }

            if ((k_i_cm & 4096) != 0 && gameState == 42) {
                char var68 = GameEngine.um_b_243(81).toCharArray()[0];
                formatThousands(driftScore, var68, false);
                u_aoj_c[2].um_a_72(1);
                AnimatedSprite sprite7 = u_aoj_c[2];
                Graphics graphics12 = GameEngine.graphics;
                String text15 = GameEngine.um_b_243(48) + numberBuffer.toString();
                int var72 = DeviceConfig.screenWidth >> 1;
                int var73 = DeviceConfig.screenHeight >> 1;
                int var74 = var72;
                String text16 = text15;
                Graphics g5 = graphics12;
                sprite7.um_a_170(g5, text16, var74, var73, 17, true);
            }

            if ((k_i_cm & 131072) != 0) {
                if (gameState == 42) {
                    if (isStopAndGoPenaltyActive) {
                        GameEngine.setTranslucentFillColor(Integer.MIN_VALUE);
                        GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                    }

                    AnimatedSprite sprite8 = menuSprites[38];
                    int stopAndGoLightFrame2 = stopAndGoLightFrame;
                    Graphics graphics13 = GameEngine.graphics;
                    sprite8.um_a_167(graphics13, stopAndGoLightFrame2, 160, 90, 0, 0, 0);
                }

                km_v_726(u_i_cc, stopAndGoTime);
            }

            if ((k_i_cm & 262144) != 0 && gameState == 42) {
                char var80 = GameEngine.um_b_243(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var80, false);
                String text17 = GameEngine.um_b_243(48) + numberBuffer.toString();
                u_aoj_c[2].um_a_72(1);
                AnimatedSprite sprite9 = u_aoj_c[2];
                int var83 = DeviceConfig.screenWidth >> 1;
                int var84 = DeviceConfig.screenHeight >> 1;
                int var85 = var83;
                String text18 = text17;
                Graphics graphics14 = GameEngine.graphics;
                sprite9.um_a_170(graphics14, text18, var85, var84, 17, true);
            }

            if ((k_i_cm & 8192) != 0 && gameState == 42) {
                AnimatedSprite sprite10 = menuSprites[13];
                Graphics graphics15 = GameEngine.graphics;
                sprite10.um_a_167(graphics15, 3, 110, 70, 0, 0, 0);
                formatTime(maybeEventTimerEvent9, true, true, false);
                String text19;
                int var91 = (text19 = numberBuffer.toString()).indexOf(46);
                u_aoj_c[2].um_a_72(1);
                sprite10 = u_aoj_c[2];
                Graphics graphics16 = GameEngine.graphics;
                String text20 = text19.substring(0, var91 + 1);
                Graphics g6 = graphics16;
                sprite10.um_a_170(g6, text20, 125, 75, 20, true);
                u_aoj_c[2].um_a_72(1);
                sprite10 = u_aoj_c[2];
                graphics16 = GameEngine.graphics;
                text20 = text19.substring(var91 + 1);
                g6 = graphics16;
                sprite10.um_a_170(g6, text20, 173, 75, 20, true);
            }

            if ((k_i_cm & 65536) != 0) {
                if (k_i_fO >= 0) {
                    int var95;
                    formatTime(var95 = k_ai_ba[k_i_fO], true, true, false);
                    u_aoj_c[2].um_a_72(1);
                    AnimatedSprite sprite11 = u_aoj_c[2];
                    Graphics graphics17 = GameEngine.graphics;
                    String text21 = numberBuffer.toString();
                    Graphics g7 = graphics17;
                    sprite11.um_a_170(g7, text21, 145, 110, 24, true);
                    if (++k_i_fP > 50) {
                        k_i_fP = 0;
                        k_i_fO = -1;
                    }
                }

                if (k_i_fQ >= 0) {
                    int var100 = k_ai_ba[k_i_fQ + 1] - k_ai_ba[k_i_fQ];
                    if (k_ai_ba[k_i_fQ + 2] > 0) {
                        var100 = -var100;
                        u_aoj_c[2].um_a_72(2);
                    } else {
                        u_aoj_c[2].um_a_72(0);
                    }

                    formatTime(var100, true, true, true);
                    AnimatedSprite sprite12 = u_aoj_c[2];
                    Graphics graphics18 = GameEngine.graphics;
                    String text22 = numberBuffer.toString();
                    Graphics g8 = graphics18;
                    sprite12.um_a_170(g8, text22, 145, 130, 24, true);
                    if (++k_i_fR > 50) {
                        k_i_fR = 0;
                        k_i_fQ = -1;
                    }
                }
            }

            if ((k_i_cm & 1048576) != 0) {
                int var105 = playerRacer.u_i_L;
                int var106 = playerRacer.u_i_L;
                int lastUsedItem = playerRacer.lastUsedItem;
                int var108 = ((selectedEventCategory != 6) ? 1 : 0);
                if (tutorialStep == 6) {
                    var106 = 3;
                    var105 = 3;
                }

                switch (playerRacer.u_i_L) {
                    case 0:
                    case 3:
                    case 6:
                        if (playerRacer.trailingItemKind == -1 && playerRacer.itemRouletteTimer <= 0) {
                            playerRacer.u_i_L = -1;
                        }
                }

                if (var105 != -1) {
                    AnimatedSprite sprite13 = menuSprites[25];
                    Graphics graphics19 = GameEngine.graphics;
                    sprite13.um_a_167(graphics19, 18, 260, 196, 0, 0, 0);
                    if (var106 == 8) {
                        var106 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                    }

                    sprite13 = menuSprites[25];
                    int var111 = var106;
                    Graphics graphics20 = GameEngine.graphics;
                    sprite13.um_a_167(graphics20, var111, 260, 196, 0, 0, 0);
                    if (playerRacer.itemRouletteTimer <= 0 && (var108 != 0)) {
                        u_aoj_c[2].um_a_72(0);
                        sprite13 = u_aoj_c[2];
                        Graphics graphics21 = GameEngine.graphics;
                        String text23 = GameEngine.um_b_243(var105 + 82);
                        int var115 = KIfc_r.k_i_ff;
                        String text24 = text23;
                        Graphics g9 = graphics21;
                        sprite13.um_a_170(g9, text24, var115, 74, 17, true);
                    }

                    if (playerRacer.u_z_e || u_z_ah) {
                        GameEngine.setTranslucentFillColor(-1156579328);
                        GameEngine.fillRectTranslucent(
                            GameEngine.graphics,
                            260 + menuSprites[25].um_b_247(18, 0),
                            196 + menuSprites[25].um_c_284(18, 0),
                            menuSprites[25].um_f_327(18),
                            menuSprites[25].um_g_336(18)
                        );
                        return;
                    }
                } else if (lastUsedItem != -1 && playerRacer.lastUsedItemTimer > 0) {
                    var106 = lastUsedItem;
                    AnimatedSprite sprite14 = menuSprites[25];
                    Graphics graphics22 = GameEngine.graphics;
                    sprite14.um_a_167(graphics22, 18, 260, 196, 0, 0, 0);
                    if ((u_i_D & 1) == 1) {
                        if (var106 == 8) {
                            var106 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                        }

                        sprite14 = menuSprites[25];
                        int var120 = var106;
                        Graphics graphics23 = GameEngine.graphics;
                        sprite14.um_a_167(graphics23, var120, 260, 196, 0, 0, 0);
                        if (((var108) != 0)) {
                            u_aoj_c[2].um_a_72(0);
                            sprite14 = u_aoj_c[2];
                            Graphics graphics24 = GameEngine.graphics;
                            String text25 = GameEngine.um_b_243(lastUsedItem + 82);
                            var108 = KIfc_r.k_i_ff;
                            String text26 = text25;
                            Graphics g10 = graphics24;
                            sprite14.um_a_170(g10, text26, var108, 74, 17, true);
                        }

                        if (u_ai_aA == null) {
                            um_ap_236();
                        }

                        if (um_b_275(u_ai_aA)) {
                            GameEngine.setTranslucentFillColor(16711680);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, u_ai_aA[0] - 1, u_ai_aA[1] - 1, u_ai_aA[2] + 2, u_ai_aA[3] + 2);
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
        sprite.um_a_167(graphics, var1, var3, var4, 0, 0, 0);
        sprite.um_a_214(u_ai_aX, var1, 0, 0, 0);
        int var6;
        int var7;
        return Math.abs(var6 = u_ai_aX[0]) + Math.abs(var7 = u_ai_aX[2]);
    }

    private static boolean um_m_386(int var0) {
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
                    if (u_i_fw > 0) {
                        u_i_fw -= var0;
                        if (u_i_fx > 0) {
                            u_i_fx -= var0;
                            return;
                        }

                        u_z_ao = !u_z_ao;
                        u_i_fx = RaceHudLayout.u_i_e;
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
        byte var0 = 47;
        if (gameState == 42 || gameState == 41 || gameState == 33) {
            if (selectedEventCategory == 6) {
                var0 = 65;
            } else {
                var0 = 47;
            }
        }

        if (k_i_cs != playerRacer.ringCount) {
            k_i_cs = k_i_cs + (playerRacer.ringCount - k_i_cs > 0 ? 1 : -1);
        }

        AnimatedSprite sprite = menuSprites[11];
        Graphics graphics = GameEngine.graphics;
        int var3 = var0 + menuSprites[29].um_g_336(17) + 4;
        Graphics g = graphics;
        sprite.um_a_167(g, 6, 10, var3, 0, 0, 0);
        int var5 = var0 + menuSprites[29].um_g_336(17) + 4;
        int var6 = k_i_cs * 66 / 10;
        int var7 = var5;
        GameEngine.um_b_270(GameEngine.graphics, 10, var7, var6, 10);
        sprite = menuSprites[11];
        graphics = GameEngine.graphics;
        var3 = var0 + menuSprites[29].um_g_336(17) + 4;
        g = graphics;
        sprite.um_a_167(g, 7, 10, var3, 0, 0, 0);
        int screenHeight2 = DeviceConfig.screenHeight;
        var7 = DeviceConfig.screenWidth;
        GameEngine.um_b_270(GameEngine.graphics, 0, 0, var7, screenHeight2);
        sprite = menuSprites[29];
        int var9 = var0;
        g = GameEngine.graphics;
        sprite.um_a_167(g, 17, 10, var9, 0, 0, 0);
        u_aoj_c[2].um_a_72(0);
        sprite = u_aoj_c[2];
        graphics = GameEngine.graphics;
        String text = "X " + playerRacer.ringCount;
        int var11 = 10 + menuSprites[29].um_f_327(17) + 4;
        int var12 = var0 + 6;
        var9 = var11;
        String text2 = text;
        Graphics g2 = graphics;
        sprite.um_a_170(g2, text2, var9, var12, 20, true);
    }

    static RaceEntity um_c_281(int var0) {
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
            sprite.um_a_167(graphics, var4, 140, var3, 0, 0, 0);
            byte var6 = 0;
            int[][] ints = eventParams[raceTrackIndex[var6]];
            var6 = 0;
            formatTime(milliToFixed(ints[raceVariantIndex[var6]][var0 + 1]), true, true, false);
            u_aoj_c[2].um_a_72(1);
            sprite = u_aoj_c[2];
            Graphics graphics2 = GameEngine.graphics;
            String text = numberBuffer.toString();
            var3 = 10 + var0 * 15 + 2;
            String text2 = text;
            graphics = graphics2;
            sprite.um_a_170(graphics, text2, 228, var3, 24, true);
        }
    }

    private static void km_bn_499() {
        for (int var0 = 0; var0 < 3; var0++) {
            AnimatedSprite sprite = menuSprites[13];
            int var2 = var0 + 0;
            int var3 = 10 + var0 * 15;
            int var4 = var2;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, var4, 140, var3, 0, 0, 0);
            char var6 = GameEngine.um_b_243(81).toCharArray()[0];
            u_aoj_c[2].um_a_72(1);
            byte var7 = 0;
            int[][] ints = eventParams[raceTrackIndex[var7]];
            byte var9 = 0;
            formatThousands(ints[raceVariantIndex[var9]][var0 + 1], var6, false);
            sprite = u_aoj_c[2];
            Graphics graphics2 = GameEngine.graphics;
            String text = numberBuffer.toString();
            var3 = 10 + var0 * 15 + 2;
            String text2 = text;
            graphics = graphics2;
            sprite.um_a_170(graphics, text2, 208, var3, 24, true);
        }
    }

    private static void km_v_726(int var0, int var1) {
        if (gameState == 42) {
            AnimatedSprite sprite = u_aoj_c[2];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_243(46);
            Graphics g = graphics;
            sprite.um_a_170(g, text, 153, 10, 24, true);
            formatTime(var0, true, true, false);
            u_aoj_c[2].um_a_72(1);
            sprite = u_aoj_c[2];
            graphics = GameEngine.graphics;
            String text2 = numberBuffer.toString();
            int var7 = DeviceConfig.screenWidth - 5 - menuSprites[62].um_f_327(u_i_en);
            String text3 = text2;
            Graphics g2 = graphics;
            sprite.um_a_170(g2, text3, var7, 10, 24, true);
            sprite = u_aoj_c[2];
            graphics = GameEngine.graphics;
            String text4 = GameEngine.um_b_243(47);
            g2 = graphics;
            sprite.um_a_170(g2, text4, 153, 25, 24, true);
            formatTime(var1, true, true, false);
            String text5 = numberBuffer.toString();
            u_aoj_c[2].um_a_72(1);
            sprite = u_aoj_c[2];
            graphics = GameEngine.graphics;
            int var12 = DeviceConfig.screenWidth - 5 - menuSprites[62].um_f_327(u_i_en);
            String text6 = text5;
            Graphics g3 = graphics;
            sprite.um_a_170(g3, text6, var12, 25, 24, true);
        }
    }

    private static void um_W_58(int var0) {
        u_i_V = -1;
        u_i_dN = 20;
        u_i_dO = -20;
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
                u_aon_a = new AlphaSpriteAnimator[5];

                for (int var2 = 0; var2 < 5; var2++) {
                    UCls_c.um_b_251(24, var2 + 8, 1);
                    u_aon_a[var2] = new AlphaSpriteAnimator(false);
                    u_aon_a[var2].um_a_85(24, var2 + 8, 1000, 0);
                }

                u_i_dN >>= 1;
                u_i_dO >>= 1;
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
            KCls_v.um_b_251(24, u_i_V, 6);
            (movingHazardAnimator = new SpriteAnimator(false)).um_a_85(24, u_i_V, var1, -1);
        }
    }

    static void releaseTrackHazard() {
        KCls_v.um_c_285(24, u_i_V);
        movingHazardAnimator = null;

        for (int var0 = 0; var0 < 5; var0++) {
            UCls_c.um_c_285(24, var0 + 8);
        }

        u_aon_a = null;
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
                um_a_215(u_aai_k[2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
                return;
            }

            var2 = raceFrameCount >> 4 & 1;
            var2 = Math.max(0, Math.min(var2, 1));
            um_a_215(u_aai_k[var2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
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
                    int var6 = um_b_250(0, 170, GameEngine.FIXED_ONE * var5 / 20);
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
                switch (u_i_dQ) {
                    case 0:
                        return;
                    case 1:
                        if (u_z_ab) {
                            int var0 = u_i_ec;
                            int var1 = u_i_eb;
                            int var2 = 0;
                            int length = RainConstants.SUN_GLARE_OFFSETS.length;

                            for (int var4 = 0; var4 < length; var4++) {
                                int var5 = RainConstants.SUN_GLARE_OFFSETS[var4] + var1;
                                if (var4 > 0) {
                                    var2 += u_i_ea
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
                                sprite.um_a_167(graphics, var11, var10, var9, 0, 0, 0);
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

    private static void um_g_341(int var0, int var1, int var2, int var3) {
        int var4 = u_i_dT >> 1;
        int var5 = u_i_dT >> 1;
        boolean var6 = false;
        int var7 = var3;
        int var8 = var5;
        int var9 = var4;
        var3 = u_i_dS;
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
            int var18 = GameEngine.fixedMultiply(var17, GameEngine.cos(u_i_dU));
            var17 = u_i_dU;
            var18 = GameEngine.subtractInt(var18, GameEngine.fixedMultiply(var15, GameEngine.cos(u_i_dU - GameEngine.ANGLE_90)));
            var17 = u_i_dU;
            var17 = GameEngine.addInt(
                GameEngine.fixedMultiply(var18, GameEngine.cos(u_i_dU - GameEngine.ANGLE_90)), GameEngine.fixedMultiply(var15, GameEngine.cos(u_i_dU))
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

    private static void um_al_232() {
        while (k_i_k < 92 && !u_az_d[k_i_k << 2]) {
            k_i_k++;
            k_i_n++;
        }

        if (k_i_k < 92) {
            int var0 = 0;
            var0 = k_i_k;
            u_aoj_b[var0] = loadSpriteSimple(var0, false, 0, -1);
            k_i_k++;
            k_i_j--;
        } else {
            k_i_k = 0;
            GameEngine.closePackStream();
        }
    }

    private static void prepareRaceSprites() {
        for (int var0 = 0; var0 < 92; var0++) {
            if (u_az_d[var0 << 2]) {
                if (u_az_d[(var0 << 2) + 1]) {
                    UCls_c.um_a_115(var0, 0, null, 6, true, true);
                } else if (u_az_d[(var0 << 2) + 2]) {
                    AnimatedSprite sprite;
                    int var2 = (sprite = u_aoj_b[var0]).um_a_62();

                    for (int var3 = 0; var3 < var2; var3++) {
                        UCls_c.um_a_116(var0, var3, null, true, false);
                    }
                } else {
                    AnimatedSprite sprite2;
                    int var5 = (sprite2 = u_aoj_b[var0]).um_a_62();

                    for (int var6 = 0; var6 < var5; var6++) {
                        UCls_c.um_a_116(var0, var6, null, true, true);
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
                u_i_ae = -u_aas_f[var2][1] + var3;
                u_i_af = -u_aas_f[var2][0] + var3;
            } else {
                var3 = ((getRightLaneBlockEdge(var1)));
                u_i_ae = u_aas_f[var2][0] + var3;
                u_i_af = u_aas_f[var2][1] + var3;
            }

            return true;
        } else {
            return false;
        }
    }

    private static void drawSceneryObjectIfVisible(int var0, int var1, int var2) {
        if (segmentRoadsideImage[(slotSegmentIndex[var1] << 1) + 1] != 6) {
            um_h_350(var0, var1, var2, var0 & 3072);
        }
    }

    public static boolean isEventObjectForCurrentVariant(int var0) {
        var0 = (var0 & 3840) >> 8;
        byte var1 = 0;
        return raceVariantIndex[var1] == var0;
    }

    public static int um_s_414(int var0) {
        var0 &= 255;
        byte var1 = 0;
        int[][] ints = eventExtraInts[raceTrackIndex[var1]];
        var1 = 0;
        int var3;
        return ((var3 = ints[raceVariantIndex[var1]][var0]) & 32768) != 0 ? playerRacer.lap : (var3 & 28672) >> 12;
    }

    private static void um_h_350(int var0, int var1, int var2, int var3) {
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

        int var14 = u_ai_aS[var4];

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
                            var31 = var30 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aN[var1] : u_ai_aO[var1]);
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
                                        int var66 = Math.abs(var38) * var65 / UCls_c.um_a_102(var42 & 0xFF, 0, 0, GameEngine.FIXED_ONE, true);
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

                                        UCls_c.um_a_99(var67, 0, var66, var68, var57, var63 ? 1 : 0, true, 0, false);
                                    } else {
                                        UCls_c.um_a_94(var42 & 0xFF, 0, var56, var58, var57, var59, var60, var61, var63 ? 1 : 0, true);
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
                                        var42 = blendColors(getSunGlareColorFor(u_i_ea, (var52 + var49 + var46) / 3, k_i_dG), var42, var72);
                                    } else {
                                        var42 = blendColors(um_j_365(u_i_ea, (var52 + var49 + var46) / 3), var42, var72);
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
                        int var154 = var153 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aN[var1] : u_ai_aO[var1]);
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
                                if (u_i_dQ == 1) {
                                    var155 = um_j_365(u_i_ea, (var153 + var154) / 2);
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
                        int var172 = var171 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aN[var1] : u_ai_aO[var1]);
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
                                if (u_i_dQ == 1) {
                                    var179 = um_j_365(u_i_ea, (var171 + var172) / 2);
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
                            int var186 = (var185 = GameEngine.um_a_163(GameEngine.graphics)) + GameEngine.um_c_293(GameEngine.graphics);
                            int var187;
                            int var188 = (var187 = GameEngine.um_b_268(GameEngine.graphics)) + GameEngine.um_d_312(GameEngine.graphics);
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
                            var199 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aN[var1]) - var196 + var11 * var192 / 1024 + var8 * (1024 - var192) / 1024;
                            var200 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aN[var1]) - var197 + var11 * var193 / 1024 + var8 * (1024 - var193) / 1024;
                        } else {
                            var199 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aO[var1]) + var196 + var11 * var192 / 1024 + var8 * (1024 - var192) / 1024;
                            var200 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aO[var1]) + var197 + var11 * var193 / 1024 + var8 * (1024 - var193) / 1024;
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
                            if ((var203 = var196 / UCls_c.um_a_102(var195, 0, 0, GameEngine.FIXED_ONE, true)) > GameEngine.FIXED_ONE) {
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

                            UCls_c.um_a_96(var195, 0, var203, var204, var201, var7 ? 1 : 0, var202, var0, true, false);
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
                            if ((var213 = var196 / UCls_c.um_a_102(var195, var194, 0, GameEngine.FIXED_ONE, true)) > GameEngine.FIXED_ONE) {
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

                            UCls_c.um_a_99(var195, var194, var213, var214, var201, var7 ? 1 : 0, true, 0, false);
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
            screenHeight2 = Math.max(var3, var5);
            if (Math.max(var1, screenHeight2) >= 0) {
                screenHeight2 = Math.min(var2, var4);
                if (Math.min(var0, screenHeight2) <= screenWidth2) {
                    screenHeight2 = Math.max(var2, var4);
                    if (Math.max(var0, screenHeight2) >= 0) {
                        if ((var2 - var0) * (var5 - var1) != (var4 - var0) * (var3 - var1)) {
                            screenHeight2 = var5;
                            var5 = var4;
                            var4 = var3;
                            var3 = var2;
                            var2 = var1;
                            var1 = var0;
                            Graphics graphics = GameEngine.graphics;
                            u_az_a[0] = um_n_392(var1);
                            u_az_a[1] = um_n_392(var3);
                            u_az_a[2] = um_n_392(var5);
                            if (u_az_a[0] && u_az_a[1] && u_az_a[2]) {
                                graphics.fillTriangle(var1, var2, var3, var4, var5, screenHeight2);
                            } else {
                                int var10 = var3;
                                int var11 = Math.max(var1, var10);
                                var10 = var5;
                                screenWidth2 = Math.max(var11, var10);
                                var10 = var4;
                                var11 = Math.max(var2, var10);
                                var10 = screenHeight2;
                                var8 = Math.max(var11, var10);
                                var10 = var3;
                                var11 = Math.min(var1, var10);
                                var10 = var5;
                                int var12 = Math.min(var11, var10);
                                var10 = var4;
                                var11 = Math.min(var2, var10);
                                var10 = screenHeight2;
                                int var13 = Math.min(var11, var10);
                                if (var12 <= u_i_dX && screenWidth2 >= 0 && var13 <= u_i_dY && var8 >= 0) {
                                    int[][] ints = new int[][]{{var1, var2}, {var3, var4}, {var5, screenHeight2}, {var1, var2}};
                                    u_i_dZ = 3;
                                    int[][] ints2;
                                    if ((ints2 = um_a_220(ints, 0, 1)) != null) {
                                        int[][] ints3 = um_a_220(ints2, u_i_dX, 2);

                                        for (int var17 = 2; var17 < u_i_dZ; var17++) {
                                            graphics.fillTriangle(
                                                ints3[0][0], ints3[0][1], ints3[var17 - 1][0], ints3[var17 - 1][1], ints3[var17][0], ints3[var17][1]
                                            );
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static final boolean um_n_392(int var0) {
        return var0 < 0 ? false : var0 <= u_i_dX;
    }

    private static int[][] um_a_220(int[][] ints, int var1, int var2) {
        int var3 = u_i_dZ;
        if (u_i_dZ < 3) {
            return null;
        }

        int[][] ints2 = new int[8][];
        u_i_dZ = 0;

        for (int var5 = 0; var5 < var3; var5++) {
            boolean var6 = um_a_211(ints[var5], var1, var2);
            boolean var7 = um_a_211(ints[var5 + 1], var1, var2);
            if (var6) {
                ints2[u_i_dZ++] = ints[var5];
            }

            if ((!var6 || !var7) && (var6 || var7) && ints[var5][0] != var1 && ints[var5 + 1][0] != var1) {
                float var8 = ints[var5][0];
                float var9 = ints[var5][1];
                float var10 = ints[var5 + 1][0];
                float var11 = ints[var5 + 1][1];
                float var12 = var1;
                float var13 = var11;
                float var14 = var10;
                float var15 = var9;
                float var16 = var8;
                int[] ints3;
                (ints3 = new int[2])[0] = (int)var12;
                int[] ints4;
                if (var14 == var16) {
                    ints4 = null;
                } else {
                    ints3[1] = (int)((var13 - var15) / (var14 - var16) * (var12 - var16) + var15);
                    ints4 = ints3;
                }

                int[] ints5 = ints4;
                if (ints4 != null) {
                    ints2[u_i_dZ++] = ints5;
                }
            }
        }

        if (u_i_dZ < 3) {
            return null;
        }

        ints2[u_i_dZ] = ints2[0];
        return ints2;
    }

    private static boolean um_a_211(int[] ints, int var1, int var2) {
        return var2 == 1 && ints[0] >= var1 ? true : var2 == 2 && ints[0] <= var1;
    }

    private static int um_j_365(int var0, int var1) {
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
            u_i_el = var1;
            u_i_em = u_i_ag - var0;
        } else {
            u_i_el = var0;
            u_i_em = var1;
        }

        InGamePromotion.km_b_419(u_i_el, u_i_em);
    }

    protected final void pointerReleased(int var0, int var1) {
        if (UCls_s.u_z_a) {
            u_i_el = var1;
            u_i_em = u_i_ag - var0;
            u_i_eh = var1;
            u_i_ei = u_i_ag - var0;
        } else {
            u_i_el = var0;
            u_i_em = var1;
            u_i_eh = var0;
            u_i_ei = var1;
        }

        u_z_ac = true;
        InGamePromotion.km_a_105(u_i_eh, u_i_ei);
    }

    protected final void pointerDragged(int var0, int var1) {
        if (UCls_s.u_z_a) {
            u_i_el = var1;
            u_i_em = u_i_ag - var0;
        } else {
            u_i_el = var0;
            u_i_em = var1;
        }

        InGamePromotion.km_c_522(u_i_el, u_i_em);
    }

    private static boolean um_a_206(int[] ints) {
        return um_a_86(ints[0], ints[1], ints[2], ints[3]);
    }

    private static boolean um_a_86(int var0, int var1, int var2, int var3) {
        return km_a_120(u_i_ef, u_i_eg, var0, var1, var2, var3);
    }

    private static boolean um_b_275(int[] ints) {
        return um_b_254(ints[0], ints[1], ints[2], ints[3]);
    }

    private static void km_b_457(int[] ints) {
        if (ints.length >= 4) {
            for (int var1 = 0; var1 < 4; var1++) {
                u_ai_ay[var1] = ints[var1];
            }
        }
    }

    private static boolean um_o_395() {
        return u_i_el != -1
            && u_i_em != -1
            && (u_ai_ay == null ? false : (u_ai_ay.length < 4 ? false : km_a_120(u_i_ej, u_i_ek, u_ai_ay[0], u_ai_ay[1], u_ai_ay[2], u_ai_ay[3])));
    }

    private static boolean um_b_254(int var0, int var1, int var2, int var3) {
        return km_a_120(u_i_ej, u_i_ek, var0, var1, var2, var3);
    }

    private static boolean km_a_120(int var0, int var1, int var2, int var3, int var4, int var5) {
        return var0 == -1 && var1 == -1 ? false : var0 >= var2 && var0 <= var2 + var4 && var1 >= var3 && var1 <= var3 + var5;
    }

    private static int[][] km_a_289(int[] ints) {
        int[][] ints2 = null;
        int var2;
        ints2 = new int[var2 = ints.length][4];
        int[] ints3 = new int[4];
        menuSprites[3].um_a_114(u_i_cA, 0, ints3, 0);
        int var4 = menuSprites[62].um_g_336(3);
        int var5 = menuSprites[62].um_f_327(3);
        int var6 = DeviceConfig.screenWidth >> 1;
        int var7 = (DeviceConfig.screenHeight >> 1) + ints3[1];
        int var8 = var7 + 4;
        if (gameState != 33) {
            var4 += 3;
        }

        for (int var9 = 0; var9 < var2; var9++) {
            (ints2[var9])[0] = var6 - (var5 >> 1);
            (ints2[var9])[1] = var8 + var9 * var4;
            (ints2[var9])[2] = var5;
            (ints2[var9])[3] = var4;
        }

        return (int[][])ints2;
    }

    private static int[][] um_a_83(int var0, int var1, int var2) {
        switch (gameState) {
            case 6:
                var0 = u_i_bE;
                break;
            case 15:
                var0 = u_i_bE;
                break;
            case 17:
                var0 = u_i_bE;
            case 30:
            case 34:
                break;
            default:
                if (var0 > u_i_bD) {
                    var0 = u_i_bE;
                }
        }

        int[][] ints = null;
        ints = new int[var0][4];
        int var4 = menuSprites[62].um_f_327(1);
        int var5 = menuSprites[62].um_g_336(1);
        switch (gameState) {
            case 6:
            case 15:
            case 17:
            case 30:
            case 34:
                var2 = -(var5 >> 1);
                var5 += 3;
            default:
                switch (gameState) {
                    case 6:
                        var2 += DeviceConfig.screenHeight - var5 * u_i_bE >> 1;
                        break;
                    case 15:
                        var2 += DeviceConfig.screenHeight - var5 * u_i_bE >> 1;
                        break;
                    case 17:
                        var2 += DeviceConfig.screenHeight - var5 * u_i_bE >> 1;
                        break;
                    case 30:
                    case 34:
                        var2 += DeviceConfig.screenHeight - var5 * var0 >> 1;
                        break;
                    default:
                        var2 += DeviceConfig.screenHeight - var5 * u_i_bE >> 1;
                }

                for (int var6 = 0; var6 < var0; var6++) {
                    (ints[var6])[0] = var1;
                    (ints[var6])[1] = var2 + 8;
                    (ints[var6])[2] = var4;
                    (ints[var6])[3] = var5;
                    var2 += var5;
                }

                boolean var7 = false;
                switch (gameState) {
                    case 6:
                    case 15:
                    case 17:
                        var7 = true;
                    default:
                        if (var7) {
                            var1 = var4;
                            int[][] ints2 = (int[][])ints;
                            int[][] ints3;
                            if (ints == null) {
                                ints3 = null;
                            } else {
                                var2 = menuSprites[62].um_f_327(9) << 1;
                                if (!km_q_693()) {
                                    ints2[0][0] = 0;
                                    ints2[0][2] = 0;
                                } else {
                                    ints2[0][0] = ints2[0][0] + (var1 - var2 >> 1);
                                    ints2[0][2] = var2;
                                    ints2[0][1] = ints2[0][1] - (var2 >> 1);
                                    ints2[0][3] = ints2[0][3] + (var2 >> 1);
                                }

                                if (!km_r_699()) {
                                    ints2[u_i_bE - 1][0] = 0;
                                    ints2[u_i_bE - 1][2] = 0;
                                } else {
                                    ints2[u_i_bE - 1][0] = ints2[u_i_bE - 1][0] + (var1 - var2 >> 1);
                                    ints2[u_i_bE - 1][2] = var2;
                                    ints2[u_i_bE - 1][3] = ints2[u_i_bE - 1][3] + (var2 >> 1);
                                }

                                ints3 = ints2;
                            }

                            ints = ints3;
                        }

                        return (int[][])ints;
                }
        }
    }

    private static void um_an_234() {
        if (u_aai_l == null) {
            u_aai_l = km_a_289(u_ai_D);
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
                    u_z_al = true;
                }

                if (um_a_206(u_aai_l[var0])) {
                    u_z_z = true;
                    boolean var1 = u_z_y;
                    k_z_g = u_z_y;
                    um_a_78(4, 5);
                    um_g_337(4);
                }
            }
        }
    }

    private static boolean km_C_10() {
        return um_a_86(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
    }

    private static void um_ao_235() {
        if (menuSprites[62] != null) {
            if (u_ai_az == null && u_ai_az == null) {
                u_ai_az = new int[4];
                int var0 = menuSprites[62].um_f_327(8);
                int var1 = DeviceConfig.screenWidth - var0;
                u_ai_az[0] = var1;
                u_ai_az[1] = 0;
                u_ai_az[2] = var0;
                u_ai_az[3] = var0;
            }

            if (um_b_275(u_ai_az)) {
                u_i_en = 7;
            } else {
                u_i_en = 8;
            }

            if (um_a_206(u_ai_az)) {
                u_z_e = true;
                um_g_337(33);
            }
        }
    }

    static boolean km_a_88() {
        if (!km_E_18()) {
            return false;
        }

        int var0 = menuSprites[63].um_g_336(4);
        int var1 = 15;
        if (selectedEventCategory != 6) {
            var0 += 20;
            var1 -= 10;
        }

        int var2 = DeviceConfig.screenHeight - var0 - 10;
        if (selectedEventCategory == 6) {
            var2 = DeviceConfig.screenHeight - var0 - menuSprites[62].um_g_336(3);
        }

        return um_b_254(var1, var2, var0, var0);
    }

    static boolean km_b_408() {
        if (!km_E_18()) {
            return false;
        } else {
            return km_a_88()
                ? false
                : um_b_254(0, (DeviceConfig.screenHeight >> 1) - (menuSprites[63].um_g_336(0) >> 1), DeviceConfig.screenWidth >> 1, menuSprites[63].um_g_336(0))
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

        byte var0 = 47;
        int var1 = menuSprites[11].um_f_327(6);
        int var2 = (menuSprites[11].um_g_336(6) << 1) + menuSprites[29].um_g_336(17);
        if (selectedEventCategory == 6) {
            var0 = 65;
        }

        return um_b_254(0, var0, var1 << 1, var2);
    }

    static boolean um_d_299() {
        if (!u_z_e && (playerRacer.u_i_L == 3 || selectedEventCategory == 6)) {
            if (u_ai_aA == null) {
                um_ap_236();
            }

            if (um_b_275(u_ai_aA) && ++u_i_eo > 15) {
                u_i_eo = 0;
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
            return km_a_88()
                ? false
                : um_b_254(
                    DeviceConfig.screenWidth >> 1,
                    (DeviceConfig.screenHeight >> 1) - (menuSprites[63].um_g_336(2) >> 1),
                    DeviceConfig.screenWidth >> 1,
                    menuSprites[63].um_g_336(2)
                );
        }
    }

    static boolean km_f_587() {
        if (!km_E_18()) {
            return false;
        }

        int var0 = RaceEntity.k_ok_a.um_f_327(5);
        int var1 = RaceEntity.k_ok_a.um_g_336(5);
        int var2 = DeviceConfig.screenWidth - var0 >> 1;
        int var3 = DeviceConfig.screenHeight - var1;
        return um_b_254(var2, var3, var0, var1);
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

    private static void um_ap_236() {
        if (u_ai_aA == null) {
            (u_ai_aA = new int[4])[0] = 260;
            u_ai_aA[1] = 196;
            u_ai_aA[2] = menuSprites[25].um_f_327(18);
            u_ai_aA[3] = menuSprites[25].um_g_336(18);
        }
    }

    static boolean um_g_335() {
        if (u_ai_aA == null) {
            um_ap_236();
        }

        if (um_b_275(u_ai_aA)) {
            u_z_ah = true;
        } else {
            u_z_ah = false;
        }

        if (um_a_206(u_ai_aA)) {
            u_z_ah = false;
            return true;
        } else {
            return false;
        }
    }

    private static void um_aq_237() {
        if (u_aai_n == null && u_aai_n == null) {
            u_aai_n = new int[um_i_351()][4];
            int var0 = um_i_351();

            for (int var1 = 0; var1 < var0; var1++) {
                int var2 = 30 + var1 % 3 * 56;
                int var3 = 40 + var1 / 3 * 48;
                u_aai_n[var1][0] = var2;
                u_aai_n[var1][1] = var3;
                u_aai_n[var1][2] = 45;
                u_aai_n[var1][3] = 45;
            }
        }

        int driverPortraitSpriteId = getDriverPortraitSpriteId(u_i_bQ);
        int var5 = menuSprites[driverPortraitSpriteId].um_f_327(0);
        driverPortraitSpriteId = menuSprites[driverPortraitSpriteId].um_g_336(0);
        int var6 = k_i_s;

        for (int i = 0; i < um_i_351(); i++) {
            if (um_b_275(u_aai_n[i])) {
                k_i_s = i;
                u_i_bP = u_i_bQ;
                u_i_bQ = k_i_s;
                u_i_bR = k_as_a[k_i_s];
                if (var6 != k_i_s) {
                    u_i_bJ = 300;
                }

                u_i_bK = -1;
                u_z_al = true;
            }

            if ((um_a_206(u_aai_n[i]) || um_a_86(200, 170 - driverPortraitSpriteId, var5, driverPortraitSpriteId)) && u_i_bJ == 0 && um_j_364(k_i_s)) {
                u_i_bw = u_i_bQ;
                u_z_ai = true;
            }
        }
    }

    private static boolean um_o_398(int var0) {
        if (gameState == 31) {
            if (u_aai_p == null) {
                u_aai_p = new int[2][4];
                int var1 = menuSprites[6].um_f_327(0);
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
                int var2 = menuSprites[6].um_f_327(0);
                u_aai_q[0][0] = 15 - var2 / 2;
                u_aai_q[0][1] = 75 - var2;
                u_aai_q[0][2] = var2 << 1;
                u_aai_q[0][3] = var2 << 1;
                u_aai_q[2][0] = u_aai_q[0][0];
                u_aai_q[2][1] = u_aai_q[0][1] + 110;
                u_aai_q[2][2] = var2 << 1;
                u_aai_q[2][3] = var2 << 1;
                u_aai_q[1][0] = 305 - var2;
                u_aai_q[1][1] = 75 - var2;
                u_aai_q[1][2] = var2 << 1;
                u_aai_q[1][3] = var2 << 1;
                u_aai_q[3][0] = u_aai_q[1][0];
                u_aai_q[3][1] = u_aai_q[1][1] + 110 + -13;
                u_aai_q[3][2] = var2 << 1;
                u_aai_q[3][3] = var2 << 1;
            }

            u_aai_o = u_aai_q;
        } else {
            if (u_aai_r == null) {
                u_aai_r = new int[2][4];
                int var3 = menuSprites[6].um_f_327(0);
                u_aai_r[0][0] = 15 - (var3 >> 1);
                u_aai_r[0][1] = 125 - var3;
                u_aai_r[0][2] = var3 << 1;
                u_aai_r[0][3] = var3 << 1;
                u_aai_r[1][0] = 305 - var3 - (var3 >> 1);
                u_aai_r[1][1] = u_aai_r[0][1];
                u_aai_r[1][2] = u_aai_r[0][2];
                u_aai_r[1][3] = u_aai_r[0][3];
            }

            u_aai_o = u_aai_r;
        }

        if (u_ai_aB == null && u_ai_aB == null) {
            (u_ai_aB = new int[4])[0] = DeviceConfig.screenWidth - 70 >> 1;
            u_ai_aB[1] = 55;
            u_ai_aB[2] = 70;
            u_ai_aB[3] = 70;
        }

        for (int var4 = 0; var4 < u_aai_o.length; var4++) {
            if (um_b_275(u_aai_o[var4])) {
                km_b_457(u_aai_o[var4]);
                if (u_aai_o.length == 4) {
                    u_i_ep = var4;
                    k_i_s = var4 >> 1;
                }

                if (u_aai_o.length == 2) {
                    u_i_ep = var4;
                }
            }

            if (um_a_206(u_aai_o[var4]) && var0 > 1) {
                switch (var4) {
                    case 0:
                        if (gameState != 31 && gameState != 18) {
                            k_as_a[k_i_s] = (short)((k_as_a[k_i_s] - 1 + var0) % var0);
                        } else {
                            u_z_af = true;
                            k_i_s = (k_i_s - 1 + k_i_t) % k_i_t;
                        }
                        break;
                    case 1:
                        if (gameState != 31 && gameState != 18) {
                            k_as_a[k_i_s] = (short)((k_as_a[k_i_s] + 1) % var0);
                        } else {
                            u_z_af = true;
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

        if (um_r_409()) {
            return true;
        }

        int var5 = 0;
        switch (gameState) {
            case 12:
            case 16:
                var5 = 1;
            default:
                if (((var5) != 0)) {
                    int var6 = u_aai_o[0][0] + u_aai_o[0][2];
                    int var7 = u_aai_o[1][0];
                    int screenHeight2 = DeviceConfig.screenHeight;
                    int var9 = var7;
                    boolean var10 = false;
                    var5 = var6;
                    if (um_a_86(var6, 0, var9 - var5, screenHeight2)) {
                        if (!um_u_421()) {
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
        int var0 = menuSprites[62].um_f_327(4);
        int var1 = menuSprites[62].um_g_336(4) - 4;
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

    private static boolean um_r_409() {
        if (!km_I_34()) {
            return false;
        }

        km_bW_484();
        if (um_b_275(u_aai_s[0])) {
            u_i_eq = 4;
        } else {
            u_i_eq = 5;
        }

        return um_a_206(u_aai_s[0]);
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

    private static boolean um_u_421() {
        if (!km_G_26()) {
            return false;
        }

        km_bW_484();
        if (um_b_275(u_aai_s[1])) {
            u_i_er = 4;
        } else {
            u_i_er = 5;
        }

        return um_a_206(u_aai_s[1]);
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
        um_g_337(1);
    }

    final void um_f_325() {
        try {
            u_graphics_c = GameEngine.graphics;
            GameEngine.graphics = u_graphics_b;
            if (u_z_n) {
                if (gameState != 42) {
                    GameEngine.um_h_343();
                }

                u_z_n = false;
                u_i_bb = 0;
                u_i_bc = 0;
                um_f_328(0);
            }

            um_f_328(1);
            int screenHeight2 = DeviceConfig.screenHeight;
            int screenWidth2 = DeviceConfig.screenWidth;
            GameEngine.um_b_270(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
            um_f_328(2);
            if (u_z_m) {
                um_f_328(3);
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
                    um_r_409();
                    AnimatedSprite sprite = menuSprites[62];
                    int var5 = u_aai_s[0][0];
                    int var6 = u_aai_s[0][1];
                    int var7 = var5;
                    int var8 = u_i_eq;
                    Graphics g = graphics;
                    sprite.um_a_167(g, var8, var7, var6, 0, 0, 0);
                    u_aoj_c[2].um_a_72(1);
                    sprite = u_aoj_c[2];
                    var5 = u_aai_s[0][0] + u_aai_s[0][2] >> 1;
                    var7 = DeviceConfig.screenHeight - u_aai_s[0][3] / 2;
                    var8 = var5;
                    String text2 = text;
                    Graphics g2 = graphics;
                    sprite.um_a_170(g2, text2, var8, var7, 3, true);
                }

                if (k_i_r == 4 && !isRaceFinished) {
                    AnimatedSprite sprite2 = menuSprites[62];
                    int var13 = u_ai_az[0];
                    int var14 = u_ai_az[1];
                    int var15 = var13;
                    int var16 = u_i_en;
                    Graphics g3 = graphics;
                    sprite2.um_a_167(g3, var16, var15, var14, 0, 0, 0);
                }
            }

            String text3;
            if (k_i_q >= 0 && km_G_26() && (text3 = getSoftKeyLabel(k_i_q)) != null) {
                um_u_421();
                AnimatedSprite sprite3 = menuSprites[62];
                int var20 = u_aai_s[1][0];
                int var21 = u_aai_s[1][1];
                int var22 = var20;
                int var23 = u_i_er;
                Graphics g4 = graphics;
                sprite3.um_a_167(g4, var23, var22, var21, 0, 0, 0);
                u_aoj_c[2].um_a_72(1);
                sprite3 = u_aoj_c[2];
                var20 = DeviceConfig.screenWidth - (DeviceConfig.screenWidth - u_aai_s[1][0] >> 1);
                var22 = DeviceConfig.screenHeight - u_aai_s[1][3] / 2;
                var23 = var20;
                String text4 = text3;
                Graphics g5 = graphics;
                sprite3.um_a_170(g5, text4, var23, var22, 3, true);
            }

            if (km_j_635()) {
                Graphics g6 = graphics;
                String text5;
                if ((text5 = getSoftKeyLabel(3)) != null) {
                    um_r_409();
                    AnimatedSprite sprite4 = menuSprites[62];
                    int var30 = u_aai_s[0][0];
                    int var31 = u_aai_s[0][1];
                    int var32 = var30;
                    int var33 = u_i_eq;
                    Graphics g7 = g6;
                    sprite4.um_a_167(g7, var33, var32, var31, 0, 0, 0);
                    u_aoj_c[2].um_a_72(1);
                    sprite4 = u_aoj_c[2];
                    var30 = u_aai_s[0][0] + u_aai_s[0][2] >> 1;
                    var33 = DeviceConfig.screenHeight - u_aai_s[0][3] / 2;
                    int var35 = var30;
                    String text6 = text5;
                    Graphics g8 = g6;
                    sprite4.um_a_170(g8, text6, var35, var33, 3, true);
                }
            }

            u_i_bb++;
            u_i_bc = u_i_bc + GameEngine.k_i_fe;
            if (u_z_N) {
                SoundManager.um_b_240();
            } else if (u_oz_a != null) {
                u_oz_a.updateWithoutThread();
            }

            u_i_ej = u_i_el;
            u_i_ek = u_i_em;
            if (u_z_ac) {
                u_i_el = -1;
                u_i_em = -1;
                u_z_ac = false;
            }

            u_i_ef = u_i_eh;
            u_i_eg = u_i_ei;
            u_i_eh = -1;
            u_i_ei = -1;
            UCls_s.um_a_172(u_graphics_c, UCls_s.u_image_a);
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
