import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class RacingGame extends GameEngine implements UIfc_n, ScreenLayout {
    private static boolean hasSoundQuestion = false;
    private static int previousGameState;
    static int gameState;
    private static int k_i_d;
    private static boolean k_z_b;
    private static boolean k_z_c;
    private static int k_i_e;
    private static int k_i_f;
    private static boolean k_z_d;
    private static boolean k_z_e = false;
    private static int k_i_g = -1;
    private static int[] k_ai_c;
    static int stateStackDepth;
    private static int u_i_bd;
    private static int u_i_be;
    private static int u_i_bf;
    private static int u_i_bg;
    private static int u_i_bh;
    private static int u_i_bi;
    private static int u_i_bj;
    private static int u_i_bk;
    private static boolean u_z_p;
    private static int u_i_bl = ScreenLayout.BOTTOM_ROW_Y;
    private static int u_i_bm = -1;
    private static int u_i_bn = -1;
    private static String[] u_astr_a;
    private static short[] u_as_c;
    private static int u_i_bo;
    private static int u_i_bp;
    static short[] u_as_a;
    private static int u_i_bq;
    private static int u_i_br;
    private static int u_i_bs;
    private static int[] u_ai_z;
    private static int[] u_ai_A;
    private static int[] u_ai_B;
    private static int u_i_bt;
    private static boolean u_z_q;
    private static boolean u_z_r = false;
    static int u_i_c = -1;
    static int engineClassPercent;
    private static long u_j_a;
    private static long u_j_b;
    private static int u_i_bu;
    private static boolean u_z_s;
    private static final int u_i_bv;
    private static int[] u_ai_C = new int[u_i_bv = DeviceConfig.screenWidth];
    private static int u_i_bw;
    private static int u_i_bx;
    private static int u_i_by;
    private static boolean u_z_t;
    private static int u_i_bz = milliToFixed(500);
    private static String u_str_b;
    private static String u_str_c;
    private static int u_i_bA;
    private static int u_i_bB = DeviceConfig.screenHeight - 21;
    private static int[] u_ai_D;
    private static int[] u_ai_E;
    private static int[][] u_aai_c;
    private static int[][] u_aai_d;
    private static boolean u_z_u;
    private static boolean u_z_v;
    private static String u_str_d;
    private static String u_str_e;
    private static boolean u_z_w;
    private static int[] u_ai_F = new int[]{150, 35, 33, 34, 82, 41};
    private static int[] u_ai_G = new int[]{17, 46, 30, 31, 32, 7};
    private static int[] u_ai_H = new int[]{158, 160, 270, 162, 163, 164};
    private static int u_i_bC;
    private static int u_i_bD;
    private static boolean u_z_x;
    private static int u_i_bE;
    private static int u_i_bF;
    private static int u_i_bG;
    private static boolean u_z_y = false;
    private static int[] u_ai_I = new int[]{7, 6};
    private static int[] u_ai_J = new int[]{16, 17};
    private static int[][] u_aai_e = new int[][]{{60, 61, 62, 63, 65, 66}};
    private static String u_str_f;
    private static String[] u_astr_b;
    private static String u_str_g;
    private static int u_i_bH;
    private static int u_i_bI;
    private static int[] u_ai_K = new int[]{93, 94, 102, 98, 97, 96};
    private static byte u_b_b;
    private static int[] u_ai_L = new int[]{194, 195, 196, 198};
    private static int[] u_ai_M = new int[]{14, 14, 14, 14};
    private static int[] u_ai_N = new int[]{170, 171, 172, 173};
    private static int[] u_ai_O = new int[]{197, 30, 193, 192, 157};
    private static int[] u_ai_P = new int[]{18, 18, 14, 15, 45};
    private static int[] u_ai_Q = new int[]{166, 165, 167, 168, 169};
    private static int[] u_ai_R = new int[]{14, 14, 14};
    private static int[] u_ai_S = new int[]{68, 69, 70};
    private static int[] u_ai_T = new int[]{200, 201, 202, 203};
    private static int[] u_ai_U = new int[6];
    private static int[] u_ai_V = new int[6];
    private static int[] u_ai_W = new int[]{8, 6, 4, 3, 2, 1};
    private static boolean u_z_z = false;
    private static int u_i_bJ;
    private static boolean u_z_A = false;
    private static int u_i_bK;
    private static int[][] u_aai_f = new int[][]{{71, 72, 73, 74}};
    private static int[][] u_aai_g = new int[][]{{0, 1, 2}, {1, 2, 3}, {2, 3, 4}, {3, 4, 5}};
    private static boolean u_z_B = false;
    private static boolean u_z_C = false;
    private static int u_i_bL = 0;
    private static int u_i_bM = 0;
    private static int u_i_bN;
    private static int u_i_bO;
    private static int u_i_bP;
    private static int[] u_ai_X = new int[]{12, 16};
    private static int u_i_bQ;
    private static int u_i_bR;
    private static String u_str_h;
    private static int[] u_ai_Y = new int[]{1, 5, 59, 3, 6, 8};
    private static int[] u_ai_Z = new int[]{-1, 9, 34, 35, 8, 7};
    private static int[] u_ai_aa = new int[]{1, 59, 3, 6, 8};
    private static int[] u_ai_ab = new int[]{-1, 34, 35, 8, 7};
    private static int u_i_bS = 0;
    private static int u_i_bT;
    private static int[] u_ai_ac = new int[]{59, 60};
    private static int[] u_ai_ad = new int[]{92, 66, 22};
    private static int[] u_ai_ae = new int[]{66, 22};
    private static int u_i_bU;
    private static boolean u_z_D;
    private static String u_str_i;
    private static String u_str_j;
    private static int u_i_bV;
    private static boolean u_z_E = false;
    private static int u_i_bW = milliToFixed(1000);
    private static int u_i_bX;
    private static int u_i_bY;
    private static int u_i_bZ;
    private static int[] u_ai_af = new int[6];
    private static int u_i_ca;
    private static int u_i_cb;
    private static int u_i_cc;
    private static int u_i_cd;
    private static int u_i_ce;
    private static boolean u_z_F = false;
    private static int[] u_ai_ag = new int[6];
    private static int[] u_ai_ah = new int[6];
    static int[] dynamicRoadObjects;
    private static boolean u_z_G;
    private static boolean u_z_H;
    private static int u_i_cf;
    private static int u_i_cg;
    private static int u_i_ch;
    private static int u_i_ci;
    private static int u_i_cj;
    private static int u_i_ck;
    private static int u_i_cl = 120 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int[][] u_aai_h;
    private static int u_i_cm;
    static int[] u_ai_b;
    static boolean u_z_a;
    private static int[][] u_aai_i;
    private static int[][][] u_aaai_c;
    private static int[] u_ai_ai = new int[]{33, 34, 35};
    private static SimpleAudioPlayer u_or_a;
    private static boolean u_z_I = false;
    private static boolean u_z_J = false;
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
    private static int[] u_ai_aj;
    private static int u_i_cn;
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
    private static int CAMERA_LAG_MIN = GameEngine.fixedToInt(750 * -(GameEngine.FIXED_HALF >> 2));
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
    private static int u_i_cz = 0 + screenHeight / 2;
    private static int u_i_cA;
    private static int u_i_cB;
    private static int u_i_cC;
    private static int u_i_cD;
    private static int u_i_cE;
    private static int[] u_ai_ak;
    private static int u_i_cF = milliToFixed(8000);
    private static SoundManager u_oz_a;
    private static boolean u_z_K;
    private static boolean u_z_L;
    private static int u_i_cG;
    static int u_i_C = 0;
    private static int u_i_cH;
    private static int u_i_cI;
    private static int[] u_ai_al;
    private static int u_i_cJ;
    private static int u_i_cK;
    private static int u_i_cL;
    private static int[] u_ai_am;
    private static int u_i_cM;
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
    static int k_i_bZ;
    private static int[] k_ai_ad = new int[]{9, 9, 13, 15, 16};
    private static int k_i_ca;
    static boolean k_z_H;
    private static boolean k_z_I;
    private static boolean k_z_J;
    private static short[][] k_aas_e;
    private static int k_i_cb;
    private static int k_i_cc;
    private static boolean k_z_K;
    private static StringBuffer k_stringBuffer_a;
    private static int k_i_cd = milliToFixed(1000);
    private static int k_i_ce;
    private static int k_i_cf;
    private static int k_i_cg;
    static int startBoostCharge;
    private static boolean u_z_R;
    private static boolean u_z_S;
    private static boolean u_z_T;
    private static int[] u_ai_aw = new int[]{milliToFixed(400)};
    private static int[] u_ai_ax = new int[]{25 * GameEngine.ANGLE_FULL_CIRCLE / 360};
    private static int u_i_dA;
    private static int u_i_dB;
    private static int u_i_dC;
    private static int u_i_dD;
    private static int u_i_dE;
    private static int u_i_dF;
    private static int u_i_dG;
    private static int u_i_dH;
    private static int u_i_dI;
    private static int u_i_dJ;
    private static short[][][] u_aaas_a;
    private static int[] u_ai_ay;
    private static int u_i_dK;
    private static int u_i_dL;
    private static int u_i_dM;
    private static int u_i_dN;
    private static int u_i_dO;
    private static short[] u_as_j;
    private static int u_i_dP = 0;
    private static int u_i_dQ = DeviceConfig.screenHeight - 20;
    private static int u_i_dR = 0;
    static final int u_i_P = milliToFixed(3000);
    private static short[] u_as_k;
    static UCls_g u_og_a;
    static AlphaSpriteAnimator[] u_aoj_a;
    static int u_i_Q;
    static int u_i_R;
    private static int u_i_dS;
    private static int u_i_dT;
    static int u_i_S;
    static int u_i_T;
    private static int[][] u_aai_j;
    private static Image[] u_aimage_a;
    private static Image u_image_a;
    private static int[] u_ai_az = new int[]{6, 6, 8, 3, 8, 2, 8, 1, 6, 6, 3, 9, 6, 4, 7, 3, 6, 4};
    private static int u_i_dU;
    private static int u_i_dV;
    private static byte u_b_c;
    private static int u_i_dW;
    private static short[] u_as_l;
    private static short[] u_as_m;
    private static byte[] u_ab_o;
    private static byte[] u_ab_p;
    private static byte[] u_ab_q;
    private static int[] u_ai_aA;
    private static int[] u_ai_aB;
    private static short[] u_as_n;
    private static short[] u_as_o;
    private static int[] u_ai_aC;
    private static int[] u_ai_aD;
    private static int[] u_ai_aE;
    private static int[] u_ai_aF;
    private static int u_i_dX;
    private static int u_i_dY;
    private static int u_i_dZ;
    private static boolean u_z_U;
    static final int u_i_U;
    static final int u_i_V = (u_i_U = milliToFixed(400)) >> 1;
    static int u_i_W;
    static int resultLateral;
    static int resultProgress;
    static int resultSegment;
    static int convertedLateral;
    static int convertedProgress;
    private static int u_i_ea = 127 << DeviceConfig.fixedPointShift;
    private static int u_i_eb = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    private static int u_i_ec = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    private static int u_i_ed = 67 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int u_i_ee = u_i_ec / 2;
    private static int[][][] u_aaai_e;
    private static int u_i_ef;
    public static int u_i_ac;
    public static int u_i_ad;
    private static int u_i_eg;
    private static int u_i_eh;
    private static boolean u_z_V;
    private static int u_i_ei;
    static boolean u_z_d;
    private static String u_str_k;
    private static Image[] u_aimage_b;
    private static AnimatedSprite[] u_aod_c;
    static AnimatedSprite[] menuSprites;
    static AnimatedSprite[] u_aod_b;
    private static boolean u_z_W;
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
    static int u_i_ap;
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
    private static int[] u_ai_aM;
    private static int[] u_ai_aN;
    private static int[] u_ai_aO;
    private static int[] u_ai_aP;
    private static short[] u_as_r;
    private static RaceEntity[][] u_aaok_a;
    private static int u_i_ev;
    private static int[] u_ai_aQ;
    private static int[] u_ai_aR;
    private static int[] u_ai_aS;
    private static int[] u_ai_aT;
    private static int[] u_ai_aU;
    private static int[] u_ai_aV;
    private static int u_i_ew;
    private static int[] u_ai_aW;
    private static short[][][] u_aaas_b;
    private static short[][] u_aas_f;
    private static int u_i_ex;
    private static int[] u_ai_aX;
    private static int[][] u_aai_x;
    private static byte[] u_ab_r;
    private static int u_i_ey;
    private static int[] u_ai_aY;
    private static int[] u_ai_aZ;
    private static int[] u_ai_ba;
    static byte[] u_ab_b;
    static int u_i_au;
    private static int u_i_ez;
    private static byte[] u_ab_s;
    private static short[] u_as_s;
    static short[] u_as_b;
    static byte[] u_ab_c;
    static byte[] u_ab_d;
    static int[] u_ai_n;
    private static byte[] u_ab_t;
    private static byte[] u_ab_u;
    static int[] u_ai_o;
    static byte[] segmentRoadsideImage;
    private static int u_i_eA;
    private static int u_i_eB;
    private static int u_i_eC;
    private static int u_i_eD;
    private static int u_i_eE;
    private static int u_i_eF;
    private static int u_i_eG;
    private static int u_i_eH;
    private static int u_i_eI;
    private static int u_i_eJ;
    private static int u_i_eK;
    private static int u_i_eL;
    private static int u_i_eM;
    private static int u_i_eN;
    private static int u_i_eO;
    private static int[] u_ai_bb;
    private static int u_i_eP;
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
    static int u_i_ay;
    private static boolean[] u_az_a;
    private static int[] u_ai_bd;
    private static boolean[] u_az_b;
    private static boolean[] u_az_c;
    static int[] u_ai_p;
    static AnimatedSprite u_od_a;
    static int[] u_ai_q;
    static int u_i_az;
    private static int u_i_eT;
    private static int u_i_eU;
    private static long u_j_d;
    static int u_i_aA;
    static int driftCameraYaw;
    private static int u_i_eV;
    static int u_i_aC;
    private static int u_i_eW;
    private static int u_i_eX;
    private static int u_i_eY;
    private static int u_i_eZ;
    private static int u_i_fa;
    private static int u_i_fb;
    private static int u_i_fc;
    private static int u_i_fd;
    private static int u_i_fe;
    private static int u_i_ff;
    private static int u_i_fg;
    private static int u_i_fh;
    private static int u_i_fi;
    private static int u_i_fj;
    static boolean isRaceFinished;
    private static boolean u_z_Y;
    private static int[] u_ai_be;
    private static int[] u_ai_bf;
    private static int u_i_fk;
    private static boolean u_z_Z;
    private static int u_i_fl;
    private static int u_i_fm;
    private static boolean u_z_aa;
    private static int u_i_fn;
    private static int u_i_fo;
    private static int u_i_fp;
    private static int u_i_fq;
    private static int u_i_fr;
    static int weatherIntensity;
    private static int u_i_fs;
    private static short[] u_as_t;
    private static int u_i_ft;
    private static boolean u_z_ab = false;
    private static boolean u_z_ac = true;
    private static byte[] u_ab_v;
    private static int u_i_fu;
    private static int u_i_fv;
    private static int[] u_ai_bg = null;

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

    private static void um_e_301(int var0) {
        k_i_d = var0;
        k_z_b = true;
    }

    private static void um_f_310(int var0) throws Exception {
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
                        um_Q_49();
                        saveGameData();
                        boolean var3 = false;
                    } else if (bytes[0] != SaveRecordLayout.RECORD_SIZE) {
                        um_Q_49();
                        saveGameData();
                        boolean var4 = false;
                    } else {
                        u_i_bt = bytes[1];
                        unlockedDriverFlags = readIntLE(bytes, 2);
                        unlockedTrackFlags = readIntLE(bytes, 6);
                        unlockedClassFlags = readIntLE(bytes, 10);
                        u_i_dC = bytes[14];
                        u_i_dD = bytes[15];
                        completedCupFlags = readIntLE(bytes, 16);
                        u_z_ac = bytes[17] > 0;
                        unlockedCupFlags = readIntLE(bytes, 19);

                        for (int var5 = 0; var5 < 6; var5++) {
                            unusedSavedInts[var5] = readIntLE(bytes, 23 + (var5 << 2));
                        }

                        for (int var6 = 0; var6 < cupMedalFlags.length; var6++) {
                            cupMedalFlags[var6] = readIntLE(bytes, 47 + (var6 << 2));
                        }

                        newCupFlags = readIntLE(bytes, SaveRecordLayout.NEW_CUP_FLAGS_OFFSET);
                        k_z_K = bytes[SaveRecordLayout.VIBRATION_FLAG_OFFSET] == 1;
                        boolean var7 = true;
                    }

                    k_stringBuffer_a = new StringBuffer();
                    u_az_a = new boolean[62];
                    u_ai_bd = new int[62];
                    u_az_c = new boolean[368];
                    u_az_b = new boolean[22];
                    GameEngine.um_a_155("/1", 0, 1);
                    String text = "UTF-8";
                    GameEngine.u_str_a = "UTF-8";
                    u_aimage_b = new Image[20];
                    u_aod_c = new AnimatedSprite[4];
                    menuSprites = new AnimatedSprite[62];
                    u_aod_b = new AnimatedSprite[92];
                    initSoundSystem();
                    boolean var9 = false;
                    u_z_q = false;
                    boolean var10 = false;
                    u_z_S = false;
                    u_z_T = false;
                    u_z_S = false;
                    u_z_T = false;
                    u_z_d = false;
                    u_z_W = false;
                    u_i_fa = 0;
                    u_i_fb = 0;
                    u_i_fc = 0;
                    u_i_fd = 0;
                    u_i_fe = DeviceConfig.screenWidth;
                    u_i_ff = DeviceConfig.screenHeight;
                    u_i_fh = 0;
                    u_i_fi = 0;
                    u_i_fg = 0 + u_i_ff;
                    u_aai_h = new int[10][2];
                    u_i_cm = 0;
                    UCls_s.um_a_189(false);
                    UCls_s.um_b_224();
                    UCls_l.um_a_189(true);
                    UCls_l.um_b_224();
                    u_as_a = new short[48];
                }

                if (var1 == 1) {
                    u_str_k = "/EN";
                    um_g_318(2);
                }
                break;
            case 2:
                int var11 = var0;
                if (var0 == 0) {
                    GameEngine.um_a_149("/9");
                    menuSprites[0] = loadSpriteImpl(0, 1, 255, true, true);
                    GameEngine.closePackStream();
                    readSoundQuestionProperty();
                    u_z_W = true;
                    u_z_u = false;
                    um_c_268(-1, -1);
                }

                if (var11 == 1) {
                    if (k_i_f > 11000 && u_z_u) {
                        if (!hasSoundQuestion) {
                            u_z_v = true;
                            boolean var12 = true;
                            u_z_q = true;
                            um_a_79(4, 5);
                            um_g_318(4);
                        } else {
                            um_g_318(3);
                        }
                    }

                    if (!u_z_W && !u_z_u) {
                        if (menuSprites[2] == null || menuSprites[3] == null || menuSprites[5] == null) {
                            GameEngine.um_a_149("/9");
                            menuSprites[2] = loadSpriteImpl(2, 1, 255, false, false);
                            menuSprites[3] = loadSpriteImpl(3, 1, 255, true, true);
                            menuSprites[5] = loadSpriteImpl(5, 1, 255, true, true);
                            menuSprites[6] = loadSpriteImpl(6, 1, 255, true, true);
                            GameEngine.closePackStream();
                        }

                        u_ai_p = AnimatedSprite.u_ai_a;
                        GameEngine.um_a_152(u_str_k, 0);
                        (u_astr_a = new String[4])[0] = GameEngine.um_b_227(1);
                        u_astr_a[1] = GameEngine.um_b_227(0);
                        u_astr_a[2] = GameEngine.um_b_227(2);
                        u_astr_a[3] = GameEngine.um_b_227(5);
                        if (u_aod_c[0] == null) {
                            GameEngine.um_a_149("/4");
                            u_aod_c[0] = loadSpriteImpl(0, 15, 255, true, true);
                            u_aod_c[1] = loadSpriteImpl(1, 15, 255, true, true);
                            short[] shorts = (short[])GameEngine.um_a_69(2);
                            u_aod_c[0].um_a_215(shorts);
                            shorts = (short[])GameEngine.um_a_69(3);
                            u_aod_c[1].um_a_215(shorts);
                            GameEngine.closePackStream();
                        }

                        u_z_u = true;
                    }
                }

                if (var11 == 2 && (u_z_W || GameEngine.hasJustResumed || k_i_f > 3000)) {
                    if (k_i_f < 6000) {
                        int var14 = 16777215;
                        GameEngine.graphics.setColor(var14);
                        int screenHeight2 = DeviceConfig.screenHeight;
                        var14 = DeviceConfig.screenWidth;
                        GameEngine.um_c_278(GameEngine.graphics, 0, 0, var14, screenHeight2);
                        byte var16 = 0;
                        if (k_i_f > 3000) {
                            var16 = 1;
                        }

                        AnimatedSprite sprite = menuSprites[0];
                        Graphics graphics = GameEngine.graphics;
                        int var19 = (DeviceConfig.screenWidth >> 1) - (menuSprites[0].um_f_309(var16) >> 1);
                        int var20 = (DeviceConfig.screenHeight >> 1) - (menuSprites[0].um_g_317(var16) >> 1);
                        screenHeight2 = var19;
                        byte var21 = var16;
                        Graphics g = graphics;
                        sprite.um_a_169(g, var21, screenHeight2, var20, 0, 0, 0);
                    } else if (k_i_f < 9000) {
                        GameEngine.graphics.setColor(0);
                        int screenHeight3 = DeviceConfig.screenHeight;
                        int screenWidth2 = DeviceConfig.screenWidth;
                        GameEngine.um_c_278(GameEngine.graphics, 0, 0, screenWidth2, screenHeight3);
                        u_aod_c[1].um_a_73(1);
                        short[] shorts2 = u_aod_c[1].um_a_154(GameEngine.um_b_227(9), screenWidth - 20);
                        AnimatedSprite sprite2;
                        (sprite2 = u_aod_c[1]).u_i_b = 15;
                        AnimatedSprite sprite3 = u_aod_c[1];
                        Graphics graphics2 = GameEngine.graphics;
                        String text2 = GameEngine.um_b_227(9);
                        int var30 = u_i_cz;
                        screenHeight3 = screenCenterX;
                        short[] shorts3 = shorts2;
                        String text3 = text2;
                        Graphics g2 = graphics2;
                        sprite3.um_a_173(g2, text3, shorts3, screenHeight3, var30, 0, -1, 3, -1);
                    } else {
                        GameEngine.graphics.setColor(0);
                        int screenHeight4 = DeviceConfig.screenHeight;
                        int screenWidth3 = DeviceConfig.screenWidth;
                        GameEngine.um_c_278(GameEngine.graphics, 0, 0, screenWidth3, screenHeight4);
                        u_aod_c[1].um_a_73(1);
                        short[] shorts4 = u_aod_c[1].um_a_154(GameEngine.um_b_227(10), screenWidth - 20);
                        AnimatedSprite sprite4;
                        (sprite4 = u_aod_c[1]).u_i_b = 15;
                        AnimatedSprite sprite5 = u_aod_c[1];
                        Graphics graphics3 = GameEngine.graphics;
                        String text4 = GameEngine.um_b_227(10);
                        int var41 = u_i_cz;
                        int screenCenterX2 = screenCenterX;
                        short[] shorts5 = shorts4;
                        String text5 = text4;
                        Graphics g3 = graphics3;
                        sprite5.um_a_173(g3, text5, shorts5, screenCenterX2, var41, 0, -1, 3, -1);
                    }

                    u_z_W = false;
                }

                if (var11 == 3) {
                    unloadMenuSprite(0);
                }
                break;
            case 3:
                int var46 = var0;
                if (var0 == 0) {
                    u_aod_c[1].um_d_281();
                    GameEngine.um_a_152(u_str_k, 2);
                    byte var47 = 9;
                    um_g_321(9, -1);
                    um_a_130(2, u_ai_I);
                    um_c_268(1, -1);
                    GameEngine.um_a_149("/9");
                    if (menuSprites[4] == null) {
                        um_a_124(4, false);
                    }

                    GameEngine.closePackStream();
                    u_z_v = false;
                    u_z_W = true;
                }

                if (var46 == 1) {
                    int justReleasedKey = GameEngine.getJustReleasedKey();
                    if (GameEngine.hasJustResumed) {
                        u_z_v = false;
                    }

                    if (justReleasedKey == 1 || justReleasedKey == 2) {
                        u_z_v = !u_z_v;
                        u_z_W = true;
                    }

                    if (justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11) {
                        boolean var49 = u_z_v;
                        u_z_q = u_z_v;
                        um_a_111(0, 19, false, 0);
                        um_a_79(4, 5);
                        um_g_318(4);
                    }
                }

                boolean var50;
                if (var46 == 2 && (var50 = u_z_W | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite6 = menuSprites[4];
                    Graphics graphics4 = GameEngine.graphics;
                    sprite6.um_a_169(graphics4, 0, 0, 0, 0, 0, 0);
                    sprite6 = menuSprites[4];
                    Graphics graphics5 = GameEngine.graphics;
                    sprite6.um_a_169(graphics5, 1, 0, 0, 0, 0, 0);
                    drawPopup(u_z_v ? 1 : 0, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_W = false;
                }
                break;
            case 4:
                int var54 = var0;
                if (var0 == 0) {
                    showOnDisplay();
                    u_aod_c[1].um_d_281();
                    um_c_268(-1, -1);
                    if ((u_i_bj & 8) != 0) {
                        GameEngine.um_j_339();
                        GameEngine.um_a_152(u_str_k, 2);
                        GameEngine.closePackStream();
                        if (u_z_z) {
                            um_b_246(u_aai_g[u_as_a[16]][u_i_bJ], true);
                        } else if (u_i_bU > 0) {
                            um_b_246(u_i_bU, false);
                        }
                    }

                    GameEngine.um_a_149("/9");
                    menuSprites[7] = null;
                    um_a_124(7, true);
                    AnimatedSprite sprite7;
                    (sprite7 = menuSprites[7]).um_a_82(0, 0, -1);
                    um_b_232(7, 1);
                    menuSprites[4] = null;
                    um_a_124(4, false);
                    if ((u_i_bj & 2) != 0 || (u_i_bj & 8) != 0) {
                        unloadMenuSprite(9);
                        um_a_124(9, false);
                        int[] ints = AnimatedSprite.um_a_131(4, (int[])menuSprites[9].um_a_69(0));
                        menuSprites[9].um_a_130(1, ints);
                        menuSprites[9].paletteCount++;
                        int var57;
                        if ((var57 = getDriverPortraitSpriteId(u_i_bO)) >= 0 && menuSprites[var57] == null) {
                            um_a_124(var57, false);
                        }
                    }

                    GameEngine.closePackStream();
                    u_ai_p = AnimatedSprite.u_ai_a;
                    if (u_aod_c[0] == null) {
                        GameEngine.um_a_149("/4");
                        u_aod_c[0] = loadSpriteImpl(0, 15, 255, true, true);
                        short[] shorts6 = (short[])GameEngine.um_a_69(2);
                        u_aod_c[0].um_a_215(shorts6);
                        GameEngine.closePackStream();
                    }

                    GameEngine.um_j_339();
                    GameEngine.um_a_152(u_str_k, 1);
                    u_str_d = GameEngine.um_b_227(0);
                    u_str_e = GameEngine.um_b_227(1);
                    GameEngine.closePackStream();
                    int var59 = u_i_bj;
                    u_z_p = false;
                    u_i_bi = 0;
                    u_i_be = 0;
                    u_i_bf = 0;
                    u_i_bd = var59;
                    u_i_bg = getLoadStepCount(var59);
                    int var60 = u_i_bd;
                    u_i_bh = (u_i_bd & 2) != 0 ? 240 : ((var60 & 4) != 0 ? 142 : ((var60 & 8) != 0 ? 240 : 0));
                    um_t_382();
                    u_z_W = true;
                }

                if (var54 == 3) {
                    u_i_bj = 0;
                    u_str_d = null;
                    u_str_e = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }
                }

                if (var54 == 1) {
                    if ((u_i_bd & 2) != 0) {
                        um_c_279(false);
                    } else if ((u_i_bd & 8) != 0) {
                        um_c_279(true);
                    } else if ((u_i_bd & 4) != 0) {
                        um_J_28();
                    }

                    if (!u_z_p) {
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
                                u_z_p = true;
                            } else {
                                u_i_be = 0;
                                u_i_bg = getLoadStepCount(u_i_bd);
                            }
                        }
                    }

                    if (u_z_p) {
                        if (u_i_bk == 38 || u_i_bk == 5 || u_i_bk == 6 || u_i_bk == 17) {
                            pushOrRewindToState(u_i_bk);
                            u_z_W = true;
                            break;
                        }

                        um_g_319(milliToFixed(GameEngine.frameDeltaMs));
                        u_z_W = true;
                        int var61;
                        if ((var61 = GameEngine.getJustReleasedKey()) == 5 || var61 == 11) {
                            pushOrRewindToState(u_i_bk);
                            if (u_i_bk == 40 || u_i_bk == 41) {
                                int var62;
                                if ((var62 = getDriverPortraitSpriteId(u_i_bO)) >= 0) {
                                    unloadMenuSprite(var62);
                                }

                                menuSprites[4].um_c_260();
                                unloadMenuSprite(4);
                                menuSprites[7].um_c_260();
                                unloadMenuSprite(7);
                                menuSprites[9].um_c_260();
                                unloadMenuSprite(9);
                                menuSprites[playerSpriteId].um_a_85(0, 0, -1, -1);
                                menuSprites[playerSpriteId].um_b_224();
                            }
                        }
                    }
                }

                if (var54 == 2) {
                    int var63 = ((menuSprites[4] == null && menuSprites[7] == null) ? 1 : 0);
                    int var64 = ((u_z_W | GameEngine.hasJustResumed && (var63 == 0)) ? 1 : 0);
                    int screenHeight5 = DeviceConfig.screenHeight;
                    int screenWidth4 = DeviceConfig.screenWidth;
                    GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth4, screenHeight5);
                    if (!u_z_p || u_i_bk != 38 && u_i_bk != 5 && u_i_bk != 6 && u_i_bk != 17) {
                        if (((var64) != 0)) {
                            AnimatedSprite sprite8 = menuSprites[4];
                            Graphics graphics6 = GameEngine.graphics;
                            sprite8.um_a_169(graphics6, 0, 0, 0, 0, 0, 0);
                            sprite8 = menuSprites[4];
                            Graphics graphics7 = GameEngine.graphics;
                            sprite8.um_a_169(graphics7, 1, 0, 0, 0, 0, 0);
                            if (u_z_p) {
                                if (um_a_66()) {
                                    u_aod_c[1].um_a_73(0);
                                    sprite8 = u_aod_c[1];
                                    int var70 = LoadingLayout.LOADING_TEXT_Y;
                                    String text6 = u_str_e;
                                    Graphics graphics8 = GameEngine.graphics;
                                    sprite8.um_a_172(graphics8, text6, 4, var70, 36, true);
                                }
                            } else {
                                u_aod_c[0].um_a_73(0);
                                sprite8 = u_aod_c[0];
                                int var73 = LoadingLayout.LOADING_TEXT_Y;
                                String text7 = u_str_d;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite8.um_a_172(graphics9, text7, 4, var73, 36, true);
                            }

                            u_z_W = false;
                        }

                        int var76 = u_i_bh == 0 ? 100 : u_i_bh;
                        if (((u_i_bj & 2) != 0 || (u_i_bj & 8) != 0) && (var64 != 0)) {
                            byte var77 = 0;
                            int var78 = raceThumbnailFrame[var77];
                            AnimatedSprite sprite9 = menuSprites[7];
                            var64 = screenCenterX;
                            Graphics graphics10 = GameEngine.graphics;
                            sprite9.um_a_169(graphics10, 0, var64, 0, 0, 0, 0);
                            if (u_z_z) {
                                if (u_i_bJ == 2) {
                                    menuSprites[9].um_a_73(0);
                                    int var81 = 16711680;
                                    GameEngine.graphics.setColor(var81);
                                    sprite9 = menuSprites[9];
                                    int var82 = u_aai_g[u_as_a[16]][0];
                                    var54 = LoadingLayout.CUP_THUMBNAILS_Y;
                                    int var83 = var82;
                                    Graphics graphics11 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics11, var83, 15, var54, 0, 0, 0);
                                    if (u_i_bJ > 0) {
                                        GameEngine.um_d_292(15, LoadingLayout.CUP_THUMBNAILS_Y, 71, 35);
                                    }

                                    sprite9 = menuSprites[9];
                                    var82 = u_aai_g[u_as_a[16]][1];
                                    var78 = LoadingLayout.CUP_THUMBNAILS_Y + 7;
                                    var64 = var82;
                                    Graphics graphics12 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics12, var64, 55, var78, 0, 0, 0);
                                    if (u_i_bJ > 1) {
                                        GameEngine.um_d_292(55, LoadingLayout.CUP_THUMBNAILS_Y + 7, 71, 35);
                                    }

                                    sprite9 = menuSprites[9];
                                    var82 = u_aai_g[u_as_a[16]][u_i_bJ];
                                    int var86 = 15 + u_i_bJ * 40;
                                    int var87 = LoadingLayout.CUP_THUMBNAILS_Y + u_i_bJ * 7;
                                    var78 = var86;
                                    var63 = var82;
                                    Graphics graphics13 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics13, var63, var78, var87, 0, 0, 0);
                                } else {
                                    menuSprites[9].um_a_73(u_i_bJ == 2 ? 0 : 1);
                                    sprite9 = menuSprites[9];
                                    int var89 = u_aai_g[u_as_a[16]][2];
                                    var78 = LoadingLayout.CUP_THUMBNAILS_Y + 14;
                                    var64 = var89;
                                    Graphics graphics14 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics14, var64, 95, var78, 0, 0, 0);
                                    menuSprites[9].um_a_73(u_i_bJ > 1 ? 0 : 1);
                                    sprite9 = menuSprites[9];
                                    var89 = u_aai_g[u_as_a[16]][1];
                                    var78 = LoadingLayout.CUP_THUMBNAILS_Y + 7;
                                    var64 = var89;
                                    Graphics graphics15 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics15, var64, 55, var78, 0, 0, 0);
                                    int var92 = 16711680;
                                    GameEngine.graphics.setColor(var92);
                                    if (u_i_bJ > 1) {
                                        GameEngine.um_d_292(55, LoadingLayout.CUP_THUMBNAILS_Y + 7, 71, 35);
                                    }

                                    menuSprites[9].um_a_73(0);
                                    sprite9 = menuSprites[9];
                                    var89 = u_aai_g[u_as_a[16]][0];
                                    var78 = LoadingLayout.CUP_THUMBNAILS_Y;
                                    var64 = var89;
                                    Graphics graphics16 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics16, var64, 15, var78, 0, 0, 0);
                                    if (u_i_bJ > 0) {
                                        GameEngine.um_d_292(15, LoadingLayout.CUP_THUMBNAILS_Y, 71, 35);
                                    }

                                    menuSprites[9].um_a_73(0);
                                    sprite9 = menuSprites[9];
                                    var89 = u_aai_g[u_as_a[16]][u_i_bJ];
                                    int var94 = 15 + u_i_bJ * 40;
                                    int var95 = LoadingLayout.CUP_THUMBNAILS_Y + u_i_bJ * 7;
                                    var78 = var94;
                                    var64 = var89;
                                    Graphics graphics17 = GameEngine.graphics;
                                    sprite9.um_a_169(graphics17, var64, var78, var95, 0, 0, 0);
                                }
                            } else {
                                menuSprites[9].um_a_73(0);
                                sprite9 = menuSprites[9];
                                int var97 = LoadingLayout.CUP_THUMBNAILS_Y;
                                int var98 = SelectScreensLayout.CUP_TRACK3_X;
                                byte var99 = (byte)var78;
                                Graphics graphics18 = GameEngine.graphics;
                                sprite9.um_a_169(graphics18, var99, var98, var97, 0, 0, 0);
                            }

                            int var101 = u_aai_i[getDriverField(u_i_bO, 0)][3];
                            if (menuSprites[var101] != null) {
                                u_aod_c[0].um_a_73(0);
                                sprite9 = u_aod_c[0];
                                byte var102 = 0;
                                String text8 = raceTrackNames[var102];
                                int var104 = DeviceConfig.screenWidth >> 1;
                                String text9 = text8;
                                Graphics graphics19 = GameEngine.graphics;
                                sprite9.um_a_172(graphics19, text9, var104, 5, 17, true);
                                int[] ints2 = new int[4];
                                menuSprites[var101].um_a_211(ints2, 0, 0, 0, 0);
                                sprite9 = menuSprites[var101];
                                int var108 = SelectScreensLayout.VEHICLE_PORTRAIT_Y;
                                Graphics graphics20 = GameEngine.graphics;
                                sprite9.um_a_169(graphics20, 0, 88, var108, 0, 0, 0);
                                sprite9 = menuSprites[7];
                                Graphics graphics21 = GameEngine.graphics;
                                sprite9.um_a_169(graphics21, 1, 0, 99, 0, 0, 0);
                                menuSprites[7].um_a_114(1, 0, ints2, 0);
                                u_aod_c[0].um_a_73(1);
                                sprite9 = u_aod_c[0];
                                int var111 = ints2[2] - ints2[0] >> 1;
                                String text10 = u_str_f;
                                Graphics graphics22 = GameEngine.graphics;
                                sprite9.um_a_172(graphics22, text10, var111, 99, 17, true);
                            }

                            u_aod_c[1].um_a_73(1);
                            short[] shorts7 = u_aod_c[1].um_a_154(u_str_g, 70);
                            sprite9 = u_aod_c[1];
                            Graphics graphics23 = GameEngine.graphics;
                            String text11 = u_str_g;
                            int var117 = 85 + (110 - shorts7[0] * u_aod_c[1].um_d_280() >> 1);
                            short[] shorts8 = shorts7;
                            String text12 = text11;
                            Graphics g4 = graphics23;
                            sprite9.um_a_173(g4, text12, shorts8, 10, var117, 0, -1, 20, -1);
                        }

                        int var121;
                        if ((var121 = LoadingLayout.PROGRESS_BAR_WIDTH * u_i_bi / var76) > LoadingLayout.PROGRESS_BAR_WIDTH) {
                            var121 = LoadingLayout.PROGRESS_BAR_WIDTH;
                        }

                        GameEngine.graphics.setColor(0);
                        int var122 = LoadingLayout.PROGRESS_BAR_BACKGROUND_HEIGHT;
                        int var123 = LoadingLayout.PROGRESS_BAR_WIDTH;
                        int var124 = LoadingLayout.PROGRESS_BAR_BACKGROUND_Y;
                        GameEngine.um_c_278(GameEngine.graphics, 0, var124, var123, var122);
                        int var125 = var121;
                        int var126 = LoadingLayout.PROGRESS_BAR_Y;
                        GameEngine.um_b_255(GameEngine.graphics, 0, var126, var125, 11);
                        byte var127 = 8;
                        int var128 = var121;
                        int var129 = LoadingLayout.PROGRESS_BAR_Y;
                        boolean var130 = false;
                        Graphics graphics24 = GameEngine.graphics;
                        GameEngine.graphics.setColor(8914952);
                        graphics24.fillRect(0, var129, var128, 8);
                        int screenHeight6 = DeviceConfig.screenHeight;
                        int screenWidth5 = DeviceConfig.screenWidth;
                        GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth5, screenHeight6);
                    }
                }
                break;
            case 5:
                int var134 = var0;
                if (var0 == 0) {
                    um_t_382();
                    u_z_W = true;
                    boolean var135 = false;
                    byte var136 = 5;
                    boolean var137 = false;
                    um_a_111(0, var136, var135, 0);
                    saveGameData();
                    u_i_dD = 100000;
                }

                if (var134 == 1) {
                    int justReleasedKey2 = GameEngine.getJustReleasedKey();
                    um_g_319(milliToFixed(GameEngine.frameDeltaMs));
                    if (u_z_w != um_a_66()) {
                        u_z_w = !u_z_w;
                        u_z_W = true;
                    }

                    if (justReleasedKey2 == 5 || justReleasedKey2 == 11) {
                        um_g_318(6);
                    }
                }

                if (var134 == 2 && u_z_W) {
                    AnimatedSprite sprite10 = menuSprites[1];
                    Graphics graphics25 = GameEngine.graphics;
                    sprite10.um_a_169(graphics25, 0, 0, 0, 0, 0, 0);
                    if (u_z_w) {
                        u_aod_c[0].um_a_73(2);
                        sprite10 = u_aod_c[0];
                        Graphics graphics26 = GameEngine.graphics;
                        String text13 = GameEngine.um_b_227(22);
                        int var143 = DeviceConfig.screenWidth >> 1;
                        var134 = MainMenuLayout.TITLE_PROMPT_Y;
                        int var144 = var143;
                        String text14 = text13;
                        Graphics g5 = graphics26;
                        sprite10.um_a_172(g5, text14, var144, var134, 33, true);
                    }

                    u_z_W = false;
                }
                break;
            case 6:
                int var147 = var0;
                if (var0 == 0) {
                    um_l_355(6);
                    um_m_360(u_as_a[6]);
                    setScreenTitle(27);
                    um_c_268(1, -1);
                    u_z_W = true;
                    u_i_bF = 0;
                    u_z_z = false;
                    GameEngine.mapKey(false, 50, 8);
                    GameEngine.mapKey(false, 52, 10);
                    GameEngine.mapKey(false, 54, 12);
                    GameEngine.mapKey(false, 56, 14);
                    GameEngine.mapKey(false, 53, 11);
                    if (previousGameState == 4 || previousGameState == 46) {
                        um_b_242(0, 5, false);
                    }

                    um_a_205(u_ai_H);
                }

                if (var147 == 3) {
                    u_as_a[6] = (short)u_i_bo;
                    u_i_bq = 6;
                }

                if (var147 == 1) {
                    if (um_c_261()) {
                        u_z_W = true;
                        break;
                    }

                    byte var148 = -1;
                    if (!InGamePromotion.um_a_66()) {
                        var148 = -3;
                    }

                    if (u_i_bF > 0) {
                        u_i_bF--;
                    }

                    if (u_i_bC == 0 && !u_z_x && u_i_bF == 0 && handleMenuNavigation(1, var148, 3, 3, false, false)) {
                        u_z_x = true;
                        u_i_bE = 6;
                        u_i_bF = 8;
                    }

                    if (u_z_x) {
                        if (u_i_bF == 0) {
                            u_i_bD = Math.max(-192, u_i_bD - 64);
                        }
                    } else {
                        u_i_bC = Math.max(0, u_i_bC - 64);
                    }

                    if (u_z_x && u_i_bD == -192 && u_i_bE == 1 && u_ai_G[u_i_bo] != -1) {
                        if (u_ai_G[u_i_bo] == 17 && !um_k_349(3)) {
                            um_g_318(45);
                        } else {
                            um_g_318(u_ai_G[u_i_bo]);
                        }
                    }

                    um_w_391();
                }

                if (var147 == 2) {
                    drawMenuList(6, u_ai_F);
                    drawItemDescription();
                }
                break;
            case 7:
                int var149 = var0;
                if (var0 == 0) {
                    um_n_365(2);
                    um_o_369(0);
                    if (u_z_d) {
                        setScreenTitle(8);
                        um_a_130(2, u_ai_J);
                        setPopupTitle(14);
                    } else {
                        setScreenTitle(24);
                        um_a_130(2, u_ai_I);
                        setPopupTitle(25);
                    }

                    um_c_268(1, 2);
                }

                if (var149 == 4) {
                    um_o_369(0);
                }

                if (var149 == 5) {
                    um_o_369(0);
                }

                if (var149 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_369(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_br == 0) {
                            um_l_353();
                        } else if (u_i_br == 1) {
                            showOnDisplay();
                            um_g_318(-1);
                        }
                    }
                }

                boolean var150;
                if (var149 == 2 && (var150 = u_z_W | GameEngine.hasJustResumed)) {
                    if (u_z_d) {
                        switch (u_i_bT) {
                            case 41:
                                drawRaceStart();
                                break;
                            case 42:
                            case 43:
                                um_q_373();
                        }
                    } else {
                        drawMenuList(6, u_ai_F);
                    }

                    drawPopup(u_i_br, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_W = false;
                }
                break;
            case 8:
                int var151 = var0;
                if (var0 == 0) {
                    um_n_365(2);
                    um_o_369(0);
                    um_g_321(7, 14);
                    um_a_130(2, u_ai_J);
                    um_c_268(1, 2);
                }

                if (var151 == 4) {
                    um_o_369(0);
                }

                if (var151 == 5) {
                    um_o_369(0);
                }

                if (var151 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_369(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_br == 0) {
                            um_l_353();
                        } else if (u_i_br == 1) {
                            um_a_79(4, 6);
                            pushOrRewindToState(4);
                            u_z_z = false;
                            u_z_d = false;
                        }
                    }
                }

                boolean var152;
                if (var151 == 2 && (var152 = u_z_W | GameEngine.hasJustResumed)) {
                    switch (u_i_bT) {
                        case 41:
                            drawRaceStart();
                            break;
                        case 42:
                        case 43:
                            um_q_373();
                    }

                    drawPopup(u_i_br, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_W = false;
                }
                break;
            case 9:
                int var153 = var0;
                if (var0 == 0) {
                    um_n_365(2);
                    um_o_369(0);
                    setPopupTitle(15);
                    um_a_130(2, u_ai_J);
                    um_c_268(1, 2);
                }

                if (var153 == 4) {
                    um_o_369(0);
                }

                if (var153 == 5) {
                    um_o_369(0);
                }

                if (var153 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_369(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_br == 0) {
                            um_l_353();
                        } else if (u_i_br == 1) {
                            isRaceLoaded = false;
                            showOnDisplay();
                            pushOrRewindToState(40);
                        }
                    }
                }

                boolean var154;
                if (var153 == 2 && (var154 = u_z_W | GameEngine.hasJustResumed)) {
                    switch (u_i_bT) {
                        case 41:
                            drawRaceStart();
                            break;
                        case 42:
                        case 43:
                            um_q_373();
                    }

                    drawPopup(u_i_br, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_W = false;
                }
                break;
            case 10:
                int var155 = var0;
                if (var0 == 0) {
                    um_n_365(2);
                    um_o_369(0);
                    setScreenTitle(16);
                    setPopupTitle(25);
                    um_a_130(2, u_ai_I);
                    um_c_268(1, 2);
                    u_z_W = true;
                }

                if (var155 == 4) {
                    um_o_369(0);
                }

                if (var155 == 5) {
                    um_o_369(0);
                }

                if (var155 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_369(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_br == 1) {
                            um_Q_49();
                            initRecordTables();
                            um_o_367();
                            um_n_363();
                            saveGameData();
                        }

                        um_l_353();
                    }
                }

                boolean var156;
                if (var155 == 2 && (var156 = u_z_W | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite11 = menuSprites[4];
                    Graphics graphics27 = GameEngine.graphics;
                    sprite11.um_a_169(graphics27, 0, 0, 0, 0, 0, 0);
                    sprite11 = menuSprites[4];
                    Graphics graphics28 = GameEngine.graphics;
                    sprite11.um_a_169(graphics28, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    sprite11 = menuSprites[7];
                    int var160 = screenBottom - 24;
                    int screenCenterX3 = screenCenterX;
                    Graphics graphics29 = GameEngine.graphics;
                    sprite11.um_a_169(graphics29, 0, screenCenterX3, var160, 0, 0, 0);
                    drawPopup(u_i_br, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_W = false;
                }
                break;
            case 12:
                stateTrackSelect(var0);
                break;
            case 14:
                int var163 = var0;
                if (var0 == 0) {
                    um_l_355(um_h_323());
                    um_m_360(u_as_a[14]);
                    setScreenTitle(32);
                    um_c_268(1, 2);
                    u_z_W = true;
                    u_i_bN = u_i_bO = u_i_bo;
                    u_i_bP = 0;
                    um_a_205(u_ai_K);
                    u_i_bH = 0;
                    u_i_bI = -1;
                }

                if (var163 == 3) {
                    u_as_a[14] = (short)u_i_bo;
                }

                if (var163 == 1) {
                    int var164 = u_i_bo;
                    int var165 = menuSprites[getDriverPortraitSpriteId(u_i_bo)].paletteCount;
                    if (u_i_bH == 0) {
                        boolean var166;
                        int var167 = (var166 = um_i_335(u_i_bo)) ? 7 : 5;
                        int var168 = var166 ? 7 : 5;
                        um_c_268(var166 ? 1 : -1, 2);
                        if (handleMenuInputWithFlag(var165, var167, var168, true) && u_i_bH == 0) {
                            u_i_bw = u_i_bO;
                            u_str_g = GameEngine.um_b_227(263 + GameEngine.randomRange(0, 7));
                            if (u_z_z) {
                                um_g_318(16);
                            } else {
                                um_g_318(12);
                            }
                        } else {
                            u_i_bN = u_i_bO;
                            u_i_bO = u_i_bo;
                            u_i_bP = u_as_c[u_i_bo];
                            if (var164 != u_i_bo) {
                                u_i_bH = 300;
                            }

                            u_i_bI = -1;
                        }

                        boolean keyJustReleased = GameEngine.isKeyJustReleased(1) || GameEngine.isKeyJustReleased(8);
                        boolean keyJustReleased2 = GameEngine.isKeyJustReleased(2) || GameEngine.isKeyJustReleased(14);
                        boolean keyJustReleased3 = GameEngine.isKeyJustReleased(3) || GameEngine.isKeyJustReleased(10);
                        boolean keyJustReleased4 = GameEngine.isKeyJustReleased(4) || GameEngine.isKeyJustReleased(12);
                        boolean var173 = false;
                        int var174 = um_h_323();
                        if (keyJustReleased && u_i_bH == 0) {
                            u_i_bo = (var174 / 2 + u_i_bo) % var174;
                        }

                        if (keyJustReleased2 && u_i_bH == 0) {
                            u_i_bo = (var174 * 3 / 2 + u_i_bo) % var174;
                        }

                        if ((u_i_bo & 1) == 0) {
                            if (keyJustReleased3 && u_i_bH == 0) {
                                var173 = true;
                                u_i_bo++;
                            }
                        } else if (keyJustReleased4 && u_i_bH == 0) {
                            var173 = true;
                            u_i_bo--;
                        }

                        if ((keyJustReleased || keyJustReleased2 || var173) && u_i_bH == 0) {
                            u_z_W = true;
                            u_i_bN = u_i_bO;
                            u_i_bO = u_i_bo;
                            u_i_bP = u_as_c[u_i_bo];
                            if (var164 != u_i_bo) {
                                u_i_bH = 300;
                            }

                            u_i_bI = 1;
                        }

                        if (!var166) {
                            um_w_391();
                        }
                    } else if ((u_i_bH = u_i_bH - GameEngine.frameDeltaMs) < 0) {
                        u_i_bH = 0;
                    }
                }

                if (var163 == 2) {
                    AnimatedSprite sprite12 = menuSprites[4];
                    Graphics graphics30 = GameEngine.graphics;
                    sprite12.um_a_169(graphics30, 0, 0, 0, 0, 0, 0);
                    sprite12 = menuSprites[4];
                    Graphics graphics31 = GameEngine.graphics;
                    sprite12.um_a_169(graphics31, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    sprite12 = menuSprites[7];
                    var163 = screenBottom - 24;
                    int screenCenterX4 = screenCenterX;
                    Graphics graphics32 = GameEngine.graphics;
                    sprite12.um_a_169(graphics32, 0, screenCenterX4, var163, 0, 0, 0);
                    um_y_397();
                    if (!um_i_335(u_i_bo)) {
                        drawItemDescription();
                    }
                }
                break;
            case 15:
                int var180 = var0;
                if (var0 == 0) {
                    um_l_355(4);
                    um_m_360(u_as_a[15]);
                    u_i_bF = 0;
                    setScreenTitle(192);
                    um_c_268(1, 2);
                    um_a_205(u_ai_N);
                    u_z_W = true;
                }

                if (var180 == 3) {
                    u_as_a[15] = (short)u_i_bo;
                    u_i_bq = 15;
                }

                if (var180 == 1) {
                    if (u_i_bF > 0) {
                        u_i_bF--;
                    }

                    if (u_i_bC == 0 && !u_z_x && u_i_bF == 0 && handleMenuInput(1, 7, 3)) {
                        u_z_x = true;
                        u_i_bE = 4;
                        u_i_bF = 8;
                    }

                    if (u_z_x) {
                        if (u_i_bF == 0) {
                            u_i_bD = Math.max(-192, u_i_bD - 64);
                        }
                    } else {
                        u_i_bC = Math.max(0, u_i_bC - 64);
                    }

                    if (u_z_x && u_i_bD == -192 && u_i_bE == 1 && u_ai_M[u_i_bo] != -1) {
                        selectedEventCategory = 0 + u_i_bo + 2;
                        um_g_318(u_ai_M[u_i_bo]);
                    }

                    um_w_391();
                }

                if (var180 == 2) {
                    drawMenuList(4, u_ai_L);
                    drawItemDescription();
                }
                break;
            case 16:
                stateCupSelect(var0);
                break;
            case 17:
                int var181 = var0;
                if (var0 == 0) {
                    um_l_355(5);
                    um_m_360(u_as_a[17]);
                    u_z_z = false;
                    setScreenTitle(150);
                    um_c_268(1, 2);
                    um_a_205(u_ai_Q);
                    u_z_W = true;
                    u_i_bF = 0;
                    um_t_382();
                    if (!um_a_74(0) && (previousGameState == 4 || previousGameState == 38)) {
                        um_b_242(0, 5, false);
                    }
                }

                if (var181 == 3) {
                    u_as_a[17] = (short)u_i_bo;
                    u_i_bq = 17;
                }

                if (var181 == 1) {
                    if (u_i_bF > 0) {
                        u_i_bF--;
                    }

                    if (u_i_bC == 0 && !u_z_x && u_i_bF == 0) {
                        if (handleMenuInput(1, 3, 3)) {
                            u_z_x = true;
                            u_i_bE = 5;
                            u_i_bF = 8;
                        }

                        if (GameEngine.isKeyJustPressed(19)) {
                            um_l_353();
                            um_l_353();
                            um_g_318(6);
                        }
                    }

                    if (u_z_x) {
                        if (u_i_bF == 0) {
                            u_i_bD = Math.max(-192, u_i_bD - 64);
                        }
                    } else {
                        u_i_bC = Math.max(0, u_i_bC - 64);
                    }

                    if (u_z_x && u_i_bD == -192 && u_i_bE == 1 && u_ai_P[u_i_bo] != -1) {
                        if (u_i_bo == 1) {
                            selectedEventCategory = 0;
                        } else if (u_i_bo == 2) {
                            selectedEventCategory = 1;
                        } else if (u_i_bo == 0) {
                            selectedEventCategory = 0;
                            u_z_z = true;
                        }

                        if (u_i_bo != 4) {
                            um_g_318(u_ai_P[u_i_bo]);
                        } else {
                            um_O_43();
                            um_a_79(2, 41);
                            um_g_318(4);
                        }
                    }

                    um_w_391();
                    um_g_319(milliToFixed(GameEngine.frameDeltaMs));
                }

                if (var181 == 2) {
                    drawMenuList(5, u_ai_O);
                    drawItemDescription();
                }
                break;
            case 18:
                stateClassSelect(var0);
                break;
            case 30:
                stateOptions(var0);
                break;
            case 31:
                stateHelp(var0);
                break;
            case 32:
                stateAbout(var0);
                break;
            case 33:
                int var182 = var0;
                if (var0 == 0) {
                    setPopupTitle(0);
                    if (!u_z_z && selectedEventCategory != 6) {
                        um_a_130(1, u_ai_Y);
                        um_l_355(6);
                    } else {
                        um_a_130(1, u_ai_aa);
                        um_l_355(5);
                    }

                    um_m_360(u_i_bS);
                    u_i_bT = getStackedState(stateStackDepth - 1);
                    um_c_268(1, 2);
                    u_z_W = true;
                    if (DeviceConfig.stopSoundsOnPause || !GameEngine.hasJustResumed) {
                        u_z_r = um_a_74(0);
                        int var183 = um_a_64();
                        if (u_z_r && var183 >= 8) {
                            u_z_r = false;
                        }

                        showOnDisplay();
                    }
                }

                if (var182 == 3) {
                    if (k_i_d == 42 && !isRaceFinished) {
                        u_z_d = false;
                    }

                    u_z_W = true;
                    u_i_bS = u_i_bo;
                }

                if (var182 == 1) {
                    if (um_a_74(0) && km_g_603(u_i_c)) {
                        um_p_372(0);
                    }

                    if (um_c_261()) {
                        u_z_W = true;
                        break;
                    }

                    if (handleMenuInput(1, 7, 7)) {
                        if (u_i_bo == 0) {
                            um_l_353();
                        } else if (u_ai_Z[u_i_bo] != -1) {
                            if (!u_z_z && selectedEventCategory != 6) {
                                um_g_318(u_ai_Z[u_i_bo]);
                            } else {
                                um_g_318(u_ai_ab[u_i_bo]);
                            }
                        }

                        u_i_bS = u_i_bo;
                    }
                }

                boolean var184;
                if (var182 == 2 && (var184 = u_z_W | GameEngine.hasJustResumed)) {
                    switch (u_i_bT) {
                        case 41:
                            drawRaceStart();
                            break;
                        case 42:
                        case 43:
                            um_q_373();
                    }

                    drawPopup(u_i_bo, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_W = false;
                }
                break;
            case 34:
                stateInGameOptions(var0);
                break;
            case 35:
                int var185 = var0;
                if (var0 == 0) {
                    setPopupTitle(62);
                    um_a_130(1, null);
                    um_l_355(1);
                    um_m_360(0);
                    um_c_268(-1, 2);
                    u_z_W = true;
                }

                if (var185 == 1) {
                    handleMenuInputWithFlag(1, 5, 5, true);
                }

                boolean var186;
                if (var185 == 2 && (var186 = u_z_W | GameEngine.hasJustResumed)) {
                    switch (u_i_bT) {
                        case 41:
                            drawRaceStart();
                            break;
                        case 42:
                        case 43:
                            um_q_373();
                    }

                    int var187 = DeviceConfig.screenWidth >> 1;
                    int var188 = DeviceConfig.screenHeight >> 1;
                    drawPopupFrame(var187, var188);
                    drawPopupHeadline(var187, var188);
                    int[] ints3 = new int[4];
                    menuSprites[3].um_a_114(u_i_cE, 0, ints3, 0);
                    u_aod_c[1].um_a_73(1);
                    short[] shorts9 = u_aod_c[1].um_a_154(GameEngine.um_b_227(25 + u_i_bo), screenWidth - 10);
                    AnimatedSprite sprite13 = u_aod_c[1];
                    Graphics graphics33 = GameEngine.graphics;
                    String text15 = GameEngine.um_b_227(25 + u_i_bo);
                    shorts9 = shorts9;
                    String text16 = text15;
                    Graphics g6 = graphics33;
                    sprite13.um_a_173(g6, text16, shorts9, 4, 116, 0, -1, 6, -1);
                    u_z_W = false;
                }
                break;
            case 36:
                int var196 = var0;
                int var197 = um_q_374(0) + 1;
                boolean var198 = selectedEventCategory != 0 || var197 >= eventsByType[selectedEventCategory].length || !um_j_342(var197);
                if (var196 == 0) {
                    int var199 = var198 ? 2 : 3;
                    int[] ints4 = var198 ? u_ai_ae : u_ai_ad;
                    um_n_365(var199);
                    um_o_369(0);
                    if (var198) {
                        setPopupTitle(15);
                    } else {
                        setPopupTitle(91);
                    }

                    um_a_130(2, ints4);
                    u_z_W = true;
                    u_i_bU = -1;
                    um_c_268(1, -1);
                }

                if (var196 == 4) {
                    um_o_369(0);
                }

                if (var196 == 5) {
                    um_o_369(0);
                }

                if (var196 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_369(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(3, 3)) {
                        if (u_i_br == (var198 ? 1 : 2)) {
                            isRaceLoaded = false;
                            showOnDisplay();
                            um_a_79(4, u_i_bq);
                            pushOrRewindToState(4);
                        } else if (u_i_br == (var198 ? 0 : 1)) {
                            isRaceLoaded = false;
                            showOnDisplay();
                            pushOrRewindToState(40);
                        } else if (u_i_br == 0 && !var198) {
                            u_i_bU = var197;
                            if (selectedEventCategory == 0) {
                                um_a_79(8, 40);
                            } else {
                                um_a_79(8, 41);
                            }

                            um_g_318(4);
                            u_z_W = false;
                            break;
                        }
                    }
                }

                boolean var201;
                if (var196 == 2 && (var201 = u_z_W | GameEngine.hasJustResumed)) {
                    um_b_258(false);
                    drawPopup(u_i_br, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                }
                break;
            case 37:
                stateRatePrompt(var0);
                break;
            case 38:
                um_y_399(var0);
                break;
            case 39:
                stateRaceGridIntro(var0);
                break;
            case 40:
                um_A_3(var0);
                break;
            case 41:
                um_B_6(var0);
                break;
            case 42:
                um_C_9(var0);
                break;
            case 43:
                um_E_15(var0);
                break;
            case 45:
                int var202 = var0;
                if (var0 == 0) {
                    um_n_365(2);
                    um_o_369(0);
                    setPopupTitle(26);
                    um_a_130(2, u_ai_I);
                    um_c_268(1, 2);
                    u_z_W = true;
                }

                if (var202 == 4) {
                    um_o_369(0);
                }

                if (var202 == 5) {
                    um_o_369(0);
                }

                if (var202 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_369(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        um_l_353();
                        um_M_39(3);
                        saveGameData();
                        if (u_i_br == 0) {
                            pushOrRewindToState(17);
                        } else {
                            um_O_43();
                            um_a_79(2, 41);
                            um_g_318(4);
                        }
                    }
                }

                boolean var203;
                if (var202 == 2 && (var203 = u_z_W | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite14 = menuSprites[4];
                    Graphics graphics34 = GameEngine.graphics;
                    sprite14.um_a_169(graphics34, 0, 0, 0, 0, 0, 0);
                    sprite14 = menuSprites[4];
                    Graphics graphics35 = GameEngine.graphics;
                    sprite14.um_a_169(graphics35, 1, 0, 0, 0, 0, 0);
                    sprite14 = menuSprites[7];
                    int var207 = screenBottom - 24;
                    int screenCenterX5 = screenCenterX;
                    Graphics graphics36 = GameEngine.graphics;
                    sprite14.um_a_169(graphics36, 0, screenCenterX5, var207, 0, 0, 0);
                    drawPopup(u_i_br, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                }
                break;
            case 46:
                um_G_21(var0);
        }

        if (var0 == 2 && gameState != 33 && gameState != 34) {
            u_i_C++;
            u_i_ay++;
        }
    }

    public final void um_a_65() {
        if (!k_z_e) {
            k_z_e = true;

            try {
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (um_a_74(0)) {
                    k_i_g = um_a_64();
                } else {
                    k_i_g = -1;
                }

                um_f_310(5);
                showOnDisplay();
                SoundManager.postRelease(0);
            } catch (Exception e) {
            }

            super.um_a_65();
        }
    }

    public final void um_b_224() {
        if (k_z_e) {
            try {
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (gameState != 42 && km_g_603(k_i_g)) {
                    boolean var0 = false;
                    int var1 = k_i_g;
                    boolean var2 = false;
                    um_a_111(0, var1, var0, 0);
                }

                um_f_310(4);
            } catch (Exception e) {
            }

            k_z_e = false;
            super.um_b_224();
        }
    }

    private static void um_g_318(int var0) {
        if (stateStackDepth < 32) {
            um_e_301(var0);
            k_ai_c[stateStackDepth++] = var0;
        }
    }

    private static void um_l_353() {
        if (stateStackDepth > 0) {
            um_e_301(k_ai_c[--stateStackDepth - 1]);
        }
    }

    private static void pushOrRewindToState(int var0) {
        int stateStackDepth2 = stateStackDepth;
        boolean var2 = false;

        for (int var3 = stateStackDepth2; var3 > 1; var3--) {
            if (var0 == k_ai_c[var3 - 2]) {
                var2 = true;
                stateStackDepth = var3;
                break;
            }
        }

        if (var2) {
            um_l_353();
        } else {
            um_g_318(var0);
        }
    }

    static int getStackedState(int var0) {
        return var0 <= 32 && var0 > 0 ? k_ai_c[var0 - 1] : 0;
    }

    private static void um_a_79(int var0, int var1) {
        u_i_bj = var0;
        u_i_bk = var1;
    }

    private static int getLoadStepCount(int var0) {
        if ((var0 & 2) != 0) {
            return 56;
        } else if ((var0 & 4) != 0) {
            return 18;
        } else {
            return (var0 & 8) != 0 ? 56 : 0;
        }
    }

    private static AnimatedSprite loadSpriteImpl(int var0, int var1, int var2, boolean var3, boolean var4) {
        var4 = var4;
        var3 = var3;
        short var5 = 255;
        var1 = var1;
        var0 = var0;
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).um_a_197(GameEngine.um_a_75(var0), 0);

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
            sprite.um_b_224();
        }

        return sprite;
    }

    private static void initSoundSystem() {
        try {
            GameEngine.loadMimeTypeTable("/0");
            SoundManager.um_b_229(22);
            SoundManager.setMasterVolume(100);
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
            var1 = (var1 = 1 | (var2 ? 65536 : 0)) | (var3 ? 131072 : 0);
            u_az_a[var0] = true;
            u_ai_bd[var0] = var1;
        }
    }

    private static AnimatedSprite loadSpriteSimple(int var0, boolean var1, int var2, int var3) {
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).um_a_197(GameEngine.um_a_75(var0), 0);
        if (var1) {
            for (int var5 = 0; var5 < sprite.paletteCount; var5++) {
                sprite.um_a_85(var5, 0, -1, -1);
            }

            sprite.um_b_224();
        }

        return sprite;
    }

    private static void um_a_124(int var0, boolean var1) {
        menuSprites[var0] = loadSpriteSimple(var0, var1, 0, -1);
    }

    private static void prepareMenuSprite(int var0) {
        menuSprites[var0].um_a_85(0, 0, -1, -1);
        menuSprites[var0].um_b_224();
    }

    private static void um_b_232(int var0, int var1) {
        AnimatedSprite sprite;
        (sprite = menuSprites[var0]).um_a_82(0, var1, -1);
        menuSprites[var0].um_b_224();
    }

    private static void unloadMenuSprite(int var0) {
        if (var0 >= 0) {
            if (menuSprites[var0] != null) {
                menuSprites[var0].um_a_65();
            }

            menuSprites[var0] = null;
        }
    }

    private static void um_c_268(int var0, int var1) {
        u_i_bn = var0;
        u_i_bm = var1;
    }

    private static String getSoftKeyLabel(int var0) {
        return var0 < 4 && var0 > -1 ? u_astr_a[var0] : null;
    }

    private static void um_l_355(int var0) {
        if (u_as_c == null) {
            u_as_c = new short[32];
        } else {
            for (int var1 = 0; var1 < 32; var1++) {
                u_as_c[var1] = 0;
            }
        }

        u_i_bE = var0;
        u_i_bo = 0;
        u_i_bp = var0;
        u_i_bC = DeviceConfig.screenWidth;
        u_i_bD = 0;
        u_z_x = false;
    }

    private static void um_m_360(int var0) {
        if (var0 >= u_i_bp && u_i_bp != 0) {
            var0 %= u_i_bp;
        }

        u_i_bo = var0;
    }

    private static boolean handleMenuInput(int var0, int var1, int var2) {
        return handleMenuNavigation(1, -1, var1, var2, false, false);
    }

    private static boolean handleMenuInputWithFlag(int var0, int var1, int var2, boolean var3) {
        return handleMenuNavigation(var0, -1, var1, var2, var3, false);
    }

    private static boolean um_a_107(int var0, int var1, int var2, boolean var3, boolean var4, boolean var5) {
        return handleMenuNavigation(1, -1, 7, var2, false, var4);
    }

    private static boolean handleMenuNavigation(int var0, int var1, int var2, int var3, boolean var4, boolean param5) { int var5 = param5 ? 1 : 0;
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

        var4 = GameEngine.isKeyHeld(18) || GameEngine.isKeyHeld(5) || GameEngine.isKeyHeld(11);
        boolean var6 = false;
        if ((var2 & 1) != 0) {
            if (var4 || var5 != 1 && var5 != 8) {
                if (var4 || var5 != 2 && var5 != 14) {
                    if (var4 || var5 != 3 && var5 != 10) {
                        if (!var4 && (var5 == 4 || var5 == 12) && var0 > 1) {
                            u_as_c[u_i_bo] = (short)((u_as_c[u_i_bo] + 1) % var0);
                            var6 = true;
                        }
                    } else if (var0 > 1) {
                        u_as_c[u_i_bo] = (short)((u_as_c[u_i_bo] - 1 + var0) % var0);
                        var6 = true;
                    }
                } else if (u_i_bp > 1) {
                    var0 = u_i_bo;

                    do {
                        u_i_bo = (u_i_bo + 1) % u_i_bp;
                    } while ((var1 & 1 << u_i_bo) == 0 && u_i_bo != var0);

                    if (var0 != u_i_bo) {
                        var6 = true;
                    }
                }
            } else {
                var0 = u_i_bo;

                do {
                    u_i_bo = (u_i_bo - 1 + u_i_bp) % u_i_bp;
                } while ((var1 & 1 << u_i_bo) == 0 && u_i_bo != var0);

                if (var0 != u_i_bo) {
                    var6 = true;
                }
            }

            if (var6) {
                u_z_W = true;
                u_i_bA = DeviceConfig.screenWidth;
                u_i_bG = 0;
                u_i_bQ = 40;
            }
        }

        if ((var2 & 2) != 0 && (var5 == 18 || var5 == 5 || var5 == 11)) {
            if (gameState != 33 || (u_ai_ak.length != 5 || u_i_bo != 1) && (u_ai_ak.length != 6 || u_i_bo != 2)) {
                if ((var3 & 2) != 0 && gameState != 30 && gameState != 34 && (!u_z_r || gameState != 33 || u_i_bo != 0)) {
                    um_a_111(0, 19, false, 15);
                }

                u_i_bG = 0;
                return true;
            } else {
                u_z_W = true;
                boolean var7;
                if (!(u_z_q = var7 = !u_z_q)) {
                    showOnDisplay();
                } else {
                    um_a_111(0, 19, false, 15);
                }

                return false;
            }
        } else {
            if ((var2 & 4) != 0 && var5 == 19) {
                um_l_353();
                u_i_bG = 0;
            }

            return false;
        }
    }

    private static void um_n_365(int var0) {
        u_i_br = 0;
        u_i_bs = var0;
    }

    private static void um_a_130(int var0, int[] ints) {
        u_i_cE = var0;
        u_ai_ak = ints;
    }

    private static void um_o_369(int var0) {
        u_i_br = 0;
        u_z_W = true;
    }

    private static boolean handlePopupNavigation(int var0, int var1) {
        return handlePopupInput(var0, var1, false);
    }

    private static boolean handlePopupInput(int var0, int var1, boolean param2) { int var2 = param2 ? 1 : 0;
        var2 = GameEngine.getJustReleasedKey();
        boolean keyHeld = GameEngine.isKeyHeld(18) || GameEngine.isKeyHeld(5) || GameEngine.isKeyHeld(11);
        boolean var4 = false;
        if ((var0 & 1) != 0) {
            if (keyHeld || var2 != 1 && var2 != 8) {
                if (!keyHeld && (var2 == 2 || var2 == 14) && u_i_bs > 1) {
                    u_i_br = (u_i_br + 1) % u_i_bs;
                    var4 = true;
                }
            } else if (u_i_bs > 1) {
                u_i_br = (u_i_br - 1 + u_i_bs) % u_i_bs;
                var4 = true;
            }

            if (var4) {
                u_z_W = true;
            }
        }

        if ((var0 & 2) == 0 || var2 != 18 && var2 != 5 && var2 != 11) {
            if ((var0 & 4) != 0 && var2 == 19) {
                um_l_353();
            }

            return false;
        } else {
            if ((var1 & 2) != 0) {
                if (gameState != 30 && gameState != 34) {
                    um_a_111(0, 19, false, 0);
                }

                try {
                    Thread.sleep(200L);
                } catch (InterruptedException var5) {
                    var5.printStackTrace();
                }
            }

            return true;
        }
    }

    private static void um_n_363() throws Exception {
        if (u_ai_A != null) {
            byte[] bytes;
            (bytes = new byte[(u_ai_A.length << 2) + (u_ai_B.length << 2) + 1])[0] = (byte)(u_ai_A.length + u_ai_B.length);

            for (int var1 = 0; var1 < u_ai_A.length; var1++) {
                writeIntLE(bytes, 1 + (var1 << 2), u_ai_A[var1]);
            }

            for (int var2 = 0; var2 < u_ai_B.length; var2++) {
                writeIntLE(bytes, 1 + (var2 << 2) + (u_ai_A.length << 2), u_ai_B[var2]);
            }

            GameEngine.saveRms("Sonic_Racing_Mode_Record", bytes);
        }
    }

    private static void um_o_367() throws Exception {
        if (u_ai_z != null) {
            byte[] bytes;
            (bytes = new byte[(u_ai_z.length << 2) + 1])[0] = (byte)u_ai_z.length;

            for (int var1 = 0; var1 < u_ai_z.length; var1++) {
                writeIntLE(bytes, 1 + (var1 << 2), u_ai_z[var1]);
            }

            GameEngine.saveRms("Sonic_Racing_Time_Attack", bytes);
        }
    }

    private static void saveGameData() throws Exception {
        byte[] bytes;
        (bytes = new byte[SaveRecordLayout.RECORD_SIZE])[0] = (byte)SaveRecordLayout.RECORD_SIZE;
        bytes[1] = (byte)u_i_bt;
        writeIntLE(bytes, 2, unlockedDriverFlags);
        writeIntLE(bytes, 6, unlockedTrackFlags);
        writeIntLE(bytes, 10, unlockedClassFlags);
        bytes[14] = (byte)u_i_dC;
        bytes[15] = (byte)u_i_dD;
        writeIntLE(bytes, 16, completedCupFlags);
        bytes[17] = (byte)(u_z_ac ? 1 : 0);
        writeIntLE(bytes, 19, unlockedCupFlags);

        for (int var1 = 0; var1 < 6; var1++) {
            writeIntLE(bytes, 23 + (var1 << 2), unusedSavedInts[var1]);
        }

        for (int var2 = 0; var2 < cupMedalFlags.length; var2++) {
            writeIntLE(bytes, 47 + (var2 << 2), cupMedalFlags[var2]);
        }

        writeIntLE(bytes, SaveRecordLayout.NEW_CUP_FLAGS_OFFSET, newCupFlags);
        bytes[SaveRecordLayout.VIBRATION_FLAG_OFFSET] = (byte)(k_z_K ? 1 : 0);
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

    static boolean um_a_74(int var0) {
        if (u_z_q) {
            try {
                return SimpleAudioPlayer.isPlaying();
            } catch (Exception e) {
            }
        }

        return false;
    }

    private static boolean km_g_603(int var0) {
        return var0 == -1 ? false : var0 <= 7;
    }

    private static int getSoundPriority(int var0) {
        byte var1;
        switch (var0) {
            case 10:
                var1 = 1;
                break;
            case 11:
            case 17:
            default:
                var1 = 0;
                break;
            case 12:
                var1 = 8;
                break;
            case 13:
                var1 = 6;
                break;
            case 14:
                var1 = 9;
                break;
            case 15:
                var1 = 10;
                break;
            case 16:
                var1 = 4;
                break;
            case 18:
                var1 = 7;
                break;
            case 19:
                var1 = 5;
                break;
            case 20:
                var1 = 2;
                break;
            case 21:
                var1 = 3;
        }

        return var1;
    }

    private static void um_b_242(int var0, int var1, boolean var2) {
        um_a_111(0, var1, var2, 0);
    }

    static void um_a_111(int var0, int var1, boolean var2, int var3) {
        if (u_z_q) {
            if (var1 >= 0) {
                try {
                    if (u_az_b[var1]) {
                        if (u_or_a != null) {
                            if (SimpleAudioPlayer.isPlaying() && !km_g_603(var1)) {
                                if (km_g_603(u_i_c)) {
                                    return;
                                }

                                if (getSoundPriority(var1) < getSoundPriority(SoundManager.getChannelSoundId(var0))) {
                                    return;
                                }
                            }

                            u_or_a.km_a_146(var1, var2 ? 1 : 0, true);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private static void um_p_372(int var0) {
        try {
            if (u_or_a != null) {
                u_or_a.queueStop();
            }
        } catch (Exception e) {
        }
    }

    static void showOnDisplay() {
        um_a_64();
        if (u_or_a != null) {
            u_or_a.queueStop();
        }
    }

    static int um_a_64() {
        if (u_z_q) {
            if (u_or_a == null) {
                u_or_a = new SimpleAudioPlayer(22, false);
            }

            return u_or_a.currentSoundId;
        } else {
            return -1;
        }
    }

    private static void um_q_373() {
        um_b_258(false);
        um_ad_220();
        if (!isRaceFinished) {
            um_Y_62();
            if (selectedEventCategory == 6) {
                drawTutorialOverlay();
            }
        }

        if (isRaceFinished) {
            if (u_z_L && um_a_66()) {
                u_aod_c[1].um_a_73(0);
                AnimatedSprite sprite = u_aod_c[1];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_227(50);
                int var3 = DeviceConfig.screenWidth >> 1;
                int var4 = DeviceConfig.screenHeight - 14;
                int var5 = var3;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_172(g, text2, var5, var4, 3, true);
            }

            byte var8 = 0;
            switch (raceEventType[var8]) {
                case 0:
                case 5:
                    u_oz_a.um_a_65();
                    if (u_z_L) {
                        AnimatedSprite sprite2 = menuSprites[14];
                        int var10 = RaceHudLayout.LOSE_PICTURE_Y;
                        int var11 = RaceHudLayout.LOSE_PICTURE_X;
                        int racePosition = playerRacer.racePosition;
                        Graphics graphics2 = GameEngine.graphics;
                        sprite2.um_a_169(graphics2, racePosition, var11, var10, 0, 0, 0);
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
                    if (u_z_K) {
                        if (u_z_Y) {
                            u_oz_a.um_a_65();
                            if (u_z_L) {
                                AnimatedSprite sprite3 = menuSprites[14];
                                int var15 = 14 + playerRacer.racePosition;
                                int var16 = RaceHudLayout.LOSE_PICTURE_Y;
                                int var17 = RaceHudLayout.LOSE_PICTURE_X;
                                int var18 = var15;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite3.um_a_169(graphics3, var18, var17, var16, 0, 0, 0);
                            }
                        } else {
                            u_oz_a.um_a_65();
                            AnimatedSprite sprite4 = menuSprites[14];
                            int var21 = RaceHudLayout.LOSE_PICTURE_Y;
                            int var22 = RaceHudLayout.LOSE_PICTURE_X;
                            Graphics graphics4 = GameEngine.graphics;
                            sprite4.um_a_169(graphics4, 13, var22, var21, 0, 0, 0);
                        }
                    }
            }
        }

        km_H_29();
    }

    private static void um_r_376() {
        RaceEntity.isItemBoxEffectActive = false;
        RaceEntity.isRingEffectActive = false;
        RaceEntity.isCrashEffectActive = false;
        resetSegmentMarks();
        dynamicRoadObjects = null;
        RaceEffects.initEffectPool();
        RaceEntity.deactivateAllProjectiles();
        u_i_dR = 0;
        byte var0 = 0;
        int[][] ints = eventParams[raceTrackIndex[var0]];
        var0 = 0;
        lapCount = ints[raceVariantIndex[var0]][5];
        var0 = 0;
        if (raceEventType[var0] == 0 && !u_z_z) {
            lapCount = u_as_a[13] + 1;
        }

        u_ai_q = new int[racers.length];
        u_ai_bf = new int[lapCount];
        u_i_fk = 0;
        u_i_fl = 0;
        u_z_Z = true;
        var0 = 0;
        u_i_fm = milliToFixed(trackInfoE[raceTrackIndex[var0]][0] * 10);
        isRaceLoaded = true;
        u_z_aa = false;
        isRaceFinished = false;
        isStopAndGoPenaltyActive = false;
        var0 = 0;
        switch (raceEventType[var0]) {
            case 0:
            case 2:
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                k_i_bZ = ints[raceVariantIndex[var0]][1];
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
                    timeAttackMedalTimes[var2] = u_ai_z[u_as_a[12] * 3 + var2];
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
                um_k_351(0, milliToFixed(GameEngine.randomRange(8, 12) * 1000));
                isStopAndGoPenaltyActive = false;
                stopAndGoViolationCount = 0;
                stopAndGoTime = 0;
                if ((stopAndGoBestScore = u_ai_A[u_as_a[12]]) == 0) {
                    hasNoRecordYet = true;
                } else {
                    u_i_ca = stopAndGoBestScore;
                    hasNoRecordYet = false;
                }
                break;
            case 5:
                lastButNotLeastScore = 0;
                lastButNotLeastTickMs = System.currentTimeMillis();
                if ((lastButNotLeastBestScore = u_ai_B[u_as_a[12]]) == 0) {
                    hasNoRecordYet = true;
                } else {
                    hasNoRecordYet = false;
                }
            case 6:
            default:
                break;
            case 7:
                u_i_cM = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var5 = u_i_cK = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints3 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                u_i_cL = var5 + ints3[raceVariantIndex[var0]][7];
                u_ai_am = new int[3];

                for (int var7 = 0; var7 < u_ai_am.length; var7++) {
                    var0 = 0;
                    int[][] ints4 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_am[var7] = milliToFixed(ints4[raceVariantIndex[var0]][var7 + 1]);
                }
                break;
            case 8:
                u_i_cJ = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var9 = u_i_cH = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints5 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                u_i_cI = var9 + ints5[raceVariantIndex[var0]][7];
                u_ai_al = new int[3];

                for (int var11 = 0; var11 < u_ai_al.length; var11++) {
                    var0 = 0;
                    int[][] ints6 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_al[var11] = milliToFixed(ints6[raceVariantIndex[var0]][var11 + 1]);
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
        u_i_eT = 0;
        u_i_eU = -1;
        u_j_d = -1L;
        u_i_az = 50 + (u_as_a[18] - 1) * 25;
        int var25 = GameEngine.FIXED_ONE * u_i_az / 100;
        RaceEntity.u_i_ao = um_b_234(RaceEntity.u_i_ai, RaceEntity.u_i_aj, var25);
        RaceEntity.u_i_ap = um_b_234(RaceEntity.u_i_ak, RaceEntity.u_i_al, var25);
        RaceEntity.u_i_aq = um_b_234(RaceEntity.u_i_am, RaceEntity.u_i_an, var25);
        um_N_42(1);
        playerRacer.isActive = true;
        playerRacer.u_i_i = 1;
        RaceEntity.u_i_F = 0;
        RaceEntity.u_i_B = 0;
        um_W_60();
        cameraPitch = 0;
        backgroundYawAccum = 0;
        backgroundPitchAccum = 0;
        u_z_G = false;
        u_z_H = false;
        u_i_cf = -1;
        raceStartPhase = 0;
        cameraYaw = 0;
        cameraYawExtra = 0;
        cameraLateral = playerRacer.lateralPosition;
        cameraProgress = 0;
        cameraSegment = 0;
        u_i_eI = 0;
        u_i_eK = 0;
        u_i_eL = 0;
        u_i_eD = 0;
        randomizeSpeedLines();
        RaceEntity.um_b_224();
        um_U_57();
        u_i_ay = 0;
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
        u_z_U = true;
        u_i_W = 0;
        um_b_258(false);
        um_M_37();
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
        u_i_dE = var28;
        u_i_dF = var29;
        um_S_54(0);
        AnimatedSprite sprite = u_aod_c[1];
        String text = GameEngine.um_b_227(30);
        sprite.um_a_163(text, null);
        u_i_dP = AnimatedSprite.textWidth;
        sortRacePositions();
        totalSegments = lapCount * segmentCount;
        u_i_dB = 0;
        if (u_aaas_a != null) {
            var0 = 0;
            short[][] shorts = u_aaas_a[raceTrackIndex[var0]];
            var0 = 0;
            if (shorts[raceVariantIndex[var0]] != null) {
                var0 = 0;
                shorts = u_aaas_a[raceTrackIndex[var0]];
                var0 = 0;
                label116:
                if (shorts[raceVariantIndex[var0]].length > 0) {
                    if (u_ai_ay != null) {
                        int length = u_ai_ay.length;
                        var0 = 0;
                        short[][] shorts2 = u_aaas_a[raceTrackIndex[var0]];
                        var0 = 0;
                        if (length == shorts2[raceVariantIndex[var0]].length * 3) {
                            var28 = 0;

                            while (true) {
                                if (var28 >= u_ai_ay.length) {
                                    break label116;
                                }

                                u_ai_ay[var28] = 0;
                                var28++;
                            }
                        }
                    }

                    u_ai_ay = null;
                    var0 = 0;
                    shorts = u_aaas_a[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_ay = new int[shorts[raceVariantIndex[var0]].length * 3];
                }
            }
        }

        u_i_dK = -1;
        u_i_dM = -1;
        u_i_dL = 0;
        u_i_dN = 0;
    }

    public static void resetSegmentMarks() {
        for (int var0 = 0; var0 < segmentCount; var0++) {
            u_ai_n[var0] = 0;
            u_ab_c[var0] = 0;
            u_ab_d[var0] = 0;
        }
    }

    private static void km_H_29() {
        if (u_z_s && k_z_H) {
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
            GameEngine.graphics.setColor(0);
            int screenWidth2 = DeviceConfig.screenWidth;
            int font = GameEngine.graphics.getFont().getHeight();
            int var7 = screenWidth2;
            GameEngine.um_c_278(GameEngine.graphics, 0, 0, var7, font);
            var7 = 16777215;
            GameEngine.graphics.setColor(var7);
            GameEngine.um_a_156(
                "Fps:" + var2 / 100 + "." + var2 % 100 + " - Avg fps:" + var4 / 100 + "." + var4 % 100 + "seg:" + playerRacer.segmentIndex, 0, 0, 20
            );
            u_j_a = System.currentTimeMillis();
        }
    }

    private static void um_t_382() {
        int var0 = u_i_bz;
        byte var1 = -1;
        u_i_by = var0 << 1;
        u_z_t = true;
        u_i_bx = var0;
    }

    private static boolean um_a_66() {
        if (u_z_t) {
            return u_i_by > u_i_bx;
        } else {
            return u_i_by > 0 ? u_i_by / u_i_bx % 2 == 0 : false;
        }
    }

    private static boolean um_g_319(int var0) {
        if ((u_i_by -= var0) < 0) {
            if (!u_z_t) {
                u_i_by = 0;
                return true;
            }

            u_i_by = u_i_by + (u_i_bx << 1);
        }

        return false;
    }

    private static void setScreenTitle(int var0) {
        u_str_b = GameEngine.um_b_227(var0);
        AnimatedSprite sprite = u_aod_c[0];
        String text = u_str_b;
        sprite.um_a_163(text, null);
    }

    private static void drawTitleBar() {
        if (u_str_c != u_str_b) {
            u_str_c = u_str_b;
        }

        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        int var0 = DeviceConfig.screenWidth >> 1;
        AnimatedSprite sprite = menuSprites[7];
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_169(graphics, 0, var0, 0, 0, 0, 0);
        u_aod_c[0].um_a_73(0);
        sprite = u_aod_c[0];
        String text = u_str_c;
        sprite.um_a_163(text, null);
        sprite = u_aod_c[0];
        int var4 = var0 + -4;
        String text2 = u_str_c;
        Graphics graphics2 = GameEngine.graphics;
        sprite.um_a_172(graphics2, text2, var4, 6, 17, true);
    }

    private static void um_a_205(int[] ints) {
        u_ai_D = ints;
        u_ai_E = new int[ints.length];

        for (int var1 = 0; var1 < u_ai_D.length; var1++) {
            AnimatedSprite sprite = u_aod_c[1];
            String text = GameEngine.um_b_227(u_ai_D[var1]);
            sprite.um_a_163(text, null);
            u_ai_E[var1] = AnimatedSprite.textWidth;
        }

        u_i_bA = DeviceConfig.screenWidth;
    }

    private static void drawItemDescription() {
        if (u_i_bo < u_ai_D.length && u_i_bo >= 0) {
            u_aod_c[1].um_a_73(1);
            AnimatedSprite sprite = u_aod_c[1];
            String text = GameEngine.um_b_227(u_ai_D[u_i_bo]);
            sprite.um_a_163(text, null);
            sprite = u_aod_c[1];
            Graphics graphics = GameEngine.graphics;
            String text2 = GameEngine.um_b_227(u_ai_D[u_i_bo]);
            int var4 = u_i_bB;
            int var5 = u_i_bA;
            String text3 = text2;
            Graphics g = graphics;
            sprite.um_a_172(g, text3, var5, var4, 0, true);
        }
    }

    private static void um_w_391() {
        if (u_i_bo < u_ai_D.length && u_i_bo >= 0) {
            if (-(u_i_bA -= 4) > u_ai_E[u_i_bo]) {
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
                AnimatedSprite sprite = u_aod_c[1];
                String text = GameEngine.um_b_227(ints[var1][var2]);
                sprite.um_a_163(text, null);
                u_aai_d[var1][var2] = AnimatedSprite.textWidth;
            }
        }

        u_i_bA = DeviceConfig.screenWidth;
    }

    private static void drawTableItemDescription(int var0, int var1) {
        GameEngine.graphics.setColor(0);
        GameEngine.graphics.fillRect(0, u_i_bB - 3, screenWidth, 3);
        u_aod_c[1].um_a_73(1);
        AnimatedSprite sprite = u_aod_c[1];
        String text = GameEngine.um_b_227(u_aai_c[0][var1]);
        sprite.um_a_163(text, null);
        sprite = u_aod_c[1];
        Graphics graphics = GameEngine.graphics;
        String text2 = GameEngine.um_b_227(u_aai_c[0][var1]);
        int var6 = u_i_bB;
        int var7 = u_i_bA;
        text = text2;
        Graphics g = graphics;
        sprite.um_a_172(g, text, var7, var6, 0, true);
    }

    private static void um_e_304(int var0, int var1) {
        if (-(u_i_bA -= 4) > u_aai_d[0][var1]) {
            u_i_bA = DeviceConfig.screenWidth;
        }
    }

    private static void drawMenuList(int var0, int[] ints) {
        int var2 = ((u_z_W | GameEngine.hasJustResumed) ? 1 : 0);
        um_g_319(milliToFixed(GameEngine.frameDeltaMs));
        if (((var2) != 0)) {
            if (menuSprites[1] != null) {
                menuSprites[1].um_c_260();
                unloadMenuSprite(1);
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var5 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, screenCenterX2, var5, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            var5 = u_i_cz;
            screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 6, screenCenterX2, var5, 0, 0, 0);
            var2 = DeviceConfig.screenWidth - MainMenuLayout.LIST_WIDTH >> 1;
            if (k_z_H) {
                sprite = u_aod_c[1];
                String text = "CHEAT ENABLED";
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_172(graphics2, text, 0, 0, 20, true);
            }

            int var9 = var0;
            boolean var10;
            if (!(var10 = InGamePromotion.um_a_66()) && gameState == 6) {
                var9--;
            }

            int var11 = MainMenuLayout.LIST_TOP + (MainMenuLayout.LIST_HEIGHT - var9 * 18) / 2;

            for (int i = 0; i < var0 - (u_z_x ? 0 : u_i_bE - 1); i++) {
                int var13 = 1 << i;
                if (false) {
                    u_aod_c[0].um_a_73(3);
                } else {
                    u_aod_c[0].um_a_73(1);
                }

                if (i == 1 && gameState == 6) {
                    if (!var10) {
                        if (i == var0 - u_i_bE) {
                            u_i_bE--;
                        }
                        continue;
                    }

                    u_aod_c[0].um_a_73(3);
                }

                byte var14 = -5;
                int var15 = 0;
                if (i == u_i_bo) {
                    u_aod_c[0].um_a_73(2 - (u_i_bF & 1));
                    var14 = 5;
                    var15 = 1;
                }

                int var16 = u_z_x ? u_i_bD + var2 + -10 : u_i_bC;
                int var17 = u_z_x ? -192 : var2 + -10;
                String text2;
                int var19;
                String text3;
                int var21;
                if ((var19 = (text2 = GameEngine.um_b_227(ints[i])).length()) > 14) {
                    text3 = text2.substring(0, 12) + "...";
                    var21 = u_i_bG -= 4;
                    if ((var15 != 0) && var21 <= -var19 << 3) {
                        u_i_bG = 98 - var14 * 3;
                    }
                } else {
                    text3 = text2;
                    var21 = 0;
                }

                if (!u_z_x) {
                    sprite = menuSprites[8];
                    int var22 = 10 + (i == var0 - u_i_bE ? Math.max(var16, var17) : var17) + (i == u_i_bo ? 6 : 0);
                    int var23 = var11 + 8;
                    int var24 = var22;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_169(graphics3, 0, var24, var23, 0, 0, 0);
                    if (((var15) != 0)) {
                        if (var19 > 14) {
                            GameEngine.graphics.setClip(18, var11, 98, u_aod_c[0].um_d_280() + 8);
                        }

                        sprite = u_aod_c[0];
                        int var26 = (i == var0 - u_i_bE ? Math.max(var16, var17) : var17) + var14 + var21;
                        int var27 = var11 + 7;
                        int var28 = var26;
                        String text4 = text2;
                        Graphics graphics4 = GameEngine.graphics;
                        sprite.um_a_172(graphics4, text4, var28, var27, 20, true);
                        GameEngine.graphics.setClip(0, 0, screenWidth, screenHeight);
                        if (ints[i] == 197 && um_a_66() && hasAnyNewCup()) {
                            Image image = u_aimage_b[3];
                            int var32 = (i == var0 - u_i_bE ? Math.max(var16, var17) : var17) + var14 + var21 + 180;
                            int var33 = var11 + 7;
                            var15 = var32;
                            Image image2 = image;
                            GameEngine.um_a_174(GameEngine.graphics, image2, var15, var33, 20);
                        }
                    } else {
                        sprite = u_aod_c[0];
                        int var35 = (i == var0 - u_i_bE ? Math.max(var16, var17) : var17) + var14;
                        int var36 = var11 + 7;
                        int var37 = var35;
                        String text5 = text3;
                        Graphics graphics5 = GameEngine.graphics;
                        sprite.um_a_172(graphics5, text5, var37, var36, 20, true);
                        if (ints[i] == 197 && um_a_66() && hasAnyNewCup()) {
                            Image image3 = u_aimage_b[3];
                            int var41 = (i == var0 - u_i_bE ? Math.max(var16, var17) : var17) + var14 + var21 + 180;
                            int var42 = var11 + 7;
                            var15 = var41;
                            Image image4 = image3;
                            GameEngine.um_a_174(GameEngine.graphics, image4, var15, var42, 20);
                        }
                    }

                    if (var16 <= var17 && u_i_bE > 1) {
                        u_i_bC = DeviceConfig.screenWidth;
                        u_i_bE = Math.max(1, u_i_bE - 1);
                    }

                    if (var10 && i == 1 && gameState == 6 && u_i_bE == 1 && u_z_ac && um_a_66()) {
                        GameEngine.graphics.drawImage(u_aimage_b[3], 147, var11 + 10, 20);
                    }
                } else {
                    if (i == var0 - u_i_bE) {
                        var15 = Math.max(var16, var17);
                    } else if (i > var0 - u_i_bE) {
                        var15 = var2 + -10;
                    } else {
                        var15 = var17;
                    }

                    if (u_i_bF != 0) {
                        var15 = Math.max(var16, var17);
                    }

                    sprite = menuSprites[8];
                    int var44 = var15 + 10 + (i == u_i_bo ? 6 : 0);
                    var19 = var11 + 8;
                    int var45 = var44;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.um_a_169(graphics6, 0, var45, var19, 0, 0, 0);
                    sprite = u_aod_c[0];
                    int var47 = var15 + var14;
                    int var48 = var11 + 7;
                    var17 = var47;
                    String text6 = text3;
                    Graphics graphics7 = GameEngine.graphics;
                    sprite.um_a_172(graphics7, text6, var17, var48, 20, true);
                    if (u_i_bD <= -192 && u_i_bE > 1) {
                        u_i_bD = 0;
                        u_i_bE = Math.max(1, u_i_bE - 1);
                    }
                }

                var11 += 18;
            }
        }
    }

    private static void updateTrackInfoLines() {
        if (u_astr_b == null) {
            u_astr_b = new String[2];
        }

        switch (selectedEventCategory) {
            case 1:
                formatTime(u_ai_z[u_as_c[0] * 3], true, true, false);
                u_astr_b[0] = GameEngine.um_b_227(174);
                u_astr_b[1] = k_stringBuffer_a.toString();
                return;
            case 2:
            case 3:
            default:
                byte var0 = 0;
                u_astr_b[0] = GameEngine.um_b_227(151 + raceEventType[var0]);
                u_astr_b[1] = "";
                return;
            case 4:
                formatTime(u_ai_A[u_as_c[0]], true, true, false);
                u_astr_b[0] = GameEngine.um_b_227(174);
                u_astr_b[1] = k_stringBuffer_a.toString();
                return;
            case 5:
                char var1 = GameEngine.um_b_227(176).toCharArray()[0];
                formatThousands(u_ai_B[u_as_c[0]], var1, false);
                u_astr_b[0] = GameEngine.um_b_227(175);
                u_astr_b[1] = k_stringBuffer_a.toString();
        }
    }

    private static void stateTrackSelect(int var0) {
        if (var0 == 0) {
            u_i_bH = 0;
            u_i_bI = 0;
            if (selectedEventCategory == 0) {
                um_l_355(2);
                um_m_360(0);
                u_as_c[0] = u_as_a[12];
                u_as_c[1] = 2;
            } else {
                um_l_355(1);
                um_m_360(0);
                u_as_c[0] = u_as_a[12];
                u_as_a[18] = 1;
            }

            setScreenTitle(31);
            um_c_268(1, 2);
            u_z_W = true;
            um_R_51();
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
            if (u_i_bH != 0) {
                return;
            }

            int var1 = 1;
            switch (u_i_bo) {
                case 0:
                    var1 = eventsByType[selectedEventCategory].length;
                    break;
                case 1:
                    var1 = 5;
            }

            boolean var2;
            if (!(var2 = um_j_342(u_as_c[0]))) {
                um_e_304(0, u_as_c[0]);
            }

            int var3 = var2 ? 7 : 5;
            int var4 = var2 ? 7 : 5;
            um_c_268(var2 ? 1 : -1, 2);
            if (handleMenuInputWithFlag(var1, var3, var4, false)) {
                byte var5 = 0;
                raceModeNames[0] = GameEngine.um_b_227(151 + raceEventType[var5]);
                var5 = 0;
                raceModeHints[0] = GameEngine.um_b_227(177 + raceEventType[var5]);
                isTutorialRace = true;
                if (selectedEventCategory == 0) {
                    um_a_79(2, 40);
                } else {
                    um_a_79(2, 41);
                }

                um_g_318(4);
            } else {
                if (raceTrackSlot[0] > eventsByType[selectedEventCategory][u_as_c[0]][0]) {
                    u_i_bI = -1;
                    if (raceTrackSlot[0] == eventsByType[selectedEventCategory].length - 1 && eventsByType[selectedEventCategory][u_as_c[0]][0] == 0) {
                        u_i_bI = 1;
                    }
                } else if (raceTrackSlot[0] < eventsByType[selectedEventCategory][u_as_c[0]][0]) {
                    u_i_bI = 1;
                    if (raceTrackSlot[0] == 0 && eventsByType[selectedEventCategory][u_as_c[0]][0] == eventsByType[selectedEventCategory].length - 1) {
                        u_i_bI = -1;
                    }
                }

                raceTrackSlot[0] = eventsByType[selectedEventCategory][u_as_c[0]][0];
                raceTrackIndex[0] = eventsByType[selectedEventCategory][u_as_c[0]][0];
                raceVariantIndex[0] = eventsByType[selectedEventCategory][u_as_c[0]][1];
                raceThumbnailFrame[0] = (byte)um_J_29(eventsByType[selectedEventCategory][u_as_c[0]][0]);
                raceSecondaryImageFrame[0] = (byte)um_K_32(eventsByType[selectedEventCategory][u_as_c[0]][0]);
                raceEventType[0] = (byte)selectedEventCategory;
                byte var6 = 0;
                int[][] ints = eventParams[raceTrackIndex[var6]];
                var6 = 0;
                var1 = ints[raceVariantIndex[var6]][4];
                var6 = 0;
                raceTrackNames[0] = GameEngine.um_b_227(trackNameTextIds[raceTrackIndex[var6]][var1]);
                updateTrackInfoLines();
            }
        }

        if (var0 == 2) {
            if (u_i_bI != 0) {
                if (u_i_bI == -1) {
                    if ((u_i_bH += 16) >= screenCenterX) {
                        u_i_bH = 0;
                        u_i_bI = 0;
                    }
                } else if (u_i_bI == 1 && (u_i_bH -= 16) <= -screenCenterX) {
                    u_i_bH = 0;
                    u_i_bI = 0;
                }
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var10 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, screenCenterX2, var10, 0, 0, 0);
            byte var12 = 0;
            um_g_322(raceTrackIndex[var12], SelectScreensLayout.TRACK_OUTLINE_X + 1, SelectScreensLayout.TRACK_OUTLINE_Y + 8, 10054707);
            var12 = 0;
            um_g_322(raceTrackIndex[var12], SelectScreensLayout.TRACK_OUTLINE_X, SelectScreensLayout.TRACK_OUTLINE_Y + 2, 0);
            var12 = 0;
            um_g_322(raceTrackIndex[var12], SelectScreensLayout.TRACK_OUTLINE_X, SelectScreensLayout.TRACK_OUTLINE_Y, um_j_342(u_as_c[0]) ? 16711680 : 9803157);
            screenCenterX2 = menuSprites[6].um_a_68(1);
            var10 = u_i_C / 2 % screenCenterX2;
            int var13 = 0;
            int var14 = 0;
            var0 = 0;
            switch (u_i_bo) {
                case 0:
                    var14 = SelectScreensLayout.SELECTOR_ARROW_RIGHT_X;
                    var13 = SelectScreensLayout.SELECTOR_ARROW_LEFT_X;
                    var0 = SelectScreensLayout.SELECTOR_ARROW_Y + 15;
                    break;
                case 1:
                    var14 = SelectScreensLayout.SELECTOR_ARROW_RIGHT_X - 15;
                    var13 = SelectScreensLayout.SELECTOR_ARROW_LEFT_X + 15;
                    var0 = SelectScreensLayout.SELECTOR_ARROW_Y + ScreenLayout.LAP_TEXT_OFFSET_Y;
            }

            sprite = menuSprites[6];
            int var15 = var0;
            int var16 = var14;
            int var17 = var10;
            Graphics graphics2 = GameEngine.graphics;
            sprite.um_a_170(graphics2, 1, var10, var16, var15, 0, 0, 0);
            sprite = menuSprites[6];
            var10 = var0;
            screenCenterX2 = var13;
            graphics = GameEngine.graphics;
            sprite.um_a_170(graphics, 0, var17, screenCenterX2, var10, 0, 0, 0);
            drawTableItemDescription(0, u_as_c[0]);
            var0 = eventsByType[selectedEventCategory].length;
            var12 = 0;
            byte var19;
            screenCenterX2 = ((var19 = raceTrackIndex[var12]) - 1 + var0) % var0;
            var10 = (var19 + 1 + var0) % var0;
            var13 = (screenCenterX2 - 1 + var0) % var0;
            var17 = (var10 + 1 + var0) % var0;
            var16 = u_aod_c[0].um_d_280();
            var0 = SelectScreensLayout.TRACK_NAME_BASE_Y;
            GameEngine.um_d_285(-1157627904);
            u_aod_c[0].um_a_73(3);
            u_aod_c[1].um_a_73(1);
            if (selectedEventCategory != 0) {
                if (selectedEventCategory != 1 && selectedEventCategory != 4 && selectedEventCategory != 5) {
                    sprite = u_aod_c[1];
                    String text = u_astr_b[0];
                    int var21 = screenCenterX + -4;
                    int var22 = SelectScreensLayout.SELECTOR_ARROW_Y + 42;
                    int var23 = var21;
                    String text2 = text;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_172(graphics3, text2, var23, var22, 17, true);
                } else {
                    sprite = u_aod_c[1];
                    Graphics graphics4 = GameEngine.graphics;
                    String text3 = u_astr_b[0];
                    int var28 = screenCenterX + -4;
                    int var29 = SelectScreensLayout.SELECTOR_ARROW_Y + 42 - u_aod_c[0].um_d_280();
                    int var30 = var28;
                    String text4 = text3;
                    Graphics g = graphics4;
                    sprite.um_a_172(g, text4, var30, var29, 17, true);
                    sprite = u_aod_c[1];
                    text3 = u_astr_b[1];
                    var28 = screenCenterX + -4;
                    int var33 = SelectScreensLayout.SELECTOR_ARROW_Y + 45;
                    int var34 = var28;
                    String text5 = text3;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite.um_a_172(graphics5, text5, var34, var33, 17, true);
                }
            } else {
                u_aod_c[0].um_a_73(3);
                sprite = u_aod_c[0];
                Graphics graphics6 = GameEngine.graphics;
                String text6 = GameEngine.um_b_227(50) + (u_as_c[1] + 1);
                int var39 = screenCenterX + -4;
                int var40 = SelectScreensLayout.SELECTOR_ARROW_Y + ScreenLayout.LAP_TEXT_OFFSET_Y - (var16 >> 1);
                int var41 = var39;
                String text7 = text6;
                Graphics g2 = graphics6;
                sprite.um_a_172(g2, text7, var41, var40, 17, true);
            }

            GameEngine.fillRectTranslucent(
                GameEngine.graphics, 0, SelectScreensLayout.NAME_BAND_Y, DeviceConfig.screenWidth, SelectScreensLayout.NAME_BAND_HEIGHT
            );
            sprite = u_aod_c[0];
            var12 = 0;
            String text8 = raceTrackNames[var12];
            int var45 = screenCenterX + -4;
            int var46 = var0 - SelectScreensLayout.TRACK_NAME_OFFSET;
            int var47 = var45;
            String text9 = text8;
            Graphics graphics7 = GameEngine.graphics;
            sprite.um_a_172(graphics7, text9, var47, var46, 17, true);
            boolean var50 = um_j_342(var13);
            int var51 = ((um_j_342(screenCenterX2)) ? 1 : 0);
            boolean var52 = um_j_342(var19);
            boolean var53 = um_j_342(var10);
            int var54 = ((um_j_342(var17)) ? 1 : 0);
            if (u_i_bH == 0) {
                if ((var51 == 0)) {
                    sprite = menuSprites[9];
                    var45 = SelectScreensLayout.CAROUSEL_SLOT_X1 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET;
                    int var55 = SelectScreensLayout.CAROUSEL_CARD_Y;
                    var54 = var45;
                    var17 = screenCenterX2;
                    Graphics graphics8 = GameEngine.graphics;
                    sprite.um_a_169(graphics8, var17, var54, var55, 0, 0, 0);
                }

                if (!var52) {
                    sprite = menuSprites[9];
                    var45 = SelectScreensLayout.CAROUSEL_SLOT_X2 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET;
                    int var57 = SelectScreensLayout.CAROUSEL_CARD_Y;
                    var54 = var45;
                    byte var58 = var19;
                    Graphics graphics9 = GameEngine.graphics;
                    sprite.um_a_169(graphics9, var58, var54, var57, 0, 0, 0);
                }

                if (!var53) {
                    sprite = menuSprites[9];
                    var45 = SelectScreensLayout.CAROUSEL_SLOT_X3 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET;
                    int var60 = SelectScreensLayout.CAROUSEL_CARD_Y;
                    var54 = var45;
                    var17 = var10;
                    Graphics graphics10 = GameEngine.graphics;
                    sprite.um_a_169(graphics10, var17, var54, var60, 0, 0, 0);
                }

                GameEngine.fillRectTranslucent(
                    GameEngine.graphics, 0, SelectScreensLayout.CAROUSEL_SHADE_Y, DeviceConfig.screenWidth, SelectScreensLayout.CAROUSEL_SHADE_HEIGHT
                );
                if (((var51) != 0)) {
                    sprite = menuSprites[9];
                    var45 = SelectScreensLayout.CAROUSEL_SLOT_X1 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET;
                    var51 = SelectScreensLayout.CAROUSEL_CARD_Y;
                    var17 = var45;
                    var13 = screenCenterX2;
                    Graphics graphics11 = GameEngine.graphics;
                    sprite.um_a_169(graphics11, var13, var17, var51, 0, 0, 0);
                }

                if (var52) {
                    sprite = menuSprites[9];
                    var45 = SelectScreensLayout.CAROUSEL_SLOT_X2 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET;
                    var17 = SelectScreensLayout.CAROUSEL_CARD_Y;
                    var13 = var45;
                    byte var63 = var19;
                    graphics = GameEngine.graphics;
                    sprite.um_a_169(graphics, var63, var13, var17, 0, 0, 0);
                }

                if (var53) {
                    sprite = menuSprites[9];
                    var45 = SelectScreensLayout.CAROUSEL_SLOT_X3 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET;
                    int var64 = SelectScreensLayout.CAROUSEL_CARD_Y;
                    int var65 = var45;
                    int var66 = var10;
                    graphics = GameEngine.graphics;
                    sprite.um_a_169(graphics, var66, var65, var64, 0, 0, 0);
                    return;
                }
            } else {
                if (u_i_bI == -1) {
                    if ((var51 == 0)) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X0 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var67 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var68 = var45;
                        int var69 = screenCenterX2;
                        Graphics graphics12 = GameEngine.graphics;
                        sprite.um_a_169(graphics12, var69, var68, var67, 0, 0, 0);
                    }

                    if (!var52) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X1 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var71 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var72 = var45;
                        byte var73 = var19;
                        Graphics graphics13 = GameEngine.graphics;
                        sprite.um_a_169(graphics13, var73, var72, var71, 0, 0, 0);
                    }

                    if (!var53) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X2 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var75 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var76 = var45;
                        int var77 = var10;
                        Graphics graphics14 = GameEngine.graphics;
                        sprite.um_a_169(graphics14, var77, var76, var75, 0, 0, 0);
                    }

                    if ((var54 == 0)) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X3 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var79 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var80 = var45;
                        int var81 = var17;
                        Graphics graphics15 = GameEngine.graphics;
                        sprite.um_a_169(graphics15, var81, var80, var79, 0, 0, 0);
                    }
                } else if (u_i_bI == 1) {
                    if (!var50) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X1 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var83 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var84 = var45;
                        int var85 = var13;
                        Graphics graphics16 = GameEngine.graphics;
                        sprite.um_a_169(graphics16, var85, var84, var83, 0, 0, 0);
                    }

                    if ((var51 == 0)) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X2 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var87 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var88 = var45;
                        int var89 = screenCenterX2;
                        Graphics graphics17 = GameEngine.graphics;
                        sprite.um_a_169(graphics17, var89, var88, var87, 0, 0, 0);
                    }

                    if (!var52) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X3 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var91 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var92 = var45;
                        byte var93 = var19;
                        Graphics graphics18 = GameEngine.graphics;
                        sprite.um_a_169(graphics18, var93, var92, var91, 0, 0, 0);
                    }

                    if (!var53) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X4 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var95 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var96 = var45;
                        int var97 = var10;
                        Graphics graphics19 = GameEngine.graphics;
                        sprite.um_a_169(graphics19, var97, var96, var95, 0, 0, 0);
                    }
                }

                GameEngine.fillRectTranslucent(
                    GameEngine.graphics, 0, SelectScreensLayout.CAROUSEL_SHADE_Y, DeviceConfig.screenWidth, SelectScreensLayout.CAROUSEL_SHADE_HEIGHT
                );
                if (u_i_bI == -1) {
                    if (((var51) != 0)) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X0 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var99 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var100 = var45;
                        int var101 = screenCenterX2;
                        Graphics graphics20 = GameEngine.graphics;
                        sprite.um_a_169(graphics20, var101, var100, var99, 0, 0, 0);
                    }

                    if (var52) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X1 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var103 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var104 = var45;
                        byte var105 = var19;
                        Graphics graphics21 = GameEngine.graphics;
                        sprite.um_a_169(graphics21, var105, var104, var103, 0, 0, 0);
                    }

                    if (var53) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X2 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var107 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var108 = var45;
                        int var109 = var10;
                        Graphics graphics22 = GameEngine.graphics;
                        sprite.um_a_169(graphics22, var109, var108, var107, 0, 0, 0);
                    }

                    if (((var54) != 0)) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X3 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var111 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var112 = var45;
                        int var113 = var17;
                        Graphics graphics23 = GameEngine.graphics;
                        sprite.um_a_169(graphics23, var113, var112, var111, 0, 0, 0);
                        return;
                    }
                } else if (u_i_bI == 1) {
                    if (var50) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X1 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var115 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var116 = var45;
                        int var117 = var13;
                        Graphics graphics24 = GameEngine.graphics;
                        sprite.um_a_169(graphics24, var117, var116, var115, 0, 0, 0);
                    }

                    if (((var51) != 0)) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X2 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var119 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var120 = var45;
                        int var121 = screenCenterX2;
                        Graphics graphics25 = GameEngine.graphics;
                        sprite.um_a_169(graphics25, var121, var120, var119, 0, 0, 0);
                    }

                    if (var52) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X3 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var123 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var124 = var45;
                        byte var125 = var19;
                        Graphics graphics26 = GameEngine.graphics;
                        sprite.um_a_169(graphics26, var125, var124, var123, 0, 0, 0);
                    }

                    if (var53) {
                        sprite = menuSprites[9];
                        var45 = SelectScreensLayout.CAROUSEL_SLOT_X4 + SelectScreensLayout.CAROUSEL_CARD_X_OFFSET + u_i_bH;
                        int var127 = SelectScreensLayout.CAROUSEL_CARD_Y;
                        int var128 = var45;
                        int var129 = var10;
                        Graphics graphics27 = GameEngine.graphics;
                        sprite.um_a_169(graphics27, var129, var128, var127, 0, 0, 0);
                    }
                }
            }
        }
    }

    private static void um_y_397() {
        int[] ints = new int[4];
        int var1 = um_h_323();
        GameEngine.um_d_285(-872415232);
        int var2 = ((um_i_335(u_i_bo)) ? 1 : 0);
        int var3 = var1 >> 1;

        for (int var4 = 0; var4 < var1; var4++) {
            int var5 = SelectScreensLayout.VEHICLE_GRID_X + var4 % var3 * SelectScreensLayout.VEHICLE_GRID_PITCH;
            int var6 = SelectScreensLayout.VEHICLE_GRID_Y + var4 / var3 * SelectScreensLayout.VEHICLE_GRID_PITCH;
            if (var4 == u_i_bo) {
                if (!um_i_335(var4)) {
                    GameEngine.graphics.setColor(0);
                    GameEngine.graphics.fillRect(var5 - 2, var6 - 2, 24, 24);
                    GameEngine.graphics.setColor(16711680);
                    GameEngine.graphics.fillRect(var5 + 5, var6 + 5, 24, 24);
                } else {
                    switch (u_b_b) {
                        case 1:
                        case 2:
                            GameEngine.graphics.setColor(0);
                            GameEngine.graphics.fillRect(var5 - 2, var6 - 2, 24, 24);
                            GameEngine.graphics.setColor(16711680);
                            GameEngine.graphics.fillRect(var5 + 5, var6 + 5, 24, 24);
                            break;
                        default:
                            GameEngine.graphics.setColor(0);
                            GameEngine.graphics.fillRect(var5 - 2, var6 - 6, 24, 24);
                            GameEngine.graphics.setColor(16711680);
                            GameEngine.graphics.fillRect(var5 + 5, var6 + 1, 24, 24);
                    }
                }
            }

            if (var4 != u_i_bO || (var2 == 0)) {
                AnimatedSprite sprite = menuSprites[60];
                int var8 = var6;
                int var9 = var5;
                int var10 = var4;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_169(graphics, var10, var9, var8, 0, 0, 0);
            }

            if (!um_i_335(var4)) {
                GameEngine.um_d_285(-1879048192);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var5 + 2, var6 + 2, 24, 24);
            }
        }

        int var12 = SelectScreensLayout.VEHICLE_GRID_X + u_i_bO % var3 * SelectScreensLayout.VEHICLE_GRID_PITCH;
        int var13 = SelectScreensLayout.VEHICLE_GRID_Y + u_i_bO / var3 * SelectScreensLayout.VEHICLE_GRID_PITCH;
        if (((var2) != 0)) {
            switch (u_b_b) {
                case 1:
                case 2:
                    AnimatedSprite sprite2 = menuSprites[60];
                    int var15 = var13;
                    var13 = var12;
                    var12 = u_i_bO;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_169(graphics2, var12, var13, var15, 0, 0, 0);
                    break;
                default:
                    AnimatedSprite sprite3 = menuSprites[60];
                    int var18 = var13 - 4;
                    var13 = var12;
                    var12 = u_i_bO;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite3.um_a_169(graphics3, var12, var13, var18, 0, 0, 0);
            }
        }

        String text = GameEngine.um_b_227(getDriverNameTextId(u_i_bN));
        u_str_f = GameEngine.um_b_227(getDriverNameTextId(u_i_bO));
        AnimatedSprite sprite4 = u_aod_c[0];
        String text2 = text;
        sprite4.um_a_163(text2, null);
        menuSprites[7].um_g_317(1);
        menuSprites[7].um_f_309(1);
        sprite4 = menuSprites[7];
        Graphics graphics4 = GameEngine.graphics;
        sprite4.um_a_169(graphics4, 1, 0, 99, 0, 0, 0);
        u_aod_c[0].um_a_73(1);
        menuSprites[7].um_a_114(1, 0, ints, 0);
        sprite4 = u_aod_c[0];
        var12 = ints[2] - ints[0] >> 1;
        String text3 = text;
        Graphics graphics5 = GameEngine.graphics;
        sprite4.um_a_172(graphics5, text3, var12, 99, 17, true);
        if (u_i_bH == 0) {
            u_b_b = 0;
            int driverPortraitSpriteId = getDriverPortraitSpriteId(u_i_bO);
            menuSprites[driverPortraitSpriteId].um_a_73(((var2) != 0) ? 0 : 1);
            sprite4 = menuSprites[driverPortraitSpriteId];
            var3 = SelectScreensLayout.VEHICLE_PORTRAIT_Y;
            var2 = SelectScreensLayout.VEHICLE_PORTRAIT_X;
            Graphics graphics6 = GameEngine.graphics;
            sprite4.um_a_169(graphics6, 0, var2, var3, 0, 0, 0);
        } else {
            u_b_b++;
            int var28 = u_i_bI * DeviceConfig.screenWidth * (300 - u_i_bH) / 300;
            int var29 = u_i_bI * DeviceConfig.screenWidth * u_i_bH / 300;
            menuSprites[getDriverPortraitSpriteId(u_i_bN)].um_a_73(um_i_335(u_i_bN) ? 0 : 1);
            sprite4 = menuSprites[getDriverPortraitSpriteId(u_i_bN)];
            int var30 = SelectScreensLayout.VEHICLE_PORTRAIT_X - var28;
            var13 = SelectScreensLayout.VEHICLE_PORTRAIT_Y;
            var12 = var30;
            Graphics graphics7 = GameEngine.graphics;
            sprite4.um_a_169(graphics7, 0, var12, var13, 0, 0, 0);
            menuSprites[getDriverPortraitSpriteId(u_i_bO)].um_a_73(((var2) != 0) ? 0 : 1);
            sprite4 = menuSprites[getDriverPortraitSpriteId(u_i_bO)];
            var30 = SelectScreensLayout.VEHICLE_PORTRAIT_X + var29;
            var3 = SelectScreensLayout.VEHICLE_PORTRAIT_Y;
            var2 = var30;
            Graphics graphics8 = GameEngine.graphics;
            sprite4.um_a_169(graphics8, 0, var2, var3, 0, 0, 0);
        }

        int var33 = SelectScreensLayout.VEHICLE_PORTRAIT_X + -40;
        var1 = SelectScreensLayout.VEHICLE_PORTRAIT_Y - 55;
        int var34 = var33;
        u_aod_c[1].um_a_73(1);
        sprite4 = u_aod_c[1];
        Graphics graphics9 = GameEngine.graphics;
        String text4 = GameEngine.um_b_227(189);
        int var37 = var34 + 20;
        String text5 = text4;
        Graphics g = graphics9;
        sprite4.um_a_172(g, text5, var37, var1, 40, true);
        sprite4 = u_aod_c[1];
        graphics9 = GameEngine.graphics;
        text4 = GameEngine.um_b_227(187);
        int var40 = var1 + 20;
        int var41 = var37;
        String text6 = text4;
        Graphics g2 = graphics9;
        sprite4.um_a_172(g2, text6, var37, var40, 40, true);
        sprite4 = u_aod_c[1];
        graphics9 = GameEngine.graphics;
        text4 = GameEngine.um_b_227(188);
        int var44 = var1 + 40;
        String text7 = text4;
        Graphics g3 = graphics9;
        sprite4.um_a_172(g3, text7, var41, var44, 40, true);
        int var47 = var34 - 20;
        var1 += 3;
        var2 = u_i_bO * 3;
        var3 = u_ai_az[var2] * 37 / 9 * (300 - u_i_bH) / 300;
        var12 = u_ai_az[var2 + 1] * 37 / 9 * (300 - u_i_bH) / 300;
        var13 = u_ai_az[var2 + 2] * 37 / 9 * (300 - u_i_bH) / 300;
        sprite4 = menuSprites[7];
        int var48 = var1;
        int var49 = var47;
        Graphics graphics10 = GameEngine.graphics;
        sprite4.um_a_169(graphics10, 2, var47, var1, 0, 0, 0);
        sprite4 = menuSprites[7];
        int var51 = var1 + 20;
        int var52 = var47;
        graphics10 = GameEngine.graphics;
        sprite4.um_a_169(graphics10, 2, var49, var51, 0, 0, 0);
        sprite4 = menuSprites[7];
        int var53 = var1 + 40;
        var49 = var47;
        graphics10 = GameEngine.graphics;
        sprite4.um_a_169(graphics10, 2, var52, var53, 0, 0, 0);
        GameEngine.graphics.setClip(var47, var1, var3, 12);
        sprite4 = menuSprites[7];
        int var54 = 3 + (u_ai_az[var2] >= 5 ? 1 : 0);
        int var55 = var1;
        int var56 = var47;
        int var57 = var54;
        Graphics graphics11 = GameEngine.graphics;
        sprite4.um_a_169(graphics11, var57, var49, var48, 0, 0, 0);
        GameEngine.graphics.setClip(var47, var51, var12, 12);
        sprite4 = menuSprites[7];
        int var59 = 3 + (u_ai_az[var2 + 1] >= 5 ? 1 : 0);
        int var60 = var51;
        int var61 = var47;
        int var62 = var59;
        Graphics graphics12 = GameEngine.graphics;
        sprite4.um_a_169(graphics12, var62, var56, var51, 0, 0, 0);
        GameEngine.graphics.setClip(var47, var53, var13, 12);
        sprite4 = menuSprites[7];
        int var64 = 3 + (u_ai_az[var2 + 2] >= 5 ? 1 : 0);
        int var65 = var53;
        int var66 = var64;
        Graphics graphics13 = GameEngine.graphics;
        sprite4.um_a_169(graphics13, var66, var61, var53, 0, 0, 0);
        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        sprite4 = menuSprites[7];
        int var68 = var47 + var3;
        Graphics graphics14 = GameEngine.graphics;
        sprite4.um_a_169(graphics14, 5, var68, var55, 0, 0, 0);
        sprite4 = menuSprites[7];
        int var70 = var47 + var12;
        Graphics graphics15 = GameEngine.graphics;
        sprite4.um_a_169(graphics15, 5, var70, var60, 0, 0, 0);
        sprite4 = menuSprites[7];
        int var72 = var47 + var13;
        Graphics graphics16 = GameEngine.graphics;
        sprite4.um_a_169(graphics16, 5, var72, var65, 0, 0, 0);
    }

    private static void stateClassSelect(int var0) {
        if (var0 == 0) {
            um_l_355(3);
            um_m_360(u_as_a[18]);
            setScreenTitle(46);
            um_c_268(1, 2);
            um_a_205(u_ai_S);
            u_z_W = true;
        }

        if (var0 == 3) {
            u_as_a[18] = (short)u_i_bo;
        }

        if (var0 == 1) {
            boolean var1;
            int var2 = (var1 = um_k_349(u_i_bo)) ? 7 : 5;
            int var3 = var1 ? 7 : 5;
            um_c_268(var1 ? 1 : -1, 2);
            if (handleMenuInputWithFlag(1, var2, var3, true) && u_ai_R[u_i_bo] != -1) {
                um_g_318(u_ai_R[u_i_bo]);
            }

            if (GameEngine.isKeyJustPressed(19)) {
                um_l_353();
                um_l_353();
                um_g_318(17);
            }

            um_w_391();
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var6 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, screenCenterX2, var6, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            var6 = u_i_cz;
            screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 6, screenCenterX2, var6, 0, 0, 0);

            for (int var8 = 2; var8 >= 0; var8--) {
                if (um_k_349(var8)) {
                    menuSprites[10].um_a_73(0);
                } else {
                    menuSprites[10].um_a_73(1);
                }

                int var9 = 6 + var8 * 4 + var8 * 52;
                screenCenterX2 = 40 + var8 * 10;
                sprite = menuSprites[10];
                int var10 = screenCenterX2;
                int var11 = var9;
                int var12 = var8;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_169(graphics2, var12, var11, var10, 0, 0, 0);
                if (var8 == u_i_bo) {
                    sprite = menuSprites[10];
                    int var14 = 3 + u_i_C % 6;
                    var12 = screenCenterX2;
                    int var15 = var9;
                    var6 = var14;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_169(graphics3, var6, var15, var12, 0, 0, 0);
                }
            }

            if (!um_k_349(u_i_bo)) {
                drawItemDescription();
            }
        }
    }

    private static void um_b_246(int var0, boolean param1) { int var1 = param1 ? 1 : 0;
        selectedEventCategory = 0;
        um_R_51();
        RaceEffects.um_e_299();
        raceTrackSlot[0] = (byte)var0;
        raceTrackIndex[0] = (byte)var0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        if (((var1) != 0)) {
            raceModeNames[0] = GameEngine.um_b_227(199);
        } else {
            var1 = 0;
            raceModeNames[0] = GameEngine.um_b_227(151 + raceEventType[var1]);
        }

        var1 = 0;
        raceModeHints[0] = GameEngine.um_b_227(177 + raceEventType[var1]);
        isTutorialRace = true;
        raceThumbnailFrame[0] = (byte)um_J_29(var0);
        raceSecondaryImageFrame[0] = (byte)um_K_32(var0);
        var1 = 0;
        int[][] ints = eventParams[raceTrackIndex[var1]];
        var1 = 0;
        raceEventType[0] = (byte)ints[raceVariantIndex[var1]][0];
        var1 = 0;
        int[][] ints2 = eventParams[raceTrackIndex[var1]];
        var1 = 0;
        var0 = ints2[raceVariantIndex[var1]][4];
        var1 = 0;
        raceTrackNames[0] = GameEngine.um_b_227(trackNameTextIds[raceTrackIndex[var1]][var0]);
        GameEngine.um_b_227(174);
        u_str_g = GameEngine.um_b_227(263 + GameEngine.randomRange(0, 7));
    }

    private static void stateCupSelect(int var0) {
        if (var0 == 0) {
            um_l_355(1);

            for (int var1 = 0; var1 < u_ai_V.length; var1++) {
                u_ai_V[var1] = 0;
                u_ai_U[var1] = 0;
            }

            u_z_A = false;
            um_m_360(0);
            u_as_c[0] = u_as_a[16];
            setScreenTitle(199);
            um_c_268(1, 2);
            setItemDescriptionTable(u_aai_f);
            um_t_382();
            u_z_W = true;
            u_i_bM = u_as_a[16];
            u_z_B = true;
            u_i_bL = 100;
        }

        if (var0 == 3) {
            u_as_a[16] = u_as_c[0];
        }

        if (var0 == 1) {
            int var2 = 1;
            switch (u_i_bo) {
                case 0:
                    var2 = u_ai_T.length;
                default:
                    boolean var3 = um_d_289(u_as_c[0], u_as_a[18]);
                    um_e_304(0, u_as_c[0]);
                    um_g_319(milliToFixed(GameEngine.frameDeltaMs));
                    um_c_268(var3 ? 1 : -1, 2);
                    int var4 = var3 ? 7 : 5;
                    int var5 = var3 ? 7 : 5;
                    if (u_z_B) {
                        if ((u_i_bL -= 30) <= 0) {
                            u_i_bL = 0;
                            u_z_B = false;
                        }
                    } else if (u_z_C) {
                        if ((u_i_bL += 30) >= 100) {
                            if (u_z_x) {
                                u_z_z = true;
                                u_z_C = false;
                                u_i_bJ = 0;
                                um_b_246(u_aai_g[u_as_c[0]][u_i_bJ], u_z_z);
                                if (selectedEventCategory == 0) {
                                    um_a_79(2, 40);
                                } else {
                                    um_a_79(2, 41);
                                }

                                um_g_318(4);
                            } else {
                                u_z_C = false;
                                u_z_B = true;
                                u_i_bM = u_as_c[0];
                            }
                        }
                    } else if (handleMenuInputWithFlag(var2, var4, var5, false)) {
                        u_z_x = true;
                        u_z_C = true;
                    } else if (u_i_bM != u_as_c[0]) {
                        u_z_C = true;
                    }
            }
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var8 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, screenCenterX2, var8, 0, 0, 0);
            screenCenterX2 = u_i_bM;
            int var10 = ((var8 = cupMedalFlags[screenCenterX2] >> u_as_a[18] * 3) & 1) + ((var8 & 2) >> 1) + ((var8 & 4) >> 2);
            var0 = (DeviceConfig.screenWidth >> 1) - (var10 * 14 + (var10 - 1) * 5 >> 1);

            for (int var11 = 0; var11 < var10; var11++) {
                if ((var8 & 4) != 0) {
                    sprite = menuSprites[13];
                    int var12 = var0 + var11 * 14 + var11 * 5;
                    int var13 = SelectScreensLayout.MEDAL_ROW_Y;
                    int var14 = var12;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite.um_a_169(graphics2, 2, var14, var13, 0, 0, 0);
                    var8 &= -5;
                } else if ((var8 & 2) != 0) {
                    sprite = menuSprites[13];
                    int var16 = var0 + var11 * 14 + var11 * 5;
                    int var17 = SelectScreensLayout.MEDAL_ROW_Y;
                    int var18 = var16;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_169(graphics3, 1, var18, var17, 0, 0, 0);
                    var8 &= -3;
                } else if ((var8 & 1) != 0) {
                    sprite = menuSprites[13];
                    int var20 = var0 + var11 * 14 + var11 * 5;
                    int var21 = SelectScreensLayout.MEDAL_ROW_Y;
                    int var22 = var20;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.um_a_169(graphics4, 0, var22, var21, 0, 0, 0);
                    var8 &= -2;
                }
            }

            if (var10 == 0) {
                menuSprites[9].um_a_73(1);
            }

            sprite = menuSprites[9];
            int var24 = screenCenterX2 + 6;
            int var25 = DeviceConfig.screenWidth >> 1;
            int var26 = SelectScreensLayout.CUP_EMBLEM_Y;
            int var27 = var25;
            var8 = var24;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, var8, var27, var26, 0, 0, 0);
            if (var10 == 0) {
                menuSprites[9].um_a_73(0);
            }

            int var28 = menuSprites[6].um_a_68(1);
            var0 = u_i_C / 2 % var28;
            sprite = menuSprites[6];
            var26 = SelectScreensLayout.SELECTOR_ARROW_Y + 20;
            var27 = SelectScreensLayout.SELECTOR_ARROW_RIGHT_X;
            var10 = var0;
            Graphics graphics5 = GameEngine.graphics;
            sprite.um_a_170(graphics5, 1, var10, var27, var26, 0, 0, 0);
            sprite = menuSprites[6];
            var27 = SelectScreensLayout.SELECTOR_ARROW_Y + 20;
            var10 = SelectScreensLayout.SELECTOR_ARROW_LEFT_X;
            var8 = var0;
            graphics = GameEngine.graphics;
            sprite.um_a_170(graphics, 0, var8, var10, var27, 0, 0, 0);
            int var30 = SelectScreensLayout.TRACK_NAME_BASE_Y;
            GameEngine.fillRectTranslucent(
                GameEngine.graphics, 0, SelectScreensLayout.NAME_BAND_Y + 5, DeviceConfig.screenWidth, SelectScreensLayout.NAME_BAND_HEIGHT
            );
            sprite = u_aod_c[0];
            Graphics graphics6 = GameEngine.graphics;
            String text = GameEngine.um_b_227(u_ai_T[u_i_bM]);
            var25 = screenCenterX + -4;
            int var33 = var30 - SelectScreensLayout.TRACK_NAME_OFFSET + 5;
            int var34 = var25;
            String text2 = text;
            Graphics g = graphics6;
            sprite.um_a_172(g, text2, var34, var33, 17, true);
            int screenWidth2 = DeviceConfig.screenWidth;
            int var38 = SelectScreensLayout.CUP_TRACK1_Y;
            GameEngine.um_b_255(GameEngine.graphics, 0, var38, screenWidth2, 95);
            sprite = menuSprites[9];
            var24 = u_aai_g[screenCenterX2][0];
            var25 = SelectScreensLayout.CUP_TRACK1_X - u_i_bL;
            var27 = SelectScreensLayout.CUP_TRACK1_Y;
            var10 = var25;
            var8 = var24;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, var8, var10, var27, 0, 0, 0);
            sprite = menuSprites[9];
            var24 = u_aai_g[screenCenterX2][1];
            var25 = SelectScreensLayout.CUP_TRACK2_X + u_i_bL;
            var27 = SelectScreensLayout.CUP_TRACK2_Y;
            var10 = var25;
            var8 = var24;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, var8, var10, var27, 0, 0, 0);
            sprite = menuSprites[9];
            var24 = u_aai_g[screenCenterX2][2];
            var10 = SelectScreensLayout.CUP_TRACK3_Y + u_i_bL;
            var8 = SelectScreensLayout.CUP_TRACK3_X;
            screenCenterX2 = var24;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, screenCenterX2, var8, var10, 0, 0, 0);
            int screenHeight2 = DeviceConfig.screenHeight;
            int screenWidth3 = DeviceConfig.screenWidth;
            GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth3, screenHeight2);
            if (!um_d_289(u_as_c[0], u_as_c[18])) {
                sprite = menuSprites[59];
                var8 = SelectScreensLayout.LOCKED_ICON_Y;
                screenCenterX2 = screenCenterX;
                graphics = GameEngine.graphics;
                sprite.um_a_169(graphics, 0, screenCenterX2, var8, 0, 0, 0);
                drawTableItemDescription(0, u_as_c[0]);
            }

            short var41 = u_as_a[18];
            int var42 = u_i_bM;
            if ((newCupFlags & 1 << var42 + var41 * u_ai_T.length) != 0 && um_a_66()) {
                Image image = u_aimage_b[3];
                GameEngine.um_a_174(GameEngine.graphics, image, 148, 55, 20);
            }
        }
    }

    private static void stateOptions(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 1;
            if (um_k_349(3)) {
                var1 = 2;
            }

            um_l_355(var1);
            um_m_360(u_as_a[30]);
            setScreenTitle(33);
            um_c_268(1, 2);
            u_z_W = true;
        }

        if (var0 == 3) {
            saveGameData();
        }

        if (var0 == 1 && um_a_107(1, 7, 7, false, u_i_bo == 0, false)) {
            switch (u_i_bo) {
                case 0:
                    boolean var2;
                    if (!(u_z_q = var2 = !u_z_q)) {
                        showOnDisplay();
                    } else {
                        boolean var3 = false;
                        byte var4 = 5;
                        var2 = false;
                        um_a_111(0, var4, var3, 0);
                    }
                    break;
                case 1:
                    um_a_111(0, 19, false, 0);
                    um_g_318(10);
            }
        }

        if (var0 == 2 && u_z_W) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var7 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, screenCenterX2, var7, 0, 0, 0);
            int[] ints = new int[4];
            menuSprites[2].um_a_114(0, 0, ints, 0);
            var0 = DeviceConfig.screenWidth >> 1;
            screenCenterX2 = OptionsLayout.PANEL_Y;
            GameEngine.um_d_285(-1726934767);
            GameEngine.fillRectTranslucent(GameEngine.graphics, var0 + ints[0], screenCenterX2 + ints[1], ints[2], ints[3]);
            sprite = menuSprites[2];
            Graphics graphics2 = GameEngine.graphics;
            sprite.um_a_169(graphics2, 0, var0, screenCenterX2, 0, 0, 0);
            var7 = u_ai_X.length;
            int var11 = ints[3] / var7;
            int var12 = ints[2];
            int var13 = var0;
            var0 += ints[0];
            screenCenterX2 += ints[1];
            int var14 = 0;

            while (var14 < var7) {
                u_aod_c[0].um_a_73(1);
                if (var14 == u_i_bo) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, screenCenterX2 + var14 * var11 + (var11 >> 1) + 1, var12 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var12 / 2, screenCenterX2 + var14 * var11 + (var11 >> 1) + 1, var12 / 2, 6, -16777216, 16711680, 4);
                    u_aod_c[0].um_a_73(2);
                }

                sprite = u_aod_c[0];
                Graphics graphics3 = GameEngine.graphics;
                String text = GameEngine.um_b_227(u_ai_X[var14]);
                int var17 = var13 - OptionsLayout.LABEL_OFFSET_X;
                int var18 = screenCenterX2 + var14 * var11 + (var11 >> 1);
                int var19 = var17;
                String text2 = text;
                Graphics g = graphics3;
                sprite.um_a_172(g, text2, var19, var18, 6, true);
                if (var14 == 1 && !um_k_349(3)) {
                    GameEngine.um_d_285(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var0, screenCenterX2 + var14 * var11, var12, var11);
                }

                switch (var14) {
                    case 0:
                        sprite = u_aod_c[0];
                        graphics3 = GameEngine.graphics;
                        text = GameEngine.um_b_227(u_z_q ? 19 : 20);
                        var17 = var13 + OptionsLayout.VALUE_OFFSET_X;
                        var18 = screenCenterX2 + var14 * var11 + (var11 >> 1);
                        var19 = var17;
                        text2 = text;
                        g = graphics3;
                        sprite.um_a_172(g, text2, var19, var18, 10, true);
                    default:
                        var14++;
                }
            }
        }
    }

    private static void stateHelp(int var0) {
        if (var0 == 0) {
            um_l_355(21);
            um_m_360(0);
            setScreenTitle(34);
            um_c_268(-1, 2);
            u_i_bQ = 40;
            u_z_W = true;
        }

        if (var0 == 1) {
            u_i_bG++;
            handleMenuInputWithFlag(1, 5, 5, true);
        }

        int var1;
        if (var0 == 2 && ((var1 = ((u_z_W | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            GameEngine.um_d_285(-1442840576);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 24, screenWidth, 0 + screenBottom - 48);
            sprite = menuSprites[7];
            int var4 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, screenCenterX2, var4, 0, 0, 0);
            String text = GameEngine.um_b_227(var1 = ((104 + (u_i_bo << 1))));
            short[] shorts = u_aod_c[1].um_a_154(text, 155);
            sprite = u_aod_c[1];
            int var8 = HelpLayout.TEXT_CENTER_X;
            short[] shorts2 = shorts;
            String text2 = text;
            graphics = GameEngine.graphics;
            sprite.um_a_173(graphics, text2, shorts2, var8, 26, 0, -1, 17, -1);
            String text3 = GameEngine.um_b_227(var1 = ((103 + (u_i_bo << 1))));
            short[] shorts3;
            if ((shorts3 = u_aod_c[1].um_a_154(text3, 155))[0] <= HelpLayout.MAX_LINES_WITHOUT_SCROLL) {
                u_i_bQ = 40;
                u_z_W = false;
            } else {
                var4 = (shorts3[0] - HelpLayout.MAX_LINES_WITHOUT_SCROLL) * (u_aod_c[1].um_d_280() + u_aod_c[1].um_c_259());
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(HelpLayout.SCROLLBAR_X_BASE + 77, 40, 3, HelpLayout.SCROLLBAR_HEIGHT);
                GameEngine.graphics.setColor(16711680);
                GameEngine.graphics.fillRect(HelpLayout.SCROLLBAR_X_BASE + 77, 40, 2, HelpLayout.SCROLLBAR_HEIGHT - 1);
                var8 = 40 - var4;
                if (!GameEngine.isKeyHeld(1) && !GameEngine.isKeyHeld(8)) {
                    if ((GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14)) && u_i_bQ > var8) {
                        u_i_bQ--;
                    }
                } else if (u_i_bQ < 40) {
                    u_i_bQ++;
                }

                int var13 = HelpLayout.SCROLLBAR_X_BASE - 4 + 77;
                var4 = (40 - u_i_bQ) * (ScreenLayout.HELP_SCROLL_RANGE - -3) / var4;
                if (u_i_bQ >= 40) {
                    var4 = 0;
                } else if (u_i_bQ <= var8) {
                    var4 = ScreenLayout.HELP_SCROLL_RANGE + 5;
                }

                sprite = menuSprites[5];
                int var14 = var4 + 37;
                int var15 = var13;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_169(graphics2, 0, var13, var14, 2, 0, 0);
                sprite = menuSprites[5];
                var13 = var4 + 37 + 16;
                Graphics graphics3 = GameEngine.graphics;
                sprite.um_a_169(graphics3, 0, var15, var13, 0, 0, 0);
            }

            um_e_306(0, 37, DeviceConfig.screenWidth, HelpLayout.TEXT_AREA_HEIGHT);
            sprite = u_aod_c[1];
            int var18 = u_i_bQ;
            int var19 = HelpLayout.TEXT_CENTER_X;
            short[] shorts4 = shorts3;
            String text4 = text3;
            Graphics graphics4 = GameEngine.graphics;
            sprite.um_a_173(graphics4, text4, shorts4, var19, var18, 0, -1, 17, -1);
            int var23 = -1;
            switch (var1) {
                case 113:
                    var23 = 2;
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
                    var23 = 3;
                    break;
                case 117:
                    var23 = 6;
                    break;
                case 119:
                    var23 = 7;
                    break;
                case 121:
                    var23 = 1;
                    break;
                case 123:
                    var23 = 0;
                    break;
                case 125:
                    var23 = 4;
                    break;
                case 127:
                    var23 = 5;
            }

            um_e_306(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            if (var23 >= 0) {
                sprite = menuSprites[25];
                int var24 = HelpLayout.ICON_Y;
                byte var25 = (byte)var23;
                graphics = GameEngine.graphics;
                sprite.um_a_169(graphics, var25, 75, var24, 0, 0, 0);
            }

            u_aod_c[1].um_a_73(3);
            k_stringBuffer_a.delete(0, k_stringBuffer_a.length());
            k_stringBuffer_a.append("< ");
            k_stringBuffer_a.append(u_i_bo + 1);
            k_stringBuffer_a.append("/");
            k_stringBuffer_a.append(21);
            k_stringBuffer_a.append(" >");
            sprite = u_aod_c[1];
            Graphics graphics5 = GameEngine.graphics;
            String text5 = k_stringBuffer_a.toString();
            var8 = HelpLayout.PAGE_COUNTER_Y;
            var23 = HelpLayout.PAGE_COUNTER_X;
            String text6 = text5;
            graphics = graphics5;
            sprite.um_a_172(graphics, text6, var23, var8, 17, true);
        }
    }

    private static void stateAbout(int var0) {
        if (var0 == 0) {
            um_l_355(1);
            um_m_360(0);
            setScreenTitle(82);
            um_c_268(-1, 2);
            u_z_W = true;
            u_i_bQ = 40 + AboutLayout.TEXT_AREA_HEIGHT;
            u_i_bR = 215;
            if ((u_str_h = GloftSORA.instance.getAppProperty("MIDlet-Version")) == null || u_str_h.length() == 0) {
                u_str_h = "0.0.0";
            }
        }

        if (var0 == 1 && !handleMenuInput(1, 5, 5)) {
            u_i_bQ -= 2;
            if (GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14)) {
                u_i_bQ -= 2;
            }
        }

        int var1;
        if (var0 == 2 && ((var1 = ((u_z_W | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
            drawTitleBar();
            GameEngine.um_d_285(-1442840576);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 24, screenWidth, 0 + screenBottom - 48);
            sprite = menuSprites[7];
            int var4 = screenBottom - 24;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, screenCenterX2, var4, 0, 0, 0);
            var1 = u_i_bQ;
            int var6 = u_i_bR;
            screenCenterX2 = 0;
            um_e_306(0, 40, DeviceConfig.screenWidth, AboutLayout.TEXT_AREA_HEIGHT);

            while (var1 <= 40 + AboutLayout.TEXT_AREA_HEIGHT && var6 <= 261) {
                String text;
                int var8;
                if (var6 == 216) {
                    var8 = 0;
                    k_stringBuffer_a.delete(0, k_stringBuffer_a.length());
                    k_stringBuffer_a.append(GameEngine.um_b_227(var6));
                    k_stringBuffer_a.append(' ');
                    k_stringBuffer_a.append(u_str_h);
                    text = k_stringBuffer_a.toString();
                    sprite = u_aod_c[1];
                    String text2 = text;
                    sprite.um_a_163(text2, null);
                } else {
                    var8 = 3;
                    String text3;
                    int var11;
                    if ((var11 = (text3 = GameEngine.um_b_227(var6)).indexOf(94)) != -1) {
                        k_stringBuffer_a.delete(0, k_stringBuffer_a.length());
                        int var12 = 0;
                        int var13 = var11;

                        while (var11 != -1) {
                            if (var12 != -1 && var13 != -1) {
                                k_stringBuffer_a.append(text3.substring(var12, var13));
                                k_stringBuffer_a.append('\n');
                            }

                            var12 = var11 + 1;
                            if ((var13 = var11 = text3.indexOf(94, var11 + 1)) == -1 && var12 < text3.length()) {
                                k_stringBuffer_a.append(text3.substring(var12));
                            }
                        }

                        text3 = k_stringBuffer_a.toString();
                    }

                    text = text3;
                    if (text3 == null) {
                        var6++;
                        continue;
                    }

                    sprite = u_aod_c[1];
                    String text4 = text;
                    sprite.um_a_163(text4, null);
                }

                u_aod_c[1].um_a_73(var8);
                short[] shorts = u_aod_c[1].um_a_154(text, 168);
                sprite = u_aod_c[1];
                int var16 = DeviceConfig.screenWidth >> 1;
                int var17 = var1;
                int var18 = var16;
                short[] shorts2 = shorts;
                String text5 = text;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_173(graphics2, text5, shorts2, var18, var17, 0, -1, 17, -1);
                sprite = u_aod_c[1];
                String text6 = text;
                sprite.um_a_163(text6, null);
                if (AnimatedSprite.textWidth > 168) {
                    u_aod_c[1].um_a_151(text, 168);
                }

                var8 = shorts[0];
                if (var6 == 216) {
                    var8 += 2;
                }

                var1 += var8 * (u_aod_c[1].um_c_259() + u_aod_c[1].um_b_223());
                if (var6 == u_i_bR) {
                    screenCenterX2 = var8 * (u_aod_c[1].um_c_259() + u_aod_c[1].um_b_223());
                }

                var6++;
            }

            um_e_306(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            if (u_i_bQ + screenCenterX2 < 40) {
                u_i_bQ += screenCenterX2;
                if (++u_i_bR > 261) {
                    u_i_bQ = 40 + AboutLayout.TEXT_AREA_HEIGHT;
                    u_i_bR = 215;
                }
            }
        }
    }

    private static void stateInGameOptions(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 2;
            um_g_321(2, -1);
            um_a_130(2, u_ai_ac);
            um_l_355(2);
            um_m_360(0);
            um_c_268(1, 2);
            u_z_W = true;
        }

        if (var0 == 1) {
            boolean var2;
            int var3 = (var2 = u_i_bo == 0) ? 2 : 0;
            if (um_a_107(1, 7, var3, false, var2, false)) {
                u_z_W = true;
                switch (u_i_bo) {
                    case 0:
                        boolean var4;
                        if (!(u_z_q = var4 = !u_z_q)) {
                            showOnDisplay();
                        } else {
                            um_a_111(0, 19, false, 0);
                        }
                        break;
                    case 1:
                        um_a_111(0, 19, false, 0);
                        boolean var5;
                        k_z_K = var5 = !k_z_K;
                        saveGameData();
                        if (k_z_K) {
                            GameEngine.um_c_265(100);
                        }
                }
            }
        }

        int var6;
        if (var0 == 2 && ((var6 = ((u_z_W | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            switch (u_i_bT) {
                case 41:
                    drawRaceStart();
                    break;
                case 42:
                case 43:
                    um_q_373();
            }

            var6 = DeviceConfig.screenWidth >> 1;
            int var7 = DeviceConfig.screenHeight >> 1;
            drawPopupFrame(var6, var7);
            drawPopupHeadline(var6, var7);
            int[] ints = new int[4];
            menuSprites[3].um_a_114(u_i_cE, 0, ints, 0);
            int length = u_ai_ak.length;
            int var10 = ints[3] / length;
            int var11 = ints[2];
            var6 = var6;
            var7 += ints[1];
            menuSprites[3].um_a_114(u_i_cE, 1, ints, 0);

            for (int var12 = 0; var12 < length; var12++) {
                u_aod_c[0].um_a_73(1);
                if (var12 == u_i_bo) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var7 + var12 * var10 + (var10 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var11 / 2, var7 + var12 * var10 + (var10 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 4);
                    u_aod_c[0].um_a_73(2);
                }

                AnimatedSprite sprite = u_aod_c[0];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_227(u_ai_ak[var12]);
                int var16 = var6 - InGameOptionsLayout.LABEL_OFFSET_X;
                int var17 = var7 + var12 * var10 + (var10 >> 1);
                int var18 = var16;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_172(g, text2, var18, var17, 6, true);
                switch (var12) {
                    case 0:
                        sprite = u_aod_c[0];
                        graphics = GameEngine.graphics;
                        text = GameEngine.um_b_227(u_z_q ? 57 : 58);
                        var16 = var6 + InGameOptionsLayout.VALUE_OFFSET_X;
                        var17 = var7 + var12 * var10 + (var10 >> 1);
                        var18 = var16;
                        text2 = text;
                        g = graphics;
                        sprite.um_a_172(g, text2, var18, var17, 10, true);
                        break;
                    case 1:
                        sprite = u_aod_c[0];
                        graphics = GameEngine.graphics;
                        text = GameEngine.um_b_227(k_z_K ? 57 : 58);
                        var16 = var6 + InGameOptionsLayout.VALUE_OFFSET_X;
                        var17 = var7 + var12 * var10 + (var10 >> 1);
                        var18 = var16;
                        text2 = text;
                        g = graphics;
                        sprite.um_a_172(g, text2, var18, var17, 10, true);
                }
            }

            u_z_W = false;
        }
    }

    private static void um_y_399(int var0) throws Exception {
        if (var0 == 0) {
            newlyUnlockedTracks = null;
            newlyUnlockedDrivers = null;
            short var1 = u_as_a[16];
            int var2 = u_as_a[18];
            short var3 = var1;
            newCupFlags = newCupFlags & ~(1 << var3 + var2 * u_ai_T.length);
            unlockedTrackMessageIndex = 0;
            unlockedDriverMessageIndex = 0;
            u_str_i = GameEngine.um_b_227(u_i_bK < 3 ? 76 : 75);
            if (u_i_bK < 3) {
                u_str_j = GameEngine.um_b_227(205 + u_i_bK);
                var1 = u_as_a[16];
                short var4 = u_as_a[18];
                int var5 = u_i_bK;
                var2 = var4;
                var3 = var1;
                cupMedalFlags[var3] = cupMedalFlags[var3] | 1 << var2 * 3 + var5;
                saveGameData();
                u_i_bV = menuSprites[29].um_a_68(4);
            } else {
                u_str_j = GameEngine.um_b_227(204);
            }

            if (u_z_A) {
                var1 = u_as_a[16];
                var2 = u_as_a[18];
                var3 = var1;
                if (!isCupCompleted(var1, var2)) {
                    if (var2 == 0) {
                        if (!isCupCompleted(var3, 1)) {
                            switch (var3) {
                                case 0:
                                    um_L_36(3);
                                    um_L_36(4);
                                    newlyUnlockedTracks = new int[]{3, 4};
                                    um_m_362(1, 0);
                                    um_l_357(1, 0);
                                    um_m_362(1, 1);
                                    um_l_357(1, 1);
                                    break;
                                case 1:
                                    um_L_36(5);
                                    newlyUnlockedTracks = new int[]{5};
                                    um_m_362(2, 0);
                                    um_l_357(2, 0);
                                    um_m_362(2, 1);
                                    um_l_357(2, 1);
                                    break;
                                case 2:
                                    um_m_362(3, 0);
                                    um_l_357(3, 0);
                                    um_m_362(3, 1);
                                    um_l_357(3, 1);
                                case 3:
                            }
                        }

                        if (um_h_327(0)) {
                            um_K_33(3);
                            newlyUnlockedDrivers = new int[]{3};
                        }
                    } else if (var2 == 1) {
                        if (!isCupCompleted(var3, 0)) {
                            switch (var3) {
                                case 0:
                                    um_L_36(3);
                                    um_L_36(4);
                                    newlyUnlockedTracks = new int[]{3, 4};
                                    um_m_362(1, 0);
                                    um_l_357(1, 0);
                                    um_m_362(1, 1);
                                    um_l_357(1, 1);
                                    break;
                                case 1:
                                    um_L_36(5);
                                    newlyUnlockedTracks = new int[]{5};
                                    um_m_362(2, 0);
                                    um_l_357(2, 0);
                                    um_m_362(2, 1);
                                    um_l_357(2, 1);
                                    break;
                                case 2:
                                    um_m_362(3, 0);
                                    um_l_357(3, 0);
                                    um_m_362(3, 1);
                                    um_l_357(3, 1);
                                case 3:
                            }
                        }

                        if (um_h_327(1)) {
                            byte var6 = 2;

                            for (int var7 = 0; var7 < u_ai_T.length; var7++) {
                                um_m_362(var7, 2);
                            }

                            var6 = 2;

                            for (int var8 = 0; var8 < u_ai_T.length; var8++) {
                                um_l_357(var8, 2);
                            }

                            um_M_39(2);
                            um_K_33(4);
                            newlyUnlockedDrivers = new int[]{4};
                        }
                    } else if (var2 == 2 && um_h_327(2)) {
                        um_K_33(5);
                        newlyUnlockedDrivers = new int[]{5};
                        u_z_E = true;
                    }

                    int var9 = var2;
                    short var10 = var3;
                    completedCupFlags = completedCupFlags | 1 << var9 * u_ai_T.length + var10;
                    saveGameData();
                }
            }

            u_z_D = true;
            int var11 = u_i_bK < 3 ? 6 : 7;
            boolean var12 = false;
            var2 = var11;
            boolean var13 = false;
            um_a_111(0, var2, var12, 0);
            setScreenTitle(199);
            um_t_382();
            u_z_W = true;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            u_z_W = true;
            um_g_319(frameDeltaFixed);
            boolean var15 = false;
            if (justReleasedKey == 5 || justReleasedKey == 11) {
                label128: {
                    if (u_z_D) {
                        u_z_D = false;
                        if (newlyUnlockedDrivers != null || newlyUnlockedTracks != null) {
                            break label128;
                        }
                    } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length
                        ? ++unlockedTrackMessageIndex < newlyUnlockedTracks.length || newlyUnlockedDrivers != null
                        : newlyUnlockedDrivers != null
                            && unlockedDriverMessageIndex < newlyUnlockedDrivers.length
                            && ++unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                        break label128;
                    }

                    var15 = true;
                }

                if (var15) {
                    if (u_z_E) {
                        u_z_E = false;
                        u_z_z = false;
                        pushOrRewindToState(37);
                    } else {
                        u_z_z = false;
                        pushOrRewindToState(u_i_bq);
                    }
                }
            }
        }

        if (var0 == 2) {
            if (u_z_W | GameEngine.hasJustResumed) {
                AnimatedSprite sprite = menuSprites[4];
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_169(graphics, 0, 0, 0, 0, 0, 0);
                sprite = menuSprites[4];
                graphics = GameEngine.graphics;
                sprite.um_a_169(graphics, 1, 0, 0, 0, 0, 0);
                drawTitleBar();
                int var18 = DeviceConfig.screenHeight >> 1;
                if (u_z_D) {
                    if (u_i_bK < 3) {
                        menuSprites[29].um_a_73(u_i_bK);
                        sprite = menuSprites[29];
                        int var19 = u_i_C % u_i_bV;
                        int var20 = DeviceConfig.screenHeight >> 1;
                        int screenCenterX2 = screenCenterX;
                        int var22 = var19;
                        Graphics graphics2 = GameEngine.graphics;
                        sprite.um_a_170(graphics2, 4, var22, screenCenterX2, var20, 0, 0, 0);
                    }

                    u_aod_c[1].um_a_73(1);
                    short[] shorts = u_aod_c[1].um_a_154(u_str_j, 168);
                    sprite = u_aod_c[1];
                    int var25 = DeviceConfig.screenWidth >> 1;
                    int var26 = var18 + ScreenLayout.RESULT_TEXT_OFFSET_Y;
                    int var27 = var25;
                    short[] shorts2 = shorts;
                    String text = u_str_j;
                    graphics = GameEngine.graphics;
                    sprite.um_a_173(graphics, text, shorts2, var27, var26, 0, -1, 17, -1);
                } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length) {
                    sprite = menuSprites[9];
                    int var30 = newlyUnlockedTracks[unlockedTrackMessageIndex];
                    int var31 = ScreenLayout.UNLOCK_ICON_Y;
                    int var32 = ScreenLayout.UNLOCK_TRACK_ICON_X;
                    int var33 = var30;
                    graphics = GameEngine.graphics;
                    sprite.um_a_169(graphics, var33, var32, var31, 0, 0, 0);
                    u_str_j = GameEngine.um_b_227(43)
                        + " "
                        + GameEngine.um_b_227(trackNameTextIds[newlyUnlockedTracks[unlockedTrackMessageIndex]][0])
                        + GameEngine.um_b_227(44);
                    u_aod_c[1].um_a_73(1);
                    short[] shorts3 = u_aod_c[1].um_a_154(u_str_j, 168);
                    sprite = u_aod_c[1];
                    int var35 = DeviceConfig.screenWidth >> 1;
                    int var36 = var18 + ScreenLayout.UNLOCK_TEXT_OFFSET_Y;
                    var31 = var35;
                    short[] shorts4 = shorts3;
                    String text2 = u_str_j;
                    graphics = GameEngine.graphics;
                    sprite.um_a_173(graphics, text2, shorts4, var31, var36, 0, -1, 17, -1);
                } else if (newlyUnlockedDrivers != null && unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                    sprite = menuSprites[60];
                    int var39 = newlyUnlockedDrivers[unlockedDriverMessageIndex] + 6;
                    int var40 = ScreenLayout.UNLOCK_ICON_Y;
                    int var41 = ScreenLayout.UNLOCK_DRIVER_ICON_X;
                    int var42 = var39;
                    graphics = GameEngine.graphics;
                    sprite.um_a_169(graphics, var42, var41, var40, 0, 0, 0);
                    u_str_j = GameEngine.um_b_227(42) + " " + GameEngine.um_b_227(getDriverNameTextId(newlyUnlockedDrivers[unlockedDriverMessageIndex]));
                    u_aod_c[1].um_a_73(1);
                    short[] shorts5 = u_aod_c[1].um_a_154(u_str_j, 168);
                    sprite = u_aod_c[1];
                    int var44 = DeviceConfig.screenWidth >> 1;
                    int var45 = var18 + ScreenLayout.UNLOCK_TEXT_OFFSET_Y;
                    var40 = var44;
                    short[] shorts6 = shorts5;
                    String text3 = u_str_j;
                    graphics = GameEngine.graphics;
                    sprite.um_a_173(graphics, text3, shorts6, var40, var45, 0, -1, 17, -1);
                }

                u_aod_c[0].um_a_73(3);
                sprite = u_aod_c[0];
                String text4 = u_str_i;
                sprite.um_a_163(text4, null);
                int var49 = DeviceConfig.screenWidth - AnimatedSprite.textWidth - 4 >> 1;
                sprite = u_aod_c[0];
                int var50 = var18 - 75;
                String text5 = u_str_i;
                graphics = GameEngine.graphics;
                sprite.um_a_172(graphics, text5, var49, var50, 20, true);
            }

            if (um_a_66()) {
                u_aod_c[1].um_a_73(0);
                AnimatedSprite sprite2 = u_aod_c[1];
                Graphics graphics3 = GameEngine.graphics;
                String text6 = GameEngine.um_b_227(22);
                int var55 = DeviceConfig.screenWidth >> 1;
                int var56 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var57 = var55;
                String text7 = text6;
                Graphics g = graphics3;
                sprite2.um_a_172(g, text7, var57, var56, 17, true);
            }
        }
    }

    private static void stateRaceGridIntro(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_376();
            }

            um_X_61();
            um_c_268(3, -1);
            u_z_d = true;
            um_t_382();
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int var2;
            um_g_319(var2 = milliToFixed(GameEngine.frameDeltaMs));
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

                maybeCameraPreset = u_i_fj;
                previousCameraYaw = cameraYaw;
                um_c_273(-RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(50), var2), 0, false);
                cameraPitch = um_b_234(cameraPitch, segmentSlope[cameraSegment], var2 * 6);
                if (cameraSegment < var4 || cameraSegment == var4 && cameraProgress <= var5) {
                    cameraProgress = var5;
                    cameraSegment = var4;
                    u_i_bY = 0;
                    u_i_bX = 1;
                }
            }

            if (var3 || justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11) {
                um_g_318(41);
            }
        }

        if (var0 == 2) {
            um_b_258(false);
            if (um_a_66()) {
                u_aod_c[1].um_a_73(0);
                AnimatedSprite sprite = u_aod_c[1];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_227(50);
                int var9 = DeviceConfig.screenWidth >> 1;
                int var10 = DeviceConfig.screenHeight - ScreenLayout.PRESS_KEY_BOTTOM_OFFSET;
                int var11 = var9;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_172(g, text2, var11, var10, 17, true);
            }

            if (u_i_bX == 1) {
                int[] ints = new int[4];

                for (int var15 = 1; var15 >= 0; var15--) {
                    var0 = racers[u_i_bZ - var15].screenX;
                    int var16 = racers[u_i_bZ - var15].screenY - GameEngine.fixedToInt(racers[u_i_bZ - var15].spriteScale * 50);
                    int var17 = 0;
                    AnimatedSprite sprite2 = u_aod_c[1];
                    String text3 = racers[u_i_bZ - var15].driverName;
                    sprite2.um_a_163(text3, null);
                    int textWidth = AnimatedSprite.textWidth;
                    menuSprites[61].um_a_114(10, 2, ints, 0);
                    if (ints[2] < textWidth) {
                        var17 = textWidth - ints[2];
                    }

                    menuSprites[61].um_a_114(10, 0, ints, 0);
                    int var21 = 0;
                    if (var0 + ints[0] + var17 + ints[2] > DeviceConfig.screenWidth) {
                        var21 = var0 + ints[0] + var17 + ints[2] - DeviceConfig.screenWidth;
                    }

                    GameEngine.um_d_285(-1150917018);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var0 - var21 + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    menuSprites[61].um_a_114(10, 1, ints, 0);
                    GameEngine.graphics.setColor(0);
                    GameEngine.graphics.fillRect(var0 - var21 + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    sprite2 = menuSprites[61];
                    int var22 = var16;
                    int var23 = var0;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_169(graphics2, 10, var23, var22, 0, 0, 0);
                    menuSprites[61].um_a_114(10, 2, ints, 0);
                    u_aod_c[1].um_a_73(0);
                    if ((var0 = var0 - var21 + ints[0] + (var17 + ints[2] >> 1)) - textWidth / 2 < 0) {
                        var0 -= var0 - textWidth / 2;
                    }

                    sprite2 = u_aod_c[1];
                    int var25 = var16 + ints[1];
                    textWidth = var0;
                    String text4 = racers[u_i_bZ - var15].driverName;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite2.um_a_172(graphics3, text4, textWidth, var25, 17, true);
                }
            }
        }
    }

    private static void um_A_3(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_376();
            }

            um_O_45(0);
            um_c_268(3, -1);
            u_z_d = true;
            um_t_382();
        }

        if (var0 == 3) {
            u_z_r = false;
        }

        if (var0 == 1) {
            int var1;
            boolean var2;
            var1 = GameEngine.getJustReleasedKey();
            int var3;
            um_g_319(var3 = milliToFixed(GameEngine.frameDeltaMs));
            var3 = var3;
            label51:
            if (k_aas_e != null) {
                int var4 = k_aas_e[k_i_cb].length / 4 - 1;
                if (k_i_cc < var4) {
                    var4 = um_M_38(k_i_cc + 1) - um_M_38(k_i_cc) << 10;
                    int var5 = um_O_44(k_i_cc + 1) - um_O_44(k_i_cc);
                    int var6 = um_N_41(k_i_cc + 1) - um_N_41(k_i_cc);
                    int var7 = um_P_47(k_i_cc + 1) - um_P_47(k_i_cc);
                    int var8 = cameraProgress + (cameraSegment - um_M_38(k_i_cc) << 10);
                    var7 = um_P_47(k_i_cc) + var7 * var8 / var4;
                    maybeCameraPreset = u_i_fj;
                    previousCameraYaw = cameraYaw;
                    um_c_273(RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(var7), var3), 0, false);
                    cameraPitch = um_b_234(cameraPitch, segmentSlope[cameraSegment], var3 * 6);
                    var8 = cameraProgress + (cameraSegment - um_M_38(k_i_cc) << 10);
                    cameraYawExtra = um_O_44(k_i_cc) + var5 * var8 / var4;
                    appliedCameraHeight = cameraHeight = um_N_41(k_i_cc) + var6 * var8 / var4;
                    if (cameraSegment >= um_M_38(k_i_cc + 1)) {
                        k_i_cc++;
                    }
                } else {
                    if (++k_i_cb >= k_aas_e.length) {
                        var2 = true;
                        break label51;
                    }

                    um_O_45(k_i_cb);
                }

                var2 = false;
            } else {
                var2 = true;
            }

            if (var2 || var1 == 18 || var1 == 5 || var1 == 11) {
                byte var9 = 0;
                if (raceEventType[var9] == 0) {
                    um_g_318(39);
                } else {
                    um_g_318(41);
                }
            }
        }

        if (var0 == 2) {
            um_b_258(false);
            if (um_a_66()) {
                u_aod_c[1].um_a_73(0);
                AnimatedSprite sprite = u_aod_c[1];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_227(50);
                int var13 = DeviceConfig.screenWidth >> 1;
                int var14 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var15 = var13;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_172(g, text2, var15, var14, 17, true);
            }
        }
    }

    private static void um_B_6(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_376();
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

            um_W_60();
            isFireHeldAtStart = -1;
            um_c_268(4, -1);
            u_j_b = u_j_a = System.currentTimeMillis();
            u_i_bu = 0;
            u_z_d = false;
            startBoostCharge = 0;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int raceStartPhase2 = raceStartPhase;
            um_P_48(frameDeltaFixed);
            if (u_z_R) {
                startBoostCharge = startBoostCharge + milliToFixed(GameEngine.frameDeltaMs);
                playerRacer.boostTimer = startBoostCharge << 1;
                if (startBoostCharge > k_i_cd) {
                    startBoostCharge = k_i_cd;
                    u_z_R = false;
                }
            }

            switch (raceStartPhase) {
                case 0:
                    u_z_R = false;
                    um_Q_50(1);
                    if (!um_l_356(2)) {
                        um_S_54(1);
                    }
                    break;
                case 1:
                    if (um_l_356(2)) {
                        byte var4 = 0;
                        if (raceEventType[var4] == 11) {
                            um_Q_50(2);
                        } else {
                            um_Q_50(3);
                        }
                    }
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                    if ((k_i_ce = k_i_ce - GameEngine.frameDeltaMs) > 0) {
                        break;
                    }

                    k_i_cg = k_i_cg - GameEngine.frameDeltaMs;
                    k_i_ce = 0;
                    if (!um_a_74(0) || k_i_cg < 0) {
                        um_Q_50(raceStartPhase + 1);
                    }
                    break;
                case 6:
                    if ((k_i_ce = k_i_ce - GameEngine.frameDeltaMs) <= 0) {
                        k_i_cg = k_i_cg - GameEngine.frameDeltaMs;
                        k_i_ce = 0;
                        if (!um_a_74(0) || k_i_cg < 0) {
                            um_Q_50(raceStartPhase + 1);
                        }
                    } else {
                        if (u_z_R || !GameEngine.isKeyHeld(5) && !GameEngine.isKeyHeld(11)) {
                            break;
                        }

                        if (!u_z_R) {
                            um_a_85(5000, 0, 1, 1);
                        }

                        u_z_R = true;
                    }
                    break;
                case 7:
                    u_z_R = false;
                    um_g_318(42);
            }

            if (raceStartPhase != raceStartPhase2 && raceStartPhase >= 2 && raceStartPhase <= 6) {
                if (raceStartPhase < 6) {
                    um_a_111(0, 9, false, 15);
                } else {
                    um_a_111(0, 8, false, 15);
                }
            }

            if (justReleasedKey == 5 || justReleasedKey == 11) {
                isFireHeldAtStart = 0;
            }

            if (justReleasedKey == 18 || GameEngine.hasJustResumed && !u_z_d) {
                u_z_d = true;
                u_i_bS = 0;
                um_g_318(33);
            }

            km_H_29();
        }

        if (var0 == 2) {
            drawRaceStart();
            if (selectedEventCategory == 6) {
                drawTutorialOverlay();
            }
        }
    }

    private static void um_C_9(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_376();
            }

            um_c_268(isRaceFinished ? -1 : 4, -1);
            u_z_d = false;
            if ((previousGameState == 41 || u_z_r || k_i_g > -1 && k_i_g < 8) && !isRaceFinished) {
                if (playerRacer.powerState != 32) {
                    boolean var1 = true;
                    int var2 = u_i_aA;
                    boolean var3 = false;
                    um_a_111(0, var2, var1, 0);
                } else {
                    boolean var4 = true;
                    byte var5 = 4;
                    boolean var6 = false;
                    um_a_111(0, var5, var4, 0);
                }
            }
        }

        if (var0 == 1) {
            int var7;
            boolean var8;
            label508: {
                int var9 = var7 = GameEngine.getJustReleasedKey();
                if (k_z_H) {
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
                        k_z_I = !k_z_I;
                    } else {
                        if (u_z_z && var9 == 16) {
                            u_z_A = (u_i_bK = u_i_bJ) == 0;
                            um_a_79(4, 38);
                            pushOrRewindToState(4);
                            var8 = true;
                            break label508;
                        }

                        if (k_z_I && var9 >= 7 && var9 <= 15) {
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
                                    u_z_Y = playerRacer.racePosition < 3;
                                    break;
                                case 2:
                                case 11:
                                    u_z_Y = playerRacer.racePosition == 0;
                                case 4:
                                case 5:
                                case 6:
                            }

                            isRaceFinished = true;
                            um_L_34();
                            k_z_I = false;
                            var8 = true;
                            break label508;
                        }
                    }
                }

                var8 = false;
            }

            if (var8) {
                return;
            }

            if (isRaceFinished) {
                um_c_268(-1, -1);
            }

            frameDeltaFixed = milliToFixed(GameEngine.frameDeltaMs);
            if (!isRaceFinished) {
                int var11 = 0;
                label490:
                switch (raceEventType[var11]) {
                    case 0:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            u_z_Y = playerRacer.racePosition < 3;
                        }
                        break;
                    case 1:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer2 = playerRacer;
                        int var13 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
                        if (hasNoRecordYet) {
                            u_i_ca = timeAttackTime;
                        }

                        if (var13 >= timeAttackZoneEnd) {
                            isRaceFinished = true;
                            if (u_z_Y = timeAttackTime <= timeAttackMedalTimes[2]) {
                                for (int var14 = 0; var14 < timeAttackMedalTimes.length; var14++) {
                                    if (timeAttackTime <= timeAttackMedalTimes[var14]) {
                                        playerRacer2.racePosition = var14;
                                        insertTimeAttackRecord(var14, timeAttackTime);
                                        um_o_367();
                                        break;
                                    }
                                }
                            }

                            if (hasNoRecordYet) {
                                u_z_Y = true;
                                playerRacer2.racePosition = 0;
                                insertTimeAttackRecord(0, timeAttackTime);
                                um_o_367();
                            }
                        } else {
                            timeAttackTime += var11;
                        }
                        break;
                    case 2:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            byte var15 = 0;
                            int[][] ints = eventParams[raceTrackIndex[var15]];
                            var15 = 0;
                            u_z_Y = playerRacer.ringCount >= ints[raceVariantIndex[var15]][1];
                        }
                        break;
                    case 3:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer3 = playerRacer;
                        int var18;
                        if ((var18 = playerRacer.segmentIndex + playerRacer3.lap * segmentCount) >= driftZoneEnd) {
                            isRaceFinished = true;
                            u_z_Y = false;
                            playerRacer3.racePosition = 3;

                            for (int var19 = 0; var19 < driftMedalScores.length; var19++) {
                                if (driftScore >= driftMedalScores[var19]) {
                                    playerRacer3.racePosition = var19;
                                    u_z_Y = true;
                                    break label490;
                                }
                            }
                        } else if (playerRacer3.driftDirection != 0 && playerRacer3.u_i_j != 0) {
                            driftScore += var11 / 10;
                        }
                        break;
                    case 4:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer4 = playerRacer;
                        if (hasNoRecordYet) {
                            u_i_ca = stopAndGoTime;
                        }

                        if (playerRacer4.lap > lapCount) {
                            isRaceFinished = true;
                            u_z_Y = false;
                            playerRacer4.racePosition = 3;
                            if (stopAndGoTime <= stopAndGoBestScore || hasNoRecordYet) {
                                u_z_Y = true;
                                playerRacer4.racePosition = 0;
                                u_ai_A[u_as_a[12]] = stopAndGoTime;
                                um_n_363();
                            }
                        } else {
                            stopAndGoPhaseTimer -= var11;
                            switch (stopAndGoLightFrame) {
                                case 0:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_k_351(1, stopAndGoPhaseTime1);
                                    }
                                    break;
                                case 1:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_k_351(2, stopAndGoPhaseTime2);
                                    }
                                    break;
                                case 2:
                                    if (playerRacer4.u_i_j != 0 && !isStopAndGoPenaltyActive) {
                                        isStopAndGoPenaltyActive = true;
                                        stopAndGoTime = stopAndGoTime + STOP_AND_GO_PENALTY_TIME;
                                        stopAndGoViolationCount++;
                                        playerRacer4.applyHit(16384, playerRacer4.u_i_j, null);
                                        um_k_351(2, STOP_AND_GO_PENALTY_COOLDOWN);
                                    }

                                    if (stopAndGoPhaseTimer <= 0) {
                                        if (!isStopAndGoPenaltyActive) {
                                            playerRacer.u_i_L = 2;
                                            playerRacer.itemUsesLeft = 1;
                                        }

                                        isStopAndGoPenaltyActive = false;
                                        um_k_351(0, stopAndGoPhaseTime2);
                                    }
                            }

                            stopAndGoTime += var11;
                        }
                        break;
                    case 5:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            if (hasNoRecordYet) {
                                lastButNotLeastBestScore = lastButNotLeastScore;
                            }

                            if (playerRacer.racePosition == 0) {
                                if (lastButNotLeastScore > u_ai_B[u_as_a[12]]) {
                                    u_ai_B[u_as_a[12]] = lastButNotLeastScore;
                                    um_n_363();
                                }

                                u_z_Y = true;
                            } else {
                                u_z_Y = false;
                            }
                        } else if (System.currentTimeMillis() - lastButNotLeastTickMs > 1000L && playerRacer.lap != 0) {
                            lastButNotLeastTickMs = System.currentTimeMillis();
                            lastButNotLeastScore = lastButNotLeastScore + LAST_BUT_NOT_LEAST_POINTS_BY_POSITION[playerRacer.racePosition];
                        }
                        break;
                    case 6:
                        var11 = frameDeltaFixed;
                        if (tutorialStep <= 9) {
                            if (isFireHeldAtStart > 0) {
                                if ((isFireHeldAtStart -= var11 << 8) < 0) {
                                    tutorialStep++;
                                    isFireHeldAtStart = 0;
                                    tutorialRingBase = playerRacer.ringCount = 0;
                                }
                            } else {
                                int var21;
                                if ((var21 = GameEngine.getJustPressedKey()) == 17) {
                                    um_a_79(4, 17);
                                    pushOrRewindToState(4);
                                } else {
                                    switch (tutorialStep) {
                                        case 0:
                                            if (var21 == 10 || var21 == 3) {
                                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                            }
                                            break;
                                        case 1:
                                            if (var21 == 12 || var21 == 4) {
                                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                            }
                                            break;
                                        case 2:
                                            if (playerRacer.u_i_j == 0) {
                                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                            }
                                            break;
                                        case 3:
                                            if (var21 == 6) {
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
                                                playerRacer.u_i_M = 4;
                                                playerRacer.u_i_N = 1;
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
                                }
                            }
                        }
                        break;
                    case 7:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer5 = playerRacer;
                        int var23 = playerRacer.segmentIndex + playerRacer5.lap * segmentCount;
                        if ((playerRacer5.u_i_y == 0 || playerRacer5.u_i_y == 3) && !playerRacer5.u_z_b) {
                            if (u_i_cM > u_ai_am[2]) {
                                u_i_cM = u_ai_am[2];
                                isRaceFinished = true;
                                u_z_Y = false;
                                playerRacer5.racePosition = 3;
                            } else if (var23 >= u_i_cL) {
                                isRaceFinished = true;
                                u_z_Y = true;

                                for (int var24 = 0; var24 < u_ai_am.length; var24++) {
                                    if (u_i_cM <= u_ai_am[var24]) {
                                        playerRacer5.racePosition = var24;
                                        break label490;
                                    }
                                }
                            } else {
                                u_i_cM += var11;
                            }
                        } else {
                            isRaceFinished = true;
                            u_z_Y = false;
                            playerRacer5.racePosition = 3;
                        }
                        break;
                    case 8:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer6 = playerRacer;
                        int var26 = playerRacer.segmentIndex + playerRacer6.lap * segmentCount;
                        if (u_i_cJ > u_ai_al[2] || playerRacer6.u_i_y == 2) {
                            u_i_cJ = u_ai_al[2];
                            isRaceFinished = true;
                            u_z_Y = false;
                            playerRacer6.racePosition = 3;
                        } else if (var26 >= u_i_cI + 2) {
                            isRaceFinished = true;
                            u_z_Y = false;
                            playerRacer6.racePosition = 3;
                        } else if (var26 >= u_i_cI && var26 < u_i_cI + 2 && playerRacer6.u_i_j == 0) {
                            isRaceFinished = true;
                            u_z_Y = true;

                            for (int var27 = 0; var27 < u_ai_al.length; var27++) {
                                if (u_i_cJ <= u_ai_al[var27]) {
                                    playerRacer6.racePosition = var27;
                                    break label490;
                                }
                            }
                        } else {
                            u_i_cJ += var11;
                        }
                        break;
                    case 9:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer7 = playerRacer;
                        int var29 = playerRacer.segmentIndex + playerRacer7.lap * segmentCount;
                        if ((playerRacer7.u_i_y == 0 || playerRacer7.u_i_y == 3) && !playerRacer7.u_z_b) {
                            if (maybeEventTimerEvent9 > medalTimesEvent9[2]) {
                                maybeEventTimerEvent9 = medalTimesEvent9[2];
                                isRaceFinished = true;
                                u_z_Y = false;
                                playerRacer7.racePosition = 3;
                            } else if (var29 >= eventZoneEndEvent9) {
                                isRaceFinished = true;
                                u_z_Y = true;

                                for (int var30 = 0; var30 < medalTimesEvent9.length; var30++) {
                                    if (maybeEventTimerEvent9 <= medalTimesEvent9[var30]) {
                                        playerRacer7.racePosition = var30;
                                        break label490;
                                    }
                                }
                            } else {
                                maybeEventTimerEvent9 += var11;
                            }
                        } else {
                            isRaceFinished = true;
                            u_z_Y = false;
                            playerRacer7.racePosition = 3;
                        }
                        break;
                    case 10:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer8 = playerRacer;
                        if (eventTimerEvent10 > medalTimesEvent10[2]) {
                            u_i_cJ = medalTimesEvent10[2];
                            isRaceFinished = true;
                            u_z_Y = false;
                            playerRacer8.racePosition = 3;
                        } else {
                            eventTimerEvent10 += var11;
                        }
                        break;
                    case 11:
                        RaceEntity playerRacer9 = playerRacer;
                        int var33;
                        if ((var33 = playerRacer.segmentIndex + playerRacer9.lap * segmentCount) >= eventZoneEndEvent11) {
                            isRaceFinished = true;
                            u_z_Y = playerRacer.racePosition == 0;
                        }
                }

                if (isRaceFinished) {
                    um_L_34();
                }
            }

            if (isRaceFinished) {
                if (playerRacer.previousLap != playerRacer.lap && playerRacer.previousLap == lapCount) {
                    for (int var34 = 0; var34 < racers.length; var34++) {
                        RaceEntity racer;
                        if ((racer = racers[var34]).lap <= lapCount) {
                            int var36 = GameEngine.fixedDivide(
                                RaceEntity.trackUnitsToMeters(
                                        ((lapCount - racer.lap + 1) * segmentCount - racer.segmentIndex + 1 << 10) - racer.segmentProgress
                                    )
                                    << DeviceConfig.fixedPointShift,
                                kmhToFixedMetersPerSecond(200)
                            );
                            u_ai_q[racers[var34].racerId] = u_ai_q[racers[var34].racerId] + var36;
                        }

                        u_ai_q[racers[var34].racerId] = u_ai_q[racers[var34].racerId] + racers[var34].racePosition * 50;
                    }
                }
            } else {
                for (int var37 = 0; var37 < racers.length; var37++) {
                    int var38 = racers[var37].lap;
                    if (racers[var37].lap <= lapCount) {
                        u_ai_q[racers[var37].racerId] = u_ai_q[racers[var37].racerId] + frameDeltaFixed;
                    }
                }

                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (lap > lapCount) {
                    lap = lapCount;
                }

                u_ai_bf[lap - 1] = u_ai_bf[lap - 1] + frameDeltaFixed;
            }

            if (!isRaceFinished && playerRacer.previousLap != playerRacer.lap && playerRacer.lap > 1) {
                int var40;
                if ((var40 = playerRacer.lap - 2) >= lapCount) {
                    var40 = lapCount - 1;
                }

                int var41 = u_ai_bf[var40];
                u_i_fk = RaceHudLayout.LAP_TIME_FLASH_DURATION;
                if (u_i_fm > var41) {
                    u_i_fm = var41;
                }
            }

            um_J_30(frameDeltaFixed);
            um_T_56(frameDeltaFixed);
            randomizeSpeedLines();
            if (isRaceFinished) {
                label376: {
                    playerRacer.u_i_l = 0;
                    u_z_L = false;
                    u_z_K = false;
                    byte var42 = 0;
                    switch (raceEventType[var42]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            u_i_cG = u_i_cG + frameDeltaFixed;
                        case 2:
                        case 3:
                            u_z_K = true;
                            u_oz_a.um_a_73(50);
                            if (!u_oz_a.isAnimationFinished()) {
                                break label376;
                            }
                            break;
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            if (playerRacer.u_i_j == 0 && maybeBoostCameraLag == 0) {
                                u_z_K = true;
                                if (u_z_Y) {
                                    u_oz_a.um_a_73(50);
                                    if (!u_oz_a.isAnimationFinished()) {
                                        break label376;
                                    }
                                }
                                break;
                            }
                        default:
                            break label376;
                    }

                    u_z_L = true;
                }

                int justReleasedKey = GameEngine.getJustReleasedKey();
                um_g_319(milliToFixed(GameEngine.frameDeltaMs));
                if ((justReleasedKey == 5 || justReleasedKey == 11 || u_i_cG > u_i_cF && selectedEventCategory == 0) && u_z_L) {
                    u_i_dF = 0;
                    byte var44 = 0;
                    switch (raceEventType[var44]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            um_g_318(43);
                            break;
                        case 2:
                        case 3:
                            pushOrRewindToState(36);
                            break;
                        case 6:
                            um_a_79(4, 6);
                            pushOrRewindToState(4);
                            break;
                        default:
                            um_a_79(4, 38);
                            pushOrRewindToState(4);
                    }
                }
            }

            if ((var7 == 18 || GameEngine.hasJustResumed && !u_z_d) && !isRaceFinished) {
                u_z_d = true;
                u_i_bS = 0;
                um_g_318(33);
            }
        }

        if (var0 == 2) {
            um_q_373();
        }
    }

    private static void drawScoreResult() {
        if (playerRacer.racePosition != 0) {
            GameEngine.um_d_285(Integer.MIN_VALUE);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            AnimatedSprite sprite = menuSprites[14];
            int var1 = RaceHudLayout.LOSE_PICTURE_Y;
            int var2 = RaceHudLayout.LOSE_PICTURE_X;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 13, var2, var1, 0, 0, 0);
        } else {
            int var4 = RaceResultsLayout.TABLE_X;
            int var5 = RaceResultsLayout.TABLE_Y;
            int[] ints = new int[4];
            menuSprites[3].um_a_114(3, 0, ints, 0);
            int var7 = ints[3] / 2;
            int var8 = ints[2];
            var5 = DeviceConfig.screenHeight - ints[3] - var5 >> 1;

            for (int var9 = 0; var9 < 2; var9++) {
                if (var9 % 2 == 0) {
                    GameEngine.um_d_285(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var4 + ints[0], var5 + ints[1] + var7 * 0, var8, var7);
                } else {
                    GameEngine.um_d_285(-2130706433);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var4 + ints[0], var5 + ints[1] + var7 * 1, var8, var7);
                }
            }

            AnimatedSprite sprite2 = menuSprites[3];
            Graphics graphics2 = GameEngine.graphics;
            sprite2.um_a_169(graphics2, 3, var4, var5, 0, 0, 0);
            u_aod_c[0].um_a_73(1);
            sprite2 = u_aod_c[0];
            Graphics graphics3 = GameEngine.graphics;
            String text = GameEngine.um_b_227(54);
            int var14 = DeviceConfig.screenWidth >> 1;
            int var15 = var5 + 4;
            int var16 = var14;
            String text2 = text;
            Graphics g = graphics3;
            sprite2.um_a_172(g, text2, var16, var15, 17, true);
            var7 = RaceResultsLayout.FIRST_ROW_Y;
            int var19 = RaceResultsLayout.PORTRAIT_X;

            for (int var20 = 0; var20 < 1; var20++) {
                var8 = var5 + var7;
                var15 = playerRacer.characterType;
                sprite2 = menuSprites[60];
                int var21 = var4 + 4;
                int var22 = var8 + -4;
                int var23 = var21;
                Graphics graphics4 = GameEngine.graphics;
                sprite2.um_a_169(graphics4, var15, var23, var22, 0, 0, 0);
                char var25 = GameEngine.um_b_227(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var25, false);
                u_aod_c[0].um_a_73(3);
                sprite2 = u_aod_c[0];
                graphics3 = GameEngine.graphics;
                text = k_stringBuffer_a.toString();
                var14 = var4 + var19 + 45;
                var23 = var8 + 5;
                int var26 = var14;
                String text3 = text;
                Graphics g2 = graphics3;
                sprite2.um_a_172(g2, text3, var26, var23, 20, true);
            }

            var8 = var5 + var7 + 27;
            sprite2 = u_aod_c[1];
            graphics3 = GameEngine.graphics;
            text = GameEngine.um_b_227(49);
            var14 = var4 + 4;
            int var29 = var8 + -4 + 2;
            var15 = var14;
            String text4 = text;
            Graphics g3 = graphics3;
            sprite2.um_a_172(g3, text4, var15, var29, 20, true);
            char var32 = GameEngine.um_b_227(81).toCharArray()[0];
            formatThousands(lastButNotLeastBestScore, var32, false);
            sprite2 = u_aod_c[0];
            graphics3 = GameEngine.graphics;
            text = k_stringBuffer_a.toString();
            var14 = var4 + var19 + 45;
            var8 = var8 + 5 + 4;
            var7 = var14;
            String text5 = text;
            Graphics g4 = graphics3;
            sprite2.um_a_172(g4, text5, var7, var8, 20, true);
        }

        if (um_a_66()) {
            u_aod_c[1].um_a_73(0);
            AnimatedSprite sprite3 = u_aod_c[1];
            Graphics graphics5 = GameEngine.graphics;
            String text6 = GameEngine.um_b_227(50);
            int var38 = DeviceConfig.screenWidth >> 1;
            int var39 = DeviceConfig.screenHeight - 14;
            int var40 = var38;
            String text7 = text6;
            Graphics g5 = graphics5;
            sprite3.um_a_172(g5, text7, var40, var39, 3, true);
        }
    }

    private static void drawTimeResult(int var0) {
        int var1 = RaceResultsLayout.TABLE_X;
        int var2 = RaceResultsLayout.TABLE_Y;
        int[] ints = new int[4];
        menuSprites[3].um_a_114(3, 0, ints, 0);
        int var4 = ints[3] / 2;
        int var5 = ints[2];
        var2 = DeviceConfig.screenHeight - ints[3] - var2 >> 1;

        for (int var6 = 0; var6 < 2; var6++) {
            if (var6 % 2 == 0) {
                GameEngine.um_d_285(-1726934767);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var1 + ints[0], var2 + ints[1] + var4 * 0, var5, var4);
            } else {
                GameEngine.um_d_285(-2130706433);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var1 + ints[0], var2 + ints[1] + var4 * 1, var5, var4);
            }
        }

        AnimatedSprite sprite = menuSprites[3];
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_169(graphics, 3, var1, var2, 0, 0, 0);
        u_aod_c[0].um_a_73(1);
        sprite = u_aod_c[0];
        String text = GameEngine.um_b_227(54);
        sprite.um_a_163(text, null);
        sprite = u_aod_c[0];
        Graphics graphics2 = GameEngine.graphics;
        String text2 = GameEngine.um_b_227(54);
        int var12 = DeviceConfig.screenWidth - AnimatedSprite.textWidth >> 1;
        int var13 = var2 + 4;
        int var14 = var12;
        String text3 = text2;
        Graphics g = graphics2;
        sprite.um_a_172(g, text3, var14, var13, 20, true);
        var4 = RaceResultsLayout.FIRST_ROW_Y;
        int var17 = RaceResultsLayout.PORTRAIT_X;

        for (int var18 = 0; var18 < 1; var18++) {
            var5 = var2 + var4;
            var13 = playerRacer.characterType;
            sprite = menuSprites[60];
            int var19 = var1 + 4;
            int var20 = var5 + -4;
            int var21 = var19;
            Graphics graphics3 = GameEngine.graphics;
            sprite.um_a_169(graphics3, var13, var21, var20, 0, 0, 0);
            formatTime(var0, true, true, false);
            u_aod_c[0].um_a_73(3);
            sprite = u_aod_c[0];
            graphics2 = GameEngine.graphics;
            text2 = k_stringBuffer_a.toString();
            var12 = var1 + var17 + 45;
            var21 = var5 + 5;
            int var23 = var12;
            String text4 = text2;
            Graphics g2 = graphics2;
            sprite.um_a_172(g2, text4, var23, var21, 20, true);
        }

        var5 = var2 + var4 + 27;
        sprite = u_aod_c[1];
        graphics2 = GameEngine.graphics;
        text2 = GameEngine.um_b_227(46);
        var12 = var1 + 4;
        var13 = var5 + 5 - 7;
        var14 = var12;
        String text5 = text2;
        Graphics g3 = graphics2;
        sprite.um_a_172(g3, text5, var14, var13, 20, true);
        formatTime(u_i_ca, true, true, false);
        sprite = u_aod_c[0];
        graphics2 = GameEngine.graphics;
        text2 = k_stringBuffer_a.toString();
        var12 = var1 + var17 + 45;
        var4 = var5 + 5 + 4;
        int var28 = var12;
        String text6 = text2;
        Graphics g4 = graphics2;
        sprite.um_a_172(g4, text6, var28, var4, 20, true);
        if (um_a_66()) {
            u_aod_c[1].um_a_73(0);
            sprite = u_aod_c[1];
            graphics2 = GameEngine.graphics;
            text2 = GameEngine.um_b_227(50);
            var12 = DeviceConfig.screenWidth >> 1;
            var4 = DeviceConfig.screenHeight - 14;
            int var31 = var12;
            String text7 = text2;
            Graphics g5 = graphics2;
            sprite.um_a_172(g5, text7, var31, var4, 3, true);
        }
    }

    private static void um_E_15(int var0) {
        if (var0 == 0) {
            if (u_z_z) {
                for (int var1 = 0; var1 < racers.length; var1++) {
                    u_ai_U[racers[var1].characterType] = u_ai_V[racers[var1].characterType];
                    u_ai_V[racers[var1].characterType] = u_ai_V[racers[var1].characterType] + u_ai_W[var1];
                }

                byte[][] bytes = new byte[u_ai_V.length][2];

                for (int var3 = 0; var3 < u_ai_V.length; var3++) {
                    bytes[var3][0] = (byte)u_ai_V[var3];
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

                for (int var8 = 0; var8 < u_ai_af.length; var8++) {
                    u_ai_af[var8] = bytes[var8][1];
                }

                int var9 = 0;

                for (int var10 = 0; var10 < u_ai_af.length; var10++) {
                    if (playerRacer.characterType == u_ai_af[var10]) {
                        var9 = var10;
                        break;
                    }
                }

                u_i_bK = var9;
                u_z_A = var9 == 0;
            }

            um_c_268(-1, -1);
            um_t_382();
            u_i_cb = racers.length <= 6 ? racers.length : 6;
            u_i_cc = 0;
            u_i_cd = 0;
            u_i_ce = 0;
            u_z_F = false;
        }

        if (var0 == 1) {
            um_J_30(frameDeltaFixed = milliToFixed(GameEngine.frameDeltaMs));
            playerRacer.u_i_l = 0;
            int justReleasedKey = GameEngine.getJustReleasedKey();
            um_g_319(milliToFixed(GameEngine.frameDeltaMs));
            switch (u_i_ce) {
                case 0:
                    switch (selectedEventCategory) {
                        case 0:
                            if (u_i_cd < 140) {
                                u_i_cd += 30;
                            } else if (u_i_cc < u_i_cb) {
                                u_i_cc++;
                                u_i_cd = 0;
                            } else {
                                u_z_F = true;
                            }
                            break;
                        case 1:
                        case 4:
                        case 5:
                            u_i_cc = u_i_cb;
                            u_z_F = true;
                        case 2:
                        case 3:
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && u_z_F) {
                        if (u_z_z) {
                            u_i_ce++;
                            u_i_cd = 140;
                        } else if (0 == raceCount - 1) {
                            pushOrRewindToState(36);
                        } else {
                            um_a_79(8, 40);
                            pushOrRewindToState(4);
                        }

                        u_z_F = false;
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
                    u_z_F = true;

                    for (int var12 = 0; var12 < racers.length; var12++) {
                        if (u_ai_U[racers[var12].characterType] < u_ai_V[racers[var12].characterType]) {
                            u_ai_U[racers[var12].characterType]++;
                            u_z_F = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && u_z_F) {
                        u_i_ce++;
                        u_z_F = false;

                        for (int var13 = 0; var13 < racers.length; var13++) {
                            if (u_ai_U[racers[var13].characterType] < u_ai_V[racers[var13].characterType]) {
                                u_ai_U[racers[var13].characterType] = u_ai_V[racers[var13].characterType];
                            }
                        }

                        boolean var14 = false;

                        for (int var15 = 0; var15 < u_ai_af.length; var15++) {
                            RaceEntity racer = um_d_284(u_ai_af[var15]);
                            if (u_ai_ah[racer.racePosition] > u_ai_ag[var15]) {
                                u_ai_ah[racer.racePosition] = u_ai_ah[racer.racePosition] - 10;
                                if (u_ai_ah[racer.racePosition] < u_ai_ag[var15]) {
                                    u_ai_ah[racer.racePosition] = u_ai_ag[var15];
                                }

                                var14 = true;
                            } else if (u_ai_ah[racer.racePosition] < u_ai_ag[var15]) {
                                u_ai_ah[racer.racePosition] = u_ai_ah[racer.racePosition] + 10;
                                if (u_ai_ah[racer.racePosition] > u_ai_ag[var15]) {
                                    u_ai_ah[racer.racePosition] = u_ai_ag[var15];
                                }

                                var14 = true;
                            }
                        }

                        if (u_i_bJ == 0 || !var14) {
                            if (++u_i_bJ >= u_aai_g[u_as_a[16]].length) {
                                um_a_79(4, 38);
                                pushOrRewindToState(4);
                            } else {
                                um_a_79(8, 40);
                                pushOrRewindToState(4);
                            }
                        }
                    }
                    break;
                case 4:
                    u_z_F = true;

                    for (int var17 = 0; var17 < u_ai_af.length; var17++) {
                        RaceEntity racer2 = um_d_284(u_ai_af[var17]);
                        if (u_ai_ah[racer2.racePosition] > u_ai_ag[var17]) {
                            u_ai_ah[racer2.racePosition] = u_ai_ah[racer2.racePosition] - 10;
                            if (u_ai_ah[racer2.racePosition] < u_ai_ag[var17]) {
                                u_ai_ah[racer2.racePosition] = u_ai_ag[var17];
                            }

                            u_z_F = false;
                        } else if (u_ai_ah[racer2.racePosition] < u_ai_ag[var17]) {
                            u_ai_ah[racer2.racePosition] = u_ai_ah[racer2.racePosition] + 10;
                            if (u_ai_ah[racer2.racePosition] > u_ai_ag[var17]) {
                                u_ai_ah[racer2.racePosition] = u_ai_ag[var17];
                            }

                            u_z_F = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && u_z_F) {
                        u_z_F = false;
                        if (++u_i_bJ >= u_aai_g[u_as_a[16]].length) {
                            um_a_79(4, 38);
                            pushOrRewindToState(4);
                        } else {
                            um_a_79(8, 40);
                            pushOrRewindToState(4);
                        }
                    }
            }
        }

        if (var0 == 2) {
            um_b_258(false);
            switch (selectedEventCategory) {
                case 0:
                    int var19 = racers.length <= 6 ? racers.length : 6;
                    int var20 = RaceResultsLayout.TABLE_X;
                    int var21 = RaceResultsLayout.TABLE_Y;
                    int[] ints = new int[4];
                    menuSprites[3].um_a_114(0, 0, ints, 0);
                    int var23 = var19;
                    var0 = ints[3] / var23;
                    int var24 = ints[2];

                    for (int var25 = 0; var25 < var23; var25++) {
                        if (var25 % 2 == 0) {
                            GameEngine.um_d_285(-2130706433);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, var20 + ints[0], var21 + ints[1] + var25 * var0, var24, var0);
                        } else {
                            GameEngine.um_d_285(-1726934767);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, var20 + ints[0], var21 + ints[1] + var25 * var0, var24, var0);
                        }
                    }

                    menuSprites[3].um_a_114(0, 1, ints, 0);
                    GameEngine.um_d_285(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var20 + ints[0], var21 + ints[1], ints[2], ints[3] - 4);
                    AnimatedSprite sprite = menuSprites[3];
                    var24 = var21;
                    var23 = var20;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_169(graphics, 0, var23, var24, 0, 0, 0);
                    int var28 = RaceResultsLayout.POSITION_X;
                    int var29 = RaceResultsLayout.FIRST_ROW_Y;
                    var0 = RaceResultsLayout.PORTRAIT_X;
                    label311:
                    switch (u_i_ce) {
                        case 0:
                        case 1:
                            boolean var30 = !um_a_66() && u_i_ce == 0;
                            u_aod_c[0].um_a_73(1);
                            if (u_i_ce == 1) {
                                int var31 = u_i_cd * DeviceConfig.screenWidth / 140;
                                int var32 = RaceResultsLayout.TITLE_BASELINE_Y + 20;
                                int var33 = var31;
                                GameEngine.um_b_255(GameEngine.graphics, 0, 0, var33, var32);
                            }

                            sprite = u_aod_c[0];
                            Graphics graphics2 = GameEngine.graphics;
                            String text = GameEngine.um_b_227(54);
                            int var36 = DeviceConfig.screenWidth >> 1;
                            int var37 = RaceResultsLayout.TITLE_BASELINE_Y - 2;
                            int var38 = var36;
                            String text2 = text;
                            Graphics g = graphics2;
                            sprite.um_a_172(g, text2, var38, var37, 17, true);
                            if (u_i_ce == 1) {
                                int screenHeight2 = DeviceConfig.screenHeight;
                                int screenWidth2 = DeviceConfig.screenWidth;
                                GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
                            }

                            for (int var43 = 0; var43 < var19; var43++) {
                                RaceEntity racer3;
                                if (var43 == var19 - 1 && playerRacer.racePosition >= var19) {
                                    racer3 = playerRacer;
                                    var38 = playerRacer.racePosition + 1;
                                } else {
                                    racer3 = racers[var43];
                                    var38 = var43 + 1;
                                }

                                var23 = var21 + var29 + var43 * 27;
                                var37 = racer3.u_i_I;
                                if (racer3.entityKind == 0 && var30) {
                                    var37 = racer3.characterType;
                                    u_aod_c[0].um_a_73(3);
                                    sprite = u_aod_c[0];
                                    graphics2 = GameEngine.graphics;
                                    text = String.valueOf(var38);
                                    var36 = var20 + var28;
                                    int var45 = var23 + 5;
                                    int var46 = var36;
                                    String text3 = text;
                                    Graphics g2 = graphics2;
                                    sprite.um_a_172(g2, text3, var46, var45, 20, true);
                                } else {
                                    u_aod_c[0].um_a_73(0);
                                    sprite = u_aod_c[0];
                                    graphics2 = GameEngine.graphics;
                                    text = String.valueOf(var38);
                                    var36 = var20 + var28;
                                    int var49 = var23 + 5;
                                    int var50 = var36;
                                    String text4 = text;
                                    Graphics g3 = graphics2;
                                    sprite.um_a_172(g3, text4, var50, var49, 20, true);
                                }

                                sprite = menuSprites[60];
                                var36 = var20 + var0;
                                int var53 = var23 + -4;
                                int var54 = var36;
                                int var55 = var37;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite.um_a_169(graphics3, var55, var54, var53, 0, 0, 0);
                                if (u_i_cc == var43 && u_i_ce == 0 || u_i_ce == 1) {
                                    int var57 = var20 + var0 + 45;
                                    int var58 = var23 + 5;
                                    int var59 = u_i_cd;
                                    int var60 = var58;
                                    int var61 = var57;
                                    GameEngine.um_b_255(GameEngine.graphics, var61, var60, var59, 12);
                                }

                                formatTime(u_ai_q[racer3.racerId], true, true, false);
                                sprite = u_aod_c[0];
                                graphics2 = GameEngine.graphics;
                                text = k_stringBuffer_a.toString();
                                var36 = var20 + var0 + 45;
                                var55 = var23 + 5;
                                var37 = var36;
                                String text5 = text;
                                Graphics g4 = graphics2;
                                sprite.um_a_172(g4, text5, var37, var55, 20, true);
                                int screenHeight3 = DeviceConfig.screenHeight;
                                int screenWidth3 = DeviceConfig.screenWidth;
                                GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth3, screenHeight3);
                                if (u_i_cc == var43) {
                                    break label311;
                                }
                            }
                            break;
                        case 2:
                        case 3:
                            boolean var66 = !um_a_66() && u_i_ce == 3;
                            u_aod_c[0].um_a_73(1);
                            if (u_i_ce == 2) {
                                int var67 = u_i_cd * DeviceConfig.screenWidth / 140;
                                int var68 = RaceResultsLayout.TITLE_BASELINE_Y + 20;
                                int var69 = var67;
                                GameEngine.um_b_255(GameEngine.graphics, 0, 0, var69, var68);
                            }

                            sprite = u_aod_c[0];
                            Graphics graphics4 = GameEngine.graphics;
                            String text6 = GameEngine.um_b_227(63);
                            int var72 = DeviceConfig.screenWidth >> 1;
                            int var73 = RaceResultsLayout.TITLE_BASELINE_Y - 2;
                            int var74 = var72;
                            String text7 = text6;
                            Graphics g5 = graphics4;
                            sprite.um_a_172(g5, text7, var74, var73, 17, true);
                            if (u_i_ce == 2) {
                                int screenHeight4 = DeviceConfig.screenHeight;
                                int screenWidth4 = DeviceConfig.screenWidth;
                                GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth4, screenHeight4);
                            }

                            for (int var79 = 0; var79 < var19; var79++) {
                                RaceEntity racer4;
                                if (var79 == var19 - 1 && playerRacer.racePosition >= var19) {
                                    racer4 = playerRacer;
                                    var74 = playerRacer.racePosition + 1;
                                } else {
                                    racer4 = racers[var79];
                                    var74 = var79 + 1;
                                }

                                var23 = var21 + var29 + var79 * 27;
                                int var81 = racer4.u_i_I;
                                if (racer4.entityKind == 0 && var66) {
                                    var81 = racer4.characterType;
                                    u_aod_c[0].um_a_73(3);
                                    sprite = u_aod_c[0];
                                    graphics4 = GameEngine.graphics;
                                    text6 = String.valueOf(var74);
                                    var72 = var20 + var28;
                                    int var82 = var23 + 5;
                                    int var83 = var72;
                                    String text8 = text6;
                                    Graphics g6 = graphics4;
                                    sprite.um_a_172(g6, text8, var83, var82, 20, true);
                                } else {
                                    u_aod_c[0].um_a_73(0);
                                    sprite = u_aod_c[0];
                                    graphics4 = GameEngine.graphics;
                                    text6 = String.valueOf(var74);
                                    var72 = var20 + var28;
                                    int var86 = var23 + 5;
                                    int var87 = var72;
                                    String text9 = text6;
                                    Graphics g7 = graphics4;
                                    sprite.um_a_172(g7, text9, var87, var86, 20, true);
                                }

                                sprite = menuSprites[60];
                                var72 = var20 + var0;
                                int var90 = var23 + -4;
                                int var91 = var72;
                                int var92 = var81;
                                Graphics graphics5 = GameEngine.graphics;
                                sprite.um_a_169(graphics5, var92, var91, var90, 0, 0, 0);
                                if (u_i_ce == 2) {
                                    int var94 = var20 + var0 + 45;
                                    int var95 = var23 + 5;
                                    int var96 = u_i_cd;
                                    int var97 = var95;
                                    int var98 = var94;
                                    GameEngine.um_b_255(GameEngine.graphics, var98, var97, var96, 12);
                                }

                                u_ai_ag[var79] = var23;
                                u_ai_ah[var79] = var23;
                                sprite = u_aod_c[0];
                                text6 = u_ai_U[racer4.characterType] + "";
                                var72 = var20 + var0 + 85;
                                int var99 = var23 + 5;
                                int var100 = var72;
                                String text10 = text6;
                                Graphics graphics6 = GameEngine.graphics;
                                sprite.um_a_172(graphics6, text10, var100, var99, 24, true);
                                u_aod_c[1].um_a_73(0);
                                if (u_ai_U[racer4.characterType] > 1) {
                                    sprite = u_aod_c[1];
                                    graphics4 = GameEngine.graphics;
                                    text6 = GameEngine.um_b_227(64);
                                    int var103 = var23 + 5 + 5;
                                    String text11 = text6;
                                    Graphics g8 = graphics4;
                                    sprite.um_a_172(g8, text11, 140, var103, 20, true);
                                } else {
                                    sprite = u_aod_c[1];
                                    graphics4 = GameEngine.graphics;
                                    text6 = GameEngine.um_b_227(65);
                                    int var106 = var23 + 5 + 5;
                                    String text12 = text6;
                                    Graphics g9 = graphics4;
                                    sprite.um_a_172(g9, text12, 140, var106, 20, true);
                                }

                                int screenHeight5 = DeviceConfig.screenHeight;
                                int screenWidth5 = DeviceConfig.screenWidth;
                                GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth5, screenHeight5);
                            }
                            break;
                        case 4:
                            u_aod_c[0].um_a_73(1);
                            sprite = u_aod_c[0];
                            Graphics graphics7 = GameEngine.graphics;
                            String text13 = GameEngine.um_b_227(63);
                            int var113 = DeviceConfig.screenWidth >> 1;
                            int var114 = RaceResultsLayout.TITLE_BASELINE_Y - 2;
                            int var115 = var113;
                            String text14 = text13;
                            Graphics g10 = graphics7;
                            sprite.um_a_172(g10, text14, var115, var114, 17, true);

                            for (int var118 = var19 - 1; var118 >= 0; var118--) {
                                int var119 = var118 + 1;
                                RaceEntity racer5 = um_d_284(u_ai_af[var118]);
                                var23 = u_ai_ah[racer5.racePosition];
                                int var121 = racer5.u_i_I;
                                if (racer5.entityKind == 0 && !um_a_66()) {
                                    var121 = racer5.characterType;
                                    u_aod_c[0].um_a_73(3);
                                    sprite = u_aod_c[0];
                                    graphics7 = GameEngine.graphics;
                                    text13 = String.valueOf(var119);
                                    var113 = var20 + var28;
                                    int var122 = var23 + 5;
                                    int var123 = var113;
                                    String text15 = text13;
                                    Graphics g11 = graphics7;
                                    sprite.um_a_172(g11, text15, var123, var122, 20, true);
                                } else {
                                    u_aod_c[0].um_a_73(0);
                                    sprite = u_aod_c[0];
                                    graphics7 = GameEngine.graphics;
                                    text13 = String.valueOf(var119);
                                    var113 = var20 + var28;
                                    int var126 = var23 + 5;
                                    int var127 = var113;
                                    String text16 = text13;
                                    Graphics g12 = graphics7;
                                    sprite.um_a_172(g12, text16, var127, var126, 20, true);
                                }

                                sprite = menuSprites[60];
                                var113 = var20 + var0;
                                int var130 = var23 + -4;
                                var24 = var113;
                                int var131 = var121;
                                Graphics graphics8 = GameEngine.graphics;
                                sprite.um_a_169(graphics8, var131, var24, var130, 0, 0, 0);
                                sprite = u_aod_c[0];
                                text13 = u_ai_U[u_ai_af[var118]] + "";
                                var113 = var20 + var0 + 85;
                                int var133 = var23 + 5;
                                int var134 = var113;
                                String text17 = text13;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite.um_a_172(graphics9, text17, var134, var133, 24, true);
                                u_aod_c[1].um_a_73(0);
                                if (u_ai_U[u_ai_af[var118]] > 1) {
                                    sprite = u_aod_c[1];
                                    graphics7 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_227(64);
                                    int var137 = var23 + 5 + 5;
                                    String text18 = text13;
                                    Graphics g13 = graphics7;
                                    sprite.um_a_172(g13, text18, 140, var137, 20, true);
                                } else {
                                    sprite = u_aod_c[1];
                                    graphics7 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_227(65);
                                    int var140 = var23 + 5 + 5;
                                    String text19 = text13;
                                    Graphics g14 = graphics7;
                                    sprite.um_a_172(g14, text19, 140, var140, 20, true);
                                }
                            }
                    }

                    if (um_a_66() && u_z_F) {
                        u_aod_c[1].um_a_73(0);
                        sprite = u_aod_c[1];
                        Graphics graphics10 = GameEngine.graphics;
                        String text20 = GameEngine.um_b_227(50);
                        int var145 = DeviceConfig.screenWidth >> 1;
                        int var146 = DeviceConfig.screenHeight - 10;
                        int var147 = var145;
                        String text21 = text20;
                        Graphics g15 = graphics10;
                        sprite.um_a_172(g15, text21, var147, var146, 3, true);
                    }

                    return;
                case 1:
                    drawTimeResult(u_ai_q[playerRacer.racerId]);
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

    private static void stateRatePrompt(int var0) {
        if (var0 == 0) {
            um_c_268(0, -1);
            u_z_W = true;
        }

        if (var0 == 1 && GameEngine.getJustReleasedKey() == 18) {
            um_g_318(46);
        }

        if (var0 == 2 && u_z_W | GameEngine.hasJustResumed) {
            u_z_W = false;
            GameEngine.graphics.setColor(0);
            GameEngine.graphics.fillRect(0, 0, screenWidth, screenHeight);
            String text = GameEngine.um_b_227(186);
            u_aod_c[1].um_a_73(1);
            short[] shorts = u_aod_c[1].um_a_154(text, 155);
            AnimatedSprite sprite = u_aod_c[1];
            int var4 = u_i_cz;
            int screenCenterX2 = screenCenterX;
            short[] shorts2 = shorts;
            String text2 = text;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_173(graphics, text2, shorts2, screenCenterX2, var4, 0, -1, 3, -1);
        }
    }

    private static void um_G_21(int var0) throws Exception {
        if (var0 == 0) {
            showOnDisplay();
            um_c_268(-1, -1);
            GameEngine.mapKey(false, 50, 1);
            GameEngine.mapKey(false, 52, 3);
            GameEngine.mapKey(false, 54, 4);
            GameEngine.mapKey(false, 56, 2);
            GameEngine.mapKey(false, 53, 5);
            u_z_ac = false;
            saveGameData();
            InGamePromotion.um_a_152(GameEngine.um_b_227(149), 0);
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

            if (InGamePromotion.updateAndHandleKey(var1)) {
                pushOrRewindToState(6);
            }
        }

        if (var0 == 2) {
            try {
                InGamePromotion.um_a_165(GameEngine.graphics);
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
                RaceEffects.effectPool[var6].um_a_85(32, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 3:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_85(32, 0, 4200, 1);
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
                GameEngine.um_a_146(ints, 0, ints2, 0, var3);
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

    private static void km_c_542(boolean var0) { Image image = null;
        u_i_ev = u_i_fg;
        int var1 = u_i_fg;
        int var2 = u_i_fi - u_i_fa;
        int var3 = u_i_fe;

        int var4;
        for (int var5 = var4 = var0 ? 0 : 10; var5 < var4 + 10; var5++) {
            int var6;
            if (u_ai_aV[var5] != 0
                && u_ai_aV[var5 + 1] != 0
                && Math.abs(var6 = u_ai_o[var5]) < u_i_cl
                && (var0 || slotSegmentIndex[var5] != slotSegmentIndex[var5 - var4])) {
                var6 = slotSegmentIndex[var5];
                u_ai_aN[var5] = var1;
                u_ai_aO[var5] = var2;
                u_ai_aP[var5] = var3;
                int var7 = u_ai_aT[var5];
                int var8 = u_ai_aU[var5];
                int var9 = u_ai_aV[var5];
                int var10 = u_ai_aT[var5 + 1];
                int var11 = u_ai_aU[var5 + 1];
                int var12 = u_ai_aV[var5 + 1];
                int var13 = segmentRoadFlags[var6] & 1;
                int var14 = segmentRoadFlags[var6] >> 1 & 1;
                if (var8 >= u_i_fh && var11 <= u_i_fg) {
                    if (var8 < var11) {
                        if (var8 < var1) {
                            var1 = var8 + 1;
                        }

                        u_ai_aN[var5] = var1;
                    } else if (var8 >= var11) {
                        int var15 = var8;
                        if (var8 >= u_i_ev) {
                            var15 = u_i_ev - 1;
                        } else if (var15 >= u_i_fg) {
                            var15 = u_i_fg - 1;
                        }

                        if (var11 < u_i_fh) {
                            var11 = u_i_fh;
                        }

                        if (var15 >= var11 && u_ai_aP[var5] > 0) {
                            var10 = (var10 - var7 << 16) / (var11 - var8 - 1);
                            var12 = (var12 - var9 << 16) / (var11 - var8 - 1);
                            var7 = (var7 << 16) + (var15 - var8) * var10;
                            var9 = (var9 << 16) + (var15 - var8) * var12;
                            if (var13 + var14 >= laneDivisions) {
                                u_i_ev = var11;
                            } else {
                                if (segmentRoadsideImage[(var6 << 1) + 1] != 6) {
                                    Image[] images = k_aaimage_a[segmentRoadsideImage[var6 << 1]];

                                    while (var15 >= var11) {
                                        int var17 = 0;

                                        int var18;
                                        int var19;
                                        do {
                                            var19 = var6 = var9 >> 16;
                                            var6 >>= 1;
                                            var6 -= 25;
                                            if ((var6 = (var6 >> 3) + var17++) >= images.length - 1) {
                                                var6 = images.length - 1;
                                                var18 = (image = images[var6]).getWidth() << 1;
                                                break;
                                            }

                                            if (var6 < 0) {
                                                var6 = 0;
                                            }
                                        } while ((var18 = (image = images[var6]).getWidth() << 1) < var19);

                                        var18 -= var19;
                                        var17 = var7 >> 16;
                                        var18 >>= 1;
                                        int var21 = k_as_k[var6] * var13;
                                        var17 += var21;
                                        int var22;
                                        var19 = (var22 = var19 - var21) - var14 * k_as_k[var6];
                                        if ((var6 = var17 - u_ai_aO[var5]) < 0) {
                                            var19 += var6;
                                            var18 -= var6;
                                            var17 = u_ai_aO[var5];
                                        }

                                        if ((var6 = u_ai_aO[var5] + u_ai_aP[var5] - (var17 + var19)) < 0) {
                                            var19 += var6;
                                        }

                                        if (var19 > 0) {
                                            var6 = var19;
                                            if (var18 + var6 > image.getWidth()) {
                                                var6 = image.getWidth() - var18;
                                            }

                                            if (var17 + var6 > 0) {
                                                GameEngine.graphics.setClip(var17, var15, var6, 1);
                                                GameEngine.graphics.drawImage(image, var17 - var18, var15, 0);
                                                GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                                            }

                                            if (var17 + var6 < DeviceConfig.screenWidth) {
                                                var18 = var19 - var6;
                                                GameEngine.drawRegion(image, image.getWidth() - var18, 0, var18, 1, 2, var17 + var6, var15, 20);
                                            }
                                        }

                                        var15--;
                                        var7 -= var10;
                                        var9 -= var12;
                                    }
                                } else {
                                    GameEngine.graphics.setColor(4009287);
                                    GameEngine.graphics.fillRect(-10, var11, screenWidth + 20, var8 - var11);
                                }

                                u_i_ev = var15 + 1;
                            }
                        }
                    }
                }
            }
        }

        u_ai_aO[var4 + 10] = var2;
        u_ai_aP[var4 + 10] = var3;
    }

    private static void um_a_212(int[] ints, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        if (var1 < var2 && var3 <= var4 && var5 <= var6) {
            var7 = DeviceConfig.screenWidth;
            var8 = DeviceConfig.screenHeight;
            if (var2 > 0 && var1 < var8) {
                var9 = u_i_cA;
                int var10 = u_i_cB;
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
                                int[] ints2 = u_ai_p;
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
                                                System.arraycopy(u_ai_C, 0, ints2, var22, var6);
                                            }
                                        }

                                        if (var12 != var4) {
                                            if (var12 > var4) {
                                                var12 = var4;
                                            } else {
                                                System.arraycopy(u_ai_C, 0, ints2, var22 + var12 - var10, var4 - var12);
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
                                    GameEngine.um_a_176(GameEngine.graphics, ints3, 0, var2, var3, var4, var5, var6, true, true, 0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static void um_b_258(boolean param0) { int var0 = param0 ? 1 : 0;
        u_i_cf = -1;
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
        um_a_191(true, cameraSegment, cameraYaw + cameraYawExtra, var0, var1, -appliedCameraHeight);
        if (u_z_G) {
            um_a_191(false, u_i_cg, u_i_ch, u_i_ci, u_i_cj, u_i_ck);
            if (u_i_cf != -1) {
                int var2 = u_i_cf + 1;
                var0 = u_i_cf + 1 + 11;
                u_ai_aT[var0] = u_ai_aT[var2];
                u_ai_aU[var0] = u_ai_aU[var2];
                u_ai_aV[var0] = u_ai_aV[var2];
                var0 = (slotCameraX[var2]);
                var1 = slotCameraDepth[var2];
                int var3 = maybeSlotCameraY[var2];
                int cameraPitch2 = cameraPitch;

                for (int var5 = 11 + u_i_cf; var5 >= 11; var5--) {
                    int var6 = var0 - roadHalfWidth;
                    int var7 = var1;
                    int var8 = var3;
                    int var9;
                    var9 = var9 = u_ai_o[var5];
                    var9 = -GameEngine.cos(GameEngine.ANGLE_90 - var9);
                    int var10 = GameEngine.cos(cameraPitch2);
                    int var11 = cameraPitch2;
                    var11 = GameEngine.cos(GameEngine.ANGLE_90 - var11);
                    var0 -= convertFixedPointBits(var9, DeviceConfig.fixedPointShift, 10);
                    var1 -= convertFixedPointBits(var10, DeviceConfig.fixedPointShift, 10);
                    var3 -= convertFixedPointBits(var11, DeviceConfig.fixedPointShift, 10);
                    int var12 = var0 - roadHalfWidth;
                    int var13 = var1;
                    int var14 = var3;
                    maybeProjectRoadPoint(var5, var1, var10, var12, var13, var14, var6, var7, var8);
                    slotCameraX[var5] = var0;
                    slotCameraDepth[var5] = var1;
                    maybeSlotCameraY[var5] = var3;
                    slotDirX[var5] = var9;
                    slotDirZ[var5] = var10;
                    slotDirY[var5] = var11;
                }
            }
        }

        u_i_ev = u_i_fg;
        var0 = (u_i_fg);

        for (int var15 = 0; var15 < 10; var15++) {
            int var16;
            if (u_ai_aV[var15] != 0 && u_ai_aV[var15 + 1] != 0 && Math.abs(var16 = u_ai_o[var15]) < u_i_cl) {
                var1 = slotSegmentIndex[var15];
                u_ai_aN[var15] = var0;
                int var17 = u_ai_aU[var15];
                int var18 = u_ai_aU[var15 + 1];
                int var19 = segmentRoadFlags[var1] & 1;
                int var20 = segmentRoadFlags[var1] >> 1 & 1;
                if (var17 >= u_i_fh && var18 <= u_i_fg) {
                    if (var17 < var18) {
                        if (var17 < var0) {
                            var0 = var17 + 1;
                        }
                    } else if (var17 >= var18) {
                        int var21 = var17;
                        if (var17 >= u_i_ev) {
                            var21 = u_i_ev - 1;
                        } else if (var21 >= u_i_fg) {
                            var21 = u_i_fg - 1;
                        }

                        if (var18 < u_i_fh) {
                            var18 = u_i_fh;
                        }

                        if (var21 >= var18 && u_ai_aP[var15] > 0) {
                            if (var19 + var20 >= laneDivisions) {
                                u_i_ev = var18;
                            } else {
                                while (var21 >= var18) {
                                    var21--;
                                }

                                u_i_ev = var21 + 1;
                            }
                        }
                    }
                }
            }
        }

        int var22 = 0;
        int var23 = 0;
        int var24 = 0;
        int var25 = u_i_eE;
        if (u_i_eE < u_ai_aU[10]) {
            var25 = u_ai_aU[10];
        }

        GameEngine.graphics.setColor(k_ai_al[5]);
        GameEngine.graphics.fillRect(0, 0, DeviceConfig.screenWidth, var25);
        if (u_i_eA >= 0) {
            int var26;
            if ((var26 = menuSprites[u_i_eA].um_a_64()) > 2) {
                if ((u_i_ay & 2) == 0 && ++u_i_ef > var26 - 1) {
                    u_i_ef -= var26 - 1;
                }
            } else if (var26 > 1) {
                u_i_ef = 1;
            }

            boolean var27 = (u_i_ay & 2) == 0 && var26 == 2 || var26 > 2;
            var24 = u_i_eB;
            AnimatedSprite sprite = menuSprites[u_i_eA];
            var23 = var25;
            int var29 = u_i_eD;
            int var30 = var24;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, var30, var29, var23, 0, 0, 0);
            if (var27) {
                sprite = menuSprites[u_i_eA];
                int var32 = var25;
                int var33 = u_i_eD;
                var22 = u_i_ef;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_169(graphics2, var22, var33, var32, 0, 0, 0);
            }

            if (u_i_eD > 0) {
                sprite = menuSprites[u_i_eA];
                int var35 = u_i_eD - u_i_eF;
                int var36 = var25;
                int var37 = var35;
                int var38 = var24;
                Graphics graphics3 = GameEngine.graphics;
                sprite.um_a_169(graphics3, var38, var37, var36, 0, 0, 0);
                if (var27) {
                    sprite = menuSprites[u_i_eA];
                    var35 = u_i_eD - u_i_eF;
                    int var40 = var25;
                    var38 = var35;
                    int var41 = u_i_ef;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.um_a_169(graphics4, var41, var38, var40, 0, 0, 0);
                }
            } else if (u_i_eD + u_i_eF < DeviceConfig.screenWidth) {
                sprite = menuSprites[u_i_eA];
                int var43 = u_i_eD + u_i_eF;
                int var44 = var25;
                int var45 = var43;
                int var46 = var24;
                Graphics graphics5 = GameEngine.graphics;
                sprite.um_a_169(graphics5, var46, var45, var44, 0, 0, 0);
                if (var27) {
                    sprite = menuSprites[u_i_eA];
                    var43 = u_i_eD + u_i_eF;
                    int var48 = var25;
                    int var49 = var43;
                    int var50 = u_i_ef;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.um_a_169(graphics6, var50, var49, var48, 0, 0, 0);
                }
            }
        }

        if (u_image_a != null) {
            int width = u_image_a.getWidth();
            int var53 = DeviceConfig.screenWidth / width;

            for (int var54 = 0; var54 < var53; var54++) {
                GameEngine.graphics.drawImage(u_image_a, var54 * width, var25 - 20, 0);
            }
        }

        um_e_306(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        int var55 = 1;
        int var56 = 0;
        int var57 = 0;
        int var58 = 0;
        int var59 = 0;
        int var60 = 0;
        int var61 = 0;
        boolean var62 = false;
        boolean var63 = false;
        int var64 = 0;
        u_i_ev = u_i_fg;
        var23 = u_i_fg;
        var22 = u_i_fi - u_i_fa;
        int var65 = u_i_fe;
        int var66 = var22 + var65;
        int var67 = 0;
        byte var68 = 0;
        int var69 = ((u_ab_v != null) ? 1 : 0);

        for (int var70 = 9; var70 >= 0; var70--) {
            boolean var71 = false;
            boolean var72 = false;
            int var73;
            if (u_ai_aV[var70] != 0 && u_ai_aV[var70 + 1] != 0 && Math.abs(var73 = u_ai_o[var70]) < u_i_cl) {
                int var74 = slotSegmentIndex[var70];
                if (((var69) != 0)) {
                    var67 = u_ab_v[var74];
                    var68 = u_ab_v[(var74 + 1) % segmentCount];
                }

                u_ai_aN[var70] = var23;
                u_ai_aO[var70] = var22;
                u_ai_aP[var70] = var65;
                var25 = u_ai_aT[var70];
                int var75 = u_ai_aU[var70];
                int var76 = u_ai_aV[var70];
                var55 = u_ai_aT[var70 + 1];
                int var77 = u_ai_aU[var70 + 1];
                int var78 = u_ai_aV[var70 + 1];
                int var79 = segmentRoadFlags[var74] & 1;
                int var80 = segmentRoadFlags[var74] >> 1 & 1;
                int var81;
                int var82;
                int var83;
                if (var79 <= 0 && var80 <= 0) {
                    var81 = var25;
                    var82 = var55;
                    var76 = var76;
                    var83 = var78;
                    u_ai_aR[var70] = -roadHalfWidth;
                    u_ai_aS[var70] = roadHalfWidth;
                } else if (var79 + var80 >= laneDivisions) {
                    var81 = var25 + (var76 >> 1);
                    var82 = var55 + (var78 >> 1);
                    var76 = 0;
                    var83 = 0;
                } else {
                    int var84 = var76 / laneDivisions;
                    int var85 = var78 / laneDivisions;
                    int var86 = var84 * var79;
                    int var87 = var85 * var79;
                    var81 = var25 + var86;
                    var76 -= var86 + var84 * var80;
                    var82 = var55 + var87;
                    var83 = var78 - (var87 + var85 * var80);
                    u_ai_aR[var70] = -roadHalfWidth + laneWidth * var79;
                    u_ai_aS[var70] = roadHalfWidth - laneWidth * var80;
                }

                if (var79 != var58 || var80 != var59) {
                    var62 = false;
                }

                var58 = var79;
                var59 = var80;
                if (var75 >= u_i_fh && var77 <= u_i_fg) {
                    int var88;
                    int var89;
                    if ((var88 = slotCameraDepth[var70]) > k_i_dI) {
                        var89 = (var88 - k_i_dI << 8) / (10240 - k_i_dI);
                    } else {
                        var89 = 0;
                    }

                    if (var77 < u_i_fh) {
                        var77 = u_i_fh;
                    }

                    if (u_ai_aP[var70] > 0) {
                        int var90 = (var74 & 1) == 0 ? 0 : 1;
                        var57 = getRoadPaletteValue(2, var74, var90);
                        var56 = getRoadPaletteValue(1, var74, var90);
                        var57 = blendColors(k_i_dG, var57, var89);
                        var56 = blendColors(k_i_dG, var56, var89);
                        int roadPaletteValue = getRoadPaletteValue(2, var74, 2);
                        int roadPaletteValue2 = getRoadPaletteValue(1, var74, 2);
                        roadPaletteValue = blendColors(k_i_dG, roadPaletteValue, var89);
                        roadPaletteValue2 = blendColors(k_i_dG, roadPaletteValue2, var89);
                        if ((u_ab_t[var74] & 192) == 64) {
                            int var93 = u_ab_t[var74] & 15;
                            int var94 = u_aai_x[var93][var74 & 1] & 16777215;
                            boolean var95 = false;
                            boolean var96 = false;
                            int var97 = (var74 + 1) % segmentCount;
                            if ((u_ab_t[var97] & 192) != 64) {
                                var95 = true;
                                var96 = true;
                                var62 = false;
                            } else if ((u_ab_r[u_ab_t[var97] & 15] & 1) == 0 && (u_ab_r[var93] & 1) != 0) {
                                var95 = true;
                                var62 = false;
                            } else if ((u_ab_r[u_ab_t[var97] & 15] & 2) == 0 && (u_ab_r[var93] & 2) != 0) {
                                var96 = true;
                                var62 = false;
                            }

                            if (((var25 = u_aai_x[var93][var74 & 1]) & 16777215) != 16711935) {
                                var25 = blendColors(k_i_dH, var25, var89);
                            }

                            int var98 = u_ai_aX[var93];
                            int var99 = u_ai_aM[var70];
                            if (!var62) {
                                var63 = false;
                                var64 = 0;
                                byte var100 = u_ab_r[var93];
                                var79 = u_ai_aM[var70 + 1];
                                var89 = GameEngine.fixedToInt(var98 * var79);
                                if ((var100 & 1) != 0) {
                                    var60 = var82 - var89;
                                    var63 = true;
                                }

                                if ((var100 & 2) != 0) {
                                    var61 = var82 + var83 + var89;
                                    var64 = 1;
                                }

                                var62 = true;
                            }

                            var98 = GameEngine.fixedToInt(var98 * var99);
                            var78 = 0;
                            if (var94 != 1193046) {
                                if (var63) {
                                    var89 = var60;
                                    var60 = var88 = var81 - var98;
                                    int var101 = var81 + 4;
                                    int var102 = var82 + 4;
                                    int var103 = roadPaletteValue2;
                                    boolean var104 = var95;
                                    int var105 = var25;
                                    int var106 = var56;
                                    int var107 = var22;
                                    int var108 = var77;
                                    int var109 = var75;
                                    int var110 = var102;
                                    int var111 = var101;
                                    int var112 = var89;
                                    int var113 = var88;
                                    int var114 = var109;
                                    int var115;
                                    int var116;
                                    int var117;
                                    if (var112 > var113) {
                                        if (var113 < var107) {
                                            var114 = var108 + (var109 - var108) * (var107 - var112) / (var113 - var112) + 1;
                                            var113 = var107;
                                        }

                                        var114--;
                                        var115 = var113;
                                        var117 = var114;
                                        var116 = var112;
                                    } else {
                                        if (var112 < var107) {
                                            var112 = var107;
                                        }

                                        var115 = var112;
                                        var117 = var108;
                                        var116 = var113;
                                    }

                                    int var118;
                                    if ((var118 = Math.max(var111, var110)) > var107) {
                                        if (var116 > var107) {
                                            if (var104) {
                                                GameEngine.graphics.setColor(var103);
                                                int var119 = var112;
                                                fillRectClipped(0, var108, Math.max(var113, var119), u_i_fg - var108);
                                            }

                                            if (var113 > var112) {
                                                GameEngine.graphics.setColor(var105);
                                                fillTriangleClipped(var116, var114, var112, var108, var115, var114);
                                                fillRectClipped(var115, var114, var116 - var115, u_i_fg - var114);
                                            }

                                            GameEngine.graphics.setColor(var106);
                                            fillTriangleClipped(var116, var114, var112, var108, var113, var117);
                                            if (var114 != var109) {
                                                fillRectClipped(var115, var114, var116 - var115, var109 - var114);
                                            }
                                        }

                                        GameEngine.graphics.setColor(var106);
                                        if (var118 > var116) {
                                            fillRectClipped(var116, var108, var118 - var116, var109 - var108);
                                        }
                                    }

                                    var71 = true;
                                    int var120 = var82;
                                    var78 = Math.max(var81, var120);
                                }

                                if (((var64) != 0)) {
                                    var89 = var61;
                                    var61 = var88 = var81 + var76 + var98;
                                    int var121 = var81 + var76 - 4;
                                    int var122 = var82 + var83 - 4;
                                    int var123 = roadPaletteValue;
                                    boolean var124 = var96;
                                    int var125 = var25;
                                    int var126 = var57;
                                    int var127 = var66;
                                    int var128 = var78;
                                    int var129 = var77;
                                    int var130 = var75;
                                    int var131 = var122;
                                    int var132 = var121;
                                    int var133 = var89;
                                    int var134 = var88;
                                    int var135 = var130;
                                    int var136;
                                    int var137;
                                    int var138;
                                    if (var133 < var134) {
                                        if (var134 > var127) {
                                            var135 = var129 + (var130 - var129) * (var127 - var133) / (var134 - var133) + 1;
                                            var134 = var127;
                                        }

                                        var135--;
                                        var136 = var134;
                                        var137 = var133;
                                        var138 = var135;
                                    } else {
                                        if (var133 > var127) {
                                            var133 = var127;
                                        }

                                        var136 = var133;
                                        var137 = var134;
                                        var138 = var129;
                                    }

                                    int var139;
                                    if ((var139 = Math.min(var132, var131)) < var127) {
                                        if (var137 < var127) {
                                            if (var124) {
                                                GameEngine.graphics.setColor(var123);
                                                int var140 = var133;
                                                int var141 = Math.min(var134, var140);
                                                int var142 = var133;
                                                fillRectClipped(var141, var129, u_i_fe - Math.min(var134, var142), u_i_fg - var129);
                                            }

                                            if (var134 < var133) {
                                                GameEngine.graphics.setColor(var125);
                                                fillTriangleClipped(var137, var135, var133, var129, var136, var135);
                                                fillRectClipped(var137, var135, var136 - var137, u_i_fg - var135);
                                            }

                                            GameEngine.graphics.setColor(var126);
                                            fillTriangleClipped(var137, var135, var133, var129, var134, var138);
                                            if (var135 != var130) {
                                                fillRectClipped(var133, var135, var136 - var137, var130 - var135);
                                            }
                                        }

                                        GameEngine.graphics.setColor(var126);
                                        if (var139 < var137) {
                                            if (var139 < var128) {
                                                var139 = var128;
                                            }

                                            fillRectClipped(var139, var129, var137 - var139, var130 - var129);
                                        }
                                    }

                                    var72 = true;
                                }
                            } else {
                                if (var63) {
                                    var71 = true;
                                }

                                if (((var64) != 0)) {
                                    var72 = true;
                                }
                            }
                        }

                        int var143 = var68;
                        int var144 = var67;
                        int var145 = var57;
                        int var146 = var56;
                        int var147 = var66;
                        int var148 = var22;
                        int var149 = var77;
                        int var150 = var75;
                        int var151 = var83;
                        int var152 = var76;
                        int var153 = var82;
                        int var154 = var81;
                        boolean var155 = var72;
                        boolean var156 = var71;
                        boolean groundHillFalling = isGroundHillFalling(var144);
                        boolean groundHillFalling2 = isGroundHillFalling(var143);
                        var144 = (var144 & 127) << 1;
                        var143 = (var143 & 127) << 1;
                        boolean var159 = var144 != 0 && !groundHillFalling;
                        boolean var160 = var143 != 0 && !groundHillFalling2;
                        if (!var156) {
                            int var161 = Math.min(Math.max(var154, var153) + 4, var147);
                            if (var148 < var161) {
                                int var162 = var146;
                                GameEngine.graphics.setColor(var146);
                                if (!groundHillFalling && !groundHillFalling2) {
                                    fillRectClipped(var148, var149, var161 - var148, var150 - var149);
                                } else if (var144 != 0 && var154 > var148) {
                                    int var163 = var150 - GameEngine.fixedToInt(GameEngine.tan(var144) * (var154 - var148 + 4));
                                    if (var150 >= u_i_fg && var163 < u_i_fg) {
                                        int var164 = u_i_fu;
                                        GameEngine.graphics.setColor(var164);
                                        fillTriangleClipped(var148, var163, var148, var150, var154, var150);
                                    }

                                    GameEngine.graphics.setColor(var162);
                                    fillTriangleClipped(var148, var163, var154, var150, var153, var149);
                                    if (var143 != 0) {
                                        int var165;
                                        if ((var165 = var149 - GameEngine.fixedToInt(GameEngine.tan(var143) * (var153 - var148 + 4))) < var163) {
                                            fillTriangleClipped(var148, var163, var153, var149, var148, var165);
                                        }
                                    } else if (var149 < var163) {
                                        fillTriangleClipped(var148, var149, var148, var163, var153, var149);
                                    }
                                } else {
                                    fillRectClipped(var148, var149, var161 - var148, var150 - var149);
                                    if (var143 != 0) {
                                        int var166 = var149 - GameEngine.fixedToInt(GameEngine.tan(var143) * (var153 - var148 + 4));
                                        fillTriangleClipped(var148, var166, var148, var149, var153, var149);
                                    }
                                }
                            }
                        }

                        if (!var155) {
                            var154 += var152;
                            var153 += var151;
                            int var167 = Math.max(Math.min(var154, var153) - 4, var148);
                            if (var147 > var167) {
                                int var168 = var145;
                                GameEngine.graphics.setColor(var145);
                                if (!var159 && !var160) {
                                    fillRectClipped(var167, var149, var147 - var167, var150 - var149);
                                } else if (var144 != 0 && var154 < var147) {
                                    int var169 = var150 - GameEngine.fixedToInt(GameEngine.tan(var144) * (var147 - var154 + 4));
                                    GameEngine.graphics.setColor(var168);
                                    if (var150 >= u_i_fg && var169 < u_i_fg) {
                                        int var170 = u_i_fv;
                                        GameEngine.graphics.setColor(var170);
                                        fillTriangleClipped(var154, var150, var147, var150, var147, var169);
                                    }

                                    fillTriangleClipped(var154, var150, var147, var169, var153, var149);
                                    if (var143 != 0) {
                                        int var171;
                                        if (var147 > var153
                                            && (var171 = var149 - GameEngine.fixedToInt(GameEngine.tan(var143) * (var147 - var153 + 4))) < var169) {
                                            fillTriangleClipped(var153, var149, var147, var169, var147, var171);
                                        }
                                    } else if (var149 < var169) {
                                        fillTriangleClipped(var153, var149, var147, var169, var147, var149);
                                    }
                                } else {
                                    fillRectClipped(var167, var149, var147 - var167, var150 - var149);
                                    if (var143 != 0 && var147 > var153) {
                                        int var172 = var149 - GameEngine.fixedToInt(GameEngine.tan(var143) * (var147 - var153 + 4));
                                        fillTriangleClipped(var147, var172, var153, var149, var147, var149);
                                    }
                                }
                            }
                        }
                    }
                }

                if (var75 >= u_i_fg) {
                    if ((var69 != 0) && u_ab_v[var74] != 0) {
                        u_i_fu = var56;
                        u_i_fv = var57;
                    } else {
                        u_i_fu = 16711935;
                        u_i_fv = 16711935;
                    }
                }

                if (var70 + 1 < 10) {
                    var74 = slotSegmentIndex[var70 + 1];
                }

                if ((u_ab_t[var74] & 32) != 0) {
                    var62 = false;
                }
            }
        }

        u_ai_aO[10] = var22;
        u_ai_aP[10] = var65;

        for (int var173 = 0; var173 < racers.length; var173++) {
            projectRaceEntity(racers[var173], true);
            if (u_z_G) {
                projectRaceEntity(racers[var173], false);
            }
        }

        for (int var174 = 0; var174 < itemProjectiles.length; var174++) {
            if (itemProjectiles[var174].isActive) {
                projectRaceEntity(itemProjectiles[var174], true);
            }
        }

        if (u_i_dZ == 1) {
            u_i_eh = u_i_eJ + 70;
            u_i_ei = (u_i_ei = u_i_eI + 167) % u_i_eM;

            while (u_i_ei < 0) {
                u_i_ei = u_i_ei + u_i_eM;
            }

            boolean var175;
            label743: {
                byte var176 = segmentRoadsideImage[playerRacer.segmentIndex << 1];
                if (k_as_j[var176] != 5 && k_as_j[var176] != 11 && k_as_j[var176] != 6) {
                    byte var177 = 0;
                    if (raceTrackIndex[var177] != 3) {
                        var175 = true;
                        break label743;
                    }
                }

                var175 = false;
            }

            u_z_V = var175;
            if (u_i_ei >= -20 && u_i_ei <= 0 + u_i_fe + 20) {
                u_i_eg = var65 = u_i_ei - (0 + u_i_fe / 2);
            } else {
                u_i_eg >>= 1;
                u_z_V = false;
            }
        }

        boolean var178 = u_z_G;
        if (u_i_W > 0 && (u_i_W = u_i_W - frameDeltaFixed) < 0) {
            u_i_W = 0;
        }

        u_z_a = false;
        u_i_cm = (slotCameraX[3] - slotCameraX[0]) / 10;

        for (int var179 = 7; var179 >= 0; var179--) {
            for (byte var180 = 0; var180 <= (var178 ? 11 : 0); var180 += 11) {
                var23 = var179 + var180;
                var22 = slotSegmentIndex[var23];
                um_e_306(0, 0, DeviceConfig.screenWidth, u_ai_aN[var23]);
                if ((var180 == 0 || slotSegmentIndex[var23] != slotSegmentIndex[var23 - var180]) && Math.abs(var56 = u_ai_o[var23]) < u_i_cl) {
                    for (int var181 = 0; var181 < objectSlotsPerSegment; var181++) {
                        short var182;
                        if ((var182 = u_as_b[var22 * objectSlotsPerSegment + var181]) != 0
                            && var23 <= var180 + 10
                            && (var182 & '\uf000') == 4096
                            && (var182 & 768) != 0) {
                            drawSceneryObjectIfVisible(var182, var23, 0);
                        }
                    }
                }
            }
        }

        km_c_542(true);
        if (u_z_G) {
            km_c_542(false);
        }

        for (int var183 = 7; var183 >= 0; var183--) {
            for (byte var184 = 0; var184 <= (var178 ? 11 : 0); var184 += 11) {
                var23 = var183 + var184;
                if ((var184 == 0 || slotSegmentIndex[var23] != slotSegmentIndex[var23 - var184]) && Math.abs(var57 = u_ai_o[var23]) < u_i_cl) {
                    um_e_306(0, 0, DeviceConfig.screenWidth, u_ai_aN[var23]);
                    var22 = slotSegmentIndex[var23];
                    var25 = slotCameraDepth[var23];
                    if (var22 == 0 && var25 > 200) {
                        var65 = 16777215;
                        drawStartLineRow(3, var23, var65);
                        drawStartLineRow(2, var23, var65);
                        drawStartLineRow(1, var23, var65);
                        drawStartLineRow(0, var23, var65);
                    }

                    for (int var185 = 0; var185 < objectSlotsPerSegment; var185++) {
                        short var186;
                        if ((var186 = u_as_b[var22 * objectSlotsPerSegment + var185]) != 0 && var23 <= var184 + 10) {
                            if ((var186 & '\uf000') == 20480) {
                                drawSceneryObjectIfVisible(7, var23, -2560 + ((var186 & 15) << 9));
                            } else if ((var186 & '\uf000') == 28672) {
                                drawSceneryObjectIfVisible(8, var23, -1536 + ((var186 & 15) << 9));
                            } else if ((var186 & '\uf000') != 16384 && (var186 & '\uf000') != 40960) {
                                if ((var186 & '\uf000') == 4096) {
                                    boolean var187 = (var186 & 255) == u_i_S;
                                    boolean var188 = (var186 & 2048) != 0;
                                    if ((var186 & 255) > 3 && !var187) {
                                        if ((var186 & 768) == 0) {
                                            drawSceneryObjectIfVisible(var186, var23, 0);
                                        }
                                    } else if (selectedEventCategory == 0 && var187 && var187 && u_ai_n[var22] != 1) {
                                        if (var188) {
                                            if (u_i_R > roadHalfWidth - laneWidth || u_i_R < -roadHalfWidth + laneWidth) {
                                                u_i_R = (u_i_dT = -u_i_dT) > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints = RaceEffects.projectToScreen(var23, u_i_R, 0, 0);
                                            var25 = u_i_dT > 0 ? 1 : 0;
                                            if (ints != null && u_og_a != null) {
                                                u_og_a.um_b_237(ints[0], ints[1], Math.min(ints[2], 4096), var25);
                                            }

                                            if (gameState == 42) {
                                                u_i_R = u_i_R + u_i_dT;
                                            }
                                        } else {
                                            if (u_i_Q > roadHalfWidth - laneWidth || u_i_Q < -roadHalfWidth + laneWidth) {
                                                u_i_Q = (u_i_dS = -u_i_dS) > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints2 = RaceEffects.projectToScreen(var23, u_i_Q, 0, 0);
                                            var25 = u_i_dS > 0 ? 1 : 0;
                                            if (ints2 != null && u_og_a != null) {
                                                u_og_a.um_b_237(ints2[0], ints2[1], Math.min(ints2[2], 4096), var25);
                                            }

                                            if (gameState == 42) {
                                                u_i_Q = u_i_Q + u_i_dS;
                                            }
                                        }
                                    }
                                } else if ((var186 & '\uf000') == 8192) {
                                    int var191 = var23;
                                    short var192 = var186;
                                    var58 = (var186 & 3840) >> 8;
                                    byte var193 = 0;
                                    if (raceVariantIndex[var193] == var58) {
                                        var59 = var192 & 255;
                                        var193 = 0;
                                        int[][] ints3 = eventExtraInts[raceTrackIndex[var193]];
                                        var193 = 0;
                                        var61 = ((var60 = ints3[raceVariantIndex[var193]][var59]) & 28672) >> 12;
                                        var62 = (var60 & 256) != 0;
                                        var63 = (var60 & 32768) != 0;
                                        if ((
                                                var61 == playerRacer.lap
                                                    || var63
                                                    || var61 == playerRacer.lap + 1
                                                        && playerRacer.segmentIndex + 10 >= segmentCount + slotSegmentIndex[var191]
                                            )
                                            && (var62 && u_i_dZ == 2 || !var62)) {
                                            var64 = var60 & 3072;
                                            if ((var60 & 0xFF000000) == -16777216) {
                                                int var195;
                                                switch (var195 = var60 & 0xFF) {
                                                    case 1:
                                                        if (selectedEventCategory != 6 || tutorialStep == 4) {
                                                            int var196 = var60;
                                                            var69 = var191;
                                                            int var197 = (var196 & 983040) >> 16;
                                                            int var198 = -1536 + (var197 << 9);
                                                            int[] ints4;
                                                            if ((ints4 = RaceEffects.projectToScreen(var69, var198, 0, 0)) != null
                                                                && RaceEffects.sharedAnimatorA != null
                                                                && (u_ab_c[slotSegmentIndex[var69]] & 1 << var197) == 0) {
                                                                if (u_ai_b[var197] != -99999) {
                                                                    u_ai_b[var197] = var198;
                                                                }

                                                                u_z_a = true;
                                                                RaceEffects.sharedAnimatorA.um_b_237(ints4[0], ints4[1], Math.min(ints4[2], 4096), 0);
                                                            }
                                                        }
                                                        break;
                                                    case 2:
                                                    case 10:
                                                        if (var195 == 10
                                                            ? selectedEventCategory != 6 || tutorialStep >= 8
                                                            : selectedEventCategory != 6 || tutorialStep >= 7) {
                                                            boolean var200 = var195 == 10;
                                                            int var201 = var60;
                                                            var69 = var191;
                                                            int var202 = (var201 & 983040) >> 16;
                                                            int var203 = -1536 + (var202 << 9);
                                                            int[] ints5;
                                                            if ((ints5 = RaceEffects.projectToScreen(var69, var203, 0, 0)) != null
                                                                && RaceEffects.sharedAnimatorB != null
                                                                && RaceEffects.u_oj_b != null
                                                                && (u_ab_d[slotSegmentIndex[var69]] & 1 << var202) == 0) {
                                                                if (var200) {
                                                                    RaceEffects.u_oj_b.um_b_237(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                } else {
                                                                    RaceEffects.sharedAnimatorB.um_b_237(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case 3:
                                                    case 11:
                                                        if (selectedEventCategory != 6) {
                                                            int var205 = laneWidth >> 1;
                                                            var67 = (var60 & 983040) >> 16;
                                                            drawBoostPad(var205 + var67 * laneWidth - roadHalfWidth, var191, var195 == 11);
                                                        }
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 9:
                                                    default:
                                                        break;
                                                    case 7:
                                                        if (selectedEventCategory != 6 || tutorialStep >= 8) {
                                                            drawSceneryObjectIfVisible(7, var191, -2560 + ((var60 & 983040) >> 16 << 9));
                                                        }
                                                        break;
                                                    case 8:
                                                        drawSceneryObjectIfVisible(8, var191, -1536 + ((var60 & 983040) >> 16 << 9));
                                                }
                                            } else if ((var60 & 0xFF) > 3) {
                                                um_h_330(var60, var191, 0, var64);
                                            }
                                        }
                                    }
                                }
                            } else if (selectedEventCategory != 6) {
                                int var206 = laneWidth >> 1;
                                int var207 = var186 & 15;
                                drawBoostPad(var206 + var207 * laneWidth - roadHalfWidth, var23, (var186 & '\uf000') == 40960);
                            }
                        }
                    }

                    if (dynamicRoadObjects != null) {
                        for (byte var208 = 0; var208 < dynamicRoadObjects.length; var208 += 4) {
                            int var209 = dynamicRoadObjects[var208] & 65535;
                            int var210 = dynamicRoadObjects[var208] >>> 24;
                            int var211 = dynamicRoadObjects[var208] >> 16 & 0xFF;
                            int[] ints6;
                            if (var209 == var22
                                && (
                                        ints6 = RaceEffects.projectToScreen(
                                            var23, dynamicRoadObjects[var208 + 1], dynamicRoadObjects[var208 + 2], dynamicRoadObjects[var208 + 3]
                                        )
                                    )
                                    != null) {
                                switch (var210) {
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                        RaceEffects.um_a_89(var211, ints6[0], ints6[1], Math.min(ints6[2] << 1, 4096), 1);
                                        break;
                                    default:
                                        new StringBuffer().append("some added item to be draw. type:").append(var210);
                                }
                            }
                        }
                    }
                }
            }

            for (byte var213 = 0; var213 <= (var178 ? 11 : 0); var213 += 11) {
                var23 = var183 + var213;
                um_e_306(0, 0, DeviceConfig.screenWidth, u_ai_aN[var23]);
                int var214;
                if ((var213 == 0 || slotSegmentIndex[var23] != slotSegmentIndex[var23 - var213])
                    && Math.abs(var214 = u_ai_o[var23]) < u_i_cl
                    && var23 <= var213 + 10) {
                    RaceEntity[] var215 = u_aaok_a[var23];
                    short var216 = u_as_r[var23];

                    for (int var217 = 0; var217 < var216; var217++) {
                        var215[var217].um_a_65();
                    }
                }
            }
        }

        um_e_306(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        RaceEffects.um_g_316();
        RaceEffects.drawPopups();
        drawSpeedLines();
    }

    private static void maybeProjectRoadPoint(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        u_ai_aV[var0] = 0;
        u_ai_aM[var0] = 0;
        if (var7 >= 200) {
            if (var4 < 200) {
                var3 += (var6 - var3) * (200 - var4) / (var7 - var4);
                var5 += (var8 - var5) * (200 - var4) / (var7 - var4);
                var4 = 200;
            }

            var6 = maybeCameraPresetParam;
            var6 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var4;
            var5 = maybeCameraPreset - GameEngine.fixedToInt(var5 * var6);
            var4 = screenCenterX + GameEngine.fixedToInt(var3 * var6);
            if ((var3 = GameEngine.fixedToInt((roadHalfWidth << 1) * var6)) < 25) {
                var4 += var3 - 25 >> 1;
                var3 = 25;
            } else if (var3 > 1200) {
                var3 -= 1200;
                var4 += (var3 >> 1) + var3 * cameraLateral / (roadHalfWidth << 1);
                var3 = 1200;
            }

            u_ai_aT[var0] = var4;
            u_ai_aU[var0] = var5;
            u_ai_aV[var0] = var3;
        }

        if (var7 >= 200) {
            if ((var4 = var1 - convertFixedPointBits(var2, DeviceConfig.fixedPointShift, 10)) < 10) {
                var4 = 10;
            }

            var1 = maybeCameraPresetParam;
            u_ai_aQ[var0] = Math.abs((maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var4);
            if (var4 < 200) {
                var4 = 200;
            }

            int maybeCameraPresetParam2 = maybeCameraPresetParam;
            u_ai_aM[var0] = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var4;
        }
    }

    private static void um_a_191(boolean param0, int var1, int var2, int var3, int var4, int var5) { int var0 = param0 ? 1 : 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = var1;
        int var10 = var2;
        int var11 = segmentSlope[var1] - cameraPitch;
        int var12 = var3;
        int var13 = var4;
        int var14 = var5;
        if (((var0) != 0)) {
            u_z_G = false;

            for (int var15 = 0; var15 < 10; var15++) {
                int var16;
                if ((var16 = var1 - var15) < 0) {
                    var16 += segmentCount;
                }

                int var17;
                if ((var17 = um_C_8(var16)) != -1) {
                    u_z_G = true;
                    int var18 = var17;
                    u_z_H = var16 == maybeBranchTableA[var18 + 2];
                    var18 = var17;
                    um_a_98(var3, var4, var5, var2, var1, maybeBranchTableA[var18], cameraPitch, u_z_H);
                    int var19;
                    if (u_z_H) {
                        var18 = var17;
                        var19 = maybeBranchTableA[var18 + 3] + var15;
                    } else {
                        var18 = var17;
                        var19 = maybeBranchTableA[var18 + 2] + var15;
                    }

                    int var20 = var19;
                    var18 = var17;
                    um_a_98(u_i_ci, u_i_cj, u_i_ck, u_i_ch, maybeBranchTableA[var18], var20, cameraPitch, !u_z_H);
                    u_i_cg = var20;
                    if (!u_z_H) {
                        var9 = u_i_cg;
                        var10 = u_i_ch;
                        var11 = segmentSlope[var9] - cameraPitch;
                        var12 = u_i_ci;
                        var13 = u_i_cj;
                        var14 = u_i_ck;
                        u_i_cg = var1;
                        u_i_ch = var2;
                        u_i_ci = var3;
                        u_i_cj = var4;
                        u_i_ck = var5;
                    }
                    break;
                }
            }
        }

        int var21 = GameEngine.fixedToInt(playerRacer.segmentProgress * GameEngine.cos(var11 - GameEngine.ANGLE_90));
        if (playerRacer.segmentIndex != cameraSegment) {
            var21 += GameEngine.fixedToInt(GameEngine.cos(segmentSlope[cameraSegment] - cameraPitch - GameEngine.ANGLE_90) << 10);
        }

        var14 -= var21 + maybeSmoothedPlayerValue;
        int var22 = 0;

        int var23;
        for (var21 = var23 = ((var0) != 0) ? 0 : 11; var21 < var23 + 10; var21++) {
            u_as_r[var21] = 0;
            u_ai_o[var21] = var10;
            int var24 = -GameEngine.cos(var10 - GameEngine.ANGLE_90);
            var22 = GameEngine.cos(var11);
            var11 = GameEngine.cos(var11 - GameEngine.ANGLE_90);
            slotSegmentIndex[var21] = var9;
            slotCameraX[var21] = var12;
            slotCameraDepth[var21] = var13;
            maybeSlotCameraY[var21] = var14;
            slotDirX[var21] = var24;
            slotDirZ[var21] = var22;
            slotDirY[var21] = var11;
            int var25 = var12 - roadHalfWidth;
            int var26 = var13;
            int var27 = var14;
            var12 += convertFixedPointBits(var24, DeviceConfig.fixedPointShift, 10);
            var13 += convertFixedPointBits(var22, DeviceConfig.fixedPointShift, 10);
            var14 += convertFixedPointBits(var11, DeviceConfig.fixedPointShift, 10);
            var6 = var12 - roadHalfWidth;
            var7 = var13;
            var8 = var14;
            maybeProjectRoadPoint(var21, var13, var22, var25, var26, var27, var6, var7, var8);
            if ((var25 = um_f_309(var9)) != -1) {
                if (((var0) != 0)) {
                    u_z_G = true;
                    u_i_cg = var1;
                    u_i_ch = var2;
                    u_i_ci = var3;
                    u_i_cj = var4;
                    u_i_ck = var5;
                }

                if (((var0) != 0)) {
                    var27 = var25;
                    var9 = maybeBranchTableA[var27 + 2];
                } else {
                    var27 = var25;
                    var9 = maybeBranchTableA[var27 + 3];
                }

                var9--;
            } else if ((var11 = um_g_317(var9)) != -1) {
                if ((var0 != 0) && var21 + 1 < 10) {
                    u_z_G = true;
                    var27 = var11;
                    u_z_H = var9 == maybeBranchTableB[var27];
                    u_i_cf = var21;
                    var27 = var11;
                    um_a_98(var3, var4, var5, var2, var1, maybeBranchTableB[var27 + 2], cameraPitch, u_z_H);
                    int var28;
                    if (u_z_H) {
                        var27 = var11;
                        var28 = maybeBranchTableB[var27 + 1] - var21;
                    } else {
                        var27 = var11;
                        var28 = maybeBranchTableB[var27] - var21;
                    }

                    var26 = var28;
                    var27 = var11;
                    um_a_98(u_i_ci, u_i_cj, u_i_ck, u_i_ch, maybeBranchTableB[var27 + 2], var26, cameraPitch, !u_z_H);
                    u_i_cg = var26;
                }

                var27 = var11;
                var9 = maybeBranchTableB[var27 + 2];
                var9--;
            }

            var9 = nextSegment(var9);
            var10 += segmentCurve[var9];
            var11 = segmentSlope[var9] - cameraPitch;
        }

        u_ai_aV[var21] = 0;
        u_ai_aM[var21] = 0;
        if (var7 >= 200 && var22 > 0) {
            var0 = maybeCameraPresetParam;
            var3 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var7;
            var1 = maybeCameraPreset - GameEngine.fixedToInt(var8 * var3);
            var0 = screenCenterX + GameEngine.fixedToInt(var6 * var3);
            var2 = GameEngine.fixedToInt((roadHalfWidth << 1) * var3);
            slotCameraX[var21] = var12;
            slotCameraDepth[var21] = var13;
            maybeSlotCameraY[var21] = var14;
            if (var2 < 25) {
                var0 += var2 - 25 >> 1;
                var2 = 25;
            }

            u_ai_aT[var21] = var0;
            u_ai_aU[var21] = var1;
            u_ai_aV[var21] = var2;
            u_ai_aM[var21] = var3;
        }
    }

    private static void um_a_98(int var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
        u_i_ci = var0;
        u_i_cj = var1;
        u_i_ck = var2;
        u_i_cg = var4;
        u_i_ch = var3;
        if (var4 <= var5) {
            if (var4 < var5) {
                while (var4 < var5) {
                    var0 = um_f_309(var4);
                    var1 = um_g_317(var4);
                    if (var0 != -1) {
                        int var8;
                        if (var7) {
                            var0 = var0;
                            var8 = maybeBranchTableA[var0 + 2];
                        } else {
                            var0 = var0;
                            var8 = maybeBranchTableA[var0 + 3];
                        }

                        var4 = var8;
                    } else if (var1 != -1) {
                        int var9;
                        if (var7) {
                            var0 = var1;
                            var9 = maybeBranchTableB[var0 + 2];
                        } else {
                            var1 = var1;
                            var9 = maybeBranchTableB[var1 + 3];
                        }

                        var4 = var9;
                    } else {
                        var4++;
                    }

                    var0 = segmentSlope[var4] - var6;
                    u_i_ch = u_i_ch + segmentCurve[var4];
                    var1 = u_i_ch;
                    u_i_ci = u_i_ci - convertFixedPointBits(GameEngine.cos(u_i_ch - GameEngine.ANGLE_90), DeviceConfig.fixedPointShift, 10);
                    u_i_cj = u_i_cj + convertFixedPointBits(GameEngine.cos(var0), DeviceConfig.fixedPointShift, 10);
                    u_i_ck = u_i_ck + convertFixedPointBits(GameEngine.cos(var0 - GameEngine.ANGLE_90), DeviceConfig.fixedPointShift, 10);
                }
            }
        } else {
            while (var4 > var5) {
                int var10;
                label76: {
                    var0 = um_C_8(var4);
                    var1 = var4;
                    if (maybeBranchTableB != null) {
                        for (byte var11 = 0; var11 < maybeBranchTableB.length; var11 += 4) {
                            if (maybeBranchTableB[var11 + 2] == var1 || maybeBranchTableB[var11 + 3] == var1) {
                                var10 = var11;
                                break label76;
                            }
                        }
                    }

                    var10 = -1;
                }

                int var12 = var10;
                if (var0 != -1) {
                    if (var7) {
                        var0 = var0;
                        var10 = maybeBranchTableA[var0];
                    } else {
                        var12 = var0;
                        var10 = (byte)(maybeBranchTableA[var12 + 1]);
                    }

                    var4 = var10;
                } else if (var12 != -1) {
                    if (var7) {
                        byte var13 = (byte)var12;
                        var10 = (byte)(maybeBranchTableB[var13]);
                    } else {
                        byte var14 = (byte)var12;
                        var10 = (byte)(maybeBranchTableB[var14 + 1]);
                    }

                    var4 = var10;
                } else {
                    var4--;
                }

                var0 = segmentSlope[var4] - var6;
                u_i_ch = u_i_ch - segmentCurve[var4];
                var12 = u_i_ch;
                u_i_ci = u_i_ci + convertFixedPointBits(GameEngine.cos(u_i_ch - GameEngine.ANGLE_90), DeviceConfig.fixedPointShift, 10);
                u_i_cj = u_i_cj - convertFixedPointBits(GameEngine.cos(var0), DeviceConfig.fixedPointShift, 10);
                u_i_ck = u_i_ck - convertFixedPointBits(GameEngine.cos(var0 - GameEngine.ANGLE_90), DeviceConfig.fixedPointShift, 10);
            }
        }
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

    static int um_f_309(int var0) {
        if (maybeBranchTableA == null) {
            return -1;
        }

        for (byte var1 = 0; var1 < maybeBranchTableA.length; var1 += 4) {
            if (maybeBranchTableA[var1] == var0 || maybeBranchTableA[var1 + 1] == var0) {
                return var1;
            }
        }

        return -1;
    }

    private static int um_C_8(int var0) {
        if (maybeBranchTableA == null) {
            return -1;
        }

        for (byte var1 = 0; var1 < maybeBranchTableA.length; var1 += 4) {
            if (maybeBranchTableA[var1 + 2] == var0 || maybeBranchTableA[var1 + 3] == var0) {
                return var1;
            }
        }

        return -1;
    }

    static int um_g_317(int var0) {
        if (maybeBranchTableB == null) {
            return -1;
        }

        for (byte var1 = 0; var1 < maybeBranchTableB.length; var1 += 4) {
            if (maybeBranchTableB[var1] == var0 || maybeBranchTableB[var1 + 1] == var0) {
                return var1;
            }
        }

        return -1;
    }

    static int um_h_325(int var0) {
        return maybeBranchTableA[var0 + 2];
    }

    static int km_g_601(int var0) {
        return maybeBranchTableA[var0 + 3];
    }

    static int um_j_340(int var0) {
        return maybeBranchTableB[var0];
    }

    static int km_i_625(int var0) {
        return maybeBranchTableB[var0 + 1];
    }

    static int um_l_354(int var0) {
        return maybeBranchTableB[var0 + 2];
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
                    short var4 = u_as_r[var2];
                    RaceEntity[] var5 = u_aaok_a[var2];
                    int var6 = 0;
                    if (var4 < var5.length) {
                        while (var6 < var4 && var5[var6].segmentProgress >= racer.segmentProgress) {
                            var6++;
                        }

                        for (int var7 = var4; var7 > var6; var7--) {
                            var5[var7] = var5[var7 - 1];
                        }

                        var5[var6] = racer;
                        u_as_r[var2]++;
                    }
                }
            }
        }
    }

    private static void um_f_313(int var0, int var1) {
        int var2 = var0 - u_i_fa;
        int var3 = var1 - u_i_fb;
        int var4 = var2;
        GameEngine.graphics.translate(var4, var3);
        u_i_fa = var0;
        u_i_fb = var1;
    }

    private static void um_e_306(int var0, int var1, int var2, int var3) {
        int var4 = 0 - u_i_fa;
        var1 -= u_i_fb;
        var0 = var4;
        GameEngine.um_b_255(GameEngine.graphics, var0, var1, var2, var3);
    }

    private static void fillRectClipped(int var0, int var1, int var2, int var3) {
        int var4;
        int var5 = (var4 = GameEngine.um_a_164(GameEngine.graphics)) + GameEngine.um_c_276(GameEngine.graphics);
        int var6;
        int var7 = (var6 = GameEngine.um_b_253(GameEngine.graphics)) + GameEngine.um_d_295(GameEngine.graphics);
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
            GameEngine.um_c_278(GameEngine.graphics, var0, var1, var2, var3);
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
        if (u_i_dZ != 2) {
            if (playerRacer.boostTimer > 0) {
                int var0 = u_i_fe - 2;
                int var1 = u_i_ff - 2;
                int var2 = var0;
                int var3 = 1;
                int var4 = 1;
                int var5 = 1 - u_i_fa;
                var3 -= u_i_fb;
                var4 = var5;
                GameEngine.um_a_167(GameEngine.graphics, var4, var3, var2, var1);

                for (int var6 = 0; var6 < 10; var6++) {
                    int var7;
                    if ((((var7 = (((var6 % 2 == 1) ? 1 : 0) == 0) ? 1 : 0)) != 0) || playerRacer.driftDirection != 0) {
                        var2 = GameEngine.cos(u_aai_h[var6][0] - GameEngine.ANGLE_90) << 4;
                        var1 = GameEngine.cos(u_aai_h[var6][0]) << 4;
                        int var8 = (60 + u_aai_h[var6][1]) / 10;
                        if (u_aai_h[var6][0] >= 624 && u_aai_h[var6][0] <= 1416) {
                            var7 = playerRacer.driftDirection != 0 && (var7 != 0) ? 16740864 : 13683912;
                            GameEngine.graphics.setColor(var7);
                        } else {
                            var7 = playerRacer.driftDirection != 0 && ((var7) != 0) ? 16733184 : 16777215;
                            GameEngine.graphics.setColor(var7);
                        }

                        GameEngine.um_c_272(
                            120 + GameEngine.fixedToInt(var2 * 20),
                            170 + GameEngine.fixedToInt(var1 * 20),
                            120 - u_i_cm + GameEngine.fixedToInt(var2 * var8),
                            170 + GameEngine.fixedToInt(var1 * var8)
                        );
                    }
                }

                um_e_306(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            }
        }
    }

    private static void randomizeSpeedLines() {
        for (int var0 = 0; var0 < 10; var0++) {
            u_aai_h[var0][0] = GameEngine.randomRange(0, GameEngine.ANGLE_FULL_CIRCLE);
            u_aai_h[var0][1] = GameEngine.randomRange(0, 50);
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
        fillTriangleClipped(var8, var5, var12, var10, var13, var10);
        fillTriangleClipped(var8, var5, var13, var10, var9, var5);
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
                fillTriangleClipped(var8, var5, var12, var10, var13, var10);
                fillTriangleClipped(var8, var5, var13, var10, var9, var5);
                var8 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam2);
                var9 = screenCenterX + GameEngine.fixedToInt((var3 - (var6 >> 1)) * maybeCameraPresetParam2);
                var12 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam3);
                var13 = screenCenterX + GameEngine.fixedToInt((var3 - (var6 >> 1)) * maybeCameraPresetParam3);
                fillTriangleClipped(var8, var5, var12, var10, var13, var10);
                fillTriangleClipped(var8, var5, var13, var10, var9, var5);
            }
        }
    }

    private static void loadDriverStats() {
        if (u_aai_i == null) {
            int var0;
            u_aai_i = new int[var0 = um_h_323()][24];
            u_aaai_c = new int[var0][2][];

            try {
                GameEngine.um_a_149("/3");

                for (int var1 = 0; var1 < var0; var1++) {
                    GameEngine.um_z_401(var1);
                    u_aai_i[var1][1] = GameEngine.readByte() & 0xFF;
                    u_aai_i[var1][2] = GameEngine.readByte() & 0xFF;
                    u_aai_i[var1][3] = GameEngine.readByte() & 0xFF;
                    u_aai_i[var1][4] = GameEngine.readByte() & 0xFF;
                    u_aai_i[var1][5] = GameEngine.readShortLE();
                    u_aai_i[var1][6] = GameEngine.readShortLE();
                    u_aai_i[var1][0] = kmhToFixedMetersPerSecond(GameEngine.readShortLE());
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

                    u_aai_i[var1][7] = GameEngine.readShortLE() << DeviceConfig.fixedPointShift;
                    int[] ints = u_aai_i[var1];
                    int var6 = GameEngine.readShortLE();
                    byte var7 = 8;
                    ints[8] = convertFixedPointBits(var6, 8, DeviceConfig.fixedPointShift);
                    u_aai_i[var1][9] = (GameEngine.readByte() & 0xFF) * GameEngine.ANGLE_FULL_CIRCLE / 360;
                    u_aai_i[var1][10] = GameEngine.readShortLE();
                    u_aai_i[var1][11] = GameEngine.readByte() & 0xFF;

                    for (int var8 = 0; var8 < 11; var8++) {
                        u_aai_i[var1][var8 + 12] = GameEngine.readByte() & 0xFF;
                    }

                    u_aai_i[var1][23] = (GameEngine.readByte() & 0xFF) * 10;
                }

                GameEngine.closePackStream();
                return;
            } catch (Exception e) {
            }
        }
    }

    static final void applyDriverStats(int var0, RaceEntity racer) {
        if (u_aai_i == null) {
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

        racer.baseDeceleration = u_aai_i[var0][7];
        racer.baseSteeringRate = u_aai_i[var0][9];
        racer.mass = u_aai_i[var0][10];
        racer.driftMinSpeed = RacerTuning.DRIFT_MIN_SPEED;
        racer.hitboxWidths = new int[12];

        for (int var5 = 0; var5 < 12; var5++) {
            racer.hitboxWidths[var5] = u_aai_i[var0][var5 + 12];
        }

        racer.um_a_89(0, 0, 0, 0, 0);
    }

    private static int getDriverSpriteId(int var0) {
        return u_aai_i[getDriverField(var0, 0)][1];
    }

    private static int getDriverSecondarySpriteId(int var0) {
        return u_aai_i[getDriverField(var0, 0)][2];
    }

    private static int getDriverPortraitSpriteId(int var0) {
        return u_aai_i[getDriverField(var0, 0)][3];
    }

    private static int getDriverNameTextId(int var0) {
        return u_aai_i[getDriverField(var0, 0)][5];
    }

    private static int getCharacterTypeForSprite(int var0) {
        switch (var0) {
            case 38:
                return 0;
            case 39:
            case 41:
            case 43:
            case 45:
            case 47:
            default:
                return 0;
            case 40:
                return 1;
            case 42:
                return 5;
            case 44:
                return 2;
            case 46:
                return 4;
            case 48:
                return 3;
        }
    }

    static RaceEntity um_a_72(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (racers[var1].racerId == var0) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void um_D_10() {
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

    private static void um_E_13() {
        if (u_ai_aj != null) {
            u_ai_aj = null;
        }

        u_ai_aj = new int[10];

        for (int var0 = 0; var0 < u_ai_aj.length; var0++) {
            u_ai_aj[var0] = -1;
        }

        u_ai_aj[0] = u_i_bw;
        u_i_cn = 1;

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
                if (um_L_35(raceTrackSlot[var11]) != -1) {
                    for (int var12 = 0; var12 < var6; var12++) {
                        var4 = getDriverField(var12 + var7, 8);
                        var11 = 0;
                        if (var4 == um_L_35(raceTrackSlot[var11])) {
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

                for (int var15 = 0; var15 < u_ai_aj.length; var15++) {
                    if (u_ai_aj[var15] == var13) {
                        var14 = true;
                        break;
                    }
                }

                if (!var14) {
                    u_ai_aj[u_i_cn] = var13;
                    u_i_cn++;
                    var4 = var13;
                } else {
                    var4 = -1;
                }

                var2 = var4;
                racers[var1].u_i_I = var2;
            } while (racers[var1].u_i_I == -1);

            racers[var1].spriteId = getDriverSpriteId(var2);
            racers[var1].maybeSecondarySpriteId = getDriverSecondarySpriteId(var2);
            racers[var1].driverName = GameEngine.um_b_227(getDriverNameTextId(var2));
            racers[var1].characterType = getCharacterTypeForSprite(racers[var1].spriteId);
            racers[var1].initAsAiRacer(var1);
            if (selectedEventCategory == 6) {
                racers[var1].isActive = false;
            }
        }
    }

    private static void um_F_16() {
        playerRacer.paletteIndex = 0;
        menuSprites[playerSpriteId].um_a_73(0);
        menuSprites[playerSpriteId].um_a_83(0, 1, 127);
        playerRacer.allStarAnimFrameCount = menuSprites[playerSpriteId].um_a_68(3);
        playerRacer.allStarLoopFrames = 1;

        for (int var0 = 0; var0 < 10; var0++) {
            UCls_s.um_a_82(playerSpriteId, var0, 3);
        }

        UCls_s.um_b_235(playerSpriteId, 4, 3);

        for (int var1 = 43; var1 <= 48; var1++) {
            UCls_s.um_a_82(playerSpriteId, var1, 3);
        }

        UCls_s.um_a_82(playerSpriteId, 23, 3);
        UCls_s.um_b_235(playerSpriteId, 2, 3);
        UCls_s.um_b_235(playerSpriteId, 5, 3);
        RaceEntity.u_od_a = menuSprites[playerSpriteId];
        RaceEntity.u_od_b = menuSprites[49];
        RaceEntity.u_i_E = menuSprites[playerSpriteId].um_a_68(2);
        RaceEntity.u_od_c = menuSprites[54];
        RaceEntity.u_oj_g = new AlphaSpriteAnimator(playerSpriteId, 2, RacerTuning.WALL_CRASH_TIME, 1, false);
        RaceEntity.u_oj_h = new AlphaSpriteAnimator(50, 0, RacerTuning.WALL_CRASH_TIME, 1, false);
    }

    private static void setupAiKartSprites() {
        for (int var0 = 0; var0 < racers.length; var0++) {
            int var1 = racers[var0].spriteId;
            if (racers[var0].spriteId != playerSpriteId) {
                racers[var0].paletteIndex = 0;
                racers[var0].allStarAnimFrameCount = menuSprites[var1].um_a_68(3);
                racers[var0].allStarLoopFrames = 1;
                menuSprites[racers[var0].spriteId].um_a_83(0, 1, 127);
                UCls_s.um_a_82(var1, 5, 3);
                UCls_s.um_a_82(var1, 2, 3);
            }
        }

        for (int i = 0; i < um_h_323(); i++) {
            int var3;
            if ((var3 = getDriverSpriteId(i)) != playerSpriteId) {
                unloadMenuSprite(var3);
            }
        }
    }

    private static void setupProjectileSprites() {
        for (int var0 = 0; var0 < u_ai_ai.length; var0++) {
            int var1 = menuSprites[u_ai_ai[var0]].um_a_64();

            for (int var2 = 0; var2 < var1; var2++) {
                UCls_s.um_a_82(u_ai_ai[var0], var2, 3);
            }
        }

        for (int var3 = 0; var3 < u_ai_ai.length; var3++) {
            unloadMenuSprite(u_ai_ai[var3]);
        }
    }

    private static void um_I_25() {
        requireMenuSprite(playerSpriteId);
        requireMenuSprite(49);
        requireMenuSprite(54);
        requireMenuSprite(30);
        requireMenuSprite(31);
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
        requireMenuSprite(53);
        requireMenuSprite(28);

        for (int var0 = 0; var0 < u_ai_ai.length; var0++) {
            requireMenuSprite(u_ai_ai[var0]);
        }

        byte var1 = 0;
        if (raceEventType[var1] == 4) {
            requireMenuSprite(36);
        }

        for (int i = 0; i < um_h_323(); i++) {
            requireMenuSpriteWith(getDriverSpriteId(i), 1, false, false);
        }

        if (u_i_dZ == 2) {
            requireMenuSprite(56);
            requireMenuSprite(57);
        }

        requireMenuSprite(58);
    }

    private static void releaseResultPicture(SoundManager var0) {
        if (var0 != null) {
            if (var0.sprite != null) {
                var0.sprite.um_a_65();
            }

            var0.sprite = null;
        }
    }

    private static void um_c_279(boolean param0) { int var0 = param0 ? 1 : 0;
        switch (u_i_be) {
            case 0:
                if (((var0) != 0)) {
                    um_d_297(false);
                } else {
                    u_aaai_e = null;
                    unloadMenuSprite(1);
                    unloadMenuSprite(2);
                    unloadMenuSprite(10);
                    unloadMenuSprite(59);

                    for (int i = 0; i < um_h_323(); i++) {
                        if ((var0 = ((getDriverSpriteId(i)))) >= 0) {
                            unloadMenuSprite(var0);
                        }

                        int var2;
                        if ((var2 = getDriverPortraitSpriteId(i)) >= 0 && i != u_i_bO) {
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
                    GameEngine.um_a_149("/7");
                    byte[] bytes = GameEngine.um_a_75(var4);
                    GameEngine.closePackStream();
                    DataInputStream in;
                    u_as_j = new short[(u_i_dO = (in = new DataInputStream(new ByteArrayInputStream(bytes))).readShort()) * 3];

                    for (int var7 = 0; var7 < u_i_dO; var7++) {
                        u_as_j[var7 * 3] = in.readShort();
                        u_as_j[var7 * 3 + 1] = in.readByte();
                        u_as_j[var7 * 3 + 2] = in.readByte();
                    }
                } catch (Exception e) {
                    new StringBuffer().append("loadMiniMap: ").append(e);
                }

                u_ai_p = AnimatedSprite.u_ai_a;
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
                    u_ai_o = new int[22];
                    slotDirX = new int[22];
                    slotDirZ = new int[22];
                    slotDirY = new int[22];
                    u_ai_aM = new int[22];
                    u_ai_aN = new int[22];
                    u_ai_aO = new int[22];
                    u_ai_aP = new int[22];
                    u_as_r = new short[22];
                    u_aaok_a = new RaceEntity[22][10];
                    u_ai_aT = new int[22];
                    u_ai_aU = new int[22];
                    u_ai_aV = new int[22];
                    u_ai_aQ = new int[22];
                    u_ai_aR = new int[22];
                    u_ai_aS = new int[22];
                    u_ai_bb = new int[4];
                    return;
                }
                break;
            case 6:
                byte var9 = 0;
                um_H_24(raceTrackIndex[var9]);
                engineClassPercent = 70 + 15 * u_as_a[18];
                if (selectedEventCategory == 6) {
                    engineClassPercent = 70;
                    return;
                }
                break;
            case 7:
                GameEngine.um_a_149("/9");
                if (menuSprites[3] == null) {
                    menuSprites[3] = loadSpriteImpl(3, 1, 255, false, false);
                }

                if (u_i_eA >= 0) {
                    um_a_124(u_i_eA, false);
                }

                if (u_i_eH >= 0) {
                    um_a_124(u_i_eH, false);
                }

                GameEngine.closePackStream();
                u_i_eO = k_ai_al[5];
                k_i_dG = k_ai_al[7];
                k_i_dH = k_ai_al[9];
                if (u_i_eA >= 0) {
                    menuSprites[u_i_eA].um_a_73(0);
                    menuSprites[u_i_eA].um_a_85(0, 0, -1, -1);
                    menuSprites[u_i_eA].um_b_224();
                    u_i_eF = menuSprites[u_i_eA].um_f_309(0);
                    menuSprites[u_i_eA].um_g_317(0);
                } else {
                    u_i_eF = DeviceConfig.screenWidth << 1;
                }

                var0 = (u_i_eF);
                u_i_eG = (u_i_eF << DeviceConfig.fixedPointShift) / 360;
                u_i_eN = (u_i_eM = DeviceConfig.screenWidth << 1) << DeviceConfig.fixedPointShift;
                if (u_i_eH >= 0) {
                    menuSprites[u_i_eH].um_a_85(0, 0, -1, -1);
                    menuSprites[u_i_eH].um_b_224();
                }

                k_aaimage_a = new Image[k_as_j.length][72];
                k_aimage_c = new Image[k_as_j.length];
                GameEngine.um_a_149("/10");
                u_i_bf = 0;
                return;
            case 8:
                if (u_aimage_a == null) {
                    u_aimage_a = new Image[3];
                }

                if (u_aai_j == null) {
                    u_aai_j = new int[3][];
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
                    u_i_cA = k_aimage_c[var11].getWidth();
                    u_i_cB = k_aimage_c[var11].getHeight();
                    if (k_ai_am == null || k_ai_am.length != u_i_cA * u_i_cB) {
                        k_ai_am = null;
                        k_ai_am = new int[u_i_cA * u_i_cB];
                    }

                    getImageRgb(k_aimage_c[var11], k_ai_am, 0, u_i_cA, 0, 0, u_i_cA, u_i_cB);
                    k_aimage_c[var11] = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    var0 = 0;
                    int var12 = 0;
                    if (u_i_dZ == 2) {
                        var12 = (u_i_dY - 50 << 7) / 100;
                        var0 = 1052693;
                    }

                    um_a_214(k_ai_am, k_aaimage_a[var11], 25, 600, k_ai_al[3], k_ai_al[4], k_ai_al[2], var0, var12);
                }

                if (u_i_bf < k_as_j.length) {
                    u_i_be--;
                    return;
                }

                u_i_bf = 0;
                return;
            case 11:
                k_as_k = new short[72];

                for (int var13 = 0; var13 < 72; var13++) {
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
                GameEngine.um_j_339();
                GameEngine.um_a_152(u_str_k, 2);
                GameEngine.closePackStream();
                if (!u_z_z || u_i_bJ == 0) {
                    GameEngine.um_a_149("/3");
                    um_D_10();
                    (playerRacer = new RaceEntity(0)).u_i_I = getDriverField(u_i_bw, 0);
                    applyDriverStats(playerRacer.u_i_I, playerRacer);
                    playerSpriteId = getDriverSpriteId(u_i_bw);
                    playerSecondarySpriteId = getDriverSecondarySpriteId(u_i_bw);
                    playerRacer.spriteId = playerSpriteId;
                    playerRacer.maybeSecondarySpriteId = playerSecondarySpriteId;
                    playerRacer.driverName = GameEngine.um_b_227(getDriverNameTextId(u_i_bw));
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

                return;
            case 13:
                if (!u_z_z || u_i_bJ == 0) {
                    um_E_13();
                }

                GameEngine.closePackStream();
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 14:
                GameEngine.um_j_339();
                GameEngine.um_a_152(u_str_k, 3);
                GameEngine.closePackStream();
                return;
            case 15:
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 16:
                um_I_25();
                GameEngine.um_a_149("/9");
                return;
            case 17:
                while (u_i_bf < 62 && !u_az_a[u_i_bf]) {
                    u_i_bf++;
                    u_i_bi++;
                }

                if (u_i_bf < 62) {
                    um_a_124(u_i_bf, false);
                    u_az_a[u_i_bf] = false;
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
                int var15 = u_i_be;
                switch (u_i_be) {
                    case 19:
                        UCls_s.um_a_79(61, 22);
                        AnimatedSprite sprite;
                        (sprite = menuSprites[61]).um_a_82(0, 0, -1);
                        AnimatedSprite sprite2;
                        (sprite2 = menuSprites[61]).um_a_82(0, 1, -1);
                        AnimatedSprite sprite3;
                        (sprite3 = menuSprites[61]).um_a_82(0, 2, -1);
                        AnimatedSprite sprite4;
                        (sprite4 = menuSprites[61]).um_a_82(0, 3, -1);
                        AnimatedSprite sprite5;
                        (sprite5 = menuSprites[61]).um_a_82(0, 4, -1);
                        AnimatedSprite sprite6;
                        (sprite6 = menuSprites[61]).um_a_82(0, 5, -1);
                        return;
                    case 20:
                        prepareMenuSprite(13);
                        prepareMenuSprite(11);
                        if (selectedEventCategory != 6) {
                            return;
                        }

                        prepareMenuSprite(12);
                        return;
                    case 21:
                        prepareMenuSprite(49);
                        return;
                    case 22:
                        menuSprites[31].um_a_79(0, 187);
                        return;
                    case 23:
                        if (u_i_dZ == 2) {
                            menuSprites[56].um_b_232(0, 1);
                            menuSprites[57].um_b_232(0, 1);
                            prepareMenuSprite(56);
                            prepareMenuSprite(57);
                        }

                        menuSprites[58].um_b_232(0, 1);
                        prepareMenuSprite(58);
                        return;
                    case 24:
                    case 25:
                    case 26:
                    default:
                        return;
                }
            case 27:
                u_od_a = menuSprites[61];
                return;
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
                RaceEffects.preloadStageSprites(u_i_be);
                return;
            case 34:
                var0 = (byte)0;
                um_U_58(raceTrackIndex[var0]);
                return;
            case 35:
                UCls_s.um_b_235(24, 0, 4);
                unloadMenuSprite(24);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                menuSprites[29].paletteCount = 1;
                UCls_l.um_b_235(29, 0, 4);
                UCls_s.um_b_235(29, 3, 4);
                UCls_s.um_b_235(29, 1, 4);
                UCls_s.um_b_235(29, 2, 4);
                UCls_l.um_b_235(26, 0, 4);
                unloadMenuSprite(26);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                UCls_l.um_b_235(30, 7, 4);
                UCls_l.um_b_235(30, 3, 4);
                UCls_s.um_b_235(30, 6, 4);
                UCls_l.um_a_82(30, 19, 4);
                UCls_s.um_b_235(30, 0, 4);
                UCls_s.um_b_235(30, 1, 4);
                UCls_s.um_b_235(30, 8, 4);
                UCls_s.um_b_235(30, 2, 4);
                unloadMenuSprite(30);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                UCls_s.um_b_235(31, 0, 4);
                UCls_s.um_b_235(31, 1, 4);
                unloadMenuSprite(31);
                UCls_s.um_b_235(27, 0, 4);
                unloadMenuSprite(27);
                UCls_s.um_b_235(32, 0, 4);
                unloadMenuSprite(32);
                UCls_s.um_b_235(53, 0, 4);
                UCls_s.um_b_235(53, 1, 4);
                UCls_s.um_b_235(53, 2, 4);
                unloadMenuSprite(53);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 36:
                UCls_s.um_a_79(28, 0);
                UCls_s.um_a_79(28, 1);
                UCls_s.um_a_79(28, 2);
                unloadMenuSprite(28);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                for (int var22 = 0; var22 < racers.length; var22++) {
                    racers[var22].u_oj_a = new AlphaSpriteAnimator(false);
                    racers[var22].u_oj_d = new AlphaSpriteAnimator(false);
                    racers[var22].u_oj_e = new AlphaSpriteAnimator(false);
                    racers[var22].u_oj_c = new AlphaSpriteAnimator(false);
                    racers[var22].u_oj_b = new AlphaSpriteAnimator(false);
                    racers[var22].u_og_a = new UCls_g(false);
                    racers[var22].u_oj_f = new AlphaSpriteAnimator(false);
                }

                UCls_l.um_a_82(25, 21, 3);
                return;
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            default:
                break;
            case 43:
                return;
            case 44:
                setupAiKartSprites();
                return;
            case 45:
                setupProjectileSprites();
                return;
            case 46:
                um_F_16();
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 47:
                u_i_bf = 0;
                GameEngine.um_a_149("/12");
                return;
            case 48:
                um_ae_221();
                return;
            case 49:
                prepareRaceSprites();
                return;
            case 50:
                for (int var23 = 0; var23 < 92; var23++) {
                    int var24 = var23;
                    u_aod_b[var24] = null;
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 51:
                byte var25 = 0;
                switch (raceTrackSlot[var25]) {
                    case 0:
                        u_i_aA = 0;
                        return;
                    case 1:
                        u_i_aA = 1;
                        return;
                    case 2:
                    case 4:
                        u_i_aA = 2;
                        return;
                    case 3:
                    case 5:
                        u_i_aA = 3;
                    default:
                        return;
                }
            case 52:
                return;
            case 53:
                return;
            case 54:
                GameEngine.atan2(100, 0);
                u_i_W = 0;
                if (u_i_dZ == 2) {
                    um_ac_219();
                    return;
                }
                break;
            case 55:
                isRaceLoaded = false;
        }
    }

    private static void um_d_297(boolean var0) {
        if (var0) {
            slotSegmentIndex = null;
            slotCameraX = null;
            slotCameraDepth = null;
            maybeSlotCameraY = null;
            u_ai_o = null;
            slotDirX = null;
            slotDirZ = null;
            slotDirY = null;
            u_ai_aM = null;
            u_ai_aN = null;
            u_ai_aO = null;
            u_ai_aP = null;
            u_as_r = null;
            u_aaok_a = null;
            u_ai_aT = null;
            u_ai_aU = null;
            u_ai_aV = null;
            u_ai_aQ = null;
            u_ai_aR = null;
            u_ai_aS = null;
            u_ai_bb = null;
            u_as_j = null;
        }

        u_od_a = null;
        RaceEntity.u_od_b = null;
        RaceEntity.u_od_a = null;
        RaceEntity.u_od_c = null;
        RaceEntity.u_oj_g = null;
        RaceEntity.u_oj_h = null;
        unloadMenuSprite(playerSpriteId);
        unloadMenuSprite(49);
        unloadMenuSprite(54);
        unloadMenuSprite(53);
        unloadMenuSprite(30);
        unloadMenuSprite(31);
        unloadMenuSprite(32);
        unloadMenuSprite(13);
        unloadMenuSprite(61);
        UCls_s.um_b_232(61, 22);
        unloadMenuSprite(11);
        unloadMenuSprite(12);
        unloadMenuSprite(14);
        unloadMenuSprite(25);
        unloadMenuSprite(29);
        unloadMenuSprite(24);
        unloadMenuSprite(26);
        unloadMenuSprite(27);
        unloadMenuSprite(28);

        for (int var1 = 0; var1 < u_ai_ai.length; var1++) {
            unloadMenuSprite(u_ai_ai[var1]);
        }

        unloadMenuSprite(56);
        unloadMenuSprite(57);
        unloadMenuSprite(58);
        releaseResultPicture(u_oz_a);
        releaseResultPicture(null);
        UCls_s.um_b_232(50, 0);
        UCls_s.um_b_232(50, 1);
        UCls_s.um_b_232(50, 2);
        UCls_s.um_b_232(50, 3);
        UCls_s.um_b_232(50, 4);
        UCls_s.um_b_232(50, 5);
        UCls_s.um_c_268(50, 0);
        RaceEffects.um_e_299();
        if (u_i_T >= 0) {
            UCls_s.um_c_268(24, u_i_T);
        }

        UCls_s.um_c_268(30, 0);
        if (u_az_c != null) {
            for (int var2 = 0; var2 < 92; var2++) {
                if (u_az_c[var2 << 2]) {
                    u_az_c[var2 << 2] = false;
                    if (u_az_c[(var2 << 2) + 1]) {
                        u_az_c[(var2 << 2) + 1] = false;
                        UCls_s.um_b_242(var2, 0, true);
                    } else {
                        u_az_c[(var2 << 2) + 1] = false;
                        UCls_s.um_a_109(var2, 0, true);
                    }
                }
            }
        }

        if (playerRacer != null) {
            for (int var3 = 0; var3 < 10; var3++) {
                UCls_s.um_b_232(playerSpriteId, var3);
            }

            for (int var4 = 43; var4 <= 48; var4++) {
                UCls_s.um_b_232(playerSpriteId, var4);
            }

            UCls_s.um_b_232(playerSpriteId, 23);
            UCls_s.um_c_268(playerSpriteId, 2);
            UCls_s.um_c_268(playerSpriteId, 5);
        }

        if (racers != null) {
            for (int var5 = 0; var5 < racers.length - 1; var5++) {
                if (racers[var5] != null) {
                    int var6 = racers[var5].spriteId;
                    UCls_s.um_b_232(racers[var5].spriteId, 5);
                    UCls_s.um_b_232(var6, 2);
                    UCls_s.um_b_232(var6, 13);
                    UCls_s.um_b_232(var6, 16);
                }
            }
        }

        UCls_s.um_c_268(24, 0);
        UCls_l.um_b_232(29, 0);
        UCls_s.um_c_268(29, 3);
        UCls_s.um_c_268(29, 1);
        UCls_s.um_c_268(29, 2);
        UCls_l.um_b_232(26, 0);
        UCls_l.um_b_232(30, 7);
        UCls_l.um_b_232(30, 3);
        UCls_s.um_c_268(30, 6);
        UCls_l.um_a_79(30, 19);
        UCls_s.um_c_268(30, 0);
        UCls_s.um_c_268(30, 1);
        UCls_s.um_c_268(30, 8);
        UCls_s.um_c_268(30, 2);
        UCls_s.um_c_268(31, 0);
        UCls_s.um_c_268(31, 1);
        UCls_s.um_c_268(27, 0);
        UCls_s.um_c_268(32, 0);
        UCls_s.um_c_268(53, 0);
        UCls_s.um_c_268(53, 1);
        UCls_s.um_c_268(53, 2);
        UCls_s.um_b_232(28, 0);
        UCls_s.um_b_232(28, 1);
        UCls_s.um_b_232(28, 2);
        UCls_l.um_a_79(25, 21);
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        UCls_s.um_a_65();
        UCls_l.um_a_65();
        UCls_s.um_a_189(false);
        UCls_s.um_b_224();
        UCls_l.um_a_189(true);
        UCls_l.um_b_224();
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

        if (u_i_eA >= 0) {
            unloadMenuSprite(u_i_eA);
        }

        if (u_i_eH >= 0) {
            unloadMenuSprite(u_i_eH);
        }

        k_ai_al = null;
        k_as_j = null;
        u_ai_aW = null;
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

        u_ai_aX = null;
        u_ab_r = null;
        if (u_aai_x != null) {
            for (int var12 = 0; var12 < u_aai_x.length; var12++) {
                u_aai_x[var12] = null;
            }

            u_aai_x = null;
        }

        u_ai_aY = null;
        u_ab_s = null;
        u_as_s = null;
        u_ai_be = null;
        segmentCurve = null;
        segmentSlope = null;
        segmentRoadFlags = null;
        u_as_k = null;
        trackLongTableA = null;
        trackLongPairTable = null;
        u_ai_aZ = null;
        u_ai_ba = null;
        u_ab_b = null;
        u_ab_v = null;
        segmentRoadsideImage = null;
        u_as_b = null;
        u_ab_t = null;
        u_ab_u = null;
        if (k_aas_e != null) {
            for (int var13 = 0; var13 < k_aas_e.length; var13++) {
                k_aas_e[var13] = null;
            }

            k_aas_e = null;
        }

        u_as_t = null;
        maybeBranchTableA = null;
        maybeBranchTableB = null;
        k_ai_am = null;
        k_aimage_c = null;
        u_aai_j = null;
        u_aimage_a = null;
        u_image_a = null;
        if (k_aaimage_a != null) {
            for (int var14 = 0; var14 < k_aaimage_a.length; var14++) {
                k_aaimage_a[var14] = null;
            }

            k_aaimage_a = null;
        }

        u_as_j = null;
        u_i_dO = 0;
        if (itemProjectiles != null) {
            for (int var15 = 0; var15 < itemProjectiles.length; var15++) {
                itemProjectiles[var15] = null;
            }

            itemProjectiles = null;
        }

        if (k_aas_e != null) {
            for (int var16 = 0; var16 < k_aas_e.length; var16++) {
                k_aas_e[var16] = null;
            }

            k_aas_e = null;
        }

        um_U_57();
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    private static Image loadImageFromPack(int var0) {
        if (var0 < 0) {
            return null;
        }

        byte[] bytes;
        Image image = Image.createImage(bytes = GameEngine.um_a_75(var0), 0, bytes.length);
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

    private static void um_J_28() {
        switch (u_i_be) {
            case 0:
                um_d_297(true);
                GameEngine.mapKey(false, 50, 8);
                GameEngine.mapKey(false, 52, 10);
                GameEngine.mapKey(false, 54, 12);
                GameEngine.mapKey(false, 56, 14);
                GameEngine.mapKey(false, 53, 11);
                return;
            case 1:
                GameEngine.um_a_152(u_str_k, 2);
                GameEngine.um_a_149("/6");
                GameEngine.um_z_401(0);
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
                GameEngine.um_a_149("/14");

                for (int var47 = 0; var47 < u_as_f.length / 8; var47++) {
                    var0 = var47;
                    short var48;
                    if ((var48 = u_as_f[(var0 << 3) + 1]) != -1) {
                        GameEngine.um_z_401(var48);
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

                            int var57 = um_I_26(var47);
                            var18 = var51;
                            var12 = var57;
                            var0 = var50;
                            if (u_aaas_a == null) {
                                u_aaas_a = new short[6][][];
                            }

                            if (u_aaas_a[var12] == null) {
                                u_aaas_a[var12] = new short[var0][];
                            }

                            if ((var0 = readSignedShort()) > 0) {
                                u_aaas_a[var12][var18] = new short[var0];

                                for (int var58 = 0; var58 < var0; var58++) {
                                    u_aaas_a[var12][var18][var58] = (short)readSignedShort();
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
                    if (u_ai_z != null) {
                        if (bytes3 != null && bytes3[0] == u_ai_z.length) {
                            for (int var65 = 0; var65 < u_ai_z.length; var65++) {
                                u_ai_z[var65] = readIntLE(bytes3, 1 + (var65 << 2));
                            }
                        } else {
                            um_o_367();
                        }
                    }

                    byte[] bytes4 = GameEngine.loadRms("Sonic_Racing_Mode_Record");
                    if (u_ai_A != null) {
                        if (bytes4 != null && bytes4[0] == u_ai_A.length + u_ai_B.length) {
                            for (int var67 = 0; var67 < u_ai_A.length; var67++) {
                                u_ai_A[var67] = readIntLE(bytes4, 1 + (var67 << 2));
                            }

                            for (int var68 = 0; var68 < u_ai_B.length; var68++) {
                                u_ai_B[var68] = readIntLE(bytes4, 1 + (var68 << 2) + (u_ai_A.length << 2));
                            }
                        } else {
                            um_n_363();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

                for (int var70 = 0; var70 < u_as_f.length / 8; var70++) {
                    var0 = um_I_26(var70);
                    var39 = GameEngine.fixedDivide(u_i_ee, u_i_ea);
                    GameEngine.um_a_149("/13");
                    GameEngine.um_z_401(var0);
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

                return;
            case 2:
                GameEngine.um_a_149("/10");
                u_aimage_b[3] = loadImageFromPack(3);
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

                for (int i = 0; i < um_h_323(); i++) {
                    requireMenuSpriteWith(getDriverSpriteId(i), 1, false, false);
                    requireMenuSpriteWith(getDriverPortraitSpriteId(i), 1, false, false);
                }

                menuSprites[7] = null;
                requireMenuSpriteWith(7, 1, true, true);
                u_i_bf = 0;
                GameEngine.um_a_149("/9");
                return;
            case 4:
                while (u_i_bf < 62 && !u_az_a[u_i_bf]) {
                    u_i_bf++;
                    u_i_bi++;
                }

                if (u_i_bf < 62) {
                    um_a_124(u_i_bf, false);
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
                while (u_i_bf < 62 && !u_az_a[u_i_bf]) {
                    u_i_bf++;
                    u_i_bi++;
                }

                if (u_i_bf >= 62) {
                    u_i_bf = 0;
                    return;
                }

                int var73 = u_i_bf;
                if (u_i_bf >= 0) {
                    AnimatedSprite sprite = menuSprites[var73];
                    int var75;
                    boolean var76 = ((var75 = u_ai_bd[var73]) & 65536) != 0;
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
                        sprite.um_b_224();
                    }
                }

                u_az_a[u_i_bf] = false;
                u_i_bf++;
                u_i_be--;
                return;
            case 7:
                int[] ints = AnimatedSprite.um_a_131(4, (int[])menuSprites[9].um_a_69(0));
                menuSprites[9].um_a_130(1, ints);
                menuSprites[9].paletteCount++;
                menuSprites[10].um_a_132(4, (int[])menuSprites[10].um_a_69(0), 1);

                for (int i2 = 0; i2 < um_h_323(); i2++) {
                    int var81;
                    if ((var81 = getDriverPortraitSpriteId(i2)) >= 0) {
                        int[] ints2 = AnimatedSprite.um_a_131(4, (int[])menuSprites[var81].um_a_69(0));
                        menuSprites[var81].um_a_130(1, ints2);
                        menuSprites[var81].paletteCount++;
                    }
                }

                if (menuSprites[4] != null) {
                    um_b_232(4, 0);
                }

                if (menuSprites[7] != null) {
                    menuSprites[7].um_a_85(0, 0, -1, -1);
                    menuSprites[7].um_b_224();
                }

                return;
            case 8:
                for (int i3 = 0; i3 < um_h_323(); i3++) {
                    int var84;
                    if ((var84 = getDriverSpriteId(i3)) >= 0) {
                        unloadMenuSprite(var84);
                    }
                }

                return;
            case 9:
                return;
            case 10:
                GameEngine.um_a_149("/4");
                return;
            case 11:
                if (u_aod_c[1] == null) {
                    u_aod_c[1] = loadSpriteImpl(1, 15, 255, true, true);
                }

                if (u_aod_c[0] == null) {
                    u_aod_c[0] = loadSpriteImpl(0, 15, 255, true, true);
                    return;
                }
                break;
            case 12:
                short[] shorts = (short[])GameEngine.um_a_69(3);
                u_aod_c[1].um_a_215(shorts);
                return;
            case 13:
                GameEngine.closePackStream();
                return;
            case 14:
                if (u_z_J) {
                    return;
                }

                GameEngine.um_a_149("/8");
                return;
            case 15:
                if (u_z_J) {
                    return;
                }

                if (u_or_a == null) {
                    u_or_a = new SimpleAudioPlayer(22, false);
                }

                for (int var86 = 0; var86 < 22; var86++) {
                    byte[] bytes5;
                    if ((bytes5 = GameEngine.um_a_75(var86)).length > 0) {
                        u_az_b[var86] = true;
                        SimpleAudioPlayer.setSoundData(var86, bytes5, SimpleAudioPlayer.formatForId(var86));
                    } else {
                        u_az_b[var86] = false;
                    }
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 16:
                if (u_z_J) {
                    return;
                }

                u_z_J = true;
                GameEngine.closePackStream();
                break;
            case 17:
                InGamePromotion.um_a_180(GloftSORA.instance, GameEngine.u_ou_a, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                (u_ai_bg = new int[24])[0] = 0;
                u_ai_bg[1] = 21;
                u_ai_bg[2] = 32;
                u_ai_bg[3] = 23;
                u_ai_bg[4] = 24;
                u_ai_bg[5] = 25;
                u_ai_bg[16] = 0;
                u_ai_bg[18] = 25;
                u_ai_bg[19] = 26;
                u_ai_bg[10] = 23;
                u_ai_bg[12] = 24;
                u_ai_bg[11] = 25;
                return;
        }
    }

    private static int um_h_323() {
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

    private static int um_I_26(int var0) {
        return u_as_f[var0 << 3];
    }

    private static int um_J_29(int var0) {
        return u_as_f[(var0 << 3) + 2];
    }

    private static int um_K_32(int var0) {
        return u_as_f[(var0 << 3) + 3];
    }

    private static int um_L_35(int var0) {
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

    private static void um_H_24(int var0) {
        if (u_ai_b == null) {
            u_ai_b = new int[10];
        }

        u_i_ft = GameEngine.FIXED_ONE;
        GameEngine.um_a_149("/13");
        GameEngine.um_z_401(var0);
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
        u_i_ap = GameEngine.readShortLE();
        laneDivisions = (byte)(((byte)GameEngine.readByte() & 240) >> 4);
        laneWidth = (roadHalfWidth << 1) / laneDivisions;
        readRgbColor();
        readRgbColor();
        k_ai_al[11] = readRgbColor();
        k_ai_al[12] = readRgbColor();
        if ((u_i_eP = GameEngine.readByte() & 0xFF) != 0) {
            for (int var3 = 0; var3 < u_i_eP; var3++) {
                GameEngine.skipPackBytes(4);
            }
        }

        u_i_fn = GameEngine.readByte() & 0xFF;
        u_i_fo = GameEngine.readByte() & 0xFF;
        u_i_fp = GameEngine.readByte() & 0xFF;
        u_i_fq = GameEngine.readByte() & 0xFF;
        u_i_fr = GameEngine.readByte() & 0xFF;
        weatherIntensity = GameEngine.randomRange(u_i_fq, u_i_fr);
        u_i_fs = u_i_fs + GameEngine.randomRange(2, 5);
        int var4;
        if ((var4 = GameEngine.randomRange(0, 100)) < u_i_fn) {
            u_i_dZ = 2;
        } else if (var4 < u_i_fn + u_i_fp) {
            u_i_dZ = 3;
        } else if (var4 < u_i_fo) {
            u_i_dZ = 0;
        } else {
            u_i_dZ = 1;
        }

        u_i_dY = GameEngine.randomRange(50, 150);
        if (var0 == 3 || var0 == 5) {
            u_i_dZ = 0;
        }

        if (var0 == 0) {
            u_i_dZ = 1;
        }

        k_ai_al[13] = GameEngine.readByte() & 0xFF;
        if ((u_i_ew = GameEngine.readShortLE()) > 0) {
            u_ai_aW = new int[u_i_ew];
            u_aaas_b = new short[u_i_ew][][];
            u_aas_f = new short[u_i_ew][];

            for (int var5 = 0; var5 < u_i_ew; var5++) {
                if ((var4 = GameEngine.readByte() & 0xFF) > 0) {
                    u_aas_f[var5] = new short[var4 << 1];

                    for (int var6 = 0; var6 < u_aas_f[var5].length; var6++) {
                        u_aas_f[var5][var6] = (short)GameEngine.readShortLE();
                    }
                }

                u_ai_aW[var5] = GameEngine.readByte() & 0xFF;
                u_aaas_b[var5] = new short[u_ai_aW[var5]][];
                int var7 = 0;

                for (int var8 = 0; var8 < u_ai_aW[var5]; var8++) {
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

        if ((u_i_ex = GameEngine.readShortLE()) > 0) {
            u_ai_aX = new int[u_i_ex];
            u_ab_r = new byte[u_i_ex];
            u_aai_x = new int[u_i_ex][2];

            for (int var12 = 0; var12 < u_i_ex; var12++) {
                u_ai_aX[var12] = GameEngine.readShortLE();
                u_ab_r[var12] = (byte)GameEngine.readByte();

                for (int var13 = 0; var13 < 2; var13++) {
                    u_aai_x[var12][var13] = readRgbColor();
                }
            }
        }

        if ((u_i_ey = GameEngine.readByte() & 0xFF) > 0) {
            u_ai_aY = new int[u_i_ey * 13];

            for (int var14 = 0; var14 < u_i_ey; var14++) {
                u_ai_aY[var14 * 13] = readRgbColor();
                u_ai_aY[var14 * 13 + 1] = readRgbColor();
                u_ai_aY[var14 * 13 + 2] = readRgbColor();
                u_ai_aY[var14 * 13 + 5] = GameEngine.readByte() & 0xFF;
                u_ai_aY[var14 * 13 + 6] = GameEngine.readByte() & 0xFF;
                u_ai_aY[var14 * 13 + 7] = GameEngine.readShortLE();
                u_ai_aY[var14 * 13 + 8] = GameEngine.readByte() & 0xFF;
                u_ai_aY[var14 * 13 + 9] = GameEngine.readByte() & 0xFF;
                u_ai_aY[var14 * 13 + 10] = GameEngine.readByte() & 0xFF;
                u_ai_aY[var14 * 13 + 11] = GameEngine.readByte() & 0xFF;
                u_ai_aY[var14 * 13 + 12] = GameEngine.readByte() & 0xFF;
            }
        }

        if ((u_i_ez = GameEngine.readShortLE()) > 0) {
            u_ab_s = new byte[u_i_ez];
            u_as_s = new short[u_i_ez];

            for (int var15 = 0; var15 < u_i_ez; var15++) {
                u_ab_s[var15] = (byte)GameEngine.readByte();
                u_as_s[var15] = (short)GameEngine.readShortLE();
            }
        }

        segmentCount = GameEngine.readShortLE();
        objectSlotsPerSegment = GameEngine.readByte() & 0xFF;
        k_ai_al[0] = readSignedByte();
        u_i_eJ = readSignedShort();
        u_i_eH = -1;
        u_ai_be = new int[3];

        for (int var16 = 0; var16 < u_ai_be.length; var16++) {
            u_ai_be[var16] = milliToFixed((GameEngine.readByte() & 0xFF) * 1000);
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

            segmentSlope[var17] = GameEngine.fixedToInt(var1 * GameEngine.ANGLE_FULL_CIRCLE / 360 * u_i_ft);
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
            u_as_k = new short[var0];

            for (int i = 0; i < var0; u_as_k[i++] = (short)readSignedShort()) {
                u_as_k[i++] = (short)readSignedShort();
                u_as_k[i++] = (short)readSignedShort();
                u_as_k[i++] = (short)readSignedShort();
                u_as_k[i++] = (short)readSignedShort();
                u_as_k[i++] = (short)readSignedShort();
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

        u_ai_aZ = new int[segmentCount];
        u_ai_ba = new int[segmentCount];

        for (int var21 = 0; var21 < segmentCount; var21++) {
            u_ai_aZ[var21] = GameEngine.readByte() & 0xFF;
            u_ai_ba[var21] = GameEngine.readByte() & 0xFF;
        }

        u_i_au = GameEngine.readShortLE();
        u_ab_b = new byte[segmentCount];

        for (int var22 = 0; var22 < segmentCount; var22++) {
            u_ab_b[var22] = (byte)GameEngine.readByte();
        }

        if (GameEngine.readShortLE() == segmentCount) {
            if (u_ab_v == null || u_ab_v.length != segmentCount) {
                u_ab_v = null;
                u_ab_v = new byte[segmentCount];
            }

            for (int var23 = 0; var23 < segmentCount; var23++) {
                u_ab_v[var23] = (byte)GameEngine.readByte();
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
        u_ai_n = new int[segmentCount];
        u_ab_t = new byte[segmentCount];

        for (int var27 = 0; var27 < segmentCount; var27++) {
            u_ab_t[var27] = (byte)GameEngine.readByte();
        }

        u_ab_u = new byte[segmentCount];

        for (int var28 = 0; var28 < segmentCount; var28++) {
            u_ab_u[var28] = (byte)GameEngine.readByte();
        }

        if ((var1 = GameEngine.readByte() & 0xFF) > 0) {
            k_aas_e = new short[var1][];

            for (int var29 = 0; var29 < var1; var29++) {
                k_aas_e[var29] = new short[(GameEngine.readByte() & 0xFF) << 2];

                for (int var30 = 0; var30 < k_aas_e[var29].length; var30++) {
                    k_aas_e[var29][var30] = (short)readSignedShort();
                }
            }
        }

        if ((var0 = GameEngine.readShortLE()) > 0) {
            if (isTutorialRace) {
                u_as_t = new short[var0 * 3];

                for (int var31 = 0; var31 < var0; var31++) {
                    var1 = var31 * 3;
                    u_as_t[var1] = (short)GameEngine.readShortLE();
                    u_as_t[var1 + 1] = (short)(GameEngine.readByte() & 0xFF);
                    u_as_t[var1 + 2] = (short)(GameEngine.readByte() & 0xFF);
                }
            } else {
                GameEngine.skipPackBytes(var0 << 2);
            }
        } else {
            isTutorialRace = false;
        }

        u_i_eA = readSignedByte();
        u_i_eB = GameEngine.readByte() & 0xFF;
        u_i_eE = u_i_eC = readSignedShort();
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

    public static int um_m_359(int var0) {
        int var1;
        return ((var1 = segmentSlope[var0]) << DeviceConfig.fixedPointShift) / u_i_ft;
    }

    private static void um_a_214(int[] ints, Image[] images, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        int var9 = 25;
        int var10 = 0;

        while (var9 <= 600) {
            int var11 = 0;
            if (var9 >= var5) {
                var11 = -((var9 - var5 << 7) / (600 - var5));
            } else if (var9 <= var4) {
                var11 = (var9 - var4 << 6) / (25 - var4);
            }

            var3 = (var3 = 256000 / var9) * (u_i_cB - 1) / var6 % u_i_cB;
            int var12 = var11;
            int var13 = var8;
            int var14 = var7;
            boolean var15 = true;
            int var16 = var3;
            int var17 = var9;
            int[] ints2 = u_ai_p;
            int[] ints3 = ints;
            int var20 = (u_i_cA << 8) / var17;

            for (int var21 = 0; var21 < 1; var21++) {
                int var22 = var16 + var21;

                while (var22 >= u_i_cB) {
                    var22 -= u_i_cB;
                }

                var22 = u_i_cA * var22 << 8;
                int var23 = var21 * var17;

                for (int var24 = 0; var24 < var17; var24++) {
                    int var25 = ints3[var22 >> 8];
                    if (((var22 >> 8) + 1) % u_i_cA != 0) {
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

            images[var10++] = Image.createRGBImage(u_ai_p, var9, 1, false);
            var9 += 8;
        }
    }

    private static void initRecordTables() {
        u_ai_z = new int[eventsByType[1].length * 3];
        u_ai_A = new int[eventsByType[4].length];
        u_ai_B = new int[eventsByType[5].length];

        for (int var0 = 0; var0 < eventsByType[1].length; var0++) {
            for (int var1 = 0; var1 < 3; var1++) {
                u_ai_z[var0 * 3 + var1] = eventParams[eventsByType[1][var0][0]][eventsByType[1][var0][1]][var1 + 1];
            }
        }

        for (int var2 = 0; var2 < eventsByType[4].length; var2++) {
            u_ai_A[var2] = eventParams[eventsByType[4][var2][0]][eventsByType[4][var2][1]][1];
        }

        for (int var3 = 0; var3 < eventsByType[5].length; var3++) {
            u_ai_B[var3] = eventParams[eventsByType[5][var3][0]][eventsByType[5][var3][1]][1];
        }
    }

    private static void setPopupTitle(int var0) {
        um_g_321(var0, -1);
    }

    private static void um_g_321(int var0, int var1) {
        u_i_cC = var0;
        u_i_cD = var1;
    }

    private static void drawPopupHeadline(int var0, int var1) {
        if (u_i_cC >= 0) {
            int[] ints = new int[4];
            menuSprites[3].um_a_114(u_i_cE, 1, ints, 0);
            u_aod_c[1].um_a_73(1);
            AnimatedSprite sprite = u_aod_c[1];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_227(u_i_cC);
            int var6 = var0 + ints[0];
            int var7 = var1 + ints[1];
            int var8 = var6;
            String text2 = text;
            Graphics g = graphics;
            sprite.um_a_172(g, text2, var8, var7, 17, true);
        }
    }

    private static void drawPopupFrame(int var0, int var1) {
        int[] ints = new int[4];
        menuSprites[3].um_a_114(u_i_cE, 0, ints, 0);
        AnimatedSprite sprite = menuSprites[3];
        int var4 = u_i_cE;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_169(graphics, var4, var0, var1, 0, 0, 0);
        GameEngine.um_d_285(Integer.MIN_VALUE);
        GameEngine.fillRectTranslucent(GameEngine.graphics, var0 + ints[0], var1 + ints[1], ints[2], ints[3]);
    }

    private static void drawPopup(int var0, int var1, int var2) {
        drawPopupFrame(var1, var2);
        drawPopupHeadline(var1, var2);
        boolean var3 = u_ai_ak == u_ai_I || u_ai_ak == u_ai_J;
        int[] ints = new int[4];
        menuSprites[3].um_a_114(u_i_cE, 0, ints, 0);
        int length = u_ai_ak.length;
        int var6 = ints[3] / length;
        int var7 = ints[2];
        int var8 = var1;
        var1 += ints[0];
        var2 += ints[1];
        menuSprites[3].um_a_114(u_i_cE, 1, ints, 0);

        for (int var9 = 0; var9 < length; var9++) {
            u_aod_c[0].um_a_73(1);
            if (var9 == var0) {
                if (!var3) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var2 + var9 * var6 + (var6 >> 1) + 1, var7 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var7 / 2, var2 + var9 * var6 + (var6 >> 1) + 1, var7 / 2, 6, -16777216, 16711680, 4);
                }

                u_aod_c[0].um_a_73(2);
                if (var3) {
                    AnimatedSprite sprite = menuSprites[6];
                    int var11 = var1 + 25;
                    int var12 = var2 + var9 * var6 + 15;
                    int var13 = var11;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_170(graphics, 1, 0, var13, var12, 0, 0, 0);
                }
            }

            if (gameState == 33) {
                String text = "";
                if (u_ai_ak.length == 5 && var9 == 1) {
                    text = GameEngine.um_b_227(u_z_q ? 57 : 58);
                } else if (u_ai_ak.length == 6 && var9 == 2) {
                    text = GameEngine.um_b_227(u_z_q ? 57 : 58);
                }

                AnimatedSprite sprite2 = u_aod_c[0];
                Graphics graphics2 = GameEngine.graphics;
                String text2 = GameEngine.um_b_227(u_ai_ak[var9]) + text;
                int var19 = var8 + ints[0];
                int var20 = var2 + var9 * var6 + (var6 >> 1);
                int var21 = var19;
                String text3 = text2;
                Graphics g = graphics2;
                sprite2.um_a_172(g, text3, var21, var20, 3, true);
            } else {
                AnimatedSprite sprite3 = u_aod_c[0];
                Graphics graphics3 = GameEngine.graphics;
                String text4 = GameEngine.um_b_227(u_ai_ak[var9]);
                int var27 = var8 + ints[0];
                int var28 = var2 + var9 * var6 + (var6 >> 1);
                int var29 = var27;
                String text5 = text4;
                Graphics g2 = graphics3;
                sprite3.um_a_172(g2, text5, var29, var28, 3, true);
            }
        }
    }

    private static void um_L_34() {
        u_z_K = false;
        um_p_372(0);
        int var0 = u_z_Y ? 6 : 7;
        boolean var1 = false;
        int var2 = var0;
        boolean var3 = false;
        um_a_111(0, var2, var1, 0);
        um_c_268(-1, -1);
        um_t_382();
        (u_oz_a = new SoundManager(menuSprites[14], RaceHudLayout.OVERLAY_SPRITE_X, RaceHudLayout.OVERLAY_SPRITE_Y)).um_a_79(0, 1);
        u_i_cG = 0;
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
        var0 = var0 == 2 ? u_ai_aZ[var1] : u_ai_ba[var1];
        return u_ai_aY[var0 * 13 + var2];
    }

    static RaceEntity um_b_228(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].racerId) {
                return racers[var1];
            }
        }

        return null;
    }

    private static RaceEntity um_d_284(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].characterType) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void um_J_30(int var0) {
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
        playerRacer.um_c_265(var1);
        int var3 = playerRacer.lap - 1 < 0 ? 0 : (playerRacer.lap - 1) * segmentCount + playerRacer.segmentIndex;
        int var4 = u_i_eT;
        if (var3 <= 20) {
            u_i_eT = 0;
        } else if (var3 <= totalSegments / 3) {
            u_i_eT = 1;
        } else if (var3 <= (totalSegments << 1) / 3) {
            u_i_eT = 2;
        } else {
            u_i_eT = 3;
        }

        if (u_i_eT != var4) {
            u_j_d = -1L;
        }

        if (u_i_eT != 0) {
            for (int var5 = 0; var5 < racers.length - 1; var5++) {
                RaceEntity racer;
                if ((racer = racers[var5]) != playerRacer) {
                    if (racer.aiPaceMode == 2 && racer.racePosition > playerRacer.racePosition) {
                        racer.um_e_301(4);
                    }

                    if (racer.aiPaceMode == 3 && racer.racePosition < playerRacer.racePosition) {
                        racer.um_e_301(4);
                    }
                }
            }
        }

        label278: {
            switch (u_i_eT) {
                case 0:
                    if (u_j_d < 0L) {
                        u_j_d = GameEngine.u_i_c2;
                        u_i_eU = playerRacer.racePosition;
                        um_N_42(1);
                    } else if (GameEngine.u_i_c2 - u_j_d > 3500L) {
                        u_i_eU = playerRacer.racePosition;
                        u_j_d = GameEngine.u_i_c2;
                    }
                    break label278;
                case 1:
                    if (u_j_d >= 0L) {
                        if (GameEngine.u_i_c2 - u_j_d > 3500L) {
                            if (playerRacer.racePosition >= u_i_eU && playerRacer.racePosition != 0) {
                                if (playerRacer.racePosition > u_i_eU || playerRacer.racePosition == racers.length - 1) {
                                    assignSlowDownToRacerAhead();
                                }
                            } else {
                                assignCatchUpToRacerBehind();
                            }

                            u_i_eU = playerRacer.racePosition;
                            u_j_d = GameEngine.u_i_c2;
                        }
                        break label278;
                    }

                    u_i_eU = playerRacer.racePosition;
                    u_j_d = GameEngine.u_i_c2;
                    break;
                case 2:
                    if (u_j_d < 0L) {
                        u_j_d = GameEngine.u_i_c2;
                        u_i_eU = playerRacer.racePosition;
                    } else if (GameEngine.u_i_c2 - u_j_d > 2500L) {
                        if (playerRacer.racePosition >= u_i_eU && playerRacer.racePosition != 0) {
                            assignSlowDownToRacerAhead();
                        } else {
                            assignCatchUpToRacerBehind();
                        }

                        u_i_eU = playerRacer.racePosition;
                        u_j_d = GameEngine.u_i_c2;
                    }
                    break label278;
                case 3:
                    if (u_j_d >= 0L) {
                        if (GameEngine.u_i_c2 - u_j_d > 1500L) {
                            if (playerRacer.racePosition == racers.length - 1) {
                                assignSlowDownToRacerAhead();
                                break label278;
                            }
                            break;
                        }
                    } else {
                        u_j_d = GameEngine.u_i_c2;
                        u_i_eU = playerRacer.racePosition;
                    }
                default:
                    break label278;
            }

            um_N_42(4);
        }

        for (int var7 = 0; var7 < racers.length; var7++) {
            if (racers[var7] != playerRacer) {
                racers[var7].um_c_265(var1);
            }
        }

        RaceEffects.maybeSpawnTimedEvent();
        RaceEntity[] itemProjectiles2 = itemProjectiles;

        for (int var9 = 0; var9 < itemProjectiles2.length; var9++) {
            if (itemProjectiles2[var9].isActive) {
                itemProjectiles2[var9].um_d_285(var1);
                if (itemProjectiles2[var9].u_i_L != 11) {
                    itemProjectiles2[var9].um_a_73(var1);
                }
            }
        }

        itemProjectiles2 = itemProjectiles;

        for (int var10 = 0; var10 < itemProjectiles2.length; var10++) {
            if (itemProjectiles2[var10].isActive && itemProjectiles2[var10].u_i_A == 0) {
                if (itemProjectiles2[var10].u_i_L != 11) {
                    itemProjectiles2[var10].um_a_189(false);
                }

                for (int var11 = 0; var11 < racers.length; var11++) {
                    RaceEntity racer2 = itemProjectiles2[var10];
                    RaceEntity racer3 = racers[var11];
                    if (Math.abs(racer2.segmentIndex - racer3.segmentIndex) <= 1 && itemProjectiles2[var10].u_i_X != racers[var11].racerId) {
                        var3 = racers[var11].hitboxWidths[5] + itemProjectiles2[var10].hitboxWidths[5];
                        var4 = Math.abs(var4 = itemProjectiles2[var10].lateralPosition - racers[var11].lateralPosition);
                        if (itemProjectiles2[var10].u_i_L == 3
                            && itemProjectiles2[var10].projectileTargetId == racers[var11].racerId
                            && (var4 < var3 || itemProjectiles2[var10].projectileDirection != 0)) {
                            if (itemProjectiles2[var10].projectileDirection != 0) {
                                playerRacer.u_i_J = 100 << DeviceConfig.fixedPointShift;
                            }

                            if (itemProjectiles2[var10].u_i_X == playerRacer.racerId) {
                                um_a_111(0, 10, false, 0);
                            }

                            if (selectedEventCategory == 6) {
                                if (tutorialStep == 5 || tutorialStep == 6) {
                                    racers[var11].applyHit(16384, 0, null);
                                    racers[var11].u_oj_e.um_a_85(32, 0, 4200, 1);
                                    if (!racers[var11].u_z_j) {
                                        racers[var11].u_z_j = true;
                                        racers[var11].heightAboveGround = 0;
                                        racers[var11].u_i_ar = 6;
                                    }

                                    if (tutorialStep == 5 && itemProjectiles2[var10].projectileDirection == 0
                                        || tutorialStep == 6 && itemProjectiles2[var10].projectileDirection != 0) {
                                        isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                    }
                                }
                            } else if (racers[var11].powerState != 1 && racers[var11].powerState != 32 && racers[var11].powerState != 4) {
                                racers[var11].applyHit(16384, 0, null);
                                racers[var11].u_oj_e.um_a_85(32, 0, 4200, 1);
                                if (!racers[var11].u_z_j) {
                                    racers[var11].u_z_j = true;
                                    racers[var11].heightAboveGround = 0;
                                    racers[var11].u_i_ar = 6;
                                }
                            }

                            itemProjectiles2[var10].deactivate();
                            break;
                        }

                        if ((itemProjectiles2[var10].u_i_L == 6 || itemProjectiles2[var10].u_i_L == 0) && var4 < var3) {
                            if (racers[var11].powerState != 1 && racers[var11].powerState != 32 && racers[var11].powerState != 4) {
                                if (racers[var11].u_i_M != -1) {
                                    racers[var11].consumeTrailingItem(true);
                                } else {
                                    racers[var11].applyHit(16384, 0, null);
                                    if (!racers[var11].u_z_j) {
                                        racers[var11].u_z_j = true;
                                        racers[var11].heightAboveGround = 0;
                                        racers[var11].u_i_ar = 6;
                                    }
                                }

                                if (itemProjectiles2[var10].u_i_X == playerRacer.racerId) {
                                    um_a_111(0, 10, false, 0);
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

                um_a_73(var0);
                playerRacer.updateSteerLean();
            }
        }

        if (!isRaceFinished) {
            sortRacePositions();
        }

        um_M_37();
        um_P_48(var0);
    }

    private static void um_M_37() {
        u_i_eD = (
                u_i_eD = GameEngine.fixedToInt(
                    ((backgroundYawAccum = backgroundYawAccum + (previousCameraYaw - cameraYaw)) * 360 >> DeviceConfig.angleShift) % 360 * u_i_eG
                )
            )
            % u_i_eF;
        u_i_eI = GameEngine.fixedToInt(GameEngine.fixedMultiply(backgroundYawAccum, u_i_eN));
        u_i_eI = Math.max(0, Math.min(DeviceConfig.screenWidth - u_i_eM, u_i_eI));
        if (u_i_C % 5 == 0) {
            u_i_eL++;
        }

        if (u_i_eL == u_i_eM) {
            u_i_eL = 0;
        }

        u_i_eK = u_i_eI + u_i_eL;
        int var0 = 0 >> DeviceConfig.angleShift >> 1;
        u_i_eE = u_i_eC + (var0 >> 1);
        if (u_i_eI > 0) {
            while (u_i_eI > 0) {
                u_i_eI = u_i_eI - u_i_eM;
            }
        } else if (u_i_eI < -u_i_eM) {
            while (u_i_eI < -u_i_eM) {
                u_i_eI = u_i_eI + u_i_eM;
            }
        }

        if (u_i_eK > 0) {
            while (u_i_eK > 0) {
                u_i_eK = u_i_eK - u_i_eM;
            }
        } else if (u_i_eK < -u_i_eM) {
            while (u_i_eK < -u_i_eM) {
                u_i_eK = u_i_eK + u_i_eM;
            }
        }
    }

    private static void sortRacePositions() {
        RaceEntity racer;
        for (int i = racers.length - 1; i > 0 && (racer = racers[i - 1]).lap <= lapCount; i--) {
            if (racers[i].racePosition > racer.racePosition && racers[i].um_a_181(racer) > 0) {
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

    static int um_b_234(int var0, int var1, int var2) {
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
        if (u_ai_z[u_as_a[12] * 3] == 0) {
            for (int var2 = 0; var2 < 3; var2++) {
                u_ai_z[u_as_a[12] * 3 + var2] = var1;
            }
        } else {
            int var3 = 2;

            for (int var4 = 0; var4 < 2 - var0; var4++) {
                u_ai_z[u_as_a[12] * 3 + var3] = u_ai_z[u_as_a[12] * 3 + var3 - 1];
                var3--;
            }

            u_ai_z[u_as_a[12] * 3 + var3] = var1;
        }
    }

    private static void um_k_351(int var0, int var1) {
        stopAndGoLightFrame = var0;
        stopAndGoPhaseTimer = var1;
    }

    private static void um_O_43() {
        selectedEventCategory = 6;
        um_R_51();
        raceTrackSlot[0] = 0;
        raceTrackIndex[0] = 0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        raceModeNames[0] = GameEngine.um_b_227(157);
        byte var0 = 0;
        raceModeHints[0] = GameEngine.um_b_227(177 + raceEventType[var0]);
        isTutorialRace = true;
        raceThumbnailFrame[0] = (byte)um_J_29(0);
        raceSecondaryImageFrame[0] = (byte)um_K_32(0);
        var0 = 0;
        int[][] ints = eventParams[raceTrackIndex[var0]];
        var0 = 0;
        raceEventType[0] = (byte)ints[raceVariantIndex[var0]][0];
        raceTrackNames[0] = GameEngine.um_b_227(59);
        u_i_bO = 0;
        u_i_bw = 0;
        u_str_f = GameEngine.um_b_227(getDriverNameTextId(u_i_bO));
        GameEngine.um_b_227(174);
        tutorialStep = 0;
        isFireHeldAtStart = 0;
        tutorialRingBase = 0;
        u_str_g = GameEngine.um_b_227(263 + GameEngine.randomRange(0, 7));
    }

    private static void drawTutorialOverlay() {
        if (tutorialStep <= 9) {
            if (gameState == 42 || gameState == 41) {
                if (gameState != 41 || isFireHeldAtStart == -1) {
                    GameEngine.um_d_285(-1157627904);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, TutorialMessageLayout.BAR_WIDTH, TutorialMessageLayout.BAR_HEIGHT);
                    if (isFireHeldAtStart > 0 && tutorialStep < 9) {
                        u_aod_c[1].um_a_73(2);
                        if (isFireHeldAtStart % 3 >= 1) {
                            AnimatedSprite sprite = u_aod_c[1];
                            Graphics graphics = GameEngine.graphics;
                            String text = GameEngine.um_b_227(80);
                            int var3 = TutorialMessageLayout.DONE_TEXT_Y;
                            int var4 = TutorialMessageLayout.DONE_TEXT_X;
                            String text2 = text;
                            Graphics g = graphics;
                            sprite.um_a_172(g, text2, var4, var3, 33, true);
                        }
                    } else if (gameState == 41 && isFireHeldAtStart == -1) {
                        u_aod_c[1].um_a_73(1);
                        short[] shorts = u_aod_c[1].um_a_154(GameEngine.um_b_227(79), TutorialMessageLayout.MESSAGE_WRAP_WIDTH);
                        AnimatedSprite sprite2 = u_aod_c[1];
                        Graphics graphics2 = GameEngine.graphics;
                        String text3 = GameEngine.um_b_227(79);
                        int var11 = TutorialMessageLayout.MESSAGE_Y;
                        int var12 = TutorialMessageLayout.MESSAGE_X;
                        short[] shorts2 = shorts;
                        String text4 = text3;
                        Graphics g2 = graphics2;
                        sprite2.um_a_173(g2, text4, shorts2, var12, var11, 0, -1, 17, -1);
                        sprite2 = u_aod_c[1];
                        graphics2 = GameEngine.graphics;
                        text3 = GameEngine.um_b_227(50);
                        var12 = TutorialMessageLayout.DONE_TEXT_Y;
                        int var16 = TutorialMessageLayout.DONE_TEXT_X;
                        text4 = text3;
                        g2 = graphics2;
                        sprite2.um_a_172(g2, text4, var16, var12, 33, true);
                        if (GameEngine.getJustPressedKey() == 17) {
                            um_a_79(4, 17);
                            pushOrRewindToState(4);
                        }
                    }

                    if (gameState == 42) {
                        if (tutorialStep >= 0 && tutorialStep <= 3 || tutorialStep == 5 || tutorialStep == 6) {
                            int var17 = -1;
                            int var18 = -1;
                            switch (tutorialStep) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                    var18 = 0 + tutorialStep;
                                    var17 = 7 + tutorialStep;
                                case 4:
                                default:
                                    break;
                                case 5:
                                    var18 = 4;
                                    var17 = 11;
                                    break;
                                case 6:
                                    var18 = 5;
                                    var17 = 12;
                            }

                            int var19 = (((u_i_ay >> 4 & 1) == 0) ? 1 : 0);
                            if (var18 >= 0 && var17 >= 0) {
                                AnimatedSprite sprite3 = menuSprites[12];
                                int var21 = 0 + TutorialMessageLayout.BAR_HEIGHT + 32;
                                int screenCenterX2 = screenCenterX;
                                int var23 = var18;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite3.um_a_169(graphics3, var23, screenCenterX2, var21, 0, 0, 0);
                                if (((var19) != 0)) {
                                    sprite3 = menuSprites[12];
                                    var23 = 0 + TutorialMessageLayout.BAR_HEIGHT + 32;
                                    int screenCenterX3 = screenCenterX;
                                    var19 = var17;
                                    Graphics graphics4 = GameEngine.graphics;
                                    sprite3.um_a_169(graphics4, var19, screenCenterX3, var23, 0, 0, 0);
                                }
                            }
                        }

                        if (tutorialStep == 4) {
                            RaceEffects.sharedAnimatorA.um_b_237(15, 95, 2048, 0);
                        } else if (tutorialStep == 7) {
                            RaceEffects.sharedAnimatorB.um_b_237(12, 95, 2048, 0);
                            u_aod_c[1].um_a_73(2);
                            if (playerRacer.ringCount < 10) {
                                AnimatedSprite sprite4 = u_aod_c[1];
                                String text5 = "X" + playerRacer.ringCount;
                                int var29 = TutorialMessageLayout.DONE_TEXT_Y;
                                int var30 = TutorialMessageLayout.DONE_TEXT_X;
                                String text6 = text5;
                                Graphics graphics5 = GameEngine.graphics;
                                sprite4.um_a_172(graphics5, text6, var30, var29, 33, true);
                            }
                        } else if (tutorialStep == 5 || tutorialStep == 6) {
                            AnimatedSprite sprite5 = menuSprites[25];
                            Graphics graphics6 = GameEngine.graphics;
                            sprite5.um_a_169(graphics6, 18, 8, 65, 0, 0, 0);
                            sprite5 = menuSprites[25];
                            graphics6 = GameEngine.graphics;
                            sprite5.um_a_169(graphics6, 3, 8, 65, 0, 0, 0);
                        } else if (tutorialStep == 8) {
                            AnimatedSprite sprite6 = menuSprites[11];
                            Graphics graphics7 = GameEngine.graphics;
                            sprite6.um_a_169(graphics7, 8, 15, 95, 0, 0, 0);
                        }

                        u_aod_c[1].um_a_73(1);
                        short[] shorts3 = u_aod_c[1].um_a_154(GameEngine.um_b_227(69 + tutorialStep), TutorialMessageLayout.MESSAGE_WRAP_WIDTH);
                        AnimatedSprite sprite7 = u_aod_c[1];
                        Graphics graphics8 = GameEngine.graphics;
                        String text7 = GameEngine.um_b_227(69 + tutorialStep);
                        int var41 = TutorialMessageLayout.MESSAGE_Y;
                        int var42 = TutorialMessageLayout.MESSAGE_X;
                        short[] shorts4 = shorts3;
                        String text8 = text7;
                        Graphics g3 = graphics8;
                        sprite7.um_a_173(g3, text8, shorts4, var42, var41, 0, -1, 17, -1);
                    }
                }
            }
        }
    }

    private static void um_Q_49() {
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

        um_K_33(0);
        um_L_36(0);
    }

    private static boolean isCupCompleted(int var0, int var1) {
        return (completedCupFlags & 1 << var1 * u_ai_T.length + var0) != 0;
    }

    private static void um_l_357(int var0, int var1) {
        newCupFlags = newCupFlags | 1 << var0 + var1 * u_ai_T.length;
    }

    private static boolean hasAnyNewCup() {
        return newCupFlags != 0;
    }

    private static void um_m_362(int var0, int var1) {
        unlockedCupFlags = unlockedCupFlags | 1 << var0 + var1 * u_ai_T.length;
    }

    private static boolean um_d_289(int var0, int var1) {
        return (unlockedCupFlags & 1 << var0 + var1 * u_ai_T.length) != 0;
    }

    private static void um_K_33(int var0) {
        unlockedDriverFlags |= 1 << var0;
    }

    private static boolean um_h_327(int var0) {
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

    private static boolean um_i_335(int var0) {
        return (unlockedDriverFlags & 1 << var0) != 0;
    }

    private static void um_L_36(int var0) {
        unlockedTrackFlags |= 1 << var0;
    }

    private static boolean um_j_342(int var0) {
        return (unlockedTrackFlags & 1 << var0) != 0;
    }

    private static void um_M_39(int var0) {
        unlockedClassFlags |= 1 << var0;
    }

    private static boolean um_k_349(int var0) {
        return (unlockedClassFlags & 1 << var0) != 0;
    }

    private static void um_R_51() {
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

    static int um_q_374(int var0) {
        return raceTrackIndex[var0];
    }

    static int um_r_377(int var0) {
        return raceVariantIndex[var0];
    }

    static int um_s_380(int var0) {
        return raceEventType[var0];
    }

    private static void um_N_42(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            racers[var1].um_e_301(var0);
        }
    }

    private static void assignCatchUpToRacerBehind() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankBehind());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankBehind())
        ) {
            if (racer.aiPaceMode != 3 && racer.um_a_181(playerRacer) <= -8192) {
                racer.um_e_301(3);
                return;
            }
        }
    }

    private static void assignSlowDownToRacerAhead() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankAhead());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankAhead())
        ) {
            if (racer.aiPaceMode != 2 && racer.um_a_181(playerRacer) >= 8192) {
                racer.um_e_301(2);
                return;
            }
        }
    }

    private static boolean um_c_261() {
        if (GameEngine.isKeyJustReleased(k_ai_ad[k_i_ca])) {
            k_i_ca++;
        } else if (GameEngine.getJustReleasedKey() != -1) {
            k_i_ca = 0;
        }

        if (GameEngine.isKeyJustReleased(17)) {
            u_z_s = !u_z_s;
        }

        if (k_i_ca == k_ai_ad.length) {
            k_i_ca = 0;
            k_z_H = !k_z_H;
            k_z_I = false;
            k_z_J = false;
            if (k_z_H) {
                for (int i = 0; i < um_h_323(); i++) {
                    um_K_33(i);
                }

                for (int var1 = 0; var1 < u_aas_b.length; var1++) {
                    um_M_39(var1);
                }

                for (int var2 = 0; var2 < u_as_f.length / 8; var2++) {
                    um_L_36(var2);
                }

                unlockedCupFlags = -1;
            }

            return true;
        } else {
            return false;
        }
    }

    private static int um_M_38(int var0) {
        return k_aas_e[k_i_cb][var0 << 2];
    }

    private static int um_N_41(int var0) {
        return k_aas_e[k_i_cb][(var0 << 2) + 1];
    }

    private static int um_O_44(int var0) {
        return k_aas_e[k_i_cb][(var0 << 2) + 2] * GameEngine.ANGLE_FULL_CIRCLE / 360;
    }

    private static int um_P_47(int var0) {
        return k_aas_e[k_i_cb][(var0 << 2) + 3] * GameEngine.ANGLE_FULL_CIRCLE / 360;
    }

    private static void um_O_45(int var0) {
        if (k_aas_e != null) {
            um_X_61();
            k_i_cb = var0;
            k_i_cc = 0;
            cameraSegment = um_M_38(0);
            previousCameraYaw = cameraYaw = um_O_44(k_i_cc);
            cameraLateral = 0;
            appliedCameraHeight = cameraHeight = um_N_41(k_i_cc);
        }
    }

    static void um_a_85(int var0, int var1, int var2, int var3) {
        if (!isRaceFinished) {
            if (u_i_aC <= 0 || u_i_eZ <= var3) {
                u_i_eV = var0;
                u_i_eW = var1;
                u_i_eX = var2;
                u_i_eZ = var3;
                u_i_eY = 1;
                u_i_aC = var0;
            }
        }
    }

    private static void um_U_57() {
        u_i_aC = 0;
        um_f_313(0, 0);
    }

    private static void um_P_48(int var0) {
        if (isRaceFinished) {
            um_U_57();
        } else {
            if (u_i_aC > 0) {
                int var1;
                var1 = ((var1 = u_i_aC * u_i_eZ) << DeviceConfig.fixedPointShift) / u_i_eV;
                int var2 = GameEngine.fixedToInt(u_i_eW * var1) * u_i_eY;
                var1 = GameEngine.fixedToInt(u_i_eX * var1) * u_i_eY;
                um_f_313(var2, var1);
                u_i_eY = -u_i_eY;
                if ((u_i_aC -= var0) <= 0) {
                    um_f_313(0, 0);
                    return;
                }
            }
        }
    }

    private static void formatTime(int var0, boolean param1, boolean param2, boolean var3) { int var2 = param2 ? 1 : 0; int var1 = param1 ? 1 : 0;
        var2 = var0;
        var1 = Math.abs(var0) & GameEngine.FIXED_ONE - 1;
        var2 = Math.abs(var2) >> DeviceConfig.fixedPointShift;
        k_stringBuffer_a.delete(0, k_stringBuffer_a.length());
        int var4 = var2 / 60;
        if (var3) {
            if (var0 > 0) {
                k_stringBuffer_a.append('+');
            } else {
                k_stringBuffer_a.append('-');
            }
        }

        if (var4 < 10) {
            k_stringBuffer_a.append('0');
        }

        k_stringBuffer_a.append(var4);
        k_stringBuffer_a.append(':');
        if ((var0 = var2 % 60) < 10) {
            k_stringBuffer_a.append('0');
        }

        k_stringBuffer_a.append(var0);
        k_stringBuffer_a.append('.');
        if ((var1 = var1 * 100 / GameEngine.FIXED_ONE) < 10) {
            k_stringBuffer_a.append('0');
        }

        k_stringBuffer_a.append(var1);
        k_stringBuffer_a.append('0');
    }

    private static void um_Q_50(int var0) {
        switch (var0) {
            case 2:
                k_i_cf = 4000;
                k_i_ce = 1000;
                k_i_cg = 1000;
                break;
            case 3:
                k_i_cf = 3000;
                k_i_ce = 1000;
                k_i_cg = 1000;
                break;
            case 4:
                k_i_cf = 2000;
                k_i_ce = 1000;
                k_i_cg = 1000;
                break;
            case 5:
                k_i_cf = 1000;
                k_i_ce = 1000;
                k_i_cg = 1000;
                break;
            case 6:
                k_i_cf = 0;
                k_i_ce = 1000;
                k_i_cg = 1000;
        }

        raceStartPhase = var0;
    }

    private static void drawRaceStart() {
        um_b_258(false);
        int var0 = k_i_ce / 100;
        if (raceStartPhase >= 3 && raceStartPhase <= 6) {
            int var1 = 0;
            if (raceEventType[var1] != 11) {
                var1 = raceStartPhase - 3;
                int var2 = menuSprites[61].um_a_68(var1);
                var2 = Math.min(10 - var0, var2 - 1);
                AnimatedSprite sprite = menuSprites[61];
                int var4 = RaceHudLayout.COUNTDOWN_NUMBER_Y;
                int screenCenterX2 = screenCenterX;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_170(graphics, var1, var2, screenCenterX2, var4, 0, 0, 0);
            }
        }

        if (raceStartPhase == 6 && var0 < 7) {
            UCls_s.um_a_100(61, 22, GameEngine.FIXED_ONE * (var0 + 1), screenCenterX, RaceHudLayout.COUNTDOWN_NUMBER_Y, 0, false, 255 - 51 * (var0 >> 1), true);
        }

        um_ad_220();
        um_T_56(GameEngine.frameDeltaMs);
        um_Y_62();
    }

    private static void formatThousands(int var0, char var1, boolean var2) {
        k_stringBuffer_a.delete(0, k_stringBuffer_a.length());
        k_stringBuffer_a.append(var0);
        int var3;
        if ((var3 = (var0 = k_stringBuffer_a.length()) % 3) == 1 && var2 && var0 <= 4 || var3 == 0) {
            var3 += 3;
        }

        char[] chars = new char[var0];
        k_stringBuffer_a.getChars(0, var0, chars, 0);
        k_stringBuffer_a.delete(0, k_stringBuffer_a.length());

        for (int var5 = 0; var5 < var0; var5++) {
            if (var5 == var3) {
                k_stringBuffer_a.append(var1);
                var3 += 3;
            }

            k_stringBuffer_a.append(chars[var5]);
        }
    }

    private static void um_W_60() {
        u_i_dA = 0;
        um_R_52(0);
    }

    private static void um_R_52(int var0) {
        u_i_dA = var0;
        if (var0 == 0) {
            maybeCameraPresetParam = 150;
            cameraHeight = 256;
            cameraDistanceBehind = 750;
            u_i_fj = CameraHorizonPresets.MODE0_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 146;
            cameraDistanceBehind = 200;
            u_i_fj = CameraHorizonPresets.MODE1_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 102;
            cameraDistanceBehind = 100;
            u_i_fj = CameraHorizonPresets.MODE2_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 1280;
            cameraDistanceBehind = 450;
            u_i_fj = CameraHorizonPresets.MODE3_VALUE;
            cameraPitchOffset = 0;
        }

        appliedCameraHeight = cameraHeight;
        maybeSmoothedPlayerValue = 0;
        maybeBoostCameraLag = 0;
        maybeCameraPreset = u_i_fj;
    }

    static int um_b_223() {
        return u_i_dA;
    }

    static void um_a_73(int var0) {
        if (isRaceFinished) {
            um_R_52(0);
        }

        label261: {
            label279: {
                maybeCameraPreset = u_i_fj;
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
                        break label279;
                    }

                    var5 = 0;
                    if (raceEventType[var5] == 2) {
                        break label279;
                    }
                }

                if (playerRacer.u_i_j <= 0 && !playerRacer.u_z_c && !playerRacer.u_z_f) {
                    break label261;
                }

                var2 = var0;
                convertToSegmentFrame(playerRacer.lateralPosition, playerRacer.segmentProgress, playerRacer.segmentIndex, cameraSegment);
                if (playerRacer.driftDirection == 0) {
                    targetCameraYaw = playerRacer.u_i_m;
                    var4 = MAX_HEADING_ANGLE;
                } else {
                    targetCameraYaw = (Math.abs(playerRacer.u_i_l) + driftCameraYaw) * playerRacer.driftDirection;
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
                    int var8 = u_ai_aw[u_i_dA];
                    int var9 = u_ai_ax[u_i_dA];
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
                    u_i_dB = 0;
                }

                if (u_i_dA == 0) {
                    u_i_dB += var0;
                    if (playerRacer.u_z_d) {
                        u_i_dB += var0 << 1;
                    }

                    var4 = playerRacer.u_i_j - playerRacer.u_i_k;
                    if (playerRacer.u_i_J > 0 || maybeBoostCameraLag > 0 && playerRacer.boostTimer <= 0) {
                        var4 = -720;
                    }

                    if (playerRacer.u_i_J > 0) {
                        playerRacer.u_i_J -= var0 << 5;
                        if (playerRacer.u_i_J < 0) {
                            playerRacer.u_i_J = 0;
                            playerRacer.u_z_d = false;
                            playerRacer.u_i_K = -1;
                            maybeBoostCameraLag = 0;
                            u_i_dB = 0;
                        }
                    }

                    if ((var4 >= 0 || playerRacer.u_z_d) && playerRacer.u_i_J <= 0) {
                        if (RaceEntity.u_i_h >= playerRacer.gearTopSpeeds.length - 1
                            || playerRacer.boostTimer > 0
                            || playerRacer.u_z_d && playerRacer.u_i_J == 0) {
                            var7 = playerRacer.u_z_d ? 3200 : 300;
                            if (playerRacer.driftDirection != 0) {
                                var7 = 100;
                            }

                            boolean var10 = false;
                            if (maybeBoostCameraLag < var7) {
                                int var11 = playerRacer.gearAccelResistance[RaceEntity.u_i_h];
                                if ((var11 = var7 * u_i_dB / var11) >= var7) {
                                    if (maybeBoostCameraLag < var7) {
                                        if (maybeBoostCameraLag >> 10 == var7 >> 10) {
                                            var10 = true;
                                        }

                                        if ((var11 = um_b_234(0, var7 - maybeBoostCameraLag, CAMERA_LAG_GROW_RATE)) == 0) {
                                            maybeBoostCameraLag = var7;
                                        } else {
                                            maybeBoostCameraLag += var11;
                                        }
                                    }
                                } else if (var11 > maybeBoostCameraLag) {
                                    maybeBoostCameraLag = var11;
                                }
                            }

                            if (playerRacer.u_z_d && var10) {
                                if (!playerRacer.u_z_e) {
                                    RaceEntity.spawnProjectile(3, playerRacer, 1, false);
                                }

                                playerRacer.u_z_e = true;
                                playerRacer.consumeTrailingItem(false);
                            }
                        } else {
                            u_i_dB = 0;
                            if (maybeBoostCameraLag != 0) {
                                if ((var7 = um_b_234(0, 0 - maybeBoostCameraLag, CAMERA_LAG_RELEASE_RATE)) == 0) {
                                    maybeBoostCameraLag = 0;
                                } else {
                                    maybeBoostCameraLag += var7;
                                }
                            }
                        }
                    } else {
                        u_i_dB = 0;
                        if ((var7 = -CAMERA_LAG_PULL_SCALE * var4 / CAMERA_LAG_ACCEL_DIVISOR) > CAMERA_LAG_PULL_SCALE << 2) {
                            var7 = CAMERA_LAG_PULL_SCALE << 1;
                        }

                        maybeBoostCameraLag = um_b_234(maybeBoostCameraLag, CAMERA_LAG_MIN, var7);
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
                break label261;
            }

            int var16 = 8 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            int roadCenterLateral = RaceEntity.getRoadCenterLateral() - cameraLateral;
            var16 = var16 * roadCenterLateral / roadHalfWidth;
            um_c_273(RaceEntity.distanceInTrackUnits(playerRacer.u_i_j * 7 >> 3, var0), var16, true);
        }

        cameraPitch = um_b_234(cameraPitch, segmentSlope[cameraSegment], var0 * 6);
    }

    private static void um_X_61() {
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
        u_i_bX = 0;
        u_i_bY = 0;
        u_i_bZ = 1;
        um_W_60();
    }

    private static void um_c_273(int var0, int var1, boolean var2) {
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

    private static void um_Y_62() {
        um_f_313(0, 0);
        if (u_i_dJ != 0) {
            if ((u_i_dF & 1) != 0 && selectedEventCategory != 6) {
                for (int var0 = 0; var0 < racers.length; var0++) {
                    RaceEntity racer;
                    int var2 = (racer = racers[var0]).u_i_I;
                    int var3 = 7 + var0 * ScreenLayout.PORTRAIT_SPACING;
                    if (racer.entityKind == 0) {
                        var2 = racer.characterType;
                    }

                    AnimatedSprite sprite = menuSprites[60];
                    int var5 = var3;
                    int var6 = var2;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_169(graphics, var6, var5, 1, 0, 0, 0);
                }

                int var8;
                if (gameState != 42 && gameState != 41) {
                    var8 = u_i_dQ;
                } else {
                    var8 = ScreenLayout.POSITION_BADGE_Y_RACING;
                }

                int var9 = var8;
                var8 = ScreenLayout.POSITION_BADGE_X;
                AnimatedSprite sprite2 = menuSprites[11];
                int var11 = var8 - 2;
                int var12 = var9;
                int var13 = var11;
                int racePosition = playerRacer.racePosition;
                Graphics graphics2 = GameEngine.graphics;
                sprite2.um_a_169(graphics2, racePosition, var13, var9, 0, 0, 0);
                sprite2 = menuSprites[14];
                int var16 = playerRacer.racePosition + 17;
                Graphics graphics3 = GameEngine.graphics;
                sprite2.um_a_169(graphics3, var16, var8, var12, 0, 0, 0);
            }

            if ((u_i_dF & 512) != 0) {
                u_aod_c[1].um_a_73(0);
                AnimatedSprite sprite3 = u_aod_c[1];
                String text = GameEngine.um_b_227(45);
                sprite3.um_a_163(text, null);
                sprite3 = u_aod_c[1];
                Graphics graphics4 = GameEngine.graphics;
                String text2 = GameEngine.um_b_227(45);
                int var22 = 173 - AnimatedSprite.textWidth;
                String text3 = text2;
                Graphics g = graphics4;
                sprite3.um_a_172(g, text3, var22, 6, 20, true);
                GameEngine.graphics.setColor(16777215);
                GameEngine.graphics.fillRect(133, 25, 40, 36);
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(135, 27, 36, 32);
                k_stringBuffer_a.delete(0, k_stringBuffer_a.length());
                k_stringBuffer_a.append(playerRacer.ringCount);
                k_stringBuffer_a.append("/");
                byte var25 = 0;
                int[][] ints = eventParams[raceTrackIndex[var25]];
                var25 = 0;
                k_stringBuffer_a.append(ints[raceVariantIndex[var25]][1]);
                u_aod_c[1].um_a_73(0);
                sprite3 = u_aod_c[1];
                graphics4 = GameEngine.graphics;
                String text4 = k_stringBuffer_a.toString();
                Graphics g2 = graphics4;
                sprite3.um_a_172(g2, text4, 153, 43, 3, true);
            }

            if ((u_i_dF & 8) != 0 && selectedEventCategory != 6) {
                int var29 = ScreenLayout.LAP_COUNTER_Y;
                int var30 = ScreenLayout.LAP_COUNTER_X;
                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (playerRacer.lap > lapCount) {
                    lap = lapCount;
                }

                AnimatedSprite sprite4 = menuSprites[11];
                int var33 = lap - 1;
                Graphics graphics5 = GameEngine.graphics;
                sprite4.um_a_169(graphics5, var33, var30, var29, 0, 0, 0);
                int var35 = 16777215;
                GameEngine.graphics.setColor(var35);
                GameEngine.um_c_278(GameEngine.graphics, var30 - 10 - u_i_dP - 8, var29 - 15, u_i_dP + 8, 18);
                GameEngine.um_c_278(GameEngine.graphics, var30 + 10, var29 - 15, 24, 18);
                GameEngine.um_a_91(var30 - 10 - u_i_dP - 8 + 2, var29 - 15 + 2, u_i_dP + 8 - 4, 14, 10271218, 2712751, 32);
                GameEngine.um_a_91(var30 + 10 + 2, var29 - 15 + 2, 20, 14, 10271218, 2712751, 32);
                u_aod_c[1].um_a_73(1);
                sprite4 = u_aod_c[1];
                Graphics graphics6 = GameEngine.graphics;
                String text5 = GameEngine.um_b_227(30);
                int var38 = var30 - 10 - u_i_dP - 8 + 4;
                var29 = var29 - 15 + 4;
                int var39 = var38;
                String text6 = text5;
                Graphics g3 = graphics6;
                sprite4.um_a_172(g3, text6, var39, var29, 20, true);
                sprite4 = u_aod_c[1];
                text5 = "/" + lapCount;
                var30 = var30 + 10 + 4;
                text6 = text5;
                Graphics graphics7 = GameEngine.graphics;
                sprite4.um_a_172(graphics7, text6, var30, var29, 20, true);
            }

            if ((u_i_dF & 524288) != 0 && selectedEventCategory != 6) {
                int var43 = RaceHudLayout.RING_METER_Y_DEFAULT;
                if (gameState == 42 || gameState == 41 || gameState == 33) {
                    var43 = RaceHudLayout.RING_METER_Y_RACING;
                    if (gameState == 33) {
                        var43 = RaceHudLayout.RING_METER_Y_DEFAULT;
                    }
                }

                if (u_i_dR != playerRacer.ringCount) {
                    u_i_dR = u_i_dR + (playerRacer.ringCount - u_i_dR > 0 ? 1 : -1);
                }

                AnimatedSprite sprite5 = menuSprites[11];
                int var45 = var43 + 18;
                Graphics graphics8 = GameEngine.graphics;
                sprite5.um_a_169(graphics8, 6, 16, var45, 0, 0, 0);
                int var47 = var43 + 18;
                var45 = u_i_dR * 50 / 10;
                int var48 = var47;
                GameEngine.um_b_255(GameEngine.graphics, 16, var48, var45, 10);
                sprite5 = menuSprites[11];
                int var49 = var43 + 18;
                graphics8 = GameEngine.graphics;
                sprite5.um_a_169(graphics8, 7, 16, var49, 0, 0, 0);
                int screenHeight2 = DeviceConfig.screenHeight;
                int screenWidth2 = DeviceConfig.screenWidth;
                GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
                sprite5 = menuSprites[29];
                var49 = var43;
                graphics8 = GameEngine.graphics;
                sprite5.um_a_169(graphics8, 17, 16, var49, 0, 0, 0);
                u_aod_c[1].um_a_73(0);
                sprite5 = u_aod_c[1];
                String text7 = "X " + playerRacer.ringCount;
                screenWidth2 = var43 + 6;
                String text8 = text7;
                Graphics graphics9 = GameEngine.graphics;
                sprite5.um_a_172(graphics9, text8, 36, screenWidth2, 20, true);
            }

            if ((u_i_dF & 64) != 0) {
                drawMedalTimes();
            }

            if ((u_i_dF & 128) != 0) {
                drawMedalScores();
            }

            if ((u_i_dF & 256) != 0 && gameState == 42) {
                AnimatedSprite sprite6 = menuSprites[13];
                int var56 = RaceHudLayout.TIMER_BOX_Y;
                int var57 = RaceHudLayout.TIMER_BOX_X;
                Graphics graphics10 = GameEngine.graphics;
                sprite6.um_a_169(graphics10, 3, var57, var56, 0, 0, 0);
                formatTime(u_i_cJ, true, true, false);
                String text9;
                int var60 = (text9 = k_stringBuffer_a.toString()).indexOf(46);
                u_aod_c[1].um_a_73(1);
                sprite6 = u_aod_c[1];
                Graphics graphics11 = GameEngine.graphics;
                String text10 = text9.substring(0, var60);
                int var63 = RaceHudLayout.TIMER_BOX_X + RaceHudLayout.TIMER_SECONDS_OFFSET;
                int var64 = RaceHudLayout.TIMER_BOX_Y + 3 + 2;
                int var65 = var63;
                String text11 = text10;
                Graphics g4 = graphics11;
                sprite6.um_a_172(g4, text11, var65, var64, 20, true);
                u_aod_c[1].um_a_73(1);
                sprite6 = u_aod_c[1];
                graphics11 = GameEngine.graphics;
                text10 = text9.substring(var60);
                var63 = RaceHudLayout.TIMER_BOX_X + RaceHudLayout.TIMER_FRACTION_OFFSET;
                int var68 = RaceHudLayout.TIMER_BOX_Y + 3 + 2;
                int var69 = var63;
                String text12 = text10;
                Graphics g5 = graphics11;
                sprite6.um_a_172(g5, text12, var69, var68, 20, true);
            }

            if ((u_i_dF & 1024) != 0 && gameState == 42) {
                AnimatedSprite sprite7 = menuSprites[13];
                int var73 = RaceHudLayout.TIMER_BOX_Y;
                int var74 = RaceHudLayout.TIMER_BOX_X;
                Graphics graphics12 = GameEngine.graphics;
                sprite7.um_a_169(graphics12, 3, var74, var73, 0, 0, 0);
                formatTime(u_i_cM, true, true, false);
                String text13;
                int var77 = (text13 = k_stringBuffer_a.toString()).indexOf(46);
                u_aod_c[1].um_a_73(1);
                sprite7 = u_aod_c[1];
                Graphics graphics13 = GameEngine.graphics;
                String text14 = text13.substring(0, var77 + 1);
                int var80 = RaceHudLayout.TIMER_BOX_X + RaceHudLayout.TIMER_SECONDS_OFFSET;
                int var81 = RaceHudLayout.TIMER_BOX_Y + 3 + 2;
                int var82 = var80;
                String text15 = text14;
                Graphics g6 = graphics13;
                sprite7.um_a_172(g6, text15, var82, var81, 20, true);
                u_aod_c[1].um_a_73(1);
                sprite7 = u_aod_c[1];
                graphics13 = GameEngine.graphics;
                text14 = text13.substring(var77 + 1);
                var80 = RaceHudLayout.TIMER_BOX_X + RaceHudLayout.TIMER_FRACTION_OFFSET;
                int var85 = RaceHudLayout.TIMER_BOX_Y + 3 + 2;
                int var86 = var80;
                String text16 = text14;
                Graphics g7 = graphics13;
                sprite7.um_a_172(g7, text16, var86, var85, 20, true);
            }

            if ((u_i_dF & 2048) != 0) {
                drawBestAndCurrentTime(u_i_ca, timeAttackTime);
            }

            if ((u_i_dF & 4096) != 0 && gameState == 42) {
                char var89 = GameEngine.um_b_227(81).toCharArray()[0];
                formatThousands(driftScore, var89, false);
                u_aod_c[1].um_a_73(1);
                AnimatedSprite sprite8 = u_aod_c[1];
                Graphics graphics14 = GameEngine.graphics;
                String text17 = GameEngine.um_b_227(48) + k_stringBuffer_a.toString();
                int var93 = DeviceConfig.screenWidth >> 1;
                int var94 = DeviceConfig.screenHeight >> 1;
                int var95 = var93;
                String text18 = text17;
                Graphics g8 = graphics14;
                sprite8.um_a_172(g8, text18, var95, var94, 17, true);
            }

            if ((u_i_dF & 131072) != 0) {
                if (gameState == 42) {
                    if (isStopAndGoPenaltyActive) {
                        GameEngine.um_d_285(Integer.MIN_VALUE);
                        GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                    }

                    AnimatedSprite sprite9 = menuSprites[36];
                    int var99 = RaceHudLayout.TRAFFIC_LIGHT_X;
                    int stopAndGoLightFrame2 = stopAndGoLightFrame;
                    Graphics graphics15 = GameEngine.graphics;
                    sprite9.um_a_169(graphics15, stopAndGoLightFrame2, var99, 50, 0, 0, 0);
                }

                drawBestAndCurrentTime(u_i_ca, stopAndGoTime);
            }

            if ((u_i_dF & 262144) != 0 && gameState == 42) {
                char var102 = GameEngine.um_b_227(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var102, false);
                String text19 = GameEngine.um_b_227(48) + k_stringBuffer_a.toString();
                u_aod_c[1].um_a_73(1);
                AnimatedSprite sprite10 = u_aod_c[1];
                int var105 = DeviceConfig.screenWidth >> 1;
                int var106 = DeviceConfig.screenHeight >> 1;
                int var107 = var105;
                String text20 = text19;
                Graphics graphics16 = GameEngine.graphics;
                sprite10.um_a_172(graphics16, text20, var107, var106, 17, true);
            }

            if ((u_i_dF & 8192) != 0 && gameState == 42) {
                AnimatedSprite sprite11 = menuSprites[13];
                int var111 = RaceHudLayout.TIMER_BOX_Y;
                int var112 = RaceHudLayout.TIMER_BOX_X;
                Graphics graphics17 = GameEngine.graphics;
                sprite11.um_a_169(graphics17, 3, var112, var111, 0, 0, 0);
                formatTime(maybeEventTimerEvent9, true, true, false);
                String text21;
                int var115 = (text21 = k_stringBuffer_a.toString()).indexOf(46);
                u_aod_c[1].um_a_73(1);
                sprite11 = u_aod_c[1];
                Graphics graphics18 = GameEngine.graphics;
                String text22 = text21.substring(0, var115 + 1);
                int var118 = RaceHudLayout.TIMER_BOX_X + RaceHudLayout.TIMER_SECONDS_OFFSET;
                int var119 = RaceHudLayout.TIMER_BOX_Y + 3 + 2;
                int var120 = var118;
                String text23 = text22;
                Graphics g9 = graphics18;
                sprite11.um_a_172(g9, text23, var120, var119, 20, true);
                u_aod_c[1].um_a_73(1);
                sprite11 = u_aod_c[1];
                graphics18 = GameEngine.graphics;
                text22 = text21.substring(var115 + 1);
                var118 = RaceHudLayout.TIMER_BOX_X + RaceHudLayout.TIMER_FRACTION_OFFSET;
                int var123 = RaceHudLayout.TIMER_BOX_Y + 3 + 2;
                int var124 = var118;
                String text24 = text22;
                Graphics g10 = graphics18;
                sprite11.um_a_172(g10, text24, var124, var123, 20, true);
            }

            if ((u_i_dF & 65536) != 0) {
                if (u_i_dK >= 0) {
                    int var127;
                    formatTime(var127 = u_ai_ay[u_i_dK], true, true, false);
                    u_aod_c[1].um_a_73(1);
                    AnimatedSprite sprite12 = u_aod_c[1];
                    Graphics graphics19 = GameEngine.graphics;
                    String text25 = k_stringBuffer_a.toString();
                    Graphics g11 = graphics19;
                    sprite12.um_a_172(g11, text25, 145, 110, 24, true);
                    if (++u_i_dL > 50) {
                        u_i_dL = 0;
                        u_i_dK = -1;
                    }
                }

                if (u_i_dM >= 0) {
                    int var132 = u_ai_ay[u_i_dM + 1] - u_ai_ay[u_i_dM];
                    if (u_ai_ay[u_i_dM + 2] > 0) {
                        var132 = -var132;
                        u_aod_c[1].um_a_73(2);
                    } else {
                        u_aod_c[1].um_a_73(0);
                    }

                    formatTime(var132, true, true, true);
                    AnimatedSprite sprite13 = u_aod_c[1];
                    Graphics graphics20 = GameEngine.graphics;
                    String text26 = k_stringBuffer_a.toString();
                    Graphics g12 = graphics20;
                    sprite13.um_a_172(g12, text26, 145, 130, 24, true);
                    if (++u_i_dN > 50) {
                        u_i_dN = 0;
                        u_i_dM = -1;
                    }
                }
            }

            if ((u_i_dF & 1048576) != 0) {
                int var137 = playerRacer.u_i_L;
                int var138 = playerRacer.u_i_L;
                int lastUsedItem = playerRacer.lastUsedItem;
                int var140 = ((selectedEventCategory != 6) ? 1 : 0);
                int var141 = RaceHudLayout.ITEM_BOX_Y;
                if (var137 != -1) {
                    AnimatedSprite sprite14 = menuSprites[25];
                    int var143 = var141;
                    int var144 = RaceHudLayout.ITEM_BOX_X;
                    Graphics graphics21 = GameEngine.graphics;
                    sprite14.um_a_169(graphics21, 18, var144, var143, 0, 0, 0);
                    if (var138 == 8) {
                        var138 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                    }

                    sprite14 = menuSprites[25];
                    int var146 = var141;
                    var144 = RaceHudLayout.ITEM_BOX_X;
                    lastUsedItem = var138;
                    Graphics graphics22 = GameEngine.graphics;
                    sprite14.um_a_169(graphics22, lastUsedItem, var144, var146, 0, 0, 0);
                    if (playerRacer.itemRouletteTimer <= 0 && (var140 != 0)) {
                        u_aod_c[1].um_a_73(0);
                        sprite14 = u_aod_c[1];
                        Graphics graphics23 = GameEngine.graphics;
                        String text27 = GameEngine.um_b_227(var137 + 82);
                        int var150 = ScreenLayout.LAP_COUNTER_X + 35;
                        var144 = ScreenLayout.LAP_COUNTER_Y + 22;
                        var141 = var150;
                        String text28 = text27;
                        Graphics g13 = graphics23;
                        sprite14.um_a_172(g13, text28, var141, var144, 24, true);
                    }
                } else if (lastUsedItem != -1 && playerRacer.lastUsedItemTimer > 0) {
                    var138 = lastUsedItem;
                    AnimatedSprite sprite15 = menuSprites[25];
                    int var154 = var141;
                    int var155 = RaceHudLayout.ITEM_BOX_X;
                    Graphics graphics24 = GameEngine.graphics;
                    sprite15.um_a_169(graphics24, 18, var155, var154, 0, 0, 0);
                    if ((u_i_C & 1) == 1) {
                        if (var138 == 8) {
                            var138 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                        }

                        sprite15 = menuSprites[25];
                        var155 = var141;
                        int var157 = RaceHudLayout.ITEM_BOX_X;
                        var141 = var138;
                        Graphics graphics25 = GameEngine.graphics;
                        sprite15.um_a_169(graphics25, var141, var157, var155, 0, 0, 0);
                        if (((var140) != 0)) {
                            u_aod_c[1].um_a_73(0);
                            sprite15 = u_aod_c[1];
                            Graphics graphics26 = GameEngine.graphics;
                            String text29 = GameEngine.um_b_227(lastUsedItem + 82);
                            int var161 = ScreenLayout.LAP_COUNTER_X + 35;
                            int var162 = ScreenLayout.LAP_COUNTER_Y + 22;
                            var141 = var161;
                            String text30 = text29;
                            Graphics g14 = graphics26;
                            sprite15.um_a_172(g14, text30, var141, var162, 24, true);
                        }
                    }

                    playerRacer.lastUsedItemTimer = playerRacer.lastUsedItemTimer - frameDeltaFixed;
                }

                if (playerRacer.u_i_M != -1 && (var140 != 0)) {
                    byte var165 = 82;
                    switch (playerRacer.u_i_M) {
                        case 3:
                            var165 = 82;
                            break;
                        case 4:
                            var165 = 85;
                            break;
                        case 5:
                            var165 = 88;
                    }

                    u_aod_c[1].um_a_73(0);
                    AnimatedSprite sprite16 = u_aod_c[1];
                    Graphics graphics27 = GameEngine.graphics;
                    String text31 = GameEngine.um_b_227(var165);
                    int var169 = ScreenLayout.LAP_COUNTER_X + 35;
                    var141 = ScreenLayout.LAP_COUNTER_Y + 22;
                    var140 = var169;
                    String text32 = text31;
                    Graphics g15 = graphics27;
                    sprite16.um_a_172(g15, text32, var140, var141, 24, true);
                }
            }
        }
    }

    static int drawSpriteFrameAndMeasure(AnimatedSprite sprite, int var1, int var2, int var3, int var4) {
        var1 = var2 + 0;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_169(graphics, var1, var3, var4, 0, 0, 0);
        sprite.um_a_211(u_ai_bb, var1, 0, 0, 0);
        int var6;
        int var7;
        return Math.abs(var6 = u_ai_bb[0]) + Math.abs(var7 = u_ai_bb[2]);
    }

    private static boolean um_l_356(int var0) {
        return 2 == u_i_dJ;
    }

    private static void um_S_54(int var0) {
        switch (var0) {
            case 0:
            case 1:
                u_i_dI = 100;
                u_i_dH = 800;
                break;
            case 2:
                u_i_dI = 0;
                u_i_dH = 0;
        }

        u_i_dJ = var0;
    }

    private static void um_T_56(int var0) {
        if (playerRacer.segmentIndex != u_i_dG) {
            u_i_dG = playerRacer.segmentIndex;
        }

        switch (u_i_dJ) {
            case 1:
                u_i_dH -= var0;
                u_i_dI = 100 * u_i_dH / 800;
                if (u_i_dH <= 0) {
                    u_i_dH = 0;
                    um_S_54(2);
                    return;
                }
                break;
            case 2:
                if ((u_i_dF & 4) != 0) {
                    var0 = var0;
                    if (u_i_fk > 0) {
                        u_i_fk -= var0;
                        if (u_i_fl > 0) {
                            u_i_fl -= var0;
                            return;
                        }

                        u_z_Z = !u_z_Z;
                        u_i_fl = RaceHudLayout.TIMER_BLINK_PERIOD;
                    }
                }
        }
    }

    static final int um_a_78(int var0, int var1) {
        if (u_aaas_a != null) {
            short var2 = 0;
            short[][] shorts = u_aaas_a[raceTrackIndex[var2]];
            var2 = (byte)0;
            if (shorts[raceVariantIndex[var2]] != null) {
                if (var1 >= 1 && var1 <= lapCount) {
                    var0 += (var1 - 1) * segmentCount;
                    var2 = (byte)0;
                    shorts = u_aaas_a[raceTrackIndex[var2]];
                    var2 = (byte)0;
                    var1 = shorts[raceVariantIndex[var2]].length - 1;
                    int var4 = 0;
                    var1 = var1;
                    int var5 = -1;

                    while (var4 <= var1) {
                        int var6 = var4 + (var1 - var4 >> 1);
                        var2 = (byte)0;
                        shorts = u_aaas_a[raceTrackIndex[var2]];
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
        if (u_ai_ay != null) {
            var0 *= 3;
            if (u_ai_ay[var0] == 0) {
                u_ai_ay[var0] = var1;
                if (var2) {
                    u_ai_ay[var0 + 2] = 1;
                    u_i_dK = var0;
                    u_i_dL = 0;
                } else {
                    u_ai_ay[var0 + 2] = -1;
                }
            } else {
                if (!var2 && u_ai_ay[var0 + 2] == 1 && u_ai_ay[var0 + 1] == 0 || var2 && u_ai_ay[var0 + 2] != 1) {
                    u_ai_ay[var0 + 1] = var1;
                    if (var2) {
                        u_i_dK = var0 + 1;
                        u_i_dL = 0;
                    }

                    u_i_dM = var0;
                    u_i_dN = 0;
                }
            }
        }
    }

    static int findMiniMapPoint(int var0, int var1) {
        if (var0 >= u_as_j[(u_i_dO - 1) * 3]) {
            return u_i_dO - 1;
        }

        if (u_as_j[var1 * 3] > var0) {
            var1 = 0;
        }

        short var2;
        do {
            if (++var1 >= u_i_dO) {
                var1 = 0;
            }
        } while ((var2 = u_as_j[var1 * 3]) <= var0);

        return var1 == 0 ? u_i_dO - 1 : var1 - 1;
    }

    static RaceEntity um_c_264(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (racers[var1].racePosition == var0) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void drawMedalTimes() {
        for (int var0 = 0; var0 < 3; var0++) {
            AnimatedSprite sprite = menuSprites[13];
            int var2 = var0 + 0;
            int var3 = RaceHudLayout.MEDAL_ROW_TOP + var0 * RaceHudLayout.MEDAL_ROW_PITCH;
            int var4 = RaceHudLayout.MEDAL_ICON_X;
            int var5 = var2;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, var5, var4, var3, 0, 0, 0);
            byte var7 = 0;
            int[][] ints = eventParams[raceTrackIndex[var7]];
            var7 = 0;
            formatTime(milliToFixed(ints[raceVariantIndex[var7]][var0 + 1]), true, true, false);
            u_aod_c[1].um_a_73(1);
            sprite = u_aod_c[1];
            Graphics graphics2 = GameEngine.graphics;
            String text = k_stringBuffer_a.toString();
            int var11 = RaceHudLayout.MEDAL_ICON_X + RaceHudLayout.MEDAL_TEXT_OFFSET + 70;
            var3 = RaceHudLayout.MEDAL_ROW_TOP + var0 * RaceHudLayout.MEDAL_ROW_PITCH + 2;
            var4 = var11;
            String text2 = text;
            graphics = graphics2;
            sprite.um_a_172(graphics, text2, var4, var3, 24, true);
        }
    }

    private static void drawMedalScores() {
        for (int var0 = 0; var0 < 3; var0++) {
            AnimatedSprite sprite = menuSprites[13];
            int var2 = var0 + 0;
            int var3 = RaceHudLayout.MEDAL_ROW_TOP + var0 * RaceHudLayout.MEDAL_ROW_PITCH;
            int var4 = RaceHudLayout.MEDAL_ICON_X;
            int var5 = var2;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, var5, var4, var3, 0, 0, 0);
            char var7 = GameEngine.um_b_227(81).toCharArray()[0];
            u_aod_c[1].um_a_73(1);
            byte var8 = 0;
            int[][] ints = eventParams[raceTrackIndex[var8]];
            byte var10 = 0;
            formatThousands(ints[raceVariantIndex[var10]][var0 + 1], var7, false);
            sprite = u_aod_c[1];
            Graphics graphics2 = GameEngine.graphics;
            String text = k_stringBuffer_a.toString();
            int var13 = RaceHudLayout.MEDAL_ICON_X + RaceHudLayout.MEDAL_TEXT_OFFSET + 50;
            var3 = RaceHudLayout.MEDAL_ROW_TOP + var0 * RaceHudLayout.MEDAL_ROW_PITCH + 2;
            var4 = var13;
            String text2 = text;
            graphics = graphics2;
            sprite.um_a_172(graphics, text2, var4, var3, 24, true);
        }
    }

    private static void drawBestAndCurrentTime(int var0, int var1) {
        if (gameState == 42) {
            AnimatedSprite sprite = u_aod_c[1];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_227(46);
            int var5 = RaceHudLayout.MEDAL_ICON_X + RaceHudLayout.MEDAL_TEXT_OFFSET - 5;
            int var6 = RaceHudLayout.MEDAL_ROW_TOP;
            int var7 = var5;
            String text2 = text;
            Graphics g = graphics;
            sprite.um_a_172(g, text2, var7, var6, 24, true);
            formatTime(var0, true, true, false);
            u_aod_c[1].um_a_73(1);
            sprite = u_aod_c[1];
            graphics = GameEngine.graphics;
            text = k_stringBuffer_a.toString();
            var5 = DeviceConfig.screenWidth - 5;
            var7 = RaceHudLayout.MEDAL_ROW_TOP;
            int var10 = var5;
            String text3 = text;
            Graphics g2 = graphics;
            sprite.um_a_172(g2, text3, var10, var7, 24, true);
            sprite = u_aod_c[1];
            graphics = GameEngine.graphics;
            text = GameEngine.um_b_227(47);
            var5 = RaceHudLayout.MEDAL_ICON_X + RaceHudLayout.MEDAL_TEXT_OFFSET - 5;
            var7 = RaceHudLayout.MEDAL_ROW_TOP + RaceHudLayout.MEDAL_ROW_PITCH;
            int var13 = var5;
            String text4 = text;
            g2 = graphics;
            sprite.um_a_172(g2, text4, var13, var7, 24, true);
            formatTime(var1, true, true, false);
            String text5 = k_stringBuffer_a.toString();
            u_aod_c[1].um_a_73(1);
            sprite = u_aod_c[1];
            var5 = DeviceConfig.screenWidth - 5;
            int var16 = RaceHudLayout.MEDAL_ROW_TOP + RaceHudLayout.MEDAL_ROW_PITCH;
            int var17 = var5;
            String text6 = text5;
            Graphics graphics2 = GameEngine.graphics;
            sprite.um_a_172(graphics2, text6, var17, var16, 24, true);
        }
    }

    private static void um_U_58(int var0) {
        u_i_T = -1;
        u_i_dS = 20;
        u_i_dT = -20;
        short var1 = 1000;
        switch (var0) {
            case 0:
                u_i_T = 2;
                u_i_S = 6;
                break;
            case 1:
                u_i_T = 5;
                u_i_S = 6;
                break;
            case 2:
                u_i_T = 4;
                u_i_S = 6;
                break;
            case 3:
                u_i_T = 3;
                u_i_S = 6;
                u_aoj_a = new AlphaSpriteAnimator[5];

                for (int var2 = 0; var2 < 5; var2++) {
                    UCls_s.um_b_235(24, var2 + 8, 1);
                    u_aoj_a[var2] = new AlphaSpriteAnimator(false);
                    u_aoj_a[var2].um_a_85(24, var2 + 8, 1000, 0);
                }

                u_i_dS >>= 1;
                u_i_dT >>= 1;
                break;
            case 4:
                u_i_T = 6;
                u_i_S = 6;
                break;
            case 5:
                u_i_T = 13;
                u_i_S = 6;
                var1 = 7000;
                break;
            default:
                u_i_T = -1;
                u_i_S = 6;
        }

        u_i_R = roadHalfWidth;
        u_i_Q = -roadHalfWidth;
        if (u_i_T >= 0) {
            UCls_l.um_b_235(24, u_i_T, 4);
            (u_og_a = new UCls_g(false)).um_a_85(24, u_i_T, var1, -1);
        }
    }

    static void releaseTrackHazard() {
        UCls_l.um_b_232(24, u_i_T);
        u_og_a = null;

        for (int var0 = 0; var0 < 5; var0++) {
            UCls_s.um_c_268(24, var0 + 8);
        }

        u_aoj_a = null;
    }

    private static void convertBoostPadImages() {
        for (int var0 = 0; var0 < 3; var0++) {
            if (u_aimage_a[var0] == null) {
                return;
            }

            int var1 = u_aimage_a[var0].getWidth();
            int var2 = u_aimage_a[var0].getHeight();
            u_aai_j[var0] = new int[var1 * var2];
            getImageRgb(u_aimage_a[var0], u_aai_j[var0], 0, var1, 0, 0, var1, var2);

            for (int var3 = 0; var3 < u_aai_j[var0].length; var3++) {
                if ((u_aai_j[var0][var3] & 16777215) == 16711935) {
                    u_aai_j[var0][var3] = u_aai_j[var0][var3] & 16777215;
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
                um_a_212(u_aai_j[2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
                return;
            }

            var2 = u_i_ay >> 4 & 1;
            var2 = Math.max(0, Math.min(var2, 1));
            um_a_212(u_aai_j[var2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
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
                    int var6 = um_b_234(0, 170, GameEngine.FIXED_ONE * var5 / 20);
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

    private static void um_ac_219() {
        if (u_as_l == null) {
            u_as_l = new short[100];
            u_as_m = new short[100];
            u_ab_o = new byte[100];
            u_ab_p = new byte[100];
            u_ab_q = new byte[100];
            u_ai_aA = new int[100];
            u_ai_aB = new int[100];
            u_as_n = new short[100];
            u_as_o = new short[100];
            u_ai_aC = new int[100];
            u_ai_aD = new int[100];
            u_ai_aE = new int[100];
            u_ai_aF = new int[10];
        }

        u_i_dX = playerRacer.getTopSpeed() / 7;

        for (int var0 = 0; var0 < 10; var0++) {
            u_ai_aF[var0] = menuSprites[57].um_a_68(var0);
        }

        u_i_dU = 0;
        u_i_dW = UIfc_n.u_ai_r[0];
        u_i_dV = UIfc_n.u_ai_u[0];

        for (int var1 = 0; var1 < u_i_dV; var1++) {
            int var2 = var1 / 14;
            int var3 = var1 % 14;
            var2 %= UIfc_n.u_ai_s.length;
            if (var1 % 2 != 0) {
                GameEngine.randomRange(0, 3);
            }

            u_ai_aE[var1] = GameEngine.randomRange(0, u_ai_aF[0]);
            u_ai_aC[var1] = UIfc_n.u_i_q * var3 + UIfc_n.u_ai_s[var2];
            u_as_n[var1] = 0;
            if ((var2 = GameEngine.randomRange(0, 100)) < 2) {
                u_as_n[var1] = 5;
            } else if (var2 < 4) {
                u_as_n[var1] = 4;
            } else if (var2 < 8) {
                u_as_n[var1] = 3;
            } else if (var2 < 12) {
                u_as_n[var1] = 2;
            } else if (var2 < 30) {
                u_as_n[var1] = 1;
            }

            u_ai_aA[var1] = GameEngine.randomRange(-(roadHalfWidth + 300), roadHalfWidth + 300);
            u_ai_aB[var1] = GameEngine.randomRange(0, 1024);
            u_as_o[var1] = (short)GameEngine.randomRange(0, 3);
        }
    }

    private static void um_ad_220() {
        if (u_z_U) {
            try {
                switch (u_i_dZ) {
                    case 0:
                        return;
                    case 1:
                        if (u_z_V) {
                            int var0 = u_i_ei;
                            int var1 = u_i_eh;
                            int var2 = 0;
                            int length = UIfc_n.u_ai_x.length;

                            for (int var4 = 0; var4 < length; var4++) {
                                int var5 = UIfc_n.u_ai_x[var4] + var1;
                                if (var4 > 0) {
                                    var2 += u_i_eg * (UIfc_n.u_ai_x[var4] - UIfc_n.u_ai_x[var4 - 1]) / (UIfc_n.u_ai_x[1] - UIfc_n.u_ai_x[0]);
                                }

                                int var6 = var0 - var2;
                                AnimatedSprite sprite = menuSprites[58];
                                int var8 = var4 + 0;
                                int var9 = var5;
                                int var10 = var6;
                                var6 = var8;
                                Graphics graphics = GameEngine.graphics;
                                sprite.um_a_169(graphics, var6, var10, var9, 0, 0, 0);
                            }
                        }

                        return;
                    case 2:
                        Graphics graphics2 = GameEngine.graphics;
                        int var13 = DeviceConfig.screenWidth >> 1;
                        int var14 = (DeviceConfig.screenHeight << 2) / 9;
                        int var15;
                        int var16 = Math.min(var15 = playerRacer.u_i_j / u_i_dX, 6);

                        for (int var17 = 0; var17 < u_i_dV; var17++) {
                            int var18 = var17 % 14;
                            if (u_ai_aE[var17] >= 0 && u_ai_aE[var17] < u_ai_aF[u_ai_aD[var17]]) {
                                int var19 = 0;
                                if (var18 < 7) {
                                    var19 = 1;
                                }

                                AnimatedSprite sprite2 = menuSprites[57];
                                int var21 = u_ai_aD[var17];
                                int var22 = u_ai_aE[var17];
                                int var23 = u_ai_aC[var17];
                                byte var24 = (byte)var19;
                                var19 = var23;
                                var18 = var22;
                                int var25 = var21;
                                Graphics g = graphics2;
                                sprite2.um_a_170(g, var25, var18, var19, 0, var24, 0, 0);
                            } else if (u_ai_aE[var17] == u_ai_aF[u_ai_aD[var17]]) {
                                u_ai_aE[var17] = 0;
                                u_ai_aD[var17] = UIfc_n.u_ai_w[var16 * 14 + var18];
                            }

                            u_ai_aE[var17]++;
                        }

                        int var27;
                        int var28 = (var27 = playerRacer.u_i_j * 100 / playerRacer.getTopSpeed()) / 20;

                        for (int var29 = 0; var29 < u_i_dW; var29++) {
                            if (u_ab_o[var29] >= 0) {
                                var16 = u_ab_p[var29] == 1 ? 0 : 17 - u_ab_o[var29];
                                AnimatedSprite sprite3 = menuSprites[56];
                                byte var31 = u_ab_p[var29];
                                short var32 = u_as_l[var29];
                                short var33 = u_as_m[var29];
                                byte var34 = u_ab_q[var29];
                                short var35 = var33;
                                short var36 = var32;
                                int var37 = var16;
                                byte var38 = var31;
                                Graphics g2 = graphics2;
                                sprite3.um_a_170(g2, var38, var37, var36, var35, var34, 0, 0);
                                u_ab_o[var29] = (byte)(u_ab_o[var29] - (var28 + 1));
                                if (u_ab_o[var29] < 0) {
                                    u_b_c--;
                                }
                            }
                        }

                        for (int i = Math.max(var28 * 5, 1); i > 0; i--) {
                            var15 = GameEngine.randomRange(0, u_i_dW);
                            if (u_ab_o[var15] < 0 && u_b_c < u_i_dW) {
                                u_ab_o[var15] = 17;
                                u_as_l[var15] = (short)GameEngine.randomRange(0, 0 + u_i_fe);
                                u_as_m[var15] = (short)GameEngine.randomRange(0, 0 + u_i_ff);
                                if (var27 < 15) {
                                    u_ab_p[var15] = (byte)GameEngine.randomRange(0, 2);
                                    u_ab_q[var15] = 0;
                                } else {
                                    if (u_as_m[var15] < UIfc_n.u_i_o || u_as_m[var15] > DeviceConfig.screenHeight - UIfc_n.u_i_o) {
                                        u_ab_p[var15] = 2;
                                    } else if (u_as_l[var15] >= UIfc_n.u_i_p && u_as_l[var15] <= DeviceConfig.screenWidth - UIfc_n.u_i_p) {
                                        u_ab_p[var15] = 1;
                                    } else {
                                        u_ab_p[var15] = 3;
                                    }

                                    u_ab_q[var15] = 0;
                                    if (u_as_l[var15] < var13 && u_as_m[var15] < var14) {
                                        u_ab_q[var15] = 3;
                                    } else if (u_as_l[var15] > var13 && u_as_m[var15] < var14) {
                                        u_ab_q[var15] = 2;
                                    } else if (u_as_l[var15] < var13 && u_as_m[var15] > var14) {
                                        u_ab_q[var15] = 1;
                                    }
                                }

                                u_b_c++;
                            }
                        }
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
            var1 -= u_i_ap;
        }

        return var1;
    }

    static int getRightRoadEdge(int var0) {
        int roadHalfWidth2 = roadHalfWidth;
        if ((segmentRoadFlags[var0] >>> 1 & 1) != 0) {
            roadHalfWidth2 -= laneWidth;
        }

        if ((segmentRoadFlags[var0] >>> 4 & 3) != 0) {
            roadHalfWidth2 += u_i_ap;
        }

        return roadHalfWidth2;
    }

    private static int um_j_343(int var0, int var1) {
        int var2;
        if ((var2 = um_f_309(var0)) != -1) {
            if (var1 <= 0) {
                var0 = var2;
                var0 = maybeBranchTableA[var0 + 2];
            } else {
                var0 = var2;
                var0 = maybeBranchTableA[var0 + 3];
            }

            var0--;
        } else if ((var2 = um_g_317(var0)) != -1) {
            var0 = var2;
            var0 = maybeBranchTableB[var0 + 2];
            var0--;
        }

        return var0;
    }

    static boolean maybeMoveLaterallyWithWalls(int var0, int var1, int var2, int var3, int var4, boolean var5) {
        int var6 = 0;
        int var7 = 0;
        byte var8 = 0;
        boolean var9 = false;
        int var10 = -roadHalfWidth - u_i_ap - cameraDistanceBehind;
        int var11 = roadHalfWidth + u_i_ap + cameraDistanceBehind;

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

                var0 = um_j_343(var15, playerRacer.lateralPosition);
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
                            var0 = um_j_343(var17, playerRacer.lateralPosition);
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

                    var0 = um_j_343(var17, playerRacer.lateralPosition);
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

    private static void um_g_322(int var0, int var1, int var2, int var3) {
        boolean var4 = false;
        int var5 = var3;
        int var6 = u_i_ec;
        int var7 = u_i_ec;
        var3 = u_i_eb;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        int var8 = 0;
        int var9 = 0;
        int[][] ints = u_aaai_e[var0];

        for (int var11 = 0; var11 <= 36; var11++) {
            int var12 = var11 % 36;
            int var13 = (GameEngine.u_i_c2 >> 4) + ints[0][var12];
            int var14 = ints[1][var12];
            int var15 = ints[2][var12];
            var12 = GameEngine.fixedMultiply(var14, GameEngine.cos(var13 - GameEngine.ANGLE_90));
            var15 = var15;
            var13 = GameEngine.fixedMultiply(var14, GameEngine.cos(var13));
            int var16 = GameEngine.fixedMultiply(var15, GameEngine.cos(u_i_ed));
            var15 = u_i_ed;
            var16 = GameEngine.subtractInt(var16, GameEngine.fixedMultiply(var13, GameEngine.cos(u_i_ed - GameEngine.ANGLE_90)));
            var15 = u_i_ed;
            var15 = GameEngine.addInt(
                GameEngine.fixedMultiply(var16, GameEngine.cos(u_i_ed - GameEngine.ANGLE_90)), GameEngine.fixedMultiply(var13, GameEngine.cos(u_i_ed))
            );
            var13 = GameEngine.addInt(var3, var13);
            var12 = GameEngine.fixedDivide(GameEngine.fixedMultiply(var12, var7), var13);
            var15 = GameEngine.fixedDivide(GameEngine.fixedMultiply(var15, var6), var13);
            var12 = var1 + GameEngine.fixedToInt(var12);
            var15 = var2 - GameEngine.fixedToInt(var15);
            if (var11 > 0) {
                GameEngine.graphics.setColor(var5);
                GameEngine.graphics.drawLine(var8, var9 - 1, var12, var15 - 1);
                GameEngine.graphics.drawLine(var8, var9, var12, var15);
                GameEngine.graphics.drawLine(var8, var9 + 1, var12, var15 + 1);
                GameEngine.graphics.drawLine(var8 + 1, var9, var12 + 1, var15);
            }

            var8 = var12;
            var9 = var15;
        }
    }

    private static void um_ae_221() {
        while (u_i_bf < 92 && !u_az_c[u_i_bf << 2]) {
            u_i_bf++;
            u_i_bi++;
        }

        if (u_i_bf < 92) {
            int var0 = 0;
            var0 = u_i_bf;
            u_aod_b[var0] = loadSpriteSimple(var0, false, 0, -1);
            u_i_bf++;
            u_i_be--;
        } else {
            u_i_bf = 0;
            GameEngine.closePackStream();
        }
    }

    private static void prepareRaceSprites() {
        for (int var0 = 0; var0 < 92; var0++) {
            if (u_az_c[var0 << 2]) {
                if (u_az_c[(var0 << 2) + 1]) {
                    UCls_s.um_b_243(var0, 0, null, 4, true);
                } else if (u_az_c[(var0 << 2) + 2]) {
                    AnimatedSprite sprite;
                    int var2 = (sprite = u_aod_b[var0]).um_a_64();

                    for (int var3 = 0; var3 < var2; var3++) {
                        UCls_s.um_a_117(var0, var3, null, true, false);
                    }
                } else {
                    AnimatedSprite sprite2;
                    int var5 = (sprite2 = u_aod_b[var0]).um_a_64();

                    for (int var6 = 0; var6 < var5; var6++) {
                        UCls_s.um_a_115(var0, var6, null, 4, true);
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
                u_i_ac = -u_aas_f[var2][1] + var3;
                u_i_ad = -u_aas_f[var2][0] + var3;
            } else {
                var3 = ((getRightLaneBlockEdge(var1)));
                u_i_ac = u_aas_f[var2][0] + var3;
                u_i_ad = u_aas_f[var2][1] + var3;
            }

            return true;
        } else {
            return false;
        }
    }

    private static void drawSceneryObjectIfVisible(int var0, int var1, int var2) {
        if (segmentRoadsideImage[(slotSegmentIndex[var1] << 1) + 1] != 6) {
            um_h_330(var0, var1, var2, var0 & 3072);
        }
    }

    public static boolean isEventObjectForCurrentVariant(int var0) {
        var0 = (var0 & 3840) >> 8;
        byte var1 = 0;
        return raceVariantIndex[var1] == var0;
    }

    public static int um_v_389(int var0) {
        var0 &= 255;
        byte var1 = 0;
        int[][] ints = eventExtraInts[raceTrackIndex[var1]];
        var1 = 0;
        int var3;
        return ((var3 = ints[raceVariantIndex[var1]][var0]) & 32768) != 0 ? playerRacer.lap : (var3 & 28672) >> 12;
    }

    private static void um_h_330(int var0, int var1, int var2, int var3) {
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

        int var14 = u_ai_aW[var4];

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
                            var31 = var30 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aR[var1] : u_ai_aS[var1]);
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

                                    UCls_s.um_a_73(var42 >> 8 & 0xFF);
                                    if (var51 == var48 && var48 == var45) {
                                        int var65 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var39;
                                        int var66 = Math.abs(var38) * var65 / UCls_s.um_a_103(var42 & 0xFF, 0, 0, GameEngine.FIXED_ONE, true);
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

                                        UCls_s.um_a_100(var67, 0, var66, var68, var57, var63 ? 1 : 0, true, 0, false);
                                    } else {
                                        UCls_s.um_a_94(var42 & 0xFF, 0, var56, var58, var57, var59, var60, var61, var63 ? 1 : 0, true);
                                    }

                                    UCls_s.um_b_224();
                                }
                            } else {
                                int var72 = 0;
                                if (var51 > k_i_dI) {
                                    var72 = (var51 - k_i_dI << 8) / (10240 - k_i_dI);
                                }

                                if (var72 != 0) {
                                    if ((var41 & 512) != 0) {
                                        var42 = blendColors(getSunGlareColorFor(u_i_eg, (var52 + var49 + var46) / 3, k_i_dG), var42, var72);
                                    } else {
                                        var42 = blendColors(um_k_350(u_i_eg, (var52 + var49 + var46) / 3), var42, var72);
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
                                        fillTriangleClipped(var104, var105, var106, var107, var108, var109);
                                        var106 = var108;
                                        var107 = var109;
                                        var46 = var102 + ((var96 << DeviceConfig.fixedPointShift) / var98 * var101 >> DeviceConfig.fixedPointShift);
                                        var44 = var103 + ((var100 << DeviceConfig.fixedPointShift) / var98 * var101 >> DeviceConfig.fixedPointShift);
                                        var108 = screenCenterX + var46 * maybeCameraPresetParam / 10;
                                        var109 = maybeCameraPreset - var44 * maybeCameraPresetParam / 10;
                                        fillTriangleClipped(var104, var105, var106, var107, var108, var109);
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
                                        fillTriangleClipped(var119, var120, var121, var122, var123, var124);
                                        var123 = var121;
                                        var124 = var122;
                                        var49 = var117 + ((var110 << DeviceConfig.fixedPointShift) / var112 * var116 >> DeviceConfig.fixedPointShift);
                                        var47 = var118 + ((var114 << DeviceConfig.fixedPointShift) / var112 * var116 >> DeviceConfig.fixedPointShift);
                                        var121 = screenCenterX + var49 * maybeCameraPresetParam / 10;
                                        var122 = maybeCameraPreset - var47 * maybeCameraPresetParam / 10;
                                        fillTriangleClipped(var119, var120, var121, var122, var123, var124);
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
                                        fillTriangleClipped(var134, var135, var136, var137, var138, var139);
                                        var134 = var138;
                                        var135 = var139;
                                        var46 = var132 + ((var126 << DeviceConfig.fixedPointShift) / var128 * var131 >> DeviceConfig.fixedPointShift);
                                        var44 = var133 + ((var130 << DeviceConfig.fixedPointShift) / var128 * var131 >> DeviceConfig.fixedPointShift);
                                        var138 = screenCenterX + var46 * maybeCameraPresetParam / 10;
                                        var139 = maybeCameraPreset - var44 * maybeCameraPresetParam / 10;
                                        fillTriangleClipped(var134, var135, var136, var137, var138, var139);
                                        continue;
                                    }
                                }

                                int var140 = screenCenterX + var52 * maybeCameraPresetParam / var51;
                                int var141 = maybeCameraPreset - var50 * maybeCameraPresetParam / var51;
                                int var142 = screenCenterX + var49 * maybeCameraPresetParam / var48;
                                int var143 = maybeCameraPreset - var47 * maybeCameraPresetParam / var48;
                                int var144 = screenCenterX + var46 * maybeCameraPresetParam / var45;
                                int var145 = maybeCameraPreset - var44 * maybeCameraPresetParam / var45;
                                fillTriangleClipped(var140, var141, var142, var143, var144, var145);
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
                        int var154 = var153 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aR[var1] : u_ai_aS[var1]);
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
                                if (u_i_dZ == 1) {
                                    var155 = um_k_350(u_i_eg, (var153 + var154) / 2);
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
                        int var172 = var171 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aR[var1] : u_ai_aS[var1]);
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
                                if (u_i_dZ == 1) {
                                    var179 = um_k_350(u_i_eg, (var171 + var172) / 2);
                                }

                                var5 = blendColors(var179, var5, var178);
                            }

                            int var180 = var5;
                            GameEngine.graphics.setColor(var180);
                            int var181 = var175;
                            int var182 = var172;
                            int var183 = var177;
                            GameEngine.um_c_272(var171, var183, var182, var181);
                        }
                    }
                }
            } else {
                int var184;
                if (shorts[0] == 6 && ((var184 = shorts[9]) != 2 || var1 < 11) && (var184 != 3 || var1 < 7) && (var184 != 4 || var1 >= 11)) {
                    short var185 = shorts[3];
                    short var186 = shorts[6];
                    int var187;
                    if ((var187 = slotCameraDepth[var1] + var185) >= 10) {
                        int var188 = shorts[8] & 255;
                        int var189 = shorts[2];
                        short var190 = shorts[5];
                        short var191 = shorts[4];
                        int var192;
                        int var193;
                        if (var6) {
                            var192 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aR[var1]) - var189 + var11 * var185 / 1024 + var8 * (1024 - var185) / 1024;
                            var193 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aR[var1]) - var190 + var11 * var186 / 1024 + var8 * (1024 - var186) / 1024;
                        } else {
                            var192 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aS[var1]) + var189 + var11 * var185 / 1024 + var8 * (1024 - var185) / 1024;
                            var193 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aS[var1]) + var190 + var11 * var186 / 1024 + var8 * (1024 - var186) / 1024;
                        }

                        int var194 = maybeSlotCameraY[var1 + 1] * var185 / 1024 + maybeSlotCameraY[var1] * (1024 - var185) / 1024;
                        var184 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var187;
                        var189 = Math.abs(var187 = var193 - var192) * var184;
                        var192 = screenCenterX + (var192 * var184 >> DeviceConfig.fixedPointShift);
                        var193 = screenCenterX + (var193 * var184 >> DeviceConfig.fixedPointShift);
                        var194 = maybeCameraPreset - GameEngine.fixedToInt(var194 * var184);
                        if (shorts[10] != 0) {
                            var187 = shorts[11] & 15;
                            var0 = shorts[10];
                            int var195 = GameEngine.u_i_c2 % var0;
                            if (var187 == 1 && gameState == 41 && raceStartPhase < 3) {
                                var195 = 0;
                            } else if (var187 == 1 && gameState != 41) {
                                var195 = var0 - 1;
                            } else if (var187 == 1) {
                                var0 = 4000;
                                var195 = 4000 - (k_i_cf + k_i_ce);
                                var0++;
                            }

                            int var196 = var189 / UCls_s.um_a_103(var188, 0, 0, GameEngine.FIXED_ONE, true);
                            var194 -= var191 * var184 >> DeviceConfig.fixedPointShift;
                            int var197;
                            if (var7) {
                                if (var6) {
                                    int var198 = var193;
                                    var197 = Math.max(var192, var198);
                                } else {
                                    int var199 = var193;
                                    var197 = Math.min(var192, var199);
                                }
                            } else {
                                int var200 = var193;
                                var197 = Math.min(var192, var200);
                            }

                            UCls_s.um_a_95(var188, 0, var196, var197, var194, var7 ? 1 : 0, var195, var0, true, false);
                        } else {
                            var187 = 0;
                            int var201;
                            if (((var201 = shorts[11]) & 15) == 2) {
                                int var202 = var201 >> 4;
                                int var203 = u_ai_q[racers[(var202 - 1) / 7].racerId];
                                var202 = (var202 - 1) % 7 + 1;
                                var201 = (Math.abs(var203) & GameEngine.FIXED_ONE - 1) * 999 / GameEngine.FIXED_ONE;
                                int var204;
                                int var205 = (var204 = Math.abs(var203) >> DeviceConfig.fixedPointShift) / 60;
                                var203 = var204 % 60;
                                switch (var202) {
                                    case 1:
                                        var187 = var205 / 10;
                                        break;
                                    case 2:
                                        var187 = var205 % 10;
                                        break;
                                    case 3:
                                        var187 = var203 / 10;
                                        break;
                                    case 4:
                                        var187 = var203 % 10;
                                        break;
                                    case 5:
                                        var187 = var201 / 100;
                                        break;
                                    case 6:
                                        var187 = var201 % 100 / 10;
                                        break;
                                    case 7:
                                        var187 = var201 % 10;
                                }

                                var187++;
                            }

                            int var206 = var189 / UCls_s.um_a_103(var188, var187, 0, GameEngine.FIXED_ONE, true);
                            var194 -= var191 * var184 >> DeviceConfig.fixedPointShift;
                            UCls_s.um_a_73(0);
                            int var207;
                            if (var7) {
                                if (var6) {
                                    var184 = (short)(var193);
                                    var207 = Math.max(var192, var184);
                                } else {
                                    var184 = (short)(var193);
                                    var207 = Math.min(var192, var184);
                                }
                            } else {
                                int var208 = var193;
                                var207 = Math.min(var192, var208);
                            }

                            UCls_s.um_a_100(var188, var187, var206, var207, var194, var7 ? 1 : 0, true, 0, false);
                        }
                    }
                }
            }
        }
    }

    private static void fillTriangleClipped(int var0, int var1, int var2, int var3, int var4, int var5) {
        int screenHeight2 = DeviceConfig.screenHeight;
        int screenWidth2 = DeviceConfig.screenWidth;
        int var8 = var5;
        int var9 = var3;
        int var10 = Math.min(var3, var5);
        int var11 = var1;
        if (Math.min(var1, var10) <= screenHeight2) {
            screenHeight2 = Math.max(var3, var5);
            if (Math.max(var1, screenHeight2) >= 0) {
                int var12 = var4;
                var10 = var2;
                screenHeight2 = Math.min(var2, var4);
                int var13 = var0;
                if (Math.min(var0, screenHeight2) <= screenWidth2) {
                    screenHeight2 = Math.max(var2, var4);
                    if (Math.max(var0, screenHeight2) >= 0) {
                        if ((var2 - var0) * (var5 - var1) != (var4 - var0) * (var3 - var1)) {
                            GameEngine.graphics.fillTriangle(var13, var11, var10, var9, var12, var8);
                        }
                    }
                }
            }
        }
    }

    private static int um_k_350(int var0, int var1) {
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

    private static boolean isGroundHillFalling(int var0) {
        return (var0 & 128) != 0;
    }

    RacingGame(Object obj, Object obj2) {
        super(obj, obj2);
        gameState = 1;
        previousGameState = -1;
        k_i_d = -1;
        k_z_b = false;
        k_z_c = true;
        k_i_e = 0;
        k_i_f = 0;
        k_ai_c = new int[32];
        stateStackDepth = 0;
        um_g_318(1);
    }

    final void um_f_308() {
        try {
            if (k_z_c) {
                if (gameState != 42) {
                    GameEngine.um_h_324();
                }

                k_z_c = false;
                k_i_e = 0;
                k_i_f = 0;
                um_f_310(0);
            }

            um_f_310(1);
            int screenHeight2 = DeviceConfig.screenHeight;
            int screenWidth2 = DeviceConfig.screenWidth;
            GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
            um_f_310(2);
            if (k_z_b) {
                um_f_310(3);
                k_z_b = false;
                k_z_c = true;
                previousGameState = gameState;
                gameState = k_i_d;
                k_i_d = -1;
            }

            Graphics graphics = GameEngine.graphics;
            if (u_i_bn >= 0) {
                String text;
                if ((text = getSoftKeyLabel(u_i_bn)) != null) {
                    u_aod_c[1].um_a_73(1);
                    AnimatedSprite sprite = u_aod_c[1];
                    int var5 = u_i_bl;
                    String text2 = text;
                    Graphics g = graphics;
                    sprite.um_a_172(g, text2, 2, var5, 36, true);
                }

                if (u_i_bn == 4 && !isRaceFinished) {
                    AnimatedSprite sprite2 = menuSprites[5];
                    int screenHeight3 = DeviceConfig.screenHeight;
                    Graphics g2 = graphics;
                    sprite2.um_a_169(g2, 0, 2, screenHeight3, 0, 0, 0);
                }
            }

            String text3;
            if (u_i_bm >= 0 && (text3 = getSoftKeyLabel(u_i_bm)) != null) {
                u_aod_c[1].um_a_73(1);
                AnimatedSprite sprite3 = u_aod_c[1];
                int var13 = DeviceConfig.screenWidth - 2;
                int var14 = u_i_bl;
                int var15 = var13;
                String text4 = text3;
                Graphics g3 = graphics;
                sprite3.um_a_172(g3, text4, var15, var14, 40, true);
            }

            k_i_e++;
            k_i_f = k_i_f + GameEngine.frameDeltaMs;
            if (u_or_a != null) {
                u_or_a.updateWithoutThread();
            }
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
