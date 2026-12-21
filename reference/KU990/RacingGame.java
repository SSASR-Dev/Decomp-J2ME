import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class RacingGame extends GameEngine implements RainConstants, KIfc_r {
    static boolean hasSoundQuestion = false;
    static int previousGameState;
    static int gameState;
    static int k_i_d;
    static boolean k_z_b;
    static boolean k_z_c;
    static int k_i_e;
    static int k_i_f;
    static boolean k_z_d;
    public static boolean k_z_e = false;
    public static int k_i_g = -1;
    static int[] k_ai_c;
    static int stateStackDepth;
    static int k_i_i;
    static int k_i_j;
    static int k_i_k;
    static int k_i_l;
    static int k_i_m;
    static int k_i_n;
    static int k_i_o;
    static int k_i_p;
    static boolean k_z_f;
    static int k_i_q = -1;
    static int k_i_r = -1;
    static String[] k_astr_a;
    static short[] k_as_a;
    static int k_i_s;
    static int k_i_t;
    static short[] menuSelections;
    static int k_i_u;
    static int k_i_v;
    static int k_i_w;
    static int[] k_ai_d;
    static int[] k_ai_e;
    static int[] k_ai_f;
    static int k_i_x;
    static boolean k_z_g;
    static boolean k_z_h = false;
    static int k_i_y = -1;
    static boolean k_z_i = false;
    static int engineClassPercent;
    private static long k_j_g;
    private static long k_j_h;
    private static int k_i_fJ;
    private static boolean k_z_ap;
    private static boolean k_z_aq = false;
    private static final int k_i_fK = DeviceConfig.screenWidth;
    private static int[] k_ai_aZ = new int[k_i_fK];
    static int k_i_A;
    static int k_i_B;
    static int k_i_C;
    static boolean k_z_j;
    static final int k_i_D = milliToFixed(500);
    static String k_str_a;
    static String k_str_b;
    private static Image k_image_e;
    static int k_i_E;
    static final int k_i_F = DeviceConfig.screenHeight - 31;
    static int[] k_ai_g;
    static int[] k_ai_h;
    static int[][] k_aai_a;
    static int[][] k_aai_b;
    static boolean k_z_k;
    static boolean k_z_l;
    static boolean k_z_m = false;
    static String k_str_c;
    static String k_str_d;
    static boolean k_z_n;
    static final int[] k_ai_i = new int[]{150, 35, 33, 34, 82, 41};
    static final int[] k_ai_j = new int[]{17, 46, 30, 31, 32, 7};
    static final int[] k_ai_k = new int[]{158, 160, 159, 162, 163, 164};
    static int k_i_G = -1;
    static int k_i_H = 3;
    static int k_i_I = k_i_H + 2;
    static int k_i_J = -1;
    static boolean k_z_o;
    static int k_i_K;
    static int k_i_L;
    static int k_i_M;
    static boolean k_z_p = true;
    static boolean k_z_q = false;
    static boolean k_z_r = false;
    static String k_str_e = null;
    private static boolean k_z_ar = false;
    static final int[] k_ai_l = new int[]{7, 6};
    static final int[] k_ai_m = new int[]{16, 17};
    static final int[][] k_aai_c = new int[][]{{60, 61, 62, 63, 64, 65, 66, 67}};
    static String k_str_f;
    static String[] k_astr_b;
    static String k_str_g;
    static int k_i_N;
    static int k_i_O;
    static int[] k_ai_n = new int[]{93, 94, 95, 96, 101, 102, 98, 97, 99, 100};
    static byte k_b_a;
    static final int[] k_ai_o = new int[]{194, 195, 196, 198};
    static final int[] k_ai_p = new int[]{14, 14, 14, 14};
    static final int[] k_ai_q = new int[]{170, 171, 172, 173};
    static final int[] k_ai_r = new int[]{197, 30, 193, 192, 157};
    static final int[] k_ai_s = new int[]{18, 18, 14, 15, 45};
    static final int[] k_ai_t = new int[]{166, 165, 167, 168, 169};
    static final int[] k_ai_u = new int[]{14, 14, 14};
    static final int[] k_ai_v = new int[]{68, 69, 70};
    static final int[] k_ai_w = new int[]{200, 201, 202, 203};
    static int[] k_ai_x = new int[10];
    static int[] k_ai_y = new int[10];
    static final int[] k_ai_z = new int[]{8, 6, 4, 3, 2, 1};
    public static boolean k_z_s = false;
    public static int k_i_P;
    public static boolean k_z_t = false;
    public static int k_i_Q;
    static final int[][] k_aai_d = new int[][]{{71, 72, 73, 74}};
    static final int[][] k_aai_e = new int[][]{{0, 1, 2}, {3, 4, 5}, {1, 4, 6}, {2, 5, 7}};
    static int k_i_R = 0;
    static int k_i_S = 0;
    static int k_i_T;
    static int k_i_U;
    static int k_i_V;
    static final int[] k_ai_A = new int[]{12, 148, 16};
    static final int[] k_ai_B = new int[]{59, 60};
    static int k_i_W;
    static int k_i_X;
    static String k_str_h;
    static final int[] k_ai_C = new int[]{1, 5, 2, 3, 6, 8};
    static final int[] k_ai_D = new int[]{-1, 9, 34, 35, 8, 7};
    static final int[] k_ai_E = new int[]{1, 2, 3, 6, 8};
    static final int[] k_ai_F = new int[]{-1, 34, 35, 8, 7};
    static int k_i_Y = 0;
    static int k_i_Z;
    static final int[] k_ai_G = new int[]{59, 60};
    static final int[] k_ai_H = new int[]{92, 66, 22};
    static final int[] k_ai_I = new int[]{66, 22};
    static int k_i_aa;
    static boolean k_z_u;
    static String k_str_i;
    static String k_str_j;
    static int k_i_ab;
    static boolean k_z_v = false;
    static final int k_i_ac = milliToFixed(1000);
    static int k_i_ad;
    static int k_i_ae;
    static int k_i_af;
    static int[] k_ai_J = new int[6];
    static int k_i_ag;
    static int k_i_ah;
    static int k_i_ai;
    static int k_i_aj;
    static int k_i_ak;
    static boolean k_z_w = false;
    static int[] k_ai_K = new int[6];
    static int[] k_ai_L = new int[6];
    static boolean k_z_x;
    static int[] dynamicRoadObjects;
    static boolean k_z_y;
    static final int k_i_al = 120 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static int[][] k_aai_f;
    static int k_i_am;
    static int[] itemBoxLaneTargets;
    static boolean hasItemBoxInView;
    static int[][] k_aai_g;
    static int[][][] k_aaai_a;
    static final int[] k_ai_O = new int[]{39, 40, 41};
    static SimpleAudioPlayer k_oab_a;
    public static boolean k_z_A = true;
    public static boolean k_z_B = false;
    static short[][] k_aas_a;
    static short[] k_as_c;
    static short[] k_as_d;
    static byte[][][] k_aaab_a;
    static short[] k_as_e;
    static short[][] k_aas_b;
    static short[] k_as_f;
    static byte[][] k_aab_a;
    static byte[] k_ab_a;
    static byte[] k_ab_b;
    static byte[][] k_aab_b;
    static byte[][] k_aab_c;
    static byte[][] k_aab_d;
    static byte[][] k_aab_e;
    static int[][][] k_aaai_b;
    static short[] k_as_g;
    static short[][] k_aas_c;
    static short[][] k_aas_d;
    static short[] k_as_h;
    static int[] k_ai_P;
    static int k_i_an;
    static final int SHARP_CURVE_ANGLE = 40 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int DRIFT_CAMERA_YAW_MIN = 5 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int DRIFT_CAMERA_YAW_MAX = 15 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int DRIFT_CAMERA_YAW_DEFAULT = 10 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int MAX_HEADING_ANGLE = 25 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int UNUSED_ANGLE_20 = 20 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int CRASH_SPIN_ANGLE_AT_HIGH_SPEED = 3 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int CRASH_SPIN_ANGLE_AT_LOW_SPEED = 2 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int CRASH_SPIN_HIGH_SPEED = kmhToFixedMetersPerSecond(300);
    static final int CRASH_SPIN_LOW_SPEED = kmhToFixedMetersPerSecond(80);
    static final int ANGLE_UNITS_PER_RADIAN = (GameEngine.ANGLE_FULL_CIRCLE << DeviceConfig.fixedPointShift) / (GameEngine.FIXED_PI << 1);
    static final int STEERING_ASSIST_GAIN = GameEngine.FIXED_ONE * 4 / 10;
    static final int STEERING_GAIN = GameEngine.FIXED_ONE * 15 / 10;
    static final int UNUSED_FIXED_0_1 = GameEngine.FIXED_ONE * 1 / 10;
    static final int STEER_GAIN_HIGH_SPEED = kmhToFixedMetersPerSecond(320);
    static final int STEER_GAIN_MID_SPEED = kmhToFixedMetersPerSecond(200);
    static final int MIN_PLAYER_SPEED = kmhToFixedMetersPerSecond(20);
    static final int UNUSED_SPEED_50 = kmhToFixedMetersPerSecond(50);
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
    static final int CAMERA_LAG_MIN = GameEngine.fixedToInt(1087 * -(GameEngine.FIXED_HALF >> 2));
    static final int CAMERA_LAG_RELEASE_RATE = GameEngine.FIXED_ONE * 10 / 55;
    static final int CAMERA_LAG_GROW_RATE = GameEngine.FIXED_ONE / 10;
    static final int CAMERA_LAG_ACCEL_DIVISOR = GameEngine.FIXED_ONE >> 1;
    static final int CAMERA_LAG_PULL_SCALE = GameEngine.FIXED_ONE >> 2;
    static final int SHAKE_DURATION_SIDE_HIT = milliToFixed(400);
    static final int SHAKE_DURATION_HEAVY = milliToFixed(800);
    static final int SHAKE_DURATION_LIGHT = milliToFixed(250);
    static final int screenWidth = DeviceConfig.screenWidth;
    static final int screenHeight = DeviceConfig.screenHeight - 0;
    static final int screenBottom = 0 + screenHeight;
    static final int screenCenterX = 0 + screenWidth / 2;
    static final int k_i_aX = 0 + screenHeight / 2;
    private static int k_i_fL;
    private static int k_i_fM;
    static int k_i_aY;
    static int k_i_aZ;
    static int k_i_ba;
    static int[] k_ai_R;
    static final int k_i_bb = milliToFixed(8000);
    static SoundManager k_ow_a;
    static boolean k_z_C;
    static boolean k_z_D;
    static int k_i_bc;
    static int k_i_bd;
    static int k_i_be;
    static int[] k_ai_S;
    static int k_i_bf;
    static int k_i_bg;
    static int k_i_bh;
    static int[] k_ai_T;
    static int k_i_bi;
    static int timeAttackZoneStart;
    static int timeAttackZoneEnd;
    static int[] timeAttackMedalTimes;
    static int timeAttackTime;
    static boolean hasNoRecordYet;
    static int driftZoneStart;
    static int driftZoneEnd;
    static int[] driftMedalScores;
    static int driftScore;
    static final int stopAndGoPhaseTime1 = milliToFixed(6000);
    static int stopAndGoPhaseTime2 = milliToFixed(8000);
    static int STOP_AND_GO_PENALTY_COOLDOWN = milliToFixed(3000);
    static int STOP_AND_GO_PENALTY_TIME = milliToFixed(10000);
    static int stopAndGoLightFrame;
    static int stopAndGoPhaseTimer;
    static boolean isStopAndGoPenaltyActive;
    static int stopAndGoBestScore;
    static int stopAndGoViolationCount;
    static int stopAndGoTime;
    static int lastButNotLeastScore;
    static int lastButNotLeastBestScore;
    static final int[] LAST_BUT_NOT_LEAST_POINTS_BY_POSITION = new int[]{1, 2, 3, 4, 5, 6};
    static long lastButNotLeastTickMs;
    static int tutorialRingBase;
    static int tutorialStep;
    static int isFireHeldAtStart;
    static final int TUTORIAL_STEP_DONE_TIME = 500 << DeviceConfig.fixedPointShift;
    static int eventZoneStartEvent9;
    static int eventZoneEndEvent9;
    static int[] medalTimesEvent9;
    static int maybeEventTimerEvent9;
    static final int LAST_EVENT10_CONTINUE_TIME = milliToFixed(8000);
    static int eventTimerEvent10;
    static int eventPhaseTimerEvent10;
    static int eventCounterEvent10;
    static int[] medalTimesEvent10;
    static int eventStateEvent10;
    static int eventZoneStartEvent11;
    static int eventZoneEndEvent11;
    static boolean isTutorialRace;
    static int unlockedDriverFlags;
    static int unlockedTrackFlags;
    static int unlockedClassFlags;
    static int completedCupFlags;
    static int unlockedCupFlags;
    static int[] unusedSavedInts = new int[8];
    static int[] newlyUnlockedTracks;
    static int unlockedTrackMessageIndex;
    static int unlockedDriverMessageIndex;
    static int[] newlyUnlockedDrivers;
    static int[] cupMedalFlags = new int[4];
    static int newCupFlags = 0;
    static byte[] raceTrackSlot;
    static byte[] raceTrackIndex;
    static String[] raceTrackNames;
    static byte[] raceThumbnailFrame;
    static byte[] raceSecondaryImageFrame;
    static byte[] raceVariantIndex;
    static String[] raceModeNames;
    static String[] raceModeHints;
    static byte[] raceEventType;
    static int currentRaceIndex;
    static int raceCount;
    static int selectedEventCategory;
    static int ringLimit;
    static final int[] k_ai_ad = new int[]{9, 9, 13, 15, 16};
    static int k_i_ca;
    static boolean areCheatsEnabled;
    static boolean isInstantFinishArmed;
    static boolean isInstantFinishLocked;
    static short[][] introCameraPaths;
    static int introPathIndex;
    static int introKeyframe;
    static boolean isVibrationEnabled;
    public static StringBuffer numberBuffer;
    static final int START_BOOST_MAX_CHARGE = milliToFixed(1000);
    static int countdownTimerMs;
    static int startCountdownRemainingMs;
    static int countdownSoundTimerMs;
    static int startBoostCharge;
    static boolean k_z_L;
    static boolean k_z_M;
    static boolean k_z_N;
    static final int[] k_ai_ae = new int[]{milliToFixed(400)};
    static final int[] k_ai_af = new int[]{25 * GameEngine.ANGLE_FULL_CIRCLE / 360};
    static int k_i_ci;
    private static int k_i_fN;
    static int k_i_cj;
    static int k_i_ck;
    static int k_i_cl;
    static int k_i_cm;
    static int k_i_cn;
    static int k_i_co;
    static int k_i_cp;
    static int k_i_cq;
    private static short[][][] k_aaas_b;
    private static int[] k_ai_ba;
    private static int k_i_fO;
    private static int k_i_fP;
    private static int k_i_fQ;
    private static int k_i_fR;
    private static int k_i_fS;
    private static short[] k_as_p;
    static final int k_i_cr = DeviceConfig.screenHeight - 20;
    static int k_i_cs = 0;
    static final int STEERING_SMOOTH_LIMIT = milliToFixed(3000);
    static short[] maybeTrackShortGroups;
    static SpriteAnimator movingHazardAnimator;
    static AlphaSpriteAnimator[] hazardEffectAnimators;
    static int movingHazardLateralA;
    static int movingHazardLateralB;
    static int movingHazardSpeedA;
    static int movingHazardSpeedB;
    static int movingHazardObjectType;
    static int hazardAnimationId;
    static int[][] k_aai_i;
    static Image[] k_aimage_a;
    static Image k_image_a;
    static final int[] k_ai_ag = new int[]{6, 6, 8, 3, 8, 2, 5, 5, 7, 3, 6, 4, 3, 5, 4, 8, 1, 6, 6, 3, 9, 6, 4, 7, 2, 9, 1, 2, 7, 2};
    static int k_i_cA;
    static int k_i_cB;
    static boolean k_z_O;
    static final int ITEM_FLASH_LAST_TIME = milliToFixed(400);
    static final int ITEM_FLASH_PERIOD = ITEM_FLASH_LAST_TIME >> 1;
    static int weatherTimer;
    static int resultLateral;
    static int resultProgress;
    static int resultSegment;
    static int convertedLateral;
    static int convertedProgress;
    static final int k_i_cK = 127 << DeviceConfig.fixedPointShift;
    static final int k_i_cL = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    static final int k_i_cM = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    static final int k_i_cN = 67 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    static final int k_i_cO = k_i_cM / 2;
    static int[][][] k_aaai_c;
    static int k_i_cP;
    static Image k_image_b = null;
    static Graphics k_graphics_a = null;
    public static int sceneryRangeMin;
    public static int sceneryRangeMax;
    static int k_i_cS;
    static int k_i_cT;
    private static boolean k_z_as;
    private static int k_i_fT;
    static final int k_i_cU = DeviceConfig.screenWidth;
    static final int k_i_cV = DeviceConfig.screenHeight;
    static int k_i_cW = -1;
    static int k_i_cX = -1;
    static int k_i_cY = -1;
    static int k_i_cZ = -1;
    static int k_i_da = -1;
    static int k_i_db = -1;
    static int k_i_dc = -1;
    static int k_i_dd = -1;
    static int k_i_de = -1;
    static int k_i_df = -1;
    static boolean k_z_P = false;
    static int[] k_ai_ah = new int[4];
    static boolean k_z_Q = false;
    static boolean k_z_R = false;
    static boolean k_z_S = false;
    static boolean k_z_T = false;
    static int[][] k_aai_j;
    static int[] k_ai_ai;
    static int k_i_dg = 8;
    public static int k_i_dh = 0;
    static int[][] k_aai_k;
    static int[] k_ai_aj = null;
    static boolean k_z_U = false;
    static int[][] k_aai_l;
    static boolean k_z_V = false;
    static int[][] k_aai_m;
    static int k_i_di = -1;
    static int[][] k_aai_n;
    static int[][] k_aai_o;
    static int[][] k_aai_p;
    static int[] k_ai_ak;
    static int[][] k_aai_q;
    static int k_i_dj = 5;
    static int k_i_dk = 5;
    static final int k_i_dl = DeviceConfig.screenWidth / 10;
    public static int k_i_dm = 0;
    public static boolean k_z_W = false;
    public static boolean k_z_X = false;
    static boolean isInRaceMenu;
    static String k_str_k;
    static Image[] k_aimage_b;
    static AnimatedSprite[] k_aok_a;
    static AnimatedSprite[] menuSprites;
    static AnimatedSprite[] raceSprites;
    static boolean isScreenDirty;
    static int maybeCameraPresetParam;
    static int appliedCameraHeight;
    static int targetCameraYaw;
    static int previousCameraYaw;
    static int cameraYaw;
    static int cameraYawExtra;
    static int cameraPitch;
    static int cameraPitchOffset;
    static int cameraSegment;
    static int cameraProgress;
    static int cameraLateral;
    static int maybeSmoothedPlayerValue;
    static int backgroundYawAccum;
    static int backgroundPitchAccum;
    static int maybeCameraPreset;
    static int cameraHeight;
    static int cameraDistanceBehind;
    static int maybeBoostCameraLag;
    static int lapCount;
    static int[] k_ai_al;
    static short[] k_as_j;
    static int[] k_ai_am;
    static Image[] k_aimage_c;
    static int k_i_dG;
    static int k_i_dH;
    static int k_i_dI;
    static Image[][] k_aaimage_a;
    static int roadHalfWidth;
    static int shoulderWidth;
    static int maybeOverlayColor;
    static byte laneDivisions;
    static short[] k_as_k;
    static int laneWidth;
    static int segmentCount;
    static int totalSegments;
    static int objectSlotsPerSegment;
    static int[] segmentCurve;
    static int[] segmentSlope;
    static byte[] segmentRoadFlags;
    static int[] trackLongTableA;
    static int[] trackLongPairTable;
    static int[] maybeBranchTableA;
    static int[] maybeBranchTableB;
    static int[][] trackNameTextIds;
    static int[][] trackInfoB;
    static int[][] trackInfoC;
    static int[][] trackInfoD;
    static int[][] trackInfoE;
    static int[][] trackInfoF;
    static int[][] trackInfoG;
    static int[][] trackInfoH;
    static int[][] trackInfoI;
    static int[][] trackInfoJ;
    static int[][][] eventParams;
    static int[][][] eventLapBonus;
    static int[][] eventLapBonusCount;
    static int[][][] eventCollectibles;
    static int[][] eventCollectibleCount;
    static int[][][] eventExtraInts;
    static int[][] eventExtraIntCount;
    static byte[][][] eventsByType;
    static int[] slotSegmentIndex;
    static int[] slotCameraX;
    static int[] slotCameraDepth;
    static int[] maybeSlotCameraY;
    static int[] slotDirX;
    static int[] slotDirZ;
    static int[] slotDirY;
    static int[] k_ai_aA;
    static int[] k_ai_aB;
    static int[] k_ai_aC;
    static int[] k_ai_aD;
    static short[] k_as_l;
    static RaceEntity[][] k_aaos_a;
    static int k_i_dQ;
    static int[] k_ai_aE;
    static int[] k_ai_aF;
    static int[] k_ai_aG;
    static int[] k_ai_aH;
    static int[] k_ai_aI;
    static int[] k_ai_aJ;
    static int k_i_dR;
    static int[] k_ai_aK;
    static short[][][] k_aaas_a;
    static short[][] k_aas_f;
    static int k_i_dS;
    static int[] k_ai_aL;
    static int[][] k_aai_E;
    static byte[] k_ab_j;
    static int k_i_dT;
    static int[] k_ai_aM;
    static int[] k_ai_aN;
    static int[] k_ai_aO;
    static byte[] maybeSegmentByteN;
    static int trackWord80;
    static int trackSmallTableCount;
    static byte[] trackSmallTableBytes;
    static short[] trackSmallTableShorts;
    static short[] segmentObjects;
    static byte[] itemBoxCollectedMask;
    static byte[] ringCollectedMask;
    static int[] segmentHazardHit;
    static byte[] segmentSurfaceStyle;
    static byte[] maybeSegmentByteS;
    static int[] slotHeading;
    static byte[] segmentRoadsideImage;
    static int k_i_dW;
    static int k_i_dX;
    static int k_i_dY;
    static int k_i_dZ;
    static int k_i_ea;
    static int k_i_eb;
    static int k_i_ec;
    static int k_i_ed;
    static int k_i_ee;
    static int k_i_ef;
    static int k_i_eg;
    static int k_i_eh;
    static int k_i_ei;
    static int k_i_ej;
    static int k_i_ek;
    static int k_i_el;
    static int[] k_ai_aR;
    static int k_i_em;
    static int[][] k_aai_F;
    static RaceEntity playerRacer;
    static int postDriftLeanFrame;
    static int postDriftLeanDirection;
    static RaceEntity[] racers;
    static RaceEntity[] itemProjectiles;
    static int[] racerGridOrder;
    static int raceStartPhase;
    static int playerSpriteId;
    static int playerSecondarySpriteId;
    static boolean isSharpCurveAhead;
    static boolean isRaceLoaded;
    static int frameDeltaFixed;
    static int raceFrameCount;
    static boolean[] menuSpriteRequired;
    static int[] menuSpriteLoadOptions;
    static boolean[] soundLoaded;
    static boolean[] raceSpriteFlags;
    static int[] scanlineBuffer;
    static AnimatedSprite hudSprite61;
    static int[] racerTotalTimes;
    static int aiDifficultyPercent;
    static int k_i_ev;
    static int k_i_ew;
    static long k_j_b;
    static int k_i_ex;
    static int driftCameraYaw;
    static int screenShakeDuration;
    static int screenShakeTimer;
    static int screenShakeX;
    static int screenShakeY;
    static int screenShakeDirection;
    static int screenShakeStrength;
    static int viewOffsetX;
    static int viewOffsetY;
    static int viewLeft;
    static int viewTop;
    static int viewWidth;
    static int viewHeight;
    static int viewBottom;
    static int viewTopY;
    static int viewLeftX;
    static int cameraPresetValue;
    static boolean isScreenOffsetApplied;
    static boolean isRaceFinished;
    static boolean isEventSuccess;
    static int[] medalTimesMs;
    static int[] lapTimes;
    static int maybeLapTimeDisplayTimer;
    static boolean isTimerRunning;
    static int lapTimeBlinkTimer;
    static int bestLapTime;
    static boolean maybeDrawMenuBackgroundOverRace;
    static Image menuBackgroundImage;
    static int weatherChanceType2;
    static int weatherClearThreshold;
    static int weatherChanceType3;
    static int weatherParamMin;
    static int weatherParamMax;
    static int weatherIntensity;
    static int maybeTrackLoadRandomValue;
    static int currentSurfaceType;
    static short[] maybeTrackTriples;
    static int SLOPE_FIXED_ONE;
    public static boolean isMenuRepaintRequested = false;
    private static boolean isMoreGamesNew = true;
    static byte[] maybeSegmentFlagsU;
    private static int lastLeftStripColor;
    private static int lastRightStripColor;
    static int[] maybeLayoutOffsetTable = null;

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

    private static void km_q_692() {
        gameState = 1;
        previousGameState = -1;
        k_i_d = -1;
        k_z_b = false;
        k_z_c = true;
        k_i_e = 0;
        k_i_f = 0;
    }

    private static void requestState(int var0) {
        k_i_d = var0;
        k_z_b = true;
    }

    private static void km_k_648(int var0) throws Exception {
        switch (gameState) {
            case -1:
                stateExit(var0);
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
                km_B_8(var0);
                break;
            case 2:
                stateLegalScreens(var0);
                break;
            case 3:
                stateSoundPrompt(var0);
                break;
            case 4:
                km_E_20(var0);
                break;
            case 5:
                km_F_24(var0);
                break;
            case 6:
                km_H_32(var0);
                break;
            case 7:
                km_I_36(var0);
                break;
            case 8:
                km_J_40(var0);
                break;
            case 9:
                km_K_43(var0);
                break;
            case 10:
                stateConfirmReset(var0);
                break;
            case 12:
                km_N_52(var0);
                break;
            case 14:
                km_O_55(var0);
                break;
            case 15:
                km_P_58(var0);
                break;
            case 16:
                stateCupSelect(var0);
                break;
            case 17:
                km_Q_61(var0);
                break;
            case 18:
                stateClassSelect(var0);
                break;
            case 30:
                km_T_70(var0);
                break;
            case 31:
                km_U_73(var0);
                break;
            case 32:
                stateAbout(var0);
                break;
            case 33:
                km_W_78(var0);
                break;
            case 34:
                km_Y_82(var0);
                break;
            case 35:
                stateInGameHelp(var0);
                break;
            case 36:
                km_Z_84(var0);
                break;
            case 37:
                km_ai_371(var0);
                break;
            case 38:
                km_aa_355(var0);
                break;
            case 39:
                stateRaceGridIntro(var0);
                break;
            case 40:
                km_ac_359(var0);
                break;
            case 41:
                km_ad_361(var0);
                break;
            case 42:
                km_ae_363(var0);
                break;
            case 43:
                km_ah_369(var0);
                break;
            case 45:
                stateConfirmTutorial(var0);
                break;
            case 46:
                stateMoreGames(var0);
        }

        raceFrameCount++;
    }

    private static void km_r_698() throws Exception {
        if (k_z_c) {
            if (gameState != 42) {
                GameEngine.km_l_654();
            }

            k_z_c = false;
            k_i_e = 0;
            k_i_f = 0;
            km_k_648(0);
        }

        km_k_648(1);
        int screenHeight2 = DeviceConfig.screenHeight;
        int screenWidth2 = DeviceConfig.screenWidth;
        GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
        km_k_648(2);
        if (k_z_b) {
            km_k_648(3);
            k_z_b = false;
            k_z_c = true;
            previousGameState = gameState;
            gameState = k_i_d;
            k_i_d = -1;
        }

        paintFrame(GameEngine.graphics);
        k_i_e++;
        k_i_f = k_i_f + GameEngine.frameDeltaMs;
        if (k_z_A) {
            SoundManager.km_b_407();
        } else if (k_oab_a != null) {
            k_oab_a.updateWithoutThread();
        }

        km_bI_470();
        Thread.sleep(5L);
    }

    public final void km_a_87() {
        if (!k_z_e) {
            k_z_e = true;

            try {
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (isSoundPlaying(0)) {
                    k_i_g = km_a_85();
                } else {
                    k_i_g = -1;
                }

                km_k_648(5);
                km_c_513();
                SoundManager.postRelease(0);
            } catch (Exception e) {
            }

            super.km_a_87();
        }
    }

    public final void resume() {
        if (k_z_e) {
            try {
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (gameState != 42 && km_g_603(k_i_g)) {
                    playSound(0, k_i_g, false);
                }

                km_k_648(4);
            } catch (Exception e) {
            }

            k_z_e = false;
            super.resume();
        }
    }

    private static void km_s_704() {
        k_ai_c = new int[32];
        stateStackDepth = 0;
    }

    private static void km_l_657(int var0) {
        if (stateStackDepth < 32) {
            requestState(var0);
            k_ai_c[stateStackDepth++] = var0;
        }
    }

    private static void km_t_710() {
        if (stateStackDepth > 0) {
            requestState(k_ai_c[--stateStackDepth - 1]);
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
            km_t_710();
        } else {
            km_l_657(var0);
        }
    }

    static int getStackedState(int var0) {
        return var0 <= 32 && var0 > 0 ? k_ai_c[var0 - 1] : 0;
    }

    private static void km_n_673(int var0) {
        k_z_f = false;
        k_i_n = 0;
        k_i_j = 0;
        k_i_k = 0;
        k_i_i = var0;
        k_i_l = getLoadStepCount(k_i_i);
        k_i_m = km_A_3(k_i_i);
    }

    private static void km_a_105(int var0, int var1) {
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

    private static int km_A_3(int var0) {
        if ((var0 & 2) != 0) {
            return 283;
        } else if ((var0 & 4) != 0) {
            return 170;
        } else {
            return (var0 & 8) != 0 ? 283 : 0;
        }
    }

    private static boolean km_i_624() {
        return k_z_f;
    }

    private static void km_u_716() throws Exception {
        if ((k_i_i & 2) != 0) {
            km_g_609(false);
        } else if ((k_i_i & 8) != 0) {
            km_g_609(true);
        } else if ((k_i_i & 4) != 0) {
            km_ap_384();
        }

        if (!k_z_f) {
            k_i_n++;
            k_i_j++;
            boolean var0;
            if (var0 = k_i_j >= k_i_l) {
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
                    return;
                }

                k_i_j = 0;
                k_i_l = getLoadStepCount(k_i_i);
            }
        }
    }

    private static AnimatedSprite loadSprite(int var0, int var1, int var2, boolean var3, boolean var4) {
        return loadSpriteImpl(var0, var1, var2, var3, var4);
    }

    private static AnimatedSprite loadSpriteImpl(int var0, int var1, int var2, boolean var3, boolean var4) {
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).load(GameEngine.readPackEntry(var0), 0);

        for (int var6 = 0; var1 >> var6 != 0; var6++) {
            if ((var1 >> var6 & 1) != 0) {
                if (var2 != 255) {
                    int[] ints = sprite.palettes[var6];

                    for (int var8 = 0; var8 < ints.length; var8++) {
                        if (ints[var8] != 16253176) {
                            ints[var8] &= 16777215;
                            ints[var8] |= var2 << 24;
                        }
                    }
                }

                if (var3) {
                    sprite.buildModuleImages(var6, 0, -1, -1);
                }
            }
        }

        if (var1 == 0 && var3) {
            sprite.buildModuleImages(0, 0, -1, -1);
        }

        if (var3 && var4) {
            sprite.releasePixelData();
        }

        return sprite;
    }

    private static void initSoundSystem() {
        try {
            GameEngine.loadMimeTypeTable("/0");
            SoundManager.init(28);
            SoundManager.setMasterVolume(100);
        } catch (Exception e) {
        }
    }

    private static void markSpriteForRace(int var0, boolean var1) {
        markSpriteForRaceEx(var0, var1, false);
    }

    private static void markSpriteForRaceEx(int var0, boolean var1, boolean var2) {
        raceSpriteFlags[var0 << 2] = true;
        raceSpriteFlags[(var0 << 2) + 1] = var1;
        raceSpriteFlags[(var0 << 2) + 2] = var2;
    }

    private static void km_c_531(int var0, boolean var1) throws Exception {
        raceSprites[var0] = loadSpriteSimple(var0, var1, 0, -1);
    }

    private static void unloadRaceSprite(int var0) {
        raceSprites[var0] = null;
    }

    private static void requireMenuSprite(int var0) {
        if (var0 >= 0) {
            menuSpriteRequired[var0] = true;
        }
    }

    private static void requireMenuSpriteWith(int var0, int var1, boolean var2, boolean var3) {
        if (var0 >= 0) {
            if (var0 == 72) {
                var2 = true;
                var3 = true;
            }

            int var4;
            var1 = (var4 = var1 & 65535) | (var2 ? 65536 : 0) | (var3 ? 131072 : 0);
            menuSpriteRequired[var0] = true;
            menuSpriteLoadOptions[var0] = var1;
        }
    }

    private static void prepareRequiredSprite(int var0) {
        if (var0 >= 0) {
            AnimatedSprite sprite = menuSprites[var0];
            int var2;
            boolean var3 = ((var2 = menuSpriteLoadOptions[var0]) & 65536) != 0;
            boolean var4 = (var2 & 131072) != 0;
            var2 &= 65535;

            for (int var5 = 0; var2 >> var5 != 0; var5++) {
                if ((var2 >> var5 & 1) != 0 && var3) {
                    sprite.buildModuleImages(var5, 0, -1, -1);
                }
            }

            if (var2 == 0 && var3) {
                sprite.buildModuleImages(0, 0, -1, -1);
            }

            if (var3 && var4) {
                sprite.releasePixelData();
            }
        }
    }

    private static AnimatedSprite loadSpriteSimple(int var0, boolean var1, int var2, int var3) {
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).load(GameEngine.readPackEntry(var0), 0);
        if (var1) {
            for (int var5 = 0; var5 < sprite.paletteCount; var5++) {
                sprite.buildModuleImages(var5, var2, var3, -1);
            }

            sprite.releasePixelData();
        }

        return sprite;
    }

    private static void km_d_560(int var0, boolean var1) {
        menuSprites[var0] = loadSpriteSimple(var0, var1, 0, -1);
    }

    private static void prepareMenuSprite(int var0) {
        menuSprites[var0].buildModuleImages(0, 0, -1, -1);
        menuSprites[var0].releasePixelData();
    }

    private static void unloadMenuSprite(int var0) {
        if (var0 >= 0) {
            if (menuSprites[var0] != null) {
                menuSprites[var0].releaseTables();
            }

            menuSprites[var0] = null;
        }
    }

    private static void loadSoftKeyLabels() {
        k_astr_a = new String[4];
        k_astr_a[0] = GameEngine.getString(1);
        k_astr_a[1] = GameEngine.getString(0);
        k_astr_a[2] = GameEngine.getString(2);
        k_astr_a[3] = GameEngine.getString(5);
    }

    private static void km_b_419(int var0, int var1) {
        k_i_r = var0;
        k_i_q = var1;
    }

    private static String getSoftKeyLabel(int var0) {
        return var0 < 4 && var0 > -1 ? k_astr_a[var0] : null;
    }

    private static void paintFrame(Graphics g) {
        if (k_i_r >= 0) {
            String text;
            if (km_I_34() && (text = getSoftKeyLabel(k_i_r)) != null) {
                km_F_22();
                AnimatedSprite sprite = menuSprites[74];
                int var3 = k_aai_q[0][0];
                int var4 = k_aai_q[0][1];
                int var5 = var3;
                int var6 = k_i_dj;
                Graphics g2 = g;
                sprite.drawFrame(g2, var6, var5, var4, 0, 0, 0);
                k_aok_a[1].setCurrentPalette(1);
                sprite = k_aok_a[1];
                var3 = k_aai_q[0][0] + k_aai_q[0][2] >> 1;
                int var8 = DeviceConfig.screenHeight - k_aai_q[0][3] / 2;
                int var9 = var3;
                String text2 = text;
                Graphics g3 = g;
                sprite.drawString(g3, text2, var9, var8, 3, true);
            }

            if (k_i_r == 4 && !isRaceFinished) {
                AnimatedSprite sprite2 = menuSprites[74];
                int var13 = k_ai_ai[0];
                int var14 = k_ai_ai[1];
                int var15 = var13;
                int var16 = k_i_dg;
                Graphics g4 = g;
                sprite2.drawFrame(g4, var16, var15, var14, 0, 0, 0);
            }
        }

        String text3;
        if (k_i_q >= 0 && km_G_26() && (text3 = getSoftKeyLabel(k_i_q)) != null) {
            km_J_38();
            AnimatedSprite sprite3 = menuSprites[74];
            int var20 = k_aai_q[1][0];
            int var21 = k_aai_q[1][1];
            int var22 = var20;
            int var23 = k_i_dk;
            Graphics g5 = g;
            sprite3.drawFrame(g5, var23, var22, var21, 0, 0, 0);
            k_aok_a[1].setCurrentPalette(1);
            sprite3 = k_aok_a[1];
            var20 = DeviceConfig.screenWidth - (DeviceConfig.screenWidth - k_aai_q[1][0] >> 1);
            int var25 = DeviceConfig.screenHeight - k_aai_q[1][3] / 2;
            int var26 = var20;
            String text4 = text3;
            Graphics g6 = g;
            sprite3.drawString(g6, text4, var26, var25, 3, true);
        }

        if (km_j_635()) {
            km_b_449(g);
        }
    }

    private static void km_b_449(Graphics g) {
        String text;
        if ((text = getSoftKeyLabel(3)) != null) {
            km_F_22();
            AnimatedSprite sprite = menuSprites[74];
            int var3 = k_aai_q[0][0];
            int var4 = k_aai_q[0][1];
            int var5 = var3;
            int var6 = k_i_dj;
            Graphics g2 = g;
            sprite.drawFrame(g2, var6, var5, var4, 0, 0, 0);
            k_aok_a[1].setCurrentPalette(1);
            sprite = k_aok_a[1];
            var3 = k_aai_q[0][0] + k_aai_q[0][2] >> 1;
            int var8 = DeviceConfig.screenHeight - k_aai_q[0][3] / 2;
            int var9 = var3;
            String text2 = text;
            Graphics g3 = g;
            sprite.drawString(g3, text2, var9, var8, 3, true);
        }
    }

    private static boolean km_j_635() {
        return selectedEventCategory == 6 && gameState == 42;
    }

    private static void drawMenuBackground(int var0) {
        if ((var0 & 1) != 0) {
            drawBackgroundStripes(0, DeviceConfig.screenHeight / 14 + 1);
        }
    }

    private static void drawBackgroundStripes(int var0, int var1) {
        for (int var2 = 0; var2 < var1; var2++) {
            int var3 = var0 + var2 * 14;
            Image menuBackgroundImage2 = menuBackgroundImage;
            GameEngine.drawImage(GameEngine.graphics, menuBackgroundImage2, 0, var3, 20);
        }
    }

    private static void km_u_719(int var0) {
        if (k_as_a == null) {
            k_as_a = new short[32];
        } else {
            for (int var1 = 0; var1 < 32; var1++) {
                k_as_a[var1] = 0;
            }
        }

        k_i_K = var0;
        k_i_s = 0;
        k_i_t = var0;
        k_z_o = false;
        km_Q_59();
    }

    private static void km_v_725(int var0) {
        if (var0 >= k_i_t && k_i_t != 0) {
            var0 %= k_i_t;
        }

        k_i_s = var0;
        km_Q_59();
    }

    private static boolean handleMenuInput(int var0, int var1, int var2) {
        return km_a_143(var0, var1, var2, false, false);
    }

    private static boolean handleMenuInputWithFlag(int var0, int var1, int var2, boolean var3) {
        return km_a_143(var0, var1, var2, var3, false);
    }

    private static boolean km_a_144(int var0, int var1, int var2, boolean var3, boolean var4, boolean var5) {
        return km_a_143(var0, var1, var2, var3, var4);
    }

    private static boolean km_a_143(int var0, int var1, int var2, boolean var3, boolean var4) {
        km_bK_472();
        int justReleasedKey = GameEngine.getJustReleasedKey();
        if (var3) {
            switch (justReleasedKey) {
                case 1:
                case 8:
                    justReleasedKey = 3;
                    break;
                case 2:
                case 14:
                    justReleasedKey = 4;
                    break;
                case 3:
                case 10:
                    justReleasedKey = 1;
                    break;
                case 4:
                case 12:
                    justReleasedKey = 2;
                case 5:
                case 6:
                case 7:
                case 9:
                case 11:
                case 13:
            }
        }

        boolean keyHeld = GameEngine.isKeyHeld(18) || GameEngine.isKeyHeld(5) || GameEngine.isKeyHeld(11) || km_F_22();
        boolean var7 = false;
        var7 = k_z_S;
        if ((var1 & 1) != 0) {
            if (keyHeld || justReleasedKey != 1 && justReleasedKey != 8) {
                if (keyHeld || justReleasedKey != 2 && justReleasedKey != 14) {
                    if (keyHeld || justReleasedKey != 3 && justReleasedKey != 10 && !k_z_T) {
                        if (!keyHeld && (justReleasedKey == 4 || justReleasedKey == 12 || k_z_T) && var0 > 1) {
                            k_as_a[k_i_s] = (short)((k_as_a[k_i_s] + 1) % var0);
                            var7 = true;
                        }
                    } else if (var0 > 1) {
                        k_as_a[k_i_s] = (short)((k_as_a[k_i_s] - 1 + var0) % var0);
                        var7 = true;
                    }
                } else {
                    if (!km_i_627(1)) {
                        k_i_s = (k_i_s + 1) % k_i_t;
                    }

                    var7 = true;
                }
            } else {
                if (!km_i_627(0)) {
                    k_i_s = (k_i_s - 1 + k_i_t) % k_i_t;
                }

                var7 = true;
            }

            if (var7) {
                isScreenDirty = true;
                if (gameState != 6 && gameState != 33 && gameState != 17 && gameState != 15) {
                    km_L_44();
                    k_i_M = 0;
                }

                k_i_W = 145;
            }
        }

        if ((var1 & 2) == 0 || justReleasedKey != 18 && justReleasedKey != 5 && justReleasedKey != 11 && !k_z_T && !km_F_22()) {
            if ((var1 & 4) != 0 && justReleasedKey == 19 || km_J_38()) {
                km_t_710();
                k_i_M = 0;
            }

            return false;
        } else {
            if ((var2 & 2) != 0 && gameState != 30 && gameState != 34 && (!k_z_h || gameState != 33 || k_i_s != 0)) {
                km_a_148(0, 25, false, 0);
            }

            k_i_M = 0;
            return true;
        }
    }

    private static void km_w_730(int var0) {
        k_i_v = 0;
        k_i_w = var0;
    }

    private static void km_a_172(int var0, int[] ints) {
        k_i_ba = var0;
        k_ai_R = ints;
    }

    private static void km_x_735(int var0) {
        k_i_v = var0;
        isScreenDirty = true;
    }

    private static boolean handlePopupNavigation(int var0, int var1) {
        return km_a_147(var0, var1, false);
    }

    private static boolean km_a_147(int var0, int var1, boolean var2) {
        km_bJ_471();
        int justReleasedKey = GameEngine.getJustReleasedKey();
        if (var2) {
            switch (justReleasedKey) {
                case 1:
                case 8:
                    justReleasedKey = 3;
                    break;
                case 2:
                case 14:
                    justReleasedKey = 4;
                    break;
                case 3:
                case 10:
                    justReleasedKey = 1;
                    break;
                case 4:
                case 12:
                    justReleasedKey = 2;
                case 5:
                case 6:
                case 7:
                case 9:
                case 11:
                case 13:
            }
        }

        boolean keyHeld = GameEngine.isKeyHeld(18) || GameEngine.isKeyHeld(5) || GameEngine.isKeyHeld(11) || km_F_22();
        boolean var5 = false;
        var5 = k_z_Q;
        if ((var0 & 1) != 0) {
            if (keyHeld || justReleasedKey != 1 && justReleasedKey != 8) {
                if (!keyHeld && (justReleasedKey == 2 || justReleasedKey == 14) && k_i_w > 1) {
                    k_i_v = (k_i_v + 1) % k_i_w;
                    var5 = true;
                }
            } else if (k_i_w > 1) {
                k_i_v = (k_i_v - 1 + k_i_w) % k_i_w;
                var5 = true;
            }

            if (var5) {
                isScreenDirty = true;
            }
        }

        if ((var0 & 2) == 0 || justReleasedKey != 18 && justReleasedKey != 5 && justReleasedKey != 11 && !k_z_R && !km_F_22()) {
            if ((var0 & 4) != 0 && justReleasedKey == 19 || km_J_38()) {
                km_t_710();
            }

            return false;
        } else {
            if ((var1 & 2) != 0) {
                if (gameState != 30 && gameState != 34) {
                    km_a_148(0, 25, false, 0);
                }

                try {
                    Thread.sleep(200L);
                } catch (InterruptedException var6) {
                    var6.printStackTrace();
                }
            }

            return true;
        }
    }

    private static void saveModeRecords() {
        if (k_ai_e != null) {
            byte[] bytes;
            (bytes = new byte[k_ai_e.length * 4 + k_ai_f.length * 4 + 1])[0] = (byte)(k_ai_e.length + k_ai_f.length);

            for (int var1 = 0; var1 < k_ai_e.length; var1++) {
                writeIntLE(bytes, 1 + var1 * 4, k_ai_e[var1]);
            }

            for (int var2 = 0; var2 < k_ai_f.length; var2++) {
                writeIntLE(bytes, 1 + var2 * 4 + k_ai_e.length * 4, k_ai_f[var2]);
            }

            GameEngine.saveRms("Sonic_Racing_Mode_Record", bytes);
        }
    }

    private static void loadModeRecords() {
        byte[] bytes = GameEngine.loadRms("Sonic_Racing_Mode_Record");
        if (k_ai_e != null) {
            if (bytes != null && bytes[0] == k_ai_e.length + k_ai_f.length) {
                for (int var1 = 0; var1 < k_ai_e.length; var1++) {
                    k_ai_e[var1] = readIntLE(bytes, 1 + var1 * 4);
                }

                for (int var2 = 0; var2 < k_ai_f.length; var2++) {
                    k_ai_f[var2] = readIntLE(bytes, 1 + var2 * 4 + k_ai_e.length * 4);
                }
            } else {
                saveModeRecords();
            }
        }
    }

    private static void saveTimeAttackRecords() {
        if (k_ai_d != null) {
            byte[] bytes;
            (bytes = new byte[k_ai_d.length * 4 + 1])[0] = (byte)k_ai_d.length;

            for (int var1 = 0; var1 < k_ai_d.length; var1++) {
                writeIntLE(bytes, 1 + var1 * 4, k_ai_d[var1]);
            }

            GameEngine.saveRms("Sonic_Racing_Time_Attack", bytes);
        }
    }

    private static void loadTimeAttackRecords() {
        byte[] bytes = GameEngine.loadRms("Sonic_Racing_Time_Attack");
        if (k_ai_d != null) {
            if (bytes != null && bytes[0] == k_ai_d.length) {
                for (int var1 = 0; var1 < k_ai_d.length; var1++) {
                    k_ai_d[var1] = readIntLE(bytes, 1 + var1 * 4);
                }
            } else {
                saveTimeAttackRecords();
            }
        }
    }

    private static void saveGameData() {
        byte[] bytes;
        (bytes = new byte[SaveRecordLayout.RECORD_SIZE])[0] = (byte)SaveRecordLayout.RECORD_SIZE;
        bytes[1] = (byte)k_i_x;
        writeIntLE(bytes, 2, unlockedDriverFlags);
        writeIntLE(bytes, 6, unlockedTrackFlags);
        writeIntLE(bytes, 10, unlockedClassFlags);
        bytes[14] = (byte)k_i_cj;
        bytes[15] = (byte)k_i_ck;
        writeIntLE(bytes, 16, completedCupFlags);
        bytes[17] = (byte)(isMoreGamesNew ? 1 : 0);
        writeIntLE(bytes, 19, unlockedCupFlags);

        for (int var1 = 0; var1 < 8; var1++) {
            writeIntLE(bytes, 23 + var1 * 4, unusedSavedInts[var1]);
        }

        for (int var2 = 0; var2 < cupMedalFlags.length; var2++) {
            writeIntLE(bytes, 55 + var2 * 4, cupMedalFlags[var2]);
        }

        writeIntLE(bytes, SaveRecordLayout.NEW_CUP_FLAGS_OFFSET, newCupFlags);
        bytes[SaveRecordLayout.VIBRATION_FLAG_OFFSET] = (byte)(km_x_733() ? 1 : 0);
        GameEngine.saveRms("Sonic_Racing", bytes);
    }

    private static boolean loadSaveData() throws Exception {
        byte[] bytes;
        if ((bytes = GameEngine.loadRms("Sonic_Racing")) == null) {
            km_aM_337();
            saveGameData();
            return false;
        }

        if (bytes[0] != SaveRecordLayout.RECORD_SIZE) {
            km_aM_337();
            saveGameData();
            return false;
        }

        k_i_x = bytes[1];
        unlockedDriverFlags = readIntLE(bytes, 2);
        unlockedTrackFlags = readIntLE(bytes, 6);
        unlockedClassFlags = readIntLE(bytes, 10);
        k_i_cj = bytes[14];
        k_i_ck = bytes[15];
        completedCupFlags = readIntLE(bytes, 16);
        isMoreGamesNew = bytes[17] > 0;
        unlockedCupFlags = readIntLE(bytes, 19);

        for (int var1 = 0; var1 < 8; var1++) {
            unusedSavedInts[var1] = readIntLE(bytes, 23 + var1 * 4);
        }

        for (int var2 = 0; var2 < cupMedalFlags.length; var2++) {
            cupMedalFlags[var2] = readIntLE(bytes, 55 + var2 * 4);
        }

        newCupFlags = readIntLE(bytes, SaveRecordLayout.NEW_CUP_FLAGS_OFFSET);
        km_i_632(bytes[SaveRecordLayout.VIBRATION_FLAG_OFFSET] == 1);
        return true;
    }

    private static void writeIntLE(byte[] bytes, int var1, int var2) {
        for (int var3 = 0; var3 < 4; var3++) {
            bytes[var1 + var3] = (byte)(var2 & 0xFF);
            var2 >>= 8;
        }
    }

    private static int readIntLE(byte[] bytes, int var1) {
        int var2 = 0;

        for (int var3 = 0; var3 < 4; var3++) {
            var2 += (bytes[var1 + var3] & 255) << 8 * var3;
        }

        return var2;
    }

    private static void km_a_260(boolean var0) {
        k_z_g = var0;
    }

    private static boolean km_l_655() {
        return k_z_g;
    }

    private static boolean isSoundPlaying(int var0) {
        if (km_l_655()) {
            try {
                if (k_z_A) {
                    return SoundManager.isChannelPlaying(var0);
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
        byte var1 = 0;
        if (k_z_i && var0 == 15) {
            return 12;
        }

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

    private static void playSound(int var0, int var1, boolean var2) {
        km_a_148(var0, var1, var2, 0);
    }

    static void km_a_148(int var0, int var1, boolean var2, int var3) {
        if (km_l_655()) {
            try {
                if (var1 < 0) {
                    return;
                }

                if (!soundLoaded[var1]) {
                    return;
                }

                if (k_z_A) {
                    if (SoundManager.isChannelPlaying(var0) && !km_g_603(var1)) {
                        if (km_g_603(k_i_y)) {
                            return;
                        }

                        if (km_B_7(var1) < km_B_7(SoundManager.getChannelSoundId(var0))) {
                            return;
                        }
                    }

                    if (var1 > 11) {
                        var3 = 7;
                    }

                    if (var1 == 8) {
                        SoundManager.postPlay(var0, var1, 3, 100, var3);
                    } else {
                        SoundManager.postPlay(var0, var1, 1, 100, var3);
                    }

                    k_i_y = var1;
                } else {
                    if (k_oab_a == null) {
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

                    k_oab_a.km_a_146(var1, var2 ? 1 : 0, true);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            if (k_z_i && var1 == 15) {
                k_z_i = false;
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

            k_i_y = -1;
            SoundManager.postStop(var0);
        } catch (Exception e) {
        }
    }

    static void km_c_513() {
        km_a_85();
        if (k_z_A) {
            if (km_a_85() != 25) {
                km_y_740(0);
                return;
            }
        } else if (k_oab_a != null) {
            k_oab_a.queueStop();
        }
    }

    static int km_a_85() {
        if (km_l_655()) {
            if (k_z_A) {
                return k_i_y;
            }

            if (k_oab_a == null) {
                k_oab_a = new SimpleAudioPlayer(28, false);
            }

            return k_oab_a.currentSoundId;
        } else {
            return -1;
        }
    }

    private static void km_C_9() {
        km_d_567(false);
        if (!isRaceFinished) {
            km_bO_476();
        }

        if (maybeDrawMenuBackgroundOverRace) {
            drawMenuBackground(1);
        }

        km_bA_462();
        if (!isRaceFinished) {
            km_bf_491();
            if (selectedEventCategory == 6) {
                km_aH_327();
            }
        }

        if (isRaceFinished) {
            drawFinishOverlay();
        }

        km_H_29();
    }

    private static void km_D_13() throws Exception {
        frameDeltaFixed = milliToFixed(GameEngine.frameDeltaMs);
        if (!isRaceFinished) {
            switch (getRaceEventType(currentRaceIndex)) {
                case 0:
                    if (playerRacer.lap > lapCount) {
                        isRaceFinished = true;
                        km_a_148(0, 14, false, 0);
                        isEventSuccess = isPlayerOnPodium();
                    }
                    break;
                case 1:
                    km_at_393(frameDeltaFixed);
                    break;
                case 2:
                    if (playerRacer.lap > lapCount) {
                        isRaceFinished = true;
                        isEventSuccess = playerRacer.ringCount >= eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1];
                    }
                    break;
                case 3:
                    updateDriftContest(frameDeltaFixed);
                    break;
                case 4:
                    km_av_397(frameDeltaFixed);
                    break;
                case 5:
                    km_aF_323();
                    break;
                case 6:
                    km_aw_399(frameDeltaFixed);
                    break;
                case 7:
                    km_as_391(frameDeltaFixed);
                    break;
                case 8:
                    maybeUpdateEvent8(frameDeltaFixed);
                    break;
                case 9:
                    maybeUpdateEvent7(frameDeltaFixed);
                    break;
                case 10:
                    km_ay_403(frameDeltaFixed);
                    break;
                case 11:
                    km_aL_335();
            }

            if (isRaceFinished) {
                km_av_396();
            }
        }

        if (!isRaceFinished) {
            for (int var0 = 0; var0 < racers.length; var0++) {
                int var1 = racers[var0].lap;
                if (racers[var0].lap <= lapCount) {
                    racerTotalTimes[racers[var0].racerId] = racerTotalTimes[racers[var0].racerId] + frameDeltaFixed;
                }
            }

            int lap = playerRacer.lap;
            if (playerRacer.lap == 0) {
                lap = 1;
            } else if (lap > lapCount) {
                lap = lapCount;
            }

            lapTimes[lap - 1] = lapTimes[lap - 1] + frameDeltaFixed;
        } else if (playerRacer.previousLap != playerRacer.lap && playerRacer.previousLap == lapCount) {
            for (int var3 = 0; var3 < racers.length; var3++) {
                RaceEntity racer;
                if ((racer = racers[var3]).lap <= lapCount) {
                    int var5 = GameEngine.fixedDivide(
                        RaceEntity.trackUnitsToMeters(((lapCount - racer.lap + 1) * segmentCount - racer.segmentIndex + 1 << 10) - racer.segmentProgress)
                            << DeviceConfig.fixedPointShift,
                        kmhToFixedMetersPerSecond(200)
                    );
                    racerTotalTimes[racers[var3].racerId] = racerTotalTimes[racers[var3].racerId] + var5;
                }

                racerTotalTimes[racers[var3].racerId] = racerTotalTimes[racers[var3].racerId] + racers[var3].racePosition * 50;
            }
        }

        if (!isRaceFinished && playerRacer.previousLap != playerRacer.lap && playerRacer.lap > 1) {
            int var6;
            if ((var6 = playerRacer.lap - 2) >= lapCount) {
                var6 = lapCount - 1;
            }

            int var7 = lapTimes[var6];
            maybeLapTimeDisplayTimer = RaceHudLayout.k_i_g;
            if (bestLapTime > var7) {
                bestLapTime = var7;
            }
        }

        updateRace(frameDeltaFixed);
        km_aL_336(frameDeltaFixed);
        randomizeSpeedLines();
        if (isRaceFinished) {
            playerRacer.headingAngle = 0;
            if (km_t_711()) {
                km_F_21();
            }
        }
    }

    private static void km_E_17() {
        RaceEntity.isItemBoxEffectActive = false;
        RaceEntity.isRingEffectActive = false;
        RaceEntity.isCrashEffectActive = false;
        readPartOffsets();
        dynamicRoadObjects = null;
        RaceEffects.initEffectPool();
        RaceEntity.deactivateAllProjectiles();
        k_i_cs = 0;
        lapCount = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][5];
        if (getRaceEventType(currentRaceIndex) == 0 && !k_z_s) {
            lapCount = menuSelections[13] + 1;
        }

        racerTotalTimes = new int[racers.length];
        lapTimes = new int[lapCount];
        maybeLapTimeDisplayTimer = 0;
        lapTimeBlinkTimer = 0;
        isTimerRunning = true;
        bestLapTime = milliToFixed(trackInfoE[getRaceTrackIndex(currentRaceIndex)][0] * 10);
        isRaceLoaded = true;
        maybeDrawMenuBackgroundOverRace = false;
        km_am_378();
        km_d_567(false);
        km_ax_400();
        byte var0 = 0;
        int var1 = 0;
        switch (getRaceEventType(currentRaceIndex)) {
            case 0:
                var0 = 0;
                var1 = 1114159;
                var1 = 1638447;
                break;
            case 1:
                var0 = 4;
                var1 = 1640486;
                break;
            case 2:
                var0 = 1;
                var1 = 1049126;
                break;
            case 3:
                var0 = 5;
                var1 = 1642630;
                break;
            case 4:
                var0 = 9;
                var1 = 1703968;
                break;
            case 5:
                var0 = 10;
                var1 = 1900591;
                break;
            case 6:
                var0 = 0;
                var1 = 1114159;
                var1 = 1638447;
                break;
            case 7:
                var0 = 3;
                var1 = 1115206;
                break;
            case 8:
                var0 = 2;
                var1 = 1114438;
                break;
            case 9:
                var0 = 6;
                var1 = 73798;
                break;
            case 10:
                var0 = 7;
                var1 = 16384;
                break;
            case 11:
                var0 = 8;
                var1 = 1146886;
                break;
            case 12:
                var0 = 11;
                var1 = 65583;
        }

        km_s_709(var0, var1);
        sortRacePositions();
        totalSegments = lapCount * segmentCount;
        k_i_fN = 0;
        km_bh_493();
    }

    public static void readPartOffsets() {
        for (int var0 = 0; var0 < segmentCount; var0++) {
            if (getRaceTrackIndex(currentRaceIndex) != 4) {
                segmentHazardHit[var0] = 0;
            }

            itemBoxCollectedMask[var0] = 0;
            ringCollectedMask[var0] = 0;
        }
    }

    private static void km_F_21() {
        k_i_cm = 0;
        switch (getRaceEventType(currentRaceIndex)) {
            case 0:
            case 1:
            case 4:
            case 5:
                km_l_657(43);
                return;
            case 2:
            case 3:
                pushOrRewindToState(36);
                return;
            case 6:
                km_a_105(4, 6);
                pushOrRewindToState(4);
                return;
            default:
                km_a_105(4, 38);
                pushOrRewindToState(4);
        }
    }

    private static void km_G_25() {
        k_j_h = k_j_g = System.currentTimeMillis();
        k_i_fJ = 0;
    }

    private static void km_H_29() {
        if (k_z_ap && areCheatsEnabled) {
            Font defaultFont = Font.getDefaultFont();
            GameEngine.graphics.setFont(defaultFont);
            int var1;
            if ((var1 = (int)(System.currentTimeMillis() - k_j_g)) <= 0) {
                var1 = 1;
            }

            int var2 = 100000 / var1;
            k_i_fJ++;
            if ((var1 = (int)(System.currentTimeMillis() - k_j_h)) <= 0) {
                var1 = 1;
            }

            int var3 = k_i_fJ * 100000 / var1;
            if (k_z_aq) {
                GameEngine.graphics.setColor(0);
                int screenWidth2 = DeviceConfig.screenWidth;
                int font = GameEngine.graphics.getFont().getHeight();
                int var6 = screenWidth2;
                GameEngine.fillRect(GameEngine.graphics, 0, 0, var6, font);
                int var7 = 16777215;
                GameEngine.graphics.setColor(var7);
                GameEngine.km_a_204(
                    "Fps:" + var2 / 100 + "." + var2 % 100 + " - Avg fps:" + var3 / 100 + "." + var3 % 100 + "seg:" + playerRacer.segmentIndex, 0, 0, 20
                );
            }

            k_j_g = System.currentTimeMillis();
        }
    }

    private static void km_I_33() {
        k_z_ap = !k_z_ap;
    }

    private static void km_J_37() {
        km_d_554(-1, k_i_D);
    }

    private static void km_d_554(int var0, int var1) {
        if (var0 == -1) {
            k_i_C = var1 << 1;
            k_z_j = true;
        } else {
            k_i_C = var0;
            k_z_j = false;
        }

        k_i_B = var1;
    }

    private static boolean km_m_663() {
        if (k_z_j) {
            return k_i_C > k_i_B;
        } else {
            return k_i_C > 0 ? k_i_C / k_i_B % 2 == 0 : false;
        }
    }

    private static boolean km_h_615(int var0) {
        k_i_C -= var0;
        if (k_i_C < 0) {
            if (!k_z_j) {
                k_i_C = 0;
                return true;
            }

            k_i_C = k_i_C + (k_i_B << 1);
        }

        return false;
    }

    private static void setScreenTitle(int var0) {
        k_str_a = GameEngine.getString(var0);
        AnimatedSprite sprite = k_aok_a[0];
        String text = k_str_a;
        sprite.measureText(text, null);
    }

    private static void drawTitleBar() {
        if (k_str_b != k_str_a) {
            k_str_b = k_str_a;
        }

        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        int var0 = DeviceConfig.screenWidth >> 1;
        AnimatedSprite sprite = menuSprites[7];
        int var2 = var0;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, 0, var2, 0, 0, 0, 0);
        k_aok_a[0].setCurrentPalette(0);
        sprite = k_aok_a[0];
        String text = k_str_b;
        sprite.measureText(text, null);
        sprite = k_aok_a[0];
        int var5 = var0 + -4;
        String text2 = k_str_b;
        Graphics graphics2 = GameEngine.graphics;
        sprite.drawString(graphics2, text2, var5, 8, 17, true);
    }

    private static void setItemDescriptions(int[] ints) {
        k_ai_g = ints;
        k_ai_h = new int[k_ai_g.length];

        for (int var1 = 0; var1 < k_ai_g.length; var1++) {
            AnimatedSprite sprite = k_aok_a[1];
            String string = GameEngine.getString(k_ai_g[var1]);
            sprite.measureText(string, null);
            k_ai_h[var1] = AnimatedSprite.textWidth;
        }

        km_L_44();
    }

    private static void km_L_44() {
        k_i_E = DeviceConfig.screenWidth;
    }

    private static boolean km_n_671() {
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

    private static void km_M_47() {
        int var0 = km_h_610();
        if (km_n_671()) {
            if (k_i_s >= k_i_I - 1 || k_i_s <= 0) {
                return;
            }

            k_i_s = k_i_s + k_i_G + var0;
        } else if (k_i_s >= k_ai_g.length || k_i_s < 0) {
            return;
        }

        k_aok_a[1].setCurrentPalette(1);
        AnimatedSprite sprite = k_aok_a[1];
        String string = GameEngine.getString(k_ai_g[k_i_s]);
        sprite.measureText(string, null);
        sprite = k_aok_a[1];
        Graphics graphics = GameEngine.graphics;
        String string2 = GameEngine.getString(k_ai_g[k_i_s]);
        int var5 = k_i_F;
        int var6 = k_i_E;
        String text = string2;
        Graphics g = graphics;
        sprite.drawString(g, text, var6, var5, 0, true);
        if (km_n_671()) {
            k_i_s = k_i_s - k_i_G - var0;
        }
    }

    private static void km_N_50() {
        int var0 = km_h_610();
        if (km_n_671()) {
            if (k_i_s >= k_i_I - 1 || k_i_s <= 0) {
                return;
            }

            k_i_s = k_i_s + k_i_G + var0;
        } else if (k_i_s >= k_ai_g.length || k_i_s < 0) {
            return;
        }

        k_i_E -= 4;
        if (-k_i_E > k_ai_h[k_i_s]) {
            km_L_44();
        }

        if (km_n_671()) {
            k_i_s = k_i_s - k_i_G - var0;
        }
    }

    private static void setItemDescriptionTable(int[][] ints) {
        k_aai_a = ints;
        k_aai_b = new int[ints.length][];

        for (int var1 = 0; var1 < ints.length; var1++) {
            k_aai_b[var1] = new int[ints[var1].length];

            for (int var2 = 0; var2 < ints[var1].length; var2++) {
                AnimatedSprite sprite = k_aok_a[1];
                String string = GameEngine.getString(ints[var1][var2]);
                sprite.measureText(string, null);
                k_aai_b[var1][var2] = AnimatedSprite.textWidth;
            }
        }

        km_L_44();
    }

    private static void drawTableItemDescription(int var0, int var1) {
        GameEngine.graphics.setColor(0);
        GameEngine.graphics.fillRect(0, k_i_F - 3, screenWidth, 3);
        k_aok_a[1].setCurrentPalette(1);
        AnimatedSprite sprite = k_aok_a[1];
        String string = GameEngine.getString(k_aai_a[var0][var1]);
        sprite.measureText(string, null);
        sprite = k_aok_a[1];
        Graphics graphics = GameEngine.graphics;
        String string2 = GameEngine.getString(k_aai_a[var0][var1]);
        int var6 = k_i_F;
        int var7 = k_i_E;
        String text = string2;
        Graphics g = graphics;
        sprite.drawString(g, text, var7, var6, 0, true);
    }

    private static void km_f_592(int var0, int var1) {
        k_i_E -= 4;
        if (-k_i_E > k_aai_b[var0][var1]) {
            km_L_44();
        }
    }

    private static void stateExit(int var0) throws Exception {
        if (var0 == 1) {
            GameEngine.loopState = -1;
        }
    }

    private static void km_B_8(int var0) throws Exception {
        if (var0 == 0) {
            loadSaveData();
            numberBuffer = new StringBuffer();
            menuSpriteRequired = new boolean[76];
            menuSpriteLoadOptions = new int[76];
            raceSpriteFlags = new boolean[524];
            soundLoaded = new boolean[28];
            GameEngine.loadTrigTables("/1", 0, 1);
            String text = "UTF-8";
            GameEngine.textEncoding = "UTF-8";
            k_aimage_b = new Image[26];
            k_aok_a = new AnimatedSprite[6];
            menuSprites = new AnimatedSprite[76];
            raceSprites = new AnimatedSprite[131];
            initSoundSystem();
            km_a_260(false);
            km_j_643(false);
            isInRaceMenu = false;
            isScreenDirty = false;
            viewOffsetX = 0;
            viewOffsetY = 0;
            viewLeft = 0;
            viewTop = 0;
            viewWidth = DeviceConfig.screenWidth;
            viewHeight = DeviceConfig.screenHeight;
            viewTopY = viewTop;
            viewLeftX = viewLeft;
            viewBottom = viewTop + viewHeight;
            k_aai_f = new int[10][2];
            k_i_am = 0;
            AlphaSpriteFrameCache.initCache(false);
            AlphaSpriteFrameCache.resetDrawState();
            SpriteFrameCache.initCache(true);
            SpriteFrameCache.resetDrawState();
            menuSelections = new short[48];
        }

        if (var0 == 1) {
            k_str_k = "/EN";
            km_l_657(2);
        }
    }

    private static void km_O_53() {
        if (menuSprites[2] == null || menuSprites[3] == null || menuSprites[5] == null) {
            GameEngine.openPack("/9");
            menuSprites[2] = loadSprite(2, 1, 255, false, false);
            menuSprites[3] = loadSprite(3, 1, 255, true, true);
            menuSprites[74] = loadSprite(74, 1, 255, true, true);
            menuSprites[5] = loadSprite(5, 1, 255, true, true);
            menuSprites[6] = loadSprite(6, 1, 255, true, true);
            GameEngine.closePackStream();
        }

        scanlineBuffer = AnimatedSprite.sharedDecodeBuffer;
        GameEngine.loadStringTable(k_str_k, 0);
        loadSoftKeyLabels();
        if (k_aok_a[0] == null) {
            GameEngine.openPack("/4");
            k_aok_a[0] = loadSprite(0, 15, 255, true, true);
            k_aok_a[1] = loadSprite(1, 15, 255, true, true);
            short[] shorts = (short[])GameEngine.readPackEntryAsArray(3);
            k_aok_a[0].setCharMap(shorts);
            shorts = (short[])GameEngine.readPackEntryAsArray(4);
            k_aok_a[1].setCharMap(shorts);
            GameEngine.closePackStream();
        }
    }

    private static void stateLegalScreens(int var0) throws Exception {
        if (var0 == 0) {
            GameEngine.openPack("/9");
            menuSprites[0] = loadSprite(0, 1, 255, true, true);
            GameEngine.closePackStream();
            readSoundQuestionProperty();
            isScreenDirty = true;
            k_z_k = false;
            km_b_419(-1, -1);
        }

        if (var0 == 1) {
            if (k_i_f > 11000 && k_z_k) {
                if (!hasSoundQuestion) {
                    k_z_l = true;
                    km_a_260(k_z_l);
                    km_a_105(4, 5);
                    km_l_657(4);
                } else {
                    km_l_657(3);
                }
            }

            if (!isScreenDirty && !k_z_k) {
                km_O_53();
                k_z_k = true;
            }
        }

        if (var0 == 2 && (isScreenDirty || GameEngine.hasJustResumed || k_i_f > 3000)) {
            if (k_i_f < 6000) {
                int var1 = 16777215;
                GameEngine.graphics.setColor(var1);
                int screenHeight2 = DeviceConfig.screenHeight;
                int screenWidth2 = DeviceConfig.screenWidth;
                GameEngine.fillRect(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
                byte var4 = 0;
                if (k_i_f > 3000) {
                    var4 = 1;
                }

                AnimatedSprite sprite = menuSprites[0];
                Graphics graphics = GameEngine.graphics;
                int var7 = (DeviceConfig.screenWidth >> 1) - (menuSprites[0].getFrameWidth(var4) >> 1);
                int var8 = (DeviceConfig.screenHeight >> 1) - (menuSprites[0].getFrameHeight(var4) >> 1);
                int var9 = var7;
                byte var10 = var4;
                Graphics g = graphics;
                sprite.drawFrame(g, var10, var9, var8, 0, 0, 0);
            } else if (k_i_f < 9000) {
                GameEngine.graphics.setColor(0);
                int screenHeight3 = DeviceConfig.screenHeight;
                int screenWidth3 = DeviceConfig.screenWidth;
                GameEngine.fillRect(GameEngine.graphics, 0, 0, screenWidth3, screenHeight3);
                k_aok_a[1].setCurrentPalette(1);
                boolean var14 = false;
                short[] shorts = k_aok_a[1].wrapText(GameEngine.getString(9), screenWidth - 20);
                AnimatedSprite sprite2;
                (sprite2 = k_aok_a[1]).fontHeight = 25;
                AnimatedSprite sprite3 = k_aok_a[1];
                Graphics graphics2 = GameEngine.graphics;
                String string = GameEngine.getString(9);
                int var20 = k_i_aX;
                int screenCenterX2 = screenCenterX;
                short[] shorts2 = shorts;
                String text = string;
                Graphics g2 = graphics2;
                sprite3.drawWrappedText(g2, text, shorts2, screenCenterX2, var20, 0, -1, 3, -1);
            } else {
                GameEngine.graphics.setColor(0);
                int screenHeight4 = DeviceConfig.screenHeight;
                int screenWidth4 = DeviceConfig.screenWidth;
                GameEngine.fillRect(GameEngine.graphics, 0, 0, screenWidth4, screenHeight4);
                k_aok_a[1].setCurrentPalette(1);
                boolean var27 = false;
                short[] shorts3 = k_aok_a[1].wrapText(GameEngine.getString(10), screenWidth - 20);
                AnimatedSprite sprite4;
                (sprite4 = k_aok_a[1]).fontHeight = 25;
                AnimatedSprite sprite5 = k_aok_a[1];
                Graphics graphics3 = GameEngine.graphics;
                String string2 = GameEngine.getString(10);
                int var33 = k_i_aX;
                int screenCenterX3 = screenCenterX;
                short[] shorts4 = shorts3;
                String text2 = string2;
                Graphics g3 = graphics3;
                sprite5.drawWrappedText(g3, text2, shorts4, screenCenterX3, var33, 0, -1, 3, -1);
            }

            isScreenDirty = false;
        }

        if (var0 == 3) {
            unloadMenuSprite(0);
        }
    }

    private static void stateSoundPrompt(int var0) throws Exception {
        if (var0 == 0) {
            k_aok_a[1].refreshFontHeight();
            GameEngine.loadStringTable(k_str_k, 2);
            setPopupTitle(9);
            km_a_172(2, k_ai_l);
            km_b_419(1, -1);
            GameEngine.openPack("/9");
            if (menuSprites[4] == null) {
                km_d_560(4, true);
            }

            GameEngine.closePackStream();
            k_z_l = false;
            isScreenDirty = true;
            k_z_m = false;
        }

        if (var0 == 1) {
            km_bL_473();
            int justReleasedKey = GameEngine.getJustReleasedKey();
            if (GameEngine.hasJustResumed) {
                k_z_l = false;
            }

            if (justReleasedKey == 1 || justReleasedKey == 2) {
                k_z_l = !k_z_l;
                isScreenDirty = true;
            }

            if (justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11 || km_F_22()) {
                km_a_260(k_z_l);
                km_a_148(0, 25, false, 0);
                km_a_105(4, 5);
                km_l_657(4);
            }
        }

        boolean var2;
        if (var0 == 2 && (var2 = isScreenDirty | GameEngine.hasJustResumed)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            km_d_557(k_z_l ? 1 : 0, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            isScreenDirty = false;
        }
    }

    private static void km_P_56() {
        if ((k_i_o & 8) != 0) {
            GameEngine.unloadAllStrings();
            GameEngine.loadStringTable(k_str_k, 2);
            GameEngine.closePackStream();
            if (k_z_s) {
                km_e_581(k_aai_e[menuSelections[16]][k_i_P], true);
            } else if (k_i_aa > 0) {
                km_e_581(k_i_aa, false);
            }
        }

        GameEngine.openPack("/9");
        if (menuSprites[26] == null) {
            km_d_560(26, true);
        }

        if (menuSprites[7] == null) {
            km_d_560(7, true);
        }

        if (menuSprites[4] == null) {
            km_d_560(4, true);
        }

        if ((k_i_o & 2) != 0 || (k_i_o & 8) != 0) {
            unloadMenuSprite(9);
            km_d_560(9, false);
            int[] ints = AnimatedSprite.applyPaletteEffect(4, (int[])menuSprites[9].getPalette(0));
            menuSprites[9].setPalette(1, ints);
            menuSprites[9].paletteCount++;
            int var1;
            if ((var1 = getDriverPortraitSpriteId(k_i_U)) >= 0 && menuSprites[var1] == null) {
                km_d_560(var1, false);
            }
        }

        GameEngine.closePackStream();
        scanlineBuffer = AnimatedSprite.sharedDecodeBuffer;
        if (k_aok_a[0] == null) {
            GameEngine.openPack("/4");
            k_aok_a[0] = loadSprite(0, 15, 255, true, true);
            short[] shorts = (short[])GameEngine.readPackEntryAsArray(3);
            k_aok_a[0].setCharMap(shorts);
            GameEngine.closePackStream();
        }

        GameEngine.unloadAllStrings();
        GameEngine.loadStringTable(k_str_k, 1);
        k_str_c = GameEngine.getString(0);
        k_str_d = GameEngine.getString(1);
        GameEngine.closePackStream();
    }

    private static void km_E_20(int var0) throws Exception {
        if (var0 == 0) {
            km_c_513();
            k_aok_a[1].refreshFontHeight();
            km_b_419(-1, -1);
            km_n_673(k_i_o);
            km_J_37();
            isScreenDirty = true;
        }

        if (var0 == 3) {
            unloadMenuSprite(26);
            k_i_o = 0;
            k_str_c = null;
            k_str_d = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }
        }

        if (var0 == 1) {
            km_u_716();
            if (km_i_624()) {
                if (k_i_p == 38 || k_i_p == 5 || k_i_p == 6 || k_i_p == 17) {
                    pushOrRewindToState(k_i_p);
                    isScreenDirty = true;
                    return;
                }

                km_h_615(milliToFixed(GameEngine.frameDeltaMs));
                isScreenDirty = true;
                int var1;
                if ((var1 = GameEngine.getJustReleasedKey()) == 5 || var1 == 11 || km_C_10()) {
                    pushOrRewindToState(k_i_p);
                    if (k_i_p == 40 || k_i_p == 41) {
                        int var2;
                        if ((var2 = getDriverPortraitSpriteId(k_i_U)) >= 0) {
                            unloadMenuSprite(var2);
                        }

                        menuSprites[4].releaseDecodeData();
                        unloadMenuSprite(4);
                        menuSprites[7].releaseDecodeData();
                        unloadMenuSprite(7);
                        menuSprites[9].releaseDecodeData();
                        unloadMenuSprite(9);
                        menuSprites[playerSpriteId].buildModuleImages(0, 0, -1, -1);
                        menuSprites[playerSpriteId].releasePixelData();
                    }
                }
            }
        }

        if (var0 == 2) {
            boolean var3 = menuSprites[4] == null && menuSprites[7] == null;
            boolean var4 = isScreenDirty | GameEngine.hasJustResumed && !var3;
            int screenHeight2 = DeviceConfig.screenHeight;
            int screenWidth2 = DeviceConfig.screenWidth;
            GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
            if (var4) {
                AnimatedSprite sprite = menuSprites[4];
                Graphics graphics = GameEngine.graphics;
                sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
                sprite = menuSprites[4];
                Graphics graphics2 = GameEngine.graphics;
                sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
                if (k_z_f) {
                    if (km_m_663() && previousGameState != 3) {
                        k_aok_a[1].setCurrentPalette(0);
                        sprite = k_aok_a[1];
                        int var10 = KIfc_d.k_i_a;
                        String text = k_str_d;
                        Graphics graphics3 = GameEngine.graphics;
                        sprite.drawString(graphics3, text, 10, var10, 36, true);
                    }
                } else {
                    k_aok_a[0].setCurrentPalette(0);
                    sprite = k_aok_a[0];
                    int var13 = KIfc_d.k_i_a;
                    String text2 = k_str_c;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.drawString(graphics4, text2, 10, var13, 36, true);
                }

                isScreenDirty = false;
            }

            int var16 = k_i_m == 0 ? 100 : k_i_m;
            if (((k_i_o & 2) != 0 || (k_i_o & 8) != 0) && var4) {
                int raceThumbnailFrame2 = getRaceThumbnailFrame(currentRaceIndex);
                AnimatedSprite sprite2 = menuSprites[7];
                int screenCenterX2 = screenCenterX;
                Graphics graphics5 = GameEngine.graphics;
                sprite2.drawFrame(graphics5, 0, screenCenterX2, 0, 0, 0, 0);
                if (k_z_s) {
                    if (k_i_P == 2) {
                        menuSprites[9].setCurrentPalette(0);
                        int var21 = 16711680;
                        GameEngine.graphics.setColor(var21);
                        sprite2 = menuSprites[9];
                        int var22 = k_aai_e[menuSelections[16]][0];
                        Graphics graphics6 = GameEngine.graphics;
                        sprite2.drawFrame(graphics6, var22, 15, 90, 0, 0, 0);
                        if (k_i_P > 0) {
                            GameEngine.drawRect(15, 90, 95, 47);
                        }

                        sprite2 = menuSprites[9];
                        int var24 = k_aai_e[menuSelections[16]][1];
                        Graphics graphics7 = GameEngine.graphics;
                        sprite2.drawFrame(graphics7, var24, 75, 100, 0, 0, 0);
                        if (k_i_P > 1) {
                            GameEngine.drawRect(75, 100, 95, 47);
                        }

                        sprite2 = menuSprites[9];
                        int var26 = k_aai_e[menuSelections[16]][k_i_P];
                        int var27 = 15 + k_i_P * 60;
                        int var28 = 90 + k_i_P * 10;
                        int var29 = var27;
                        int var30 = var26;
                        Graphics graphics8 = GameEngine.graphics;
                        sprite2.drawFrame(graphics8, var30, var29, var28, 0, 0, 0);
                    } else {
                        menuSprites[9].setCurrentPalette(k_i_P == 2 ? 0 : 1);
                        sprite2 = menuSprites[9];
                        int var32 = k_aai_e[menuSelections[16]][2];
                        Graphics graphics9 = GameEngine.graphics;
                        sprite2.drawFrame(graphics9, var32, 135, 110, 0, 0, 0);
                        menuSprites[9].setCurrentPalette(k_i_P > 1 ? 0 : 1);
                        sprite2 = menuSprites[9];
                        int var34 = k_aai_e[menuSelections[16]][1];
                        Graphics graphics10 = GameEngine.graphics;
                        sprite2.drawFrame(graphics10, var34, 75, 100, 0, 0, 0);
                        int var36 = 16711680;
                        GameEngine.graphics.setColor(var36);
                        if (k_i_P > 1) {
                            GameEngine.drawRect(75, 100, 95, 47);
                        }

                        sprite2 = menuSprites[9];
                        if (k_i_P > 0) {
                        }

                        sprite2.setCurrentPalette(0);
                        sprite2 = menuSprites[9];
                        int var37 = k_aai_e[menuSelections[16]][0];
                        Graphics graphics11 = GameEngine.graphics;
                        sprite2.drawFrame(graphics11, var37, 15, 90, 0, 0, 0);
                        if (k_i_P > 0) {
                            GameEngine.drawRect(15, 90, 95, 47);
                        }

                        menuSprites[9].setCurrentPalette(0);
                        sprite2 = menuSprites[9];
                        int var39 = k_aai_e[menuSelections[16]][k_i_P];
                        int var40 = 15 + k_i_P * 60;
                        int var41 = 90 + k_i_P * 10;
                        int var42 = var40;
                        int var43 = var39;
                        Graphics graphics12 = GameEngine.graphics;
                        sprite2.drawFrame(graphics12, var43, var42, var41, 0, 0, 0);
                    }
                } else {
                    menuSprites[9].setCurrentPalette(0);
                    sprite2 = menuSprites[9];
                    int var45 = raceThumbnailFrame2;
                    Graphics graphics13 = GameEngine.graphics;
                    sprite2.drawFrame(graphics13, var45, 20, 90, 0, 0, 0);
                }

                int var47 = k_aai_g[getDriverField(k_i_U, 0)][3];
                if (menuSprites[var47] != null) {
                    k_aok_a[0].setCurrentPalette(0);
                    sprite2 = k_aok_a[0];
                    Graphics graphics14 = GameEngine.graphics;
                    String raceTrackName = getRaceTrackName(currentRaceIndex);
                    int var50 = DeviceConfig.screenWidth >> 1;
                    String text3 = raceTrackName;
                    Graphics g = graphics14;
                    sprite2.drawString(g, text3, var50, 10, 17, true);
                    int[] ints = new int[4];
                    menuSprites[var47].getFrameBounds(ints, 0, 0, 0, 0);
                    sprite2 = menuSprites[var47];
                    Graphics graphics15 = GameEngine.graphics;
                    sprite2.drawFrame(graphics15, 0, 270, 160, 0, 0, 0);
                    sprite2 = menuSprites[7];
                    int var55 = KIfc_m.k_i_h;
                    int screenWidth3 = DeviceConfig.screenWidth;
                    Graphics graphics16 = GameEngine.graphics;
                    sprite2.drawFrame(graphics16, 1, screenWidth3, var55, 1, 0, 0);
                    sprite2 = k_aok_a[2];
                    graphics14 = GameEngine.graphics;
                    raceTrackName = k_str_f;
                    int var58 = DeviceConfig.screenWidth - (menuSprites[7].getFrameWidth(1) >> 1);
                    int var59 = KIfc_m.k_i_h + 2;
                    int var60 = var58;
                    String text4 = raceTrackName;
                    Graphics g2 = graphics14;
                    sprite2.drawString(g2, text4, var60, var59, 17, true);
                }

                k_aok_a[1].setCurrentPalette(1);
                short[] shorts = k_aok_a[1].wrapText(k_str_g, 390);
                sprite2 = k_aok_a[1];
                Graphics graphics17 = GameEngine.graphics;
                String text5 = k_str_g;
                int var66 = 115 + (110 - shorts[0] * k_aok_a[1].getFontHeight() >> 1);
                short[] shorts2 = shorts;
                String text6 = text5;
                Graphics g3 = graphics17;
                sprite2.drawWrappedText(g3, text6, shorts2, 396, var66, 0, -1, 24, -1);
            }

            AnimatedSprite sprite3 = menuSprites[26];
            int var71;
            if ((var71 = KIfc_d.k_i_c * k_i_n / var16) > KIfc_d.k_i_c) {
                var71 = KIfc_d.k_i_c;
            }

            GameEngine.graphics.setColor(0);
            int var72 = KIfc_d.k_i_c;
            int var73 = KIfc_d.k_i_d;
            GameEngine.fillRect(GameEngine.graphics, 0, var73, var72, 14);
            int var74 = var71;
            int var75 = KIfc_d.k_i_b;
            GameEngine.setClip(GameEngine.graphics, 3, var75, var74, 10);
            int var76 = var71 - KIfc_d.k_i_c;
            int var77 = KIfc_d.k_i_b;
            int var78 = var76;
            Graphics graphics18 = GameEngine.graphics;
            sprite3.drawFrame(graphics18, 0, var78, var77, 0, 0, 0);
            int screenHeight3 = DeviceConfig.screenHeight;
            int screenWidth4 = DeviceConfig.screenWidth;
            GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth4, screenHeight3);
        }
    }

    private static void km_F_24(int var0) throws Exception {
        if (var0 == 0) {
            km_J_37();
            isScreenDirty = true;
            playSound(0, 9, false);
            saveGameData();
            k_i_ck = 100000;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            km_h_615(milliToFixed(GameEngine.frameDeltaMs));
            if (k_z_n != km_m_663()) {
                k_z_n = !k_z_n;
                isScreenDirty = true;
            }

            if (justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) {
                km_l_657(6);
            }
        }

        if (var0 == 2 && isScreenDirty) {
            AnimatedSprite sprite = menuSprites[1];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            if (k_z_n) {
                k_aok_a[0].setCurrentPalette(2);
                sprite = k_aok_a[0];
                Graphics graphics2 = GameEngine.graphics;
                String string = GameEngine.getString(22);
                int var6 = DeviceConfig.screenWidth >> 1;
                int var7 = KIfc_y.k_i_b;
                int var8 = var6;
                String text = string;
                Graphics g = graphics2;
                sprite.drawString(g, text, var8, var7, 33, true);
            }

            isScreenDirty = false;
        }
    }

    private static void km_Q_59() {
        if (6 == gameState || 33 == gameState || 17 == gameState || 15 == gameState || 6 == gameState) {
            k_i_J = -1;
            k_i_G = -1;
            k_i_s = -1;
        }
    }

    private static void km_b_438(int var0, int[] ints) {
        boolean var2 = isScreenDirty | GameEngine.hasJustResumed;
        if (isMenuRepaintRequested) {
            var2 = true;
            isMenuRepaintRequested = false;
        }

        km_h_615(milliToFixed(GameEngine.frameDeltaMs));
        if (var2) {
            if (menuSprites[1] != null) {
                menuSprites[1].releaseDecodeData();
                unloadMenuSprite(1);
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var6 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var6, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            Graphics graphics4 = GameEngine.graphics;
            int var10 = screenCenterX + (menuSprites[7].getFrameWidth(6) >> 1) - 8;
            int var11 = k_i_aX >> 1;
            int var12 = var10;
            Graphics g = graphics4;
            sprite.drawFrame(g, 6, var12, var11, 0, 0, 0);
            if (gameState == 7) {
                return;
            }

            if (areCheatsEnabled) {
                sprite = k_aok_a[1];
                String text = "CHEAT ENABLED";
                Graphics graphics5 = GameEngine.graphics;
                sprite.drawString(graphics5, text, 0, 0, 20, true);
            }

            boolean available = InGamePromotion.isAvailable();
            int var17 = 0;
            int var18 = 0;
            if (!k_z_o) {
                k_i_K = 1;
            }

            if (k_i_s == 0 || k_i_s == k_i_I - 1) {
                k_i_K = 1;
            }

            if (k_i_K > 1) {
                k_i_K--;
            }

            if (k_i_K > 1) {
                k_i_K--;
            }

            int var19 = menuSprites[74].getFrameHeight(0);
            int var20 = menuSprites[74].getFrameWidth(0);
            var17 = -(var19 >> 1);
            var19 += 4;
            var17 += DeviceConfig.screenHeight - var19 * k_i_I >> 1;

            for (int var21 = 0; var21 < k_i_I; var21++) {
                if (var21 == 0) {
                    if (km_q_693()) {
                        sprite = menuSprites[74];
                        var10 = var21 == k_i_s && km_A_2() ? 9 : 10;
                        int var22 = var17 + 10;
                        int var23 = var10;
                        Graphics graphics6 = GameEngine.graphics;
                        sprite.drawFrame(graphics6, var23, 5, var22, 0, 0, 0);
                    }
                } else if (var21 == k_i_I - 1) {
                    if (km_r_699()) {
                        sprite = menuSprites[74];
                        var10 = var21 == k_i_s && km_A_2() ? 11 : 12;
                        int var25 = var17 + 10;
                        int var26 = var10;
                        Graphics graphics7 = GameEngine.graphics;
                        sprite.drawFrame(graphics7, var26, 5, var25, 0, 0, 0);
                    }
                } else {
                    if (k_i_s != 0 && k_i_s != k_i_I - 1) {
                        k_i_J = k_i_s;
                    }

                    sprite = menuSprites[74];
                    var10 = var21 == k_i_J ? 0 : 1;
                    int var28 = var17 + 10;
                    int var29 = var10;
                    Graphics graphics8 = GameEngine.graphics;
                    sprite.drawFrame(graphics8, var29, 5, var28, 0, 0, 0);
                    k_aok_a[2].setCurrentPalette(1);
                    if (var21 + k_i_G == 1 && gameState == 6) {
                        if (!available) {
                            var18++;
                        } else {
                            k_aok_a[2].setCurrentPalette(3);
                        }
                    }

                    if (available && var21 + k_i_G == 1 && gameState == 6 && k_i_K == 1 && isMoreGamesNew && km_m_663()) {
                        GameEngine.graphics.drawImage(k_aimage_b[3], 223, var17 + 22, 20);
                    }

                    if (var21 == k_i_J) {
                        k_aok_a[2].setCurrentPalette(2 - (k_i_L & 1));
                    }

                    GameEngine.graphics.setClip(13, 0, var20 - 16, DeviceConfig.screenHeight);
                    k_z_r = false;
                    if (var21 == k_i_J && !k_z_o) {
                        k_z_r = true;
                    }

                    int var31 = 5 + km_a_198(GameEngine.getString(ints[var21 + k_i_G + var18]), var20 - 16);
                    sprite = k_aok_a[2];
                    graphics4 = GameEngine.graphics;
                    String string = GameEngine.getString(ints[var21 + k_i_G + var18]);
                    int var33 = var31 + (var20 >> 1);
                    int var34 = var17 + 10 + (var19 - 4 >> 1);
                    int var35 = var33;
                    String text2 = string;
                    Graphics g2 = graphics4;
                    sprite.drawString(g2, text2, var35, var34, 3, true);
                }

                var17 += var19;
                GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            }
        }
    }

    private static int km_a_198(String text, int var1) {
        if (!k_z_p) {
            return 0;
        }

        if (text == null) {
            return 0;
        }

        if (k_z_r && (k_str_e == null || !text.equals(k_str_e))) {
            k_z_q = true;
            k_str_e = text;
        }

        AnimatedSprite sprite = k_aok_a[2];
        String text2 = text;
        sprite.measureText(text2, null);
        int textWidth = AnimatedSprite.textWidth;
        if (AnimatedSprite.textWidth <= var1) {
            return 0;
        }

        int var5 = textWidth - var1 >> 1;
        var5 += 8;
        if (!k_z_r) {
            return var5;
        }

        int var6 = menuSprites[74].getFrameWidth(0);
        if (gameState == 33) {
            var6 = menuSprites[74].getFrameWidth(2);
        }

        if (var6 > 16) {
            var6 -= 16;
        }

        if (k_z_q) {
            k_i_M = textWidth;
            k_z_q = false;
        }

        if (k_i_M < 0 || k_i_M > textWidth + var6) {
            k_i_M = textWidth + var6;
        }

        int var7;
        return var7 = var5 + (k_i_M-- - textWidth);
    }

    private static int km_h_610() {
        int var0 = 0;
        if (gameState != 6) {
            return 0;
        }

        if (!InGamePromotion.isAvailable() && k_i_G < 1 && k_i_J + k_i_G >= 1) {
            var0++;
        }

        return var0;
    }

    private static void km_G_28(int var0) {
        if (gameState == 6) {
            if (var0 == 0 && !InGamePromotion.isAvailable() && k_i_G == 0) {
                k_i_G++;
            }

            if (var0 == 1 && !InGamePromotion.isAvailable() && k_i_G == 0) {
                k_i_G--;
            }
        }
    }

    private static void km_H_32(int var0) throws Exception {
        if (var0 == 0) {
            km_u_719(6);
            km_v_725(menuSelections[6]);
            setScreenTitle(27);
            km_b_419(-1, -1);
            isScreenDirty = true;
            k_i_L = 0;
            k_z_s = false;
            GameEngine.mapKey(false, 50, 8);
            GameEngine.mapKey(false, 52, 10);
            GameEngine.mapKey(false, 54, 12);
            GameEngine.mapKey(false, 56, 14);
            GameEngine.mapKey(false, 53, 11);
            if (!k_z_ar && (previousGameState == 4 || previousGameState == 46)) {
                playSound(0, 9, false);
            }

            setItemDescriptions(k_ai_k);
        }

        if (var0 == 3) {
            menuSelections[6] = (short)k_i_s;
            k_i_u = 6;
        }

        if (var0 == 1) {
            if (km_v_723()) {
                isScreenDirty = true;
                return;
            }

            if (k_i_L > 0) {
                k_i_L--;
            }

            if (!k_z_o && k_i_L == 0 && handleMenuInput(1, 3, 3)) {
                k_z_o = true;
                k_i_K = 6;
                k_i_L = 8;
            }

            if (k_z_o && k_i_K == 1 && !km_p_686()) {
                int var1 = km_h_610();
                k_i_s = k_i_s + k_i_G + var1;
                if (k_ai_j[k_i_s] != -1) {
                    if (k_ai_j[k_i_s] == 17 && !km_n_674(3)) {
                        km_l_657(45);
                    } else {
                        km_l_657(k_ai_j[k_i_s]);
                    }
                }

                k_i_s = k_i_s - k_i_G - var1;
            }

            km_N_50();
        }

        if (var0 == 2) {
            km_b_438(6, k_ai_i);
            km_M_47();
        }
    }

    private static void km_I_36(int var0) throws Exception {
        if (var0 == 0) {
            km_w_730(2);
            km_x_735(0);
            if (isInRaceMenu) {
                setScreenTitle(8);
                km_a_172(2, k_ai_m);
                setPopupTitle(14);
            } else {
                setScreenTitle(24);
                km_a_172(2, k_ai_l);
                setPopupTitle(25);
            }

            km_b_419(-1, -1);
            k_z_m = false;
        }

        if (var0 == 4) {
            km_x_735(0);
        }

        if (var0 == 5) {
            km_x_735(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed || k_z_d) {
                km_x_735(0);
                k_z_d = false;
            }

            if (handlePopupNavigation(7, 7)) {
                if (k_i_v == 0) {
                    km_t_710();
                } else if (k_i_v == 1) {
                    km_c_513();
                    km_l_657(-1);
                }
            }
        }

        boolean var1;
        if (var0 == 2 && (var1 = isScreenDirty | GameEngine.hasJustResumed)) {
            if (isInRaceMenu) {
                switch (k_i_Z) {
                    case 41:
                        drawRaceStart();
                        break;
                    case 42:
                    case 43:
                        km_C_9();
                }
            } else {
                km_b_438(6, k_ai_i);
            }

            km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            isScreenDirty = false;
        }
    }

    private static void km_J_40(int var0) throws Exception {
        if (var0 == 0) {
            km_w_730(2);
            km_x_735(0);
            km_i_629(7, 14);
            km_a_172(2, k_ai_m);
            km_b_419(1, 2);
            k_z_m = false;
        }

        if (var0 == 4) {
            km_x_735(0);
        }

        if (var0 == 5) {
            km_x_735(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed || k_z_d) {
                km_x_735(0);
                k_z_d = false;
            }

            if (handlePopupNavigation(7, 7)) {
                if (k_i_v == 0) {
                    km_t_710();
                } else if (k_i_v == 1) {
                    km_a_105(4, 6);
                    pushOrRewindToState(4);
                    k_z_s = false;
                    isInRaceMenu = false;
                }
            }
        }

        boolean var1;
        if (var0 == 2 && (var1 = isScreenDirty | GameEngine.hasJustResumed)) {
            switch (k_i_Z) {
                case 41:
                    drawRaceStart();
                    break;
                case 42:
                case 43:
                    km_C_9();
            }

            km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            isScreenDirty = false;
        }
    }

    private static void km_K_43(int var0) throws Exception {
        if (var0 == 0) {
            km_w_730(2);
            km_x_735(0);
            setPopupTitle(15);
            km_a_172(2, k_ai_m);
            km_b_419(1, 2);
            k_z_m = false;
        }

        if (var0 == 4) {
            km_x_735(0);
        }

        if (var0 == 5) {
            km_x_735(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed || k_z_d) {
                km_x_735(0);
                k_z_d = false;
            }

            if (handlePopupNavigation(7, 7)) {
                if (k_i_v == 0) {
                    km_t_710();
                } else if (k_i_v == 1) {
                    isRaceLoaded = false;
                    km_c_513();
                    pushOrRewindToState(40);
                }
            }
        }

        boolean var1;
        if (var0 == 2 && (var1 = isScreenDirty | GameEngine.hasJustResumed)) {
            switch (k_i_Z) {
                case 41:
                    drawRaceStart();
                    break;
                case 42:
                case 43:
                    km_C_9();
            }

            km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            isScreenDirty = false;
        }
    }

    private static void stateConfirmReset(int var0) throws Exception {
        if (var0 == 0) {
            km_w_730(2);
            km_x_735(0);
            setScreenTitle(16);
            setPopupTitle(25);
            km_a_172(2, k_ai_l);
            km_b_419(1, 2);
            isScreenDirty = true;
            k_z_m = false;
        }

        if (var0 == 4) {
            km_x_735(0);
        }

        if (var0 == 5) {
            km_x_735(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed || k_z_d) {
                km_x_735(0);
                k_z_d = false;
            }

            if (handlePopupNavigation(7, 7)) {
                if (k_i_v == 1) {
                    km_aM_337();
                    initRecordTables();
                    saveTimeAttackRecords();
                    saveModeRecords();
                    saveGameData();
                }

                km_t_710();
            }
        }

        boolean var1;
        if (var0 == 2 && (var1 = isScreenDirty | GameEngine.hasJustResumed)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var5 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var5, 0, 0, 0);
            km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            isScreenDirty = false;
        }
    }

    private static void stateConfirmTutorial(int var0) throws Exception {
        if (var0 == 0) {
            km_w_730(2);
            km_x_735(0);
            setPopupTitle(26);
            km_a_172(2, k_ai_l);
            km_b_419(1, 2);
            k_z_m = false;
            isScreenDirty = true;
        }

        if (var0 == 4) {
            km_x_735(0);
        }

        if (var0 == 5) {
            km_x_735(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed || k_z_d) {
                km_x_735(0);
                k_z_d = false;
            }

            if (handlePopupNavigation(7, 7)) {
                km_t_710();
                km_aD_320(3);
                saveGameData();
                if (k_i_v == 0) {
                    pushOrRewindToState(17);
                } else {
                    km_aG_325();
                    km_a_105(2, 41);
                    km_l_657(4);
                }
            }
        }

        boolean var1;
        if (var0 == 2 && (var1 = isScreenDirty | GameEngine.hasJustResumed)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var5 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var5, 0, 0, 0);
            km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
        }
    }

    private static void updateTrackInfoLines() {
        if (k_astr_b == null) {
            k_astr_b = new String[2];
        }

        switch (selectedEventCategory) {
            case 1:
                formatTime(k_ai_d[k_as_a[0] * 3], true, true, false);
                k_astr_b[0] = GameEngine.getString(174);
                k_astr_b[1] = numberBuffer.toString();
                return;
            case 2:
            case 3:
            default:
                k_astr_b[0] = GameEngine.getString(151 + getRaceEventType(currentRaceIndex));
                k_astr_b[1] = "";
                return;
            case 4:
                formatTime(k_ai_e[k_as_a[0]], true, true, false);
                k_astr_b[0] = GameEngine.getString(174);
                k_astr_b[1] = numberBuffer.toString();
                return;
            case 5:
                char var0 = '\u0000';
                var0 = GameEngine.getString(176).toCharArray()[0];
                formatThousands(k_ai_f[k_as_a[0]], var0, k_z_M);
                k_astr_b[0] = GameEngine.getString(175);
                k_astr_b[1] = numberBuffer.toString();
        }
    }

    private static void km_N_52(int var0) throws Exception {
        if (var0 == 0) {
            k_i_N = 0;
            k_i_O = 0;
            if (selectedEventCategory == 0) {
                km_u_719(2);
                km_v_725(0);
                k_as_a[0] = menuSelections[12];
                k_as_a[1] = 2;
            } else {
                km_u_719(1);
                km_v_725(0);
                k_as_a[0] = menuSelections[12];
                menuSelections[18] = 1;
            }

            setScreenTitle(31);
            km_b_419(1, 2);
            isScreenDirty = true;
            initRaceList();
            if (k_as_a[0] >= eventsByType[selectedEventCategory].length) {
                k_as_a[0] = 0;
            }

            raceTrackSlot[currentRaceIndex] = eventsByType[selectedEventCategory][k_as_a[0]][0];
            raceTrackIndex[currentRaceIndex] = eventsByType[selectedEventCategory][k_as_a[0]][0];
            raceVariantIndex[currentRaceIndex] = eventsByType[selectedEventCategory][k_as_a[0]][1];
            raceThumbnailFrame[currentRaceIndex] = 0;
            raceSecondaryImageFrame[currentRaceIndex] = 0;
            updateTrackInfoLines();
            setItemDescriptionTable(k_aai_c);
        }

        if (var0 == 3) {
            menuSelections[12] = k_as_a[0];
            if (selectedEventCategory == 0) {
                menuSelections[13] = k_as_a[1];
            }
        }

        if (var0 == 1) {
            if (k_i_N != 0) {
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
            if (!(var2 = km_m_666(k_as_a[0]))) {
                km_f_592(0, k_as_a[0]);
            }

            int var3 = var2 ? 7 : 5;
            int var4 = var2 ? 7 : 5;
            km_b_419(var2 ? 1 : -1, 2);
            if ((handleMenuInputWithFlag(var1, var3, var4, false) || km_t_714(var1)) && var2) {
                raceModeNames[currentRaceIndex] = GameEngine.getString(151 + getRaceEventType(currentRaceIndex));
                raceModeHints[currentRaceIndex] = GameEngine.getString(177 + getRaceEventType(currentRaceIndex));
                isTutorialRace = true;
                if (selectedEventCategory == 0) {
                    km_a_105(2, 40);
                } else {
                    km_a_105(2, 41);
                }

                km_l_657(4);
            } else {
                if (raceTrackSlot[currentRaceIndex] > eventsByType[selectedEventCategory][k_as_a[0]][0]) {
                    k_i_O = -1;
                    if (raceTrackSlot[currentRaceIndex] == eventsByType[selectedEventCategory].length - 1
                        && eventsByType[selectedEventCategory][k_as_a[0]][0] == 0) {
                        k_i_O = 1;
                    }
                } else if (raceTrackSlot[currentRaceIndex] < eventsByType[selectedEventCategory][k_as_a[0]][0]) {
                    k_i_O = 1;
                    if (raceTrackSlot[currentRaceIndex] == 0
                        && eventsByType[selectedEventCategory][k_as_a[0]][0] == eventsByType[selectedEventCategory].length - 1) {
                        k_i_O = -1;
                    }
                }

                raceTrackSlot[currentRaceIndex] = eventsByType[selectedEventCategory][k_as_a[0]][0];
                raceTrackIndex[currentRaceIndex] = eventsByType[selectedEventCategory][k_as_a[0]][0];
                raceVariantIndex[currentRaceIndex] = eventsByType[selectedEventCategory][k_as_a[0]][1];
                raceThumbnailFrame[currentRaceIndex] = (byte)getTrackThumbFrame(eventsByType[selectedEventCategory][k_as_a[0]][0]);
                raceSecondaryImageFrame[currentRaceIndex] = (byte)getTrackSecondaryFrame(eventsByType[selectedEventCategory][k_as_a[0]][0]);
                raceEventType[currentRaceIndex] = (byte)selectedEventCategory;
                int var5 = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][4];
                raceTrackNames[currentRaceIndex] = GameEngine.getString(trackNameTextIds[getRaceTrackIndex(currentRaceIndex)][var5]);
                updateTrackInfoLines();
                km_h_615(milliToFixed(GameEngine.frameDeltaMs));
            }
        }

        if (var0 == 2) {
            if (k_i_O != 0) {
                if (k_i_O == -1) {
                    k_i_N += 16;
                    if (k_i_N >= screenCenterX) {
                        k_i_N = 0;
                        k_i_O = 0;
                    }
                } else if (k_i_O == 1) {
                    k_i_N -= 16;
                    if (k_i_N <= -screenCenterX) {
                        k_i_N = 0;
                        k_i_O = 0;
                    }
                }
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var9 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var9, 0, 0, 0);
            km_i_630(getRaceTrackIndex(currentRaceIndex), KIfc_m.k_i_b + 1, KIfc_m.k_i_c + 8, 10054707);
            km_i_630(getRaceTrackIndex(currentRaceIndex), KIfc_m.k_i_b, KIfc_m.k_i_c + 2, 0);
            km_i_630(getRaceTrackIndex(currentRaceIndex), KIfc_m.k_i_b, KIfc_m.k_i_c, km_m_666(k_as_a[0]) ? 16711680 : 9803157);
            int var12 = menuSprites[6].getAnimationFrameCount(1);
            int var13 = GameEngine.frameCounter / 2 % var12;
            int var14 = 0;
            int var15 = 0;
            var14 = KIfc_m.SELECTOR_ARROW_RIGHT_X;
            int var16 = KIfc_m.SELECTOR_ARROW_LEFT_X;
            var15 = KIfc_m.SELECTOR_ARROW_Y;
            sprite = menuSprites[6];
            Graphics graphics4 = GameEngine.graphics;
            int var18 = km_A_2() && k_i_di == 1 ? var13 : 0;
            int var19 = var15;
            int var20 = var14;
            int var21 = var18;
            Graphics g = graphics4;
            sprite.drawAnimationFrame(g, 1, var21, var20, var19, 0, 0, 0);
            sprite = menuSprites[6];
            graphics4 = GameEngine.graphics;
            var18 = km_A_2() && k_i_di == 0 ? var13 : 0;
            int var23 = var15;
            int var24 = var16;
            int var25 = var18;
            Graphics g2 = graphics4;
            sprite.drawAnimationFrame(g2, 0, var25, var24, var23, 0, 0, 0);
            if (k_i_t > 1) {
                var14 = KIfc_m.SELECTOR_ARROW_RIGHT_X - 0;
                var16 = KIfc_m.SELECTOR_ARROW_LEFT_X + 0;
                var15 = KIfc_m.SELECTOR_ARROW_Y + 110;
                sprite = menuSprites[6];
                graphics4 = GameEngine.graphics;
                var18 = km_A_2() && k_i_di == 3 ? var13 : 0;
                int var27 = var15;
                int var28 = var14;
                int var29 = var18;
                Graphics g3 = graphics4;
                sprite.drawAnimationFrame(g3, 1, var29, var28, var27, 0, 0, 0);
                sprite = menuSprites[6];
                graphics4 = GameEngine.graphics;
                var18 = km_A_2() && k_i_di == 2 ? var13 : 0;
                int var31 = var15;
                int var32 = var16;
                int var33 = var18;
                Graphics g4 = graphics4;
                sprite.drawAnimationFrame(g4, 0, var33, var32, var31, 0, 0, 0);
            }

            if (!km_m_666(k_as_a[0])) {
                drawTableItemDescription(0, k_as_a[0]);
            }

            int var35 = eventsByType[selectedEventCategory].length;
            int var36;
            int var37 = ((var36 = getRaceTrackIndex(currentRaceIndex)) - 1 + var35) % var35;
            int var38 = (var36 + 1 + var35) % var35;
            int var39 = (var37 - 1 + var35) % var35;
            int var40 = (var38 + 1 + var35) % var35;
            int var41 = k_aok_a[0].getFontHeight();
            GameEngine.setTranslucentFillColor(-1157627904);
            k_aok_a[2].setCurrentPalette(3);
            k_aok_a[1].setCurrentPalette(1);
            if (selectedEventCategory != 0) {
                if (selectedEventCategory != 1 && selectedEventCategory != 4 && selectedEventCategory != 5) {
                    sprite = k_aok_a[1];
                    String text = k_astr_b[0];
                    int var43 = screenCenterX + -4;
                    int var44 = KIfc_m.SELECTOR_ARROW_Y + 107;
                    int var45 = var43;
                    String text2 = text;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite.drawString(graphics5, text2, var45, var44, 17, true);
                } else {
                    sprite = k_aok_a[1];
                    String text3 = k_astr_b[0] + " " + k_astr_b[1];
                    int var49 = screenCenterX + -4;
                    int var50 = KIfc_m.SELECTOR_ARROW_Y + 107;
                    int var51 = var49;
                    String text4 = text3;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.drawString(graphics6, text4, var51, var50, 17, true);
                }
            } else {
                k_aok_a[2].setCurrentPalette(3);
                sprite = k_aok_a[2];
                graphics4 = GameEngine.graphics;
                String string = GameEngine.getString(50) + (k_as_a[1] + 1);
                int var55 = screenCenterX + -4;
                int var56 = KIfc_m.SELECTOR_ARROW_Y + 110 - (var41 >> 1);
                int var57 = var55;
                String text5 = string;
                Graphics g5 = graphics4;
                sprite.drawString(g5, text5, var57, var56, 17, true);
            }

            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, DeviceConfig.screenWidth, 22);
            sprite = k_aok_a[2];
            graphics4 = GameEngine.graphics;
            String raceTrackName = getRaceTrackName(currentRaceIndex);
            int var61 = screenCenterX + -4;
            String text6 = raceTrackName;
            Graphics g6 = graphics4;
            sprite.drawString(g6, text6, var61, 33, 17, true);
            boolean var64 = km_m_666(var39);
            boolean var65 = km_m_666(var37);
            boolean var66 = km_m_666(var36);
            boolean var67 = km_m_666(var38);
            boolean var68 = km_m_666(var40);
            if (k_i_N == 0) {
                if (!var65) {
                    sprite = menuSprites[9];
                    int var69 = KIfc_m.k_i_p + 96;
                    int var70 = var37;
                    Graphics graphics7 = GameEngine.graphics;
                    sprite.drawFrame(graphics7, var70, var69, 110, 0, 0, 0);
                }

                if (!var66) {
                    sprite = menuSprites[9];
                    int var72 = KIfc_m.k_i_q + 96;
                    int var73 = var36;
                    Graphics graphics8 = GameEngine.graphics;
                    sprite.drawFrame(graphics8, var73, var72, 110, 0, 0, 0);
                }

                if (!var67) {
                    sprite = menuSprites[9];
                    int var75 = KIfc_m.k_i_r + 96;
                    int var76 = var38;
                    Graphics graphics9 = GameEngine.graphics;
                    sprite.drawFrame(graphics9, var76, var75, 110, 0, 0, 0);
                }

                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 110, DeviceConfig.screenWidth, 48);
                if (var65) {
                    sprite = menuSprites[9];
                    int var78 = KIfc_m.k_i_p + 96;
                    int var79 = var37;
                    Graphics graphics10 = GameEngine.graphics;
                    sprite.drawFrame(graphics10, var79, var78, 110, 0, 0, 0);
                }

                if (var66) {
                    sprite = menuSprites[9];
                    int var81 = KIfc_m.k_i_q + 96;
                    int var82 = var36;
                    Graphics graphics11 = GameEngine.graphics;
                    sprite.drawFrame(graphics11, var82, var81, 110, 0, 0, 0);
                }

                if (var67) {
                    sprite = menuSprites[9];
                    int var84 = KIfc_m.k_i_r + 96;
                    int var85 = var38;
                    Graphics graphics12 = GameEngine.graphics;
                    sprite.drawFrame(graphics12, var85, var84, 110, 0, 0, 0);
                }
            } else {
                if (k_i_O == -1) {
                    if (!var65) {
                        sprite = menuSprites[9];
                        int var87 = -250 + k_i_N;
                        int var88 = var37;
                        Graphics graphics13 = GameEngine.graphics;
                        sprite.drawFrame(graphics13, var88, var87, 110, 0, 0, 0);
                    }

                    if (!var66) {
                        sprite = menuSprites[9];
                        int var90 = KIfc_m.k_i_p + 96 + k_i_N;
                        int var91 = var36;
                        Graphics graphics14 = GameEngine.graphics;
                        sprite.drawFrame(graphics14, var91, var90, 110, 0, 0, 0);
                    }

                    if (!var67) {
                        sprite = menuSprites[9];
                        int var93 = KIfc_m.k_i_q + 96 + k_i_N;
                        int var94 = var38;
                        Graphics graphics15 = GameEngine.graphics;
                        sprite.drawFrame(graphics15, var94, var93, 110, 0, 0, 0);
                    }

                    if (!var68) {
                        sprite = menuSprites[9];
                        int var96 = KIfc_m.k_i_r + 96 + k_i_N;
                        int var97 = var40;
                        Graphics graphics16 = GameEngine.graphics;
                        sprite.drawFrame(graphics16, var97, var96, 110, 0, 0, 0);
                    }
                } else if (k_i_O == 1) {
                    if (!var64) {
                        sprite = menuSprites[9];
                        int var99 = KIfc_m.k_i_p + 96 + k_i_N;
                        int var100 = var39;
                        Graphics graphics17 = GameEngine.graphics;
                        sprite.drawFrame(graphics17, var100, var99, 110, 0, 0, 0);
                    }

                    if (!var65) {
                        sprite = menuSprites[9];
                        int var102 = KIfc_m.k_i_q + 96 + k_i_N;
                        int var103 = var37;
                        Graphics graphics18 = GameEngine.graphics;
                        sprite.drawFrame(graphics18, var103, var102, 110, 0, 0, 0);
                    }

                    if (!var66) {
                        sprite = menuSprites[9];
                        int var105 = KIfc_m.k_i_r + 96 + k_i_N;
                        int var106 = var36;
                        Graphics graphics19 = GameEngine.graphics;
                        sprite.drawFrame(graphics19, var106, var105, 110, 0, 0, 0);
                    }

                    if (!var67) {
                        sprite = menuSprites[9];
                        int var108 = KIfc_m.k_i_s + 96 + k_i_N;
                        int var109 = var38;
                        Graphics graphics20 = GameEngine.graphics;
                        sprite.drawFrame(graphics20, var109, var108, 110, 0, 0, 0);
                    }
                }

                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 110, DeviceConfig.screenWidth, 48);
                if (k_i_O == -1) {
                    if (var65) {
                        sprite = menuSprites[9];
                        int var111 = -250 + k_i_N;
                        int var112 = var37;
                        Graphics graphics21 = GameEngine.graphics;
                        sprite.drawFrame(graphics21, var112, var111, 110, 0, 0, 0);
                    }

                    if (var66) {
                        sprite = menuSprites[9];
                        int var114 = KIfc_m.k_i_p + 96 + k_i_N;
                        int var115 = var36;
                        Graphics graphics22 = GameEngine.graphics;
                        sprite.drawFrame(graphics22, var115, var114, 110, 0, 0, 0);
                    }

                    if (var67) {
                        sprite = menuSprites[9];
                        int var117 = KIfc_m.k_i_q + 96 + k_i_N;
                        int var118 = var38;
                        Graphics graphics23 = GameEngine.graphics;
                        sprite.drawFrame(graphics23, var118, var117, 110, 0, 0, 0);
                    }

                    if (var68) {
                        sprite = menuSprites[9];
                        int var120 = KIfc_m.k_i_r + 96 + k_i_N;
                        int var121 = var40;
                        Graphics graphics24 = GameEngine.graphics;
                        sprite.drawFrame(graphics24, var121, var120, 110, 0, 0, 0);
                    }
                } else if (k_i_O == 1) {
                    if (var64) {
                        sprite = menuSprites[9];
                        int var123 = KIfc_m.k_i_p + 96 + k_i_N;
                        int var124 = var39;
                        Graphics graphics25 = GameEngine.graphics;
                        sprite.drawFrame(graphics25, var124, var123, 110, 0, 0, 0);
                    }

                    if (var65) {
                        sprite = menuSprites[9];
                        int var126 = KIfc_m.k_i_q + 96 + k_i_N;
                        int var127 = var37;
                        Graphics graphics26 = GameEngine.graphics;
                        sprite.drawFrame(graphics26, var127, var126, 110, 0, 0, 0);
                    }

                    if (var66) {
                        sprite = menuSprites[9];
                        int var129 = KIfc_m.k_i_r + 96 + k_i_N;
                        int var130 = var36;
                        Graphics graphics27 = GameEngine.graphics;
                        sprite.drawFrame(graphics27, var130, var129, 110, 0, 0, 0);
                    }

                    if (var67) {
                        sprite = menuSprites[9];
                        int var132 = KIfc_m.k_i_s + 96 + k_i_N;
                        int var133 = var38;
                        Graphics graphics28 = GameEngine.graphics;
                        sprite.drawFrame(graphics28, var133, var132, 110, 0, 0, 0);
                    }
                }
            }

            if (km_m_663() && km_m_666(k_as_a[0])) {
                sprite = k_aok_a[1];
                graphics4 = GameEngine.graphics;
                String string2 = GameEngine.getString(22);
                int var136 = DeviceConfig.screenWidth >> 1;
                int var137 = DeviceConfig.screenHeight - 40;
                int var138 = var136;
                String text7 = string2;
                Graphics g7 = graphics4;
                sprite.drawString(g7, text7, var138, var137, 3, true);
            }
        }
    }

    private static void km_S_65() {
        int driverCount = getDriverCount();
        GameEngine.setTranslucentFillColor(-872415232);
        boolean var1 = km_l_658(k_i_s);

        for (int var2 = 0; var2 < driverCount; var2++) {
            int var3 = 25 + var2 % 3 * 52;
            int var4 = KIfc_m.k_i_g + var2 / 3 * 42;
            if (var2 == k_i_s) {
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(var3 - 2, var4 - 2, 32, 32);
                GameEngine.graphics.setColor(16711680);
                GameEngine.graphics.fillRect(var3 + 7, var4 + 7, 32, 32);
            }

            if (var2 != k_i_U || !var1) {
                AnimatedSprite sprite = menuSprites[72];
                int var6 = var4;
                int var7 = var3;
                int var8 = var2;
                Graphics graphics = GameEngine.graphics;
                sprite.drawFrame(graphics, var8, var7, var6, 0, 0, 0);
            }

            if (!km_l_658(var2)) {
                GameEngine.setTranslucentFillColor(-1879048192);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var3 + 2, var4 + 2, 32, 32);
            }
        }

        int var10 = 25 + k_i_U % 3 * 52;
        int var11 = KIfc_m.k_i_g + k_i_U / 3 * 42;
        if (var1) {
            switch (k_b_a) {
                case 1:
                case 2:
                    AnimatedSprite sprite2 = menuSprites[72];
                    int var13 = var11;
                    int var14 = var10;
                    int var15 = k_i_U;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.drawFrame(graphics2, var15, var14, var13, 0, 0, 0);
                    break;
                case 3:
                case 4:
                    AnimatedSprite sprite3 = menuSprites[72];
                    int var18 = k_i_U + driverCount;
                    int var19 = var10 - 10;
                    int var20 = var11 - 8;
                    int var21 = var19;
                    int var22 = var18;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite3.drawFrame(graphics3, var22, var21, var20, 0, 0, 0);
                    break;
                case 5:
                case 6:
                    AnimatedSprite sprite4 = menuSprites[72];
                    int var25 = k_i_U + driverCount;
                    int var26 = var10 - 6;
                    int var27 = var11 - 8;
                    int var28 = var26;
                    int var29 = var25;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite4.drawFrame(graphics4, var29, var28, var27, 0, 0, 0);
                    break;
                default:
                    AnimatedSprite sprite5 = menuSprites[72];
                    int var32 = k_i_U + driverCount;
                    int var33 = var10 - 8;
                    int var34 = var11 - 8;
                    int var35 = var33;
                    int var36 = var32;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite5.drawFrame(graphics5, var36, var35, var34, 0, 0, 0);
            }
        }

        String string = GameEngine.getString(getDriverNameTextId(k_i_T));
        k_str_f = GameEngine.getString(getDriverNameTextId(k_i_U));
        AnimatedSprite sprite6 = k_aok_a[0];
        String text = string;
        sprite6.measureText(text, null);
        menuSprites[7].getFrameHeight(1);
        menuSprites[7].getFrameWidth(1);
        sprite6 = menuSprites[7];
        int var41 = DeviceConfig.screenWidth + 0;
        int var42 = KIfc_m.k_i_h;
        int var43 = var41;
        Graphics graphics6 = GameEngine.graphics;
        sprite6.drawFrame(graphics6, 1, var43, var42, 1, 0, 0);
        k_aok_a[2].setCurrentPalette(1);
        sprite6 = k_aok_a[2];
        Graphics graphics7 = GameEngine.graphics;
        int var46 = DeviceConfig.screenWidth - (menuSprites[7].getFrameWidth(1) >> 1) + 0;
        int var47 = KIfc_m.k_i_h + 2;
        int var48 = var46;
        String text2 = string;
        Graphics g = graphics7;
        sprite6.drawString(g, text2, var48, var47, 17, true);
        if (k_i_N == 0) {
            k_b_a = 0;
            int driverPortraitSpriteId = getDriverPortraitSpriteId(k_i_U);
            menuSprites[driverPortraitSpriteId].setCurrentPalette(var1 ? 0 : 1);
            sprite6 = menuSprites[driverPortraitSpriteId];
            Graphics graphics8 = GameEngine.graphics;
            sprite6.drawFrame(graphics8, 0, 250, 160, 0, 0, 0);
        } else {
            k_b_a++;
            int var53 = k_i_O * DeviceConfig.screenWidth * (300 - k_i_N) / 300;
            int var54 = k_i_O * (DeviceConfig.screenWidth >> 4) * k_i_N / 300;
            menuSprites[getDriverPortraitSpriteId(k_i_T)].setCurrentPalette(km_l_658(k_i_T) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(k_i_T)];
            int var55 = 250 - var53;
            Graphics graphics9 = GameEngine.graphics;
            sprite6.drawFrame(graphics9, 0, var55, 160, 0, 0, 0);
            menuSprites[getDriverPortraitSpriteId(k_i_U)].setCurrentPalette(var1 ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(k_i_U)];
            int var57 = 250 + var54;
            Graphics graphics10 = GameEngine.graphics;
            sprite6.drawFrame(graphics10, 0, var57, 160, 0, 0, 0);
        }

        GameEngine.fillGradientRectAlpha(312, 160, 88, 112, 0, -16777216, 8);
        drawVehicleStats(330, 175);
    }

    private static void km_O_55(int var0) throws Exception {
        if (var0 == 0) {
            km_u_719(getDriverCount());
            km_v_725(menuSelections[14]);
            setScreenTitle(32);
            km_b_419(1, 2);
            isScreenDirty = true;
            k_i_U = k_i_s;
            k_i_T = k_i_U;
            k_i_V = 0;
            setItemDescriptions(k_ai_n);
            k_i_N = 0;
            k_i_O = -1;
        }

        if (var0 == 3) {
            menuSelections[14] = (short)k_i_s;
        }

        if (var0 == 1) {
            int var1 = k_i_s;
            int var2 = menuSprites[getDriverPortraitSpriteId(k_i_s)].paletteCount;
            if (k_i_N == 0) {
                boolean var3 = km_l_658(k_i_s);
                km_bT_481();
                int var4 = var3 ? 7 : 5;
                int var5 = var3 ? 7 : 5;
                km_b_419(var3 ? 1 : -1, 2);
                if ((!handleMenuInputWithFlag(var2, var4, var5, true) || k_i_N != 0) && !k_z_V) {
                    k_i_T = k_i_U;
                    k_i_U = k_i_s;
                    k_i_V = k_as_a[k_i_s];
                    if (var1 != k_i_s) {
                        k_i_N = 300;
                    }

                    k_i_O = -1;
                } else {
                    k_z_V = false;
                    k_i_A = k_i_U;
                    k_str_g = GameEngine.getString(263 + GameEngine.randomRange(0, 7));
                    if (k_z_s) {
                        km_l_657(16);
                    } else {
                        km_l_657(12);
                    }
                }

                boolean keyJustReleased = GameEngine.isKeyJustReleased(1) || GameEngine.isKeyJustReleased(8);
                boolean keyJustReleased2 = GameEngine.isKeyJustReleased(2) || GameEngine.isKeyJustReleased(14);
                boolean keyJustReleased3 = GameEngine.isKeyJustReleased(3) || GameEngine.isKeyJustReleased(10);
                boolean keyJustReleased4 = GameEngine.isKeyJustReleased(4) || GameEngine.isKeyJustReleased(12);
                boolean var10 = false;
                int driverCount = getDriverCount();
                if (keyJustReleased && k_i_N == 0) {
                    k_i_s = (driverCount / 2 + k_i_s) % driverCount;
                }

                if (keyJustReleased2 && k_i_N == 0) {
                    k_i_s = (driverCount * 3 / 2 + k_i_s) % driverCount;
                }

                if ((k_i_s & 1) == 0) {
                    if (keyJustReleased3 && k_i_N == 0) {
                        var10 = true;
                        k_i_s++;
                    }
                } else if (keyJustReleased4 && k_i_N == 0) {
                    var10 = true;
                    k_i_s--;
                }

                if ((keyJustReleased || keyJustReleased2 || var10) && k_i_N == 0) {
                    isScreenDirty = true;
                    k_i_T = k_i_U;
                    k_i_U = k_i_s;
                    k_i_V = k_as_a[k_i_s];
                    if (var1 != k_i_s) {
                        k_i_N = 300;
                    }

                    k_i_O = 1;
                }

                if (!var3) {
                    km_N_50();
                }
            } else {
                k_i_N = k_i_N - GameEngine.frameDeltaMs;
                if (k_i_N < 0) {
                    k_i_N = 0;
                }
            }
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var15 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var15, 0, 0, 0);
            km_S_65();
            if (!km_l_658(k_i_s)) {
                km_M_47();
            }
        }
    }

    private static boolean km_i_627(int var0) {
        boolean var1 = false;
        switch (gameState) {
            case 6:
            case 15:
            case 17:
            case 33:
                if (k_i_s < 0) {
                    k_i_s = 0;
                }

                if (k_i_s > k_i_H) {
                    k_i_s = k_i_H;
                }

                if (var0 == 0 && k_i_s <= 1) {
                    if (k_i_G > -1) {
                        k_i_G--;
                        k_i_s = 1;
                    } else {
                        k_i_G = k_i_t - k_i_H - 1;
                        k_i_s = k_i_H;
                    }

                    var1 = true;
                }

                if (var0 == 1 && k_i_s >= k_i_H) {
                    if (k_i_G < k_i_t - k_i_H - 1) {
                        k_i_G++;
                        k_i_s = k_i_H;
                    } else {
                        k_i_G = -1;
                        k_i_s = 1;
                    }

                    var1 = true;
                }
            default:
                return var1;
        }
    }

    private static boolean km_o_679() {
        if (k_i_J <= -1) {
            k_z_o = false;
            return false;
        } else if (k_i_s < 0) {
            k_z_o = false;
            return false;
        } else {
            k_i_s = k_i_J;
            return true;
        }
    }

    private static boolean km_p_686() {
        return km_j_638(k_i_t);
    }

    private static boolean km_j_638(int var0) {
        if (k_i_s == 0) {
            k_i_L = 0;
            if (k_i_G > -1) {
                k_i_G--;
                km_G_28(1);
            } else {
                k_i_G = var0 - k_i_H - 1;
            }

            k_z_o = false;
            k_i_s = k_i_J;
            return true;
        } else if (k_i_s == k_i_I - 1) {
            k_i_L = 0;
            if (k_i_G < var0 - k_i_H - 1) {
                k_i_G++;
                km_G_28(0);
            } else {
                k_i_G = -1;
            }

            k_z_o = false;
            k_i_s = k_i_J;
            return true;
        } else {
            return !km_o_679();
        }
    }

    private static void km_P_58(int var0) throws Exception {
        if (var0 == 0) {
            km_u_719(4);
            km_v_725(menuSelections[15]);
            k_i_L = 0;
            setScreenTitle(192);
            km_b_419(1, 2);
            setItemDescriptions(k_ai_q);
            isScreenDirty = true;
        }

        if (var0 == 3) {
            menuSelections[15] = (short)k_i_s;
            k_i_u = 15;
        }

        if (var0 == 1) {
            if (k_i_L > 0) {
                k_i_L--;
            }

            if (!k_z_o && k_i_L == 0 && handleMenuInput(1, 7, 3)) {
                k_z_o = true;
                k_i_K = 4;
                k_i_L = 8;
            }

            if (k_z_o && k_i_K == 1 && !km_p_686()) {
                k_i_s = k_i_s + k_i_G;
                if (k_ai_p[k_i_s] != -1) {
                    selectedEventCategory = 0 + k_i_s + 2;
                    km_l_657(k_ai_p[k_i_s]);
                }

                k_i_s = k_i_s - k_i_G;
            }

            km_N_50();
        }

        if (var0 == 2) {
            km_b_438(4, k_ai_o);
            km_M_47();
        }
    }

    private static void km_Q_61(int var0) throws Exception {
        if (var0 == 0) {
            km_u_719(5);
            km_v_725(menuSelections[17]);
            k_z_s = false;
            setScreenTitle(150);
            km_b_419(1, 2);
            setItemDescriptions(k_ai_t);
            isScreenDirty = true;
            k_i_L = 0;
            km_J_37();
            if (!isSoundPlaying(0) && (previousGameState == 4 || previousGameState == 38)) {
                playSound(0, 9, false);
            }
        }

        if (var0 == 3) {
            menuSelections[17] = (short)k_i_s;
            k_i_u = 17;
        }

        if (var0 == 1) {
            if (k_i_L > 0) {
                k_i_L--;
            }

            if (!k_z_o && k_i_L == 0) {
                if (handleMenuInput(1, 7, 3)) {
                    k_z_o = true;
                    k_i_K = 5;
                    k_i_L = 8;
                }

                if (GameEngine.isKeyJustPressed(19) || km_J_38()) {
                    km_t_710();
                    km_t_710();
                    km_l_657(6);
                }
            }

            if (k_z_o && k_i_K == 1 && !km_p_686()) {
                k_i_s = k_i_s + k_i_G;
                if (k_ai_s[k_i_s] != -1) {
                    if (k_i_s == 1) {
                        selectedEventCategory = 0;
                    } else if (k_i_s == 2) {
                        selectedEventCategory = 1;
                    } else if (k_i_s == 0) {
                        selectedEventCategory = 0;
                        k_z_s = true;
                    }

                    if (k_i_s != 4) {
                        km_l_657(k_ai_s[k_i_s]);
                    } else {
                        km_aG_325();
                        km_a_105(2, 41);
                        km_l_657(4);
                    }
                }

                k_i_s = k_i_s - k_i_G;
            }

            km_N_50();
            km_h_615(milliToFixed(GameEngine.frameDeltaMs));
        }

        if (var0 == 2) {
            km_b_438(5, k_ai_r);
            km_M_47();
        }
    }

    private static void stateClassSelect(int var0) throws Exception {
        if (var0 == 0) {
            km_u_719(3);
            km_v_725(menuSelections[18]);
            setScreenTitle(46);
            km_b_419(1, 2);
            setItemDescriptions(k_ai_v);
            isScreenDirty = true;
            k_i_s = -1;
        }

        if (var0 == 3) {
            menuSelections[18] = (short)k_i_s;
        }

        if (var0 == 1) {
            boolean var1 = false;
            boolean var2;
            int var3 = (var2 = km_n_674(k_i_s)) ? 7 : 5;
            int var4 = var2 ? 7 : 5;
            km_b_419(var2 ? 1 : -1, 2);
            boolean var5 = false;
            var5 = km_s_708(3);
            if (!km_n_674(k_i_s)) {
                var5 = false;
            }

            if ((handleMenuInputWithFlag(1, var3, var4, true) || var5) && k_ai_u[k_i_s] != -1) {
                km_l_657(k_ai_u[k_i_s]);
            }

            if (GameEngine.isKeyJustPressed(19)) {
                km_t_710();
                km_t_710();
                km_l_657(17);
            }

            km_N_50();
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var9 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var9, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            Graphics graphics4 = GameEngine.graphics;
            sprite.drawFrame(graphics4, 6, 285, 60, 0, 0, 0);

            for (int var13 = 2; var13 >= 0; var13--) {
                if (km_n_674(var13)) {
                    menuSprites[10].setCurrentPalette(0);
                } else {
                    menuSprites[10].setCurrentPalette(1);
                }

                int var14 = 7 + 4 * var13 + var13 * 74;
                int var15 = 70 + 20 * var13;
                sprite = menuSprites[10];
                int var16 = var15;
                int var17 = var14;
                int var18 = var13;
                Graphics graphics5 = GameEngine.graphics;
                sprite.drawFrame(graphics5, var18, var17, var16, 0, 0, 0);
                if (var13 == k_i_s) {
                    sprite = menuSprites[10];
                    int var20 = 3 + GameEngine.frameCounter % 6;
                    int var21 = var15;
                    int var22 = var14;
                    int var23 = var20;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.drawFrame(graphics6, var23, var22, var21, 0, 0, 0);
                }
            }

            if (!km_n_674(k_i_s)) {
                km_M_47();
            }
        }
    }

    private static void km_e_581(int var0, boolean var1) {
        selectedEventCategory = 0;
        initRaceList();
        RaceEffects.km_f_586();
        raceTrackSlot[currentRaceIndex] = (byte)var0;
        raceTrackIndex[currentRaceIndex] = (byte)var0;
        raceVariantIndex[currentRaceIndex] = (byte)selectedEventCategory;
        if (var1) {
            raceModeNames[currentRaceIndex] = GameEngine.getString(199);
        } else {
            raceModeNames[currentRaceIndex] = GameEngine.getString(151 + getRaceEventType(currentRaceIndex));
        }

        raceModeHints[currentRaceIndex] = GameEngine.getString(177 + getRaceEventType(currentRaceIndex));
        isTutorialRace = true;
        raceThumbnailFrame[currentRaceIndex] = (byte)getTrackThumbFrame(var0);
        raceSecondaryImageFrame[currentRaceIndex] = (byte)getTrackSecondaryFrame(var0);
        raceEventType[currentRaceIndex] = (byte)eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][0];
        int var2 = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][4];
        raceTrackNames[currentRaceIndex] = GameEngine.getString(trackNameTextIds[getRaceTrackIndex(currentRaceIndex)][var2]);
        GameEngine.getString(174);
        k_str_g = GameEngine.getString(263 + GameEngine.randomRange(0, 7));
    }

    private static void stateCupSelect(int var0) throws Exception {
        if (var0 == 0) {
            km_u_719(1);

            for (int var1 = 0; var1 < k_ai_y.length; var1++) {
                k_ai_y[var1] = 0;
                k_ai_x[var1] = 0;
            }

            k_z_t = false;
            km_v_725(0);
            k_as_a[0] = menuSelections[16];
            setScreenTitle(199);
            km_b_419(1, 2);
            setItemDescriptionTable(k_aai_d);
            km_J_37();
            isScreenDirty = true;
            k_i_S = menuSelections[16];
            k_i_R = 100;
        }

        if (var0 == 3) {
            menuSelections[16] = k_as_a[0];
        }

        if (var0 == 1) {
            int var2 = 1;
            switch (k_i_s) {
                case 0:
                    var2 = k_ai_w.length;
                default:
                    boolean var3 = km_e_576(k_as_a[0], menuSelections[18]);
                    km_f_592(0, k_as_a[0]);
                    km_h_615(milliToFixed(GameEngine.frameDeltaMs));
                    km_b_419(var3 ? 1 : -1, 2);
                    int var4 = var3 ? 7 : 5;
                    int var5 = var3 ? 7 : 5;
                    k_i_R += 30;
                    if (k_i_R >= 100) {
                        if (k_z_o) {
                            k_z_s = true;
                            k_i_P = 0;
                            km_e_581(k_aai_e[k_as_a[0]][k_i_P], k_z_s);
                            if (selectedEventCategory == 0) {
                                km_a_105(2, 40);
                            } else {
                                km_a_105(2, 41);
                            }

                            km_l_657(4);
                        } else {
                            k_i_S = k_as_a[0];
                        }
                    }

                    if (handleMenuInputWithFlag(var2, var4, var5, false) || km_t_714(var2) && var3) {
                        k_z_o = true;
                    }
            }
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var9 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var9, 0, 0, 0);
            int var12 = k_i_S;
            int var13;
            int var14 = ((var13 = cupMedalFlags[var12] >> menuSelections[18] * 3) & 1) + ((var13 & 2) >> 1) + ((var13 & 4) >> 2);
            int var15 = (DeviceConfig.screenWidth >> 1) - (var14 * 14 + (var14 - 1) * 5 >> 1);

            for (int var16 = 0; var16 < var14; var16++) {
                if ((var13 & 4) != 0) {
                    sprite = menuSprites[13];
                    int var17 = var15 + var16 * 14 + var16 * 5;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.drawFrame(graphics4, 2, var17, 128, 0, 0, 0);
                    var13 &= -5;
                } else if ((var13 & 2) != 0) {
                    sprite = menuSprites[13];
                    int var19 = var15 + var16 * 14 + var16 * 5;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite.drawFrame(graphics5, 1, var19, 128, 0, 0, 0);
                    var13 &= -3;
                } else if ((var13 & 1) != 0) {
                    sprite = menuSprites[13];
                    int var21 = var15 + var16 * 14 + var16 * 5;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.drawFrame(graphics6, 0, var21, 128, 0, 0, 0);
                    var13 &= -2;
                }
            }

            if (var14 == 0) {
                menuSprites[9].setCurrentPalette(1);
            }

            sprite = menuSprites[9];
            int var23 = 8 + var12;
            int var24 = DeviceConfig.screenWidth >> 1;
            int var25 = var23;
            Graphics graphics7 = GameEngine.graphics;
            sprite.drawFrame(graphics7, var25, var24, 126, 0, 0, 0);
            if (var14 == 0) {
                menuSprites[9].setCurrentPalette(0);
            }

            int var27 = menuSprites[6].getAnimationFrameCount(1);
            int var28 = GameEngine.frameCounter / 2 % var27;
            sprite = menuSprites[6];
            Graphics graphics8 = GameEngine.graphics;
            var23 = km_A_2() && k_i_di == 1 ? var28 : 0;
            int var30 = KIfc_m.SELECTOR_ARROW_Y + 50;
            int var31 = KIfc_m.SELECTOR_ARROW_RIGHT_X;
            int var32 = var23;
            Graphics g = graphics8;
            sprite.drawAnimationFrame(g, 1, var32, var31, var30, 0, 0, 0);
            sprite = menuSprites[6];
            graphics8 = GameEngine.graphics;
            var23 = km_A_2() && k_i_di == 0 ? var28 : 0;
            int var34 = KIfc_m.SELECTOR_ARROW_Y + 50;
            int var35 = KIfc_m.SELECTOR_ARROW_LEFT_X;
            int var36 = var23;
            Graphics g2 = graphics8;
            sprite.drawAnimationFrame(g2, 0, var36, var35, var34, 0, 0, 0);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, DeviceConfig.screenWidth, 22);
            sprite = k_aok_a[2];
            graphics8 = GameEngine.graphics;
            String string = GameEngine.getString(k_ai_w[k_i_S]);
            int var39 = screenCenterX + -4;
            String text = string;
            Graphics g3 = graphics8;
            sprite.drawString(g3, text, var39, 33, 17, true);
            int var42;
            var42 = (var42 = DeviceConfig.screenWidth >> 1) - 48;
            sprite = menuSprites[9];
            var23 = k_aai_e[var12][0];
            int var43 = var42 - 96;
            int var44 = var23;
            Graphics graphics9 = GameEngine.graphics;
            sprite.drawFrame(graphics9, var44, var43, 150, 0, 0, 0);
            sprite = menuSprites[9];
            var23 = k_aai_e[var12][1];
            int var46 = var42;
            int var47 = var23;
            Graphics graphics10 = GameEngine.graphics;
            sprite.drawFrame(graphics10, var47, var46, 150, 0, 0, 0);
            sprite = menuSprites[9];
            var23 = k_aai_e[var12][2];
            int var49 = var42 + 96;
            int var50 = var23;
            Graphics graphics11 = GameEngine.graphics;
            sprite.drawFrame(graphics11, var50, var49, 150, 0, 0, 0);
            int screenHeight2 = DeviceConfig.screenHeight;
            int screenWidth2 = DeviceConfig.screenWidth;
            GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
            boolean var54;
            if (!(var54 = km_e_576(k_as_a[0], k_as_a[18]))) {
                sprite = menuSprites[71];
                int screenCenterX3 = screenCenterX;
                Graphics graphics12 = GameEngine.graphics;
                sprite.drawFrame(graphics12, 0, screenCenterX3, 110, 0, 0, 0);
                drawTableItemDescription(0, k_as_a[0]);
            }

            if (km_d_555(k_i_S, menuSelections[18]) && km_m_663()) {
                Image image = k_aimage_b[3];
                int var58 = KIfc_r.k_i_fk;
                Image image2 = image;
                GameEngine.drawImage(GameEngine.graphics, image2, var58, 93, 20);
            }

            if (km_m_663() && var54) {
                sprite = k_aok_a[1];
                graphics8 = GameEngine.graphics;
                String string2 = GameEngine.getString(22);
                int var61 = DeviceConfig.screenWidth >> 1;
                int var62 = DeviceConfig.screenHeight - 40;
                int var63 = var61;
                String text2 = string2;
                Graphics g4 = graphics8;
                sprite.drawString(g4, text2, var63, var62, 3, true);
            }

            if (var54) {
                km_t_714(1);
            }
        }
    }

    private static void km_T_70(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 2;
            if (km_n_674(3)) {
                var1 = 3;
            }

            km_u_719(var1);
            km_v_725(menuSelections[30]);
            setScreenTitle(33);
            km_b_419(1, 2);
            isScreenDirty = true;
            k_z_m = false;
        }

        if (var0 == 3) {
            saveGameData();
        }

        if (var0 == 1) {
            boolean var2 = false;
            boolean var3 = false;
            boolean var4 = false;
            boolean var5 = false;
            boolean var6 = false;
            if (km_a_144(1, 7, 7, false, k_i_s == 0, false)) {
                switch (k_i_s) {
                    case 0:
                        km_a_260(!km_l_655());
                        if (!km_l_655()) {
                            km_c_513();
                        } else {
                            playSound(0, 9, false);
                        }
                        break;
                    case 1:
                        km_a_148(0, 25, false, 0);
                        km_i_632(!km_x_733());
                        if (km_x_733()) {
                            GameEngine.vibrate(100);
                        }
                        break;
                    case 2:
                        km_a_148(0, 25, false, 0);
                        km_l_657(10);
                }
            }
        }

        if (var0 == 2 && isScreenDirty) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var10 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var10, 0, 0, 0);
            int[] ints = new int[4];
            menuSprites[2].getFrameRect(0, 0, ints, 0);
            int var14 = DeviceConfig.screenWidth >> 1;
            int var15 = k_ai_A.length - 1;
            if (km_n_674(3)) {
                var15 = k_ai_A.length;
            }

            int var16 = menuSprites[74].getFrameHeight(3);
            int var17 = 0 - (var16 >> 1);
            var17 += 10;
            var16 += 4;
            int var18 = menuSprites[74].getFrameWidth(3);
            var17 += DeviceConfig.screenHeight - var16 * var15 >> 1;

            for (int var19 = 0; var19 < var15; var19++) {
                k_aok_a[0].setCurrentPalette(1);
                if (var19 == k_i_s && k_z_m) {
                    sprite = menuSprites[74];
                    int var20 = var14 - (var18 >> 1);
                    int var21 = var17 + var16 * var19;
                    int var22 = var20;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.drawFrame(graphics4, 2, var22, var21, 0, 0, 0);
                    k_aok_a[0].setCurrentPalette(2);
                } else {
                    sprite = menuSprites[74];
                    int var24 = var14 - (var18 >> 1);
                    int var25 = var17 + var16 * var19;
                    int var26 = var24;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite.drawFrame(graphics5, 3, var26, var25, 0, 0, 0);
                }

                sprite = k_aok_a[0];
                Graphics graphics6 = GameEngine.graphics;
                String string = GameEngine.getString(k_ai_A[var19]);
                int var30 = var14 - (var19 == 2 ? 0 : var18 >> 3);
                int var31 = var17 + var19 * var16 + (var16 - 4 >> 1);
                int var32 = var30;
                String text = string;
                Graphics g = graphics6;
                sprite.drawString(g, text, var32, var31, 3, true);
                switch (var19) {
                    case 0:
                        sprite = k_aok_a[0];
                        graphics6 = GameEngine.graphics;
                        string = GameEngine.getString(km_l_655() ? 19 : 20);
                        var30 = var14 + (var18 >> 2) + (var18 >> 4);
                        int var35 = var17 + var19 * var16 + (var16 - 4 >> 1);
                        int var36 = var30;
                        String text2 = string;
                        Graphics g2 = graphics6;
                        sprite.drawString(g2, text2, var36, var35, 3, true);
                        break;
                    case 1:
                        sprite = k_aok_a[0];
                        graphics6 = GameEngine.graphics;
                        string = GameEngine.getString(km_x_733() ? 19 : 20);
                        var30 = var14 + (var18 >> 2) + (var18 >> 4);
                        int var39 = var17 + var19 * var16 + (var16 - 4 >> 1);
                        int var40 = var30;
                        String text3 = string;
                        Graphics g3 = graphics6;
                        sprite.drawString(g3, text3, var40, var39, 3, true);
                }
            }
        }
    }

    private static void km_U_73(int var0) throws Exception {
        if (var0 == 0) {
            km_u_719(21);
            km_v_725(0);
            setScreenTitle(34);
            km_b_419(-1, 2);
            k_i_W = 145;
            isScreenDirty = true;
            k_z_S = false;
        }

        if (var0 == 1) {
            boolean var1 = false;
            k_i_M++;
            k_z_S = false;
            handleMenuInputWithFlag(1, 5, 5, true);
        }

        boolean var2;
        if (var0 == 2 && (var2 = isScreenDirty | GameEngine.hasJustResumed)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            GameEngine.setTranslucentFillColor(-1442840576);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, screenWidth, 0 + screenBottom - 64);
            sprite = menuSprites[7];
            int var6 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            Graphics graphics3 = GameEngine.graphics;
            sprite.drawFrame(graphics3, 0, screenCenterX2, var6, 0, 0, 0);
            int var9 = menuSprites[6].getFrameWidth(0);
            int var10 = menuSprites[6].getAnimationFrameCount(0);
            int var11 = GameEngine.frameCounter / 2 % var10;
            sprite = menuSprites[6];
            Graphics graphics4 = GameEngine.graphics;
            int var13 = km_A_2() && k_i_di == 1 ? var11 : 0;
            int var14 = DeviceConfig.screenWidth - (var9 >> 1);
            int var15 = DeviceConfig.screenHeight >> 1;
            int var16 = var14;
            int var17 = var13;
            Graphics g = graphics4;
            sprite.drawAnimationFrame(g, 1, var17, var16, var15, 0, 0, 0);
            sprite = menuSprites[6];
            graphics4 = GameEngine.graphics;
            var13 = km_A_2() && k_i_di == 0 ? var11 : 0;
            var14 = var9 >> 1;
            int var19 = DeviceConfig.screenHeight >> 1;
            int var20 = var14;
            int var21 = var13;
            Graphics g2 = graphics4;
            sprite.drawAnimationFrame(g2, 0, var21, var20, var19, 0, 0, 0);
            int var23;
            String string = GameEngine.getString(var23 = 104 + k_i_s * 2);
            short[] shorts = k_aok_a[1].wrapText(string, 310);
            sprite = k_aok_a[1];
            int var26 = KIfc_j.k_i_a;
            short[] shorts2 = shorts;
            String text = string;
            Graphics graphics5 = GameEngine.graphics;
            sprite.drawWrappedText(graphics5, text, shorts2, var26, 40, 0, -1, 17, -1);
            int var30;
            String string2 = GameEngine.getString(var30 = 103 + k_i_s * 2);
            short[] shorts3;
            if ((shorts3 = k_aok_a[1].wrapText(string2, 310))[0] > 5) {
                int var33 = shorts3[0] * (k_aok_a[1].getFontHeight() + k_aok_a[1].getFontHeightAlt());
                if (k_i_W >= 65 - var33) {
                    k_i_W--;
                }

                if (k_i_W < 65 - var33) {
                    k_i_W = 145;
                }
            } else {
                k_i_W = 65;
            }

            km_e_579(0, 62, DeviceConfig.screenWidth, 80);
            sprite = k_aok_a[1];
            int var34 = k_i_W;
            int var35 = KIfc_j.k_i_a;
            short[] shorts4 = shorts3;
            String text2 = string2;
            Graphics graphics6 = GameEngine.graphics;
            sprite.drawWrappedText(graphics6, text2, shorts4, var35, var34, 0, -1, 17, -1);
            byte var39 = -1;
            switch (var30) {
                case 113:
                    var39 = 2;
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
                    var39 = 3;
                    break;
                case 117:
                    var39 = 6;
                    break;
                case 119:
                    var39 = 7;
                    break;
                case 121:
                    var39 = 1;
                    break;
                case 123:
                    var39 = 0;
                    break;
                case 125:
                    var39 = 4;
                    break;
                case 127:
                    var39 = 5;
            }

            km_e_579(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            if (var39 >= 0) {
                sprite = menuSprites[28];
                byte var40 = var39;
                Graphics graphics7 = GameEngine.graphics;
                sprite.drawFrame(graphics7, var40, 190, 170, 0, 0, 0);
            }

            k_aok_a[1].setCurrentPalette(3);
            numberBuffer.delete(0, numberBuffer.length());
            numberBuffer.append("< ");
            numberBuffer.append(k_i_s + 1);
            numberBuffer.append("/");
            numberBuffer.append(21);
            numberBuffer.append(" >");
            sprite = k_aok_a[1];
            graphics4 = GameEngine.graphics;
            String text3 = numberBuffer.toString();
            int var43 = KIfc_j.k_i_b;
            String text4 = text3;
            Graphics g3 = graphics4;
            sprite.drawString(g3, text4, var43, 210, 17, true);
        }
    }

    private static void stateAbout(int var0) throws Exception {
        if (var0 == 0) {
            km_u_719(1);
            km_v_725(0);
            setScreenTitle(82);
            km_b_419(-1, 2);
            isScreenDirty = true;
            k_i_W = 200;
            k_i_X = 215;
            k_str_h = GloftSORA.instance.getAppProperty("MIDlet-Version");
            if (k_str_h == null || k_str_h.length() == 0) {
                k_str_h = "0.0.0";
            }
        }

        if (var0 == 1) {
            boolean var1 = false;
            if (!handleMenuInput(1, 5, 5)) {
                k_i_W -= 2;
                if (GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14)) {
                    k_i_W -= 2;
                }
            }
        }

        boolean var2;
        if (var0 == 2 && (var2 = isScreenDirty | GameEngine.hasJustResumed)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
            drawTitleBar();
            GameEngine.setTranslucentFillColor(-1442840576);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, screenWidth, 0 + screenBottom - 64);
            sprite = menuSprites[7];
            int var5 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, 0, screenCenterX2, var5, 0, 0, 0);
            int var8 = k_i_W;
            int var9 = k_i_X;
            int var10 = 0;
            km_e_579(0, 40, DeviceConfig.screenWidth, 160);

            while (var8 <= 200 && var9 <= 261) {
                byte var11;
                String text;
                if (var9 == 216) {
                    var11 = 0;
                    numberBuffer.delete(0, numberBuffer.length());
                    numberBuffer.append(GameEngine.getString(var9));
                    numberBuffer.append(' ');
                    numberBuffer.append(k_str_h);
                    text = numberBuffer.toString();
                    sprite = k_aok_a[1];
                    String text2 = text;
                    sprite.measureText(text2, null);
                } else {
                    var11 = 3;
                    String text3;
                    int var15;
                    if ((var15 = (text3 = GameEngine.getString(var9)).indexOf(94)) != -1) {
                        numberBuffer.delete(0, numberBuffer.length());
                        int var16 = 0;
                        int var17 = var15;

                        while (var15 != -1) {
                            if (var16 != -1 && var17 != -1) {
                                numberBuffer.append(text3.substring(var16, var17));
                                numberBuffer.append('\n');
                            }

                            var16 = var15 + 1;
                            if ((var17 = var15 = text3.indexOf(94, var15 + 1)) == -1 && var16 < text3.length()) {
                                numberBuffer.append(text3.substring(var16));
                            }
                        }

                        text3 = numberBuffer.toString();
                    }

                    text = text3;
                    if (text3 == null) {
                        var9++;
                        continue;
                    }

                    sprite = k_aok_a[1];
                    String text4 = text;
                    sprite.measureText(text4, null);
                }

                k_aok_a[1].setCurrentPalette(var11);
                short[] shorts = k_aok_a[1].wrapText(text, KIfc_i.k_i_a);
                sprite = k_aok_a[1];
                int var20 = DeviceConfig.screenWidth >> 1;
                int var21 = var8;
                int var22 = var20;
                short[] shorts2 = shorts;
                String text5 = text;
                Graphics graphics3 = GameEngine.graphics;
                sprite.drawWrappedText(graphics3, text5, shorts2, var22, var21, 0, -1, 17, -1);
                sprite = k_aok_a[1];
                String text6 = text;
                sprite.measureText(text6, null);
                if (AnimatedSprite.textWidth > KIfc_i.k_i_a) {
                    k_aok_a[1].wrapTextToString(text, KIfc_i.k_i_a);
                }

                short var27 = shorts[0];
                if (var9 == 216) {
                    var27 = (short)(var27 + 2);
                }

                var8 += var27 * (k_aok_a[1].getFontHeightAlt() + k_aok_a[1].getLineSpacing());
                if (var9 == k_i_X) {
                    var10 = var27 * (k_aok_a[1].getFontHeightAlt() + k_aok_a[1].getLineSpacing());
                }

                var9++;
            }

            km_e_579(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            if (k_i_W + var10 < 40) {
                k_i_W += var10;
                k_i_X++;
                if (k_i_X > 261) {
                    k_i_W = 200;
                    k_i_X = 215;
                }
            }
        }
    }

    private static void km_W_78(int var0) throws Exception {
        if (var0 == 0) {
            setPopupTitle(0);
            if (!k_z_s && selectedEventCategory != 6) {
                km_a_172(1, k_ai_C);
                km_u_719(6);
            } else {
                km_a_172(1, k_ai_E);
                km_u_719(5);
            }

            km_v_725(k_i_Y);
            k_i_Z = getStackedState(stateStackDepth - 1);
            km_b_419(1, 2);
            isScreenDirty = true;
            if (DeviceConfig.stopSoundsOnPause || !GameEngine.hasJustResumed) {
                k_z_h = isSoundPlaying(0);
                int var1 = km_a_85();
                if (k_z_h && var1 >= 12) {
                    k_z_h = false;
                }

                km_c_513();
            }

            k_z_m = false;
            k_i_H = 4;
            k_i_I = 6;
        }

        if (var0 == 3) {
            if (k_i_d == 42 && !isRaceFinished) {
                playSound(0, k_i_ex, false);
                isInRaceMenu = false;
            }

            isScreenDirty = true;
            k_i_Y = k_i_s;
            k_i_H = 3;
            k_i_I = 5;
        }

        if (var0 == 1) {
            if (isSoundPlaying(0) && km_g_603(k_i_y)) {
                km_y_740(0);
            }

            if (km_v_723()) {
                isScreenDirty = true;
                return;
            }

            km_bP_477();
            if (handleMenuInput(1, 7, 7)) {
                if (k_i_s == 0) {
                    km_t_710();
                } else if (k_ai_D[k_i_s] != -1) {
                    if (!k_z_s && selectedEventCategory != 6) {
                        km_l_657(k_ai_D[k_i_s]);
                    } else {
                        km_l_657(k_ai_F[k_i_s]);
                    }
                }

                k_i_Y = k_i_s;
            }
        }

        if (var0 == 2) {
            switch (k_i_Z) {
                case 41:
                    drawRaceStart();
                    break;
                case 42:
                case 43:
                    km_C_9();
            }

            km_d_557(k_i_s, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            isScreenDirty = false;
        }
    }

    private static void stateInGameHelp(int var0) throws Exception {
        if (var0 == 0) {
            setPopupTitle(62);
            km_a_172(1, null);
            km_u_719(1);
            km_v_725(0);
            km_b_419(-1, 2);
            isScreenDirty = true;
        }

        if (var0 == 1) {
            boolean var1 = false;
            handleMenuInputWithFlag(1, 5, 5, true);
        }

        boolean var2;
        if (var0 == 2 && (var2 = isScreenDirty | GameEngine.hasJustResumed)) {
            switch (k_i_Z) {
                case 41:
                    drawRaceStart();
                    break;
                case 42:
                case 43:
                    km_C_9();
            }

            int var3 = DeviceConfig.screenWidth >> 1;
            int var4 = DeviceConfig.screenHeight >> 1;
            km_k_651(var3, var4);
            drawPopupHeadline(var3, var4);
            int[] ints = new int[4];
            menuSprites[3].getFrameRect(k_i_ba, 0, ints, 0);
            k_aok_a[1].setCurrentPalette(1);
            short[] shorts = k_aok_a[1].wrapText(GameEngine.getString(25 + k_i_s), 200);
            AnimatedSprite sprite = k_aok_a[1];
            Graphics graphics = GameEngine.graphics;
            String string = GameEngine.getString(25 + k_i_s);
            int var10 = DeviceConfig.screenWidth >> 1;
            short[] shorts2 = shorts;
            String text = string;
            Graphics g = graphics;
            sprite.drawWrappedText(g, text, shorts2, var10, 120, 0, -1, 3, -1);
            isScreenDirty = false;
        }
    }

    private static void km_Y_82(int var0) throws Exception {
        if (var0 == 0) {
            setPopupTitle(2);
            km_a_172(2, k_ai_G);
            km_u_719(2);
            km_v_725(0);
            km_b_419(1, 2);
            k_z_m = false;
            isScreenDirty = true;
        }

        if (var0 == 1) {
            boolean var1 = false;
            boolean var2 = false;
            boolean var3 = false;
            boolean var4;
            int var5 = (var4 = k_i_s == 0) ? 2 : 0;
            if (km_a_144(1, 7, var5, false, var4, false)) {
                isScreenDirty = true;
                switch (k_i_s) {
                    case 0:
                        km_a_260(!km_l_655());
                        if (!km_l_655()) {
                            km_c_513();
                        } else {
                            km_a_148(0, 25, false, 0);
                        }
                        break;
                    case 1:
                        km_a_148(0, 25, false, 0);
                        km_i_632(!km_x_733());
                        saveGameData();
                        if (km_x_733()) {
                            GameEngine.vibrate(100);
                        }
                }
            }
        }

        boolean var6;
        if (var0 == 2 && (var6 = isScreenDirty | GameEngine.hasJustResumed)) {
            switch (k_i_Z) {
                case 41:
                    drawRaceStart();
                    break;
                case 42:
                case 43:
                    km_C_9();
            }

            int var7 = DeviceConfig.screenWidth >> 1;
            int var8 = DeviceConfig.screenHeight >> 1;
            km_k_651(var7, var8);
            drawPopupHeadline(var7, var8);
            int[] ints = new int[4];
            menuSprites[3].getFrameRect(k_i_ba, 0, ints, 0);
            int var10 = k_ai_A.length - 1;
            int var11 = menuSprites[74].getFrameHeight(3);
            var11 += 4;
            int var12 = menuSprites[74].getFrameWidth(3);
            var8 += ints[1];
            var8 += 26;

            for (int var13 = 0; var13 < var10; var13++) {
                k_aok_a[2].setCurrentPalette(1);
                if (var13 == k_i_s && k_z_m) {
                    AnimatedSprite sprite = menuSprites[74];
                    int var15 = var7 - (var12 >> 1);
                    int var16 = var8 + var11 * var13;
                    int var17 = var15;
                    Graphics graphics = GameEngine.graphics;
                    sprite.drawFrame(graphics, 2, var17, var16, 0, 0, 0);
                    k_aok_a[2].setCurrentPalette(2);
                } else {
                    AnimatedSprite sprite2 = menuSprites[74];
                    int var20 = var7 - (var12 >> 1);
                    int var21 = var8 + var11 * var13;
                    int var22 = var20;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.drawFrame(graphics2, 3, var22, var21, 0, 0, 0);
                }

                AnimatedSprite sprite3 = k_aok_a[2];
                Graphics graphics3 = GameEngine.graphics;
                String string = GameEngine.getString(k_ai_B[var13]);
                int var27 = var7 - (var13 == 2 ? 0 : var12 >> 3);
                int var28 = var8 + var13 * var11 + (var11 - 4 >> 1);
                int var29 = var27;
                String text = string;
                Graphics g = graphics3;
                sprite3.drawString(g, text, var29, var28, 3, true);
                switch (var13) {
                    case 0:
                        sprite3 = k_aok_a[2];
                        graphics3 = GameEngine.graphics;
                        string = GameEngine.getString(km_l_655() ? 57 : 58);
                        var27 = var7 + (var12 >> 2) + (var12 >> 4);
                        int var32 = var8 + var13 * var11 + (var11 - 4 >> 1);
                        int var33 = var27;
                        String text2 = string;
                        Graphics g2 = graphics3;
                        sprite3.drawString(g2, text2, var33, var32, 3, true);
                        break;
                    case 1:
                        sprite3 = k_aok_a[2];
                        graphics3 = GameEngine.graphics;
                        string = GameEngine.getString(km_x_733() ? 57 : 58);
                        var27 = var7 + (var12 >> 2) + (var12 >> 4);
                        int var36 = var8 + var13 * var11 + (var11 - 4 >> 1);
                        int var37 = var27;
                        String text3 = string;
                        Graphics g3 = graphics3;
                        sprite3.drawString(g3, text3, var37, var36, 3, true);
                }
            }

            isScreenDirty = false;
        }
    }

    private static void km_Z_84(int var0) throws Exception {
        int raceTrackIndex2 = getRaceTrackIndex(currentRaceIndex) + 1;
        boolean var2 = selectedEventCategory != 0 || raceTrackIndex2 >= eventsByType[selectedEventCategory].length || !km_m_666(raceTrackIndex2);
        if (var0 == 0) {
            int var3 = var2 ? 2 : 3;
            int[] ints = var2 ? k_ai_I : k_ai_H;
            km_w_730(var3);
            km_x_735(0);
            if (var2) {
                setPopupTitle(15);
            } else {
                setPopupTitle(91);
            }

            km_a_172(2, ints);
            isScreenDirty = true;
            k_i_aa = -1;
            km_b_419(1, -1);
            k_z_m = false;
        }

        if (var0 == 4) {
            km_x_735(0);
        }

        if (var0 == 5) {
            boolean var5 = false;
            km_x_735(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed || k_z_d) {
                km_x_735(0);
                k_z_d = false;
            }

            if (handlePopupNavigation(3, 3)) {
                if (k_i_v == (var2 ? 1 : 2)) {
                    isRaceLoaded = false;
                    km_c_513();
                    km_a_105(4, k_i_u);
                    pushOrRewindToState(4);
                } else if (k_i_v == (var2 ? 0 : 1)) {
                    isRaceLoaded = false;
                    km_c_513();
                    pushOrRewindToState(40);
                } else if (k_i_v == 0 && !var2) {
                    if (var2) {
                        return;
                    }

                    k_i_aa = raceTrackIndex2;
                    if (selectedEventCategory == 0) {
                        km_a_105(8, 40);
                    } else {
                        km_a_105(8, 41);
                    }

                    km_l_657(4);
                    isScreenDirty = false;
                    return;
                }
            }
        }

        boolean var6;
        if (var0 == 2 && (var6 = isScreenDirty | GameEngine.hasJustResumed)) {
            km_d_567(false);
            km_d_557(k_i_v, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
        }
    }

    private static void km_T_68() {
        AnimatedSprite sprite = menuSprites[4];
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, 0, 0, 0, 0, 0, 0);
        sprite = menuSprites[4];
        Graphics graphics2 = GameEngine.graphics;
        sprite.drawFrame(graphics2, 1, 0, 0, 0, 0, 0);
        drawTitleBar();
        int var3 = DeviceConfig.screenHeight >> 1;
        if (k_z_u) {
            if (k_i_Q < 3) {
                menuSprites[32].setCurrentPalette(k_i_Q);
                sprite = menuSprites[32];
                int var4 = GameEngine.frameCounter % k_i_ab;
                int var5 = DeviceConfig.screenHeight >> 1;
                int screenCenterX2 = screenCenterX;
                int var7 = var4;
                Graphics graphics3 = GameEngine.graphics;
                sprite.drawAnimationFrame(graphics3, 4, var7, screenCenterX2, var5, 0, 0, 0);
            }

            k_aok_a[1].setCurrentPalette(1);
            short[] shorts = k_aok_a[1].wrapText(k_str_j, KIfc_i.k_i_a);
            sprite = k_aok_a[1];
            int var10 = DeviceConfig.screenWidth >> 1;
            int var11 = var3 + 72;
            int var12 = var10;
            short[] shorts2 = shorts;
            String text = k_str_j;
            Graphics graphics4 = GameEngine.graphics;
            sprite.drawWrappedText(graphics4, text, shorts2, var12, var11, 0, -1, 17, -1);
        } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length) {
            sprite = menuSprites[9];
            int var16 = newlyUnlockedTracks[unlockedTrackMessageIndex];
            int var17 = KIfc_r.k_i_fg;
            int var18 = var16;
            Graphics graphics5 = GameEngine.graphics;
            sprite.drawFrame(graphics5, var18, var17, 80, 0, 0, 0);
            k_str_j = GameEngine.getString(43)
                + " "
                + GameEngine.getString(trackNameTextIds[newlyUnlockedTracks[unlockedTrackMessageIndex]][0])
                + GameEngine.getString(44);
            k_aok_a[1].setCurrentPalette(1);
            short[] shorts3 = k_aok_a[1].wrapText(k_str_j, KIfc_i.k_i_a);
            sprite = k_aok_a[1];
            int var21 = DeviceConfig.screenWidth >> 1;
            int var22 = var3 + KIfc_r.k_i_fi;
            int var23 = var21;
            short[] shorts4 = shorts3;
            String text2 = k_str_j;
            Graphics graphics6 = GameEngine.graphics;
            sprite.drawWrappedText(graphics6, text2, shorts4, var23, var22, 0, -1, 17, -1);
        } else if (newlyUnlockedDrivers != null && unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
            sprite = menuSprites[72];
            int var27 = newlyUnlockedDrivers[unlockedDriverMessageIndex] + 10;
            int var28 = KIfc_r.k_i_fh;
            int var29 = var27;
            Graphics graphics7 = GameEngine.graphics;
            sprite.drawFrame(graphics7, var29, var28, 80, 0, 0, 0);
            k_str_j = GameEngine.getString(42) + " " + GameEngine.getString(getDriverNameTextId(newlyUnlockedDrivers[unlockedDriverMessageIndex]));
            k_aok_a[1].setCurrentPalette(1);
            short[] shorts5 = k_aok_a[1].wrapText(k_str_j, KIfc_i.k_i_a);
            sprite = k_aok_a[1];
            int var32 = DeviceConfig.screenWidth >> 1;
            int var33 = var3 + KIfc_r.k_i_fi;
            int var34 = var32;
            short[] shorts6 = shorts5;
            String text3 = k_str_j;
            Graphics graphics8 = GameEngine.graphics;
            sprite.drawWrappedText(graphics8, text3, shorts6, var34, var33, 0, -1, 17, -1);
        }

        k_aok_a[0].setCurrentPalette(3);
        sprite = k_aok_a[0];
        String text4 = k_str_i;
        sprite.measureText(text4, null);
        int var39 = DeviceConfig.screenWidth - AnimatedSprite.textWidth - 4 >> 1;
        sprite = k_aok_a[0];
        int var40 = var3 - 79;
        int var41 = var39;
        String text5 = k_str_i;
        Graphics graphics9 = GameEngine.graphics;
        sprite.drawString(graphics9, text5, var41, var40, 20, true);
    }

    private static void km_aa_355(int var0) throws Exception {
        if (var0 == 0) {
            newlyUnlockedTracks = null;
            newlyUnlockedDrivers = null;
            clearCupNew(menuSelections[16], menuSelections[18]);
            unlockedTrackMessageIndex = 0;
            unlockedDriverMessageIndex = 0;
            k_str_i = GameEngine.getString(k_i_Q < 3 ? 76 : 75);
            if (k_i_Q < 3) {
                k_str_j = GameEngine.getString(205 + k_i_Q);
                setCupMedal(menuSelections[16], menuSelections[18], k_i_Q);
                saveGameData();
                k_i_ab = menuSprites[32].getAnimationFrameCount(4);
            } else {
                k_str_j = GameEngine.getString(204);
            }

            if (k_z_t) {
                km_n_676(menuSelections[16], menuSelections[18]);
            }

            k_z_u = true;
            playSound(0, k_i_Q < 3 ? 10 : 11, false);
            setScreenTitle(199);
            km_J_37();
            isScreenDirty = true;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            isScreenDirty = true;
            km_h_615(frameDeltaFixed);
            boolean var2 = false;
            if (justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) {
                label76: {
                    if (k_z_u) {
                        k_z_u = false;
                        if (newlyUnlockedDrivers != null || newlyUnlockedTracks != null) {
                            break label76;
                        }
                    } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length) {
                        unlockedTrackMessageIndex++;
                        if (unlockedTrackMessageIndex < newlyUnlockedTracks.length || newlyUnlockedDrivers != null) {
                            break label76;
                        }
                    } else if (newlyUnlockedDrivers != null && unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                        unlockedDriverMessageIndex++;
                        if (unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                            break label76;
                        }
                    }

                    var2 = true;
                }

                if (var2) {
                    if (k_z_v) {
                        k_z_v = false;
                        k_z_s = false;
                        pushOrRewindToState(37);
                    } else {
                        k_z_s = false;
                        pushOrRewindToState(k_i_u);
                    }
                }
            }
        }

        if (var0 == 2) {
            if (isScreenDirty | GameEngine.hasJustResumed) {
                km_T_68();
            }

            if (km_m_663()) {
                k_aok_a[1].setCurrentPalette(0);
                AnimatedSprite sprite = k_aok_a[1];
                Graphics graphics = GameEngine.graphics;
                String string = GameEngine.getString(22);
                int var6 = DeviceConfig.screenWidth >> 1;
                int var7 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var8 = var6;
                String text = string;
                Graphics g = graphics;
                sprite.drawString(g, text, var8, var7, 17, true);
            }
        }
    }

    private static void stateRaceGridIntro(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                km_E_17();
            }

            km_bd_489();
            km_b_419(3, -1);
            isInRaceMenu = true;
            km_J_37();
        }

        if (var0 == 3) {
            km_c_513();
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int var2;
            km_h_615(var2 = milliToFixed(GameEngine.frameDeltaMs));
            if (km_q_696(var2) || justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11 || km_C_10() || km_F_22()) {
                km_l_657(41);
            }
        }

        if (var0 == 2) {
            km_d_567(false);
            if (km_m_663()) {
                k_aok_a[1].setCurrentPalette(0);
                AnimatedSprite sprite = k_aok_a[1];
                Graphics graphics = GameEngine.graphics;
                String string = GameEngine.getString(50);
                int var6 = DeviceConfig.screenWidth >> 1;
                int var7 = DeviceConfig.screenHeight - 45;
                int var8 = var6;
                String text = string;
                Graphics g = graphics;
                sprite.drawString(g, text, var8, var7, 17, true);
            }

            if (k_i_ad == 1) {
                int[] ints = new int[4];

                for (int var12 = 1; var12 >= 0; var12--) {
                    int var13 = racers[k_i_af - var12].screenX;
                    int var14 = racers[k_i_af - var12].screenY - GameEngine.fixedToInt(racers[k_i_af - var12].spriteScale * 50);
                    int var15 = 0;
                    AnimatedSprite sprite2 = k_aok_a[1];
                    String text2 = racers[k_i_af - var12].driverName;
                    sprite2.measureText(text2, null);
                    int textWidth = AnimatedSprite.textWidth;
                    menuSprites[73].getFrameRect(10, 2, ints, 0);
                    if (ints[2] < textWidth) {
                        var15 = textWidth - ints[2];
                    }

                    menuSprites[73].getFrameRect(10, 0, ints, 0);
                    int var19 = 0;
                    if (var13 + ints[0] + var15 + ints[2] > DeviceConfig.screenWidth) {
                        var19 = var13 + ints[0] + var15 + ints[2] - DeviceConfig.screenWidth;
                    }

                    GameEngine.setTranslucentFillColor(-1150917018);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var13 - var19 + ints[0], var14 + ints[1], var15 + ints[2], ints[3]);
                    menuSprites[73].getFrameRect(10, 1, ints, 0);
                    GameEngine.graphics.setColor(0);
                    GameEngine.graphics.fillRect(var13 - var19 + ints[0], var14 + ints[1], var15 + ints[2], ints[3]);
                    sprite2 = menuSprites[73];
                    int var20 = var14;
                    int var21 = var13;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.drawFrame(graphics2, 10, var21, var20, 0, 0, 0);
                    menuSprites[73].getFrameRect(10, 2, ints, 0);
                    k_aok_a[1].setCurrentPalette(0);
                    sprite2 = k_aok_a[1];
                    int var23 = var13 - var19 + ints[0] + (var15 + ints[2] >> 1);
                    int var24 = var14 + ints[1];
                    int var25 = var23;
                    String text3 = racers[k_i_af - var12].driverName;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite2.drawString(graphics3, text3, var25, var24, 17, true);
                }
            }
        }
    }

    private static void km_ac_359(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                km_E_17();
            }

            if (!isRaceFinished) {
                playSound(0, k_i_ex, true);
            }

            km_aW_350();
            km_b_419(3, -1);
            isInRaceMenu = true;
            km_J_37();
        }

        if (var0 == 3) {
            k_z_h = false;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int var2;
            km_h_615(var2 = milliToFixed(GameEngine.frameDeltaMs));
            if (km_p_689(var2) || justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11 || km_C_10() || km_F_22()) {
                if (getRaceEventType(currentRaceIndex) == 0) {
                    km_l_657(39);
                } else {
                    km_l_657(41);
                }
            }
        }

        if (var0 == 2) {
            km_d_567(false);
            if (km_m_663()) {
                k_aok_a[1].setCurrentPalette(0);
                AnimatedSprite sprite = k_aok_a[1];
                Graphics graphics = GameEngine.graphics;
                String string = GameEngine.getString(50);
                int var6 = DeviceConfig.screenWidth >> 1;
                int var7 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var8 = var6;
                String text = string;
                Graphics g = graphics;
                sprite.drawString(g, text, var8, var7, 17, true);
            }
        }
    }

    private static void km_ad_361(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                km_E_17();
            }

            km_bc_488();
            isFireHeldAtStart = -1;
            km_b_419(4, -1);
            km_G_25();
            isInRaceMenu = false;
            startBoostCharge = 0;
            boolean var1 = false;
        }

        if (var0 == 3 && playerRacer.throttleMode != 1) {
            km_a_148(0, 16, false, 0);
        }

        if (var0 == 1) {
            km_bN_475();
            int justReleasedKey = GameEngine.getJustReleasedKey();
            km_aZ_353();
            if (justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) {
                isFireHeldAtStart = 0;
            }

            if (justReleasedKey == 18 || GameEngine.hasJustResumed && !isInRaceMenu) {
                isInRaceMenu = true;
                k_i_Y = 0;
                km_l_657(33);
            }

            km_H_29();
        }

        if (var0 == 2) {
            drawRaceStart();
            if (selectedEventCategory == 6) {
                km_aH_327();
            }
        }
    }

    private static void km_ae_363(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                km_E_17();
            }

            km_b_419(isRaceFinished ? -1 : 4, -1);
            isInRaceMenu = false;
            if ((previousGameState == 41 || k_z_h || k_i_g > -1 && k_i_g < 12) && !isRaceFinished) {
                if (playerRacer.powerState != 32) {
                    playSound(0, k_i_ex, true);
                } else {
                    playSound(0, 8, true);
                }
            }
        }

        if (var0 == 1) {
            km_bN_475();
            int var1;
            if (km_o_682(var1 = GameEngine.getJustReleasedKey())) {
                return;
            }

            if (km_w_728()) {
                return;
            }

            if (isRaceFinished) {
                km_b_419(-1, -1);
            }

            km_D_13();
            if ((var1 == 18 || GameEngine.hasJustResumed && !isInRaceMenu) && !isRaceFinished) {
                isInRaceMenu = true;
                k_i_Y = 0;
                km_l_657(33);
            }
        }

        if (var0 == 2) {
            km_C_9();
        }
    }

    private static void sortCupStandings() {
        byte[][] bytes = new byte[k_ai_y.length][2];

        for (int var1 = 0; var1 < k_ai_y.length; var1++) {
            bytes[var1][0] = (byte)k_ai_y[var1];
            bytes[var1][1] = (byte)var1;
        }

        for (int var2 = 0; var2 < bytes.length; var2++) {
            for (int var3 = var2 + 1; var3 < bytes.length; var3++) {
                if (bytes[var3][0] > bytes[var2][0]) {
                    byte var4 = bytes[var3][0];
                    bytes[var3][0] = bytes[var2][0];
                    bytes[var2][0] = var4;
                    byte var5 = bytes[var3][1];
                    bytes[var3][1] = bytes[var2][1];
                    bytes[var2][1] = var5;
                }
            }
        }

        for (int var6 = 0; var6 < k_ai_J.length; var6++) {
            k_ai_J[var6] = bytes[var6][1];
        }
    }

    private static int getPlayerCupPosition() {
        int var0 = 0;

        for (int var1 = 0; var1 < k_ai_J.length; var1++) {
            if (playerRacer.characterType == k_ai_J[var1]) {
                var0 = var1;
                break;
            }
        }

        return var0;
    }

    private static void km_V_74() {
        int var0 = racers.length <= 6 ? racers.length : 6;
        int var1 = 0;
        int[] ints = new int[4];
        menuSprites[3].getFrameRect(0, 0, ints, 0);
        int var3 = var0;
        var1 = DeviceConfig.screenWidth - menuSprites[3].getFrameWidth(0) >> 1;
        int var4 = ints[2];

        for (int var5 = 0; var5 < var3; var5++) {
            if (var5 % 2 == 0) {
                GameEngine.setTranslucentFillColor(-2130706433);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var1 + ints[0], 0 + ints[1] + var5 * 35, var4, 35);
            } else {
                GameEngine.setTranslucentFillColor(-1726934767);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var1 + ints[0], 0 + ints[1] + var5 * 35, var4, 35);
            }
        }

        menuSprites[3].getFrameRect(0, 1, ints, 0);
        GameEngine.setTranslucentFillColor(-1726934767);
        GameEngine.fillRectTranslucent(GameEngine.graphics, var1 + ints[0], 0 + ints[1], ints[2], 35 * var3);
        AnimatedSprite sprite = menuSprites[3];
        int var7 = var1;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, 0, var7, 0, 0, 0, 0);
        int var9 = RaceResultsLayout.k_i_a;
        int var10 = RaceResultsLayout.FIRST_ROW_Y;
        int var11 = RaceResultsLayout.PORTRAIT_X;
        boolean var12 = false;
        label157:
        switch (k_i_ak) {
            case 0:
            case 1:
                var12 = !km_m_663() && k_i_ak == 0;
                k_aok_a[2].setCurrentPalette(1);
                if (k_i_ak == 1) {
                    int var13 = k_i_aj * DeviceConfig.screenWidth / 140;
                    GameEngine.setClip(GameEngine.graphics, 0, 0, var13, 28);
                }

                sprite = k_aok_a[2];
                Graphics graphics2 = GameEngine.graphics;
                String string = GameEngine.getString(54);
                int var16 = DeviceConfig.screenWidth >> 1;
                String text = string;
                Graphics g = graphics2;
                sprite.drawString(g, text, var16, 6, 17, true);
                if (k_i_ak == 1) {
                    int screenHeight2 = DeviceConfig.screenHeight;
                    int screenWidth2 = DeviceConfig.screenWidth;
                    GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
                }

                for (int var21 = 0; var21 < var0; var21++) {
                    RaceEntity racer;
                    int var23;
                    if (var21 == var0 - 1 && playerRacer.racePosition >= var0) {
                        racer = playerRacer;
                        var23 = playerRacer.racePosition + 1;
                    } else {
                        racer = racers[var21];
                        var23 = var21 + 1;
                    }

                    int var24 = 0 + var10 + 35 * var21;
                    int statsIndex = racer.statsIndex;
                    if (racer.entityKind == 0 && var12) {
                        statsIndex = racer.characterType;
                        k_aok_a[0].setCurrentPalette(3);
                        sprite = k_aok_a[0];
                        graphics2 = GameEngine.graphics;
                        string = String.valueOf(var23);
                        int var26 = var1 + var9;
                        int var27 = var24 + 8;
                        int var28 = var26;
                        String text2 = string;
                        Graphics g2 = graphics2;
                        sprite.drawString(g2, text2, var28, var27, 20, true);
                    } else {
                        k_aok_a[0].setCurrentPalette(0);
                        sprite = k_aok_a[0];
                        graphics2 = GameEngine.graphics;
                        string = String.valueOf(var23);
                        int var31 = var1 + var9;
                        int var32 = var24 + 8;
                        int var33 = var31;
                        String text3 = string;
                        Graphics g3 = graphics2;
                        sprite.drawString(g3, text3, var33, var32, 20, true);
                    }

                    sprite = menuSprites[72];
                    graphics2 = GameEngine.graphics;
                    int var36 = var1 + var11 - (menuSprites[72].getFrameWidth(statsIndex) >> 1);
                    int var37 = var24 + 20 - (menuSprites[72].getFrameHeight(statsIndex) >> 1);
                    int var38 = var36;
                    int var39 = statsIndex;
                    Graphics g4 = graphics2;
                    sprite.drawFrame(g4, var39, var38, var37, 0, 0, 0);
                    formatTime(racerTotalTimes[racer.racerId], true, true, false);
                    sprite = k_aok_a[0];
                    graphics2 = GameEngine.graphics;
                    string = numberBuffer.toString();
                    var36 = var1 + var11 + (menuSprites[72].getFrameWidth(statsIndex) >> 1) + 5;
                    int var41 = var24 + 8;
                    int var42 = var36;
                    String text4 = string;
                    Graphics g5 = graphics2;
                    sprite.drawString(g5, text4, var42, var41, 20, true);
                    int screenHeight3 = DeviceConfig.screenHeight;
                    int screenWidth3 = DeviceConfig.screenWidth;
                    GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth3, screenHeight3);
                    if (k_i_ai == var21 && !k_z_x) {
                        break label157;
                    }
                }
                break;
            case 2:
            case 3:
                var12 = !km_m_663() && k_i_ak == 3;
                k_aok_a[2].setCurrentPalette(1);
                if (k_i_ak == 2) {
                    int var47 = k_i_aj * DeviceConfig.screenWidth / 140;
                    GameEngine.setClip(GameEngine.graphics, 0, 0, var47, 28);
                }

                sprite = k_aok_a[2];
                Graphics graphics3 = GameEngine.graphics;
                String string2 = GameEngine.getString(63);
                int var50 = DeviceConfig.screenWidth >> 1;
                String text5 = string2;
                Graphics g6 = graphics3;
                sprite.drawString(g6, text5, var50, 6, 17, true);
                if (k_i_ak == 2) {
                    int screenHeight4 = DeviceConfig.screenHeight;
                    int screenWidth4 = DeviceConfig.screenWidth;
                    GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth4, screenHeight4);
                }

                for (int var55 = 0; var55 < var0; var55++) {
                    RaceEntity racer2;
                    int var57;
                    if (var55 == var0 - 1 && playerRacer.racePosition >= var0) {
                        racer2 = playerRacer;
                        var57 = playerRacer.racePosition + 1;
                    } else {
                        racer2 = racers[var55];
                        var57 = var55 + 1;
                    }

                    int var58 = 0 + var10 + 35 * var55;
                    int statsIndex2 = racer2.statsIndex;
                    if (racer2.entityKind == 0 && var12) {
                        statsIndex2 = racer2.characterType;
                        k_aok_a[0].setCurrentPalette(3);
                        sprite = k_aok_a[0];
                        graphics3 = GameEngine.graphics;
                        string2 = String.valueOf(var57);
                        int var60 = var1 + var9;
                        int var61 = var58 + 8;
                        int var62 = var60;
                        String text6 = string2;
                        Graphics g7 = graphics3;
                        sprite.drawString(g7, text6, var62, var61, 20, true);
                    } else {
                        k_aok_a[0].setCurrentPalette(0);
                        sprite = k_aok_a[0];
                        graphics3 = GameEngine.graphics;
                        string2 = String.valueOf(var57);
                        int var65 = var1 + var9;
                        int var66 = var58 + 8;
                        int var67 = var65;
                        String text7 = string2;
                        Graphics g8 = graphics3;
                        sprite.drawString(g8, text7, var67, var66, 20, true);
                    }

                    sprite = menuSprites[72];
                    graphics3 = GameEngine.graphics;
                    int var70 = var1 + var11 - (menuSprites[72].getFrameWidth(statsIndex2) >> 1);
                    int var71 = var58 + 20 - (menuSprites[72].getFrameHeight(statsIndex2) >> 1);
                    int var72 = var70;
                    int var73 = statsIndex2;
                    Graphics g9 = graphics3;
                    sprite.drawFrame(g9, var73, var72, var71, 0, 0, 0);
                    if (k_i_ak == 2) {
                        int var75 = var1 + var11 + 45;
                        int var76 = var58 + 8;
                        int var77 = k_i_aj;
                        int var78 = var76;
                        int var79 = var75;
                        GameEngine.setClip(GameEngine.graphics, var79, var78, var77, 20);
                    }

                    k_ai_K[var55] = var58;
                    k_ai_L[var55] = var58;
                    sprite = k_aok_a[0];
                    graphics3 = GameEngine.graphics;
                    string2 = k_ai_x[racer2.characterType] + "";
                    var70 = var1 + var11 + (menuSprites[72].getFrameWidth(statsIndex2) << 1);
                    int var80 = var58 + 8;
                    int var81 = var70;
                    String text8 = string2;
                    Graphics g10 = graphics3;
                    sprite.drawString(g10, text8, var81, var80, 24, true);
                    k_aok_a[1].setCurrentPalette(0);
                    if (k_ai_x[racer2.characterType] > 1) {
                        sprite = k_aok_a[1];
                        graphics3 = GameEngine.graphics;
                        string2 = GameEngine.getString(64);
                        var70 = var1 + var11 + (menuSprites[72].getFrameWidth(statsIndex2) << 1) + 20;
                        int var84 = var58 + 8 + 5;
                        int var85 = var70;
                        String text9 = string2;
                        Graphics g11 = graphics3;
                        sprite.drawString(g11, text9, var85, var84, 20, true);
                    } else {
                        sprite = k_aok_a[1];
                        graphics3 = GameEngine.graphics;
                        string2 = GameEngine.getString(65);
                        var70 = var1 + var11 + (menuSprites[72].getFrameWidth(statsIndex2) << 1) + 20;
                        int var88 = var58 + 8 + 5;
                        int var89 = var70;
                        String text10 = string2;
                        Graphics g12 = graphics3;
                        sprite.drawString(g12, text10, var89, var88, 20, true);
                    }

                    int screenHeight5 = DeviceConfig.screenHeight;
                    int screenWidth5 = DeviceConfig.screenWidth;
                    GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth5, screenHeight5);
                }
                break;
            case 4:
                k_aok_a[2].setCurrentPalette(1);
                sprite = k_aok_a[2];
                Graphics graphics4 = GameEngine.graphics;
                String string3 = GameEngine.getString(63);
                int var96 = DeviceConfig.screenWidth >> 1;
                String text11 = string3;
                Graphics g13 = graphics4;
                sprite.drawString(g13, text11, var96, 6, 17, true);

                for (int var99 = var0 - 1; var99 >= 0; var99--) {
                    int var100 = var99 + 1;
                    RaceEntity racer3 = km_d_550(k_ai_J[var99]);
                    int var102 = k_ai_L[racer3.racePosition];
                    int statsIndex3 = racer3.statsIndex;
                    if (racer3.entityKind == 0 && !km_m_663()) {
                        statsIndex3 = racer3.characterType;
                        k_aok_a[0].setCurrentPalette(3);
                        sprite = k_aok_a[0];
                        graphics4 = GameEngine.graphics;
                        string3 = String.valueOf(var100);
                        int var104 = var1 + var9;
                        int var105 = var102 + 8;
                        int var106 = var104;
                        String text12 = string3;
                        Graphics g14 = graphics4;
                        sprite.drawString(g14, text12, var106, var105, 20, true);
                    } else {
                        k_aok_a[0].setCurrentPalette(0);
                        sprite = k_aok_a[0];
                        graphics4 = GameEngine.graphics;
                        string3 = String.valueOf(var100);
                        int var109 = var1 + var9;
                        int var110 = var102 + 8;
                        int var111 = var109;
                        String text13 = string3;
                        Graphics g15 = graphics4;
                        sprite.drawString(g15, text13, var111, var110, 20, true);
                    }

                    sprite = menuSprites[72];
                    graphics4 = GameEngine.graphics;
                    int var114 = var1 + var11 - (menuSprites[72].getFrameWidth(statsIndex3) >> 1);
                    int var115 = var102 + 20 - (menuSprites[72].getFrameHeight(statsIndex3) >> 1);
                    int var116 = var114;
                    int var117 = statsIndex3;
                    Graphics g16 = graphics4;
                    sprite.drawFrame(g16, var117, var116, var115, 0, 0, 0);
                    sprite = k_aok_a[0];
                    graphics4 = GameEngine.graphics;
                    string3 = k_ai_x[k_ai_J[var99]] + "";
                    var114 = var1 + var11 + (menuSprites[72].getFrameWidth(statsIndex3) << 1);
                    int var119 = var102 + 8;
                    int var120 = var114;
                    String text14 = string3;
                    Graphics g17 = graphics4;
                    sprite.drawString(g17, text14, var120, var119, 24, true);
                    k_aok_a[1].setCurrentPalette(0);
                    if (k_ai_x[k_ai_J[var99]] > 1) {
                        sprite = k_aok_a[1];
                        graphics4 = GameEngine.graphics;
                        string3 = GameEngine.getString(64);
                        var114 = var1 + var11 + (menuSprites[72].getFrameWidth(statsIndex3) << 1) + 20;
                        int var123 = var102 + 8 + 5;
                        int var124 = var114;
                        String text15 = string3;
                        Graphics g18 = graphics4;
                        sprite.drawString(g18, text15, var124, var123, 20, true);
                    } else {
                        sprite = k_aok_a[1];
                        graphics4 = GameEngine.graphics;
                        string3 = GameEngine.getString(65);
                        var114 = var1 + var11 + (menuSprites[72].getFrameWidth(statsIndex3) << 1) + 20;
                        int var127 = var102 + 8 + 5;
                        int var128 = var114;
                        String text16 = string3;
                        Graphics g19 = graphics4;
                        sprite.drawString(g19, text16, var128, var127, 20, true);
                    }
                }
        }

        if (km_m_663() && (k_z_w || k_z_x)) {
            k_aok_a[1].setCurrentPalette(0);
            sprite = k_aok_a[1];
            Graphics graphics5 = GameEngine.graphics;
            String string4 = GameEngine.getString(50);
            int var133 = DeviceConfig.screenWidth >> 1;
            int var134 = DeviceConfig.screenHeight - 10;
            int var135 = var133;
            String text17 = string4;
            Graphics g20 = graphics5;
            sprite.drawString(g20, text17, var135, var134, 3, true);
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
            sprite.drawFrame(graphics, 13, var2, var1, 0, 0, 0);
        } else {
            int var4 = 0;
            int var5 = 0;
            int[] ints = new int[4];
            menuSprites[3].getFrameRect(3, 0, ints, 0);
            var4 = DeviceConfig.screenWidth - menuSprites[3].getFrameWidth(0) >> 1;
            int var7 = ints[2];
            var5 = DeviceConfig.screenHeight - ints[3] - 0 >> 1;

            for (int var8 = 0; var8 < 2; var8++) {
                if (var8 % 2 == 0) {
                    GameEngine.setTranslucentFillColor(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var4 + ints[0], var5 + ints[1] + 0, var7, 35);
                } else {
                    GameEngine.setTranslucentFillColor(-2130706433);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var4 + ints[0], var5 + ints[1] + 35, var7, 35);
                }
            }

            AnimatedSprite sprite2 = menuSprites[3];
            int var10 = var5;
            int var11 = var4;
            Graphics graphics2 = GameEngine.graphics;
            sprite2.drawFrame(graphics2, 3, var11, var10, 0, 0, 0);
            k_aok_a[2].setCurrentPalette(1);
            sprite2 = k_aok_a[2];
            Graphics graphics3 = GameEngine.graphics;
            String string = GameEngine.getString(54);
            int var15 = DeviceConfig.screenWidth >> 1;
            int var16 = var5 + 4;
            int var17 = var15;
            String text = string;
            Graphics g = graphics3;
            sprite2.drawString(g, text, var17, var16, 17, true);
            int var20 = RaceResultsLayout.FIRST_ROW_Y;
            int var21 = RaceResultsLayout.PORTRAIT_X;

            for (int var22 = 0; var22 < 1; var22++) {
                int var23 = var5 + var20 + 0;
                int characterType = playerRacer.characterType;
                sprite2 = menuSprites[72];
                graphics3 = GameEngine.graphics;
                var15 = var4 + 4;
                int var25 = var23 + 20 - (menuSprites[72].getFrameHeight(characterType) >> 1);
                int var26 = var15;
                int var27 = characterType;
                Graphics g2 = graphics3;
                sprite2.drawFrame(g2, var27, var26, var25, 0, 0, 0);
                char var29 = '\u0000';
                var29 = GameEngine.getString(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var29, k_z_M);
                k_aok_a[0].setCurrentPalette(3);
                sprite2 = k_aok_a[0];
                graphics3 = GameEngine.graphics;
                string = numberBuffer.toString();
                var15 = var4 + var21 + 110;
                int var30 = var23 + 8;
                int var31 = var15;
                String text2 = string;
                Graphics g3 = graphics3;
                sprite2.drawString(g3, text2, var31, var30, 20, true);
            }

            int var34 = var5 + var20 + 35;
            sprite2 = k_aok_a[1];
            graphics3 = GameEngine.graphics;
            string = GameEngine.getString(49);
            var15 = var4 + 4;
            int var35 = var34 + 8 + 2;
            int var36 = var15;
            String text3 = string;
            Graphics g4 = graphics3;
            sprite2.drawString(g4, text3, var36, var35, 20, true);
            char string2 = GameEngine.getString(81).toCharArray()[0];
            formatThousands(lastButNotLeastBestScore, string2, k_z_M);
            sprite2 = k_aok_a[0];
            graphics3 = GameEngine.graphics;
            string = numberBuffer.toString();
            var15 = var4 + var21 + 110;
            int var40 = var34 + 8 + 4;
            int var41 = var15;
            String text4 = string;
            Graphics g5 = graphics3;
            sprite2.drawString(g5, text4, var41, var40, 20, true);
        }

        if (km_m_663()) {
            k_aok_a[1].setCurrentPalette(0);
            AnimatedSprite sprite3 = k_aok_a[1];
            Graphics graphics4 = GameEngine.graphics;
            String string3 = GameEngine.getString(50);
            int var47 = DeviceConfig.screenWidth >> 1;
            int var48 = DeviceConfig.screenHeight - 14;
            int var49 = var47;
            String text5 = string3;
            Graphics g6 = graphics4;
            sprite3.drawString(g6, text5, var49, var48, 3, true);
        }
    }

    private static void km_af_365(int var0) {
        drawTimeResult(var0);
    }

    private static void drawTimeResult(int var0) {
        int var1 = 0;
        int var2 = 0;
        int[] ints = new int[4];
        menuSprites[3].getFrameRect(3, 0, ints, 0);
        var1 = DeviceConfig.screenWidth - menuSprites[3].getFrameWidth(3) >> 1;
        int var4 = ints[2];
        var2 = DeviceConfig.screenHeight - ints[3] - 0 >> 1;

        for (int var5 = 0; var5 < 2; var5++) {
            if (var5 % 2 == 0) {
                GameEngine.setTranslucentFillColor(-1726934767);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var1 + ints[0], var2 + ints[1] + 0, var4, 35);
            } else {
                GameEngine.setTranslucentFillColor(-2130706433);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var1 + ints[0], var2 + ints[1] + 35, var4, 35);
            }
        }

        AnimatedSprite sprite = menuSprites[3];
        int var7 = var2;
        int var8 = var1;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, 3, var8, var7, 0, 0, 0);
        k_aok_a[2].setCurrentPalette(1);
        sprite = k_aok_a[2];
        String string = GameEngine.getString(54);
        sprite.measureText(string, null);
        sprite = k_aok_a[2];
        Graphics graphics2 = GameEngine.graphics;
        String string2 = GameEngine.getString(54);
        int var13 = DeviceConfig.screenWidth - AnimatedSprite.textWidth >> 1;
        int var14 = var2 + 4;
        int var15 = var13;
        String text = string2;
        Graphics g = graphics2;
        sprite.drawString(g, text, var15, var14, 20, true);
        int var18 = RaceResultsLayout.FIRST_ROW_Y;
        int var19 = RaceResultsLayout.PORTRAIT_X;

        for (int var20 = 0; var20 < 1; var20++) {
            int var21 = var2 + var18 + 0;
            int characterType = playerRacer.characterType;
            sprite = menuSprites[72];
            graphics2 = GameEngine.graphics;
            var13 = var1 + 4;
            int var23 = var21 + 20 - (menuSprites[72].getFrameHeight(characterType) >> 1);
            int var24 = var13;
            int var25 = characterType;
            Graphics g2 = graphics2;
            sprite.drawFrame(g2, var25, var24, var23, 0, 0, 0);
            formatTime(var0, true, true, false);
            k_aok_a[0].setCurrentPalette(3);
            sprite = k_aok_a[0];
            graphics2 = GameEngine.graphics;
            string2 = numberBuffer.toString();
            var13 = var1 + var19 + 70;
            int var27 = var21 + 8;
            int var28 = var13;
            String text2 = string2;
            Graphics g3 = graphics2;
            sprite.drawString(g3, text2, var28, var27, 20, true);
        }

        int var31 = var2 + var18 + 35;
        sprite = k_aok_a[1];
        graphics2 = GameEngine.graphics;
        string2 = GameEngine.getString(46);
        var13 = var1 + 4;
        int var32 = var31 + 8 + 6;
        int var33 = var13;
        String text3 = string2;
        Graphics g4 = graphics2;
        sprite.drawString(g4, text3, var33, var32, 20, true);
        formatTime(k_i_ag, true, true, false);
        sprite = k_aok_a[0];
        graphics2 = GameEngine.graphics;
        string2 = numberBuffer.toString();
        var13 = var1 + var19 + 70;
        int var36 = var31 + 8 + 4;
        int var37 = var13;
        String text4 = string2;
        Graphics g5 = graphics2;
        sprite.drawString(g5, text4, var37, var36, 20, true);
        if (km_m_663()) {
            k_aok_a[1].setCurrentPalette(0);
            sprite = k_aok_a[1];
            graphics2 = GameEngine.graphics;
            string2 = GameEngine.getString(50);
            var13 = DeviceConfig.screenWidth >> 1;
            int var40 = DeviceConfig.screenHeight - 14;
            int var41 = var13;
            String text5 = string2;
            Graphics g6 = graphics2;
            sprite.drawString(g6, text5, var41, var40, 3, true);
        }
    }

    private static void km_ah_369(int var0) throws Exception {
        if (var0 == 0) {
            k_z_x = false;
            if (k_z_s) {
                for (int var1 = 0; var1 < racers.length; var1++) {
                    k_ai_x[racers[var1].characterType] = k_ai_y[racers[var1].characterType];
                    k_ai_y[racers[var1].characterType] = k_ai_y[racers[var1].characterType] + k_ai_z[var1];
                }

                sortCupStandings();
                k_i_Q = getPlayerCupPosition();
                k_z_t = k_i_Q == 0;
            }

            km_b_419(-1, -1);
            km_J_37();
            k_i_ah = racers.length <= 6 ? racers.length : 6;
            k_i_ai = 0;
            k_i_aj = 0;
            k_i_ak = 0;
            k_z_w = false;
        }

        if (var0 == 1) {
            frameDeltaFixed = milliToFixed(GameEngine.frameDeltaMs);
            if (km_C_10()) {
                k_z_x = true;
            }

            playerRacer.headingAngle = 0;
            int justReleasedKey = GameEngine.getJustReleasedKey();
            km_h_615(milliToFixed(GameEngine.frameDeltaMs));
            switch (k_i_ak) {
                case 0:
                    switch (selectedEventCategory) {
                        case 0:
                            if (k_i_aj < 140) {
                                k_i_aj += 30;
                            } else if (k_i_ai < k_i_ah) {
                                if (k_z_x) {
                                    k_i_ai = k_i_ah;
                                    return;
                                }

                                k_i_ai++;
                                k_i_aj = 0;
                            } else {
                                k_z_w = true;
                            }
                            break;
                        case 1:
                        case 4:
                        case 5:
                            k_i_ai = k_i_ah;
                            k_z_w = true;
                        case 2:
                        case 3:
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) && k_z_w) {
                        if (k_z_s) {
                            k_i_ak++;
                            k_i_aj = 140;
                        } else if (isLastRace()) {
                            pushOrRewindToState(36);
                        } else {
                            km_a_105(8, 40);
                            pushOrRewindToState(4);
                        }

                        k_z_w = false;
                    }
                    break;
                case 1:
                    k_i_aj -= 30;
                    if (k_i_aj <= 0) {
                        k_i_aj = 0;
                        k_i_ak++;
                    }
                    break;
                case 2:
                    k_i_aj += 30;
                    if (k_i_aj > 140) {
                        k_i_aj = 140;
                        k_i_ak++;
                    }
                    break;
                case 3:
                    k_z_w = true;

                    for (int var3 = 0; var3 < racers.length; var3++) {
                        if (k_ai_x[racers[var3].characterType] < k_ai_y[racers[var3].characterType]) {
                            k_ai_x[racers[var3].characterType]++;
                            k_z_w = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) && k_z_w) {
                        k_i_ak++;
                        k_z_w = false;

                        for (int var4 = 0; var4 < racers.length; var4++) {
                            if (k_ai_x[racers[var4].characterType] < k_ai_y[racers[var4].characterType]) {
                                k_ai_x[racers[var4].characterType] = k_ai_y[racers[var4].characterType];
                            }
                        }

                        boolean var5 = false;

                        for (int var6 = 0; var6 < k_ai_J.length; var6++) {
                            RaceEntity racer = km_d_550(k_ai_J[var6]);
                            if (k_ai_L[racer.racePosition] > k_ai_K[var6]) {
                                k_ai_L[racer.racePosition] = k_ai_L[racer.racePosition] - 10;
                                if (k_ai_L[racer.racePosition] < k_ai_K[var6]) {
                                    k_ai_L[racer.racePosition] = k_ai_K[var6];
                                }

                                var5 = true;
                            } else if (k_ai_L[racer.racePosition] < k_ai_K[var6]) {
                                k_ai_L[racer.racePosition] = k_ai_L[racer.racePosition] + 10;
                                if (k_ai_L[racer.racePosition] > k_ai_K[var6]) {
                                    k_ai_L[racer.racePosition] = k_ai_K[var6];
                                }

                                var5 = true;
                            }
                        }

                        if (k_i_P == 0 || !var5) {
                            k_i_P++;
                            if (k_i_P >= k_aai_e[menuSelections[16]].length) {
                                km_a_105(4, 38);
                                pushOrRewindToState(4);
                            } else {
                                km_a_105(8, 40);
                                pushOrRewindToState(4);
                            }
                        }
                    }
                    break;
                case 4:
                    k_z_w = true;

                    for (int var8 = 0; var8 < k_ai_J.length; var8++) {
                        RaceEntity racer2 = km_d_550(k_ai_J[var8]);
                        if (k_ai_L[racer2.racePosition] > k_ai_K[var8]) {
                            k_ai_L[racer2.racePosition] = k_ai_L[racer2.racePosition] - 10;
                            if (k_ai_L[racer2.racePosition] < k_ai_K[var8]) {
                                k_ai_L[racer2.racePosition] = k_ai_K[var8];
                            }

                            k_z_w = false;
                        } else if (k_ai_L[racer2.racePosition] < k_ai_K[var8]) {
                            k_ai_L[racer2.racePosition] = k_ai_L[racer2.racePosition] + 10;
                            if (k_ai_L[racer2.racePosition] > k_ai_K[var8]) {
                                k_ai_L[racer2.racePosition] = k_ai_K[var8];
                            }

                            k_z_w = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11 || km_C_10()) && k_z_w) {
                        k_z_w = false;
                        k_i_P++;
                        if (k_i_P >= k_aai_e[menuSelections[16]].length) {
                            km_a_105(4, 38);
                            pushOrRewindToState(4);
                        } else {
                            km_a_105(8, 40);
                            pushOrRewindToState(4);
                        }
                    }
            }
        }

        if (var0 == 2) {
            km_d_567(false);
            switch (selectedEventCategory) {
                case 0:
                    km_V_74();
                    return;
                case 1:
                    drawTimeResult(racerTotalTimes[playerRacer.racerId]);
                    return;
                case 2:
                case 3:
                default:
                    break;
                case 4:
                    km_af_365(stopAndGoTime);
                    break;
                case 5:
                    drawScoreResult();
                    return;
            }
        }
    }

    private static void km_ai_371(int var0) throws Exception {
        if (var0 == 0) {
            km_b_419(0, -1);
            isScreenDirty = true;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            km_h_615(milliToFixed(GameEngine.frameDeltaMs));
            if (justReleasedKey == 18 || km_C_10()) {
                km_l_657(46);
            }
        }

        if (var0 == 2) {
            GameEngine.graphics.setColor(0);
            GameEngine.graphics.fillRect(0, 0, screenWidth, screenHeight);
            String string = GameEngine.getString(186);
            k_aok_a[1].setCurrentPalette(1);
            short[] shorts = k_aok_a[1].wrapText(string, 310);
            AnimatedSprite sprite = k_aok_a[1];
            int var5 = k_i_aX;
            int screenCenterX2 = screenCenterX;
            short[] shorts2 = shorts;
            String text = string;
            Graphics graphics = GameEngine.graphics;
            sprite.drawWrappedText(graphics, text, shorts2, screenCenterX2, var5, 0, -1, 3, -1);
            if (km_m_663()) {
                k_aok_a[1].setCurrentPalette(0);
                sprite = k_aok_a[1];
                Graphics graphics2 = GameEngine.graphics;
                String string2 = GameEngine.getString(22);
                int var12 = DeviceConfig.screenWidth >> 1;
                int var13 = DeviceConfig.screenHeight - 30;
                int var14 = var12;
                String text2 = string2;
                Graphics g = graphics2;
                sprite.drawString(g, text2, var14, var13, 3, true);
            }
        }
    }

    private static void stateMoreGames(int var0) throws Exception {
        if (var0 == 0) {
            km_c_513();
            km_b_419(-1, -1);
            GameEngine.mapKey(false, 50, 1);
            GameEngine.mapKey(false, 52, 3);
            GameEngine.mapKey(false, 54, 4);
            GameEngine.mapKey(false, 56, 2);
            GameEngine.mapKey(false, 53, 5);
            isMoreGamesNew = false;
            saveGameData();
            InGamePromotion.enterIGP(GameEngine.getString(149), 0);
        }

        if (var0 == 3) {
            GameEngine.mapKey(false, 50, 8);
            GameEngine.mapKey(false, 52, 10);
            GameEngine.mapKey(false, 54, 12);
            GameEngine.mapKey(false, 56, 14);
            GameEngine.mapKey(false, 53, 11);
        }

        if (var0 == 1 && InGamePromotion.updateAndHandleKey(mapKeyToPromotionKey(GameEngine.getJustReleasedKey()))) {
            pushOrRewindToState(6);
        }

        if (var0 == 2) {
            try {
                InGamePromotion.paint(GameEngine.graphics);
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

    private static int mapKeyToPromotionKey(int var0) {
        switch (var0) {
            case 1:
                return 21;
            case 2:
                return 32;
            case 3:
                return 23;
            case 4:
                return 24;
            case 5:
            case 18:
                return 25;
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
                return 0;
            case 19:
                return 26;
        }
    }

    static void addDynamicRoadObject(int var0, int var1, int var2, int var3, int var4) {
        if (dynamicRoadObjects == null) {
            dynamicRoadObjects = new int[4];
        } else {
            dynamicRoadObjects = growIntArray(dynamicRoadObjects, 4);
        }

        int var5 = dynamicRoadObjects.length - 4;
        int var6 = 0;
        switch (var0) {
            case 2:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].start(37, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 3:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].start(38, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 4:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].start(33, 8, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 5:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].start(30, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            default:
                var6 = 0;
        }

        dynamicRoadObjects[var5 + 0] = (var0 & 0xFF) << 24 | (var6 & 0xFF) << 16 | var1 & 65535;
        dynamicRoadObjects[var5 + 1] = var2;
        dynamicRoadObjects[var5 + 2] = var3;
        dynamicRoadObjects[var5 + 3] = var4;
    }

    static int[] growIntArray(int[] ints, int var1) {
        int[] ints2 = null;
        if (ints == null) {
            ints2 = new int[var1];
        } else {
            int var3;
            ints2 = new int[var3 = Math.max(0, ints.length + var1)];
            var3 = Math.min(var3, ints.length);

            try {
                GameEngine.copyArray(ints, 0, ints2, 0, var3);
            } catch (Exception e) {
            }
        }

        for (int var5 = ints2.length - 1; var5 >= ints2.length - var1; var5--) {
            ints2[var5] = -1;
        }

        return ints2;
    }

    static int[] removeIntRange(int[] ints, int var1, int var2) {
        if (ints != null && var1 >= 0 && var1 < ints.length && var2 <= ints.length) {
            int[] ints2 = new int[Math.max(0, ints.length - var2)];

            for (int var4 = 0; var4 < var1; var4++) {
                ints2[var4] = ints[var4];
            }

            for (int var5 = var1 + var2; var5 < ints.length; var5++) {
                ints2[var5 - var2] = ints[var5];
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

    private static void drawLeftRoadEdgeStrip(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, int var10) {
        int var11 = var4;
        int var12;
        int var13;
        int var14;
        if (var1 > var0) {
            if (var0 < var6) {
                var11 = var5 + (var4 - var5) * (var6 - var1) / (var0 - var1) + 1;
                var0 = var6;
            }

            var11--;
            var12 = var0;
            var14 = var11;
            var13 = var1;
        } else {
            if (var1 < var6) {
                var1 = var6;
            }

            var12 = var1;
            var14 = var5;
            var13 = var0;
        }

        int var15 = var3;
        int var16;
        if ((var16 = Math.max(var2, var15)) > var6) {
            if (var13 > var6) {
                if (var9) {
                    int var17 = var10;
                    GameEngine.graphics.setColor(var17);
                    int var18 = var1;
                    fillRectClipped(0, var5, Math.max(var0, var18), viewBottom - var5);
                }

                if (var0 > var1) {
                    int var19 = var8;
                    GameEngine.graphics.setColor(var19);
                    fillTriangleClipped(var13, var11, var1, var5, var12, var11);
                    fillRectClipped(var12, var11, var13 - var12, viewBottom - var11);
                }

                int var20 = var7;
                GameEngine.graphics.setColor(var20);
                fillTriangleClipped(var13, var11, var1, var5, var0, var14);
                if (var11 != var4) {
                    fillRectClipped(var12, var11, var13 - var12, var4 - var11);
                }
            }

            int var21 = var7;
            GameEngine.graphics.setColor(var21);
            if (var16 > var13) {
                fillRectClipped(var13, var5, var16 - var13, var4 - var5);
            }
        }
    }

    private static void drawRightRoadEdgeStrip(
        int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, boolean var10, int var11
    ) {
        int var12 = var4;
        int var13;
        int var14;
        int var15;
        if (var1 < var0) {
            if (var0 > var7) {
                var12 = var5 + (var4 - var5) * (var7 - var1) / (var0 - var1) + 1;
                var0 = var7;
            }

            var12--;
            var13 = var0;
            var14 = var1;
            var15 = var12;
        } else {
            if (var1 > var7) {
                var1 = var7;
            }

            var13 = var1;
            var14 = var0;
            var15 = var5;
        }

        int var16 = var3;
        int var17;
        if ((var17 = Math.min(var2, var16)) < var7) {
            if (var14 < var7) {
                if (var10) {
                    int var18 = var11;
                    GameEngine.graphics.setColor(var18);
                    int var19 = var1;
                    int var20 = Math.min(var0, var19);
                    int var21 = var1;
                    fillRectClipped(var20, var5, viewWidth - Math.min(var0, var21), viewBottom - var5);
                }

                if (var0 < var1) {
                    int var22 = var9;
                    GameEngine.graphics.setColor(var22);
                    fillTriangleClipped(var14, var12, var1, var5, var13, var12);
                    fillRectClipped(var14, var12, var13 - var14, viewBottom - var12);
                }

                int var23 = var8;
                GameEngine.graphics.setColor(var23);
                fillTriangleClipped(var14, var12, var1, var5, var0, var15);
                if (var12 != var4) {
                    fillRectClipped(var1, var12, var13 - var14, var4 - var12);
                }
            }

            int var24 = var8;
            GameEngine.graphics.setColor(var24);
            if (var17 < var14) {
                if (var17 < var6) {
                    var17 = var6;
                }

                fillRectClipped(var17, var5, var14 - var17, var4 - var5);
            }
        }
    }

    private static void drawGroundSides(
        boolean var0, boolean var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11, int var12, int var13
    ) {
        boolean groundHillFalling = isGroundHillFalling(var12);
        boolean groundHillFalling2 = isGroundHillFalling(var13);
        var12 = getGroundHillAngle(var12);
        var13 = getGroundHillAngle(var13);
        boolean var16 = var12 != 0 && !groundHillFalling;
        boolean var17 = var13 != 0 && !groundHillFalling2;
        if (!var0) {
            int var18 = var3;
            int var19 = Math.max(var2, var18) + 4;
            int var20 = var9;
            int var21 = Math.min(var19, var20);
            if (var8 < var21) {
                int var22 = var10;
                GameEngine.graphics.setColor(var22);
                if (!groundHillFalling && !groundHillFalling2) {
                    fillRectClipped(var8, var7, var21 - var8, var6 - var7);
                } else if (var12 != 0 && var2 > var8) {
                    int var23 = var6 - GameEngine.fixedToInt(GameEngine.tan(var12) * (var2 - var8 + 4));
                    if (var6 >= viewBottom && var23 < viewBottom) {
                        int lastLeftStripColor2 = lastLeftStripColor;
                        GameEngine.graphics.setColor(lastLeftStripColor2);
                        fillTriangleClipped(var8, var23, var8, var6, var2, var6);
                    }

                    int var25 = var10;
                    GameEngine.graphics.setColor(var25);
                    fillTriangleClipped(var8, var23, var2, var6, var3, var7);
                    if (var13 != 0) {
                        int var26;
                        if ((var26 = var7 - GameEngine.fixedToInt(GameEngine.tan(var13) * (var3 - var8 + 4))) < var23) {
                            fillTriangleClipped(var8, var23, var3, var7, var8, var26);
                        }
                    } else if (var7 < var23) {
                        fillTriangleClipped(var8, var7, var8, var23, var3, var7);
                    }
                } else {
                    fillRectClipped(var8, var7, var21 - var8, var6 - var7);
                    if (var13 != 0) {
                        int var27 = var7 - GameEngine.fixedToInt(GameEngine.tan(var13) * (var3 - var8 + 4));
                        fillTriangleClipped(var8, var27, var8, var7, var3, var7);
                    }
                }
            }
        }

        if (!var1) {
            var2 += var4;
            var3 += var5;
            int var28 = var3;
            int var29 = Math.min(var2, var28) - 4;
            int var30 = var8;
            int var31 = Math.max(var29, var30);
            if (var9 > var31) {
                int var32 = var11;
                GameEngine.graphics.setColor(var32);
                if (!var16 && !var17) {
                    fillRectClipped(var31, var7, var9 - var31, var6 - var7);
                    return;
                }

                if (var12 != 0 && var2 < var9) {
                    int var33 = var6 - GameEngine.fixedToInt(GameEngine.tan(var12) * (var9 - var2 + 4));
                    int var34 = var11;
                    GameEngine.graphics.setColor(var34);
                    if (var6 >= viewBottom && var33 < viewBottom) {
                        int lastRightStripColor2 = lastRightStripColor;
                        GameEngine.graphics.setColor(lastRightStripColor2);
                        fillTriangleClipped(var2, var6, var9, var6, var9, var33);
                    }

                    fillTriangleClipped(var2, var6, var9, var33, var3, var7);
                    if (var13 != 0) {
                        int var36;
                        if (var9 > var3 && (var36 = var7 - GameEngine.fixedToInt(GameEngine.tan(var13) * (var9 - var3 + 4))) < var33) {
                            fillTriangleClipped(var3, var7, var9, var33, var9, var36);
                            return;
                        }
                    } else if (var7 < var33) {
                        fillTriangleClipped(var3, var7, var9, var33, var9, var7);
                    }
                } else {
                    fillRectClipped(var31, var7, var9 - var31, var6 - var7);
                    if (var13 != 0 && var9 > var3) {
                        int var37 = var7 - GameEngine.fixedToInt(GameEngine.tan(var13) * (var9 - var3 + 4));
                        fillTriangleClipped(var9, var37, var3, var7, var9, var7);
                        return;
                    }
                }
            }
        }
    }

    static int getLeftLaneBlockEdge(int var0) {
        int var1 = segmentRoadFlags[var0] & 1;
        return -roadHalfWidth + var1 * laneWidth;
    }

    static int getRightLaneBlockEdge(int var0) {
        int var1 = segmentRoadFlags[var0] >> 1 & 1;
        return roadHalfWidth - var1 * laneWidth;
    }

    private static void drawRoadSegments(boolean var0) {
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        boolean var10 = false;
        boolean var11 = false;
        boolean var12 = false;
        k_i_dQ = viewBottom;
        int viewBottom2 = viewBottom;
        int var14 = viewLeftX - viewOffsetX;
        int viewWidth2 = viewWidth;
        int var16 = 0;
        byte var17 = 0;
        byte var18 = 0;
        boolean var19 = maybeSegmentFlagsU != null;

        int var20;
        for (int i = (var20 = var0 ? 0 : 16) + 15 - 1; i >= var20; i--) {
            boolean var22 = false;
            boolean var23 = false;
            int var24;
            if (k_ai_aJ[i] != 0
                && k_ai_aJ[i + 1] != 0
                && Math.abs(var24 = slotHeading[i]) < k_i_al
                && (var0 || slotSegmentIndex[i] != slotSegmentIndex[i - var20])) {
                int var25 = slotSegmentIndex[i];
                if (var19) {
                    var17 = maybeSegmentFlagsU[var25];
                    var18 = maybeSegmentFlagsU[(var25 + 1) % segmentCount];
                }

                k_ai_aB[i] = viewBottom2;
                k_ai_aC[i] = var14;
                k_ai_aD[i] = viewWidth2;
                int var26 = k_ai_aH[i];
                int var27 = k_ai_aI[i];
                int var28 = k_ai_aJ[i];
                int var29 = k_ai_aH[i + 1];
                int var30 = k_ai_aI[i + 1];
                int var31 = k_ai_aJ[i + 1];
                var4 = segmentRoadFlags[var25] & 1;
                var5 = segmentRoadFlags[var25] >> 1 & 1;
                int var32;
                int var33;
                int var34;
                int var35;
                if (var4 <= 0 && var5 <= 0) {
                    var32 = var26;
                    var33 = var29;
                    var34 = var28;
                    var35 = var31;
                    k_ai_aF[i] = -roadHalfWidth;
                    k_ai_aG[i] = roadHalfWidth;
                } else if (var4 + var5 >= laneDivisions) {
                    var32 = var26 + (var28 >> 1);
                    var33 = var29 + (var31 >> 1);
                    var34 = 0;
                    var35 = 0;
                } else {
                    int var36 = var28 / laneDivisions;
                    int var37 = var31 / laneDivisions;
                    int var38 = var36 * var4;
                    int var39 = var37 * var4;
                    var32 = var26 + var38;
                    var34 = var28 - (var38 + var36 * var5);
                    var33 = var29 + var39;
                    var35 = var31 - (var39 + var37 * var5);
                    k_ai_aF[i] = -roadHalfWidth + laneWidth * var4;
                    k_ai_aG[i] = roadHalfWidth - laneWidth * var5;
                }

                if (var4 != var6 || var5 != var7) {
                    var10 = false;
                }

                var6 = var4;
                var7 = var5;
                if (var27 >= viewTopY && var30 <= viewBottom) {
                    int var40;
                    if ((var40 = slotCameraDepth[i]) > k_i_dI) {
                        var3 = (var40 - k_i_dI << 8) / (15360 - k_i_dI);
                    } else {
                        var3 = 0;
                    }

                    var16 = var14 + viewWidth2;
                    if (var30 < viewTopY) {
                        var30 = viewTopY;
                    }

                    if (k_ai_aD[i] > 0) {
                        int var41 = (var25 & 1) == 0 ? 0 : 1;
                        var2 = getRoadPaletteValue(2, var25, var41);
                        var1 = getRoadPaletteValue(1, var25, var41);
                        var2 = blendColors(k_i_dG, var2, var3);
                        var1 = blendColors(k_i_dG, var1, var3);
                        int roadPaletteValue = getRoadPaletteValue(2, var25, 2);
                        int roadPaletteValue2 = getRoadPaletteValue(1, var25, 2);
                        roadPaletteValue = blendColors(k_i_dG, roadPaletteValue, var3);
                        roadPaletteValue2 = blendColors(k_i_dG, roadPaletteValue2, var3);
                        if ((segmentSurfaceStyle[var25] & 192) == 64) {
                            int var44 = segmentSurfaceStyle[var25] & 15;
                            int var45 = k_aai_E[var44][var25 & 1] & 16777215;
                            boolean var46 = false;
                            boolean var47 = false;
                            int var48 = (var25 + 1) % segmentCount;
                            if ((segmentSurfaceStyle[var48] & 192) != 64) {
                                var46 = true;
                                var47 = true;
                                var10 = false;
                            } else if ((k_ab_j[segmentSurfaceStyle[var48] & 15] & 1) == 0 && (k_ab_j[var44] & 1) != 0) {
                                var46 = true;
                                var10 = false;
                            } else if ((k_ab_j[segmentSurfaceStyle[var48] & 15] & 2) == 0 && (k_ab_j[var44] & 2) != 0) {
                                var47 = true;
                                var10 = false;
                            }

                            int var49;
                            if (((var49 = k_aai_E[var44][var25 & 1]) & 16777215) != 16711935) {
                                var49 = blendColors(k_i_dH, var49, var3);
                            }

                            int var50 = k_ai_aL[var44];
                            int var51 = k_ai_aA[i];
                            if (!var10) {
                                var11 = false;
                                var12 = false;
                                byte var52 = k_ab_j[var44];
                                int var53 = k_ai_aA[i + 1];
                                int var54 = GameEngine.fixedToInt(var50 * var53);
                                if ((var52 & 1) != 0) {
                                    var8 = var33 - var54;
                                    var11 = true;
                                }

                                if ((var52 & 2) != 0) {
                                    var9 = var33 + var35 + var54;
                                    var12 = true;
                                }

                                var10 = true;
                            }

                            var50 = GameEngine.fixedToInt(var50 * var51);
                            int var55 = 0;
                            if (var45 != 1193046) {
                                if (var11) {
                                    int var56 = var8;
                                    int var57;
                                    var8 = var57 = var32 - var50;
                                    int var58 = var14;
                                    if (!var0) {
                                        int var59 = k_ai_aH[i - 15];
                                        int var60 = k_ai_aJ[i - 15];
                                        int var61 = var59 + var60;
                                        var58 = Math.max(var14, var61);
                                    }

                                    drawLeftRoadEdgeStrip(var57, var56, var32 + 4, var33 + 4, var27, var30, var58, var1, var49, var46, roadPaletteValue2);
                                    var22 = true;
                                    int var62 = var33;
                                    var55 = Math.max(var32, var62);
                                }

                                if (var12) {
                                    int var63 = var9;
                                    int var64;
                                    var9 = var64 = var32 + var34 + var50;
                                    drawRightRoadEdgeStrip(
                                        var64, var63, var32 + var34 - 4, var33 + var35 - 4, var27, var30, var55, var16, var2, var49, var47, roadPaletteValue
                                    );
                                    var23 = true;
                                }
                            } else {
                                if (var11) {
                                    var22 = true;
                                }

                                if (var12) {
                                    var23 = true;
                                }
                            }
                        }

                        drawGroundSides(var22, var23, var32, var33, var34, var35, var27, var30, var14, var16, var1, var2, var17, var18);
                    }
                }

                if (var27 >= viewBottom) {
                    if (var19 && maybeSegmentFlagsU[var25] != 0) {
                        lastLeftStripColor = var1;
                        lastRightStripColor = var2;
                    } else {
                        lastLeftStripColor = 16711935;
                        lastRightStripColor = 16711935;
                    }
                }

                if (i + 1 < var20 + 15) {
                    var25 = slotSegmentIndex[i + 1];
                }

                if ((segmentSurfaceStyle[var25] & 32) != 0) {
                    var10 = false;
                }
            }
        }

        k_ai_aC[var20 + 15] = var14;
        k_ai_aD[var20 + 15] = viewWidth2;
    }

    private static void km_c_542(boolean var0) {
        int var1 = 0;
        int var2 = 0;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        Image image = null;
        k_i_dQ = viewBottom;
        int viewBottom2 = viewBottom;
        int var10 = viewLeftX - viewOffsetX;
        int viewWidth2 = viewWidth;

        int var12;
        for (int var13 = var12 = var0 ? 0 : 15; var13 < var12 + 15; var13++) {
            int var14;
            if (k_ai_aJ[var13] != 0
                && k_ai_aJ[var13 + 1] != 0
                && Math.abs(var14 = slotHeading[var13]) < k_i_al
                && (var0 || slotSegmentIndex[var13] != slotSegmentIndex[var13 - var12])) {
                int var15 = slotSegmentIndex[var13];
                k_ai_aB[var13] = viewBottom2;
                k_ai_aC[var13] = var10;
                k_ai_aD[var13] = viewWidth2;
                int var16 = k_ai_aH[var13];
                int var17 = k_ai_aI[var13];
                int var18 = k_ai_aJ[var13];
                int var19 = k_ai_aH[var13 + 1];
                int var20 = k_ai_aI[var13 + 1];
                int var21 = k_ai_aJ[var13 + 1];
                var6 = segmentRoadFlags[var15] & 1;
                var7 = segmentRoadFlags[var15] >> 1 & 1;
                if (var17 >= viewTopY && var20 <= viewBottom) {
                    if (var17 < var20) {
                        if (var17 < viewBottom2) {
                            viewBottom2 = var17 + 1;
                        }

                        k_ai_aB[var13] = viewBottom2;
                    } else if (var17 >= var20) {
                        var1 = var17;
                        if (var17 >= k_i_dQ) {
                            var1 = k_i_dQ - 1;
                        } else if (var1 >= viewBottom) {
                            var1 = viewBottom - 1;
                        }

                        if (var20 < viewTopY) {
                            var20 = viewTopY;
                        }

                        if (var1 >= var20 && k_ai_aD[var13] > 0) {
                            var4 = (var19 - var16 << 16) / (var20 - var17 - 1);
                            var3 = (var21 - var18 << 16) / (var20 - var17 - 1);
                            var5 = (var16 << 16) + (var1 - var17) * var4;
                            var2 = (var18 << 16) + (var1 - var17) * var3;
                            if (var6 + var7 >= laneDivisions) {
                                k_i_dQ = var20;
                            } else {
                                if (segmentRoadsideImage[(var15 << 1) + 1] != 6) {
                                    Image[] images = k_aaimage_a[segmentRoadsideImage[var15 << 1]];

                                    while (var1 >= var20) {
                                        int var23 = 0;

                                        int var24;
                                        int var25;
                                        int var26;
                                        do {
                                            var24 = var26 = var2 >> 16;
                                            var26 >>= 1;
                                            var26 -= 25;
                                            if ((var26 = (var26 >> 3) + var23++) >= images.length - 1) {
                                                var26 = images.length - 1;
                                                var25 = (image = images[var26]).getWidth() << 1;
                                                break;
                                            }

                                            if (var26 < 0) {
                                                var26 = 0;
                                            }
                                        } while ((var25 = (image = images[var26]).getWidth() << 1) < var24);

                                        int var27 = var25 - var24;
                                        int var28 = var5 >> 16;
                                        int var29 = var27 >> 1;
                                        int var30 = k_as_k[var26] * var6;
                                        var28 += var30;
                                        int var31;
                                        var24 = (var31 = var24 - var30) - var7 * k_as_k[var26];
                                        int var32;
                                        if ((var32 = var28 - k_ai_aC[var13]) < 0) {
                                            var24 += var32;
                                            var29 -= var32;
                                            var28 = k_ai_aC[var13];
                                        }

                                        if ((var32 = k_ai_aC[var13] + k_ai_aD[var13] - (var28 + var24)) < 0) {
                                            var24 += var32;
                                        }

                                        if (var24 > 0) {
                                            int var33 = var24;
                                            if (var29 + var33 > image.getWidth()) {
                                                var33 = image.getWidth() - var29;
                                            }

                                            if (var28 + var33 > 0) {
                                                GameEngine.graphics.setClip(var28, var1, var33, 1);
                                                GameEngine.graphics.drawImage(image, var28 - var29, var1, 0);
                                                GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                                            }

                                            if (var28 + var33 < DeviceConfig.screenWidth) {
                                                int var34 = var24 - var33;
                                                GameEngine.drawRegion(image, image.getWidth() - var34, 0, var34, 1, 2, var28 + var33, var1, 20);
                                            }
                                        }

                                        var1--;
                                        var5 -= var4;
                                        var2 -= var3;
                                    }
                                } else {
                                    GameEngine.graphics.setColor(4009287);
                                    GameEngine.graphics.fillRect(-10, var20, screenWidth + 20, var17 - var20);
                                }

                                k_i_dQ = var1 + 1;
                            }
                        }
                    }
                }
            }
        }

        k_ai_aC[var12 + 15] = var10;
        k_ai_aD[var12 + 15] = viewWidth2;
    }

    private static void maybeDrawBackgroundImageSpan(
        int[] ints, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11
    ) {
        if (var2 < var3 && var4 <= var5 && var6 <= var7) {
            int screenWidth2 = DeviceConfig.screenWidth;
            int screenHeight2 = DeviceConfig.screenHeight;
            if (var3 > 0 && var2 < screenHeight2) {
                boolean var14 = (var10 & 2) != 0;
                int var15 = k_i_fL;
                int var16 = k_i_fM;
                int var17 = var4;
                int var18 = var6;
                if (var8 > 0) {
                    var4 += var8 * (var5 - var4 + 1) / laneDivisions;
                    var6 += var8 * (var7 - var6 + 1) / laneDivisions;
                }

                if (var9 > 0) {
                    var5 -= var9 * (var5 - var17 + 1) / laneDivisions;
                    var7 -= var9 * (var7 - var18 + 1) / laneDivisions;
                }

                if (var4 <= var5 && var6 <= var7) {
                    int var19;
                    var17 = var19 = var3 - var2;
                    int var20 = (var18 = var16 << DeviceConfig.fixedPointShift) / var17;
                    int var21 = 0;
                    if (var14) {
                        var21 = var18 - var20;
                        var20 = -var20;
                    }

                    int var22 = var6 - var4;
                    int var23 = var7 - var5;
                    int var24 = (var22 << DeviceConfig.fixedPointShift) / var17;
                    int var25 = (var23 << DeviceConfig.fixedPointShift) / var17;
                    int var26 = var4 << DeviceConfig.fixedPointShift;
                    int var27 = var5 << DeviceConfig.fixedPointShift;
                    if (var2 < 0) {
                        int var28 = 0 - var2;
                        if ((var19 -= var28) <= 0) {
                            return;
                        }

                        if ((var21 += var20 * var28) < 0 || var21 >= var18) {
                            return;
                        }

                        var26 += var24 * var28;
                        var27 += var25 * var28;
                        var4 = GameEngine.fixedToInt(var26);
                        var5 = GameEngine.fixedToInt(var27);
                        var2 = 0;
                    }

                    int var29;
                    if ((var29 = GameEngine.fixedToInt(var21)) >= 0 && var29 < var16) {
                        if (var3 > screenHeight2) {
                            int var30 = var3 - screenHeight2;
                            if ((var19 -= var30) <= 0) {
                                return;
                            }

                            var6 = GameEngine.fixedToInt((var6 << DeviceConfig.fixedPointShift) - var24 * var30);
                            var7 = GameEngine.fixedToInt((var7 << DeviceConfig.fixedPointShift) - var25 * var30);
                            var3 = screenHeight2;
                        }

                        int var31 = var4 <= var6 ? var4 : var6;
                        int var32 = var5 >= var7 ? var5 : var7;
                        if (var31 < screenWidth2 && var32 > 0) {
                            if (var31 < 0) {
                                var31 = 0;
                            }

                            if (var32 > screenWidth2) {
                                var32 = screenWidth2;
                            }

                            int var33;
                            if ((var33 = var32 - var31) > 0) {
                                int var34 = GameEngine.fixedToInt(var26);
                                int var35 = GameEngine.fixedToInt(var27);
                                int var36 = 0;
                                int var37 = 0;
                                int var38 = 0;
                                int[] scanlineBuffer2 = scanlineBuffer;
                                boolean var40 = var7 <= var31;
                                boolean var41 = var6 >= var32;
                                int var42 = (GameEngine.FIXED_ONE << 1) / 3;

                                for (int var43 = var2; var43 < var3; var43++) {
                                    if (var34 >= var32) {
                                        if (var41) {
                                            var19 -= var3 - var43;
                                            break;
                                        }
                                    } else if (var35 <= var31) {
                                        if (var40) {
                                            var19 -= var3 - var43;
                                            break;
                                        }
                                    } else if (var34 < var35) {
                                        int var44 = 0;
                                        int var45 = var38;
                                        var37 = var29 * var15;
                                        int var46;
                                        boolean var47 = (var46 = (var15 << DeviceConfig.fixedPointShift) / (var35 - var34)) < var42;
                                        if (var34 != var31) {
                                            if (var34 < var31) {
                                                var44 = 0 + var46 * (var31 - var34);
                                                var34 = var31;
                                            } else {
                                                int var48 = var34 - var31;
                                                var45 += var48;
                                                System.arraycopy(k_ai_aZ, 0, scanlineBuffer2, var38, var48);
                                            }
                                        }

                                        if (var35 != var32) {
                                            if (var35 > var32) {
                                                var35 = var32;
                                            } else {
                                                System.arraycopy(k_ai_aZ, 0, scanlineBuffer2, var38 + var35 - var31, var32 - var35);
                                            }
                                        }

                                        if (var47) {
                                            int var49 = 0;
                                            int var50 = ints[var37];

                                            while (var34 < var35) {
                                                var36 = var44 >> DeviceConfig.fixedPointShift;
                                                if (var49 != var36) {
                                                    var37 += var36 - var49;
                                                    var50 = ints[var37];
                                                    var49 = var36;
                                                }

                                                scanlineBuffer2[var45] = var50;
                                                var45++;
                                                var44 += var46;
                                                var34++;
                                            }
                                        } else {
                                            while (var34 < var35) {
                                                scanlineBuffer2[var45] = ints[var37 + (var44 >> DeviceConfig.fixedPointShift)];
                                                var45++;
                                                var44 += var46;
                                                var34++;
                                            }
                                        }
                                    }

                                    var38 += var33;
                                    var26 += var24;
                                    var27 += var25;
                                    var21 += var20;
                                    var34 = var26 >> DeviceConfig.fixedPointShift;
                                    var35 = var27 >> DeviceConfig.fixedPointShift;
                                    var29 = var21 >> DeviceConfig.fixedPointShift;
                                }

                                if (var19 > 0) {
                                    int var51 = var19;
                                    int var52 = var33;
                                    int var53 = var2;
                                    int var54 = var31;
                                    int var55 = var33;
                                    int[] ints2 = scanlineBuffer2;
                                    Graphics graphics = GameEngine.graphics;
                                    GameEngine.drawRgb(GameEngine.graphics, ints2, 0, var55, var54, var53, var52, var51, true, true, 0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static int getSegmentLengthAtLateral(int var0, int var1) {
        if (segmentCurve[var0] == 0) {
            return 1024;
        } else {
            return segmentCurve[var0] > 0
                ? 1024 + GameEngine.fixedToInt((roadHalfWidth + var1) * GameEngine.tan(segmentCurve[var0]))
                : 1024 + GameEngine.fixedToInt((roadHalfWidth - var1) * GameEngine.tan(-segmentCurve[var0]));
        }
    }

    private static void km_d_567(boolean var0) {
        int var1 = nextSegment(cameraSegment);
        int var2;
        if (segmentCurve[var1] != 0) {
            int segmentLengthAtLateral = getSegmentLengthAtLateral(var1, cameraLateral);
            var2 = cameraProgress * 1024 / segmentLengthAtLateral;
        } else {
            var2 = cameraProgress;
        }

        int var4;
        if (cameraYaw + cameraYawExtra != 0) {
            var2 = GameEngine.fixedToInt(var2 * GameEngine.cos(cameraYaw + cameraYawExtra));
            var4 = -(cameraLateral - GameEngine.fixedToInt(GameEngine.tan(cameraYaw + cameraYawExtra) * var2));
        } else {
            var4 = -cameraLateral;
        }

        var2 = -var2;
        km_a_264(true, cameraSegment, cameraYaw + cameraYawExtra, var4, var2, -appliedCameraHeight);
        km_bC_464();
        km_e_579(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        drawRoadSegments(true);

        for (int var5 = 0; var5 < racers.length; var5++) {
            projectRaceEntity(racers[var5], true);
            if (k_z_y) {
                projectRaceEntity(racers[var5], false);
            }
        }

        for (int var6 = 0; var6 < itemProjectiles.length; var6++) {
            if (itemProjectiles[var6].isActive) {
                projectRaceEntity(itemProjectiles[var6], true);
            }
        }

        if (k_i_cB == 1) {
            km_bH_469();
        }

        drawRoadsideObjects(k_z_y);
        RaceEffects.drawQueuedEffects();
        RaceEffects.drawPopups();
        if (!var0) {
            drawSpeedLines();
        }
    }

    private static void maybeProjectRoadPoint(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        k_ai_aJ[var0] = 0;
        k_ai_aA[var0] = 0;
        if (var7 >= 200) {
            if (var4 < 200) {
                var3 += (var6 - var3) * (200 - var4) / (var7 - var4);
                var5 += (var8 - var5) * (200 - var4) / (var7 - var4);
                var4 = 200;
            }

            int maybeCameraPresetParam2 = maybeCameraPresetParam;
            int var10 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var4;
            int var11 = maybeCameraPreset - GameEngine.fixedToInt(var5 * var10);
            int var12 = screenCenterX + GameEngine.fixedToInt(var3 * var10);
            int var13 = GameEngine.fixedToInt((roadHalfWidth << 1) * var10);
            k_ai_aH[var0] = var12;
            k_ai_aI[var0] = var11;
            k_ai_aJ[var0] = var13;
        }

        if (var7 >= 200) {
            if ((var4 = var1 - convertFixedPointBits(var2, DeviceConfig.fixedPointShift, 10)) < 10) {
                var4 = 10;
            }

            int maybeCameraPresetParam3 = maybeCameraPresetParam;
            k_ai_aE[var0] = Math.abs((maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var4);
            if (var4 < 200) {
                var4 = 200;
            }

            int maybeCameraPresetParam4 = maybeCameraPresetParam;
            k_ai_aA[var0] = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var4;
        }
    }

    private static void km_a_264(boolean var0, int var1, int var2, int var3, int var4, int var5) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = var1;
        int var10 = var2;
        int var11 = segmentSlope[var9] - (cameraPitch + cameraPitchOffset);
        int var12 = var3;
        int var13 = var4;
        int var14 = var5;
        int var15 = GameEngine.fixedToInt(playerRacer.segmentProgress * GameEngine.cos(var11 - GameEngine.ANGLE_90));
        if (playerRacer.segmentIndex != cameraSegment) {
            var15 += GameEngine.fixedToInt(GameEngine.cos(segmentSlope[cameraSegment] - (cameraPitch + cameraPitchOffset) - GameEngine.ANGLE_90) << 10);
        }

        var14 -= var15 + maybeSmoothedPlayerValue;
        int var16 = 0;

        int var17;
        for (var17 = 0; var17 < 15; var17++) {
            k_as_l[var17] = 0;
            slotHeading[var17] = var10;
            int var18 = -GameEngine.cos(var10 - GameEngine.ANGLE_90);
            var16 = GameEngine.cos(var11);
            int var19 = GameEngine.cos(var11 - GameEngine.ANGLE_90);
            slotSegmentIndex[var17] = var9;
            slotCameraX[var17] = var12;
            slotCameraDepth[var17] = var13;
            maybeSlotCameraY[var17] = var14;
            slotDirX[var17] = var18;
            slotDirZ[var17] = var16;
            slotDirY[var17] = var19;
            int var20 = var12 - roadHalfWidth;
            int var21 = var13;
            int var22 = var14;
            var12 += convertFixedPointBits(var18, DeviceConfig.fixedPointShift, 10);
            var13 += convertFixedPointBits(var16, DeviceConfig.fixedPointShift, 10);
            var14 += convertFixedPointBits(var19, DeviceConfig.fixedPointShift, 10);
            var6 = var12 - roadHalfWidth;
            var7 = var13;
            var8 = var14;
            maybeProjectRoadPoint(var17, var13, var16, var20, var21, var22, var6, var7, var8);
            var9 = nextSegment(var9);
            var10 += segmentCurve[var9];
            var11 = segmentSlope[var9] - (cameraPitch + cameraPitchOffset);
        }

        k_ai_aJ[var17] = 0;
        k_ai_aA[var17] = 0;
        if (var7 >= 200 && var16 > 0) {
            int maybeCameraPresetParam2 = maybeCameraPresetParam;
            int var24 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var7;
            int var25 = maybeCameraPreset - GameEngine.fixedToInt(var8 * var24);
            int var26 = screenCenterX + GameEngine.fixedToInt(var6 * var24);
            int var27 = GameEngine.fixedToInt((roadHalfWidth << 1) * var24);
            slotCameraX[var17] = var12;
            slotCameraDepth[var17] = var13;
            maybeSlotCameraY[var17] = var14;
            if (var27 < 25) {
                var26 += var27 - 25 >> 1;
                var27 = 25;
            }

            k_ai_aH[var17] = var26;
            k_ai_aI[var17] = var25;
            k_ai_aJ[var17] = var27;
            k_ai_aA[var17] = var24;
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

    static int km_f_588(int var0) {
        return maybeBranchTableA[var0 + 2];
    }

    static int km_g_601(int var0) {
        return maybeBranchTableA[var0 + 3];
    }

    static int km_h_613(int var0) {
        return maybeBranchTableB[var0 + 0];
    }

    static int km_i_625(int var0) {
        return maybeBranchTableB[var0 + 1];
    }

    private static void projectRaceEntity(RaceEntity racer, boolean var1) {
        racer.visibleSlot = -1;
        if (racer.isActive) {
            int var2 = var1 ? 0 : 16;
            int var3 = -1;

            for (int var4 = var2; var4 < var2 + 15; var4++) {
                if (racer.segmentIndex == slotSegmentIndex[var4]) {
                    var3 = var4;
                    break;
                }
            }

            if (var3 >= 0) {
                racer.visibleSlot = var3;
                if ((var3 < var2 + 15 - 1 || var3 == var2 + 15 - 1 && racer.segmentProgress < cameraProgress) && racer.projectToScreen(var3)) {
                    short var5 = k_as_l[var3];
                    RaceEntity[] var6 = k_aaos_a[var3];
                    int var7 = 0;
                    if (var5 < var6.length) {
                        while (var7 < var5 && var6[var7].segmentProgress >= racer.segmentProgress) {
                            var7++;
                        }

                        for (int var8 = var5; var8 > var7; var8--) {
                            var6[var8] = var6[var8 - 1];
                        }

                        var6[var7] = racer;
                        k_as_l[var3]++;
                    }
                }
            }
        }
    }

    private static void setScreenOffset(int var0, int var1) {
        if (isScreenOffsetApplied) {
            int var2 = var0 - viewOffsetX;
            int var3 = var1 - viewOffsetY;
            int var4 = var2;
            GameEngine.graphics.translate(var4, var3);
            viewOffsetX = var0;
            viewOffsetY = var1;
        } else {
            int var5 = var0 - viewOffsetX;
            int var6 = var1 - viewOffsetY;
            int var7 = var5;
            GameEngine.graphics.translate(var7, var6);
            viewOffsetX = var0;
            viewOffsetY = var1;
        }
    }

    private static void km_e_579(int var0, int var1, int var2, int var3) {
        int var4 = var0 - viewOffsetX;
        int var5 = var1 - viewOffsetY;
        int var6 = var3;
        int var7 = var2;
        int var8 = var5;
        int var9 = var4;
        GameEngine.setClip(GameEngine.graphics, var9, var8, var7, var6);
    }

    private static void km_f_595(int var0, int var1, int var2, int var3) {
        int var4 = var0 - viewOffsetX;
        int var5 = var1 - viewOffsetY;
        int var6 = var3;
        int var7 = var2;
        int var8 = var5;
        int var9 = var4;
        GameEngine.clipRect(GameEngine.graphics, var9, var8, var7, var6);
    }

    private static void fillRectClipped(int var0, int var1, int var2, int var3) {
        int var4;
        int var5 = (var4 = GameEngine.getClipX(GameEngine.graphics)) + GameEngine.getClipWidth(GameEngine.graphics);
        int var6;
        int var7 = (var6 = GameEngine.getClipY(GameEngine.graphics)) + GameEngine.getClipHeight(GameEngine.graphics);
        if (var0 < var5 && var0 + var2 >= var4 && var1 < var7 && var1 + var3 >= var6) {
            if (var0 < var4) {
                int var8 = var4 - var0;
                var0 += var8;
                var2 -= var8;
            }

            if (var0 + var2 >= var5) {
                int var9 = var0 + var2 - var5;
                var2 -= var9;
            }

            if (var1 < var6) {
                int var10 = var6 - var1;
                var1 += var10;
                var3 -= var10;
            }

            if (var1 + var3 >= var7) {
                int var11 = var1 + var3 - var7;
                var3 -= var11;
            }

            int var12 = var3;
            int var13 = var2;
            int var14 = var1;
            int var15 = var0;
            GameEngine.fillRect(GameEngine.graphics, var15, var14, var13, var12);
        }
    }

    private static void drawLineSegment(int var0, int var1, int var2, int var3) {
        GameEngine.drawLine(var0, var1, var2, var3);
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

    private static int km_k_650(int var0, int var1) {
        int var2;
        var1 = (var2 = var1 * 255) >> 8;
        int var3 = ((var0 & 0xFF0000) >> 16) + var1;
        int var4 = ((var0 & 0xFF00) >> 8) + var1;
        int var5 = (var0 & 0xFF) + var1;
        if (var3 < 0) {
            var3 = 0;
        } else if (var3 > 255) {
            var3 = 255;
        }

        if (var4 < 0) {
            var4 = 0;
        } else if (var4 > 255) {
            var4 = 255;
        }

        if (var5 < 0) {
            var5 = 0;
        } else if (var5 > 255) {
            var5 = 255;
        }

        return -16777216 + (var3 << 16) + (var4 << 8) + var5;
    }

    private static void drawSpeedLines() {
        if (playerRacer.boostTimer > 0) {
            km_f_595(viewLeft + 1, viewTop + 1, viewWidth - 2, viewHeight - 2);

            for (int var0 = 0; var0 < 10; var0++) {
                boolean var1;
                if (!(var1 = var0 % 2 == 1) || playerRacer.driftDirection != 0) {
                    int var2 = GameEngine.cos(k_aai_f[var0][0] - GameEngine.ANGLE_90) << 4;
                    int var3 = GameEngine.cos(k_aai_f[var0][0]) << 4;
                    int var4 = (60 + k_aai_f[var0][1]) / 10;
                    if (k_aai_f[var0][0] >= 624 && k_aai_f[var0][0] <= 1416) {
                        int var5 = playerRacer.driftDirection != 0 && var1 ? 16740864 : 13683912;
                        GameEngine.graphics.setColor(var5);
                    } else {
                        int var6 = playerRacer.driftDirection != 0 && var1 ? 16733184 : 16777215;
                        GameEngine.graphics.setColor(var6);
                    }

                    GameEngine.drawLine(
                        RaceHudLayout.k_i_h + GameEngine.fixedToInt(var2 * 20),
                        RaceHudLayout.k_i_i + GameEngine.fixedToInt(var3 * 20),
                        RaceHudLayout.k_i_h - k_i_am + GameEngine.fixedToInt(var2 * var4),
                        RaceHudLayout.k_i_i + GameEngine.fixedToInt(var3 * var4)
                    );
                }
            }

            km_e_579(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        }
    }

    private static void randomizeSpeedLines() {
        for (int var0 = 0; var0 < 10; var0++) {
            k_aai_f[var0][0] = GameEngine.randomRange(0, GameEngine.ANGLE_FULL_CIRCLE);
            k_aai_f[var0][1] = GameEngine.randomRange(0, 50);
        }
    }

    private static void drawRoadsideObjects(boolean var0) {
        km_by_510();
        hasItemBoxInView = false;
        k_i_am = (slotCameraX[3] - slotCameraX[0]) / 10;

        for (int var1 = 12; var1 >= 0; var1--) {
            for (byte var2 = 0; var2 <= (var0 ? 16 : 0); var2 = (byte)(var2 + 16)) {
                int var3 = var1 + var2;
                int var4 = slotSegmentIndex[var3];
                km_e_579(0, 0, DeviceConfig.screenWidth, k_ai_aB[var3]);
                int var5;
                if ((var2 == 0 || slotSegmentIndex[var3] != slotSegmentIndex[var3 - var2]) && Math.abs(var5 = slotHeading[var3]) < k_i_al) {
                    for (int var6 = 0; var6 < objectSlotsPerSegment; var6++) {
                        short var7;
                        if ((var7 = segmentObjects[var4 * objectSlotsPerSegment + var6]) != 0
                            && var3 <= var2 + 15
                            && (var7 & '\uf000') == 4096
                            && (var7 & 768) != 0) {
                            drawSceneryObjectIfVisible(var7, var3, 0);
                        }
                    }
                }
            }
        }

        km_c_542(true);

        for (int var8 = 12; var8 >= 0; var8--) {
            for (byte var9 = 0; var9 <= (var0 ? 16 : 0); var9 = (byte)(var9 + 16)) {
                int var10 = var8 + var9;
                int var11;
                if ((var9 == 0 || slotSegmentIndex[var10] != slotSegmentIndex[var10 - var9]) && Math.abs(var11 = slotHeading[var10]) < k_i_al) {
                    km_e_579(0, 0, DeviceConfig.screenWidth, k_ai_aB[var10]);
                    int var12 = slotSegmentIndex[var10];
                    int var13 = slotCameraDepth[var10];
                    if (var12 == 0 && var13 > 200) {
                        int var14 = 16777215;
                        drawStartLineRow(3, var10, var14);
                        drawStartLineRow(2, var10, var14);
                        drawStartLineRow(1, var10, var14);
                        drawStartLineRow(0, var10, var14);
                    }

                    for (int var15 = 0; var15 < objectSlotsPerSegment; var15++) {
                        short var16;
                        if ((var16 = segmentObjects[var12 * objectSlotsPerSegment + var15]) != 0 && var10 <= var9 + 15) {
                            if ((var16 & '\uf000') == 20480) {
                                drawSceneryObjectIfVisible(7, var10, -2560 + ((var16 & 15) << 9));
                            } else if ((var16 & '\uf000') == 28672) {
                                drawSceneryObjectIfVisible(8, var10, -1536 + ((var16 & 15) << 9));
                            } else if ((var16 & '\uf000') != 16384 && (var16 & '\uf000') != 40960) {
                                if ((var16 & '\uf000') == 4096) {
                                    boolean var17 = (var16 & 255) == movingHazardObjectType;
                                    boolean var18 = (var16 & 2048) != 0;
                                    if ((var16 & 255) > 3 && !var17) {
                                        if ((var16 & 768) == 0) {
                                            drawSceneryObjectIfVisible(var16, var10, 0);
                                        }
                                    } else if (selectedEventCategory == 0 && var17 && var17 && segmentHazardHit[var12] != 1) {
                                        if (var18) {
                                            if (movingHazardLateralB > roadHalfWidth - laneWidth || movingHazardLateralB < -roadHalfWidth + laneWidth) {
                                                movingHazardSpeedB = -movingHazardSpeedB;
                                                movingHazardLateralB = movingHazardSpeedB > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints = RaceEffects.projectToScreen(var10, movingHazardLateralB, 0, 0);
                                            int var20 = movingHazardSpeedB > 0 ? 1 : 0;
                                            if (ints != null && movingHazardAnimator != null) {
                                                movingHazardAnimator.draw(ints[0], ints[1], Math.min(ints[2], 4096), var20);
                                            }

                                            if (gameState == 42) {
                                                movingHazardLateralB = movingHazardLateralB + movingHazardSpeedB;
                                            }
                                        } else {
                                            if (movingHazardLateralA > roadHalfWidth - laneWidth || movingHazardLateralA < -roadHalfWidth + laneWidth) {
                                                movingHazardSpeedA = -movingHazardSpeedA;
                                                movingHazardLateralA = movingHazardSpeedA > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints2 = RaceEffects.projectToScreen(var10, movingHazardLateralA, 0, 0);
                                            int var22 = movingHazardSpeedA > 0 ? 1 : 0;
                                            if (ints2 != null && movingHazardAnimator != null) {
                                                movingHazardAnimator.draw(ints2[0], ints2[1], Math.min(ints2[2], 4096), var22);
                                            }

                                            if (gameState == 42) {
                                                movingHazardLateralA = movingHazardLateralA + movingHazardSpeedA;
                                            }
                                        }
                                    }
                                } else if ((var16 & '\uf000') == 8192) {
                                    drawEventObject(var16, var10);
                                }
                            } else if (selectedEventCategory != 6) {
                                int var23 = laneWidth >> 1;
                                int var24 = var16 & 15;
                                drawBoostPad(var23 + var24 * laneWidth - roadHalfWidth, var10, (var16 & '\uf000') == 40960);
                            }
                        }
                    }

                    if (dynamicRoadObjects != null) {
                        for (byte var25 = 0; var25 < dynamicRoadObjects.length; var25 = (byte)(var25 + 4)) {
                            int var26 = dynamicRoadObjects[var25] & 65535;
                            int var27 = dynamicRoadObjects[var25] >> 24 & 0xFF;
                            int var28 = dynamicRoadObjects[var25] >> 16 & 0xFF;
                            int[] ints3;
                            if (var26 == var12
                                && (
                                        ints3 = RaceEffects.projectToScreen(
                                            var10, dynamicRoadObjects[var25 + 1], dynamicRoadObjects[var25 + 2], dynamicRoadObjects[var25 + 3]
                                        )
                                    )
                                    != null) {
                                switch (var27) {
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                        RaceEffects.queueEffectDraw(var28, ints3[0], ints3[1], Math.min(ints3[2] << 1, 4096), 1);
                                        break;
                                    default:
                                        new StringBuffer().append("some added item to be draw. type:").append(var27);
                                }
                            }
                        }
                    }
                }
            }

            for (byte var30 = 0; var30 <= (var0 ? 16 : 0); var30 = (byte)(var30 + 16)) {
                int var31 = var8 + var30;
                km_e_579(0, 0, DeviceConfig.screenWidth, k_ai_aB[var31]);
                int var32;
                if ((var30 == 0 || slotSegmentIndex[var31] != slotSegmentIndex[var31 - var30])
                    && Math.abs(var32 = slotHeading[var31]) < k_i_al
                    && var31 <= var30 + 15) {
                    RaceEntity[] var33 = k_aaos_a[var31];
                    short var34 = k_as_l[var31];

                    for (int var35 = 0; var35 < var34; var35++) {
                        var33[var35].draw();
                    }
                }
            }
        }

        km_e_579(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
    }

    private static void drawItemBoxObject(int var0, int var1) {
        int var2 = (var1 & 983040) >> 16;
        int var3 = -1536 + (var2 << 9);
        int[] ints;
        if ((ints = RaceEffects.projectToScreen(var0, var3, 0, 0)) != null
            && RaceEffects.sharedAnimatorA != null
            && (itemBoxCollectedMask[slotSegmentIndex[var0]] & 1 << var2) == 0) {
            if (itemBoxLaneTargets[var2] != -99999) {
                itemBoxLaneTargets[var2] = var3;
            }

            hasItemBoxInView = true;
            RaceEffects.sharedAnimatorA.draw(ints[0], ints[1], Math.min(ints[2], 4096), 0);
        }
    }

    private static void drawStartLineRow(int var0, int var1, int var2) {
        int var3 = laneDivisions >> 1;
        int var4 = segmentRoadFlags[var1] & 1;
        int var5 = segmentRoadFlags[var1] >> 1 & 1;
        int var6 = (roadHalfWidth << 1) / laneDivisions;
        int var7 = slotCameraX[var1] + (var3 - var4) * -var6;
        int var8 = slotCameraX[var1] + (var3 - var5) * var6;
        int var9;
        if ((var9 = GameEngine.fixedToInt(slotDirZ[var1] * 128 * var0) + slotCameraDepth[var1]) == 0) {
            var9 = 1;
        }

        int maybeCameraPresetParam2 = maybeCameraPresetParam;
        int var11 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var9;
        int var12 = screenCenterX + GameEngine.fixedToInt(var7 * var11);
        int var13 = screenCenterX + GameEngine.fixedToInt(var8 * var11);
        var9 = maybeCameraPreset - GameEngine.fixedToInt(maybeSlotCameraY[var1] * var11);
        int var14;
        if ((var14 = GameEngine.fixedToInt(slotDirZ[var1] * 128 * (var0 + 1)) + slotCameraDepth[var1]) == 0) {
            var14 = 1;
        }

        int maybeCameraPresetParam3 = maybeCameraPresetParam;
        int var16 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var14;
        int var17 = screenCenterX + GameEngine.fixedToInt(var7 * var16);
        int var18 = screenCenterX + GameEngine.fixedToInt(var8 * var16);
        var14 = maybeCameraPreset - GameEngine.fixedToInt(maybeSlotCameraY[var1] * var16);
        int var19 = var2;
        GameEngine.graphics.setColor(var19);
        fillTriangleClipped(var12, var9, var17, var14, var18, var14);
        fillTriangleClipped(var12, var9, var18, var14, var13, var9);
        int var20 = 16711680;
        GameEngine.graphics.setColor(var20);

        for (; var7 <= slotCameraX[var1]; var7 += var6 >> 1) {
            var8 -= var6 >> 1;
            int var21 = (var0 & 1) == 0 ? 0 : var6 >> 1;
            if ((slotCameraX[var1] - var7) % var6 == var21) {
                var12 = screenCenterX + GameEngine.fixedToInt(var7 * var11);
                var13 = screenCenterX + GameEngine.fixedToInt((var7 + (var6 >> 1)) * var11);
                var17 = screenCenterX + GameEngine.fixedToInt(var7 * var16);
                var18 = screenCenterX + GameEngine.fixedToInt((var7 + (var6 >> 1)) * var16);
                fillTriangleClipped(var12, var9, var17, var14, var18, var14);
                fillTriangleClipped(var12, var9, var18, var14, var13, var9);
                var12 = screenCenterX + GameEngine.fixedToInt(var8 * var11);
                var13 = screenCenterX + GameEngine.fixedToInt((var8 - (var6 >> 1)) * var11);
                var17 = screenCenterX + GameEngine.fixedToInt(var8 * var16);
                var18 = screenCenterX + GameEngine.fixedToInt((var8 - (var6 >> 1)) * var16);
                fillTriangleClipped(var12, var9, var17, var14, var18, var14);
                fillTriangleClipped(var12, var9, var18, var14, var13, var9);
            }
        }
    }

    private static void loadDriverStats() {
        if (k_aai_g == null) {
            int var0;
            k_aai_g = new int[var0 = getDriverCount()][24];
            k_aaai_a = new int[var0][2][];

            try {
                GameEngine.openPack("/3");

                for (int var1 = 0; var1 < var0; var1++) {
                    GameEngine.openPackEntry(var1);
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
                    k_aai_g[var1][8] = convertToFixedPoint(GameEngine.readShortLE(), 8);
                    k_aai_g[var1][9] = (GameEngine.readByte() & 0xFF) * GameEngine.ANGLE_FULL_CIRCLE / 360;
                    k_aai_g[var1][10] = GameEngine.readShortLE();
                    k_aai_g[var1][11] = GameEngine.readByte() & 0xFF;

                    for (int var5 = 0; var5 < 11; var5++) {
                        k_aai_g[var1][12 + var5] = GameEngine.readByte() & 0xFF;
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
            racer.hitboxWidths[var5] = k_aai_g[var0][12 + var5];
        }

        racer.placeAt(0, 0, 0, 0, 0);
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

    private static int km_H_31(int var0) {
        switch (var0) {
            case 44:
                return 0;
            case 45:
            case 47:
            case 49:
            case 51:
            case 53:
            case 55:
            case 57:
            case 59:
            case 61:
            default:
                return 0;
            case 46:
                return 1;
            case 48:
                return 2;
            case 50:
                return 3;
            case 52:
                return 4;
            case 54:
                return 5;
            case 56:
                return 7;
            case 58:
                return 6;
            case 60:
                return 8;
            case 62:
                return 9;
        }
    }

    static RaceEntity km_a_95(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (racers[var1].racerId == var0) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void saveOrFreeRacers(boolean var0) {
        if (!var0) {
            for (int var1 = 0; var1 < racers.length; var1++) {
                racerGridOrder[var1] = racers[var1].racerId;
            }
        } else {
            if (racers != null) {
                for (int var2 = 0; var2 < racers.length; var2++) {
                    racers[var2] = null;
                }

                racers = null;
            }

            racerGridOrder = null;
            playerRacer = null;
        }
    }

    private static void allocateRacers() {
        int var0 = 0;
        var0 = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][16];
        if (selectedEventCategory == 6) {
            var0 = 2;
        }

        racers = new RaceEntity[var0];

        for (int var1 = 0; var1 < var0 - 1; var1++) {
            racers[var1] = new RaceEntity();
        }
    }

    private static void km_ab_356() {
        playerRacer = new RaceEntity(0);
        playerRacer.statsIndex = getDriverField(k_i_A, 0);
        applyDriverStats(playerRacer.statsIndex, playerRacer);
        playerSpriteId = getDriverSpriteId(k_i_A);
        playerSecondarySpriteId = getDriverSecondarySpriteId(k_i_A);
        playerRacer.spriteId = playerSpriteId;
        playerRacer.maybeSecondarySpriteId = playerSecondarySpriteId;
        playerRacer.driverName = GameEngine.getString(getDriverNameTextId(k_i_A));
        playerRacer.characterType = km_H_31(playerSpriteId);
    }

    private static void km_ac_358() {
        if (k_ai_P != null) {
            k_ai_P = null;
        }

        k_ai_P = new int[10];

        for (int var0 = 0; var0 < k_ai_P.length; var0++) {
            k_ai_P[var0] = -1;
        }

        k_ai_P[0] = k_i_A;
        k_i_an = 1;

        for (int var1 = 0; var1 < racers.length - 1; var1++) {
            racers[var1].racerId = var1;

            int var2;
            do {
                var2 = pickRandomOpponent(getDriverGroupOf(k_i_A));
                racers[var1].statsIndex = var2;
            } while (racers[var1].statsIndex == -1);

            racers[var1].spriteId = getDriverSpriteId(var2);
            racers[var1].maybeSecondarySpriteId = getDriverSecondarySpriteId(var2);
            racers[var1].driverName = GameEngine.getString(getDriverNameTextId(var2));
            racers[var1].characterType = km_H_31(racers[var1].spriteId);
            racers[var1].initAsAiRacer(var1);
            if (selectedEventCategory == 6) {
                racers[var1].isActive = false;
            }
        }
    }

    private static void km_ad_360() throws Exception {
        playerRacer.paletteIndex = 0;
        menuSprites[playerSpriteId].setCurrentPalette(0);
        menuSprites[playerSpriteId].copyPaletteWithAlpha(0, 1, 127);
        playerRacer.allStarAnimFrameCount = menuSprites[playerSpriteId].getAnimationFrameCount(3);
        playerRacer.allStarLoopFrames = 1;

        for (int var0 = 0; var0 < 10; var0++) {
            AlphaSpriteFrameCache.km_a_109(playerSpriteId, var0, 4);
        }

        AlphaSpriteFrameCache.km_b_422(playerSpriteId, 4, 4);

        for (int var1 = 43; var1 <= 48; var1++) {
            AlphaSpriteFrameCache.km_a_109(playerSpriteId, var1, 4);
        }

        AlphaSpriteFrameCache.km_a_109(playerSpriteId, 23, 4);
        AlphaSpriteFrameCache.km_b_422(playerSpriteId, 2, 4);
        AlphaSpriteFrameCache.km_b_422(playerSpriteId, 5, 4);
        RaceEntity.k_ok_a = menuSprites[playerSpriteId];
        RaceEntity.k_ok_b = menuSprites[63];
        RaceEntity.k_i_aa = menuSprites[playerSpriteId].getAnimationFrameCount(2);
        RaceEntity.k_ok_c = menuSprites[68];
        RaceEntity.k_oo_g = new AlphaSpriteAnimator(playerSpriteId, 2, RacerTuning.WALL_CRASH_TIME, 1, false);
        RaceEntity.k_oo_h = new AlphaSpriteAnimator(64, 0, RacerTuning.WALL_CRASH_TIME, 1, false);
    }

    private static void setupAiKartSprites() throws Exception {
        for (int var0 = 0; var0 < racers.length; var0++) {
            int var1 = racers[var0].spriteId;
            if (racers[var0].spriteId != playerSpriteId) {
                racers[var0].paletteIndex = 0;
                boolean var2 = false;
                racers[var0].allStarAnimFrameCount = menuSprites[var1].getAnimationFrameCount(3);
                racers[var0].allStarLoopFrames = 1;
                menuSprites[racers[var0].spriteId].copyPaletteWithAlpha(0, 1, 127);
                AlphaSpriteFrameCache.km_a_140(var1, 5, 4, true);
                AlphaSpriteFrameCache.km_a_140(var1, 2, 4, true);
            }
        }

        for (int i = 0; i < getDriverCount(); i++) {
            int var4;
            if ((var4 = getDriverSpriteId(i)) != playerSpriteId) {
                unloadMenuSprite(var4);
            }
        }
    }

    private static void setupProjectileSprites() throws Exception {
        for (int var0 = 0; var0 < k_ai_O.length; var0++) {
            int var1 = menuSprites[k_ai_O[var0]].getFrameCount();

            for (int var2 = 0; var2 < var1; var2++) {
                AlphaSpriteFrameCache.km_a_109(k_ai_O[var0], var2, 4);
            }
        }

        for (int var3 = 0; var3 < k_ai_O.length; var3++) {
            unloadMenuSprite(k_ai_O[var3]);
        }
    }

    private static void km_ag_366() {
        AlphaSpriteFrameCache.km_b_419(64, 0);
        AlphaSpriteFrameCache.km_b_419(64, 1);
        AlphaSpriteFrameCache.km_b_419(64, 2);
        AlphaSpriteFrameCache.km_b_419(64, 3);
        AlphaSpriteFrameCache.km_b_419(64, 4);
        AlphaSpriteFrameCache.km_b_419(64, 5);
        AlphaSpriteFrameCache.km_c_522(64, 0);
        RaceEffects.km_f_586();
        if (hazardAnimationId >= 0) {
            AlphaSpriteFrameCache.km_c_522(27, hazardAnimationId);
        }

        AlphaSpriteFrameCache.km_c_522(69, 0);
        AlphaSpriteFrameCache.km_c_522(33, 0);
        if (raceSpriteFlags != null) {
            for (int var0 = 0; var0 < 131; var0++) {
                if (raceSpriteFlags[var0 << 2]) {
                    raceSpriteFlags[var0 << 2] = false;
                    if (raceSpriteFlags[(var0 << 2) + 1]) {
                        raceSpriteFlags[(var0 << 2) + 1] = false;
                        AlphaSpriteFrameCache.releaseCachedAnimationInBank(var0, 0, true);
                    } else {
                        raceSpriteFlags[(var0 << 2) + 1] = false;
                        AlphaSpriteFrameCache.releaseCachedFrameInBank(var0, 0, true);
                    }
                }
            }
        }

        if (playerRacer != null) {
            for (int var1 = 0; var1 < 10; var1++) {
                AlphaSpriteFrameCache.km_b_419(playerSpriteId, var1);
            }

            for (int var2 = 43; var2 <= 48; var2++) {
                AlphaSpriteFrameCache.km_b_419(playerSpriteId, var2);
            }

            AlphaSpriteFrameCache.km_b_419(playerSpriteId, 23);
            AlphaSpriteFrameCache.km_c_522(playerSpriteId, 2);
            AlphaSpriteFrameCache.km_c_522(playerSpriteId, 5);
        }

        if (racers != null) {
            for (int var3 = 0; var3 < racers.length - 1; var3++) {
                if (racers[var3] != null) {
                    int var4 = racers[var3].spriteId;
                    AlphaSpriteFrameCache.km_b_419(racers[var3].spriteId, 5);
                    AlphaSpriteFrameCache.km_b_419(var4, 2);
                    AlphaSpriteFrameCache.km_b_419(var4, 13);
                    AlphaSpriteFrameCache.km_b_419(var4, 16);
                }
            }
        }

        SpriteFrameCache.km_b_419(27, 0);
        SpriteFrameCache.km_b_419(32, 0);
        SpriteFrameCache.km_b_419(32, 3);
        SpriteFrameCache.km_b_419(32, 1);
        SpriteFrameCache.km_b_419(32, 2);
        SpriteFrameCache.km_b_419(29, 0);
        SpriteFrameCache.km_b_419(33, 7);
        SpriteFrameCache.km_b_419(33, 3);
        AlphaSpriteFrameCache.km_c_522(33, 6);
        SpriteFrameCache.km_a_105(33, 19);
        AlphaSpriteFrameCache.km_c_522(33, 0);
        AlphaSpriteFrameCache.km_c_522(33, 1);
        AlphaSpriteFrameCache.km_c_522(33, 8);
        AlphaSpriteFrameCache.km_c_522(33, 2);
        AlphaSpriteFrameCache.km_c_522(69, 0);
        SpriteFrameCache.km_b_419(34, 0);
        AlphaSpriteFrameCache.km_c_522(34, 2);
        AlphaSpriteFrameCache.km_c_522(30, 0);
        AlphaSpriteFrameCache.km_c_522(37, 0);
        SpriteFrameCache.km_b_419(67, 0);
        SpriteFrameCache.km_b_419(67, 1);
        SpriteFrameCache.km_b_419(67, 2);
        AlphaSpriteFrameCache.km_c_522(36, 0);
        AlphaSpriteFrameCache.km_c_522(38, 0);
        AlphaSpriteFrameCache.km_c_522(35, 0);
        AlphaSpriteFrameCache.km_b_419(31, 0);
        AlphaSpriteFrameCache.km_b_419(31, 1);
        AlphaSpriteFrameCache.km_b_419(31, 2);
        SpriteFrameCache.km_a_105(28, 21);
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        AlphaSpriteFrameCache.km_a_87();
        SpriteFrameCache.km_a_87();
        AlphaSpriteFrameCache.initCache(false);
        AlphaSpriteFrameCache.resetDrawState();
        SpriteFrameCache.initCache(true);
        SpriteFrameCache.resetDrawState();
    }

    private static void km_ah_368() {
        requireMenuSprite(playerSpriteId);
        requireMenuSprite(66);
        requireMenuSprite(63);
        requireMenuSprite(68);
        requireMenuSprite(69);
        requireMenuSprite(33);
        requireMenuSprite(34);
        requireMenuSprite(37);
        requireMenuSprite(35);
        requireMenuSprite(38);
        requireMenuSprite(36);
        requireMenuSprite(73);
        requireMenuSprite(13);
        requireMenuSprite(14);
        requireMenuSprite(11);
        if (selectedEventCategory == 6) {
            requireMenuSprite(12);
        }

        requireMenuSprite(32);
        requireMenuSprite(28);
        if (menuSprites[27] == null) {
            requireMenuSprite(27);
        }

        requireMenuSprite(29);
        requireMenuSprite(30);
        requireMenuSprite(67);
        requireMenuSprite(31);

        for (int var0 = 0; var0 < k_ai_O.length; var0++) {
            requireMenuSprite(k_ai_O[var0]);
        }

        if (getRaceEventType(currentRaceIndex) == 4) {
            requireMenuSprite(42);
        }

        for (int i = 0; i < getDriverCount(); i++) {
            requireMenuSpriteWith(getDriverSpriteId(i), 1, false, false);
        }

        requireMenuSprite(70);
        requireMenuSprite(75);
    }

    private static void releaseResultPicture(SoundManager var0) {
        if (var0 != null) {
            if (var0.sprite != null) {
                var0.sprite.releaseTables();
            }

            var0.sprite = null;
        }
    }

    private static void km_ai_370() {
        hudSprite61 = null;
        RaceEntity.k_ok_b = null;
        RaceEntity.k_ok_a = null;
        RaceEntity.slipstreamEffect = null;
        RaceEntity.k_ok_c = null;
        RaceEntity.k_oo_g = null;
        RaceEntity.k_oo_h = null;
        unloadMenuSprite(playerSpriteId);
        unloadMenuSprite(66);
        unloadMenuSprite(63);
        unloadMenuSprite(68);
        unloadMenuSprite(67);
        unloadMenuSprite(69);
        unloadMenuSprite(33);
        unloadMenuSprite(34);
        unloadMenuSprite(37);
        unloadMenuSprite(35);
        unloadMenuSprite(36);
        unloadMenuSprite(38);
        unloadMenuSprite(13);
        unloadMenuSprite(73);
        AlphaSpriteFrameCache.km_b_419(73, 25);
        unloadMenuSprite(11);
        unloadMenuSprite(12);
        unloadMenuSprite(14);
        unloadMenuSprite(28);
        unloadMenuSprite(32);
        unloadMenuSprite(27);
        unloadMenuSprite(29);
        unloadMenuSprite(30);
        unloadMenuSprite(31);

        for (int var0 = 0; var0 < k_ai_O.length; var0++) {
            unloadMenuSprite(k_ai_O[var0]);
        }

        unloadMenuSprite(70);
        releaseResultPicture(k_ow_a);
        releaseResultPicture(RaceEntity.k_ow_a);
        unloadMenuSprite(75);
    }

    private static void km_ak_375(int var0) {
        switch (var0) {
            case 19:
                AlphaSpriteFrameCache.km_a_105(73, 25);
                prepareMenuSprite(73);
                return;
            case 20:
                prepareMenuSprite(13);
                prepareMenuSprite(14);
                menuSprites[11].buildModuleImages(0, 0, -1, -1);
                menuSprites[11].releasePixelData();
                if (selectedEventCategory == 6) {
                    prepareMenuSprite(12);
                    return;
                }
                break;
            case 21:
                prepareMenuSprite(63);
                return;
            case 22:
                menuSprites[34].setPaletteAlpha(0, 187);
                return;
            case 23:
                menuSprites[70].copyAlphaFromPalette(0, 1);
                prepareMenuSprite(70);
                return;
            case 24:
                int var1 = 0;
                var1 = -872415232 | maybeOverlayColor & 16777215;
                menuSprites[66].setPaletteAlpha(0, var1);
                prepareMenuSprite(66);
                prepareMenuSprite(75);
                return;
            case 25:
                AnimatedSprite sprite;
                (sprite = menuSprites[28]).prepareFrame(0, 18, -1);

                for (int var3 = 0; var3 <= 8; var3++) {
                    AnimatedSprite sprite2 = menuSprites[28];
                    int var5 = var3;
                    sprite2.prepareFrame(0, var5, -1);
                }
            case 26:
        }
    }

    private static void km_aj_372() {
        slotSegmentIndex = null;
        slotCameraX = null;
        slotCameraDepth = null;
        maybeSlotCameraY = null;
        slotHeading = null;
        slotDirX = null;
        slotDirZ = null;
        slotDirY = null;
        k_ai_aA = null;
        k_ai_aB = null;
        k_ai_aC = null;
        k_ai_aD = null;
        k_as_l = null;
        k_aaos_a = (RaceEntity[][])null;
        k_ai_aH = null;
        k_ai_aI = null;
        k_ai_aJ = null;
        k_ai_aE = null;
        k_ai_aF = null;
        k_ai_aG = null;
        k_ai_aR = null;
        k_as_p = null;
    }

    private static void km_ak_374() {
        slotSegmentIndex = new int[32];
        slotCameraX = new int[32];
        slotCameraDepth = new int[32];
        maybeSlotCameraY = new int[32];
        slotHeading = new int[32];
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
        k_ai_aR = new int[4];
    }

    private static void initAtanTable() {
        GameEngine.atan2(100, 0);
    }

    private static void km_g_609(boolean var0) throws Exception {
        switch (k_i_j) {
            case 0:
                if (var0) {
                    km_h_621(false);
                } else {
                    km_aq_386();
                }

                loadMiniMap();
                scanlineBuffer = AnimatedSprite.sharedDecodeBuffer;
                km_P_56();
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
                if (!var0) {
                    km_ak_374();
                    return;
                }
                break;
            case 6:
                loadTrackData(getRaceTrackIndex(currentRaceIndex));
                engineClassPercent = 70 + 15 * menuSelections[18];
                if (selectedEventCategory == 6) {
                    engineClassPercent = 70;
                    return;
                }
                break;
            case 7:
                GameEngine.openPack("/9");
                if (getRaceTrackIndex(currentRaceIndex) == 7) {
                    km_d_560(24, true);
                    km_d_560(23, true);
                }

                if (menuSprites[3] == null) {
                    menuSprites[3] = loadSprite(3, 1, 255, false, false);
                }

                if (k_i_dW >= 0) {
                    km_d_560(k_i_dW, false);
                }

                if (k_i_ed >= 0) {
                    km_d_560(k_i_ed, false);
                }

                GameEngine.closePackStream();
                k_i_el = k_ai_al[5];
                k_i_dG = k_ai_al[7];
                k_i_dH = k_ai_al[9];
                if (k_i_dW >= 0) {
                    menuSprites[k_i_dW].setCurrentPalette(0);
                    menuSprites[k_i_dW].buildModuleImages(0, 0, -1, -1);
                    menuSprites[k_i_dW].releasePixelData();
                    k_i_eb = menuSprites[k_i_dW].getFrameWidth(0);
                    menuSprites[k_i_dW].getFrameHeight(0);
                } else {
                    k_i_eb = DeviceConfig.screenWidth << 1;
                }

                int var1 = k_i_eb;
                k_i_ec = (k_i_eb << DeviceConfig.fixedPointShift) / 360;
                k_i_ej = DeviceConfig.screenWidth << 1;
                int var2 = k_i_ej;
                k_i_ek = k_i_ej << DeviceConfig.fixedPointShift;
                if (k_i_ed >= 0) {
                    menuSprites[k_i_ed].buildModuleImages(k_i_ee, 0, -1, -1);
                    menuSprites[k_i_ed].releasePixelData();
                }

                k_aaimage_a = new Image[k_as_j.length][147];
                k_aimage_c = new Image[k_as_j.length];
                GameEngine.openPack("/10");
                k_i_k = 0;
                return;
            case 8:
                loadBoostPadImages();
                return;
            case 9:
                k_aimage_c[k_i_k] = loadImageFromPack(k_as_j[k_i_k]);
                k_i_k++;
                if (k_i_k < k_as_j.length) {
                    k_i_j--;
                    return;
                }

                k_i_k = 0;
                return;
            case 10:
                km_am_379(k_i_k++);
                if (k_i_k < k_as_j.length) {
                    k_i_j--;
                    return;
                }

                k_i_k = 0;
                return;
            case 11:
                k_as_k = new short[147];

                for (int var3 = 0; var3 < 147; var3++) {
                    if (k_aaimage_a[0][var3] != null) {
                        k_as_k[var3] = (short)(k_aaimage_a[0][var3].getWidth() / (laneDivisions >> 1));
                    }
                }

                k_ai_am = null;
                convertBoostPadImages();
                createHazeGradientImage(currentRaceIndex, 40, 20);
                GameEngine.closePackStream();
                return;
            case 12:
                GameEngine.unloadAllStrings();
                GameEngine.loadStringTable(k_str_k, 2);
                GameEngine.closePackStream();
                if (!k_z_s || k_i_P == 0) {
                    GameEngine.openPack("/3");
                    allocateRacers();
                    km_ab_356();
                    racers[racers.length - 1] = playerRacer;
                    GameEngine.closePackStream();
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                itemProjectiles = new RaceEntity[10];

                for (int var4 = 0; var4 < 10; var4++) {
                    itemProjectiles[var4] = new RaceEntity(2);
                    itemProjectiles[var4].gearTopSpeeds = new int[1];
                    itemProjectiles[var4].gearTopSpeeds[0] = 341333;
                }
                break;
            case 13:
                if (!k_z_s || k_i_P == 0) {
                    km_ac_358();
                }

                GameEngine.closePackStream();
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 14:
                GameEngine.unloadAllStrings();
                GameEngine.loadStringTable(k_str_k, 3);
                GameEngine.closePackStream();
                return;
            case 15:
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 16:
                km_ah_368();
                GameEngine.openPack("/9");
                return;
            case 17:
                while (k_i_k < 76 && !menuSpriteRequired[k_i_k]) {
                    k_i_k++;
                    k_i_n++;
                }

                if (k_i_k < 76) {
                    boolean var5 = false;
                    km_d_560(k_i_k, false);
                    if (k_i_k == 32) {
                        menuSprites[32].km_b_422(0, 21, 21);
                    }

                    menuSpriteRequired[k_i_k] = false;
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
                km_ak_375(k_i_j);
                return;
            case 27:
                hudSprite61 = menuSprites[73];
                RaceEffects.km_a_87();
                RaceEntity.slipstreamEffect = new AlphaSpriteAnimator(false);
                km_aN_340(getRaceTrackIndex(currentRaceIndex));
                SpriteFrameCache.km_b_422(27, 0, 1);
                unloadMenuSprite(27);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                menuSprites[32].paletteCount = 1;
                SpriteFrameCache.km_b_422(32, 0, 6);
                SpriteFrameCache.km_b_422(32, 3, 1);
                SpriteFrameCache.km_b_422(32, 1, 6);
                SpriteFrameCache.km_b_422(32, 2, 1);
                SpriteFrameCache.km_b_422(29, 0, 6);
                unloadMenuSprite(29);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                SpriteFrameCache.km_b_422(33, 7, 6);
                SpriteFrameCache.km_b_422(33, 3, 6);
                AlphaSpriteFrameCache.km_b_422(33, 6, 6);
                SpriteFrameCache.km_a_109(33, 19, 6);
                AlphaSpriteFrameCache.km_b_422(33, 0, 6);
                AlphaSpriteFrameCache.km_b_422(33, 1, 6);
                AlphaSpriteFrameCache.km_b_422(33, 8, 6);
                AlphaSpriteFrameCache.km_b_422(33, 2, 6);
                unloadMenuSprite(33);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                AlphaSpriteFrameCache.km_b_422(69, 0, 4);
                unloadMenuSprite(69);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                SpriteFrameCache.km_b_422(34, 0, 6);
                AlphaSpriteFrameCache.km_b_422(34, 2, 6);
                AlphaSpriteFrameCache.km_b_422(30, 0, 6);
                unloadMenuSprite(30);
                AlphaSpriteFrameCache.km_b_422(37, 0, 6);
                unloadMenuSprite(37);
                SpriteFrameCache.km_b_422(67, 0, 1);
                SpriteFrameCache.km_b_422(67, 1, 1);
                SpriteFrameCache.km_b_422(67, 2, 1);
                unloadMenuSprite(67);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                AlphaSpriteFrameCache.km_b_422(36, 0, 6);
                unloadMenuSprite(36);
                AlphaSpriteFrameCache.km_b_422(38, 0, 6);
                unloadMenuSprite(38);
                AlphaSpriteFrameCache.km_b_422(35, 0, 6);
                unloadMenuSprite(35);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                AlphaSpriteFrameCache.km_a_105(31, 0);
                AlphaSpriteFrameCache.km_a_105(31, 1);
                AlphaSpriteFrameCache.km_a_105(31, 2);
                unloadMenuSprite(31);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                for (int var6 = 0; var6 < racers.length; var6++) {
                    racers[var6].k_oo_b = new AlphaSpriteAnimator(false);
                    racers[var6].k_ob_a = new SpriteAnimator(false);
                    racers[var6].maybeAuxEffect = new AlphaSpriteAnimator(false);
                    racers[var6].k_oo_d = new AlphaSpriteAnimator(false);
                    racers[var6].k_oo_c = new AlphaSpriteAnimator(false);
                    racers[var6].k_ob_b = new SpriteAnimator(false);
                    racers[var6].k_oo_f = new AlphaSpriteAnimator(false);
                }

                SpriteFrameCache.km_a_109(28, 21, 4);
                return;
            case 28:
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
                GameEngine.openPack("/12");
                return;
            case 32:
                km_bD_465();
                return;
            case 33:
                prepareRaceSprites();
                return;
            case 34:
                for (int var7 = 0; var7 < 131; var7++) {
                    unloadRaceSprite(var7);
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 35:
                km_ao_382();
                return;
            case 36:
                return;
            case 37:
                return;
            case 38:
                initAtanTable();
                weatherTimer = 0;
                return;
            case 39:
                isRaceLoaded = false;
        }
    }

    private static void km_h_621(boolean var0) throws Exception {
        if (var0) {
            km_aj_372();
        }

        km_ai_370();
        km_ag_366();
        saveOrFreeRacers(var0);
        if (k_i_dW >= 0) {
            unloadMenuSprite(k_i_dW);
        }

        if (k_i_ed >= 0) {
            unloadMenuSprite(k_i_ed);
        }

        unloadMenuSprite(24);
        unloadMenuSprite(23);
        km_as_390();
        k_ai_am = null;
        k_aimage_c = null;
        k_aai_i = (int[][])null;
        k_aimage_a = null;
        k_image_a = null;
        if (k_aaimage_a != null) {
            for (int var1 = 0; var1 < k_aaimage_a.length; var1++) {
                k_aaimage_a[var1] = null;
            }

            k_aaimage_a = (Image[][])null;
        }

        k_as_p = null;
        k_i_fS = 0;
        if (itemProjectiles != null) {
            for (int var2 = 0; var2 < itemProjectiles.length; var2++) {
                itemProjectiles[var2] = null;
            }

            itemProjectiles = null;
        }

        unloadIntroCameraPaths();
        km_aY_352();
        k_image_b = null;
        k_graphics_a = null;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    private static void km_am_378() {
        isRaceFinished = false;
        km_an_380();
        if (racerGridOrder == null) {
            racerGridOrder = new int[racers.length];

            for (int var0 = 0; var0 < racers.length; var0++) {
                racerGridOrder[var0] = racers[var0].racerId;
            }
        } else {
            for (int var1 = 0; var1 < racers.length; var1++) {
                if (racers[var1].racerId != racerGridOrder[var1]) {
                    for (int var2 = var1 + 1; var2 < racers.length; var2++) {
                        if (racers[var2].racerId == racerGridOrder[var1]) {
                            RaceEntity racer = racers[var1];
                            racers[var1] = racers[var2];
                            racers[var2] = racer;
                            break;
                        }
                    }
                }
            }
        }

        RaceEffects.resetEventTimer();
        RaceEntity.placeRacersOnStartGrid();
        initAiDifficulty();
        playerRacer.isActive = true;
        playerRacer.currentGear = 1;
        RaceEntity.k_i_ag = 0;
        RaceEntity.k_i_X = 0;
        km_bb_487();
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
        k_i_ef = 0;
        k_i_eh = 0;
        k_i_ei = 0;
        k_i_dZ = 0;
        randomizeSpeedLines();
        RaceEntity.clearScreenEffect();
        km_aY_352();
        raceFrameCount = 0;
        RaceEntity.k_i_ah = 0;
        if (eventCollectibles[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)] != null) {
            for (int i = 0; i < eventCollectibleCount[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)]; i++) {
                eventCollectibles[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][i * 6 + 5] = 0;
            }
        }

        isSharpCurveAhead = false;
        km_bx_509();
    }

    private static void km_an_380() {
        isStopAndGoPenaltyActive = false;
        switch (getRaceEventType(currentRaceIndex)) {
            case 0:
            case 2:
                ringLimit = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1];
                return;
            case 1:
            case 12:
                km_aB_315();
                return;
            case 3:
                km_aC_317();
                return;
            case 4:
                km_aD_319();
                return;
            case 5:
                km_aE_321();
                return;
            case 6:
                return;
            case 7:
                km_aA_313();
                return;
            case 8:
                km_az_404();
                return;
            case 9:
                km_aI_329();
                return;
            case 10:
                km_aJ_331();
                return;
            case 11:
                km_aK_333();
        }
    }

    private static Image loadImageFromPack(int var0) throws Exception {
        if (var0 < 0) {
            return null;
        }

        byte[] bytes;
        Image image = Image.createImage(bytes = GameEngine.readPackEntry(var0), 0, bytes.length);
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        return image;
    }

    static void getImageRgb(Image image, int[] ints, int var2, int var3, int var4, int var5, int var6, int var7) {
        image.getRGB(ints, 0, var6, var4, var5, var6, var7);
        int var8;
        int var9;
        if ((var8 = (var9 = var3 - var6) * var7 + var2) != 0) {
            for (int var10 = var7 - 1; var10 >= 0; var10--) {
                var8 -= var9;
                int var11 = var10 * var6;

                for (int var12 = 0; var12 < var6; var12++) {
                    ints[var11 + var8 + var12] = ints[var11 + var12];
                    ints[var11 + var12] = 0;
                }
            }
        }
    }

    private static void km_ao_382() {
        k_i_ex = 0 + getRaceTrackSlot(currentRaceIndex);
    }

    private static void km_ap_384() throws Exception {
        switch (k_i_j) {
            case 0:
                km_h_621(true);
                GameEngine.mapKey(false, 50, 8);
                GameEngine.mapKey(false, 52, 10);
                GameEngine.mapKey(false, 54, 12);
                GameEngine.mapKey(false, 56, 14);
                GameEngine.mapKey(false, 53, 11);
                km_P_56();
                return;
            case 1:
                GameEngine.loadStringTable(k_str_k, 2);
                loadGameTables();
                loadDriverStats();
                loadEventTables();

                for (int i = 0; i < getTrackCount(); i++) {
                    loadTrackOutline(getTrackSelectionSpriteId(i));
                }
                break;
            case 2:
                GameEngine.openPack("/10");
                k_aimage_b[3] = loadImageFromPack(3);
                GameEngine.closePackStream();
                return;
            case 3:
                if (k_i_p == 5) {
                    requireMenuSpriteWith(1, 1, true, true);
                }

                requireMenuSpriteWith(2, 1, false, false);
                if (menuSprites[27] == null) {
                    requireMenuSpriteWith(27, 1, false, false);
                }

                requireMenuSprite(9);
                requireMenuSprite(10);
                requireMenuSpriteWith(71, 1, true, true);
                requireMenuSpriteWith(8, 1, true, true);
                requireMenuSpriteWith(72, 1, true, true);
                requireMenuSpriteWith(13, 1, false, false);
                requireMenuSprite(32);
                requireMenuSprite(28);

                for (int i2 = 0; i2 < getDriverCount(); i2++) {
                    requireMenuSpriteWith(getDriverSpriteId(i2), 1, false, false);
                    requireMenuSpriteWith(getDriverPortraitSpriteId(i2), 1, false, false);
                }

                k_i_k = 0;
                GameEngine.openPack("/9");
                return;
            case 4:
                while (k_i_k < 76 && !menuSpriteRequired[k_i_k]) {
                    k_i_k++;
                    k_i_n++;
                }

                if (k_i_k < 76) {
                    km_d_560(k_i_k, false);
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
                while (k_i_k < 76 && !menuSpriteRequired[k_i_k]) {
                    k_i_k++;
                    k_i_n++;
                }

                if (k_i_k < 76) {
                    prepareRequiredSprite(k_i_k);
                    menuSpriteRequired[k_i_k] = false;
                    k_i_k++;
                    k_i_j--;
                    return;
                }

                k_i_k = 0;
                return;
            case 7:
                int[] ints = AnimatedSprite.applyPaletteEffect(4, (int[])menuSprites[9].getPalette(0));
                menuSprites[9].setPalette(1, ints);
                menuSprites[9].paletteCount++;
                menuSprites[10].applyPaletteEffectInto(4, (int[])menuSprites[10].getPalette(0), 1);

                for (int i3 = 0; i3 < getDriverCount(); i3++) {
                    int var4;
                    if ((var4 = getDriverPortraitSpriteId(i3)) >= 0) {
                        int[] ints2 = AnimatedSprite.applyPaletteEffect(4, (int[])menuSprites[var4].getPalette(0));
                        menuSprites[var4].setPalette(1, ints2);
                        menuSprites[var4].paletteCount++;
                    }
                }
                break;
            case 8:
                for (int i4 = 0; i4 < getDriverCount(); i4++) {
                    int var7;
                    if ((var7 = getDriverSpriteId(i4)) >= 0) {
                        unloadMenuSprite(var7);
                    }
                }
                break;
            case 9:
                return;
            case 10:
                GameEngine.openPack("/4");
                return;
            case 11:
                if (k_aok_a[1] == null) {
                    k_aok_a[1] = loadSprite(1, 15, 255, true, true);
                }

                if (k_aok_a[2] == null) {
                    k_aok_a[2] = loadSprite(2, 15, 255, true, true);
                    return;
                }
                break;
            case 12:
                short[] shorts = (short[])GameEngine.readPackEntryAsArray(4);
                k_aok_a[1].setCharMap(shorts);
                shorts = (short[])GameEngine.readPackEntryAsArray(5);
                k_aok_a[2].setCharMap(shorts);
                return;
            case 13:
                GameEngine.closePackStream();
                return;
            case 14:
                if (k_z_B) {
                    return;
                }

                GameEngine.openPack("/8");
                return;
            case 15:
                if (k_z_B) {
                    return;
                }

                byte[] bytes = null;
                if (!k_z_A && k_oab_a == null) {
                    k_oab_a = new SimpleAudioPlayer(28, false);
                }

                for (int var10 = 0; var10 < 28; var10++) {
                    if ((bytes = GameEngine.readPackEntry(var10)).length > 0) {
                        soundLoaded[var10] = true;
                        if (k_z_A) {
                            SoundManager.storeSound(bytes, GameEngine.entryTypeId, var10, false);
                        } else {
                            SimpleAudioPlayer.setSoundData(var10, bytes, SimpleAudioPlayer.formatForId(var10));
                        }
                    } else {
                        soundLoaded[var10] = false;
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
                InGamePromotion.initialize(GloftSORA.instance, GameEngine.k_on_a, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                maybeLayoutOffsetTable = new int[24];
                maybeLayoutOffsetTable[0] = 0;
                maybeLayoutOffsetTable[1] = 21;
                maybeLayoutOffsetTable[2] = 32;
                maybeLayoutOffsetTable[3] = 23;
                maybeLayoutOffsetTable[4] = 24;
                maybeLayoutOffsetTable[5] = 25;
                maybeLayoutOffsetTable[16] = 0;
                maybeLayoutOffsetTable[18] = 25;
                maybeLayoutOffsetTable[19] = 26;
                maybeLayoutOffsetTable[10] = 23;
                maybeLayoutOffsetTable[12] = 24;
                maybeLayoutOffsetTable[11] = 25;
                return;
        }
    }

    private static void km_aq_386() throws Exception {
        unloadTrackOutlines();
        unloadMenuSprite(1);
        unloadMenuSprite(2);
        unloadMenuSprite(10);
        unloadMenuSprite(71);

        for (int i = 0; i < getDriverCount(); i++) {
            int var1;
            if ((var1 = getDriverSpriteId(i)) >= 0) {
                unloadMenuSprite(var1);
            }

            int var2;
            if ((var2 = getDriverPortraitSpriteId(i)) >= 0 && i != k_i_U) {
                unloadMenuSprite(var2);
            }
        }

        if (k_image_e != null) {
            k_image_e = null;
        }

        if (menuBackgroundImage != null) {
            menuBackgroundImage = null;
        }

        k_aimage_b[3] = null;
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    private static void loadGameTables() {
        GameEngine.openPack("/6");
        GameEngine.openPackEntry(0);
        int var0;
        k_aas_a = new short[var0 = GameEngine.readByte() & 0xFF][];
        k_as_c = new short[var0 * 1];
        k_as_d = new short[var0 + 1];
        k_aaab_a = new byte[var0][][];

        for (int var1 = 0; var1 < var0; var1++) {
            for (int var2 = 0; var2 < 1; var2++) {
                k_as_c[var1 * 1 + var2] = (short)GameEngine.readShortLE();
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
                    k_aaab_a[var7][var8][var10] = (byte)(GameEngine.readByte() & 0xFF);
                }
            }
        }

        k_as_e = new short[(GameEngine.readByte() & 0xFF) * 8];

        for (int var11 = 0; var11 < k_as_e.length; var11++) {
            k_as_e[var11] = (short)readSignedByte();
        }

        int var12;
        k_aas_b = new short[var12 = GameEngine.readByte() & 0xFF][];
        k_as_f = new short[var12 * 1];

        for (int var13 = 0; var13 < var12; var13++) {
            for (int var14 = 0; var14 < 1; var14++) {
                k_as_f[var13 * 1 + var14] = (short)GameEngine.readShortLE();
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
        k_as_g = new short[var18 * 1];
        k_aas_c = new short[var18][];

        for (int var19 = 0; var19 < var18; var19++) {
            for (int var20 = 0; var20 < 1; var20++) {
                k_as_g[var19 * 1 + var20] = (short)GameEngine.readShortLE();
            }
        }

        for (int var21 = 0; var21 < var18; var21++) {
            for (int var22 = 0; var22 < var12 + 1; var22++) {
                k_aab_a[var21][var22] = (byte)(GameEngine.readByte() & 0xFF);
            }
        }

        for (int var23 = 0; var23 < var18; var23++) {
            k_ab_a[var23] = (byte)(GameEngine.readByte() & 0xFF);
        }

        for (int var24 = 0; var24 < var18; var24++) {
            k_aas_c[var24] = new short[k_ab_a[var24] * 1];

            for (int var25 = 0; var25 < k_aas_c[var24].length; var25++) {
                k_aas_c[var24][var25] = (short)GameEngine.readShortLE();
            }
        }

        for (int var26 = 0; var26 < k_ab_b.length; var26++) {
            if (var26 == 1) {
                k_ab_b[var26] = (byte)readSignedByte();
            } else {
                k_ab_b[var26] = (byte)(GameEngine.readByte() & 0xFF);
            }
        }

        for (int var27 = 0; var27 < var18; var27++) {
            for (int var28 = 0; var28 < k_aab_b[var27].length; var28++) {
                if (var27 == 1) {
                    k_aab_b[var27][var28] = (byte)readSignedByte();
                } else {
                    k_aab_b[var27][var28] = (byte)(GameEngine.readByte() & 0xFF);
                }
            }
        }

        for (int var29 = 0; var29 < var18; var29++) {
            k_aab_c[var29] = new byte[k_ab_a[var29] * 3];

            for (int var30 = 0; var30 < k_aab_c[var29].length; var30++) {
                if (var29 == 1) {
                    k_aab_c[var29][var30] = (byte)readSignedByte();
                } else {
                    k_aab_c[var29][var30] = (byte)(GameEngine.readByte() & 0xFF);
                }
            }
        }

        for (int var31 = 0; var31 < var18; var31++) {
            k_aab_d[var31] = new byte[k_ab_a[var31]];

            for (int var32 = 0; var32 < k_aab_d[var31].length; var32++) {
                k_aab_d[var31][var32] = (byte)(GameEngine.readByte() & 0xFF);
            }
        }

        for (int var33 = 0; var33 < var18; var33++) {
            k_aab_e[var33] = new byte[k_ab_a[var33]];

            for (int var34 = 0; var34 < k_aab_e[var33].length; var34++) {
                k_aab_e[var33][var34] = (byte)(GameEngine.readByte() & 0xFF);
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
        k_as_h = new short[var39 * 1];

        for (int var40 = 0; var40 < var39; var40++) {
            for (int var41 = 0; var41 < 1; var41++) {
                k_as_h[var40 * 1 + var41] = (short)GameEngine.readShortLE();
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
    }

    private static int getDriverCount() {
        return k_as_d[k_as_d.length - 1];
    }

    private static int getDriverGroupOf(int var0) {
        for (int var1 = 0; var1 < k_aas_a.length; var1++) {
            short var2 = k_as_d[var1];
            if (var0 < var2) {
                return var1;
            }

            var0 -= var2;
        }

        return -1;
    }

    private static int pickRandomOpponent(int var0) {
        short var1 = k_as_d[var0];
        int var2 = 0;

        for (int var3 = 0; var3 < var0; var3++) {
            var2 += k_as_d[var3];
        }

        int var4 = 0;
        int[] ints = new int[var1];
        if (getTrackOpponentGroup(getRaceTrackSlot(currentRaceIndex)) != -1) {
            for (int var6 = 0; var6 < var1; var6++) {
                if (getDriverField(var6 + var2, 8) == getTrackOpponentGroup(getRaceTrackSlot(currentRaceIndex))) {
                    ints[var4++] = var6;
                }
            }
        } else {
            while (var4 < var1) {
                ints[var4] = var4++;
            }
        }

        int var7 = ints[GameEngine.randomRange(0, 10)];
        boolean var8 = false;

        for (int var9 = 0; var9 < k_ai_P.length; var9++) {
            if (k_ai_P[var9] == var7) {
                var8 = true;
                break;
            }
        }

        if (!var8) {
            k_ai_P[k_i_an] = var7;
            k_i_an++;
            return var7;
        } else {
            return -1;
        }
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

    private static int getTrackCount() {
        return k_as_e.length / 8;
    }

    private static int getTrackSelectionSpriteId(int var0) {
        return k_as_e[var0 * 8 + 0];
    }

    private static int getTrackEventEntry(int var0) {
        return k_as_e[var0 * 8 + 1];
    }

    private static int getTrackThumbFrame(int var0) {
        return k_as_e[var0 * 8 + 2];
    }

    private static int getTrackSecondaryFrame(int var0) {
        return k_as_e[var0 * 8 + 3];
    }

    private static int getTrackOpponentGroup(int var0) {
        return k_as_e[var0 * 8 + 7];
    }

    private static int maybeGetClassOrCupFlagCount() {
        return k_aas_b.length;
    }

    private static int readRgbColor() throws Exception {
        return 0xFF000000 | (GameEngine.readByte() & 0xFF) << 16 | (GameEngine.readByte() & 0xFF & 0xFF) << 8 | GameEngine.readByte() & 0xFF & 0xFF;
    }

    private static int readSignedByte() {
        int var0;
        if (((var0 = GameEngine.readByte()) & 128) >> 7 == 1) {
            var0 = ((~var0 & 127) + 1) * -1;
        } else {
            var0 &= 127;
        }

        return var0;
    }

    private static int readSignedShort() {
        int var0;
        if (((var0 = GameEngine.readShortLE()) & 32768) >> 15 == 1) {
            var0 = ((~var0 & 32767) + 1) * -1;
        } else {
            var0 &= 32767;
        }

        return var0;
    }

    private static int readSignedInt() {
        int var0;
        if (((var0 = GameEngine.readIntLE()) & -2147483648) >> 31 == 1) {
            var0 = ((~var0 & 2147483647) + 1) * -1;
        } else {
            var0 &= Integer.MAX_VALUE;
        }

        return var0;
    }

    private static void loadTrackData(int var0) throws Exception {
        if (itemBoxLaneTargets == null) {
            itemBoxLaneTargets = new int[10];
        }

        SLOPE_FIXED_ONE = GameEngine.FIXED_ONE;
        GameEngine.openPack("/13");
        GameEngine.openPackEntry(var0);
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
        laneDivisions = (byte)(((byte)(GameEngine.readByte() & 0xFF) & 240) >> 4);
        laneWidth = roadHalfWidth * 2 / laneDivisions;
        readRgbColor();
        maybeOverlayColor = readRgbColor();
        k_ai_al[11] = readRgbColor();
        k_ai_al[12] = readRgbColor();
        k_i_em = GameEngine.readByte() & 0xFF;
        if (k_i_em != 0) {
            for (int var3 = 0; var3 < k_i_em; var3++) {
                GameEngine.skipPackBytes(4);
            }
        }

        weatherChanceType2 = GameEngine.readByte() & 0xFF;
        weatherClearThreshold = GameEngine.readByte() & 0xFF;
        weatherChanceType3 = GameEngine.readByte() & 0xFF;
        weatherParamMin = GameEngine.readByte() & 0xFF;
        weatherParamMax = GameEngine.readByte() & 0xFF;
        weatherIntensity = GameEngine.randomRange(weatherParamMin, weatherParamMax);
        maybeTrackLoadRandomValue = maybeTrackLoadRandomValue + GameEngine.randomRange(2, 5);
        int var4;
        if ((var4 = GameEngine.randomRange(0, 100)) < weatherChanceType2) {
            k_i_cB = 2;
        } else if (var4 < weatherChanceType2 + weatherChanceType3) {
            k_i_cB = 3;
        } else if (var4 < weatherClearThreshold) {
            k_i_cB = 0;
        } else {
            k_i_cB = 1;
        }

        k_i_cA = GameEngine.randomRange(50, 150);
        if (var0 == 3 || var0 == 6) {
            k_i_cB = 0;
        }

        if (var0 == 0) {
            k_i_cB = 1;
        }

        if (var0 == 7 && k_i_cB == 2) {
            k_i_cB = 1;
        }

        k_ai_al[13] = GameEngine.readByte() & 0xFF;
        readScenerySets();
        k_i_dS = GameEngine.readShortLE();
        if (k_i_dS > 0) {
            k_ai_aL = new int[k_i_dS];
            k_ab_j = new byte[k_i_dS];
            k_aai_E = new int[k_i_dS][2];

            for (int var5 = 0; var5 < k_i_dS; var5++) {
                k_ai_aL[var5] = GameEngine.readShortLE();
                k_ab_j[var5] = (byte)(GameEngine.readByte() & 0xFF);

                for (int var6 = 0; var6 < 2; var6++) {
                    k_aai_E[var5][var6] = readRgbColor();
                }
            }
        }

        k_i_dT = GameEngine.readByte() & 0xFF;
        if (k_i_dT > 0) {
            k_ai_aM = new int[k_i_dT * 13];

            for (int var7 = 0; var7 < k_i_dT; var7++) {
                k_ai_aM[var7 * 13 + 0] = readRgbColor();
                k_ai_aM[var7 * 13 + 1] = readRgbColor();
                k_ai_aM[var7 * 13 + 2] = readRgbColor();
                k_ai_aM[var7 * 13 + 5] = GameEngine.readByte() & 0xFF;
                k_ai_aM[var7 * 13 + 6] = GameEngine.readByte() & 0xFF;
                k_ai_aM[var7 * 13 + 7] = GameEngine.readShortLE();
                k_ai_aM[var7 * 13 + 8] = GameEngine.readByte() & 0xFF;
                k_ai_aM[var7 * 13 + 9] = GameEngine.readByte() & 0xFF;
                k_ai_aM[var7 * 13 + 10] = GameEngine.readByte() & 0xFF;
                k_ai_aM[var7 * 13 + 11] = GameEngine.readByte() & 0xFF;
                k_ai_aM[var7 * 13 + 12] = GameEngine.readByte() & 0xFF;
            }
        }

        trackSmallTableCount = GameEngine.readShortLE();
        if (trackSmallTableCount > 0) {
            trackSmallTableBytes = new byte[trackSmallTableCount];
            trackSmallTableShorts = new short[trackSmallTableCount];

            for (int var8 = 0; var8 < trackSmallTableCount; var8++) {
                trackSmallTableBytes[var8] = (byte)(GameEngine.readByte() & 0xFF);
                trackSmallTableShorts[var8] = (short)GameEngine.readShortLE();
            }
        }

        segmentCount = GameEngine.readShortLE();
        objectSlotsPerSegment = GameEngine.readByte() & 0xFF;
        k_ai_al[0] = readSignedByte();
        k_i_eg = readSignedShort();
        k_i_ed = -1;
        medalTimesMs = new int[3];

        for (int var9 = 0; var9 < medalTimesMs.length; var9++) {
            medalTimesMs[var9] = milliToFixed((GameEngine.readByte() & 0xFF) * 1000);
        }

        segmentCurve = new int[segmentCount];
        segmentSlope = new int[segmentCount];
        segmentRoadFlags = new byte[segmentCount];

        for (int var10 = 0; var10 < segmentCount; var10++) {
            int var11;
            if ((var11 = GameEngine.readByte()) > 127) {
                var11 -= 256;
            }

            segmentCurve[var10] = var11 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            int var12;
            int var13;
            if ((var12 = (var13 = GameEngine.readShortLE()) >> 7 & 31) > 15) {
                var12 -= 32;
            }

            segmentSlope[var10] = GameEngine.fixedToInt(var12 * GameEngine.ANGLE_FULL_CIRCLE / 360 * SLOPE_FIXED_ONE);
            var12 = var13 & 127;
            segmentRoadFlags[var10] = (byte)var12;
        }

        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readByte();
        int var14;
        if ((var14 = readSignedShort()) > 0) {
            maybeTrackShortGroups = new short[var14];

            for (int i = 0; i < var14; maybeTrackShortGroups[i++] = (short)readSignedShort()) {
                maybeTrackShortGroups[i++] = (short)readSignedShort();
                maybeTrackShortGroups[i++] = (short)readSignedShort();
                maybeTrackShortGroups[i++] = (short)readSignedShort();
                maybeTrackShortGroups[i++] = (short)readSignedShort();
                maybeTrackShortGroups[i++] = (short)readSignedShort();
            }
        }

        int var16;
        if ((var16 = GameEngine.readShortLE()) > 0) {
            trackLongTableA = new int[var16];

            for (int var17 = 0; var17 < trackLongTableA.length; var17++) {
                trackLongTableA[var17] = GameEngine.readIntLE();
            }
        }

        int var18;
        if ((var18 = GameEngine.readShortLE()) > 0) {
            trackLongPairTable = new int[var18 * 2];

            for (byte var19 = 0; var19 < trackLongPairTable.length; var19 = (byte)(var19 + 2)) {
                trackLongPairTable[var19 + 0] = GameEngine.readIntLE();
                trackLongPairTable[var19 + 1] = GameEngine.readIntLE();
            }
        }

        k_ai_aN = new int[segmentCount];
        k_ai_aO = new int[segmentCount];

        for (int var20 = 0; var20 < segmentCount; var20++) {
            k_ai_aN[var20] = GameEngine.readByte() & 0xFF;
            k_ai_aO[var20] = GameEngine.readByte() & 0xFF;
        }

        trackWord80 = GameEngine.readShortLE();
        maybeSegmentByteN = new byte[segmentCount];

        for (int var21 = 0; var21 < segmentCount; var21++) {
            maybeSegmentByteN[var21] = (byte)(GameEngine.readByte() & 0xFF);
        }

        if (GameEngine.readShortLE() == segmentCount) {
            if (maybeSegmentFlagsU == null || maybeSegmentFlagsU.length != segmentCount) {
                maybeSegmentFlagsU = null;
                maybeSegmentFlagsU = new byte[segmentCount];
            }

            for (int var22 = 0; var22 < segmentCount; var22++) {
                maybeSegmentFlagsU[var22] = (byte)(GameEngine.readByte() & 0xFF);
            }
        }

        int var23;
        if ((var23 = GameEngine.readShortLE()) > 0) {
            for (int var24 = 0; var24 < var23; var24++) {
                GameEngine.readByte();
            }
        }

        segmentRoadsideImage = new byte[segmentCount << 1];

        for (int var25 = 0; var25 < segmentCount; var25++) {
            segmentRoadsideImage[var25 << 1] = (byte)(GameEngine.readByte() & 0xFF);
            segmentRoadsideImage[(var25 << 1) + 1] = (byte)(GameEngine.readByte() & 0xFF);
        }

        int var26;
        segmentObjects = new short[var26 = segmentCount * objectSlotsPerSegment];

        for (int var27 = 0; var27 < var26; var27++) {
            segmentObjects[var27] = (short)GameEngine.readShortLE();
        }

        itemBoxCollectedMask = new byte[segmentCount];
        ringCollectedMask = new byte[segmentCount];
        segmentHazardHit = new int[segmentCount];
        segmentSurfaceStyle = new byte[segmentCount];

        for (int var28 = 0; var28 < segmentCount; var28++) {
            segmentSurfaceStyle[var28] = (byte)(GameEngine.readByte() & 0xFF);
        }

        maybeSegmentByteS = new byte[segmentCount];

        for (int var29 = 0; var29 < segmentCount; var29++) {
            maybeSegmentByteS[var29] = (byte)(GameEngine.readByte() & 0xFF);
        }

        int var30;
        if ((var30 = GameEngine.readByte() & 0xFF) > 0) {
            introCameraPaths = new short[var30][];

            for (int var31 = 0; var31 < var30; var31++) {
                introCameraPaths[var31] = new short[(GameEngine.readByte() & 0xFF) * 4];

                for (int var32 = 0; var32 < introCameraPaths[var31].length; var32++) {
                    introCameraPaths[var31][var32] = (short)readSignedShort();
                }
            }
        }

        int var33;
        if ((var33 = GameEngine.readShortLE()) > 0) {
            if (isTutorialRace) {
                maybeTrackTriples = new short[var33 * 3];

                for (int var34 = 0; var34 < var33; var34++) {
                    int var35 = var34 * 3;
                    maybeTrackTriples[var35 + 0] = (short)GameEngine.readShortLE();
                    maybeTrackTriples[var35 + 1] = (short)(GameEngine.readByte() & 0xFF);
                    maybeTrackTriples[var35 + 2] = (short)(GameEngine.readByte() & 0xFF);
                }
            } else {
                GameEngine.skipPackBytes(var33 * 4);
            }
        } else {
            isTutorialRace = false;
        }

        k_i_dW = readSignedByte();
        k_i_dX = GameEngine.readByte() & 0xFF;
        k_i_dY = readSignedShort();
        k_i_ea = k_i_dY;
        if ((var33 = readSignedShort()) > 0) {
            maybeBranchTableA = new int[var33 * 4];

            for (byte var36 = 0; var36 < var33; var36 = (byte)(var36 + 4)) {
                maybeBranchTableA[var36 + 0] = readSignedShort();
                maybeBranchTableA[var36 + 1] = readSignedShort();
                maybeBranchTableA[var36 + 2] = readSignedShort();
                maybeBranchTableA[var36 + 3] = readSignedShort();
            }
        }

        if ((var33 = readSignedShort()) > 0) {
            maybeBranchTableB = new int[var33 * 4];

            for (byte var37 = 0; var37 < var33; var37 = (byte)(var37 + 4)) {
                maybeBranchTableB[var37 + 0] = readSignedShort();
                maybeBranchTableB[var37 + 1] = readSignedShort();
                maybeBranchTableB[var37 + 2] = readSignedShort();
                maybeBranchTableB[var37 + 3] = readSignedShort();
            }
        }

        GameEngine.closePackStream();
    }

    private static void km_as_390() {
        k_ai_al = null;
        k_as_j = null;
        if (k_aai_F != null) {
            for (int var0 = 0; var0 < k_aai_F.length; var0++) {
                k_aai_F[var0] = null;
            }

            k_aai_F = (int[][])null;
        }

        unloadScenerySets();
        k_ai_aL = null;
        k_ab_j = null;
        if (k_aai_E != null) {
            for (int var1 = 0; var1 < k_aai_E.length; var1++) {
                k_aai_E[var1] = null;
            }

            k_aai_E = (int[][])null;
        }

        k_ai_aM = null;
        trackSmallTableBytes = null;
        trackSmallTableShorts = null;
        medalTimesMs = null;
        segmentCurve = null;
        segmentSlope = null;
        segmentRoadFlags = null;
        maybeTrackShortGroups = null;
        trackLongTableA = null;
        trackLongPairTable = null;
        k_ai_aN = null;
        k_ai_aO = null;
        maybeSegmentByteN = null;
        maybeSegmentFlagsU = null;
        segmentRoadsideImage = null;
        segmentObjects = null;
        segmentSurfaceStyle = null;
        maybeSegmentByteS = null;
        if (introCameraPaths != null) {
            for (int var2 = 0; var2 < introCameraPaths.length; var2++) {
                introCameraPaths[var2] = null;
            }

            introCameraPaths = (short[][])null;
        }

        maybeTrackTriples = null;
        maybeBranchTableA = null;
        maybeBranchTableB = null;
    }

    public static int getSlopeGradient(int var0) {
        int var1;
        return ((var1 = segmentSlope[var0]) << DeviceConfig.fixedPointShift) / SLOPE_FIXED_ONE;
    }

    private static void km_am_379(int var0) {
        if (k_aimage_c[var0] != null) {
            k_i_fL = k_aimage_c[var0].getWidth();
            k_i_fM = k_aimage_c[var0].getHeight();
            if (k_ai_am == null || k_ai_am.length != k_i_fL * k_i_fM) {
                k_ai_am = null;
                k_ai_am = new int[k_i_fL * k_i_fM];
            }

            getImageRgb(k_aimage_c[var0], k_ai_am, 0, k_i_fL, 0, 0, k_i_fL, k_i_fM);
            k_aimage_c[var0] = null;
            if (DeviceConfig.useExplicitGc) {
                System.gc();
            }

            int var1 = 0;
            int var2 = 0;
            if (k_i_cB == 2) {
                var2 = (k_i_cA - 50 << 7) / 100;
                var1 = 1052693;
            }

            km_a_308(k_ai_am, k_aaimage_a[var0], 25, 1200, k_ai_al[3], k_ai_al[4], k_ai_al[2], var1, var2);
        }
    }

    private static void km_a_308(int[] ints, Image[] images, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        int var9 = var2;
        int var10 = 0;

        while (var9 <= var3) {
            int var11 = 0;
            if (var9 >= var5) {
                var11 = -((var9 - var5 << 7) / (var3 - var5));
            } else if (var9 <= var4) {
                var11 = (var9 - var4 << 6) / (var2 - var4);
            }

            int var12;
            int var13 = (var12 = 256000 / var9) * (k_i_fM - 1) / var6 % k_i_fM;
            km_a_305(ints, scanlineBuffer, var9, var13, 1, var7, var8, var11);
            images[var10++] = Image.createRGBImage(scanlineBuffer, var9, 1, false);
            var9 += 8;
        }
    }

    private static void km_a_305(int[] ints, int[] ints2, int var2, int var3, int var4, int var5, int var6, int var7) {
        int var8 = (k_i_fL << 8) / var2;

        for (int var9 = 0; var9 < var4; var9++) {
            int var10 = var3 + var9;

            while (var10 >= k_i_fM) {
                var10 -= k_i_fM;
            }

            int var11 = k_i_fL * var10 << 8;
            int var12 = var9 * var2;

            for (int var13 = 0; var13 < var2; var13++) {
                int var14 = ints[var11 >> 8];
                if (((var11 >> 8) + 1) % k_i_fL != 0) {
                    int var15;
                    var14 = blendColors(var15 = ints[(var11 >> 8) + 1], var14, var11 & 0xFF);
                }

                var14 = km_k_650(var14, var7);
                if (var6 != 0) {
                    var14 = blendColors(var5, var14, var6);
                }

                ints2[var12 + var13] = var14;
                var11 += var8;
            }
        }
    }

    private static void loadEventTables() {
        eventParams = new int[8][][];
        eventLapBonus = new int[8][][];
        eventLapBonusCount = new int[8][];
        eventCollectibles = new int[8][][];
        eventCollectibleCount = new int[8][];
        eventExtraInts = new int[8][][];
        eventExtraIntCount = new int[8][];
        trackNameTextIds = new int[8][];
        trackInfoB = new int[8][];
        trackInfoC = new int[8][];
        trackInfoD = new int[8][];
        trackInfoE = new int[8][];
        trackInfoF = new int[8][];
        trackInfoG = new int[8][];
        trackInfoH = new int[8][];
        trackInfoI = new int[8][];
        trackInfoJ = new int[8][];
        eventsByType = new byte[7][][];
        byte[] bytes = new byte[getTrackCount() * 7];
        byte[] bytes2 = new byte[getTrackCount() * 7];
        GameEngine.openPack("/14");

        for (int i = 0; i < getTrackCount(); i++) {
            int var3;
            if ((var3 = getTrackEventEntry(i)) != -1) {
                GameEngine.openPackEntry(var3);
                int var4 = GameEngine.readByte() & 0xFF;
                trackNameTextIds[var3] = new int[var4];
                trackInfoB[var3] = new int[var4];
                trackInfoC[var3] = new int[var4];
                trackInfoD[var3] = new int[var4];
                trackInfoE[var3] = new int[var4];
                trackInfoF[var3] = new int[var4];
                trackInfoG[var3] = new int[var4];
                trackInfoH[var3] = new int[var4];
                trackInfoI[var3] = new int[var4];
                trackInfoJ[var3] = new int[var4];

                for (int var5 = 0; var5 < var4; var5++) {
                    trackNameTextIds[var3][var5] = GameEngine.readShortLE();
                    trackInfoB[var3][var5] = GameEngine.readShortLE();
                    trackInfoC[var3][var5] = GameEngine.readShortLE();
                    trackInfoD[var3][var5] = GameEngine.readByte() & 0xFF;
                    trackInfoE[var3][var5] = GameEngine.readIntLE();
                    trackInfoF[var3][var5] = readSignedByte();
                    trackInfoG[var3][var5] = readSignedByte();
                    trackInfoH[var3][var5] = GameEngine.readByte() & 0xFF;
                    trackInfoI[var3][var5] = GameEngine.readByte() & 0xFF;
                    trackInfoJ[var3][var5] = GameEngine.readByte() & 0xFF;
                }

                int var6 = GameEngine.readByte() & 0xFF;
                eventParams[var3] = new int[var6][17];
                eventLapBonus[var3] = new int[var6][];
                eventLapBonusCount[var3] = new int[var6];
                eventCollectibles[var3] = new int[var6][];
                eventCollectibleCount[var3] = new int[var6];
                eventExtraInts[var3] = new int[var6][];
                eventExtraIntCount[var3] = new int[var6];

                for (int var7 = 0; var7 < var6; var7++) {
                    eventParams[var3][var7][0] = GameEngine.readByte() & 0xFF;
                    eventParams[var3][var7][1] = readSignedInt();
                    eventParams[var3][var7][2] = readSignedInt();
                    eventParams[var3][var7][3] = readSignedInt();
                    eventParams[var3][var7][4] = GameEngine.readByte() & 0xFF;
                    eventParams[var3][var7][5] = GameEngine.readByte() & 0xFF;
                    eventParams[var3][var7][6] = readSignedShort();
                    eventParams[var3][var7][7] = readSignedShort();
                    eventParams[var3][var7][8] = readSignedByte();
                    eventParams[var3][var7][9] = readSignedByte();
                    eventParams[var3][var7][10] = readSignedByte();
                    eventParams[var3][var7][11] = readSignedByte();
                    eventParams[var3][var7][12] = GameEngine.readShortLE();
                    eventParams[var3][var7][13] = readSignedByte();
                    eventParams[var3][var7][14] = readSignedByte();
                    eventParams[var3][var7][15] = GameEngine.readByte() & 0xFF;
                    eventParams[var3][var7][16] = GameEngine.readByte() & 0xFF;
                    int var8 = GameEngine.readByte() & 0xFF;
                    eventLapBonusCount[var3][var7] = var8;
                    eventLapBonus[var3][var7] = new int[var8 * 3];

                    for (int var9 = 0; var9 < var8; var9++) {
                        eventLapBonus[var3][var7][var9 * 3 + 0] = GameEngine.readShortLE();
                        eventLapBonus[var3][var7][var9 * 3 + 1] = GameEngine.readByte() & 0xFF;
                        eventLapBonus[var3][var7][var9 * 3 + 2] = GameEngine.readShortLE();
                    }

                    int var10 = GameEngine.readByte() & 0xFF;
                    eventCollectibleCount[var3][var7] = var10;
                    eventCollectibles[var3][var7] = new int[var10 * 6];

                    for (int var11 = 0; var11 < var10; var11++) {
                        eventCollectibles[var3][var7][var11 * 6 + 0] = GameEngine.readByte() & 0xFF;
                        eventCollectibles[var3][var7][var11 * 6 + 1] = (short)GameEngine.readShortLE();
                        eventCollectibles[var3][var7][var11 * 6 + 2] = GameEngine.readByte() & 0xFF;
                        eventCollectibles[var3][var7][var11 * 6 + 3] = (short)GameEngine.readShortLE();
                        eventCollectibles[var3][var7][var11 * 6 + 4] = (short)GameEngine.readShortLE();
                        eventCollectibles[var3][var7][var11 * 6 + 5] = 0;
                    }

                    int var12;
                    if ((var12 = GameEngine.readByte() & 0xFF) > 0) {
                        for (int var13 = 0; var13 < var12; var13++) {
                            GameEngine.readByte();
                            GameEngine.readShortLE();
                            GameEngine.readShortLE();
                            GameEngine.readShortLE();
                        }
                    }

                    int var14;
                    if ((var14 = GameEngine.readByte() & 0xFF) > 0) {
                        eventExtraIntCount[var3][var7] = var14;
                        eventExtraInts[var3][var7] = new int[var14];

                        for (int var15 = 0; var15 < var14; var15++) {
                            eventExtraInts[var3][var7][var15] = GameEngine.readIntLE();
                        }
                    }

                    readEventShortList(var6, getTrackSelectionSpriteId(i), var7);
                    if (eventParams[var3][var7][0] < 7) {
                        bytes[i * 7 + eventParams[var3][var7][0]] = 1;
                        bytes2[i * 7 + eventParams[var3][var7][0]] = (byte)var7;
                    }
                }
            }
        }

        GameEngine.closePackStream();

        for (int var16 = 0; var16 < 7; var16++) {
            int var17 = 0;

            for (int var18 = var16; var18 < bytes.length; var18 += 7) {
                var17 += bytes[var18];
            }

            eventsByType[var16] = new byte[var17][2];
            int var19 = 0;

            for (int var20 = var16; var20 < bytes.length; var20 += 7) {
                if (bytes[var20] == 1) {
                    eventsByType[var16][var19][0] = (byte)(var20 / 7);
                    eventsByType[var16][var19][1] = bytes2[var20];
                    var19++;
                }
            }
        }

        initRecordTables();

        try {
            loadTimeAttackRecords();
            loadModeRecords();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void initRecordTables() {
        k_ai_d = new int[eventsByType[1].length * 3];
        k_ai_e = new int[eventsByType[4].length];
        k_ai_f = new int[eventsByType[5].length];

        for (int var0 = 0; var0 < eventsByType[1].length; var0++) {
            for (int var1 = 0; var1 < 3; var1++) {
                k_ai_d[var0 * 3 + var1] = eventParams[eventsByType[1][var0][0]][eventsByType[1][var0][1]][1 + var1];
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
        km_i_629(var0, -1);
    }

    private static void km_i_629(int var0, int var1) {
        k_i_aY = var0;
        k_i_aZ = var1;
    }

    private static void drawPopupHeadline(int var0, int var1) {
        if (k_i_aY >= 0) {
            int[] ints = new int[4];
            menuSprites[3].getFrameRect(k_i_ba, 1, ints, 0);
            k_aok_a[1].setCurrentPalette(1);
            AnimatedSprite sprite = k_aok_a[1];
            Graphics graphics = GameEngine.graphics;
            String string = GameEngine.getString(k_i_aY);
            int var6 = var0 + ints[0];
            int var7 = var1 + ints[1];
            int var8 = var6;
            String text = string;
            Graphics g = graphics;
            sprite.drawString(g, text, var8, var7, 17, true);
        }
    }

    private static boolean km_q_693() {
        boolean var0 = true;
        if (k_i_G == -1) {
            var0 = false;
        }

        return var0;
    }

    private static boolean km_r_699() {
        boolean var0 = true;
        if (k_i_G == k_i_t - k_i_H - 1) {
            var0 = false;
        }

        return var0;
    }

    private static void km_k_651(int var0, int var1) {
        int[] ints = new int[4];
        menuSprites[3].getFrameRect(k_i_ba, 0, ints, 0);
        if (gameState == 35 || gameState == 9 || gameState == 33 || gameState == 34 || gameState == 8 || gameState == 7) {
            GameEngine.setTranslucentFillColor(-1156579328);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        }

        AnimatedSprite sprite = menuSprites[3];
        int var4 = var1;
        int var5 = var0;
        int var6 = k_i_ba;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, var6, var5, var4, 0, 0, 0);
        if (gameState != 34) {
            if (gameState == 33) {
                int var8 = menuSprites[74].getFrameHeight(3);
                int var9 = menuSprites[74].getFrameWidth(3);
                int var10 = menuSprites[74].getFrameWidth(0);
                var0 = DeviceConfig.screenWidth >> 1;
                var1 = -(var8 >> 1);
                var1 += 4;
                var8 += 4;
                var1 += 26;
                var1 += DeviceConfig.screenHeight - var8 * k_i_I >> 1;

                for (int var11 = 0; var11 < k_i_I; var11++) {
                    if (var11 == 0) {
                        if (km_q_693()) {
                            sprite = menuSprites[74];
                            int var12 = var11 == k_i_s && km_A_2() ? 9 : 10;
                            int var13 = var0 - (var10 >> 1);
                            int var14 = var1;
                            int var15 = var13;
                            int var16 = var12;
                            Graphics graphics2 = GameEngine.graphics;
                            sprite.drawFrame(graphics2, var16, var15, var14, 0, 0, 0);
                        }
                    } else if (var11 == k_i_I - 1) {
                        if (km_r_699()) {
                            sprite = menuSprites[74];
                            int var18 = var11 == k_i_s && km_A_2() ? 11 : 12;
                            int var19 = var0 - (var10 >> 1);
                            int var20 = var1;
                            int var21 = var19;
                            int var22 = var18;
                            Graphics graphics3 = GameEngine.graphics;
                            sprite.drawFrame(graphics3, var22, var21, var20, 0, 0, 0);
                        }
                    } else {
                        if (k_i_s != 0 && k_i_s != k_i_I - 1) {
                            k_i_J = k_i_s;
                        }

                        if (var11 == k_i_J) {
                            k_aok_a[0].setCurrentPalette(2);
                        } else {
                            k_aok_a[0].setCurrentPalette(1);
                        }

                        sprite = menuSprites[74];
                        int var24 = var11 == k_i_J ? 2 : 3;
                        int var25 = var0 + 0 - (var9 >> 1);
                        int var26 = var1;
                        int var27 = var25;
                        int var28 = var24;
                        Graphics graphics4 = GameEngine.graphics;
                        sprite.drawFrame(graphics4, var28, var27, var26, 0, 0, 0);
                        int var30 = 0;
                        GameEngine.graphics.setClip(var0 - (var9 >> 1) + 8, 0, var9 - 16, DeviceConfig.screenHeight);
                        k_z_r = false;
                        if (var11 == k_i_J && !k_z_o) {
                            k_z_r = true;
                        }

                        var30 = 0 + km_a_198(GameEngine.getString(k_ai_R[var11 + k_i_G]), var9 - 16);
                        sprite = k_aok_a[0];
                        Graphics graphics5 = GameEngine.graphics;
                        String string = GameEngine.getString(k_ai_R[var11 + k_i_G]);
                        var25 = var0 + var30;
                        int var33 = var1 + (var8 - 4 >> 1);
                        int var34 = var25;
                        String text = string;
                        Graphics g = graphics5;
                        sprite.drawString(g, text, var34, var33, 3, true);
                    }

                    var1 += var8;
                    GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                }
            } else if (k_ai_R != null) {
                int length = k_ai_R.length;
                int var38 = menuSprites[74].getFrameHeight(3);
                int var39 = menuSprites[74].getFrameWidth(3);
                var38 += 4;
                var0 += 0;
                var1 += 26;

                for (int var40 = 0; var40 < length; var40++) {
                    sprite = menuSprites[74];
                    int var41 = var0 - (var39 >> 1);
                    int var42 = var1 + ints[1] + var38 * var40;
                    int var43 = var41;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.drawFrame(graphics6, 3, var43, var42, 0, 0, 0);
                }
            }
        }
    }

    private static void km_d_557(int var0, int var1, int var2) {
        km_k_651(var1, var2);
        drawPopupHeadline(var1, var2);
        if (gameState != 33) {
            int[] ints = new int[4];
            menuSprites[3].getFrameRect(k_i_ba, 0, ints, 0);
            int length = k_ai_R.length;
            int var5 = menuSprites[74].getFrameHeight(3);
            var5 += 4;
            int var6 = menuSprites[74].getFrameWidth(3);
            var1 -= var6 >> 1;
            var2 += ints[1];
            var2 += 26;
            menuSprites[3].getFrameRect(k_i_ba, 1, ints, 0);

            for (int var7 = 0; var7 < length; var7++) {
                k_aok_a[0].setCurrentPalette(1);
                if (var7 == var0 && k_z_m) {
                    AnimatedSprite sprite = menuSprites[74];
                    int var9 = var1 + 0;
                    int var10 = var2 + var7 * var5;
                    int var11 = var9;
                    Graphics graphics = GameEngine.graphics;
                    sprite.drawFrame(graphics, 2, var11, var10, 0, 0, 0);
                    k_aok_a[0].setCurrentPalette(2);
                }

                AnimatedSprite sprite2 = k_aok_a[0];
                Graphics graphics2 = GameEngine.graphics;
                String string = GameEngine.getString(k_ai_R[var7]);
                int var16 = screenCenterX + -4;
                int var17 = var2 + var7 * var5 + (var5 >> 1);
                int var18 = var16;
                String text = string;
                Graphics g = graphics2;
                sprite2.drawString(g, text, var18, var17, 3, true);
            }
        }
    }

    private static boolean isPlayerOnPodium() {
        return playerRacer.racePosition < 3;
    }

    private static void km_av_396() {
        k_z_C = false;
        km_y_740(0);
        playSound(0, isEventSuccess ? 10 : 11, false);
        km_b_419(-1, -1);
        km_J_37();
        k_ow_a = new SoundManager(menuSprites[14], RaceHudLayout.k_i_j, RaceHudLayout.k_i_k);
        k_ow_a.setAnimation(0, 1);
        k_i_bc = 0;
    }

    private static void drawFinishOverlay() {
        if (k_z_D && km_m_663()) {
            k_aok_a[1].setCurrentPalette(0);
            AnimatedSprite sprite = k_aok_a[1];
            Graphics graphics = GameEngine.graphics;
            String string = GameEngine.getString(50);
            int var3 = DeviceConfig.screenWidth >> 1;
            int var4 = DeviceConfig.screenHeight - 14;
            int var5 = var3;
            String text = string;
            Graphics g = graphics;
            sprite.drawString(g, text, var5, var4, 3, true);
        }

        switch (getRaceEventType(currentRaceIndex)) {
            case 0:
            case 5:
                k_ow_a.draw();
                if (k_z_D) {
                    AnimatedSprite sprite2 = menuSprites[14];
                    int var9 = RaceHudLayout.LOSE_PICTURE_Y;
                    int var10 = RaceHudLayout.LOSE_PICTURE_X;
                    int racePosition = playerRacer.racePosition;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.drawFrame(graphics2, racePosition, var10, var9, 0, 0, 0);
                    return;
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
                    if (isEventSuccess) {
                        k_ow_a.draw();
                        if (k_z_D) {
                            AnimatedSprite sprite3 = menuSprites[14];
                            int var14 = 14 + playerRacer.racePosition;
                            int var15 = RaceHudLayout.LOSE_PICTURE_Y;
                            int var16 = RaceHudLayout.LOSE_PICTURE_X;
                            int var17 = var14;
                            Graphics graphics3 = GameEngine.graphics;
                            sprite3.drawFrame(graphics3, var17, var16, var15, 0, 0, 0);
                            return;
                        }
                    } else {
                        k_ow_a.draw();
                        AnimatedSprite sprite4 = menuSprites[14];
                        int var20 = RaceHudLayout.LOSE_PICTURE_Y;
                        int var21 = RaceHudLayout.LOSE_PICTURE_X;
                        Graphics graphics4 = GameEngine.graphics;
                        sprite4.drawFrame(graphics4, 13, var21, var20, 0, 0, 0);
                    }
                }
        }
    }

    private static boolean km_t_711() {
        label47: {
            k_z_D = false;
            k_z_C = false;
            switch (getRaceEventType(currentRaceIndex)) {
                case 0:
                case 1:
                case 4:
                case 5:
                    k_i_bc = k_i_bc + frameDeltaFixed;
                case 2:
                case 3:
                    k_z_C = true;
                    k_ow_a.update(50);
                    if (!k_ow_a.isAnimationFinished()) {
                        break label47;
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
                        if (isEventSuccess) {
                            k_ow_a.update(50);
                            if (!k_ow_a.isAnimationFinished()) {
                                break label47;
                            }
                        }
                        break;
                    }
                default:
                    break label47;
            }

            k_z_D = true;
        }

        int justReleasedKey = GameEngine.getJustReleasedKey();
        km_h_615(milliToFixed(GameEngine.frameDeltaMs));
        return (justReleasedKey == 5 || justReleasedKey == 11 || k_i_bc > k_i_bb && selectedEventCategory == 0 || km_y_738()) && k_z_D;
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
        int var3 = var0 == 2 ? k_ai_aN[var1] : k_ai_aO[var1];
        return k_ai_aM[var3 * 13 + var2];
    }

    static RaceEntity km_b_412(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].racerId) {
                return racers[var1];
            }
        }

        return null;
    }

    private static RaceEntity km_d_550(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].characterType) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void updateRacers(int var0) {
        playerRacer.update(var0);
        updateAiPaceModes();

        for (int var1 = 0; var1 < racers.length; var1++) {
            if (racers[var1] != playerRacer) {
                racers[var1].update(var0);
            }
        }

        RaceEffects.maybeSpawnTimedEvent();
        RaceEntity[] itemProjectiles2 = itemProjectiles;

        for (int var3 = 0; var3 < itemProjectiles2.length; var3++) {
            if (itemProjectiles2[var3].isActive) {
                itemProjectiles2[var3].updateProjectile(var0);
                if (itemProjectiles2[var3].heldItem != 11) {
                    itemProjectiles2[var3].updateTimers(var0);
                }
            }
        }

        itemProjectiles2 = itemProjectiles;

        for (int var4 = 0; var4 < itemProjectiles2.length; var4++) {
            if (itemProjectiles2[var4].isActive && itemProjectiles2[var4].hitState == 0) {
                if (itemProjectiles2[var4].heldItem != 11) {
                    itemProjectiles2[var4].applyTrackBoundsAndTriggers(false);
                }

                for (int var5 = 0; var5 < racers.length; var5++) {
                    if (isWithinOneSegment(itemProjectiles2[var4], racers[var5]) && itemProjectiles2[var4].projectileOwnerId != racers[var5].racerId) {
                        int var6 = racers[var5].hitboxWidths[5] + itemProjectiles2[var4].hitboxWidths[5];
                        int var7;
                        int var8 = Math.abs(var7 = itemProjectiles2[var4].lateralPosition - racers[var5].lateralPosition);
                        if (itemProjectiles2[var4].heldItem == 3
                            && itemProjectiles2[var4].projectileTargetId == racers[var5].racerId
                            && (var8 < var6 || itemProjectiles2[var4].projectileDirection != 0)) {
                            if (itemProjectiles2[var4].projectileDirection != 0) {
                                playerRacer.maybeRearAimTimer = 100 << DeviceConfig.fixedPointShift;
                            }

                            if (itemProjectiles2[var4].projectileOwnerId == playerRacer.racerId) {
                                k_z_i = true;
                                km_a_148(0, 15, false, 0);
                            }

                            if (selectedEventCategory == 6) {
                                if (tutorialStep == 5 || tutorialStep == 6) {
                                    racers[var5].applyHit(16384, 0, null);
                                    racers[var5].maybeAuxEffect.start(36, 0, 4200, 1);
                                    if (!racers[var5].isInJump) {
                                        racers[var5].isInJump = true;
                                        racers[var5].heightAboveGround = 0;
                                        racers[var5].jumpType = 6;
                                    }

                                    if (tutorialStep == 5 && itemProjectiles2[var4].projectileDirection == 0 || tutorialStep == 6 && itemProjectiles2[var4].projectileDirection != 0) {
                                        isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                    }
                                }
                            } else if (racers[var5].powerState != 1 && racers[var5].powerState != 32 && racers[var5].powerState != 4) {
                                racers[var5].applyHit(16384, 0, null);
                                racers[var5].maybeAuxEffect.start(36, 0, 4200, 1);
                                if (!racers[var5].isInJump) {
                                    racers[var5].isInJump = true;
                                    racers[var5].heightAboveGround = 0;
                                    racers[var5].jumpType = 6;
                                }
                            }

                            itemProjectiles2[var4].deactivate();
                            break;
                        }

                        if ((itemProjectiles2[var4].heldItem == 6 || itemProjectiles2[var4].heldItem == 0) && var8 < var6) {
                            if (racers[var5].characterType != 9
                                && racers[var5].powerState != 1
                                && racers[var5].powerState != 32
                                && racers[var5].powerState != 4) {
                                if (racers[var5].trailingItemKind != -1) {
                                    racers[var5].km_b_455(true);
                                } else {
                                    racers[var5].applyHit(16384, 0, null);
                                    if (!racers[var5].isInJump) {
                                        racers[var5].isInJump = true;
                                        racers[var5].heightAboveGround = 0;
                                        racers[var5].jumpType = 6;
                                    }
                                }

                                if (itemProjectiles2[var4].projectileOwnerId == playerRacer.racerId) {
                                    km_a_148(0, 15, false, 0);
                                }
                            }

                            itemProjectiles2[var4].deactivate();
                            break;
                        }
                    }
                }
            }
        }
    }

    private static boolean isWithinOneSegment(RaceEntity racer, RaceEntity racer2) {
        return Math.abs(racer.segmentIndex - racer2.segmentIndex) <= 1;
    }

    private static void detectSharpCurveAhead(int var0) {
        isSharpCurveAhead = false;
        if (segmentCurve[var0] != 0) {
            int var1;
            if ((var1 = getCurveRunSum(var0)) < 0) {
                var1 = -var1;
            }

            if (var1 > SHARP_CURVE_ANGLE) {
                isSharpCurveAhead = true;
            }
        }
    }

    private static void updateRace(int var0) {
        int var1 = milliToFixed(100);
        if (var0 > var1) {
            var0 = var1;
        }

        detectSharpCurveAhead(playerRacer.segmentIndex);
        updateRacers(var0);
        RaceEffects.updateEffects(var0);
        RaceEffects.togglePopupHeight();
        if (!isRaceFinished && getRaceEventType(currentRaceIndex) != 10) {
            int lastKnownSegment = RaceEntity.lastKnownSegment;
            int lastKnownLateral = RaceEntity.lastKnownLateral;
            int lastKnownProgress = RaceEntity.lastKnownProgress;
            if (lastKnownLateral != playerRacer.lateralPosition || lastKnownProgress != playerRacer.segmentProgress) {
                int var5 = playerRacer.lateralPosition - lastKnownLateral;
                int var6 = playerRacer.segmentProgress - lastKnownProgress + (playerRacer.segmentIndex - lastKnownSegment << 10);
                playerRacer.correctPosition(lastKnownSegment, lastKnownLateral, lastKnownProgress, var5, var6);
            }

            km_a_96(var0);
            playerRacer.updateSteerLean();
        }

        if (!isRaceFinished) {
            sortRacePositions();
        }

        RaceEntity racerAtPosition = RaceEntity.getRacerAtPosition(playerRacer.racePosition - 1);
        boolean isSlipstreaming = playerRacer.isSlipstreaming;
        playerRacer.isSlipstreaming = false;
        if (racerAtPosition != null) {
            int var9;
            int var10 = Math.abs(var9 = playerRacer.lateralPosition - racerAtPosition.lateralPosition);
            int segmentDistance = RaceEntity.getSegmentDistance(racerAtPosition.segmentIndex, racerAtPosition.segmentProgress, playerRacer.segmentIndex, playerRacer.segmentProgress);
            int var12 = playerRacer.hitboxWidths[5];
            if (segmentDistance > 0 && segmentDistance < RaceEntity.slipstreamRange && var10 < var12) {
                playerRacer.isSlipstreaming = true;
                if (isSlipstreaming != playerRacer.isSlipstreaming) {
                    RaceEntity.slipstreamEffect.start(69, 0, 1000, -1);
                }

                RaceEntity.slipstreamEffect.update(frameDeltaFixed);
            }
        }

        km_ax_400();
        km_aG_326(var0);
    }

    private static void km_ax_400() {
        backgroundYawAccum = backgroundYawAccum + (previousCameraYaw - cameraYaw);
        int backgroundYawAccum2 = backgroundYawAccum;
        k_i_dZ = GameEngine.fixedToInt((backgroundYawAccum * 360 >> DeviceConfig.angleShift) % 360 * k_i_ec);
        k_i_dZ = k_i_dZ % k_i_eb;
        k_i_ef = GameEngine.fixedToInt(GameEngine.fixedMultiply(backgroundYawAccum, k_i_ek));
        k_i_ef = Math.max(0, Math.min(DeviceConfig.screenWidth - k_i_ej, k_i_ef));
        if (GameEngine.frameCounter % 5 == 0) {
            k_i_ei++;
        }

        if (k_i_ei == k_i_ej) {
            k_i_ei = 0;
        }

        k_i_eh = k_i_ef + k_i_ei;
        int backgroundPitchAccum2 = backgroundPitchAccum;
        int var2 = backgroundPitchAccum * 360 >> DeviceConfig.angleShift >> 1;
        k_i_ea = k_i_dY + (var2 >> 1);
        if (k_i_ef > 0) {
            while (k_i_ef > 0) {
                k_i_ef = k_i_ef - k_i_ej;
            }
        } else if (k_i_ef < -k_i_ej) {
            while (k_i_ef < -k_i_ej) {
                k_i_ef = k_i_ef + k_i_ej;
            }
        }

        if (k_i_eh > 0) {
            while (k_i_eh > 0) {
                k_i_eh = k_i_eh - k_i_ej;
            }
        } else if (k_i_eh < -k_i_ej) {
            while (k_i_eh < -k_i_ej) {
                k_i_eh = k_i_eh + k_i_ej;
            }
        }
    }

    private static void sortRacePositions() {
        for (int var0 = racers.length - 1; var0 > 0; var0--) {
            RaceEntity racer;
            if ((racer = racers[var0 - 1]).lap > lapCount) {
                return;
            }

            if (racers[var0].racePosition > racer.racePosition && racers[var0].getTrackDistanceTo(racer) > 0) {
                racers[var0].racePosition = var0 - 1;
                racers[var0 - 1].racePosition = var0;
                racer = racers[var0];
                racers[var0] = racers[var0 - 1];
                racers[var0 - 1] = racer;
            }
        }
    }

    static int milliToFixed(int var0) {
        return (var0 << DeviceConfig.fixedPointShift) / 1000;
    }

    static int kmhToFixedMetersPerSecond(int var0) {
        return (var0 << DeviceConfig.fixedPointShift) * 10 / 36;
    }

    static int lerpFixed(int var0, int var1, int var2) {
        return var0 + GameEngine.fixedMultiply(clamp(var2, 0, GameEngine.FIXED_ONE), var1 - var0);
    }

    private static int clamp(int var0, int var1, int var2) {
        int var3 = var1;
        int var4 = Math.max(var0, var3);
        int var5 = var2;
        return Math.min(var4, var5);
    }

    private static int convertToFixedPoint(int var0, int var1) {
        return convertFixedPointBits(var0, var1, DeviceConfig.fixedPointShift);
    }

    private static int convertFixedPointBits(int var0, int var1, int var2) {
        if (var2 > var1) {
            return var0 << var2 - var1;
        } else {
            return var2 < var1 ? var0 >> var1 - var2 : var0;
        }
    }

    private static void km_az_404() {
        k_i_bf = 0;
        k_i_bd = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][6];
        k_i_be = k_i_bd + eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][7];
        k_ai_S = new int[3];

        for (int var0 = 0; var0 < k_ai_S.length; var0++) {
            k_ai_S[var0] = milliToFixed(eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1 + var0]);
        }
    }

    private static void maybeUpdateEvent8(int var0) {
        RaceEntity playerRacer2 = playerRacer;
        int var2 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
        if (k_i_bf > k_ai_S[2] || playerRacer2.offRoadState == 2) {
            k_i_bf = k_ai_S[2];
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;
        } else if (var2 >= k_i_be + 2) {
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;
        } else if (var2 >= k_i_be && var2 < k_i_be + 2 && playerRacer2.speed == 0) {
            isRaceFinished = true;
            isEventSuccess = true;

            for (int var3 = 0; var3 < k_ai_S.length; var3++) {
                if (k_i_bf <= k_ai_S[var3]) {
                    playerRacer2.racePosition = var3;
                    return;
                }
            }
        } else {
            k_i_bf += var0;
        }
    }

    private static void km_aA_313() {
        k_i_bi = 0;
        k_i_bg = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][6];
        k_i_bh = k_i_bg + eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][7];
        k_ai_T = new int[3];

        for (int var0 = 0; var0 < k_ai_T.length; var0++) {
            k_ai_T[var0] = milliToFixed(eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1 + var0]);
        }
    }

    private static void km_as_391(int var0) {
        RaceEntity playerRacer2 = playerRacer;
        int var2 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
        if ((playerRacer2.offRoadState == 0 || playerRacer2.offRoadState == 3) && !playerRacer2.isInHitState) {
            if (k_i_bi > k_ai_T[2]) {
                k_i_bi = k_ai_T[2];
                isRaceFinished = true;
                isEventSuccess = false;
                playerRacer2.racePosition = 3;
            } else if (var2 >= k_i_bh) {
                isRaceFinished = true;
                isEventSuccess = true;

                for (int var3 = 0; var3 < k_ai_T.length; var3++) {
                    if (k_i_bi <= k_ai_T[var3]) {
                        playerRacer2.racePosition = var3;
                        return;
                    }
                }
            } else {
                k_i_bi += var0;
            }
        } else {
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;
        }
    }

    private static void km_aB_315() {
        timeAttackTime = 0;
        timeAttackZoneStart = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][6];
        timeAttackZoneEnd = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][7];
        if (timeAttackZoneStart == -1) {
            timeAttackZoneStart = segmentCount - 1;
        }

        if (timeAttackZoneEnd == -1) {
            timeAttackZoneEnd = segmentCount;
        }

        timeAttackZoneEnd = timeAttackZoneEnd + timeAttackZoneStart + 1;
        timeAttackMedalTimes = new int[3];

        for (int var0 = 0; var0 < timeAttackMedalTimes.length; var0++) {
            timeAttackMedalTimes[var0] = k_ai_d[menuSelections[12] * 3 + var0];
        }

        if (timeAttackMedalTimes[0] == 0) {
            hasNoRecordYet = true;
        } else {
            hasNoRecordYet = false;
            k_i_ag = timeAttackMedalTimes[0];
        }
    }

    private static void insertTimeAttackRecord(int var0, int var1) {
        if (k_ai_d[menuSelections[12] * 3] == 0) {
            for (int var2 = 0; var2 < 3; var2++) {
                k_ai_d[menuSelections[12] * 3 + var2] = var1;
            }
        } else {
            int var3 = 2;

            for (int var4 = 0; var4 < 2 - var0; var4++) {
                k_ai_d[menuSelections[12] * 3 + var3] = k_ai_d[menuSelections[12] * 3 + var3 - 1];
                var3--;
            }

            k_ai_d[menuSelections[12] * 3 + var3] = var1;
        }
    }

    private static void km_at_393(int var0) {
        RaceEntity playerRacer2 = playerRacer;
        int var2 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
        if (hasNoRecordYet) {
            k_i_ag = timeAttackTime;
        }

        if (var2 >= timeAttackZoneEnd) {
            isRaceFinished = true;
            isEventSuccess = timeAttackTime <= timeAttackMedalTimes[2];
            if (isEventSuccess) {
                for (int var3 = 0; var3 < timeAttackMedalTimes.length; var3++) {
                    if (timeAttackTime <= timeAttackMedalTimes[var3]) {
                        playerRacer2.racePosition = var3;
                        insertTimeAttackRecord(var3, timeAttackTime);
                        saveTimeAttackRecords();
                        break;
                    }
                }
            }

            if (hasNoRecordYet) {
                isEventSuccess = true;
                playerRacer2.racePosition = 0;
                insertTimeAttackRecord(0, timeAttackTime);
                saveTimeAttackRecords();
                return;
            }
        } else {
            timeAttackTime += var0;
        }
    }

    private static void km_aC_317() {
        driftScore = 0;
        driftZoneStart = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][6];
        driftZoneEnd = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][7];
        if (driftZoneStart == -1) {
            driftZoneStart = segmentCount - 1;
        }

        if (driftZoneEnd == -1) {
            driftZoneEnd = segmentCount;
        }

        driftZoneEnd = driftZoneEnd + driftZoneStart + 1;
        driftMedalScores = new int[3];

        for (int var0 = 0; var0 < driftMedalScores.length; var0++) {
            driftMedalScores[var0] = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1 + var0];
        }
    }

    private static void updateDriftContest(int var0) {
        RaceEntity playerRacer2 = playerRacer;
        int var2;
        if ((var2 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount) >= driftZoneEnd) {
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;

            for (int var3 = 0; var3 < driftMedalScores.length; var3++) {
                if (driftScore >= driftMedalScores[var3]) {
                    playerRacer2.racePosition = var3;
                    isEventSuccess = true;
                    return;
                }
            }
        } else if (playerRacer2.driftDirection != 0 && playerRacer2.speed != 0) {
            driftScore += var0 / 10;
        }
    }

    private static void km_aD_319() {
        km_m_668(0, randomStopTime());
        isStopAndGoPenaltyActive = false;
        stopAndGoViolationCount = 0;
        stopAndGoTime = 0;
        stopAndGoBestScore = k_ai_e[menuSelections[12]];
        if (stopAndGoBestScore == 0) {
            hasNoRecordYet = true;
        } else {
            k_i_ag = stopAndGoBestScore;
            hasNoRecordYet = false;
        }
    }

    private static int randomStopTime() {
        return milliToFixed(GameEngine.randomRange(8, 12) * 1000);
    }

    private static void km_m_668(int var0, int var1) {
        stopAndGoLightFrame = var0;
        stopAndGoPhaseTimer = var1;
    }

    private static void km_av_397(int var0) {
        RaceEntity playerRacer2 = playerRacer;
        if (hasNoRecordYet) {
            k_i_ag = stopAndGoTime;
        }

        if (playerRacer2.lap > lapCount) {
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;
            if (stopAndGoTime <= stopAndGoBestScore || hasNoRecordYet) {
                isEventSuccess = true;
                playerRacer2.racePosition = 0;
                k_ai_e[menuSelections[12]] = stopAndGoTime;
                saveModeRecords();
                return;
            }
        } else {
            stopAndGoPhaseTimer -= var0;
            switch (stopAndGoLightFrame) {
                case 0:
                    if (stopAndGoPhaseTimer <= 0) {
                        km_m_668(1, stopAndGoPhaseTime1);
                    }
                    break;
                case 1:
                    if (stopAndGoPhaseTimer <= 0) {
                        km_m_668(2, stopAndGoPhaseTime2);
                    }
                    break;
                case 2:
                    if (playerRacer2.speed != 0 && !isStopAndGoPenaltyActive) {
                        isStopAndGoPenaltyActive = true;
                        stopAndGoTime = stopAndGoTime + STOP_AND_GO_PENALTY_TIME;
                        stopAndGoViolationCount++;
                        playerRacer2.applyHit(16384, playerRacer2.speed, null);
                        km_m_668(2, STOP_AND_GO_PENALTY_COOLDOWN);
                    }

                    if (stopAndGoPhaseTimer <= 0) {
                        if (!isStopAndGoPenaltyActive) {
                            playerRacer.heldItem = 2;
                            playerRacer.itemUsesLeft = 1;
                        }

                        isStopAndGoPenaltyActive = false;
                        km_m_668(0, stopAndGoPhaseTime2);
                    }
            }

            stopAndGoTime += var0;
        }
    }

    private static void km_aE_321() {
        lastButNotLeastScore = 0;
        lastButNotLeastTickMs = System.currentTimeMillis();
        lastButNotLeastBestScore = k_ai_f[menuSelections[12]];
        if (lastButNotLeastBestScore == 0) {
            hasNoRecordYet = true;
        } else {
            hasNoRecordYet = false;
        }
    }

    private static void km_aF_323() {
        if (playerRacer.lap > lapCount) {
            isRaceFinished = true;
            if (hasNoRecordYet) {
                lastButNotLeastBestScore = lastButNotLeastScore;
            }

            if (playerRacer.racePosition == 0) {
                if (lastButNotLeastScore > k_ai_f[menuSelections[12]]) {
                    k_ai_f[menuSelections[12]] = lastButNotLeastScore;
                    saveModeRecords();
                }

                isEventSuccess = true;
            } else {
                isEventSuccess = false;
            }
        } else if (System.currentTimeMillis() - lastButNotLeastTickMs > 1000L && playerRacer.lap != 0) {
            lastButNotLeastTickMs = System.currentTimeMillis();
            lastButNotLeastScore = lastButNotLeastScore + LAST_BUT_NOT_LEAST_POINTS_BY_POSITION[playerRacer.racePosition];
        }
    }

    private static void km_aG_325() {
        selectedEventCategory = 6;
        initRaceList();
        raceTrackSlot[currentRaceIndex] = 0;
        raceTrackIndex[currentRaceIndex] = 0;
        raceVariantIndex[currentRaceIndex] = (byte)selectedEventCategory;
        raceModeNames[currentRaceIndex] = GameEngine.getString(157);
        raceModeHints[currentRaceIndex] = GameEngine.getString(177 + getRaceEventType(currentRaceIndex));
        isTutorialRace = true;
        raceThumbnailFrame[currentRaceIndex] = (byte)getTrackThumbFrame(0);
        raceSecondaryImageFrame[currentRaceIndex] = (byte)getTrackSecondaryFrame(0);
        raceEventType[currentRaceIndex] = (byte)eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][0];
        raceTrackNames[currentRaceIndex] = GameEngine.getString(59);
        k_i_U = 0;
        k_i_A = k_i_U;
        k_str_f = GameEngine.getString(getDriverNameTextId(k_i_U));
        GameEngine.getString(174);
        tutorialStep = 0;
        isFireHeldAtStart = 0;
        tutorialRingBase = 0;
        k_str_g = GameEngine.getString(263 + GameEngine.randomRange(0, 7));
    }

    private static void km_aw_399(int var0) {
        if (tutorialStep <= 9) {
            if (isFireHeldAtStart > 0) {
                isFireHeldAtStart -= var0 << 8;
                if (isFireHeldAtStart < 0) {
                    tutorialStep++;
                    isFireHeldAtStart = 0;
                    tutorialRingBase = playerRacer.ringCount = 0;
                }
            } else {
                int var1;
                if ((var1 = GameEngine.getJustPressedKey()) != 17 && !km_F_22()) {
                    switch (tutorialStep) {
                        case 0:
                            if (var1 == 10 || var1 == 3 || km_b_408()) {
                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                return;
                            }
                            break;
                        case 1:
                            if (var1 == 12 || var1 == 4 || km_e_570()) {
                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                return;
                            }
                            break;
                        case 2:
                            if (playerRacer.speed == 0) {
                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                return;
                            }
                            break;
                        case 3:
                            if (var1 == 6 || km_a_88()) {
                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                return;
                            }
                            break;
                        case 4:
                            if (playerRacer.itemRouletteTimer > 0) {
                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                return;
                            }
                            break;
                        case 5:
                        case 6:
                            if (isFireHeldAtStart == 0) {
                                playerRacer.trailingItemKind = 4;
                                playerRacer.trailingItemCount = 1;
                                return;
                            }
                            break;
                        case 7:
                            playerRacer.km_b_455(false);
                            if (playerRacer.ringCount - tutorialRingBase >= 10) {
                                isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                            }
                        case 8:
                        case 9:
                    }
                } else {
                    km_a_105(4, 17);
                    pushOrRewindToState(4);
                }
            }
        }
    }

    private static void km_aH_327() {
        if (tutorialStep <= 9 && (gameState == 42 || gameState == 41) && (gameState != 41 || isFireHeldAtStart == -1)) {
            GameEngine.setTranslucentFillColor(-1157627904);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, KIfc_u.k_i_a, 105);
            if (isFireHeldAtStart > 0 && tutorialStep < 9) {
                k_aok_a[1].setCurrentPalette(2);
                if (isFireHeldAtStart % 3 >= 1) {
                    AnimatedSprite sprite = k_aok_a[1];
                    Graphics graphics = GameEngine.graphics;
                    String string = GameEngine.getString(80);
                    int var3 = KIfc_u.k_i_b;
                    String text = string;
                    Graphics g = graphics;
                    sprite.drawString(g, text, var3, 102, 33, true);
                }
            } else if (gameState == 41 && isFireHeldAtStart == -1) {
                k_aok_a[1].setCurrentPalette(1);
                short[] shorts = k_aok_a[1].wrapText(GameEngine.getString(79), KIfc_u.k_i_d);
                AnimatedSprite sprite2 = k_aok_a[1];
                Graphics graphics2 = GameEngine.graphics;
                String string2 = GameEngine.getString(79);
                int var10 = KIfc_u.k_i_c;
                short[] shorts2 = shorts;
                String text2 = string2;
                Graphics g2 = graphics2;
                sprite2.drawWrappedText(g2, text2, shorts2, var10, 5, 0, -1, 17, -1);
                sprite2 = k_aok_a[1];
                graphics2 = GameEngine.graphics;
                string2 = GameEngine.getString(50);
                int var14 = KIfc_u.k_i_b;
                String text3 = string2;
                Graphics g3 = graphics2;
                sprite2.drawString(g3, text3, var14, 102, 33, true);
                if (GameEngine.getJustPressedKey() == 17 || km_F_22()) {
                    km_a_105(4, 17);
                    pushOrRewindToState(4);
                }
            }

            if (gameState == 42) {
                if (tutorialStep >= 0 && tutorialStep <= 3 || tutorialStep == 5 || tutorialStep == 6) {
                    boolean var17 = false;
                    boolean var18 = false;
                    km_h_615(3000);
                    int var19;
                    int var20 = (var19 = menuSprites[75].getFrameWidth(1)) >> 2;
                    int var21 = DeviceConfig.screenWidth - var19 - (var19 >> 2);
                    int var22 = menuSprites[75].getFrameHeight(1);
                    int var23 = (DeviceConfig.screenHeight >> 1) - var22 / 2;
                    int var24 = menuSprites[75].getFrameHeight(4);
                    int var25 = DeviceConfig.screenHeight - var24 - menuSprites[74].getFrameHeight(3) + 0;
                    switch (tutorialStep) {
                        case 0:
                            if (km_m_663() && !km_b_408()) {
                                AnimatedSprite sprite3 = menuSprites[75];
                                int var27 = var23;
                                int var28 = var20;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite3.drawFrame(graphics3, 1, var28, var27, 0, 0, 0);
                                break;
                            }

                            AnimatedSprite sprite4 = menuSprites[75];
                            int var31 = var23;
                            int var32 = var20;
                            Graphics graphics4 = GameEngine.graphics;
                            sprite4.drawFrame(graphics4, 0, var32, var31, 0, 0, 0);
                            break;
                        case 1:
                            if (km_m_663() && !km_e_570()) {
                                AnimatedSprite sprite5 = menuSprites[75];
                                int var35 = var23;
                                int var36 = var21;
                                Graphics graphics5 = GameEngine.graphics;
                                sprite5.drawFrame(graphics5, 3, var36, var35, 0, 0, 0);
                            } else {
                                AnimatedSprite sprite6 = menuSprites[75];
                                int var39 = var23;
                                int var40 = var21;
                                Graphics graphics6 = GameEngine.graphics;
                                sprite6.drawFrame(graphics6, 2, var40, var39, 0, 0, 0);
                            }
                        case 2:
                        default:
                            break;
                        case 3:
                            if (km_m_663() && !km_a_88()) {
                                AnimatedSprite sprite7 = menuSprites[75];
                                int var43 = var25;
                                Graphics graphics7 = GameEngine.graphics;
                                sprite7.drawFrame(graphics7, 5, 15, var43, 0, 0, 0);
                            } else {
                                AnimatedSprite sprite8 = menuSprites[75];
                                int var46 = var25;
                                Graphics graphics8 = GameEngine.graphics;
                                sprite8.drawFrame(graphics8, 4, 15, var46, 0, 0, 0);
                            }
                    }
                }

                if (tutorialStep == 4) {
                    RaceEffects.sharedAnimatorA.draw(20, 70, 2048, 0);
                } else if (tutorialStep == 7) {
                    km_bl_497();
                    RaceEffects.sharedAnimatorB.draw(20, 50, 2048, 0);
                    k_aok_a[1].setCurrentPalette(2);
                    if (playerRacer.ringCount - tutorialRingBase < 10) {
                        AnimatedSprite sprite9 = k_aok_a[1];
                        String text4 = "X" + (playerRacer.ringCount - tutorialRingBase);
                        Graphics graphics9 = GameEngine.graphics;
                        sprite9.drawString(graphics9, text4, 370, 102, 33, true);
                    }
                } else if (tutorialStep == 5 || tutorialStep == 6) {
                    AnimatedSprite sprite10 = menuSprites[28];
                    Graphics graphics10 = GameEngine.graphics;
                    sprite10.drawFrame(graphics10, 18, 20, 15, 0, 0, 0);
                    sprite10 = menuSprites[28];
                    Graphics graphics11 = GameEngine.graphics;
                    sprite10.drawFrame(graphics11, 3, 20, 15, 0, 0, 0);
                } else if (tutorialStep == 8) {
                    AnimatedSprite sprite11 = menuSprites[11];
                    Graphics graphics12 = GameEngine.graphics;
                    sprite11.drawFrame(graphics12, 8, 20, 70, 0, 0, 0);
                }

                k_aok_a[1].setCurrentPalette(1);
                short[] shorts3 = k_aok_a[1].wrapText(GameEngine.getString(69 + tutorialStep), KIfc_u.k_i_d);
                AnimatedSprite sprite12 = k_aok_a[1];
                Graphics graphics13 = GameEngine.graphics;
                String string3 = GameEngine.getString(69 + tutorialStep);
                int var60 = KIfc_u.k_i_c;
                short[] shorts4 = shorts3;
                String text5 = string3;
                Graphics g4 = graphics13;
                sprite12.drawWrappedText(g4, text5, shorts4, var60, 5, 0, -1, 17, -1);
            }
        }
    }

    private static void km_aI_329() {
        maybeEventTimerEvent9 = 0;
        eventZoneStartEvent9 = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][6];
        eventZoneEndEvent9 = eventZoneStartEvent9 + eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][7];
        medalTimesEvent9 = new int[3];

        for (int var0 = 0; var0 < medalTimesEvent9.length; var0++) {
            medalTimesEvent9[var0] = milliToFixed(eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1 + var0]);
        }
    }

    private static void maybeUpdateEvent7(int var0) {
        RaceEntity playerRacer2 = playerRacer;
        int var2 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
        if ((playerRacer2.offRoadState == 0 || playerRacer2.offRoadState == 3) && !playerRacer2.isInHitState) {
            if (maybeEventTimerEvent9 > medalTimesEvent9[2]) {
                maybeEventTimerEvent9 = medalTimesEvent9[2];
                isRaceFinished = true;
                isEventSuccess = false;
                playerRacer2.racePosition = 3;
            } else if (var2 >= eventZoneEndEvent9) {
                isRaceFinished = true;
                isEventSuccess = true;

                for (int var3 = 0; var3 < medalTimesEvent9.length; var3++) {
                    if (maybeEventTimerEvent9 <= medalTimesEvent9[var3]) {
                        playerRacer2.racePosition = var3;
                        return;
                    }
                }
            } else {
                maybeEventTimerEvent9 += var0;
            }
        } else {
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;
        }
    }

    private static void km_aJ_331() {
        eventTimerEvent10 = 0;
        eventPhaseTimerEvent10 = 0;
        eventCounterEvent10 = 0;
        medalTimesEvent10 = new int[3];

        for (int var0 = 0; var0 < medalTimesEvent10.length; var0++) {
            medalTimesEvent10[var0] = milliToFixed(eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1 + var0]);
        }

        eventStateEvent10 = 0;
    }

    private static void km_ay_403(int var0) {
        RaceEntity playerRacer2 = playerRacer;
        if (eventTimerEvent10 > medalTimesEvent10[2]) {
            k_i_bf = medalTimesEvent10[2];
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;
        } else if (eventStateEvent10 == 2) {
            isRaceFinished = true;
            isEventSuccess = false;
            playerRacer2.racePosition = 3;
        } else if (eventStateEvent10 == 3) {
            eventPhaseTimerEvent10 = LAST_EVENT10_CONTINUE_TIME;
            isRaceFinished = true;
            isEventSuccess = true;

            for (int var2 = 0; var2 < medalTimesEvent10.length; var2++) {
                if (eventTimerEvent10 <= medalTimesEvent10[var2]) {
                    playerRacer2.racePosition = var2;
                    return;
                }
            }
        } else {
            eventTimerEvent10 += var0;
        }
    }

    private static void km_aK_333() {
        eventZoneStartEvent11 = eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][6];
        eventZoneEndEvent11 = eventZoneStartEvent11 + eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][7];
    }

    private static void km_aL_335() {
        RaceEntity playerRacer2 = playerRacer;
        int var1;
        if ((var1 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount) >= eventZoneEndEvent11) {
            isRaceFinished = true;
            isEventSuccess = playerRacer.racePosition == 0;
        }
    }

    private static void km_aM_337() {
        unlockedDriverFlags = 63;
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

        km_aB_316(0);
        km_aC_318(0);
    }

    private static void km_n_676(int var0, int var1) {
        if (!isCupCompleted(var0, var1)) {
            if (var1 == 0) {
                if (!isCupCompleted(var0, 1)) {
                    switch (var0) {
                        case 0:
                            km_aC_318(3);
                            km_aC_318(4);
                            km_aC_318(5);
                            newlyUnlockedTracks = new int[]{3, 4, 5};
                            km_r_703(1, 0);
                            km_p_690(1, 0);
                            km_r_703(1, 1);
                            km_p_690(1, 1);
                            break;
                        case 1:
                            km_aC_318(6);
                            newlyUnlockedTracks = new int[]{6};
                            km_r_703(2, 0);
                            km_p_690(2, 0);
                            km_r_703(2, 1);
                            km_p_690(2, 1);
                            break;
                        case 2:
                            km_r_703(3, 0);
                            km_p_690(3, 0);
                            km_r_703(3, 1);
                            km_p_690(3, 1);
                            km_aC_318(7);
                            newlyUnlockedTracks = new int[]{7};
                        case 3:
                    }
                }

                if (hasGoldInAllCups(0)) {
                    km_aB_316(6);
                    newlyUnlockedDrivers = new int[]{6};
                }
            } else if (var1 == 1) {
                if (!isCupCompleted(var0, 0)) {
                    switch (var0) {
                        case 0:
                            km_aC_318(3);
                            km_aC_318(4);
                            km_aC_318(5);
                            newlyUnlockedTracks = new int[]{3, 4, 5};
                            km_r_703(1, 0);
                            km_p_690(1, 0);
                            km_r_703(1, 1);
                            km_p_690(1, 1);
                            break;
                        case 1:
                            km_aC_318(6);
                            newlyUnlockedTracks = new int[]{6};
                            km_r_703(2, 0);
                            km_p_690(2, 0);
                            km_r_703(2, 1);
                            km_p_690(2, 1);
                            break;
                        case 2:
                            km_r_703(3, 0);
                            km_p_690(3, 0);
                            km_r_703(3, 1);
                            km_p_690(3, 1);
                            km_aC_318(7);
                            newlyUnlockedTracks = new int[]{7};
                        case 3:
                    }
                }

                if (hasGoldInAllCups(1)) {
                    km_aA_314(2);
                    km_az_405(2);
                    km_aD_320(2);
                    km_aB_316(7);
                    newlyUnlockedDrivers = new int[]{7};
                }
            } else if (var1 == 2 && hasGoldInAllCups(2)) {
                km_aB_316(8);
                km_aB_316(9);
                newlyUnlockedDrivers = new int[]{8, 9};
                k_z_v = true;
            }

            markCupCompleted(var0, var1);
            saveGameData();
        }
    }

    private static void markCupCompleted(int var0, int var1) {
        completedCupFlags = completedCupFlags | 1 << var1 * k_ai_w.length + var0;
    }

    private static boolean isCupCompleted(int var0, int var1) {
        return (completedCupFlags & 1 << var1 * k_ai_w.length + var0) != 0;
    }

    private static void km_p_690(int var0, int var1) {
        newCupFlags = newCupFlags | 1 << var0 + var1 * k_ai_w.length;
    }

    private static void km_az_405(int var0) {
        for (int var1 = 0; var1 < k_ai_w.length; var1++) {
            km_p_690(var1, var0);
        }
    }

    private static boolean km_d_555(int var0, int var1) {
        return (newCupFlags & 1 << var0 + var1 * k_ai_w.length) != 0;
    }

    private static void clearCupNew(int var0, int var1) {
        newCupFlags = newCupFlags & ~(1 << var0 + var1 * k_ai_w.length);
    }

    private static void km_r_703(int var0, int var1) {
        unlockedCupFlags = unlockedCupFlags | 1 << var0 + var1 * k_ai_w.length;
    }

    private static void km_aA_314(int var0) {
        for (int var1 = 0; var1 < k_ai_w.length; var1++) {
            km_r_703(var1, var0);
        }
    }

    private static void km_aN_339() {
        unlockedCupFlags |= -1;
    }

    private static boolean km_e_576(int var0, int var1) {
        return (unlockedCupFlags & 1 << var0 + var1 * k_ai_w.length) != 0;
    }

    private static void km_aB_316(int var0) {
        unlockedDriverFlags |= 1 << var0;
    }

    private static void km_aO_341() {
        for (int i = 0; i < getDriverCount(); i++) {
            km_aB_316(i);
        }
    }

    private static void setCupMedal(int var0, int var1, int var2) {
        cupMedalFlags[var0] = cupMedalFlags[var0] | 1 << var1 * 3 + var2;
    }

    private static boolean hasCupMedal(int var0, int var1, int var2) {
        return (cupMedalFlags[var0] & 1 << var1 * 3 + var2) != 0;
    }

    private static boolean hasGoldInAllCups(int var0) {
        for (int var1 = 0; var1 < cupMedalFlags.length; var1++) {
            if (!hasCupMedal(var1, var0, 0)) {
                return false;
            }
        }

        return true;
    }

    private static boolean km_l_658(int var0) {
        return (unlockedDriverFlags & 1 << var0) != 0;
    }

    private static void km_aC_318(int var0) {
        unlockedTrackFlags |= 1 << var0;
    }

    private static void km_aP_343() {
        for (int i = 0; i < getTrackCount(); i++) {
            km_aC_318(i);
        }
    }

    private static boolean km_m_666(int var0) {
        return (unlockedTrackFlags & 1 << var0) != 0;
    }

    private static void km_aD_320(int var0) {
        unlockedClassFlags |= 1 << var0;
    }

    private static void km_aQ_344() {
        for (int i = 0; i < maybeGetClassOrCupFlagCount(); i++) {
            km_aD_320(i);
        }
    }

    private static boolean km_n_674(int var0) {
        return (unlockedClassFlags & 1 << var0) != 0;
    }

    private static void initRaceList() {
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

    private static boolean isLastRace() {
        return currentRaceIndex == raceCount - 1;
    }

    private static int getRaceTrackSlot(int var0) {
        return raceTrackSlot[var0];
    }

    static int getRaceTrackIndex(int var0) {
        return raceTrackIndex[var0];
    }

    private static String getRaceTrackName(int var0) {
        return raceTrackNames[var0];
    }

    private static int getRaceThumbnailFrame(int var0) {
        return raceThumbnailFrame[var0];
    }

    static int getRaceVariantIndex(int var0) {
        return raceVariantIndex[var0];
    }

    static int getRaceEventType(int var0) {
        return raceEventType[var0];
    }

    private static void setAllAiPaceModes(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            racers[var1].aiPaceMode = var0;
        }
    }

    private static void updateAiPaceModes() {
        int var0 = playerRacer.lap - 1 < 0 ? 0 : (playerRacer.lap - 1) * segmentCount + playerRacer.segmentIndex;
        int var1 = k_i_ev;
        if (var0 <= 20) {
            k_i_ev = 0;
        } else if (var0 <= totalSegments * 1 / 3) {
            k_i_ev = 1;
        } else if (var0 <= totalSegments * 2 / 3) {
            k_i_ev = 2;
        } else {
            k_i_ev = 3;
        }

        if (k_i_ev != var1) {
            k_j_b = -1L;
        }

        if (k_i_ev != 0) {
            for (int var2 = 0; var2 < racers.length - 1; var2++) {
                RaceEntity racer;
                if ((racer = racers[var2]) != playerRacer) {
                    if (racer.aiPaceMode == 2 && racer.racePosition > playerRacer.racePosition) {
                        racer.aiPaceMode = 4;
                    }

                    if (racer.aiPaceMode == 3 && racer.racePosition < playerRacer.racePosition) {
                        racer.aiPaceMode = 4;
                    }
                }
            }
        }

        switch (k_i_ev) {
            case 0:
                if (k_j_b < 0L) {
                    k_j_b = GameEngine.totalElapsedMs;
                    k_i_ew = playerRacer.racePosition;
                    setAllAiPaceModes(1);
                    return;
                }

                if (GameEngine.totalElapsedMs - k_j_b > 3500L) {
                    k_i_ew = playerRacer.racePosition;
                    k_j_b = GameEngine.totalElapsedMs;
                    return;
                }

                return;
            case 1:
                if (k_j_b >= 0L) {
                    if (GameEngine.totalElapsedMs - k_j_b <= 3500L) {
                        return;
                    }

                    if (playerRacer.racePosition >= k_i_ew && playerRacer.racePosition != 0) {
                        if (playerRacer.racePosition > k_i_ew || playerRacer.racePosition == racers.length - 1) {
                            assignSlowDownToRacerAhead();
                        }
                    } else {
                        assignCatchUpToRacerBehind();
                    }

                    k_i_ew = playerRacer.racePosition;
                    k_j_b = GameEngine.totalElapsedMs;
                    return;
                }

                k_i_ew = playerRacer.racePosition;
                k_j_b = GameEngine.totalElapsedMs;
                break;
            case 2:
                if (k_j_b < 0L) {
                    k_j_b = GameEngine.totalElapsedMs;
                    k_i_ew = playerRacer.racePosition;
                    return;
                }

                if (GameEngine.totalElapsedMs - k_j_b <= 2500L) {
                    return;
                }

                if (playerRacer.racePosition >= k_i_ew && playerRacer.racePosition != 0) {
                    assignSlowDownToRacerAhead();
                } else {
                    assignCatchUpToRacerBehind();
                }

                k_i_ew = playerRacer.racePosition;
                k_j_b = GameEngine.totalElapsedMs;
                return;
            case 3:
                if (k_j_b < 0L) {
                    k_j_b = GameEngine.totalElapsedMs;
                    k_i_ew = playerRacer.racePosition;
                    return;
                }

                if (GameEngine.totalElapsedMs - k_j_b <= 1500L) {
                    return;
                }

                if (playerRacer.racePosition == racers.length - 1) {
                    assignSlowDownToRacerAhead();
                    return;
                }
                break;
            default:
                return;
        }

        setAllAiPaceModes(4);
    }

    private static void assignCatchUpToRacerBehind() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankBehind());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankBehind())
        ) {
            if (racer.aiPaceMode != 3 && racer.getTrackDistanceTo(playerRacer) <= -8192) {
                racer.aiPaceMode = 3;
                return;
            }
        }
    }

    private static void assignSlowDownToRacerAhead() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankAhead());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankAhead())
        ) {
            if (racer.aiPaceMode != 2 && racer.getTrackDistanceTo(playerRacer) >= 8192) {
                racer.aiPaceMode = 2;
                return;
            }
        }
    }

    private static void initAiDifficulty() {
        k_i_ev = 0;
        k_i_ew = -1;
        k_j_b = -1L;
        aiDifficultyPercent = 50 + (menuSelections[18] - 1) * 25;
        int var0 = GameEngine.FIXED_ONE * aiDifficultyPercent / 100;
        stopAndGoPhaseTime2 = lerpFixed(RaceEntity.AI_SLOW_MIN_SPEED_EASY, RaceEntity.AI_SLOW_MIN_SPEED_HARD, var0);
        STOP_AND_GO_PENALTY_COOLDOWN = lerpFixed(RaceEntity.AI_FAST_MIN_SPEED_EASY, RaceEntity.AI_FAST_MIN_SPEED_HARD, var0);
        STOP_AND_GO_PENALTY_TIME = lerpFixed(RaceEntity.AI_CATCH_UP_MIN_SPEED_EASY, RaceEntity.AI_CATCH_UP_MIN_SPEED_HARD, var0);
        setAllAiPaceModes(1);
    }

    private static boolean km_v_723() {
        km_bX_485();
        if (GameEngine.isKeyJustReleased(k_ai_ad[k_i_ca])) {
            k_i_ca++;
        } else if (GameEngine.getJustReleasedKey() != -1) {
            k_i_ca = 0;
        }

        if (GameEngine.isKeyJustReleased(17)) {
            km_I_33();
        }

        if (k_z_W) {
            k_i_ca = 0;
            isInstantFinishArmed = false;
            isInstantFinishLocked = false;
            areCheatsEnabled = !areCheatsEnabled;
            k_z_W = !k_z_W;
            k_z_ap = true;
            km_aO_341();
            km_aQ_344();
            km_aP_343();
            km_aN_339();
            return true;
        }

        if (k_i_ca == k_ai_ad.length) {
            k_i_ca = 0;
            areCheatsEnabled = !areCheatsEnabled;
            isInstantFinishArmed = false;
            isInstantFinishLocked = false;
            if (areCheatsEnabled) {
                km_aO_341();
                km_aQ_344();
                km_aP_343();
                km_aN_339();
            }

            return true;
        } else {
            return false;
        }
    }

    private static boolean km_w_728() {
        if (km_b_426(0, 0, 60, 60)) {
            k_i_dm++;
            if (k_z_X) {
                System.out.println("cheatUnlock_count::" + k_i_dm);
            }
        }

        if (km_b_426(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight) && !km_c_527(0, 0, 60, 60)) {
            k_i_dm = 0;
        }

        if (k_i_dm >= 5) {
            playerRacer.lap = lapCount;
            switch (getRaceEventType(currentRaceIndex)) {
                case 0:
                case 1:
                case 3:
                case 7:
                case 8:
                case 9:
                case 10:
                    isEventSuccess = playerRacer.racePosition < 3;
                    break;
                case 2:
                case 11:
                    isEventSuccess = playerRacer.racePosition == 0;
                case 4:
                case 5:
                case 6:
            }

            isRaceFinished = true;
            km_av_396();
            isInstantFinishArmed = false;
            k_i_dm = 0;
            return true;
        } else {
            return false;
        }
    }

    private static boolean km_o_682(int var0) {
        if (areCheatsEnabled) {
            if (var0 == 5) {
                var0 = 11;
            } else if (var0 == 1) {
                var0 = 8;
            } else if (var0 == 2) {
                var0 = 14;
            } else if (var0 == 3) {
                var0 = 10;
            } else if (var0 == 4) {
                var0 = 12;
            }

            if (!isInstantFinishLocked && var0 == 17) {
                isInstantFinishArmed = !isInstantFinishArmed;
            } else {
                if (k_z_s && var0 == 16) {
                    k_i_Q = k_i_P;
                    k_z_t = k_i_Q == 0;
                    km_a_105(4, 38);
                    pushOrRewindToState(4);
                    return true;
                }

                if (isInstantFinishArmed && var0 >= 7 && var0 <= 15) {
                    playerRacer.lap = lapCount;
                    switch (getRaceEventType(currentRaceIndex)) {
                        case 0:
                        case 1:
                        case 3:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                            isEventSuccess = playerRacer.racePosition < 3;
                            break;
                        case 2:
                        case 11:
                            isEventSuccess = playerRacer.racePosition == 0;
                        case 4:
                        case 5:
                        case 6:
                    }

                    isRaceFinished = true;
                    km_av_396();
                    isInstantFinishArmed = false;
                    return true;
                }
            }
        }

        return false;
    }

    private static int getIntroKeySegment(int var0) {
        return introCameraPaths[introPathIndex][var0 * 4 + 0];
    }

    private static int getIntroKeyHeight(int var0) {
        return introCameraPaths[introPathIndex][var0 * 4 + 1];
    }

    private static int getIntroKeyYaw(int var0) {
        return introCameraPaths[introPathIndex][var0 * 4 + 2] * GameEngine.ANGLE_FULL_CIRCLE / 360;
    }

    private static int getIntroKeySpeed(int var0) {
        return introCameraPaths[introPathIndex][var0 * 4 + 3] * GameEngine.ANGLE_FULL_CIRCLE / 360;
    }

    private static void km_aW_350() {
        km_aF_324(0);
    }

    private static void km_aF_324(int var0) {
        if (introCameraPaths != null) {
            km_bd_489();
            introPathIndex = var0;
            introKeyframe = 0;
            cameraSegment = getIntroKeySegment(introKeyframe);
            cameraYaw = getIntroKeyYaw(introKeyframe);
            previousCameraYaw = cameraYaw;
            cameraLateral = 0;
            cameraHeight = getIntroKeyHeight(introKeyframe);
            appliedCameraHeight = cameraHeight;
        }
    }

    private static boolean km_p_689(int var0) {
        if (introCameraPaths != null) {
            int var1 = introCameraPaths[introPathIndex].length / 4 - 1;
            if (introKeyframe < var1) {
                int introKeySegment = getIntroKeySegment(introKeyframe + 1) - getIntroKeySegment(introKeyframe) << 10;
                int introKeyYaw = getIntroKeyYaw(introKeyframe + 1) - getIntroKeyYaw(introKeyframe);
                int introKeyHeight = getIntroKeyHeight(introKeyframe + 1) - getIntroKeyHeight(introKeyframe);
                int introKeySpeed = getIntroKeySpeed(introKeyframe + 1) - getIntroKeySpeed(introKeyframe);
                int var6 = cameraProgress + (cameraSegment - getIntroKeySegment(introKeyframe) << 10);
                int introKeySpeed2 = getIntroKeySpeed(introKeyframe) + introKeySpeed * var6 / introKeySegment;
                maybeCameraPreset = cameraPresetValue;
                previousCameraYaw = cameraYaw;
                km_c_529(RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(introKeySpeed2), var0), 0, false);
                cameraPitch = lerpFixed(cameraPitch, segmentSlope[cameraSegment], var0 * 6);
                var6 = cameraProgress + (cameraSegment - getIntroKeySegment(introKeyframe) << 10);
                cameraYawExtra = getIntroKeyYaw(introKeyframe) + introKeyYaw * var6 / introKeySegment;
                cameraHeight = getIntroKeyHeight(introKeyframe) + introKeyHeight * var6 / introKeySegment;
                appliedCameraHeight = cameraHeight;
                if (cameraSegment >= getIntroKeySegment(introKeyframe + 1)) {
                    introKeyframe++;
                }
            } else {
                introPathIndex++;
                if (introPathIndex >= introCameraPaths.length) {
                    return true;
                }

                km_aF_324(introPathIndex);
            }

            return false;
        } else {
            return true;
        }
    }

    private static void unloadIntroCameraPaths() {
        if (introCameraPaths != null) {
            for (int var0 = 0; var0 < introCameraPaths.length; var0++) {
                introCameraPaths[var0] = null;
            }

            introCameraPaths = (short[][])null;
        }
    }

    private static void km_i_632(boolean var0) {
        isVibrationEnabled = var0;
    }

    private static boolean km_x_733() {
        return isVibrationEnabled;
    }

    static void km_a_113(int var0, int var1, int var2, int var3) {
        if (!isRaceFinished && (screenShakeTimer <= 0 || screenShakeStrength <= var3)) {
            screenShakeDuration = var0;
            screenShakeX = var1;
            screenShakeY = var2;
            screenShakeStrength = var3;
            screenShakeDirection = 1;
            screenShakeTimer = var0;
        }
    }

    private static void km_aY_352() {
        screenShakeTimer = 0;
        setScreenOffset(0, 0);
    }

    private static void km_aG_326(int var0) {
        if (isRaceFinished) {
            km_aY_352();
        } else if (screenShakeTimer > 0) {
            int var1;
            int var2 = ((var1 = screenShakeTimer * screenShakeStrength) << DeviceConfig.fixedPointShift) / screenShakeDuration;
            int var3 = GameEngine.fixedToInt(screenShakeX * var2) * screenShakeDirection;
            int var4 = GameEngine.fixedToInt(screenShakeY * var2) * screenShakeDirection;
            setScreenOffset(var3, var4);
            screenShakeDirection = -screenShakeDirection;
            screenShakeTimer -= var0;
            if (screenShakeTimer <= 0) {
                setScreenOffset(0, 0);
                return;
            }
        }
    }

    private static void formatTime(int var0, boolean var1, boolean var2, boolean var3) {
        int var4 = Math.abs(var0) & GameEngine.FIXED_ONE - 1;
        int var5 = Math.abs(var0) >> DeviceConfig.fixedPointShift;
        numberBuffer.delete(0, numberBuffer.length());
        int var6 = var5 / 60;
        if (var3) {
            if (var0 > 0) {
                numberBuffer.append('+');
            } else {
                numberBuffer.append('-');
            }
        }

        if (var6 != 0 || var1) {
            if (var6 < 10) {
                numberBuffer.append('0');
            }

            numberBuffer.append(var6);
            numberBuffer.append(':');
        }

        int var7;
        if ((var7 = var5 % 60) < 10) {
            numberBuffer.append('0');
        }

        numberBuffer.append(var7);
        if (var2) {
            if (k_z_N) {
                numberBuffer.append(':');
            } else {
                numberBuffer.append('.');
            }

            if ((var4 = var4 * 100 / GameEngine.FIXED_ONE) < 10) {
                numberBuffer.append('0');
            }

            numberBuffer.append(var4);
            numberBuffer.append('0');
        }
    }

    private static void km_aH_328(int var0) {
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

    private static void km_aZ_353() throws Exception {
        int raceStartPhase2 = raceStartPhase;
        km_aG_326(frameDeltaFixed);
        if (k_z_L) {
            startBoostCharge = startBoostCharge + milliToFixed(GameEngine.frameDeltaMs);
            playerRacer.boostTimer = startBoostCharge << 1;
            if (startBoostCharge > START_BOOST_MAX_CHARGE) {
                startBoostCharge = START_BOOST_MAX_CHARGE;
                k_z_L = false;
            }
        }

        switch (raceStartPhase) {
            case 0:
                k_z_L = false;
                km_aH_328(1);
                if (!isHudBannerState(2)) {
                    km_aK_334(1);
                }
                break;
            case 1:
                if (isHudBannerState(2)) {
                    if (getRaceEventType(currentRaceIndex) == 11) {
                        km_aH_328(2);
                    } else {
                        km_aH_328(3);
                    }
                }
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                countdownTimerMs = countdownTimerMs - GameEngine.frameDeltaMs;
                if (countdownTimerMs <= 0) {
                    countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.frameDeltaMs;
                    countdownTimerMs = 0;
                    if (!isSoundPlaying(0) || countdownSoundTimerMs < 0) {
                        km_aH_328(raceStartPhase + 1);
                    }
                }
                break;
            case 6:
                countdownTimerMs = countdownTimerMs - GameEngine.frameDeltaMs;
                if (countdownTimerMs <= 0) {
                    countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.frameDeltaMs;
                    countdownTimerMs = 0;
                    if (!isSoundPlaying(0) || countdownSoundTimerMs < 0) {
                        km_aH_328(raceStartPhase + 1);
                    }
                } else if (!k_z_L && (GameEngine.isKeyHeld(5) || GameEngine.isKeyHeld(11) || km_D_14())) {
                    if (!k_z_L) {
                        km_a_113(5000, 0, 1, 1);
                    }

                    playerRacer.boostTimer = 4096;
                    k_z_L = true;
                }
                break;
            case 7:
                k_z_L = false;
                km_l_657(42);
        }

        if (raceStartPhase != raceStartPhase2 && raceStartPhase >= 2 && raceStartPhase <= 6) {
            if (raceStartPhase < 6) {
                km_a_148(0, 13, false, 15);
                return;
            }

            km_a_148(0, 12, false, 15);
        }
    }

    private static void drawRaceStart() throws Exception {
        km_d_567(false);
        int var0 = countdownTimerMs / 100;
        if (raceStartPhase >= 3 && raceStartPhase <= 6 && getRaceEventType(currentRaceIndex) != 11) {
            int var1 = raceStartPhase - 3;
            int var2 = menuSprites[73].getAnimationFrameCount(var1);
            int var3 = Math.min(10 - var0, var2 - 1);
            AnimatedSprite sprite = menuSprites[73];
            int screenCenterX2 = screenCenterX;
            int var6 = var3;
            int var7 = var1;
            Graphics graphics = GameEngine.graphics;
            sprite.drawAnimationFrame(graphics, var7, var6, screenCenterX2, 100, 0, 0, 0);
        }

        if (raceStartPhase == 6 && var0 < 7) {
            AlphaSpriteFrameCache.km_a_133(73, 25, GameEngine.FIXED_ONE * (1 + var0), screenCenterX, 100, 0, false, 255 - 51 * (var0 >> 1), true);
        }

        km_bA_462();
        km_aL_336(GameEngine.frameDeltaMs);
        km_bf_491();
    }

    private static void km_j_643(boolean var0) {
        k_z_M = false;
        k_z_N = false;
        k_z_M = false;
        k_z_N = false;
    }

    private static void formatThousands(int var0, char var1, boolean var2) {
        numberBuffer.delete(0, numberBuffer.length());
        numberBuffer.append(var0);
        int var3;
        int var4;
        if ((var4 = (var3 = numberBuffer.length()) % 3) == 1 && var2 && var3 <= 4 || var4 == 0) {
            var4 += 3;
        }

        char[] chars = new char[var3];
        numberBuffer.getChars(0, var3, chars, 0);
        numberBuffer.delete(0, numberBuffer.length());

        for (int var6 = 0; var6 < var3; var6++) {
            if (var6 == var4) {
                numberBuffer.append(var1);
                var4 += 3;
            }

            numberBuffer.append(chars[var6]);
        }
    }

    private static void km_bb_487() {
        k_i_ci = 0;
        km_aI_330(k_i_ci);
    }

    private static void km_aI_330(int var0) {
        k_i_ci = var0;
        if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 426;
            cameraDistanceBehind = 1087;
            cameraPresetValue = CameraHorizonPresets.MODE0_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 146;
            cameraDistanceBehind = 200;
            cameraPresetValue = CameraHorizonPresets.MODE1_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 102;
            cameraDistanceBehind = 100;
            cameraPresetValue = CameraHorizonPresets.MODE2_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 1280;
            cameraDistanceBehind = 450;
            cameraPresetValue = CameraHorizonPresets.MODE3_VALUE;
            cameraPitchOffset = 0;
        }

        appliedCameraHeight = cameraHeight;
        maybeSmoothedPlayerValue = 0;
        maybeBoostCameraLag = 0;
        maybeCameraPreset = cameraPresetValue;
    }

    static int km_b_406() {
        return k_i_ci;
    }

    private static void km_bc_488() {
        cameraSegment = playerRacer.segmentIndex;
        cameraProgress = playerRacer.segmentProgress - cameraDistanceBehind;
        if (cameraProgress < 0) {
            cameraProgress += 1024;
            cameraSegment--;
            if (cameraSegment < 0) {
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
        if (getRaceEventType(currentRaceIndex) == 10) {
            cameraYaw = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            cameraYaw = cameraYaw + (segmentCurve[playerRacer.segmentIndex] * (1024 - playerRacer.segmentProgress) >> 10);
            cameraLateral = playerRacer.lateralPosition - GameEngine.fixedToInt(GameEngine.tan(cameraYaw) * cameraDistanceBehind);
            RaceEntity.k_i_Y = -4;
            previousCameraYaw = cameraYaw;
        }

        km_bb_487();
    }

    private static void km_aJ_332(int var0) {
        convertToSegmentFrame(playerRacer.lateralPosition, playerRacer.segmentProgress, playerRacer.segmentIndex, cameraSegment);
        int var1 = 0;
        if (playerRacer.driftDirection == 0) {
            targetCameraYaw = playerRacer.bodyAngle;
            var1 = MAX_HEADING_ANGLE;
        } else {
            targetCameraYaw = (Math.abs(playerRacer.headingAngle) + driftCameraYaw) * playerRacer.driftDirection;
            var1 = SHARP_CURVE_ANGLE;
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

        int var3;
        if ((var3 = targetCameraYaw - cameraYaw) != 0) {
            int var4 = k_ai_ae[k_i_ci];
            int var5 = k_ai_af[k_i_ci];
            if (var3 * var0 / var4 == 0) {
                cameraYaw = targetCameraYaw;
            } else {
                if (var0 < var4) {
                    var3 = var3 * var0 / var4;
                }

                if (Math.abs(var3) > var5) {
                    var3 = var3 > 0 ? var5 : -var5;
                }

                cameraYaw += var3;
            }
        }

        if (Math.abs(cameraYaw) > var1) {
            cameraYaw = cameraYaw > 0 ? var1 : -var1;
        }
    }

    static void km_a_96(int var0) {
        if (isRaceFinished) {
            km_aI_330(0);
        }

        maybeCameraPreset = cameraPresetValue;
        previousCameraYaw = cameraYaw;
        int maybeSmoothedPlayerValue2 = maybeSmoothedPlayerValue;
        int var2;
        int var3 = Math.max(var2 = var0 * 5, 0);
        int var4 = GameEngine.FIXED_ONE;
        maybeSmoothedPlayerValue = maybeSmoothedPlayerValue2 + (Math.min(var3, var4) * (playerRacer.heightAboveGround - maybeSmoothedPlayerValue) >> DeviceConfig.fixedPointShift)
            >> 1;
        if (!isRaceFinished || getRaceEventType(currentRaceIndex) != 0 && getRaceEventType(currentRaceIndex) != 2) {
            if (playerRacer.speed > 0 || playerRacer.k_z_l || playerRacer.k_z_q) {
                km_aJ_332(var0);
                int cameraDistanceBehind2 = cameraDistanceBehind;
                if (maybeBoostCameraLag == 0) {
                    k_i_fN = 0;
                }

                if (km_b_406() == 0) {
                    k_i_fN += var0;
                    if (playerRacer.k_z_n) {
                        k_i_fN += var0 << 1;
                    }

                    int var6 = playerRacer.speed - playerRacer.previousSpeed;
                    if (playerRacer.maybeRearAimTimer > 0 || maybeBoostCameraLag > 0 && playerRacer.boostTimer <= 0) {
                        var6 = -720;
                    }

                    if (playerRacer.maybeRearAimTimer > 0) {
                        playerRacer.maybeRearAimTimer -= var0 << 5;
                        if (playerRacer.maybeRearAimTimer < 0) {
                            playerRacer.maybeRearAimTimer = 0;
                            playerRacer.k_z_n = false;
                            playerRacer.k_i_av = -1;
                            maybeBoostCameraLag = 0;
                            k_i_fN = 0;
                        }
                    }

                    if ((var6 >= 0 || playerRacer.k_z_n) && playerRacer.maybeRearAimTimer <= 0) {
                        if (RaceEntity.previousGear >= playerRacer.gearTopSpeeds.length - 1
                            || playerRacer.boostTimer > 0
                            || playerRacer.k_z_n && playerRacer.maybeRearAimTimer == 0) {
                            int var7 = playerRacer.k_z_n ? 3200 : 300;
                            if (playerRacer.driftDirection != 0) {
                                var7 = 100;
                            }

                            boolean var8 = false;
                            if (maybeBoostCameraLag < var7) {
                                int var9 = playerRacer.gearAccelResistance[RaceEntity.previousGear];
                                int var10;
                                if ((var10 = var7 * k_i_fN / var9) >= var7) {
                                    if (maybeBoostCameraLag < var7) {
                                        if (maybeBoostCameraLag >> 10 == var7 >> 10) {
                                            var8 = true;
                                        }

                                        int var11;
                                        if ((var11 = lerpFixed(0, var7 - maybeBoostCameraLag, CAMERA_LAG_GROW_RATE)) == 0) {
                                            maybeBoostCameraLag = var7;
                                        } else {
                                            maybeBoostCameraLag += var11;
                                        }
                                    }
                                } else if (var10 > maybeBoostCameraLag) {
                                    maybeBoostCameraLag = var10;
                                }
                            }

                            if (playerRacer.k_z_n && var8) {
                                if (!playerRacer.k_z_o) {
                                    RaceEntity.spawnProjectile(3, playerRacer, 1, false);
                                }

                                playerRacer.k_z_o = true;
                                playerRacer.km_b_455(false);
                            }
                        } else {
                            k_i_fN = 0;
                            if (maybeBoostCameraLag != 0) {
                                int var12;
                                if ((var12 = lerpFixed(0, 0 - maybeBoostCameraLag, CAMERA_LAG_RELEASE_RATE)) == 0) {
                                    maybeBoostCameraLag = 0;
                                } else {
                                    maybeBoostCameraLag += var12;
                                }
                            }
                        }
                    } else {
                        k_i_fN = 0;
                        int var13;
                        if ((var13 = -CAMERA_LAG_PULL_SCALE * var6 / CAMERA_LAG_ACCEL_DIVISOR) > CAMERA_LAG_PULL_SCALE << 2) {
                            var13 = CAMERA_LAG_PULL_SCALE << 1;
                        }

                        maybeBoostCameraLag = lerpFixed(maybeBoostCameraLag, CAMERA_LAG_MIN, var13);
                    }

                    cameraDistanceBehind2 += maybeBoostCameraLag;
                }

                int var14 = GameEngine.ANGLE_180 + cameraYaw;
                if (playerRacer.segmentIndex != cameraSegment) {
                    int segmentIndex = playerRacer.segmentIndex;

                    while (segmentIndex != cameraSegment) {
                        var14 += segmentCurve[segmentIndex];
                        if (--segmentIndex < 0) {
                            segmentIndex += segmentCount;
                        }
                    }
                }

                moveByHeading(playerRacer.segmentIndex, playerRacer.lateralPosition, playerRacer.segmentProgress, cameraDistanceBehind2, var14, true, false);
                cameraLateral = resultLateral;
                cameraProgress = resultProgress;
                if (cameraSegment != resultSegment) {
                    boolean var16 = false;
                    if (resultSegment > cameraSegment || cameraSegment - resultSegment > segmentCount >> 1) {
                        var16 = true;
                    }

                    for (int var17 = cameraSegment; var17 != resultSegment; previousCameraYaw = previousCameraYaw + segmentCurve[var17]) {
                        if (var16) {
                            var17 = nextSegment(var17);
                        } else {
                            var17 = previousSegment(var17);
                        }

                        cameraYaw = cameraYaw + segmentCurve[var17];
                    }

                    cameraSegment = resultSegment;
                }

                if (playerRacer.offRoadState == 2) {
                    if (cameraSegment == playerRacer.segmentIndex) {
                        if (playerRacer.offRoadSide == 2) {
                            if (cameraLateral > playerRacer.lateralPosition) {
                                cameraLateral = playerRacer.lateralPosition;
                                cameraProgress = playerRacer.segmentProgress - cameraDistanceBehind2;
                                if (cameraProgress < 0) {
                                    cameraProgress = 0;
                                }

                                cameraYaw = 0;
                            }
                        } else if (cameraLateral < playerRacer.lateralPosition) {
                            cameraLateral = playerRacer.lateralPosition;
                            cameraProgress = playerRacer.segmentProgress - cameraDistanceBehind2;
                            if (cameraProgress < 0) {
                                cameraProgress = 0;
                            }

                            cameraYaw = 0;
                        }
                    } else {
                        convertToSegmentFrame(playerRacer.lateralPosition, playerRacer.segmentProgress, playerRacer.segmentIndex, cameraSegment);
                        int convertedLateral2 = convertedLateral;
                        int convertedProgress2 = convertedProgress;
                        if (playerRacer.offRoadSide == 2) {
                            if (cameraLateral > convertedLateral2) {
                                cameraLateral = convertedLateral2;
                                cameraProgress = convertedProgress2 - cameraDistanceBehind2;
                                convertToSegmentFrame(playerRacer.lateralPosition, 0, playerRacer.segmentIndex, cameraSegment);
                                int convertedProgress3 = convertedProgress;
                                if (cameraProgress > convertedProgress3) {
                                    cameraProgress = convertedProgress3 - 1;
                                }

                                cameraYaw = 0;
                            }
                        } else if (cameraLateral < convertedLateral2) {
                            cameraLateral = convertedLateral2;
                            cameraProgress = convertedProgress2 - cameraDistanceBehind2;
                            convertToSegmentFrame(playerRacer.lateralPosition, 0, playerRacer.segmentIndex, cameraSegment);
                            int convertedProgress4 = convertedProgress;
                            if (cameraProgress > convertedProgress4) {
                                cameraProgress = convertedProgress4 - 1;
                            }

                            cameraYaw = 0;
                        }
                    }
                }
            }
        } else {
            int var22 = 8 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            int roadCenterLateral = RaceEntity.getRoadCenterLateral() - cameraLateral;
            var22 = var22 * roadCenterLateral / roadHalfWidth;
            km_c_529(RaceEntity.distanceInTrackUnits(playerRacer.speed * 7 >> 3, var0), var22, true);
        }

        cameraPitch = lerpFixed(cameraPitch, segmentSlope[cameraSegment], var0 * 6);
    }

    private static void km_bd_489() {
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
        k_i_ad = 0;
        k_i_ae = 0;
        k_i_af = 1;
        km_bb_487();
    }

    private static boolean km_q_696(int var0) {
        boolean var1 = false;
        if (k_i_ad == 1) {
            k_i_ae += var0;
            if (k_i_ae >= k_i_ac) {
                k_i_ad = 0;
                k_i_af += 2;
                if (k_i_af >= racers.length) {
                    var1 = true;
                }
            }
        } else if (k_i_ad == 0) {
            int var2 = racers[k_i_af].segmentIndex;
            int var3;
            if ((var3 = racers[k_i_af].segmentProgress - cameraDistanceBehind) < 0) {
                var3 += 1024;
                if (--var2 < 0) {
                    var2 += segmentCount;
                }
            }

            maybeCameraPreset = cameraPresetValue;
            previousCameraYaw = cameraYaw;
            km_c_529(-RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(50), var0), 0, false);
            cameraPitch = lerpFixed(cameraPitch, segmentSlope[cameraSegment], var0 * 6);
            if (cameraSegment < var2 || cameraSegment == var2 && cameraProgress <= var3) {
                cameraProgress = var3;
                cameraSegment = var2;
                k_i_ae = 0;
                k_i_ad = 1;
            }
        }

        return var1;
    }

    private static void km_c_529(int var0, int var1, boolean var2) {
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

        int var5 = nextSegment(cameraSegment);
        int var6;
        if (segmentCurve[var5] != 0) {
            int var7 = 0;
            if (segmentCurve[var5] > 0) {
                var7 = 1024 + GameEngine.fixedToInt((roadHalfWidth + cameraLateral) * GameEngine.tan(segmentCurve[var5]));
            } else {
                var7 = 1024 + GameEngine.fixedToInt((roadHalfWidth - cameraLateral) * GameEngine.tan(-segmentCurve[var5]));
            }

            var6 = cameraProgress * 1024 / var7;
        } else {
            var6 = cameraProgress;
        }

        cameraYaw = segmentCurve[cameraSegment] * (1024 - var6) / 1024;
    }

    private static void km_s_709(int var0, int var1) {
        k_i_cl = var0;
        k_i_cm = var1;
        km_aK_334(0);
        AnimatedSprite sprite = k_aok_a[1];
        String string = GameEngine.getString(30);
        sprite.measureText(string, null);
    }

    private static void drawRankingPortraits() {
        RaceEntity racer = null;
        int var1 = 0;
        int var2 = 0;

        for (int var3 = 0; var3 < racers.length; var3++) {
            var1 = (racer = racers[var3]).statsIndex;
            var2 = 10 + var3 * 45;
            if (racer.entityKind == 0) {
                var1 = racer.characterType;
            }

            AnimatedSprite sprite = menuSprites[72];
            int var5 = var2;
            int var6 = var1;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, var6, var5, 1, 0, 0, 0);
        }
    }

    private static void km_bf_491() {
        setScreenOffset(0, 0);
        if (k_i_cq != 0) {
            if ((k_i_cm & 1) != 0 && selectedEventCategory != 6) {
                drawRankingPortraits();
                drawPositionBadge(KIfc_r.k_i_fe, 68);
            }

            if ((k_i_cm & 512) != 0) {
                drawCollectedCounter();
            }

            if ((k_i_cm & 8) != 0 && selectedEventCategory != 6) {
                km_t_715(KIfc_r.k_i_ff, 68);
            }

            if ((k_i_cm & 524288) != 0 && selectedEventCategory != 6) {
                km_bl_497();
            }

            if ((k_i_cm & 64) != 0) {
                drawMedalTimes();
            }

            if ((k_i_cm & 128) != 0) {
                drawMedalScores();
            }

            if ((k_i_cm & 256) != 0) {
                km_bo_500();
            }

            if ((k_i_cm & 1024) != 0) {
                km_bp_501();
            }

            if ((k_i_cm & 2048) != 0) {
                km_v_726(k_i_ag, timeAttackTime);
            }

            if ((k_i_cm & 4096) != 0) {
                drawDriftScore();
            }

            if ((k_i_cm & 131072) != 0) {
                drawStopAndGoLight();
                km_v_726(k_i_ag, stopAndGoTime);
            }

            if ((k_i_cm & 262144) != 0) {
                drawLastButNotLeastScore();
            }

            if ((k_i_cm & 8192) != 0) {
                km_bt_505();
            }

            if ((k_i_cm & 65536) != 0) {
                drawCheckpointSplits();
            }

            if ((k_i_cm & 1048576) != 0) {
                km_bg_492();
            }
        }
    }

    private static void km_bg_492() {
        int heldItem = playerRacer.heldItem;
        int heldItem2 = playerRacer.heldItem;
        int lastUsedItem = playerRacer.lastUsedItem;
        boolean var3 = selectedEventCategory != 6;
        if (tutorialStep == 6) {
            heldItem2 = 3;
            heldItem = 3;
        }

        switch (playerRacer.heldItem) {
            case 0:
            case 3:
            case 6:
                if (playerRacer.trailingItemKind == -1 && playerRacer.itemRouletteTimer <= 0) {
                    playerRacer.heldItem = -1;
                }
        }

        if (heldItem != -1) {
            AnimatedSprite sprite = menuSprites[28];
            int var5 = RaceHudLayout.k_i_a;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 18, var5, 190, 0, 0, 0);
            if (heldItem2 == 8) {
                heldItem2 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
            }

            sprite = menuSprites[28];
            int var7 = RaceHudLayout.k_i_a;
            int var8 = heldItem2;
            Graphics graphics2 = GameEngine.graphics;
            sprite.drawFrame(graphics2, var8, var7, 190, 0, 0, 0);
            if (playerRacer.itemRouletteTimer <= 0 && var3) {
                k_aok_a[1].setCurrentPalette(0);
                sprite = k_aok_a[1];
                Graphics graphics3 = GameEngine.graphics;
                String string = GameEngine.getString(82 + heldItem);
                int var12 = KIfc_r.k_i_ff;
                String text = string;
                Graphics g = graphics3;
                sprite.drawString(g, text, var12, 74, 17, true);
            }

            if (playerRacer.k_z_n || k_z_U) {
                GameEngine.setTranslucentFillColor(-1156579328);
                GameEngine.fillRectTranslucent(
                    GameEngine.graphics,
                    RaceHudLayout.k_i_a + menuSprites[28].getFrameModuleOffsetX(18, 0),
                    190 + menuSprites[28].getFrameModuleOffsetY(18, 0),
                    menuSprites[28].getFrameWidth(18),
                    menuSprites[28].getFrameHeight(18)
                );
                return;
            }
        } else if (lastUsedItem != -1 && playerRacer.lastUsedItemTimer > 0) {
            heldItem2 = lastUsedItem;
            AnimatedSprite sprite2 = menuSprites[28];
            int var16 = RaceHudLayout.k_i_a;
            Graphics graphics4 = GameEngine.graphics;
            sprite2.drawFrame(graphics4, 18, var16, 190, 0, 0, 0);
            if ((GameEngine.frameCounter & 1) == 1) {
                if (heldItem2 == 8) {
                    heldItem2 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                }

                sprite2 = menuSprites[28];
                int var18 = RaceHudLayout.k_i_a;
                int var19 = heldItem2;
                Graphics graphics5 = GameEngine.graphics;
                sprite2.drawFrame(graphics5, var19, var18, 190, 0, 0, 0);
                if (var3) {
                    k_aok_a[1].setCurrentPalette(0);
                    sprite2 = k_aok_a[1];
                    Graphics graphics6 = GameEngine.graphics;
                    String string2 = GameEngine.getString(82 + lastUsedItem);
                    int var23 = KIfc_r.k_i_ff;
                    String text2 = string2;
                    Graphics g2 = graphics6;
                    sprite2.drawString(g2, text2, var23, 74, 17, true);
                }

                km_bR_479();
            }

            playerRacer.lastUsedItemTimer = playerRacer.lastUsedItemTimer - frameDeltaFixed;
        }
    }

    static int drawSpriteFrameAndMeasure(AnimatedSprite sprite, int var1, int var2, int var3, int var4) {
        int var5 = var1 + var2;
        int var6 = var4;
        int var7 = var3;
        int var8 = var5;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, var8, var7, var6, 0, 0, 0);
        sprite.getFrameBounds(k_ai_aR, var5, 0, 0, 0);
        int var10;
        int var11;
        return Math.abs(var10 = k_ai_aR[0]) + Math.abs(var11 = k_ai_aR[2]);
    }

    private static boolean isHudBannerState(int var0) {
        return var0 == k_i_cq;
    }

    private static void km_aK_334(int var0) {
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

    private static void km_aL_336(int var0) {
        if (playerRacer.segmentIndex != k_i_cn) {
            k_i_cn = playerRacer.segmentIndex;
        }

        switch (k_i_cq) {
            case 1:
                k_i_co -= var0;
                k_i_cp = 100 * k_i_co / 800;
                if (k_i_co <= 0) {
                    k_i_co = 0;
                    km_aK_334(2);
                    return;
                }
                break;
            case 2:
                if ((k_i_cm & 4) != 0) {
                    km_aM_338(var0);
                }
        }
    }

    private static void readEventShortList(int var0, int var1, int var2) {
        if (k_aaas_b == null) {
            k_aaas_b = new short[8][][];
        }

        if (k_aaas_b[var1] == null) {
            k_aaas_b[var1] = new short[var0][];
        }

        int var3;
        if ((var3 = readSignedShort()) > 0) {
            k_aaas_b[var1][var2] = new short[var3];

            for (int var4 = 0; var4 < var3; var4++) {
                k_aaas_b[var1][var2][var4] = (short)readSignedShort();
            }
        }
    }

    private static void km_bh_493() {
        if (k_aaas_b != null
            && k_aaas_b[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)] != null
            && k_aaas_b[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)].length > 0) {
            if (k_ai_ba != null && k_ai_ba.length == k_aaas_b[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)].length * 3) {
                for (int var0 = 0; var0 < k_ai_ba.length; var0++) {
                    k_ai_ba[var0] = 0;
                }
            } else {
                k_ai_ba = null;
                k_ai_ba = new int[k_aaas_b[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)].length * 3];
            }
        }

        k_i_fO = -1;
        k_i_fQ = -1;
        k_i_fP = 0;
        k_i_fR = 0;
    }

    static final int findCheckpointIndex(int var0, int var1) {
        if (k_aaas_b == null || k_aaas_b[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)] == null) {
            return -1;
        }

        if (var1 >= 1 && var1 <= lapCount) {
            var0 += (var1 - 1) * segmentCount;
            int var2 = k_aaas_b[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)].length - 1;
            int var3 = 0;
            int var4 = var2;
            int var5 = -1;

            while (var3 <= var4) {
                int var6 = var3 + (var4 - var3 >> 1);
                short var7;
                if ((var7 = k_aaas_b[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][var6]) == var0) {
                    var5 = var6;
                    break;
                }

                if (var0 > var7) {
                    var3 = var6 + 1;
                } else {
                    var4 = var6 - 1;
                }
            }

            return var5;
        } else {
            return -1;
        }
    }

    static final void recordCheckpointTime(int var0, int var1, boolean var2) {
        if (k_ai_ba != null) {
            int var3 = var0 * 3;
            if (k_ai_ba[var3] == 0) {
                k_ai_ba[var3] = var1;
                if (var2) {
                    k_ai_ba[var3 + 2] = 1;
                    k_i_fO = var3;
                    k_i_fP = 0;
                } else {
                    k_ai_ba[var3 + 2] = -1;
                }
            } else if (!var2 && k_ai_ba[var3 + 2] == 1 && k_ai_ba[var3 + 1] == 0 || var2 && k_ai_ba[var3 + 2] != 1) {
                k_ai_ba[var3 + 1] = var1;
                if (var2) {
                    k_i_fO = var3 + 1;
                    k_i_fP = 0;
                }

                k_i_fQ = var3;
                k_i_fR = 0;
            }
        }
    }

    private static void drawCheckpointSplits() {
        if (k_i_fO >= 0) {
            int var0 = 0;
            formatTime(var0 = k_ai_ba[k_i_fO], true, true, false);
            k_aok_a[1].setCurrentPalette(1);
            AnimatedSprite sprite = k_aok_a[1];
            Graphics graphics = GameEngine.graphics;
            String text = numberBuffer.toString();
            Graphics g = graphics;
            sprite.drawString(g, text, 145, 110, 24, true);
            if (++k_i_fP > 50) {
                k_i_fP = 0;
                k_i_fO = -1;
            }
        }

        if (k_i_fQ >= 0) {
            int var5 = k_ai_ba[k_i_fQ + 1] - k_ai_ba[k_i_fQ];
            if (k_ai_ba[k_i_fQ + 2] > 0) {
                var5 = -var5;
                k_aok_a[1].setCurrentPalette(2);
            } else {
                k_aok_a[1].setCurrentPalette(0);
            }

            formatTime(var5, true, true, true);
            AnimatedSprite sprite2 = k_aok_a[1];
            Graphics graphics2 = GameEngine.graphics;
            String text2 = numberBuffer.toString();
            Graphics g2 = graphics2;
            sprite2.drawString(g2, text2, 145, 130, 24, true);
            if (++k_i_fR > 50) {
                k_i_fR = 0;
                k_i_fQ = -1;
            }
        }
    }

    private static void loadMiniMap() {
        int var0 = 0 + getRaceTrackIndex(currentRaceIndex) - 0;

        try {
            GameEngine.openPack("/7");
            byte[] bytes = GameEngine.readPackEntry(var0);
            GameEngine.closePackStream();
            DataInputStream in;
            k_i_fS = (in = new DataInputStream(new ByteArrayInputStream(bytes))).readShort();
            k_as_p = new short[k_i_fS * 3];

            for (int var3 = 0; var3 < k_i_fS; var3++) {
                k_as_p[var3 * 3 + 0] = in.readShort();
                k_as_p[var3 * 3 + 1] = in.readByte();
                k_as_p[var3 * 3 + 2] = in.readByte();
            }
        } catch (Exception e) {
            new StringBuffer().append("loadMiniMap: ").append(e);
        }
    }

    static int findMiniMapPoint(int var0, int var1) {
        if (var0 >= k_as_p[(k_i_fS - 1) * 3 + 0]) {
            return k_i_fS - 1;
        }

        if (k_as_p[var1 * 3 + 0] > var0) {
            var1 = 0;
        }

        short var2;
        do {
            if (++var1 >= k_i_fS) {
                var1 = 0;
            }
        } while ((var2 = k_as_p[var1 * 3 + 0]) <= var0);

        return var1 == 0 ? k_i_fS - 1 : var1 - 1;
    }

    private static void km_t_715(int var0, int var1) {
        int lap = playerRacer.lap;
        if (playerRacer.lap == 0) {
            lap = 1;
        } else if (playerRacer.lap > lapCount) {
            lap = lapCount;
        }

        AnimatedSprite sprite = menuSprites[11];
        int var4 = lap - 1;
        int var5 = var1;
        int var6 = var0;
        int var7 = var4;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, var7, var6, var5, 0, 0, 0);
        int var9 = 16777215;
        GameEngine.graphics.setColor(var9);
        k_aok_a[1].setCurrentPalette(1);
        sprite = k_aok_a[1];
        String string = GameEngine.getString(30);
        sprite.measureText(string, null);
        int var11 = AnimatedSprite.textWidth + 6;
        int var12 = AnimatedSprite.textHeight + 4;
        int var13 = menuSprites[11].getFrameWidth(lap - 1);
        int var14 = menuSprites[11].getFrameHeight(lap - 1);
        var1 -= var14 >> 1;
        sprite = k_aok_a[1];
        String text = "/" + lapCount;
        sprite.measureText(text, null);
        int var16 = AnimatedSprite.textWidth + 4;
        GameEngine.fillRect(GameEngine.graphics, var0 - var11 - var13, var1 - (var12 >> 1), var11, var12);
        GameEngine.fillRect(GameEngine.graphics, var0 + var13, var1 - (var12 >> 1), var16, var12);
        GameEngine.fillGradientRect(var0 - var11 - var13 + 1, var1 - (var12 >> 1) + 2, var11 - 4, var12 - 4, 10271218, 2712751, 32);
        GameEngine.fillGradientRect(var0 + var13 + 1, var1 - (var12 >> 1) + 2, var16 - 4, var12 - 4, 10271218, 2712751, 32);
        k_aok_a[1].setCurrentPalette(1);
        sprite = k_aok_a[1];
        Graphics graphics2 = GameEngine.graphics;
        String string2 = GameEngine.getString(30);
        int var19 = var0 - var11 - var13 + 2;
        int var20 = var1 - (var12 >> 1) + 2;
        int var21 = var19;
        String text2 = string2;
        Graphics g = graphics2;
        sprite.drawString(g, text2, var21, var20, 20, true);
        sprite = k_aok_a[1];
        String text3 = "/" + lapCount;
        var19 = var0 + var13 + 1;
        int var25 = var1 - (var12 >> 1) + 2;
        int var26 = var19;
        String text4 = text3;
        Graphics graphics3 = GameEngine.graphics;
        sprite.drawString(graphics3, text4, var26, var25, 20, true);
    }

    private static void drawPositionBadge(int var0, int var1) {
        AnimatedSprite sprite = menuSprites[11];
        int var3 = var1;
        int var4 = var0;
        int racePosition = playerRacer.racePosition;
        Graphics graphics = GameEngine.graphics;
        sprite.drawFrame(graphics, racePosition, var4, var3, 0, 0, 0);
        sprite = menuSprites[14];
        int var7 = playerRacer.racePosition + 17;
        int var8 = var1;
        int var9 = var0;
        int var10 = var7;
        Graphics graphics2 = GameEngine.graphics;
        sprite.drawFrame(graphics2, var10, var9, var8, 0, 0, 0);
    }

    private static void drawCollectedCounter() {
        k_aok_a[1].setCurrentPalette(0);
        AnimatedSprite sprite = k_aok_a[1];
        String string = GameEngine.getString(45);
        sprite.measureText(string, null);
        sprite = k_aok_a[1];
        Graphics graphics = GameEngine.graphics;
        String string2 = GameEngine.getString(45);
        int var4 = 235 - AnimatedSprite.textWidth;
        String text = string2;
        Graphics g = graphics;
        sprite.drawString(g, text, var4, 6, 20, true);
        GameEngine.graphics.setColor(16777215);
        GameEngine.graphics.fillRect(175, 25, 60, 36);
        GameEngine.graphics.setColor(0);
        GameEngine.graphics.fillRect(177, 27, 56, 32);
        numberBuffer.delete(0, numberBuffer.length());
        numberBuffer.append(playerRacer.ringCount);
        numberBuffer.append("/");
        numberBuffer.append(eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1]);
        k_aok_a[1].setCurrentPalette(0);
        sprite = k_aok_a[1];
        graphics = GameEngine.graphics;
        String text2 = numberBuffer.toString();
        Graphics g2 = graphics;
        sprite.drawString(g2, text2, 205, 43, 3, true);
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
        int var3 = var0 + menuSprites[32].getFrameHeight(21) + 4;
        Graphics g = graphics;
        sprite.drawFrame(g, 6, 10, var3, 0, 0, 0);
        int var5 = var0 + menuSprites[32].getFrameHeight(21) + 4;
        int var6 = k_i_cs * 66 / 10;
        int var7 = var5;
        GameEngine.setClip(GameEngine.graphics, 10, var7, var6, 10);
        sprite = menuSprites[11];
        graphics = GameEngine.graphics;
        int var8 = var0 + menuSprites[32].getFrameHeight(21) + 4;
        Graphics g2 = graphics;
        sprite.drawFrame(g2, 7, 10, var8, 0, 0, 0);
        int screenHeight2 = DeviceConfig.screenHeight;
        int screenWidth2 = DeviceConfig.screenWidth;
        GameEngine.setClip(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
        sprite = menuSprites[32];
        byte var12 = var0;
        Graphics graphics2 = GameEngine.graphics;
        sprite.drawFrame(graphics2, 21, 10, var12, 0, 0, 0);
        k_aok_a[1].setCurrentPalette(0);
        sprite = k_aok_a[1];
        graphics = GameEngine.graphics;
        String text = "X " + playerRacer.ringCount;
        int var15 = 10 + menuSprites[32].getFrameWidth(21) + 4;
        int var16 = var0 + 6;
        int var17 = var15;
        String text2 = text;
        Graphics g3 = graphics;
        sprite.drawString(g3, text2, var17, var16, 20, true);
    }

    static RaceEntity km_c_517(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (racers[var1].racePosition == var0) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void km_aM_338(int var0) {
        if (maybeLapTimeDisplayTimer > 0) {
            maybeLapTimeDisplayTimer -= var0;
            if (lapTimeBlinkTimer > 0) {
                lapTimeBlinkTimer -= var0;
                return;
            }

            isTimerRunning = !isTimerRunning;
            lapTimeBlinkTimer = RaceHudLayout.k_i_f;
        }
    }

    private static void drawMedalTimes() {
        for (int var0 = 0; var0 < 3; var0++) {
            AnimatedSprite sprite = menuSprites[13];
            int var2 = 0 + var0;
            int var3 = 10 + var0 * 15;
            int var4 = var2;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, var4, 140, var3, 0, 0, 0);
            formatTime(milliToFixed(eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1 + var0]), true, true, false);
            k_aok_a[1].setCurrentPalette(1);
            sprite = k_aok_a[1];
            Graphics graphics2 = GameEngine.graphics;
            String text = numberBuffer.toString();
            int var8 = 10 + var0 * 15 + 2;
            String text2 = text;
            Graphics g = graphics2;
            sprite.drawString(g, text2, 228, var8, 24, true);
        }
    }

    private static void drawMedalScores() {
        for (int var0 = 0; var0 < 3; var0++) {
            AnimatedSprite sprite = menuSprites[13];
            int var2 = 0 + var0;
            int var3 = 10 + var0 * 15;
            int var4 = var2;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, var4, 140, var3, 0, 0, 0);
            char string = GameEngine.getString(81).toCharArray()[0];
            k_aok_a[1].setCurrentPalette(1);
            formatThousands(eventParams[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][1 + var0], string, k_z_M);
            sprite = k_aok_a[1];
            Graphics graphics2 = GameEngine.graphics;
            String text = numberBuffer.toString();
            int var9 = 10 + var0 * 15 + 2;
            String text2 = text;
            Graphics g = graphics2;
            sprite.drawString(g, text2, 208, var9, 24, true);
        }
    }

    private static void km_bo_500() {
        if (gameState == 42) {
            AnimatedSprite sprite = menuSprites[13];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 3, 70, 130, 0, 0, 0);
            formatTime(k_i_bf, true, true, false);
            String text;
            int var3 = (text = numberBuffer.toString()).indexOf(46);
            k_aok_a[1].setCurrentPalette(1);
            sprite = k_aok_a[1];
            Graphics graphics2 = GameEngine.graphics;
            String text2 = text.substring(0, var3);
            Graphics g = graphics2;
            sprite.drawString(g, text2, 85, 135, 20, true);
            k_aok_a[1].setCurrentPalette(1);
            sprite = k_aok_a[1];
            graphics2 = GameEngine.graphics;
            String text3 = text.substring(var3);
            Graphics g2 = graphics2;
            sprite.drawString(g2, text3, 133, 135, 20, true);
        }
    }

    private static void km_bp_501() {
        if (gameState == 42) {
            AnimatedSprite sprite = menuSprites[13];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 3, 70, 130, 0, 0, 0);
            formatTime(k_i_bi, true, true, false);
            String text;
            int var3 = (text = numberBuffer.toString()).indexOf(46);
            k_aok_a[1].setCurrentPalette(1);
            sprite = k_aok_a[1];
            Graphics graphics2 = GameEngine.graphics;
            String text2 = text.substring(0, var3 + 1);
            Graphics g = graphics2;
            sprite.drawString(g, text2, 85, 135, 20, true);
            k_aok_a[1].setCurrentPalette(1);
            sprite = k_aok_a[1];
            graphics2 = GameEngine.graphics;
            String text3 = text.substring(var3 + 1);
            Graphics g2 = graphics2;
            sprite.drawString(g2, text3, 133, 135, 20, true);
        }
    }

    private static void km_v_726(int var0, int var1) {
        if (gameState == 42) {
            AnimatedSprite sprite = k_aok_a[1];
            Graphics graphics = GameEngine.graphics;
            String string = GameEngine.getString(46);
            Graphics g = graphics;
            sprite.drawString(g, string, 153, 10, 24, true);
            formatTime(var0, true, true, false);
            k_aok_a[1].setCurrentPalette(1);
            sprite = k_aok_a[1];
            graphics = GameEngine.graphics;
            String text = numberBuffer.toString();
            int var7 = DeviceConfig.screenWidth - 5 - menuSprites[74].getFrameWidth(k_i_dg);
            String text2 = text;
            Graphics g2 = graphics;
            sprite.drawString(g2, text2, var7, 10, 24, true);
            sprite = k_aok_a[1];
            graphics = GameEngine.graphics;
            String string2 = GameEngine.getString(47);
            Graphics g3 = graphics;
            sprite.drawString(g3, string2, 153, 25, 24, true);
            formatTime(var1, true, true, false);
            String text3 = numberBuffer.toString();
            k_aok_a[1].setCurrentPalette(1);
            sprite = k_aok_a[1];
            graphics = GameEngine.graphics;
            int var13 = DeviceConfig.screenWidth - 5 - menuSprites[74].getFrameWidth(k_i_dg);
            String text4 = text3;
            Graphics g4 = graphics;
            sprite.drawString(g4, text4, var13, 25, 24, true);
        }
    }

    private static void drawDriftScore() {
        if (gameState == 42) {
            char var0 = '\u0000';
            var0 = GameEngine.getString(81).toCharArray()[0];
            formatThousands(driftScore, var0, k_z_M);
            k_aok_a[1].setCurrentPalette(1);
            AnimatedSprite sprite = k_aok_a[1];
            Graphics graphics = GameEngine.graphics;
            String string = GameEngine.getString(48) + numberBuffer.toString();
            int var4 = DeviceConfig.screenWidth >> 1;
            int var5 = DeviceConfig.screenHeight >> 1;
            int var6 = var4;
            String text = string;
            Graphics g = graphics;
            sprite.drawString(g, text, var6, var5, 17, true);
        }
    }

    private static void drawStopAndGoLight() {
        if (gameState == 42) {
            if (isStopAndGoPenaltyActive) {
                GameEngine.setTranslucentFillColor(Integer.MIN_VALUE);
                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            }

            AnimatedSprite sprite = menuSprites[42];
            int stopAndGoLightFrame2 = stopAndGoLightFrame;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, stopAndGoLightFrame2, 120, 100, 0, 0, 0);
        }
    }

    private static void drawLastButNotLeastScore() {
        if (gameState == 42) {
            char var0 = '\u0000';
            var0 = GameEngine.getString(81).toCharArray()[0];
            formatThousands(lastButNotLeastScore, var0, k_z_M);
            String string = GameEngine.getString(48) + numberBuffer.toString();
            k_aok_a[1].setCurrentPalette(1);
            AnimatedSprite sprite = k_aok_a[1];
            int var3 = DeviceConfig.screenWidth >> 1;
            int var4 = DeviceConfig.screenHeight >> 1;
            int var5 = var3;
            String text = string;
            Graphics graphics = GameEngine.graphics;
            sprite.drawString(graphics, text, var5, var4, 17, true);
        }
    }

    private static void km_bt_505() {
        if (gameState == 42) {
            AnimatedSprite sprite = menuSprites[13];
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 3, 70, 130, 0, 0, 0);
            formatTime(maybeEventTimerEvent9, true, true, false);
            String text;
            int var3 = (text = numberBuffer.toString()).indexOf(46);
            k_aok_a[1].setCurrentPalette(1);
            sprite = k_aok_a[1];
            Graphics graphics2 = GameEngine.graphics;
            String text2 = text.substring(0, var3 + 1);
            Graphics g = graphics2;
            sprite.drawString(g, text2, 85, 135, 20, true);
            k_aok_a[1].setCurrentPalette(1);
            sprite = k_aok_a[1];
            graphics2 = GameEngine.graphics;
            String text3 = text.substring(var3 + 1);
            Graphics g2 = graphics2;
            sprite.drawString(g2, text3, 133, 135, 20, true);
        }
    }

    private static void km_aN_340(int var0) {
        hazardAnimationId = -1;
        movingHazardSpeedA = 20;
        movingHazardSpeedB = -20;
        short var1 = 1000;
        switch (var0) {
            case 0:
                hazardAnimationId = 2;
                movingHazardObjectType = 6;
                break;
            case 1:
                hazardAnimationId = 5;
                movingHazardObjectType = 6;
                break;
            case 2:
                hazardAnimationId = 4;
                movingHazardObjectType = 6;
                break;
            case 3:
                hazardAnimationId = 3;
                movingHazardObjectType = 6;
                hazardEffectAnimators = new AlphaSpriteAnimator[5];

                for (int var2 = 0; var2 < 5; var2++) {
                    AlphaSpriteFrameCache.km_b_422(27, 8 + var2, 1);
                    hazardEffectAnimators[var2] = new AlphaSpriteAnimator(false);
                    hazardEffectAnimators[var2].start(27, 8 + var2, 1000, 0);
                }

                movingHazardSpeedA >>= 1;
                movingHazardSpeedB >>= 1;
                break;
            case 4:
                movingHazardObjectType = 6;
                break;
            case 5:
                hazardAnimationId = 6;
                movingHazardObjectType = 6;
                break;
            case 6:
                hazardAnimationId = 13;
                movingHazardObjectType = 6;
                var1 = 7000;
                break;
            default:
                hazardAnimationId = -1;
                movingHazardObjectType = 6;
        }

        movingHazardLateralB = roadHalfWidth;
        movingHazardLateralA = -roadHalfWidth;
        if (hazardAnimationId >= 0) {
            SpriteFrameCache.km_b_422(27, hazardAnimationId, 6);
            movingHazardAnimator = new SpriteAnimator(false);
            movingHazardAnimator.start(27, hazardAnimationId, var1, -1);
        }
    }

    static void releaseTrackHazard() {
        SpriteFrameCache.km_b_419(27, hazardAnimationId);
        movingHazardAnimator = null;

        for (int var0 = 0; var0 < 5; var0++) {
            AlphaSpriteFrameCache.km_c_522(27, 8 + var0);
        }

        hazardEffectAnimators = null;
    }

    private static void loadBoostPadImages() {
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
        } catch (Exception e) {
        }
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

    private static void drawBoostPad(int var0, int var1, boolean var2) {
        int laneWidth2 = laneWidth;
        short var4 = 1024;
        if (var2) {
            laneWidth2 <<= 1;
            var4 = 2048;
        }

        int var5 = slotCameraX[var1];
        int var6 = slotCameraX[var1 + 1];
        int var7 = slotCameraDepth[var1];
        int var8 = slotCameraDepth[var1 + 1];
        int var9 = maybeSlotCameraY[var1];
        int var10 = maybeSlotCameraY[var1 + 1];
        int var11 = var5 - var6 << DeviceConfig.fixedPointShift >> DeviceConfig.fixedPointShift;
        int var12 = var7 - var8 << DeviceConfig.fixedPointShift >> DeviceConfig.fixedPointShift;
        int var13 = var9 - var10 << DeviceConfig.fixedPointShift >> DeviceConfig.fixedPointShift;
        int var14 = var5;
        int var15 = var7;
        int var16 = var9;
        int var17 = var7 - (var12 * 80 >> DeviceConfig.fixedPointShift);
        int var18 = var5 - (var11 * (var4 - 80) >> DeviceConfig.fixedPointShift);
        int var19 = var7 - (var12 * (var4 - 80) >> DeviceConfig.fixedPointShift);
        int var20 = var9 - (var13 * (var4 - 80) >> DeviceConfig.fixedPointShift);
        int var21 = var7 - (var12 * var4 >> DeviceConfig.fixedPointShift);
        int var22 = laneWidth2 >> 1;
        int var23 = var0 - var22 + var18;
        int var24 = var0 + var22 + var18;
        int var25 = var0 - var22 + var14;
        int var26 = var0 + var22 + var14;
        int var27 = 0;
        if (var21 > 200 && var15 != 0 && var19 != 0 && var17 != 0) {
            int var28 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var15;
            int var29 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var19;
            var23 = screenCenterX + (var23 * var29 >> DeviceConfig.fixedPointShift);
            var24 = screenCenterX + (var24 * var29 >> DeviceConfig.fixedPointShift);
            var25 = screenCenterX + (var25 * var28 >> DeviceConfig.fixedPointShift);
            var26 = screenCenterX + (var26 * var28 >> DeviceConfig.fixedPointShift);
            var27 = CameraHorizonPresets.MODE0_VALUE - (var16 * var28 >> DeviceConfig.fixedPointShift);
            int var30 = CameraHorizonPresets.MODE0_VALUE - (var20 * var29 >> DeviceConfig.fixedPointShift);
            if (var2) {
                maybeDrawBackgroundImageSpan(k_aai_i[2], 0, var30, var27, var23, var24, var25, var26, 0, 0, 0, -1);
                return;
            }

            int var31 = raceFrameCount >> 4 & 1;
            var31 = Math.max(0, Math.min(var31, 1));
            maybeDrawBackgroundImageSpan(k_aai_i[var31], 0, var30, var27, var23, var24, var25, var26, 0, 0, 0, -1);
        }
    }

    private static void createHazeGradientImage(int var0, int var1, int var2) {
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

        k_image_a = null;
        if (getRaceTrackIndex(var0) == 3 || getRaceTrackIndex(var0) == 6) {
            int[] ints = new int[var1 * var2];

            for (int var4 = 0; var4 < var1; var4++) {
                for (int var5 = 0; var5 < var2; var5++) {
                    int var6 = lerpFixed(0, 170, GameEngine.FIXED_ONE * var5 / var2);
                    int var7 = var1 * var5 + var4;
                    ints[var7] = 16777215;
                    ints[var7] |= var6 << 24;
                }
            }

            k_image_a = Image.createRGBImage(ints, var1, var2, true);
        }

        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    private static void drawVehicleStats(int var0, int var1) {
        k_aok_a[1].setCurrentPalette(1);
        AnimatedSprite sprite = k_aok_a[1];
        Graphics graphics = GameEngine.graphics;
        String string = GameEngine.getString(189);
        int var5 = var1;
        int var6 = var0;
        String text = string;
        Graphics g = graphics;
        sprite.drawString(g, text, var6, var5, 40, true);
        sprite = k_aok_a[1];
        graphics = GameEngine.graphics;
        string = GameEngine.getString(187);
        int var9 = var1 + 15;
        int var10 = var0;
        String text2 = string;
        Graphics g2 = graphics;
        sprite.drawString(g2, text2, var10, var9, 40, true);
        sprite = k_aok_a[1];
        graphics = GameEngine.graphics;
        string = GameEngine.getString(188);
        int var13 = var1 + 30;
        int var14 = var0;
        String text3 = string;
        Graphics g3 = graphics;
        sprite.drawString(g3, text3, var14, var13, 40, true);
        int var17 = var0 + 5;
        int var18 = var1 - 8;
        int var19 = k_i_U * 3;
        int var20 = k_ai_ag[var19] * 46 / 9;
        int var21 = k_ai_ag[var19 + 1] * 46 / 9;
        int var22 = k_ai_ag[var19 + 2] * 46 / 9;
        sprite = menuSprites[7];
        int var23 = var18;
        int var24 = var17;
        Graphics graphics2 = GameEngine.graphics;
        sprite.drawFrame(graphics2, 2, var24, var23, 0, 0, 0);
        sprite = menuSprites[7];
        int var26 = var18 + 15;
        int var27 = var17;
        Graphics graphics3 = GameEngine.graphics;
        sprite.drawFrame(graphics3, 2, var27, var26, 0, 0, 0);
        sprite = menuSprites[7];
        int var29 = var18 + 30;
        int var30 = var17;
        Graphics graphics4 = GameEngine.graphics;
        sprite.drawFrame(graphics4, 2, var30, var29, 0, 0, 0);
        GameEngine.graphics.setClip(var17, var18, var20, 8);
        sprite = menuSprites[7];
        int var32 = 3 + (k_ai_ag[var19] >= 5 ? 1 : 0);
        int var33 = var18;
        int var34 = var17;
        int var35 = var32;
        Graphics graphics5 = GameEngine.graphics;
        sprite.drawFrame(graphics5, var35, var34, var33, 0, 0, 0);
        GameEngine.graphics.setClip(var17, var18 + 15, var21, 8);
        sprite = menuSprites[7];
        int var37 = 3 + (k_ai_ag[var19 + 1] >= 5 ? 1 : 0);
        int var38 = var18 + 15;
        int var39 = var17;
        int var40 = var37;
        Graphics graphics6 = GameEngine.graphics;
        sprite.drawFrame(graphics6, var40, var39, var38, 0, 0, 0);
        GameEngine.graphics.setClip(var17, var18 + 30, var22, 8);
        sprite = menuSprites[7];
        int var42 = 3 + (k_ai_ag[var19 + 2] >= 5 ? 1 : 0);
        int var43 = var18 + 30;
        int var44 = var17;
        int var45 = var42;
        Graphics graphics7 = GameEngine.graphics;
        sprite.drawFrame(graphics7, var45, var44, var43, 0, 0, 0);
        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        sprite = menuSprites[7];
        int var47 = var17 + var20;
        int var48 = var18;
        int var49 = var47;
        Graphics graphics8 = GameEngine.graphics;
        sprite.drawFrame(graphics8, 5, var49, var48, 0, 0, 0);
        sprite = menuSprites[7];
        int var51 = var17 + var21;
        int var52 = var18 + 15;
        int var53 = var51;
        Graphics graphics9 = GameEngine.graphics;
        sprite.drawFrame(graphics9, 5, var53, var52, 0, 0, 0);
        sprite = menuSprites[7];
        int var55 = var17 + var22;
        int var56 = var18 + 30;
        int var57 = var55;
        Graphics graphics10 = GameEngine.graphics;
        sprite.drawFrame(graphics10, 5, var57, var56, 0, 0, 0);
    }

    private static void drawWeatherType1() throws Exception {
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
                AnimatedSprite sprite = menuSprites[70];
                int var8 = 0 + var4;
                int var9 = var5;
                int var10 = var6;
                int var11 = var8;
                Graphics graphics = GameEngine.graphics;
                sprite.drawFrame(graphics, var11, var10, var9, 0, 0, 0);
            }
        }
    }

    private static void km_bx_509() {
        k_z_O = true;
        weatherTimer = 0;
    }

    private static void km_by_510() {
        km_bz_511();
    }

    private static void km_bz_511() {
        if (weatherTimer > 0) {
            weatherTimer = weatherTimer - frameDeltaFixed;
            if (weatherTimer < 0) {
                weatherTimer = 0;
            }
        }
    }

    private static void km_bA_462() {
        if (k_z_O) {
            try {
                switch (k_i_cB) {
                    case 0:
                        break;
                    case 1:
                        drawWeatherType1();
                    case 2:
                    case 3:
                    default:
                        return;
                }
            } catch (Exception e) {
                new StringBuffer().append("Draw Weather: ").append(e);
            }
        }
    }

    static int km_q_694(int var0) {
        int var1 = -roadHalfWidth;
        if ((segmentRoadFlags[var0] & 1) != 0) {
            var1 += laneWidth;
        }

        if ((segmentRoadFlags[var0] >>> 2 & 3) != 0) {
            var1 -= shoulderWidth;
        }

        if ((segmentSurfaceStyle[var0] & 192) == 64 && getRaceTrackIndex(currentRaceIndex) == 4) {
            var1 -= 512;
        }

        return var1;
    }

    static int km_r_700(int var0) {
        int roadHalfWidth2 = roadHalfWidth;
        if ((segmentRoadFlags[var0] >>> 1 & 1) != 0) {
            roadHalfWidth2 -= laneWidth;
        }

        if ((segmentRoadFlags[var0] >>> 4 & 3) != 0) {
            roadHalfWidth2 += shoulderWidth;
        }

        if ((segmentSurfaceStyle[var0] & 192) == 64 && getRaceTrackIndex(currentRaceIndex) == 4) {
            roadHalfWidth2 += 512;
        }

        return roadHalfWidth2;
    }

    static boolean maybeMoveLaterallyWithWalls(int var0, int var1, int var2, int var3, int var4, boolean var5) {
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        byte var10 = 0;
        boolean var11 = false;
        int var12 = -roadHalfWidth - shoulderWidth - cameraDistanceBehind;
        int var13 = roadHalfWidth + shoulderWidth + cameraDistanceBehind;

        while (true) {
            int var14 = var1 + var3;
            if (!var5) {
                var6 = km_q_694(var0);
                var7 = km_r_700(var0);
                if (var14 > var7) {
                    var11 = true;
                    if (var3 > 0) {
                        var4 = var4 * (var7 - var1) / var3;
                        var3 = var7 - var1;
                    } else {
                        var3 = var7 - var1;
                        var4 = 0;
                    }
                } else if (var14 < var6) {
                    var11 = true;
                    if (var3 < 0) {
                        var4 = var4 * (var6 - var1) / var3;
                        var3 = var6 - var1;
                    } else {
                        var3 = var6 - var1;
                        var4 = 0;
                    }
                }

                if (var11) {
                    var14 = var1 + var3;
                }
            }

            if (var3 == 0 && var4 == 0) {
                resultProgress = var2;
                resultLateral = var1;
                resultSegment = var0;
                return var11;
            }

            int var15;
            if ((var15 = var2 + var4) < 0) {
                if (var10 > 0) {
                    new StringBuffer()
                        .append("Move Exception! original x: ")
                        .append(var1)
                        .append(" y: ")
                        .append(var2)
                        .append(" seg: ")
                        .append(var0)
                        .append(" dstX: ")
                        .append(var14)
                        .append(" dstY: ")
                        .append(var15)
                        .append(" isCamera: ")
                        .append(var5);
                    resultProgress = var2;
                    resultLateral = var1;
                    resultSegment = var0;
                    return var11;
                }

                var10 = -1;
                if (var4 < 0) {
                    int var16 = var3 * (var2 + 1) / var4;
                    var3 += var16;
                    var1 -= var16;
                    var4 += var2 + 1;
                    var2 = 0;
                }

                int var17 = previousSegment(var0);
                int var18;
                if ((var18 = segmentCurve[var0]) == 0) {
                    var2 += 1023;
                } else {
                    convertToSegmentFrame(var1, var2, var0, var17);
                    var1 = convertedLateral;
                    var2 = convertedProgress;
                    int var19 = GameEngine.cos(var18);
                    int var20 = GameEngine.cos(var18 - GameEngine.ANGLE_90);
                    var4 = GameEngine.fixedToInt((var3 = GameEngine.fixedToInt(var3 * var19 - var4 * var20)) * var20 + var4 * var19);
                }

                var0 = var17;
            } else {
                if (var10 < 0) {
                    resultProgress = var15;
                    resultLateral = var14;
                    resultSegment = var0;
                    return var11;
                }

                var10 = 1;
                int var21 = nextSegment(var0);
                int var22 = segmentCurve[var21];
                int var23 = 1024;
                int var24 = 0;
                if (var22 != 0) {
                    var6 = var12;
                    var7 = var13;
                    var24 = GameEngine.cos(var22 - GameEngine.ANGLE_90);
                    if (var22 > 0) {
                        var23 = 1024 - GameEngine.fixedToInt((-roadHalfWidth - var6) * var24);
                    } else {
                        var23 = 1024 - GameEngine.fixedToInt((var7 - roadHalfWidth) * -var24);
                    }
                }

                if (var15 < var23) {
                    resultProgress = var15;
                    resultLateral = var14;
                    resultSegment = var0;
                    return var11;
                }

                if (var22 != 0) {
                    var8 = var23;
                    var9 = var23;
                    if (var22 > 0) {
                        var9 = 1024 + GameEngine.fixedToInt((roadHalfWidth + var7) * var24);
                    } else {
                        var8 = 1024 + GameEngine.fixedToInt((roadHalfWidth - var6) * -var24);
                    }

                    switch (GameEngine.intersectSegments(var1, var2, var14, var15, var6, var8, var7, var9)) {
                        case -1:
                        case 1:
                            int var25 = var14 - GameEngine.intersectionX;
                            var4 = var15 - GameEngine.intersectionY;
                            int var26 = GameEngine.cos(-var22);
                            int var27 = -var24;
                            var4 = GameEngine.fixedToInt((var3 = GameEngine.fixedToInt(var25 * var26 - var4 * var27)) * var27 + var4 * var26);
                            var1 = GameEngine.intersectionX;
                            var2 = 0;
                            var0 = var21;
                            break;
                        case 0:
                            resultProgress = var15;
                            resultLateral = var14;
                            resultSegment = var0;
                            return var11;
                    }
                } else {
                    if (var4 > 0) {
                        int var28 = (1024 - var2) * var3 / var4;
                        var1 += var28;
                        var3 -= var28;
                        var4 -= 1024 - var2;
                        var2 = 0;
                    } else {
                        var2 -= 1024;
                    }

                    var0 = var21;
                }
            }
        }
    }

    static boolean moveByHeading(int var0, int var1, int var2, int var3, int var4, boolean var5, boolean var6) {
        int var7 = GameEngine.fixedMultiply(GameEngine.cos(var4 - GameEngine.ANGLE_90), var3);
        int var8 = GameEngine.fixedToInt(GameEngine.cos(var4 < 0 ? var4 + GameEngine.ANGLE_FULL_CIRCLE : var4) * var3);
        if (!var5 && var6 && (var1 > 1024 && var7 > 0 || var1 < -1024 && var7 < 0)) {
            var7 = 0;
        }

        return maybeMoveLaterallyWithWalls(var0, var1, var2, var7, var8, var5);
    }

    static void convertToSegmentFrame(int var0, int var1, int var2, int var3) {
        int var4 = var2;

        while (var4 != var3) {
            int var5;
            if ((var5 = var4 - 1) < 0) {
                var5 += segmentCount;
            }

            if (segmentCurve[var4] != 0) {
                int var6 = GameEngine.cos(segmentCurve[var4]);
                int var7 = GameEngine.tan(segmentCurve[var4]);
                int var8 = 0;
                if (var6 != 0) {
                    var8 = GameEngine.fixedDivide(var1, var6);
                }

                var0 += GameEngine.fixedToInt(-var7 * var1);
                if (segmentCurve[var4] > 0) {
                    var1 = GameEngine.fixedToInt((roadHalfWidth + var0) * var7) + 1024 + var8;
                } else {
                    var1 = GameEngine.fixedToInt((var0 - roadHalfWidth) * var7) + 1024 + var8;
                }
            } else {
                var1 += 1024;
            }

            var4 = var5;
        }

        convertedLateral = var0;
        convertedProgress = var1;
    }

    private static final void loadTrackOutline(int var0) {
        int var1 = GameEngine.fixedDivide(k_i_cO, k_i_cK);
        GameEngine.openPack("/13");
        GameEngine.openPackEntry(var0);
        if (k_aaai_c == null) {
            k_aaai_c = new int[8][3][];
        }

        k_aaai_c[var0][0] = new int[36];
        k_aaai_c[var0][1] = new int[36];
        k_aaai_c[var0][2] = new int[36];

        for (int var2 = 0; var2 < 36; var2++) {
            k_aaai_c[var0][0][var2] = GameEngine.readShortLE();
            int var3 = GameEngine.fixedMultiply(readSignedByte() << DeviceConfig.fixedPointShift, var1);
            k_aaai_c[var0][1][var2] = var3;
            var3 = GameEngine.fixedMultiply(readSignedByte() << DeviceConfig.fixedPointShift, var1);
            k_aaai_c[var0][2][var2] = var3;
        }

        GameEngine.closePackStream();
    }

    private static void unloadTrackOutlines() {
        k_aaai_c = (int[][][])null;
    }

    private static void km_i_630(int var0, int var1, int var2, int var3) {
        drawTrackOutlineEx(var0, var1, var2, k_i_cL, k_i_cM >> 1, k_i_cM >> 1, var3, false);
    }

    private static void drawTrackOutlineEx(int var0, int var1, int var2, int var3, int var4, int var5, int var6, boolean var7) {
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int[][] ints = k_aaai_c[var0];
        if (var7) {
            var11 = (var6 & 0xFF0000) >> 16;
            var12 = (var6 & 0xFF00) >> 8;
            var13 = var6 & 0xFF;
        }

        for (int var15 = 0; var15 <= 36; var15++) {
            int var16 = var15 % 36;
            int var17 = (GameEngine.totalElapsedMs >> 4) + ints[0][var16];
            int var18 = ints[1][var16];
            int var19 = ints[2][var16];
            int var20 = GameEngine.fixedMultiply(var18, GameEngine.cos(var17 - GameEngine.ANGLE_90));
            int var21 = var19;
            int var22 = GameEngine.fixedMultiply(var18, GameEngine.cos(var17));
            int var23 = GameEngine.fixedMultiply(var21, GameEngine.cos(k_i_cN));
            int var24 = k_i_cN;
            var23 = GameEngine.subtractInt(var23, GameEngine.fixedMultiply(var22, GameEngine.cos(k_i_cN - GameEngine.ANGLE_90)));
            int var25 = k_i_cN;
            var21 = GameEngine.addInt(
                GameEngine.fixedMultiply(var23, GameEngine.cos(k_i_cN - GameEngine.ANGLE_90)), GameEngine.fixedMultiply(var22, GameEngine.cos(k_i_cN))
            );
            int var26 = GameEngine.addInt(var3, var22);
            if (var22 == 0) {
                var22 = GameEngine.FIXED_HALF;
            }

            var20 = GameEngine.fixedDivide(GameEngine.fixedMultiply(var20, var4), var26);
            var21 = GameEngine.fixedDivide(GameEngine.fixedMultiply(var21, var5), var26);
            var20 = var1 + GameEngine.fixedToInt(var20);
            var21 = var2 - GameEngine.fixedToInt(var21);
            if (var15 > 0) {
                if (var7) {
                    var10 = lerpFixed(GameEngine.FIXED_HALF, GameEngine.FIXED_ONE, GameEngine.fixedDivide(var22, k_i_cM));
                    GameEngine.setColorRgbPlain(
                        GameEngine.fixedToInt(var11 * var10), GameEngine.fixedToInt(var12 * var10), GameEngine.fixedToInt(var13 * var10)
                    );
                } else {
                    GameEngine.graphics.setColor(var6);
                }

                GameEngine.graphics.drawLine(var8, var9 - 1, var20, var21 - 1);
                GameEngine.graphics.drawLine(var8, var9, var20, var21);
                GameEngine.graphics.drawLine(var8, var9 + 1, var20, var21 + 1);
                GameEngine.graphics.drawLine(var8 + 1, var9, var20 + 1, var21);
            }

            var8 = var20;
            var9 = var21;
        }
    }

    private static void km_bC_464() {
        if (k_image_b == null) {
            k_image_b = Image.createImage(DeviceConfig.screenWidth, KIfc_r.k_i_fl);
            k_graphics_a = k_image_b.getGraphics();
            km_a_217(k_graphics_a, 0, -50, 0);
            GameEngine.graphics.drawImage(k_image_b, 0, 0, 0);
            menuSprites[k_i_dW] = null;
        } else {
            GameEngine.graphics.drawImage(k_image_b, 0, 0, 0);
        }
    }

    private static void km_a_217(Graphics g, int var1, int var2, int var3) {
        boolean var4;
        int var5 = (var4 = getRaceTrackIndex(currentRaceIndex) == 4) && segmentRoadsideImage[playerRacer.segmentIndex << 1] == 1 ? 1 : 0;
        int var6 = k_i_ea;
        if (k_i_ea < k_ai_aI[15]) {
            var6 = k_ai_aI[15];
        }

        if (var5 == 1) {
            g.setColor(k_ai_al[6]);
        } else {
            g.setColor(k_ai_al[5]);
        }

        g.fillRect(0, 0, DeviceConfig.screenWidth, var6 + var2);
        if (getRaceTrackIndex(currentRaceIndex) == 7) {
            int var7 = (raceFrameCount >> 1) % menuSprites[24].paletteCount;
            menuSprites[24].setCurrentPalette(var7);
            AnimatedSprite sprite = menuSprites[24];
            int var9 = k_i_aX >> 1;
            int screenCenterX2 = screenCenterX;
            Graphics g2 = g;
            sprite.drawFrame(g2, 0, screenCenterX2, var9, 0, 0, 0);
            sprite = menuSprites[23];
            int var12 = k_i_aX >> 1;
            int screenCenterX3 = screenCenterX;
            Graphics g3 = g;
            sprite.drawFrame(g3, 0, screenCenterX3, var12, 0, 0, 0);
        }

        if (k_i_dW >= 0) {
            int var15;
            if ((var15 = menuSprites[k_i_dW].getFrameCount()) > 2) {
                if ((raceFrameCount & 2) == 0) {
                    k_i_cP++;
                    if (k_i_cP > var15 - 1) {
                        k_i_cP -= var15 - 1;
                    }
                }
            } else if (var15 > 1) {
                k_i_cP = 1;
            }

            boolean var16 = !var4 && ((raceFrameCount & 2) == 0 && var15 == 2 || var15 > 2);
            int var17 = k_i_dX + (var4 ? var5 : 0);
            AnimatedSprite sprite2 = menuSprites[k_i_dW];
            int var19 = k_i_dZ + var1;
            int var20 = var6 + var2;
            int var21 = var3;
            int var22 = var20;
            int var23 = var19;
            int var24 = var17;
            Graphics g4 = g;
            sprite2.drawFrame(g4, var24, var23, var22, var21, 0, 0);
            if (var16) {
                sprite2 = menuSprites[k_i_dW];
                var19 = k_i_dZ + var1;
                var20 = var6 + var2;
                int var26 = var3;
                int var27 = var20;
                int var28 = var19;
                int var29 = k_i_cP;
                Graphics g5 = g;
                sprite2.drawFrame(g5, var29, var28, var27, var26, 0, 0);
            }

            if (k_i_dZ + var1 > 0) {
                sprite2 = menuSprites[k_i_dW];
                var19 = k_i_dZ + var1 - k_i_eb;
                var20 = var6 + var2;
                int var31 = var3;
                int var32 = var20;
                int var33 = var19;
                int var34 = var17;
                Graphics g6 = g;
                sprite2.drawFrame(g6, var34, var33, var32, var31, 0, 0);
                if (var16) {
                    sprite2 = menuSprites[k_i_dW];
                    var19 = k_i_dZ + var1 - k_i_eb;
                    var20 = var6 + var2;
                    int var36 = var3;
                    int var37 = var20;
                    int var38 = var19;
                    int var39 = k_i_cP;
                    Graphics g7 = g;
                    sprite2.drawFrame(g7, var39, var38, var37, var36, 0, 0);
                }
            } else if (k_i_dZ + var1 + k_i_eb < DeviceConfig.screenWidth) {
                sprite2 = menuSprites[k_i_dW];
                var19 = k_i_dZ + var1 + k_i_eb;
                var20 = var6 + var2;
                int var41 = var3;
                int var42 = var20;
                int var43 = var19;
                int var44 = var17;
                Graphics g8 = g;
                sprite2.drawFrame(g8, var44, var43, var42, var41, 0, 0);
                if (var16) {
                    sprite2 = menuSprites[k_i_dW];
                    var19 = k_i_dZ + var1 + k_i_eb;
                    var20 = var6 + var2;
                    int var46 = var3;
                    int var47 = var20;
                    int var48 = var19;
                    int var49 = k_i_cP;
                    Graphics g9 = g;
                    sprite2.drawFrame(g9, var49, var48, var47, var46, 0, 0);
                }
            }
        }

        if (k_image_a != null) {
            int width = k_image_a.getWidth();
            int var52 = DeviceConfig.screenWidth / width;

            for (int var53 = 0; var53 < var52; var53++) {
                g.drawImage(k_image_a, var53 * width, var6 - 20, 0);
            }
        }
    }

    private static void km_bD_465() throws Exception {
        while (k_i_k < 131 && !raceSpriteFlags[k_i_k << 2]) {
            k_i_k++;
            k_i_n++;
        }

        if (k_i_k < 131) {
            km_c_531(k_i_k, false);
            k_i_k++;
            k_i_j--;
        } else {
            k_i_k = 0;
            GameEngine.closePackStream();
        }
    }

    private static void prepareRaceSprites() {
        for (int var0 = 0; var0 < 131; var0++) {
            if (raceSpriteFlags[var0 << 2]) {
                if (raceSpriteFlags[(var0 << 2) + 1]) {
                    AlphaSpriteFrameCache.prepareAnimationImpl(var0, 0, null, 6, true, true);
                } else if (raceSpriteFlags[(var0 << 2) + 2]) {
                    AnimatedSprite sprite;
                    int var2 = (sprite = raceSprites[var0]).getFrameCount();

                    for (int var3 = 0; var3 < var2; var3++) {
                        AlphaSpriteFrameCache.prepareFrameWithMode(var0, var3, null, true, false);
                    }
                } else {
                    AnimatedSprite sprite2;
                    int var5 = (sprite2 = raceSprites[var0]).getFrameCount();

                    for (int var6 = 0; var6 < var5; var6++) {
                        AlphaSpriteFrameCache.prepareFrameWithMode(var0, var6, null, true, true);
                    }
                }
            }
        }
    }

    private static final void readScenerySets() throws Exception {
        k_i_dR = GameEngine.readShortLE();
        if (k_i_dR > 0) {
            k_ai_aK = new int[k_i_dR];
            k_aaas_a = new short[k_i_dR][][];
            k_aas_f = new short[k_i_dR][];

            for (int var0 = 0; var0 < k_i_dR; var0++) {
                int var1;
                if ((var1 = GameEngine.readByte() & 0xFF) > 0) {
                    k_aas_f[var0] = new short[var1 * 2];

                    for (int var2 = 0; var2 < k_aas_f[var0].length; var2++) {
                        k_aas_f[var0][var2] = (short)GameEngine.readShortLE();
                    }
                }

                k_ai_aK[var0] = GameEngine.readByte() & 0xFF;
                k_aaas_a[var0] = new short[k_ai_aK[var0]][];
                int var3 = 0;

                for (int var4 = 0; var4 < k_ai_aK[var0]; var4++) {
                    byte var5;
                    if ((var5 = (byte)(GameEngine.readByte() & 0xFF)) == 0) {
                        k_aaas_a[var0][var4] = new short[4];
                        k_aaas_a[var0][var4][0] = var5;
                        k_aaas_a[var0][var4][1] = (short)(GameEngine.readByte() & 0xFF);
                        k_aaas_a[var0][var4][2] = (short)(GameEngine.readByte() & 0xFF);
                        k_aaas_a[var0][var4][3] = (short)(GameEngine.readByte() & 0xFF);
                        var3 = (k_aaas_a[var0][var4][1] << 16) + (k_aaas_a[var0][var4][2] << 8) + k_aaas_a[var0][var4][3];
                    } else if (var5 == 1) {
                        k_aaas_a[var0][var4] = new short[9];
                        k_aaas_a[var0][var4][0] = var5;
                        k_aaas_a[var0][var4][2] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][3] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][4] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][5] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][6] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][7] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][8] = (short)GameEngine.readShortLE();
                    } else if (var5 == 2) {
                        k_aaas_a[var0][var4] = new short[12];
                        k_aaas_a[var0][var4][0] = var5;
                        k_aaas_a[var0][var4][2] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][3] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][4] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][5] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][6] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][7] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][8] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][9] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][10] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][11] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][1] = (short)GameEngine.readShortLE();
                        if ((k_aaas_a[var0][var4][1] & 4096) != 0) {
                            markSpriteForRaceEx(var3 & 0xFF, false, true);
                        }
                    } else if (var5 == 3) {
                        k_aaas_a[var0][var4] = new short[9];
                        k_aaas_a[var0][var4][0] = var5;
                        k_aaas_a[var0][var4][2] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][3] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][4] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][5] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][6] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][7] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][8] = (short)GameEngine.readShortLE();
                    } else if (var5 == 6) {
                        k_aaas_a[var0][var4] = new short[12];
                        k_aaas_a[var0][var4][0] = var5;
                        k_aaas_a[var0][var4][8] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][2] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][3] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][4] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][5] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][6] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][7] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][9] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][1] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][10] = (short)GameEngine.readShortLE();
                        k_aaas_a[var0][var4][11] = (short)GameEngine.readShortLE();
                        markSpriteForRace(k_aaas_a[var0][var4][8] & 255, k_aaas_a[var0][var4][10] > 0);
                    }
                }
            }
        }
    }

    private static final void unloadScenerySets() {
        k_ai_aK = null;
        if (k_aaas_a != null) {
            for (int var0 = 0; var0 < k_aaas_a.length; var0++) {
                if (k_aaas_a[var0] != null) {
                    for (int var1 = 0; var1 < k_aaas_a[var0].length; var1++) {
                        k_aaas_a[var0][var1] = null;
                    }

                    k_aaas_a[var0] = (short[][])null;
                }
            }

            k_aaas_a = (short[][][])null;
        }

        if (k_aas_f != null) {
            for (int var2 = 0; var2 < k_aas_f.length; var2++) {
                k_aas_f[var2] = null;
            }

            k_aas_f = (short[][])null;
        }
    }

    public static final boolean getSceneryCollisionRange(int var0, int var1) {
        int var2 = var0 & 0xFF;
        if ((var0 & 0xFF000000) != -16777216 && k_aas_f[var2] != null) {
            boolean var3;
            if (var3 = (var0 & 2048) != 0) {
                int leftLaneBlockEdge = getLeftLaneBlockEdge(var1);
                sceneryRangeMin = -k_aas_f[var2][1] + leftLaneBlockEdge;
                sceneryRangeMax = -k_aas_f[var2][0] + leftLaneBlockEdge;
            } else {
                int rightLaneBlockEdge = getRightLaneBlockEdge(var1);
                sceneryRangeMin = k_aas_f[var2][0] + rightLaneBlockEdge;
                sceneryRangeMax = k_aas_f[var2][1] + rightLaneBlockEdge;
            }

            return true;
        } else {
            return false;
        }
    }

    private static void drawSceneryObjectIfVisible(int var0, int var1, int var2) {
        if (segmentRoadsideImage[(slotSegmentIndex[var1] << 1) + 1] != 6) {
            drawSceneryObject(var0, var1, var2, var0 & 3072);
        }
    }

    public static boolean isEventObjectForCurrentVariant(int var0) {
        int var1 = (var0 & 3840) >> 8;
        return getRaceVariantIndex(currentRaceIndex) == var1;
    }

    public static int getEventObjectLap(int var0) {
        int var1 = var0 & 0xFF;
        int var2;
        return ((var2 = eventExtraInts[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][var1]) & 32768) != 0
            ? playerRacer.lap
            : (var2 & 28672) >> 12;
    }

    private static void drawEventObject(int var0, int var1) {
        int var2 = (var0 & 3840) >> 8;
        if (getRaceVariantIndex(currentRaceIndex) == var2) {
            int var3 = var0 & 0xFF;
            int var4;
            int var5 = ((var4 = eventExtraInts[getRaceTrackIndex(currentRaceIndex)][getRaceVariantIndex(currentRaceIndex)][var3]) & 28672) >> 12;
            boolean var6 = (var4 & 256) != 0;
            boolean var7 = (var4 & 32768) != 0;
            if ((var5 == playerRacer.lap || var7 || var5 == playerRacer.lap + 1 && playerRacer.segmentIndex + 15 >= segmentCount + slotSegmentIndex[var1])
                && (var6 && k_i_cB == 2 || !var6)) {
                int var8 = var4 & 3072;
                if ((var4 & 0xFF000000) == -16777216) {
                    int var9;
                    switch (var9 = var4 & 0xFF) {
                        case 1:
                            if (selectedEventCategory != 6 || tutorialStep == 4) {
                                drawItemBoxObject(var1, var4);
                            }
                            break;
                        case 2:
                        case 10:
                            if (var9 == 10 ? selectedEventCategory == 6 && tutorialStep < 8 : selectedEventCategory == 6 && tutorialStep < 7) {
                                break;
                            }

                            drawRing(var1, var4, var9 == 10);
                            return;
                        case 3:
                        case 11:
                            if (selectedEventCategory != 6) {
                                int var10 = laneWidth >> 1;
                                int var11 = (var4 & 983040) >> 16;
                                drawBoostPad(var10 + var11 * laneWidth - roadHalfWidth, var1, var9 == 11);
                            }
                            break;
                        case 4:
                        case 5:
                        case 6:
                        case 9:
                        default:
                            return;
                        case 7:
                            if (selectedEventCategory != 6 || tutorialStep >= 8) {
                                drawSceneryObjectIfVisible(7, var1, -2560 + ((var4 & 983040) >> 16 << 9));
                            }
                            break;
                        case 8:
                            drawSceneryObjectIfVisible(8, var1, -1536 + ((var4 & 983040) >> 16 << 9));
                    }
                } else if ((var4 & 0xFF) > 3) {
                    drawSceneryObject(var4, var1, 0, var8);
                }
            }
        }
    }

    private static void drawRing(int var0, int var1, boolean var2) {
        int var3 = (var1 & 983040) >> 16;
        int var4 = -1536 + (var3 << 9);
        int[] ints;
        if ((ints = RaceEffects.projectToScreen(var0, var4, 0, 0)) != null
            && RaceEffects.sharedAnimatorB != null
            && RaceEffects.k_ob_d != null
            && (ringCollectedMask[slotSegmentIndex[var0]] & 1 << var3) == 0) {
            if (var2) {
                RaceEffects.k_ob_d.draw(ints[0], ints[1], Math.min(ints[2], 4096), 0);
                return;
            }

            RaceEffects.sharedAnimatorB.draw(ints[0], ints[1], Math.min(ints[2], 4096), 0);
        }
    }

    private static void drawSceneryObject(int var0, int var1, int var2, int var3) {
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
                short var17;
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
                    byte var29;
                    if (((var29 = (byte)(var26 > var27 ? var26 : var27)) > var28 ? var29 : var28) >= 10) {
                        int var30;
                        int var31;
                        int var32;
                        if ((shorts[1] & 16384) != 0) {
                            var31 = var30 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? k_ai_aF[var1] : k_ai_aG[var1]);
                            var32 = var30;
                        } else {
                            var30 = var2;
                            var31 = var2;
                            var32 = var30;
                        }

                        short var33 = shorts[2];
                        short var34 = shorts[5];
                        short var35 = shorts[8];
                        short var36 = shorts[4];
                        short var37 = shorts[7];
                        short var38 = shorts[10];
                        if (var6) {
                            var30 += -var33 + (var11 * var20 >> 10) + (var8 * var23 >> 10);
                            var31 += -var34 + (var11 * var21 >> 10) + (var8 * var24 >> 10);
                            var32 += -var35 + (var11 * var22 >> 10) + (var8 * var25 >> 10);
                        } else {
                            var30 += var33 + (var11 * var20 >> 10) + (var8 * var23 >> 10);
                            var31 += var34 + (var11 * var21 >> 10) + (var8 * var24 >> 10);
                            var32 += var35 + (var11 * var22 >> 10) + (var8 * var25 >> 10);
                        }

                        int var39 = var36 + (var13 * var20 >> 10) + (var10 * var23 >> 10);
                        int var40 = var37 + (var13 * var21 >> 10) + (var10 * var24 >> 10);
                        int var41 = var38 + (var13 * var22 >> 10) + (var10 * var25 >> 10);
                        int var42 = var38 + (var13 * var20 >> 10) + (var10 * var23 >> 10);
                        drawSceneryPolygon(var30, var26, var39, var31, var27, var40, var32, var28, var41, var42, var5, shorts[1], var3, var18, var19);
                    }
                }
            } else if (shorts[0] == 1) {
                short var43;
                if (((var43 = shorts[8]) != 2 || var1 < 11) && (var43 != 3 || var1 < 7) && (var43 != 4 || var1 >= 11)) {
                    short var44 = shorts[3];
                    short var45 = shorts[6];
                    int var46 = 1024 - var44;
                    int var47 = 1024 - var45;
                    int var48;
                    if ((var48 = (var12 * var44 >> 10) + (var9 * var46 >> 10)) >= 10) {
                        int var49 = (var12 * var45 >> 10) + (var9 * var47 >> 10);
                        int var50;
                        int var51 = var50 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? k_ai_aF[var1] : k_ai_aG[var1]);
                        short var52 = shorts[2];
                        short var53 = shorts[5];
                        short var54 = shorts[4];
                        short var55 = shorts[7];
                        if (var6) {
                            var50 += -var52 + (var11 * var44 >> 10) + (var8 * var46 >> 10);
                            var51 += -var53 + (var11 * var45 >> 10) + (var8 * var47 >> 10);
                        } else {
                            var50 += var52 + (var11 * var44 >> 10) + (var8 * var46 >> 10);
                            var51 += var53 + (var11 * var45 >> 10) + (var8 * var47 >> 10);
                        }

                        int var56 = var54 + (var13 * var44 >> 10) + (var10 * var46 >> 10);
                        int var57 = var55 + (var13 * var45 >> 10) + (var10 * var47 >> 10);
                        var50 = screenCenterX + var50 * maybeCameraPresetParam / var48;
                        var51 = screenCenterX + var51 * maybeCameraPresetParam / var49;
                        var56 = maybeCameraPreset - var56 * maybeCameraPresetParam / var48;
                        var57 = maybeCameraPreset - var57 * maybeCameraPresetParam / var49;
                        if (var50 != var51 || var56 != var57) {
                            if (var50 > var51) {
                                int var58 = var50;
                                var50 = var51;
                                var51 = var58;
                            }

                            if (var56 > var57) {
                                int var59 = var56;
                                var56 = var57;
                                var57 = var59;
                            }

                            int var60 = 0;
                            if (var48 > k_i_dI) {
                                var60 = (var48 - k_i_dI << 8) / (15360 - k_i_dI);
                            }

                            if (var60 != 0) {
                                int var61 = k_i_dH;
                                if (k_i_cB == 1) {
                                    var61 = km_n_675(k_i_cS, (var50 + var51) / 2);
                                }

                                var5 = blendColors(var61, var5, var60);
                            }

                            int var62 = var5;
                            GameEngine.graphics.setColor(var62);
                            fillRectClipped(var50, var56, var51 - var50, var57 - var56);
                        }
                    }
                }
            } else if (shorts[0] == 3) {
                short var63;
                if (((var63 = shorts[8]) != 2 || var1 < 11) && (var63 != 3 || var1 < 7) && (var63 != 4 || var1 >= 11)) {
                    short var64 = shorts[3];
                    short var65 = shorts[6];
                    int var66 = 1024 - var64;
                    int var67 = 1024 - var65;
                    int var68 = (var12 * var64 >> 10) + (var9 * var66 >> 10);
                    int var69 = (var12 * var65 >> 10) + (var9 * var67 >> 10);
                    if (var68 >= 10 || var69 >= 10) {
                        int var70;
                        int var71 = var70 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? k_ai_aF[var1] : k_ai_aG[var1]);
                        short var72 = shorts[2];
                        short var73 = shorts[5];
                        short var74 = shorts[4];
                        short var75 = shorts[7];
                        int var76 = var74 + (var13 * var64 >> 10) + (var10 * var66 >> 10);
                        int var77 = var75 + (var13 * var65 >> 10) + (var10 * var67 >> 10);
                        if (var6) {
                            var70 += -var72 + (var11 * var64 >> 10) + (var8 * var66 >> 10);
                            var71 += -var73 + (var11 * var65 >> 10) + (var8 * var67 >> 10);
                        } else {
                            var70 += var72 + (var11 * var64 >> 10) + (var8 * var66 >> 10);
                            var71 += var73 + (var11 * var65 >> 10) + (var8 * var67 >> 10);
                        }

                        if (var68 < 10) {
                            var70 = var71 - (var71 - var70) * (var69 - 10) / (var69 - var68);
                            var76 = var77 - (var77 - var76) * (var69 - 10) / (var69 - var68);
                            var68 = 10;
                        } else if (var69 < 10) {
                            var71 = var70 - (var70 - var71) * (var68 - 10) / (var68 - var69);
                            var77 = var76 - (var76 - var77) * (var68 - 10) / (var68 - var69);
                            var69 = 10;
                        }

                        var70 = screenCenterX + var70 * maybeCameraPresetParam / var68;
                        var71 = screenCenterX + var71 * maybeCameraPresetParam / var69;
                        var76 = maybeCameraPreset - var76 * maybeCameraPresetParam / var68;
                        var77 = maybeCameraPreset - var77 * maybeCameraPresetParam / var69;
                        if (var70 != var71 || var76 != var77) {
                            int var78 = 0;
                            if (var68 > k_i_dI) {
                                var78 = (var68 - k_i_dI << 8) / (15360 - k_i_dI);
                            }

                            if (var78 != 0) {
                                int var79 = k_i_dH;
                                if (k_i_cB == 1) {
                                    var79 = km_n_675(k_i_cS, (var70 + var71) / 2);
                                }

                                var5 = blendColors(var79, var5, var78);
                            }

                            int var80 = var5;
                            GameEngine.graphics.setColor(var80);
                            drawLineSegment(var70, var76, var71, var77);
                        }
                    }
                }
            } else {
                short var81;
                if (shorts[0] == 6 && ((var81 = shorts[9]) != 2 || var1 < 11) && (var81 != 3 || var1 < 7) && (var81 != 4 || var1 >= 11)) {
                    short var82 = shorts[3];
                    short var83 = shorts[6];
                    int var84;
                    if ((var84 = slotCameraDepth[var1] + var82) >= 10) {
                        int var85 = shorts[8] & 255;
                        short var86 = shorts[2];
                        short var87 = shorts[5];
                        short var88 = shorts[4];
                        int var89;
                        int var90;
                        if (var6) {
                            var89 = (var2 != 0 ? roadHalfWidth + var2 : k_ai_aF[var1]) - var86 + var11 * var82 / 1024 + var8 * (1024 - var82) / 1024;
                            var90 = (var2 != 0 ? roadHalfWidth + var2 : k_ai_aF[var1]) - var87 + var11 * var83 / 1024 + var8 * (1024 - var83) / 1024;
                        } else {
                            var89 = (var2 != 0 ? roadHalfWidth + var2 : k_ai_aG[var1]) + var86 + var11 * var82 / 1024 + var8 * (1024 - var82) / 1024;
                            var90 = (var2 != 0 ? roadHalfWidth + var2 : k_ai_aG[var1]) + var87 + var11 * var83 / 1024 + var8 * (1024 - var83) / 1024;
                        }

                        int var91 = maybeSlotCameraY[var1 + 1] * var82 / 1024 + maybeSlotCameraY[var1] * (1024 - var82) / 1024;
                        int var92 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var84;
                        int var93;
                        int var94 = Math.abs(var93 = var90 - var89) * var92;
                        var89 = screenCenterX + (var89 * var92 >> DeviceConfig.fixedPointShift);
                        var90 = screenCenterX + (var90 * var92 >> DeviceConfig.fixedPointShift);
                        var91 = maybeCameraPreset - GameEngine.fixedToInt(var91 * var92);
                        if (shorts[10] != 0) {
                            int var95 = shorts[11] & 15;
                            int var96 = shorts[10];
                            int var97 = GameEngine.totalElapsedMs % var96;
                            if (var95 == 1 && gameState == 41 && raceStartPhase < 3) {
                                var97 = 0;
                            } else if (var95 == 1 && gameState != 41) {
                                var97 = var96 - 1;
                            } else if (var95 == 1) {
                                var96 = 4000;
                                var97 = 4000 - (startCountdownRemainingMs + countdownTimerMs);
                                var96++;
                            }

                            int var98;
                            if ((var98 = var94 / AlphaSpriteFrameCache.getFrameMetric(var85, 0, 0, GameEngine.FIXED_ONE, true)) > GameEngine.FIXED_ONE) {
                                var91 -= var88 * var92 / var98;
                            } else {
                                var91 -= var88 * var92 >> DeviceConfig.fixedPointShift;
                            }

                            int var99;
                            if (var7) {
                                if (var6) {
                                    int var100 = var90;
                                    var99 = Math.max(var89, var100);
                                } else {
                                    int var101 = var90;
                                    var99 = Math.min(var89, var101);
                                }
                            } else {
                                int var102 = var90;
                                var99 = Math.min(var89, var102);
                            }

                            AlphaSpriteFrameCache.drawAnimation(var85, 0, var98, var99, var91, var7 ? 1 : 0, var97, var96, true, false);
                        } else {
                            int var103 = 0;
                            short var104;
                            if (((var104 = shorts[11]) & 15) == 2) {
                                int var105 = var104 >> 4;
                                int var106 = racerTotalTimes[racers[(var105 - 1) / 7].racerId];
                                var105 = (var105 - 1) % 7 + 1;
                                int var107 = (Math.abs(var106) & GameEngine.FIXED_ONE - 1) * 999 / GameEngine.FIXED_ONE;
                                int var108;
                                int var109 = (var108 = Math.abs(var106) >> DeviceConfig.fixedPointShift) / 60;
                                var108 %= 60;
                                switch (var105) {
                                    case 1:
                                        var103 = var109 / 10;
                                        break;
                                    case 2:
                                        var103 = var109 % 10;
                                        break;
                                    case 3:
                                        var103 = var108 / 10;
                                        break;
                                    case 4:
                                        var103 = var108 % 10;
                                        break;
                                    case 5:
                                        var103 = var107 / 100;
                                        break;
                                    case 6:
                                        var103 = var107 % 100 / 10;
                                        break;
                                    case 7:
                                        var103 = var107 % 10;
                                }

                                var103++;
                            }

                            int var110;
                            if ((var110 = var94 / AlphaSpriteFrameCache.getFrameMetric(var85, var103, 0, GameEngine.FIXED_ONE, true)) > GameEngine.FIXED_ONE) {
                                var91 -= var88 * var92 / var110;
                            } else {
                                var91 -= var88 * var92 >> DeviceConfig.fixedPointShift;
                            }

                            AlphaSpriteFrameCache.setPaletteCrossFade(0);
                            int var111;
                            if (var7) {
                                if (var6) {
                                    int var112 = var90;
                                    var111 = Math.max(var89, var112);
                                } else {
                                    int var113 = var90;
                                    var111 = Math.min(var89, var113);
                                }
                            } else {
                                int var114 = var90;
                                var111 = Math.min(var89, var114);
                            }

                            AlphaSpriteFrameCache.km_a_133(var85, var103, var110, var111, var91, var7 ? 1 : 0, true, 0, false);
                        }
                    }
                }
            }
        }
    }

    private static void drawSceneryPolygon(
        int var0,
        int var1,
        int var2,
        int var3,
        int var4,
        int var5,
        int var6,
        int var7,
        int var8,
        int var9,
        int var10,
        int var11,
        int var12,
        int var13,
        int var14
    ) {
        if ((var1 <= 15360 || var4 <= 15360 || var7 <= 15360)
            && (var1 > 10 || var4 > 10 || var7 > 10)
            && ((var11 & 256) == 0 || var1 <= 11520 || var4 <= 11520 || var7 <= 11520)) {
            if ((var11 & 4096) != 0) {
                if (var1 < 10) {
                    var1 = 10;
                }

                if (var7 < 10) {
                    int var15 = var3 - var0;
                    boolean var16 = false;
                    int var17 = var4 - var1;
                    boolean var18 = false;
                    int var19 = 10 - var1;
                    var3 = var0 + ((var15 << DeviceConfig.fixedPointShift) / var17 * var19 >> DeviceConfig.fixedPointShift);
                    var4 = 10;
                    var7 = 10;
                }

                if (var4 >= 10) {
                    int var20 = screenCenterX + var0 * maybeCameraPresetParam / var1;
                    int var21 = maybeCameraPreset - var2 * maybeCameraPresetParam / var1;
                    int var22 = screenCenterX + var3 * maybeCameraPresetParam / var4;
                    int var23 = maybeCameraPreset - var5 * maybeCameraPresetParam / var4;
                    boolean var24 = false;
                    int var25 = maybeCameraPreset - var8 * maybeCameraPresetParam / var7;
                    boolean var26 = false;
                    int var27 = maybeCameraPreset - var9 * maybeCameraPresetParam / var1;
                    boolean var28 = (var12 & 2048) != 0;
                    boolean var29 = (var12 & 1024) != 0;
                    if (var20 > var22) {
                        if (!var28) {
                            return;
                        }

                        int var30 = var20;
                        var20 = var22;
                        var22 = var30;
                        var30 = var21;
                        var21 = var23;
                        var23 = var30;
                        var30 = var25;
                        var25 = var27;
                        var27 = var30;
                    } else if (var20 < var20 && var28) {
                        return;
                    }

                    AlphaSpriteFrameCache.setPaletteCrossFade(var10 >> 8 & 0xFF);
                    if (var1 == var4 && var4 == var7) {
                        int var31 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var13;
                        int var32 = Math.abs(var14) * var31 / AlphaSpriteFrameCache.getFrameMetric(var10 & 0xFF, 0, 0, GameEngine.FIXED_ONE, true);
                        int var33 = var10 & 0xFF;
                        int var34;
                        if (var29) {
                            if (var28) {
                                int var35 = var22;
                                var34 = Math.max(var20, var35);
                            } else {
                                int var36 = var22;
                                var34 = Math.min(var20, var36);
                            }

                            var34++;
                        } else {
                            int var37 = var22;
                            var34 = Math.min(var20, var37);
                        }

                        AlphaSpriteFrameCache.km_a_133(var33, 0, var32, var34, var21, var29 ? 1 : 0, true, 0, false);
                    } else {
                        AlphaSpriteFrameCache.drawFrameClipped(var10 & 0xFF, 0, var20, var22, var21, var23, var25, var27, var29 ? 1 : 0, true);
                    }

                    AlphaSpriteFrameCache.resetDrawState();
                }
            } else {
                int var38 = 0;
                if (var1 > k_i_dI) {
                    var38 = (var1 - k_i_dI << 8) / (15360 - k_i_dI);
                }

                if (var38 != 0) {
                    if ((var11 & 512) != 0) {
                        boolean var39 = false;
                        var10 = blendColors(getSunGlareColorFor(k_i_cS, (var0 + var3 + var6) / 3, k_i_dG), var10, var38);
                    } else {
                        boolean var40 = false;
                        var10 = blendColors(km_n_675(k_i_cS, (var0 + var3 + var6) / 3), var10, var38);
                    }
                }

                int var41 = var10;
                GameEngine.graphics.setColor(var41);
                if (var1 < 10 && var4 < 10) {
                    int var42 = var0 - var6;
                    int var43 = var3 - var6;
                    int var44 = var1 - var7;
                    int var45 = var4 - var7;
                    int var46 = var2 - var8;
                    int var47 = var5 - var8;
                    int var48 = 10 - var7;
                    var0 = var6 + ((var42 << DeviceConfig.fixedPointShift) / var44 * var48 >> DeviceConfig.fixedPointShift);
                    var3 = var6 + ((var43 << DeviceConfig.fixedPointShift) / var45 * var48 >> DeviceConfig.fixedPointShift);
                    var2 = var8 + ((var46 << DeviceConfig.fixedPointShift) / var44 * var48 >> DeviceConfig.fixedPointShift);
                    var5 = var8 + ((var47 << DeviceConfig.fixedPointShift) / var45 * var48 >> DeviceConfig.fixedPointShift);
                    var1 = 10;
                    var4 = 10;
                } else if (var4 < 10 && var7 < 10) {
                    int var49 = var3 - var0;
                    int var50 = var6 - var0;
                    int var51 = var4 - var1;
                    int var52 = var7 - var1;
                    int var53 = var5 - var2;
                    int var54 = var8 - var2;
                    int var55 = 10 - var1;
                    var3 = var0 + ((var49 << DeviceConfig.fixedPointShift) / var51 * var55 >> DeviceConfig.fixedPointShift);
                    var6 = var0 + ((var50 << DeviceConfig.fixedPointShift) / var52 * var55 >> DeviceConfig.fixedPointShift);
                    var5 = var2 + ((var53 << DeviceConfig.fixedPointShift) / var51 * var55 >> DeviceConfig.fixedPointShift);
                    var8 = var2 + ((var54 << DeviceConfig.fixedPointShift) / var52 * var55 >> DeviceConfig.fixedPointShift);
                    var4 = 10;
                    var7 = 10;
                } else if (var1 < 10 && var7 < 10) {
                    int var56 = var0 - var3;
                    int var57 = var6 - var3;
                    int var58 = var1 - var4;
                    int var59 = var7 - var4;
                    int var60 = var2 - var5;
                    int var61 = var8 - var5;
                    int var62 = 10 - var4;
                    var0 = var3 + ((var56 << DeviceConfig.fixedPointShift) / var58 * var62 >> DeviceConfig.fixedPointShift);
                    var6 = var3 + ((var57 << DeviceConfig.fixedPointShift) / var59 * var62 >> DeviceConfig.fixedPointShift);
                    var2 = var5 + ((var60 << DeviceConfig.fixedPointShift) / var58 * var62 >> DeviceConfig.fixedPointShift);
                    var8 = var5 + ((var61 << DeviceConfig.fixedPointShift) / var59 * var62 >> DeviceConfig.fixedPointShift);
                    var1 = 10;
                    var7 = 10;
                } else {
                    if (var1 < 10) {
                        int var63 = var3 - var0;
                        int var64 = var6 - var0;
                        int var65 = var4 - var1;
                        int var66 = var7 - var1;
                        int var67 = var5 - var2;
                        int var68 = var8 - var2;
                        int var69 = 10 - var1;
                        int var70 = var0;
                        int var71 = var2;
                        var0 += (var63 << DeviceConfig.fixedPointShift) / var65 * var69 >> DeviceConfig.fixedPointShift;
                        var2 += (var67 << DeviceConfig.fixedPointShift) / var65 * var69 >> DeviceConfig.fixedPointShift;
                        int var72 = screenCenterX + var0 * maybeCameraPresetParam / 10;
                        int var73 = maybeCameraPreset - var2 * maybeCameraPresetParam / 10;
                        int var74 = screenCenterX + var3 * maybeCameraPresetParam / var4;
                        int var75 = maybeCameraPreset - var5 * maybeCameraPresetParam / var4;
                        int var76 = screenCenterX + var6 * maybeCameraPresetParam / var7;
                        int var77 = maybeCameraPreset - var8 * maybeCameraPresetParam / var7;
                        fillTriangleClipped(var72, var73, var74, var75, var76, var77);
                        var74 = var76;
                        var75 = var77;
                        var6 = var70 + ((var64 << DeviceConfig.fixedPointShift) / var66 * var69 >> DeviceConfig.fixedPointShift);
                        var8 = var71 + ((var68 << DeviceConfig.fixedPointShift) / var66 * var69 >> DeviceConfig.fixedPointShift);
                        var76 = screenCenterX + var6 * maybeCameraPresetParam / 10;
                        var77 = maybeCameraPreset - var8 * maybeCameraPresetParam / 10;
                        fillTriangleClipped(var72, var73, var74, var75, var76, var77);
                        return;
                    }

                    if (var4 < 10) {
                        int var78 = var0 - var3;
                        int var79 = var6 - var3;
                        int var80 = var1 - var4;
                        int var81 = var7 - var4;
                        int var82 = var2 - var5;
                        int var83 = var8 - var5;
                        int var84 = 10 - var4;
                        int var85 = var3;
                        int var86 = var5;
                        var3 += (var79 << DeviceConfig.fixedPointShift) / var81 * var84 >> DeviceConfig.fixedPointShift;
                        var5 += (var83 << DeviceConfig.fixedPointShift) / var81 * var84 >> DeviceConfig.fixedPointShift;
                        int var87 = screenCenterX + var0 * maybeCameraPresetParam / var1;
                        int var88 = maybeCameraPreset - var2 * maybeCameraPresetParam / var1;
                        int var89 = screenCenterX + var3 * maybeCameraPresetParam / 10;
                        int var90 = maybeCameraPreset - var5 * maybeCameraPresetParam / 10;
                        int var91 = screenCenterX + var6 * maybeCameraPresetParam / var7;
                        int var92 = maybeCameraPreset - var8 * maybeCameraPresetParam / var7;
                        fillTriangleClipped(var87, var88, var89, var90, var91, var92);
                        var91 = var89;
                        var92 = var90;
                        var3 = var85 + ((var78 << DeviceConfig.fixedPointShift) / var80 * var84 >> DeviceConfig.fixedPointShift);
                        var5 = var86 + ((var82 << DeviceConfig.fixedPointShift) / var80 * var84 >> DeviceConfig.fixedPointShift);
                        var89 = screenCenterX + var3 * maybeCameraPresetParam / 10;
                        var90 = maybeCameraPreset - var5 * maybeCameraPresetParam / 10;
                        fillTriangleClipped(var87, var88, var89, var90, var91, var92);
                        return;
                    }

                    if (var7 < 10) {
                        int var93 = var0 - var6;
                        int var94 = var3 - var6;
                        int var95 = var1 - var7;
                        int var96 = var4 - var7;
                        int var97 = var2 - var8;
                        int var98 = var5 - var8;
                        int var99 = 10 - var7;
                        int var100 = var6;
                        int var101 = var8;
                        var6 += (var93 << DeviceConfig.fixedPointShift) / var95 * var99 >> DeviceConfig.fixedPointShift;
                        var8 += (var97 << DeviceConfig.fixedPointShift) / var95 * var99 >> DeviceConfig.fixedPointShift;
                        int var102 = screenCenterX + var0 * maybeCameraPresetParam / var1;
                        int var103 = maybeCameraPreset - var2 * maybeCameraPresetParam / var1;
                        int var104 = screenCenterX + var3 * maybeCameraPresetParam / var4;
                        int var105 = maybeCameraPreset - var5 * maybeCameraPresetParam / var4;
                        int var106 = screenCenterX + var6 * maybeCameraPresetParam / 10;
                        int var107 = maybeCameraPreset - var8 * maybeCameraPresetParam / 10;
                        fillTriangleClipped(var102, var103, var104, var105, var106, var107);
                        var102 = var106;
                        var103 = var107;
                        var6 = var100 + ((var94 << DeviceConfig.fixedPointShift) / var96 * var99 >> DeviceConfig.fixedPointShift);
                        var8 = var101 + ((var98 << DeviceConfig.fixedPointShift) / var96 * var99 >> DeviceConfig.fixedPointShift);
                        var106 = screenCenterX + var6 * maybeCameraPresetParam / 10;
                        var107 = maybeCameraPreset - var8 * maybeCameraPresetParam / 10;
                        fillTriangleClipped(var102, var103, var104, var105, var106, var107);
                        return;
                    }
                }

                int var108 = screenCenterX + var0 * maybeCameraPresetParam / var1;
                int var109 = maybeCameraPreset - var2 * maybeCameraPresetParam / var1;
                int var110 = screenCenterX + var3 * maybeCameraPresetParam / var4;
                int var111 = maybeCameraPreset - var5 * maybeCameraPresetParam / var4;
                int var112 = screenCenterX + var6 * maybeCameraPresetParam / var7;
                int var113 = maybeCameraPreset - var8 * maybeCameraPresetParam / var7;
                fillTriangleClipped(var108, var109, var110, var111, var112, var113);
            }
        }
    }

    private static void fillTriangleClipped(int var0, int var1, int var2, int var3, int var4, int var5) {
        int screenHeight2 = DeviceConfig.screenHeight;
        int screenWidth2 = DeviceConfig.screenWidth;
        int var8 = var5;
        int var9 = Math.min(var3, var8);
        if (Math.min(var1, var9) <= screenHeight2) {
            int var10 = var5;
            int var11 = Math.max(var3, var10);
            if (Math.max(var1, var11) >= 0) {
                int var12 = var4;
                int var13 = Math.min(var2, var12);
                if (Math.min(var0, var13) <= screenWidth2) {
                    int var14 = var4;
                    int var15 = Math.max(var2, var14);
                    if (Math.max(var0, var15) >= 0 && (var2 - var0) * (var5 - var1) != (var4 - var0) * (var3 - var1)) {
                        int var16 = var5;
                        int var17 = var4;
                        int var18 = var3;
                        int var19 = var2;
                        int var20 = var1;
                        int var21 = var0;
                        GameEngine.graphics.fillTriangle(var21, var20, var19, var18, var17, var16);
                    }
                }
            }
        }
    }

    private static void km_bH_469() {
        k_i_cT = k_i_eg + 70;
        k_i_fT = k_i_ef + 167;
        k_i_fT = k_i_fT % k_i_ej;

        while (k_i_fT < 0) {
            k_i_fT = k_i_fT + k_i_ej;
        }

        byte var0 = segmentRoadsideImage[playerRacer.segmentIndex << 1];
        k_z_as = k_as_j[var0] != 5 && k_as_j[var0] != 12 && k_as_j[var0] != 6 && k_as_j[var0] != 16 && getRaceTrackIndex(currentRaceIndex) != 3;
        if (k_i_fT >= -20 && k_i_fT <= viewLeft + viewWidth + 20) {
            int var1;
            k_i_cS = var1 = k_i_fT - (viewLeft + viewWidth / 2);
        } else {
            k_i_cS >>= 1;
            k_z_as = false;
        }
    }

    private static int km_n_675(int var0, int var1) {
        return getSunGlareColorFor(var0, var1, k_i_dH);
    }

    private static int getSunGlareColorFor(int var0, int var1, int var2) {
        int var3;
        if ((var3 = var0 - var1) <= 10) {
            return -1;
        }

        if (var3 >= 10) {
            return var2;
        }

        int var4 = var2 >>> 8 & 0xFF;
        int var5 = var2 >>> 4 & 0xFF;
        int var6 = var2 >>> 0 & 0xFF;
        int var7 = 255 - var4;
        int var8 = 255 - var5;
        int var9 = 255 - var6;
        var7 = var4 + (var3 - 10) * var7 / 190;
        var8 = var5 + (var3 - 10) * var8 / 190;
        var9 = var6 + (var3 - 10) * var9 / 190;
        if (var7 > 255) {
            var7 = 255;
        }

        if (var8 > 255) {
            var8 = 255;
        }

        if (var9 > 255) {
            var9 = 255;
        }

        return var2 & 0xFF000000 | var7 << 8 | var8 << 4 | var9;
    }

    private static void km_bI_470() {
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
    }

    protected final void pointerPressed(int var0, int var1) {
        k_i_de = var0;
        k_i_df = var1;
        InGamePromotion.km_b_419(k_i_de, k_i_df);
    }

    protected final void pointerReleased(int var0, int var1) {
        k_i_de = var0;
        k_i_df = var1;
        k_i_da = var0;
        k_i_db = var1;
        k_z_P = true;
        InGamePromotion.km_a_105(k_i_da, k_i_db);
    }

    protected final void pointerDragged(int var0, int var1) {
        k_i_de = var0;
        k_i_df = var1;
        InGamePromotion.km_c_522(k_i_de, k_i_df);
    }

    private static boolean km_a_114(int var0, int var1, int var2, int var3) {
        return km_b_426(var0, var1, var2 - var0, var3 - var1);
    }

    private static boolean km_a_287(int[] ints) {
        return km_b_426(ints[0], ints[1], ints[2], ints[3]);
    }

    private static boolean km_b_426(int var0, int var1, int var2, int var3) {
        return km_a_120(k_i_cY, k_i_cZ, var0, var1, var2, var3);
    }

    private static boolean km_y_738() {
        return k_i_cY == -1 && k_i_cZ == -1
            ? false
            : k_i_cY >= k_i_cW && k_i_cY <= k_i_cU - k_i_cX && k_i_cZ > k_i_cV - 21 && k_i_cZ < k_i_cV || k_i_cZ >= 0 && k_i_cZ <= k_i_cV - 21;
    }

    private static boolean km_b_458(int[] ints) {
        return km_c_527(ints[0], ints[1], ints[2], ints[3]);
    }

    private static void km_b_457(int[] ints) {
        if (ints.length >= 4) {
            for (int var1 = 0; var1 < 4; var1++) {
                k_ai_ah[var1] = ints[var1];
            }
        }
    }

    private static boolean km_z_742() {
        if (k_ai_ah == null) {
            return false;
        } else {
            return k_ai_ah.length < 4 ? false : km_a_120(k_i_dc, k_i_dd, k_ai_ah[0], k_ai_ah[1], k_ai_ah[2], k_ai_ah[3]);
        }
    }

    private static boolean km_A_2() {
        return k_i_de != -1 && k_i_df != -1 && km_z_742();
    }

    private static boolean km_c_527(int var0, int var1, int var2, int var3) {
        return km_a_120(k_i_dc, k_i_dd, var0, var1, var2, var3);
    }

    private static boolean km_a_120(int var0, int var1, int var2, int var3, int var4, int var5) {
        return var0 == -1 && var1 == -1 ? false : var0 >= var2 && var0 <= var2 + var4 && var1 >= var3 && var1 <= var3 + var5;
    }

    private static boolean km_s_708(int var0) {
        Object[] var1 = null;
        if ((var1 = km_a_100(var0)) == null) {
            return false;
        }

        for (int var2 = 0; var2 < var0; var2++) {
            if (km_b_458((int[])var1[var2])) {
                k_z_m = true;
                k_i_s = var2;
                isScreenDirty = true;
            }

            if (km_a_287((int[])var1[var2])) {
                k_z_m = true;
                k_i_s = var2;
                isScreenDirty = true;
                return true;
            }
        }

        return false;
    }

    private static int[][] km_a_100(int var0) {
        int[][] ints = (int[][])null;
        ints = new int[var0][4];

        for (int var2 = var0 - 1; var2 >= 0; var2--) {
            int var3 = 7 + 4 * var2 + var2 * 74;
            int var4 = 70 + 20 * var2;
            int var5 = menuSprites[10].getFrameWidth(var2);
            int var6 = menuSprites[10].getFrameHeight(var2);
            ints[var2][0] = var3;
            ints[var2][1] = var4;
            ints[var2][2] = var5;
            ints[var2][3] = var6;
        }

        return ints;
    }

    private static int[][] km_a_289(int[] ints) {
        int[][] ints2 = (int[][])null;
        int length = ints.length;
        if (gameState == 33) {
            length = k_i_I;
        }

        ints2 = new int[length][4];
        int[] ints3 = new int[4];
        menuSprites[3].getFrameRect(k_i_ba, 0, ints3, 0);
        int var4 = menuSprites[74].getFrameHeight(3);
        int var5 = menuSprites[74].getFrameWidth(3);
        int var6 = DeviceConfig.screenWidth >> 1;
        int var7 = (DeviceConfig.screenHeight >> 1) + ints3[1];
        var7 += 26;
        if (gameState == 33) {
            var6 = DeviceConfig.screenWidth >> 1;
            var7 = -(var4 >> 1);
            var7 += 4;
            var4 += 4;
            var7 += 26;
            var7 += DeviceConfig.screenHeight - var4 * k_i_I >> 1;
        } else {
            var4 += 4;
        }

        for (int var8 = 0; var8 < length; var8++) {
            ints2[var8][0] = var6 - (var5 >> 1);
            ints2[var8][1] = var7 + var8 * var4;
            ints2[var8][2] = var5;
            ints2[var8][3] = var4;
        }

        if (km_B_6()) {
            ints2 = km_a_312(ints2, var5);
        }

        return ints2;
    }

    private static void km_bJ_471() {
        Object[] var0 = null;
        if ((var0 = km_a_289(k_ai_R)) != null) {
            k_z_Q = false;
            k_z_R = false;

            for (int var1 = 0; var1 < k_ai_R.length; var1++) {
                if (km_b_458((int[])var0[var1])) {
                    k_z_m = true;
                    k_i_v = var1;
                    isScreenDirty = true;
                    k_z_Q = true;
                }

                if (km_a_287((int[])var0[var1])) {
                    k_z_m = true;
                    k_i_v = var1;
                    isScreenDirty = true;
                    k_z_R = true;
                }
            }
        }
    }

    private static int[][] km_a_111(int var0, int var1, int var2) {
        switch (gameState) {
            case 6:
                var0 = k_i_I;
                break;
            case 15:
                var0 = k_i_I;
                break;
            case 17:
                var0 = k_i_I;
            case 30:
            case 34:
                break;
            default:
                if (var0 > k_i_H) {
                    var0 = k_i_I;
                }
        }

        int[][] ints = (int[][])null;
        ints = new int[var0][4];
        int var4 = menuSprites[74].getFrameWidth(1);
        int var5 = menuSprites[74].getFrameHeight(1);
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
                        var2 += DeviceConfig.screenHeight - var5 * k_i_I >> 1;
                        break;
                    case 15:
                        var2 += DeviceConfig.screenHeight - var5 * k_i_I >> 1;
                        break;
                    case 17:
                        var2 += DeviceConfig.screenHeight - var5 * k_i_I >> 1;
                        break;
                    case 30:
                    case 34:
                        var2 += DeviceConfig.screenHeight - var5 * var0 >> 1;
                        break;
                    default:
                        var2 += DeviceConfig.screenHeight - var5 * k_i_I >> 1;
                }

                for (int var6 = 0; var6 < var0; var6++) {
                    ints[var6][0] = var1;
                    ints[var6][1] = var2 + 10;
                    ints[var6][2] = var4;
                    ints[var6][3] = var5;
                    var2 += var5;
                }

                if (km_B_6()) {
                    ints = km_a_312(ints, var4);
                }

                return ints;
        }
    }

    private static boolean km_B_6() {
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

    private static int[][] km_a_312(int[][] ints, int var1) {
        if (ints == null) {
            return (int[][])null;
        }

        int var2 = menuSprites[74].getFrameWidth(9) * 2;
        if (!km_q_693()) {
            ints[0][0] = 0;
            ints[0][2] = 0;
        } else {
            ints[0][0] = ints[0][0] + (var1 - var2 >> 1);
            ints[0][2] = var2;
            ints[0][1] = ints[0][1] - (var2 >> 1);
            ints[0][3] = ints[0][3] + (var2 >> 1);
        }

        if (!km_r_699()) {
            ints[k_i_I - 1][0] = 0;
            ints[k_i_I - 1][2] = 0;
        } else {
            ints[k_i_I - 1][0] = ints[k_i_I - 1][0] + (var1 - var2 >> 1);
            ints[k_i_I - 1][2] = var2;
            ints[k_i_I - 1][3] = ints[k_i_I - 1][3] + (var2 >> 1);
        }

        return ints;
    }

    private static void km_bK_472() {
        int[][] ints = (int[][])null;
        switch (gameState) {
            case 6:
                int var1 = k_i_t;
                if (!InGamePromotion.isAvailable() && gameState == 6) {
                    var1--;
                }

                ints = km_a_111(k_i_t, 5, 8 + (KIfc_y.k_i_d - 28 * var1) / 2);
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
                ints = km_a_111(k_i_t, 5, 8 + (KIfc_y.k_i_d - 168) / 2);
                break;
            case 15:
                ints = km_a_111(k_i_t, 5, 8 + (KIfc_y.k_i_d - 28 * k_i_t) / 2);
                break;
            case 17:
                ints = km_a_111(k_i_t, 5, 8 + (KIfc_y.k_i_d - 28 * k_i_t) / 2);
                break;
            case 18:
                k_z_S = false;
                k_z_T = false;
                break;
            case 30:
                ints = km_a_111(
                    k_i_t,
                    (DeviceConfig.screenWidth >> 1) - (menuSprites[74].getFrameWidth(3) >> 1),
                    (DeviceConfig.screenHeight - menuSprites[74].getFrameHeight(3) * k_i_t >> 1) - 10
                );
                break;
            case 31:
                km_t_714(k_i_t);
                k_aai_m = (int[][])null;
                break;
            case 32:
                ints = (int[][])null;
                k_z_S = false;
                k_z_T = false;
                break;
            case 34:
                ints = km_a_289(new int[k_i_t]);
        }

        if (ints != null) {
            k_z_S = false;
            k_z_T = false;
            if (gameState != 33 && gameState != 14 && gameState != 12 && gameState != 16) {
                for (int var2 = 0; var2 < ints.length; var2++) {
                    if (km_b_458(ints[var2])) {
                        k_z_m = true;
                        if (var2 == 0 || var2 == ints.length - 1) {
                            switch (gameState) {
                                case 6:
                                case 15:
                                case 17:
                                    km_b_457(ints[var2]);
                            }
                        }

                        k_i_s = var2;
                        isScreenDirty = true;
                        k_z_S = true;
                    }

                    if (km_a_287(ints[var2])) {
                        k_z_m = true;
                        k_i_s = var2;
                        isScreenDirty = true;
                        k_z_T = true;
                    }
                }
            }
        }
    }

    private static void km_bL_473() {
        if (k_aai_j == null) {
            k_aai_j = km_a_289(k_ai_l);
        }

        if (k_aai_j != null) {
            for (int var0 = 0; var0 < k_ai_l.length; var0++) {
                if (km_b_458(k_aai_j[var0])) {
                    if (var0 == 0) {
                        k_z_l = false;
                    }

                    if (var0 == 1) {
                        k_z_l = true;
                    }

                    k_z_m = true;
                    isScreenDirty = true;
                }

                if (km_a_287(k_aai_j[var0])) {
                    k_z_m = true;
                    km_a_260(k_z_l);
                    km_a_105(4, 5);
                    km_l_657(4);
                }
            }
        }
    }

    private static boolean km_C_10() {
        return km_b_426(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
    }

    private static void km_bM_474() {
        if (k_ai_ai == null) {
            k_ai_ai = new int[4];
            int var0 = menuSprites[74].getFrameWidth(8);
            int var1 = DeviceConfig.screenWidth - var0;
            k_ai_ai[0] = var1;
            k_ai_ai[1] = 0;
            k_ai_ai[2] = var0;
            k_ai_ai[3] = var0;
        }
    }

    private static void km_bN_475() {
        if (menuSprites[74] != null) {
            if (k_ai_ai == null) {
                km_bM_474();
            }

            if (km_b_458(k_ai_ai)) {
                k_i_dg = 7;
            } else {
                k_i_dg = 8;
            }

            if (km_a_287(k_ai_ai)) {
                isInRaceMenu = true;
                km_l_657(33);
            }
        }
    }

    static boolean km_a_88() {
        if (!km_E_18()) {
            return false;
        }

        int var0 = menuSprites[75].getFrameHeight(4);
        byte var1 = 15;
        if (selectedEventCategory != 6) {
            var0 += 20;
            var1 = (byte)(var1 - 10);
        }

        int var2 = DeviceConfig.screenHeight - var0 - 10;
        if (selectedEventCategory == 6) {
            var2 = DeviceConfig.screenHeight - var0 - menuSprites[74].getFrameHeight(3);
        }

        return km_c_527(var1, var2, var0, var0);
    }

    static boolean km_b_408() {
        if (!km_E_18()) {
            return false;
        } else {
            return km_a_88()
                ? false
                : km_c_527(
                        0,
                        (DeviceConfig.screenHeight >> 1) - (menuSprites[75].getFrameHeight(0) >> 1),
                        DeviceConfig.screenWidth >> 1,
                        menuSprites[75].getFrameHeight(0)
                    )
                    && !km_c_514();
        }
    }

    static boolean km_c_514() {
        if (isInRaceMenu) {
            return false;
        }

        if (gameState == 42 && selectedEventCategory == 6 && tutorialStep != 7) {
            return false;
        }

        byte var0 = 55;
        int var1 = menuSprites[11].getFrameWidth(6);
        int var2 = menuSprites[11].getFrameHeight(6) * 2 + menuSprites[32].getFrameHeight(21);
        if (selectedEventCategory == 6) {
            var0 = 65;
        }

        return km_c_527(0, var0, var1 * 2, var2 * 1);
    }

    static boolean km_d_547() {
        if (!isInRaceMenu && (playerRacer.heldItem == 3 || selectedEventCategory == 6)) {
            if (k_ai_aj == null) {
                km_bQ_478();
            }

            if (km_b_458(k_ai_aj)) {
                k_i_dh++;
                if (k_i_dh > 10) {
                    k_i_dh = 0;
                    playerRacer.heldItem = -1;
                    return true;
                }
            }

            return false;
        } else {
            return false;
        }
    }

    private static boolean km_D_14() {
        int frameWidth = RaceEntity.k_ok_a.getFrameWidth(5);
        int frameHeight = RaceEntity.k_ok_a.getFrameHeight(5);
        int var2 = DeviceConfig.screenWidth - frameWidth >> 1;
        int var3 = DeviceConfig.screenHeight - frameHeight;
        return km_c_527(var2, var3, frameWidth, frameHeight);
    }

    static boolean km_e_570() {
        if (!km_E_18()) {
            return false;
        } else {
            return km_a_88()
                ? false
                : km_c_527(
                    DeviceConfig.screenWidth >> 1,
                    (DeviceConfig.screenHeight >> 1) - (menuSprites[75].getFrameHeight(2) >> 1),
                    DeviceConfig.screenWidth >> 1,
                    menuSprites[75].getFrameHeight(2)
                );
        }
    }

    static boolean km_f_587() {
        if (!km_E_18()) {
            return false;
        }

        int frameWidth = RaceEntity.k_ok_a.getFrameWidth(5);
        int frameHeight = RaceEntity.k_ok_a.getFrameHeight(5);
        int var2 = DeviceConfig.screenWidth - frameWidth >> 1;
        int var3 = DeviceConfig.screenHeight - frameHeight;
        return km_c_527(var2, var3, frameWidth, frameHeight);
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

    private static void km_bO_476() {
        int var0;
        int var1 = (var0 = menuSprites[75].getFrameWidth(1)) >> 2;
        int var2 = DeviceConfig.screenWidth - var0 - (var0 >> 2);
        int var3 = menuSprites[75].getFrameHeight(1);
        int var4 = (DeviceConfig.screenHeight >> 1) - var3 / 2;
        if (km_b_408()) {
            AnimatedSprite sprite = menuSprites[75];
            int var6 = var4;
            int var7 = var1;
            Graphics graphics = GameEngine.graphics;
            sprite.drawFrame(graphics, 1, var7, var6, 0, 0, 0);
        } else {
            AnimatedSprite sprite2 = menuSprites[75];
            int var10 = var4;
            int var11 = var1;
            Graphics graphics2 = GameEngine.graphics;
            sprite2.drawFrame(graphics2, 0, var11, var10, 0, 0, 0);
        }

        if (km_e_570()) {
            AnimatedSprite sprite3 = menuSprites[75];
            int var14 = var4;
            int var15 = var2;
            Graphics graphics3 = GameEngine.graphics;
            sprite3.drawFrame(graphics3, 3, var15, var14, 0, 0, 0);
        } else {
            AnimatedSprite sprite4 = menuSprites[75];
            int var18 = var4;
            int var19 = var2;
            Graphics graphics4 = GameEngine.graphics;
            sprite4.drawFrame(graphics4, 2, var19, var18, 0, 0, 0);
        }

        int var21 = menuSprites[75].getFrameHeight(4);
        int var22 = DeviceConfig.screenHeight - var21 - 10;
        if (selectedEventCategory == 6) {
            var22 = DeviceConfig.screenHeight - var21 - menuSprites[74].getFrameHeight(3) + 0;
        }

        if (km_a_88()) {
            AnimatedSprite sprite5 = menuSprites[75];
            int var24 = var22;
            Graphics graphics5 = GameEngine.graphics;
            sprite5.drawFrame(graphics5, 5, 15, var24, 0, 0, 0);
        } else {
            AnimatedSprite sprite6 = menuSprites[75];
            int var27 = var22;
            Graphics graphics6 = GameEngine.graphics;
            sprite6.drawFrame(graphics6, 4, 15, var27, 0, 0, 0);
        }
    }

    private static void km_bP_477() {
        k_aai_k = km_a_289(k_ai_R);
        if (k_aai_k != null) {
            if (gameState == 33) {
                for (int var0 = 0; var0 < k_i_I; var0++) {
                    if (km_b_458(k_aai_k[var0])) {
                        if (var0 == 0 || var0 == k_i_I - 1) {
                            km_b_457(k_aai_k[var0]);
                        }

                        k_i_s = var0;
                        isScreenDirty = true;
                    }

                    if (km_a_287(k_aai_k[var0])) {
                        if (!km_j_638(k_ai_R.length)) {
                            k_i_s = k_i_s + k_i_G;
                            if (k_i_s == 0) {
                                km_t_710();
                            } else if (k_ai_R.length == 6) {
                                if (k_ai_D[k_i_s] != -1) {
                                    km_l_657(k_ai_D[k_i_s]);
                                }
                            } else if (k_ai_F[k_i_s] != -1) {
                                km_l_657(k_ai_F[k_i_s]);
                            }

                            km_a_148(0, 25, false, 0);
                            k_i_s = k_i_s - k_i_G;
                        } else {
                            km_a_148(0, 25, false, 0);
                        }
                    }
                }
            } else {
                for (int var1 = 0; var1 < k_aai_k.length; var1++) {
                    if (km_b_458(k_aai_k[var1])) {
                        k_i_s = var1;
                        isScreenDirty = true;
                        k_z_m = true;
                    }

                    if (km_a_287(k_aai_k[var1])) {
                        k_z_m = true;
                        km_a_148(0, 25, false, 0);
                        if (k_i_s == 0) {
                            km_t_710();
                        } else if (k_ai_D[k_i_s] != -1) {
                            if (!k_z_s && selectedEventCategory != 6) {
                                km_l_657(k_ai_D[k_i_s]);
                            } else {
                                km_l_657(k_ai_F[k_i_s]);
                            }
                        }
                    }
                }
            }
        }
    }

    private static void km_bQ_478() {
        if (k_ai_aj == null) {
            k_ai_aj = new int[4];
            k_ai_aj[0] = RaceHudLayout.k_i_a;
            k_ai_aj[1] = 190;
            k_ai_aj[2] = menuSprites[28].getFrameWidth(18);
            k_ai_aj[3] = menuSprites[28].getFrameHeight(18);
        }
    }

    static boolean km_g_600() {
        if (k_ai_aj == null) {
            km_bQ_478();
        }

        if (km_b_458(k_ai_aj)) {
            k_z_U = true;
        } else {
            k_z_U = false;
        }

        if (km_a_287(k_ai_aj)) {
            k_z_U = false;
            return true;
        } else {
            return false;
        }
    }

    private static void km_bR_479() {
        if (k_ai_aj == null) {
            km_bQ_478();
        }

        if (km_b_458(k_ai_aj)) {
            GameEngine.setTranslucentFillColor(16711680);
            GameEngine.fillRectTranslucent(GameEngine.graphics, k_ai_aj[0] - 1, k_ai_aj[1] - 1, k_ai_aj[2] + 2, k_ai_aj[3] + 2);
        }
    }

    private static void km_bS_480() {
        if (k_aai_l == null) {
            k_aai_l = new int[getDriverCount()][4];
            int driverCount = getDriverCount();

            for (int var1 = 0; var1 < driverCount; var1++) {
                int var2 = 25 + var1 % 3 * 52;
                int var3 = KIfc_m.k_i_g + var1 / 3 * 45;
                k_aai_l[var1][0] = var2;
                k_aai_l[var1][1] = var3;
                k_aai_l[var1][2] = 42;
                k_aai_l[var1][3] = 42;
            }
        }
    }

    private static void km_bT_481() {
        if (k_aai_l == null) {
            km_bS_480();
        }

        int driverPortraitSpriteId = getDriverPortraitSpriteId(k_i_U);
        int var1 = menuSprites[driverPortraitSpriteId].getFrameWidth(0);
        int var2 = menuSprites[driverPortraitSpriteId].getFrameHeight(0);
        int var3 = k_i_s;

        for (int i = 0; i < getDriverCount(); i++) {
            if (km_b_458(k_aai_l[i])) {
                k_i_s = i;
                k_i_T = k_i_U;
                k_i_U = k_i_s;
                k_i_V = k_as_a[k_i_s];
                if (var3 != k_i_s) {
                    k_i_N = 300;
                }

                k_i_O = -1;
                isScreenDirty = true;
            }

            if ((km_a_287(k_aai_l[i]) || km_b_426(250, 160 - var2, var1, var2)) && k_i_N == 0 && km_l_658(k_i_s)) {
                k_i_A = k_i_U;
                k_z_V = true;
            }
        }
    }

    private static void km_bU_482() {
        if (gameState == 31) {
            if (k_aai_n == null) {
                k_aai_n = new int[2][4];
                int var0 = menuSprites[6].getFrameWidth(0);
                k_aai_n[0][0] = var0 / 3 - (var0 >> 1);
                k_aai_n[0][1] = (DeviceConfig.screenHeight >> 1) - var0 / 2;
                k_aai_n[0][2] = var0 << 1;
                k_aai_n[0][3] = var0;
                k_aai_n[1][0] = DeviceConfig.screenWidth - var0 / 3 - var0 - (var0 >> 1);
                k_aai_n[1][1] = (DeviceConfig.screenHeight >> 1) - var0 / 2;
                k_aai_n[1][2] = var0 << 1;
                k_aai_n[1][3] = var0;
            }

            k_aai_m = k_aai_n;
        } else if (gameState != 18 && gameState != 16) {
            if (k_aai_o == null) {
                k_aai_o = new int[4][4];
                int var1 = menuSprites[6].getFrameWidth(0);
                k_aai_o[0][0] = KIfc_m.SELECTOR_ARROW_LEFT_X - var1 / 2;
                k_aai_o[0][1] = KIfc_m.SELECTOR_ARROW_Y - var1;
                k_aai_o[0][2] = var1 << 1;
                k_aai_o[0][3] = var1 << 1;
                k_aai_o[2][0] = k_aai_o[0][0] + 0;
                k_aai_o[2][1] = k_aai_o[0][1] + 110;
                k_aai_o[2][2] = var1 << 1;
                k_aai_o[2][3] = var1 << 1;
                k_aai_o[1][0] = KIfc_m.SELECTOR_ARROW_RIGHT_X - var1;
                k_aai_o[1][1] = KIfc_m.SELECTOR_ARROW_Y - var1;
                k_aai_o[1][2] = var1 << 1;
                k_aai_o[1][3] = var1 << 1;
                k_aai_o[3][0] = k_aai_o[1][0] + 0;
                k_aai_o[3][1] = k_aai_o[1][1] + 110 + -13;
                k_aai_o[3][2] = var1 << 1;
                k_aai_o[3][3] = var1 << 1;
            }

            k_aai_m = k_aai_o;
        } else {
            if (k_aai_p == null) {
                k_aai_p = new int[2][4];
                int var2 = menuSprites[6].getFrameWidth(0);
                k_aai_p[0][0] = KIfc_m.SELECTOR_ARROW_LEFT_X - (var2 >> 1);
                k_aai_p[0][1] = KIfc_m.SELECTOR_ARROW_Y + 50 - var2;
                k_aai_p[0][2] = var2 << 1;
                k_aai_p[0][3] = var2 << 1;
                k_aai_p[1][0] = KIfc_m.SELECTOR_ARROW_RIGHT_X - var2 - (var2 >> 1);
                k_aai_p[1][1] = k_aai_p[0][1];
                k_aai_p[1][2] = k_aai_p[0][2];
                k_aai_p[1][3] = k_aai_p[0][3];
            }

            k_aai_m = k_aai_p;
        }
    }

    private static void km_bV_483() {
        if (k_ai_ak == null) {
            k_ai_ak = new int[4];
            k_ai_ak[0] = DeviceConfig.screenWidth - 70 >> 1;
            k_ai_ak[1] = 55;
            k_ai_ak[2] = 70;
            k_ai_ak[3] = 70;
        }
    }

    private static boolean km_t_714(int var0) {
        km_bU_482();
        if (k_ai_ak == null) {
            km_bV_483();
        }

        for (int var1 = 0; var1 < k_aai_m.length; var1++) {
            if (km_b_458(k_aai_m[var1])) {
                km_b_457(k_aai_m[var1]);
                if (k_aai_m.length == 4) {
                    k_i_di = var1;
                    k_i_s = var1 >> 1;
                }

                if (k_aai_m.length == 2) {
                    k_i_di = var1;
                }
            }

            if (km_a_287(k_aai_m[var1]) && var0 > 1) {
                switch (var1) {
                    case 0:
                        if (gameState != 31 && gameState != 18) {
                            k_as_a[k_i_s] = (short)((k_as_a[k_i_s] - 1 + var0) % var0);
                        } else {
                            k_z_S = true;
                            k_i_s = (k_i_s - 1 + k_i_t) % k_i_t;
                        }
                        break;
                    case 1:
                        if (gameState != 31 && gameState != 18) {
                            k_as_a[k_i_s] = (short)((k_as_a[k_i_s] + 1) % var0);
                        } else {
                            k_z_S = true;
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
        } else if (km_F_22()) {
            return true;
        } else {
            return km_H_30() && km_a_114(k_aai_m[0][0] + k_aai_m[0][2], 0, k_aai_m[1][0], DeviceConfig.screenHeight) ? !km_J_38() : false;
        }
    }

    private static void km_bW_484() {
        k_aai_q = new int[2][4];
        int var0 = menuSprites[74].getFrameWidth(4);
        int var1 = menuSprites[74].getFrameHeight(4) - 4;
        if (k_i_r >= 0 && getSoftKeyLabel(k_i_r) != null) {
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

        if (k_i_q >= 0 && getSoftKeyLabel(k_i_q) != null) {
            k_aai_q[1][0] = DeviceConfig.screenWidth - var0 + 4;
            k_aai_q[1][1] = DeviceConfig.screenHeight - var1;
            k_aai_q[1][2] = var0;
            k_aai_q[1][3] = var1;
        }
    }

    private static boolean km_F_22() {
        if (!km_I_34()) {
            return false;
        }

        km_bW_484();
        if (km_b_458(k_aai_q[0])) {
            k_i_dj = 4;
        } else {
            k_i_dj = 5;
        }

        return km_a_287(k_aai_q[0]);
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

    private static boolean km_H_30() {
        boolean var0 = false;
        switch (gameState) {
            case 12:
            case 16:
                var0 = true;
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

    private static boolean km_J_38() {
        if (!km_G_26()) {
            return false;
        }

        km_bW_484();
        if (km_b_458(k_aai_q[1])) {
            k_i_dk = 4;
        } else {
            k_i_dk = 5;
        }

        return km_a_287(k_aai_q[1]);
    }

    private static void km_bX_485() {
        if (km_b_426(0, 0, 60, 60)) {
            k_i_dm++;
            if (k_z_X) {
                System.out.println("cheatUnlock_count::" + k_i_dm);
            }
        }

        if (km_b_426(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight) && !km_c_527(0, 0, 60, 60)) {
            k_i_dm = 0;
        }

        if (k_i_dm >= 5) {
            k_z_W = true;
            k_z_aq = !k_z_aq;
            k_i_dm = 0;
        }
    }

    private static int getGroundHillAngle(int var0) {
        return (var0 & 127) << 1;
    }

    private static boolean isGroundHillFalling(int var0) {
        return (var0 & 128) != 0;
    }

    RacingGame(Object obj, Object obj2) {
        super(obj, obj2);
        km_q_692();
        km_s_704();
        km_l_657(1);
    }

    final void updateAndRender() {
        try {
            km_r_698();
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
