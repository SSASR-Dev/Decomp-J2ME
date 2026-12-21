import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;

public final class RacingGame extends GameEngine implements RainConstants, ScreenLayout {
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
    private static boolean u_z_r = false;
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
    private static int[] u_ai_u;
    private static int[] u_ai_v;
    private static int[] u_ai_w;
    private static int u_i_br;
    private static boolean u_z_s;
    private static boolean u_z_t = false;
    static int u_i_d = -1;
    static int engineClassPercent;
    private static long u_j_a;
    private static long u_j_b;
    private static int u_i_bs;
    private static boolean u_z_u;
    private static final int u_i_bt;
    private static int[] u_ai_x = new int[u_i_bt = DeviceConfig.screenWidth];
    private static int u_i_bu;
    private static int u_i_bv;
    private static int u_i_bw;
    private static boolean u_z_v;
    private static int u_i_bx = milliToFixed(500);
    private static String u_str_b;
    private static String u_str_c;
    private static int u_i_by;
    private static int u_i_bz = DeviceConfig.screenHeight - 28;
    private static int[] u_ai_y;
    private static int[] u_ai_z;
    private static int[][] u_aai_c;
    private static int[][] u_aai_d;
    private static boolean u_z_w;
    private static boolean u_z_x;
    private static String u_str_d;
    private static String u_str_e;
    private static boolean u_z_y;
    private static int[] u_ai_A = new int[]{150, 35, 36, 33, 34, 82, 41};
    private static int[] u_ai_B = new int[]{17, 46, 47, 30, 31, 32, 7};
    private static int[] u_ai_C = new int[]{158, 160, 161, 279, 162, 163, 164};
    private static int u_i_bA;
    private static int u_i_bB;
    private static boolean u_z_z;
    private static int u_i_bC;
    private static int u_i_bD;
    private static int u_i_bE;
    private static boolean u_z_A = false;
    private static int[] u_ai_D = new int[]{7, 6};
    private static int[] u_ai_E = new int[]{16, 17};
    private static int[][] u_aai_e = new int[][]{{60, 61, 62, 63, 65, 66}};
    private static String u_str_f;
    private static String[] u_astr_b;
    private static String u_str_g;
    private static int u_i_bF;
    private static int u_i_bG;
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
    private static int[] u_ai_S = new int[]{12, 16};
    private static int u_i_bO;
    private static int u_i_bP;
    private static String u_str_h;
    private static int[] u_ai_T = new int[]{1, 5, 59, 3, 6, 8};
    private static int[] u_ai_U = new int[]{-1, 9, 34, 35, 8, 7};
    private static int[] u_ai_V = new int[]{1, 59, 3, 6, 8};
    private static int[] u_ai_W = new int[]{-1, 34, 35, 8, 7};
    private static int u_i_bQ = 0;
    private static int u_i_bR;
    private static int[] u_ai_X = new int[]{59, 60};
    private static int[] u_ai_Y = new int[]{92, 66, 22};
    private static int[] u_ai_Z = new int[]{66, 22};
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
    private static int[] u_ai_aa = new int[6];
    private static int u_i_bY = 0;
    private static int u_i_bZ;
    private static int u_i_ca;
    private static int u_i_cb;
    private static int u_i_cc;
    private static int u_i_cd;
    private static boolean u_z_H = false;
    private static int[] u_ai_ab = new int[6];
    private static int[] u_ai_ac = new int[6];
    static int[] dynamicRoadObjects;
    private static boolean u_z_I;
    private static int u_i_ce = 120 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int[][] u_aai_h;
    private static int u_i_cf;
    static int[] u_ai_d;
    static boolean u_z_a;
    private static int[][] u_aai_i;
    private static int[][][] u_aaai_c;
    private static int[] u_ai_ad = new int[]{33, 34, 35};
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
    private static int[] u_ai_ae;
    private static int u_i_cg;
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
    private static int u_i_cs = 0 + screenHeight / 2;
    private static int u_i_ct;
    private static int u_i_cu;
    private static int u_i_cv;
    private static int u_i_cw;
    private static int u_i_cx;
    private static int[] u_ai_af;
    private static int u_i_cy = milliToFixed(8000);
    private static SoundManager u_ot_a;
    private static boolean u_z_L;
    private static boolean u_z_M;
    private static int u_i_cz;
    static int u_i_D = 0;
    private static int u_i_cA;
    private static int u_i_cB;
    private static int[] u_ai_ag;
    private static int u_i_cC;
    private static int u_i_cD;
    private static int u_i_cE;
    private static int[] u_ai_ah;
    private static int u_i_cF;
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
    private static int[] cheatCodeKeys = new int[]{7, 9, 7, 15, 16};
    private static boolean debugToggle;
    private static int[] debugCodeKeys = new int[]{7, 9, 7, 15, 16};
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
    static UCls_m[] hazardEffectAnimators;
    static int movingHazardLateralA;
    static int movingHazardLateralB;
    private static int movingHazardSpeedA;
    private static int movingHazardSpeedB;
    static int movingHazardObjectType;
    static int hazardAnimationId;
    private static int[][] u_aai_j;
    private static Image[] u_aimage_a;
    private static Image u_image_a;
    private static int[] u_ai_aw = new int[]{6, 6, 8, 3, 8, 2, 8, 1, 6, 6, 3, 9, 6, 4, 7, 3, 6, 4};
    private static int u_i_dO;
    private static int u_i_dP;
    private static boolean u_z_W;
    static final int u_i_V;
    static final int u_i_W = (u_i_V = milliToFixed(400)) >> 1;
    static int u_i_X;
    static int resultLateral;
    static int resultProgress;
    static int resultSegment;
    static int convertedLateral;
    static int convertedProgress;
    private static int u_i_dQ = 127 << DeviceConfig.fixedPointShift;
    private static int u_i_dR = 332 << DeviceConfig.fixedPointShift;
    private static int u_i_dS = 332 << DeviceConfig.fixedPointShift;
    private static int u_i_dT = 67 * GameEngine.ANGLE_FULL_CIRCLE / 360;
    private static int u_i_dU = u_i_dS / 2;
    private static int[][][] u_aaai_e;
    private static int u_i_dV;
    private static Image u_image_b = null;
    private static Graphics u_graphics_b = null;
    public static int sceneryRangeMin;
    public static int sceneryRangeMax;
    private static int u_i_dW;
    private static int u_i_dX;
    private static boolean u_z_X;
    private static int u_i_dY;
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
    static int shoulderWidth;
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
    private static int[] u_ai_aD;
    private static int[] u_ai_aE;
    private static int[] u_ai_aF;
    private static int[] u_ai_aG;
    private static short[] u_as_n;
    private static RaceEntity[][] u_aaop_a;
    private static int u_i_el;
    private static int[] u_ai_aH;
    private static int[] u_ai_aI;
    private static int[] u_ai_aJ;
    private static int[] u_ai_aK;
    private static int[] u_ai_aL;
    private static int[] u_ai_aM;
    private static int u_i_em;
    private static int[] u_ai_aN;
    private static short[][][] u_aaas_b;
    private static short[][] u_aas_f;
    private static int u_i_en;
    private static int[] u_ai_aO;
    private static int[][] u_aai_x;
    private static byte[] u_ab_o;
    private static int u_i_eo;
    private static int[] u_ai_aP;
    private static int[] u_ai_aQ;
    private static int[] u_ai_aR;
    static byte[] u_ab_b;
    static int u_i_av;
    private static int u_i_ep;
    private static byte[] u_ab_p;
    private static short[] u_as_o;
    static short[] segmentObjects;
    static byte[] itemBoxCollectedMask;
    static byte[] ringCollectedMask;
    static int[] segmentHazardHit;
    private static byte[] segmentSurfaceStyle;
    private static byte[] maybeSegmentByteS;
    static int[] slotHeading;
    static byte[] segmentRoadsideImage;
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
    private static int u_i_eB;
    private static int u_i_eC;
    private static int u_i_eD;
    private static int u_i_eE;
    private static int u_i_eF;
    private static int u_i_eG;
    private static int u_i_eH;
    private static int[] u_ai_aS;
    private static int u_i_eI;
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
    private static int[] u_ai_aU;
    private static boolean[] u_az_b;
    private static boolean[] u_az_c;
    static int[] u_ai_r;
    static AnimatedSprite u_oi_a;
    static int[] u_ai_s;
    static int u_i_aA;
    private static int u_i_eM;
    private static int u_i_eN;
    private static long u_j_d;
    static int u_i_aB = -1;
    static int driftCameraYaw;
    private static int u_i_eO;
    static int u_i_aD;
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
    private static int u_i_fc;
    static boolean isRaceFinished;
    private static boolean u_z_aa;
    private static int[] u_ai_aV;
    private static int[] u_ai_aW;
    private static int u_i_fd;
    private static boolean u_z_ab;
    private static int u_i_fe;
    private static int u_i_ff;
    private static boolean u_z_ac;
    private static int u_i_fg;
    private static int u_i_fh;
    private static int u_i_fi;
    private static int u_i_fj;
    private static int u_i_fk;
    static int weatherIntensity;
    private static int u_i_fl;
    private static short[] u_as_p;
    private static int u_i_fm;
    private static boolean u_z_ad = false;
    private static boolean u_z_ae = true;
    private static byte[] u_ab_s;
    private static int u_i_fn;
    private static int u_i_fo;
    private static int[] u_ai_aX = null;
    private static int u_i_fp = 0;
    private static int u_i_fq = 0;
    private static String u_str_l = "";
    private static String u_str_m = "";
    private static String u_str_n = "";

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

    private static void um_e_300(int var0) {
        k_i_d = var0;
        k_z_b = true;
    }

    private static void um_f_309(int var0) throws Exception {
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
                        um_T_51();
                        saveGameData();
                        boolean var3 = false;
                    } else if (bytes[0] != SaveRecordLayout.RECORD_SIZE) {
                        um_T_51();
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
                    u_az_a = new boolean[60];
                    u_ai_aU = new int[60];
                    u_az_c = new boolean[368];
                    u_az_b = new boolean[23];
                    GameEngine.um_a_154("/1", 0, 1);
                    String text = "UTF-8";
                    GameEngine.u_str_a = "UTF-8";
                    u_aimage_b = new Image[20];
                    u_aoi_c = new AnimatedSprite[6];
                    menuSprites = new AnimatedSprite[60];
                    u_aoi_b = new AnimatedSprite[92];
                    initSoundSystem();
                    boolean var9 = false;
                    u_z_s = false;
                    boolean var10 = false;
                    useShortThousands = false;
                    useColonSeparator = false;
                    useShortThousands = false;
                    useColonSeparator = false;
                    u_z_e = false;
                    u_z_Y = false;
                    u_i_eT = 0;
                    u_i_eU = 0;
                    u_i_eV = 0;
                    u_i_eW = 0;
                    u_i_eX = DeviceConfig.screenWidth;
                    u_i_eY = DeviceConfig.screenHeight;
                    u_i_fa = 0;
                    u_i_fb = 0;
                    u_i_eZ = 0 + u_i_eY;
                    u_aai_h = new int[10][2];
                    u_i_cf = 0;
                    UCls_c.um_a_188(false);
                    UCls_c.um_a_65();
                    KCls_v.km_a_260(true);
                    KCls_v.km_b_407();
                    u_as_a = new short[48];
                }

                if (var1 == 1) {
                    u_str_k = "/EN";
                    um_g_317(2);
                }
                break;
            case 2:
                int var11 = var0;
                if (var0 == 0) {
                    GameEngine.um_a_148("/9");
                    menuSprites[0] = loadSpriteImpl(0, 1, 255, true, true);
                    GameEngine.um_i_331();
                    readSoundQuestionProperty();
                    u_z_Y = true;
                    u_z_w = false;
                    um_b_233(-1, -1);
                }

                if (var11 == 1) {
                    if (k_i_f > 12000 && u_z_w) {
                        if (!hasSoundQuestion) {
                            u_z_x = true;
                            boolean var12 = true;
                            u_z_s = true;
                            um_a_79(4, 5);
                            um_g_317(4);
                        } else {
                            um_g_317(3);
                        }
                    }

                    if (!u_z_Y && !u_z_w) {
                        if (menuSprites[2] == null || menuSprites[3] == null || menuSprites[5] == null) {
                            GameEngine.um_a_148("/9");
                            menuSprites[2] = loadSpriteImpl(2, 1, 255, false, false);
                            menuSprites[3] = loadSpriteImpl(3, 1, 255, true, true);
                            menuSprites[5] = loadSpriteImpl(5, 1, 255, true, true);
                            menuSprites[6] = loadSpriteImpl(6, 1, 255, true, true);
                            GameEngine.um_i_331();
                        }

                        u_ai_r = AnimatedSprite.sharedDecodeBuffer;
                        GameEngine.um_a_151(u_str_k, 0);
                        (u_astr_a = new String[4])[0] = GameEngine.um_b_228(1);
                        u_astr_a[1] = GameEngine.um_b_228(0);
                        u_astr_a[2] = GameEngine.um_b_228(2);
                        u_astr_a[3] = GameEngine.um_b_228(5);
                        if (u_aoi_c[0] == null) {
                            GameEngine.um_a_148("/4");
                            u_aoi_c[0] = loadSpriteImpl(0, 15, 255, true, true);
                            u_aoi_c[2] = loadSpriteImpl(2, 15, 255, true, true);
                            u_aoi_c[0].um_c_265(0);
                            u_aoi_c[2].um_c_265(0);
                            short[] shorts = (short[])GameEngine.um_a_69(3);
                            u_aoi_c[0].um_a_213(shorts);
                            shorts = (short[])GameEngine.um_a_69(5);
                            u_aoi_c[2].um_a_213(shorts);
                            GameEngine.um_i_331();
                        }

                        u_z_w = true;
                    }
                }

                if (var11 == 2 && (u_z_Y || GameEngine.hasJustResumed || k_i_f > 3500)) {
                    if (k_i_f < 7000) {
                        GameEngine.graphics.setColor(0);
                        int screenHeight2 = DeviceConfig.screenHeight;
                        int screenWidth2 = DeviceConfig.screenWidth;
                        GameEngine.um_c_278(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
                        int var16 = 0;
                        if (k_i_f > 3500) {
                            int var17 = 16777215;
                            GameEngine.graphics.setColor(var17);
                            var16 = DeviceConfig.screenHeight;
                            int screenWidth3 = DeviceConfig.screenWidth;
                            GameEngine.um_c_278(GameEngine.graphics, 0, 0, screenWidth3, var16);
                            var16 = 1;
                        }

                        AnimatedSprite sprite = menuSprites[0];
                        Graphics graphics = GameEngine.graphics;
                        int var21 = (DeviceConfig.screenWidth >> 1) - (menuSprites[0].um_f_308(var16) >> 1);
                        int var22 = (DeviceConfig.screenHeight >> 1) - (menuSprites[0].um_g_316(var16) >> 1);
                        int var23 = var21;
                        byte var24 = (byte)var16;
                        Graphics g = graphics;
                        sprite.um_a_167(g, var24, var23, var22, 0, 0, 0);
                    } else if (k_i_f < 10000) {
                        GameEngine.graphics.setColor(0);
                        int screenHeight3 = DeviceConfig.screenHeight;
                        int screenWidth4 = DeviceConfig.screenWidth;
                        GameEngine.um_c_278(GameEngine.graphics, 0, 0, screenWidth4, screenHeight3);
                        u_aoi_c[2].um_d_285(1);
                        short[] shorts2 = u_aoi_c[2].um_a_153(GameEngine.um_b_228(9), screenWidth - 20);
                        AnimatedSprite sprite2;
                        (sprite2 = u_aoi_c[2]).u_i_c = 25;
                        AnimatedSprite sprite3 = u_aoi_c[2];
                        Graphics graphics2 = GameEngine.graphics;
                        String text2 = GameEngine.um_b_228(9);
                        int var33 = u_i_cs;
                        int screenCenterX2 = screenCenterX;
                        short[] shorts3 = shorts2;
                        String text3 = text2;
                        Graphics g2 = graphics2;
                        sprite3.um_a_171(g2, text3, shorts3, screenCenterX2, var33, 0, -1, 3, -1);
                    } else {
                        GameEngine.graphics.setColor(0);
                        int screenHeight4 = DeviceConfig.screenHeight;
                        int screenWidth5 = DeviceConfig.screenWidth;
                        GameEngine.um_c_278(GameEngine.graphics, 0, 0, screenWidth5, screenHeight4);
                        u_aoi_c[2].um_d_285(1);
                        short[] shorts4 = u_aoi_c[2].um_a_153(GameEngine.um_b_228(10), screenWidth - 20);
                        AnimatedSprite sprite4;
                        (sprite4 = u_aoi_c[2]).u_i_c = 25;
                        AnimatedSprite sprite5 = u_aoi_c[2];
                        Graphics graphics3 = GameEngine.graphics;
                        String text4 = GameEngine.um_b_228(10);
                        int var45 = u_i_cs;
                        int screenCenterX3 = screenCenterX;
                        short[] shorts5 = shorts4;
                        String text5 = text4;
                        Graphics g3 = graphics3;
                        sprite5.um_a_171(g3, text5, shorts5, screenCenterX3, var45, 0, -1, 3, -1);
                    }

                    u_z_Y = false;
                }

                if (var11 == 3) {
                    um_k_347(0);
                }
                break;
            case 3:
                int var50 = var0;
                if (var0 == 0) {
                    u_aoi_c[2].um_c_260();
                    GameEngine.um_a_151(u_str_k, 2);
                    byte var51 = 9;
                    um_f_312(9, -1);
                    um_a_128(2, u_ai_D);
                    um_b_233(1, -1);
                    GameEngine.um_a_148("/9");
                    if (menuSprites[4] == null) {
                        um_a_122(4, true);
                    }

                    GameEngine.um_i_331();
                    u_z_x = false;
                    u_z_Y = true;
                }

                if (var50 == 1) {
                    int justReleasedKey = GameEngine.getJustReleasedKey();
                    if (GameEngine.hasJustResumed) {
                        u_z_x = false;
                    }

                    if (justReleasedKey == 1 || justReleasedKey == 2 || justReleasedKey == 8 || justReleasedKey == 14) {
                        u_z_x = !u_z_x;
                        u_z_Y = true;
                    }

                    if (justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11) {
                        boolean var53 = u_z_x;
                        u_z_s = u_z_x;
                        um_a_110(0, 20, false, 0);
                        um_a_79(4, 5);
                        um_g_317(4);
                    }
                }

                boolean var54;
                if (var50 == 2 && (var54 = u_z_Y | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite6 = menuSprites[4];
                    Graphics graphics4 = GameEngine.graphics;
                    sprite6.um_a_167(graphics4, 0, 0, 0, 0, 0, 0);
                    sprite6 = menuSprites[4];
                    Graphics graphics5 = GameEngine.graphics;
                    sprite6.um_a_167(graphics5, 1, 0, 0, 0, 0, 0);
                    drawPopup(u_z_x ? 1 : 0, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_Y = false;
                }
                break;
            case 4:
                int var58 = var0;
                if (var0 == 0) {
                    showOnDisplay();
                    u_aoi_c[2].um_c_260();
                    um_b_233(-1, -1);
                    if ((u_i_bh & 8) != 0) {
                        GameEngine.um_j_338();
                        GameEngine.um_a_151(u_str_k, 2);
                        GameEngine.um_i_331();
                        if (u_z_B) {
                            um_b_246(u_aai_g[u_as_a[16]][u_i_bH], true);
                        } else if (u_i_bS > 0) {
                            um_b_246(u_i_bS, false);
                        }
                    }

                    GameEngine.um_a_148("/9");
                    if (menuSprites[23] == null) {
                        um_a_122(23, true);
                    }

                    if (menuSprites[7] == null) {
                        um_a_122(7, true);
                    }

                    if (menuSprites[4] == null) {
                        um_a_122(4, true);
                    }

                    if ((u_i_bh & 2) != 0 || (u_i_bh & 8) != 0) {
                        um_k_347(9);
                        um_a_122(9, false);
                        int[] ints = AnimatedSprite.um_a_129(4, (int[])menuSprites[9].um_a_69(0));
                        menuSprites[9].um_a_128(1, ints);
                        menuSprites[9].u_i_d++;
                    }

                    GameEngine.um_i_331();
                    u_ai_r = AnimatedSprite.sharedDecodeBuffer;
                    if (u_aoi_c[0] == null) {
                        GameEngine.um_a_148("/4");
                        u_aoi_c[0] = loadSpriteImpl(0, 15, 255, true, true);
                        short[] shorts6 = (short[])GameEngine.um_a_69(3);
                        u_aoi_c[0].um_a_213(shorts6);
                        u_aoi_c[0].um_c_265(0);
                        GameEngine.um_i_331();
                    }

                    GameEngine.um_j_338();
                    GameEngine.um_a_151(u_str_k, 1);
                    u_str_d = GameEngine.um_b_228(0);
                    u_str_e = GameEngine.um_b_228(1);
                    GameEngine.um_i_331();
                    int var61 = u_i_bh;
                    u_z_q = false;
                    u_i_bg = 0;
                    u_i_bc = 0;
                    u_i_bd = 0;
                    u_i_bb = var61;
                    u_i_be = getLoadStepCount(var61);
                    int var62 = u_i_bb;
                    u_i_bf = (u_i_bb & 2) != 0 ? 223 : ((var62 & 4) != 0 ? 138 : ((var62 & 8) != 0 ? 223 : 0));
                    um_u_383();
                    u_z_Y = true;
                }

                if (var58 == 3) {
                    um_k_347(23);
                    u_i_bh = 0;
                    u_str_d = null;
                    u_str_e = null;
                }

                if (var58 == 1) {
                    if ((u_i_bb & 2) != 0) {
                        um_b_258(false);
                    } else if ((u_i_bb & 8) != 0) {
                        um_b_258(true);
                    } else if ((u_i_bb & 4) != 0) {
                        um_K_31();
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

                        um_g_318(milliToFixed(GameEngine.frameDeltaMs));
                        u_z_Y = true;
                        int var63;
                        if ((var63 = GameEngine.getJustReleasedKey()) == 5 || var63 == 11) {
                            pushOrRewindToState(u_i_bi);
                            if (u_i_bi == 40 || u_i_bi == 41) {
                                menuSprites[4].um_b_225();
                                um_k_347(4);
                                menuSprites[7].um_b_225();
                                um_k_347(7);
                                menuSprites[9].um_b_225();
                                um_k_347(9);
                            }
                        }
                    }
                }

                if (var58 == 2) {
                    int var64 = ((menuSprites[4] == null && menuSprites[7] == null) ? 1 : 0);
                    int var65 = ((u_z_Y | GameEngine.hasJustResumed && (var64 == 0)) ? 1 : 0);
                    int screenHeight5 = DeviceConfig.screenHeight;
                    int screenWidth6 = DeviceConfig.screenWidth;
                    GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth6, screenHeight5);
                    if (!u_z_q || u_i_bi != 38 && u_i_bi != 5 && u_i_bi != 6 && u_i_bi != 17) {
                        if (((var65) != 0)) {
                            AnimatedSprite sprite7 = menuSprites[4];
                            Graphics graphics6 = GameEngine.graphics;
                            sprite7.um_a_167(graphics6, 0, 0, 0, 0, 0, 0);
                            sprite7 = menuSprites[4];
                            Graphics graphics7 = GameEngine.graphics;
                            sprite7.um_a_167(graphics7, 1, 0, 0, 0, 0, 0);
                            if (u_z_q) {
                                if (um_a_66()) {
                                    u_aoi_c[2].um_d_285(0);
                                    sprite7 = u_aoi_c[2];
                                    String text6 = u_str_e;
                                    Graphics graphics8 = GameEngine.graphics;
                                    sprite7.um_a_170(graphics8, text6, 5, 224, 36, true);
                                }
                            } else {
                                u_aoi_c[0].um_d_285(0);
                                sprite7 = u_aoi_c[0];
                                String text7 = u_str_d;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite7.um_a_170(graphics9, text7, 5, 224, 36, true);
                            }

                            u_z_Y = false;
                        }

                        int var75 = u_i_bf == 0 ? 100 : u_i_bf;
                        if (((u_i_bh & 2) != 0 || (u_i_bh & 8) != 0) && (var65 != 0)) {
                            byte var76 = 0;
                            int var77 = raceThumbnailFrame[var76];
                            AnimatedSprite sprite8 = menuSprites[7];
                            var65 = screenCenterX;
                            Graphics graphics10 = GameEngine.graphics;
                            sprite8.um_a_167(graphics10, 0, var65, 0, 0, 0, 0);
                            if (u_z_B) {
                                if (u_i_bH == 2) {
                                    menuSprites[9].um_d_285(0);
                                    int var80 = 16711680;
                                    GameEngine.graphics.setColor(var80);
                                    sprite8 = menuSprites[9];
                                    int var81 = u_aai_g[u_as_a[16]][0];
                                    Graphics graphics11 = GameEngine.graphics;
                                    sprite8.um_a_167(graphics11, var81, 55, 35, 0, 0, 0);
                                    if (u_i_bH > 0) {
                                        GameEngine.um_d_292(55, 35, 95, 47);
                                    }

                                    sprite8 = menuSprites[9];
                                    var58 = u_aai_g[u_as_a[16]][1];
                                    Graphics graphics12 = GameEngine.graphics;
                                    sprite8.um_a_167(graphics12, var58, 115, 40, 0, 0, 0);
                                    if (u_i_bH > 1) {
                                        GameEngine.um_d_292(115, 40, 95, 47);
                                    }

                                    sprite8 = menuSprites[9];
                                    int var84 = u_aai_g[u_as_a[16]][u_i_bH];
                                    int var85 = 55 + u_i_bH * 60;
                                    var65 = 35 + u_i_bH * 5;
                                    var64 = var85;
                                    var58 = var84;
                                    Graphics graphics13 = GameEngine.graphics;
                                    sprite8.um_a_167(graphics13, var58, var64, var65, 0, 0, 0);
                                } else {
                                    menuSprites[9].um_d_285(u_i_bH == 2 ? 0 : 1);
                                    sprite8 = menuSprites[9];
                                    var64 = u_aai_g[u_as_a[16]][2];
                                    Graphics graphics14 = GameEngine.graphics;
                                    sprite8.um_a_167(graphics14, var64, 175, 45, 0, 0, 0);
                                    menuSprites[9].um_d_285(u_i_bH > 1 ? 0 : 1);
                                    sprite8 = menuSprites[9];
                                    var77 = u_aai_g[u_as_a[16]][1];
                                    Graphics graphics15 = GameEngine.graphics;
                                    sprite8.um_a_167(graphics15, var77, 115, 40, 0, 0, 0);
                                    int var89 = 16711680;
                                    GameEngine.graphics.setColor(var89);
                                    if (u_i_bH > 1) {
                                        GameEngine.um_d_292(115, 40, 95, 47);
                                    }

                                    menuSprites[9].um_d_285(0);
                                    sprite8 = menuSprites[9];
                                    var58 = u_aai_g[u_as_a[16]][0];
                                    Graphics graphics16 = GameEngine.graphics;
                                    sprite8.um_a_167(graphics16, var58, 55, 35, 0, 0, 0);
                                    if (u_i_bH > 0) {
                                        GameEngine.um_d_292(55, 35, 95, 47);
                                    }

                                    menuSprites[9].um_d_285(0);
                                    sprite8 = menuSprites[9];
                                    int var91 = u_aai_g[u_as_a[16]][u_i_bH];
                                    int var92 = 55 + u_i_bH * 60;
                                    int var93 = 35 + u_i_bH * 5;
                                    var77 = var92;
                                    var65 = var91;
                                    Graphics graphics17 = GameEngine.graphics;
                                    sprite8.um_a_167(graphics17, var65, var77, var93, 0, 0, 0);
                                }
                            } else {
                                menuSprites[9].um_d_285(0);
                                sprite8 = menuSprites[9];
                                byte var95 = (byte)var77;
                                Graphics graphics18 = GameEngine.graphics;
                                sprite8.um_a_167(graphics18, var95, 110, 35, 0, 0, 0);
                            }

                            int var97 = u_aai_i[getDriverField(u_i_bM, 0)][3];
                            if (menuSprites[var97] != null) {
                                u_aoi_c[0].um_d_285(0);
                                sprite8 = u_aoi_c[0];
                                byte var98 = 0;
                                String text8 = raceTrackNames[var98];
                                int var100 = DeviceConfig.screenWidth >> 1;
                                String text9 = text8;
                                Graphics graphics19 = GameEngine.graphics;
                                sprite8.um_a_170(graphics19, text9, var100, 10, 17, true);
                                int[] ints2 = new int[4];
                                menuSprites[var97].um_a_209(ints2, 0, 0, 0, 0);
                                sprite8 = menuSprites[var97];
                                Graphics graphics20 = GameEngine.graphics;
                                sprite8.um_a_167(graphics20, 0, 180, 200, 0, 0, 0);
                                sprite8 = menuSprites[7];
                                Graphics graphics21 = GameEngine.graphics;
                                sprite8.um_a_167(graphics21, 1, 0, 92, 0, 0, 0);
                                menuSprites[7].um_a_113(1, 0, ints2, 0);
                                u_aoi_c[1].um_d_285(1);
                                sprite8 = u_aoi_c[1];
                                int var106 = ints2[2] - ints2[0] >> 1;
                                String text10 = u_str_f;
                                Graphics graphics22 = GameEngine.graphics;
                                sprite8.um_a_170(graphics22, text10, var106, 94, 17, true);
                            }

                            u_aoi_c[2].um_d_285(1);
                            short[] shorts7 = u_aoi_c[2].um_a_153(u_str_g, 150);
                            sprite8 = u_aoi_c[2];
                            Graphics graphics23 = GameEngine.graphics;
                            String text11 = u_str_g;
                            int var112 = 80 + (110 - shorts7[0] * u_aoi_c[2].um_d_280() >> 1);
                            short[] shorts8 = shorts7;
                            String text12 = text11;
                            Graphics g4 = graphics23;
                            sprite8.um_a_171(g4, text12, shorts8, 155, var112, 0, -1, 24, -1);
                        }

                        AnimatedSprite sprite9 = menuSprites[23];
                        int var117;
                        if ((var117 = 320 * u_i_bg / var75) > 320) {
                            var117 = 320;
                        }

                        GameEngine.graphics.setColor(0);
                        GameEngine.um_c_278(GameEngine.graphics, 0, 226, 320, 14);
                        int var118 = var117;
                        GameEngine.um_b_255(GameEngine.graphics, 0, 228, var118, 10);
                        int var119 = var117 - 320;
                        Graphics graphics24 = GameEngine.graphics;
                        sprite9.um_a_167(graphics24, 0, var119, 228, 0, 0, 0);
                        int screenHeight6 = DeviceConfig.screenHeight;
                        int screenWidth7 = DeviceConfig.screenWidth;
                        GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth7, screenHeight6);
                    }
                }
                break;
            case 5:
                int var123 = var0;
                if (var0 == 0) {
                    um_u_383();
                    u_z_Y = true;
                    boolean var124 = false;
                    byte var125 = 5;
                    boolean var126 = false;
                    um_a_110(0, var125, var124, 0);
                    saveGameData();
                    unusedSavedByte15 = 100000;
                }

                if (var123 == 1) {
                    int justReleasedKey2 = GameEngine.getJustReleasedKey();
                    um_g_318(milliToFixed(GameEngine.frameDeltaMs));
                    if (u_z_y != um_a_66()) {
                        u_z_y = !u_z_y;
                        u_z_Y = true;
                    }

                    if (justReleasedKey2 == 5 || justReleasedKey2 == 11) {
                        um_g_317(6);
                    }
                }

                if (var123 == 2 && u_z_Y) {
                    AnimatedSprite sprite10 = menuSprites[1];
                    Graphics graphics25 = GameEngine.graphics;
                    sprite10.um_a_167(graphics25, 0, 0, 0, 0, 0, 0);
                    if (u_z_y) {
                        u_aoi_c[0].um_d_285(2);
                        sprite10 = u_aoi_c[0];
                        Graphics graphics26 = GameEngine.graphics;
                        String text13 = GameEngine.um_b_228(22);
                        int var132 = DeviceConfig.screenWidth >> 1;
                        var123 = UIfc_w.u_i_b;
                        int var133 = var132;
                        String text14 = text13;
                        Graphics g5 = graphics26;
                        sprite10.um_a_170(g5, text14, var133, var123, 33, true);
                    }

                    u_z_Y = false;
                }
                break;
            case 6:
                int var136 = var0;
                if (var0 == 0) {
                    um_l_353(7);
                    um_m_358(u_as_a[6]);
                    setScreenTitle(27);
                    um_b_233(1, -1);
                    u_z_Y = true;
                    u_i_bD = 0;
                    u_z_B = false;
                    if (previousGameState == 4 || previousGameState == 46) {
                        boolean var137 = false;
                        byte var138 = 5;
                        boolean var139 = false;
                        um_a_110(0, var138, var137, 0);
                    }

                    um_a_203(u_ai_C);
                }

                if (var136 == 3) {
                    u_as_a[6] = (short)u_i_bm;
                    u_i_bo = 6;
                }

                if (var136 == 1) {
                    if (um_c_261()) {
                        u_z_Y = true;
                        break;
                    }

                    um_X_59();
                    int var140 = -1;
                    if (!InGamePromotion.um_a_66()) {
                        var140 = -3;
                    }

                    if (!InGamePromotion.um_b_226()) {
                        var140 &= -5;
                    }

                    if (u_i_bD > 0) {
                        u_i_bD--;
                    }

                    if (u_i_bA == 0 && !u_z_z && u_i_bD == 0 && handleMenuNavigation(1, var140, 3, 3, false, false)) {
                        u_z_z = true;
                        u_i_bC = 7;
                        u_i_bD = 8;
                    }

                    if (u_z_z) {
                        if (u_i_bD == 0) {
                            u_i_bB = Math.max(-250, u_i_bB - 64);
                        }
                    } else {
                        u_i_bA = Math.max(0, u_i_bA - 64);
                    }

                    if (u_z_z && u_i_bB == -250 && u_i_bC == 1 && u_ai_B[u_i_bm] != -1) {
                        if (u_ai_B[u_i_bm] == 17 && !um_k_348(3)) {
                            um_g_317(45);
                        } else {
                            um_g_317(u_ai_B[u_i_bm]);
                        }
                    }

                    um_x_392();
                }

                if (var136 == 2) {
                    drawMenuList(7, u_ai_A);
                    um_w_389();
                }
                break;
            case 7:
                int var141 = var0;
                if (var0 == 0) {
                    um_n_363(2);
                    um_o_367(0);
                    if (u_z_e) {
                        setScreenTitle(8);
                        um_a_128(2, u_ai_E);
                        byte var142 = 14;
                        um_f_312(14, -1);
                    } else {
                        setScreenTitle(24);
                        um_a_128(2, u_ai_D);
                        byte var143 = 25;
                        um_f_312(25, -1);
                    }

                    um_b_233(1, 2);
                }

                if (var141 == 4) {
                    um_o_367(0);
                }

                if (var141 == 5) {
                    um_o_367(0);
                }

                if (var141 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_367(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_bp == 0) {
                            um_l_351();
                        } else if (u_i_bp == 1) {
                            showOnDisplay();
                            um_g_317(-1);
                        }
                    }
                }

                boolean var144;
                if (var141 == 2 && (var144 = u_z_Y | GameEngine.hasJustResumed)) {
                    if (u_z_e) {
                        switch (u_i_bR) {
                            case 41:
                                um_Z_63();
                                break;
                            case 42:
                            case 43:
                                um_q_371();
                        }
                    } else {
                        drawMenuList(7, u_ai_A);
                    }

                    drawPopup(u_i_bp, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_Y = false;
                }
                break;
            case 8:
                int var145 = var0;
                if (var0 == 0) {
                    um_n_363(2);
                    um_o_367(0);
                    um_f_312(7, 14);
                    um_a_128(2, u_ai_E);
                    um_b_233(1, 2);
                }

                if (var145 == 4) {
                    um_o_367(0);
                }

                if (var145 == 5) {
                    um_o_367(0);
                }

                if (var145 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_367(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_bp == 0) {
                            um_l_351();
                        } else if (u_i_bp == 1) {
                            um_a_79(4, 6);
                            pushOrRewindToState(4);
                            u_z_B = false;
                            u_z_e = false;
                        }
                    }
                }

                boolean var146;
                if (var145 == 2 && (var146 = u_z_Y | GameEngine.hasJustResumed)) {
                    switch (u_i_bR) {
                        case 41:
                            um_Z_63();
                            break;
                        case 42:
                        case 43:
                            um_q_371();
                    }

                    drawPopup(u_i_bp, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_Y = false;
                }
                break;
            case 9:
                int var147 = var0;
                if (var0 == 0) {
                    um_n_363(2);
                    um_o_367(0);
                    setPopupTitle(15);
                    um_a_128(2, u_ai_E);
                    um_b_233(1, 2);
                }

                if (var147 == 4) {
                    um_o_367(0);
                }

                if (var147 == 5) {
                    um_o_367(0);
                }

                if (var147 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_367(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_bp == 0) {
                            um_l_351();
                        } else if (u_i_bp == 1) {
                            isRaceLoaded = false;
                            showOnDisplay();
                            pushOrRewindToState(40);
                        }
                    }
                }

                boolean var148;
                if (var147 == 2 && (var148 = u_z_Y | GameEngine.hasJustResumed)) {
                    switch (u_i_bR) {
                        case 41:
                            um_Z_63();
                            break;
                        case 42:
                        case 43:
                            um_q_371();
                    }

                    drawPopup(u_i_bp, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_Y = false;
                }
                break;
            case 10:
                int var149 = var0;
                if (var0 == 0) {
                    um_n_363(2);
                    um_o_367(0);
                    setScreenTitle(16);
                    setPopupTitle(25);
                    um_a_128(2, u_ai_D);
                    um_b_233(1, 2);
                    u_z_Y = true;
                }

                if (var149 == 4) {
                    um_o_367(0);
                }

                if (var149 == 5) {
                    um_o_367(0);
                }

                if (var149 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_367(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        if (u_i_bp == 1) {
                            um_T_51();
                            initRecordTables();
                            um_o_365();
                            um_n_361();
                            saveGameData();
                        }

                        um_l_351();
                    }
                }

                boolean var150;
                if (var149 == 2 && (var150 = u_z_Y | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite11 = menuSprites[4];
                    Graphics graphics27 = GameEngine.graphics;
                    sprite11.um_a_167(graphics27, 0, 0, 0, 0, 0, 0);
                    sprite11 = menuSprites[4];
                    Graphics graphics28 = GameEngine.graphics;
                    sprite11.um_a_167(graphics28, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    sprite11 = menuSprites[7];
                    int var154 = screenBottom - 32;
                    int screenCenterX4 = screenCenterX;
                    Graphics graphics29 = GameEngine.graphics;
                    sprite11.um_a_167(graphics29, 0, screenCenterX4, var154, 0, 0, 0);
                    drawPopup(u_i_bp, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                    u_z_Y = false;
                }
                break;
            case 12:
                um_r_376(var0);
                break;
            case 14:
                int var157 = var0;
                if (var0 == 0) {
                    um_l_353(um_h_322());
                    um_m_358(u_as_a[14]);
                    setScreenTitle(32);
                    um_b_233(1, 2);
                    u_z_Y = true;
                    u_i_bL = u_i_bM = u_i_bm;
                    u_i_bN = 0;
                    um_a_203(u_ai_F);
                    u_i_bF = 0;
                    u_i_bG = -1;
                }

                if (var157 == 3) {
                    u_as_a[14] = (short)u_i_bm;
                }

                if (var157 == 1) {
                    int var158 = u_i_bm;
                    int var159 = menuSprites[getDriverPortraitSpriteId(u_i_bm)].u_i_d;
                    if (u_i_bF == 0) {
                        boolean var160;
                        int var161 = (var160 = um_i_334(u_i_bm)) ? 7 : 5;
                        int var162 = var160 ? 7 : 5;
                        um_b_233(var160 ? 1 : -1, 2);
                        if (handleMenuInputWithFlag(var159, var161, var162, true) && u_i_bF == 0) {
                            u_i_bu = u_i_bM;
                            u_str_g = GameEngine.um_b_228(272 + GameEngine.randomRange(0, 7));
                            if (u_z_B) {
                                um_g_317(16);
                            } else {
                                um_g_317(12);
                            }
                        } else {
                            u_i_bL = u_i_bM;
                            u_i_bM = u_i_bm;
                            u_i_bN = u_as_c[u_i_bm];
                            if (var158 != u_i_bm) {
                                u_i_bF = 300;
                            }

                            u_i_bG = -1;
                        }

                        boolean keyJustReleased = GameEngine.isKeyJustReleased(1) || GameEngine.isKeyJustReleased(8);
                        boolean keyJustReleased2 = GameEngine.isKeyJustReleased(2) || GameEngine.isKeyJustReleased(14);
                        boolean keyJustReleased3 = GameEngine.isKeyJustReleased(3) || GameEngine.isKeyJustReleased(10);
                        boolean keyJustReleased4 = GameEngine.isKeyJustReleased(4) || GameEngine.isKeyJustReleased(12);
                        boolean var167 = false;
                        int var168 = um_h_322();
                        if (keyJustReleased && u_i_bF == 0) {
                            u_i_bm = (var168 / 2 + u_i_bm) % var168;
                        }

                        if (keyJustReleased2 && u_i_bF == 0) {
                            u_i_bm = (var168 * 3 / 2 + u_i_bm) % var168;
                        }

                        if ((u_i_bm & 1) == 0) {
                            if (keyJustReleased3 && u_i_bF == 0) {
                                var167 = true;
                                u_i_bm++;
                            }
                        } else if (keyJustReleased4 && u_i_bF == 0) {
                            var167 = true;
                            u_i_bm--;
                        }

                        if ((keyJustReleased || keyJustReleased2 || var167) && u_i_bF == 0) {
                            u_z_Y = true;
                            u_i_bL = u_i_bM;
                            u_i_bM = u_i_bm;
                            u_i_bN = u_as_c[u_i_bm];
                            if (var158 != u_i_bm) {
                                u_i_bF = 300;
                            }

                            u_i_bG = 1;
                        }

                        if (!var160) {
                            um_x_392();
                        }
                    } else if ((u_i_bF = u_i_bF - GameEngine.frameDeltaMs) < 0) {
                        u_i_bF = 0;
                    }
                }

                if (var157 == 2) {
                    AnimatedSprite sprite12 = menuSprites[4];
                    Graphics graphics30 = GameEngine.graphics;
                    sprite12.um_a_167(graphics30, 0, 0, 0, 0, 0, 0);
                    sprite12 = menuSprites[4];
                    Graphics graphics31 = GameEngine.graphics;
                    sprite12.um_a_167(graphics31, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    sprite12 = menuSprites[7];
                    var157 = screenBottom - 32;
                    int screenCenterX5 = screenCenterX;
                    Graphics graphics32 = GameEngine.graphics;
                    sprite12.um_a_167(graphics32, 0, screenCenterX5, var157, 0, 0, 0);
                    um_z_398();
                    if (!um_i_334(u_i_bm)) {
                        um_w_389();
                    }
                }
                break;
            case 15:
                int var174 = var0;
                if (var0 == 0) {
                    um_l_353(4);
                    um_m_358(u_as_a[15]);
                    u_i_bD = 0;
                    setScreenTitle(192);
                    um_b_233(1, 2);
                    um_a_203(u_ai_I);
                    u_z_Y = true;
                    if (!isSoundPlaying(0) && previousGameState == 4) {
                        um_b_243(0, 5, false);
                    }
                }

                if (var174 == 3) {
                    u_as_a[15] = (short)u_i_bm;
                    u_i_bo = 15;
                }

                if (var174 == 1) {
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
                            u_i_bB = Math.max(-250, u_i_bB - 64);
                        }
                    } else {
                        u_i_bA = Math.max(0, u_i_bA - 64);
                    }

                    if (u_z_z && u_i_bB == -250 && u_i_bC == 1 && u_ai_H[u_i_bm] != -1) {
                        selectedEventCategory = 0 + u_i_bm + 2;
                        um_g_317(u_ai_H[u_i_bm]);
                    }

                    um_x_392();
                }

                if (var174 == 2) {
                    drawMenuList(4, u_ai_G);
                    um_w_389();
                }
                break;
            case 16:
                stateCupSelect(var0);
                break;
            case 17:
                int var175 = var0;
                if (var0 == 0) {
                    um_l_353(5);
                    um_m_358(u_as_a[17]);
                    u_z_B = false;
                    setScreenTitle(150);
                    um_b_233(1, 2);
                    um_a_203(u_ai_L);
                    u_z_Y = true;
                    u_i_bD = 0;
                    um_u_383();
                    if (!isSoundPlaying(0) && (previousGameState == 4 || previousGameState == 38)) {
                        um_b_243(0, 5, false);
                    }
                }

                if (var175 == 3) {
                    u_as_a[17] = (short)u_i_bm;
                    u_i_bo = 17;
                }

                if (var175 == 1) {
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
                            um_l_351();
                            um_l_351();
                            um_g_317(6);
                        }
                    }

                    if (u_z_z) {
                        if (u_i_bD == 0) {
                            u_i_bB = Math.max(-250, u_i_bB - 64);
                        }
                    } else {
                        u_i_bA = Math.max(0, u_i_bA - 64);
                    }

                    if (u_z_z && u_i_bB == -250 && u_i_bC == 1 && u_ai_K[u_i_bm] != -1) {
                        if (u_i_bm == 1) {
                            selectedEventCategory = 0;
                        } else if (u_i_bm == 2) {
                            selectedEventCategory = 1;
                        } else if (u_i_bm == 0) {
                            selectedEventCategory = 0;
                            u_z_B = true;
                        }

                        if (u_i_bm != 4) {
                            um_g_317(u_ai_K[u_i_bm]);
                        } else {
                            um_R_47();
                            um_a_79(2, 41);
                            um_g_317(4);
                        }
                    }

                    um_x_392();
                    um_g_318(milliToFixed(GameEngine.frameDeltaMs));
                }

                if (var175 == 2) {
                    drawMenuList(5, u_ai_J);
                    um_w_389();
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
                    um_l_353(21);
                    um_m_358(0);
                    setScreenTitle(34);
                    um_b_233(-1, 2);
                    u_i_bO = 50;
                    u_z_Y = true;
                }

                if (var176 == 1) {
                    u_i_bE++;
                    handleMenuInputWithFlag(1, 5, 5, true);
                }

                int var177;
                if (var176 == 2 && ((var177 = ((u_z_Y | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
                    AnimatedSprite sprite13 = menuSprites[4];
                    Graphics graphics33 = GameEngine.graphics;
                    sprite13.um_a_167(graphics33, 0, 0, 0, 0, 0, 0);
                    sprite13 = menuSprites[4];
                    Graphics graphics34 = GameEngine.graphics;
                    sprite13.um_a_167(graphics34, 1, 0, 0, 0, 0, 0);
                    drawTitleBar();
                    GameEngine.setTranslucentFillColor(-1442840576);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, screenWidth, 0 + screenBottom - 64);
                    sprite13 = menuSprites[7];
                    int var181 = screenBottom - 32;
                    int screenCenterX6 = screenCenterX;
                    Graphics graphics35 = GameEngine.graphics;
                    sprite13.um_a_167(graphics35, 0, screenCenterX6, var181, 0, 0, 0);
                    String text15 = GameEngine.um_b_228(var181 = 104 + (u_i_bm << 1));
                    short[] shorts9 = u_aoi_c[2].um_a_153(text15, 281);
                    sprite13 = u_aoi_c[2];
                    int var186 = UIfc_h.u_i_a;
                    short[] shorts10 = shorts9;
                    String text16 = text15;
                    Graphics graphics36 = GameEngine.graphics;
                    sprite13.um_a_171(graphics36, text16, shorts10, var186, 35, 0, -1, 17, -1);
                    int var190;
                    String text17 = GameEngine.um_b_228(var190 = 103 + (u_i_bm << 1));
                    short[] shorts11;
                    if ((shorts11 = u_aoi_c[2].um_a_153(text17, 281))[0] <= 6) {
                        u_i_bO = 50;
                        u_z_Y = false;
                    } else {
                        int var193 = (shorts11[0] - 6) * (u_aoi_c[2].um_d_280() + u_aoi_c[2].um_c_259());
                        GameEngine.graphics.setColor(0);
                        GameEngine.graphics.fillRect(UIfc_h.u_i_c + 140, 50, 4, 96);
                        GameEngine.graphics.setColor(16711680);
                        GameEngine.graphics.fillRect(UIfc_h.u_i_c + 140, 50, 3, 95);
                        var177 = 50 - var193;
                        if (!GameEngine.isKeyHeld(1) && !GameEngine.isKeyHeld(8)) {
                            if ((GameEngine.isKeyHeld(2) || GameEngine.isKeyHeld(14)) && u_i_bO > var177) {
                                u_i_bO--;
                            }
                        } else if (u_i_bO < 50) {
                            u_i_bO++;
                        }

                        int var194 = UIfc_h.u_i_c - 5 + 140;
                        screenCenterX6 = (50 - u_i_bO) * 81 / var193;
                        if (u_i_bO >= 50) {
                            screenCenterX6 = 0;
                        } else if (u_i_bO <= var177) {
                            screenCenterX6 = 83;
                        }

                        sprite13 = menuSprites[5];
                        var193 = screenCenterX6 + 47;
                        int var195 = var194;
                        Graphics graphics37 = GameEngine.graphics;
                        sprite13.um_a_167(graphics37, 0, var194, var193, 2, 0, 0);
                        sprite13 = menuSprites[5];
                        var193 = screenCenterX6 + 47 + 20;
                        Graphics graphics38 = GameEngine.graphics;
                        sprite13.um_a_167(graphics38, 0, var195, var193, 0, 0, 0);
                    }

                    um_e_305(0, 47, DeviceConfig.screenWidth, 96);
                    sprite13 = u_aoi_c[2];
                    int var198 = u_i_bO;
                    int var199 = UIfc_h.u_i_a;
                    short[] shorts12 = shorts11;
                    String text18 = text17;
                    Graphics graphics39 = GameEngine.graphics;
                    sprite13.um_a_171(graphics39, text18, shorts12, var199, var198, 0, -1, 17, -1);
                    byte var203 = -1;
                    switch (var190) {
                        case 113:
                            var203 = 2;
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
                            var203 = 3;
                            break;
                        case 117:
                            var203 = 6;
                            break;
                        case 119:
                            var203 = 7;
                            break;
                        case 121:
                            var203 = 1;
                            break;
                        case 123:
                            var203 = 0;
                            break;
                        case 125:
                            var203 = 4;
                            break;
                        case 127:
                            var203 = 5;
                    }

                    um_e_305(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                    if (var203 >= 0) {
                        sprite13 = menuSprites[25];
                        byte var204 = var203;
                        Graphics graphics40 = GameEngine.graphics;
                        sprite13.um_a_167(graphics40, var204, 145, 166, 0, 0, 0);
                    }

                    u_aoi_c[2].um_d_285(3);
                    numberBuffer.delete(0, numberBuffer.length());
                    numberBuffer.append("< ");
                    numberBuffer.append(u_i_bm + 1);
                    numberBuffer.append("/");
                    numberBuffer.append(21);
                    numberBuffer.append(" >");
                    sprite13 = u_aoi_c[2];
                    Graphics graphics41 = GameEngine.graphics;
                    String text19 = numberBuffer.toString();
                    int var208 = UIfc_h.u_i_b;
                    String text20 = text19;
                    Graphics g6 = graphics41;
                    sprite13.um_a_170(g6, text20, var208, 197, 17, true);
                }
                break;
            case 32:
                stateAbout(var0);
                break;
            case 33:
                um_w_391(var0);
                break;
            case 34:
                stateInGameOptions(var0);
                break;
            case 35:
                um_x_394(var0);
                break;
            case 36:
                um_z_400(var0);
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
                int var211 = var0;
                if (var0 == 0) {
                    um_n_363(2);
                    um_o_367(0);
                    setPopupTitle(26);
                    um_a_128(2, u_ai_D);
                    um_b_233(1, 2);
                    u_z_Y = true;
                }

                if (var211 == 4) {
                    um_o_367(0);
                }

                if (var211 == 5) {
                    um_o_367(0);
                }

                if (var211 == 1) {
                    if (GameEngine.hasJustResumed) {
                        um_o_367(0);
                        k_z_d = false;
                    }

                    if (handlePopupNavigation(7, 7)) {
                        um_l_351();
                        um_P_44(3);
                        saveGameData();
                        if (u_i_bp == 0) {
                            pushOrRewindToState(17);
                        } else {
                            um_R_47();
                            um_a_79(2, 41);
                            um_g_317(4);
                        }
                    }
                }

                boolean var212;
                if (var211 == 2 && (var212 = u_z_Y | GameEngine.hasJustResumed)) {
                    AnimatedSprite sprite14 = menuSprites[4];
                    Graphics graphics42 = GameEngine.graphics;
                    sprite14.um_a_167(graphics42, 0, 0, 0, 0, 0, 0);
                    sprite14 = menuSprites[4];
                    Graphics graphics43 = GameEngine.graphics;
                    sprite14.um_a_167(graphics43, 1, 0, 0, 0, 0, 0);
                    sprite14 = menuSprites[7];
                    int var216 = screenBottom - 32;
                    int screenCenterX7 = screenCenterX;
                    Graphics graphics44 = GameEngine.graphics;
                    sprite14.um_a_167(graphics44, 0, screenCenterX7, var216, 0, 0, 0);
                    drawPopup(u_i_bp, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
                }
                break;
            case 46:
                um_I_27(var0);
                break;
            case 47:
                stateMoreGames(var0);
        }

        if (var0 == 2 && gameState != 33 && gameState != 34) {
            u_i_D++;
            raceFrameCount++;
        }
    }

    public final void um_a_65() {
        if (!k_z_e) {
            k_z_e = true;

            try {
                if (isSoundPlaying(0)) {
                    k_i_g = um_a_64();
                } else {
                    k_i_g = -1;
                }

                um_f_309(5);
                showOnDisplay();
                SoundManager.postRelease(0);
            } catch (Exception e) {
            }

            super.um_a_65();
        }
    }

    public final void um_b_225() {
        if (k_z_e) {
            try {
                if (gameState != 42 && km_g_603(k_i_g)) {
                    boolean var0 = false;
                    int var1 = k_i_g;
                    boolean var2 = false;
                    um_a_110(0, var1, var0, 0);
                }

                um_f_309(4);
            } catch (Exception e) {
            }

            k_z_e = false;
            super.um_b_225();
        }
    }

    private static void um_g_317(int var0) {
        if (stateStackDepth < 32) {
            um_e_300(var0);
            k_ai_c[stateStackDepth++] = var0;
        }
    }

    private static void um_l_351() {
        if (stateStackDepth > 0) {
            um_e_300(k_ai_c[--stateStackDepth - 1]);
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
            um_l_351();
        } else {
            um_g_317(var0);
        }
    }

    static int getStackedState(int var0) {
        return var0 <= 32 && var0 > 0 ? k_ai_c[var0 - 1] : 0;
    }

    private static void um_a_79(int var0, int var1) {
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
            SoundManager.um_b_230(23);
            SoundManager.um_e_300(100);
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

    private static void um_a_112(int var0, int var1, boolean var2, boolean var3) {
        if (var0 >= 0) {
            u_az_a[var0] = true;
            u_ai_aU[var0] = 1;
        }
    }

    private static void um_j_340(int var0) {
        if (var0 >= 0) {
            AnimatedSprite sprite = menuSprites[var0];
            int var2;
            boolean var3 = ((var2 = u_ai_aU[var0]) & 65536) != 0;
            boolean var4 = (var2 & 131072) != 0;
            var2 &= 65535;

            for (int var5 = 0; var2 >> var5 != 0; var5++) {
                if ((var2 >> var5 & 1) != 0 && var3) {
                    sprite.um_a_85(var5, 0, -1, -1);
                }
            }

            if (var2 == 0 && var3) {
                sprite.um_a_85(0, 0, -1, -1);
            }

            if (var3 && var4) {
                if (sprite.u_i_a == u_i_fq) {
                    sprite.um_c_265(-1);
                }

                sprite.um_a_65();
            } else {
                if (var0 != 9 && var0 != 10 && var0 != 37 && var0 != 39 && var0 != 41 && var0 != 45 && var0 != 43 && var0 != 47) {
                    sprite.um_c_265(u_i_fq);
                }
            }
        }
    }

    private static AnimatedSprite um_a_124(int var0, boolean var1, int var2, int var3) {
        AnimatedSprite sprite;
        (sprite = new AnimatedSprite()).um_a_195(GameEngine.um_a_75(var0), 0);
        if (var0 != 9 && var0 != 10 && var0 != 37 && var0 != 39 && var0 != 41 && var0 != 45 && var0 != 43 && var0 != 47 && !u_z_r) {
            sprite.um_c_265(u_i_fq);
        }

        return sprite;
    }

    private static void um_a_122(int var0, boolean var1) {
        menuSprites[var0] = um_a_124(var0, var1, 0, -1);
    }

    private static void um_k_347(int var0) {
        if (var0 >= 0) {
            menuSprites[var0] = null;
        }
    }

    private static void um_b_233(int var0, int var1) {
        u_i_bl = var0;
        u_i_bk = var1;
    }

    private static String getSoftKeyLabel(int var0) {
        return var0 < 4 && var0 > -1 ? u_astr_a[var0] : null;
    }

    private static void um_l_353(int var0) {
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

    private static void um_m_358(int var0) {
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

    private static boolean um_a_106(int var0, int var1, int var2, boolean var3, boolean var4, boolean var5) {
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
                u_i_bO = 50;
            }
        }

        if ((var2 & 2) != 0 && (var5 == 18 || var5 == 5 || var5 == 11)) {
            if (gameState != 33 || (u_ai_af.length != 5 || u_i_bm != 1) && (u_ai_af.length != 6 || u_i_bm != 2)) {
                if ((var3 & 2) != 0 && gameState != 30 && gameState != 34 && (!u_z_t || gameState != 33 || u_i_bm != 0)) {
                    um_a_110(0, 20, false, 15);
                }

                u_i_bE = 0;
                return true;
            } else {
                u_z_Y = true;
                boolean var7;
                if (!(u_z_s = var7 = !u_z_s)) {
                    showOnDisplay();
                } else {
                    um_a_110(0, 20, false, 15);
                }

                return false;
            }
        } else {
            if ((var2 & 4) != 0 && var5 == 19) {
                um_l_351();
                u_i_bE = 0;
            }

            return false;
        }
    }

    private static void um_n_363(int var0) {
        u_i_bp = 0;
        u_i_bq = var0;
    }

    private static void um_a_128(int var0, int[] ints) {
        u_i_cx = var0;
        u_ai_af = ints;
    }

    private static void um_o_367(int var0) {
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
                um_l_351();
            }

            return false;
        } else {
            if ((var1 & 2) != 0) {
                if (gameState != 30 && gameState != 34) {
                    um_a_110(0, 20, false, 0);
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

    private static void um_n_361() throws Exception {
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

    private static void um_o_365() throws Exception {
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

    static boolean isSoundPlaying(int var0) {
        if (u_z_s) {
            try {
                if (u_z_J) {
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

    private static void um_b_243(int var0, int var1, boolean var2) {
        um_a_110(0, var1, var2, 0);
    }

    static void um_a_110(int var0, int var1, boolean var2, int var3) {
        if (u_z_s) {
            if (var1 < 0) {
                return;
            }

            try {
                if (!u_az_b[var1]) {
                    return;
                }

                if (!u_z_J) {
                    if (u_oy_a == null) {
                        return;
                    }

                    if (SimpleAudioPlayer.isPlaying() && !km_g_603(var1)) {
                        return;
                    }

                    u_oy_a.km_a_146(var1, var2 ? 1 : 0, true);
                    return;
                }

                if (SoundManager.um_a_74(var0) && !km_g_603(var1) && var1 != -1) {
                    return;
                }

                if (var1 > 7) {
                    var3 = 7;
                }

                if (var1 == 4) {
                    SoundManager.um_a_89(var0, var1, 3, 100, var3);
                } else {
                    SoundManager.um_a_89(var0, var1, 1, 100, var3);
                }

                u_i_d = var1;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private static void um_p_370(int var0) {
        try {
            if (!u_z_J) {
                if (u_oy_a != null) {
                    u_oy_a.queueStop();
                }

                return;
            }

            u_i_d = -1;
            SoundManager.um_d_285(0);
        } catch (Exception e) {
        }
    }

    static void showOnDisplay() {
        um_a_64();
        if (u_z_J) {
            if (um_a_64() != 20) {
                um_p_370(0);
                return;
            }
        } else if (u_oy_a != null) {
            u_oy_a.queueStop();
        }
    }

    static int um_a_64() {
        if (u_z_s) {
            if (u_z_J) {
                return u_i_d;
            }

            if (u_oy_a == null) {
                u_oy_a = new SimpleAudioPlayer(23, false);
            }

            return u_oy_a.currentSoundId;
        } else {
            return -1;
        }
    }

    private static void um_q_371() {
        um_a_188(false);
        drawWeatherType1();
        if (!isRaceFinished) {
            um_ac_217();
            if (selectedEventCategory == 6) {
                drawTutorialOverlay();
            }
        }

        if (isRaceFinished) {
            if (u_z_M && um_a_66()) {
                u_aoi_c[2].um_d_285(0);
                AnimatedSprite sprite = u_aoi_c[2];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_228(50);
                int var3 = DeviceConfig.screenWidth >> 1;
                int var4 = DeviceConfig.screenHeight - 14;
                int var5 = var3;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_170(g, text2, var5, var4, 3, true);
            }

            byte var8 = 0;
            switch (raceEventType[var8]) {
                case 0:
                case 5:
                    u_ot_a.um_a_65();
                    if (u_z_M) {
                        AnimatedSprite sprite2 = menuSprites[14];
                        int var10 = RaceHudLayout.LOSE_PICTURE_Y;
                        int var11 = RaceHudLayout.LOSE_PICTURE_X;
                        int racePosition = playerRacer.racePosition;
                        Graphics graphics2 = GameEngine.graphics;
                        sprite2.um_a_167(graphics2, racePosition, var11, var10, 0, 0, 0);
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
                            u_ot_a.um_a_65();
                            if (u_z_M) {
                                AnimatedSprite sprite3 = menuSprites[14];
                                int var15 = 14 + playerRacer.racePosition;
                                int var16 = RaceHudLayout.LOSE_PICTURE_Y;
                                int var17 = RaceHudLayout.LOSE_PICTURE_X;
                                int var18 = var15;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite3.um_a_167(graphics3, var18, var17, var16, 0, 0, 0);
                            }
                        } else {
                            u_ot_a.um_a_65();
                            AnimatedSprite sprite4 = menuSprites[14];
                            int var21 = RaceHudLayout.LOSE_PICTURE_Y;
                            int var22 = RaceHudLayout.LOSE_PICTURE_X;
                            Graphics graphics4 = GameEngine.graphics;
                            sprite4.um_a_167(graphics4, 13, var22, var21, 0, 0, 0);
                        }
                    }
            }
        }

        km_H_29();
    }

    private static void um_r_374() {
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

        u_ai_s = new int[racers.length];
        u_ai_aW = new int[lapCount];
        u_i_fd = 0;
        u_i_fe = 0;
        u_z_ab = true;
        var0 = 0;
        u_i_ff = milliToFixed(trackInfoE[raceTrackIndex[var0]][0] * 10);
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
                    timeAttackMedalTimes[var2] = u_ai_u[u_as_a[12] * 3 + var2];
                }

                if (timeAttackMedalTimes[0] == 0) {
                    hasNoRecordYet = true;
                } else {
                    hasNoRecordYet = false;
                    u_i_bZ = timeAttackMedalTimes[0];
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
                um_j_343(0, milliToFixed(GameEngine.randomRange(8, 12) * 1000));
                isStopAndGoPenaltyActive = false;
                stopAndGoViolationCount = 0;
                stopAndGoTime = 0;
                if ((stopAndGoBestScore = u_ai_v[u_as_a[12]]) == 0) {
                    hasNoRecordYet = true;
                } else {
                    u_i_bZ = stopAndGoBestScore;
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
                u_i_cF = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var5 = u_i_cD = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints3 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                u_i_cE = var5 + ints3[raceVariantIndex[var0]][7];
                u_ai_ah = new int[3];

                for (int var7 = 0; var7 < u_ai_ah.length; var7++) {
                    var0 = 0;
                    int[][] ints4 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_ah[var7] = milliToFixed(ints4[raceVariantIndex[var0]][var7 + 1]);
                }
                break;
            case 8:
                u_i_cC = 0;
                var0 = 0;
                ints = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                int var9 = u_i_cA = ints[raceVariantIndex[var0]][6];
                var0 = 0;
                int[][] ints5 = eventParams[raceTrackIndex[var0]];
                var0 = 0;
                u_i_cB = var9 + ints5[raceVariantIndex[var0]][7];
                u_ai_ag = new int[3];

                for (int var11 = 0; var11 < u_ai_ag.length; var11++) {
                    var0 = 0;
                    int[][] ints6 = eventParams[raceTrackIndex[var0]];
                    var0 = 0;
                    u_ai_ag[var11] = milliToFixed(ints6[raceVariantIndex[var0]][var11 + 1]);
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
        u_i_eM = 0;
        u_i_eN = -1;
        u_j_d = -1L;
        u_i_aA = 50 + (u_as_a[18] - 1) * 25;
        int var25 = GameEngine.FIXED_ONE * u_i_aA / 100;
        RaceEntity.u_i_aq = um_b_235(RaceEntity.u_i_ak, RaceEntity.u_i_al, var25);
        RaceEntity.u_i_ar = um_b_235(RaceEntity.u_i_am, RaceEntity.u_i_an, var25);
        RaceEntity.u_i_as = um_b_235(RaceEntity.u_i_ao, RaceEntity.u_i_ap, var25);
        um_Q_46(1);
        playerRacer.isActive = true;
        playerRacer.u_i_i = 1;
        RaceEntity.u_i_G = 0;
        RaceEntity.u_i_C = 0;
        um_aa_215();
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
        u_i_eB = 0;
        u_i_eD = 0;
        u_i_eE = 0;
        u_i_et = 0;
        randomizeSpeedLines();
        RaceEntity.um_b_225();
        um_Y_61();
        raceFrameCount = 0;
        RaceEntity.u_i_H = 0;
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
        u_i_X = 0;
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
        hudLayout = var28;
        hudElementMask = var29;
        um_V_56(0);
        AnimatedSprite sprite = u_aoi_c[2];
        String text = GameEngine.um_b_228(30);
        sprite.um_a_162(text, null);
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
            segmentHazardHit[var0] = 0;
            itemBoxCollectedMask[var0] = 0;
            ringCollectedMask[var0] = 0;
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
            GameEngine.um_c_278(GameEngine.graphics, 0, 0, var7, font);
            var7 = 16777215;
            GameEngine.graphics.setColor(var7);
            GameEngine.um_a_155(
                "Fps:" + var2 / 100 + "." + var2 % 100 + " - Avg fps:" + var4 / 100 + "." + var4 % 100 + "seg:" + playerRacer.segmentIndex, 0, 0, 20
            );
            u_j_a = System.currentTimeMillis();
        }
    }

    private static void um_t_380() {
        u_z_u = !u_z_u;
    }

    private static void um_u_383() {
        int var0 = u_i_bx;
        byte var1 = -1;
        u_i_bw = var0 << 1;
        u_z_v = true;
        u_i_bv = var0;
    }

    private static boolean um_a_66() {
        if (u_z_v) {
            return u_i_bw > u_i_bv;
        } else {
            return u_i_bw > 0 ? u_i_bw / u_i_bv % 2 == 0 : false;
        }
    }

    private static boolean um_g_318(int var0) {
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
        u_str_b = GameEngine.um_b_228(var0);
        AnimatedSprite sprite = u_aoi_c[0];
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
        u_aoi_c[0].um_d_285(0);
        sprite = u_aoi_c[0];
        String text = u_str_c;
        sprite.um_a_162(text, null);
        sprite = u_aoi_c[0];
        int var4 = var0 + -4;
        String text2 = u_str_c;
        Graphics graphics2 = GameEngine.graphics;
        sprite.um_a_170(graphics2, text2, var4, 8, 17, true);
    }

    private static void um_a_203(int[] ints) {
        u_ai_y = ints;
        u_ai_z = new int[ints.length];

        for (int var1 = 0; var1 < u_ai_y.length; var1++) {
            AnimatedSprite sprite = u_aoi_c[2];
            String text = GameEngine.um_b_228(u_ai_y[var1]);
            sprite.um_a_162(text, null);
            u_ai_z[var1] = AnimatedSprite.textWidth;
        }

        u_i_by = DeviceConfig.screenWidth;
    }

    private static void um_w_389() {
        if (u_i_bm < u_ai_y.length && u_i_bm >= 0) {
            u_aoi_c[2].um_d_285(1);
            AnimatedSprite sprite = u_aoi_c[2];
            String text = GameEngine.um_b_228(u_ai_y[u_i_bm]);
            sprite.um_a_162(text, null);
            sprite = u_aoi_c[2];
            Graphics graphics = GameEngine.graphics;
            String text2 = GameEngine.um_b_228(u_ai_y[u_i_bm]);
            int var4 = u_i_bz;
            int var5 = u_i_by;
            String text3 = text2;
            Graphics g = graphics;
            sprite.um_a_170(g, text3, var5, var4, 0, true);
        }
    }

    private static void um_x_392() {
        if (u_i_bm < u_ai_y.length && u_i_bm >= 0) {
            if (-(u_i_by -= 5) > u_ai_z[u_i_bm]) {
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
                String text = GameEngine.um_b_228(ints[var1][var2]);
                sprite.um_a_162(text, null);
                u_aai_d[var1][var2] = AnimatedSprite.textWidth;
            }
        }

        u_i_by = DeviceConfig.screenWidth;
    }

    private static void drawTableItemDescription(int var0, int var1) {
        GameEngine.graphics.setColor(0);
        GameEngine.graphics.fillRect(0, u_i_bz - 3, screenWidth, 3);
        u_aoi_c[2].um_d_285(1);
        AnimatedSprite sprite = u_aoi_c[2];
        String text = GameEngine.um_b_228(u_aai_c[0][var1]);
        sprite.um_a_162(text, null);
        sprite = u_aoi_c[2];
        Graphics graphics = GameEngine.graphics;
        String text2 = GameEngine.um_b_228(u_aai_c[0][var1]);
        int var6 = u_i_bz;
        int var7 = u_i_by;
        text = text2;
        Graphics g = graphics;
        sprite.um_a_170(g, text, var7, var6, 0, true);
    }

    private static void um_d_288(int var0, int var1) {
        if (-(u_i_by -= 5) > u_aai_d[0][var1]) {
            u_i_by = DeviceConfig.screenWidth;
        }
    }

    private static void drawMenuList(int var0, int[] ints) {
        int var2 = ((u_z_Y | GameEngine.hasJustResumed) ? 1 : 0);
        um_g_318(milliToFixed(GameEngine.frameDeltaMs));
        if (((var2) != 0)) {
            if (menuSprites[1] != null) {
                menuSprites[1].um_b_225();
                um_k_347(1);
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
            var5 = u_i_cs;
            screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 6, screenCenterX2, var5, 0, 0, 0);
            var2 = DeviceConfig.screenWidth - 176 >> 1;
            if (areCheatsEnabled) {
                sprite = u_aoi_c[2];
                String text = "CHEAT ENABLED";
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_170(graphics2, text, 0, 0, 20, true);
            }

            int var9 = var0;
            boolean var10;
            if (!(var10 = InGamePromotion.um_a_66()) && gameState == 6) {
                var9--;
            }

            boolean var11;
            if (!(var11 = InGamePromotion.um_b_226()) && gameState == 6) {
                var9--;
            }

            int var12 = 0 + (220 - var9 * 25) / 2;

            for (int i = 0; i < var0 - (u_z_z ? 0 : u_i_bC - 1); i++) {
                int var14 = 1 << i;
                if (false) {
                    u_aoi_c[1].um_d_285(3);
                } else {
                    u_aoi_c[1].um_d_285(1);
                }

                if (i == 1 && gameState == 6) {
                    if (!var10) {
                        if (i == var0 - u_i_bC) {
                            u_i_bC--;
                        }
                        continue;
                    }

                    u_aoi_c[1].um_d_285(3);
                }

                if (i == 2 && gameState == 6) {
                    if (!var11) {
                        if (i == var0 - u_i_bC) {
                            u_i_bC--;
                        }
                        continue;
                    }

                    u_aoi_c[1].um_d_285(3);
                }

                byte var15 = -5;
                int var16 = 0;
                if (i == u_i_bm) {
                    u_aoi_c[1].um_d_285(2 - (u_i_bD & 1));
                    var15 = 5;
                    var16 = 1;
                }

                int var17 = u_z_z ? u_i_bB + var2 + -15 : u_i_bA;
                int var18 = u_z_z ? -250 : var2 + -15;
                String text2;
                int var20;
                String text3;
                int var22;
                if ((var20 = (text2 = GameEngine.um_b_228(ints[i])).length()) > 16) {
                    text3 = text2.substring(0, 14) + "...";
                    var22 = u_i_bE -= 5;
                    if ((var16 != 0) && var22 <= -var20 * 10) {
                        u_i_bE = 176 - var15 * 3;
                    }
                } else {
                    text3 = text2;
                    var22 = 0;
                }

                if (!u_z_z) {
                    sprite = menuSprites[8];
                    int var23 = 35 + (i == var0 - u_i_bC ? Math.max(var17, var18) : var18) + (i == u_i_bm ? 9 : 0);
                    int var24 = var12 + 12;
                    int var25 = var23;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_167(graphics3, 0, var25, var24, 0, 0, 0);
                    if (((var16) != 0)) {
                        if (var20 > 16) {
                            GameEngine.graphics.setClip(50, var12, 176, u_aoi_c[0].um_d_280() + 12);
                        }

                        sprite = u_aoi_c[1];
                        int var27 = (i == var0 - u_i_bC ? Math.max(var17, var18) : var18) + var15 + var22;
                        int var28 = var12 + 11;
                        int var29 = var27;
                        String text4 = text2;
                        Graphics graphics4 = GameEngine.graphics;
                        sprite.um_a_170(graphics4, text4, var29, var28, 20, true);
                        GameEngine.graphics.setClip(0, 0, screenWidth, screenHeight);
                        if (ints[i] == 197 && um_a_66() && hasAnyNewCup()) {
                            Image image = u_aimage_b[3];
                            int var33 = (i == var0 - u_i_bC ? Math.max(var17, var18) : var18) + var15 + var22 + 180;
                            int var34 = var12 + 11;
                            var16 = var33;
                            Image image2 = image;
                            GameEngine.um_a_172(GameEngine.graphics, image2, var16, var34, 20);
                        }
                    } else {
                        sprite = u_aoi_c[1];
                        int var36 = (i == var0 - u_i_bC ? Math.max(var17, var18) : var18) + var15;
                        int var37 = var12 + 11;
                        int var38 = var36;
                        String text5 = text3;
                        Graphics graphics5 = GameEngine.graphics;
                        sprite.um_a_170(graphics5, text5, var38, var37, 20, true);
                        if (ints[i] == 197 && um_a_66() && hasAnyNewCup()) {
                            Image image3 = u_aimage_b[3];
                            int var42 = (i == var0 - u_i_bC ? Math.max(var17, var18) : var18) + var15 + var22 + 180;
                            int var43 = var12 + 11;
                            var16 = var42;
                            Image image4 = image3;
                            GameEngine.um_a_172(GameEngine.graphics, image4, var16, var43, 20);
                        }
                    }

                    if (var17 <= var18 && u_i_bC > 1) {
                        u_i_bA = DeviceConfig.screenWidth;
                        u_i_bC = Math.max(1, u_i_bC - 1);
                    }

                    if (var10 && i == 1 && gameState == 6 && u_i_bC == 1 && u_z_ae && um_a_66()) {
                        GameEngine.graphics.drawImage(u_aimage_b[3], 245, var12 + 12, 20);
                    }
                } else {
                    if (i == var0 - u_i_bC) {
                        var16 = Math.max(var17, var18);
                    } else if (i > var0 - u_i_bC) {
                        var16 = var2 + -15;
                    } else {
                        var16 = var18;
                    }

                    if (u_i_bD != 0) {
                        var16 = Math.max(var17, var18);
                    }

                    sprite = menuSprites[8];
                    int var45 = var16 + 35 + (i == u_i_bm ? 9 : 0);
                    var20 = var12 + 12;
                    int var46 = var45;
                    Graphics graphics6 = GameEngine.graphics;
                    sprite.um_a_167(graphics6, 0, var46, var20, 0, 0, 0);
                    sprite = u_aoi_c[1];
                    int var48 = var16 + var15;
                    int var49 = var12 + 11;
                    var18 = var48;
                    String text6 = text3;
                    Graphics graphics7 = GameEngine.graphics;
                    sprite.um_a_170(graphics7, text6, var18, var49, 20, true);
                    if (u_i_bB <= -250 && u_i_bC > 1) {
                        u_i_bB = 0;
                        u_i_bC = Math.max(1, u_i_bC - 1);
                    }
                }

                var12 += 25;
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
                u_astr_b[0] = GameEngine.um_b_228(174);
                u_astr_b[1] = numberBuffer.toString();
                return;
            case 2:
            case 3:
            default:
                byte var0 = 0;
                u_astr_b[0] = GameEngine.um_b_228(151 + raceEventType[var0]);
                u_astr_b[1] = "";
                return;
            case 4:
                formatTime(u_ai_v[u_as_c[0]], true, true, false);
                u_astr_b[0] = GameEngine.um_b_228(174);
                u_astr_b[1] = numberBuffer.toString();
                return;
            case 5:
                char var1 = GameEngine.um_b_228(176).toCharArray()[0];
                formatThousands(u_ai_w[u_as_c[0]], var1, false);
                u_astr_b[0] = GameEngine.um_b_228(175);
                u_astr_b[1] = numberBuffer.toString();
        }
    }

    private static void um_r_376(int var0) {
        if (var0 == 0) {
            u_i_bF = 0;
            u_i_bG = 0;
            if (selectedEventCategory == 0) {
                um_l_353(2);
                um_m_358(0);
                u_as_c[0] = u_as_a[12];
                u_as_c[1] = 2;
            } else {
                um_l_353(1);
                um_m_358(0);
                u_as_c[0] = u_as_a[12];
                u_as_a[18] = 1;
            }

            setScreenTitle(31);
            um_b_233(1, 2);
            u_z_Y = true;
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
            if (!(var2 = um_j_341(u_as_c[0]))) {
                um_d_288(0, u_as_c[0]);
            }

            int var3 = var2 ? 7 : 5;
            int var4 = var2 ? 7 : 5;
            um_b_233(var2 ? 1 : -1, 2);
            if (handleMenuInputWithFlag(var1, var3, var4, false)) {
                byte var5 = 0;
                raceModeNames[0] = GameEngine.um_b_228(151 + raceEventType[var5]);
                var5 = 0;
                raceModeHints[0] = GameEngine.um_b_228(177 + raceEventType[var5]);
                isTutorialRace = true;
                if (selectedEventCategory == 0) {
                    um_a_79(2, 40);
                } else {
                    um_a_79(2, 41);
                }

                um_g_317(4);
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
                raceTrackNames[0] = GameEngine.um_b_228(trackNameTextIds[raceTrackIndex[var6]][var1]);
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
            um_g_321(raceTrackIndex[var12], 161, 98, 10054707);
            var12 = 0;
            um_g_321(raceTrackIndex[var12], 160, 92, 0);
            var12 = 0;
            um_g_321(raceTrackIndex[var12], 160, 90, um_j_341(u_as_c[0]) ? 16711680 : 9803157);
            screenCenterX2 = menuSprites[6].um_a_68(1);
            var10 = u_i_D / 2 % screenCenterX2;
            int var13 = 0;
            short var14 = 0;
            int var15 = 0;
            switch (u_i_bm) {
                case 0:
                    var14 = 305;
                    var13 = 15;
                    var15 = 95;
                    break;
                case 1:
                    var14 = 290;
                    var13 = 30;
                    var15 = 125;
            }

            sprite = menuSprites[6];
            byte var16 = (byte)var15;
            short var17 = var14;
            int var18 = var10;
            Graphics graphics2 = GameEngine.graphics;
            sprite.um_a_168(graphics2, 1, var10, var17, var16, 0, 0, 0);
            sprite = menuSprites[6];
            int var20 = var15;
            int var21 = var13;
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 0, var18, var21, var20, 0, 0, 0);
            drawTableItemDescription(0, u_as_c[0]);
            var15 = eventsByType[selectedEventCategory].length;
            var12 = 0;
            byte var22;
            var21 = ((var22 = raceTrackIndex[var12]) - 1 + var15) % var15;
            var20 = (var22 + 1 + var15) % var15;
            var13 = (var21 - 1 + var15) % var15;
            var15 = (var20 + 1 + var15) % var15;
            var18 = u_aoi_c[0].um_d_280();
            GameEngine.setTranslucentFillColor(-1157627904);
            u_aoi_c[1].um_d_285(3);
            u_aoi_c[2].um_d_285(1);
            if (selectedEventCategory != 0) {
                if (selectedEventCategory != 1 && selectedEventCategory != 4 && selectedEventCategory != 5) {
                    sprite = u_aoi_c[2];
                    String text = u_astr_b[0];
                    int var24 = screenCenterX + -4;
                    String text2 = text;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_170(graphics3, text2, var24, 121, 17, true);
                } else {
                    sprite = u_aoi_c[2];
                    Graphics graphics4 = GameEngine.graphics;
                    String text3 = u_astr_b[0];
                    int var29 = screenCenterX + -4;
                    int var30 = 140 - u_aoi_c[1].um_d_280();
                    int var31 = var29;
                    String text4 = text3;
                    Graphics g = graphics4;
                    sprite.um_a_170(g, text4, var31, var30, 17, true);
                    sprite = u_aoi_c[2];
                    text3 = u_astr_b[1];
                    int var34 = screenCenterX + -4;
                    String text5 = text3;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite.um_a_170(graphics5, text5, var34, 195, 17, true);
                }
            } else {
                u_aoi_c[1].um_d_285(3);
                sprite = u_aoi_c[1];
                Graphics graphics6 = GameEngine.graphics;
                String text6 = GameEngine.um_b_228(50) + (u_as_c[1] + 1);
                int var39 = DeviceConfig.screenWidth >> 1;
                int var40 = 125 - (var18 >> 1);
                int var41 = var39;
                String text7 = text6;
                Graphics g2 = graphics6;
                sprite.um_a_170(g2, text7, var41, var40, 17, true);
            }

            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 33, DeviceConfig.screenWidth, 22);
            sprite = u_aoi_c[1];
            var12 = 0;
            String text8 = raceTrackNames[var12];
            int var45 = screenCenterX + -4;
            String text9 = text8;
            Graphics graphics7 = GameEngine.graphics;
            sprite.um_a_170(graphics7, text9, var45, 35, 17, true);
            int var48 = ((um_j_341(var13)) ? 1 : 0);
            boolean var49 = um_j_341(var21);
            boolean var50 = um_j_341(var22);
            boolean var51 = um_j_341(var20);
            int var52 = ((um_j_341(var15)) ? 1 : 0);
            if (u_i_bF == 0) {
                if (!var49) {
                    sprite = menuSprites[9];
                    var52 = UIfc_k.u_i_a + 96;
                    var48 = var21;
                    Graphics graphics8 = GameEngine.graphics;
                    sprite.um_a_167(graphics8, var48, var52, 140, 0, 0, 0);
                }

                if (!var50) {
                    sprite = menuSprites[9];
                    var52 = UIfc_k.u_i_b + 96;
                    byte var54 = var22;
                    Graphics graphics9 = GameEngine.graphics;
                    sprite.um_a_167(graphics9, var54, var52, 140, 0, 0, 0);
                }

                if (!var51) {
                    sprite = menuSprites[9];
                    var52 = UIfc_k.u_i_c + 96;
                    var48 = var20;
                    Graphics graphics10 = GameEngine.graphics;
                    sprite.um_a_167(graphics10, var48, var52, 140, 0, 0, 0);
                }

                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 138, DeviceConfig.screenWidth, 52);
                if (var49) {
                    sprite = menuSprites[9];
                    var48 = UIfc_k.u_i_a + 96;
                    var13 = var21;
                    Graphics graphics11 = GameEngine.graphics;
                    sprite.um_a_167(graphics11, var13, var48, 140, 0, 0, 0);
                }

                if (var50) {
                    sprite = menuSprites[9];
                    var13 = UIfc_k.u_i_b + 96;
                    byte var58 = var22;
                    graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, var58, var13, 140, 0, 0, 0);
                }

                if (var51) {
                    sprite = menuSprites[9];
                    int var59 = UIfc_k.u_i_c + 96;
                    var21 = var20;
                    graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, var21, var59, 140, 0, 0, 0);
                    return;
                }
            } else {
                if (u_i_bG == -1) {
                    if (!var49) {
                        sprite = menuSprites[9];
                        int var60 = -208 + u_i_bF;
                        int var61 = var21;
                        Graphics graphics12 = GameEngine.graphics;
                        sprite.um_a_167(graphics12, var61, var60, 140, 0, 0, 0);
                    }

                    if (!var50) {
                        sprite = menuSprites[9];
                        int var63 = UIfc_k.u_i_a + 96 + u_i_bF;
                        byte var64 = var22;
                        Graphics graphics13 = GameEngine.graphics;
                        sprite.um_a_167(graphics13, var64, var63, 140, 0, 0, 0);
                    }

                    if (!var51) {
                        sprite = menuSprites[9];
                        int var66 = UIfc_k.u_i_b + 96 + u_i_bF;
                        int var67 = var20;
                        Graphics graphics14 = GameEngine.graphics;
                        sprite.um_a_167(graphics14, var67, var66, 140, 0, 0, 0);
                    }

                    if ((var52 == 0)) {
                        sprite = menuSprites[9];
                        int var69 = UIfc_k.u_i_c + 96 + u_i_bF;
                        int var70 = var15;
                        Graphics graphics15 = GameEngine.graphics;
                        sprite.um_a_167(graphics15, var70, var69, 140, 0, 0, 0);
                    }
                } else if (u_i_bG == 1) {
                    if ((var48 == 0)) {
                        sprite = menuSprites[9];
                        int var72 = UIfc_k.u_i_a + 96 + u_i_bF;
                        int var73 = var13;
                        Graphics graphics16 = GameEngine.graphics;
                        sprite.um_a_167(graphics16, var73, var72, 140, 0, 0, 0);
                    }

                    if (!var49) {
                        sprite = menuSprites[9];
                        int var75 = UIfc_k.u_i_b + 96 + u_i_bF;
                        int var76 = var21;
                        Graphics graphics17 = GameEngine.graphics;
                        sprite.um_a_167(graphics17, var76, var75, 140, 0, 0, 0);
                    }

                    if (!var50) {
                        sprite = menuSprites[9];
                        int var78 = UIfc_k.u_i_c + 96 + u_i_bF;
                        byte var79 = var22;
                        Graphics graphics18 = GameEngine.graphics;
                        sprite.um_a_167(graphics18, var79, var78, 140, 0, 0, 0);
                    }

                    if (!var51) {
                        sprite = menuSprites[9];
                        int var81 = UIfc_k.u_i_d + 96 + u_i_bF;
                        int var82 = var20;
                        Graphics graphics19 = GameEngine.graphics;
                        sprite.um_a_167(graphics19, var82, var81, 140, 0, 0, 0);
                    }
                }

                GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 138, DeviceConfig.screenWidth, 52);
                if (u_i_bG == -1) {
                    if (var49) {
                        sprite = menuSprites[9];
                        int var84 = -208 + u_i_bF;
                        int var85 = var21;
                        Graphics graphics20 = GameEngine.graphics;
                        sprite.um_a_167(graphics20, var85, var84, 140, 0, 0, 0);
                    }

                    if (var50) {
                        sprite = menuSprites[9];
                        int var87 = UIfc_k.u_i_a + 96 + u_i_bF;
                        byte var88 = var22;
                        Graphics graphics21 = GameEngine.graphics;
                        sprite.um_a_167(graphics21, var88, var87, 140, 0, 0, 0);
                    }

                    if (var51) {
                        sprite = menuSprites[9];
                        int var90 = UIfc_k.u_i_b + 96 + u_i_bF;
                        int var91 = var20;
                        Graphics graphics22 = GameEngine.graphics;
                        sprite.um_a_167(graphics22, var91, var90, 140, 0, 0, 0);
                    }

                    if (((var52) != 0)) {
                        sprite = menuSprites[9];
                        int var93 = UIfc_k.u_i_c + 96 + u_i_bF;
                        int var94 = var15;
                        Graphics graphics23 = GameEngine.graphics;
                        sprite.um_a_167(graphics23, var94, var93, 140, 0, 0, 0);
                        return;
                    }
                } else if (u_i_bG == 1) {
                    if (((var48) != 0)) {
                        sprite = menuSprites[9];
                        int var96 = UIfc_k.u_i_a + 96 + u_i_bF;
                        int var97 = var13;
                        Graphics graphics24 = GameEngine.graphics;
                        sprite.um_a_167(graphics24, var97, var96, 140, 0, 0, 0);
                    }

                    if (var49) {
                        sprite = menuSprites[9];
                        int var99 = UIfc_k.u_i_b + 96 + u_i_bF;
                        int var100 = var21;
                        Graphics graphics25 = GameEngine.graphics;
                        sprite.um_a_167(graphics25, var100, var99, 140, 0, 0, 0);
                    }

                    if (var50) {
                        sprite = menuSprites[9];
                        int var102 = UIfc_k.u_i_c + 96 + u_i_bF;
                        byte var103 = var22;
                        Graphics graphics26 = GameEngine.graphics;
                        sprite.um_a_167(graphics26, var103, var102, 140, 0, 0, 0);
                    }

                    if (var51) {
                        sprite = menuSprites[9];
                        int var105 = UIfc_k.u_i_d + 96 + u_i_bF;
                        int var106 = var20;
                        Graphics graphics27 = GameEngine.graphics;
                        sprite.um_a_167(graphics27, var106, var105, 140, 0, 0, 0);
                    }
                }
            }
        }
    }

    private static void um_z_398() {
        int[] ints = new int[4];
        int var1 = um_h_322();
        GameEngine.setTranslucentFillColor(-872415232);
        int var2 = ((um_i_334(u_i_bm)) ? 1 : 0);

        for (int var3 = 0; var3 < var1; var3++) {
            int var4 = 40 + var3 % var1 * 40;
            int var5 = 40 + var3 / var1 * 40;
            if (var3 == u_i_bm) {
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(var4 - 2, var5 - 2, 32, 32);
                GameEngine.graphics.setColor(16711680);
                GameEngine.graphics.fillRect(var4 + 7, var5 + 7, 32, 32);
            }

            if (var3 != u_i_bM || (var2 == 0)) {
                AnimatedSprite sprite = menuSprites[58];
                int var7 = var5;
                int var8 = var4;
                int var9 = var3;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_167(graphics, var9, var8, var7, 0, 0, 0);
            }

            if (!um_i_334(var3)) {
                GameEngine.setTranslucentFillColor(-1879048192);
                GameEngine.fillRectTranslucent(GameEngine.graphics, var4 + 2, var5 + 2, 32, 32);
            }
        }

        int var11 = 40 + u_i_bM % var1 * 40;
        int var12 = 40 + u_i_bM / var1 * 40;
        if (((var2) != 0)) {
            switch (u_b_b) {
                case 1:
                case 2:
                    AnimatedSprite sprite2 = menuSprites[58];
                    int var14 = var12;
                    int var15 = var11;
                    var12 = u_i_bM;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_167(graphics2, var12, var15, var14, 0, 0, 0);
                    break;
                case 3:
                case 4:
                    AnimatedSprite sprite3 = menuSprites[58];
                    int var18 = u_i_bM + var1;
                    int var19 = var11 - 10;
                    int var20 = var12 - 8;
                    int var21 = var19;
                    var12 = var18;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite3.um_a_167(graphics3, var12, var21, var20, 0, 0, 0);
                    break;
                case 5:
                case 6:
                    AnimatedSprite sprite4 = menuSprites[58];
                    int var24 = u_i_bM + var1;
                    int var25 = var11 - 6;
                    int var26 = var12 - 8;
                    int var27 = var25;
                    var12 = var24;
                    Graphics graphics4 = GameEngine.graphics;
                    sprite4.um_a_167(graphics4, var12, var27, var26, 0, 0, 0);
                    break;
                default:
                    AnimatedSprite sprite5 = menuSprites[58];
                    int var30 = u_i_bM + var1;
                    int var31 = var11 - 8;
                    int var32 = var12 - 8;
                    int var33 = var31;
                    var12 = var30;
                    Graphics graphics5 = GameEngine.graphics;
                    sprite5.um_a_167(graphics5, var12, var33, var32, 0, 0, 0);
            }
        }

        String text = GameEngine.um_b_228(getDriverNameTextId(u_i_bL));
        u_str_f = GameEngine.um_b_228(getDriverNameTextId(u_i_bM));
        AnimatedSprite sprite6 = u_aoi_c[0];
        String text2 = text;
        sprite6.um_a_162(text2, null);
        menuSprites[7].um_g_316(1);
        menuSprites[7].um_f_308(1);
        sprite6 = menuSprites[7];
        Graphics graphics6 = GameEngine.graphics;
        sprite6.um_a_167(graphics6, 1, 0, 92, 0, 0, 0);
        u_aoi_c[1].um_d_285(1);
        menuSprites[7].um_a_113(1, 0, ints, 0);
        sprite6 = u_aoi_c[1];
        var12 = ints[2] - ints[0] >> 1;
        String text3 = text;
        Graphics graphics7 = GameEngine.graphics;
        sprite6.um_a_170(graphics7, text3, var12, 94, 17, true);
        if (u_i_bF == 0) {
            u_b_b = 0;
            int driverPortraitSpriteId = getDriverPortraitSpriteId(u_i_bM);
            menuSprites[driverPortraitSpriteId].um_d_285(((var2) != 0) ? 0 : 1);
            sprite6 = menuSprites[driverPortraitSpriteId];
            Graphics graphics8 = GameEngine.graphics;
            sprite6.um_a_167(graphics8, 0, 185, 180, 0, 0, 0);
        } else {
            u_b_b++;
            int var43 = u_i_bG * DeviceConfig.screenWidth * (300 - u_i_bF) / 300;
            int var44 = u_i_bG * DeviceConfig.screenWidth * u_i_bF / 300;
            menuSprites[getDriverPortraitSpriteId(u_i_bL)].um_d_285(um_i_334(u_i_bL) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(u_i_bL)];
            var12 = 185 - var43;
            Graphics graphics9 = GameEngine.graphics;
            sprite6.um_a_167(graphics9, 0, var12, 180, 0, 0, 0);
            menuSprites[getDriverPortraitSpriteId(u_i_bM)].um_d_285(((var2) != 0) ? 0 : 1);
            sprite6 = menuSprites[getDriverPortraitSpriteId(u_i_bM)];
            var2 = var44 + 185;
            Graphics graphics10 = GameEngine.graphics;
            sprite6.um_a_167(graphics10, 0, var2, 180, 0, 0, 0);
        }

        GameEngine.fillGradientRectAlpha(80, 112, 88, 96, 0, -16777216, 8);
        short var47 = 140;
        byte var48 = 105;
        u_aoi_c[2].um_d_285(1);
        sprite6 = u_aoi_c[2];
        Graphics graphics11 = GameEngine.graphics;
        String text4 = GameEngine.um_b_228(189);
        Graphics g = graphics11;
        sprite6.um_a_170(g, text4, 105, 140, 40, true);
        sprite6 = u_aoi_c[2];
        graphics11 = GameEngine.graphics;
        String text5 = GameEngine.um_b_228(187);
        Graphics g2 = graphics11;
        sprite6.um_a_170(g2, text5, 105, 160, 40, true);
        sprite6 = u_aoi_c[2];
        graphics11 = GameEngine.graphics;
        String text6 = GameEngine.um_b_228(188);
        Graphics g3 = graphics11;
        sprite6.um_a_170(g3, text6, 105, 180, 40, true);
        int var56 = u_i_bM * 3;
        var1 = u_ai_aw[var56] * 46 / 9 * (300 - u_i_bF) / 300;
        var2 = u_ai_aw[var56 + 1] * 46 / 9 * (300 - u_i_bF) / 300;
        var11 = u_ai_aw[var56 + 2] * 46 / 9 * (300 - u_i_bF) / 300;
        sprite6 = menuSprites[7];
        Graphics graphics12 = GameEngine.graphics;
        sprite6.um_a_167(graphics12, 2, 110, 128, 0, 0, 0);
        sprite6 = menuSprites[7];
        graphics12 = GameEngine.graphics;
        sprite6.um_a_167(graphics12, 2, 110, 148, 0, 0, 0);
        sprite6 = menuSprites[7];
        graphics12 = GameEngine.graphics;
        sprite6.um_a_167(graphics12, 2, 110, 168, 0, 0, 0);
        GameEngine.graphics.setClip(110, 128, var1, 12);
        sprite6 = menuSprites[7];
        int var58 = 3 + (u_ai_aw[var56] >= 5 ? 1 : 0);
        graphics12 = GameEngine.graphics;
        sprite6.um_a_167(graphics12, var58, 110, 128, 0, 0, 0);
        GameEngine.graphics.setClip(110, 148, var2, 12);
        sprite6 = menuSprites[7];
        int var59 = 3 + (u_ai_aw[var56 + 1] >= 5 ? 1 : 0);
        Graphics graphics13 = GameEngine.graphics;
        sprite6.um_a_167(graphics13, var59, 110, 148, 0, 0, 0);
        GameEngine.graphics.setClip(110, 168, var11, 12);
        sprite6 = menuSprites[7];
        int var61 = 3 + (u_ai_aw[var56 + 2] >= 5 ? 1 : 0);
        Graphics graphics14 = GameEngine.graphics;
        sprite6.um_a_167(graphics14, var61, 110, 168, 0, 0, 0);
        GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        sprite6 = menuSprites[7];
        int var63 = var1 + 110;
        Graphics graphics15 = GameEngine.graphics;
        sprite6.um_a_167(graphics15, 5, var63, 128, 0, 0, 0);
        sprite6 = menuSprites[7];
        int var65 = var2 + 110;
        Graphics graphics16 = GameEngine.graphics;
        sprite6.um_a_167(graphics16, 5, var65, 148, 0, 0, 0);
        sprite6 = menuSprites[7];
        int var67 = var11 + 110;
        Graphics graphics17 = GameEngine.graphics;
        sprite6.um_a_167(graphics17, 5, var67, 168, 0, 0, 0);
    }

    private static void stateClassSelect(int var0) {
        if (var0 == 0) {
            um_l_353(3);
            um_m_358(u_as_a[18]);
            setScreenTitle(46);
            um_b_233(1, 2);
            um_a_203(u_ai_N);
            u_z_Y = true;
        }

        if (var0 == 3) {
            u_as_a[18] = (short)u_i_bm;
        }

        if (var0 == 1) {
            boolean var1;
            int var2 = (var1 = um_k_348(u_i_bm)) ? 7 : 5;
            int var3 = var1 ? 7 : 5;
            um_b_233(var1 ? 1 : -1, 2);
            if (handleMenuInputWithFlag(1, var2, var3, true) && u_ai_M[u_i_bm] != -1) {
                um_g_317(u_ai_M[u_i_bm]);
            }

            if (GameEngine.isKeyJustPressed(19)) {
                um_l_351();
                um_l_351();
                um_g_317(17);
            }

            um_x_392();
        }

        if (var0 == 2) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 1, 0, 0, 0, 0, 0);
            sprite = menuSprites[7];
            int var6 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, screenCenterX2, var6, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            var6 = u_i_cs;
            screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 6, screenCenterX2, var6, 0, 0, 0);

            for (int var8 = 2; var8 >= 0; var8--) {
                if (um_k_348(var8)) {
                    menuSprites[10].um_d_285(0);
                } else {
                    menuSprites[10].um_d_285(1);
                }

                int var9 = 7 + var8 * 4 + var8 * 74;
                screenCenterX2 = 40 + var8 * 12;
                sprite = menuSprites[10];
                int var10 = screenCenterX2;
                int var11 = var9;
                int var12 = var8;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_167(graphics2, var12, var11, var10, 0, 0, 0);
                if (var8 == u_i_bm) {
                    sprite = menuSprites[10];
                    int var14 = 3 + u_i_D % 6;
                    var12 = screenCenterX2;
                    int var15 = var9;
                    var6 = var14;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite.um_a_167(graphics3, var6, var15, var12, 0, 0, 0);
                }
            }

            if (!um_k_348(u_i_bm)) {
                um_w_389();
            }
        }
    }

    private static void um_b_246(int var0, boolean param1) { int var1 = param1 ? 1 : 0;
        selectedEventCategory = 0;
        um_U_53();
        RaceEffects.releaseEffects();
        raceTrackSlot[0] = (byte)var0;
        raceTrackIndex[0] = (byte)var0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        if (((var1) != 0)) {
            raceModeNames[0] = GameEngine.um_b_228(199);
        } else {
            var1 = 0;
            raceModeNames[0] = GameEngine.um_b_228(151 + raceEventType[var1]);
        }

        var1 = 0;
        raceModeHints[0] = GameEngine.um_b_228(177 + raceEventType[var1]);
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
        raceTrackNames[0] = GameEngine.um_b_228(trackNameTextIds[raceTrackIndex[var1]][var0]);
        GameEngine.um_b_228(174);
        u_str_g = GameEngine.um_b_228(272 + GameEngine.randomRange(0, 7));
    }

    private static void stateCupSelect(int var0) {
        if (var0 == 0) {
            um_l_353(1);

            for (int var1 = 0; var1 < u_ai_Q.length; var1++) {
                u_ai_Q[var1] = 0;
                u_ai_P[var1] = 0;
            }

            u_z_C = false;
            um_m_358(0);
            u_as_c[0] = u_as_a[16];
            setScreenTitle(199);
            um_b_233(1, 2);
            setItemDescriptionTable(u_aai_f);
            um_u_383();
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
                    var2 = u_ai_O.length;
                default:
                    boolean var3 = um_d_289(u_as_c[0], u_as_a[18]);
                    um_d_288(0, u_as_c[0]);
                    um_g_318(milliToFixed(GameEngine.frameDeltaMs));
                    um_b_233(var3 ? 1 : -1, 2);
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
                                um_b_246(u_aai_g[u_as_c[0]][u_i_bH], u_z_B);
                                if (selectedEventCategory == 0) {
                                    um_a_79(2, 40);
                                } else {
                                    um_a_79(2, 41);
                                }

                                um_g_317(4);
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
            screenCenterX2 = u_i_bK;
            int var10 = ((var8 = cupMedalFlags[screenCenterX2] >> u_as_a[18] * 3) & 1) + ((var8 & 2) >> 1) + ((var8 & 4) >> 2);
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
                menuSprites[9].um_d_285(1);
            }

            sprite = menuSprites[9];
            int var18 = screenCenterX2 + 6;
            int var19 = DeviceConfig.screenWidth >> 1;
            var8 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, var8, var19, 130, 0, 0, 0);
            if (var10 == 0) {
                menuSprites[9].um_d_285(0);
            }

            int var20 = menuSprites[6].um_a_68(1);
            var0 = u_i_D / 2 % var20;
            sprite = menuSprites[6];
            var10 = var0;
            Graphics graphics5 = GameEngine.graphics;
            sprite.um_a_168(graphics5, 1, var10, 305, 95, 0, 0, 0);
            sprite = menuSprites[6];
            var8 = var0;
            graphics = GameEngine.graphics;
            sprite.um_a_168(graphics, 0, var8, 15, 95, 0, 0, 0);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 38, DeviceConfig.screenWidth, 22);
            sprite = u_aoi_c[1];
            Graphics graphics6 = GameEngine.graphics;
            String text = GameEngine.um_b_228(u_ai_O[u_i_bK]);
            var10 = screenCenterX + -4;
            String text2 = text;
            graphics = graphics6;
            sprite.um_a_170(graphics, text2, var10, 40, 17, true);
            var0 = DeviceConfig.screenWidth;
            GameEngine.um_b_255(GameEngine.graphics, 0, 149, var0, 95);
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][0];
            var10 = 30 - u_i_bJ;
            var8 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, var8, var10, 149, 0, 0, 0);
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][1];
            var10 = 190 + u_i_bJ;
            var8 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, var8, var10, 149, 0, 0, 0);
            sprite = menuSprites[9];
            var18 = u_aai_g[screenCenterX2][2];
            var8 = 159 + u_i_bJ;
            screenCenterX2 = var18;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, screenCenterX2, 110, var8, 0, 0, 0);
            int screenHeight2 = DeviceConfig.screenHeight;
            var0 = DeviceConfig.screenWidth;
            GameEngine.um_b_255(GameEngine.graphics, 0, 0, var0, screenHeight2);
            if (!um_d_289(u_as_c[0], u_as_c[18])) {
                sprite = menuSprites[57];
                screenCenterX2 = screenCenterX;
                graphics = GameEngine.graphics;
                sprite.um_a_167(graphics, 0, screenCenterX2, 105, 0, 0, 0);
                drawTableItemDescription(0, u_as_c[0]);
            }

            short var26 = u_as_a[18];
            var0 = u_i_bK;
            if ((newCupFlags & 1 << var0 + var26 * u_ai_O.length) != 0 && um_a_66()) {
                Image image = u_aimage_b[3];
                GameEngine.um_a_172(GameEngine.graphics, image, 188, 93, 20);
            }
        }
    }

    private static void stateOptions(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 1;
            if (um_k_348(3)) {
                var1 = 2;
            }

            um_l_353(var1);
            um_m_358(u_as_a[30]);
            setScreenTitle(33);
            um_b_233(1, 2);
            u_z_Y = true;
        }

        if (var0 == 3) {
            saveGameData();
        }

        if (var0 == 1 && um_a_106(1, 7, 7, false, u_i_bm == 0, false)) {
            switch (u_i_bm) {
                case 0:
                    boolean var2;
                    if (!(u_z_s = var2 = !u_z_s)) {
                        showOnDisplay();
                    } else {
                        boolean var3 = false;
                        byte var4 = 5;
                        var2 = false;
                        um_a_110(0, var4, var3, 0);
                    }
                    break;
                case 1:
                    um_a_110(0, 20, false, 0);
                    um_g_317(10);
            }
        }

        if (var0 == 2 && u_z_Y) {
            AnimatedSprite sprite = menuSprites[4];
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, 0, 0, 0, 0, 0);
            sprite = menuSprites[4];
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 1, 0, 0, 0, 0, 0);
            drawTitleBar();
            sprite = menuSprites[7];
            int var7 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, screenCenterX2, var7, 0, 0, 0);
            int[] ints = new int[4];
            menuSprites[2].um_a_113(0, 0, ints, 0);
            var0 = DeviceConfig.screenWidth >> 1;
            GameEngine.setTranslucentFillColor(-1726934767);
            GameEngine.fillRectTranslucent(GameEngine.graphics, var0 + ints[0], 120 + ints[1], ints[2], ints[3]);
            sprite = menuSprites[2];
            Graphics graphics2 = GameEngine.graphics;
            sprite.um_a_167(graphics2, 0, var0, 120, 0, 0, 0);
            screenCenterX2 = u_ai_S.length;
            var7 = ints[3] / screenCenterX2;
            int var11 = ints[2];
            int var12 = var0;
            var0 += ints[0];
            int var13 = 120 + ints[1];
            int var14 = 0;

            while (var14 < screenCenterX2) {
                u_aoi_c[1].um_d_285(1);
                if (var14 == u_i_bm) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var13 + var14 * var7 + (var7 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var11 / 2, var13 + var14 * var7 + (var7 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 4);
                    u_aoi_c[1].um_d_285(2);
                }

                sprite = u_aoi_c[1];
                Graphics graphics3 = GameEngine.graphics;
                String text = GameEngine.um_b_228(u_ai_S[var14]);
                int var17 = var12 - 103;
                int var18 = var13 + var14 * var7 + (var7 >> 1);
                int var19 = var17;
                String text2 = text;
                Graphics g = graphics3;
                sprite.um_a_170(g, text2, var19, var18, 6, true);
                if (var14 == 1 && !um_k_348(3)) {
                    GameEngine.setTranslucentFillColor(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var0, var13 + var14 * var7, var11, var7);
                }

                switch (var14) {
                    case 0:
                        sprite = u_aoi_c[1];
                        graphics3 = GameEngine.graphics;
                        text = GameEngine.um_b_228(u_z_s ? 19 : 20);
                        var17 = var12 + 95;
                        var18 = var13 + var14 * var7 + (var7 >> 1);
                        var19 = var17;
                        text2 = text;
                        g = graphics3;
                        sprite.um_a_170(g, text2, var19, var18, 10, true);
                    default:
                        var14++;
                }
            }
        }
    }

    private static void stateAbout(int var0) {
        if (var0 == 0) {
            um_l_353(1);
            um_m_358(0);
            setScreenTitle(82);
            um_b_233(-1, 2);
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
            sprite.um_a_167(graphics, 0, 0, 0, 0, 0, 0);
            drawTitleBar();
            GameEngine.setTranslucentFillColor(-1442840576);
            GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 32, screenWidth, 0 + screenBottom - 64);
            sprite = menuSprites[7];
            int var4 = screenBottom - 32;
            int screenCenterX2 = screenCenterX;
            graphics = GameEngine.graphics;
            sprite.um_a_167(graphics, 0, screenCenterX2, var4, 0, 0, 0);
            var1 = u_i_bO;
            int var6 = u_i_bP;
            screenCenterX2 = 0;
            um_e_305(0, 40, DeviceConfig.screenWidth, AboutLayout.TEXT_AREA_HEIGHT);

            while (var1 <= 40 + AboutLayout.TEXT_AREA_HEIGHT && var6 <= 270) {
                String text;
                int var8;
                if (var6 == 216) {
                    var8 = 0;
                    numberBuffer.delete(0, numberBuffer.length());
                    numberBuffer.append(GameEngine.um_b_228(var6));
                    numberBuffer.append(' ');
                    numberBuffer.append(u_str_h);
                    text = numberBuffer.toString();
                    sprite = u_aoi_c[2];
                    String text2 = text;
                    sprite.um_a_162(text2, null);
                } else {
                    var8 = 3;
                    String text3;
                    int var11;
                    if ((var11 = (text3 = GameEngine.um_b_228(var6)).indexOf(94)) != -1) {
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
                    sprite.um_a_162(text4, null);
                }

                u_aoi_c[2].um_d_285(var8);
                short[] shorts = u_aoi_c[2].um_a_153(text, 300);
                sprite = u_aoi_c[2];
                int var16 = DeviceConfig.screenWidth >> 1;
                int var17 = var1;
                int var18 = var16;
                short[] shorts2 = shorts;
                String text5 = text;
                Graphics graphics2 = GameEngine.graphics;
                sprite.um_a_171(graphics2, text5, shorts2, var18, var17, 0, -1, 17, -1);
                sprite = u_aoi_c[2];
                String text6 = text;
                sprite.um_a_162(text6, null);
                if (AnimatedSprite.textWidth > 300) {
                    u_aoi_c[2].um_a_150(text, 300);
                }

                var8 = shorts[0];
                if (var6 == 216) {
                    var8 += 2;
                }

                var1 += var8 * (u_aoi_c[2].um_c_259() + u_aoi_c[2].um_b_224());
                if (var6 == u_i_bP) {
                    screenCenterX2 = var8 * (u_aoi_c[2].um_c_259() + u_aoi_c[2].um_b_224());
                }

                var6++;
            }

            um_e_305(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
            if (u_i_bO + screenCenterX2 < 40) {
                u_i_bO += screenCenterX2;
                if (++u_i_bP > 270) {
                    u_i_bO = 40 + AboutLayout.TEXT_AREA_HEIGHT;
                    u_i_bP = 215;
                }
            }
        }
    }

    private static void um_w_391(int var0) {
        if (var0 == 0) {
            int var1 = 0;
            um_f_312(0, -1);
            if (!u_z_B && selectedEventCategory != 6) {
                um_a_128(1, u_ai_T);
                um_l_353(6);
            } else {
                um_a_128(1, u_ai_V);
                um_l_353(5);
            }

            um_m_358(u_i_bQ);
            u_i_bR = getStackedState(stateStackDepth - 1);
            um_b_233(1, 2);
            u_z_Y = true;
            if (DeviceConfig.stopSoundsOnPause || !GameEngine.hasJustResumed) {
                u_z_t = isSoundPlaying(0);
                var1 = um_a_64();
                if (u_z_t && var1 >= 8) {
                    u_z_t = false;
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
            if (isSoundPlaying(0) && km_g_603(u_i_d)) {
                um_p_370(0);
            }

            if (um_c_261()) {
                u_z_Y = true;
                return;
            }

            um_X_59();
            if (handleMenuInput(1, 7, 7)) {
                if (u_i_bm == 0) {
                    um_l_351();
                } else if (u_ai_U[u_i_bm] != -1) {
                    if (!u_z_B && selectedEventCategory != 6) {
                        um_g_317(u_ai_U[u_i_bm]);
                    } else {
                        um_g_317(u_ai_W[u_i_bm]);
                    }
                }

                u_i_bQ = u_i_bm;
            }
        }

        boolean var2;
        if (var0 == 2 && (var2 = u_z_Y | GameEngine.hasJustResumed)) {
            switch (u_i_bR) {
                case 41:
                    um_Z_63();
                    break;
                case 42:
                case 43:
                    um_q_371();
            }

            drawPopup(u_i_bm, DeviceConfig.screenWidth >> 1, DeviceConfig.screenHeight >> 1);
            u_z_Y = false;
        }
    }

    private static void um_x_394(int var0) {
        if (var0 == 0) {
            byte var1 = 62;
            um_f_312(62, -1);
            um_a_128(1, null);
            um_l_353(1);
            um_m_358(0);
            um_b_233(-1, 2);
            u_z_Y = true;
        }

        if (var0 == 1) {
            handleMenuInputWithFlag(1, 5, 5, true);
        }

        int var2;
        if (var0 == 2 && ((var2 = ((u_z_Y | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            switch (u_i_bR) {
                case 41:
                    um_Z_63();
                    break;
                case 42:
                case 43:
                    um_q_371();
            }

            var2 = DeviceConfig.screenWidth >> 1;
            int var3 = DeviceConfig.screenHeight >> 1;
            drawPopupFrame(var2, var3);
            drawPopupHeadline(var2, var3);
            int[] ints = new int[4];
            menuSprites[3].um_a_113(u_i_cx, 0, ints, 0);
            u_aoi_c[2].um_d_285(1);
            short[] shorts = u_aoi_c[2].um_a_153(GameEngine.um_b_228(25 + u_i_bm), screenWidth - 100);
            AnimatedSprite sprite = u_aoi_c[2];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_228(25 + u_i_bm);
            short[] shorts2 = shorts;
            String text2 = text;
            Graphics g = graphics;
            sprite.um_a_171(g, text2, shorts2, 55, 130, 0, -1, 6, -1);
            u_z_Y = false;
        }
    }

    private static void stateInGameOptions(int var0) throws Exception {
        if (var0 == 0) {
            byte var1 = 2;
            um_f_312(2, -1);
            um_a_128(2, u_ai_X);
            um_l_353(2);
            um_m_358(0);
            um_b_233(1, 2);
            u_z_Y = true;
        }

        if (var0 == 1) {
            boolean var2;
            int var3 = (var2 = u_i_bm == 0) ? 2 : 0;
            if (um_a_106(1, 7, var3, false, var2, false)) {
                u_z_Y = true;
                switch (u_i_bm) {
                    case 0:
                        boolean var4;
                        if (!(u_z_s = var4 = !u_z_s)) {
                            showOnDisplay();
                        } else {
                            um_a_110(0, 20, false, 0);
                        }
                        break;
                    case 1:
                        um_a_110(0, 20, false, 0);
                        boolean var5;
                        isVibrationEnabled = var5 = !isVibrationEnabled;
                        saveGameData();
                        if (isVibrationEnabled) {
                            GameEngine.um_c_265(100);
                        }
                }
            }
        }

        int var6;
        if (var0 == 2 && ((var6 = ((u_z_Y | GameEngine.hasJustResumed) ? 1 : 0)) != 0)) {
            switch (u_i_bR) {
                case 41:
                    um_Z_63();
                    break;
                case 42:
                case 43:
                    um_q_371();
            }

            var6 = DeviceConfig.screenWidth >> 1;
            int var7 = DeviceConfig.screenHeight >> 1;
            drawPopupFrame(var6, var7);
            drawPopupHeadline(var6, var7);
            int[] ints = new int[4];
            menuSprites[3].um_a_113(u_i_cx, 0, ints, 0);
            int length = u_ai_af.length;
            int var10 = ints[3] / length;
            int var11 = ints[2];
            var6 = var6;
            var7 += ints[1];
            menuSprites[3].um_a_113(u_i_cx, 1, ints, 0);

            for (int var12 = 0; var12 < length; var12++) {
                u_aoi_c[1].um_d_285(1);
                if (var12 == u_i_bm) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var7 + var12 * var10 + (var10 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var11 / 2, var7 + var12 * var10 + (var10 >> 1) + 1, var11 / 2, 6, -16777216, 16711680, 4);
                    u_aoi_c[1].um_d_285(2);
                }

                AnimatedSprite sprite = u_aoi_c[1];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_228(u_ai_af[var12]);
                int var16 = var6 - 103;
                int var17 = var7 + var12 * var10 + (var10 >> 1);
                int var18 = var16;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_170(g, text2, var18, var17, 6, true);
                switch (var12) {
                    case 0:
                        sprite = u_aoi_c[1];
                        graphics = GameEngine.graphics;
                        text = GameEngine.um_b_228(u_z_s ? 57 : 58);
                        var16 = var6 + 95;
                        var17 = var7 + var12 * var10 + (var10 >> 1);
                        var18 = var16;
                        text2 = text;
                        g = graphics;
                        sprite.um_a_170(g, text2, var18, var17, 10, true);
                        break;
                    case 1:
                        sprite = u_aoi_c[1];
                        graphics = GameEngine.graphics;
                        text = GameEngine.um_b_228(isVibrationEnabled ? 57 : 58);
                        var16 = var6 + 95;
                        var17 = var7 + var12 * var10 + (var10 >> 1);
                        var18 = var16;
                        text2 = text;
                        g = graphics;
                        sprite.um_a_170(g, text2, var18, var17, 10, true);
                }
            }

            u_z_Y = false;
        }
    }

    private static void um_z_400(int var0) {
        int var1 = 0;
        int var2 = raceTrackIndex[var1] + 1;
        boolean var3 = selectedEventCategory != 0 || var2 >= eventsByType[selectedEventCategory].length || !um_j_341(var2);
        if (var0 == 0) {
            var1 = var3 ? 2 : 3;
            int[] ints = var3 ? u_ai_Z : u_ai_Y;
            um_n_363(var1);
            um_o_367(0);
            if (var3) {
                byte var5 = 15;
                um_f_312(15, -1);
            } else {
                byte var6 = 91;
                um_f_312(91, -1);
            }

            um_a_128(2, ints);
            u_z_Y = true;
            u_i_bS = -1;
            um_b_233(1, -1);
        }

        if (var0 == 4) {
            um_o_367(0);
        }

        if (var0 == 5) {
            um_o_367(0);
        }

        if (var0 == 1) {
            if (GameEngine.hasJustResumed) {
                um_o_367(0);
                k_z_d = false;
            }

            byte var7 = 3;
            byte var8 = 3;
            if (handlePopupInput(3, var7, false)) {
                if (u_i_bp == (var3 ? 1 : 2)) {
                    isRaceLoaded = false;
                    showOnDisplay();
                    um_a_79(4, u_i_bo);
                    pushOrRewindToState(4);
                } else if (u_i_bp == (var3 ? 0 : 1)) {
                    isRaceLoaded = false;
                    showOnDisplay();
                    pushOrRewindToState(40);
                } else if (u_i_bp == 0 && !var3) {
                    u_i_bS = var2;
                    if (selectedEventCategory == 0) {
                        um_a_79(8, 40);
                    } else {
                        um_a_79(8, 41);
                    }

                    um_g_317(4);
                    u_z_Y = false;
                    return;
                }
            }
        }

        boolean var9;
        if (var0 == 2 && (var9 = u_z_Y | GameEngine.hasJustResumed)) {
            um_a_188(false);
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
            newCupFlags = newCupFlags & ~(1 << var3 + var2 * u_ai_O.length);
            unlockedTrackMessageIndex = 0;
            unlockedDriverMessageIndex = 0;
            u_str_i = GameEngine.um_b_228(u_i_bI < 3 ? 76 : 75);
            if (u_i_bI < 3) {
                u_str_j = GameEngine.um_b_228(205 + u_i_bI);
                var1 = u_as_a[16];
                short var4 = u_as_a[18];
                int var5 = u_i_bI;
                var2 = var4;
                var3 = var1;
                cupMedalFlags[var3] = cupMedalFlags[var3] | 1 << var2 * 3 + var5;
                saveGameData();
                u_i_bT = menuSprites[29].um_a_68(4);
            } else {
                u_str_j = GameEngine.um_b_228(204);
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
                                    um_O_42(3);
                                    um_O_42(4);
                                    newlyUnlockedTracks = new int[]{3, 4};
                                    um_l_355(1, 0);
                                    um_k_349(1, 0);
                                    um_l_355(1, 1);
                                    um_k_349(1, 1);
                                    break;
                                case 1:
                                    um_O_42(5);
                                    newlyUnlockedTracks = new int[]{5};
                                    um_l_355(2, 0);
                                    um_k_349(2, 0);
                                    um_l_355(2, 1);
                                    um_k_349(2, 1);
                                    break;
                                case 2:
                                    um_l_355(3, 0);
                                    um_k_349(3, 0);
                                    um_l_355(3, 1);
                                    um_k_349(3, 1);
                                case 3:
                            }
                        }

                        if (um_h_326(0)) {
                            um_N_40(3);
                            newlyUnlockedDrivers = new int[]{3};
                        }
                    } else if (var2 == 1) {
                        if (!isCupCompleted(var3, 0)) {
                            switch (var3) {
                                case 0:
                                    um_O_42(3);
                                    um_O_42(4);
                                    newlyUnlockedTracks = new int[]{3, 4};
                                    um_l_355(1, 0);
                                    um_k_349(1, 0);
                                    um_l_355(1, 1);
                                    um_k_349(1, 1);
                                    break;
                                case 1:
                                    um_O_42(5);
                                    newlyUnlockedTracks = new int[]{5};
                                    um_l_355(2, 0);
                                    um_k_349(2, 0);
                                    um_l_355(2, 1);
                                    um_k_349(2, 1);
                                    break;
                                case 2:
                                    um_l_355(3, 0);
                                    um_k_349(3, 0);
                                    um_l_355(3, 1);
                                    um_k_349(3, 1);
                                case 3:
                            }
                        }

                        if (um_h_326(1)) {
                            byte var6 = 2;

                            for (int var7 = 0; var7 < u_ai_O.length; var7++) {
                                um_l_355(var7, 2);
                            }

                            var6 = 2;

                            for (int var8 = 0; var8 < u_ai_O.length; var8++) {
                                um_k_349(var8, 2);
                            }

                            um_P_44(2);
                            um_N_40(4);
                            newlyUnlockedDrivers = new int[]{4};
                        }
                    } else if (var2 == 2 && um_h_326(2)) {
                        um_N_40(5);
                        newlyUnlockedDrivers = new int[]{5};
                        u_z_G = true;
                    }

                    int var9 = var2;
                    short var10 = var3;
                    completedCupFlags = completedCupFlags | 1 << var9 * u_ai_O.length + var10;
                    saveGameData();
                }
            }

            u_z_F = true;
            int var11 = u_i_bI < 3 ? 6 : 7;
            boolean var12 = false;
            var2 = var11;
            boolean var13 = false;
            um_a_110(0, var2, var12, 0);
            setScreenTitle(199);
            um_u_383();
            u_z_Y = true;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            u_z_Y = true;
            um_g_318(frameDeltaFixed);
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
                sprite.um_a_167(graphics, 0, 0, 0, 0, 0, 0);
                sprite = menuSprites[4];
                graphics = GameEngine.graphics;
                sprite.um_a_167(graphics, 1, 0, 0, 0, 0, 0);
                drawTitleBar();
                int var18 = DeviceConfig.screenHeight >> 1;
                if (u_z_F) {
                    if (u_i_bI < 3) {
                        menuSprites[29].um_d_285(u_i_bI);
                        sprite = menuSprites[29];
                        int var19 = u_i_D % u_i_bT;
                        int var20 = DeviceConfig.screenHeight >> 1;
                        int screenCenterX2 = screenCenterX;
                        int var22 = var19;
                        Graphics graphics2 = GameEngine.graphics;
                        sprite.um_a_168(graphics2, 4, var22, screenCenterX2, var20, 0, 0, 0);
                    }

                    u_aoi_c[2].um_d_285(1);
                    short[] shorts = u_aoi_c[2].um_a_153(u_str_j, 300);
                    sprite = u_aoi_c[2];
                    int var25 = DeviceConfig.screenWidth >> 1;
                    int var26 = var18 + ScreenLayout.u_i_aH;
                    int var27 = var25;
                    short[] shorts2 = shorts;
                    String text = u_str_j;
                    graphics = GameEngine.graphics;
                    sprite.um_a_171(graphics, text, shorts2, var27, var26, 0, -1, 17, -1);
                } else if (newlyUnlockedTracks != null && unlockedTrackMessageIndex < newlyUnlockedTracks.length) {
                    sprite = menuSprites[9];
                    int var30 = newlyUnlockedTracks[unlockedTrackMessageIndex];
                    graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, var30, 120, 80, 0, 0, 0);
                    u_str_j = GameEngine.um_b_228(43)
                        + " "
                        + GameEngine.um_b_228(trackNameTextIds[newlyUnlockedTracks[unlockedTrackMessageIndex]][0])
                        + GameEngine.um_b_228(44);
                    u_aoi_c[2].um_d_285(1);
                    short[] shorts3 = u_aoi_c[2].um_a_153(u_str_j, 300);
                    sprite = u_aoi_c[2];
                    int var32 = DeviceConfig.screenWidth >> 1;
                    int var33 = var18 + 47;
                    int var34 = var32;
                    short[] shorts4 = shorts3;
                    String text2 = u_str_j;
                    graphics = GameEngine.graphics;
                    sprite.um_a_171(graphics, text2, shorts4, var34, var33, 0, -1, 17, -1);
                } else if (newlyUnlockedDrivers != null && unlockedDriverMessageIndex < newlyUnlockedDrivers.length) {
                    sprite = menuSprites[58];
                    int var37 = newlyUnlockedDrivers[unlockedDriverMessageIndex] + 6;
                    graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, var37, 140, 80, 0, 0, 0);
                    u_str_j = GameEngine.um_b_228(42) + " " + GameEngine.um_b_228(getDriverNameTextId(newlyUnlockedDrivers[unlockedDriverMessageIndex]));
                    u_aoi_c[2].um_d_285(1);
                    short[] shorts5 = u_aoi_c[2].um_a_153(u_str_j, 300);
                    sprite = u_aoi_c[2];
                    int var39 = DeviceConfig.screenWidth >> 1;
                    int var40 = var18 + 47;
                    int var41 = var39;
                    short[] shorts6 = shorts5;
                    String text3 = u_str_j;
                    graphics = GameEngine.graphics;
                    sprite.um_a_171(graphics, text3, shorts6, var41, var40, 0, -1, 17, -1);
                }

                u_aoi_c[0].um_d_285(3);
                sprite = u_aoi_c[0];
                String text4 = u_str_i;
                sprite.um_a_162(text4, null);
                int var45 = DeviceConfig.screenWidth - AnimatedSprite.textWidth - 4 >> 1;
                sprite = u_aoi_c[0];
                int var46 = var18 - 80;
                String text5 = u_str_i;
                graphics = GameEngine.graphics;
                sprite.um_a_170(graphics, text5, var45, var46, 20, true);
            }

            if (um_a_66()) {
                u_aoi_c[2].um_d_285(0);
                AnimatedSprite sprite2 = u_aoi_c[2];
                Graphics graphics3 = GameEngine.graphics;
                String text6 = GameEngine.um_b_228(22);
                int var51 = DeviceConfig.screenWidth >> 1;
                int var52 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var53 = var51;
                String text7 = text6;
                Graphics g = graphics3;
                sprite2.um_a_170(g, text7, var53, var52, 17, true);
            }
        }
    }

    private static void um_B_6(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_374();
            }

            um_ab_216();
            um_b_233(3, -1);
            u_z_e = true;
            um_u_383();
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int var2;
            um_g_318(var2 = milliToFixed(GameEngine.frameDeltaMs));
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

                maybeCameraPreset = u_i_fc;
                previousCameraYaw = cameraYaw;
                um_c_273(-RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(50), var2), 0, false);
                cameraPitch = um_b_235(cameraPitch, segmentSlope[cameraSegment], var2 * 6);
                if (cameraSegment < var4 || cameraSegment == var4 && cameraProgress <= var5) {
                    cameraProgress = var5;
                    cameraSegment = var4;
                    u_i_bW = 0;
                    u_i_bV = 1;
                }
            }

            if (var3 || justReleasedKey == 18 || justReleasedKey == 5 || justReleasedKey == 11) {
                um_g_317(41);
            }
        }

        if (var0 == 2) {
            um_a_188(false);
            if (um_a_66()) {
                u_aoi_c[2].um_d_285(0);
                AnimatedSprite sprite = u_aoi_c[2];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_228(50);
                int var9 = DeviceConfig.screenWidth >> 1;
                int var10 = DeviceConfig.screenHeight - ScreenLayout.u_i_aJ;
                int var11 = var9;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_170(g, text2, var11, var10, 17, true);
            }

            if (u_i_bV == 1) {
                int[] ints = new int[4];

                for (int var15 = 1; var15 >= 0; var15--) {
                    var0 = racers[u_i_bX - var15].screenX;
                    int var16 = racers[u_i_bX - var15].screenY - GameEngine.fixedToInt(racers[u_i_bX - var15].spriteScale * 50);
                    int var17 = 0;
                    AnimatedSprite sprite2 = u_aoi_c[2];
                    String text3 = racers[u_i_bX - var15].driverName;
                    sprite2.um_a_162(text3, null);
                    int textWidth = AnimatedSprite.textWidth;
                    menuSprites[59].um_a_113(10, 2, ints, 0);
                    if (ints[2] < textWidth) {
                        var17 = textWidth - ints[2];
                    }

                    menuSprites[59].um_a_113(10, 0, ints, 0);
                    textWidth = 0;
                    if (var0 + ints[0] + var17 + ints[2] > DeviceConfig.screenWidth) {
                        textWidth = var0 + ints[0] + var17 + ints[2] - DeviceConfig.screenWidth;
                    }

                    GameEngine.setTranslucentFillColor(-1150917018);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, var0 - textWidth + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    menuSprites[59].um_a_113(10, 1, ints, 0);
                    GameEngine.graphics.setColor(0);
                    GameEngine.graphics.fillRect(var0 - textWidth + ints[0], var16 + ints[1], var17 + ints[2], ints[3]);
                    sprite2 = menuSprites[59];
                    int var21 = var16;
                    int var22 = var0;
                    Graphics graphics2 = GameEngine.graphics;
                    sprite2.um_a_167(graphics2, 10, var22, var21, 0, 0, 0);
                    menuSprites[59].um_a_113(10, 2, ints, 0);
                    u_aoi_c[2].um_d_285(0);
                    sprite2 = u_aoi_c[2];
                    int var24 = var0 - textWidth + ints[0] + (var17 + ints[2] >> 1);
                    int var25 = var16 + ints[1];
                    textWidth = var24;
                    String text4 = racers[u_i_bX - var15].driverName;
                    Graphics graphics3 = GameEngine.graphics;
                    sprite2.um_a_170(graphics3, text4, textWidth, var25, 17, true);
                }
            }
        }
    }

    private static void um_C_9(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_374();
            }

            um_R_48(0);
            um_b_233(3, -1);
            u_z_e = true;
            um_u_383();
        }

        if (var0 == 3) {
            u_z_t = false;
        }

        if (var0 == 1) {
            int var1;
            boolean var2;
            var1 = GameEngine.getJustReleasedKey();
            int var3;
            um_g_318(var3 = milliToFixed(GameEngine.frameDeltaMs));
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
                    maybeCameraPreset = u_i_fc;
                    previousCameraYaw = cameraYaw;
                    um_c_273(RaceEntity.distanceInTrackUnits(kmhToFixedMetersPerSecond(var7), var3), 0, false);
                    cameraPitch = um_b_235(cameraPitch, segmentSlope[cameraSegment], var3 * 6);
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

                    um_R_48(introPathIndex);
                }

                var2 = false;
            } else {
                var2 = true;
            }

            if (var2 || var1 == 18 || var1 == 5 || var1 == 11) {
                byte var9 = 0;
                if (raceEventType[var9] == 0) {
                    um_g_317(39);
                } else {
                    um_g_317(41);
                }
            }
        }

        if (var0 == 2) {
            um_a_188(false);
            if (um_a_66()) {
                u_aoi_c[2].um_d_285(0);
                AnimatedSprite sprite = u_aoi_c[2];
                Graphics graphics = GameEngine.graphics;
                String text = GameEngine.um_b_228(50);
                int var13 = DeviceConfig.screenWidth >> 1;
                int var14 = DeviceConfig.screenHeight - (DeviceConfig.screenHeight >> 3);
                int var15 = var13;
                String text2 = text;
                Graphics g = graphics;
                sprite.um_a_170(g, text2, var15, var14, 17, true);
            }
        }
    }

    private static void um_D_12(int var0) {
        if (var0 == 0) {
            if (!isRaceLoaded) {
                um_r_374();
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
            RaceEntity.u_i_D = 0;
            RaceEntity.u_i_E = 0;
            cameraPitch = segmentSlope[cameraSegment];
            byte var1 = 0;
            if (raceEventType[var1] == 10) {
                cameraYaw = (cameraYaw = 30 * GameEngine.ANGLE_FULL_CIRCLE / 360)
                    + (segmentCurve[playerRacer.segmentIndex] * (1024 - playerRacer.segmentProgress) >> 10);
                cameraLateral = playerRacer.lateralPosition - GameEngine.fixedToInt(GameEngine.tan(cameraYaw) * cameraDistanceBehind);
                RaceEntity.u_i_D = -4;
                previousCameraYaw = cameraYaw;
            }

            um_aa_215();
            isFireHeldAtStart = -1;
            um_b_233(4, -1);
            u_j_b = u_j_a = System.currentTimeMillis();
            u_i_bs = 0;
            u_z_e = false;
            startBoostCharge = 0;
        }

        if (var0 == 1) {
            int justReleasedKey = GameEngine.getJustReleasedKey();
            int raceStartPhase2 = raceStartPhase;
            um_S_50(frameDeltaFixed);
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
                    um_T_52(1);
                    if (!um_l_354(2)) {
                        um_V_56(1);
                    }
                    break;
                case 1:
                    if (um_l_354(2)) {
                        byte var4 = 0;
                        if (raceEventType[var4] == 11) {
                            um_T_52(2);
                        } else {
                            um_T_52(3);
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
                        um_T_52(raceStartPhase + 1);
                    }
                    break;
                case 6:
                    if ((countdownTimerMs = countdownTimerMs - GameEngine.frameDeltaMs) <= 0) {
                        countdownSoundTimerMs = countdownSoundTimerMs - GameEngine.frameDeltaMs;
                        countdownTimerMs = 0;
                        if (!isSoundPlaying(0) || countdownSoundTimerMs < 0) {
                            um_T_52(raceStartPhase + 1);
                        }
                    } else {
                        if (isStartBoostCharging || !GameEngine.isKeyHeld(5) && !GameEngine.isKeyHeld(11)) {
                            break;
                        }

                        if (!isStartBoostCharging) {
                            um_a_85(5000, 0, 1, 1);
                        }

                        isStartBoostCharging = true;
                    }
                    break;
                case 7:
                    isStartBoostCharging = false;
                    um_g_317(42);
            }

            if (raceStartPhase != raceStartPhase2 && raceStartPhase >= 2 && raceStartPhase <= 6) {
                if (raceStartPhase < 6) {
                    um_a_110(0, 9, false, 15);
                } else {
                    um_a_110(0, 8, false, 15);
                }
            }

            if (justReleasedKey == 5 || justReleasedKey == 11) {
                isFireHeldAtStart = 0;
            }

            if (justReleasedKey == 18 || GameEngine.hasJustResumed && !u_z_e) {
                u_z_e = true;
                u_i_bQ = 0;
                um_g_317(33);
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
                um_r_374();
            }

            um_b_233(isRaceFinished ? -1 : 4, -1);
            u_z_e = false;
            if ((previousGameState == 41 || u_z_t || k_i_g > -1 && k_i_g < 8) && !isRaceFinished) {
                if (playerRacer.powerState != 32) {
                    boolean var1 = true;
                    int var2 = u_i_aB;
                    boolean var3 = false;
                    um_a_110(0, var2, var1, 0);
                } else {
                    boolean var4 = true;
                    byte var5 = 4;
                    boolean var6 = false;
                    um_a_110(0, var5, var4, 0);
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
                        if (u_z_B && var9 == 16) {
                            u_z_C = (u_i_bI = u_i_bH) == 0;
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
                um_b_233(-1, -1);
            }

            frameDeltaFixed = milliToFixed(GameEngine.frameDeltaMs);
            if (!isRaceFinished) {
                int var11 = 0;
                label487:
                switch (raceEventType[var11]) {
                    case 0:
                        if (playerRacer.lap > lapCount) {
                            isRaceFinished = true;
                            u_z_aa = playerRacer.racePosition < 3;
                        }
                        break;
                    case 1:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer2 = playerRacer;
                        int var13 = playerRacer.segmentIndex + playerRacer2.lap * segmentCount;
                        if (hasNoRecordYet) {
                            u_i_bZ = timeAttackTime;
                        }

                        if (var13 >= timeAttackZoneEnd) {
                            isRaceFinished = true;
                            if (u_z_aa = timeAttackTime <= timeAttackMedalTimes[2]) {
                                for (int var14 = 0; var14 < timeAttackMedalTimes.length; var14++) {
                                    if (timeAttackTime <= timeAttackMedalTimes[var14]) {
                                        playerRacer2.racePosition = var14;
                                        insertTimeAttackRecord(var14, timeAttackTime);
                                        um_o_365();
                                        break;
                                    }
                                }
                            }

                            if (hasNoRecordYet) {
                                u_z_aa = true;
                                playerRacer2.racePosition = 0;
                                insertTimeAttackRecord(0, timeAttackTime);
                                um_o_365();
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
                            u_z_aa = playerRacer.ringCount >= ints[raceVariantIndex[var15]][1];
                        }
                        break;
                    case 3:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer3 = playerRacer;
                        int var18;
                        if ((var18 = playerRacer.segmentIndex + playerRacer3.lap * segmentCount) >= driftZoneEnd) {
                            isRaceFinished = true;
                            u_z_aa = false;
                            playerRacer3.racePosition = 3;

                            for (int var19 = 0; var19 < driftMedalScores.length; var19++) {
                                if (driftScore >= driftMedalScores[var19]) {
                                    playerRacer3.racePosition = var19;
                                    u_z_aa = true;
                                    break label487;
                                }
                            }
                        } else if (playerRacer3.driftDirection != 0 && playerRacer3.u_i_k != 0) {
                            driftScore += var11 / 10;
                        }
                        break;
                    case 4:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer4 = playerRacer;
                        if (hasNoRecordYet) {
                            u_i_bZ = stopAndGoTime;
                        }

                        if (playerRacer4.lap > lapCount) {
                            isRaceFinished = true;
                            u_z_aa = false;
                            playerRacer4.racePosition = 3;
                            if (stopAndGoTime <= stopAndGoBestScore || hasNoRecordYet) {
                                u_z_aa = true;
                                playerRacer4.racePosition = 0;
                                u_ai_v[u_as_a[12]] = stopAndGoTime;
                                um_n_361();
                            }
                        } else {
                            stopAndGoPhaseTimer -= var11;
                            switch (stopAndGoLightFrame) {
                                case 0:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_j_343(1, stopAndGoPhaseTime1);
                                    }
                                    break;
                                case 1:
                                    if (stopAndGoPhaseTimer <= 0) {
                                        um_j_343(2, stopAndGoPhaseTime2);
                                    }
                                    break;
                                case 2:
                                    if (playerRacer4.u_i_k != 0 && !isStopAndGoPenaltyActive) {
                                        isStopAndGoPenaltyActive = true;
                                        stopAndGoTime = stopAndGoTime + STOP_AND_GO_PENALTY_TIME;
                                        stopAndGoViolationCount++;
                                        playerRacer4.applyHit(16384, playerRacer4.u_i_k, null);
                                        um_j_343(2, STOP_AND_GO_PENALTY_COOLDOWN);
                                    }

                                    if (stopAndGoPhaseTimer <= 0) {
                                        if (!isStopAndGoPenaltyActive) {
                                            playerRacer.u_i_M = 2;
                                            playerRacer.itemUsesLeft = 1;
                                        }

                                        isStopAndGoPenaltyActive = false;
                                        um_j_343(0, stopAndGoPhaseTime2);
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
                                if (lastButNotLeastScore > u_ai_w[u_as_a[12]]) {
                                    u_ai_w[u_as_a[12]] = lastButNotLeastScore;
                                    um_n_361();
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
                                            if (playerRacer.u_i_k == 0) {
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
                                                playerRacer.u_i_O = 4;
                                                playerRacer.u_i_P = 1;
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
                        if ((playerRacer5.u_i_z == 0 || playerRacer5.u_i_z == 3) && !playerRacer5.u_z_b) {
                            if (u_i_cF > u_ai_ah[2]) {
                                u_i_cF = u_ai_ah[2];
                                isRaceFinished = true;
                                u_z_aa = false;
                                playerRacer5.racePosition = 3;
                            } else if (var23 >= u_i_cE) {
                                isRaceFinished = true;
                                u_z_aa = true;

                                for (int var24 = 0; var24 < u_ai_ah.length; var24++) {
                                    if (u_i_cF <= u_ai_ah[var24]) {
                                        playerRacer5.racePosition = var24;
                                        break label487;
                                    }
                                }
                            } else {
                                u_i_cF += var11;
                            }
                        } else {
                            isRaceFinished = true;
                            u_z_aa = false;
                            playerRacer5.racePosition = 3;
                        }
                        break;
                    case 8:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer6 = playerRacer;
                        int var26 = playerRacer.segmentIndex + playerRacer6.lap * segmentCount;
                        if (u_i_cC > u_ai_ag[2] || playerRacer6.u_i_z == 2) {
                            u_i_cC = u_ai_ag[2];
                            isRaceFinished = true;
                            u_z_aa = false;
                            playerRacer6.racePosition = 3;
                        } else if (var26 >= u_i_cB + 2) {
                            isRaceFinished = true;
                            u_z_aa = false;
                            playerRacer6.racePosition = 3;
                        } else if (var26 >= u_i_cB && var26 < u_i_cB + 2 && playerRacer6.u_i_k == 0) {
                            isRaceFinished = true;
                            u_z_aa = true;

                            for (int var27 = 0; var27 < u_ai_ag.length; var27++) {
                                if (u_i_cC <= u_ai_ag[var27]) {
                                    playerRacer6.racePosition = var27;
                                    break label487;
                                }
                            }
                        } else {
                            u_i_cC += var11;
                        }
                        break;
                    case 9:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer7 = playerRacer;
                        int var29 = playerRacer.segmentIndex + playerRacer7.lap * segmentCount;
                        if ((playerRacer7.u_i_z == 0 || playerRacer7.u_i_z == 3) && !playerRacer7.u_z_b) {
                            if (maybeEventTimerEvent9 > medalTimesEvent9[2]) {
                                maybeEventTimerEvent9 = medalTimesEvent9[2];
                                isRaceFinished = true;
                                u_z_aa = false;
                                playerRacer7.racePosition = 3;
                            } else if (var29 >= eventZoneEndEvent9) {
                                isRaceFinished = true;
                                u_z_aa = true;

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
                            u_z_aa = false;
                            playerRacer7.racePosition = 3;
                        }
                        break;
                    case 10:
                        var11 = frameDeltaFixed;
                        RaceEntity playerRacer8 = playerRacer;
                        if (eventTimerEvent10 > medalTimesEvent10[2]) {
                            u_i_cC = medalTimesEvent10[2];
                            isRaceFinished = true;
                            u_z_aa = false;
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
                            u_z_aa = playerRacer.racePosition == 0;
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
                            u_ai_s[racers[var34].racerId] = u_ai_s[racers[var34].racerId] + var36;
                        }

                        u_ai_s[racers[var34].racerId] = u_ai_s[racers[var34].racerId] + racers[var34].racePosition * 50;
                    }
                }
            } else {
                for (int var37 = 0; var37 < racers.length; var37++) {
                    int var38 = racers[var37].lap;
                    if (racers[var37].lap <= lapCount) {
                        u_ai_s[racers[var37].racerId] = u_ai_s[racers[var37].racerId] + frameDeltaFixed;
                    }
                }

                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (lap > lapCount) {
                    lap = lapCount;
                }

                u_ai_aW[lap - 1] = u_ai_aW[lap - 1] + frameDeltaFixed;
            }

            if (!isRaceFinished && playerRacer.previousLap != playerRacer.lap && playerRacer.lap > 1) {
                int var40;
                if ((var40 = playerRacer.lap - 2) >= lapCount) {
                    var40 = lapCount - 1;
                }

                int var41 = u_ai_aW[var40];
                u_i_fd = RaceHudLayout.u_i_h;
                if (u_i_ff > var41) {
                    u_i_ff = var41;
                }
            }

            um_M_38(frameDeltaFixed);
            um_W_58(frameDeltaFixed);
            randomizeSpeedLines();
            if (isRaceFinished) {
                label373: {
                    playerRacer.u_i_m = 0;
                    u_z_M = false;
                    u_z_L = false;
                    byte var42 = 0;
                    switch (raceEventType[var42]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            u_i_cz = u_i_cz + frameDeltaFixed;
                        case 2:
                        case 3:
                            u_z_L = true;
                            u_ot_a.um_a_73(50);
                            if (!u_ot_a.isAnimationFinished()) {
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
                            if (playerRacer.u_i_k == 0 && maybeBoostCameraLag == 0) {
                                u_z_L = true;
                                if (u_z_aa) {
                                    u_ot_a.um_a_73(50);
                                    if (!u_ot_a.isAnimationFinished()) {
                                        break label373;
                                    }
                                }
                                break;
                            }
                        default:
                            break label373;
                    }

                    u_z_M = true;
                }

                int justReleasedKey = GameEngine.getJustReleasedKey();
                um_g_318(milliToFixed(GameEngine.frameDeltaMs));
                if ((justReleasedKey == 5 || justReleasedKey == 11 || u_i_cz > u_i_cy && selectedEventCategory == 0) && u_z_M) {
                    hudElementMask = 0;
                    byte var44 = 0;
                    switch (raceEventType[var44]) {
                        case 0:
                        case 1:
                        case 4:
                        case 5:
                            um_g_317(43);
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
                u_i_bQ = 0;
                um_g_317(33);
            }
        }

        if (var0 == 2) {
            um_q_371();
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
            menuSprites[3].um_a_113(3, 0, ints, 0);
            int var5 = ints[3] / 2;
            int var6 = ints[2];
            int var7 = DeviceConfig.screenHeight - ints[3] - 20 >> 1;

            for (int var8 = 0; var8 < 2; var8++) {
                if (var8 % 2 == 0) {
                    GameEngine.setTranslucentFillColor(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 48 + ints[0], var7 + ints[1] + var5 * 0, var6, var5);
                } else {
                    GameEngine.setTranslucentFillColor(-2130706433);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 48 + ints[0], var7 + ints[1] + var5 * 1, var6, var5);
                }
            }

            AnimatedSprite sprite2 = menuSprites[3];
            Graphics graphics2 = GameEngine.graphics;
            sprite2.um_a_167(graphics2, 3, 48, var7, 0, 0, 0);
            u_aoi_c[1].um_d_285(1);
            sprite2 = u_aoi_c[1];
            Graphics graphics3 = GameEngine.graphics;
            String text = GameEngine.um_b_228(54);
            int var13 = DeviceConfig.screenWidth >> 1;
            int var14 = var7 + 4;
            int var15 = var13;
            String text2 = text;
            Graphics g = graphics3;
            sprite2.um_a_170(g, text2, var15, var14, 17, true);

            for (int var18 = 0; var18 < 1; var18++) {
                int var19 = var7 + 35;
                var6 = playerRacer.characterType;
                sprite2 = menuSprites[58];
                int var20 = var19 + -8;
                Graphics graphics4 = GameEngine.graphics;
                sprite2.um_a_167(graphics4, var6, 52, var20, 0, 0, 0);
                char var22 = GameEngine.um_b_228(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var22, false);
                u_aoi_c[0].um_d_285(3);
                sprite2 = u_aoi_c[0];
                graphics3 = GameEngine.graphics;
                text = numberBuffer.toString();
                var14 = var19 + 4;
                String text3 = text;
                Graphics g2 = graphics3;
                sprite2.um_a_170(g2, text3, 128, var14, 20, true);
            }

            int var25 = var7 + 35 + 37;
            sprite2 = u_aoi_c[2];
            graphics3 = GameEngine.graphics;
            text = GameEngine.um_b_228(49);
            var15 = var25 + -8 + 2;
            String text4 = text;
            Graphics g3 = graphics3;
            sprite2.um_a_170(g3, text4, 52, var15, 20, true);
            int var28 = GameEngine.um_b_228(81).toCharArray()[0];
            formatThousands(lastButNotLeastBestScore, (char)var28, false);
            sprite2 = u_aoi_c[0];
            graphics3 = GameEngine.graphics;
            text = numberBuffer.toString();
            var28 = var25 + 4 + 4;
            String text5 = text;
            Graphics g4 = graphics3;
            sprite2.um_a_170(g4, text5, 128, var28, 20, true);
        }

        if (um_a_66()) {
            u_aoi_c[2].um_d_285(0);
            AnimatedSprite sprite3 = u_aoi_c[2];
            Graphics graphics5 = GameEngine.graphics;
            String text6 = GameEngine.um_b_228(50);
            int var34 = DeviceConfig.screenWidth >> 1;
            int var35 = DeviceConfig.screenHeight - 14;
            int var36 = var34;
            String text7 = text6;
            Graphics g5 = graphics5;
            sprite3.um_a_170(g5, text7, var36, var35, 3, true);
        }
    }

    private static void drawTimeResult(int var0) {
        int[] ints = new int[4];
        menuSprites[3].um_a_113(3, 0, ints, 0);
        int var2 = ints[3] / 2;
        int var3 = ints[2];
        int var4 = DeviceConfig.screenHeight - ints[3] - 20 >> 1;

        for (int var5 = 0; var5 < 2; var5++) {
            if (var5 % 2 == 0) {
                GameEngine.setTranslucentFillColor(-1726934767);
                GameEngine.fillRectTranslucent(GameEngine.graphics, 48 + ints[0], var4 + ints[1] + var2 * 0, var3, var2);
            } else {
                GameEngine.setTranslucentFillColor(-2130706433);
                GameEngine.fillRectTranslucent(GameEngine.graphics, 48 + ints[0], var4 + ints[1] + var2 * 1, var3, var2);
            }
        }

        AnimatedSprite sprite = menuSprites[3];
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_167(graphics, 3, 48, var4, 0, 0, 0);
        u_aoi_c[1].um_d_285(1);
        sprite = u_aoi_c[1];
        String text = GameEngine.um_b_228(54);
        sprite.um_a_162(text, null);
        sprite = u_aoi_c[1];
        Graphics graphics2 = GameEngine.graphics;
        String text2 = GameEngine.um_b_228(54);
        int var11 = DeviceConfig.screenWidth - AnimatedSprite.textWidth >> 1;
        int var12 = var4 + 4;
        int var13 = var11;
        String text3 = text2;
        Graphics g = graphics2;
        sprite.um_a_170(g, text3, var13, var12, 20, true);

        for (int var16 = 0; var16 < 1; var16++) {
            int var17 = var4 + 35;
            var3 = playerRacer.characterType;
            sprite = menuSprites[58];
            int var18 = var17 + -8;
            Graphics graphics3 = GameEngine.graphics;
            sprite.um_a_167(graphics3, var3, 52, var18, 0, 0, 0);
            formatTime(var0, true, true, false);
            u_aoi_c[0].um_d_285(3);
            sprite = u_aoi_c[0];
            graphics2 = GameEngine.graphics;
            text2 = numberBuffer.toString();
            var12 = var17 + 4;
            String text4 = text2;
            Graphics g2 = graphics2;
            sprite.um_a_170(g2, text4, 128, var12, 20, true);
        }

        int var22 = var4 + 35 + 37;
        sprite = u_aoi_c[2];
        graphics2 = GameEngine.graphics;
        text2 = GameEngine.um_b_228(46);
        var3 = var22 + -8 + 2;
        String text5 = text2;
        Graphics g3 = graphics2;
        sprite.um_a_170(g3, text5, 52, var3, 20, true);
        formatTime(u_i_bZ, true, true, false);
        sprite = u_aoi_c[0];
        graphics2 = GameEngine.graphics;
        text2 = numberBuffer.toString();
        var2 = var22 + 4 + 4;
        String text6 = text2;
        Graphics g4 = graphics2;
        sprite.um_a_170(g4, text6, 128, var2, 20, true);
        if (um_a_66()) {
            u_aoi_c[2].um_d_285(0);
            sprite = u_aoi_c[2];
            graphics2 = GameEngine.graphics;
            text2 = GameEngine.um_b_228(50);
            var11 = DeviceConfig.screenWidth >> 1;
            var3 = DeviceConfig.screenHeight - 14;
            var2 = var11;
            String text7 = text2;
            Graphics g5 = graphics2;
            sprite.um_a_170(g5, text7, var2, var3, 3, true);
        }
    }

    private static void um_G_21(int var0) {
        if (var0 == 0) {
            if (u_z_B) {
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

                for (int var8 = 0; var8 < u_ai_aa.length; var8++) {
                    u_ai_aa[var8] = bytes[var8][1];
                }

                int var9 = 0;

                for (int var10 = 0; var10 < u_ai_aa.length; var10++) {
                    if (playerRacer.characterType == u_ai_aa[var10]) {
                        var9 = var10;
                        break;
                    }
                }

                u_i_bI = var9;
                u_z_C = var9 == 0;
            }

            um_b_233(-1, -1);
            um_u_383();
            u_i_ca = racers.length <= 6 ? racers.length : 6;
            u_i_cb = 0;
            u_i_cc = 0;
            u_i_cd = 0;
            u_z_H = false;
            u_i_bY = 0;
        }

        if (var0 == 1) {
            um_M_38(frameDeltaFixed = milliToFixed(GameEngine.frameDeltaMs));
            playerRacer.u_i_m = 0;
            int justReleasedKey = GameEngine.getJustReleasedKey();
            um_g_318(milliToFixed(GameEngine.frameDeltaMs));
            switch (u_i_cd) {
                case 0:
                    switch (selectedEventCategory) {
                        case 0:
                            if (u_i_cc < 140) {
                                u_i_cc += 30;
                            } else if (u_i_cb < u_i_ca) {
                                u_i_cb++;
                                u_i_cc = 0;
                            } else {
                                u_z_H = true;
                            }
                            break;
                        case 1:
                        case 4:
                        case 5:
                            u_i_cb = u_i_ca;
                            u_z_H = true;
                        case 2:
                        case 3:
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && u_z_H) {
                        if (u_z_B) {
                            u_i_cd++;
                            u_i_cc = 140;
                        } else if (0 == raceCount - 1) {
                            pushOrRewindToState(36);
                        } else {
                            um_a_79(8, 40);
                            pushOrRewindToState(4);
                        }

                        u_z_H = false;
                    }
                    break;
                case 1:
                    if ((u_i_cc -= 30) <= 0) {
                        u_i_cc = 0;
                        u_i_cd++;
                    }
                    break;
                case 2:
                    if ((u_i_cc += 30) > 140) {
                        u_i_cc = 140;
                        u_i_cd++;
                    }
                    break;
                case 3:
                    u_z_H = true;
                    int var12 = 0;

                    for (; var12 < racers.length; var12++) {
                        if (u_ai_P[racers[var12].characterType] < u_ai_Q[racers[var12].characterType]) {
                            u_ai_P[racers[var12].characterType]++;
                            u_z_H = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && u_z_H) {
                        u_i_cd++;
                        u_z_H = false;

                        for (int var13 = 0; var13 < racers.length; var13++) {
                            if (u_ai_P[racers[var13].characterType] < u_ai_Q[racers[var13].characterType]) {
                                u_ai_P[racers[var13].characterType] = u_ai_Q[racers[var13].characterType];
                            }
                        }

                        boolean var14 = false;

                        for (int var15 = 0; var15 < u_ai_aa.length; var15++) {
                            RaceEntity racer = um_d_284(u_ai_aa[var15]);
                            if (u_ai_ac[racer.racePosition] > u_ai_ab[var15]) {
                                u_ai_ac[racer.racePosition] = u_ai_ac[racer.racePosition] - 10;
                                if (u_ai_ac[racer.racePosition] < u_ai_ab[var15]) {
                                    u_ai_ac[racer.racePosition] = u_ai_ab[var15];
                                }

                                var14 = true;
                            } else if (u_ai_ac[racer.racePosition] < u_ai_ab[var15]) {
                                u_ai_ac[racer.racePosition] = u_ai_ac[racer.racePosition] + 10;
                                if (u_ai_ac[racer.racePosition] > u_ai_ab[var15]) {
                                    u_ai_ac[racer.racePosition] = u_ai_ab[var15];
                                }

                                var14 = true;
                            }
                        }

                        if (u_i_bH == 0 || !var14) {
                            if (++u_i_bH >= u_aai_g[u_as_a[16]].length) {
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
                    u_z_H = true;

                    for (int var17 = 0; var17 < u_ai_aa.length; var17++) {
                        RaceEntity racer2 = um_d_284(u_ai_aa[var17]);
                        if (u_ai_ac[racer2.racePosition] > u_ai_ab[var17]) {
                            u_ai_ac[racer2.racePosition] = u_ai_ac[racer2.racePosition] - 10;
                            if (u_ai_ac[racer2.racePosition] < u_ai_ab[var17]) {
                                u_ai_ac[racer2.racePosition] = u_ai_ab[var17];
                            }

                            u_z_H = false;
                        } else if (u_ai_ac[racer2.racePosition] < u_ai_ab[var17]) {
                            u_ai_ac[racer2.racePosition] = u_ai_ac[racer2.racePosition] + 10;
                            if (u_ai_ac[racer2.racePosition] > u_ai_ab[var17]) {
                                u_ai_ac[racer2.racePosition] = u_ai_ab[var17];
                            }

                            u_z_H = false;
                        }
                    }

                    if ((justReleasedKey == 5 || justReleasedKey == 11) && u_z_H) {
                        u_z_H = false;
                        if (++u_i_bH >= u_aai_g[u_as_a[16]].length) {
                            um_a_79(4, 38);
                            pushOrRewindToState(4);
                        } else {
                            um_a_79(8, 40);
                            pushOrRewindToState(4);
                        }
                    }
            }

            if (selectedEventCategory == 0) {
                if ((justReleasedKey == 14 || justReleasedKey == 2) && u_i_bY - 37 >= -74) {
                    u_i_bY -= 37;
                }

                if ((justReleasedKey == 8 || justReleasedKey == 1) && u_i_bY + 37 <= 0) {
                    u_i_bY += 37;
                }
            }
        }

        if (var0 == 2) {
            um_a_188(false);
            switch (selectedEventCategory) {
                case 0:
                    int var19 = racers.length <= 6 ? racers.length : 6;
                    int[] ints = new int[4];
                    menuSprites[3].um_a_113(0, 0, ints, 0);
                    int var21 = var19;
                    var0 = ints[3] / var21;
                    int var22 = ints[2];
                    GameEngine.um_b_255(GameEngine.graphics, 45, 47, 229, 148);

                    for (int var23 = 0; var23 < var21; var23++) {
                        if (var23 % 2 == 0) {
                            GameEngine.setTranslucentFillColor(-2130706433);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, 48 + ints[0], 20 + ints[1] + var23 * var0, var22, var0);
                        } else {
                            GameEngine.setTranslucentFillColor(-1726934767);
                            GameEngine.fillRectTranslucent(GameEngine.graphics, 48 + ints[0], 20 + ints[1] + var23 * var0, var22, var0);
                        }
                    }

                    menuSprites[3].um_a_113(0, 1, ints, 0);
                    GameEngine.setTranslucentFillColor(-1726934767);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 48 + ints[0], 20 + ints[1], ints[2], ints[3]);
                    int screenHeight2 = DeviceConfig.screenHeight;
                    int screenWidth2 = DeviceConfig.screenWidth;
                    GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
                    AnimatedSprite sprite = menuSprites[3];
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, 0, 48, 20, 0, 0, 0);
                    switch (u_i_cd) {
                        case 0:
                        case 1:
                            boolean var28 = !um_a_66() && u_i_cd == 0;
                            u_aoi_c[1].um_d_285(1);
                            sprite = u_aoi_c[1];
                            Graphics graphics2 = GameEngine.graphics;
                            String text = GameEngine.um_b_228(54);
                            var21 = DeviceConfig.screenWidth >> 1;
                            String text2 = text;
                            Graphics g = graphics2;
                            sprite.um_a_170(g, text2, var21, 23, 17, true);
                            GameEngine.um_b_255(GameEngine.graphics, 45, 47, 229, 148);

                            for (int var33 = 0; var33 < var19; var33++) {
                                RaceEntity racer3;
                                if (var33 == var19 - 1 && playerRacer.racePosition >= var19) {
                                    racer3 = playerRacer;
                                    var21 = playerRacer.racePosition + 1;
                                } else {
                                    racer3 = racers[var33];
                                    var21 = var33 + 1;
                                }

                                var0 = 55 + var33 * 37;
                                int var35 = racer3.k_i_aq;
                                if (racer3.entityKind == 0 && var28) {
                                    var35 = racer3.characterType;
                                    u_aoi_c[0].um_d_285(3);
                                    sprite = u_aoi_c[0];
                                    graphics2 = GameEngine.graphics;
                                    text = String.valueOf(var21);
                                    int var36 = var0 + 4 + u_i_bY;
                                    String text3 = text;
                                    Graphics g2 = graphics2;
                                    sprite.um_a_170(g2, text3, 51, var36, 20, true);
                                } else {
                                    u_aoi_c[0].um_d_285(0);
                                    sprite = u_aoi_c[0];
                                    graphics2 = GameEngine.graphics;
                                    text = String.valueOf(var21);
                                    int var39 = var0 + 4 + u_i_bY;
                                    String text4 = text;
                                    Graphics g3 = graphics2;
                                    sprite.um_a_170(g3, text4, 51, var39, 20, true);
                                }

                                sprite = menuSprites[58];
                                int var42 = var0 + -8 + u_i_bY;
                                int var43 = var35;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite.um_a_167(graphics3, var43, 83, var42, 0, 0, 0);
                                formatTime(u_ai_s[racer3.racerId], true, true, false);
                                sprite = u_aoi_c[0];
                                graphics2 = GameEngine.graphics;
                                text = numberBuffer.toString();
                                var35 = var0 + 4 + u_i_bY;
                                String text5 = text;
                                Graphics g4 = graphics2;
                                sprite.um_a_170(g4, text5, 128, var35, 20, true);
                                if (u_i_cb == var33) {
                                    break;
                                }
                            }

                            int screenHeight3 = DeviceConfig.screenHeight;
                            int screenWidth3 = DeviceConfig.screenWidth;
                            GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth3, screenHeight3);
                            break;
                        case 2:
                        case 3:
                            boolean var49 = !um_a_66() && u_i_cd == 3;
                            u_aoi_c[1].um_d_285(1);
                            sprite = u_aoi_c[1];
                            Graphics graphics4 = GameEngine.graphics;
                            String text6 = GameEngine.um_b_228(63);
                            var21 = DeviceConfig.screenWidth >> 1;
                            String text7 = text6;
                            Graphics g5 = graphics4;
                            sprite.um_a_170(g5, text7, var21, 23, 17, true);
                            GameEngine.um_b_255(GameEngine.graphics, 45, 47, 229, 148);

                            for (int var54 = 0; var54 < var19; var54++) {
                                RaceEntity racer4;
                                if (var54 == var19 - 1 && playerRacer.racePosition >= var19) {
                                    racer4 = playerRacer;
                                    var21 = playerRacer.racePosition + 1;
                                } else {
                                    racer4 = racers[var54];
                                    var21 = var54 + 1;
                                }

                                var0 = 55 + var54 * 37;
                                int var56 = racer4.k_i_aq;
                                if (racer4.entityKind == 0 && var49) {
                                    var56 = racer4.characterType;
                                    u_aoi_c[0].um_d_285(3);
                                    sprite = u_aoi_c[0];
                                    graphics4 = GameEngine.graphics;
                                    text6 = String.valueOf(var21);
                                    int var57 = var0 + 4 + u_i_bY;
                                    String text8 = text6;
                                    Graphics g6 = graphics4;
                                    sprite.um_a_170(g6, text8, 51, var57, 20, true);
                                } else {
                                    u_aoi_c[0].um_d_285(0);
                                    sprite = u_aoi_c[0];
                                    graphics4 = GameEngine.graphics;
                                    text6 = String.valueOf(var21);
                                    int var60 = var0 + 4 + u_i_bY;
                                    String text9 = text6;
                                    Graphics g7 = graphics4;
                                    sprite.um_a_170(g7, text9, 51, var60, 20, true);
                                }

                                sprite = menuSprites[58];
                                int var63 = var0 + -8 + u_i_bY;
                                int var64 = var56;
                                Graphics graphics5 = GameEngine.graphics;
                                sprite.um_a_167(graphics5, var64, 83, var63, 0, 0, 0);
                                u_ai_ab[var54] = var0;
                                u_ai_ac[var54] = var0;
                                sprite = u_aoi_c[0];
                                text6 = u_ai_P[racer4.characterType] + "";
                                int var66 = var0 + 4 + u_i_bY;
                                String text10 = text6;
                                Graphics graphics6 = GameEngine.graphics;
                                sprite.um_a_170(graphics6, text10, 233, var66, 24, true);
                                u_aoi_c[2].um_d_285(0);
                                if (u_ai_P[racer4.characterType] > 1) {
                                    sprite = u_aoi_c[2];
                                    graphics4 = GameEngine.graphics;
                                    text6 = GameEngine.um_b_228(64);
                                    int var69 = var0 + 4 + 5 + u_i_bY;
                                    String text11 = text6;
                                    Graphics g8 = graphics4;
                                    sprite.um_a_170(g8, text11, 155, var69, 20, true);
                                } else {
                                    sprite = u_aoi_c[2];
                                    graphics4 = GameEngine.graphics;
                                    text6 = GameEngine.um_b_228(65);
                                    int var72 = var0 + 4 + 5 + u_i_bY;
                                    String text12 = text6;
                                    Graphics g9 = graphics4;
                                    sprite.um_a_170(g9, text12, 155, var72, 20, true);
                                }
                            }

                            int screenHeight4 = DeviceConfig.screenHeight;
                            int screenWidth4 = DeviceConfig.screenWidth;
                            GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth4, screenHeight4);
                            break;
                        case 4:
                            u_aoi_c[1].um_d_285(1);
                            sprite = u_aoi_c[1];
                            Graphics graphics7 = GameEngine.graphics;
                            String text13 = GameEngine.um_b_228(63);
                            int var79 = DeviceConfig.screenWidth >> 1;
                            String text14 = text13;
                            Graphics g10 = graphics7;
                            sprite.um_a_170(g10, text14, var79, 23, 17, true);
                            GameEngine.um_b_255(GameEngine.graphics, 45, 47, 229, 148);

                            for (int var82 = var19 - 1; var82 >= 0; var82--) {
                                var21 = var82 + 1;
                                RaceEntity racer5 = um_d_284(u_ai_aa[var82]);
                                var0 = u_ai_ac[racer5.racePosition];
                                int var84 = racer5.k_i_aq;
                                if (racer5.entityKind == 0 && !um_a_66()) {
                                    var84 = racer5.characterType;
                                    u_aoi_c[0].um_d_285(3);
                                    sprite = u_aoi_c[0];
                                    graphics7 = GameEngine.graphics;
                                    text13 = String.valueOf(var21);
                                    int var85 = var0 + 4 + u_i_bY;
                                    String text15 = text13;
                                    Graphics g11 = graphics7;
                                    sprite.um_a_170(g11, text15, 51, var85, 20, true);
                                } else {
                                    u_aoi_c[0].um_d_285(0);
                                    sprite = u_aoi_c[0];
                                    graphics7 = GameEngine.graphics;
                                    text13 = String.valueOf(var21);
                                    int var88 = var0 + 4 + u_i_bY;
                                    String text16 = text13;
                                    Graphics g12 = graphics7;
                                    sprite.um_a_170(g12, text16, 51, var88, 20, true);
                                }

                                sprite = menuSprites[58];
                                var21 = var0 + -8 + u_i_bY;
                                int var91 = var84;
                                Graphics graphics8 = GameEngine.graphics;
                                sprite.um_a_167(graphics8, var91, 83, var21, 0, 0, 0);
                                sprite = u_aoi_c[0];
                                text13 = u_ai_P[u_ai_aa[var82]] + "";
                                int var93 = var0 + 4 + u_i_bY;
                                String text17 = text13;
                                Graphics graphics9 = GameEngine.graphics;
                                sprite.um_a_170(graphics9, text17, 233, var93, 24, true);
                                u_aoi_c[2].um_d_285(0);
                                if (u_ai_P[u_ai_aa[var82]] > 1) {
                                    sprite = u_aoi_c[2];
                                    graphics7 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_228(64);
                                    int var96 = var0 + 4 + 5 + u_i_bY;
                                    String text18 = text13;
                                    Graphics g13 = graphics7;
                                    sprite.um_a_170(g13, text18, 155, var96, 20, true);
                                } else {
                                    sprite = u_aoi_c[2];
                                    graphics7 = GameEngine.graphics;
                                    text13 = GameEngine.um_b_228(65);
                                    int var99 = var0 + 4 + 5 + u_i_bY;
                                    String text19 = text13;
                                    Graphics g14 = graphics7;
                                    sprite.um_a_170(g14, text19, 155, var99, 20, true);
                                }
                            }

                            int screenHeight5 = DeviceConfig.screenHeight;
                            int screenWidth5 = DeviceConfig.screenWidth;
                            GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth5, screenHeight5);
                    }

                    if (u_i_bY < 0) {
                        int var104 = 16711680;
                        GameEngine.graphics.setColor(var104);
                        GameEngine.graphics.fillTriangle(259, 57, 269, 57, 264, 49);
                    }

                    if (u_i_bY + 74 > 0) {
                        int var105 = 16711680;
                        GameEngine.graphics.setColor(var105);
                        GameEngine.graphics.fillTriangle(259, 185, 269, 185, 264, 193);
                    }

                    if (um_a_66() && u_z_H) {
                        u_aoi_c[2].um_d_285(0);
                        sprite = u_aoi_c[2];
                        Graphics graphics10 = GameEngine.graphics;
                        String text20 = GameEngine.um_b_228(50);
                        int var108 = DeviceConfig.screenWidth >> 1;
                        int var109 = DeviceConfig.screenHeight - 10;
                        int var110 = var108;
                        String text21 = text20;
                        Graphics g15 = graphics10;
                        sprite.um_a_170(g15, text21, var110, var109, 3, true);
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

    private static void stateRatePrompt(int var0) {
        if (var0 == 0) {
            um_b_233(0, -1);
            u_z_Y = true;
        }

        if (var0 == 1 && GameEngine.getJustReleasedKey() == 18) {
            um_g_317(46);
        }

        if (var0 == 2 && u_z_Y | GameEngine.hasJustResumed) {
            u_z_Y = false;
            GameEngine.graphics.setColor(0);
            GameEngine.graphics.fillRect(0, 0, screenWidth, screenHeight);
            String text = GameEngine.um_b_228(186);
            u_aoi_c[2].um_d_285(1);
            short[] shorts = u_aoi_c[2].um_a_153(text, 281);
            AnimatedSprite sprite = u_aoi_c[2];
            int var4 = u_i_cs;
            int screenCenterX2 = screenCenterX;
            short[] shorts2 = shorts;
            String text2 = text;
            Graphics graphics = GameEngine.graphics;
            sprite.um_a_171(graphics, text2, shorts2, screenCenterX2, var4, 0, -1, 3, -1);
        }
    }

    private static void um_I_27(int var0) throws Exception {
        if (var0 == 0) {
            showOnDisplay();
            um_b_233(-1, -1);
            GameEngine.mapKey(false, 116, 1);
            GameEngine.mapKey(false, 102, 3);
            GameEngine.mapKey(false, 104, 4);
            GameEngine.mapKey(false, 98, 2);
            GameEngine.mapKey(false, 103, 5);
            u_z_ae = false;
            saveGameData();
            InGamePromotion.um_a_151(GameEngine.um_b_228(149), 0);
        }

        if (var0 == 3) {
            GameEngine.mapKey(false, 116, 8);
            GameEngine.mapKey(false, 102, 10);
            GameEngine.mapKey(false, 104, 12);
            GameEngine.mapKey(false, 98, 14);
            GameEngine.mapKey(false, 103, 11);
        }

        if (var0 == 1 && InGamePromotion.updateAndHandleKey(mapKeyToPromotionKey(GameEngine.getJustReleasedKey()))) {
            pushOrRewindToState(6);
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

    private static void stateMoreGames(int var0) {
        if (var0 == 0) {
            showOnDisplay();
            um_b_233(-1, -1);
            GameEngine.mapKey(false, 50, 1);
            GameEngine.mapKey(false, 52, 3);
            GameEngine.mapKey(false, 54, 4);
            GameEngine.mapKey(false, 56, 2);
            GameEngine.mapKey(false, 53, 5);
            InGamePromotion.um_a_65();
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

    private static void um_a_210(int[] ints, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
        if (var1 < var2 && var3 <= var4 && var5 <= var6) {
            var7 = DeviceConfig.screenWidth;
            var8 = DeviceConfig.screenHeight;
            if (var2 > 0 && var1 < var8) {
                var9 = u_i_ct;
                int var10 = u_i_cu;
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
                                    var6 = var11;
                                    var5 = var7;
                                    var4 = var1;
                                    var3 = var10;
                                    var2 = var7;
                                    int[] ints3 = ints2;
                                    Graphics graphics = GameEngine.graphics;
                                    GameEngine.um_a_174(GameEngine.graphics, ints3, 0, var2, var3, var4, var5, var6, true, true, 0);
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

        for (var0 = 0; var0 < 20; var0++) {
            u_as_n[var0] = 0;
            slotHeading[var0] = var10;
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
            u_ai_aM[var25] = 0;
            u_ai_aD[var25] = 0;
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
                u_ai_aK[var25] = var27;
                u_ai_aL[var25] = var26;
                u_ai_aM[var25] = var28;
            }

            if (var18 >= 200) {
                if ((var21 = var24 - convertFixedPointBits(var23, DeviceConfig.fixedPointShift, 10)) < 10) {
                    var21 = 10;
                }

                int maybeCameraPresetParam2 = maybeCameraPresetParam;
                u_ai_aH[var25] = Math.abs((maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var21);
                if (var21 < 200) {
                    var21 = 200;
                }

                int maybeCameraPresetParam3 = maybeCameraPresetParam;
                u_ai_aD[var25] = (maybeCameraPresetParam << DeviceConfig.fixedPointShift) / var21;
            }

            var9 = nextSegment(var9);
            var10 += segmentCurve[var9];
            var11 = segmentSlope[var9] - cameraPitch;
        }

        u_ai_aM[var0] = 0;
        u_ai_aD[var0] = 0;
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

            u_ai_aK[var0] = var33;
            u_ai_aL[var0] = var10;
            u_ai_aM[var0] = var8;
            u_ai_aD[var0] = var32;
        }

        if (u_image_b == null) {
            Graphics g = u_graphics_b = (u_image_b = Image.createImage(DeviceConfig.screenWidth, ScreenLayout.u_i_aK)).getGraphics();
            int var35 = 0;
            byte var36 = -80;
            int var37 = 0;
            Graphics g2 = g;
            var9 = u_i_eu;
            if (u_i_eu < u_ai_aL[20]) {
                var9 = u_ai_aL[20];
            }

            g2.setColor(k_ai_al[5]);
            if (u_i_ex >= 0) {
                AnimatedSprite sprite = menuSprites[u_i_ex];
                var35 = var9 + -80;
                Graphics g3 = g2;
                sprite.um_a_167(g3, 0, 0, var35, 0, 0, 0);
            } else {
                g2.fillRect(0, 0, DeviceConfig.screenWidth, var9 + -80);
            }

            if (u_i_eq >= 0) {
                if ((var12 = menuSprites[u_i_eq].um_a_64()) > 2) {
                    if ((raceFrameCount & 2) == 0 && ++u_i_dV > var12 - 1) {
                        u_i_dV -= var12 - 1;
                    }
                } else if (var12 > 1) {
                    u_i_dV = 1;
                }

                var37 = (((raceFrameCount & 2) == 0 && var12 == 2 || var12 > 2) ? 1 : 0);
                var14 = u_i_er;
                AnimatedSprite sprite2 = menuSprites[u_i_eq];
                var10 = var9 + -80;
                int var42 = u_i_et;
                var8 = var14;
                Graphics g4 = g2;
                sprite2.um_a_167(g4, var8, var42, var10, 0, 0, 0);
                if (((var37) != 0)) {
                    AnimatedSprite sprite3 = menuSprites[u_i_eq];
                    int var45 = var9 + -80;
                    var13 = u_i_et;
                    int var46 = u_i_dV;
                    Graphics g5 = g2;
                    sprite3.um_a_167(g5, var46, var13, var45, 0, 0, 0);
                }

                if (u_i_et > 0) {
                    AnimatedSprite sprite4 = menuSprites[u_i_eq];
                    int var49 = u_i_et - u_i_ev;
                    int var50 = var9 + -80;
                    int var51 = var49;
                    int var52 = var14;
                    Graphics g6 = g2;
                    sprite4.um_a_167(g6, var52, var51, var50, 0, 0, 0);
                    if (((var37) != 0)) {
                        AnimatedSprite sprite5 = menuSprites[u_i_eq];
                        var49 = u_i_et - u_i_ev;
                        int var55 = var9 + -80;
                        int var56 = var49;
                        int var57 = u_i_dV;
                        Graphics g7 = g2;
                        sprite5.um_a_167(g7, var57, var56, var55, 0, 0, 0);
                    }
                } else if (u_i_et + u_i_ev < DeviceConfig.screenWidth) {
                    AnimatedSprite sprite6 = menuSprites[u_i_eq];
                    int var60 = u_i_et + u_i_ev;
                    var35 = var9 + -80;
                    int var61 = var60;
                    int var62 = var14;
                    Graphics g8 = g2;
                    sprite6.um_a_167(g8, var62, var61, var35, 0, 0, 0);
                    if (((var37) != 0)) {
                        AnimatedSprite sprite7 = menuSprites[u_i_eq];
                        var60 = u_i_et + u_i_ev;
                        int var65 = var9 + -80;
                        int var66 = var60;
                        int var67 = u_i_dV;
                        Graphics g9 = g2;
                        sprite7.um_a_167(g9, var67, var66, var65, 0, 0, 0);
                    }
                }
            }

            if (u_image_a != null) {
                var12 = u_image_a.getWidth();
                var37 = DeviceConfig.screenWidth / var12;

                for (int var69 = 0; var69 < var37; var69++) {
                    g2.drawImage(u_image_a, var69 * var12, var9 - 20, 0);
                }
            }

            GameEngine.graphics.drawImage(u_image_b, 0, 0, 0);
            if (menuSprites != null && u_i_ex >= 0 && u_i_ex < menuSprites.length) {
                menuSprites[u_i_ex] = null;
            }

            menuSprites[u_i_eq] = null;
        } else {
            GameEngine.graphics.drawImage(u_image_b, 0, 0, 0);
        }

        um_e_305(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        int var70 = 1;
        int var71 = 0;
        int var72 = 0;
        int var73 = 0;
        int var74 = 0;
        int var75 = 0;
        int var76 = 0;
        int var77 = 0;
        int var78 = 0;
        int var79 = 0;
        u_i_el = u_i_eZ;
        var1 = u_i_eZ;
        var5 = u_i_fb - u_i_eT;
        var4 = u_i_eX;
        var3 = var5 + var4;
        int var80 = 0;
        int var81 = 0;
        int var82 = ((u_ab_s != null) ? 1 : 0);

        for (int var83 = 19; var83 >= 0; var83--) {
            boolean var84 = false;
            boolean var85 = false;
            int var86;
            if (u_ai_aM[var83] != 0 && u_ai_aM[var83 + 1] != 0 && Math.abs(var86 = slotHeading[var83]) < u_i_ce) {
                var70 = slotSegmentIndex[var83];
                if (((var82) != 0)) {
                    var80 = u_ab_s[var70];
                    var81 = u_ab_s[(var70 + 1) % segmentCount];
                }

                u_ai_aE[var83] = var1;
                u_ai_aF[var83] = var5;
                u_ai_aG[var83] = var4;
                var14 = u_ai_aK[var83];
                var9 = u_ai_aL[var83];
                var10 = u_ai_aM[var83];
                var11 = u_ai_aK[var83 + 1];
                var6 = u_ai_aL[var83 + 1];
                var12 = u_ai_aM[var83 + 1];
                int var87 = segmentRoadFlags[var70] & 1;
                int var88 = segmentRoadFlags[var70] >> 1 & 1;
                if (var87 <= 0 && var88 <= 0) {
                    var14 = var14;
                    var7 = var11;
                    var15 = var10;
                    var11 = var12;
                    u_ai_aI[var83] = -roadHalfWidth;
                    u_ai_aJ[var83] = roadHalfWidth;
                } else if (var87 + var88 >= laneDivisions) {
                    var14 += var10 >> 1;
                    var7 = var11 + (var12 >> 1);
                    var15 = 0;
                    var11 = 0;
                } else {
                    int var89 = var10 / laneDivisions;
                    var13 = var12 / laneDivisions;
                    var8 = var89 * var87;
                    int var90 = var13 * var87;
                    var14 += var8;
                    var15 = var10 - (var8 + var89 * var88);
                    var7 = var11 + var90;
                    var11 = var12 - (var90 + var13 * var88);
                    u_ai_aI[var83] = -roadHalfWidth + laneWidth * var87;
                    u_ai_aJ[var83] = roadHalfWidth - laneWidth * var88;
                }

                if (var87 != var73 || var88 != var74) {
                    var77 = 0;
                }

                var73 = var87;
                var74 = var88;
                if (var9 >= u_i_fa && var6 <= u_i_eZ) {
                    int var91;
                    if ((var8 = slotCameraDepth[var83]) > k_i_dI) {
                        var91 = (var8 - k_i_dI << 8) / (20480 - k_i_dI);
                    } else {
                        var91 = 0;
                    }

                    if (var6 < u_i_fa) {
                        var6 = u_i_fa;
                    }

                    if (u_ai_aG[var83] > 0) {
                        int var92 = (var70 & 1) == 0 ? 0 : 1;
                        var72 = getRoadPaletteValue(2, var70, var92);
                        var71 = getRoadPaletteValue(1, var70, var92);
                        var72 = blendColors(k_i_dG, var72, var91);
                        var71 = blendColors(k_i_dG, var71, var91);
                        int roadPaletteValue = getRoadPaletteValue(2, var70, 2);
                        int roadPaletteValue2 = getRoadPaletteValue(1, var70, 2);
                        roadPaletteValue = blendColors(k_i_dG, roadPaletteValue, var91);
                        roadPaletteValue2 = blendColors(k_i_dG, roadPaletteValue2, var91);
                        if ((segmentSurfaceStyle[var70] & 192) == 64) {
                            var13 = segmentSurfaceStyle[var70] & 15;
                            var8 = u_aai_x[var13][var70 & 1] & 16777215;
                            boolean var95 = false;
                            boolean var96 = false;
                            var10 = (var70 + 1) % segmentCount;
                            if ((segmentSurfaceStyle[var10] & 192) != 64) {
                                var95 = true;
                                var96 = true;
                                var77 = 0;
                            } else if ((u_ab_o[segmentSurfaceStyle[var10] & 15] & 1) == 0 && (u_ab_o[var13] & 1) != 0) {
                                var95 = true;
                                var77 = 0;
                            } else if ((u_ab_o[segmentSurfaceStyle[var10] & 15] & 2) == 0 && (u_ab_o[var13] & 2) != 0) {
                                var96 = true;
                                var77 = 0;
                            }

                            if (((var87 = u_aai_x[var13][var70 & 1]) & 16777215) != 16711935) {
                                var87 = blendColors(k_i_dH, var87, var91);
                            }

                            var92 = u_ai_aO[var13];
                            int var97 = u_ai_aD[var83];
                            if ((var77 == 0)) {
                                var78 = 0;
                                var79 = 0;
                                byte var98 = u_ab_o[var13];
                                var12 = u_ai_aD[var83 + 1];
                                var91 = GameEngine.fixedToInt(var92 * var12);
                                if ((var98 & 1) != 0) {
                                    var75 = var7 - var91;
                                    var78 = 1;
                                }

                                if ((var98 & 2) != 0) {
                                    var76 = var7 + var11 + var91;
                                    var79 = 1;
                                }

                                var77 = 1;
                            }

                            var92 = GameEngine.fixedToInt(var92 * var97);
                            var10 = 0;
                            if (var8 != 1193046) {
                                if (((var78) != 0)) {
                                    var91 = var75;
                                    var75 = var8 = var14 - var92;
                                    int var99 = var14 + 4;
                                    int var100 = var7 + 4;
                                    int var101 = roadPaletteValue2;
                                    boolean var102 = var95;
                                    int var103 = var87;
                                    int var104 = var71;
                                    int var105 = var5;
                                    int var106 = var6;
                                    int var107 = var9;
                                    int var108 = var100;
                                    int var109 = var99;
                                    int var110 = var91;
                                    int var111 = var8;
                                    int var112 = var107;
                                    int var113;
                                    int var114;
                                    int var115;
                                    if (var110 > var111) {
                                        if (var111 < var105) {
                                            var112 = var106 + (var107 - var106) * (var105 - var110) / (var111 - var110) + 1;
                                            var111 = var105;
                                        }

                                        var112--;
                                        var113 = var111;
                                        var115 = var112;
                                        var114 = var110;
                                    } else {
                                        if (var110 < var105) {
                                            var110 = var105;
                                        }

                                        var113 = var110;
                                        var115 = var106;
                                        var114 = var111;
                                    }

                                    int var116;
                                    if ((var116 = Math.max(var109, var108)) > var105) {
                                        if (var114 > var105) {
                                            if (var102) {
                                                GameEngine.graphics.setColor(var101);
                                                int var117 = var110;
                                                fillRectClipped(0, var106, Math.max(var111, var117), u_i_eZ - var106);
                                            }

                                            if (var111 > var110) {
                                                GameEngine.graphics.setColor(var103);
                                                um_b_240(var114, var112, var110, var106, var113, var112);
                                                fillRectClipped(var113, var112, var114 - var113, u_i_eZ - var112);
                                            }

                                            GameEngine.graphics.setColor(var104);
                                            um_b_240(var114, var112, var110, var106, var111, var115);
                                            if (var112 != var107) {
                                                fillRectClipped(var113, var112, var114 - var113, var107 - var112);
                                            }
                                        }

                                        GameEngine.graphics.setColor(var104);
                                        if (var116 > var114) {
                                            fillRectClipped(var114, var106, var116 - var114, var107 - var106);
                                        }
                                    }

                                    var84 = true;
                                    int var118 = var7;
                                    var10 = Math.max(var14, var118);
                                }

                                if (((var79) != 0)) {
                                    var91 = var76;
                                    var76 = var8 = var14 + var15 + var92;
                                    int var119 = var14 + var15 - 4;
                                    int var120 = var7 + var11 - 4;
                                    int var121 = roadPaletteValue;
                                    boolean var122 = var96;
                                    int var123 = var87;
                                    int var124 = var72;
                                    int var125 = var3;
                                    int var126 = var10;
                                    int var127 = var6;
                                    int var128 = var9;
                                    int var129 = var120;
                                    int var130 = var119;
                                    int var131 = var91;
                                    int var132 = var8;
                                    int var133 = var128;
                                    int var134;
                                    int var135;
                                    int var136;
                                    if (var131 < var132) {
                                        if (var132 > var125) {
                                            var133 = var127 + (var128 - var127) * (var125 - var131) / (var132 - var131) + 1;
                                            var132 = var125;
                                        }

                                        var133--;
                                        var134 = var132;
                                        var135 = var131;
                                        var136 = var133;
                                    } else {
                                        if (var131 > var125) {
                                            var131 = var125;
                                        }

                                        var134 = var131;
                                        var135 = var132;
                                        var136 = var127;
                                    }

                                    int var137;
                                    if ((var137 = Math.min(var130, var129)) < var125) {
                                        if (var135 < var125) {
                                            if (var122) {
                                                GameEngine.graphics.setColor(var121);
                                                int var138 = var131;
                                                int var139 = Math.min(var132, var138);
                                                int var140 = var131;
                                                fillRectClipped(var139, var127, u_i_eX - Math.min(var132, var140), u_i_eZ - var127);
                                            }

                                            if (var132 < var131) {
                                                GameEngine.graphics.setColor(var123);
                                                um_b_240(var135, var133, var131, var127, var134, var133);
                                                fillRectClipped(var135, var133, var134 - var135, u_i_eZ - var133);
                                            }

                                            GameEngine.graphics.setColor(var124);
                                            um_b_240(var135, var133, var131, var127, var132, var136);
                                            if (var133 != var128) {
                                                fillRectClipped(var131, var133, var134 - var135, var128 - var133);
                                            }
                                        }

                                        GameEngine.graphics.setColor(var124);
                                        if (var137 < var135) {
                                            if (var137 < var126) {
                                                var137 = var126;
                                            }

                                            fillRectClipped(var137, var127, var135 - var137, var128 - var127);
                                        }
                                    }

                                    var85 = true;
                                }
                            } else {
                                if (((var78) != 0)) {
                                    var84 = true;
                                }

                                if (((var79) != 0)) {
                                    var85 = true;
                                }
                            }
                        }

                        int var141 = var81;
                        int var142 = var80;
                        int var143 = var72;
                        int var144 = var71;
                        int var145 = var3;
                        int var146 = var5;
                        int var147 = var6;
                        int var148 = var9;
                        int var149 = var11;
                        int var150 = var15;
                        int var151 = var7;
                        int var152 = var14;
                        boolean var153 = var85;
                        boolean var154 = var84;
                        boolean groundHillFalling = isGroundHillFalling(var142);
                        boolean groundHillFalling2 = isGroundHillFalling(var141);
                        var142 = (var142 & 127) << 1;
                        var141 = (var141 & 127) << 1;
                        boolean var157 = var142 != 0 && !groundHillFalling;
                        boolean var158 = var141 != 0 && !groundHillFalling2;
                        if (!var154) {
                            int var159 = Math.min(Math.max(var152, var151) + 4, var145);
                            if (var146 < var159) {
                                int var160 = var144;
                                GameEngine.graphics.setColor(var144);
                                if (!groundHillFalling && !groundHillFalling2) {
                                    fillRectClipped(var146, var147, var159 - var146, var148 - var147);
                                } else if (var142 != 0 && var152 > var146) {
                                    int var161 = var148 - GameEngine.fixedToInt(GameEngine.tan(var142) * (var152 - var146 + 4));
                                    if (var148 >= u_i_eZ && var161 < u_i_eZ) {
                                        int var162 = u_i_fn;
                                        GameEngine.graphics.setColor(var162);
                                        um_b_240(var146, var161, var146, var148, var152, var148);
                                    }

                                    GameEngine.graphics.setColor(var160);
                                    um_b_240(var146, var161, var152, var148, var151, var147);
                                    if (var141 != 0) {
                                        int var163;
                                        if ((var163 = var147 - GameEngine.fixedToInt(GameEngine.tan(var141) * (var151 - var146 + 4))) < var161) {
                                            um_b_240(var146, var161, var151, var147, var146, var163);
                                        }
                                    } else if (var147 < var161) {
                                        um_b_240(var146, var147, var146, var161, var151, var147);
                                    }
                                } else {
                                    fillRectClipped(var146, var147, var159 - var146, var148 - var147);
                                    if (var141 != 0) {
                                        int var164 = var147 - GameEngine.fixedToInt(GameEngine.tan(var141) * (var151 - var146 + 4));
                                        um_b_240(var146, var164, var146, var147, var151, var147);
                                    }
                                }
                            }
                        }

                        if (!var153) {
                            var152 += var150;
                            var151 += var149;
                            int var165 = Math.max(Math.min(var152, var151) - 4, var146);
                            if (var145 > var165) {
                                int var166 = var143;
                                GameEngine.graphics.setColor(var143);
                                if (!var157 && !var158) {
                                    fillRectClipped(var165, var147, var145 - var165, var148 - var147);
                                } else if (var142 != 0 && var152 < var145) {
                                    int var167 = var148 - GameEngine.fixedToInt(GameEngine.tan(var142) * (var145 - var152 + 4));
                                    GameEngine.graphics.setColor(var166);
                                    if (var148 >= u_i_eZ && var167 < u_i_eZ) {
                                        int var168 = u_i_fo;
                                        GameEngine.graphics.setColor(var168);
                                        um_b_240(var152, var148, var145, var148, var145, var167);
                                    }

                                    um_b_240(var152, var148, var145, var167, var151, var147);
                                    if (var141 != 0) {
                                        int var169;
                                        if (var145 > var151
                                            && (var169 = var147 - GameEngine.fixedToInt(GameEngine.tan(var141) * (var145 - var151 + 4))) < var167) {
                                            um_b_240(var151, var147, var145, var167, var145, var169);
                                        }
                                    } else if (var147 < var167) {
                                        um_b_240(var151, var147, var145, var167, var145, var147);
                                    }
                                } else {
                                    fillRectClipped(var165, var147, var145 - var165, var148 - var147);
                                    if (var141 != 0 && var145 > var151) {
                                        int var170 = var147 - GameEngine.fixedToInt(GameEngine.tan(var141) * (var145 - var151 + 4));
                                        um_b_240(var145, var170, var151, var147, var145, var147);
                                    }
                                }
                            }
                        }
                    }
                }

                if (var9 >= u_i_eZ) {
                    if ((var82 != 0) && u_ab_s[var70] != 0) {
                        u_i_fn = var71;
                        u_i_fo = var72;
                    } else {
                        u_i_fn = 16711935;
                        u_i_fo = 16711935;
                    }
                }

                if (var83 + 1 < 20) {
                    var70 = slotSegmentIndex[var83 + 1];
                }

                if ((segmentSurfaceStyle[var70] & 32) != 0) {
                    var77 = 0;
                }
            }
        }

        u_ai_aF[20] = var5;
        u_ai_aG[20] = var4;

        for (int var171 = 0; var171 < racers.length; var171++) {
            projectRaceEntity(racers[var171], true);
        }

        for (int var172 = 0; var172 < itemProjectiles.length; var172++) {
            if (itemProjectiles[var172].isActive) {
                projectRaceEntity(itemProjectiles[var172], true);
            }
        }

        if (u_i_dP == 1) {
            u_i_dX = u_i_eC + 70;
            u_i_dY = (u_i_dY = u_i_eB + 167) % u_i_eF;

            while (u_i_dY < 0) {
                u_i_dY = u_i_dY + u_i_eF;
            }

            boolean var173;
            label859: {
                byte var174 = segmentRoadsideImage[playerRacer.segmentIndex << 1];
                if (k_as_j[var174] != 5 && k_as_j[var174] != 11 && k_as_j[var174] != 6) {
                    byte var175 = 0;
                    if (raceTrackIndex[var175] != 3) {
                        var173 = true;
                        break label859;
                    }
                }

                var173 = false;
            }

            u_z_X = var173;
            if (u_i_dY >= -20 && u_i_dY <= 0 + u_i_eX + 20) {
                u_i_dW = var4 = u_i_dY - (0 + u_i_eX / 2);
            } else {
                u_i_dW >>= 1;
                u_z_X = false;
            }
        }

        boolean var176 = false;
        if (u_i_X > 0 && (u_i_X = u_i_X - frameDeltaFixed) < 0) {
            u_i_X = 0;
        }

        u_z_a = false;
        u_i_cf = (slotCameraX[3] - slotCameraX[0]) / 10;

        for (int var177 = 17; var177 >= 0; var177--) {
            for (byte var178 = 0; var178 <= (var176 ? 21 : 0); var178 += 21) {
                var1 = var177 + var178;
                var5 = slotSegmentIndex[var1];
                um_e_305(0, 0, DeviceConfig.screenWidth, u_ai_aE[var1]);
                if ((var178 == 0 || slotSegmentIndex[var1] != slotSegmentIndex[var1 - var178]) && Math.abs(var71 = slotHeading[var1]) < u_i_ce) {
                    for (int var179 = 0; var179 < objectSlotsPerSegment; var179++) {
                        short var180;
                        if ((var180 = segmentObjects[var5 * objectSlotsPerSegment + var179]) != 0
                            && var1 <= var178 + 20
                            && (var180 & '\uf000') == 4096
                            && (var180 & 768) != 0) {
                            drawSceneryObjectIfVisible(var180, var1, 0);
                        }
                    }
                }
            }
        }

        int var181 = 1;
        u_i_el = u_i_eZ;
        int var182 = u_i_eZ;
        var73 = u_i_fb - u_i_eT;
        var74 = u_i_eX;

        for (int var183 = 0; var183 < 20; var183++) {
            int var184;
            if (u_ai_aM[var183] != 0 && u_ai_aM[var183 + 1] != 0 && Math.abs(var184 = slotHeading[var183]) < u_i_ce) {
                var76 = slotSegmentIndex[var183];
                u_ai_aE[var183] = var182;
                u_ai_aF[var183] = var73;
                u_ai_aG[var183] = var74;
                var77 = u_ai_aK[var183];
                var78 = u_ai_aL[var183];
                var79 = u_ai_aM[var183];
                int var185 = u_ai_aK[var183 + 1];
                int var186 = u_ai_aL[var183 + 1];
                var80 = u_ai_aM[var183 + 1];
                int var187 = segmentRoadFlags[var76] & 1;
                int var188 = segmentRoadFlags[var76] >> 1 & 1;
                if (var78 >= u_i_fa && var186 <= u_i_eZ) {
                    if (var78 < var186) {
                        if (var78 < var182) {
                            var182 = var78 + 1;
                        }

                        u_ai_aE[var183] = var182;
                    } else if (var78 >= var186) {
                        int var189 = var78;
                        if (var78 >= u_i_el) {
                            var189 = u_i_el - 1;
                        } else if (var189 >= u_i_eZ) {
                            var189 = u_i_eZ - 1;
                        }

                        if (var186 < u_i_fa) {
                            var186 = u_i_fa;
                        }

                        if (var189 >= var186 && u_ai_aG[var183] > 0) {
                            int var190 = (var185 - var77 << 16) / (var186 - var78 - 1);
                            var8 = (var80 - var79 << 16) / (var186 - var78 - 1);
                            int var191 = (var77 << 16) + (var189 - var78) * var190;
                            int var192 = (var79 << 16) + (var189 - var78) * var8;
                            if (var187 + var188 >= laneDivisions) {
                                u_i_el = var186;
                            } else {
                                if (segmentRoadsideImage[(var76 << 1) + 1] != 6) {
                                    Image[] images = k_aaimage_a[segmentRoadsideImage[var76 << 1]];

                                    while (var189 >= var186) {
                                        int var194 = 0;

                                        Image image;
                                        int var196;
                                        int var197;
                                        do {
                                            var196 = var81 = var192 >> 16;
                                            var81 >>= 1;
                                            var81 -= 25;
                                            if ((var81 = (var81 >> 3) + var194++) >= images.length - 1) {
                                                var81 = images.length - 1;
                                                var197 = (image = images[var81]).getWidth() << 1;
                                                break;
                                            }

                                            if (var81 < 0) {
                                                var81 = 0;
                                            }
                                        } while ((var197 = (image = images[var81]).getWidth() << 1) < var196);

                                        int var198 = var197 - var196;
                                        int var199 = var191 >> 16;
                                        int var200 = var198 >> 1;
                                        int var201 = k_as_k[var81] * var187;
                                        var199 += var201;
                                        int var202;
                                        var196 = (var202 = var196 - var201) - var188 * k_as_k[var81];
                                        int var203;
                                        if ((var203 = var199 - u_ai_aF[var183]) < 0) {
                                            var196 += var203;
                                            var200 -= var203;
                                            var199 = u_ai_aF[var183];
                                        }

                                        if ((var203 = u_ai_aF[var183] + u_ai_aG[var183] - (var199 + var196)) < 0) {
                                            var196 += var203;
                                        }

                                        if (var196 > 0) {
                                            int var204 = var196;
                                            if (var200 + var204 > image.getWidth()) {
                                                var204 = image.getWidth() - var200;
                                            }

                                            if (var199 + var204 > 0) {
                                                GameEngine.graphics.setClip(var199, var189, var204, 1);
                                                GameEngine.graphics.drawImage(image, var199 - var200, var189, 0);
                                                GameEngine.graphics.setClip(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                                            }

                                            if (var199 + var204 < DeviceConfig.screenWidth) {
                                                int var205 = var196 - var204;
                                                GameEngine.drawRegion(image, image.getWidth() - var205, 0, var205, 1, 2, var199 + var204, var189, 20);
                                            }
                                        }

                                        var189--;
                                        var191 -= var190;
                                        var192 -= var8;
                                    }
                                } else {
                                    GameEngine.graphics.setColor(4009287);
                                    GameEngine.graphics.fillRect(-10, var186, screenWidth + 20, var78 - var186);
                                }

                                u_i_el = var189 + 1;
                            }
                        }
                    }
                }
            }
        }

        u_ai_aF[20] = var73;
        u_ai_aG[20] = var74;

        for (int var206 = 17; var206 >= 0; var206--) {
            for (byte var207 = 0; var207 <= (var176 ? 21 : 0); var207 += 21) {
                var1 = var206 + var207;
                if ((var207 == 0 || slotSegmentIndex[var1] != slotSegmentIndex[var1 - var207]) && Math.abs(var72 = slotHeading[var1]) < u_i_ce) {
                    um_e_305(0, 0, DeviceConfig.screenWidth, u_ai_aE[var1]);
                    var5 = slotSegmentIndex[var1];
                    var14 = slotCameraDepth[var1];
                    if (var5 == 0 && var14 > 200) {
                        var6 = 16777215;
                        drawStartLineRow(3, var1, var6);
                        drawStartLineRow(2, var1, var6);
                        drawStartLineRow(1, var1, var6);
                        drawStartLineRow(0, var1, var6);
                    }

                    for (int var208 = 0; var208 < objectSlotsPerSegment; var208++) {
                        short var209;
                        if ((var209 = segmentObjects[var5 * objectSlotsPerSegment + var208]) != 0 && var1 <= var207 + 20) {
                            if ((var209 & '\uf000') == 20480) {
                                drawSceneryObjectIfVisible(7, var1, -2560 + ((var209 & 15) << 9));
                            } else if ((var209 & '\uf000') == 28672) {
                                drawSceneryObjectIfVisible(8, var1, -1536 + ((var209 & 15) << 9));
                            } else if ((var209 & '\uf000') != 16384 && (var209 & '\uf000') != 40960) {
                                if ((var209 & '\uf000') == 4096) {
                                    boolean var210 = (var209 & 255) == movingHazardObjectType;
                                    boolean var211 = (var209 & 2048) != 0;
                                    if ((var209 & 255) > 3 && !var210) {
                                        if ((var209 & 768) == 0) {
                                            drawSceneryObjectIfVisible(var209, var1, 0);
                                        }
                                    } else if (selectedEventCategory == 0 && var210 && var210 && segmentHazardHit[var5] != 1) {
                                        if (var211) {
                                            if (movingHazardLateralB > roadHalfWidth - laneWidth || movingHazardLateralB < -roadHalfWidth + laneWidth) {
                                                movingHazardLateralB = (movingHazardSpeedB = -movingHazardSpeedB) > 0
                                                    ? -roadHalfWidth + laneWidth
                                                    : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints = RaceEffects.projectToScreen(var1, movingHazardLateralB, 0, 0);
                                            var181 = movingHazardSpeedB > 0 ? 1 : 0;
                                            if (ints != null && movingHazardAnimator != null) {
                                                movingHazardAnimator.um_b_238(ints[0], ints[1], Math.min(ints[2], 4096), var181);
                                            }

                                            if (gameState == 42) {
                                                movingHazardLateralB = movingHazardLateralB + movingHazardSpeedB;
                                            }
                                        } else {
                                            if (movingHazardLateralA > roadHalfWidth - laneWidth || movingHazardLateralA < -roadHalfWidth + laneWidth) {
                                                movingHazardLateralA = (movingHazardSpeedA = -movingHazardSpeedA) > 0
                                                    ? -roadHalfWidth + laneWidth
                                                    : roadHalfWidth - laneWidth;
                                            }

                                            int[] ints2 = RaceEffects.projectToScreen(var1, movingHazardLateralA, 0, 0);
                                            var181 = movingHazardSpeedA > 0 ? 1 : 0;
                                            if (ints2 != null && movingHazardAnimator != null) {
                                                movingHazardAnimator.um_b_238(ints2[0], ints2[1], Math.min(ints2[2], 4096), var181);
                                            }

                                            if (gameState == 42) {
                                                movingHazardLateralA = movingHazardLateralA + movingHazardSpeedA;
                                            }
                                        }
                                    }
                                } else if ((var209 & '\uf000') == 8192) {
                                    var182 = var1;
                                    short var214 = var209;
                                    var73 = (var209 & 3840) >> 8;
                                    byte var215 = 0;
                                    if (raceVariantIndex[var215] == var73) {
                                        var74 = var214 & 255;
                                        var215 = 0;
                                        int[][] ints3 = eventExtraInts[raceTrackIndex[var215]];
                                        var215 = 0;
                                        var76 = ((var75 = ints3[raceVariantIndex[var215]][var74]) & 28672) >> 12;
                                        boolean var217 = (var75 & 256) != 0;
                                        boolean var218 = (var75 & 32768) != 0;
                                        if ((
                                                var76 == playerRacer.lap
                                                    || var218
                                                    || var76 == playerRacer.lap + 1
                                                        && playerRacer.segmentIndex + 20 >= segmentCount + slotSegmentIndex[var182]
                                            )
                                            && (var217 && u_i_dP == 2 || !var217)) {
                                            var79 = var75 & 3072;
                                            if ((var75 & 0xFF000000) == -16777216) {
                                                int var219;
                                                switch (var219 = var75 & 0xFF) {
                                                    case 1:
                                                        if (selectedEventCategory != 6 || tutorialStep == 4) {
                                                            var4 = var75;
                                                            var82 = var182;
                                                            var3 = (var4 & 983040) >> 16;
                                                            var4 = -1536 + (var3 << 9);
                                                            int[] ints4;
                                                            if ((ints4 = RaceEffects.projectToScreen(var82, var4, 0, 0)) != null
                                                                && RaceEffects.sharedAnimatorA != null
                                                                && (itemBoxCollectedMask[slotSegmentIndex[var82]] & 1 << var3) == 0) {
                                                                if (u_ai_d[var3] != -99999) {
                                                                    u_ai_d[var3] = var4;
                                                                }

                                                                u_z_a = true;
                                                                RaceEffects.sharedAnimatorA.um_b_238(ints4[0], ints4[1], Math.min(ints4[2], 4096), 0);
                                                            }
                                                        }
                                                        break;
                                                    case 2:
                                                    case 10:
                                                        if (var219 == 10
                                                            ? selectedEventCategory != 6 || tutorialStep >= 8
                                                            : selectedEventCategory != 6 || tutorialStep >= 7) {
                                                            boolean var221 = var219 == 10;
                                                            var4 = var75;
                                                            var82 = var182;
                                                            var4 = (var4 & 983040) >> 16;
                                                            int var222 = -1536 + (var4 << 9);
                                                            int[] ints5;
                                                            if ((ints5 = RaceEffects.projectToScreen(var82, var222, 0, 0)) != null
                                                                && RaceEffects.sharedAnimatorB != null
                                                                && RaceEffects.sharedAlphaAnimatorB != null
                                                                && (ringCollectedMask[slotSegmentIndex[var82]] & 1 << var4) == 0) {
                                                                if (var221) {
                                                                    RaceEffects.sharedAlphaAnimatorB
                                                                        .um_b_238(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                } else {
                                                                    RaceEffects.sharedAnimatorB.um_b_238(ints5[0], ints5[1], Math.min(ints5[2], 4096), 0);
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    case 3:
                                                    case 11:
                                                        if (selectedEventCategory != 6) {
                                                            int var224 = laneWidth >> 1;
                                                            var80 = (var75 & 983040) >> 16;
                                                            drawBoostPad(var224 + var80 * laneWidth - roadHalfWidth, var182, var219 == 11);
                                                        }
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 9:
                                                    default:
                                                        break;
                                                    case 7:
                                                        if (selectedEventCategory != 6 || tutorialStep >= 8) {
                                                            drawSceneryObjectIfVisible(7, var182, -2560 + ((var75 & 983040) >> 16 << 9));
                                                        }
                                                        break;
                                                    case 8:
                                                        drawSceneryObjectIfVisible(8, var182, -1536 + ((var75 & 983040) >> 16 << 9));
                                                }
                                            } else if ((var75 & 0xFF) > 3) {
                                                um_h_329(var75, var182, 0, var79);
                                            }
                                        }
                                    }
                                }
                            } else if (selectedEventCategory != 6) {
                                var12 = laneWidth >> 1;
                                int var225 = var209 & 15;
                                drawBoostPad(var12 + var225 * laneWidth - roadHalfWidth, var1, (var209 & '\uf000') == 40960);
                            }
                        }
                    }

                    if (dynamicRoadObjects != null) {
                        for (byte var226 = 0; var226 < dynamicRoadObjects.length; var226 += 4) {
                            var12 = dynamicRoadObjects[var226] & 65535;
                            int var227 = dynamicRoadObjects[var226] >>> 24;
                            var13 = dynamicRoadObjects[var226] >> 16 & 0xFF;
                            int[] ints6;
                            if (var12 == var5
                                && (
                                        ints6 = RaceEffects.projectToScreen(
                                            var1, dynamicRoadObjects[var226 + 1], dynamicRoadObjects[var226 + 2], dynamicRoadObjects[var226 + 3]
                                        )
                                    )
                                    != null) {
                                switch (var227) {
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                        RaceEffects.um_a_89(var13, ints6[0], ints6[1], Math.min(ints6[2] << 1, 4096), 1);
                                        break;
                                    default:
                                        new StringBuffer().append("some added item to be draw. type:").append(var227);
                                }
                            }
                        }
                    }
                }
            }

            for (byte var229 = 0; var229 <= (var176 ? 21 : 0); var229 += 21) {
                var1 = var206 + var229;
                um_e_305(0, 0, DeviceConfig.screenWidth, u_ai_aE[var1]);
                int var230;
                if ((var229 == 0 || slotSegmentIndex[var1] != slotSegmentIndex[var1 - var229])
                    && Math.abs(var230 = slotHeading[var1]) < u_i_ce
                    && var1 <= var229 + 20) {
                    RaceEntity[] var231 = u_aaop_a[var1];
                    short var232 = u_as_n[var1];

                    for (int var233 = 0; var233 < var232; var233++) {
                        var231[var233].um_a_65();
                    }
                }
            }
        }

        um_e_305(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
        RaceEffects.um_h_323();
        RaceEffects.drawPopups();
        if (playerRacer.u_i_j != 1) {
            drawSpeedLines();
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

    static int um_f_308(int var0) {
        return maybeBranchTableA[2];
    }

    static int um_g_316(int var0) {
        return maybeBranchTableA[3];
    }

    static int um_h_324(int var0) {
        return maybeBranchTableB[0];
    }

    static int um_i_332(int var0) {
        return maybeBranchTableB[1];
    }

    private static void projectRaceEntity(RaceEntity racer, boolean param1) { int var1 = param1 ? 1 : 0;
        racer.visibleSlot = -1;
        if (racer.isActive) {
            var1 = ((var1) != 0) ? 0 : 21;
            int var2 = -1;

            for (int var3 = var1; var3 < var1 + 20; var3++) {
                if (racer.segmentIndex == slotSegmentIndex[var3]) {
                    var2 = var3;
                    break;
                }
            }

            if (var2 >= 0) {
                racer.visibleSlot = var2;
                if ((var2 < var1 + 20 - 1 || var2 == var1 + 20 - 1 && racer.segmentProgress < cameraProgress) && racer.projectToScreen(var2)) {
                    short var4 = u_as_n[var2];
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
                        u_as_n[var2]++;
                    }
                }
            }
        }
    }

    private static void um_e_303(int var0, int var1) {
        int var2 = var0 - u_i_eT;
        int var3 = var1 - u_i_eU;
        int var4 = var2;
        GameEngine.graphics.translate(var4, var3);
        u_i_eT = var0;
        u_i_eU = var1;
    }

    private static void um_e_305(int var0, int var1, int var2, int var3) {
        int var4 = 0 - u_i_eT;
        var1 -= u_i_eU;
        var0 = var4;
        GameEngine.um_b_255(GameEngine.graphics, var0, var1, var2, var3);
    }

    private static void fillRectClipped(int var0, int var1, int var2, int var3) {
        int var4;
        int var5 = (var4 = GameEngine.um_a_163(GameEngine.graphics)) + GameEngine.um_c_276(GameEngine.graphics);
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
        if (playerRacer.boostTimer > 0) {
            int var0 = u_i_eX - 2;
            int var1 = u_i_eY - 2;
            int var2 = var0;
            int var3 = 1;
            int var4 = 1;
            int var5 = 1 - u_i_eT;
            var3 -= u_i_eU;
            var4 = var5;
            GameEngine.um_a_166(GameEngine.graphics, var4, var3, var2, var1);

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
                        120 - u_i_cf + GameEngine.fixedToInt(var2 * var8),
                        170 + GameEngine.fixedToInt(var1 * var8)
                    );
                }
            }

            um_e_305(0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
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
        um_b_240(var8, var5, var12, var10, var13, var10);
        um_b_240(var8, var5, var13, var10, var9, var5);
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
                um_b_240(var8, var5, var12, var10, var13, var10);
                um_b_240(var8, var5, var13, var10, var9, var5);
                var8 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam2);
                var9 = screenCenterX + GameEngine.fixedToInt((var3 - (var6 >> 1)) * maybeCameraPresetParam2);
                var12 = screenCenterX + GameEngine.fixedToInt(var3 * maybeCameraPresetParam3);
                var13 = screenCenterX + GameEngine.fixedToInt((var3 - (var6 >> 1)) * maybeCameraPresetParam3);
                um_b_240(var8, var5, var12, var10, var13, var10);
                um_b_240(var8, var5, var13, var10, var9, var5);
            }
        }
    }

    private static void loadDriverStats() {
        if (u_aai_i == null) {
            int var0;
            u_aai_i = new int[var0 = um_h_322()][24];
            u_aaai_c = new int[var0][2][];

            try {
                GameEngine.um_a_148("/3");

                for (int var1 = 0; var1 < var0; var1++) {
                    GameEngine.um_w_390(var1);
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

                GameEngine.um_i_331();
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

    private static void um_E_13() {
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

    private static void um_F_16() {
        if (u_ai_ae != null) {
            u_ai_ae = null;
        }

        u_ai_ae = new int[10];

        for (int var0 = 0; var0 < u_ai_ae.length; var0++) {
            u_ai_ae[var0] = -1;
        }

        u_ai_ae[0] = u_i_bu;
        u_i_cg = 1;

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

                for (int var15 = 0; var15 < u_ai_ae.length; var15++) {
                    if (u_ai_ae[var15] == var13) {
                        var14 = true;
                        break;
                    }
                }

                if (!var14) {
                    u_ai_ae[u_i_cg] = var13;
                    u_i_cg++;
                    var4 = var13;
                } else {
                    var4 = -1;
                }

                var2 = var4;
                racers[var1].k_i_aq = var2;
            } while (racers[var1].k_i_aq == -1);

            racers[var1].spriteId = getDriverSpriteId(var2);
            racers[var1].maybeSecondarySpriteId = getDriverSecondarySpriteId(var2);
            racers[var1].driverName = GameEngine.um_b_228(getDriverNameTextId(var2));
            racers[var1].characterType = getCharacterTypeForSprite(racers[var1].spriteId);
            racers[var1].initAsAiRacer(var1);
            if (selectedEventCategory == 6) {
                racers[var1].isActive = false;
            }
        }
    }

    private static void km_ad_360() {
        playerRacer.paletteIndex = 0;
        menuSprites[playerSpriteId].um_d_285(0);
        menuSprites[playerSpriteId].um_a_83(0, 1, 127);
        playerRacer.allStarAnimFrameCount = menuSprites[playerSpriteId].um_a_68(3);
        playerRacer.allStarLoopFrames = 1;

        for (int var0 = 0; var0 < 10; var0++) {
            UCls_c.um_a_82(playerSpriteId, var0, 4);
        }

        UCls_c.um_b_236(playerSpriteId, 4, 4);

        for (int var1 = 43; var1 <= 48; var1++) {
            UCls_c.um_a_82(playerSpriteId, var1, 4);
        }

        UCls_c.um_a_82(playerSpriteId, 23, 4);
        UCls_c.um_b_236(playerSpriteId, 2, 4);
        UCls_c.um_b_236(playerSpriteId, 5, 4);
        RaceEntity.k_ok_a = menuSprites[playerSpriteId];
        RaceEntity.k_ok_b = menuSprites[49];
        RaceEntity.k_i_aa = menuSprites[playerSpriteId].um_a_68(2);
        RaceEntity.k_ok_c = menuSprites[54];
        RaceEntity.k_oo_g = new UCls_m(playerSpriteId, 2, RacerTuning.WALL_CRASH_TIME, 1, false);
        RaceEntity.k_oo_h = new AlphaSpriteAnimator(50, 0, RacerTuning.WALL_CRASH_TIME, 1, false);
    }

    private static void km_ae_362() {
        for (int var0 = 0; var0 < racers.length; var0++) {
            int var1 = racers[var0].spriteId;
            if (racers[var0].spriteId != playerSpriteId) {
                racers[var0].paletteIndex = 0;
                racers[var0].allStarAnimFrameCount = menuSprites[var1].um_a_68(3);
                racers[var0].allStarLoopFrames = 1;
                menuSprites[racers[var0].spriteId].um_a_83(0, 1, 127);
                UCls_c.um_a_103(var1, 5, 4, true);
                UCls_c.um_a_103(var1, 2, 4, true);
            }
        }

        for (int i = 0; i < um_h_322(); i++) {
            int var3;
            if ((var3 = getDriverSpriteId(i)) != playerSpriteId) {
                um_k_347(var3);
            }
        }
    }

    private static void setupProjectileSprites() {
        for (int var0 = 0; var0 < u_ai_ad.length; var0++) {
            int var1 = menuSprites[u_ai_ad[var0]].um_a_64();

            for (int var2 = 0; var2 < var1; var2++) {
                UCls_c.um_a_82(u_ai_ad[var0], var2, 4);
            }
        }

        for (int var3 = 0; var3 < u_ai_ad.length; var3++) {
            um_k_347(u_ai_ad[var3]);
        }
    }

    private static void um_J_28() {
        requireMenuSprite(playerSpriteId);
        requireMenuSprite(49);
        requireMenuSprite(54);
        requireMenuSprite(30);
        requireMenuSprite(31);
        requireMenuSprite(32);
        requireMenuSprite(59);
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

        for (int var0 = 0; var0 < u_ai_ad.length; var0++) {
            requireMenuSprite(u_ai_ad[var0]);
        }

        byte var1 = 0;
        if (raceEventType[var1] == 4) {
            requireMenuSprite(36);
        }

        for (int i = 0; i < um_h_322(); i++) {
            um_a_112(getDriverSpriteId(i), 1, false, false);
        }

        requireMenuSprite(56);
        if (menuSprites[3] == null) {
            requireMenuSprite(3);
        }

        if (u_i_eq >= 0) {
            requireMenuSprite(u_i_eq);
        }

        if (u_i_ex >= 0) {
            requireMenuSprite(u_i_ex);
        }

        if (u_i_eA >= 0) {
            requireMenuSprite(u_i_eA);
        }
    }

    private static void um_a_187(SoundManager var0) {
        if (var0 != null) {
            var0.u_oi_a = null;
        }
    }

    private static void um_b_258(boolean param0) { int var0 = param0 ? 1 : 0;
        switch (u_i_bc) {
            case 0:
                if (((var0) != 0)) {
                    um_c_279(false);
                } else {
                    u_aaai_e = null;
                    um_k_347(1);
                    um_k_347(2);
                    um_k_347(10);
                    um_k_347(57);

                    for (int i = 0; i < um_h_322(); i++) {
                        if ((var0 = ((getDriverSpriteId(i)))) >= 0) {
                            um_k_347(var0);
                        }

                        int var2;
                        if ((var2 = getDriverPortraitSpriteId(i)) >= 0 && i != u_i_bM) {
                            um_k_347(var2);
                        }
                    }

                    u_aimage_b[3] = null;
                }

                um_n_364(0, 100);
                um_n_364(u_i_fq, 120);
                byte var3 = 0;
                int var4 = 0 + raceTrackIndex[var3];

                try {
                    GameEngine.um_a_148("/7");
                    byte[] bytes = GameEngine.um_a_75(var4);
                    GameEngine.um_i_331();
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
                    slotSegmentIndex = new int[42];
                    slotCameraX = new int[42];
                    slotCameraDepth = new int[42];
                    maybeSlotCameraY = new int[42];
                    slotHeading = new int[42];
                    slotDirX = new int[42];
                    slotDirZ = new int[42];
                    slotDirY = new int[42];
                    u_ai_aD = new int[42];
                    u_ai_aE = new int[42];
                    u_ai_aF = new int[42];
                    u_ai_aG = new int[42];
                    u_as_n = new short[42];
                    u_aaop_a = new RaceEntity[42][10];
                    u_ai_aK = new int[42];
                    u_ai_aL = new int[42];
                    u_ai_aM = new int[42];
                    u_ai_aH = new int[42];
                    u_ai_aI = new int[42];
                    u_ai_aJ = new int[42];
                    u_ai_aS = new int[4];
                    return;
                }
                break;
            case 6:
                var0 = (byte)0;
                um_K_33(raceTrackIndex[var0]);
                engineClassPercent = 70 + 15 * u_as_a[18];
                if (selectedEventCategory == 6) {
                    engineClassPercent = 70;
                    return;
                }
                break;
            case 7:
                u_i_eH = k_ai_al[5];
                k_i_dG = k_ai_al[7];
                k_i_dH = k_ai_al[9];
                k_aaimage_a = new Image[k_as_j.length][135];
                k_aimage_c = new Image[k_as_j.length];
                GameEngine.um_a_148("/10");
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
                int var10 = u_i_bd++;
                if (k_aimage_c[var10] != null) {
                    u_i_ct = k_aimage_c[var10].getWidth();
                    u_i_cu = k_aimage_c[var10].getHeight();
                    if (k_ai_am == null || k_ai_am.length != u_i_ct * u_i_cu) {
                        k_ai_am = null;
                        k_ai_am = new int[u_i_ct * u_i_cu];
                    }

                    getImageRgb(k_aimage_c[var10], k_ai_am, 0, u_i_ct, 0, 0, u_i_ct, u_i_cu);
                    k_aimage_c[var10] = null;
                    var0 = 0;
                    int var11 = 0;
                    if (u_i_dP == 2) {
                        var11 = (u_i_dO - 50 << 7) / 100;
                        var0 = 1052693;
                    }

                    um_a_212(k_ai_am, k_aaimage_a[var10], 25, 1100, k_ai_al[3], k_ai_al[4], k_ai_al[2], var0, var11);
                }

                if (u_i_bd < k_as_j.length) {
                    u_i_bc--;
                    return;
                }

                u_i_bd = 0;
                return;
            case 11:
                k_as_k = new short[135];

                for (int var12 = 0; var12 < 135; var12++) {
                    if (k_aaimage_a[0][var12] != null) {
                        k_as_k[var12] = (short)(k_aaimage_a[0][var12].getWidth() / (laneDivisions >> 1));
                    }
                }

                k_ai_am = null;
                convertBoostPadImages();
                createHazeGradientImage(0, 40, 20);
                GameEngine.um_i_331();
                return;
            case 12:
                GameEngine.um_j_338();
                GameEngine.um_a_151(u_str_k, 2);
                GameEngine.um_i_331();
                if (!u_z_B || u_i_bH == 0) {
                    GameEngine.um_a_148("/3");
                    um_E_13();
                    (playerRacer = new RaceEntity(0)).k_i_aq = getDriverField(u_i_bu, 0);
                    applyDriverStats(playerRacer.k_i_aq, playerRacer);
                    playerSpriteId = getDriverSpriteId(u_i_bu);
                    playerSecondarySpriteId = getDriverSecondarySpriteId(u_i_bu);
                    playerRacer.spriteId = playerSpriteId;
                    playerRacer.maybeSecondarySpriteId = playerSecondarySpriteId;
                    playerRacer.driverName = GameEngine.um_b_228(getDriverNameTextId(u_i_bu));
                    playerRacer.characterType = getCharacterTypeForSprite(playerSpriteId);
                    racers[racers.length - 1] = playerRacer;
                    GameEngine.um_i_331();
                }

                itemProjectiles = new RaceEntity[10];

                for (int var13 = 0; var13 < 10; var13++) {
                    itemProjectiles[var13] = new RaceEntity(2);
                    itemProjectiles[var13].gearTopSpeeds = new int[1];
                    itemProjectiles[var13].gearTopSpeeds[0] = 341333;
                }
                break;
            case 13:
                if (!u_z_B || u_i_bH == 0) {
                    um_F_16();
                }

                GameEngine.um_i_331();
                return;
            case 14:
                GameEngine.um_j_338();
                GameEngine.um_a_151(u_str_k, 3);
                GameEngine.um_i_331();
                return;
            case 15:
                return;
            case 16:
                um_J_28();
                GameEngine.um_a_148("/9");
                return;
            case 17:
                while (u_i_bd < 60 && !u_az_a[u_i_bd]) {
                    u_i_bd++;
                    u_i_bg++;
                }

                if (u_i_bd < 60) {
                    um_a_122(u_i_bd, false);
                    u_az_a[u_i_bd] = false;
                    u_i_bd++;
                    u_i_bc--;
                    return;
                }

                u_i_bd = 0;
                GameEngine.um_i_331();
                return;
            case 18:
                return;
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
                int var14 = u_i_bc;
                switch (u_i_bc) {
                    case 19:
                        UCls_c.um_a_79(59, 22);
                        return;
                    case 20:
                        if (selectedEventCategory != 6) {
                            return;
                        }

                        return;
                    case 21:
                    case 24:
                    case 25:
                        return;
                    case 22:
                        menuSprites[31].um_c_268(0, 187);
                        return;
                    case 23:
                        menuSprites[56].um_d_288(0, 1);
                        return;
                    case 26:
                        if (u_i_eq >= 0) {
                            menuSprites[u_i_eq].um_d_285(0);
                            menuSprites[u_i_eq].um_a_85(0, 0, -1, -1);
                            menuSprites[u_i_eq].um_a_65();
                            u_i_ev = menuSprites[u_i_eq].um_f_308(0);
                            menuSprites[u_i_eq].um_g_316(0);
                        } else {
                            u_i_ev = DeviceConfig.screenWidth << 1;
                        }

                        var0 = (u_i_ev);
                        u_i_ew = (u_i_ev << DeviceConfig.fixedPointShift) / 360;
                        if (u_i_ex >= 0) {
                            menuSprites[u_i_ex].um_a_85(0, 0, -1, -1);
                            menuSprites[u_i_ex].um_a_65();
                            u_i_eF = menuSprites[u_i_ex].um_f_308(0);
                            menuSprites[u_i_ex].um_g_316(0);
                            int var15 = u_i_eF;
                            u_i_eG = u_i_eF << DeviceConfig.fixedPointShift;
                        } else {
                            u_i_eG = (u_i_eF = DeviceConfig.screenWidth << 1) << DeviceConfig.fixedPointShift;
                        }

                        if (u_i_eA >= 0) {
                            menuSprites[u_i_eA].um_a_85(0, 0, -1, -1);
                            menuSprites[u_i_eA].um_a_65();
                        }

                        return;
                    default:
                        return;
                }
            case 27:
                u_oi_a = menuSprites[59];
                RaceEffects.km_a_87();
                var0 = (byte)0;
                um_X_60(raceTrackIndex[var0]);
                KCls_v.um_b_236(24, 0, 2);
                um_k_347(24);
                menuSprites[29].u_i_d = 1;
                KCls_v.um_b_236(29, 0, 3);
                KCls_v.um_b_236(29, 3, 2);
                KCls_v.um_b_236(29, 1, 2);
                KCls_v.um_b_236(29, 2, 2);
                KCls_v.um_b_236(26, 0, 3);
                um_k_347(26);
                KCls_v.um_b_236(30, 7, 3);
                KCls_v.um_b_236(30, 3, 3);
                UCls_c.um_b_236(30, 6, 3);
                KCls_v.um_a_82(30, 19, 3);
                UCls_c.um_b_236(30, 0, 3);
                UCls_c.um_b_236(30, 1, 3);
                UCls_c.um_b_236(30, 8, 3);
                UCls_c.um_b_236(30, 2, 3);
                um_k_347(30);
                UCls_c.um_b_236(31, 0, 3);
                UCls_c.um_b_236(31, 1, 3);
                um_k_347(31);
                UCls_c.um_b_236(27, 0, 3);
                um_k_347(27);
                KCls_v.um_b_236(32, 0, 2);
                um_k_347(32);
                KCls_v.um_b_236(53, 0, 2);
                KCls_v.um_b_236(53, 1, 2);
                KCls_v.um_b_236(53, 2, 2);
                um_k_347(53);
                UCls_c.um_a_79(28, 0);
                UCls_c.um_a_79(28, 1);
                UCls_c.um_a_79(28, 2);
                um_k_347(28);

                for (int var16 = 0; var16 < racers.length; var16++) {
                    racers[var16].u_om_a = new UCls_m(false);
                    racers[var16].u_ob_a = new AlphaSpriteAnimator(false);
                    racers[var16].u_om_d = new UCls_m(false);
                    racers[var16].u_om_c = new UCls_m(false);
                    racers[var16].u_om_b = new UCls_m(false);
                    racers[var16].u_ob_b = new AlphaSpriteAnimator(false);
                    racers[var16].u_om_e = new UCls_m(false);
                }

                KCls_v.um_a_82(25, 21, 4);
                return;
            case 28:
                return;
            case 29:
                km_ae_362();
                setupProjectileSprites();
                return;
            case 30:
                km_ad_360();
                return;
            case 31:
                u_i_bd = 0;
                GameEngine.um_a_148("/12");
                u_z_r = true;
                return;
            case 32:
                um_ah_222();
                return;
            case 33:
                u_z_r = false;
                prepareRaceSprites();
                return;
            case 34:
                for (int var17 = 0; var17 < 92; var17++) {
                    int var18 = var17;
                    u_aoi_b[var18] = null;
                }

                return;
            case 35:
                return;
            case 36:
                return;
            case 37:
                return;
            case 38:
                GameEngine.atan2(100, 0);
                u_i_X = 0;
                return;
            case 39:
                isRaceLoaded = false;
        }
    }

    private static void um_c_279(boolean var0) {
        if (var0) {
            slotSegmentIndex = null;
            slotCameraX = null;
            slotCameraDepth = null;
            maybeSlotCameraY = null;
            slotHeading = null;
            slotDirX = null;
            slotDirZ = null;
            slotDirY = null;
            u_ai_aD = null;
            u_ai_aE = null;
            u_ai_aF = null;
            u_ai_aG = null;
            u_as_n = null;
            u_aaop_a = null;
            u_ai_aK = null;
            u_ai_aL = null;
            u_ai_aM = null;
            u_ai_aH = null;
            u_ai_aI = null;
            u_ai_aJ = null;
            u_ai_aS = null;
            miniMapPoints = null;
            u_oi_a = null;
            RaceEntity.k_ok_b = null;
            RaceEntity.k_ok_a = null;
            RaceEntity.k_ok_c = null;
            RaceEntity.k_oo_g = null;
            RaceEntity.k_oo_h = null;
            um_k_347(playerSpriteId);
            um_k_347(49);
            um_k_347(54);
            um_k_347(53);
            um_k_347(30);
            um_k_347(31);
            um_k_347(32);
            um_k_347(13);
            um_k_347(59);
            UCls_c.um_b_233(59, 22);
            um_k_347(11);
            um_k_347(12);
            um_k_347(14);
            um_k_347(25);
            um_k_347(29);
            um_k_347(24);
            um_k_347(26);
            um_k_347(27);
            um_k_347(28);

            for (int var1 = 0; var1 < u_ai_ad.length; var1++) {
                um_k_347(u_ai_ad[var1]);
            }

            um_k_347(56);
            um_a_187(u_ot_a);
            um_a_187(null);
            KCls_v.um_a_79(50, 0);
            KCls_v.um_a_79(50, 1);
            KCls_v.um_a_79(50, 2);
            KCls_v.um_a_79(50, 3);
            KCls_v.um_a_79(50, 4);
            KCls_v.um_a_79(50, 5);
            KCls_v.um_b_233(50, 0);
            RaceEffects.releaseEffects();
            if (hazardAnimationId >= 0) {
                UCls_c.um_c_268(24, hazardAnimationId);
            }

            UCls_c.um_c_268(30, 0);
            if (u_az_c != null) {
                for (int var2 = 0; var2 < 92; var2++) {
                    if (u_az_c[var2 << 2]) {
                        u_az_c[var2 << 2] = false;
                        if (u_az_c[(var2 << 2) + 1]) {
                            u_az_c[(var2 << 2) + 1] = false;
                            UCls_c.um_b_243(var2, 0, true);
                        } else {
                            u_az_c[(var2 << 2) + 1] = false;
                            UCls_c.um_a_108(var2, 0, true);
                        }
                    }
                }
            }

            if (playerRacer != null) {
                for (int var3 = 0; var3 < 10; var3++) {
                    UCls_c.um_b_233(playerSpriteId, var3);
                }

                for (int var4 = 43; var4 <= 48; var4++) {
                    UCls_c.um_b_233(playerSpriteId, var4);
                }

                UCls_c.um_b_233(playerSpriteId, 23);
                UCls_c.um_c_268(playerSpriteId, 2);
                UCls_c.um_c_268(playerSpriteId, 5);
            }

            if (racers != null) {
                for (int var5 = 0; var5 < racers.length - 1; var5++) {
                    if (racers[var5] != null) {
                        int var6 = racers[var5].spriteId;
                        UCls_c.um_b_233(racers[var5].spriteId, 5);
                        UCls_c.um_b_233(var6, 2);
                        UCls_c.um_b_233(var6, 13);
                        UCls_c.um_b_233(var6, 16);
                    }
                }
            }

            KCls_v.um_b_233(24, 0);
            KCls_v.um_b_233(29, 0);
            KCls_v.um_b_233(29, 3);
            KCls_v.um_b_233(29, 1);
            KCls_v.um_b_233(29, 2);
            KCls_v.um_b_233(26, 0);
            KCls_v.um_b_233(30, 7);
            KCls_v.um_b_233(30, 3);
            UCls_c.um_c_268(30, 6);
            KCls_v.um_a_79(30, 19);
            UCls_c.um_c_268(30, 0);
            UCls_c.um_c_268(30, 1);
            UCls_c.um_c_268(30, 8);
            UCls_c.um_c_268(30, 2);
            UCls_c.um_c_268(31, 0);
            UCls_c.um_c_268(31, 1);
            UCls_c.um_c_268(27, 0);
            KCls_v.um_b_233(32, 0);
            KCls_v.um_b_233(53, 0);
            KCls_v.um_b_233(53, 1);
            KCls_v.um_b_233(53, 2);
            UCls_c.um_b_233(28, 0);
            UCls_c.um_b_233(28, 1);
            UCls_c.um_b_233(28, 2);
            KCls_v.um_a_79(25, 21);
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

        if (u_i_eq >= 0) {
            um_k_347(u_i_eq);
        }

        if (u_i_ex >= 0) {
            um_k_347(u_i_ex);
        }

        if (u_i_eA >= 0) {
            um_k_347(u_i_eA);
        }

        k_ai_al = null;
        k_as_j = null;
        u_ai_aN = null;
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

        u_ai_aO = null;
        u_ab_o = null;
        if (u_aai_x != null) {
            for (int var12 = 0; var12 < u_aai_x.length; var12++) {
                u_aai_x[var12] = null;
            }

            u_aai_x = null;
        }

        u_ai_aP = null;
        u_ab_p = null;
        u_as_o = null;
        u_ai_aV = null;
        segmentCurve = null;
        segmentSlope = null;
        segmentRoadFlags = null;
        maybeTrackShortGroups = null;
        trackLongTableA = null;
        trackLongPairTable = null;
        u_ai_aQ = null;
        u_ai_aR = null;
        u_ab_b = null;
        u_ab_s = null;
        segmentRoadsideImage = null;
        segmentObjects = null;
        segmentSurfaceStyle = null;
        maybeSegmentByteS = null;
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

        um_Y_61();
        u_image_b = null;
        u_graphics_b = null;
    }

    private static Image loadImageFromPack(int var0) {
        byte[] bytes;
        return var0 < 0 ? null : Image.createImage(bytes = GameEngine.um_a_75(var0), 0, bytes.length);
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

    private static void um_K_31() {
        switch (u_i_bc) {
            case 0:
                u_str_n = u_str_n + "1";
                um_c_279(true);
                um_n_364(0, 100);
                um_n_364(u_i_fq, 120);
                GameEngine.mapKey(false, 50, 8);
                GameEngine.mapKey(false, 52, 10);
                GameEngine.mapKey(false, 54, 12);
                GameEngine.mapKey(false, 56, 14);
                GameEngine.mapKey(false, 53, 11);
                return;
            case 1:
                u_str_n = u_str_n + "3";
                GameEngine.um_a_151(u_str_k, 2);
                loadGameTables();
                loadDriverStats();
                loadEventTables();

                for (int var0 = 0; var0 < u_as_f.length / 8; var0++) {
                    loadTrackOutline(um_E_14(var0));
                }
                break;
            case 2:
                u_str_n = u_str_n + "4";
                GameEngine.um_a_148("/10");
                u_aimage_b[3] = loadImageFromPack(3);
                GameEngine.um_i_331();
                return;
            case 3:
                u_str_n = u_str_n + "6";
                if (u_i_bi == 5) {
                    um_a_112(1, 1, true, true);
                }

                um_a_112(2, 1, false, false);
                if (menuSprites[24] == null) {
                    um_a_112(24, 1, false, false);
                }

                requireMenuSprite(9);
                requireMenuSprite(10);
                um_a_112(57, 1, true, true);
                um_a_112(8, 1, true, true);
                um_a_112(58, 1, true, true);
                um_a_112(13, 1, false, false);
                requireMenuSprite(29);
                requireMenuSprite(25);

                for (int i = 0; i < um_h_322(); i++) {
                    um_a_112(getDriverSpriteId(i), 1, false, false);
                    um_a_112(getDriverPortraitSpriteId(i), 1, false, false);
                }

                u_i_bd = 0;
                GameEngine.um_a_148("/9");
                return;
            case 4:
                for (u_str_n = u_str_n + "7"; u_i_bd < 60 && !u_az_a[u_i_bd]; u_i_bg++) {
                    u_i_bd++;
                }

                if (u_i_bd < 60) {
                    um_a_122(u_i_bd, false);
                    u_i_bd++;
                    u_i_bc--;
                    return;
                }

                u_i_bd = 0;
                return;
            case 5:
                u_str_n = u_str_n + "8";
                GameEngine.um_i_331();
                u_i_bd = 0;
                return;
            case 6:
                for (u_str_n = u_str_n + "9"; u_i_bd < 60 && !u_az_a[u_i_bd]; u_i_bg++) {
                    u_i_bd++;
                }

                if (u_i_bd < 60) {
                    um_j_340(u_i_bd);
                    u_az_a[u_i_bd] = false;
                    u_i_bd++;
                    u_i_bc--;
                    return;
                }

                u_i_bd = 0;
                return;
            case 7:
                u_str_l = u_str_l + "a";
                int[] ints = AnimatedSprite.um_a_129(4, (int[])menuSprites[9].um_a_69(0));
                menuSprites[9].um_a_128(1, ints);
                menuSprites[9].u_i_d++;
                menuSprites[9].um_c_265(u_i_fq);
                menuSprites[10].um_a_130(4, (int[])menuSprites[10].um_a_69(0), 1);
                menuSprites[10].um_c_265(u_i_fq);

                for (int i2 = 0; i2 < um_h_322(); i2++) {
                    int var4;
                    if ((var4 = getDriverPortraitSpriteId(i2)) >= 0) {
                        ints = AnimatedSprite.um_a_129(4, (int[])menuSprites[var4].um_a_69(0));
                        menuSprites[var4].um_a_128(1, ints);
                        menuSprites[var4].u_i_d++;
                        menuSprites[var4].um_c_265(u_i_fq);
                    }
                }
                break;
            case 8:
                u_str_l = u_str_l + "b";

                for (int i3 = 0; i3 < um_h_322(); i3++) {
                    int var6;
                    if ((var6 = getDriverSpriteId(i3)) >= 0) {
                        um_k_347(var6);
                    }
                }
                break;
            case 9:
                u_str_n = u_str_n + "5";
                return;
            case 10:
                u_str_l = u_str_l + "c";
                GameEngine.um_a_148("/4");
                return;
            case 11:
                u_str_l = u_str_l + "d";
                if (u_aoi_c[2] == null) {
                    u_aoi_c[2] = loadSpriteImpl(2, 15, 255, true, true);
                    u_aoi_c[2].um_c_265(0);
                }

                if (u_aoi_c[1] == null) {
                    u_aoi_c[1] = loadSpriteImpl(1, 15, 255, true, true);
                    u_aoi_c[1].um_c_265(0);
                    return;
                }
                break;
            case 12:
                u_str_l = u_str_l + "e";
                short[] shorts = (short[])GameEngine.um_a_69(5);
                u_aoi_c[2].um_a_213(shorts);
                shorts = (short[])GameEngine.um_a_69(4);
                u_aoi_c[1].um_a_213(shorts);
                return;
            case 13:
                u_str_l = u_str_l + "f";
                GameEngine.um_i_331();
                return;
            case 14:
                u_str_l = u_str_l + "g";
                if (u_z_K) {
                    return;
                }

                GameEngine.um_a_148("/8");
                return;
            case 15:
                u_str_l = u_str_l + "h";
                if (u_z_K) {
                    return;
                }

                if (!u_z_J && u_oy_a == null) {
                    u_oy_a = new SimpleAudioPlayer(23, false);
                }

                for (int var8 = 0; var8 < 23; var8++) {
                    byte[] bytes = GameEngine.um_a_75(var8);
                    boolean var10 = false;
                    if (bytes.length > 0) {
                        u_az_b[var8] = true;
                        if (u_z_J) {
                            if (var8 >= 8) {
                                var10 = true;
                            }

                            SoundManager.um_a_201(bytes, GameEngine.u_i_aS, var8, var10);
                        } else {
                            SimpleAudioPlayer.setSoundData(var8, bytes, SimpleAudioPlayer.formatForId(var8));
                        }
                    } else {
                        u_az_b[var8] = false;
                    }
                }

                return;
            case 16:
                u_str_m = u_str_m + "A";
                if (u_z_K) {
                    return;
                }

                u_z_K = true;
                GameEngine.um_i_331();
                break;
            case 17:
                u_str_n = u_str_n + "2";
                InGamePromotion.um_a_179(GloftSORA.instance, GameEngine.u_ol_a, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                (u_ai_aX = new int[24])[0] = 0;
                u_ai_aX[1] = 21;
                u_ai_aX[2] = 32;
                u_ai_aX[3] = 23;
                u_ai_aX[4] = 24;
                u_ai_aX[5] = 25;
                u_ai_aX[16] = 0;
                u_ai_aX[18] = 25;
                u_ai_aX[19] = 26;
                u_ai_aX[10] = 23;
                u_ai_aX[12] = 24;
                u_ai_aX[11] = 25;
                return;
        }
    }

    private static void loadGameTables() {
        GameEngine.um_a_148("/6");
        GameEngine.um_w_390(0);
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

        GameEngine.um_i_331();
    }

    private static int um_h_322() {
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
        if (u_ai_d == null) {
            u_ai_d = new int[10];
        }

        u_i_fm = GameEngine.FIXED_ONE;
        GameEngine.um_a_148("/13");
        GameEngine.um_w_390(var0);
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
        readRgbColor();
        k_ai_al[11] = readRgbColor();
        k_ai_al[12] = readRgbColor();
        if ((u_i_eI = GameEngine.readByte() & 0xFF) != 0) {
            for (int var3 = 0; var3 < u_i_eI; var3++) {
                GameEngine.skipPackBytes(4);
            }
        }

        u_i_fg = GameEngine.readByte() & 0xFF;
        u_i_fh = GameEngine.readByte() & 0xFF;
        u_i_fi = GameEngine.readByte() & 0xFF;
        u_i_fj = GameEngine.readByte() & 0xFF;
        u_i_fk = GameEngine.readByte() & 0xFF;
        weatherIntensity = GameEngine.randomRange(u_i_fj, u_i_fk);
        u_i_fl = u_i_fl + GameEngine.randomRange(2, 5);
        int var4;
        if ((var4 = GameEngine.randomRange(0, 100)) < u_i_fg) {
            u_i_dP = 2;
        } else if (var4 < u_i_fg + u_i_fi) {
            u_i_dP = 3;
        } else if (var4 < u_i_fh) {
            u_i_dP = 0;
        } else {
            u_i_dP = 1;
        }

        u_i_dO = GameEngine.randomRange(50, 150);
        if (var0 == 3 || var0 == 5) {
            u_i_dP = 0;
        }

        if (var0 == 0) {
            u_i_dP = 1;
        }

        k_ai_al[13] = GameEngine.readByte() & 0xFF;
        if ((u_i_em = GameEngine.readShortLE()) > 0) {
            u_ai_aN = new int[u_i_em];
            u_aaas_b = new short[u_i_em][][];
            u_aas_f = new short[u_i_em][];

            for (int var5 = 0; var5 < u_i_em; var5++) {
                if ((var1 = GameEngine.readByte() & 0xFF) > 0) {
                    u_aas_f[var5] = new short[var1 << 1];

                    for (int var6 = 0; var6 < u_aas_f[var5].length; var6++) {
                        u_aas_f[var5][var6] = (short)GameEngine.readShortLE();
                    }
                }

                u_ai_aN[var5] = GameEngine.readByte() & 0xFF;
                u_aaas_b[var5] = new short[u_ai_aN[var5]][];
                int var7 = 0;

                for (int var8 = 0; var8 < u_ai_aN[var5]; var8++) {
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

        if ((u_i_en = GameEngine.readShortLE()) > 0) {
            u_ai_aO = new int[u_i_en];
            u_ab_o = new byte[u_i_en];
            u_aai_x = new int[u_i_en][2];

            for (int var12 = 0; var12 < u_i_en; var12++) {
                u_ai_aO[var12] = GameEngine.readShortLE();
                u_ab_o[var12] = (byte)GameEngine.readByte();

                for (int var13 = 0; var13 < 2; var13++) {
                    u_aai_x[var12][var13] = readRgbColor();
                }
            }
        }

        if ((u_i_eo = GameEngine.readByte() & 0xFF) > 0) {
            u_ai_aP = new int[u_i_eo * 13];

            for (int var14 = 0; var14 < u_i_eo; var14++) {
                u_ai_aP[var14 * 13] = readRgbColor();
                u_ai_aP[var14 * 13 + 1] = readRgbColor();
                u_ai_aP[var14 * 13 + 2] = readRgbColor();
                u_ai_aP[var14 * 13 + 5] = GameEngine.readByte() & 0xFF;
                u_ai_aP[var14 * 13 + 6] = GameEngine.readByte() & 0xFF;
                u_ai_aP[var14 * 13 + 7] = GameEngine.readShortLE();
                u_ai_aP[var14 * 13 + 8] = GameEngine.readByte() & 0xFF;
                u_ai_aP[var14 * 13 + 9] = GameEngine.readByte() & 0xFF;
                u_ai_aP[var14 * 13 + 10] = GameEngine.readByte() & 0xFF;
                u_ai_aP[var14 * 13 + 11] = GameEngine.readByte() & 0xFF;
                u_ai_aP[var14 * 13 + 12] = GameEngine.readByte() & 0xFF;
            }
        }

        if ((u_i_ep = GameEngine.readShortLE()) > 0) {
            u_ab_p = new byte[u_i_ep];
            u_as_o = new short[u_i_ep];

            for (int var15 = 0; var15 < u_i_ep; var15++) {
                u_ab_p[var15] = (byte)GameEngine.readByte();
                u_as_o[var15] = (short)GameEngine.readShortLE();
            }
        }

        segmentCount = GameEngine.readShortLE();
        objectSlotsPerSegment = GameEngine.readByte() & 0xFF;
        u_i_ex = k_ai_al[0] = readSignedByte();
        u_i_ey = 0;
        u_i_eC = readSignedShort();
        u_i_ez = 0;
        u_i_eA = -1;
        switch (var0) {
            case 0:
            case 1:
            case 4:
                u_i_ex = 22;
                break;
            case 2:
            case 3:
            default:
                u_i_ex = -1;
        }

        u_ai_aV = new int[3];

        for (int var16 = 0; var16 < u_ai_aV.length; var16++) {
            u_ai_aV[var16] = milliToFixed((GameEngine.readByte() & 0xFF) * 1000);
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

            segmentSlope[var17] = GameEngine.fixedToInt(var0 * GameEngine.ANGLE_FULL_CIRCLE / 360 * u_i_fm);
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

        u_ai_aQ = new int[segmentCount];
        u_ai_aR = new int[segmentCount];

        for (int var21 = 0; var21 < segmentCount; var21++) {
            u_ai_aQ[var21] = GameEngine.readByte() & 0xFF;
            u_ai_aR[var21] = GameEngine.readByte() & 0xFF;
        }

        u_i_av = GameEngine.readShortLE();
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

        segmentObjects = new short[var0 = segmentCount * objectSlotsPerSegment];

        for (int var26 = 0; var26 < var0; var26++) {
            segmentObjects[var26] = (short)GameEngine.readShortLE();
        }

        itemBoxCollectedMask = new byte[segmentCount];
        ringCollectedMask = new byte[segmentCount];
        segmentHazardHit = new int[segmentCount];
        segmentSurfaceStyle = new byte[segmentCount];

        for (int var27 = 0; var27 < segmentCount; var27++) {
            segmentSurfaceStyle[var27] = (byte)GameEngine.readByte();
        }

        maybeSegmentByteS = new byte[segmentCount];

        for (int var28 = 0; var28 < segmentCount; var28++) {
            maybeSegmentByteS[var28] = (byte)GameEngine.readByte();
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
                u_as_p = new short[var1 * 3];

                for (int var31 = 0; var31 < var1; var31++) {
                    var0 = var31 * 3;
                    u_as_p[var0] = (short)GameEngine.readShortLE();
                    u_as_p[var0 + 1] = (short)(GameEngine.readByte() & 0xFF);
                    u_as_p[var0 + 2] = (short)(GameEngine.readByte() & 0xFF);
                }
            } else {
                GameEngine.skipPackBytes(var1 << 2);
            }
        } else {
            isTutorialRace = false;
        }

        u_i_eq = readSignedByte();
        u_i_er = GameEngine.readByte() & 0xFF;
        u_i_eu = u_i_es = readSignedShort();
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

        GameEngine.um_i_331();
    }

    public static int um_j_339(int var0) {
        int var1;
        return ((var1 = segmentSlope[var0]) << DeviceConfig.fixedPointShift) / u_i_fm;
    }

    private static void um_a_212(int[] ints, Image[] images, int var2, int var3, int var4, int var5, int var6, int var7, int var8) {
        int var9 = 25;
        int var10 = 0;

        while (var9 <= 1100) {
            int var11 = 0;
            if (var9 >= var5) {
                var11 = -((var9 - var5 << 7) / (1100 - var5));
            } else if (var9 <= var4) {
                var11 = (var9 - var4 << 6) / (25 - var4);
            }

            var3 = (var3 = 256000 / var9) * (u_i_cu - 1) / var6 % u_i_cu;
            int var12 = var11;
            int var13 = var8;
            int var14 = var7;
            boolean var15 = true;
            int var16 = var3;
            int var17 = var9;
            int[] ints2 = u_ai_r;
            int[] ints3 = ints;
            int var20 = (u_i_ct << 8) / var17;

            for (int var21 = 0; var21 < 1; var21++) {
                int var22 = var16 + var21;

                while (var22 >= u_i_cu) {
                    var22 -= u_i_cu;
                }

                var22 = u_i_ct * var22 << 8;
                int var23 = var21 * var17;

                for (int var24 = 0; var24 < var17; var24++) {
                    int var25 = ints3[var22 >> 8];
                    if (((var22 >> 8) + 1) % u_i_ct != 0) {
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

    private static void loadEventTables() {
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

        for (int var2 = 0; var2 < u_as_f.length / 8; var2++) {
            int var3 = var2;
            short var4;
            if ((var4 = u_as_f[(var3 << 3) + 1]) != -1) {
                GameEngine.um_w_390(var4);
                int var5 = GameEngine.readByte() & 0xFF;
                trackNameTextIds[var4] = new int[var5];
                trackInfoB[var4] = new int[var5];
                trackInfoC[var4] = new int[var5];
                trackInfoD[var4] = new int[var5];
                trackInfoE[var4] = new int[var5];
                trackInfoF[var4] = new int[var5];
                trackInfoG[var4] = new int[var5];
                trackInfoH[var4] = new int[var5];
                trackInfoI[var4] = new int[var5];
                trackInfoJ[var4] = new int[var5];

                for (int var6 = 0; var6 < var5; var6++) {
                    trackNameTextIds[var4][var6] = GameEngine.readShortLE();
                    trackInfoB[var4][var6] = GameEngine.readShortLE();
                    trackInfoC[var4][var6] = GameEngine.readShortLE();
                    trackInfoD[var4][var6] = GameEngine.readByte() & 0xFF;
                    trackInfoE[var4][var6] = GameEngine.readIntLE();
                    trackInfoF[var4][var6] = readSignedByte();
                    trackInfoG[var4][var6] = readSignedByte();
                    trackInfoH[var4][var6] = GameEngine.readByte() & 0xFF;
                    trackInfoI[var4][var6] = GameEngine.readByte() & 0xFF;
                    trackInfoJ[var4][var6] = GameEngine.readByte() & 0xFF;
                }

                var5 = GameEngine.readByte() & 0xFF;
                eventParams[var4] = new int[var5][17];
                eventLapBonus[var4] = new int[var5][];
                eventLapBonusCount[var4] = new int[var5];
                eventCollectibles[var4] = new int[var5][];
                eventCollectibleCount[var4] = new int[var5];
                eventExtraInts[var4] = new int[var5][];
                eventExtraIntCount[var4] = new int[var5];

                for (int var7 = 0; var7 < var5; var7++) {
                    eventParams[var4][var7][0] = GameEngine.readByte() & 0xFF;
                    eventParams[var4][var7][1] = readSignedInt();
                    eventParams[var4][var7][2] = readSignedInt();
                    eventParams[var4][var7][3] = readSignedInt();
                    eventParams[var4][var7][4] = GameEngine.readByte() & 0xFF;
                    eventParams[var4][var7][5] = GameEngine.readByte() & 0xFF;
                    eventParams[var4][var7][6] = readSignedShort();
                    eventParams[var4][var7][7] = readSignedShort();
                    eventParams[var4][var7][8] = readSignedByte();
                    eventParams[var4][var7][9] = readSignedByte();
                    eventParams[var4][var7][10] = readSignedByte();
                    eventParams[var4][var7][11] = readSignedByte();
                    eventParams[var4][var7][12] = GameEngine.readShortLE();
                    eventParams[var4][var7][13] = readSignedByte();
                    eventParams[var4][var7][14] = readSignedByte();
                    eventParams[var4][var7][15] = GameEngine.readByte() & 0xFF;
                    eventParams[var4][var7][16] = GameEngine.readByte() & 0xFF;
                    var3 = GameEngine.readByte() & 0xFF;
                    eventLapBonusCount[var4][var7] = var3;
                    eventLapBonus[var4][var7] = new int[var3 * 3];

                    for (int var8 = 0; var8 < var3; var8++) {
                        eventLapBonus[var4][var7][var8 * 3] = GameEngine.readShortLE();
                        eventLapBonus[var4][var7][var8 * 3 + 1] = GameEngine.readByte() & 0xFF;
                        eventLapBonus[var4][var7][var8 * 3 + 2] = GameEngine.readShortLE();
                    }

                    var3 = GameEngine.readByte() & 0xFF;
                    eventCollectibleCount[var4][var7] = var3;
                    eventCollectibles[var4][var7] = new int[var3 * 6];

                    for (int var9 = 0; var9 < var3; var9++) {
                        eventCollectibles[var4][var7][var9 * 6] = GameEngine.readByte() & 0xFF;
                        eventCollectibles[var4][var7][var9 * 6 + 1] = (short)GameEngine.readShortLE();
                        eventCollectibles[var4][var7][var9 * 6 + 2] = GameEngine.readByte() & 0xFF;
                        eventCollectibles[var4][var7][var9 * 6 + 3] = (short)GameEngine.readShortLE();
                        eventCollectibles[var4][var7][var9 * 6 + 4] = (short)GameEngine.readShortLE();
                        eventCollectibles[var4][var7][var9 * 6 + 5] = 0;
                    }

                    if ((var3 = GameEngine.readByte() & 0xFF) > 0) {
                        for (int var10 = 0; var10 < var3; var10++) {
                            GameEngine.readByte();
                            GameEngine.readShortLE();
                            GameEngine.readShortLE();
                            GameEngine.readShortLE();
                        }
                    }

                    if ((var3 = GameEngine.readByte() & 0xFF) > 0) {
                        eventExtraIntCount[var4][var7] = var3;
                        eventExtraInts[var4][var7] = new int[var3];

                        for (int var11 = 0; var11 < var3; var11++) {
                            eventExtraInts[var4][var7][var11] = GameEngine.readIntLE();
                        }
                    }

                    int var12 = um_E_14(var2);
                    int var13 = var7;
                    int var14 = var12;
                    var3 = var5;
                    if (eventShortLists == null) {
                        eventShortLists = new short[6][][];
                    }

                    if (eventShortLists[var14] == null) {
                        eventShortLists[var14] = new short[var3][];
                    }

                    if ((var3 = readSignedShort()) > 0) {
                        eventShortLists[var14][var13] = new short[var3];

                        for (int var15 = 0; var15 < var3; var15++) {
                            eventShortLists[var14][var13][var15] = (short)readSignedShort();
                        }
                    }

                    if (eventParams[var4][var7][0] < 7) {
                        bytes[var2 * 7 + eventParams[var4][var7][0]] = 1;
                        bytes2[var2 * 7 + eventParams[var4][var7][0]] = (byte)var7;
                    }
                }
            }
        }

        GameEngine.um_i_331();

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
            byte[] bytes3 = GameEngine.loadRms("Sonic_Racing_Time_Attack");
            if (u_ai_u != null) {
                if (bytes3 != null && bytes3[0] == u_ai_u.length) {
                    for (int var22 = 0; var22 < u_ai_u.length; var22++) {
                        u_ai_u[var22] = readIntLE(bytes3, 1 + (var22 << 2));
                    }
                } else {
                    um_o_365();
                }
            }

            bytes3 = GameEngine.loadRms("Sonic_Racing_Mode_Record");
            if (u_ai_v != null) {
                if (bytes3 == null || bytes3[0] != u_ai_v.length + u_ai_w.length) {
                    um_n_361();
                    return;
                }

                for (int var23 = 0; var23 < u_ai_v.length; var23++) {
                    u_ai_v[var23] = readIntLE(bytes3, 1 + (var23 << 2));
                }

                for (int var24 = 0; var24 < u_ai_w.length; var24++) {
                    u_ai_w[var24] = readIntLE(bytes3, 1 + (var24 << 2) + (u_ai_v.length << 2));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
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

    private static void setPopupTitle(int var0) {
        um_f_312(var0, -1);
    }

    private static void um_f_312(int var0, int var1) {
        u_i_cv = var0;
        u_i_cw = var1;
    }

    private static void drawPopupHeadline(int var0, int var1) {
        if (u_i_cv >= 0) {
            int[] ints = new int[4];
            menuSprites[3].um_a_113(u_i_cx, 1, ints, 0);
            u_aoi_c[2].um_d_285(1);
            AnimatedSprite sprite = u_aoi_c[2];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_228(u_i_cv);
            int var6 = var0 + ints[0];
            int var7 = var1 + ints[1];
            int var8 = var6;
            String text2 = text;
            Graphics g = graphics;
            sprite.um_a_170(g, text2, var8, var7, 17, true);
        }
    }

    private static void drawPopupFrame(int var0, int var1) {
        int[] ints = new int[4];
        menuSprites[3].um_a_113(u_i_cx, 0, ints, 0);
        AnimatedSprite sprite = menuSprites[3];
        int var4 = u_i_cx;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_167(graphics, var4, var0, var1, 0, 0, 0);
        GameEngine.setTranslucentFillColor(Integer.MIN_VALUE);
        GameEngine.fillRectTranslucent(GameEngine.graphics, var0 + ints[0], var1 + ints[1], ints[2], ints[3]);
    }

    private static void drawPopup(int var0, int var1, int var2) {
        drawPopupFrame(var1, var2);
        drawPopupHeadline(var1, var2);
        boolean var3 = u_ai_af == u_ai_D || u_ai_af == u_ai_E;
        int[] ints = new int[4];
        menuSprites[3].um_a_113(u_i_cx, 0, ints, 0);
        int length = u_ai_af.length;
        int var6 = ints[3] / length;
        int var7 = ints[2];
        int var8 = var1;
        var1 += ints[0];
        var2 += ints[1];
        menuSprites[3].um_a_113(u_i_cx, 1, ints, 0);

        for (int var9 = 0; var9 < length; var9++) {
            u_aoi_c[0].um_d_285(1);
            if (var9 == var0) {
                if (!var3) {
                    GameEngine.fillGradientRectAlpha(screenCenterX, var2 + var9 * var6 + (var6 >> 1) + 1, var7 / 2, 6, -16777216, 16711680, 8);
                    GameEngine.fillGradientRectAlpha(screenCenterX - var7 / 2, var2 + var9 * var6 + (var6 >> 1) + 1, var7 / 2, 6, -16777216, 16711680, 4);
                }

                u_aoi_c[0].um_d_285(2);
                if (var3) {
                    AnimatedSprite sprite = menuSprites[6];
                    int var11 = var1 + 25;
                    int var12 = var2 + var9 * var6 + 15;
                    int var13 = var11;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_168(graphics, 1, 0, var13, var12, 0, 0, 0);
                }
            }

            if (gameState == 33) {
                String text = "";
                if (u_ai_af.length == 5 && var9 == 1) {
                    text = GameEngine.um_b_228(u_z_s ? 57 : 58);
                } else if (u_ai_af.length == 6 && var9 == 2) {
                    text = GameEngine.um_b_228(u_z_s ? 57 : 58);
                }

                AnimatedSprite sprite2 = u_aoi_c[0];
                Graphics graphics2 = GameEngine.graphics;
                String text2 = GameEngine.um_b_228(u_ai_af[var9]) + text;
                int var19 = var8 + ints[0];
                int var20 = var2 + var9 * var6 + (var6 >> 1);
                int var21 = var19;
                String text3 = text2;
                Graphics g = graphics2;
                sprite2.um_a_170(g, text3, var21, var20, 3, true);
            } else {
                AnimatedSprite sprite3 = u_aoi_c[0];
                Graphics graphics3 = GameEngine.graphics;
                String text4 = GameEngine.um_b_228(u_ai_af[var9]);
                int var27 = var8 + ints[0];
                int var28 = var2 + var9 * var6 + (var6 >> 1);
                int var29 = var27;
                String text5 = text4;
                Graphics g2 = graphics3;
                sprite3.um_a_170(g2, text5, var29, var28, 3, true);
            }
        }
    }

    private static void um_O_41() {
        u_z_L = false;
        um_p_370(0);
        int var0 = u_z_aa ? 6 : 7;
        boolean var1 = false;
        int var2 = var0;
        boolean var3 = false;
        um_a_110(0, var2, var1, 0);
        um_b_233(-1, -1);
        um_u_383();
        (u_ot_a = new SoundManager(menuSprites[14], RaceHudLayout.u_i_i, RaceHudLayout.u_i_j)).um_a_79(0, 1);
        u_i_cz = 0;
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
        var0 = var0 == 2 ? u_ai_aQ[var1] : u_ai_aR[var1];
        return u_ai_aP[var0 * 13 + var2];
    }

    static RaceEntity um_b_229(int var0) {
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

    private static void um_M_38(int var0) {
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
        int var4 = u_i_eM;
        if (var3 <= 20) {
            u_i_eM = 0;
        } else if (var3 <= totalSegments / 3) {
            u_i_eM = 1;
        } else if (var3 <= (totalSegments << 1) / 3) {
            u_i_eM = 2;
        } else {
            u_i_eM = 3;
        }

        if (u_i_eM != var4) {
            u_j_d = -1L;
        }

        if (u_i_eM != 0) {
            for (int var5 = 0; var5 < racers.length - 1; var5++) {
                RaceEntity racer;
                if ((racer = racers[var5]) != playerRacer) {
                    if (racer.aiPaceMode == 2 && racer.racePosition > playerRacer.racePosition) {
                        racer.um_e_300(4);
                    }

                    if (racer.aiPaceMode == 3 && racer.racePosition < playerRacer.racePosition) {
                        racer.um_e_300(4);
                    }
                }
            }
        }

        label275: {
            switch (u_i_eM) {
                case 0:
                    if (u_j_d < 0L) {
                        u_j_d = GameEngine.u_i_c2;
                        u_i_eN = playerRacer.racePosition;
                        um_Q_46(1);
                    } else if (GameEngine.u_i_c2 - u_j_d > 3500L) {
                        u_i_eN = playerRacer.racePosition;
                        u_j_d = GameEngine.u_i_c2;
                    }
                    break label275;
                case 1:
                    if (u_j_d >= 0L) {
                        if (GameEngine.u_i_c2 - u_j_d > 3500L) {
                            if (playerRacer.racePosition >= u_i_eN && playerRacer.racePosition != 0) {
                                if (playerRacer.racePosition > u_i_eN || playerRacer.racePosition == racers.length - 1) {
                                    assignSlowDownToRacerAhead();
                                }
                            } else {
                                assignCatchUpToRacerBehind();
                            }

                            u_i_eN = playerRacer.racePosition;
                            u_j_d = GameEngine.u_i_c2;
                        }
                        break label275;
                    }

                    u_i_eN = playerRacer.racePosition;
                    u_j_d = GameEngine.u_i_c2;
                    break;
                case 2:
                    if (u_j_d < 0L) {
                        u_j_d = GameEngine.u_i_c2;
                        u_i_eN = playerRacer.racePosition;
                    } else if (GameEngine.u_i_c2 - u_j_d > 2500L) {
                        if (playerRacer.racePosition >= u_i_eN && playerRacer.racePosition != 0) {
                            assignSlowDownToRacerAhead();
                        } else {
                            assignCatchUpToRacerBehind();
                        }

                        u_i_eN = playerRacer.racePosition;
                        u_j_d = GameEngine.u_i_c2;
                    }
                    break label275;
                case 3:
                    if (u_j_d >= 0L) {
                        if (GameEngine.u_i_c2 - u_j_d > 1500L) {
                            if (playerRacer.racePosition == racers.length - 1) {
                                assignSlowDownToRacerAhead();
                                break label275;
                            }
                            break;
                        }
                    } else {
                        u_j_d = GameEngine.u_i_c2;
                        u_i_eN = playerRacer.racePosition;
                    }
                default:
                    break label275;
            }

            um_Q_46(4);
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
                if (itemProjectiles2[var9].u_i_M != 11) {
                    itemProjectiles2[var9].updateTimers(var1);
                }
            }
        }

        itemProjectiles2 = itemProjectiles;

        for (int var10 = 0; var10 < itemProjectiles2.length; var10++) {
            if (itemProjectiles2[var10].isActive && itemProjectiles2[var10].u_i_B == 0) {
                if (itemProjectiles2[var10].u_i_M != 11) {
                    itemProjectiles2[var10].applyTrackBoundsAndTriggers(false);
                }

                for (int var11 = 0; var11 < racers.length; var11++) {
                    RaceEntity racer2 = itemProjectiles2[var10];
                    RaceEntity racer3 = racers[var11];
                    if (Math.abs(racer2.segmentIndex - racer3.segmentIndex) <= 1 && itemProjectiles2[var10].u_i_Z != racers[var11].racerId) {
                        var3 = racers[var11].hitboxWidths[5] + itemProjectiles2[var10].hitboxWidths[5];
                        var4 = Math.abs(var4 = itemProjectiles2[var10].lateralPosition - racers[var11].lateralPosition);
                        if (itemProjectiles2[var10].u_i_M == 3
                            && itemProjectiles2[var10].projectileTargetId == racers[var11].racerId
                            && (var4 < var3 || itemProjectiles2[var10].projectileDirection != 0)) {
                            if (itemProjectiles2[var10].projectileDirection != 0) {
                                playerRacer.u_i_K = 100 << DeviceConfig.fixedPointShift;
                            }

                            if (itemProjectiles2[var10].u_i_Z == playerRacer.racerId) {
                                um_a_110(0, -1, false, 0);
                            }

                            if (selectedEventCategory == 6) {
                                if (tutorialStep == 5 || tutorialStep == 6) {
                                    racers[var11].applyHit(16384, 0, null);
                                    racers[var11].u_om_d.um_a_85(32, 0, 4200, 1);
                                    if (!racers[var11].u_z_j) {
                                        racers[var11].u_z_j = true;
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
                                racers[var11].u_om_d.um_a_85(32, 0, 4200, 1);
                                if (!racers[var11].u_z_j) {
                                    racers[var11].u_z_j = true;
                                    racers[var11].heightAboveGround = 0;
                                    racers[var11].u_i_at = 6;
                                }
                            }

                            itemProjectiles2[var10].deactivate();
                            break;
                        }

                        if ((itemProjectiles2[var10].u_i_M == 6 || itemProjectiles2[var10].u_i_M == 0) && var4 < var3) {
                            if (racers[var11].powerState != 1 && racers[var11].powerState != 32 && racers[var11].powerState != 4) {
                                if (racers[var11].u_i_O != -1) {
                                    racers[var11].consumeTrailingItem(true);
                                } else {
                                    racers[var11].applyHit(16384, 0, null);
                                    if (!racers[var11].u_z_j) {
                                        racers[var11].u_z_j = true;
                                        racers[var11].heightAboveGround = 0;
                                        racers[var11].u_i_at = 6;
                                    }
                                }

                                if (itemProjectiles2[var10].u_i_Z == playerRacer.racerId) {
                                    um_a_110(0, -1, false, 0);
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
        um_S_50(var0);
    }

    private static void um_P_43() {
        u_i_et = (
                u_i_et = GameEngine.fixedToInt(
                    ((backgroundYawAccum = backgroundYawAccum + (previousCameraYaw - cameraYaw)) * 360 >> DeviceConfig.angleShift) % 360 * u_i_ew
                )
            )
            % u_i_ev;
        u_i_eB = GameEngine.fixedToInt(GameEngine.fixedMultiply(backgroundYawAccum, u_i_eG));
        u_i_eB = Math.max(0, Math.min(DeviceConfig.screenWidth - u_i_eF, u_i_eB));
        if (u_i_D % 5 == 0) {
            u_i_eE++;
        }

        if (u_i_eE == u_i_eF) {
            u_i_eE = 0;
        }

        u_i_eD = u_i_eB + u_i_eE;
        int var0 = 0 >> DeviceConfig.angleShift >> 1;
        u_i_eu = u_i_es + (var0 >> 1);
        if (u_i_eB > 0) {
            while (u_i_eB > 0) {
                u_i_eB = u_i_eB - u_i_eF;
            }
        } else if (u_i_eB < -u_i_eF) {
            while (u_i_eB < -u_i_eF) {
                u_i_eB = u_i_eB + u_i_eF;
            }
        }

        if (u_i_eD > 0) {
            while (u_i_eD > 0) {
                u_i_eD = u_i_eD - u_i_eF;
            }
        } else if (u_i_eD < -u_i_eF) {
            while (u_i_eD < -u_i_eF) {
                u_i_eD = u_i_eD + u_i_eF;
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

    static int um_b_235(int var0, int var1, int var2) {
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

    private static void um_j_343(int var0, int var1) {
        stopAndGoLightFrame = var0;
        stopAndGoPhaseTimer = var1;
    }

    private static void um_R_47() {
        selectedEventCategory = 6;
        um_U_53();
        raceTrackSlot[0] = 0;
        raceTrackIndex[0] = 0;
        raceVariantIndex[0] = (byte)selectedEventCategory;
        raceModeNames[0] = GameEngine.um_b_228(157);
        byte var0 = 0;
        raceModeHints[0] = GameEngine.um_b_228(177 + raceEventType[var0]);
        isTutorialRace = true;
        raceThumbnailFrame[0] = (byte)um_F_17(0);
        raceSecondaryImageFrame[0] = (byte)um_G_20(0);
        var0 = 0;
        int[][] ints = eventParams[raceTrackIndex[var0]];
        var0 = 0;
        raceEventType[0] = (byte)ints[raceVariantIndex[var0]][0];
        raceTrackNames[0] = GameEngine.um_b_228(59);
        u_i_bM = 0;
        u_i_bu = 0;
        u_str_f = GameEngine.um_b_228(getDriverNameTextId(u_i_bM));
        GameEngine.um_b_228(174);
        tutorialStep = 0;
        isFireHeldAtStart = 0;
        tutorialRingBase = 0;
        u_str_g = GameEngine.um_b_228(272 + GameEngine.randomRange(0, 7));
    }

    private static void drawTutorialOverlay() {
        if (tutorialStep <= 9) {
            if (gameState == 42 || gameState == 41) {
                if (gameState != 41 || isFireHeldAtStart == -1) {
                    GameEngine.setTranslucentFillColor(-1157627904);
                    GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, TutorialMessageLayout.BAR_WIDTH, 88);
                    if (isFireHeldAtStart > 0 && tutorialStep < 9) {
                        u_aoi_c[2].um_d_285(2);
                        if (isFireHeldAtStart % 3 >= 1) {
                            AnimatedSprite sprite = u_aoi_c[2];
                            Graphics graphics = GameEngine.graphics;
                            String text = GameEngine.um_b_228(80);
                            int var3 = TutorialMessageLayout.DONE_TEXT_X;
                            String text2 = text;
                            Graphics g = graphics;
                            sprite.um_a_170(g, text2, var3, 85, 33, true);
                        }
                    } else if (gameState == 41 && isFireHeldAtStart == -1) {
                        u_aoi_c[2].um_d_285(1);
                        short[] shorts = u_aoi_c[2].um_a_153(GameEngine.um_b_228(79), TutorialMessageLayout.MESSAGE_WRAP_WIDTH);
                        AnimatedSprite sprite2 = u_aoi_c[2];
                        Graphics graphics2 = GameEngine.graphics;
                        String text3 = GameEngine.um_b_228(79);
                        int var10 = TutorialMessageLayout.MESSAGE_X;
                        short[] shorts2 = shorts;
                        String text4 = text3;
                        Graphics g2 = graphics2;
                        sprite2.um_a_171(g2, text4, shorts2, var10, 5, 0, -1, 17, -1);
                        sprite2 = u_aoi_c[2];
                        graphics2 = GameEngine.graphics;
                        text3 = GameEngine.um_b_228(50);
                        int var14 = TutorialMessageLayout.DONE_TEXT_X;
                        text4 = text3;
                        g2 = graphics2;
                        sprite2.um_a_170(g2, text4, var14, 85, 33, true);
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

                            int var17 = (((raceFrameCount >> 4 & 1) == 0) ? 1 : 0);
                            if (var16 >= 0 && var15 >= 0) {
                                AnimatedSprite sprite3 = menuSprites[12];
                                int screenCenterX2 = screenCenterX;
                                int var20 = var16;
                                Graphics graphics3 = GameEngine.graphics;
                                sprite3.um_a_167(graphics3, var20, screenCenterX2, 115, 0, 0, 0);
                                if (((var17) != 0)) {
                                    sprite3 = menuSprites[12];
                                    int screenCenterX3 = screenCenterX;
                                    var17 = var15;
                                    Graphics graphics4 = GameEngine.graphics;
                                    sprite3.um_a_167(graphics4, var17, screenCenterX3, 115, 0, 0, 0);
                                }
                            }
                        }

                        if (tutorialStep == 4) {
                            RaceEffects.sharedAnimatorA.um_b_238(300, 86, 2048, 0);
                        } else if (tutorialStep == 7) {
                            RaceEffects.sharedAnimatorB.um_b_238(300, 85, 2048, 0);
                            u_aoi_c[2].um_d_285(2);
                            if (playerRacer.ringCount < 10) {
                                AnimatedSprite sprite4 = u_aoi_c[2];
                                String text5 = "X" + playerRacer.ringCount;
                                int var26 = TutorialMessageLayout.DONE_TEXT_X;
                                String text6 = text5;
                                Graphics graphics5 = GameEngine.graphics;
                                sprite4.um_a_170(graphics5, text6, var26, 85, 33, true);
                            }
                        } else if (tutorialStep == 5 || tutorialStep == 6) {
                            AnimatedSprite sprite5 = menuSprites[25];
                            Graphics graphics6 = GameEngine.graphics;
                            sprite5.um_a_167(graphics6, 18, 18, 105, 0, 0, 0);
                            sprite5 = menuSprites[25];
                            graphics6 = GameEngine.graphics;
                            sprite5.um_a_167(graphics6, 3, 18, 105, 0, 0, 0);
                        } else if (tutorialStep == 8) {
                            AnimatedSprite sprite6 = menuSprites[11];
                            Graphics graphics7 = GameEngine.graphics;
                            sprite6.um_a_167(graphics7, 8, 300, 86, 0, 0, 0);
                        }

                        u_aoi_c[2].um_d_285(1);
                        short[] shorts3 = u_aoi_c[2].um_a_153(GameEngine.um_b_228(69 + tutorialStep), TutorialMessageLayout.MESSAGE_WRAP_WIDTH);
                        AnimatedSprite sprite7 = u_aoi_c[2];
                        Graphics graphics8 = GameEngine.graphics;
                        String text7 = GameEngine.um_b_228(69 + tutorialStep);
                        int var37 = TutorialMessageLayout.MESSAGE_X;
                        short[] shorts4 = shorts3;
                        String text8 = text7;
                        Graphics g3 = graphics8;
                        sprite7.um_a_171(g3, text8, shorts4, var37, 5, 0, -1, 17, -1);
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

        um_N_40(0);
        um_O_42(0);
    }

    private static boolean isCupCompleted(int var0, int var1) {
        return (completedCupFlags & 1 << var1 * u_ai_O.length + var0) != 0;
    }

    private static void um_k_349(int var0, int var1) {
        newCupFlags = newCupFlags | 1 << var0 + var1 * u_ai_O.length;
    }

    private static boolean hasAnyNewCup() {
        return newCupFlags != 0;
    }

    private static void um_l_355(int var0, int var1) {
        unlockedCupFlags = unlockedCupFlags | 1 << var0 + var1 * u_ai_O.length;
    }

    private static boolean um_d_289(int var0, int var1) {
        return (unlockedCupFlags & 1 << var0 + var1 * u_ai_O.length) != 0;
    }

    private static void um_N_40(int var0) {
        unlockedDriverFlags |= 1 << var0;
    }

    private static boolean um_h_326(int var0) {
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

    private static boolean um_i_334(int var0) {
        return (unlockedDriverFlags & 1 << var0) != 0;
    }

    private static void um_O_42(int var0) {
        unlockedTrackFlags |= 1 << var0;
    }

    private static boolean um_j_341(int var0) {
        return (unlockedTrackFlags & 1 << var0) != 0;
    }

    private static void um_P_44(int var0) {
        unlockedClassFlags |= 1 << var0;
    }

    private static boolean um_k_348(int var0) {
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

    static int um_n_362(int var0) {
        return raceTrackIndex[var0];
    }

    static int um_o_366(int var0) {
        return raceVariantIndex[var0];
    }

    static int um_p_369(int var0) {
        return raceEventType[var0];
    }

    private static void um_Q_46(int var0) {
        for (int var1 = 0; var1 < racers.length; var1++) {
            racers[var1].um_e_300(var0);
        }
    }

    private static void assignCatchUpToRacerBehind() {
        for (RaceEntity racer = RaceEntity.getRacerAtPosition(playerRacer.getRankBehind());
            racer != null;
            racer = RaceEntity.getRacerAtPosition(racer.getRankBehind())
        ) {
            if (racer.aiPaceMode != 3 && racer.um_a_180(playerRacer) <= -8192) {
                racer.um_e_300(3);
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
                racer.um_e_300(2);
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
            um_t_380();
        }

        if (debugCodeProgress == debugCodeKeys.length) {
            debugToggle = !debugToggle;
            debugCodeProgress = 0;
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
                        racer.u_i_N = var1 - 7;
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

    private static boolean um_c_261() {
        if (GameEngine.isKeyJustReleased(cheatCodeKeys[cheatCodeProgress])) {
            cheatCodeProgress++;
        } else if (GameEngine.getJustReleasedKey() != -1) {
            cheatCodeProgress = 0;
        }

        if (GameEngine.isKeyJustReleased(17)) {
            um_t_380();
        }

        if (cheatCodeProgress == cheatCodeKeys.length) {
            cheatCodeProgress = 0;
            areCheatsEnabled = !areCheatsEnabled;
            isInstantFinishArmed = false;
            isInstantFinishLocked = false;
            if (areCheatsEnabled) {
                for (int i = 0; i < um_h_322(); i++) {
                    um_N_40(i);
                }

                for (int var1 = 0; var1 < u_aas_b.length; var1++) {
                    um_P_44(var1);
                }

                for (int var2 = 0; var2 < u_as_f.length / 8; var2++) {
                    um_O_42(var2);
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

    private static void um_R_48(int var0) {
        if (introCameraPaths != null) {
            um_ab_216();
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
            if (u_i_aD <= 0 || u_i_eS <= var3) {
                u_i_eO = var0;
                u_i_eP = var1;
                u_i_eQ = var2;
                u_i_eS = var3;
                u_i_eR = 1;
                u_i_aD = var0;
            }
        }
    }

    private static void um_Y_61() {
        u_i_aD = 0;
        um_e_303(0, 0);
    }

    private static void um_S_50(int var0) {
        if (isRaceFinished) {
            um_Y_61();
        } else {
            if (u_i_aD > 0) {
                int var1;
                var1 = ((var1 = u_i_aD * u_i_eS) << DeviceConfig.fixedPointShift) / u_i_eO;
                int var2 = GameEngine.fixedToInt(u_i_eP * var1) * u_i_eR;
                var1 = GameEngine.fixedToInt(u_i_eQ * var1) * u_i_eR;
                um_e_303(var2, var1);
                u_i_eR = -u_i_eR;
                if ((u_i_aD -= var0) <= 0) {
                    um_e_303(0, 0);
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

    private static void um_T_52(int var0) {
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
                int var2 = menuSprites[59].um_a_68(var1);
                var2 = Math.min(10 - var0, var2 - 1);
                AnimatedSprite sprite = menuSprites[59];
                int screenCenterX2 = screenCenterX;
                Graphics graphics = GameEngine.graphics;
                sprite.um_a_168(graphics, var1, var2, screenCenterX2, 100, 0, 0, 0);
            }
        }

        if (raceStartPhase == 6 && var0 < 7) {
            UCls_c.um_a_98(59, 22, GameEngine.FIXED_ONE * (var0 + 1), screenCenterX, 100, 0, false, 255 - 51 * (var0 >> 1), true);
        }

        drawWeatherType1();
        um_W_58(GameEngine.frameDeltaMs);
        um_ac_217();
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

    private static void um_aa_215() {
        cameraMode = 0;
        um_U_54(0);
    }

    private static void um_U_54(int var0) {
        cameraMode = var0;
        if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 426;
            cameraDistanceBehind = 1087;
            u_i_fc = CameraHorizonPresets.MODE0_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 146;
            cameraDistanceBehind = 200;
            u_i_fc = CameraHorizonPresets.MODE1_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 102;
            cameraDistanceBehind = 100;
            u_i_fc = CameraHorizonPresets.MODE2_VALUE;
            cameraPitchOffset = 0;
        } else if (var0 == 0) {
            maybeCameraPresetParam = 200;
            cameraHeight = 1280;
            cameraDistanceBehind = 450;
            u_i_fc = CameraHorizonPresets.MODE3_VALUE;
            cameraPitchOffset = 0;
        }

        appliedCameraHeight = cameraHeight;
        maybeSmoothedPlayerValue = 0;
        maybeBoostCameraLag = 0;
        maybeCameraPreset = u_i_fc;
    }

    static int um_b_224() {
        return cameraMode;
    }

    static void um_a_73(int var0) {
        if (isRaceFinished) {
            um_U_54(0);
        }

        label260: {
            label278: {
                maybeCameraPreset = u_i_fc;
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

                if (playerRacer.u_i_k <= 0 && !playerRacer.u_z_c && !playerRacer.u_z_f) {
                    break label260;
                }

                var2 = var0;
                convertToSegmentFrame(playerRacer.lateralPosition, playerRacer.segmentProgress, playerRacer.segmentIndex, cameraSegment);
                if (playerRacer.driftDirection == 0) {
                    targetCameraYaw = playerRacer.u_i_n;
                    var4 = MAX_HEADING_ANGLE;
                } else {
                    targetCameraYaw = (Math.abs(playerRacer.u_i_m) + driftCameraYaw) * playerRacer.driftDirection;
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
                    if (playerRacer.u_z_d) {
                        cameraLagAccumulator += var0 << 1;
                    }

                    var4 = playerRacer.u_i_k - playerRacer.u_i_l;
                    if (playerRacer.u_i_K > 0 || maybeBoostCameraLag > 0 && playerRacer.boostTimer <= 0) {
                        var4 = -720;
                    }

                    if (playerRacer.u_i_K > 0) {
                        playerRacer.u_i_K -= var0 << 5;
                        if (playerRacer.u_i_K < 0) {
                            playerRacer.u_i_K = 0;
                            playerRacer.u_z_d = false;
                            playerRacer.u_i_L = -1;
                            maybeBoostCameraLag = 0;
                            cameraLagAccumulator = 0;
                        }
                    }

                    if ((var4 >= 0 || playerRacer.u_z_d) && playerRacer.u_i_K <= 0) {
                        if (RaceEntity.u_i_h >= playerRacer.gearTopSpeeds.length - 1
                            || playerRacer.boostTimer > 0
                            || playerRacer.u_z_d && playerRacer.u_i_K == 0) {
                            var7 = playerRacer.u_z_d ? 3200 : 300;
                            if (playerRacer.driftDirection != 0) {
                                var7 = 100;
                            }

                            boolean var10 = false;
                            if (maybeBoostCameraLag < var7) {
                                int var11 = playerRacer.gearAccelResistance[RaceEntity.u_i_h];
                                if ((var11 = var7 * cameraLagAccumulator / var11) >= var7) {
                                    if (maybeBoostCameraLag < var7) {
                                        if (maybeBoostCameraLag >> 10 == var7 >> 10) {
                                            var10 = true;
                                        }

                                        if ((var11 = um_b_235(0, var7 - maybeBoostCameraLag, CAMERA_LAG_GROW_RATE)) == 0) {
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
                            cameraLagAccumulator = 0;
                            if (maybeBoostCameraLag != 0) {
                                if ((var7 = um_b_235(0, 0 - maybeBoostCameraLag, CAMERA_LAG_RELEASE_RATE)) == 0) {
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

                        maybeBoostCameraLag = um_b_235(maybeBoostCameraLag, CAMERA_LAG_MIN, var7);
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

                if (playerRacer.u_i_z == 2) {
                    if (cameraSegment == playerRacer.segmentIndex) {
                        if (playerRacer.u_i_A == 2) {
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
                        if (playerRacer.u_i_A == 2) {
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
            um_c_273(RaceEntity.distanceInTrackUnits(playerRacer.u_i_k * 7 >> 3, var0), var16, true);
        }

        cameraPitch = um_b_235(cameraPitch, segmentSlope[cameraSegment], var0 * 6);
    }

    private static void um_ab_216() {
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
        RaceEntity.u_i_D = 0;
        RaceEntity.u_i_E = 0;
        cameraPitch = segmentSlope[cameraSegment];
        u_i_bV = 0;
        u_i_bW = 0;
        u_i_bX = 1;
        um_aa_215();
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

    private static void um_ac_217() {
        um_e_303(0, 0);
        if (maybeHudBannerState != 0) {
            if ((hudElementMask & 1) != 0 && selectedEventCategory != 6) {
                for (int var0 = 0; var0 < racers.length; var0++) {
                    RaceEntity racer;
                    int var2 = (racer = racers[var0]).k_i_aq;
                    int var3 = 50 + var0 * 38;
                    if (racer.entityKind == 0) {
                        var2 = racer.characterType;
                    }

                    AnimatedSprite sprite = menuSprites[58];
                    int var5 = var3;
                    int var6 = var2;
                    Graphics graphics = GameEngine.graphics;
                    sprite.um_a_167(graphics, var6, var5, 1, 0, 0, 0);
                }

                int var8;
                if (gameState != 42 && gameState != 41) {
                    var8 = positionBadgeYOutsideRace;
                } else {
                    var8 = ScreenLayout.u_i_aF;
                }

                int var9 = var8;
                var8 = ScreenLayout.u_i_a;
                AnimatedSprite sprite2 = menuSprites[11];
                int var11 = var9;
                int var12 = var8;
                int racePosition = playerRacer.racePosition;
                Graphics graphics2 = GameEngine.graphics;
                sprite2.um_a_167(graphics2, racePosition, var8, var9, 0, 0, 0);
                sprite2 = menuSprites[14];
                int var15 = playerRacer.racePosition + 17;
                graphics2 = GameEngine.graphics;
                sprite2.um_a_167(graphics2, var15, var12, var11, 0, 0, 0);
            }

            if ((hudElementMask & 512) != 0) {
                u_aoi_c[2].um_d_285(0);
                AnimatedSprite sprite3 = u_aoi_c[2];
                String text = GameEngine.um_b_228(45);
                sprite3.um_a_162(text, null);
                sprite3 = u_aoi_c[2];
                Graphics graphics3 = GameEngine.graphics;
                String text2 = GameEngine.um_b_228(45);
                int var20 = 315 - AnimatedSprite.textWidth;
                String text3 = text2;
                Graphics g = graphics3;
                sprite3.um_a_170(g, text3, var20, 6, 20, true);
                GameEngine.graphics.setColor(16777215);
                GameEngine.graphics.fillRect(255, 25, 60, 36);
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(257, 27, 56, 32);
                numberBuffer.delete(0, numberBuffer.length());
                numberBuffer.append(playerRacer.ringCount);
                numberBuffer.append("/");
                byte var23 = 0;
                int[][] ints = eventParams[raceTrackIndex[var23]];
                var23 = 0;
                numberBuffer.append(ints[raceVariantIndex[var23]][1]);
                u_aoi_c[2].um_d_285(0);
                sprite3 = u_aoi_c[2];
                graphics3 = GameEngine.graphics;
                String text4 = numberBuffer.toString();
                Graphics g2 = graphics3;
                sprite3.um_a_170(g2, text4, 285, 43, 3, true);
            }

            if ((hudElementMask & 8) != 0 && selectedEventCategory != 6) {
                byte var27 = 60;
                int var28 = ScreenLayout.u_i_aG;
                int lap = playerRacer.lap;
                if (playerRacer.lap == 0) {
                    lap = 1;
                } else if (playerRacer.lap > lapCount) {
                    lap = lapCount;
                }

                AnimatedSprite sprite4 = menuSprites[11];
                int var31 = lap - 1;
                Graphics graphics4 = GameEngine.graphics;
                sprite4.um_a_167(graphics4, var31, var28, 60, 0, 0, 0);
                lap = 16777215;
                GameEngine.graphics.setColor(lap);
                GameEngine.um_c_278(GameEngine.graphics, var28 - 13 - lapLabelWidth - 8, 45, lapLabelWidth + 8, 18);
                GameEngine.um_c_278(GameEngine.graphics, var28 + 13, 45, 24, 18);
                GameEngine.um_a_91(var28 - 13 - lapLabelWidth - 8 + 2, 47, lapLabelWidth + 8 - 4, 14, 10271218, 2712751, 32);
                GameEngine.um_a_91(var28 + 13 + 2, 47, 20, 14, 10271218, 2712751, 32);
                u_aoi_c[2].um_d_285(1);
                sprite4 = u_aoi_c[2];
                Graphics graphics5 = GameEngine.graphics;
                String text5 = GameEngine.um_b_228(30);
                lap = var28 - 13 - lapLabelWidth - 8 + 4;
                String text6 = text5;
                Graphics g3 = graphics5;
                sprite4.um_a_170(g3, text6, lap, 49, 20, true);
                sprite4 = u_aoi_c[2];
                text5 = "/" + lapCount;
                int var37 = var28 + 13 + 4;
                String text7 = text5;
                Graphics graphics6 = GameEngine.graphics;
                sprite4.um_a_170(graphics6, text7, var37, 49, 20, true);
            }

            if ((hudElementMask & 524288) != 0 && selectedEventCategory != 6) {
                int var40 = RaceHudLayout.u_i_b;
                if (gameState == 42 || gameState == 41 || gameState == 33) {
                    var40 = RaceHudLayout.u_i_a;
                    if (gameState == 33) {
                        var40 = RaceHudLayout.u_i_b;
                    }
                }

                if (displayedRingCount != playerRacer.ringCount) {
                    displayedRingCount = displayedRingCount + (playerRacer.ringCount - displayedRingCount > 0 ? 1 : -1);
                }

                AnimatedSprite sprite5 = menuSprites[11];
                int var42 = var40 + 18;
                Graphics graphics7 = GameEngine.graphics;
                sprite5.um_a_167(graphics7, 6, 10, var42, 0, 0, 0);
                int var44 = var40 + 18;
                int var45 = displayedRingCount * 66 / 10;
                int var46 = var44;
                GameEngine.um_b_255(GameEngine.graphics, 10, var46, var45, 10);
                sprite5 = menuSprites[11];
                var45 = var40 + 18;
                graphics7 = GameEngine.graphics;
                sprite5.um_a_167(graphics7, 7, 10, var45, 0, 0, 0);
                int screenHeight2 = DeviceConfig.screenHeight;
                var45 = DeviceConfig.screenWidth;
                GameEngine.um_b_255(GameEngine.graphics, 0, 0, var45, screenHeight2);
                sprite5 = menuSprites[29];
                int var48 = var40;
                Graphics graphics8 = GameEngine.graphics;
                sprite5.um_a_167(graphics8, 17, 10, var48, 0, 0, 0);
                u_aoi_c[2].um_d_285(0);
                sprite5 = u_aoi_c[2];
                String text8 = "X " + playerRacer.ringCount;
                int var51 = var40 + 6;
                String text9 = text8;
                Graphics graphics9 = GameEngine.graphics;
                sprite5.um_a_170(graphics9, text9, 30, var51, 20, true);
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
                sprite6.um_a_167(graphics10, 3, 110, 70, 0, 0, 0);
                formatTime(u_i_cC, true, true, false);
                String text10;
                int var57 = (text10 = numberBuffer.toString()).indexOf(46);
                u_aoi_c[2].um_d_285(1);
                sprite6 = u_aoi_c[2];
                Graphics graphics11 = GameEngine.graphics;
                String text11 = text10.substring(0, var57);
                graphics10 = graphics11;
                sprite6.um_a_170(graphics10, text11, 125, 75, 20, true);
                u_aoi_c[2].um_d_285(1);
                sprite6 = u_aoi_c[2];
                graphics11 = GameEngine.graphics;
                String text12 = text10.substring(var57);
                Graphics g4 = graphics11;
                sprite6.um_a_170(g4, text12, 173, 75, 20, true);
            }

            if ((hudElementMask & 1024) != 0 && gameState == 42) {
                AnimatedSprite sprite7 = menuSprites[13];
                Graphics graphics12 = GameEngine.graphics;
                sprite7.um_a_167(graphics12, 3, 110, 70, 0, 0, 0);
                formatTime(u_i_cF, true, true, false);
                String text13;
                int var65 = (text13 = numberBuffer.toString()).indexOf(46);
                u_aoi_c[2].um_d_285(1);
                sprite7 = u_aoi_c[2];
                Graphics graphics13 = GameEngine.graphics;
                String text14 = text13.substring(0, var65 + 1);
                graphics12 = graphics13;
                sprite7.um_a_170(graphics12, text14, 125, 75, 20, true);
                u_aoi_c[2].um_d_285(1);
                sprite7 = u_aoi_c[2];
                graphics13 = GameEngine.graphics;
                String text15 = text13.substring(var65 + 1);
                Graphics g5 = graphics13;
                sprite7.um_a_170(g5, text15, 173, 75, 20, true);
            }

            if ((hudElementMask & 2048) != 0) {
                km_v_726(u_i_bZ, timeAttackTime);
            }

            if ((hudElementMask & 4096) != 0 && gameState == 42) {
                char var70 = GameEngine.um_b_228(81).toCharArray()[0];
                formatThousands(driftScore, var70, false);
                u_aoi_c[2].um_d_285(1);
                AnimatedSprite sprite8 = u_aoi_c[2];
                Graphics graphics14 = GameEngine.graphics;
                String text16 = GameEngine.um_b_228(48) + numberBuffer.toString();
                int var74 = DeviceConfig.screenWidth >> 1;
                int var75 = (DeviceConfig.screenHeight >> 1) - 55;
                int var76 = var74;
                String text17 = text16;
                Graphics g6 = graphics14;
                sprite8.um_a_170(g6, text17, var76, var75, 17, true);
            }

            if ((hudElementMask & 131072) != 0) {
                if (gameState == 42) {
                    if (isStopAndGoPenaltyActive) {
                        GameEngine.setTranslucentFillColor(Integer.MIN_VALUE);
                        GameEngine.fillRectTranslucent(GameEngine.graphics, 0, 0, DeviceConfig.screenWidth, DeviceConfig.screenHeight);
                    }

                    AnimatedSprite sprite9 = menuSprites[36];
                    int stopAndGoLightFrame2 = stopAndGoLightFrame;
                    Graphics graphics15 = GameEngine.graphics;
                    sprite9.um_a_167(graphics15, stopAndGoLightFrame2, 160, 60, 0, 0, 0);
                }

                km_v_726(u_i_bZ, stopAndGoTime);
            }

            if ((hudElementMask & 262144) != 0 && gameState == 42) {
                char var82 = GameEngine.um_b_228(81).toCharArray()[0];
                formatThousands(lastButNotLeastScore, var82, false);
                String text18 = GameEngine.um_b_228(48) + numberBuffer.toString();
                u_aoi_c[2].um_d_285(1);
                AnimatedSprite sprite10 = u_aoi_c[2];
                int var85 = DeviceConfig.screenWidth >> 1;
                int var86 = (DeviceConfig.screenHeight >> 1) - 35;
                int var87 = var85;
                String text19 = text18;
                Graphics graphics16 = GameEngine.graphics;
                sprite10.um_a_170(graphics16, text19, var87, var86, 17, true);
            }

            if ((hudElementMask & 8192) != 0 && gameState == 42) {
                AnimatedSprite sprite11 = menuSprites[13];
                Graphics graphics17 = GameEngine.graphics;
                sprite11.um_a_167(graphics17, 3, 110, 70, 0, 0, 0);
                formatTime(maybeEventTimerEvent9, true, true, false);
                String text20;
                int var93 = (text20 = numberBuffer.toString()).indexOf(46);
                u_aoi_c[2].um_d_285(1);
                sprite11 = u_aoi_c[2];
                Graphics graphics18 = GameEngine.graphics;
                String text21 = text20.substring(0, var93 + 1);
                graphics17 = graphics18;
                sprite11.um_a_170(graphics17, text21, 125, 75, 20, true);
                u_aoi_c[2].um_d_285(1);
                sprite11 = u_aoi_c[2];
                graphics18 = GameEngine.graphics;
                String text22 = text20.substring(var93 + 1);
                Graphics g7 = graphics18;
                sprite11.um_a_170(g7, text22, 173, 75, 20, true);
            }

            if ((hudElementMask & 65536) != 0) {
                if (checkpointTimePopup >= 0) {
                    int var98;
                    formatTime(var98 = checkpointTimes[checkpointTimePopup], true, true, false);
                    u_aoi_c[2].um_d_285(1);
                    AnimatedSprite sprite12 = u_aoi_c[2];
                    Graphics graphics19 = GameEngine.graphics;
                    String text23 = numberBuffer.toString();
                    Graphics g8 = graphics19;
                    sprite12.um_a_170(g8, text23, 145, 110, 24, true);
                    if (++checkpointTimePopupFrames > 50) {
                        checkpointTimePopupFrames = 0;
                        checkpointTimePopup = -1;
                    }
                }

                if (checkpointDiffPopup >= 0) {
                    int var103 = checkpointTimes[checkpointDiffPopup + 1] - checkpointTimes[checkpointDiffPopup];
                    if (checkpointTimes[checkpointDiffPopup + 2] > 0) {
                        var103 = -var103;
                        u_aoi_c[2].um_d_285(2);
                    } else {
                        u_aoi_c[2].um_d_285(0);
                    }

                    formatTime(var103, true, true, true);
                    AnimatedSprite sprite13 = u_aoi_c[2];
                    Graphics graphics20 = GameEngine.graphics;
                    String text24 = numberBuffer.toString();
                    Graphics g9 = graphics20;
                    sprite13.um_a_170(g9, text24, 145, 130, 24, true);
                    if (++checkpointDiffPopupFrames > 50) {
                        checkpointDiffPopupFrames = 0;
                        checkpointDiffPopup = -1;
                    }
                }
            }

            if ((hudElementMask & 1048576) != 0) {
                int var108 = playerRacer.u_i_M;
                int var109 = playerRacer.u_i_M;
                int lastUsedItem = playerRacer.lastUsedItem;
                int var111 = ((selectedEventCategory != 6) ? 1 : 0);
                int var112 = 55;
                if ((var111 == 0)) {
                    var112 = 105;
                }

                if (var108 != -1) {
                    AnimatedSprite sprite14 = menuSprites[25];
                    byte var114 = (byte)var112;
                    Graphics graphics21 = GameEngine.graphics;
                    sprite14.um_a_167(graphics21, 18, 18, var114, 0, 0, 0);
                    if (var109 == 8) {
                        var109 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                    }

                    sprite14 = menuSprites[25];
                    byte var116 = (byte)var112;
                    var112 = var109;
                    Graphics graphics22 = GameEngine.graphics;
                    sprite14.um_a_167(graphics22, var112, 18, var116, 0, 0, 0);
                    if (playerRacer.itemRouletteTimer <= 0 && (var111 != 0)) {
                        u_aoi_c[2].um_d_285(0);
                        sprite14 = u_aoi_c[2];
                        Graphics graphics23 = GameEngine.graphics;
                        String text25 = GameEngine.um_b_228(var108 + 82);
                        var112 = ScreenLayout.u_i_aG + 35;
                        String text26 = text25;
                        Graphics g10 = graphics23;
                        sprite14.um_a_170(g10, text26, var112, 65, 24, true);
                    }
                } else if (lastUsedItem != -1 && playerRacer.lastUsedItemTimer > 0) {
                    var109 = lastUsedItem;
                    AnimatedSprite sprite15 = menuSprites[25];
                    byte var123 = (byte)var112;
                    Graphics graphics24 = GameEngine.graphics;
                    sprite15.um_a_167(graphics24, 18, 18, var123, 0, 0, 0);
                    if ((u_i_D & 1) == 1) {
                        if (var109 == 8) {
                            var109 = ItemTables.ALL_STAR_ICON_FRAMES[playerRacer.characterType];
                        }

                        sprite15 = menuSprites[25];
                        var123 = (byte)var112;
                        var112 = var109;
                        Graphics graphics25 = GameEngine.graphics;
                        sprite15.um_a_167(graphics25, var112, 18, var123, 0, 0, 0);
                        if (((var111) != 0)) {
                            u_aoi_c[2].um_d_285(0);
                            sprite15 = u_aoi_c[2];
                            Graphics graphics26 = GameEngine.graphics;
                            String text27 = GameEngine.um_b_228(lastUsedItem + 82);
                            var112 = ScreenLayout.u_i_aG + 35;
                            String text28 = text27;
                            Graphics g11 = graphics26;
                            sprite15.um_a_170(g11, text28, var112, 65, 24, true);
                        }
                    }

                    playerRacer.lastUsedItemTimer = playerRacer.lastUsedItemTimer - frameDeltaFixed;
                }

                if (playerRacer.u_i_O != -1 && (var111 != 0)) {
                    byte var130 = 82;
                    switch (playerRacer.u_i_O) {
                        case 3:
                            var130 = 82;
                            break;
                        case 4:
                            var130 = 85;
                            break;
                        case 5:
                            var130 = 88;
                    }

                    u_aoi_c[2].um_d_285(0);
                    AnimatedSprite sprite16 = u_aoi_c[2];
                    Graphics graphics27 = GameEngine.graphics;
                    String text29 = GameEngine.um_b_228(var130);
                    var111 = ScreenLayout.u_i_aG + 35;
                    String text30 = text29;
                    Graphics g12 = graphics27;
                    sprite16.um_a_170(g12, text30, var111, 65, 24, true);
                }
            }
        }
    }

    static int drawSpriteFrameAndMeasure(AnimatedSprite sprite, int var1, int var2, int var3, int var4) {
        var1 = var2 + 0;
        Graphics graphics = GameEngine.graphics;
        sprite.um_a_167(graphics, var1, var3, var4, 0, 0, 0);
        sprite.um_a_209(u_ai_aS, var1, 0, 0, 0);
        int var6;
        int var7;
        return Math.abs(var6 = u_ai_aS[0]) + Math.abs(var7 = u_ai_aS[2]);
    }

    private static boolean um_l_354(int var0) {
        return 2 == maybeHudBannerState;
    }

    private static void um_V_56(int var0) {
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

    private static void um_W_58(int var0) {
        if (playerRacer.segmentIndex != lastPlayerSegment) {
            lastPlayerSegment = playerRacer.segmentIndex;
        }

        switch (maybeHudBannerState) {
            case 1:
                hudBannerTimerMs -= var0;
                hudBannerPercent = 100 * hudBannerTimerMs / 800;
                if (hudBannerTimerMs <= 0) {
                    hudBannerTimerMs = 0;
                    um_V_56(2);
                    return;
                }
                break;
            case 2:
                if ((hudElementMask & 4) != 0) {
                    var0 = var0;
                    if (u_i_fd > 0) {
                        u_i_fd -= var0;
                        if (u_i_fe > 0) {
                            u_i_fe -= var0;
                            return;
                        }

                        u_z_ab = !u_z_ab;
                        u_i_fe = RaceHudLayout.u_i_g;
                    }
                }
        }
    }

    static final int um_a_78(int var0, int var1) {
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

    static RaceEntity um_c_264(int var0) {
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
            u_aoi_c[2].um_d_285(1);
            sprite = u_aoi_c[2];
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
            char var6 = GameEngine.um_b_228(81).toCharArray()[0];
            u_aoi_c[2].um_d_285(1);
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
            sprite.um_a_170(graphics, text2, 208, var3, 24, true);
        }
    }

    private static void km_v_726(int var0, int var1) {
        if (gameState == 42) {
            AnimatedSprite sprite = u_aoi_c[2];
            Graphics graphics = GameEngine.graphics;
            String text = GameEngine.um_b_228(46);
            Graphics g = graphics;
            sprite.um_a_170(g, text, 153, 10, 24, true);
            formatTime(var0, true, true, false);
            u_aoi_c[2].um_d_285(1);
            sprite = u_aoi_c[2];
            graphics = GameEngine.graphics;
            String text2 = numberBuffer.toString();
            int var7 = DeviceConfig.screenWidth - 5;
            String text3 = text2;
            Graphics g2 = graphics;
            sprite.um_a_170(g2, text3, var7, 10, 24, true);
            sprite = u_aoi_c[2];
            graphics = GameEngine.graphics;
            String text4 = GameEngine.um_b_228(47);
            g2 = graphics;
            sprite.um_a_170(g2, text4, 153, 25, 24, true);
            formatTime(var1, true, true, false);
            String text5 = numberBuffer.toString();
            u_aoi_c[2].um_d_285(1);
            sprite = u_aoi_c[2];
            int var12 = DeviceConfig.screenWidth - 5;
            String text6 = text5;
            Graphics graphics2 = GameEngine.graphics;
            sprite.um_a_170(graphics2, text6, var12, 25, 24, true);
        }
    }

    private static void um_X_60(int var0) {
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
                hazardEffectAnimators = new UCls_m[5];

                for (int var2 = 0; var2 < 5; var2++) {
                    UCls_c.um_b_236(24, var2 + 8, 1);
                    hazardEffectAnimators[var2] = new UCls_m(false);
                    hazardEffectAnimators[var2].um_a_85(24, var2 + 8, 1000, 0);
                }

                movingHazardSpeedA >>= 1;
                movingHazardSpeedB >>= 1;
                break;
            case 4:
                hazardAnimationId = 6;
                movingHazardObjectType = 6;
                break;
            case 5:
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
            KCls_v.um_b_236(24, hazardAnimationId, 3);
            (movingHazardAnimator = new AlphaSpriteAnimator(false)).um_a_85(24, hazardAnimationId, var1, -1);
        }
    }

    static void releaseTrackHazard() {
        KCls_v.um_b_233(24, hazardAnimationId);
        movingHazardAnimator = null;

        for (int var0 = 0; var0 < 5; var0++) {
            UCls_c.um_c_268(24, var0 + 8);
        }

        hazardEffectAnimators = null;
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
                um_a_210(u_aai_j[2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
                return;
            }

            var2 = raceFrameCount >> 4 & 1;
            var2 = Math.max(0, Math.min(var2, 1));
            um_a_210(u_aai_j[var2], var8, var6, var1, laneWidth2, var4, var0, 0, 0, 0);
        }
    }

    private static void createHazeGradientImage(int var0, int var1, int var2) {
        u_image_a = null;
        var1 = var0;
        if (raceTrackIndex[var1] != 3) {
            var1 = var0;
            if (raceTrackIndex[var1] != 5) {
                return;
            }
        }

        int[] ints = new int[800];

        for (int var4 = 0; var4 < 40; var4++) {
            for (int var5 = 0; var5 < 20; var5++) {
                int var6 = um_b_235(0, 170, GameEngine.FIXED_ONE * var5 / 20);
                int var7 = var5 * 40 + var4;
                ints[var7] = 16777215;
                ints[var7] |= var6 << 24;
            }
        }

        u_image_a = Image.createRGBImage(ints, 40, 20, true);
    }

    private static void drawWeatherType1() {
        if (u_z_W) {
            try {
                switch (u_i_dP) {
                    case 0:
                        return;
                    case 1:
                        if (u_z_X) {
                            int var0 = u_i_dY;
                            int var1 = u_i_dX;
                            int var2 = 0;
                            int length = RainConstants.SUN_GLARE_OFFSETS.length;

                            for (int var4 = 0; var4 < length; var4++) {
                                int var5 = RainConstants.SUN_GLARE_OFFSETS[var4] + var1;
                                if (var4 > 0) {
                                    var2 += u_i_dW
                                        * (RainConstants.SUN_GLARE_OFFSETS[var4] - RainConstants.SUN_GLARE_OFFSETS[var4 - 1])
                                        / (RainConstants.SUN_GLARE_OFFSETS[1] - RainConstants.SUN_GLARE_OFFSETS[0]);
                                }

                                int var6 = var0 - var2;
                                AnimatedSprite sprite = menuSprites[56];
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

    private static final void loadTrackOutline(int var0) {
        int var1 = GameEngine.fixedDivide(u_i_dU, u_i_dQ);
        GameEngine.um_a_148("/13");
        GameEngine.um_w_390(var0);
        if (u_aaai_e == null) {
            u_aaai_e = new int[6][3][];
        }

        u_aaai_e[var0][0] = new int[36];
        u_aaai_e[var0][1] = new int[36];
        u_aaai_e[var0][2] = new int[36];

        for (int var2 = 0; var2 < 36; var2++) {
            u_aaai_e[var0][0][var2] = GameEngine.readShortLE();
            int var3 = GameEngine.fixedMultiply(readSignedByte() << DeviceConfig.fixedPointShift, var1);
            u_aaai_e[var0][1][var2] = var3;
            var3 = GameEngine.fixedMultiply(readSignedByte() << DeviceConfig.fixedPointShift, var1);
            u_aaai_e[var0][2][var2] = var3;
        }

        GameEngine.um_i_331();
    }

    private static void um_g_321(int var0, int var1, int var2, int var3) {
        boolean var4 = false;
        int var5 = var3;
        int var6 = u_i_dS;
        int var7 = u_i_dS;
        var3 = u_i_dR;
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
            int var16 = GameEngine.fixedMultiply(var15, GameEngine.cos(u_i_dT));
            var15 = u_i_dT;
            var16 = GameEngine.subtractInt(var16, GameEngine.fixedMultiply(var13, GameEngine.cos(u_i_dT - GameEngine.ANGLE_90)));
            var15 = u_i_dT;
            var15 = GameEngine.addInt(
                GameEngine.fixedMultiply(var16, GameEngine.cos(u_i_dT - GameEngine.ANGLE_90)), GameEngine.fixedMultiply(var13, GameEngine.cos(u_i_dT))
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

    private static void um_ah_222() {
        while (u_i_bd < 92 && !u_az_c[u_i_bd << 2]) {
            u_i_bd++;
            u_i_bg++;
        }

        if (u_i_bd < 92) {
            int var0 = 0;
            var0 = u_i_bd;
            u_aoi_b[var0] = um_a_124(var0, false, 0, -1);
            u_i_bd++;
            u_i_bc--;
        } else {
            u_i_bd = 0;
            GameEngine.um_i_331();
        }
    }

    private static void prepareRaceSprites() {
        for (int var0 = 0; var0 < 92; var0++) {
            if (u_az_c[var0 << 2]) {
                if (u_az_c[(var0 << 2) + 1]) {
                    UCls_c.um_a_114(var0, 0, null, 6, true, true);
                } else if (u_az_c[(var0 << 2) + 2]) {
                    AnimatedSprite sprite;
                    int var2 = (sprite = u_aoi_b[var0]).um_a_64();

                    for (int var3 = 0; var3 < var2; var3++) {
                        UCls_c.um_a_115(var0, var3, null, true, false);
                    }
                } else {
                    AnimatedSprite sprite2;
                    int var5 = (sprite2 = u_aoi_b[var0]).um_a_64();

                    for (int var6 = 0; var6 < var5; var6++) {
                        UCls_c.um_a_115(var0, var6, null, true, true);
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
                sceneryRangeMin = -u_aas_f[var2][1] + var3;
                sceneryRangeMax = -u_aas_f[var2][0] + var3;
            } else {
                var3 = ((getRightLaneBlockEdge(var1)));
                sceneryRangeMin = u_aas_f[var2][0] + var3;
                sceneryRangeMax = u_aas_f[var2][1] + var3;
            }

            return true;
        } else {
            return false;
        }
    }

    private static void drawSceneryObjectIfVisible(int var0, int var1, int var2) {
        if (segmentRoadsideImage[(slotSegmentIndex[var1] << 1) + 1] != 6) {
            um_h_329(var0, var1, var2, var0 & 3072);
        }
    }

    public static boolean isEventObjectForCurrentVariant(int var0) {
        var0 = (var0 & 3840) >> 8;
        byte var1 = 0;
        return raceVariantIndex[var1] == var0;
    }

    public static int um_s_378(int var0) {
        var0 &= 255;
        byte var1 = 0;
        int[][] ints = eventExtraInts[raceTrackIndex[var1]];
        var1 = 0;
        int var3;
        return ((var3 = ints[raceVariantIndex[var1]][var0]) & 32768) != 0 ? playerRacer.lap : (var3 & 28672) >> 12;
    }

    private static void um_h_329(int var0, int var1, int var2, int var3) {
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

        int var14 = u_ai_aN[var4];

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
                            var31 = var30 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aI[var1] : u_ai_aJ[var1]);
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
                        if ((var51 <= 20480 || var48 <= 20480 || var45 <= 20480)
                            && (var51 > 10 || var48 > 10 || var45 > 10)
                            && ((var41 & 256) == 0 || var51 <= 15360 || var48 <= 15360 || var45 <= 15360)) {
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

                                        UCls_c.um_a_73(var42 >> 8 & 0xFF);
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

                                        UCls_c.um_a_65();
                                    }
                                }
                            } else {
                                int var72 = 0;
                                if (var51 > k_i_dI) {
                                    var72 = (var51 - k_i_dI << 8) / (20480 - k_i_dI);
                                }

                                if (var72 != 0) {
                                    if ((var41 & 512) != 0) {
                                        var42 = blendColors(getSunGlareColorFor(u_i_dW, (var52 + var49 + var46) / 3, k_i_dG), var42, var72);
                                    } else {
                                        var42 = blendColors(um_j_342(u_i_dW, (var52 + var49 + var46) / 3), var42, var72);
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
                                        um_b_240(var104, var105, var106, var107, var108, var109);
                                        var106 = var108;
                                        var107 = var109;
                                        var46 = var102 + ((var96 << DeviceConfig.fixedPointShift) / var98 * var101 >> DeviceConfig.fixedPointShift);
                                        var44 = var103 + ((var100 << DeviceConfig.fixedPointShift) / var98 * var101 >> DeviceConfig.fixedPointShift);
                                        var108 = screenCenterX + var46 * maybeCameraPresetParam / 10;
                                        var109 = maybeCameraPreset - var44 * maybeCameraPresetParam / 10;
                                        um_b_240(var104, var105, var106, var107, var108, var109);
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
                                        um_b_240(var119, var120, var121, var122, var123, var124);
                                        var123 = var121;
                                        var124 = var122;
                                        var49 = var117 + ((var110 << DeviceConfig.fixedPointShift) / var112 * var116 >> DeviceConfig.fixedPointShift);
                                        var47 = var118 + ((var114 << DeviceConfig.fixedPointShift) / var112 * var116 >> DeviceConfig.fixedPointShift);
                                        var121 = screenCenterX + var49 * maybeCameraPresetParam / 10;
                                        var122 = maybeCameraPreset - var47 * maybeCameraPresetParam / 10;
                                        um_b_240(var119, var120, var121, var122, var123, var124);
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
                                        um_b_240(var134, var135, var136, var137, var138, var139);
                                        var134 = var138;
                                        var135 = var139;
                                        var46 = var132 + ((var126 << DeviceConfig.fixedPointShift) / var128 * var131 >> DeviceConfig.fixedPointShift);
                                        var44 = var133 + ((var130 << DeviceConfig.fixedPointShift) / var128 * var131 >> DeviceConfig.fixedPointShift);
                                        var138 = screenCenterX + var46 * maybeCameraPresetParam / 10;
                                        var139 = maybeCameraPreset - var44 * maybeCameraPresetParam / 10;
                                        um_b_240(var134, var135, var136, var137, var138, var139);
                                        continue;
                                    }
                                }

                                int var140 = screenCenterX + var52 * maybeCameraPresetParam / var51;
                                int var141 = maybeCameraPreset - var50 * maybeCameraPresetParam / var51;
                                int var142 = screenCenterX + var49 * maybeCameraPresetParam / var48;
                                int var143 = maybeCameraPreset - var47 * maybeCameraPresetParam / var48;
                                int var144 = screenCenterX + var46 * maybeCameraPresetParam / var45;
                                int var145 = maybeCameraPreset - var44 * maybeCameraPresetParam / var45;
                                um_b_240(var140, var141, var142, var143, var144, var145);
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
                        int var154 = var153 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aI[var1] : u_ai_aJ[var1]);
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
                                var162 = (var151 - k_i_dI << 8) / (20480 - k_i_dI);
                            }

                            if (var162 != 0) {
                                var155 = k_i_dH;
                                if (u_i_dP == 1) {
                                    var155 = um_j_342(u_i_dW, (var153 + var154) / 2);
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
                        int var172 = var171 = var2 != 0 ? roadHalfWidth + var2 : (var6 ? u_ai_aI[var1] : u_ai_aJ[var1]);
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
                                var178 = (var169 - k_i_dI << 8) / (20480 - k_i_dI);
                            }

                            if (var178 != 0) {
                                int var179 = k_i_dH;
                                if (u_i_dP == 1) {
                                    var179 = um_j_342(u_i_dW, (var171 + var172) / 2);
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
                            int var186 = (var185 = GameEngine.um_a_163(GameEngine.graphics)) + GameEngine.um_c_276(GameEngine.graphics);
                            int var187;
                            int var188 = (var187 = GameEngine.um_b_253(GameEngine.graphics)) + GameEngine.um_d_295(GameEngine.graphics);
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
                                GameEngine.um_c_272(var184, var183, var182, var181);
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
                            var199 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aI[var1]) - var196 + var11 * var192 / 1024 + var8 * (1024 - var192) / 1024;
                            var200 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aI[var1]) - var197 + var11 * var193 / 1024 + var8 * (1024 - var193) / 1024;
                        } else {
                            var199 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aJ[var1]) + var196 + var11 * var192 / 1024 + var8 * (1024 - var192) / 1024;
                            var200 = (var2 != 0 ? roadHalfWidth + var2 : u_ai_aJ[var1]) + var197 + var11 * var193 / 1024 + var8 * (1024 - var193) / 1024;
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

                            UCls_c.um_a_73(0);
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

    private static void um_b_240(int var0, int var1, int var2, int var3, int var4, int var5) {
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

    private static int um_j_342(int var0, int var1) {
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
        GameEngine.mapKey(false, 109, 6);
        GameEngine.mapKey(false, 114, 7);
        GameEngine.mapKey(false, 116, 8);
        GameEngine.mapKey(false, 121, 9);
        GameEngine.mapKey(false, 102, 10);
        GameEngine.mapKey(false, 103, 11);
        GameEngine.mapKey(false, 104, 12);
        GameEngine.mapKey(false, 118, 13);
        GameEngine.mapKey(false, 98, 14);
        GameEngine.mapKey(false, 110, 15);
        GameEngine.mapKey(false, 117, 16);
        GameEngine.mapKey(false, 106, 17);
        gameState = 1;
        previousGameState = -1;
        k_i_d = -1;
        k_z_b = false;
        k_z_c = true;
        k_i_e = 0;
        k_i_f = 0;
        k_ai_c = new int[32];
        stateStackDepth = 0;
        um_g_317(1);
        u_i_fp = 0;
        u_i_fq = 1;
        AnimatedSprite.um_a_73(2);
        AnimatedSprite.um_b_233(0, 100);
        AnimatedSprite.um_b_233(u_i_fq, 120);
    }

    private static void um_n_364(int var0, int var1) {
        for (int var2 = 0; var2 < AnimatedSprite.u_aas_a[var0].length; var2++) {
            short var3;
            if ((var3 = AnimatedSprite.u_aas_a[var0][var2]) >= 0 && AnimatedSprite.u_aaoi_a[var0][var2] != null) {
                AnimatedSprite.u_aaoi_a[var0][var2].um_a_79(var3 >> 10, var3 & 1023);
            }
        }

        AnimatedSprite.um_b_230(var0);
        AnimatedSprite.um_b_233(var0, var1);
    }

    final void um_f_307() {
        try {
            if (k_z_c) {
                if (gameState != 42) {
                    GameEngine.um_h_323();
                }

                k_z_c = false;
                k_i_e = 0;
                k_i_f = 0;
                um_f_309(0);
            }

            um_f_309(1);
            int screenHeight2 = DeviceConfig.screenHeight;
            int screenWidth2 = DeviceConfig.screenWidth;
            GameEngine.um_b_255(GameEngine.graphics, 0, 0, screenWidth2, screenHeight2);
            um_f_309(2);
            if (k_z_b) {
                um_f_309(3);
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
                    u_aoi_c[2].um_d_285(1);
                    AnimatedSprite sprite = u_aoi_c[2];
                    int var5 = u_i_bj;
                    String text2 = text;
                    Graphics g = graphics;
                    sprite.um_a_170(g, text2, 2, var5, 36, true);
                }

                if (u_i_bl == 4 && !isRaceFinished) {
                    AnimatedSprite sprite2 = menuSprites[5];
                    int screenHeight3 = DeviceConfig.screenHeight;
                    Graphics g2 = graphics;
                    sprite2.um_a_167(g2, 0, 2, screenHeight3, 0, 0, 0);
                }
            }

            String text3;
            if (u_i_bk >= 0 && (text3 = getSoftKeyLabel(u_i_bk)) != null) {
                u_aoi_c[2].um_d_285(1);
                AnimatedSprite sprite3 = u_aoi_c[2];
                int var13 = DeviceConfig.screenWidth - 2;
                int var14 = u_i_bj;
                int var15 = var13;
                String text4 = text3;
                Graphics g3 = graphics;
                sprite3.um_a_170(g3, text4, var15, var14, 40, true);
            }

            k_i_e++;
            k_i_f = k_i_f + GameEngine.frameDeltaMs;
            if (u_z_J) {
                SoundManager.update();
            } else if (u_oy_a != null) {
                u_oy_a.updateWithoutThread();
            }

            if (areCheatsEnabled) {
                GameEngine.graphics.setColor(0);
                GameEngine.graphics.fillRect(140, 0, 100, 20);
                GameEngine.graphics.setColor(16777215);
                GameEngine.graphics.drawString("LS: " + u_i_bc, 140, 2, 0);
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
