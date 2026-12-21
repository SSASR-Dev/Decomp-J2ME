import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class RacingGame extends GameEngine implements ScreenLayout {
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
    private static int u_i_ba;
    private static int u_i_bb;
    private static int u_i_bc;
    private static int u_i_bd;
    private static int u_i_be;
    private static int u_i_bf;
    private static int u_i_bg;
    private static int u_i_bh;
    private static boolean u_z_q;
    private static int u_i_bi = ScreenLayout.BOTTOM_ROW_Y;
    private static int u_i_bj = -1;
    private static int u_i_bk = -1;
    private static String[] u_astr_a;
    private static short[] u_as_c;
    private static int u_i_bl;
    private static int u_i_bm;
    static short[] u_as_a;
    private static int u_i_bn;
    private static int u_i_bo;
    private static int u_i_bp;
    private static int[] u_ai_s;
    private static int[] u_ai_t;
    private static int[] u_ai_u;
    private static int u_i_bq;
    private static boolean u_z_r;
    private static boolean u_z_s = false;
    static int u_i_c = -1;
    static int engineClassPercent;
    private static long u_j_a;
    private static long u_j_b;
    private static int u_i_br;
    private static boolean u_z_t;
    private static final int u_i_bs;
    private static int[] u_ai_v = new int[u_i_bs = DeviceConfig.screenWidth];
    private static int u_i_bt;
    private static int u_i_bu;
    private static int u_i_bv;
    private static boolean u_z_u;
    private static int u_i_bw = milliToFixed(500);
    private static String u_str_b;
    private static String u_str_c;
    private static int u_i_bx;
    private static int u_i_by = DeviceConfig.screenHeight - 28 * DeviceConfig.screenHeight / 320;
    private static int[] u_ai_w;
    private static int[] u_ai_x;
    private static int[][] u_aai_c;
    private static int[][] u_aai_d;
    private static boolean u_z_v;
    private static boolean u_z_w;
    private static String u_str_d;
    private static String u_str_e;
    private static boolean u_z_x;
    private static int[] u_ai_y = new int[]{150, 35, 33, 34, 82, 41};
    private static int[] u_ai_z = new int[]{17, 46, 30, 31, 32, 7};
    private static int[] u_ai_A = new int[]{158, 160, 270, 162, 163, 164};
    private static int u_i_bz;
    private static int u_i_bA;
    private static boolean u_z_y;
    private static int u_i_bB;
    private static int u_i_bC;
    private static int u_i_bD;
    private static boolean u_z_z = false;
    private static int[] u_ai_B = new int[]{7, 6};
    private static int[] u_ai_C = new int[]{16, 17};
    private static int[][] u_aai_e = new int[][]{{60, 61, 62, 63, 65, 66}};
    private static String u_str_f;
    private static String[] u_astr_b;
    private static String u_str_g;
    private static int u_i_bE;
    private static int u_i_bF;
    private static int[] u_ai_D = new int[]{93, 94, 102, 98, 97, 96};
    private static byte u_b_b;
    private static int[] u_ai_E = new int[]{194, 195, 196, 198};
    private static int[] u_ai_F = new int[]{14, 14, 14, 14};
    private static int[] u_ai_G = new int[]{170, 171, 172, 173};
    private static int[] u_ai_H = new int[]{197, 30, 193, 192, 157};
    private static int[] u_ai_I = new int[]{18, 18, 14, 15, 45};
    private static int[] u_ai_J = new int[]{166, 165, 167, 168, 169};
    private static int[] u_ai_K = new int[]{14, 14, 14};
    private static int[] u_ai_L = new int[]{68, 69, 70};
    private static int[] u_ai_M = new int[]{200, 201, 202, 203};
    private static int[] u_ai_N = new int[6];
    private static int[] u_ai_O = new int[6];
    private static int[] u_ai_P = new int[]{8, 6, 4, 3, 2, 1};
    private static boolean u_z_A = false;
    private static int u_i_bG;
    private static boolean u_z_B = false;
    private static int u_i_bH;
    private static int[][] u_aai_f = new int[][]{{71, 72, 73, 74}};
    private static int[][] u_aai_g = new int[][]{{0, 1, 2}, {1, 2, 3}, {2, 3, 4}, {3, 4, 5}};
    private static boolean u_z_C = false;
    private static boolean u_z_D = false;
    private static int u_i_bI = 0;
    private static int u_i_bJ = 0;
    private static int u_i_bK;
    private static int u_i_bL;
    private static int u_i_bM;
    private static int[] u_ai_Q = new int[]{12, 16};
    private static int u_i_bN;
    private static int u_i_bO;
    private static String u_str_h;
    private static int[] u_ai_R = new int[]{1, 5, 59, 3, 6, 8};
    private static int[] u_ai_S = new int[]{-1, 9, 34, 35, 8, 7};
    private static int[] u_ai_T = new int[]{1, 59, 3, 6, 8};
    private static int[] u_ai_U = new int[]{-1, 34, 35, 8, 7};
    private static int u_i_bP = 0;
    private static int u_i_bQ;
    private static int[] u_ai_V = new int[]{59, 60};
    private static int[] u_ai_W = new int[]{92, 66, 22};
    private static int[] u_ai_X = new int[]{66, 22};
    private static int u_i_bR;
    private static boolean u_z_E;
    private static String u_str_i;
    private static String u_str_j;
    private static int u_i_bS;
    private static boolean u_z_F = false;
    private static int u_i_bT = milliToFixed(1000);
    private static int u_i_bU;
    private static int u_i_bV;
    private static int u_i_bW;
    private static int[] u_ai_Y = new int[6];
    private static int u_i_bX;
    private static int u_i_bY;
    private static int u_i_bZ;
    private static int u_i_ca;
    private static int u_i_cb;
    private static boolean u_z_G = false;
    private static int[] u_ai_Z = new int[6];
    private static int[] u_ai_aa = new int[6];
    static int[] dynamicRoadObjects;
    private static boolean u_z_H;
    private static int u_i_cc = 120 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int[][] u_aai_h;
    private static int u_i_cd;
    static int[] u_ai_b;
    static boolean u_z_a;
    private static int[][] u_aai_i;
    private static int[][][] u_aaai_c;
    private static int[] u_ai_ab = new int[]{33, 34, 35};
    private static SimpleAudioPlayer u_ox_a;
    private static boolean u_z_I = true;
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
    private static int[] u_ai_ac;
    private static int u_i_ce;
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
    private static int u_i_cq = 0 + screenHeight / 2;
    private static int u_i_cr;
    private static int u_i_cs;
    private static int u_i_ct;
    private static int u_i_cu;
    private static int u_i_cv;
    private static int[] u_ai_ad;
    private static int u_i_cw = milliToFixed(8000);
    private static SoundManager u_os_a;
    private static boolean u_z_J;
    private static boolean u_z_K;
    private static int u_i_cx;
    static int u_i_C = 0;
    private static int u_i_cy;
    private static int u_i_cz;
    private static int[] u_ai_ae;
    private static int u_i_cA;
    private static int u_i_cB;
    private static int u_i_cC;
    private static int[] u_ai_af;
    private static int u_i_cD;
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
    private static int countdownTimerMs;
    private static int startCountdownRemainingMs;
    private static int countdownSoundTimerMs;
    static int startBoostCharge;
    private static boolean u_z_R;
    private static boolean u_z_S;
    private static boolean u_z_T;
    private static int[] u_ai_ar = new int[]{milliToFixed(400)};
    private static int[] u_ai_as = new int[]{25 * GameEngine.ANGLE_FULL_CIRCLE / 360};
    private static int u_i_ds;
    private static int u_i_dt;
    private static int u_i_du;
    private static int u_i_dv;
    private static int u_i_dw;
    private static int u_i_dx;
    private static int u_i_dy;
    private static int u_i_dz;
    private static int u_i_dA;
    private static int u_i_dB;
    private static short[][][] u_aaas_a;
    private static int[] u_ai_at;
    private static int u_i_dC;
    private static int u_i_dD;
    private static int u_i_dE;
    private static int u_i_dF;
    private static int u_i_dG;
    private static short[] u_as_j;
    private static int u_i_dH = 0;
    private static int u_i_dI = DeviceConfig.screenHeight - 20;
    private static int u_i_dJ = 0;
    static final int u_i_P = milliToFixed(3000);
    private static short[] u_as_k;
    static UCls_a u_oa_a;
    static AlphaSpriteAnimator[] u_aom_a;
    static int u_i_Q;
    static int u_i_R;
    private static int u_i_dK;
    private static int u_i_dL;
    static int u_i_S;
    static int u_i_T;
    private static int[][] u_aai_j;
    private static Image[] u_aimage_a;
    private static Image u_image_a;
    private static int[] u_ai_au = new int[]{6, 6, 8, 3, 8, 2, 8, 1, 6, 6, 3, 9, 6, 4, 7, 3, 6, 4};
    static int resultLateral;
    static int resultProgress;
    static int resultSegment;
    static int convertedLateral;
    static int convertedProgress;
    private static int u_i_dM = 127 << DeviceConfig.fixedPointShift;
    private static int u_i_dN = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    private static int u_i_dO = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    private static int u_i_dP = 67 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int u_i_dQ = u_i_dO / 2;
    private static int[][][] u_aaai_e;
    private static int u_i_dR;
    public static int u_i_Z;
    public static int u_i_aa;
    private static int u_i_dS;
    private static int u_i_dT;
    static boolean u_z_e;
    private static String u_str_k;
    private static Image[] u_aimage_b;
    private static AnimatedSprite[] u_aoh_c;
    static AnimatedSprite[] menuSprites;
    static AnimatedSprite[] u_aoh_b;
    private static boolean u_z_U;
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
    private static int[] u_ai_av;
    private static short[] u_as_l;
    private static int[][] u_aai_k;
    private static Image[] u_aimage_c;
    private static int u_i_ed;
    private static int u_i_ee;
    private static int u_i_ef;
    static int roadHalfWidth;
    static int shoulderWidth;
    private static int maybeOverlayColor;
    static byte laneDivisions;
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
    private static int[] u_ai_aA;
    private static int[] u_ai_aB;
    private static int[] u_ai_aC;
    private static int[] u_ai_aD;
    private static short[] u_as_m;
    private static RaceEntity[][] u_aaoo_a;
    private static int u_i_eh;
    private static int[] u_ai_aE;
    private static int[] u_ai_aF;
    private static int[] u_ai_aG;
    private static int[] u_ai_aH;
    private static int[] u_ai_aI;
    private static int[] u_ai_aJ;
    private static int u_i_ei;
    private static int[] u_ai_aK;
    private static short[][][] u_aaas_b;
    private static short[][] u_aas_f;
    private static int u_i_ej;
    private static int[] u_ai_aL;
    private static int[][] u_aai_y;
    private static byte[] u_ab_o;
    private static int u_i_ek;
    private static int[] u_ai_aM;
    private static int[] u_ai_aN;
    private static int[] u_ai_aO;
    static byte[] u_ab_b;
    static int u_i_ar;
    private static int u_i_el;
    private static byte[] u_ab_p;
    private static short[] u_as_n;
    static short[] u_as_b;
    static byte[] u_ab_c;
    static byte[] u_ab_d;
    static int[] u_ai_n;
    private static byte[] u_ab_q;
    private static byte[] u_ab_r;
    static int[] u_ai_o;
    static byte[] segmentRoadsideImage;
    private static int u_i_em;
    private static int u_i_en;
    private static int u_i_eo;
    private static int u_i_ep;
    private static int u_i_eq;
    private static int u_i_er;
    private static int u_i_es;
    private static int u_i_et;
    private static int u_i_eu;
    private static int u_i_ev;
    private static int u_i_ew;
    private static int u_i_ex;
    private static int u_i_ey;
    private static int u_i_ez;
    private static int u_i_eA;
    private static int[] u_ai_aP;
    private static int u_i_eB;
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
    static int u_i_av;
    private static boolean[] u_az_a;
    private static int[] u_ai_aR;
    private static boolean[] u_az_b;
    private static boolean[] u_az_c;
    static int[] u_ai_p;
    static AnimatedSprite u_oh_a;
    static int[] u_ai_q;
    static int u_i_aw;
    private static int u_i_eF;
    private static int u_i_eG;
    private static long u_j_d;
    static int u_i_ax;
    static int driftCameraYaw;
    private static int u_i_eH;
    static int u_i_az;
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
    static boolean isRaceFinished;
    private static boolean u_z_W;
    private static int[] u_ai_aS;
    private static int[] u_ai_aT;
    private static int u_i_eW;
    private static boolean u_z_X;
    private static int u_i_eX;
    private static int u_i_eY;
    private static boolean u_z_Y;
    private static int u_i_eZ;
    private static int u_i_fa;
    static int weatherIntensity;
    private static int u_i_fb;
    private static short[] u_as_o;
    private static int u_i_fc;
    private static boolean u_z_Z = false;
    private static boolean u_z_aa = true;
    private static byte[] u_ab_s;
    private static int u_i_fd;
    private static int u_i_fe;
    private static int[] u_ai_aU = null;
    private static int u_i_ff = 0;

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

    private static void um_e_298(int var0) {
        k_i_d = var0;
        k_z_b = true;
    }

    private static void um_f_307(int var0) throws Exception {
        switch (gameState) {
            case -1:
                if (var0 == 1) {
                    GameEngine.u_i_a2 = -1;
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
                        u_i_bq = bytes[1];
                        unlockedDriverFlags = readIntLE(bytes, 2);
                        unlockedTrackFlags = readIntLE(bytes, 6);
                        unlockedClassFlags = readIntLE(bytes, 10);
                        u_i_du = bytes[14];
                        u_i_dv = bytes[15];
                        completedCupFlags = readIntLE(bytes, 16);
                        u_z_aa = bytes[17] > 0;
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
                    u_az_a = new boolean[59];
                    u_ai_aR = new int[59];
                    u_az_c = new boolean[368];
                    u_az_b = new boolean[22];
                    GameEngine.um_a_154("/1", 0, 1);
                    String text = "UTF-8";
                    GameEngine.u_str_a = "UTF-8";
                    u_aimage_b = new Image[20];
                    u_aoh_c = new AnimatedSprite[4];
                    menuSprites = new AnimatedSprite[59];
                    u_aoh_b = new AnimatedSprite[92];
                    initSoundSystem();
                    boolean var9 = false;
                    u_z_r = false;
                    boolean var10 = false;
                    u_z_S = false;
                    u_z_T = false;
                    u_z_S = false;
                    u_z_T = false;
                    u_z_e = false;
                    u_z_U = false;
                    u_i_eM = 0;
                    u_i_eN = 0;
                    u_i_eO = 0;
                    u_i_eP = 0;
                    u_i_eQ = DeviceConfig.screenWidth;
                    u_i_eR = DeviceConfig.screenHeight;
                    u_i_eT = 0;
                    u_i_eU = 0;
                    u_i_eS = 0 + u_i_eR;
                    u_aai_h = new int[10][2];
                    u_i_cd = 0;
                    UCls_b.um_a_188(false);
                    UCls_b.um_b_222();
                    UCls_r.um_a_188(true);
                    UCls_r.um_b_222();
                    u_as_a = new short[48];
                }

                if (var1 == 1) {
                    u_str_k = "/EN";
                    um_g_315(2);
                }
                break;
            case 2:
                int var11 = var0;
                if (var0 == 0) {
                    GameEngine.um_a_148("/9");
                    menuSprites[0] = loadSpriteImpl(0, 1, 255, true, true);
                    GameEngine.closePackStream();
                    readSoundQuestionProperty();
                    u_z_U = true;
                    u_z_v = false;
                    um_c_266(-1, -1);
                }

                if (var11 == 1) {
                    if (k_i_f > 11000 && u_z_v) {
                        if (!hasSoundQuestion) {
                            u_z_w = true;
                            boolean var12 = true;
                            u_z_r = true;
                            um_a_79(4, 5);
                            um_g_315(4);
                        } else {
                            um_g_315(3);
                        }
                    }

                    if (!u_z_U && !u_z_v) {
                        if (menuSprites[2] == null || menuSprites[3] == null || menuSprites[5] == null) {
                            GameEngine.um_a_148("/9");
                            menuSprites[2] = loadSpriteImpl(2, 1, 255, false, false);
                            menuSprites[3] = loadSpriteImpl(3, 1, 255, true, true);
                            menuSprites[5] = loadSpriteImpl(5, 1, 255, true, true);
                            menuSprites[6] = loadSpriteImpl(6, 1, 255, true, true);
                            GameEngine.closePackStream();
                        }

                        u_ai_p = AnimatedSprite.u_ai_a;
                        GameEngine.um_a_151(u_str_k, 0);
                        (u_astr_a = new String[4])[0] = GameEngine.um_b_225(1);
                        u_astr_a[1] = GameEngine.um_b_225(0);
                        u_astr_a[2] = GameEngine.um_b_225(2);
                        u_astr_a[3] = GameEngine.um_b_225(5);
                        if (u_aoh_c[0] == null) {
                            GameEngine.um_a_148("/4");
                            u_aoh_c[0] = loadSpriteImpl(0, 15, 255, true, true);
                            u_aoh_c[1] = loadSpriteImpl(1, 15, 255, true, true);
                            u_aoh_c[0].um_c_263(0);
                            u_aoh_c[1].um_c_263(0);
                            short[] shorts = (short[])GameEngine.um_a_69(2);
                            u_aoh_c[0].um_a_211(shorts);
                            shorts = (short[])GameEngine.um_a_69(3);
                            u_aoh_c[1].um_a_211(shorts);
                            GameEngine.closePackStream();
                        }

                        u_z_v = true;
                    }
                }

                if (var11 == 2 && (u_z_U || GameEngine.hasJustResumed || k_i_f > 3000)) {
                    if (k_i_f < 6000) {
                        int var14 = 16777215;
                        GameEngine.graphics.setColor(var14);
                        int screenHeight2 = DeviceConfig.screenHeight;
                        int screenWidth2 = DeviceConfig.screenWidth;
                        GameEngine.um_c_276(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
                        byte var17 = 0;
                        if (k_i_f > 3000) {
                            var17 = 1;
                        }

                        AnimatedSprite sprite = menuSprites[0];
                        Graphics graphics = GameEngine.graphics;
                        int var20 = (DeviceConfig.screenWidth >> 1) - (menuSprites[0].um_f_306(var17) >> 1);
                        screenWidth2 = (DeviceConfig.screenHeight >> 1) - (menuSprites[0].um_g_314(var17) >> 1);
                        int var21 = var20;
                        byte var22 = var17;
                        Graphics g = graphics;
                        sprite.um_a_168(g, var22, var21, screenWidth2, 0, 0, 0);
                    } else if (k_i_f < 9000) {
                        GameEngine.graphics.setColor(0);
                        int screenHeight3 = DeviceConfig.screenHeight;
                        int screenWidth3 = DeviceConfig.screenWidth;
                        GameEngine.um_c_276(GameEngine.graphics, 0, 0, screenWidth3, screenHeight3);
                        u_aoh_c[1].um_d_283(1);
                        short[] shorts2 = u_aoh_c[1].um_a_153(GameEngine.um_b_225(9), screenWidth - 20);
                        AnimatedSprite sprite2;
                        (sprite2 = u_aoh_c[1]).u_i_b = 25;
                        AnimatedSprite sprite3 = u_aoh_c[1];
                        Graphics graphics2 = GameEngine.graphics;
                        String text2 = GameEngine.um_b_225(9);
                        int var31 = u_i_cq;
                        int screenCenterX2 = screenCenterX;
                        short[] shorts3 = shorts2;
                        String text3 = text2;
                        Graphics g2 = graphics2;
                        sprite3.um_a_172(g2, text3, shorts3, screenCenterX2, var31, 0, -1, 3, -1);
                    } else {
                        GameEngine.graphics.setColor(0);
                        int screenHeight4 = DeviceConfig.screenHeight;
                        int screenWidth4 = DeviceConfig.screenWidth;
                        GameEngine.um_c_276(GameEngine.graphics, 0, 0, screenWidth4, screenHeight4);
                        u_aoh_c[1].um_d_283(1);
                        short[] shorts4 = u_aoh_c[1].um_a_153(GameEngine.um_b_225(10), screenWidth - 20);
                        AnimatedSprite sprite4;
                        (sprite4 = u_aoh_c[1]).u_i_b = 25;
                        AnimatedSprite sprite5 = u_aoh_c[1];
                        Graphics graphics3 = GameEngine.graphics;
                        String text4 = GameEngine.um_b_225(10);
                        int var43 = u_i_cq;
                        int screenCenterX3 = screenCenterX;
                        short[] shorts5 = shorts4;
                        String text5 = text4;
                        Graphics g3 = graphics3;
                        sprite5.um_a_172(g3, text5, shorts5, screenCenterX3, var43, 0, -1, 3, -1);
                    }

                    u_z_U = false;
                }

                if (var11 == 3) {
                    um_j_338(0);
                }
                break;
            case 3:
                int var48 = var0;
                if (var0 == 0) {
                    u_aoh_c[1].um_c_258();
                    GameEngine.um_a_151(u_str_k, 2);
                    byte var49 = 9;
                    um_g_318(9, -1);
                    um_a_128(2, u_ai_B);
                    um_c_266(1, -1);
                    GameEngine.um_a_148("/9");
                    if (menuSprites[4] == null) {
                        um_a_122(4, true);
                        um_b_230(4, 0);
                    }

                    GameEngine.closePackStream();
                    u_z_w = false;
                    u_z_U = true;
                }

                if (var48 == 1) {
                    int justReleasedKey = GameEngine.getJustReleasedKey();
                    if (GameEngine.hasJustResumed) {
                        u_z_w = false;
                    }

                    if (justReleasedKey == 1 || justReleasedKey == 2) {
                        u_z_w = !u_z_w;
                        u_z_U = true;
                    }

                    if (justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11) {
                        boolean var51 = u_z_w;
                        u_z_r = u_z_w;
                        um_a_109(0, 19, false, 0);
                        um_a_79(4, 5);
                        um_g_315(4);
                    }
                }

                boolean var52;
                if (var48 == 2 && (var52 = u_z_U | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite6 = menuSprites[4];
                    Graphics graphics4 = GameEngine.graphics;
                    sprite6.um_a_168(graphics4, 0, 0, 0, 0, 0, 0);
                    sprite6 = menuSprites[4];
                    Graphics graphics5 = GameEngine.graphics;
                    sprite6.um_a_168(graphics5, 1, 0, 0, 0, 0, 0);
                    drawPopup(u_z_w ? 1 : 0, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_U = false;
                }
                break;
            case 4:
                int var56 = var0;
                if (var0 == 0) {
                    showOnDisplay();
                    u_aoh_c[1].um_c_258();
                    um_c_266(-1, -1);
                    int var57 = u_i_bg;
                    u_z_q = false;
                    u_i_bf = 0;
                    u_i_bb = 0;
                    u_i_bc = 0;
                    u_i_ba = var57;
                    u_i_bd = getLoadStepCount(var57);
                    int var58 = u_i_ba;
                    u_i_be = (u_i_ba & 2) != 0 ? 237 : ((var58 & 4) != 0 ? 136 : ((var58 & 8) != 0 ? 237 : 0));
                    um_u_382();
                    u_z_U = true;
                }

                if (var56 == 3) {
                    u_i_bg = 0;
                    u_str_d = null;
                    u_str_e = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }
                }

                if (var56 == 1) {
                    if ((u_i_ba & 2) != 0) {
                        um_b_256(false);
                    } else if ((u_i_ba & 8) != 0) {
                        um_b_256(true);
                    } else if ((u_i_ba & 4) != 0) {
                        um_M_37();
                    }

                    if (!u_z_q) {
                        u_i_bf++;
                        if (++u_i_bb >= u_i_bd) {
                            u_i_bf = u_i_be;
                            if ((u_i_ba & 2) != 0) {
                                u_i_ba &= -3;
                            } else if ((u_i_ba & 4) != 0) {
                                u_i_ba &= -5;
                            } else if ((u_i_ba & 8) != 0) {
                                u_i_ba &= -9;
                            }

                            if (u_i_ba == 0) {
                                u_z_q = true;
                            } else {
                                u_i_bb = 0;
                                u_i_bd = getLoadStepCount(u_i_ba);
                            }
                        }
                    }

                    if (u_z_q) {
                        if (u_i_bh == 38 || u_i_bh == 5 || u_i_bh == 6 || u_i_bh == 17) {
                            pushOrRewindToState(u_i_bh);
                            u_z_U = true;
                            break;
                        }

                        um_g_316(milliToFixed(GameEngine.frameDeltaMs));
                        u_z_U = true;
                        int var59;
                        if ((var59 = GameEngine.getJustReleasedKey()) == 5 || var59 == 11) {
                            pushOrRewindToState(u_i_bh);
                            if (u_i_bh == 40 || u_i_bh == 41) {
                                int var60;
                                if ((var60 = getDriverPortraitSpriteId(u_i_bL)) >= 0) {
                                    um_j_338(var60);
                                }

                                menuSprites[4].um_b_222();
                                um_j_338(4);
                                menuSprites[7].um_b_222();
                                um_j_338(7);
                                menuSprites[9].um_b_222();
                                um_j_338(9);
                                if (u_i_em >= 0) {
                                    menuSprites[u_i_em].um_d_283(0);
                                    menuSprites[u_i_em].um_a_85(0, 0, -1, -1);
                                    menuSprites[u_i_em].um_a_65();
                                    u_i_er = menuSprites[u_i_em].um_f_306(0);
                                    menuSprites[u_i_em].um_g_314(0);
                                } else {
                                    u_i_er = DeviceConfig.screenWidth << 1;
                                }
                            }
                        }
                    }
                }

                if (var56 == 2) {
                    int var61 = ((menuSprites[4] == null && menuSprites[7] == null) ? 1 : 0);
                    int var62 = ((u_z_U | GameEngine.hasJustResumed && (var61 == 0)) ? 1 : 0);
                    int screenHeight5 = DeviceConfig.screenHeight;
                    var61 = DeviceConfig.screenWidth;
                    GameEngine.um_b_253(GameEngine.graphics, 0, 0, var61, screenHeight5);
                    if (!u_z_q || u_i_bh != 38 && u_i_bh != 5 && u_i_bh != 6 && u_i_bh != 17) {
                        if (((var62) != 0)) {
                            AnimatedSprite sprite7 = menuSprites[4];
                            Graphics graphics6 = GameEngine.graphics;
                            sprite7.um_a_168(graphics6, 0, 0, 0, 0, 0, 0);
                            sprite7 = menuSprites[4];
                            Graphics graphics7 = GameEngine.graphics;
                            sprite7.um_a_168(graphics7, 1, 0, 0, 0, 0, 0);
                            if (u_z_q) {
                                if (um_a_66()) {
                                    u_aoh_c[1].um_d_283(0);
                                    sprite7 = u_aoh_c[1];
                                    String text6 = u_str_e;
                                    Graphics graphics8 = GameEngine.graphics;
                                    sprite7.um_a_171(graphics8, text6, 5, 304, 36, true);
                                }
                            } else {
                                u_aoh_c[0].um_d_283(0);
                                sprite7 = u_aoh_c[0];
                                String text7 = u_str_d;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite7.um_a_171(graphics9, text7, 5, 304, 36, true);
                            }

                            u_z_U = false;
                        }

                        screenHeight5 = u_i_be == 0 ? 100 : u_i_be;
                        if (((u_i_bg & 2) != 0 || (u_i_bg & 8) != 0) && (var62 != 0)) {
                            byte var71 = 0;
                            int var72 = raceThumbnailFrame[var71];
                            AnimatedSprite sprite8 = menuSprites[7];
                            int screenCenterX4 = screenCenterX;
                            Graphics graphics10 = GameEngine.graphics;
                            sprite8.um_a_168(graphics10, 0, screenCenterX4, 0, 0, 0, 0);
                            if (u_z_A) {
                                if (u_i_bG == 2) {
                                    menuSprites[9].um_d_283(0);
                                    var72 = 16711680;
                                    GameEngine.graphics.setColor(var72);
                                    sprite8 = menuSprites[9];
                                    var62 = u_aai_g[u_as_a[16]][0];
                                    Graphics graphics11 = GameEngine.graphics;
                                    sprite8.um_a_168(graphics11, var62, 15, 65, 0, 0, 0);
                                    if (u_i_bG > 0) {
                                        GameEngine.um_d_290(15, 65, 95, 47);
                                    }

                                    sprite8 = menuSprites[9];
                                    var62 = u_aai_g[u_as_a[16]][1];
                                    Graphics graphics12 = GameEngine.graphics;
                                    sprite8.um_a_168(graphics12, var62, 75, 75, 0, 0, 0);
                                    if (u_i_bG > 1) {
                                        GameEngine.um_d_290(75, 75, 95, 47);
                                    }

                                    sprite8 = menuSprites[9];
                                    int var78 = u_aai_g[u_as_a[16]][u_i_bG];
                                    int var79 = 15 + u_i_bG * 60;
                                    int var80 = 65 + u_i_bG * 10;
                                    var62 = var79;
                                    var61 = var78;
                                    Graphics graphics13 = GameEngine.graphics;
                                    sprite8.um_a_168(graphics13, var61, var62, var80, 0, 0, 0);
                                } else {
                                    menuSprites[9].um_d_283(u_i_bG == 2 ? 0 : 1);
                                    sprite8 = menuSprites[9];
                                    int var82 = u_aai_g[u_as_a[16]][2];
                                    Graphics graphics14 = GameEngine.graphics;
                                    sprite8.um_a_168(graphics14, var82, 135, 85, 0, 0, 0);
                                    menuSprites[9].um_d_283(u_i_bG > 1 ? 0 : 1);
                                    sprite8 = menuSprites[9];
                                    int var84 = u_aai_g[u_as_a[16]][1];
                                    Graphics graphics15 = GameEngine.graphics;
                                    sprite8.um_a_168(graphics15, var84, 75, 75, 0, 0, 0);
                                    var82 = 16711680;
                                    GameEngine.graphics.setColor(var82);
                                    if (u_i_bG > 1) {
                                        GameEngine.um_d_290(75, 75, 95, 47);
                                    }

                                    menuSprites[9].um_d_283(0);
                                    sprite8 = menuSprites[9];
                                    int var86 = u_aai_g[u_as_a[16]][0];
                                    Graphics graphics16 = GameEngine.graphics;
                                    sprite8.um_a_168(graphics16, var86, 15, 65, 0, 0, 0);
                                    if (u_i_bG > 0) {
                                        GameEngine.um_d_290(15, 65, 95, 47);
                                    }

                                    menuSprites[9].um_d_283(0);
                                    sprite8 = menuSprites[9];
                                    int var88 = u_aai_g[u_as_a[16]][u_i_bG];
                                    int var89 = 15 + u_i_bG * 60;
                                    int var90 = 65 + u_i_bG * 10;
                                    int var91 = var89;
                                    int var92 = var88;
                                    Graphics graphics17 = GameEngine.graphics;
                                    sprite8.um_a_168(graphics17, var92, var91, var90, 0, 0, 0);
                                }
                            } else {
                                menuSprites[9].um_d_283(0);
                                sprite8 = menuSprites[9];
                                int var94 = UIfc_j.CUP_TRACK3_X;
                                byte var95 = (byte)var72;
                                Graphics graphics18 = GameEngine.graphics;
                                sprite8.um_a_168(graphics18, var95, var94, 65, 0, 0, 0);
                            }

                            int var97 = u_aai_i[getDriverField(u_i_bL, 0)][3];
                            if (menuSprites[var97] != null) {
                                u_aoh_c[0].um_d_283(0);
                                sprite8 = u_aoh_c[0];
                                byte var98 = 0;
                                String text8 = raceTrackNames[var98];
                                int var100 = DeviceConfig.screenWidth >> 1;
                                String text9 = text8;
                                Graphics graphics19 = GameEngine.graphics;
                                sprite8.um_a_171(graphics19, text9, var100, 10, 17, true);
                                int[] ints = new int[4];
                                menuSprites[var97].um_a_208(ints, 0, 0, 0, 0);
                                sprite8 = menuSprites[var97];
                                Graphics graphics20 = GameEngine.graphics;
                                sprite8.um_a_168(graphics20, 0, 10, 270, 0, 0, 0);
                                sprite8 = menuSprites[7];
                                Graphics graphics21 = GameEngine.graphics;
                                sprite8.um_a_168(graphics21, 1, 0, 150, 0, 0, 0);
                                menuSprites[7].um_a_112(1, 0, ints, 0);
                                u_aoh_c[0].um_d_283(1);
                                sprite8 = u_aoh_c[0];
                                int var106 = ints[2] - ints[0] >> 1;
                                String text10 = u_str_f;
                                Graphics graphics22 = GameEngine.graphics;
                                sprite8.um_a_171(graphics22, text10, var106, 144, 17, true);
                            }

                            u_aoh_c[1].um_d_283(1);
                            short[] shorts6 = u_aoh_c[1].um_a_153(u_str_g, 70);
                            sprite8 = u_aoh_c[1];
                            Graphics graphics23 = GameEngine.graphics;
                            String text11 = u_str_g;
                            int var112 = 155 + (110 - shorts6[0] * u_aoh_c[1].um_d_278() >> 1);
                            short[] shorts7 = shorts6;
                            String text12 = text11;
                            Graphics g4 = graphics23;
                            sprite8.um_a_172(g4, text12, shorts7, 235, var112, 0, -1, 24, -1);
                        }

                        int var116;
                        if ((var116 = 240 * u_i_bf / screenHeight5) > 240) {
                            var116 = 240;
                        }

                        GameEngine.graphics.setColor(0);
                        GameEngine.um_c_276(GameEngine.graphics, 0, 306, 240, 14);
                        var61 = var116;
                        GameEngine.um_b_253(GameEngine.graphics, 0, 308, var61, 10);
                        byte var117 = 7;
                        int var118 = var116;
                        short var119 = 308;
                        boolean var120 = false;
                        Graphics graphics24 = GameEngine.graphics;
                        GameEngine.graphics.setColor(8914952);
                        graphics24.fillRect(0, 308, var118, 7);
                        var116 = DeviceConfig.screenHeight;
                        var62 = DeviceConfig.screenWidth;
                        GameEngine.um_b_253(GameEngine.graphics, 0, 0, var62, var116);
                    }
                }
                break;
            case 5:
                int var122 = var0;
                if (var0 == 0) {
                    um_u_382();
                    u_z_U = true;
                    boolean var123 = false;
                    byte var124 = 5;
                    boolean var125 = false;
                    um_a_109(0, var124, var123, 0);
                    saveGameData();
                    u_i_dv = 100000;
                }

                if (var122 == 1) {
                    int justReleasedKey2 = GameEngine.getJustReleasedKey();
                    um_g_316(milliToFixed(GameEngine.frameDeltaMs));
                    if (u_z_x != um_a_66()) {
                        u_z_x = !u_z_x;
                        u_z_U = true;
                    }

                    if (justReleasedKey2 == 5 || justReleasedKey2 == 11) {
                        um_g_315(6);
                    }
                }

                if (var122 == 2 && u_z_U) {
                    AnimatedSprite sprite9 = menuSprites[1];
                    Graphics graphics25 = GameEngine.graphics;
                    sprite9.um_a_168(graphics25, 0, 0, 0, 0, 0, 0);
                    if (u_z_x) {
                        u_aoh_c[0].um_d_283(2);
                        sprite9 = u_aoh_c[0];
                        Graphics graphics26 = GameEngine.graphics;
                        String text13 = GameEngine.um_b_225(22);
                        int var131 = DeviceConfig.screenWidth >> 1;
                        int var132 = UIfc_u.u_i_b;
                        int var133 = var131;
                        String text14 = text13;
                        Graphics g5 = graphics26;
                        sprite9.um_a_171(g5, text14, var133, var132, 33, true);
                    }

                    u_z_U = false;
                }
                break;
            case 6:
                int var136 = var0;
                if (var0 == 0) {
                    um_m_356(6);
                    um_n_361(u_as_a[6]);
                    setScreenTitle(27);
                    um_c_266(1, -1);
                    u_z_U = true;
                    u_i_bC = 0;
                    u_z_A = false;
                    GameEngine.mapKey(false, 50, 8);
                    GameEngine.mapKey(false, 52, 10);
                    GameEngine.mapKey(false, 54, 12);
                    GameEngine.mapKey(false, 56, 14);
                    GameEngine.mapKey(false, 53, 11);
                    if (previousGameState == 4 || previousGameState == 46) {
                        boolean var137 = false;
                        byte var138 = 5;
                        boolean var139 = false;
                        um_a_109(0, var138, var137, 0);
                    }

                    um_a_202(u_ai_A);
                }

                if (var136 == 3) {
                    u_as_a[6] = (short)u_i_bl;
                    u_i_bn = 6;
                }

                if (var136 == 1) {
                    if (um_c_259()) {
                        u_z_U = true;
                        break;
                    }

                    um_X_59();
                    byte var140 = -1;
                    if (!InGamePromotion.um_a_66()) {
                        var140 = -3;
                    }

                    if (u_i_bC > 0) {
                        u_i_bC--;
                    }

                    if (u_i_bz == 0 && !u_z_y && u_i_bC == 0 && handleMenuNavigation(1, var140, 3, 3, false, false)) {
                        u_z_y = true;
                        u_i_bB = 6;
                        u_i_bC = 8;
                    }

                    if (u_z_y) {
                        if (u_i_bC == 0) {
                            u_i_bA = Math.max(-240, u_i_bA - 96);
                        }
                    } else {
                        u_i_bz = Math.max(0, u_i_bz - 96);
                    }

                    if (u_z_y && u_i_bA == -240 && u_i_bB == 1 && u_ai_z[u_i_bl] != -1) {
                        if (u_ai_z[u_i_bl] == 17 && !um_k_346(3)) {
                            um_g_315(45);
                        } else {
                            um_g_315(u_ai_z[u_i_bl]);
                        }
                    }

                    um_x_391();
                }

                if (var136 == 2) {
                    drawMenuList(6, u_ai_y);
                    drawItemDescription();
                }
                break;
            case 7:
                int var141 = var0;
                if (var0 == 0) {
                    um_o_365(2);
                    um_p_369(0);
                    if (u_z_e) {
                        setScreenTitle(8);
                        um_a_128(2, u_ai_C);
                        byte var142 = 14;
                        um_g_318(14, -1);
                    } else {
                        setScreenTitle(24);
                        um_a_128(2, u_ai_B);
                        setPopupTitle(25);
                    }

                    um_c_266(1, 2);
                }

                if (var141 == 4) {
                    um_p_369(0);
                }

                if (var141 == 5) {
                    um_p_369(0);
                }

                if (var141 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_p_369(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_bo == 0) {
                            um_l_349();
                        } else if (u_i_bo == 1) {
                            showOnDisplay();
                            um_g_315(-1);
                        }
                    }
                }

                boolean var143;
                if (var141 == 2 && (var143 = u_z_U | GameEngine.hasJustResumed)) {
                    if (u_z_e) {
                        switch (u_i_bQ) {
                            case 41:
                                um_Z_63();
                                break;
                            case 42:
                            case 43:
                                um_q_370();
                        }
                    } else {
                        drawMenuList(6, u_ai_y);
                    }

                    drawPopup(u_i_bo, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_U = false;
                }
                break;
            case 8:
                int var144 = var0;
                if (var0 == 0) {
                    um_o_365(2);
                    um_p_369(0);
                    um_g_318(7, 14);
                    um_a_128(2, u_ai_C);
                    um_c_266(1, 2);
                }

                if (var144 == 4) {
                    um_p_369(0);
                }

                if (var144 == 5) {
                    um_p_369(0);
                }

                if (var144 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_p_369(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_bo == 0) {
                            um_l_349();
                        } else if (u_i_bo == 1) {
                            um_a_79(4, 6);
                            pushOrRewindToState(4);
                            u_z_A = false;
                            u_z_e = false;
                        }
                    }
                }

                boolean var145;
                if (var144 == 2 && (var145 = u_z_U | GameEngine.hasJustResumed)) {
                    switch (u_i_bQ) {
                        case 41:
                            um_Z_63();
                            break;
                        case 42:
                        case 43:
                            um_q_370();
                    }

                    drawPopup(u_i_bo, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_U = false;
                }
                break;
            case 9:
                int var146 = var0;
                if (var0 == 0) {
                    um_o_365(2);
                    um_p_369(0);
                    setPopupTitle(15);
                    um_a_128(2, u_ai_C);
                    um_c_266(1, 2);
                }

                if (var146 == 4) {
                    um_p_369(0);
                }

                if (var146 == 5) {
                    um_p_369(0);
                }

                if (var146 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_p_369(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_bo == 0) {
                            um_l_349();
                        } else if (u_i_bo == 1) {
                            isRaceLoaded = false;
                            showOnDisplay();
                            pushOrRewindToState(40);
                        }
                    }
                }

                boolean var147;
                if (var146 == 2 && (var147 = u_z_U | GameEngine.hasJustResumed)) {
                    switch (u_i_bQ) {
                        case 41:
                            um_Z_63();
                            break;
                        case 42:
                        case 43:
                            um_q_370();
                    }

                    drawPopup(u_i_bo, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_U = false;
                }
                break;
            case 10:
                int var148 = var0;
                if (var0 == 0) {
                    um_o_365(2);
                    um_p_369(0);
                    setScreenTitle(16);
                    setPopupTitle(25);
                    um_a_128(2, u_ai_B);
                    um_c_266(1, 2);
                    u_z_U = true;
                }

                if (var148 == 4) {
                    um_p_369(0);
                }

                if (var148 == 5) {
                    um_p_369(0);
                }

                if (var148 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_p_369(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_bo == 1) {
                            um_T_51();
                            initRecordTables();
                            um_o_363();
                            um_n_359();
                            saveGameData();
                        }

                        um_l_349();
                    }
                }

                boolean var149;
                if (var148 == 2 && (var149 = u_z_U | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite10 = menuSprites[4];
                    Graphics graphics27 = GameEngine.graphics;
                    sprite10.um_a_168(graphics27, 0, 0, 0, 0, 0, 0);
                    sprite10 = menuSprites[4];
                    Graphics graphics28 = GameEngine.graphics;
                    sprite10.um_a_168(graphics28, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    sprite10 = menuSprites[7];
                    int var153 = screenBottom - 32;
                    int screenCenterX5 = screenCenterX;
                    Graphics graphics29 = GameEngine.graphics;
                    sprite10.um_a_168(graphics29, 0, screenCenterX5, var153, 0, 0, 0);
                    drawPopup(u_i_bo, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_U = false;
                }
                break;
            case 12:
                um_s_378(var0);
                break;
            case 14:
                int var156 = var0;
                if (var0 == 0) {
                    um_m_356(um_h_320());
                    um_n_361(u_as_a[14]);
                    setScreenTitle(32);
                    um_c_266(1, 2);
                    u_z_U = true;
                    u_i_bK = u_i_bL = u_i_bl;
                    u_i_bM = 0;
                    um_a_202(u_ai_D);
                    u_i_bE = 0;
                    u_i_bF = -1;
                }

                if (var156 == 3) {
                    u_as_a[14] = (short)u_i_bl;
                }

                if (var156 == 1) {
                    int var157 = u_i_bl;
                    int var158 = menuSprites[getDriverPortraitSpriteId(u_i_bl)].paletteCount;
                    if (u_i_bE == 0) {
                        boolean var159;
                        int var160 = (var159 = um_i_332(u_i_bl)) ? 7 : 5;
                        int var161 = var159 ? 7 : 5;
                        um_c_266(var159 ? 1 : -1, 2);
                        if (handleMenuInputWithFlag(var158, var160, var161, true) && u_i_bE == 0) {
                            u_i_bt = u_i_bL;
                            u_str_g = GameEngine.um_b_225(263 + GameEngine.randomRange(0, 7));
                            if (u_z_A) {
                                um_g_315(16);
                            } else {
                                um_g_315(12);
                            }
                        } else {
                            u_i_bK = u_i_bL;
                            u_i_bL = u_i_bl;
                            u_i_bM = u_as_c[u_i_bl];
                            if (var157 != u_i_bl) {
                                u_i_bE = 300;
                            }

                            u_i_bF = -1;
                        }

                        boolean keyJustReleased = GameEngine.isKeyJustReleased(1) || GameEngine.isKeyJustReleased(8);
                        boolean keyJustReleased2 = GameEngine.isKeyJustReleased(2) || GameEngine.isKeyJustReleased(14);
                        boolean keyJustReleased3 = GameEngine.isKeyJustReleased(3) || GameEngine.isKeyJustReleased(10);
                        boolean keyJustReleased4 = GameEngine.isKeyJustReleased(4) || GameEngine.isKeyJustReleased(12);
                        boolean var166 = false;
                        int var167 = um_h_320();
                        if (keyJustReleased && u_i_bE == 0) {
                            u_i_bl = (var167 / 2 + u_i_bl) % var167;
                        }

                        if (keyJustReleased2 && u_i_bE == 0) {
                            u_i_bl = (var167 * 3 / 2 + u_i_bl) % var167;
                        }

                        if ((u_i_bl & 1) == 0) {
                            if (keyJustReleased3 && u_i_bE == 0) {
                                var166 = true;
                                u_i_bl++;
                            }
                        } else if (keyJustReleased4 && u_i_bE == 0) {
                            var166 = true;
                            u_i_bl--;
                        }

                        if ((keyJustReleased || keyJustReleased2 || var166) && u_i_bE == 0) {
                            u_z_U = true;
                            u_i_bK = u_i_bL;
                            u_i_bL = u_i_bl;
                            u_i_bM = u_as_c[u_i_bl];
                            if (var157 != u_i_bl) {
                                u_i_bE = 300;
                            }

                            u_i_bF = 1;
                        }

                        if (!var159) {
                            um_x_391();
                        }
                    } else if ((u_i_bE = u_i_bE - GameEngine.frameDeltaMs) < 0) {
                        u_i_bE = 0;
                    }
                }

                if (var156 == 2) {
                    AnimatedSprite sprite11 = menuSprites[4];
                    Graphics graphics30 = GameEngine.graphics;
                    sprite11.um_a_168(graphics30, 0, 0, 0, 0, 0, 0);
                    sprite11 = menuSprites[4];
                    Graphics graphics31 = GameEngine.graphics;
                    sprite11.um_a_168(graphics31, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    sprite11 = menuSprites[7];
                    int var171 = screenBottom - 32;
                    int screenCenterX6 = screenCenterX;
                    Graphics graphics32 = GameEngine.graphics;
                    sprite11.um_a_168(graphics32, 0, screenCenterX6, var171, 0, 0, 0);
                    um_A_1();
                    if (!um_i_332(u_i_bl)) {
                        drawItemDescription();
                    }
                }
                break;
            case 15:
                int var174 = var0;
                if (var0 == 0) {
                    um_m_356(4);
                    um_n_361(u_as_a[15]);
                    u_i_bC = 0;
                    setScreenTitle(192);
                    um_c_266(1, 2);
                    um_a_202(u_ai_G);
                    u_z_U = true;
                }

                if (var174 == 3) {
                    u_as_a[15] = (short)u_i_bl;
                    u_i_bn = 15;
                }

                if (var174 == 1) {
                    if (u_i_bC > 0) {
                        u_i_bC--;
                    }

                    if (u_i_bz == 0 && !u_z_y && u_i_bC == 0 && handleMenuInput(1, 7, 3)) {
                        u_z_y = true;
                        u_i_bB = 4;
                        u_i_bC = 8;
                    }

                    if (u_z_y) {
                        if (u_i_bC == 0) {
                            u_i_bA = Math.max(-240, u_i_bA - 96);
                        }
                    } else {
                        u_i_bz = Math.max(0, u_i_bz - 96);
                    }

                    if (u_z_y && u_i_bA == -240 && u_i_bB == 1 && u_ai_F[u_i_bl] != -1) {
                        selectedEventCategory = 0 + u_i_bl + 2;
                        um_g_315(u_ai_F[u_i_bl]);
                    }

                    um_x_391();
                }

                if (var174 == 2) {
                    drawMenuList(4, u_ai_E);
                    drawItemDescription();
                }
                break;
            case 16:
                stateCupSelect(var0);
                break;
            case 17:
                int var175 = var0;
                if (var0 == 0) {
                    um_m_356(5);
                    um_n_361(u_as_a[17]);
                    u_z_A = false;
                    setScreenTitle(150);
                    um_c_266(1, 2);
                    um_a_202(u_ai_J);
                    u_z_U = true;
                    u_i_bC = 0;
                    um_u_382();
                    if (!isSoundPlaying(0) && (previousGameState == 4 || previousGameState == 38)) {
                        um_b_240(0, 5, false);
                    }
                }

                if (var175 == 3) {
                    u_as_a[17] = (short)u_i_bl;
                    u_i_bn = 17;
                }

                if (var175 == 1) {
                    if (u_i_bC > 0) {
                        u_i_bC--;
                    }

                    if (u_i_bz == 0 && !u_z_y && u_i_bC == 0) {
                        if (handleMenuInput(1, 3, 3)) {
                            u_z_y = true;
                            u_i_bB = 5;
                            u_i_bC = 8;
                        }

                        if (GameEngine.isKeyJustPressed(19)) {
                            um_l_349();
                            um_l_349();
                            um_g_315(6);
                        }
                    }

                    if (u_z_y) {
                        if (u_i_bC == 0) {
                            u_i_bA = Math.max(-240, u_i_bA - 96);
                        }
                    } else {
                        u_i_bz = Math.max(0, u_i_bz - 96);
                    }

                    if (u_z_y && u_i_bA == -240 && u_i_bB == 1 && u_ai_I[u_i_bl] != -1) {
                        if (u_i_bl == 1) {
                            selectedEventCategory = 0;
                        } else if (u_i_bl == 2) {
                            selectedEventCategory = 1;
                        } else if (u_i_bl == 0) {
                            selectedEventCategory = 0;
                            u_z_A = true;
                        }

                        if (u_i_bl != 4) {
                            um_g_315(u_ai_I[u_i_bl]);
                        } else {
                            um_R_47();
                            um_a_79(2, 41);
                            um_g_315(4);
                        }
                    }

                    um_x_391();
                    um_g_316(milliToFixed(GameEngine.frameDeltaMs));
                }

                if (var175 == 2) {
                    drawMenuList(5, u_ai_H);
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
                int var176 = var0;
                if (var0 == 0) {
                    um_m_356(21);
                    um_n_361(0);
                    setScreenTitle(34);
                    um_c_266(-1, 2);
                    u_i_bN = 75;
                    u_z_U = true;
                }

                if (var176 == 1) {
                    u_i_bD++;
                    handleMenuInputWithFlag(1, 5, 5, true);
                }

                int var177;
                if (var176 == 2 && ((var177 = ((u_z_U | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
                    AnimatedSprite sprite12 = menuSprites[4];
                    Graphics graphics33 = GameEngine.graphics;
                    sprite12.um_a_168(graphics33, 0, 0, 0, 0, 0, 0);
                    sprite12 = menuSprites[4];
                    Graphics graphics34 = GameEngine.graphics;
                    sprite12.um_a_168(graphics34, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    GameEngine.um_d_283(-1442840576);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, screenWidth, 0 + screenBottom - 64);
                    sprite12 = menuSprites[7];
                    int var181 = screenBottom - 32;
                    int screenCenterX7 = screenCenterX;
                    Graphics graphics35 = GameEngine.graphics;
                    sprite12.um_a_168(graphics35, 0, screenCenterX7, var181, 0, 0, 0);
                    String text15 = GameEngine.um_b_225(screenCenterX7 = 104 + (u_i_bl << 1));
                    short[] shorts8 = u_aoh_c[1].um_a_153(text15, 200);
                    sprite12 = u_aoh_c[1];
                    screenCenterX7 = UIfc_g.u_i_a;
                    short[] shorts9 = shorts8;
                    String text16 = text15;
                    Graphics graphics36 = GameEngine.graphics;
                    sprite12.um_a_172(graphics36, text16, shorts9, screenCenterX7, 40, 0, -1, 17, -1);
                    String text17 = GameEngine.um_b_225(screenCenterX7 = 103 + (u_i_bl << 1));
                    short[] shorts10;
                    if ((shorts10 = u_aoh_c[1].um_a_153(text17, 200))[0] <= 9) {
                        u_i_bN = 75;
                        u_z_U = false;
                    } else {
                        int var191 = (shorts10[0] - 9) * (u_aoh_c[1].um_d_278() + u_aoh_c[1].um_c_257());
                        GameEngine.graphics.setColor(0);
                        GameEngine.graphics.fillRect(UIfc_g.u_i_c + 100, 75, 4, 145);
                        GameEngine.graphics.setColor(16711680);
                        GameEngine.graphics.fillRect(UIfc_g.u_i_c + 100, 75, 3, 144);
                        int var192 = 75 - var191;
                        if (!GameEngine.isKeyHeld(1) && !GameEngine.isKeyHeld(8)) {
                            if ((GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14)) && u_i_bN > var192) {
                                u_i_bN -= 3;
                            }
                        } else if (u_i_bN < 75) {
                            u_i_bN += 3;
                        }

                        var176 = UIfc_g.u_i_c - 5 + 100;
                        var177 = (75 - u_i_bN) * 130 / var191;
                        if (u_i_bN >= 75) {
                            var177 = 0;
                        } else if (u_i_bN <= var192) {
                            var177 = 132;
                        }

                        sprite12 = menuSprites[5];
                        var191 = var177 + 72;
                        int var193 = var176;
                        Graphics graphics37 = GameEngine.graphics;
                        sprite12.um_a_168(graphics37, 0, var176, var191, 2, 0, 0);
                        sprite12 = menuSprites[5];
                        var176 = var177 + 72 + 20;
                        Graphics graphics38 = GameEngine.graphics;
                        sprite12.um_a_168(graphics38, 0, var193, var176, 0, 0, 0);
                    }

                    um_e_303(0, 72, DeviceConfig.screenWidth, 145);
                    sprite12 = u_aoh_c[1];
                    int var196 = u_i_bN;
                    int var197 = UIfc_g.u_i_a;
                    short[] shorts11 = shorts10;
                    String text18 = text17;
                    Graphics graphics39 = GameEngine.graphics;
                    sprite12.um_a_172(graphics39, text18, shorts11, var197, var196, 0, -1, 17, -1);
                    byte var201 = -1;
                    switch (screenCenterX7) {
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

                    um_e_303(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                    if (var201 >= 0) {
                        sprite12 = menuSprites[25];
                        byte var202 = var201;
                        Graphics graphics40 = GameEngine.graphics;
                        sprite12.um_a_168(graphics40, var202, 105, 240, 0, 0, 0);
                    }

                    u_aoh_c[1].um_d_283(3);
                    numberBuffer.delete(0, numberBuffer.length());
                    numberBuffer.append("< ");
                    numberBuffer.append(u_i_bl + 1);
                    numberBuffer.append("/");
                    numberBuffer.append(21);
                    numberBuffer.append(" >");
                    sprite12 = u_aoh_c[1];
                    Graphics graphics41 = GameEngine.graphics;
                    String text19 = numberBuffer.toString();
                    int var206 = UIfc_g.u_i_b;
                    String text20 = text19;
                    Graphics g6 = graphics41;
                    sprite12.um_a_171(g6, text20, var206, 275, 17, true);
                }
                break;
            case 32:
                stateAbout(var0);
                break;
            case 33:
                um_x_393(var0);
                break;
            case 34:
                stateInGameOptions(var0);
                break;
            case 35:
                int var209 = var0;
                if (var0 == 0) {
                    setPopupTitle(62);
                    um_a_128(1, null);
                    um_m_356(1);
                    um_n_361(0);
                    um_c_266(-1, 2);
                    u_z_U = true;
                }

                if (var209 == 1) {
                    handleMenuInputWithFlag(1, 5, 5, true);
                }

                boolean var210;
                if (var209 == 2 && (var210 = u_z_U | GameEngine.hasJustResumed)) {
                    switch (u_i_bQ) {
                        case 41:
                            um_Z_63();
                            break;
                        case 42:
                        case 43:
                            um_q_370();
                    }

                    int var211 = DeviceConfig.screenWidth >> 1;
                    int var212 = DeviceConfig.screenHeight >> 1;
                    drawPopupFrame(var211, var212);
                    drawPopupHeadline(var211, var212);
                    int[] ints2 = new int[4];
                    menuSprites[3].um_a_112(u_i_cv, 0, ints2, 0);
                    u_aoh_c[1].um_d_283(1);
                    short[] shorts12 = u_aoh_c[1].um_a_153(GameEngine.um_b_225(25 + u_i_bl), screenWidth - 30);
                    AnimatedSprite sprite13 = u_aoh_c[1];
                    Graphics graphics42 = GameEngine.graphics;
                    String text21 = GameEngine.um_b_225(25 + u_i_bl);
                    short[] shorts13 = shorts12;
                    String text22 = text21;
                    Graphics g7 = graphics42;
                    sprite13.um_a_172(g7, text22, shorts13, 15, 170, 0, -1, 6, -1);
                    u_z_U = false;
                }
                break;
            case 36:
                um_z_399(var0);
                break;
            case 37:
                stateRatePrompt(var0);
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
                int var221 = var0;
                if (var0 == 0) {
                    um_o_365(2);
                    um_p_369(0);
                    setPopupTitle(26);
                    um_a_128(2, u_ai_B);
                    um_c_266(1, 2);
                    u_z_U = true;
                }

                if (var221 == 4) {
                    um_p_369(0);
                }

                if (var221 == 5) {
                    um_p_369(0);
                }

                if (var221 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_p_369(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        um_l_349();
                        um_Q_46(3);
                        saveGameData();
                        if (u_i_bo == 0) {
                            pushOrRewindToState(17);
                        } else {
                            um_R_47();
                            um_a_79(2, 41);
                            um_g_315(4);
                        }
                    }
                }

                boolean var222;
                if (var221 == 2 && (var222 = u_z_U | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite14 = menuSprites[4];
                    Graphics graphics43 = GameEngine.graphics;
                    sprite14.um_a_168(graphics43, 0, 0, 0, 0, 0, 0);
                    sprite14 = menuSprites[4];
                    Graphics graphics44 = GameEngine.graphics;
                    sprite14.um_a_168(graphics44, 1, 0, 0, 0, 0, 0);
                    sprite14 = menuSprites[7];
                    int var226 = screenBottom - 32;
                    int screenCenterX8 = screenCenterX;
                    Graphics graphics45 = GameEngine.graphics;
                    sprite14.um_a_168(graphics45, 0, screenCenterX8, var226, 0, 0, 0);
                    drawPopup(u_i_bo, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                }
                break;
            case 46:
                um_I_27(var0);
        }

        if (var0 == 2 && gameState != 33 && gameState != 34) {
            u_i_C++;
            u_i_av++;
        }
    }

    public final void um_a_65() {
        if (!k_z_e) {
            k_z_e = true;

            try {
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (isSoundPlaying(0)) {
                    k_i_g = um_a_64();
                } else {
                    k_i_g = -1;
                }

                um_f_307(5);
                showOnDisplay();
                SoundManager.postRelease(0);
            } catch (Exception e) {
            }

            super.um_a_65();
        }
    }

    public final void um_b_222() {
        if (k_z_e) {
            try {
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (gameState != 42 && km_g_603(k_i_g)) {
                    boolean var0 = false;
                    int var1 = k_i_g;
                    boolean var2 = false;
                    um_a_109(0, var1, var0, 0);
                }

                um_f_307(4);
            } catch (Exception e) {
            }

            k_z_e = false;
            super.um_b_222();
        }
    }

    private static void um_g_315(int var0) {
        if (stateStackDepth < 32) {
            um_e_298(var0);
            k_ai_c[stateStackDepth++] = var0;
        }
    }

    private static void um_l_349() {
        if (stateStackDepth > 0) {
            um_e_298(k_ai_c[--stateStackDepth - 1]);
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
            um_l_349();
        } else {
            um_g_315(var0);
        }
    }

    static int getStackedState(int var0) {
        return var0 <= 32 && var0 > 0 ? k_ai_c[var0 - 1] : 0;
    }

    private static void um_a_79(int var0, int var1) {
        u_i_bg = var0;
        u_i_bh = var1;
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
        short var5 = 255;
        var1 = var1;
        var0 = var0;
        var3 = false;
        var4 = false;
        if (var0 == 3) {
            var3 = true;
            var4 = true;
        }

        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).um_a_195(GameEngine.um_a_75(var0), 0);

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
            sprite.um_a_65();
        }

        return sprite;
    }

    private static void initSoundSystem() {
        try {
            GameEngine.loadMimeTypeTable("/0");
            SoundManager.um_b_227(22);
            SoundManager.um_f_307(100);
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

    private static void um_a_111(int var0, int var1, boolean var2, boolean var3) {
        if (var0 >= 0) {
            u_az_a[var0] = true;
            u_ai_aR[var0] = 1;
        }
    }

    private static AnimatedSprite um_a_124(int var0, boolean var1, int var2, int var3) {
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).um_a_195(GameEngine.um_a_75(var0), 0);
        return sprite;
    }

    private static void um_a_122(int var0, boolean var1) {
        menuSprites[var0] = um_a_124(var0, var1, 0, -1);
    }

    private static void um_b_230(int var0, int var1) {
        AnimatedSprite sprite;
        (sprite = menuSprites[var0]).um_a_82(0, var1, -1);
        menuSprites[var0].um_a_65();
    }

    private static void um_j_338(int var0) {
        if (var0 >= 0) {
            menuSprites[var0] = null;
        }
    }

    private static void um_k_345(int var0) {
        if (var0 >= 0) {
            u_az_b[var0] = true;
        }
    }

    private static void loadSoundEffect(int var0) {
        if (u_z_I) {
            String text = "/8";
            SoundManager.um_a_156("/8", var0, false);
        } else {
            byte[] bytes = GameEngine.um_a_75(var0);
            if (u_ox_a == null) {
                u_ox_a = new SimpleAudioPlayer(22, false);
            }

            SimpleAudioPlayer.setSoundData(var0, bytes, SimpleAudioPlayer.formatForId(var0));
        }
    }

    private static void um_c_266(int var0, int var1) {
        u_i_bk = var0;
        u_i_bj = var1;
    }

    private static String getSoftKeyLabel(int var0) {
        return var0 < 4 && var0 > -1 ? u_astr_a[var0] : null;
    }

    private static void um_m_356(int var0) {
        if (u_as_c == null) {
            u_as_c = new short[32];
        } else {
            for (int var1 = 0; var1 < 32; var1++) {
                u_as_c[var1] = 0;
            }
        }

        u_i_bB = var0;
        u_i_bl = 0;
        u_i_bm = var0;
        u_i_bz = DeviceConfig.screenWidth;
        u_i_bA = 0;
        u_z_y = false;
    }

    private static void um_n_361(int var0) {
        if (var0 >= u_i_bm && u_i_bm != 0) {
            var0 %= u_i_bm;
        }

        u_i_bl = var0;
    }

    private static boolean handleMenuInput(int var0, int var1, int var2) {
        return handleMenuNavigation(1, -1, var1, var2, false, false);
    }

    private static boolean handleMenuInputWithFlag(int var0, int var1, int var2, boolean var3) {
        return handleMenuNavigation(var0, -1, var1, var2, var3, false);
    }

    private static boolean um_a_105(int var0, int var1, int var2, boolean var3, boolean var4, boolean var5) {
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
                            u_as_c[u_i_bl] = (short)((u_as_c[u_i_bl] + 1) % var0);
                            var6 = true;
                        }
                    } else if (var0 > 1) {
                        u_as_c[u_i_bl] = (short)((u_as_c[u_i_bl] - 1 + var0) % var0);
                        var6 = true;
                    }
                } else if (u_i_bm > 1) {
                    var0 = u_i_bl;

                    do {
                        u_i_bl = (u_i_bl + 1) % u_i_bm;
                    } while ((var1 & 1 << u_i_bl) == 0 && u_i_bl != var0);

                    if (var0 != u_i_bl) {
                        var6 = true;
                    }
                }
            } else {
                var0 = u_i_bl;

                do {
                    u_i_bl = (u_i_bl - 1 + u_i_bm) % u_i_bm;
                } while ((var1 & 1 << u_i_bl) == 0 && u_i_bl != var0);

                if (var0 != u_i_bl) {
                    var6 = true;
                }
            }

            if (var6) {
                u_z_U = true;
                u_i_bx = DeviceConfig.screenWidth;
                u_i_bD = 0;
                u_i_bN = 75;
            }
        }

        if ((var2 & 2) != 0 && (var5 == 18 || var5 == 5 || var5 == 11)) {
            if (gameState != 33 || (u_ai_ad.length != 5 || u_i_bl != 1) && (u_ai_ad.length != 6 || u_i_bl != 2)) {
                if ((var3 & 2) != 0 && gameState != 30 && gameState != 34 && (!u_z_s || gameState != 33 || u_i_bl != 0)) {
                    um_a_109(0, 19, false, 15);
                }

                u_i_bD = 0;
                return true;
            } else {
                u_z_U = true;
                boolean var7;
                if (!(u_z_r = var7 = !u_z_r)) {
                    showOnDisplay();
                } else {
                    um_a_109(0, 19, false, 15);
                }

                return false;
            }
        } else {
            if ((var2 & 4) != 0 && var5 == 19) {
                um_l_349();
                u_i_bD = 0;
            }

            return false;
        }
    }

    private static void um_o_365(int var0) {
        u_i_bo = 0;
        u_i_bp = var0;
    }

    private static void um_a_128(int var0, int[] ints) {
        u_i_cv = var0;
        u_ai_ad = ints;
    }

    private static void um_p_369(int var0) {
        u_i_bo = 0;
        u_z_U = true;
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
                if (!keyHeld && (var2 == 2 || var2 == 14) && u_i_bp > 1) {
                    u_i_bo = (u_i_bo + 1) % u_i_bp;
                    var4 = true;
                }
            } else if (u_i_bp > 1) {
                u_i_bo = (u_i_bo - 1 + u_i_bp) % u_i_bp;
                var4 = true;
            }

            if (var4) {
                u_z_U = true;
            }
        }

        if ((var0 & 2) == 0 || var2 != 18 && var2 != 5 && var2 != 11) {
            if ((var0 & 4) != 0 && var2 == 19) {
                um_l_349();
            }

            return false;
        } else {
            if ((var1 & 2) != 0) {
                if (gameState != 30 && gameState != 34) {
                    um_a_109(0, 19, false, 0);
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

    private static void um_n_359() throws Exception {
        if (u_ai_t != null) {
            byte[] bytes;
            (bytes = new byte[(u_ai_t.length << 2) + (u_ai_u.length << 2) + 1])[0] = (byte)(u_ai_t.length + u_ai_u.length);

            for (int var1 = 0; var1 < u_ai_t.length; var1++) {
                writeIntLE(bytes, 1 + (var1 << 2), u_ai_t[var1]);
            }

            for (int var2 = 0; var2 < u_ai_u.length; var2++) {
                writeIntLE(bytes, 1 + (var2 << 2) + (u_ai_t.length << 2), u_ai_u[var2]);
            }

            GameEngine.saveRms("Sonic_Racing_Mode_Record", bytes);
        }
    }

    private static void um_o_363() throws Exception {
        if (u_ai_s != null) {
            byte[] bytes;
            (bytes = new byte[(u_ai_s.length << 2) + 1])[0] = (byte)u_ai_s.length;

            for (int var1 = 0; var1 < u_ai_s.length; var1++) {
                writeIntLE(bytes, 1 + (var1 << 2), u_ai_s[var1]);
            }

            GameEngine.saveRms("Sonic_Racing_Time_Attack", bytes);
        }
    }

    private static void saveGameData() throws Exception {
        byte[] bytes;
        (bytes = new byte[SaveRecordLayout.RECORD_SIZE])[0] = (byte)SaveRecordLayout.RECORD_SIZE;
        bytes[1] = (byte)u_i_bq;
        writeIntLE(bytes, 2, unlockedDriverFlags);
        writeIntLE(bytes, 6, unlockedTrackFlags);
        writeIntLE(bytes, 10, unlockedClassFlags);
        bytes[14] = (byte)u_i_du;
        bytes[15] = (byte)u_i_dv;
        writeIntLE(bytes, 16, completedCupFlags);
        bytes[17] = (byte)(u_z_aa ? 1 : 0);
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
                if (u_z_I) {
                    return SoundManager.um_a_74(0);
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

    private static void um_b_240(int var0, int var1, boolean var2) {
        um_a_109(0, var1, var2, 0);
    }

    static void um_a_109(int var0, int var1, boolean var2, int var3) {
        if (u_z_r) {
            if (var1 < 0) {
                return;
            }

            try {
                if (!u_z_I) {
                    if (u_ox_a == null) {
                        return;
                    }

                    if (SimpleAudioPlayer.isPlaying() && !km_g_603(var1)) {
                        if (km_g_603(u_i_c)) {
                            return;
                        }

                        if (getSoundPriority(var1) < getSoundPriority(SoundManager.getChannelSoundId(var0))) {
                            return;
                        }
                    }

                    u_ox_a.km_a_146(var1, var2 ? 1 : 0, true);
                    return;
                }

                if (SoundManager.um_a_74(var0) && !km_g_603(var1)) {
                    if (km_g_603(u_i_c)) {
                        return;
                    }

                    if (getSoundPriority(var1) < getSoundPriority(SoundManager.getChannelSoundId(var0))) {
                        return;
                    }
                }

                if (var1 > 7) {
                    var3 = 7;
                }

                if (var1 == 4) {
                    SoundManager.um_a_89(var0, var1, 3, 100, var3);
                } else {
                    SoundManager.um_a_89(var0, var1, 1, 100, var3);
                }

                u_i_c = var1;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static void um_q_372(int var0) {
        try {
            if (!u_z_I) {
                if (u_ox_a != null) {
                    u_ox_a.queueStop();
                }

                return;
            }

            u_i_c = -1;
            SoundManager.um_e_298(0);
        } catch (Exception e) {
        }
    }

    static void showOnDisplay() {
        um_a_64();
        if (u_z_I) {
            if (um_a_64() != 19) {
                um_q_372(0);
                return;
            }
        } else if (u_ox_a != null) {
            u_ox_a.queueStop();
        }
    }

    static int um_a_64() {
        if (u_z_r) {
            if (u_z_I) {
                return u_i_c;
            }

            if (u_ox_a == null) {
                u_ox_a = new SimpleAudioPlayer(22, false);
            }

            return u_ox_a.currentSoundId;
        } else {
            return -1;
        }
    }

    private static void um_q_370() {
        um_a_188(false);
        if (!isRaceFinished) {
            um_ac_215();
            if (selectedEventCategory == 6) {
                drawTutorialOverlay();
            }
        }

        if (isRaceFinished) {
            if (u_z_K && um_a_66()) {
                u_aoh_c[1].um_d_283(0);
                AnimatedSprite sprite = u_aoh_c[1];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_225(50);
                int var3 = DeviceConfig.screenWidth >> 1;
                int var4 = DeviceConfig.screenHeight - 14;
                int var5 = var3;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_171(g, text2, var5, var4, 3, true);
            }

            byte var8 = 0;
            switch (raceEventType[var8]) {
                case 0:
                case 5:
                    u_os_a.um_a_65();
                    if (u_z_K) {
                        AnimatedSprite sprite2 = menuSprites[14];
                        int var10 = RaceHudLayout.LOSE_PICTURE_Y;
                        int var11 = RaceHudLayout.LOSE_PICTURE_X;
                        int racePosition = playerRacer.racePosition;
                        Graphics graphics2 = GameEngine.graphics;
                        sprite2.um_a_168(graphics2, racePosition, var11, var10, 0, 0, 0);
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
                    if (u_z_J) {
                        if (u_z_W) {
                            u_os_a.um_a_65();
                            if (u_z_K) {
                                AnimatedSprite sprite3 = menuSprites[14];
                                int var15 = 14 + playerRacer.racePosition;
                                int var16 = RaceHudLayout.LOSE_PICTURE_Y;
                                int var17 = RaceHudLayout.LOSE_PICTURE_X;
                                int var18 = var15;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite3.um_a_168(graphics3, var18, var17, var16, 0, 0, 0);
                            }
                        } else {
                            u_os_a.um_a_65();
                            AnimatedSprite sprite4 = menuSprites[14];
                            int var21 = RaceHudLayout.LOSE_PICTURE_Y;
                            int var22 = RaceHudLayout.LOSE_PICTURE_X;
                            Graphics graphics4 = GameEngine.graphics;
                            sprite4.um_a_168(graphics4, 13, var22, var21, 0, 0, 0);
                        }
                    }
            }
        }

        km_H_29();
    }

    private static void um_r_373() {
        RaceEntity.isItemBoxEffectActive = false;
        RaceEntity.isRingEffectActive = false;
        RaceEntity.isCrashEffectActive = false;
        resetSegmentMarks();
        dynamicRoadObjects = null;
        RaceEffects.initEffectPool();
        RaceEntity.deactivateAllProjectiles();
        u_i_dJ = 0;
        byte var0 = 0;
        int[][] ints = eventParams[raceTrackIndex[var0]];
        var0 = 0;
        lapCount = ints[raceVariantIndex[var0]][5];
        var0 = 0;
        if (raceEventType[var0] == 0 && !u_z_A) {
            lapCount = u_as_a[13] + 1;
        }

        u_ai_q = new int[racers.length];
        u_ai_aT = new int[lapCount];
        u_i_eW = 0;
        u_i_eX = 0;
        u_z_X = true;
        var0 = 0;
        u_i_eY = milliToFixed(trackInfoE[raceTrackIndex[var0]][0] * 10);
        isRaceLoaded = true;
        u_z_Y = false;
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
                    timeAttackMedalTimes[var2] = u_ai_s[u_as_a[12] * 3 + var2];
                }

                if (timeAttackMedalTimes[0] == 0) {
                    hasNoRecordYet = true;
                } else {
                    hasNoRecordYet = false;
                    u_i_bX = timeAttackMedalTimes[0];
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
                um_k_347(0, milliToFixed(GameEngine.randomRange(8, 12) * 1000));
                isStopAndGoPenaltyActive = false;
                stopAndGoViolationCount = 0;
                stopAndGoTime = 0;
                if ((stopAndGoBestScore = u_ai_t[u_as_a[12]]) == 0) {
                    hasNoRecordYet = true;
                } else {
                    u_i_bX = stopAndGoBestScore;
                    hasNoRecordYet = false;
                }
                break;
            case 5:
                lastButNotLeastScore = 0;
                lastButNotLeastTickMs = System.currentTimeMillis();
                if ((lastButNotLeastBestScore = u_ai_u[u_as_a[12]]) == 0) {
                    hasNoRecordYet = true;
                } else {
                    hasNoRecordYet = false;
                }
            case 6:
            default:
                break;
            case 7:
                u_i_cD = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var5 = u_i_cB = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints3 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                u_i_cC = var5 + ints3[raceVariantIndex[var0]][7];
                u_ai_af = new int[3];

                for (int var7 = 0; var7 < u_ai_af.length; var7++) {
                    var0 = 0;
                    int[][] ints4 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_af[var7] = milliToFixed(ints4[raceVariantIndex[var0]][var7 + 1]);
                }
                break;
            case 8:
                u_i_cA = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var9 = u_i_cy = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints5 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                u_i_cz = var9 + ints5[raceVariantIndex[var0]][7];
                u_ai_ae = new int[3];

                for (int var11 = 0; var11 < u_ai_ae.length; var11++) {
                    var0 = 0;
                    int[][] ints6 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_ae[var11] = milliToFixed(ints6[raceVariantIndex[var0]][var11 + 1]);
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
        u_i_eF = 0;
        u_i_eG = -1;
        u_j_d = -1L;
        u_i_aw = 50 + (u_as_a[18] - 1) * 25;
        int var25 = GameEngine.FIXED_ONE * u_i_aw / 100;
        RaceEntity.u_i_ap = um_b_232(RaceEntity.u_i_aj, RaceEntity.u_i_ak, var25);
        RaceEntity.u_i_aq = um_b_232(RaceEntity.u_i_al, RaceEntity.u_i_am, var25);
        RaceEntity.u_i_ar = um_b_232(RaceEntity.u_i_an, RaceEntity.u_i_ao, var25);
        um_R_48(1);
        playerRacer.isActive = true;
        playerRacer.u_i_i = 1;
        RaceEntity.u_i_F = 0;
        RaceEntity.u_i_B = 0;
        um_aa_213();
        cameraPitch = 0;
        backgroundYawAccum = 0;
        backgroundPitchAccum = 0;
        u_z_H = false;
        raceStartPhase = 0;
        cameraYaw = 0;
        cameraYawExtra = 0;
        cameraLateral = playerRacer.lateralPosition;
        cameraProgress = 0;
        cameraSegment = 0;
        u_i_eu = 0;
        u_i_ew = 0;
        u_i_ex = 0;
        u_i_ep = 0;
        randomizeSpeedLines();
        RaceEntity.um_b_222();
        um_Y_61();
        u_i_av = 0;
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
        um_a_188(false);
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
        u_i_dw = var28;
        u_i_dx = var29;
        um_W_58(0);
        AnimatedSprite sprite = u_aoh_c[1];
        String text = GameEngine.um_b_225(30);
        sprite.um_a_163(text, null);
        u_i_dH = AnimatedSprite.textWidth;
        sortRacePositions();
        totalSegments = lapCount * segmentCount;
        u_i_dt = 0;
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
                    if (u_ai_at != null) {
                        int length = u_ai_at.length;
                        var0 = 0;
                        short[][] shorts2 = u_aaas_a[raceTrackIndex[var0]];
                        var0 = 0;
                        if (length == shorts2[raceVariantIndex[var0]].length * 3) {
                            var28 = 0;

                            while (true) {
                                if (var28 >= u_ai_at.length) {
                                    break label116;
                                }

                                u_ai_at[var28] = 0;
                                var28++;
                            }
                        }
                    }

                    u_ai_at = null;
                    var0 = 0;
                    shorts = u_aaas_a[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_at = new int[shorts[raceVariantIndex[var0]].length * 3];
                }
            }
        }

        u_i_dC = -1;
        u_i_dE = -1;
        u_i_dD = 0;
        u_i_dF = 0;
    }

    public static void resetSegmentMarks() {
        for (int var0 = 0; var0 < segmentCount; var0++) {
            u_ai_n[var0] = 0;
            u_ab_c[var0] = 0;
            u_ab_d[var0] = 0;
        }
    }

    private static void km_H_29() {
        if (u_z_t && areCheatsEnabled) {
            Font defaultFont = Font.getDefaultFont();
            GameEngine.graphics.setFont(defaultFont);
            int var1;
            if ((var1 = (int)(System.currentTimeMillis() - u_j_a)) <= 0) {
                var1 = 1;
            }

            int var2 = 100000 / var1;
            u_i_br++;
            int var3;
            if ((var3 = (int)(System.currentTimeMillis() - u_j_b)) <= 0) {
                var3 = 1;
            }

            int var4 = u_i_br * 100000 / var3;
            GameEngine.graphics.setColor(0);
            int screenWidth2 = DeviceConfig.screenWidth;
            int font = GameEngine.graphics.getFont().getHeight();
            int var7 = screenWidth2;
            GameEngine.um_c_276(GameEngine.graphics, 0, 0, var7, font);
            var7 = 16777215;
            GameEngine.graphics.setColor(var7);
            GameEngine.um_a_155(
                "Fps:" + var2 / 100 + "." + var2 % 100 + " - Avg fps:" + var4 / 100 + "." + var4 % 100 + "seg:" + playerRacer.segmentIndex, 0, 0, 20
            );
            u_j_a = System.currentTimeMillis();
        }
    }

    private static void um_t_379() {
        u_z_t = !u_z_t;
    }

    private static void um_u_382() {
        int var0 = u_i_bw;
        byte var1 = -1;
        u_i_bv = var0 << 1;
        u_z_u = true;
        u_i_bu = var0;
    }

    private static boolean um_a_66() {
        if (u_z_u) {
            return u_i_bv > u_i_bu;
        } else {
            return u_i_bv > 0 ? u_i_bv / u_i_bu % 2 == 0 : false;
        }
    }

    private static boolean um_g_316(int var0) {
        if ((u_i_bv -= var0) < 0) {
            if (!u_z_u) {
                u_i_bv = 0;
                return true;
            }

            u_i_bv = u_i_bv + (u_i_bu << 1);
        }

        return false;
    }

    private static void setScreenTitle(int var0) {
        u_str_b = GameEngine.um_b_225(var0);
        AnimatedSprite sprite = u_aoh_c[0];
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
        sprite.um_a_168(graphics, 0, var0, 0, 0, 0, 0);
        u_aoh_c[0].um_d_283(0);
        sprite = u_aoh_c[0];
        String text = u_str_c;
        sprite.um_a_163(text, null);
        sprite = u_aoh_c[0];
        int var4 = var0 + -4;
        String text2 = u_str_c;
        Graphics graphics2 = GameEngine.graphics;
        sprite.um_a_171(graphics2, text2, var4, 8, 17, true);
    }

    private static void um_a_202(int[] ints) {
        u_ai_w = ints;
        u_ai_x = new int[ints.length];

        for (int var1 = 0; var1 < u_ai_w.length; var1++) {
            AnimatedSprite sprite = u_aoh_c[1];
            String text = GameEngine.um_b_225(u_ai_w[var1]);
            sprite.um_a_163(text, null);
            u_ai_x[var1] = AnimatedSprite.textWidth;
        }

        u_i_bx = DeviceConfig.screenWidth;
    }

    private static void drawItemDescription() {
        if (u_i_bl < u_ai_w.length && u_i_bl >= 0) {
            u_aoh_c[1].um_d_283(1);
            AnimatedSprite sprite = u_aoh_c[1];
            String text = GameEngine.um_b_225(u_ai_w[u_i_bl]);
            sprite.um_a_163(text, null);
            sprite = u_aoh_c[1];
            Graphics graphics = GameEngine.graphics;
            String text2 = GameEngine.um_b_225(u_ai_w[u_i_bl]);
            int var4 = u_i_by;
            int var5 = u_i_bx;
            String text3 = text2;
            Graphics g = graphics;
            sprite.um_a_171(g, text3, var5, var4, 0, true);
        }
    }

    private static void um_x_391() {
        if (u_i_bl < u_ai_w.length && u_i_bl >= 0) {
            if (-(u_i_bx -= 2) > u_ai_x[u_i_bl]) {
                u_i_bx = DeviceConfig.screenWidth;
            }
        }
    }

    private static void setItemDescriptionTable(int[][] ints) {
        u_aai_c = ints;
        u_aai_d = new int[ints.length][];

        for (int var1 = 0; var1 < ints.length; var1++) {
            u_aai_d[var1] = new int[ints[var1].length];

            for (int var2 = 0; var2 < ints[var1].length; var2++) {
                AnimatedSprite sprite = u_aoh_c[1];
                String text = GameEngine.um_b_225(ints[var1][var2]);
                sprite.um_a_163(text, null);
                u_aai_d[var1][var2] = AnimatedSprite.textWidth;
            }
        }

        u_i_bx = DeviceConfig.screenWidth;
    }

    private static void drawTableItemDescription(int var0, int var1) {
        GameEngine.graphics.setColor(0);
        GameEngine.graphics.fillRect(0, u_i_by - 3, screenWidth, 3);
        u_aoh_c[1].um_d_283(1);
        AnimatedSprite sprite = u_aoh_c[1];
        String text = GameEngine.um_b_225(u_aai_c[0][var1]);
        sprite.um_a_163(text, null);
        sprite = u_aoh_c[1];
        Graphics graphics = GameEngine.graphics;
        String text2 = GameEngine.um_b_225(u_aai_c[0][var1]);
        int var6 = u_i_by;
        int var7 = u_i_bx;
        text = text2;
        Graphics g = graphics;
        sprite.um_a_171(g, text, var7, var6, 0, true);
    }

    private static void um_e_301(int var0, int var1) {
        if (-(u_i_bx -= 2) > u_aai_d[0][var1]) {
            u_i_bx = DeviceConfig.screenWidth;
        }
    }

    private static void um_y_394() {
        if ((u_i_bg & 8) != 0) {
            GameEngine.um_j_336();
            GameEngine.um_a_151(u_str_k, 2);
            GameEngine.closePackStream();
            if (u_z_A) {
                um_b_244(u_aai_g[u_as_a[16]][u_i_bG], true);
            } else if (u_i_bR > 0) {
                um_b_244(u_i_bR, false);
            }
        }

        GameEngine.um_a_148("/9");
        menuSprites[7] = null;
        um_a_122(7, true);
        AnimatedSprite sprite;
        (sprite = menuSprites[7]).um_a_82(0, 0, -1);
        um_b_230(7, 1);
        menuSprites[4] = null;
        um_a_122(4, true);
        if ((u_i_bg & 2) != 0 || (u_i_bg & 8) != 0) {
            if (menuSprites[9] == null) {
                um_a_122(9, false);
            }

            int[] ints = AnimatedSprite.um_a_129(4, (int[])menuSprites[9].um_a_69(0));
            menuSprites[9].um_a_128(1, ints);
            menuSprites[9].paletteCount++;
            int var2;
            if ((var2 = getDriverPortraitSpriteId(u_i_bL)) >= 0 && menuSprites[var2] == null) {
                um_a_122(var2, false);
            }
        }

        GameEngine.closePackStream();
        u_ai_p = AnimatedSprite.u_ai_a;
        if (u_aoh_c[0] == null) {
            GameEngine.um_a_148("/4");
            u_aoh_c[0] = loadSpriteImpl(0, 15, 255, true, true);
            short[] shorts = (short[])GameEngine.um_a_69(2);
            u_aoh_c[0].um_a_211(shorts);
            u_aoh_c[0].um_c_263(0);
            GameEngine.closePackStream();
        }

        GameEngine.um_j_336();
        GameEngine.um_a_151(u_str_k, 1);
        u_str_d = GameEngine.um_b_225(0);
        u_str_e = GameEngine.um_b_225(1);
        GameEngine.closePackStream();
    }

    private static void drawMenuList(int var0, int[] ints) {
        int var2 = ((u_z_U | GameEngine.hasJustResumed) ? 1 : 0);
        um_g_316(milliToFixed(GameEngine.frameDeltaMs));
        if (((var2) != 0)) {
            if (menuSprites[1] != null) {
                menuSprites[1].um_b_222();
                um_j_338(1);
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var5 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 0, screenCenterX2, var5, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            var5 = u_i_cq;
            screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 6, screenCenterX2, var5, 0, 0, 0);
            var2 = DeviceConfig.screenWidth - 176 >> 1;
            if (areCheatsEnabled) {
                sprite = u_aoh_c[1];
                String text = "CHEAT ENABLED";
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_171(graphics2, text, 0, 0, 20, true);
            }

            int var9 = var0;
            boolean var10;
            if (!(var10 = InGamePromotion.um_a_66()) && gameState == 6) {
                var9--;
            }

            int var11 = 15 + (230 - var9 * 28) / 2;

            for (int i = 0; i < var0 - (u_z_y ? 0 : u_i_bB - 1); i++) {
                int var13 = 1 << i;
                if (false) {
                    u_aoh_c[0].um_d_283(3);
                } else {
                    u_aoh_c[0].um_d_283(1);
                }

                if (i == 1 && gameState == 6) {
                    if (!var10) {
                        if (i == var0 - u_i_bB) {
                            u_i_bB--;
                        }
                        continue;
                    }

                    u_aoh_c[0].um_d_283(3);
                }

                byte var14 = -5;
                int var15 = 0;
                if (i == u_i_bl) {
                    u_aoh_c[0].um_d_283(2 - (u_i_bC & 1));
                    var14 = 5;
                    var15 = 1;
                }

                int var16 = u_z_y ? u_i_bA + var2 + -15 : u_i_bz;
                int var17 = u_z_y ? -240 : var2 + -15;
                String text2;
                int var19;
                String text3;
                int var21;
                if ((var19 = (text2 = GameEngine.um_b_225(ints[i])).length()) > 16) {
                    text3 = text2.substring(0, 14) + "...";
                    var21 = u_i_bD -= 2;
                    if ((var15 != 0) && var21 <= -var19 * 10) {
                        u_i_bD = 176 - var14 * 3;
                    }
                } else {
                    text3 = text2;
                    var21 = 0;
                }

                if (!u_z_y) {
                    sprite = menuSprites[8];
                    int var22 = 35 + (i == var0 - u_i_bB ? Math.max(var16, var17) : var17) + (i == u_i_bl ? 9 : 0);
                    int var23 = var11 + 12;
                    int var24 = var22;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_168(graphics3, 0, var24, var23, 0, 0, 0);
                    if (((var15) != 0)) {
                        if (var19 > 16) {
                            GameEngine.graphics.setClip(12, var11, 176, u_aoh_c[0].um_d_278() + 12);
                        }

                        sprite = u_aoh_c[0];
                        int var26 = (i == var0 - u_i_bB ? Math.max(var16, var17) : var17) + var14 + var21;
                        int var27 = var11 + 7;
                        int var28 = var26;
                        String text4 = text2;
                        Graphics graphics4 = GameEngine.graphics;
                        sprite.um_a_171(graphics4, text4, var28, var27, 20, true);
                        GameEngine.graphics.setClip(0, 0, screenWidth, screenHeight);
                        if (ints[i] == 197 && um_a_66() && hasAnyNewCup()) {
                            Image image = u_aimage_b[3];
                            int var32 = (i == var0 - u_i_bB ? Math.max(var16, var17) : var17) + var14 + var21 + 180;
                            int var33 = var11 + 7;
                            var15 = var32;
                            Image image2 = image;
                            GameEngine.um_a_173(GameEngine.graphics, image2, var15, var33, 20);
                        }
                    } else {
                        sprite = u_aoh_c[0];
                        int var35 = (i == var0 - u_i_bB ? Math.max(var16, var17) : var17) + var14;
                        int var36 = var11 + 7;
                        int var37 = var35;
                        String text5 = text3;
                        Graphics graphics5 = GameEngine.graphics;
                        sprite.um_a_171(graphics5, text5, var37, var36, 20, true);
                        if (ints[i] == 197 && um_a_66() && hasAnyNewCup()) {
                            Image image3 = u_aimage_b[3];
                            int var41 = (i == var0 - u_i_bB ? Math.max(var16, var17) : var17) + var14 + var21 + 180;
                            int var42 = var11 + 7;
                            var15 = var41;
                            Image image4 = image3;
                            GameEngine.um_a_173(GameEngine.graphics, image4, var15, var42, 20);
                        }
                    }

                    if (var16 <= var17 && u_i_bB > 1) {
                        u_i_bz = DeviceConfig.screenWidth;
                        u_i_bB = Math.max(1, u_i_bB - 1);
                    }

                    if (var10 && i == 1 && gameState == 6 && u_i_bB == 1 && u_z_aa && um_a_66()) {
                        GameEngine.graphics.drawImage(u_aimage_b[3], 203, var11 + 12, 20);
                    }
                } else {
                    if (i == var0 - u_i_bB) {
                        var15 = Math.max(var16, var17);
                    } else if (i > var0 - u_i_bB) {
                        var15 = var2 + -15;
                    } else {
                        var15 = var17;
                    }

                    if (u_i_bC != 0) {
                        var15 = Math.max(var16, var17);
                    }

                    sprite = menuSprites[8];
                    int var44 = var15 + 35 + (i == u_i_bl ? 9 : 0);
                    var19 = var11 + 12;
                    int var45 = var44;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.um_a_168(graphics6, 0, var45, var19, 0, 0, 0);
                    sprite = u_aoh_c[0];
                    int var47 = var15 + var14;
                    int var48 = var11 + 7;
                    var17 = var47;
                    String text6 = text3;
                    Graphics graphics7 = GameEngine.graphics;
                    sprite.um_a_171(graphics7, text6, var17, var48, 20, true);
                    if (u_i_bA <= -240 && u_i_bB > 1) {
                        u_i_bA = 0;
                        u_i_bB = Math.max(1, u_i_bB - 1);
                    }
                }

                var11 += 28;
            }
        }
    }

    private static void updateTrackInfoLines() {
        if (u_astr_b == null) {
            u_astr_b = new String[2];
        }

        switch (selectedEventCategory) {
            case 1:
                formatTime(u_ai_s[u_as_c[0] * 3], true, true, false);
                u_astr_b[0] = GameEngine.um_b_225(174);
                u_astr_b[1] = numberBuffer.toString();
                return;
            case 2:
            case 3:
            default:
                byte var0 = 0;
                u_astr_b[0] = GameEngine.um_b_225(151 + raceEventType[var0]);
                u_astr_b[1] = "";
                return;
            case 4:
                formatTime(u_ai_t[u_as_c[0]], true, true, false);
                u_astr_b[0] = GameEngine.um_b_225(174);
                u_astr_b[1] = numberBuffer.toString();
                return;
            case 5:
                char var1 = GameEngine.um_b_225(176).toCharArray()[0];
                formatThousands(u_ai_u[u_as_c[0]], var1, false);
                u_astr_b[0] = GameEngine.um_b_225(175);
                u_astr_b[1] = numberBuffer.toString();
        }
    }

    private static void um_s_378(int var0) {
        if (var0 == 0) {
            u_i_bE = 0;
            u_i_bF = 0;
            if (selectedEventCategory == 0) {
                um_m_356(2);
                um_n_361(0);
                u_as_c[0] = u_as_a[12];
                u_as_c[1] = 2;
            } else {
                um_m_356(1);
                um_n_361(0);
                u_as_c[0] = u_as_a[12];
                u_as_a[18] = 1;
            }

            setScreenTitle(31);
            um_c_266(1, 2);
            u_z_U = true;
            um_U_53();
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
            if (u_i_bE != 0) {
                return;
            }

            int var1 = 1;
            switch (u_i_bl) {
                case 0:
                    var1 = eventsByType[selectedEventCategory].length;
                    break;
                case 1:
                    var1 = 5;
            }

            boolean var2;
            if (!(var2 = um_j_339(u_as_c[0]))) {
                um_e_301(0, u_as_c[0]);
            }

            int var3 = var2 ? 7 : 5;
            int var4 = var2 ? 7 : 5;
            um_c_266(var2 ? 1 : -1, 2);
            if (handleMenuInputWithFlag(var1, var3, var4, false)) {
                byte var5 = 0;
                raceModeNames[0] = GameEngine.um_b_225(151 + raceEventType[var5]);
                var5 = 0;
                raceModeHints[0] = GameEngine.um_b_225(177 + raceEventType[var5]);
                isTutorialRace = true;
                if (selectedEventCategory == 0) {
                    um_a_79(2, 40);
                } else {
                    um_a_79(2, 41);
                }

                um_g_315(4);
            } else {
                if (raceTrackSlot[0] > eventsByType[selectedEventCategory][u_as_c[0]][0]) {
                    u_i_bF = -1;
                    if (raceTrackSlot[0] == eventsByType[selectedEventCategory].length - 1 && eventsByType[selectedEventCategory][u_as_c[0]][0] == 0) {
                        u_i_bF = 1;
                    }
                } else if (raceTrackSlot[0] < eventsByType[selectedEventCategory][u_as_c[0]][0]) {
                    u_i_bF = 1;
                    if (raceTrackSlot[0] == 0 && eventsByType[selectedEventCategory][u_as_c[0]][0] == eventsByType[selectedEventCategory].length - 1) {
                        u_i_bF = -1;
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
                raceTrackNames[0] = GameEngine.um_b_225(trackNameTextIds[raceTrackIndex[var6]][var1]);
                updateTrackInfoLines();
            }
        }

        if (var0 == 2) {
            if (u_i_bF != 0) {
                if (u_i_bF == -1) {
                    if ((u_i_bE += 16) >= screenCenterX) {
                        u_i_bE = 0;
                        u_i_bF = 0;
                    }
                } else if (u_i_bF == 1 && (u_i_bE -= 16) <= -screenCenterX) {
                    u_i_bE = 0;
                    u_i_bF = 0;
                }
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var10 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 0, screenCenterX2, var10, 0, 0, 0);
            byte var12 = 0;
            um_g_319(raceTrackIndex[var12], 121, 128, 10054707);
            var12 = 0;
            um_g_319(raceTrackIndex[var12], 120, 122, 0);
            var12 = 0;
            um_g_319(raceTrackIndex[var12], 120, 120, um_j_339(u_as_c[0]) ? 16711680 : 9803157);
            screenCenterX2 = menuSprites[6].um_a_68(1);
            var10 = u_i_C / 2 % screenCenterX2;
            int var13 = 0;
            short var14 = 0;
            int var15 = 0;
            switch (u_i_bl) {
                case 0:
                    var14 = 225;
                    var13 = 15;
                    var15 = 120;
                    break;
                case 1:
                    var14 = 210;
                    var13 = 30;
                    var15 = 272;
            }

            sprite = menuSprites[6];
            short var16 = (short)var15;
            short var17 = var14;
            int var18 = var10;
            Graphics graphics2 = GameEngine.graphics;
            sprite.um_a_169(graphics2, 1, var10, var17, var16, 0, 0, 0);
            sprite = menuSprites[6];
            int var20 = var15;
            int var21 = var13;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, var18, var21, var20, 0, 0, 0);
            drawTableItemDescription(0, u_as_c[0]);
            var15 = eventsByType[selectedEventCategory].length;
            var12 = 0;
            byte var22;
            var21 = ((var22 = raceTrackIndex[var12]) - 1 + var15) % var15;
            var20 = (var22 + 1 + var15) % var15;
            var13 = (var21 - 1 + var15) % var15;
            var15 = (var20 + 1 + var15) % var15;
            var18 = u_aoh_c[0].um_d_278();
            GameEngine.um_d_283(-1157627904);
            u_aoh_c[0].um_d_283(3);
            u_aoh_c[1].um_d_283(1);
            if (selectedEventCategory != 0) {
                if (selectedEventCategory != 1 && selectedEventCategory != 4 && selectedEventCategory != 5) {
                    sprite = u_aoh_c[1];
                    String text = u_astr_b[0];
                    int var24 = screenCenterX + -4;
                    String text2 = text;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_171(graphics3, text2, var24, 175, 17, true);
                } else {
                    sprite = u_aoh_c[1];
                    Graphics graphics4 = GameEngine.graphics;
                    String text3 = u_astr_b[0];
                    int var29 = screenCenterX + -4;
                    int var30 = 175 - u_aoh_c[0].um_d_278();
                    int var31 = var29;
                    String text4 = text3;
                    Graphics g = graphics4;
                    sprite.um_a_171(g, text4, var31, var30, 17, true);
                    sprite = u_aoh_c[1];
                    text3 = u_astr_b[1];
                    int var34 = screenCenterX + -4;
                    String text5 = text3;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite.um_a_171(graphics5, text5, var34, 180, 17, true);
                }
            } else {
                u_aoh_c[0].um_d_283(3);
                sprite = u_aoh_c[0];
                Graphics graphics6 = GameEngine.graphics;
                String text6 = GameEngine.um_b_225(50) + (u_as_c[1] + 1);
                int var39 = screenCenterX + -4;
                int var40 = 272 - (var18 >> 1);
                int var41 = var39;
                String text7 = text6;
                Graphics g2 = graphics6;
                sprite.um_a_171(g2, text7, var41, var40, 17, true);
            }

            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 42, DeviceConfig.screenWidth, 30);
            sprite = u_aoh_c[0];
            var12 = 0;
            String text8 = raceTrackNames[var12];
            int var45 = screenCenterX + -4;
            String text9 = text8;
            Graphics graphics7 = GameEngine.graphics;
            sprite.um_a_171(graphics7, text9, var45, 49, 17, true);
            int var48 = ((um_j_339(var13)) ? 1 : 0);
            boolean var49 = um_j_339(var21);
            boolean var50 = um_j_339(var22);
            boolean var51 = um_j_339(var20);
            int var52 = ((um_j_339(var15)) ? 1 : 0);
            if (u_i_bE == 0) {
                if (!var49) {
                    sprite = menuSprites[9];
                    var52 = UIfc_j.u_i_d + 96;
                    var48 = var21;
                    Graphics graphics8 = GameEngine.graphics;
                    sprite.um_a_168(graphics8, var48, var52, 210, 0, 0, 0);
                }

                if (!var50) {
                    sprite = menuSprites[9];
                    var52 = UIfc_j.u_i_e + 96;
                    byte var54 = var22;
                    Graphics graphics9 = GameEngine.graphics;
                    sprite.um_a_168(graphics9, var54, var52, 210, 0, 0, 0);
                }

                if (!var51) {
                    sprite = menuSprites[9];
                    var52 = UIfc_j.u_i_f + 96;
                    var48 = var20;
                    Graphics graphics10 = GameEngine.graphics;
                    sprite.um_a_168(graphics10, var48, var52, 210, 0, 0, 0);
                }

                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 208, DeviceConfig.screenWidth, 52);
                if (var49) {
                    sprite = menuSprites[9];
                    var48 = UIfc_j.u_i_d + 96;
                    var13 = var21;
                    Graphics graphics11 = GameEngine.graphics;
                    sprite.um_a_168(graphics11, var13, var48, 210, 0, 0, 0);
                }

                if (var50) {
                    sprite = menuSprites[9];
                    var13 = UIfc_j.u_i_e + 96;
                    byte var58 = var22;
                    graphics = GameEngine.graphics;
                    sprite.um_a_168(graphics, var58, var13, 210, 0, 0, 0);
                }

                if (var51) {
                    sprite = menuSprites[9];
                    int var59 = UIfc_j.u_i_f + 96;
                    var21 = var20;
                    graphics = GameEngine.graphics;
                    sprite.um_a_168(graphics, var21, var59, 210, 0, 0, 0);
                    return;
                }
            } else {
                if (u_i_bF == -1) {
                    if (!var49) {
                        sprite = menuSprites[9];
                        int var60 = -168 + u_i_bE;
                        int var61 = var21;
                        Graphics graphics12 = GameEngine.graphics;
                        sprite.um_a_168(graphics12, var61, var60, 210, 0, 0, 0);
                    }

                    if (!var50) {
                        sprite = menuSprites[9];
                        int var63 = UIfc_j.u_i_d + 96 + u_i_bE;
                        byte var64 = var22;
                        Graphics graphics13 = GameEngine.graphics;
                        sprite.um_a_168(graphics13, var64, var63, 210, 0, 0, 0);
                    }

                    if (!var51) {
                        sprite = menuSprites[9];
                        int var66 = UIfc_j.u_i_e + 96 + u_i_bE;
                        int var67 = var20;
                        Graphics graphics14 = GameEngine.graphics;
                        sprite.um_a_168(graphics14, var67, var66, 210, 0, 0, 0);
                    }

                    if ((var52 == 0)) {
                        sprite = menuSprites[9];
                        int var69 = UIfc_j.u_i_f + 96 + u_i_bE;
                        int var70 = var15;
                        Graphics graphics15 = GameEngine.graphics;
                        sprite.um_a_168(graphics15, var70, var69, 210, 0, 0, 0);
                    }
                } else if (u_i_bF == 1) {
                    if ((var48 == 0)) {
                        sprite = menuSprites[9];
                        int var72 = UIfc_j.u_i_d + 96 + u_i_bE;
                        int var73 = var13;
                        Graphics graphics16 = GameEngine.graphics;
                        sprite.um_a_168(graphics16, var73, var72, 210, 0, 0, 0);
                    }

                    if (!var49) {
                        sprite = menuSprites[9];
                        int var75 = UIfc_j.u_i_e + 96 + u_i_bE;
                        int var76 = var21;
                        Graphics graphics17 = GameEngine.graphics;
                        sprite.um_a_168(graphics17, var76, var75, 210, 0, 0, 0);
                    }

                    if (!var50) {
                        sprite = menuSprites[9];
                        int var78 = UIfc_j.u_i_f + 96 + u_i_bE;
                        byte var79 = var22;
                        Graphics graphics18 = GameEngine.graphics;
                        sprite.um_a_168(graphics18, var79, var78, 210, 0, 0, 0);
                    }

                    if (!var51) {
                        sprite = menuSprites[9];
                        int var81 = UIfc_j.u_i_g + 96 + u_i_bE;
                        int var82 = var20;
                        Graphics graphics19 = GameEngine.graphics;
                        sprite.um_a_168(graphics19, var82, var81, 210, 0, 0, 0);
                    }
                }

                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 208, DeviceConfig.screenWidth, 52);
                if (u_i_bF == -1) {
                    if (var49) {
                        sprite = menuSprites[9];
                        int var84 = -168 + u_i_bE;
                        int var85 = var21;
                        Graphics graphics20 = GameEngine.graphics;
                        sprite.um_a_168(graphics20, var85, var84, 210, 0, 0, 0);
                    }

                    if (var50) {
                        sprite = menuSprites[9];
                        int var87 = UIfc_j.u_i_d + 96 + u_i_bE;
                        byte var88 = var22;
                        Graphics graphics21 = GameEngine.graphics;
                        sprite.um_a_168(graphics21, var88, var87, 210, 0, 0, 0);
                    }

                    if (var51) {
                        sprite = menuSprites[9];
                        int var90 = UIfc_j.u_i_e + 96 + u_i_bE;
                        int var91 = var20;
                        Graphics graphics22 = GameEngine.graphics;
                        sprite.um_a_168(graphics22, var91, var90, 210, 0, 0, 0);
                    }

                    if (((var52) != 0)) {
                        sprite = menuSprites[9];
                        int var93 = UIfc_j.u_i_f + 96 + u_i_bE;
                        int var94 = var15;
                        Graphics graphics23 = GameEngine.graphics;
                        sprite.um_a_168(graphics23, var94, var93, 210, 0, 0, 0);
                        return;
                    }
                } else if (u_i_bF == 1) {
                    if (((var48) != 0)) {
                        sprite = menuSprites[9];
                        int var96 = UIfc_j.u_i_d + 96 + u_i_bE;
                        int var97 = var13;
                        Graphics graphics24 = GameEngine.graphics;
                        sprite.um_a_168(graphics24, var97, var96, 210, 0, 0, 0);
                    }

                    if (var49) {
                        sprite = menuSprites[9];
                        int var99 = UIfc_j.u_i_e + 96 + u_i_bE;
                        int var100 = var21;
                        Graphics graphics25 = GameEngine.graphics;
                        sprite.um_a_168(graphics25, var100, var99, 210, 0, 0, 0);
                    }

                    if (var50) {
                        sprite = menuSprites[9];
                        int var102 = UIfc_j.u_i_f + 96 + u_i_bE;
                        byte var103 = var22;
                        Graphics graphics26 = GameEngine.graphics;
                        sprite.um_a_168(graphics26, var103, var102, 210, 0, 0, 0);
                    }

                    if (var51) {
                        sprite = menuSprites[9];
                        int var105 = UIfc_j.u_i_g + 96 + u_i_bE;
                        int var106 = var20;
                        Graphics graphics27 = GameEngine.graphics;
                        sprite.um_a_168(graphics27, var106, var105, 210, 0, 0, 0);
                    }
                }
            }
        }
    }

    private static void um_A_1() {
        int[] ints = new int[4];
        int var1 = um_h_320();
        GameEngine.um_d_283(-872415232);
        int var2 = ((um_i_332(u_i_bl)) ? 1 : 0);
        int var3 = var1 >> 1;

        for (int var4 = 0; var4 < var1; var4++) {
            int var5 = 62 + var4 % var3 * 40;
            int var6 = 55 + var4 / var3 * 40;
            if (var4 == u_i_bl) {
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(var5 - 2, var6 - 2, 32, 32);
                GameEngine.graphics.setColor(16711680);
                GameEngine.graphics.fillRect(var5 + 7, var6 + 7, 32, 32);
            }

            if (var4 != u_i_bL || (var2 == 0)) {
                AnimatedSprite sprite = menuSprites[57];
                int var8 = var6;
                int var9 = var5;
                int var10 = var4;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_168(graphics, var10, var9, var8, 0, 0, 0);
            }

            if (!um_i_332(var4)) {
                GameEngine.um_d_283(-1879048192);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var5 + 2, var6 + 2, 32, 32);
            }
        }

        int var12 = 62 + u_i_bL % var3 * 40;
        int var13 = 55 + u_i_bL / var3 * 40;
        if (((var2) != 0)) {
            switch (u_b_b) {
                case 1:
                case 2:
                    AnimatedSprite sprite2 = menuSprites[57];
                    int var15 = var13;
                    var13 = var12;
                    var12 = u_i_bL;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_168(graphics2, var12, var13, var15, 0, 0, 0);
                    break;
                case 3:
                case 4:
                    AnimatedSprite sprite3 = menuSprites[57];
                    int var18 = u_i_bL + var1;
                    int var19 = var12 - 10;
                    int var20 = var13 - 8;
                    var13 = var19;
                    var12 = var18;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite3.um_a_168(graphics3, var12, var13, var20, 0, 0, 0);
                    break;
                case 5:
                case 6:
                    AnimatedSprite sprite4 = menuSprites[57];
                    int var23 = u_i_bL + var1;
                    int var24 = var12 - 6;
                    int var25 = var13 - 8;
                    var13 = var24;
                    var12 = var23;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite4.um_a_168(graphics4, var12, var13, var25, 0, 0, 0);
                    break;
                default:
                    AnimatedSprite sprite5 = menuSprites[57];
                    int var28 = u_i_bL + var1;
                    int var29 = var12 - 8;
                    int var30 = var13 - 8;
                    var13 = var29;
                    var12 = var28;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite5.um_a_168(graphics5, var12, var13, var30, 0, 0, 0);
            }
        }

        String text = GameEngine.um_b_225(getDriverNameTextId(u_i_bK));
        u_str_f = GameEngine.um_b_225(getDriverNameTextId(u_i_bL));
        AnimatedSprite sprite6 = u_aoh_c[0];
        String text2 = text;
        sprite6.um_a_163(text2, null);
        menuSprites[7].um_g_314(1);
        menuSprites[7].um_f_306(1);
        sprite6 = menuSprites[7];
        Graphics graphics6 = GameEngine.graphics;
        sprite6.um_a_168(graphics6, 1, 0, 150, 0, 0, 0);
        u_aoh_c[0].um_d_283(1);
        menuSprites[7].um_a_112(1, 0, ints, 0);
        sprite6 = u_aoh_c[0];
        var12 = ints[2] - ints[0] >> 1;
        String text3 = text;
        Graphics graphics7 = GameEngine.graphics;
        sprite6.um_a_171(graphics7, text3, var12, 144, 17, true);
        if (u_i_bE == 0) {
            u_b_b = 0;
            int driverPortraitSpriteId = getDriverPortraitSpriteId(u_i_bL);
            menuSprites[driverPortraitSpriteId].um_d_283(((var2) != 0) ? 0 : 1);
            sprite6 = menuSprites[driverPortraitSpriteId];
            Graphics graphics8 = GameEngine.graphics;
            sprite6.um_a_168(graphics8, 0, 15, 270, 0, 0, 0);
        } else {
            u_b_b++;
            int var40 = u_i_bF * DeviceConfig.screenWidth * (300 - u_i_bE) / 300;
            int var41 = u_i_bF * DeviceConfig.screenWidth * u_i_bE / 300;
            menuSprites[getDriverPortraitSpriteId(u_i_bK)].um_d_283(um_i_332(u_i_bK) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(u_i_bK)];
            var12 = 15 - var40;
            Graphics graphics9 = GameEngine.graphics;
            sprite6.um_a_168(graphics9, 0, var12, 270, 0, 0, 0);
            menuSprites[getDriverPortraitSpriteId(u_i_bL)].um_d_283(((var2) != 0) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(u_i_bL)];
            var2 = var41 + 15;
            Graphics graphics10 = GameEngine.graphics;
            sprite6.um_a_168(graphics10, 0, var2, 270, 0, 0, 0);
        }

        GameEngine.fillGradientRectAlpha(152, 176, 88, 112, 0, -16777216, 8);
        short var44 = 215;
        short var45 = 185;
        u_aoh_c[1].um_d_283(1);
        sprite6 = u_aoh_c[1];
        Graphics graphics11 = GameEngine.graphics;
        String text4 = GameEngine.um_b_225(189);
        Graphics g = graphics11;
        sprite6.um_a_171(g, text4, 185, 215, 40, true);
        sprite6 = u_aoh_c[1];
        graphics11 = GameEngine.graphics;
        String text5 = GameEngine.um_b_225(187);
        Graphics g2 = graphics11;
        sprite6.um_a_171(g2, text5, 185, 235, 40, true);
        sprite6 = u_aoh_c[1];
        graphics11 = GameEngine.graphics;
        String text6 = GameEngine.um_b_225(188);
        Graphics g3 = graphics11;
        sprite6.um_a_171(g3, text6, 185, 255, 40, true);
        int var53 = u_i_bL * 3;
        var1 = u_ai_au[var53] * 46 / 9 * (300 - u_i_bE) / 300;
        var2 = u_ai_au[var53 + 1] * 46 / 9 * (300 - u_i_bE) / 300;
        var3 = u_ai_au[var53 + 2] * 46 / 9 * (300 - u_i_bE) / 300;
        sprite6 = menuSprites[7];
        Graphics graphics12 = GameEngine.graphics;
        sprite6.um_a_168(graphics12, 2, 190, 203, 0, 0, 0);
        sprite6 = menuSprites[7];
        Graphics graphics13 = GameEngine.graphics;
        sprite6.um_a_168(graphics13, 2, 190, 223, 0, 0, 0);
        sprite6 = menuSprites[7];
        Graphics graphics14 = GameEngine.graphics;
        sprite6.um_a_168(graphics14, 2, 190, 243, 0, 0, 0);
        GameEngine.graphics.setClip(190, 203, var1, 12);
        sprite6 = menuSprites[7];
        int var57 = 3 + (u_ai_au[var53] >= 5 ? 1 : 0);
        Graphics graphics15 = GameEngine.graphics;
        sprite6.um_a_168(graphics15, var57, 190, 203, 0, 0, 0);
        GameEngine.graphics.setClip(190, 223, var2, 12);
        sprite6 = menuSprites[7];
        int var59 = 3 + (u_ai_au[var53 + 1] >= 5 ? 1 : 0);
        Graphics graphics16 = GameEngine.graphics;
        sprite6.um_a_168(graphics16, var59, 190, 223, 0, 0, 0);
        GameEngine.graphics.setClip(190, 243, var3, 12);
        sprite6 = menuSprites[7];
        int var61 = 3 + (u_ai_au[var53 + 2] >= 5 ? 1 : 0);
        Graphics graphics17 = GameEngine.graphics;
        sprite6.um_a_168(graphics17, var61, 190, 243, 0, 0, 0);
        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        sprite6 = menuSprites[7];
        int var63 = var1 + 190;
        Graphics graphics18 = GameEngine.graphics;
        sprite6.um_a_168(graphics18, 5, var63, 203, 0, 0, 0);
        sprite6 = menuSprites[7];
        int var65 = var2 + 190;
        Graphics graphics19 = GameEngine.graphics;
        sprite6.um_a_168(graphics19, 5, var65, 223, 0, 0, 0);
        sprite6 = menuSprites[7];
        int var67 = var3 + 190;
        Graphics graphics20 = GameEngine.graphics;
        sprite6.um_a_168(graphics20, 5, var67, 243, 0, 0, 0);
    }

    private static void stateClassSelect(int var0) {
        if (var0 == 0) {
            um_m_356(3);
            um_n_361(u_as_a[18]);
            setScreenTitle(46);
            um_c_266(1, 2);
            um_a_202(u_ai_L);
            u_z_U = true;
        }

        if (var0 == 3) {
            u_as_a[18] = (short)u_i_bl;
        }

        if (var0 == 1) {
            boolean var1;
            int var2 = (var1 = um_k_346(u_i_bl)) ? 7 : 5;
            int var3 = var1 ? 7 : 5;
            um_c_266(var1 ? 1 : -1, 2);
            if (handleMenuInputWithFlag(1, var2, var3, true) && u_ai_K[u_i_bl] != -1) {
                um_g_315(u_ai_K[u_i_bl]);
            }

            if (GameEngine.isKeyJustPressed(19)) {
                um_l_349();
                um_l_349();
                um_g_315(17);
            }

            um_x_391();
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var6 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 0, screenCenterX2, var6, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            var6 = u_i_cq;
            screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 6, screenCenterX2, var6, 0, 0, 0);

            for (int var8 = 2; var8 >= 0; var8--) {
                if (um_k_346(var8)) {
                    menuSprites[10].um_d_283(0);
                } else {
                    menuSprites[10].um_d_283(1);
                }

                int var9 = 7 + var8 * 4 + var8 * 74;
                screenCenterX2 = 70 + var8 * 20;
                sprite = menuSprites[10];
                int var10 = screenCenterX2;
                int var11 = var9;
                int var12 = var8;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_168(graphics2, var12, var11, var10, 0, 0, 0);
                if (var8 == u_i_bl) {
                    sprite = menuSprites[10];
                    int var14 = 3 + u_i_C % 6;
                    var12 = screenCenterX2;
                    int var15 = var9;
                    var6 = var14;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_168(graphics3, var6, var15, var12, 0, 0, 0);
                }
            }

            if (!um_k_346(u_i_bl)) {
                drawItemDescription();
            }
        }
    }

    private static void um_b_244(int var0, boolean param1) { int var1 = param1 ? 1 : 0;
        selectedEventCategory = 0;
        um_U_53();
        RaceEffects.um_e_296();
        raceTrackSlot[0] = (byte)var0;
        raceTrackIndex[0] = (byte)var0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        if (((var1) != 0)) {
            raceModeNames[0] = GameEngine.um_b_225(199);
        } else {
            var1 = 0;
            raceModeNames[0] = GameEngine.um_b_225(151 + raceEventType[var1]);
        }

        var1 = 0;
        raceModeHints[0] = GameEngine.um_b_225(177 + raceEventType[var1]);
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
        raceTrackNames[0] = GameEngine.um_b_225(trackNameTextIds[raceTrackIndex[var1]][var0]);
        GameEngine.um_b_225(174);
        u_str_g = GameEngine.um_b_225(263 + GameEngine.randomRange(0, 7));
    }

    private static void stateCupSelect(int var0) {
        if (var0 == 0) {
            um_m_356(1);

            for (int var1 = 0; var1 < u_ai_O.length; var1++) {
                u_ai_O[var1] = 0;
                u_ai_N[var1] = 0;
            }

            u_z_B = false;
            um_n_361(0);
            u_as_c[0] = u_as_a[16];
            setScreenTitle(199);
            um_c_266(1, 2);
            setItemDescriptionTable(u_aai_f);
            um_u_382();
            u_z_U = true;
            u_i_bJ = u_as_a[16];
            u_z_C = true;
            u_i_bI = 100;
        }

        if (var0 == 3) {
            u_as_a[16] = u_as_c[0];
        }

        if (var0 == 1) {
            int var2 = 1;
            switch (u_i_bl) {
                case 0:
                    var2 = u_ai_M.length;
                default:
                    boolean var3 = um_d_287(u_as_c[0], u_as_a[18]);
                    um_e_301(0, u_as_c[0]);
                    um_g_316(milliToFixed(GameEngine.frameDeltaMs));
                    um_c_266(var3 ? 1 : -1, 2);
                    int var4 = var3 ? 7 : 5;
                    int var5 = var3 ? 7 : 5;
                    if (u_z_C) {
                        if ((u_i_bI -= 30) <= 0) {
                            u_i_bI = 0;
                            u_z_C = false;
                        }
                    } else if (u_z_D) {
                        if ((u_i_bI += 30) >= 100) {
                            if (u_z_y) {
                                u_z_A = true;
                                u_z_D = false;
                                u_i_bG = 0;
                                um_b_244(u_aai_g[u_as_c[0]][u_i_bG], u_z_A);
                                if (selectedEventCategory == 0) {
                                    um_a_79(2, 40);
                                } else {
                                    um_a_79(2, 41);
                                }

                                um_g_315(4);
                            } else {
                                u_z_D = false;
                                u_z_C = true;
                                u_i_bJ = u_as_c[0];
                            }
                        }
                    } else if (handleMenuInputWithFlag(var2, var4, var5, false)) {
                        u_z_y = true;
                        u_z_D = true;
                    } else if (u_i_bJ != u_as_c[0]) {
                        u_z_D = true;
                    }
            }
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var8 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 0, screenCenterX2, var8, 0, 0, 0);
            screenCenterX2 = u_i_bJ;
            int var10 = ((var8 = cupMedalFlags[screenCenterX2] >> u_as_a[18] * 3) & 1) + ((var8 & 2) >> 1) + ((var8 & 4) >> 2);
            var0 = (DeviceConfig.screenWidth >> 1) - (var10 * 14 + (var10 - 1) * 5 >> 1);

            for (int var11 = 0; var11 < var10; var11++) {
                if ((var8 & 4) != 0) {
                    sprite = menuSprites[13];
                    int var12 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite.um_a_168(graphics2, 2, var12, 160, 0, 0, 0);
                    var8 &= -5;
                } else if ((var8 & 2) != 0) {
                    sprite = menuSprites[13];
                    int var14 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_168(graphics3, 1, var14, 160, 0, 0, 0);
                    var8 &= -3;
                } else if ((var8 & 1) != 0) {
                    sprite = menuSprites[13];
                    int var16 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.um_a_168(graphics4, 0, var16, 160, 0, 0, 0);
                    var8 &= -2;
                }
            }

            if (var10 == 0) {
                menuSprites[9].um_d_283(1);
            }

            sprite = menuSprites[9];
            int var18 = screenCenterX2 + 6;
            int var19 = DeviceConfig.screenWidth >> 1;
            var8 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, var8, var19, 150, 0, 0, 0);
            if (var10 == 0) {
                menuSprites[9].um_d_283(0);
            }

            int var20 = menuSprites[6].um_a_68(1);
            var0 = u_i_C / 2 % var20;
            sprite = menuSprites[6];
            var10 = var0;
            Graphics graphics5 = GameEngine.graphics;
            sprite.um_a_169(graphics5, 1, var10, 225, 120, 0, 0, 0);
            sprite = menuSprites[6];
            var8 = var0;
            graphics = GameEngine.graphics;
            sprite.um_a_169(graphics, 0, var8, 15, 120, 0, 0, 0);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 47, DeviceConfig.screenWidth, 30);
            sprite = u_aoh_c[0];
            Graphics graphics6 = GameEngine.graphics;
            String text = GameEngine.um_b_225(u_ai_M[u_i_bJ]);
            var10 = screenCenterX + -4;
            String text2 = text;
            graphics = graphics6;
            sprite.um_a_171(graphics, text2, var10, 54, 17, true);
            var0 = DeviceConfig.screenWidth;
            GameEngine.um_b_253(GameEngine.graphics, 0, 190, var0, 95);
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][0];
            var10 = UIfc_j.CUP_TRACK1_X - u_i_bI;
            var8 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, var8, var10, 190, 0, 0, 0);
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][1];
            var10 = UIfc_j.CUP_TRACK2_X + u_i_bI;
            var8 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, var8, var10, 190, 0, 0, 0);
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][2];
            var10 = 226 + u_i_bI;
            var8 = UIfc_j.CUP_TRACK3_X;
            screenCenterX2 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, screenCenterX2, var8, var10, 0, 0, 0);
            int screenHeight2 = DeviceConfig.screenHeight;
            var0 = DeviceConfig.screenWidth;
            GameEngine.um_b_253(GameEngine.graphics, 0, 0, var0, screenHeight2);
            if (!um_d_287(u_as_c[0], u_as_c[18])) {
                sprite = menuSprites[56];
                screenCenterX2 = screenCenterX;
                graphics = GameEngine.graphics;
                sprite.um_a_168(graphics, 0, screenCenterX2, 125, 0, 0, 0);
                drawTableItemDescription(0, u_as_c[0]);
            }

            short var26 = u_as_a[18];
            var0 = u_i_bJ;
            if ((newCupFlags & 1 << var0 + var26 * u_ai_M.length) != 0 && um_a_66()) {
                Image image = u_aimage_b[3];
                GameEngine.um_a_173(GameEngine.graphics, image, 168, 93, 20);
            }
        }
    }

    private static void stateOptions(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 1;
            if (um_k_346(3)) {
                var1 = 2;
            }

            um_m_356(var1);
            um_n_361(u_as_a[30]);
            setScreenTitle(33);
            um_c_266(1, 2);
            u_z_U = true;
        }

        if (var0 == 3) {
            saveGameData();
        }

        if (var0 == 1 && um_a_105(1, 7, 7, false, u_i_bl == 0, false)) {
            switch (u_i_bl) {
                case 0:
                    boolean var2;
                    if (!(u_z_r = var2 = !u_z_r)) {
                        showOnDisplay();
                    } else {
                        boolean var3 = false;
                        byte var4 = 5;
                        var2 = false;
                        um_a_109(0, var4, var3, 0);
                    }
                    break;
                case 1:
                    um_a_109(0, 19, false, 0);
                    um_g_315(10);
            }
        }

        if (var0 == 2 && u_z_U) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var7 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 0, screenCenterX2, var7, 0, 0, 0);
            int[] ints = new int[4];
            menuSprites[2].um_a_112(0, 0, ints, 0);
            var0 = DeviceConfig.screenWidth >> 1;
            GameEngine.um_d_283(-1726934767);
            GameEngine.fillRectTranslucent(GameEngine.graphics, var0 + ints[0], 140 + ints[1], ints[2], ints[3]);
            sprite = menuSprites[2];
            Graphics graphics2 = GameEngine.graphics;
            sprite.um_a_168(graphics2, 0, var0, 140, 0, 0, 0);
            screenCenterX2 = u_ai_Q.length;
            var7 = ints[3] / screenCenterX2;
            int var11 = ints[2];
            int var12 = var0;
            var0 += ints[0];
            int var13 = 140 + ints[1];
            int var14 = 0;

            while (var14 < screenCenterX2) {
                u_aoh_c[0].um_d_283(1);
                if (var14 == u_i_bl) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var13 + var14 * var7 + (var7 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var11 / 2, var13 + var14 * var7 + (var7 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 4);
                    u_aoh_c[0].um_d_283(2);
                }

                sprite = u_aoh_c[0];
                Graphics graphics3 = GameEngine.graphics;
                String text = GameEngine.um_b_225(u_ai_Q[var14]);
                int var17 = var12 - 103;
                int var18 = var13 + var14 * var7 + (var7 >> 1);
                int var19 = var17;
                String text2 = text;
                Graphics g = graphics3;
                sprite.um_a_171(g, text2, var19, var18, 6, true);
                if (var14 == 1 && !um_k_346(3)) {
                    GameEngine.um_d_283(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var0, var13 + var14 * var7, var11, var7);
                }

                switch (var14) {
                    case 0:
                        sprite = u_aoh_c[0];
                        graphics3 = GameEngine.graphics;
                        text = GameEngine.um_b_225(u_z_r ? 19 : 20);
                        var17 = var12 + 95;
                        var18 = var13 + var14 * var7 + (var7 >> 1);
                        var19 = var17;
                        text2 = text;
                        g = graphics3;
                        sprite.um_a_171(g, text2, var19, var18, 10, true);
                    default:
                        var14++;
                }
            }
        }
    }

    private static void stateAbout(int var0) {
        if (var0 == 0) {
            um_m_356(1);
            um_n_361(0);
            setScreenTitle(82);
            um_c_266(-1, 2);
            u_z_U = true;
            u_i_bN = 40 + AboutLayout.TEXT_AREA_HEIGHT;
            u_i_bO = 215;
            if ((u_str_h = GloftSORA.instance.getAppProperty("MIDlet-Version")) == null || u_str_h.length() == 0) {
                u_str_h = "0.0.0";
            }
        }

        if (var0 == 1 && !handleMenuInput(1, 5, 5)) {
            u_i_bN -= 2;
            if (GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14)) {
                u_i_bN -= 2;
            }
        }

        int var1;
        if (var0 == 2 && ((var1 = ((u_z_U | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 0, 0, 0, 0, 0, 0);
            drawTitleBar();
            GameEngine.um_d_283(-1442840576);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, screenWidth, 0 + screenBottom - 64);
            sprite = menuSprites[7];
            int var4 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 0, screenCenterX2, var4, 0, 0, 0);
            var1 = u_i_bN;
            int var6 = u_i_bO;
            screenCenterX2 = 0;
            um_e_303(0, 40, DeviceConfig.screenWidth, AboutLayout.TEXT_AREA_HEIGHT);

            while (var1 <= 40 + AboutLayout.TEXT_AREA_HEIGHT && var6 <= 261) {
                String text;
                int var8;
                if (var6 == 216) {
                    var8 = 0;
                    numberBuffer.delete(0, numberBuffer.length());
                    numberBuffer.append(GameEngine.um_b_225(var6));
                    numberBuffer.append(' ');
                    numberBuffer.append(u_str_h);
                    text = numberBuffer.toString();
                    sprite = u_aoh_c[1];
                    String text2 = text;
                    sprite.um_a_163(text2, null);
                } else {
                    var8 = 3;
                    String text3;
                    int var11;
                    if ((var11 = (text3 = GameEngine.um_b_225(var6)).indexOf(94)) != -1) {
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

                    sprite = u_aoh_c[1];
                    String text4 = text;
                    sprite.um_a_163(text4, null);
                }

                u_aoh_c[1].um_d_283(var8);
                short[] shorts = u_aoh_c[1].um_a_153(text, 218);
                sprite = u_aoh_c[1];
                int var16 = DeviceConfig.screenWidth >> 1;
                int var17 = var1;
                int var18 = var16;
                short[] shorts2 = shorts;
                String text5 = text;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_172(graphics2, text5, shorts2, var18, var17, 0, -1, 17, -1);
                sprite = u_aoh_c[1];
                String text6 = text;
                sprite.um_a_163(text6, null);
                if (AnimatedSprite.textWidth > 218) {
                    u_aoh_c[1].um_a_150(text, 218);
                }

                var8 = shorts[0];
                if (var6 == 216) {
                    var8 += 2;
                }

                var1 += var8 * (u_aoh_c[1].um_c_257() + u_aoh_c[1].um_b_221());
                if (var6 == u_i_bO) {
                    screenCenterX2 = var8 * (u_aoh_c[1].um_c_257() + u_aoh_c[1].um_b_221());
                }

                var6++;
            }

            um_e_303(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            if (u_i_bN + screenCenterX2 < 40) {
                u_i_bN += screenCenterX2;
                if (++u_i_bO > 261) {
                    u_i_bN = 40 + AboutLayout.TEXT_AREA_HEIGHT;
                    u_i_bO = 215;
                }
            }
        }
    }

    private static void um_x_393(int var0) {
        if (var0 == 0) {
            int var1 = 0;
            um_g_318(0, -1);
            if (!u_z_A && selectedEventCategory != 6) {
                um_a_128(1, u_ai_R);
                um_m_356(6);
            } else {
                um_a_128(1, u_ai_T);
                um_m_356(5);
            }

            um_n_361(u_i_bP);
            u_i_bQ = getStackedState(stateStackDepth - 1);
            um_c_266(1, 2);
            u_z_U = true;
            if (DeviceConfig.stopSoundsOnPause || !GameEngine.hasJustResumed) {
                u_z_s = isSoundPlaying(0);
                var1 = um_a_64();
                if (u_z_s && var1 >= 8) {
                    u_z_s = false;
                }

                showOnDisplay();
            }
        }

        if (var0 == 3) {
            if (k_i_d == 42 && !isRaceFinished) {
                u_z_e = false;
            }

            u_z_U = true;
            u_i_bP = u_i_bl;
        }

        if (var0 == 1) {
            if (isSoundPlaying(0) && km_g_603(u_i_c)) {
                um_q_372(0);
            }

            if (um_c_259()) {
                u_z_U = true;
                return;
            }

            um_X_59();
            if (handleMenuInput(1, 7, 7)) {
                if (u_i_bl == 0) {
                    um_l_349();
                } else if (u_ai_S[u_i_bl] != -1) {
                    if (!u_z_A && selectedEventCategory != 6) {
                        um_g_315(u_ai_S[u_i_bl]);
                    } else {
                        um_g_315(u_ai_U[u_i_bl]);
                    }
                }

                u_i_bP = u_i_bl;
            }
        }

        boolean var2;
        if (var0 == 2 && (var2 = u_z_U | GameEngine.hasJustResumed)) {
            switch (u_i_bQ) {
                case 41:
                    um_Z_63();
                    break;
                case 42:
                case 43:
                    um_q_370();
            }

            drawPopup(u_i_bl, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            u_z_U = false;
        }
    }

    private static void stateInGameOptions(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 2;
            um_g_318(2, -1);
            um_a_128(2, u_ai_V);
            um_m_356(2);
            um_n_361(0);
            um_c_266(1, 2);
            u_z_U = true;
        }

        if (var0 == 1) {
            boolean var2;
            int var3 = (var2 = u_i_bl == 0) ? 2 : 0;
            if (um_a_105(1, 7, var3, false, var2, false)) {
                u_z_U = true;
                switch (u_i_bl) {
                    case 0:
                        boolean var4;
                        if (!(u_z_r = var4 = !u_z_r)) {
                            showOnDisplay();
                        } else {
                            um_a_109(0, 19, false, 0);
                        }
                        break;
                    case 1:
                        um_a_109(0, 19, false, 0);
                        boolean var5;
                        isVibrationEnabled = var5 = !isVibrationEnabled;
                        saveGameData();
                        if (isVibrationEnabled) {
                            GameEngine.um_c_263(100);
                        }
                }
            }
        }

        int var6;
        if (var0 == 2 && ((var6 = ((u_z_U | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            switch (u_i_bQ) {
                case 41:
                    um_Z_63();
                    break;
                case 42:
                case 43:
                    um_q_370();
            }

            var6 = DeviceConfig.screenWidth >> 1;
            int var7 = DeviceConfig.screenHeight >> 1;
            drawPopupFrame(var6, var7);
            drawPopupHeadline(var6, var7);
            int[] ints = new int[4];
            menuSprites[3].um_a_112(u_i_cv, 0, ints, 0);
            int length = u_ai_ad.length;
            int var10 = ints[3] / length;
            int var11 = ints[2];
            var6 = var6;
            var7 += ints[1];
            menuSprites[3].um_a_112(u_i_cv, 1, ints, 0);

            for (int var12 = 0; var12 < length; var12++) {
                u_aoh_c[0].um_d_283(1);
                if (var12 == u_i_bl) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var7 + var12 * var10 + (var10 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var11 / 2, var7 + var12 * var10 + (var10 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 4);
                    u_aoh_c[0].um_d_283(2);
                }

                AnimatedSprite sprite = u_aoh_c[0];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_225(u_ai_ad[var12]);
                int var16 = var6 - 103;
                int var17 = var7 + var12 * var10 + (var10 >> 1);
                int var18 = var16;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_171(g, text2, var18, var17, 6, true);
                switch (var12) {
                    case 0:
                        sprite = u_aoh_c[0];
                        graphics = GameEngine.graphics;
                        text = GameEngine.um_b_225(u_z_r ? 57 : 58);
                        var16 = var6 + 95;
                        var17 = var7 + var12 * var10 + (var10 >> 1);
                        var18 = var16;
                        text2 = text;
                        g = graphics;
                        sprite.um_a_171(g, text2, var18, var17, 10, true);
                        break;
                    case 1:
                        sprite = u_aoh_c[0];
                        graphics = GameEngine.graphics;
                        text = GameEngine.um_b_225(isVibrationEnabled ? 57 : 58);
                        var16 = var6 + 95;
                        var17 = var7 + var12 * var10 + (var10 >> 1);
                        var18 = var16;
                        text2 = text;
                        g = graphics;
                        sprite.um_a_171(g, text2, var18, var17, 10, true);
                }
            }

            u_z_U = false;
        }
    }

    private static void um_z_399(int var0) {
        int var1 = 0;
        int var2 = raceTrackIndex[var1] + 1;
        boolean var3 = selectedEventCategory != 0 || var2 >= eventsByType[selectedEventCategory].length || !um_j_339(var2);
        if (var0 == 0) {
            var1 = var3 ? 2 : 3;
            int[] ints = var3 ? u_ai_X : u_ai_W;
            um_o_365(var1);
            um_p_369(0);
            if (var3) {
                byte var5 = 15;
                um_g_318(15, -1);
            } else {
                byte var6 = 91;
                um_g_318(91, -1);
            }

            um_a_128(2, ints);
            u_z_U = true;
            u_i_bR = -1;
            um_c_266(1, -1);
        }

        if (var0 == 4) {
            um_p_369(0);
        }

        if (var0 == 5) {
            um_p_369(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed) {
                um_p_369(0);
                k_z_d = false;
            }

            byte var7 = 3;
            byte var8 = 3;
            if (handlePopupInput(3, var7, false)) {
                if (u_i_bo == (var3 ? 1 : 2)) {
                    isRaceLoaded = false;
                    showOnDisplay();
                    um_a_79(4, u_i_bn);
                    pushOrRewindToState(4);
                } else if (u_i_bo == (var3 ? 0 : 1)) {
                    isRaceLoaded = false;
                    showOnDisplay();
                    pushOrRewindToState(40);
                } else if (u_i_bo == 0 && !var3) {
                    u_i_bR = var2;
                    if (selectedEventCategory == 0) {
                        um_a_79(8, 40);
                    } else {
                        um_a_79(8, 41);
                    }

                    um_g_315(4);
                    u_z_U = false;
                    return;
                }
            }
        }

        boolean var9;
        if (var0 == 2 && (var9 = u_z_U | GameEngine.hasJustResumed)) {
            um_a_188(false);
            drawPopup(u_i_bo, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
        }
    }

    private static void um_A_3(int var0) throws Exception {
        if (var0 == 0) {
            newlyUnlockedTracks = null;
            newlyUnlockedDrivers = null;
            short var1 = u_as_a[16];
            int var2 = u_as_a[18];
            short var3 = var1;
            newCupFlags = newCupFlags & ~(1 << var3 + var2 * u_ai_M.length);
            unlockedTrackMessageIndex = 0;
            unlockedDriverMessageIndex = 0;
            u_str_i = GameEngine.um_b_225(u_i_bH < 3 ? 76 : 75);
            if (u_i_bH < 3) {
                u_str_j = GameEngine.um_b_225(205 + u_i_bH);
                var1 = u_as_a[16];
                short var4 = u_as_a[18];
                int var5 = u_i_bH;
                var2 = var4;
                var3 = var1;
                cupMedalFlags[var3] = cupMedalFlags[var3] | 1 << var2 * 3 + var5;
                saveGameData();
                u_i_bS = menuSprites[29].um_a_68(4);
            } else {
                u_str_j = GameEngine.um_b_225(204);
            }

            if (u_z_B) {
                var1 = u_as_a[16];
                var2 = u_as_a[18];
                var3 = var1;
                if (!isCupCompleted(var1, var2)) {
                    if (var2 == 0) {
                        if (!isCupCompleted(var3, 1)) {
                            switch (var3) {
                                case 0:
                                    um_P_44(3);
                                    um_P_44(4);
                                    newlyUnlockedTracks = new int[]{3, 4};
                                    um_m_358(1, 0);
                                    um_l_353(1, 0);
                                    um_m_358(1, 1);
                                    um_l_353(1, 1);
                                    break;
                                case 1:
                                    um_P_44(5);
                                    newlyUnlockedTracks = new int[]{5};
                                    um_m_358(2, 0);
                                    um_l_353(2, 0);
                                    um_m_358(2, 1);
                                    um_l_353(2, 1);
                                    break;
                                case 2:
                                    um_m_358(3, 0);
                                    um_l_353(3, 0);
                                    um_m_358(3, 1);
                                    um_l_353(3, 1);
                                case 3:
                            }
                        }

                        if (um_h_324(0)) {
                            um_O_42(3);
                            newlyUnlockedDrivers = new int[]{3};
                        }
                    } else if (var2 == 1) {
                        if (!isCupCompleted(var3, 0)) {
                            switch (var3) {
                                case 0:
                                    um_P_44(3);
                                    um_P_44(4);
                                    newlyUnlockedTracks = new int[]{3, 4};
                                    um_m_358(1, 0);
                                    um_l_353(1, 0);
                                    um_m_358(1, 1);
                                    um_l_353(1, 1);
                                    break;
                                case 1:
                                    um_P_44(5);
                                    newlyUnlockedTracks = new int[]{5};
                                    um_m_358(2, 0);
                                    um_l_353(2, 0);
                                    um_m_358(2, 1);
                                    um_l_353(2, 1);
                                    break;
                                case 2:
                                    um_m_358(3, 0);
                                    um_l_353(3, 0);
                                    um_m_358(3, 1);
                                    um_l_353(3, 1);
                                case 3:
                            }
                        }

                        if (um_h_324(1)) {
                            byte var6 = 2;

                            for (int var7 = 0; var7 < u_ai_M.length; var7++) {
                                um_m_358(var7, 2);
                            }

                            var6 = 2;

                            for (int var8 = 0; var8 < u_ai_M.length; var8++) {
                                um_l_353(var8, 2);
                            }

                            um_Q_46(2);
                            um_O_42(4);
                            newlyUnlockedDrivers = new int[]{4};
                        }
                    } else if (var2 == 2 && um_h_324(2)) {
                        um_O_42(5);
                        newlyUnlockedDrivers = new int[]{5};
                        u_z_F = true;
                    }

                    int var9 = var2;
                    short var10 = var3;
                    completedCupFlags = completedCupFlags | 1 << var9 * u_ai_M.length + var10;
                    saveGameData();
                }
            }

            u_z_E = true;
            int var11 = u_i_bH < 3 ? 6 : 7;
            boolean var12 = false;
            var2 = var11;
            boolean var13 = false;
            um_a_109(0, var2, var12, 0);
            setScreenTitle(199);
            um_u_382();
            u_z_U = true;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            u_z_U = true;
            um_g_316(frameDeltaFixed);
            boolean var15 = false;
            if (justReleasedKey == 5 || justReleasedKey == 11) {
                label128: {
                    if (u_z_E) {
                        u_z_E = false;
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
                    if (u_z_F) {
                        u_z_F = false;
                        u_z_A = false;
                        pushOrRewindToState(37);
                    } else {
                        u_z_A = false;
                        pushOrRewindToState(u_i_bn);
                    }
                }
            }
        }

        if (var0 == 2) {
            if (u_z_U | GameEngine.hasJustResumed) {
                AnimatedSprite sprite = menuSprites[4];
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_168(graphics, 0, 0, 0, 0, 0, 0);
                sprite = menuSprites[4];
                graphics = GameEngine.graphics;
                sprite.um_a_168(graphics, 1, 0, 0, 0, 0, 0);
                drawTitleBar();
                int var18 = DeviceConfig.screenHeight >> 1;
                if (u_z_E) {
                    if (u_i_bH < 3) {
                        menuSprites[29].um_d_283(u_i_bH);
                        sprite = menuSprites[29];
                        int var19 = u_i_C % u_i_bS;
                        int var20 = DeviceConfig.screenHeight >> 1;
                        int screenCenterX2 = screenCenterX;
                        int var22 = var19;
                        Graphics graphics2 = GameEngine.graphics;
                        sprite.um_a_169(graphics2, 4, var22, screenCenterX2, var20, 0, 0, 0);
                    }

                    u_aoh_c[1].um_d_283(1);
                    short[] shorts = u_aoh_c[1].um_a_153(u_str_j, 218);
                    sprite = u_aoh_c[1];
                    int var25 = DeviceConfig.screenWidth >> 1;
                    int var26 = var18 + 87;
                    int var27 = var25;
                    short[] shorts2 = shorts;
                    String text = u_str_j;
                    graphics = GameEngine.graphics;
                    sprite.um_a_172(graphics, text, shorts2, var27, var26, 0, -1, 17, -1);
                } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length) {
                    sprite = menuSprites[9];
                    int var30 = newlyUnlockedTracks[unlockedTrackMessageIndex];
                    graphics = GameEngine.graphics;
                    sprite.um_a_168(graphics, var30, 72, 150, 0, 0, 0);
                    u_str_j = GameEngine.um_b_225(43)
                        + " "
                        + GameEngine.um_b_225(trackNameTextIds[newlyUnlockedTracks[unlockedTrackMessageIndex]][0])
                        + GameEngine.um_b_225(44);
                    u_aoh_c[1].um_d_283(1);
                    short[] shorts3 = u_aoh_c[1].um_a_153(u_str_j, 218);
                    sprite = u_aoh_c[1];
                    int var32 = DeviceConfig.screenWidth >> 1;
                    int var33 = var18 + 47;
                    int var34 = var32;
                    short[] shorts4 = shorts3;
                    String text2 = u_str_j;
                    graphics = GameEngine.graphics;
                    sprite.um_a_172(graphics, text2, shorts4, var34, var33, 0, -1, 17, -1);
                } else if (newlyUnlockedDrivers != null && unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                    sprite = menuSprites[57];
                    int var37 = newlyUnlockedDrivers[unlockedDriverMessageIndex] + 6;
                    graphics = GameEngine.graphics;
                    sprite.um_a_168(graphics, var37, 100, 150, 0, 0, 0);
                    u_str_j = GameEngine.um_b_225(42) + " " + GameEngine.um_b_225(getDriverNameTextId(newlyUnlockedDrivers[unlockedDriverMessageIndex]));
                    u_aoh_c[1].um_d_283(1);
                    short[] shorts5 = u_aoh_c[1].um_a_153(u_str_j, 218);
                    sprite = u_aoh_c[1];
                    int var39 = DeviceConfig.screenWidth >> 1;
                    int var40 = var18 + 47;
                    int var41 = var39;
                    short[] shorts6 = shorts5;
                    String text3 = u_str_j;
                    graphics = GameEngine.graphics;
                    sprite.um_a_172(graphics, text3, shorts6, var41, var40, 0, -1, 17, -1);
                }

                u_aoh_c[0].um_d_283(3);
                sprite = u_aoh_c[0];
                String text4 = u_str_i;
                sprite.um_a_163(text4, null);
                int var45 = DeviceConfig.screenWidth - AnimatedSprite.textWidth - 4 >> 1;
                sprite = u_aoh_c[0];
                int var46 = var18 - 85;
                String text5 = u_str_i;
                graphics = GameEngine.graphics;
                sprite.um_a_171(graphics, text5, var45, var46, 20, true);
            }

            if (um_a_66()) {
                u_aoh_c[1].um_d_283(0);
                AnimatedSprite sprite2 = u_aoh_c[1];
                Graphics graphics3 = GameEngine.graphics;
                String text6 = GameEngine.um_b_225(22);
                int var51 = DeviceConfig.screenWidth >> 1;
                int var52 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var53 = var51;
                String text7 = text6;
                Graphics g = graphics3;
                sprite2.um_a_171(g, text7, var53, var52, 17, true);
            }
        }
    }

    private static void km_ab_357(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_373();
            }

            um_ab_214();
            um_c_266(3, -1);
            u_z_e = true;
            um_u_382();
        }

        if (var0 == 3) {
            showOnDisplay();
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int var2;
            um_g_316(var2 = milliToFixed(GameEngine.frameDeltaMs));
            var2 = var2;
            boolean var3 = false;
            if (u_i_bU == 1) {
                if ((u_i_bV += var2) >= u_i_bT) {
                    u_i_bU = 0;
                    if ((u_i_bW += 2) >= racers.length) {
                        var3 = true;
                    }
                }
            } else if (u_i_bU == 0) {
                int var4 = racers[u_i_bW].segmentIndex;
                int var5;
                if ((var5 = racers[u_i_bW].segmentProgress - cameraDistanceBehind) < 0) {
                    var5 += 1024;
                    if (--var4 < 0) {
                        var4 += segmentCount;
                    }
                }

                maybeCameraPreset = u_i_eV;
                previousCameraYaw = cameraYaw;
                um_c_271(-RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(50), var2), 0, false);
                cameraPitch = um_b_232(cameraPitch, segmentSlope[cameraSegment], var2 * 6);
                if (cameraSegment < var4 || cameraSegment == var4 && cameraProgress <= var5) {
                    cameraProgress = var5;
                    cameraSegment = var4;
                    u_i_bV = 0;
                    u_i_bU = 1;
                }
            }

            if (var3 || justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11) {
                um_g_315(41);
            }
        }

        if (var0 == 2) {
            um_a_188(false);
            if (um_a_66()) {
                u_aoh_c[1].um_d_283(0);
                AnimatedSprite sprite = u_aoh_c[1];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_225(50);
                int var9 = DeviceConfig.screenWidth >> 1;
                int var10 = DeviceConfig.screenHeight - ScreenLayout.u_i_aJ;
                int var11 = var9;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_171(g, text2, var11, var10, 17, true);
            }

            if (u_i_bU == 1) {
                int[] ints = new int[4];

                for (int var15 = 1; var15 >= 0; var15--) {
                    var0 = racers[u_i_bW - var15].screenX;
                    int var16 = racers[u_i_bW - var15].screenY - GameEngine.fixedToInt(racers[u_i_bW - var15].spriteScale * 50);
                    int var17 = 0;
                    AnimatedSprite sprite2 = u_aoh_c[1];
                    String text3 = racers[u_i_bW - var15].driverName;
                    sprite2.um_a_163(text3, null);
                    int textWidth = AnimatedSprite.textWidth;
                    menuSprites[58].um_a_112(10, 2, ints, 0);
                    if (ints[2] < textWidth) {
                        var17 = textWidth - ints[2];
                    }

                    menuSprites[58].um_a_112(10, 0, ints, 0);
                    textWidth = 0;
                    if (var0 + ints[0] + var17 + ints[2] > DeviceConfig.screenWidth) {
                        textWidth = var0 + ints[0] + var17 + ints[2] - DeviceConfig.screenWidth;
                    }

                    GameEngine.um_d_283(-1150917018);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var0 - textWidth + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    menuSprites[58].um_a_112(10, 1, ints, 0);
                    GameEngine.graphics.setColor(0);
                    GameEngine.graphics.fillRect(var0 - textWidth + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    sprite2 = menuSprites[58];
                    int var21 = var16;
                    int var22 = var0;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_168(graphics2, 10, var22, var21, 0, 0, 0);
                    menuSprites[58].um_a_112(10, 2, ints, 0);
                    u_aoh_c[1].um_d_283(0);
                    sprite2 = u_aoh_c[1];
                    int var24 = var0 - textWidth + ints[0] + (var17 + ints[2] >> 1);
                    int var25 = var16 + ints[1];
                    textWidth = var24;
                    String text4 = racers[u_i_bW - var15].driverName;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite2.um_a_171(graphics3, text4, textWidth, var25, 17, true);
                }
            }
        }
    }

    private static void um_C_9(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_373();
            }

            if (!isRaceFinished) {
                boolean var1 = true;
                int var2 = u_i_ax;
                boolean var3 = false;
                um_a_109(0, var2, var1, 0);
            }

            um_S_50(0);
            um_c_266(3, -1);
            u_z_e = true;
            um_u_382();
        }

        if (var0 == 3) {
            u_z_s = false;
        }

        if (var0 == 1) {
            int var4;
            boolean var5;
            var4 = GameEngine.getJustReleasedKey();
            int var6;
            um_g_316(var6 = milliToFixed(GameEngine.frameDeltaMs));
            var6 = var6;
            label54:
            if (introCameraPaths != null) {
                int var7 = introCameraPaths[introPathIndex].length / 4 - 1;
                if (introKeyframe < var7) {
                    var7 = um_I_26(introKeyframe + 1) - um_I_26(introKeyframe) << 10;
                    int var8 = um_K_32(introKeyframe + 1) - um_K_32(introKeyframe);
                    int var9 = um_J_29(introKeyframe + 1) - um_J_29(introKeyframe);
                    int var10 = um_L_35(introKeyframe + 1) - um_L_35(introKeyframe);
                    int var11 = cameraProgress + (cameraSegment - um_I_26(introKeyframe) << 10);
                    var10 = um_L_35(introKeyframe) + var10 * var11 / var7;
                    maybeCameraPreset = u_i_eV;
                    previousCameraYaw = cameraYaw;
                    um_c_271(RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(var10), var6), 0, false);
                    cameraPitch = um_b_232(cameraPitch, segmentSlope[cameraSegment], var6 * 6);
                    var11 = cameraProgress + (cameraSegment - um_I_26(introKeyframe) << 10);
                    cameraYawExtra = um_K_32(introKeyframe) + var8 * var11 / var7;
                    appliedCameraHeight = cameraHeight = um_J_29(introKeyframe) + var9 * var11 / var7;
                    if (cameraSegment >= um_I_26(introKeyframe + 1)) {
                        introKeyframe++;
                    }
                } else {
                    if (++introPathIndex >= introCameraPaths.length) {
                        var5 = true;
                        break label54;
                    }

                    um_S_50(introPathIndex);
                }

                var5 = false;
            } else {
                var5 = true;
            }

            if (var5 || var4 == 18 || var4 == 5 || var4 == 11) {
                byte var12 = 0;
                if (raceEventType[var12] == 0) {
                    um_g_315(39);
                } else {
                    um_g_315(41);
                }
            }
        }

        if (var0 == 2) {
            um_a_188(false);
            if (um_a_66()) {
                u_aoh_c[1].um_d_283(0);
                AnimatedSprite sprite = u_aoh_c[1];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_225(50);
                int var16 = DeviceConfig.screenWidth >> 1;
                int var17 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var18 = var16;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_171(g, text2, var18, var17, 17, true);
            }
        }
    }

    private static void um_D_12(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_373();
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

            um_aa_213();
            isFireHeldAtStart = -1;
            um_c_266(4, -1);
            u_j_b = u_j_a = System.currentTimeMillis();
            u_i_br = 0;
            u_z_e = false;
            startBoostCharge = 0;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int raceStartPhase2 = raceStartPhase;
            um_T_52(frameDeltaFixed);
            if (u_z_R) {
                startBoostCharge = startBoostCharge + milliToFixed(GameEngine.frameDeltaMs);
                playerRacer.boostTimer = startBoostCharge << 1;
                if (startBoostCharge > START_BOOST_MAX_CHARGE) {
                    startBoostCharge = START_BOOST_MAX_CHARGE;
                    u_z_R = false;
                }
            }

            switch (raceStartPhase) {
                case 0:
                    u_z_R = false;
                    um_U_54(1);
                    if (!um_l_352(2)) {
                        um_W_58(1);
                    }
                    break;
                case 1:
                    if (um_l_352(2)) {
                        byte var4 = 0;
                        if (raceEventType[var4] == 11) {
                            um_U_54(2);
                        } else {
                            um_U_54(3);
                        }
                    }
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                    if ((countdownTimerMs = countdownTimerMs - GameEngine.frameDeltaMs) > 0) {
                        break;
                    }

                    countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.frameDeltaMs;
                    countdownTimerMs = 0;
                    if (!isSoundPlaying(0) || countdownSoundTimerMs < 0) {
                        um_U_54(raceStartPhase + 1);
                    }
                    break;
                case 6:
                    if ((countdownTimerMs = countdownTimerMs - GameEngine.frameDeltaMs) <= 0) {
                        countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.frameDeltaMs;
                        countdownTimerMs = 0;
                        if (!isSoundPlaying(0) || countdownSoundTimerMs < 0) {
                            um_U_54(raceStartPhase + 1);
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
                    um_g_315(42);
            }

            if (raceStartPhase != raceStartPhase2 && raceStartPhase >= 2 && raceStartPhase <= 6) {
                if (raceStartPhase < 6) {
                    um_a_109(0, 9, false, 15);
                } else {
                    um_a_109(0, 8, false, 15);
                }
            }

            if (justReleasedKey == 5 || justReleasedKey == 11) {
                isFireHeldAtStart = 0;
            }

            if (justReleasedKey == 18 || GameEngine.hasJustResumed && !u_z_e) {
                u_z_e = true;
                u_i_bP = 0;
                um_g_315(33);
            }

            km_H_29();
        }

        if (var0 == 2) {
            um_Z_63();
            if (selectedEventCategory == 6) {
                drawTutorialOverlay();
            }
        }
    }

    private static void um_E_15(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_373();
            }

            um_c_266(isRaceFinished ? -1 : 4, -1);
            u_z_e = false;
            if ((previousGameState == 41 || u_z_s || k_i_g > -1 && k_i_g < 8) && !isRaceFinished) {
                if (playerRacer.powerState != 32) {
                    boolean var1 = true;
                    int var2 = u_i_ax;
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
            label560: {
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
                        if (u_z_A && var9 == 16) {
                            u_z_B = (u_i_bH = u_i_bG) == 0;
                            um_a_79(4, 38);
                            pushOrRewindToState(4);
                            var8 = true;
                            break label560;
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
                                    u_z_W = playerRacer.racePosition < 3;
                                    break;
                                case 2:
                                case 11:
                                    u_z_W = playerRacer.racePosition == 0;
                                case 4:
                                case 5:
                                case 6:
                            }

                            isRaceFinished = true;
                            um_O_41();
                            isInstantFinishArmed = false;
                            var8 = true;
                            break label560;
                        }
                    }
                }

                var8 = false;
            }

            if (var8) {
                return;
            }

            if (isRaceFinished) {
                um_c_266(-1, -1);
            }

            frameDeltaFixed = milliToFixed(GameEngine.frameDeltaMs);
            if (!isRaceFinished) {
                int var11 = 0;
                label487:
                switch (raceEventType[var11]) {
                    case 0:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            u_z_W = playerRacer.racePosition < 3;
                        }
                        break;
                    case 1:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer2 = playerRacer;
                        int var13 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
                        if (hasNoRecordYet) {
                            u_i_bX = timeAttackTime;
                        }

                        if (var13 >= timeAttackZoneEnd) {
                            isRaceFinished = true;
                            if (u_z_W = timeAttackTime <= timeAttackMedalTimes[2]) {
                                for (int var14 = 0; var14 < timeAttackMedalTimes.length; var14++) {
                                    if (timeAttackTime <= timeAttackMedalTimes[var14]) {
                                        playerRacer2.racePosition = var14;
                                        insertTimeAttackRecord(var14, timeAttackTime);
                                        um_o_363();
                                        break;
                                    }
                                }
                            }

                            if (hasNoRecordYet) {
                                u_z_W = true;
                                playerRacer2.racePosition = 0;
                                insertTimeAttackRecord(0, timeAttackTime);
                                um_o_363();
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
                            u_z_W = playerRacer.ringCount >= ints[raceVariantIndex[var15]][1];
                        }
                        break;
                    case 3:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer3 = playerRacer;
                        int var18;
                        if ((var18 = playerRacer.segmentIndex + playerRacer3.lap * segmentCount) >= driftZoneEnd) {
                            isRaceFinished = true;
                            u_z_W = false;
                            playerRacer3.racePosition = 3;

                            for (int var19 = 0; var19 < driftMedalScores.length; var19++) {
                                if (driftScore >= driftMedalScores[var19]) {
                                    playerRacer3.racePosition = var19;
                                    u_z_W = true;
                                    break label487;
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
                            u_i_bX = stopAndGoTime;
                        }

                        if (playerRacer4.lap > lapCount) {
                            isRaceFinished = true;
                            u_z_W = false;
                            playerRacer4.racePosition = 3;
                            if (stopAndGoTime <= stopAndGoBestScore || hasNoRecordYet) {
                                u_z_W = true;
                                playerRacer4.racePosition = 0;
                                u_ai_t[u_as_a[12]] = stopAndGoTime;
                                um_n_359();
                            }
                        } else {
                            stopAndGoPhaseTimer -= var11;
                            switch (stopAndGoLightFrame) {
                                case 0:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_k_347(1, stopAndGoPhaseTime1);
                                    }
                                    break;
                                case 1:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_k_347(2, stopAndGoPhaseTime2);
                                    }
                                    break;
                                case 2:
                                    if (playerRacer4.u_i_j != 0 && !isStopAndGoPenaltyActive) {
                                        isStopAndGoPenaltyActive = true;
                                        stopAndGoTime = stopAndGoTime + STOP_AND_GO_PENALTY_TIME;
                                        stopAndGoViolationCount++;
                                        playerRacer4.applyHit(16384, playerRacer4.u_i_j, null);
                                        um_k_347(2, STOP_AND_GO_PENALTY_COOLDOWN);
                                    }

                                    if (stopAndGoPhaseTimer <= 0) {
                                        if (!isStopAndGoPenaltyActive) {
                                            playerRacer.u_i_L = 2;
                                            playerRacer.itemUsesLeft = 1;
                                        }

                                        isStopAndGoPenaltyActive = false;
                                        um_k_347(0, stopAndGoPhaseTime2);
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
                                if (lastButNotLeastScore > u_ai_u[u_as_a[12]]) {
                                    u_ai_u[u_as_a[12]] = lastButNotLeastScore;
                                    um_n_359();
                                }

                                u_z_W = true;
                            } else {
                                u_z_W = false;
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
                                }
                            }
                        }
                        break;
                    case 7:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer5 = playerRacer;
                        int var23 = playerRacer.segmentIndex + playerRacer5.lap * segmentCount;
                        if ((playerRacer5.u_i_y == 0 || playerRacer5.u_i_y == 3) && !playerRacer5.u_z_b) {
                            if (u_i_cD > u_ai_af[2]) {
                                u_i_cD = u_ai_af[2];
                                isRaceFinished = true;
                                u_z_W = false;
                                playerRacer5.racePosition = 3;
                            } else if (var23 >= u_i_cC) {
                                isRaceFinished = true;
                                u_z_W = true;

                                for (int var24 = 0; var24 < u_ai_af.length; var24++) {
                                    if (u_i_cD <= u_ai_af[var24]) {
                                        playerRacer5.racePosition = var24;
                                        break label487;
                                    }
                                }
                            } else {
                                u_i_cD += var11;
                            }
                        } else {
                            isRaceFinished = true;
                            u_z_W = false;
                            playerRacer5.racePosition = 3;
                        }
                        break;
                    case 8:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer6 = playerRacer;
                        int var26 = playerRacer.segmentIndex + playerRacer6.lap * segmentCount;
                        if (u_i_cA > u_ai_ae[2] || playerRacer6.u_i_y == 2) {
                            u_i_cA = u_ai_ae[2];
                            isRaceFinished = true;
                            u_z_W = false;
                            playerRacer6.racePosition = 3;
                        } else if (var26 >= u_i_cz + 2) {
                            isRaceFinished = true;
                            u_z_W = false;
                            playerRacer6.racePosition = 3;
                        } else if (var26 >= u_i_cz && var26 < u_i_cz + 2 && playerRacer6.u_i_j == 0) {
                            isRaceFinished = true;
                            u_z_W = true;

                            for (int var27 = 0; var27 < u_ai_ae.length; var27++) {
                                if (u_i_cA <= u_ai_ae[var27]) {
                                    playerRacer6.racePosition = var27;
                                    break label487;
                                }
                            }
                        } else {
                            u_i_cA += var11;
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
                                u_z_W = false;
                                playerRacer7.racePosition = 3;
                            } else if (var29 >= eventZoneEndEvent9) {
                                isRaceFinished = true;
                                u_z_W = true;

                                for (int var30 = 0; var30 < medalTimesEvent9.length; var30++) {
                                    if (maybeEventTimerEvent9 <= medalTimesEvent9[var30]) {
                                        playerRacer7.racePosition = var30;
                                        break label487;
                                    }
                                }
                            } else {
                                maybeEventTimerEvent9 += var11;
                            }
                        } else {
                            isRaceFinished = true;
                            u_z_W = false;
                            playerRacer7.racePosition = 3;
                        }
                        break;
                    case 10:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer8 = playerRacer;
                        if (eventTimerEvent10 > medalTimesEvent10[2]) {
                            u_i_cA = medalTimesEvent10[2];
                            isRaceFinished = true;
                            u_z_W = false;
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
                            u_z_W = playerRacer.racePosition == 0;
                        }
                }

                if (isRaceFinished) {
                    um_O_41();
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

                u_ai_aT[lap - 1] = u_ai_aT[lap - 1] + frameDeltaFixed;
            }

            if (!isRaceFinished && playerRacer.previousLap != playerRacer.lap && playerRacer.lap > 1) {
                int var40;
                if ((var40 = playerRacer.lap - 2) >= lapCount) {
                    var40 = lapCount - 1;
                }

                int var41 = u_ai_aT[var40];
                u_i_eW = RaceHudLayout.u_i_f;
                if (u_i_eY > var41) {
                    u_i_eY = var41;
                }
            }

            um_N_40(frameDeltaFixed);
            um_X_60(frameDeltaFixed);
            randomizeSpeedLines();
            if (isRaceFinished) {
                label373: {
                    playerRacer.u_i_l = 0;
                    u_z_K = false;
                    u_z_J = false;
                    byte var42 = 0;
                    switch (raceEventType[var42]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            u_i_cx = u_i_cx + frameDeltaFixed;
                        case 2:
                        case 3:
                            u_z_J = true;
                            u_os_a.um_a_73(50);
                            if (!u_os_a.isAnimationFinished()) {
                                break label373;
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
                                u_z_J = true;
                                if (u_z_W) {
                                    u_os_a.um_a_73(50);
                                    if (!u_os_a.isAnimationFinished()) {
                                        break label373;
                                    }
                                }
                                break;
                            }
                        default:
                            break label373;
                    }

                    u_z_K = true;
                }

                int justReleasedKey = GameEngine.getJustReleasedKey();
                um_g_316(milliToFixed(GameEngine.frameDeltaMs));
                if ((justReleasedKey == 5 || justReleasedKey == 11 || u_i_cx > u_i_cw && selectedEventCategory == 0) && u_z_K) {
                    u_i_dx = 0;
                    byte var44 = 0;
                    switch (raceEventType[var44]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            um_g_315(43);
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

            if ((var7 == 18 || GameEngine.hasJustResumed && !u_z_e) && !isRaceFinished) {
                u_z_e = true;
                u_i_bP = 0;
                um_g_315(33);
            }
        }

        if (var0 == 2) {
            um_q_370();
        }
    }

    private static void drawScoreResult() {
        if (playerRacer.racePosition != 0) {
            GameEngine.um_d_283(Integer.MIN_VALUE);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            AnimatedSprite sprite = menuSprites[14];
            int var1 = RaceHudLayout.LOSE_PICTURE_Y;
            int var2 = RaceHudLayout.LOSE_PICTURE_X;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 13, var2, var1, 0, 0, 0);
        } else {
            int[] ints = new int[4];
            menuSprites[3].um_a_112(3, 0, ints, 0);
            int var5 = ints[3] / 2;
            int var6 = ints[2];
            int var7 = DeviceConfig.screenHeight - ints[3] - 45 >> 1;

            for (int var8 = 0; var8 < 2; var8++) {
                if (var8 % 2 == 0) {
                    GameEngine.um_d_283(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], var7 + ints[1] + var5 * 0, var6, var5);
                } else {
                    GameEngine.um_d_283(-2130706433);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], var7 + ints[1] + var5 * 1, var6, var5);
                }
            }

            AnimatedSprite sprite2 = menuSprites[3];
            Graphics graphics2 = GameEngine.graphics;
            sprite2.um_a_168(graphics2, 3, 8, var7, 0, 0, 0);
            u_aoh_c[0].um_d_283(1);
            sprite2 = u_aoh_c[0];
            Graphics graphics3 = GameEngine.graphics;
            String text = GameEngine.um_b_225(54);
            int var13 = DeviceConfig.screenWidth >> 1;
            int var14 = var7 + 4;
            int var15 = var13;
            String text2 = text;
            Graphics g = graphics3;
            sprite2.um_a_171(g, text2, var15, var14, 17, true);

            for (int var18 = 0; var18 < 1; var18++) {
                int var19 = var7 + 35;
                var6 = playerRacer.characterType;
                sprite2 = menuSprites[57];
                int var20 = var19 + -8;
                Graphics graphics4 = GameEngine.graphics;
                sprite2.um_a_168(graphics4, var6, 12, var20, 0, 0, 0);
                char var22 = GameEngine.um_b_225(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var22, false);
                u_aoh_c[0].um_d_283(3);
                sprite2 = u_aoh_c[0];
                graphics3 = GameEngine.graphics;
                text = numberBuffer.toString();
                var14 = var19 + 4;
                String text3 = text;
                Graphics g2 = graphics3;
                sprite2.um_a_171(g2, text3, 88, var14, 20, true);
            }

            int var25 = var7 + 35 + 37;
            sprite2 = u_aoh_c[1];
            graphics3 = GameEngine.graphics;
            text = GameEngine.um_b_225(49);
            var15 = var25 + -8 + 2;
            String text4 = text;
            Graphics g3 = graphics3;
            sprite2.um_a_171(g3, text4, 12, var15, 20, true);
            int var28 = GameEngine.um_b_225(81).toCharArray()[0];
            formatThousands(lastButNotLeastBestScore, (char)var28, false);
            sprite2 = u_aoh_c[0];
            graphics3 = GameEngine.graphics;
            text = numberBuffer.toString();
            var28 = var25 + 4 + 4;
            String text5 = text;
            Graphics g4 = graphics3;
            sprite2.um_a_171(g4, text5, 88, var28, 20, true);
        }

        if (um_a_66()) {
            u_aoh_c[1].um_d_283(0);
            AnimatedSprite sprite3 = u_aoh_c[1];
            Graphics graphics5 = GameEngine.graphics;
            String text6 = GameEngine.um_b_225(50);
            int var34 = DeviceConfig.screenWidth >> 1;
            int var35 = DeviceConfig.screenHeight - 14;
            int var36 = var34;
            String text7 = text6;
            Graphics g5 = graphics5;
            sprite3.um_a_171(g5, text7, var36, var35, 3, true);
        }
    }

    private static void drawTimeResult(int var0) {
        int[] ints = new int[4];
        menuSprites[3].um_a_112(3, 0, ints, 0);
        int var2 = ints[3] / 2;
        int var3 = ints[2];
        int var4 = DeviceConfig.screenHeight - ints[3] - 45 >> 1;

        for (int var5 = 0; var5 < 2; var5++) {
            if (var5 % 2 == 0) {
                GameEngine.um_d_283(-1726934767);
                GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], var4 + ints[1] + var2 * 0, var3, var2);
            } else {
                GameEngine.um_d_283(-2130706433);
                GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], var4 + ints[1] + var2 * 1, var3, var2);
            }
        }

        AnimatedSprite sprite = menuSprites[3];
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_168(graphics, 3, 8, var4, 0, 0, 0);
        u_aoh_c[0].um_d_283(1);
        sprite = u_aoh_c[0];
        String text = GameEngine.um_b_225(54);
        sprite.um_a_163(text, null);
        sprite = u_aoh_c[0];
        Graphics graphics2 = GameEngine.graphics;
        String text2 = GameEngine.um_b_225(54);
        int var11 = DeviceConfig.screenWidth - AnimatedSprite.textWidth >> 1;
        int var12 = var4 + 4;
        int var13 = var11;
        String text3 = text2;
        Graphics g = graphics2;
        sprite.um_a_171(g, text3, var13, var12, 20, true);

        for (int var16 = 0; var16 < 1; var16++) {
            int var17 = var4 + 35;
            var3 = playerRacer.characterType;
            sprite = menuSprites[57];
            int var18 = var17 + -8;
            Graphics graphics3 = GameEngine.graphics;
            sprite.um_a_168(graphics3, var3, 12, var18, 0, 0, 0);
            formatTime(var0, true, true, false);
            u_aoh_c[0].um_d_283(3);
            sprite = u_aoh_c[0];
            graphics2 = GameEngine.graphics;
            text2 = numberBuffer.toString();
            var12 = var17 + 4;
            String text4 = text2;
            Graphics g2 = graphics2;
            sprite.um_a_171(g2, text4, 88, var12, 20, true);
        }

        int var22 = var4 + 35 + 37;
        sprite = u_aoh_c[1];
        graphics2 = GameEngine.graphics;
        text2 = GameEngine.um_b_225(46);
        var3 = var22 + -8 + 2;
        String text5 = text2;
        Graphics g3 = graphics2;
        sprite.um_a_171(g3, text5, 12, var3, 20, true);
        formatTime(u_i_bX, true, true, false);
        sprite = u_aoh_c[0];
        graphics2 = GameEngine.graphics;
        text2 = numberBuffer.toString();
        var2 = var22 + 4 + 4;
        String text6 = text2;
        Graphics g4 = graphics2;
        sprite.um_a_171(g4, text6, 88, var2, 20, true);
        if (um_a_66()) {
            u_aoh_c[1].um_d_283(0);
            sprite = u_aoh_c[1];
            graphics2 = GameEngine.graphics;
            text2 = GameEngine.um_b_225(50);
            var11 = DeviceConfig.screenWidth >> 1;
            var3 = DeviceConfig.screenHeight - 14;
            var2 = var11;
            String text7 = text2;
            Graphics g5 = graphics2;
            sprite.um_a_171(g5, text7, var2, var3, 3, true);
        }
    }

    private static void um_G_21(int var0) {
        if (var0 == 0) {
            if (u_z_A) {
                for (int var1 = 0; var1 < racers.length; var1++) {
                    u_ai_N[racers[var1].characterType] = u_ai_O[racers[var1].characterType];
                    u_ai_O[racers[var1].characterType] = u_ai_O[racers[var1].characterType] + u_ai_P[var1];
                }

                byte[][] bytes = new byte[u_ai_O.length][2];

                for (int var3 = 0; var3 < u_ai_O.length; var3++) {
                    bytes[var3][0] = (byte)u_ai_O[var3];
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

                for (int var8 = 0; var8 < u_ai_Y.length; var8++) {
                    u_ai_Y[var8] = bytes[var8][1];
                }

                int var9 = 0;

                for (int var10 = 0; var10 < u_ai_Y.length; var10++) {
                    if (playerRacer.characterType == u_ai_Y[var10]) {
                        var9 = var10;
                        break;
                    }
                }

                u_i_bH = var9;
                u_z_B = var9 == 0;
            }

            um_c_266(-1, -1);
            um_u_382();
            u_i_bY = racers.length <= 6 ? racers.length : 6;
            u_i_bZ = 0;
            u_i_ca = 0;
            u_i_cb = 0;
            u_z_G = false;
        }

        if (var0 == 1) {
            um_N_40(frameDeltaFixed = milliToFixed(GameEngine.frameDeltaMs));
            playerRacer.u_i_l = 0;
            int justReleasedKey = GameEngine.getJustReleasedKey();
            um_g_316(milliToFixed(GameEngine.frameDeltaMs));
            switch (u_i_cb) {
                case 0:
                    switch (selectedEventCategory) {
                        case 0:
                            if (u_i_ca < 140) {
                                u_i_ca += 30;
                            } else if (u_i_bZ < u_i_bY) {
                                u_i_bZ++;
                                u_i_ca = 0;
                            } else {
                                u_z_G = true;
                            }
                            break;
                        case 1:
                        case 4:
                        case 5:
                            u_i_bZ = u_i_bY;
                            u_z_G = true;
                        case 2:
                        case 3:
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && u_z_G) {
                        if (u_z_A) {
                            u_i_cb++;
                            u_i_ca = 140;
                        } else if (0 == raceCount - 1) {
                            pushOrRewindToState(36);
                        } else {
                            um_a_79(8, 40);
                            pushOrRewindToState(4);
                        }

                        u_z_G = false;
                    }
                    break;
                case 1:
                    if ((u_i_ca -= 30) <= 0) {
                        u_i_ca = 0;
                        u_i_cb++;
                    }
                    break;
                case 2:
                    if ((u_i_ca += 30) > 140) {
                        u_i_ca = 140;
                        u_i_cb++;
                    }
                    break;
                case 3:
                    u_z_G = true;

                    for (int var12 = 0; var12 < racers.length; var12++) {
                        if (u_ai_N[racers[var12].characterType] < u_ai_O[racers[var12].characterType]) {
                            u_ai_N[racers[var12].characterType]++;
                            u_z_G = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && u_z_G) {
                        u_i_cb++;
                        u_z_G = false;

                        for (int var13 = 0; var13 < racers.length; var13++) {
                            if (u_ai_N[racers[var13].characterType] < u_ai_O[racers[var13].characterType]) {
                                u_ai_N[racers[var13].characterType] = u_ai_O[racers[var13].characterType];
                            }
                        }

                        boolean var14 = false;

                        for (int var15 = 0; var15 < u_ai_Y.length; var15++) {
                            RaceEntity racer = um_d_282(u_ai_Y[var15]);
                            if (u_ai_aa[racer.racePosition] > u_ai_Z[var15]) {
                                u_ai_aa[racer.racePosition] = u_ai_aa[racer.racePosition] - 10;
                                if (u_ai_aa[racer.racePosition] < u_ai_Z[var15]) {
                                    u_ai_aa[racer.racePosition] = u_ai_Z[var15];
                                }

                                var14 = true;
                            } else if (u_ai_aa[racer.racePosition] < u_ai_Z[var15]) {
                                u_ai_aa[racer.racePosition] = u_ai_aa[racer.racePosition] + 10;
                                if (u_ai_aa[racer.racePosition] > u_ai_Z[var15]) {
                                    u_ai_aa[racer.racePosition] = u_ai_Z[var15];
                                }

                                var14 = true;
                            }
                        }

                        if (u_i_bG == 0 || !var14) {
                            if (++u_i_bG >= u_aai_g[u_as_a[16]].length) {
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
                    u_z_G = true;

                    for (int var17 = 0; var17 < u_ai_Y.length; var17++) {
                        RaceEntity racer2 = um_d_282(u_ai_Y[var17]);
                        if (u_ai_aa[racer2.racePosition] > u_ai_Z[var17]) {
                            u_ai_aa[racer2.racePosition] = u_ai_aa[racer2.racePosition] - 10;
                            if (u_ai_aa[racer2.racePosition] < u_ai_Z[var17]) {
                                u_ai_aa[racer2.racePosition] = u_ai_Z[var17];
                            }

                            u_z_G = false;
                        } else if (u_ai_aa[racer2.racePosition] < u_ai_Z[var17]) {
                            u_ai_aa[racer2.racePosition] = u_ai_aa[racer2.racePosition] + 10;
                            if (u_ai_aa[racer2.racePosition] > u_ai_Z[var17]) {
                                u_ai_aa[racer2.racePosition] = u_ai_Z[var17];
                            }

                            u_z_G = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && u_z_G) {
                        u_z_G = false;
                        if (++u_i_bG >= u_aai_g[u_as_a[16]].length) {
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
            um_a_188(false);
            switch (selectedEventCategory) {
                case 0:
                    int var19 = racers.length <= 6 ? racers.length : 6;
                    int[] ints = new int[4];
                    menuSprites[3].um_a_112(0, 0, ints, 0);
                    int var21 = var19;
                    var0 = ints[3] / var21;
                    int var22 = ints[2];

                    for (int var23 = 0; var23 < var21; var23++) {
                        if (var23 % 2 == 0) {
                            GameEngine.um_d_283(-2130706433);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], 45 + ints[1] + var23 * var0, var22, var0);
                        } else {
                            GameEngine.um_d_283(-1726934767);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], 45 + ints[1] + var23 * var0, var22, var0);
                        }
                    }

                    menuSprites[3].um_a_112(0, 1, ints, 0);
                    GameEngine.um_d_283(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], 45 + ints[1], ints[2], ints[3]);
                    AnimatedSprite sprite = menuSprites[3];
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_168(graphics, 0, 8, 45, 0, 0, 0);
                    label308:
                    switch (u_i_cb) {
                        case 0:
                        case 1:
                            boolean var26 = !um_a_66() && u_i_cb == 0;
                            u_aoh_c[0].um_d_283(1);
                            if (u_i_cb == 1) {
                                var0 = u_i_ca * DeviceConfig.screenWidth / 140;
                                GameEngine.um_b_253(GameEngine.graphics, 0, 0, var0, 70);
                            }

                            sprite = u_aoh_c[0];
                            Graphics graphics2 = GameEngine.graphics;
                            String text = GameEngine.um_b_225(54);
                            var21 = DeviceConfig.screenWidth >> 1;
                            String text2 = text;
                            Graphics g = graphics2;
                            sprite.um_a_171(g, text2, var21, 48, 17, true);
                            if (u_i_cb == 1) {
                                int screenHeight2 = DeviceConfig.screenHeight;
                                var0 = DeviceConfig.screenWidth;
                                GameEngine.um_b_253(GameEngine.graphics, 0, 0, var0, screenHeight2);
                            }

                            for (int var32 = 0; var32 < var19; var32++) {
                                RaceEntity racer3;
                                if (var32 == var19 - 1 && playerRacer.racePosition >= var19) {
                                    racer3 = playerRacer;
                                    var21 = playerRacer.racePosition + 1;
                                } else {
                                    racer3 = racers[var32];
                                    var21 = var32 + 1;
                                }

                                var0 = 80 + var32 * 37;
                                int var34 = racer3.k_i_aq;
                                if (racer3.entityKind == 0 && var26) {
                                    var34 = racer3.characterType;
                                    u_aoh_c[0].um_d_283(3);
                                    sprite = u_aoh_c[0];
                                    graphics2 = GameEngine.graphics;
                                    text = String.valueOf(var21);
                                    int var35 = var0 + 4;
                                    String text3 = text;
                                    Graphics g2 = graphics2;
                                    sprite.um_a_171(g2, text3, 11, var35, 20, true);
                                } else {
                                    u_aoh_c[0].um_d_283(0);
                                    sprite = u_aoh_c[0];
                                    graphics2 = GameEngine.graphics;
                                    text = String.valueOf(var21);
                                    int var38 = var0 + 4;
                                    String text4 = text;
                                    Graphics g3 = graphics2;
                                    sprite.um_a_171(g3, text4, 11, var38, 20, true);
                                }

                                sprite = menuSprites[57];
                                int var41 = var0 + -8;
                                int var42 = var34;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite.um_a_168(graphics3, var42, 43, var41, 0, 0, 0);
                                if (u_i_bZ == var32 && u_i_cb == 0 || u_i_cb == 1) {
                                    int var44 = var0 + 4;
                                    var34 = u_i_ca;
                                    var21 = var44;
                                    GameEngine.um_b_253(GameEngine.graphics, 88, var21, var34, 22);
                                }

                                formatTime(u_ai_q[racer3.racerId], true, true, false);
                                sprite = u_aoh_c[0];
                                graphics2 = GameEngine.graphics;
                                text = numberBuffer.toString();
                                var34 = var0 + 4;
                                String text5 = text;
                                Graphics g4 = graphics2;
                                sprite.um_a_171(g4, text5, 88, var34, 20, true);
                                int screenHeight3 = DeviceConfig.screenHeight;
                                var0 = DeviceConfig.screenWidth;
                                GameEngine.um_b_253(GameEngine.graphics, 0, 0, var0, screenHeight3);
                                if (u_i_bZ == var32) {
                                    break label308;
                                }
                            }
                            break;
                        case 2:
                        case 3:
                            boolean var48 = !um_a_66() && u_i_cb == 3;
                            u_aoh_c[0].um_d_283(1);
                            if (u_i_cb == 2) {
                                var0 = u_i_ca * DeviceConfig.screenWidth / 140;
                                GameEngine.um_b_253(GameEngine.graphics, 0, 0, var0, 70);
                            }

                            sprite = u_aoh_c[0];
                            Graphics graphics4 = GameEngine.graphics;
                            String text6 = GameEngine.um_b_225(63);
                            int var51 = DeviceConfig.screenWidth >> 1;
                            String text7 = text6;
                            Graphics g5 = graphics4;
                            sprite.um_a_171(g5, text7, var51, 48, 17, true);
                            if (u_i_cb == 2) {
                                int screenHeight4 = DeviceConfig.screenHeight;
                                var0 = DeviceConfig.screenWidth;
                                GameEngine.um_b_253(GameEngine.graphics, 0, 0, var0, screenHeight4);
                            }

                            for (int var55 = 0; var55 < var19; var55++) {
                                RaceEntity racer4;
                                if (var55 == var19 - 1 && playerRacer.racePosition >= var19) {
                                    racer4 = playerRacer;
                                    var21 = playerRacer.racePosition + 1;
                                } else {
                                    racer4 = racers[var55];
                                    var21 = var55 + 1;
                                }

                                var0 = 80 + var55 * 37;
                                int var57 = racer4.k_i_aq;
                                if (racer4.entityKind == 0 && var48) {
                                    var57 = racer4.characterType;
                                    u_aoh_c[0].um_d_283(3);
                                    sprite = u_aoh_c[0];
                                    graphics4 = GameEngine.graphics;
                                    text6 = String.valueOf(var21);
                                    int var58 = var0 + 4;
                                    String text8 = text6;
                                    Graphics g6 = graphics4;
                                    sprite.um_a_171(g6, text8, 11, var58, 20, true);
                                } else {
                                    u_aoh_c[0].um_d_283(0);
                                    sprite = u_aoh_c[0];
                                    graphics4 = GameEngine.graphics;
                                    text6 = String.valueOf(var21);
                                    int var61 = var0 + 4;
                                    String text9 = text6;
                                    Graphics g7 = graphics4;
                                    sprite.um_a_171(g7, text9, 11, var61, 20, true);
                                }

                                sprite = menuSprites[57];
                                int var64 = var0 + -8;
                                int var65 = var57;
                                Graphics graphics5 = GameEngine.graphics;
                                sprite.um_a_168(graphics5, var65, 43, var64, 0, 0, 0);
                                if (u_i_cb == 2) {
                                    int var67 = var0 + 4;
                                    var57 = u_i_ca;
                                    var21 = var67;
                                    GameEngine.um_b_253(GameEngine.graphics, 88, var21, var57, 22);
                                }

                                u_ai_Z[var55] = var0;
                                u_ai_aa[var55] = var0;
                                sprite = u_aoh_c[0];
                                text6 = u_ai_N[racer4.characterType] + "";
                                int var68 = var0 + 4;
                                String text10 = text6;
                                Graphics graphics6 = GameEngine.graphics;
                                sprite.um_a_171(graphics6, text10, 158, var68, 24, true);
                                u_aoh_c[1].um_d_283(0);
                                if (u_ai_N[racer4.characterType] > 1) {
                                    sprite = u_aoh_c[1];
                                    graphics4 = GameEngine.graphics;
                                    text6 = GameEngine.um_b_225(64);
                                    int var71 = var0 + 4 + 5;
                                    String text11 = text6;
                                    Graphics g8 = graphics4;
                                    sprite.um_a_171(g8, text11, 170, var71, 20, true);
                                } else {
                                    sprite = u_aoh_c[1];
                                    graphics4 = GameEngine.graphics;
                                    text6 = GameEngine.um_b_225(65);
                                    int var74 = var0 + 4 + 5;
                                    String text12 = text6;
                                    Graphics g9 = graphics4;
                                    sprite.um_a_171(g9, text12, 170, var74, 20, true);
                                }

                                int screenHeight5 = DeviceConfig.screenHeight;
                                var0 = DeviceConfig.screenWidth;
                                GameEngine.um_b_253(GameEngine.graphics, 0, 0, var0, screenHeight5);
                            }
                            break;
                        case 4:
                            u_aoh_c[0].um_d_283(1);
                            sprite = u_aoh_c[0];
                            Graphics graphics7 = GameEngine.graphics;
                            String text13 = GameEngine.um_b_225(63);
                            int var80 = DeviceConfig.screenWidth >> 1;
                            String text14 = text13;
                            Graphics g10 = graphics7;
                            sprite.um_a_171(g10, text14, var80, 48, 17, true);

                            for (int var83 = var19 - 1; var83 >= 0; var83--) {
                                var21 = var83 + 1;
                                RaceEntity racer5 = um_d_282(u_ai_Y[var83]);
                                var0 = u_ai_aa[racer5.racePosition];
                                int var85 = racer5.k_i_aq;
                                if (racer5.entityKind == 0 && !um_a_66()) {
                                    var85 = racer5.characterType;
                                    u_aoh_c[0].um_d_283(3);
                                    sprite = u_aoh_c[0];
                                    graphics7 = GameEngine.graphics;
                                    text13 = String.valueOf(var21);
                                    int var86 = var0 + 4;
                                    String text15 = text13;
                                    Graphics g11 = graphics7;
                                    sprite.um_a_171(g11, text15, 11, var86, 20, true);
                                } else {
                                    u_aoh_c[0].um_d_283(0);
                                    sprite = u_aoh_c[0];
                                    graphics7 = GameEngine.graphics;
                                    text13 = String.valueOf(var21);
                                    int var89 = var0 + 4;
                                    String text16 = text13;
                                    Graphics g12 = graphics7;
                                    sprite.um_a_171(g12, text16, 11, var89, 20, true);
                                }

                                sprite = menuSprites[57];
                                var21 = var0 + -8;
                                int var92 = var85;
                                Graphics graphics8 = GameEngine.graphics;
                                sprite.um_a_168(graphics8, var92, 43, var21, 0, 0, 0);
                                sprite = u_aoh_c[0];
                                text13 = u_ai_N[u_ai_Y[var83]] + "";
                                int var94 = var0 + 4;
                                String text17 = text13;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite.um_a_171(graphics9, text17, 158, var94, 24, true);
                                u_aoh_c[1].um_d_283(0);
                                if (u_ai_N[u_ai_Y[var83]] > 1) {
                                    sprite = u_aoh_c[1];
                                    graphics7 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_225(64);
                                    int var97 = var0 + 4 + 5;
                                    String text18 = text13;
                                    Graphics g13 = graphics7;
                                    sprite.um_a_171(g13, text18, 170, var97, 20, true);
                                } else {
                                    sprite = u_aoh_c[1];
                                    graphics7 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_225(65);
                                    int var100 = var0 + 4 + 5;
                                    String text19 = text13;
                                    Graphics g14 = graphics7;
                                    sprite.um_a_171(g14, text19, 170, var100, 20, true);
                                }
                            }
                    }

                    if (um_a_66() && u_z_G) {
                        u_aoh_c[1].um_d_283(0);
                        sprite = u_aoh_c[1];
                        Graphics graphics10 = GameEngine.graphics;
                        String text20 = GameEngine.um_b_225(50);
                        int var105 = DeviceConfig.screenWidth >> 1;
                        int var106 = DeviceConfig.screenHeight - 10;
                        int var107 = var105;
                        String text21 = text20;
                        Graphics g15 = graphics10;
                        sprite.um_a_171(g15, text21, var107, var106, 3, true);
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
            um_c_266(0, -1);
            u_z_U = true;
        }

        if (var0 == 1 && GameEngine.getJustReleasedKey() == 18) {
            um_g_315(46);
        }

        if (var0 == 2 && u_z_U | GameEngine.hasJustResumed) {
            u_z_U = false;
            GameEngine.graphics.setColor(0);
            GameEngine.graphics.fillRect(0, 0, screenWidth, screenHeight);
            String text = GameEngine.um_b_225(186);
            u_aoh_c[1].um_d_283(1);
            short[] shorts = u_aoh_c[1].um_a_153(text, 200);
            AnimatedSprite sprite = u_aoh_c[1];
            int var4 = u_i_cq;
            int screenCenterX2 = screenCenterX;
            short[] shorts2 = shorts;
            String text2 = text;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_172(graphics, text2, shorts2, screenCenterX2, var4, 0, -1, 3, -1);
        }
    }

    private static void um_I_27(int var0) throws Exception {
        if (var0 == 0) {
            showOnDisplay();
            um_c_266(-1, -1);
            GameEngine.mapKey(false, 50, 1);
            GameEngine.mapKey(false, 52, 3);
            GameEngine.mapKey(false, 54, 4);
            GameEngine.mapKey(false, 56, 2);
            GameEngine.mapKey(false, 53, 5);
            u_z_aa = false;
            saveGameData();
            InGamePromotion.um_a_151(GameEngine.um_b_225(149), 0);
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

    private static void um_a_209(int[] ints, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        if (var1 < var2 && var3 <= var4 && var5 <= var6) {
            var9 = DeviceConfig.screenWidth;
            int screenHeight2 = DeviceConfig.screenHeight;
            if (var2 > 0 && var1 < screenHeight2) {
                int var11 = u_i_cr;
                int var12 = u_i_cs;
                int var13 = var3;
                int var14 = var5;
                if (var7 > 0) {
                    var3 += var7 * (var4 - var3 + 1) / laneDivisions;
                    var5 += var7 * (var6 - var5 + 1) / laneDivisions;
                }

                if (var8 > 0) {
                    var4 -= var8 * (var4 - var13 + 1) / laneDivisions;
                    var6 -= var8 * (var6 - var14 + 1) / laneDivisions;
                }

                if (var3 <= var4 && var5 <= var6) {
                    var13 = var7 = var2 - var1;
                    var8 = (var14 = var12 << DeviceConfig.fixedPointShift) / var13;
                    int var15 = 0;
                    int var16 = var5 - var3;
                    int var17 = var6 - var4;
                    var16 = (var16 << DeviceConfig.fixedPointShift) / var13;
                    var17 = (var17 << DeviceConfig.fixedPointShift) / var13;
                    int var18 = var3 << DeviceConfig.fixedPointShift;
                    int var19 = var4 << DeviceConfig.fixedPointShift;
                    if (var1 < 0) {
                        int var20 = 0 - var1;
                        if ((var7 = var13 - var20) <= 0) {
                            return;
                        }

                        if ((var15 = 0 + var8 * var20) < 0 || var15 >= var14) {
                            return;
                        }

                        var18 += var16 * var20;
                        var19 += var17 * var20;
                        var3 = GameEngine.fixedToInt(var18);
                        var4 = GameEngine.fixedToInt(var19);
                        var1 = 0;
                    }

                    int var21;
                    if ((var21 = GameEngine.fixedToInt(var15)) >= 0 && var21 < var12) {
                        if (var2 > screenHeight2) {
                            var12 = var2 - screenHeight2;
                            if ((var7 -= var12) <= 0) {
                                return;
                            }

                            var5 = GameEngine.fixedToInt((var5 << DeviceConfig.fixedPointShift) - var16 * var12);
                            var6 = GameEngine.fixedToInt((var6 << DeviceConfig.fixedPointShift) - var17 * var12);
                            var2 = screenHeight2;
                        }

                        var12 = var3 <= var5 ? var3 : var5;
                        var4 = var4 >= var6 ? var4 : var6;
                        if (var12 < var9 && var4 > 0) {
                            if (var12 < 0) {
                                var12 = 0;
                            }

                            if (var4 > var9) {
                                var4 = var9;
                            }

                            if ((var9 = var4 - var12) > 0) {
                                screenHeight2 = GameEngine.fixedToInt(var18);
                                var13 = GameEngine.fixedToInt(var19);
                                int var22 = 0;
                                int[] ints2 = u_ai_p;
                                boolean var24 = var6 <= var12;
                                boolean var25 = var5 >= var4;
                                int var26 = (GameEngine.FIXED_ONE << 1) / 3;

                                for (int var27 = var1; var27 < var2; var27++) {
                                    if (screenHeight2 >= var4) {
                                        if (var25) {
                                            var7 -= var2 - var27;
                                            break;
                                        }
                                    } else if (var13 <= var12) {
                                        if (var24) {
                                            var7 -= var2 - var27;
                                            break;
                                        }
                                    } else if (screenHeight2 < var13) {
                                        var5 = 0;
                                        int var28 = var22;
                                        var14 = var21 * var11;
                                        int var29 = (((var3 = (var11 << DeviceConfig.fixedPointShift) / (var13 - screenHeight2)) < var26) ? 1 : 0);
                                        if (screenHeight2 != var12) {
                                            if (screenHeight2 < var12) {
                                                var5 = 0 + var3 * (var12 - screenHeight2);
                                                screenHeight2 = var12;
                                            } else {
                                                var6 = screenHeight2 - var12;
                                                var28 += var6;
                                                System.arraycopy(u_ai_v, 0, ints2, var22, var6);
                                            }
                                        }

                                        if (var13 != var4) {
                                            if (var13 > var4) {
                                                var13 = var4;
                                            } else {
                                                System.arraycopy(u_ai_v, 0, ints2, var22 + var13 - var12, var4 - var13);
                                            }
                                        }

                                        if (((var29) != 0)) {
                                            var29 = 0;
                                            int var30 = ints[var14];

                                            while (screenHeight2 < var13) {
                                                var6 = var5 >> DeviceConfig.fixedPointShift;
                                                if (var29 != var6) {
                                                    var14 += var6 - var29;
                                                    var30 = ints[var14];
                                                    var29 = var6;
                                                }

                                                ints2[var28] = var30;
                                                var28++;
                                                var5 += var3;
                                                screenHeight2++;
                                            }
                                        } else {
                                            while (screenHeight2 < var13) {
                                                ints2[var28] = ints[var14 + (var5 >> DeviceConfig.fixedPointShift)];
                                                var28++;
                                                var5 += var3;
                                                screenHeight2++;
                                            }
                                        }
                                    }

                                    var22 += var9;
                                    var18 += var16;
                                    var19 += var17;
                                    var15 += var8;
                                    screenHeight2 = var18 >> DeviceConfig.fixedPointShift;
                                    var13 = var19 >> DeviceConfig.fixedPointShift;
                                    var21 = var15 >> DeviceConfig.fixedPointShift;
                                }

                                if (var7 > 0) {
                                    var6 = var7;
                                    var5 = var9;
                                    var4 = var1;
                                    var3 = var12;
                                    var2 = var9;
                                    int[] ints3 = ints2;
                                    Graphics graphics = GameEngine.graphics;
                                    GameEngine.um_a_175(GameEngine.graphics, ints3, 0, var2, var3, var4, var5, var6, true, true, 0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static void um_a_188(boolean param0) { int var0 = param0 ? 1 : 0;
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

        for (var0 = 0; var0 < 12; var0++) {
            u_as_m[var0] = 0;
            u_ai_o[var0] = var10;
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
            u_ai_aJ[var25] = 0;
            u_ai_aA[var25] = 0;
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
                u_ai_aH[var25] = var27;
                u_ai_aI[var25] = var26;
                u_ai_aJ[var25] = var28;
            }

            if (var18 >= 200) {
                if ((var21 = var24 - convertFixedPointBits(var23, DeviceConfig.fixedPointShift, 10)) < 10) {
                    var21 = 10;
                }

                int maybeCameraPresetParam2 = maybeCameraPresetParam;
                u_ai_aE[var25] = Math.abs((maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var21);
                if (var21 < 200) {
                    var21 = 200;
                }

                int maybeCameraPresetParam3 = maybeCameraPresetParam;
                u_ai_aA[var25] = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var21;
            }

            var9 = nextSegment(var9);
            var10 += segmentCurve[var9];
            var11 = segmentSlope[var9] - cameraPitch;
        }

        u_ai_aJ[var0] = 0;
        u_ai_aA[var0] = 0;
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

            u_ai_aH[var0] = var33;
            u_ai_aI[var0] = var10;
            u_ai_aJ[var0] = var8;
            u_ai_aA[var0] = var32;
        }

        int var34 = 0;
        int var35 = 0;
        int var36 = 0;
        int var37 = u_i_eq;
        if (u_i_eq < u_ai_aI[12]) {
            var37 = u_ai_aI[12];
        }

        GameEngine.graphics.setColor(u_ai_av[5]);
        GameEngine.graphics.fillRect(0, 0, DeviceConfig.screenWidth, var37);
        if (u_i_em >= 0) {
            if ((var6 = menuSprites[u_i_em].um_a_64()) > 2) {
                if ((u_i_av & 2) == 0 && ++u_i_dR > var6 - 1) {
                    u_i_dR -= var6 - 1;
                }
            } else if (var6 > 1) {
                u_i_dR = 1;
            }

            boolean var38 = (u_i_av & 2) == 0 && var6 == 2 || var6 > 2;
            var35 = u_i_en;
            AnimatedSprite sprite = menuSprites[u_i_em];
            var34 = var37;
            var11 = u_i_ep;
            var15 = var35;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, var15, var11, var34, 0, 0, 0);
            if (var38) {
                sprite = menuSprites[u_i_em];
                int var41 = var37;
                var8 = u_i_ep;
                var7 = u_i_dR;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_168(graphics2, var7, var8, var41, 0, 0, 0);
            }

            if (u_i_ep > 0) {
                sprite = menuSprites[u_i_em];
                int var43 = u_i_ep - u_i_er;
                var13 = var37;
                int var44 = var43;
                int var45 = var35;
                Graphics graphics3 = GameEngine.graphics;
                sprite.um_a_168(graphics3, var45, var44, var13, 0, 0, 0);
                if (var38) {
                    sprite = menuSprites[u_i_em];
                    var43 = u_i_ep - u_i_er;
                    int var47 = var37;
                    var45 = var43;
                    int var48 = u_i_dR;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.um_a_168(graphics4, var48, var45, var47, 0, 0, 0);
                }
            } else if (u_i_ep + u_i_er < DeviceConfig.screenWidth) {
                sprite = menuSprites[u_i_em];
                int var50 = u_i_ep + u_i_er;
                int var51 = var37;
                int var52 = var50;
                int var53 = var35;
                Graphics graphics5 = GameEngine.graphics;
                sprite.um_a_168(graphics5, var53, var52, var51, 0, 0, 0);
                if (var38) {
                    sprite = menuSprites[u_i_em];
                    var50 = u_i_ep + u_i_er;
                    int var55 = var37;
                    int var56 = var50;
                    int var57 = u_i_dR;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.um_a_168(graphics6, var57, var56, var55, 0, 0, 0);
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

        um_e_303(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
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
        u_i_eh = u_i_eS;
        var35 = u_i_eS;
        var34 = u_i_eU - u_i_eM;
        var4 = u_i_eQ;
        var3 = var34 + var4;
        int var69 = 0;
        byte var70 = 0;
        int var71 = ((u_ab_s != null) ? 1 : 0);

        for (int var72 = 11; var72 >= 0; var72--) {
            boolean var73 = false;
            boolean var74 = false;
            int var75;
            if (u_ai_aJ[var72] != 0 && u_ai_aJ[var72 + 1] != 0 && Math.abs(var75 = u_ai_o[var72]) < u_i_cc) {
                var36 = slotSegmentIndex[var72];
                if (((var71) != 0)) {
                    var69 = u_ab_s[var36];
                    var70 = u_ab_s[(var36 + 1) % segmentCount];
                }

                u_ai_aB[var72] = var35;
                u_ai_aC[var72] = var34;
                u_ai_aD[var72] = var4;
                var37 = u_ai_aH[var72];
                var9 = u_ai_aI[var72];
                var10 = u_ai_aJ[var72];
                var11 = u_ai_aH[var72 + 1];
                var6 = u_ai_aI[var72 + 1];
                var12 = u_ai_aJ[var72 + 1];
                int var76 = segmentRoadFlags[var36] & 1;
                int var77 = segmentRoadFlags[var36] >> 1 & 1;
                if (var76 <= 0 && var77 <= 0) {
                    var14 = var37;
                    var7 = var11;
                    var15 = var10;
                    var11 = var12;
                    u_ai_aF[var72] = -roadHalfWidth;
                    u_ai_aG[var72] = roadHalfWidth;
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
                    u_ai_aF[var72] = -roadHalfWidth + laneWidth * var76;
                    u_ai_aG[var72] = roadHalfWidth - laneWidth * var77;
                }

                if (var76 != var62 || var77 != var63) {
                    var66 = 0;
                }

                var62 = var76;
                var63 = var77;
                if (var9 >= u_i_eT && var6 <= u_i_eS) {
                    int var80;
                    if ((var8 = slotCameraDepth[var72]) > u_i_ef) {
                        var80 = (var8 - u_i_ef << 8) / (12288 - u_i_ef);
                    } else {
                        var80 = 0;
                    }

                    if (var6 < u_i_eT) {
                        var6 = u_i_eT;
                    }

                    if (u_ai_aD[var72] > 0) {
                        var37 = (var36 & 1) == 0 ? 0 : 1;
                        var61 = getRoadPaletteValue(2, var36, var37);
                        var60 = getRoadPaletteValue(1, var36, var37);
                        var61 = blendColors(u_i_ed, var61, var80);
                        var60 = blendColors(u_i_ed, var60, var80);
                        int roadPaletteValue = getRoadPaletteValue(2, var36, 2);
                        var12 = getRoadPaletteValue(1, var36, 2);
                        roadPaletteValue = blendColors(u_i_ed, roadPaletteValue, var80);
                        var12 = blendColors(u_i_ed, var12, var80);
                        if ((u_ab_q[var36] & 192) == 64) {
                            var13 = u_ab_q[var36] & 15;
                            var8 = u_aai_y[var13][var36 & 1] & 16777215;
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

                            if (((var37 = u_aai_y[var13][var36 & 1]) & 16777215) != 16711935) {
                                var37 = blendColors(u_i_ee, var37, var80);
                            }

                            int var84 = u_ai_aL[var13];
                            int var85 = u_ai_aA[var72];
                            if ((var66 == 0)) {
                                var67 = 0;
                                var68 = 0;
                                byte var86 = u_ab_o[var13];
                                var76 = u_ai_aA[var72 + 1];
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
                                                fillRectClipped(0, var94, Math.max(var99, var105), u_i_eS - var94);
                                            }

                                            if (var99 > var98) {
                                                GameEngine.graphics.setColor(var91);
                                                um_b_237(var102, var100, var98, var94, var101, var100);
                                                fillRectClipped(var101, var100, var102 - var101, u_i_eS - var100);
                                            }

                                            GameEngine.graphics.setColor(var92);
                                            um_b_237(var102, var100, var98, var94, var99, var103);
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
                                                fillRectClipped(var127, var115, u_i_eQ - Math.min(var120, var128), u_i_eS - var115);
                                            }

                                            if (var120 < var119) {
                                                GameEngine.graphics.setColor(var111);
                                                um_b_237(var123, var121, var119, var115, var122, var121);
                                                fillRectClipped(var123, var121, var122 - var123, u_i_eS - var121);
                                            }

                                            GameEngine.graphics.setColor(var112);
                                            um_b_237(var123, var121, var119, var115, var120, var124);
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
                                    if (var136 >= u_i_eS && var149 < u_i_eS) {
                                        int var150 = u_i_fd;
                                        GameEngine.graphics.setColor(var150);
                                        um_b_237(var134, var149, var134, var136, var140, var136);
                                    }

                                    GameEngine.graphics.setColor(var148);
                                    um_b_237(var134, var149, var140, var136, var139, var135);
                                    if (var129 != 0) {
                                        int var151;
                                        if ((var151 = var135 - GameEngine.fixedToInt(GameEngine.tan(var129) * (var139 - var134 + 4))) < var149) {
                                            um_b_237(var134, var149, var139, var135, var134, var151);
                                        }
                                    } else if (var135 < var149) {
                                        um_b_237(var134, var135, var134, var149, var139, var135);
                                    }
                                } else {
                                    fillRectClipped(var134, var135, var147 - var134, var136 - var135);
                                    if (var129 != 0) {
                                        int var152 = var135 - GameEngine.fixedToInt(GameEngine.tan(var129) * (var139 - var134 + 4));
                                        um_b_237(var134, var152, var134, var135, var139, var135);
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
                                    if (var136 >= u_i_eS && var155 < u_i_eS) {
                                        int var156 = u_i_fe;
                                        GameEngine.graphics.setColor(var156);
                                        um_b_237(var140, var136, var133, var136, var133, var155);
                                    }

                                    um_b_237(var140, var136, var133, var155, var139, var135);
                                    if (var129 != 0) {
                                        int var157;
                                        if (var133 > var139
                                            && (var157 = var135 - GameEngine.fixedToInt(GameEngine.tan(var129) * (var133 - var139 + 4))) < var155) {
                                            um_b_237(var139, var135, var133, var155, var133, var157);
                                        }
                                    } else if (var135 < var155) {
                                        um_b_237(var139, var135, var133, var155, var133, var135);
                                    }
                                } else {
                                    fillRectClipped(var153, var135, var133 - var153, var136 - var135);
                                    if (var129 != 0 && var133 > var139) {
                                        int var158 = var135 - GameEngine.fixedToInt(GameEngine.tan(var129) * (var133 - var139 + 4));
                                        um_b_237(var133, var158, var139, var135, var133, var135);
                                    }
                                }
                            }
                        }
                    }
                }

                if (var9 >= u_i_eS) {
                    if ((var71 != 0) && u_ab_s[var36] != 0) {
                        u_i_fd = var60;
                        u_i_fe = var61;
                    } else {
                        u_i_fd = 16711935;
                        u_i_fe = 16711935;
                    }
                }

                if (var72 + 1 < 12) {
                    var36 = slotSegmentIndex[var72 + 1];
                }

                if ((u_ab_q[var36] & 32) != 0) {
                    var66 = 0;
                }
            }
        }

        u_ai_aC[12] = var34;
        u_ai_aD[12] = var4;

        for (int var159 = 0; var159 < racers.length; var159++) {
            projectRaceEntity(racers[var159], true);
        }

        for (int var160 = 0; var160 < itemProjectiles.length; var160++) {
            if (itemProjectiles[var160].isActive) {
                projectRaceEntity(itemProjectiles[var160], true);
            }
        }

        u_i_dT = (u_i_dT = u_i_eu + 167) % u_i_ey;

        while (u_i_dT < 0) {
            u_i_dT = u_i_dT + u_i_ey;
        }

        if (u_i_dT >= -20 && u_i_dT <= 0 + u_i_eQ + 20) {
            u_i_dS = var4 = u_i_dT - (0 + u_i_eQ / 2);
        } else {
            u_i_dS >>= 1;
        }

        boolean var161 = false;
        u_z_a = false;
        u_i_cd = (slotCameraX[3] - slotCameraX[0]) / 10;

        for (int var162 = 9; var162 >= 0; var162--) {
            for (byte var163 = 0; var163 <= (var161 ? 13 : 0); var163 += 13) {
                var35 = var162 + var163;
                var34 = slotSegmentIndex[var35];
                um_e_303(0, 0, DeviceConfig.screenWidth, u_ai_aB[var35]);
                if ((var163 == 0 || slotSegmentIndex[var35] != slotSegmentIndex[var35 - var163]) && Math.abs(var60 = u_ai_o[var35]) < u_i_cc) {
                    for (int var164 = 0; var164 < objectSlotsPerSegment; var164++) {
                        short var165;
                        if ((var165 = u_as_b[var34 * objectSlotsPerSegment + var164]) != 0
                            && var35 <= var163 + 12
                            && (var165 & '\uf000') == 4096
                            && (var165 & 768) != 0) {
                            drawSceneryObjectIfVisible(var165, var35, 0);
                        }
                    }
                }
            }
        }

        int var166 = 1;
        u_i_eh = u_i_eS;
        int var167 = u_i_eS;
        var62 = u_i_eU - u_i_eM;
        var63 = u_i_eQ;

        for (int var168 = 0; var168 < 12; var168++) {
            int var169;
            if (u_ai_aJ[var168] != 0 && u_ai_aJ[var168 + 1] != 0 && Math.abs(var169 = u_ai_o[var168]) < u_i_cc) {
                var65 = slotSegmentIndex[var168];
                u_ai_aB[var168] = var167;
                u_ai_aC[var168] = var62;
                u_ai_aD[var168] = var63;
                var66 = u_ai_aH[var168];
                var67 = u_ai_aI[var168];
                var68 = u_ai_aJ[var168];
                int var170 = u_ai_aH[var168 + 1];
                int var171 = u_ai_aI[var168 + 1];
                var69 = u_ai_aJ[var168 + 1];
                int var172 = segmentRoadFlags[var65] & 1;
                int var173 = segmentRoadFlags[var65] >> 1 & 1;
                if (var67 >= u_i_eT && var171 <= u_i_eS) {
                    if (var67 < var171) {
                        if (var67 < var167) {
                            var167 = var67 + 1;
                        }

                        u_ai_aB[var168] = var167;
                    } else if (var67 >= var171) {
                        var37 = var67;
                        if (var67 >= u_i_eh) {
                            var37 = u_i_eh - 1;
                        } else if (var37 >= u_i_eS) {
                            var37 = u_i_eS - 1;
                        }

                        if (var171 < u_i_eT) {
                            var171 = u_i_eT;
                        }

                        if (var37 >= var171 && u_ai_aD[var168] > 0) {
                            if (var172 + var173 < laneDivisions) {
                                if (segmentRoadsideImage[(var65 << 1) + 1] != 6) {
                                    um_a_209(
                                        u_aai_k[segmentRoadsideImage[var65 << 1]],
                                        var171,
                                        var67,
                                        var170,
                                        var170 + var69,
                                        var66,
                                        var66 + var68,
                                        var172,
                                        var173,
                                        0
                                    );
                                } else {
                                    GameEngine.graphics.setColor(4009287);
                                    GameEngine.graphics.fillRect(-10, var171, screenWidth + 20, var67 - var171);
                                }

                                u_i_eh = var37 + 1;
                            } else {
                                u_i_eh = var171;
                            }
                        }
                    }
                }
            }
        }

        u_ai_aC[12] = var62;
        u_ai_aD[12] = var63;

        for (int var174 = 9; var174 >= 0; var174--) {
            for (byte var175 = 0; var175 <= (var161 ? 13 : 0); var175 += 13) {
                var35 = var174 + var175;
                if ((var175 == 0 || slotSegmentIndex[var35] != slotSegmentIndex[var35 - var175]) && Math.abs(var61 = u_ai_o[var35]) < u_i_cc) {
                    um_e_303(0, 0, DeviceConfig.screenWidth, u_ai_aB[var35]);
                    var34 = slotSegmentIndex[var35];
                    var37 = slotCameraDepth[var35];
                    if (var34 == 0 && var37 > 200) {
                        var6 = 16777215;
                        drawStartLineRow(3, var35, var6);
                        drawStartLineRow(2, var35, var6);
                        drawStartLineRow(1, var35, var6);
                        drawStartLineRow(0, var35, var6);
                    }

                    for (int var176 = 0; var176 < objectSlotsPerSegment; var176++) {
                        short var177;
                        if ((var177 = u_as_b[var34 * objectSlotsPerSegment + var176]) != 0 && var35 <= var175 + 12) {
                            if ((var177 & '\uf000') == 20480) {
                                drawSceneryObjectIfVisible(7, var35, -2560 + ((var177 & 15) << 9));
                            } else if ((var177 & '\uf000') == 28672) {
                                drawSceneryObjectIfVisible(8, var35, -1536 + ((var177 & 15) << 9));
                            } else if ((var177 & '\uf000') != 16384 && (var177 & '\uf000') != 40960) {
                                if ((var177 & '\uf000') == 4096) {
                                    var166 = (((var177 & 255) == u_i_S) ? 1 : 0);
                                    boolean var178 = (var177 & 2048) != 0;
                                    if ((var177 & 255) > 3 && (var166 == 0)) {
                                        if ((var177 & 768) == 0) {
                                            drawSceneryObjectIfVisible(var177, var35, 0);
                                        }
                                    } else if (selectedEventCategory == 0 && (var166 != 0) && (var166 != 0) && u_ai_n[var34] != 1) {
                                        if (var178) {
                                            if (u_i_R > roadHalfWidth - laneWidth || u_i_R < -roadHalfWidth + laneWidth) {
                                                u_i_R = (u_i_dL = -u_i_dL) > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints = RaceEffects.projectToScreen(var35, u_i_R, 0, 0);
                                            var37 = u_i_dL > 0 ? 1 : 0;
                                            if (ints != null && u_oa_a != null) {
                                                u_oa_a.um_b_235(ints[0], ints[1], Math.min(ints[2], 4096), var37);
                                            }

                                            if (gameState == 42) {
                                                u_i_R = u_i_R + u_i_dL;
                                            }
                                        } else {
                                            if (u_i_Q > roadHalfWidth - laneWidth || u_i_Q < -roadHalfWidth + laneWidth) {
                                                u_i_Q = (u_i_dK = -u_i_dK) > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints2 = RaceEffects.projectToScreen(var35, u_i_Q, 0, 0);
                                            var37 = u_i_dK > 0 ? 1 : 0;
                                            if (ints2 != null && u_oa_a != null) {
                                                u_oa_a.um_b_235(ints2[0], ints2[1], Math.min(ints2[2], 4096), var37);
                                            }

                                            if (gameState == 42) {
                                                u_i_Q = u_i_Q + u_i_dK;
                                            }
                                        }
                                    }
                                } else if ((var177 & '\uf000') == 8192) {
                                    var167 = var35;
                                    var166 = var177;
                                    var62 = (var177 & 3840) >> 8;
                                    byte var181 = 0;
                                    if (raceVariantIndex[var181] == var62) {
                                        var63 = var166 & 255;
                                        var181 = 0;
                                        int[][] ints3 = eventExtraInts[raceTrackIndex[var181]];
                                        var181 = 0;
                                        var65 = ((var64 = ints3[raceVariantIndex[var181]][var63]) & 28672) >> 12;
                                        boolean var183 = (var64 & 256) != 0;
                                        boolean var184 = (var64 & 32768) != 0;
                                        if ((
                                                var65 == playerRacer.lap
                                                    || var184
                                                    || var65 == playerRacer.lap + 1
                                                        && playerRacer.segmentIndex + 12 >= segmentCount + slotSegmentIndex[var167]
                                            )
                                            && !var183) {
                                            var68 = var64 & 3072;
                                            if ((var64 & 0xFF000000) == -16777216) {
                                                int var185;
                                                switch (var185 = var64 & 0xFF) {
                                                    case 1:
                                                        if (selectedEventCategory != 6 || tutorialStep == 4) {
                                                            var4 = var64;
                                                            var71 = var167;
                                                            var3 = (var4 & 983040) >> 16;
                                                            var4 = -1536 + (var3 << 9);
                                                            int[] ints4;
                                                            if ((ints4 = RaceEffects.projectToScreen(var71, var4, 0, 0)) != null
                                                                && RaceEffects.sharedAnimatorA != null
                                                                && (u_ab_c[slotSegmentIndex[var71]] & 1 << var3) == 0) {
                                                                if (u_ai_b[var3] != -99999) {
                                                                    u_ai_b[var3] = var4;
                                                                }

                                                                u_z_a = true;
                                                                RaceEffects.sharedAnimatorA.um_b_235(ints4[0], ints4[1], Math.min(ints4[2], 4096), 0);
                                                            }
                                                        }
                                                        break;
                                                    case 2:
                                                    case 10:
                                                        if (var185 == 10
                                                            ? selectedEventCategory != 6 || tutorialStep >= 8
                                                            : selectedEventCategory != 6 || tutorialStep >= 7) {
                                                            boolean var187 = var185 == 10;
                                                            var4 = var64;
                                                            var71 = var167;
                                                            var4 = (var4 & 983040) >> 16;
                                                            int var188 = -1536 + (var4 << 9);
                                                            int[] ints5;
                                                            if ((ints5 = RaceEffects.projectToScreen(var71, var188, 0, 0)) != null
                                                                && RaceEffects.sharedAnimatorB != null
                                                                && RaceEffects.u_om_b != null
                                                                && (u_ab_d[slotSegmentIndex[var71]] & 1 << var4) == 0) {
                                                                if (var187) {
                                                                    RaceEffects.u_om_b.um_b_235(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                } else {
                                                                    RaceEffects.sharedAnimatorB.um_b_235(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case 3:
                                                    case 11:
                                                        if (selectedEventCategory != 6) {
                                                            int var190 = laneWidth >> 1;
                                                            var69 = (var64 & 983040) >> 16;
                                                            drawBoostPad(var190 + var69 * laneWidth - roadHalfWidth, var167, var185 == 11);
                                                        }
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 9:
                                                    default:
                                                        break;
                                                    case 7:
                                                        if (selectedEventCategory != 6 || tutorialStep >= 8) {
                                                            drawSceneryObjectIfVisible(7, var167, -2560 + ((var64 & 983040) >> 16 << 9));
                                                        }
                                                        break;
                                                    case 8:
                                                        drawSceneryObjectIfVisible(8, var167, -1536 + ((var64 & 983040) >> 16 << 9));
                                                }
                                            } else if ((var64 & 0xFF) > 3) {
                                                um_h_327(var64, var167, 0, var68);
                                            }
                                        }
                                    }
                                }
                            } else if (selectedEventCategory != 6) {
                                var166 = laneWidth >> 1;
                                int var191 = var177 & 15;
                                drawBoostPad(var166 + var191 * laneWidth - roadHalfWidth, var35, (var177 & '\uf000') == 40960);
                            }
                        }
                    }

                    if (dynamicRoadObjects != null) {
                        for (byte var192 = 0; var192 < dynamicRoadObjects.length; var192 += 4) {
                            var166 = dynamicRoadObjects[var192] & 65535;
                            int var193 = dynamicRoadObjects[var192] >>> 24;
                            var13 = dynamicRoadObjects[var192] >> 16 & 0xFF;
                            int[] ints6;
                            if (var166 == var34
                                && (
                                        ints6 = RaceEffects.projectToScreen(
                                            var35, dynamicRoadObjects[var192 + 1], dynamicRoadObjects[var192 + 2], dynamicRoadObjects[var192 + 3]
                                        )
                                    )
                                    != null) {
                                switch (var193) {
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                        RaceEffects.um_a_89(var13, ints6[0], ints6[1], Math.min(ints6[2] << 1, 4096), 1);
                                        break;
                                    default:
                                        new StringBuffer().append("some added item to be draw. type:").append(var193);
                                }
                            }
                        }
                    }
                }
            }

            for (byte var195 = 0; var195 <= (var161 ? 13 : 0); var195 += 13) {
                var35 = var174 + var195;
                um_e_303(0, 0, DeviceConfig.screenWidth, u_ai_aB[var35]);
                int var196;
                if ((var195 == 0 || slotSegmentIndex[var35] != slotSegmentIndex[var35 - var195])
                    && Math.abs(var196 = u_ai_o[var35]) < u_i_cc
                    && var35 <= var195 + 12) {
                    RaceEntity[] var197 = u_aaoo_a[var35];
                    short var198 = u_as_m[var35];

                    for (int var199 = 0; var199 < var198; var199++) {
                        var197[var199].um_a_65();
                    }
                }
            }
        }

        um_e_303(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        RaceEffects.um_g_313();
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

    static int um_f_306(int var0) {
        return maybeBranchTableA[2];
    }

    static int um_g_314(int var0) {
        return maybeBranchTableA[3];
    }

    static int um_h_322(int var0) {
        return maybeBranchTableB[0];
    }

    static int um_i_330(int var0) {
        return maybeBranchTableB[1];
    }

    private static void projectRaceEntity(RaceEntity racer, boolean param1) { int var1 = param1 ? 1 : 0;
        racer.visibleSlot = -1;
        if (racer.isActive) {
            var1 = ((var1) != 0) ? 0 : 13;
            int var2 = -1;

            for (int var3 = var1; var3 < var1 + 12; var3++) {
                if (racer.segmentIndex == slotSegmentIndex[var3]) {
                    var2 = var3;
                    break;
                }
            }

            if (var2 >= 0) {
                racer.visibleSlot = var2;
                if ((var2 < var1 + 12 - 1 || var2 == var1 + 12 - 1 && racer.segmentProgress < cameraProgress) && racer.projectToScreen(var2)) {
                    short var4 = u_as_m[var2];
                    RaceEntity[] var5 = u_aaoo_a[var2];
                    int var6 = 0;
                    if (var4 < var5.length) {
                        while (var6 < var4 && var5[var6].segmentProgress >= racer.segmentProgress) {
                            var6++;
                        }

                        for (int var7 = var4; var7 > var6; var7--) {
                            var5[var7] = var5[var7 - 1];
                        }

                        var5[var6] = racer;
                        u_as_m[var2]++;
                    }
                }
            }
        }
    }

    private static void um_f_310(int var0, int var1) {
        int var2 = var0 - u_i_eM;
        int var3 = var1 - u_i_eN;
        int var4 = var2;
        GameEngine.graphics.translate(var4, var3);
        u_i_eM = var0;
        u_i_eN = var1;
    }

    private static void um_e_303(int var0, int var1, int var2, int var3) {
        int var4 = 0 - u_i_eM;
        var1 -= u_i_eN;
        var0 = var4;
        GameEngine.um_b_253(GameEngine.graphics, var0, var1, var2, var3);
    }

    private static void fillRectClipped(int var0, int var1, int var2, int var3) {
        int var4;
        int var5 = (var4 = GameEngine.um_a_164(GameEngine.graphics)) + GameEngine.um_c_274(GameEngine.graphics);
        int var6;
        int var7 = (var6 = GameEngine.um_b_251(GameEngine.graphics)) + GameEngine.um_d_293(GameEngine.graphics);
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
            GameEngine.um_c_276(GameEngine.graphics, var0, var1, var2, var3);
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
            int var0 = u_i_eQ - 2;
            int var1 = u_i_eR - 2;
            int var2 = var0;
            int var3 = 1;
            int var4 = 1;
            int var5 = 1 - u_i_eM;
            var3 -= u_i_eN;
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

                    GameEngine.um_c_270(
                        120 + GameEngine.fixedToInt(var2 * 20),
                        170 + GameEngine.fixedToInt(var1 * 20),
                        120 - u_i_cd + GameEngine.fixedToInt(var2 * var8),
                        170 + GameEngine.fixedToInt(var1 * var8)
                    );
                }
            }

            um_e_303(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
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
        um_b_237(var8, var5, var12, var10, var13, var10);
        um_b_237(var8, var5, var13, var10, var9, var5);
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
                um_b_237(var8, var5, var12, var10, var13, var10);
                um_b_237(var8, var5, var13, var10, var9, var5);
                var8 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam2);
                var9 = screenCenterX + GameEngine.fixedToInt((var3 - (var6 >> 1)) * maybeCameraPresetParam2);
                var12 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam3);
                var13 = screenCenterX + GameEngine.fixedToInt((var3 - (var6 >> 1)) * maybeCameraPresetParam3);
                um_b_237(var8, var5, var12, var10, var13, var10);
                um_b_237(var8, var5, var13, var10, var9, var5);
            }
        }
    }

    private static void loadDriverStats() {
        if (u_aai_i == null) {
            int var0;
            u_aai_i = new int[var0 = um_h_320()][24];
            u_aaai_c = new int[var0][2][];

            try {
                GameEngine.um_a_148("/3");

                for (int var1 = 0; var1 < var0; var1++) {
                    GameEngine.um_w_389(var1);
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
        if (u_ai_ac != null) {
            u_ai_ac = null;
        }

        u_ai_ac = new int[10];

        for (int var0 = 0; var0 < u_ai_ac.length; var0++) {
            u_ai_ac[var0] = -1;
        }

        u_ai_ac[0] = u_i_bt;
        u_i_ce = 1;

        for (int var1 = 0; var1 < racers.length - 1; var1++) {
            racers[var1].racerId = var1;

            int var2;
            do {
                var2 = u_i_bt;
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

                for (int var15 = 0; var15 < u_ai_ac.length; var15++) {
                    if (u_ai_ac[var15] == var13) {
                        var14 = true;
                        break;
                    }
                }

                if (!var14) {
                    u_ai_ac[u_i_ce] = var13;
                    u_i_ce++;
                    var4 = var13;
                } else {
                    var4 = -1;
                }

                var2 = var4;
                racers[var1].k_i_aq = var2;
            } while (racers[var1].k_i_aq == -1);

            racers[var1].spriteId = getDriverSpriteId(var2);
            racers[var1].maybeSecondarySpriteId = getDriverSecondarySpriteId(var2);
            racers[var1].driverName = GameEngine.um_b_225(getDriverNameTextId(var2));
            racers[var1].characterType = getCharacterTypeForSprite(racers[var1].spriteId);
            racers[var1].initAsAiRacer(var1);
            if (selectedEventCategory == 6) {
                racers[var1].isActive = false;
            }
        }
    }

    private static void km_ad_360() {
        playerRacer.paletteIndex = 0;
        menuSprites[playerSpriteId].um_d_283(0);
        menuSprites[playerSpriteId].um_a_83(0, 1, 127);
        playerRacer.allStarAnimFrameCount = menuSprites[playerSpriteId].um_a_68(3);
        playerRacer.allStarLoopFrames = 1;

        for (int var0 = 0; var0 < 10; var0++) {
            UCls_b.um_a_82(playerSpriteId, var0, 4);
        }

        UCls_b.um_b_233(playerSpriteId, 4, 4);

        for (int var1 = 43; var1 <= 48; var1++) {
            UCls_b.um_a_82(playerSpriteId, var1, 4);
        }

        UCls_b.um_a_82(playerSpriteId, 23, 4);
        UCls_b.um_b_233(playerSpriteId, 2, 4);
        UCls_b.um_b_233(playerSpriteId, 5, 4);
        RaceEntity.k_ok_a = menuSprites[playerSpriteId];
        RaceEntity.k_ok_b = menuSprites[49];
        RaceEntity.k_i_aa = menuSprites[playerSpriteId].um_a_68(2);
        RaceEntity.k_ok_c = menuSprites[54];
        RaceEntity.k_oo_g = new AlphaSpriteAnimator(playerSpriteId, 2, RacerTuning.WALL_CRASH_TIME, 1, false);
        RaceEntity.k_oo_h = new AlphaSpriteAnimator(50, 0, RacerTuning.WALL_CRASH_TIME, 1, false);
    }

    private static void setupAiKartSprites() {
        for (int var0 = 0; var0 < racers.length; var0++) {
            int var1 = racers[var0].spriteId;
            if (racers[var0].spriteId != playerSpriteId) {
                racers[var0].paletteIndex = 0;
                racers[var0].allStarAnimFrameCount = menuSprites[var1].um_a_68(3);
                racers[var0].allStarLoopFrames = 1;
                menuSprites[racers[var0].spriteId].um_a_83(0, 1, 127);
                UCls_b.um_a_82(var1, 5, 4);
                UCls_b.um_a_82(var1, 2, 4);
            }
        }

        for (int i = 0; i < um_h_320(); i++) {
            int var3;
            if ((var3 = getDriverSpriteId(i)) != playerSpriteId) {
                um_j_338(var3);
            }
        }
    }

    private static void setupProjectileSprites() {
        for (int var0 = 0; var0 < u_ai_ab.length; var0++) {
            int var1 = menuSprites[u_ai_ab[var0]].um_a_64();

            for (int var2 = 0; var2 < var1; var2++) {
                UCls_b.um_a_82(u_ai_ab[var0], var2, 4);
            }
        }

        for (int var3 = 0; var3 < u_ai_ab.length; var3++) {
            um_j_338(u_ai_ab[var3]);
        }
    }

    private static void um_K_31() {
        requireMenuSprite(playerSpriteId);
        requireMenuSprite(52);
        requireMenuSprite(49);
        requireMenuSprite(54);
        requireMenuSprite(30);
        requireMenuSprite(31);
        requireMenuSprite(32);
        requireMenuSprite(58);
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

        for (int var0 = 0; var0 < u_ai_ab.length; var0++) {
            requireMenuSprite(u_ai_ab[var0]);
        }

        byte var1 = 0;
        if (raceEventType[var1] == 4) {
            requireMenuSprite(36);
        }

        for (int i = 0; i < um_h_320(); i++) {
            um_a_111(getDriverSpriteId(i), 1, false, false);
        }
    }

    private static void um_a_187(SoundManager var0) {
        if (var0 != null) {
            var0.u_oh_a = null;
        }
    }

    private static void um_J_30(int var0) {
        switch (var0) {
            case 19:
                UCls_b.um_a_79(58, 22);
                AnimatedSprite sprite;
                (sprite = menuSprites[58]).um_a_82(0, 0, -1);
                AnimatedSprite sprite2;
                (sprite2 = menuSprites[58]).um_a_82(0, 1, -1);
                AnimatedSprite sprite3;
                (sprite3 = menuSprites[58]).um_a_82(0, 2, -1);
                AnimatedSprite sprite4;
                (sprite4 = menuSprites[58]).um_a_82(0, 3, -1);
                AnimatedSprite sprite5;
                (sprite5 = menuSprites[58]).um_a_82(0, 4, -1);
                AnimatedSprite sprite6;
                (sprite6 = menuSprites[58]).um_a_82(0, 5, -1);
                return;
            case 20:
                for (int var7 = 17; var7 <= 22; var7++) {
                    AnimatedSprite sprite7 = menuSprites[14];
                    int var9 = var7;
                    sprite7.um_a_82(0, var9, -1);
                }

                menuSprites[11].um_a_85(0, 0, -1, -1);
                menuSprites[11].um_a_65();
                if (selectedEventCategory == 6) {
                    return;
                }
                break;
            case 21:
                return;
            case 22:
                menuSprites[31].um_c_266(0, 187);
                return;
            case 23:
                return;
            case 24:
                var0 = -872415232 | maybeOverlayColor & 16777215;
                menuSprites[52].um_c_266(0, var0);
                return;
            case 25:
                AnimatedSprite sprite8;
                (sprite8 = menuSprites[31]).um_b_233(0, 0, -1);
            case 26:
        }
    }

    private static void um_b_256(boolean param0) { int var0 = param0 ? 1 : 0;
        switch (u_i_bb) {
            case 0:
                if (((var0) != 0)) {
                    um_c_277(false);
                } else {
                    u_aaai_e = null;
                    um_j_338(1);
                    um_j_338(2);
                    um_j_338(10);
                    um_j_338(56);

                    for (int i = 0; i < um_h_320(); i++) {
                        if ((var0 = ((getDriverSpriteId(i)))) >= 0) {
                            um_j_338(var0);
                        }

                        if ((var0 = ((getDriverPortraitSpriteId(i)))) >= 0 && i != u_i_bL) {
                            um_j_338(var0);
                        }
                    }

                    u_aimage_b[3] = null;
                    SoundManager.um_c_263(5);
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }
                }

                um_o_366(0, 20);
                int var2 = 0;
                var2 = 0 + raceTrackIndex[var2];

                try {
                    GameEngine.um_a_148("/7");
                    byte[] bytes = GameEngine.um_a_75(var2);
                    GameEngine.closePackStream();
                    DataInputStream in;
                    u_as_j = new short[(u_i_dG = (in = new DataInputStream(new ByteArrayInputStream(bytes))).readShort()) * 3];

                    for (int var5 = 0; var5 < u_i_dG; var5++) {
                        u_as_j[var5 * 3] = in.readShort();
                        u_as_j[var5 * 3 + 1] = in.readByte();
                        u_as_j[var5 * 3 + 2] = in.readByte();
                    }
                } catch (Exception e) {
                    new StringBuffer().append("loadMiniMap: ").append(e);
                }

                u_ai_p = AnimatedSprite.u_ai_a;
                um_y_394();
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
                    slotSegmentIndex = new int[26];
                    slotCameraX = new int[26];
                    slotCameraDepth = new int[26];
                    maybeSlotCameraY = new int[26];
                    u_ai_o = new int[26];
                    slotDirX = new int[26];
                    slotDirZ = new int[26];
                    slotDirY = new int[26];
                    u_ai_aA = new int[26];
                    u_ai_aB = new int[26];
                    u_ai_aC = new int[26];
                    u_ai_aD = new int[26];
                    u_as_m = new short[26];
                    u_aaoo_a = new RaceEntity[26][10];
                    u_ai_aH = new int[26];
                    u_ai_aI = new int[26];
                    u_ai_aJ = new int[26];
                    u_ai_aE = new int[26];
                    u_ai_aF = new int[26];
                    u_ai_aG = new int[26];
                    u_ai_aP = new int[4];
                    return;
                }
                break;
            case 6:
                byte var7 = 0;
                um_K_33(raceTrackIndex[var7]);
                engineClassPercent = 70 + 15 * u_as_a[18];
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

                if (u_i_em >= 0) {
                    um_a_122(u_i_em, false);
                }

                if (u_i_et >= 0) {
                    um_a_122(u_i_et, false);
                }

                GameEngine.closePackStream();
                u_i_eA = u_ai_av[5];
                u_i_ed = u_ai_av[7];
                u_i_ee = u_ai_av[9];
                if (u_i_em < 0) {
                    u_i_er = DeviceConfig.screenWidth << 1;
                }

                var0 = (u_i_er);
                u_i_es = (u_i_er << DeviceConfig.fixedPointShift) / 360;
                u_i_ez = (u_i_ey = DeviceConfig.screenWidth << 1) << DeviceConfig.fixedPointShift;
                if (u_i_et >= 0) {
                    menuSprites[u_i_et].um_a_85(0, 0, -1, -1);
                    menuSprites[u_i_et].um_a_65();
                }

                u_aai_k = new int[u_as_l.length][];
                u_aimage_c = new Image[u_as_l.length];
                GameEngine.um_a_148("/10");
                u_i_bc = 0;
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
                u_aimage_c[u_i_bc] = loadImageFromPack(u_as_l[u_i_bc]);
                if (++u_i_bc < u_as_l.length) {
                    u_i_bb--;
                    return;
                }

                u_i_bc = 0;
                return;
            case 10:
                convertBackgroundToPixels(u_i_bc++);
                if (u_i_bc < u_as_l.length) {
                    u_i_bb--;
                    return;
                }

                u_i_bc = 0;
                return;
            case 11:
                convertBoostPadImages();
                createHazeGradientImage(0, 40, 20);
                GameEngine.closePackStream();
                return;
            case 12:
                GameEngine.um_j_336();
                GameEngine.um_a_151(u_str_k, 2);
                GameEngine.closePackStream();
                if (!u_z_A || u_i_bG == 0) {
                    GameEngine.um_a_148("/3");
                    um_F_16();
                    (playerRacer = new RaceEntity(0)).k_i_aq = getDriverField(u_i_bt, 0);
                    applyDriverStats(playerRacer.k_i_aq, playerRacer);
                    playerSpriteId = getDriverSpriteId(u_i_bt);
                    playerSecondarySpriteId = getDriverSecondarySpriteId(u_i_bt);
                    playerRacer.spriteId = playerSpriteId;
                    playerRacer.maybeSecondarySpriteId = playerSecondarySpriteId;
                    playerRacer.driverName = GameEngine.um_b_225(getDriverNameTextId(u_i_bt));
                    playerRacer.characterType = getCharacterTypeForSprite(playerSpriteId);
                    racers[racers.length - 1] = playerRacer;
                    GameEngine.closePackStream();
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                itemProjectiles = new RaceEntity[10];

                for (int var9 = 0; var9 < 10; var9++) {
                    itemProjectiles[var9] = new RaceEntity(2);
                    itemProjectiles[var9].gearTopSpeeds = new int[1];
                    itemProjectiles[var9].gearTopSpeeds[0] = 341333;
                }
                break;
            case 13:
                if (!u_z_A || u_i_bG == 0) {
                    um_G_19();
                }

                GameEngine.closePackStream();
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 14:
                GameEngine.um_j_336();
                GameEngine.um_a_151(u_str_k, 3);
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
                while (u_i_bc < 59 && !u_az_a[u_i_bc]) {
                    u_i_bc++;
                    u_i_bf++;
                }

                if (u_i_bc < 59) {
                    um_a_122(u_i_bc, false);
                    if (u_i_bc == 29) {
                        AnimatedSprite sprite;
                        (sprite = menuSprites[29]).um_a_82(0, 17, -1);
                    }

                    u_az_a[u_i_bc] = false;
                    u_i_bc++;
                    u_i_bb--;
                    return;
                }

                u_i_bc = 0;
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
                um_J_30(u_i_bb);
                return;
            case 27:
                u_oh_a = menuSprites[58];
                return;
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
                RaceEffects.preloadStageSprites(u_i_bb);
                return;
            case 34:
                byte var11 = 0;
                um_Y_62(raceTrackIndex[var11]);
                return;
            case 35:
                UCls_b.um_b_233(24, 0, 3);
                um_j_338(24);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                menuSprites[29].paletteCount = 1;
                UCls_r.um_b_233(29, 0, 3);
                UCls_b.um_b_233(29, 3, 3);
                UCls_b.um_b_233(29, 1, 3);
                UCls_b.um_b_233(29, 2, 3);
                UCls_r.um_b_233(26, 0, 3);
                um_j_338(26);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                UCls_r.um_b_233(30, 7, 3);
                UCls_r.um_b_233(30, 3, 3);
                UCls_b.um_b_233(30, 6, 3);
                UCls_r.um_a_82(30, 19, 3);
                UCls_b.um_b_233(30, 0, 3);
                UCls_b.um_b_233(30, 1, 3);
                UCls_b.um_b_233(30, 8, 3);
                UCls_b.um_b_233(30, 2, 3);
                um_j_338(30);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                UCls_b.um_b_233(31, 0, 3);
                UCls_b.um_b_233(31, 1, 3);
                UCls_b.um_b_233(27, 0, 3);
                um_j_338(27);
                UCls_b.um_b_233(32, 0, 3);
                um_j_338(32);
                UCls_b.um_b_233(53, 0, 3);
                UCls_b.um_b_233(53, 1, 3);
                UCls_b.um_b_233(53, 2, 3);
                um_j_338(53);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 36:
                UCls_b.um_a_79(28, 0);
                UCls_b.um_a_79(28, 1);
                UCls_b.um_a_79(28, 2);
                um_j_338(28);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                for (int var12 = 0; var12 < racers.length; var12++) {
                    racers[var12].u_om_a = new AlphaSpriteAnimator(false);
                    racers[var12].u_om_d = new AlphaSpriteAnimator(false);
                    racers[var12].u_om_e = new AlphaSpriteAnimator(false);
                    racers[var12].u_om_c = new AlphaSpriteAnimator(false);
                    racers[var12].u_om_b = new AlphaSpriteAnimator(false);
                    racers[var12].u_oa_a = new UCls_a(false);
                    racers[var12].u_om_f = new AlphaSpriteAnimator(false);
                }

                UCls_r.um_a_82(25, 21, 4);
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
                km_ad_360();
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 47:
                u_i_bc = 0;
                GameEngine.um_a_148("/12");
                return;
            case 48:
                um_ag_219();
                return;
            case 49:
                prepareRaceSprites();
                return;
            case 50:
                for (int var13 = 0; var13 < 92; var13++) {
                    int var14 = var13;
                    u_aoh_b[var14] = null;
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 51:
                byte var15 = 0;
                switch (raceTrackSlot[var15]) {
                    case 0:
                        u_i_ax = 0;
                        break;
                    case 1:
                        u_i_ax = 1;
                        break;
                    case 2:
                    case 4:
                        u_i_ax = 2;
                        break;
                    case 3:
                    case 5:
                        u_i_ax = 3;
                }

                boolean var16 = (var0 == 0);
                um_k_345(u_i_ax);
                if (var16) {
                    um_k_345(4);
                    um_k_345(7);
                    um_k_345(6);
                    um_k_345(8);
                    um_k_345(9);
                    um_k_345(10);
                    um_k_345(11);
                    um_k_345(12);
                    um_k_345(13);
                    um_k_345(17);
                    um_k_345(18);
                    um_k_345(14);
                    um_k_345(15);
                    um_k_345(16);
                    um_k_345(20);
                    um_k_345(21);
                }

                GameEngine.um_a_148("/8");
                return;
            case 52:
                um_L_34();
                return;
            case 53:
                GameEngine.closePackStream();
                return;
            case 54:
                GameEngine.atan2(100, 0);
                return;
            case 55:
                isRaceLoaded = false;
        }
    }

    private static void um_c_277(boolean var0) {
        if (var0) {
            slotSegmentIndex = null;
            slotCameraX = null;
            slotCameraDepth = null;
            maybeSlotCameraY = null;
            u_ai_o = null;
            slotDirX = null;
            slotDirZ = null;
            slotDirY = null;
            u_ai_aA = null;
            u_ai_aB = null;
            u_ai_aC = null;
            u_ai_aD = null;
            u_as_m = null;
            u_aaoo_a = null;
            u_ai_aH = null;
            u_ai_aI = null;
            u_ai_aJ = null;
            u_ai_aE = null;
            u_ai_aF = null;
            u_ai_aG = null;
            u_ai_aP = null;
            u_as_j = null;
        }

        u_oh_a = null;
        RaceEntity.k_ok_b = null;
        RaceEntity.k_ok_a = null;
        RaceEntity.k_ok_c = null;
        RaceEntity.k_oo_g = null;
        RaceEntity.k_oo_h = null;
        um_j_338(playerSpriteId);
        um_j_338(52);
        um_j_338(49);
        um_j_338(54);
        um_j_338(53);
        um_j_338(30);
        um_j_338(31);
        um_j_338(32);
        um_j_338(13);
        um_j_338(58);
        UCls_b.um_b_230(58, 22);
        um_j_338(11);
        um_j_338(12);
        um_j_338(14);
        um_j_338(25);
        um_j_338(29);
        um_j_338(24);
        um_j_338(26);
        um_j_338(27);
        um_j_338(28);

        for (int var1 = 0; var1 < u_ai_ab.length; var1++) {
            um_j_338(u_ai_ab[var1]);
        }

        um_a_187(u_os_a);
        um_a_187(null);
        UCls_b.um_b_230(50, 0);
        UCls_b.um_b_230(50, 1);
        UCls_b.um_b_230(50, 2);
        UCls_b.um_b_230(50, 3);
        UCls_b.um_b_230(50, 4);
        UCls_b.um_b_230(50, 5);
        UCls_b.um_c_266(50, 0);
        RaceEffects.um_e_296();
        if (u_i_T >= 0) {
            UCls_b.um_c_266(24, u_i_T);
        }

        UCls_b.um_c_266(30, 0);
        if (u_az_c != null) {
            for (int var2 = 0; var2 < 92; var2++) {
                if (u_az_c[var2 << 2]) {
                    u_az_c[var2 << 2] = false;
                    if (u_az_c[(var2 << 2) + 1]) {
                        u_az_c[(var2 << 2) + 1] = false;
                        UCls_b.um_b_240(var2, 0, true);
                    } else {
                        u_az_c[(var2 << 2) + 1] = false;
                        UCls_b.um_a_107(var2, 0, true);
                    }
                }
            }
        }

        if (playerRacer != null) {
            for (int var3 = 0; var3 < 10; var3++) {
                UCls_b.um_b_230(playerSpriteId, var3);
            }

            for (int var4 = 43; var4 <= 48; var4++) {
                UCls_b.um_b_230(playerSpriteId, var4);
            }

            UCls_b.um_b_230(playerSpriteId, 23);
            UCls_b.um_c_266(playerSpriteId, 2);
            UCls_b.um_c_266(playerSpriteId, 5);
        }

        if (racers != null) {
            for (int var5 = 0; var5 < racers.length - 1; var5++) {
                if (racers[var5] != null) {
                    int var6 = racers[var5].spriteId;
                    UCls_b.um_b_230(racers[var5].spriteId, 5);
                    UCls_b.um_b_230(var6, 2);
                    UCls_b.um_b_230(var6, 13);
                    UCls_b.um_b_230(var6, 16);
                }
            }
        }

        UCls_b.um_c_266(24, 0);
        UCls_r.um_b_230(29, 0);
        UCls_b.um_c_266(29, 3);
        UCls_b.um_c_266(29, 1);
        UCls_b.um_c_266(29, 2);
        UCls_r.um_b_230(26, 0);
        UCls_r.um_b_230(30, 7);
        UCls_r.um_b_230(30, 3);
        UCls_b.um_c_266(30, 6);
        UCls_r.um_a_79(30, 19);
        UCls_b.um_c_266(30, 0);
        UCls_b.um_c_266(30, 1);
        UCls_b.um_c_266(30, 8);
        UCls_b.um_c_266(30, 2);
        UCls_b.um_c_266(31, 0);
        UCls_b.um_c_266(31, 1);
        UCls_b.um_c_266(27, 0);
        UCls_b.um_c_266(32, 0);
        UCls_b.um_c_266(53, 0);
        UCls_b.um_c_266(53, 1);
        UCls_b.um_c_266(53, 2);
        UCls_b.um_b_230(28, 0);
        UCls_b.um_b_230(28, 1);
        UCls_b.um_b_230(28, 2);
        UCls_r.um_a_79(25, 21);
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        UCls_b.um_a_65();
        UCls_r.um_a_65();
        UCls_b.um_a_188(false);
        UCls_b.um_b_222();
        UCls_r.um_a_188(true);
        UCls_r.um_b_222();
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

        if (u_i_em >= 0) {
            um_j_338(u_i_em);
        }

        if (u_i_et >= 0) {
            um_j_338(u_i_et);
        }

        u_ai_av = null;
        u_as_l = null;
        u_ai_aK = null;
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

        u_ai_aL = null;
        u_ab_o = null;
        if (u_aai_y != null) {
            for (int var12 = 0; var12 < u_aai_y.length; var12++) {
                u_aai_y[var12] = null;
            }

            u_aai_y = null;
        }

        u_ai_aM = null;
        u_ab_p = null;
        u_as_n = null;
        u_ai_aS = null;
        segmentCurve = null;
        segmentSlope = null;
        segmentRoadFlags = null;
        u_as_k = null;
        trackLongTableA = null;
        trackLongPairTable = null;
        u_ai_aN = null;
        u_ai_aO = null;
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

        u_as_o = null;
        maybeBranchTableA = null;
        maybeBranchTableB = null;
        boolean var14 = var0;
        SoundManager.um_c_263(u_i_ax);
        if (var14) {
            SoundManager.um_c_263(4);
            SoundManager.um_c_263(7);
            SoundManager.um_c_263(6);
            SoundManager.um_c_263(8);
            SoundManager.um_c_263(9);
            SoundManager.um_c_263(10);
            SoundManager.um_c_263(11);
            SoundManager.um_c_263(12);
            SoundManager.um_c_263(13);
            SoundManager.um_c_263(17);
            SoundManager.um_c_263(18);
            SoundManager.um_c_263(14);
            SoundManager.um_c_263(15);
            SoundManager.um_c_263(16);
            SoundManager.um_c_263(20);
            SoundManager.um_c_263(21);
        }

        u_aai_k = null;
        u_aimage_c = null;
        u_aai_j = null;
        u_aimage_a = null;
        u_image_a = null;
        u_as_j = null;
        u_i_dG = 0;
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

        um_Y_61();
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    private static void um_L_34() {
        while (u_i_bc < 22 && !u_az_b[u_i_bc]) {
            u_i_bc++;
            u_i_bf++;
        }

        if (u_i_bc < 22) {
            loadSoundEffect(u_i_bc);
            u_az_b[u_i_bc] = false;
            u_i_bc++;
            u_i_bb--;
        } else {
            u_i_bc = 0;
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

    private static void um_M_37() {
        switch (u_i_bb) {
            case 0:
                um_c_277(true);
                um_o_366(0, 20);
                GameEngine.mapKey(false, 50, 8);
                GameEngine.mapKey(false, 52, 10);
                GameEngine.mapKey(false, 54, 12);
                GameEngine.mapKey(false, 56, 14);
                GameEngine.mapKey(false, 53, 11);
                um_y_394();
                return;
            case 1:
                GameEngine.um_a_151(u_str_k, 2);
                GameEngine.um_a_148("/6");
                GameEngine.um_w_389(0);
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
                        GameEngine.um_w_389(var48);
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
                    if (u_ai_s != null) {
                        if (bytes3 != null && bytes3[0] == u_ai_s.length) {
                            for (int var65 = 0; var65 < u_ai_s.length; var65++) {
                                u_ai_s[var65] = readIntLE(bytes3, 1 + (var65 << 2));
                            }
                        } else {
                            um_o_363();
                        }
                    }

                    byte[] bytes4 = GameEngine.loadRms("Sonic_Racing_Mode_Record");
                    if (u_ai_t != null) {
                        if (bytes4 != null && bytes4[0] == u_ai_t.length + u_ai_u.length) {
                            for (int var67 = 0; var67 < u_ai_t.length; var67++) {
                                u_ai_t[var67] = readIntLE(bytes4, 1 + (var67 << 2));
                            }

                            for (int var68 = 0; var68 < u_ai_u.length; var68++) {
                                u_ai_u[var68] = readIntLE(bytes4, 1 + (var68 << 2) + (u_ai_t.length << 2));
                            }
                        } else {
                            um_n_359();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

                for (int var70 = 0; var70 < u_as_f.length / 8; var70++) {
                    var0 = um_E_14(var70);
                    var39 = GameEngine.fixedDivide(u_i_dQ, u_i_dM);
                    GameEngine.um_a_148("/13");
                    GameEngine.um_w_389(var0);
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
            case 16:
                GameEngine.closePackStream();
                break;
            case 3:
                if (u_i_bh == 5) {
                    um_a_111(1, 1, true, true);
                }

                um_a_111(2, 1, false, false);
                if (menuSprites[24] == null) {
                    um_a_111(24, 1, false, false);
                }

                requireMenuSprite(9);
                requireMenuSprite(10);
                um_a_111(56, 1, true, true);
                um_a_111(8, 1, true, true);
                requireMenuSprite(57);
                um_a_111(13, 1, false, false);
                requireMenuSprite(29);
                requireMenuSprite(25);

                for (int i = 0; i < um_h_320(); i++) {
                    um_a_111(getDriverSpriteId(i), 1, false, false);
                    um_a_111(getDriverPortraitSpriteId(i), 1, false, false);
                }

                menuSprites[7] = null;
                um_a_111(7, 1, true, true);
                u_i_bc = 0;
                GameEngine.um_a_148("/9");
                return;
            case 4:
                while (u_i_bc < 59 && !u_az_a[u_i_bc]) {
                    u_i_bc++;
                    u_i_bf++;
                }

                if (u_i_bc < 59) {
                    um_a_122(u_i_bc, false);
                    u_i_bc++;
                    u_i_bb--;
                    return;
                }

                u_i_bc = 0;
                return;
            case 5:
                for (int var73 = 0; var73 <= 5; var73++) {
                    AnimatedSprite sprite = menuSprites[57];
                    int var75 = var73;
                    sprite.um_a_82(0, var75, -1);
                }

                GameEngine.closePackStream();
                u_i_bc = 0;
                return;
            case 6:
                while (u_i_bc < 59 && !u_az_a[u_i_bc]) {
                    u_i_bc++;
                    u_i_bf++;
                }

                if (u_i_bc >= 59) {
                    u_i_bc = 0;
                    return;
                }

                int var76 = u_i_bc;
                if (u_i_bc >= 0) {
                    AnimatedSprite sprite2 = menuSprites[var76];
                    int var78;
                    boolean var79 = ((var78 = u_ai_aR[var76]) & 65536) != 0;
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
                        sprite2.um_a_65();
                    }
                }

                u_az_a[u_i_bc] = false;
                u_i_bc++;
                u_i_bb--;
                return;
            case 7:
                int[] ints = AnimatedSprite.um_a_129(4, (int[])menuSprites[9].um_a_69(0));
                menuSprites[9].um_a_128(1, ints);
                menuSprites[9].paletteCount++;
                menuSprites[10].um_a_130(4, (int[])menuSprites[10].um_a_69(0), 1);

                for (int i2 = 0; i2 < um_h_320(); i2++) {
                    int var84;
                    if ((var84 = getDriverPortraitSpriteId(i2)) >= 0) {
                        int[] ints2 = AnimatedSprite.um_a_129(4, (int[])menuSprites[var84].um_a_69(0));
                        menuSprites[var84].um_a_128(1, ints2);
                        menuSprites[var84].paletteCount++;
                    }
                }

                if (menuSprites[4] != null) {
                    um_b_230(4, 0);
                }

                if (menuSprites[7] != null) {
                    menuSprites[7].um_a_85(0, 0, -1, -1);
                    menuSprites[7].um_a_65();
                    return;
                }
                break;
            case 8:
                for (int i3 = 0; i3 < um_h_320(); i3++) {
                    int var87;
                    if ((var87 = getDriverSpriteId(i3)) >= 0) {
                        um_j_338(var87);
                    }
                }
                break;
            case 9:
                return;
            case 10:
                GameEngine.um_a_148("/4");
                return;
            case 11:
                if (u_aoh_c[1] == null) {
                    u_aoh_c[1] = loadSpriteImpl(1, 15, 255, true, true);
                    u_aoh_c[1].um_c_263(0);
                }

                if (u_aoh_c[0] == null) {
                    u_aoh_c[0] = loadSpriteImpl(0, 15, 255, true, true);
                    u_aoh_c[0].um_c_263(0);
                    return;
                }
                break;
            case 12:
                short[] shorts = (short[])GameEngine.um_a_69(3);
                u_aoh_c[1].um_a_211(shorts);
                return;
            case 13:
                GameEngine.closePackStream();
                return;
            case 14:
                um_k_345(5);
                um_k_345(6);
                um_k_345(7);
                um_k_345(19);
                GameEngine.um_a_148("/8");
                return;
            case 15:
                while (u_i_bc < 22 && !u_az_b[u_i_bc]) {
                    u_i_bc++;
                    u_i_bf++;
                }

                if (u_i_bc < 22) {
                    loadSoundEffect(u_i_bc);
                    u_i_bc++;
                    u_i_bb--;
                    return;
                }

                u_i_bc = 0;
                return;
            case 17:
                InGamePromotion.um_a_179(GloftSORA.instance, GameEngine.u_ok_a, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                (u_ai_aU = new int[24])[0] = 0;
                u_ai_aU[1] = 21;
                u_ai_aU[2] = 32;
                u_ai_aU[3] = 23;
                u_ai_aU[4] = 24;
                u_ai_aU[5] = 25;
                u_ai_aU[16] = 0;
                u_ai_aU[18] = 25;
                u_ai_aU[19] = 26;
                u_ai_aU[10] = 23;
                u_ai_aU[12] = 24;
                u_ai_aU[11] = 25;
                return;
        }
    }

    private static int um_h_320() {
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

    private static void um_K_33(int var0) {
        if (u_ai_b == null) {
            u_ai_b = new int[10];
        }

        u_i_fc = GameEngine.FIXED_ONE;
        GameEngine.um_a_148("/13");
        GameEngine.um_w_389(var0);
        u_ai_av = new int[14];
        GameEngine.skipPackBytes(144);
        u_ai_av[5] = readRgbColor();
        u_ai_av[6] = readRgbColor();
        readRgbColor();
        u_ai_av[7] = readRgbColor();
        u_ai_av[8] = readRgbColor();
        u_ai_av[9] = readRgbColor();
        u_ai_av[10] = readRgbColor();
        u_i_ef = GameEngine.readShortLE();
        int var1;
        u_as_l = new short[var1 = GameEngine.readByte() & 0xFF];

        for (int var2 = 0; var2 < var1; var2++) {
            u_as_l[var2] = (short)GameEngine.readByte();
        }

        u_ai_av[2] = GameEngine.readShortLE();
        u_ai_av[3] = GameEngine.readShortLE();
        u_ai_av[4] = GameEngine.readShortLE();
        roadHalfWidth = GameEngine.readShortLE();
        shoulderWidth = GameEngine.readShortLE();
        laneDivisions = (byte)(((byte)GameEngine.readByte() & 240) >> 4);
        laneWidth = (roadHalfWidth << 1) / laneDivisions;
        readRgbColor();
        maybeOverlayColor = readRgbColor();
        u_ai_av[11] = readRgbColor();
        u_ai_av[12] = readRgbColor();
        if ((u_i_eB = GameEngine.readByte() & 0xFF) != 0) {
            for (int var3 = 0; var3 < u_i_eB; var3++) {
                GameEngine.skipPackBytes(4);
            }
        }

        GameEngine.readByte();
        GameEngine.readByte();
        GameEngine.readByte();
        u_i_eZ = GameEngine.readByte() & 0xFF;
        u_i_fa = GameEngine.readByte() & 0xFF;
        weatherIntensity = GameEngine.randomRange(u_i_eZ, u_i_fa);
        u_i_fb = u_i_fb + GameEngine.randomRange(2, 5);
        u_ai_av[13] = GameEngine.readByte() & 0xFF;
        if ((u_i_ei = GameEngine.readShortLE()) > 0) {
            u_ai_aK = new int[u_i_ei];
            u_aaas_b = new short[u_i_ei][][];
            u_aas_f = new short[u_i_ei][];

            for (int var4 = 0; var4 < u_i_ei; var4++) {
                if ((var1 = GameEngine.readByte() & 0xFF) > 0) {
                    u_aas_f[var4] = new short[var1 << 1];

                    for (int var5 = 0; var5 < u_aas_f[var4].length; var5++) {
                        u_aas_f[var4][var5] = (short)GameEngine.readShortLE();
                    }
                }

                u_ai_aK[var4] = GameEngine.readByte() & 0xFF;
                u_aaas_b[var4] = new short[u_ai_aK[var4]][];
                int var6 = 0;

                for (int var7 = 0; var7 < u_ai_aK[var4]; var7++) {
                    byte var8;
                    if ((var8 = (byte)GameEngine.readByte()) == 0) {
                        u_aaas_b[var4][var7] = new short[4];
                        u_aaas_b[var4][var7][0] = var8;
                        u_aaas_b[var4][var7][1] = (short)(GameEngine.readByte() & 0xFF);
                        u_aaas_b[var4][var7][2] = (short)(GameEngine.readByte() & 0xFF);
                        u_aaas_b[var4][var7][3] = (short)(GameEngine.readByte() & 0xFF);
                        var6 = (u_aaas_b[var4][var7][1] << 16) + (u_aaas_b[var4][var7][2] << 8) + u_aaas_b[var4][var7][3];
                    } else if (var8 == 1) {
                        u_aaas_b[var4][var7] = new short[9];
                        u_aaas_b[var4][var7][0] = var8;
                        u_aaas_b[var4][var7][2] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][3] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][4] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][5] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][6] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][7] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][8] = (short)GameEngine.readShortLE();
                    } else if (var8 == 2) {
                        u_aaas_b[var4][var7] = new short[12];
                        u_aaas_b[var4][var7][0] = var8;
                        u_aaas_b[var4][var7][2] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][3] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][4] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][5] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][6] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][7] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][8] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][9] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][10] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][11] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][1] = (short)GameEngine.readShortLE();
                        if ((u_aaas_b[var4][var7][1] & 4096) != 0) {
                            markSpriteForRaceEx(var6 & 0xFF, false, true);
                        }
                    } else if (var8 == 3) {
                        u_aaas_b[var4][var7] = new short[9];
                        u_aaas_b[var4][var7][0] = var8;
                        u_aaas_b[var4][var7][2] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][3] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][4] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][5] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][6] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][7] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][8] = (short)GameEngine.readShortLE();
                    } else if (var8 == 6) {
                        u_aaas_b[var4][var7] = new short[12];
                        u_aaas_b[var4][var7][0] = var8;
                        u_aaas_b[var4][var7][8] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][2] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][3] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][4] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][5] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][6] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][7] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][9] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][1] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][10] = (short)GameEngine.readShortLE();
                        u_aaas_b[var4][var7][11] = (short)GameEngine.readShortLE();
                        int var9 = u_aaas_b[var4][var7][8] & 255;
                        boolean var10 = u_aaas_b[var4][var7][10] > 0;
                        markSpriteForRaceEx(var9, var10, false);
                    }
                }
            }
        }

        if ((u_i_ej = GameEngine.readShortLE()) > 0) {
            u_ai_aL = new int[u_i_ej];
            u_ab_o = new byte[u_i_ej];
            u_aai_y = new int[u_i_ej][2];

            for (int var11 = 0; var11 < u_i_ej; var11++) {
                u_ai_aL[var11] = GameEngine.readShortLE();
                u_ab_o[var11] = (byte)GameEngine.readByte();

                for (int var12 = 0; var12 < 2; var12++) {
                    u_aai_y[var11][var12] = readRgbColor();
                }
            }
        }

        if ((u_i_ek = GameEngine.readByte() & 0xFF) > 0) {
            u_ai_aM = new int[u_i_ek * 13];

            for (int var13 = 0; var13 < u_i_ek; var13++) {
                u_ai_aM[var13 * 13] = readRgbColor();
                u_ai_aM[var13 * 13 + 1] = readRgbColor();
                u_ai_aM[var13 * 13 + 2] = readRgbColor();
                u_ai_aM[var13 * 13 + 5] = GameEngine.readByte() & 0xFF;
                u_ai_aM[var13 * 13 + 6] = GameEngine.readByte() & 0xFF;
                u_ai_aM[var13 * 13 + 7] = GameEngine.readShortLE();
                u_ai_aM[var13 * 13 + 8] = GameEngine.readByte() & 0xFF;
                u_ai_aM[var13 * 13 + 9] = GameEngine.readByte() & 0xFF;
                u_ai_aM[var13 * 13 + 10] = GameEngine.readByte() & 0xFF;
                u_ai_aM[var13 * 13 + 11] = GameEngine.readByte() & 0xFF;
                u_ai_aM[var13 * 13 + 12] = GameEngine.readByte() & 0xFF;
            }
        }

        if ((u_i_el = GameEngine.readShortLE()) > 0) {
            u_ab_p = new byte[u_i_el];
            u_as_n = new short[u_i_el];

            for (int var14 = 0; var14 < u_i_el; var14++) {
                u_ab_p[var14] = (byte)GameEngine.readByte();
                u_as_n[var14] = (short)GameEngine.readShortLE();
            }
        }

        segmentCount = GameEngine.readShortLE();
        objectSlotsPerSegment = GameEngine.readByte() & 0xFF;
        u_ai_av[0] = readSignedByte();
        u_i_ev = readSignedShort();
        u_i_et = -1;
        u_ai_aS = new int[3];

        for (int var15 = 0; var15 < u_ai_aS.length; var15++) {
            u_ai_aS[var15] = milliToFixed((GameEngine.readByte() & 0xFF) * 1000);
        }

        segmentCurve = new int[segmentCount];
        segmentSlope = new int[segmentCount];
        segmentRoadFlags = new byte[segmentCount];

        for (int var16 = 0; var16 < segmentCount; var16++) {
            if ((var1 = GameEngine.readByte()) > 127) {
                var1 -= 256;
            }

            segmentCurve[var16] = var1 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            int var17;
            if ((var17 = (var1 = GameEngine.readShortLE()) >> 7 & 31) > 15) {
                var17 -= 32;
            }

            segmentSlope[var16] = GameEngine.fixedToInt(var17 * GameEngine.ANGLE_FULL_CIRCLE / 360 * u_i_fc);
            var17 = var1 & 127;
            segmentRoadFlags[var16] = (byte)var17;
        }

        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readByte();
        if ((var1 = readSignedShort()) > 0) {
            u_as_k = new short[var1];

            for (int i = 0; i < var1; u_as_k[i++] = (short)readSignedShort()) {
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

        u_ai_aN = new int[segmentCount];
        u_ai_aO = new int[segmentCount];

        for (int var21 = 0; var21 < segmentCount; var21++) {
            u_ai_aN[var21] = GameEngine.readByte() & 0xFF;
            u_ai_aO[var21] = GameEngine.readByte() & 0xFF;
        }

        u_i_ar = GameEngine.readShortLE();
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

        if ((var1 = GameEngine.readShortLE()) > 0) {
            for (int var24 = 0; var24 < var1; var24++) {
                GameEngine.readByte();
            }
        }

        segmentRoadsideImage = new byte[segmentCount << 1];

        for (int var25 = 0; var25 < segmentCount; var25++) {
            segmentRoadsideImage[var25 << 1] = (byte)GameEngine.readByte();
            segmentRoadsideImage[(var25 << 1) + 1] = (byte)GameEngine.readByte();
        }

        u_as_b = new short[var1 = segmentCount * objectSlotsPerSegment];

        for (int var26 = 0; var26 < var1; var26++) {
            u_as_b[var26] = (short)GameEngine.readShortLE();
        }

        u_ab_c = new byte[segmentCount];
        u_ab_d = new byte[segmentCount];
        u_ai_n = new int[segmentCount];
        u_ab_q = new byte[segmentCount];

        for (int var27 = 0; var27 < segmentCount; var27++) {
            u_ab_q[var27] = (byte)GameEngine.readByte();
        }

        u_ab_r = new byte[segmentCount];

        for (int var28 = 0; var28 < segmentCount; var28++) {
            u_ab_r[var28] = (byte)GameEngine.readByte();
        }

        int var29;
        if ((var29 = GameEngine.readByte() & 0xFF) > 0) {
            introCameraPaths = new short[var29][];

            for (int var30 = 0; var30 < var29; var30++) {
                introCameraPaths[var30] = new short[(GameEngine.readByte() & 0xFF) << 2];

                for (int var31 = 0; var31 < introCameraPaths[var30].length; var31++) {
                    introCameraPaths[var30][var31] = (short)readSignedShort();
                }
            }
        }

        if ((var1 = GameEngine.readShortLE()) > 0) {
            if (isTutorialRace) {
                u_as_o = new short[var1 * 3];

                for (int var32 = 0; var32 < var1; var32++) {
                    var29 = var32 * 3;
                    u_as_o[var29] = (short)GameEngine.readShortLE();
                    u_as_o[var29 + 1] = (short)(GameEngine.readByte() & 0xFF);
                    u_as_o[var29 + 2] = (short)(GameEngine.readByte() & 0xFF);
                }
            } else {
                GameEngine.skipPackBytes(var1 << 2);
            }
        } else {
            isTutorialRace = false;
        }

        u_i_em = readSignedByte();
        u_i_en = GameEngine.readByte() & 0xFF;
        u_i_eq = u_i_eo = readSignedShort();
        if ((var1 = readSignedShort()) > 0) {
            maybeBranchTableA = new int[var1 << 2];

            for (byte var33 = 0; var33 < var1; var33 += 4) {
                maybeBranchTableA[var33] = readSignedShort();
                maybeBranchTableA[var33 + 1] = readSignedShort();
                maybeBranchTableA[var33 + 2] = readSignedShort();
                maybeBranchTableA[var33 + 3] = readSignedShort();
            }
        }

        if ((var1 = readSignedShort()) > 0) {
            maybeBranchTableB = new int[var1 << 2];

            for (byte var34 = 0; var34 < var1; var34 += 4) {
                maybeBranchTableB[var34] = readSignedShort();
                maybeBranchTableB[var34 + 1] = readSignedShort();
                maybeBranchTableB[var34 + 2] = readSignedShort();
                maybeBranchTableB[var34 + 3] = readSignedShort();
            }
        }

        GameEngine.closePackStream();
    }

    public static int um_j_337(int var0) {
        int var1;
        return ((var1 = segmentSlope[var0]) << DeviceConfig.fixedPointShift) / u_i_fc;
    }

    private static void convertBackgroundToPixels(int var0) {
        if (u_aimage_c[var0] != null) {
            u_i_cr = u_aimage_c[var0].getWidth();
            u_i_cs = u_aimage_c[var0].getHeight();
            u_aai_k[var0] = new int[u_i_cr * u_i_cs];
            getImageRgb(u_aimage_c[var0], u_aai_k[var0], 0, u_i_cr, 0, 0, u_i_cr, u_i_cs);

            for (int var1 = 0; var1 < u_aai_k[var0].length; var1++) {
                if ((u_aai_k[var0][var1] & 16777215) == 16711935) {
                    u_aai_k[var0][var1] = u_aai_k[var0][var1] & 16777215;
                }
            }

            u_aimage_c[var0] = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }
    }

    private static void initRecordTables() {
        u_ai_s = new int[eventsByType[1].length * 3];
        u_ai_t = new int[eventsByType[4].length];
        u_ai_u = new int[eventsByType[5].length];

        for (int var0 = 0; var0 < eventsByType[1].length; var0++) {
            for (int var1 = 0; var1 < 3; var1++) {
                u_ai_s[var0 * 3 + var1] = eventParams[eventsByType[1][var0][0]][eventsByType[1][var0][1]][var1 + 1];
            }
        }

        for (int var2 = 0; var2 < eventsByType[4].length; var2++) {
            u_ai_t[var2] = eventParams[eventsByType[4][var2][0]][eventsByType[4][var2][1]][1];
        }

        for (int var3 = 0; var3 < eventsByType[5].length; var3++) {
            u_ai_u[var3] = eventParams[eventsByType[5][var3][0]][eventsByType[5][var3][1]][1];
        }
    }

    private static void setPopupTitle(int var0) {
        um_g_318(var0, -1);
    }

    private static void um_g_318(int var0, int var1) {
        u_i_ct = var0;
        u_i_cu = var1;
    }

    private static void drawPopupHeadline(int var0, int var1) {
        if (u_i_ct >= 0) {
            int[] ints = new int[4];
            menuSprites[3].um_a_112(u_i_cv, 1, ints, 0);
            u_aoh_c[1].um_d_283(1);
            AnimatedSprite sprite = u_aoh_c[1];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_225(u_i_ct);
            int var6 = var0 + ints[0];
            int var7 = var1 + ints[1];
            int var8 = var6;
            String text2 = text;
            Graphics g = graphics;
            sprite.um_a_171(g, text2, var8, var7, 17, true);
        }
    }

    private static void drawPopupFrame(int var0, int var1) {
        int[] ints = new int[4];
        menuSprites[3].um_a_112(u_i_cv, 0, ints, 0);
        AnimatedSprite sprite = menuSprites[3];
        int var4 = u_i_cv;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_168(graphics, var4, var0, var1, 0, 0, 0);
        GameEngine.um_d_283(Integer.MIN_VALUE);
        GameEngine.fillRectTranslucent(GameEngine.graphics, var0 + ints[0], var1 + ints[1], ints[2], ints[3]);
    }

    private static void drawPopup(int var0, int var1, int var2) {
        drawPopupFrame(var1, var2);
        drawPopupHeadline(var1, var2);
        boolean var3 = u_ai_ad == u_ai_B || u_ai_ad == u_ai_C;
        int[] ints = new int[4];
        menuSprites[3].um_a_112(u_i_cv, 0, ints, 0);
        int length = u_ai_ad.length;
        int var6 = ints[3] / length;
        int var7 = ints[2];
        int var8 = var1;
        var1 += ints[0];
        var2 += ints[1];
        menuSprites[3].um_a_112(u_i_cv, 1, ints, 0);

        for (int var9 = 0; var9 < length; var9++) {
            u_aoh_c[0].um_d_283(1);
            if (var9 == var0) {
                if (!var3) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var2 + var9 * var6 + (var6 >> 1) + 1, var7 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var7 / 2, var2 + var9 * var6 + (var6 >> 1) + 1, var7 / 2, 6, -16777216, 16711680, 4);
                }

                u_aoh_c[0].um_d_283(2);
                if (var3) {
                    AnimatedSprite sprite = menuSprites[6];
                    int var11 = var1 + 25;
                    int var12 = var2 + var9 * var6 + 15;
                    int var13 = var11;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_169(graphics, 1, 0, var13, var12, 0, 0, 0);
                }
            }

            if (gameState == 33) {
                String text = "";
                if (u_ai_ad.length == 5 && var9 == 1) {
                    text = GameEngine.um_b_225(u_z_r ? 57 : 58);
                } else if (u_ai_ad.length == 6 && var9 == 2) {
                    text = GameEngine.um_b_225(u_z_r ? 57 : 58);
                }

                AnimatedSprite sprite2 = u_aoh_c[0];
                Graphics graphics2 = GameEngine.graphics;
                String text2 = GameEngine.um_b_225(u_ai_ad[var9]) + text;
                int var19 = var8 + ints[0];
                int var20 = var2 + var9 * var6 + (var6 >> 1);
                int var21 = var19;
                String text3 = text2;
                Graphics g = graphics2;
                sprite2.um_a_171(g, text3, var21, var20, 3, true);
            } else {
                AnimatedSprite sprite3 = u_aoh_c[0];
                Graphics graphics3 = GameEngine.graphics;
                String text4 = GameEngine.um_b_225(u_ai_ad[var9]);
                int var27 = var8 + ints[0];
                int var28 = var2 + var9 * var6 + (var6 >> 1);
                int var29 = var27;
                String text5 = text4;
                Graphics g2 = graphics3;
                sprite3.um_a_171(g2, text5, var29, var28, 3, true);
            }
        }
    }

    private static void um_O_41() {
        u_z_J = false;
        um_q_372(0);
        int var0 = u_z_W ? 6 : 7;
        boolean var1 = false;
        int var2 = var0;
        boolean var3 = false;
        um_a_109(0, var2, var1, 0);
        um_c_266(-1, -1);
        um_u_382();
        (u_os_a = new SoundManager(menuSprites[14], RaceHudLayout.u_i_g, RaceHudLayout.u_i_h)).um_a_79(0, 1);
        u_i_cx = 0;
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
        var0 = var0 == 2 ? u_ai_aN[var1] : u_ai_aO[var1];
        return u_ai_aM[var0 * 13 + var2];
    }

    static RaceEntity um_b_226(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].racerId) {
                return racers[var1];
            }
        }

        return null;
    }

    private static RaceEntity um_d_282(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].characterType) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void um_N_40(int var0) {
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
        playerRacer.um_c_263(var1);
        int var3 = playerRacer.lap - 1 < 0 ? 0 : (playerRacer.lap - 1) * segmentCount + playerRacer.segmentIndex;
        int var4 = u_i_eF;
        if (var3 <= 20) {
            u_i_eF = 0;
        } else if (var3 <= totalSegments / 3) {
            u_i_eF = 1;
        } else if (var3 <= (totalSegments << 1) / 3) {
            u_i_eF = 2;
        } else {
            u_i_eF = 3;
        }

        if (u_i_eF != var4) {
            u_j_d = -1L;
        }

        if (u_i_eF != 0) {
            for (int var5 = 0; var5 < racers.length - 1; var5++) {
                RaceEntity racer;
                if ((racer = racers[var5]) != playerRacer) {
                    if (racer.aiPaceMode == 2 && racer.racePosition > playerRacer.racePosition) {
                        racer.um_e_298(4);
                    }

                    if (racer.aiPaceMode == 3 && racer.racePosition < playerRacer.racePosition) {
                        racer.um_e_298(4);
                    }
                }
            }
        }

        label275: {
            switch (u_i_eF) {
                case 0:
                    if (u_j_d < 0L) {
                        u_j_d = GameEngine.u_i_e2;
                        u_i_eG = playerRacer.racePosition;
                        um_R_48(1);
                    } else if (GameEngine.u_i_e2 - u_j_d > 3500L) {
                        u_i_eG = playerRacer.racePosition;
                        u_j_d = GameEngine.u_i_e2;
                    }
                    break label275;
                case 1:
                    if (u_j_d >= 0L) {
                        if (GameEngine.u_i_e2 - u_j_d > 3500L) {
                            if (playerRacer.racePosition >= u_i_eG && playerRacer.racePosition != 0) {
                                if (playerRacer.racePosition > u_i_eG || playerRacer.racePosition == racers.length - 1) {
                                    assignSlowDownToRacerAhead();
                                }
                            } else {
                                assignCatchUpToRacerBehind();
                            }

                            u_i_eG = playerRacer.racePosition;
                            u_j_d = GameEngine.u_i_e2;
                        }
                        break label275;
                    }

                    u_i_eG = playerRacer.racePosition;
                    u_j_d = GameEngine.u_i_e2;
                    break;
                case 2:
                    if (u_j_d < 0L) {
                        u_j_d = GameEngine.u_i_e2;
                        u_i_eG = playerRacer.racePosition;
                    } else if (GameEngine.u_i_e2 - u_j_d > 2500L) {
                        if (playerRacer.racePosition >= u_i_eG && playerRacer.racePosition != 0) {
                            assignSlowDownToRacerAhead();
                        } else {
                            assignCatchUpToRacerBehind();
                        }

                        u_i_eG = playerRacer.racePosition;
                        u_j_d = GameEngine.u_i_e2;
                    }
                    break label275;
                case 3:
                    if (u_j_d >= 0L) {
                        if (GameEngine.u_i_e2 - u_j_d > 1500L) {
                            if (playerRacer.racePosition == racers.length - 1) {
                                assignSlowDownToRacerAhead();
                                break label275;
                            }
                            break;
                        }
                    } else {
                        u_j_d = GameEngine.u_i_e2;
                        u_i_eG = playerRacer.racePosition;
                    }
                default:
                    break label275;
            }

            um_R_48(4);
        }

        for (int var7 = 0; var7 < racers.length; var7++) {
            if (racers[var7] != playerRacer) {
                racers[var7].um_c_263(var1);
            }
        }

        RaceEffects.maybeSpawnTimedEvent();
        RaceEntity[] itemProjectiles2 = itemProjectiles;

        for (int var9 = 0; var9 < itemProjectiles2.length; var9++) {
            if (itemProjectiles2[var9].isActive) {
                itemProjectiles2[var9].um_d_283(var1);
                if (itemProjectiles2[var9].u_i_L != 11) {
                    itemProjectiles2[var9].um_a_73(var1);
                }
            }
        }

        itemProjectiles2 = itemProjectiles;

        for (int var10 = 0; var10 < itemProjectiles2.length; var10++) {
            if (itemProjectiles2[var10].isActive && itemProjectiles2[var10].u_i_A == 0) {
                if (itemProjectiles2[var10].u_i_L != 11) {
                    itemProjectiles2[var10].um_a_188(false);
                }

                for (int var11 = 0; var11 < racers.length; var11++) {
                    RaceEntity racer2 = itemProjectiles2[var10];
                    RaceEntity racer3 = racers[var11];
                    if (Math.abs(racer2.segmentIndex - racer3.segmentIndex) <= 1 && itemProjectiles2[var10].u_i_Y != racers[var11].racerId) {
                        var3 = racers[var11].hitboxWidths[5] + itemProjectiles2[var10].hitboxWidths[5];
                        var4 = Math.abs(var4 = itemProjectiles2[var10].lateralPosition - racers[var11].lateralPosition);
                        if (itemProjectiles2[var10].u_i_L == 3
                            && itemProjectiles2[var10].projectileTargetId == racers[var11].racerId
                            && (var4 < var3 || itemProjectiles2[var10].projectileDirection != 0)) {
                            if (itemProjectiles2[var10].projectileDirection != 0) {
                                playerRacer.u_i_J = 100 << DeviceConfig.fixedPointShift;
                            }

                            if (itemProjectiles2[var10].u_i_Y == playerRacer.racerId) {
                                um_a_109(0, 10, false, 0);
                            }

                            if (selectedEventCategory == 6) {
                                if (tutorialStep == 5 || tutorialStep == 6) {
                                    racers[var11].applyHit(16384, 0, null);
                                    racers[var11].u_om_e.um_a_85(32, 0, 4200, 1);
                                    if (!racers[var11].u_z_j) {
                                        racers[var11].u_z_j = true;
                                        racers[var11].heightAboveGround = 0;
                                        racers[var11].u_i_as = 6;
                                    }

                                    if (tutorialStep == 5 && itemProjectiles2[var10].projectileDirection == 0
                                        || tutorialStep == 6 && itemProjectiles2[var10].projectileDirection != 0) {
                                        isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                    }
                                }
                            } else if (racers[var11].powerState != 1 && racers[var11].powerState != 32 && racers[var11].powerState != 4) {
                                racers[var11].applyHit(16384, 0, null);
                                racers[var11].u_om_e.um_a_85(32, 0, 4200, 1);
                                if (!racers[var11].u_z_j) {
                                    racers[var11].u_z_j = true;
                                    racers[var11].heightAboveGround = 0;
                                    racers[var11].u_i_as = 6;
                                }
                            }

                            itemProjectiles2[var10].deactivate();
                            break;
                        }

                        if ((itemProjectiles2[var10].u_i_L == 6 || itemProjectiles2[var10].u_i_L == 0) && var4 < var3) {
                            if (racers[var11].powerState != 1 && racers[var11].powerState != 32 && racers[var11].powerState != 4) {
                                if (racers[var11].trailingItemKind != -1) {
                                    racers[var11].consumeTrailingItem(true);
                                } else {
                                    racers[var11].applyHit(16384, 0, null);
                                    if (!racers[var11].u_z_j) {
                                        racers[var11].u_z_j = true;
                                        racers[var11].heightAboveGround = 0;
                                        racers[var11].u_i_as = 6;
                                    }
                                }

                                if (itemProjectiles2[var10].u_i_Y == playerRacer.racerId) {
                                    um_a_109(0, 10, false, 0);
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

        um_P_43();
        um_T_52(var0);
    }

    private static void um_P_43() {
        u_i_ep = (
                u_i_ep = GameEngine.fixedToInt(
                    ((backgroundYawAccum = backgroundYawAccum + (previousCameraYaw - cameraYaw)) * 360 >> DeviceConfig.angleShift) % 360 * u_i_es
                )
            )
            % u_i_er;
        u_i_eu = GameEngine.fixedToInt(GameEngine.fixedMultiply(backgroundYawAccum, u_i_ez));
        u_i_eu = Math.max(0, Math.min(DeviceConfig.screenWidth - u_i_ey, u_i_eu));
        if (u_i_C % 5 == 0) {
            u_i_ex++;
        }

        if (u_i_ex == u_i_ey) {
            u_i_ex = 0;
        }

        u_i_ew = u_i_eu + u_i_ex;
        int var0 = 0 >> DeviceConfig.angleShift >> 1;
        u_i_eq = u_i_eo + (var0 >> 1);
        if (u_i_eu > 0) {
            while (u_i_eu > 0) {
                u_i_eu = u_i_eu - u_i_ey;
            }
        } else if (u_i_eu < -u_i_ey) {
            while (u_i_eu < -u_i_ey) {
                u_i_eu = u_i_eu + u_i_ey;
            }
        }

        if (u_i_ew > 0) {
            while (u_i_ew > 0) {
                u_i_ew = u_i_ew - u_i_ey;
            }
        } else if (u_i_ew < -u_i_ey) {
            while (u_i_ew < -u_i_ey) {
                u_i_ew = u_i_ew + u_i_ey;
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

    static int um_b_232(int var0, int var1, int var2) {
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
        if (u_ai_s[u_as_a[12] * 3] == 0) {
            for (int var2 = 0; var2 < 3; var2++) {
                u_ai_s[u_as_a[12] * 3 + var2] = var1;
            }
        } else {
            int var3 = 2;

            for (int var4 = 0; var4 < 2 - var0; var4++) {
                u_ai_s[u_as_a[12] * 3 + var3] = u_ai_s[u_as_a[12] * 3 + var3 - 1];
                var3--;
            }

            u_ai_s[u_as_a[12] * 3 + var3] = var1;
        }
    }

    private static void um_k_347(int var0, int var1) {
        stopAndGoLightFrame = var0;
        stopAndGoPhaseTimer = var1;
    }

    private static void um_R_47() {
        selectedEventCategory = 6;
        um_U_53();
        raceTrackSlot[0] = 0;
        raceTrackIndex[0] = 0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        raceModeNames[0] = GameEngine.um_b_225(157);
        byte var0 = 0;
        raceModeHints[0] = GameEngine.um_b_225(177 + raceEventType[var0]);
        isTutorialRace = true;
        raceThumbnailFrame[0] = (byte)um_F_17(0);
        raceSecondaryImageFrame[0] = (byte)um_G_20(0);
        var0 = 0;
        int[][] ints = eventParams[raceTrackIndex[var0]];
        var0 = 0;
        raceEventType[0] = (byte)ints[raceVariantIndex[var0]][0];
        raceTrackNames[0] = GameEngine.um_b_225(59);
        u_i_bL = 0;
        u_i_bt = 0;
        u_str_f = GameEngine.um_b_225(getDriverNameTextId(u_i_bL));
        GameEngine.um_b_225(174);
        tutorialStep = 0;
        isFireHeldAtStart = 0;
        tutorialRingBase = 0;
        u_str_g = GameEngine.um_b_225(263 + GameEngine.randomRange(0, 7));
    }

    private static void drawTutorialOverlay() {
        if (tutorialStep <= 9) {
            if (gameState == 42 || gameState == 41) {
                if (gameState != 41 || isFireHeldAtStart == -1) {
                    GameEngine.um_d_283(-1157627904);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, TutorialMessageLayout.BAR_WIDTH, 125);
                    if (isFireHeldAtStart > 0 && tutorialStep < 9) {
                        u_aoh_c[1].um_d_283(2);
                        if (isFireHeldAtStart % 3 >= 1) {
                            AnimatedSprite sprite = u_aoh_c[1];
                            Graphics graphics = GameEngine.graphics;
                            String text = GameEngine.um_b_225(80);
                            int var3 = TutorialMessageLayout.DONE_TEXT_X;
                            String text2 = text;
                            Graphics g = graphics;
                            sprite.um_a_171(g, text2, var3, 122, 33, true);
                        }
                    } else if (gameState == 41 && isFireHeldAtStart == -1) {
                        u_aoh_c[1].um_d_283(1);
                        short[] shorts = u_aoh_c[1].um_a_153(GameEngine.um_b_225(79), TutorialMessageLayout.MESSAGE_WRAP_WIDTH);
                        AnimatedSprite sprite2 = u_aoh_c[1];
                        Graphics graphics2 = GameEngine.graphics;
                        String text3 = GameEngine.um_b_225(79);
                        int var10 = TutorialMessageLayout.MESSAGE_X;
                        short[] shorts2 = shorts;
                        String text4 = text3;
                        Graphics g2 = graphics2;
                        sprite2.um_a_172(g2, text4, shorts2, var10, 5, 0, -1, 17, -1);
                        sprite2 = u_aoh_c[1];
                        graphics2 = GameEngine.graphics;
                        text3 = GameEngine.um_b_225(50);
                        int var14 = TutorialMessageLayout.DONE_TEXT_X;
                        text4 = text3;
                        g2 = graphics2;
                        sprite2.um_a_171(g2, text4, var14, 122, 33, true);
                        if (GameEngine.getJustPressedKey() == 17) {
                            um_a_79(4, 17);
                            pushOrRewindToState(4);
                        }
                    }

                    if (gameState == 42) {
                        if (tutorialStep >= 0 && tutorialStep <= 3 || tutorialStep == 5 || tutorialStep == 6) {
                            int var15 = -1;
                            int var16 = -1;
                            switch (tutorialStep) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                    var16 = 0 + tutorialStep;
                                    var15 = 7 + tutorialStep;
                                case 4:
                                default:
                                    break;
                                case 5:
                                    var16 = 4;
                                    var15 = 11;
                                    break;
                                case 6:
                                    var16 = 5;
                                    var15 = 12;
                            }

                            int var17 = (((u_i_av >> 4 & 1) == 0) ? 1 : 0);
                            if (var16 >= 0 && var15 >= 0) {
                                AnimatedSprite sprite3 = menuSprites[12];
                                int screenCenterX2 = screenCenterX;
                                int var20 = var16;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite3.um_a_168(graphics3, var20, screenCenterX2, 157, 0, 0, 0);
                                if (((var17) != 0)) {
                                    sprite3 = menuSprites[12];
                                    int screenCenterX3 = screenCenterX;
                                    var17 = var15;
                                    Graphics graphics4 = GameEngine.graphics;
                                    sprite3.um_a_168(graphics4, var17, screenCenterX3, 157, 0, 0, 0);
                                }
                            }
                        }

                        if (tutorialStep == 4) {
                            RaceEffects.sharedAnimatorA.um_b_235(220, 100, 2048, 0);
                        } else if (tutorialStep == 7) {
                            RaceEffects.sharedAnimatorB.um_b_235(220, 120, 2048, 0);
                            u_aoh_c[1].um_d_283(2);
                            if (playerRacer.ringCount < 10) {
                                AnimatedSprite sprite4 = u_aoh_c[1];
                                String text5 = "X" + playerRacer.ringCount;
                                int var26 = TutorialMessageLayout.DONE_TEXT_X;
                                String text6 = text5;
                                Graphics graphics5 = GameEngine.graphics;
                                sprite4.um_a_171(graphics5, text6, var26, 122, 33, true);
                            }
                        } else if (tutorialStep == 5 || tutorialStep == 6) {
                            AnimatedSprite sprite5 = menuSprites[25];
                            Graphics graphics6 = GameEngine.graphics;
                            sprite5.um_a_168(graphics6, 18, 195, 55, 0, 0, 0);
                            sprite5 = menuSprites[25];
                            graphics6 = GameEngine.graphics;
                            sprite5.um_a_168(graphics6, 3, 195, 55, 0, 0, 0);
                        } else if (tutorialStep == 8) {
                            AnimatedSprite sprite6 = menuSprites[11];
                            Graphics graphics7 = GameEngine.graphics;
                            sprite6.um_a_168(graphics7, 8, 220, 100, 0, 0, 0);
                        }

                        u_aoh_c[1].um_d_283(1);
                        short[] shorts3 = u_aoh_c[1].um_a_153(GameEngine.um_b_225(69 + tutorialStep), TutorialMessageLayout.MESSAGE_WRAP_WIDTH);
                        AnimatedSprite sprite7 = u_aoh_c[1];
                        Graphics graphics8 = GameEngine.graphics;
                        String text7 = GameEngine.um_b_225(69 + tutorialStep);
                        int var37 = TutorialMessageLayout.MESSAGE_X;
                        short[] shorts4 = shorts3;
                        String text8 = text7;
                        Graphics g3 = graphics8;
                        sprite7.um_a_172(g3, text8, shorts4, var37, 5, 0, -1, 17, -1);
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

        um_O_42(0);
        um_P_44(0);
    }

    private static boolean isCupCompleted(int var0, int var1) {
        return (completedCupFlags & 1 << var1 * u_ai_M.length + var0) != 0;
    }

    private static void um_l_353(int var0, int var1) {
        newCupFlags = newCupFlags | 1 << var0 + var1 * u_ai_M.length;
    }

    private static boolean hasAnyNewCup() {
        return newCupFlags != 0;
    }

    private static void um_m_358(int var0, int var1) {
        unlockedCupFlags = unlockedCupFlags | 1 << var0 + var1 * u_ai_M.length;
    }

    private static boolean um_d_287(int var0, int var1) {
        return (unlockedCupFlags & 1 << var0 + var1 * u_ai_M.length) != 0;
    }

    private static void um_O_42(int var0) {
        unlockedDriverFlags |= 1 << var0;
    }

    private static boolean um_h_324(int var0) {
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

    private static boolean um_i_332(int var0) {
        return (unlockedDriverFlags & 1 << var0) != 0;
    }

    private static void um_P_44(int var0) {
        unlockedTrackFlags |= 1 << var0;
    }

    private static boolean um_j_339(int var0) {
        return (unlockedTrackFlags & 1 << var0) != 0;
    }

    private static void um_Q_46(int var0) {
        unlockedClassFlags |= 1 << var0;
    }

    private static boolean um_k_346(int var0) {
        return (unlockedClassFlags & 1 << var0) != 0;
    }

    private static void um_U_53() {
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

    static int um_n_360(int var0) {
        return raceTrackIndex[var0];
    }

    static int um_o_364(int var0) {
        return raceVariantIndex[var0];
    }

    static int um_p_368(int var0) {
        return raceEventType[var0];
    }

    private static void um_R_48(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            racers[var1].um_e_298(var0);
        }
    }

    private static void assignCatchUpToRacerBehind() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankBehind());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankBehind())
        ) {
            if (racer.aiPaceMode != 3 && racer.um_a_180(playerRacer) <= -8192) {
                racer.um_e_298(3);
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
                racer.um_e_298(2);
                return;
            }
        }
    }

    private static void um_X_59() {
        if (GameEngine.isKeyJustReleased(debugCodeKeys[debugCodeProgress])) {
            debugCodeProgress++;
        } else if (GameEngine.getJustReleasedKey() != -1) {
            debugCodeProgress = 0;
        }

        if (GameEngine.isKeyJustReleased(17) && debugToggle) {
            um_t_379();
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

    private static boolean um_c_259() {
        if (GameEngine.isKeyJustReleased(cheatCodeKeys[cheatCodeProgress])) {
            cheatCodeProgress++;
        } else if (GameEngine.getJustReleasedKey() != -1) {
            cheatCodeProgress = 0;
        }

        if (GameEngine.isKeyJustReleased(17)) {
            um_t_379();
        }

        if (cheatCodeProgress == cheatCodeKeys.length) {
            cheatCodeProgress = 0;
            areCheatsEnabled = !areCheatsEnabled;
            isInstantFinishArmed = false;
            isInstantFinishLocked = false;
            if (areCheatsEnabled) {
                for (int i = 0; i < um_h_320(); i++) {
                    um_O_42(i);
                }

                for (int var1 = 0; var1 < u_aas_b.length; var1++) {
                    um_Q_46(var1);
                }

                for (int var2 = 0; var2 < u_as_f.length / 8; var2++) {
                    um_P_44(var2);
                }

                unlockedCupFlags = -1;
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

    private static void um_S_50(int var0) {
        if (introCameraPaths != null) {
            um_ab_214();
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
            if (u_i_az <= 0 || u_i_eL <= var3) {
                u_i_eH = var0;
                u_i_eI = var1;
                u_i_eJ = var2;
                u_i_eL = var3;
                u_i_eK = 1;
                u_i_az = var0;
            }
        }
    }

    private static void um_Y_61() {
        u_i_az = 0;
        um_f_310(0, 0);
    }

    private static void um_T_52(int var0) {
        if (isRaceFinished) {
            um_Y_61();
        } else {
            if (u_i_az > 0) {
                int var1;
                var1 = ((var1 = u_i_az * u_i_eL) << DeviceConfig.fixedPointShift) / u_i_eH;
                int var2 = GameEngine.fixedToInt(u_i_eI * var1) * u_i_eK;
                var1 = GameEngine.fixedToInt(u_i_eJ * var1) * u_i_eK;
                um_f_310(var2, var1);
                u_i_eK = -u_i_eK;
                if ((u_i_az -= var0) <= 0) {
                    um_f_310(0, 0);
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

    private static void um_U_54(int var0) {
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

    private static void um_Z_63() {
        um_a_188(false);
        int var0 = countdownTimerMs / 100;
        if (raceStartPhase >= 3 && raceStartPhase <= 6) {
            int var1 = 0;
            if (raceEventType[var1] != 11) {
                var1 = raceStartPhase - 3;
                int var2 = menuSprites[58].um_a_68(var1);
                var2 = Math.min(10 - var0, var2 - 1);
                AnimatedSprite sprite = menuSprites[58];
                int screenCenterX2 = screenCenterX;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_169(graphics, var1, var2, screenCenterX2, 100, 0, 0, 0);
            }
        }

        if (raceStartPhase == 6 && var0 < 7) {
            UCls_b.um_a_98(58, 22, GameEngine.FIXED_ONE * (var0 + 1), screenCenterX, 100, 0, false, 255 - 51 * (var0 >> 1), true);
        }

        um_X_60(GameEngine.frameDeltaMs);
        um_ac_215();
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

    private static void um_aa_213() {
        u_i_ds = 0;
        um_V_56(0);
    }

    private static void um_V_56(int var0) {
        u_i_ds = var0;
        if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 426;
            cameraDistanceBehind = 1087;
            u_i_eV = CameraHorizonPresets.MODE0_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 146;
            cameraDistanceBehind = 200;
            u_i_eV = CameraHorizonPresets.MODE1_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 102;
            cameraDistanceBehind = 100;
            u_i_eV = CameraHorizonPresets.MODE2_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 1280;
            cameraDistanceBehind = 450;
            u_i_eV = CameraHorizonPresets.MODE3_VALUE;
            cameraPitchOffset = 0;
        }

        appliedCameraHeight = cameraHeight;
        maybeSmoothedPlayerValue = 0;
        maybeBoostCameraLag = 0;
        maybeCameraPreset = u_i_eV;
    }

    static int um_b_221() {
        return u_i_ds;
    }

    static void um_a_73(int var0) {
        if (isRaceFinished) {
            um_V_56(0);
        }

        label260: {
            label278: {
                maybeCameraPreset = u_i_eV;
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

                if (playerRacer.u_i_j <= 0 && !playerRacer.u_z_c && !playerRacer.u_z_f) {
                    break label260;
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
                    int var8 = u_ai_ar[u_i_ds];
                    int var9 = u_ai_as[u_i_ds];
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
                    u_i_dt = 0;
                }

                if (u_i_ds == 0) {
                    u_i_dt += var0;
                    if (playerRacer.u_z_d) {
                        u_i_dt += var0 << 1;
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
                            u_i_dt = 0;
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
                                if ((var11 = var7 * u_i_dt / var11) >= var7) {
                                    if (maybeBoostCameraLag < var7) {
                                        if (maybeBoostCameraLag >> 10 == var7 >> 10) {
                                            var10 = true;
                                        }

                                        if ((var11 = um_b_232(0, var7 - maybeBoostCameraLag, CAMERA_LAG_GROW_RATE)) == 0) {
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
                            u_i_dt = 0;
                            if (maybeBoostCameraLag != 0) {
                                if ((var7 = um_b_232(0, 0 - maybeBoostCameraLag, CAMERA_LAG_RELEASE_RATE)) == 0) {
                                    maybeBoostCameraLag = 0;
                                } else {
                                    maybeBoostCameraLag += var7;
                                }
                            }
                        }
                    } else {
                        u_i_dt = 0;
                        if ((var7 = -CAMERA_LAG_PULL_SCALE * var4 / CAMERA_LAG_ACCEL_DIVISOR) > CAMERA_LAG_PULL_SCALE << 2) {
                            var7 = CAMERA_LAG_PULL_SCALE << 1;
                        }

                        maybeBoostCameraLag = um_b_232(maybeBoostCameraLag, CAMERA_LAG_MIN, var7);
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
            um_c_271(RaceEntity.distanceInTrackUnits(playerRacer.u_i_j * 7 >> 3, var0), var16, true);
        }

        cameraPitch = um_b_232(cameraPitch, segmentSlope[cameraSegment], var0 * 6);
    }

    private static void um_ab_214() {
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
        u_i_bU = 0;
        u_i_bV = 0;
        u_i_bW = 1;
        um_aa_213();
    }

    private static void um_c_271(int var0, int var1, boolean var2) {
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

    private static void um_ac_215() {
        um_f_310(0, 0);
        if (u_i_dB != 0) {
            if ((u_i_dx & 1) != 0 && selectedEventCategory != 6) {
                for (int var0 = 0; var0 < racers.length; var0++) {
                    RaceEntity racer;
                    int var2 = (racer = racers[var0]).k_i_aq;
                    int var3 = 10 + var0 * ScreenLayout.u_i_aK;
                    if (racer.entityKind == 0) {
                        var2 = racer.characterType;
                    }

                    AnimatedSprite sprite = menuSprites[57];
                    int var5 = var3;
                    int var6 = var2;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_168(graphics, var6, var5, 1, 0, 0, 0);
                }

                int var8;
                if (gameState != 42 && gameState != 41) {
                    var8 = u_i_dI;
                } else {
                    var8 = 313;
                }

                int var9 = var8;
                var8 = ScreenLayout.u_i_aF;
                AnimatedSprite sprite2 = menuSprites[11];
                int var11 = var9;
                int var12 = var8;
                int racePosition = playerRacer.racePosition;
                Graphics graphics2 = GameEngine.graphics;
                sprite2.um_a_168(graphics2, racePosition, var8, var9, 0, 0, 0);
                sprite2 = menuSprites[14];
                racePosition = playerRacer.racePosition + 17;
                graphics2 = GameEngine.graphics;
                sprite2.um_a_168(graphics2, racePosition, var12, var11, 0, 0, 0);
            }

            if ((u_i_dx & 512) != 0) {
                u_aoh_c[1].um_d_283(0);
                AnimatedSprite sprite3 = u_aoh_c[1];
                String text = GameEngine.um_b_225(45);
                sprite3.um_a_163(text, null);
                sprite3 = u_aoh_c[1];
                Graphics graphics3 = GameEngine.graphics;
                String text2 = GameEngine.um_b_225(45);
                int var19 = 235 - AnimatedSprite.textWidth;
                String text3 = text2;
                Graphics g = graphics3;
                sprite3.um_a_171(g, text3, var19, 6, 20, true);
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
                u_aoh_c[1].um_d_283(0);
                sprite3 = u_aoh_c[1];
                graphics3 = GameEngine.graphics;
                String text4 = numberBuffer.toString();
                Graphics g2 = graphics3;
                sprite3.um_a_171(g2, text4, 205, 43, 3, true);
            }

            if ((u_i_dx & 8) != 0 && selectedEventCategory != 6) {
                int var26 = ScreenLayout.u_i_aH;
                int var27 = ScreenLayout.u_i_aG;
                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (playerRacer.lap > lapCount) {
                    lap = lapCount;
                }

                AnimatedSprite sprite4 = menuSprites[11];
                int var30 = lap - 1;
                Graphics graphics4 = GameEngine.graphics;
                sprite4.um_a_168(graphics4, var30, var27, var26, 0, 0, 0);
                int var32 = 16777215;
                GameEngine.graphics.setColor(var32);
                GameEngine.um_c_276(GameEngine.graphics, var27 - 13 - u_i_dH - 8, var26 - 15, u_i_dH + 8, 18);
                GameEngine.um_c_276(GameEngine.graphics, var27 + 13, var26 - 15, 24, 18);
                GameEngine.um_a_91(var27 - 13 - u_i_dH - 8 + 2, var26 - 15 + 2, u_i_dH + 8 - 4, 14, 10271218, 2712751, 32);
                GameEngine.um_a_91(var27 + 13 + 2, var26 - 15 + 2, 20, 14, 10271218, 2712751, 32);
                u_aoh_c[1].um_d_283(1);
                sprite4 = u_aoh_c[1];
                Graphics graphics5 = GameEngine.graphics;
                String text5 = GameEngine.um_b_225(30);
                int var35 = var27 - 13 - u_i_dH - 8 + 4;
                var30 = var26 - 15 + 4;
                int var36 = var35;
                String text6 = text5;
                Graphics g3 = graphics5;
                sprite4.um_a_171(g3, text6, var36, var30, 20, true);
                sprite4 = u_aoh_c[1];
                text5 = "/" + lapCount;
                int var39 = var27 + 13 + 4;
                String text7 = text5;
                Graphics graphics6 = GameEngine.graphics;
                sprite4.um_a_171(graphics6, text7, var39, var30, 20, true);
            }

            if ((u_i_dx & 524288) != 0 && selectedEventCategory != 6) {
                short var42 = 275;
                if (gameState == 42 || gameState == 41 || gameState == 33) {
                    var42 = 288;
                    if (gameState == 33) {
                        var42 = 275;
                    }
                }

                if (u_i_dJ != playerRacer.ringCount) {
                    u_i_dJ = u_i_dJ + (playerRacer.ringCount - u_i_dJ > 0 ? 1 : -1);
                }

                AnimatedSprite sprite5 = menuSprites[11];
                int var44 = var42 + 18;
                Graphics graphics7 = GameEngine.graphics;
                sprite5.um_a_168(graphics7, 6, 20, var44, 0, 0, 0);
                int var46 = var42 + 18;
                int var47 = u_i_dJ * 66 / 10;
                int var48 = var46;
                GameEngine.um_b_253(GameEngine.graphics, 20, var48, var47, 10);
                sprite5 = menuSprites[11];
                var44 = var42 + 18;
                Graphics graphics8 = GameEngine.graphics;
                sprite5.um_a_168(graphics8, 7, 20, var44, 0, 0, 0);
                var48 = DeviceConfig.screenHeight;
                int screenWidth2 = DeviceConfig.screenWidth;
                GameEngine.um_b_253(GameEngine.graphics, 0, 0, screenWidth2, var48);
                sprite5 = menuSprites[29];
                short var51 = var42;
                Graphics graphics9 = GameEngine.graphics;
                sprite5.um_a_168(graphics9, 17, 20, var51, 0, 0, 0);
                u_aoh_c[1].um_d_283(0);
                sprite5 = u_aoh_c[1];
                String text8 = "X " + playerRacer.ringCount;
                int var54 = var42 + 6;
                String text9 = text8;
                Graphics graphics10 = GameEngine.graphics;
                sprite5.um_a_171(graphics10, text9, 40, var54, 20, true);
            }

            if ((u_i_dx & 64) != 0) {
                km_bm_498();
            }

            if ((u_i_dx & 128) != 0) {
                km_bn_499();
            }

            if ((u_i_dx & 256) != 0 && gameState == 42) {
                AnimatedSprite sprite6 = menuSprites[13];
                Graphics graphics11 = GameEngine.graphics;
                sprite6.um_a_168(graphics11, 3, 70, 130, 0, 0, 0);
                formatTime(u_i_cA, true, true, false);
                String text10;
                int var60 = (text10 = numberBuffer.toString()).indexOf(46);
                u_aoh_c[1].um_d_283(1);
                sprite6 = u_aoh_c[1];
                Graphics graphics12 = GameEngine.graphics;
                String text11 = text10.substring(0, var60);
                graphics11 = graphics12;
                sprite6.um_a_171(graphics11, text11, 85, 135, 20, true);
                u_aoh_c[1].um_d_283(1);
                sprite6 = u_aoh_c[1];
                graphics12 = GameEngine.graphics;
                String text12 = text10.substring(var60);
                Graphics g4 = graphics12;
                sprite6.um_a_171(g4, text12, 133, 135, 20, true);
            }

            if ((u_i_dx & 1024) != 0 && gameState == 42) {
                AnimatedSprite sprite7 = menuSprites[13];
                Graphics graphics13 = GameEngine.graphics;
                sprite7.um_a_168(graphics13, 3, 70, 130, 0, 0, 0);
                formatTime(u_i_cD, true, true, false);
                String text13;
                int var68 = (text13 = numberBuffer.toString()).indexOf(46);
                u_aoh_c[1].um_d_283(1);
                sprite7 = u_aoh_c[1];
                Graphics graphics14 = GameEngine.graphics;
                String text14 = text13.substring(0, var68 + 1);
                graphics13 = graphics14;
                sprite7.um_a_171(graphics13, text14, 85, 135, 20, true);
                u_aoh_c[1].um_d_283(1);
                sprite7 = u_aoh_c[1];
                graphics14 = GameEngine.graphics;
                String text15 = text13.substring(var68 + 1);
                Graphics g5 = graphics14;
                sprite7.um_a_171(g5, text15, 133, 135, 20, true);
            }

            if ((u_i_dx & 2048) != 0) {
                km_v_726(u_i_bX, timeAttackTime);
            }

            if ((u_i_dx & 4096) != 0 && gameState == 42) {
                char var73 = GameEngine.um_b_225(81).toCharArray()[0];
                formatThousands(driftScore, var73, false);
                u_aoh_c[1].um_d_283(1);
                AnimatedSprite sprite8 = u_aoh_c[1];
                Graphics graphics15 = GameEngine.graphics;
                String text16 = GameEngine.um_b_225(48) + numberBuffer.toString();
                int var77 = DeviceConfig.screenWidth >> 1;
                int var78 = DeviceConfig.screenHeight >> 1;
                int var79 = var77;
                String text17 = text16;
                Graphics g6 = graphics15;
                sprite8.um_a_171(g6, text17, var79, var78, 17, true);
            }

            if ((u_i_dx & 131072) != 0) {
                if (gameState == 42) {
                    if (isStopAndGoPenaltyActive) {
                        GameEngine.um_d_283(Integer.MIN_VALUE);
                        GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                    }

                    AnimatedSprite sprite9 = menuSprites[36];
                    int var83 = RaceHudLayout.u_i_k;
                    int stopAndGoLightFrame2 = stopAndGoLightFrame;
                    Graphics graphics16 = GameEngine.graphics;
                    sprite9.um_a_168(graphics16, stopAndGoLightFrame2, var83, 100, 0, 0, 0);
                }

                km_v_726(u_i_bX, stopAndGoTime);
            }

            if ((u_i_dx & 262144) != 0 && gameState == 42) {
                char var86 = GameEngine.um_b_225(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var86, false);
                String text18 = GameEngine.um_b_225(48) + numberBuffer.toString();
                u_aoh_c[1].um_d_283(1);
                AnimatedSprite sprite10 = u_aoh_c[1];
                int var89 = DeviceConfig.screenWidth >> 1;
                int var90 = DeviceConfig.screenHeight >> 1;
                int var91 = var89;
                String text19 = text18;
                Graphics graphics17 = GameEngine.graphics;
                sprite10.um_a_171(graphics17, text19, var91, var90, 17, true);
            }

            if ((u_i_dx & 8192) != 0 && gameState == 42) {
                AnimatedSprite sprite11 = menuSprites[13];
                Graphics graphics18 = GameEngine.graphics;
                sprite11.um_a_168(graphics18, 3, 70, 130, 0, 0, 0);
                formatTime(maybeEventTimerEvent9, true, true, false);
                String text20;
                int var97 = (text20 = numberBuffer.toString()).indexOf(46);
                u_aoh_c[1].um_d_283(1);
                sprite11 = u_aoh_c[1];
                Graphics graphics19 = GameEngine.graphics;
                String text21 = text20.substring(0, var97 + 1);
                graphics18 = graphics19;
                sprite11.um_a_171(graphics18, text21, 85, 135, 20, true);
                u_aoh_c[1].um_d_283(1);
                sprite11 = u_aoh_c[1];
                graphics19 = GameEngine.graphics;
                String text22 = text20.substring(var97 + 1);
                Graphics g7 = graphics19;
                sprite11.um_a_171(g7, text22, 133, 135, 20, true);
            }

            if ((u_i_dx & 65536) != 0) {
                if (u_i_dC >= 0) {
                    int var102;
                    formatTime(var102 = u_ai_at[u_i_dC], true, true, false);
                    u_aoh_c[1].um_d_283(1);
                    AnimatedSprite sprite12 = u_aoh_c[1];
                    Graphics graphics20 = GameEngine.graphics;
                    String text23 = numberBuffer.toString();
                    Graphics g8 = graphics20;
                    sprite12.um_a_171(g8, text23, 145, 110, 24, true);
                    if (++u_i_dD > 50) {
                        u_i_dD = 0;
                        u_i_dC = -1;
                    }
                }

                if (u_i_dE >= 0) {
                    int var107 = u_ai_at[u_i_dE + 1] - u_ai_at[u_i_dE];
                    if (u_ai_at[u_i_dE + 2] > 0) {
                        var107 = -var107;
                        u_aoh_c[1].um_d_283(2);
                    } else {
                        u_aoh_c[1].um_d_283(0);
                    }

                    formatTime(var107, true, true, true);
                    AnimatedSprite sprite13 = u_aoh_c[1];
                    Graphics graphics21 = GameEngine.graphics;
                    String text24 = numberBuffer.toString();
                    Graphics g9 = graphics21;
                    sprite13.um_a_171(g9, text24, 145, 130, 24, true);
                    if (++u_i_dF > 50) {
                        u_i_dF = 0;
                        u_i_dE = -1;
                    }
                }
            }

            if ((u_i_dx & 1048576) != 0) {
                int var112 = playerRacer.u_i_L;
                int var113 = playerRacer.u_i_L;
                int lastUsedItem = playerRacer.lastUsedItem;
                int var115 = ((selectedEventCategory != 6) ? 1 : 0);
                if (var112 != -1) {
                    AnimatedSprite sprite14 = menuSprites[25];
                    Graphics graphics22 = GameEngine.graphics;
                    sprite14.um_a_168(graphics22, 18, 15, 63, 0, 0, 0);
                    if (var113 == 8) {
                        var113 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                    }

                    sprite14 = menuSprites[25];
                    int var118 = var113;
                    Graphics graphics23 = GameEngine.graphics;
                    sprite14.um_a_168(graphics23, var118, 15, 63, 0, 0, 0);
                    if (playerRacer.itemRouletteTimer <= 0 && (var115 != 0)) {
                        u_aoh_c[1].um_d_283(0);
                        sprite14 = u_aoh_c[1];
                        Graphics graphics24 = GameEngine.graphics;
                        String text25 = GameEngine.um_b_225(var112 + 82);
                        int var122 = ScreenLayout.u_i_aG + 35;
                        int var123 = ScreenLayout.u_i_aH + 6;
                        lastUsedItem = var122;
                        String text26 = text25;
                        Graphics g10 = graphics24;
                        sprite14.um_a_171(g10, text26, lastUsedItem, var123, 24, true);
                    }
                } else if (lastUsedItem != -1 && playerRacer.lastUsedItemTimer > 0) {
                    var113 = lastUsedItem;
                    AnimatedSprite sprite15 = menuSprites[25];
                    Graphics graphics25 = GameEngine.graphics;
                    sprite15.um_a_168(graphics25, 18, 15, 63, 0, 0, 0);
                    if ((u_i_C & 1) == 1) {
                        if (var113 == 8) {
                            var113 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                        }

                        sprite15 = menuSprites[25];
                        var113 = var113;
                        Graphics graphics26 = GameEngine.graphics;
                        sprite15.um_a_168(graphics26, var113, 15, 63, 0, 0, 0);
                        if (((var115) != 0)) {
                            u_aoh_c[1].um_d_283(0);
                            sprite15 = u_aoh_c[1];
                            Graphics graphics27 = GameEngine.graphics;
                            String text27 = GameEngine.um_b_225(lastUsedItem + 82);
                            int var131 = ScreenLayout.u_i_aG + 35;
                            int var132 = ScreenLayout.u_i_aH + 6;
                            int var133 = var131;
                            String text28 = text27;
                            Graphics g11 = graphics27;
                            sprite15.um_a_171(g11, text28, var133, var132, 24, true);
                        }
                    }

                    playerRacer.lastUsedItemTimer = playerRacer.lastUsedItemTimer - frameDeltaFixed;
                }

                if (playerRacer.trailingItemKind != -1 && (var115 != 0)) {
                    byte var136 = 82;
                    switch (playerRacer.trailingItemKind) {
                        case 3:
                            var136 = 82;
                            break;
                        case 4:
                            var136 = 85;
                            break;
                        case 5:
                            var136 = 88;
                    }

                    u_aoh_c[1].um_d_283(0);
                    AnimatedSprite sprite16 = u_aoh_c[1];
                    Graphics graphics28 = GameEngine.graphics;
                    String text29 = GameEngine.um_b_225(var136);
                    int var140 = ScreenLayout.u_i_aG + 35;
                    int var141 = ScreenLayout.u_i_aH + 6;
                    var115 = var140;
                    String text30 = text29;
                    Graphics g12 = graphics28;
                    sprite16.um_a_171(g12, text30, var115, var141, 24, true);
                }
            }
        }
    }

    static int drawSpriteFrameAndMeasure(AnimatedSprite sprite, int var1, int var2, int var3, int var4) {
        var1 = var2 + 0;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_168(graphics, var1, var3, var4, 0, 0, 0);
        sprite.um_a_208(u_ai_aP, var1, 0, 0, 0);
        int var6;
        int var7;
        return Math.abs(var6 = u_ai_aP[0]) + Math.abs(var7 = u_ai_aP[2]);
    }

    private static boolean um_l_352(int var0) {
        return 2 == u_i_dB;
    }

    private static void um_W_58(int var0) {
        switch (var0) {
            case 0:
            case 1:
                u_i_dA = 100;
                u_i_dz = 800;
                break;
            case 2:
                u_i_dA = 0;
                u_i_dz = 0;
        }

        u_i_dB = var0;
    }

    private static void um_X_60(int var0) {
        if (playerRacer.segmentIndex != u_i_dy) {
            u_i_dy = playerRacer.segmentIndex;
        }

        switch (u_i_dB) {
            case 1:
                u_i_dz -= var0;
                u_i_dA = 100 * u_i_dz / 800;
                if (u_i_dz <= 0) {
                    u_i_dz = 0;
                    um_W_58(2);
                    return;
                }
                break;
            case 2:
                if ((u_i_dx & 4) != 0) {
                    var0 = var0;
                    if (u_i_eW > 0) {
                        u_i_eW -= var0;
                        if (u_i_eX > 0) {
                            u_i_eX -= var0;
                            return;
                        }

                        u_z_X = !u_z_X;
                        u_i_eX = RaceHudLayout.u_i_e;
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
        if (u_ai_at != null) {
            var0 *= 3;
            if (u_ai_at[var0] == 0) {
                u_ai_at[var0] = var1;
                if (var2) {
                    u_ai_at[var0 + 2] = 1;
                    u_i_dC = var0;
                    u_i_dD = 0;
                } else {
                    u_ai_at[var0 + 2] = -1;
                }
            } else {
                if (!var2 && u_ai_at[var0 + 2] == 1 && u_ai_at[var0 + 1] == 0 || var2 && u_ai_at[var0 + 2] != 1) {
                    u_ai_at[var0 + 1] = var1;
                    if (var2) {
                        u_i_dC = var0 + 1;
                        u_i_dD = 0;
                    }

                    u_i_dE = var0;
                    u_i_dF = 0;
                }
            }
        }
    }

    static int findMiniMapPoint(int var0, int var1) {
        if (var0 >= u_as_j[(u_i_dG - 1) * 3]) {
            return u_i_dG - 1;
        }

        if (u_as_j[var1 * 3] > var0) {
            var1 = 0;
        }

        short var2;
        do {
            if (++var1 >= u_i_dG) {
                var1 = 0;
            }
        } while ((var2 = u_as_j[var1 * 3]) <= var0);

        return var1 == 0 ? u_i_dG - 1 : var1 - 1;
    }

    static RaceEntity um_c_262(int var0) {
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
            sprite.um_a_168(graphics, var4, 140, var3, 0, 0, 0);
            byte var6 = 0;
            int[][] ints = eventParams[raceTrackIndex[var6]];
            var6 = 0;
            formatTime(milliToFixed(ints[raceVariantIndex[var6]][var0 + 1]), true, true, false);
            u_aoh_c[1].um_d_283(1);
            sprite = u_aoh_c[1];
            Graphics graphics2 = GameEngine.graphics;
            String text = numberBuffer.toString();
            var3 = 10 + var0 * 15 + 2;
            String text2 = text;
            graphics = graphics2;
            sprite.um_a_171(graphics, text2, 228, var3, 24, true);
        }
    }

    private static void km_bn_499() {
        for (int var0 = 0; var0 < 3; var0++) {
            AnimatedSprite sprite = menuSprites[13];
            int var2 = var0 + 0;
            int var3 = 10 + var0 * 15;
            int var4 = var2;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, var4, 140, var3, 0, 0, 0);
            char var6 = GameEngine.um_b_225(81).toCharArray()[0];
            u_aoh_c[1].um_d_283(1);
            byte var7 = 0;
            int[][] ints = eventParams[raceTrackIndex[var7]];
            byte var9 = 0;
            formatThousands(ints[raceVariantIndex[var9]][var0 + 1], var6, false);
            sprite = u_aoh_c[1];
            Graphics graphics2 = GameEngine.graphics;
            String text = numberBuffer.toString();
            var3 = 10 + var0 * 15 + 2;
            String text2 = text;
            graphics = graphics2;
            sprite.um_a_171(graphics, text2, 208, var3, 24, true);
        }
    }

    private static void km_v_726(int var0, int var1) {
        if (gameState == 42) {
            AnimatedSprite sprite = u_aoh_c[1];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_225(46);
            Graphics g = graphics;
            sprite.um_a_171(g, text, 153, 10, 24, true);
            formatTime(var0, true, true, false);
            u_aoh_c[1].um_d_283(1);
            sprite = u_aoh_c[1];
            graphics = GameEngine.graphics;
            String text2 = numberBuffer.toString();
            int var7 = DeviceConfig.screenWidth - 5;
            String text3 = text2;
            Graphics g2 = graphics;
            sprite.um_a_171(g2, text3, var7, 10, 24, true);
            sprite = u_aoh_c[1];
            graphics = GameEngine.graphics;
            String text4 = GameEngine.um_b_225(47);
            g2 = graphics;
            sprite.um_a_171(g2, text4, 153, 25, 24, true);
            formatTime(var1, true, true, false);
            String text5 = numberBuffer.toString();
            u_aoh_c[1].um_d_283(1);
            sprite = u_aoh_c[1];
            int var12 = DeviceConfig.screenWidth - 5;
            String text6 = text5;
            Graphics graphics2 = GameEngine.graphics;
            sprite.um_a_171(graphics2, text6, var12, 25, 24, true);
        }
    }

    private static void um_Y_62(int var0) {
        u_i_T = -1;
        u_i_dK = 20;
        u_i_dL = -20;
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
                u_aom_a = new AlphaSpriteAnimator[5];

                for (int var2 = 0; var2 < 5; var2++) {
                    UCls_b.um_b_233(24, var2 + 8, 1);
                    u_aom_a[var2] = new AlphaSpriteAnimator(false);
                    u_aom_a[var2].um_a_85(24, var2 + 8, 1000, 0);
                }

                u_i_dK >>= 1;
                u_i_dL >>= 1;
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
            UCls_r.um_b_233(24, u_i_T, 3);
            (u_oa_a = new UCls_a(false)).um_a_85(24, u_i_T, var1, -1);
        }
    }

    static void releaseTrackHazard() {
        UCls_r.um_b_230(24, u_i_T);
        u_oa_a = null;

        for (int var0 = 0; var0 < 5; var0++) {
            UCls_b.um_c_266(24, var0 + 8);
        }

        u_aom_a = null;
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
                um_a_209(u_aai_j[2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
                return;
            }

            var2 = u_i_av >> 4 & 1;
            var2 = Math.max(0, Math.min(var2, 1));
            um_a_209(u_aai_j[var2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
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
                    int var6 = um_b_232(0, 170, GameEngine.FIXED_ONE * var5 / 20);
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

    private static void um_g_319(int var0, int var1, int var2, int var3) {
        boolean var4 = false;
        int var5 = var3;
        int var6 = u_i_dO;
        int var7 = u_i_dO;
        var3 = u_i_dN;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        int var8 = 0;
        int var9 = 0;
        int[][] ints = u_aaai_e[var0];

        for (int var11 = 0; var11 <= 36; var11++) {
            int var12 = var11 % 36;
            int var13 = (GameEngine.u_i_e2 >> 4) + ints[0][var12];
            int var14 = ints[1][var12];
            int var15 = ints[2][var12];
            var12 = GameEngine.fixedMultiply(var14, GameEngine.cos(var13 - GameEngine.ANGLE_90));
            var15 = var15;
            var13 = GameEngine.fixedMultiply(var14, GameEngine.cos(var13));
            int var16 = GameEngine.fixedMultiply(var15, GameEngine.cos(u_i_dP));
            var15 = u_i_dP;
            var16 = GameEngine.subtractInt(var16, GameEngine.fixedMultiply(var13, GameEngine.cos(u_i_dP - GameEngine.ANGLE_90)));
            var15 = u_i_dP;
            var15 = GameEngine.addInt(
                GameEngine.fixedMultiply(var16, GameEngine.cos(u_i_dP - GameEngine.ANGLE_90)), GameEngine.fixedMultiply(var13, GameEngine.cos(u_i_dP))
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

    private static void um_ag_219() {
        while (u_i_bc < 92 && !u_az_c[u_i_bc << 2]) {
            u_i_bc++;
            u_i_bf++;
        }

        if (u_i_bc < 92) {
            int var0 = 0;
            var0 = u_i_bc;
            u_aoh_b[var0] = um_a_124(var0, false, 0, -1);
            u_i_bc++;
            u_i_bb--;
        } else {
            u_i_bc = 0;
            GameEngine.closePackStream();
        }
    }

    private static void prepareRaceSprites() {
        for (int var0 = 0; var0 < 92; var0++) {
            if (u_az_c[var0 << 2]) {
                if (u_az_c[(var0 << 2) + 1]) {
                    UCls_b.um_b_241(var0, 0, null, 3, true);
                } else if (u_az_c[(var0 << 2) + 2]) {
                    AnimatedSprite sprite;
                    int var2 = (sprite = u_aoh_b[var0]).um_a_64();

                    for (int var3 = 0; var3 < var2; var3++) {
                        UCls_b.um_a_115(var0, var3, null, true, false);
                    }
                } else {
                    AnimatedSprite sprite2;
                    int var5 = (sprite2 = u_aoh_b[var0]).um_a_64();

                    for (int var6 = 0; var6 < var5; var6++) {
                        UCls_b.um_a_113(var0, var6, null, 3, true);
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
                u_i_Z = -u_aas_f[var2][1] + var3;
                u_i_aa = -u_aas_f[var2][0] + var3;
            } else {
                var3 = ((getRightLaneBlockEdge(var1)));
                u_i_Z = u_aas_f[var2][0] + var3;
                u_i_aa = u_aas_f[var2][1] + var3;
            }

            return true;
        } else {
            return false;
        }
    }

    private static void drawSceneryObjectIfVisible(int var0, int var1, int var2) {
        if (segmentRoadsideImage[(slotSegmentIndex[var1] << 1) + 1] != 6) {
            um_h_327(var0, var1, var2, var0 & 3072);
        }
    }

    public static boolean isEventObjectForCurrentVariant(int var0) {
        var0 = (var0 & 3840) >> 8;
        byte var1 = 0;
        return raceVariantIndex[var1] == var0;
    }

    public static int um_s_377(int var0) {
        var0 &= 255;
        byte var1 = 0;
        int[][] ints = eventExtraInts[raceTrackIndex[var1]];
        var1 = 0;
        int var3;
        return ((var3 = ints[raceVariantIndex[var1]][var0]) & 32768) != 0 ? playerRacer.lap : (var3 & 28672) >> 12;
    }

    private static void um_h_327(int var0, int var1, int var2, int var3) {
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

        int var14 = u_ai_aK[var4];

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
                            var31 = var30 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aF[var1] : u_ai_aG[var1]);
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
                        if ((var51 <= 12288 || var48 <= 12288 || var45 <= 12288)
                            && (var51 > 10 || var48 > 10 || var45 > 10)
                            && ((var41 & 256) == 0 || var51 <= 9216 || var48 <= 9216 || var45 <= 9216)) {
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

                                    UCls_b.um_a_73(var42 >> 8 & 0xFF);
                                    if (var51 == var48 && var48 == var45) {
                                        int var65 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var39;
                                        int var66 = Math.abs(var38) * var65 / UCls_b.um_a_101(var42 & 0xFF, 0, 0, GameEngine.FIXED_ONE, true);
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

                                        UCls_b.um_a_98(var67, 0, var66, var68, var57, var63 ? 1 : 0, true, 0, false);
                                    } else {
                                        UCls_b.um_a_93(var42 & 0xFF, 0, var56, var58, var57, var59, var60, var61, var63 ? 1 : 0, true);
                                    }

                                    UCls_b.um_b_222();
                                }
                            } else {
                                int var72 = 0;
                                if (var51 > u_i_ef) {
                                    var72 = (var51 - u_i_ef << 8) / (12288 - u_i_ef);
                                }

                                if (var72 != 0) {
                                    if ((var41 & 512) != 0) {
                                        var42 = blendColors(getSunGlareColorFor(u_i_dS, (var52 + var49 + var46) / 3, u_i_ed), var42, var72);
                                    } else {
                                        var42 = blendColors(um_j_340(u_i_dS, (var52 + var49 + var46) / 3), var42, var72);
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
                                        um_b_237(var104, var105, var106, var107, var108, var109);
                                        var106 = var108;
                                        var107 = var109;
                                        var46 = var102 + ((var96 << DeviceConfig.fixedPointShift) / var98 * var101 >> DeviceConfig.fixedPointShift);
                                        var44 = var103 + ((var100 << DeviceConfig.fixedPointShift) / var98 * var101 >> DeviceConfig.fixedPointShift);
                                        var108 = screenCenterX + var46 * maybeCameraPresetParam / 10;
                                        var109 = maybeCameraPreset - var44 * maybeCameraPresetParam / 10;
                                        um_b_237(var104, var105, var106, var107, var108, var109);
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
                                        um_b_237(var119, var120, var121, var122, var123, var124);
                                        var123 = var121;
                                        var124 = var122;
                                        var49 = var117 + ((var110 << DeviceConfig.fixedPointShift) / var112 * var116 >> DeviceConfig.fixedPointShift);
                                        var47 = var118 + ((var114 << DeviceConfig.fixedPointShift) / var112 * var116 >> DeviceConfig.fixedPointShift);
                                        var121 = screenCenterX + var49 * maybeCameraPresetParam / 10;
                                        var122 = maybeCameraPreset - var47 * maybeCameraPresetParam / 10;
                                        um_b_237(var119, var120, var121, var122, var123, var124);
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
                                        um_b_237(var134, var135, var136, var137, var138, var139);
                                        var134 = var138;
                                        var135 = var139;
                                        var46 = var132 + ((var126 << DeviceConfig.fixedPointShift) / var128 * var131 >> DeviceConfig.fixedPointShift);
                                        var44 = var133 + ((var130 << DeviceConfig.fixedPointShift) / var128 * var131 >> DeviceConfig.fixedPointShift);
                                        var138 = screenCenterX + var46 * maybeCameraPresetParam / 10;
                                        var139 = maybeCameraPreset - var44 * maybeCameraPresetParam / 10;
                                        um_b_237(var134, var135, var136, var137, var138, var139);
                                        continue;
                                    }
                                }

                                int var140 = screenCenterX + var52 * maybeCameraPresetParam / var51;
                                int var141 = maybeCameraPreset - var50 * maybeCameraPresetParam / var51;
                                int var142 = screenCenterX + var49 * maybeCameraPresetParam / var48;
                                int var143 = maybeCameraPreset - var47 * maybeCameraPresetParam / var48;
                                int var144 = screenCenterX + var46 * maybeCameraPresetParam / var45;
                                int var145 = maybeCameraPreset - var44 * maybeCameraPresetParam / var45;
                                um_b_237(var140, var141, var142, var143, var144, var145);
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
                        int var154 = var153 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aF[var1] : u_ai_aG[var1]);
                        short var155 = shorts[2];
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
                            if (var151 > u_i_ef) {
                                var162 = (var151 - u_i_ef << 8) / (12288 - u_i_ef);
                            }

                            if (var162 != 0) {
                                var5 = blendColors(um_j_340(u_i_dS, (var153 + var154) / 2), var5, var162);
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
                        int var172 = var171 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aF[var1] : u_ai_aG[var1]);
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
                            if (var169 > u_i_ef) {
                                var178 = (var169 - u_i_ef << 8) / (12288 - u_i_ef);
                            }

                            if (var178 != 0) {
                                var5 = blendColors(um_j_340(u_i_dS, (var171 + var172) / 2), var5, var178);
                            }

                            int var179 = var5;
                            GameEngine.graphics.setColor(var179);
                            int var180 = var175;
                            int var181 = var172;
                            int var182 = var177;
                            int var183 = var171;
                            int var184;
                            int var185 = (var184 = GameEngine.um_a_164(GameEngine.graphics)) + GameEngine.um_c_274(GameEngine.graphics);
                            int var186;
                            int var187 = (var186 = GameEngine.um_b_251(GameEngine.graphics)) + GameEngine.um_d_293(GameEngine.graphics);
                            int var188;
                            int var189;
                            if (var183 < var181) {
                                if (var183 >= var185 || var181 < var184) {
                                    continue;
                                }

                                var188 = var183;
                                var189 = var181;
                                if (var183 < var184) {
                                    var182 += (var180 - var182) * (var184 - var183) / (var181 - var183);
                                    var183 = var184;
                                    var188 = var184;
                                }

                                if (var181 >= var185) {
                                    var180 -= (var180 - var182) * (var181 - var185 + 1) / (var181 - var183);
                                    var189 = var181 = var185 - 1;
                                }
                            } else if (var183 == var181) {
                                if (var182 == var180
                                    || var183 >= var185
                                    || var183 < var184
                                    || Math.max(var182, var180) < var186
                                    || Math.min(var182, var180) >= var187) {
                                    continue;
                                }

                                var189 = var183;
                                var188 = var183;
                            } else {
                                if (var181 >= var185 || var183 < var184) {
                                    continue;
                                }

                                var188 = var181;
                                var189 = var183;
                                if (var181 < var184) {
                                    var180 += (var182 - var180) * (var184 - var181) / (var183 - var181);
                                    var181 = var184;
                                    var188 = var184;
                                }

                                if (var183 >= var185) {
                                    var182 -= (var182 - var180) * (var183 - var185 + 1) / (var183 - var181);
                                    var189 = var183 = var185 - 1;
                                }
                            }

                            if (var182 < var180
                                ? var182 < var187 && var180 >= var186
                                : (
                                    var182 == var180
                                        ? var183 != var181 && var182 < var187 && var182 >= var186 && var188 < var185 && var189 >= var184
                                        : var180 < var187 && var182 >= var186
                                )) {
                                GameEngine.um_c_270(var183, var182, var181, var180);
                            }
                        }
                    }
                }
            } else {
                int var190;
                if (shorts[0] == 6 && ((var190 = shorts[9]) != 2 || var1 < 11) && (var190 != 3 || var1 < 7) && (var190 != 4 || var1 >= 11)) {
                    short var191 = shorts[3];
                    short var192 = shorts[6];
                    int var193;
                    if ((var193 = slotCameraDepth[var1] + var191) >= 10) {
                        int var194 = shorts[8] & 255;
                        int var195 = shorts[2];
                        short var196 = shorts[5];
                        short var197 = shorts[4];
                        int var198;
                        int var199;
                        if (var6) {
                            var198 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aF[var1]) - var195 + var11 * var191 / 1024 + var8 * (1024 - var191) / 1024;
                            var199 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aF[var1]) - var196 + var11 * var192 / 1024 + var8 * (1024 - var192) / 1024;
                        } else {
                            var198 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aG[var1]) + var195 + var11 * var191 / 1024 + var8 * (1024 - var191) / 1024;
                            var199 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aG[var1]) + var196 + var11 * var192 / 1024 + var8 * (1024 - var192) / 1024;
                        }

                        int var200 = maybeSlotCameraY[var1 + 1] * var191 / 1024 + maybeSlotCameraY[var1] * (1024 - var191) / 1024;
                        var190 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var193;
                        var195 = Math.abs(var193 = var199 - var198) * var190;
                        var198 = screenCenterX + (var198 * var190 >> DeviceConfig.fixedPointShift);
                        var199 = screenCenterX + (var199 * var190 >> DeviceConfig.fixedPointShift);
                        var200 = maybeCameraPreset - GameEngine.fixedToInt(var200 * var190);
                        if (shorts[10] != 0) {
                            var193 = shorts[11] & 15;
                            var0 = shorts[10];
                            int var201 = GameEngine.u_i_e2 % var0;
                            if (var193 == 1 && gameState == 41 && raceStartPhase < 3) {
                                var201 = 0;
                            } else if (var193 == 1 && gameState != 41) {
                                var201 = var0 - 1;
                            } else if (var193 == 1) {
                                var0 = 4000;
                                var201 = 4000 - (startCountdownRemainingMs + countdownTimerMs);
                                var0++;
                            }

                            int var202 = var195 / UCls_b.um_a_101(var194, 0, 0, GameEngine.FIXED_ONE, true);
                            var200 -= var197 * var190 >> DeviceConfig.fixedPointShift;
                            int var203;
                            if (var7) {
                                if (var6) {
                                    int var204 = var199;
                                    var203 = Math.max(var198, var204);
                                } else {
                                    int var205 = var199;
                                    var203 = Math.min(var198, var205);
                                }
                            } else {
                                int var206 = var199;
                                var203 = Math.min(var198, var206);
                            }

                            UCls_b.um_a_94(var194, 0, var202, var203, var200, var7 ? 1 : 0, var201, var0, true, false);
                        } else {
                            var193 = 0;
                            int var207;
                            if (((var207 = shorts[11]) & 15) == 2) {
                                int var208 = var207 >> 4;
                                int var209 = u_ai_q[racers[(var208 - 1) / 7].racerId];
                                var208 = (var208 - 1) % 7 + 1;
                                var207 = (Math.abs(var209) & GameEngine.FIXED_ONE - 1) * 999 / GameEngine.FIXED_ONE;
                                int var210;
                                int var211 = (var210 = Math.abs(var209) >> DeviceConfig.fixedPointShift) / 60;
                                var209 = var210 % 60;
                                switch (var208) {
                                    case 1:
                                        var193 = var211 / 10;
                                        break;
                                    case 2:
                                        var193 = var211 % 10;
                                        break;
                                    case 3:
                                        var193 = var209 / 10;
                                        break;
                                    case 4:
                                        var193 = var209 % 10;
                                        break;
                                    case 5:
                                        var193 = var207 / 100;
                                        break;
                                    case 6:
                                        var193 = var207 % 100 / 10;
                                        break;
                                    case 7:
                                        var193 = var207 % 10;
                                }

                                var193++;
                            }

                            int var212 = var195 / UCls_b.um_a_101(var194, var193, 0, GameEngine.FIXED_ONE, true);
                            var200 -= var197 * var190 >> DeviceConfig.fixedPointShift;
                            UCls_b.um_a_73(0);
                            int var213;
                            if (var7) {
                                if (var6) {
                                    var190 = (short)(var199);
                                    var213 = Math.max(var198, var190);
                                } else {
                                    var190 = (short)(var199);
                                    var213 = Math.min(var198, var190);
                                }
                            } else {
                                int var214 = var199;
                                var213 = Math.min(var198, var214);
                            }

                            UCls_b.um_a_98(var194, var193, var212, var213, var200, var7 ? 1 : 0, true, 0, false);
                        }
                    }
                }
            }
        }
    }

    private static void um_b_237(int var0, int var1, int var2, int var3, int var4, int var5) {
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

    private static int um_j_340(int var0, int var1) {
        return getSunGlareColorFor(var0, var1, u_i_ee);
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
        um_g_315(1);
        u_i_ff = 0;
        AnimatedSprite.um_a_73(1);
        AnimatedSprite.um_b_230(0, 20);
    }

    private static void um_o_366(int var0, int var1) {
        for (int var2 = 0; var2 < AnimatedSprite.u_aas_a[var0].length; var2++) {
            short var3;
            if ((var3 = AnimatedSprite.u_aas_a[var0][var2]) >= 0 && AnimatedSprite.u_aaoh_a[var0][var2] != null) {
                AnimatedSprite.u_aaoh_a[var0][var2].um_a_79(var3 >> 10, var3 & 1023);
            }
        }

        AnimatedSprite.um_b_227(var0);
        AnimatedSprite.um_b_230(var0, 20);
    }

    final void um_f_305() {
        try {
            if (k_z_c) {
                if (gameState != 42) {
                    GameEngine.um_h_321();
                }

                k_z_c = false;
                k_i_e = 0;
                k_i_f = 0;
                um_f_307(0);
            }

            um_f_307(1);
            int screenHeight2 = DeviceConfig.screenHeight;
            int screenWidth2 = DeviceConfig.screenWidth;
            GameEngine.um_b_253(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
            um_f_307(2);
            if (k_z_b) {
                um_f_307(3);
                k_z_b = false;
                k_z_c = true;
                previousGameState = gameState;
                gameState = k_i_d;
                k_i_d = -1;
            }

            Graphics graphics = GameEngine.graphics;
            if (u_i_bk >= 0) {
                String text;
                if ((text = getSoftKeyLabel(u_i_bk)) != null) {
                    u_aoh_c[1].um_d_283(1);
                    AnimatedSprite sprite = u_aoh_c[1];
                    int var5 = u_i_bi;
                    String text2 = text;
                    Graphics g = graphics;
                    sprite.um_a_171(g, text2, 2, var5, 36, true);
                }

                if (u_i_bk == 4 && !isRaceFinished) {
                    AnimatedSprite sprite2 = menuSprites[5];
                    int screenHeight3 = DeviceConfig.screenHeight;
                    Graphics g2 = graphics;
                    sprite2.um_a_168(g2, 0, 2, screenHeight3, 0, 0, 0);
                }
            }

            String text3;
            if (u_i_bj >= 0 && (text3 = getSoftKeyLabel(u_i_bj)) != null) {
                u_aoh_c[1].um_d_283(1);
                AnimatedSprite sprite3 = u_aoh_c[1];
                int var13 = DeviceConfig.screenWidth - 2;
                int var14 = u_i_bi;
                int var15 = var13;
                String text4 = text3;
                Graphics g3 = graphics;
                sprite3.um_a_171(g3, text4, var15, var14, 40, true);
            }

            k_i_e++;
            k_i_f = k_i_f + GameEngine.frameDeltaMs;
            if (!u_z_I) {
                if (u_ox_a != null) {
                    u_ox_a.updateWithoutThread();
                }

                return;
            }

            SoundManager.update();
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
