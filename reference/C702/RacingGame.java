import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class RacingGame extends GameEngine implements UIfc_a, ScreenLayout {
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
    private static int u_i_bb;
    private static int u_i_bc;
    private static int u_i_bd;
    private static int u_i_be;
    private static int u_i_bf;
    private static int u_i_bg;
    private static int u_i_bh;
    private static int u_i_bi;
    private static boolean u_z_q;
    private static int u_i_bj = ScreenLayout.BOTTOM_ROW_Y;
    private static int u_i_bk = -1;
    private static int u_i_bl = -1;
    private static String[] u_astr_a;
    private static short[] u_as_c;
    private static int u_i_bm;
    private static int u_i_bn;
    static short[] u_as_a;
    private static int u_i_bo;
    private static int u_i_bp;
    private static int u_i_bq;
    private static int[] u_ai_z;
    private static int[] u_ai_A;
    private static int[] u_ai_B;
    private static int u_i_br;
    private static boolean u_z_r;
    private static boolean u_z_s = false;
    static int u_i_f = -1;
    private static boolean u_z_t = false;
    static int engineClassPercent;
    private static long u_j_a;
    private static long u_j_b;
    private static int u_i_bs;
    private static boolean u_z_u;
    private static final int u_i_bt;
    private static int[] u_ai_C = new int[u_i_bt = DeviceConfig.screenWidth];
    private static int u_i_bu;
    private static int u_i_bv;
    private static int u_i_bw;
    private static boolean u_z_v;
    private static int u_i_bx = milliToFixed(500);
    private static String u_str_b;
    private static String u_str_c;
    private static int u_i_by;
    private static int u_i_bz = DeviceConfig.screenHeight - 28 * DeviceConfig.screenHeight / 320;
    private static int[] u_ai_D;
    private static int[] u_ai_E;
    private static int[][] u_aai_c;
    private static int[][] u_aai_d;
    private static boolean u_z_w;
    private static boolean u_z_x;
    private static String u_str_d;
    private static String u_str_e;
    private static boolean u_z_y;
    private static int[] u_ai_F = new int[]{150, 35, 33, 34, 82, 41};
    private static int[] u_ai_G = new int[]{17, 46, 30, 31, 32, 7};
    private static int[] u_ai_H = new int[]{158, 160, 270, 162, 163, 164};
    private static int u_i_bA;
    private static int u_i_bB;
    private static boolean u_z_z;
    private static int u_i_bC;
    private static int u_i_bD;
    private static int u_i_bE;
    private static boolean u_z_A = false;
    private static int[] u_ai_I = new int[]{7, 6};
    private static int[] u_ai_J = new int[]{16, 17};
    private static int[][] u_aai_e = new int[][]{{60, 61, 62, 63, 65, 66}};
    private static String u_str_f;
    private static String[] u_astr_b;
    private static String u_str_g;
    private static int u_i_bF;
    private static int u_i_bG;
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
    private static boolean u_z_B = false;
    private static int u_i_bH;
    private static boolean u_z_C = false;
    private static int u_i_bI;
    private static int[][] u_aai_f = new int[][]{{71, 72, 73, 74}};
    private static int[][] u_aai_g = new int[][]{{0, 1, 2}, {1, 2, 3}, {2, 3, 4}, {3, 4, 5}};
    private static boolean u_z_D = false;
    private static boolean u_z_E = false;
    private static int u_i_bJ = 0;
    private static int u_i_bK = 0;
    private static int u_i_bL;
    private static int u_i_bM;
    private static int u_i_bN;
    private static int[] u_ai_X = new int[]{12, 16};
    private static int u_i_bO;
    private static int u_i_bP;
    private static String u_str_h;
    private static int[] u_ai_Y = new int[]{1, 5, 59, 3, 6, 8};
    private static int[] u_ai_Z = new int[]{-1, 9, 34, 35, 8, 7};
    private static int[] u_ai_aa = new int[]{1, 59, 3, 6, 8};
    private static int[] u_ai_ab = new int[]{-1, 34, 35, 8, 7};
    private static int u_i_bQ = 0;
    private static int u_i_bR;
    private static int[] u_ai_ac = new int[]{59, 60};
    private static int[] u_ai_ad = new int[]{92, 66, 22};
    private static int[] u_ai_ae = new int[]{66, 22};
    private static int u_i_bS;
    private static boolean u_z_F;
    private static String u_str_i;
    private static String u_str_j;
    private static int u_i_bT;
    private static boolean u_z_G = false;
    private static int u_i_bU = milliToFixed(1000);
    private static int u_i_bV;
    private static int u_i_bW;
    private static int u_i_bX;
    private static int[] u_ai_af = new int[6];
    private static int u_i_bY;
    private static int u_i_bZ;
    private static int u_i_ca;
    private static int u_i_cb;
    private static int u_i_cc;
    private static boolean u_z_H = false;
    private static int[] u_ai_ag = new int[6];
    private static int[] u_ai_ah = new int[6];
    static int[] dynamicRoadObjects;
    private static boolean u_z_I;
    private static int u_i_cd = 120 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int[][] u_aai_h;
    private static int u_i_ce;
    static int[] u_ai_i;
    static boolean u_z_a;
    private static int[][] u_aai_i;
    private static int[][][] u_aaai_c;
    private static int[] u_ai_ai = new int[]{33, 34, 35};
    private static SimpleAudioPlayer u_oy_a;
    private static boolean u_z_J = true;
    private static boolean u_z_K = false;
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
    private static int u_i_cf;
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
    private static int u_i_cr = 0 + screenHeight / 2;
    private static int u_i_cs;
    private static int u_i_ct;
    private static int u_i_cu;
    private static int u_i_cv;
    private static int u_i_cw;
    private static int[] u_ai_ak;
    private static int u_i_cx = milliToFixed(8000);
    private static SoundManager u_ot_a;
    private static boolean u_z_L;
    private static boolean u_z_M;
    private static int u_i_cy;
    static int u_i_F = 0;
    private static int u_i_cz;
    private static int u_i_cA;
    private static int[] u_ai_al;
    private static int u_i_cB;
    private static int u_i_cC;
    private static int u_i_cD;
    private static int[] u_ai_am;
    private static int u_i_cE;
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
    private static boolean isStartBoostCharging;
    private static boolean useShortThousands;
    private static boolean useColonSeparator;
    private static int[] CAMERA_YAW_EASE_TIME = new int[]{milliToFixed(400)};
    private static int[] CAMERA_YAW_MAX_STEP = new int[]{25 * GameEngine.ANGLE_FULL_CIRCLE / 360};
    private static int cameraMode;
    private static int cameraLagAccumulator;
    private static int unusedSavedByte14;
    private static int unusedSavedByte15;
    private static int hudLayout;
    private static int hudElementMask;
    private static int lastPlayerSegment;
    private static int hudBannerTimerMs;
    private static int hudBannerPercent;
    private static int maybeHudBannerState;
    private static short[][][] eventShortLists;
    private static int[] checkpointTimes;
    private static int checkpointTimePopup;
    private static int checkpointTimePopupFrames;
    private static int checkpointDiffPopup;
    private static int checkpointDiffPopupFrames;
    private static int miniMapPointCount;
    private static short[] miniMapPoints;
    private static int lapLabelWidth = 0;
    private static int positionBadgeYOutsideRace = DeviceConfig.screenHeight - 20;
    private static int displayedRingCount = 0;
    static final int STEERING_SMOOTH_LIMIT = milliToFixed(3000);
    private static short[] maybeTrackShortGroups;
    static AlphaSpriteAnimator movingHazardAnimator;
    static UCls_m[] u_aom_a;
    static int u_i_T;
    static int u_i_U;
    private static int u_i_dL;
    private static int u_i_dM;
    static int u_i_V;
    static int u_i_W;
    private static int[][] u_aai_j;
    private static Image[] u_aimage_a;
    private static Image u_image_a;
    private static int[] u_ai_aB = new int[]{6, 6, 8, 3, 8, 2, 8, 1, 6, 6, 3, 9, 6, 4, 7, 3, 6, 4};
    private static int u_i_dN;
    private static int u_i_dO;
    private static byte u_b_c;
    private static int u_i_dP;
    private static short[] u_as_l;
    private static short[] u_as_m;
    private static byte[] u_ab_o;
    private static byte[] u_ab_p;
    private static byte[] u_ab_q;
    private static int[] u_ai_aC;
    private static int[] u_ai_aD;
    private static short[] u_as_n;
    private static short[] u_as_o;
    private static int[] u_ai_aE;
    private static int[] u_ai_aF;
    private static int[] u_ai_aG;
    private static int[] u_ai_aH;
    private static int u_i_dQ;
    private static int u_i_dR;
    private static int u_i_dS;
    private static boolean u_z_W;
    static final int u_i_X;
    static final int u_i_Y = (u_i_X = milliToFixed(400)) >> 1;
    static int u_i_Z;
    static int resultLateral;
    static int resultProgress;
    static int resultSegment;
    static int convertedLateral;
    static int convertedProgress;
    private static int u_i_dT = 127 << DeviceConfig.fixedPointShift;
    private static int u_i_dU = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    private static int u_i_dV = 332 * DeviceConfig.screenWidth / 240 << DeviceConfig.fixedPointShift;
    private static int u_i_dW = 67 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int u_i_dX = u_i_dV / 2;
    private static int[][][] u_aaai_e;
    private static int u_i_dY;
    public static int u_i_af;
    public static int u_i_ag;
    private static int u_i_dZ;
    private static int u_i_ea;
    private static boolean u_z_X;
    private static int u_i_eb;
    static boolean u_z_e;
    private static String u_str_k;
    private static Image[] u_aimage_b;
    private static AnimatedSprite[] u_aoi_c;
    static AnimatedSprite[] menuSprites;
    static AnimatedSprite[] u_aoi_b;
    private static boolean u_z_Y;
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
    static int u_i_as;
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
    private static int[] u_ai_aO;
    private static int[] u_ai_aP;
    private static int[] u_ai_aQ;
    private static int[] u_ai_aR;
    private static short[] u_as_r;
    private static RaceEntity[][] u_aaop_a;
    private static int u_i_eo;
    private static int[] u_ai_aS;
    private static int[] u_ai_aT;
    private static int[] u_ai_aU;
    private static int[] u_ai_aV;
    private static int[] u_ai_aW;
    private static int[] u_ai_aX;
    private static int u_i_ep;
    private static int[] u_ai_aY;
    private static short[][][] u_aaas_b;
    private static short[][] u_aas_f;
    private static int u_i_eq;
    private static int[] u_ai_aZ;
    private static int[][] u_aai_x;
    private static byte[] u_ab_r;
    private static int u_i_er;
    private static int[] u_ai_ba;
    private static int[] u_ai_bb;
    private static int[] u_ai_bc;
    static byte[] u_ab_b;
    static int u_i_ax;
    private static int u_i_es;
    private static byte[] u_ab_s;
    private static short[] u_as_s;
    static short[] u_as_b;
    static byte[] u_ab_c;
    static byte[] u_ab_d;
    static int[] u_ai_u;
    private static byte[] u_ab_t;
    private static byte[] u_ab_u;
    static int[] u_ai_v;
    static byte[] segmentRoadsideImage;
    private static int u_i_et;
    private static int u_i_eu;
    private static int u_i_ev;
    private static int u_i_ew;
    private static int u_i_ex;
    private static int u_i_ey;
    private static int u_i_ez;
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
    private static int[] u_ai_bd;
    private static int u_i_eL;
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
    private static int[] u_ai_bf;
    private static boolean[] u_az_b;
    private static boolean[] u_az_c;
    static int[] u_ai_w;
    static AnimatedSprite u_oi_a;
    static int[] u_ai_x;
    static int u_i_aC;
    private static int u_i_eP;
    private static int u_i_eQ;
    private static long u_j_d;
    static int u_i_aD;
    static int driftCameraYaw;
    private static int u_i_eR;
    static int u_i_aF;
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
    private static int u_i_fc;
    private static int u_i_fd;
    private static int u_i_fe;
    private static int u_i_ff;
    static boolean isRaceFinished;
    private static boolean u_z_aa;
    private static int[] u_ai_bg;
    private static int[] u_ai_bh;
    private static int u_i_fg;
    private static boolean u_z_ab;
    private static int u_i_fh;
    private static int u_i_fi;
    private static boolean u_z_ac;
    private static int u_i_fj;
    private static int u_i_fk;
    private static int u_i_fl;
    private static int u_i_fm;
    private static int u_i_fn;
    static int weatherIntensity;
    private static int u_i_fo;
    private static short[] u_as_t;
    private static int u_i_fp;
    private static boolean u_z_ad = false;
    private static boolean u_z_ae = true;
    private static byte[] u_ab_v;
    private static int u_i_fq;
    private static int u_i_fr;
    private static int[] u_ai_bi = null;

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

    private static void um_e_296(int var0) {
        k_i_d = var0;
        k_z_b = true;
    }

    private static void um_f_305(int var0) throws Exception {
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
                        u_i_br = bytes[1];
                        unlockedDriverFlags = readIntLE(bytes, 2);
                        unlockedTrackFlags = readIntLE(bytes, 6);
                        unlockedClassFlags = readIntLE(bytes, 10);
                        unusedSavedByte14 = bytes[14];
                        unusedSavedByte15 = bytes[15];
                        completedCupFlags = readIntLE(bytes, 16);
                        u_z_ae = bytes[17] > 0;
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
                    u_az_a = new boolean[62];
                    u_ai_bf = new int[62];
                    u_az_c = new boolean[368];
                    u_az_b = new boolean[23];
                    GameEngine.um_a_151("/1", 0, 1);
                    String text = "UTF-8";
                    GameEngine.u_str_a = "UTF-8";
                    u_aimage_b = new Image[20];
                    u_aoi_c = new AnimatedSprite[6];
                    menuSprites = new AnimatedSprite[62];
                    u_aoi_b = new AnimatedSprite[92];
                    initSoundSystem();
                    boolean var9 = false;
                    u_z_r = false;
                    boolean var10 = false;
                    useShortThousands = false;
                    useColonSeparator = false;
                    useShortThousands = false;
                    useColonSeparator = false;
                    u_z_e = false;
                    u_z_Y = false;
                    u_i_eW = 0;
                    u_i_eX = 0;
                    u_i_eY = 0;
                    u_i_eZ = 0;
                    u_i_fa = DeviceConfig.screenWidth;
                    u_i_fb = DeviceConfig.screenHeight;
                    u_i_fd = 0;
                    u_i_fe = 0;
                    u_i_fc = 0 + u_i_fb;
                    u_aai_h = new int[10][2];
                    u_i_ce = 0;
                    UCls_c.um_a_185(false);
                    UCls_c.um_a_63();
                    KCls_v.km_a_260(true);
                    KCls_v.km_b_407();
                    u_as_a = new short[48];
                }

                if (var1 == 1) {
                    u_str_k = "/EN";
                    um_g_313(2);
                }
                break;
            case 2:
                int var11 = var0;
                if (var0 == 0) {
                    GameEngine.um_a_145("/9");
                    menuSprites[0] = loadSpriteImpl(0, 1, 255, true, true);
                    GameEngine.closePackStream();
                    readSoundQuestionProperty();
                    u_z_Y = true;
                    u_z_w = false;
                    um_b_229(-1, -1);
                }

                if (var11 == 1) {
                    if (k_i_f > 11000 && u_z_w) {
                        if (!hasSoundQuestion) {
                            u_z_x = true;
                            boolean var12 = true;
                            u_z_r = true;
                            um_a_77(4, 5);
                            um_g_313(4);
                        } else {
                            um_g_313(3);
                        }
                    }

                    if (!u_z_Y && !u_z_w) {
                        if (menuSprites[2] == null || menuSprites[3] == null || menuSprites[5] == null) {
                            GameEngine.um_a_145("/9");
                            menuSprites[2] = loadSpriteImpl(2, 1, 255, false, false);
                            menuSprites[3] = loadSpriteImpl(3, 1, 255, true, true);
                            menuSprites[5] = loadSpriteImpl(5, 1, 255, true, true);
                            menuSprites[6] = loadSpriteImpl(6, 1, 255, true, true);
                            GameEngine.closePackStream();
                        }

                        u_ai_w = AnimatedSprite.u_ai_a;
                        GameEngine.um_a_148(u_str_k, 0);
                        (u_astr_a = new String[4])[0] = GameEngine.um_b_224(1);
                        u_astr_a[1] = GameEngine.um_b_224(0);
                        u_astr_a[2] = GameEngine.um_b_224(2);
                        u_astr_a[3] = GameEngine.um_b_224(5);
                        if (u_aoi_c[0] == null) {
                            GameEngine.um_a_145("/4");
                            u_aoi_c[0] = loadSpriteImpl(0, 15, 255, true, true);
                            u_aoi_c[2] = loadSpriteImpl(2, 15, 255, true, true);
                            short[] shorts = (short[])GameEngine.um_a_67(3);
                            u_aoi_c[0].um_a_209(shorts);
                            shorts = (short[])GameEngine.um_a_67(5);
                            u_aoi_c[2].um_a_209(shorts);
                            GameEngine.closePackStream();
                        }

                        u_z_w = true;
                    }
                }

                if (var11 == 2 && (u_z_Y || GameEngine.hasJustResumed || k_i_f > 3000)) {
                    if (k_i_f < 6000) {
                        int var14 = 16777215;
                        GameEngine.graphics.setColor(var14);
                        int screenHeight2 = DeviceConfig.screenHeight;
                        int screenWidth2 = DeviceConfig.screenWidth;
                        GameEngine.um_c_274(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
                        byte var17 = 0;
                        if (k_i_f > 3000) {
                            var17 = 1;
                        }

                        AnimatedSprite sprite = menuSprites[0];
                        Graphics graphics = GameEngine.graphics;
                        int var20 = (DeviceConfig.screenWidth >> 1) - (menuSprites[0].um_f_304(var17) >> 1);
                        int var21 = (DeviceConfig.screenHeight >> 1) - (menuSprites[0].um_g_312(var17) >> 1);
                        var14 = var20;
                        byte var22 = var17;
                        Graphics g = graphics;
                        sprite.um_a_164(g, var22, var14, var21, 0, 0, 0);
                    } else if (k_i_f < 9000) {
                        GameEngine.graphics.setColor(0);
                        int screenHeight3 = DeviceConfig.screenHeight;
                        int screenWidth3 = DeviceConfig.screenWidth;
                        GameEngine.um_c_274(GameEngine.graphics, 0, 0, screenWidth3, screenHeight3);
                        u_aoi_c[2].um_a_71(1);
                        short[] shorts2 = u_aoi_c[2].um_a_150(GameEngine.um_b_224(9), screenWidth - 20);
                        AnimatedSprite sprite2;
                        (sprite2 = u_aoi_c[2]).u_i_b = 25;
                        AnimatedSprite sprite3 = u_aoi_c[2];
                        Graphics graphics2 = GameEngine.graphics;
                        String text2 = GameEngine.um_b_224(9);
                        int var31 = u_i_cr;
                        int screenCenterX2 = screenCenterX;
                        short[] shorts3 = shorts2;
                        String text3 = text2;
                        Graphics g2 = graphics2;
                        sprite3.um_a_168(g2, text3, shorts3, screenCenterX2, var31, 0, -1, 3, -1);
                    } else {
                        GameEngine.graphics.setColor(0);
                        int screenHeight4 = DeviceConfig.screenHeight;
                        int screenWidth4 = DeviceConfig.screenWidth;
                        GameEngine.um_c_274(GameEngine.graphics, 0, 0, screenWidth4, screenHeight4);
                        u_aoi_c[2].um_a_71(1);
                        short[] shorts4 = u_aoi_c[2].um_a_150(GameEngine.um_b_224(10), screenWidth - 20);
                        AnimatedSprite sprite4;
                        (sprite4 = u_aoi_c[2]).u_i_b = 25;
                        AnimatedSprite sprite5 = u_aoi_c[2];
                        Graphics graphics3 = GameEngine.graphics;
                        String text4 = GameEngine.um_b_224(10);
                        int var43 = u_i_cr;
                        int screenCenterX3 = screenCenterX;
                        short[] shorts5 = shorts4;
                        String text5 = text4;
                        Graphics g3 = graphics3;
                        sprite5.um_a_168(g3, text5, shorts5, screenCenterX3, var43, 0, -1, 3, -1);
                    }

                    u_z_Y = false;
                }

                if (var11 == 3) {
                    unloadMenuSprite(0);
                }
                break;
            case 3:
                int var48 = var0;
                if (var0 == 0) {
                    u_aoi_c[2].um_d_277();
                    GameEngine.um_a_148(u_str_k, 2);
                    byte var49 = 9;
                    um_f_308(9, -1);
                    um_a_125(2, u_ai_I);
                    um_b_229(1, -1);
                    GameEngine.um_a_145("/9");
                    if (menuSprites[4] == null) {
                        um_a_119(4, true);
                    }

                    GameEngine.closePackStream();
                    u_z_x = false;
                    u_z_Y = true;
                }

                if (var48 == 1) {
                    int justReleasedKey = GameEngine.getJustReleasedKey();
                    if (GameEngine.hasJustResumed) {
                        u_z_x = false;
                    }

                    if (justReleasedKey == 1 || justReleasedKey == 2) {
                        u_z_x = !u_z_x;
                        u_z_Y = true;
                    }

                    if (justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11) {
                        boolean var51 = u_z_x;
                        u_z_r = u_z_x;
                        km_a_148(0, 20, false, 0);
                        um_a_77(4, 5);
                        um_g_313(4);
                    }
                }

                boolean var52;
                if (var48 == 2 && (var52 = u_z_Y | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite6 = menuSprites[4];
                    Graphics graphics4 = GameEngine.graphics;
                    sprite6.um_a_164(graphics4, 0, 0, 0, 0, 0, 0);
                    sprite6 = menuSprites[4];
                    Graphics graphics5 = GameEngine.graphics;
                    sprite6.um_a_164(graphics5, 1, 0, 0, 0, 0, 0);
                    drawPopup(u_z_x ? 1 : 0, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_Y = false;
                }
                break;
            case 4:
                int var56 = var0;
                if (var0 == 0) {
                    showOnDisplay();
                    u_aoi_c[2].um_d_277();
                    um_b_229(-1, -1);
                    int var57 = u_i_bh;
                    u_z_q = false;
                    u_i_bg = 0;
                    u_i_bc = 0;
                    u_i_bd = 0;
                    u_i_bb = var57;
                    u_i_be = getLoadStepCount(var57);
                    int var58 = u_i_bb;
                    u_i_bf = (u_i_bb & 2) != 0 ? 225 : ((var58 & 4) != 0 ? 142 : ((var58 & 8) != 0 ? 225 : 0));
                    um_u_378();
                    u_z_Y = true;
                }

                if (var56 == 3) {
                    unloadMenuSprite(23);
                    u_i_bh = 0;
                    u_str_d = null;
                    u_str_e = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }
                }

                if (var56 == 1) {
                    if ((u_i_bb & 2) != 0) {
                        um_b_254(false);
                    } else if ((u_i_bb & 8) != 0) {
                        um_b_254(true);
                    } else if ((u_i_bb & 4) != 0) {
                        um_L_34();
                    }

                    if (!u_z_q) {
                        u_i_bg++;
                        if (++u_i_bc >= u_i_be) {
                            u_i_bg = u_i_bf;
                            if ((u_i_bb & 2) != 0) {
                                u_i_bb &= -3;
                            } else if ((u_i_bb & 4) != 0) {
                                u_i_bb &= -5;
                            } else if ((u_i_bb & 8) != 0) {
                                u_i_bb &= -9;
                            }

                            if (u_i_bb == 0) {
                                u_z_q = true;
                            } else {
                                u_i_bc = 0;
                                u_i_be = getLoadStepCount(u_i_bb);
                            }
                        }
                    }

                    if (u_z_q) {
                        if (u_i_bi == 38 || u_i_bi == 5 || u_i_bi == 6 || u_i_bi == 17) {
                            pushOrRewindToState(u_i_bi);
                            u_z_Y = true;
                            break;
                        }

                        um_g_314(milliToFixed(GameEngine.frameDeltaMs));
                        u_z_Y = true;
                        int var59;
                        if ((var59 = GameEngine.getJustReleasedKey()) == 5 || var59 == 11) {
                            pushOrRewindToState(u_i_bi);
                            if (u_i_bi == 40 || u_i_bi == 41) {
                                menuSprites[4].um_c_256();
                                unloadMenuSprite(4);
                                menuSprites[7].um_c_256();
                                unloadMenuSprite(7);
                                menuSprites[9].um_c_256();
                                unloadMenuSprite(9);
                                if (u_i_et >= 0) {
                                    menuSprites[u_i_et].um_a_71(0);
                                    menuSprites[u_i_et].um_a_83(0, 0, -1, -1);
                                    menuSprites[u_i_et].um_b_221();
                                    u_i_ey = menuSprites[u_i_et].um_f_304(0);
                                    menuSprites[u_i_et].um_g_312(0);
                                } else {
                                    u_i_ey = DeviceConfig.screenWidth << 1;
                                }

                                menuSprites[playerSpriteId].um_a_83(0, 0, -1, -1);
                                menuSprites[playerSpriteId].um_b_221();
                            }
                        }
                    }
                }

                if (var56 == 2) {
                    int var60 = ((menuSprites[4] == null && menuSprites[7] == null) ? 1 : 0);
                    int var61 = ((u_z_Y | GameEngine.hasJustResumed && (var60 == 0)) ? 1 : 0);
                    int screenHeight5 = DeviceConfig.screenHeight;
                    int screenWidth5 = DeviceConfig.screenWidth;
                    GameEngine.um_b_251(GameEngine.graphics, 0, 0, screenWidth5, screenHeight5);
                    if (!u_z_q || u_i_bi != 38 && u_i_bi != 5 && u_i_bi != 6 && u_i_bi != 17) {
                        if (((var61) != 0)) {
                            AnimatedSprite sprite7 = menuSprites[4];
                            Graphics graphics6 = GameEngine.graphics;
                            sprite7.um_a_164(graphics6, 0, 0, 0, 0, 0, 0);
                            sprite7 = menuSprites[4];
                            Graphics graphics7 = GameEngine.graphics;
                            sprite7.um_a_164(graphics7, 1, 0, 0, 0, 0, 0);
                            if (u_z_q) {
                                if (um_a_64()) {
                                    u_aoi_c[2].um_a_71(0);
                                    sprite7 = u_aoi_c[2];
                                    String text6 = u_str_e;
                                    Graphics graphics8 = GameEngine.graphics;
                                    sprite7.um_a_167(graphics8, text6, 5, 304, 36, true);
                                }
                            } else {
                                u_aoi_c[0].um_a_71(0);
                                sprite7 = u_aoi_c[0];
                                String text7 = u_str_d;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite7.um_a_167(graphics9, text7, 5, 304, 36, true);
                            }

                            u_z_Y = false;
                        }

                        int var71 = u_i_bf == 0 ? 100 : u_i_bf;
                        if (((u_i_bh & 2) != 0 || (u_i_bh & 8) != 0) && (var61 != 0)) {
                            byte var72 = 0;
                            int var73 = raceThumbnailFrame[var72];
                            AnimatedSprite sprite8 = menuSprites[7];
                            var61 = screenCenterX;
                            Graphics graphics10 = GameEngine.graphics;
                            sprite8.um_a_164(graphics10, 0, var61, 0, 0, 0, 0);
                            if (u_z_B) {
                                if (u_i_bH == 2) {
                                    menuSprites[9].um_a_71(0);
                                    int var76 = 16711680;
                                    GameEngine.graphics.setColor(var76);
                                    sprite8 = menuSprites[9];
                                    int var77 = u_aai_g[u_as_a[16]][0];
                                    Graphics graphics11 = GameEngine.graphics;
                                    sprite8.um_a_164(graphics11, var77, 15, 65, 0, 0, 0);
                                    if (u_i_bH > 0) {
                                        GameEngine.um_d_288(15, 65, 95, 47);
                                    }

                                    sprite8 = menuSprites[9];
                                    var56 = u_aai_g[u_as_a[16]][1];
                                    Graphics graphics12 = GameEngine.graphics;
                                    sprite8.um_a_164(graphics12, var56, 75, 75, 0, 0, 0);
                                    if (u_i_bH > 1) {
                                        GameEngine.um_d_288(75, 75, 95, 47);
                                    }

                                    sprite8 = menuSprites[9];
                                    int var80 = u_aai_g[u_as_a[16]][u_i_bH];
                                    int var81 = 15 + u_i_bH * 60;
                                    var61 = 65 + u_i_bH * 10;
                                    var60 = var81;
                                    var56 = var80;
                                    Graphics graphics13 = GameEngine.graphics;
                                    sprite8.um_a_164(graphics13, var56, var60, var61, 0, 0, 0);
                                } else {
                                    menuSprites[9].um_a_71(u_i_bH == 2 ? 0 : 1);
                                    sprite8 = menuSprites[9];
                                    var60 = u_aai_g[u_as_a[16]][2];
                                    Graphics graphics14 = GameEngine.graphics;
                                    sprite8.um_a_164(graphics14, var60, 135, 85, 0, 0, 0);
                                    menuSprites[9].um_a_71(u_i_bH > 1 ? 0 : 1);
                                    sprite8 = menuSprites[9];
                                    var61 = u_aai_g[u_as_a[16]][1];
                                    Graphics graphics15 = GameEngine.graphics;
                                    sprite8.um_a_164(graphics15, var61, 75, 75, 0, 0, 0);
                                    int var85 = 16711680;
                                    GameEngine.graphics.setColor(var85);
                                    if (u_i_bH > 1) {
                                        GameEngine.um_d_288(75, 75, 95, 47);
                                    }

                                    menuSprites[9].um_a_71(0);
                                    sprite8 = menuSprites[9];
                                    var56 = u_aai_g[u_as_a[16]][0];
                                    Graphics graphics16 = GameEngine.graphics;
                                    sprite8.um_a_164(graphics16, var56, 15, 65, 0, 0, 0);
                                    if (u_i_bH > 0) {
                                        GameEngine.um_d_288(15, 65, 95, 47);
                                    }

                                    menuSprites[9].um_a_71(0);
                                    sprite8 = menuSprites[9];
                                    int var87 = u_aai_g[u_as_a[16]][u_i_bH];
                                    int var88 = 15 + u_i_bH * 60;
                                    int var89 = 65 + u_i_bH * 10;
                                    var73 = var88;
                                    var61 = var87;
                                    Graphics graphics17 = GameEngine.graphics;
                                    sprite8.um_a_164(graphics17, var61, var73, var89, 0, 0, 0);
                                }
                            } else {
                                menuSprites[9].um_a_71(0);
                                sprite8 = menuSprites[9];
                                int var91 = UIfc_k.CUP_TRACK3_X;
                                byte var92 = (byte)var73;
                                Graphics graphics18 = GameEngine.graphics;
                                sprite8.um_a_164(graphics18, var92, var91, 65, 0, 0, 0);
                            }

                            int var94 = u_aai_i[getDriverField(u_i_bM, 0)][3];
                            if (menuSprites[var94] != null) {
                                u_aoi_c[0].um_a_71(0);
                                sprite8 = u_aoi_c[0];
                                byte var95 = 0;
                                String text8 = raceTrackNames[var95];
                                int var97 = DeviceConfig.screenWidth >> 1;
                                String text9 = text8;
                                Graphics graphics19 = GameEngine.graphics;
                                sprite8.um_a_167(graphics19, text9, var97, 10, 17, true);
                                int[] ints = new int[4];
                                menuSprites[var94].um_a_205(ints, 0, 0, 0, 0);
                                sprite8 = menuSprites[var94];
                                Graphics graphics20 = GameEngine.graphics;
                                sprite8.um_a_164(graphics20, 0, 10, 270, 0, 0, 0);
                                sprite8 = menuSprites[7];
                                Graphics graphics21 = GameEngine.graphics;
                                sprite8.um_a_164(graphics21, 1, 0, 150, 0, 0, 0);
                                menuSprites[7].um_a_111(1, 0, ints, 0);
                                u_aoi_c[1].um_a_71(1);
                                sprite8 = u_aoi_c[1];
                                int var103 = ints[2] - ints[0] >> 1;
                                String text10 = u_str_f;
                                Graphics graphics22 = GameEngine.graphics;
                                sprite8.um_a_167(graphics22, text10, var103, 152, 17, true);
                            }

                            u_aoi_c[2].um_a_71(1);
                            short[] shorts6 = u_aoi_c[2].um_a_150(u_str_g, 70);
                            sprite8 = u_aoi_c[2];
                            Graphics graphics23 = GameEngine.graphics;
                            String text11 = u_str_g;
                            int var109 = 155 + (110 - shorts6[0] * u_aoi_c[2].um_d_276() >> 1);
                            short[] shorts7 = shorts6;
                            String text12 = text11;
                            Graphics g4 = graphics23;
                            sprite8.um_a_168(g4, text12, shorts7, 235, var109, 0, -1, 24, -1);
                        }

                        AnimatedSprite sprite9 = menuSprites[23];
                        int var114;
                        if ((var114 = 240 * u_i_bg / var71) > 240) {
                            var114 = 240;
                        }

                        GameEngine.graphics.setColor(0);
                        GameEngine.um_c_274(GameEngine.graphics, 0, 306, 240, 14);
                        int var115 = var114;
                        GameEngine.um_b_251(GameEngine.graphics, 0, 308, var115, 10);
                        int var116 = var114 - 240;
                        Graphics graphics24 = GameEngine.graphics;
                        sprite9.um_a_164(graphics24, 0, var116, 308, 0, 0, 0);
                        int screenHeight6 = DeviceConfig.screenHeight;
                        int screenWidth6 = DeviceConfig.screenWidth;
                        GameEngine.um_b_251(GameEngine.graphics, 0, 0, screenWidth6, screenHeight6);
                    }
                }
                break;
            case 5:
                int var120 = var0;
                if (var0 == 0) {
                    um_u_378();
                    u_z_Y = true;
                    boolean var121 = false;
                    byte var122 = 5;
                    boolean var123 = false;
                    km_a_148(0, var122, var121, 0);
                    saveGameData();
                    unusedSavedByte15 = 100000;
                }

                if (var120 == 1) {
                    int justReleasedKey2 = GameEngine.getJustReleasedKey();
                    um_g_314(milliToFixed(GameEngine.frameDeltaMs));
                    if (u_z_y != um_a_64()) {
                        u_z_y = !u_z_y;
                        u_z_Y = true;
                    }

                    if (justReleasedKey2 == 5 || justReleasedKey2 == 11) {
                        um_g_313(6);
                    }
                }

                if (var120 == 2 && u_z_Y) {
                    AnimatedSprite sprite10 = menuSprites[1];
                    Graphics graphics25 = GameEngine.graphics;
                    sprite10.um_a_164(graphics25, 0, 0, 0, 0, 0, 0);
                    if (u_z_y) {
                        u_aoi_c[0].um_a_71(2);
                        sprite10 = u_aoi_c[0];
                        Graphics graphics26 = GameEngine.graphics;
                        String text13 = GameEngine.um_b_224(22);
                        int var129 = DeviceConfig.screenWidth >> 1;
                        var120 = UIfc_w.u_i_b;
                        int var130 = var129;
                        String text14 = text13;
                        Graphics g5 = graphics26;
                        sprite10.um_a_167(g5, text14, var130, var120, 33, true);
                    }

                    u_z_Y = false;
                }
                break;
            case 6:
                int var133 = var0;
                if (var0 == 0) {
                    um_m_354(6);
                    um_n_359(u_as_a[6]);
                    setScreenTitle(27);
                    um_b_229(1, -1);
                    u_z_Y = true;
                    u_i_bD = 0;
                    u_z_B = false;
                    GameEngine.mapKey(false, 50, 8);
                    GameEngine.mapKey(false, 52, 10);
                    GameEngine.mapKey(false, 54, 12);
                    GameEngine.mapKey(false, 56, 14);
                    GameEngine.mapKey(false, 53, 11);
                    if (previousGameState == 4 || previousGameState == 46) {
                        boolean var134 = false;
                        byte var135 = 5;
                        boolean var136 = false;
                        km_a_148(0, var135, var134, 0);
                    }

                    um_a_199(u_ai_H);
                }

                if (var133 == 3) {
                    u_as_a[6] = (short)u_i_bm;
                    u_i_bo = 6;
                }

                if (var133 == 1) {
                    if (um_c_257()) {
                        u_z_Y = true;
                        break;
                    }

                    um_W_57();
                    byte var137 = -1;
                    if (!InGamePromotion.um_a_64()) {
                        var137 = -3;
                    }

                    if (u_i_bD > 0) {
                        u_i_bD--;
                    }

                    if (u_i_bA == 0 && !u_z_z && u_i_bD == 0 && handleMenuNavigation(1, var137, 3, 3, false, false)) {
                        u_z_z = true;
                        u_i_bC = 6;
                        u_i_bD = 8;
                    }

                    if (u_z_z) {
                        if (u_i_bD == 0) {
                            u_i_bB = Math.max(-240, u_i_bB - 96);
                        }
                    } else {
                        u_i_bA = Math.max(0, u_i_bA - 96);
                    }

                    if (u_z_z && u_i_bB == -240 && u_i_bC == 1 && u_ai_G[u_i_bm] != -1) {
                        if (u_ai_G[u_i_bm] == 17 && !um_k_344(3)) {
                            um_g_313(45);
                        } else {
                            um_g_313(u_ai_G[u_i_bm]);
                        }
                    }

                    um_x_387();
                }

                if (var133 == 2) {
                    drawMenuList(6, u_ai_F);
                    um_w_384();
                }
                break;
            case 7:
                int var138 = var0;
                if (var0 == 0) {
                    um_o_362(2);
                    um_p_365(0);
                    if (u_z_e) {
                        setScreenTitle(8);
                        um_a_125(2, u_ai_J);
                        byte var139 = 14;
                        um_f_308(14, -1);
                    } else {
                        setScreenTitle(24);
                        um_a_125(2, u_ai_I);
                        byte var140 = 25;
                        um_f_308(25, -1);
                    }

                    um_b_229(1, 2);
                }

                if (var138 == 4) {
                    um_p_365(0);
                }

                if (var138 == 5) {
                    um_p_365(0);
                }

                if (var138 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_p_365(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_bp == 0) {
                            um_l_347();
                        } else if (u_i_bp == 1) {
                            showOnDisplay();
                            um_g_313(-1);
                        }
                    }
                }

                boolean var141;
                if (var138 == 2 && (var141 = u_z_Y | GameEngine.hasJustResumed)) {
                    if (u_z_e) {
                        switch (u_i_bR) {
                            case 41:
                                um_Y_60();
                                break;
                            case 42:
                            case 43:
                                um_q_366();
                        }
                    } else {
                        drawMenuList(6, u_ai_F);
                    }

                    drawPopup(u_i_bp, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_Y = false;
                }
                break;
            case 8:
                int var142 = var0;
                if (var0 == 0) {
                    um_o_362(2);
                    um_p_365(0);
                    um_f_308(7, 14);
                    um_a_125(2, u_ai_J);
                    um_b_229(1, 2);
                }

                if (var142 == 4) {
                    um_p_365(0);
                }

                if (var142 == 5) {
                    um_p_365(0);
                }

                if (var142 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_p_365(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_bp == 0) {
                            um_l_347();
                        } else if (u_i_bp == 1) {
                            um_a_77(4, 6);
                            pushOrRewindToState(4);
                            u_z_B = false;
                            u_z_e = false;
                        }
                    }
                }

                boolean var143;
                if (var142 == 2 && (var143 = u_z_Y | GameEngine.hasJustResumed)) {
                    switch (u_i_bR) {
                        case 41:
                            um_Y_60();
                            break;
                        case 42:
                        case 43:
                            um_q_366();
                    }

                    drawPopup(u_i_bp, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_Y = false;
                }
                break;
            case 9:
                int var144 = var0;
                if (var0 == 0) {
                    um_o_362(2);
                    um_p_365(0);
                    byte var145 = 15;
                    um_f_308(15, -1);
                    um_a_125(2, u_ai_J);
                    um_b_229(1, 2);
                }

                if (var144 == 4) {
                    um_p_365(0);
                }

                if (var144 == 5) {
                    um_p_365(0);
                }

                if (var144 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_p_365(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_bp == 0) {
                            um_l_347();
                        } else if (u_i_bp == 1) {
                            isRaceLoaded = false;
                            showOnDisplay();
                            pushOrRewindToState(40);
                        }
                    }
                }

                boolean var146;
                if (var144 == 2 && (var146 = u_z_Y | GameEngine.hasJustResumed)) {
                    switch (u_i_bR) {
                        case 41:
                            um_Y_60();
                            break;
                        case 42:
                        case 43:
                            um_q_366();
                    }

                    drawPopup(u_i_bp, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_Y = false;
                }
                break;
            case 10:
                int var147 = var0;
                if (var0 == 0) {
                    um_o_362(2);
                    um_p_365(0);
                    setScreenTitle(16);
                    setPopupTitle(25);
                    um_a_125(2, u_ai_I);
                    um_b_229(1, 2);
                    u_z_Y = true;
                }

                if (var147 == 4) {
                    um_p_365(0);
                }

                if (var147 == 5) {
                    um_p_365(0);
                }

                if (var147 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_p_365(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_bp == 1) {
                            um_S_49();
                            initRecordTables();
                            um_o_360();
                            um_n_357();
                            saveGameData();
                        }

                        um_l_347();
                    }
                }

                boolean var148;
                if (var147 == 2 && (var148 = u_z_Y | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite11 = menuSprites[4];
                    Graphics graphics27 = GameEngine.graphics;
                    sprite11.um_a_164(graphics27, 0, 0, 0, 0, 0, 0);
                    sprite11 = menuSprites[4];
                    Graphics graphics28 = GameEngine.graphics;
                    sprite11.um_a_164(graphics28, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    sprite11 = menuSprites[7];
                    int var152 = screenBottom - 32;
                    int screenCenterX4 = screenCenterX;
                    Graphics graphics29 = GameEngine.graphics;
                    sprite11.um_a_164(graphics29, 0, screenCenterX4, var152, 0, 0, 0);
                    drawPopup(u_i_bp, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_Y = false;
                }
                break;
            case 12:
                um_s_374(var0);
                break;
            case 14:
                int var155 = var0;
                if (var0 == 0) {
                    um_m_354(um_h_318());
                    um_n_359(u_as_a[14]);
                    setScreenTitle(32);
                    um_b_229(1, 2);
                    u_z_Y = true;
                    u_i_bL = u_i_bM = u_i_bm;
                    u_i_bN = 0;
                    um_a_199(u_ai_K);
                    u_i_bF = 0;
                    u_i_bG = -1;
                }

                if (var155 == 3) {
                    u_as_a[14] = (short)u_i_bm;
                }

                if (var155 == 1) {
                    int var156 = u_i_bm;
                    int var157 = menuSprites[getDriverPortraitSpriteId(u_i_bm)].paletteCount;
                    if (u_i_bF == 0) {
                        boolean var158;
                        int var159 = (var158 = um_i_330(u_i_bm)) ? 7 : 5;
                        int var160 = var158 ? 7 : 5;
                        um_b_229(var158 ? 1 : -1, 2);
                        if (handleMenuInputWithFlag(var157, var159, var160, true) && u_i_bF == 0) {
                            u_i_bu = u_i_bM;
                            u_str_g = GameEngine.um_b_224(263 + GameEngine.randomRange(0, 7));
                            if (u_z_B) {
                                um_g_313(16);
                            } else {
                                um_g_313(12);
                            }
                        } else {
                            u_i_bL = u_i_bM;
                            u_i_bM = u_i_bm;
                            u_i_bN = u_as_c[u_i_bm];
                            if (var156 != u_i_bm) {
                                u_i_bF = 300;
                            }

                            u_i_bG = -1;
                        }

                        boolean keyJustReleased = GameEngine.isKeyJustReleased(1) || GameEngine.isKeyJustReleased(8);
                        boolean keyJustReleased2 = GameEngine.isKeyJustReleased(2) || GameEngine.isKeyJustReleased(14);
                        boolean keyJustReleased3 = GameEngine.isKeyJustReleased(3) || GameEngine.isKeyJustReleased(10);
                        boolean keyJustReleased4 = GameEngine.isKeyJustReleased(4) || GameEngine.isKeyJustReleased(12);
                        boolean var165 = false;
                        int var166 = um_h_318();
                        if (keyJustReleased && u_i_bF == 0) {
                            u_i_bm = (var166 / 2 + u_i_bm) % var166;
                        }

                        if (keyJustReleased2 && u_i_bF == 0) {
                            u_i_bm = (var166 * 3 / 2 + u_i_bm) % var166;
                        }

                        if ((u_i_bm & 1) == 0) {
                            if (keyJustReleased3 && u_i_bF == 0) {
                                var165 = true;
                                u_i_bm++;
                            }
                        } else if (keyJustReleased4 && u_i_bF == 0) {
                            var165 = true;
                            u_i_bm--;
                        }

                        if ((keyJustReleased || keyJustReleased2 || var165) && u_i_bF == 0) {
                            u_z_Y = true;
                            u_i_bL = u_i_bM;
                            u_i_bM = u_i_bm;
                            u_i_bN = u_as_c[u_i_bm];
                            if (var156 != u_i_bm) {
                                u_i_bF = 300;
                            }

                            u_i_bG = 1;
                        }

                        if (!var158) {
                            um_x_387();
                        }
                    } else if ((u_i_bF = u_i_bF - GameEngine.frameDeltaMs) < 0) {
                        u_i_bF = 0;
                    }
                }

                if (var155 == 2) {
                    AnimatedSprite sprite12 = menuSprites[4];
                    Graphics graphics30 = GameEngine.graphics;
                    sprite12.um_a_164(graphics30, 0, 0, 0, 0, 0, 0);
                    sprite12 = menuSprites[4];
                    Graphics graphics31 = GameEngine.graphics;
                    sprite12.um_a_164(graphics31, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    sprite12 = menuSprites[7];
                    var155 = screenBottom - 32;
                    int screenCenterX5 = screenCenterX;
                    Graphics graphics32 = GameEngine.graphics;
                    sprite12.um_a_164(graphics32, 0, screenCenterX5, var155, 0, 0, 0);
                    um_A_1();
                    if (!um_i_330(u_i_bm)) {
                        um_w_384();
                    }
                }
                break;
            case 15:
                int var172 = var0;
                if (var0 == 0) {
                    um_m_354(4);
                    um_n_359(u_as_a[15]);
                    u_i_bD = 0;
                    setScreenTitle(192);
                    um_b_229(1, 2);
                    um_a_199(u_ai_N);
                    u_z_Y = true;
                }

                if (var172 == 3) {
                    u_as_a[15] = (short)u_i_bm;
                    u_i_bo = 15;
                }

                if (var172 == 1) {
                    if (u_i_bD > 0) {
                        u_i_bD--;
                    }

                    if (u_i_bA == 0 && !u_z_z && u_i_bD == 0 && handleMenuInput(1, 7, 3)) {
                        u_z_z = true;
                        u_i_bC = 4;
                        u_i_bD = 8;
                    }

                    if (u_z_z) {
                        if (u_i_bD == 0) {
                            u_i_bB = Math.max(-240, u_i_bB - 96);
                        }
                    } else {
                        u_i_bA = Math.max(0, u_i_bA - 96);
                    }

                    if (u_z_z && u_i_bB == -240 && u_i_bC == 1 && u_ai_M[u_i_bm] != -1) {
                        selectedEventCategory = 0 + u_i_bm + 2;
                        um_g_313(u_ai_M[u_i_bm]);
                    }

                    um_x_387();
                }

                if (var172 == 2) {
                    drawMenuList(4, u_ai_L);
                    um_w_384();
                }
                break;
            case 16:
                stateCupSelect(var0);
                break;
            case 17:
                int var173 = var0;
                if (var0 == 0) {
                    um_m_354(5);
                    um_n_359(u_as_a[17]);
                    u_z_B = false;
                    setScreenTitle(150);
                    um_b_229(1, 2);
                    um_a_199(u_ai_Q);
                    u_z_Y = true;
                    u_i_bD = 0;
                    um_u_378();
                    if (!isSoundPlaying(0) && (previousGameState == 4 || previousGameState == 38)) {
                        um_b_239(0, 5, false);
                    }
                }

                if (var173 == 3) {
                    u_as_a[17] = (short)u_i_bm;
                    u_i_bo = 17;
                }

                if (var173 == 1) {
                    if (u_i_bD > 0) {
                        u_i_bD--;
                    }

                    if (u_i_bA == 0 && !u_z_z && u_i_bD == 0) {
                        if (handleMenuInput(1, 3, 3)) {
                            u_z_z = true;
                            u_i_bC = 5;
                            u_i_bD = 8;
                        }

                        if (GameEngine.isKeyJustPressed(19)) {
                            um_l_347();
                            um_l_347();
                            um_g_313(6);
                        }
                    }

                    if (u_z_z) {
                        if (u_i_bD == 0) {
                            u_i_bB = Math.max(-240, u_i_bB - 96);
                        }
                    } else {
                        u_i_bA = Math.max(0, u_i_bA - 96);
                    }

                    if (u_z_z && u_i_bB == -240 && u_i_bC == 1 && u_ai_P[u_i_bm] != -1) {
                        if (u_i_bm == 1) {
                            selectedEventCategory = 0;
                        } else if (u_i_bm == 2) {
                            selectedEventCategory = 1;
                        } else if (u_i_bm == 0) {
                            selectedEventCategory = 0;
                            u_z_B = true;
                        }

                        if (u_i_bm != 4) {
                            um_g_313(u_ai_P[u_i_bm]);
                        } else {
                            um_Q_45();
                            um_a_77(2, 41);
                            um_g_313(4);
                        }
                    }

                    um_x_387();
                    um_g_314(milliToFixed(GameEngine.frameDeltaMs));
                }

                if (var173 == 2) {
                    drawMenuList(5, u_ai_O);
                    um_w_384();
                }
                break;
            case 18:
                stateClassSelect(var0);
                break;
            case 30:
                stateOptions(var0);
                break;
            case 31:
                int var174 = var0;
                if (var0 == 0) {
                    um_m_354(21);
                    um_n_359(0);
                    setScreenTitle(34);
                    um_b_229(-1, 2);
                    u_i_bO = 75;
                    u_z_Y = true;
                }

                if (var174 == 1) {
                    u_i_bE++;
                    handleMenuInputWithFlag(1, 5, 5, true);
                }

                int var175;
                if (var174 == 2 && ((var175 = ((u_z_Y | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
                    AnimatedSprite sprite13 = menuSprites[4];
                    Graphics graphics33 = GameEngine.graphics;
                    sprite13.um_a_164(graphics33, 0, 0, 0, 0, 0, 0);
                    sprite13 = menuSprites[4];
                    Graphics graphics34 = GameEngine.graphics;
                    sprite13.um_a_164(graphics34, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    GameEngine.um_d_281(-1442840576);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, screenWidth, 0 + screenBottom - 64);
                    sprite13 = menuSprites[7];
                    int var179 = screenBottom - 32;
                    int screenCenterX6 = screenCenterX;
                    Graphics graphics35 = GameEngine.graphics;
                    sprite13.um_a_164(graphics35, 0, screenCenterX6, var179, 0, 0, 0);
                    String text15 = GameEngine.um_b_224(var179 = 104 + (u_i_bm << 1));
                    short[] shorts8 = u_aoi_c[2].um_a_150(text15, 200);
                    sprite13 = u_aoi_c[2];
                    int var184 = UIfc_h.u_i_a;
                    short[] shorts9 = shorts8;
                    String text16 = text15;
                    Graphics graphics36 = GameEngine.graphics;
                    sprite13.um_a_168(graphics36, text16, shorts9, var184, 40, 0, -1, 17, -1);
                    int var188;
                    String text17 = GameEngine.um_b_224(var188 = 103 + (u_i_bm << 1));
                    short[] shorts10;
                    if ((shorts10 = u_aoi_c[2].um_a_150(text17, 200))[0] <= 9) {
                        u_i_bO = 75;
                        u_z_Y = false;
                    } else {
                        int var191 = (shorts10[0] - 9) * (u_aoi_c[2].um_d_276() + u_aoi_c[2].um_c_255());
                        GameEngine.graphics.setColor(0);
                        GameEngine.graphics.fillRect(UIfc_h.u_i_c + 100, 75, 4, 145);
                        GameEngine.graphics.setColor(16711680);
                        GameEngine.graphics.fillRect(UIfc_h.u_i_c + 100, 75, 3, 144);
                        var175 = 75 - var191;
                        if (!GameEngine.isKeyHeld(1) && !GameEngine.isKeyHeld(8)) {
                            if ((GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14)) && u_i_bO > var175) {
                                u_i_bO -= 3;
                            }
                        } else if (u_i_bO < 75) {
                            u_i_bO += 3;
                        }

                        int var192 = UIfc_h.u_i_c - 5 + 100;
                        screenCenterX6 = (75 - u_i_bO) * 130 / var191;
                        if (u_i_bO >= 75) {
                            screenCenterX6 = 0;
                        } else if (u_i_bO <= var175) {
                            screenCenterX6 = 132;
                        }

                        sprite13 = menuSprites[5];
                        var191 = screenCenterX6 + 72;
                        int var193 = var192;
                        Graphics graphics37 = GameEngine.graphics;
                        sprite13.um_a_164(graphics37, 0, var192, var191, 2, 0, 0);
                        sprite13 = menuSprites[5];
                        var191 = screenCenterX6 + 72 + 20;
                        Graphics graphics38 = GameEngine.graphics;
                        sprite13.um_a_164(graphics38, 0, var193, var191, 0, 0, 0);
                    }

                    um_e_301(0, 72, DeviceConfig.screenWidth, 145);
                    sprite13 = u_aoi_c[2];
                    int var196 = u_i_bO;
                    int var197 = UIfc_h.u_i_a;
                    short[] shorts11 = shorts10;
                    String text18 = text17;
                    Graphics graphics39 = GameEngine.graphics;
                    sprite13.um_a_168(graphics39, text18, shorts11, var197, var196, 0, -1, 17, -1);
                    byte var201 = -1;
                    switch (var188) {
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

                    um_e_301(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                    if (var201 >= 0) {
                        sprite13 = menuSprites[25];
                        byte var202 = var201;
                        Graphics graphics40 = GameEngine.graphics;
                        sprite13.um_a_164(graphics40, var202, 105, 240, 0, 0, 0);
                    }

                    u_aoi_c[2].um_a_71(3);
                    numberBuffer.delete(0, numberBuffer.length());
                    numberBuffer.append("< ");
                    numberBuffer.append(u_i_bm + 1);
                    numberBuffer.append("/");
                    numberBuffer.append(21);
                    numberBuffer.append(" >");
                    sprite13 = u_aoi_c[2];
                    Graphics graphics41 = GameEngine.graphics;
                    String text19 = numberBuffer.toString();
                    int var206 = UIfc_h.u_i_b;
                    String text20 = text19;
                    Graphics g6 = graphics41;
                    sprite13.um_a_167(g6, text20, var206, 275, 17, true);
                }
                break;
            case 32:
                stateAbout(var0);
                break;
            case 33:
                um_x_389(var0);
                break;
            case 34:
                stateInGameOptions(var0);
                break;
            case 35:
                int var209 = var0;
                if (var0 == 0) {
                    setPopupTitle(62);
                    um_a_125(1, null);
                    um_m_354(1);
                    um_n_359(0);
                    um_b_229(-1, 2);
                    u_z_Y = true;
                }

                if (var209 == 1) {
                    handleMenuInputWithFlag(1, 5, 5, true);
                }

                boolean var210;
                if (var209 == 2 && (var210 = u_z_Y | GameEngine.hasJustResumed)) {
                    switch (u_i_bR) {
                        case 41:
                            um_Y_60();
                            break;
                        case 42:
                        case 43:
                            um_q_366();
                    }

                    int var211 = DeviceConfig.screenWidth >> 1;
                    int var212 = DeviceConfig.screenHeight >> 1;
                    drawPopupFrame(var211, var212);
                    drawPopupHeadline(var211, var212);
                    int[] ints2 = new int[4];
                    menuSprites[3].um_a_111(u_i_cw, 0, ints2, 0);
                    u_aoi_c[2].um_a_71(1);
                    short[] shorts12 = u_aoi_c[2].um_a_150(GameEngine.um_b_224(25 + u_i_bm), screenWidth - 30);
                    AnimatedSprite sprite14 = u_aoi_c[2];
                    Graphics graphics42 = GameEngine.graphics;
                    String text21 = GameEngine.um_b_224(25 + u_i_bm);
                    shorts12 = shorts12;
                    String text22 = text21;
                    Graphics g7 = graphics42;
                    sprite14.um_a_168(g7, text22, shorts12, 15, 170, 0, -1, 6, -1);
                    u_z_Y = false;
                }
                break;
            case 36:
                um_z_395(var0);
                break;
            case 37:
                stateRatePrompt(var0);
                break;
            case 38:
                um_A_3(var0);
                break;
            case 39:
                um_B_6(var0);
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
                int var220 = var0;
                if (var0 == 0) {
                    um_o_362(2);
                    um_p_365(0);
                    setPopupTitle(26);
                    um_a_125(2, u_ai_I);
                    um_b_229(1, 2);
                    u_z_Y = true;
                }

                if (var220 == 4) {
                    um_p_365(0);
                }

                if (var220 == 5) {
                    um_p_365(0);
                }

                if (var220 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_p_365(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        um_l_347();
                        um_O_42(3);
                        saveGameData();
                        if (u_i_bp == 0) {
                            pushOrRewindToState(17);
                        } else {
                            um_Q_45();
                            um_a_77(2, 41);
                            um_g_313(4);
                        }
                    }
                }

                boolean var221;
                if (var220 == 2 && (var221 = u_z_Y | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite15 = menuSprites[4];
                    Graphics graphics43 = GameEngine.graphics;
                    sprite15.um_a_164(graphics43, 0, 0, 0, 0, 0, 0);
                    sprite15 = menuSprites[4];
                    Graphics graphics44 = GameEngine.graphics;
                    sprite15.um_a_164(graphics44, 1, 0, 0, 0, 0, 0);
                    sprite15 = menuSprites[7];
                    int var225 = screenBottom - 32;
                    int screenCenterX7 = screenCenterX;
                    Graphics graphics45 = GameEngine.graphics;
                    sprite15.um_a_164(graphics45, 0, screenCenterX7, var225, 0, 0, 0);
                    drawPopup(u_i_bp, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                }
                break;
            case 46:
                um_I_27(var0);
        }

        if (var0 == 2 && gameState != 33 && gameState != 34) {
            u_i_F++;
            raceFrameCount++;
        }
    }

    public final void um_a_63() {
        if (!k_z_e) {
            k_z_e = true;

            try {
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (isSoundPlaying(0)) {
                    k_i_g = um_a_62();
                } else {
                    k_i_g = -1;
                }

                um_f_305(5);
                showOnDisplay();
                SoundManager.postRelease(0);
            } catch (Exception e) {
            }

            super.um_a_63();
        }
    }

    public final void um_b_221() {
        if (k_z_e) {
            try {
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                if (gameState != 42 && km_g_603(k_i_g)) {
                    boolean var0 = false;
                    int var1 = k_i_g;
                    boolean var2 = false;
                    km_a_148(0, var1, var0, 0);
                }

                um_f_305(4);
            } catch (Exception e) {
            }

            k_z_e = false;
            super.um_b_221();
        }
    }

    private static void um_g_313(int var0) {
        if (stateStackDepth < 32) {
            um_e_296(var0);
            k_ai_c[stateStackDepth++] = var0;
        }
    }

    private static void um_l_347() {
        if (stateStackDepth > 0) {
            um_e_296(k_ai_c[--stateStackDepth - 1]);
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
            um_l_347();
        } else {
            um_g_313(var0);
        }
    }

    static int getStackedState(int var0) {
        return var0 <= 32 && var0 > 0 ? k_ai_c[var0 - 1] : 0;
    }

    private static void um_a_77(int var0, int var1) {
        u_i_bh = var0;
        u_i_bi = var1;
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
        (sprite = new AnimatedSprite()).um_a_192(GameEngine.um_a_73(var0), 0);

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
            sprite.um_b_221();
        }

        return sprite;
    }

    private static void initSoundSystem() {
        try {
            GameEngine.loadMimeTypeTable("/0");
            SoundManager.um_b_226(23);
            SoundManager.um_e_296(100);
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
            u_ai_bf[var0] = var1;
        }
    }

    private static AnimatedSprite loadSpriteSimple(int var0, boolean var1, int var2, int var3) {
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).um_a_192(GameEngine.um_a_73(var0), 0);
        if (var1) {
            for (int var5 = 0; var5 < sprite.paletteCount; var5++) {
                sprite.um_a_83(var5, 0, -1, -1);
            }

            sprite.um_b_221();
        }

        return sprite;
    }

    private static void um_a_119(int var0, boolean var1) {
        menuSprites[var0] = loadSpriteSimple(var0, var1, 0, -1);
    }

    private static void prepareMenuSprite(int var0) {
        menuSprites[var0].um_a_83(0, 0, -1, -1);
        menuSprites[var0].um_b_221();
    }

    private static void um_k_343(int var0) {
        for (int var1 = 0; var1 < menuSprites[var0].paletteCount; var1++) {
            menuSprites[var0].um_a_83(var1, 0, -1, -1);
        }

        menuSprites[var0].um_b_221();
    }

    private static void unloadMenuSprite(int var0) {
        if (var0 >= 0) {
            if (menuSprites[var0] != null) {
                menuSprites[var0].um_a_63();
            }

            menuSprites[var0] = null;
        }
    }

    private static void um_b_229(int var0, int var1) {
        u_i_bl = var0;
        u_i_bk = var1;
    }

    private static String getSoftKeyLabel(int var0) {
        return var0 < 4 && var0 > -1 ? u_astr_a[var0] : null;
    }

    private static void um_m_354(int var0) {
        if (u_as_c == null) {
            u_as_c = new short[32];
        } else {
            for (int var1 = 0; var1 < 32; var1++) {
                u_as_c[var1] = 0;
            }
        }

        u_i_bC = var0;
        u_i_bm = 0;
        u_i_bn = var0;
        u_i_bA = DeviceConfig.screenWidth;
        u_i_bB = 0;
        u_z_z = false;
    }

    private static void um_n_359(int var0) {
        if (var0 >= u_i_bn && u_i_bn != 0) {
            var0 %= u_i_bn;
        }

        u_i_bm = var0;
    }

    private static boolean handleMenuInput(int var0, int var1, int var2) {
        return handleMenuNavigation(1, -1, var1, var2, false, false);
    }

    private static boolean handleMenuInputWithFlag(int var0, int var1, int var2, boolean var3) {
        return handleMenuNavigation(var0, -1, var1, var2, var3, false);
    }

    private static boolean um_a_104(int var0, int var1, int var2, boolean var3, boolean var4, boolean var5) {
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
                            u_as_c[u_i_bm] = (short)((u_as_c[u_i_bm] + 1) % var0);
                            var6 = true;
                        }
                    } else if (var0 > 1) {
                        u_as_c[u_i_bm] = (short)((u_as_c[u_i_bm] - 1 + var0) % var0);
                        var6 = true;
                    }
                } else if (u_i_bn > 1) {
                    var0 = u_i_bm;

                    do {
                        u_i_bm = (u_i_bm + 1) % u_i_bn;
                    } while ((var1 & 1 << u_i_bm) == 0 && u_i_bm != var0);

                    if (var0 != u_i_bm) {
                        var6 = true;
                    }
                }
            } else {
                var0 = u_i_bm;

                do {
                    u_i_bm = (u_i_bm - 1 + u_i_bn) % u_i_bn;
                } while ((var1 & 1 << u_i_bm) == 0 && u_i_bm != var0);

                if (var0 != u_i_bm) {
                    var6 = true;
                }
            }

            if (var6) {
                u_z_Y = true;
                u_i_by = DeviceConfig.screenWidth;
                u_i_bE = 0;
                u_i_bO = 75;
            }
        }

        if ((var2 & 2) != 0 && (var5 == 18 || var5 == 5 || var5 == 11)) {
            if (gameState != 33 || (u_ai_ak.length != 5 || u_i_bm != 1) && (u_ai_ak.length != 6 || u_i_bm != 2)) {
                if ((var3 & 2) != 0 && gameState != 30 && gameState != 34 && (!u_z_s || gameState != 33 || u_i_bm != 0)) {
                    km_a_148(0, 20, false, 15);
                }

                u_i_bE = 0;
                return true;
            } else {
                u_z_Y = true;
                boolean var7;
                if (!(u_z_r = var7 = !u_z_r)) {
                    showOnDisplay();
                } else {
                    km_a_148(0, 20, false, 15);
                }

                return false;
            }
        } else {
            if ((var2 & 4) != 0 && var5 == 19) {
                um_l_347();
                u_i_bE = 0;
            }

            return false;
        }
    }

    private static void um_o_362(int var0) {
        u_i_bp = 0;
        u_i_bq = var0;
    }

    private static void um_a_125(int var0, int[] ints) {
        u_i_cw = var0;
        u_ai_ak = ints;
    }

    private static void um_p_365(int var0) {
        u_i_bp = 0;
        u_z_Y = true;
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
                if (!keyHeld && (var2 == 2 || var2 == 14) && u_i_bq > 1) {
                    u_i_bp = (u_i_bp + 1) % u_i_bq;
                    var4 = true;
                }
            } else if (u_i_bq > 1) {
                u_i_bp = (u_i_bp - 1 + u_i_bq) % u_i_bq;
                var4 = true;
            }

            if (var4) {
                u_z_Y = true;
            }
        }

        if ((var0 & 2) == 0 || var2 != 18 && var2 != 5 && var2 != 11) {
            if ((var0 & 4) != 0 && var2 == 19) {
                um_l_347();
            }

            return false;
        } else {
            if ((var1 & 2) != 0) {
                if (gameState != 30 && gameState != 34) {
                    km_a_148(0, 20, false, 0);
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

    private static void um_n_357() throws Exception {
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

    private static void um_o_360() throws Exception {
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
        bytes[1] = (byte)u_i_br;
        writeIntLE(bytes, 2, unlockedDriverFlags);
        writeIntLE(bytes, 6, unlockedTrackFlags);
        writeIntLE(bytes, 10, unlockedClassFlags);
        bytes[14] = (byte)unusedSavedByte14;
        bytes[15] = (byte)unusedSavedByte15;
        writeIntLE(bytes, 16, completedCupFlags);
        bytes[17] = (byte)(u_z_ae ? 1 : 0);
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
                if (u_z_J) {
                    return SoundManager.um_a_72(0);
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

    private static int um_y_391(int var0) {
        if (u_z_t && var0 == 11) {
            return 12;
        }

        byte var1;
        switch (var0) {
            case -1:
                var1 = 6;
                break;
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 18:
            default:
                var1 = 0;
                break;
            case 11:
                var1 = 1;
                break;
            case 13:
                var1 = 8;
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

    private static void um_b_239(int var0, int var1, boolean var2) {
        km_a_148(0, var1, var2, 0);
    }

    static void km_a_148(int var0, int var1, boolean var2, int var3) {
        if (u_z_r) {
            if (var1 < 0) {
                return;
            }

            try {
                if (!u_az_b[var1]) {
                    return;
                }

                if (u_z_J) {
                    if (SoundManager.um_a_72(var0) && !km_g_603(var1)) {
                        if (km_g_603(u_i_f)) {
                            return;
                        }

                        if (um_y_391(var1) < um_y_391(SoundManager.getChannelSoundId(var0))) {
                            return;
                        }
                    }

                    if (var1 > 7) {
                        var3 = 7;
                    }

                    if (var1 == 4) {
                        SoundManager.um_a_87(var0, var1, 3, 100, var3);
                    } else {
                        SoundManager.um_a_87(var0, var1, 1, 100, var3);
                    }

                    u_i_f = var1;
                } else {
                    if (u_oy_a == null) {
                        return;
                    }

                    if (SimpleAudioPlayer.isPlaying() && !km_g_603(var1)) {
                        if (km_g_603(u_i_f)) {
                            return;
                        }

                        if (um_y_391(var1) < um_y_391(SoundManager.getChannelSoundId(var0))) {
                            return;
                        }
                    }

                    u_oy_a.km_a_146(var1, var2 ? 1 : 0, true);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            if (u_z_t && var1 == 11) {
                u_z_t = false;
            }
        }
    }

    private static void um_q_368(int var0) {
        try {
            if (!u_z_J) {
                if (u_oy_a != null) {
                    u_oy_a.queueStop();
                }

                return;
            }

            u_i_f = -1;
            SoundManager.um_d_281(0);
        } catch (Exception e) {
        }
    }

    static void showOnDisplay() {
        um_a_62();
        if (u_z_J) {
            if (um_a_62() != 20) {
                um_q_368(0);
                return;
            }
        } else if (u_oy_a != null) {
            u_oy_a.queueStop();
        }
    }

    static int um_a_62() {
        if (u_z_r) {
            if (u_z_J) {
                return u_i_f;
            }

            if (u_oy_a == null) {
                u_oy_a = new SimpleAudioPlayer(23, false);
            }

            return u_oy_a.currentSoundId;
        } else {
            return -1;
        }
    }

    private static void um_q_366() {
        um_a_185(false);
        um_ag_217();
        if (!isRaceFinished) {
            um_ab_212();
            if (selectedEventCategory == 6) {
                drawTutorialOverlay();
            }
        }

        if (isRaceFinished) {
            if (u_z_M && um_a_64()) {
                u_aoi_c[2].um_a_71(0);
                AnimatedSprite sprite = u_aoi_c[2];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_224(50);
                int var3 = DeviceConfig.screenWidth >> 1;
                int var4 = DeviceConfig.screenHeight - 14;
                int var5 = var3;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_167(g, text2, var5, var4, 3, true);
            }

            byte var8 = 0;
            switch (raceEventType[var8]) {
                case 0:
                case 5:
                    u_ot_a.um_a_63();
                    if (u_z_M) {
                        AnimatedSprite sprite2 = menuSprites[14];
                        int var10 = RaceHudLayout.LOSE_PICTURE_Y;
                        int var11 = RaceHudLayout.LOSE_PICTURE_X;
                        int racePosition = playerRacer.racePosition;
                        Graphics graphics2 = GameEngine.graphics;
                        sprite2.um_a_164(graphics2, racePosition, var11, var10, 0, 0, 0);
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
                    if (u_z_L) {
                        if (u_z_aa) {
                            u_ot_a.um_a_63();
                            if (u_z_M) {
                                AnimatedSprite sprite3 = menuSprites[14];
                                int var15 = 14 + playerRacer.racePosition;
                                int var16 = RaceHudLayout.LOSE_PICTURE_Y;
                                int var17 = RaceHudLayout.LOSE_PICTURE_X;
                                int var18 = var15;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite3.um_a_164(graphics3, var18, var17, var16, 0, 0, 0);
                            }
                        } else {
                            u_ot_a.um_a_63();
                            AnimatedSprite sprite4 = menuSprites[14];
                            int var21 = RaceHudLayout.LOSE_PICTURE_Y;
                            int var22 = RaceHudLayout.LOSE_PICTURE_X;
                            Graphics graphics4 = GameEngine.graphics;
                            sprite4.um_a_164(graphics4, 13, var22, var21, 0, 0, 0);
                        }
                    }
            }
        }

        km_H_29();
    }

    private static void um_r_369() {
        RaceEntity.isItemBoxEffectActive = false;
        RaceEntity.isRingEffectActive = false;
        RaceEntity.isCrashEffectActive = false;
        resetSegmentMarks();
        dynamicRoadObjects = null;
        RaceEffects.initEffectPool();
        RaceEntity.deactivateAllProjectiles();
        displayedRingCount = 0;
        byte var0 = 0;
        int[][] ints = eventParams[raceTrackIndex[var0]];
        var0 = 0;
        lapCount = ints[raceVariantIndex[var0]][5];
        var0 = 0;
        if (raceEventType[var0] == 0 && !u_z_B) {
            lapCount = u_as_a[13] + 1;
        }

        u_ai_x = new int[racers.length];
        u_ai_bh = new int[lapCount];
        u_i_fg = 0;
        u_i_fh = 0;
        u_z_ab = true;
        var0 = 0;
        u_i_fi = milliToFixed(trackInfoE[raceTrackIndex[var0]][0] * 10);
        isRaceLoaded = true;
        u_z_ac = false;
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
                    timeAttackMedalTimes[var2] = u_ai_z[u_as_a[12] * 3 + var2];
                }

                if (timeAttackMedalTimes[0] == 0) {
                    hasNoRecordYet = true;
                } else {
                    hasNoRecordYet = false;
                    u_i_bY = timeAttackMedalTimes[0];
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
                um_j_339(0, milliToFixed(GameEngine.randomRange(8, 12) * 1000));
                isStopAndGoPenaltyActive = false;
                stopAndGoViolationCount = 0;
                stopAndGoTime = 0;
                if ((stopAndGoBestScore = u_ai_A[u_as_a[12]]) == 0) {
                    hasNoRecordYet = true;
                } else {
                    u_i_bY = stopAndGoBestScore;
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
                u_i_cE = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var5 = u_i_cC = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints3 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                u_i_cD = var5 + ints3[raceVariantIndex[var0]][7];
                u_ai_am = new int[3];

                for (int var7 = 0; var7 < u_ai_am.length; var7++) {
                    var0 = 0;
                    int[][] ints4 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_am[var7] = milliToFixed(ints4[raceVariantIndex[var0]][var7 + 1]);
                }
                break;
            case 8:
                u_i_cB = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var9 = u_i_cz = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints5 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                u_i_cA = var9 + ints5[raceVariantIndex[var0]][7];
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
        u_i_eP = 0;
        u_i_eQ = -1;
        u_j_d = -1L;
        u_i_aC = 50 + (u_as_a[18] - 1) * 25;
        int var25 = GameEngine.FIXED_ONE * u_i_aC / 100;
        RaceEntity.u_i_aq = um_b_231(RaceEntity.u_i_ak, RaceEntity.u_i_al, var25);
        RaceEntity.u_i_ar = um_b_231(RaceEntity.u_i_am, RaceEntity.u_i_an, var25);
        RaceEntity.u_i_as = um_b_231(RaceEntity.u_i_ao, RaceEntity.u_i_ap, var25);
        um_P_44(1);
        playerRacer.isActive = true;
        playerRacer.currentGear = 1;
        RaceEntity.u_i_F = 0;
        RaceEntity.u_i_B = 0;
        um_Z_61();
        cameraPitch = 0;
        backgroundYawAccum = 0;
        backgroundPitchAccum = 0;
        u_z_I = false;
        raceStartPhase = 0;
        cameraYaw = 0;
        cameraYawExtra = 0;
        cameraLateral = playerRacer.lateralPosition;
        cameraProgress = 0;
        cameraSegment = 0;
        u_i_eE = 0;
        u_i_eG = 0;
        u_i_eH = 0;
        u_i_ew = 0;
        randomizeSpeedLines();
        RaceEntity.um_b_221();
        um_X_59();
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
        u_z_W = true;
        u_i_Z = 0;
        um_a_185(false);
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
        hudLayout = var28;
        hudElementMask = var29;
        um_U_54(0);
        AnimatedSprite sprite = u_aoi_c[2];
        String text = GameEngine.um_b_224(30);
        sprite.um_a_159(text, null);
        lapLabelWidth = AnimatedSprite.textWidth;
        sortRacePositions();
        totalSegments = lapCount * segmentCount;
        cameraLagAccumulator = 0;
        if (eventShortLists != null) {
            var0 = 0;
            short[][] shorts = eventShortLists[raceTrackIndex[var0]];
            var0 = 0;
            if (shorts[raceVariantIndex[var0]] != null) {
                var0 = 0;
                shorts = eventShortLists[raceTrackIndex[var0]];
                var0 = 0;
                label116:
                if (shorts[raceVariantIndex[var0]].length > 0) {
                    if (checkpointTimes != null) {
                        int length = checkpointTimes.length;
                        var0 = 0;
                        short[][] shorts2 = eventShortLists[raceTrackIndex[var0]];
                        var0 = 0;
                        if (length == shorts2[raceVariantIndex[var0]].length * 3) {
                            var28 = 0;

                            while (true) {
                                if (var28 >= checkpointTimes.length) {
                                    break label116;
                                }

                                checkpointTimes[var28] = 0;
                                var28++;
                            }
                        }
                    }

                    checkpointTimes = null;
                    var0 = 0;
                    shorts = eventShortLists[raceTrackIndex[var0]];
                    var0 = 0;
                    checkpointTimes = new int[shorts[raceVariantIndex[var0]].length * 3];
                }
            }
        }

        checkpointTimePopup = -1;
        checkpointDiffPopup = -1;
        checkpointTimePopupFrames = 0;
        checkpointDiffPopupFrames = 0;
    }

    public static void resetSegmentMarks() {
        for (int var0 = 0; var0 < segmentCount; var0++) {
            u_ai_u[var0] = 0;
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
            u_i_bs++;
            int var3;
            if ((var3 = (int)(System.currentTimeMillis() - u_j_b)) <= 0) {
                var3 = 1;
            }

            int var4 = u_i_bs * 100000 / var3;
            GameEngine.graphics.setColor(0);
            int screenWidth2 = DeviceConfig.screenWidth;
            int font = GameEngine.graphics.getFont().getHeight();
            int var7 = screenWidth2;
            GameEngine.um_c_274(GameEngine.graphics, 0, 0, var7, font);
            var7 = 16777215;
            GameEngine.graphics.setColor(var7);
            GameEngine.um_a_152(
                "Fps:" + var2 / 100 + "." + var2 % 100 + " - Avg fps:" + var4 / 100 + "." + var4 % 100 + "seg:" + playerRacer.segmentIndex, 0, 0, 20
            );
            u_j_a = System.currentTimeMillis();
        }
    }

    private static void um_t_375() {
        u_z_u = !u_z_u;
    }

    private static void um_u_378() {
        int var0 = u_i_bx;
        byte var1 = -1;
        u_i_bw = var0 << 1;
        u_z_v = true;
        u_i_bv = var0;
    }

    private static boolean um_a_64() {
        if (u_z_v) {
            return u_i_bw > u_i_bv;
        } else {
            return u_i_bw > 0 ? u_i_bw / u_i_bv % 2 == 0 : false;
        }
    }

    private static boolean um_g_314(int var0) {
        if ((u_i_bw -= var0) < 0) {
            if (!u_z_v) {
                u_i_bw = 0;
                return true;
            }

            u_i_bw = u_i_bw + (u_i_bv << 1);
        }

        return false;
    }

    private static void setScreenTitle(int var0) {
        u_str_b = GameEngine.um_b_224(var0);
        AnimatedSprite sprite = u_aoi_c[0];
        String text = u_str_b;
        sprite.um_a_159(text, null);
    }

    private static void drawTitleBar() {
        if (u_str_c != u_str_b) {
            u_str_c = u_str_b;
        }

        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        int var0 = DeviceConfig.screenWidth >> 1;
        AnimatedSprite sprite = menuSprites[7];
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_164(graphics, 0, var0, 0, 0, 0, 0);
        u_aoi_c[0].um_a_71(0);
        sprite = u_aoi_c[0];
        String text = u_str_c;
        sprite.um_a_159(text, null);
        sprite = u_aoi_c[0];
        int var4 = var0 + -4;
        String text2 = u_str_c;
        Graphics graphics2 = GameEngine.graphics;
        sprite.um_a_167(graphics2, text2, var4, 8, 17, true);
    }

    private static void um_a_199(int[] ints) {
        u_ai_D = ints;
        u_ai_E = new int[ints.length];

        for (int var1 = 0; var1 < u_ai_D.length; var1++) {
            AnimatedSprite sprite = u_aoi_c[2];
            String text = GameEngine.um_b_224(u_ai_D[var1]);
            sprite.um_a_159(text, null);
            u_ai_E[var1] = AnimatedSprite.textWidth;
        }

        u_i_by = DeviceConfig.screenWidth;
    }

    private static void um_w_384() {
        if (u_i_bm < u_ai_D.length && u_i_bm >= 0) {
            u_aoi_c[2].um_a_71(1);
            AnimatedSprite sprite = u_aoi_c[2];
            String text = GameEngine.um_b_224(u_ai_D[u_i_bm]);
            sprite.um_a_159(text, null);
            sprite = u_aoi_c[2];
            Graphics graphics = GameEngine.graphics;
            String text2 = GameEngine.um_b_224(u_ai_D[u_i_bm]);
            int var4 = u_i_bz;
            int var5 = u_i_by;
            String text3 = text2;
            Graphics g = graphics;
            sprite.um_a_167(g, text3, var5, var4, 0, true);
        }
    }

    private static void um_x_387() {
        if (u_i_bm < u_ai_D.length && u_i_bm >= 0) {
            if (-(u_i_by -= 4) > u_ai_E[u_i_bm]) {
                u_i_by = DeviceConfig.screenWidth;
            }
        }
    }

    private static void setItemDescriptionTable(int[][] ints) {
        u_aai_c = ints;
        u_aai_d = new int[ints.length][];

        for (int var1 = 0; var1 < ints.length; var1++) {
            u_aai_d[var1] = new int[ints[var1].length];

            for (int var2 = 0; var2 < ints[var1].length; var2++) {
                AnimatedSprite sprite = u_aoi_c[2];
                String text = GameEngine.um_b_224(ints[var1][var2]);
                sprite.um_a_159(text, null);
                u_aai_d[var1][var2] = AnimatedSprite.textWidth;
            }
        }

        u_i_by = DeviceConfig.screenWidth;
    }

    private static void drawTableItemDescription(int var0, int var1) {
        GameEngine.graphics.setColor(0);
        GameEngine.graphics.fillRect(0, u_i_bz - 3, screenWidth, 3);
        u_aoi_c[2].um_a_71(1);
        AnimatedSprite sprite = u_aoi_c[2];
        String text = GameEngine.um_b_224(u_aai_c[0][var1]);
        sprite.um_a_159(text, null);
        sprite = u_aoi_c[2];
        Graphics graphics = GameEngine.graphics;
        String text2 = GameEngine.um_b_224(u_aai_c[0][var1]);
        int var6 = u_i_bz;
        int var7 = u_i_by;
        text = text2;
        Graphics g = graphics;
        sprite.um_a_167(g, text, var7, var6, 0, true);
    }

    private static void um_d_284(int var0, int var1) {
        if (-(u_i_by -= 4) > u_aai_d[0][var1]) {
            u_i_by = DeviceConfig.screenWidth;
        }
    }

    private static void um_y_390() {
        if ((u_i_bh & 8) != 0) {
            GameEngine.um_j_334();
            GameEngine.um_a_148(u_str_k, 2);
            GameEngine.closePackStream();
            if (u_z_B) {
                um_b_242(u_aai_g[u_as_a[16]][u_i_bH], true);
            } else if (u_i_bS > 0) {
                um_b_242(u_i_bS, false);
            }
        }

        GameEngine.um_a_145("/9");
        if (menuSprites[23] == null) {
            um_a_119(23, true);
        }

        if (menuSprites[7] == null) {
            um_a_119(7, true);
        }

        if (menuSprites[4] == null) {
            um_a_119(4, true);
        }

        if ((u_i_bh & 2) != 0 || (u_i_bh & 8) != 0) {
            unloadMenuSprite(9);
            um_a_119(9, false);
            int[] ints = AnimatedSprite.um_a_126(4, (int[])menuSprites[9].um_a_67(0));
            menuSprites[9].um_a_125(1, ints);
            menuSprites[9].paletteCount++;
        }

        GameEngine.closePackStream();
        u_ai_w = AnimatedSprite.u_ai_a;
        if (u_aoi_c[0] == null) {
            GameEngine.um_a_145("/4");
            u_aoi_c[0] = loadSpriteImpl(0, 15, 255, true, true);
            short[] shorts = (short[])GameEngine.um_a_67(3);
            u_aoi_c[0].um_a_209(shorts);
            GameEngine.closePackStream();
        }

        GameEngine.um_j_334();
        GameEngine.um_a_148(u_str_k, 1);
        u_str_d = GameEngine.um_b_224(0);
        u_str_e = GameEngine.um_b_224(1);
        GameEngine.closePackStream();
    }

    private static void drawMenuList(int var0, int[] ints) {
        int var2 = ((u_z_Y | GameEngine.hasJustResumed) ? 1 : 0);
        um_g_314(milliToFixed(GameEngine.frameDeltaMs));
        if (((var2) != 0)) {
            if (menuSprites[1] != null) {
                menuSprites[1].um_c_256();
                unloadMenuSprite(1);
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var5 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 0, screenCenterX2, var5, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            var5 = u_i_cr;
            screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 6, screenCenterX2, var5, 0, 0, 0);
            var2 = DeviceConfig.screenWidth - 176 >> 1;
            if (areCheatsEnabled) {
                sprite = u_aoi_c[2];
                String text = "CHEAT ENABLED";
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_167(graphics2, text, 0, 0, 20, true);
            }

            int var9 = var0;
            boolean var10;
            if (!(var10 = InGamePromotion.um_a_64()) && gameState == 6) {
                var9--;
            }

            int var11 = 15 + (230 - var9 * 28) / 2;

            for (int i = 0; i < var0 - (u_z_z ? 0 : u_i_bC - 1); i++) {
                int var13 = 1 << i;
                if (false) {
                    u_aoi_c[1].um_a_71(3);
                } else {
                    u_aoi_c[1].um_a_71(1);
                }

                if (i == 1 && gameState == 6) {
                    if (!var10) {
                        if (i == var0 - u_i_bC) {
                            u_i_bC--;
                        }
                        continue;
                    }

                    u_aoi_c[1].um_a_71(3);
                }

                byte var14 = -5;
                int var15 = 0;
                if (i == u_i_bm) {
                    u_aoi_c[1].um_a_71(2 - (u_i_bD & 1));
                    var14 = 5;
                    var15 = 1;
                }

                int var16 = u_z_z ? u_i_bB + var2 + -15 : u_i_bA;
                int var17 = u_z_z ? -240 : var2 + -15;
                String text2;
                int var19;
                String text3;
                int var21;
                if ((var19 = (text2 = GameEngine.um_b_224(ints[i])).length()) > 16) {
                    text3 = text2.substring(0, 14) + "...";
                    var21 = u_i_bE -= 4;
                    if ((var15 != 0) && var21 <= -var19 * 10) {
                        u_i_bE = 176 - var14 * 3;
                    }
                } else {
                    text3 = text2;
                    var21 = 0;
                }

                if (!u_z_z) {
                    sprite = menuSprites[8];
                    int var22 = 35 + (i == var0 - u_i_bC ? Math.max(var16, var17) : var17) + (i == u_i_bm ? 9 : 0);
                    int var23 = var11 + 12;
                    int var24 = var22;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_164(graphics3, 0, var24, var23, 0, 0, 0);
                    if (((var15) != 0)) {
                        if (var19 > 16) {
                            GameEngine.graphics.setClip(12, var11, 176, u_aoi_c[0].um_d_276() + 12);
                        }

                        sprite = u_aoi_c[1];
                        int var26 = (i == var0 - u_i_bC ? Math.max(var16, var17) : var17) + var14 + var21;
                        int var27 = var11 + 7;
                        int var28 = var26;
                        String text4 = text2;
                        Graphics graphics4 = GameEngine.graphics;
                        sprite.um_a_167(graphics4, text4, var28, var27, 20, true);
                        GameEngine.graphics.setClip(0, 0, screenWidth, screenHeight);
                        if (ints[i] == 197 && um_a_64() && hasAnyNewCup()) {
                            Image image = u_aimage_b[3];
                            int var32 = (i == var0 - u_i_bC ? Math.max(var16, var17) : var17) + var14 + var21 + 180;
                            int var33 = var11 + 7;
                            var15 = var32;
                            Image image2 = image;
                            GameEngine.um_a_169(GameEngine.graphics, image2, var15, var33, 20);
                        }
                    } else {
                        sprite = u_aoi_c[1];
                        int var35 = (i == var0 - u_i_bC ? Math.max(var16, var17) : var17) + var14;
                        int var36 = var11 + 7;
                        int var37 = var35;
                        String text5 = text3;
                        Graphics graphics5 = GameEngine.graphics;
                        sprite.um_a_167(graphics5, text5, var37, var36, 20, true);
                        if (ints[i] == 197 && um_a_64() && hasAnyNewCup()) {
                            Image image3 = u_aimage_b[3];
                            int var41 = (i == var0 - u_i_bC ? Math.max(var16, var17) : var17) + var14 + var21 + 180;
                            int var42 = var11 + 7;
                            var15 = var41;
                            Image image4 = image3;
                            GameEngine.um_a_169(GameEngine.graphics, image4, var15, var42, 20);
                        }
                    }

                    if (var16 <= var17 && u_i_bC > 1) {
                        u_i_bA = DeviceConfig.screenWidth;
                        u_i_bC = Math.max(1, u_i_bC - 1);
                    }

                    if (var10 && i == 1 && gameState == 6 && u_i_bC == 1 && u_z_ae && um_a_64()) {
                        GameEngine.graphics.drawImage(u_aimage_b[3], 203, var11 + 12, 20);
                    }
                } else {
                    if (i == var0 - u_i_bC) {
                        var15 = Math.max(var16, var17);
                    } else if (i > var0 - u_i_bC) {
                        var15 = var2 + -15;
                    } else {
                        var15 = var17;
                    }

                    if (u_i_bD != 0) {
                        var15 = Math.max(var16, var17);
                    }

                    sprite = menuSprites[8];
                    int var44 = var15 + 35 + (i == u_i_bm ? 9 : 0);
                    var19 = var11 + 12;
                    int var45 = var44;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.um_a_164(graphics6, 0, var45, var19, 0, 0, 0);
                    sprite = u_aoi_c[1];
                    int var47 = var15 + var14;
                    int var48 = var11 + 7;
                    var17 = var47;
                    String text6 = text3;
                    Graphics graphics7 = GameEngine.graphics;
                    sprite.um_a_167(graphics7, text6, var17, var48, 20, true);
                    if (u_i_bB <= -240 && u_i_bC > 1) {
                        u_i_bB = 0;
                        u_i_bC = Math.max(1, u_i_bC - 1);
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
                formatTime(u_ai_z[u_as_c[0] * 3], true, true, false);
                u_astr_b[0] = GameEngine.um_b_224(174);
                u_astr_b[1] = numberBuffer.toString();
                return;
            case 2:
            case 3:
            default:
                byte var0 = 0;
                u_astr_b[0] = GameEngine.um_b_224(151 + raceEventType[var0]);
                u_astr_b[1] = "";
                return;
            case 4:
                formatTime(u_ai_A[u_as_c[0]], true, true, false);
                u_astr_b[0] = GameEngine.um_b_224(174);
                u_astr_b[1] = numberBuffer.toString();
                return;
            case 5:
                char var1 = GameEngine.um_b_224(176).toCharArray()[0];
                formatThousands(u_ai_B[u_as_c[0]], var1, false);
                u_astr_b[0] = GameEngine.um_b_224(175);
                u_astr_b[1] = numberBuffer.toString();
        }
    }

    private static void um_s_374(int var0) {
        if (var0 == 0) {
            u_i_bF = 0;
            u_i_bG = 0;
            if (selectedEventCategory == 0) {
                um_m_354(2);
                um_n_359(0);
                u_as_c[0] = u_as_a[12];
                u_as_c[1] = 2;
            } else {
                um_m_354(1);
                um_n_359(0);
                u_as_c[0] = u_as_a[12];
                u_as_a[18] = 1;
            }

            setScreenTitle(31);
            um_b_229(1, 2);
            u_z_Y = true;
            um_T_51();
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
            if (u_i_bF != 0) {
                return;
            }

            int var1 = 1;
            switch (u_i_bm) {
                case 0:
                    var1 = eventsByType[selectedEventCategory].length;
                    break;
                case 1:
                    var1 = 5;
            }

            boolean var2;
            if (!(var2 = um_j_337(u_as_c[0]))) {
                um_d_284(0, u_as_c[0]);
            }

            int var3 = var2 ? 7 : 5;
            int var4 = var2 ? 7 : 5;
            um_b_229(var2 ? 1 : -1, 2);
            if (handleMenuInputWithFlag(var1, var3, var4, false)) {
                byte var5 = 0;
                raceModeNames[0] = GameEngine.um_b_224(151 + raceEventType[var5]);
                var5 = 0;
                raceModeHints[0] = GameEngine.um_b_224(177 + raceEventType[var5]);
                isTutorialRace = true;
                if (selectedEventCategory == 0) {
                    um_a_77(2, 40);
                } else {
                    um_a_77(2, 41);
                }

                um_g_313(4);
            } else {
                if (raceTrackSlot[0] > eventsByType[selectedEventCategory][u_as_c[0]][0]) {
                    u_i_bG = -1;
                    if (raceTrackSlot[0] == eventsByType[selectedEventCategory].length - 1 && eventsByType[selectedEventCategory][u_as_c[0]][0] == 0) {
                        u_i_bG = 1;
                    }
                } else if (raceTrackSlot[0] < eventsByType[selectedEventCategory][u_as_c[0]][0]) {
                    u_i_bG = 1;
                    if (raceTrackSlot[0] == 0 && eventsByType[selectedEventCategory][u_as_c[0]][0] == eventsByType[selectedEventCategory].length - 1) {
                        u_i_bG = -1;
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
                raceTrackNames[0] = GameEngine.um_b_224(trackNameTextIds[raceTrackIndex[var6]][var1]);
                updateTrackInfoLines();
            }
        }

        if (var0 == 2) {
            if (u_i_bG != 0) {
                if (u_i_bG == -1) {
                    if ((u_i_bF += 16) >= screenCenterX) {
                        u_i_bF = 0;
                        u_i_bG = 0;
                    }
                } else if (u_i_bG == 1 && (u_i_bF -= 16) <= -screenCenterX) {
                    u_i_bF = 0;
                    u_i_bG = 0;
                }
            }

            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var10 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 0, screenCenterX2, var10, 0, 0, 0);
            byte var12 = 0;
            um_g_317(raceTrackIndex[var12], 121, 128, 10054707);
            var12 = 0;
            um_g_317(raceTrackIndex[var12], 120, 122, 0);
            var12 = 0;
            um_g_317(raceTrackIndex[var12], 120, 120, um_j_337(u_as_c[0]) ? 16711680 : 9803157);
            screenCenterX2 = menuSprites[6].um_a_66(1);
            var10 = u_i_F / 2 % screenCenterX2;
            int var13 = 0;
            short var14 = 0;
            int var15 = 0;
            switch (u_i_bm) {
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
            sprite.um_a_165(graphics2, 1, var10, var17, var16, 0, 0, 0);
            sprite = menuSprites[6];
            int var20 = var15;
            int var21 = var13;
            graphics = GameEngine.graphics;
            sprite.um_a_165(graphics, 0, var18, var21, var20, 0, 0, 0);
            drawTableItemDescription(0, u_as_c[0]);
            var15 = eventsByType[selectedEventCategory].length;
            var12 = 0;
            byte var22;
            var21 = ((var22 = raceTrackIndex[var12]) - 1 + var15) % var15;
            var20 = (var22 + 1 + var15) % var15;
            var13 = (var21 - 1 + var15) % var15;
            var15 = (var20 + 1 + var15) % var15;
            var18 = u_aoi_c[0].um_d_276();
            GameEngine.um_d_281(-1157627904);
            u_aoi_c[1].um_a_71(3);
            u_aoi_c[2].um_a_71(1);
            if (selectedEventCategory != 0) {
                if (selectedEventCategory != 1 && selectedEventCategory != 4 && selectedEventCategory != 5) {
                    sprite = u_aoi_c[2];
                    String text = u_astr_b[0];
                    int var24 = screenCenterX + -4;
                    String text2 = text;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_167(graphics3, text2, var24, 175, 17, true);
                } else {
                    sprite = u_aoi_c[2];
                    Graphics graphics4 = GameEngine.graphics;
                    String text3 = u_astr_b[0];
                    int var29 = screenCenterX + -4;
                    int var30 = 175 - u_aoi_c[1].um_d_276();
                    int var31 = var29;
                    String text4 = text3;
                    Graphics g = graphics4;
                    sprite.um_a_167(g, text4, var31, var30, 17, true);
                    sprite = u_aoi_c[2];
                    text3 = u_astr_b[1];
                    int var34 = screenCenterX + -4;
                    String text5 = text3;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite.um_a_167(graphics5, text5, var34, 180, 17, true);
                }
            } else {
                u_aoi_c[1].um_a_71(3);
                sprite = u_aoi_c[1];
                Graphics graphics6 = GameEngine.graphics;
                String text6 = GameEngine.um_b_224(50) + (u_as_c[1] + 1);
                int var39 = screenCenterX + -4;
                int var40 = 272 - (var18 >> 1);
                int var41 = var39;
                String text7 = text6;
                Graphics g2 = graphics6;
                sprite.um_a_167(g2, text7, var41, var40, 17, true);
            }

            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 42, DeviceConfig.screenWidth, 30);
            sprite = u_aoi_c[1];
            var12 = 0;
            String text8 = raceTrackNames[var12];
            int var45 = screenCenterX + -4;
            String text9 = text8;
            Graphics graphics7 = GameEngine.graphics;
            sprite.um_a_167(graphics7, text9, var45, 49, 17, true);
            int var48 = ((um_j_337(var13)) ? 1 : 0);
            boolean var49 = um_j_337(var21);
            boolean var50 = um_j_337(var22);
            boolean var51 = um_j_337(var20);
            int var52 = ((um_j_337(var15)) ? 1 : 0);
            if (u_i_bF == 0) {
                if (!var49) {
                    sprite = menuSprites[9];
                    var52 = UIfc_k.u_i_d + 96;
                    var48 = var21;
                    Graphics graphics8 = GameEngine.graphics;
                    sprite.um_a_164(graphics8, var48, var52, 210, 0, 0, 0);
                }

                if (!var50) {
                    sprite = menuSprites[9];
                    var52 = UIfc_k.u_i_e + 96;
                    byte var54 = var22;
                    Graphics graphics9 = GameEngine.graphics;
                    sprite.um_a_164(graphics9, var54, var52, 210, 0, 0, 0);
                }

                if (!var51) {
                    sprite = menuSprites[9];
                    var52 = UIfc_k.u_i_f + 96;
                    var48 = var20;
                    Graphics graphics10 = GameEngine.graphics;
                    sprite.um_a_164(graphics10, var48, var52, 210, 0, 0, 0);
                }

                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 208, DeviceConfig.screenWidth, 52);
                if (var49) {
                    sprite = menuSprites[9];
                    var48 = UIfc_k.u_i_d + 96;
                    var13 = var21;
                    Graphics graphics11 = GameEngine.graphics;
                    sprite.um_a_164(graphics11, var13, var48, 210, 0, 0, 0);
                }

                if (var50) {
                    sprite = menuSprites[9];
                    var13 = UIfc_k.u_i_e + 96;
                    byte var58 = var22;
                    graphics = GameEngine.graphics;
                    sprite.um_a_164(graphics, var58, var13, 210, 0, 0, 0);
                }

                if (var51) {
                    sprite = menuSprites[9];
                    int var59 = UIfc_k.u_i_f + 96;
                    var21 = var20;
                    graphics = GameEngine.graphics;
                    sprite.um_a_164(graphics, var21, var59, 210, 0, 0, 0);
                    return;
                }
            } else {
                if (u_i_bG == -1) {
                    if (!var49) {
                        sprite = menuSprites[9];
                        int var60 = -168 + u_i_bF;
                        int var61 = var21;
                        Graphics graphics12 = GameEngine.graphics;
                        sprite.um_a_164(graphics12, var61, var60, 210, 0, 0, 0);
                    }

                    if (!var50) {
                        sprite = menuSprites[9];
                        int var63 = UIfc_k.u_i_d + 96 + u_i_bF;
                        byte var64 = var22;
                        Graphics graphics13 = GameEngine.graphics;
                        sprite.um_a_164(graphics13, var64, var63, 210, 0, 0, 0);
                    }

                    if (!var51) {
                        sprite = menuSprites[9];
                        int var66 = UIfc_k.u_i_e + 96 + u_i_bF;
                        int var67 = var20;
                        Graphics graphics14 = GameEngine.graphics;
                        sprite.um_a_164(graphics14, var67, var66, 210, 0, 0, 0);
                    }

                    if ((var52 == 0)) {
                        sprite = menuSprites[9];
                        int var69 = UIfc_k.u_i_f + 96 + u_i_bF;
                        int var70 = var15;
                        Graphics graphics15 = GameEngine.graphics;
                        sprite.um_a_164(graphics15, var70, var69, 210, 0, 0, 0);
                    }
                } else if (u_i_bG == 1) {
                    if ((var48 == 0)) {
                        sprite = menuSprites[9];
                        int var72 = UIfc_k.u_i_d + 96 + u_i_bF;
                        int var73 = var13;
                        Graphics graphics16 = GameEngine.graphics;
                        sprite.um_a_164(graphics16, var73, var72, 210, 0, 0, 0);
                    }

                    if (!var49) {
                        sprite = menuSprites[9];
                        int var75 = UIfc_k.u_i_e + 96 + u_i_bF;
                        int var76 = var21;
                        Graphics graphics17 = GameEngine.graphics;
                        sprite.um_a_164(graphics17, var76, var75, 210, 0, 0, 0);
                    }

                    if (!var50) {
                        sprite = menuSprites[9];
                        int var78 = UIfc_k.u_i_f + 96 + u_i_bF;
                        byte var79 = var22;
                        Graphics graphics18 = GameEngine.graphics;
                        sprite.um_a_164(graphics18, var79, var78, 210, 0, 0, 0);
                    }

                    if (!var51) {
                        sprite = menuSprites[9];
                        int var81 = UIfc_k.u_i_g + 96 + u_i_bF;
                        int var82 = var20;
                        Graphics graphics19 = GameEngine.graphics;
                        sprite.um_a_164(graphics19, var82, var81, 210, 0, 0, 0);
                    }
                }

                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 208, DeviceConfig.screenWidth, 52);
                if (u_i_bG == -1) {
                    if (var49) {
                        sprite = menuSprites[9];
                        int var84 = -168 + u_i_bF;
                        int var85 = var21;
                        Graphics graphics20 = GameEngine.graphics;
                        sprite.um_a_164(graphics20, var85, var84, 210, 0, 0, 0);
                    }

                    if (var50) {
                        sprite = menuSprites[9];
                        int var87 = UIfc_k.u_i_d + 96 + u_i_bF;
                        byte var88 = var22;
                        Graphics graphics21 = GameEngine.graphics;
                        sprite.um_a_164(graphics21, var88, var87, 210, 0, 0, 0);
                    }

                    if (var51) {
                        sprite = menuSprites[9];
                        int var90 = UIfc_k.u_i_e + 96 + u_i_bF;
                        int var91 = var20;
                        Graphics graphics22 = GameEngine.graphics;
                        sprite.um_a_164(graphics22, var91, var90, 210, 0, 0, 0);
                    }

                    if (((var52) != 0)) {
                        sprite = menuSprites[9];
                        int var93 = UIfc_k.u_i_f + 96 + u_i_bF;
                        int var94 = var15;
                        Graphics graphics23 = GameEngine.graphics;
                        sprite.um_a_164(graphics23, var94, var93, 210, 0, 0, 0);
                        return;
                    }
                } else if (u_i_bG == 1) {
                    if (((var48) != 0)) {
                        sprite = menuSprites[9];
                        int var96 = UIfc_k.u_i_d + 96 + u_i_bF;
                        int var97 = var13;
                        Graphics graphics24 = GameEngine.graphics;
                        sprite.um_a_164(graphics24, var97, var96, 210, 0, 0, 0);
                    }

                    if (var49) {
                        sprite = menuSprites[9];
                        int var99 = UIfc_k.u_i_e + 96 + u_i_bF;
                        int var100 = var21;
                        Graphics graphics25 = GameEngine.graphics;
                        sprite.um_a_164(graphics25, var100, var99, 210, 0, 0, 0);
                    }

                    if (var50) {
                        sprite = menuSprites[9];
                        int var102 = UIfc_k.u_i_f + 96 + u_i_bF;
                        byte var103 = var22;
                        Graphics graphics26 = GameEngine.graphics;
                        sprite.um_a_164(graphics26, var103, var102, 210, 0, 0, 0);
                    }

                    if (var51) {
                        sprite = menuSprites[9];
                        int var105 = UIfc_k.u_i_g + 96 + u_i_bF;
                        int var106 = var20;
                        Graphics graphics27 = GameEngine.graphics;
                        sprite.um_a_164(graphics27, var106, var105, 210, 0, 0, 0);
                    }
                }
            }
        }
    }

    private static void um_A_1() {
        int[] ints = new int[4];
        int var1 = um_h_318();
        GameEngine.um_d_281(-872415232);
        int var2 = ((um_i_330(u_i_bm)) ? 1 : 0);
        int var3 = var1 >> 1;

        for (int var4 = 0; var4 < var1; var4++) {
            int var5 = 62 + var4 % var3 * 40;
            int var6 = 55 + var4 / var3 * 40;
            if (var4 == u_i_bm) {
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(var5 - 2, var6 - 2, 32, 32);
                GameEngine.graphics.setColor(16711680);
                GameEngine.graphics.fillRect(var5 + 7, var6 + 7, 32, 32);
            }

            if (var4 != u_i_bM || (var2 == 0)) {
                AnimatedSprite sprite = menuSprites[60];
                int var8 = var6;
                int var9 = var5;
                int var10 = var4;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_164(graphics, var10, var9, var8, 0, 0, 0);
            }

            if (!um_i_330(var4)) {
                GameEngine.um_d_281(-1879048192);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var5 + 2, var6 + 2, 32, 32);
            }
        }

        int var12 = 62 + u_i_bM % var3 * 40;
        int var13 = 55 + u_i_bM / var3 * 40;
        if (((var2) != 0)) {
            switch (u_b_b) {
                case 1:
                case 2:
                    AnimatedSprite sprite2 = menuSprites[60];
                    int var15 = var13;
                    var13 = var12;
                    var12 = u_i_bM;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_164(graphics2, var12, var13, var15, 0, 0, 0);
                    break;
                case 3:
                case 4:
                    AnimatedSprite sprite3 = menuSprites[60];
                    int var18 = u_i_bM + var1;
                    int var19 = var12 - 10;
                    int var20 = var13 - 8;
                    var13 = var19;
                    var12 = var18;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite3.um_a_164(graphics3, var12, var13, var20, 0, 0, 0);
                    break;
                case 5:
                case 6:
                    AnimatedSprite sprite4 = menuSprites[60];
                    int var23 = u_i_bM + var1;
                    int var24 = var12 - 6;
                    int var25 = var13 - 8;
                    var13 = var24;
                    var12 = var23;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite4.um_a_164(graphics4, var12, var13, var25, 0, 0, 0);
                    break;
                default:
                    AnimatedSprite sprite5 = menuSprites[60];
                    int var28 = u_i_bM + var1;
                    int var29 = var12 - 8;
                    int var30 = var13 - 8;
                    var13 = var29;
                    var12 = var28;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite5.um_a_164(graphics5, var12, var13, var30, 0, 0, 0);
            }
        }

        String text = GameEngine.um_b_224(getDriverNameTextId(u_i_bL));
        u_str_f = GameEngine.um_b_224(getDriverNameTextId(u_i_bM));
        AnimatedSprite sprite6 = u_aoi_c[0];
        String text2 = text;
        sprite6.um_a_159(text2, null);
        menuSprites[7].um_g_312(1);
        menuSprites[7].um_f_304(1);
        sprite6 = menuSprites[7];
        Graphics graphics6 = GameEngine.graphics;
        sprite6.um_a_164(graphics6, 1, 0, 150, 0, 0, 0);
        u_aoi_c[1].um_a_71(1);
        menuSprites[7].um_a_111(1, 0, ints, 0);
        sprite6 = u_aoi_c[1];
        var12 = ints[2] - ints[0] >> 1;
        String text3 = text;
        Graphics graphics7 = GameEngine.graphics;
        sprite6.um_a_167(graphics7, text3, var12, 152, 17, true);
        if (u_i_bF == 0) {
            u_b_b = 0;
            int driverPortraitSpriteId = getDriverPortraitSpriteId(u_i_bM);
            menuSprites[driverPortraitSpriteId].um_a_71(((var2) != 0) ? 0 : 1);
            sprite6 = menuSprites[driverPortraitSpriteId];
            Graphics graphics8 = GameEngine.graphics;
            sprite6.um_a_164(graphics8, 0, 15, 270, 0, 0, 0);
        } else {
            u_b_b++;
            int var40 = u_i_bG * DeviceConfig.screenWidth * (300 - u_i_bF) / 300;
            int var41 = u_i_bG * DeviceConfig.screenWidth * u_i_bF / 300;
            menuSprites[getDriverPortraitSpriteId(u_i_bL)].um_a_71(um_i_330(u_i_bL) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(u_i_bL)];
            var12 = 15 - var40;
            Graphics graphics9 = GameEngine.graphics;
            sprite6.um_a_164(graphics9, 0, var12, 270, 0, 0, 0);
            menuSprites[getDriverPortraitSpriteId(u_i_bM)].um_a_71(((var2) != 0) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(u_i_bM)];
            var2 = var41 + 15;
            Graphics graphics10 = GameEngine.graphics;
            sprite6.um_a_164(graphics10, 0, var2, 270, 0, 0, 0);
        }

        GameEngine.fillGradientRectAlpha(152, 176, 88, 112, 0, -16777216, 8);
        short var44 = 215;
        short var45 = 185;
        u_aoi_c[2].um_a_71(1);
        sprite6 = u_aoi_c[2];
        Graphics graphics11 = GameEngine.graphics;
        String text4 = GameEngine.um_b_224(189);
        Graphics g = graphics11;
        sprite6.um_a_167(g, text4, 185, 215, 40, true);
        sprite6 = u_aoi_c[2];
        graphics11 = GameEngine.graphics;
        String text5 = GameEngine.um_b_224(187);
        Graphics g2 = graphics11;
        sprite6.um_a_167(g2, text5, 185, 235, 40, true);
        sprite6 = u_aoi_c[2];
        graphics11 = GameEngine.graphics;
        String text6 = GameEngine.um_b_224(188);
        Graphics g3 = graphics11;
        sprite6.um_a_167(g3, text6, 185, 255, 40, true);
        int var53 = u_i_bM * 3;
        var1 = u_ai_aB[var53] * 46 / 9 * (300 - u_i_bF) / 300;
        var2 = u_ai_aB[var53 + 1] * 46 / 9 * (300 - u_i_bF) / 300;
        var3 = u_ai_aB[var53 + 2] * 46 / 9 * (300 - u_i_bF) / 300;
        sprite6 = menuSprites[7];
        Graphics graphics12 = GameEngine.graphics;
        sprite6.um_a_164(graphics12, 2, 190, 203, 0, 0, 0);
        sprite6 = menuSprites[7];
        Graphics graphics13 = GameEngine.graphics;
        sprite6.um_a_164(graphics13, 2, 190, 223, 0, 0, 0);
        sprite6 = menuSprites[7];
        Graphics graphics14 = GameEngine.graphics;
        sprite6.um_a_164(graphics14, 2, 190, 243, 0, 0, 0);
        GameEngine.graphics.setClip(190, 203, var1, 12);
        sprite6 = menuSprites[7];
        int var57 = 3 + (u_ai_aB[var53] >= 5 ? 1 : 0);
        Graphics graphics15 = GameEngine.graphics;
        sprite6.um_a_164(graphics15, var57, 190, 203, 0, 0, 0);
        GameEngine.graphics.setClip(190, 223, var2, 12);
        sprite6 = menuSprites[7];
        int var59 = 3 + (u_ai_aB[var53 + 1] >= 5 ? 1 : 0);
        Graphics graphics16 = GameEngine.graphics;
        sprite6.um_a_164(graphics16, var59, 190, 223, 0, 0, 0);
        GameEngine.graphics.setClip(190, 243, var3, 12);
        sprite6 = menuSprites[7];
        int var61 = 3 + (u_ai_aB[var53 + 2] >= 5 ? 1 : 0);
        Graphics graphics17 = GameEngine.graphics;
        sprite6.um_a_164(graphics17, var61, 190, 243, 0, 0, 0);
        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        sprite6 = menuSprites[7];
        int var63 = var1 + 190;
        Graphics graphics18 = GameEngine.graphics;
        sprite6.um_a_164(graphics18, 5, var63, 203, 0, 0, 0);
        sprite6 = menuSprites[7];
        int var65 = var2 + 190;
        Graphics graphics19 = GameEngine.graphics;
        sprite6.um_a_164(graphics19, 5, var65, 223, 0, 0, 0);
        sprite6 = menuSprites[7];
        int var67 = var3 + 190;
        Graphics graphics20 = GameEngine.graphics;
        sprite6.um_a_164(graphics20, 5, var67, 243, 0, 0, 0);
    }

    private static void stateClassSelect(int var0) {
        if (var0 == 0) {
            um_m_354(3);
            um_n_359(u_as_a[18]);
            setScreenTitle(46);
            um_b_229(1, 2);
            um_a_199(u_ai_S);
            u_z_Y = true;
        }

        if (var0 == 3) {
            u_as_a[18] = (short)u_i_bm;
        }

        if (var0 == 1) {
            boolean var1;
            int var2 = (var1 = um_k_344(u_i_bm)) ? 7 : 5;
            int var3 = var1 ? 7 : 5;
            um_b_229(var1 ? 1 : -1, 2);
            if (handleMenuInputWithFlag(1, var2, var3, true) && u_ai_R[u_i_bm] != -1) {
                um_g_313(u_ai_R[u_i_bm]);
            }

            if (GameEngine.isKeyJustPressed(19)) {
                um_l_347();
                um_l_347();
                um_g_313(17);
            }

            um_x_387();
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var6 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 0, screenCenterX2, var6, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            var6 = u_i_cr;
            screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 6, screenCenterX2, var6, 0, 0, 0);

            for (int var8 = 2; var8 >= 0; var8--) {
                if (um_k_344(var8)) {
                    menuSprites[10].um_a_71(0);
                } else {
                    menuSprites[10].um_a_71(1);
                }

                int var9 = 7 + var8 * 4 + var8 * 74;
                screenCenterX2 = 70 + var8 * 20;
                sprite = menuSprites[10];
                int var10 = screenCenterX2;
                int var11 = var9;
                int var12 = var8;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_164(graphics2, var12, var11, var10, 0, 0, 0);
                if (var8 == u_i_bm) {
                    sprite = menuSprites[10];
                    int var14 = 3 + u_i_F % 6;
                    var12 = screenCenterX2;
                    int var15 = var9;
                    var6 = var14;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_164(graphics3, var6, var15, var12, 0, 0, 0);
                }
            }

            if (!um_k_344(u_i_bm)) {
                um_w_384();
            }
        }
    }

    private static void um_b_242(int var0, boolean param1) { int var1 = param1 ? 1 : 0;
        selectedEventCategory = 0;
        um_T_51();
        RaceEffects.releaseEffects();
        raceTrackSlot[0] = (byte)var0;
        raceTrackIndex[0] = (byte)var0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        if (((var1) != 0)) {
            raceModeNames[0] = GameEngine.um_b_224(199);
        } else {
            var1 = 0;
            raceModeNames[0] = GameEngine.um_b_224(151 + raceEventType[var1]);
        }

        var1 = 0;
        raceModeHints[0] = GameEngine.um_b_224(177 + raceEventType[var1]);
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
        raceTrackNames[0] = GameEngine.um_b_224(trackNameTextIds[raceTrackIndex[var1]][var0]);
        GameEngine.um_b_224(174);
        u_str_g = GameEngine.um_b_224(263 + GameEngine.randomRange(0, 7));
    }

    private static void stateCupSelect(int var0) {
        if (var0 == 0) {
            um_m_354(1);

            for (int var1 = 0; var1 < u_ai_V.length; var1++) {
                u_ai_V[var1] = 0;
                u_ai_U[var1] = 0;
            }

            u_z_C = false;
            um_n_359(0);
            u_as_c[0] = u_as_a[16];
            setScreenTitle(199);
            um_b_229(1, 2);
            setItemDescriptionTable(u_aai_f);
            um_u_378();
            u_z_Y = true;
            u_i_bK = u_as_a[16];
            u_z_D = true;
            u_i_bJ = 100;
        }

        if (var0 == 3) {
            u_as_a[16] = u_as_c[0];
        }

        if (var0 == 1) {
            int var2 = 1;
            switch (u_i_bm) {
                case 0:
                    var2 = u_ai_T.length;
                default:
                    boolean var3 = um_d_285(u_as_c[0], u_as_a[18]);
                    um_d_284(0, u_as_c[0]);
                    um_g_314(milliToFixed(GameEngine.frameDeltaMs));
                    um_b_229(var3 ? 1 : -1, 2);
                    int var4 = var3 ? 7 : 5;
                    int var5 = var3 ? 7 : 5;
                    if (u_z_D) {
                        if ((u_i_bJ -= 30) <= 0) {
                            u_i_bJ = 0;
                            u_z_D = false;
                        }
                    } else if (u_z_E) {
                        if ((u_i_bJ += 30) >= 100) {
                            if (u_z_z) {
                                u_z_B = true;
                                u_z_E = false;
                                u_i_bH = 0;
                                um_b_242(u_aai_g[u_as_c[0]][u_i_bH], u_z_B);
                                if (selectedEventCategory == 0) {
                                    um_a_77(2, 40);
                                } else {
                                    um_a_77(2, 41);
                                }

                                um_g_313(4);
                            } else {
                                u_z_E = false;
                                u_z_D = true;
                                u_i_bK = u_as_c[0];
                            }
                        }
                    } else if (handleMenuInputWithFlag(var2, var4, var5, false)) {
                        u_z_z = true;
                        u_z_E = true;
                    } else if (u_i_bK != u_as_c[0]) {
                        u_z_E = true;
                    }
            }
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var8 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 0, screenCenterX2, var8, 0, 0, 0);
            screenCenterX2 = u_i_bK;
            int var10 = ((var8 = cupMedalFlags[screenCenterX2] >> u_as_a[18] * 3) & 1) + ((var8 & 2) >> 1) + ((var8 & 4) >> 2);
            var0 = (DeviceConfig.screenWidth >> 1) - (var10 * 14 + (var10 - 1) * 5 >> 1);

            for (int var11 = 0; var11 < var10; var11++) {
                if ((var8 & 4) != 0) {
                    sprite = menuSprites[13];
                    int var12 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite.um_a_164(graphics2, 2, var12, 160, 0, 0, 0);
                    var8 &= -5;
                } else if ((var8 & 2) != 0) {
                    sprite = menuSprites[13];
                    int var14 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_164(graphics3, 1, var14, 160, 0, 0, 0);
                    var8 &= -3;
                } else if ((var8 & 1) != 0) {
                    sprite = menuSprites[13];
                    int var16 = var0 + var11 * 14 + var11 * 5;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite.um_a_164(graphics4, 0, var16, 160, 0, 0, 0);
                    var8 &= -2;
                }
            }

            if (var10 == 0) {
                menuSprites[9].um_a_71(1);
            }

            sprite = menuSprites[9];
            int var18 = screenCenterX2 + 6;
            int var19 = DeviceConfig.screenWidth >> 1;
            var8 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, var8, var19, 150, 0, 0, 0);
            if (var10 == 0) {
                menuSprites[9].um_a_71(0);
            }

            int var20 = menuSprites[6].um_a_66(1);
            var0 = u_i_F / 2 % var20;
            sprite = menuSprites[6];
            var10 = var0;
            Graphics graphics5 = GameEngine.graphics;
            sprite.um_a_165(graphics5, 1, var10, 225, 120, 0, 0, 0);
            sprite = menuSprites[6];
            var8 = var0;
            graphics = GameEngine.graphics;
            sprite.um_a_165(graphics, 0, var8, 15, 120, 0, 0, 0);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 47, DeviceConfig.screenWidth, 30);
            sprite = u_aoi_c[1];
            Graphics graphics6 = GameEngine.graphics;
            String text = GameEngine.um_b_224(u_ai_T[u_i_bK]);
            var10 = screenCenterX + -4;
            String text2 = text;
            graphics = graphics6;
            sprite.um_a_167(graphics, text2, var10, 54, 17, true);
            var0 = DeviceConfig.screenWidth;
            GameEngine.um_b_251(GameEngine.graphics, 0, 190, var0, 95);
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][0];
            var10 = UIfc_k.CUP_TRACK1_X - u_i_bJ;
            var8 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, var8, var10, 190, 0, 0, 0);
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][1];
            var10 = UIfc_k.CUP_TRACK2_X + u_i_bJ;
            var8 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, var8, var10, 190, 0, 0, 0);
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][2];
            var10 = 226 + u_i_bJ;
            var8 = UIfc_k.CUP_TRACK3_X;
            screenCenterX2 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, screenCenterX2, var8, var10, 0, 0, 0);
            int screenHeight2 = DeviceConfig.screenHeight;
            var0 = DeviceConfig.screenWidth;
            GameEngine.um_b_251(GameEngine.graphics, 0, 0, var0, screenHeight2);
            if (!um_d_285(u_as_c[0], u_as_c[18])) {
                sprite = menuSprites[59];
                screenCenterX2 = screenCenterX;
                graphics = GameEngine.graphics;
                sprite.um_a_164(graphics, 0, screenCenterX2, 125, 0, 0, 0);
                drawTableItemDescription(0, u_as_c[0]);
            }

            short var26 = u_as_a[18];
            var0 = u_i_bK;
            if ((newCupFlags & 1 << var0 + var26 * u_ai_T.length) != 0 && um_a_64()) {
                Image image = u_aimage_b[3];
                GameEngine.um_a_169(GameEngine.graphics, image, 168, 93, 20);
            }
        }
    }

    private static void stateOptions(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 1;
            if (um_k_344(3)) {
                var1 = 2;
            }

            um_m_354(var1);
            um_n_359(u_as_a[30]);
            setScreenTitle(33);
            um_b_229(1, 2);
            u_z_Y = true;
        }

        if (var0 == 3) {
            saveGameData();
        }

        if (var0 == 1 && um_a_104(1, 7, 7, false, u_i_bm == 0, false)) {
            switch (u_i_bm) {
                case 0:
                    boolean var2;
                    if (!(u_z_r = var2 = !u_z_r)) {
                        showOnDisplay();
                    } else {
                        boolean var3 = false;
                        byte var4 = 5;
                        var2 = false;
                        km_a_148(0, var4, var3, 0);
                    }
                    break;
                case 1:
                    km_a_148(0, 20, false, 0);
                    um_g_313(10);
            }
        }

        if (var0 == 2 && u_z_Y) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var7 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 0, screenCenterX2, var7, 0, 0, 0);
            int[] ints = new int[4];
            menuSprites[2].um_a_111(0, 0, ints, 0);
            var0 = DeviceConfig.screenWidth >> 1;
            GameEngine.um_d_281(-1726934767);
            GameEngine.fillRectTranslucent(GameEngine.graphics, var0 + ints[0], 140 + ints[1], ints[2], ints[3]);
            sprite = menuSprites[2];
            Graphics graphics2 = GameEngine.graphics;
            sprite.um_a_164(graphics2, 0, var0, 140, 0, 0, 0);
            screenCenterX2 = u_ai_X.length;
            var7 = ints[3] / screenCenterX2;
            int var11 = ints[2];
            int var12 = var0;
            var0 += ints[0];
            int var13 = 140 + ints[1];
            int var14 = 0;

            while (var14 < screenCenterX2) {
                u_aoi_c[1].um_a_71(1);
                if (var14 == u_i_bm) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var13 + var14 * var7 + (var7 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var11 / 2, var13 + var14 * var7 + (var7 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 4);
                    u_aoi_c[1].um_a_71(2);
                }

                sprite = u_aoi_c[1];
                Graphics graphics3 = GameEngine.graphics;
                String text = GameEngine.um_b_224(u_ai_X[var14]);
                int var17 = var12 - 103;
                int var18 = var13 + var14 * var7 + (var7 >> 1);
                int var19 = var17;
                String text2 = text;
                Graphics g = graphics3;
                sprite.um_a_167(g, text2, var19, var18, 6, true);
                if (var14 == 1 && !um_k_344(3)) {
                    GameEngine.um_d_281(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var0, var13 + var14 * var7, var11, var7);
                }

                switch (var14) {
                    case 0:
                        sprite = u_aoi_c[1];
                        graphics3 = GameEngine.graphics;
                        text = GameEngine.um_b_224(u_z_r ? 19 : 20);
                        var17 = var12 + 95;
                        var18 = var13 + var14 * var7 + (var7 >> 1);
                        var19 = var17;
                        text2 = text;
                        g = graphics3;
                        sprite.um_a_167(g, text2, var19, var18, 10, true);
                    default:
                        var14++;
                }
            }
        }
    }

    private static void stateAbout(int var0) {
        if (var0 == 0) {
            um_m_354(1);
            um_n_359(0);
            setScreenTitle(82);
            um_b_229(-1, 2);
            u_z_Y = true;
            u_i_bO = 40 + AboutLayout.TEXT_AREA_HEIGHT;
            u_i_bP = 215;
            if ((u_str_h = GloftSORA.instance.getAppProperty("MIDlet-Version")) == null || u_str_h.length() == 0) {
                u_str_h = "0.0.0";
            }
        }

        if (var0 == 1 && !handleMenuInput(1, 5, 5)) {
            u_i_bO -= 2;
            if (GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14)) {
                u_i_bO -= 2;
            }
        }

        int var1;
        if (var0 == 2 && ((var1 = ((u_z_Y | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 0, 0, 0, 0, 0, 0);
            drawTitleBar();
            GameEngine.um_d_281(-1442840576);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, screenWidth, 0 + screenBottom - 64);
            sprite = menuSprites[7];
            int var4 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 0, screenCenterX2, var4, 0, 0, 0);
            var1 = u_i_bO;
            int var6 = u_i_bP;
            screenCenterX2 = 0;
            um_e_301(0, 40, DeviceConfig.screenWidth, AboutLayout.TEXT_AREA_HEIGHT);

            while (var1 <= 40 + AboutLayout.TEXT_AREA_HEIGHT && var6 <= 261) {
                String text;
                int var8;
                if (var6 == 216) {
                    var8 = 0;
                    numberBuffer.delete(0, numberBuffer.length());
                    numberBuffer.append(GameEngine.um_b_224(var6));
                    numberBuffer.append(' ');
                    numberBuffer.append(u_str_h);
                    text = numberBuffer.toString();
                    sprite = u_aoi_c[2];
                    String text2 = text;
                    sprite.um_a_159(text2, null);
                } else {
                    var8 = 3;
                    String text3;
                    int var11;
                    if ((var11 = (text3 = GameEngine.um_b_224(var6)).indexOf(94)) != -1) {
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

                    sprite = u_aoi_c[2];
                    String text4 = text;
                    sprite.um_a_159(text4, null);
                }

                u_aoi_c[2].um_a_71(var8);
                short[] shorts = u_aoi_c[2].um_a_150(text, 218);
                sprite = u_aoi_c[2];
                int var16 = DeviceConfig.screenWidth >> 1;
                int var17 = var1;
                int var18 = var16;
                short[] shorts2 = shorts;
                String text5 = text;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_168(graphics2, text5, shorts2, var18, var17, 0, -1, 17, -1);
                sprite = u_aoi_c[2];
                String text6 = text;
                sprite.um_a_159(text6, null);
                if (AnimatedSprite.textWidth > 218) {
                    u_aoi_c[2].um_a_147(text, 218);
                }

                var8 = shorts[0];
                if (var6 == 216) {
                    var8 += 2;
                }

                var1 += var8 * (u_aoi_c[2].um_c_255() + u_aoi_c[2].um_b_220());
                if (var6 == u_i_bP) {
                    screenCenterX2 = var8 * (u_aoi_c[2].um_c_255() + u_aoi_c[2].um_b_220());
                }

                var6++;
            }

            um_e_301(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            if (u_i_bO + screenCenterX2 < 40) {
                u_i_bO += screenCenterX2;
                if (++u_i_bP > 261) {
                    u_i_bO = 40 + AboutLayout.TEXT_AREA_HEIGHT;
                    u_i_bP = 215;
                }
            }
        }
    }

    private static void um_x_389(int var0) {
        if (var0 == 0) {
            int var1 = 0;
            um_f_308(0, -1);
            if (!u_z_B && selectedEventCategory != 6) {
                um_a_125(1, u_ai_Y);
                um_m_354(6);
            } else {
                um_a_125(1, u_ai_aa);
                um_m_354(5);
            }

            um_n_359(u_i_bQ);
            u_i_bR = getStackedState(stateStackDepth - 1);
            um_b_229(1, 2);
            u_z_Y = true;
            if (DeviceConfig.stopSoundsOnPause || !GameEngine.hasJustResumed) {
                u_z_s = isSoundPlaying(0);
                var1 = um_a_62();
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

            u_z_Y = true;
            u_i_bQ = u_i_bm;
        }

        if (var0 == 1) {
            if (isSoundPlaying(0) && km_g_603(u_i_f)) {
                um_q_368(0);
            }

            if (um_c_257()) {
                u_z_Y = true;
                return;
            }

            um_W_57();
            if (handleMenuInput(1, 7, 7)) {
                if (u_i_bm == 0) {
                    um_l_347();
                } else if (u_ai_Z[u_i_bm] != -1) {
                    if (!u_z_B && selectedEventCategory != 6) {
                        um_g_313(u_ai_Z[u_i_bm]);
                    } else {
                        um_g_313(u_ai_ab[u_i_bm]);
                    }
                }

                u_i_bQ = u_i_bm;
            }
        }

        boolean var2;
        if (var0 == 2 && (var2 = u_z_Y | GameEngine.hasJustResumed)) {
            switch (u_i_bR) {
                case 41:
                    um_Y_60();
                    break;
                case 42:
                case 43:
                    um_q_366();
            }

            drawPopup(u_i_bm, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            u_z_Y = false;
        }
    }

    private static void stateInGameOptions(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 2;
            um_f_308(2, -1);
            um_a_125(2, u_ai_ac);
            um_m_354(2);
            um_n_359(0);
            um_b_229(1, 2);
            u_z_Y = true;
        }

        if (var0 == 1) {
            boolean var2;
            int var3 = (var2 = u_i_bm == 0) ? 2 : 0;
            if (um_a_104(1, 7, var3, false, var2, false)) {
                u_z_Y = true;
                switch (u_i_bm) {
                    case 0:
                        boolean var4;
                        if (!(u_z_r = var4 = !u_z_r)) {
                            showOnDisplay();
                        } else {
                            km_a_148(0, 20, false, 0);
                        }
                        break;
                    case 1:
                        km_a_148(0, 20, false, 0);
                        boolean var5;
                        isVibrationEnabled = var5 = !isVibrationEnabled;
                        saveGameData();
                        if (isVibrationEnabled) {
                            GameEngine.um_c_261(100);
                        }
                }
            }
        }

        int var6;
        if (var0 == 2 && ((var6 = ((u_z_Y | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            switch (u_i_bR) {
                case 41:
                    um_Y_60();
                    break;
                case 42:
                case 43:
                    um_q_366();
            }

            var6 = DeviceConfig.screenWidth >> 1;
            int var7 = DeviceConfig.screenHeight >> 1;
            drawPopupFrame(var6, var7);
            drawPopupHeadline(var6, var7);
            int[] ints = new int[4];
            menuSprites[3].um_a_111(u_i_cw, 0, ints, 0);
            int length = u_ai_ak.length;
            int var10 = ints[3] / length;
            int var11 = ints[2];
            var6 = var6;
            var7 += ints[1];
            menuSprites[3].um_a_111(u_i_cw, 1, ints, 0);

            for (int var12 = 0; var12 < length; var12++) {
                u_aoi_c[1].um_a_71(1);
                if (var12 == u_i_bm) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var7 + var12 * var10 + (var10 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var11 / 2, var7 + var12 * var10 + (var10 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 4);
                    u_aoi_c[1].um_a_71(2);
                }

                AnimatedSprite sprite = u_aoi_c[1];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_224(u_ai_ak[var12]);
                int var16 = var6 - 103;
                int var17 = var7 + var12 * var10 + (var10 >> 1);
                int var18 = var16;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_167(g, text2, var18, var17, 6, true);
                switch (var12) {
                    case 0:
                        sprite = u_aoi_c[1];
                        graphics = GameEngine.graphics;
                        text = GameEngine.um_b_224(u_z_r ? 57 : 58);
                        var16 = var6 + 95;
                        var17 = var7 + var12 * var10 + (var10 >> 1);
                        var18 = var16;
                        text2 = text;
                        g = graphics;
                        sprite.um_a_167(g, text2, var18, var17, 10, true);
                        break;
                    case 1:
                        sprite = u_aoi_c[1];
                        graphics = GameEngine.graphics;
                        text = GameEngine.um_b_224(isVibrationEnabled ? 57 : 58);
                        var16 = var6 + 95;
                        var17 = var7 + var12 * var10 + (var10 >> 1);
                        var18 = var16;
                        text2 = text;
                        g = graphics;
                        sprite.um_a_167(g, text2, var18, var17, 10, true);
                }
            }

            u_z_Y = false;
        }
    }

    private static void um_z_395(int var0) {
        int var1 = 0;
        int var2 = raceTrackIndex[var1] + 1;
        boolean var3 = selectedEventCategory != 0 || var2 >= eventsByType[selectedEventCategory].length || !um_j_337(var2);
        if (var0 == 0) {
            var1 = var3 ? 2 : 3;
            int[] ints = var3 ? u_ai_ae : u_ai_ad;
            um_o_362(var1);
            um_p_365(0);
            if (var3) {
                byte var5 = 15;
                um_f_308(15, -1);
            } else {
                byte var6 = 91;
                um_f_308(91, -1);
            }

            um_a_125(2, ints);
            u_z_Y = true;
            u_i_bS = -1;
            um_b_229(1, -1);
        }

        if (var0 == 4) {
            um_p_365(0);
        }

        if (var0 == 5) {
            um_p_365(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed) {
                um_p_365(0);
                k_z_d = false;
            }

            byte var7 = 3;
            byte var8 = 3;
            if (handlePopupInput(3, var7, false)) {
                if (u_i_bp == (var3 ? 1 : 2)) {
                    isRaceLoaded = false;
                    showOnDisplay();
                    um_a_77(4, u_i_bo);
                    pushOrRewindToState(4);
                } else if (u_i_bp == (var3 ? 0 : 1)) {
                    isRaceLoaded = false;
                    showOnDisplay();
                    pushOrRewindToState(40);
                } else if (u_i_bp == 0 && !var3) {
                    u_i_bS = var2;
                    if (selectedEventCategory == 0) {
                        um_a_77(8, 40);
                    } else {
                        um_a_77(8, 41);
                    }

                    um_g_313(4);
                    u_z_Y = false;
                    return;
                }
            }
        }

        boolean var9;
        if (var0 == 2 && (var9 = u_z_Y | GameEngine.hasJustResumed)) {
            um_a_185(false);
            drawPopup(u_i_bp, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
        }
    }

    private static void um_A_3(int var0) throws Exception {
        if (var0 == 0) {
            newlyUnlockedTracks = null;
            newlyUnlockedDrivers = null;
            short var1 = u_as_a[16];
            int var2 = u_as_a[18];
            short var3 = var1;
            newCupFlags = newCupFlags & ~(1 << var3 + var2 * u_ai_T.length);
            unlockedTrackMessageIndex = 0;
            unlockedDriverMessageIndex = 0;
            u_str_i = GameEngine.um_b_224(u_i_bI < 3 ? 76 : 75);
            if (u_i_bI < 3) {
                u_str_j = GameEngine.um_b_224(205 + u_i_bI);
                var1 = u_as_a[16];
                short var4 = u_as_a[18];
                int var5 = u_i_bI;
                var2 = var4;
                var3 = var1;
                cupMedalFlags[var3] = cupMedalFlags[var3] | 1 << var2 * 3 + var5;
                saveGameData();
                u_i_bT = menuSprites[29].um_a_66(4);
            } else {
                u_str_j = GameEngine.um_b_224(204);
            }

            if (u_z_C) {
                var1 = u_as_a[16];
                var2 = u_as_a[18];
                var3 = var1;
                if (!isCupCompleted(var1, var2)) {
                    if (var2 == 0) {
                        if (!isCupCompleted(var3, 1)) {
                            switch (var3) {
                                case 0:
                                    um_N_40(3);
                                    um_N_40(4);
                                    newlyUnlockedTracks = new int[]{3, 4};
                                    um_l_351(1, 0);
                                    um_k_345(1, 0);
                                    um_l_351(1, 1);
                                    um_k_345(1, 1);
                                    break;
                                case 1:
                                    um_N_40(5);
                                    newlyUnlockedTracks = new int[]{5};
                                    um_l_351(2, 0);
                                    um_k_345(2, 0);
                                    um_l_351(2, 1);
                                    um_k_345(2, 1);
                                    break;
                                case 2:
                                    um_l_351(3, 0);
                                    um_k_345(3, 0);
                                    um_l_351(3, 1);
                                    um_k_345(3, 1);
                                case 3:
                            }
                        }

                        if (um_h_322(0)) {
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
                                    um_l_351(1, 0);
                                    um_k_345(1, 0);
                                    um_l_351(1, 1);
                                    um_k_345(1, 1);
                                    break;
                                case 1:
                                    um_N_40(5);
                                    newlyUnlockedTracks = new int[]{5};
                                    um_l_351(2, 0);
                                    um_k_345(2, 0);
                                    um_l_351(2, 1);
                                    um_k_345(2, 1);
                                    break;
                                case 2:
                                    um_l_351(3, 0);
                                    um_k_345(3, 0);
                                    um_l_351(3, 1);
                                    um_k_345(3, 1);
                                case 3:
                            }
                        }

                        if (um_h_322(1)) {
                            byte var6 = 2;

                            for (int var7 = 0; var7 < u_ai_T.length; var7++) {
                                um_l_351(var7, 2);
                            }

                            var6 = 2;

                            for (int var8 = 0; var8 < u_ai_T.length; var8++) {
                                um_k_345(var8, 2);
                            }

                            um_O_42(2);
                            um_M_38(4);
                            newlyUnlockedDrivers = new int[]{4};
                        }
                    } else if (var2 == 2 && um_h_322(2)) {
                        um_M_38(5);
                        newlyUnlockedDrivers = new int[]{5};
                        u_z_G = true;
                    }

                    int var9 = var2;
                    short var10 = var3;
                    completedCupFlags = completedCupFlags | 1 << var9 * u_ai_T.length + var10;
                    saveGameData();
                }
            }

            u_z_F = true;
            int var11 = u_i_bI < 3 ? 6 : 7;
            boolean var12 = false;
            var2 = var11;
            boolean var13 = false;
            km_a_148(0, var2, var12, 0);
            setScreenTitle(199);
            um_u_378();
            u_z_Y = true;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            u_z_Y = true;
            um_g_314(frameDeltaFixed);
            boolean var15 = false;
            if (justReleasedKey == 5 || justReleasedKey == 11) {
                label128: {
                    if (u_z_F) {
                        u_z_F = false;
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
                    if (u_z_G) {
                        u_z_G = false;
                        u_z_B = false;
                        pushOrRewindToState(37);
                    } else {
                        u_z_B = false;
                        pushOrRewindToState(u_i_bo);
                    }
                }
            }
        }

        if (var0 == 2) {
            if (u_z_Y | GameEngine.hasJustResumed) {
                AnimatedSprite sprite = menuSprites[4];
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_164(graphics, 0, 0, 0, 0, 0, 0);
                sprite = menuSprites[4];
                graphics = GameEngine.graphics;
                sprite.um_a_164(graphics, 1, 0, 0, 0, 0, 0);
                drawTitleBar();
                int var18 = DeviceConfig.screenHeight >> 1;
                if (u_z_F) {
                    if (u_i_bI < 3) {
                        menuSprites[29].um_a_71(u_i_bI);
                        sprite = menuSprites[29];
                        int var19 = u_i_F % u_i_bT;
                        int var20 = DeviceConfig.screenHeight >> 1;
                        int screenCenterX2 = screenCenterX;
                        int var22 = var19;
                        Graphics graphics2 = GameEngine.graphics;
                        sprite.um_a_165(graphics2, 4, var22, screenCenterX2, var20, 0, 0, 0);
                    }

                    u_aoi_c[2].um_a_71(1);
                    short[] shorts = u_aoi_c[2].um_a_150(u_str_j, 218);
                    sprite = u_aoi_c[2];
                    int var25 = DeviceConfig.screenWidth >> 1;
                    int var26 = var18 + 87;
                    int var27 = var25;
                    short[] shorts2 = shorts;
                    String text = u_str_j;
                    graphics = GameEngine.graphics;
                    sprite.um_a_168(graphics, text, shorts2, var27, var26, 0, -1, 17, -1);
                } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length) {
                    sprite = menuSprites[9];
                    int var30 = newlyUnlockedTracks[unlockedTrackMessageIndex];
                    graphics = GameEngine.graphics;
                    sprite.um_a_164(graphics, var30, 72, 150, 0, 0, 0);
                    u_str_j = GameEngine.um_b_224(43)
                        + " "
                        + GameEngine.um_b_224(trackNameTextIds[newlyUnlockedTracks[unlockedTrackMessageIndex]][0])
                        + GameEngine.um_b_224(44);
                    u_aoi_c[2].um_a_71(1);
                    short[] shorts3 = u_aoi_c[2].um_a_150(u_str_j, 218);
                    sprite = u_aoi_c[2];
                    int var32 = DeviceConfig.screenWidth >> 1;
                    int var33 = var18 + 47;
                    int var34 = var32;
                    short[] shorts4 = shorts3;
                    String text2 = u_str_j;
                    graphics = GameEngine.graphics;
                    sprite.um_a_168(graphics, text2, shorts4, var34, var33, 0, -1, 17, -1);
                } else if (newlyUnlockedDrivers != null && unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                    sprite = menuSprites[60];
                    int var37 = newlyUnlockedDrivers[unlockedDriverMessageIndex] + 6;
                    graphics = GameEngine.graphics;
                    sprite.um_a_164(graphics, var37, 100, 150, 0, 0, 0);
                    u_str_j = GameEngine.um_b_224(42) + " " + GameEngine.um_b_224(getDriverNameTextId(newlyUnlockedDrivers[unlockedDriverMessageIndex]));
                    u_aoi_c[2].um_a_71(1);
                    short[] shorts5 = u_aoi_c[2].um_a_150(u_str_j, 218);
                    sprite = u_aoi_c[2];
                    int var39 = DeviceConfig.screenWidth >> 1;
                    int var40 = var18 + 47;
                    int var41 = var39;
                    short[] shorts6 = shorts5;
                    String text3 = u_str_j;
                    graphics = GameEngine.graphics;
                    sprite.um_a_168(graphics, text3, shorts6, var41, var40, 0, -1, 17, -1);
                }

                u_aoi_c[0].um_a_71(3);
                sprite = u_aoi_c[0];
                String text4 = u_str_i;
                sprite.um_a_159(text4, null);
                int var45 = DeviceConfig.screenWidth - AnimatedSprite.textWidth - 4 >> 1;
                sprite = u_aoi_c[0];
                int var46 = var18 - 85;
                String text5 = u_str_i;
                graphics = GameEngine.graphics;
                sprite.um_a_167(graphics, text5, var45, var46, 20, true);
            }

            if (um_a_64()) {
                u_aoi_c[2].um_a_71(0);
                AnimatedSprite sprite2 = u_aoi_c[2];
                Graphics graphics3 = GameEngine.graphics;
                String text6 = GameEngine.um_b_224(22);
                int var51 = DeviceConfig.screenWidth >> 1;
                int var52 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var53 = var51;
                String text7 = text6;
                Graphics g = graphics3;
                sprite2.um_a_167(g, text7, var53, var52, 17, true);
            }
        }
    }

    private static void um_B_6(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_369();
            }

            um_aa_211();
            um_b_229(3, -1);
            u_z_e = true;
            um_u_378();
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int var2;
            um_g_314(var2 = milliToFixed(GameEngine.frameDeltaMs));
            var2 = var2;
            boolean var3 = false;
            if (u_i_bV == 1) {
                if ((u_i_bW += var2) >= u_i_bU) {
                    u_i_bV = 0;
                    if ((u_i_bX += 2) >= racers.length) {
                        var3 = true;
                    }
                }
            } else if (u_i_bV == 0) {
                int var4 = racers[u_i_bX].segmentIndex;
                int var5;
                if ((var5 = racers[u_i_bX].segmentProgress - cameraDistanceBehind) < 0) {
                    var5 += 1024;
                    if (--var4 < 0) {
                        var4 += segmentCount;
                    }
                }

                maybeCameraPreset = u_i_ff;
                previousCameraYaw = cameraYaw;
                um_c_269(-RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(50), var2), 0, false);
                cameraPitch = um_b_231(cameraPitch, segmentSlope[cameraSegment], var2 * 6);
                if (cameraSegment < var4 || cameraSegment == var4 && cameraProgress <= var5) {
                    cameraProgress = var5;
                    cameraSegment = var4;
                    u_i_bW = 0;
                    u_i_bV = 1;
                }
            }

            if (var3 || justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11) {
                um_g_313(41);
            }
        }

        if (var0 == 2) {
            um_a_185(false);
            if (um_a_64()) {
                u_aoi_c[2].um_a_71(0);
                AnimatedSprite sprite = u_aoi_c[2];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_224(50);
                int var9 = DeviceConfig.screenWidth >> 1;
                int var10 = DeviceConfig.screenHeight - ScreenLayout.u_i_l;
                int var11 = var9;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_167(g, text2, var11, var10, 17, true);
            }

            if (u_i_bV == 1) {
                int[] ints = new int[4];

                for (int var15 = 1; var15 >= 0; var15--) {
                    var0 = racers[u_i_bX - var15].screenX;
                    int var16 = racers[u_i_bX - var15].screenY - GameEngine.fixedToInt(racers[u_i_bX - var15].spriteScale * 50);
                    int var17 = 0;
                    AnimatedSprite sprite2 = u_aoi_c[2];
                    String text3 = racers[u_i_bX - var15].driverName;
                    sprite2.um_a_159(text3, null);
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

                    GameEngine.um_d_281(-1150917018);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var0 - textWidth + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    menuSprites[61].um_a_111(10, 1, ints, 0);
                    GameEngine.graphics.setColor(0);
                    GameEngine.graphics.fillRect(var0 - textWidth + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    sprite2 = menuSprites[61];
                    int var21 = var16;
                    int var22 = var0;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_164(graphics2, 10, var22, var21, 0, 0, 0);
                    menuSprites[61].um_a_111(10, 2, ints, 0);
                    u_aoi_c[2].um_a_71(0);
                    sprite2 = u_aoi_c[2];
                    int var24 = var0 - textWidth + ints[0] + (var17 + ints[2] >> 1);
                    int var25 = var16 + ints[1];
                    textWidth = var24;
                    String text4 = racers[u_i_bX - var15].driverName;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite2.um_a_167(graphics3, text4, textWidth, var25, 17, true);
                }
            }
        }
    }

    private static void um_C_9(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_369();
            }

            um_Q_46(0);
            um_b_229(3, -1);
            u_z_e = true;
            um_u_378();
        }

        if (var0 == 3) {
            u_z_s = false;
        }

        if (var0 == 1) {
            int var1;
            boolean var2;
            var1 = GameEngine.getJustReleasedKey();
            int var3;
            um_g_314(var3 = milliToFixed(GameEngine.frameDeltaMs));
            var3 = var3;
            label50:
            if (introCameraPaths != null) {
                int var4 = introCameraPaths[introPathIndex].length / 4 - 1;
                if (introKeyframe < var4) {
                    var4 = um_I_26(introKeyframe + 1) - um_I_26(introKeyframe) << 10;
                    int var5 = um_K_32(introKeyframe + 1) - um_K_32(introKeyframe);
                    int var6 = um_J_29(introKeyframe + 1) - um_J_29(introKeyframe);
                    int var7 = um_L_35(introKeyframe + 1) - um_L_35(introKeyframe);
                    int var8 = cameraProgress + (cameraSegment - um_I_26(introKeyframe) << 10);
                    var7 = um_L_35(introKeyframe) + var7 * var8 / var4;
                    maybeCameraPreset = u_i_ff;
                    previousCameraYaw = cameraYaw;
                    um_c_269(RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(var7), var3), 0, false);
                    cameraPitch = um_b_231(cameraPitch, segmentSlope[cameraSegment], var3 * 6);
                    var8 = cameraProgress + (cameraSegment - um_I_26(introKeyframe) << 10);
                    cameraYawExtra = um_K_32(introKeyframe) + var5 * var8 / var4;
                    appliedCameraHeight = cameraHeight = um_J_29(introKeyframe) + var6 * var8 / var4;
                    if (cameraSegment >= um_I_26(introKeyframe + 1)) {
                        introKeyframe++;
                    }
                } else {
                    if (++introPathIndex >= introCameraPaths.length) {
                        var2 = true;
                        break label50;
                    }

                    um_Q_46(introPathIndex);
                }

                var2 = false;
            } else {
                var2 = true;
            }

            if (var2 || var1 == 18 || var1 == 5 || var1 == 11) {
                byte var9 = 0;
                if (raceEventType[var9] == 0) {
                    um_g_313(39);
                } else {
                    um_g_313(41);
                }
            }
        }

        if (var0 == 2) {
            um_a_185(false);
            if (um_a_64()) {
                u_aoi_c[2].um_a_71(0);
                AnimatedSprite sprite = u_aoi_c[2];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_224(50);
                int var13 = DeviceConfig.screenWidth >> 1;
                int var14 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var15 = var13;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_167(g, text2, var15, var14, 17, true);
            }
        }
    }

    private static void um_D_12(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_369();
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

            um_Z_61();
            isFireHeldAtStart = -1;
            um_b_229(4, -1);
            u_j_b = u_j_a = System.currentTimeMillis();
            u_i_bs = 0;
            u_z_e = false;
            startBoostCharge = 0;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int raceStartPhase2 = raceStartPhase;
            um_R_48(frameDeltaFixed);
            if (isStartBoostCharging) {
                startBoostCharge = startBoostCharge + milliToFixed(GameEngine.frameDeltaMs);
                playerRacer.boostTimer = startBoostCharge << 1;
                if (startBoostCharge > START_BOOST_MAX_CHARGE) {
                    startBoostCharge = START_BOOST_MAX_CHARGE;
                    isStartBoostCharging = false;
                }
            }

            switch (raceStartPhase) {
                case 0:
                    isStartBoostCharging = false;
                    um_S_50(1);
                    if (!um_l_350(2)) {
                        um_U_54(1);
                    }
                    break;
                case 1:
                    if (um_l_350(2)) {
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
                    if ((countdownTimerMs = countdownTimerMs - GameEngine.frameDeltaMs) > 0) {
                        break;
                    }

                    countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.frameDeltaMs;
                    countdownTimerMs = 0;
                    if (!isSoundPlaying(0) || countdownSoundTimerMs < 0) {
                        um_S_50(raceStartPhase + 1);
                    }
                    break;
                case 6:
                    if ((countdownTimerMs = countdownTimerMs - GameEngine.frameDeltaMs) <= 0) {
                        countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.frameDeltaMs;
                        countdownTimerMs = 0;
                        if (!isSoundPlaying(0) || countdownSoundTimerMs < 0) {
                            um_S_50(raceStartPhase + 1);
                        }
                    } else {
                        if (isStartBoostCharging || !GameEngine.isKeyHeld(5) && !GameEngine.isKeyHeld(11)) {
                            break;
                        }

                        if (!isStartBoostCharging) {
                            um_a_83(5000, 0, 1, 1);
                        }

                        isStartBoostCharging = true;
                    }
                    break;
                case 7:
                    isStartBoostCharging = false;
                    um_g_313(42);
            }

            if (raceStartPhase != raceStartPhase2 && raceStartPhase >= 2 && raceStartPhase <= 6) {
                if (raceStartPhase < 6) {
                    km_a_148(0, 9, false, 15);
                } else {
                    km_a_148(0, 8, false, 15);
                }
            }

            if (justReleasedKey == 5 || justReleasedKey == 11) {
                isFireHeldAtStart = 0;
            }

            if (justReleasedKey == 18 || GameEngine.hasJustResumed && !u_z_e) {
                u_z_e = true;
                u_i_bQ = 0;
                um_g_313(33);
            }

            km_H_29();
        }

        if (var0 == 2) {
            um_Y_60();
            if (selectedEventCategory == 6) {
                drawTutorialOverlay();
            }
        }
    }

    private static void um_E_15(int var0) throws Exception {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_369();
            }

            um_b_229(isRaceFinished ? -1 : 4, -1);
            u_z_e = false;
            if ((previousGameState == 41 || u_z_s || k_i_g > -1 && k_i_g < 8) && !isRaceFinished) {
                if (playerRacer.powerState != 32) {
                    boolean var1 = true;
                    int var2 = u_i_aD;
                    boolean var3 = false;
                    km_a_148(0, var2, var1, 0);
                } else {
                    boolean var4 = true;
                    byte var5 = 4;
                    boolean var6 = false;
                    km_a_148(0, var5, var4, 0);
                }
            }
        }

        if (var0 == 1) {
            int var7;
            boolean var8;
            label889: {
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
                        if (u_z_B && var9 == 16) {
                            u_z_C = (u_i_bI = u_i_bH) == 0;
                            um_a_77(4, 38);
                            pushOrRewindToState(4);
                            var8 = true;
                            break label889;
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
                                    u_z_aa = playerRacer.racePosition < 3;
                                    break;
                                case 2:
                                case 11:
                                    u_z_aa = playerRacer.racePosition == 0;
                                case 4:
                                case 5:
                                case 6:
                            }

                            isRaceFinished = true;
                            um_N_39();
                            isInstantFinishArmed = false;
                            var8 = true;
                            break label889;
                        }
                    }
                }

                var8 = false;
            }

            if (var8) {
                return;
            }

            if (isRaceFinished) {
                um_b_229(-1, -1);
            }

            frameDeltaFixed = milliToFixed(GameEngine.frameDeltaMs);
            if (!isRaceFinished) {
                int var11 = 0;
                label794:
                switch (raceEventType[var11]) {
                    case 0:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            u_z_aa = playerRacer.racePosition < 3;
                        }
                        break;
                    case 1:
                        int frameDeltaFixed2 = frameDeltaFixed;
                        RaceEntity playerRacer2 = playerRacer;
                        int var14 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
                        if (hasNoRecordYet) {
                            u_i_bY = timeAttackTime;
                        }

                        if (var14 >= timeAttackZoneEnd) {
                            isRaceFinished = true;
                            if (u_z_aa = timeAttackTime <= timeAttackMedalTimes[2]) {
                                for (int var15 = 0; var15 < timeAttackMedalTimes.length; var15++) {
                                    if (timeAttackTime <= timeAttackMedalTimes[var15]) {
                                        playerRacer2.racePosition = var15;
                                        insertTimeAttackRecord(var15, timeAttackTime);
                                        um_o_360();
                                        break;
                                    }
                                }
                            }

                            if (hasNoRecordYet) {
                                u_z_aa = true;
                                playerRacer2.racePosition = 0;
                                insertTimeAttackRecord(0, timeAttackTime);
                                um_o_360();
                            }
                        } else {
                            timeAttackTime += frameDeltaFixed2;
                        }
                        break;
                    case 2:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            byte var16 = 0;
                            int[][] ints = eventParams[raceTrackIndex[var16]];
                            var16 = 0;
                            u_z_aa = playerRacer.ringCount >= ints[raceVariantIndex[var16]][1];
                        }
                        break;
                    case 3:
                        int frameDeltaFixed3 = frameDeltaFixed;
                        RaceEntity playerRacer3 = playerRacer;
                        int var20;
                        if ((var20 = playerRacer.segmentIndex + playerRacer3.lap * segmentCount) >= driftZoneEnd) {
                            isRaceFinished = true;
                            u_z_aa = false;
                            playerRacer3.racePosition = 3;

                            for (int var21 = 0; var21 < driftMedalScores.length; var21++) {
                                if (driftScore >= driftMedalScores[var21]) {
                                    playerRacer3.racePosition = var21;
                                    u_z_aa = true;
                                    break label794;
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
                            u_i_bY = stopAndGoTime;
                        }

                        if (playerRacer4.lap > lapCount) {
                            isRaceFinished = true;
                            u_z_aa = false;
                            playerRacer4.racePosition = 3;
                            if (stopAndGoTime <= stopAndGoBestScore || hasNoRecordYet) {
                                u_z_aa = true;
                                playerRacer4.racePosition = 0;
                                u_ai_A[u_as_a[12]] = stopAndGoTime;
                                um_n_357();
                            }
                        } else {
                            stopAndGoPhaseTimer -= frameDeltaFixed4;
                            switch (stopAndGoLightFrame) {
                                case 0:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_j_339(1, stopAndGoPhaseTime1);
                                    }
                                    break;
                                case 1:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_j_339(2, stopAndGoPhaseTime2);
                                    }
                                    break;
                                case 2:
                                    if (playerRacer4.speed != 0 && !isStopAndGoPenaltyActive) {
                                        isStopAndGoPenaltyActive = true;
                                        stopAndGoTime = stopAndGoTime + STOP_AND_GO_PENALTY_TIME;
                                        stopAndGoViolationCount++;
                                        playerRacer4.applyHit(16384, playerRacer4.speed, null);
                                        um_j_339(2, STOP_AND_GO_PENALTY_COOLDOWN);
                                    }

                                    if (stopAndGoPhaseTimer <= 0) {
                                        if (!isStopAndGoPenaltyActive) {
                                            playerRacer.u_i_L = 2;
                                            playerRacer.itemUsesLeft = 1;
                                        }

                                        isStopAndGoPenaltyActive = false;
                                        um_j_339(0, stopAndGoPhaseTime2);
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
                                if (lastButNotLeastScore > u_ai_B[u_as_a[12]]) {
                                    u_ai_B[u_as_a[12]] = lastButNotLeastScore;
                                    um_n_357();
                                }

                                u_z_aa = true;
                            } else {
                                u_z_aa = false;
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
                            } else if ((var11 = GameEngine.getJustPressedKey()) == 17) {
                                um_a_77(4, 17);
                                pushOrRewindToState(4);
                            } else {
                                switch (tutorialStep) {
                                    case 0:
                                        if (var11 == 10 || var11 == 3) {
                                            isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                        }
                                        break;
                                    case 1:
                                        if (var11 == 12 || var11 == 4) {
                                            isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                        }
                                        break;
                                    case 2:
                                        if (playerRacer.speed == 0) {
                                            isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                        }
                                        break;
                                    case 3:
                                        if (var11 == 6) {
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
                        break;
                    case 7:
                        int frameDeltaFixed6 = frameDeltaFixed;
                        RaceEntity playerRacer5 = playerRacer;
                        int var27 = playerRacer.segmentIndex + playerRacer5.lap * segmentCount;
                        if ((playerRacer5.u_i_y == 0 || playerRacer5.u_i_y == 3) && !playerRacer5.u_z_c) {
                            if (u_i_cE > u_ai_am[2]) {
                                u_i_cE = u_ai_am[2];
                                isRaceFinished = true;
                                u_z_aa = false;
                                playerRacer5.racePosition = 3;
                            } else if (var27 >= u_i_cD) {
                                isRaceFinished = true;
                                u_z_aa = true;

                                for (int var28 = 0; var28 < u_ai_am.length; var28++) {
                                    if (u_i_cE <= u_ai_am[var28]) {
                                        playerRacer5.racePosition = var28;
                                        break label794;
                                    }
                                }
                            } else {
                                u_i_cE += frameDeltaFixed6;
                            }
                        } else {
                            isRaceFinished = true;
                            u_z_aa = false;
                            playerRacer5.racePosition = 3;
                        }
                        break;
                    case 8:
                        int frameDeltaFixed7 = frameDeltaFixed;
                        RaceEntity playerRacer6 = playerRacer;
                        int var31 = playerRacer.segmentIndex + playerRacer6.lap * segmentCount;
                        if (u_i_cB > u_ai_al[2] || playerRacer6.u_i_y == 2) {
                            u_i_cB = u_ai_al[2];
                            isRaceFinished = true;
                            u_z_aa = false;
                            playerRacer6.racePosition = 3;
                        } else if (var31 >= u_i_cA + 2) {
                            isRaceFinished = true;
                            u_z_aa = false;
                            playerRacer6.racePosition = 3;
                        } else if (var31 >= u_i_cA && var31 < u_i_cA + 2 && playerRacer6.speed == 0) {
                            isRaceFinished = true;
                            u_z_aa = true;

                            for (int var32 = 0; var32 < u_ai_al.length; var32++) {
                                if (u_i_cB <= u_ai_al[var32]) {
                                    playerRacer6.racePosition = var32;
                                    break label794;
                                }
                            }
                        } else {
                            u_i_cB += frameDeltaFixed7;
                        }
                        break;
                    case 9:
                        int frameDeltaFixed8 = frameDeltaFixed;
                        RaceEntity playerRacer7 = playerRacer;
                        int var35 = playerRacer.segmentIndex + playerRacer7.lap * segmentCount;
                        if ((playerRacer7.u_i_y == 0 || playerRacer7.u_i_y == 3) && !playerRacer7.u_z_c) {
                            if (maybeEventTimerEvent9 > medalTimesEvent9[2]) {
                                maybeEventTimerEvent9 = medalTimesEvent9[2];
                                isRaceFinished = true;
                                u_z_aa = false;
                                playerRacer7.racePosition = 3;
                            } else if (var35 >= eventZoneEndEvent9) {
                                isRaceFinished = true;
                                u_z_aa = true;

                                for (int var36 = 0; var36 < medalTimesEvent9.length; var36++) {
                                    if (maybeEventTimerEvent9 <= medalTimesEvent9[var36]) {
                                        playerRacer7.racePosition = var36;
                                        break label794;
                                    }
                                }
                            } else {
                                maybeEventTimerEvent9 += frameDeltaFixed8;
                            }
                        } else {
                            isRaceFinished = true;
                            u_z_aa = false;
                            playerRacer7.racePosition = 3;
                        }
                        break;
                    case 10:
                        int frameDeltaFixed9 = frameDeltaFixed;
                        RaceEntity playerRacer8 = playerRacer;
                        if (eventTimerEvent10 > medalTimesEvent10[2]) {
                            u_i_cB = medalTimesEvent10[2];
                            isRaceFinished = true;
                            u_z_aa = false;
                            playerRacer8.racePosition = 3;
                        } else {
                            eventTimerEvent10 += frameDeltaFixed9;
                        }
                        break;
                    case 11:
                        RaceEntity playerRacer9 = playerRacer;
                        if ((var11 = playerRacer.segmentIndex + playerRacer9.lap * segmentCount) >= eventZoneEndEvent11) {
                            isRaceFinished = true;
                            u_z_aa = playerRacer.racePosition == 0;
                        }
                }

                if (isRaceFinished) {
                    um_N_39();
                }
            }

            if (isRaceFinished) {
                if (playerRacer.previousLap != playerRacer.lap && playerRacer.previousLap == lapCount) {
                    for (int var40 = 0; var40 < racers.length; var40++) {
                        RaceEntity racer;
                        if ((racer = racers[var40]).lap <= lapCount) {
                            int var42 = GameEngine.fixedDivide(
                                RaceEntity.trackUnitsToMeters(
                                        ((lapCount - racer.lap + 1) * segmentCount - racer.segmentIndex + 1 << 10) - racer.segmentProgress
                                    )
                                    << DeviceConfig.fixedPointShift,
                                kmhToFixedMetersPerSecond(200)
                            );
                            u_ai_x[racers[var40].racerId] = u_ai_x[racers[var40].racerId] + var42;
                        }

                        u_ai_x[racers[var40].racerId] = u_ai_x[racers[var40].racerId] + racers[var40].racePosition * 50;
                    }
                }
            } else {
                for (int var43 = 0; var43 < racers.length; var43++) {
                    int var44 = racers[var43].lap;
                    if (racers[var43].lap <= lapCount) {
                        u_ai_x[racers[var43].racerId] = u_ai_x[racers[var43].racerId] + frameDeltaFixed;
                    }
                }

                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (lap > lapCount) {
                    lap = lapCount;
                }

                u_ai_bh[lap - 1] = u_ai_bh[lap - 1] + frameDeltaFixed;
            }

            if (!isRaceFinished && playerRacer.previousLap != playerRacer.lap && playerRacer.lap > 1) {
                int var46;
                if ((var46 = playerRacer.lap - 2) >= lapCount) {
                    var46 = lapCount - 1;
                }

                int var47 = u_ai_bh[var46];
                u_i_fg = RaceHudLayout.u_i_h;
                if (u_i_fi > var47) {
                    u_i_fi = var47;
                }
            }

            int frameDeltaFixed10 = frameDeltaFixed;
            int var49 = milliToFixed(100);
            if (frameDeltaFixed10 > var49) {
                frameDeltaFixed10 = var49;
            }

            var49 = playerRacer.segmentIndex;
            isSharpCurveAhead = false;
            if (segmentCurve[var49] != 0) {
                int var50;
                if ((var50 = getCurveRunSum(var49)) < 0) {
                    var50 = -var50;
                }

                if (var50 > SHARP_CURVE_ANGLE) {
                    isSharpCurveAhead = true;
                }
            }

            var49 = frameDeltaFixed10;
            playerRacer.um_c_261(var49);
            int var51 = playerRacer.lap - 1 < 0 ? 0 : (playerRacer.lap - 1) * segmentCount + playerRacer.segmentIndex;
            int var52 = u_i_eP;
            if (var51 <= 20) {
                u_i_eP = 0;
            } else if (var51 <= totalSegments / 3) {
                u_i_eP = 1;
            } else if (var51 <= (totalSegments << 1) / 3) {
                u_i_eP = 2;
            } else {
                u_i_eP = 3;
            }

            if (u_i_eP != var52) {
                u_j_d = -1L;
            }

            if (u_i_eP != 0) {
                for (int var53 = 0; var53 < racers.length - 1; var53++) {
                    RaceEntity racer2;
                    if ((racer2 = racers[var53]) != playerRacer) {
                        if (racer2.aiPaceMode == 2 && racer2.racePosition > playerRacer.racePosition) {
                            racer2.um_e_296(4);
                        }

                        if (racer2.aiPaceMode == 3 && racer2.racePosition < playerRacer.racePosition) {
                            racer2.um_e_296(4);
                        }
                    }
                }
            }

            label669: {
                switch (u_i_eP) {
                    case 0:
                        if (u_j_d < 0L) {
                            u_j_d = GameEngine.u_i_c;
                            u_i_eQ = playerRacer.racePosition;
                            um_P_44(1);
                        } else if (GameEngine.u_i_c - u_j_d > 3500L) {
                            u_i_eQ = playerRacer.racePosition;
                            u_j_d = GameEngine.u_i_c;
                        }
                        break label669;
                    case 1:
                        if (u_j_d >= 0L) {
                            if (GameEngine.u_i_c - u_j_d <= 3500L) {
                                break label669;
                            }

                            if (playerRacer.racePosition >= u_i_eQ && playerRacer.racePosition != 0) {
                                if (playerRacer.racePosition > u_i_eQ || playerRacer.racePosition == racers.length - 1) {
                                    assignSlowDownToRacerAhead();
                                }
                            } else {
                                assignCatchUpToRacerBehind();
                            }

                            u_i_eQ = playerRacer.racePosition;
                            u_j_d = GameEngine.u_i_c;
                            break label669;
                        }

                        u_i_eQ = playerRacer.racePosition;
                        u_j_d = GameEngine.u_i_c;
                        break;
                    case 2:
                        if (u_j_d < 0L) {
                            u_j_d = GameEngine.u_i_c;
                            u_i_eQ = playerRacer.racePosition;
                            break label669;
                        }

                        if (GameEngine.u_i_c - u_j_d <= 2500L) {
                            break label669;
                        }

                        if (playerRacer.racePosition >= u_i_eQ && playerRacer.racePosition != 0) {
                            assignSlowDownToRacerAhead();
                        } else {
                            assignCatchUpToRacerBehind();
                        }

                        u_i_eQ = playerRacer.racePosition;
                        u_j_d = GameEngine.u_i_c;
                        break label669;
                    case 3:
                        if (u_j_d >= 0L) {
                            if (GameEngine.u_i_c - u_j_d > 1500L) {
                                if (playerRacer.racePosition == racers.length - 1) {
                                    assignSlowDownToRacerAhead();
                                    break label669;
                                }
                                break;
                            }
                        } else {
                            u_j_d = GameEngine.u_i_c;
                            u_i_eQ = playerRacer.racePosition;
                        }
                    default:
                        break label669;
                }

                um_P_44(4);
            }

            for (int var55 = 0; var55 < racers.length; var55++) {
                if (racers[var55] != playerRacer) {
                    racers[var55].um_c_261(var49);
                }
            }

            RaceEffects.maybeSpawnTimedEvent();
            RaceEntity[] itemProjectiles2 = itemProjectiles;

            for (int var57 = 0; var57 < itemProjectiles2.length; var57++) {
                if (itemProjectiles2[var57].isActive) {
                    itemProjectiles2[var57].um_d_281(var49);
                    if (itemProjectiles2[var57].u_i_L != 11) {
                        itemProjectiles2[var57].updateTimers(var49);
                    }
                }
            }

            itemProjectiles2 = itemProjectiles;

            for (int var58 = 0; var58 < itemProjectiles2.length; var58++) {
                if (itemProjectiles2[var58].isActive && itemProjectiles2[var58].u_i_A == 0) {
                    if (itemProjectiles2[var58].u_i_L != 11) {
                        itemProjectiles2[var58].um_a_185(false);
                    }

                    for (int var59 = 0; var59 < racers.length; var59++) {
                        RaceEntity racer3 = itemProjectiles2[var58];
                        RaceEntity racer4 = racers[var59];
                        if (Math.abs(racer3.segmentIndex - racer4.segmentIndex) <= 1 && itemProjectiles2[var58].projectileOwnerId != racers[var59].racerId) {
                            var51 = racers[var59].hitboxWidths[5] + itemProjectiles2[var58].hitboxWidths[5];
                            var52 = Math.abs(var52 = itemProjectiles2[var58].lateralPosition - racers[var59].lateralPosition);
                            if (itemProjectiles2[var58].u_i_L == 3
                                && itemProjectiles2[var58].projectileTargetId == racers[var59].racerId
                                && (var52 < var51 || itemProjectiles2[var58].projectileDirection != 0)) {
                                if (itemProjectiles2[var58].projectileDirection != 0) {
                                    playerRacer.u_i_J = 100 << DeviceConfig.fixedPointShift;
                                }

                                if (itemProjectiles2[var58].projectileOwnerId == playerRacer.racerId) {
                                    u_z_t = true;
                                    km_a_148(0, 11, false, 0);
                                }

                                if (selectedEventCategory == 6) {
                                    if (tutorialStep == 5 || tutorialStep == 6) {
                                        racers[var59].applyHit(16384, 0, null);
                                        racers[var59].u_om_e.um_a_83(32, 0, 4200, 1);
                                        if (!racers[var59].u_z_k) {
                                            racers[var59].u_z_k = true;
                                            racers[var59].heightAboveGround = 0;
                                            racers[var59].u_i_at = 6;
                                        }

                                        if (tutorialStep == 5 && itemProjectiles2[var58].projectileDirection == 0
                                            || tutorialStep == 6 && itemProjectiles2[var58].projectileDirection != 0) {
                                            isFireHeldAtStart = TUTORIAL_STEP_DONE_TIME;
                                        }
                                    }
                                } else if (racers[var59].powerState != 1 && racers[var59].powerState != 32 && racers[var59].powerState != 4) {
                                    racers[var59].applyHit(16384, 0, null);
                                    racers[var59].u_om_e.um_a_83(32, 0, 4200, 1);
                                    if (!racers[var59].u_z_k) {
                                        racers[var59].u_z_k = true;
                                        racers[var59].heightAboveGround = 0;
                                        racers[var59].u_i_at = 6;
                                    }
                                }

                                itemProjectiles2[var58].deactivate();
                                break;
                            }

                            if ((itemProjectiles2[var58].u_i_L == 6 || itemProjectiles2[var58].u_i_L == 0) && var52 < var51) {
                                if (racers[var59].powerState != 1 && racers[var59].powerState != 32 && racers[var59].powerState != 4) {
                                    if (racers[var59].trailingItemKind != -1) {
                                        racers[var59].consumeTrailingItem(true);
                                    } else {
                                        racers[var59].applyHit(16384, 0, null);
                                        if (!racers[var59].u_z_k) {
                                            racers[var59].u_z_k = true;
                                            racers[var59].heightAboveGround = 0;
                                            racers[var59].u_i_at = 6;
                                        }
                                    }

                                    if (itemProjectiles2[var58].projectileOwnerId == playerRacer.racerId) {
                                        km_a_148(0, 11, false, 0);
                                    }
                                }

                                itemProjectiles2[var58].deactivate();
                                break;
                            }
                        }
                    }
                }
            }

            RaceEffects.updateEffects(frameDeltaFixed10);
            RaceEffects.togglePopupHeight();
            if (!isRaceFinished) {
                int var62 = 0;
                if (raceEventType[var62] != 10) {
                    int lastKnownSegment = RaceEntity.lastKnownSegment;
                    int lastKnownLateral = RaceEntity.lastKnownLateral;
                    var62 = RaceEntity.lastKnownProgress;
                    if (lastKnownLateral != playerRacer.lateralPosition || var62 != playerRacer.segmentProgress) {
                        var51 = playerRacer.lateralPosition - lastKnownLateral;
                        var52 = playerRacer.segmentProgress - var62 + (playerRacer.segmentIndex - lastKnownSegment << 10);
                        playerRacer.correctPosition(lastKnownSegment, lastKnownLateral, var62, var51, var52);
                    }

                    um_a_71(frameDeltaFixed10);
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
                var49 = Math.abs(var49 = playerRacer.lateralPosition - racerAtPosition.lateralPosition);
                var51 = RaceEntity.getSegmentDistance(racerAtPosition.segmentIndex, racerAtPosition.segmentProgress, playerRacer.segmentIndex, playerRacer.segmentProgress);
                var52 = playerRacer.hitboxWidths[5];
                if (var51 > 0 && var51 < RaceEntity.slipstreamRange && var49 < var52) {
                    playerRacer.isSlipstreaming = true;
                    if (isSlipstreaming != playerRacer.isSlipstreaming) {
                        RaceEntity.u_om_a.um_a_83(55, 0, 1000, -1);
                    }

                    RaceEntity.u_om_a.um_a_71(frameDeltaFixed);
                }
            }

            um_O_41();
            um_R_48(frameDeltaFixed10);
            um_V_56(frameDeltaFixed);
            randomizeSpeedLines();
            if (isRaceFinished) {
                label557: {
                    playerRacer.headingAngle = 0;
                    u_z_M = false;
                    u_z_L = false;
                    byte var67 = 0;
                    switch (raceEventType[var67]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            u_i_cy = u_i_cy + frameDeltaFixed;
                        case 2:
                        case 3:
                            u_z_L = true;
                            u_ot_a.um_a_71(50);
                            if (!u_ot_a.isAnimationFinished()) {
                                break label557;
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
                                u_z_L = true;
                                if (u_z_aa) {
                                    u_ot_a.um_a_71(50);
                                    if (!u_ot_a.isAnimationFinished()) {
                                        break label557;
                                    }
                                }
                                break;
                            }
                        default:
                            break label557;
                    }

                    u_z_M = true;
                }

                frameDeltaFixed10 = GameEngine.getJustReleasedKey();
                um_g_314(milliToFixed(GameEngine.frameDeltaMs));
                if ((frameDeltaFixed10 == 5 || frameDeltaFixed10 == 11 || u_i_cy > u_i_cx && selectedEventCategory == 0) && u_z_M) {
                    hudElementMask = 0;
                    byte var68 = 0;
                    switch (raceEventType[var68]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            um_g_313(43);
                            break;
                        case 2:
                        case 3:
                            pushOrRewindToState(36);
                            break;
                        case 6:
                            um_a_77(4, 6);
                            pushOrRewindToState(4);
                            break;
                        default:
                            um_a_77(4, 38);
                            pushOrRewindToState(4);
                    }
                }
            }

            if ((var7 == 18 || GameEngine.hasJustResumed && !u_z_e) && !isRaceFinished) {
                u_z_e = true;
                u_i_bQ = 0;
                um_g_313(33);
            }
        }

        if (var0 == 2) {
            um_q_366();
        }
    }

    private static void drawScoreResult() {
        if (playerRacer.racePosition != 0) {
            GameEngine.um_d_281(Integer.MIN_VALUE);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            AnimatedSprite sprite = menuSprites[14];
            int var1 = RaceHudLayout.LOSE_PICTURE_Y;
            int var2 = RaceHudLayout.LOSE_PICTURE_X;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 13, var2, var1, 0, 0, 0);
        } else {
            int[] ints = new int[4];
            menuSprites[3].um_a_111(3, 0, ints, 0);
            int var5 = ints[3] / 2;
            int var6 = ints[2];
            int var7 = DeviceConfig.screenHeight - ints[3] - 45 >> 1;

            for (int var8 = 0; var8 < 2; var8++) {
                if (var8 % 2 == 0) {
                    GameEngine.um_d_281(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], var7 + ints[1] + var5 * 0, var6, var5);
                } else {
                    GameEngine.um_d_281(-2130706433);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], var7 + ints[1] + var5 * 1, var6, var5);
                }
            }

            AnimatedSprite sprite2 = menuSprites[3];
            Graphics graphics2 = GameEngine.graphics;
            sprite2.um_a_164(graphics2, 3, 8, var7, 0, 0, 0);
            u_aoi_c[1].um_a_71(1);
            sprite2 = u_aoi_c[1];
            Graphics graphics3 = GameEngine.graphics;
            String text = GameEngine.um_b_224(54);
            int var13 = DeviceConfig.screenWidth >> 1;
            int var14 = var7 + 4;
            int var15 = var13;
            String text2 = text;
            Graphics g = graphics3;
            sprite2.um_a_167(g, text2, var15, var14, 17, true);

            for (int var18 = 0; var18 < 1; var18++) {
                int var19 = var7 + 35;
                var6 = playerRacer.characterType;
                sprite2 = menuSprites[60];
                int var20 = var19 + -8;
                Graphics graphics4 = GameEngine.graphics;
                sprite2.um_a_164(graphics4, var6, 12, var20, 0, 0, 0);
                char var22 = GameEngine.um_b_224(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var22, false);
                u_aoi_c[0].um_a_71(3);
                sprite2 = u_aoi_c[0];
                graphics3 = GameEngine.graphics;
                text = numberBuffer.toString();
                var14 = var19 + 4;
                String text3 = text;
                Graphics g2 = graphics3;
                sprite2.um_a_167(g2, text3, 88, var14, 20, true);
            }

            int var25 = var7 + 35 + 37;
            sprite2 = u_aoi_c[2];
            graphics3 = GameEngine.graphics;
            text = GameEngine.um_b_224(49);
            var15 = var25 + -8 + 2;
            String text4 = text;
            Graphics g3 = graphics3;
            sprite2.um_a_167(g3, text4, 12, var15, 20, true);
            int var28 = GameEngine.um_b_224(81).toCharArray()[0];
            formatThousands(lastButNotLeastBestScore, (char)var28, false);
            sprite2 = u_aoi_c[0];
            graphics3 = GameEngine.graphics;
            text = numberBuffer.toString();
            var28 = var25 + 4 + 4;
            String text5 = text;
            Graphics g4 = graphics3;
            sprite2.um_a_167(g4, text5, 88, var28, 20, true);
        }

        if (um_a_64()) {
            u_aoi_c[2].um_a_71(0);
            AnimatedSprite sprite3 = u_aoi_c[2];
            Graphics graphics5 = GameEngine.graphics;
            String text6 = GameEngine.um_b_224(50);
            int var34 = DeviceConfig.screenWidth >> 1;
            int var35 = DeviceConfig.screenHeight - 14;
            int var36 = var34;
            String text7 = text6;
            Graphics g5 = graphics5;
            sprite3.um_a_167(g5, text7, var36, var35, 3, true);
        }
    }

    private static void drawTimeResult(int var0) {
        int[] ints = new int[4];
        menuSprites[3].um_a_111(3, 0, ints, 0);
        int var2 = ints[3] / 2;
        int var3 = ints[2];
        int var4 = DeviceConfig.screenHeight - ints[3] - 45 >> 1;

        for (int var5 = 0; var5 < 2; var5++) {
            if (var5 % 2 == 0) {
                GameEngine.um_d_281(-1726934767);
                GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], var4 + ints[1] + var2 * 0, var3, var2);
            } else {
                GameEngine.um_d_281(-2130706433);
                GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], var4 + ints[1] + var2 * 1, var3, var2);
            }
        }

        AnimatedSprite sprite = menuSprites[3];
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_164(graphics, 3, 8, var4, 0, 0, 0);
        u_aoi_c[1].um_a_71(1);
        sprite = u_aoi_c[1];
        String text = GameEngine.um_b_224(54);
        sprite.um_a_159(text, null);
        sprite = u_aoi_c[1];
        Graphics graphics2 = GameEngine.graphics;
        String text2 = GameEngine.um_b_224(54);
        int var11 = DeviceConfig.screenWidth - AnimatedSprite.textWidth >> 1;
        int var12 = var4 + 4;
        int var13 = var11;
        String text3 = text2;
        Graphics g = graphics2;
        sprite.um_a_167(g, text3, var13, var12, 20, true);

        for (int var16 = 0; var16 < 1; var16++) {
            int var17 = var4 + 35;
            var3 = playerRacer.characterType;
            sprite = menuSprites[60];
            int var18 = var17 + -8;
            Graphics graphics3 = GameEngine.graphics;
            sprite.um_a_164(graphics3, var3, 12, var18, 0, 0, 0);
            formatTime(var0, true, true, false);
            u_aoi_c[0].um_a_71(3);
            sprite = u_aoi_c[0];
            graphics2 = GameEngine.graphics;
            text2 = numberBuffer.toString();
            var12 = var17 + 4;
            String text4 = text2;
            Graphics g2 = graphics2;
            sprite.um_a_167(g2, text4, 88, var12, 20, true);
        }

        int var22 = var4 + 35 + 37;
        sprite = u_aoi_c[2];
        graphics2 = GameEngine.graphics;
        text2 = GameEngine.um_b_224(46);
        var3 = var22 + -8 + 2;
        String text5 = text2;
        Graphics g3 = graphics2;
        sprite.um_a_167(g3, text5, 12, var3, 20, true);
        formatTime(u_i_bY, true, true, false);
        sprite = u_aoi_c[0];
        graphics2 = GameEngine.graphics;
        text2 = numberBuffer.toString();
        var2 = var22 + 4 + 4;
        String text6 = text2;
        Graphics g4 = graphics2;
        sprite.um_a_167(g4, text6, 88, var2, 20, true);
        if (um_a_64()) {
            u_aoi_c[2].um_a_71(0);
            sprite = u_aoi_c[2];
            graphics2 = GameEngine.graphics;
            text2 = GameEngine.um_b_224(50);
            var11 = DeviceConfig.screenWidth >> 1;
            var3 = DeviceConfig.screenHeight - 14;
            var2 = var11;
            String text7 = text2;
            Graphics g5 = graphics2;
            sprite.um_a_167(g5, text7, var2, var3, 3, true);
        }
    }

    private static void um_G_21(int var0) {
        if (var0 == 0) {
            if (u_z_B) {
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

                u_i_bI = var9;
                u_z_C = var9 == 0;
            }

            um_b_229(-1, -1);
            um_u_378();
            u_i_bZ = racers.length <= 6 ? racers.length : 6;
            u_i_ca = 0;
            u_i_cb = 0;
            u_i_cc = 0;
            u_z_H = false;
        }

        if (var0 == 1) {
            frameDeltaFixed = milliToFixed(GameEngine.frameDeltaMs);
            playerRacer.headingAngle = 0;
            int justReleasedKey = GameEngine.getJustReleasedKey();
            um_g_314(milliToFixed(GameEngine.frameDeltaMs));
            switch (u_i_cc) {
                case 0:
                    switch (selectedEventCategory) {
                        case 0:
                            if (u_i_cb < 140) {
                                u_i_cb += 30;
                            } else if (u_i_ca < u_i_bZ) {
                                u_i_ca++;
                                u_i_cb = 0;
                            } else {
                                u_z_H = true;
                            }
                            break;
                        case 1:
                        case 4:
                        case 5:
                            u_i_ca = u_i_bZ;
                            u_z_H = true;
                        case 2:
                        case 3:
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && u_z_H) {
                        if (u_z_B) {
                            u_i_cc++;
                            u_i_cb = 140;
                        } else if (0 == raceCount - 1) {
                            pushOrRewindToState(36);
                        } else {
                            um_a_77(8, 40);
                            pushOrRewindToState(4);
                        }

                        u_z_H = false;
                    }
                    break;
                case 1:
                    if ((u_i_cb -= 30) <= 0) {
                        u_i_cb = 0;
                        u_i_cc++;
                    }
                    break;
                case 2:
                    if ((u_i_cb += 30) > 140) {
                        u_i_cb = 140;
                        u_i_cc++;
                    }
                    break;
                case 3:
                    u_z_H = true;

                    for (int var12 = 0; var12 < racers.length; var12++) {
                        if (u_ai_U[racers[var12].characterType] < u_ai_V[racers[var12].characterType]) {
                            u_ai_U[racers[var12].characterType]++;
                            u_z_H = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && u_z_H) {
                        u_i_cc++;
                        u_z_H = false;

                        for (int var13 = 0; var13 < racers.length; var13++) {
                            if (u_ai_U[racers[var13].characterType] < u_ai_V[racers[var13].characterType]) {
                                u_ai_U[racers[var13].characterType] = u_ai_V[racers[var13].characterType];
                            }
                        }

                        boolean var14 = false;

                        for (int var15 = 0; var15 < u_ai_af.length; var15++) {
                            RaceEntity racer = um_d_280(u_ai_af[var15]);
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

                        if (u_i_bH == 0 || !var14) {
                            if (++u_i_bH >= u_aai_g[u_as_a[16]].length) {
                                um_a_77(4, 38);
                                pushOrRewindToState(4);
                            } else {
                                um_a_77(8, 40);
                                pushOrRewindToState(4);
                            }
                        }
                    }
                    break;
                case 4:
                    u_z_H = true;

                    for (int var17 = 0; var17 < u_ai_af.length; var17++) {
                        RaceEntity racer2 = um_d_280(u_ai_af[var17]);
                        if (u_ai_ah[racer2.racePosition] > u_ai_ag[var17]) {
                            u_ai_ah[racer2.racePosition] = u_ai_ah[racer2.racePosition] - 10;
                            if (u_ai_ah[racer2.racePosition] < u_ai_ag[var17]) {
                                u_ai_ah[racer2.racePosition] = u_ai_ag[var17];
                            }

                            u_z_H = false;
                        } else if (u_ai_ah[racer2.racePosition] < u_ai_ag[var17]) {
                            u_ai_ah[racer2.racePosition] = u_ai_ah[racer2.racePosition] + 10;
                            if (u_ai_ah[racer2.racePosition] > u_ai_ag[var17]) {
                                u_ai_ah[racer2.racePosition] = u_ai_ag[var17];
                            }

                            u_z_H = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && u_z_H) {
                        u_z_H = false;
                        if (++u_i_bH >= u_aai_g[u_as_a[16]].length) {
                            um_a_77(4, 38);
                            pushOrRewindToState(4);
                        } else {
                            um_a_77(8, 40);
                            pushOrRewindToState(4);
                        }
                    }
            }
        }

        if (var0 == 2) {
            um_a_185(false);
            switch (selectedEventCategory) {
                case 0:
                    int var19 = racers.length <= 6 ? racers.length : 6;
                    int[] ints = new int[4];
                    menuSprites[3].um_a_111(0, 0, ints, 0);
                    int var21 = var19;
                    var0 = ints[3] / var21;
                    int var22 = ints[2];

                    for (int var23 = 0; var23 < var21; var23++) {
                        if (var23 % 2 == 0) {
                            GameEngine.um_d_281(-2130706433);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], 45 + ints[1] + var23 * var0, var22, var0);
                        } else {
                            GameEngine.um_d_281(-1726934767);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], 45 + ints[1] + var23 * var0, var22, var0);
                        }
                    }

                    menuSprites[3].um_a_111(0, 1, ints, 0);
                    GameEngine.um_d_281(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 8 + ints[0], 45 + ints[1], ints[2], ints[3]);
                    AnimatedSprite sprite = menuSprites[3];
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_164(graphics, 0, 8, 45, 0, 0, 0);
                    label308:
                    switch (u_i_cc) {
                        case 0:
                        case 1:
                            boolean var26 = !um_a_64() && u_i_cc == 0;
                            u_aoi_c[1].um_a_71(1);
                            if (u_i_cc == 1) {
                                int var27 = u_i_cb * DeviceConfig.screenWidth / 140;
                                GameEngine.um_b_251(GameEngine.graphics, 0, 0, var27, 70);
                            }

                            sprite = u_aoi_c[1];
                            Graphics graphics2 = GameEngine.graphics;
                            String text = GameEngine.um_b_224(54);
                            var21 = DeviceConfig.screenWidth >> 1;
                            String text2 = text;
                            Graphics g = graphics2;
                            sprite.um_a_167(g, text2, var21, 48, 17, true);
                            if (u_i_cc == 1) {
                                int screenHeight2 = DeviceConfig.screenHeight;
                                int screenWidth2 = DeviceConfig.screenWidth;
                                GameEngine.um_b_251(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
                            }

                            for (int var34 = 0; var34 < var19; var34++) {
                                RaceEntity racer3;
                                if (var34 == var19 - 1 && playerRacer.racePosition >= var19) {
                                    racer3 = playerRacer;
                                    var21 = playerRacer.racePosition + 1;
                                } else {
                                    racer3 = racers[var34];
                                    var21 = var34 + 1;
                                }

                                var0 = 80 + var34 * 37;
                                int var36 = racer3.k_i_aq;
                                if (racer3.entityKind == 0 && var26) {
                                    var36 = racer3.characterType;
                                    u_aoi_c[0].um_a_71(3);
                                    sprite = u_aoi_c[0];
                                    graphics2 = GameEngine.graphics;
                                    text = String.valueOf(var21);
                                    int var37 = var0 + 4;
                                    String text3 = text;
                                    Graphics g2 = graphics2;
                                    sprite.um_a_167(g2, text3, 11, var37, 20, true);
                                } else {
                                    u_aoi_c[0].um_a_71(0);
                                    sprite = u_aoi_c[0];
                                    graphics2 = GameEngine.graphics;
                                    text = String.valueOf(var21);
                                    int var40 = var0 + 4;
                                    String text4 = text;
                                    Graphics g3 = graphics2;
                                    sprite.um_a_167(g3, text4, 11, var40, 20, true);
                                }

                                sprite = menuSprites[60];
                                int var43 = var0 + -8;
                                int var44 = var36;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite.um_a_164(graphics3, var44, 43, var43, 0, 0, 0);
                                if (u_i_ca == var34 && u_i_cc == 0 || u_i_cc == 1) {
                                    int var46 = var0 + 4;
                                    int var47 = u_i_cb;
                                    int var48 = var46;
                                    GameEngine.um_b_251(GameEngine.graphics, 88, var48, var47, 22);
                                }

                                formatTime(u_ai_x[racer3.racerId], true, true, false);
                                sprite = u_aoi_c[0];
                                graphics2 = GameEngine.graphics;
                                text = numberBuffer.toString();
                                var36 = var0 + 4;
                                String text5 = text;
                                Graphics g4 = graphics2;
                                sprite.um_a_167(g4, text5, 88, var36, 20, true);
                                int screenHeight3 = DeviceConfig.screenHeight;
                                int screenWidth3 = DeviceConfig.screenWidth;
                                GameEngine.um_b_251(GameEngine.graphics, 0, 0, screenWidth3, screenHeight3);
                                if (u_i_ca == var34) {
                                    break label308;
                                }
                            }
                            break;
                        case 2:
                        case 3:
                            boolean var53 = !um_a_64() && u_i_cc == 3;
                            u_aoi_c[1].um_a_71(1);
                            if (u_i_cc == 2) {
                                int var54 = u_i_cb * DeviceConfig.screenWidth / 140;
                                GameEngine.um_b_251(GameEngine.graphics, 0, 0, var54, 70);
                            }

                            sprite = u_aoi_c[1];
                            Graphics graphics4 = GameEngine.graphics;
                            String text6 = GameEngine.um_b_224(63);
                            var21 = DeviceConfig.screenWidth >> 1;
                            String text7 = text6;
                            Graphics g5 = graphics4;
                            sprite.um_a_167(g5, text7, var21, 48, 17, true);
                            if (u_i_cc == 2) {
                                int screenHeight4 = DeviceConfig.screenHeight;
                                int screenWidth4 = DeviceConfig.screenWidth;
                                GameEngine.um_b_251(GameEngine.graphics, 0, 0, screenWidth4, screenHeight4);
                            }

                            for (int var61 = 0; var61 < var19; var61++) {
                                RaceEntity racer4;
                                if (var61 == var19 - 1 && playerRacer.racePosition >= var19) {
                                    racer4 = playerRacer;
                                    var21 = playerRacer.racePosition + 1;
                                } else {
                                    racer4 = racers[var61];
                                    var21 = var61 + 1;
                                }

                                var0 = 80 + var61 * 37;
                                int var63 = racer4.k_i_aq;
                                if (racer4.entityKind == 0 && var53) {
                                    var63 = racer4.characterType;
                                    u_aoi_c[0].um_a_71(3);
                                    sprite = u_aoi_c[0];
                                    graphics4 = GameEngine.graphics;
                                    text6 = String.valueOf(var21);
                                    int var64 = var0 + 4;
                                    String text8 = text6;
                                    Graphics g6 = graphics4;
                                    sprite.um_a_167(g6, text8, 11, var64, 20, true);
                                } else {
                                    u_aoi_c[0].um_a_71(0);
                                    sprite = u_aoi_c[0];
                                    graphics4 = GameEngine.graphics;
                                    text6 = String.valueOf(var21);
                                    int var67 = var0 + 4;
                                    String text9 = text6;
                                    Graphics g7 = graphics4;
                                    sprite.um_a_167(g7, text9, 11, var67, 20, true);
                                }

                                sprite = menuSprites[60];
                                int var70 = var0 + -8;
                                int var71 = var63;
                                Graphics graphics5 = GameEngine.graphics;
                                sprite.um_a_164(graphics5, var71, 43, var70, 0, 0, 0);
                                if (u_i_cc == 2) {
                                    int var73 = var0 + 4;
                                    int var74 = u_i_cb;
                                    int var75 = var73;
                                    GameEngine.um_b_251(GameEngine.graphics, 88, var75, var74, 22);
                                }

                                u_ai_ag[var61] = var0;
                                u_ai_ah[var61] = var0;
                                sprite = u_aoi_c[0];
                                text6 = u_ai_U[racer4.characterType] + "";
                                int var76 = var0 + 4;
                                String text10 = text6;
                                Graphics graphics6 = GameEngine.graphics;
                                sprite.um_a_167(graphics6, text10, 158, var76, 24, true);
                                u_aoi_c[2].um_a_71(0);
                                if (u_ai_U[racer4.characterType] > 1) {
                                    sprite = u_aoi_c[2];
                                    graphics4 = GameEngine.graphics;
                                    text6 = GameEngine.um_b_224(64);
                                    int var79 = var0 + 4 + 5;
                                    String text11 = text6;
                                    Graphics g8 = graphics4;
                                    sprite.um_a_167(g8, text11, 170, var79, 20, true);
                                } else {
                                    sprite = u_aoi_c[2];
                                    graphics4 = GameEngine.graphics;
                                    text6 = GameEngine.um_b_224(65);
                                    int var82 = var0 + 4 + 5;
                                    String text12 = text6;
                                    Graphics g9 = graphics4;
                                    sprite.um_a_167(g9, text12, 170, var82, 20, true);
                                }

                                int screenHeight5 = DeviceConfig.screenHeight;
                                int screenWidth5 = DeviceConfig.screenWidth;
                                GameEngine.um_b_251(GameEngine.graphics, 0, 0, screenWidth5, screenHeight5);
                            }
                            break;
                        case 4:
                            u_aoi_c[1].um_a_71(1);
                            sprite = u_aoi_c[1];
                            Graphics graphics7 = GameEngine.graphics;
                            String text13 = GameEngine.um_b_224(63);
                            int var89 = DeviceConfig.screenWidth >> 1;
                            String text14 = text13;
                            Graphics g10 = graphics7;
                            sprite.um_a_167(g10, text14, var89, 48, 17, true);

                            for (int var92 = var19 - 1; var92 >= 0; var92--) {
                                var21 = var92 + 1;
                                RaceEntity racer5 = um_d_280(u_ai_af[var92]);
                                var0 = u_ai_ah[racer5.racePosition];
                                int var94 = racer5.k_i_aq;
                                if (racer5.entityKind == 0 && !um_a_64()) {
                                    var94 = racer5.characterType;
                                    u_aoi_c[0].um_a_71(3);
                                    sprite = u_aoi_c[0];
                                    graphics7 = GameEngine.graphics;
                                    text13 = String.valueOf(var21);
                                    int var95 = var0 + 4;
                                    String text15 = text13;
                                    Graphics g11 = graphics7;
                                    sprite.um_a_167(g11, text15, 11, var95, 20, true);
                                } else {
                                    u_aoi_c[0].um_a_71(0);
                                    sprite = u_aoi_c[0];
                                    graphics7 = GameEngine.graphics;
                                    text13 = String.valueOf(var21);
                                    int var98 = var0 + 4;
                                    String text16 = text13;
                                    Graphics g12 = graphics7;
                                    sprite.um_a_167(g12, text16, 11, var98, 20, true);
                                }

                                sprite = menuSprites[60];
                                var21 = var0 + -8;
                                int var101 = var94;
                                Graphics graphics8 = GameEngine.graphics;
                                sprite.um_a_164(graphics8, var101, 43, var21, 0, 0, 0);
                                sprite = u_aoi_c[0];
                                text13 = u_ai_U[u_ai_af[var92]] + "";
                                int var103 = var0 + 4;
                                String text17 = text13;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite.um_a_167(graphics9, text17, 158, var103, 24, true);
                                u_aoi_c[2].um_a_71(0);
                                if (u_ai_U[u_ai_af[var92]] > 1) {
                                    sprite = u_aoi_c[2];
                                    graphics7 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_224(64);
                                    int var106 = var0 + 4 + 5;
                                    String text18 = text13;
                                    Graphics g13 = graphics7;
                                    sprite.um_a_167(g13, text18, 170, var106, 20, true);
                                } else {
                                    sprite = u_aoi_c[2];
                                    graphics7 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_224(65);
                                    int var109 = var0 + 4 + 5;
                                    String text19 = text13;
                                    Graphics g14 = graphics7;
                                    sprite.um_a_167(g14, text19, 170, var109, 20, true);
                                }
                            }
                    }

                    if (um_a_64() && u_z_H) {
                        u_aoi_c[2].um_a_71(0);
                        sprite = u_aoi_c[2];
                        Graphics graphics10 = GameEngine.graphics;
                        String text20 = GameEngine.um_b_224(50);
                        int var114 = DeviceConfig.screenWidth >> 1;
                        int var115 = DeviceConfig.screenHeight - 10;
                        int var116 = var114;
                        String text21 = text20;
                        Graphics g15 = graphics10;
                        sprite.um_a_167(g15, text21, var116, var115, 3, true);
                    }

                    return;
                case 1:
                    drawTimeResult(u_ai_x[playerRacer.racerId]);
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
            um_b_229(0, -1);
            u_z_Y = true;
        }

        if (var0 == 1 && GameEngine.getJustReleasedKey() == 18) {
            um_g_313(46);
        }

        if (var0 == 2 && u_z_Y | GameEngine.hasJustResumed) {
            u_z_Y = false;
            GameEngine.graphics.setColor(0);
            GameEngine.graphics.fillRect(0, 0, screenWidth, screenHeight);
            String text = GameEngine.um_b_224(186);
            u_aoi_c[2].um_a_71(1);
            short[] shorts = u_aoi_c[2].um_a_150(text, 200);
            AnimatedSprite sprite = u_aoi_c[2];
            int var4 = u_i_cr;
            int screenCenterX2 = screenCenterX;
            short[] shorts2 = shorts;
            String text2 = text;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, text2, shorts2, screenCenterX2, var4, 0, -1, 3, -1);
        }
    }

    private static void um_I_27(int var0) throws Exception {
        if (var0 == 0) {
            showOnDisplay();
            um_b_229(-1, -1);
            GameEngine.mapKey(false, 50, 1);
            GameEngine.mapKey(false, 52, 3);
            GameEngine.mapKey(false, 54, 4);
            GameEngine.mapKey(false, 56, 2);
            GameEngine.mapKey(false, 53, 5);
            u_z_ae = false;
            saveGameData();
            InGamePromotion.um_a_148(GameEngine.um_b_224(149), 0);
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
                InGamePromotion.um_a_161(GameEngine.graphics);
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
                RaceEffects.effectPool[var6].um_a_83(32, 0, 4200, 1);
                RaceEffects.effectPool[var6].maybeOwnerId = var5;
                break;
            case 3:
                var6 = RaceEffects.findFreeEffectSlot();
                RaceEffects.effectPool[var6].um_a_83(32, 0, 4200, 1);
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
                GameEngine.um_a_142(ints, 0, ints2, 0, var3);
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

    private static void um_a_206(int[] ints, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        if (var1 < var2 && var3 <= var4 && var5 <= var6) {
            var7 = DeviceConfig.screenWidth;
            var8 = DeviceConfig.screenHeight;
            if (var2 > 0 && var1 < var8) {
                var9 = u_i_cs;
                int var10 = u_i_ct;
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
                                int[] ints2 = u_ai_w;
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
                                    GameEngine.um_a_171(GameEngine.graphics, ints3, 0, var2, var3, var4, var5, var6, true, true, 0);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static void um_a_185(boolean param0) { int var0 = param0 ? 1 : 0;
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
            u_as_r[var0] = 0;
            u_ai_v[var0] = var10;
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
            u_ai_aX[var25] = 0;
            u_ai_aO[var25] = 0;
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
                u_ai_aV[var25] = var27;
                u_ai_aW[var25] = var26;
                u_ai_aX[var25] = var28;
            }

            if (var18 >= 200) {
                if ((var21 = var24 - convertFixedPointBits(var23, DeviceConfig.fixedPointShift, 10)) < 10) {
                    var21 = 10;
                }

                int maybeCameraPresetParam2 = maybeCameraPresetParam;
                u_ai_aS[var25] = Math.abs((maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var21);
                if (var21 < 200) {
                    var21 = 200;
                }

                int maybeCameraPresetParam3 = maybeCameraPresetParam;
                u_ai_aO[var25] = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var21;
            }

            var9 = nextSegment(var9);
            var10 += segmentCurve[var9];
            var11 = segmentSlope[var9] - cameraPitch;
        }

        u_ai_aX[var0] = 0;
        u_ai_aO[var0] = 0;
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

            u_ai_aV[var0] = var33;
            u_ai_aW[var0] = var10;
            u_ai_aX[var0] = var8;
            u_ai_aO[var0] = var32;
        }

        int var34 = 0;
        int var35 = 0;
        int var36 = 0;
        var15 = u_i_ex;
        if (u_i_ex < u_ai_aW[15]) {
            var15 = u_ai_aW[15];
        }

        GameEngine.graphics.setColor(k_ai_al[5]);
        if (u_i_eA >= 0) {
            AnimatedSprite sprite = menuSprites[u_i_eA];
            var34 = var15;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, 0, 0, var34, 0, 0, 0);
        } else {
            GameEngine.graphics.fillRect(0, 0, DeviceConfig.screenWidth, var15);
        }

        if (u_i_et >= 0) {
            if ((var6 = menuSprites[u_i_et].um_a_62()) > 2) {
                if ((raceFrameCount & 2) == 0 && ++u_i_dY > var6 - 1) {
                    u_i_dY -= var6 - 1;
                }
            } else if (var6 > 1) {
                u_i_dY = 1;
            }

            boolean var39 = (raceFrameCount & 2) == 0 && var6 == 2 || var6 > 2;
            var35 = u_i_eu;
            AnimatedSprite sprite2 = menuSprites[u_i_et];
            int var41 = var15;
            var8 = u_i_ew;
            var7 = var35;
            Graphics graphics2 = GameEngine.graphics;
            sprite2.um_a_164(graphics2, var7, var8, var41, 0, 0, 0);
            if (var39) {
                sprite2 = menuSprites[u_i_et];
                var13 = var15;
                int var43 = u_i_ew;
                int var44 = u_i_dY;
                Graphics graphics3 = GameEngine.graphics;
                sprite2.um_a_164(graphics3, var44, var43, var13, 0, 0, 0);
            }

            if (u_i_ew > 0) {
                sprite2 = menuSprites[u_i_et];
                int var46 = u_i_ew - u_i_ey;
                int var47 = var15;
                int var48 = var46;
                var41 = var35;
                Graphics graphics4 = GameEngine.graphics;
                sprite2.um_a_164(graphics4, var41, var48, var47, 0, 0, 0);
                if (var39) {
                    sprite2 = menuSprites[u_i_et];
                    var46 = u_i_ew - u_i_ey;
                    int var50 = var15;
                    int var51 = var46;
                    int var52 = u_i_dY;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite2.um_a_164(graphics5, var52, var51, var50, 0, 0, 0);
                }
            } else if (u_i_ew + u_i_ey < DeviceConfig.screenWidth) {
                sprite2 = menuSprites[u_i_et];
                int var54 = u_i_ew + u_i_ey;
                int var55 = var15;
                int var56 = var54;
                int var57 = var35;
                Graphics graphics6 = GameEngine.graphics;
                sprite2.um_a_164(graphics6, var57, var56, var55, 0, 0, 0);
                if (var39) {
                    sprite2 = menuSprites[u_i_et];
                    var54 = u_i_ew + u_i_ey;
                    int var59 = var15;
                    int var60 = var54;
                    int var61 = u_i_dY;
                    Graphics graphics7 = GameEngine.graphics;
                    sprite2.um_a_164(graphics7, var61, var60, var59, 0, 0, 0);
                }
            }
        }

        if (u_image_a != null) {
            var6 = u_image_a.getWidth();
            var12 = DeviceConfig.screenWidth / var6;

            for (int var63 = 0; var63 < var12; var63++) {
                GameEngine.graphics.drawImage(u_image_a, var63 * var6, var15 - 20, 0);
            }
        }

        um_e_301(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        var36 = 1;
        int var64 = 0;
        int var65 = 0;
        int var66 = 0;
        int var67 = 0;
        int var68 = 0;
        int var69 = 0;
        int var70 = 0;
        int var71 = 0;
        int var72 = 0;
        u_i_eo = u_i_fc;
        var35 = u_i_fc;
        var34 = u_i_fe - u_i_eW;
        var4 = u_i_fa;
        var3 = var34 + var4;
        int var73 = 0;
        int var74 = 0;
        int var75 = ((u_ab_v != null) ? 1 : 0);

        for (int var76 = 14; var76 >= 0; var76--) {
            boolean var77 = false;
            boolean var78 = false;
            int var79;
            if (u_ai_aX[var76] != 0 && u_ai_aX[var76 + 1] != 0 && Math.abs(var79 = u_ai_v[var76]) < u_i_cd) {
                var36 = slotSegmentIndex[var76];
                if (((var75) != 0)) {
                    var73 = u_ab_v[var36];
                    var74 = u_ab_v[(var36 + 1) % segmentCount];
                }

                u_ai_aP[var76] = var35;
                u_ai_aQ[var76] = var34;
                u_ai_aR[var76] = var4;
                var15 = u_ai_aV[var76];
                var9 = u_ai_aW[var76];
                var10 = u_ai_aX[var76];
                var11 = u_ai_aV[var76 + 1];
                var6 = u_ai_aW[var76 + 1];
                var12 = u_ai_aX[var76 + 1];
                int var80 = segmentRoadFlags[var36] & 1;
                int var81 = segmentRoadFlags[var36] >> 1 & 1;
                if (var80 <= 0 && var81 <= 0) {
                    var14 = var15;
                    var7 = var11;
                    var15 = var10;
                    var11 = var12;
                    u_ai_aT[var76] = -roadHalfWidth;
                    u_ai_aU[var76] = roadHalfWidth;
                } else if (var80 + var81 >= laneDivisions) {
                    var14 = var15 + (var10 >> 1);
                    var7 = var11 + (var12 >> 1);
                    var15 = 0;
                    var11 = 0;
                } else {
                    int var82 = var10 / laneDivisions;
                    var13 = var12 / laneDivisions;
                    var8 = var82 * var80;
                    int var83 = var13 * var80;
                    var14 = var15 + var8;
                    var15 = var10 - (var8 + var82 * var81);
                    var7 = var11 + var83;
                    var11 = var12 - (var83 + var13 * var81);
                    u_ai_aT[var76] = -roadHalfWidth + laneWidth * var80;
                    u_ai_aU[var76] = roadHalfWidth - laneWidth * var81;
                }

                if (var80 != var66 || var81 != var67) {
                    var70 = 0;
                }

                var66 = var80;
                var67 = var81;
                if (var9 >= u_i_fd && var6 <= u_i_fc) {
                    int var84;
                    if ((var8 = slotCameraDepth[var76]) > k_i_dI) {
                        var84 = (var8 - k_i_dI << 8) / (15360 - k_i_dI);
                    } else {
                        var84 = 0;
                    }

                    if (var6 < u_i_fd) {
                        var6 = u_i_fd;
                    }

                    if (u_ai_aR[var76] > 0) {
                        var80 = (var36 & 1) == 0 ? 0 : 1;
                        var65 = getRoadPaletteValue(2, var36, var80);
                        var64 = getRoadPaletteValue(1, var36, var80);
                        var65 = blendColors(k_i_dG, var65, var84);
                        var64 = blendColors(k_i_dG, var64, var84);
                        int roadPaletteValue = getRoadPaletteValue(2, var36, 2);
                        int roadPaletteValue2 = getRoadPaletteValue(1, var36, 2);
                        roadPaletteValue = blendColors(k_i_dG, roadPaletteValue, var84);
                        roadPaletteValue2 = blendColors(k_i_dG, roadPaletteValue2, var84);
                        if ((u_ab_t[var36] & 192) == 64) {
                            var13 = u_ab_t[var36] & 15;
                            var8 = u_aai_x[var13][var36 & 1] & 16777215;
                            boolean var87 = false;
                            boolean var88 = false;
                            var10 = (var36 + 1) % segmentCount;
                            if ((u_ab_t[var10] & 192) != 64) {
                                var87 = true;
                                var88 = true;
                                var70 = 0;
                            } else if ((u_ab_r[u_ab_t[var10] & 15] & 1) == 0 && (u_ab_r[var13] & 1) != 0) {
                                var87 = true;
                                var70 = 0;
                            } else if ((u_ab_r[u_ab_t[var10] & 15] & 2) == 0 && (u_ab_r[var13] & 2) != 0) {
                                var88 = true;
                                var70 = 0;
                            }

                            if (((var12 = u_aai_x[var13][var36 & 1]) & 16777215) != 16711935) {
                                var12 = blendColors(k_i_dH, var12, var84);
                            }

                            int var89 = u_ai_aZ[var13];
                            int var90 = u_ai_aO[var76];
                            if ((var70 == 0)) {
                                var71 = 0;
                                var72 = 0;
                                byte var91 = u_ab_r[var13];
                                var80 = u_ai_aO[var76 + 1];
                                var84 = GameEngine.fixedToInt(var89 * var80);
                                if ((var91 & 1) != 0) {
                                    var68 = var7 - var84;
                                    var71 = 1;
                                }

                                if ((var91 & 2) != 0) {
                                    var69 = var7 + var11 + var84;
                                    var72 = 1;
                                }

                                var70 = 1;
                            }

                            var89 = GameEngine.fixedToInt(var89 * var90);
                            var10 = 0;
                            if (var8 != 1193046) {
                                if (((var71) != 0)) {
                                    var84 = var68;
                                    var68 = var8 = var14 - var89;
                                    int var92 = var14 + 4;
                                    int var93 = var7 + 4;
                                    int var94 = roadPaletteValue2;
                                    boolean var95 = var87;
                                    int var96 = var12;
                                    int var97 = var64;
                                    int var98 = var34;
                                    int var99 = var6;
                                    int var100 = var9;
                                    int var101 = var93;
                                    int var102 = var92;
                                    int var103 = var84;
                                    int var104 = var8;
                                    int var105 = var100;
                                    int var106;
                                    int var107;
                                    int var108;
                                    if (var103 > var104) {
                                        if (var104 < var98) {
                                            var105 = var99 + (var100 - var99) * (var98 - var103) / (var104 - var103) + 1;
                                            var104 = var98;
                                        }

                                        var105--;
                                        var106 = var104;
                                        var108 = var105;
                                        var107 = var103;
                                    } else {
                                        if (var103 < var98) {
                                            var103 = var98;
                                        }

                                        var106 = var103;
                                        var108 = var99;
                                        var107 = var104;
                                    }

                                    int var109;
                                    if ((var109 = Math.max(var102, var101)) > var98) {
                                        if (var107 > var98) {
                                            if (var95) {
                                                GameEngine.graphics.setColor(var94);
                                                int var110 = var103;
                                                fillRectClipped(0, var99, Math.max(var104, var110), u_i_fc - var99);
                                            }

                                            if (var104 > var103) {
                                                GameEngine.graphics.setColor(var96);
                                                um_b_236(var107, var105, var103, var99, var106, var105);
                                                fillRectClipped(var106, var105, var107 - var106, u_i_fc - var105);
                                            }

                                            GameEngine.graphics.setColor(var97);
                                            um_b_236(var107, var105, var103, var99, var104, var108);
                                            if (var105 != var100) {
                                                fillRectClipped(var106, var105, var107 - var106, var100 - var105);
                                            }
                                        }

                                        GameEngine.graphics.setColor(var97);
                                        if (var109 > var107) {
                                            fillRectClipped(var107, var99, var109 - var107, var100 - var99);
                                        }
                                    }

                                    var77 = true;
                                    int var111 = var7;
                                    var10 = Math.max(var14, var111);
                                }

                                if (((var72) != 0)) {
                                    var84 = var69;
                                    var69 = var8 = var14 + var15 + var89;
                                    int var112 = var14 + var15 - 4;
                                    int var113 = var7 + var11 - 4;
                                    int var114 = roadPaletteValue;
                                    boolean var115 = var88;
                                    int var116 = var12;
                                    int var117 = var65;
                                    int var118 = var3;
                                    int var119 = var10;
                                    int var120 = var6;
                                    int var121 = var9;
                                    int var122 = var113;
                                    int var123 = var112;
                                    int var124 = var84;
                                    int var125 = var8;
                                    int var126 = var121;
                                    int var127;
                                    int var128;
                                    int var129;
                                    if (var124 < var125) {
                                        if (var125 > var118) {
                                            var126 = var120 + (var121 - var120) * (var118 - var124) / (var125 - var124) + 1;
                                            var125 = var118;
                                        }

                                        var126--;
                                        var127 = var125;
                                        var128 = var124;
                                        var129 = var126;
                                    } else {
                                        if (var124 > var118) {
                                            var124 = var118;
                                        }

                                        var127 = var124;
                                        var128 = var125;
                                        var129 = var120;
                                    }

                                    int var130;
                                    if ((var130 = Math.min(var123, var122)) < var118) {
                                        if (var128 < var118) {
                                            if (var115) {
                                                GameEngine.graphics.setColor(var114);
                                                int var131 = var124;
                                                int var132 = Math.min(var125, var131);
                                                int var133 = var124;
                                                fillRectClipped(var132, var120, u_i_fa - Math.min(var125, var133), u_i_fc - var120);
                                            }

                                            if (var125 < var124) {
                                                GameEngine.graphics.setColor(var116);
                                                um_b_236(var128, var126, var124, var120, var127, var126);
                                                fillRectClipped(var128, var126, var127 - var128, u_i_fc - var126);
                                            }

                                            GameEngine.graphics.setColor(var117);
                                            um_b_236(var128, var126, var124, var120, var125, var129);
                                            if (var126 != var121) {
                                                fillRectClipped(var124, var126, var127 - var128, var121 - var126);
                                            }
                                        }

                                        GameEngine.graphics.setColor(var117);
                                        if (var130 < var128) {
                                            if (var130 < var119) {
                                                var130 = var119;
                                            }

                                            fillRectClipped(var130, var120, var128 - var130, var121 - var120);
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

                        int var134 = var74;
                        int var135 = var73;
                        int var136 = var65;
                        int var137 = var64;
                        int var138 = var3;
                        int var139 = var34;
                        int var140 = var6;
                        int var141 = var9;
                        int var142 = var11;
                        int var143 = var15;
                        int var144 = var7;
                        int var145 = var14;
                        boolean var146 = var78;
                        boolean var147 = var77;
                        boolean groundHillFalling = isGroundHillFalling(var135);
                        boolean groundHillFalling2 = isGroundHillFalling(var134);
                        var135 = (var135 & 127) << 1;
                        var134 = (var134 & 127) << 1;
                        boolean var150 = var135 != 0 && !groundHillFalling;
                        boolean var151 = var134 != 0 && !groundHillFalling2;
                        if (!var147) {
                            int var152 = Math.min(Math.max(var145, var144) + 4, var138);
                            if (var139 < var152) {
                                int var153 = var137;
                                GameEngine.graphics.setColor(var137);
                                if (!groundHillFalling && !groundHillFalling2) {
                                    fillRectClipped(var139, var140, var152 - var139, var141 - var140);
                                } else if (var135 != 0 && var145 > var139) {
                                    int var154 = var141 - GameEngine.fixedToInt(GameEngine.tan(var135) * (var145 - var139 + 4));
                                    if (var141 >= u_i_fc && var154 < u_i_fc) {
                                        int var155 = u_i_fq;
                                        GameEngine.graphics.setColor(var155);
                                        um_b_236(var139, var154, var139, var141, var145, var141);
                                    }

                                    GameEngine.graphics.setColor(var153);
                                    um_b_236(var139, var154, var145, var141, var144, var140);
                                    if (var134 != 0) {
                                        int var156;
                                        if ((var156 = var140 - GameEngine.fixedToInt(GameEngine.tan(var134) * (var144 - var139 + 4))) < var154) {
                                            um_b_236(var139, var154, var144, var140, var139, var156);
                                        }
                                    } else if (var140 < var154) {
                                        um_b_236(var139, var140, var139, var154, var144, var140);
                                    }
                                } else {
                                    fillRectClipped(var139, var140, var152 - var139, var141 - var140);
                                    if (var134 != 0) {
                                        int var157 = var140 - GameEngine.fixedToInt(GameEngine.tan(var134) * (var144 - var139 + 4));
                                        um_b_236(var139, var157, var139, var140, var144, var140);
                                    }
                                }
                            }
                        }

                        if (!var146) {
                            var145 += var143;
                            var144 += var142;
                            int var158 = Math.max(Math.min(var145, var144) - 4, var139);
                            if (var138 > var158) {
                                int var159 = var136;
                                GameEngine.graphics.setColor(var136);
                                if (!var150 && !var151) {
                                    fillRectClipped(var158, var140, var138 - var158, var141 - var140);
                                } else if (var135 != 0 && var145 < var138) {
                                    int var160 = var141 - GameEngine.fixedToInt(GameEngine.tan(var135) * (var138 - var145 + 4));
                                    GameEngine.graphics.setColor(var159);
                                    if (var141 >= u_i_fc && var160 < u_i_fc) {
                                        int var161 = u_i_fr;
                                        GameEngine.graphics.setColor(var161);
                                        um_b_236(var145, var141, var138, var141, var138, var160);
                                    }

                                    um_b_236(var145, var141, var138, var160, var144, var140);
                                    if (var134 != 0) {
                                        int var162;
                                        if (var138 > var144
                                            && (var162 = var140 - GameEngine.fixedToInt(GameEngine.tan(var134) * (var138 - var144 + 4))) < var160) {
                                            um_b_236(var144, var140, var138, var160, var138, var162);
                                        }
                                    } else if (var140 < var160) {
                                        um_b_236(var144, var140, var138, var160, var138, var140);
                                    }
                                } else {
                                    fillRectClipped(var158, var140, var138 - var158, var141 - var140);
                                    if (var134 != 0 && var138 > var144) {
                                        int var163 = var140 - GameEngine.fixedToInt(GameEngine.tan(var134) * (var138 - var144 + 4));
                                        um_b_236(var138, var163, var144, var140, var138, var140);
                                    }
                                }
                            }
                        }
                    }
                }

                if (var9 >= u_i_fc) {
                    if ((var75 != 0) && u_ab_v[var36] != 0) {
                        u_i_fq = var64;
                        u_i_fr = var65;
                    } else {
                        u_i_fq = 16711935;
                        u_i_fr = 16711935;
                    }
                }

                if (var76 + 1 < 15) {
                    var36 = slotSegmentIndex[var76 + 1];
                }

                if ((u_ab_t[var36] & 32) != 0) {
                    var70 = 0;
                }
            }
        }

        u_ai_aQ[15] = var34;
        u_ai_aR[15] = var4;

        for (int var164 = 0; var164 < racers.length; var164++) {
            projectRaceEntity(racers[var164], true);
        }

        for (int var165 = 0; var165 < itemProjectiles.length; var165++) {
            if (itemProjectiles[var165].isActive) {
                projectRaceEntity(itemProjectiles[var165], true);
            }
        }

        if (u_i_dS == 1) {
            u_i_ea = u_i_eF + 70;
            u_i_eb = (u_i_eb = u_i_eE + 167) % u_i_eI;

            while (u_i_eb < 0) {
                u_i_eb = u_i_eb + u_i_eI;
            }

            boolean var166;
            label844: {
                byte var167 = segmentRoadsideImage[playerRacer.segmentIndex << 1];
                if (k_as_j[var167] != 5 && k_as_j[var167] != 11 && k_as_j[var167] != 6) {
                    byte var168 = 0;
                    if (raceTrackIndex[var168] != 3) {
                        var166 = true;
                        break label844;
                    }
                }

                var166 = false;
            }

            u_z_X = var166;
            if (u_i_eb >= -20 && u_i_eb <= 0 + u_i_fa + 20) {
                u_i_dZ = var4 = u_i_eb - (0 + u_i_fa / 2);
            } else {
                u_i_dZ >>= 1;
                u_z_X = false;
            }
        }

        boolean var169 = false;
        if (u_i_Z > 0 && (u_i_Z = u_i_Z - frameDeltaFixed) < 0) {
            u_i_Z = 0;
        }

        u_z_a = false;
        u_i_ce = (slotCameraX[3] - slotCameraX[0]) / 10;

        for (int var170 = 12; var170 >= 0; var170--) {
            for (byte var171 = 0; var171 <= (var169 ? 16 : 0); var171 += 16) {
                var35 = var170 + var171;
                var34 = slotSegmentIndex[var35];
                um_e_301(0, 0, DeviceConfig.screenWidth, u_ai_aP[var35]);
                if ((var171 == 0 || slotSegmentIndex[var35] != slotSegmentIndex[var35 - var171]) && Math.abs(var64 = u_ai_v[var35]) < u_i_cd) {
                    for (int var172 = 0; var172 < objectSlotsPerSegment; var172++) {
                        short var173;
                        if ((var173 = u_as_b[var34 * objectSlotsPerSegment + var172]) != 0
                            && var35 <= var171 + 15
                            && (var173 & '\uf000') == 4096
                            && (var173 & 768) != 0) {
                            drawSceneryObjectIfVisible(var173, var35, 0);
                        }
                    }
                }
            }
        }

        int var174 = 1;
        u_i_eo = u_i_fc;
        int var175 = u_i_fc;
        var66 = u_i_fe - u_i_eW;
        var67 = u_i_fa;

        for (int var176 = 0; var176 < 15; var176++) {
            int var177;
            if (u_ai_aX[var176] != 0 && u_ai_aX[var176 + 1] != 0 && Math.abs(var177 = u_ai_v[var176]) < u_i_cd) {
                var69 = slotSegmentIndex[var176];
                u_ai_aP[var176] = var175;
                u_ai_aQ[var176] = var66;
                u_ai_aR[var176] = var67;
                var70 = u_ai_aV[var176];
                var71 = u_ai_aW[var176];
                var72 = u_ai_aX[var176];
                int var178 = u_ai_aV[var176 + 1];
                int var179 = u_ai_aW[var176 + 1];
                var73 = u_ai_aX[var176 + 1];
                int var180 = segmentRoadFlags[var69] & 1;
                int var181 = segmentRoadFlags[var69] >> 1 & 1;
                if (var71 >= u_i_fd && var179 <= u_i_fc) {
                    if (var71 < var179) {
                        if (var71 < var175) {
                            var175 = var71 + 1;
                        }

                        u_ai_aP[var176] = var175;
                    } else if (var71 >= var179) {
                        var174 = var71;
                        if (var71 >= u_i_eo) {
                            var174 = u_i_eo - 1;
                        } else if (var174 >= u_i_fc) {
                            var174 = u_i_fc - 1;
                        }

                        if (var179 < u_i_fd) {
                            var179 = u_i_fd;
                        }

                        if (var174 >= var179 && u_ai_aR[var176] > 0) {
                            int var182 = (var178 - var70 << 16) / (var179 - var71 - 1);
                            var8 = (var73 - var72 << 16) / (var179 - var71 - 1);
                            int var183 = (var70 << 16) + (var174 - var71) * var182;
                            int var184 = (var72 << 16) + (var174 - var71) * var8;
                            if (var180 + var181 >= laneDivisions) {
                                u_i_eo = var179;
                            } else {
                                if (segmentRoadsideImage[(var69 << 1) + 1] != 6) {
                                    Image[] images = k_aaimage_a[segmentRoadsideImage[var69 << 1]];

                                    while (var174 >= var179) {
                                        int var186 = 0;

                                        Image image;
                                        int var188;
                                        int var189;
                                        do {
                                            var188 = var74 = var184 >> 16;
                                            var74 >>= 1;
                                            var74 -= 25;
                                            if ((var74 = (var74 >> 3) + var186++) >= images.length - 1) {
                                                var74 = images.length - 1;
                                                var189 = (image = images[var74]).getWidth() << 1;
                                                break;
                                            }

                                            if (var74 < 0) {
                                                var74 = 0;
                                            }
                                        } while ((var189 = (image = images[var74]).getWidth() << 1) < var188);

                                        int var190 = var189 - var188;
                                        int var191 = var183 >> 16;
                                        int var192 = var190 >> 1;
                                        int var193 = k_as_k[var74] * var180;
                                        var191 += var193;
                                        int var194;
                                        var188 = (var194 = var188 - var193) - var181 * k_as_k[var74];
                                        int var195;
                                        if ((var195 = var191 - u_ai_aQ[var176]) < 0) {
                                            var188 += var195;
                                            var192 -= var195;
                                            var191 = u_ai_aQ[var176];
                                        }

                                        if ((var195 = u_ai_aQ[var176] + u_ai_aR[var176] - (var191 + var188)) < 0) {
                                            var188 += var195;
                                        }

                                        if (var188 > 0) {
                                            int var196 = var188;
                                            if (var192 + var196 > image.getWidth()) {
                                                var196 = image.getWidth() - var192;
                                            }

                                            if (var191 + var196 > 0) {
                                                GameEngine.graphics.setClip(var191, var174, var196, 1);
                                                GameEngine.graphics.drawImage(image, var191 - var192, var174, 0);
                                                GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                                            }

                                            if (var191 + var196 < DeviceConfig.screenWidth) {
                                                int var197 = var188 - var196;
                                                GameEngine.drawRegion(image, image.getWidth() - var197, 0, var197, 1, 2, var191 + var196, var174, 20);
                                            }
                                        }

                                        var174--;
                                        var183 -= var182;
                                        var184 -= var8;
                                    }
                                } else {
                                    GameEngine.graphics.setColor(4009287);
                                    GameEngine.graphics.fillRect(-10, var179, screenWidth + 20, var71 - var179);
                                }

                                u_i_eo = var174 + 1;
                            }
                        }
                    }
                }
            }
        }

        u_ai_aQ[15] = var66;
        u_ai_aR[15] = var67;

        for (int var198 = 12; var198 >= 0; var198--) {
            for (byte var199 = 0; var199 <= (var169 ? 16 : 0); var199 += 16) {
                var35 = var198 + var199;
                if ((var199 == 0 || slotSegmentIndex[var35] != slotSegmentIndex[var35 - var199]) && Math.abs(var65 = u_ai_v[var35]) < u_i_cd) {
                    um_e_301(0, 0, DeviceConfig.screenWidth, u_ai_aP[var35]);
                    var34 = slotSegmentIndex[var35];
                    var15 = slotCameraDepth[var35];
                    if (var34 == 0 && var15 > 200) {
                        var6 = 16777215;
                        drawStartLineRow(3, var35, var6);
                        drawStartLineRow(2, var35, var6);
                        drawStartLineRow(1, var35, var6);
                        drawStartLineRow(0, var35, var6);
                    }

                    for (int var200 = 0; var200 < objectSlotsPerSegment; var200++) {
                        short var201;
                        if ((var201 = u_as_b[var34 * objectSlotsPerSegment + var200]) != 0 && var35 <= var199 + 15) {
                            if ((var201 & '\uf000') == 20480) {
                                drawSceneryObjectIfVisible(7, var35, -2560 + ((var201 & 15) << 9));
                            } else if ((var201 & '\uf000') == 28672) {
                                drawSceneryObjectIfVisible(8, var35, -1536 + ((var201 & 15) << 9));
                            } else if ((var201 & '\uf000') != 16384 && (var201 & '\uf000') != 40960) {
                                if ((var201 & '\uf000') == 4096) {
                                    boolean var202 = (var201 & 255) == u_i_V;
                                    boolean var203 = (var201 & 2048) != 0;
                                    if ((var201 & 255) > 3 && !var202) {
                                        if ((var201 & 768) == 0) {
                                            drawSceneryObjectIfVisible(var201, var35, 0);
                                        }
                                    } else if (selectedEventCategory == 0 && var202 && var202 && u_ai_u[var34] != 1) {
                                        if (var203) {
                                            if (u_i_U > roadHalfWidth - laneWidth || u_i_U < -roadHalfWidth + laneWidth) {
                                                u_i_U = (u_i_dM = -u_i_dM) > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints = RaceEffects.projectToScreen(var35, u_i_U, 0, 0);
                                            var12 = u_i_dM > 0 ? 1 : 0;
                                            if (ints != null && movingHazardAnimator != null) {
                                                movingHazardAnimator.um_b_234(ints[0], ints[1], Math.min(ints[2], 4096), var12);
                                            }

                                            if (gameState == 42) {
                                                u_i_U = u_i_U + u_i_dM;
                                            }
                                        } else {
                                            if (u_i_T > roadHalfWidth - laneWidth || u_i_T < -roadHalfWidth + laneWidth) {
                                                u_i_T = (u_i_dL = -u_i_dL) > 0 ? -roadHalfWidth + laneWidth : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints2 = RaceEffects.projectToScreen(var35, u_i_T, 0, 0);
                                            var12 = u_i_dL > 0 ? 1 : 0;
                                            if (ints2 != null && movingHazardAnimator != null) {
                                                movingHazardAnimator.um_b_234(ints2[0], ints2[1], Math.min(ints2[2], 4096), var12);
                                            }

                                            if (gameState == 42) {
                                                u_i_T = u_i_T + u_i_dL;
                                            }
                                        }
                                    }
                                } else if ((var201 & '\uf000') == 8192) {
                                    var175 = var35;
                                    short var206 = var201;
                                    var66 = (var201 & 3840) >> 8;
                                    byte var207 = 0;
                                    if (raceVariantIndex[var207] == var66) {
                                        var67 = var206 & 255;
                                        var207 = 0;
                                        int[][] ints3 = eventExtraInts[raceTrackIndex[var207]];
                                        var207 = 0;
                                        var69 = ((var68 = ints3[raceVariantIndex[var207]][var67]) & 28672) >> 12;
                                        boolean var209 = (var68 & 256) != 0;
                                        boolean var210 = (var68 & 32768) != 0;
                                        if ((
                                                var69 == playerRacer.lap
                                                    || var210
                                                    || var69 == playerRacer.lap + 1
                                                        && playerRacer.segmentIndex + 15 >= segmentCount + slotSegmentIndex[var175]
                                            )
                                            && (var209 && u_i_dS == 2 || !var209)) {
                                            var72 = var68 & 3072;
                                            if ((var68 & 0xFF000000) == -16777216) {
                                                int var211;
                                                switch (var211 = var68 & 0xFF) {
                                                    case 1:
                                                        if (selectedEventCategory != 6 || tutorialStep == 4) {
                                                            var4 = var68;
                                                            var75 = var175;
                                                            var3 = (var4 & 983040) >> 16;
                                                            var4 = -1536 + (var3 << 9);
                                                            int[] ints4;
                                                            if ((ints4 = RaceEffects.projectToScreen(var75, var4, 0, 0)) != null
                                                                && RaceEffects.sharedAnimatorA != null
                                                                && (u_ab_c[slotSegmentIndex[var75]] & 1 << var3) == 0) {
                                                                if (u_ai_i[var3] != -99999) {
                                                                    u_ai_i[var3] = var4;
                                                                }

                                                                u_z_a = true;
                                                                RaceEffects.sharedAnimatorA.um_b_234(ints4[0], ints4[1], Math.min(ints4[2], 4096), 0);
                                                            }
                                                        }
                                                        break;
                                                    case 2:
                                                    case 10:
                                                        if (var211 == 10
                                                            ? selectedEventCategory != 6 || tutorialStep >= 8
                                                            : selectedEventCategory != 6 || tutorialStep >= 7) {
                                                            boolean var213 = var211 == 10;
                                                            var4 = var68;
                                                            var75 = var175;
                                                            var4 = (var4 & 983040) >> 16;
                                                            int var214 = -1536 + (var4 << 9);
                                                            int[] ints5;
                                                            if ((ints5 = RaceEffects.projectToScreen(var75, var214, 0, 0)) != null
                                                                && RaceEffects.sharedAnimatorB != null
                                                                && RaceEffects.sharedAlphaAnimatorB != null
                                                                && (u_ab_d[slotSegmentIndex[var75]] & 1 << var4) == 0) {
                                                                if (var213) {
                                                                    RaceEffects.sharedAlphaAnimatorB
                                                                        .um_b_234(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                } else {
                                                                    RaceEffects.sharedAnimatorB.um_b_234(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case 3:
                                                    case 11:
                                                        if (selectedEventCategory != 6) {
                                                            int var216 = laneWidth >> 1;
                                                            var73 = (var68 & 983040) >> 16;
                                                            drawBoostPad(var216 + var73 * laneWidth - roadHalfWidth, var175, var211 == 11);
                                                        }
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 9:
                                                    default:
                                                        break;
                                                    case 7:
                                                        if (selectedEventCategory != 6 || tutorialStep >= 8) {
                                                            drawSceneryObjectIfVisible(7, var175, -2560 + ((var68 & 983040) >> 16 << 9));
                                                        }
                                                        break;
                                                    case 8:
                                                        drawSceneryObjectIfVisible(8, var175, -1536 + ((var68 & 983040) >> 16 << 9));
                                                }
                                            } else if ((var68 & 0xFF) > 3) {
                                                um_h_325(var68, var175, 0, var72);
                                            }
                                        }
                                    }
                                }
                            } else if (selectedEventCategory != 6) {
                                var174 = laneWidth >> 1;
                                int var217 = var201 & 15;
                                drawBoostPad(var174 + var217 * laneWidth - roadHalfWidth, var35, (var201 & '\uf000') == 40960);
                            }
                        }
                    }

                    if (dynamicRoadObjects != null) {
                        for (byte var218 = 0; var218 < dynamicRoadObjects.length; var218 += 4) {
                            var174 = dynamicRoadObjects[var218] & 65535;
                            int var219 = dynamicRoadObjects[var218] >>> 24;
                            var13 = dynamicRoadObjects[var218] >> 16 & 0xFF;
                            int[] ints6;
                            if (var174 == var34
                                && (
                                        ints6 = RaceEffects.projectToScreen(
                                            var35, dynamicRoadObjects[var218 + 1], dynamicRoadObjects[var218 + 2], dynamicRoadObjects[var218 + 3]
                                        )
                                    )
                                    != null) {
                                switch (var219) {
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                        RaceEffects.um_a_87(var13, ints6[0], ints6[1], Math.min(ints6[2] << 1, 4096), 1);
                                        break;
                                    default:
                                        new StringBuffer().append("some added item to be draw. type:").append(var219);
                                }
                            }
                        }
                    }
                }
            }

            for (byte var221 = 0; var221 <= (var169 ? 16 : 0); var221 += 16) {
                var35 = var198 + var221;
                um_e_301(0, 0, DeviceConfig.screenWidth, u_ai_aP[var35]);
                int var222;
                if ((var221 == 0 || slotSegmentIndex[var35] != slotSegmentIndex[var35 - var221])
                    && Math.abs(var222 = u_ai_v[var35]) < u_i_cd
                    && var35 <= var221 + 15) {
                    RaceEntity[] var223 = u_aaop_a[var35];
                    short var224 = u_as_r[var35];

                    for (int var225 = 0; var225 < var224; var225++) {
                        var223[var225].um_a_63();
                    }
                }
            }
        }

        um_e_301(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        RaceEffects.um_h_319();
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

    static int um_f_304(int var0) {
        return maybeBranchTableA[2];
    }

    static int um_g_312(int var0) {
        return maybeBranchTableA[3];
    }

    static int um_h_320(int var0) {
        return maybeBranchTableB[0];
    }

    static int um_i_328(int var0) {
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
                    short var4 = u_as_r[var2];
                    RaceEntity[] var5 = u_aaop_a[var2];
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

    private static void um_e_299(int var0, int var1) {
        int var2 = var0 - u_i_eW;
        int var3 = var1 - u_i_eX;
        int var4 = var2;
        GameEngine.graphics.translate(var4, var3);
        u_i_eW = var0;
        u_i_eX = var1;
    }

    private static void um_e_301(int var0, int var1, int var2, int var3) {
        int var4 = 0 - u_i_eW;
        var1 -= u_i_eX;
        var0 = var4;
        GameEngine.um_b_251(GameEngine.graphics, var0, var1, var2, var3);
    }

    private static void fillRectClipped(int var0, int var1, int var2, int var3) {
        int var4;
        int var5 = (var4 = GameEngine.um_a_160(GameEngine.graphics)) + GameEngine.um_c_272(GameEngine.graphics);
        int var6;
        int var7 = (var6 = GameEngine.um_b_249(GameEngine.graphics)) + GameEngine.um_d_291(GameEngine.graphics);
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
            GameEngine.um_c_274(GameEngine.graphics, var0, var1, var2, var3);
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
        if (u_i_dS != 2) {
            if (playerRacer.boostTimer > 0) {
                int var0 = u_i_fa - 2;
                int var1 = u_i_fb - 2;
                int var2 = var0;
                int var3 = 1;
                int var4 = 1;
                int var5 = 1 - u_i_eW;
                var3 -= u_i_eX;
                var4 = var5;
                GameEngine.um_a_163(GameEngine.graphics, var4, var3, var2, var1);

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

                        GameEngine.um_c_268(
                            120 + GameEngine.fixedToInt(var2 * 20),
                            170 + GameEngine.fixedToInt(var1 * 20),
                            120 - u_i_ce + GameEngine.fixedToInt(var2 * var8),
                            170 + GameEngine.fixedToInt(var1 * var8)
                        );
                    }
                }

                um_e_301(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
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
        um_b_236(var8, var5, var12, var10, var13, var10);
        um_b_236(var8, var5, var13, var10, var9, var5);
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
                um_b_236(var8, var5, var12, var10, var13, var10);
                um_b_236(var8, var5, var13, var10, var9, var5);
                var8 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam2);
                var9 = screenCenterX + GameEngine.fixedToInt((var3 - (var6 >> 1)) * maybeCameraPresetParam2);
                var12 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam3);
                var13 = screenCenterX + GameEngine.fixedToInt((var3 - (var6 >> 1)) * maybeCameraPresetParam3);
                um_b_236(var8, var5, var12, var10, var13, var10);
                um_b_236(var8, var5, var13, var10, var9, var5);
            }
        }
    }

    private static void loadDriverStats() {
        if (u_aai_i == null) {
            int var0;
            u_aai_i = new int[var0 = um_h_318()][24];
            u_aaai_c = new int[var0][2][];

            try {
                GameEngine.um_a_145("/3");

                for (int var1 = 0; var1 < var0; var1++) {
                    GameEngine.um_w_385(var1);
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

        racer.um_a_87(0, 0, 0, 0, 0);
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

    static RaceEntity um_a_70(int var0) {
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
        if (u_ai_aj != null) {
            u_ai_aj = null;
        }

        u_ai_aj = new int[10];

        for (int var0 = 0; var0 < u_ai_aj.length; var0++) {
            u_ai_aj[var0] = -1;
        }

        u_ai_aj[0] = u_i_bu;
        u_i_cf = 1;

        for (int var1 = 0; var1 < racers.length - 1; var1++) {
            racers[var1].racerId = var1;

            int var2;
            do {
                var2 = u_i_bu;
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

                for (int var15 = 0; var15 < u_ai_aj.length; var15++) {
                    if (u_ai_aj[var15] == var13) {
                        var14 = true;
                        break;
                    }
                }

                if (!var14) {
                    u_ai_aj[u_i_cf] = var13;
                    u_i_cf++;
                    var4 = var13;
                } else {
                    var4 = -1;
                }

                var2 = var4;
                racers[var1].k_i_aq = var2;
            } while (racers[var1].k_i_aq == -1);

            racers[var1].spriteId = getDriverSpriteId(var2);
            racers[var1].maybeSecondarySpriteId = getDriverSecondarySpriteId(var2);
            racers[var1].driverName = GameEngine.um_b_224(getDriverNameTextId(var2));
            racers[var1].characterType = getCharacterTypeForSprite(racers[var1].spriteId);
            racers[var1].initAsAiRacer(var1);
            if (selectedEventCategory == 6) {
                racers[var1].isActive = false;
            }
        }
    }

    private static void km_ad_360() {
        playerRacer.paletteIndex = 0;
        menuSprites[playerSpriteId].um_a_71(0);
        menuSprites[playerSpriteId].um_a_81(0, 1, 127);
        playerRacer.allStarAnimFrameCount = menuSprites[playerSpriteId].um_a_66(3);
        playerRacer.allStarLoopFrames = 1;

        for (int var0 = 0; var0 < 10; var0++) {
            UCls_c.um_a_80(playerSpriteId, var0, 4);
        }

        UCls_c.um_b_232(playerSpriteId, 4, 4);

        for (int var1 = 43; var1 <= 48; var1++) {
            UCls_c.um_a_80(playerSpriteId, var1, 4);
        }

        UCls_c.um_a_80(playerSpriteId, 23, 4);
        UCls_c.um_b_232(playerSpriteId, 2, 4);
        UCls_c.um_b_232(playerSpriteId, 5, 4);
        RaceEntity.k_ok_a = menuSprites[playerSpriteId];
        RaceEntity.k_ok_b = menuSprites[49];
        RaceEntity.k_i_aa = menuSprites[playerSpriteId].um_a_66(2);
        RaceEntity.k_ok_c = menuSprites[54];
        RaceEntity.k_oo_g = new UCls_m(playerSpriteId, 2, RacerTuning.WALL_CRASH_TIME, 1, false);
        RaceEntity.k_oo_h = new UCls_m(50, 0, RacerTuning.WALL_CRASH_TIME, 1, false);
    }

    private static void km_ae_362() {
        for (int var0 = 0; var0 < racers.length; var0++) {
            int var1 = racers[var0].spriteId;
            if (racers[var0].spriteId != playerSpriteId) {
                racers[var0].paletteIndex = 0;
                racers[var0].allStarAnimFrameCount = menuSprites[var1].um_a_66(3);
                racers[var0].allStarLoopFrames = 1;
                menuSprites[racers[var0].spriteId].um_a_81(0, 1, 127);
                UCls_c.um_a_101(var1, 5, 4, true);
                UCls_c.um_a_101(var1, 2, 4, true);
            }
        }

        for (int i = 0; i < um_h_318(); i++) {
            int var3;
            if ((var3 = getDriverSpriteId(i)) != playerSpriteId) {
                unloadMenuSprite(var3);
            }
        }
    }

    private static void setupProjectileSprites() {
        for (int var0 = 0; var0 < u_ai_ai.length; var0++) {
            int var1 = menuSprites[u_ai_ai[var0]].um_a_62();

            for (int var2 = 0; var2 < var1; var2++) {
                UCls_c.um_a_80(u_ai_ai[var0], var2, 4);
            }
        }

        for (int var3 = 0; var3 < u_ai_ai.length; var3++) {
            unloadMenuSprite(u_ai_ai[var3]);
        }
    }

    private static void um_K_31() {
        requireMenuSprite(playerSpriteId);
        requireMenuSprite(49);
        requireMenuSprite(54);
        requireMenuSprite(55);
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

        for (int i = 0; i < um_h_318(); i++) {
            requireMenuSpriteWith(getDriverSpriteId(i), 1, false, false);
        }

        if (u_i_dS == 2) {
            requireMenuSprite(56);
            requireMenuSprite(57);
        }

        requireMenuSprite(58);
    }

    private static void releaseResultPicture(SoundManager var0) {
        if (var0 != null) {
            if (var0.sprite != null) {
                var0.sprite.um_a_63();
            }

            var0.sprite = null;
        }
    }

    private static void um_J_30(int var0) {
        switch (var0) {
            case 19:
                UCls_c.um_a_77(61, 22);
                prepareMenuSprite(61);
                return;
            case 20:
                prepareMenuSprite(13);
                prepareMenuSprite(11);
                if (selectedEventCategory == 6) {
                    prepareMenuSprite(12);
                    return;
                }
                break;
            case 21:
                prepareMenuSprite(49);
                return;
            case 22:
                menuSprites[31].um_a_77(0, 187);
                return;
            case 23:
                if (u_i_dS == 2) {
                    menuSprites[56].um_b_229(0, 1);
                    menuSprites[57].um_b_229(0, 1);
                    prepareMenuSprite(56);
                    prepareMenuSprite(57);
                }

                menuSprites[58].um_b_229(0, 1);
                prepareMenuSprite(58);
                return;
            case 24:
                return;
            case 25:
                AnimatedSprite sprite;
                (sprite = menuSprites[25]).um_a_80(0, 18, -1);

                for (int var2 = 0; var2 <= 17; var2++) {
                    AnimatedSprite sprite2 = menuSprites[25];
                    int var4 = var2;
                    sprite2.um_a_80(0, var4, -1);
                }

                AnimatedSprite sprite3;
                (sprite3 = menuSprites[31]).um_b_232(0, 0, -1);
            case 26:
        }
    }

    private static void um_b_254(boolean param0) { int var0 = param0 ? 1 : 0;
        switch (u_i_bc) {
            case 0:
                if (((var0) != 0)) {
                    um_c_275(false);
                } else {
                    u_aaai_e = null;
                    unloadMenuSprite(1);
                    unloadMenuSprite(2);
                    unloadMenuSprite(10);
                    unloadMenuSprite(59);

                    for (int i = 0; i < um_h_318(); i++) {
                        if ((var0 = ((getDriverSpriteId(i)))) >= 0) {
                            unloadMenuSprite(var0);
                        }

                        int var2;
                        if ((var2 = getDriverPortraitSpriteId(i)) >= 0 && i != u_i_bM) {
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
                    GameEngine.um_a_145("/7");
                    byte[] bytes = GameEngine.um_a_73(var4);
                    GameEngine.closePackStream();
                    DataInputStream in;
                    miniMapPoints = new short[(miniMapPointCount = (in = new DataInputStream(new ByteArrayInputStream(bytes))).readShort()) * 3];

                    for (int var7 = 0; var7 < miniMapPointCount; var7++) {
                        miniMapPoints[var7 * 3] = in.readShort();
                        miniMapPoints[var7 * 3 + 1] = in.readByte();
                        miniMapPoints[var7 * 3 + 2] = in.readByte();
                    }
                } catch (Exception e) {
                    new StringBuffer().append("loadMiniMap: ").append(e);
                }

                u_ai_w = AnimatedSprite.u_ai_a;
                um_y_390();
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
                    u_ai_v = new int[32];
                    slotDirX = new int[32];
                    slotDirZ = new int[32];
                    slotDirY = new int[32];
                    u_ai_aO = new int[32];
                    u_ai_aP = new int[32];
                    u_ai_aQ = new int[32];
                    u_ai_aR = new int[32];
                    u_as_r = new short[32];
                    u_aaop_a = new RaceEntity[32][10];
                    u_ai_aV = new int[32];
                    u_ai_aW = new int[32];
                    u_ai_aX = new int[32];
                    u_ai_aS = new int[32];
                    u_ai_aT = new int[32];
                    u_ai_aU = new int[32];
                    u_ai_bd = new int[4];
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
                GameEngine.um_a_145("/9");
                if (menuSprites[3] == null) {
                    menuSprites[3] = loadSpriteImpl(3, 1, 255, false, false);
                }

                if (u_i_et >= 0) {
                    um_a_119(u_i_et, false);
                }

                if (u_i_eA >= 0) {
                    um_a_119(u_i_eA, false);
                }

                if (u_i_eD >= 0) {
                    um_a_119(u_i_eD, false);
                }

                GameEngine.closePackStream();
                u_i_eK = k_ai_al[5];
                k_i_dG = k_ai_al[7];
                k_i_dH = k_ai_al[9];
                if (u_i_et < 0) {
                    u_i_ey = DeviceConfig.screenWidth << 1;
                }

                var0 = (u_i_ey);
                u_i_ez = (u_i_ey << DeviceConfig.fixedPointShift) / 360;
                if (u_i_eA >= 0) {
                    menuSprites[u_i_eA].um_a_83(0, 0, -1, -1);
                    menuSprites[u_i_eA].um_b_221();
                    u_i_eI = menuSprites[u_i_eA].um_f_304(0);
                    menuSprites[u_i_eA].um_g_312(0);
                    var0 = (u_i_eI);
                    u_i_eJ = u_i_eI << DeviceConfig.fixedPointShift;
                } else {
                    u_i_eJ = (u_i_eI = DeviceConfig.screenWidth << 1) << DeviceConfig.fixedPointShift;
                }

                if (u_i_eD >= 0) {
                    menuSprites[u_i_eD].um_a_83(0, 0, -1, -1);
                    menuSprites[u_i_eD].um_b_221();
                }

                k_aaimage_a = new Image[k_as_j.length][135];
                k_aimage_c = new Image[k_as_j.length];
                GameEngine.um_a_145("/10");
                u_i_bd = 0;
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
                k_aimage_c[u_i_bd] = loadImageFromPack(k_as_j[u_i_bd]);
                if (++u_i_bd < k_as_j.length) {
                    u_i_bc--;
                    return;
                }

                u_i_bd = 0;
                return;
            case 10:
                int var11 = u_i_bd++;
                if (k_aimage_c[var11] != null) {
                    u_i_cs = k_aimage_c[var11].getWidth();
                    u_i_ct = k_aimage_c[var11].getHeight();
                    if (k_ai_am == null || k_ai_am.length != u_i_cs * u_i_ct) {
                        k_ai_am = null;
                        k_ai_am = new int[u_i_cs * u_i_ct];
                    }

                    getImageRgb(k_aimage_c[var11], k_ai_am, 0, u_i_cs, 0, 0, u_i_cs, u_i_ct);
                    k_aimage_c[var11] = null;
                    if (DeviceConfig.useExplicitGc) {
                        System.gc();
                    }

                    var0 = 0;
                    int var12 = 0;
                    if (u_i_dS == 2) {
                        var12 = (u_i_dR - 50 << 7) / 100;
                        var0 = 1052693;
                    }

                    um_a_208(k_ai_am, k_aaimage_a[var11], 25, 1100, k_ai_al[3], k_ai_al[4], k_ai_al[2], var0, var12);
                }

                if (u_i_bd < k_as_j.length) {
                    u_i_bc--;
                    return;
                }

                u_i_bd = 0;
                return;
            case 11:
                k_as_k = new short[135];

                for (int var13 = 0; var13 < 135; var13++) {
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
                GameEngine.um_j_334();
                GameEngine.um_a_148(u_str_k, 2);
                GameEngine.closePackStream();
                if (!u_z_B || u_i_bH == 0) {
                    GameEngine.um_a_145("/3");
                    um_F_16();
                    (playerRacer = new RaceEntity(0)).k_i_aq = getDriverField(u_i_bu, 0);
                    applyDriverStats(playerRacer.k_i_aq, playerRacer);
                    playerSpriteId = getDriverSpriteId(u_i_bu);
                    playerSecondarySpriteId = getDriverSecondarySpriteId(u_i_bu);
                    playerRacer.spriteId = playerSpriteId;
                    playerRacer.maybeSecondarySpriteId = playerSecondarySpriteId;
                    playerRacer.driverName = GameEngine.um_b_224(getDriverNameTextId(u_i_bu));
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
                if (!u_z_B || u_i_bH == 0) {
                    um_G_19();
                }

                GameEngine.closePackStream();
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 14:
                GameEngine.um_j_334();
                GameEngine.um_a_148(u_str_k, 3);
                GameEngine.closePackStream();
                return;
            case 15:
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 16:
                um_K_31();
                GameEngine.um_a_145("/9");
                return;
            case 17:
                while (u_i_bd < 62 && !u_az_a[u_i_bd]) {
                    u_i_bd++;
                    u_i_bg++;
                }

                if (u_i_bd < 62) {
                    boolean var15 = false;
                    if (u_i_bd == 29) {
                        var15 = true;
                    }

                    um_a_119(u_i_bd, var15);
                    u_az_a[u_i_bd] = false;
                    u_i_bd++;
                    u_i_bc--;
                    return;
                }

                u_i_bd = 0;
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
                um_J_30(u_i_bc);
                return;
            case 27:
                u_oi_a = menuSprites[61];
                RaceEffects.km_a_87();
                RaceEntity.u_om_a = new UCls_m(false);
                byte var16 = 0;
                um_W_58(raceTrackIndex[var16]);
                KCls_v.um_b_232(24, 0, 2);
                unloadMenuSprite(24);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                menuSprites[29].paletteCount = 1;
                KCls_v.um_b_232(29, 0, 6);
                KCls_v.um_b_232(29, 3, 2);
                UCls_c.um_b_232(29, 1, 6);
                KCls_v.um_b_232(29, 2, 2);
                KCls_v.um_b_232(26, 0, 6);
                unloadMenuSprite(26);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                KCls_v.um_b_232(30, 7, 6);
                KCls_v.um_b_232(30, 3, 6);
                UCls_c.um_b_232(30, 6, 6);
                KCls_v.um_a_80(30, 19, 6);
                UCls_c.um_b_232(30, 0, 6);
                UCls_c.um_b_232(30, 1, 6);
                UCls_c.um_b_232(30, 8, 6);
                UCls_c.um_b_232(30, 2, 6);
                unloadMenuSprite(30);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                UCls_c.um_b_232(55, 0, 4);
                unloadMenuSprite(55);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                KCls_v.um_b_232(31, 0, 2);
                UCls_c.um_b_232(31, 1, 6);
                unloadMenuSprite(31);
                UCls_c.um_b_232(27, 0, 6);
                unloadMenuSprite(27);
                KCls_v.um_b_232(32, 0, 2);
                unloadMenuSprite(32);
                UCls_c.um_b_232(53, 0, 6);
                UCls_c.um_b_232(53, 1, 6);
                UCls_c.um_b_232(53, 2, 6);
                unloadMenuSprite(53);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                UCls_c.um_a_77(28, 0);
                UCls_c.um_a_77(28, 1);
                UCls_c.um_a_77(28, 2);
                unloadMenuSprite(28);
                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                for (int var17 = 0; var17 < racers.length; var17++) {
                    racers[var17].u_om_b = new UCls_m(false);
                    racers[var17].u_ob_a = new AlphaSpriteAnimator(false);
                    racers[var17].u_om_e = new UCls_m(false);
                    racers[var17].u_om_d = new UCls_m(false);
                    racers[var17].u_om_c = new UCls_m(false);
                    racers[var17].u_ob_b = new AlphaSpriteAnimator(false);
                    racers[var17].u_om_f = new UCls_m(false);
                }

                KCls_v.um_a_80(25, 21, 4);
                return;
            case 28:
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
                u_i_bd = 0;
                GameEngine.um_a_145("/12");
                return;
            case 32:
                um_ah_218();
                return;
            case 33:
                prepareRaceSprites();
                return;
            case 34:
                for (int var18 = 0; var18 < 92; var18++) {
                    int var19 = var18;
                    u_aoi_b[var19] = null;
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 35:
                byte var20 = 0;
                switch (raceTrackSlot[var20]) {
                    case 0:
                        u_i_aD = 0;
                        return;
                    case 1:
                        u_i_aD = 1;
                        return;
                    case 2:
                    case 4:
                        u_i_aD = 2;
                        return;
                    case 3:
                    case 5:
                        u_i_aD = 3;
                    default:
                        return;
                }
            case 36:
                return;
            case 37:
                return;
            case 38:
                GameEngine.atan2(100, 0);
                u_i_Z = 0;
                if (u_i_dS == 2) {
                    um_af_216();
                    return;
                }
                break;
            case 39:
                isRaceLoaded = false;
        }
    }

    private static void um_c_275(boolean var0) {
        if (var0) {
            slotSegmentIndex = null;
            slotCameraX = null;
            slotCameraDepth = null;
            maybeSlotCameraY = null;
            u_ai_v = null;
            slotDirX = null;
            slotDirZ = null;
            slotDirY = null;
            u_ai_aO = null;
            u_ai_aP = null;
            u_ai_aQ = null;
            u_ai_aR = null;
            u_as_r = null;
            u_aaop_a = null;
            u_ai_aV = null;
            u_ai_aW = null;
            u_ai_aX = null;
            u_ai_aS = null;
            u_ai_aT = null;
            u_ai_aU = null;
            u_ai_bd = null;
            miniMapPoints = null;
        }

        u_oi_a = null;
        RaceEntity.k_ok_b = null;
        RaceEntity.k_ok_a = null;
        RaceEntity.u_om_a = null;
        RaceEntity.k_ok_c = null;
        RaceEntity.k_oo_g = null;
        RaceEntity.k_oo_h = null;
        unloadMenuSprite(playerSpriteId);
        unloadMenuSprite(49);
        unloadMenuSprite(54);
        unloadMenuSprite(53);
        unloadMenuSprite(55);
        unloadMenuSprite(30);
        unloadMenuSprite(31);
        unloadMenuSprite(32);
        unloadMenuSprite(13);
        unloadMenuSprite(61);
        UCls_c.um_b_229(61, 22);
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
        releaseResultPicture(u_ot_a);
        releaseResultPicture(null);
        UCls_c.um_b_229(50, 0);
        UCls_c.um_b_229(50, 1);
        UCls_c.um_b_229(50, 2);
        UCls_c.um_b_229(50, 3);
        UCls_c.um_b_229(50, 4);
        UCls_c.um_b_229(50, 5);
        UCls_c.um_c_264(50, 0);
        RaceEffects.releaseEffects();
        if (u_i_W >= 0) {
            UCls_c.um_c_264(24, u_i_W);
        }

        UCls_c.um_c_264(55, 0);
        UCls_c.um_c_264(30, 0);
        if (u_az_c != null) {
            for (int var2 = 0; var2 < 92; var2++) {
                if (u_az_c[var2 << 2]) {
                    u_az_c[var2 << 2] = false;
                    if (u_az_c[(var2 << 2) + 1]) {
                        u_az_c[(var2 << 2) + 1] = false;
                        UCls_c.um_b_239(var2, 0, true);
                    } else {
                        u_az_c[(var2 << 2) + 1] = false;
                        UCls_c.um_a_106(var2, 0, true);
                    }
                }
            }
        }

        if (playerRacer != null) {
            for (int var3 = 0; var3 < 10; var3++) {
                UCls_c.um_b_229(playerSpriteId, var3);
            }

            for (int var4 = 43; var4 <= 48; var4++) {
                UCls_c.um_b_229(playerSpriteId, var4);
            }

            UCls_c.um_b_229(playerSpriteId, 23);
            UCls_c.um_c_264(playerSpriteId, 2);
            UCls_c.um_c_264(playerSpriteId, 5);
        }

        if (racers != null) {
            for (int var5 = 0; var5 < racers.length - 1; var5++) {
                if (racers[var5] != null) {
                    int var6 = racers[var5].spriteId;
                    UCls_c.um_b_229(racers[var5].spriteId, 5);
                    UCls_c.um_b_229(var6, 2);
                    UCls_c.um_b_229(var6, 13);
                    UCls_c.um_b_229(var6, 16);
                }
            }
        }

        KCls_v.um_b_229(24, 0);
        KCls_v.um_b_229(29, 0);
        KCls_v.um_b_229(29, 3);
        UCls_c.um_c_264(29, 1);
        KCls_v.um_b_229(29, 2);
        KCls_v.um_b_229(26, 0);
        KCls_v.um_b_229(30, 7);
        KCls_v.um_b_229(30, 3);
        UCls_c.um_c_264(30, 6);
        KCls_v.um_a_77(30, 19);
        UCls_c.um_c_264(30, 0);
        UCls_c.um_c_264(30, 1);
        UCls_c.um_c_264(30, 8);
        UCls_c.um_c_264(30, 2);
        UCls_c.um_c_264(55, 0);
        KCls_v.um_b_229(31, 0);
        UCls_c.um_c_264(31, 1);
        UCls_c.um_c_264(27, 0);
        KCls_v.um_b_229(32, 0);
        UCls_c.um_c_264(53, 0);
        UCls_c.um_c_264(53, 1);
        UCls_c.um_c_264(53, 2);
        UCls_c.um_b_229(28, 0);
        UCls_c.um_b_229(28, 1);
        UCls_c.um_b_229(28, 2);
        KCls_v.um_a_77(25, 21);
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }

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

        if (u_i_et >= 0) {
            unloadMenuSprite(u_i_et);
        }

        if (u_i_eA >= 0) {
            unloadMenuSprite(u_i_eA);
        }

        if (u_i_eD >= 0) {
            unloadMenuSprite(u_i_eD);
        }

        k_ai_al = null;
        k_as_j = null;
        u_ai_aY = null;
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

        u_ai_aZ = null;
        u_ab_r = null;
        if (u_aai_x != null) {
            for (int var12 = 0; var12 < u_aai_x.length; var12++) {
                u_aai_x[var12] = null;
            }

            u_aai_x = null;
        }

        u_ai_ba = null;
        u_ab_s = null;
        u_as_s = null;
        u_ai_bg = null;
        segmentCurve = null;
        segmentSlope = null;
        segmentRoadFlags = null;
        maybeTrackShortGroups = null;
        trackLongTableA = null;
        trackLongPairTable = null;
        u_ai_bb = null;
        u_ai_bc = null;
        u_ab_b = null;
        u_ab_v = null;
        segmentRoadsideImage = null;
        u_as_b = null;
        u_ab_t = null;
        u_ab_u = null;
        if (introCameraPaths != null) {
            for (int var13 = 0; var13 < introCameraPaths.length; var13++) {
                introCameraPaths[var13] = null;
            }

            introCameraPaths = null;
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

        miniMapPoints = null;
        miniMapPointCount = 0;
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

        um_X_59();
        if (DeviceConfig.useExplicitGc) {
            System.gc();
        }
    }

    private static Image loadImageFromPack(int var0) {
        if (var0 < 0) {
            return null;
        }

        byte[] bytes;
        Image image = Image.createImage(bytes = GameEngine.um_a_73(var0), 0, bytes.length);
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
        switch (u_i_bc) {
            case 0:
                um_c_275(true);
                GameEngine.mapKey(false, 50, 8);
                GameEngine.mapKey(false, 52, 10);
                GameEngine.mapKey(false, 54, 12);
                GameEngine.mapKey(false, 56, 14);
                GameEngine.mapKey(false, 53, 11);
                um_y_390();
                return;
            case 1:
                GameEngine.um_a_148(u_str_k, 2);
                GameEngine.um_a_145("/6");
                GameEngine.um_w_385(0);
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
                GameEngine.um_a_145("/14");

                for (int var47 = 0; var47 < u_as_f.length / 8; var47++) {
                    var0 = var47;
                    short var48;
                    if ((var48 = u_as_f[(var0 << 3) + 1]) != -1) {
                        GameEngine.um_w_385(var48);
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
                            if (eventShortLists == null) {
                                eventShortLists = new short[6][][];
                            }

                            if (eventShortLists[var12] == null) {
                                eventShortLists[var12] = new short[var0][];
                            }

                            if ((var0 = readSignedShort()) > 0) {
                                eventShortLists[var12][var18] = new short[var0];

                                for (int var58 = 0; var58 < var0; var58++) {
                                    eventShortLists[var12][var18][var58] = (short)readSignedShort();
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
                            um_o_360();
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
                            um_n_357();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }

                for (int var70 = 0; var70 < u_as_f.length / 8; var70++) {
                    var0 = um_E_14(var70);
                    var39 = GameEngine.fixedDivide(u_i_dX, u_i_dT);
                    GameEngine.um_a_145("/13");
                    GameEngine.um_w_385(var0);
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
                GameEngine.um_a_145("/10");
                u_aimage_b[3] = loadImageFromPack(3);
                GameEngine.closePackStream();
                return;
            case 3:
                if (u_i_bi == 5) {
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

                for (int i = 0; i < um_h_318(); i++) {
                    requireMenuSpriteWith(getDriverSpriteId(i), 1, false, false);
                    requireMenuSpriteWith(getDriverPortraitSpriteId(i), 1, false, false);
                }

                u_i_bd = 0;
                GameEngine.um_a_145("/9");
                return;
            case 4:
                while (u_i_bd < 62 && !u_az_a[u_i_bd]) {
                    u_i_bd++;
                    u_i_bg++;
                }

                if (u_i_bd < 62) {
                    um_a_119(u_i_bd, false);
                    u_i_bd++;
                    u_i_bc--;
                    return;
                }

                u_i_bd = 0;
                return;
            case 5:
                GameEngine.closePackStream();
                u_i_bd = 0;
                return;
            case 6:
                while (u_i_bd < 62 && !u_az_a[u_i_bd]) {
                    u_i_bd++;
                    u_i_bg++;
                }

                if (u_i_bd >= 62) {
                    u_i_bd = 0;
                    return;
                }

                int var73 = u_i_bd;
                if (u_i_bd >= 0) {
                    AnimatedSprite sprite = menuSprites[var73];
                    int var75;
                    boolean var76 = ((var75 = u_ai_bf[var73]) & 65536) != 0;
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
                        sprite.um_b_221();
                    }
                }

                u_az_a[u_i_bd] = false;
                u_i_bd++;
                u_i_bc--;
                return;
            case 7:
                int[] ints = AnimatedSprite.um_a_126(4, (int[])menuSprites[9].um_a_67(0));
                menuSprites[9].um_a_125(1, ints);
                menuSprites[9].paletteCount++;
                um_k_343(9);
                menuSprites[10].um_a_127(4, (int[])menuSprites[10].um_a_67(0), 1);
                um_k_343(10);

                for (int i2 = 0; i2 < um_h_318(); i2++) {
                    int var81;
                    if ((var81 = getDriverPortraitSpriteId(i2)) >= 0) {
                        int[] ints2 = AnimatedSprite.um_a_126(4, (int[])menuSprites[var81].um_a_67(0));
                        menuSprites[var81].um_a_125(1, ints2);
                        menuSprites[var81].paletteCount++;
                        um_k_343(var81);
                    }
                }
                break;
            case 8:
                for (int i3 = 0; i3 < um_h_318(); i3++) {
                    int var84;
                    if ((var84 = getDriverSpriteId(i3)) >= 0) {
                        unloadMenuSprite(var84);
                    }
                }
                break;
            case 9:
                return;
            case 10:
                GameEngine.um_a_145("/4");
                return;
            case 11:
                if (u_aoi_c[2] == null) {
                    u_aoi_c[2] = loadSpriteImpl(2, 15, 255, true, true);
                }

                if (u_aoi_c[1] == null) {
                    u_aoi_c[1] = loadSpriteImpl(1, 15, 255, true, true);
                    return;
                }
                break;
            case 12:
                short[] shorts = (short[])GameEngine.um_a_67(5);
                u_aoi_c[2].um_a_209(shorts);
                shorts = (short[])GameEngine.um_a_67(4);
                u_aoi_c[1].um_a_209(shorts);
                return;
            case 13:
                GameEngine.closePackStream();
                return;
            case 14:
                if (u_z_K) {
                    return;
                }

                GameEngine.um_a_145("/8");
                return;
            case 15:
                if (u_z_K) {
                    return;
                }

                if (!u_z_J && u_oy_a == null) {
                    u_oy_a = new SimpleAudioPlayer(23, false);
                }

                for (int var86 = 0; var86 < 23; var86++) {
                    byte[] bytes5;
                    if ((bytes5 = GameEngine.um_a_73(var86)).length > 0) {
                        u_az_b[var86] = true;
                        if (u_z_J) {
                            SoundManager.um_a_197(bytes5, GameEngine.u_i_aS, var86, false);
                        } else {
                            SimpleAudioPlayer.setSoundData(var86, bytes5, SimpleAudioPlayer.formatForId(var86));
                        }
                    } else {
                        u_az_b[var86] = false;
                    }
                }

                if (DeviceConfig.useExplicitGc) {
                    System.gc();
                }

                return;
            case 16:
                if (u_z_K) {
                    return;
                }

                u_z_K = true;
                GameEngine.closePackStream();
                break;
            case 17:
                InGamePromotion.um_a_176(GloftSORA.instance, GameEngine.u_ol_a, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                (u_ai_bi = new int[24])[0] = 0;
                u_ai_bi[1] = 21;
                u_ai_bi[2] = 32;
                u_ai_bi[3] = 23;
                u_ai_bi[4] = 24;
                u_ai_bi[5] = 25;
                u_ai_bi[16] = 0;
                u_ai_bi[18] = 25;
                u_ai_bi[19] = 26;
                u_ai_bi[10] = 23;
                u_ai_bi[12] = 24;
                u_ai_bi[11] = 25;
                return;
        }
    }

    private static int um_h_318() {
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
        if (u_ai_i == null) {
            u_ai_i = new int[10];
        }

        u_i_fp = GameEngine.FIXED_ONE;
        GameEngine.um_a_145("/13");
        GameEngine.um_w_385(var0);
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
        u_i_as = GameEngine.readShortLE();
        laneDivisions = (byte)(((byte)GameEngine.readByte() & 240) >> 4);
        laneWidth = (roadHalfWidth << 1) / laneDivisions;
        readRgbColor();
        readRgbColor();
        k_ai_al[11] = readRgbColor();
        k_ai_al[12] = readRgbColor();
        if ((u_i_eL = GameEngine.readByte() & 0xFF) != 0) {
            for (int var3 = 0; var3 < u_i_eL; var3++) {
                GameEngine.skipPackBytes(4);
            }
        }

        u_i_fj = GameEngine.readByte() & 0xFF;
        u_i_fk = GameEngine.readByte() & 0xFF;
        u_i_fl = GameEngine.readByte() & 0xFF;
        u_i_fm = GameEngine.readByte() & 0xFF;
        u_i_fn = GameEngine.readByte() & 0xFF;
        weatherIntensity = GameEngine.randomRange(u_i_fm, u_i_fn);
        u_i_fo = u_i_fo + GameEngine.randomRange(2, 5);
        int var4;
        if ((var4 = GameEngine.randomRange(0, 100)) < u_i_fj) {
            u_i_dS = 2;
        } else if (var4 < u_i_fj + u_i_fl) {
            u_i_dS = 3;
        } else if (var4 < u_i_fk) {
            u_i_dS = 0;
        } else {
            u_i_dS = 1;
        }

        u_i_dR = GameEngine.randomRange(50, 150);
        if (var0 == 3 || var0 == 5) {
            u_i_dS = 0;
        }

        if (var0 == 0) {
            u_i_dS = 1;
        }

        k_ai_al[13] = GameEngine.readByte() & 0xFF;
        if ((u_i_ep = GameEngine.readShortLE()) > 0) {
            u_ai_aY = new int[u_i_ep];
            u_aaas_b = new short[u_i_ep][][];
            u_aas_f = new short[u_i_ep][];

            for (int var5 = 0; var5 < u_i_ep; var5++) {
                if ((var1 = GameEngine.readByte() & 0xFF) > 0) {
                    u_aas_f[var5] = new short[var1 << 1];

                    for (int var6 = 0; var6 < u_aas_f[var5].length; var6++) {
                        u_aas_f[var5][var6] = (short)GameEngine.readShortLE();
                    }
                }

                u_ai_aY[var5] = GameEngine.readByte() & 0xFF;
                u_aaas_b[var5] = new short[u_ai_aY[var5]][];
                int var7 = 0;

                for (int var8 = 0; var8 < u_ai_aY[var5]; var8++) {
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

        if ((u_i_eq = GameEngine.readShortLE()) > 0) {
            u_ai_aZ = new int[u_i_eq];
            u_ab_r = new byte[u_i_eq];
            u_aai_x = new int[u_i_eq][2];

            for (int var12 = 0; var12 < u_i_eq; var12++) {
                u_ai_aZ[var12] = GameEngine.readShortLE();
                u_ab_r[var12] = (byte)GameEngine.readByte();

                for (int var13 = 0; var13 < 2; var13++) {
                    u_aai_x[var12][var13] = readRgbColor();
                }
            }
        }

        if ((u_i_er = GameEngine.readByte() & 0xFF) > 0) {
            u_ai_ba = new int[u_i_er * 13];

            for (int var14 = 0; var14 < u_i_er; var14++) {
                u_ai_ba[var14 * 13] = readRgbColor();
                u_ai_ba[var14 * 13 + 1] = readRgbColor();
                u_ai_ba[var14 * 13 + 2] = readRgbColor();
                u_ai_ba[var14 * 13 + 5] = GameEngine.readByte() & 0xFF;
                u_ai_ba[var14 * 13 + 6] = GameEngine.readByte() & 0xFF;
                u_ai_ba[var14 * 13 + 7] = GameEngine.readShortLE();
                u_ai_ba[var14 * 13 + 8] = GameEngine.readByte() & 0xFF;
                u_ai_ba[var14 * 13 + 9] = GameEngine.readByte() & 0xFF;
                u_ai_ba[var14 * 13 + 10] = GameEngine.readByte() & 0xFF;
                u_ai_ba[var14 * 13 + 11] = GameEngine.readByte() & 0xFF;
                u_ai_ba[var14 * 13 + 12] = GameEngine.readByte() & 0xFF;
            }
        }

        if ((u_i_es = GameEngine.readShortLE()) > 0) {
            u_ab_s = new byte[u_i_es];
            u_as_s = new short[u_i_es];

            for (int var15 = 0; var15 < u_i_es; var15++) {
                u_ab_s[var15] = (byte)GameEngine.readByte();
                u_as_s[var15] = (short)GameEngine.readShortLE();
            }
        }

        segmentCount = GameEngine.readShortLE();
        objectSlotsPerSegment = GameEngine.readByte() & 0xFF;
        u_i_eA = k_ai_al[0] = readSignedByte();
        u_i_eB = 0;
        u_i_eF = readSignedShort();
        u_i_eC = 0;
        u_i_eD = -1;
        switch (var0) {
            case 0:
            case 1:
            case 4:
                u_i_eA = 22;
                break;
            case 2:
            case 3:
            default:
                u_i_eA = -1;
        }

        u_ai_bg = new int[3];

        for (int var16 = 0; var16 < u_ai_bg.length; var16++) {
            u_ai_bg[var16] = milliToFixed((GameEngine.readByte() & 0xFF) * 1000);
        }

        segmentCurve = new int[segmentCount];
        segmentSlope = new int[segmentCount];
        segmentRoadFlags = new byte[segmentCount];

        for (int var17 = 0; var17 < segmentCount; var17++) {
            if ((var0 = GameEngine.readByte()) > 127) {
                var0 -= 256;
            }

            segmentCurve[var17] = var0 * GameEngine.ANGLE_FULL_CIRCLE / 360;
            if ((var0 = (var1 = GameEngine.readShortLE()) >> 7 & 31) > 15) {
                var0 -= 32;
            }

            segmentSlope[var17] = GameEngine.fixedToInt(var0 * GameEngine.ANGLE_FULL_CIRCLE / 360 * u_i_fp);
            var0 = var1 & 127;
            segmentRoadFlags[var17] = (byte)var0;
        }

        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readShortLE();
        GameEngine.readByte();
        if ((var0 = readSignedShort()) > 0) {
            maybeTrackShortGroups = new short[var0];

            for (int i = 0; i < var0; maybeTrackShortGroups[i++] = (short)readSignedShort()) {
                maybeTrackShortGroups[i++] = (short)readSignedShort();
                maybeTrackShortGroups[i++] = (short)readSignedShort();
                maybeTrackShortGroups[i++] = (short)readSignedShort();
                maybeTrackShortGroups[i++] = (short)readSignedShort();
                maybeTrackShortGroups[i++] = (short)readSignedShort();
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

        u_ai_bb = new int[segmentCount];
        u_ai_bc = new int[segmentCount];

        for (int var21 = 0; var21 < segmentCount; var21++) {
            u_ai_bb[var21] = GameEngine.readByte() & 0xFF;
            u_ai_bc[var21] = GameEngine.readByte() & 0xFF;
        }

        u_i_ax = GameEngine.readShortLE();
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
        u_ai_u = new int[segmentCount];
        u_ab_t = new byte[segmentCount];

        for (int var27 = 0; var27 < segmentCount; var27++) {
            u_ab_t[var27] = (byte)GameEngine.readByte();
        }

        u_ab_u = new byte[segmentCount];

        for (int var28 = 0; var28 < segmentCount; var28++) {
            u_ab_u[var28] = (byte)GameEngine.readByte();
        }

        if ((var0 = GameEngine.readByte() & 0xFF) > 0) {
            introCameraPaths = new short[var0][];

            for (int var29 = 0; var29 < var0; var29++) {
                introCameraPaths[var29] = new short[(GameEngine.readByte() & 0xFF) << 2];

                for (int var30 = 0; var30 < introCameraPaths[var29].length; var30++) {
                    introCameraPaths[var29][var30] = (short)readSignedShort();
                }
            }
        }

        if ((var1 = GameEngine.readShortLE()) > 0) {
            if (isTutorialRace) {
                u_as_t = new short[var1 * 3];

                for (int var31 = 0; var31 < var1; var31++) {
                    var0 = var31 * 3;
                    u_as_t[var0] = (short)GameEngine.readShortLE();
                    u_as_t[var0 + 1] = (short)(GameEngine.readByte() & 0xFF);
                    u_as_t[var0 + 2] = (short)(GameEngine.readByte() & 0xFF);
                }
            } else {
                GameEngine.skipPackBytes(var1 << 2);
            }
        } else {
            isTutorialRace = false;
        }

        u_i_et = readSignedByte();
        u_i_eu = GameEngine.readByte() & 0xFF;
        u_i_ex = u_i_ev = readSignedShort();
        if ((var1 = readSignedShort()) > 0) {
            maybeBranchTableA = new int[var1 << 2];

            for (byte var32 = 0; var32 < var1; var32 += 4) {
                maybeBranchTableA[var32] = readSignedShort();
                maybeBranchTableA[var32 + 1] = readSignedShort();
                maybeBranchTableA[var32 + 2] = readSignedShort();
                maybeBranchTableA[var32 + 3] = readSignedShort();
            }
        }

        if ((var1 = readSignedShort()) > 0) {
            maybeBranchTableB = new int[var1 << 2];

            for (byte var33 = 0; var33 < var1; var33 += 4) {
                maybeBranchTableB[var33] = readSignedShort();
                maybeBranchTableB[var33 + 1] = readSignedShort();
                maybeBranchTableB[var33 + 2] = readSignedShort();
                maybeBranchTableB[var33 + 3] = readSignedShort();
            }
        }

        GameEngine.closePackStream();
    }

    public static int um_j_335(int var0) {
        int var1;
        return ((var1 = segmentSlope[var0]) << DeviceConfig.fixedPointShift) / u_i_fp;
    }

    private static void um_a_208(int[] ints, Image[] images, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        int var9 = 25;
        int var10 = 0;

        while (var9 <= 1100) {
            int var11 = 0;
            if (var9 >= var5) {
                var11 = -((var9 - var5 << 7) / (1100 - var5));
            } else if (var9 <= var4) {
                var11 = (var9 - var4 << 6) / (25 - var4);
            }

            var3 = (var3 = 256000 / var9) * (u_i_ct - 1) / var6 % u_i_ct;
            int var12 = var11;
            int var13 = var8;
            int var14 = var7;
            boolean var15 = true;
            int var16 = var3;
            int var17 = var9;
            int[] ints2 = u_ai_w;
            int[] ints3 = ints;
            int var20 = (u_i_cs << 8) / var17;

            for (int var21 = 0; var21 < 1; var21++) {
                int var22 = var16 + var21;

                while (var22 >= u_i_ct) {
                    var22 -= u_i_ct;
                }

                var22 = u_i_cs * var22 << 8;
                int var23 = var21 * var17;

                for (int var24 = 0; var24 < var17; var24++) {
                    int var25 = ints3[var22 >> 8];
                    if (((var22 >> 8) + 1) % u_i_cs != 0) {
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

            images[var10++] = Image.createRGBImage(u_ai_w, var9, 1, false);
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
        um_f_308(var0, -1);
    }

    private static void um_f_308(int var0, int var1) {
        u_i_cu = var0;
        u_i_cv = var1;
    }

    private static void drawPopupHeadline(int var0, int var1) {
        if (u_i_cu >= 0) {
            int[] ints = new int[4];
            menuSprites[3].um_a_111(u_i_cw, 1, ints, 0);
            u_aoi_c[2].um_a_71(1);
            AnimatedSprite sprite = u_aoi_c[2];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_224(u_i_cu);
            int var6 = var0 + ints[0];
            int var7 = var1 + ints[1];
            int var8 = var6;
            String text2 = text;
            Graphics g = graphics;
            sprite.um_a_167(g, text2, var8, var7, 17, true);
        }
    }

    private static void drawPopupFrame(int var0, int var1) {
        int[] ints = new int[4];
        menuSprites[3].um_a_111(u_i_cw, 0, ints, 0);
        AnimatedSprite sprite = menuSprites[3];
        int var4 = u_i_cw;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_164(graphics, var4, var0, var1, 0, 0, 0);
        GameEngine.um_d_281(Integer.MIN_VALUE);
        GameEngine.fillRectTranslucent(GameEngine.graphics, var0 + ints[0], var1 + ints[1], ints[2], ints[3]);
    }

    private static void drawPopup(int var0, int var1, int var2) {
        drawPopupFrame(var1, var2);
        drawPopupHeadline(var1, var2);
        boolean var3 = u_ai_ak == u_ai_I || u_ai_ak == u_ai_J;
        int[] ints = new int[4];
        menuSprites[3].um_a_111(u_i_cw, 0, ints, 0);
        int length = u_ai_ak.length;
        int var6 = ints[3] / length;
        int var7 = ints[2];
        int var8 = var1;
        var1 += ints[0];
        var2 += ints[1];
        menuSprites[3].um_a_111(u_i_cw, 1, ints, 0);

        for (int var9 = 0; var9 < length; var9++) {
            u_aoi_c[0].um_a_71(1);
            if (var9 == var0) {
                if (!var3) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var2 + var9 * var6 + (var6 >> 1) + 1, var7 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var7 / 2, var2 + var9 * var6 + (var6 >> 1) + 1, var7 / 2, 6, -16777216, 16711680, 4);
                }

                u_aoi_c[0].um_a_71(2);
                if (var3) {
                    AnimatedSprite sprite = menuSprites[6];
                    int var11 = var1 + 25;
                    int var12 = var2 + var9 * var6 + 15;
                    int var13 = var11;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_165(graphics, 1, 0, var13, var12, 0, 0, 0);
                }
            }

            if (gameState == 33) {
                String text = "";
                if (u_ai_ak.length == 5 && var9 == 1) {
                    text = GameEngine.um_b_224(u_z_r ? 57 : 58);
                } else if (u_ai_ak.length == 6 && var9 == 2) {
                    text = GameEngine.um_b_224(u_z_r ? 57 : 58);
                }

                AnimatedSprite sprite2 = u_aoi_c[0];
                Graphics graphics2 = GameEngine.graphics;
                String text2 = GameEngine.um_b_224(u_ai_ak[var9]) + text;
                int var19 = var8 + ints[0];
                int var20 = var2 + var9 * var6 + (var6 >> 1);
                int var21 = var19;
                String text3 = text2;
                Graphics g = graphics2;
                sprite2.um_a_167(g, text3, var21, var20, 3, true);
            } else {
                AnimatedSprite sprite3 = u_aoi_c[0];
                Graphics graphics3 = GameEngine.graphics;
                String text4 = GameEngine.um_b_224(u_ai_ak[var9]);
                int var27 = var8 + ints[0];
                int var28 = var2 + var9 * var6 + (var6 >> 1);
                int var29 = var27;
                String text5 = text4;
                Graphics g2 = graphics3;
                sprite3.um_a_167(g2, text5, var29, var28, 3, true);
            }
        }
    }

    private static void um_N_39() {
        u_z_L = false;
        um_q_368(0);
        int var0 = u_z_aa ? 6 : 7;
        boolean var1 = false;
        int var2 = var0;
        boolean var3 = false;
        km_a_148(0, var2, var1, 0);
        um_b_229(-1, -1);
        um_u_378();
        (u_ot_a = new SoundManager(menuSprites[14], RaceHudLayout.u_i_i, RaceHudLayout.u_i_j)).um_a_77(0, 1);
        u_i_cy = 0;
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
        var0 = var0 == 2 ? u_ai_bb[var1] : u_ai_bc[var1];
        return u_ai_ba[var0 * 13 + var2];
    }

    static RaceEntity um_b_225(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].racerId) {
                return racers[var1];
            }
        }

        return null;
    }

    private static RaceEntity um_d_280(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            if (var0 == racers[var1].characterType) {
                return racers[var1];
            }
        }

        return null;
    }

    private static void um_O_41() {
        u_i_ew = (
                u_i_ew = GameEngine.fixedToInt(
                    ((backgroundYawAccum = backgroundYawAccum + (previousCameraYaw - cameraYaw)) * 360 >> DeviceConfig.angleShift) % 360 * u_i_ez
                )
            )
            % u_i_ey;
        u_i_eE = GameEngine.fixedToInt(GameEngine.fixedMultiply(backgroundYawAccum, u_i_eJ));
        u_i_eE = Math.max(0, Math.min(DeviceConfig.screenWidth - u_i_eI, u_i_eE));
        if (u_i_F % 5 == 0) {
            u_i_eH++;
        }

        if (u_i_eH == u_i_eI) {
            u_i_eH = 0;
        }

        u_i_eG = u_i_eE + u_i_eH;
        int var0 = 0 >> DeviceConfig.angleShift >> 1;
        u_i_ex = u_i_ev + (var0 >> 1);
        if (u_i_eE > 0) {
            while (u_i_eE > 0) {
                u_i_eE = u_i_eE - u_i_eI;
            }
        } else if (u_i_eE < -u_i_eI) {
            while (u_i_eE < -u_i_eI) {
                u_i_eE = u_i_eE + u_i_eI;
            }
        }

        if (u_i_eG > 0) {
            while (u_i_eG > 0) {
                u_i_eG = u_i_eG - u_i_eI;
            }
        } else if (u_i_eG < -u_i_eI) {
            while (u_i_eG < -u_i_eI) {
                u_i_eG = u_i_eG + u_i_eI;
            }
        }
    }

    private static void sortRacePositions() {
        RaceEntity racer;
        for (int i = racers.length - 1; i > 0 && (racer = racers[i - 1]).lap <= lapCount; i--) {
            if (racers[i].racePosition > racer.racePosition && racers[i].um_a_177(racer) > 0) {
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

    static int um_b_231(int var0, int var1, int var2) {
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

    private static void um_j_339(int var0, int var1) {
        stopAndGoLightFrame = var0;
        stopAndGoPhaseTimer = var1;
    }

    private static void um_Q_45() {
        selectedEventCategory = 6;
        um_T_51();
        raceTrackSlot[0] = 0;
        raceTrackIndex[0] = 0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        raceModeNames[0] = GameEngine.um_b_224(157);
        byte var0 = 0;
        raceModeHints[0] = GameEngine.um_b_224(177 + raceEventType[var0]);
        isTutorialRace = true;
        raceThumbnailFrame[0] = (byte)um_F_17(0);
        raceSecondaryImageFrame[0] = (byte)um_G_20(0);
        var0 = 0;
        int[][] ints = eventParams[raceTrackIndex[var0]];
        var0 = 0;
        raceEventType[0] = (byte)ints[raceVariantIndex[var0]][0];
        raceTrackNames[0] = GameEngine.um_b_224(59);
        u_i_bM = 0;
        u_i_bu = 0;
        u_str_f = GameEngine.um_b_224(getDriverNameTextId(u_i_bM));
        GameEngine.um_b_224(174);
        tutorialStep = 0;
        isFireHeldAtStart = 0;
        tutorialRingBase = 0;
        u_str_g = GameEngine.um_b_224(263 + GameEngine.randomRange(0, 7));
    }

    private static void drawTutorialOverlay() {
        if (tutorialStep <= 9) {
            if (gameState == 42 || gameState == 41) {
                if (gameState != 41 || isFireHeldAtStart == -1) {
                    GameEngine.um_d_281(-1157627904);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, TutorialMessageLayout.BAR_WIDTH, 125);
                    if (isFireHeldAtStart > 0 && tutorialStep < 9) {
                        u_aoi_c[2].um_a_71(2);
                        if (isFireHeldAtStart % 3 >= 1) {
                            AnimatedSprite sprite = u_aoi_c[2];
                            Graphics graphics = GameEngine.graphics;
                            String text = GameEngine.um_b_224(80);
                            int var3 = TutorialMessageLayout.DONE_TEXT_X;
                            String text2 = text;
                            Graphics g = graphics;
                            sprite.um_a_167(g, text2, var3, 122, 33, true);
                        }
                    } else if (gameState == 41 && isFireHeldAtStart == -1) {
                        u_aoi_c[2].um_a_71(1);
                        short[] shorts = u_aoi_c[2].um_a_150(GameEngine.um_b_224(79), TutorialMessageLayout.MESSAGE_WRAP_WIDTH);
                        AnimatedSprite sprite2 = u_aoi_c[2];
                        Graphics graphics2 = GameEngine.graphics;
                        String text3 = GameEngine.um_b_224(79);
                        int var10 = TutorialMessageLayout.MESSAGE_X;
                        short[] shorts2 = shorts;
                        String text4 = text3;
                        Graphics g2 = graphics2;
                        sprite2.um_a_168(g2, text4, shorts2, var10, 5, 0, -1, 17, -1);
                        sprite2 = u_aoi_c[2];
                        graphics2 = GameEngine.graphics;
                        text3 = GameEngine.um_b_224(50);
                        int var14 = TutorialMessageLayout.DONE_TEXT_X;
                        text4 = text3;
                        g2 = graphics2;
                        sprite2.um_a_167(g2, text4, var14, 122, 33, true);
                        if (GameEngine.getJustPressedKey() == 17) {
                            um_a_77(4, 17);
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

                            int var17 = (((raceFrameCount >> 4 & 1) == 0) ? 1 : 0);
                            if (var16 >= 0 && var15 >= 0) {
                                AnimatedSprite sprite3 = menuSprites[12];
                                int screenCenterX2 = screenCenterX;
                                int var20 = var16;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite3.um_a_164(graphics3, var20, screenCenterX2, 157, 0, 0, 0);
                                if (((var17) != 0)) {
                                    sprite3 = menuSprites[12];
                                    int screenCenterX3 = screenCenterX;
                                    var17 = var15;
                                    Graphics graphics4 = GameEngine.graphics;
                                    sprite3.um_a_164(graphics4, var17, screenCenterX3, 157, 0, 0, 0);
                                }
                            }
                        }

                        if (tutorialStep == 4) {
                            RaceEffects.sharedAnimatorA.um_b_234(220, 100, 2048, 0);
                        } else if (tutorialStep == 7) {
                            RaceEffects.sharedAnimatorB.um_b_234(220, 120, 2048, 0);
                            u_aoi_c[2].um_a_71(2);
                            if (playerRacer.ringCount < 10) {
                                AnimatedSprite sprite4 = u_aoi_c[2];
                                String text5 = "X" + playerRacer.ringCount;
                                int var26 = TutorialMessageLayout.DONE_TEXT_X;
                                String text6 = text5;
                                Graphics graphics5 = GameEngine.graphics;
                                sprite4.um_a_167(graphics5, text6, var26, 122, 33, true);
                            }
                        } else if (tutorialStep == 5 || tutorialStep == 6) {
                            AnimatedSprite sprite5 = menuSprites[25];
                            Graphics graphics6 = GameEngine.graphics;
                            sprite5.um_a_164(graphics6, 18, 195, 55, 0, 0, 0);
                            sprite5 = menuSprites[25];
                            graphics6 = GameEngine.graphics;
                            sprite5.um_a_164(graphics6, 3, 195, 55, 0, 0, 0);
                        } else if (tutorialStep == 8) {
                            AnimatedSprite sprite6 = menuSprites[11];
                            Graphics graphics7 = GameEngine.graphics;
                            sprite6.um_a_164(graphics7, 8, 220, 100, 0, 0, 0);
                        }

                        u_aoi_c[2].um_a_71(1);
                        short[] shorts3 = u_aoi_c[2].um_a_150(GameEngine.um_b_224(69 + tutorialStep), TutorialMessageLayout.MESSAGE_WRAP_WIDTH);
                        AnimatedSprite sprite7 = u_aoi_c[2];
                        Graphics graphics8 = GameEngine.graphics;
                        String text7 = GameEngine.um_b_224(69 + tutorialStep);
                        int var37 = TutorialMessageLayout.MESSAGE_X;
                        short[] shorts4 = shorts3;
                        String text8 = text7;
                        Graphics g3 = graphics8;
                        sprite7.um_a_168(g3, text8, shorts4, var37, 5, 0, -1, 17, -1);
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
        return (completedCupFlags & 1 << var1 * u_ai_T.length + var0) != 0;
    }

    private static void um_k_345(int var0, int var1) {
        newCupFlags = newCupFlags | 1 << var0 + var1 * u_ai_T.length;
    }

    private static boolean hasAnyNewCup() {
        return newCupFlags != 0;
    }

    private static void um_l_351(int var0, int var1) {
        unlockedCupFlags = unlockedCupFlags | 1 << var0 + var1 * u_ai_T.length;
    }

    private static boolean um_d_285(int var0, int var1) {
        return (unlockedCupFlags & 1 << var0 + var1 * u_ai_T.length) != 0;
    }

    private static void um_M_38(int var0) {
        unlockedDriverFlags |= 1 << var0;
    }

    private static boolean um_h_322(int var0) {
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

    private static boolean um_i_330(int var0) {
        return (unlockedDriverFlags & 1 << var0) != 0;
    }

    private static void um_N_40(int var0) {
        unlockedTrackFlags |= 1 << var0;
    }

    private static boolean um_j_337(int var0) {
        return (unlockedTrackFlags & 1 << var0) != 0;
    }

    private static void um_O_42(int var0) {
        unlockedClassFlags |= 1 << var0;
    }

    private static boolean um_k_344(int var0) {
        return (unlockedClassFlags & 1 << var0) != 0;
    }

    private static void um_T_51() {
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

    static int um_n_358(int var0) {
        return raceTrackIndex[var0];
    }

    static int um_o_361(int var0) {
        return raceVariantIndex[var0];
    }

    static int um_p_364(int var0) {
        return raceEventType[var0];
    }

    private static void um_P_44(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            racers[var1].um_e_296(var0);
        }
    }

    private static void assignCatchUpToRacerBehind() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankBehind());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankBehind())
        ) {
            if (racer.aiPaceMode != 3 && racer.um_a_177(playerRacer) <= -8192) {
                racer.um_e_296(3);
                return;
            }
        }
    }

    private static void assignSlowDownToRacerAhead() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankAhead());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankAhead())
        ) {
            if (racer.aiPaceMode != 2 && racer.um_a_177(playerRacer) >= 8192) {
                racer.um_e_296(2);
                return;
            }
        }
    }

    private static void um_W_57() {
        if (GameEngine.isKeyJustReleased(debugCodeKeys[debugCodeProgress])) {
            debugCodeProgress++;
        } else if (GameEngine.getJustReleasedKey() != -1) {
            debugCodeProgress = 0;
        }

        if (GameEngine.isKeyJustReleased(17) && debugToggle) {
            um_t_375();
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

    private static boolean um_c_257() {
        if (GameEngine.isKeyJustReleased(cheatCodeKeys[cheatCodeProgress])) {
            cheatCodeProgress++;
        } else if (GameEngine.getJustReleasedKey() != -1) {
            cheatCodeProgress = 0;
        }

        if (GameEngine.isKeyJustReleased(17)) {
            um_t_375();
        }

        if (cheatCodeProgress == cheatCodeKeys.length) {
            cheatCodeProgress = 0;
            areCheatsEnabled = !areCheatsEnabled;
            isInstantFinishArmed = false;
            isInstantFinishLocked = false;
            if (areCheatsEnabled) {
                for (int i = 0; i < um_h_318(); i++) {
                    um_M_38(i);
                }

                for (int var1 = 0; var1 < u_aas_b.length; var1++) {
                    um_O_42(var1);
                }

                for (int var2 = 0; var2 < u_as_f.length / 8; var2++) {
                    um_N_40(var2);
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

    private static void um_Q_46(int var0) {
        if (introCameraPaths != null) {
            um_aa_211();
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
            if (u_i_aF <= 0 || u_i_eV <= var3) {
                u_i_eR = var0;
                u_i_eS = var1;
                u_i_eT = var2;
                u_i_eV = var3;
                u_i_eU = 1;
                u_i_aF = var0;
            }
        }
    }

    private static void um_X_59() {
        u_i_aF = 0;
        um_e_299(0, 0);
    }

    private static void um_R_48(int var0) {
        if (isRaceFinished) {
            um_X_59();
        } else {
            if (u_i_aF > 0) {
                int var1;
                var1 = ((var1 = u_i_aF * u_i_eV) << DeviceConfig.fixedPointShift) / u_i_eR;
                int var2 = GameEngine.fixedToInt(u_i_eS * var1) * u_i_eU;
                var1 = GameEngine.fixedToInt(u_i_eT * var1) * u_i_eU;
                um_e_299(var2, var1);
                u_i_eU = -u_i_eU;
                if ((u_i_aF -= var0) <= 0) {
                    um_e_299(0, 0);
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

    private static void um_Y_60() {
        um_a_185(false);
        int var0 = countdownTimerMs / 100;
        if (raceStartPhase >= 3 && raceStartPhase <= 6) {
            int var1 = 0;
            if (raceEventType[var1] != 11) {
                var1 = raceStartPhase - 3;
                int var2 = menuSprites[61].um_a_66(var1);
                var2 = Math.min(10 - var0, var2 - 1);
                AnimatedSprite sprite = menuSprites[61];
                int screenCenterX2 = screenCenterX;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_165(graphics, var1, var2, screenCenterX2, 100, 0, 0, 0);
            }
        }

        if (raceStartPhase == 6 && var0 < 7) {
            UCls_c.um_a_96(61, 22, GameEngine.FIXED_ONE * (var0 + 1), screenCenterX, 100, 0, false, 255 - 51 * (var0 >> 1), true);
        }

        um_ag_217();
        um_V_56(GameEngine.frameDeltaMs);
        um_ab_212();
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

    private static void um_Z_61() {
        cameraMode = 0;
        um_T_52(0);
    }

    private static void um_T_52(int var0) {
        cameraMode = var0;
        if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 426;
            cameraDistanceBehind = 1087;
            u_i_ff = CameraHorizonPresets.MODE0_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 146;
            cameraDistanceBehind = 200;
            u_i_ff = CameraHorizonPresets.MODE1_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 102;
            cameraDistanceBehind = 100;
            u_i_ff = CameraHorizonPresets.MODE2_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 1280;
            cameraDistanceBehind = 450;
            u_i_ff = CameraHorizonPresets.MODE3_VALUE;
            cameraPitchOffset = 0;
        }

        appliedCameraHeight = cameraHeight;
        maybeSmoothedPlayerValue = 0;
        maybeBoostCameraLag = 0;
        maybeCameraPreset = u_i_ff;
    }

    static int um_b_220() {
        return cameraMode;
    }

    static void um_a_71(int var0) {
        if (isRaceFinished) {
            um_T_52(0);
        }

        label260: {
            label278: {
                maybeCameraPreset = u_i_ff;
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

                if (playerRacer.speed <= 0 && !playerRacer.u_z_d && !playerRacer.isRespawning) {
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
                    int var8 = CAMERA_YAW_EASE_TIME[cameraMode];
                    int var9 = CAMERA_YAW_MAX_STEP[cameraMode];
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
                    cameraLagAccumulator = 0;
                }

                if (cameraMode == 0) {
                    cameraLagAccumulator += var0;
                    if (playerRacer.u_z_e) {
                        cameraLagAccumulator += var0 << 1;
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
                            cameraLagAccumulator = 0;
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
                                if ((var11 = var7 * cameraLagAccumulator / var11) >= var7) {
                                    if (maybeBoostCameraLag < var7) {
                                        if (maybeBoostCameraLag >> 10 == var7 >> 10) {
                                            var10 = true;
                                        }

                                        if ((var11 = um_b_231(0, var7 - maybeBoostCameraLag, CAMERA_LAG_GROW_RATE)) == 0) {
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
                            cameraLagAccumulator = 0;
                            if (maybeBoostCameraLag != 0) {
                                if ((var7 = um_b_231(0, 0 - maybeBoostCameraLag, CAMERA_LAG_RELEASE_RATE)) == 0) {
                                    maybeBoostCameraLag = 0;
                                } else {
                                    maybeBoostCameraLag += var7;
                                }
                            }
                        }
                    } else {
                        cameraLagAccumulator = 0;
                        if ((var7 = -CAMERA_LAG_PULL_SCALE * var4 / CAMERA_LAG_ACCEL_DIVISOR) > CAMERA_LAG_PULL_SCALE << 2) {
                            var7 = CAMERA_LAG_PULL_SCALE << 1;
                        }

                        maybeBoostCameraLag = um_b_231(maybeBoostCameraLag, CAMERA_LAG_MIN, var7);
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
            um_c_269(RaceEntity.distanceInTrackUnits(playerRacer.speed * 7 >> 3, var0), var16, true);
        }

        cameraPitch = um_b_231(cameraPitch, segmentSlope[cameraSegment], var0 * 6);
    }

    private static void um_aa_211() {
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
        u_i_bV = 0;
        u_i_bW = 0;
        u_i_bX = 1;
        um_Z_61();
    }

    private static void um_c_269(int var0, int var1, boolean var2) {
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

    private static void um_ab_212() {
        um_e_299(0, 0);
        if (maybeHudBannerState != 0) {
            if ((hudElementMask & 1) != 0 && selectedEventCategory != 6) {
                for (int var0 = 0; var0 < racers.length; var0++) {
                    RaceEntity racer;
                    int var2 = (racer = racers[var0]).k_i_aq;
                    int var3 = 10 + var0 * ScreenLayout.u_i_m;
                    if (racer.entityKind == 0) {
                        var2 = racer.characterType;
                    }

                    AnimatedSprite sprite = menuSprites[60];
                    int var5 = var3;
                    int var6 = var2;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_164(graphics, var6, var5, 1, 0, 0, 0);
                }

                int var8;
                if (gameState != 42 && gameState != 41) {
                    var8 = positionBadgeYOutsideRace;
                } else {
                    var8 = 313;
                }

                int var9 = var8;
                var8 = ScreenLayout.u_i_aI;
                AnimatedSprite sprite2 = menuSprites[11];
                int var11 = var9;
                int var12 = var8;
                int racePosition = playerRacer.racePosition;
                Graphics graphics2 = GameEngine.graphics;
                sprite2.um_a_164(graphics2, racePosition, var8, var9, 0, 0, 0);
                sprite2 = menuSprites[14];
                racePosition = playerRacer.racePosition + 17;
                graphics2 = GameEngine.graphics;
                sprite2.um_a_164(graphics2, racePosition, var12, var11, 0, 0, 0);
            }

            if ((hudElementMask & 512) != 0) {
                u_aoi_c[2].um_a_71(0);
                AnimatedSprite sprite3 = u_aoi_c[2];
                String text = GameEngine.um_b_224(45);
                sprite3.um_a_159(text, null);
                sprite3 = u_aoi_c[2];
                Graphics graphics3 = GameEngine.graphics;
                String text2 = GameEngine.um_b_224(45);
                int var19 = 235 - AnimatedSprite.textWidth;
                String text3 = text2;
                Graphics g = graphics3;
                sprite3.um_a_167(g, text3, var19, 6, 20, true);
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
                u_aoi_c[2].um_a_71(0);
                sprite3 = u_aoi_c[2];
                graphics3 = GameEngine.graphics;
                String text4 = numberBuffer.toString();
                Graphics g2 = graphics3;
                sprite3.um_a_167(g2, text4, 205, 43, 3, true);
            }

            if ((hudElementMask & 8) != 0 && selectedEventCategory != 6) {
                int var26 = ScreenLayout.u_i_aK;
                int var27 = ScreenLayout.u_i_aJ;
                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (playerRacer.lap > lapCount) {
                    lap = lapCount;
                }

                AnimatedSprite sprite4 = menuSprites[11];
                int var30 = lap - 1;
                Graphics graphics4 = GameEngine.graphics;
                sprite4.um_a_164(graphics4, var30, var27, var26, 0, 0, 0);
                lap = 16777215;
                GameEngine.graphics.setColor(lap);
                GameEngine.um_c_274(GameEngine.graphics, var27 - 13 - lapLabelWidth - 8, var26 - 15, lapLabelWidth + 8, 18);
                GameEngine.um_c_274(GameEngine.graphics, var27 + 13, var26 - 15, 24, 18);
                GameEngine.um_a_89(var27 - 13 - lapLabelWidth - 8 + 2, var26 - 15 + 2, lapLabelWidth + 8 - 4, 14, 10271218, 2712751, 32);
                GameEngine.um_a_89(var27 + 13 + 2, var26 - 15 + 2, 20, 14, 10271218, 2712751, 32);
                u_aoi_c[2].um_a_71(1);
                sprite4 = u_aoi_c[2];
                Graphics graphics5 = GameEngine.graphics;
                String text5 = GameEngine.um_b_224(30);
                int var34 = var27 - 13 - lapLabelWidth - 8 + 4;
                var30 = var26 - 15 + 4;
                lap = var34;
                String text6 = text5;
                graphics4 = graphics5;
                sprite4.um_a_167(graphics4, text6, lap, var30, 20, true);
                sprite4 = u_aoi_c[2];
                text5 = "/" + lapCount;
                int var36 = var27 + 13 + 4;
                String text7 = text5;
                Graphics graphics6 = GameEngine.graphics;
                sprite4.um_a_167(graphics6, text7, var36, var30, 20, true);
            }

            if ((hudElementMask & 524288) != 0 && selectedEventCategory != 6) {
                int var39 = RaceHudLayout.u_i_b;
                if (gameState == 42 || gameState == 41 || gameState == 33) {
                    var39 = RaceHudLayout.u_i_a;
                    if (gameState == 33) {
                        var39 = RaceHudLayout.u_i_b;
                    }
                }

                if (displayedRingCount != playerRacer.ringCount) {
                    displayedRingCount = displayedRingCount + (playerRacer.ringCount - displayedRingCount > 0 ? 1 : -1);
                }

                AnimatedSprite sprite5 = menuSprites[11];
                int var41 = var39 + 18;
                Graphics graphics7 = GameEngine.graphics;
                sprite5.um_a_164(graphics7, 6, 20, var41, 0, 0, 0);
                int var43 = var39 + 18;
                int var44 = displayedRingCount * 66 / 10;
                int var45 = var43;
                GameEngine.um_b_251(GameEngine.graphics, 20, var45, var44, 10);
                sprite5 = menuSprites[11];
                var44 = var39 + 18;
                graphics7 = GameEngine.graphics;
                sprite5.um_a_164(graphics7, 7, 20, var44, 0, 0, 0);
                int screenHeight2 = DeviceConfig.screenHeight;
                var44 = DeviceConfig.screenWidth;
                GameEngine.um_b_251(GameEngine.graphics, 0, 0, var44, screenHeight2);
                sprite5 = menuSprites[29];
                int var47 = var39;
                Graphics graphics8 = GameEngine.graphics;
                sprite5.um_a_164(graphics8, 17, 20, var47, 0, 0, 0);
                u_aoi_c[2].um_a_71(0);
                sprite5 = u_aoi_c[2];
                String text8 = "X " + playerRacer.ringCount;
                var47 = var39 + 6;
                String text9 = text8;
                Graphics graphics9 = GameEngine.graphics;
                sprite5.um_a_167(graphics9, text9, 40, var47, 20, true);
            }

            if ((hudElementMask & 64) != 0) {
                km_bm_498();
            }

            if ((hudElementMask & 128) != 0) {
                km_bn_499();
            }

            if ((hudElementMask & 256) != 0 && gameState == 42) {
                AnimatedSprite sprite6 = menuSprites[13];
                Graphics graphics10 = GameEngine.graphics;
                sprite6.um_a_164(graphics10, 3, 70, 130, 0, 0, 0);
                formatTime(u_i_cB, true, true, false);
                String text10;
                int var55 = (text10 = numberBuffer.toString()).indexOf(46);
                u_aoi_c[2].um_a_71(1);
                sprite6 = u_aoi_c[2];
                Graphics graphics11 = GameEngine.graphics;
                String text11 = text10.substring(0, var55);
                graphics10 = graphics11;
                sprite6.um_a_167(graphics10, text11, 85, 135, 20, true);
                u_aoi_c[2].um_a_71(1);
                sprite6 = u_aoi_c[2];
                graphics11 = GameEngine.graphics;
                String text12 = text10.substring(var55);
                Graphics g3 = graphics11;
                sprite6.um_a_167(g3, text12, 133, 135, 20, true);
            }

            if ((hudElementMask & 1024) != 0 && gameState == 42) {
                AnimatedSprite sprite7 = menuSprites[13];
                Graphics graphics12 = GameEngine.graphics;
                sprite7.um_a_164(graphics12, 3, 70, 130, 0, 0, 0);
                formatTime(u_i_cE, true, true, false);
                String text13;
                int var63 = (text13 = numberBuffer.toString()).indexOf(46);
                u_aoi_c[2].um_a_71(1);
                sprite7 = u_aoi_c[2];
                Graphics graphics13 = GameEngine.graphics;
                String text14 = text13.substring(0, var63 + 1);
                graphics12 = graphics13;
                sprite7.um_a_167(graphics12, text14, 85, 135, 20, true);
                u_aoi_c[2].um_a_71(1);
                sprite7 = u_aoi_c[2];
                graphics13 = GameEngine.graphics;
                String text15 = text13.substring(var63 + 1);
                Graphics g4 = graphics13;
                sprite7.um_a_167(g4, text15, 133, 135, 20, true);
            }

            if ((hudElementMask & 2048) != 0) {
                km_v_726(u_i_bY, timeAttackTime);
            }

            if ((hudElementMask & 4096) != 0 && gameState == 42) {
                char var68 = GameEngine.um_b_224(81).toCharArray()[0];
                formatThousands(driftScore, var68, false);
                u_aoi_c[2].um_a_71(1);
                AnimatedSprite sprite8 = u_aoi_c[2];
                Graphics graphics14 = GameEngine.graphics;
                String text16 = GameEngine.um_b_224(48) + numberBuffer.toString();
                int var72 = DeviceConfig.screenWidth >> 1;
                int var73 = DeviceConfig.screenHeight >> 1;
                int var74 = var72;
                String text17 = text16;
                Graphics g5 = graphics14;
                sprite8.um_a_167(g5, text17, var74, var73, 17, true);
            }

            if ((hudElementMask & 131072) != 0) {
                if (gameState == 42) {
                    if (isStopAndGoPenaltyActive) {
                        GameEngine.um_d_281(Integer.MIN_VALUE);
                        GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                    }

                    AnimatedSprite sprite9 = menuSprites[36];
                    int var78 = RaceHudLayout.u_i_m;
                    int stopAndGoLightFrame2 = stopAndGoLightFrame;
                    Graphics graphics15 = GameEngine.graphics;
                    sprite9.um_a_164(graphics15, stopAndGoLightFrame2, var78, 100, 0, 0, 0);
                }

                km_v_726(u_i_bY, stopAndGoTime);
            }

            if ((hudElementMask & 262144) != 0 && gameState == 42) {
                char var81 = GameEngine.um_b_224(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var81, false);
                String text18 = GameEngine.um_b_224(48) + numberBuffer.toString();
                u_aoi_c[2].um_a_71(1);
                AnimatedSprite sprite10 = u_aoi_c[2];
                int var84 = DeviceConfig.screenWidth >> 1;
                int var85 = DeviceConfig.screenHeight >> 1;
                int var86 = var84;
                String text19 = text18;
                Graphics graphics16 = GameEngine.graphics;
                sprite10.um_a_167(graphics16, text19, var86, var85, 17, true);
            }

            if ((hudElementMask & 8192) != 0 && gameState == 42) {
                AnimatedSprite sprite11 = menuSprites[13];
                Graphics graphics17 = GameEngine.graphics;
                sprite11.um_a_164(graphics17, 3, 70, 130, 0, 0, 0);
                formatTime(maybeEventTimerEvent9, true, true, false);
                String text20;
                int var92 = (text20 = numberBuffer.toString()).indexOf(46);
                u_aoi_c[2].um_a_71(1);
                sprite11 = u_aoi_c[2];
                Graphics graphics18 = GameEngine.graphics;
                String text21 = text20.substring(0, var92 + 1);
                graphics17 = graphics18;
                sprite11.um_a_167(graphics17, text21, 85, 135, 20, true);
                u_aoi_c[2].um_a_71(1);
                sprite11 = u_aoi_c[2];
                graphics18 = GameEngine.graphics;
                String text22 = text20.substring(var92 + 1);
                Graphics g6 = graphics18;
                sprite11.um_a_167(g6, text22, 133, 135, 20, true);
            }

            if ((hudElementMask & 65536) != 0) {
                if (checkpointTimePopup >= 0) {
                    int var97;
                    formatTime(var97 = checkpointTimes[checkpointTimePopup], true, true, false);
                    u_aoi_c[2].um_a_71(1);
                    AnimatedSprite sprite12 = u_aoi_c[2];
                    Graphics graphics19 = GameEngine.graphics;
                    String text23 = numberBuffer.toString();
                    Graphics g7 = graphics19;
                    sprite12.um_a_167(g7, text23, 145, 110, 24, true);
                    if (++checkpointTimePopupFrames > 50) {
                        checkpointTimePopupFrames = 0;
                        checkpointTimePopup = -1;
                    }
                }

                if (checkpointDiffPopup >= 0) {
                    int var102 = checkpointTimes[checkpointDiffPopup + 1] - checkpointTimes[checkpointDiffPopup];
                    if (checkpointTimes[checkpointDiffPopup + 2] > 0) {
                        var102 = -var102;
                        u_aoi_c[2].um_a_71(2);
                    } else {
                        u_aoi_c[2].um_a_71(0);
                    }

                    formatTime(var102, true, true, true);
                    AnimatedSprite sprite13 = u_aoi_c[2];
                    Graphics graphics20 = GameEngine.graphics;
                    String text24 = numberBuffer.toString();
                    Graphics g8 = graphics20;
                    sprite13.um_a_167(g8, text24, 145, 130, 24, true);
                    if (++checkpointDiffPopupFrames > 50) {
                        checkpointDiffPopupFrames = 0;
                        checkpointDiffPopup = -1;
                    }
                }
            }

            if ((hudElementMask & 1048576) != 0) {
                int var107 = playerRacer.u_i_L;
                int var108 = playerRacer.u_i_L;
                int lastUsedItem = playerRacer.lastUsedItem;
                int var110 = ((selectedEventCategory != 6) ? 1 : 0);
                if (var107 != -1) {
                    AnimatedSprite sprite14 = menuSprites[25];
                    Graphics graphics21 = GameEngine.graphics;
                    sprite14.um_a_164(graphics21, 18, 15, 63, 0, 0, 0);
                    if (var108 == 8) {
                        var108 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                    }

                    sprite14 = menuSprites[25];
                    var108 = var108;
                    Graphics graphics22 = GameEngine.graphics;
                    sprite14.um_a_164(graphics22, var108, 15, 63, 0, 0, 0);
                    if (playerRacer.itemRouletteTimer <= 0 && (var110 != 0)) {
                        u_aoi_c[2].um_a_71(0);
                        sprite14 = u_aoi_c[2];
                        Graphics graphics23 = GameEngine.graphics;
                        String text25 = GameEngine.um_b_224(var107 + 82);
                        int var116 = ScreenLayout.u_i_aJ + 35;
                        int var117 = ScreenLayout.u_i_aK + 6;
                        int var118 = var116;
                        String text26 = text25;
                        Graphics g9 = graphics23;
                        sprite14.um_a_167(g9, text26, var118, var117, 24, true);
                    }
                } else if (lastUsedItem != -1 && playerRacer.lastUsedItemTimer > 0) {
                    var108 = lastUsedItem;
                    AnimatedSprite sprite15 = menuSprites[25];
                    Graphics graphics24 = GameEngine.graphics;
                    sprite15.um_a_164(graphics24, 18, 15, 63, 0, 0, 0);
                    if ((u_i_F & 1) == 1) {
                        if (var108 == 8) {
                            var108 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                        }

                        sprite15 = menuSprites[25];
                        int var123 = var108;
                        Graphics graphics25 = GameEngine.graphics;
                        sprite15.um_a_164(graphics25, var123, 15, 63, 0, 0, 0);
                        if (((var110) != 0)) {
                            u_aoi_c[2].um_a_71(0);
                            sprite15 = u_aoi_c[2];
                            Graphics graphics26 = GameEngine.graphics;
                            String text27 = GameEngine.um_b_224(lastUsedItem + 82);
                            int var127 = ScreenLayout.u_i_aJ + 35;
                            int var128 = ScreenLayout.u_i_aK + 6;
                            var123 = var127;
                            String text28 = text27;
                            Graphics g10 = graphics26;
                            sprite15.um_a_167(g10, text28, var123, var128, 24, true);
                        }
                    }

                    playerRacer.lastUsedItemTimer = playerRacer.lastUsedItemTimer - frameDeltaFixed;
                }

                if (playerRacer.trailingItemKind != -1 && (var110 != 0)) {
                    byte var131 = 82;
                    switch (playerRacer.trailingItemKind) {
                        case 3:
                            var131 = 82;
                            break;
                        case 4:
                            var131 = 85;
                            break;
                        case 5:
                            var131 = 88;
                    }

                    u_aoi_c[2].um_a_71(0);
                    AnimatedSprite sprite16 = u_aoi_c[2];
                    Graphics graphics27 = GameEngine.graphics;
                    String text29 = GameEngine.um_b_224(var131);
                    int var135 = ScreenLayout.u_i_aJ + 35;
                    int var136 = ScreenLayout.u_i_aK + 6;
                    var110 = var135;
                    String text30 = text29;
                    Graphics g11 = graphics27;
                    sprite16.um_a_167(g11, text30, var110, var136, 24, true);
                }
            }
        }
    }

    static int drawSpriteFrameAndMeasure(AnimatedSprite sprite, int var1, int var2, int var3, int var4) {
        var1 = var2 + 0;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_164(graphics, var1, var3, var4, 0, 0, 0);
        sprite.um_a_205(u_ai_bd, var1, 0, 0, 0);
        int var6;
        int var7;
        return Math.abs(var6 = u_ai_bd[0]) + Math.abs(var7 = u_ai_bd[2]);
    }

    private static boolean um_l_350(int var0) {
        return 2 == maybeHudBannerState;
    }

    private static void um_U_54(int var0) {
        switch (var0) {
            case 0:
            case 1:
                hudBannerPercent = 100;
                hudBannerTimerMs = 800;
                break;
            case 2:
                hudBannerPercent = 0;
                hudBannerTimerMs = 0;
        }

        maybeHudBannerState = var0;
    }

    private static void um_V_56(int var0) {
        if (playerRacer.segmentIndex != lastPlayerSegment) {
            lastPlayerSegment = playerRacer.segmentIndex;
        }

        switch (maybeHudBannerState) {
            case 1:
                hudBannerTimerMs -= var0;
                hudBannerPercent = 100 * hudBannerTimerMs / 800;
                if (hudBannerTimerMs <= 0) {
                    hudBannerTimerMs = 0;
                    um_U_54(2);
                    return;
                }
                break;
            case 2:
                if ((hudElementMask & 4) != 0) {
                    var0 = var0;
                    if (u_i_fg > 0) {
                        u_i_fg -= var0;
                        if (u_i_fh > 0) {
                            u_i_fh -= var0;
                            return;
                        }

                        u_z_ab = !u_z_ab;
                        u_i_fh = RaceHudLayout.u_i_g;
                    }
                }
        }
    }

    static final int um_a_76(int var0, int var1) {
        if (eventShortLists != null) {
            short var2 = 0;
            short[][] shorts = eventShortLists[raceTrackIndex[var2]];
            var2 = (byte)0;
            if (shorts[raceVariantIndex[var2]] != null) {
                if (var1 >= 1 && var1 <= lapCount) {
                    var0 += (var1 - 1) * segmentCount;
                    var2 = (byte)0;
                    shorts = eventShortLists[raceTrackIndex[var2]];
                    var2 = (byte)0;
                    var1 = shorts[raceVariantIndex[var2]].length - 1;
                    int var4 = 0;
                    var1 = var1;
                    int var5 = -1;

                    while (var4 <= var1) {
                        int var6 = var4 + (var1 - var4 >> 1);
                        var2 = (byte)0;
                        shorts = eventShortLists[raceTrackIndex[var2]];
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
        if (checkpointTimes != null) {
            var0 *= 3;
            if (checkpointTimes[var0] == 0) {
                checkpointTimes[var0] = var1;
                if (var2) {
                    checkpointTimes[var0 + 2] = 1;
                    checkpointTimePopup = var0;
                    checkpointTimePopupFrames = 0;
                } else {
                    checkpointTimes[var0 + 2] = -1;
                }
            } else {
                if (!var2 && checkpointTimes[var0 + 2] == 1 && checkpointTimes[var0 + 1] == 0 || var2 && checkpointTimes[var0 + 2] != 1) {
                    checkpointTimes[var0 + 1] = var1;
                    if (var2) {
                        checkpointTimePopup = var0 + 1;
                        checkpointTimePopupFrames = 0;
                    }

                    checkpointDiffPopup = var0;
                    checkpointDiffPopupFrames = 0;
                }
            }
        }
    }

    static int findMiniMapPoint(int var0, int var1) {
        if (var0 >= miniMapPoints[(miniMapPointCount - 1) * 3]) {
            return miniMapPointCount - 1;
        }

        if (miniMapPoints[var1 * 3] > var0) {
            var1 = 0;
        }

        short var2;
        do {
            if (++var1 >= miniMapPointCount) {
                var1 = 0;
            }
        } while ((var2 = miniMapPoints[var1 * 3]) <= var0);

        return var1 == 0 ? miniMapPointCount - 1 : var1 - 1;
    }

    static RaceEntity um_c_260(int var0) {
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
            sprite.um_a_164(graphics, var4, 140, var3, 0, 0, 0);
            byte var6 = 0;
            int[][] ints = eventParams[raceTrackIndex[var6]];
            var6 = 0;
            formatTime(milliToFixed(ints[raceVariantIndex[var6]][var0 + 1]), true, true, false);
            u_aoi_c[2].um_a_71(1);
            sprite = u_aoi_c[2];
            Graphics graphics2 = GameEngine.graphics;
            String text = numberBuffer.toString();
            var3 = 10 + var0 * 15 + 2;
            String text2 = text;
            graphics = graphics2;
            sprite.um_a_167(graphics, text2, 228, var3, 24, true);
        }
    }

    private static void km_bn_499() {
        for (int var0 = 0; var0 < 3; var0++) {
            AnimatedSprite sprite = menuSprites[13];
            int var2 = var0 + 0;
            int var3 = 10 + var0 * 15;
            int var4 = var2;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_164(graphics, var4, 140, var3, 0, 0, 0);
            char var6 = GameEngine.um_b_224(81).toCharArray()[0];
            u_aoi_c[2].um_a_71(1);
            byte var7 = 0;
            int[][] ints = eventParams[raceTrackIndex[var7]];
            byte var9 = 0;
            formatThousands(ints[raceVariantIndex[var9]][var0 + 1], var6, false);
            sprite = u_aoi_c[2];
            Graphics graphics2 = GameEngine.graphics;
            String text = numberBuffer.toString();
            var3 = 10 + var0 * 15 + 2;
            String text2 = text;
            graphics = graphics2;
            sprite.um_a_167(graphics, text2, 208, var3, 24, true);
        }
    }

    private static void km_v_726(int var0, int var1) {
        if (gameState == 42) {
            AnimatedSprite sprite = u_aoi_c[2];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_224(46);
            Graphics g = graphics;
            sprite.um_a_167(g, text, 153, 10, 24, true);
            formatTime(var0, true, true, false);
            u_aoi_c[2].um_a_71(1);
            sprite = u_aoi_c[2];
            graphics = GameEngine.graphics;
            String text2 = numberBuffer.toString();
            int var7 = DeviceConfig.screenWidth - 5;
            String text3 = text2;
            Graphics g2 = graphics;
            sprite.um_a_167(g2, text3, var7, 10, 24, true);
            sprite = u_aoi_c[2];
            graphics = GameEngine.graphics;
            String text4 = GameEngine.um_b_224(47);
            g2 = graphics;
            sprite.um_a_167(g2, text4, 153, 25, 24, true);
            formatTime(var1, true, true, false);
            String text5 = numberBuffer.toString();
            u_aoi_c[2].um_a_71(1);
            sprite = u_aoi_c[2];
            int var12 = DeviceConfig.screenWidth - 5;
            String text6 = text5;
            Graphics graphics2 = GameEngine.graphics;
            sprite.um_a_167(graphics2, text6, var12, 25, 24, true);
        }
    }

    private static void um_W_58(int var0) {
        u_i_W = -1;
        u_i_dL = 20;
        u_i_dM = -20;
        short var1 = 1000;
        switch (var0) {
            case 0:
                u_i_W = 2;
                u_i_V = 6;
                break;
            case 1:
                u_i_W = 5;
                u_i_V = 6;
                break;
            case 2:
                u_i_W = 4;
                u_i_V = 6;
                break;
            case 3:
                u_i_W = 3;
                u_i_V = 6;
                u_aom_a = new UCls_m[5];

                for (int var2 = 0; var2 < 5; var2++) {
                    UCls_c.um_b_232(24, var2 + 8, 1);
                    u_aom_a[var2] = new UCls_m(false);
                    u_aom_a[var2].um_a_83(24, var2 + 8, 1000, 0);
                }

                u_i_dL >>= 1;
                u_i_dM >>= 1;
                break;
            case 4:
                u_i_W = 6;
                u_i_V = 6;
                break;
            case 5:
                u_i_W = 13;
                u_i_V = 6;
                var1 = 7000;
                break;
            default:
                u_i_W = -1;
                u_i_V = 6;
        }

        u_i_U = roadHalfWidth;
        u_i_T = -roadHalfWidth;
        if (u_i_W >= 0) {
            KCls_v.um_b_232(24, u_i_W, 6);
            (movingHazardAnimator = new AlphaSpriteAnimator(false)).um_a_83(24, u_i_W, var1, -1);
        }
    }

    static void releaseTrackHazard() {
        KCls_v.um_b_229(24, u_i_W);
        movingHazardAnimator = null;

        for (int var0 = 0; var0 < 5; var0++) {
            UCls_c.um_c_264(24, var0 + 8);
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
                um_a_206(u_aai_j[2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
                return;
            }

            var2 = raceFrameCount >> 4 & 1;
            var2 = Math.max(0, Math.min(var2, 1));
            um_a_206(u_aai_j[var2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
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
                    int var6 = um_b_231(0, 170, GameEngine.FIXED_ONE * var5 / 20);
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

    private static void um_af_216() {
        if (u_as_l == null) {
            u_as_l = new short[100];
            u_as_m = new short[100];
            u_ab_o = new byte[100];
            u_ab_p = new byte[100];
            u_ab_q = new byte[100];
            u_ai_aC = new int[100];
            u_ai_aD = new int[100];
            u_as_n = new short[100];
            u_as_o = new short[100];
            u_ai_aE = new int[100];
            u_ai_aF = new int[100];
            u_ai_aG = new int[100];
            u_ai_aH = new int[10];
        }

        u_i_dQ = playerRacer.getTopSpeed() / 7;

        for (int var0 = 0; var0 < 10; var0++) {
            u_ai_aH[var0] = menuSprites[57].um_a_66(var0);
        }

        u_i_dN = 0;
        u_i_dP = UIfc_a.u_ai_a[0];
        u_i_dO = UIfc_a.u_ai_d[0];

        for (int var1 = 0; var1 < u_i_dO; var1++) {
            int var2 = var1 / 14;
            int var3 = var1 % 14;
            var2 %= UIfc_a.u_ai_b.length;
            if (var1 % 2 != 0) {
                GameEngine.randomRange(0, 3);
            }

            u_ai_aG[var1] = GameEngine.randomRange(0, u_ai_aH[0]);
            u_ai_aE[var1] = UIfc_a.u_i_j * var3 + UIfc_a.u_ai_b[var2];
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

            u_ai_aC[var1] = GameEngine.randomRange(-(roadHalfWidth + 300), roadHalfWidth + 300);
            u_ai_aD[var1] = GameEngine.randomRange(0, 1024);
            u_as_o[var1] = (short)GameEngine.randomRange(0, 3);
        }
    }

    private static void um_ag_217() {
        if (u_z_W) {
            try {
                switch (u_i_dS) {
                    case 0:
                        return;
                    case 1:
                        if (u_z_X) {
                            int var0 = u_i_eb;
                            int var1 = u_i_ea;
                            int var2 = 0;
                            int length = UIfc_a.u_ai_g.length;

                            for (int var4 = 0; var4 < length; var4++) {
                                int var5 = UIfc_a.u_ai_g[var4] + var1;
                                if (var4 > 0) {
                                    var2 += u_i_dZ * (UIfc_a.u_ai_g[var4] - UIfc_a.u_ai_g[var4 - 1]) / (UIfc_a.u_ai_g[1] - UIfc_a.u_ai_g[0]);
                                }

                                int var6 = var0 - var2;
                                AnimatedSprite sprite = menuSprites[58];
                                int var8 = var4 + 0;
                                int var9 = var5;
                                int var10 = var6;
                                var6 = var8;
                                Graphics graphics = GameEngine.graphics;
                                sprite.um_a_164(graphics, var6, var10, var9, 0, 0, 0);
                            }
                        }

                        return;
                    case 2:
                        Graphics graphics2 = GameEngine.graphics;
                        int var13 = DeviceConfig.screenWidth >> 1;
                        int var14 = (DeviceConfig.screenHeight << 2) / 9;
                        int var15;
                        int var16 = Math.min(var15 = playerRacer.speed / u_i_dQ, 6);

                        for (int var17 = 0; var17 < u_i_dO; var17++) {
                            int var18 = var17 % 14;
                            if (u_ai_aG[var17] >= 0 && u_ai_aG[var17] < u_ai_aH[u_ai_aF[var17]]) {
                                int var19 = 0;
                                if (var18 < 7) {
                                    var19 = 1;
                                }

                                AnimatedSprite sprite2 = menuSprites[57];
                                int var21 = u_ai_aF[var17];
                                int var22 = u_ai_aG[var17];
                                int var23 = u_ai_aE[var17];
                                byte var24 = (byte)var19;
                                var19 = var23;
                                var18 = var22;
                                int var25 = var21;
                                Graphics g = graphics2;
                                sprite2.um_a_165(g, var25, var18, var19, 0, var24, 0, 0);
                            } else if (u_ai_aG[var17] == u_ai_aH[u_ai_aF[var17]]) {
                                u_ai_aG[var17] = 0;
                                u_ai_aF[var17] = UIfc_a.u_ai_f[var16 * 14 + var18];
                            }

                            u_ai_aG[var17]++;
                        }

                        int var27;
                        int var28 = (var27 = playerRacer.speed * 100 / playerRacer.getTopSpeed()) / 20;

                        for (int var29 = 0; var29 < u_i_dP; var29++) {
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
                                sprite3.um_a_165(g2, var38, var37, var36, var35, var34, 0, 0);
                                u_ab_o[var29] = (byte)(u_ab_o[var29] - (var28 + 1));
                                if (u_ab_o[var29] < 0) {
                                    u_b_c--;
                                }
                            }
                        }

                        for (int i = Math.max(var28 * 5, 1); i > 0; i--) {
                            var15 = GameEngine.randomRange(0, u_i_dP);
                            if (u_ab_o[var15] < 0 && u_b_c < u_i_dP) {
                                u_ab_o[var15] = 17;
                                u_as_l[var15] = (short)GameEngine.randomRange(0, 0 + u_i_fa);
                                u_as_m[var15] = (short)GameEngine.randomRange(0, 0 + u_i_fb);
                                if (var27 < 15) {
                                    u_ab_p[var15] = (byte)GameEngine.randomRange(0, 2);
                                    u_ab_q[var15] = 0;
                                } else {
                                    if (u_as_m[var15] < UIfc_a.u_i_h || u_as_m[var15] > DeviceConfig.screenHeight - UIfc_a.u_i_h) {
                                        u_ab_p[var15] = 2;
                                    } else if (u_as_l[var15] >= UIfc_a.u_i_i && u_as_l[var15] <= DeviceConfig.screenWidth - UIfc_a.u_i_i) {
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
            var1 -= u_i_as;
        }

        return var1;
    }

    static int getRightRoadEdge(int var0) {
        int roadHalfWidth2 = roadHalfWidth;
        if ((segmentRoadFlags[var0] >>> 1 & 1) != 0) {
            roadHalfWidth2 -= laneWidth;
        }

        if ((segmentRoadFlags[var0] >>> 4 & 3) != 0) {
            roadHalfWidth2 += u_i_as;
        }

        return roadHalfWidth2;
    }

    static boolean maybeMoveLaterallyWithWalls(int var0, int var1, int var2, int var3, int var4, boolean var5) {
        int var6 = 0;
        int var7 = 0;
        byte var8 = 0;
        boolean var9 = false;
        int var10 = -roadHalfWidth - u_i_as - cameraDistanceBehind;
        int var11 = roadHalfWidth + u_i_as + cameraDistanceBehind;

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

    private static void um_g_317(int var0, int var1, int var2, int var3) {
        boolean var4 = false;
        int var5 = var3;
        int var6 = u_i_dV;
        int var7 = u_i_dV;
        var3 = u_i_dU;
        var2 = var2;
        var1 = var1;
        var0 = var0;
        int var8 = 0;
        int var9 = 0;
        int[][] ints = u_aaai_e[var0];

        for (int var11 = 0; var11 <= 36; var11++) {
            int var12 = var11 % 36;
            int var13 = (GameEngine.u_i_c >> 4) + ints[0][var12];
            int var14 = ints[1][var12];
            int var15 = ints[2][var12];
            var12 = GameEngine.fixedMultiply(var14, GameEngine.cos(var13 - GameEngine.ANGLE_90));
            var15 = var15;
            var13 = GameEngine.fixedMultiply(var14, GameEngine.cos(var13));
            int var16 = GameEngine.fixedMultiply(var15, GameEngine.cos(u_i_dW));
            var15 = u_i_dW;
            var16 = GameEngine.subtractInt(var16, GameEngine.fixedMultiply(var13, GameEngine.cos(u_i_dW - GameEngine.ANGLE_90)));
            var15 = u_i_dW;
            var15 = GameEngine.addInt(
                GameEngine.fixedMultiply(var16, GameEngine.cos(u_i_dW - GameEngine.ANGLE_90)), GameEngine.fixedMultiply(var13, GameEngine.cos(u_i_dW))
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

    private static void um_ah_218() {
        while (u_i_bd < 92 && !u_az_c[u_i_bd << 2]) {
            u_i_bd++;
            u_i_bg++;
        }

        if (u_i_bd < 92) {
            int var0 = 0;
            var0 = u_i_bd;
            u_aoi_b[var0] = loadSpriteSimple(var0, false, 0, -1);
            u_i_bd++;
            u_i_bc--;
        } else {
            u_i_bd = 0;
            GameEngine.closePackStream();
        }
    }

    private static void prepareRaceSprites() {
        for (int var0 = 0; var0 < 92; var0++) {
            if (u_az_c[var0 << 2]) {
                if (u_az_c[(var0 << 2) + 1]) {
                    UCls_c.um_a_112(var0, 0, null, 4, true, true);
                } else if (u_az_c[(var0 << 2) + 2]) {
                    AnimatedSprite sprite;
                    int var2 = (sprite = u_aoi_b[var0]).um_a_62();

                    for (int var3 = 0; var3 < var2; var3++) {
                        UCls_c.um_a_113(var0, var3, null, true, false);
                    }
                } else {
                    AnimatedSprite sprite2;
                    int var5 = (sprite2 = u_aoi_b[var0]).um_a_62();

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
                u_i_af = -u_aas_f[var2][1] + var3;
                u_i_ag = -u_aas_f[var2][0] + var3;
            } else {
                var3 = ((getRightLaneBlockEdge(var1)));
                u_i_af = u_aas_f[var2][0] + var3;
                u_i_ag = u_aas_f[var2][1] + var3;
            }

            return true;
        } else {
            return false;
        }
    }

    private static void drawSceneryObjectIfVisible(int var0, int var1, int var2) {
        if (segmentRoadsideImage[(slotSegmentIndex[var1] << 1) + 1] != 6) {
            um_h_325(var0, var1, var2, var0 & 3072);
        }
    }

    public static boolean isEventObjectForCurrentVariant(int var0) {
        var0 = (var0 & 3840) >> 8;
        byte var1 = 0;
        return raceVariantIndex[var1] == var0;
    }

    public static int um_s_373(int var0) {
        var0 &= 255;
        byte var1 = 0;
        int[][] ints = eventExtraInts[raceTrackIndex[var1]];
        var1 = 0;
        int var3;
        return ((var3 = ints[raceVariantIndex[var1]][var0]) & 32768) != 0 ? playerRacer.lap : (var3 & 28672) >> 12;
    }

    private static void um_h_325(int var0, int var1, int var2, int var3) {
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

        int var14 = u_ai_aY[var4];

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
                            var31 = var30 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aT[var1] : u_ai_aU[var1]);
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

                                        UCls_c.um_a_71(var42 >> 8 & 0xFF);
                                        if (var51 == var48 && var48 == var45) {
                                            int var65 = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var39;
                                            int var66 = Math.abs(var38) * var65 / UCls_c.um_a_99(var42 & 0xFF, 0, 0, GameEngine.FIXED_ONE, true);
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

                                            UCls_c.um_a_96(var67, 0, var66, var68, var57, var63 ? 1 : 0, true, 0, false);
                                        } else {
                                            UCls_c.um_a_91(var42 & 0xFF, 0, var56, var58, var57, var59, var60, var61, var63 ? 1 : 0, true);
                                        }

                                        UCls_c.um_a_63();
                                    }
                                }
                            } else {
                                int var72 = 0;
                                if (var51 > k_i_dI) {
                                    var72 = (var51 - k_i_dI << 8) / (15360 - k_i_dI);
                                }

                                if (var72 != 0) {
                                    if ((var41 & 512) != 0) {
                                        var42 = blendColors(getSunGlareColorFor(u_i_dZ, (var52 + var49 + var46) / 3, k_i_dG), var42, var72);
                                    } else {
                                        var42 = blendColors(um_j_338(u_i_dZ, (var52 + var49 + var46) / 3), var42, var72);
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
                                        um_b_236(var104, var105, var106, var107, var108, var109);
                                        var106 = var108;
                                        var107 = var109;
                                        var46 = var102 + ((var96 << DeviceConfig.fixedPointShift) / var98 * var101 >> DeviceConfig.fixedPointShift);
                                        var44 = var103 + ((var100 << DeviceConfig.fixedPointShift) / var98 * var101 >> DeviceConfig.fixedPointShift);
                                        var108 = screenCenterX + var46 * maybeCameraPresetParam / 10;
                                        var109 = maybeCameraPreset - var44 * maybeCameraPresetParam / 10;
                                        um_b_236(var104, var105, var106, var107, var108, var109);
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
                                        um_b_236(var119, var120, var121, var122, var123, var124);
                                        var123 = var121;
                                        var124 = var122;
                                        var49 = var117 + ((var110 << DeviceConfig.fixedPointShift) / var112 * var116 >> DeviceConfig.fixedPointShift);
                                        var47 = var118 + ((var114 << DeviceConfig.fixedPointShift) / var112 * var116 >> DeviceConfig.fixedPointShift);
                                        var121 = screenCenterX + var49 * maybeCameraPresetParam / 10;
                                        var122 = maybeCameraPreset - var47 * maybeCameraPresetParam / 10;
                                        um_b_236(var119, var120, var121, var122, var123, var124);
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
                                        um_b_236(var134, var135, var136, var137, var138, var139);
                                        var134 = var138;
                                        var135 = var139;
                                        var46 = var132 + ((var126 << DeviceConfig.fixedPointShift) / var128 * var131 >> DeviceConfig.fixedPointShift);
                                        var44 = var133 + ((var130 << DeviceConfig.fixedPointShift) / var128 * var131 >> DeviceConfig.fixedPointShift);
                                        var138 = screenCenterX + var46 * maybeCameraPresetParam / 10;
                                        var139 = maybeCameraPreset - var44 * maybeCameraPresetParam / 10;
                                        um_b_236(var134, var135, var136, var137, var138, var139);
                                        continue;
                                    }
                                }

                                int var140 = screenCenterX + var52 * maybeCameraPresetParam / var51;
                                int var141 = maybeCameraPreset - var50 * maybeCameraPresetParam / var51;
                                int var142 = screenCenterX + var49 * maybeCameraPresetParam / var48;
                                int var143 = maybeCameraPreset - var47 * maybeCameraPresetParam / var48;
                                int var144 = screenCenterX + var46 * maybeCameraPresetParam / var45;
                                int var145 = maybeCameraPreset - var44 * maybeCameraPresetParam / var45;
                                um_b_236(var140, var141, var142, var143, var144, var145);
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
                        int var154 = var153 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aT[var1] : u_ai_aU[var1]);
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
                                if (u_i_dS == 1) {
                                    var155 = um_j_338(u_i_dZ, (var153 + var154) / 2);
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
                        int var172 = var171 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aT[var1] : u_ai_aU[var1]);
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
                                if (u_i_dS == 1) {
                                    var179 = um_j_338(u_i_dZ, (var171 + var172) / 2);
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
                            int var186 = (var185 = GameEngine.um_a_160(GameEngine.graphics)) + GameEngine.um_c_272(GameEngine.graphics);
                            int var187;
                            int var188 = (var187 = GameEngine.um_b_249(GameEngine.graphics)) + GameEngine.um_d_291(GameEngine.graphics);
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
                                GameEngine.um_c_268(var184, var183, var182, var181);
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
                            var199 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aT[var1]) - var196 + var11 * var192 / 1024 + var8 * (1024 - var192) / 1024;
                            var200 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aT[var1]) - var197 + var11 * var193 / 1024 + var8 * (1024 - var193) / 1024;
                        } else {
                            var199 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aU[var1]) + var196 + var11 * var192 / 1024 + var8 * (1024 - var192) / 1024;
                            var200 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aU[var1]) + var197 + var11 * var193 / 1024 + var8 * (1024 - var193) / 1024;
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
                            int var202 = GameEngine.u_i_c % var0;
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
                            if ((var203 = var196 / UCls_c.um_a_99(var195, 0, 0, GameEngine.FIXED_ONE, true)) > GameEngine.FIXED_ONE) {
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

                            UCls_c.um_a_92(var195, 0, var203, var204, var201, var7 ? 1 : 0, var202, var0, true, false);
                        } else {
                            var194 = 0;
                            int var208;
                            if (((var208 = shorts[11]) & 15) == 2) {
                                int var209 = var208 >> 4;
                                int var210 = u_ai_x[racers[(var209 - 1) / 7].racerId];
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
                            if ((var213 = var196 / UCls_c.um_a_99(var195, var194, 0, GameEngine.FIXED_ONE, true)) > GameEngine.FIXED_ONE) {
                                var201 -= var198 * var191 / var213;
                            } else {
                                var201 -= var198 * var191 >> DeviceConfig.fixedPointShift;
                            }

                            UCls_c.um_a_71(0);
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

                            UCls_c.um_a_96(var195, var194, var213, var214, var201, var7 ? 1 : 0, true, 0, false);
                        }
                    }
                }
            }
        }
    }

    private static void um_b_236(int var0, int var1, int var2, int var3, int var4, int var5) {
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

    private static int um_j_338(int var0, int var1) {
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
        um_g_313(1);
    }

    final void um_f_303() {
        try {
            if (k_z_c) {
                if (gameState != 42) {
                    GameEngine.um_h_319();
                }

                k_z_c = false;
                k_i_e = 0;
                k_i_f = 0;
                um_f_305(0);
            }

            um_f_305(1);
            int screenHeight2 = DeviceConfig.screenHeight;
            int screenWidth2 = DeviceConfig.screenWidth;
            GameEngine.um_b_251(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
            um_f_305(2);
            if (k_z_b) {
                um_f_305(3);
                k_z_b = false;
                k_z_c = true;
                previousGameState = gameState;
                gameState = k_i_d;
                k_i_d = -1;
            }

            Graphics graphics = GameEngine.graphics;
            if (u_i_bl >= 0) {
                String text;
                if ((text = getSoftKeyLabel(u_i_bl)) != null) {
                    u_aoi_c[2].um_a_71(1);
                    AnimatedSprite sprite = u_aoi_c[2];
                    int var5 = u_i_bj;
                    String text2 = text;
                    Graphics g = graphics;
                    sprite.um_a_167(g, text2, 2, var5, 36, true);
                }

                if (u_i_bl == 4 && !isRaceFinished) {
                    AnimatedSprite sprite2 = menuSprites[5];
                    int screenHeight3 = DeviceConfig.screenHeight;
                    Graphics g2 = graphics;
                    sprite2.um_a_164(g2, 0, 2, screenHeight3, 0, 0, 0);
                }
            }

            String text3;
            if (u_i_bk >= 0 && (text3 = getSoftKeyLabel(u_i_bk)) != null) {
                u_aoi_c[2].um_a_71(1);
                AnimatedSprite sprite3 = u_aoi_c[2];
                int var13 = DeviceConfig.screenWidth - 2;
                int var14 = u_i_bj;
                int var15 = var13;
                String text4 = text3;
                Graphics g3 = graphics;
                sprite3.um_a_167(g3, text4, var15, var14, 40, true);
            }

            k_i_e++;
            k_i_f = k_i_f + GameEngine.frameDeltaMs;
            if (!u_z_J) {
                if (u_oy_a != null) {
                    u_oy_a.updateWithoutThread();
                }

                return;
            }

            SoundManager.um_b_221();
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
